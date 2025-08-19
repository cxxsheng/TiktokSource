package com.ss.android.download.api.config;

import com.ss.android.download.api.model.DownloadEventModel;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public interface DownloadEventInterceptFactory {
    void interceptDownloadEvent(DownloadEventModel downloadEventModel, int i, JSONObject jSONObject);
}
