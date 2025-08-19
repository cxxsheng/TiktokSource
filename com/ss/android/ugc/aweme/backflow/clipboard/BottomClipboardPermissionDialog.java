package com.ss.android.ugc.aweme.backflow.clipboard;

import X.C1DE0;
import X.C2256591DDy;
import X.InterfaceC2256481DDn;
import Y.ACListenerS40S0100000_2;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CompoundButton;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.core.content.ContextCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.ug.UGClipboardKevaUtil;
import com.bytedance.android.ug.UGClipboardUtils;
import com.bytedance.dux.duxswitch.DuxSwitch;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.AFLambdaS354S0000000_2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes23.dex */
public final class BottomClipboardPermissionDialog extends BottomSheetDialogFragment implements InterfaceC2256481DDn {
    public static final Companion Companion = new Companion();
    public Map<Integer, View> _$_findViewCache;
    public boolean isClick;
    public final int layoutId;

    @Override // X.InterfaceC2256481DDn
    public void executePadAdaptOperation() {
    }

    public final int getLayoutId() {
        return this.layoutId;
    }

    public final boolean isClick() {
        return this.isClick;
    }

    public BottomClipboardPermissionDialog() {
        this(-1);
    }

    public void _$_clearFindViewByIdCache() {
        this._$_findViewCache.clear();
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    public static final class Companion {
        public static void LIZ() {
            BottomClipboardPermissionDialogKt.LIZIZ = "";
            BottomClipboardPermissionDialogKt.LIZ = AFLambdaS354S0000000_2.get$arr$(101);
        }
    }

    private final void mobBottomClipboardDialogShow() {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_method", BottomClipboardPermissionDialogKt.LIZIZ);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("clipboard_permission_bottom_popup_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.backflow.clipboard.BottomClipboardPermissionDialog", "com.ss.android.ugc.aweme.backflow.clipboard.BottomClipboardPermissionDialog", "mobBottomClipboardDialogShow", "()V", "0");
    }

    @Override // X.InterfaceC2256481DDn
    public C2256591DDy getPadAdaptDialogConfig() {
        return new C2256591DDy(0, false, new C1DE0(4.0f, 4.0f, 4.0f, 0.0f), null, false, false, false, false, false, false, 4091);
    }

    @Override // androidx.fragment.app.DialogFragment
    public int getTheme() {
        if (Intrinsics.areEqual(BottomClipboardPermissionDialogKt.LIZIZ, "feed_popup")) {
            return R.style.__res_0x7f120aeb;
        }
        return R.style.__res_0x7f120aea;
    }

    public final void initUi() {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.zoj), new ACListenerS40S0100000_2(this, 1459));
        ((DuxSwitch) _$_findCachedViewById(R.id.zoj)).setChecked(UGClipboardUtils.INSTANCE.canReadClipboard());
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.iv_close), new ACListenerS40S0100000_2(this, 1460));
    }

    public final void initBackground() {
        Context context = getContext();
        if (context == null) {
            return;
        }
        if (Intrinsics.areEqual(BottomClipboardPermissionDialogKt.LIZIZ, "feed_popup")) {
            _$_findCachedViewById(R.id.dwb).setBackground(context.getResources().getDrawable(R.drawable.__res_0x7f08104f));
            _$_findCachedViewById(R.id.zn__res_0x7f0aa757).setBackground(context.getResources().getDrawable(R.drawable.__res_0x7f081052));
        } else {
            if (Intrinsics.areEqual(BottomClipboardPermissionDialogKt.LIZIZ, "privacy_settings")) {
                return;
            }
            _$_findCachedViewById(R.id.dwb).setBackground(context.getResources().getDrawable(R.drawable.__res_0x7f081050));
            _$_findCachedViewById(R.id.zn__res_0x7f0aa757).setBackground(context.getResources().getDrawable(R.drawable.__res_0x7f081051));
        }
    }

    public final void setClipboardIcon() {
        if (((CompoundButton) _$_findCachedViewById(R.id.zoj)).isChecked()) {
            AppCompatImageView appCompatImageView = (AppCompatImageView) _$_findCachedViewById(R.id.v3r);
            Context context = getContext();
            Intrinsics.checkNotNull(context);
            appCompatImageView.setImageDrawable(ContextCompat.getDrawable(context, R.drawable.__res_0x7f0826d0));
            return;
        }
        AppCompatImageView appCompatImageView2 = (AppCompatImageView) _$_findCachedViewById(R.id.v3r);
        Context context2 = getContext();
        Intrinsics.checkNotNull(context2);
        appCompatImageView2.setImageDrawable(ContextCompat.getDrawable(context2, R.drawable.__res_0x7f0826cf));
    }

    public final void setClick(boolean z) {
        this.isClick = z;
    }

    public BottomClipboardPermissionDialog(int i) {
        this.layoutId = i;
        this._$_findViewCache = new LinkedHashMap();
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialogFragment, androidx.appcompat.app.AppCompatDialogFragment, androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        Dialog dialogOnCreateDialog = super.onCreateDialog(bundle);
        Intrinsics.checkNotNullExpressionValue(dialogOnCreateDialog, "onCreateDialog(...)");
        dialogOnCreateDialog.setCanceledOnTouchOutside(true);
        return dialogOnCreateDialog;
    }

    public View _$_findCachedViewById(int i) {
        if (this._$_findViewCache == null) {
            this._$_findViewCache = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this._$_findViewCache.get(Integer.valueOf(i));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            View view = getView();
            if (view != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, i)) != null) {
                this._$_findViewCache.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    public final void mobBottomClipboardDialogClick(String str) {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_method", BottomClipboardPermissionDialogKt.LIZIZ);
        eventMapBuilderNewBuilder.appendParam("target", str);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("clipboard_permission_bottom_popup_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.backflow.clipboard.BottomClipboardPermissionDialog", "com.ss.android.ugc.aweme.backflow.clipboard.BottomClipboardPermissionDialog", "mobBottomClipboardDialogClick", "(Ljava/lang/String;)V", "0");
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialog) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        super.onDismiss(dialog);
        BottomClipboardPermissionDialogKt.LIZ.invoke(Boolean.valueOf(UGClipboardKevaUtil.LIZ().getBoolean("ug_read_clipboard_switch_state", false)));
        if (!this.isClick) {
            mobBottomClipboardDialogClick("popup_outside");
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        initBackground();
        initUi();
        setClipboardIcon();
        mobBottomClipboardDialogShow();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        int i = this.layoutId;
        if (i < 0) {
            i = R.layout.__res_0x7f0d06d1;
        }
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, i, viewGroup, false);
    }
}
