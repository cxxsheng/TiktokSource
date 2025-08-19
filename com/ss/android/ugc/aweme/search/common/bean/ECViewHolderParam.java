package com.ss.android.ugc.aweme.search.common.bean;

import X.AbstractC1023460cdB;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.discover.commodity.ISearchCommodityAdapter;
import com.ss.android.ugc.aweme.discover.model.SearchAggregateCommodity;
import com.ss.ttm.player.MediaPlayer;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public final class ECViewHolderParam {
    public Fragment LIZ;
    public final Function2<SearchAggregateCommodity, RecyclerView.ViewHolder, Unit> LIZIZ;
    public Object LIZJ;
    public Object LIZLLL;
    public Object LJ;
    public String LJFF;
    public final AbstractC1023460cdB<?, ?> LJI;
    public ISearchCommodityAdapter LJII;
    public Object LJIIIIZZ;

    public ECViewHolderParam() {
        this(null, null, MediaPlayer.MEDIA_PLAYER_OPTION_LICENSE_FILENAME);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ECViewHolderParam)) {
            return false;
        }
        ECViewHolderParam eCViewHolderParam = (ECViewHolderParam) obj;
        return Intrinsics.areEqual(this.LIZ, eCViewHolderParam.LIZ) && Intrinsics.areEqual(this.LIZIZ, eCViewHolderParam.LIZIZ) && Intrinsics.areEqual(this.LIZJ, eCViewHolderParam.LIZJ) && Intrinsics.areEqual(this.LIZLLL, eCViewHolderParam.LIZLLL) && Intrinsics.areEqual(this.LJ, eCViewHolderParam.LJ) && Intrinsics.areEqual(this.LJFF, eCViewHolderParam.LJFF) && Intrinsics.areEqual(this.LJI, eCViewHolderParam.LJI) && Intrinsics.areEqual(this.LJII, eCViewHolderParam.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, eCViewHolderParam.LJIIIIZZ);
    }

    public final int hashCode() {
        Fragment fragment = this.LIZ;
        int iHashCode = (fragment == null ? 0 : fragment.hashCode()) * 31;
        Function2<SearchAggregateCommodity, RecyclerView.ViewHolder, Unit> function2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (function2 == null ? 0 : function2.hashCode())) * 31;
        Object obj = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (obj == null ? 0 : obj.hashCode())) * 31;
        Object obj2 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (obj2 == null ? 0 : obj2.hashCode())) * 31;
        Object obj3 = this.LJ;
        int iHashCode5 = (iHashCode4 + (obj3 == null ? 0 : obj3.hashCode())) * 31;
        String str = this.LJFF;
        int iHashCode6 = (iHashCode5 + (str == null ? 0 : str.hashCode())) * 31;
        AbstractC1023460cdB<?, ?> abstractC1023460cdB = this.LJI;
        int iHashCode7 = (iHashCode6 + (abstractC1023460cdB == null ? 0 : abstractC1023460cdB.hashCode())) * 31;
        ISearchCommodityAdapter iSearchCommodityAdapter = this.LJII;
        int iHashCode8 = (iHashCode7 + (iSearchCommodityAdapter == null ? 0 : iSearchCommodityAdapter.hashCode())) * 31;
        Object obj4 = this.LJIIIIZZ;
        return iHashCode8 + (obj4 != null ? obj4.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ECViewHolderParam(fragment=");
        sb.append(this.LIZ);
        sb.append(", cb=");
        sb.append(this.LIZIZ);
        sb.append(", containerStatusProvider=");
        sb.append(this.LIZJ);
        sb.append(", scrollManager=");
        sb.append(this.LIZLLL);
        sb.append(", playVideoObserver=");
        sb.append(this.LJ);
        sb.append(", enterFrom=");
        sb.append(this.LJFF);
        sb.append(", model=");
        sb.append(this.LJI);
        sb.append(", iSearchCommodityAdapter=");
        sb.append(this.LJII);
        sb.append(", dynamicDocument=");
        sb.append(this.LJIIIIZZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Object getDynamicDocument() {
        return this.LJIIIIZZ;
    }

    public final void setContainerStatusProvider(Object obj) {
        this.LIZJ = obj;
    }

    public final void setDynamicDocument(Object obj) {
        this.LJIIIIZZ = obj;
    }

    public final void setEnterFrom(String str) {
        this.LJFF = str;
    }

    public final void setFragment(Fragment fragment) {
        this.LIZ = fragment;
    }

    public final void setScrollManager(Object obj) {
        this.LIZLLL = obj;
    }

    public ECViewHolderParam(Function2 function2, AbstractC1023460cdB abstractC1023460cdB, int i) {
        function2 = (i & 2) != 0 ? null : function2;
        abstractC1023460cdB = (i & 64) != 0 ? null : abstractC1023460cdB;
        this.LIZ = null;
        this.LIZIZ = function2;
        this.LIZJ = null;
        this.LIZLLL = null;
        this.LJ = null;
        this.LJFF = null;
        this.LJI = abstractC1023460cdB;
        this.LJII = null;
        this.LJIIIIZZ = null;
    }
}
