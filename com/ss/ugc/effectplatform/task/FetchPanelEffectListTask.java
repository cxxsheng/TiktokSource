package com.ss.ugc.effectplatform.task;

import X.AbstractC2317351FgY;
import X.C2314631FcA;
import X.C2317171FgG;
import X.C2317341FgX;
import X.C2318031Fhe;
import X.C405930Fp6;
import X.C423000GbX;
import X.InterfaceC2315181Fd3;
import X.InterfaceC965670b7y;
import com.byted.mgl.merge.local.BuildConfig;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.effectmanager.effect.model.EffectChannelModel;
import com.ss.android.ugc.effectmanager.effect.model.EffectChannelResponse;
import com.ss.ugc.effectplatform.EffectConfig;
import com.ss.ugc.effectplatform.bridge.jsonconverter.IJsonConverter;
import com.ss.ugc.effectplatform.bridge.network.ByteReadStream;
import com.ss.ugc.effectplatform.bridge.network.HTTPMethod;
import com.ss.ugc.effectplatform.bridge.network.NetRequest;
import com.ss.ugc.effectplatform.listener.IEffectPlatformBaseListener;
import com.ss.ugc.effectplatform.model.ExceptionResult;
import com.ss.ugc.effectplatform.model.net.EffectNetListResponse;
import com.ss.ugc.effectplatform.util.EffectRequestUtil;
import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS575S0200000_50;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes47.dex */
public final class FetchPanelEffectListTask extends BaseNetworkTask<EffectChannelModel, EffectNetListResponse> {
    public final EffectConfig LJIILLIIL;
    public final String LJIIZILJ;
    public final Map<String, String> LJIJ;
    public final String LJIJI;

    @Override // com.ss.ugc.effectplatform.task.BaseNetworkTask
    public final int LJIIJJI() {
        return BuildConfig.VERSION_CODE;
    }

    /* loaded from: classes24.dex */
    public static final class Version implements Serializable {
        public String version;

        public final Version copy(String str) {
            return new Version(str);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof Version) && Intrinsics.areEqual(this.version, ((Version) obj).version);
        }

        public int hashCode() {
            String str = this.version;
            if (str == null) {
                return 0;
            }
            return str.hashCode();
        }

        public String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Version(version=");
            sb.append((Object) this.version);
            sb.append(')');
            return StringBuilderCache.release(sb);
        }

        public final String getVersion() {
            return this.version;
        }

        public Version() {
            this("0");
        }

        public final void setVersion(String str) {
            this.version = str;
        }

        public Version(String str) {
            this.version = str;
        }
    }

    @Override // com.ss.ugc.effectplatform.task.BaseNetworkTask
    public final int LJIIL() {
        return this.LJIILLIIL.LJIJ;
    }

    @Override // com.ss.ugc.effectplatform.task.BaseNetworkTask
    public final NetRequest LJIIIZ() {
        EffectRequestUtil effectRequestUtil = EffectRequestUtil.INSTANCE;
        EffectConfig effectConfig = this.LJIILLIIL;
        effectRequestUtil.getClass();
        HashMap mapLIZ = EffectRequestUtil.LIZ(effectConfig, true, true);
        mapLIZ.put("panel", this.LJIIZILJ);
        Map<String, String> map = this.LJIJ;
        if (map != null) {
            mapLIZ.putAll(map);
        }
        return new NetRequest(C423000GbX.LIZ(mapLIZ, ((Object) this.LJIILLIIL.LJJIIZI) + ((Object) this.LJIILLIIL.LIZ) + "/v3/effects"), null, HTTPMethod.GET, null, null, null, null, 250);
    }

    @Override // com.ss.ugc.effectplatform.task.BaseNetworkTask
    public final AbstractC2317351FgY LJIJJLI(IJsonConverter jsonConverter, ByteReadStream stream) {
        Intrinsics.checkNotNullParameter(jsonConverter, "jsonConverter");
        Intrinsics.checkNotNullParameter(stream, "stream");
        return (AbstractC2317351FgY) jsonConverter.LIZ.convertJsonToObj(stream, EffectNetListResponse.class);
    }

    @Override // com.ss.ugc.effectplatform.task.BaseNetworkTask
    public final AbstractC2317351FgY LJIL(IJsonConverter jsonConverter, String responseString) {
        Intrinsics.checkNotNullParameter(jsonConverter, "jsonConverter");
        Intrinsics.checkNotNullParameter(responseString, "responseString");
        return (AbstractC2317351FgY) jsonConverter.LIZ.convertJsonToObj(responseString, EffectNetListResponse.class);
    }

    @Override // com.ss.ugc.effectplatform.task.BaseNetworkTask
    public final void LJIILL(String str, String str2, ExceptionResult exceptionResult) {
        Intrinsics.checkNotNullParameter(exceptionResult, "exceptionResult");
        exceptionResult.LIZ(str, this.LJIILLIIL.LJJIIZI, str2);
        super.LJIILL(str, str2, exceptionResult);
        EffectConfig effectConfig = this.LJIILLIIL;
        InterfaceC965670b7y interfaceC965670b7y = effectConfig.LJJ.LIZ;
        if (interfaceC965670b7y != null) {
            C2314631FcA.LJFF(interfaceC965670b7y, false, effectConfig, MapsKt__MapsKt.mapOf(TuplesKt.to("log_id", this.LJIILL), TuplesKt.to("panel", this.LJIIZILJ), TuplesKt.to("error_code", Integer.valueOf(exceptionResult.LIZ))), exceptionResult.LIZIZ);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FetchPanelEffectListTask(EffectConfig effectConfig, String panel, String taskFlag, Map map) {
        super(effectConfig.LJIL.LIZ, effectConfig.LJIJJLI, effectConfig.LJJJ, taskFlag, effectConfig.LJJJIL, effectConfig.LJJJJZI);
        Intrinsics.checkNotNullParameter(effectConfig, "effectConfig");
        Intrinsics.checkNotNullParameter(panel, "panel");
        Intrinsics.checkNotNullParameter(taskFlag, "taskFlag");
        this.LJIILLIIL = effectConfig;
        this.LJIIZILJ = panel;
        this.LJIJ = map;
        this.LJIJI = taskFlag;
    }

    @Override // com.ss.ugc.effectplatform.task.BaseNetworkTask
    public final void LJIIZILJ(long j, long j2, long j3, AbstractC2317351FgY abstractC2317351FgY) {
        String strConvertObjToJson;
        InterfaceC2315181Fd3 interfaceC2315181Fd3;
        String strConvertObjToJson2;
        long jSave;
        EffectNetListResponse result = (EffectNetListResponse) abstractC2317351FgY;
        Intrinsics.checkNotNullParameter(result, "result");
        EffectChannelModel data = result.getData();
        if (data != null) {
            EffectChannelResponse effectChannelResponseLIZ = new C405930Fp6(this.LJIIZILJ, this.LJIILLIIL.LJIIIZ, false).LIZ(data);
            String strLJIIJ = C2317171FgG.LJIIJ(this.LJIILLIIL.LJFF, this.LJIIZILJ);
            long j4 = 0;
            try {
                IJsonConverter iJsonConverter = this.LJIILLIIL.LJIJJLI;
                if (iJsonConverter != null && (strConvertObjToJson2 = iJsonConverter.LIZ.convertObjToJson(data)) != null) {
                    InterfaceC2315181Fd3 interfaceC2315181Fd32 = (InterfaceC2315181Fd3) C2317341FgX.LIZ(this.LJIILLIIL.LJJIII);
                    if (interfaceC2315181Fd32 == null) {
                        jSave = 0;
                    } else {
                        jSave = interfaceC2315181Fd32.save(strLJIIJ, strConvertObjToJson2);
                    }
                    j4 = jSave / 1024;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.u.eff1.ta.FetchPanelEffectListTask", "saveEffectList", "java/lang/Exception", ProfileManager.VERSION);
                C2318031Fhe c2318031Fhe = C2318031Fhe.LIZ;
                String strStringPlus = Intrinsics.stringPlus("Exception: ", e);
                c2318031Fhe.getClass();
                C2318031Fhe.LIZIZ("FetchPanelEffectListTask", strStringPlus, null);
            }
            try {
                Version version = new Version(data.getVersion());
                IJsonConverter iJsonConverter2 = this.LJIILLIIL.LJIJJLI;
                if (iJsonConverter2 != null && (strConvertObjToJson = iJsonConverter2.LIZ.convertObjToJson(version)) != null && (interfaceC2315181Fd3 = (InterfaceC2315181Fd3) C2317341FgX.LIZ(this.LJIILLIIL.LJJIII)) != null) {
                    interfaceC2315181Fd3.save(Intrinsics.stringPlus("effect_version", this.LJIIZILJ), strConvertObjToJson);
                }
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.s.u.eff1.ta.FetchPanelEffectListTask", "saveEffectList", "java/lang/Exception", ProfileManager.VERSION);
                C2318031Fhe c2318031Fhe2 = C2318031Fhe.LIZ;
                String strStringPlus2 = Intrinsics.stringPlus("Json Exception: ", e2);
                c2318031Fhe2.getClass();
                C2318031Fhe.LIZIZ("FetchPanelInfoTask", strStringPlus2, null);
            }
            Map<String, String> map = this.LJIJ;
            if (map != null && Intrinsics.areEqual(map.get("is_on_success_current_thread"), ProfileManager.VERSION)) {
                IEffectPlatformBaseListener iEffectPlatformBaseListenerLIZ = this.LJIILLIIL.LJJJ.LIZ(this.LJIJI);
                if (iEffectPlatformBaseListenerLIZ != null) {
                    iEffectPlatformBaseListenerLIZ.onSuccess(effectChannelResponseLIZ);
                }
                this.LJIILLIIL.LJJJ.LIZJ(this.LJIJI);
            } else {
                LJIIIIZZ(new ALambdaS575S0200000_50(this, effectChannelResponseLIZ, 112));
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            EffectConfig effectConfig = this.LJIILLIIL;
            InterfaceC965670b7y interfaceC965670b7y = effectConfig.LJJ.LIZ;
            if (interfaceC965670b7y != null) {
                C2314631FcA.LJFF(interfaceC965670b7y, true, effectConfig, MapsKt__MapsKt.mapOf(TuplesKt.to("log_id", this.LJIILL), TuplesKt.to("panel", this.LJIIZILJ), TuplesKt.to("duration", Long.valueOf(jCurrentTimeMillis - j)), TuplesKt.to("network_time", Long.valueOf(j2 - j)), TuplesKt.to("json_time", Long.valueOf(j3 - j2)), TuplesKt.to("io_time", Long.valueOf(jCurrentTimeMillis - j3)), TuplesKt.to("size", Long.valueOf(j4))), "");
            }
        }
    }
}
