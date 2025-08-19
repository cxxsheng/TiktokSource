package com.ss.android.ugc.aweme.homepage.tab.bottom;

import X.C2307581FEb;
import X.C2307611FEe;
import X.C853280XSp;
import X.InterfaceC2210841BXz;
import X.InterfaceC2307641FEh;
import android.view.ViewParent;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.homepage.experiment.HomeTabLottieDisableAccessPz;
import com.ss.android.ugc.aweme.homepage.tab.bottom.MPFBottomTabComponent;
import com.ss.android.ugc.aweme.homepage.tab.lottie.TabLottieScope;
import com.ss.android.ugc.aweme.homepage.tab.lottie.TabLottieTask;
import java.util.List;
import kotlin.Lazy;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS220S1100000_46;
import kotlin.jvm.internal.ALambdaS323S0300000_50;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.homepage.tab.bottom.MPFBottomTabComponent$showAnimationOpt$1", f = "MPFBottomTabComponent.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes19.dex */
public final class MPFBottomTabComponent$showAnimationOpt$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ String $bizId;
    public final /* synthetic */ InterfaceC2210841BXz $callback;
    public final /* synthetic */ C853280XSp $guideComponentParams;
    public final /* synthetic */ String $tabId;
    public int label;
    public final /* synthetic */ MPFBottomTabComponent this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MPFBottomTabComponent$showAnimationOpt$1(MPFBottomTabComponent mPFBottomTabComponent, String str, String str2, InterfaceC2210841BXz interfaceC2210841BXz, C853280XSp c853280XSp, Continuation<? super MPFBottomTabComponent$showAnimationOpt$1> continuation) {
        super(2, continuation);
        this.this$0 = mPFBottomTabComponent;
        this.$tabId = str;
        this.$bizId = str2;
        this.$callback = interfaceC2210841BXz;
        this.$guideComponentParams = c853280XSp;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new MPFBottomTabComponent$showAnimationOpt$1(this.this$0, this.$tabId, this.$bizId, this.$callback, this.$guideComponentParams, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        boolean z;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            MPFBottomTabComponent mPFBottomTabComponent = this.this$0;
            if (mPFBottomTabComponent.A == null) {
                mPFBottomTabComponent.A = new C2307581FEb("root", mPFBottomTabComponent.getActivity());
            }
            String str = this.$tabId;
            String str2 = this.$bizId;
            List listListOf = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{str, "bottom_bar"});
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (this.$callback != null && !HomeTabLottieDisableAccessPz.LIZ()) {
                z = true;
            } else {
                z = false;
            }
            final MPFBottomTabComponent mPFBottomTabComponent2 = this.this$0;
            final String str3 = this.$tabId;
            final C853280XSp c853280XSp = this.$guideComponentParams;
            final InterfaceC2210841BXz interfaceC2210841BXz = this.$callback;
            TabLottieTask tabLottieTaskLIZ = C2307611FEe.LIZ(str, str2, listListOf, jCurrentTimeMillis, z, new InterfaceC2307641FEh() { // from class: X.1FEk
                @Override // X.InterfaceC2307641FEh
                public final void LIZIZ(TabLottieTask task, String reason) {
                    Intrinsics.checkNotNullParameter(task, "task");
                    Intrinsics.checkNotNullParameter(reason, "reason");
                    C2307581FEb c2307581FEb = mPFBottomTabComponent2.A;
                    if (c2307581FEb != null) {
                        c2307581FEb.LJIIIIZZ(task, str3);
                    }
                    TabLottieScope.LIZ("bottom showAnimationOpt canceled");
                    InterfaceC2210841BXz interfaceC2210841BXz2 = interfaceC2210841BXz;
                    if (interfaceC2210841BXz2 != null) {
                        interfaceC2210841BXz2.onCancel(reason);
                    }
                }

                @Override // X.InterfaceC2307641FEh
                public final void LIZ(boolean z2, TabLottieTask tabLottieTask, C2307681FEl c2307681FEl) {
                    C1BW5 c1bw5;
                    Lazy lazy = TabLottieScope.LIZ;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("bottom showAnimationOpt: ");
                    sb.append(z2);
                    TabLottieScope.LIZ(StringBuilderCache.release(sb));
                    C2307581FEb c2307581FEb = mPFBottomTabComponent2.A;
                    if (c2307581FEb != null) {
                        c2307581FEb.LJIIIIZZ(tabLottieTask, str3);
                    }
                    if (z2) {
                        C2307581FEb c2307581FEb2 = mPFBottomTabComponent2.A;
                        if (c2307581FEb2 != null) {
                            c2307581FEb2.LIZLLL(tabLottieTask, str3);
                        }
                        MPFBottomTabComponent mPFBottomTabComponent3 = mPFBottomTabComponent2;
                        Intrinsics.checkNotNull(c2307681FEl);
                        C853280XSp c853280XSp2 = c853280XSp;
                        mPFBottomTabComponent3.getClass();
                        C2207811BMi c2207811BMi = C2207811BMi.LIZIZ;
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("showAnimation: ");
                        sb2.append(c2307681FEl.LIZ);
                        sb2.append(", ");
                        sb2.append(c2307681FEl.LIZLLL.LIZ);
                        sb2.append(", ");
                        sb2.append(c2307681FEl.LIZLLL.LIZIZ);
                        sb2.append(", ");
                        sb2.append(c2307681FEl.LIZLLL.LIZJ);
                        sb2.append(", ");
                        sb2.append(c2307681FEl.LIZLLL.LIZLLL);
                        c2207811BMi.LIZLLL("MPFBottomTabComponent", StringBuilderCache.release(sb2));
                        ViewParent viewParentLLILIL = mPFBottomTabComponent3.LLILIL(c2307681FEl.LIZ);
                        if ((viewParentLLILIL instanceof C1BW5) && (c1bw5 = (C1BW5) viewParentLLILIL) != null) {
                            c1bw5.LIZLLL(c2307681FEl, new ALambdaS323S0300000_50(mPFBottomTabComponent3, c2307681FEl, c853280XSp2, 11));
                        }
                        InterfaceC2210841BXz interfaceC2210841BXz2 = interfaceC2210841BXz;
                        if (interfaceC2210841BXz2 != null) {
                            interfaceC2210841BXz2.onResult(true);
                            return;
                        }
                        return;
                    }
                    InterfaceC2210841BXz interfaceC2210841BXz3 = interfaceC2210841BXz;
                    if (interfaceC2210841BXz3 == null) {
                        return;
                    }
                    interfaceC2210841BXz3.onResult(false);
                }
            }, new ALambdaS220S1100000_46(mPFBottomTabComponent2, str3, 2));
            C2307581FEb c2307581FEb = this.this$0.A;
            if (c2307581FEb != null) {
                c2307581FEb.LJIIJ(tabLottieTaskLIZ, this.$tabId);
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
