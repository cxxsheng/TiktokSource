package com.ss.android.ugc.aweme.music.v2.ui;

import X.AbstractC1336940kmn;
import X.C1336740kmT;
import X.C1336910kmk;
import X.C869803Lh;
import X.InterfaceC1652506Si;
import android.util.TypedValue;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.ListUpdateCallback;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.common.ab.MusicCardIconSimplify;
import com.ss.android.ugc.aweme.music.model.MusicDetail;
import com.ss.android.ugc.aweme.music.pagedata.MusicDetailFragmentData;
import com.ss.android.ugc.aweme.music.utils.MusicDetailUseLunaInOtherAp;
import com.ss.android.ugc.aweme.music.v2.viewmodel.MusicDetailViewModel;
import com.ss.android.ugc.aweme.music.viewmodel.MusicDetailCollectBubbleDismissEvent;
import com.ss.android.ugc.aweme.music.viewmodel.MusicDetailPlayerVM;
import com.ss.android.ugc.aweme.musicdsp.MusicDetailHeaderPageData;
import com.ss.android.ugc.aweme.utils.ViewExtensionFunctionsKt;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.ALambdaS912S0100000_28;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes22.dex */
public final class MusicDetailHeaderSelectViewHolder extends AbstractC1336940kmn implements InterfaceC1652506Si, ListUpdateCallback {
    public static final int h = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 4, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
    public static final int i = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 67, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
    public final LinearLayout a;
    public final MusicDetailHeaderViewHolder b;
    public final MusicDetailViewModel c;
    public final C1336910kmk d;
    public final List<MusicDetail> e;
    public boolean f;
    public C1336740kmT g;

    @Override // X.AbstractC1336940kmn
    public final void i2() {
        this.b.i2();
    }

    @Override // androidx.recyclerview.widget.ListUpdateCallback
    public final void onInserted(int i2, int i3) {
        this.f = true;
    }

    @Override // androidx.recyclerview.widget.ListUpdateCallback
    public final void onMoved(int i2, int i3) {
        this.f = true;
    }

    @Override // androidx.recyclerview.widget.ListUpdateCallback
    public final void onRemoved(int i2, int i3) {
        this.f = true;
    }

    @Override // X.InterfaceC1652506Si
    public final void LLZLI(C1336740kmT view, MusicDetail musicDetail) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(musicDetail, "musicDetail");
        C1336740kmT c1336740kmT = this.g;
        if (c1336740kmT != view) {
            if (c1336740kmT != null) {
                c1336740kmT.d = null;
                c1336740kmT.a.setVisibility(4);
                c1336740kmT.c.setVisibility(8);
            }
            this.b.i2();
            this.g = view;
            view.d = null;
            view.a.setVisibility(0);
            view.c.setVisibility(0);
            MusicDetailViewModel musicDetailViewModel = this.c;
            musicDetailViewModel.getClass();
            musicDetailViewModel.f.setValue(musicDetail);
            this.d.bl1(MusicDetailCollectBubbleDismissEvent.Scroll);
            this.b.j2(musicDetail);
            this.b.h2();
            return;
        }
        Boolean bool = view.d;
        if (Intrinsics.areEqual(bool, Boolean.TRUE)) {
            MusicDetailHeaderViewHolder musicDetailHeaderViewHolder = this.b;
            musicDetailHeaderViewHolder.getClass();
            musicDetailHeaderViewHolder.e.LJ(view);
        } else {
            if (!Intrinsics.areEqual(bool, Boolean.FALSE)) {
                return;
            }
            MusicDetailHeaderViewHolder musicDetailHeaderViewHolder2 = this.b;
            musicDetailHeaderViewHolder2.getClass();
            musicDetailHeaderViewHolder2.e.LJIILL(view);
        }
    }

    @Override // androidx.recyclerview.widget.ListUpdateCallback
    public final void onChanged(int i2, int i3, Object obj) {
        this.f = true;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MusicDetailHeaderSelectViewHolder(View rootView, MusicDetailFragmentData pageData, MusicDetailHeaderPageData headerPageData, LifecycleOwner lifecycleOwner, ViewModelProvider viewModelProvider) {
        ImageView imageView;
        super(rootView);
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        Intrinsics.checkNotNullParameter(pageData, "pageData");
        Intrinsics.checkNotNullParameter(headerPageData, "headerPageData");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(viewModelProvider, "viewModelProvider");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.pra);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.a = (LinearLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.kkj);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.b = new MusicDetailHeaderViewHolder(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, pageData, headerPageData, lifecycleOwner, viewModelProvider);
        this.c = (MusicDetailViewModel) viewModelProvider.get(MusicDetailViewModel.class);
        this.d = (C1336910kmk) viewModelProvider.get(C1336910kmk.class);
        this.e = new ArrayList();
        ((MusicDetailPlayerVM) viewModelProvider.get(MusicDetailPlayerVM.class)).a.observe(lifecycleOwner, new C869803Lh(new ALambdaS912S0100000_28(this, 283)));
        if (MusicDetailUseLunaInOtherAp.LIZ() && (imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.rrv)) != null) {
            if (MusicCardIconSimplify.LIZ()) {
                imageView.setVisibility(8);
                return;
            }
            imageView.setScaleType(ImageView.ScaleType.FIT_XY);
            imageView.setImageResource(R.drawable.__res_0x7f08496a);
            int i2 = h;
            UIUtils.updateLayoutMargin(imageView, i2, i2, 0, 0);
            ViewExtensionFunctionsKt.updateLayoutSize(i, -1, imageView);
        }
    }
}
