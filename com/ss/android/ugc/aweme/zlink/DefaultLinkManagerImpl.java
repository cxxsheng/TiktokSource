package com.ss.android.ugc.aweme.zlink;

import android.net.Uri;
import com.google.gson.JsonObject;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.deeplink.ILinkManagerService;
import java.util.HashMap;

/* loaded from: classes12.dex */
public final class DefaultLinkManagerImpl implements ILinkManagerService {
    public static DefaultLinkManagerImpl LIZIZ() {
        return new DefaultLinkManagerImpl();
    }

    @Override // com.ss.android.ugc.aweme.deeplink.ILinkManagerService
    public final void addExtraParam(JsonObject jsonObject, HashMap<String, Object> map) {
    }

    @Override // com.ss.android.ugc.aweme.deeplink.ILinkManagerService
    public final void addExtraParamByNewFeed(JsonObject jsonObject, HashMap<String, Object> map) {
    }

    @Override // com.ss.android.ugc.aweme.deeplink.ILinkManagerService
    public final JsonObject getColdStartExtraParam() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.deeplink.ILinkManagerService
    public final JsonObject getNewBieGuideExtraParamByColdStart() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.deeplink.ILinkManagerService
    public final void initCrossDiversionManager(Uri uri) {
    }

    @Override // com.ss.android.ugc.aweme.deeplink.ILinkManagerService
    public final void newBieGuideParamByColdStart(String str) {
    }

    @Override // com.ss.android.ugc.aweme.deeplink.ILinkManagerService
    public final void newBieGuideParamByZLink(Uri uri) {
    }

    @Override // com.ss.android.ugc.aweme.deeplink.ILinkManagerService
    public final void notifyZlinkParamRefresh(Uri uri) {
    }

    @Override // com.ss.android.ugc.aweme.deeplink.ILinkManagerService
    public final void refreshParamByColdStart(String str) {
    }

    @Override // com.ss.android.ugc.aweme.deeplink.ILinkManagerService
    public final void refreshParamByZLink(Uri uri) {
    }

    public static ILinkManagerService LIZ() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(ILinkManagerService.class, false);
        if (serviceFromMap != null) {
            return (ILinkManagerService) serviceFromMap;
        }
        return new DefaultLinkManagerImpl();
    }
}
