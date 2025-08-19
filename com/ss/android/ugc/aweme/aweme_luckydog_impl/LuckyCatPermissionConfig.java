package com.ss.android.ugc.aweme.aweme_luckydog_impl;

import X.C1147990fs2;
import X.C1261570ipE;
import X.C818860VxZ;
import X.InterfaceC1159280gAF;
import X.InterfaceC1550930qLw;
import Y.ACListenerS40S0100000_2;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import androidx.core.app.ActivityCompat;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.bpea.basics.BaseCert;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ezpermission.EzPermission;
import com.bytedance.ies.ezpermission.core.EzPermissionRequestBuilder;
import com.bytedance.ies.ezpermission.core.PermissionResultListener;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.EnableUIActionAddFeMsgSetting;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.UIActionUtil;
import com.ss.android.ugc.aweme.utils.FactoryPermissionUtils;
import com.ss.android.ugc.aweme.utils.permission.AwemePermissionUtils;
import com.xiaomi.mipush.sdk.Constants;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.internal.AFLambdaS329S0000000_31;
import kotlin.jvm.internal.ArrayIteratorKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public final class LuckyCatPermissionConfig implements InterfaceC1159280gAF {
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS329S0000000_31.get$arr$(248));
    public final HashMap<String, InterfaceC1550930qLw> LIZIZ = new HashMap<>();

    /* loaded from: classes23.dex */
    public static final class RequestPermissionDialog extends Dialog {
        public View cancelView;
        public TextView contentView;
        public View goSettingView;
        public String permissionName;

        public void com_ss_android_ugc_aweme_aweme_luckydog_impl_LuckyCatPermissionConfig$RequestPermissionDialog__hide$___twin___() {
            super.hide();
        }

        public void com_ss_android_ugc_aweme_aweme_luckydog_impl_LuckyCatPermissionConfig$RequestPermissionDialog__onStart$___twin___() {
            INVOKESPECIAL_com_ss_android_ugc_aweme_aweme_luckydog_impl_LuckyCatPermissionConfig$RequestPermissionDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(this);
        }

        public void com_ss_android_ugc_aweme_aweme_luckydog_impl_LuckyCatPermissionConfig$RequestPermissionDialog__onStop$___twin___() {
            super.onStop();
        }

        @Override // android.app.Dialog
        public void hide() {
            com_ss_android_ugc_aweme_aweme_luckydog_impl_LuckyCatPermissionConfig$RequestPermissionDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(this);
        }

        @Override // android.app.Dialog
        public void onStart() {
            com_ss_android_ugc_aweme_aweme_luckydog_impl_LuckyCatPermissionConfig$RequestPermissionDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(this);
        }

        @Override // android.app.Dialog
        public void onStop() {
            com_ss_android_ugc_aweme_aweme_luckydog_impl_LuckyCatPermissionConfig$RequestPermissionDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(this);
        }

        public final View getCancelView() {
            View view = this.cancelView;
            if (view != null) {
                return view;
            }
            Intrinsics.throwUninitializedPropertyAccessException("cancelView");
            return null;
        }

        public final TextView getContentView() {
            TextView textView = this.contentView;
            if (textView != null) {
                return textView;
            }
            Intrinsics.throwUninitializedPropertyAccessException("contentView");
            return null;
        }

        public final View getGoSettingView() {
            View view = this.goSettingView;
            if (view != null) {
                return view;
            }
            Intrinsics.throwUninitializedPropertyAccessException("goSettingView");
            return null;
        }

        public final void goSetting() {
            FactoryPermissionUtils.openSettingActivity(getContext());
            dismiss();
        }

        public final void setCancelView(View view) {
            Intrinsics.checkNotNullParameter(view, "<set-?>");
            this.cancelView = view;
        }

        public final void setContentView(TextView textView) {
            Intrinsics.checkNotNullParameter(textView, "<set-?>");
            this.contentView = textView;
        }

        public final void setGoSettingView(View view) {
            Intrinsics.checkNotNullParameter(view, "<set-?>");
            this.goSettingView = view;
        }

        public static void INVOKESPECIAL_com_ss_android_ugc_aweme_aweme_luckydog_impl_LuckyCatPermissionConfig$RequestPermissionDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(Dialog dialog) {
            if (EnableUIActionAddFeMsgSetting.enable) {
                UIActionUtil.INSTANCE.callStartDialog(dialog);
            }
            super.onStart();
        }

        public static void com_ss_android_ugc_aweme_aweme_luckydog_impl_LuckyCatPermissionConfig$RequestPermissionDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(RequestPermissionDialog requestPermissionDialog) {
            if (C1261570ipE.LIZIZ()) {
                C818860VxZ.LIZ.LIZ(requestPermissionDialog, false);
            }
            requestPermissionDialog.com_ss_android_ugc_aweme_aweme_luckydog_impl_LuckyCatPermissionConfig$RequestPermissionDialog__hide$___twin___();
        }

        public static void com_ss_android_ugc_aweme_aweme_luckydog_impl_LuckyCatPermissionConfig$RequestPermissionDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(RequestPermissionDialog requestPermissionDialog) {
            if (C1261570ipE.LIZIZ()) {
                C818860VxZ.LIZ.LIZ(requestPermissionDialog, true);
            }
            requestPermissionDialog.com_ss_android_ugc_aweme_aweme_luckydog_impl_LuckyCatPermissionConfig$RequestPermissionDialog__onStart$___twin___();
        }

        public static void com_ss_android_ugc_aweme_aweme_luckydog_impl_LuckyCatPermissionConfig$RequestPermissionDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(RequestPermissionDialog requestPermissionDialog) {
            if (C1261570ipE.LIZIZ()) {
                C818860VxZ.LIZ.LIZ(requestPermissionDialog, false);
            }
            requestPermissionDialog.com_ss_android_ugc_aweme_aweme_luckydog_impl_LuckyCatPermissionConfig$RequestPermissionDialog__onStop$___twin___();
        }

        @Override // android.app.Dialog
        public void onCreate(Bundle bundle) {
            super.onCreate(bundle);
            setContentView(R.layout.__res_0x7f0d04d7);
            View viewFindViewById = findViewById(R.id.vu6);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            setCancelView(viewFindViewById);
            View viewFindViewById2 = findViewById(R.id.vu8);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
            setGoSettingView(viewFindViewById2);
            View viewFindViewById3 = findViewById(R.id.vu7);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
            setContentView((TextView) viewFindViewById3);
            String string = getContext().getString(R.string.__res_0x7f1130db);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            String str = String.format(string, Arrays.copyOf(new Object[]{AppContextManager.INSTANCE.getStringAppName(), this.permissionName}, 2));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            getContentView().setText(str);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(getCancelView(), new ACListenerS40S0100000_2(this, 1457));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(getGoSettingView(), new ACListenerS40S0100000_2(this, 1458));
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public RequestPermissionDialog(Context context, String name) {
            super(context, android.R.style.Theme.Translucent.NoTitleBar);
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(name, "name");
            this.permissionName = name;
        }
    }

    @Override // X.InterfaceC1159280gAF
    public final boolean hasPermission(Context context, String str) {
        if (context == null || str == null) {
            return false;
        }
        return EzPermission.isAllGranted(context, str);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC1159280gAF
    public final void LIZ(Activity activity, String[] strArr, final InterfaceC1550930qLw interfaceC1550930qLw) {
        if (activity != null && strArr != null) {
            Iterator it = ArrayIteratorKt.iterator(strArr);
            while (it.hasNext()) {
                Object next = it.next();
                if (!this.LIZIZ.containsKey(next) && interfaceC1550930qLw != null) {
                    this.LIZIZ.put(next, interfaceC1550930qLw);
                }
            }
            EzPermissionRequestBuilder ezPermissionRequestBuilderWith = EzPermission.with(activity, (BaseCert) this.LIZ.getValue());
            ezPermissionRequestBuilderWith.permissions(ArraysKt___ArraysKt.toList(strArr));
            ezPermissionRequestBuilderWith.request(new PermissionResultListener() { // from class: X.0qLv
                @Override // com.bytedance.ies.ezpermission.core.PermissionResultListener
                public final void onResult(boolean z, List<String> list, List<String> deniedList) {
                    String str;
                    Intrinsics.checkNotNullParameter(list, "<unused var>");
                    Intrinsics.checkNotNullParameter(deniedList, "deniedList");
                    if (z) {
                        InterfaceC1550930qLw interfaceC1550930qLw2 = interfaceC1550930qLw;
                        if (interfaceC1550930qLw2 != null) {
                            interfaceC1550930qLw2.onGranted();
                            return;
                        }
                        return;
                    }
                    if (!deniedList.isEmpty()) {
                        str = deniedList.get(0);
                    } else {
                        str = "";
                    }
                    InterfaceC1550930qLw interfaceC1550930qLw3 = interfaceC1550930qLw;
                    if (interfaceC1550930qLw3 == null) {
                        return;
                    }
                    interfaceC1550930qLw3.onDenied(str);
                }
            });
            return;
        }
        C1147990fs2.LIZLLL("LuckyCatPermissionConfig", "requestPermissions activity is null");
    }

    @Override // X.InterfaceC1159280gAF
    public final void onRequestPermissionsResult(Activity activity, String[] strArr, int[] iArr) {
        boolean z;
        InterfaceC1550930qLw interfaceC1550930qLw;
        if (activity instanceof FragmentActivity) {
            AwemePermissionUtils.onRequestPermissionsResult(activity, 1001, strArr, iArr);
            return;
        }
        if (strArr != null && strArr.length != 0) {
            StringBuilder sb = new StringBuilder();
            StringBuilder sb2 = new StringBuilder();
            int length = strArr.length;
            for (int i = 0; i < length; i++) {
                try {
                    String str = strArr[i];
                    Intrinsics.checkNotNull(iArr);
                    if (iArr[i] == 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (this.LIZIZ.containsKey(str) && (interfaceC1550930qLw = this.LIZIZ.get(str)) != null) {
                        if (!z) {
                            if (!TextUtils.isEmpty(sb)) {
                                sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                            } else {
                                sb2.append(str);
                            }
                            sb.append(str);
                            interfaceC1550930qLw.onDenied(str);
                        } else {
                            interfaceC1550930qLw.onGranted();
                        }
                        this.LIZIZ.remove(str);
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.awe1.luc52", "oreper4res", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
            if (!TextUtils.isEmpty(sb) && !TextUtils.isEmpty(sb2)) {
                String string = sb2.toString();
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                String string2 = sb.toString();
                Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
                if (activity != null && !activity.isFinishing() && !ActivityCompat.shouldShowRequestPermissionRationale(activity, string)) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(new RequestPermissionDialog(activity, string2));
                }
            }
        }
    }
}
