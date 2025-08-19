package com.minigame.merge.miniapp.exit.popup;

import X.C0JBR;
import X.C472780IZd;
import X.C482310Ip0;
import X.C496360JRv;
import Y.ACListenerS16S0200000_2;
import Y.ACListenerS40S0100000_2;
import android.app.Dialog;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.CheckBox;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.airbnb.lottie.LottieAnimationView;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.bdptask.BdpTask;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.serviceapi.defaults.ui.listener.BdpBitmapLoadCallback;
import com.bytedance.bdp.serviceapi.defaults.ui.model.BdpLoadImageOptions;
import com.bytedance.bdp.serviceapi.hostimpl.ui.BdpImageService;
import com.bytedance.minigame.merge.appbase.base.info.HostAppInfoUtil;
import com.bytedance.minigame.merge.appbase.helper.AlertDialogHelper;
import com.minigame.merge.miniapp.dialog.BdpDialogFragment;
import com.minigame.merge.miniapp.settings.keys.GameSettings;
import com.ss.android.ugc.aweme.R;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.jvm.internal.ALambdaS842S0100000_11;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class RetrieveGameDialog extends BdpDialogFragment {
    public static final C0JBR Companion = new Object() { // from class: X.0JBR
    };
    public final BdpAppContext bdpContext;
    public final int exitType;
    public final boolean interactionGame;
    public boolean isShowCheckBox;
    public String picUrl;

    public String getConfigName() {
        return "exit_popup";
    }

    public final String getPicUrl() {
        return this.picUrl;
    }

    public final boolean isShowCheckBox() {
        return this.isShowCheckBox;
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        View view = getView();
        if (view instanceof ViewGroup) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews((ViewGroup) view);
        }
        super.onDestroyView();
        BdpLogger.d("RetrieveGameDialog", "onDestroyView.");
    }

    private final String getLottieBgUrl() {
        if (this.interactionGame) {
            String configByName = getConfigByName("lottie_bg_url_mask");
            if (configByName != null && configByName.length() > 0) {
                return getConfigByName("lottie_bg_url_mask");
            }
            return getConfigByName("lottie_bg_url");
        }
        return getConfigByName("lottie_bg_url");
    }

    public final String getDesc() {
        if (this.interactionGame) {
            String configByName = getConfigByName("desc_mask");
            if (configByName != null && configByName.length() > 0) {
                return getConfigByName("desc_mask");
            }
            return getConfigByName("desc");
        }
        return getConfigByName("desc");
    }

    public final String getLottieUrl() {
        if (this.interactionGame) {
            String configByName = getConfigByName("lottie_url_mask");
            if (configByName != null && configByName.length() > 0) {
                return getConfigByName("lottie_url_mask");
            }
            return getConfigByName("lottie_url");
        }
        return getConfigByName("lottie_url");
    }

    public final String getTitle() {
        if (this.interactionGame) {
            String configByName = getConfigByName("title_mask");
            if (configByName != null && configByName.length() > 0) {
                return getConfigByName("title_mask");
            }
            return getConfigByName(MiPushMessage.KEY_TITLE);
        }
        return getConfigByName(MiPushMessage.KEY_TITLE);
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onStart() {
        Window window;
        Window window2;
        super.onStart();
        if (getDialog() != null) {
            Dialog dialog = getDialog();
            Intrinsics.checkNotNull(dialog);
            if (dialog.getWindow() != null) {
                Dialog dialog2 = getDialog();
                WindowManager.LayoutParams attributes = null;
                if (dialog2 != null && (window2 = dialog2.getWindow()) != null) {
                    attributes = window2.getAttributes();
                }
                if (this.bdpContext.getAppInfo().isLandScape()) {
                    if (attributes != null) {
                        getContext();
                        attributes.width = (int) C496360JRv.LIZIZ(375.0f);
                        attributes.height = -2;
                        attributes.gravity = 80;
                    }
                } else if (attributes != null) {
                    attributes.width = -1;
                    attributes.height = -2;
                    attributes.gravity = 80;
                }
                Dialog dialog3 = getDialog();
                if (dialog3 != null && (window = dialog3.getWindow()) != null) {
                    window.setAttributes(attributes);
                }
                Dialog dialog4 = getDialog();
                if (dialog4 != null) {
                    dialog4.setCanceledOnTouchOutside(false);
                }
            }
        }
    }

    public final void setPicUrl(String str) {
        this.picUrl = str;
    }

    public final void setShowCheckBox(boolean z) {
        this.isShowCheckBox = z;
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setStyle(2, R.style.mgl_i_full_screen_dialog);
    }

    public final void show(FragmentActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        show(activity.getSupportFragmentManager(), (String) null);
    }

    public final void checkBoxState(CheckBox checkBox) {
        if (checkBox.isChecked()) {
            BdpPool.execute(BdpTask.TaskType.IO, new ALambdaS842S0100000_11(this, 378));
        }
    }

    public final String getConfigByName(String name) {
        JSONObject jSONObjectOptJSONObject;
        Intrinsics.checkNotNullParameter(name, "name");
        JSONObject jSONObjectLIZIZ = C472780IZd.LIZIZ(GameSettings.MGL_REVISIT_GUIDE_VIEW_CONFIG.toString());
        if (jSONObjectLIZIZ == null || (jSONObjectOptJSONObject = jSONObjectLIZIZ.optJSONObject(getConfigName())) == null) {
            return null;
        }
        return jSONObjectOptJSONObject.optString(name);
    }

    public final void bindLottieBg(final View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        String lottieBgUrl = getLottieBgUrl();
        if (lottieBgUrl != null && lottieBgUrl.length() > 0) {
            final ImageView imageView = new ImageView(getContext());
            getContext();
            long jLIZIZ = (long) C496360JRv.LIZIZ(20.0f);
            BdpImageService bdpImageService = (BdpImageService) BdpManager.getInst().getService(BdpImageService.class);
            Context context = getContext();
            BdpLoadImageOptions bdpLoadImageOptions = new BdpLoadImageOptions(getLottieBgUrl(), imageView);
            bdpLoadImageOptions.placeholder(R.drawable.__res_0x7f0845ae);
            bdpLoadImageOptions.error(R.drawable.__res_0x7f0845ae);
            bdpLoadImageOptions.concors(jLIZIZ, jLIZIZ, 0L, 0L);
            bdpLoadImageOptions.fitXY();
            bdpLoadImageOptions.bitmapLoadCallback(new BdpBitmapLoadCallback() { // from class: X.0BGO
                @Override // com.bytedance.bdp.serviceapi.defaults.ui.listener.BdpBitmapLoadCallback
                public final void onSuccess() {
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.qw1);
                    if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setBackgroundDrawable(imageView.getDrawable());
                    }
                }

                @Override // com.bytedance.bdp.serviceapi.defaults.ui.listener.BdpBitmapLoadCallback
                public final void onFail(Exception exc) {
                    BdpLogger.e("exit_popup", "bindLottieBg error", exc);
                }
            });
            bdpImageService.loadImage(context, bdpLoadImageOptions);
        }
    }

    public final void onAncestorCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
    }

    public final void setPicture(ImageView mImage, String url) throws Resources.NotFoundException {
        Intrinsics.checkNotNullParameter(mImage, "mImage");
        Intrinsics.checkNotNullParameter(url, "url");
        Resources resources = getResources();
        Intrinsics.checkNotNullExpressionValue(resources, "resources");
        resources.getDimensionPixelSize(R.dimen.__res_0x7f0707b7);
        resources.getDimensionPixelSize(R.dimen.__res_0x7f0707b6);
        int[] adjustWidthAndHeight = AlertDialogHelper.getAdjustWidthAndHeight(mImage.getContext(), true);
        mImage.getContext();
        C496360JRv.LIZIZ(adjustWidthAndHeight[0]);
        mImage.getContext();
        C496360JRv.LIZIZ(adjustWidthAndHeight[0]);
        BdpImageService bdpImageService = (BdpImageService) BdpManager.getInst().getService(BdpImageService.class);
        Context context = mImage.getContext();
        BdpLoadImageOptions bdpLoadImageOptions = new BdpLoadImageOptions(url);
        bdpLoadImageOptions.placeholder(new ColorDrawable(0));
        bdpLoadImageOptions.into(mImage);
        bdpImageService.loadImage(context, bdpLoadImageOptions);
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) throws Resources.NotFoundException {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        View mImage = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.qw2);
        String str = this.picUrl;
        if (str != null) {
            Intrinsics.checkNotNullExpressionValue(mImage, "mImage");
            setPicture((ImageView) mImage, str);
        }
        bindLottieBg(view);
        LottieAnimationView lottieAnimationView = (LottieAnimationView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.qwv);
        String lottieUrl = getLottieUrl();
        if (lottieUrl != null && lottieAnimationView != null) {
            lottieAnimationView.setAnimationFromUrl(lottieUrl);
            lottieAnimationView.playAnimation();
        }
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.qw3);
        if (textView != null) {
            textView.setText(getTitle());
        }
        TextView textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.qwz);
        if (textView2 != null) {
            textView2.setText(getDesc());
        }
        CheckBox checkBox = (CheckBox) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.qww);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.qwx);
        if (this.isShowCheckBox) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(0);
            checkBox.setVisibility(0);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(checkBox, new ACListenerS40S0100000_2(checkBox, 1213));
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.qwy), new ACListenerS16S0200000_2(this, checkBox, 255));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.qw0), new ACListenerS16S0200000_2(this, checkBox, 256));
        C482310Ip0.LJIJ(this.bdpContext, "education");
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        if (Intrinsics.areEqual(HostAppInfoUtil.getHostInfo().getAppId(), "1967")) {
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d249b, viewGroup, false);
        }
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d249a, viewGroup, false);
    }

    public RetrieveGameDialog(BdpAppContext bdpContext, int i, String str, boolean z) {
        Intrinsics.checkNotNullParameter(bdpContext, "bdpContext");
        this.bdpContext = bdpContext;
        this.exitType = i;
        this.picUrl = str;
        this.isShowCheckBox = z;
    }
}
