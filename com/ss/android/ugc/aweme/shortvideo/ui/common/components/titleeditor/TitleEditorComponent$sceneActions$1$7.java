package com.ss.android.ugc.aweme.shortvideo.ui.common.components.titleeditor;

import X.C0T54;
import com.ss.android.ugc.aweme.shortvideo.util.PublishMobHelper;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes11.dex */
public /* synthetic */ class TitleEditorComponent$sceneActions$1$7 extends FunctionReferenceImpl implements Function0<Unit> {
    public TitleEditorComponent$sceneActions$1$7(Object obj) {
        super(0, obj, TitleEditorComponent.class, "onTitleEditorTouched", "onTitleEditorTouched()V", 0);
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
            PublishMobHelper.LJIILIIL(titleEditorComponent.Q0(), MiPushMessage.KEY_TITLE);
        }
    }
}
