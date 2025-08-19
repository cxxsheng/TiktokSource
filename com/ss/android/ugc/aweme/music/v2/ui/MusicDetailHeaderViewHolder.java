package com.ss.android.ugc.aweme.music.v2.ui;

import X.AbstractC1336940kmn;
import X.C05N3;
import X.C1336800kmZ;
import X.C1336870kmg;
import X.C1336910kmk;
import android.content.Context;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewModelProvider;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.DeviceUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.music.model.MusicDetail;
import com.ss.android.ugc.aweme.music.pagedata.MusicDetailFragmentData;
import com.ss.android.ugc.aweme.music.v2.ab.MusicDetailPageStyleOptimized;
import com.ss.android.ugc.aweme.music.v2.header.LunaMusicDetailHeadView;
import com.ss.android.ugc.aweme.music.v2.presenter.MusicCardShowPresenter;
import com.ss.android.ugc.aweme.music.v2.presenter.MusicDetailHeadPresenter;
import com.ss.android.ugc.aweme.musicdsp.MusicDetailHeaderPageData;
import com.ss.android.ugc.aweme.trends.ab.TrendsLargeFontAdaptMusicDetailAB;
import com.ss.android.ugc.aweme.utils.ViewExKt;
import com.ss.android.ugc.aweme.utils.ViewExtentionKt;
import java.util.ArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS859S0100000_28;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes22.dex */
public final class MusicDetailHeaderViewHolder extends AbstractC1336940kmn {
    public final View a;
    public final MusicDetailFragmentData b;
    public final MusicDetailHeaderPageData c;
    public final LunaMusicDetailHeadView d;
    public final MusicDetailHeadPresenter e;
    public final MusicCardShowPresenter f;
    public final Lazy g;
    public final Lazy h;
    public C05N3 i;

    @Override // X.AbstractC1336940kmn
    public final void h2() {
        this.e.LJIJ();
    }

    @Override // X.AbstractC1336940kmn
    public final void i2() {
        C1336910kmk c1336910kmk;
        MusicDetailFragmentData musicDetailFragmentData;
        MusicDetailHeadPresenter musicDetailHeadPresenter = this.e;
        MusicDetail musicDetail = musicDetailHeadPresenter.LJIIL;
        if (musicDetail != null && (c1336910kmk = musicDetailHeadPresenter.LJII) != null && (musicDetailFragmentData = c1336910kmk.c) != null) {
            ((ArrayList) c1336910kmk.al1(musicDetail, musicDetailFragmentData).c).remove(musicDetailHeadPresenter);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:103:0x022d A[PHI: r1
      0x022d: PHI (r1v21 X.0knZ) = (r1v20 X.0knZ), (r1v22 X.0knZ) binds: [B:100:0x021f, B:102:0x022b] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:106:0x0237  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void j2(com.ss.android.ugc.aweme.music.model.MusicDetail r15) {
        /*
            Method dump skipped, instructions count: 627
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.music.v2.ui.MusicDetailHeaderViewHolder.j2(com.ss.android.ugc.aweme.music.model.MusicDetail):void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MusicDetailHeaderViewHolder(View rootView, MusicDetailFragmentData pageData, MusicDetailHeaderPageData headerPageData, LifecycleOwner lifecycleOwner, ViewModelProvider viewModelProvider) {
        boolean z;
        super(rootView);
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        Intrinsics.checkNotNullParameter(pageData, "pageData");
        Intrinsics.checkNotNullParameter(headerPageData, "headerPageData");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(viewModelProvider, "viewModelProvider");
        this.a = rootView;
        this.b = pageData;
        this.c = headerPageData;
        Intrinsics.checkNotNull(rootView, "null cannot be cast to non-null type android.view.ViewGroup");
        ViewGroup viewGroup = (ViewGroup) rootView;
        Context context = viewGroup.getContext();
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        LunaMusicDetailHeadView lunaMusicDetailHeadView = new LunaMusicDetailHeadView(viewGroup, (FragmentActivity) context, pageData, headerPageData, viewModelProvider);
        this.d = lunaMusicDetailHeadView;
        Context context2 = rootView.getContext();
        Intrinsics.checkNotNull(context2, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        MusicDetailHeadPresenter musicDetailHeadPresenter = new MusicDetailHeadPresenter((FragmentActivity) context2, lunaMusicDetailHeadView, pageData, lifecycleOwner, viewModelProvider);
        this.e = musicDetailHeadPresenter;
        this.f = new MusicCardShowPresenter(rootView, pageData, viewModelProvider);
        this.g = LazyKt__LazyJVMKt.lazy(new ALambdaS859S0100000_28(this, 463));
        this.h = LazyKt__LazyJVMKt.lazy(new ALambdaS859S0100000_28(this, 464));
        lunaMusicDetailHeadView.LJIIIIZZ(musicDetailHeadPresenter);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.rql);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            if (pageData.getCandidateMusic() != null) {
                z = true;
            } else {
                z = false;
            }
            ViewExtentionKt.LIZIZ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, z);
        }
        if (TrendsLargeFontAdaptMusicDetailAB.LIZIZ(pageData)) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.kkj);
            if ((viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 instanceof View) && viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
                ViewExKt.LIZJ(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 44, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2);
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setPadding(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.getPaddingLeft(), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 8, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.getPaddingRight(), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.getPaddingBottom());
            }
        }
        if (C1336870kmg.LIZIZ(pageData)) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.kkj);
            if ((viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 instanceof View) && viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 != null) {
                float f = 8;
                ViewExKt.LIZJ(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3);
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3.setPadding(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3.getPaddingLeft(), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3.getPaddingRight(), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
            }
        }
        if (MusicDetailPageStyleOptimized.LIZ() && C1336800kmZ.LJI(pageData)) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.kkj);
            if ((viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 instanceof View) && viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 != null) {
                ViewExKt.LIZJ(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 0, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4);
            }
        }
        if ((!pageData.isMultiDetail() && !C1336870kmg.LIZIZ(pageData)) || !DeviceUtils.isSamsung()) {
            return;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.rrx);
        if (!(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 instanceof View) || viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 == null) {
            return;
        }
        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5.setPadding(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5.getPaddingLeft(), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5.getPaddingRight(), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5.getPaddingBottom());
    }
}
