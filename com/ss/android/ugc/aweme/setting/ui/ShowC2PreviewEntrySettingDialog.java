package com.ss.android.ugc.aweme.setting.ui;

import X.C0QX3;
import X.C1090930eO0;
import X.C1517805q9;
import X.C2256571DDw;
import X.C2256591DDy;
import X.InterfaceC2256521DDr;
import Y.ACListenerS16S0200000_2;
import Y.ACListenerS40S0100000_2;
import Y.ADListenerS696S0100000_2;
import android.content.Context;
import android.content.res.Configuration;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.dux.window.bean.AvailableWindowSize;
import com.bytedance.ies.dmt.ui.common.views.CommonItemView;
import com.bytedance.ies.dmt.ui.widget.setting.checkable.DmtSettingSwitch;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.c2recommend.experiment.C2FeedSwitchPreviewEntry;
import com.ss.android.ugc.aweme.setting.services.C2PreviewSettingImpl;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes23.dex */
public final class ShowC2PreviewEntrySettingDialog extends BottomSheetDialog implements InterfaceC2256521DDr {
    public boolean enableShowC2PreviewEntry;
    public final Function1<Boolean, Unit> onSettingUpdate;
    public final boolean showSubTitle;
    public DmtSettingSwitch switchView;

    @Override // X.InterfaceC2256521DDr
    public boolean isNeedTopBar() {
        return true;
    }

    public final Function1<Boolean, Unit> getOnSettingUpdate() {
        return this.onSettingUpdate;
    }

    public final boolean getShowSubTitle() {
        return this.showSubTitle;
    }

    @Override // X.InterfaceC2256481DDn
    public void executePadAdaptOperation() {
        View viewFindViewById = findViewById(R.id._01h_res_0x7f0aafcd);
        if (viewFindViewById != null) {
            viewFindViewById.setVisibility(8);
        }
    }

    @Override // X.InterfaceC2256481DDn
    public C2256591DDy getPadAdaptDialogConfig() {
        return new C2256591DDy(0, true, null, null, false, false, false, false, false, false, 4093);
    }

    private final void initWidgets() {
        ImageView imageView;
        View viewFindViewById = findViewById(R.id.ehu);
        if (viewFindViewById != null) {
            viewFindViewById.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.transparent));
        }
        View viewFindViewById2 = findViewById(R.id.dxk);
        if (viewFindViewById2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindViewById2, new ACListenerS40S0100000_2(this, 3821));
        }
        Configuration configuration = new Configuration(getContext().getResources().getConfiguration());
        configuration.uiMode = 17;
        Context contextCom_ss_android_ugc_aweme_lancet_ContextCreateLancet_createConfigurationContext = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ContextCreateLancet_createConfigurationContext(getContext(), configuration);
        if (C2FeedSwitchPreviewEntry.LIZIZ() && C1517805q9.LIZ() && (imageView = (ImageView) findViewById(R.id.nid)) != null) {
            imageView.setImageResource(R.drawable.__res_0x7f08578c);
        }
        FrameLayout frameLayout = (FrameLayout) findViewById(R.id.i6y);
        if (frameLayout != null) {
            DmtSettingSwitch dmtSettingSwitch = new DmtSettingSwitch(contextCom_ss_android_ugc_aweme_lancet_ContextCreateLancet_createConfigurationContext, null);
            this.switchView = dmtSettingSwitch;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(dmtSettingSwitch, new LinearLayout.LayoutParams((int) UIUtils.dip2Px(contextCom_ss_android_ugc_aweme_lancet_ContextCreateLancet_createConfigurationContext, 36.0f), -2));
            DmtSettingSwitch dmtSettingSwitch2 = this.switchView;
            if (dmtSettingSwitch2 != null) {
                dmtSettingSwitch2.setTrackRadius((int) UIUtils.dip2Px(contextCom_ss_android_ugc_aweme_lancet_ContextCreateLancet_createConfigurationContext, 42.0f));
            }
            DmtSettingSwitch dmtSettingSwitch3 = this.switchView;
            if (dmtSettingSwitch3 != null) {
                dmtSettingSwitch3.setEnableTouch(false);
            }
            DmtSettingSwitch dmtSettingSwitch4 = this.switchView;
            if (dmtSettingSwitch4 != null) {
                dmtSettingSwitch4.setTrackPadding((int) UIUtils.dip2Px(contextCom_ss_android_ugc_aweme_lancet_ContextCreateLancet_createConfigurationContext, 3.0f));
            }
            DmtSettingSwitch dmtSettingSwitch5 = this.switchView;
            if (dmtSettingSwitch5 != null) {
                dmtSettingSwitch5.setThumbDrawable(contextCom_ss_android_ugc_aweme_lancet_ContextCreateLancet_createConfigurationContext.getResources().getDrawable(R.drawable.__res_0x7f087c17));
            }
            DmtSettingSwitch dmtSettingSwitch6 = this.switchView;
            if (dmtSettingSwitch6 != null) {
                dmtSettingSwitch6.setTrackTintList(CommonItemView.LJ(contextCom_ss_android_ugc_aweme_lancet_ContextCreateLancet_createConfigurationContext));
            }
            ViewGroup viewGroup = (ViewGroup) findViewById(R.id.pql);
            if (viewGroup != null) {
                viewGroup.addView(this.switchView);
            }
            DmtSettingSwitch dmtSettingSwitch7 = this.switchView;
            if (dmtSettingSwitch7 != null) {
                dmtSettingSwitch7.setChecked(this.enableShowC2PreviewEntry);
            }
            setContentDescription(frameLayout, this.switchView);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(frameLayout, new ACListenerS16S0200000_2(this, frameLayout, 1017));
        }
        View viewFindViewById3 = findViewById(R.id.yb6);
        if (viewFindViewById3 != null) {
            ViewExtensionsKt.LJIIJJI(viewFindViewById3, this.showSubTitle);
        }
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_setOnDismissListener_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_setOnDismissListener(this, new ADListenerS696S0100000_2(this, 16));
    }

    @Override // X.InterfaceC2256511DDq
    public int getPadAdaptMaxHeight(AvailableWindowSize currentPageSize) {
        Intrinsics.checkNotNullParameter(currentPageSize, "currentPageSize");
        return -1;
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialog, androidx.appcompat.app.AppCompatDialog, android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.__res_0x7f0d329c);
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.set.ui.ShowC2PreviewEntrySettingDialog", "secon2des3", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ShowC2PreviewEntrySettingDialog(Context context, boolean z, Function1<? super Boolean, Unit> function1) {
        super(context, C2256571DDw.LIZIZ.LJIIIIZZ(R.style.__res_0x7f120ccc, true));
        Intrinsics.checkNotNullParameter(context, "context");
        this.showSubTitle = z;
        this.onSettingUpdate = function1;
        this.enableShowC2PreviewEntry = C2PreviewSettingImpl.LJ().isOpen();
    }
}
