package com.ss.android.ugc.aweme.miniapp.utils;

import com.bytedance.bdp.serviceapi.hostimpl.share.BdpShareBaseInfo;
import com.ss.android.ugc.aweme.miniapp_api.model.GlobalMicroAppParams;

/* loaded from: classes30.dex */
public class DataConvertUtils {
    public static GlobalMicroAppParams.MicroShareInfo convertToMicroShareInfo(BdpShareBaseInfo bdpShareBaseInfo) {
        GlobalMicroAppParams.MicroShareInfo microShareInfo = new GlobalMicroAppParams.MicroShareInfo();
        microShareInfo.setChannel(bdpShareBaseInfo.innerChannel);
        microShareInfo.setDesc(bdpShareBaseInfo.desc);
        microShareInfo.setToken(bdpShareBaseInfo.shareToken);
        microShareInfo.setEntryPath(bdpShareBaseInfo.entryPath);
        microShareInfo.setExtra(bdpShareBaseInfo.getExtraString());
        microShareInfo.setSchema(bdpShareBaseInfo.shareAppInfo.schema);
        microShareInfo.setImageUrl(bdpShareBaseInfo.imageUrl);
        microShareInfo.setQueryString(bdpShareBaseInfo.queryString);
        microShareInfo.setMiniImageUrl(bdpShareBaseInfo.miniImageUrl);
        microShareInfo.setShareType(bdpShareBaseInfo.shareType);
        microShareInfo.setTitle(bdpShareBaseInfo.title);
        microShareInfo.setUgUrl(bdpShareBaseInfo.outerShareUrl);
        microShareInfo.setShieldSelf(bdpShareBaseInfo.isShieldSelf);
        microShareInfo.setImMsgType(bdpShareBaseInfo.imMsgType);
        microShareInfo.setImMsgContent(bdpShareBaseInfo.imMsgContent);
        microShareInfo.setScreenShotPath(bdpShareBaseInfo.screenShotPath);
        GlobalMicroAppParams.AppInfoEntity appInfoEntity = new GlobalMicroAppParams.AppInfoEntity();
        appInfoEntity.setAppId(bdpShareBaseInfo.shareAppInfo.appId);
        appInfoEntity.setAppName(bdpShareBaseInfo.shareAppInfo.appName);
        appInfoEntity.setAppSummary(bdpShareBaseInfo.shareAppInfo.appSummary);
        appInfoEntity.setIcon(bdpShareBaseInfo.shareAppInfo.appIcon);
        appInfoEntity.setQuery(bdpShareBaseInfo.queryString);
        appInfoEntity.setStartPage(bdpShareBaseInfo.path);
        appInfoEntity.setType(bdpShareBaseInfo.shareAppInfo.type);
        microShareInfo.setAppInfo(appInfoEntity);
        return microShareInfo;
    }
}
