package com.bytedance.android.livesdk.livecommerce.playback.utils;

import X.C19884812kN;
import X.C624970OWm;
import android.content.Context;
import android.text.TextUtils;
import com.bytedance.android.ec.core.abtest.ECSettingKeys;
import com.bytedance.android.ec.core.plugin.PluginResourcesKt;
import com.bytedance.android.ec.model.playback.ExplainPlaybackRequest;
import com.bytedance.android.ec.sdk.helper.ECAppInfoService;
import com.bytedance.android.livesdk.livecommerce.model.FilterNullArrayList;
import com.ss.android.ugc.aweme.R;
import com.xiaomi.mipush.sdk.Constants;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.Arrays;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class ExplainPlaybackUtils {
    public static final /* synthetic */ int LIZ = 0;

    public static Context LIZIZ() {
        return ECAppInfoService.INSTANCE.getApplicationContext();
    }

    public static boolean LIZLLL() {
        if (ECSettingKeys.getEC_LIVE_REPLAY_PAGE_OPT() == LiveReplayPageOptEnums.DEFAULT.getTrial()) {
            return true;
        }
        return false;
    }

    public static boolean LJ(String str) {
        return TextUtils.equals(str, "search");
    }

    public static FilterNullArrayList LIZ(ExplainPlaybackRequest requestParams) {
        Intrinsics.checkNotNullParameter(requestParams, "requestParams");
        FilterNullArrayList filterNullArrayList = new FilterNullArrayList();
        filterNullArrayList.add(new C19884812kN("promotion_id", requestParams.getPromotionId()));
        String originFragmentId = requestParams.getOriginFragmentId();
        if (originFragmentId == null) {
            originFragmentId = "0";
        }
        filterNullArrayList.add(new C19884812kN("fragment_id", originFragmentId));
        if (C624970OWm.LJFF()) {
            filterNullArrayList.add(new C19884812kN("author_id", "0"));
            filterNullArrayList.add(new C19884812kN("author_open_id", requestParams.getAuthorId()));
        } else {
            filterNullArrayList.add(new C19884812kN("author_id", requestParams.getAuthorId()));
        }
        filterNullArrayList.add(new C19884812kN("room_id", requestParams.getRoomId()));
        filterNullArrayList.add(new C19884812kN("source_page", requestParams.getSourcePage()));
        filterNullArrayList.add(new C19884812kN("entrance_info", requestParams.getEntranceInfo()));
        filterNullArrayList.add(new C19884812kN("carrier_source", requestParams.getCarrierSource()));
        filterNullArrayList.add(new C19884812kN("need_adapt_addr", String.valueOf(requestParams.getNeedAdaptAddr())));
        filterNullArrayList.add(new C19884812kN("modelType", String.valueOf(requestParams.getModelType())));
        String enterScene = requestParams.getEnterScene();
        if (enterScene == null) {
            enterScene = "";
        }
        filterNullArrayList.add(new C19884812kN("enter_scene", enterScene));
        if (!LIZLLL()) {
            filterNullArrayList.add(new C19884812kN("need_room_replays", String.valueOf(requestParams.getEnableMultiCard())));
            filterNullArrayList.add(new C19884812kN("is_first_page", String.valueOf(requestParams.isFirstPage())));
            filterNullArrayList.add(new C19884812kN("page_size", String.valueOf(requestParams.getPageSize())));
            List<String> promotionIDs = requestParams.getPromotionIDs();
            if (promotionIDs != null && !promotionIDs.isEmpty()) {
                filterNullArrayList.add(new C19884812kN("promotion_ids", CollectionsKt___CollectionsKt.joinToString$default(promotionIDs, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, (ExplainPlaybackUtils$convertInputParamsToCommentaryParams$1$1) new Function1<String, CharSequence>() { // from class: com.bytedance.android.livesdk.livecommerce.playback.utils.ExplainPlaybackUtils$convertInputParamsToCommentaryParams$1$1
                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ CharSequence invoke(String str) throws UnsupportedEncodingException {
                        String strEncode = URLEncoder.encode(str, "UTF-8");
                        Intrinsics.checkNotNullExpressionValue(strEncode, "encode(...)");
                        return strEncode;
                    }
                }, 30, null)));
            }
        }
        return filterNullArrayList;
    }

    public static String LIZJ(long j, Context context) {
        String strValueOf;
        String strValueOf2;
        Intrinsics.checkNotNullParameter(context, "context");
        long j2 = j / 1000;
        long j3 = 60;
        long j4 = j2 % j3;
        long j5 = (j2 / j3) % j3;
        if (j4 < 10) {
            strValueOf = PluginResourcesKt.string(context, R.string.__res_0x7f1127b3, Long.valueOf(j4));
        } else {
            strValueOf = String.valueOf(j4);
        }
        if (j5 < 10) {
            strValueOf2 = PluginResourcesKt.string(context, R.string.__res_0x7f1127b3, Long.valueOf(j5));
        } else {
            strValueOf2 = String.valueOf(j5);
        }
        String str = String.format(PluginResourcesKt.string(context, R.string.__res_0x7f1127c4), Arrays.copyOf(new Object[]{strValueOf2, strValueOf}, 2));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }
}
