package com.ss.android.ugc.aweme.setting.ui;

import X.C0QX3;
import X.C1090930eO0;
import X.C2256571DDw;
import X.C2256591DDy;
import X.InterfaceC2256521DDr;
import Y.ACListenerS32S0200000_19;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.drawable.Animatable;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.window.bean.AvailableWindowSize;
import com.bytedance.ies.dmt.ui.common.views.CommonItemView;
import com.bytedance.ies.dmt.ui.widget.setting.checkable.DmtSettingSwitch;
import com.bytedance.lighten.core.ImageInfo;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.listener.ImageDisplayListener;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.detail_page_panel.pause.ab.DetailPagePauseConfig;
import com.ss.android.ugc.aweme.pad_api.common.IPadCommonServiceDelegate;
import com.ss.android.ugc.aweme.pad_api.fold.IFoldCommonServiceDelegate;
import com.ss.android.ugc.aweme.setting.services.DppPauseSettingImpl;
import com.ss.android.ugc.aweme.setting.ui.SettingDppPauseDialog;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import t.TimonTransmit;

/* loaded from: classes14.dex */
public final class SettingDppPauseDialog extends BottomSheetDialog implements InterfaceC2256521DDr {
    public boolean enableDppPauseEntry;
    public ImageInfo headerImgInfo;
    public final Function1<Boolean, Unit> onSettingUpdate;
    public DmtSettingSwitch switchView;

    @Override // X.InterfaceC2256521DDr
    public boolean isNeedTopBar() {
        return false;
    }

    public final Function1<Boolean, Unit> getOnSettingUpdate() {
        return this.onSettingUpdate;
    }

    @Override // X.InterfaceC2256481DDn
    public C2256591DDy getPadAdaptDialogConfig() {
        return new C2256591DDy(0, true, null, null, false, false, false, false, false, false, 4093);
    }

    @Override // X.InterfaceC2256481DDn
    public void executePadAdaptOperation() {
        View viewFindViewById = findViewById(R.id._37b_res_0x7f0ac39d);
        if (viewFindViewById != null) {
            IFoldCommonServiceDelegate iFoldCommonServiceDelegate = IFoldCommonServiceDelegate.INSTANCE;
            if ((iFoldCommonServiceDelegate.isFoldDevice() && iFoldCommonServiceDelegate.getFoldStatus() == 3) || IPadCommonServiceDelegate.INSTANCE.isPad()) {
                viewFindViewById.setVisibility(4);
            }
        }
        updateHeaderImg();
    }

    public final void updateHeaderImg() {
        final View viewFindViewById;
        final SmartImageView smartImageView;
        ImageInfo imageInfo = this.headerImgInfo;
        if (imageInfo != null) {
            Intrinsics.checkNotNull(imageInfo);
            if (imageInfo.getHeight() > 0 && (viewFindViewById = findViewById(R.id.xyq)) != null && (smartImageView = (SmartImageView) findViewById(R.id.nid)) != null) {
                TimonTransmit.android_view_View_post(viewFindViewById, new Runnable() { // from class: X.08bl
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        int width = viewFindViewById.getWidth() - MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 100, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                        ImageInfo imageInfo2 = this.headerImgInfo;
                        Intrinsics.checkNotNull(imageInfo2);
                        float width2 = imageInfo2.getWidth();
                        Intrinsics.checkNotNull(this.headerImgInfo);
                        float height = width / (width2 / r0.getHeight());
                        ViewGroup.LayoutParams layoutParams = smartImageView.getLayoutParams();
                        layoutParams.width = width;
                        layoutParams.height = (int) height;
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(smartImageView, layoutParams);
                    }
                });
            }
        }
    }

    private final void initWidgets() {
        String strLJFF;
        View viewFindViewById = findViewById(R.id.ehu);
        if (viewFindViewById != null) {
            viewFindViewById.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.transparent));
        }
        Configuration configuration = new Configuration(getContext().getResources().getConfiguration());
        configuration.uiMode = 17;
        Context contextCom_ss_android_ugc_aweme_lancet_ContextCreateLancet_createConfigurationContext = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ContextCreateLancet_createConfigurationContext(getContext(), configuration);
        SmartImageView smartImageView = (SmartImageView) findViewById(R.id.nid);
        if (smartImageView != null && (strLJFF = DetailPagePauseConfig.LIZJ().LJFF()) != null) {
            LightenImageRequestBuilder lightenImageRequestBuilderLIZJ = Lighten.LIZJ(Uri.parse(strLJFF));
            lightenImageRequestBuilderLIZJ.with(getContext());
            lightenImageRequestBuilderLIZJ.into(smartImageView);
            lightenImageRequestBuilderLIZJ.display(new ImageDisplayListener() { // from class: X.0XdR
                @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
                public final void onFailed(Uri uri, View view, Throwable th) {
                }

                @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
                public final void onIntermediateImageFailed(Uri uri, Throwable th) {
                }

                @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
                public final void onIntermediateImageSet(Uri uri, ImageInfo imageInfo) {
                }

                @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
                public final void onRelease(Uri uri) {
                }

                @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
                public final void onStart(Uri uri, View view) {
                }

                @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
                public final void onComplete(Uri uri, View view, ImageInfo imageInfo, Animatable animatable) {
                    SettingDppPauseDialog settingDppPauseDialog = this.LIZIZ;
                    settingDppPauseDialog.headerImgInfo = imageInfo;
                    settingDppPauseDialog.updateHeaderImg();
                }
            });
        }
        DmtSettingSwitch dmtSettingSwitch = (DmtSettingSwitch) findViewById(R.id._38x_res_0x7f0ac3dc);
        if (dmtSettingSwitch != null) {
            this.switchView = dmtSettingSwitch;
            ViewGroup.LayoutParams layoutParams = dmtSettingSwitch.getLayoutParams();
            layoutParams.width = (int) UIUtils.dip2Px(contextCom_ss_android_ugc_aweme_lancet_ContextCreateLancet_createConfigurationContext, 36.0f);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(dmtSettingSwitch, layoutParams);
            dmtSettingSwitch.setTrackRadius((int) UIUtils.dip2Px(contextCom_ss_android_ugc_aweme_lancet_ContextCreateLancet_createConfigurationContext, 42.0f));
            dmtSettingSwitch.setEnableTouch(false);
            dmtSettingSwitch.setTrackPadding((int) UIUtils.dip2Px(contextCom_ss_android_ugc_aweme_lancet_ContextCreateLancet_createConfigurationContext, 3.0f));
            dmtSettingSwitch.setThumbDrawable(contextCom_ss_android_ugc_aweme_lancet_ContextCreateLancet_createConfigurationContext.getResources().getDrawable(R.drawable.__res_0x7f087c17));
            dmtSettingSwitch.setTrackTintList(CommonItemView.LJ(contextCom_ss_android_ugc_aweme_lancet_ContextCreateLancet_createConfigurationContext));
            dmtSettingSwitch.setChecked(this.enableDppPauseEntry);
        }
        View viewFindViewById2 = findViewById(R.id._3_m_res_0x7f0ac421);
        if (viewFindViewById2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindViewById2, new ACListenerS32S0200000_19(viewFindViewById2, this, 47));
        }
    }

    @Override // X.InterfaceC2256511DDq
    public int getPadAdaptMaxHeight(AvailableWindowSize currentPageSize) {
        Intrinsics.checkNotNullParameter(currentPageSize, "currentPageSize");
        return -1;
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialog, androidx.appcompat.app.AppCompatDialog, android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.__res_0x7f0d32a2);
        View viewFindViewById = findViewById(R.id.ehu);
        if (viewFindViewById != null) {
            viewFindViewById.setBackgroundColor(0);
        }
        Window window = getWindow();
        if (window != null) {
            C1090930eO0.LIZ(window, -1);
        }
        initWidgets();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public SettingDppPauseDialog(Context context, Function1<? super Boolean, Unit> function1) {
        super(context, C2256571DDw.LIZIZ.LJIIIIZZ(R.style.__res_0x7f120ccc, true));
        Intrinsics.checkNotNullParameter(context, "context");
        this.onSettingUpdate = function1;
        this.enableDppPauseEntry = DppPauseSettingImpl.LIZIZ().isOpen();
    }

    public final void setContentDescription(View view, DmtSettingSwitch dmtSettingSwitch) {
        String string;
        if (dmtSettingSwitch == null) {
            return;
        }
        try {
            if (!C0QX3.LIZ(dmtSettingSwitch.getContext())) {
                return;
            }
            StringBuilder sb = new StringBuilder();
            if (dmtSettingSwitch.getVisibility() == 0) {
                if (dmtSettingSwitch.isChecked()) {
                    string = getContext().getString(R.string.__res_0x7f111ef5);
                } else {
                    string = getContext().getString(R.string.__res_0x7f111ef4);
                }
                sb.append(string);
                sb.append(getContext().getString(R.string.__res_0x7f111ef7));
            }
            String string2 = sb.toString();
            Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
            view.setContentDescription(string2);
            if (view.isAccessibilityFocused()) {
                if (Build.VERSION.SDK_INT >= 28) {
                    view.setAccessibilityPaneTitle(string2);
                } else {
                    view.announceForAccessibility(string2);
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.set.ui.SettingDppPauseDialog", "secon2des3", "java/lang/Exception", ProfileManager.VERSION);
        }
    }
}
