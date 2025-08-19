package com.ss.android.ugc.aweme.im.sdk.notification.bean.guide;

import X.C15H0;
import X.C20535015Gv;
import X.InterfaceC20534715Gs;
import Y.ACListenerS40S0100000_2;
import Y.ACListenerS79S0100000_42;
import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.commerce.base.res.ResUtilKt;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.im.sdk.chat.input.gifsearch.ImHintDialogFragment;
import com.ss.android.ugc.awemepushapi.PushGuideGroups;
import com.ss.android.ugc.awemepushapi.PushGuideMessage;
import com.ss.android.ugc.awemepushapi.PushGuideSelection;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class PushGuideDialogNoSelectFragment extends ImHintDialogFragment implements InterfaceC20534715Gs {
    public static final C20535015Gv Companion = new Object() { // from class: X.15Gv
    };
    public Function1<? super String, Unit> doActionAfterCancel;
    public C15H0 jumpToOtherPage;
    public RemoteImageView mFirstPushAvatar;
    public TextView mFirstPushContent;
    public View mFirstPushDemo;
    public TextView mFirstPushTitle;
    public DmtTextView mPushCancelBtn;
    public DmtTextView mPushConfirmBtn;
    public DmtTextView mPushHint;
    public RemoteImageView mSecondPushAvatar;
    public TextView mSecondPushContent;
    public View mSecondPushDemo;
    public TextView mSecondPushTitle;
    public final PushGuideMessage pushGuideMessage;

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.input.gifsearch.ImHintDialogFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/ss/android/ugc/aweme/im/sdk/notification/bean/guide/PushGuideDialogNoSelectFragment";
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.input.gifsearch.ImHintDialogFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "PushGuideDialogNoSelectFragment";
    }

    public final RemoteImageView getMFirstPushAvatar() {
        return this.mFirstPushAvatar;
    }

    public final TextView getMFirstPushContent() {
        return this.mFirstPushContent;
    }

    public final View getMFirstPushDemo() {
        return this.mFirstPushDemo;
    }

    public final TextView getMFirstPushTitle() {
        return this.mFirstPushTitle;
    }

    public final DmtTextView getMPushCancelBtn() {
        return this.mPushCancelBtn;
    }

    public final DmtTextView getMPushConfirmBtn() {
        return this.mPushConfirmBtn;
    }

    public final DmtTextView getMPushHint() {
        return this.mPushHint;
    }

    public final RemoteImageView getMSecondPushAvatar() {
        return this.mSecondPushAvatar;
    }

    public final TextView getMSecondPushContent() {
        return this.mSecondPushContent;
    }

    public final View getMSecondPushDemo() {
        return this.mSecondPushDemo;
    }

    public final TextView getMSecondPushTitle() {
        return this.mSecondPushTitle;
    }

    public final PushGuideMessage getPushGuideMessage() {
        return this.pushGuideMessage;
    }

    private final void setPushDemo() {
        PushGuideSelection pushGuideSelection;
        List<PushGuideGroups> pushGroups;
        List<PushGuideSelection> selections = this.pushGuideMessage.getSelections();
        if (selections != null && (pushGuideSelection = selections.get(0)) != null && (pushGroups = pushGuideSelection.getPushGroups()) != null) {
            setFirstPushDemo(pushGroups);
            setSecondPushDemo(pushGroups);
        }
    }

    public final void setMFirstPushAvatar(RemoteImageView remoteImageView) {
        this.mFirstPushAvatar = remoteImageView;
    }

    public final void setMFirstPushContent(TextView textView) {
        this.mFirstPushContent = textView;
    }

    public final void setMFirstPushDemo(View view) {
        this.mFirstPushDemo = view;
    }

    public final void setMFirstPushTitle(TextView textView) {
        this.mFirstPushTitle = textView;
    }

    public final void setMPushCancelBtn(DmtTextView dmtTextView) {
        this.mPushCancelBtn = dmtTextView;
    }

    public final void setMPushConfirmBtn(DmtTextView dmtTextView) {
        this.mPushConfirmBtn = dmtTextView;
    }

    public final void setMPushHint(DmtTextView dmtTextView) {
        this.mPushHint = dmtTextView;
    }

    public final void setMSecondPushAvatar(RemoteImageView remoteImageView) {
        this.mSecondPushAvatar = remoteImageView;
    }

    public final void setMSecondPushContent(TextView textView) {
        this.mSecondPushContent = textView;
    }

    public final void setMSecondPushDemo(View view) {
        this.mSecondPushDemo = view;
    }

    public final void setMSecondPushTitle(TextView textView) {
        this.mSecondPushTitle = textView;
    }

    @Override // X.InterfaceC20534715Gs
    public void doActionAfterCancel(Function1<? super String, Unit> onCancelAction) {
        Intrinsics.checkNotNullParameter(onCancelAction, "onCancelAction");
        this.doActionAfterCancel = onCancelAction;
    }

    @Override // X.InterfaceC20534715Gs
    public void setClickToJump(C15H0 jump) {
        Intrinsics.checkNotNullParameter(jump, "jump");
        this.jumpToOtherPage = jump;
    }

    public PushGuideDialogNoSelectFragment(PushGuideMessage pushGuideMessage) {
        Intrinsics.checkNotNullParameter(pushGuideMessage, "pushGuideMessage");
        this.pushGuideMessage = pushGuideMessage;
    }

    private final void setShadow(View view) {
        if (view != null) {
            if (Build.VERSION.SDK_INT >= 28) {
                view.setOutlineSpotShadowColor(ResUtilKt.getColor(R.color.__res_0x7f0601a9));
            } else {
                view.setElevation(2.0f);
            }
        }
    }

    private final void setFirstPushDemo(List<PushGuideGroups> list) {
        if (list.isEmpty()) {
            View view = this.mFirstPushDemo;
            if (view != null) {
                view.setVisibility(8);
                return;
            }
            return;
        }
        setShadow(this.mFirstPushDemo);
        PushGuideGroups pushGuideGroups = list.get(0);
        TextView textView = this.mFirstPushTitle;
        if (textView != null) {
            textView.setText(pushGuideGroups.getPushTitle());
        }
        TextView textView2 = this.mFirstPushContent;
        if (textView2 != null) {
            textView2.setText(pushGuideGroups.getPushContent());
        }
        Context context = getContext();
        if (context != null) {
            PushGuideManager pushGuideManager = PushGuideManager.LIZ;
            RemoteImageView remoteImageView = this.mFirstPushAvatar;
            String avatarUrl = pushGuideGroups.getAvatarUrl();
            pushGuideManager.getClass();
            PushGuideManager.LJIJI(remoteImageView, avatarUrl, context);
        }
    }

    private final void setSecondPushDemo(List<PushGuideGroups> list) {
        if (list.size() < 2) {
            View view = this.mSecondPushDemo;
            if (view != null) {
                view.setVisibility(8);
                return;
            }
            return;
        }
        setShadow(this.mSecondPushDemo);
        PushGuideGroups pushGuideGroups = list.get(1);
        TextView textView = this.mSecondPushTitle;
        if (textView != null) {
            textView.setText(pushGuideGroups.getPushTitle());
        }
        TextView textView2 = this.mSecondPushContent;
        if (textView2 != null) {
            textView2.setText(pushGuideGroups.getPushContent());
        }
        Context context = getContext();
        if (context != null) {
            PushGuideManager pushGuideManager = PushGuideManager.LIZ;
            RemoteImageView remoteImageView = this.mSecondPushAvatar;
            String avatarUrl = pushGuideGroups.getAvatarUrl();
            pushGuideManager.getClass();
            PushGuideManager.LJIJI(remoteImageView, avatarUrl, context);
        }
    }

    private final void initView(View view) {
        if (view != null) {
            this.mFirstPushAvatar = (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.isc);
            this.mFirstPushContent = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.isd);
            this.mFirstPushTitle = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ise);
            this.mSecondPushAvatar = (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.xku);
            this.mSecondPushContent = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.xkv);
            this.mSecondPushTitle = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.xkw);
            this.mPushCancelBtn = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.sb8);
            this.mPushConfirmBtn = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.sb__res_0x7f0a7949);
            this.mFirstPushDemo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.isb);
            this.mSecondPushDemo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.xkt);
            this.mPushHint = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.u8__res_0x7f0a8b0e);
            DmtTextView dmtTextView = this.mPushConfirmBtn;
            if (dmtTextView != null) {
                dmtTextView.setText(this.pushGuideMessage.getRightBtnText());
            }
            DmtTextView dmtTextView2 = this.mPushCancelBtn;
            if (dmtTextView2 != null) {
                dmtTextView2.setText(this.pushGuideMessage.getLeftBtnText());
            }
            DmtTextView dmtTextView3 = this.mPushHint;
            if (dmtTextView3 != null) {
                dmtTextView3.setText(this.pushGuideMessage.getSelectionTitle());
            }
            DmtTextView dmtTextView4 = this.mPushCancelBtn;
            if (dmtTextView4 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(dmtTextView4, new ACListenerS40S0100000_2(this, 2837));
            }
            DmtTextView dmtTextView5 = this.mPushConfirmBtn;
            if (dmtTextView5 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(dmtTextView5, new ACListenerS79S0100000_42(this, 36));
            }
            setPushDemo();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        initView(view);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d1b8b, viewGroup, false);
    }
}
