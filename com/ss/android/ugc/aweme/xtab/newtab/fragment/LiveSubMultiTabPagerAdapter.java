package com.ss.android.ugc.aweme.xtab.newtab.fragment;

import X.C0APH;
import X.C283770AxY;
import X.C932210aG0;
import X.C932220aG1;
import X.C932530aGW;
import X.C933190aHa;
import X.C933920aIl;
import X.InterfaceC931920aFX;
import android.os.Bundle;
import android.util.SparseArray;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.lego.lazy.LazyFragmentPagerAdapter;
import com.ss.android.ugc.aweme.xtab.newtab.data.LiveSubMultiTabFeedFragmentPanel;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS302S0000000_6;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final class LiveSubMultiTabPagerAdapter extends LazyFragmentPagerAdapter {
    public final InterfaceC931920aFX a;
    public int b;
    public C933190aHa c;
    public final boolean d;
    public final List<C0APH> e;
    public int[] f;
    public final SparseArray<String> g;
    public final Lazy h;

    public final C283770AxY LJJIFFI() {
        return (C283770AxY) this.h.getValue();
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public final int getCount() {
        return ((ArrayList) this.e).size();
    }

    public final LiveSubMultiTabFeedFragment LJJ(int i) {
        return LJJIFFI().a.get(i);
    }

    public final int LJJII(int i) {
        if (i >= 0 && i < ((ArrayList) this.e).size()) {
            return ((C0APH) ((ArrayList) this.e).get(i)).LIZ;
        }
        return -1;
    }

    @Override // com.ss.android.ugc.aweme.lego.lazy.LazyFragmentPagerAdapter
    public final long getItemId(int i) {
        if (i >= 0 && i < ((ArrayList) this.e).size()) {
            return this.f[i];
        }
        return -1L;
    }

    public final String LJJI(int i) {
        if (i >= 0 && i < ((ArrayList) this.e).size()) {
            C0APH c0aph = (C0APH) ((ArrayList) this.e).get(i);
            C933920aIl.LIZ.getClass();
            return C933920aIl.LJ(c0aph);
        }
        return "unknown";
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public final int getItemPosition(Object fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        if (this.d && (fragment instanceof LiveSubMultiTabFeedFragment)) {
            C283770AxY c283770AxYLJJIFFI = LJJIFFI();
            c283770AxYLJJIFFI.getClass();
            int iIndexOfValue = c283770AxYLJJIFFI.a.indexOfValue(fragment);
            if (iIndexOfValue >= 0 && iIndexOfValue < ((ArrayList) this.e).size()) {
                int i = ((C0APH) ((ArrayList) this.e).get(iIndexOfValue)).LIZ;
                String str = C932210aG0.LIZ;
                if (i == C932210aG0.LJIIIZ.LIZ) {
                    return iIndexOfValue;
                }
                return -2;
            }
            return -2;
        }
        return -2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LiveSubMultiTabPagerAdapter(InterfaceC931920aFX channelContext) {
        super(channelContext.LIZIZ().getChildFragmentManager());
        Intrinsics.checkNotNullParameter(channelContext, "channelContext");
        this.a = channelContext;
        this.d = true;
        ArrayList arrayList = new ArrayList();
        C0APH c0aph = new C0APH();
        C932220aG1 c932220aG1 = C932210aG0.LJIIIZ;
        c0aph.LIZ = c932220aG1.LIZ;
        c0aph.LIZJ = c932220aG1.LIZIZ;
        c0aph.LJFF = c932220aG1.LIZJ;
        c0aph.LJIILIIL = true;
        arrayList.add(0, c0aph);
        this.e = arrayList;
        String str = C932210aG0.LIZ;
        this.f = new int[]{C932210aG0.LJIIIZ.LIZ};
        this.g = new SparseArray<>();
        this.h = LazyKt__LazyJVMKt.lazy(AFLambdaS302S0000000_6.get$arr$(362));
    }

    public static String LJJIIJ(List list) {
        Iterator it = list.iterator();
        String strRelease = "[";
        while (it.hasNext()) {
            C0APH c0aph = (C0APH) it.next();
            StringBuilder sb = StringBuilderCache.get();
            sb.append(strRelease);
            C933920aIl.LIZ.getClass();
            sb.append(C933920aIl.LJ(c0aph));
            sb.append(", ");
            strRelease = StringBuilderCache.release(sb);
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(strRelease);
        sb2.append("], ");
        sb2.append(list.size());
        return StringBuilderCache.release(sb2);
    }

    @Override // com.ss.android.ugc.aweme.lego.lazy.LazyFragmentPagerAdapter, com.ss.android.ugc.aweme.lego.lazy.LazyPagerAdapter
    public final /* bridge */ /* synthetic */ Fragment addLazyItem(ViewGroup viewGroup, int i) {
        return addLazyItem(viewGroup, i);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.ss.android.ugc.aweme.lego.lazy.LazyFragmentPagerAdapter, com.ss.android.ugc.aweme.lego.lazy.LazyPagerAdapter
    public final Fragment addLazyItem(ViewGroup viewGroup, int i) {
        Fragment fragmentAddLazyItem = super.addLazyItem(viewGroup, i);
        String tag = fragmentAddLazyItem.getTag();
        if (tag != null) {
            this.g.put(this.f[i], tag);
        }
        return fragmentAddLazyItem;
    }

    public final void LJJIII(List<? extends C0APH> list, boolean z) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("old: ");
        sb.append(LJJIIJ(this.e));
        sb.append(", new:");
        sb.append(LJJIIJ(list));
        C932530aGW.LJ("LiveSubMultiTabPagerAdapter", StringBuilderCache.release(sb));
        ((ArrayList) this.e).clear();
        ((ArrayList) this.e).addAll(list);
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(Integer.valueOf(((C0APH) it.next()).LIZ));
        }
        this.f = CollectionsKt___CollectionsKt.toIntArray(arrayList);
        if (z) {
            notifyDataSetChanged();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.lego.lazy.LazyFragmentPagerAdapter, androidx.viewpager.widget.PagerAdapter
    public final Object instantiateItem(ViewGroup container, int i) {
        Intrinsics.checkNotNullParameter(container, "container");
        Object objInstantiateItem = super.instantiateItem(container, i);
        Intrinsics.checkNotNull(objInstantiateItem, "null cannot be cast to non-null type com.ss.android.ugc.aweme.xtab.newtab.fragment.LiveSubMultiTabFeedFragment");
        Fragment fragment = (Fragment) objInstantiateItem;
        C283770AxY c283770AxYLJJIFFI = LJJIFFI();
        String uniqueLabel = LJJI(i);
        c283770AxYLJJIFFI.getClass();
        Intrinsics.checkNotNullParameter(uniqueLabel, "uniqueLabel");
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        fragment.getLifecycle().addObserver(c283770AxYLJJIFFI);
        c283770AxYLJJIFFI.a.put(i, fragment);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("addFragment called, total:");
        sb.append(c283770AxYLJJIFFI.a.size());
        sb.append(", key:");
        sb.append(uniqueLabel);
        sb.append(", ");
        sb.append(fragment);
        sb.append(", position:");
        sb.append(i);
        C932530aGW.LIZ("LiveSubMultiTabPageStateManager", StringBuilderCache.release(sb));
        String tag = fragment.getTag();
        if (tag != null) {
            this.g.put(this.f[i], tag);
        }
        Intrinsics.checkNotNullExpressionValue(objInstantiateItem, "apply(...)");
        return objInstantiateItem;
    }

    @Override // com.ss.android.ugc.aweme.lego.lazy.LazyPagerAdapter
    public final Fragment getItem(ViewGroup viewGroup, int i) {
        boolean z;
        C0APH c0aph;
        C0APH c0aph2;
        LiveSubMultiTabFeedFragment liveSubMultiTabFeedFragment = new LiveSubMultiTabFeedFragment();
        liveSubMultiTabFeedFragment.setArguments(new Bundle());
        if (i >= 0 && i < ((ArrayList) this.e).size()) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            c0aph = (C0APH) ((ArrayList) this.e).get(i);
        } else {
            c0aph = null;
        }
        liveSubMultiTabFeedFragment.w = c0aph;
        liveSubMultiTabFeedFragment.SV().x2 = liveSubMultiTabFeedFragment.w;
        InterfaceC931920aFX feedChannelContext = this.a;
        Intrinsics.checkNotNullParameter(feedChannelContext, "feedChannelContext");
        LiveSubMultiTabFeedFragmentPanel liveSubMultiTabFeedFragmentPanelSV = liveSubMultiTabFeedFragment.SV();
        liveSubMultiTabFeedFragmentPanelSV.getClass();
        liveSubMultiTabFeedFragmentPanelSV.v2 = feedChannelContext;
        liveSubMultiTabFeedFragment.D = feedChannelContext;
        int iLJJII = LJJII(i);
        C933190aHa c933190aHa = this.c;
        if (c933190aHa != null && (c0aph2 = c933190aHa.LIZJ) != null && iLJJII == c0aph2.LIZ) {
            liveSubMultiTabFeedFragment.SV().y2 = true;
            C933190aHa c933190aHa2 = this.c;
            liveSubMultiTabFeedFragment.SV().getClass();
            liveSubMultiTabFeedFragment.x = true;
            liveSubMultiTabFeedFragment.YV(c933190aHa2);
            this.c = null;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getItem fragment:");
        sb.append(liveSubMultiTabFeedFragment);
        sb.append(", id:");
        sb.append(liveSubMultiTabFeedFragment.TV());
        C932530aGW.LJ("LiveSubMultiTabPagerAdapter", StringBuilderCache.release(sb));
        return liveSubMultiTabFeedFragment;
    }

    @Override // com.ss.android.ugc.aweme.lego.lazy.LazyFragmentPagerAdapter, androidx.viewpager.widget.PagerAdapter
    public final void destroyItem(ViewGroup container, int i, Object item) {
        Fragment fragmentFindFragmentByTag;
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(item, "item");
        String strMakeFragmentName = LazyFragmentPagerAdapter.makeFragmentName(container.getId(), getItemId(i));
        FragmentManager fragmentManager = this.mFragmentManager;
        if (fragmentManager != null) {
            fragmentFindFragmentByTag = fragmentManager.findFragmentByTag(strMakeFragmentName);
        } else {
            fragmentFindFragmentByTag = null;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("destroyItem fragment:");
        sb.append(fragmentFindFragmentByTag);
        sb.append(", id:");
        sb.append(strMakeFragmentName);
        sb.append("， item:");
        sb.append(item);
        C932530aGW.LJ("LiveSubMultiTabPagerAdapter", StringBuilderCache.release(sb));
        if ((item instanceof LiveSubMultiTabFeedFragment) && fragmentFindFragmentByTag == null) {
            LJJIFFI().LIZ(i, LJJI(i));
        }
    }
}
