package com.bytedance.android.shopping.api.host;

import android.content.Context;
import java.util.Map;

/* loaded from: classes53.dex */
public interface IECCertService {
    void startCertFlow(Context context, Map<String, ? extends Object> map, ICertResultCallback iCertResultCallback);

    void startFaceAuth(Context context, Map<String, ? extends Object> map, ICertResultCallback iCertResultCallback);
}
