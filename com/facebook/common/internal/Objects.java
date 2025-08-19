package com.facebook.common.internal;

import X.C1885860z49;
import java.util.Arrays;

/* loaded from: classes32.dex */
public final class Objects {

    public static final class ToStringHelper {
        public final String className;
        public C1885860z49 holderHead;
        public C1885860z49 holderTail;
        public boolean omitNullValues;

        public ToStringHelper omitNullValues() {
            this.omitNullValues = true;
            return this;
        }

        private C1885860z49 addHolder() {
            C1885860z49 c1885860z49 = new C1885860z49();
            this.holderTail.LIZJ = c1885860z49;
            this.holderTail = c1885860z49;
            return c1885860z49;
        }

        public String toString() {
            boolean z = this.omitNullValues;
            StringBuilder sb = new StringBuilder(32);
            sb.append(this.className);
            sb.append('{');
            String str = "";
            for (C1885860z49 c1885860z49 = this.holderHead.LIZJ; c1885860z49 != null; c1885860z49 = c1885860z49.LIZJ) {
                if (!z || c1885860z49.LIZIZ != null) {
                    sb.append(str);
                    String str2 = c1885860z49.LIZ;
                    if (str2 != null) {
                        sb.append(str2);
                        sb.append('=');
                    }
                    sb.append(c1885860z49.LIZIZ);
                    str = ", ";
                }
            }
            sb.append('}');
            return sb.toString();
        }

        private ToStringHelper addHolder(Object obj) {
            addHolder().LIZIZ = obj;
            return this;
        }

        public ToStringHelper addValue(Object obj) {
            addHolder(obj);
            return this;
        }

        public ToStringHelper addValue(char c) {
            addHolder(String.valueOf(c));
            return this;
        }

        public ToStringHelper(String str) {
            C1885860z49 c1885860z49 = new C1885860z49();
            this.holderHead = c1885860z49;
            this.holderTail = c1885860z49;
            this.omitNullValues = false;
            Preconditions.checkNotNull(str);
            this.className = str;
        }

        public ToStringHelper addValue(int i) {
            addHolder(String.valueOf(i));
            return this;
        }

        public ToStringHelper addValue(float f) {
            addHolder(String.valueOf(f));
            return this;
        }

        public ToStringHelper addValue(boolean z) {
            addHolder(String.valueOf(z));
            return this;
        }

        public ToStringHelper addValue(double d) {
            addHolder(String.valueOf(d));
            return this;
        }

        public ToStringHelper addValue(long j) {
            addHolder(String.valueOf(j));
            return this;
        }

        public ToStringHelper add(String str, Object obj) {
            addHolder(str, obj);
            return this;
        }

        public ToStringHelper add(String str, int i) {
            addHolder(str, String.valueOf(i));
            return this;
        }

        private ToStringHelper addHolder(String str, Object obj) {
            C1885860z49 c1885860z49AddHolder = addHolder();
            c1885860z49AddHolder.LIZIZ = obj;
            Preconditions.checkNotNull(str);
            c1885860z49AddHolder.LIZ = str;
            return this;
        }

        public ToStringHelper add(String str, boolean z) {
            addHolder(str, String.valueOf(z));
            return this;
        }

        public ToStringHelper add(String str, char c) {
            addHolder(str, String.valueOf(c));
            return this;
        }

        public ToStringHelper add(String str, float f) {
            addHolder(str, String.valueOf(f));
            return this;
        }

        public ToStringHelper add(String str, long j) {
            addHolder(str, String.valueOf(j));
            return this;
        }

        public ToStringHelper add(String str, double d) {
            addHolder(str, String.valueOf(d));
            return this;
        }
    }

    public static int hashCode(Object... objArr) {
        return Arrays.hashCode(objArr);
    }

    public static ToStringHelper toStringHelper(String str) {
        return new ToStringHelper(str);
    }

    public static ToStringHelper toStringHelper(Class<?> cls) {
        return new ToStringHelper(simpleName(cls));
    }

    public static ToStringHelper toStringHelper(Object obj) {
        return new ToStringHelper(simpleName(obj.getClass()));
    }

    public static String simpleName(Class<?> cls) {
        String strReplaceAll = cls.getName().replaceAll("\\$[0-9]+", "\\$");
        int iLastIndexOf = strReplaceAll.lastIndexOf(36);
        if (iLastIndexOf == -1) {
            iLastIndexOf = strReplaceAll.lastIndexOf(46);
        }
        return strReplaceAll.substring(iLastIndexOf + 1);
    }

    public static <T> T firstNonNull(T t2, T t3) {
        if (t2 == null) {
            Preconditions.checkNotNull(t3);
            return t3;
        }
        return t2;
    }

    public static boolean equal(Object obj, Object obj2) {
        if (obj != obj2) {
            if (obj != null && obj.equals(obj2)) {
                return true;
            }
            return false;
        }
        return true;
    }
}
