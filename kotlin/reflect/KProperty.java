package kotlin.reflect;

/* loaded from: classes39.dex */
public interface KProperty<V> extends KCallable<V> {

    /* loaded from: classes.dex */
    public interface Accessor<V> {
        KProperty<V> getProperty();
    }

    /* loaded from: classes37.dex */
    public static final class DefaultImpls {
        public static /* synthetic */ void isConst$annotations() {
        }

        public static /* synthetic */ void isLateinit$annotations() {
        }
    }

    public interface Getter<V> extends Accessor<V>, KFunction<V> {
    }

    Getter<V> getGetter();

    boolean isConst();

    boolean isLateinit();
}
