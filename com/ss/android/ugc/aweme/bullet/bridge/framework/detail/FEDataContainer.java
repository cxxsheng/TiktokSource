package com.ss.android.ugc.aweme.bullet.bridge.framework.detail;

import X.InterfaceC1215910hda;
import X.InterfaceC1215940hdd;
import X.InterfaceC537170KvI;
import android.content.Context;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.utils.GsonHolder;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes20.dex */
public final class FEDataContainer implements CoroutineScope {
    public final Gson a;
    public final Context b;
    public final InterfaceC1215940hdd c;
    public final String d;
    public final CoroutineContext e;
    public final List<Aweme> f;
    public final ReentrantLock g;
    public volatile int h;
    public volatile List<Integer> i;
    public boolean j;
    public volatile boolean k;
    public InterfaceC1215910hda l;

    @Override // kotlinx.coroutines.CoroutineScope
    public final CoroutineContext getCoroutineContext() {
        return this.e;
    }

    public final void onDestroy() {
        this.k = true;
        if (!this.g.isLocked()) {
            this.j = false;
        }
    }

    public final void LIZIZ(JSONObject params, InterfaceC537170KvI iReturn) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(iReturn, "iReturn");
        if (params.has("has_more") && params.has("aweme_list") && params.has("page") && this.b != null) {
            this.i.add(Integer.valueOf(params.optInt("page", 0)));
            StringBuilder sb = StringBuilderCache.get();
            sb.append("start handle page ");
            sb.append(params.optInt("page", 0));
            sb.append(" for reactId:");
            sb.append(this.d);
            StringBuilderCache.release(sb);
            BuildersKt__Builders_commonKt.launch$default(this, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new FEDataContainer$handle$1(this, params, iReturn, null), 2, null);
            return;
        }
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("code", -1);
        jSONObject.put("msg", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(params));
        iReturn.onRawSuccess(jSONObject);
    }

    public final void LIZ(InterfaceC537170KvI interfaceC537170KvI, JSONObject jSONObject) throws JSONException {
        List listEmptyList;
        boolean z;
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (TextUtils.equals(jSONObject.optString("enter_from"), "movie_details_page")) {
            listEmptyList = (List) GsonProtectorUtils.fromJson(GsonHolder.LIZIZ().getGson(), jSONObject.optString("aweme_list"), new TypeToken<List<Aweme>>() { // from class: X.08A0
            }.getType());
            if (listEmptyList == null) {
                listEmptyList = CollectionsKt__CollectionsKt.emptyList();
            }
        } else {
            Object[] objArr = (Object[]) GsonProtectorUtils.fromJson(this.a, jSONObject.optString("aweme_list"), Aweme[].class);
            if (objArr == null || (listEmptyList = ArraysKt___ArraysKt.toList(objArr)) == null) {
                listEmptyList = CollectionsKt__CollectionsKt.emptyList();
            }
        }
        long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("parse ");
        sb.append(listEmptyList.size());
        sb.append(" awemes cost ");
        sb.append(jCurrentTimeMillis2);
        sb.append(" ms");
        StringBuilderCache.release(sb);
        BuildersKt__Builders_commonKt.launch$default(this, null, null, new FEDataContainer$doParse$1(listEmptyList, null), 3, null);
        int iOptInt = jSONObject.optInt("page", 0);
        boolean zOptBoolean = jSONObject.optBoolean("has_more", false);
        boolean zOptBoolean2 = jSONObject.optBoolean("insert_before", false);
        this.h = iOptInt;
        if (this.g.getQueueLength() > 0) {
            this.j = true;
        } else {
            if (zOptBoolean && !this.k) {
                z = true;
            } else {
                z = false;
            }
            this.j = z;
        }
        if (zOptBoolean2) {
            this.f.addAll(0, listEmptyList);
        } else {
            this.f.addAll(listEmptyList);
        }
        InterfaceC1215910hda interfaceC1215910hda = this.l;
        if (interfaceC1215910hda != null) {
            interfaceC1215910hda.onUpdate(zOptBoolean2);
        }
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("code", 1);
        interfaceC537170KvI.onRawSuccess(jSONObject2);
    }

    public FEDataContainer(Gson parser, Context context, InterfaceC1215940hdd reporter, String reactId) {
        Intrinsics.checkNotNullParameter(parser, "parser");
        Intrinsics.checkNotNullParameter(reporter, "reporter");
        Intrinsics.checkNotNullParameter(reactId, "reactId");
        this.a = parser;
        this.b = context;
        this.c = reporter;
        this.d = reactId;
        this.e = SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null).plus(Dispatchers.getMain().getImmediate());
        this.f = Collections.synchronizedList(new ArrayList());
        this.g = new ReentrantLock(true);
        this.i = Collections.synchronizedList(new ArrayList());
    }
}
