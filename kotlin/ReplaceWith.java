package kotlin;

import kotlin.annotation.AnnotationRetention;
import kotlin.annotation.Retention;
import kotlin.annotation.Target;

@Target(allowedTargets = {})
@Retention(AnnotationRetention.BINARY)
/* loaded from: classes34.dex */
public @interface ReplaceWith {
    String expression();

    String[] imports();
}
