package dagger;

/* loaded from: classes25.dex */
public @interface Component {
    Class<?>[] dependencies() default {};

    Class<?>[] modules() default {};
}
