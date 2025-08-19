package com.ss.android.ugc.aweme.servicimpl.aicreation.profile.component;

import X.C419170GOy;
import com.GlobalProxyLancet;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScopeKt;

/* loaded from: classes2.dex */
public /* synthetic */ class AIProfilePortraitArchivesUIComponent$sceneActions$1$7 extends FunctionReferenceImpl implements Function1<String, Unit> {
    public AIProfilePortraitArchivesUIComponent$sceneActions$1$7(Object obj) {
        super(1, obj, C419170GOy.class, "deleteAIPortraitModel", "deleteAIPortraitModel(Ljava/lang/String;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(String str) {
        invoke2(str);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(String p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        C419170GOy c419170GOy = (C419170GOy) this.receiver;
        c419170GOy.getClass();
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()), null, null, new AIProfilePortraitArchivesUIComponent$deleteAIPortraitModel$1(p0, System.currentTimeMillis(), c419170GOy, null), 3, null);
    }
}
