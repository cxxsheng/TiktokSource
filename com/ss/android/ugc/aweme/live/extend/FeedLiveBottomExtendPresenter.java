package com.ss.android.ugc.aweme.live.extend;

import X.AbstractC1076190e0E;
import X.AbstractC1321470kNq;
import X.C1972707hK;
import X.C816770VuC;
import X.C882420Ycn;
import X.C922550a0Q;
import X.C927170a7s;
import X.C938600aQJ;
import X.C938970aQu;
import X.C938980aQv;
import X.C939080aR5;
import X.RunnableC939000aQx;
import Y.AConsumerS109S0100000_22;
import Y.AObserverS252S0100000_22;
import Y.AUListenerS192S0100000_4;
import Y.AUListenerS211S0200000_4;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.content.Context;
import android.text.TextUtils;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.android.live.GsonHelper;
import com.bytedance.android.livesdk.message.linker.utils.ModelXCastToKt;
import com.bytedance.android.livesdkapi.depend.model.live.ActionConfig;
import com.bytedance.android.livesdkapi.depend.model.live.IPreviewExposeData;
import com.bytedance.android.livesdkapi.depend.model.live.IPreviewExtendArea;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.Part;
import com.bytedance.android.livesdkapi.depend.model.live.PreviewExtendArea;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.util.AwemeUtilsKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.bullet.service.base.utils.ExtKt;
import com.bytedance.keva.Keva;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.commercialize.utils.CommonAdDataBaseUtils;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.desc.utils.FeedDescExternalKt;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.bottomaction.BottomActionTracker;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.ui.QUIManager;
import com.ss.android.ugc.aweme.kiwi.util.AsyncQuery;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.live.extend.FeedLiveBottomExtendPresenter;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS320S0000000_22;
import kotlin.jvm.internal.AFLambdaS380S0000000_22;
import kotlin.jvm.internal.ALambdaS835S0100000_4;
import kotlin.jvm.internal.ALambdaS853S0100000_22;
import kotlin.jvm.internal.ALambdaS888S0100000_4;
import kotlin.jvm.internal.ALambdaS906S0100000_22;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import t.TimonTransmit;

/* loaded from: classes16.dex */
public final class FeedLiveBottomExtendPresenter extends AbstractC1076190e0E {
    public static final C938980aQv C;
    public static long D;
    public static final int E;
    public static final int F;
    public boolean B;

    /* renamed from: t, reason: collision with root package name */
    public long f11022t;
    public VideoItemParams u;
    public C922550a0Q v;
    public Disposable x;
    public Disposable y;
    public final String r = "live_information";
    public final String s = "FEED_LIVE_BOTTOM_EXTEND_NOT_CLICK_TIMES_KEVA";
    public final Lazy w = FeedDescExternalKt.LIZLLL(new ALambdaS835S0100000_4(this, 345));
    public final long z = C.LJ() * 1000;
    public final Lazy A = LazyKt__LazyJVMKt.lazy(AFLambdaS320S0000000_22.get$arr$(917));

    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter
    public final void LJJJJ() {
        ViewGroup viewGroupLJJJLIIL = LJJJLIIL();
        if (viewGroupLJJJLIIL != null) {
            TimonTransmit.android_view_View_post(viewGroupLJJJLIIL, new RunnableC939000aQx(this));
        }
    }

    public final ViewGroup LJJJLIIL() {
        return (ViewGroup) this.w.getValue();
    }

    public final Keva LJJJLL() {
        return (Keva) this.A.getValue();
    }

    public final Room LJJJZ() {
        User author;
        IRoom room;
        Aweme awemeLJJIJLIJ = LJJIJLIJ();
        if (awemeLJJIJLIJ != null && (author = awemeLJJIJLIJ.getAuthor()) != null && (room = author.getRoom()) != null) {
            return AwemeUtilsKt.toRoom(room);
        }
        return null;
    }

    static {
        C938980aQv c938980aQv = (C938980aQv) ABManager.getInstance().getValueSafely(true, "live_feed_bottom_extend_config", 31744, C938980aQv.class, null);
        if (c938980aQv == null) {
            c938980aQv = new C938980aQv();
        }
        C = c938980aQv;
        E = 1;
        F = 2;
    }

    public final PreviewExtendArea LJJJJZ() {
        User author;
        IRoom room;
        IPreviewExposeData exposeData;
        IPreviewExtendArea previewExtend;
        Aweme awemeLJJIJLIJ = LJJIJLIJ();
        if (awemeLJJIJLIJ != null && (author = awemeLJJIJLIJ.getAuthor()) != null && (room = author.getRoom()) != null && (exposeData = room.getExposeData()) != null && (previewExtend = exposeData.getPreviewExtend()) != null) {
            FlexModel flexOriginInstance = ModelXCastToKt.getFlexOriginInstance(previewExtend);
            if (flexOriginInstance instanceof PreviewExtendArea) {
                return (PreviewExtendArea) flexOriginInstance;
            }
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter
    public final void LJJIJL() {
        ViewGroup viewGroupLJJJLIIL = LJJJLIIL();
        if (viewGroupLJJJLIIL != null && viewGroupLJJJLIIL.getVisibility() == 0) {
            long j = LJJJLL().getLong(this.s, 0L) + 1;
            LJJJLL().storeLong(this.s, j);
            if (j >= C.LIZJ()) {
                Keva kevaLJJJLL = LJJJLL();
                if (kevaLJJJLL != null) {
                    kevaLJJJLL.storeLong("FEED_LIVE_BOTTOM_EXTEND_DONT_SHOW_DAYS_KEVA", System.currentTimeMillis());
                }
                LJJJLL().storeLong(this.s, 0L);
            }
        }
        LJJJJLL();
    }

    public final void LJJJJLL() {
        ViewGroup viewGroupLJJJLIIL = LJJJLIIL();
        if (viewGroupLJJJLIIL != null) {
            TimonTransmit.android_view_View_post(viewGroupLJJJLIIL, new RunnableC939000aQx(this));
        }
        ViewGroup viewGroupLJJJLIIL2 = LJJJLIIL();
        if (viewGroupLJJJLIIL2 != null && viewGroupLJJJLIIL2.getVisibility() == 8) {
            return;
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
        valueAnimatorOfFloat.setDuration(500L);
        valueAnimatorOfFloat.addUpdateListener(new AUListenerS192S0100000_4(this, 115));
        TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfFloat, new AnimatorListenerAdapter() { // from class: X.08ER
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                ViewGroup.LayoutParams layoutParams;
                Intrinsics.checkNotNullParameter(animation, "animation");
                ViewGroup viewGroupLJJJLIIL3 = this.a.LJJJLIIL();
                if (viewGroupLJJJLIIL3 != null) {
                    viewGroupLJJJLIIL3.setVisibility(8);
                }
                ViewGroup viewGroupLJJJLIIL4 = this.a.LJJJLIIL();
                if (viewGroupLJJJLIIL4 != null) {
                    layoutParams = viewGroupLJJJLIIL4.getLayoutParams();
                    if (layoutParams != null) {
                        Context context = this.a.getQContext().context();
                        C938980aQv c938980aQv = FeedLiveBottomExtendPresenter.C;
                        layoutParams.height = (int) UIUtils.dip2Px(context, 36.0f);
                    }
                } else {
                    layoutParams = null;
                }
                ViewGroup viewGroupLJJJLIIL5 = this.a.LJJJLIIL();
                if (viewGroupLJJJLIIL5 != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewGroupLJJJLIIL5, layoutParams);
                }
            }
        });
        AsyncQuery asyncQueryLJIIJ = getQuery().LJIIJ(R.id.ihy);
        Intrinsics.checkNotNull(valueAnimatorOfFloat);
        asyncQueryLJIIJ.LJJIFFI(valueAnimatorOfFloat);
        Aweme awemeLJJIJLIJ = LJJIJLIJ();
        if (awemeLJJIJLIJ != null) {
            awemeLJJIJLIJ.feedLiveExtendShowing = F;
        }
    }

    public final void LJJJJLI() {
        long id;
        String eventType;
        C922550a0Q c922550a0Q = new C922550a0Q(getQContext().context(), new ALambdaS853S0100000_22(this, 755));
        Room roomLJJJZ = LJJJZ();
        if (roomLJJJZ != null) {
            id = roomLJJJZ.getId();
        } else {
            id = 0;
        }
        this.f11022t = id;
        PreviewExtendArea previewExtendAreaLJJJJZ = LJJJJZ();
        Aweme awemeLJJIJLIJ = LJJIJLIJ();
        VideoItemParams videoItemParams = this.u;
        if (videoItemParams != null) {
            eventType = videoItemParams.getEventType();
        } else {
            eventType = null;
        }
        c922550a0Q.LIZ(previewExtendAreaLJJJJZ, awemeLJJIJLIJ, eventType);
        ViewGroup viewGroupLJJJLIIL = LJJJLIIL();
        if (viewGroupLJJJLIIL != null) {
            viewGroupLJJJLIIL.addView(c922550a0Q);
        }
        this.v = c922550a0Q;
        ViewGroup viewGroupLJJJLIIL2 = LJJJLIIL();
        if (viewGroupLJJJLIIL2 == null || viewGroupLJJJLIIL2.getVisibility() != 0) {
            ViewGroup viewGroupLJJJLIIL3 = LJJJLIIL();
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            valueAnimatorOfFloat.setDuration(500L);
            valueAnimatorOfFloat.addUpdateListener(new AUListenerS211S0200000_4(viewGroupLJJJLIIL3, this, 19));
            AsyncQuery asyncQueryLJIIJ = getQuery().LJIIJ(R.id.ihy);
            Intrinsics.checkNotNull(valueAnimatorOfFloat);
            asyncQueryLJIIJ.LJJIFFI(valueAnimatorOfFloat);
            getQuery().LJIIJ(R.id.ihy).LJJIJLIJ(0);
            Aweme awemeLJJIJLIJ2 = LJJIJLIJ();
            if (awemeLJJIJLIJ2 != null) {
                awemeLJJIJLIJ2.feedLiveExtendShowing = E;
            }
            LJJL(false);
            LJJLIIIIJ(false);
        }
        D = System.currentTimeMillis();
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter
    public final void LJJJJI(int i) {
        Disposable disposable = this.x;
        if (disposable != null) {
            disposable.dispose();
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter
    public final void LJJJJJL(QModel qModel) {
        C816770VuC.LIZJ(this, 8);
        ALog.i("FeedLiveBottomExtend_", "onSyncBind");
    }

    @Subscribe
    public final void onHeadEnterLive(C927170a7s event) {
        Intrinsics.checkNotNullParameter(event, "event");
        LJJJJLL();
    }

    public final void LJJLI(PreviewExtendArea previewExtendArea) {
        User author;
        IRoom room;
        IPreviewExposeData exposeData;
        Aweme awemeLJJIJLIJ = LJJIJLIJ();
        if (awemeLJJIJLIJ != null && (author = awemeLJJIJLIJ.getAuthor()) != null && (room = author.getRoom()) != null && (exposeData = room.getExposeData()) != null) {
            exposeData.setPreviewExtendFlex(previewExtendArea);
        }
    }

    public final void LJJLIIIIJ(boolean z) {
        ViewGroup viewGroupLJJJLIIL;
        if (this.r != null && this.B && this.d) {
            if (!z || ((viewGroupLJJJLIIL = LJJJLIIL()) != null && viewGroupLJJJLIIL.getVisibility() == 0)) {
                this.B = false;
                Lazy lazy = BottomActionTracker.LIZ;
                BottomActionTracker.LIZLLL(this.r, LJJIZ().getAweme(), LJJIZ().getEventType(), null, null, false, null);
            }
        }
    }

    @Override // X.InterfaceC816740Vu9
    public final boolean shouldShow(VideoItemParams videoItemParams) {
        String eventType;
        Aweme aweme;
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        Keva kevaLJJJLL = LJJJLL();
        Intrinsics.checkNotNullExpressionValue(kevaLJJJLL, "<get-keva>(...)");
        VideoItemParams videoItemParams2 = this.u;
        if (videoItemParams2 == null || (eventType = videoItemParams2.getEventType()) == null) {
            eventType = "";
        }
        VideoItemParams videoItemParams3 = this.u;
        if (videoItemParams3 != null) {
            aweme = videoItemParams3.getAweme();
        } else {
            aweme = null;
        }
        return C939080aR5.LIZIZ(kevaLJJJLL, eventType, aweme);
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter
    public final void LJJJI(Fragment fragment) {
        int iIntValue;
        QLiveData<String> qLiveData;
        QLiveData<String> qLiveData2;
        Integer num;
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Aweme awemeLJJIJLIJ = LJJIJLIJ();
        if (awemeLJJIJLIJ != null && (num = awemeLJJIJLIJ.duration) != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = 0;
        }
        if (iIntValue > this.z) {
            ALog.i("FeedLiveBottomExtend_", "视频时长大于waitTime，则开启计时器");
            FeedItemFragmentVM feedItemFragmentVM = (FeedItemFragmentVM) getQContext().asyncVmOfFragment(FeedItemFragmentVM.class, fragment);
            if (feedItemFragmentVM != null && (qLiveData2 = feedItemFragmentVM.k) != null) {
                qLiveData2.observe(fragment, new AbstractC1321470kNq<String>() { // from class: X.0aQw
                    @Override // X.AbstractC1321470kNq
                    public final void LIZ(String data) {
                        Intrinsics.checkNotNullParameter(data, "data");
                        ViewGroup viewGroupLJJJLIIL = this.a.LJJJLIIL();
                        if (viewGroupLJJJLIIL != null && viewGroupLJJJLIIL.getVisibility() == 0) {
                            return;
                        }
                        FeedLiveBottomExtendPresenter feedLiveBottomExtendPresenter = this.a;
                        if (!feedLiveBottomExtendPresenter.shouldShow(feedLiveBottomExtendPresenter.LJJIZ())) {
                            return;
                        }
                        FeedLiveBottomExtendPresenter feedLiveBottomExtendPresenter2 = this.a;
                        Disposable disposable = feedLiveBottomExtendPresenter2.x;
                        if (disposable != null) {
                            disposable.dispose();
                        }
                        feedLiveBottomExtendPresenter2.x = null;
                        feedLiveBottomExtendPresenter2.x = Observable.timer(feedLiveBottomExtendPresenter2.z, TimeUnit.MILLISECONDS).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS109S0100000_22((Function1) new ALambdaS906S0100000_22(feedLiveBottomExtendPresenter2, 593), 223), new AConsumerS109S0100000_22((Function1) AFLambdaS380S0000000_22.get$arr$(220), 223));
                    }
                });
            }
        } else {
            ALog.i("FeedLiveBottomExtend_", "小于，则等待播放完成");
            FeedItemFragmentVM feedItemFragmentVM2 = (FeedItemFragmentVM) getQContext().asyncVmOfFragment(FeedItemFragmentVM.class, fragment);
            if (feedItemFragmentVM2 != null && (qLiveData = feedItemFragmentVM2.O4) != null) {
                qLiveData.observe(fragment, new AbstractC1321470kNq<String>() { // from class: X.0aQy
                    @Override // X.AbstractC1321470kNq
                    public final void LIZ(String data) {
                        Intrinsics.checkNotNullParameter(data, "data");
                        ViewGroup viewGroupLJJJLIIL = this.a.LJJJLIIL();
                        if (viewGroupLJJJLIIL != null && viewGroupLJJJLIIL.getVisibility() == 0) {
                            return;
                        }
                        FeedLiveBottomExtendPresenter feedLiveBottomExtendPresenter = this.a;
                        if (!feedLiveBottomExtendPresenter.shouldShow(feedLiveBottomExtendPresenter.LJJIZ())) {
                            return;
                        }
                        FeedLiveBottomExtendPresenter feedLiveBottomExtendPresenter2 = this.a;
                        C816770VuC.LIZLLL(feedLiveBottomExtendPresenter2, feedLiveBottomExtendPresenter2.LJJIZ());
                    }
                });
            }
        }
        ((FeedItemFragmentVM) getQContext().vmOfFragment(FeedItemFragmentVM.class, fragment)).b.observe(fragment, new AObserverS252S0100000_22(this, 18));
    }

    @Override // X.AbstractC1076190e0E, X.InterfaceC816740Vu9
    public final boolean handleModuleVisibility(int i) {
        ViewGroup viewGroupLJJJLIIL;
        long id;
        String eventType;
        String aid;
        Long lSafeToLong;
        if (!shouldShow(LJJIZ()) || i != 0 || (viewGroupLJJJLIIL = LJJJLIIL()) == null || viewGroupLJJJLIIL.getVisibility() != 8) {
            return false;
        }
        Disposable disposable = this.y;
        if (disposable != null) {
            disposable.dispose();
        }
        this.y = null;
        IFetchRoomApi.LIZ.getClass();
        IFetchRoomApi iFetchRoomApiLIZ = C938970aQu.LIZ();
        Room roomLJJJZ = LJJJZ();
        long jLongValue = 0;
        if (roomLJJJZ != null) {
            id = roomLJJJZ.getId();
        } else {
            id = 0;
        }
        VideoItemParams videoItemParams = this.u;
        if (videoItemParams == null || (eventType = videoItemParams.getEventType()) == null) {
            eventType = "";
        }
        Aweme awemeLJJIJLIJ = LJJIJLIJ();
        if (awemeLJJIJLIJ != null && (aid = awemeLJJIJLIJ.getAid()) != null && (lSafeToLong = ExtKt.safeToLong(aid)) != null) {
            jLongValue = lSafeToLong.longValue();
        }
        this.y = iFetchRoomApiLIZ.fetchRoomInfo(id, "extend_area_video", eventType, jLongValue).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS109S0100000_22((Function1) new ALambdaS906S0100000_22(this, 594), 223), new AConsumerS109S0100000_22((Function1) new ALambdaS888S0100000_4(this, 309), 223));
        return true;
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onFeedExtendDataChange(C938600aQJ event) {
        long id;
        Intrinsics.checkNotNullParameter(event, "event");
        long j = event.LIZ;
        Room roomLJJJZ = LJJJZ();
        if (roomLJJJZ != null) {
            id = roomLJJJZ.getId();
        } else {
            id = this.f11022t;
        }
        if (j == id) {
            if (event.LIZJ) {
                LJJJJLL();
                return;
            }
            PreviewExtendArea previewExtendAreaLJJJJZ = LJJJJZ();
            if (previewExtendAreaLJJJJZ != null && Intrinsics.areEqual(previewExtendAreaLJJJJZ.getNoNeedPoll(), Boolean.TRUE)) {
                return;
            }
            if (LJJJJZ() != null && this.v != null) {
                String eventType = null;
                if (TextUtils.isEmpty(event.LIZIZ)) {
                    LJJLI(null);
                    LJJJJLL();
                    return;
                }
                try {
                    PreviewExtendArea previewExtendArea = (PreviewExtendArea) GsonHelper.get().fromJson(event.LIZIZ, PreviewExtendArea.class);
                    List<Part> midPart = previewExtendArea.getMidPart();
                    if (midPart != null && !midPart.isEmpty()) {
                        C922550a0Q c922550a0Q = this.v;
                        if (c922550a0Q != null && !c922550a0Q.LIZIZ(previewExtendArea)) {
                            LJJLI(previewExtendArea);
                            C922550a0Q c922550a0Q2 = this.v;
                            if (c922550a0Q2 != null) {
                                PreviewExtendArea previewExtendAreaLJJJJZ2 = LJJJJZ();
                                Aweme awemeLJJIJLIJ = LJJIJLIJ();
                                VideoItemParams videoItemParams = this.u;
                                if (videoItemParams != null) {
                                    eventType = videoItemParams.getEventType();
                                }
                                c922550a0Q2.LIZ(previewExtendAreaLJJJJZ2, awemeLJJIJLIJ, eventType);
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    LJJLI(null);
                    LJJJJLL();
                    return;
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.l.ext4.fee111", "ofeext3dcha", "java/lang/Exception", ProfileManager.VERSION);
                    return;
                }
            }
            if (!TextUtils.isEmpty(event.LIZIZ) && shouldShow(LJJIZ()) && this.v == null) {
                try {
                    PreviewExtendArea previewExtendArea2 = (PreviewExtendArea) GsonHelper.get().fromJson(event.LIZIZ, PreviewExtendArea.class);
                    List<Part> midPart2 = previewExtendArea2.getMidPart();
                    if (midPart2 != null && !midPart2.isEmpty()) {
                        LJJLI(previewExtendArea2);
                        LJJJJLI();
                    }
                } catch (Exception e2) {
                    CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.l.ext4.fee111", "ofeext3dcha", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        }
    }

    public final void LJJL(boolean z) {
        String str;
        String uid;
        Long lValueOf;
        String eventType;
        String aid;
        Integer numValueOf;
        String requestId;
        String requestId2;
        String str2;
        ActionConfig actionCfg;
        Map<String, String> actionParam;
        User author;
        IRoom room;
        User author2;
        IRoom room2;
        User author3;
        if (z) {
            str = "livesdk_livehead_expand_click";
        } else {
            str = "livesdk_livehead_expand_show";
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        Aweme awemeLJJIJLIJ = LJJIJLIJ();
        String str3 = null;
        if (awemeLJJIJLIJ != null && (author3 = awemeLJJIJLIJ.getAuthor()) != null) {
            uid = author3.getUid();
        } else {
            uid = null;
        }
        eventMapBuilderNewBuilder.appendParam("anchor_id", uid);
        Aweme awemeLJJIJLIJ2 = LJJIJLIJ();
        if (awemeLJJIJLIJ2 != null && (author2 = awemeLJJIJLIJ2.getAuthor()) != null && (room2 = author2.getRoom()) != null) {
            lValueOf = Long.valueOf(room2.getId());
        } else {
            lValueOf = null;
        }
        eventMapBuilderNewBuilder.appendParam("room_id", lValueOf);
        VideoItemParams videoItemParams = this.u;
        if (videoItemParams != null) {
            eventType = videoItemParams.getEventType();
        } else {
            eventType = null;
        }
        eventMapBuilderNewBuilder.appendParam("enter_from_merge", eventType);
        eventMapBuilderNewBuilder.appendParam("enter_method", "video_head");
        Aweme awemeLJJIJLIJ3 = LJJIJLIJ();
        if (awemeLJJIJLIJ3 != null) {
            aid = awemeLJJIJLIJ3.getAid();
        } else {
            aid = null;
        }
        eventMapBuilderNewBuilder.appendParam("video_id", aid);
        PreviewExtendArea previewExtendAreaLJJJJZ = LJJJJZ();
        if (previewExtendAreaLJJJJZ != null) {
            numValueOf = Integer.valueOf(previewExtendAreaLJJJJZ.getExtendType());
        } else {
            numValueOf = null;
        }
        eventMapBuilderNewBuilder.appendParam("livehead_expand_type", numValueOf);
        Aweme awemeLJJIJLIJ4 = LJJIJLIJ();
        if (awemeLJJIJLIJ4 != null) {
            requestId = awemeLJJIJLIJ4.getRequestId();
        } else {
            requestId = null;
        }
        eventMapBuilderNewBuilder.appendParam("request_id", requestId);
        eventMapBuilderNewBuilder.appendParam("action_type", "click");
        C882420Ycn c882420Ycn = C1972707hK.LIZ;
        Aweme awemeLJJIJLIJ5 = LJJIJLIJ();
        if (awemeLJJIJLIJ5 != null) {
            requestId2 = awemeLJJIJLIJ5.getRequestId();
        } else {
            requestId2 = null;
        }
        eventMapBuilderNewBuilder.appendParam("log_pb", c882420Ycn.LIZIZ(requestId2));
        eventMapBuilderNewBuilder.appendParam("is_other_channel", CommonAdDataBaseUtils.LJJIIZ(LJJIJLIJ()));
        Aweme awemeLJJIJLIJ6 = LJJIJLIJ();
        if (awemeLJJIJLIJ6 != null && (author = awemeLJJIJLIJ6.getAuthor()) != null && (room = author.getRoom()) != null && room.isLifeLocal()) {
            str2 = ProfileManager.VERSION;
        } else {
            str2 = "0";
        }
        eventMapBuilderNewBuilder.appendParam("is_life", str2);
        PreviewExtendArea previewExtendAreaLJJJJZ2 = LJJJJZ();
        if (previewExtendAreaLJJJJZ2 != null && (actionCfg = previewExtendAreaLJJJJZ2.getActionCfg()) != null && (actionParam = actionCfg.getActionParam()) != null) {
            str3 = actionParam.get("livehead_info_json");
        }
        eventMapBuilderNewBuilder.appendParam("livehead_info_json", str3);
        TrackerAttributionWrapper.mobClickHelperOnEventV3(str, eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.live.extend.FeedLiveBottomExtendPresenter", "com.ss.android.ugc.aweme.live.extend.FeedLiveBottomExtendPresenter", "logMob", "(Z)V", "0");
    }

    @Override // X.AbstractC1076190e0E, com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter, com.ss.android.ugc.aweme.kiwi.presenter.QIMust
    public final void mustBind(QModel qModel, QUIManager qUIManager) {
        super.mustBind(qModel, qUIManager);
        if (qModel instanceof VideoItemParams) {
            this.u = (VideoItemParams) qModel;
            this.q.LIZ = true;
        }
    }
}
