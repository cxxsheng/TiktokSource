package com.bytedance.android.ug.expore.widget.desktopguide;

import X.C425901eQ;
import X.C537910KwU;
import X.C537920KwV;
import android.content.Context;
import com.bytedance.android.ug.expore.widget.desktopguide.DesktopIconMiniGameAction;
import com.bytedance.android.ug.expore.widget.minigame.GamePromotion;
import com.bytedance.android.ug.expore.widget.minigame.GetPromotionInfoResp;
import com.bytedance.android.ug.expore.widget.minigame.MiniGameWidgetApi;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.bytedance.memoryx.StringBuilderCache;
import com.example.ug.explore.api.keva.MiniGameWidgetKevaManager;
import com.example.ug.explore.api.widget.AppWidgetKey;
import com.example.ug.explore.api.widget.utils.InstallStatusUtil;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashSet;
import kotlin.Lazy;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.SafeContinuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Deferred;

@DebugMetadata(c = "com.bytedance.android.ug.expore.widget.desktopguide.DesktopIconMiniGameAction$getWidgetBubble$1", f = "DesktopIconMiniGameProvider.kt", i = {}, l = {344}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes5.dex */
public final class DesktopIconMiniGameAction$getWidgetBubble$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Ref.ObjectRef<C537920KwV> $bubble;
    public final /* synthetic */ Ref.BooleanRef $isConsumed;
    public final /* synthetic */ C537910KwU $widgetData;
    public /* synthetic */ Object L$0;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DesktopIconMiniGameAction$getWidgetBubble$1(Ref.ObjectRef<C537920KwV> objectRef, C537910KwU c537910KwU, Ref.BooleanRef booleanRef, Continuation<? super DesktopIconMiniGameAction$getWidgetBubble$1> continuation) {
        super(2, continuation);
        this.$bubble = objectRef;
        this.$widgetData = c537910KwU;
        this.$isConsumed = booleanRef;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        DesktopIconMiniGameAction$getWidgetBubble$1 desktopIconMiniGameAction$getWidgetBubble$1 = new DesktopIconMiniGameAction$getWidgetBubble$1(this.$bubble, this.$widgetData, this.$isConsumed, continuation);
        desktopIconMiniGameAction$getWidgetBubble$1.L$0 = obj;
        return desktopIconMiniGameAction$getWidgetBubble$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Ref.ObjectRef<C537920KwV> objectRef;
        T t2;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
                objectRef = (Ref.ObjectRef) this.L$0;
                ResultKt.throwOnFailure(obj);
                t2 = obj;
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            ResultKt.throwOnFailure(obj);
            CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
            objectRef = this.$bubble;
            Deferred deferredAsync$default = BuildersKt__Builders_commonKt.async$default(coroutineScope, null, null, new AnonymousClass1(this.$widgetData, null), 3, null);
            this.L$0 = objectRef;
            this.label = 1;
            Object objAwait = deferredAsync$default.await(this);
            t2 = objAwait;
            if (objAwait == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        objectRef.element = t2;
        if (this.$bubble.element != null) {
            Lazy lazy = MiniGameWidgetKevaManager.LIZ;
            if (MiniGameWidgetKevaManager.LIZLLL(this.$widgetData.LIZJ(), this.$bubble.element.LIZ())) {
                this.$isConsumed.element = true;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("getWidgetBubble ");
                sb.append(this.$widgetData.LJFF());
                sb.append(" is Consumed key:");
                sb.append(this.$bubble.element.LIZ());
                ALog.i("DesktopIconMiniGameAction", StringBuilderCache.release(sb));
                this.$bubble.element = null;
            }
        }
        return Unit.INSTANCE;
    }

    @DebugMetadata(c = "com.bytedance.android.ug.expore.widget.desktopguide.DesktopIconMiniGameAction$getWidgetBubble$1$1", f = "DesktopIconMiniGameProvider.kt", i = {}, l = {344}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.bytedance.android.ug.expore.widget.desktopguide.DesktopIconMiniGameAction$getWidgetBubble$1$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super C537920KwV>, Object> {
        public final /* synthetic */ C537910KwU $widgetData;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(C537910KwU c537910KwU, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$widgetData = c537910KwU;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$widgetData, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super C537920KwV> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            LinkedHashSet linkedHashSet;
            String strLIZJ;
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
                DesktopIconMiniGameAction desktopIconMiniGameAction = DesktopIconMiniGameAction.g;
                final C537910KwU c537910KwU = this.$widgetData;
                this.label = 1;
                desktopIconMiniGameAction.getClass();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("getWidgetBubbleInfo widgetId:");
                sb.append(c537910KwU.LJFF());
                sb.append(", mpId:");
                sb.append(c537910KwU.LIZJ());
                ALog.i("DesktopIconMiniGameAction", StringBuilderCache.release(sb));
                MiniGameWidgetApi miniGameWidgetApi = (MiniGameWidgetApi) RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).createBuilder("https://minigame.zijieapi.com").build().create(MiniGameWidgetApi.class);
                final SafeContinuation safeContinuation = new SafeContinuation(IntrinsicsKt__IntrinsicsJvmKt.intercepted(this));
                Lazy lazy = MiniGameWidgetKevaManager.LIZ;
                InstallStatusUtil installStatusUtil = InstallStatusUtil.LIZ;
                Context applicationContext = AppContextManager.INSTANCE.getApplicationContext();
                AppWidgetKey appWidgetKey = AppWidgetKey.MICRO_GAME_WIDGET_11;
                installStatusUtil.getClass();
                int[] iArrLJ = InstallStatusUtil.LJ(applicationContext, appWidgetKey);
                if (iArrLJ.length == 0) {
                    linkedHashSet = new LinkedHashSet();
                } else {
                    linkedHashSet = new LinkedHashSet();
                    Iterator<T> it = MiniGameWidgetKevaManager.LIZIZ().buildNewMap(Collections.emptyMap()).keySet().iterator();
                    while (it.hasNext()) {
                        C537910KwU c537910KwU2 = (C537910KwU) GsonUtil.fromJson(MiniGameWidgetKevaManager.LIZIZ().getString((String) it.next(), ""), C537910KwU.class);
                        if (c537910KwU2 != null && Integer.valueOf(c537910KwU2.LJFF()) != null && (strLIZJ = c537910KwU2.LIZJ()) != null && strLIZJ.length() != 0 && ArraysKt___ArraysKt.contains(iArrLJ, c537910KwU2.LJFF())) {
                            linkedHashSet.add(c537910KwU2.LIZJ());
                        }
                    }
                }
                linkedHashSet.add(String.valueOf(c537910KwU.LIZJ()));
                ArrayList arrayList = new ArrayList();
                Iterator it2 = linkedHashSet.iterator();
                while (it2.hasNext()) {
                    arrayList.add(new GamePromotion((String) it2.next(), AppContextManager.INSTANCE.getAppId()));
                }
                miniGameWidgetApi.getPromotionInfo(new C425901eQ(arrayList, 1001)).subscribe(new Observer<GetPromotionInfoResp>() { // from class: X.0Kie
                    @Override // io.reactivex.Observer
                    public final void onComplete() {
                    }

                    @Override // io.reactivex.Observer
                    public final void onSubscribe(Disposable d) {
                        Intrinsics.checkNotNullParameter(d, "d");
                    }

                    @Override // io.reactivex.Observer
                    public final void onError(Throwable e) {
                        Intrinsics.checkNotNullParameter(e, "e");
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("getWidgetBubbleInfo failed，error: ");
                        sb2.append(e.getMessage());
                        ALog.i("DesktopIconMiniGameAction", StringBuilderCache.release(sb2));
                        Continuation<C537920KwV> continuation = safeContinuation;
                        Result.m1866constructorimpl(null);
                        continuation.resumeWith(null);
                    }

                    @Override // io.reactivex.Observer
                    public final void onNext(GetPromotionInfoResp getPromotionInfoResp) {
                        GetPromotionInfoResp t2 = getPromotionInfoResp;
                        Intrinsics.checkNotNullParameter(t2, "t");
                        DesktopIconMiniGameAction.h.put(Long.valueOf(ThreadMethodProxy.currentThread().getId()), t2);
                        Continuation<C537920KwV> continuation = safeContinuation;
                        DesktopIconMiniGameAction desktopIconMiniGameAction2 = DesktopIconMiniGameAction.g;
                        C537910KwU c537910KwU3 = c537910KwU;
                        desktopIconMiniGameAction2.getClass();
                        C537920KwV c537920KwVLJJJIL = DesktopIconMiniGameAction.LJJJIL(t2, c537910KwU3);
                        Result.m1866constructorimpl(c537920KwVLJJJIL);
                        continuation.resumeWith(c537920KwVLJJJIL);
                    }
                });
                obj = safeContinuation.getOrThrow();
                if (obj == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    DebugProbesKt.probeCoroutineSuspended(this);
                }
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return obj;
        }
    }
}
