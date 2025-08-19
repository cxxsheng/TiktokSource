package com.ss.android.ugc.aweme.discover.mixfeed;

import X.C1183800gnn;
import X.C1193130h2q;
import X.InterfaceC897260Z1t;
import android.content.Context;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.commercialize.utils.TrackMacUtils;
import com.ss.android.ugc.aweme.search.filter.FilterOption;
import com.ss.android.ugc.aweme.search.model.SearchResultParam;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS309S0000000_12;
import kotlin.jvm.internal.AFLambdaS324S0000000_26;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes20.dex */
public final class SearchMixFeedRequest implements InterfaceC897260Z1t {
    public String A;
    public String B;
    public String C;
    public String E;
    public String G;
    public String H;
    public int H0;
    public String I;

    /* renamed from: J, reason: collision with root package name */
    public String f9418J;
    public String K;
    public boolean L;
    public int L0;
    public int M;
    public Integer N;
    public String P;
    public String Q;
    public int R;

    /* renamed from: X, reason: collision with root package name */
    public String f9420X;

    /* renamed from: Y, reason: collision with root package name */
    public String f9421Y;
    public String Z;
    public SearchResultParam a;
    public int c;
    public int d;
    public int f;
    public FilterOption g;
    public String i;
    public int j;
    public int n;
    public int o;
    public String u;
    public int x;
    public String y;
    public String z;
    public String b = "";
    public String e = "";
    public String h = "";
    public String k = "0";
    public String l = "0";

    /* renamed from: m, reason: collision with root package name */
    public JSONObject f9422m = new JSONObject();
    public String p = "";
    public String q = "";
    public final String r = "";
    public String s = "";

    /* renamed from: t, reason: collision with root package name */
    public String f9423t = "";
    public String v = "";
    public String w = "";
    public final Lazy D = LazyKt__LazyJVMKt.lazy(AFLambdaS324S0000000_26.get$arr$(184));
    public final Lazy F = LazyKt__LazyJVMKt.lazy(AFLambdaS309S0000000_12.get$arr$(107));

    /* renamed from: O, reason: collision with root package name */
    public Integer f9419O = 0;
    public String S = "";
    public String T = "";
    public String U = "";
    public String V = "";
    public String W = "";

    @Override // X.InterfaceC897260Z1t
    public final void cancel() {
        C1193130h2q.a.cancel();
    }

    static {
        Context applicationContext = AppContextManager.INSTANCE.getApplicationContext();
        if (Intrinsics.areEqual("", C1183800gnn.LIZ)) {
            TrackMacUtils trackMacUtils = TrackMacUtils.LIZ;
            C1183800gnn.LIZ = TrackMacUtils.LIZ();
        }
        if (C1183800gnn.LIZIZ == 0) {
            C1183800gnn.LIZIZ = UnitUtils.px2dp(ScreenUtils.getScreenWidth(applicationContext));
        }
        if (C1183800gnn.LIZJ == 0) {
            C1183800gnn.LIZJ = UnitUtils.px2dp(ScreenUtils.getScreenHeight(applicationContext));
        }
    }

    public final int hashCode() {
        int iHashCode;
        int iHashCode2 = 0;
        int iHashCode3 = ((((((((((this.b.hashCode() * 31) + this.c) * 31) + this.d) * 31 * 31) + this.e.hashCode()) * 31) + this.f) * 31) + this.h.hashCode()) * 31 * 31;
        String str = this.i;
        if (str != null) {
            Intrinsics.checkNotNull(str);
            iHashCode = str.hashCode();
        } else {
            iHashCode = 0;
        }
        int iHashCode4 = (((((((iHashCode3 + iHashCode) * 31 * 31 * 31 * 31) + this.j) * 31) + this.k.hashCode()) * 31) + this.l.hashCode()) * 31;
        String str2 = this.u;
        if (str2 != null) {
            iHashCode2 = str2.hashCode();
        }
        return iHashCode4 + iHashCode2;
    }

    public final String toString() {
        return "SearchMixFeedRequest(keyword='" + this.b + "', cursor=" + this.c + ", count=" + this.d + ", pullRefresh=0, searchId='" + this.e + "', correctType=" + this.f + ", searchSource='" + this.h + "', hotSearchSource=0, macAddress=" + this.i + ", multiMode=0, disableSynthesis=0, filterCards=0, isFilterSearch=" + this.j + ", sortType=" + this.k + ", publishTime=" + this.l + ", filterSelected=" + this.f9422m + ", clientWidth=" + this.n + ", dynamicType=0, epidemicCardType=0, extraCommentSearch=" + this.u;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !Intrinsics.areEqual(SearchMixFeedRequest.class, obj.getClass())) {
            return false;
        }
        SearchMixFeedRequest searchMixFeedRequest = (SearchMixFeedRequest) obj;
        if (this.c != searchMixFeedRequest.c || this.d != searchMixFeedRequest.d || this.f != searchMixFeedRequest.f || this.j != searchMixFeedRequest.j || !Intrinsics.areEqual(this.k, searchMixFeedRequest.k) || !Intrinsics.areEqual(this.l, searchMixFeedRequest.l) || !Intrinsics.areEqual(this.b, searchMixFeedRequest.b) || !Intrinsics.areEqual(this.e, searchMixFeedRequest.e) || !Intrinsics.areEqual(this.h, searchMixFeedRequest.h) || !Intrinsics.areEqual(this.u, searchMixFeedRequest.u)) {
            return false;
        }
        String str = this.i;
        String str2 = searchMixFeedRequest.i;
        if (str != null) {
            return Intrinsics.areEqual(str, str2);
        }
        if (str2 == null) {
            return true;
        }
        return false;
    }
}
