package com.ss.android.ugc.aweme.c2page.impl.ui.commercialize;

import X.C1975207hj;
import X.C1B9D;
import X.C1BCC;
import X.C20286514Jg;
import X.C2204931BBg;
import X.C2205281BCp;
import X.InterfaceC2205021BBp;
import X.InterfaceC2205301BCr;
import Y.ACListenerS4S0300000_2;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.lighten.loader.SmartImageView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.c2page.impl.helper.RouterUtils;
import com.ss.android.ugc.aweme.commercialize.service.AdRouterTaskFactoryServiceImpl;
import com.ss.android.ugc.aweme.commercialize.utils.CommonAdUtilsKt;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.hotsoon.feed.ab.HotsoonC2ReplaceExp;
import com.ss.android.ugc.aweme.o.c2feed.core.C2ItemViewHolder;
import com.ss.android.ugc.aweme.o.c2feed.core.model.C2Model;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS344S0000000_46;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class C2RecVideoAdCard extends C1BCC {
    public final Lazy r;

    @Override // X.C1BCC, com.ss.android.ugc.aweme.o.c2feed.core.defaultimpl.AbsCard
    public final String getMobCardName() {
        return "C2RecVideoAdCard";
    }

    @Override // X.C1BCC, X.C1B9W, com.ss.android.ugc.aweme.o.c2feed.core.presenter.IC2Card
    public final boolean isMeetCondition(C2Model c2Model) {
        C1B9D c1b9d;
        Aweme aweme = null;
        if ((c2Model instanceof C1B9D) && (c1b9d = (C1B9D) c2Model) != null) {
            aweme = c1b9d.b;
        }
        if (LJJIII(c2Model, aweme) && C1975207hj.LIZ(aweme) && HotsoonC2ReplaceExp.LIZIZ()) {
            return true;
        }
        return false;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2RecVideoAdCard(InterfaceC2205021BBp c2Context, C2204931BBg c2CardConfiguration) {
        super(c2Context, c2CardConfiguration);
        Intrinsics.checkNotNullParameter(c2Context, "c2Context");
        Intrinsics.checkNotNullParameter(c2CardConfiguration, "c2CardConfiguration");
        this.r = LazyKt__LazyJVMKt.lazy(AFLambdaS344S0000000_46.get$arr$(148));
    }

    @Override // com.ss.android.ugc.aweme.o.c2feed.core.defaultimpl.AbsCard
    public final void onViewAttachedToWindow(C2Model c2Model, C2ItemViewHolder holder) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.onViewAttachedToWindow(c2Model, holder);
        ((InterfaceC2205301BCr) this.r.getValue()).LIZ(new C2205281BCp(c2Model, holder));
    }

    @Override // com.ss.android.ugc.aweme.o.c2feed.core.defaultimpl.AbsCard
    public final void onViewDetachedFromWindow(C2Model c2Model, C2ItemViewHolder holder) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.onViewDetachedFromWindow(c2Model, holder);
        ((InterfaceC2205301BCr) this.r.getValue()).LIZJ(new C2205281BCp(c2Model, holder));
    }

    @Override // X.C1BCC, com.ss.android.ugc.aweme.c2page.impl.ui.C2RecBaseCard, X.C1B9W, com.ss.android.ugc.aweme.o.c2feed.core.presenter.IC2Card
    public final void onBindData(C2Model c2Model, C2ItemViewHolder c2ItemViewHolder) throws Throwable {
        C1B9D c1b9d;
        Aweme aweme;
        super.onBindData(c2Model, c2ItemViewHolder);
        if (c2Model == null || c2ItemViewHolder == null) {
            return;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
        if ((c2Model instanceof C1B9D) && (c1b9d = (C1B9D) c2Model) != null && (aweme = c1b9d.b) != null) {
            boolean zLJIIIZ = CommonAdUtilsKt.LJIIIZ(aweme);
            ((InterfaceC2205301BCr) this.r.getValue()).LIZIZ(new C2205281BCp(c2Model, c2ItemViewHolder), new ACListenerS4S0300000_2(this, c2Model, c2ItemViewHolder, 49));
            C20286514Jg.LIZIZ(c2Model, c2ItemViewHolder, zLJIIIZ, new ACListenerS4S0300000_2(this, c2Model, c2ItemViewHolder, 50));
            ViewGroup viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c2ItemViewHolder.itemView, R.id.cxb);
            if (viewGroup != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.cyq);
            }
            if (zLJIIIZ) {
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(0);
                    return;
                } else {
                    if (viewGroup == null) {
                        return;
                    }
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(this.d), R.layout.__res_0x7f0d111b, viewGroup, true);
                    return;
                }
            }
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
                return;
            }
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(8);
        }
    }

    @Override // X.C1BCC
    public final void LJJII(FragmentActivity activity, Aweme aweme, SmartImageView smartImageView) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        if (CommonAdUtilsKt.LJIIIZ(aweme)) {
            AdRouterTaskFactoryServiceImpl.LJIILIIL().LIZJ(this.d, aweme);
        } else {
            RouterUtils.LIZLLL(activity, aweme, smartImageView, -1L);
        }
    }
}
