package kotlin.jvm.internal;

import android.app.Application;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.base.monitor.BdpAppMonitor;
import com.bytedance.bdp.bdpbase.core.preload.BdpAppPreloadEntity;
import com.bytedance.bdp.bdpbase.core.preload.ExtraParams;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.bdp.bdpbase.util.SafetyUtil;
import com.bytedance.bdp.bdpbase.util.TTCode;
import com.bytedance.bdp.serviceapi.defaults.platform.BdpPlatformService;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.merge.app.miniapp.core.launch.MiniGameOutProcessPreload;
import com.bytedance.minigame.merge.app.miniapp.core.launch.OutProcessDecryptUtils;
import com.bytedance.minigame.merge.appbase.base.info.HostAppInfoUtil;
import com.minigame.merge.miniapp.GamePkgPreloadHandler;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import java.util.HashMap;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class ALambdaS9S3000000_11 extends Lambda implements Function0 {
    public final int $t;
    public String s0;
    public String s1;
    public String s2;

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS9S3000000_11 aLambdaS9S3000000_11) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        String str = aLambdaS9S3000000_11.s0;
        String str2 = aLambdaS9S3000000_11.s1;
        jSONObject.put("bdp_app_id", str);
        jSONObject.put("from", str2);
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put(MiPushCommandMessage.KEY_REASON, aLambdaS9S3000000_11.s2);
        BdpAppMonitor.event(null, "mp_settings_write_failed", jSONObject, jSONObject2, new JSONObject());
        BdpLogger.i("BdpSettingsEventHelper", "monitorWriteFailed", jSONObject, jSONObject2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS9S3000000_11 aLambdaS9S3000000_11) {
        String appId;
        OutProcessDecryptUtils outProcessDecryptUtils = OutProcessDecryptUtils.INSTANCE;
        Application hostApplication = HostAppInfoUtil.getHostApplication();
        Intrinsics.checkNotNullExpressionValue(hostApplication, "getHostApplication()");
        TTCode tTCodeDeserializeTTCode = outProcessDecryptUtils.deserializeTTCode(hostApplication, aLambdaS9S3000000_11.s0);
        if (tTCodeDeserializeTTCode == null) {
            BdpLogger.e("OutProcessPreload", "onReceive preload action error ttCode is null!!");
        } else {
            String strAESDecrypt = SafetyUtil.AESDecrypt(tTCodeDeserializeTTCode.v, tTCodeDeserializeTTCode.i, aLambdaS9S3000000_11.s1);
            if (strAESDecrypt != null) {
                String str = aLambdaS9S3000000_11.s2;
                SchemaInfo schemaInfo = SchemaInfo.Companion.parse(strAESDecrypt);
                Object[] objArr = new Object[1];
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onReceive preload action appid: ");
                if (schemaInfo != null) {
                    appId = schemaInfo.getAppId();
                } else {
                    appId = null;
                }
                sb.append(appId);
                sb.append(" success!!");
                objArr[0] = StringBuilderCache.release(sb);
                BdpLogger.d("OutProcessPreload", objArr);
                if (schemaInfo != null) {
                    HashMap map = new HashMap();
                    if (str == null) {
                        str = "";
                    }
                    map.put("source_package_name", str);
                    BdpAppPreloadEntity bdpAppPreloadEntity = new BdpAppPreloadEntity(schemaInfo, 0);
                    if (MiniGameOutProcessPreload.INSTANCE.getPreloadProcess()) {
                        ((BdpPlatformService) BdpManager.getInst().getService(BdpPlatformService.class)).preload(bdpAppPreloadEntity, map, MiniGameOutProcessPreload.preloadListener);
                    } else {
                        GamePkgPreloadHandler.LIZ(CollectionsKt__CollectionsKt.mutableListOf(bdpAppPreloadEntity), ExtraParams.Companion.create(map), schemaInfo.isUnityGame(), MiniGameOutProcessPreload.preloadListener);
                    }
                }
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS9S3000000_11(String str, String str2, String str3, int i) {
        super(0);
        this.$t = i;
        this.s0 = str;
        this.s1 = str2;
        this.s2 = str3;
    }
}
