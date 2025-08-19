package com.ss.android.ugc.aweme.ml.video.channel.repository.params;

import X.C0MF4;
import X.C1013680cNP;
import X.C1B45;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.window.DuxWindowAdaptManager;
import com.bytedance.dux.window.bean.AvailableWindowSize;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.back_ground_play.impl.KeepBgPlayServiceImpl;
import com.ss.android.ugc.aweme.familiar.feed.api.FeedPinchService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.ml.video.channel.strategy.RecommendByPlayProgressStrategy;
import com.ss.android.ugc.aweme.pad_api.common.IPadCommonServiceDelegate;
import com.ss.android.ugc.aweme.pad_api.experiment.PadSupportFilterTabExperiment;
import com.ss.android.ugc.aweme.pad_api.profile.IPadUIService;
import com.ss.ugc.aweme.ChanFeedVideoStruct;
import com.ss.ugc.aweme.RecallReasonStruct;
import com.xiaomi.mipush.sdk.Constants;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.ALambdaS877S0100000_46;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes42.dex */
public final class InnerFlowParams extends C1B45 {
    public final Aweme LJIIJJI;
    public final boolean LJIIL;
    public final String LJIILIIL;
    public final Lazy LJIILJJIL;

    @Override // X.C1B45
    public final String LIZLLL() {
        return this.LJIILIIL;
    }

    @Override // X.C1B45
    public final Map<String, String> LIZ() throws JSONException {
        String str;
        String str2;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("aweme_playinfos", RecommendByPlayProgressStrategy.LIZ());
        List listLIZ = C0MF4.LIZ();
        if (!listLIZ.isEmpty()) {
            linkedHashMap.put("repeat_gids", CollectionsKt___CollectionsKt.joinToString$default(listLIZ, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null));
        }
        String strLIZIZ = C1013680cNP.LIZIZ(false);
        if (strLIZIZ != null) {
            linkedHashMap.put("medium_video_ug_feature", strLIZIZ);
        }
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("yumme_auto_play_req", this.LJIIIZ);
        JsonObject jsonObject = new JsonObject();
        String str3 = "on";
        if (KeepBgPlayServiceImpl.LJFF().LIZJ()) {
            str = "on";
        } else {
            str = "off";
        }
        jsonObject.addProperty("background_switch_status", str);
        if (!FeedPinchService.INSTANCE.getPIPService().isFeedPIPEnable()) {
            str3 = "off";
        }
        jsonObject.addProperty("background_window_switch_type", str3);
        if (KeepBgPlayServiceImpl.LJFF().LIZLLL()) {
            str2 = "default";
        } else {
            str2 = "setting";
        }
        jsonObject.addProperty("background_switch_source", str2);
        jSONObject.put("background_info", jsonObject);
        linkedHashMap.put("client_extra", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
        return linkedHashMap;
    }

    @Override // X.C1B45
    public final Map<String, String> LIZJ() {
        String str;
        String str2;
        String str3;
        RecallReasonStruct recallReasonStruct;
        Map mapCreateMapBuilder = MapsKt__MapsJVMKt.createMapBuilder();
        mapCreateMapBuilder.put("inflow_entrance_id", String.valueOf(this.LJIIJJI.getAid()));
        mapCreateMapBuilder.put("inflow_rt", String.valueOf(this.LIZIZ));
        mapCreateMapBuilder.put("inflow_entrance_card", this.LJIILJJIL.getValue());
        ChanFeedVideoStruct chanFeedVideoStruct = this.LJIIJJI.chanFeedVideo;
        if (chanFeedVideoStruct != null) {
            str = chanFeedVideoStruct.type;
        } else {
            str = null;
        }
        mapCreateMapBuilder.put("inflow_entrance_type", String.valueOf(str));
        mapCreateMapBuilder.put("inflow_entrance_horizontal_type", String.valueOf(this.LJIIJJI.horizontalType));
        mapCreateMapBuilder.put("inflow_entrance_aweme_type", String.valueOf(this.LJIIJJI.getAwemeType()));
        ChanFeedVideoStruct chanFeedVideoStruct2 = this.LJIIJJI.chanFeedVideo;
        if (chanFeedVideoStruct2 != null && (recallReasonStruct = chanFeedVideoStruct2.recallReason) != null) {
            str2 = recallReasonStruct.type;
        } else {
            str2 = null;
        }
        mapCreateMapBuilder.put("inflow_entrance_recall_type", String.valueOf(str2));
        if (this.LJIIL) {
            str3 = ProfileManager.VERSION;
        } else {
            str3 = "0";
        }
        mapCreateMapBuilder.put("inflow_recall_type", str3);
        if (PadSupportFilterTabExperiment.LIZ()) {
            mapCreateMapBuilder.put("vertical_filter_allowed", "true");
        }
        if (this.LIZ) {
            if (this.LJIIL) {
                mapCreateMapBuilder.put("preload_type", "2");
            } else {
                mapCreateMapBuilder.put("preload_type", ProfileManager.VERSION);
            }
        }
        if (IPadUIService.LIZ.getInstance().LIZIZ()) {
            IPadCommonServiceDelegate iPadCommonServiceDelegate = IPadCommonServiceDelegate.INSTANCE;
            mapCreateMapBuilder.put("is_pad_landscape", String.valueOf(iPadCommonServiceDelegate.LJJIIJZLJL()));
            mapCreateMapBuilder.put("pad_window_type", iPadCommonServiceDelegate.LJJI(null));
            DuxWindowAdaptManager.INSTANCE.getClass();
            AvailableWindowSize availableWindowSizeLJII = DuxWindowAdaptManager.LJII(null);
            mapCreateMapBuilder.put("pad_window_width", String.valueOf(availableWindowSizeLJII.LIZJ));
            mapCreateMapBuilder.put("pad_window_height", String.valueOf(availableWindowSizeLJII.LIZLLL));
        }
        return MapsKt__MapsJVMKt.build(mapCreateMapBuilder);
    }

    public InnerFlowParams(Aweme aweme, boolean z) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        this.LJIIJJI = aweme;
        this.LJIIL = z;
        this.LJIILIIL = ProfileManager.VERSION;
        this.LJIILJJIL = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 919));
    }
}
