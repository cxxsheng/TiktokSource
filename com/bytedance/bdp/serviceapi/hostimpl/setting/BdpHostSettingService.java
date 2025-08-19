package com.bytedance.bdp.serviceapi.hostimpl.setting;

import com.bytedance.bdp.bdpbase.service.IBdpService;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public interface BdpHostSettingService extends IBdpService {
    boolean closeOpt();

    List<String> getExposeVids();

    JSONObject getSettingJson(String str);

    JSONArray getSettingJsonArray(String str);

    JSONObject getSettingJsonNoLog(String str);

    boolean setExposeVids(List<String> list);
}
