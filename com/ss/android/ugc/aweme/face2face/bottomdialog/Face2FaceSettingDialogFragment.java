package com.ss.android.ugc.aweme.face2face.bottomdialog;

import X.C1465205hf;
import X.C1465305hg;
import Y.ACListenerS40S0100000_2;
import android.app.Dialog;
import android.content.res.Resources;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.appcompat.app.AppCompatDialog;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.scalpel.scenemanager.core.SceneInterface;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.face2face.ui.Face2FaceSettingItemView;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import org.greenrobot.eventbus.Subscribe;

/* loaded from: classes23.dex */
public class Face2FaceSettingDialogFragment extends BottomSheetDialogFragment implements SceneInterface {
    public FragmentActivity mActivity;
    public View mDivider;
    public ImageView mIvClose;
    public View mShade;
    public Face2FaceSettingItemView mShake24hSetting;
    public Face2FaceSettingItemView mShakeSetting;

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/ss/android/ugc/aweme/face2face/bottomdialog/Face2FaceSettingDialogFragment";
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "Face2FaceSettingDialogFragment";
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        EventBusWrapper.unregister(this);
        super.onDestroy();
    }

    private void initViewActions() {
        ImageView imageView = this.mIvClose;
        if (imageView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView, new ACListenerS40S0100000_2(this, 1993));
        }
    }

    private void addNoticeIcon() {
        ImageView imageView = new ImageView(getContext());
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams((int) UIUtils.dip2Px(getContext(), 16.0f), (int) UIUtils.dip2Px(getContext(), 16.0f));
        layoutParams.leftMargin = (int) UIUtils.dip2Px(getContext(), 6.0f);
        layoutParams.gravity = 17;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(imageView, layoutParams);
        imageView.setImageResource(R.drawable.__res_0x7f08210b);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView, new ACListenerS40S0100000_2(this, 1992));
        this.mShakeSetting.a.i.addView(imageView);
    }

    private void initData() throws Resources.NotFoundException {
        boolean z;
        boolean z2;
        if (AccountProxyService.userService() != null && !TextUtils.isEmpty(AccountProxyService.userService().getCurUserId())) {
            String curUserId = AccountProxyService.userService().getCurUserId();
            C1465205hf c1465205hf = C1465205hf.LIZLLL;
            Integer numLIZIZ = c1465205hf.LIZIZ(curUserId);
            if (numLIZIZ != null && numLIZIZ.intValue() == 0) {
                z = true;
            } else {
                z = false;
            }
            boolean zLIZ = c1465205hf.LIZ(curUserId);
            this.mShake24hSetting.setVisibility(0);
            Face2FaceSettingItemView face2FaceSettingItemView = this.mShake24hSetting;
            String string = getContext().getResources().getString(R.string.__res_0x7f1133aa);
            if (zLIZ && z) {
                z2 = true;
            } else {
                z2 = false;
            }
            face2FaceSettingItemView.a.setLeftIcon(R.drawable.__res_0x7f08210e);
            face2FaceSettingItemView.a.setLeftText(string);
            face2FaceSettingItemView.a.setCheckedWithoutAnimator(z2);
            face2FaceSettingItemView.b = "shake_24h_status";
            if (!z) {
                this.mShade.setVisibility(0);
                this.mShake24hSetting.setEnable(false);
            } else {
                this.mShade.setVisibility(8);
                this.mShake24hSetting.setEnable(true);
            }
            Face2FaceSettingItemView face2FaceSettingItemView2 = this.mShakeSetting;
            String string2 = getContext().getResources().getString(R.string.__res_0x7f1133ae);
            face2FaceSettingItemView2.a.setLeftIcon(R.drawable.__res_0x7f08210f);
            face2FaceSettingItemView2.a.setLeftText(string2);
            face2FaceSettingItemView2.a.setCheckedWithoutAnimator(z);
            face2FaceSettingItemView2.b = "shake_status";
        }
    }

    @Subscribe
    public void setShake24hSettingStatus(C1465305hg c1465305hg) throws Resources.NotFoundException {
        initData();
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.mActivity = getActivity();
        setStyle(0, R.style.__res_0x7f1207dd);
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialogFragment, androidx.appcompat.app.AppCompatDialogFragment, androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) throws Resources.NotFoundException {
        AppCompatDialog appCompatDialog = (AppCompatDialog) super.onCreateDialog(bundle);
        View viewInflate = View.inflate(getContext(), R.layout.__res_0x7f0d12f1, null);
        this.mShakeSetting = (Face2FaceSettingItemView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.x0p);
        addNoticeIcon();
        this.mShake24hSetting = (Face2FaceSettingItemView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.x0i);
        this.mIvClose = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.nib);
        this.mShade = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id._4qn_res_0x7f0ac747);
        this.mDivider = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id._31__res_0x7f0ac2d0);
        this.mShade.setAlpha(0.5f);
        EventBusWrapper.register(this);
        initData();
        initViewActions();
        appCompatDialog.getWindow().getAttributes().windowAnimations = R.style.__res_0x7f1207e0;
        appCompatDialog.setContentView(viewInflate);
        appCompatDialog.setCanceledOnTouchOutside(true);
        setDialogHeight(viewInflate, true);
        return appCompatDialog;
    }

    private void setDialogHeight(View view, boolean z) {
        float f;
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (!z) {
            this.mDivider.setVisibility(8);
            f = 164.0f;
        } else {
            f = 220.0f;
        }
        layoutParams.height = (int) UIUtils.dip2Px(getContext(), f);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, layoutParams);
    }
}
