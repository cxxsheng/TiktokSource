package com.ss.android.ugc.gamora.editor.toolbar.util;

import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.timon.permission.storage.TimonMedia;
import com.bytedance.timon.permission.storage.callback.TimonMediaCallback;
import com.ss.android.ugc.aweme.setting.StoragePermissionUseTimonOpt;
import com.ss.android.ugc.aweme.shortvideo.permission.AdoptStoragePermissionAboveR;
import com.ss.android.ugc.aweme.shortvideo.permission.CreativePermissionManager;
import com.ss.android.ugc.aweme.target.adapt.TargetSdkAdaptKt;
import com.ss.android.ugc.aweme.utils.PermissionUtils;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS316S0000000_18;
import kotlin.jvm.internal.ALambdaS849S0100000_18;
import kotlin.jvm.internal.ALambdaS895S0100000_11;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class CheckStoragePermissionKt {
    public static final void LIZ(final FragmentActivity context, final Function0<Unit> onGrantedAction, final Function0<Unit> onDeniedAction, final Function0<Unit> onForbiddenAction) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(onGrantedAction, "onGrantedAction");
        Intrinsics.checkNotNullParameter(onDeniedAction, "onDeniedAction");
        Intrinsics.checkNotNullParameter(onForbiddenAction, "onForbiddenAction");
        if (StoragePermissionUseTimonOpt.INSTANCE.isOpen()) {
            TimonMedia.withWritePermission(context, "editor_save_media", new TimonMediaCallback<Unit>() { // from class: X.0KxM
                /* JADX WARN: Removed duplicated region for block: B:18:0x0074  */
                @Override // com.bytedance.timon.permission.storage.callback.TimonMediaCallback
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final void LIZ(int r14, kotlin.Unit r15, java.lang.String r16) {
                    /*
                        r13 = this;
                        com.bytedance.timon.permission.storage.constant.ResultCode r0 = com.bytedance.timon.permission.storage.constant.ResultCode.RESULT_OK
                        int r0 = r0.getValue()
                        if (r14 != r0) goto Le
                        kotlin.jvm.functions.Function0<kotlin.Unit> r0 = r2
                        r0.invoke()
                    Ld:
                        return
                    Le:
                        com.bytedance.timon.permission.storage.constant.ResultCode r0 = com.bytedance.timon.permission.storage.constant.ResultCode.DeniedPermission
                        int r0 = r0.getValue()
                        if (r14 != r0) goto Ld
                        androidx.fragment.app.FragmentActivity r9 = r1
                        r1 = 102609(0x190d1, float:1.43786E-40)
                        boolean r0 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r1, r9)
                        java.lang.String r3 = "android.permission.WRITE_EXTERNAL_STORAGE"
                        if (r0 != 0) goto L74
                        r0 = 1
                        java.lang.Object[] r10 = new java.lang.Object[r0]
                        r4 = 0
                        r10[r4] = r3
                        boolean r0 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r1, r9, r10)
                        if (r0 != 0) goto L74
                        com.bytedance.helios.statichook.api.HeliosApiHook r5 = new com.bytedance.helios.statichook.api.HeliosApiHook
                        r5.<init>()
                        com.bytedance.helios.statichook.api.ExtraInfo r12 = new com.bytedance.helios.statichook.api.ExtraInfo
                        java.lang.String r0 = "(Ljava/lang/String;)Z"
                        r12.<init>(r4, r0)
                        r2 = -663618449(0xffffffffd871fc6f, float:-1.06426599E15)
                        java.lang.String r1 = java.lang.String.valueOf(r2)
                        java.lang.String r0 = "auto_cert_"
                        java.lang.String r0 = r0.concat(r1)
                        r12.proxyCallerToken = r0
                        r12.setHashTokenValue(r2)
                        r12.psm = r4
                        r6 = 102609(0x190d1, float:1.43786E-40)
                        java.lang.String r7 = "androidx/fragment/app/FragmentActivity"
                        java.lang.String r8 = "shouldShowRequestPermissionRationale"
                        java.lang.String r11 = "boolean"
                        com.bytedance.helios.statichook.api.Result r1 = r5.preInvoke(r6, r7, r8, r9, r10, r11, r12)
                        boolean r0 = r1.isIntercept()
                        if (r0 == 0) goto L74
                        java.lang.Object r0 = r1.getReturnValue()
                        java.lang.Boolean r0 = (java.lang.Boolean) r0
                        boolean r0 = r0.booleanValue()
                    L6c:
                        if (r0 == 0) goto L79
                        kotlin.jvm.functions.Function0<kotlin.Unit> r0 = r3
                        r0.invoke()
                        return
                    L74:
                        boolean r0 = r9.shouldShowRequestPermissionRationale(r3)
                        goto L6c
                    L79:
                        kotlin.jvm.functions.Function0<kotlin.Unit> r0 = r4
                        r0.invoke()
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C538450KxM.LIZ(int, java.lang.Object, java.lang.String):void");
                }
            }, AFLambdaS316S0000000_18.get$arr$(913));
            return;
        }
        if (!TargetSdkAdaptKt.needAdaptToTarget33() && !AdoptStoragePermissionAboveR.LIZ()) {
            if (!CreativePermissionManager.LJFF(9, context)) {
                PermissionUtils.LIZLLL(context, new String[]{"android.permission.WRITE_EXTERNAL_STORAGE"}, 9, new ALambdaS849S0100000_18(onGrantedAction, (Function0<Unit>) 961), new ALambdaS895S0100000_11(onDeniedAction, 98), new Function2<Bundle, List<? extends String>, Unit>() { // from class: com.ss.android.ugc.gamora.editor.toolbar.util.CheckStoragePermissionKt$checkStoragePermission$5
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Unit invoke(Bundle bundle, List<? extends String> list) {
                        Intrinsics.checkNotNullParameter(list, "<unused var>");
                        onForbiddenAction.invoke();
                        return Unit.INSTANCE;
                    }
                });
                return;
            } else {
                onGrantedAction.invoke();
                return;
            }
        }
        onGrantedAction.invoke();
    }
}
