package com.minigame.merge.miniapp.business.cloud;

import X.C1808860x3x;
import android.text.TextUtils;
import android.util.Base64;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.core.IAppInfo;
import com.bytedance.bdp.bdpbase.util.SafetyUtil;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.merge.appbase.base.info.HostAppInfoUtil;
import com.bytedance.minigame.merge.appbase.service.protocol.cloud.LiteCloudService;
import com.minigame.merge.miniapp.manager.UserInfoManager;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public final class LiteCloudServiceImpl extends LiteCloudService {
    public static final C1808860x3x Companion = new Object() { // from class: X.0x3x
    };

    @Override // com.bytedance.bdp.appbase.context.service.ContextService
    public void onDestroy() {
    }

    @Override // com.bytedance.minigame.merge.appbase.service.protocol.cloud.LiteCloudService
    public Map<String, String> getRequestHeader() throws NoSuchAlgorithmException, InvalidKeyException {
        String appId;
        String strValueOf = String.valueOf(System.currentTimeMillis());
        String strValueOf2 = String.valueOf(Math.random());
        IAppInfo appInfo = getAppContext().getAppInfo();
        String strEncodeToString = GeckoXAdapter.INVALID_BUCKET_ID;
        if (appInfo == null || (appId = appInfo.getAppId()) == null) {
            appId = GeckoXAdapter.INVALID_BUCKET_ID;
        }
        String appId2 = HostAppInfoUtil.getInstance().getAppId();
        if (appId2 == null) {
            appId2 = GeckoXAdapter.INVALID_BUCKET_ID;
        }
        String str = ((UserInfoManager) getAppContext().getService(UserInfoManager.class)).getHostClientUserInfo().LJIIIIZZ;
        if (!TextUtils.isEmpty(str)) {
            Intrinsics.checkNotNullExpressionValue(str, "{\n            sessionId\n        }");
        } else {
            str = GeckoXAdapter.INVALID_BUCKET_ID;
        }
        String localTmpId = ((UserInfoManager) getAppContext().getService(UserInfoManager.class)).getLocalTmpId();
        if (TextUtils.isEmpty(localTmpId)) {
            localTmpId = GeckoXAdapter.INVALID_BUCKET_ID;
        }
        Map<String, String> mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("x-lc-mp-timestamp", strValueOf), TuplesKt.to("x-lc-mp-nonce", strValueOf2), TuplesKt.to("x-lc-mp-appid", appId), TuplesKt.to("x-lc-mp-aid", appId2), TuplesKt.to("x-lc-mp-sessionid", str), TuplesKt.to("x-lc-mp-anonymousid", localTmpId));
        final Map mapMutableMapOf2 = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("timestamp", strValueOf), TuplesKt.to("nonce", strValueOf2), TuplesKt.to("appId", appId), TuplesKt.to("aId", appId2), TuplesKt.to("sessionId", str), TuplesKt.to("anonymousId", localTmpId));
        byte[] bArrEncryptHmacSHA1 = SafetyUtil.encryptHmacSHA1("c9ba4701efd919cd748668a821abe126d147afb6d35a439112df25f01dcab26e", CollectionsKt___CollectionsKt.joinToString$default(CollectionsKt___CollectionsKt.sorted(mapMutableMapOf2.keySet()), "&", null, null, 0, null, new Function1<String, CharSequence>() { // from class: com.minigame.merge.miniapp.business.cloud.LiteCloudServiceImpl$generateSign$signStr$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ CharSequence invoke(String str2) {
                String it = str2;
                Intrinsics.checkNotNullParameter(it, "it");
                StringBuilder sb = StringBuilderCache.get();
                sb.append(it);
                sb.append('=');
                sb.append(mapMutableMapOf2.get(it));
                return StringBuilderCache.release(sb);
            }
        }, 30, null));
        if (bArrEncryptHmacSHA1 != null) {
            strEncodeToString = Base64.encodeToString(bArrEncryptHmacSHA1, 11);
            Intrinsics.checkNotNullExpressionValue(strEncodeToString, "{\n            Base64.enc…e64.NO_PADDING)\n        }");
        }
        mapMutableMapOf.put("x-lc-mp-sign", strEncodeToString);
        return mapMutableMapOf;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LiteCloudServiceImpl(BdpAppContext context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
    }
}
