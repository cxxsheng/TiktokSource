package com.ss.android.ugc.aweme.init.runnable;

import X.C1532150pre;
import com.bytedance.android.btm.api.inner.ALogger;
import com.bytedance.android.livesdk.gecko.LiveResourcesDistribution;
import com.bytedance.forest.Forest;
import com.bytedance.forest.model.RequestOperation;
import com.bytedance.forest.model.RequestParams;
import com.bytedance.geckox.GeckoClient;
import com.bytedance.geckox.GeckoClientManager;
import com.bytedance.geckox.model.CheckRequestBodyModel;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.AFLambdaS329S0000000_31;
import kotlin.jvm.internal.ALambdaS862S0100000_31;
import org.json.JSONObject;

/* loaded from: classes26.dex */
public final class BCMConfigLoader extends BCMForestLoader {
    public int LJI;

    public BCMConfigLoader() {
        super("bcm_config", true);
    }

    @Override // com.ss.android.ugc.aweme.init.runnable.BCMForestLoader, X.InterfaceC2302981EyT
    public final void LIZ() {
        ALogger.INSTANCE.bcm("BcmConfig", false, new ALambdaS862S0100000_31(this, 380));
        int i = this.LJI;
        if (i < 3) {
            this.LJI = i + 1;
            this.LJFF = -1L;
            LiveResourcesDistribution.INSTANCE.deleteChannel(this.LIZ);
            ThreadPoolHelper.getDefaultExecutor().execute(new Runnable() { // from class: X.0olx
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    GeckoClientManager geckoClientManager = GeckoClientManager.INSTANCE;
                    this.a.getClass();
                    C1532150pre c1532150pre = C1532150pre.LJ;
                    String strLIZIZ = c1532150pre.LIZIZ();
                    String str = "";
                    if (strLIZIZ == null) {
                        strLIZIZ = "";
                    }
                    GeckoClient geckoClientFromRegister = geckoClientManager.getGeckoClientFromRegister(strLIZIZ);
                    if (geckoClientFromRegister != null) {
                        this.a.getClass();
                        String strLIZIZ2 = c1532150pre.LIZIZ();
                        if (strLIZIZ2 != null) {
                            str = strLIZIZ2;
                        }
                        geckoClientFromRegister.checkUpdateMulti(MapsKt__MapsJVMKt.mapOf(TuplesKt.to(str, CollectionsKt__CollectionsJVMKt.listOf(new CheckRequestBodyModel.TargetChannel(this.a.LIZ)))));
                    }
                }
            });
        }
    }

    @Override // com.ss.android.ugc.aweme.init.runnable.BCMForestLoader
    public final RequestOperation LIZJ() {
        String str;
        RequestParams requestParams = new RequestParams(null, 1, null);
        requestParams.setChannel(this.LIZ);
        requestParams.setBundle(this.LIZIZ);
        requestParams.setDisableBuiltin(true);
        requestParams.setEnableCDNCache(Boolean.TRUE);
        Forest forest = (Forest) this.LIZLLL.getValue();
        StringBuilder sb = StringBuilderCache.get();
        if (C1532150pre.LJII()) {
            str = "https://lf0-geckocdn.bytedance.net/obj/gecko-internal/10180/gecko/resource/";
        } else {
            str = "https://lf-webcast-sourcecdn-tos.bytegecko.com/obj/byte-gurd-source/10181/gecko/resource/";
        }
        sb.append(str);
        sb.append(this.LIZ);
        sb.append('/');
        sb.append(this.LIZIZ);
        return forest.createSyncRequest(StringBuilderCache.release(sb), requestParams);
    }

    @Override // com.ss.android.ugc.aweme.init.runnable.BCMForestLoader, X.InterfaceC2302981EyT
    public final JSONObject getDefault() {
        ALogger.INSTANCE.bcm("BcmConfig", false, AFLambdaS329S0000000_31.get$arr$(323));
        return new JSONObject().put("bcm_in_chain", CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"search_id", "product_id", "bcm_share_id", "bcm_em_id", "ug_ecom_channel_id", "summary_track_id", "author_id", "group_id", "room_id", "promotion_id", "search_result_id", "list_item_id", "search_third_item_id", "cart_id", "video_id", "qrec_join_key", "ads_material_id", "doudian_crm_reach_id", "card_unique_id", "interact_id", "ecom_search_group_id", "mix_session_id"}));
    }
}
