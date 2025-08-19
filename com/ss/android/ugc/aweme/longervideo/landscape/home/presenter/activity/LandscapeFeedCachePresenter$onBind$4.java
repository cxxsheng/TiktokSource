package com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.activity;

import X.C090C;
import X.C097Y;
import X.C2372909Bk;
import android.app.Activity;
import androidx.core.view.MotionEventCompat;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.kiwi.viewpager.QDataChangeType;
import com.ss.android.ugc.aweme.longervideo.landscape.cache.LandscapeCacheMonitorKt$monitorCacheErrorAsync$$inlined$async$default$1;
import com.ss.android.ugc.aweme.longervideo.landscape.cache.LandscapeFeedCacheManager;
import com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.activity.LandscapeFeedCachePresenter;
import com.ss.android.ugc.aweme.longervideo.landscape.model.LandscapeFeedItem;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.MainCoroutineDispatcher;

@DebugMetadata(c = "com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.activity.LandscapeFeedCachePresenter$onBind$4", f = "LandscapeFeedCachePresenter.kt", i = {}, l = {MotionEventCompat.AXIS_GENERIC_11, MotionEventCompat.AXIS_GENERIC_14}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes45.dex */
public final class LandscapeFeedCachePresenter$onBind$4 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public int label;
    public final /* synthetic */ LandscapeFeedCachePresenter this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LandscapeFeedCachePresenter$onBind$4(LandscapeFeedCachePresenter landscapeFeedCachePresenter, Continuation<? super LandscapeFeedCachePresenter$onBind$4> continuation) {
        super(2, continuation);
        this.this$0 = landscapeFeedCachePresenter;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new LandscapeFeedCachePresenter$onBind$4(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.activity.LandscapeFeedCachePresenter$onBind$4$1", f = "LandscapeFeedCachePresenter.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.activity.LandscapeFeedCachePresenter$onBind$4$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ List<LandscapeFeedItem> $list;
        public int label;
        public final /* synthetic */ LandscapeFeedCachePresenter this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(LandscapeFeedCachePresenter landscapeFeedCachePresenter, List<LandscapeFeedItem> list, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.this$0 = landscapeFeedCachePresenter;
            this.$list = list;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.this$0, this.$list, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                final LandscapeFeedCachePresenter landscapeFeedCachePresenter = this.this$0;
                List<LandscapeFeedItem> list = this.$list;
                Activity activityActivityNullable = landscapeFeedCachePresenter.getQContext().activityNullable();
                if (activityActivityNullable != null && !activityActivityNullable.isFinishing()) {
                    if (Intrinsics.areEqual(landscapeFeedCachePresenter.V().S.getValue(), Boolean.TRUE)) {
                        CoroutineDispatcher coroutineDispatcherCom_ss_android_ugc_aweme_lancet_DispatcherLancet_hookDefault = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookDefault();
                        C097Y.LIZ(C090C.b, coroutineDispatcherCom_ss_android_ugc_aweme_lancet_DispatcherLancet_hookDefault, CoroutineStart.DEFAULT, new LandscapeCacheMonitorKt$monitorCacheErrorAsync$$inlined$async$default$1(null));
                    } else {
                        C2372909Bk c2372909BkJl1 = landscapeFeedCachePresenter.V().jl1();
                        Runnable runnable = new Runnable() { // from class: X.08DW
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                Object objCreateFailure;
                                LandscapeFeedCachePresenter landscapeFeedCachePresenter2 = landscapeFeedCachePresenter;
                                try {
                                    if (!Intrinsics.areEqual(landscapeFeedCachePresenter2.V().S.getValue(), Boolean.TRUE)) {
                                        landscapeFeedCachePresenter2.V().loadMore();
                                    }
                                    objCreateFailure = Unit.INSTANCE;
                                    Result.m1866constructorimpl(objCreateFailure);
                                } catch (Throwable th) {
                                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.lon.lan.hom.pre.act.LandscapeFeedCachePresenter$tryAddCache$1", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                                    objCreateFailure = ResultKt.createFailure(th);
                                    Result.m1866constructorimpl(objCreateFailure);
                                }
                                Result.m1869exceptionOrNullimpl(objCreateFailure);
                            }
                        };
                        c2372909BkJl1.getClass();
                        Intrinsics.checkNotNullParameter(list, "list");
                        List<LandscapeFeedItem> listLJIIL = c2372909BkJl1.LJIIL();
                        listLJIIL.addAll(list);
                        c2372909BkJl1.LJJIFFI(listLJIIL, QDataChangeType.ADD, runnable);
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
            LandscapeFeedCacheManager landscapeFeedCacheManager = LandscapeFeedCacheManager.LIZ;
            this.label = 1;
            obj = landscapeFeedCacheManager.LJFF(this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        List list = (List) obj;
        if (!list.isEmpty()) {
            MainCoroutineDispatcher main = Dispatchers.getMain();
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, list, null);
            this.label = 2;
            if (BuildersKt.withContext(main, anonymousClass1, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }
}
