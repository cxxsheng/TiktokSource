package com.ss.android.ugc.aweme.commerce.sdk.playback.widget;

import X.C047S;
import X.C04DP;
import X.C0BEF;
import X.C0XNL;
import X.C1075840dzf;
import X.C19321610bj;
import X.C19442610vF;
import X.InterfaceC1382030lxW;
import X.InterfaceC19442910vI;
import X.InterfaceC19443510vO;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.model.playback.AuthorInfo;
import com.bytedance.android.ec.sdk.helper.ECRouterService;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.shopping.api.playback.IAuthorInfoView;
import com.bytedance.android.shopping.api.playback.IExplainPlaybackLogger;
import com.bytedance.android.ui.ec.widget.button.ECButton;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.FrescoHelper;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.commerce.sdk.playback.widget.PlaybackAuthorInfoLayout;
import com.ss.android.ugc.aweme.metrics.FollowUserEvent;
import com.ss.android.ugc.aweme.profile.model.FollowStatus;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.ALambdaS855S0100000_24;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes18.dex */
public final class PlaybackAuthorInfoLayout extends FrameLayout implements IAuthorInfoView {
    public final ConstraintLayout a;
    public final RemoteImageView b;
    public final TextView c;
    public final PlaybackFollowUserBtn d;
    public final ECButton e;
    public C19442610vF f;
    public boolean g;
    public final C1075840dzf h;

    @Override // com.bytedance.android.shopping.api.playback.IAuthorInfoView
    public final void unBindView() {
        C19442610vF c19442610vF = this.f;
        if (c19442610vF != null) {
            c19442610vF.e = null;
        }
    }

    @Override // com.bytedance.android.shopping.api.playback.IAuthorInfoView
    public final void setFollowCallback() {
        C19442610vF c19442610vF = this.f;
        if (c19442610vF != null) {
            c19442610vF.e = this.h;
        }
    }

    public final void LIZ() {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        ViewGroup.LayoutParams layoutParams = this.c.getLayoutParams();
        if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
            marginLayoutParams.rightMargin = C047S.LIZ(4);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.c, marginLayoutParams);
        }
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.pla14.w.PlaybackAuthorInfoLayout", "com_ss_android_ugc_aweme_commerce_sdk_playback_widget_PlaybackAuthorInfoLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v18, types: [X.0dzf] */
    public PlaybackAuthorInfoLayout(Context context) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d07b3, this);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.egu);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.b = (RemoteImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.egw);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.c = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.ego);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.d = (PlaybackFollowUserBtn) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.egj);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        this.a = (ConstraintLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.egp);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
        this.e = (ECButton) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
        this.h = new InterfaceC19443510vO() { // from class: X.0dzf
            @Override // X.InterfaceC19443510vO
            public final void LIZ(final FollowStatus followStatus) {
                TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                QmiHandler.setName2(transmitHandler, "PlaybackAuthorInfoLayout$followCallback$1_onUpdateFollowStatus");
                final PlaybackAuthorInfoLayout playbackAuthorInfoLayout = this.LIZ;
                transmitHandler.post(new Runnable() { // from class: X.0dzg
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        Integer numValueOf;
                        FollowStatus followStatus2 = followStatus;
                        if (followStatus2 != null && (numValueOf = Integer.valueOf(followStatus2.getFollowStatus())) != null) {
                            if (numValueOf.intValue() == 4) {
                                playbackAuthorInfoLayout.d.LIZIZ();
                                return;
                            }
                            if (numValueOf.intValue() != 1) {
                                return;
                            }
                            playbackAuthorInfoLayout.d.LIZJ();
                            playbackAuthorInfoLayout.LIZ();
                            final PlaybackAuthorInfoLayout playbackAuthorInfoLayout2 = playbackAuthorInfoLayout;
                            if (!playbackAuthorInfoLayout2.g) {
                                return;
                            }
                            TimonTransmit.android_view_View_postDelayed(playbackAuthorInfoLayout2, new Runnable() { // from class: X.0dzh
                                public CallbackRunnable _d_p;

                                @Override // java.lang.Runnable
                                public final void run() {
                                    playbackAuthorInfoLayout2.e.setVisibility(0);
                                }
                            }, 1000L);
                        }
                    }
                });
            }
        };
    }

    private final void setLittlePlaybackAuthorInfoLayoutParams(boolean z) {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        ViewGroup.MarginLayoutParams marginLayoutParams2;
        if (!z) {
            return;
        }
        this.a.setPadding(C047S.LIZ(2), C047S.LIZ(0), C047S.LIZ(2), C047S.LIZ(0));
        ViewGroup.LayoutParams layoutParams = this.a.getLayoutParams();
        if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
            marginLayoutParams2.height = C047S.LIZ(24);
            marginLayoutParams2.topMargin = C047S.LIZ(6);
            marginLayoutParams2.bottomMargin = C047S.LIZ(6);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.a, marginLayoutParams2);
        }
        ViewGroup.LayoutParams layoutParams2 = this.b.getLayoutParams();
        layoutParams2.height = C047S.LIZ(18);
        layoutParams2.width = C047S.LIZ(18);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.b, layoutParams2);
        ViewGroup.LayoutParams layoutParams3 = this.d.getLayoutParams();
        if ((layoutParams3 instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams3) != null) {
            marginLayoutParams.height = C047S.LIZ(18);
            marginLayoutParams.topMargin = C047S.LIZ(3);
            marginLayoutParams.bottomMargin = C047S.LIZ(3);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.d, marginLayoutParams);
        }
        this.d.setLittleFollowUserBtn(true);
    }

    @Override // com.bytedance.android.shopping.api.playback.IAuthorInfoView
    public final void bind(Serializable userInfo, IExplainPlaybackLogger explainPlaybackLogger) {
        List<String> urlList;
        Intrinsics.checkNotNullParameter(userInfo, "userInfo");
        Intrinsics.checkNotNullParameter(explainPlaybackLogger, "explainPlaybackLogger");
        if (userInfo instanceof User) {
            LIZIZ((User) userInfo, explainPlaybackLogger, false);
            return;
        }
        if (!(userInfo instanceof AuthorInfo)) {
            return;
        }
        AuthorInfo authorInfo = (AuthorInfo) userInfo;
        User user = new User();
        user.setUid(authorInfo.getAuthorId());
        user.setFollowerStatus(authorInfo.getFollowStatus());
        user.setNickname(authorInfo.getNickname());
        UrlModel urlModel = new UrlModel();
        com.bytedance.android.ec.model.video.UrlModel authorAvatar = authorInfo.getAuthorAvatar();
        String uri = null;
        if (authorAvatar != null) {
            urlList = authorAvatar.getUrlList();
        } else {
            urlList = null;
        }
        urlModel.setUrlList(urlList);
        com.bytedance.android.ec.model.video.UrlModel authorAvatar2 = authorInfo.getAuthorAvatar();
        if (authorAvatar2 != null) {
            uri = authorAvatar2.getUri();
        }
        urlModel.setUri(uri);
        user.setAvatarMedium(urlModel);
        user.setSecUid(authorInfo.getSecUid());
        LIZIZ(user, explainPlaybackLogger, true);
    }

    public final void LIZIZ(final User user, final IExplainPlaybackLogger iExplainPlaybackLogger, final boolean z) {
        if (user != null) {
            setLittlePlaybackAuthorInfoLayoutParams(z);
            this.d.setExplainPlaybackLogger(iExplainPlaybackLogger);
            setVisibility(0);
            this.g = z;
            FrescoHelper.LJIIJJI(user.getAvatarMedium(), this.b);
            this.c.setText(user.getNickname());
            this.d.setHideFollowBtnCallback(new ALambdaS855S0100000_24(this, 437));
            if (user.getFollowerStatus() == 1) {
                this.d.setVisibility(8);
                if (z) {
                    this.e.setVisibility(0);
                }
                LIZ();
            } else {
                this.d.setVisibility(0);
                if (z) {
                    this.e.setVisibility(8);
                }
                PlaybackFollowUserBtn playbackFollowUserBtn = this.d;
                Intrinsics.checkNotNull(playbackFollowUserBtn, "null cannot be cast to non-null type com.ss.android.ugc.aweme.following.ui.view.IFollowStatusView");
                C19442610vF c19442610vF = new C19442610vF((InterfaceC1382030lxW) playbackFollowUserBtn, (InterfaceC19442910vI) new C19321610bj() { // from class: X.0dxO
                    @Override // X.C19321610bj, X.InterfaceC19442910vI
                    public final String getEnterFrom() {
                        return "explain_replay";
                    }

                    @Override // X.C19321610bj, X.InterfaceC19442910vI
                    public final int LIZ() {
                        if (z) {
                            return 123;
                        }
                        return 0;
                    }

                    @Override // X.C19321610bj, X.InterfaceC19442910vI
                    public final int getChannelId() {
                        if (z) {
                            return 300189;
                        }
                        return -1;
                    }

                    @Override // X.C19321610bj, X.InterfaceC19442910vI
                    public final void LJ(int i, User user2) {
                        String str;
                        if (i == 0) {
                            str = "follow_cancel";
                        } else {
                            str = "follow";
                        }
                        FollowUserEvent followUserEvent = new FollowUserEvent(str);
                        followUserEvent.LIZJ = "explain_replay";
                        followUserEvent.LJJLI = "follow_button";
                        String uid = user2.getUid();
                        followUserEvent.LJJJLL = uid;
                        followUserEvent.LLFII = uid;
                        followUserEvent.post();
                        iExplainPlaybackLogger.postReplayFollowEventClick();
                    }
                }, false);
                c19442610vF.h = new C0BEF() { // from class: X.0dzi
                    @Override // X.C0BEF
                    public final void onClick(View view) {
                        this.LIZ.d.LIZIZ();
                    }
                };
                this.f = c19442610vF;
                c19442610vF.LJ(user);
                C19442610vF c19442610vF2 = this.f;
                if (c19442610vF2 != null) {
                    c19442610vF2.e = this.h;
                }
            }
            if (z) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this, new C04DP() { // from class: X.0dzj
                    @Override // X.C04DP
                    public final void LIZ(View v) {
                        Intrinsics.checkNotNullParameter(v, "v");
                    }
                });
            } else {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this, new C04DP() { // from class: X.0dma
                    @Override // X.C04DP
                    public final void LIZ(View v) {
                        Intrinsics.checkNotNullParameter(v, "v");
                        ECRouterService eCRouterService = ECRouterService.INSTANCE;
                        Context context = this.c.getContext();
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("aweme://user/profile/");
                        sb.append(user.getUid());
                        C604702Hi c604702Hi = new C604702Hi(StringBuilderCache.release(sb));
                        c604702Hi.LIZ("sec_user_id", user.getSecUid());
                        eCRouterService.openSchema(context, c604702Hi.LIZIZ());
                        iExplainPlaybackLogger.postReplayProfileEventClick();
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }
                });
            }
            iExplainPlaybackLogger.postReplayProfileEventShow();
            return;
        }
        setVisibility(8);
    }
}
