package com.ss.android.ugc.aweme.feed.recommend.component;

import X.C08CP;
import X.C19452010wl;
import X.C1D39;
import X.C1D3F;
import X.C20276614Fl;
import X.C21620319cc;
import X.C2253531D2e;
import X.C2253641D2p;
import X.C556160Lkp;
import X.C827630WRy;
import X.C958403i7;
import Y.ACListenerS2S3200000_48;
import Y.AObjectS183S0100000_48;
import android.animation.ValueAnimator;
import android.content.Context;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.ss.android.ugc.aweme.base.ui.TagLayout;
import com.ss.android.ugc.aweme.base.utils.NetworkStateManager;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.RelationLabelHelper;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.recommend.ui.IFamiliarRecommendTagHandler;
import java.lang.ref.WeakReference;
import java.util.HashSet;
import java.util.LinkedHashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS879S0100000_48;
import kotlin.jvm.internal.ALambdaS924S0100000_40;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes44.dex */
public final class FamiliarRecommendTagHandler implements IFamiliarRecommendTagHandler {
    public final Context LIZ;
    public final ViewGroup LIZIZ;
    public View LIZJ;
    public C827630WRy LIZLLL;
    public C958403i7 LJ;
    public C1D3F LJFF;
    public Aweme LJI;
    public String LJII = "";
    public String LJIIIIZZ = "";
    public final AObjectS183S0100000_48 LJIIIZ = new AObjectS183S0100000_48(this, 23);
    public VideoItemParams LJIIJ;

    @Override // com.ss.android.ugc.aweme.feed.recommend.ui.IFamiliarRecommendTagHandler
    public final void LJIIIZ() {
        C827630WRy c827630WRy = this.LIZLLL;
        if (c827630WRy != null) {
            c827630WRy.LIZ();
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.recommend.ui.IFamiliarRecommendTagHandler
    public final void onPageSelected() {
        C827630WRy c827630WRy = this.LIZLLL;
        if (c827630WRy != null) {
            c827630WRy.LIZJ();
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.recommend.ui.IFamiliarRecommendTagHandler
    public final void LIZ() {
        ValueAnimator valueAnimator;
        C958403i7 c958403i7 = this.LJ;
        if (c958403i7 != null) {
            WeakReference<ValueAnimator> weakReference = c958403i7.LIZ;
            if (weakReference != null && (valueAnimator = weakReference.get()) != null) {
                valueAnimator.cancel();
            }
            this.LJ = null;
        }
        LJIIIZ();
    }

    @Override // com.ss.android.ugc.aweme.feed.recommend.ui.IFamiliarRecommendTagHandler
    public final void LJII() {
        C827630WRy c827630WRy = this.LIZLLL;
        if (c827630WRy != null) {
            ViewGroup viewGroup = this.LIZIZ;
            if (viewGroup != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, c827630WRy);
            }
            this.LIZLLL = null;
        }
        View view = this.LIZJ;
        if (view != null) {
            ViewGroup viewGroup2 = this.LIZIZ;
            if (viewGroup2 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup2, view);
            }
            this.LIZJ = null;
        }
    }

    public final void LJIILIIL() {
        C827630WRy c827630WRyLIZJ;
        if (this.LIZLLL == null) {
            Context context = this.LIZ;
            if (context != null) {
                c827630WRyLIZJ = C2253641D2p.LIZIZ.LIZJ(context);
            } else {
                c827630WRyLIZJ = null;
            }
            this.LIZLLL = c827630WRyLIZJ;
            C556160Lkp.LIZ.LJJIIJ(C08CP.LIZ(new ALambdaS924S0100000_40(this, 110)), this.LJIIIZ);
        }
        LJIILL();
    }

    public final void LJIILJJIL() {
        if (C21620319cc.LIZIZ.LIZJ().LIZJ() != null) {
            return;
        }
        C19452010wl c19452010wl = C19452010wl.LIZIZ;
        if (!c19452010wl.LIZ().LIZ()) {
            return;
        }
        c19452010wl.LIZ().LIZIZ(this.LIZIZ, null, 28);
    }

    public final void LJIILL() {
        ViewGroup.LayoutParams layoutParams;
        int iIntValue;
        ViewGroup viewGroup = this.LIZIZ;
        ViewGroup.LayoutParams layoutParams2 = null;
        if (viewGroup != null) {
            layoutParams = viewGroup.getLayoutParams();
        } else {
            layoutParams = null;
        }
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            ViewGroup viewGroup2 = this.LIZIZ;
            if (viewGroup2 != null) {
                layoutParams2 = viewGroup2.getLayoutParams();
            }
            Intrinsics.checkNotNull(layoutParams2, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams2;
            marginLayoutParams.height = UnitUtils.dp2px(28.0d);
            Integer numLJIILIIL = C21620319cc.LIZIZ.LIZJ().LJIILIIL();
            if (numLJIILIIL != null) {
                iIntValue = numLJIILIIL.intValue();
            } else {
                iIntValue = 9;
            }
            marginLayoutParams.bottomMargin = UnitUtils.dp2px(iIntValue);
            marginLayoutParams.rightMargin = UnitUtils.dp2px(12.0d);
            ViewGroup viewGroup3 = this.LIZIZ;
            if (viewGroup3 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewGroup3, marginLayoutParams);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.recommend.ui.IFamiliarRecommendTagHandler
    public final void LIZJ(C1D39 c1d39) {
        this.LJFF = c1d39;
    }

    @Override // com.ss.android.ugc.aweme.feed.recommend.ui.IFamiliarRecommendTagHandler
    public final void LIZIZ(Object obj) {
        if (obj instanceof VideoItemParams) {
            this.LJIIJ = (VideoItemParams) obj;
        }
    }

    public final void LJIIJJI(int i) {
        int iDp2px;
        View view = this.LIZJ;
        if (view == null || view.getParent() == null) {
            C19452010wl c19452010wl = C19452010wl.LIZIZ;
            if (c19452010wl.LIZIZ().LJ()) {
                iDp2px = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, c19452010wl.LIZ().LIZLLL().LIZ, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            } else {
                iDp2px = UnitUtils.dp2px(28.0d);
                Integer numLJ = c19452010wl.LIZ().LJ(Integer.valueOf(iDp2px));
                if (numLJ != null) {
                    iDp2px = numLJ.intValue();
                }
            }
            ViewGroup viewGroup = this.LIZIZ;
            if (viewGroup != null) {
                viewGroup.addView(this.LIZJ, new LinearLayout.LayoutParams(-2, iDp2px));
            }
        }
        LJIILL();
        LJIILJJIL();
        View view2 = this.LIZJ;
        if (view2 != null) {
            view2.setVisibility(i);
        }
    }

    public FamiliarRecommendTagHandler(Context context, ViewGroup viewGroup) {
        this.LIZ = context;
        this.LIZIZ = viewGroup;
    }

    public final void LJIIJ(int i, Aweme aweme) {
        int iDp2px;
        C827630WRy c827630WRy = this.LIZLLL;
        if (c827630WRy == null || c827630WRy.getParent() == null) {
            C19452010wl c19452010wl = C19452010wl.LIZIZ;
            if (c19452010wl.LIZIZ().LJ()) {
                iDp2px = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, c19452010wl.LIZ().LJFF().LIZ, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            } else {
                iDp2px = UnitUtils.dp2px(28.0d);
                Integer numLJ = c19452010wl.LIZ().LJ(Integer.valueOf(iDp2px));
                if (numLJ != null) {
                    iDp2px = numLJ.intValue();
                }
            }
            ViewGroup viewGroup = this.LIZIZ;
            if (viewGroup != null) {
                viewGroup.addView(this.LIZLLL, new LinearLayout.LayoutParams(-2, iDp2px));
            }
        }
        LJIILL();
        LJIILJJIL();
        C2253641D2p.LIZIZ.LJJLJ(aweme);
        C827630WRy c827630WRy2 = this.LIZLLL;
        if (c827630WRy2 != null) {
            c827630WRy2.setVisibility(i);
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.recommend.ui.IFamiliarRecommendTagHandler
    public final void LJFF(Aweme aweme, String str, String str2) {
        String aid;
        if (this.LIZLLL == null) {
            return;
        }
        C2253641D2p c2253641D2p = C2253641D2p.LIZIZ;
        c2253641D2p.LJJLIIIJLLLLLLLZ(aweme, "social_content_anchor_show", str, str2);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        String strLIZ = C20276614Fl.LIZ(aweme);
        if (strLIZ != null) {
            linkedHashMap.put("select_label", strLIZ);
        }
        c2253641D2p.LJIILL(aweme, str, str2, linkedHashMap);
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        c2253641D2p.LJIIIIZZ(aid);
    }

    @Override // com.ss.android.ugc.aweme.feed.recommend.ui.IFamiliarRecommendTagHandler
    public final IFamiliarRecommendTagHandler.BindResult LJ(Aweme aweme, String str, String str2) {
        if (aweme == null) {
            return IFamiliarRecommendTagHandler.BindResult.NONE;
        }
        this.LJI = aweme;
        this.LJII = str;
        this.LJIIIIZZ = str2;
        if (RelationLabelHelper.LIZLLL(aweme) && C2253641D2p.LIZIZ.LJJIIZI(aweme, str)) {
            C1D3F c1d3f = this.LJFF;
            if (c1d3f != null) {
                TagLayout tagLayout = ((C1D39) c1d3f).LIZ;
                Boolean bool = Boolean.TRUE;
                HashSet<String> hashSet = TagLayout.n;
                tagLayout.LJIIJ(bool);
            }
            C2253641D2p c2253641D2p = C2253641D2p.LIZIZ;
            if (c2253641D2p.LJIJJLI(aweme, str)) {
                ViewGroup viewGroup = this.LIZIZ;
                if (viewGroup != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, this.LIZLLL);
                }
                this.LIZLLL = null;
                LJIIL(aweme, null, str, str2);
                LJIIJJI(0);
                c2253641D2p.LJJJIL(this.LIZJ);
                return IFamiliarRecommendTagHandler.BindResult.RECOMMEND_GUIDE_TAG;
            }
            ViewGroup viewGroup2 = this.LIZIZ;
            if (viewGroup2 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup2, this.LIZJ);
            }
            this.LIZJ = null;
            LJIILIIL();
            LJIIJ(0, aweme);
            C827630WRy c827630WRy = this.LIZLLL;
            if (c827630WRy != null) {
                if (str == null) {
                    str = "";
                }
                c827630WRy.LIZIZ(aweme, str, str2);
            }
            c2253641D2p.LJJJIL(this.LIZLLL);
            return IFamiliarRecommendTagHandler.BindResult.RECOMMEND_TAG;
        }
        return IFamiliarRecommendTagHandler.BindResult.NONE;
    }

    public final void LJIIL(Aweme aweme, String str, String str2, String str3) {
        View viewLJJII;
        if (this.LIZJ == null) {
            ViewGroup viewGroup = this.LIZIZ;
            if (viewGroup != null) {
                viewLJJII = C2253641D2p.LIZIZ.LJJII(aweme, viewGroup, str, new ACListenerS2S3200000_48(aweme, str2, str3, str, this, 0));
            } else {
                viewLJJII = null;
            }
            this.LIZJ = viewLJJII;
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.recommend.ui.IFamiliarRecommendTagHandler
    public final void LJI(Aweme aweme, String str, String str2, String str3) {
        C827630WRy c827630WRy;
        Boolean boolValueOf;
        C2253641D2p c2253641D2p = C2253641D2p.LIZIZ;
        if (c2253641D2p.LJJIZ(aweme, str)) {
            C827630WRy c827630WRy2 = this.LIZLLL;
            if (c827630WRy2 != null && c827630WRy2.getParent() != null && (c827630WRy = this.LIZLLL) != null && c827630WRy.getVisibility() == 0) {
                C827630WRy c827630WRy3 = this.LIZLLL;
                if (c827630WRy3 != null) {
                    boolValueOf = Boolean.valueOf(c827630WRy3.LIZLLL(aweme));
                } else {
                    boolValueOf = null;
                }
                if (Intrinsics.areEqual(boolValueOf, Boolean.TRUE)) {
                    C2253531D2e c2253531D2e = new C2253531D2e();
                    c2253531D2e.LIZ = aweme;
                    c2253531D2e.LIZIZ = str;
                    c2253531D2e.LIZJ = "show";
                    c2253531D2e.LIZLLL = "plus_one";
                    c2253531D2e.LJII = str3;
                    c2253531D2e.LJ = 1;
                    c2253531D2e.LJFF = str2;
                    c2253641D2p.LJIIJ(c2253531D2e);
                    return;
                }
                return;
            }
            return;
        }
        C827630WRy c827630WRy4 = this.LIZLLL;
        if (c827630WRy4 != null) {
            c827630WRy4.LIZ();
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.recommend.ui.IFamiliarRecommendTagHandler
    public final void LJIIIIZZ(final Aweme aweme, final Boolean bool, final String str, final boolean z) {
        if (aweme == null) {
            return;
        }
        if (!NetworkStateManager.getInstance().LIZ()) {
            DmtToast.makeNegativeToast(this.LIZ, "网络不可用").show();
            return;
        }
        C1D3F c1d3f = this.LJFF;
        if (c1d3f != null) {
            TagLayout tagLayout = ((C1D39) c1d3f).LIZ;
            Boolean bool2 = Boolean.TRUE;
            HashSet<String> hashSet = TagLayout.n;
            tagLayout.LJIIJ(bool2);
        }
        if (this.LIZLLL == null) {
            LJIILIIL();
        }
        LJIIJ(8, aweme);
        C2253641D2p.LIZIZ.LJIJJ(aweme.getAid(), false);
        if (this.LJ == null) {
            this.LJ = new C958403i7();
        }
        C958403i7 c958403i7 = this.LJ;
        if (c958403i7 != null) {
            c958403i7.LIZ(this.LIZJ, this.LIZLLL, new Function0<Unit>() { // from class: com.ss.android.ugc.aweme.feed.recommend.component.FamiliarRecommendTagHandler$guideTagToRecommendTagAnim$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Unit invoke() {
                    FamiliarRecommendTagHandler familiarRecommendTagHandler = this.this$0;
                    ViewGroup viewGroup = familiarRecommendTagHandler.LIZIZ;
                    if (viewGroup != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, familiarRecommendTagHandler.LIZJ);
                    }
                    this.this$0.LIZJ = null;
                    if (Intrinsics.areEqual(bool, Boolean.TRUE)) {
                        C2253531D2e c2253531D2e = new C2253531D2e();
                        c2253531D2e.LIZ = aweme;
                        c2253531D2e.LIZJ = "click";
                        c2253531D2e.LJIIJ = z;
                        c2253531D2e.LIZIZ = str;
                        C2253641D2p.LIZIZ.LJJIIZ(c2253531D2e, "label");
                    }
                    return Unit.INSTANCE;
                }
            });
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.recommend.ui.IFamiliarRecommendTagHandler
    public final boolean LIZLLL(Aweme aweme, String str, String str2, String str3, String str4) {
        if (aweme == null) {
            return false;
        }
        C827630WRy c827630WRy = this.LIZLLL;
        if (c827630WRy != null && c827630WRy.getVisibility() == 0) {
            return false;
        }
        View view = this.LIZJ;
        if (view != null && view.getVisibility() == 0) {
            return false;
        }
        C2253641D2p c2253641D2p = C2253641D2p.LIZIZ;
        if (!c2253641D2p.LJIJI(aweme, str, str2)) {
            return false;
        }
        ViewGroup viewGroup = this.LIZIZ;
        if (viewGroup != null) {
            viewGroup.setVisibility(0);
        }
        C1D3F c1d3f = this.LJFF;
        if (c1d3f != null) {
            TagLayout tagLayout = ((C1D39) c1d3f).LIZ;
            Boolean bool = Boolean.TRUE;
            HashSet<String> hashSet = TagLayout.n;
            tagLayout.LJIIJ(bool);
        }
        if (this.LIZJ == null) {
            LJIIL(aweme, str, str2, str3);
        }
        View view2 = this.LIZJ;
        if (view2 != null && view2.getVisibility() == 0) {
            return false;
        }
        LJIIJJI(8);
        if (this.LJ == null) {
            this.LJ = new C958403i7();
        }
        C958403i7 c958403i7 = this.LJ;
        if (c958403i7 != null) {
            c958403i7.LIZ(this.LIZLLL, this.LIZJ, new ALambdaS879S0100000_48(this, 129));
        }
        c2253641D2p.LJJJI(aweme, str, str2);
        c2253641D2p.LJIJJ(aweme.getAid(), true);
        boolean zLJJLIIIJ = c2253641D2p.LJJLIIIJ(aweme, str2);
        C2253531D2e c2253531D2e = new C2253531D2e();
        c2253531D2e.LIZ = aweme;
        c2253531D2e.LIZIZ = str2;
        c2253531D2e.LJII = str;
        c2253531D2e.LJIIIIZZ = c2253641D2p.LJIIZILJ();
        c2253531D2e.LIZJ = "show";
        String strLJJIJ = c2253641D2p.LJJIJ(aweme);
        if (strLJJIJ == null) {
            strLJJIJ = "label";
        }
        c2253531D2e.LIZLLL = strLJJIJ;
        c2253531D2e.LJ = zLJJLIIIJ ? 1 : 0;
        c2253531D2e.LJFF = str3;
        c2253531D2e.LJI = str4;
        c2253641D2p.LJIIJ(c2253531D2e);
        return true;
    }
}
