package com.ss.android.ugc.aweme.face2face.bottomdialog;

import X.C0XNL;
import X.C1220520hl1;
import X.C1361530lQS;
import X.C1377160lpf;
import X.C1381680lwx;
import X.C1381760lx5;
import X.C427720Gj9;
import X.C690330Qvk;
import X.InterfaceC1381670lww;
import X.InterfaceC562310Luk;
import Y.AObserverS259S0100000_29;
import android.app.Activity;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import androidx.core.view.ViewCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.base.FrescoHelper;
import com.ss.android.ugc.aweme.base.ui.AvatarWithBorderView;
import com.ss.android.ugc.aweme.face2face.Face2Face;
import com.ss.android.ugc.aweme.face2face.Face2FaceAddFriendActivity;
import com.ss.android.ugc.aweme.face2face.bottomdialog.Face2FaceInviteDialogFragment;
import com.ss.android.ugc.aweme.face2face.net.Face2FaceApi;
import com.ss.android.ugc.aweme.face2face.net.Face2FaceNotice;
import com.ss.android.ugc.aweme.face2face.net.Face2FaceUser;
import com.ss.android.ugc.aweme.face2face.ui.Face2FaceFollowBtn;
import com.ss.android.ugc.aweme.face2face.ui.Face2FaceFollowUserBlock;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.mvp.model.LiveDataWrapper;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.profile.model.F2fCouponInfo;
import com.ss.android.ugc.aweme.profile.model.FollowStatus;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.List;

/* loaded from: classes24.dex */
public class Face2FaceInviteDialogFragment extends Face2FaceBottomDialogFragment implements View.OnClickListener {
    public static final int BTN_DEFAULT_INVITE_IID = 2131376216;
    public static final int BTN_DEFAULT_INVITE_RID = 2131563246;
    public Face2FaceNotice mFace2FaceNotice;
    public final C1381680lwx mMobSender = new C1381680lwx() { // from class: X.0lwp
        @Override // X.C1381680lwx, X.InterfaceC562290Lui
        public final String getEnterMethod() {
            return "face_to_face_activity_follow_back";
        }
    };
    public User mUser;

    public static /* synthetic */ int lambda$entityMainButton$0(int i, User user) {
        return i;
    }

    public static /* synthetic */ int uV(int i, User user) {
        lambda$entityMainButton$0(i, user);
        return i;
    }

    @Override // com.ss.android.ugc.aweme.face2face.bottomdialog.Face2FaceBottomDialogFragment
    public void doMorePreparationsIfNeeded() {
    }

    @Override // com.ss.android.ugc.aweme.face2face.bottomdialog.Face2FaceBottomDialogFragment
    public String getFlag() {
        return "Face2FaceInviteDialogFragment";
    }

    @Override // com.ss.android.ugc.aweme.face2face.bottomdialog.Face2FaceBottomDialogFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/ss/android/ugc/aweme/face2face/bottomdialog/Face2FaceInviteDialogFragment";
    }

    @Override // com.ss.android.ugc.aweme.face2face.bottomdialog.Face2FaceBottomDialogFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "Face2FaceInviteDialogFragment";
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        com_ss_android_ugc_aweme_face2face_bottomdialog_Face2FaceInviteDialogFragment_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(this, view);
    }

    private int getUserType() {
        Face2FaceUser face2FaceUser;
        if (this.mFace2FaceNotice == null || (face2FaceUser = getFace2FaceUser()) == null) {
            return -1;
        }
        return face2FaceUser.getUserType();
    }

    @Override // com.ss.android.ugc.aweme.face2face.bottomdialog.Face2FaceBottomDialogFragment
    public void initData() {
        super.initData();
        this.mFace2FaceNotice = (Face2FaceNotice) getArguments().getSerializable("face_to_face_user");
        this.mIsActivityStyle = Boolean.valueOf(getArguments().getBoolean("is_activity_style"));
        this.mUser = AccountProxyService.userService().getCurUser();
    }

    private Face2FaceUser getFace2FaceUser() {
        List<C1361530lQS> value;
        Face2FaceNotice face2FaceNotice = this.mFace2FaceNotice;
        if (face2FaceNotice == null) {
            return null;
        }
        Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
        if ((currentActivity instanceof Face2FaceAddFriendActivity) && (value = C690330Qvk.Yk1((FragmentActivity) currentActivity).a.getValue()) != null) {
            for (int i = 0; i < value.size(); i++) {
                Face2FaceUser face2FaceUserLIZ = value.get(i).LIZ();
                if (face2FaceUserLIZ != null && TextUtils.equals(face2FaceNotice.getFroInviteUser().uId, face2FaceUserLIZ.getUser().getUid())) {
                    return face2FaceUserLIZ;
                }
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onClick$2(LiveDataWrapper liveDataWrapper) {
        C427720Gj9.LIZ(getActivity(), liveDataWrapper);
    }

    public static Face2FaceInviteDialogFragment newActivityStyleInstance(Face2FaceNotice face2FaceNotice) {
        Bundle bundle = new Bundle();
        bundle.putInt("btn_inflated_id", BTN_DEFAULT_INVITE_IID);
        bundle.putInt("btn_layout_res_id", BTN_DEFAULT_INVITE_RID);
        bundle.putSerializable("face_to_face_user", face2FaceNotice);
        bundle.putBoolean("is_activity_style", true);
        Face2FaceInviteDialogFragment face2FaceInviteDialogFragment = new Face2FaceInviteDialogFragment();
        face2FaceInviteDialogFragment.setArguments(bundle);
        return face2FaceInviteDialogFragment;
    }

    private User convertUserFromNotice(Face2FaceNotice face2FaceNotice) {
        User user = new User();
        user.setUid(face2FaceNotice.getFroInviteUser().uId);
        user.setSecUid(face2FaceNotice.getFroInviteUser().mSecUid);
        user.setAvatarMedium(face2FaceNotice.getFroInviteUser().avatarMedium);
        user.setFollowStatus(face2FaceNotice.getFroInviteUser().followStatus);
        user.setFollowerStatus(face2FaceNotice.getFroInviteUser().followerStatus);
        user.setTaskToken(face2FaceNotice.getFroInviteUser().getTaskToken());
        Face2FaceUser face2FaceUser = getFace2FaceUser();
        if (face2FaceUser != null && face2FaceUser.getUser() != null) {
            user.setSecret(face2FaceUser.getUser().isSecret());
        }
        return user;
    }

    @Override // com.ss.android.ugc.aweme.face2face.bottomdialog.Face2FaceBottomDialogFragment
    public void entityMainButton(View view) {
        F2fCouponInfo f2fCouponInfo;
        final int i;
        Face2FaceNotice face2FaceNotice = this.mFace2FaceNotice;
        if (face2FaceNotice == null || (f2fCouponInfo = face2FaceNotice.couponInfo) == null) {
            return;
        }
        final User userConvertUserFromNotice = convertUserFromNotice(face2FaceNotice);
        if (userConvertUserFromNotice.getFollowStatus() != 0) {
            return;
        }
        Face2FaceFollowBtn face2FaceFollowBtn = (Face2FaceFollowBtn) ViewCompat.requireViewById(this.mMainBtn, R.id.h59);
        Face2FaceFollowUserBlock face2FaceFollowUserBlock = new Face2FaceFollowUserBlock(face2FaceFollowBtn, this.mMobSender);
        face2FaceFollowBtn.setCouponInfo(f2fCouponInfo);
        if (face2FaceNotice.subType == 16) {
            if (userConvertUserFromNotice.getFollowStatus() == 0) {
                i = 1;
            } else {
                i = 2;
            }
        } else {
            i = 0;
        }
        face2FaceFollowUserBlock.LIZ(userConvertUserFromNotice, new InterfaceC562310Luk() { // from class: X.0lwl
            @Override // X.InterfaceC562310Luk
            public final int LIZ(User user) {
                int i2 = i;
                Face2FaceInviteDialogFragment.uV(i2, user);
                return i2;
            }
        });
        face2FaceFollowUserBlock.e = new InterfaceC1381670lww() { // from class: X.0lwk
            @Override // X.InterfaceC1381670lww
            public final void LIZ(FollowStatus followStatus) {
                this.LIZ.lambda$entityMainButton$1(userConvertUserFromNotice, followStatus);
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.face2face.bottomdialog.Face2FaceBottomDialogFragment
    public void initMoreViewIfNeeded(View view) {
        Face2FaceNotice face2FaceNotice = this.mFace2FaceNotice;
        if (face2FaceNotice == null) {
            return;
        }
        DmtTextView dmtTextView = this.mUserNameText;
        if (dmtTextView != null) {
            dmtTextView.setText(face2FaceNotice.getFroInviteUser().nickName);
        }
        if (this.mUserNameTextInfo != null) {
            User user = this.mUser;
            if (user != null && user.isSecret()) {
                this.mUserNameTextInfo.setText(getString(R.string.__res_0x7f112c9d));
            } else {
                this.mUserNameTextInfo.setText(getString(R.string.__res_0x7f112c9c));
            }
        }
        AvatarWithBorderView avatarWithBorderView = this.mSecondUserImage;
        if (avatarWithBorderView != null) {
            avatarWithBorderView.setVisibility(8);
        }
        AvatarWithBorderView avatarWithBorderView2 = this.mUserHeaderImage;
        if (avatarWithBorderView2 != null) {
            FrescoHelper.LJIIJJI(face2FaceNotice.getFroInviteUser().avatarMedium, avatarWithBorderView2);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.mUserHeaderImage, this);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(ViewCompat.requireViewById(view, R.id.h6a), this);
    }

    public void com_ss_android_ugc_aweme_face2face_bottomdialog_Face2FaceInviteDialogFragment__onClick$___twin___(View view) {
        Face2FaceNotice face2FaceNotice;
        if (getActivity() == null || view == null) {
            return;
        }
        if (view.getId() == R.id.h6a) {
            Face2FaceNotice face2FaceNotice2 = this.mFace2FaceNotice;
            if (face2FaceNotice2 == null) {
                return;
            }
            ((C1220520hl1) ViewModelProviders.of(getActivity()).get(C1220520hl1.class)).Yk1(((Face2FaceApi.RealApi) Face2FaceApi.LIZ.create(Face2FaceApi.RealApi.class)).unAcceptFollowUser(face2FaceNotice2.getFroInviteUser().uId)).observe(this, new AObserverS259S0100000_29(this, 72));
            dismiss();
            return;
        }
        if (view.getId() != R.id._30__res_0x7f0ac2a8 || (face2FaceNotice = this.mFace2FaceNotice) == null) {
            return;
        }
        User userConvertUserFromNotice = convertUserFromNotice(face2FaceNotice);
        Face2Face.LIZ(getActivity(), userConvertUserFromNotice.getUid(), userConvertUserFromNotice.getSecUid(), userConvertUserFromNotice.getFollowStatus(), "face_to_face", 201903, getUserType(), "face_to_face_activity_follow_back", C1381760lx5.LIZ(userConvertUserFromNotice));
        dismissAllowingStateLoss();
    }

    public static void com_ss_android_ugc_aweme_face2face_bottomdialog_Face2FaceInviteDialogFragment_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(Face2FaceInviteDialogFragment face2FaceInviteDialogFragment, View view) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            com_ss_android_ugc_aweme_face2face_bottomdialog_Face2FaceInviteDialogFragment_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(face2FaceInviteDialogFragment, view);
        } else {
            OperateMonitor.onClick(view, face2FaceInviteDialogFragment.getClass().getName());
            com_ss_android_ugc_aweme_face2face_bottomdialog_Face2FaceInviteDialogFragment_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(face2FaceInviteDialogFragment, view);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$entityMainButton$1(User user, FollowStatus followStatus) {
        if (followStatus.getFollowStatus() == 4) {
            DmtToast.makeNeutralToast(AppContextManager.INSTANCE.getApplicationContext(), R.string.__res_0x7f1133bf, 0).show();
        }
        dismissAllowingStateLoss();
        C1377160lpf.LIZIZ(followStatus, user);
    }

    public static void com_ss_android_ugc_aweme_face2face_bottomdialog_Face2FaceInviteDialogFragment_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(Face2FaceInviteDialogFragment face2FaceInviteDialogFragment, View view) {
        String simpleName;
        face2FaceInviteDialogFragment.com_ss_android_ugc_aweme_face2face_bottomdialog_Face2FaceInviteDialogFragment__onClick$___twin___(view);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(face2FaceInviteDialogFragment.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fac1.bot13.Face2FaceInviteDialogFragment", "com_ss_android_ugc_aweme_face2face_bottomdialog_Face2FaceInviteDialogFragment_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }
}
