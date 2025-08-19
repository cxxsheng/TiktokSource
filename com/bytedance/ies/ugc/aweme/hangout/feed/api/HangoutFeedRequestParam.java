package com.bytedance.ies.ugc.aweme.hangout.feed.api;

import X.C10K4;
import X.C20292614Lp;
import X.InterfaceC551120Lch;
import android.os.SystemClock;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.fluent2.net.RequestType;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.AFLambdaS297S0000000_1;
import kotlin.jvm.internal.AFLambdaS338S0000000_40;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes36.dex */
public final class HangoutFeedRequestParam extends HashMap<String, String> implements InterfaceC551120Lch {
    public static final C20292614Lp Companion = new C20292614Lp();
    public String fromGid;
    public volatile Boolean isInitialReq;
    public Boolean isOutOfTime;
    public boolean isWidgetCache;
    public PullType pullType;
    public volatile RequestType realReqType;
    public volatile int requestCnt;
    public volatile int responseCnt;
    public volatile int sourceType;
    public int queryType = -1;
    public String eventType = "homepage_hangout";
    public String requestFrom = "";
    public final Lazy realSequence$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(52));
    public final Lazy realSearchSequence$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS338S0000000_40.get$arr$(51));
    public volatile boolean netFlag = true;
    public volatile long requestStartTime = -1;
    public volatile long requestEndTime = -1;

    public static /* synthetic */ void getSourceType$annotations() {
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class PullType {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ PullType[] $VALUES;
        public static final PullType DETAIL_LOAD_MORE;
        public static final PullType DETAIL_REFRESH;
        public static final PullType LOAD_MORE;
        public static final PullType REFRESH;
        public final int value;

        public static EnumEntries<PullType> getEntries() {
            return $ENTRIES;
        }

        public final int getValue() {
            return this.value;
        }

        public static PullType[] values() {
            return (PullType[]) $VALUES.clone();
        }

        static {
            PullType pullType = new PullType("REFRESH", 0, 0);
            REFRESH = pullType;
            PullType pullType2 = new PullType("LOAD_MORE", 1, 1);
            LOAD_MORE = pullType2;
            PullType pullType3 = new PullType("DETAIL_REFRESH", 2, 2);
            DETAIL_REFRESH = pullType3;
            PullType pullType4 = new PullType("DETAIL_LOAD_MORE", 3, 3);
            DETAIL_LOAD_MORE = pullType4;
            PullType[] pullTypeArr = {pullType, pullType2, pullType3, pullType4};
            $VALUES = pullTypeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(pullTypeArr);
        }

        public static PullType valueOf(String str) {
            return (PullType) Enum.valueOf(PullType.class, str);
        }

        public PullType(String str, int i, int i2) {
            this.value = i2;
        }
    }

    public String getEventType() {
        return this.eventType;
    }

    public final String getFromGid() {
        return this.fromGid;
    }

    public final boolean getNetFlag() {
        return this.netFlag;
    }

    public final PullType getPullType() {
        return this.pullType;
    }

    public int getQueryType() {
        return this.queryType;
    }

    public final RequestType getRealReqType() {
        return this.realReqType;
    }

    public final int getRequestCnt() {
        return this.requestCnt;
    }

    public final long getRequestEndTime() {
        return this.requestEndTime;
    }

    @Override // X.InterfaceC551120Lch
    public String getRequestFrom() {
        return this.requestFrom;
    }

    public final long getRequestStartTime() {
        return this.requestStartTime;
    }

    public final int getResponseCnt() {
        return this.responseCnt;
    }

    public final int getSourceType() {
        return this.sourceType;
    }

    public final Boolean isInitialReq() {
        return this.isInitialReq;
    }

    public final Boolean isOutOfTime() {
        return this.isOutOfTime;
    }

    public final boolean isWidgetCache() {
        return this.isWidgetCache;
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ Set<Map.Entry<String, String>> entrySet() {
        return getEntries();
    }

    public /* bridge */ Set<Map.Entry<String, String>> getEntries() {
        return super.entrySet();
    }

    public /* bridge */ Set<String> getKeys() {
        return super.keySet();
    }

    public /* bridge */ int getSize() {
        return super.size();
    }

    public /* bridge */ Collection<String> getValues() {
        return super.values();
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ Set<String> keySet() {
        return getKeys();
    }

    public final void reset() {
        this.netFlag = true;
        this.responseCnt = 0;
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ int size() {
        return getSize();
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ Collection<String> values() {
        return getValues();
    }

    public final HangoutFeedRequestParam addTabType() {
        add("tab_type", 0);
        return this;
    }

    public final String[] getRealSearchSequence() {
        return (String[]) this.realSearchSequence$delegate.getValue();
    }

    public final String[] getRealSequence() {
        return (String[]) this.realSequence$delegate.getValue();
    }

    public final void updateRequestEndTime() {
        if (this.requestEndTime != -1) {
            return;
        }
        this.requestEndTime = SystemClock.elapsedRealtime();
    }

    public final void updateRequestStartTime() {
        if (this.requestStartTime != -1) {
            return;
        }
        this.requestStartTime = SystemClock.elapsedRealtime();
    }

    /* renamed from: getPullType, reason: collision with other method in class */
    public final Integer m430getPullType() {
        String str = (String) get("pull_type");
        if (str != null) {
            return Integer.valueOf(Integer.parseInt(str));
        }
        return null;
    }

    public final long getRequestDuration() {
        if (this.requestStartTime >= 0 && this.requestEndTime >= 0) {
            return this.requestEndTime - this.requestStartTime;
        }
        return -1L;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0020  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.bytedance.ies.ugc.aweme.hangout.feed.api.HangoutFeedRequestParam generateRealTimeRecommendData() throws org.json.JSONException {
        /*
            r11 = this;
            java.lang.Integer r2 = r11.m430getPullType()
            com.bytedance.ies.ugc.aweme.hangout.feed.api.HangoutFeedRequestParam$PullType r0 = com.bytedance.ies.ugc.aweme.hangout.feed.api.HangoutFeedRequestParam.PullType.REFRESH
            int r1 = r0.getValue()
            if (r2 == 0) goto L12
            int r0 = r2.intValue()
            if (r0 == r1) goto L20
        L12:
            com.bytedance.ies.ugc.aweme.hangout.feed.api.HangoutFeedRequestParam$PullType r0 = com.bytedance.ies.ugc.aweme.hangout.feed.api.HangoutFeedRequestParam.PullType.LOAD_MORE
            int r1 = r0.getValue()
            if (r2 == 0) goto L89
            int r0 = r2.intValue()
            if (r0 != r1) goto L89
        L20:
            com.ss.android.ugc.aweme.feed.services.ICommonFeedService r0 = com.ss.android.ugc.aweme.serviceimpl.CommonFeedServiceImpl.LJJJ()
            if (r0 == 0) goto L89
            X.03Sh r10 = r0.LIZ()
            if (r10 == 0) goto L89
            org.json.JSONObject r8 = new org.json.JSONObject
            r8.<init>()
            java.lang.String[] r4 = r11.getRealSequence()
            int r3 = r4.length
            r9 = 0
            r2 = 0
        L38:
            if (r2 >= r3) goto L48
            r1 = r4[r2]
            org.json.JSONArray r0 = r10.LIZIZ(r1)
            if (r0 == 0) goto L45
            r8.put(r1, r0)
        L45:
            int r2 = r2 + 1
            goto L38
        L48:
            java.lang.String[] r7 = r11.getRealSearchSequence()
            int r6 = r7.length
            r5 = 0
        L4e:
            if (r5 >= r6) goto L75
            r2 = r7[r5]
            org.json.JSONArray r1 = r10.LIZIZ(r2)
            if (r1 == 0) goto L72
            int r0 = r1.length()     // Catch: java.lang.Throwable -> L66
            if (r0 <= 0) goto L72
            java.lang.Object r0 = r1.get(r9)     // Catch: java.lang.Throwable -> L66
            r8.put(r2, r0)     // Catch: java.lang.Throwable -> L66
            goto L72
        L66:
            r4 = move-exception
            java.lang.String r3 = "c.b.ie.u.aw.han.f.api.han8"
            java.lang.String r2 = "gerea1tirec2d"
            java.lang.String r1 = "java/lang/Throwable"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
        L72:
            int r5 = r5 + 1
            goto L4e
        L75:
            java.util.Iterator r0 = r8.keys()
            boolean r0 = r0.hasNext()
            if (r0 != 0) goto L80
            return r11
        L80:
            java.lang.String r1 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(r8)
            java.lang.String r0 = "realtime_feature_channel"
            r11.add(r0, r1)
        L89:
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ies.ugc.aweme.hangout.feed.api.HangoutFeedRequestParam.generateRealTimeRecommendData():com.bytedance.ies.ugc.aweme.hangout.feed.api.HangoutFeedRequestParam");
    }

    public final void setPullType(PullType pullType) {
        this.pullType = pullType;
    }

    public void setQueryType(int i) {
        this.queryType = i;
    }

    public final void setWidgetCache(boolean z) {
        this.isWidgetCache = z;
    }

    public final HangoutFeedRequestParam sourceType(int i) {
        this.sourceType = i;
        return this;
    }

    public final void updateNetFlag(boolean z) {
        this.netFlag = z;
    }

    public final void updateResponseCnt(int i) {
        this.responseCnt = i;
    }

    public /* bridge */ boolean containsKey(String str) {
        return super.containsKey((Object) str);
    }

    public /* bridge */ boolean containsValue(String str) {
        return super.containsValue((Object) str);
    }

    public final HangoutFeedRequestParam fromGid(String str) {
        this.fromGid = str;
        add("from_video_id", str);
        return this;
    }

    public /* bridge */ String get(String str) {
        return (String) super.get((Object) str);
    }

    public final HangoutFeedRequestParam insertItems(String str) {
        add("insert_items", str);
        return this;
    }

    public final HangoutFeedRequestParam isInitialReq(boolean z) {
        this.isInitialReq = Boolean.valueOf(z);
        return this;
    }

    public final HangoutFeedRequestParam realReqType(RequestType type) {
        Intrinsics.checkNotNullParameter(type, "type");
        this.realReqType = type;
        return this;
    }

    public final void searchGid(String str) {
        add("search_group_id", str);
    }

    public final HangoutFeedRequestParam searchIdList(String str) {
        add("search_id_list", str);
        return this;
    }

    public void setEventType(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.eventType = str;
    }

    @Override // X.InterfaceC551120Lch
    public void setRequestFrom(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.requestFrom = str;
    }

    public final HangoutFeedRequestParam addEnterFromPage(String page) {
        Intrinsics.checkNotNullParameter(page, "page");
        add("enter_from_page", page);
        return this;
    }

    public final HangoutFeedRequestParam addFeedAwemeGid(String gid) {
        Intrinsics.checkNotNullParameter(gid, "gid");
        add("feed_aweme_gid", gid);
        return this;
    }

    public final HangoutFeedRequestParam addInnerLatestFinishedIds(String ids) {
        Intrinsics.checkNotNullParameter(ids, "ids");
        add("inner_latest_finished_ids", ids);
        return this;
    }

    public final HangoutFeedRequestParam addInnerLatestItemNum(int i) {
        add("inner_latest_item_num", Integer.valueOf(i));
        return this;
    }

    public final HangoutFeedRequestParam addIsLastFeedClicked(boolean z) {
        add("is_last_feed_clicked", Boolean.valueOf(z));
        return this;
    }

    public final HangoutFeedRequestParam addLast2hDislikeIds(String ids) {
        Intrinsics.checkNotNullParameter(ids, "ids");
        add("last_2h_dislike_ids", ids);
        return this;
    }

    public final HangoutFeedRequestParam addLatestClickedIds(String ids) {
        Intrinsics.checkNotNullParameter(ids, "ids");
        add("latest_clicked_ids", ids);
        return this;
    }

    public final HangoutFeedRequestParam addListReqCnt(int i) {
        add("list_req_cnt", Integer.valueOf(i));
        return this;
    }

    public final HangoutFeedRequestParam addListReqCntForAction(int i) {
        add("list_req_cnt_for_action", Integer.valueOf(i));
        return this;
    }

    public final HangoutFeedRequestParam addNoClickItems(String items) {
        Intrinsics.checkNotNullParameter(items, "items");
        add("no_click_items", items);
        return this;
    }

    public final HangoutFeedRequestParam addRefreshType(int i) {
        add("refresh_type", Integer.valueOf(i));
        return this;
    }

    public final HangoutFeedRequestParam addReqOffset(int i) {
        add("req_offset", Integer.valueOf(i));
        return this;
    }

    public final HangoutFeedRequestParam addReqOffsetForAction(int i) {
        add("req_offset_for_action", Integer.valueOf(i));
        return this;
    }

    public final HangoutFeedRequestParam addSessionReqCnt(int i) {
        add("session_req_cnt", Integer.valueOf(i));
        return this;
    }

    public final HangoutFeedRequestParam addUseCacheType(int i) {
        add("use_cache_type", Integer.valueOf(i));
        return this;
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ boolean containsKey(Object obj) {
        if (!(obj instanceof String)) {
            return false;
        }
        return containsKey((String) obj);
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ boolean containsValue(Object obj) {
        if (!(obj instanceof String)) {
            return false;
        }
        return containsValue((String) obj);
    }

    public final HangoutFeedRequestParam count(int i) {
        this.requestCnt = i;
        add("count", Integer.valueOf(i));
        return this;
    }

    public final HangoutFeedRequestParam feExtraParams(String labels) {
        Intrinsics.checkNotNullParameter(labels, "labels");
        add("fe_extra_params", labels);
        return this;
    }

    public final HangoutFeedRequestParam feedStyle(int i) {
        add("feed_style", Integer.valueOf(i));
        return this;
    }

    public final HangoutFeedRequestParam fromAwemeType(int i) {
        add("from_video_type", Integer.valueOf(i));
        return this;
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ /* synthetic */ Object get(Object obj) {
        if (!(obj instanceof String)) {
            return null;
        }
        return get((String) obj);
    }

    public final HangoutFeedRequestParam isOutOfTimeRefresh(Boolean bool) {
        Boolean bool2 = Boolean.TRUE;
        if (Intrinsics.areEqual(bool, bool2)) {
            this.isOutOfTime = bool2;
        }
        return this;
    }

    public final HangoutFeedRequestParam locationPermission(boolean z) {
        add("location_permission", Boolean.valueOf(z));
        return this;
    }

    public final HangoutFeedRequestParam needSearchBarSug(boolean z) {
        add("need_guess_search_word", Integer.valueOf(z ? 1 : 0));
        return this;
    }

    public final HangoutFeedRequestParam outPullCount(int i) {
        add("outflow_pull_count", Integer.valueOf(i));
        return this;
    }

    public final HangoutFeedRequestParam pullCount(int i) {
        add("pull_count", Integer.valueOf(i));
        return this;
    }

    public final HangoutFeedRequestParam pullType(int i) {
        add("pull_type", Integer.valueOf(i));
        return this;
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ /* synthetic */ Object remove(Object obj) {
        if (!(obj instanceof String)) {
            return null;
        }
        return remove((String) obj);
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ String get(Object obj) {
        if (!(obj instanceof String)) {
            return null;
        }
        return get((String) obj);
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ String remove(Object obj) {
        if (!(obj instanceof String)) {
            return null;
        }
        return remove((String) obj);
    }

    public final HangoutFeedRequestParam videoCoverShrink(int i) {
        int[] iArrLIZ = C10K4.LIZ(i);
        if (iArrLIZ == null) {
            return this;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(iArrLIZ[0]);
        sb.append('_');
        sb.append(iArrLIZ[1]);
        add("video_cover_shrink", StringBuilderCache.release(sb));
        return this;
    }

    public /* bridge */ String remove(String str) {
        return (String) super.remove((Object) str);
    }

    public /* bridge */ String getOrDefault(String str, String str2) {
        return (String) super.getOrDefault((Object) str, str2);
    }

    public /* bridge */ boolean remove(String str, String str2) {
        return super.remove((Object) str, (Object) str2);
    }

    public final HangoutFeedRequestParam add(String str, Object obj) {
        if (obj != null) {
            put(str, obj.toString());
        }
        return this;
    }

    @Override // X.InterfaceC551120Lch
    public void addClientExtra(String key, Object value) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
    }

    @Override // java.util.HashMap, java.util.Map
    public final /* bridge */ /* synthetic */ Object getOrDefault(Object obj, Object obj2) {
        if (!(obj instanceof String)) {
            return obj2;
        }
        return getOrDefault((String) obj, (String) obj2);
    }

    public final /* bridge */ String getOrDefault(Object obj, String str) {
        if (!(obj instanceof String)) {
            return str;
        }
        return getOrDefault((String) obj, str);
    }

    @Override // java.util.HashMap, java.util.Map
    public final /* bridge */ boolean remove(Object obj, Object obj2) {
        if (!(obj instanceof String) || !(obj2 instanceof String)) {
            return false;
        }
        return remove((String) obj, (String) obj2);
    }

    public final HangoutFeedRequestParam addSearchQueryParams(Map<String, String> map, Map<String, String> map2) {
        JSONObject jSONObject = new JSONObject();
        if (map != null) {
            try {
                if (!map.isEmpty()) {
                    Intrinsics.checkNotNull(map);
                    jSONObject.put("search_query_dislike", FormatExtensionKtKt.toJSONObject(map));
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.ie.u.aw.han.f.api.han8", "aseaqp", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
                return this;
            }
        }
        if (map2 != null && !map2.isEmpty()) {
            Intrinsics.checkNotNull(map2);
            jSONObject.put("search_query_click", FormatExtensionKtKt.toJSONObject(map2));
        }
        if (jSONObject.length() > 0) {
            add("client_extra", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
        }
        Result.m1866constructorimpl(Unit.INSTANCE);
        return this;
    }
}
