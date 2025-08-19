package com.bytedance.android.marketing.sdk.api;

import android.app.Activity;
import android.widget.FrameLayout;
import androidx.fragment.app.Fragment;
import java.lang.ref.WeakReference;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class ServiceBuilder {
    public final Activity LIZ;
    public final Fragment LIZIZ;
    public String LIZJ;
    public FrameLayout LIZLLL;
    public WeakReference<Activity> LJ;
    public Map<String, ? extends Object> LJFF;
    public Map<String, ? extends Object> LJI;
    public final Map<String, Map<String, Object>> LJII;
    public final Map<String, Map<String, Object>> LJIIIIZZ;
    public final Map<String, FrameLayout> LJIIIZ;
    public final Map<String, String> LJIIJ;
    public String LJIIJJI;
    public Map<String, Object> LJIIL;
    public long LJIILIIL;

    /* JADX WARN: Multi-variable type inference failed */
    public ServiceBuilder() {
        this(null, 0 == true ? 1 : 0, 3);
    }

    public final Activity getActivity() {
        return this.LIZ;
    }

    public final FrameLayout getPageContainer() {
        return this.LIZLLL;
    }

    public final String getPageData() {
        return this.LIZJ;
    }

    public final Map<String, FrameLayout> getRitContainer() {
        return this.LJIIIZ;
    }

    public final Map<String, String> getRitContainerLayoutInfo() {
        return this.LJIIJ;
    }

    public final ServiceBuilder setPageData(String str) {
        this.LIZJ = str;
        return this;
    }

    public final ServiceBuilder setPageContainer(FrameLayout container) {
        Intrinsics.checkNotNullParameter(container, "container");
        this.LIZLLL = container;
        return this;
    }

    public final Map<String, Object> getRitCommonLogData(String rit) {
        Intrinsics.checkNotNullParameter(rit, "rit");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Map mapEmptyMap = (Map) ((LinkedHashMap) this.LJIIIIZZ).get(rit);
        if (mapEmptyMap == null) {
            mapEmptyMap = MapsKt__MapsKt.emptyMap();
        }
        linkedHashMap.putAll(mapEmptyMap);
        return linkedHashMap;
    }

    public final Map<String, Object> getRitExtraData(String rit) {
        Intrinsics.checkNotNullParameter(rit, "rit");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Map mapEmptyMap = (Map) ((LinkedHashMap) this.LJII).get(rit);
        if (mapEmptyMap == null) {
            mapEmptyMap = MapsKt__MapsKt.emptyMap();
        }
        linkedHashMap.putAll(mapEmptyMap);
        return linkedHashMap;
    }

    public final ServiceBuilder setPageParams(Map<String, ? extends Object> map, Map<String, ? extends Object> map2) {
        this.LJI = map2;
        this.LJFF = map;
        return this;
    }

    public final ServiceBuilder addRitLayoutInfo(String rit, String str) {
        Intrinsics.checkNotNullParameter(rit, "rit");
        if (str != null) {
            this.LJIIJ.put(rit, str);
        }
        return this;
    }

    public ServiceBuilder(Activity activity, Fragment fragment) {
        this.LIZ = activity;
        this.LIZIZ = fragment;
        this.LJII = new LinkedHashMap();
        this.LJIIIIZZ = new LinkedHashMap();
        this.LJIIIZ = new LinkedHashMap();
        this.LJIIJ = new LinkedHashMap();
        this.LJIIJJI = "";
        this.LJIIL = new LinkedHashMap();
    }

    public /* synthetic */ ServiceBuilder(Activity activity, Fragment fragment, int i) {
        this((i & 1) != 0 ? null : activity, (i & 2) != 0 ? null : fragment);
    }
}
