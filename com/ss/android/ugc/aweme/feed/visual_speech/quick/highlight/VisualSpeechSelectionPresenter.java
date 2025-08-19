package com.ss.android.ugc.aweme.feed.visual_speech.quick.highlight;

import X.C0QS1;
import X.C0QS2;
import X.C19VF;
import X.C19VI;
import X.C21591519Ve;
import X.C21592119Vk;
import X.C509310JrS;
import android.content.Context;
import android.view.View;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.visual_speech.config.VisualSpeechConfig;
import com.ss.android.ugc.aweme.feed.visual_speech.quick.VisualSpeechPresenterParent;
import com.ss.android.ugc.aweme.feed.visual_speech.ui.VisualSpeechSelectionDelegate;
import com.ss.android.ugc.aweme.feed.visual_speech.ui.widget.VisualSpeechMaskView;
import com.ss.android.ugc.aweme.feed.visual_speech.utils.VisualSpeechMiscHelper;
import com.ss.android.ugc.aweme.feed.visual_speech.utils.VisualSpeechTracker;
import java.util.ArrayList;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS569S0200000_44;
import kotlin.jvm.internal.ALambdaS928S0100000_44;
import kotlin.jvm.internal.ALambdaS949S0100000_12;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public final class VisualSpeechSelectionPresenter extends VisualSpeechPresenterParent {
    public VisualSpeechSelectionDelegate k;

    @Override // com.ss.android.ugc.aweme.feed.visual_speech.quick.VisualSpeechPresenterParent
    public final void LJJIJIL(final C19VI panelParams) {
        C19VF c19vf;
        MutableLiveData<C21592119Vk> mutableLiveData;
        C21592119Vk value;
        Fragment fragment;
        Intrinsics.checkNotNullParameter(panelParams, "panelParams");
        TextView textView = (TextView) LJJIJ(R.id._3j__res_0x7f0abffa);
        if (textView == null || (c19vf = this.i) == null || (mutableLiveData = c19vf.d) == null || (value = mutableLiveData.getValue()) == null || (fragment = this.h) == null) {
            return;
        }
        Lazy<Function2<CharSequence, Integer, Pair<Integer, Integer>>> lazy = VisualSpeechSelectionDelegate.LJIJI;
        C21591519Ve c21591519Ve = new C21591519Ve(textView);
        c21591519Ve.LJII = panelParams;
        c21591519Ve.LIZJ = Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#04498D"));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#1A04498D");
        c21591519Ve.LJFF = value;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.qj_);
        VisualSpeechMaskView visualSpeechMaskView = (VisualSpeechMaskView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        visualSpeechMaskView.setSelectionSegment(c21591519Ve.LJFF);
        visualSpeechMaskView.setTextView(textView);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "also(...)");
        c21591519Ve.LIZIZ = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        c21591519Ve.LJ = new ALambdaS949S0100000_12(panelParams, 18);
        ArrayList arrayList = new ArrayList();
        arrayList.add(new C0QS2("播放", Integer.valueOf(R.drawable.__res_0x7f082e36), new C0QS1() { // from class: X.19Vd
            @Override // X.C0QS1
            public final void LIZ(View view, C0QS2 c0qs2, C21592119Vk segment) {
                MutableLiveData<C21592119Vk> mutableLiveData2;
                MutableLiveData<Boolean> mutableLiveData3;
                Intrinsics.checkNotNullParameter(view, "<unused var>");
                Intrinsics.checkNotNullParameter(c0qs2, "<unused var>");
                Intrinsics.checkNotNullParameter(segment, "segment");
                C19VF c19vf2 = this.LIZ.i;
                if (c19vf2 != null && (mutableLiveData3 = c19vf2.f4513m) != null) {
                    mutableLiveData3.setValue(Boolean.TRUE);
                }
                C19VF c19vf3 = this.LIZ.i;
                if (c19vf3 != null && (mutableLiveData2 = c19vf3.e) != null) {
                    segment.getClass();
                    C21592119Vk c21592119Vk = new C21592119Vk();
                    c21592119Vk.LIZIZ = segment.LIZIZ;
                    c21592119Vk.LIZ = segment.LIZ;
                    c21592119Vk.LIZJ = segment.LIZJ;
                    mutableLiveData2.setValue(c21592119Vk);
                }
                VisualSpeechSelectionDelegate visualSpeechSelectionDelegate = this.LIZ.k;
                if (visualSpeechSelectionDelegate != null) {
                    visualSpeechSelectionDelegate.LIZ("play");
                }
                VisualSpeechTracker.LJIIIIZZ(panelParams.getAweme(), panelParams.getEventType());
            }
        }));
        arrayList.add(new C0QS2("复制", Integer.valueOf(R.drawable.__res_0x7f082bc2), new C0QS1() { // from class: X.19Vc
            @Override // X.C0QS1
            public final void LIZ(View view, C0QS2 c0qs2, C21592119Vk segment) {
                Context context;
                Context context2;
                MutableLiveData<Boolean> mutableLiveData2;
                Intrinsics.checkNotNullParameter(view, "<unused var>");
                Intrinsics.checkNotNullParameter(c0qs2, "<unused var>");
                Intrinsics.checkNotNullParameter(segment, "segment");
                C19VF c19vf2 = this.LIZ.i;
                if (c19vf2 != null && (mutableLiveData2 = c19vf2.f4513m) != null) {
                    mutableLiveData2.setValue(Boolean.TRUE);
                }
                CharSequence charSequence = segment.LIZJ;
                if (charSequence == null) {
                    charSequence = "";
                }
                VisualSpeechSelectionDelegate visualSpeechSelectionDelegate = this.LIZ.k;
                if (visualSpeechSelectionDelegate != null) {
                    visualSpeechSelectionDelegate.LIZ("copy");
                }
                VisualSpeechMiscHelper visualSpeechMiscHelper = VisualSpeechMiscHelper.LIZ;
                Fragment fragment2 = this.LIZ.h;
                if (fragment2 != null) {
                    context = fragment2.getContext();
                } else {
                    context = null;
                }
                visualSpeechMiscHelper.getClass();
                if (context != null && charSequence.length() != 0) {
                    C829170WXw.LIZ(context, charSequence.toString(), TokenCert.Companion.with("bpea-visual_speech_copy_text"));
                }
                Fragment fragment3 = this.LIZ.h;
                if (fragment3 != null && (context2 = fragment3.getContext()) != null) {
                    DuxToast.showText(context2, "已复制");
                }
                VisualSpeechTracker.LJFF(panelParams.getAweme(), panelParams.getEventType());
            }
        }));
        if (((Boolean) VisualSpeechConfig.LJIIJ.getValue()).booleanValue()) {
            arrayList.add(new C0QS2("搜索", Integer.valueOf(R.drawable.__res_0x7f082d8b), new C0QS1() { // from class: X.19Vb
                @Override // X.C0QS1
                public final void LIZ(View view, C0QS2 c0qs2, C21592119Vk segment) {
                    String aid;
                    MutableLiveData<Boolean> mutableLiveData2;
                    Intrinsics.checkNotNullParameter(view, "<unused var>");
                    Intrinsics.checkNotNullParameter(c0qs2, "<unused var>");
                    Intrinsics.checkNotNullParameter(segment, "segment");
                    C19VF c19vf2 = this.LIZ.i;
                    if (c19vf2 != null && (mutableLiveData2 = c19vf2.f4513m) != null) {
                        mutableLiveData2.setValue(Boolean.TRUE);
                    }
                    CharSequence charSequence = segment.LIZJ;
                    if (charSequence == null) {
                        charSequence = "";
                    }
                    VisualSpeechSelectionDelegate visualSpeechSelectionDelegate = this.LIZ.k;
                    if (visualSpeechSelectionDelegate != null) {
                        visualSpeechSelectionDelegate.LIZ("search");
                    }
                    SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(this.LIZ.getQContext().context(), "aweme://search");
                    Aweme aweme = panelParams.getAweme();
                    if (aweme != null) {
                        aid = aweme.getAid();
                    } else {
                        aid = null;
                    }
                    smartRouteBuildRoute.withParam("group_id", aid);
                    smartRouteBuildRoute.withParam("keyword", charSequence);
                    smartRouteBuildRoute.withParam("enter_from", panelParams.getEventType());
                    smartRouteBuildRoute.withParam("search_from", "video_content_ai_search");
                    smartRouteBuildRoute.withParam("needBack2Origin", ProfileManager.VERSION);
                    smartRouteBuildRoute.open();
                    VisualSpeechTracker.LIZIZ(panelParams.getAweme(), panelParams.getEventType());
                }
            }));
        }
        if (((Boolean) VisualSpeechConfig.LJIIJJI.getValue()).booleanValue()) {
            arrayList.add(new C0QS2("转发", Integer.valueOf(R.drawable.__res_0x7f082c89), new C0QS1() { // from class: X.19Va
                @Override // X.C0QS1
                public final void LIZ(View view, C0QS2 c0qs2, C21592119Vk segment) {
                    MutableLiveData<Pair<String, Boolean>> mutableLiveData2;
                    MutableLiveData<C21592119Vk> mutableLiveData3;
                    MutableLiveData<Boolean> mutableLiveData4;
                    Intrinsics.checkNotNullParameter(view, "<unused var>");
                    Intrinsics.checkNotNullParameter(c0qs2, "<unused var>");
                    Intrinsics.checkNotNullParameter(segment, "segment");
                    C19VF c19vf2 = this.LIZ.i;
                    if (c19vf2 != null && (mutableLiveData4 = c19vf2.f4513m) != null) {
                        mutableLiveData4.setValue(Boolean.TRUE);
                    }
                    C19VF c19vf3 = this.LIZ.i;
                    if (c19vf3 != null && (mutableLiveData3 = c19vf3.n) != null) {
                        segment.getClass();
                        C21592119Vk c21592119Vk = new C21592119Vk();
                        c21592119Vk.LIZIZ = segment.LIZIZ;
                        c21592119Vk.LIZ = segment.LIZ;
                        c21592119Vk.LIZJ = segment.LIZJ;
                        mutableLiveData3.setValue(c21592119Vk);
                    }
                    VisualSpeechSelectionDelegate visualSpeechSelectionDelegate = this.LIZ.k;
                    if (visualSpeechSelectionDelegate != null) {
                        visualSpeechSelectionDelegate.LIZ("forward");
                    }
                    VisualSpeechTracker.LJI(panelParams.getAweme(), panelParams.getEventType());
                    C19VF c19vf4 = this.LIZ.i;
                    if (c19vf4 != null && (mutableLiveData2 = c19vf4.a) != null) {
                        mutableLiveData2.setValue(TuplesKt.to("click_forward", Boolean.TRUE));
                    }
                }
            }));
        }
        c21591519Ve.LIZLLL = arrayList;
        c21591519Ve.LJI = new ALambdaS569S0200000_44(c21591519Ve, panelParams, 50);
        this.k = new VisualSpeechSelectionDelegate(c21591519Ve);
        C19VF c19vf2 = this.i;
        if (c19vf2 != null) {
            c19vf2.b.observe(fragment.getViewLifecycleOwner(), new C509310JrS(new ALambdaS928S0100000_44(this, 133)));
            c19vf2.c.observe(fragment.getViewLifecycleOwner(), new C509310JrS(new ALambdaS928S0100000_44(this, 134)));
            c19vf2.l.observe(fragment.getViewLifecycleOwner(), new C509310JrS(new ALambdaS928S0100000_44(this, 135)));
            c19vf2.o.observe(fragment.getViewLifecycleOwner(), new C509310JrS(new ALambdaS928S0100000_44(this, 136)));
        }
    }
}
