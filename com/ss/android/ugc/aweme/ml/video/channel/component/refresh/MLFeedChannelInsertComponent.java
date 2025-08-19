package com.ss.android.ugc.aweme.ml.video.channel.component.refresh;

import X.C1013680cNP;
import X.C1972707hK;
import X.C1B3S;
import X.C1B3V;
import X.C1B6Z;
import X.C1B7M;
import X.C21331418Td;
import X.C2202931B3o;
import X.C2202941B3p;
import X.C882420Ycn;
import X.InterfaceC2202891B3k;
import X.InterfaceC2203521B5v;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.lifecycle.LifecycleOwnerKt;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.awemeservice.api.IAwemeService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import com.ss.android.ugc.aweme.ml.video.channel.network.response.MLViewChannelResponse;
import com.ss.android.ugc.aweme.ml.video.channel.repository.ProcessType;
import com.ss.android.ugc.aweme.ml.video.channel.repository.params.PullType;
import com.ss.android.ugc.aweme.ml.video.channel.tab.MLFeedPreloadRepository;
import com.ss.android.ugc.aweme.o.c2feed.core.model.C2Model;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.ugc.aweme.ChanFeedVideoStruct;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS344S0000000_46;
import kotlin.jvm.internal.AFLambdaS405S0000000_46;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import org.greenrobot.eventbus.Subscribe;

/* loaded from: classes42.dex */
public final class MLFeedChannelInsertComponent extends C1B6Z implements ActivityStack.OnAppBackGroundListener {
    public final Lazy b;
    public long c;
    public final Lazy d;

    @Override // X.C1B6Z
    public final void onDestroy() {
        EventBusWrapper.unregister(this);
        ActivityStack.removeAppBackGroundListener(this);
    }

    @Override // com.ss.android.ugc.aweme.utils.ActivityStack.OnAppBackGroundListener
    public final void onAppBackground() {
        long jCurrentTimeMillis;
        if (C1013680cNP.LIZ()) {
            jCurrentTimeMillis = System.currentTimeMillis();
        } else {
            jCurrentTimeMillis = -1;
        }
        this.c = jCurrentTimeMillis;
    }

    @Override // com.ss.android.ugc.aweme.utils.ActivityStack.OnAppBackGroundListener
    public final void onAppForeground() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        long j = this.c;
        if (j != -1 && (jCurrentTimeMillis - j) / 3600000 >= 24) {
            C1013680cNP.LIZLLL = null;
        }
    }

    public final List<C2Model> LJJ() {
        Integer numValueOf;
        List<Aweme> feedList;
        ChanFeedVideoStruct chanFeedVideoStruct;
        ChanFeedVideoStruct chanFeedVideoStruct2;
        List<Aweme> feedList2;
        Lazy lazy = MLFeedPreloadRepository.LIZ;
        if (!MLFeedPreloadRepository.LJ) {
            return null;
        }
        MLViewChannelResponse mLViewChannelResponse = MLFeedPreloadRepository.LJIIIIZZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("loadChanneledData: feedList size: ");
        if (mLViewChannelResponse != null && (feedList2 = mLViewChannelResponse.getFeedList()) != null) {
            numValueOf = Integer.valueOf(feedList2.size());
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        C21331418Td.LIZIZ(StringBuilderCache.release(sb));
        if (mLViewChannelResponse != null && (feedList = mLViewChannelResponse.getFeedList()) != null && !feedList.isEmpty()) {
            String str = MLFeedPreloadRepository.LJFF;
            String str2 = MLFeedPreloadRepository.LJI;
            List<Aweme> feedList3 = mLViewChannelResponse.getFeedList();
            if (feedList3 != null) {
                for (Aweme aweme : feedList3) {
                    if (Intrinsics.areEqual(aweme.getAuthorUid(), str2) && (chanFeedVideoStruct2 = aweme.chanFeedVideo) != null) {
                        chanFeedVideoStruct2.source = "same_author";
                    }
                    if (Intrinsics.areEqual(aweme.getGroupId(), str) && (chanFeedVideoStruct = aweme.chanFeedVideo) != null) {
                        chanFeedVideoStruct.source = "just_watched";
                    }
                    Object value = this.d.getValue();
                    Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
                    ((IAwemeService) value).LLIIIZ(aweme);
                    C882420Ycn c882420Ycn = C1972707hK.LIZ;
                    String requestId = aweme.getRequestId();
                    LogPbBean logPbBean = new LogPbBean();
                    logPbBean.setImprId(aweme.getRequestId());
                    c882420Ycn.LJII(logPbBean, requestId);
                }
            }
            ((InterfaceC2202891B3k) this.b.getValue()).LJIJI();
            InterfaceC2202891B3k interfaceC2202891B3k = (InterfaceC2202891B3k) this.b.getValue();
            List<Aweme> feedList4 = mLViewChannelResponse.getFeedList();
            if (feedList4 == null) {
                feedList4 = CollectionsKt__CollectionsKt.emptyList();
            }
            List<Aweme> listLIZIZ = interfaceC2202891B3k.LIZIZ(feedList4);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("loadChanneledData classifyData ：");
            sb2.append(listLIZIZ.size());
            C21331418Td.LIZIZ(StringBuilderCache.release(sb2));
            List<C2Model> listLJ = ((InterfaceC2202891B3k) this.b.getValue()).LJ(listLIZIZ);
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("loadChanneledData transformData ：");
            sb3.append(listLJ.size());
            C21331418Td.LIZIZ(StringBuilderCache.release(sb3));
            if (!listLJ.isEmpty()) {
                return listLJ;
            }
        }
        return null;
    }

    @Subscribe
    public final void onInsert(C2202941B3p event) {
        Intrinsics.checkNotNullParameter(event, "event");
        BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(LJI()), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new AnonymousClass1(null), 2, null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MLFeedChannelInsertComponent(InterfaceC2203521B5v context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.b = LazyKt__LazyJVMKt.lazy(AFLambdaS344S0000000_46.get$arr$(425));
        this.c = -1L;
        this.d = LazyKt__LazyJVMKt.lazy(AFLambdaS344S0000000_46.get$arr$(424));
    }

    @Subscribe
    public final void onRefresh(C2202931B3o event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (C1013680cNP.LJFF) {
            ((InterfaceC2202891B3k) this.b.getValue()).LJIJI();
        }
        LJIIIIZZ().el1(PullType.REFRESH, "", false, true);
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.ml.video.channel.component.refresh.MLFeedChannelInsertComponent$onInsert$1", f = "MLFeedChannelInsertComponent.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.ml.video.channel.component.refresh.MLFeedChannelInsertComponent$onInsert$1, reason: invalid class name */
    /* loaded from: classes36.dex */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public int label;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return MLFeedChannelInsertComponent.this.new AnonymousClass1(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Unit unit;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                MLFeedChannelInsertComponent mLFeedChannelInsertComponent = MLFeedChannelInsertComponent.this;
                try {
                    List<C2Model> listLJJ = mLFeedChannelInsertComponent.LJJ();
                    if (listLJJ != null) {
                        mLFeedChannelInsertComponent.LJIIIIZZ().wM(new C1B3S(listLJJ, ProcessType.REPLACE));
                        unit = Unit.INSTANCE;
                    } else {
                        unit = null;
                    }
                    Result.m1866constructorimpl(unit);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ml.vi.cha1.com3.ref.MLFeedChannelInsertComponent$onInsert$1", "invokeSuspend", "java/lang/Throwable", ProfileManager.VERSION);
                    Result.m1866constructorimpl(ResultKt.createFailure(th));
                }
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    @Override // X.C1B6Z
    public final void LJIILJJIL(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        EventBusWrapper.register(this);
        C1B7M.LIZ(LJIIIIZZ(), Reflection.getOrCreateKotlinClass(C1B3V.class), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), AFLambdaS405S0000000_46.get$arr$(217));
        ActivityStack.addAppBackGroundListener(this);
    }
}
