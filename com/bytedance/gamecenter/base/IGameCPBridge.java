package com.bytedance.gamecenter.base;

import com.ss.android.download.api.model.DownloadShortInfo;
import kotlin.Pair;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public interface IGameCPBridge {
    boolean LIZ(JSONObject jSONObject);

    boolean LIZIZ(String str);

    void LJI(DownloadShortInfo downloadShortInfo, int i);

    Pair<String, Integer> LJIIIZ(String str, String str2, String str3);

    void LJIILLIIL(DownloadShortInfo downloadShortInfo);

    boolean LJIL(String str);

    boolean LJJ(String str, String str2, Double d);

    void LJJIFFI(String str);

    void updateDownloadStatus(JSONObject jSONObject);
}
