package com.ss.android.ugc.aweme.teen.detailfeed.mine.work.component.common;

import X.AbstractC1305930jym;
import X.C1304650jwi;
import X.C1305840jyd;
import X.C1305940jyn;
import X.C1306160jz9;
import X.C1308400k2l;
import X.C1311970k8W;
import X.InterfaceC1306000jyt;
import X.InterfaceC1978907iK;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.MutableLiveData;
import androidx.viewpager.widget.ViewPager;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.setting.CameraPositionConfigMaxFrameSize;
import com.ss.android.ugc.aweme.teen.base.fragment.component.TeenBaseFragmentComponent;
import com.ss.android.ugc.aweme.teen.base.utils.UiExtKt;
import com.ss.android.ugc.aweme.teen.common.base.TeenAmeBaseFragment;
import com.ss.android.ugc.aweme.teen.commonfeed.quick.viewmodel.TeenSharedVideoStateVM;
import com.ss.android.ugc.aweme.teen.commonfeed.ui.widget.VerticalViewPager;
import com.ss.android.ugc.aweme.teen.homepage.api.viewmodel.BaseScrollSwitchViewModel;
import com.ss.android.ugc.aweme.teen.homepage.api.viewmodel.ScrollSwitchViewModel;
import com.ss.android.ugc.aweme.utils.FpsMonitorFactory;
import kotlin.Lazy;
import kotlin.jvm.internal.ALambdaS859S0100000_28;
import kotlin.jvm.internal.ALambdaS912S0100000_28;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public abstract class TeenBaseFeedViewPagerComponent extends TeenBaseFragmentComponent implements ViewPager.OnPageChangeListener, InterfaceC1978907iK {

    /* renamed from: m, reason: collision with root package name */
    public boolean f12951m;
    public InterfaceC1306000jyt n;
    public boolean p;
    public final Lazy b = LLII(C1305840jyd.class);
    public final Lazy c = LLII(TeenSharedVideoStateVM.class);
    public final Lazy d = LLII(C1304650jwi.class);
    public final Lazy e = LLFZ(ScrollSwitchViewModel.class);
    public final C1308400k2l f = new C1308400k2l();
    public final Lazy g = TeenBaseFragmentComponent.LLIFFJFJJ(this, C1306160jz9.class);
    public final Lazy h = UiExtKt.LJJI(new ALambdaS859S0100000_28(this, CameraPositionConfigMaxFrameSize.DEFAULT));
    public final Lazy i = UiExtKt.LJJI(new ALambdaS859S0100000_28(this, 767));
    public final Lazy j = UiExtKt.LJJI(new ALambdaS859S0100000_28(this, 763));
    public final Lazy k = UiExtKt.LJJI(new ALambdaS859S0100000_28(this, 764));
    public int l = 0;
    public final Lazy o = UiExtKt.LJJI(new ALambdaS859S0100000_28(this, 766));

    public abstract void LLILLIZIL();

    public abstract void LLILZ(boolean z, Aweme aweme, Aweme aweme2);

    public abstract void LLILZIL(Aweme aweme, Aweme aweme2, int i, Boolean bool);

    public final AbstractC1305930jym LLILL() {
        return (AbstractC1305930jym) this.k.getValue();
    }

    public final C1305840jyd LLILLJJLI() {
        return (C1305840jyd) this.b.getValue();
    }

    public final VerticalViewPager LLILLL() {
        return (VerticalViewPager) this.h.getValue();
    }

    @Override // com.ss.android.ugc.aweme.teen.base.fragment.component.TeenBaseFragmentComponent
    public final void LLIIJLIL() {
        C1304650jwi c1304650jwi = (C1304650jwi) this.d.getValue();
        if (c1304650jwi != null) {
            LLIILZL(c1304650jwi.f3141m, new TeenBaseFeedViewPagerComponent$initViewModel$1(this));
            LLIILZL(c1304650jwi.n, new TeenBaseFeedViewPagerComponent$initViewModel$2(this));
        }
    }

    public AbstractC1305930jym LLIL() {
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        Fragment fragment = getFragment();
        Intrinsics.checkNotNullExpressionValue(fragment, "getFragment(...)");
        return new C1305940jyn(context, fragment, ((C1306160jz9) this.g.getValue()).LJFF(), this.f, ((C1306160jz9) this.g.getValue()).LJIIIIZZ());
    }

    @Override // X.InterfaceC1978907iK
    public final void onAdapterFinish() {
        InterfaceC1306000jyt interfaceC1306000jyt;
        VerticalViewPager verticalViewPagerLLILLL = LLILLL();
        if (verticalViewPagerLLILLL == null) {
            return;
        }
        for (int childCount = verticalViewPagerLLILLL.getChildCount() - 1; -1 < childCount; childCount--) {
            Object tag = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(verticalViewPagerLLILLL, childCount).getTag(R.id.z7n);
            if ((tag instanceof InterfaceC1306000jyt) && (interfaceC1306000jyt = (InterfaceC1306000jyt) tag) != null) {
                interfaceC1306000jyt.LIZJ();
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.teen.base.fragment.component.TeenBaseFragmentComponent, X.AbstractC1970207gv, X.InterfaceC1403770mWa
    public final void onDestroyView() {
        InterfaceC1306000jyt interfaceC1306000jyt;
        super.onDestroyView();
        VerticalViewPager verticalViewPagerLLILLL = LLILLL();
        if (verticalViewPagerLLILLL != null) {
            for (int childCount = verticalViewPagerLLILLL.getChildCount() - 1; -1 < childCount; childCount--) {
                Object tag = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(verticalViewPagerLLILLL, childCount).getTag(R.id.z7n);
                if ((tag instanceof InterfaceC1306000jyt) && (interfaceC1306000jyt = (InterfaceC1306000jyt) tag) != null) {
                    interfaceC1306000jyt.unBind();
                }
            }
        }
    }

    public final InterfaceC1306000jyt LLILII() {
        InterfaceC1306000jyt interfaceC1306000jyt;
        VerticalViewPager verticalViewPagerLLILLL = LLILLL();
        if (verticalViewPagerLLILLL == null) {
            return null;
        }
        if (LLIIZ(verticalViewPagerLLILLL.getCurrentItem(), this.n)) {
            return this.n;
        }
        for (int childCount = verticalViewPagerLLILLL.getChildCount() - 1; -1 < childCount; childCount--) {
            Object tag = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(verticalViewPagerLLILLL, childCount).getTag(R.id.z7n);
            if (tag instanceof InterfaceC1306000jyt) {
                interfaceC1306000jyt = (InterfaceC1306000jyt) tag;
            } else {
                interfaceC1306000jyt = null;
            }
            if (LLIIZ(verticalViewPagerLLILLL.getCurrentItem(), interfaceC1306000jyt)) {
                return interfaceC1306000jyt;
            }
        }
        return null;
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public final void onPageScrollStateChanged(int i) {
        if (i != 0) {
            if (i != 1) {
                if (i == 2) {
                    this.f12951m = true;
                    return;
                }
                return;
            } else {
                this.l = 1;
                C1311970k8W c1311970k8W = C1311970k8W.a;
                C1311970k8W.LIZ("drag_pager");
                return;
            }
        }
        this.l = 0;
        this.f12951m = false;
        C1311970k8W c1311970k8W2 = C1311970k8W.a;
        C1311970k8W.LJI("drag_pager");
    }

    @Override // X.AbstractC1970207gv, X.InterfaceC1403770mWa
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        C1308400k2l c1308400k2l = this.f;
        Context context = getContext();
        c1308400k2l.getClass();
        try {
            UIUtils.getStatusBarHeight(context);
            ScreenUtils.getNavigationBarHeight();
            C1308400k2l.LIZ(context);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.te.com12.ut.fee242", "inscrmet2", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    @Override // com.ss.android.ugc.aweme.teen.base.fragment.component.TeenBaseFragmentComponent
    public final void LLIILII(View view) throws IllegalAccessException, IllegalArgumentException {
        Intrinsics.checkNotNullParameter(view, "view");
        TeenAmeBaseFragment teenAmeBaseFragmentLLIIII = LLIIII();
        if (teenAmeBaseFragmentLLIIII != null) {
            teenAmeBaseFragmentLLIIII.vV(new ALambdaS912S0100000_28(this, 439));
        }
        VerticalViewPager verticalViewPagerLLILLL = LLILLL();
        if (verticalViewPagerLLILLL != null) {
            verticalViewPagerLLILLL.setAdapter(LLILL());
            verticalViewPagerLLILLL.LJFF(this);
            verticalViewPagerLLILLL.addOnLayoutChangeListener((View.OnLayoutChangeListener) this.o.getValue());
        }
        FpsMonitorFactory.Companion companion = FpsMonitorFactory.Companion;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Teen.Feed.");
        LLILLIZIL();
        sb.append("PersonalWork");
        companion.create(StringBuilderCache.release(sb)).LIZIZ(LLILLL());
        Fragment fragment = getFragment();
        Intrinsics.checkNotNullExpressionValue(fragment, "getFragment(...)");
        UiExtKt.LIZ(fragment, new ALambdaS859S0100000_28(this, 765));
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public final void onPageSelected(int i) {
        boolean z;
        Aweme value;
        String aid;
        String aid2;
        C1304650jwi c1304650jwi;
        MutableLiveData<Boolean> mutableLiveData;
        MutableLiveData<Aweme> mutableLiveData2;
        String aid3;
        MutableLiveData<Aweme> mutableLiveData3;
        Aweme aweme;
        MutableLiveData<Integer> mutableLiveData4;
        MutableLiveData<Aweme> mutableLiveData5;
        int i2;
        C1305840jyd c1305840jydLLILLJJLI = LLILLJJLI();
        if (c1305840jydLLILLJJLI == null) {
            return;
        }
        if (i >= c1305840jydLLILLJJLI.c) {
            z = true;
        } else {
            z = false;
        }
        Aweme item = LLILL().getItem(i);
        if (item == null) {
            return;
        }
        if (this.l == 0) {
            if (this.f12951m) {
                i2 = 2;
            } else {
                i2 = 3;
            }
            this.l = i2;
        }
        C1305840jyd c1305840jydLLILLJJLI2 = LLILLJJLI();
        Aweme value2 = null;
        if (c1305840jydLLILLJJLI2 != null && (mutableLiveData5 = c1305840jydLLILLJJLI2.d) != null) {
            value = mutableLiveData5.getValue();
        } else {
            value = null;
        }
        LLILZIL(value, item, this.l, Boolean.valueOf(z));
        if (this.l == 1) {
            LLILZ(z, LLILL().getItem(c1305840jydLLILLJJLI.c), item);
        }
        BaseScrollSwitchViewModel baseScrollSwitchViewModel = (BaseScrollSwitchViewModel) this.e.getValue();
        if (baseScrollSwitchViewModel != null) {
            baseScrollSwitchViewModel.setAwemeInfo(item);
        }
        C1304650jwi c1304650jwi2 = (C1304650jwi) this.d.getValue();
        if (c1304650jwi2 != null && (mutableLiveData4 = c1304650jwi2.l) != null) {
            mutableLiveData4.setValue(Integer.valueOf(i));
        }
        InterfaceC1306000jyt interfaceC1306000jytLLILII = LLILII();
        String str = "";
        if (interfaceC1306000jytLLILII == null || (aweme = interfaceC1306000jytLLILII.getAweme()) == null || (aid = aweme.getAid()) == null) {
            aid = "";
        }
        C1305840jyd c1305840jydLLILLJJLI3 = LLILLJJLI();
        if (c1305840jydLLILLJJLI3 == null || (mutableLiveData3 = c1305840jydLLILLJJLI3.d) == null || (value2 = mutableLiveData3.getValue()) == null || (aid2 = value2.getAid()) == null) {
            aid2 = "";
        }
        Aweme item2 = LLILL().getItem(i);
        if (item2 != null && (aid3 = item2.getAid()) != null) {
            str = aid3;
        }
        if (!TextUtils.equals(aid2, str) && Intrinsics.areEqual(aid, str)) {
            C1305840jyd c1305840jydLLILLJJLI4 = LLILLJJLI();
            if (c1305840jydLLILLJJLI4 != null) {
                c1305840jydLLILLJJLI4.b = value2;
            }
            C1305840jyd c1305840jydLLILLJJLI5 = LLILLJJLI();
            if (c1305840jydLLILLJJLI5 != null) {
                c1305840jydLLILLJJLI5.c = i;
            }
            C1305840jyd c1305840jydLLILLJJLI6 = LLILLJJLI();
            if (c1305840jydLLILLJJLI6 != null && (mutableLiveData2 = c1305840jydLLILLJJLI6.d) != null) {
                mutableLiveData2.setValue(item2);
            }
            InterfaceC1306000jyt interfaceC1306000jyt = this.n;
            if (interfaceC1306000jytLLILII != interfaceC1306000jyt) {
                if (interfaceC1306000jyt != null) {
                    interfaceC1306000jyt.onViewHolderUnSelected();
                }
                this.n = interfaceC1306000jytLLILII;
            }
            if (interfaceC1306000jytLLILII != null) {
                interfaceC1306000jytLLILII.onViewHolderSelected(i);
            }
        }
        int count = LLILL().getCount();
        if ((i == count - 3 || (i == count - 1 && count <= 3)) && (c1304650jwi = (C1304650jwi) this.d.getValue()) != null && (mutableLiveData = c1304650jwi.i) != null) {
            mutableLiveData.setValue(Boolean.TRUE);
        }
    }

    public final boolean LLIIZ(int i, InterfaceC1306000jyt interfaceC1306000jyt) {
        Aweme aweme;
        Aweme item = LLILL().getItem(i);
        String aid = null;
        if (interfaceC1306000jyt != null && (aweme = interfaceC1306000jyt.getAweme()) != null) {
            String aid2 = aweme.getAid();
            if (item != null) {
                aid = item.getAid();
            }
            if (Intrinsics.areEqual(aid2, aid)) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public final void onPageScrolled(int i, float f, int i2) {
        C1304650jwi c1304650jwi = (C1304650jwi) this.d.getValue();
        if (c1304650jwi != null && c1304650jwi.r && f == 0.0f && i2 == 0) {
            onPageSelected(i);
            C1304650jwi c1304650jwi2 = (C1304650jwi) this.d.getValue();
            if (c1304650jwi2 != null) {
                c1304650jwi2.r = false;
            }
        }
    }
}
