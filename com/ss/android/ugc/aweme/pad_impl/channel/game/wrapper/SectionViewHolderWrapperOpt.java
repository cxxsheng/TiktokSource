package com.ss.android.ugc.aweme.pad_impl.channel.game.wrapper;

import X.C109X;
import X.C10BM;
import X.C10BO;
import X.C10CE;
import X.C10CJ;
import X.C19244910Aq;
import X.C1B93;
import X.C1B9A;
import X.C945360abD;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.ViewModelKt;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.o.focusplay.common.CardContextState;
import com.ss.android.ugc.aweme.pad_impl.channel.common.section.base.BasePadChannelSection;
import com.ss.android.ugc.aweme.pad_impl.channel.viewmodel.ChannelDataViewModel;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.ALambdaS86S0201000_38;
import kotlin.jvm.internal.ALambdaS922S0100000_38;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes33.dex */
public final class SectionViewHolderWrapperOpt extends C10BO implements C1B93, C10BM {
    public final ChannelDataViewModel f;
    public final Context g;
    public final C10CJ h;
    public final String i;
    public final int j;
    public final ViewGroup k;
    public C10CJ l;

    /* renamed from: m, reason: collision with root package name */
    public BasePadChannelSection f11502m;

    @Override // X.C1B93
    public final boolean LJJIII() {
        return true;
    }

    @Override // X.C1B93
    public final float LJLLLL() {
        return 1.0f;
    }

    @Override // X.C1B93
    public final float LJZ() {
        return 0.0f;
    }

    @Override // X.C1B93
    public final float LJZI() {
        return 0.0f;
    }

    @Override // X.C1B93
    public final float LJZL() {
        return 1.0f;
    }

    @Override // X.C1B93
    public final void LLLIZZ(int i) {
    }

    @Override // X.C1B93
    public final boolean LLLLLZ() {
        return false;
    }

    @Override // X.C10BO
    public final void k2() {
    }

    @Override // X.C1B93
    public final View LJIJJLI() {
        return C945360abD.LIZ(this);
    }

    @Override // X.C1B93
    public final String LJJIJIIJI() {
        return String.valueOf(hashCode());
    }

    @Override // X.C10BM
    public final boolean LLLLLJIL() {
        BasePadChannelSection basePadChannelSection = this.f11502m;
        if (basePadChannelSection != null) {
            return basePadChannelSection.getNeedFocus();
        }
        return false;
    }

    @Override // X.C1B93
    public final void LJJZZI(CardContextState contextState) {
        Intrinsics.checkNotNullParameter(contextState, "contextState");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onCardLostFocus contextState=");
        sb.append(contextState);
        C109X.LIZLLL("SectionViewHolderWrapper", StringBuilderCache.release(sb));
        BasePadChannelSection basePadChannelSection = this.f11502m;
        if (basePadChannelSection != null) {
            basePadChannelSection.LJII(false);
        }
    }

    public final void m2(BasePadChannelSection sectionView) {
        Intrinsics.checkNotNullParameter(sectionView, "sectionView");
        if (this.f11502m != null) {
            return;
        }
        this.f11502m = sectionView;
        this.k.addView(sectionView);
        BasePadChannelSection basePadChannelSection = this.f11502m;
        if (basePadChannelSection != null) {
            TimonTransmit.android_view_View_post(basePadChannelSection, new Runnable() { // from class: X.10BK
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    Object parent;
                    ViewGroup.LayoutParams layoutParams;
                    View view;
                    View view2;
                    BasePadChannelSection basePadChannelSection2 = this.a.f11502m;
                    Object parent2 = null;
                    if (basePadChannelSection2 != null) {
                        parent = basePadChannelSection2.getParent();
                    } else {
                        parent = null;
                    }
                    if ((parent instanceof ViewGroup) && (view2 = (View) parent) != null) {
                        layoutParams = view2.getLayoutParams();
                        if (layoutParams != null) {
                            layoutParams.height = -2;
                        }
                    } else {
                        layoutParams = null;
                    }
                    BasePadChannelSection basePadChannelSection3 = this.a.f11502m;
                    if (basePadChannelSection3 != null) {
                        parent2 = basePadChannelSection3.getParent();
                    }
                    if ((parent2 instanceof ViewGroup) && (view = (View) parent2) != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, layoutParams);
                    }
                }
            });
        }
        Object obj = this.g;
        if (obj instanceof LifecycleOwner) {
            this.f.Yk1(LifecycleOwnerKt.getLifecycleScope((LifecycleOwner) obj), new ALambdaS922S0100000_38(this, 624));
        }
    }

    @Override // X.C1B93
    public final void LLZZLLIL(CardContextState contextState, C1B9A actionCallback) {
        Intrinsics.checkNotNullParameter(contextState, "contextState");
        Intrinsics.checkNotNullParameter(actionCallback, "actionCallback");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onCardGainFocus contextState=");
        sb.append(contextState);
        sb.append(", actionCallback=");
        sb.append(actionCallback);
        sb.append(", pageKey=");
        sb.append(this.h);
        sb.append(", pageTitle=");
        sb.append(this.i);
        sb.append(", mData=");
        sb.append(this.a);
        sb.append(", ");
        sb.append(0);
        C109X.LIZLLL("SectionViewHolderWrapper", StringBuilderCache.release(sb));
        BasePadChannelSection basePadChannelSection = this.f11502m;
        if (basePadChannelSection != null) {
            basePadChannelSection.LJII(true);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SectionViewHolderWrapperOpt(ChannelDataViewModel mainViewModel, Context context, C10CJ pageKey, String str, int i, ViewGroup containerView) {
        super(containerView);
        Intrinsics.checkNotNullParameter(mainViewModel, "mainViewModel");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(pageKey, "pageKey");
        Intrinsics.checkNotNullParameter(containerView, "containerView");
        this.f = mainViewModel;
        this.g = context;
        this.h = pageKey;
        this.i = str;
        this.j = i;
        this.k = containerView;
        this.l = C10CJ.LJIILJJIL;
    }

    public final void l2(RecyclerView mRecyclerView, C19244910Aq section, int i, int i2, int i3, int i4) {
        BasePadChannelSection basePadChannelSection;
        Intrinsics.checkNotNullParameter(mRecyclerView, "mRecyclerView");
        Intrinsics.checkNotNullParameter(section, "section");
        if (this.d != i2 || (i3 >= 0 && (basePadChannelSection = this.f11502m) != null && i3 == basePadChannelSection.getIndex())) {
            this.d = i2;
            if (i3 > 0) {
                BasePadChannelSection basePadChannelSection2 = this.f11502m;
                if (basePadChannelSection2 != null) {
                    basePadChannelSection2.LJIIIZ(i4, section.LIZJ());
                    return;
                }
                return;
            }
            BasePadChannelSection basePadChannelSection3 = this.f11502m;
            if (basePadChannelSection3 != null) {
                basePadChannelSection3.setFromPage(this.l);
            }
            BasePadChannelSection basePadChannelSection4 = this.f11502m;
            if (basePadChannelSection4 != null) {
                basePadChannelSection4.setCoroutineScope(ViewModelKt.getViewModelScope(this.f));
            }
            BasePadChannelSection basePadChannelSection5 = this.f11502m;
            if (basePadChannelSection5 != null) {
                basePadChannelSection5.setRefreshSectionListener(new ALambdaS86S0201000_38(this, i, section, 3));
            }
            BasePadChannelSection basePadChannelSection6 = this.f11502m;
            if (basePadChannelSection6 == null) {
                return;
            }
            C10CE c10ce = C10CE.LIZ;
            String str = this.f.a;
            c10ce.getClass();
            C10CJ pageKey = C10CE.LJ(str);
            String str2 = this.i;
            Intrinsics.checkNotNullParameter(pageKey, "pageKey");
            basePadChannelSection6.s = i;
            basePadChannelSection6.LJIIL(section, pageKey, str2);
        }
    }
}
