package com.bytedance.creativex.litecam.media;

import X.C1761410vpQ;
import X.C1764640vud;
import X.C1764750vuo;
import X.InterfaceC1756310vhC;
import X.InterfaceC1761790vq2;
import X.InterfaceC1764730vum;
import X.InterfaceC1769620w2f;
import android.graphics.Bitmap;
import android.util.Log;
import android.view.Surface;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.vesdk.VEDisplaySettings;
import com.ss.android.vesdk.VEListener;
import com.ss.android.vesdk.VERecorder;
import com.ss.android.vesdk.VEShotScreenSettings;
import com.ss.android.vesdk.VESize;
import com.ss.android.vesdk.VEVideoEncodeSettings;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS258S0300000_35;
import kotlin.jvm.internal.ALambdaS9S0002000_35;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.GlobalScope;

/* loaded from: classes30.dex */
public final class LiteCamVEMediaController implements InterfaceC1769620w2f {
    public final VERecorder LIZ;
    public volatile boolean LIZIZ;

    @Override // X.InterfaceC1769620w2f
    public final void LJIILLIIL() {
        this.LIZ.changeSurface(null);
    }

    @Override // X.InterfaceC1769620w2f
    public final float LIZJ() {
        return this.LIZ.LIZIZ.getRecordRenderFps();
    }

    @Override // X.InterfaceC1769620w2f
    public final int LJI() {
        return this.LIZ.LIZIZ.getRecordLagCount();
    }

    @Override // X.InterfaceC1769620w2f
    public final int LJII() {
        return this.LIZ.LIZIZ.getPreviewLagCount();
    }

    @Override // X.InterfaceC1769620w2f
    public final float LJIILIIL() {
        return this.LIZ.LIZIZ.getPreviewRenderFps();
    }

    @Override // X.InterfaceC1769620w2f
    public final void LJFF(final Function1<? super Integer, Unit> function1) {
        this.LIZ.LJIIZILJ(new VEListener.VECallListener() { // from class: X.0GAp
            @Override // com.ss.android.vesdk.VEListener.VECallListener
            public final void onDone(int i) {
                Function1<Integer, Unit> function12 = function1;
                if (function12 != null) {
                    function12.invoke(Integer.valueOf(i));
                }
            }
        });
    }

    @Override // X.InterfaceC1769620w2f
    public final void LJIIL(VEDisplaySettings settings) {
        Intrinsics.checkNotNullParameter(settings, "settings");
        this.LIZ.LIZIZ.setDisplaySettings(settings);
    }

    @Override // X.InterfaceC1769620w2f
    public final int LJIILL(String audioPath) {
        Intrinsics.checkNotNullParameter(audioPath, "audioPath");
        return this.LIZ.LJIILL(audioPath, 1.0f);
    }

    @Override // X.InterfaceC1769620w2f
    public final void LJIJ(final Function1<? super Long, Unit> onDone) {
        Intrinsics.checkNotNullParameter(onDone, "onDone");
        this.LIZ.LJIIZILJ(new VEListener.VECallListener() { // from class: X.0vpM
            @Override // com.ss.android.vesdk.VEListener.VECallListener
            public final void onDone(int i) {
                onDone.invoke(Long.valueOf(RangesKt___RangesKt.coerceAtLeast(this.LIZ.LIZIZ.getSegmentFrameTimeUS(), 0L)));
            }
        });
    }

    @Override // X.InterfaceC1769620w2f
    public final void LJIILJJIL(C1764750vuo resManager) {
        Intrinsics.checkNotNullParameter(resManager, "resManager");
        VERecorder vERecorder = this.LIZ;
        if (vERecorder.LIZIZ.changeResManager(resManager) == 0) {
            vERecorder.LIZ = resManager;
        }
    }

    @Override // X.InterfaceC1769620w2f
    public final void LJIJJ(Function1 function1) {
        InterfaceC1761790vq2 logger = C1764640vud.LIZ().getLogger();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VEMediaController#deleteLastFrag, ");
        sb.append(Log.getStackTraceString(new Throwable()));
        logger.logD(StringBuilderCache.release(sb));
        C1761410vpQ c1761410vpQ = null;
        if (this.LIZ.LIZIZ.getRecordStatus() == 3) {
            LJFF(new ALambdaS258S0300000_35(this, (LiteCamVEMediaController) function1, (Function1<? super Integer, Unit>) null, (Function0<Unit>) 1));
            return;
        }
        VERecorder vERecorder = this.LIZ;
        if (function1 != null) {
            c1761410vpQ = new C1761410vpQ(function1);
        }
        vERecorder.LIZIZ.deleteLastFrag(c1761410vpQ);
    }

    public LiteCamVEMediaController(VERecorder veRecorder, InterfaceC1764730vum recorderContext) {
        Intrinsics.checkNotNullParameter(veRecorder, "veRecorder");
        Intrinsics.checkNotNullParameter(recorderContext, "recorderContext");
        this.LIZ = veRecorder;
        this.LIZIZ = true;
        new MutableLiveData();
        new ArrayList();
    }

    @Override // X.InterfaceC1769620w2f
    public final void LJ(Function1 function1, boolean z) {
        C1761410vpQ c1761410vpQ;
        VERecorder vERecorder = this.LIZ;
        if (function1 != null) {
            c1761410vpQ = new C1761410vpQ(function1);
        } else {
            c1761410vpQ = null;
        }
        vERecorder.LIZIZ.stopPreviewAsync(c1761410vpQ, z);
    }

    @Override // X.InterfaceC1769620w2f
    public final void LIZ(int i, int i2) {
        VEVideoEncodeSettings.Builder builder;
        ALambdaS9S0002000_35 aLambdaS9S0002000_35 = new ALambdaS9S0002000_35(i, i2, 1);
        VEVideoEncodeSettings vEVideoEncodeSettingsLJI = this.LIZ.LJI();
        if (vEVideoEncodeSettingsLJI != null) {
            builder = new VEVideoEncodeSettings.Builder(1, vEVideoEncodeSettingsLJI);
        } else {
            builder = new VEVideoEncodeSettings.Builder(1);
        }
        aLambdaS9S0002000_35.invoke(builder);
        VEVideoEncodeSettings vEVideoEncodeSettingsBuild = builder.build();
        Intrinsics.checkNotNullExpressionValue(vEVideoEncodeSettingsBuild, "build(...)");
        this.LIZ.LIZIZ.changeVideoEncodeSettings(vEVideoEncodeSettingsBuild);
    }

    @Override // X.InterfaceC1769620w2f
    public final void LJIIZILJ(String mp4File, Function1 callback) {
        Intrinsics.checkNotNullParameter(mp4File, "mp4File");
        Intrinsics.checkNotNullParameter(callback, "callback");
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new LiteCamVEMediaController$startRecordMp4Async$1(this, mp4File, 1.0d, callback, this.LIZIZ, null), 2, null);
    }

    @Override // X.InterfaceC1769620w2f
    public final void LJIIJJI(Surface surface, String deviceName, final Function1<? super Integer, Unit> function1) {
        Intrinsics.checkNotNullParameter(deviceName, "deviceName");
        this.LIZ.startPreviewAsync(surface, new VEListener.VECallListener() { // from class: X.0GAo
            @Override // com.ss.android.vesdk.VEListener.VECallListener
            public final void onDone(int i) {
                Function1<Integer, Unit> function12 = function1;
                if (function12 != null) {
                    function12.invoke(Integer.valueOf(i));
                }
            }
        });
    }

    @Override // X.InterfaceC1769620w2f
    public final void LJIJI(String strImagePath, int i, int i2, Bitmap.CompressFormat format, final Function1 callback) {
        Intrinsics.checkNotNullParameter(strImagePath, "strImagePath");
        Intrinsics.checkNotNullParameter(format, "format");
        Intrinsics.checkNotNullParameter(callback, "callback");
        VEShotScreenSettings.Builder builder = new VEShotScreenSettings.Builder();
        builder.LIZIZ(strImagePath);
        builder.setTargetResolution(new VESize(i, i2));
        builder.setNeedEffect(false);
        builder.setFormat(format);
        builder.LJII(new InterfaceC1756310vhC(callback) { // from class: X.0vpR
            public final /* synthetic */ Function1 LIZ;

            {
                Intrinsics.checkNotNullParameter(callback, "function");
                this.LIZ = callback;
            }

            @Override // X.InterfaceC1756310vhC
            public final /* synthetic */ void LIZ(int i3) {
                this.LIZ.invoke(Integer.valueOf(i3));
            }
        });
        builder.setNeedDelay(false);
        this.LIZ.shotScreen(builder.build());
    }
}
