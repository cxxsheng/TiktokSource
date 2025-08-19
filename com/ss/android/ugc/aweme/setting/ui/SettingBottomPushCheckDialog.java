package com.ss.android.ugc.aweme.setting.ui;

import X.C1291704um;
import X.C1DE0;
import X.C2256591DDy;
import X.InterfaceC2256481DDn;
import Y.ACListenerS40S0100000_2;
import android.app.Activity;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.ImageView;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.radio.DuxRadio;
import com.bytedance.timon.scenecontext.util.SceneContextHookUtil;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.pad_impl.common.custom_view.PadCustomViewServiceImpl;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS833S0100000_2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes23.dex */
public final class SettingBottomPushCheckDialog extends BottomSheetDialog implements InterfaceC2256481DDn {
    public Activity activity;
    public final int curItemValue;
    public boolean customAlone;
    public List<C1291704um> customItemData;
    public boolean isNeedCancelButton;
    public List<C1291704um> itemData;
    public final Lazy mItemContainer$delegate;
    public final Lazy mItemCustomContainer$delegate;
    public List<View> mList;
    public String titleDesc;

    public static void android_view_View_fork_by_sceneContext_setId(View view, int i) {
        view.setId(i);
        SceneContextHookUtil.setViewInvokePoint(view, "com.ss.android.ugc.aweme.setting.ui.SettingBottomPushCheckDialog.initCustomItemView()");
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

    private final ViewGroup getMItemContainer() {
        return (ViewGroup) this.mItemContainer$delegate.getValue();
    }

    private final ViewGroup getMItemCustomContainer() {
        return (ViewGroup) this.mItemCustomContainer$delegate.getValue();
    }

    private final void initTitleDesc() {
        TextView textView;
        String str = this.titleDesc;
        if (str != null && (textView = (TextView) findViewById(R.id._0ob_res_0x7f0aada7)) != null) {
            textView.setVisibility(0);
            textView.setText(str);
        }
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
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(findViewById(R.id.cya), new ACListenerS40S0100000_2(this, 3806));
    }

    private final void resetCheckState() {
        Iterator<View> it = this.mList.iterator();
        while (it.hasNext()) {
            ((DuxRadio) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(it.next(), R.id.dht)).setChecked(false);
        }
    }

    private final void initCustomItemView() {
        ViewGroup mItemContainer;
        List<C1291704um> list = this.customItemData;
        if (list == null) {
            return;
        }
        Intrinsics.checkNotNull(list);
        for (C1291704um c1291704um : list) {
            if (this.customAlone) {
                mItemContainer = getMItemCustomContainer();
            } else {
                mItemContainer = getMItemContainer();
            }
            View viewInflate = LayoutInflater.from(this.activity).inflate(R.layout.__res_0x7f0d3297, (ViewGroup) null);
            Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
            android_view_View_fork_by_sceneContext_setId(viewInflate, c1291704um.LIZIZ);
            mItemContainer.addView(viewInflate);
            mItemContainer.setVisibility(0);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewInflate, c1291704um.LIZLLL);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.dhk).setVisibility(0);
            ((ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.dhi)).setVisibility(0);
            ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.dhj)).setText(c1291704um.LIZ);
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
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindViewById2, new ACListenerS40S0100000_2(this, 3807));
            }
        }
    }

    private final void initItemView() {
        for (C1291704um c1291704um : this.itemData) {
            View viewInflate = LayoutInflater.from(this.activity).inflate(R.layout.__res_0x7f0d3295, (ViewGroup) null);
            Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
            android_view_View_fork_by_sceneContext_setId(viewInflate, c1291704um.LIZIZ);
            getMItemContainer().addView(viewInflate);
            addView(viewInflate);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewInflate, c1291704um.LIZLLL);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.dhu).setVisibility(0);
            ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.dhu)).setText(c1291704um.LIZ);
            if (this.curItemValue == c1291704um.LIZJ) {
                ((DuxRadio) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.dht)).setChecked(true);
            }
        }
    }

    public final void setNeedCancelButton(boolean z) {
        this.isNeedCancelButton = z;
    }

    public final void setActivity(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "<set-?>");
        this.activity = activity;
    }

    private final void updateItemWithoutDec(View view) {
        view.getLayoutParams().height = UnitUtils.dp2px(58.0d);
        view.requestLayout();
    }

    public final void addView(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        this.mList.add(view);
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialog, androidx.appcompat.app.AppCompatDialog, android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.__res_0x7f0d3296);
        initTitleDesc();
        initDialogStyle();
        initItemView();
        initCustomItemView();
        initCancelBtn();
    }

    public final void setChecked(View itemView) {
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        resetCheckState();
        ((DuxRadio) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.dht)).setChecked(true);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SettingBottomPushCheckDialog(Activity activity, int i, List<C1291704um> itemData) {
        this(activity, i, itemData, null, null, false);
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(itemData, "itemData");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SettingBottomPushCheckDialog(Activity activity, int i, List<C1291704um> itemData, List<C1291704um> list) {
        this(activity, i, itemData, list, null, false);
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(itemData, "itemData");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SettingBottomPushCheckDialog(Activity activity, int i, List<C1291704um> itemData, List<C1291704um> list, String str) {
        this(activity, i, itemData, list, str, false);
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(itemData, "itemData");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SettingBottomPushCheckDialog(Activity activity, int i, List<C1291704um> itemData, List<C1291704um> list, String str, boolean z) {
        super(activity, PadCustomViewServiceImpl.LIZIZ().LJIIIIZZ(R.style.__res_0x7f120ab5, true));
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(itemData, "itemData");
        this.activity = activity;
        this.curItemValue = i;
        this.itemData = itemData;
        this.customItemData = list;
        this.titleDesc = str;
        this.customAlone = z;
        this.mItemContainer$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS833S0100000_2(this, 390));
        this.mItemCustomContainer$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS833S0100000_2(this, 391));
        this.mList = new ArrayList();
        this.isNeedCancelButton = true;
    }
}
