package com.ss.android.ugc.aweme.face2face.bottomdialog;

import X.C0XNL;
import X.C1377120lpb;
import X.C1381530lwi;
import X.C1381540lwj;
import X.C1381630lws;
import X.C1381640lwt;
import X.C679360Qe3;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import androidx.core.view.ViewCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.base.FrescoHelper;
import com.ss.android.ugc.aweme.base.ui.AvatarWithBorderView;
import com.ss.android.ugc.aweme.face2face.event.Face2FaceAdvertisementActivityInfo;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.profile.model.F2fCouponInfo;
import com.ss.android.ugc.aweme.profile.model.FollowStatus;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import kotlin.Pair;

/* loaded from: classes24.dex */
public class Face2FaceSayHelloDialogFragment extends Face2FaceBottomDialogFragment implements View.OnClickListener {
    public User mAnotherOne;
    public User mCurrentUser;

    @Override // com.ss.android.ugc.aweme.face2face.bottomdialog.Face2FaceBottomDialogFragment
    public String getFlag() {
        return "Face2FaceSayHelloDialogFragment";
    }

    @Override // com.ss.android.ugc.aweme.face2face.bottomdialog.Face2FaceBottomDialogFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/ss/android/ugc/aweme/face2face/bottomdialog/Face2FaceSayHelloDialogFragment";
    }

    @Override // com.ss.android.ugc.aweme.face2face.bottomdialog.Face2FaceBottomDialogFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "Face2FaceSayHelloDialogFragment";
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        com_ss_android_ugc_aweme_face2face_bottomdialog_Face2FaceSayHelloDialogFragment_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(this, view);
    }

    @Override // com.ss.android.ugc.aweme.face2face.bottomdialog.Face2FaceBottomDialogFragment
    public void initData() {
        super.initData();
        this.mCurrentUser = (User) getArguments().getSerializable("face_to_face_current_user");
        this.mAnotherOne = (User) getArguments().getSerializable("face_to_face_another_user");
        initActivityData();
    }

    @Override // com.ss.android.ugc.aweme.face2face.bottomdialog.Face2FaceBottomDialogFragment
    public void doMorePreparationsIfNeeded() {
        C1377120lpb c1377120lpb;
        C1381540lwj c1381540lwjLIZ;
        if (this.mIsActivityStyle.booleanValue() && !this.mIsCouponRunOut.booleanValue() && this.mF2fCouponInfo.getEmojiSwitch().booleanValue() && (c1377120lpb = (C1377120lpb) getActivity().getSupportFragmentManager().findFragmentById(R.id.h6b)) != null && c1377120lpb.isAdded()) {
            List<String> emojiUrl = this.mF2fCouponInfo.getEmojiUrl();
            F2fCouponInfo.EmojiAnimate emoji_animate = this.mF2fCouponInfo.getEmoji_animate();
            if (emojiUrl != null && !CollectionUtils.isEmpty(emojiUrl)) {
                c1377120lpb.p = new ArrayList(Arrays.asList(Double.valueOf(0.4d), Double.valueOf(0.6d)));
                c1377120lpb.s = new ArrayList(Arrays.asList(Double.valueOf(1.0d), Double.valueOf(0.0d)));
                if (emoji_animate != null) {
                    c1377120lpb.l = emoji_animate.getParticle_num().intValue();
                    c1377120lpb.n.clear();
                    c1377120lpb.n = emoji_animate.getParticle_size();
                    c1377120lpb.o.clear();
                    c1377120lpb.o = emoji_animate.getParticle_fall_x();
                    c1377120lpb.p.clear();
                    c1377120lpb.p = emoji_animate.getParticle_fall_y();
                    c1377120lpb.q.clear();
                    c1377120lpb.q = emoji_animate.getParticle_fall_curve();
                    c1377120lpb.r.clear();
                    c1377120lpb.r = emoji_animate.getParticle_fall_speed();
                    c1377120lpb.s.clear();
                    c1377120lpb.s = emoji_animate.getParticle_alpha();
                    c1377120lpb.f3285t = emoji_animate.getParticle_alpha_start();
                }
                C1381530lwi c1381530lwi = new C1381530lwi();
                c1381530lwi.LIZIZ = Integer.valueOf(c1377120lpb.l);
                c1381530lwi.LIZ = emojiUrl;
                c1381530lwi.LIZJ = new Pair<>(Integer.valueOf(c1377120lpb.n.get(0).intValue()), Integer.valueOf(c1377120lpb.n.get(1).intValue()));
                c1381530lwi.LIZLLL = Long.valueOf(c1377120lpb.f3284m);
                c1381530lwi.LJ = new Pair<>(Integer.valueOf(c1377120lpb.o.get(0).intValue()), Integer.valueOf(c1377120lpb.o.get(1).intValue()));
                c1381530lwi.LJFF = new Pair<>(Float.valueOf(c1377120lpb.p.get(0).floatValue()), Float.valueOf(c1377120lpb.p.get(1).floatValue()));
                c1381530lwi.LJI = new C1381630lws(c1377120lpb.q.get(0).floatValue(), c1377120lpb.q.get(1).floatValue(), c1377120lpb.q.get(2).floatValue(), c1377120lpb.q.get(3).floatValue());
                c1381530lwi.LJII = new Pair<>(Integer.valueOf(c1377120lpb.r.get(0).intValue()), Integer.valueOf(c1377120lpb.r.get(1).intValue()));
                c1381530lwi.LJIIIIZZ = new Pair<>(Float.valueOf(c1377120lpb.s.get(0).floatValue()), Float.valueOf(c1377120lpb.s.get(1).floatValue()));
                c1381530lwi.LJIIIZ = Float.valueOf(c1377120lpb.f3285t.floatValue());
                c1381540lwjLIZ = c1381530lwi.LIZ();
            } else {
                c1381540lwjLIZ = null;
            }
            C1381640lwt c1381640lwt = c1377120lpb.g;
            if (c1381640lwt != null) {
                c1381640lwt.LJFF(c1381540lwjLIZ, false);
            }
        }
    }

    public void com_ss_android_ugc_aweme_face2face_bottomdialog_Face2FaceSayHelloDialogFragment__onClick$___twin___(View view) {
        if (getActivity() != null && view.getId() == R.id.h6a) {
            dismissAllowingStateLoss();
        }
    }

    @Override // com.ss.android.ugc.aweme.face2face.bottomdialog.Face2FaceBottomDialogFragment
    public void entityMainButton(View view) {
        if (this.mIsActivityStyle.booleanValue()) {
            if (!this.mIsCouponRunOut.booleanValue()) {
                bindActivityMainButton(view, this.mAnotherOne);
                return;
            }
            TextView textView = (TextView) ViewCompat.requireViewById(view, R.id.h5__res_0x7f0a385b);
            Face2FaceAdvertisementActivityInfo face2FaceAdvertisementActivityInfo = C679360Qe3.LIZ;
            if (face2FaceAdvertisementActivityInfo != null && face2FaceAdvertisementActivityInfo.LJJZZI() != null && !TextUtils.isEmpty(C679360Qe3.LIZ.LJJZZI().LIZJ())) {
                textView.setText(C679360Qe3.LIZ.LJJZZI().LIZJ());
            } else {
                textView.setText(getString(R.string.__res_0x7f1133c0));
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, this);
            return;
        }
        ((TextView) ViewCompat.requireViewById(view, R.id.h5__res_0x7f0a385b)).setText(getString(R.string.__res_0x7f1133c0));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, this);
    }

    @Override // com.ss.android.ugc.aweme.face2face.bottomdialog.Face2FaceBottomDialogFragment
    public void initMoreViewIfNeeded(View view) {
        String string;
        String string2;
        F2fCouponInfo f2fCouponInfo = this.mF2fCouponInfo;
        if (f2fCouponInfo != null && !TextUtils.isEmpty(f2fCouponInfo.getTitle())) {
            string = f2fCouponInfo.getTitle();
        } else {
            string = getString(R.string.__res_0x7f1133b7);
        }
        DmtTextView dmtTextView = this.mUserNameText;
        if (dmtTextView != null) {
            dmtTextView.setText(string);
        }
        if (this.mUserNameTextInfo != null) {
            if (this.mIsActivityStyle.booleanValue()) {
                if (this.mIsCouponRunOut.booleanValue()) {
                    string2 = getString(R.string.__res_0x7f1133b4);
                } else if (f2fCouponInfo != null && !TextUtils.isEmpty(f2fCouponInfo.getInfo())) {
                    string2 = f2fCouponInfo.getInfo();
                } else {
                    string2 = getString(R.string.__res_0x7f1133b6);
                }
                this.mUserNameTextInfo.setText(string2);
            } else {
                this.mUserNameTextInfo.setText(getString(R.string.__res_0x7f1133b6));
            }
        }
        AvatarWithBorderView avatarWithBorderView = this.mSecondUserImage;
        if (avatarWithBorderView != null) {
            avatarWithBorderView.setVisibility(0);
        }
        User user = this.mAnotherOne;
        if (user != null) {
            FrescoHelper.LJIIJJI(user.getAvatarMedium(), this.mUserHeaderImage);
        }
        User user2 = this.mCurrentUser;
        if (user2 != null) {
            FrescoHelper.LJIIJJI(user2.getAvatarMedium(), this.mSecondUserImage);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(ViewCompat.requireViewById(view, R.id.h6a), this);
        AvatarWithBorderView avatarWithBorderView2 = this.mUserHeaderImage;
        if (avatarWithBorderView2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(avatarWithBorderView2, this);
        }
        AvatarWithBorderView avatarWithBorderView3 = this.mSecondUserImage;
        if (avatarWithBorderView3 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(avatarWithBorderView3, this);
        }
    }

    public static void com_ss_android_ugc_aweme_face2face_bottomdialog_Face2FaceSayHelloDialogFragment_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(Face2FaceSayHelloDialogFragment face2FaceSayHelloDialogFragment, View view) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            com_ss_android_ugc_aweme_face2face_bottomdialog_Face2FaceSayHelloDialogFragment_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(face2FaceSayHelloDialogFragment, view);
        } else {
            OperateMonitor.onClick(view, face2FaceSayHelloDialogFragment.getClass().getName());
            com_ss_android_ugc_aweme_face2face_bottomdialog_Face2FaceSayHelloDialogFragment_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(face2FaceSayHelloDialogFragment, view);
        }
    }

    public static Face2FaceSayHelloDialogFragment newActivityStyleInstance(FollowStatus followStatus, User user) {
        Bundle bundle = new Bundle();
        F2fCouponInfo couponInfo = followStatus.getCouponInfo();
        boolean z = true;
        if (followStatus.getCouponStatus() != 1) {
            z = false;
        }
        Face2FaceBottomDialogFragment.activityStyleBuildHelper(bundle, couponInfo, z);
        bundle.putSerializable("face_to_face_current_user", AccountProxyService.userService().getCurUser());
        bundle.putSerializable("face_to_face_another_user", user);
        bundle.putSerializable("follow_status", followStatus);
        Face2FaceSayHelloDialogFragment face2FaceSayHelloDialogFragment = new Face2FaceSayHelloDialogFragment();
        face2FaceSayHelloDialogFragment.setArguments(bundle);
        return face2FaceSayHelloDialogFragment;
    }

    public static void com_ss_android_ugc_aweme_face2face_bottomdialog_Face2FaceSayHelloDialogFragment_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(Face2FaceSayHelloDialogFragment face2FaceSayHelloDialogFragment, View view) {
        String simpleName;
        face2FaceSayHelloDialogFragment.com_ss_android_ugc_aweme_face2face_bottomdialog_Face2FaceSayHelloDialogFragment__onClick$___twin___(view);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(face2FaceSayHelloDialogFragment.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fac1.bot13.Face2FaceSayHelloDialogFragment", "com_ss_android_ugc_aweme_face2face_bottomdialog_Face2FaceSayHelloDialogFragment_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }
}
