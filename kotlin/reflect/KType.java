package kotlin.reflect;

import java.util.List;

/* loaded from: classes17.dex */
public interface KType extends KAnnotatedElement {

    /* loaded from: classes13.dex */
    public static final class DefaultImpls {
        public static /* synthetic */ void getArguments$annotations() {
        }

        public static /* synthetic */ void getClassifier$annotations() {
        }
    }

    List<KTypeProjection> getArguments();

    KClassifier getClassifier();

    boolean isMarkedNullable();
}
