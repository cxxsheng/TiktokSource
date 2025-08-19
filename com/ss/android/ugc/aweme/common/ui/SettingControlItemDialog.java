package com.ss.android.ugc.aweme.common.ui;

import X.C1D8O;
import X.C1DE0;
import X.C2256591DDy;
import Y.ACListenerS40S0100000_2;
import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.GradientDrawable;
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
import androidx.appcompat.widget.AppCompatTextView;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.timon.scenecontext.util.SceneContextHookUtil;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.pad_impl.common.custom_view.PadCustomViewServiceImpl;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS833S0100000_2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes23.dex */
public final class SettingControlItemDialog extends BottomSheetDialog implements C1D8O {
    public final int curItemValue;
    public boolean isBoldText;
    public final boolean isCommentPermissionDialog;
    public boolean isNeedCancelButton;
    public boolean isNewStyle;
    public List<SettingsItemData> itemData;
    public final float largeFontModeFontScale;
    public final Lazy mItemContainer$delegate;
    public List<View> mList;
    public final Function1<View, Unit> setHeightForCommentPermission;
    public final int theme;
    public String title;
    public final boolean usePrivacyUnifyStyle;

    public static void android_view_View_fork_by_sceneContext_setId(View view, int i) {
        view.setId(i);
        SceneContextHookUtil.setViewInvokePoint(view, "com.ss.android.ugc.aweme.common.ui.SettingControlItemDialog.initItemView()");
    }

    @Override // X.InterfaceC2256481DDn
    public void executePadAdaptOperation() {
    }

    @Override // X.C1D8O
    public float getPadAdaptContentPaddingTop() {
        return 6.0f;
    }

    public final int getTheme() {
        return this.theme;
    }

    public final boolean isBoldText() {
        return this.isBoldText;
    }

    public final boolean isNeedCancelButton() {
        return this.isNeedCancelButton;
    }

    public final boolean isNewStyle() {
        return this.isNewStyle;
    }

    private final LinearLayout getMItemContainer() {
        return (LinearLayout) this.mItemContainer$delegate.getValue();
    }

    @Override // X.InterfaceC2256481DDn
    public C2256591DDy getPadAdaptDialogConfig() {
        return new C2256591DDy(R.color.__res_0x7f060123, false, new C1DE0(0.0f, 0.0f, 0.0f, 10.0f), null, false, false, false, false, false, false, 4090);
    }

    private final void initCancelBtn() {
        int i;
        View viewFindViewById = findViewById(R.id.xww);
        int i2 = 0;
        if (this.isNeedCancelButton) {
            i = 0;
        } else {
            i = 8;
        }
        viewFindViewById.setVisibility(i);
        View viewFindViewById2 = findViewById(R.id.c1z);
        if (!this.isNeedCancelButton) {
            i2 = 8;
        }
        viewFindViewById2.setVisibility(i2);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(findViewById(R.id.xww), new ACListenerS40S0100000_2(this, 1712));
    }

    private final void resetCheckState() {
        Iterator<View> it = this.mList.iterator();
        while (it.hasNext()) {
            ((ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(it.next(), R.id.mdz)).setImageResource(0);
        }
    }

    private final void initHeader() {
        TextView textView;
        if (this.isBoldText) {
            ((AppCompatTextView) findViewById(R.id.head_view)).setTypeface(null, 1);
            ((TextView) findViewById(R.id.head_view)).setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getContext().getResources(), R.color.TextPrimary));
        }
        if (!TextUtils.isEmpty(this.title)) {
            ((TextView) findViewById(R.id.head_view)).setText(this.title);
            if (this.isCommentPermissionDialog && this.largeFontModeFontScale != 0.0f && (textView = (TextView) findViewById(R.id.head_view)) != null) {
                scaleText(textView, textView.getTextSize() * this.largeFontModeFontScale);
            }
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
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindViewById2, new ACListenerS40S0100000_2(this, 1713));
            }
        }
        if (this.isCommentPermissionDialog && !this.usePrivacyUnifyStyle && TiktokSkinHelper.isNightMode()) {
            findViewById(R.id.root_view).setBackgroundResource(R.drawable.__res_0x7f087404);
            ((TextView) findViewById(R.id.head_view)).setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(findViewById(R.id.head_view).getContext().getResources(), R.color.__res_0x7f060198));
        }
    }

    private final void initItemView() {
        int i;
        Function1<View, Unit> function1;
        LinearLayout mItemContainer;
        int i2;
        if (!this.isNewStyle && !this.usePrivacyUnifyStyle && (mItemContainer = getMItemContainer()) != null) {
            GradientDrawable gradientDrawable = new GradientDrawable();
            if (this.isCommentPermissionDialog) {
                i2 = R.color.__res_0x7f0600f2;
            } else {
                i2 = R.color.LineReverse2;
            }
            gradientDrawable.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getContext().getResources(), i2));
            gradientDrawable.setSize(-1, UnitUtils.dp2px(0.5d));
            mItemContainer.setDividerDrawable(gradientDrawable);
        }
        LinearLayout mItemContainer2 = getMItemContainer();
        if (mItemContainer2 != null) {
            mItemContainer2.setClipToOutline(true);
        }
        for (SettingsItemData settingsItemData : this.itemData) {
            if (this.usePrivacyUnifyStyle) {
                i = R.layout.__res_0x7f0d3563;
            } else {
                i = R.layout.__res_0x7f0d3561;
            }
            View viewInflate = LayoutInflater.from(getContext()).inflate(i, (ViewGroup) null);
            Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
            android_view_View_fork_by_sceneContext_setId(viewInflate, settingsItemData.LIZJ);
            LinearLayout mItemContainer3 = getMItemContainer();
            if (mItemContainer3 != null) {
                mItemContainer3.addView(viewInflate);
            }
            addView(viewInflate);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewInflate, settingsItemData.LJ);
            TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.v02);
            if (TextUtils.isEmpty(settingsItemData.LIZIZ)) {
                textView.setVisibility(8);
            } else {
                textView.setVisibility(0);
                textView.setText(settingsItemData.LIZIZ);
                if (this.isCommentPermissionDialog && this.largeFontModeFontScale != 0.0f) {
                    scaleText(textView, textView.getTextSize() * this.largeFontModeFontScale);
                }
            }
            if (this.isCommentPermissionDialog && TiktokSkinHelper.isNightMode()) {
                textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(textView.getContext().getResources(), R.color.TextPrimary));
            }
            if (this.isBoldText) {
                textView.setTypeface(null, 1);
            }
            TextView textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.fsp);
            if (TextUtils.isEmpty(settingsItemData.LIZ)) {
                textView2.setVisibility(8);
                if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.v02).getVisibility() == 0 && !this.usePrivacyUnifyStyle) {
                    updateItemWithoutDec(viewInflate);
                }
            } else {
                textView2.setVisibility(0);
                textView2.setText(settingsItemData.LIZ);
                if (this.isCommentPermissionDialog && this.largeFontModeFontScale != 0.0f) {
                    scaleText(textView2, textView2.getTextSize() * this.largeFontModeFontScale);
                }
            }
            if (this.curItemValue == settingsItemData.LIZLLL) {
                ((ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.mdz)).setImageResource(R.drawable.__res_0x7f0857f8);
            }
            if (this.usePrivacyUnifyStyle && (function1 = this.setHeightForCommentPermission) != null) {
                function1.invoke(viewInflate);
            }
        }
    }

    public final void setBoldText(boolean z) {
        this.isBoldText = z;
    }

    public final void setNeedCancelButton(boolean z) {
        this.isNeedCancelButton = z;
    }

    public final void setNewStyle(boolean z) {
        this.isNewStyle = z;
    }

    private final void updateItemWithoutDec(View view) {
        view.getLayoutParams().height = UnitUtils.dp2px(58.0d);
        view.requestLayout();
    }

    public final void addView(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        this.mList.add(view);
    }

    public final void setChecked(View itemView) {
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.mdz);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        resetCheckState();
        ((ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById).setImageResource(R.drawable.__res_0x7f0857f8);
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialog, androidx.appcompat.app.AppCompatDialog, android.app.Dialog
    public void onCreate(Bundle bundle) {
        int i;
        super.onCreate(bundle);
        if (this.usePrivacyUnifyStyle) {
            i = R.layout.__res_0x7f0d3564;
        } else if (this.isNewStyle) {
            i = R.layout.__res_0x7f0d3562;
        } else {
            i = R.layout.__res_0x7f0d3560;
        }
        setContentView(i);
        initDialogStyle();
        initHeader();
        initItemView();
        initCancelBtn();
    }

    private final void scaleText(TextView textView, float f) {
        if (textView != null && f > 0.0f) {
            textView.setTextSize(0, f);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public SettingControlItemDialog(Context context, int i, List<SettingsItemData> itemData, String str, boolean z, boolean z2, int i2, float f, Function1<? super View, Unit> function1) {
        super(context, PadCustomViewServiceImpl.LIZIZ().LJIIIIZZ(i2, true));
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(itemData, "itemData");
        this.curItemValue = i;
        this.itemData = itemData;
        this.title = str;
        this.usePrivacyUnifyStyle = z;
        this.isCommentPermissionDialog = z2;
        this.theme = i2;
        this.largeFontModeFontScale = f;
        this.setHeightForCommentPermission = function1;
        this.mItemContainer$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS833S0100000_2(this, 201));
        this.mList = new ArrayList();
        this.isNeedCancelButton = true;
    }
}
