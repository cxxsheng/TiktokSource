package com.ss.android.ugc.aweme.im.test.test_pressure.logic.adapter;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentPagerAdapter;
import com.ss.android.ugc.aweme.setting.OpenOptimizeTakePhotoMaxW;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS298S0000000_2;
import kotlin.jvm.internal.AFLambdaS321S0000000_23;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes23.dex */
public final class TestSendMsgFPA extends FragmentPagerAdapter {
    public final Lazy a;
    public final Lazy b;
    public final Lazy c;

    @Override // androidx.viewpager.widget.PagerAdapter
    public final int getCount() {
        return 3;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public final CharSequence getPageTitle(int i) {
        return i != 0 ? i != 1 ? i != 2 ? "待扩展" : "构造消息" : "选择会话" : "选择好友";
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TestSendMsgFPA(FragmentManager fm) {
        super(fm);
        Intrinsics.checkNotNullParameter(fm, "fm");
        this.a = LazyKt__LazyJVMKt.lazy(AFLambdaS298S0000000_2.get$arr$(146));
        this.b = LazyKt__LazyJVMKt.lazy(AFLambdaS321S0000000_23.get$arr$(OpenOptimizeTakePhotoMaxW.OPTION_W));
        this.c = LazyKt__LazyJVMKt.lazy(AFLambdaS298S0000000_2.get$arr$(145));
    }

    @Override // androidx.fragment.app.FragmentPagerAdapter
    public final Fragment getItem(int i) {
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    return (Fragment) this.c.getValue();
                }
                return (Fragment) this.c.getValue();
            }
            return (Fragment) this.b.getValue();
        }
        return (Fragment) this.a.getValue();
    }
}
