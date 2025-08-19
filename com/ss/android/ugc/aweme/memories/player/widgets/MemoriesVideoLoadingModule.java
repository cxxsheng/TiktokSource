package com.ss.android.ugc.aweme.memories.player.widgets;

import O.O;
import X.C1387360m67;
import android.content.Context;
import android.graphics.Typeface;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.aweme.memories.player.model.MemoriesFeedParams;
import com.ss.android.ugc.aweme.memories.ui.widget.LineProgressBar;
import com.ss.android.ugc.aweme.memories.utils.MemoriesPlayerMob;
import com.ss.android.ugc.aweme.services.social.memories.sharememories.model.LaunchConfig;
import com.ss.android.ugc.aweme.services.social.memories.sharememories.model.LocalThemeVideoMemoryAweme;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS860S0100000_29;
import kotlin.jvm.internal.ALambdaS913S0100000_29;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public final class MemoriesVideoLoadingModule extends QUIModule {
    public final View a;
    public final C1387360m67 b;
    public LineProgressBar c;
    public TextView d;
    public ViewGroup e;
    public ViewGroup f;
    public volatile int g;
    public Aweme h;
    public long i;
    public final Function1<Float, Unit> j;
    public final Lazy k;

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "MemoriesVideoLoadingModule";
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        return new MemoriesVideoLoadingPresenter(new ALambdaS913S0100000_29(this, 446), new ALambdaS860S0100000_29(this, 542));
    }

    public final void LJIIZILJ() {
        MemoriesFeedParams memoriesFeedParams;
        long jCurrentTimeMillis = System.currentTimeMillis();
        long j = this.i;
        if (1 <= j && j < jCurrentTimeMillis) {
            FeedParam feedParamP = this.b.LIZJ.invoke().LIZLLL.getFeedParamP();
            LaunchConfig launchConfig = null;
            if ((feedParamP instanceof MemoriesFeedParams) && (memoriesFeedParams = (MemoriesFeedParams) feedParamP) != null) {
                launchConfig = memoriesFeedParams.getLaunchConfig();
            }
            MemoriesPlayerMob.LJIL(launchConfig, jCurrentTimeMillis - this.i, this.h, this.b.LIZJ.invoke().LIZLLL.getActivityP());
        }
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final int visibility(QModel qModel) {
        if (qModel instanceof VideoItemParams) {
            Aweme aweme = ((VideoItemParams) qModel).getAweme();
            this.h = aweme;
            if (aweme instanceof LocalThemeVideoMemoryAweme) {
                if (((LocalThemeVideoMemoryAweme) aweme).isValid()) {
                    return 8;
                }
                return 0;
            }
        }
        return super.visibility(qModel);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final void onViewCreated(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.m9k);
        this.e = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.geg);
        LineProgressBar lineProgressBar = (LineProgressBar) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.progress_bar);
        TextView textView = null;
        if (lineProgressBar != null) {
            lineProgressBar.setDrawPercentProgress(this.g / 100);
            lineProgressBar.setProgressColor(-1);
        } else {
            lineProgressBar = null;
        }
        this.c = lineProgressBar;
        TextView textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._3en_res_0x7f0abf13);
        if (textView2 != null) {
            textView2.setTypeface(Typeface.DEFAULT_BOLD);
            new StringBuilder();
            String string = textView2.getContext().getString(R.string.__res_0x7f1157a7);
            StringBuilder sb = StringBuilderCache.get();
            sb.append(' ');
            sb.append(this.g);
            sb.append('%');
            String strC = O.C(string, StringBuilderCache.release(sb));
            Intrinsics.checkNotNullExpressionValue(strC, "toString(...)");
            textView2.setText(strC);
            textView = textView2;
        }
        this.d = textView;
        this.f = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.doy);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.qpo);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.qpn);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.qpm);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) throws Throwable {
        Intrinsics.checkNotNullParameter(context, "context");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d212a, viewGroup, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MemoriesVideoLoadingModule(View rootView, C1387360m67 config) {
        super(R.id.e06);
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        Intrinsics.checkNotNullParameter(config, "config");
        this.a = rootView;
        this.b = config;
        this.g = 1;
        this.i = -1L;
        this.j = new ALambdaS913S0100000_29(this, 447);
        this.k = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 543));
    }
}
