package com.tt.miniapp.mock;

import X.C0IX6;
import com.GlobalProxyLancet;
import com.bytedance.bdp.app.miniapp.pkg.app.MiniAppMetaInfo;
import com.bytedance.bdp.app.miniapp.pkg.app.MiniAppSources;
import com.bytedance.bdp.appbase.base.launchcache.meta.MetaInfo;
import com.bytedance.bdp.appbase.base.launchcache.meta.MetaReserveConst;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.bdpbase.util.SafetyUtil;
import java.util.Iterator;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class MetaMockHandler extends AbsMockHandler {
    public static final Companion Companion = new Companion();

    public static final class Companion {
    }

    @Override // com.tt.miniapp.mock.AbsMockHandler
    public JSONObject stopMock() {
        String appId = getMAppContext().getAppInfo().getAppId();
        if (appId == null) {
            return null;
        }
        MiniAppSources.LIZ.remove(appId);
        MetaInfo metaInfo = getMAppContext().getAppInfo().getMetaInfo();
        if (metaInfo == null) {
            return null;
        }
        return metaInfo.getOriginData();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MetaMockHandler(BdpAppContext bdpAppContext) {
        super(bdpAppContext);
        Intrinsics.checkNotNullParameter(bdpAppContext, "bdpAppContext");
    }

    @Override // com.tt.miniapp.mock.AbsMockHandler
    public JSONObject startMock(JSONObject mockParam) throws JSONException {
        String string;
        Intrinsics.checkNotNullParameter(mockParam, "mockParam");
        String appId = getMAppContext().getAppInfo().getAppId();
        if (appId == null) {
            MetaInfo metaInfo = getMAppContext().getAppInfo().getMetaInfo();
            if (metaInfo == null) {
                return null;
            }
            return metaInfo.getOriginData();
        }
        ConcurrentHashMap<String, MiniAppMetaInfo> concurrentHashMap = MiniAppSources.LIZ;
        MiniAppMetaInfo miniAppMetaInfo = concurrentHashMap.get(appId);
        concurrentHashMap.remove(appId);
        if (miniAppMetaInfo == null) {
            MetaInfo metaInfo2 = getMAppContext().getAppInfo().getMetaInfo();
            if (!(metaInfo2 instanceof MiniAppMetaInfo) || (miniAppMetaInfo = (MiniAppMetaInfo) metaInfo2) == null) {
                BdpLogger.e("MetaMockHandler", "mockMetaInfo is not MiniAppMetaInfo");
                return null;
            }
        }
        JSONObject jSONObject = new JSONObject(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(miniAppMetaInfo.getOriginData()));
        Iterator<String> itKeys = mockParam.keys();
        Intrinsics.checkNotNullExpressionValue(itKeys, "mockParam.keys()");
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            String[] META_ENCRYPT_KEY = MetaReserveConst.META_ENCRYPT_KEY;
            Intrinsics.checkNotNullExpressionValue(META_ENCRYPT_KEY, "META_ENCRYPT_KEY");
            if (!ArraysKt___ArraysKt.contains(META_ENCRYPT_KEY, next)) {
                jSONObject.put(next, mockParam.get(next));
            } else {
                String encryKey = miniAppMetaInfo.getEncryKey();
                String encryIV = miniAppMetaInfo.getEncryIV();
                Object obj = mockParam.get(next);
                if (obj != null) {
                    string = obj.toString();
                } else {
                    string = null;
                }
                jSONObject.put(next, SafetyUtil.AESEncrypt(encryKey, encryIV, string));
            }
        }
        MiniAppSources.LIZ.put(appId, C0IX6.LIZ(jSONObject, miniAppMetaInfo.getEncryKey(), miniAppMetaInfo.getEncryIV(), miniAppMetaInfo.getVersionType(), miniAppMetaInfo.triggerType, miniAppMetaInfo.source));
        MetaInfo metaInfo3 = getMAppContext().getAppInfo().getMetaInfo();
        if (metaInfo3 == null) {
            return null;
        }
        return metaInfo3.getOriginData();
    }
}
