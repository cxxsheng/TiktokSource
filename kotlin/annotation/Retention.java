package kotlin.annotation;

@Target(allowedTargets = {AnnotationTarget.ANNOTATION_CLASS})
/* loaded from: classes17.dex */
public @interface Retention {
    AnnotationRetention value() default AnnotationRetention.RUNTIME;
}
