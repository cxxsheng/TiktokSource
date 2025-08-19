package com.ss.android.ugc.aweme.shortvideo;

import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.app.api.Api;
import com.ss.android.ugc.aweme.tools.AVApi;

/* loaded from: classes2.dex */
public class AVApiImpl implements AVApi {
    public static AVApiImpl LIZJ() {
        return new AVApiImpl();
    }

    @Override // com.ss.android.ugc.aweme.tools.AVApi
    public final String LIZIZ() {
        return Api.LIZIZ;
    }

    public static AVApi LIZ() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(AVApi.class, false);
        if (serviceFromMap != null) {
            return (AVApi) serviceFromMap;
        }
        return new AVApiImpl();
    }
}
