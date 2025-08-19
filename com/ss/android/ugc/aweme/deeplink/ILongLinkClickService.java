package com.ss.android.ugc.aweme.deeplink;

import com.google.gson.JsonObject;
import java.util.HashMap;

/* loaded from: classes12.dex */
public interface ILongLinkClickService {
    void addExtraClientParam(JsonObject jsonObject, HashMap<String, Object> map);

    void start();
}
