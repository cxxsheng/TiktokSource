package com.ss.ugc.effectplatform.task;

import X.AbstractC2317351FgY;
import X.C2314561Fc3;
import X.C2314631FcA;
import X.C2317631Fh0;
import X.C2318031Fhe;
import X.C423000GbX;
import X.InterfaceC965670b7y;
import com.byted.mgl.merge.local.BuildConfig;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.effectmanager.effect.model.PanelInfoModel;
import com.ss.ugc.effectplatform.EffectConfig;
import com.ss.ugc.effectplatform.bridge.jsonconverter.IJsonConverter;
import com.ss.ugc.effectplatform.bridge.network.ByteReadStream;
import com.ss.ugc.effectplatform.bridge.network.HTTPMethod;
import com.ss.ugc.effectplatform.bridge.network.NetRequest;
import com.ss.ugc.effectplatform.model.ExceptionResult;
import com.ss.ugc.effectplatform.model.net.PanelInfoResponse;
import com.ss.ugc.effectplatform.util.EffectRequestUtil;
import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes47.dex */
public final class FetchPanelInfoTask extends BaseNetworkTask<PanelInfoModel, PanelInfoResponse> {
    public final EffectConfig LJIILLIIL;
    public final String LJIIZILJ;
    public final boolean LJIJ;
    public final String LJIJI;
    public final int LJIJJ;
    public final int LJIJJLI;
    public final boolean LJIL;
    public final Map<String, String> LJJ;
    public final C2317631Fh0<Long> LJJI;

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
        String str;
        EffectRequestUtil effectRequestUtil = EffectRequestUtil.INSTANCE;
        EffectConfig effectConfig = this.LJIILLIIL;
        effectRequestUtil.getClass();
        HashMap mapLIZ = EffectRequestUtil.LIZ(effectConfig, true, true);
        mapLIZ.put("panel", this.LJIIZILJ);
        if (this.LJIJ) {
            mapLIZ.put("has_category_effects", "true");
            String str2 = this.LJIJI;
            if (str2 == null) {
                str2 = "default";
            }
            mapLIZ.put("category", str2);
            mapLIZ.put("cursor", String.valueOf(this.LJIJJLI));
            mapLIZ.put("count", String.valueOf(this.LJIJJ));
        }
        String str3 = this.LJIILLIIL.LJJIIJZLJL;
        if (str3 != null) {
            mapLIZ.put("test_status", str3);
        }
        mapLIZ.put("has_children_category", String.valueOf(this.LJIL));
        C2314561Fc3.LIZ(mapLIZ);
        Map<String, String> map = this.LJJ;
        if (map != null) {
            mapLIZ.putAll(map);
        }
        HTTPMethod hTTPMethod = HTTPMethod.GET;
        StringBuilder sb = new StringBuilder();
        sb.append((Object) this.LJIILLIIL.LJJIIZI);
        sb.append((Object) this.LJIILLIIL.LIZ);
        if (this.LJIILLIIL.LJIJJ == 2) {
            str = "/panel/info/v2";
        } else {
            str = "/panel/info";
        }
        sb.append(str);
        return new NetRequest(C423000GbX.LIZ(mapLIZ, sb.toString()), null, hTTPMethod, null, null, null, null, 250);
    }

    @Override // com.ss.ugc.effectplatform.task.BaseNetworkTask
    public final AbstractC2317351FgY LJIJJLI(IJsonConverter jsonConverter, ByteReadStream stream) {
        Intrinsics.checkNotNullParameter(jsonConverter, "jsonConverter");
        Intrinsics.checkNotNullParameter(stream, "stream");
        return (AbstractC2317351FgY) jsonConverter.LIZ.convertJsonToObj(stream, PanelInfoResponse.class);
    }

    @Override // com.ss.ugc.effectplatform.task.BaseNetworkTask
    public final AbstractC2317351FgY LJIL(IJsonConverter jsonConverter, String responseString) {
        Intrinsics.checkNotNullParameter(jsonConverter, "jsonConverter");
        Intrinsics.checkNotNullParameter(responseString, "responseString");
        return (AbstractC2317351FgY) jsonConverter.LIZ.convertJsonToObj(responseString, PanelInfoResponse.class);
    }

    @Override // com.ss.ugc.effectplatform.task.BaseNetworkTask
    public final void LJIILL(String str, String str2, ExceptionResult exceptionResult) {
        Intrinsics.checkNotNullParameter(exceptionResult, "exceptionResult");
        C2318031Fhe c2318031Fhe = C2318031Fhe.LIZ;
        String strStringPlus = Intrinsics.stringPlus("Failed: ", exceptionResult);
        c2318031Fhe.getClass();
        C2318031Fhe.LIZIZ("FetchPanelInfoTask", strStringPlus, null);
        exceptionResult.LIZ(str, this.LJIILLIIL.LJJIIZI, str2);
        super.LJIILL(str, str2, exceptionResult);
        EffectConfig effectConfig = this.LJIILLIIL;
        InterfaceC965670b7y interfaceC965670b7y = effectConfig.LJJ.LIZ;
        if (interfaceC965670b7y != null) {
            C2314631FcA.LJIIJJI(interfaceC965670b7y, false, effectConfig, MapsKt__MapsKt.mapOf(TuplesKt.to("log_id", this.LJIILL), TuplesKt.to("panel", this.LJIIZILJ), TuplesKt.to("error_code", Integer.valueOf(exceptionResult.LIZ))), exceptionResult.LIZIZ);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0075 A[Catch: Exception -> 0x00a2, TryCatch #1 {Exception -> 0x00a2, blocks: (B:5:0x0044, B:12:0x0052, B:14:0x0058, B:18:0x006b, B:17:0x0067, B:19:0x0075, B:21:0x007b, B:23:0x0083, B:27:0x0098, B:26:0x0094), top: B:52:0x0044 }] */
    @Override // com.ss.ugc.effectplatform.task.BaseNetworkTask
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIJ(long r23, long r25, long r27, java.lang.String r29, X.AbstractC2317351FgY r30) {
        /*
            Method dump skipped, instructions count: 404
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.ugc.effectplatform.task.FetchPanelInfoTask.LJIJ(long, long, long, java.lang.String, X.1FgY):void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FetchPanelInfoTask(EffectConfig effectConfig, String panel, String taskFlag, boolean z, String str, int i, int i2, boolean z2, Map<String, String> map) {
        super(effectConfig.LJIL.LIZ, effectConfig.LJIJJLI, effectConfig.LJJJ, taskFlag, effectConfig.LJJJIL, effectConfig.LJJJJZI);
        Intrinsics.checkNotNullParameter(effectConfig, "effectConfig");
        Intrinsics.checkNotNullParameter(panel, "panel");
        Intrinsics.checkNotNullParameter(taskFlag, "taskFlag");
        this.LJIILLIIL = effectConfig;
        this.LJIIZILJ = panel;
        this.LJIJ = z;
        this.LJIJI = str;
        this.LJIJJ = i;
        this.LJIJJLI = i2;
        this.LJIL = z2;
        this.LJJ = map;
        this.LJJI = new C2317631Fh0<>(0L);
    }
}
