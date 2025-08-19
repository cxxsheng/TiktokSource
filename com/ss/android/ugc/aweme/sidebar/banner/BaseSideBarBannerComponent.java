package com.ss.android.ugc.aweme.sidebar.banner;

import X.C0XHH;
import X.C0XOL;
import X.C1BQX;
import X.C849850XFk;
import X.C849860XFl;
import X.InterfaceC829820Wa9;
import X.InterfaceC850780XIz;
import Y.AObjectS158S0100000_20;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.sidebar.HomeSideBarDataViewModel;
import com.ss.android.ugc.aweme.sidebar.component.BaseSideBarCellComponent;
import com.ss.android.ugc.aweme.sidebar.component.lynxcontainer.BaseSideBarLynxComponent;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS851S0100000_20;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public abstract class BaseSideBarBannerComponent extends BaseSideBarCellComponent implements C0XHH {
    public boolean p;
    public InterfaceC850780XIz q;
    public int r;
    public boolean s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f12661t;
    public boolean u;
    public boolean v;
    public final Lazy w;

    @Override // com.ss.android.ugc.aweme.sidebar.component.BaseSideBarCellComponent
    public void LJJIJIIJIL() {
        this.q = null;
    }

    @Override // X.C0XHH
    public final int LJIJI() {
        return this.r;
    }

    @Override // X.C0XHH
    public final View getRealView() {
        return BaseSideBarCellComponent.LJJ(this);
    }

    @Override // X.C0XHH
    public final void LJ() {
        this.f12661t = false;
        if (this.s) {
            ((BaseSideBarLynxComponent) this).LJJLIIIIJ(ComponentShowOrHideScene.BANNER);
        }
    }

    @Override // X.C0XHH
    public final void LJI() {
        InterfaceC850780XIz interfaceC850780XIz;
        int i = this.r;
        if (i >= 0 && (interfaceC850780XIz = this.q) != null) {
            interfaceC850780XIz.setCurrentItem(i);
        }
    }

    @Override // com.ss.android.ugc.aweme.sidebar.component.BaseSideBarCellComponent
    public final void LJJIIJZLJL() {
        this.s = false;
        InterfaceC850780XIz interfaceC850780XIz = this.q;
        if (interfaceC850780XIz != null) {
            interfaceC850780XIz.LIZJ();
        }
        ((BaseSideBarLynxComponent) this).LJJLIIIIJ(ComponentShowOrHideScene.SIDEBAR);
        this.u = true;
    }

    public final int LJJJJLL() {
        InterfaceC850780XIz interfaceC850780XIz = this.q;
        if (interfaceC850780XIz == null || interfaceC850780XIz.getCount() <= 1) {
            return -1;
        }
        return this.r + 1;
    }

    @Override // X.C0XHH
    public final void LIZIZ() {
        this.f12661t = true;
        if (this.s) {
            ((BaseSideBarLynxComponent) this).LJJLIIIJ(ComponentShowOrHideScene.BANNER, this.u);
            if (this.u && !this.v) {
                LJJJJZ();
                LJJJJZI();
                this.u = false;
                this.v = true;
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.sidebar.component.BaseSideBarCellComponent
    public boolean LJIJJ() {
        int iLJI;
        Pair<Boolean, String> pairLJJJJL = LJJJJL();
        boolean zBooleanValue = pairLJJJJL.getFirst().booleanValue();
        String second = pairLJJJJL.getSecond();
        if (!zBooleanValue) {
            C0XOL c0xol = C0XOL.LIZIZ;
            String str = this.a.LIZJ;
            C849850XFk c849850XFk = this.n;
            if (c849850XFk != null) {
                iLJI = c849850XFk.LJI();
            } else {
                iLJI = 0;
            }
            c0xol.LIZJ(iLJI, str, second, "lynx_load");
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.sidebar.component.BaseSideBarCellComponent
    public final void LJJIIZ() {
        this.s = true;
        InterfaceC850780XIz interfaceC850780XIz = this.q;
        if (interfaceC850780XIz != null) {
            interfaceC850780XIz.LJ();
        }
        InterfaceC850780XIz interfaceC850780XIz2 = this.q;
        if (interfaceC850780XIz2 != null && interfaceC850780XIz2.getCount() <= 1) {
            this.f12661t = true;
        }
        if (!this.p || this.f12661t) {
            ((BaseSideBarLynxComponent) this).LJJLIIIJ(ComponentShowOrHideScene.SIDEBAR, this.u);
            if (this.u && !this.v) {
                LJJJJZ();
                LJJJJZI();
                this.u = false;
                this.v = true;
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.sidebar.component.BaseSideBarCellComponent
    public void LJJIJL() {
        int iLJI = 0;
        this.v = false;
        Pair<Boolean, String> pairLJJJJL = LJJJJL();
        boolean zBooleanValue = pairLJJJJL.getFirst().booleanValue();
        String second = pairLJJJJL.getSecond();
        if (!zBooleanValue) {
            InterfaceC829820Wa9 interfaceC829820Wa9LJJIII = LJJIII();
            if (interfaceC829820Wa9LJJIII != null) {
                interfaceC829820Wa9LJJIII.LJJLL(this.a.LIZJ);
            }
            C0XOL c0xol = C0XOL.LIZIZ;
            String str = this.a.LIZJ;
            C849850XFk c849850XFk = this.n;
            if (c849850XFk != null) {
                iLJI = c849850XFk.LJI();
            }
            c0xol.LIZJ(iLJI, str, second, "lynx_exit");
        }
    }

    @Override // com.ss.android.ugc.aweme.sidebar.component.BaseSideBarCellComponent
    public void LJJIL() {
        FragmentActivity activity = this.a.LIZ.getActivity();
        if (activity != null) {
            HomeSideBarDataViewModel homeSideBarDataViewModel = (HomeSideBarDataViewModel) ViewModelProviders.of(activity).get(HomeSideBarDataViewModel.class);
            AObjectS158S0100000_20 aObjectS158S0100000_20 = new AObjectS158S0100000_20(this, 106);
            homeSideBarDataViewModel.getClass();
            homeSideBarDataViewModel.e.observe(this, aObjectS158S0100000_20);
        }
    }

    public final String LJJJJLI() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("lynx_show_");
        sb.append(AccountProxyService.userService().getCurUserId());
        sb.append('_');
        sb.append(this.a.LIZJ);
        return StringBuilderCache.release(sb);
    }

    public final void LJJJJZI() {
        Keva keva;
        Keva keva2 = (Keva) this.w.getValue();
        int i = 0;
        if ((keva2 == null || (i = keva2.getInt(LJJJJLI(), 0)) >= 0) && (keva = (Keva) this.w.getValue()) != null) {
            keva.storeInt(LJJJJLI(), i + 1);
        }
    }

    @Override // X.C0XHH
    public final void LJIILJJIL() {
        String enterFrom;
        String enterMethod;
        int iLJI;
        String strLJJIIJZLJL;
        InterfaceC829820Wa9 interfaceC829820Wa9LJJIII = LJJIII();
        String str = "";
        if (interfaceC829820Wa9LJJIII == null || (enterFrom = interfaceC829820Wa9LJJIII.getEnterFrom()) == null) {
            enterFrom = "";
        }
        InterfaceC829820Wa9 interfaceC829820Wa9LJJIII2 = LJJIII();
        if (interfaceC829820Wa9LJJIII2 == null || (enterMethod = interfaceC829820Wa9LJJIII2.getEnterMethod()) == null) {
            enterMethod = "";
        }
        InterfaceC829820Wa9 interfaceC829820Wa9LJJIII3 = LJJIII();
        if (interfaceC829820Wa9LJJIII3 != null && (strLJJIIJZLJL = interfaceC829820Wa9LJJIII3.LJJIIJZLJL()) != null) {
            str = strLJJIIJZLJL;
        }
        C0XOL c0xol = C0XOL.LIZIZ;
        c0xol.LJIIL(enterFrom, enterMethod, str, this.a.LIZJ);
        InterfaceC829820Wa9 interfaceC829820Wa9LJJIII4 = LJJIII();
        if (interfaceC829820Wa9LJJIII4 != null) {
            interfaceC829820Wa9LJJIII4.LJJLL(this.a.LIZJ);
        }
        String str2 = this.a.LIZJ;
        C849850XFk c849850XFk = this.n;
        if (c849850XFk != null) {
            iLJI = c849850XFk.LJI();
        } else {
            iLJI = 0;
        }
        c0xol.LIZJ(iLJI, str2, "manual_close", "lynx_exit");
        Keva keva = (Keva) this.w.getValue();
        if (keva != null) {
            keva.storeInt(LJJJJLI(), -1);
        }
    }

    public final void LJJJJZ() {
        String enterFrom;
        String enterMethod;
        String strLJJIIJZLJL;
        InterfaceC829820Wa9 interfaceC829820Wa9LJJIII = LJJIII();
        String str = "";
        if (interfaceC829820Wa9LJJIII == null || (enterFrom = interfaceC829820Wa9LJJIII.getEnterFrom()) == null) {
            enterFrom = "";
        }
        InterfaceC829820Wa9 interfaceC829820Wa9LJJIII2 = LJJIII();
        if (interfaceC829820Wa9LJJIII2 == null || (enterMethod = interfaceC829820Wa9LJJIII2.getEnterMethod()) == null) {
            enterMethod = "";
        }
        InterfaceC829820Wa9 interfaceC829820Wa9LJJIII3 = LJJIII();
        if (interfaceC829820Wa9LJJIII3 != null && (strLJJIIJZLJL = interfaceC829820Wa9LJJIII3.LJJIIJZLJL()) != null) {
            str = strLJJIIJZLJL;
        }
        C0XOL c0xol = C0XOL.LIZIZ;
        c0xol.LJ(LJJJJLL(), enterFrom, enterMethod, str, this.a.LIZJ);
        C849850XFk c849850XFk = this.n;
        if (c849850XFk != null && c849850XFk.LJFF()) {
            c0xol.LJIILL(enterFrom, enterMethod, str, this.a.LIZJ);
        }
    }

    public final Pair<Boolean, String> LJJJJL() {
        int iLJI;
        C849850XFk c849850XFk = this.n;
        int i = 0;
        if (c849850XFk != null) {
            iLJI = c849850XFk.LJI();
        } else {
            iLJI = 0;
        }
        Keva keva = (Keva) this.w.getValue();
        if (keva != null) {
            i = keva.getInt(LJJJJLI(), 0);
        }
        if (i < 0) {
            C1BQX c1bqx = C1BQX.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("businessId = ");
            sb.append(this.a.LIZJ);
            sb.append(", lynx card exit by user click close");
            c1bqx.LIZLLL("BaseSideBarBannerComponent", StringBuilderCache.release(sb));
            return TuplesKt.to(Boolean.FALSE, "manual_close");
        }
        if (iLJI > 0 && i >= iLJI) {
            C1BQX c1bqx2 = C1BQX.LIZIZ;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("businessId = ");
            sb2.append(this.a.LIZJ);
            sb2.append(", lynx card showTimesWithoutClickTimes: ");
            sb2.append(i);
            sb2.append(", showThreshold: ");
            sb2.append(iLJI);
            c1bqx2.LIZLLL("BaseSideBarBannerComponent", StringBuilderCache.release(sb2));
            return TuplesKt.to(Boolean.FALSE, "exceed_show_threshold");
        }
        return TuplesKt.to(Boolean.TRUE, "");
    }

    @Override // X.C0XHH
    public final void Zb(int i) {
        this.r = i;
    }

    @Override // X.C0XHH
    public final void LJIIIIZZ(Function0<Unit> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        InterfaceC850780XIz interfaceC850780XIz = this.q;
        if (interfaceC850780XIz != null) {
            interfaceC850780XIz.LJFF(this, callback);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BaseSideBarBannerComponent(C849860XFl context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.r = -1;
        this.u = true;
        this.w = LazyKt__LazyJVMKt.lazy(new ALambdaS851S0100000_20(this, 723));
    }

    @Override // X.C0XHH
    public final void LJFF(InterfaceC850780XIz banner, int i) {
        Intrinsics.checkNotNullParameter(banner, "banner");
        this.p = true;
        this.q = banner;
        this.r = i;
    }
}
