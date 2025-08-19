package com.ss.android.ugc.aweme.backflow.invitefriends;

import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import butterknife.Unbinder;
import butterknife.internal.DebouncingOnClickListener;
import butterknife.internal.Utils;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.ui.AvatarImageView;

/* loaded from: classes22.dex */
public class SmsInviteFriendDialog_ViewBinding implements Unbinder {
    public SmsInviteFriendDialog LIZ;
    public View LIZIZ;
    public View LIZJ;
    public View LIZLLL;

    @Override // butterknife.Unbinder
    public final void unbind() {
        SmsInviteFriendDialog smsInviteFriendDialog = this.LIZ;
        if (smsInviteFriendDialog != null) {
            this.LIZ = null;
            smsInviteFriendDialog.mAvatarView = null;
            smsInviteFriendDialog.mUserName = null;
            smsInviteFriendDialog.mDescription = null;
            smsInviteFriendDialog.mConfirmButton = null;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.LIZIZ, null);
            this.LIZIZ = null;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.LIZJ, null);
            this.LIZJ = null;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.LIZLLL, null);
            this.LIZLLL = null;
            return;
        }
        throw new IllegalStateException("Bindings already cleared.");
    }

    public SmsInviteFriendDialog_ViewBinding(final SmsInviteFriendDialog smsInviteFriendDialog, View view) {
        this.LIZ = smsInviteFriendDialog;
        smsInviteFriendDialog.mAvatarView = (AvatarImageView) Utils.findRequiredViewAsType(view, R.id.iv_avatar, "field 'mAvatarView'", AvatarImageView.class);
        smsInviteFriendDialog.mUserName = (TextView) Utils.findRequiredViewAsType(view, R.id.title, "field 'mUserName'", TextView.class);
        smsInviteFriendDialog.mDescription = (TextView) Utils.findRequiredViewAsType(view, R.id.ehv, "field 'mDescription'", TextView.class);
        View viewFindRequiredView = Utils.findRequiredView(view, R.id.f2m, "field 'mConfirmButton' and method 'onConfirmButtonClick'");
        smsInviteFriendDialog.mConfirmButton = (Button) Utils.castView(viewFindRequiredView, R.id.f2m, "field 'mConfirmButton'", Button.class);
        this.LIZIZ = viewFindRequiredView;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindRequiredView, new DebouncingOnClickListener() { // from class: X.0l9Q
            @Override // butterknife.internal.DebouncingOnClickListener
            public final void doClick(View view2) {
                smsInviteFriendDialog.onConfirmButtonClick();
            }
        });
        View viewFindRequiredView2 = Utils.findRequiredView(view, R.id.close, "method 'onCloseClick'");
        this.LIZJ = viewFindRequiredView2;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindRequiredView2, new DebouncingOnClickListener() { // from class: X.0l9R
            @Override // butterknife.internal.DebouncingOnClickListener
            public final void doClick(View view2) {
                smsInviteFriendDialog.onCloseClick();
            }
        });
        View viewFindRequiredView3 = Utils.findRequiredView(view, R.id.j7p, "method 'onGotoProfile'");
        this.LIZLLL = viewFindRequiredView3;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindRequiredView3, new DebouncingOnClickListener() { // from class: X.0l9S
            @Override // butterknife.internal.DebouncingOnClickListener
            public final void doClick(View view2) {
                smsInviteFriendDialog.onGotoProfile();
            }
        });
    }
}
