package com.ss.android.ugc.aweme.im.sdk.chat.platform.bullet.xbridge.idlbridges;

import X.AbstractC1838200xpH;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final /* synthetic */ class ImPresentGroupPanelMethodIDL$handle$2$1 extends FunctionReferenceImpl implements Function1<AbstractC1838200xpH, Unit> {
    public ImPresentGroupPanelMethodIDL$handle$2$1(Object obj) {
        super(1, obj, ImPresentGroupPanelMethodIDL.class, "onCreateGroup", "onCreateGroup(Lcom/ss/android/ugc/aweme/im/service/model/CallbackStatus;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(AbstractC1838200xpH abstractC1838200xpH) {
        invoke2(abstractC1838200xpH);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(AbstractC1838200xpH p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        ((ImPresentGroupPanelMethodIDL) this.receiver).LIZ(p0);
    }
}
