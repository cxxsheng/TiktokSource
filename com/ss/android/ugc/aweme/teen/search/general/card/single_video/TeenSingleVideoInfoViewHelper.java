package com.ss.android.ugc.aweme.teen.search.general.card.single_video;

import X.AbstractC1309890k5A;
import X.C0XNL;
import X.C1310450k64;
import X.C2203208dP;
import X.C454410Hl6;
import Y.AObjectS165S0100000_28;
import android.content.Context;
import android.view.View;
import android.widget.TextView;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.teen.base.ui.TeenAvatarImageWithVerify;
import com.ss.android.ugc.aweme.teen.base.utils.ModelExtKt;
import com.ss.android.ugc.aweme.teen.base.utils.UiExtKt;
import com.ss.android.ugc.aweme.teen.base.utils.track.TeenTrackMobHelper;
import com.ss.android.ugc.aweme.teen.common.base.TeenAmeBaseFragment;
import com.ss.android.ugc.aweme.teen.search.general.SearchGeneralUtils;
import com.ss.android.ugc.aweme.teen.search.general.TeenSearchGeneralViewModel;
import com.ss.android.ugc.aweme.teen.search.general.card.single_video.TeenSingleVideoInfoViewHelper;
import com.ss.android.ugc.aweme.utils.UserVerify;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.io.Serializable;
import java.util.HashMap;
import kotlin.Lazy;
import kotlin.jvm.internal.AFLambdaS356S0000000_4;
import kotlin.jvm.internal.ALambdaS859S0100000_28;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes22.dex */
public final class TeenSingleVideoInfoViewHelper extends AbstractC1309890k5A<Aweme> {
    public User d;
    public final Lazy e;
    public final AObjectS165S0100000_28 f;

    @Override // X.AbstractC1309890k5A, X.AbstractC1309930k5E
    public final void LIZ() {
        MutableLiveData mutableLiveData;
        super.LIZ();
        TeenSearchGeneralViewModel teenSearchGeneralViewModel = (TeenSearchGeneralViewModel) this.e.getValue();
        if (teenSearchGeneralViewModel != null && (mutableLiveData = teenSearchGeneralViewModel.p) != null) {
            mutableLiveData.observeForever(this.f);
        }
    }

    @Override // X.AbstractC1309890k5A, X.AbstractC1309930k5E
    public final void LIZJ() {
        MutableLiveData mutableLiveData;
        super.LIZJ();
        TeenSearchGeneralViewModel teenSearchGeneralViewModel = (TeenSearchGeneralViewModel) this.e.getValue();
        if (teenSearchGeneralViewModel != null && (mutableLiveData = teenSearchGeneralViewModel.p) != null) {
            mutableLiveData.removeObserver(this.f);
        }
    }

    @Override // X.AbstractC1309890k5A
    public final Aweme LJII(Object parentInput) {
        Intrinsics.checkNotNullParameter(parentInput, "parentInput");
        return SearchGeneralUtils.LIZ(parentInput);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TeenSingleVideoInfoViewHelper(View itemView) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.e = UiExtKt.LJJI(new ALambdaS859S0100000_28(this, 935));
        this.f = new AObjectS165S0100000_28(this, 233);
    }

    @Override // X.AbstractC1309890k5A, X.AbstractC1309930k5E
    public final void LIZIZ(int i, Object obj) {
        TeenAmeBaseFragment teenAmeBaseFragment;
        final Context context;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        TeenAmeBaseFragment teenAmeBaseFragment2;
        Context context2;
        int i2;
        String nickname;
        final Aweme aweme = (Aweme) obj;
        if (aweme != null) {
            C1310450k64 c1310450k64 = this.b;
            boolean z = false;
            if (c1310450k64 != null && (teenAmeBaseFragment2 = c1310450k64.LIZ) != null && (context2 = teenAmeBaseFragment2.getContext()) != null) {
                TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a, R.id.yfw);
                if (textView != null) {
                    User author = aweme.getAuthor();
                    if (author != null) {
                        nickname = author.getNickname();
                    } else {
                        nickname = null;
                    }
                    textView.setText(nickname);
                }
                TextView textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a, R.id.yfz);
                if (textView2 != null) {
                    if (aweme.getCreateTime() == 0) {
                        i2 = 8;
                    } else {
                        i2 = 0;
                    }
                    textView2.setVisibility(i2);
                    textView2.setText(UiExtKt.LJI().getString(R.string.__res_0x7f118a12, C454410Hl6.LIZ(aweme.getCreateTime() * 1000, context2)));
                    TimonTransmit.android_view_View_post(textView2, new Runnable() { // from class: X.0k55
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            int width;
                            TeenSingleVideoInfoViewHelper teenSingleVideoInfoViewHelper = this.a;
                            View view = teenSingleVideoInfoViewHelper.a;
                            teenSingleVideoInfoViewHelper.getClass();
                            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.yfz);
                            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
                                width = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.getWidth();
                            } else {
                                width = 0;
                            }
                            int iDp2px = UnitUtils.dp2px(56) + UnitUtils.dp2px(27) + width;
                            TextView textView3 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.yfw);
                            if (textView3 != null) {
                                textView3.setMaxWidth(UiExtKt.LJIILIIL() - iDp2px);
                            }
                        }
                    });
                }
            }
            User author2 = aweme.getAuthor();
            this.d = author2;
            UserVerify userVerifyLJFF = ModelExtKt.LJFF(1, author2);
            TeenAvatarImageWithVerify teenAvatarImageWithVerify = (TeenAvatarImageWithVerify) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a, R.id.yfv);
            if (teenAvatarImageWithVerify != null) {
                teenAvatarImageWithVerify.setVerifyIconSize(UnitUtils.dp2px(12));
                teenAvatarImageWithVerify.setTeenOverstepSize(0);
                teenAvatarImageWithVerify.setUserData(userVerifyLJFF);
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a, R.id.yfx);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
                if (author2 != null && ModelExtKt.LJIIIZ(author2)) {
                    z = true;
                }
                UiExtKt.LJJIFFI(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, z);
            }
            C1310450k64 c1310450k642 = this.b;
            if (c1310450k642 != null && (teenAmeBaseFragment = c1310450k642.LIZ) != null && (context = teenAmeBaseFragment.getContext()) != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a, R.id.yfy)) != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new View.OnClickListener() { // from class: com.ss.android.ugc.aweme.teen.search.general.card.single_video.TeenSingleVideoInfoViewHelper$bindClick$1
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        ViewEventTracker.onViewClick(view);
                        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                            LIZ(this, view);
                        } else {
                            OperateMonitor.onClick(view, TeenSingleVideoInfoViewHelper$bindClick$1.class.getName());
                            LIZ(this, view);
                        }
                    }

                    public static void LIZ(TeenSingleVideoInfoViewHelper$bindClick$1 teenSingleVideoInfoViewHelper$bindClick$1, View view) {
                        Boolean boolLIZIZ;
                        String secUid;
                        teenSingleVideoInfoViewHelper$bindClick$1.getClass();
                        String simpleName = null;
                        if (view != null && (boolLIZIZ = UiExtKt.LIZIZ(view)) != null) {
                            boolLIZIZ.booleanValue();
                            C2203208dP.LIZ(view, C2203208dP.LIZJ(AFLambdaS356S0000000_4.get$arr$(605)));
                            SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(context, "//teen_mode_only/author_profile");
                            smartRouteBuildRoute.withParam("enter_from", "general_search");
                            User author3 = aweme.getAuthor();
                            if (author3 != null) {
                                secUid = author3.getSecUid();
                            } else {
                                secUid = null;
                            }
                            smartRouteBuildRoute.withParam("sec_user_id", secUid);
                            smartRouteBuildRoute.withParam("user", (Serializable) aweme.getAuthor());
                            smartRouteBuildRoute.withParam("aid", aweme.getAid());
                            smartRouteBuildRoute.withParam("mob_map", new HashMap(TeenTrackMobHelper.LIZ.read(view, null)));
                            smartRouteBuildRoute.open();
                        }
                        try {
                            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                String strLIZ = v2.LIZ();
                                StringBuilder sb = new StringBuilder();
                                sb.append(System.currentTimeMillis());
                                sb.append(",2,");
                                sb.append(teenSingleVideoInfoViewHelper$bindClick$1.toString());
                                sb.append(',');
                                if (view != null) {
                                    simpleName = view.getClass().getSimpleName();
                                }
                                sb.append(simpleName);
                                sb.append(',');
                                sb.append(strLIZ);
                                C0XNL.LIZJ.LIZ(sb.toString());
                            }
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.te.sea.gen.car.sin7.TeenSingleVideoInfoViewHelper$bindClick$1", "com_ss_android_ugc_aweme_teen_search_general_card_single_video_TeenSingleVideoInfoViewHelper$bindClick$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                        }
                    }
                });
            }
        }
    }
}
