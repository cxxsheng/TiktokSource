package org.bouncycastle.pqc.crypto.qtesla;

import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes41.dex */
public class QTESLASecurityCategory {
    public static String getName(int i) {
        if (i == 5) {
            return "qTESLA-p-I";
        }
        if (i == 6) {
            return "qTESLA-p-III";
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("unknown security category: ");
        sb.append(i);
        throw new IllegalArgumentException(StringBuilderCache.release(sb));
    }

    public static int getPrivateSize(int i) {
        if (i == 5) {
            return 5224;
        }
        if (i == 6) {
            return 12392;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("unknown security category: ");
        sb.append(i);
        throw new IllegalArgumentException(StringBuilderCache.release(sb));
    }

    public static int getPublicSize(int i) {
        if (i == 5) {
            return 14880;
        }
        if (i == 6) {
            return 38432;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("unknown security category: ");
        sb.append(i);
        throw new IllegalArgumentException(StringBuilderCache.release(sb));
    }

    public static int getSignatureSize(int i) {
        if (i == 5) {
            return 2592;
        }
        if (i == 6) {
            return 5664;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("unknown security category: ");
        sb.append(i);
        throw new IllegalArgumentException(StringBuilderCache.release(sb));
    }

    public static void validate(int i) {
        if (i == 5 || i == 6) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("unknown security category: ");
        sb.append(i);
        throw new IllegalArgumentException(StringBuilderCache.release(sb));
    }
}
