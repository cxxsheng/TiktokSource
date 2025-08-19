package com.ss.android.ugc.aweme.settings;

import io.reactivex.subjects.BehaviorSubject;
import org.json.JSONObject;

/* loaded from: classes12.dex */
public interface ICampaignAppSettingsApi {
    BehaviorSubject<JSONObject> onSendAppSettings();
}
