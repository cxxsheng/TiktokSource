package com.ss.android.ugc.aweme.live.multitab;

import X.C04ZS;
import X.C2284211EMe;
import X.C509870JsM;
import X.C913410Zlg;
import X.C915890Zpg;
import X.C926750a7C;
import X.C926930a7U;
import X.C926940a7V;
import android.widget.FrameLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.adapter.FragmentStateAdapter;
import androidx.viewpager2.widget.ViewPager2;
import com.bytedance.android.livesdkapi.feed.tabviewmodel.LiveInnerMultiTabConfig;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.live.multitab.LiveRoomPagerAdapter;
import com.ss.android.ugc.aweme.live.multitab.MultiTabPageFragment;
import io.reactivex.disposables.Disposable;
import java.lang.ref.WeakReference;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS320S0000000_22;
import kotlin.jvm.internal.ALambdaS851S0100000_20;
import kotlin.jvm.internal.ALambdaS906S0100000_22;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* loaded from: classes16.dex */
public final class LiveRoomPagerAdapter extends FragmentStateAdapter {
    public final FragmentActivity a;
    public ViewPager2 b;
    public final MultiTabGuideUtils c;
    public final C926940a7V d;
    public final C926930a7U e;
    public final Lazy f;
    public final Lazy g;
    public int h;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        List list = (List) this.g.getValue();
        if (list != null) {
            return list.size();
        }
        return 0;
    }

    @Override // androidx.viewpager2.adapter.FragmentStateAdapter
    public final boolean containsItem(long j) {
        return super.containsItem(j);
    }

    @Override // androidx.viewpager2.adapter.FragmentStateAdapter, androidx.recyclerview.widget.RecyclerView.Adapter
    public final long getItemId(int i) {
        return super.getItemId(i);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemViewType(int i) {
        return super.getItemViewType(i);
    }

    @Override // androidx.viewpager2.adapter.FragmentStateAdapter, androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onDetachedFromRecyclerView(RecyclerView recyclerView) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onDetachedFromRecyclerView(recyclerView);
        this.b = null;
        MultiTabGuideUtils multiTabGuideUtils = this.c;
        Disposable disposable = multiTabGuideUtils.LJI;
        if (disposable != null) {
            disposable.dispose();
        }
        multiTabGuideUtils.LJI = null;
        multiTabGuideUtils.LJII = null;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v3, types: [X.0a7U] */
    public LiveRoomPagerAdapter(FragmentActivity activity) {
        super(activity);
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.a = activity;
        this.c = new MultiTabGuideUtils(activity, this);
        this.d = new C926940a7V(this);
        this.e = new ViewPager2.OnPageChangeCallback() { // from class: X.0a7U
            @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
            public final void onPageScrollStateChanged(int i) {
                LiveRoomPagerAdapter liveRoomPagerAdapter = this.a;
                C926940a7V c926940a7V = liveRoomPagerAdapter.d;
                int i2 = liveRoomPagerAdapter.h;
                c926940a7V.getClass();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onPageScrollStateChanged, currentPos(");
                sb.append(i2);
                sb.append("), currentScrollState(");
                sb.append(c926940a7V.d);
                sb.append("), newScrollState(");
                sb.append(i);
                sb.append(')');
                c926940a7V.LIZIZ(c926940a7V.c, StringBuilderCache.release(sb));
                int i3 = c926940a7V.d;
                if (i3 == 0 && i == 1) {
                    c926940a7V.e = true;
                } else if (i3 == 1) {
                    if (i == 2) {
                        c926940a7V.e = false;
                        c926940a7V.h = false;
                    }
                } else if (i3 == 2) {
                    if (i == 0) {
                        c926940a7V.e = false;
                        c926940a7V.h = false;
                    }
                } else if (i3 == 0 && i == 2) {
                    c926940a7V.e = false;
                    c926940a7V.h = false;
                }
                c926940a7V.d = i;
            }

            @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
            public final void onPageSelected(int i) throws JSONException {
                MultiTabPageFragment multiTabPageFragment;
                MultiTabPageFragment multiTabPageFragment2;
                MultiTabPageFragment multiTabPageFragment3;
                C926940a7V c926940a7V = this.a.d;
                WeakReference<MultiTabPageFragment> weakReference = c926940a7V.b.get(c926940a7V.a.LLLLIL(i));
                if (weakReference != null) {
                    multiTabPageFragment = weakReference.get();
                } else {
                    multiTabPageFragment = null;
                }
                WeakReference<MultiTabPageFragment> weakReference2 = c926940a7V.b.get(c926940a7V.a.LLLLIL(i - 1));
                if (weakReference2 != null && (multiTabPageFragment3 = weakReference2.get()) != null) {
                    multiTabPageFragment3.FV();
                }
                WeakReference<MultiTabPageFragment> weakReference3 = c926940a7V.b.get(c926940a7V.a.LLLLIL(i + 1));
                if (weakReference3 != null && (multiTabPageFragment2 = weakReference3.get()) != null) {
                    multiTabPageFragment2.FV();
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onPageSelected, pos(");
                sb.append(i);
                sb.append(')');
                c926940a7V.LIZIZ(multiTabPageFragment, StringBuilderCache.release(sb));
                if (!c926940a7V.h && !Intrinsics.areEqual(multiTabPageFragment, c926940a7V.c)) {
                    c926940a7V.h = true;
                    if (multiTabPageFragment != null) {
                        multiTabPageFragment.zV(true);
                    }
                }
                c926940a7V.LIZJ(multiTabPageFragment);
                this.a.h = i;
            }

            @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
            public final void onPageScrolled(int i, float f, int i2) throws JSONException {
                float f2;
                MultiTabPageFragment multiTabPageFragment;
                MultiTabPageFragment multiTabPageFragment2;
                InterfaceC926770a7E interfaceC926770a7E;
                C926940a7V c926940a7V = this.a.d;
                c926940a7V.getClass();
                boolean z = false;
                if (f != 0.0f && i2 != 0) {
                    if (c926940a7V.e) {
                        LiveRoomPagerAdapter liveRoomPagerAdapter = c926940a7V.a;
                        int i3 = liveRoomPagerAdapter.h;
                        if (i == i3) {
                            int i4 = i + 1;
                            if (i4 < liveRoomPagerAdapter.getItemCount() && i4 >= 1) {
                                c926940a7V.f = true;
                                c926940a7V.i = i4;
                                f2 = f;
                            } else {
                                return;
                            }
                        } else {
                            if (i != i3 - 1 || i < 0 || i >= liveRoomPagerAdapter.getItemCount()) {
                                return;
                            }
                            c926940a7V.f = false;
                            c926940a7V.i = i;
                            f2 = 1 - f;
                        }
                        int i5 = c926940a7V.i;
                        int i6 = c926940a7V.j;
                        if (i5 != i6) {
                            c926940a7V.LIZ(i6, false);
                            int i7 = c926940a7V.i;
                            c926940a7V.j = i7;
                            WeakReference<MultiTabPageFragment> weakReference = c926940a7V.b.get(c926940a7V.a.LLLLIL(i7));
                            if (weakReference != null && (multiTabPageFragment2 = weakReference.get()) != null) {
                                C913410Zlg.LIZ(multiTabPageFragment2, "MultiTabPageFragment", "onStartDragging", "");
                                C926750a7C c926750a7C = multiTabPageFragment2.k;
                                if (c926750a7C != null && c926750a7C.LIZ() && (interfaceC926770a7E = c926750a7C.o) != null) {
                                    interfaceC926770a7E.LIZLLL(new ALambdaS906S0100000_22(c926750a7C, 604));
                                }
                                multiTabPageFragment2.AV(true);
                            }
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("onStartDragging(), currentPosition(");
                            sb.append(c926940a7V.a.h);
                            sb.append("), targetPosition(");
                            sb.append(i7);
                            sb.append(')');
                            c926940a7V.LIZIZ(c926940a7V.c, StringBuilderCache.release(sb));
                        }
                        WeakReference<MultiTabPageFragment> weakReference2 = c926940a7V.b.get(c926940a7V.a.LLLLIL(c926940a7V.i));
                        if (weakReference2 != null && (multiTabPageFragment = weakReference2.get()) != null) {
                            multiTabPageFragment.AV(true);
                            if (!Intrinsics.areEqual(multiTabPageFragment.xV().a.getValue(), Boolean.TRUE)) {
                                float f3 = multiTabPageFragment.n * f2;
                                FrameLayout frameLayout = multiTabPageFragment.j;
                                if (frameLayout != null) {
                                    frameLayout.setTranslationY(f3);
                                }
                            }
                        }
                    } else {
                        if (!c926940a7V.f ? f < c926940a7V.g : f > c926940a7V.g) {
                            z = true;
                        }
                        if (!c926940a7V.h) {
                            c926940a7V.h = true;
                            c926940a7V.j = -1;
                            c926940a7V.LIZ(c926940a7V.i, z);
                        }
                    }
                    c926940a7V.g = f;
                }
            }
        };
        this.f = LazyKt__LazyJVMKt.lazy(new ALambdaS851S0100000_20(this, 485));
        this.g = LazyKt__LazyJVMKt.lazy(AFLambdaS320S0000000_22.get$arr$(935));
    }

    public final String LLLLIL(int i) {
        List list;
        List list2;
        C2284211EMe c2284211EMe;
        String strLJIIIIZZ;
        if (i < 0 || (list = (List) this.g.getValue()) == null || i >= list.size() || (list2 = (List) this.g.getValue()) == null || (c2284211EMe = (C2284211EMe) list2.get(i)) == null || (strLJIIIIZZ = c2284211EMe.LJIIIIZZ()) == null) {
            return "";
        }
        return strLJIIIIZZ;
    }

    public final void LLLLJI(boolean z) throws JSONException {
        MultiTabPageFragment multiTabPageFragment = this.d.c;
        if (multiTabPageFragment != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("isDisable(");
            sb.append(z);
            sb.append(')');
            C913410Zlg.LIZ(multiTabPageFragment, "MultiTabPageFragment", "setTouchInterceptorDisable", StringBuilderCache.release(sb));
            C926750a7C c926750a7C = multiTabPageFragment.k;
            if (c926750a7C != null) {
                c926750a7C.setTouchInterceptorDisable(z);
            }
        }
    }

    @Override // androidx.viewpager2.adapter.FragmentStateAdapter, androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onAttachedToRecyclerView(RecyclerView recyclerView) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onAttachedToRecyclerView(recyclerView);
        this.c.LJII = recyclerView;
        this.b = (ViewPager2) C915890Zpg.LIZJ(recyclerView);
        LiveInnerMultiTabConfig.LJIIIIZZ.getClass();
        if (!LiveInnerMultiTabConfig.Companion.LIZJ()) {
            ((C04ZS) this.f.getValue()).a.observe(this.a, new C509870JsM(new ALambdaS906S0100000_22(this, 603)));
        }
    }

    @Override // androidx.viewpager2.adapter.FragmentStateAdapter
    public final Fragment createFragment(int i) {
        C2284211EMe c2284211EMe;
        List list;
        String tabName = LLLLIL(i);
        MultiTabPageFragment multiTabPageFragment = new MultiTabPageFragment(i);
        multiTabPageFragment.f = this.b;
        if (i >= 0 && i <= getItemCount() && (list = (List) this.g.getValue()) != null) {
            c2284211EMe = (C2284211EMe) list.get(i);
        } else {
            c2284211EMe = null;
        }
        multiTabPageFragment.g = c2284211EMe;
        multiTabPageFragment.e = i;
        C926940a7V c926940a7V = this.d;
        c926940a7V.getClass();
        Intrinsics.checkNotNullParameter(tabName, "tabName");
        multiTabPageFragment.getLifecycle().addObserver(c926940a7V);
        c926940a7V.b.put(tabName, new WeakReference<>(multiTabPageFragment));
        StringBuilder sb = StringBuilderCache.get();
        sb.append("addFragment,total($");
        sb.append(c926940a7V.b.size());
        sb.append(')');
        c926940a7V.LIZIZ(multiTabPageFragment, StringBuilderCache.release(sb));
        return multiTabPageFragment;
    }
}
