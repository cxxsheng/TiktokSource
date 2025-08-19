package com.ss.android.ugc.aweme.discover.model.request;

import com.ss.android.ugc.aweme.discover.model.SearchLiveList;
import com.ss.android.ugc.aweme.search.op.standard.AbstractSearchRequest;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadWriteProperty;
import kotlin.reflect.KProperty;

/* loaded from: classes20.dex */
public final class SearchLiveListRequest extends AbstractSearchRequest<SearchLiveList> {
    public static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    public final ReadWriteProperty cursor$delegate;
    public final ReadWriteProperty filterLiveIdList$delegate;
    public final ReadWriteProperty fromRoomId$delegate;
    public final ReadWriteProperty innerLiveType$delegate;
    public final ReadWriteProperty isInnerLive$delegate;
    public final ReadWriteProperty isLargeFontMode$delegate;
    public final ReadWriteProperty liveCardType$delegate;
    public final ReadWriteProperty timezoneName$delegate;

    static {
        MutablePropertyReference1Impl mutablePropertyReference1Impl = new MutablePropertyReference1Impl(SearchLiveListRequest.class, "cursor", "getCursor()J", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl);
        MutablePropertyReference1Impl mutablePropertyReference1Impl2 = new MutablePropertyReference1Impl(SearchLiveListRequest.class, "filterLiveIdList", "getFilterLiveIdList()Ljava/lang/String;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl2);
        MutablePropertyReference1Impl mutablePropertyReference1Impl3 = new MutablePropertyReference1Impl(SearchLiveListRequest.class, "isLargeFontMode", "isLargeFontMode()I", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl3);
        MutablePropertyReference1Impl mutablePropertyReference1Impl4 = new MutablePropertyReference1Impl(SearchLiveListRequest.class, "timezoneName", "getTimezoneName()Ljava/lang/String;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl4);
        MutablePropertyReference1Impl mutablePropertyReference1Impl5 = new MutablePropertyReference1Impl(SearchLiveListRequest.class, "isInnerLive", "isInnerLive()Ljava/lang/Integer;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl5);
        MutablePropertyReference1Impl mutablePropertyReference1Impl6 = new MutablePropertyReference1Impl(SearchLiveListRequest.class, "innerLiveType", "getInnerLiveType()Ljava/lang/String;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl6);
        MutablePropertyReference1Impl mutablePropertyReference1Impl7 = new MutablePropertyReference1Impl(SearchLiveListRequest.class, "fromRoomId", "getFromRoomId()Ljava/lang/String;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl7);
        MutablePropertyReference1Impl mutablePropertyReference1Impl8 = new MutablePropertyReference1Impl(SearchLiveListRequest.class, "liveCardType", "getLiveCardType()Ljava/lang/String;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl8);
        $$delegatedProperties = new KProperty[]{mutablePropertyReference1Impl, mutablePropertyReference1Impl2, mutablePropertyReference1Impl3, mutablePropertyReference1Impl4, mutablePropertyReference1Impl5, mutablePropertyReference1Impl6, mutablePropertyReference1Impl7, mutablePropertyReference1Impl8};
    }

    public final void LJJIL(long j) {
        this.cursor$delegate.setValue(this, $$delegatedProperties[0], Long.valueOf(j));
    }

    public final void LJJIZ(String str) {
        this.filterLiveIdList$delegate.setValue(this, $$delegatedProperties[1], str);
    }

    public final void LJJJ(String str) {
        this.fromRoomId$delegate.setValue(this, $$delegatedProperties[6], str);
    }

    public final void LJJJI(Integer num) {
        this.isInnerLive$delegate.setValue(this, $$delegatedProperties[4], num);
    }

    public final void LJJJIL(String str) {
        this.innerLiveType$delegate.setValue(this, $$delegatedProperties[5], str);
    }

    public final void LJJJJ(String str) {
        this.liveCardType$delegate.setValue(this, $$delegatedProperties[7], str);
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x006e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public SearchLiveListRequest(java.lang.String r4) {
        /*
            r3 = this;
            r3.<init>(r4)
            r0 = 0
            java.lang.Long r1 = java.lang.Long.valueOf(r0)
            java.lang.String r0 = "cursor"
            X.0gnx r0 = r3.LIZJ(r1, r0)
            r3.cursor$delegate = r0
            r2 = 0
            java.lang.String r0 = "live_id_list"
            X.0gny r0 = r3.LIZLLL(r2, r0)
            r3.filterLiveIdList$delegate = r0
            com.ss.ugc.aweme.large_font_mode_api.service.ILargeFontModeService r0 = com.ss.ugc.aweme.large_font_mode_impl.service.LargeFontModeService.LIZ()
            if (r0 == 0) goto L6e
            boolean r1 = r0.isLargeFontMode()
            r0 = 1
            if (r1 != r0) goto L6e
        L27:
            java.lang.Integer r1 = java.lang.Integer.valueOf(r0)
            java.lang.String r0 = "large_font_mode"
            X.0gnx r0 = r3.LIZJ(r1, r0)
            r3.isLargeFontMode$delegate = r0
            java.util.TimeZone r0 = java.util.TimeZone.getDefault()
            java.lang.String r1 = r0.getID()
            java.lang.String r0 = "getID(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            java.lang.String r0 = "timezone_name"
            X.0gnx r0 = r3.LIZJ(r1, r0)
            r3.timezoneName$delegate = r0
            java.lang.String r0 = "is_inner_live"
            X.0gny r0 = r3.LIZLLL(r2, r0)
            r3.isInnerLive$delegate = r0
            java.lang.String r0 = "inner_live_type"
            X.0gny r0 = r3.LIZLLL(r2, r0)
            r3.innerLiveType$delegate = r0
            java.lang.String r0 = "from_room_id"
            X.0gny r0 = r3.LIZLLL(r2, r0)
            r3.fromRoomId$delegate = r0
            java.lang.String r0 = "live_card_type"
            X.0gny r0 = r3.LIZLLL(r2, r0)
            r3.liveCardType$delegate = r0
            java.lang.String r0 = "live"
            r3.LJJII(r0)
            return
        L6e:
            r0 = 0
            goto L27
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.discover.model.request.SearchLiveListRequest.<init>(java.lang.String):void");
    }
}
