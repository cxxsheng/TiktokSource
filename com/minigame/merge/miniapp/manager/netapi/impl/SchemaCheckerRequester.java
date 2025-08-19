package com.minigame.merge.miniapp.manager.netapi.impl;

import X.C473260IaP;
import X.C482950Iq2;
import X.C485420Iu1;
import android.content.Context;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.chain.Chain;
import com.bytedance.bdp.appbase.chain.Flow;
import com.bytedance.bdp.appbase.chain.ICnCall;
import com.bytedance.bdp.appbase.netapi.base.NetResult;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.merge.appbase.base.info.HostAppInfoUtil;
import com.bytedance.minigame.merge.netapi.apt.miniapp.service.AbsSchemaChecker;
import com.bytedance.minigame.merge.netapi.apt.miniapp.service.RemoteValidateOnlineModel;
import com.bytedance.minigame.merge.netapi.apt.miniapp.service.RemoteValidateOnlineObj;
import com.bytedance.minigame.merge.netapi.apt.miniapp.service.RemoteValidateOnlineParams;
import com.bytedance.scene.Scene;
import com.minigame.merge.miniapp.settings.keys.GameSettings;
import com.xiaomi.mipush.sdk.Constants;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class SchemaCheckerRequester extends AbsSchemaChecker {
    public final void LIZ(Context context, final String str, final String vcStack) {
        final SchemaInfo schemaInfoBuild;
        Intrinsics.checkNotNullParameter(vcStack, "vcStack");
        if (context != null && (schemaInfoBuild = new SchemaInfo.Builder(str).build()) != null && C485420Iu1.LIZIZ(0, GameSettings.BDP_SCHEMA_CONFIG, GameSettings.BdpSchemaConfig.BDP_ENABLE_REQUEST) == 1) {
            String appId = HostAppInfoUtil.getInstance().getAppId();
            Intrinsics.checkNotNullExpressionValue(appId, "getInstance().appId");
            final long j = Long.parseLong(appId);
            String schema = schemaInfoBuild.toSchema();
            String versionName = HostAppInfoUtil.getInstance().getVersionName();
            Intrinsics.checkNotNullExpressionValue(versionName, "getInstance().versionName");
            Chain<N> map = requestRemoteValidateOnline(new RemoteValidateOnlineParams(new RemoteValidateOnlineObj(j, schema, "android", versionName))).map(new Function2() { // from class: com.minigame.merge.miniapp.manager.netapi.impl.SchemaCheckerRequester$remoteValidateOnline$3
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX WARN: Multi-variable type inference failed */
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    Flow map2 = (Flow) obj;
                    NetResult param = (NetResult) obj2;
                    Intrinsics.checkNotNullParameter(map2, "$this$map");
                    Intrinsics.checkNotNullParameter(param, "param");
                    RemoteValidateOnlineModel remoteValidateOnlineModel = (RemoteValidateOnlineModel) param.data;
                    if (remoteValidateOnlineModel != null && remoteValidateOnlineModel.errno == 0) {
                        String str2 = remoteValidateOnlineModel.reason;
                        if (str2 == null) {
                            str2 = "";
                        }
                        String str3 = remoteValidateOnlineModel.traceresult;
                        if (str3 == null) {
                            str3 = "";
                        }
                        if (schemaInfoBuild != null) {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("");
                            sb.append(j);
                            String strRelease = StringBuilderCache.release(sb);
                            String appId2 = schemaInfoBuild.getAppId();
                            String str4 = str;
                            String scene = schemaInfoBuild.getScene();
                            String launchFrom = schemaInfoBuild.getLaunchFrom();
                            String location = schemaInfoBuild.getLocation();
                            String str5 = vcStack;
                            JSONObject jSONObject = C482950Iq2.LIZ;
                            C473260IaP c473260IaP = new C473260IaP("mp_schema_entry_error", null, null, null);
                            c473260IaP.LIZ.kv("aid", strRelease);
                            c473260IaP.LIZ.kv(Constants.APP_ID, appId2);
                            c473260IaP.LIZ.kv("schema", str4);
                            c473260IaP.LIZ.kv(Scene.SCENE_SERVICE, scene);
                            c473260IaP.LIZ.kv("launch_from", launchFrom);
                            c473260IaP.LIZ.kv("location", location);
                            c473260IaP.LIZ.kv(MiPushCommandMessage.KEY_REASON, str2);
                            c473260IaP.LIZ.kv("check_result", str3);
                            c473260IaP.LIZ.kv("vc_stack", str5);
                            c473260IaP.LIZ();
                        }
                    }
                    return null;
                }
            });
            final SchemaCheckerRequester$remoteValidateOnline$4 schemaCheckerRequester$remoteValidateOnline$4 = (SchemaCheckerRequester$remoteValidateOnline$4) new Function2() { // from class: com.minigame.merge.miniapp.manager.netapi.impl.SchemaCheckerRequester$remoteValidateOnline$4
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    Throwable it = (Throwable) obj2;
                    Intrinsics.checkNotNullParameter((Flow) obj, "$this$catch");
                    Intrinsics.checkNotNullParameter(it, "it");
                    BdpLogger.e("schemaRemoteValidationOnline", it.getMessage());
                    return null;
                }
            };
            map.catchJava(Throwable.class, new ICnCall() { // from class: X.0Hp7
                @Override // com.bytedance.bdp.appbase.chain.ICnCall
                public final Object call(Object param, Flow flow) {
                    Function2 function2 = schemaCheckerRequester$remoteValidateOnline$4;
                    Intrinsics.checkNotNullExpressionValue(flow, "flow");
                    Intrinsics.checkNotNullExpressionValue(param, "param");
                    return function2.invoke(flow, param);
                }
            }).start();
        }
    }
}
