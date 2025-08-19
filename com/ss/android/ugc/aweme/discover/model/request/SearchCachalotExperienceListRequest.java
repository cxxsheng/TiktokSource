package com.ss.android.ugc.aweme.discover.model.request;

import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadWriteProperty;
import kotlin.reflect.KProperty;
import org.json.JSONObject;

/* loaded from: classes20.dex */
public final class SearchCachalotExperienceListRequest extends DefaultCachalotSearchRequest {
    public static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    public final ReadWriteProperty bcmChain$delegate;
    public final ReadWriteProperty filterSelected$delegate;
    public final ReadWriteProperty isFilterSearch$delegate;
    public final ReadWriteProperty isNative$delegate;
    public final ReadWriteProperty needFilterSettings$delegate;
    public final ReadWriteProperty queryCorrectType$delegate;

    @Override // com.ss.android.ugc.aweme.discover.model.request.DefaultCachalotSearchRequest
    public final String LJJIL() {
        return "experience";
    }

    static {
        MutablePropertyReference1Impl mutablePropertyReference1Impl = new MutablePropertyReference1Impl(SearchCachalotExperienceListRequest.class, "queryCorrectType", "getQueryCorrectType()Ljava/lang/Integer;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl);
        MutablePropertyReference1Impl mutablePropertyReference1Impl2 = new MutablePropertyReference1Impl(SearchCachalotExperienceListRequest.class, "needFilterSettings", "getNeedFilterSettings()Ljava/lang/Integer;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl2);
        MutablePropertyReference1Impl mutablePropertyReference1Impl3 = new MutablePropertyReference1Impl(SearchCachalotExperienceListRequest.class, "isFilterSearch", "isFilterSearch()Ljava/lang/Integer;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl3);
        MutablePropertyReference1Impl mutablePropertyReference1Impl4 = new MutablePropertyReference1Impl(SearchCachalotExperienceListRequest.class, "filterSelected", "getFilterSelected()Lorg/json/JSONObject;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl4);
        MutablePropertyReference1Impl mutablePropertyReference1Impl5 = new MutablePropertyReference1Impl(SearchCachalotExperienceListRequest.class, "isNative", "isNative()Ljava/lang/Integer;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl5);
        MutablePropertyReference1Impl mutablePropertyReference1Impl6 = new MutablePropertyReference1Impl(SearchCachalotExperienceListRequest.class, "bcmChain", "getBcmChain()Ljava/lang/String;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl6);
        $$delegatedProperties = new KProperty[]{mutablePropertyReference1Impl, mutablePropertyReference1Impl2, mutablePropertyReference1Impl3, mutablePropertyReference1Impl4, mutablePropertyReference1Impl5, mutablePropertyReference1Impl6};
    }

    public final void LJJJI(String str) {
        this.bcmChain$delegate.setValue(this, $$delegatedProperties[5], str);
    }

    public final void LJJJIL(Integer num) {
        this.isFilterSearch$delegate.setValue(this, $$delegatedProperties[2], num);
    }

    public final void LJJJJ(JSONObject jSONObject) {
        this.filterSelected$delegate.setValue(this, $$delegatedProperties[3], jSONObject);
    }

    public final void LJJJJI(Integer num) {
        this.isNative$delegate.setValue(this, $$delegatedProperties[4], num);
    }

    public final void LJJJJIZL(Integer num) {
        this.needFilterSettings$delegate.setValue(this, $$delegatedProperties[1], num);
    }

    public final void LJJJJJ(Integer num) {
        this.queryCorrectType$delegate.setValue(this, $$delegatedProperties[0], num);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SearchCachalotExperienceListRequest(String keyword) {
        super(keyword);
        Intrinsics.checkNotNullParameter(keyword, "keyword");
        this.queryCorrectType$delegate = LIZLLL(1, "query_correct_type");
        this.needFilterSettings$delegate = LIZLLL(0, "need_filter_settings");
        this.isFilterSearch$delegate = LIZLLL(0, "is_filter_search");
        this.filterSelected$delegate = LIZLLL(null, "filter_selected");
        this.isNative$delegate = LIZLLL(0, "is_native");
        this.bcmChain$delegate = LIZLLL(null, "bcm_chain");
    }
}
