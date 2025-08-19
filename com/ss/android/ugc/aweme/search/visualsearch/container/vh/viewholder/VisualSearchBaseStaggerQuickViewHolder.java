package com.ss.android.ugc.aweme.search.visualsearch.container.vh.viewholder;

import X.C08LN;
import X.C0Y11;
import X.C1074360dxH;
import X.C10K4;
import X.C21629519e6;
import X.C867380Xtd;
import X.C869850Xxc;
import X.C871010XzU;
import X.C872640Y5b;
import X.C877220YMr;
import X.C878160YQh;
import X.InterfaceC867500Xtp;
import X.InterfaceC868510XvS;
import X.InterfaceC872300Y3t;
import X.InterfaceC872790Y5q;
import X.InterfaceC886080Yih;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.discover.mixfeed.SearchRecomWordModel;
import com.ss.android.ugc.aweme.discover.mixfeed.viewholder.quick.model.SearchCardStaggerModel;
import com.ss.android.ugc.aweme.discover.mixfeed.viewholder.stagger.viewholder.AbsSearchStaggerViewHolder;
import com.ss.android.ugc.aweme.discover.model.PopularRecommendConfig;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.flowfeed.utils.i;
import com.ss.android.ugc.aweme.kiwi.ui.QUIManager;
import com.ss.android.ugc.aweme.search.model.SearchResultParam;
import java.lang.ref.WeakReference;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.AFLambdaS319S0000000_21;
import kotlin.jvm.internal.ALambdaS546S0200000_21;
import kotlin.jvm.internal.ALambdaS69S0001000_21;
import kotlin.jvm.internal.ALambdaS852S0100000_21;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public class VisualSearchBaseStaggerQuickViewHolder extends AbsSearchStaggerViewHolder implements InterfaceC886080Yih, InterfaceC867500Xtp, ByteXGenericLifecycleObserver {
    public final Fragment h;
    public final View i;
    public final InterfaceC872300Y3t j;
    public final C0Y11 k;
    public final SearchRecomWordModel l;

    /* renamed from: m, reason: collision with root package name */
    public final InterfaceC872790Y5q f12201m;
    public final String n;
    public final String o;
    public Aweme p;
    public SearchResultParam q;
    public final Set<QUIManager> r;
    public final Lazy s;

    /* renamed from: t, reason: collision with root package name */
    public final Lazy f12202t;

    @Override // X.InterfaceC886080Yih
    public final PopularRecommendConfig LJJJJZ() {
        return null;
    }

    @Override // X.InterfaceC886080Yih
    public final C877220YMr LJJJLZIJ() {
        return null;
    }

    @Override // X.InterfaceC886080Yih
    public final boolean LJJLIIJ() {
        return false;
    }

    @Override // X.InterfaceC886250Yiy
    public final void LLLIIL() {
    }

    @Override // X.InterfaceC886080Yih
    public final String getAlaSrc() {
        return null;
    }

    @Override // X.InterfaceC886250Yiy
    public final Aweme getAwemeInfo() {
        return null;
    }

    @Override // X.InterfaceC886080Yih
    public final String getCardIdInOut() {
        return null;
    }

    @Override // X.InterfaceC886080Yih
    public final Integer getDocType() {
        return null;
    }

    @Override // X.InterfaceC867500Xtp
    public final void h1() {
    }

    public void j2(SearchCardStaggerModel qModel) {
        Intrinsics.checkNotNullParameter(qModel, "qModel");
    }

    public void l2() {
    }

    public void m2() {
    }

    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_DESTROY) {
            onFragmentDestory();
        }
    }

    @Override // X.InterfaceC886250Yiy
    public final SearchResultParam LJJ() {
        return this.q;
    }

    @Override // X.InterfaceC886080Yih
    public final Aweme getAweme() {
        return this.p;
    }

    @Override // X.InterfaceC886250Yiy
    public final boolean isAttached() {
        return this.c;
    }

    @Override // X.InterfaceC886250Yiy
    public final int LJIIZILJ() {
        return getLayoutPosition();
    }

    @Override // X.InterfaceC886080Yih
    public final int LLLLLL() {
        return getLayoutPosition();
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class BtmArea {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ BtmArea[] $VALUES;
        public static final BtmArea AVATAR;
        public static final BtmArea CARD;
        public static final BtmArea DIGG;

        public static EnumEntries<BtmArea> getEntries() {
            return $ENTRIES;
        }

        public static BtmArea[] values() {
            return (BtmArea[]) $VALUES.clone();
        }

        static {
            BtmArea btmArea = new BtmArea("CARD", 0);
            CARD = btmArea;
            BtmArea btmArea2 = new BtmArea("AVATAR", 1);
            AVATAR = btmArea2;
            BtmArea btmArea3 = new BtmArea("DIGG", 2);
            DIGG = btmArea3;
            BtmArea[] btmAreaArr = {btmArea, btmArea2, btmArea3};
            $VALUES = btmAreaArr;
            $ENTRIES = EnumEntriesKt.enumEntries(btmAreaArr);
        }

        public static BtmArea valueOf(String str) {
            return (BtmArea) Enum.valueOf(BtmArea.class, str);
        }

        public BtmArea(String str, int i) {
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public final void onFragmentDestory() {
        m2();
        this.r.clear();
        this.h.getLifecycle().removeObserver(this);
    }

    @Override // com.ss.android.ugc.aweme.discover.mixfeed.viewholder.stagger.viewholder.AbsSearchStaggerViewHolder, android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View v) {
        String aid;
        Intrinsics.checkNotNullParameter(v, "v");
        super.onViewAttachedToWindow(v);
        Aweme aweme = this.p;
        if (aweme != null && (aid = aweme.getAid()) != null) {
            C878160YQh.LIZ.getClass();
            C878160YQh.LJJJJ.put(aid, new WeakReference<>(LJJJIL()));
        }
    }

    public static String k2(Aweme aweme, BtmArea btmArea) {
        Intrinsics.checkNotNullParameter(btmArea, "btmArea");
        if (C21629519e6.LJJLJ(aweme)) {
            if (C869850Xxc.LIZ[btmArea.ordinal()] == 1) {
                return "c893949.d0";
            }
            return "";
        }
        if (aweme != null && i.LIZ(aweme)) {
            int i = C869850Xxc.LIZ[btmArea.ordinal()];
            if (i != 1) {
                if (i != 2) {
                    if (i == 3) {
                        return "c524280.d76914";
                    }
                    throw new NoWhenBranchMatchedException();
                }
                return "c524280.d97984";
            }
            return "c524280.d0";
        }
        int i2 = C869850Xxc.LIZ[btmArea.ordinal()];
        if (i2 != 1) {
            if (i2 != 2) {
                if (i2 == 3) {
                    return "c04001.d467500";
                }
                throw new NoWhenBranchMatchedException();
            }
            return "c04001.d758424";
        }
        return "c04001.d0";
    }

    public final void i2(Aweme aweme, InterfaceC868510XvS interfaceC868510XvS, SearchResultParam searchResultParam, int i) {
        C1074360dxH c1074360dxH;
        C872640Y5b c872640Y5b;
        String aid;
        Aweme aweme2 = this.p;
        if (aweme2 != null && (aid = aweme2.getAid()) != null) {
            C878160YQh.LIZ.getClass();
            C878160YQh.LJJJJ.put(aid, new WeakReference<>(LJJJIL()));
        }
        this.p = aweme;
        this.q = null;
        if ((interfaceC868510XvS instanceof C872640Y5b) && (c872640Y5b = (C872640Y5b) interfaceC868510XvS) != null) {
            c872640Y5b.d = new ALambdaS852S0100000_21(this, 1026);
        }
        InterfaceC872790Y5q interfaceC872790Y5q = this.f12201m;
        if ((interfaceC872790Y5q instanceof C1074360dxH) && (c1074360dxH = (C1074360dxH) interfaceC872790Y5q) != null) {
            c1074360dxH.g = new ALambdaS852S0100000_21(this, 1027);
        }
        ALambdaS69S0001000_21 aLambdaS69S0001000_21 = new ALambdaS69S0001000_21(i, 3);
        SearchCardStaggerModel searchCardStaggerModel = (SearchCardStaggerModel) this.s.getValue();
        searchCardStaggerModel.LJI(aweme);
        searchCardStaggerModel.C1 = interfaceC868510XvS;
        searchCardStaggerModel.f9458X = null;
        searchCardStaggerModel.f9459Y = aLambdaS69S0001000_21;
        searchCardStaggerModel.LJII(LJJJIL());
        searchCardStaggerModel.H0 = this.j;
        searchCardStaggerModel.L0 = this.k;
        searchCardStaggerModel.P0 = this.l;
        searchCardStaggerModel.b1 = this.f12201m;
        C10K4.LIZ(100);
        searchCardStaggerModel.H1 = this.n;
        searchCardStaggerModel.P1 = this.o;
        searchCardStaggerModel.L1 = new ALambdaS546S0200000_21(this, aweme, 92);
        j2((SearchCardStaggerModel) this.s.getValue());
        this.h.getLifecycle().addObserver(this);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VisualSearchBaseStaggerQuickViewHolder(C08LN mItemView, Fragment fragment, C1074360dxH c1074360dxH, C871010XzU c871010XzU, String mEventType, String str) {
        super(mItemView);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(mItemView, "mItemView");
        Intrinsics.checkNotNullParameter(mEventType, "mEventType");
        this.h = fragment;
        this.i = mItemView;
        this.j = null;
        this.k = c871010XzU;
        this.l = null;
        this.f12201m = c1074360dxH;
        this.n = mEventType;
        this.o = str;
        C867380Xtd.LIZ(fragment);
        this.r = new LinkedHashSet();
        this.s = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 1028));
        this.f12202t = LazyKt__LazyJVMKt.lazy(AFLambdaS319S0000000_21.get$arr$(564));
        l2();
    }
}
