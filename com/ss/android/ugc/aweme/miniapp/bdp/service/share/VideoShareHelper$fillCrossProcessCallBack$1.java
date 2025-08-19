package com.ss.android.ugc.aweme.miniapp.bdp.service.share;

import android.os.Bundle;
import android.os.SystemClock;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.serviceapi.hostimpl.share.BdpShareCallback;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.tt.miniapphost.process.callback.IpcCallback;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes30.dex */
public final class VideoShareHelper$fillCrossProcessCallBack$1 extends IpcCallback {
    public final /* synthetic */ BdpShareCallback LIZ;
    public final /* synthetic */ BdpShareCallback LIZIZ;

    @Override // com.tt.miniapphost.process.callback.IpcCallback
    public final void onIpcConnectError() {
        BdpLogger.e("VideoShareHelper", "onIpcConnectError");
        BdpShareCallback bdpShareCallback = this.LIZ;
        if (bdpShareCallback != null) {
            bdpShareCallback.onFail("ipc fail", null);
        }
        BdpShareCallback bdpShareCallback2 = this.LIZIZ;
        if (bdpShareCallback2 != null) {
            bdpShareCallback2.onFail("ipc fail", null);
        }
    }

    @Override // com.tt.miniapphost.process.callback.IpcCallback
    public final void onIpcCallback(Bundle bundle) throws JSONException {
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
        if (this.LIZ != null) {
            if (bundle == null) {
                BdpLogger.e("VideoShareHelper", "callbackData return null,callback failed");
                this.LIZ.onFail(null, null);
                BdpShareCallback bdpShareCallback = this.LIZIZ;
                if (bdpShareCallback != null) {
                    bdpShareCallback.onFail(null, null);
                    return;
                }
                return;
            }
            if (bundle.containsKey("proxy_result")) {
                boolean z = bundle.getBoolean("proxy_result");
                String string = bundle.getString("extra_data");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onProxyResult: ");
                sb.append(z);
                sb.append(", extraData = ");
                sb.append(string);
                BdpLogger.i("VideoShareHelper", StringBuilderCache.release(sb));
                if (!z) {
                    if (Intrinsics.areEqual(string, "isRecording")) {
                        BdpShareCallback bdpShareCallback2 = this.LIZIZ;
                        if (bdpShareCallback2 == null) {
                            return;
                        }
                        bdpShareCallback2.onFail("", null);
                        return;
                    }
                    this.LIZ.onFail("", null);
                    BdpShareCallback bdpShareCallback3 = this.LIZIZ;
                    if (bdpShareCallback3 == null) {
                        return;
                    }
                    bdpShareCallback3.onFail("", null);
                    return;
                }
                BdpShareCallback bdpShareCallback4 = this.LIZ;
                VideoShareHelper.LIZ.getClass();
                if (string == null) {
                    strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = null;
                } else {
                    try {
                        JSONObject jSONObject = new JSONObject(string);
                        jSONObject.put("duration", SystemClock.elapsedRealtime() - VideoShareHelper.LIZIZ);
                        strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
                    } catch (JSONException e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.m.bd.se.sha.vid120", "addDurationToResult", "org/json/JSONException", ProfileManager.VERSION);
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("addDurationToResult, failed, res=");
                        sb2.append(string);
                        BdpLogger.e("VideoShareHelper", StringBuilderCache.release(sb2));
                        strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = string;
                    }
                }
                bdpShareCallback4.onSuccess(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, null);
                BdpShareCallback bdpShareCallback5 = this.LIZIZ;
                if (bdpShareCallback5 == null) {
                    return;
                }
                bdpShareCallback5.onSuccess(string, null);
                return;
            }
            BdpLogger.i("VideoShareHelper", "onProxyResultCallback, callback cancel");
            this.LIZ.onCancel("");
            BdpShareCallback bdpShareCallback6 = this.LIZIZ;
            if (bdpShareCallback6 == null) {
                return;
            }
            bdpShareCallback6.onCancel("");
        }
    }

    public VideoShareHelper$fillCrossProcessCallBack$1(BdpShareCallback bdpShareCallback, BdpShareCallback bdpShareCallback2) {
        this.LIZ = bdpShareCallback;
        this.LIZIZ = bdpShareCallback2;
    }
}
