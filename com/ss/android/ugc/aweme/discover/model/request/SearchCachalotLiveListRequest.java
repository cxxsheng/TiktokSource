package com.ss.android.ugc.aweme.discover.model.request;

import X.C898510Z6o;
import com.ss.android.ugc.aweme.mute.api.MuteModeService;
import com.ss.android.ugc.aweme.search.op.standard.AbstractSearchRequest;
import com.ss.ugc.aweme.large_font_mode_api.service.ILargeFontModeService;
import com.ss.ugc.aweme.large_font_mode_impl.service.LargeFontModeService;
import java.util.TimeZone;
import kotlin.jvm.internal.ALambdaS857S0100000_26;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.properties.ReadWriteProperty;
import kotlin.reflect.KProperty;

/* loaded from: classes20.dex */
public final class SearchCachalotLiveListRequest extends AbstractSearchRequest<C898510Z6o> {
    public static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    public final ReadWriteProperty bcmChain$delegate;
    public final ReadWriteProperty cursor$delegate;
    public final ReadWriteProperty filterLiveIdList$delegate;
    public final ReadWriteProperty isLargeFontMode$delegate;
    public final ReadWriteProperty isMuteStatus$delegate;
    public final ReadOnlyProperty searchReRankInfo$delegate;
    public final ReadWriteProperty searchSessionId$delegate;
    public final ReadWriteProperty timezoneName$delegate;

    static {
        MutablePropertyReference1Impl mutablePropertyReference1Impl = new MutablePropertyReference1Impl(SearchCachalotLiveListRequest.class, "cursor", "getCursor()J", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl);
        MutablePropertyReference1Impl mutablePropertyReference1Impl2 = new MutablePropertyReference1Impl(SearchCachalotLiveListRequest.class, "filterLiveIdList", "getFilterLiveIdList()Ljava/lang/String;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl2);
        MutablePropertyReference1Impl mutablePropertyReference1Impl3 = new MutablePropertyReference1Impl(SearchCachalotLiveListRequest.class, "isLargeFontMode", "isLargeFontMode()I", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl3);
        MutablePropertyReference1Impl mutablePropertyReference1Impl4 = new MutablePropertyReference1Impl(SearchCachalotLiveListRequest.class, "isMuteStatus", "isMuteStatus()Ljava/lang/Integer;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl4);
        MutablePropertyReference1Impl mutablePropertyReference1Impl5 = new MutablePropertyReference1Impl(SearchCachalotLiveListRequest.class, "timezoneName", "getTimezoneName()Ljava/lang/String;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl5);
        MutablePropertyReference1Impl mutablePropertyReference1Impl6 = new MutablePropertyReference1Impl(SearchCachalotLiveListRequest.class, "bcmChain", "getBcmChain()Ljava/lang/String;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl6);
        MutablePropertyReference1Impl mutablePropertyReference1Impl7 = new MutablePropertyReference1Impl(SearchCachalotLiveListRequest.class, "searchSessionId", "getSearchSessionId()Ljava/lang/String;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl7);
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(SearchCachalotLiveListRequest.class, "searchReRankInfo", "getSearchReRankInfo()Ljava/lang/String;", 0);
        Reflection.property1(propertyReference1Impl);
        $$delegatedProperties = new KProperty[]{mutablePropertyReference1Impl, mutablePropertyReference1Impl2, mutablePropertyReference1Impl3, mutablePropertyReference1Impl4, mutablePropertyReference1Impl5, mutablePropertyReference1Impl6, mutablePropertyReference1Impl7, propertyReference1Impl};
    }

    public final void LJJIL(String str) {
        this.bcmChain$delegate.setValue(this, $$delegatedProperties[5], str);
    }

    public final void LJJIZ(long j) {
        this.cursor$delegate.setValue(this, $$delegatedProperties[0], Long.valueOf(j));
    }

    public final void LJJJ(String str) {
        this.filterLiveIdList$delegate.setValue(this, $$delegatedProperties[1], "");
    }

    public final void LJJJI(String str) {
        this.searchSessionId$delegate.setValue(this, $$delegatedProperties[6], str);
    }

    public SearchCachalotLiveListRequest(String str) {
        int i;
        super(str);
        this.cursor$delegate = LIZJ(0L, "cursor");
        this.filterLiveIdList$delegate = LIZLLL(null, "live_id_list");
        ILargeFontModeService iLargeFontModeServiceLIZ = LargeFontModeService.LIZ();
        if (iLargeFontModeServiceLIZ != null && iLargeFontModeServiceLIZ.isLargeFontMode()) {
            i = 1;
        } else {
            i = 0;
        }
        this.isLargeFontMode$delegate = LIZJ(Integer.valueOf(i), "large_font_mode");
        this.isMuteStatus$delegate = LIZLLL(Integer.valueOf(MuteModeService.LIZIZ.LIZIZ() ? 1 : 0), "is_mute_status");
        String id = TimeZone.getDefault().getID();
        Intrinsics.checkNotNullExpressionValue(id, "getID(...)");
        this.timezoneName$delegate = LIZJ(id, "timezone_name");
        this.bcmChain$delegate = LIZLLL(null, "bcm_chain");
        this.searchSessionId$delegate = LIZLLL(null, "search_session_id");
        this.searchReRankInfo$delegate = LIZIZ(new ALambdaS857S0100000_26(this, 115));
        LJJII("live");
    }
}
