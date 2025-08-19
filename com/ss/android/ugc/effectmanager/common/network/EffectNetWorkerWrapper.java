package com.ss.android.ugc.effectmanager.common.network;

import O.O;
import X.C437000Gy7;
import android.accounts.NetworkErrorException;
import android.content.Context;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.effectmanager.common.EffectRequest;
import com.ss.android.ugc.effectmanager.common.exception.StatusCodeException;
import com.ss.android.ugc.effectmanager.common.listener.IEffectNetWorker;
import com.ss.android.ugc.effectmanager.common.listener.IJsonConverter;
import com.ss.android.ugc.effectmanager.common.logger.EPLog;
import com.ss.android.ugc.effectmanager.common.model.BaseNetResponse;
import com.ss.android.ugc.effectmanager.common.utils.CloseUtil;
import java.io.InputStream;
import org.json.JSONException;

/* loaded from: classes47.dex */
public class EffectNetWorkerWrapper {
    public Context mContext;
    public IEffectNetWorker mIEffectNetWorker;

    public Context getContext() {
        return this.mContext;
    }

    public IEffectNetWorker getIEffectNetWorker() {
        return this.mIEffectNetWorker;
    }

    public void setIEffectNetWorker(IEffectNetWorker iEffectNetWorker) {
        this.mIEffectNetWorker = iEffectNetWorker;
    }

    private void logRequestedUrl(EffectRequest effectRequest) {
        try {
            EPLog.INSTANCE.d("EffectNetWorker", O.C("request url: ", effectRequest.getUrl().replaceAll("&?device_info=[^&]*", "")));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.eff2.com.n.EffectNetWorkerWrapper", "logRequestedUrl", "java/lang/Exception", ProfileManager.VERSION);
            EPLog.INSTANCE.e("EffectNetWorker", "error in print url", e);
        }
    }

    public InputStream execute(EffectRequest effectRequest) {
        logRequestedUrl(effectRequest);
        InputStream inputStreamExecute = this.mIEffectNetWorker.execute(effectRequest);
        if (inputStreamExecute == null) {
            if (C437000Gy7.LIZ(this.mContext)) {
                if (TextUtils.isEmpty(effectRequest.getErrorMsg())) {
                    throw new RuntimeException("Download error");
                }
                throw new RuntimeException(effectRequest.getErrorMsg());
            }
            throw new RuntimeException("network unavailable");
        }
        return inputStreamExecute;
    }

    public EffectNetWorkerWrapper(IEffectNetWorker iEffectNetWorker, Context context) {
        this.mIEffectNetWorker = iEffectNetWorker;
        this.mContext = context;
    }

    public <T extends BaseNetResponse> T execute(EffectRequest effectRequest, IJsonConverter iJsonConverter, Class<T> cls) throws Exception {
        logRequestedUrl(effectRequest);
        InputStream inputStreamExecute = this.mIEffectNetWorker.execute(effectRequest);
        if (inputStreamExecute == null) {
            if (C437000Gy7.LIZ(this.mContext)) {
                if (TextUtils.isEmpty(effectRequest.getErrorMsg())) {
                    throw new NetworkErrorException("Download error");
                }
                throw new NetworkErrorException(effectRequest.getErrorMsg());
            }
            throw new Exception("network unavailable");
        }
        T t2 = (T) iJsonConverter.convertJsonToObj(inputStreamExecute, cls);
        CloseUtil.close(inputStreamExecute);
        if (t2 != null) {
            int status_code = t2.getStatus_code();
            if (status_code == 0) {
                return t2;
            }
            throw new StatusCodeException(status_code, t2.getMessage());
        }
        throw new JSONException("Json convert fail");
    }

    public <T extends BaseNetResponse> T parse(EffectRequest effectRequest, InputStream inputStream, IJsonConverter iJsonConverter, Class<T> cls) throws JSONException, StatusCodeException {
        T t2 = (T) iJsonConverter.convertJsonToObj(inputStream, cls);
        if (t2 != null) {
            int status_code = t2.getStatus_code();
            if (status_code == 0) {
                return t2;
            }
            throw new StatusCodeException(status_code, t2.getMessage());
        }
        throw new JSONException("Json convert fail");
    }
}
