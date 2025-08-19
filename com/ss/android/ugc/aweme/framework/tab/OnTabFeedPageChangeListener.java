package com.ss.android.ugc.aweme.framework.tab;

import X.C01HK;
import X.C1163990gHq;
import X.C1175260ga1;
import X.C1175280ga3;
import X.C880430YZa;
import X.InterfaceC1175270ga2;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.viewpager.widget.ViewPager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.discover.absettings.SearchAmbientRefactorAB;
import com.ss.android.ugc.aweme.framework.ITabFeed;
import com.ss.android.ugc.aweme.helper.ambient.SearchTabStatusViewModel;
import com.ss.android.ugc.aweme.helper.ambient.TabInfo;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS857S0100000_26;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class OnTabFeedPageChangeListener implements ViewPager.OnPageChangeListener {
    public final FragmentActivity a;
    public int b;
    public TabFeedModel c;
    public TabFeedModel d;
    public TabFeedModel e;
    public final Lazy f;
    public final Lazy g;
    public int h;
    public int i;
    public int j;
    public InterfaceC1175270ga2 k;

    public final C880430YZa LIZIZ() {
        return (C880430YZa) this.f.getValue();
    }

    public final TabFeedModel LIZ() {
        FragmentActivity fragmentActivity = this.a;
        if (fragmentActivity == null) {
            return null;
        }
        if (this.j != -1) {
            return C1163990gHq.LIZ(fragmentActivity).Zk1(this.j);
        }
        int i = this.i;
        if (i == 2) {
            return C1163990gHq.LIZ(fragmentActivity).Zk1(this.b - 1);
        }
        if (i != 1) {
            return null;
        }
        return C1163990gHq.LIZ(fragmentActivity).Zk1(this.b + 1);
    }

    public OnTabFeedPageChangeListener(FragmentActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.a = activity;
        this.f = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 294));
        this.g = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 295));
        this.i = -1;
        this.j = -1;
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public final void onPageScrollStateChanged(int i) {
        ((LiveData) ((SearchTabStatusViewModel) this.g.getValue()).e.getValue()).setValue(Integer.valueOf(i));
        if (i == 0) {
            this.i = -1;
            this.h = 0;
            this.j = -1;
        }
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public final void onPageSelected(int i) {
        boolean z;
        boolean z2;
        this.e = null;
        TabFeedModel tabFeedModelZk1 = C1163990gHq.LIZ(this.a).Zk1(i);
        this.d = tabFeedModelZk1;
        if (tabFeedModelZk1 != null) {
            ITabFeed iTabFeedYk1 = C1163990gHq.LIZ(this.a).Yk1(tabFeedModelZk1);
            z = true;
            if (iTabFeedYk1 == null) {
                z2 = true;
            } else {
                z2 = false;
                if (!iTabFeedYk1.mD()) {
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("postion : ");
                sb.append(i);
                sb.append(" , hasAmbient : ");
                sb.append(z);
                sb.append(" , fromFirstLaunch: ");
                sb.append(z2);
                StringBuilderCache.release(sb);
            }
            if (!Intrinsics.areEqual(tabFeedModelZk1.tabType, "goods")) {
                z = false;
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("postion : ");
            sb2.append(i);
            sb2.append(" , hasAmbient : ");
            sb2.append(z);
            sb2.append(" , fromFirstLaunch: ");
            sb2.append(z2);
            StringBuilderCache.release(sb2);
        } else {
            z = false;
            z2 = false;
        }
        ((SearchTabStatusViewModel) this.g.getValue()).c = ((SearchTabStatusViewModel) this.g.getValue()).Zk1().getValue();
        NextLiveData<TabInfo> nextLiveDataZk1 = ((SearchTabStatusViewModel) this.g.getValue()).Zk1();
        TabInfo tabInfo = new TabInfo(i, z, false, false);
        tabInfo.LJFF = z2;
        if (SearchAmbientRefactorAB.LIZ()) {
            tabInfo.LJ = this.d;
        }
        nextLiveDataZk1.setValue(tabInfo);
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public final void onPageScrolled(int i, float f, int i2) {
        int iHashCode;
        int iHashCode2;
        int i3;
        int iHashCode3;
        int iHashCode4;
        int iHashCode5;
        InterfaceC1175270ga2 interfaceC1175270ga2 = this.k;
        Intrinsics.checkNotNull(interfaceC1175270ga2);
        ViewGroup viewGroup = ((C1175260ga1) interfaceC1175270ga2).LIZ.A;
        int iHashCode6 = 0;
        if (viewGroup != null) {
            viewGroup.setEnabled(false);
        }
        ((LiveData) ((SearchTabStatusViewModel) this.g.getValue()).a.getValue()).setValue(new C01HK(i, f, i2));
        C1175280ga3 c1175280ga3 = new C1175280ga3();
        if (i2 == 0 && i == this.b) {
            FragmentActivity fragmentActivity = this.a;
            if (fragmentActivity != null) {
                this.c = C1163990gHq.LIZ(fragmentActivity).Zk1(i);
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("DID_APPEAR currentTabFeedModel { ");
            TabFeedModel tabFeedModel = this.c;
            if (tabFeedModel != null) {
                iHashCode5 = tabFeedModel.hashCode();
            } else {
                iHashCode5 = 0;
            }
            sb.append(iHashCode5);
            sb.append(" }");
            StringBuilderCache.release(sb);
            TabFeedModel tabFeedModel2 = this.c;
            if (tabFeedModel2 != null) {
                MutableLiveData<C1175280ga3> mutableLiveDataYk1 = LIZIZ().Yk1();
                c1175280ga3.LIZ(tabFeedModel2, 3, 0.0f);
                mutableLiveDataYk1.setValue(c1175280ga3);
            }
        }
        if (this.i == -1 && (i3 = this.h) > 0) {
            if (i2 > i3) {
                this.i = 1;
            } else if (i2 < i3) {
                this.i = 2;
            }
            TabFeedModel tabFeedModel3 = this.c;
            if (tabFeedModel3 != null) {
                MutableLiveData<C1175280ga3> mutableLiveDataYk12 = LIZIZ().Yk1();
                c1175280ga3.LIZ(tabFeedModel3, 2, 0.0f);
                mutableLiveDataYk12.setValue(c1175280ga3);
            }
            if (this.e == null) {
                this.e = LIZ();
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("getNextTabFeed() { ");
                TabFeedModel tabFeedModel4 = this.e;
                if (tabFeedModel4 != null) {
                    iHashCode4 = tabFeedModel4.hashCode();
                } else {
                    iHashCode4 = 0;
                }
                sb2.append(iHashCode4);
                sb2.append(" }");
                StringBuilderCache.release(sb2);
            }
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("WILL_APPEAR nextTabFeedModel { ");
            TabFeedModel tabFeedModel5 = this.e;
            if (tabFeedModel5 != null) {
                iHashCode3 = tabFeedModel5.hashCode();
            } else {
                iHashCode3 = 0;
            }
            sb3.append(iHashCode3);
            sb3.append(" }");
            StringBuilderCache.release(sb3);
            TabFeedModel tabFeedModel6 = this.e;
            if (tabFeedModel6 != null) {
                MutableLiveData<C1175280ga3> mutableLiveDataYk13 = LIZIZ().Yk1();
                c1175280ga3.LIZ(tabFeedModel6, 1, 0.0f);
                mutableLiveDataYk13.setValue(c1175280ga3);
            }
        }
        this.h = i2;
        if (i2 > 0) {
            TabFeedModel tabFeedModel7 = this.c;
            if (tabFeedModel7 != null) {
                MutableLiveData<C1175280ga3> mutableLiveDataYk14 = LIZIZ().Yk1();
                c1175280ga3.LIZ(tabFeedModel7, 6, f);
                mutableLiveDataYk14.setValue(c1175280ga3);
            }
            if (this.e == null) {
                this.e = LIZ();
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("APPEAR_WITH_PERCENT nextTabFeedModel { ");
                TabFeedModel tabFeedModel8 = this.e;
                if (tabFeedModel8 != null) {
                    iHashCode2 = tabFeedModel8.hashCode();
                } else {
                    iHashCode2 = 0;
                }
                sb4.append(iHashCode2);
                sb4.append(" }");
                StringBuilderCache.release(sb4);
            }
            TabFeedModel tabFeedModel9 = this.e;
            if (tabFeedModel9 != null) {
                MutableLiveData<C1175280ga3> mutableLiveDataYk15 = LIZIZ().Yk1();
                c1175280ga3.LIZ(tabFeedModel9, 5, f);
                mutableLiveDataYk15.setValue(c1175280ga3);
            }
        } else if (i2 == 0 && i != this.b) {
            TabFeedModel tabFeedModel10 = this.c;
            if (tabFeedModel10 != null) {
                MutableLiveData<C1175280ga3> mutableLiveDataYk16 = LIZIZ().Yk1();
                c1175280ga3.LIZ(tabFeedModel10, 4, 0.0f);
                mutableLiveDataYk16.setValue(c1175280ga3);
            }
            if (this.e == null) {
                this.e = LIZ();
                StringBuilder sb5 = StringBuilderCache.get();
                sb5.append("DID_APPEAR nextTabFeedModel { ");
                TabFeedModel tabFeedModel11 = this.e;
                if (tabFeedModel11 != null) {
                    iHashCode = tabFeedModel11.hashCode();
                } else {
                    iHashCode = 0;
                }
                sb5.append(iHashCode);
                sb5.append(" }");
                StringBuilderCache.release(sb5);
            }
            TabFeedModel tabFeedModel12 = this.e;
            if (tabFeedModel12 != null) {
                MutableLiveData<C1175280ga3> mutableLiveDataYk17 = LIZIZ().Yk1();
                c1175280ga3.LIZ(tabFeedModel12, 3, 0.0f);
                mutableLiveDataYk17.setValue(c1175280ga3);
            }
            FragmentActivity fragmentActivity2 = this.a;
            if (fragmentActivity2 != null) {
                this.c = C1163990gHq.LIZ(fragmentActivity2).Zk1(i);
            }
            StringBuilder sb6 = StringBuilderCache.get();
            sb6.append("Final set: currentTabFeedModel { ");
            TabFeedModel tabFeedModel13 = this.c;
            if (tabFeedModel13 != null) {
                iHashCode6 = tabFeedModel13.hashCode();
            }
            sb6.append(iHashCode6);
            sb6.append(" }");
            StringBuilderCache.release(sb6);
            this.e = null;
            this.b = i;
        }
        InterfaceC1175270ga2 interfaceC1175270ga22 = this.k;
        Intrinsics.checkNotNull(interfaceC1175270ga22);
        ViewGroup viewGroup2 = ((C1175260ga1) interfaceC1175270ga22).LIZ.A;
        if (viewGroup2 != null) {
            viewGroup2.setEnabled(true);
        }
    }
}
