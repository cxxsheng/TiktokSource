package com.bytedance.android.shopping.collect.container;

import X.C337620D5h;
import X.C357100DsX;
import X.C357120DsZ;
import X.C357190Dsg;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.android.shopping.collect.repo.CollectYataQueryFetcher;
import com.bytedance.android.shopping.collect.repo.model.CollectParams;
import com.bytedance.android.shopping.collect.util.CollectCommonLog;
import com.bytedance.jedi.arch.JediViewModel;
import com.bytedance.jedi.arch.State;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class CollectYataViewModel extends JediViewModel<CollectYataState> {
    public CollectParams a;
    public C357190Dsg b;
    public CollectYataQueryFetcher c;
    public final C357120DsZ d;
    public PageFinder e;

    @Override // com.bytedance.jedi.arch.JediViewModel
    public final State defaultState() {
        return new CollectYataState(null, null);
    }

    public CollectYataViewModel() {
        CollectCommonLog.LIZJ("CollectYataViewModel", "init");
        this.d = new C357120DsZ();
    }

    public final void Zk1(CollectYataQueryFrom queryFrom) {
        Intrinsics.checkNotNullParameter(queryFrom, "queryFrom");
        if (queryFrom == CollectYataQueryFrom.FIRST_ENTER) {
            C357100DsX.LIZ("start", MapsKt__MapsKt.emptyMap(), this);
        }
        CollectYataQueryFetcher collectYataQueryFetcher = this.c;
        if (collectYataQueryFetcher != null) {
            collectYataQueryFetcher.LIZIZ(queryFrom, this);
        }
    }

    public final void Yk1(String name, String str, Map params) {
        String previousPage;
        String session_id;
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(params, "params");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Pair[] pairArr = new Pair[4];
        pairArr[0] = TuplesKt.to("EVENT_PAGE_TECHNOLOGY", "YATA_Android");
        pairArr[1] = TuplesKt.to("page_name", "collect_list_page");
        CollectParams collectParams = this.a;
        String str2 = "";
        if (collectParams == null || (previousPage = collectParams.getPreviousPage()) == null) {
            previousPage = "";
        }
        pairArr[2] = TuplesKt.to("previous_page", previousPage);
        CollectParams collectParams2 = this.a;
        if (collectParams2 != null && (session_id = collectParams2.getSession_id()) != null) {
            str2 = session_id;
        }
        pairArr[3] = TuplesKt.to("session_id", str2);
        linkedHashMap.putAll(MapsKt__MapsKt.mapOf(pairArr));
        linkedHashMap.putAll(params);
        C357120DsZ c357120DsZ = this.d;
        PageFinder pageFinder = this.e;
        c357120DsZ.getClass();
        if (C337620D5h.LIZJ(str) && CollectionsKt___CollectionsKt.contains(c357120DsZ.LIZIZ, str)) {
            return;
        }
        if (str != null) {
            c357120DsZ.LIZIZ.add(str);
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        linkedHashMap2.putAll(c357120DsZ.LIZJ);
        linkedHashMap2.putAll(linkedHashMap);
        c357120DsZ.LIZ.nk0(pageFinder, name, linkedHashMap2);
    }
}
