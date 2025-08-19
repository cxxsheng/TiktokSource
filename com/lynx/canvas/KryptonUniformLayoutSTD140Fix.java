package com.lynx.canvas;

import android.util.Pair;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Objects;
import java.util.regex.Matcher;

/* loaded from: classes.dex */
public class KryptonUniformLayoutSTD140Fix {
    public static String polyfill(String str) {
        if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile("^\\\\s*#version\\\\s+300\\\\s+es").matcher(str).matches()) {
            return str;
        }
        Matcher matcher = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile("(es|;)\\s*uniform\\s+([a-zA-Z0-9]+)\\s+\\{").matcher(str);
        ArrayList arrayList = new ArrayList();
        while (matcher.find()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(";\n layout(std140) uniform ");
            sb.append(matcher.group(2));
            sb.append(" {");
            String strRelease = StringBuilderCache.release(sb);
            if (Objects.equals(matcher.group(1), "es")) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("es\n layout(std140) uniform ");
                sb2.append(matcher.group(2));
                sb2.append(" {");
                strRelease = StringBuilderCache.release(sb2);
            }
            arrayList.add(new Pair(matcher.group(), strRelease));
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            Pair pair = (Pair) it.next();
            str = str.replace((CharSequence) pair.first, (CharSequence) pair.second);
        }
        return str;
    }
}
