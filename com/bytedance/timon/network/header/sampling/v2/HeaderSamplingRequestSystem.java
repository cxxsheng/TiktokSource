package com.bytedance.timon.network.header.sampling.v2;

import X.C1242550iKY;
import X.InterfaceC1242780iKv;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.timon.network.api.v2.service.IWebViewModuleFilterServiceV2;
import com.bytedance.timon.network.header.sampling.config.HeaderSamplingConfig;
import com.bytedance.timon.network.header.sampling.config.HeaderSamplingConfigManager;
import com.bytedance.timon.network.impl.v2.NetworkCoreService;
import com.bytedance.timonbase.scene.ScenesDetector;
import com.bytedance.timonbase.v2.kit.Domain;
import com.bytedance.timonbase.v2.kit.HookType;
import com.bytedance.timonbase.v2.kit.ITimonSystem;
import com.bytedance.timonbase.v2.kit.Stage;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import com.tt.miniapphost.AppbrandHostConstants;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS325S0000000_27;
import kotlin.jvm.internal.ALambdaS526S0200000_1;
import kotlin.jvm.internal.Ref;

/* loaded from: classes21.dex */
public final class HeaderSamplingRequestSystem implements ITimonSystem {
    public static volatile HeaderSamplingRequestSystem LIZIZ;
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(312));

    public static HeaderSamplingRequestSystem LJFF() {
        if (LIZIZ == null) {
            synchronized (HeaderSamplingRequestSystem.class) {
                if (LIZIZ == null) {
                    LIZIZ = new HeaderSamplingRequestSystem();
                }
            }
        }
        return LIZIZ;
    }

    @Override // com.bytedance.timonbase.v2.kit.ITimonSystem
    public final boolean LIZLLL() {
        return false;
    }

    @Override // com.bytedance.timonbase.v2.kit.ITimonSystem
    public final String name() {
        return "HeaderSamplingRequestSystem";
    }

    @Override // com.bytedance.timonbase.v2.kit.ITimonSystem
    public final HookType LIZ() {
        return HookType.NETWORK;
    }

    @Override // com.bytedance.timonbase.v2.kit.ITimonSystem
    public final Domain domain() {
        return Domain.Privacy;
    }

    @Override // com.bytedance.timonbase.v2.kit.ITimonSystem
    public final Stage stage() {
        return Stage.NETWORK_BL_REQUEST;
    }

    @Override // com.bytedance.timonbase.v2.kit.ITimonSystem
    public final void LIZJ() {
        JsonObject jsonObjectLIZIZ;
        JsonElement jsonElement;
        if (!HeaderSamplingConfigManager.LIZIZ && (jsonObjectLIZIZ = NetworkCoreService.LIZLLL().LIZIZ("timon_http_sampling")) != null && (jsonElement = jsonObjectLIZIZ.get("http_sampling_enable")) != null && jsonElement.getAsBoolean()) {
            HeaderSamplingConfigManager.LIZ(jsonObjectLIZIZ);
        }
    }

    @Override // com.bytedance.timonbase.v2.kit.ITimonSystem
    public final boolean LJ(C1242550iKY<InterfaceC1242780iKv<?>> c1242550iKY) {
        HeaderSamplingConfig headerSamplingConfig = HeaderSamplingConfigManager.LIZ;
        if (headerSamplingConfig == null || !headerSamplingConfig.getHttpSamplingEnable() || ((IWebViewModuleFilterServiceV2) this.LIZ.getValue()).LIZ(c1242550iKY.LIZ, "HeaderSamplingRequestSystem")) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v4, types: [T, kotlin.Pair] */
    /* JADX WARN: Type inference failed for: r3v2, types: [T, kotlin.Pair] */
    /* JADX WARN: Type inference failed for: r3v3, types: [T, kotlin.Pair] */
    @Override // com.bytedance.timonbase.v2.kit.ITimonSystem
    public final ITimonSystem.ExecuteResult LIZIZ(C1242550iKY<InterfaceC1242780iKv<?>> c1242550iKY) {
        int ratio;
        int iMin;
        HeaderSamplingConfig headerSamplingConfig = HeaderSamplingConfigManager.LIZ;
        if (headerSamplingConfig != null) {
            InterfaceC1242780iKv<?> interfaceC1242780iKv = c1242550iKY.LIZ;
            final String headerKey = headerSamplingConfig.getHeaderKey();
            final int ratio2 = headerSamplingConfig.getGlobal().getRatio();
            final String category = headerSamplingConfig.getGlobal().getCategory();
            if (ratio2 == 1) {
                interfaceC1242780iKv.LIZIZ().LJI(headerKey, LJI(ratio2, category));
                return new ITimonSystem.ExecuteResult(1, new Function0<Map<String, ? extends String>>() { // from class: com.bytedance.timon.network.header.sampling.v2.HeaderSamplingRequestSystem$execute$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public /* bridge */ /* synthetic */ Map<String, ? extends String> invoke() {
                        String str = headerKey;
                        HeaderSamplingRequestSystem headerSamplingRequestSystem = this.this$0;
                        String str2 = category;
                        int i = ratio2;
                        headerSamplingRequestSystem.getClass();
                        return MapsKt__MapsJVMKt.mapOf(TuplesKt.to(str, HeaderSamplingRequestSystem.LJI(i, str2)));
                    }
                }, 4);
            }
            String host = interfaceC1242780iKv.getHost();
            String str = "";
            if (host == null) {
                host = "";
            }
            String path = interfaceC1242780iKv.getPath();
            if (path != null) {
                str = path;
            }
            HeaderSamplingConfig.HeaderSamplingPathConfig headerSamplingPathConfigLIZIZ = HeaderSamplingConfigManager.LIZIZ(host, str);
            if (headerSamplingPathConfigLIZIZ != null) {
                ratio = headerSamplingPathConfigLIZIZ.getRatio();
            } else {
                ratio = UserPublishActiveness.INVALID_VALUE;
            }
            HeaderSamplingConfig.Mode mode = headerSamplingConfig.getCondition().getMode();
            boolean z = ScenesDetector.LIZ;
            if (!ScenesDetector.LJI()) {
                iMin = mode.getHasAgreedPrivacy();
            } else {
                iMin = UserPublishActiveness.INVALID_VALUE;
            }
            if (ScenesDetector.LJIIIIZZ()) {
                iMin = Math.min(iMin, mode.isBasicMode());
            }
            if (ScenesDetector.LJIIJJI()) {
                iMin = Math.min(iMin, mode.isTeenMode());
            }
            if (ScenesDetector.LJIIJ()) {
                iMin = Math.min(iMin, mode.isSilentMode());
            }
            if (ScenesDetector.LJII()) {
                iMin = Math.min(iMin, mode.getAppStatus());
            }
            Ref.ObjectRef objectRef = new Ref.ObjectRef();
            ?? pair = new Pair(category, Integer.valueOf(ratio2));
            objectRef.element = pair;
            if (ratio < ((Number) pair.getSecond()).intValue()) {
                objectRef.element = new Pair(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH, Integer.valueOf(ratio));
            }
            if (iMin < ((Number) ((Pair) objectRef.element).getSecond()).intValue()) {
                objectRef.element = new Pair("mode", Integer.valueOf(iMin));
            }
            if (((Number) ((Pair) objectRef.element).getSecond()).intValue() != Integer.MAX_VALUE) {
                interfaceC1242780iKv.LIZIZ().LJI(headerKey, LJI(((Number) ((Pair) objectRef.element).getSecond()).intValue(), (String) ((Pair) objectRef.element).getFirst()));
                return new ITimonSystem.ExecuteResult(0, new ALambdaS526S0200000_1(this, objectRef, 18), 4);
            }
            return new ITimonSystem.ExecuteResult(0, (Function0) null, 6);
        }
        return new ITimonSystem.ExecuteResult(100, (Function0) null, 6);
    }

    public static String LJI(int i, String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("timon_");
        sb.append(str);
        sb.append('_');
        sb.append(i);
        return StringBuilderCache.release(sb);
    }
}
