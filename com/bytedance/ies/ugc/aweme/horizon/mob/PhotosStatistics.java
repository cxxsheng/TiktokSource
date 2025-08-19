package com.bytedance.ies.ugc.aweme.horizon.mob;

import X.C03CW;
import X.C0G0D;
import X.C1068800doJ;
import X.C1079320e5H;
import X.C14KB;
import X.C1660490tCe;
import X.C1661430tEA;
import X.C21588319Ty;
import com.bytedance.ies.ugc.aweme.photos.mob.EndMultiPhotoConsumeEvent$Params;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.util.AwemeUtilKt;
import com.ss.ugc.aweme.ImageUrlStruct;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class PhotosStatistics {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(EndMultiPhotoConsumeEvent$Params params) {
        Integer numValueOf;
        Intrinsics.checkNotNullParameter(params, "params");
        Aweme aweme = params.LIZ;
        if (aweme == null) {
            return;
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        String str = params.LIZIZ;
        String str2 = "";
        if (str == null) {
            str = "";
        }
        eventMapBuilderNewBuilder.appendParam("enter_from", str);
        String aid = aweme.getAid();
        if (aid == null) {
            aid = "";
        }
        eventMapBuilderNewBuilder.appendParam("group_id", aid);
        String authorUid = aweme.getAuthorUid();
        if (authorUid != null) {
            str2 = authorUid;
        }
        eventMapBuilderNewBuilder.appendParam("author_id", str2);
        List<ImageUrlStruct> list = aweme.images;
        if (list != null) {
            numValueOf = Integer.valueOf(list.size());
        } else {
            numValueOf = null;
        }
        eventMapBuilderNewBuilder.appendParam("pic_cnt", C0G0D.LJI(numValueOf));
        eventMapBuilderNewBuilder.appendParam("read_pic_cnt", params.LIZJ);
        eventMapBuilderNewBuilder.appendParam("leave_pic_location", params.LIZLLL);
        eventMapBuilderNewBuilder.appendParam("is_spread_title", params.LJ ? 1 : 0);
        eventMapBuilderNewBuilder.appendParam("read_comment_cnt", params.LJIIIIZZ);
        eventMapBuilderNewBuilder.appendParam("is_fold_title", params.LJFF ? 1 : 0);
        String str3 = params.LJI;
        if (str3 != null) {
            eventMapBuilderNewBuilder.appendParam("from_page", str3);
        }
        Boolean bool = params.LJII;
        if (bool != null) {
            eventMapBuilderNewBuilder.appendParam("have_spread", bool.booleanValue() ? 1 : 0);
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3("end_multi_photo_consume", eventMapBuilderNewBuilder.builder(), "com.bytedance.ies.ugc.aweme.horizon.mob.PhotosStatistics", "com.bytedance.ies.ugc.aweme.horizon.mob.PhotosStatistics", "logEndMultiPhotoConsume", "(Lcom/bytedance/ies/ugc/aweme/photos/mob/EndMultiPhotoConsumeEvent$Params;)V", "0");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void LIZIZ(C1661430tEA params, HashMap map) {
        Object objValueOf;
        String string;
        Object orNull;
        Intrinsics.checkNotNullParameter(params, "params");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", params.LIZIZ);
        eventMapBuilderNewBuilder.appendParam("enter_method", params.LJFF);
        eventMapBuilderNewBuilder.appendParam("group_id", params.LIZJ);
        eventMapBuilderNewBuilder.appendParam("author_id", params.LJII);
        eventMapBuilderNewBuilder.appendParam("log_pb", C14KB.LIZIZ(Integer.valueOf(params.LJI), params.LIZJ));
        eventMapBuilderNewBuilder.appendParam("pic_cnt", params.LIZLLL);
        eventMapBuilderNewBuilder.appendParam("text_length", params.LJIIIZ);
        eventMapBuilderNewBuilder.appendParam("pic_location", params.LJ + 1);
        eventMapBuilderNewBuilder.appendParam("slide_direction", params.LJIIIIZZ);
        Aweme aweme = params.LJIIJ;
        if (aweme != null) {
            objValueOf = Integer.valueOf(aweme.mediaType);
        } else {
            objValueOf = null;
        }
        eventMapBuilderNewBuilder.appendParam("media_type", objValueOf);
        eventMapBuilderNewBuilder.appendParam("text_on_pic", -1);
        Aweme aweme2 = params.LJIIJ;
        if (aweme2 != null) {
            List<ImageUrlStruct> list = aweme2.images;
            if (list != null && (orNull = CollectionsKt___CollectionsKt.getOrNull(list, params.LJ)) != null) {
                eventMapBuilderNewBuilder.appendParam("pic_ratio", AwemeUtilKt.LJII(CollectionsKt__CollectionsKt.mutableListOf(orNull)));
            }
            eventMapBuilderNewBuilder.appendParam("aweme_type", aweme2.getAwemeType());
            eventMapBuilderNewBuilder.appendParam("is_note", AwemeUtilKt.LJFF(aweme2));
            eventMapBuilderNewBuilder.appendParam("is_slides", C1660490tCe.LJIIJJI(aweme2) ? 1 : 0);
        }
        eventMapBuilderNewBuilder.appendParam("from_page", params.LJIILIIL);
        if (map != null) {
            String str = (String) map.get("search_id");
            String str2 = "";
            if (str == null) {
                str = "";
            }
            eventMapBuilderNewBuilder.appendParam("search_id", str);
            String str3 = (String) map.get("search_result_id");
            if (str3 == null) {
                str3 = "";
            }
            eventMapBuilderNewBuilder.appendParam("search_result_id", str3);
            eventMapBuilderNewBuilder.appendParam("search_params", map);
            String str4 = (String) map.get("is_fullscreen");
            if (str4 == null) {
                str4 = "";
            }
            eventMapBuilderNewBuilder.appendParam("is_fullscreen", str4);
            String str5 = (String) map.get("rank");
            if (str5 == null) {
                str5 = "";
            }
            eventMapBuilderNewBuilder.appendParam("rank", str5);
            String str6 = (String) map.get("hashtag_from_group_id");
            if (str6 != null) {
                str2 = str6;
            }
            eventMapBuilderNewBuilder.appendParam("hashtag_from_group_id", str2);
        }
        C21588319Ty.LIZIZ.LJFF(params.LJIIJ, params.LIZ, new PhotosStatistics$logPhotoSlideEvent$mapBuilder$3$1(eventMapBuilderNewBuilder));
        Map<String, ? extends Object> map2 = params.LJIILJJIL;
        if (map2 != null) {
            for (Map.Entry<String, ? extends Object> entry : map2.entrySet()) {
                Object value = entry.getValue();
                if (value != null && (string = value.toString()) != null) {
                    eventMapBuilderNewBuilder.appendParam(entry.getKey(), string);
                }
            }
        }
        C1068800doJ.LJFF(eventMapBuilderNewBuilder, C1079320e5H.LIZIZ(params.LIZ, params.LIZIZ, params.LIZJ), CollectionsKt__CollectionsKt.emptyList());
        TrackerAttributionWrapper.LJFF("multi_photo_slide", eventMapBuilderNewBuilder.builder(), CollectionsKt__CollectionsJVMKt.listOf(new C03CW(params.LJIIJ, params.LIZIZ)), "com.bytedance.ies.ugc.aweme.horizon.mob.PhotosStatistics", "com.bytedance.ies.ugc.aweme.horizon.mob.PhotosStatistics", "logPhotoSlideEvent", "(Lcom/ss/android/ugc/aweme/familiar/feed/api/model/SlidesDetailMobParams;Ljava/util/HashMap;)V");
    }
}
