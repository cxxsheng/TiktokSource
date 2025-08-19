package com.ss.edgeai.applog;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import java.util.Map;

/* loaded from: classes47.dex */
public class OneHotValueProcessor implements ValueProcessor {
    public final List<String> names;
    public final String other;
    public final String prefix;

    public OneHotValueProcessor(String str, List<String> list, String str2) {
        this.prefix = str;
        this.names = list;
        this.other = str2;
    }

    /* JADX WARN: Type inference failed for: r3v1, types: [boolean] */
    @Override // com.ss.edgeai.applog.ValueProcessor
    public boolean process(Object obj, ParamRule paramRule, Map<String, Float> map, List<Result> list) {
        float f;
        boolean z = false;
        for (String str : this.names) {
            ?? Equals = str.equals(obj);
            if (Equals > 0) {
                z = true;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append(this.prefix);
            sb.append("_");
            sb.append(str);
            list.add(new Result(StringBuilderCache.release(sb), Equals == true ? 1.0f : 0.0f));
        }
        if (this.other != null) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(this.prefix);
            sb2.append("_");
            sb2.append(this.other);
            String strRelease = StringBuilderCache.release(sb2);
            if (z) {
                f = 0.0f;
            } else {
                f = 1.0f;
            }
            list.add(new Result(strRelease, f));
        }
        return true;
    }
}
