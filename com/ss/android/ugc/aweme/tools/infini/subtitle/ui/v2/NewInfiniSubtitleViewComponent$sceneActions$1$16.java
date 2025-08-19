package com.ss.android.ugc.aweme.tools.infini.subtitle.ui.v2;

import X.C765500Tth;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.utils.NetworkUtils;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS387S0000000_29;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScopeKt;

/* loaded from: classes24.dex */
public /* synthetic */ class NewInfiniSubtitleViewComponent$sceneActions$1$16 extends FunctionReferenceImpl implements Function0<Unit> {
    public NewInfiniSubtitleViewComponent$sceneActions$1$16(Object obj) {
        super(0, obj, NewInfiniSubtitleViewComponent.class, "recognizeSubtitle", "recognizeSubtitle()V", 0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        NewInfiniSubtitleViewComponent newInfiniSubtitleViewComponent = (NewInfiniSubtitleViewComponent) this.receiver;
        newInfiniSubtitleViewComponent.O0().r5().getData().setSubtitlesTemplate(null);
        if (!NetworkUtils.isNetworkAvailable(C765500Tth.LIZIZ())) {
            newInfiniSubtitleViewComponent.setState(AFLambdaS387S0000000_29.get$arr$(381));
        } else {
            newInfiniSubtitleViewComponent.n = BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()), null, null, new NewInfiniSubtitleViewComponent$recognizeSubtitle$2(newInfiniSubtitleViewComponent, null), 3, null);
        }
    }
}
