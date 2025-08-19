package com.ss.android.ugc.aweme.homepage.tab.top;

import X.C2307581FEb;
import X.C2307611FEe;
import X.C853280XSp;
import X.InterfaceC2210841BXz;
import X.InterfaceC2307641FEh;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.homepage.experiment.HomeTabLottieDisableAccessPz;
import com.ss.android.ugc.aweme.homepage.tab.lottie.TabLottieScope;
import com.ss.android.ugc.aweme.homepage.tab.lottie.TabLottieTask;
import com.ss.android.ugc.aweme.homepage.tab.mob.HomepageGuideComponentMobHelper;
import com.ss.android.ugc.aweme.homepage.tab.top.MFTopTabComponent;
import java.util.List;
import java.util.Map;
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
import kotlin.jvm.internal.ALambdaS575S0200000_50;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.homepage.tab.top.MFTopTabComponent$showAnimationOpt$1", f = "MFTopTabComponent.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes19.dex */
public final class MFTopTabComponent$showAnimationOpt$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ String $bizId;
    public final /* synthetic */ InterfaceC2210841BXz $callback;
    public final /* synthetic */ C853280XSp $guideComponentParams;
    public final /* synthetic */ String $tabId;
    public int label;
    public final /* synthetic */ MFTopTabComponent this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MFTopTabComponent$showAnimationOpt$1(MFTopTabComponent mFTopTabComponent, String str, String str2, InterfaceC2210841BXz interfaceC2210841BXz, C853280XSp c853280XSp, Continuation<? super MFTopTabComponent$showAnimationOpt$1> continuation) {
        super(2, continuation);
        this.this$0 = mFTopTabComponent;
        this.$tabId = str;
        this.$bizId = str2;
        this.$callback = interfaceC2210841BXz;
        this.$guideComponentParams = c853280XSp;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new MFTopTabComponent$showAnimationOpt$1(this.this$0, this.$tabId, this.$bizId, this.$callback, this.$guideComponentParams, continuation);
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
            MFTopTabComponent mFTopTabComponent = this.this$0;
            if (mFTopTabComponent.y == null) {
                mFTopTabComponent.y = new C2307581FEb("homepage_home", mFTopTabComponent.getActivity());
            }
            String str = this.$tabId;
            String str2 = this.$bizId;
            List listListOf = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{str, "top_bar"});
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (this.$callback != null && !HomeTabLottieDisableAccessPz.LIZ()) {
                z = true;
            } else {
                z = false;
            }
            final MFTopTabComponent mFTopTabComponent2 = this.this$0;
            final String str3 = this.$tabId;
            final C853280XSp c853280XSp = this.$guideComponentParams;
            final InterfaceC2210841BXz interfaceC2210841BXz = this.$callback;
            TabLottieTask tabLottieTaskLIZ = C2307611FEe.LIZ(str, str2, listListOf, jCurrentTimeMillis, z, new InterfaceC2307641FEh() { // from class: X.1FEj
                @Override // X.InterfaceC2307641FEh
                public final void LIZIZ(TabLottieTask task, String reason) {
                    Intrinsics.checkNotNullParameter(task, "task");
                    Intrinsics.checkNotNullParameter(reason, "reason");
                    C2307581FEb c2307581FEb = mFTopTabComponent2.y;
                    if (c2307581FEb != null) {
                        c2307581FEb.LJIIIIZZ(task, str3);
                    }
                    TabLottieScope.LIZ("top showAnimationOpt canceled");
                    InterfaceC2210841BXz interfaceC2210841BXz2 = interfaceC2210841BXz;
                    if (interfaceC2210841BXz2 != null) {
                        interfaceC2210841BXz2.onCancel(reason);
                    }
                }

                @Override // X.InterfaceC2307641FEh
                public final void LIZ(boolean z2, TabLottieTask tabLottieTask, C2307681FEl c2307681FEl) {
                    Map<String, Object> map;
                    Lazy lazy = TabLottieScope.LIZ;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("top showAnimationOpt: ");
                    sb.append(z2);
                    TabLottieScope.LIZ(StringBuilderCache.release(sb));
                    C2307581FEb c2307581FEb = mFTopTabComponent2.y;
                    if (c2307581FEb != null) {
                        c2307581FEb.LJIIIIZZ(tabLottieTask, str3);
                    }
                    if (z2) {
                        C2307581FEb c2307581FEb2 = mFTopTabComponent2.y;
                        if (c2307581FEb2 != null) {
                            c2307581FEb2.LIZLLL(tabLottieTask, str3);
                        }
                        MFTopTabComponent mFTopTabComponent3 = mFTopTabComponent2;
                        Intrinsics.checkNotNull(c2307681FEl);
                        C853280XSp c853280XSp2 = c853280XSp;
                        mFTopTabComponent3.getClass();
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("top showAnimationOpt: ");
                        sb2.append(c2307681FEl.LIZJ);
                        TabLottieScope.LIZ(StringBuilderCache.release(sb2));
                        C1BVU c1bvuLLIILZL = mFTopTabComponent3.LLIILZL(c2307681FEl.LIZ);
                        if (c1bvuLLIILZL != null) {
                            c1bvuLLIILZL.LIZLLL(c2307681FEl, new ALambdaS575S0200000_50(mFTopTabComponent3, c2307681FEl, 37));
                        }
                        InterfaceC2306861FBh interfaceC2306861FBh = HomepageGuideComponentMobHelper.LIZ;
                        String str4 = c2307681FEl.LIZ;
                        String str5 = c2307681FEl.LIZIZ;
                        if (str5 == null) {
                            str5 = "";
                        }
                        String str6 = c2307681FEl.LIZJ;
                        if (c853280XSp2 != null) {
                            map = c853280XSp2.LIZ;
                        } else {
                            map = null;
                        }
                        HomepageGuideComponentMobHelper.LIZLLL(str4, str5, "deformation_lottie", str6, null, null, map);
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
            }, new ALambdaS220S1100000_46(mFTopTabComponent2, str3, 6));
            C2307581FEb c2307581FEb = this.this$0.y;
            if (c2307581FEb != null) {
                c2307581FEb.LJIIJ(tabLottieTaskLIZ, this.$tabId);
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
