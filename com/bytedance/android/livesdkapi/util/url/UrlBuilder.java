package com.bytedance.android.livesdkapi.util.url;

import X.C02GG;
import X.C1440620nU1;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes25.dex */
public class UrlBuilder {
    public String mEncoding;
    public final List<C1440620nU1> mList;
    public String mUrl;

    public String getEncoding() {
        return this.mEncoding;
    }

    public List<C1440620nU1> getParamList() {
        return this.mList;
    }

    public String getUrl() {
        return this.mUrl;
    }

    public String toString() {
        return build();
    }

    public UrlBuilder() {
        this.mList = new ArrayList();
        this.mEncoding = "UTF-8";
        this.mUrl = null;
    }

    public String build() {
        String strLIZ;
        if (this.mList.isEmpty()) {
            return this.mUrl;
        }
        List<C1440620nU1> list = this.mList;
        String str = this.mEncoding;
        StringBuilder sb = new StringBuilder();
        for (C1440620nU1 c1440620nU1 : list) {
            String strLIZ2 = C02GG.LIZ(c1440620nU1.getName(), str);
            String value = c1440620nU1.getValue();
            if (value != null) {
                strLIZ = C02GG.LIZ(value, str);
            } else {
                strLIZ = "";
            }
            if (sb.length() > 0) {
                sb.append("&");
            }
            sb.append(strLIZ2);
            sb.append("=");
            sb.append(strLIZ);
        }
        String string = sb.toString();
        String str2 = this.mUrl;
        if (str2 != null && str2.length() != 0) {
            int iIndexOf = this.mUrl.indexOf(63);
            if (iIndexOf >= 0) {
                if (this.mUrl.indexOf(61, iIndexOf) > 0) {
                    int i = iIndexOf + 1;
                    String strSubstring = this.mUrl.substring(0, i);
                    String strSubstring2 = this.mUrl.substring(i);
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(strSubstring);
                    sb2.append(string);
                    sb2.append("&");
                    sb2.append(strSubstring2);
                    return StringBuilderCache.release(sb2);
                }
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append(this.mUrl);
                sb3.append("&");
                sb3.append(string);
                return StringBuilderCache.release(sb3);
            }
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append(this.mUrl);
            sb4.append("?");
            sb4.append(string);
            return StringBuilderCache.release(sb4);
        }
        return string;
    }

    public void setEncoding(String str) {
        this.mEncoding = str;
    }

    public void setUrl(String str) {
        this.mUrl = str;
    }

    public UrlBuilder(String str) {
        this.mList = new ArrayList();
        this.mEncoding = "UTF-8";
        this.mUrl = str;
    }

    public UrlBuilder addParam(String str, int i) {
        this.mList.add(new C1440620nU1(str, String.valueOf(i)));
        return this;
    }

    public UrlBuilder addParam(String str, double d) {
        this.mList.add(new C1440620nU1(str, String.valueOf(d)));
        return this;
    }

    public UrlBuilder addParam(String str, long j) {
        this.mList.add(new C1440620nU1(str, String.valueOf(j)));
        return this;
    }

    public UrlBuilder addParam(String str, String str2) {
        this.mList.add(new C1440620nU1(str, str2));
        return this;
    }
}
