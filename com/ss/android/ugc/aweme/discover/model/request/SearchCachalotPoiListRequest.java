package com.ss.android.ugc.aweme.discover.model.request;

import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadWriteProperty;
import kotlin.reflect.KProperty;

/* loaded from: classes20.dex */
public final class SearchCachalotPoiListRequest extends DefaultCachalotSearchRequest {
    public static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    public static final Companion Companion;
    public final ReadWriteProperty clientEngineExtra$delegate;
    public final ReadWriteProperty correctType$delegate;
    public final ReadWriteProperty enterFromSecond$delegate;
    public final ReadWriteProperty hotSearch$delegate;
    public final ReadWriteProperty isEmptySearch$delegate;
    public final ReadWriteProperty isFromLife7Page$delegate;
    public final ReadWriteProperty isLargeFontMode$delegate;
    public final ReadWriteProperty isPartShowStatus$delegate;
    public final ReadWriteProperty lifeChannel$delegate;
    public final ReadWriteProperty lifeTheme$delegate;
    public final ReadWriteProperty mallCityCode$delegate;
    public final ReadWriteProperty pullRefresh$delegate;
    public final ReadWriteProperty realtimeUserActions$delegate;
    public final ReadWriteProperty sortParams$delegate;
    public final ReadWriteProperty targetPoiId$delegate;

    public static final class Companion {
    }

    @Override // com.ss.android.ugc.aweme.discover.model.request.DefaultCachalotSearchRequest
    public final String LJJIL() {
        return "poi";
    }

    static {
        MutablePropertyReference1Impl mutablePropertyReference1Impl = new MutablePropertyReference1Impl(SearchCachalotPoiListRequest.class, "hotSearch", "getHotSearch()I", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl);
        MutablePropertyReference1Impl mutablePropertyReference1Impl2 = new MutablePropertyReference1Impl(SearchCachalotPoiListRequest.class, "pullRefresh", "getPullRefresh()I", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl2);
        MutablePropertyReference1Impl mutablePropertyReference1Impl3 = new MutablePropertyReference1Impl(SearchCachalotPoiListRequest.class, "correctType", "getCorrectType()I", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl3);
        MutablePropertyReference1Impl mutablePropertyReference1Impl4 = new MutablePropertyReference1Impl(SearchCachalotPoiListRequest.class, "enterFromSecond", "getEnterFromSecond()Ljava/lang/String;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl4);
        MutablePropertyReference1Impl mutablePropertyReference1Impl5 = new MutablePropertyReference1Impl(SearchCachalotPoiListRequest.class, "isLargeFontMode", "isLargeFontMode()Ljava/lang/Integer;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl5);
        MutablePropertyReference1Impl mutablePropertyReference1Impl6 = new MutablePropertyReference1Impl(SearchCachalotPoiListRequest.class, "sortParams", "getSortParams()Ljava/lang/String;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl6);
        MutablePropertyReference1Impl mutablePropertyReference1Impl7 = new MutablePropertyReference1Impl(SearchCachalotPoiListRequest.class, "clientEngineExtra", "getClientEngineExtra()Ljava/lang/String;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl7);
        MutablePropertyReference1Impl mutablePropertyReference1Impl8 = new MutablePropertyReference1Impl(SearchCachalotPoiListRequest.class, "mallCityCode", "getMallCityCode()Ljava/lang/String;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl8);
        MutablePropertyReference1Impl mutablePropertyReference1Impl9 = new MutablePropertyReference1Impl(SearchCachalotPoiListRequest.class, "targetPoiId", "getTargetPoiId()Ljava/lang/String;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl9);
        MutablePropertyReference1Impl mutablePropertyReference1Impl10 = new MutablePropertyReference1Impl(SearchCachalotPoiListRequest.class, "isEmptySearch", "isEmptySearch()Ljava/lang/Integer;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl10);
        MutablePropertyReference1Impl mutablePropertyReference1Impl11 = new MutablePropertyReference1Impl(SearchCachalotPoiListRequest.class, "lifeChannel", "getLifeChannel()Ljava/lang/String;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl11);
        MutablePropertyReference1Impl mutablePropertyReference1Impl12 = new MutablePropertyReference1Impl(SearchCachalotPoiListRequest.class, "isPartShowStatus", "isPartShowStatus()Ljava/lang/Integer;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl12);
        MutablePropertyReference1Impl mutablePropertyReference1Impl13 = new MutablePropertyReference1Impl(SearchCachalotPoiListRequest.class, "isFromLife7Page", "isFromLife7Page()Ljava/lang/Integer;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl13);
        MutablePropertyReference1Impl mutablePropertyReference1Impl14 = new MutablePropertyReference1Impl(SearchCachalotPoiListRequest.class, "realtimeUserActions", "getRealtimeUserActions()Ljava/lang/String;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl14);
        MutablePropertyReference1Impl mutablePropertyReference1Impl15 = new MutablePropertyReference1Impl(SearchCachalotPoiListRequest.class, "lifeTheme", "getLifeTheme()Ljava/lang/String;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl15);
        $$delegatedProperties = new KProperty[]{mutablePropertyReference1Impl, mutablePropertyReference1Impl2, mutablePropertyReference1Impl3, mutablePropertyReference1Impl4, mutablePropertyReference1Impl5, mutablePropertyReference1Impl6, mutablePropertyReference1Impl7, mutablePropertyReference1Impl8, mutablePropertyReference1Impl9, mutablePropertyReference1Impl10, mutablePropertyReference1Impl11, mutablePropertyReference1Impl12, mutablePropertyReference1Impl13, mutablePropertyReference1Impl14, mutablePropertyReference1Impl15};
        Companion = new Companion();
    }
}
