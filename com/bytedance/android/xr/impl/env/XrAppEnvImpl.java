package com.bytedance.android.xr.impl.env;

import X.InterfaceC1817040xH9;
import X.InterfaceC1819490xL6;
import Y.ACListenerS109S0300000_36;
import Y.ACListenerS240S0200000_4;
import Y.ACListenerS558S0100000_36;
import android.app.Activity;
import android.content.DialogInterface;
import android.os.Build;
import com.bytedance.android.xr.fusion.XrAvCallActivity;
import com.bytedance.android.xr.impl.env.XrAppEnvImpl;
import com.bytedance.android.xr.log.XrRtcLogger;
import com.bytedance.android.xr.utils.XrHostInquireUtils;
import com.bytedance.android.xr.utils.XrHostUtils;
import com.bytedance.android.xr.xrsdk_api.base.env.IXrAppEnvApi;
import com.bytedance.android.xr.xrsdk_api.base.permission.PermissionRequestCallback;
import com.bytedance.android.xr.xrsdk_api.model.CallType;
import com.bytedance.android.xr.xrsdkapi.base.setting.XrSuccessSetting;
import com.bytedance.android.xrtc.host.context.XQContextImpl;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.dialog.DmtDialog;
import com.bytedance.ies.ezpermission.EzPermission;
import com.bytedance.ies.ezpermission.core.EzPermissionRequestBuilder;
import com.bytedance.ies.ezpermission.core.PermissionOnPermanentDeniedListener;
import com.bytedance.ies.ezpermission.core.PermissionResultListener;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.MonsterSingleTon;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import kotlin.Result;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes31.dex */
public final class XrAppEnvImpl implements IXrAppEnvApi {
    public static volatile XrAppEnvImpl LIZIZ;
    public boolean LIZ;

    public static XrAppEnvImpl LIZIZ() {
        if (LIZIZ == null) {
            synchronized (XrAppEnvImpl.class) {
                if (LIZIZ == null) {
                    LIZIZ = new XrAppEnvImpl();
                }
            }
        }
        return LIZIZ;
    }

    @Override // com.bytedance.android.xr.xrsdk_api.base.env.IXrAppEnvApi
    public final void LJIIIZ() {
        this.LIZ = false;
    }

    @Override // com.bytedance.android.xr.xrsdk_api.base.env.IXrAppEnvApi
    public final Class LJIIL() {
        return XrAvCallActivity.class;
    }

    @Override // com.bytedance.android.xr.xrsdk_api.base.env.IXrAppEnvApi
    public final boolean LIZLLL() {
        return XrHostInquireUtils.LIZ().LIZLLL();
    }

    @Override // com.bytedance.android.xr.xrsdk_api.base.env.IXrAppEnvApi
    public final boolean LJII() {
        return XrHostInquireUtils.LIZ().LJII();
    }

    public static IXrAppEnvApi LIZ() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IXrAppEnvApi.class, false);
        if (serviceFromMap != null) {
            return (IXrAppEnvApi) serviceFromMap;
        }
        return LIZIZ();
    }

    /* JADX WARN: Code restructure failed: missing block: B:8:0x001b, code lost:
    
        return com.ss.android.ugc.aweme.utils.ActivityStack.getTopActivity();
     */
    @Override // com.bytedance.android.xr.xrsdk_api.base.env.IXrAppEnvApi
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final android.app.Activity LJIIIIZZ() {
        /*
            r5 = this;
            android.app.Activity[] r4 = com.ss.android.ugc.aweme.utils.ActivityStack.getActivityStack()
            java.lang.String r0 = "getActivityStack(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r4, r0)
            int r3 = r4.length
            r2 = 0
        Lb:
            if (r2 >= r3) goto L17
            r1 = r4[r2]
            boolean r0 = r5.LIZJ(r1)
            if (r0 == 0) goto L1c
            if (r1 != 0) goto L1b
        L17:
            android.app.Activity r1 = com.ss.android.ugc.aweme.utils.ActivityStack.getTopActivity()
        L1b:
            return r1
        L1c:
            int r2 = r2 + 1
            goto Lb
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.xr.impl.env.XrAppEnvImpl.LJIIIIZZ():android.app.Activity");
    }

    @Override // com.bytedance.android.xr.xrsdk_api.base.env.IXrAppEnvApi
    public final boolean LJIIJ() {
        Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
        if (currentActivity == null) {
            return false;
        }
        String localClassName = currentActivity.getLocalClassName();
        Intrinsics.checkNotNullExpressionValue(localClassName, "getLocalClassName(...)");
        return StringsKt__StringsKt.contains$default((CharSequence) localClassName, (CharSequence) "com.bytedance.sdk.account.twice_verify.TwiceVerifyWebActivity", false, 2, (Object) null);
    }

    @Override // com.bytedance.android.xr.xrsdk_api.base.env.IXrAppEnvApi
    public final boolean LIZJ(Activity activity) {
        if (activity == null) {
            return false;
        }
        CallType.Call_TYPE_1V1.getValue();
        CallType.Call_TYPE_MULT.getValue();
        if (!activity.getClass().isAssignableFrom(XrAvCallActivity.class) && !activity.getClass().isAssignableFrom(XrAvCallActivity.class)) {
            return false;
        }
        return true;
    }

    @Override // com.bytedance.android.xr.xrsdk_api.base.env.IXrAppEnvApi
    public final void LJFF(String conversationId, Function1<? super Boolean, Unit> callback) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        Intrinsics.checkNotNullParameter(callback, "callback");
        InterfaceC1819490xL6 interfaceC1819490xL6 = XrHostUtils.LIZ;
        InterfaceC1817040xH9 interfaceC1817040xH9LJ = XrHostUtils.LJ();
        if (interfaceC1817040xH9LJ != null) {
            interfaceC1817040xH9LJ.LJFF(conversationId, callback);
        }
    }

    @Override // com.bytedance.android.xr.xrsdk_api.base.env.IXrAppEnvApi
    public final boolean LJIILIIL(Activity activity, String[] permissions) {
        Intrinsics.checkNotNullParameter(permissions, "permissions");
        if (activity == null) {
            return false;
        }
        return EzPermission.isAllGranted(activity, (String[]) Arrays.copyOf(permissions, permissions.length));
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x00e0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJ(android.app.Activity r11, com.bytedance.android.xr.xrsdk_api.base.permission.PermissionRequestCallback r12) {
        /*
            Method dump skipped, instructions count: 291
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.xr.impl.env.XrAppEnvImpl.LJ(android.app.Activity, com.bytedance.android.xr.xrsdk_api.base.permission.PermissionRequestCallback):void");
    }

    @Override // com.bytedance.android.xr.xrsdk_api.base.env.IXrAppEnvApi
    public final void LJI(Function0<Unit> onUserLogout, Function0<Unit> onUserLogin, Function0<Unit> onUserSwitched) {
        Intrinsics.checkNotNullParameter(onUserLogout, "onUserLogout");
        Intrinsics.checkNotNullParameter(onUserLogin, "onUserLogin");
        Intrinsics.checkNotNullParameter(onUserSwitched, "onUserSwitched");
        InterfaceC1819490xL6 interfaceC1819490xL6 = XrHostUtils.LIZ;
        XrHostUtils.LIZLLL().LJI(onUserLogout, onUserLogin, onUserSwitched);
    }

    @Override // com.bytedance.android.xr.xrsdk_api.base.env.IXrAppEnvApi
    public final void LJIIJJI(Activity activity, final String[] permissions, final PermissionRequestCallback permissionRequestCallback, final String des) {
        final Activity activity2 = activity;
        Intrinsics.checkNotNullParameter(activity2, "activity");
        Intrinsics.checkNotNullParameter(permissions, "permissions");
        Intrinsics.checkNotNullParameter(permissionRequestCallback, "permissionRequestCallback");
        Intrinsics.checkNotNullParameter(des, "des");
        if (EzPermission.isAllGranted(activity2, (String[]) Arrays.copyOf(permissions, permissions.length))) {
            if (Build.VERSION.SDK_INT >= 31 && XrSuccessSetting.LIZ().LIZ() == 1) {
                try {
                    LJ(activity2, permissionRequestCallback);
                    return;
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.a.x.im.env.xra2", "chavcalpe", "java/lang/Throwable", ProfileManager.VERSION);
                    return;
                }
            }
            permissionRequestCallback.onGranted();
            return;
        }
        final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        ArrayList arrayList = new ArrayList();
        for (String str : permissions) {
            arrayList.add(CollectionsKt__CollectionsKt.mutableListOf(str));
        }
        if (activity2.isFinishing()) {
            activity2 = XQContextImpl.LJIIIIZZ().LJ();
        }
        if (activity2 == null) {
            XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
            XrRtcLogger.LIZ.LJFF("XrAppEnvImpl", "validActivity null", null);
            return;
        }
        EzPermissionRequestBuilder ezPermissionRequestBuilderWith = EzPermission.with(activity2, new TokenCert("bpea-bpea_permission_av_call"));
        List[] listArr = (List[]) arrayList.toArray(new List[0]);
        ezPermissionRequestBuilderWith.permissions((List<String>[]) Arrays.copyOf(listArr, listArr.length));
        ezPermissionRequestBuilderWith.onPermanentDenied(new PermissionOnPermanentDeniedListener() { // from class: X.0xSz
            @Override // com.bytedance.ies.ezpermission.core.PermissionOnPermanentDeniedListener
            public final void onPermanentDenied(List<String> deniedList, Continuation<? super Boolean> continuation) {
                Intrinsics.checkNotNullParameter(deniedList, "deniedList");
                Intrinsics.checkNotNullParameter(continuation, "continuation");
                try {
                    if (des.length() == 0) {
                        Boolean bool = Boolean.FALSE;
                        Result.m1866constructorimpl(bool);
                        continuation.resumeWith(bool);
                        return;
                    }
                    Ref.BooleanRef booleanRef2 = new Ref.BooleanRef();
                    booleanRef.element = true;
                    DmtDialog.Builder builder = new DmtDialog.Builder(activity2);
                    builder.setMessage(des);
                    builder.setNegativeButton("取消", new ACListenerS240S0200000_4(booleanRef2, continuation, 0));
                    builder.setPositiveButton("设置权限", new ACListenerS109S0300000_36(booleanRef2, permissionRequestCallback, continuation, 0));
                    builder.setCancelable(false);
                    builder.setContentGravity(8388611);
                    builder.create().showDmtDialog();
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.x.im.env.XrAppEnvImpl$checkAvCallPermission$1", "onPermanentDenied", "java/lang/Exception", ProfileManager.VERSION);
                    permissionRequestCallback.onDenied();
                }
            }
        });
        ezPermissionRequestBuilderWith.request(new PermissionResultListener() { // from class: X.0xT0
            @Override // com.bytedance.ies.ezpermission.core.PermissionResultListener
            public final void onResult(boolean z, List<String> grantedList, List<String> deniedList) {
                Intrinsics.checkNotNullParameter(grantedList, "grantedList");
                Intrinsics.checkNotNullParameter(deniedList, "deniedList");
                if (z) {
                    permissionRequestCallback.onGranted();
                    return;
                }
                if (!booleanRef.element && des.length() > 0) {
                    DmtDialog.Builder builder = new DmtDialog.Builder(activity2);
                    builder.setMessage(des);
                    builder.setNegativeButton("取消", new ACListenerS558S0100000_36(permissionRequestCallback, 0));
                    final XrAppEnvImpl xrAppEnvImpl = this;
                    final Activity activity3 = activity2;
                    final String[] strArr = permissions;
                    final PermissionRequestCallback permissionRequestCallback2 = permissionRequestCallback;
                    final String str2 = des;
                    builder.setPositiveButton("设置权限", new DialogInterface.OnClickListener() { // from class: X.0xT1
                        @Override // android.content.DialogInterface.OnClickListener
                        public final void onClick(DialogInterface dialogInterface, int i) {
                            xrAppEnvImpl.LJIIJJI(activity3, strArr, permissionRequestCallback2, str2);
                        }
                    });
                    builder.create().showDefaultDialog();
                    return;
                }
                permissionRequestCallback.onDenied();
            }
        });
    }
}
