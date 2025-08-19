package com.ss.android.ugc.aweme.closefriends.moment3.feed.storyflow;

import X.AbstractC1078480e3v;
import X.C03HT;
import X.C1078470e3u;
import X.C1398540mO9;
import X.C1399130mP6;
import X.C1400800mRn;
import X.C1406660mbF;
import X.InterfaceC987503mo;
import android.content.Context;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.closefriends.audio.wave.AudioWaveService;
import com.ss.android.ugc.aweme.closefriends.audio.wave.IAudioWaveProgressWidget;
import com.ss.android.ugc.aweme.closefriends.audio.wave.provider.IAudioUIProvider;
import com.ss.android.ugc.aweme.closefriends.audio.wave.ui.AudioDurationTvConfig;
import com.ss.android.ugc.aweme.closefriends.audio.wave.ui.AudioWaveConfig;
import com.ss.android.ugc.aweme.closefriends.audio.wave.ui.AudioWaveIndicatorConfig;
import com.ss.android.ugc.aweme.closefriends.audio.wave.ui.AudioWaveViewConfig;
import com.ss.android.ugc.aweme.closefriends.audio.wave.ui.IAudioViewContext;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QArchLiveData;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.AFLambdaS356S0000000_4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes24.dex */
public final class Story2AudioWavePresenter extends AbstractC1078480e3v {
    public View n;
    public IAudioWaveProgressWidget o;

    @Override // X.AbstractC1078480e3v
    public final void initView(View rootView) {
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        ViewGroup viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.a_c_res_0x7f0a0c4c);
        if (viewGroup != null) {
            this.o = AudioWaveService.INSTANCE.createAudioWaveWidget(viewGroup);
        } else {
            viewGroup = null;
        }
        this.n = viewGroup;
    }

    @Override // X.AbstractC1078480e3v
    public final void observeVM(Fragment fragment) {
        QArchLiveData<Pair<Integer, Integer>> qArchLiveDataQG;
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        InterfaceC987503mo interfaceC987503mo = this.k;
        if (interfaceC987503mo != null && (qArchLiveDataQG = interfaceC987503mo.QG()) != null) {
            qArchLiveDataQG.observe(fragment, new C03HT(AFLambdaS356S0000000_4.get$arr$(201)));
        }
    }

    @Override // X.AbstractC1078480e3v
    public final void T(C1078470e3u c1078470e3u) {
        IAudioViewContext iAudioViewContextBindUI;
        super.T(c1078470e3u);
        Aweme aweme = this.j;
        if (aweme != null) {
            Fragment fragment = null;
            final C1406660mbF c1406660mbF = new C1406660mbF(aweme, null);
            IAudioWaveProgressWidget iAudioWaveProgressWidget = this.o;
            if (iAudioWaveProgressWidget != null) {
                C1400800mRn c1400800mRn = new C1400800mRn(getQContext().context(), c1406660mbF);
                final Context context = getQContext().context();
                iAudioViewContextBindUI = iAudioWaveProgressWidget.bindUI(c1400800mRn, new IAudioUIProvider(context, c1406660mbF) { // from class: X.0mb3
                    public final Context LIZ;
                    public final InterfaceC1400810mRo LIZIZ;

                    @Override // com.ss.android.ugc.aweme.closefriends.audio.wave.provider.IAudioUIProvider
                    public final AudioDurationTvConfig getDurationTvConfig() {
                        float f;
                        DisplayMetrics displayMetrics;
                        long duration = this.LIZIZ.getDuration();
                        float fApplyDimension = TypedValue.applyDimension(1, 14, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics());
                        int iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 8, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                        if (this.LIZIZ.getDuration() > ImSdkSlowDbOpCostLimitSettings.DEFAULT) {
                            f = (float) 24.5d;
                            displayMetrics = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics();
                        } else {
                            f = (float) 16.5d;
                            displayMetrics = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics();
                        }
                        return new AudioDurationTvConfig(duration, -1, fApplyDimension, iRoundToInt, Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, displayMetrics))), false);
                    }

                    @Override // com.ss.android.ugc.aweme.closefriends.audio.wave.provider.IAudioUIProvider
                    public final AudioWaveViewConfig getAudioWaveViewConfig() {
                        float f = (float) 1.5d;
                        return new AudioWaveViewConfig(new AudioWaveConfig(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 32, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 4, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), -1, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.LIZ, R.color.__res_0x7f06013b), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, (float) 2.5d, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), new AudioWaveIndicatorConfig(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 40, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{0, -1, 0}), CollectionsKt__CollectionsKt.listOf((Object[]) new Float[]{Float.valueOf(0.0f), Float.valueOf(0.5f), Float.valueOf(1.0f)})), new int[]{MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 8, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), 0, 0, 0}, 8);
                    }

                    {
                        Intrinsics.checkNotNullParameter(context, "context");
                        Intrinsics.checkNotNullParameter(c1406660mbF, "audioAweme");
                        this.LIZ = context;
                        this.LIZIZ = c1406660mbF;
                    }
                });
            } else {
                iAudioViewContextBindUI = null;
            }
            if (c1078470e3u != null) {
                fragment = c1078470e3u.d;
            }
            C1399130mP6 c1399130mP6LIZ = C1398540mO9.LIZ(fragment);
            if (c1399130mP6LIZ != null) {
                c1399130mP6LIZ.a = iAudioViewContextBindUI;
                c1399130mP6LIZ.c = this.o;
                c1399130mP6LIZ.Yk1();
            }
        }
    }
}
