package org.bouncycastle.tsp;

import com.bytedance.memoryx.StringBuilderCache;
import org.bouncycastle.asn1.ASN1Integer;
import org.bouncycastle.asn1.tsp.Accuracy;

/* loaded from: classes41.dex */
public class GenTimeAccuracy {
    public Accuracy accuracy;

    public GenTimeAccuracy(Accuracy accuracy) {
        this.accuracy = accuracy;
    }

    private String format(int i) {
        StringBuilder sb;
        String str;
        if (i < 10) {
            sb = StringBuilderCache.get();
            str = "00";
        } else {
            if (i >= 100) {
                return Integer.toString(i);
            }
            sb = StringBuilderCache.get();
            str = "0";
        }
        sb.append(str);
        sb.append(i);
        return StringBuilderCache.release(sb);
    }

    private int getTimeComponent(ASN1Integer aSN1Integer) {
        if (aSN1Integer != null) {
            return aSN1Integer.intValueExact();
        }
        return 0;
    }

    public int getMicros() {
        return getTimeComponent(this.accuracy.getMicros());
    }

    public int getMillis() {
        return getTimeComponent(this.accuracy.getMillis());
    }

    public int getSeconds() {
        return getTimeComponent(this.accuracy.getSeconds());
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(getSeconds());
        sb.append(".");
        sb.append(format(getMillis()));
        sb.append(format(getMicros()));
        return StringBuilderCache.release(sb);
    }
}
