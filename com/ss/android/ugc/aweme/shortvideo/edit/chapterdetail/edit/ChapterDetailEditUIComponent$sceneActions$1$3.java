package com.ss.android.ugc.aweme.shortvideo.edit.chapterdetail.edit;

import X.InterfaceC1897670zNC;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes32.dex */
public /* synthetic */ class ChapterDetailEditUIComponent$sceneActions$1$3 extends FunctionReferenceImpl implements Function0<Unit> {
    public ChapterDetailEditUIComponent$sceneActions$1$3(Object obj) {
        super(0, obj, ChapterDetailEditUIComponent.class, "onSoftInputHide", "onSoftInputHide()V", 0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        ChapterDetailEditUIComponent chapterDetailEditUIComponent = (ChapterDetailEditUIComponent) this.receiver;
        if (chapterDetailEditUIComponent.f && ((ArrayList) chapterDetailEditUIComponent.t0().g).isEmpty()) {
            ((InterfaceC1897670zNC) chapterDetailEditUIComponent.e.getValue(chapterDetailEditUIComponent, ChapterDetailEditUIComponent.l[3])).dM0(Boolean.FALSE);
        }
    }
}
