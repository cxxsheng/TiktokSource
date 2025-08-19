package com.ss.android.ugc.aweme.tools.infini.voiceclone;

import X.C0XNL;
import X.C1740710vI2;
import X.C706770RhA;
import X.InterfaceC1406810mbU;
import Y.ACallableS4S1001000_44;
import Y.AContinuationS677S0100000_29;
import android.content.Context;
import android.content.res.Resources;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.closefriends.audio.wave.AudioWaveService;
import com.ss.android.ugc.aweme.closefriends.audio.wave.IAudioWaveProgressWidget;
import com.ss.android.ugc.aweme.closefriends.audio.wave.provider.IAudioDataProvider;
import com.ss.android.ugc.aweme.closefriends.audio.wave.provider.IAudioUIProvider;
import com.ss.android.ugc.aweme.closefriends.audio.wave.ui.AudioDurationTvConfig;
import com.ss.android.ugc.aweme.closefriends.audio.wave.ui.AudioWaveConfig;
import com.ss.android.ugc.aweme.closefriends.audio.wave.ui.AudioWaveIndicatorConfig;
import com.ss.android.ugc.aweme.closefriends.audio.wave.ui.AudioWaveViewConfig;
import com.ss.android.ugc.aweme.closefriends.audio.wave.ui.IAudioViewContext;
import com.ss.android.ugc.aweme.music.new_model.AVMusicWaveBean;
import com.ss.android.ugc.aweme.tools.infini.voiceclone.PreviewAudioWaveView;
import defpackage.v2;
import java.util.List;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes24.dex */
public final class PreviewAudioWaveView extends FrameLayout {
    public AVMusicWaveBean a;
    public List<Float> b;
    public IAudioWaveProgressWidget c;
    public IAudioViewContext d;

    private final int getWaveItemCount() {
        int iPx2dip = (UIUtils.px2dip(C1740710vI2.LIZJ(), C706770RhA.LJIIIZ(getContext())) - 84) - 32;
        if (iPx2dip % 8 > 3) {
            return (iPx2dip / 8) + 1;
        }
        return iPx2dip / 8;
    }

    public final void LIZ() {
        IAudioViewContext iAudioViewContextBindUI;
        this.c = AudioWaveService.INSTANCE.createAudioWaveWidget(this);
        AVMusicWaveBean aVMusicWaveBean = this.a;
        if (aVMusicWaveBean != null) {
            aVMusicWaveBean.getMusicLength();
        }
        IAudioWaveProgressWidget iAudioWaveProgressWidget = this.c;
        if (iAudioWaveProgressWidget != null) {
            final List<Float> list = this.b;
            final int waveItemCount = getWaveItemCount();
            IAudioDataProvider iAudioDataProvider = new IAudioDataProvider(list, waveItemCount) { // from class: X.0mbT
                public final List<Float> LIZ;
                public final int LIZIZ;

                @Override // com.ss.android.ugc.aweme.closefriends.audio.wave.provider.IAudioDataProvider
                public final List<Float> getOriginWaveList() {
                    return this.LIZ;
                }

                @Override // com.ss.android.ugc.aweme.closefriends.audio.wave.provider.IAudioDataProvider
                public final int getWaveSize() {
                    return this.LIZIZ;
                }

                {
                    Intrinsics.checkNotNullParameter(list, "waveList");
                    this.LIZ = list;
                    this.LIZIZ = waveItemCount;
                }
            };
            final Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            iAudioViewContextBindUI = iAudioWaveProgressWidget.bindUI(iAudioDataProvider, new IAudioUIProvider(context) { // from class: X.0mb5
                public final Context LIZ;

                @Override // com.ss.android.ugc.aweme.closefriends.audio.wave.provider.IAudioUIProvider
                public final AudioDurationTvConfig getDurationTvConfig() {
                    return null;
                }

                @Override // com.ss.android.ugc.aweme.closefriends.audio.wave.provider.IAudioUIProvider
                public final AudioWaveViewConfig getAudioWaveViewConfig() throws Resources.NotFoundException {
                    return new AudioWaveViewConfig(new AudioWaveConfig(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 46, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 12, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 3, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(this.LIZ.getResources(), R.color.__res_0x7f060395), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(this.LIZ.getResources(), R.color.__res_0x7f060396), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 5, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), (AudioWaveIndicatorConfig) null, new int[]{0, 0, 0, 0}, Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 54, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))));
                }

                {
                    Intrinsics.checkNotNullParameter(context, "context");
                    this.LIZ = context;
                }
            });
        } else {
            iAudioViewContextBindUI = null;
        }
        this.d = iAudioViewContextBindUI;
        setProgress(0.0f);
    }

    public final void setProgress(float f) {
        IAudioViewContext iAudioViewContext = this.d;
        if (iAudioViewContext != null) {
            iAudioViewContext.setPlayProgress(f);
        }
    }

    public final void LIZIZ(String musicPath) {
        Intrinsics.checkNotNullParameter(musicPath, "musicPath");
        Task.callInBackground(new ACallableS4S1001000_44(musicPath, getWaveItemCount(), 1)).continueWith(new AContinuationS677S0100000_29(new InterfaceC1406810mbU() { // from class: X.0mbS
            @Override // X.InterfaceC1406810mbU
            public final void LIZ(AVMusicWaveBean aVMusicWaveBean) {
                List<Float> listEmptyList;
                float[] musicWavePointArray;
                PreviewAudioWaveView previewAudioWaveView = this.LIZ;
                previewAudioWaveView.a = aVMusicWaveBean;
                if (aVMusicWaveBean == null || (musicWavePointArray = aVMusicWaveBean.getMusicWavePointArray()) == null || (listEmptyList = ArraysKt___ArraysKt.toList(musicWavePointArray)) == null) {
                    listEmptyList = CollectionsKt__CollectionsKt.emptyList();
                }
                previewAudioWaveView.b = listEmptyList;
                this.LIZ.LIZ();
            }
        }, 7), Task.UI_THREAD_EXECUTOR);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.inf.voi4.PreviewAudioWaveView", "com_ss_android_ugc_aweme_tools_infini_voiceclone_PreviewAudioWaveView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PreviewAudioWaveView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.b = CollectionsKt__CollectionsKt.emptyList();
    }
}
