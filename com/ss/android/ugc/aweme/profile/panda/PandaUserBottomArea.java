package com.ss.android.ugc.aweme.profile.panda;

import X.C10TV;
import X.C10UW;
import X.InterfaceC2262951Db0;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.tablayout.DmtTabLayout;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.base.utils.ViewUtils;
import com.ss.android.ugc.aweme.pad_api.profile.IPadUIService;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.profile.panda.utils.PandaViewUtils;
import com.ss.android.ugc.aweme.profile.ui.widget.LocateAwemeInListBtn;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS869S0100000_38;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes33.dex */
public final class PandaUserBottomArea extends C10TV implements InterfaceC2262951Db0 {
    public ViewGroup e;
    public PandaAdBottomContainer f;
    public C10UW h;
    public final String d = "PandaUserBottomArea";
    public final Lazy g = LazyKt__LazyJVMKt.lazy(new ALambdaS869S0100000_38(this, 563));

    @Override // X.C10TV
    public final void LJJLI(User user) {
        Intrinsics.checkNotNullParameter(user, "user");
    }

    @Override // X.InterfaceC565670M0k
    public final void eC() {
    }

    @Override // X.InterfaceC2262951Db0
    public final void onTabUnselected(DmtTabLayout.Tab tab) {
        Intrinsics.checkNotNullParameter(tab, "tab");
    }

    @Override // X.C10TV
    public final String LJJIJIL() {
        return this.d;
    }

    @Override // X.C10TV
    public final View LJJJJZ() {
        return this.e;
    }

    @Override // X.C10TV
    public final void LJJIIZI() {
        PandaViewUtils.LJIIIZ(this.e);
    }

    public final LocateAwemeInListBtn LJJLJ() {
        return (LocateAwemeInListBtn) this.g.getValue();
    }

    @Override // X.InterfaceC2262951Db0
    public final int[] a5() {
        int[] iArr = new int[2];
        LocateAwemeInListBtn locateAwemeInListBtnLJJLJ = LJJLJ();
        if (locateAwemeInListBtnLJJLJ != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(locateAwemeInListBtnLJJLJ, iArr);
        }
        return iArr;
    }

    @Override // X.InterfaceC2262951Db0
    public final int getHeight() {
        LocateAwemeInListBtn locateAwemeInListBtnLJJLJ = LJJLJ();
        if (locateAwemeInListBtnLJJLJ != null) {
            return locateAwemeInListBtnLJJLJ.getHeight();
        }
        return 0;
    }

    @Override // X.InterfaceC2262951Db0
    public final boolean x8() {
        LocateAwemeInListBtn locateAwemeInListBtnLJJLJ = LJJLJ();
        if (locateAwemeInListBtnLJJLJ == null || locateAwemeInListBtnLJJLJ.getVisibility() != 0) {
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC2262951Db0
    public final boolean isLoading() {
        LocateAwemeInListBtn locateAwemeInListBtnLJJLJ = LJJLJ();
        if (locateAwemeInListBtnLJJLJ == null || locateAwemeInListBtnLJJLJ.d.getVisibility() != 0) {
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC2262951Db0
    public final void startLoading() {
        LocateAwemeInListBtn locateAwemeInListBtnLJJLJ = LJJLJ();
        if (locateAwemeInListBtnLJJLJ != null) {
            locateAwemeInListBtnLJJLJ.c.setVisibility(8);
            locateAwemeInListBtnLJJLJ.d.setVisibility(0);
            locateAwemeInListBtnLJJLJ.d.startAnimation(locateAwemeInListBtnLJJLJ.e);
        }
    }

    @Override // X.InterfaceC2262951Db0
    public final void hu0(boolean z) {
        LocateAwemeInListBtn locateAwemeInListBtnLJJLJ = LJJLJ();
        if (locateAwemeInListBtnLJJLJ != null) {
            locateAwemeInListBtnLJJLJ.setColorStyle(z);
        }
    }

    @Override // X.InterfaceC2262951Db0
    public final void je0(boolean z) {
        LocateAwemeInListBtn locateAwemeInListBtnLJJLJ = LJJLJ();
        if (locateAwemeInListBtnLJJLJ != null) {
            locateAwemeInListBtnLJJLJ.LIZIZ(z);
        }
    }

    @Override // X.InterfaceC2262951Db0
    public final void s71(int i) {
        LocateAwemeInListBtn locateAwemeInListBtnLJJLJ = LJJLJ();
        if (locateAwemeInListBtnLJJLJ != null) {
            locateAwemeInListBtnLJJLJ.setText(i);
        }
    }

    @Override // X.InterfaceC2262951Db0
    public final void setOnClickListener(View.OnClickListener onClickListener) {
        LocateAwemeInListBtn locateAwemeInListBtnLJJLJ = LJJLJ();
        if (locateAwemeInListBtnLJJLJ != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(locateAwemeInListBtnLJJLJ, onClickListener);
        }
    }

    @Override // X.C10TV
    public final void LJJJZ(User user) {
        LocateAwemeInListBtn locateAwemeInListBtnLJJLJ;
        ViewGroup.LayoutParams layoutParams;
        ViewGroup.LayoutParams layoutParams2;
        ViewGroup.LayoutParams layoutParams3;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        ViewGroup.MarginLayoutParams marginLayoutParams2;
        ViewGroup.LayoutParams layoutParams4;
        ViewGroup.LayoutParams layoutParams5;
        Intrinsics.checkNotNullParameter(user, "user");
        ViewGroup viewGroup = this.e;
        Lazy lazy = PandaViewUtils.LIZ;
        ViewUtils.LJIILLIIL(viewGroup);
        if (IPadUIService.LIZ.getInstance().LJIILJJIL() && (locateAwemeInListBtnLJJLJ = LJJLJ()) != null && (layoutParams = locateAwemeInListBtnLJJLJ.getLayoutParams()) != null) {
            int i = layoutParams.width;
            LocateAwemeInListBtn locateAwemeInListBtnLJJLJ2 = LJJLJ();
            if (locateAwemeInListBtnLJJLJ2 != null && (layoutParams2 = locateAwemeInListBtnLJJLJ2.getLayoutParams()) != null) {
                int i2 = layoutParams2.height;
                LocateAwemeInListBtn locateAwemeInListBtnLJJLJ3 = LJJLJ();
                if (locateAwemeInListBtnLJJLJ3 != null && (layoutParams5 = locateAwemeInListBtnLJJLJ3.getLayoutParams()) != null) {
                    layoutParams5.width = MathKt__MathJVMKt.roundToInt(i * 1.3f);
                }
                LocateAwemeInListBtn locateAwemeInListBtnLJJLJ4 = LJJLJ();
                if (locateAwemeInListBtnLJJLJ4 != null && (layoutParams4 = locateAwemeInListBtnLJJLJ4.getLayoutParams()) != null) {
                    layoutParams4.height = MathKt__MathJVMKt.roundToInt(i2 * 1.3f);
                }
                LocateAwemeInListBtn locateAwemeInListBtnLJJLJ5 = LJJLJ();
                ViewGroup.LayoutParams layoutParams6 = null;
                if (locateAwemeInListBtnLJJLJ5 != null) {
                    layoutParams3 = locateAwemeInListBtnLJJLJ5.getLayoutParams();
                } else {
                    layoutParams3 = null;
                }
                if ((layoutParams3 instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams3) != null) {
                    marginLayoutParams2.rightMargin = UnitUtils.dp2px(32.0d);
                }
                LocateAwemeInListBtn locateAwemeInListBtnLJJLJ6 = LJJLJ();
                if (locateAwemeInListBtnLJJLJ6 != null) {
                    layoutParams6 = locateAwemeInListBtnLJJLJ6.getLayoutParams();
                }
                if ((layoutParams6 instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams6) != null) {
                    marginLayoutParams.bottomMargin = UnitUtils.dp2px(44.0d);
                }
            }
        }
    }

    @Override // X.InterfaceC2262951Db0
    public final void Pd0(int i, boolean z) {
        LocateAwemeInListBtn locateAwemeInListBtnLJJLJ = LJJLJ();
        if (locateAwemeInListBtnLJJLJ != null) {
            locateAwemeInListBtnLJJLJ.LIZ(i, z);
        }
    }

    @Override // X.C10TV
    public final View LJJJJZI(ViewGroup viewGroup, FragmentActivity activity) {
        ViewGroup viewGroup2;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNull(viewGroup);
        this.e = viewGroup;
        ViewGroup viewGroup3 = null;
        if (viewGroup != null) {
            viewGroup2 = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.jd_);
        } else {
            viewGroup2 = null;
        }
        LJJLIIIIJ(PandaFollowReqView.class, activity, viewGroup2);
        ViewGroup viewGroup4 = this.e;
        if (viewGroup4 != null) {
            viewGroup3 = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup4, R.id.u1n);
        }
        this.f = (PandaAdBottomContainer) LJJLIIIIJ(PandaAdBottomContainer.class, activity, viewGroup3);
        PandaViewUtils.LJIIIZ(this.e);
        return this.e;
    }
}
