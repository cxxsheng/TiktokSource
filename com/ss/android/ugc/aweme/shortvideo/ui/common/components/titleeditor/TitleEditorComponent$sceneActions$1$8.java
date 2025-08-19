package com.ss.android.ugc.aweme.shortvideo.ui.common.components.titleeditor;

import X.C0T54;
import com.ss.android.ugc.aweme.shortvideo.expand.ExpandMobUtilsKt;
import com.ss.android.ugc.aweme.shortvideo.util.PublishMobHelper;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes11.dex */
public /* synthetic */ class TitleEditorComponent$sceneActions$1$8 extends FunctionReferenceImpl implements Function0<Unit> {
    public TitleEditorComponent$sceneActions$1$8(Object obj) {
        super(0, obj, TitleEditorComponent.class, "onContentEditorTouched", "onContentEditorTouched()V", 0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        TitleEditorComponent titleEditorComponent = (TitleEditorComponent) this.receiver;
        if (C0T54.LIZLLL(titleEditorComponent.Q0())) {
            PublishMobHelper.LJIILIIL(titleEditorComponent.Q0(), "main_body");
        } else {
            if (!titleEditorComponent.M) {
                return;
            }
            titleEditorComponent.M = false;
            ExpandMobUtilsKt.LIZJ(titleEditorComponent.Q0());
        }
    }
}
