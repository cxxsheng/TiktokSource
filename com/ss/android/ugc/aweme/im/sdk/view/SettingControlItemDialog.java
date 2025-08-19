package com.ss.android.ugc.aweme.im.sdk.view;

import X.C0FEA;
import X.C1849750y7u;
import X.C1DEC;
import X.C1DED;
import Y.ACListenerS40S0100000_2;
import Y.ACListenerS41S0100000_3;
import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import com.GlobalProxyLancet;
import com.aweme.im.platform.host.model.pad.IMPadComponent;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.timon.scenecontext.util.SceneContextHookUtil;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.pad_api.common.custom_view.dialog.PadBubbleDialogAnchorConfig;
import java.util.HashMap;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS867S0100000_36;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class SettingControlItemDialog extends BottomSheetDialog implements IMPadComponent {
    public final Lazy cancelBtnLine$delegate;
    public final int curItemValue;
    public Function0<Unit> dismissListener;
    public final boolean forceLight;
    public Object handle;
    public final Lazy headView$delegate;
    public boolean isNeedCancelButton;
    public boolean isNewStyle;
    public final Lazy itemContainer$delegate;
    public List<C1849750y7u> itemData;
    public HashMap<Integer, View> map;
    public final Lazy settingDialogCancelButton$delegate;
    public final int theme;
    public String title;

    public static void android_view_View_fork_by_sceneContext_setId(View view, int i) {
        view.setId(i);
        SceneContextHookUtil.setViewInvokePoint(view, "com.ss.android.ugc.aweme.im.sdk.view.SettingControlItemDialog.initItemView()");
    }

    @Override // com.aweme.im.platform.host.model.pad.IMPadComponent
    public void executePadAdaptOperation() {
    }

    @Override // com.aweme.im.platform.host.model.pad.IMPadComponent
    public float getPadAdaptContentPaddingTop() {
        return 6.0f;
    }

    @Override // com.aweme.im.platform.host.model.pad.IMPadComponent
    public int getPadAdaptMaxHeight(float f, float f2) {
        return -1;
    }

    @Override // com.aweme.im.platform.host.model.pad.IMPadComponent
    public PadBubbleDialogAnchorConfig getPadBubbleAnchorConfig() {
        return null;
    }

    @Override // com.aweme.im.platform.host.model.pad.IMPadComponent
    public SettingControlItemDialog getPointer() {
        return this;
    }

    @Override // com.aweme.im.platform.host.model.pad.IMPadComponent
    public boolean isNeedTopBar() {
        return true;
    }

    @Override // com.aweme.im.platform.host.model.pad.IMPadComponent
    public Object getHandle() {
        return this.handle;
    }

    public final int getTheme() {
        return this.theme;
    }

    public final boolean isNeedCancelButton() {
        return this.isNeedCancelButton;
    }

    public final boolean isNewStyle() {
        return this.isNewStyle;
    }

    @Override // com.aweme.im.platform.host.model.pad.IMPadComponent
    public IMPadComponent.Type type() {
        return IMPadComponent.Type.IPadInnerCloseDialogAdapter;
    }

    @Override // com.aweme.im.platform.host.model.pad.IMPadComponent
    public /* bridge */ /* synthetic */ Object getPointer() {
        getPointer();
        return this;
    }

    private final View getCancelBtnLine() {
        return (View) this.cancelBtnLine$delegate.getValue();
    }

    private final DmtTextView getHeadView() {
        return (DmtTextView) this.headView$delegate.getValue();
    }

    private final LinearLayout getItemContainer() {
        return (LinearLayout) this.itemContainer$delegate.getValue();
    }

    private final DmtTextView getSettingDialogCancelButton() {
        return (DmtTextView) this.settingDialogCancelButton$delegate.getValue();
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialog, androidx.appcompat.app.AppCompatDialog, android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        super.dismiss();
        Function0<Unit> function0 = this.dismissListener;
        if (function0 != null) {
            function0.invoke();
        }
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        PlatformAbility.LIZIZ.getPad().LJIILL(this);
    }

    private final void initHeader() {
        if (!TextUtils.isEmpty(this.title)) {
            getHeadView().setText(this.title);
        }
    }

    @Override // com.aweme.im.platform.host.model.pad.IMPadComponent
    public C1DEC getPadAdaptDialogConfig() {
        return new C1DEC(0, new C1DED(0.0f, 0.0f, 0.0f, 10.0f), false, 1019);
    }

    private final void initCancelBtn() {
        int i;
        DmtTextView settingDialogCancelButton = getSettingDialogCancelButton();
        int i2 = 0;
        if (this.isNeedCancelButton) {
            i = 0;
        } else {
            i = 8;
        }
        settingDialogCancelButton.setVisibility(i);
        View cancelBtnLine = getCancelBtnLine();
        if (!this.isNeedCancelButton) {
            i2 = 8;
        }
        cancelBtnLine.setVisibility(i2);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(getSettingDialogCancelButton(), new ACListenerS40S0100000_2(this, 2924));
    }

    private final void resetCheckState() {
        for (View view : this.map.values()) {
            Intrinsics.checkNotNullExpressionValue(view, "next(...)");
            ((ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.mdz)).setImageResource(0);
        }
    }

    private final void initDialogStyle() {
        int screenHeight = UIUtils.getScreenHeight(getContext()) - UIUtils.getStatusBarHeight(getContext());
        Window window = getWindow();
        if (window != null) {
            if (screenHeight == 0) {
                screenHeight = -1;
            }
            window.setLayout(-1, screenHeight);
            if (this.isNewStyle) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setNavigationBarColor(window, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#F3F3F4"));
            }
            window.setGravity(80);
            WindowManager.LayoutParams attributes = window.getAttributes();
            attributes.gravity = 80;
            window.setAttributes(attributes);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById(window, R.id.ehu).setBackgroundDrawable(new ColorDrawable(0));
            View viewFindViewById = findViewById(R.id.ehu);
            if (viewFindViewById != null) {
                viewFindViewById.setImportantForAccessibility(1);
                viewFindViewById.setClickable(true);
                viewFindViewById.setFocusable(true);
            }
            View viewFindViewById2 = findViewById(R.id.v9__res_0x7f0a9185);
            if (viewFindViewById2 != null) {
                viewFindViewById2.setContentDescription("返回");
                viewFindViewById2.setImportantForAccessibility(1);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindViewById2, new ACListenerS40S0100000_2(this, 2925));
            }
        }
        if (this.forceLight) {
            View viewFindViewById3 = findViewById(R.id.root_view);
            if (viewFindViewById3 != null) {
                viewFindViewById3.setBackground(ContextCompat.getDrawable(getContext(), R.drawable.im_bg_fff3f3f4_tlr_20dp_trr_20dp));
            }
            TextView textView = (TextView) findViewById(R.id.head_view);
            if (textView != null) {
                textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.TextReverse3));
            }
            View viewFindViewById4 = findViewById(R.id.v4m);
            if (viewFindViewById4 != null) {
                viewFindViewById4.setBackground(ContextCompat.getDrawable(getContext(), R.drawable.im_bg_33161823_corners_2dp));
            }
            View viewFindViewById5 = findViewById(R.id.vcg);
            if (viewFindViewById5 != null) {
                viewFindViewById5.setBackgroundResource(R.color.BGReverse);
            }
            getItemContainer().setDividerDrawable(ContextCompat.getDrawable(getContext(), R.drawable.im_unify_setting_dialog_divider_light));
        }
    }

    private final void initItemView() {
        String strLIZ;
        getItemContainer().setClipToOutline(true);
        for (C1849750y7u c1849750y7u : this.itemData) {
            View viewInflate = LayoutInflater.from(getContext()).inflate(R.layout.__res_0x7f0d1ca0, (ViewGroup) null);
            Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
            c1849750y7u.getClass();
            android_view_View_fork_by_sceneContext_setId(viewInflate, View.generateViewId());
            getItemContainer().addView(viewInflate);
            this.map.put(Integer.valueOf(c1849750y7u.LIZIZ), viewInflate);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewInflate, new ACListenerS41S0100000_3(c1849750y7u, 358));
            TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.v02);
            if (TextUtils.isEmpty(c1849750y7u.LIZ)) {
                textView.setVisibility(8);
            } else {
                textView.setVisibility(0);
                textView.setText(c1849750y7u.LIZ);
            }
            if (this.forceLight) {
                textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(textView.getContext(), R.color.TextReverse));
            }
            int i = c1849750y7u.LIZJ;
            if (i != -1) {
                textView.setTextColor(i);
            }
            if (this.curItemValue == c1849750y7u.LIZIZ) {
                ((ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.mdz)).setImageResource(R.drawable.__res_0x7f081856);
            }
            String str = c1849750y7u.LIZ;
            if (this.curItemValue == c1849750y7u.LIZIZ) {
                strLIZ = C0FEA.LIZ(R.string.__res_0x7f114ca2);
            } else {
                strLIZ = "";
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append(str);
            sb.append(strLIZ);
            sb.append(C0FEA.LIZ(R.string.__res_0x7f114c97));
            viewInflate.setContentDescription(StringBuilderCache.release(sb));
        }
    }

    @Override // com.aweme.im.platform.host.model.pad.IMPadComponent
    public void setHandle(Object obj) {
        this.handle = obj;
    }

    public final void setNeedCancelButton(boolean z) {
        this.isNeedCancelButton = z;
    }

    public final void setNewStyle(boolean z) {
        this.isNewStyle = z;
    }

    public final void setItemContainerVisibility(int i) {
        getItemContainer().setVisibility(i);
    }

    public final void setOnDismissListener(Function0<Unit> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.dismissListener = callback;
    }

    private final void setChecked(View view) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.mdz);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        resetCheckState();
        ((ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById).setImageResource(R.drawable.__res_0x7f082b8f);
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialog, androidx.appcompat.app.AppCompatDialog, android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.__res_0x7f0d1ca1);
        initDialogStyle();
        initHeader();
        initItemView();
        initCancelBtn();
        PlatformAbility.LIZIZ.getPad().LJIIL(this);
    }

    public final void updateCheckState(int i) {
        View view = this.map.get(Integer.valueOf(i));
        if (view == null) {
            return;
        }
        setChecked(view);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SettingControlItemDialog(Context context, int i, List<C1849750y7u> itemData, String str, boolean z, int i2) {
        super(context, PlatformAbility.LIZIZ.getPad().LJIIIIZZ(i2, true));
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(itemData, "itemData");
        this.curItemValue = i;
        this.itemData = itemData;
        this.title = str;
        this.forceLight = z;
        this.theme = i2;
        this.itemContainer$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS867S0100000_36(this, 759));
        this.headView$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS867S0100000_36(this, 758));
        this.settingDialogCancelButton$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS867S0100000_36(this, 760));
        this.cancelBtnLine$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS867S0100000_36(this, 757));
        this.isNeedCancelButton = true;
        this.map = new HashMap<>();
    }
}
