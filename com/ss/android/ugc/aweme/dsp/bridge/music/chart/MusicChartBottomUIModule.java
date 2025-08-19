package com.ss.android.ugc.aweme.dsp.bridge.music.chart;

import X.C510070Jsg;
import Y.ACListenerS28S0300000_28;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.detail.extensions.IDetailFeedContext;
import com.ss.android.ugc.aweme.detail.extensions.ui.DetailFeedQPresenter;
import com.ss.android.ugc.aweme.detail.extensions.ui.DetailFeedQUIModule;
import com.ss.android.ugc.aweme.detail.param.DetailFeedParam;
import com.ss.android.ugc.aweme.dsp.bridge.music.chart.MusicChartBottomUIModule;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.music.model.Music;
import java.util.LinkedHashMap;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS859S0100000_28;
import kotlin.jvm.internal.ALambdaS912S0100000_28;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class MusicChartBottomUIModule extends DetailFeedQUIModule<DetailFeedParam> {
    public final MusicChartDetailViewModel d;
    public View e;
    public TextView f;
    public TextView g;
    public LinearLayout h;
    public LinearLayout i;

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "MusicChartBottomUIModule";
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        final IDetailFeedContext<PARAM> iDetailFeedContext = this.a;
        return new DetailFeedQPresenter<DetailFeedParam>(iDetailFeedContext) { // from class: X.0kqL
            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.ss.android.ugc.aweme.detail.extensions.ui.DetailFeedQPresenter, com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
            public final void onBind(QModel qModel) {
                Music music;
                String string;
                super.onBind(qModel);
                MusicChartBottomUIModule musicChartBottomUIModule = this.a;
                Aweme aweme = (Aweme) musicChartBottomUIModule.d.j.getValue();
                Integer num = null;
                if (aweme != null) {
                    music = aweme.getMusic();
                } else {
                    music = null;
                }
                String enterFrom = musicChartBottomUIModule.a.LJJIL().getEnterFrom();
                Aweme aweme2 = (Aweme) musicChartBottomUIModule.d.j.getValue();
                LinkedHashMap linkedHashMap = (LinkedHashMap) musicChartBottomUIModule.d.d.getValue();
                if (linkedHashMap != null) {
                    if (music != null) {
                        string = Long.valueOf(music.getId()).toString();
                    } else {
                        string = null;
                    }
                    C1339190kqQ c1339190kqQ = (C1339190kqQ) linkedHashMap.get(string);
                    if (c1339190kqQ != null) {
                        num = c1339190kqQ.LIZJ;
                    }
                }
                C1337370knU.LIZJ(enterFrom, music, aweme2, num, musicChartBottomUIModule.d.Yk1(), false, null, null, musicChartBottomUIModule.a.LJJIL().logExtra, 192);
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final void onViewCreated(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        MusicChartDetailViewModel musicChartDetailViewModel = (MusicChartDetailViewModel) LazyKt__LazyJVMKt.lazy(new ALambdaS859S0100000_28(this.a, 212)).getValue();
        LinearLayout linearLayout = this.h;
        if (linearLayout != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(linearLayout, new ACListenerS28S0300000_28(linearLayout, musicChartDetailViewModel, this, 3));
        }
        LinearLayout linearLayout2 = this.i;
        if (linearLayout2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(linearLayout2, null);
        }
        TextView textView = this.g;
        if (textView != null) {
            textView.setText((CharSequence) null);
        }
        MusicChartDetailViewModel musicChartDetailViewModel2 = (MusicChartDetailViewModel) LazyKt__LazyJVMKt.lazy(new ALambdaS859S0100000_28(this.a, 211)).getValue();
        FragmentActivity activity = this.a.getActivity();
        C510070Jsg.LIZ(activity, musicChartDetailViewModel2.l, new ALambdaS912S0100000_28(this, 98));
        C510070Jsg.LIZ(activity, musicChartDetailViewModel2.h, new ALambdaS912S0100000_28(this, 99));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MusicChartBottomUIModule(int i, IDetailFeedContext<DetailFeedParam> context) {
        super(i, context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.d = (MusicChartDetailViewModel) LazyKt__LazyJVMKt.lazy(new ALambdaS859S0100000_28(this.a, 213)).getValue();
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) throws Throwable {
        TextView textView;
        TextView textView2;
        LinearLayout linearLayout;
        Intrinsics.checkNotNullParameter(context, "context");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d243c, viewGroup, false);
        this.e = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        LinearLayout linearLayout2 = null;
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate != null) {
            textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id._1w1_res_0x7f0ab560);
        } else {
            textView = null;
        }
        this.f = textView;
        View view = this.e;
        if (view != null) {
            textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._1w2_res_0x7f0ab561);
        } else {
            textView2 = null;
        }
        this.g = textView2;
        View view2 = this.e;
        if (view2 != null) {
            linearLayout = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.pe0);
        } else {
            linearLayout = null;
        }
        this.h = linearLayout;
        View view3 = this.e;
        if (view3 != null) {
            linearLayout2 = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view3, R.id.pe1);
        }
        this.i = linearLayout2;
        View view4 = this.e;
        if (view4 == null) {
            return new View(context);
        }
        return view4;
    }
}
