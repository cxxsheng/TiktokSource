package com.bytedance.bdp.app.minigame.lynx.env;

import android.content.Context;
import android.net.Uri;
import com.bytedance.android.anniex.ability.service.IAnnieXPropsProvider;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.serviceapi.hostimpl.aweme.BdpAwemeService;
import com.bytedance.bdp.serviceapi.hostimpl.info.BdpHostInfo;
import com.bytedance.bdp.serviceapi.hostimpl.info.BdpInfoService;
import com.bytedance.ies.bullet.service.base.impl.BaseBulletService;
import com.bytedance.ies.bullet.service.base.utils.KitType;
import com.minigame.merge.miniapp.fold.service.IMglFoldScreenService;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public final class BdpAnnieXPropsProvider extends BaseBulletService implements IAnnieXPropsProvider {
    @Override // com.bytedance.android.anniex.ability.service.IAnnieXPropsProvider
    public final Map<String, Object> getPageCommonProps(String bid, KitType kitType) {
        Intrinsics.checkNotNullParameter(bid, "bid");
        Intrinsics.checkNotNullParameter(kitType, "kitType");
        return new LinkedHashMap();
    }

    @Override // com.bytedance.android.anniex.ability.service.IAnnieXPropsProvider
    public final Map<String, Object> getAppCommonProps(String bid, KitType kitType) {
        Intrinsics.checkNotNullParameter(bid, "bid");
        Intrinsics.checkNotNullParameter(kitType, "kitType");
        BdpHostInfo hostInfo = ((BdpInfoService) BdpManager.getInst().getService(BdpInfoService.class)).getHostInfo();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        String channel = hostInfo.getChannel();
        Intrinsics.checkNotNullExpressionValue(channel, "hostInfo.channel");
        linkedHashMap.put("channel", channel);
        String appId = hostInfo.getAppId();
        Intrinsics.checkNotNullExpressionValue(appId, "hostInfo.appId");
        linkedHashMap.put("aid", appId);
        String appName = hostInfo.getAppName();
        Intrinsics.checkNotNullExpressionValue(appName, "hostInfo.appName");
        linkedHashMap.put("appName", appName);
        String versionName = hostInfo.getVersionName();
        Intrinsics.checkNotNullExpressionValue(versionName, "hostInfo.versionName");
        linkedHashMap.put("appVersion", versionName);
        String updateVersionCode = hostInfo.getUpdateVersionCode();
        Intrinsics.checkNotNullExpressionValue(updateVersionCode, "hostInfo.updateVersionCode");
        linkedHashMap.put("updateVersionCode", updateVersionCode);
        linkedHashMap.put("region", "CN");
        String deviceId = hostInfo.getDeviceId("");
        Intrinsics.checkNotNullExpressionValue(deviceId, "hostInfo.getDeviceId(\"\")");
        linkedHashMap.put("deviceId", deviceId);
        linkedHashMap.put("isPad", Boolean.valueOf(((BdpAwemeService) BdpManager.getInst().getService(BdpAwemeService.class)).isPad()));
        linkedHashMap.put("isFoldScreen", Boolean.valueOf(((IMglFoldScreenService) BdpManager.getInst().getService(IMglFoldScreenService.class)).isFoldDevice()));
        return linkedHashMap;
    }

    @Override // com.bytedance.android.anniex.ability.service.IAnnieXPropsProvider
    public final Map<String, Object> getPropsByActivity(String str, KitType kitType, Context context) {
        return IAnnieXPropsProvider.DefaultImpls.getPropsByActivity(this, str, kitType, context);
    }

    @Override // com.bytedance.android.anniex.ability.service.IAnnieXPropsProvider
    public final Map<String, Object> getPageDynamicProps(String bid, KitType kitType, Uri uri, String str) {
        Intrinsics.checkNotNullParameter(bid, "bid");
        Intrinsics.checkNotNullParameter(kitType, "kitType");
        Intrinsics.checkNotNullParameter(uri, "uri");
        return new LinkedHashMap();
    }
}
