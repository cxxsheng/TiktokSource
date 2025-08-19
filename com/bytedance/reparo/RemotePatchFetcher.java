package com.bytedance.reparo;

import X.C0IH3;
import android.app.Application;
import android.text.TextUtils;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.reparo.core.exception.PatchException;
import com.bytedance.reparo.model.PatchFetchInfo;
import com.bytedance.reparo.model.Response;
import com.google.gson.Gson;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes47.dex */
public final class RemotePatchFetcher {
    public final IReparoConfig LIZ;
    public final Application LIZIZ;

    public final List<PatchFetchInfo> LIZ(String str) throws IllegalAccessException {
        if (!TextUtils.isEmpty(str)) {
            Response response = (Response) GsonProtectorUtils.fromJson(new Gson(), str, Response.class);
            if (TextUtils.equals("success", response.message)) {
                List<PatchFetchInfo> list = response.data.patch;
                if (list == null) {
                    return new ArrayList();
                }
                return list;
            }
            throw new IllegalAccessException(String.format("an error occurred on this interface, response is %s", str));
        }
        throw new ResponseNullException("response is null");
    }

    public class ResponseNullException extends PatchException {
        public ResponseNullException(String str) {
            super(str, 0);
        }
    }

    public RemotePatchFetcher(Application application, C0IH3 c0ih3) {
        this.LIZIZ = application;
        this.LIZ = c0ih3;
    }
}
