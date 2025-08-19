package com.ss.android.ugc.aweme.poi.model;

import X.C0Z3G;
import X.C1006140cBF;
import X.C888750Yn0;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonDeserializer;
import com.google.gson.JsonSyntaxException;
import com.ss.android.ugc.aweme.awemeservice.AwemeService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.feed.param.PoiFeedParam;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.location.SimpleLocationHelper;
import com.ss.android.ugc.aweme.poi.api.PoiFeedApi;
import com.ss.android.ugc.aweme.poi.model.DetailPoiFEFeedsSyncListModel;
import com.ss.android.ugc.aweme.poi.model.feed.PoiAwemeFeedResponse;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes38.dex */
public final class DetailPoiFEFeedsSyncListModel extends C0Z3G<Aweme, PoiAwemeFeedResponse> {
    public String a;
    public int b;
    public String c;
    public String d;
    public boolean e;
    public int f;
    public String g;
    public int h;
    public int i;
    public String j;
    public List<Aweme> k;
    public final List<Aweme> l;

    /* renamed from: m, reason: collision with root package name */
    public String f11700m;
    public final Lazy n;

    @Override // X.C0G80
    public final boolean checkParams(Object... params) {
        Intrinsics.checkNotNullParameter(params, "params");
        return true;
    }

    @Override // X.AbstractC1023460cdB
    public final boolean isHasMore() {
        return this.e;
    }

    @Override // X.AbstractC1023460cdB
    public final List<Aweme> getItems() {
        Iterator it = ((ArrayList) this.l).iterator();
        while (it.hasNext()) {
            AwemeService.LJIJI().LLIIIZ(((Aweme) it.next()).m838clone());
        }
        return this.l;
    }

    @Override // X.AbstractC1023460cdB
    public final void loadMoreList(Object... params) {
        Intrinsics.checkNotNullParameter(params, "params");
        PoiFeedApi.LIZ.getPoiAwemeFeed(this.b, this.f, Integer.valueOf(this.i), this.c, this.g, this.f11700m, "", "", this.a, "", "", "", this.d).continueWith(new C888750Yn0(this.mHandler, 0), Task.UI_THREAD_EXECUTOR);
    }

    @Override // X.AbstractC1023460cdB
    public final void refreshList(Object... params) {
        Intrinsics.checkNotNullParameter(params, "params");
        PoiFeedApi.LIZ.getPoiAwemeFeed(this.b, this.f, Integer.valueOf(this.h), this.c, this.g, this.f11700m, "", "", this.a, "", "", "", this.d).continueWith(new C888750Yn0(this.mHandler, 0), Task.UI_THREAD_EXECUTOR);
        List<Aweme> list = this.k;
        if (list != null && !list.isEmpty()) {
            return;
        }
        ThreadPoolHelper.getBackgroundExecutor().execute(new Runnable() { // from class: X.0iZV
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                Object[] objArr;
                DetailPoiFEFeedsSyncListModel detailPoiFEFeedsSyncListModel = this.a;
                detailPoiFEFeedsSyncListModel.getClass();
                try {
                    List<Aweme> arrayList = detailPoiFEFeedsSyncListModel.k;
                    if (arrayList == null && ((objArr = (Object[]) GsonProtectorUtils.fromJson((Gson) detailPoiFEFeedsSyncListModel.n.getValue(), detailPoiFEFeedsSyncListModel.j, Aweme[].class)) == null || (arrayList = ArraysKt___ArraysKt.toMutableList(objArr)) == null)) {
                        arrayList = new ArrayList<>();
                    }
                    detailPoiFEFeedsSyncListModel.k = arrayList;
                    if (!arrayList.isEmpty()) {
                        detailPoiFEFeedsSyncListModel.g = null;
                    }
                } catch (JsonSyntaxException e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.p.mo.det24", "des2exawli", "com/google/gson/JsonSyntaxException", ProfileManager.VERSION);
                    e.getMessage();
                }
            }
        });
    }

    public DetailPoiFEFeedsSyncListModel(FeedParam param) throws JSONException {
        int iIntValue;
        Intrinsics.checkNotNullParameter(param, "param");
        this.a = "";
        this.e = true;
        this.f = -1;
        this.h = 20;
        this.i = 20;
        this.l = new ArrayList();
        this.f11700m = "";
        String strLIZJ = C1006140cBF.LIZJ();
        Intrinsics.checkNotNullExpressionValue(strLIZJ, "getCurrentCityCode(...)");
        this.n = LazyKt__LazyJVMKt.lazy((DetailPoiFEFeedsSyncListModel$parser$2) new Function0<Gson>() { // from class: com.ss.android.ugc.aweme.poi.model.DetailPoiFEFeedsSyncListModel$parser$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Gson invoke() {
                GsonBuilder gsonBuilder = new GsonBuilder();
                gsonBuilder.registerTypeAdapter(Boolean.TYPE, new JsonDeserializer<Boolean>() { // from class: com.ss.android.ugc.aweme.poi.model.DetailPoiFEFeedsSyncListModel$parser$2.1
                    /* JADX WARN: Removed duplicated region for block: B:14:0x0023  */
                    /* JADX WARN: Removed duplicated region for block: B:7:0x000b  */
                    @Override // com.google.gson.JsonDeserializer
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct add '--show-bad-code' argument
                    */
                    public final java.lang.Boolean deserialize(com.google.gson.JsonElement r7, java.lang.reflect.Type r8, com.google.gson.JsonDeserializationContext r9) {
                        /*
                            r6 = this;
                            r5 = 1
                            if (r7 == 0) goto Lb
                            int r0 = r7.getAsInt()     // Catch: java.lang.Exception -> L11
                            if (r0 != r5) goto Lb
                            r0 = 1
                            goto Lc
                        Lb:
                            r0 = 0
                        Lc:
                            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)     // Catch: java.lang.Exception -> L11
                            return r0
                        L11:
                            r0 = move-exception
                            java.lang.String r4 = "c.s.a.u.aw.p.mo.DetailPoiFEFeedsSyncListModel$parser$2$1"
                            java.lang.String r3 = "des2"
                            java.lang.String r2 = "java/lang/Exception"
                            java.lang.String r1 = "1"
                            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r4, r3, r2, r1)
                            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r0)
                            if (r7 == 0) goto L23
                            goto L25
                        L23:
                            r5 = 0
                            goto L2b
                        L25:
                            boolean r0 = r7.getAsBoolean()     // Catch: java.lang.Exception -> L30
                            if (r0 != r5) goto L23
                        L2b:
                            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r5)     // Catch: java.lang.Exception -> L30
                            return r0
                        L30:
                            r0 = move-exception
                            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r4, r3, r2, r1)
                            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r0)
                            java.lang.Boolean r0 = java.lang.Boolean.FALSE
                            return r0
                        */
                        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.poi.model.DetailPoiFEFeedsSyncListModel$parser$2.AnonymousClass1.deserialize(com.google.gson.JsonElement, java.lang.reflect.Type, com.google.gson.JsonDeserializationContext):java.lang.Object");
                    }
                });
                return gsonBuilder.create();
            }
        });
        PoiFeedParam poiFeedParam = param.getPoiFeedParam();
        Intrinsics.checkNotNullExpressionValue(poiFeedParam, "getPoiFeedParam(...)");
        Integer nextCursor = poiFeedParam.getNextCursor();
        if (nextCursor != null) {
            iIntValue = nextCursor.intValue();
        } else {
            iIntValue = 0;
        }
        this.f = iIntValue;
        this.g = poiFeedParam.getExtraParams();
        this.c = poiFeedParam.getPoiId();
        this.d = poiFeedParam.getReqSessionId();
        this.b = poiFeedParam.getSceneType();
        this.h = poiFeedParam.getInitCount();
        this.i = poiFeedParam.getPageCount();
        this.j = poiFeedParam.getAwemeList();
        poiFeedParam.setAwemeList("");
        this.a = poiFeedParam.getImgShrinkJson();
        try {
            String str = this.g;
            if (str != null) {
                JSONObject jSONObject = new JSONObject(str);
                if (!jSONObject.has("location_permission")) {
                    jSONObject.put("location_permission", SimpleLocationHelper.Companion.isLocationEnabled());
                }
                if (!jSONObject.has("city_code")) {
                    jSONObject.put("city_code", strLIZJ);
                }
                this.g = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.p.mo.det24", "ud", "java/lang/Exception", ProfileManager.VERSION);
            CrashlyticsWrapper.catchException(e);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v1, types: [T, com.ss.android.ugc.aweme.poi.model.feed.PoiAwemeFeedResponse, java.lang.Object] */
    @Override // X.C0G80
    public final void handleData(Object obj) {
        String strLJJZ;
        boolean z;
        ?? r6 = (PoiAwemeFeedResponse) obj;
        if (r6 == 0 || (strLJJZ = r6.LJJZ()) == null) {
            strLJJZ = "";
        }
        this.f11700m = strLJJZ;
        boolean z2 = false;
        if (r6 != 0 && !CollectionUtils.isEmpty(r6.getAwemes())) {
            z = false;
        } else {
            z = true;
        }
        this.mIsNewDataEmpty = z;
        if (!z) {
            if (this.mListQueryType == 1) {
                ((ArrayList) this.l).clear();
                List<Aweme> list = this.l;
                List<Aweme> listEmptyList = this.k;
                if (listEmptyList == null) {
                    listEmptyList = CollectionsKt__CollectionsKt.emptyList();
                }
                ((ArrayList) list).addAll(listEmptyList);
                this.k = new ArrayList();
            }
            Intrinsics.checkNotNull(r6);
            Iterator<Aweme> it = r6.getAwemes().iterator();
            while (it.hasNext()) {
                Aweme next = it.next();
                if (!isDataEmpty() && ((ArrayList) this.l).indexOf(next) >= 0) {
                    it.remove();
                }
            }
            ((ArrayList) this.l).addAll(r6.getAwemes());
            this.mData = r6;
            this.f = r6.getNextCursor();
            PoiAwemeFeedResponse poiAwemeFeedResponse = (PoiAwemeFeedResponse) this.mData;
            if (poiAwemeFeedResponse != null && poiAwemeFeedResponse.getHasMore() == 1) {
                z2 = true;
            }
            this.e = z2;
            return;
        }
        this.e = false;
    }
}
