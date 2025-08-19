package com.ss.android.ugc.aweme.projectscreen_api.widget.sidepanel;

import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.Window;
import android.widget.FrameLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.ConstraintSet;
import com.GlobalProxyLancet;
import com.bytedance.dux.panel.header.BasicPanelDefaultHeader;
import com.bytedance.dux.panel.header.BasicPanelHeader;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.EnableUIActionAddFeMsgSetting;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.UIActionUtil;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes23.dex */
public class SideSheetPanelDialog extends SideSheetDialog {
    public boolean autoSwitchDayNight;
    public FrameLayout contentContainer;
    public Function1<? super MotionEvent, Boolean> dispatchTouchEvent;
    public boolean floatHeader;
    public FrameLayout headerContainer;
    public Function0<Boolean> interceptDialogCancelCallback;
    public Function0<Boolean> onDialogBackPressCallback;
    public View.OnClickListener outsideClickListener;
    public ConstraintLayout panelContainer;
    public BasicPanelHeader panelHeader;

    public final boolean getAutoSwitchDayNight() {
        return this.autoSwitchDayNight;
    }

    public final Function1<MotionEvent, Boolean> getDispatchTouchEvent() {
        return this.dispatchTouchEvent;
    }

    public final boolean getFloatHeader() {
        return this.floatHeader;
    }

    public final Function0<Boolean> getInterceptDialogCancelCallback() {
        return this.interceptDialogCancelCallback;
    }

    public final Function0<Boolean> getOnDialogBackPressCallback() {
        return this.onDialogBackPressCallback;
    }

    public final View.OnClickListener getOutsideClickListener() {
        return this.outsideClickListener;
    }

    public final BasicPanelHeader getPanelHeader() {
        return this.panelHeader;
    }

    private final int getBgColor() {
        int i;
        if (this.autoSwitchDayNight) {
            i = R.color.__res_0x7f060121;
        } else {
            i = R.color.ConstTextInverse;
        }
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), i);
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public void cancel() {
        Function0<Boolean> function0 = this.interceptDialogCancelCallback;
        if (function0 != null && function0.invoke().booleanValue()) {
            return;
        }
        super.cancel();
    }

    @Override // android.app.Dialog
    public void onBackPressed() {
        Function0<Boolean> function0 = this.onDialogBackPressCallback;
        if (function0 != null && function0.invoke().booleanValue()) {
            return;
        }
        super.onBackPressed();
    }

    private final void ensureHeaderAndContainer() {
        FrameLayout frameLayout;
        if (this.panelContainer == null || this.headerContainer == null || this.contentContainer == null) {
            FrameLayout frameLayout2 = null;
            ConstraintLayout constraintLayout = (ConstraintLayout) View.inflate(getContext(), R.layout.__res_0x7f0d357e, null);
            this.panelContainer = constraintLayout;
            if (constraintLayout != null) {
                frameLayout = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(constraintLayout, R.id.hte);
            } else {
                frameLayout = null;
            }
            this.headerContainer = frameLayout;
            ConstraintLayout constraintLayout2 = this.panelContainer;
            if (constraintLayout2 != null) {
                frameLayout2 = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(constraintLayout2, R.id.content_container);
            }
            this.contentContainer = frameLayout2;
        }
    }

    @Override // androidx.appcompat.app.AppCompatDialog, android.app.Dialog
    public void onStart() {
        View viewFindViewById;
        INVOKESPECIAL_com_ss_android_ugc_aweme_projectscreen_api_widget_sidepanel_SideSheetPanelDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(this);
        FrameLayout sideSheet = getSideSheet();
        if (sideSheet != null) {
            sideSheet.setBackgroundColor(getBgColor());
        }
        if (this.outsideClickListener != null && (viewFindViewById = findViewById(R.id.v9__res_0x7f0a9185)) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindViewById, this.outsideClickListener);
        }
    }

    private final void initView() {
        ViewParent parent;
        View viewLIZLLL;
        ViewParent parent2;
        ViewGroup viewGroup;
        View viewLIZLLL2;
        View viewLIZLLL3;
        View viewLIZLLL4;
        if (this.panelHeader == null) {
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            this.panelHeader = new BasicPanelDefaultHeader(context, null, null, false, false, 30, null);
        }
        BasicPanelHeader basicPanelHeader = this.panelHeader;
        if (basicPanelHeader != null && (viewLIZLLL4 = basicPanelHeader.LIZLLL()) != null) {
            parent = viewLIZLLL4.getParent();
        } else {
            parent = null;
        }
        if (parent instanceof ViewGroup) {
            BasicPanelHeader basicPanelHeader2 = this.panelHeader;
            if (basicPanelHeader2 != null && (viewLIZLLL3 = basicPanelHeader2.LIZLLL()) != null) {
                parent2 = viewLIZLLL3.getParent();
            } else {
                parent2 = null;
            }
            if ((parent2 instanceof ViewGroup) && (viewGroup = (ViewGroup) parent2) != null) {
                BasicPanelHeader basicPanelHeader3 = this.panelHeader;
                if (basicPanelHeader3 != null) {
                    viewLIZLLL2 = basicPanelHeader3.LIZLLL();
                } else {
                    viewLIZLLL2 = null;
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, viewLIZLLL2);
            }
        }
        FrameLayout frameLayout = this.headerContainer;
        if (frameLayout != null) {
            BasicPanelHeader basicPanelHeader4 = this.panelHeader;
            if (basicPanelHeader4 != null) {
                viewLIZLLL = basicPanelHeader4.LIZLLL();
            } else {
                viewLIZLLL = null;
            }
            ViewExtensionsKt.LJIIJ(viewLIZLLL, frameLayout);
        }
        if (this.floatHeader && this.contentContainer != null) {
            ConstraintSet constraintSet = new ConstraintSet();
            constraintSet.clone(this.panelContainer);
            FrameLayout frameLayout2 = this.contentContainer;
            Intrinsics.checkNotNull(frameLayout2);
            constraintSet.clear(frameLayout2.getId(), 3);
            FrameLayout frameLayout3 = this.contentContainer;
            Intrinsics.checkNotNull(frameLayout3);
            constraintSet.connect(frameLayout3.getId(), 3, 0, 3);
            constraintSet.applyTo(this.panelContainer);
            FrameLayout frameLayout4 = this.headerContainer;
            if (frameLayout4 != null) {
                frameLayout4.setBackground(null);
            }
            FrameLayout frameLayout5 = this.headerContainer;
            if (frameLayout5 != null) {
                frameLayout5.bringToFront();
            }
        }
    }

    public final void setAutoSwitchDayNight(boolean z) {
        this.autoSwitchDayNight = z;
    }

    public final void setDispatchTouchEvent(Function1<? super MotionEvent, Boolean> function1) {
        this.dispatchTouchEvent = function1;
    }

    public final void setFloatHeader(boolean z) {
        this.floatHeader = z;
    }

    public final void setInterceptDialogCancelCallback(Function0<Boolean> function0) {
        this.interceptDialogCancelCallback = function0;
    }

    public final void setOnDialogBackPressCallback(Function0<Boolean> function0) {
        this.onDialogBackPressCallback = function0;
    }

    public final void setOutsideClickListener(View.OnClickListener onClickListener) {
        this.outsideClickListener = onClickListener;
    }

    public final void setPanelHeader(BasicPanelHeader basicPanelHeader) {
        this.panelHeader = basicPanelHeader;
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_projectscreen_api_widget_sidepanel_SideSheetPanelDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(SideSheetDialog sideSheetDialog) {
        if (EnableUIActionAddFeMsgSetting.enable) {
            UIActionUtil.INSTANCE.callStartDialog(sideSheetDialog);
        }
        super.onStart();
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent ev) {
        Intrinsics.checkNotNullParameter(ev, "ev");
        Function1<? super MotionEvent, Boolean> function1 = this.dispatchTouchEvent;
        if (function1 != null && function1.invoke(ev).booleanValue()) {
            return true;
        }
        return super.dispatchTouchEvent(ev);
    }

    @Override // com.ss.android.ugc.aweme.projectscreen_api.widget.sidepanel.SideSheetDialog, androidx.appcompat.app.AppCompatDialog, android.app.Dialog
    public void setContentView(int i) {
        super.setContentView(wrapWithHeader(i, null, null));
    }

    @Override // com.ss.android.ugc.aweme.projectscreen_api.widget.sidepanel.SideSheetDialog, androidx.appcompat.app.AppCompatDialog, android.app.Dialog
    public void setContentView(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.setContentView(wrapWithHeader(0, view, null));
    }

    @Override // com.ss.android.ugc.aweme.projectscreen_api.widget.sidepanel.SideSheetDialog, androidx.appcompat.app.AppCompatDialog, android.app.Dialog
    public void setContentView(View view, ViewGroup.LayoutParams layoutParams) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.setContentView(wrapWithHeader(0, view, layoutParams));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SideSheetPanelDialog(Context context, int i) {
        super(context, i);
        Intrinsics.checkNotNullParameter(context, "context");
        Window window = getWindow();
        if (window != null) {
            window.setLayout(-1, -1);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_addFlags(window, 67108864);
            window.setBackgroundDrawable(new ColorDrawable(0));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setSystemUiVisibility(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window), 5894);
            window.setWindowAnimations(R.style.__res_0x7f120b02);
        }
    }

    private final View wrapWithHeader(int i, View view, ViewGroup.LayoutParams layoutParams) throws Throwable {
        ensureHeaderAndContainer();
        if (i != 0 && view == null) {
            view = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(getLayoutInflater(), i, this.contentContainer, false);
        }
        FrameLayout frameLayout = this.contentContainer;
        if (frameLayout != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(frameLayout);
        }
        if (layoutParams == null) {
            FrameLayout frameLayout2 = this.contentContainer;
            if (frameLayout2 != null) {
                frameLayout2.addView(view);
            }
        } else {
            FrameLayout frameLayout3 = this.contentContainer;
            if (frameLayout3 != null) {
                frameLayout3.addView(view, layoutParams);
            }
        }
        initView();
        ConstraintLayout constraintLayout = this.panelContainer;
        Intrinsics.checkNotNull(constraintLayout);
        return constraintLayout;
    }
}
