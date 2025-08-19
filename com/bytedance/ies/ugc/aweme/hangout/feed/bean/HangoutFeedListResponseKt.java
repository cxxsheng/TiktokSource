package com.bytedance.ies.ugc.aweme.hangout.feed.bean;

import X.C1972707hK;
import bolts.Task;
import com.bytedance.apm.ApmAgent;
import com.bytedance.ies.ugc.aweme.hangout.utils.HangoutUtilsKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.awemeservice.AwemeService;
import com.ss.android.ugc.aweme.awemeservice.RequestIdService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.hangout.HangoutClientExtra;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Callable;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS362S0000000_9;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes2.dex */
public final class HangoutFeedListResponseKt {
    public static final Set<String> LIZ = Collections.synchronizedSet(new LinkedHashSet());
    public static final Function1<Aweme, Boolean> LIZIZ = AFLambdaS362S0000000_9.get$arr$(21);

    public static List LIZ(HangoutFeedListResponse hangoutFeedListResponse, final int i, Function1 predicate, int i2) {
        int i3;
        if ((i2 & 1) != 0) {
            i3 = 39;
        } else {
            i3 = 0;
        }
        if ((i2 & 4) != 0) {
            i = 0;
        }
        Intrinsics.checkNotNullParameter(hangoutFeedListResponse, "<this>");
        Intrinsics.checkNotNullParameter(predicate, "predicate");
        List<Aweme> feedList = hangoutFeedListResponse.getFeedList();
        if (feedList == null) {
            return new ArrayList();
        }
        ArrayList arrayList = new ArrayList();
        final LinkedHashSet linkedHashSet = new LinkedHashSet();
        final int i4 = 0;
        int i5 = 0;
        for (Object obj : feedList) {
            int i6 = i5 + 1;
            if (i5 < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            Aweme aweme = (Aweme) obj;
            aweme.setRequestId(hangoutFeedListResponse.getRequestId());
            if (HangoutUtilsKt.LJ(aweme)) {
                arrayList.add(aweme);
            } else {
                String aid = aweme.getAid();
                if (aid != null && aid.length() != 0) {
                    i4++;
                    Aweme awemeLLIIIZ = AwemeService.LJIJI().LLIIIZ(aweme);
                    if (awemeLLIIIZ != null) {
                        if (!StringsKt__StringsKt.isBlank(hangoutFeedListResponse.getRequestId())) {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append(aid);
                            sb.append(i3);
                            RequestIdService.LJ().LIZJ(i5, StringBuilderCache.release(sb), hangoutFeedListResponse.getRequestId());
                        }
                        HangoutClientExtra hangoutClientExtra = awemeLLIIIZ.getHangoutClientExtra();
                        if (hangoutClientExtra == null) {
                            hangoutClientExtra = new HangoutClientExtra(0, 0L, 31);
                        }
                        hangoutClientExtra.LJIIL(hangoutFeedListResponse.getSourceType());
                        hangoutClientExtra.LJIIJ(hangoutFeedListResponse.getLocalTime());
                        awemeLLIIIZ.setHangoutClientExtra(hangoutClientExtra);
                        Set<String> set = LIZ;
                        if (set.contains(aid)) {
                            linkedHashSet.add(aid);
                        } else {
                            set.add(aid);
                            if (((Boolean) predicate.invoke(awemeLLIIIZ)).booleanValue()) {
                                arrayList.add(awemeLLIIIZ);
                            }
                        }
                    }
                }
            }
            i5 = i6;
        }
        C1972707hK.LIZ.LJII(hangoutFeedListResponse.getLogPb(), hangoutFeedListResponse.getRequestId());
        final String requestId = hangoutFeedListResponse.getRequestId();
        Intrinsics.checkNotNullParameter(requestId, "requestId");
        Task.callInBackground(new Callable() { // from class: X.0G2F
            @Override // java.util.concurrent.Callable
            public final Object call() throws JSONException {
                JSONObject jSONObject = new JSONObject();
                int i7 = i4;
                Set<String> set2 = linkedHashSet;
                int i8 = i;
                jSONObject.put("total_count", i7);
                jSONObject.put("repeat_item_count", set2.size());
                jSONObject.put("is_outer_feed", i8);
                jSONObject.put("enter_from", C1BKR.LIZIZ.getEventType());
                JSONObject jSONObject2 = new JSONObject();
                int i9 = i4;
                Set<String> set3 = linkedHashSet;
                jSONObject2.put("total_count", i9);
                jSONObject2.put("repeat_item_count", set3.size());
                JSONObject jSONObject3 = new JSONObject();
                Set<String> set4 = linkedHashSet;
                String str = requestId;
                jSONObject3.put("aweme_id_list", set4.toString());
                jSONObject3.put("request_id", str);
                ApmAgent.monitorStatusAndEvent("hangout_repeat_item_monitor", 0, jSONObject, jSONObject2, jSONObject3);
                return Unit.INSTANCE;
            }
        });
        return arrayList;
    }
}
