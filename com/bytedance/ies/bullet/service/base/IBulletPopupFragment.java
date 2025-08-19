package com.bytedance.ies.bullet.service.base;

import android.net.Uri;
import android.view.View;
import org.json.JSONObject;

/* loaded from: classes26.dex */
public interface IBulletPopupFragment {
    View constructContentView();

    String containerID();

    void init();

    void load(Uri uri);

    CharSequence provideTitleBarText();

    void reload();

    void sendEventToFE(String str, JSONObject jSONObject);
}
