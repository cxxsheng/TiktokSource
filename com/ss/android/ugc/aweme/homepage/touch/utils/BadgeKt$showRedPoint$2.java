package com.ss.android.ugc.aweme.homepage.touch.utils;

import X.C1021060cZJ;
import X.C1021360cZn;
import X.C1021380cZp;
import X.C1790480waJ;
import X.C853280XSp;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.api.tab.ability.IHomeTabAbilityCommon;
import com.ss.android.ugc.aweme.homepage.touch.DismissReason;
import com.xiaomi.camera.sdk.BuildConfig;
import java.util.List;
import java.util.Map;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS55S0200100_9;
import kotlin.jvm.internal.ALambdaS73S0201000_23;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.MainCoroutineDispatcher;

@DebugMetadata(c = "com.ss.android.ugc.aweme.homepage.touch.utils.BadgeKt$showRedPoint$2", f = "Badge.kt", i = {0, 0, 0, 0}, l = {61}, m = "invokeSuspend", n = {"mobParams", "pzStrategies", "style", "textDowngrade"}, s = {"L$0", "L$1", "L$2", "Z$0"})
/* loaded from: classes17.dex */
public final class BadgeKt$showRedPoint$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Integer>, Object> {
    public final /* synthetic */ Function1<C1021060cZJ, Boolean> $checkEntityShowing;
    public final /* synthetic */ Map<String, String> $clientMobParams;
    public final /* synthetic */ C1021060cZJ $entity;
    public final /* synthetic */ int $id;
    public final /* synthetic */ Function2<C1021060cZJ, Boolean, Map<String, Object>> $mobBizExtra;
    public final /* synthetic */ Function2<C1021060cZJ, Long, Map<String, Object>> $mobCallback;
    public final /* synthetic */ Function2<C1021060cZJ, DismissReason, Unit> $onDismiss;
    public final /* synthetic */ Function2<C1021060cZJ, Integer, Unit> $onDowngrade;
    public final /* synthetic */ String $tabId;
    public final /* synthetic */ IHomeTabAbilityCommon $this_showRedPoint;
    public int I$0;
    public Object L$0;
    public Object L$1;
    public Object L$2;
    public Object L$3;
    public Object L$4;
    public Object L$5;
    public boolean Z$0;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public BadgeKt$showRedPoint$2(C1021060cZJ c1021060cZJ, Map<String, String> map, Function2<? super C1021060cZJ, ? super Boolean, ? extends Map<String, ? extends Object>> function2, String str, Function2<? super C1021060cZJ, ? super Long, ? extends Map<String, ? extends Object>> function22, int i, IHomeTabAbilityCommon iHomeTabAbilityCommon, Function1<? super C1021060cZJ, Boolean> function1, Function2<? super C1021060cZJ, ? super DismissReason, Unit> function23, Function2<? super C1021060cZJ, ? super Integer, Unit> function24, Continuation<? super BadgeKt$showRedPoint$2> continuation) {
        super(2, continuation);
        this.$entity = c1021060cZJ;
        this.$clientMobParams = map;
        this.$mobBizExtra = function2;
        this.$tabId = str;
        this.$mobCallback = function22;
        this.$id = i;
        this.$this_showRedPoint = iHomeTabAbilityCommon;
        this.$checkEntityShowing = function1;
        this.$onDismiss = function23;
        this.$onDowngrade = function24;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new BadgeKt$showRedPoint$2(this.$entity, this.$clientMobParams, this.$mobBizExtra, this.$tabId, this.$mobCallback, this.$id, this.$this_showRedPoint, this.$checkEntityShowing, this.$onDismiss, this.$onDowngrade, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Integer> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.homepage.touch.utils.BadgeKt$showRedPoint$2$1", f = "Badge.kt", i = {}, l = {120, BuildConfig.VERSION_CODE}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.homepage.touch.utils.BadgeKt$showRedPoint$2$1, reason: invalid class name */
    /* loaded from: classes2.dex */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ Function1<C1021060cZJ, Boolean> $checkEntityShowing;
        public final /* synthetic */ long $duration;
        public final /* synthetic */ C1021060cZJ $entity;
        public final /* synthetic */ int $id;
        public final /* synthetic */ Function2<C1021060cZJ, DismissReason, Unit> $onDismiss;
        public final /* synthetic */ String $tabId;
        public final /* synthetic */ IHomeTabAbilityCommon $this_showRedPoint;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public AnonymousClass1(int i, long j, IHomeTabAbilityCommon iHomeTabAbilityCommon, String str, C1021060cZJ c1021060cZJ, Function1<? super C1021060cZJ, Boolean> function1, Function2<? super C1021060cZJ, ? super DismissReason, Unit> function2, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$id = i;
            this.$duration = j;
            this.$this_showRedPoint = iHomeTabAbilityCommon;
            this.$tabId = str;
            this.$entity = c1021060cZJ;
            this.$checkEntityShowing = function1;
            this.$onDismiss = function2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$id, this.$duration, this.$this_showRedPoint, this.$tabId, this.$entity, this.$checkEntityShowing, this.$onDismiss, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @DebugMetadata(c = "com.ss.android.ugc.aweme.homepage.touch.utils.BadgeKt$showRedPoint$2$1$1", f = "Badge.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        /* renamed from: com.ss.android.ugc.aweme.homepage.touch.utils.BadgeKt$showRedPoint$2$1$1, reason: invalid class name and collision with other inner class name */
        public static final class C02611 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            public final /* synthetic */ Function1<C1021060cZJ, Boolean> $checkEntityShowing;
            public final /* synthetic */ long $duration;
            public final /* synthetic */ C1021060cZJ $entity;
            public final /* synthetic */ int $id;
            public final /* synthetic */ Function2<C1021060cZJ, DismissReason, Unit> $onDismiss;
            public final /* synthetic */ String $tabId;
            public final /* synthetic */ IHomeTabAbilityCommon $this_showRedPoint;
            public int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public C02611(IHomeTabAbilityCommon iHomeTabAbilityCommon, String str, C1021060cZJ c1021060cZJ, Function1<? super C1021060cZJ, Boolean> function1, int i, long j, Function2<? super C1021060cZJ, ? super DismissReason, Unit> function2, Continuation<? super C02611> continuation) {
                super(2, continuation);
                this.$this_showRedPoint = iHomeTabAbilityCommon;
                this.$tabId = str;
                this.$entity = c1021060cZJ;
                this.$checkEntityShowing = function1;
                this.$id = i;
                this.$duration = j;
                this.$onDismiss = function2;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C02611(this.$this_showRedPoint, this.$tabId, this.$entity, this.$checkEntityShowing, this.$id, this.$duration, this.$onDismiss, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Function1<C1021060cZJ, Boolean> function1;
                IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label == 0) {
                    ResultKt.throwOnFailure(obj);
                    if (Intrinsics.areEqual(this.$this_showRedPoint.getComponentId(this.$tabId, 1), this.$entity.LIZ) && ((function1 = this.$checkEntityShowing) == null || function1.invoke(this.$entity).booleanValue())) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append('[');
                        sb.append(this.$id);
                        sb.append("]showRedPoint, TIMEOUT_DISMISS(");
                        sb.append(this.$duration);
                        sb.append("s) <<<");
                        ALog.d("MsgReachUtils", StringBuilderCache.release(sb));
                        this.$this_showRedPoint.hideRedPointOrBadge(this.$tabId, 0, true);
                        Function2<C1021060cZJ, DismissReason, Unit> function2 = this.$onDismiss;
                        if (function2 != null) {
                            function2.invoke(this.$entity, DismissReason.Timeout);
                        }
                    }
                    return Unit.INSTANCE;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i != 1) {
                    if (i == 2) {
                        ResultKt.throwOnFailure(obj);
                        return Unit.INSTANCE;
                    }
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            } else {
                ResultKt.throwOnFailure(obj);
                StringBuilder sb = StringBuilderCache.get();
                sb.append('[');
                sb.append(this.$id);
                sb.append("]showRedPoint, setTimeout ");
                sb.append(this.$duration);
                sb.append("s >>>");
                ALog.d("MsgReachUtils", StringBuilderCache.release(sb));
                long j = this.$duration * 1000;
                this.label = 1;
                if (DelayKt.delay(j, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            MainCoroutineDispatcher main = Dispatchers.getMain();
            C02611 c02611 = new C02611(this.$this_showRedPoint, this.$tabId, this.$entity, this.$checkEntityShowing, this.$id, this.$duration, this.$onDismiss, null);
            this.label = 2;
            if (BuildersKt.withContext(main, c02611, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
            return Unit.INSTANCE;
        }
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.homepage.touch.utils.BadgeKt$showRedPoint$2$2", f = "Badge.kt", i = {}, l = {137, 138}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.homepage.touch.utils.BadgeKt$showRedPoint$2$2, reason: invalid class name */
    /* loaded from: classes2.dex */
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ Function1<C1021060cZJ, Boolean> $checkEntityShowing;
        public final /* synthetic */ Map<String, String> $clientMobParams;
        public final /* synthetic */ long $downgradeTime;
        public final /* synthetic */ C1021060cZJ $entity;
        public final /* synthetic */ int $id;
        public final /* synthetic */ Function2<C1021060cZJ, Boolean, Map<String, Object>> $mobBizExtra;
        public final /* synthetic */ Function2<C1021060cZJ, Long, Map<String, Object>> $mobCallback;
        public final /* synthetic */ Function2<C1021060cZJ, Integer, Unit> $onDowngrade;
        public final /* synthetic */ List<C1790480waJ> $pzStrategies;
        public final /* synthetic */ String $tabId;
        public final /* synthetic */ IHomeTabAbilityCommon $this_showRedPoint;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public AnonymousClass2(int i, long j, IHomeTabAbilityCommon iHomeTabAbilityCommon, String str, C1021060cZJ c1021060cZJ, Function1<? super C1021060cZJ, Boolean> function1, Map<String, String> map, Function2<? super C1021060cZJ, ? super Boolean, ? extends Map<String, ? extends Object>> function2, List<C1790480waJ> list, Function2<? super C1021060cZJ, ? super Long, ? extends Map<String, ? extends Object>> function22, Function2<? super C1021060cZJ, ? super Integer, Unit> function23, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$id = i;
            this.$downgradeTime = j;
            this.$this_showRedPoint = iHomeTabAbilityCommon;
            this.$tabId = str;
            this.$entity = c1021060cZJ;
            this.$checkEntityShowing = function1;
            this.$clientMobParams = map;
            this.$mobBizExtra = function2;
            this.$pzStrategies = list;
            this.$mobCallback = function22;
            this.$onDowngrade = function23;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(this.$id, this.$downgradeTime, this.$this_showRedPoint, this.$tabId, this.$entity, this.$checkEntityShowing, this.$clientMobParams, this.$mobBizExtra, this.$pzStrategies, this.$mobCallback, this.$onDowngrade, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @DebugMetadata(c = "com.ss.android.ugc.aweme.homepage.touch.utils.BadgeKt$showRedPoint$2$2$1", f = "Badge.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        /* renamed from: com.ss.android.ugc.aweme.homepage.touch.utils.BadgeKt$showRedPoint$2$2$1, reason: invalid class name */
        public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            public final /* synthetic */ Function1<C1021060cZJ, Boolean> $checkEntityShowing;
            public final /* synthetic */ Map<String, String> $clientMobParams;
            public final /* synthetic */ long $downgradeTime;
            public final /* synthetic */ C1021060cZJ $entity;
            public final /* synthetic */ int $id;
            public final /* synthetic */ Function2<C1021060cZJ, Boolean, Map<String, Object>> $mobBizExtra;
            public final /* synthetic */ Function2<C1021060cZJ, Long, Map<String, Object>> $mobCallback;
            public final /* synthetic */ Function2<C1021060cZJ, Integer, Unit> $onDowngrade;
            public final /* synthetic */ List<C1790480waJ> $pzStrategies;
            public final /* synthetic */ String $tabId;
            public final /* synthetic */ IHomeTabAbilityCommon $this_showRedPoint;
            public int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public AnonymousClass1(IHomeTabAbilityCommon iHomeTabAbilityCommon, String str, C1021060cZJ c1021060cZJ, Function1<? super C1021060cZJ, Boolean> function1, int i, long j, Map<String, String> map, Function2<? super C1021060cZJ, ? super Boolean, ? extends Map<String, ? extends Object>> function2, List<C1790480waJ> list, Function2<? super C1021060cZJ, ? super Long, ? extends Map<String, ? extends Object>> function22, Function2<? super C1021060cZJ, ? super Integer, Unit> function23, Continuation<? super AnonymousClass1> continuation) {
                super(2, continuation);
                this.$this_showRedPoint = iHomeTabAbilityCommon;
                this.$tabId = str;
                this.$entity = c1021060cZJ;
                this.$checkEntityShowing = function1;
                this.$id = i;
                this.$downgradeTime = j;
                this.$clientMobParams = map;
                this.$mobBizExtra = function2;
                this.$pzStrategies = list;
                this.$mobCallback = function22;
                this.$onDowngrade = function23;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AnonymousClass1(this.$this_showRedPoint, this.$tabId, this.$entity, this.$checkEntityShowing, this.$id, this.$downgradeTime, this.$clientMobParams, this.$mobBizExtra, this.$pzStrategies, this.$mobCallback, this.$onDowngrade, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Function1<C1021060cZJ, Boolean> function1;
                Map<String, Object> mapInvoke;
                IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label == 0) {
                    ResultKt.throwOnFailure(obj);
                    if (Intrinsics.areEqual(this.$this_showRedPoint.getComponentId(this.$tabId, 1), this.$entity.LIZ) && ((function1 = this.$checkEntityShowing) == null || function1.invoke(this.$entity).booleanValue())) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append('[');
                        sb.append(this.$id);
                        sb.append("]showRedPoint, TIMEOUT_DOWNGRADE(");
                        sb.append(this.$downgradeTime);
                        sb.append("s) <<<");
                        ALog.d("MsgReachUtils", StringBuilderCache.release(sb));
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        Map<String, String> mapLIZIZ = C1021360cZn.LIZIZ(this.$entity, this.$clientMobParams);
                        ALambdaS55S0200100_9 aLambdaS55S0200100_9 = new ALambdaS55S0200100_9(this.$mobCallback, this.$entity, jCurrentTimeMillis, 0);
                        Function2<C1021060cZJ, Boolean, Map<String, Object>> function2 = this.$mobBizExtra;
                        if (function2 != null) {
                            mapInvoke = function2.invoke(this.$entity, Boxing.boxBoolean(true));
                        } else {
                            mapInvoke = null;
                        }
                        C853280XSp c853280XSp = new C853280XSp(mapLIZIZ, aLambdaS55S0200100_9, null, mapInvoke, 4);
                        C1021060cZJ c1021060cZJ = this.$entity;
                        C1021380cZp.LIZ(this.$this_showRedPoint, this.$tabId, c1021060cZJ.LIZ, new ALambdaS73S0201000_23(this.$id, (int) this.$onDowngrade, (Function2<? super C1021060cZJ, ? super Integer, Unit>) c1021060cZJ, (C1021060cZJ) 2), c853280XSp, this.$pzStrategies);
                    }
                    return Unit.INSTANCE;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i != 1) {
                    if (i == 2) {
                        ResultKt.throwOnFailure(obj);
                        return Unit.INSTANCE;
                    }
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            } else {
                ResultKt.throwOnFailure(obj);
                StringBuilder sb = StringBuilderCache.get();
                sb.append('[');
                sb.append(this.$id);
                sb.append("]showRedPoint, setDowngradeTimeout ");
                sb.append(this.$downgradeTime);
                sb.append("s >>>");
                ALog.d("MsgReachUtils", StringBuilderCache.release(sb));
                long j = this.$downgradeTime * 1000;
                this.label = 1;
                if (DelayKt.delay(j, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            MainCoroutineDispatcher main = Dispatchers.getMain();
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$this_showRedPoint, this.$tabId, this.$entity, this.$checkEntityShowing, this.$id, this.$downgradeTime, this.$clientMobParams, this.$mobBizExtra, this.$pzStrategies, this.$mobCallback, this.$onDowngrade, null);
            this.label = 2;
            if (BuildersKt.withContext(main, anonymousClass1, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:83:0x0286  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r34) {
        /*
            Method dump skipped, instructions count: 919
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.homepage.touch.utils.BadgeKt$showRedPoint$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
