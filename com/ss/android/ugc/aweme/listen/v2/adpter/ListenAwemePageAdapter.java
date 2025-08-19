package com.ss.android.ugc.aweme.listen.v2.adpter;

import X.C1360760lPD;
import X.C20140813kZ;
import X.C509770JsC;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.OnLifecycleEvent;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.DiffUtil;
import androidx.viewpager2.adapter.FragmentStateAdapter;
import androidx.viewpager2.widget.ViewPager2;
import com.bytedance.crash.Ensure;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.utils.MusicCardExtKt;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalLow;
import com.ss.android.ugc.aweme.listen.datasource.ListenFeedCompilationItem;
import com.ss.android.ugc.aweme.listen.v2.experiment.LACompilationExperimentKt;
import com.ss.android.ugc.aweme.listen.v2.view.ListenAwemeCompilationPageFragment;
import com.ss.android.ugc.aweme.listen.v2.view.ListenAwemeMusicCardPageFragment;
import com.ss.android.ugc.aweme.listen.v2.view.ListenAwemePageFragment;
import com.ss.android.ugc.aweme.listen.v2.viewmodel.ListenAwemeFragmentVM;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS857S0100000_26;
import kotlin.jvm.internal.ALambdaS924S0100000_40;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes36.dex */
public final class ListenAwemePageAdapter extends FragmentStateAdapter implements ByteXGenericLifecycleObserver {
    public final ViewPager2 a;
    public final HashSet<ListenAwemePageFragment> b;
    public List<? extends C20140813kZ> c;
    public List<? extends C20140813kZ> d;
    public final Lazy e;
    public boolean f;
    public final C1360760lPD g;

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_DESTROY) {
            onPageFragmentDestroy(lifecycleOwner);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return this.d.size();
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public final void onPageFragmentDestroy(LifecycleOwner owner) {
        Fragment fragment;
        Intrinsics.checkNotNullParameter(owner, "owner");
        if ((owner instanceof ListenAwemePageFragment) && (fragment = (Fragment) owner) != null) {
            this.b.remove(fragment);
            fragment.getLifecycle().removeObserver(this);
        }
    }

    public final ListenAwemePageFragment LLLLIL(C20140813kZ item) {
        ListenAwemePageFragment next;
        Intrinsics.checkNotNullParameter(item, "item");
        Iterator<ListenAwemePageFragment> it = this.b.iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (Intrinsics.areEqual(next.c, item)) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        return next;
    }

    @Override // androidx.viewpager2.adapter.FragmentStateAdapter
    public final boolean containsItem(long j) {
        Iterator<T> it = this.d.iterator();
        while (it.hasNext()) {
            if (((((C20140813kZ) it.next()) instanceof ListenFeedCompilationItem) && ((ListenFeedCompilationItem) r4).f10978m.getMixId().hashCode() == j) || r4.getAweme().hashCode() == j) {
                return true;
            }
        }
        return false;
    }

    @Override // androidx.viewpager2.adapter.FragmentStateAdapter, androidx.recyclerview.widget.RecyclerView.Adapter
    public final long getItemId(int i) {
        int iHashCode;
        C20140813kZ c20140813kZ = (C20140813kZ) CollectionsKt___CollectionsKt.getOrNull(this.d, i);
        if (c20140813kZ instanceof ListenFeedCompilationItem) {
            iHashCode = ((ListenFeedCompilationItem) c20140813kZ).f10978m.getMixId().hashCode();
        } else if (c20140813kZ != null) {
            String aid = c20140813kZ.getAweme().getAid();
            if (aid != null) {
                iHashCode = aid.hashCode();
            } else {
                iHashCode = 0;
            }
        } else {
            return 0L;
        }
        return iHashCode;
    }

    @Override // androidx.viewpager2.adapter.FragmentStateAdapter
    public final Fragment createFragment(int i) {
        ListenAwemePageFragment listenAwemePageFragment;
        Aweme aweme;
        C20140813kZ c20140813kZ = (C20140813kZ) CollectionsKt___CollectionsKt.getOrNull(this.d, i);
        if (LACompilationExperimentKt.LIZ() && (c20140813kZ instanceof ListenFeedCompilationItem)) {
            listenAwemePageFragment = new ListenAwemeCompilationPageFragment();
        } else if (c20140813kZ != null && (aweme = c20140813kZ.getAweme()) != null && MusicCardExtKt.LIZIZ(aweme)) {
            listenAwemePageFragment = new ListenAwemeMusicCardPageFragment();
        } else {
            listenAwemePageFragment = new ListenAwemePageFragment();
        }
        listenAwemePageFragment.c = c20140813kZ;
        if (c20140813kZ == null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("data is null, position: ");
            sb.append(i);
            sb.append(", list size: ");
            sb.append(this.d.size());
            sb.append(", old size: ");
            sb.append(this.c.size());
            String strRelease = StringBuilderCache.release(sb);
            CrashlyticsWrapper.log("ListenAwemePageAdapter", strRelease);
            Ensure.ensureNotReachHere(strRelease);
        }
        this.b.add(listenAwemePageFragment);
        listenAwemePageFragment.getLifecycle().addObserver(this);
        return listenAwemePageFragment;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v6, types: [X.0lPD] */
    public ListenAwemePageAdapter(Fragment fragment, ViewPager2 viewPager) {
        super(fragment);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(viewPager, "viewPager");
        this.a = viewPager;
        this.b = new HashSet<>();
        this.c = CollectionsKt__CollectionsKt.emptyList();
        this.d = CollectionsKt__CollectionsKt.emptyList();
        Lazy lazy = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(fragment, 354));
        this.e = lazy;
        this.g = new DiffUtil.Callback() { // from class: X.0lPD
            @Override // androidx.recyclerview.widget.DiffUtil.Callback
            public final boolean areContentsTheSame(int i, int i2) {
                return true;
            }

            @Override // androidx.recyclerview.widget.DiffUtil.Callback
            public final int getNewListSize() {
                return this.a.d.size();
            }

            @Override // androidx.recyclerview.widget.DiffUtil.Callback
            public final int getOldListSize() {
                return this.a.c.size();
            }

            @Override // androidx.recyclerview.widget.DiffUtil.Callback
            public final boolean areItemsTheSame(int i, int i2) {
                C20140813kZ c20140813kZ = (C20140813kZ) CollectionsKt___CollectionsKt.getOrNull(this.a.d, i2);
                C20140813kZ c20140813kZ2 = (C20140813kZ) CollectionsKt___CollectionsKt.getOrNull(this.a.c, i);
                if (c20140813kZ != null && c20140813kZ2 != null) {
                    String aid = c20140813kZ.getAweme().getAid();
                    String aid2 = c20140813kZ2.getAweme().getAid();
                    if (aid2 == null) {
                        aid2 = "";
                    }
                    return Intrinsics.areEqual(aid, aid2);
                }
                return false;
            }
        };
        ((ListenAwemeFragmentVM) lazy.getValue()).c.ol1().observe(fragment, new C509770JsC(new ALambdaS924S0100000_40(this, BalanceExecutionNormalLow.ID)));
        viewPager.registerOnPageChangeCallback(new ViewPager2.OnPageChangeCallback() { // from class: X.0lGe
            @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
            public final void onPageSelected(int i) {
                Aweme aweme;
                C20140813kZ c20140813kZ = (C20140813kZ) CollectionsKt___CollectionsKt.getOrNull(this.a.d, i);
                if (c20140813kZ == null) {
                    return;
                }
                Iterator<ListenAwemePageFragment> it = this.a.b.iterator();
                MutableLiveData<Boolean> mutableLiveData = null;
                while (it.hasNext()) {
                    ListenAwemePageFragment next = it.next();
                    if (next.isAdded()) {
                        MutableLiveData<Boolean> mutableLiveData2 = ((C1355390lGY) new ViewModelProvider(next).get(C1355390lGY.class)).a;
                        C20140813kZ c20140813kZ2 = next.c;
                        if (c20140813kZ2 != null) {
                            aweme = c20140813kZ2.getAweme();
                        } else {
                            aweme = null;
                        }
                        if (Intrinsics.areEqual(aweme, c20140813kZ.getAweme())) {
                            if (!Intrinsics.areEqual(mutableLiveData2.getValue(), Boolean.TRUE)) {
                                mutableLiveData = mutableLiveData2;
                            }
                        } else if (Intrinsics.areEqual(mutableLiveData2.getValue(), Boolean.TRUE)) {
                            mutableLiveData2.setValue(Boolean.FALSE);
                        }
                    }
                }
                if (mutableLiveData != null) {
                    mutableLiveData.setValue(Boolean.TRUE);
                }
            }
        });
    }
}
