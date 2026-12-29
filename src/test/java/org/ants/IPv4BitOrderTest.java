package org.ants;

import java.util.BitSet;

/** Standalone check for all 32 single-bit IPv4 addresses. */
public class IPv4BitOrderTest {
    public static void main(String[] args) {
        for (int bit = 0; bit < 32; bit++) {
            int[] octets = new int[4];
            octets[bit / 8] = 128 >>> (bit % 8);
            String ip = octets[0] + "." + octets[1] + "." + octets[2] + "." + octets[3];
            BitSet bits = bddVarDirection.IP2BitSet(ip);
            if (bits.cardinality() != 1 || !bits.get(bit)) {
                throw new AssertionError(ip + " expected bit " + bit + ", got " + bits);
            }
        }
    }
}
