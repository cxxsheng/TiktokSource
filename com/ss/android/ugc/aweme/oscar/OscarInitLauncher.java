package com.ss.android.ugc.aweme.oscar;

import X.C0G0J;
import X.C0WNU;
import X.C1258400ik7;
import android.text.TextUtils;
import com.bytedance.applog.AppLog;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.oscar.channel.CmdManager;
import com.ss.android.deviceregister.DeviceRegisterManager;
import com.ss.android.ugc.aweme.oscar.OscarInitLauncher;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.effectmanager.common.model.BaseNetResponse;
import com.vivo.push.BuildConfig;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS318S0000000_20;
import kotlin.jvm.internal.AFLambdaS321S0000000_23;
import kotlin.jvm.internal.AFLambdaS325S0000000_27;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes21.dex */
public final class OscarInitLauncher {
    public static String LIZ;
    public static boolean LIZJ;
    public static String LIZLLL;
    public static int LJFF;
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS321S0000000_23.get$arr$(771));
    public static final Lazy LJ = C0G0J.LIZ(AFLambdaS318S0000000_20.get$arr$(BuildConfig.VERSION_CODE));
    public static final String[] LJI = {"android.media.projection.MediaProjectionManager.getMediaProjection", "android.media.projection.MediaProjectionManager.createScreenCaptureIntent", "android.media.projection.MediaProjection.stop", "android.hardware.display.VirtualDisplay.release"};
    public static final Lazy LJII = C0G0J.LIZ(AFLambdaS325S0000000_27.get$arr$(1325));
    public static final C1258400ik7 LJIIIIZZ = new DeviceRegisterManager.OnDeviceConfigUpdateListener() { // from class: X.0ik7
        @Override // com.ss.android.deviceregister.DeviceRegisterManager.OnDeviceConfigUpdateListener
        public final void onDidLoadLocally(boolean z) {
            if (!TextUtils.isEmpty(AppLog.getDid()) && !Intrinsics.areEqual(AppLog.getDid(), "null") && !OscarInitLauncher.LIZJ) {
                CmdManager cmdManager = CmdManager.LJJI;
                String did = AppLog.getDid();
                String did2 = AppLog.getDid();
                cmdManager.getClass();
                CmdManager.LJI(did, did2);
                OscarInitLauncher.LIZ().post(new Runnable() { // from class: X.0iyy
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        C823920WDr.LIZ("连接caseai websocket成功");
                    }
                });
                OscarInitLauncher.LIZJ = true;
            }
        }

        @Override // com.ss.android.deviceregister.DeviceRegisterManager.OnDeviceConfigUpdateListener
        public final void onDeviceRegistrationInfoChanged(String str, String str2) {
            if (!TextUtils.isEmpty(str) && !OscarInitLauncher.LIZJ) {
                OscarInitLauncher.LIZLLL = str;
                CmdManager.LJJI.getClass();
                CmdManager.LJI(str, str);
                OscarInitLauncher.LIZ().post(new Runnable() { // from class: X.0iyx
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        C823920WDr.LIZ("连接caseai websocket成功");
                    }
                });
                OscarInitLauncher.LIZJ = true;
            }
        }

        @Override // com.ss.android.deviceregister.DeviceRegisterManager.OnDeviceConfigUpdateListener
        public final void onRemoteConfigUpdate(boolean z, boolean z2) {
            if (!TextUtils.isEmpty(AppLog.getDid()) && !Intrinsics.areEqual(AppLog.getDid(), "null") && !OscarInitLauncher.LIZJ) {
                CmdManager cmdManager = CmdManager.LJJI;
                String did = AppLog.getDid();
                String did2 = AppLog.getDid();
                cmdManager.getClass();
                CmdManager.LJI(did, did2);
                OscarInitLauncher.LIZ().post(new Runnable() { // from class: X.0iyz
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        C823920WDr.LIZ("连接caseai websocket成功");
                    }
                });
                OscarInitLauncher.LIZJ = true;
            }
        }
    };

    public static final class TosUrl extends BaseNetResponse {
        public int code;
        public String data = "";
        public boolean success;

        public final int getCode() {
            return this.code;
        }

        public final String getData() {
            return this.data;
        }

        public final boolean getSuccess() {
            return this.success;
        }

        @Override // com.ss.android.ugc.effectmanager.common.model.BaseNetResponse
        public String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("TosUrl(success=");
            sb.append(this.success);
            sb.append(", data='");
            sb.append(this.data);
            sb.append("', code=");
            sb.append(this.code);
            sb.append("})");
            return StringBuilderCache.release(sb);
        }

        public final void setCode(int i) {
            this.code = i;
        }

        public final void setSuccess(boolean z) {
            this.success = z;
        }

        public final void setData(String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            this.data = str;
        }
    }

    public static C0WNU LIZ() {
        return (C0WNU) LJ.getValue();
    }
}
