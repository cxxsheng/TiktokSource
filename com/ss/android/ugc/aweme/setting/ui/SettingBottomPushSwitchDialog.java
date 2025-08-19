package com.ss.android.ugc.aweme.setting.ui;

import X.C05KV;
import X.C1DE0;
import X.C2256591DDy;
import X.InterfaceC2256481DDn;
import Y.ACListenerS40S0100000_2;
import android.app.Activity;
import android.content.res.ColorStateList;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.dmt.ui.widget.setting.checkable.DmtSettingSwitch;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.timon.scenecontext.util.SceneContextHookUtil;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.pad_impl.common.custom_view.PadCustomViewServiceImpl;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS833S0100000_2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes23.dex */
public final class SettingBottomPushSwitchDialog extends BottomSheetDialog implements InterfaceC2256481DDn {
    public final Activity activity;
    public final List<C05KV> customData;
    public boolean isNeedCancelButton;
    public final boolean isSwitchOn;
    public final List<C05KV> itemData;
    public final Lazy mItemContainer$delegate;
    public final List<View> mList;

    public static void android_view_View_fork_by_sceneContext_setId(View view, int i) {
        view.setId(i);
        SceneContextHookUtil.setViewInvokePoint(view, "com.ss.android.ugc.aweme.setting.ui.SettingBottomPushSwitchDialog.initItemView()");
    }

    @Override // X.InterfaceC2256481DDn
    public void executePadAdaptOperation() {
    }

    public final Activity getActivity() {
        return this.activity;
    }

    public final boolean isNeedCancelButton() {
        return this.isNeedCancelButton;
    }

    public final boolean isSwitchOn() {
        return this.isSwitchOn;
    }

    private final ViewGroup getMItemContainer() {
        return (ViewGroup) this.mItemContainer$delegate.getValue();
    }

    @Override // X.InterfaceC2256481DDn
    public C2256591DDy getPadAdaptDialogConfig() {
        return new C2256591DDy(R.color.__res_0x7f06011f, false, new C1DE0(2.0f, 2.0f, 2.0f, 0.0f), null, false, false, false, false, false, false, 4090);
    }

    private final void initCancelBtn() {
        int i;
        ImageView imageView = (ImageView) findViewById(R.id.cya);
        if (this.isNeedCancelButton) {
            i = 0;
        } else {
            i = 8;
        }
        imageView.setVisibility(i);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(findViewById(R.id.cya), new ACListenerS40S0100000_2(this, 3808));
    }

    private final void initCustomItemView() {
        for (C05KV c05kv : this.customData) {
            View viewInflate = LayoutInflater.from(this.activity).inflate(R.layout.__res_0x7f0d3297, (ViewGroup) null);
            Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
            android_view_View_fork_by_sceneContext_setId(viewInflate, c05kv.LIZIZ);
            String str = c05kv.LJ;
            if (str != null && str.length() != 0 && str != null) {
                viewInflate.setTag(str);
            }
            getMItemContainer().addView(viewInflate);
            onAddView(viewInflate);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewInflate, c05kv.LIZLLL);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.dhk).setVisibility(0);
            ((ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.dhi)).setVisibility(0);
            ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.dhj)).setText(c05kv.LIZ);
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
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindViewById2, new ACListenerS40S0100000_2(this, 3809));
            }
        }
    }

    private final void initItemView() {
        for (C05KV c05kv : this.itemData) {
            View viewInflate = LayoutInflater.from(this.activity).inflate(R.layout.__res_0x7f0d3298, (ViewGroup) null);
            Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
            android_view_View_fork_by_sceneContext_setId(viewInflate, c05kv.LIZIZ);
            String str = c05kv.LJ;
            if (str != null && str.length() != 0) {
                viewInflate.setTag(str);
            }
            getMItemContainer().addView(viewInflate);
            onAddView(viewInflate);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewInflate, c05kv.LIZLLL);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.zpn).setVisibility(0);
            ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.zpn)).setText(c05kv.LIZ);
            DmtSettingSwitch dmtSettingSwitch = (DmtSettingSwitch) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.zpl);
            dmtSettingSwitch.setVisibility(0);
            dmtSettingSwitch.setEnableTouch(false);
            dmtSettingSwitch.setChecked(c05kv.LIZJ);
            String str2 = c05kv.LJFF;
            if (str2 != null && str2.length() != 0 && str2 != null) {
                TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.zok);
                textView.setVisibility(0);
                textView.setText(str2);
            }
            buildContentDescription(viewInflate);
        }
    }

    public final void setNeedCancelButton(boolean z) {
        this.isNeedCancelButton = z;
    }

    private final void onAddView(View view) {
        this.mList.add(view);
    }

    public final boolean isChecked(View itemView) {
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.zpl);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        return ((DmtSettingSwitch) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById).isChecked();
    }

    public final boolean isEnableSwitched(View itemView) {
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.zpl);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.isEnabled();
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialog, androidx.appcompat.app.AppCompatDialog, android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.__res_0x7f0d3299);
        initDialogStyle();
        initItemView();
        initCustomItemView();
        initCancelBtn();
    }

    public final <T extends View> T findItemViewByTag(String itemTag) {
        Object next;
        Intrinsics.checkNotNullParameter(itemTag, "itemTag");
        Iterator<T> it = this.mList.iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                View view = (View) next;
                if (view.getTag() != null && Intrinsics.areEqual(view.getTag(), itemTag)) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        return (T) next;
    }

    public final boolean setSwitched(View itemView) {
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.zpl);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        DmtSettingSwitch dmtSettingSwitch = (DmtSettingSwitch) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        dmtSettingSwitch.setChecked(!dmtSettingSwitch.isChecked());
        buildContentDescription(itemView);
        return dmtSettingSwitch.isChecked();
    }

    private final void buildContentDescription(View view) {
        String string;
        String string2;
        CharSequence text;
        DmtTextView dmtTextView = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.zpn);
        if (dmtTextView == null || (text = dmtTextView.getText()) == null || (string = text.toString()) == null) {
            string = "";
        }
        DmtSettingSwitch dmtSettingSwitch = (DmtSettingSwitch) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.zpl);
        if (dmtSettingSwitch != null && dmtSettingSwitch.isChecked()) {
            string2 = getContext().getString(R.string.__res_0x7f111ef5);
        } else {
            string2 = getContext().getString(R.string.__res_0x7f111ef4);
        }
        Intrinsics.checkNotNull(string2);
        String string3 = getContext().getString(R.string.__res_0x7f111ef7);
        Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(string);
        sb.append(string2);
        sb.append(string3);
        view.setContentDescription(StringBuilderCache.release(sb));
    }

    public final void setChecked(View itemView, boolean z) {
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.zpl);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        ((DmtSettingSwitch) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById).setChecked(z);
        buildContentDescription(itemView);
    }

    public final void updateCustomDescTitle(View itemView, int i) {
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.dhh);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        ((TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById).setText(i);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SettingBottomPushSwitchDialog(Activity activity, List<C05KV> itemData) {
        this(activity, true, itemData, new ArrayList());
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(itemData, "itemData");
    }

    public final void setSwitchedAndTextEnable(View itemView, boolean z) {
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.zpl);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        DmtSettingSwitch dmtSettingSwitch = (DmtSettingSwitch) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.zpn);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        DmtTextView dmtTextView = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        dmtSettingSwitch.setEnabled(z);
        if (!z) {
            dmtTextView.setAlpha(0.36f);
            dmtSettingSwitch.setThumbDrawable(ContextCompat.getDrawable(itemView.getContext(), R.drawable.__res_0x7f0873fa));
            dmtSettingSwitch.setTrackTintList(ColorStateList.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(itemView.getContext(), R.color.__res_0x7f062489)));
        } else {
            dmtSettingSwitch.setThumbDrawable(ContextCompat.getDrawable(itemView.getContext(), R.drawable.__res_0x7f087c17));
            dmtSettingSwitch.setTrackTintList(ContextCompat.getColorStateList(itemView.getContext(), R.color.__res_0x7f060716));
            dmtTextView.setAlpha(1.0f);
        }
    }

    public final void setSwitchedEnable(View itemView, boolean z) {
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.zpl);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        DmtSettingSwitch dmtSettingSwitch = (DmtSettingSwitch) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        dmtSettingSwitch.setEnabled(z);
        if (!z) {
            dmtSettingSwitch.setThumbDrawable(ContextCompat.getDrawable(itemView.getContext(), R.drawable.__res_0x7f0873fa));
            dmtSettingSwitch.setTrackTintList(ColorStateList.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(itemView.getContext(), R.color.__res_0x7f062489)));
        } else {
            dmtSettingSwitch.setThumbDrawable(ContextCompat.getDrawable(itemView.getContext(), R.drawable.__res_0x7f087c17));
            dmtSettingSwitch.setTrackTintList(ContextCompat.getColorStateList(itemView.getContext(), R.color.__res_0x7f060716));
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SettingBottomPushSwitchDialog(Activity activity, boolean z, List<C05KV> itemData) {
        this(activity, z, itemData, new ArrayList());
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(itemData, "itemData");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SettingBottomPushSwitchDialog(Activity activity, boolean z, List<C05KV> itemData, List<C05KV> customData) {
        super(activity, PadCustomViewServiceImpl.LIZIZ().LJIIIIZZ(R.style.__res_0x7f120ab5, true));
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(itemData, "itemData");
        Intrinsics.checkNotNullParameter(customData, "customData");
        this.activity = activity;
        this.isSwitchOn = z;
        this.itemData = itemData;
        this.customData = customData;
        this.mItemContainer$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS833S0100000_2(this, 392));
        this.mList = new ArrayList();
        this.isNeedCancelButton = true;
    }
}
