package rx.exceptions;

import X.C1H51;
import X.C529001v3;
import com.bytedance.memoryx.StringBuilderCache;
import java.io.Serializable;
import java.util.HashSet;

/* loaded from: classes48.dex */
public final class OnErrorThrowable extends RuntimeException {
    public static final long serialVersionUID = -569558213262703934L;
    public final boolean hasValue;
    public final Object value;

    public static class OnNextValue extends RuntimeException {
        public static final long serialVersionUID = -3454462756050397899L;
        public final Object value;

        public Object getValue() {
            return this.value;
        }

        /* JADX WARN: Illegal instructions before constructor call */
        public OnNextValue(Object obj) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("OnError while emitting onNext value: ");
            sb.append(renderValue(obj));
            super(StringBuilderCache.release(sb));
            if (!(obj instanceof Serializable)) {
                try {
                    obj = String.valueOf(obj);
                } catch (Throwable th) {
                    obj = th.getMessage();
                }
            }
            this.value = obj;
        }

        public static String renderValue(Object obj) {
            if (obj == null) {
                return "null";
            }
            if (((HashSet) C529001v3.LIZ).contains(obj.getClass())) {
                return obj.toString();
            }
            if (obj instanceof String) {
                return (String) obj;
            }
            if (obj instanceof Enum) {
                return ((Enum) obj).name();
            }
            C1H51.LJFF.LIZIZ().getClass();
            StringBuilder sb = StringBuilderCache.get();
            sb.append(obj.getClass().getName());
            sb.append(".class");
            return StringBuilderCache.release(sb);
        }
    }

    public Object getValue() {
        return this.value;
    }

    public boolean isValueNull() {
        return this.hasValue;
    }

    public OnErrorThrowable(Throwable th) {
        super(th);
    }

    public static OnErrorThrowable from(Throwable th) {
        if (th == null) {
            th = new NullPointerException();
        }
        Throwable finalCause = Exceptions.getFinalCause(th);
        if (finalCause instanceof OnNextValue) {
            return new OnErrorThrowable(((OnNextValue) finalCause).getValue(), th);
        }
        return new OnErrorThrowable(th);
    }

    public OnErrorThrowable(Object obj, Throwable th) {
        super(th);
        this.hasValue = true;
        if (!(obj instanceof Serializable)) {
            try {
                obj = String.valueOf(obj);
            } catch (Throwable th2) {
                obj = th2.getMessage();
            }
        }
        this.value = obj;
    }

    public static Throwable addValueAsLastCause(Throwable th, Object obj) {
        if (th == null) {
            th = new NullPointerException();
        }
        Throwable finalCause = Exceptions.getFinalCause(th);
        if ((finalCause instanceof OnNextValue) && ((OnNextValue) finalCause).getValue() == obj) {
            return th;
        }
        Exceptions.addCause(th, new OnNextValue(obj));
        return th;
    }
}
