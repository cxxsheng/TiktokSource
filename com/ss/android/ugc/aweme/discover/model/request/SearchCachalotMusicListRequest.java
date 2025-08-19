package com.ss.android.ugc.aweme.discover.model.request;

import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadWriteProperty;
import kotlin.reflect.KProperty;

/* loaded from: classes20.dex */
public final class SearchCachalotMusicListRequest extends DefaultCachalotSearchRequest {
    public static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    public final ReadWriteProperty correctType$delegate;
    public final ReadWriteProperty hotSearch$delegate;
    public final ReadWriteProperty musicFormatType$delegate;
    public final ReadWriteProperty onlyLynx$delegate;
    public final ReadWriteProperty pullRefresh$delegate;
    public final ReadWriteProperty uiMode$delegate;

    public final void LJJJJI() {
        this.onlyLynx$delegate.setValue(this, $$delegatedProperties[4], "true");
    }

    static {
        MutablePropertyReference1Impl mutablePropertyReference1Impl = new MutablePropertyReference1Impl(SearchCachalotMusicListRequest.class, "pullRefresh", "getPullRefresh()I", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl);
        MutablePropertyReference1Impl mutablePropertyReference1Impl2 = new MutablePropertyReference1Impl(SearchCachalotMusicListRequest.class, "hotSearch", "getHotSearch()I", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl2);
        MutablePropertyReference1Impl mutablePropertyReference1Impl3 = new MutablePropertyReference1Impl(SearchCachalotMusicListRequest.class, "correctType", "getCorrectType()I", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl3);
        MutablePropertyReference1Impl mutablePropertyReference1Impl4 = new MutablePropertyReference1Impl(SearchCachalotMusicListRequest.class, "uiMode", "getUiMode()Ljava/lang/String;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl4);
        MutablePropertyReference1Impl mutablePropertyReference1Impl5 = new MutablePropertyReference1Impl(SearchCachalotMusicListRequest.class, "onlyLynx", "getOnlyLynx()Ljava/lang/String;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl5);
        MutablePropertyReference1Impl mutablePropertyReference1Impl6 = new MutablePropertyReference1Impl(SearchCachalotMusicListRequest.class, "musicFormatType", "getMusicFormatType()Ljava/lang/String;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl6);
        $$delegatedProperties = new KProperty[]{mutablePropertyReference1Impl, mutablePropertyReference1Impl2, mutablePropertyReference1Impl3, mutablePropertyReference1Impl4, mutablePropertyReference1Impl5, mutablePropertyReference1Impl6};
    }

    public final void LJJJI(int i) {
        this.correctType$delegate.setValue(this, $$delegatedProperties[2], Integer.valueOf(i));
    }

    public final void LJJJIL(int i) {
        this.hotSearch$delegate.setValue(this, $$delegatedProperties[1], Integer.valueOf(i));
    }

    public final void LJJJJ(String str) {
        this.musicFormatType$delegate.setValue(this, $$delegatedProperties[5], str);
    }

    public final void LJJJJIZL(int i) {
        this.pullRefresh$delegate.setValue(this, $$delegatedProperties[0], 0);
    }

    public final void LJJJJJ(String str) {
        this.uiMode$delegate.setValue(this, $$delegatedProperties[3], str);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SearchCachalotMusicListRequest(String keyword) {
        super(keyword);
        Intrinsics.checkNotNullParameter(keyword, "keyword");
        this.pullRefresh$delegate = LIZJ(0, "is_pull_refresh");
        this.hotSearch$delegate = LIZJ(0, "hot_search");
        this.correctType$delegate = LIZJ(0, "query_correct_type");
        this.uiMode$delegate = LIZLLL(null, "mode");
        this.onlyLynx$delegate = LIZLLL(null, "only_lynx");
        this.musicFormatType$delegate = LIZLLL(null, "music_format_type");
    }
}
