package com.ss.android.ugc.aweme.miniapp.views.anchor;

import X.C0XNL;
import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.Resources;
import android.graphics.Rect;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.Window;
import android.view.WindowManager;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.util.ResUtils;
import com.bytedance.bdp.bdpbase.util.DensityUtil;
import com.bytedance.bdp.bdpbase.util.UIUtils;
import com.bytedance.bdp.serviceapi.hostimpl.ui.base.WindowAdapterDialog;
import com.bytedance.bdp.serviceapi.hostimpl.ui.util.WindowAdapterUtil;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.miniapp.utils.AnchorTitleModifyDataReporter;
import com.ss.android.ugc.aweme.miniapp.utils.MiniAppKeyboardUtils;
import com.ss.android.ugc.aweme.miniapp_impl.dialog.OpenPlatformDialog;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.Regex;

/* loaded from: classes24.dex */
public final class AnchorTitleModifyDialog extends WindowAdapterDialog {
    public static final Companion Companion = new Companion(0);
    public final BdpAppContext appContext;
    public final View blankView;
    public final AnchorTitleModifyCallback callback;
    public final ImageView clearImageView;
    public final ImageView closeView;
    public final TextView confirmButton;
    public final String description;
    public final ImageView editImageView;
    public final EditText editText;
    public final TextView limitView;
    public final TextView saveView;
    public final TextView tipText;
    public final String title;
    public final Integer titleNum;

    public final BdpAppContext getAppContext() {
        return this.appContext;
    }

    public final AnchorTitleModifyCallback getCallback() {
        return this.callback;
    }

    public final String getDescription() {
        return this.description;
    }

    public final String getTitle() {
        return this.title;
    }

    public final Integer getTitleNum() {
        return this.titleNum;
    }

    public static final class Companion {
        public /* synthetic */ Companion(int i) {
            this();
        }

        public Companion() {
        }
    }

    public final void showConfirmDialog() throws Resources.NotFoundException {
        AnchorTitleModifyDataReporter anchorTitleModifyDataReporter = AnchorTitleModifyDataReporter.LIZ;
        BdpAppContext bdpAppContext = this.appContext;
        anchorTitleModifyDataReporter.getClass();
        AnchorTitleModifyDataReporter.LIZ(bdpAppContext, "close", null);
        OpenPlatformDialog.Builder builder = new OpenPlatformDialog.Builder(getActivity());
        String string = ResUtils.getResources().getString(R.string.__res_0x7f115947);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        builder.setContent(string);
        String string2 = ResUtils.getResources().getString(R.string.__res_0x7f115944);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        builder.setLeftButtonText(string2);
        String string3 = ResUtils.getResources().getString(R.string.__res_0x7f115945);
        Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
        builder.setRightButtonText(string3);
        builder.setRightButtonTextBold(true);
        builder.setLeftClickListener(new DialogInterface.OnClickListener() { // from class: com.ss.android.ugc.aweme.miniapp.views.anchor.AnchorTitleModifyDialog.showConfirmDialog.1
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                dialogInterface.dismiss();
            }
        });
        builder.setRightClickListener(new DialogInterface.OnClickListener() { // from class: com.ss.android.ugc.aweme.miniapp.views.anchor.AnchorTitleModifyDialog.showConfirmDialog.2
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                dialogInterface.dismiss();
                AnchorTitleModifyDialog.this.dismiss();
                AnchorTitleModifyCallback callback = AnchorTitleModifyDialog.this.getCallback();
                if (callback != null) {
                    callback.onCancel();
                }
            }
        });
        builder.show();
    }

    public final boolean isLetterDigitOrChinese(String str) {
        return new Regex("^[a-z0-9A-Z一-龥]+$").matches(str);
    }

    public final boolean checkTitleNumber(String str) {
        int iIntValue;
        int length = str.length();
        Integer num = this.titleNum;
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = 10;
        }
        if (length <= iIntValue) {
            return true;
        }
        return false;
    }

    public final void hideInput(EditText editText) {
        if (editText != null) {
            editText.clearFocus();
            Object systemService = editText.getContext().getSystemService("input_method");
            Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
            ((InputMethodManager) systemService).hideSoftInputFromWindow(editText.getWindowToken(), 0);
        }
    }

    public final void showInput(EditText editText) {
        if (editText != null) {
            editText.requestFocus();
            Object systemService = getContext().getSystemService("input_method");
            Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
            ((InputMethodManager) systemService).showSoftInput(editText, 0);
            editText.setSelection(editText.getText().toString().length());
        }
    }

    public final void changeEditView(boolean z) {
        float f;
        int i;
        int i2;
        int i3;
        ViewGroup.LayoutParams layoutParams = this.editText.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        Context context = getContext();
        if (z) {
            f = 10.0f;
        } else {
            f = 50.0f;
        }
        marginLayoutParams.setMarginEnd((int) UIUtils.dip2Px(context, f));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.editText, marginLayoutParams);
        ImageView imageView = this.editImageView;
        int i4 = 8;
        if (z) {
            i = 8;
        } else {
            i = 0;
        }
        imageView.setVisibility(i);
        ImageView imageView2 = this.clearImageView;
        if (z) {
            i2 = 0;
        } else {
            i2 = 8;
        }
        imageView2.setVisibility(i2);
        TextView textView = this.confirmButton;
        if (z) {
            i3 = 0;
        } else {
            i3 = 8;
        }
        textView.setVisibility(i3);
        TextView textView2 = this.limitView;
        if (z) {
            i4 = 0;
        }
        textView2.setVisibility(i4);
        updateRelativeViewsByTitle(this.editText.getText().toString());
    }

    public final void updateRelativeViewsByTitle(String str) {
        int iIntValue;
        int length = str.length();
        Integer num = this.titleNum;
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = 10;
        }
        this.limitView.setText(UIUtils.getString(getContext(), R.string.__res_0x7f11593c, Integer.valueOf(length), Integer.valueOf(iIntValue)));
        if (length >= iIntValue) {
            this.limitView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.__res_0x7f06135c));
        } else if (!isLetterDigitOrChinese(str)) {
            this.limitView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.__res_0x7f06135c));
        } else {
            this.limitView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.__res_0x7f06135d));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AnchorTitleModifyDialog(BdpAppContext appContext, Activity activity, String title, String str, Integer num, AnchorTitleModifyCallback anchorTitleModifyCallback) {
        WindowManager.LayoutParams attributes;
        super(activity, R.style.__res_0x7f120977);
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(title, "title");
        this.appContext = appContext;
        this.title = title;
        this.description = str;
        this.titleNum = num;
        this.callback = anchorTitleModifyCallback;
        final View viewInflate = LayoutInflater.from(activity).inflate(R.layout.__res_0x7f0d24c1, (ViewGroup) null);
        setContentView(viewInflate);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.q3w);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        ImageView imageView = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        this.closeView = imageView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.q8d);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        TextView textView = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        this.saveView = textView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.q8f);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        EditText editText = (EditText) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        this.editText = editText;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.q8e);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        ImageView imageView2 = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        this.editImageView = imageView2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.q8h);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
        TextView textView2 = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
        this.tipText = textView2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.b0w);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, "findViewById(...)");
        this.blankView = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.q7o);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7, "findViewById(...)");
        ImageView imageView3 = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7;
        this.clearImageView = imageView3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.q7p);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8, "findViewById(...)");
        TextView textView3 = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8;
        this.confirmButton = textView3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.q74);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9, "findViewById(...)");
        this.limitView = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9;
        Window window = getWindow();
        if (window != null && (attributes = window.getAttributes()) != null) {
            attributes.gravity = 80;
        }
        Window window2 = getWindow();
        if (window2 != null) {
            window2.setLayout(WindowAdapterUtil.getScreenAvailableWidth(activity), DensityUtil.getScreenHeight(activity));
        }
        Window window3 = getWindow();
        if (window3 != null) {
            window3.setSoftInputMode(16);
        }
        final View viewFindViewById = findViewById(android.R.id.content);
        final Ref.IntRef intRef = new Ref.IntRef();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(viewFindViewById.getViewTreeObserver(), new ViewTreeObserver.OnGlobalLayoutListener() { // from class: com.ss.android.ugc.aweme.miniapp.views.anchor.AnchorTitleModifyDialog.1
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public final void onGlobalLayout() {
                Rect rect = new Rect();
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_IpcLancet_getWindowVisibleDisplayFrame(viewFindViewById, rect);
                int height = viewFindViewById.getHeight();
                int i = height - rect.bottom;
                MiniAppKeyboardUtils miniAppKeyboardUtils = MiniAppKeyboardUtils.LIZ;
                Context context = this.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                miniAppKeyboardUtils.getClass();
                Resources resources = context.getResources();
                Intrinsics.checkNotNullExpressionValue(resources, "getResources(...)");
                int dimensionPixelSize = i + resources.getDimensionPixelSize(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier(resources, "status_bar_height", "dimen", "android"));
                Ref.IntRef intRef2 = intRef;
                if (dimensionPixelSize != intRef2.element) {
                    intRef2.element = dimensionPixelSize;
                    if (dimensionPixelSize > height / 4) {
                        View view = viewInflate;
                        if (view != null) {
                            view.setPadding(0, 0, 0, (dimensionPixelSize - ((int) UIUtils.dip2Px(view.getContext(), 102.0f))) - this.tipText.getHeight());
                            view.requestLayout();
                        }
                        this.changeEditView(true);
                        return;
                    }
                    View view2 = viewInflate;
                    if (view2 != null) {
                        view2.setPadding(0, 0, 0, 0);
                        view2.requestLayout();
                    }
                    this.changeEditView(false);
                }
            }
        });
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView, new View.OnClickListener() { // from class: com.ss.android.ugc.aweme.miniapp.views.anchor.AnchorTitleModifyDialog.2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) throws Resources.NotFoundException {
                ViewEventTracker.onViewClick(view);
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    LIZ(this, view);
                } else {
                    OperateMonitor.onClick(view, AnonymousClass2.class.getName());
                    LIZ(this, view);
                }
            }

            public static void LIZ(AnonymousClass2 anonymousClass2, View view) throws Resources.NotFoundException {
                String simpleName;
                AnchorTitleModifyDialog.this.showConfirmDialog();
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",2,");
                        sb.append(anonymousClass2.toString());
                        sb.append(',');
                        if (view == null) {
                            simpleName = null;
                        } else {
                            simpleName = view.getClass().getSimpleName();
                        }
                        sb.append(simpleName);
                        sb.append(',');
                        sb.append(strLIZ);
                        C0XNL.LIZJ.LIZ(sb.toString());
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.m.vie3.an.AnchorTitleModifyDialog$2", "com_ss_android_ugc_aweme_miniapp_views_anchor_AnchorTitleModifyDialog$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, new View.OnClickListener() { // from class: com.ss.android.ugc.aweme.miniapp.views.anchor.AnchorTitleModifyDialog.3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) throws Resources.NotFoundException {
                ViewEventTracker.onViewClick(view);
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    LIZ(this, view);
                } else {
                    OperateMonitor.onClick(view, AnonymousClass3.class.getName());
                    LIZ(this, view);
                }
            }

            public static void LIZ(AnonymousClass3 anonymousClass3, View view) throws Resources.NotFoundException {
                String simpleName;
                AnchorTitleModifyDialog.this.showConfirmDialog();
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",2,");
                        sb.append(anonymousClass3.toString());
                        sb.append(',');
                        if (view == null) {
                            simpleName = null;
                        } else {
                            simpleName = view.getClass().getSimpleName();
                        }
                        sb.append(simpleName);
                        sb.append(',');
                        sb.append(strLIZ);
                        C0XNL.LIZJ.LIZ(sb.toString());
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.m.vie3.an.AnchorTitleModifyDialog$3", "com_ss_android_ugc_aweme_miniapp_views_anchor_AnchorTitleModifyDialog$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView3, new View.OnClickListener() { // from class: com.ss.android.ugc.aweme.miniapp.views.anchor.AnchorTitleModifyDialog.4
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ViewEventTracker.onViewClick(view);
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    LIZ(this, view);
                } else {
                    OperateMonitor.onClick(view, AnonymousClass4.class.getName());
                    LIZ(this, view);
                }
            }

            public static void LIZ(AnonymousClass4 anonymousClass4, View view) {
                String simpleName;
                AnchorTitleModifyDialog.this.editText.setText("");
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",2,");
                        sb.append(anonymousClass4.toString());
                        sb.append(',');
                        if (view == null) {
                            simpleName = null;
                        } else {
                            simpleName = view.getClass().getSimpleName();
                        }
                        sb.append(simpleName);
                        sb.append(',');
                        sb.append(strLIZ);
                        C0XNL.LIZJ.LIZ(sb.toString());
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.m.vie3.an.AnchorTitleModifyDialog$4", "com_ss_android_ugc_aweme_miniapp_views_anchor_AnchorTitleModifyDialog$4_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView3, new View.OnClickListener() { // from class: com.ss.android.ugc.aweme.miniapp.views.anchor.AnchorTitleModifyDialog.5
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ViewEventTracker.onViewClick(view);
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    LIZ(this, view);
                } else {
                    OperateMonitor.onClick(view, AnonymousClass5.class.getName());
                    LIZ(this, view);
                }
            }

            public static void LIZ(AnonymousClass5 anonymousClass5, View view) {
                String simpleName;
                AnchorTitleModifyDialog anchorTitleModifyDialog = AnchorTitleModifyDialog.this;
                anchorTitleModifyDialog.hideInput(anchorTitleModifyDialog.editText);
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",2,");
                        sb.append(anonymousClass5.toString());
                        sb.append(',');
                        if (view == null) {
                            simpleName = null;
                        } else {
                            simpleName = view.getClass().getSimpleName();
                        }
                        sb.append(simpleName);
                        sb.append(',');
                        sb.append(strLIZ);
                        C0XNL.LIZJ.LIZ(sb.toString());
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.m.vie3.an.AnchorTitleModifyDialog$5", "com_ss_android_ugc_aweme_miniapp_views_anchor_AnchorTitleModifyDialog$5_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView, new View.OnClickListener() { // from class: com.ss.android.ugc.aweme.miniapp.views.anchor.AnchorTitleModifyDialog.6
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ViewEventTracker.onViewClick(view);
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    LIZ(this, view);
                } else {
                    OperateMonitor.onClick(view, AnonymousClass6.class.getName());
                    LIZ(this, view);
                }
            }

            public static void LIZ(AnonymousClass6 anonymousClass6, View view) {
                int iIntValue;
                String string = AnchorTitleModifyDialog.this.editText.getText().toString();
                String simpleName = null;
                if (!Intrinsics.areEqual(AnchorTitleModifyDialog.this.getTitle(), string)) {
                    AnchorTitleModifyDataReporter anchorTitleModifyDataReporter = AnchorTitleModifyDataReporter.LIZ;
                    BdpAppContext appContext2 = AnchorTitleModifyDialog.this.getAppContext();
                    Boolean bool = Boolean.TRUE;
                    anchorTitleModifyDataReporter.getClass();
                    AnchorTitleModifyDataReporter.LIZ(appContext2, "save", bool);
                    if (string.length() == 0) {
                        DmtToast.makeNeutralToast(AnchorTitleModifyDialog.this.getContext(), R.string.__res_0x7f11594a).show();
                        AnchorTitleModifyDataReporter.LIZIZ(AnchorTitleModifyDialog.this.getAppContext(), "empty");
                    } else if (AnchorTitleModifyDialog.this.checkTitleNumber(string)) {
                        if (AnchorTitleModifyDialog.this.isLetterDigitOrChinese(string)) {
                            DmtToast.makeNeutralToast(AnchorTitleModifyDialog.this.getContext(), R.string.__res_0x7f11594b).show();
                            AnchorTitleModifyDataReporter.LIZIZ(AnchorTitleModifyDialog.this.getAppContext(), "save_success");
                            AnchorTitleModifyCallback callback = AnchorTitleModifyDialog.this.getCallback();
                            if (callback != null) {
                                callback.onSuccess(string);
                            }
                            AnchorTitleModifyDialog.this.dismiss();
                        } else {
                            DmtToast.makeNeutralToast(AnchorTitleModifyDialog.this.getContext(), R.string.__res_0x7f115948).show();
                            AnchorTitleModifyDataReporter.LIZIZ(AnchorTitleModifyDialog.this.getAppContext(), "biaodian");
                        }
                    } else {
                        Context context = AnchorTitleModifyDialog.this.getContext();
                        Resources resources = ResUtils.getResources();
                        Object[] objArr = new Object[1];
                        Integer titleNum = AnchorTitleModifyDialog.this.getTitleNum();
                        if (titleNum != null) {
                            iIntValue = titleNum.intValue();
                        } else {
                            iIntValue = 10;
                        }
                        objArr[0] = Integer.valueOf(iIntValue);
                        DmtToast.makeNeutralToast(context, resources.getString(R.string.__res_0x7f115949, objArr)).show();
                        AnchorTitleModifyDataReporter.LIZIZ(AnchorTitleModifyDialog.this.getAppContext(), "word_limit");
                    }
                } else {
                    AnchorTitleModifyDataReporter anchorTitleModifyDataReporter2 = AnchorTitleModifyDataReporter.LIZ;
                    BdpAppContext appContext3 = AnchorTitleModifyDialog.this.getAppContext();
                    Boolean bool2 = Boolean.FALSE;
                    anchorTitleModifyDataReporter2.getClass();
                    AnchorTitleModifyDataReporter.LIZ(appContext3, "save", bool2);
                    AnchorTitleModifyCallback callback2 = AnchorTitleModifyDialog.this.getCallback();
                    if (callback2 != null) {
                        callback2.onSuccess(null);
                    }
                    AnchorTitleModifyDialog.this.dismiss();
                }
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",2,");
                        sb.append(anonymousClass6.toString());
                        sb.append(',');
                        if (view != null) {
                            simpleName = view.getClass().getSimpleName();
                        }
                        sb.append(simpleName);
                        sb.append(',');
                        sb.append(strLIZ);
                        C0XNL.LIZJ.LIZ(sb.toString());
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.m.vie3.an.AnchorTitleModifyDialog$6", "com_ss_android_ugc_aweme_miniapp_views_anchor_AnchorTitleModifyDialog$6_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
        if (str != null) {
            textView2.setText(str);
        }
        editText.setText(title);
        editText.setImeOptions(6);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(editText, new View.OnTouchListener() { // from class: com.ss.android.ugc.aweme.miniapp.views.anchor.AnchorTitleModifyDialog.8
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                if (motionEvent != null && motionEvent.getAction() == 0) {
                    AnchorTitleModifyDataReporter anchorTitleModifyDataReporter = AnchorTitleModifyDataReporter.LIZ;
                    BdpAppContext appContext2 = AnchorTitleModifyDialog.this.getAppContext();
                    anchorTitleModifyDataReporter.getClass();
                    AnchorTitleModifyDataReporter.LIZ(appContext2, "edit", null);
                }
                return false;
            }
        });
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView2, new View.OnClickListener() { // from class: com.ss.android.ugc.aweme.miniapp.views.anchor.AnchorTitleModifyDialog.9
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ViewEventTracker.onViewClick(view);
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    LIZ(this, view);
                } else {
                    OperateMonitor.onClick(view, AnonymousClass9.class.getName());
                    LIZ(this, view);
                }
            }

            public static void LIZ(AnonymousClass9 anonymousClass9, View view) {
                anonymousClass9.getClass();
                AnchorTitleModifyDataReporter anchorTitleModifyDataReporter = AnchorTitleModifyDataReporter.LIZ;
                BdpAppContext appContext2 = AnchorTitleModifyDialog.this.getAppContext();
                anchorTitleModifyDataReporter.getClass();
                String simpleName = null;
                AnchorTitleModifyDataReporter.LIZ(appContext2, "edit", null);
                AnchorTitleModifyDialog anchorTitleModifyDialog = AnchorTitleModifyDialog.this;
                anchorTitleModifyDialog.showInput(anchorTitleModifyDialog.editText);
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",2,");
                        sb.append(anonymousClass9.toString());
                        sb.append(',');
                        if (view != null) {
                            simpleName = view.getClass().getSimpleName();
                        }
                        sb.append(simpleName);
                        sb.append(',');
                        sb.append(strLIZ);
                        C0XNL.LIZJ.LIZ(sb.toString());
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.m.vie3.an.AnchorTitleModifyDialog$9", "com_ss_android_ugc_aweme_miniapp_views_anchor_AnchorTitleModifyDialog$9_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
        editText.addTextChangedListener(new TextWatcher() { // from class: com.ss.android.ugc.aweme.miniapp.views.anchor.AnchorTitleModifyDialog.10
            @Override // android.text.TextWatcher
            public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            }

            @Override // android.text.TextWatcher
            public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            }

            @Override // android.text.TextWatcher
            public final void afterTextChanged(Editable editable) {
                String string;
                AnchorTitleModifyDialog anchorTitleModifyDialog = AnchorTitleModifyDialog.this;
                if (editable == null || (string = editable.toString()) == null) {
                    string = "";
                }
                anchorTitleModifyDialog.updateRelativeViewsByTitle(string);
            }
        });
    }
}
