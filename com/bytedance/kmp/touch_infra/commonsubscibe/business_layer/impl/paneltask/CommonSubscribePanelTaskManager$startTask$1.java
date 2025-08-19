package com.bytedance.kmp.touch_infra.commonsubscibe.business_layer.impl.paneltask;

import X.C0F81;
import X.C0F9T;
import X.C0F9U;
import X.C0F9Z;
import X.C1F8P;
import X.C389610F9g;
import X.C389620F9h;
import X.C808090VgC;
import X.InterfaceC389700F9p;
import X.InterfaceC389760F9v;
import Y.AObjectS0S1200100_8;
import Y.AObjectS104S0000000_8;
import Y.AObjectS220S0300000_8;
import Y.AObjectS299S0100000_8;
import Y.AObjectS490S0100000_8;
import Y.AObjectS734S0100000_8;
import androidx.compose.runtime.ParcelableSnapshotMutableState;
import androidx.compose.runtime.internal.ComposableLambdaImpl;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.kmp.touch_infra.commonsubscibe.business_layer.ab.CommonSubscribeDemotionConfig;
import com.bytedance.kmp.touch_infra.commonsubscibe.business_layer.api.CommonSubscribeRequestApi$subscribePopGet$$inlined$kmpNetworkGet$default$1;
import com.bytedance.kmp.touch_infra.commonsubscibe.business_layer.api.ICommonSubscribePlatformService;
import com.bytedance.kmp.touch_infra.commonsubscibe.business_layer.impl.CommonSubscribeManager;
import com.bytedance.kmp.touch_infra.commonsubscibe.business_layer.impl.paneltask.CommonSubscribePanelTask;
import com.bytedance.kmp.touch_infra.commonsubscibe.data_layer.model.bean.ServiceAccount;
import com.bytedance.kmp.touch_infra.commonsubscibe.data_layer.model.bean.Subcategory;
import com.bytedance.kmp.touch_infra.commonsubscibe.data_layer.model.bean.SubscribeChannel;
import com.bytedance.kmp.touch_infra.commonsubscibe.data_layer.model.bean.SubscribePop;
import com.bytedance.kmp.touch_infra.commonsubscibe.data_layer.model.bean.SubscribePopResponse;
import com.bytedance.kmp.touch_infra.commonsubscibe.data_layer.model.bean.SubscribePopType;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.Reflection;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Deferred;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.MainCoroutineDispatcher;

@DebugMetadata(c = "com.bytedance.kmp.touch_infra.commonsubscibe.business_layer.impl.paneltask.CommonSubscribePanelTaskManager$startTask$1", f = "CommonSubscribePanelTaskManager.kt", i = {}, l = {99}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes45.dex */
public final class CommonSubscribePanelTaskManager$startTask$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ C389610F9g $panelConfig;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CommonSubscribePanelTaskManager$startTask$1(C389610F9g c389610F9g, Continuation<? super CommonSubscribePanelTaskManager$startTask$1> continuation) {
        super(2, continuation);
        this.$panelConfig = c389610F9g;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new CommonSubscribePanelTaskManager$startTask$1(this.$panelConfig, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
                ResultKt.throwOnFailure(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            ResultKt.throwOnFailure(obj);
            MainCoroutineDispatcher main = Dispatchers.getMain();
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$panelConfig, null);
            this.label = 1;
            if (BuildersKt.withContext(main, anonymousClass1, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }

    @DebugMetadata(c = "com.bytedance.kmp.touch_infra.commonsubscibe.business_layer.impl.paneltask.CommonSubscribePanelTaskManager$startTask$1$1", f = "CommonSubscribePanelTaskManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.bytedance.kmp.touch_infra.commonsubscibe.business_layer.impl.paneltask.CommonSubscribePanelTaskManager$startTask$1$1, reason: invalid class name */
    /* loaded from: classes54.dex */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ C389610F9g $panelConfig;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(C389610F9g c389610F9g, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$panelConfig = c389610F9g;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$panelConfig, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Type inference failed for: r11v0, types: [X.0F9Z] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            boolean z;
            Integer numBoxInt;
            String str;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                int i = 1;
                CommonSubscribeManager.ServiceEnableReason reason = CommonSubscribeManager.LIZ(true);
                Intrinsics.checkNotNullParameter(reason, "reason");
                if (reason == CommonSubscribeManager.ServiceEnableReason.ENABLE) {
                    z = true;
                } else {
                    z = false;
                }
                if (!z) {
                    this.$panelConfig.LIZ(-1, "无调用权限");
                    CommonSubscribePanelTask commonSubscribePanelTask = CommonSubscribePanelTaskManager.LIZ;
                    int i2 = C389620F9h.LIZ[reason.ordinal()];
                    if (i2 != 1) {
                        if (i2 != 2) {
                            i = 4;
                            if (i2 != 3) {
                                if (i2 != 4) {
                                    i = 99;
                                } else {
                                    i = 5;
                                }
                            }
                        } else {
                            i = 3;
                        }
                    }
                    CommonSubscribePanelTaskManager.LIZIZ(i, reason.getMsg(), this.$panelConfig);
                    CoroutineScope coroutineScope = C0F81.LIZ;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("startTask failure: from popId: ");
                    sb.append(this.$panelConfig.LIZ);
                    sb.append(", code: -1, msg: 无调用权限");
                    C0F81.LIZ("CommonSubscribePanelTaskManager", StringBuilderCache.release(sb), false);
                    return Unit.INSTANCE;
                }
                CommonSubscribePanelTask commonSubscribePanelTask2 = CommonSubscribePanelTaskManager.LIZ;
                if (commonSubscribePanelTask2 == null || commonSubscribePanelTask2.LIZIZ()) {
                    i = 0;
                }
                Integer numBoxInt2 = null;
                if (i != 0) {
                    this.$panelConfig.LIZ(-2000, "已有面板请求任务进行中");
                    CommonSubscribePanelTaskManager.LIZIZ(6, "存在进行中的面板任务", this.$panelConfig);
                    CoroutineScope coroutineScope2 = C0F81.LIZ;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("startTask failure: from popId: ");
                    sb2.append(this.$panelConfig.LIZ);
                    sb2.append(", running popId: ");
                    CommonSubscribePanelTask commonSubscribePanelTask3 = CommonSubscribePanelTaskManager.LIZ;
                    if (commonSubscribePanelTask3 != null) {
                        str = commonSubscribePanelTask3.LIZ;
                    } else {
                        str = null;
                    }
                    sb2.append(str);
                    sb2.append(", task: ");
                    CommonSubscribePanelTask commonSubscribePanelTask4 = CommonSubscribePanelTaskManager.LIZ;
                    if (commonSubscribePanelTask4 != null) {
                        numBoxInt2 = Boxing.boxInt(commonSubscribePanelTask4.hashCode());
                    }
                    sb2.append(numBoxInt2);
                    sb2.append(", code: -2000, msg: 已有面板请求任务进行中");
                    C0F81.LIZ("CommonSubscribePanelTaskManager", StringBuilderCache.release(sb2), false);
                    return Unit.INSTANCE;
                }
                C0F81.LIZIZ("observeMainPageChange", false);
                InterfaceC389760F9v interfaceC389760F9v = (InterfaceC389760F9v) C808090VgC.LIZ(Reflection.getOrCreateKotlinClass(InterfaceC389760F9v.class));
                if (interfaceC389760F9v != null) {
                    interfaceC389760F9v.LJJLIIIJILLIZJL();
                }
                ICommonSubscribePlatformService iCommonSubscribePlatformService = (ICommonSubscribePlatformService) C808090VgC.LIZ(Reflection.getOrCreateKotlinClass(ICommonSubscribePlatformService.class));
                if (iCommonSubscribePlatformService != null) {
                    iCommonSubscribePlatformService.LJJIJIL(new AObjectS104S0000000_8(6));
                }
                if (((CommonSubscribeDemotionConfig.Config) CommonSubscribeDemotionConfig.LIZIZ.getValue()).LIZIZ > 0) {
                    CommonSubscribePanelTaskManager.LIZIZ = BuildersKt__Builders_commonKt.async$default((CoroutineScope) CommonSubscribePanelTaskManager.LIZLLL.getValue(), null, null, new CommonSubscribePanelTaskManager$postTimeoutRunnable$1(r0 * 1000, null), 3, null);
                }
                C389610F9g c389610F9g = this.$panelConfig;
                CommonSubscribePanelTaskManager.LIZ = new CommonSubscribePanelTask(c389610F9g.LIZ, c389610F9g);
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("startTask success: popId: ");
                sb3.append(this.$panelConfig.LIZ);
                sb3.append(", task: ");
                CommonSubscribePanelTask commonSubscribePanelTask5 = CommonSubscribePanelTaskManager.LIZ;
                if (commonSubscribePanelTask5 != null) {
                    numBoxInt = Boxing.boxInt(commonSubscribePanelTask5.hashCode());
                } else {
                    numBoxInt = null;
                }
                sb3.append(numBoxInt);
                sb3.append(", ");
                sb3.append(this.$panelConfig);
                C0F81.LIZ("CommonSubscribePanelTaskManager", StringBuilderCache.release(sb3), false);
                final CommonSubscribePanelTask commonSubscribePanelTask6 = CommonSubscribePanelTaskManager.LIZ;
                if (commonSubscribePanelTask6 != null) {
                    if (commonSubscribePanelTask6.LIZIZ()) {
                        CommonSubscribePanelTask.LIZLLL(-1, 99, "isCanceled when task run", commonSubscribePanelTask6.LIZIZ);
                    } else {
                        commonSubscribePanelTask6.LIZJ = CommonSubscribePanelTask.Status.RUNNING;
                        ICommonSubscribePlatformService iCommonSubscribePlatformService2 = (ICommonSubscribePlatformService) C808090VgC.LIZ(Reflection.getOrCreateKotlinClass(ICommonSubscribePlatformService.class));
                        if (iCommonSubscribePlatformService2 != null) {
                            iCommonSubscribePlatformService2.LJIIIZ(new AObjectS490S0100000_8(commonSubscribePanelTask6, 14));
                        }
                        ICommonSubscribePlatformService iCommonSubscribePlatformService3 = (ICommonSubscribePlatformService) C808090VgC.LIZ(Reflection.getOrCreateKotlinClass(ICommonSubscribePlatformService.class));
                        if (iCommonSubscribePlatformService3 != null) {
                            iCommonSubscribePlatformService3.LJJJJ();
                        }
                        commonSubscribePanelTask6.LIZLLL = CommonSubscribeManager.LIZLLL();
                        CommonSubscribePanelTask.LIZLLL(0, 0, null, commonSubscribePanelTask6.LIZIZ);
                        Lazy lazy = C0F9T.LIZ;
                        String popId = commonSubscribePanelTask6.LIZ;
                        ?? r11 = new InterfaceC389700F9p<SubscribePopResponse>() { // from class: X.0F9Z
                            @Override // X.InterfaceC389700F9p
                            public final void onFailure(Throwable th) {
                                commonSubscribePanelTask6.LJFF(-2001, "网络请求失败");
                            }

                            @Override // X.InterfaceC389700F9p
                            public final void onSuccess(SubscribePopResponse subscribePopResponse) {
                                SubscribePop subscribePop;
                                SubscribePop subscribePop2;
                                Integer numValueOf;
                                boolean z2;
                                ServiceAccount serviceAccountClone;
                                boolean z3;
                                String str2;
                                Integer numLJJIIJZLJL;
                                C389610F9g c389610F9g2;
                                ServiceAccount serviceAccount;
                                ICommonSubscribePlatformService iCommonSubscribePlatformService4;
                                SubscribePop subscribePop3;
                                ArrayList<Subcategory> arrayList;
                                SubscribePopResponse subscribePopResponse2 = subscribePopResponse;
                                if (subscribePopResponse2 != null && subscribePopResponse2.LIZ == 0) {
                                    commonSubscribePanelTask6.getClass();
                                    if (subscribePopResponse2 != null && (subscribePop = subscribePopResponse2.LIZLLL) != null) {
                                        int i3 = subscribePop.LIZJ;
                                        if (i3 == SubscribePopType.NOTICE_POP.getValue()) {
                                            ServiceAccount serviceAccount2 = subscribePop.LIZ;
                                            if (serviceAccount2 != null && (arrayList = serviceAccount2.LIZLLL) != null && !arrayList.isEmpty()) {
                                                if (!(arrayList instanceof Collection) || !arrayList.isEmpty()) {
                                                    Iterator<Subcategory> it = arrayList.iterator();
                                                    while (it.hasNext()) {
                                                        ArrayList<SubscribeChannel> arrayList2 = it.next().LJFF;
                                                        if (arrayList2 == null || arrayList2.size() != 1) {
                                                        }
                                                    }
                                                }
                                                CommonSubscribePanelTask commonSubscribePanelTask7 = commonSubscribePanelTask6;
                                                if (!commonSubscribePanelTask7.LIZIZ()) {
                                                    CommonSubscribeManager.LIZJ(commonSubscribePanelTask7.LIZLLL);
                                                    C389600F9f c389600F9f = new C389600F9f();
                                                    if (subscribePopResponse2 != null) {
                                                        subscribePop2 = subscribePopResponse2.LIZLLL;
                                                    } else {
                                                        subscribePop2 = null;
                                                    }
                                                    c389600F9f.LIZ = subscribePop2;
                                                    c389600F9f.LIZJ = commonSubscribePanelTask7;
                                                    String str3 = commonSubscribePanelTask7.LIZIZ.LIZIZ;
                                                    Intrinsics.checkNotNullParameter(str3, "<set-?>");
                                                    c389600F9f.LJ = str3;
                                                    if (subscribePopResponse2 != null && (subscribePop3 = subscribePopResponse2.LIZLLL) != null) {
                                                        numValueOf = Integer.valueOf(subscribePop3.LIZJ);
                                                    } else {
                                                        numValueOf = null;
                                                    }
                                                    int value = SubscribePopType.ONLY_CARD_POP.getValue();
                                                    if (numValueOf != null && numValueOf.intValue() == value && (iCommonSubscribePlatformService4 = (ICommonSubscribePlatformService) C808090VgC.LIZ(Reflection.getOrCreateKotlinClass(ICommonSubscribePlatformService.class))) != null && iCommonSubscribePlatformService4.LJIILJJIL()) {
                                                        z2 = true;
                                                    } else {
                                                        z2 = false;
                                                    }
                                                    c389600F9f.LJI = z2;
                                                    final C389690F9o c389690F9o = new C389690F9o();
                                                    c389690F9o.LIZ = c389600F9f;
                                                    commonSubscribePanelTask7.LJ(new AObjectS299S0100000_8(c389690F9o, 17));
                                                    C389600F9f c389600F9f2 = c389690F9o.LIZ;
                                                    if (c389600F9f2 == null) {
                                                        str2 = "panelParams 未初始化";
                                                    } else {
                                                        SubscribePop subscribePop4 = c389600F9f2.LIZ;
                                                        if (subscribePop4 != null && (serviceAccount = subscribePop4.LIZ) != null) {
                                                            serviceAccountClone = serviceAccount.clone();
                                                        } else {
                                                            serviceAccountClone = null;
                                                        }
                                                        c389600F9f2.LIZIZ = serviceAccountClone;
                                                        C389600F9f c389600F9f3 = c389690F9o.LIZ;
                                                        if (c389600F9f3 == null) {
                                                            Intrinsics.throwUninitializedPropertyAccessException("panelParams");
                                                            c389600F9f3 = null;
                                                        }
                                                        C389600F9f c389600F9f4 = c389690F9o.LIZ;
                                                        if (c389600F9f4 == null) {
                                                            Intrinsics.throwUninitializedPropertyAccessException("panelParams");
                                                            c389600F9f4 = null;
                                                        }
                                                        CommonSubscribePanelTask commonSubscribePanelTask8 = c389600F9f4.LIZJ;
                                                        if (commonSubscribePanelTask8 != null && (c389610F9g2 = commonSubscribePanelTask8.LIZIZ) != null) {
                                                            z3 = c389610F9g2.LIZJ;
                                                        } else {
                                                            z3 = true;
                                                        }
                                                        c389600F9f3.LIZLLL = z3;
                                                        C389600F9f c389600F9f5 = c389690F9o.LIZ;
                                                        if (c389600F9f5 == null) {
                                                            Intrinsics.throwUninitializedPropertyAccessException("panelParams");
                                                            c389600F9f5 = null;
                                                        }
                                                        c389600F9f5.LJIIJ = c389690F9o;
                                                        try {
                                                            Boolean bool = Boolean.TRUE;
                                                            C388910F6o.LJIILIIL();
                                                            final ParcelableSnapshotMutableState parcelableSnapshotMutableStateLJ = C388910F6o.LJ(bool, C385960Exz.LIZ);
                                                            C0FTJ c0ftj = new C0FTJ(12, 12, 12);
                                                            ICommonSubscribePlatformService iCommonSubscribePlatformService5 = (ICommonSubscribePlatformService) C808090VgC.LIZ(Reflection.getOrCreateKotlinClass(ICommonSubscribePlatformService.class));
                                                            if (iCommonSubscribePlatformService5 != null) {
                                                                numLJJIIJZLJL = iCommonSubscribePlatformService5.LJJIIJZLJL();
                                                            } else {
                                                                numLJJIIJZLJL = null;
                                                            }
                                                            C389600F9f c389600F9f6 = c389690F9o.LIZ;
                                                            if (c389600F9f6 == null) {
                                                                Intrinsics.throwUninitializedPropertyAccessException("panelParams");
                                                                c389600F9f6 = null;
                                                            }
                                                            C0FTL c0ftl = new C0FTL("60%", null, c0ftj, null, false, 0, new C1EDX() { // from class: X.0F9Y
                                                                @Override // X.C1EDX
                                                                public final Function0<Boolean> LIZ() {
                                                                    return new AObjectS490S0100000_8(c389690F9o, 76);
                                                                }

                                                                @Override // X.C1EDX
                                                                public final Function0<Unit> LIZIZ() {
                                                                    return new AObjectS490S0100000_8(c389690F9o, 75);
                                                                }

                                                                @Override // X.C1EDX
                                                                public final void onShow() {
                                                                    long jLongValue;
                                                                    String str4;
                                                                    String str5;
                                                                    String str6;
                                                                    Map<String, Object> map;
                                                                    String str7;
                                                                    C389610F9g c389610F9g3;
                                                                    ServiceAccount serviceAccount3;
                                                                    ServiceAccount serviceAccount4;
                                                                    C389610F9g c389610F9g4;
                                                                    Long l;
                                                                    C389690F9o c389690F9o2 = c389690F9o;
                                                                    C389600F9f c389600F9f7 = c389690F9o2.LIZ;
                                                                    Integer numValueOf2 = null;
                                                                    if (c389600F9f7 == null) {
                                                                        Intrinsics.throwUninitializedPropertyAccessException("panelParams");
                                                                        c389600F9f7 = null;
                                                                    }
                                                                    CommonSubscribePanelTask commonSubscribePanelTask9 = c389600F9f7.LIZJ;
                                                                    if (commonSubscribePanelTask9 != null && (c389610F9g4 = commonSubscribePanelTask9.LIZIZ) != null && (l = c389610F9g4.LJFF) != null) {
                                                                        jLongValue = l.longValue();
                                                                    } else {
                                                                        jLongValue = 0;
                                                                    }
                                                                    long jLIZIZ = C1F8P.LIZ().LIZIZ() - jLongValue;
                                                                    C389600F9f c389600F9f8 = c389690F9o2.LIZ;
                                                                    if (c389600F9f8 == null) {
                                                                        Intrinsics.throwUninitializedPropertyAccessException("panelParams");
                                                                        c389600F9f8 = null;
                                                                    }
                                                                    SubscribePop subscribePop5 = c389600F9f8.LIZ;
                                                                    if (subscribePop5 != null && (serviceAccount4 = subscribePop5.LIZ) != null) {
                                                                        str4 = serviceAccount4.LIZ;
                                                                    } else {
                                                                        str4 = null;
                                                                    }
                                                                    C389600F9f c389600F9f9 = c389690F9o2.LIZ;
                                                                    if (c389600F9f9 == null) {
                                                                        Intrinsics.throwUninitializedPropertyAccessException("panelParams");
                                                                        c389600F9f9 = null;
                                                                    }
                                                                    SubscribePop subscribePop6 = c389600F9f9.LIZ;
                                                                    if (subscribePop6 != null && (serviceAccount3 = subscribePop6.LIZ) != null) {
                                                                        str5 = serviceAccount3.LIZIZ;
                                                                    } else {
                                                                        str5 = null;
                                                                    }
                                                                    C389600F9f c389600F9f10 = c389690F9o2.LIZ;
                                                                    if (c389600F9f10 == null) {
                                                                        Intrinsics.throwUninitializedPropertyAccessException("panelParams");
                                                                        c389600F9f10 = null;
                                                                    }
                                                                    String str8 = c389600F9f10.LJ;
                                                                    C389600F9f c389600F9f11 = c389690F9o2.LIZ;
                                                                    if (c389600F9f11 == null) {
                                                                        Intrinsics.throwUninitializedPropertyAccessException("panelParams");
                                                                        c389600F9f11 = null;
                                                                    }
                                                                    CommonSubscribePanelTask commonSubscribePanelTask10 = c389600F9f11.LIZJ;
                                                                    if (commonSubscribePanelTask10 != null) {
                                                                        str6 = commonSubscribePanelTask10.LIZ;
                                                                    } else {
                                                                        str6 = null;
                                                                    }
                                                                    Long lValueOf = Long.valueOf(jLIZIZ);
                                                                    C389600F9f c389600F9f12 = c389690F9o2.LIZ;
                                                                    if (c389600F9f12 == null) {
                                                                        Intrinsics.throwUninitializedPropertyAccessException("panelParams");
                                                                        c389600F9f12 = null;
                                                                    }
                                                                    CommonSubscribePanelTask commonSubscribePanelTask11 = c389600F9f12.LIZJ;
                                                                    if (commonSubscribePanelTask11 != null && (c389610F9g3 = commonSubscribePanelTask11.LIZIZ) != null) {
                                                                        map = c389610F9g3.LIZLLL;
                                                                    } else {
                                                                        map = null;
                                                                    }
                                                                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                                                                    if (map != null) {
                                                                        for (Map.Entry<String, Object> entry : map.entrySet()) {
                                                                            C389380F8j.LIZ(entry.getValue(), entry.getKey(), linkedHashMap);
                                                                        }
                                                                    }
                                                                    C389380F8j.LIZIZ("notice_id", str4, linkedHashMap);
                                                                    C389380F8j.LIZIZ("notice_name", str5, linkedHashMap);
                                                                    C389380F8j.LIZIZ("enter_from", str8, linkedHashMap);
                                                                    C389380F8j.LIZIZ("pop_id", str6, linkedHashMap);
                                                                    if (lValueOf != null) {
                                                                        C389380F8j.LIZ(Long.valueOf(lValueOf.longValue()), "trigger_show_duration", linkedHashMap);
                                                                    }
                                                                    C389380F8j.LIZIZ("platform", "kmp", linkedHashMap);
                                                                    C384760Ew3.LIZIZ.onEvent("msg_notice_pop_show", linkedHashMap);
                                                                    C389600F9f c389600F9f13 = c389690F9o2.LIZ;
                                                                    if (c389600F9f13 == null) {
                                                                        Intrinsics.throwUninitializedPropertyAccessException("panelParams");
                                                                        c389600F9f13 = null;
                                                                    }
                                                                    CommonSubscribePanelTask commonSubscribePanelTask12 = c389600F9f13.LIZJ;
                                                                    if (commonSubscribePanelTask12 != null) {
                                                                        str7 = commonSubscribePanelTask12.LIZ;
                                                                    } else {
                                                                        str7 = null;
                                                                    }
                                                                    C389600F9f c389600F9f14 = c389690F9o2.LIZ;
                                                                    if (c389600F9f14 == null) {
                                                                        Intrinsics.throwUninitializedPropertyAccessException("panelParams");
                                                                        c389600F9f14 = null;
                                                                    }
                                                                    SubscribePop subscribePop7 = c389600F9f14.LIZ;
                                                                    if (subscribePop7 != null) {
                                                                        numValueOf2 = Integer.valueOf(subscribePop7.LIZJ);
                                                                    }
                                                                    LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                                                                    C0F9M.LIZIZ(str7, "pop_id", linkedHashMap2);
                                                                    C0F9M.LIZIZ(numValueOf2, "pop_type", linkedHashMap2);
                                                                    C0F9M.LIZ("subscribe_pop_show", linkedHashMap2);
                                                                }

                                                                @Override // X.C1EDX
                                                                public final void onHide() {
                                                                    ServiceAccount serviceAccount3;
                                                                    String str4;
                                                                    Integer numValueOf2;
                                                                    String str5;
                                                                    Map<String, Object> map;
                                                                    C389610F9g c389610F9g3;
                                                                    Subcategory subcategory;
                                                                    SubscribeChannel subscribeChannel;
                                                                    String str6;
                                                                    String str7;
                                                                    ArrayList<SubscribeChannel> arrayList3;
                                                                    SubscribeChannel next;
                                                                    Subcategory next2;
                                                                    C389690F9o c389690F9o2 = c389690F9o;
                                                                    c389690F9o2.getClass();
                                                                    CoroutineScope coroutineScope3 = C0F81.LIZ;
                                                                    StringBuilder sb4 = StringBuilderCache.get();
                                                                    sb4.append("hidePanel: ");
                                                                    sb4.append("");
                                                                    C0F81.LIZIZ(StringBuilderCache.release(sb4), false);
                                                                    if (Intrinsics.areEqual("", "inner_click_bg")) {
                                                                        C389600F9f c389600F9f7 = c389690F9o2.LIZ;
                                                                        if (c389600F9f7 == null) {
                                                                            Intrinsics.throwUninitializedPropertyAccessException("panelParams");
                                                                            c389600F9f7 = null;
                                                                        }
                                                                        c389600F9f7.getClass();
                                                                        c389600F9f7.LJFF = "click_mask";
                                                                    } else if (Intrinsics.areEqual("", "inner_back_press")) {
                                                                        C389600F9f c389600F9f8 = c389690F9o2.LIZ;
                                                                        if (c389600F9f8 == null) {
                                                                            Intrinsics.throwUninitializedPropertyAccessException("panelParams");
                                                                            c389600F9f8 = null;
                                                                        }
                                                                        c389600F9f8.getClass();
                                                                        c389600F9f8.LJFF = "android_back";
                                                                    }
                                                                    C389600F9f c389600F9f9 = c389690F9o2.LIZ;
                                                                    if (c389600F9f9 == null) {
                                                                        Intrinsics.throwUninitializedPropertyAccessException("panelParams");
                                                                        c389600F9f9 = null;
                                                                    }
                                                                    if (c389600F9f9.LJII) {
                                                                        C389600F9f c389600F9f10 = c389690F9o2.LIZ;
                                                                        if (c389600F9f10 == null) {
                                                                            Intrinsics.throwUninitializedPropertyAccessException("panelParams");
                                                                            c389600F9f10 = null;
                                                                        }
                                                                        CommonSubscribePanelTask commonSubscribePanelTask9 = c389600F9f10.LIZJ;
                                                                        if (commonSubscribePanelTask9 != null) {
                                                                            commonSubscribePanelTask9.LIZ(-2004, "面板关闭");
                                                                        }
                                                                    }
                                                                    C389600F9f c389600F9f11 = c389690F9o2.LIZ;
                                                                    if (c389600F9f11 == null) {
                                                                        Intrinsics.throwUninitializedPropertyAccessException("panelParams");
                                                                        c389600F9f11 = null;
                                                                    }
                                                                    ServiceAccount serviceAccount4 = c389600F9f11.LIZIZ;
                                                                    C389600F9f c389600F9f12 = c389690F9o2.LIZ;
                                                                    if (c389600F9f12 == null) {
                                                                        Intrinsics.throwUninitializedPropertyAccessException("panelParams");
                                                                        c389600F9f12 = null;
                                                                    }
                                                                    if (c389600F9f12.LJIIIZ == null) {
                                                                        serviceAccount3 = serviceAccount4;
                                                                    } else {
                                                                        C389600F9f c389600F9f13 = c389690F9o2.LIZ;
                                                                        if (c389600F9f13 == null) {
                                                                            Intrinsics.throwUninitializedPropertyAccessException("panelParams");
                                                                            c389600F9f13 = null;
                                                                        }
                                                                        SubscribePop subscribePop5 = c389600F9f13.LIZ;
                                                                        if (subscribePop5 != null) {
                                                                            serviceAccount3 = subscribePop5.LIZ;
                                                                        } else {
                                                                            serviceAccount3 = null;
                                                                        }
                                                                    }
                                                                    if (serviceAccount4 != null && serviceAccount3 != null) {
                                                                        LinkedHashMap linkedHashMap = new LinkedHashMap();
                                                                        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                                                                        ArrayList<Subcategory> arrayList4 = serviceAccount3.LIZLLL;
                                                                        if (arrayList4 != null) {
                                                                            Iterator<Subcategory> it2 = arrayList4.iterator();
                                                                            while (it2.hasNext()) {
                                                                                Subcategory next3 = it2.next();
                                                                                ArrayList<Subcategory> arrayList5 = serviceAccount4.LIZLLL;
                                                                                if (arrayList5 != null) {
                                                                                    Iterator<Subcategory> it3 = arrayList5.iterator();
                                                                                    while (true) {
                                                                                        if (it3.hasNext()) {
                                                                                            next2 = it3.next();
                                                                                            if (Intrinsics.areEqual(next2.LIZ, next3.LIZ)) {
                                                                                                break;
                                                                                            }
                                                                                        } else {
                                                                                            next2 = null;
                                                                                            break;
                                                                                        }
                                                                                    }
                                                                                    subcategory = next2;
                                                                                } else {
                                                                                    subcategory = null;
                                                                                }
                                                                                ArrayList<SubscribeChannel> arrayList6 = next3.LJFF;
                                                                                if (arrayList6 != null) {
                                                                                    Iterator<SubscribeChannel> it4 = arrayList6.iterator();
                                                                                    while (it4.hasNext()) {
                                                                                        SubscribeChannel next4 = it4.next();
                                                                                        if (subcategory != null && (arrayList3 = subcategory.LJFF) != null) {
                                                                                            Iterator<SubscribeChannel> it5 = arrayList3.iterator();
                                                                                            while (true) {
                                                                                                if (it5.hasNext()) {
                                                                                                    next = it5.next();
                                                                                                    if (Intrinsics.areEqual(next.LIZ, next4.LIZ)) {
                                                                                                        break;
                                                                                                    }
                                                                                                } else {
                                                                                                    next = null;
                                                                                                    break;
                                                                                                }
                                                                                            }
                                                                                            subscribeChannel = next;
                                                                                        } else {
                                                                                            subscribeChannel = null;
                                                                                        }
                                                                                        StringBuilder sb5 = StringBuilderCache.get();
                                                                                        sb5.append(next3.LIZ);
                                                                                        sb5.append('_');
                                                                                        sb5.append(next4.LIZ);
                                                                                        String strRelease = StringBuilderCache.release(sb5);
                                                                                        if (C389380F8j.LJI(next4)) {
                                                                                            str6 = "confirm";
                                                                                        } else {
                                                                                            str6 = "cancel";
                                                                                        }
                                                                                        linkedHashMap.put(strRelease, str6);
                                                                                        if (C389380F8j.LJI(next4) == C389380F8j.LJI(subscribeChannel)) {
                                                                                            str7 = "hold";
                                                                                        } else {
                                                                                            str7 = "change";
                                                                                        }
                                                                                        linkedHashMap2.put(strRelease, str7);
                                                                                    }
                                                                                }
                                                                            }
                                                                        }
                                                                        C389600F9f c389600F9f14 = c389690F9o2.LIZ;
                                                                        if (c389600F9f14 == null) {
                                                                            Intrinsics.throwUninitializedPropertyAccessException("panelParams");
                                                                            c389600F9f14 = null;
                                                                        }
                                                                        String str8 = c389600F9f14.LJ;
                                                                        C389600F9f c389600F9f15 = c389690F9o2.LIZ;
                                                                        if (c389600F9f15 == null) {
                                                                            Intrinsics.throwUninitializedPropertyAccessException("panelParams");
                                                                            c389600F9f15 = null;
                                                                        }
                                                                        CommonSubscribePanelTask commonSubscribePanelTask10 = c389600F9f15.LIZJ;
                                                                        if (commonSubscribePanelTask10 != null) {
                                                                            str5 = commonSubscribePanelTask10.LIZ;
                                                                        } else {
                                                                            str5 = null;
                                                                        }
                                                                        C389600F9f c389600F9f16 = c389690F9o2.LIZ;
                                                                        if (c389600F9f16 == null) {
                                                                            Intrinsics.throwUninitializedPropertyAccessException("panelParams");
                                                                            c389600F9f16 = null;
                                                                        }
                                                                        CommonSubscribePanelTask commonSubscribePanelTask11 = c389600F9f16.LIZJ;
                                                                        if (commonSubscribePanelTask11 != null && (c389610F9g3 = commonSubscribePanelTask11.LIZIZ) != null) {
                                                                            map = c389610F9g3.LIZLLL;
                                                                        } else {
                                                                            map = null;
                                                                        }
                                                                        String str9 = serviceAccount3.LIZ;
                                                                        String str10 = serviceAccount3.LIZIZ;
                                                                        LinkedHashMap linkedHashMap3 = new LinkedHashMap();
                                                                        if (map != null) {
                                                                            for (Map.Entry<String, Object> entry : map.entrySet()) {
                                                                                C389380F8j.LIZ(entry.getValue(), entry.getKey(), linkedHashMap3);
                                                                            }
                                                                        }
                                                                        C389380F8j.LIZIZ("notice_id", str9, linkedHashMap3);
                                                                        C389380F8j.LIZIZ("notice_name", str10, linkedHashMap3);
                                                                        C389380F8j.LIZIZ("enter_from", str8, linkedHashMap3);
                                                                        C389380F8j.LIZIZ("pop_id", str5, linkedHashMap3);
                                                                        C389380F8j.LIZJ("click_target_status", linkedHashMap3, linkedHashMap);
                                                                        C389380F8j.LIZJ("is_click_target_change", linkedHashMap3, linkedHashMap2);
                                                                        C384760Ew3.LIZIZ.onEvent("msg_notice_pop_click", linkedHashMap3);
                                                                    }
                                                                    C389600F9f c389600F9f17 = c389690F9o2.LIZ;
                                                                    if (c389600F9f17 == null) {
                                                                        Intrinsics.throwUninitializedPropertyAccessException("panelParams");
                                                                        c389600F9f17 = null;
                                                                    }
                                                                    CommonSubscribePanelTask commonSubscribePanelTask12 = c389600F9f17.LIZJ;
                                                                    if (commonSubscribePanelTask12 != null) {
                                                                        str4 = commonSubscribePanelTask12.LIZ;
                                                                    } else {
                                                                        str4 = null;
                                                                    }
                                                                    C389600F9f c389600F9f18 = c389690F9o2.LIZ;
                                                                    if (c389600F9f18 == null) {
                                                                        Intrinsics.throwUninitializedPropertyAccessException("panelParams");
                                                                        c389600F9f18 = null;
                                                                    }
                                                                    SubscribePop subscribePop6 = c389600F9f18.LIZ;
                                                                    if (subscribePop6 != null) {
                                                                        numValueOf2 = Integer.valueOf(subscribePop6.LIZJ);
                                                                    } else {
                                                                        numValueOf2 = null;
                                                                    }
                                                                    C389600F9f c389600F9f19 = c389690F9o2.LIZ;
                                                                    if (c389600F9f19 == null) {
                                                                        Intrinsics.throwUninitializedPropertyAccessException("panelParams");
                                                                        c389600F9f19 = null;
                                                                    }
                                                                    String exitMethod = c389600F9f19.LJFF;
                                                                    Intrinsics.checkNotNullParameter(exitMethod, "exitMethod");
                                                                    LinkedHashMap linkedHashMap4 = new LinkedHashMap();
                                                                    C0F9M.LIZIZ(str4, "pop_id", linkedHashMap4);
                                                                    C0F9M.LIZIZ(numValueOf2, "pop_type", linkedHashMap4);
                                                                    C0F9M.LIZIZ(exitMethod, "exit_method", linkedHashMap4);
                                                                    C0F9M.LIZ("subscribe_pop_close", linkedHashMap4);
                                                                }
                                                            }, new C0FTX(bool, bool, numLJJIIJZLJL, Boolean.valueOf(c389600F9f6.LIZLLL), null, 16), 14330);
                                                            C389600F9f c389600F9f7 = c389690F9o.LIZ;
                                                            if (c389600F9f7 == null) {
                                                                Intrinsics.throwUninitializedPropertyAccessException("panelParams");
                                                                c389600F9f7 = null;
                                                            }
                                                            if (c389600F9f7.LJI) {
                                                                C389600F9f c389600F9f8 = c389690F9o.LIZ;
                                                                if (c389600F9f8 == null) {
                                                                    Intrinsics.throwUninitializedPropertyAccessException("panelParams");
                                                                    c389600F9f8 = null;
                                                                }
                                                                String strLIZ = C2219751BnW.LIZ(new ComposableLambdaImpl(-503240328, new AObjectS734S0100000_8(c389690F9o, 19), true), c0ftl);
                                                                c389600F9f8.getClass();
                                                                Intrinsics.checkNotNullParameter(strLIZ, "<set-?>");
                                                                c389600F9f8.LJIIIIZZ = strLIZ;
                                                            } else {
                                                                C389600F9f c389600F9f9 = c389690F9o.LIZ;
                                                                if (c389600F9f9 == null) {
                                                                    Intrinsics.throwUninitializedPropertyAccessException("panelParams");
                                                                    c389600F9f9 = null;
                                                                }
                                                                String strLIZIZ = C2219741BnV.LIZIZ(new ComposableLambdaImpl(-931274488, new AObjectS220S0300000_8(c389690F9o, parcelableSnapshotMutableStateLJ, c0ftl, 2), true), c0ftl);
                                                                c389600F9f9.getClass();
                                                                Intrinsics.checkNotNullParameter(strLIZIZ, "<set-?>");
                                                                c389600F9f9.LJIIIIZZ = strLIZIZ;
                                                            }
                                                            C389600F9f c389600F9f10 = c389690F9o.LIZ;
                                                            if (c389600F9f10 == null) {
                                                                Intrinsics.throwUninitializedPropertyAccessException("panelParams");
                                                                c389600F9f10 = null;
                                                            }
                                                            if (c389600F9f10.LJIIIIZZ.length() != 0) {
                                                                return;
                                                            } else {
                                                                str2 = "composeId is empty";
                                                            }
                                                        } catch (Exception e) {
                                                            CatcherTrace.reportThrowable(e, "c.b.km.touch_infra.commonsubscibe.ui_layer.pa.com237", "span", "java/lang/Exception", ProfileManager.VERSION);
                                                            str2 = "show 方法 crash";
                                                        }
                                                    }
                                                    commonSubscribePanelTask7.LIZ(0, str2);
                                                    return;
                                                }
                                                return;
                                            }
                                        } else if (i3 == SubscribePopType.NOTICE_X_POP.getValue()) {
                                        }
                                    }
                                    commonSubscribePanelTask6.LJFF(-2002, "面板数据不合法");
                                    return;
                                }
                                commonSubscribePanelTask6.LJFF(-2001, "status_code != 0");
                            }
                        };
                        Intrinsics.checkNotNullParameter(popId, "popId");
                        Ref.BooleanRef booleanRef = new Ref.BooleanRef();
                        long jLIZIZ = C1F8P.LIZ().LIZIZ();
                        C0F9U c0f9u = (C0F9U) C0F9T.LIZ.getValue();
                        AObjectS0S1200100_8 aObjectS0S1200100_8 = new AObjectS0S1200100_8(jLIZIZ, (C0F9Z) r11, popId, booleanRef, 3);
                        AObjectS0S1200100_8 aObjectS0S1200100_82 = new AObjectS0S1200100_8(jLIZIZ, (C0F9Z) r11, popId, booleanRef, 4);
                        c0f9u.getClass();
                        HashMap map = new HashMap();
                        map.put("pop_id", popId);
                        Ref.ObjectRef objectRef = new Ref.ObjectRef();
                        Deferred deferredAsync$default = BuildersKt__Builders_commonKt.async$default((CoroutineScope) c0f9u.LIZ.getValue(), null, null, new CommonSubscribeRequestApi$subscribePopGet$$inlined$kmpNetworkGet$default$1(map, "https://aweme.snssdk.com/aweme/v1/common/subscribe/pop/get/", objectRef, null, aObjectS0S1200100_8, aObjectS0S1200100_82, null), 3, null);
                        deferredAsync$default.invokeOnCompletion(new AObjectS299S0100000_8(objectRef, 14));
                        commonSubscribePanelTask6.LJFF = deferredAsync$default;
                    }
                }
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
