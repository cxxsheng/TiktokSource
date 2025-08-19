package com.ss.android.ugc.aweme.homepage.tab.lottie;

import X.C11HD;
import X.C18F6;
import X.C18FD;
import X.C18FE;
import X.C18FF;
import X.C19911112oc;
import X.C1BXY;
import X.C1FEP;
import X.C20305914Qs;
import X.C2307601FEd;
import X.C2307621FEf;
import X.C2307631FEg;
import X.C2307651FEi;
import X.C2307681FEl;
import X.C807102yo;
import X.InterfaceC2307641FEh;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.homepage.tab.slomonitor.HomeTabLottieMobHelper;
import java.util.List;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.homepage.tab.lottie.TabLottieTask$onVerify$1", f = "TabLottieTask.kt", i = {}, l = {90}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes47.dex */
public final class TabLottieTask$onVerify$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ boolean $canRetry;
    public int label;
    public final /* synthetic */ TabLottieTask this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TabLottieTask$onVerify$1(TabLottieTask tabLottieTask, boolean z, Continuation<? super TabLottieTask$onVerify$1> continuation) {
        super(2, continuation);
        this.this$0 = tabLottieTask;
        this.$canRetry = z;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new TabLottieTask$onVerify$1(this.this$0, this.$canRetry, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.homepage.tab.lottie.TabLottieTask$onVerify$1$1", f = "TabLottieTask.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.homepage.tab.lottie.TabLottieTask$onVerify$1$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Pair<? extends Boolean, ? extends C1FEP>>, Object> {
        public int label;
        public final /* synthetic */ TabLottieTask this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(TabLottieTask tabLottieTask, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.this$0 = tabLottieTask;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super Pair<? extends Boolean, ? extends C1FEP>> continuation) {
            return invoke2(coroutineScope, (Continuation<? super Pair<Boolean, C1FEP>>) continuation);
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(CoroutineScope coroutineScope, Continuation<? super Pair<Boolean, C1FEP>> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            boolean zHz0;
            C1BXY homeTabPzAbility;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                if (this.this$0.LJ && (homeTabPzAbility = EzHomePage.INSTANCE.getHomeTabPzAbility()) != null) {
                    TabLottieTask tabLottieTask = this.this$0;
                    zHz0 = homeTabPzAbility.Hz0(tabLottieTask.LIZ, tabLottieTask.LIZIZ, tabLottieTask.LIZJ);
                } else {
                    zHz0 = true;
                }
                C807102yo c807102yo = HomeTabLottieConfigManager.LIZ;
                return TuplesKt.to(Boxing.boxBoolean(zHz0), HomeTabLottieConfigManager.LIZJ(this.this$0.LIZIZ));
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        String strLJ;
        String strLJI;
        String strLJFF;
        String strLJII;
        int iLJIIIIZZ;
        int iIntValue;
        int iIntValue2;
        int iIntValue3;
        int iIntValue4;
        String strLIZ;
        C1BXY homeTabPzAbility;
        Integer numLIZ;
        Integer numLIZIZ;
        Integer numLIZJ;
        Integer numLIZLLL;
        Integer numLIZJ2;
        Object objWithContext = obj;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        String strLIZIZ = null;
        if (i != 0) {
            if (i == 1) {
                ResultKt.throwOnFailure(objWithContext);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            ResultKt.throwOnFailure(objWithContext);
            CoroutineDispatcher coroutineDispatcherCom_ss_android_ugc_aweme_lancet_DispatcherLancet_hookDefault = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookDefault();
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, null);
            this.label = 1;
            objWithContext = BuildersKt.withContext(coroutineDispatcherCom_ss_android_ugc_aweme_lancet_DispatcherLancet_hookDefault, anonymousClass1, this);
            if (objWithContext == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        Pair pair = (Pair) objWithContext;
        boolean zBooleanValue = ((Boolean) pair.getFirst()).booleanValue();
        C1FEP c1fep = (C1FEP) pair.getSecond();
        if (this.this$0.LIZ() instanceof C18F6) {
            return Unit.INSTANCE;
        }
        if (c1fep == null || !zBooleanValue) {
            if (this.$canRetry) {
                TabLottieTask tabLottieTask = this.this$0;
                if (tabLottieTask.LIZ() instanceof C18FF) {
                    tabLottieTask.LJII.set(C18FE.LIZ);
                    Lazy lazy = TabLottieScope.LIZ;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(tabLottieTask.LIZIZ);
                    sb.append(" onRetry");
                    TabLottieScope.LIZ(StringBuilderCache.release(sb));
                }
                return Unit.INSTANCE;
            }
            if (!zBooleanValue) {
                this.this$0.LJFF(HomeTabLottieMobHelper.LottieError.PIZZA_VERIFY_FAILED);
                return Unit.INSTANCE;
            }
            if (c1fep == null) {
                this.this$0.LJFF(HomeTabLottieMobHelper.LottieError.NO_OPERATION_CONFIG);
                return Unit.INSTANCE;
            }
        }
        if (!Intrinsics.areEqual(c1fep.LJ(), this.this$0.LIZ)) {
            this.this$0.LJFF(HomeTabLottieMobHelper.LottieError.TAB_ID_UNMATCHED);
            return Unit.INSTANCE;
        }
        List<String> listLJFF = c1fep.LJFF();
        int iIntValue5 = 0;
        if (listLJFF != null && listLJFF.contains(this.this$0.LIZIZ())) {
            if (Intrinsics.areEqual(c1fep.LIZIZ(), Boxing.boxBoolean(true))) {
                this.this$0.LJFF(HomeTabLottieMobHelper.LottieError.LOTTIE_OFFLINE);
                return Unit.INSTANCE;
            }
            TabLottieTask tabLottieTask2 = this.this$0;
            C807102yo c807102yo = HomeTabLottieConfigManager.LIZ;
            String strLJ2 = c1fep.LJ();
            String str = "";
            if (strLJ2 == null) {
                strLJ2 = "";
            }
            String strLIZ2 = c1fep.LIZ();
            if (strLIZ2 != null) {
                str = strLIZ2;
            }
            C2307601FEd c2307601FEdLIZLLL = c1fep.LIZLLL();
            if (c2307601FEdLIZLLL != null) {
                strLJ = c2307601FEdLIZLLL.LJ();
            } else {
                strLJ = null;
            }
            C2307601FEd c2307601FEdLIZLLL2 = c1fep.LIZLLL();
            if (c2307601FEdLIZLLL2 != null) {
                strLJI = c2307601FEdLIZLLL2.LJI();
            } else {
                strLJI = null;
            }
            C2307601FEd c2307601FEdLIZLLL3 = c1fep.LIZLLL();
            if (c2307601FEdLIZLLL3 != null) {
                strLJFF = c2307601FEdLIZLLL3.LJFF();
            } else {
                strLJFF = null;
            }
            C2307601FEd c2307601FEdLIZLLL4 = c1fep.LIZLLL();
            if (c2307601FEdLIZLLL4 != null) {
                strLJII = c2307601FEdLIZLLL4.LJII();
            } else {
                strLJII = null;
            }
            C2307621FEf c2307621FEf = new C2307621FEf(strLJ2, str, strLJ, strLJI, strLJFF, strLJII, "harm", 2);
            C2307601FEd c2307601FEdLIZLLL5 = c1fep.LIZLLL();
            if (c2307601FEdLIZLLL5 != null) {
                iLJIIIIZZ = c2307601FEdLIZLLL5.LJIIIIZZ();
            } else {
                iLJIIIIZZ = 0;
            }
            c2307621FEf.LJIIIIZZ = new C19911112oc(iLJIIIIZZ, 44);
            C2307601FEd c2307601FEdLIZLLL6 = c1fep.LIZLLL();
            if (c2307601FEdLIZLLL6 != null && (numLIZJ2 = c2307601FEdLIZLLL6.LIZJ()) != null) {
                iIntValue = numLIZJ2.intValue();
            } else {
                iIntValue = 0;
            }
            C2307601FEd c2307601FEdLIZLLL7 = c1fep.LIZLLL();
            if (c2307601FEdLIZLLL7 != null && (numLIZLLL = c2307601FEdLIZLLL7.LIZLLL()) != null) {
                iIntValue2 = numLIZLLL.intValue();
            } else {
                iIntValue2 = 0;
            }
            c2307621FEf.LJIIIZ = new C20305914Qs(iIntValue, 10, 10, iIntValue2);
            C2307631FEg c2307631FEgLIZJ = c1fep.LIZJ();
            if (c2307631FEgLIZJ != null && (numLIZJ = c2307631FEgLIZJ.LIZJ()) != null) {
                iIntValue3 = numLIZJ.intValue();
            } else {
                iIntValue3 = 0;
            }
            C2307631FEg c2307631FEgLIZJ2 = c1fep.LIZJ();
            if (c2307631FEgLIZJ2 != null && (numLIZIZ = c2307631FEgLIZJ2.LIZIZ()) != null) {
                iIntValue4 = numLIZIZ.intValue();
            } else {
                iIntValue4 = 0;
            }
            C2307631FEg c2307631FEgLIZJ3 = c1fep.LIZJ();
            if (c2307631FEgLIZJ3 != null && (numLIZ = c2307631FEgLIZJ3.LIZ()) != null) {
                iIntValue5 = numLIZ.intValue();
            }
            c2307621FEf.LJIIJ = new C2307651FEi(iIntValue4, iIntValue5, iIntValue3);
            C2307601FEd c2307601FEdLIZLLL8 = c1fep.LIZLLL();
            if (c2307601FEdLIZLLL8 != null) {
                strLIZ = c2307601FEdLIZLLL8.LIZ();
            } else {
                strLIZ = null;
            }
            C2307601FEd c2307601FEdLIZLLL9 = c1fep.LIZLLL();
            if (c2307601FEdLIZLLL9 != null) {
                strLIZIZ = c2307601FEdLIZLLL9.LIZIZ();
            }
            c2307621FEf.LJIIJJI = new C11HD(strLIZ, strLIZIZ);
            List<String> lottieLocation = c1fep.LJFF();
            if (lottieLocation == null) {
                lottieLocation = CollectionsKt__CollectionsKt.emptyList();
            }
            Intrinsics.checkNotNullParameter(lottieLocation, "lottieLocation");
            c2307621FEf.LJIIL = lottieLocation;
            C2307681FEl c2307681FElLIZ = c2307621FEf.LIZ();
            c2307681FElLIZ.LJIIJ = this.this$0.LIZLLL;
            tabLottieTask2.getClass();
            if (tabLottieTask2.LIZ() instanceof C18FF) {
                tabLottieTask2.LJII.set(C18FD.LIZ);
                Lazy lazy2 = TabLottieScope.LIZ;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(tabLottieTask2.LIZIZ);
                sb2.append(" onVerifySuccess: ");
                sb2.append(c2307681FElLIZ);
                TabLottieScope.LIZ(StringBuilderCache.release(sb2));
                if (tabLottieTask2.LJ && (homeTabPzAbility = EzHomePage.INSTANCE.getHomeTabPzAbility()) != null) {
                    homeTabPzAbility.M00(tabLottieTask2.LIZ, tabLottieTask2.LIZIZ, tabLottieTask2.LIZJ);
                }
                InterfaceC2307641FEh interfaceC2307641FEh = tabLottieTask2.LJFF;
                if (interfaceC2307641FEh != null) {
                    interfaceC2307641FEh.LIZ(true, tabLottieTask2, c2307681FElLIZ);
                }
            }
            return Unit.INSTANCE;
        }
        this.this$0.LJFF(HomeTabLottieMobHelper.LottieError.TAB_POSITION_UNMATCHED);
        return Unit.INSTANCE;
    }
}
