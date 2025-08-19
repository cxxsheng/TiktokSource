package org.bouncycastle.asn1.eac;

import com.ss.android.ugc.aweme.services.NitaOptAB;
import org.bouncycastle.asn1.ASN1ApplicationSpecific;

/* loaded from: classes41.dex */
public class EACTags {
    public static int decodeTag(int i) {
        int i2 = 0;
        int i3 = 24;
        boolean z = false;
        do {
            int i4 = (i >> i3) & 255;
            if (i4 != 0) {
                if (z) {
                    i2 = (i2 << 7) | (i4 & NitaOptAB.OPEN_ALL);
                } else {
                    int i5 = i4 & 31;
                    if (i5 != 31) {
                        return i5;
                    }
                    z = true;
                }
            }
            i3 -= 8;
        } while (i3 >= 0);
        return i2;
    }

    public static int encodeTag(ASN1ApplicationSpecific aSN1ApplicationSpecific) {
        int i = aSN1ApplicationSpecific.isConstructed() ? 96 : 64;
        int applicationTag = aSN1ApplicationSpecific.getApplicationTag();
        if (applicationTag <= 31) {
            return i | applicationTag;
        }
        int i2 = i | 31;
        while (true) {
            int i3 = (i2 << 8) | (applicationTag & NitaOptAB.OPEN_ALL);
            applicationTag >>= 7;
            if (applicationTag <= 0) {
                return i3;
            }
            i2 = i3 | 128;
        }
    }

    public static int getTag(int i) {
        return decodeTag(i);
    }

    public static int getTagNo(int i) {
        int i2 = 24;
        do {
            int i3 = 255 << i2;
            if ((i3 & i) != 0) {
                return i & (~i3);
            }
            i2 -= 8;
        } while (i2 >= 0);
        return 0;
    }
}
