package com.ss.android.ugc.aweme.setting.ui;

import X.C0HHR;
import X.C1090930eO0;
import X.C2256571DDw;
import X.C2256591DDy;
import X.C817760Vvn;
import X.C857320XdP;
import X.C857350XdS;
import X.InterfaceC2256521DDr;
import Y.ACListenerS33S0200000_20;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.drawable.Animatable;
import android.net.Uri;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.TextView;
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
import com.ss.android.ugc.aweme.pad_api.common.IPadCommonServiceDelegate;
import com.ss.android.ugc.aweme.pad_api.fold.IFoldCommonServiceDelegate;
import com.ss.android.ugc.aweme.setting.ui.SettingFeedPauseModeDialog;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import t.TimonTransmit;

/* loaded from: classes14.dex */
public final class SettingFeedPauseModeDialog extends BottomSheetDialog implements InterfaceC2256521DDr {
    public boolean enableDppPauseEntry;
    public ImageInfo headerImgInfo;
    public final String method;
    public final Function1<Boolean, Unit> onSettingUpdate;
    public DmtSettingSwitch switchView;

    @Override // X.InterfaceC2256521DDr
    public boolean isNeedTopBar() {
        return false;
    }

    public final String getMethod() {
        return this.method;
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
                TimonTransmit.android_view_View_post(viewFindViewById, new Runnable() { // from class: X.08ab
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

    private final void initWidgets() throws Resources.NotFoundException {
        String str;
        Resources resourcesLJ;
        String string;
        Resources resourcesLJ2;
        View viewFindViewById = findViewById(R.id.ehu);
        if (viewFindViewById != null) {
            viewFindViewById.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.transparent));
        }
        Configuration configuration = new Configuration(getContext().getResources().getConfiguration());
        configuration.uiMode = 17;
        Context contextCom_ss_android_ugc_aweme_lancet_ContextCreateLancet_createConfigurationContext = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ContextCreateLancet_createConfigurationContext(getContext(), configuration);
        TextView textView = (TextView) findViewById(R.id.xok);
        String string2 = "";
        if (textView != null) {
            C857320XdP.LIZ.getClass();
            C857350XdS c857350XdS = C857320XdP.LIZLLL;
            if (c857350XdS == null) {
                string = "";
            } else {
                Context context = getContext();
                if (context == null || (resourcesLJ2 = context.getResources()) == null) {
                    resourcesLJ2 = C817760Vvn.LJ();
                }
                string = resourcesLJ2.getString(R.string.__res_0x7f111b7b, c857350XdS.LIZJ);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            }
            textView.setText(string);
        }
        TextView textView2 = (TextView) findViewById(R.id._2kh_res_0x7f0ab9b1);
        if (textView2 != null) {
            C857320XdP.LIZ.getClass();
            C857350XdS c857350XdS2 = C857320XdP.LIZLLL;
            if (c857350XdS2 != null) {
                Context context2 = getContext();
                if (context2 == null || (resourcesLJ = context2.getResources()) == null) {
                    resourcesLJ = C817760Vvn.LJ();
                }
                string2 = resourcesLJ.getString(R.string.__res_0x7f111b7a, c857350XdS2.LIZJ);
                Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            }
            textView2.setText(string2);
        }
        SmartImageView smartImageView = (SmartImageView) findViewById(R.id.nid);
        if (smartImageView != null) {
            C857320XdP.LIZ.getClass();
            C857350XdS c857350XdS3 = C857320XdP.LIZLLL;
            if (c857350XdS3 != null && (str = c857350XdS3.LJ) != null) {
                LightenImageRequestBuilder lightenImageRequestBuilderLIZJ = Lighten.LIZJ(Uri.parse(str));
                lightenImageRequestBuilderLIZJ.with(getContext());
                lightenImageRequestBuilderLIZJ.into(smartImageView);
                lightenImageRequestBuilderLIZJ.display(new ImageDisplayListener() { // from class: X.08bm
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
                        SettingFeedPauseModeDialog settingFeedPauseModeDialog = this.LIZIZ;
                        settingFeedPauseModeDialog.headerImgInfo = imageInfo;
                        settingFeedPauseModeDialog.updateHeaderImg();
                    }
                });
            }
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
            setContentDescription(dmtSettingSwitch);
        }
        View viewFindViewById2 = findViewById(R.id._3_m_res_0x7f0ac421);
        if (viewFindViewById2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindViewById2, new ACListenerS33S0200000_20(this, viewFindViewById2, 80));
        }
    }

    @Override // X.InterfaceC2256511DDq
    public int getPadAdaptMaxHeight(AvailableWindowSize currentPageSize) {
        Intrinsics.checkNotNullParameter(currentPageSize, "currentPageSize");
        return -1;
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialog, androidx.appcompat.app.AppCompatDialog, android.app.Dialog
    public void onCreate(Bundle bundle) throws Resources.NotFoundException {
        super.onCreate(bundle);
        setContentView(R.layout.__res_0x7f0d32a4);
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

    public final void setContentDescription(DmtSettingSwitch dmtSettingSwitch) {
        String string;
        if (dmtSettingSwitch == null) {
            return;
        }
        try {
            if (!C0HHR.LIZIZ(dmtSettingSwitch.getContext())) {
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
            dmtSettingSwitch.setContentDescription(string2);
            if (dmtSettingSwitch.isAccessibilityFocused()) {
                dmtSettingSwitch.announceForAccessibility(string2);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.set.ui.SettingFeedPauseModeDialog", "secon2des3", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public SettingFeedPauseModeDialog(Context context, String method, Function1<? super Boolean, Unit> function1) {
        super(context, C2256571DDw.LIZIZ.LJIIIIZZ(R.style.__res_0x7f120ccc, true));
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(method, "method");
        this.method = method;
        this.onSettingUpdate = function1;
        C857320XdP.LIZ.getClass();
        this.enableDppPauseEntry = C857320XdP.LIZIZ();
    }
}
