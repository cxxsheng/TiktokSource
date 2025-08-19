package com.tt.miniapp.business.host;

import android.os.Bundle;
import com.bytedance.bdp.appbase.BdpBaseApp;
import com.bytedance.bdp.appbase.base.info.BdpAppInfoUtil;
import com.bytedance.bdp.appbase.service.protocol.host.HostAppUserInfo;
import com.bytedance.bdp.appbase.service.protocol.host.RegularHostAppInfo;
import com.bytedance.bdp.bdpbase.util.DevicesUtil;
import com.tt.miniapp.manager.UserInfoManagerFlavor;
import com.tt.miniapphost.process.HostProcessBridge;
import com.xiaomi.mipush.sdk.Constants;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class TmaHostInfoUtils {
    public static final TmaHostInfoUtils INSTANCE = new TmaHostInfoUtils();
    public static RegularHostAppInfo mCacheHostAppInfo;

    @JvmStatic
    public static final String getCacheVidsInfo() {
        List<String> cacheExposeVidListByIpc = HostProcessBridge.getCacheExposeVidListByIpc();
        if (cacheExposeVidListByIpc == null) {
            cacheExposeVidListByIpc = CollectionsKt__CollectionsKt.emptyList();
        }
        return CollectionsKt___CollectionsKt.joinToString$default(cacheExposeVidListByIpc, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null);
    }

    @JvmStatic
    public static final String getVidsInfo() {
        List<String> exposeVidListByIpc = HostProcessBridge.getExposeVidListByIpc();
        if (exposeVidListByIpc == null) {
            exposeVidListByIpc = CollectionsKt__CollectionsKt.emptyList();
        }
        return CollectionsKt___CollectionsKt.joinToString$default(exposeVidListByIpc, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null);
    }

    @JvmStatic
    public static final RegularHostAppInfo getRegularHostAppInfo() {
        RegularHostAppInfo regularHostAppInfo = mCacheHostAppInfo;
        if (regularHostAppInfo == null) {
            BdpAppInfoUtil bdpAppInfoUtil = BdpAppInfoUtil.getInstance();
            RegularHostAppInfo regularHostAppInfo2 = new RegularHostAppInfo(bdpAppInfoUtil.getAppId(), bdpAppInfoUtil.getAppName(), bdpAppInfoUtil.getChannel(), bdpAppInfoUtil.getVersionCode(), bdpAppInfoUtil.getUpdateVersionCode(), DevicesUtil.getVersion(BdpBaseApp.getApplication()));
            mCacheHostAppInfo = regularHostAppInfo2;
            return regularHostAppInfo2;
        }
        return regularHostAppInfo;
    }

    @JvmStatic
    public static final HostAppUserInfo getCacheHostAppUserInfo(String str) {
        UserInfoManagerFlavor.UserInfo userInfo;
        Bundle cacheUserInfo = HostProcessBridge.getCacheUserInfo(str);
        if (cacheUserInfo != null) {
            userInfo = new UserInfoManagerFlavor.UserInfo(cacheUserInfo);
        } else {
            userInfo = UserInfoManagerFlavor.UserInfo.EMPTY;
            Intrinsics.checkNotNullExpressionValue(userInfo, "{\n            UserInfoMa….UserInfo.EMPTY\n        }");
        }
        return new HostAppUserInfo(userInfo.userId, userInfo.secUID, userInfo.sessionId, userInfo.isLogin);
    }

    @JvmStatic
    public static final HostAppUserInfo getHostAppUserInfo(String str) {
        UserInfoManagerFlavor.UserInfo userInfo;
        Bundle userInfo2 = HostProcessBridge.getUserInfo(str);
        if (userInfo2 != null) {
            userInfo = new UserInfoManagerFlavor.UserInfo(userInfo2);
        } else {
            userInfo = UserInfoManagerFlavor.UserInfo.EMPTY;
            Intrinsics.checkNotNullExpressionValue(userInfo, "{\n            UserInfoMa….UserInfo.EMPTY\n        }");
        }
        return new HostAppUserInfo(userInfo.userId, userInfo.secUID, userInfo.sessionId, userInfo.isLogin);
    }
}
