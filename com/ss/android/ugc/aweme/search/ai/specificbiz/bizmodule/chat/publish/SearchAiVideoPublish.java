package com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.publish;

import X.C1207810hQW;
import X.C517580KBl;
import X.C897670Z3i;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes20.dex */
public final class SearchAiVideoPublish {
    public static final /* synthetic */ int LIZ = 0;

    public static final class Companion {
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Removed duplicated region for block: B:37:0x00b3  */
        /* JADX WARN: Type inference failed for: r1v15, types: [T, java.util.LinkedHashMap] */
        /* JADX WARN: Type inference failed for: r8v4, types: [T, kotlinx.coroutines.Job] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public static void LIZLLL(final java.lang.String r37, final androidx.fragment.app.FragmentActivity r38, final X.C1207810hQW r39, java.util.Map r40) {
            /*
                Method dump skipped, instructions count: 505
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.publish.SearchAiVideoPublish.Companion.LIZLLL(java.lang.String, androidx.fragment.app.FragmentActivity, X.0hQW, java.util.Map):void");
        }

        public static void LIZ(long j, long j2, long j3, long j4, long j5, long j6) {
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("max_texture_size", j);
            eventMapBuilderNewBuilder.appendParam("max_total_pixels", j2);
            eventMapBuilderNewBuilder.appendParam("org_width", j3);
            eventMapBuilderNewBuilder.appendParam("org_height", j4);
            eventMapBuilderNewBuilder.appendParam("des_width", j5);
            eventMapBuilderNewBuilder.appendParam("des_height", j6);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("ai_search_bitmap_opt_monitor", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.publish.SearchAiVideoPublish", "com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.publish.SearchAiVideoPublish$Companion", "aiSearchBitmapOptMonitor", "(JJJJJJ)V", "0");
        }

        public static void LIZIZ(String searchId, String keyword, int i, long j, Long l, String str, C1207810hQW context, FragmentActivity activity, boolean z) throws JSONException {
            boolean z2;
            Intrinsics.checkNotNullParameter(searchId, "searchId");
            Intrinsics.checkNotNullParameter(keyword, "keyword");
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(activity, "activity");
            if (activity == ActivityStack.getTopActivity() && z) {
                z2 = false;
            } else {
                z2 = true;
            }
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("enter_from", context.LIZIZ);
            jSONObject.put("page_name", context.LIZJ);
            jSONObject.put("enter_method", context.LIZ);
            jSONObject.put("search_id", searchId);
            jSONObject.put("search_keyword", keyword);
            jSONObject.put("token_type", context.LIZLLL);
            if (z2) {
                i = 0;
            }
            jSONObject.put("is_success", i);
            jSONObject.put("generation_duration", j);
            jSONObject.put("image_length", l);
            if (z2) {
                str = "user canceled";
            }
            jSONObject.put("failure_reason", str);
            C897670Z3i.LIZIZ("a1128.b91781.c0.d0", C517580KBl.LIZ(activity));
            TrackerAttributionWrapper.mobClickHelperOnEventV3("long_image_generation", jSONObject, "com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.publish.SearchAiVideoPublish", "com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.publish.SearchAiVideoPublish$Companion", "mobImageGeneration", "(Ljava/lang/String;Ljava/lang/String;IJLjava/lang/Long;Ljava/lang/String;Lcom/ss/android/ugc/aweme/search/ai/specificbiz/bizmodule/chat/publish/SearchAiVideoPublishContext;Landroidx/fragment/app/FragmentActivity;Z)V", "0");
        }

        public static void LIZJ(String searchId, String keyword, int i, long j, Long l, String str, C1207810hQW context, FragmentActivity activity, boolean z) throws JSONException {
            boolean z2;
            Intrinsics.checkNotNullParameter(searchId, "searchId");
            Intrinsics.checkNotNullParameter(keyword, "keyword");
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(activity, "activity");
            if (activity == ActivityStack.getTopActivity() && z) {
                z2 = false;
            } else {
                z2 = true;
            }
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("enter_from", context.LIZIZ);
            jSONObject.put("page_name", context.LIZJ);
            jSONObject.put("enter_method", context.LIZ);
            jSONObject.put("search_id", searchId);
            jSONObject.put("search_keyword", keyword);
            jSONObject.put("token_type", context.LIZLLL);
            if (z2) {
                i = 0;
            }
            jSONObject.put("is_success", i);
            jSONObject.put("generation_duration", j);
            jSONObject.put("image_length", l);
            if (z2) {
                str = "user canceled";
            }
            jSONObject.put("failure_reason", str);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("long_image_to_video_conversion", jSONObject, "com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.publish.SearchAiVideoPublish", "com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.publish.SearchAiVideoPublish$Companion", "mobVideoConversion", "(Ljava/lang/String;Ljava/lang/String;IJLjava/lang/Long;Ljava/lang/String;Lcom/ss/android/ugc/aweme/search/ai/specificbiz/bizmodule/chat/publish/SearchAiVideoPublishContext;Landroidx/fragment/app/FragmentActivity;Z)V", "0");
        }
    }
}
