package com.ss.android.ugc.aweme.im.test.test_pressure.logic.adapter;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentPagerAdapter;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS298S0000000_2;
import kotlin.jvm.internal.AFLambdaS321S0000000_23;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes23.dex */
public final class TestCreateDelConFPA extends FragmentPagerAdapter {
    public final Lazy a;
    public final Lazy b;

    @Override // androidx.viewpager.widget.PagerAdapter
    public final int getCount() {
        return 2;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public final CharSequence getPageTitle(int i) {
        return i != 0 ? i != 1 ? "待扩展" : "删除会话" : "创建会话";
    }

    @Override // androidx.fragment.app.FragmentPagerAdapter
    public final Fragment getItem(int i) {
        if (i != 0) {
            if (i != 1) {
                return (Fragment) this.b.getValue();
            }
            return (Fragment) this.b.getValue();
        }
        return (Fragment) this.a.getValue();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TestCreateDelConFPA(FragmentManager fm) {
        super(fm);
        Intrinsics.checkNotNullParameter(fm, "fm");
        this.a = LazyKt__LazyJVMKt.lazy(AFLambdaS298S0000000_2.get$arr$(144));
        this.b = LazyKt__LazyJVMKt.lazy(AFLambdaS321S0000000_23.get$arr$(719));
    }
}
