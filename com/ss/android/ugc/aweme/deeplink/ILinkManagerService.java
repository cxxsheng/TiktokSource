package com.ss.android.ugc.aweme.deeplink;

import android.net.Uri;
import com.google.gson.JsonObject;
import java.util.HashMap;

/* loaded from: classes20.dex */
public interface ILinkManagerService {
    void addExtraParam(JsonObject jsonObject, HashMap<String, Object> map);

    void addExtraParamByNewFeed(JsonObject jsonObject, HashMap<String, Object> map);

    JsonObject getColdStartExtraParam();

    JsonObject getNewBieGuideExtraParamByColdStart();

    void initCrossDiversionManager(Uri uri);

    void newBieGuideParamByColdStart(String str);

    void newBieGuideParamByZLink(Uri uri);

    void notifyZlinkParamRefresh(Uri uri);

    void refreshParamByColdStart(String str);

    void refreshParamByZLink(Uri uri);
}
