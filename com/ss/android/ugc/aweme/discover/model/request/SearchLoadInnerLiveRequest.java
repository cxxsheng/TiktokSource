package com.ss.android.ugc.aweme.discover.model.request;

import com.ss.android.ugc.aweme.discover.model.SearchLiveList;
import com.ss.android.ugc.aweme.search.op.standard.AbstractSearchRequest;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadWriteProperty;
import kotlin.reflect.KProperty;

/* loaded from: classes20.dex */
public final class SearchLoadInnerLiveRequest extends AbstractSearchRequest<SearchLiveList> {
    public static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    public final ReadWriteProperty fromRoomId$delegate;
    public final ReadWriteProperty searchResultId$delegate;

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(SearchLoadInnerLiveRequest.class, "fromRoomId", "getFromRoomId()Ljava/lang/String;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(SearchLoadInnerLiveRequest.class, "searchResultId", "getSearchResultId()Ljava/lang/String;", 0);
        Reflection.property1(propertyReference1Impl2);
        $$delegatedProperties = new KProperty[]{propertyReference1Impl, propertyReference1Impl2};
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SearchLoadInnerLiveRequest(String keyword, String fromRoomId, String searchResultId) {
        super(keyword);
        Intrinsics.checkNotNullParameter(keyword, "keyword");
        Intrinsics.checkNotNullParameter(fromRoomId, "fromRoomId");
        Intrinsics.checkNotNullParameter(searchResultId, "searchResultId");
        this.fromRoomId$delegate = LIZJ(fromRoomId, "from_room_id");
        this.searchResultId$delegate = LIZJ(searchResultId, "search_result_id");
        LJJII("general");
        LJJIJ(LJIIL());
    }
}
