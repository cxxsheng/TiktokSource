package com.ss.android.ugc.aweme.hotspot.discuss.view;

import X.C03ZF;
import X.C08SH;
import X.C0XNL;
import X.C1069920dq7;
import X.C1073610dw4;
import X.C14HE;
import X.C1655106Ti;
import X.C1690660tzJ;
import X.C413150G1u;
import X.C920003bv;
import X.HandlerC1073710dwE;
import X.InterfaceC1653590t1W;
import X.InterfaceC1659530tB6;
import Y.ACListenerS61S0100000_24;
import Y.AConsumerS111S0100000_24;
import Y.AObjectS141S0100000_1;
import Y.AObjectS162S0100000_24;
import Y.AObjectS80S0200000_24;
import Y.AUListenerS209S0100000_24;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Context;
import android.os.Looper;
import android.os.Message;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.bytedance.keva.Keva;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.api.Api;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.ui.AnimationImageView;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.base.utils.ViewUtils;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.discover.model.HotSearchItem;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.framework.services.dyext.ServiceManagerExt;
import com.ss.android.ugc.aweme.hotspot.discuss.adapter.HotSpotDiscussAdapter;
import com.ss.android.ugc.aweme.hotspot.discuss.common.HotSpotDiscussScrollLinearLayoutManager;
import com.ss.android.ugc.aweme.hotspot.discuss.data.HotSpotCommentListModel;
import com.ss.android.ugc.aweme.hotspot.discuss.data.HotSpotDiscussApi;
import com.ss.android.ugc.aweme.hotspot.discuss.view.HotSpotDiscussView;
import com.ss.android.ugc.aweme.search.DownGradeSearchService;
import com.ss.android.ugc.aweme.search.ISearchService;
import com.ss.android.ugc.aweme.search.model.HotSpotParam;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.vivo.push.BuildConfig;
import defpackage.v2;
import io.reactivex.Observable;
import io.reactivex.Single;
import io.reactivex.SingleObserver;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS322S0000000_24;
import kotlin.jvm.internal.ALambdaS549S0200000_24;
import kotlin.jvm.internal.ALambdaS834S0100000_3;
import kotlin.jvm.internal.ALambdaS853S0100000_22;
import kotlin.jvm.internal.ALambdaS855S0100000_24;
import kotlin.jvm.internal.ALambdaS908S0100000_24;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes18.dex */
public final class HotSpotDiscussView extends FrameLayout implements InterfaceC1653590t1W {

    /* renamed from: J, reason: collision with root package name */
    public static final int f10412J = C08SH.LIZ(24);
    public static final int K = C08SH.LIZ(108);
    public final Lazy A;
    public final Lazy B;
    public final HotSpotDiscussScrollLinearLayoutManager C;
    public final Lazy D;
    public final Lazy E;
    public final Lazy F;
    public final Lazy G;
    public final Lazy H;
    public final Lazy I;
    public final Fragment a;
    public HotSearchItem b;
    public C413150G1u c;
    public final C1655106Ti d;
    public HotSpotDiscussAdapter e;
    public Disposable f;
    public final Keva g;
    public boolean h;
    public final boolean i;
    public boolean j;
    public Aweme k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f10413m;
    public boolean n;
    public long o;
    public long p;
    public boolean q;
    public final HandlerC1073710dwE r;
    public int s;

    /* renamed from: t, reason: collision with root package name */
    public final Lazy f10414t;
    public final Lazy u;
    public final Lazy v;
    public final Lazy w;
    public final Lazy x;
    public final Lazy y;
    public final Lazy z;

    @Override // X.InterfaceC1653590t1W
    public View getView() {
        return this;
    }

    @Override // X.InterfaceC1653590t1W
    public final void onDestroyView() {
    }

    @Override // X.InterfaceC1653590t1W
    public final void unBind() {
    }

    public final Fragment getFragment() {
        return this.a;
    }

    public final HotSearchItem getHotSearchItem() {
        return this.b;
    }

    public final HotSpotDiscussAdapter getMDiscussAdapter() {
        return this.e;
    }

    public final HotSpotDiscussScrollLinearLayoutManager getMLayoutManager() {
        return this.C;
    }

    private final View getBottomPlaceHolder() {
        return (View) this.G.getValue();
    }

    private final C1069920dq7 getBubbleAnimator() {
        return (C1069920dq7) this.I.getValue();
    }

    private final View getMCloseZone() {
        return (View) this.w.getValue();
    }

    private final HotSpotDiscussEdgeTransView getMCommentListEdgeCover() {
        return (HotSpotDiscussEdgeTransView) this.E.getValue();
    }

    private final RelativeLayout getMContainer() {
        return (RelativeLayout) this.f10414t.getValue();
    }

    private final View getMPostComment() {
        return (View) this.F.getValue();
    }

    private final View getMRightZone() {
        return (View) this.x.getValue();
    }

    public final FragmentActivity getActivityContext() {
        return (FragmentActivity) this.A.getValue();
    }

    public final HotSpotParam getHotSpotParam() {
        return (HotSpotParam) this.B.getValue();
    }

    public final View getMBackView() {
        return (View) this.u.getValue();
    }

    public final ImageView getMClose() {
        return (ImageView) this.v.getValue();
    }

    public final HotSpotDiscussRecyclerView getMCommentListView() {
        return (HotSpotDiscussRecyclerView) this.D.getValue();
    }

    public final AnimationImageView getMDiscussDetailGuide() {
        return (AnimationImageView) this.z.getValue();
    }

    public final AnimationImageView getMDiscussGuide() {
        return (AnimationImageView) this.y.getValue();
    }

    public final C1073610dw4 getMHotSpotDiscussCommentManager() {
        return (C1073610dw4) this.H.getValue();
    }

    public final void LJII() {
        if (!this.l && this.f10413m) {
            getMCommentListView().smoothScrollToPosition(UserPublishActiveness.INVALID_VALUE);
        }
    }

    public final void LJIIIIZZ() {
        QmiHandler.removeMessages2(this.r, 1);
        if (this.j && ViewUtils.LJI(getMDiscussDetailGuide())) {
            AnimationImageView mDiscussDetailGuide = getMDiscussDetailGuide();
            Intrinsics.checkNotNullExpressionValue(mDiscussDetailGuide, "<get-mDiscussDetailGuide>(...)");
            C03ZF.LIZ(mDiscussDetailGuide, true, 200L, true, null, null, 24);
            getMDiscussDetailGuide().cancelAnimation();
        }
    }

    public final String getSentenceId() {
        String sentenceId;
        String sentenceId2;
        HotSearchItem hotSearchItem = this.b;
        if (hotSearchItem != null && (sentenceId = hotSearchItem.getSentenceId()) != null && sentenceId.length() != 0) {
            HotSearchItem hotSearchItem2 = this.b;
            if (hotSearchItem2 == null || (sentenceId2 = hotSearchItem2.getSentenceId()) == null) {
                return "";
            }
            return sentenceId2;
        }
        String sentenceId3 = getHotSpotParam().getSentenceId();
        if (sentenceId3 == null) {
            return "";
        }
        return sentenceId3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LJFF() throws Throwable {
        HotSearchItem hotSearchItem;
        Integer numValueOf;
        final C413150G1u c413150G1u = this.c;
        if (c413150G1u != null && (hotSearchItem = this.b) != null) {
            HotSpotDiscussApi.InterHotSpotDiscussApi interHotSpotDiscussApi = (HotSpotDiscussApi.InterHotSpotDiscussApi) RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).createBuilder(Api.LIZIZ).build().create(HotSpotDiscussApi.InterHotSpotDiscussApi.class);
            String word = hotSearchItem.getWord();
            String sentenceId = hotSearchItem.getSentenceId();
            ArrayList arrayList = (ArrayList) c413150G1u.b.getValue();
            Observable<HotSpotCommentListModel> observableRetry = null;
            if (arrayList != null) {
                numValueOf = Integer.valueOf(arrayList.size());
            } else {
                numValueOf = null;
            }
            Observable<HotSpotCommentListModel> commentList = interHotSpotDiscussApi.getCommentList(word, sentenceId, numValueOf, 20);
            if (commentList != null) {
                observableRetry = commentList.retry(3L);
            }
            Single.fromObservable(observableRetry).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new SingleObserver<HotSpotCommentListModel>() { // from class: X.0G1t
                @Override // io.reactivex.SingleObserver
                public final void onError(Throwable e) {
                    Intrinsics.checkNotNullParameter(e, "e");
                }

                @Override // io.reactivex.SingleObserver
                public final void onSubscribe(Disposable d) {
                    Intrinsics.checkNotNullParameter(d, "d");
                }

                @Override // io.reactivex.SingleObserver
                public final void onSuccess(HotSpotCommentListModel hotSpotCommentListModel) {
                    HotSpotCommentListModel t2 = hotSpotCommentListModel;
                    Intrinsics.checkNotNullParameter(t2, "t");
                    List<Comment> commentList2 = t2.getCommentList();
                    if (commentList2 != null && !commentList2.isEmpty()) {
                        ArrayList<Comment> value = c413150G1u.a.getValue();
                        if (value == null) {
                            value = new ArrayList<>();
                        }
                        List<Comment> commentList3 = t2.getCommentList();
                        Intrinsics.checkNotNull(commentList3);
                        value.addAll(commentList3);
                        c413150G1u.a.setValue(value);
                    }
                }
            });
        }
    }

    public final void LJI() {
        if (!this.h) {
            Disposable disposable = this.f;
            if (disposable != null) {
                disposable.dispose();
            }
            this.f = Observable.just(1).delay(10L, TimeUnit.SECONDS).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS111S0100000_24(new ALambdaS908S0100000_24(this, BuildConfig.VERSION_CODE), 48));
        }
    }

    public final void setHotSearchItem(HotSearchItem hotSearchItem) {
        this.b = hotSearchItem;
    }

    public final void setMDiscussAdapter(HotSpotDiscussAdapter hotSpotDiscussAdapter) {
        this.e = hotSpotDiscussAdapter;
    }

    @Override // X.InterfaceC1653590t1W
    public final void LIZ(InterfaceC1659530tB6 context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.f10413m = true;
        HotSpotDiscussRecyclerView mCommentListView = getMCommentListView();
        if (mCommentListView != null) {
            TimonTransmit.android_view_View_postDelayed(mCommentListView, new Runnable() { // from class: X.0dwH
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.LJII();
                    this.a.LJI();
                }
            }, 500L);
        }
    }

    @Override // X.InterfaceC1653590t1W
    public final void LIZIZ(InterfaceC1659530tB6 context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.f10413m = false;
        Disposable disposable = this.f;
        if (disposable != null) {
            disposable.dispose();
        }
        if (ViewUtils.LJI(getMDiscussGuide())) {
            ViewUtils.LJIILIIL(getMDiscussGuide(), 8);
            this.g.storeBoolean("hot_spot_discuss_guide_shown", true);
        }
        HotSpotDiscussAdapter hotSpotDiscussAdapter = this.e;
        if (hotSpotDiscussAdapter != null) {
            hotSpotDiscussAdapter.LLLLJI(hotSpotDiscussAdapter.b);
        }
        HotSpotDiscussRecyclerView mCommentListView = getMCommentListView();
        if (mCommentListView != null) {
            mCommentListView.scrollToPosition(0);
        }
        this.n = false;
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.hot.dis5.v.HotSpotDiscussView", "com_ss_android_ugc_aweme_hotspot_discuss_view_HotSpotDiscussView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void setState(int i) {
        String word;
        String enterFrom;
        int iIntValue;
        if (i != this.s) {
            this.s = i;
            if (i == 0) {
                if (!this.q) {
                    this.p = System.currentTimeMillis();
                    Integer numValueOf = Integer.valueOf(this.C.findLastVisibleItemPosition());
                    EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                    if (numValueOf != null) {
                        iIntValue = numValueOf.intValue();
                    } else {
                        iIntValue = 0;
                    }
                    eventMapBuilderNewBuilder.appendParam("cnt", iIntValue);
                    eventMapBuilderNewBuilder.appendParam("enter_from", "trending_page_hot_comment");
                    TrackerAttributionWrapper.mobClickHelperOnEventV3("hot_comment_show_cnt", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.hotspot.discuss.common.HotSpotDiscussMobHelper", "com.ss.android.ugc.aweme.hotspot.discuss.common.HotSpotDiscussMobHelper", "hotCommentShowCnt", "(Ljava/lang/Integer;)V", "0");
                    long j = this.p - this.o;
                    EventMapBuilder eventMapBuilderNewBuilder2 = EventMapBuilder.newBuilder();
                    eventMapBuilderNewBuilder2.appendParam("duration", j);
                    eventMapBuilderNewBuilder2.appendParam("enter_from", "trending_page");
                    TrackerAttributionWrapper.mobClickHelperOnEventV3("hot_comment_detail_page_duration", eventMapBuilderNewBuilder2.builder(), "com.ss.android.ugc.aweme.hotspot.discuss.common.HotSpotDiscussMobHelper", "com.ss.android.ugc.aweme.hotspot.discuss.common.HotSpotDiscussMobHelper", "hotCommentDetailPageDuration", "(J)V", "0");
                } else {
                    this.q = false;
                }
                this.C.findFirstCompletelyVisibleItemPosition();
                int iFindLastVisibleItemPosition = this.C.findLastVisibleItemPosition();
                this.l = false;
                getMBackView().setAlpha(0.0f);
                getMCommentListView().setAlpha(1.0f);
                ViewUtils.LJIILIIL(getMClose(), 4);
                getMCommentListView().a = false;
                LJII();
                HotSpotDiscussAdapter hotSpotDiscussAdapter = this.e;
                if (hotSpotDiscussAdapter != null) {
                    hotSpotDiscussAdapter.LLLLJI(iFindLastVisibleItemPosition);
                }
                getMCommentListView().setItemAnimator(getBubbleAnimator());
                getMPostComment().setBackground(getContext().getResources().getDrawable(R.drawable.__res_0x7f0824fd));
                getMRightZone().getLayoutParams().width = 0;
                LJIIIIZZ();
                return;
            }
            this.o = System.currentTimeMillis();
            this.l = true;
            if (ViewUtils.LJI(getMDiscussGuide())) {
                Disposable disposable = this.f;
                if (disposable != null) {
                    disposable.dispose();
                }
                ViewUtils.LJIILIIL(getMDiscussGuide(), 8);
                this.g.storeBoolean("hot_spot_discuss_guide_shown", true);
            }
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            valueAnimatorOfFloat.setDuration(400L);
            valueAnimatorOfFloat.addUpdateListener(new AUListenerS209S0100000_24(this, 29));
            valueAnimatorOfFloat.start();
            ViewUtils.LJIILIIL(getMClose(), 0);
            getMCommentListView().a = true;
            getMCommentListView().stopScroll();
            String previousPage = null;
            getMCommentListView().setItemAnimator(null);
            HotSpotDiscussAdapter hotSpotDiscussAdapter2 = this.e;
            if (hotSpotDiscussAdapter2 != null) {
                hotSpotDiscussAdapter2.LLLLL();
            }
            getMPostComment().setBackground(getContext().getResources().getDrawable(R.drawable.__res_0x7f0824fc));
            getMRightZone().getLayoutParams().width = (int) (ScreenUtils.getFixedScreenWidth(getContext()) * 0.2d);
            getMCloseZone();
            HotSpotParam hotSpotParam = getHotSpotParam();
            HotSearchItem hotSearchItem = this.b;
            if (hotSearchItem != null) {
                word = hotSearchItem.getWord();
            } else {
                word = null;
            }
            EventMapBuilder eventMapBuilderNewBuilder3 = EventMapBuilder.newBuilder();
            if (hotSpotParam != null) {
                enterFrom = hotSpotParam.getEnterFrom();
            } else {
                enterFrom = null;
            }
            eventMapBuilderNewBuilder3.appendParam("enter_from", enterFrom);
            if (hotSpotParam != null) {
                previousPage = hotSpotParam.getPreviousPage();
            }
            eventMapBuilderNewBuilder3.appendParam("previous_page", previousPage);
            eventMapBuilderNewBuilder3.appendParam("trending_topic", word);
            eventMapBuilderNewBuilder3.appendParam("is_comment_card", ProfileManager.VERSION);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("trending_comment_detail_click", eventMapBuilderNewBuilder3.builder(), "com.ss.android.ugc.aweme.hotspot.discuss.common.HotSpotDiscussMobHelper", "com.ss.android.ugc.aweme.hotspot.discuss.common.HotSpotDiscussMobHelper", "sendEnterDetailMode", "(Lcom/ss/android/ugc/aweme/search/model/HotSpotParam;Ljava/lang/String;Z)V", "0");
            String sentenceId = getSentenceId();
            EventMapBuilder eventMapBuilderNewBuilder4 = EventMapBuilder.newBuilder();
            String str = "";
            if (sentenceId == null) {
                sentenceId = "";
            }
            eventMapBuilderNewBuilder4.appendParam("sentence_id", sentenceId);
            eventMapBuilderNewBuilder4.appendParam("enter_from", "trending_page");
            TrackerAttributionWrapper.mobClickHelperOnEventV3("hot_comment_click", eventMapBuilderNewBuilder4.builder(), "com.ss.android.ugc.aweme.hotspot.discuss.common.HotSpotDiscussMobHelper", "com.ss.android.ugc.aweme.hotspot.discuss.common.HotSpotDiscussMobHelper", "hotCommentClick", "(Ljava/lang/String;)V", "0");
            String sentenceId2 = getSentenceId();
            EventMapBuilder eventMapBuilderNewBuilder5 = EventMapBuilder.newBuilder();
            if (sentenceId2 != null) {
                str = sentenceId2;
            }
            eventMapBuilderNewBuilder5.appendParam("sentence_id", str);
            eventMapBuilderNewBuilder5.appendParam("enter_from", "trending_page");
            TrackerAttributionWrapper.mobClickHelperOnEventV3("hot_comment_detail_show", eventMapBuilderNewBuilder5.builder(), "com.ss.android.ugc.aweme.hotspot.discuss.common.HotSpotDiscussMobHelper", "com.ss.android.ugc.aweme.hotspot.discuss.common.HotSpotDiscussMobHelper", "hotCommentDetailShow", "(Ljava/lang/String;)V", "0");
            if (this.i || this.j) {
                return;
            }
            HandlerC1073710dwE handlerC1073710dwE = this.r;
            Message message = new Message();
            message.what = 1;
            handlerC1073710dwE.sendMessageDelayed(message, 600L);
        }
    }

    @Override // X.InterfaceC1653590t1W
    public final void LIZLLL(InterfaceC1659530tB6 context, C1690660tzJ c1690660tzJ) {
        Intrinsics.checkNotNullParameter(context, "context");
        Disposable disposable = this.f;
        if (disposable != null) {
            disposable.dispose();
        }
        this.l = true;
        this.n = true;
        getMCommentListView().stopScroll();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC1653590t1W
    public final void LJ(InterfaceC1659530tB6 context, C1690660tzJ c1690660tzJ) {
        MutableLiveData mutableLiveData;
        Integer num;
        Intrinsics.checkNotNullParameter(context, "context");
        C1655106Ti c1655106Ti = this.d;
        if (c1655106Ti != null && (mutableLiveData = c1655106Ti.b) != null && (num = (Integer) mutableLiveData.getValue()) != null && num.intValue() == 0) {
            this.l = false;
            LJII();
            if (this.n) {
                this.n = false;
                LJI();
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HotSpotDiscussView(Context context, Fragment fragment) throws Throwable {
        super(context, null);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = fragment;
        int i = C14HE.LJIIL;
        boolean zLJJ = C920003bv.LIZ.LJJ();
        Keva repo = Keva.getRepo("hot_spot_keva_repo");
        this.g = repo;
        this.h = repo.getBoolean("hot_spot_discuss_guide_shown", false);
        this.i = repo.getBoolean("hot_spot_discuss_detail_guide_shown", false);
        this.q = true;
        final Looper looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper();
        TransmitHandler transmitHandler = new TransmitHandler(looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper) { // from class: X.0dwE
            @Override // android.os.Handler
            public final void handleMessage(Message message) {
                try {
                    StackCarrier.replay(message);
                    LJI(message);
                } finally {
                    StackCarrier.restore();
                }
            }

            public final void LJI(Message msg) {
                Intrinsics.checkNotNullParameter(msg, "msg");
                if (msg.what == 1) {
                    HotSpotDiscussView hotSpotDiscussView = this.r;
                    hotSpotDiscussView.j = true;
                    ViewUtils.LJIILIIL(hotSpotDiscussView.getMDiscussDetailGuide(), 0);
                    AnimationImageView mDiscussDetailGuide = this.r.getMDiscussDetailGuide();
                    Intrinsics.checkNotNullExpressionValue(mDiscussDetailGuide, "access$getMDiscussDetailGuide(...)");
                    C03ZF.LIZ(mDiscussDetailGuide, false, 200L, false, null, null, 28);
                    this.r.getMDiscussDetailGuide().playAnimation();
                    this.r.g.storeBoolean("hot_spot_discuss_detail_guide_shown", true);
                }
            }
        };
        QmiHandler.setName2(transmitHandler, "HotSpotDiscussView_<init>_mHandler");
        this.r = (HandlerC1073710dwE) transmitHandler;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d1609, this, true);
        Activity activity = ViewUtils.getActivity(context);
        Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        this.d = (C1655106Ti) ViewModelProviders.of((FragmentActivity) activity).get(C1655106Ti.class);
        this.s = -1;
        this.f10414t = LazyKt__LazyJVMKt.lazy(new ALambdaS855S0100000_24(this, 596));
        this.u = LazyKt__LazyJVMKt.lazy(new ALambdaS855S0100000_24(this, 592));
        this.v = LazyKt__LazyJVMKt.lazy(new ALambdaS855S0100000_24(this, 593));
        this.w = LazyKt__LazyJVMKt.lazy(new ALambdaS834S0100000_3(this, 525));
        this.x = LazyKt__LazyJVMKt.lazy(new ALambdaS834S0100000_3(this, 526));
        this.y = LazyKt__LazyJVMKt.lazy(new ALambdaS855S0100000_24(this, 598));
        this.z = LazyKt__LazyJVMKt.lazy(new ALambdaS855S0100000_24(this, 597));
        this.A = LazyKt__LazyJVMKt.lazy(new ALambdaS853S0100000_22(context, 743));
        this.B = LazyKt__LazyJVMKt.lazy(new ALambdaS855S0100000_24(this, 591));
        this.C = new HotSpotDiscussScrollLinearLayoutManager(context);
        this.D = LazyKt__LazyJVMKt.lazy(new ALambdaS855S0100000_24(this, 595));
        this.E = LazyKt__LazyJVMKt.lazy(new ALambdaS855S0100000_24(this, 594));
        this.F = LazyKt__LazyJVMKt.lazy(new ALambdaS855S0100000_24(this, 599));
        this.G = LazyKt__LazyJVMKt.lazy(new ALambdaS855S0100000_24(this, 590));
        this.H = LazyKt__LazyJVMKt.lazy(new ALambdaS549S0200000_24(this, context, 78));
        this.I = LazyKt__LazyJVMKt.lazy(AFLambdaS322S0000000_24.get$arr$(472));
        if (!zLJJ) {
            getMCloseZone().getLayoutParams().height = UnitUtils.dp2px(82.0d);
            getBottomPlaceHolder().getLayoutParams().height = UnitUtils.dp2px(58.0d);
        }
        String sentenceId = getSentenceId();
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("sentence_id", sentenceId == null ? "" : sentenceId);
        eventMapBuilderNewBuilder.appendParam("enter_from", "trending_page");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("hot_comment_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.hotspot.discuss.common.HotSpotDiscussMobHelper", "com.ss.android.ugc.aweme.hotspot.discuss.common.HotSpotDiscussMobHelper", "hotCommentShow", "(Ljava/lang/String;)V", "0");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(getMPostComment(), new ACListenerS61S0100000_24(this, 90));
    }

    @Override // X.InterfaceC1653590t1W
    public final void LIZJ(InterfaceC1659530tB6 feedContext, Aweme aweme, VideoItemParams itemParams) {
        MutableLiveData<HotSearchItem> mutableLiveData;
        MutableLiveData<Boolean> mutableLiveData2;
        MutableLiveData mutableLiveData3;
        MutableLiveData mutableLiveData4;
        Intrinsics.checkNotNullParameter(feedContext, "feedContext");
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(itemParams, "itemParams");
        getMCommentListView();
        this.k = aweme;
        Activity activity = ViewUtils.getActivity(getContext());
        Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        FragmentActivity fragmentActivity = (FragmentActivity) activity;
        ViewModelProvider viewModelProviderOf = ViewModelProviders.of(fragmentActivity);
        String hotSpot = aweme.getHotSpot();
        if (hotSpot == null) {
            hotSpot = "";
        }
        C413150G1u c413150G1u = (C413150G1u) viewModelProviderOf.get(hotSpot, C413150G1u.class);
        this.c = c413150G1u;
        if (c413150G1u != null) {
            String sentenceId = getSentenceId();
            Intrinsics.checkNotNullParameter(sentenceId, "sentenceId");
            ArrayList<Comment> arrayList = ((ISearchService) ServiceManagerExt.getOrDefault((Class<DownGradeSearchService>) ISearchService.class, new DownGradeSearchService())).LLIFFJFJJ().get(sentenceId);
            ArrayList<Comment> arrayList2 = new ArrayList<>();
            List<Comment> spotDiscussList = aweme.getSpotDiscussList();
            if (spotDiscussList != null && !spotDiscussList.isEmpty()) {
                arrayList2.addAll(aweme.getSpotDiscussList());
            }
            if (arrayList != null && !arrayList.isEmpty()) {
                if (arrayList2.size() > 3) {
                    arrayList2.addAll(3, arrayList);
                } else {
                    arrayList2.addAll(arrayList);
                }
            }
            if (!arrayList2.isEmpty()) {
                c413150G1u.a.setValue(arrayList2);
            }
        }
        C413150G1u c413150G1u2 = this.c;
        if (c413150G1u2 != null && (mutableLiveData4 = c413150G1u2.b) != null) {
            mutableLiveData4.observe(fragmentActivity, new AObjectS162S0100000_24(this, 77));
        }
        C1655106Ti c1655106Ti = this.d;
        if (c1655106Ti != null && (mutableLiveData3 = c1655106Ti.b) != null) {
            mutableLiveData3.observe(fragmentActivity, new AObjectS141S0100000_1(this, 48));
        }
        C1655106Ti c1655106Ti2 = this.d;
        if (c1655106Ti2 != null && (mutableLiveData2 = c1655106Ti2.c) != null) {
            mutableLiveData2.observe(fragmentActivity, new AObjectS162S0100000_24(this, 78));
        }
        C1655106Ti c1655106Ti3 = this.d;
        if (c1655106Ti3 != null && (mutableLiveData = c1655106Ti3.d) != null) {
            mutableLiveData.observe(fragmentActivity, new AObjectS80S0200000_24(aweme, this, 11));
        }
        C1655106Ti c1655106Ti4 = this.d;
        if (c1655106Ti4 != null) {
            c1655106Ti4.Yk1(0);
        }
        HotSpotDiscussRecyclerView mCommentListView = getMCommentListView();
        if (mCommentListView != null) {
            TimonTransmit.android_view_View_post(mCommentListView, new Runnable() { // from class: X.0dwC
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    int iFindLastVisibleItemPosition = this.a.getMLayoutManager().findLastVisibleItemPosition();
                    if (iFindLastVisibleItemPosition <= 0) {
                        return;
                    }
                    HotSpotDiscussAdapter mDiscussAdapter = this.a.getMDiscussAdapter();
                    if (mDiscussAdapter != null) {
                        mDiscussAdapter.b = iFindLastVisibleItemPosition;
                    }
                    HotSpotDiscussAdapter mDiscussAdapter2 = this.a.getMDiscussAdapter();
                    if (mDiscussAdapter2 != null) {
                        mDiscussAdapter2.LLLLJI(iFindLastVisibleItemPosition);
                    }
                }
            });
        }
        HotSpotDiscussRecyclerView mCommentListView2 = getMCommentListView();
        if (mCommentListView2 != null) {
            mCommentListView2.scrollToPosition(0);
        }
    }
}
