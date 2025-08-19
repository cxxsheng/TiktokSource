package com.ss.android.ugc.aweme.live.xiaoyi;

import X.C084T;
import X.C0LTI;
import X.C0LTJ;
import X.C288390BBy;
import X.C925300a4r;
import X.InterfaceC463880I0x;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.base.model.feed.FeedItem;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.keva.Keva;
import com.bytedance.user.engagement.service.model.DonationTiming;
import com.ss.android.ugc.aweme.feed.area.api.FeedApi;
import com.ss.android.ugc.aweme.xiaoyi.FACardType;
import com.ss.android.ugc.aweme.xiaoyi.FeatureType;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS338S0000000_40;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes36.dex */
public final class LiveDonationProvider implements C0LTI {
    public static JSONArray LIZJ;
    public static final LiveDonationProvider LIZ = new LiveDonationProvider();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS338S0000000_40.get$arr$(629));
    public static final FeatureType LIZLLL = FeatureType.LIVE_APPOINTMENT;

    @Override // X.C0LTI
    public final JSONArray LIZIZ(JSONArray jSONArray) {
        return null;
    }

    @Override // X.C0LTI
    public final C084T getRequestParams() {
        return null;
    }

    @Override // X.C0LTI
    public final FeatureType LIZLLL() {
        return LIZLLL;
    }

    @Override // X.C0LTI
    public final JSONArray LIZ() throws JSONException {
        List<T> list;
        FeedItem feedItem;
        JSONArray jSONArrayLJFF;
        FeedApi.LIZ.getClass();
        C288390BBy c288390BByLIZIZ = C925300a4r.LIZIZ();
        if (c288390BByLIZIZ == null || (list = c288390BByLIZIZ.LIZIZ) == 0 || (feedItem = (FeedItem) CollectionsKt___CollectionsKt.firstOrNull((List) list)) == null || (jSONArrayLJFF = LJFF(feedItem)) == null || jSONArrayLJFF.length() <= 0) {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("pull_data_null", true);
            JSONArray jSONArray = new JSONArray();
            jSONArray.put(jSONObject);
            return jSONArray;
        }
        return jSONArrayLJFF;
    }

    @Override // X.C0LTI
    public final C0LTJ LJ(InterfaceC463880I0x trigger) {
        List<T> list;
        FeedItem feedItem;
        Intrinsics.checkNotNullParameter(trigger, "trigger");
        final JSONArray jSONArrayLJFF = LIZJ;
        if (jSONArrayLJFF == null) {
            FeedApi.LIZ.getClass();
            C288390BBy c288390BByLIZIZ = C925300a4r.LIZIZ();
            if (c288390BByLIZIZ == null || (list = c288390BByLIZIZ.LIZIZ) == 0 || (feedItem = (FeedItem) CollectionsKt___CollectionsKt.firstOrNull((List) list)) == null || (jSONArrayLJFF = LJFF(feedItem)) == null) {
                return null;
            }
        }
        ((Keva) LIZIZ.getValue()).storeLong("donation_time", System.currentTimeMillis());
        return new C0LTJ() { // from class: X.13Iq
            @Override // X.C0LTJ
            public final DonationTiming LIZ() {
                return DonationTiming.MAIN_BACKGROUND;
            }

            @Override // X.C0LTJ
            public final JSONArray LIZIZ() {
                return jSONArrayLJFF;
            }

            @Override // X.C0LTJ
            public final FACardType getCardType() {
                return FACardType.ONE_MULTI_TWO;
            }
        };
    }

    public static JSONArray LJFF(FeedItem feedItem) throws JSONException {
        Object objFirstOrNull;
        Object objFirstOrNull2;
        String nickName;
        List<String> list;
        ImageModel avatarThumb;
        List<String> list2;
        Room room = feedItem.getRoom();
        if (room == null) {
            return new JSONArray();
        }
        JSONObject jSONObject = new JSONObject();
        User owner = room.getOwner();
        String str = "";
        if (owner == null || (avatarThumb = owner.getAvatarThumb()) == null || (list2 = avatarThumb.mUrls) == null || (objFirstOrNull = CollectionsKt___CollectionsKt.firstOrNull((List<? extends Object>) list2)) == null) {
            objFirstOrNull = "";
        }
        ImageModel cover = room.getCover();
        if (cover == null || (list = cover.mUrls) == null || (objFirstOrNull2 = CollectionsKt___CollectionsKt.firstOrNull((List<? extends Object>) list)) == null) {
            objFirstOrNull2 = "";
        }
        jSONObject.put("id", room.getIdStr());
        jSONObject.put("anchor_id", room.getOwnerUserIdString());
        User owner2 = room.getOwner();
        if (owner2 != null && (nickName = owner2.getNickName()) != null) {
            str = nickName;
        }
        jSONObject.put("nickName", str);
        jSONObject.put("avatar", objFirstOrNull);
        jSONObject.put("cover", objFirstOrNull2);
        jSONObject.put(MiPushMessage.KEY_TITLE, room.getTitle());
        JSONArray jSONArray = new JSONArray();
        jSONArray.put(jSONObject);
        return jSONArray;
    }

    @Override // X.C0LTI
    public final boolean LIZJ(InterfaceC463880I0x trigger) {
        List<T> list;
        FeedItem feedItem;
        Intrinsics.checkNotNullParameter(trigger, "trigger");
        if (System.currentTimeMillis() - ((Keva) LIZIZ.getValue()).getLong("donation_time", 0L) > 43200000) {
            FeedApi.LIZ.getClass();
            C288390BBy c288390BByLIZIZ = C925300a4r.LIZIZ();
            if (c288390BByLIZIZ != null && (list = c288390BByLIZIZ.LIZIZ) != 0 && (feedItem = (FeedItem) CollectionsKt___CollectionsKt.firstOrNull((List) list)) != null) {
                LIZJ = LJFF(feedItem);
                return true;
            }
            return false;
        }
        return false;
    }
}
