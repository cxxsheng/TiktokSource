package com.bytedance.iac.iacGen.impl;

import com.bytedance.iac.iacGen.api.IntegrationApi;
import com.google.common.collect.HashBiMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes47.dex */
public final class IntegrationImpl implements IntegrationApi {
    public static volatile IntegrationImpl LIZLLL;
    public final Map<String, List<String>> LIZ = MapsKt__MapsKt.mapOf(TuplesKt.to("com.ss.android.ugc.aweme.aliyun_verify", CollectionsKt__CollectionsJVMKt.listOf("com.ss.android.ugc.aweme.aliyun_verify")), TuplesKt.to("com.ss.android.ugc.aweme.asrso", CollectionsKt__CollectionsJVMKt.listOf("com.ss.android.ugc.aweme.asrso")), TuplesKt.to("com.bytedance.aweme.map.plugin", CollectionsKt__CollectionsJVMKt.listOf("com.bytedance.aweme.map.plugin")), TuplesKt.to("com.ss.android.ugc.aweme.bgpatch", CollectionsKt__CollectionsJVMKt.listOf("com.ss.android.ugc.aweme.bgpatch")), TuplesKt.to("com.ss.android.ugc.aweme.bytecast", CollectionsKt__CollectionsJVMKt.listOf("com.ss.android.ugc.aweme.bytecast")), TuplesKt.to("com.ss.android.ies.mira.bytenn", CollectionsKt__CollectionsJVMKt.listOf("com.ss.android.ies.mira.bytenn")), TuplesKt.to("com.ss.android.ugc.aweme.bytevc1enc10b", CollectionsKt__CollectionsJVMKt.listOf("com.ss.android.ugc.aweme.bytevc1enc10b")), TuplesKt.to("com.ss.android.ugc.aweme.cert_plugin", CollectionsKt__CollectionsJVMKt.listOf("com.ss.android.ugc.aweme.cert_plugin")), TuplesKt.to("com.ss.android.ugc.aweme.cjplugin", CollectionsKt__CollectionsJVMKt.listOf("com.ss.android.ugc.aweme.cjplugin")), TuplesKt.to("m.l.plugin.document_plugin", CollectionsKt__CollectionsJVMKt.listOf("m.l.plugin.document_plugin")), TuplesKt.to("com.ss.android.ugc.aweme.ecomcs.im.plugin", CollectionsKt__CollectionsJVMKt.listOf("com.ss.android.ugc.aweme.ecomcs.im.plugin")), TuplesKt.to("com.ss.android.ugc.aweme.flow", CollectionsKt__CollectionsJVMKt.listOf("com.ss.android.ugc.aweme.flow")), TuplesKt.to("com.ss.android.ugc.aweme.iesvideoclip", CollectionsKt__CollectionsJVMKt.listOf("com.ss.android.ugc.aweme.iesvideoclip")), TuplesKt.to("com.ss.android.ugc.aweme.im.biz.plugin", CollectionsKt__CollectionsJVMKt.listOf("com.ss.android.ugc.aweme.im.biz.plugin")), TuplesKt.to("com.ss.android.ugc.aweme.life_service.im", CollectionsKt__CollectionsJVMKt.listOf("com.ss.android.ugc.aweme.life_service.im")), TuplesKt.to("com.ss.android.ugc.aweme.v8", CollectionsKt__CollectionsJVMKt.listOf("com.ss.android.ugc.aweme.v8")), TuplesKt.to("com.ss.android.ugc.aweme.vmsdk_plugin", CollectionsKt__CollectionsJVMKt.listOf("com.ss.android.ugc.aweme.vmsdk_plugin")), TuplesKt.to("com.ss.android.ugc.aweme.miniapp", CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"com.ss.android.ugc.aweme.miniapp", "com.ss.android.ugc.aweme.v8", "com.ss.android.ugc.aweme.vmsdk_plugin"})), TuplesKt.to("m.l.novel", CollectionsKt__CollectionsJVMKt.listOf("m.l.novel")), TuplesKt.to("com.ss.android.ugc.aweme.pcdn", CollectionsKt__CollectionsJVMKt.listOf("com.ss.android.ugc.aweme.pcdn")), TuplesKt.to("com.ss.android.ugc.aweme.pgo", CollectionsKt__CollectionsJVMKt.listOf("com.ss.android.ugc.aweme.pgo")), TuplesKt.to("com.ss.android.ugc.aweme.projectscreen_plugin", CollectionsKt__CollectionsJVMKt.listOf("com.ss.android.ugc.aweme.projectscreen_plugin")), TuplesKt.to("com.ss.android.ugc.aweme.publish_test", CollectionsKt__CollectionsJVMKt.listOf("com.ss.android.ugc.aweme.publish_test")), TuplesKt.to("com.ss.android.live.pullstreamso", CollectionsKt__CollectionsJVMKt.listOf("com.ss.android.live.pullstreamso")), TuplesKt.to("com.ss.android.ugc.aweme.rewarded_ad_plugin", CollectionsKt__CollectionsJVMKt.listOf("com.ss.android.ugc.aweme.rewarded_ad_plugin")), TuplesKt.to("com.bytedance.aweme.smart_client_plugin", CollectionsKt__CollectionsJVMKt.listOf("com.bytedance.aweme.smart_client_plugin")), TuplesKt.to("com.ss.android.ugc.aweme.subjectiveevaluation", CollectionsKt__CollectionsJVMKt.listOf("com.ss.android.ugc.aweme.subjectiveevaluation")), TuplesKt.to("com.ss.android.ugc.aweme.videocache_v2", CollectionsKt__CollectionsJVMKt.listOf("com.ss.android.ugc.aweme.videocache_v2")), TuplesKt.to("com.ss.android.ugc.aweme.plugin.llama.engine", CollectionsKt__CollectionsJVMKt.listOf("com.ss.android.ugc.aweme.plugin.llama.engine")), TuplesKt.to("com.ss.android.ugc.aweme.plugin.xground.player", CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"com.ss.android.ugc.aweme.plugin.xground.player", "com.ss.android.ugc.aweme.pgo", "com.ss.android.ugc.aweme.plugin.llama.engine"})), TuplesKt.to("com.ss.android.ugc.aweme.bvc2dsp", CollectionsKt__CollectionsJVMKt.listOf("com.ss.android.ugc.aweme.bvc2dsp")), TuplesKt.to("com.ss.android.ugc.aweme.ttmp_pgo", CollectionsKt__CollectionsJVMKt.listOf("com.ss.android.ugc.aweme.ttmp_pgo")), TuplesKt.to("com.ss.android.ies.live.liveresource", CollectionsKt__CollectionsJVMKt.listOf("com.ss.android.ies.live.liveresource")));
    public final Set<String> LIZIZ = SetsKt__SetsKt.setOf((Object[]) new String[]{"com.ss.android.ugc.aweme.bytenn_general", "m.l.plugin.tools_plugin", "m.l.plugin.vebase_plugin", "m.l.plugin.veffect_engine", "com.ss.android.ugc.aweme.ecom_pigeon", "com.ss.android.ugc.aweme.xrtc.plugin", "com.ss.android.ugc.aweme.hive.standard", "com.ss.android.ugc.aweme.classroom", "com.ss.android.live.broadcast", "m.l.live.plugin", "com.ss.android.ugc.aweme.teen", "m.l.plugin.life_live_dsl", "com.ss.android.ugc.aweme.search_lite_plugin", "com.ss.android.ugc.aweme.search_novel", "com.bytedance.android.shopping.lite", "com.ss.ttm.player.afln.plugin"});
    public final Set<String> LIZJ = SetsKt__SetsKt.setOf((Object[]) new String[]{"com.ss.android.ugc.aweme.bytenn_general", "com.bytedance.aweme.smart_client_plugin", "com.ss.android.ugc.aweme.rewarded_ad_plugin", "com.ss.android.ies.mira.bytenn", "com.ss.android.ugc.aweme.bytevc1enc10b", "com.ss.android.ugc.aweme.subjectiveevaluation", "m.l.plugin.tools_plugin", "m.l.plugin.vebase_plugin", "m.l.plugin.veffect_engine", "com.ss.android.ugc.aweme.vmsdk_plugin", "com.ss.android.ugc.aweme.ecomcs.im.plugin", "com.ss.android.ugc.aweme.ecom_pigeon", "com.ss.android.ugc.aweme.cjplugin", "com.ss.android.ugc.aweme.flow", "m.l.plugin.document_plugin", "com.ss.android.ugc.aweme.im.biz.plugin", "com.ss.android.ugc.aweme.xrtc.plugin", "com.ss.android.ugc.aweme.hive.standard", "com.ss.android.ugc.aweme.classroom", "com.ss.android.ugc.aweme.asrso", "com.ss.android.ugc.aweme.bgpatch", "com.ss.android.ugc.aweme.iesvideoclip", "com.ss.android.live.broadcast", "com.ss.android.ies.live.liveresource", "com.ss.android.ugc.aweme.pcdn", "com.ss.android.live.pullstreamso", "m.l.live.plugin", "com.ss.android.ugc.aweme.bytecast", "com.ss.android.ugc.aweme.projectscreen_plugin", "com.ss.android.ugc.aweme.teen", "com.ss.android.ugc.aweme.miniapp", "com.ss.android.ugc.aweme.v8", "m.l.novel", "com.ss.android.ugc.aweme.plugin.llama.engine", "com.ss.android.ugc.aweme.plugin.xground.player", "com.bytedance.aweme.map.plugin", "m.l.plugin.life_live_dsl", "com.ss.android.ugc.aweme.life_service.im", "com.ss.android.ugc.aweme.publish_test", "com.ss.android.ugc.aweme.search_lite_plugin", "com.ss.android.ugc.aweme.search_novel", "com.bytedance.android.shopping.lite", "com.ss.android.ugc.aweme.aliyun_verify", "com.ss.android.ugc.aweme.cert_plugin", "com.ss.android.ugc.aweme.bvc2dsp", "com.ss.ttm.player.afln.plugin", "com.ss.android.ugc.aweme.pgo", "com.ss.android.ugc.aweme.ttmp_pgo", "com.ss.android.ugc.aweme.videocache_v2"});

    public static IntegrationImpl LIZLLL() {
        if (LIZLLL == null) {
            synchronized (IntegrationImpl.class) {
                if (LIZLLL == null) {
                    LIZLLL = new IntegrationImpl();
                }
            }
        }
        return LIZLLL;
    }

    @Override // com.bytedance.iac.iacGen.api.IntegrationApi
    public final Set<String> LIZ() {
        return this.LIZ.keySet();
    }

    public IntegrationImpl() {
        HashBiMap hashBiMapCreate = HashBiMap.create(35);
        hashBiMapCreate.put("com.ss.android.ugc.aweme.aliyun_verify", "aliyun_verify_plugin");
        hashBiMapCreate.put("com.ss.android.ugc.aweme.asrso", "asr_plugin");
        hashBiMapCreate.put("com.bytedance.aweme.map.plugin", "aweme_map_plugin");
        hashBiMapCreate.put("com.ss.android.ugc.aweme.bgpatch", "bgpatch_plugin");
        hashBiMapCreate.put("com.ss.android.ugc.aweme.bytecast", "bytecast_plugin");
        hashBiMapCreate.put("com.ss.android.ies.mira.bytenn", "bytenn_plugin");
        hashBiMapCreate.put("com.ss.android.ugc.aweme.bytevc1enc10b", "bytevc1enc10b_plugin");
        hashBiMapCreate.put("com.ss.android.ugc.aweme.cert_plugin", "cert_plugin");
        hashBiMapCreate.put("com.ss.android.ugc.aweme.cjplugin", "cj_plugin");
        hashBiMapCreate.put("m.l.plugin.document_plugin", "document_plugin");
        hashBiMapCreate.put("com.ss.android.ugc.aweme.ecomcs.im.plugin", "ecom_cs_im_plugin");
        hashBiMapCreate.put("com.ss.android.ugc.aweme.flow", "flow_plugin");
        hashBiMapCreate.put("com.ss.android.ugc.aweme.iesvideoclip", "iesvideoclip_plugin");
        hashBiMapCreate.put("com.ss.android.ugc.aweme.im.biz.plugin", "im_biz_plugin");
        hashBiMapCreate.put("com.ss.android.ugc.aweme.life_service.im", "life_service_im_plugin");
        hashBiMapCreate.put("com.ss.android.ugc.aweme.miniapp", "miniapp_plugin");
        hashBiMapCreate.put("m.l.novel", "novel_plugin");
        hashBiMapCreate.put("com.ss.android.ugc.aweme.pcdn", "pcdn_plugin");
        hashBiMapCreate.put("com.ss.android.ugc.aweme.pgo", "player_pgo_so_plugin");
        hashBiMapCreate.put("com.ss.android.ugc.aweme.projectscreen_plugin", "projectscreen_plugin");
        hashBiMapCreate.put("com.ss.android.ugc.aweme.publish_test", "publish_test_plugin");
        hashBiMapCreate.put("com.ss.android.live.pullstreamso", "pullstreamso");
        hashBiMapCreate.put("com.ss.android.ugc.aweme.rewarded_ad_plugin", "rewarded_ad_plugin");
        hashBiMapCreate.put("com.bytedance.aweme.smart_client_plugin", "smart_client_plugin");
        hashBiMapCreate.put("com.ss.android.ugc.aweme.subjectiveevaluation", "subjective_evaluation");
        hashBiMapCreate.put("com.ss.android.ugc.aweme.v8", "v8");
        hashBiMapCreate.put("com.ss.android.ugc.aweme.videocache_v2", "videocachepluginv2");
        hashBiMapCreate.put("com.ss.android.ugc.aweme.vmsdk_plugin", "vmsdk_plugin");
        hashBiMapCreate.put("com.ss.android.ugc.aweme.plugin.xground.player", "xground_player");
        hashBiMapCreate.put("com.ss.android.ugc.aweme.plugin.llama.engine", "llama_engine");
        hashBiMapCreate.put("com.ss.android.ugc.aweme.bvc2dsp", "bvc2dsp_plugin");
        hashBiMapCreate.put("com.ss.android.ugc.aweme.ttmp_pgo", "ttmp_pgo_plugin");
        hashBiMapCreate.put("com.ss.android.ies.live.liveresource", "livesoplugin");
        Intrinsics.checkNotNullExpressionValue(hashBiMapCreate.inverse(), "inverse(...)");
    }

    @Override // com.bytedance.iac.iacGen.api.IntegrationApi
    public final boolean LIZJ(String packageName) {
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        return this.LIZIZ.contains(packageName);
    }

    @Override // com.bytedance.iac.iacGen.api.IntegrationApi
    public final List<String> LIZIZ(String packageName) {
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        List<String> list = this.LIZ.get(packageName);
        if (list == null) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        return list;
    }
}
