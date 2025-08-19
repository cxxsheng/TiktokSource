package com.minigame.merge.miniapp.debugv2.remote;

import X.C03D1;
import android.os.Looper;
import android.util.SparseArray;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import com.tt.miniapp.debug.remote.RemoteDebugAppData;
import java.util.Objects;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS342S0000000_44;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes40.dex */
public final class MiniGameRemoteDebugAppData extends RemoteDebugAppData {
    public final TransmitHandler LIZ;
    public final Lazy LIZIZ;

    public final SparseArray<C03D1> getMAppDataMap() {
        return (SparseArray) this.LIZIZ.getValue();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MiniGameRemoteDebugAppData(BdpAppContext context, Looper looper) {
        super(context, looper);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(looper, "looper");
        TransmitHandler transmitHandler = new TransmitHandler(looper);
        QmiHandler.setName2(transmitHandler, "MiniGameRemoteDebugAppData_<init>_mHandler");
        this.LIZ = transmitHandler;
        this.LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS342S0000000_44.get$arr$(84));
    }

    @Override // com.tt.miniapp.debug.remote.RemoteDebugAppData
    public final void interceptWebviewPublishData(final int i, String str, final String str2) {
        if (Intrinsics.areEqual(str, "custom_event_INIT_DATA_READY")) {
            BdpLogger.i("MiniGameRemoteDebugAppData", "parseAppRouteAppData", str2);
            if (str2 != null && str2.length() != 0) {
                this.LIZ.post(new Runnable() { // from class: X.18lm
                    public CallbackRunnable _d_p;

                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // java.lang.Runnable
                    public final void run() {
                        try {
                            JSONObject jSONObject = new JSONObject(str2);
                            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("params");
                            JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("data");
                            if (jSONObjectOptJSONObject2 == null && (jSONObjectOptJSONObject == null || (jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject("data")) == null)) {
                                return;
                            }
                            SparseArray<C03D1> mAppDataMap = this.getMAppDataMap();
                            int i2 = i;
                            mAppDataMap.put(i2, new Object(i2, jSONObjectOptJSONObject2) { // from class: X.03D1
                                public final int LIZ;
                                public final JSONObject LIZIZ;
                                public final String LIZJ;

                                public final Object[] LIZ() {
                                    return new Object[]{Integer.valueOf(this.LIZ), this.LIZIZ, this.LIZJ};
                                }

                                public final boolean equals(Object obj) {
                                    if (this == obj) {
                                        return true;
                                    }
                                    if (obj instanceof C03D1) {
                                        return CheckNpe.checkEqual(((C03D1) obj).LIZ(), LIZ());
                                    }
                                    return false;
                                }

                                public final int hashCode() {
                                    return Objects.hash(LIZ());
                                }

                                public final String toString() {
                                    return CheckNpe.toStringFormat("MiniGameRemoteDebugAppData$AppData:%s,%s,%s", LIZ());
                                }

                                {
                                    Intrinsics.checkNotNullParameter(jSONObjectOptJSONObject2, "data");
                                    this.LIZ = i2;
                                    this.LIZIZ = jSONObjectOptJSONObject2;
                                    this.LIZJ = "";
                                }
                            });
                            this.sendRenderViewDataToIde(i);
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.mi.me.m.deb2.rem.MiniGameRemoteDebugAppData$parseAppRouteAppData$1", "ru", "java/lang/Exception", ProfileManager.VERSION);
                            BdpLogger.e("MiniGameRemoteDebugAppData", "parseAppRouteAppData", e);
                        }
                    }
                });
            }
        }
    }
}
