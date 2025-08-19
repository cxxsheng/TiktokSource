package com.bytedance.caijing.sdk.biz.ccm.api.host;

import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public interface ICJWidgetAdapter {
    void changeWidgetEnabled(boolean z);

    void checkCanShowWidgetGuide(String str, String str2, String str3, String str4, Function2<? super Boolean, ? super String, Unit> function2);

    boolean checkWidgetInstalled();

    void clearUGWidgetListener(String str);

    void registerUGWidgetListener(String str, ICJDesktopWidgetListener iCJDesktopWidgetListener);

    void showWidgetGuide(String str, String str2, String str3, String str4, JSONObject jSONObject);
}
