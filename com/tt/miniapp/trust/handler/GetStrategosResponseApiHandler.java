package com.tt.miniapp.trust.handler;

import X.AbstractC2225281BwR;
import X.C1C0C;
import X.C2225291BwS;
import android.text.TextUtils;
import com.bytedance.bdp.app.miniapp.business.launch.contextservice.LoadStateManager;
import com.bytedance.bdp.appbase.base.launchcache.meta.MetaInfo;
import com.bytedance.bdp.appbase.base.launchcache.meta.TrustExtra;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.bytedance.memoryx.StringBuilderCache;
import com.tt.miniapp.trust.BdpTrustUITextConfigV3Helper;
import com.tt.miniapp.trust.BulletEventHelper;
import com.tt.miniapp.trust.TrustEventHelper;
import java.util.ArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS878S0100000_47;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes43.dex */
public final class GetStrategosResponseApiHandler extends AbstractC2225281BwR {
    public static final Companion Companion = new Companion();
    public final Lazy loadStateManager$delegate;

    public static final class Companion {
    }

    private final LoadStateManager getLoadStateManager() {
        return (LoadStateManager) this.loadStateManager$delegate.getValue();
    }

    @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsAsyncApiHandler
    public void handleApi(ApiInvokeInfo apiInvokeInfo) {
        String str;
        Intrinsics.checkNotNullParameter(apiInvokeInfo, "apiInvokeInfo");
        StringBuilder sb = StringBuilderCache.get();
        BulletEventHelper.STAGE stage = BulletEventHelper.STAGE.GETSTRATEGOSRESPONSE;
        sb.append(stage.getDesc());
        sb.append("-start");
        setBulletLoadStage(true, StringBuilderCache.release(sb));
        MetaInfo metaInfo = getContext().getAppInfo().getMetaInfo();
        String version = null;
        if (metaInfo != null) {
            str = metaInfo.appId;
            TrustExtra trustExtra = metaInfo.trustExtra();
            if (trustExtra != null) {
                version = trustExtra.getVersion();
            }
        } else {
            str = null;
        }
        if (TextUtils.isEmpty(str)) {
            callbackInternalError("appId is empty");
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(stage.getDesc());
            sb2.append("-fail:appId is empty");
            setBulletLoadStage(true, StringBuilderCache.release(sb2));
            TrustEventHelper.INSTANCE.mpQueryStyleDetail(getContext(), "getStrategosResponse", version, false, "none", 0L, "appId is empty");
            return;
        }
        BdpTrustUITextConfigV3Helper bdpTrustUITextConfigV3Helper = BdpTrustUITextConfigV3Helper.INSTANCE;
        BdpAppContext context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "context");
        boolean zForceRequest = bdpTrustUITextConfigV3Helper.forceRequest(context, version);
        if (TextUtils.isEmpty(version)) {
            if (!zForceRequest) {
                callbackVersionIsNotFound();
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append(stage.getDesc());
                sb3.append("-fail:version is empty");
                setBulletLoadStage(true, StringBuilderCache.release(sb3));
                TrustEventHelper.INSTANCE.mpQueryStyleDetail(getContext(), "getStrategosResponse", version, false, "none", 0L, "version is empty");
                return;
            }
            version = "";
        }
        BdpAppContext context2 = getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "context");
        Intrinsics.checkNotNull(str);
        Intrinsics.checkNotNull(version);
        bdpTrustUITextConfigV3Helper.getTaskTemplates(context2, "getStrategosResponse", zForceRequest, str, version, new BdpTrustUITextConfigV3Helper.GetTaskTemplatesListener() { // from class: com.tt.miniapp.trust.handler.GetStrategosResponseApiHandler.handleApi.1
            @Override // com.tt.miniapp.trust.BdpTrustUITextConfigV3Helper.GetTaskTemplatesListener
            public void sendStage(String stage2) {
                Intrinsics.checkNotNullParameter(stage2, "stage");
                GetStrategosResponseApiHandler getStrategosResponseApiHandler = GetStrategosResponseApiHandler.this;
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append(BulletEventHelper.STAGE.GETSTRATEGOSRESPONSE.getDesc());
                sb4.append("-from:");
                sb4.append(stage2);
                getStrategosResponseApiHandler.setBulletLoadStage(true, StringBuilderCache.release(sb4));
            }

            @Override // com.tt.miniapp.trust.BdpTrustUITextConfigV3Helper.GetTaskTemplatesListener
            public void fail(Integer num, String str2) {
                GetStrategosResponseApiHandler getStrategosResponseApiHandler = GetStrategosResponseApiHandler.this;
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("errorCode:");
                sb4.append(num);
                sb4.append(", message:");
                sb4.append(str2);
                getStrategosResponseApiHandler.callbackInternalError(StringBuilderCache.release(sb4));
                GetStrategosResponseApiHandler getStrategosResponseApiHandler2 = GetStrategosResponseApiHandler.this;
                StringBuilder sb5 = StringBuilderCache.get();
                sb5.append(BulletEventHelper.STAGE.GETSTRATEGOSRESPONSE.getDesc());
                sb5.append("-fail:errorCode:");
                sb5.append(num);
                sb5.append(", message:");
                sb5.append(str2);
                getStrategosResponseApiHandler2.setBulletLoadStage(true, StringBuilderCache.release(sb5));
            }

            @Override // com.tt.miniapp.trust.BdpTrustUITextConfigV3Helper.GetTaskTemplatesListener
            public void success(ArrayList<C1C0C> arrayList, ArrayList<String> arrayList2) throws JSONException {
                JSONObject jSONObject = new JSONObject();
                if (arrayList2 != null) {
                    if (arrayList2.size() > 0) {
                        jSONObject.put("styleDetail", arrayList2.get(0));
                    }
                    if (arrayList2.size() > 1) {
                        jSONObject.put("cConfig", arrayList2.get(1));
                    }
                }
                GetStrategosResponseApiHandler getStrategosResponseApiHandler = GetStrategosResponseApiHandler.this;
                C2225291BwS c2225291BwS = new C2225291BwS();
                c2225291BwS.LIZ.put("originData", jSONObject);
                getStrategosResponseApiHandler.callbackOk(c2225291BwS.LIZ);
                GetStrategosResponseApiHandler getStrategosResponseApiHandler2 = GetStrategosResponseApiHandler.this;
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append(BulletEventHelper.STAGE.GETSTRATEGOSRESPONSE.getDesc());
                sb4.append("-success");
                getStrategosResponseApiHandler2.setBulletLoadStage(true, StringBuilderCache.release(sb4));
            }
        });
    }

    public final void setBulletLoadStage(boolean z, String stage) {
        Intrinsics.checkNotNullParameter(stage, "stage");
        if (z) {
            getLoadStateManager().setBulletLoadState(stage);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GetStrategosResponseApiHandler(IApiRuntime apiRuntime, ApiInfoEntity apiInfoEntity) {
        super(apiRuntime, apiInfoEntity);
        Intrinsics.checkNotNullParameter(apiRuntime, "apiRuntime");
        Intrinsics.checkNotNullParameter(apiInfoEntity, "apiInfoEntity");
        this.loadStateManager$delegate = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new ALambdaS878S0100000_47(this, 319));
    }
}
