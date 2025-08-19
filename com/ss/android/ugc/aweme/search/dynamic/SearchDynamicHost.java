package com.ss.android.ugc.aweme.search.dynamic;

import X.C1181120gjT;
import X.C890890YqS;
import X.C894610YwS;
import X.C899040Z8p;
import X.C899260Z9l;
import X.InterfaceC893540Yuj;
import android.content.Context;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.discover.mixfeed.DynamicPatch;
import com.ss.android.ugc.aweme.local_test.LocalTest;
import com.ss.android.ugc.aweme.local_test.services.ISearchInfoView;
import com.ss.android.ugc.aweme.search.dynamic.business.ISearchDynamicHost;
import com.ss.android.ugc.aweme.search.dynamic.experiment.SearchDynamicALog;
import com.ss.android.ugc.aweme.search.ecommerce.api.ECSearchHybridService;
import com.ss.android.ugc.aweme.search.utils.SearchDynamicTools;
import com.ss.android.ugc.aweme.search.utils.SearchTool;
import com.ss.android.ugc.aweme.utils.GsonHolder;
import com.ss.android.ugc.aweme.widget.SearchPlayerBottomExtraLayout;
import com.ss.android.ugc.aweme.xsearch.abtest.XSearchListClearPoolAb;
import com.ss.android.ugc.aweme.xsearch.horizontallist.SearchHorizontalForLynx;
import com.ss.android.ugc.aweme.xsearch.video.SearchVideoForLynx;
import java.lang.ref.WeakReference;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.ExceptionsKt__ExceptionsKt;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public final class SearchDynamicHost implements ISearchDynamicHost {
    public static volatile SearchDynamicHost LIZIZ;

    public static SearchDynamicHost LJIIJJI() {
        if (LIZIZ == null) {
            synchronized (SearchDynamicHost.class) {
                if (LIZIZ == null) {
                    LIZIZ = new SearchDynamicHost();
                }
            }
        }
        return LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.search.dynamic.business.ISearchDynamicHost
    public final void LJII() {
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.0YqS] */
    @Override // com.ss.android.ugc.aweme.search.dynamic.business.ISearchDynamicHost
    public final C890890YqS LJFF() {
        return new InterfaceC893540Yuj() { // from class: X.0YqS
            public static final DynamicPatch LIZJ = new DynamicPatch();
            public int LIZ = -1;
            public C0YD0 LIZIZ;

            @Override // X.InterfaceC893540Yuj
            public final C0YD0 LIZ() {
                return this.LIZIZ;
            }

            @Override // X.InterfaceC893540Yuj
            public final int getCurrentSessionId() {
                return this.LIZ;
            }

            @Override // X.InterfaceC893540Yuj
            public final int LIZIZ() {
                C0YD0 c0yd0 = new C0YD0(LIZJ);
                int iLIZLLL = C876030YIc.LIZ.LIZLLL(c0yd0);
                this.LIZ = iLIZLLL;
                this.LIZIZ = c0yd0;
                return iLIZLLL;
            }

            @Override // X.InterfaceC893540Yuj
            public final void LIZJ() {
                View view;
                WeakReference<View> weakReference;
                int i = this.LIZ;
                if (i >= 0) {
                    C876030YIc c876030YIc = C876030YIc.LIZ;
                    C0YD0 c0yd0LIZIZ = c876030YIc.LIZIZ(i);
                    if (c0yd0LIZIZ != null && (weakReference = c0yd0LIZIZ.LJ) != null) {
                        view = weakReference.get();
                    } else {
                        view = null;
                    }
                    if (view instanceof SearchHorizontalForLynx) {
                        ((SearchHorizontalForLynx) view).LJ();
                    }
                    if (((Boolean) XSearchListClearPoolAb.LIZIZ.getValue()).booleanValue() && (view instanceof C2288831Ebe)) {
                        RecyclerView recyclerView = (RecyclerView) view;
                        recyclerView.getRecycledViewPool().clear();
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(recyclerView);
                    }
                    ECSearchHybridService.LIZ.getClass();
                    ECSearchHybridService eCSearchHybridServiceLIZ = C0YDX.LIZ();
                    if (eCSearchHybridServiceLIZ != null) {
                        eCSearchHybridServiceLIZ.LJIILIIL(view);
                    }
                    if (view instanceof SearchVideoForLynx) {
                        SearchVideoForLynx searchVideoForLynx = (SearchVideoForLynx) view;
                        searchVideoForLynx.g = Integer.valueOf(searchVideoForLynx.h);
                    }
                    c876030YIc.LJ(this.LIZ);
                    this.LIZ = -1;
                }
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.search.dynamic.business.ISearchDynamicHost
    public final boolean isLocalTest() {
        return SearchTool.LJIIJJI();
    }

    @Override // com.ss.android.ugc.aweme.search.dynamic.business.ISearchDynamicHost
    public final Gson getGson() {
        Gson gson = GsonHolder.LIZIZ().getGson();
        Intrinsics.checkNotNullExpressionValue(gson, "getGson(...)");
        return gson;
    }

    @Override // com.ss.android.ugc.aweme.search.dynamic.business.ISearchDynamicHost
    public final int LIZ(String type) {
        Intrinsics.checkNotNullParameter(type, "type");
        return C899260Z9l.LIZ(2, type);
    }

    @Override // com.ss.android.ugc.aweme.search.dynamic.business.ISearchDynamicHost
    public final SearchPlayerBottomExtraLayout LIZJ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new SearchPlayerBottomExtraLayout(context);
    }

    @Override // com.ss.android.ugc.aweme.search.dynamic.business.ISearchDynamicHost
    public final void LIZLLL(Throwable e) {
        Intrinsics.checkNotNullParameter(e, "e");
        SearchTool.LJIIL("SearchCommonCustomCrash", e);
    }

    @Override // com.ss.android.ugc.aweme.search.dynamic.business.ISearchDynamicHost
    public final void LJIIIIZZ(Throwable e) {
        Intrinsics.checkNotNullParameter(e, "e");
        SearchTool.LIZLLL(e);
    }

    @Override // com.ss.android.ugc.aweme.search.dynamic.business.ISearchDynamicHost
    public final void LJIIJ(Throwable e) {
        Intrinsics.checkNotNullParameter(e, "e");
        CopyOnWriteArrayList<String> copyOnWriteArrayList = C894610YwS.LIZ;
        String strStackTraceToString = ExceptionsKt__ExceptionsKt.stackTraceToString(e);
        if (C894610YwS.LIZIZ && strStackTraceToString != null) {
            C894610YwS.LIZ.add(strStackTraceToString);
            ISearchInfoView searchInfoView = LocalTest.get().getSearchInfoView();
            if (searchInfoView != null) {
                searchInfoView.updateInfoViewText();
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.search.dynamic.business.ISearchDynamicHost
    public final boolean LJIIIZ(String str, String str2) {
        if (str == null) {
            return false;
        }
        return C899040Z8p.LIZJ(str, str2);
    }

    @Override // com.ss.android.ugc.aweme.search.dynamic.business.ISearchDynamicHost
    public final void LIZIZ(String tag, String msg) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (((Number) SearchDynamicALog.LIZ.getValue()).intValue() == 2) {
            C1181120gjT.LIZLLL(tag, msg);
        }
    }

    @Override // com.ss.android.ugc.aweme.search.dynamic.business.ISearchDynamicHost
    public final String LJI(String schema, String str) {
        Intrinsics.checkNotNullParameter(schema, "schema");
        String string = SearchDynamicTools.LIZ(SearchDynamicTools.LIZ, schema, str, false, null, 12).toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    @Override // com.ss.android.ugc.aweme.search.dynamic.business.ISearchDynamicHost
    public final void LJ(String tag, String msg) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(msg, "msg");
        Lazy lazy = SearchDynamicALog.LIZ;
        if (((Number) lazy.getValue()).intValue() == 1 || ((Number) lazy.getValue()).intValue() == 2) {
            C1181120gjT.LIZJ(tag, msg, null);
        }
    }
}
