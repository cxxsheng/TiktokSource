package com.ss.android.ugc.aweme.feed.long_press_panel.modules.business.hardad.feedback;

import X.C1090680eNb;
import X.C19C0;
import X.C19C4;
import X.C19C5;
import X.C21539119Ba;
import X.C21541619Bz;
import X.InterfaceC1091250eOW;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.android.ttcjpaysdk.base.ktextension.CJPayViewExtensionsKt;
import com.bytedance.dux.button.DuxButton;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.long_press_panel.ab.LppAdaptLargeFontModeExp;
import com.ss.android.ugc.aweme.feed.long_press_panel.model.LongPressPanelContext;
import com.ss.android.ugc.aweme.feed.long_press_panel.modules.business.hardad.feedback.LPPHardAdFeedbackReasonUIManagerV2;
import com.ss.android.ugc.aweme.feed.long_press_panel.utils.LongPressPanelUtils;
import com.ss.android.ugc.aweme.feed.model.AdFeedbackTag;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS928S0100000_44;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public final class LPPHardAdFeedbackReasonUIManagerV2 {
    public final ViewGroup LIZ;
    public final C1090680eNb LIZIZ;
    public C19C4 LIZJ;
    public View LIZLLL;
    public RecyclerView LJ;
    public C21539119Ba LJFF;
    public DuxButton LJI;
    public Function1<? super List<? extends AdFeedbackTag>, Unit> LJII;
    public Function0<Unit> LJIIIIZZ;
    public final C21541619Bz LJIIIZ;

    public final void LIZIZ() {
        int size = ((ArrayList) LIZ()).size();
        if (size == 0) {
            DuxButton duxButton = this.LJI;
            if (duxButton != null) {
                duxButton.setText("提交");
                return;
            }
            return;
        }
        DuxButton duxButton2 = this.LJI;
        if (duxButton2 == null) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("提交（");
        sb.append(size);
        sb.append((char) 65289);
        duxButton2.setText(StringBuilderCache.release(sb));
    }

    public final List<AdFeedbackTag> LIZ() {
        ArrayList arrayList = new ArrayList();
        C19C4 c19c4 = this.LIZJ;
        Intrinsics.checkNotNull(c19c4, "null cannot be cast to non-null type com.ss.android.ugc.aweme.feed.long_press_panel.modules.business.hardad.feedback.FeedbackReasonState.Show");
        for (AdFeedbackTag adFeedbackTag : ((C19C0) c19c4).LIZJ) {
            if (adFeedbackTag.isSelect()) {
                arrayList.add(adFeedbackTag);
                List<AdFeedbackTag> subAdFeedbackTag = adFeedbackTag.getSubAdFeedbackTag();
                if (subAdFeedbackTag != null) {
                    for (AdFeedbackTag adFeedbackTag2 : subAdFeedbackTag) {
                        if (adFeedbackTag2.isSelect()) {
                            arrayList.add(adFeedbackTag2);
                        }
                    }
                }
            }
        }
        return arrayList;
    }

    public final void LIZJ(C19C0 state) {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        Intrinsics.checkNotNullParameter(state, "state");
        if (Intrinsics.areEqual(this.LIZJ, C19C5.LIZ)) {
            ViewGroup viewGroup = this.LIZ;
            View view = this.LIZLLL;
            if (view == null) {
                Intrinsics.throwUninitializedPropertyAccessException("reasonRoot");
                view = null;
            }
            if (viewGroup.indexOfChild(view) == -1) {
                ViewGroup viewGroup2 = this.LIZ;
                View view2 = this.LIZLLL;
                if (view2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("reasonRoot");
                    view2 = null;
                }
                viewGroup2.addView(view2);
            }
        }
        ViewGroup viewGroup3 = this.LIZ;
        ViewExtensionsKt.LJIIIIZZ(viewGroup3);
        ViewGroup.LayoutParams layoutParams = viewGroup3.getLayoutParams();
        if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
            marginLayoutParams.height = state.LIZ;
            marginLayoutParams.topMargin = state.LIZIZ;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewGroup3, marginLayoutParams);
        }
        C21539119Ba c21539119Ba = this.LJFF;
        if (c21539119Ba != null) {
            FragmentActivity fragmentActivityLIZIZ = this.LIZIZ.LIZIZ.LIZIZ();
            List<AdFeedbackTag> list = CollectionsKt___CollectionsKt.toMutableList((Collection) state.LIZJ);
            int i = state.LJII;
            Function1<AdFeedbackTag, Unit> function1 = state.LIZLLL;
            LPPHardAdFeedbackReasonUIManagerV2$show$2 lPPHardAdFeedbackReasonUIManagerV2$show$2 = new LPPHardAdFeedbackReasonUIManagerV2$show$2(this);
            Intrinsics.checkNotNullParameter(list, "list");
            c21539119Ba.b = list;
            c21539119Ba.e = fragmentActivityLIZIZ;
            c21539119Ba.c = i;
            c21539119Ba.d = lPPHardAdFeedbackReasonUIManagerV2$show$2;
            c21539119Ba.a = function1;
            c21539119Ba.notifyDataSetChanged();
        }
        this.LJII = state.LJFF;
        this.LJIIIIZZ = state.LJ;
        this.LIZIZ.LIZIZ.LIZ(this.LJIIIZ);
        this.LIZJ = state;
        LIZIZ();
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [X.19Bz] */
    public LPPHardAdFeedbackReasonUIManagerV2(ViewGroup parent, C1090680eNb pUIManager) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(pUIManager, "pUIManager");
        this.LIZ = parent;
        this.LIZIZ = pUIManager;
        this.LIZJ = C19C5.LIZ;
        this.LJIIIZ = new InterfaceC1091250eOW() { // from class: X.19Bz
            @Override // X.InterfaceC1091250eOW
            public final boolean LIZ() {
                LPPHardAdFeedbackReasonUIManagerV2 lPPHardAdFeedbackReasonUIManagerV2 = this.LIZ;
                if (lPPHardAdFeedbackReasonUIManagerV2.LIZJ instanceof C19C0) {
                    ViewExtensionsKt.makeGone(lPPHardAdFeedbackReasonUIManagerV2.LIZ);
                    ViewGroup viewGroup = lPPHardAdFeedbackReasonUIManagerV2.LIZ;
                    View view = lPPHardAdFeedbackReasonUIManagerV2.LIZLLL;
                    if (view == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("reasonRoot");
                        view = null;
                    }
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, view);
                    LongPressPanelContext longPressPanelContext = lPPHardAdFeedbackReasonUIManagerV2.LIZIZ.LIZIZ;
                    C21541619Bz listener = lPPHardAdFeedbackReasonUIManagerV2.LJIIIZ;
                    longPressPanelContext.getClass();
                    Intrinsics.checkNotNullParameter(listener, "listener");
                    longPressPanelContext.LIZIZ.remove(listener);
                    Function0<Unit> function0 = lPPHardAdFeedbackReasonUIManagerV2.LJIIIIZZ;
                    if (function0 != null) {
                        function0.invoke();
                    }
                    lPPHardAdFeedbackReasonUIManagerV2.LIZJ = C19C5.LIZ;
                    return true;
                }
                return false;
            }
        };
        FragmentActivity fragmentActivityLIZIZ = pUIManager.LIZIZ.LIZIZ();
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(pUIManager.LIZIZ.LIZIZ()), R.layout.__res_0x7f0d0934, parent, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        this.LIZLLL = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        View view = null;
        DuxButton duxButton = (DuxButton) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.khv);
        if (duxButton != null) {
            CJPayViewExtensionsKt.setDebouncingOnClickListener(duxButton, new ALambdaS928S0100000_44(this, 119));
        } else {
            duxButton = null;
        }
        this.LJI = duxButton;
        LppAdaptLargeFontModeExp.LIZ.getClass();
        if (LppAdaptLargeFontModeExp.LIZ()) {
            DuxButton duxButton2 = this.LJI;
            if (duxButton2 != null) {
                duxButton2.setTextSize(0, duxButton2.getTextSize() * LppAdaptLargeFontModeExp.LIZIZ());
            }
            if (LppAdaptLargeFontModeExp.LIZLLL()) {
                LongPressPanelUtils longPressPanelUtils = LongPressPanelUtils.LIZ;
                DuxButton duxButton3 = this.LJI;
                longPressPanelUtils.getClass();
                LongPressPanelUtils.LJIJ(longPressPanelUtils, duxButton3, null, null, Integer.valueOf(((Number) LongPressPanelUtils.LJIL.getValue()).intValue()), 6);
            } else {
                LongPressPanelUtils longPressPanelUtils2 = LongPressPanelUtils.LIZ;
                DuxButton duxButton4 = this.LJI;
                longPressPanelUtils2.getClass();
                LongPressPanelUtils.LJIJ(longPressPanelUtils2, duxButton4, null, null, Integer.valueOf(((Number) LongPressPanelUtils.LJJ.getValue()).intValue()), 6);
            }
        }
        this.LJFF = new C21539119Ba();
        View view2 = this.LIZLLL;
        if (view2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("reasonRoot");
        } else {
            view = view2;
        }
        RecyclerView recyclerView = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.khw);
        this.LJ = recyclerView;
        if (recyclerView != null) {
            recyclerView.setAdapter(this.LJFF);
        }
        RecyclerView recyclerView2 = this.LJ;
        if (recyclerView2 != null) {
            GridLayoutManager gridLayoutManager = new GridLayoutManager((Context) fragmentActivityLIZIZ, 2, 1, false);
            gridLayoutManager.setSpanSizeLookup(new GridLayoutManager.SpanSizeLookup() { // from class: X.19C1
                @Override // androidx.recyclerview.widget.GridLayoutManager.SpanSizeLookup
                public final int getSpanSize(int i) {
                    Integer numValueOf;
                    C21539119Ba c21539119Ba = this.LIZ.LJFF;
                    if (c21539119Ba != null && (numValueOf = Integer.valueOf(c21539119Ba.getItemViewType(i))) != null) {
                        if (numValueOf.intValue() != 0) {
                            if (numValueOf != null && numValueOf.intValue() != 1) {
                                if (numValueOf.intValue() != 2 && numValueOf.intValue() != 3) {
                                    return 1;
                                }
                            } else {
                                return 1;
                            }
                        }
                        return 2;
                    }
                    return 1;
                }
            });
            recyclerView2.setLayoutManager(gridLayoutManager);
        }
    }
}
