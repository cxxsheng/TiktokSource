package com.google.common.base;

import java.util.Arrays;

/* loaded from: classes39.dex */
public final class MoreObjects {

    public static final class ToStringHelper {
        public final String className;
        public final ValueHolder holderHead;
        public ValueHolder holderTail;
        public boolean omitNullValues;

        public ToStringHelper omitNullValues() {
            this.omitNullValues = true;
            return this;
        }

        public static final class ValueHolder {
            public String name;
            public ValueHolder next;
            public Object value;

            public ValueHolder() {
            }
        }

        private ValueHolder addHolder() {
            ValueHolder valueHolder = new ValueHolder();
            this.holderTail.next = valueHolder;
            this.holderTail = valueHolder;
            return valueHolder;
        }

        public String toString() {
            boolean z = this.omitNullValues;
            StringBuilder sb = new StringBuilder(32);
            sb.append(this.className);
            sb.append('{');
            String str = "";
            for (ValueHolder valueHolder = this.holderHead.next; valueHolder != null; valueHolder = valueHolder.next) {
                Object obj = valueHolder.value;
                if (!z || obj != null) {
                    sb.append(str);
                    String str2 = valueHolder.name;
                    if (str2 != null) {
                        sb.append(str2);
                        sb.append('=');
                    }
                    if (obj != null && obj.getClass().isArray()) {
                        String strDeepToString = Arrays.deepToString(new Object[]{obj});
                        sb.append((CharSequence) strDeepToString, 1, strDeepToString.length() - 1);
                    } else {
                        sb.append(obj);
                    }
                    str = ", ";
                }
            }
            sb.append('}');
            return sb.toString();
        }

        private ToStringHelper addHolder(Object obj) {
            addHolder().value = obj;
            return this;
        }

        public ToStringHelper addValue(Object obj) {
            addHolder(obj);
            return this;
        }

        public ToStringHelper addValue(boolean z) {
            addHolder(String.valueOf(z));
            return this;
        }

        public ToStringHelper(String str) {
            ValueHolder valueHolder = new ValueHolder();
            this.holderHead = valueHolder;
            this.holderTail = valueHolder;
            this.omitNullValues = false;
            Preconditions.checkNotNull(str);
            this.className = str;
        }

        public ToStringHelper addValue(int i) {
            addHolder(String.valueOf(i));
            return this;
        }

        public ToStringHelper addValue(char c) {
            addHolder(String.valueOf(c));
            return this;
        }

        public ToStringHelper addValue(float f) {
            addHolder(String.valueOf(f));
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

        private ToStringHelper addHolder(String str, Object obj) {
            ValueHolder valueHolderAddHolder = addHolder();
            valueHolderAddHolder.value = obj;
            Preconditions.checkNotNull(str);
            valueHolderAddHolder.name = str;
            return this;
        }

        public ToStringHelper add(String str, double d) {
            addHolder(str, String.valueOf(d));
            return this;
        }

        public ToStringHelper add(String str, long j) {
            addHolder(str, String.valueOf(j));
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

        public ToStringHelper add(String str, boolean z) {
            addHolder(str, String.valueOf(z));
            return this;
        }

        public ToStringHelper add(String str, int i) {
            addHolder(str, String.valueOf(i));
            return this;
        }
    }

    public static ToStringHelper toStringHelper(String str) {
        return new ToStringHelper(str);
    }

    public static ToStringHelper toStringHelper(Class<?> cls) {
        return new ToStringHelper(cls.getSimpleName());
    }

    public static ToStringHelper toStringHelper(Object obj) {
        return new ToStringHelper(obj.getClass().getSimpleName());
    }

    public static <T> T firstNonNull(T t2, T t3) {
        if (t2 != null) {
            return t2;
        }
        if (t3 != null) {
            return t3;
        }
        throw new NullPointerException("Both parameters are null");
    }
}
