package com.ss.android.ugc.aweme.social;

import X.AbstractC1040350d4Q;
import X.AbstractC19264310Ic;
import X.C0WV8;
import X.C1D25;
import X.C1D26;
import X.C1DX6;
import X.C1DXB;
import X.C1DXF;
import X.C1DXI;
import X.C1DXJ;
import X.C1DXN;
import X.C1DXR;
import X.C1DXS;
import X.C1DXT;
import X.C1DXX;
import X.C2253121D0p;
import X.C2261481DWt;
import X.C2261501DWv;
import X.C2261771DXw;
import X.InterfaceC2253341D1l;
import android.app.Activity;
import android.content.Context;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.widget.FixedRatioFrameLayout;
import com.ss.android.ugc.aweme.familiar.tab.storytab.IProfileStoryTabHolderCreator;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.privacy.service.PrivacyPermissionService;
import com.ss.android.ugc.aweme.profile.panda.utils.PandaViewUtils;
import com.ss.android.ugc.aweme.profile.tab2.vh.holders.ProfileAwemeHolder;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes44.dex */
public final class ProfileTabAwemeHolderCreator implements IProfileStoryTabHolderCreator {
    public static volatile ProfileTabAwemeHolderCreator LIZ;

    public static ProfileTabAwemeHolderCreator LIZJ() {
        if (LIZ == null) {
            synchronized (ProfileTabAwemeHolderCreator.class) {
                if (LIZ == null) {
                    LIZ = new ProfileTabAwemeHolderCreator();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.familiar.tab.storytab.IProfileStoryTabHolderCreator
    public final List LIZIZ() {
        C1DXF c1dxf = new C1DXF();
        c1dxf.LJIIIIZZ = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 32, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        C1DXJ c1dxj = new C1DXJ();
        c1dxj.LJIJ = true;
        c1dxj.LJIIZILJ = true;
        c1dxj.LJIJI = true;
        C1DX6 c1dx6 = new C1DX6();
        c1dx6.LJII = true;
        C2261501DWv c2261501DWv = new C2261501DWv();
        c2261501DWv.LJIJJ = true;
        c2261501DWv.LJIIIZ = true;
        c2261501DWv.LJIIJ = true;
        return CollectionsKt__CollectionsKt.listOf((Object[]) new AbstractC1040350d4Q[]{new C1DXR(), new C2261481DWt(), c1dxf, new C1DXI(), c1dxj, c1dx6, new AbstractC19264310Ic() { // from class: X.1DWp
            public C1693150u3K LJII;
            public View LJIIIIZZ;
            public DuxTextView LJIIIZ;

            @Override // X.AbstractC1040350d4Q
            public final void LJIILL(InterfaceC961310b0w interfaceC961310b0w) {
                int i;
                View viewLIZ;
                C19264210Ib state = (C19264210Ib) interfaceC961310b0w;
                Intrinsics.checkNotNullParameter(state, "state");
                Aweme aweme = state.LIZ;
                if (aweme != null) {
                    C1DXT c1dxtLIZ = C1DXD.LIZ(this);
                    if (c1dxtLIZ != null && c1dxtLIZ.LJJIIJ(aweme) && ((i = c1dxtLIZ.LJIIIIZZ) == 38 || i == 24)) {
                        if (PrivacyPermissionService.LIZIZ.LJJIJIL(aweme)) {
                            DuxTextView duxTextView = null;
                            if (this.LJIIIIZZ == null) {
                                C1693150u3K c1693150u3K = this.LJII;
                                if (c1693150u3K != null) {
                                    viewLIZ = c1693150u3K.LIZ(R.id.up4);
                                } else {
                                    viewLIZ = null;
                                }
                                this.LJIIIIZZ = viewLIZ;
                            }
                            if (this.LJIIIZ == null) {
                                C1693150u3K c1693150u3K2 = this.LJII;
                                if (c1693150u3K2 != null) {
                                    duxTextView = (DuxTextView) c1693150u3K2.LIZ(R.id.up5);
                                }
                                this.LJIIIZ = duxTextView;
                            }
                            View view = this.LJIIIIZZ;
                            if (view != null) {
                                ViewExtensionsKt.LJIIIIZZ(view);
                            }
                            DuxTextView duxTextView2 = this.LJIIIZ;
                            if (duxTextView2 != null) {
                                ViewExtensionsKt.LJIIIIZZ(duxTextView2);
                            }
                            View view2 = this.LJIIIIZZ;
                            if (view2 != null) {
                                view2.setBackground(ContextCompat.getDrawable(LJIIIZ(), R.drawable.__res_0x7f084f61));
                            }
                            DuxTextView duxTextView3 = this.LJIIIZ;
                            if (duxTextView3 != null) {
                                duxTextView3.setText(LJIIIZ().getString(R.string.__res_0x7f11868f));
                                return;
                            }
                            return;
                        }
                        View view3 = this.LJIIIIZZ;
                        if (view3 == null) {
                            return;
                        }
                        ViewExtensionsKt.makeGone(view3);
                        return;
                    }
                    View view4 = this.LJIIIIZZ;
                    if (view4 == null) {
                        return;
                    }
                    ViewExtensionsKt.makeGone(view4);
                }
            }

            @Override // X.AbstractC1040350d4Q
            public final void LJIILJJIL(View itemView, RecyclerView.ViewHolder holder) {
                Intrinsics.checkNotNullParameter(itemView, "itemView");
                Intrinsics.checkNotNullParameter(holder, "holder");
                super.LJIILJJIL(itemView, holder);
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.up3);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
                this.LJII = new C1693150u3K((ViewStub) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            }
        }, c2261501DWv, new C1DXX(), new C1DXB(), new C2261771DXw()});
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v0, types: [X.1D25] */
    @Override // com.ss.android.ugc.aweme.familiar.tab.storytab.IProfileStoryTabHolderCreator
    public final C1D25 LIZ(ViewGroup parent, final C1D26 param) {
        FragmentActivity fragmentActivity;
        final ProfileAwemeHolder profileAwemeHolder;
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(param, "param");
        Context context = param.LIZ.LJIIIZ;
        if (param.LJFF) {
            C1DXN c1dxn = new C1DXN(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d2b14, parent, false), "", param.LJII);
            float f = param.LJ;
            profileAwemeHolder = c1dxn;
            if (f >= 0.0f) {
                View view = c1dxn.j;
                profileAwemeHolder = c1dxn;
                if (view instanceof FixedRatioFrameLayout) {
                    ((FixedRatioFrameLayout) view).setWhRatio(f);
                    profileAwemeHolder = c1dxn;
                }
            }
        } else {
            Activity activityLIZ = C0WV8.LIZ(context);
            if (activityLIZ instanceof FragmentActivity) {
                fragmentActivity = (FragmentActivity) activityLIZ;
            } else {
                fragmentActivity = null;
            }
            View viewLJFF = PandaViewUtils.LJFF(fragmentActivity, false);
            if (viewLJFF == null) {
                viewLJFF = new View(context);
            }
            C1DXT c1dxt = new C1DXT();
            c1dxt.LJIIIIZZ = param.LJI;
            C2253121D0p c2253121D0p = param.LIZ;
            c1dxt.LJIIIZ = c2253121D0p.LIZIZ;
            c1dxt.LJIILIIL = true;
            c1dxt.LJIILJJIL = param.LIZIZ;
            c1dxt.LJIILL = param.LIZJ;
            c1dxt.LJIILLIIL = "";
            c1dxt.LJIJJLI = null;
            c1dxt.LJIL = null;
            c1dxt.LJJ = c2253121D0p.LJ;
            C1DXS c1dxs = new C1DXS();
            c1dxs.LJII = param.LJII;
            List listMutableListOf = CollectionsKt__CollectionsKt.mutableListOf(c1dxt, c1dxs);
            listMutableListOf.addAll(param.LIZLLL);
            ProfileAwemeHolder profileAwemeHolder2 = new ProfileAwemeHolder(viewLJFF, listMutableListOf);
            float f2 = param.LJ;
            profileAwemeHolder = profileAwemeHolder2;
            if (f2 >= 0.0f) {
                View view2 = profileAwemeHolder2.itemView;
                profileAwemeHolder = profileAwemeHolder2;
                if (view2 instanceof FixedRatioFrameLayout) {
                    FixedRatioFrameLayout fixedRatioFrameLayout = (FixedRatioFrameLayout) view2;
                    profileAwemeHolder = profileAwemeHolder2;
                    if (fixedRatioFrameLayout != null) {
                        fixedRatioFrameLayout.setWhRatio(f2);
                        profileAwemeHolder = profileAwemeHolder2;
                    }
                }
            }
        }
        final C2253121D0p c2253121D0p2 = param.LIZ;
        return new InterfaceC2253341D1l<Aweme>(profileAwemeHolder, param, c2253121D0p2) { // from class: X.1D25
            public final RecyclerView.ViewHolder a;
            public final C1D26 b;
            public final C2253121D0p c;

            @Override // X.InterfaceC2253341D1l
            public final void LJLJJL() {
            }

            @Override // X.InterfaceC2253341D1l
            public final void onAttachedToWindow() {
            }

            @Override // X.InterfaceC2253341D1l
            public final RecyclerView.ViewHolder LLZZJLIL() {
                return this.a;
            }

            @Override // X.InterfaceC2253341D1l
            public final void LLFFF(int i, Aweme aweme) {
                Aweme data = aweme;
                Intrinsics.checkNotNullParameter(data, "data");
                RecyclerView.ViewHolder viewHolder = this.a;
                if (viewHolder instanceof ProfileAwemeHolder) {
                    ((ProfileAwemeHolder) viewHolder).bind(data);
                } else {
                    if (!(viewHolder instanceof C1DXN)) {
                        return;
                    }
                    ((C1DXN) viewHolder).p2(data, i, true, "", this.c.LIZIZ, this.b.LJI);
                }
            }

            {
                Intrinsics.checkNotNullParameter(profileAwemeHolder, "holder");
                Intrinsics.checkNotNullParameter(param, "param");
                Intrinsics.checkNotNullParameter(c2253121D0p2, "socialTabContext");
                this.a = profileAwemeHolder;
                this.b = param;
                this.c = c2253121D0p2;
            }
        };
    }
}
