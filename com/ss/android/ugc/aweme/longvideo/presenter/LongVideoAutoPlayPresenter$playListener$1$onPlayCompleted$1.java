package com.ss.android.ugc.aweme.longvideo.presenter;

import X.C1695730u7U;
import X.C202543146w;
import X.C2297908sg;
import X.C2316708vi;
import X.InterfaceC1659530tB6;
import X.InterfaceC1690590tzC;
import X.InterfaceC202564147r;
import X.InterfaceC2230608hp;
import android.widget.Toast;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.longvideo.utils.LongVideoNetUtils;
import com.ss.ugc.aweme.EpisodeInfoStructNew;
import com.ss.ugc.aweme.LVideoBriefStruct;
import java.util.Map;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.MainCoroutineDispatcher;

@DebugMetadata(c = "com.ss.android.ugc.aweme.longvideo.presenter.LongVideoAutoPlayPresenter$playListener$1$onPlayCompleted$1", f = "LongVideoAutoPlayPresenter.kt", i = {0}, l = {49, 52, 77}, m = "invokeSuspend", n = {"fromAweme"}, s = {"L$0"})
/* loaded from: classes45.dex */
public final class LongVideoAutoPlayPresenter$playListener$1$onPlayCompleted$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public Object L$0;
    public int label;
    public final /* synthetic */ LongVideoAutoPlayPresenter this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LongVideoAutoPlayPresenter$playListener$1$onPlayCompleted$1(LongVideoAutoPlayPresenter longVideoAutoPlayPresenter, Continuation<? super LongVideoAutoPlayPresenter$playListener$1$onPlayCompleted$1> continuation) {
        super(2, continuation);
        this.this$0 = longVideoAutoPlayPresenter;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new LongVideoAutoPlayPresenter$playListener$1$onPlayCompleted$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.longvideo.presenter.LongVideoAutoPlayPresenter$playListener$1$onPlayCompleted$1$2", f = "LongVideoAutoPlayPresenter.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.longvideo.presenter.LongVideoAutoPlayPresenter$playListener$1$onPlayCompleted$1$2, reason: invalid class name */
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public int label;
        public final /* synthetic */ LongVideoAutoPlayPresenter this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(LongVideoAutoPlayPresenter longVideoAutoPlayPresenter, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.this$0 = longVideoAutoPlayPresenter;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            InterfaceC2230608hp interfaceC2230608hpLIZ;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                VideoItemParams videoItemParams = this.this$0.videoItemParams;
                if (videoItemParams != null && (interfaceC2230608hpLIZ = C2297908sg.LIZ(videoItemParams)) != null) {
                    interfaceC2230608hpLIZ.LIZIZ();
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_toastShow_com_ss_android_ugc_aweme_lancet_DesignBugFixLancet_show(Toast.makeText(this.this$0.getQContext().context(), R.string.__res_0x7f117533, 0));
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Aweme aweme;
        Integer numBoxInt;
        Integer numBoxInt2;
        LVideoBriefStruct lVideoBriefStruct;
        EpisodeInfoStructNew episodeInfoStructNew;
        EpisodeInfoStructNew episodeInfoStructNew2;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        try {
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.lon10.pre.LongVideoAutoPlayPresenter$playListener$1$onPlayCompleted$1", "invokeSuspend", "java/lang/Exception", ProfileManager.VERSION);
            MainCoroutineDispatcher main = Dispatchers.getMain();
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.this$0, null);
            this.L$0 = null;
            this.label = 3;
            if (BuildersKt.withContext(main, anonymousClass2, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i == 3) {
                        ResultKt.throwOnFailure(obj);
                        return Unit.INSTANCE;
                    }
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return Unit.INSTANCE;
            }
            aweme = (Aweme) this.L$0;
            ResultKt.throwOnFailure(obj);
        } else {
            ResultKt.throwOnFailure(obj);
            VideoItemParams videoItemParams = this.this$0.videoItemParams;
            if (videoItemParams != null && (aweme = videoItemParams.getAweme()) != null) {
                LongVideoNetUtils longVideoNetUtils = LongVideoNetUtils.LIZ;
                this.L$0 = aweme;
                this.label = 1;
                obj = longVideoNetUtils.LIZJ(aweme, 0, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                return Unit.INSTANCE;
            }
        }
        Aweme aweme2 = (Aweme) obj;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onPlayComplete: queryNextEpisode, fromSeq = ");
        LVideoBriefStruct lVideoBriefStruct2 = aweme.lvideoBrief;
        if (lVideoBriefStruct2 != null && (episodeInfoStructNew2 = lVideoBriefStruct2.episodeInfo) != null) {
            numBoxInt = Boxing.boxInt(episodeInfoStructNew2.seq);
        } else {
            numBoxInt = null;
        }
        sb.append(numBoxInt);
        sb.append("nextSeq = ");
        if (aweme2 == null || (lVideoBriefStruct = aweme2.lvideoBrief) == null || (episodeInfoStructNew = lVideoBriefStruct.episodeInfo) == null) {
            numBoxInt2 = null;
        } else {
            numBoxInt2 = Boxing.boxInt(episodeInfoStructNew.seq);
        }
        sb.append(numBoxInt2);
        ALog.i("lv_feed_share_tag", StringBuilderCache.release(sb));
        MainCoroutineDispatcher main2 = Dispatchers.getMain();
        AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, aweme2, aweme, null);
        this.L$0 = null;
        this.label = 2;
        obj = BuildersKt.withContext(main2, anonymousClass1, this);
        if (obj == coroutine_suspended) {
            return coroutine_suspended;
        }
        return Unit.INSTANCE;
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.longvideo.presenter.LongVideoAutoPlayPresenter$playListener$1$onPlayCompleted$1$1", f = "LongVideoAutoPlayPresenter.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.longvideo.presenter.LongVideoAutoPlayPresenter$playListener$1$onPlayCompleted$1$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ Aweme $aweme;
        public final /* synthetic */ Aweme $fromAweme;
        public int label;
        public final /* synthetic */ LongVideoAutoPlayPresenter this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(LongVideoAutoPlayPresenter longVideoAutoPlayPresenter, Aweme aweme, Aweme aweme2, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.this$0 = longVideoAutoPlayPresenter;
            this.$aweme = aweme;
            this.$fromAweme = aweme2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.this$0, this.$aweme, this.$fromAweme, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            InterfaceC202564147r interfaceC202564147r;
            C202543146w c202543146wRJ;
            InterfaceC2230608hp interfaceC2230608hpLIZ;
            InterfaceC1690590tzC interfaceC1690590tzCFeedMobContext;
            InterfaceC2230608hp interfaceC2230608hpLIZ2;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                VideoItemParams videoItemParams = this.this$0.videoItemParams;
                if (videoItemParams != null && (interfaceC2230608hpLIZ2 = C2297908sg.LIZ(videoItemParams)) != null) {
                    ((C202543146w) interfaceC2230608hpLIZ2).LIZIZ();
                }
                if (this.$aweme != null) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("onPlayComplete: queryNextEpisode success, aweme = ");
                    sb.append(this.$aweme.getAid());
                    ALog.i("lv_feed_share_tag", StringBuilderCache.release(sb));
                    LongVideoAutoPlayPresenter longVideoAutoPlayPresenter = this.this$0;
                    Aweme aweme = this.$aweme;
                    Aweme aweme2 = this.$fromAweme;
                    longVideoAutoPlayPresenter.getClass();
                    String aid = aweme.getAid();
                    Map<String, String> mapLIZ = C2316708vi.LIZ(aweme2.getAid());
                    if (mapLIZ != null) {
                        mapLIZ.put("play_mode", "auto");
                    } else {
                        mapLIZ = null;
                    }
                    if (aid != null && mapLIZ != null) {
                        C2316708vi.LIZ.put(aid, mapLIZ);
                    }
                    LongVideoAutoPlayPresenter longVideoAutoPlayPresenter2 = this.this$0;
                    Aweme aweme3 = this.$aweme;
                    String eventType = longVideoAutoPlayPresenter2.videoItemParams.getEventType();
                    String str = "";
                    if (eventType == null) {
                        eventType = "";
                    }
                    String aid2 = this.$aweme.getAid();
                    if (aid2 != null) {
                        str = aid2;
                    }
                    EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                    eventMapBuilderNewBuilder.appendParam("author_id", aweme3.getAuthorUid());
                    eventMapBuilderNewBuilder.appendParam("enter_from", eventType);
                    eventMapBuilderNewBuilder.appendParam("is_landscape_status", longVideoAutoPlayPresenter2.videoItemParams.isFeedLongVideoCardInLandscape ? 1 : 0);
                    eventMapBuilderNewBuilder.appendParam("group_id", C1695730u7U.LJJI(aweme3));
                    eventMapBuilderNewBuilder.appendParam("to_group_id", str);
                    eventMapBuilderNewBuilder.appendParam("enter_method", "auto");
                    eventMapBuilderNewBuilder.appendParam("group_source", Integer.valueOf(C1695730u7U.LJJIFFI(aweme3)));
                    eventMapBuilderNewBuilder.appendParam("episode_type", Long.valueOf(C1695730u7U.LJJ(aweme3)));
                    eventMapBuilderNewBuilder.appendParam("album_id", C1695730u7U.LJIIZILJ(aweme3));
                    eventMapBuilderNewBuilder.appendParam("episode_id", C1695730u7U.LJIJJLI(aweme3));
                    TrackerAttributionWrapper.mobClickHelperOnEventV3("change_episode", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.longvideo.presenter.LongVideoAutoPlayPresenter", "com.ss.android.ugc.aweme.longvideo.presenter.LongVideoAutoPlayPresenter", "logClickChangeEpisode", "(Lcom/ss/android/ugc/aweme/feed/model/Aweme;Ljava/lang/String;Ljava/lang/String;)V", "0");
                    InterfaceC1659530tB6 interfaceC1659530tB6 = this.this$0.videoItemParams.mFeedContext;
                    if (interfaceC1659530tB6 != null && (interfaceC1690590tzCFeedMobContext = interfaceC1659530tB6.feedMobContext()) != null) {
                        interfaceC1690590tzCFeedMobContext.LJIIJJI(this.$fromAweme);
                    }
                    VideoItemParams videoItemParams2 = this.this$0.videoItemParams;
                    if (videoItemParams2 == null || (interfaceC2230608hpLIZ = C2297908sg.LIZ(videoItemParams2)) == null) {
                        return null;
                    }
                    ((C202543146w) interfaceC2230608hpLIZ).LJI(this.$aweme, Boxing.boxInt(this.$aweme.getAwemeType()), this.$fromAweme.getAid(), this.$aweme.getAid());
                    return Unit.INSTANCE;
                }
                ALog.i("lv_feed_share_tag", "onPlayComplete: queryNextEpisode failed, aweme = null");
                Fragment fragment = this.this$0.videoItemParams.fragment;
                if (!(fragment instanceof InterfaceC202564147r) || (interfaceC202564147r = (InterfaceC202564147r) fragment) == null || (c202543146wRJ = interfaceC202564147r.RJ()) == null) {
                    return null;
                }
                c202543146wRJ.LJFF(this.this$0.videoItemParams.LJIJ(), this.this$0.videoItemParams.getAweme().getAid());
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
