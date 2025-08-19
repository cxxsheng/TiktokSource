package com.ss.android.ugc.aweme.dsp.bridge.music.chart;

import X.C510070Jsg;
import android.content.Context;
import android.graphics.Typeface;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.content.res.ResourcesCompat;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.aweme.dito.utils.DitoUIUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.detail.extensions.IDetailFeedContext;
import com.ss.android.ugc.aweme.detail.extensions.ui.DetailFeedQUIModule;
import com.ss.android.ugc.aweme.detail.param.DetailFeedParam;
import com.ss.android.ugc.aweme.dsp.playpage.widget.MDMarqueeView;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import java.util.Iterator;
import java.util.List;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS521S0200000_49;
import kotlin.jvm.internal.ALambdaS859S0100000_28;
import kotlin.jvm.internal.ALambdaS933S0100000_49;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes46.dex */
public final class MusicChartTopUIModule extends DetailFeedQUIModule<DetailFeedParam> {
    public View d;
    public MDMarqueeView e;
    public LinearLayout f;
    public MusicChartStrokeTextView g;
    public TextView h;
    public MusicChartStrokeTextView i;
    public TextView j;

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "MusicChartTopUIModule";
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final void onViewCreated(View view) {
        List<View> children;
        Intrinsics.checkNotNullParameter(view, "view");
        MusicChartStrokeTextView musicChartStrokeTextView = this.i;
        if (musicChartStrokeTextView != null) {
            Typeface font = ResourcesCompat.getFont(view.getContext(), R.font.__res_0x7f090023);
            if (font == null) {
                font = Typeface.DEFAULT;
            }
            musicChartStrokeTextView.setTypeface(font);
        }
        View view2 = this.d;
        if (view2 != null && (children = DitoUIUtils.INSTANCE.getChildren(view2)) != null) {
            Iterator<T> it = children.iterator();
            while (it.hasNext()) {
                ((View) it.next()).setVisibility(8);
            }
        }
        MusicChartDetailViewModel musicChartDetailViewModel = (MusicChartDetailViewModel) LazyKt__LazyJVMKt.lazy(new ALambdaS859S0100000_28(this.a, 219)).getValue();
        FragmentActivity activity = this.a.getActivity();
        C510070Jsg.LIZ(activity, musicChartDetailViewModel.l, new ALambdaS521S0200000_49(musicChartDetailViewModel, this, 24));
        C510070Jsg.LIZ(activity, musicChartDetailViewModel.h, new ALambdaS933S0100000_49(this, 156));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MusicChartTopUIModule(int i, IDetailFeedContext<DetailFeedParam> context) {
        super(i, context);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) throws Throwable {
        MDMarqueeView mDMarqueeView;
        MusicChartStrokeTextView musicChartStrokeTextView;
        TextView textView;
        MusicChartStrokeTextView musicChartStrokeTextView2;
        LinearLayout linearLayout;
        Intrinsics.checkNotNullParameter(context, "context");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d243d, viewGroup, false);
        this.d = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        TextView textView2 = null;
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate != null) {
            mDMarqueeView = (MDMarqueeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.rv9);
        } else {
            mDMarqueeView = null;
        }
        this.e = mDMarqueeView;
        View view = this.d;
        if (view != null) {
            musicChartStrokeTextView = (MusicChartStrokeTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._1w3_res_0x7f0ab562);
        } else {
            musicChartStrokeTextView = null;
        }
        this.g = musicChartStrokeTextView;
        View view2 = this.d;
        if (view2 != null) {
            textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id._1w5_res_0x7f0ab564);
        } else {
            textView = null;
        }
        this.h = textView;
        View view3 = this.d;
        if (view3 != null) {
            musicChartStrokeTextView2 = (MusicChartStrokeTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view3, R.id._1w4_res_0x7f0ab563);
        } else {
            musicChartStrokeTextView2 = null;
        }
        this.i = musicChartStrokeTextView2;
        View view4 = this.d;
        if (view4 != null) {
            linearLayout = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view4, R.id.pe2);
        } else {
            linearLayout = null;
        }
        this.f = linearLayout;
        View view5 = this.d;
        if (view5 != null) {
            textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view5, R.id._1w6_res_0x7f0ab565);
        }
        this.j = textView2;
        View view6 = this.d;
        if (view6 == null) {
            return new View(context);
        }
        return view6;
    }
}
