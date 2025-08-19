package com.oplus.ocs.base.utils;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes42.dex */
public final class e {

    public static class a {
        public Object a;
        public List<String> b;

        public final String toString() {
            StringBuilder sb = new StringBuilder(100);
            sb.append(this.a.getClass().getSimpleName());
            sb.append('{');
            int size = this.b.size();
            for (int i = 0; i < size; i++) {
                sb.append(this.b.get(i));
                if (i < size - 1) {
                    sb.append(", ");
                }
            }
            sb.append('}');
            return sb.toString();
        }

        public a(Object obj) {
            d.a(obj);
            this.a = obj;
            this.b = new ArrayList();
        }

        public final a a(String str, Object obj) {
            List<String> list = this.b;
            StringBuilder sb = StringBuilderCache.get();
            sb.append(str);
            sb.append("=");
            sb.append(obj);
            String strRelease = StringBuilderCache.release(sb);
            d.a(strRelease);
            list.add(strRelease);
            return this;
        }
    }

    public static a a(Object obj) {
        return new a(obj);
    }

    public static boolean a(Object obj, Object obj2) {
        if (obj != obj2) {
            if (obj != null && obj.equals(obj2)) {
                return true;
            }
            return false;
        }
        return true;
    }
}
