package com.ss.android.ugc.aweme.search.common.tab;

import X.C0YNH;
import X.C962490b2q;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LiveData;
import androidx.viewpager.widget.ViewPager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.framework.tab.TabFeedModel;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS857S0100000_26;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class OnECTabFeedPageChangeListener implements ViewPager.OnPageChangeListener {
    public final FragmentActivity a;
    public final Fragment b;
    public int c;
    public TabFeedModel d;
    public TabFeedModel e;
    public TabFeedModel f;
    public final Lazy g;
    public int h;
    public int i;
    public int j;

    public final TabFeedModel LIZ() {
        ECTabFeedManager eCTabFeedManagerLIZ;
        if (this.a == null) {
            return null;
        }
        if (this.j != -1) {
            ECTabFeedManager eCTabFeedManagerLIZ2 = C0YNH.LIZ(this.b);
            if (eCTabFeedManagerLIZ2 == null) {
                return null;
            }
            return eCTabFeedManagerLIZ2.Yk1(this.j);
        }
        int i = this.i;
        if (i == 2) {
            ECTabFeedManager eCTabFeedManagerLIZ3 = C0YNH.LIZ(this.b);
            if (eCTabFeedManagerLIZ3 == null) {
                return null;
            }
            return eCTabFeedManagerLIZ3.Yk1(this.c - 1);
        }
        if (i != 1 || (eCTabFeedManagerLIZ = C0YNH.LIZ(this.b)) == null) {
            return null;
        }
        return eCTabFeedManagerLIZ.Yk1(this.c + 1);
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public final void onPageScrollStateChanged(int i) {
        LiveData liveData;
        ECSearchTabViewModel eCSearchTabViewModel = (ECSearchTabViewModel) this.g.getValue();
        if (eCSearchTabViewModel != null && (liveData = (LiveData) eCSearchTabViewModel.g.getValue()) != null) {
            liveData.setValue(Integer.valueOf(i));
        }
        if (i == 0) {
            this.i = -1;
            this.h = 0;
            this.j = -1;
        }
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public final void onPageSelected(int i) {
        TabFeedModel tabFeedModelYk1;
        LiveData liveData;
        String str = null;
        this.f = null;
        ECTabFeedManager eCTabFeedManagerLIZ = C0YNH.LIZ(this.b);
        if (eCTabFeedManagerLIZ != null) {
            tabFeedModelYk1 = eCTabFeedManagerLIZ.Yk1(i);
        } else {
            tabFeedModelYk1 = null;
        }
        this.e = tabFeedModelYk1;
        ECSearchTabViewModel eCSearchTabViewModel = (ECSearchTabViewModel) this.g.getValue();
        if (eCSearchTabViewModel != null && (liveData = (LiveData) eCSearchTabViewModel.e.getValue()) != null) {
            TabFeedModel tabFeedModel = this.e;
            if (tabFeedModel != null) {
                str = tabFeedModel.tabType;
            }
            liveData.setValue(new C962490b2q(i, str));
        }
    }

    public OnECTabFeedPageChangeListener(FragmentActivity activity, Fragment fragment) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.a = activity;
        this.b = fragment;
        this.g = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 827));
        this.i = -1;
        this.j = -1;
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public final void onPageScrolled(final int i, final float f, final int i2) {
        Object tabType;
        TabFeedModel tabFeedModelYk1;
        Object tabType2;
        Object tabType3;
        int i3;
        Object tabType4;
        Object tabType5;
        Object tabType6;
        TabFeedModel tabFeedModelYk12;
        LiveData liveData;
        ECSearchTabViewModel eCSearchTabViewModel = (ECSearchTabViewModel) this.g.getValue();
        if (eCSearchTabViewModel != null && (liveData = (LiveData) eCSearchTabViewModel.d.getValue()) != null) {
            liveData.setValue(new Object(i, f, i2) { // from class: X.01HJ
                public final int LIZ;
                public final float LIZIZ;
                public final int LIZJ;

                public final Object[] LIZ() {
                    return new Object[]{Integer.valueOf(this.LIZ), Float.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ)};
                }

                public final boolean equals(Object obj) {
                    if (this == obj) {
                        return true;
                    }
                    if (obj instanceof C01HJ) {
                        return CheckNpe.checkEqual(((C01HJ) obj).LIZ(), LIZ());
                    }
                    return false;
                }

                public final int hashCode() {
                    return Objects.hash(LIZ());
                }

                public final String toString() {
                    return CheckNpe.toStringFormat("TabScrollStatus:%s,%s,%s", LIZ());
                }

                {
                    this.LIZ = i;
                    this.LIZIZ = f;
                    this.LIZJ = i2;
                }
            });
        }
        if (i2 == 0 && i == this.c) {
            if (this.a != null) {
                ECTabFeedManager eCTabFeedManagerLIZ = C0YNH.LIZ(this.b);
                if (eCTabFeedManagerLIZ != null) {
                    tabFeedModelYk12 = eCTabFeedManagerLIZ.Yk1(i);
                } else {
                    tabFeedModelYk12 = null;
                }
                this.d = tabFeedModelYk12;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("DID_APPEAR currentTabFeedModel { ");
            TabFeedModel tabFeedModel = this.d;
            if (tabFeedModel == null || (tabType6 = tabFeedModel.getTabType()) == null) {
                tabType6 = 0;
            }
            sb.append(tabType6);
            sb.append(" }");
            StringBuilderCache.release(sb);
        }
        if (this.i == -1 && (i3 = this.h) > 0) {
            if (i2 > i3) {
                this.i = 1;
            } else if (i2 < i3) {
                this.i = 2;
            }
            if (this.f == null) {
                this.f = LIZ();
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("getNextTabFeed() { ");
                TabFeedModel tabFeedModel2 = this.f;
                if (tabFeedModel2 == null || (tabType5 = tabFeedModel2.getTabType()) == null) {
                    tabType5 = 0;
                }
                sb2.append(tabType5);
                sb2.append(" }");
                StringBuilderCache.release(sb2);
            }
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("WILL_APPEAR nextTabFeedModel { ");
            TabFeedModel tabFeedModel3 = this.f;
            if (tabFeedModel3 == null || (tabType4 = tabFeedModel3.getTabType()) == null) {
                tabType4 = 0;
            }
            sb3.append(tabType4);
            sb3.append(" }");
            StringBuilderCache.release(sb3);
        }
        this.h = i2;
        if (i2 > 0) {
            if (this.f == null) {
                this.f = LIZ();
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("APPEAR_WITH_PERCENT nextTabFeedModel { ");
                TabFeedModel tabFeedModel4 = this.f;
                if (tabFeedModel4 == null || (tabType3 = tabFeedModel4.getTabType()) == null) {
                    tabType3 = 0;
                }
                sb4.append(tabType3);
                sb4.append(" }");
                StringBuilderCache.release(sb4);
                return;
            }
            return;
        }
        if (i2 != 0 || i == this.c) {
            return;
        }
        if (this.f == null) {
            this.f = LIZ();
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append("DID_APPEAR nextTabFeedModel { ");
            TabFeedModel tabFeedModel5 = this.f;
            if (tabFeedModel5 == null || (tabType2 = tabFeedModel5.getTabType()) == null) {
                tabType2 = 0;
            }
            sb5.append(tabType2);
            sb5.append(" }");
            StringBuilderCache.release(sb5);
        }
        if (this.a != null) {
            ECTabFeedManager eCTabFeedManagerLIZ2 = C0YNH.LIZ(this.b);
            if (eCTabFeedManagerLIZ2 != null) {
                tabFeedModelYk1 = eCTabFeedManagerLIZ2.Yk1(i);
            } else {
                tabFeedModelYk1 = null;
            }
            this.d = tabFeedModelYk1;
        }
        StringBuilder sb6 = StringBuilderCache.get();
        sb6.append("Final set: currentTabFeedModel { ");
        TabFeedModel tabFeedModel6 = this.d;
        if (tabFeedModel6 == null || (tabType = tabFeedModel6.getTabType()) == null) {
            tabType = 0;
        }
        sb6.append(tabType);
        sb6.append(" }");
        StringBuilderCache.release(sb6);
        this.f = null;
        this.c = i;
    }
}
