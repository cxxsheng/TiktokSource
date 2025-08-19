package com.ss.android.ugc.aweme.poi.model.feed;

import com.google.gson.JsonObject;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.poi.model.NearbyPoiLynxCardStruct;
import com.ss.android.ugc.aweme.poi.model.PoiFeedApiDuration;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public class PoiAwemeFeedResponse extends BaseResponse {

    @SerializedName("feed_api_duration")
    public final PoiFeedApiDuration a;

    @SerializedName("aweme_list")
    public List<Aweme> b;

    @SerializedName("has_more")
    public int c;

    @SerializedName("next_cursor")
    public int d;

    @SerializedName("dynamic_text")
    public String e;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public String f;

    @SerializedName("sub_title")
    public String g;

    @SerializedName("remove_aweme_id")
    public String h;

    @SerializedName("self_pub_aweme_id")
    public String i;

    @SerializedName("hot_word_list")
    public List<Object> j;

    @SerializedName("poi_rank_res")
    public final PoiRankFeedResStruct k;

    @SerializedName("aweme_res")
    public final PoiFeedAwemeResStruct l;

    /* renamed from: m, reason: collision with root package name */
    @SerializedName("poi_feed_fix_layer")
    public final PoiFeedFixLayerLynx f11704m;

    @SerializedName("insert_lynx_cards")
    public final List<NearbyPoiLynxCardStruct> n;

    @SerializedName("dou_discount_res")
    public final PoiDouDiscountResStruct o;

    @SerializedName("ui_type")
    public int p;

    @SerializedName("header")
    public PoiUgcFeedHead q;

    @SerializedName("items")
    public List<PoiUgcFeedItem> r;

    @SerializedName("qa_info")
    public QAInfo s;

    /* renamed from: t, reason: collision with root package name */
    @SerializedName("survey_info")
    public final TagRateSurveyInfo f11705t;

    @SerializedName("ab_params")
    public final JsonObject u;

    @SerializedName("toast_content")
    public final String v;

    public final PoiFeedAwemeResStruct LJJLIIIJLJLI() {
        return this.l;
    }

    public final PoiFeedApiDuration LJJLIIIJLLLLLLLZ() {
        return this.a;
    }

    public final String LJJLIIJ() {
        return this.e;
    }

    public final List<NearbyPoiLynxCardStruct> LJJLJ() {
        return this.n;
    }

    public final PoiFeedFixLayerLynx LJJLJLI() {
        return this.f11704m;
    }

    public final PoiRankFeedResStruct LJJLL() {
        return this.k;
    }

    public final String LJJZ() {
        return this.h;
    }

    public final String LJJZZI() {
        return this.i;
    }

    public final int LJJZZIII() {
        return this.p;
    }

    public final List<Aweme> LJLI() {
        return this.b;
    }

    public final int getHasMore() {
        return this.c;
    }

    public final List<PoiUgcFeedItem> getItems() {
        return this.r;
    }

    public final int getNextCursor() {
        return this.d;
    }

    public final List<Aweme> getAwemes() {
        List<Aweme> list = this.b;
        if (list == null) {
            return new ArrayList();
        }
        return list;
    }

    public PoiAwemeFeedResponse() {
        this(null, new ArrayList(), 0, 0, null, null, null, null, null, null, null, null, null, null, null, 0, null, null, null, null, null, null);
    }

    public final void setHasMore(int i) {
        this.c = i;
    }

    public final void setNextCursor(int i) {
        this.d = i;
    }

    public final void LJLIIL(List<Aweme> value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.b = value;
    }

    public PoiAwemeFeedResponse(PoiFeedApiDuration poiFeedApiDuration, List<Aweme> list, int i, int i2, String str, String str2, String str3, String str4, String str5, List<Object> list2, PoiRankFeedResStruct poiRankFeedResStruct, PoiFeedAwemeResStruct poiFeedAwemeResStruct, PoiFeedFixLayerLynx poiFeedFixLayerLynx, List<NearbyPoiLynxCardStruct> list3, PoiDouDiscountResStruct poiDouDiscountResStruct, int i3, PoiUgcFeedHead poiUgcFeedHead, List<PoiUgcFeedItem> list4, QAInfo qAInfo, TagRateSurveyInfo tagRateSurveyInfo, JsonObject jsonObject, String str6) {
        this.a = poiFeedApiDuration;
        this.b = list;
        this.c = i;
        this.d = i2;
        this.e = str;
        this.f = str2;
        this.g = str3;
        this.h = str4;
        this.i = str5;
        this.j = list2;
        this.k = poiRankFeedResStruct;
        this.l = poiFeedAwemeResStruct;
        this.f11704m = poiFeedFixLayerLynx;
        this.n = list3;
        this.o = poiDouDiscountResStruct;
        this.p = i3;
        this.q = poiUgcFeedHead;
        this.r = list4;
        this.s = qAInfo;
        this.f11705t = tagRateSurveyInfo;
        this.u = jsonObject;
        this.v = str6;
    }
}
