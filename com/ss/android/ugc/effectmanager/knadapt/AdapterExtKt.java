package com.ss.android.ugc.effectmanager.knadapt;

import X.AbstractC2317351FgY;
import X.C437000Gy7;
import android.accounts.NetworkErrorException;
import android.text.TextUtils;
import com.ss.android.ugc.effectmanager.common.EffectRequest;
import com.ss.android.ugc.effectmanager.common.exception.StatusCodeException;
import com.ss.android.ugc.effectmanager.common.listener.IJsonConverter;
import com.ss.android.ugc.effectmanager.common.network.EffectNetWorkerWrapper;
import com.ss.android.ugc.effectmanager.common.utils.CloseUtil;
import java.io.InputStream;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* loaded from: classes47.dex */
public final class AdapterExtKt {
    public static final <T extends AbstractC2317351FgY<?>> T execute(EffectNetWorkerWrapper effectNetWorkerWrapper, EffectRequest effectRequest, IJsonConverter jsonConverter, Class<T> cls) throws Exception {
        String errorMsg;
        Intrinsics.checkNotNullParameter(effectNetWorkerWrapper, "<this>");
        Intrinsics.checkNotNullParameter(jsonConverter, "jsonConverter");
        InputStream inputStreamExecute = effectNetWorkerWrapper.getIEffectNetWorker().execute(effectRequest);
        if (inputStreamExecute == null) {
            if (C437000Gy7.LIZ(effectNetWorkerWrapper.getContext())) {
                String errorMsg2 = null;
                if (effectRequest == null) {
                    errorMsg = null;
                } else {
                    errorMsg = effectRequest.getErrorMsg();
                }
                if (!TextUtils.isEmpty(errorMsg)) {
                    if (effectRequest != null) {
                        errorMsg2 = effectRequest.getErrorMsg();
                    }
                    throw new NetworkErrorException(errorMsg2);
                }
                throw new NetworkErrorException("Download error");
            }
            throw new Exception("network unavailable");
        }
        T t2 = (T) jsonConverter.convertJsonToObj(inputStreamExecute, cls);
        CloseUtil.close(inputStreamExecute);
        if (t2 != null) {
            int statusCode = t2.getStatusCode();
            if (statusCode == 0) {
                return t2;
            }
            throw new StatusCodeException(statusCode, t2.getResponseMessage());
        }
        throw new JSONException("Json convert fail");
    }

    public static final <T extends AbstractC2317351FgY<?>> T parse(EffectNetWorkerWrapper effectNetWorkerWrapper, EffectRequest effectRequest, InputStream inputStream, IJsonConverter jsonConverter, Class<T> cls) throws JSONException, StatusCodeException {
        Intrinsics.checkNotNullParameter(effectNetWorkerWrapper, "<this>");
        Intrinsics.checkNotNullParameter(jsonConverter, "jsonConverter");
        Intrinsics.checkNotNull(inputStream);
        T t2 = (T) jsonConverter.convertJsonToObj(inputStream, cls);
        if (t2 != null) {
            int statusCode = t2.getStatusCode();
            if (statusCode == 0) {
                return t2;
            }
            throw new StatusCodeException(statusCode, t2.getResponseMessage());
        }
        throw new JSONException("Json convert fail");
    }
}
