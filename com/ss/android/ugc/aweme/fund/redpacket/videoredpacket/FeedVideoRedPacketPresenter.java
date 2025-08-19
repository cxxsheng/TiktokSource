package com.ss.android.ugc.aweme.fund.redpacket.videoredpacket;

import X.AbstractC1079860e69;
import X.C0MRZ;
import X.C10W6;
import X.C1745320vPT;
import X.C1748690vUu;
import X.C1750190vXK;
import X.C1AYN;
import X.C1AYO;
import X.C2002107m4;
import X.C21629519e6;
import X.C2185371AYa;
import X.C2185401AYd;
import X.C2185411AYe;
import X.C2185421AYf;
import X.C23435090c;
import Y.ACListenerS57S0200000_46;
import Y.AObserverS273S0100000_46;
import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import android.view.View;
import android.widget.ProgressBar;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.memoryx.StringBuilderCache;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.service.IAccountService;
import com.ss.android.ugc.aweme.account.service.IAccountUserService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.bottomaction.ab.BottomActionReverseConfig;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.fund.redpacket.RedPacketReceiveActivity;
import com.ss.android.ugc.aweme.fund.redpacket.def.VideoRedPacketStatus;
import com.ss.android.ugc.aweme.fund.redpacket.model.RedPacketInfo;
import com.ss.android.ugc.aweme.fund.redpacket.model.RedPacketInfoResponse;
import com.ss.android.ugc.aweme.fund.redpacket.model.RedPacketReceiveConditionCheckInfo;
import com.ss.android.ugc.aweme.fund.redpacket.model.VideoRedPacketConfig;
import com.ss.android.ugc.aweme.fund.redpacket.settings.IMRedPacketCommonConfig;
import com.ss.android.ugc.aweme.fund.redpacket.settings.IMRedPacketCoverConfig;
import com.ss.android.ugc.aweme.fund.redpacket.videoredpacket.api.VideoRedPacketApi;
import com.ss.android.ugc.aweme.fund.redpacket.videoredpacket.model.RedPacketRecvCondition;
import com.ss.android.ugc.aweme.im.sdk.utils.IMKevaConfig;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.ui.QUIManager;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS170S1100000_46;
import kotlin.jvm.internal.ALambdaS930S0100000_46;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* loaded from: classes42.dex */
public final class FeedVideoRedPacketPresenter extends AbstractC1079860e69 {
    public View a;
    public DuxImageView b;
    public DuxTextView c;
    public ProgressBar d;
    public RedPacketInfoResponse f;
    public boolean j;
    public boolean k;
    public String e = "";
    public VideoRedPacketStatus g = VideoRedPacketStatus.UN_OPEN;
    public int h = RedPacketRecvCondition.ONLY_FANS.getValue();
    public final Context i = PlatformAbility.LIZIZ.getApplication().getApplicationContext();

    public final void Z() {
        setModuleVisibility(8);
        this.j = false;
    }

    @Override // X.AbstractC1079860e69, X.C818150VwQ, com.ss.android.ugc.aweme.kiwi.presenter.QIMust
    public final void mustUnbind() {
        super.mustUnbind();
        EventBusWrapper.unregister(this);
        setModuleVisibility(8);
    }

    @Override // X.C818150VwQ
    public final void unBindSafe() {
        super.unBindSafe();
        EventBusWrapper.unregister(this);
        setModuleVisibility(8);
    }

    public final boolean U() {
        FragmentActivity fragmentActivity;
        Context context = getQContext().context();
        if (context instanceof FragmentActivity) {
            fragmentActivity = (FragmentActivity) context;
        } else {
            fragmentActivity = null;
        }
        Aweme awemeAl1 = C2002107m4.al1(fragmentActivity);
        if (awemeAl1 != null && !Intrinsics.areEqual(awemeAl1.getAid(), this.videoItemParams.getAweme().getAid())) {
            return false;
        }
        return true;
    }

    public final void a0() {
        String str;
        Aweme aweme;
        W(true);
        VideoItemParams videoItemParams = this.videoItemParams;
        if (videoItemParams == null || (aweme = videoItemParams.getAweme()) == null || (str = aweme.favourRpNo) == null) {
            str = "";
        }
        VideoRedPacketApi.Companion companion = VideoRedPacketApi.LIZ;
        String eventType = this.videoItemParams.LJJ().getEventType();
        Intrinsics.checkNotNullExpressionValue(eventType, "getEventType(...)");
        VideoRedPacketApi.Companion.LIZLLL(companion, str, eventType, new ALambdaS930S0100000_46(this, 450), new ALambdaS930S0100000_46(this, 451));
    }

    public final C1AYO T() {
        RedPacketInfo redPacketInfoLJJLIIIJLLLLLLLZ;
        String str;
        String authorUid;
        String aid;
        RedPacketInfoResponse redPacketInfoResponse = this.f;
        if (redPacketInfoResponse != null) {
            redPacketInfoLJJLIIIJLLLLLLLZ = redPacketInfoResponse.LJJLIIIJLLLLLLLZ();
        } else {
            redPacketInfoLJJLIIIJLLLLLLLZ = null;
        }
        Aweme aweme = this.videoItemParams.getAweme();
        String str2 = "";
        if (aweme == null || (str = aweme.favourRpNo) == null) {
            str = "";
        }
        C1AYO c1ayo = new C1AYO(redPacketInfoLJJLIIIJLLLLLLLZ, str, "");
        c1ayo.LIZLLL = "selfvideo_page";
        c1ayo.LJIILLIIL = "视频红包";
        c1ayo.LJIIIIZZ = this.h;
        String str3 = this.videoItemParams.getAweme().favourRpNo;
        if (str3 == null) {
            str3 = "";
        }
        c1ayo.LJJI = str3;
        Aweme aweme2 = this.videoItemParams.getAweme();
        if (aweme2 == null || (authorUid = aweme2.getAuthorUid()) == null) {
            authorUid = "";
        }
        c1ayo.LJJIFFI = authorUid;
        Aweme aweme3 = this.videoItemParams.getAweme();
        if (aweme3 == null || (aid = aweme3.getAid()) == null) {
            aid = "";
        }
        c1ayo.LJJII = aid;
        String eventType = this.videoItemParams.LJJ().getEventType();
        if (eventType != null) {
            str2 = eventType;
        }
        c1ayo.LJJIII = str2;
        return c1ayo;
    }

    public final void W(boolean z) {
        if (z) {
            DuxImageView duxImageView = this.b;
            if (duxImageView != null) {
                duxImageView.setVisibility(8);
            }
            DuxTextView duxTextView = this.c;
            if (duxTextView != null) {
                duxTextView.setVisibility(8);
            }
            ProgressBar progressBar = this.d;
            if (progressBar != null) {
                progressBar.setVisibility(0);
            }
            View view = this.a;
            if (view != null) {
                view.setClickable(false);
                return;
            }
            return;
        }
        DuxImageView duxImageView2 = this.b;
        if (duxImageView2 != null) {
            duxImageView2.setVisibility(0);
        }
        DuxTextView duxTextView2 = this.c;
        if (duxTextView2 != null) {
            duxTextView2.setVisibility(0);
        }
        ProgressBar progressBar2 = this.d;
        if (progressBar2 != null) {
            progressBar2.setVisibility(8);
        }
        View view2 = this.a;
        if (view2 == null) {
            return;
        }
        view2.setClickable(true);
    }

    public final void c0(boolean z) {
        Aweme aweme;
        String str;
        VideoItemParams videoItemParams = this.videoItemParams;
        Intrinsics.checkNotNullExpressionValue(videoItemParams, "videoItemParams");
        tryShowModule(videoItemParams);
        if (z && !this.k && (aweme = this.videoItemParams.getAweme()) != null && (str = aweme.favourRpNo) != null && StringExtKt.isNotNullOrEmpty(str)) {
            X("video_redpacket_button_show");
            this.k = true;
        }
    }

    @Override // X.C818150VwQ
    public final void observeVM(Fragment fragment) {
        QLiveData<Boolean> qLiveData;
        if (fragment == null) {
            return;
        }
        super.observeVM(fragment);
        FeedItemFragmentVM feedItemFragmentVM = (FeedItemFragmentVM) getQContext().vmOfFragment(FeedItemFragmentVM.class, fragment);
        if (feedItemFragmentVM != null && (qLiveData = feedItemFragmentVM.b) != null) {
            qLiveData.observe(fragment, new AObserverS273S0100000_46(this, 22));
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onRedPacketReceiveEvent(C2185401AYd event) {
        String aid;
        Aweme aweme;
        Intrinsics.checkNotNullParameter(event, "event");
        VideoItemParams videoItemParams = this.videoItemParams;
        if (videoItemParams != null && videoItemParams.getAweme() != null) {
            String str = event.LIZ;
            VideoItemParams videoItemParams2 = this.videoItemParams;
            if (videoItemParams2 != null && (aweme = videoItemParams2.getAweme()) != null) {
                aid = aweme.getAid();
            } else {
                aid = null;
            }
            if (TextUtils.equals(str, aid)) {
                VideoRedPacketStatus videoRedPacketStatus = event.LIZIZ;
                this.g = videoRedPacketStatus;
                d0(videoRedPacketStatus, 0L, "");
            }
        }
    }

    public static boolean V(FeedParam feedParam) {
        if (feedParam != null) {
            if (Intrinsics.areEqual(feedParam.getEventType(), "scan") || Intrinsics.areEqual(feedParam.getEventType(), "token_link") || Intrinsics.areEqual(feedParam.getRpEnterFrom(), "im") || Intrinsics.areEqual(feedParam.getRpReflowFrom(), "scan") || Intrinsics.areEqual(feedParam.getRpReflowFrom(), "token_link") || feedParam.getIsFromOuterPush()) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void X(String str) {
        View viewRootView;
        String str2;
        CharSequence text;
        QUIManager uiManager = getUiManager();
        if (uiManager != null && (viewRootView = uiManager.rootView()) != null && viewRootView.getVisibility() == 0) {
            C1AYO c1ayoT = T();
            Pair[] pairArr = new Pair[3];
            pairArr[0] = TuplesKt.to("status", String.valueOf(this.g.getValue()));
            if (C10W6.LJIIL(this.videoItemParams.getAweme())) {
                str2 = "true";
            } else {
                str2 = "false";
            }
            pairArr[1] = TuplesKt.to("is_fans", str2);
            DuxTextView duxTextView = this.c;
            if (duxTextView != null) {
                text = duxTextView.getText();
            } else {
                text = null;
            }
            pairArr[2] = TuplesKt.to("button_name", String.valueOf(text));
            C1AYN.LJIJI(str, c1ayoT, MapsKt__MapsKt.mapOf(pairArr));
        }
    }

    public final void Y(RedPacketInfoResponse redPacketInfoResponse) {
        String aid;
        String rpMsgUUid;
        Aweme aweme;
        String str;
        Aweme aweme2 = this.videoItemParams.getAweme();
        String str2 = "";
        if (aweme2 == null || (aid = aweme2.getAid()) == null) {
            aid = "";
        }
        VideoItemParams videoItemParams = this.videoItemParams;
        if (videoItemParams != null && (aweme = videoItemParams.getAweme()) != null && (str = aweme.favourRpNo) != null) {
            str2 = str;
        }
        C2185421AYf c2185421AYf = new C2185421AYf(aid, str2);
        c2185421AYf.LIZJ = redPacketInfoResponse;
        FeedParam feedParamLJJ = this.videoItemParams.LJJ();
        if (feedParamLJJ != null && (rpMsgUUid = feedParamLJJ.getRpMsgUUid()) != null) {
            c2185421AYf.LIZLLL = C1745320vPT.LIZ().LJI(rpMsgUUid);
        }
        c2185421AYf.LJIIIIZZ = this.videoItemParams;
        Context context = getQContext().context();
        Intrinsics.checkNotNullParameter(context, "context");
        Intent intent = new Intent(context, (Class<?>) VideoRedPacketReceiveActivity.class);
        RedPacketReceiveActivity.n = c2185421AYf;
        C0MRZ.LIZJ("VideoRedPacketReceiveActivity", c2185421AYf.LIZIZ);
        GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, intent);
        W(false);
    }

    public final void f0(RedPacketInfo redPacketInfo) {
        VideoRedPacketStatus videoRedPacketStatus;
        RedPacketInfo redPacketInfoLJJLIIIJLLLLLLLZ;
        RedPacketReceiveConditionCheckInfo conditionCheckInfo;
        if (redPacketInfo != null) {
            this.h = redPacketInfo.getRecvCondition();
            if (redPacketInfo.getCurUserReceivedAmount() > 0) {
                videoRedPacketStatus = VideoRedPacketStatus.HAS_RECEIVED;
            } else if (redPacketInfo.isAllReceived()) {
                videoRedPacketStatus = VideoRedPacketStatus.OVER;
            } else if (redPacketInfo.isOverDue()) {
                videoRedPacketStatus = VideoRedPacketStatus.DUE;
            } else if (C1748690vUu.LIZ(redPacketInfo.getLimitText())) {
                videoRedPacketStatus = VideoRedPacketStatus.RECEIVE_LIMIT;
            } else {
                RedPacketInfoResponse redPacketInfoResponse = this.f;
                if (redPacketInfoResponse != null && (redPacketInfoLJJLIIIJLLLLLLLZ = redPacketInfoResponse.LJJLIIIJLLLLLLLZ()) != null && (conditionCheckInfo = redPacketInfoLJJLIIIJLLLLLLLZ.getConditionCheckInfo()) != null && Intrinsics.areEqual(conditionCheckInfo.getCanReceive(), Boolean.FALSE)) {
                    videoRedPacketStatus = VideoRedPacketStatus.CANT_OPEN;
                } else {
                    videoRedPacketStatus = VideoRedPacketStatus.UN_OPEN;
                }
            }
            this.g = videoRedPacketStatus;
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onRedPacketSendEvent(C2185411AYe event) {
        String aid;
        Aweme aweme;
        Intrinsics.checkNotNullParameter(event, "event");
        VideoItemParams videoItemParams = this.videoItemParams;
        if (videoItemParams != null && videoItemParams.getAweme() != null) {
            String str = event.LIZ;
            VideoItemParams videoItemParams2 = this.videoItemParams;
            if (videoItemParams2 != null && (aweme = videoItemParams2.getAweme()) != null) {
                aid = aweme.getAid();
            } else {
                aid = null;
            }
            if (TextUtils.equals(str, aid)) {
                this.videoItemParams.getAweme().favourRpNo = event.LIZIZ;
                VideoRedPacketStatus videoRedPacketStatus = VideoRedPacketStatus.UN_OPEN;
                this.g = videoRedPacketStatus;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onRedPacketSendEvent, order_no:");
                sb.append(event.LIZIZ);
                sb.append(", status: ");
                sb.append(this.g);
                C0MRZ.LIZ("FeedVideoRedPacketPresenter", StringBuilderCache.release(sb));
                if (this.a != null) {
                    this.h = event.LIZJ.getValue();
                    d0(videoRedPacketStatus, 0L, "");
                } else {
                    c0(true);
                }
            }
        }
    }

    public final boolean b0(RedPacketInfoResponse redPacketInfoResponse) {
        Integer numValueOf;
        RedPacketInfo redPacketInfoLJJLIIIJLLLLLLLZ;
        RedPacketInfo redPacketInfoLJJLIIIJLLLLLLLZ2;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("recvCondition=");
        Integer numValueOf2 = null;
        if (redPacketInfoResponse != null && (redPacketInfoLJJLIIIJLLLLLLLZ2 = redPacketInfoResponse.LJJLIIIJLLLLLLLZ()) != null) {
            numValueOf = Integer.valueOf(redPacketInfoLJJLIIIJLLLLLLLZ2.getRecvCondition());
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        sb.append(" favourRpNo=");
        sb.append(this.videoItemParams.getAweme().favourRpNo);
        sb.append(" isSelf=");
        sb.append(C21629519e6.LJJJJLL(this.videoItemParams.getAweme()));
        sb.append(" isFollowed=");
        sb.append(C10W6.LJIIL(this.videoItemParams.getAweme()));
        sb.append(" isFromImOrReflow=");
        sb.append(V(this.videoItemParams.LJJ()));
        sb.append(' ');
        C0MRZ.LIZIZ("FeedVideoRedPacketPresenter", StringBuilderCache.release(sb));
        if (redPacketInfoResponse != null && (redPacketInfoLJJLIIIJLLLLLLLZ = redPacketInfoResponse.LJJLIIIJLLLLLLLZ()) != null) {
            numValueOf2 = Integer.valueOf(redPacketInfoLJJLIIIJLLLLLLLZ.getRecvCondition());
        }
        int value = RedPacketRecvCondition.ALL.getValue();
        if (numValueOf2 != null && numValueOf2.intValue() == value) {
            return C1748690vUu.LIZ(this.videoItemParams.getAweme().favourRpNo);
        }
        if (C21629519e6.LJJJJLL(this.videoItemParams.getAweme())) {
            return C1748690vUu.LIZ(this.videoItemParams.getAweme().favourRpNo);
        }
        if ((C10W6.LJIIL(this.videoItemParams.getAweme()) || V(this.videoItemParams.LJJ())) && C1748690vUu.LIZ(this.videoItemParams.getAweme().favourRpNo)) {
            return true;
        }
        return false;
    }

    @Override // X.AbstractC1079860e69, X.C818150VwQ
    public final void onBindSafe(QModel qModel) {
        IAccountUserService iAccountUserServiceUserService;
        String str;
        super.onBindSafe(qModel);
        if (qModel instanceof VideoItemParams) {
            VideoItemParams videoItemParams = (VideoItemParams) qModel;
            if (videoItemParams.getAweme() != null) {
                IAccountService iAccountService = AccountProxyService.get();
                if (iAccountService != null && (iAccountUserServiceUserService = iAccountService.userService()) != null && iAccountUserServiceUserService.isLogin()) {
                    Aweme aweme = videoItemParams.getAweme();
                    if (aweme == null || (str = aweme.favourRpNo) == null) {
                        str = "";
                    }
                    if (this.a == null) {
                        this.a = getQuery().find(R.id.le4).viewNullable();
                        this.b = (DuxImageView) getQuery().find(R.id.nts).viewNullable();
                        this.c = (DuxTextView) getQuery().find(R.id._3j0_res_0x7f0abfee).viewNullable();
                        this.d = (ProgressBar) getQuery().find(R.id.cka).viewNullable();
                        View view = this.a;
                        if (view != null) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS57S0200000_46(view, this, 10));
                        }
                    }
                    if (str.length() == 0) {
                        C0MRZ.LIZIZ("FeedVideoRedPacketPresenter", "orderNo is isEmpty");
                        Z();
                        return;
                    } else {
                        VideoRedPacketApi.Companion companion = VideoRedPacketApi.LIZ;
                        String eventType = this.videoItemParams.LJJ().getEventType();
                        Intrinsics.checkNotNullExpressionValue(eventType, "getEventType(...)");
                        VideoRedPacketApi.Companion.LIZLLL(companion, str, eventType, new ALambdaS170S1100000_46(this, str, 18), new ALambdaS930S0100000_46(this, 449));
                        return;
                    }
                }
                Z();
                C0MRZ.LIZJ("FeedVideoRedPacketPresenter", "未登录");
                return;
            }
        }
        C0MRZ.LIZIZ("FeedVideoRedPacketPresenter", "aweme is null");
        Z();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v50, types: [T, java.lang.Boolean] */
    @Override // X.InterfaceC816740Vu9
    public final boolean shouldShow(VideoItemParams videoItemParams) {
        String aid;
        Object obj;
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = Boolean.FALSE;
        }
        if (((Boolean) callScope.getCallResult().value).booleanValue()) {
            return false;
        }
        IMRedPacketCommonConfig.LIZ.getClass();
        if (!IMRedPacketCommonConfig.LIZ().getShowVideoRedPacket()) {
            return false;
        }
        if (!EventBusWrapper.isRegistered(this) && C21629519e6.LJJJJLL(videoItemParams.getAweme())) {
            EventBusWrapper.register(this);
        }
        String eventType = videoItemParams.getEventType();
        Aweme aweme = videoItemParams.getAweme();
        if (aweme == null) {
            return false;
        }
        String aid2 = null;
        if (BottomActionReverseConfig.LIZIZ(aweme, getDelegate().LIZ(videoItemParams), eventType, null)) {
            return false;
        }
        String str = aweme.favourRpNo;
        if (C1748690vUu.LIZ(str)) {
            IMKevaConfig.Companion.getClass();
            IMKevaConfig iMKevaConfigLIZ = C1750190vXK.LIZ();
            Intrinsics.checkNotNull(str);
            if (iMKevaConfigLIZ.getVideoRedPacketDue(str) && !V(videoItemParams.LJJ())) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("overDue, orderNo: ");
                sb.append(str);
                C0MRZ.LIZIZ("FeedVideoRedPacketPresenter", StringBuilderCache.release(sb));
                return false;
            }
        }
        if (C1748690vUu.LIZ(this.videoItemParams.getAweme().favourRpNo)) {
            String str2 = this.e;
            Aweme aweme2 = this.videoItemParams.getAweme();
            if (aweme2 != null) {
                aid = aweme2.getAid();
            } else {
                aid = null;
            }
            if (!Intrinsics.areEqual(str2, aid)) {
                Aweme aweme3 = this.videoItemParams.getAweme();
                if (aweme3 != null) {
                    aid2 = aweme3.getAid();
                }
                this.e = aid2;
                C1AYO c1ayoT = T();
                Pair[] pairArr = new Pair[3];
                pairArr[0] = TuplesKt.to("status", String.valueOf(this.g.getValue()));
                String str3 = "true";
                if (C10W6.LJIIL(this.videoItemParams.getAweme())) {
                    obj = "true";
                } else {
                    obj = "false";
                }
                pairArr[1] = TuplesKt.to("is_fans", obj);
                VideoItemParams videoItemParams2 = this.videoItemParams;
                Intrinsics.checkNotNullExpressionValue(videoItemParams2, "videoItemParams");
                if (!shouldShow(videoItemParams2)) {
                    str3 = "false";
                }
                pairArr[2] = TuplesKt.to("is_valid", str3);
                C1AYN.LJIJI("video_redpacket_show", c1ayoT, MapsKt__MapsKt.mapOf(pairArr));
            }
        }
        return C1748690vUu.LIZ(str);
    }

    public final void d0(VideoRedPacketStatus videoRedPacketStatus, long j, String str) {
        Aweme aweme;
        String str2;
        RedPacketInfo redPacketInfoLJJLIIIJLLLLLLLZ;
        RedPacketReceiveConditionCheckInfo conditionCheckInfo;
        View view;
        VideoRedPacketConfig videoRedPacketConfig;
        RedPacketInfo redPacketInfoLJJLIIIJLLLLLLLZ2;
        RedPacketReceiveConditionCheckInfo conditionCheckInfo2;
        DuxTextView duxTextView = this.c;
        if (duxTextView != null) {
            int i = C2185371AYa.LIZ[videoRedPacketStatus.ordinal()];
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i != 4) {
                            RedPacketInfoResponse redPacketInfoResponse = this.f;
                            if ((redPacketInfoResponse == null || (redPacketInfoLJJLIIIJLLLLLLLZ2 = redPacketInfoResponse.LJJLIIIJLLLLLLLZ()) == null || (conditionCheckInfo2 = redPacketInfoLJJLIIIJLLLLLLLZ2.getConditionCheckInfo()) == null || (str = conditionCheckInfo2.getBtnText()) == null) && ((videoRedPacketConfig = IMRedPacketCoverConfig.LIZ().getVideoRedPacketConfig()) == null || (str = videoRedPacketConfig.getBtnText()) == null)) {
                                str = C23435090c.LIZ(R.string.__res_0x7f114cc2);
                            }
                        } else if (str.length() == 0) {
                            str = C23435090c.LIZ(R.string.__res_0x7f114cc3);
                        }
                    } else {
                        str = C23435090c.LIZ(R.string.__res_0x7f114cbe);
                    }
                } else {
                    str = C23435090c.LIZ(R.string.__res_0x7f114cb8);
                }
            } else {
                str = C23435090c.LIZ(R.string.__res_0x7f114cbd);
            }
            duxTextView.setText(str);
        }
        if (C2185371AYa.LIZ[videoRedPacketStatus.ordinal()] == 5) {
            DuxImageView duxImageView = this.b;
            if (duxImageView != null) {
                duxImageView.setBackgroundResource(R.drawable.__res_0x7f0831f8);
            }
            View view2 = this.a;
            if (view2 != null) {
                view2.setBackgroundResource(R.drawable.im_feed_red_packet_bg);
            }
        } else {
            DuxImageView duxImageView2 = this.b;
            if (duxImageView2 != null) {
                duxImageView2.setBackgroundResource(R.drawable.__res_0x7f0831f9);
            }
            View view3 = this.a;
            if (view3 != null) {
                view3.setBackgroundResource(R.drawable.im_feed_red_packet_over_bg);
            }
        }
        if (videoRedPacketStatus != VideoRedPacketStatus.OVER && videoRedPacketStatus != VideoRedPacketStatus.DUE) {
            this.j = true;
            c0(U());
        } else {
            long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
            long j2 = j + 86400;
            if (jCurrentTimeMillis < j2) {
                if (V(this.videoItemParams.LJJ())) {
                    this.j = true;
                    c0(U());
                }
            } else if (jCurrentTimeMillis > j2) {
                VideoItemParams videoItemParams = this.videoItemParams;
                if (videoItemParams != null && (aweme = videoItemParams.getAweme()) != null && (str2 = aweme.favourRpNo) != null && str2.length() != 0) {
                    IMKevaConfig.Companion.getClass();
                    C1750190vXK.LIZ().setVideoRedPacketDue(str2, true);
                }
                C0MRZ.LIZJ("FeedVideoRedPacketPresenter", "overDue");
            }
            Z();
        }
        RedPacketInfoResponse redPacketInfoResponse2 = this.f;
        if (redPacketInfoResponse2 != null && (redPacketInfoLJJLIIIJLLLLLLLZ = redPacketInfoResponse2.LJJLIIIJLLLLLLLZ()) != null && (conditionCheckInfo = redPacketInfoLJJLIIIJLLLLLLLZ.getConditionCheckInfo()) != null && Intrinsics.areEqual(conditionCheckInfo.getCanReceive(), Boolean.FALSE) && (view = this.a) != null) {
            view.setBackgroundResource(R.drawable.im_feed_red_packet_over_bg);
        }
    }
}
