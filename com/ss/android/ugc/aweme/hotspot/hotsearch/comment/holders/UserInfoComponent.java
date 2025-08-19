package com.ss.android.ugc.aweme.hotspot.hotsearch.comment.holders;

import X.C10W6;
import X.C2227308hI;
import Y.ACListenerS16S0200000_2;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.ui.SmartAvatarImageView;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.ss.ugc.aweme.large_font_mode_impl.service.LargeFontModeService;
import defpackage.v2;
import java.util.HashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS475S0200000_2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes23.dex */
public final class UserInfoComponent {
    public final View LIZ;
    public final Function2<String, HashMap<String, String>, Unit> LIZIZ;
    public final SmartAvatarImageView LIZJ;
    public final DuxTextView LIZLLL;
    public final View LJ;
    public final DuxTextView LJFF;
    public final DuxTextView LJI;
    public final int LJII;

    /* JADX WARN: Multi-variable type inference failed */
    public UserInfoComponent(View view, Function2<? super String, ? super HashMap<String, String>, Unit> function2) {
        int i;
        Intrinsics.checkNotNullParameter(view, "view");
        this.LIZ = view;
        this.LIZIZ = function2;
        if (!LargeFontModeService.LIZ().isElderModeEnable() && !LargeFontModeService.LIZ().isLargeFontMode()) {
            i = 12;
        } else {
            i = 8;
        }
        this.LJII = i;
        this.LIZJ = (SmartAvatarImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.kt5);
        this.LIZLLL = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.kuc);
        this.LJ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.kuj);
        this.LJFF = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.kt__res_0x7f0a499b);
        this.LJI = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.kuk);
    }

    public final void LIZ(User user, String str) {
        int length;
        Intrinsics.checkNotNullParameter(user, "user");
        SmartAvatarImageView smartAvatarImageView = this.LIZJ;
        if (smartAvatarImageView == null) {
            return;
        }
        LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(C2227308hI.LIZ(user.getAvatarThumb()));
        lightenImageRequestBuilderLoad.callerId("hotspot_discussion");
        lightenImageRequestBuilderLoad.resize(smartAvatarImageView.getWidth(), smartAvatarImageView.getHeight());
        lightenImageRequestBuilderLoad.into(smartAvatarImageView);
        lightenImageRequestBuilderLoad.display();
        DuxTextView duxTextView = this.LIZLLL;
        if (duxTextView != null) {
            duxTextView.setText(user.getNickname());
        }
        ALambdaS475S0200000_2 aLambdaS475S0200000_2 = new ALambdaS475S0200000_2(this, user, 29);
        DuxTextView duxTextView2 = this.LIZLLL;
        if (duxTextView2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxTextView2, new ACListenerS16S0200000_2(duxTextView2, aLambdaS475S0200000_2, 604));
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(smartAvatarImageView, new ACListenerS16S0200000_2(smartAvatarImageView, aLambdaS475S0200000_2, 605));
        View view = this.LJ;
        if (view != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new View.OnClickListener() { // from class: X.04gq
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    ViewEventTracker.onViewClick(view2);
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        LIZ(this, view2);
                    } else {
                        OperateMonitor.onClick(view2, ViewOnClickListenerC1205304gq.class.getName());
                        LIZ(this, view2);
                    }
                }

                public static void LIZ(ViewOnClickListenerC1205304gq viewOnClickListenerC1205304gq, View view2) {
                    String simpleName;
                    viewOnClickListenerC1205304gq.getClass();
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ = v2.LIZ();
                            StringBuilder sb = new StringBuilder();
                            sb.append(System.currentTimeMillis());
                            sb.append(",2,");
                            sb.append(viewOnClickListenerC1205304gq.toString());
                            sb.append(',');
                            if (view2 == null) {
                                simpleName = null;
                            } else {
                                simpleName = view2.getClass().getSimpleName();
                            }
                            sb.append(simpleName);
                            sb.append(',');
                            sb.append(strLIZ);
                            C0XNL.LIZJ.LIZ(sb.toString());
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.hot.hot1.com4.hol1.UserInfoComponent$bindUserInfo$1", "com_ss_android_ugc_aweme_hotspot_hotsearch_comment_holders_UserInfoComponent$bindUserInfo$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            });
        }
        if (C10W6.LJIL(user)) {
            DuxTextView duxTextView3 = this.LJFF;
            if (duxTextView3 != null) {
                duxTextView3.setVisibility(0);
            }
        } else {
            DuxTextView duxTextView4 = this.LJFF;
            if (duxTextView4 != null) {
                duxTextView4.setVisibility(8);
            }
        }
        if (StringExtKt.isNotNullOrEmpty(str) && GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.LIZ, R.id.n_m_res_0x7f0a5f39).getVisibility() == 8) {
            String nickname = user.getNickname();
            if (nickname != null) {
                length = nickname.length();
            } else {
                length = 0;
            }
            if (length <= this.LJII) {
                DuxTextView duxTextView5 = this.LJI;
                if (duxTextView5 != null) {
                    duxTextView5.setVisibility(0);
                }
                DuxTextView duxTextView6 = this.LJI;
                if (duxTextView6 != null) {
                    duxTextView6.setText(str);
                    return;
                }
                return;
            }
        }
        DuxTextView duxTextView7 = this.LJI;
        if (duxTextView7 == null) {
            return;
        }
        duxTextView7.setVisibility(8);
    }
}
