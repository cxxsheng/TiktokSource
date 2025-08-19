package com.ss.android.ugc.aweme.im.b2c.dialog;

import X.InterfaceC1861440yQl;
import Y.ACListenerS40S0100000_2;
import Y.ADListenerS696S0100000_2;
import android.content.Context;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.b2c.manager.EnterpriseModeManager;
import com.ss.android.ugc.aweme.im.sdk.group.view.BaseBottomShareDialog;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2Delegate;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes23.dex */
public final class B2CModelSwitchDialog extends BaseBottomShareDialog {
    public boolean closeFromOp;
    public ImageView closeIv;
    public FrameLayout enterpriseFl;
    public ImageView enterpriseIv;
    public FrameLayout personFl;
    public ImageView personIv;
    public final Fragment replaceMessageFragment;

    @Override // com.ss.android.ugc.aweme.im.sdk.group.view.BaseBottomShareDialog
    public int getContentResId() {
        return R.layout.__res_0x7f0d1a80;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.group.view.BaseBottomShareDialog, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    private final void adjustSelect() {
        if (EnterpriseModeManager.LIZJ()) {
            ImageView imageView = this.personIv;
            if (imageView != null) {
                imageView.setVisibility(8);
            }
            ImageView imageView2 = this.enterpriseIv;
            if (imageView2 != null) {
                imageView2.setVisibility(0);
                return;
            }
            return;
        }
        ImageView imageView3 = this.personIv;
        if (imageView3 != null) {
            imageView3.setVisibility(0);
        }
        ImageView imageView4 = this.enterpriseIv;
        if (imageView4 == null) {
            return;
        }
        imageView4.setVisibility(8);
    }

    public final void changeMode() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("changeMode isInImEnterpriseMode = ");
        sb.append(EnterpriseModeManager.LIZJ());
        IMLog.i(StringBuilderCache.release(sb));
        PlatformAbility platformAbility = PlatformAbility.LIZIZ;
        platformAbility.getSocialNotice().LJJLIIIJL();
        if (EnterpriseModeManager.LIZIZ() != 0) {
            IMLog2Delegate delegate = IMLog2.INSTANCE.getDelegate();
            platformAbility.getSocialNotice().LJJZZIII();
            delegate.logPostUnread(99, 1, "B2C changeMode");
            InterfaceC1861440yQl awemeNotice = platformAbility.getAwemeNotice();
            platformAbility.getSocialNotice().LJJZZIII();
            awemeNotice.LJJIJIL(99, 1);
        }
        EnterpriseModeManager.LJII(this.replaceMessageFragment);
        adjustSelect();
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.group.view.BaseBottomShareDialog
    public void initView() {
        super.initView();
        this.closeIv = (ImageView) findViewById(R.id.close);
        this.personFl = (FrameLayout) findViewById(R.id.s_h_res_0x7f0a7ee2);
        this.personIv = (ImageView) findViewById(R.id.s_j_res_0x7f0a7ee4);
        this.enterpriseFl = (FrameLayout) findViewById(R.id.hr9);
        this.enterpriseIv = (ImageView) findViewById(R.id.hsj);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_setOnDismissListener_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_setOnDismissListener(this, new ADListenerS696S0100000_2(this, 12));
        ImageView imageView = this.closeIv;
        if (imageView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView, new ACListenerS40S0100000_2(this, 2346));
        }
        FrameLayout frameLayout = this.personFl;
        if (frameLayout != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(frameLayout, new ACListenerS40S0100000_2(this, 2347));
        }
        FrameLayout frameLayout2 = this.enterpriseFl;
        if (frameLayout2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(frameLayout2, new ACListenerS40S0100000_2(this, 2348));
        }
        adjustSelect();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public B2CModelSwitchDialog(Context context, Fragment replaceMessageFragment) {
        super(context, R.style.__res_0x7f1208c9);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(replaceMessageFragment, "replaceMessageFragment");
        this.replaceMessageFragment = replaceMessageFragment;
    }
}
