package com.ss.android.ugc.aweme.setting.ui;

import X.C1273204rn;
import X.C1D8O;
import X.C2256591DDy;
import Y.ACListenerS40S0100000_2;
import android.app.Activity;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.text.TextUtils;
import android.text.method.LinkMovementMethod;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.view.AccessibilityDelegateCompat;
import androidx.core.view.ViewCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.timon.scenecontext.util.SceneContextHookUtil;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.pad_impl.common.custom_view.PadCustomViewServiceImpl;
import com.ss.android.ugc.aweme.setting.ISettingControlItemDialog;
import com.ss.android.ugc.aweme.setting.ItemData;
import com.ss.android.ugc.aweme.setting.param.DiggControlParam;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallResult;
import com.ss.aweme.paas.CallScope;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.internal.ALambdaS833S0100000_2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes23.dex */
public final class SettingControlItemDialog extends BottomSheetDialog implements C1D8O, ISettingControlItemDialog {
    public Activity activity;
    public final int curItemValue;
    public final String enterFrom;
    public int headerLayout;
    public boolean isNeedCancelButton;
    public List<ItemData> itemData;
    public View mHeadView;
    public CharSequence mHeadViewText;
    public final Lazy mItemContainer$delegate;
    public List<View> mList;
    public final DiggControlParam param;

    public static void android_view_View_fork_by_sceneContext_setId(View view, int i) {
        view.setId(i);
        SceneContextHookUtil.setViewInvokePoint(view, "com.ss.android.ugc.aweme.setting.ui.SettingControlItemDialog.initItemView()");
    }

    @Override // X.C1D8O
    public float getPadAdaptContentPaddingTop() {
        return 6.0f;
    }

    public final Activity getActivity() {
        return this.activity;
    }

    public final String getEnterFrom() {
        return this.enterFrom;
    }

    public final int getHeaderLayout() {
        return this.headerLayout;
    }

    public final CharSequence getMHeadViewText() {
        return this.mHeadViewText;
    }

    public final DiggControlParam getParam() {
        return this.param;
    }

    public final boolean isNeedCancelButton() {
        return this.isNeedCancelButton;
    }

    @Override // X.InterfaceC2256481DDn
    public C2256591DDy getPadAdaptDialogConfig() {
        return C1273204rn.LIZ();
    }

    private final ViewGroup getMItemContainer() {
        return (ViewGroup) this.mItemContainer$delegate.getValue();
    }

    @Override // X.InterfaceC2256481DDn
    public void executePadAdaptOperation() {
        findViewById(R.id.xww).setVisibility(8);
        findViewById(R.id.c1z).setVisibility(8);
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
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(findViewById(R.id.xww), new ACListenerS40S0100000_2(this, 3815));
    }

    private final void resetCheckState() {
        Iterator<View> it = this.mList.iterator();
        while (it.hasNext()) {
            ((ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(it.next(), R.id.mdz)).setImageResource(0);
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
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindViewById2, new ACListenerS40S0100000_2(this, 3816));
            }
        }
    }

    /* JADX WARN: Type inference failed for: r0v27, types: [T, kotlin.Unit] */
    private final void initItemView() {
        boolean z;
        for (ItemData itemData : this.itemData) {
            View viewInflate = LayoutInflater.from(this.activity).inflate(R.layout.__res_0x7f0d328e, (ViewGroup) null);
            Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
            android_view_View_fork_by_sceneContext_setId(viewInflate, itemData.getViewId());
            getMItemContainer().addView(viewInflate);
            StringBuilder sb = StringBuilderCache.get();
            sb.append(itemData.getTitle());
            sb.append(' ');
            sb.append(itemData.getDec());
            String strRelease = StringBuilderCache.release(sb);
            if (this.curItemValue == itemData.getItemValue()) {
                z = true;
            } else {
                z = false;
            }
            setAccessibilityDelegate(viewInflate, strRelease, z);
            addView(viewInflate);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewInflate, itemData.getItemOnClickListener());
            TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.title);
            TextView textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.fso);
            if (TextUtils.isEmpty(itemData.getTitle())) {
                textView.setVisibility(8);
            } else {
                textView.setVisibility(0);
                textView.setText(itemData.getTitle());
            }
            if (TextUtils.isEmpty(itemData.getDec())) {
                textView2.setVisibility(8);
                if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.title).getVisibility() == 0) {
                    updateItemWithoutDec(viewInflate);
                }
            } else {
                textView2.setVisibility(0);
                textView2.setText(itemData.getDec());
            }
            if (this.curItemValue == itemData.getItemValue()) {
                CallScope callScope = new CallScope();
                AwemePaasTargetUtilsKt.getCurrentAppTarget();
                if (!callScope.getHasMatched()) {
                    CallResult callResult = callScope.getCallResult();
                    ((ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.mdz)).setImageResource(R.drawable.__res_0x7f0857f8);
                    callResult.value = Unit.INSTANCE;
                }
                callScope.getCallResult();
            }
            if (itemData.isGrey()) {
                ((ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.mdz)).setImageResource(R.drawable.__res_0x7f08583d);
                viewInflate.setAlpha(0.5f);
            }
        }
    }

    public final void setHeaderLayout(int i) {
        this.headerLayout = i;
    }

    public final void setMHeadViewText(CharSequence charSequence) {
        this.mHeadViewText = charSequence;
    }

    public final void setNeedCancelButton(boolean z) {
        this.isNeedCancelButton = z;
    }

    public final void setActivity(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "<set-?>");
        this.activity = activity;
    }

    @Override // com.ss.android.ugc.aweme.setting.ISettingControlItemDialog
    public void setHeader(CharSequence header) {
        Intrinsics.checkNotNullParameter(header, "header");
        this.mHeadViewText = header;
    }

    private final void updateItemWithoutDec(View view) {
        view.getLayoutParams().height = UnitUtils.dp2px(58.0d);
        view.requestLayout();
    }

    public final void addView(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        this.mList.add(view);
    }

    @Override // com.ss.android.ugc.aweme.setting.ISettingControlItemDialog
    public void setChecked(View itemView) {
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.mdz);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        resetCheckState();
        ((ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById).setImageResource(R.drawable.__res_0x7f0857f8);
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialog, androidx.appcompat.app.AppCompatDialog, android.app.Dialog
    public void onCreate(Bundle bundle) throws Throwable {
        int i;
        String titleHeadString;
        DiggControlParam diggControlParam;
        Integer subtitleHeadId;
        TextView textView;
        DiggControlParam diggControlParam2;
        Integer titleHeadId;
        TextView textView2;
        View view;
        TextView textView3;
        LinearLayout.LayoutParams layoutParams;
        super.onCreate(bundle);
        boolean zAreEqual = Intrinsics.areEqual(this.enterFrom, "setting");
        if (zAreEqual) {
            i = R.layout.__res_0x7f0d328a;
        } else {
            i = R.layout.__res_0x7f0d3289;
        }
        setContentView(i);
        if (zAreEqual && this.headerLayout == R.layout.__res_0x7f0d328b) {
            this.headerLayout = R.layout.__res_0x7f0d328d;
        }
        ViewGroup viewGroup = (ViewGroup) findViewById(R.id.hte);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(viewGroup.getContext()), this.headerLayout, viewGroup, true);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        this.mHeadView = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        String subtitleHeadString = null;
        if (zAreEqual && TextUtils.isEmpty(this.mHeadViewText)) {
            View view2 = this.mHeadView;
            if (view2 != null) {
                view2.setVisibility(8);
            }
            ViewGroup.LayoutParams layoutParams2 = findViewById(R.id.jqf).getLayoutParams();
            if ((layoutParams2 instanceof LinearLayout.LayoutParams) && (layoutParams = (LinearLayout.LayoutParams) layoutParams2) != null) {
                layoutParams.topMargin = (int) UIUtils.dip2Px(getContext(), 12.0f);
            }
        }
        if (!TextUtils.isEmpty(this.mHeadViewText) && (view = this.mHeadView) != null && (textView3 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.head_view)) != null) {
            textView3.setText(this.mHeadViewText);
            textView3.setMovementMethod(LinkMovementMethod.getInstance());
            textView3.setHighlightColor(0);
        }
        DiggControlParam diggControlParam3 = this.param;
        if (diggControlParam3 != null) {
            titleHeadString = diggControlParam3.getTitleHeadString();
        } else {
            titleHeadString = null;
        }
        if (!TextUtils.isEmpty(titleHeadString) && (diggControlParam2 = this.param) != null && (titleHeadId = diggControlParam2.getTitleHeadId()) != null) {
            int iIntValue = titleHeadId.intValue();
            View view3 = this.mHeadView;
            if (view3 != null && (textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view3, iIntValue)) != null) {
                textView2.setText(this.param.getTitleHeadString());
            }
        }
        DiggControlParam diggControlParam4 = this.param;
        if (diggControlParam4 != null) {
            subtitleHeadString = diggControlParam4.getSubtitleHeadString();
        }
        if (!TextUtils.isEmpty(subtitleHeadString) && (diggControlParam = this.param) != null && (subtitleHeadId = diggControlParam.getSubtitleHeadId()) != null) {
            int iIntValue2 = subtitleHeadId.intValue();
            View view4 = this.mHeadView;
            if (view4 != null && (textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view4, iIntValue2)) != null) {
                textView.setText(this.param.getSubtitleHeadString());
            }
        }
        initDialogStyle();
        initItemView();
        initCancelBtn();
    }

    private final void setAccessibilityDelegate(View view, final String str, final boolean z) {
        if (view != null && str != null && str.length() != 0) {
            ViewCompat.setAccessibilityDelegate(view, new AccessibilityDelegateCompat() { // from class: X.05iz
                @Override // androidx.core.view.AccessibilityDelegateCompat
                public final void onInitializeAccessibilityNodeInfo(View host, AccessibilityNodeInfoCompat info) {
                    Intrinsics.checkNotNullParameter(host, "host");
                    Intrinsics.checkNotNullParameter(info, "info");
                    super.onInitializeAccessibilityNodeInfo(host, info);
                    if (!TextUtils.isEmpty(str)) {
                        host.setContentDescription(str);
                    }
                    info.setClassName("com.bytedance.ies.dmt.ui.widget.DmtTextView");
                    info.setCheckable(true);
                    info.setChecked(z);
                }
            });
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SettingControlItemDialog(Activity activity, int i, List<ItemData> itemData, int i2, String enterFrom) {
        this(activity, i, itemData, i2, null, enterFrom);
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(itemData, "itemData");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SettingControlItemDialog(Activity activity, int i, List<ItemData> itemData, int i2, DiggControlParam diggControlParam, String enterFrom) {
        super(activity, PadCustomViewServiceImpl.LIZIZ().LJIIIIZZ(R.style.__res_0x7f120abc, true));
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(itemData, "itemData");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        this.activity = activity;
        this.curItemValue = i;
        this.itemData = itemData;
        this.headerLayout = i2;
        this.param = diggControlParam;
        this.enterFrom = enterFrom;
        this.mItemContainer$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS833S0100000_2(this, 393));
        this.mList = new ArrayList();
        this.isNeedCancelButton = true;
    }
}
