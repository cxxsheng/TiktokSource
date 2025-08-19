package com.ss.android.ugc.aweme.discover.ui.live.user;

import com.ss.android.ugc.aweme.discover.model.LiveForcastInfo;
import com.ss.android.ugc.aweme.discover.model.ProductInfo;
import com.ss.android.ugc.aweme.discover.model.SearchLiveUserStruct;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.search.mob.BaseMobEvent;
import com.ss.android.ugc.aweme.search.mob.BaseSearchResultMobEvent;
import com.ss.android.ugc.aweme.search.mob.ItemMobParam;
import com.ss.android.ugc.aweme.search.mob.SearchResultClickMobEvent;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public final class SearchLiveUserMob {
    public SearchLiveUserStruct LIZ;
    public Integer LIZIZ;
    public ItemMobParam LIZJ;

    public static final class Event extends BaseMobEvent<Event> {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Event(String event) {
            super(event);
            Intrinsics.checkNotNullParameter(event, "event");
        }
    }

    public final SearchResultClickMobEvent LIZJ(String buttonType) {
        Intrinsics.checkNotNullParameter(buttonType, "buttonType");
        SearchResultClickMobEvent searchResultClickMobEvent = new SearchResultClickMobEvent(null);
        searchResultClickMobEvent.LJZI(buttonType);
        LIZ(searchResultClickMobEvent);
        return searchResultClickMobEvent;
    }

    public final void LIZ(BaseSearchResultMobEvent<?> baseSearchResultMobEvent) {
        Integer status;
        int i;
        Integer numValueOf;
        String uid;
        String uid2;
        String uid3;
        LiveForcastInfo liveForcastInfo;
        User userInfo;
        User userInfo2;
        User userInfo3;
        User userInfo4;
        LiveForcastInfo liveForcastInfo2;
        List<ProductInfo> mProductList;
        LiveForcastInfo liveForcastInfo3;
        ItemMobParam itemMobParam = this.LIZJ;
        if (itemMobParam == null) {
            ItemMobParam.LJLIL.getClass();
            itemMobParam = new ItemMobParam();
        }
        baseSearchResultMobEvent.LJZ(itemMobParam.LJJIIZI);
        SearchLiveUserStruct searchLiveUserStruct = this.LIZ;
        String appointmentId = null;
        if (searchLiveUserStruct != null && (liveForcastInfo3 = searchLiveUserStruct.getLiveForcastInfo()) != null) {
            status = liveForcastInfo3.getStatus();
        } else {
            status = null;
        }
        baseSearchResultMobEvent.LJJI("book_status", String.valueOf(status));
        Intrinsics.checkNotNull(baseSearchResultMobEvent, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.mob.BaseSearchResultMobEvent");
        SearchLiveUserStruct searchLiveUserStruct2 = this.LIZ;
        if (searchLiveUserStruct2 != null && (liveForcastInfo2 = searchLiveUserStruct2.getLiveForcastInfo()) != null && (mProductList = liveForcastInfo2.getMProductList()) != null && !mProductList.isEmpty()) {
            i = 0;
        } else {
            i = 1;
        }
        baseSearchResultMobEvent.LJJI("is_with_product", String.valueOf(i ^ 1));
        Intrinsics.checkNotNull(baseSearchResultMobEvent, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.mob.BaseSearchResultMobEvent");
        SearchLiveUserStruct searchLiveUserStruct3 = this.LIZ;
        if (searchLiveUserStruct3 != null && (userInfo4 = searchLiveUserStruct3.getUserInfo()) != null) {
            numValueOf = Integer.valueOf(userInfo4.getFollowStatus());
        } else {
            numValueOf = null;
        }
        baseSearchResultMobEvent.LJLLLLLL(String.valueOf(numValueOf));
        baseSearchResultMobEvent.LJJLIIIJL(itemMobParam.LJIILLIIL);
        baseSearchResultMobEvent.LJJLIIIJ(itemMobParam.LJIILJJIL);
        baseSearchResultMobEvent.LJJLL(itemMobParam.LJIIL);
        SearchLiveUserStruct searchLiveUserStruct4 = this.LIZ;
        if (searchLiveUserStruct4 != null && (userInfo3 = searchLiveUserStruct4.getUserInfo()) != null) {
            uid = userInfo3.getUid();
        } else {
            uid = null;
        }
        baseSearchResultMobEvent.LJLI(uid);
        SearchLiveUserStruct searchLiveUserStruct5 = this.LIZ;
        if (searchLiveUserStruct5 != null && (userInfo2 = searchLiveUserStruct5.getUserInfo()) != null) {
            uid2 = userInfo2.getUid();
        } else {
            uid2 = null;
        }
        baseSearchResultMobEvent.LJJIFFI(uid2);
        SearchLiveUserStruct searchLiveUserStruct6 = this.LIZ;
        if (searchLiveUserStruct6 != null && (userInfo = searchLiveUserStruct6.getUserInfo()) != null) {
            uid3 = userInfo.getUid();
        } else {
            uid3 = null;
        }
        baseSearchResultMobEvent.LJJJJIZL(uid3);
        baseSearchResultMobEvent.LJJZ(itemMobParam.LJFF);
        baseSearchResultMobEvent.LJJLIIJ(this.LIZIZ);
        baseSearchResultMobEvent.LJJIJIIJI(itemMobParam.LJII);
        SearchLiveUserStruct searchLiveUserStruct7 = this.LIZ;
        if (searchLiveUserStruct7 != null && (liveForcastInfo = searchLiveUserStruct7.getLiveForcastInfo()) != null) {
            appointmentId = liveForcastInfo.getAppointmentId();
        }
        baseSearchResultMobEvent.LIZLLL("announcement_id", String.valueOf(appointmentId));
    }

    /* JADX WARN: Removed duplicated region for block: B:91:0x0155  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.ss.android.ugc.aweme.discover.ui.live.user.SearchLiveUserMob.Event LIZIZ(java.lang.String r11) {
        /*
            Method dump skipped, instructions count: 411
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.discover.ui.live.user.SearchLiveUserMob.LIZIZ(java.lang.String):com.ss.android.ugc.aweme.discover.ui.live.user.SearchLiveUserMob$Event");
    }
}
