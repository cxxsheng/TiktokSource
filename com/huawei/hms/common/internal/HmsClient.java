package com.huawei.hms.common.internal;

import android.app.Activity;
import android.content.Context;
import android.os.Parcelable;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.huawei.hms.adapter.BaseAdapter;
import com.huawei.hms.common.internal.AnyClient;
import com.huawei.hms.common.internal.BaseHmsClient;
import com.huawei.hms.core.aidl.IMessageEntity;
import com.huawei.hms.support.log.HMSLog;
import java.lang.ref.WeakReference;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public abstract class HmsClient extends BaseHmsClient implements AnyClient {

    public static class BaseAdapterCallBack implements BaseAdapter.BaseCallBack {
        public final AnyClient.CallBack callback;
        public final WeakReference<HmsClient> hmsClient;

        private void updateSessionId(String str) {
            HmsClient hmsClient = this.hmsClient.get();
            if (hmsClient != null) {
                hmsClient.updateSessionId(str);
            }
        }

        @Override // com.huawei.hms.adapter.BaseAdapter.BaseCallBack
        public void onError(String str) {
            ResponseWrap responseWrap = new ResponseWrap(new ResponseHeader());
            if (responseWrap.fromJson(str)) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("receive msg ");
                sb.append(responseWrap);
                HMSLog.i("HmsClient", StringBuilderCache.release(sb));
                ResponseHeader responseHeader = responseWrap.getResponseHeader();
                updateSessionId(responseHeader.getSessionId());
                this.callback.onCallback(responseHeader, responseWrap.getBody());
                return;
            }
            this.callback.onCallback(new ResponseHeader(1, 907135000, "response header json error"), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(new JSONObject()));
        }

        public BaseAdapterCallBack(HmsClient hmsClient, AnyClient.CallBack callBack) {
            this.callback = callBack;
            this.hmsClient = new WeakReference<>(hmsClient);
        }

        private void doCallback(String str, String str2) {
            ResponseHeader responseHeader = new ResponseHeader();
            if (responseHeader.fromJson(str)) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("receive msg ");
                sb.append(responseHeader);
                HMSLog.i("HmsClient", StringBuilderCache.release(sb));
                updateSessionId(responseHeader.getSessionId());
                this.callback.onCallback(responseHeader, str2);
                return;
            }
            this.callback.onCallback(new ResponseHeader(1, 907135000, "response header json error"), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(new JSONObject()));
        }

        @Override // com.huawei.hms.adapter.BaseAdapter.BaseCallBack
        public void onComplete(String str, String str2, Parcelable parcelable) {
            if (parcelable == null) {
                doCallback(str, str2);
            } else {
                doCallback(str, str2, parcelable);
            }
        }

        private void doCallback(String str, String str2, Parcelable parcelable) {
            ResponseHeader responseHeader = new ResponseHeader();
            if (responseHeader.fromJson(str)) {
                responseHeader.setParcelable(parcelable);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("receive msg ");
                sb.append(responseHeader);
                HMSLog.i("HmsClient", StringBuilderCache.release(sb));
                updateSessionId(responseHeader.getSessionId());
                this.callback.onCallback(responseHeader, str2);
                return;
            }
            this.callback.onCallback(new ResponseHeader(1, 907135000, "response header json error"), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(new JSONObject()));
        }
    }

    public void updateSessionId(String str) {
        if (TextUtils.isEmpty(this.sessionId)) {
            this.sessionId = str;
        }
    }

    @Override // com.huawei.hms.common.internal.AnyClient
    public void post(IMessageEntity iMessageEntity, String str, AnyClient.CallBack callBack) {
        BaseAdapter baseAdapter;
        if (callBack == null) {
            HMSLog.e("HmsClient", "callback is invalid, discard.");
            return;
        }
        if ((iMessageEntity instanceof RequestHeader) && str != null) {
            if (!isConnected()) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("No connection now, the connection status:");
                sb.append(getConnectionStatus());
                HMSLog.i("HmsClient", StringBuilderCache.release(sb));
                if (getConnectionStatus() != 6) {
                    HMSLog.e("HmsClient", "post failed for not connected.");
                    callBack.onCallback(new ResponseHeader(1, 907135001, "Not Connected"), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(new JSONObject()));
                    return;
                } else {
                    HMSLog.i("HmsClient", "in timeout-disconnect status, need to bind again.");
                    bindCoreService();
                }
            }
            RequestHeader requestHeader = (RequestHeader) iMessageEntity;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("post msg ");
            sb2.append(requestHeader);
            HMSLog.i("HmsClient", StringBuilderCache.release(sb2));
            Activity cpActivity = getClientSettings().getCpActivity();
            if (cpActivity == null) {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("Activity is null for ");
                sb3.append(getClientSettings().getAppID());
                HMSLog.i("HmsClient", StringBuilderCache.release(sb3));
                baseAdapter = new BaseAdapter(this);
            } else {
                baseAdapter = new BaseAdapter(this, cpActivity);
            }
            baseAdapter.baseRequest(requestHeader.toJson(), str, requestHeader.getParcelable(), new BaseAdapterCallBack(this, callBack));
            return;
        }
        HMSLog.e("HmsClient", "arguments is invalid.");
        callBack.onCallback(new ResponseHeader(1, 907135000, "Args is invalid"), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(new JSONObject()));
    }

    public HmsClient(Context context, ClientSettings clientSettings, BaseHmsClient.OnConnectionFailedListener onConnectionFailedListener, BaseHmsClient.ConnectionCallbacks connectionCallbacks) {
        super(context, clientSettings, onConnectionFailedListener, connectionCallbacks);
    }
}
