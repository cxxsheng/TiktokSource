package com.bytedance.sdk.account.settings;

import com.bytedance.news.common.service.manager.IService;
import org.json.JSONObject;

/* loaded from: classes37.dex */
public interface ISettingsGetter extends IService {
    JSONObject getSettings(String str);
}
