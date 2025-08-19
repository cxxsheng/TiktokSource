package com.ss.android.ugc.aweme.panel.flashmob;

import X.C1338030koY;
import X.C16EO;
import android.content.Context;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.category.utils.CommonUtilsKt;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.feed.data.AwemeModelManager;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.initializer.AVServiceProxyImpl;
import com.ss.android.ugc.aweme.music.model.Music;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.external.ui.RecordConfig;
import com.ss.android.ugc.aweme.services.external.ui.StickerVideoConfig;
import com.ss.android.ugc.aweme.sticker.data.InteractStickerStruct;
import com.ss.android.ugc.aweme.utils.flashmob.FlashMobViewKeva;
import com.ss.ugc.aweme.FlashMobInfoStruct;
import com.ss.ugc.aweme.creative.FlashMobExtraData;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import kotlin.jvm.internal.ALambdaS893S0100000_9;
import kotlin.jvm.internal.ALambdaS91S1200000_9;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes22.dex */
public final class FlashMobFeedUtils {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(Context context, Aweme aweme, FeedParam feedParam, String shootWay, String enterFrom, C1338030koY c1338030koY) {
        InteractStickerStruct interactStickerStruct;
        String str;
        String str2;
        String aid;
        String str3;
        String str4;
        String str5;
        String str6;
        JSONObject jSONObject;
        String strLIZ;
        FlashMobInfoStruct flashMobInfoStruct;
        FlashMobInfoStruct flashMobInfoStruct2;
        FlashMobInfoStruct flashMobInfoStruct3;
        FlashMobInfoStruct flashMobInfoStruct4;
        FlashMobInfoStruct flashMobInfoStruct5;
        List<InteractStickerStruct> interactStickerStructs;
        Object next;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(feedParam, "feedParam");
        Intrinsics.checkNotNullParameter(shootWay, "shootWay");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        if (aweme != null && (interactStickerStructs = aweme.getInteractStickerStructs()) != null) {
            Iterator<T> it = interactStickerStructs.iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    if (((InteractStickerStruct) next).getType() == 24) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            interactStickerStruct = (InteractStickerStruct) next;
        } else {
            interactStickerStruct = null;
        }
        StickerVideoConfig stickerVideoConfig = new StickerVideoConfig();
        stickerVideoConfig.setFlashMobStickerStruct(interactStickerStruct);
        InteractStickerStruct flashMobStickerStruct = stickerVideoConfig.getFlashMobStickerStruct();
        if (flashMobStickerStruct != null) {
            flashMobStickerStruct.setType(24);
        }
        InteractStickerStruct flashMobStickerStruct2 = stickerVideoConfig.getFlashMobStickerStruct();
        if (flashMobStickerStruct2 != null && (flashMobInfoStruct5 = flashMobStickerStruct2.flashMobInfo) != null) {
            flashMobInfoStruct5.isJoinMode = true;
        }
        FlashMobExtraData flashMobExtraData = new FlashMobExtraData(null, null, null, null, null, null, null, null, null);
        flashMobExtraData.setMode(1);
        if (interactStickerStruct != null && (flashMobInfoStruct4 = interactStickerStruct.flashMobInfo) != null) {
            str = flashMobInfoStruct4.id;
        } else {
            str = null;
        }
        flashMobExtraData.setFlashMobId(str);
        if (interactStickerStruct != null && (flashMobInfoStruct3 = interactStickerStruct.flashMobInfo) != null) {
            str2 = flashMobInfoStruct3.text;
        } else {
            str2 = null;
        }
        flashMobExtraData.setFlashMobTitle(str2);
        stickerVideoConfig.setFlashMobExtraData(flashMobExtraData);
        String string = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        LIZIZ(context, aweme, stickerVideoConfig, shootWay, enterFrom, string, false, c1338030koY, feedParam);
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", enterFrom);
        eventMapBuilderNewBuilder.appendParam("creation_id", string);
        eventMapBuilderNewBuilder.appendParam("shoot_way", shootWay);
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        eventMapBuilderNewBuilder.appendParam("group_id", aid);
        HashMap<String, String> map = feedParam.logExtra;
        if (map != null) {
            str3 = map.get("shoot_enter_detail_method");
        } else {
            str3 = null;
        }
        eventMapBuilderNewBuilder.appendParam("shoot_enter_detail_method", str3);
        if (interactStickerStruct != null && (flashMobInfoStruct2 = interactStickerStruct.flashMobInfo) != null) {
            str4 = flashMobInfoStruct2.text;
        } else {
            str4 = null;
        }
        eventMapBuilderNewBuilder.appendParam("flash_mob_title", str4);
        if (interactStickerStruct != null && (flashMobInfoStruct = interactStickerStruct.flashMobInfo) != null) {
            str5 = flashMobInfoStruct.id;
        } else {
            str5 = null;
        }
        eventMapBuilderNewBuilder.appendParam("flash_mob_id", str5);
        eventMapBuilderNewBuilder.appendParam("previous_page", feedParam.getPreviousPage());
        eventMapBuilderNewBuilder.appendParam(AVServiceProxyImpl.createIAVServiceProxybyMonsterPlugin(false).getShootMobService().getShootCommonParams());
        HashMap<String, String> map2 = feedParam.logExtra;
        if (map2 != null) {
            str6 = map2.get("item_trends_type");
        } else {
            str6 = null;
        }
        eventMapBuilderNewBuilder.appendParam("item_trends_type", str6);
        AwemeModelManager.LIZ.getClass();
        eventMapBuilderNewBuilder.appendParam("last_group_id", AwemeModelManager.LIZ().LIZ);
        if (c1338030koY != null && (strLIZ = c1338030koY.LIZ()) != null) {
            if (strLIZ.length() == 0) {
                strLIZ = "{}";
            }
            jSONObject = new JSONObject(strLIZ);
        } else {
            jSONObject = null;
        }
        CommonUtilsKt.LIZIZ(eventMapBuilderNewBuilder, jSONObject);
        IExternalService.Companion.asyncSpi(null).execute(new ALambdaS893S0100000_9(eventMapBuilderNewBuilder, 247));
    }

    public static void LIZIZ(Context context, Aweme aweme, StickerVideoConfig stickerVideoConfig, String str, String str2, String str3, boolean z, C1338030koY c1338030koY, FeedParam feedParam) {
        Integer numValueOf;
        String aid;
        String str4;
        HashMap<String, String> map;
        String str5;
        HashMap<String, String> map2;
        String mid;
        Music music;
        RecordConfig.Builder builder = new RecordConfig.Builder();
        builder.shootWay(str);
        if (aweme != null) {
            numValueOf = Integer.valueOf(aweme.getAwemeType());
        } else {
            numValueOf = null;
        }
        builder.awemeType(numValueOf);
        builder.stickerVideoConfig(stickerVideoConfig);
        if (!z) {
            if (aweme == null || (music = aweme.getMusic()) == null || (mid = music.getMid()) == null) {
                mid = "";
            }
            String strLJJIJIIJIL = C16EO.LJJIJIIJIL(aweme);
            builder.musicId(mid);
            builder.sticker(strLJJIJIIJIL);
        }
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        builder.fromGroupId(aid);
        builder.shootEnterFrom(str2);
        if (feedParam != null && (map2 = feedParam.logExtra) != null) {
            str4 = map2.get("shoot_enter_detail_method");
        } else {
            str4 = null;
        }
        builder.enterDetailMethod(str4);
        HashMap map3 = new HashMap();
        if (feedParam != null && (map = feedParam.logExtra) != null && (str5 = map.get("item_trends_type")) != null && str5.length() > 0) {
            map3.put("item_trends_type", str5);
        }
        builder.passThroughMobParams(map3);
        if (c1338030koY != null) {
            builder.activityMobContent(c1338030koY.LIZ());
            Integer numLIZIZ = c1338030koY.LIZIZ();
            if (numLIZIZ != null) {
                builder.activityVideoType(numLIZIZ.intValue());
            }
            String strLIZLLL = c1338030koY.LIZLLL();
            if (strLIZLLL != null && strLIZLLL.length() != 0) {
                builder.shootWay(strLIZLLL);
            }
            String strLIZJ = c1338030koY.LIZJ();
            if (strLIZJ != null && strLIZJ.length() != 0) {
                builder.enterFrom(strLIZJ);
            }
        }
        FlashMobViewKeva.INSTANCE.clearReCreateStruct(str3);
        try {
            IExternalService.Companion.asyncSpi(null).execute(new ALambdaS91S1200000_9(context, builder, str3, 7));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pa.fla1.fla25", "strec", "java/lang/Exception", ProfileManager.VERSION);
        }
    }
}
