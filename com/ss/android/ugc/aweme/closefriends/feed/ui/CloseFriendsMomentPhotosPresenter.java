package com.ss.android.ugc.aweme.closefriends.feed.ui;

import X.C1402410mUO;
import X.C1402420mUP;
import X.C1655810t56;
import X.C1661630tEU;
import X.C21629519e6;
import X.C782080UfL;
import X.C818380Vwn;
import X.C871930Y2i;
import X.C895103Va;
import X.C964780b6X;
import X.InterfaceC1661780tEj;
import Y.ACallableS429S0100000_42;
import Y.AConsumerS116S0100000_29;
import Y.AObjectS166S0100000_29;
import Y.AObserverS259S0100000_29;
import android.content.Context;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.closefriends.doublecamera.refactor.module.ui.AbstractBackViewProxy;
import com.ss.android.ugc.aweme.closefriends.doublecamera.refactor.module.ui.DualCameraMediaType;
import com.ss.android.ugc.aweme.closefriends.doublecamera.refactor.module.utils.DualCameraFactory;
import com.ss.android.ugc.aweme.closefriends.experiment.MomentBugfixSwitchSettings;
import com.ss.android.ugc.aweme.closefriends.feed.ui.CloseFriendsMomentPhotosPresenter;
import com.ss.android.ugc.aweme.closefriends.moment.utils.MomentUtilsInnerKt;
import com.ss.android.ugc.aweme.closefriends.moment.view.MomentRoundedImageView;
import com.ss.android.ugc.aweme.closefriends.service.MomentService;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.familiar.feed.api.FeedPinchService;
import com.ss.android.ugc.aweme.familiar.feed.api.IPinchViewModel;
import com.ss.android.ugc.aweme.familiar.service.FamiliarTabService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeStatistics;
import com.ss.android.ugc.aweme.feed.model.StoryGroupStruct;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.feed.ui.seekbar.PlayerControllerVideoStatusEvent;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.utils.ObjectExtKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.Observable;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS383S0000000_25;
import kotlin.jvm.internal.AFLambdaS387S0000000_29;
import kotlin.jvm.internal.ALambdaS860S0100000_29;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import t.TimonTransmit;

/* loaded from: classes24.dex */
public final class CloseFriendsMomentPhotosPresenter extends C818380Vwn {

    /* renamed from: m, reason: collision with root package name */
    public final View f8916m;
    public long n;
    public View o;
    public SmartImageView p;
    public boolean q;
    public boolean r;
    public boolean s;

    /* renamed from: t, reason: collision with root package name */
    public IPinchViewModel f8917t;
    public final Lazy u;
    public final C1661630tEU v;
    public final List<Function0<Unit>> w;
    public boolean x;

    @Override // X.C818150VwQ, com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onUnBind() {
        super.onUnBind();
        this.n = 0L;
        this.s = true;
        this.x = true;
        Iterator it = ((ArrayList) this.w).iterator();
        while (it.hasNext()) {
            ((Function0) it.next()).invoke();
        }
    }

    public final void W() {
        Function0<? extends ImageView> function0;
        int iHashCode;
        QLiveData<String> qLiveData;
        QLiveData<Integer> qLiveData2;
        FeedItemFragmentVM feedItemFragmentVM = this.e;
        if (feedItemFragmentVM != null && (qLiveData2 = feedItemFragmentVM.Q) != null) {
            qLiveData2.postValue(2);
        }
        FeedItemFragmentVM feedItemFragmentVM2 = this.e;
        if (feedItemFragmentVM2 != null && (qLiveData = feedItemFragmentVM2.h) != null) {
            qLiveData.postValue("");
        }
        C1655810t56 c1655810t56 = this.f;
        if (c1655810t56 != null) {
            c1655810t56.I = new ALambdaS860S0100000_29(this, 157);
        }
        SmartImageView smartImageView = this.p;
        if (smartImageView != null) {
            TimonTransmit.android_view_View_post(smartImageView, new Runnable() { // from class: X.0mUK
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    FragmentActivity fragmentActivityTryAsFragmentActivity;
                    FeedPinchService feedPinchService = FeedPinchService.INSTANCE;
                    Context context = this.a.a;
                    if (context != null) {
                        fragmentActivityTryAsFragmentActivity = ObjectExtKt.tryAsFragmentActivity(context);
                    } else {
                        fragmentActivityTryAsFragmentActivity = null;
                    }
                    IPinchViewModel pinchViewModel = feedPinchService.getPinchViewModel(fragmentActivityTryAsFragmentActivity, this.a.h);
                    if (pinchViewModel != null) {
                        pinchViewModel.FP();
                        pinchViewModel.fA();
                    }
                }
            });
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("currentCloseFriendsMomentImageView is ");
        C1655810t56 c1655810t562 = this.f;
        if (c1655810t562 != null) {
            function0 = c1655810t562.I;
        } else {
            function0 = null;
        }
        sb.append(function0);
        sb.append(", mFeedFamiliarViewModel is ");
        C1655810t56 c1655810t563 = this.f;
        if (c1655810t563 != null) {
            iHashCode = c1655810t563.hashCode();
        } else {
            iHashCode = 0;
        }
        sb.append(iHashCode);
        CrashlyticsWrapper.log("Moment_afterInitPinch", StringBuilderCache.release(sb));
    }

    @Override // X.C818380Vwn
    public final void T(VideoItemParams videoItemParams) {
        super.T(videoItemParams);
        if (videoItemParams != null) {
            FeedParam feedParamLJJ = videoItemParams.LJJ();
            if (feedParamLJJ != null) {
                feedParamLJJ.getEnterFrom();
            }
            FeedParam feedParamLJJ2 = videoItemParams.LJJ();
            if (feedParamLJJ2 != null) {
                feedParamLJJ2.getPreviousPage();
            }
            FeedParam feedParamLJJ3 = videoItemParams.LJJ();
            if (feedParamLJJ3 != null) {
                feedParamLJJ3.getEnterMethodValue();
            }
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onReceiveVideoPlayerStatusEvent(C871930Y2i event) {
        String aid;
        Boolean boolLIZ;
        Intrinsics.checkNotNullParameter(event, "event");
        Aweme aweme = this.j;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        if (Intrinsics.areEqual(aid, event.LJFF) && event.LIZJ == 0 && Intrinsics.areEqual(event.LJ, this.h)) {
            C964780b6X c964780b6X = (C964780b6X) MomentBugfixSwitchSettings.LIZIZ.getValue();
            if (c964780b6X == null || (boolLIZ = c964780b6X.LIZ()) == null || boolLIZ.booleanValue()) {
                V(null);
            }
        }
    }

    public CloseFriendsMomentPhotosPresenter(View holderRootView) {
        Intrinsics.checkNotNullParameter(holderRootView, "holderRootView");
        this.f8916m = holderRootView;
        this.s = true;
        this.u = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 159));
        InterfaceC1661780tEj interfaceC1661780tEj = new InterfaceC1661780tEj() { // from class: X.0mUM
            @Override // X.InterfaceC1661780tEj
            public final boolean checkTaskEnable() {
                return true;
            }

            @Override // X.InterfaceC1661780tEj
            public final void LIZ(float f, long j, float f2) {
                FeedItemFragmentVM feedItemFragmentVM;
                QLiveData<String> qLiveData;
                StoryGroupStruct storyGroup;
                QLiveData<String> qLiveData2;
                QLiveData<C1348690l5k> qLiveData3;
                String aid;
                CloseFriendsMomentPhotosPresenter closeFriendsMomentPhotosPresenter = this.LIZ;
                C1655810t56 c1655810t56 = closeFriendsMomentPhotosPresenter.f;
                if (c1655810t56 != null && (qLiveData3 = c1655810t56.w) != null) {
                    Aweme aweme = closeFriendsMomentPhotosPresenter.j;
                    if (aweme != null) {
                        aid = aweme.getAid();
                    } else {
                        aid = null;
                    }
                    qLiveData3.postValue(new C1348690l5k(0, 100L, f, aid));
                }
                if (f == 100.0f) {
                    CloseFriendsMomentPhotosPresenter closeFriendsMomentPhotosPresenter2 = this.LIZ;
                    FeedItemFragmentVM feedItemFragmentVM2 = closeFriendsMomentPhotosPresenter2.e;
                    if (feedItemFragmentVM2 != null && (qLiveData2 = feedItemFragmentVM2.b4) != null) {
                        qLiveData2.postValue("");
                    }
                    SmartImageView smartImageView = closeFriendsMomentPhotosPresenter2.p;
                    if (smartImageView != null && smartImageView.getLocalVisibleRect(new Rect())) {
                        IPinchViewModel iPinchViewModel = closeFriendsMomentPhotosPresenter2.f8917t;
                        if ((iPinchViewModel != null && iPinchViewModel.XA0()) || MomentService.INSTANCE.LJIIIZ(closeFriendsMomentPhotosPresenter2.j)) {
                            return;
                        }
                        Aweme aweme2 = closeFriendsMomentPhotosPresenter2.k;
                        if (aweme2 != null && (storyGroup = aweme2.getStoryGroup()) != null && storyGroup.getTotal() == 1) {
                            return;
                        }
                        Aweme aweme3 = closeFriendsMomentPhotosPresenter2.k;
                        if ((aweme3 != null && aweme3.getStoryGroup() == null) || (feedItemFragmentVM = closeFriendsMomentPhotosPresenter2.e) == null || (qLiveData = feedItemFragmentVM.V3) == null) {
                            return;
                        }
                        qLiveData.postValue("");
                    }
                }
            }
        };
        C1661630tEU c1661630tEU = new C1661630tEU("close_moment_photos", 4000L, 100L);
        c1661630tEU.f = interfaceC1661780tEj;
        this.v = c1661630tEU;
        ArrayList arrayList = new ArrayList();
        arrayList.add(new ALambdaS860S0100000_29(this, 158));
        this.w = arrayList;
        this.x = true;
    }

    @Override // X.C818380Vwn
    public final void initView(View rootView) {
        MomentRoundedImageView momentRoundedImageView;
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        Lazy lazy = DualCameraFactory.LIZ;
        DualCameraMediaType mediaType = DualCameraMediaType.Photo;
        Intrinsics.checkNotNullParameter(mediaType, "mediaType");
        if (C782080UfL.LIZ[mediaType.ordinal()] == 1) {
            new AbstractBackViewProxy() { // from class: X.0mUN
            };
            DualCameraFactory.LIZ.getValue();
        }
        this.o = getQuery().find(R.id.dyc).view();
        SmartImageView smartImageView = (SmartImageView) getQuery().find(R.id.dx__res_0x7f0a1da6).view();
        if ((smartImageView instanceof MomentRoundedImageView) && (momentRoundedImageView = (MomentRoundedImageView) smartImageView) != null) {
            momentRoundedImageView.setRadius(MomentUtilsInnerKt.LJ());
        }
        this.p = smartImageView;
    }

    @Override // X.C818380Vwn, X.C818150VwQ
    public final void observeVM(Fragment fragment) {
        QLiveData<String> qLiveData;
        QLiveData<Boolean> qLiveData2;
        QLiveData<Boolean> qLiveData3;
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        super.observeVM(fragment);
        FeedItemFragmentVM feedItemFragmentVM = this.e;
        if (feedItemFragmentVM != null && (qLiveData3 = feedItemFragmentVM.b) != null) {
            qLiveData3.observe(fragment, new AObserverS259S0100000_29(this, 37));
        }
        FeedItemFragmentVM feedItemFragmentVM2 = this.e;
        if (feedItemFragmentVM2 != null && (qLiveData2 = feedItemFragmentVM2.R) != null) {
            qLiveData2.observe(fragment, new AObserverS259S0100000_29(this, 38));
        }
        FeedItemFragmentVM feedItemFragmentVM3 = this.e;
        if (feedItemFragmentVM3 != null && (qLiveData = feedItemFragmentVM3.k) != null) {
            qLiveData.observe(fragment, new AObserverS259S0100000_29(this, 39));
        }
        IPinchViewModel pinchViewModel = FeedPinchService.INSTANCE.getPinchViewModel(fragment.getActivity(), this.h);
        if (pinchViewModel != null) {
            pinchViewModel.JT0("click");
            pinchViewModel.TI0(fragment, new AObjectS166S0100000_29(this, 57));
        } else {
            pinchViewModel = null;
        }
        this.f8917t = pinchViewModel;
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onSimulateVideoPauseEvent(PlayerControllerVideoStatusEvent event) {
        String aid;
        String aid2;
        QLiveData<String> qLiveData;
        QLiveData<Integer> qLiveData2;
        Intrinsics.checkNotNullParameter(event, "event");
        Aweme aweme = event.LIZ;
        if (aweme != null && (aid = aweme.getAid()) != null) {
            Aweme aweme2 = this.j;
            if (aweme2 != null) {
                aid2 = aweme2.getAid();
            } else {
                aid2 = null;
            }
            if (aid.equals(aid2)) {
                int i = event.LIZJ;
                if (i != 1) {
                    if (i == 2) {
                        W();
                        return;
                    }
                    return;
                }
                FeedItemFragmentVM feedItemFragmentVM = this.e;
                if (feedItemFragmentVM != null && (qLiveData2 = feedItemFragmentVM.Q) != null) {
                    qLiveData2.postValue(3);
                }
                FeedItemFragmentVM feedItemFragmentVM2 = this.e;
                if (feedItemFragmentVM2 == null || (qLiveData = feedItemFragmentVM2.i) == null) {
                    return;
                }
                qLiveData.postValue("");
            }
        }
    }

    public final void V(String str) {
        String authorUid;
        String uid;
        String aid;
        String str2;
        int awemeType;
        Object objValueOf;
        Object objValueOf2;
        String authorUid2;
        String uid2;
        String str3;
        String str4;
        Video video;
        User author;
        User author2;
        AwemeStatistics statistics;
        User author3;
        Aweme aweme = this.j;
        if (aweme != null && aweme.isMomentFromCache) {
            return;
        }
        String strLJI = C21629519e6.LJI(aweme);
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", this.h);
        Object objValueOf3 = null;
        eventMapBuilderNewBuilder.appendParam("enter_method", (String) null);
        eventMapBuilderNewBuilder.appendParam("moment_type", strLJI);
        Aweme aweme2 = this.j;
        if (aweme2 != null) {
            authorUid = aweme2.getAuthorUid();
        } else {
            authorUid = null;
        }
        eventMapBuilderNewBuilder.appendParam("is_host", Intrinsics.areEqual(authorUid, AccountProxyService.userService().getCurUserId()) ? 1 : 0);
        Aweme aweme3 = this.j;
        if (aweme3 == null || (author3 = aweme3.getAuthor()) == null || (uid = author3.getUid()) == null) {
            uid = "";
        }
        eventMapBuilderNewBuilder.appendParam("to_user_id", uid);
        Aweme aweme4 = this.j;
        if (aweme4 == null || (aid = aweme4.getAid()) == null) {
            aid = "";
        }
        eventMapBuilderNewBuilder.appendParam("group_id", aid);
        Aweme aweme5 = this.j;
        if (aweme5 != null && C1402420mUP.LJ(aweme5)) {
            str2 = "full";
        } else {
            str2 = "square";
        }
        eventMapBuilderNewBuilder.appendParam("pic_frame", str2);
        Aweme aweme6 = this.j;
        if (aweme6 != null) {
            awemeType = aweme6.getAwemeType();
        } else {
            awemeType = 122;
        }
        eventMapBuilderNewBuilder.appendParam("aweme_type", awemeType);
        Aweme aweme7 = this.j;
        if (aweme7 != null && (statistics = aweme7.getStatistics()) != null) {
            objValueOf = Long.valueOf(statistics.getDiggCount());
        } else {
            objValueOf = null;
        }
        eventMapBuilderNewBuilder.appendParam("like_cnt", objValueOf);
        Aweme aweme8 = this.j;
        if (aweme8 != null && (author2 = aweme8.getAuthor()) != null) {
            objValueOf2 = Integer.valueOf(author2.getFollowStatus());
        } else {
            objValueOf2 = null;
        }
        eventMapBuilderNewBuilder.appendParam("relation_tag", objValueOf2);
        if (str == null) {
            str = "";
        }
        eventMapBuilderNewBuilder.appendParam(Scene.SCENE_SERVICE, str);
        Aweme aweme9 = this.j;
        if (aweme9 != null) {
            authorUid2 = aweme9.getAuthorUid();
        } else {
            authorUid2 = null;
        }
        eventMapBuilderNewBuilder.appendParam("close_friends_relation_tag", C1402410mUO.LIZ(authorUid2));
        Aweme aweme10 = this.j;
        if (aweme10 != null && (author = aweme10.getAuthor()) != null) {
            uid2 = author.getUid();
        } else {
            uid2 = null;
        }
        eventMapBuilderNewBuilder.appendParam("author_id", uid2);
        Aweme aweme11 = this.j;
        if (aweme11 != null && aweme11.isFamiliar()) {
            str3 = ProfileManager.VERSION;
        } else {
            str3 = "0";
        }
        eventMapBuilderNewBuilder.appendParam("is_familiar", str3);
        Aweme aweme12 = this.j;
        if (aweme12 != null && aweme12.original == 0) {
            str4 = "upload";
        } else {
            str4 = "shoot";
        }
        eventMapBuilderNewBuilder.appendParam("content_source", str4);
        if (C21629519e6.LJIJ(this.j)) {
            Aweme aweme13 = this.j;
            if (aweme13 != null && (video = aweme13.getVideo()) != null) {
                objValueOf3 = Integer.valueOf(video.getDuration());
            }
            eventMapBuilderNewBuilder.appendParam("voice_duration", objValueOf3);
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3("close_friends_moment_play", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.closefriends.feed.ui.CloseFriendsMomentPhotosPresenter", "com.ss.android.ugc.aweme.closefriends.feed.ui.CloseFriendsMomentPhotosPresenter", "mobCLoseMomentPlay", "(Ljava/lang/String;)V", "0");
    }

    /* JADX WARN: Removed duplicated region for block: B:82:0x0118  */
    @Override // X.C818380Vwn
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void bind(com.ss.android.ugc.aweme.feed.model.VideoItemParams r21) {
        /*
            Method dump skipped, instructions count: 468
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.closefriends.feed.ui.CloseFriendsMomentPhotosPresenter.bind(com.ss.android.ugc.aweme.feed.model.VideoItemParams):void");
    }

    public final void Y(String str, boolean z) {
        String uid;
        String str2;
        String aid;
        User author;
        Boolean boolLIZ;
        String authorUid;
        FeedItemFragmentVM feedItemFragmentVM;
        QLiveData<String> qLiveData;
        String str3 = "";
        if (this.q) {
            W();
            if (!this.v.g && (feedItemFragmentVM = this.e) != null && (qLiveData = feedItemFragmentVM.b4) != null) {
                qLiveData.postValue("");
            }
            if (z) {
                if (!this.r) {
                    Aweme aweme = this.j;
                    if (aweme != null) {
                        long createTime = aweme.getCreateTime();
                        C895103Va c895103Va = C895103Va.a;
                        Aweme aweme2 = this.j;
                        if (aweme2 == null || (authorUid = aweme2.getAuthorUid()) == null) {
                            authorUid = "";
                        }
                        C895103Va.LIZLLL(createTime, authorUid);
                    }
                    FamiliarTabService.INSTANCE.repetitionService().setAwemeRead(this.j, this.h);
                    Observable.fromCallable(new ACallableS429S0100000_42(this, 5)).subscribeOn(Schedulers.io()).subscribe(new AConsumerS116S0100000_29((Function1) AFLambdaS387S0000000_29.get$arr$(41), 33), new AConsumerS116S0100000_29((Function1) AFLambdaS383S0000000_25.get$arr$(272), 33));
                    C21629519e6.LJI(this.j);
                    C964780b6X c964780b6X = (C964780b6X) MomentBugfixSwitchSettings.LIZIZ.getValue();
                    if (c964780b6X != null && (boolLIZ = c964780b6X.LIZ()) != null && !boolLIZ.booleanValue()) {
                        V(str);
                    }
                }
            } else {
                return;
            }
        } else if (!z) {
            return;
        }
        if (!this.s) {
            this.s = true;
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("enter_from", this.h);
            Aweme aweme3 = this.j;
            if (aweme3 == null || (author = aweme3.getAuthor()) == null || (uid = author.getUid()) == null) {
                uid = "";
            }
            eventMapBuilderNewBuilder.appendParam("to_user_id", uid);
            Aweme aweme4 = this.j;
            if (aweme4 != null && (aid = aweme4.getAid()) != null) {
                str3 = aid;
            }
            eventMapBuilderNewBuilder.appendParam("group_id", str3);
            eventMapBuilderNewBuilder.appendParam("duration", System.nanoTime() - this.n);
            if (this.r) {
                str2 = ProfileManager.VERSION;
            } else {
                str2 = "0";
            }
            eventMapBuilderNewBuilder.appendParam("is_read", str2);
            eventMapBuilderNewBuilder.appendParam("start_time", this.n);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("moment_show_duration", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.closefriends.feed.ui.CloseFriendsMomentPhotosPresenter", "com.ss.android.ugc.aweme.closefriends.feed.ui.CloseFriendsMomentPhotosPresenter", "sendSlideMomentShowMob", "()V", "0");
        }
        if (!this.r && this.q) {
            this.r = true;
        }
    }

    public final void X(int i, int i2, SmartImageView smartImageView) {
        String aid;
        float fLIZLLL;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setPhotoSize for aweme: ");
        Aweme aweme = this.j;
        String aid2 = null;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        sb.append(aid);
        sb.append(" with parentWidth: ");
        sb.append(i);
        sb.append(", parentHeight: ");
        sb.append(i2);
        StringBuilderCache.release(sb);
        ViewGroup.LayoutParams layoutParams = smartImageView.getLayoutParams();
        layoutParams.width = i;
        Aweme aweme2 = this.j;
        if (aweme2 == null || !C1402420mUP.LIZ(C1402420mUP.LIZLLL(aweme2), 0.5625f)) {
            float f = i;
            Aweme aweme3 = this.j;
            if (aweme3 != null) {
                fLIZLLL = C1402420mUP.LIZLLL(aweme3);
            } else {
                fLIZLLL = 0.75f;
            }
            i2 = (int) (f / fLIZLLL);
        }
        layoutParams.height = i2;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("setPhotoSize for aweme: ");
        Aweme aweme4 = this.j;
        if (aweme4 != null) {
            aid2 = aweme4.getAid();
        }
        sb2.append(aid2);
        sb2.append(" with actual width: ");
        sb2.append(layoutParams.width);
        sb2.append(", height: ");
        sb2.append(layoutParams.height);
        StringBuilderCache.release(sb2);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(smartImageView, layoutParams);
        View view = this.o;
        if (view != null) {
            view.removeOnLayoutChangeListener((View.OnLayoutChangeListener) this.u.getValue());
        }
    }
}
