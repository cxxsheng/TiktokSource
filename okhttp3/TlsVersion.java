package okhttp3;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* loaded from: classes43.dex */
public enum TlsVersion {
    TLS_1_3("TLSv1.3"),
    TLS_1_2("TLSv1.2"),
    TLS_1_1("TLSv1.1"),
    TLS_1_0("TLSv1"),
    SSL_3_0("SSLv3");

    public final String javaName;

    public String javaName() {
        return this.javaName;
    }

    public static List<TlsVersion> forJavaNames(String... strArr) {
        ArrayList arrayList = new ArrayList(strArr.length);
        for (String str : strArr) {
            arrayList.add(forJavaName(str));
        }
        return Collections.unmodifiableList(arrayList);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static TlsVersion forJavaName(String str) {
        str.getClass();
        switch (str.hashCode()) {
            case -503070503:
                if (str.equals("TLSv1.1")) {
                    return TLS_1_1;
                }
                break;
            case -503070502:
                if (str.equals("TLSv1.2")) {
                    return TLS_1_2;
                }
                break;
            case -503070501:
                if (str.equals("TLSv1.3")) {
                    return TLS_1_3;
                }
                break;
            case 79201641:
                if (str.equals("SSLv3")) {
                    return SSL_3_0;
                }
                break;
            case 79923350:
                if (str.equals("TLSv1")) {
                    return TLS_1_0;
                }
                break;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Unexpected TLS version: ");
        sb.append(str);
        throw new IllegalArgumentException(StringBuilderCache.release(sb));
    }

    TlsVersion(String str) {
        this.javaName = str;
    }
}
