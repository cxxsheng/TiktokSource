package com.ss.android.ugc.aweme.dsp.luna;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes42.dex */
public /* synthetic */ class BaseGuideUseLunaNewStyleDialog$setupDownloadViews$9$2$1 extends FunctionReferenceImpl implements Function1<Boolean, Unit> {
    public BaseGuideUseLunaNewStyleDialog$setupDownloadViews$9$2$1(Object obj) {
        super(1, obj, BaseGuideUseLunaNewStyleDialog.class, "startButtonBrightAnim", "startButtonBrightAnim(Z)V", 0);
    }

    public final void invoke(boolean z) {
        ((BaseGuideUseLunaNewStyleDialog) this.receiver).startButtonBrightAnim(z);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
        invoke(bool.booleanValue());
        return Unit.INSTANCE;
    }
}
