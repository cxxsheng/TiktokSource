package com.ss.android.ugc.aweme.xsearch.searchstacklist;

import X.C2290181Edp;
import X.InterfaceC2290081Edf;
import X.InterfaceC2290091Edg;
import X.InterfaceC2290161Edn;
import X.InterfaceC2290171Edo;
import X.InterfaceC2290201Edr;
import X.InterfaceC2290231Edu;
import X.InterfaceC2290241Edv;
import X.InterfaceC2290261Edx;
import Y.ASListenerS35S0100000_49;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.lynx.react.bridge.JavaOnlyArray;
import com.lynx.tasm.EventEmitter;
import com.lynx.tasm.behavior.ui.LynxBaseUI;
import com.lynx.tasm.behavior.ui.list.ListViewHolder;
import com.lynx.tasm.behavior.ui.view.UIComponent;
import com.lynx.tasm.event.LynxDetailEvent;
import com.ss.android.ugc.aweme.xsearch.searchstacklist.ILynxSearchStackList;
import com.ss.android.ugc.aweme.xsearch.searchstacklist.SearchStackLayoutManager;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.ALambdaS880S0100000_49;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes46.dex */
public final class SearchStackStyleManager implements InterfaceC2290161Edn, InterfaceC2290241Edv, InterfaceC2290261Edx, InterfaceC2290171Edo, InterfaceC2290201Edr, InterfaceC2290231Edu {
    public final C2290181Edp a;
    public final XSearchStackList b;
    public final Lazy c;
    public boolean d;

    @Override // X.InterfaceC2290231Edu
    public final void destroy() {
    }

    public final SearchStackLayoutManager LJII() {
        return (SearchStackLayoutManager) this.c.getValue();
    }

    @Override // X.InterfaceC2290241Edv
    public final void LIZ(boolean z) {
        LJII().d = z;
    }

    @Override // X.InterfaceC2290201Edr
    public final void LIZIZ(JavaOnlyArray javaOnlyArray) {
        LJII().a = javaOnlyArray;
    }

    @Override // X.InterfaceC2290201Edr
    public final void LJFF(JavaOnlyArray javaOnlyArray) {
        LJII().b = javaOnlyArray;
    }

    @Override // X.InterfaceC2290201Edr
    public final void LJI(JavaOnlyArray javaOnlyArray) {
        LJII().c = javaOnlyArray;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC2290171Edo
    public final void LIZJ(ILynxSearchStackList.ScrollAnchorInfo scrollAnchorInfo) {
        Integer index;
        if (scrollAnchorInfo != null && (index = scrollAnchorInfo.getIndex()) != null) {
            ((RecyclerView) this.b.getView()).smoothScrollToPosition(index.intValue());
        }
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [android.view.View] */
    @Override // X.InterfaceC2290261Edx
    public final void LJ(boolean z) {
        if (z && this.d) {
            this.d = false;
            TimonTransmit.android_view_View_post(this.b.getView(), new Runnable() { // from class: X.1Edj
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    final SearchStackLayoutManager searchStackLayoutManagerLJII = this.a.LJII();
                    Animator animator = searchStackLayoutManagerLJII.o;
                    if (animator != null) {
                        animator.cancel();
                    }
                    searchStackLayoutManagerLJII.o = new AnimatorSet();
                    ObjectAnimator objectAnimatorOfInt = ObjectAnimator.ofInt(searchStackLayoutManagerLJII, "animateValue", 0, 108);
                    objectAnimatorOfInt.setDuration(500L);
                    ObjectAnimator objectAnimatorOfInt2 = ObjectAnimator.ofInt(searchStackLayoutManagerLJII, "animateValue", 108, 0);
                    objectAnimatorOfInt2.setDuration(500L);
                    objectAnimatorOfInt2.setStartDelay(100L);
                    ObjectAnimator objectAnimatorOfInt3 = ObjectAnimator.ofInt(searchStackLayoutManagerLJII, "animateValue", 0, 108);
                    objectAnimatorOfInt3.setDuration(500L);
                    objectAnimatorOfInt3.setStartDelay(100L);
                    ObjectAnimator objectAnimatorOfInt4 = ObjectAnimator.ofInt(searchStackLayoutManagerLJII, "animateValue", 108, 0);
                    objectAnimatorOfInt4.setDuration(500L);
                    objectAnimatorOfInt4.setStartDelay(100L);
                    Animator animator2 = searchStackLayoutManagerLJII.o;
                    Intrinsics.checkNotNull(animator2, "null cannot be cast to non-null type android.animation.AnimatorSet");
                    ((AnimatorSet) animator2).playSequentially(objectAnimatorOfInt, objectAnimatorOfInt2, objectAnimatorOfInt3, objectAnimatorOfInt4);
                    Animator animator3 = searchStackLayoutManagerLJII.o;
                    if (animator3 != null) {
                        animator3.start();
                    }
                    Animator animator4 = searchStackLayoutManagerLJII.o;
                    if (animator4 != null) {
                        TimonTransmit.android_animation_Animator_addListener(animator4, new AnimatorListenerAdapter() { // from class: X.1Edi
                            public DelegateAnimatorListener _d_p;

                            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                            public final void onAnimationCancel(Animator animation) {
                                Intrinsics.checkNotNullParameter(animation, "animation");
                                searchStackLayoutManagerLJII.q = 0;
                            }

                            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                            public final void onAnimationEnd(Animator animation) {
                                Intrinsics.checkNotNullParameter(animation, "animation");
                                searchStackLayoutManagerLJII.q = 0;
                            }
                        });
                    }
                }
            });
        }
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [android.view.View] */
    @Override // X.InterfaceC2290161Edn
    public final void LIZLLL(ILynxSearchStackList.HorizontalStyle horizontalStyle) {
        Context context = this.b.getView().getContext();
        if (context != null && horizontalStyle != null) {
            ((SearchStackLayoutManager.StackLayoutHelper) LJII().v.getValue()).LIZLLL = horizontalStyle.getItemScale();
            ((SearchStackLayoutManager.StackLayoutHelper) LJII().v.getValue()).LJ = UIUtils.dip2Px(context, horizontalStyle.getItemSpace());
            LJII().h = (int) UIUtils.dip2Px(context, horizontalStyle.getPreferItemWidth());
            ((SearchStackLayoutManager.StackLayoutHelper) LJII().v.getValue()).LJFF = UIUtils.dip2Px(context, horizontalStyle.getLeftMargin());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public SearchStackStyleManager(C2290181Edp searchStackData, XSearchStackList xSearchStackList) {
        Intrinsics.checkNotNullParameter(searchStackData, "searchStackData");
        Intrinsics.checkNotNullParameter(xSearchStackList, "xSearchStackList");
        this.a = searchStackData;
        this.b = xSearchStackList;
        this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS880S0100000_49(this, 264));
        searchStackData.LJ = this;
        searchStackData.LJII = this;
        searchStackData.LJIIIIZZ = this;
        searchStackData.LJIIL = this;
        searchStackData.LJIILLIIL = this;
        T view = xSearchStackList.getView();
        Intrinsics.checkNotNullExpressionValue(view, "getView(...)");
        final RecyclerView view2 = (RecyclerView) view;
        Intrinsics.checkNotNullParameter(view2, "view");
        view2.setLayoutManager(LJII());
        LJII().f13731t = new InterfaceC2290091Edg() { // from class: X.1Edk
            @Override // X.InterfaceC2290091Edg
            public final void LIZ(int i, int i2) {
                ListViewHolder listViewHolder;
                String str;
                C617840O5b c617840O5b = this.LIZ.a.LJIILIIL;
                if (c617840O5b != null) {
                    c617840O5b.onEvent("scrolltoactive", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("index", Integer.valueOf(i))), null);
                }
                int childCount = view2.getChildCount();
                if (childCount >= 0) {
                    int i3 = 0;
                    while (true) {
                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(view2, i3);
                        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt != null) {
                            RecyclerView.ViewHolder childViewHolder = view2.getChildViewHolder(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt);
                            if ((childViewHolder instanceof ListViewHolder) && (listViewHolder = (ListViewHolder) childViewHolder) != null) {
                                int adapterPosition = listViewHolder.getAdapterPosition();
                                UIComponent uIComponent = listViewHolder.getUIComponent();
                                if (uIComponent != null && uIComponent.getChildCount() > 0) {
                                    LynxBaseUI childAt = uIComponent.getChildAt(0);
                                    EventEmitter eventEmitter = childAt.getLynxContext().getEventEmitter();
                                    if (adapterPosition == i2) {
                                        str = "resigntop";
                                    } else if (adapterPosition == i) {
                                        str = "becometop";
                                    }
                                    eventEmitter.sendCustomEvent(new LynxDetailEvent(childAt.getSign(), str));
                                }
                            }
                        }
                        if (i3 != childCount) {
                            i3++;
                        } else {
                            return;
                        }
                    }
                }
            }
        };
        LJII().u = new InterfaceC2290081Edf() { // from class: X.1Edl
            @Override // X.InterfaceC2290081Edf
            public final void LIZ() {
                C617840O5b c617840O5b = this.LIZ.a.LJIILIIL;
                if (c617840O5b != null) {
                    c617840O5b.onEvent("scrolltobounce", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("position", "right")), null);
                }
            }

            @Override // X.InterfaceC2290081Edf
            public final void LJIJJ() {
                C617840O5b c617840O5b = this.LIZ.a.LJIILIIL;
                if (c617840O5b != null) {
                    c617840O5b.onEvent("scrolltobounce", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("position", "left")), null);
                }
            }
        };
        view2.addOnScrollListener(new ASListenerS35S0100000_49(this, 12));
        this.d = true;
    }
}
