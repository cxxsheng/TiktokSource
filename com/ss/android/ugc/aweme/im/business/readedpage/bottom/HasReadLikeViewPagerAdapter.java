package com.ss.android.ugc.aweme.im.business.readedpage.bottom;

import X.C1740710vI2;
import android.content.res.Resources;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentStatePagerAdapter;
import com.ss.android.ugc.aweme.R;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS314S0000000_16;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class HasReadLikeViewPagerAdapter extends FragmentStatePagerAdapter {
    public final Lazy a;
    public final Lazy b;

    @Override // androidx.viewpager.widget.PagerAdapter
    public final int getCount() {
        return 2;
    }

    @Override // androidx.fragment.app.FragmentStatePagerAdapter
    public final Fragment getItem(int i) {
        if (i == 0) {
            return (Fragment) this.b.getValue();
        }
        return (Fragment) this.a.getValue();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HasReadLikeViewPagerAdapter(FragmentManager fm) {
        super(fm);
        Intrinsics.checkNotNullParameter(fm, "fm");
        this.a = LazyKt__LazyJVMKt.lazy(AFLambdaS314S0000000_16.get$arr$(227));
        this.b = LazyKt__LazyJVMKt.lazy(AFLambdaS314S0000000_16.get$arr$(228));
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public final CharSequence getPageTitle(int i) throws Resources.NotFoundException {
        if (i == 0) {
            String string = C1740710vI2.LIZJ().getResources().getString(R.string.__res_0x7f1143a8);
            Intrinsics.checkNotNull(string);
            return string;
        }
        String string2 = C1740710vI2.LIZJ().getResources().getString(R.string.__res_0x7f114261);
        Intrinsics.checkNotNull(string2);
        return string2;
    }
}
