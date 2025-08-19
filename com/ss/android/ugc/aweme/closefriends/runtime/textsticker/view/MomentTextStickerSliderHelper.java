package com.ss.android.ugc.aweme.closefriends.runtime.textsticker.view;

import X.C0T28;
import X.C0T36;
import X.C1371600lgh;
import X.C2182041ALf;
import android.os.Build;
import android.os.Handler;
import android.os.Message;
import android.widget.SeekBar;
import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.closefriends.runtime.textsticker.MomentTextStickerEditText;
import com.ss.android.ugc.aweme.closefriends.runtime.textsticker.view.MomentTextStickerSliderHelper;
import com.ss.android.ugc.aweme.editSticker.text.view.TextStickerEditText;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS9S0000001_29;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes42.dex */
public final class MomentTextStickerSliderHelper {
    public final SeekBar LIZ;
    public C2182041ALf<?> LIZIZ;
    public final float LIZJ;
    public final float LIZLLL;
    public boolean LJ;
    public final TransmitHandler LJFF;

    public static final class TextStickerEditTextAdapter extends C2182041ALf<TextStickerEditText> implements C0T28 {
        public final C1371600lgh LJII;
        public Float LJIIIIZZ;

        @Override // X.C2182041ALf
        public final float LIZJ() {
            return ((TextStickerEditText) this.LIZ).getEditFontSize();
        }

        @Override // X.C2182041ALf
        public final void LIZLLL() {
            super.LIZLLL();
            ((TextStickerEditText) this.LIZ).setFontTypeChangedListener(this);
        }

        @Override // X.C2182041ALf
        public final void LJ() {
            super.LJ();
            ((TextStickerEditText) this.LIZ).setFontTypeChangedListener(null);
        }

        @Override // X.C2182041ALf
        public final float LIZIZ() {
            Float f = this.LJIIIIZZ;
            if (f != null && f.floatValue() > 0.0f) {
                return f.floatValue();
            }
            return this.LIZLLL;
        }

        @Override // X.C2182041ALf
        public final void LJI() {
            String fontType = ((TextStickerEditText) this.LIZ).getFontType();
            C0T36 c0t36LJIIIIZZ = C0T36.LJIIIIZZ();
            if (fontType == null) {
                fontType = "";
            }
            c0t36LJIIIIZZ.getClass();
            this.LJIIIIZZ = Float.valueOf(C0T36.LJII(fontType));
            super.LJI();
        }

        @Override // X.C2182041ALf
        public final void LJFF(float f) {
            this.LJII.Yk1(new ALambdaS9S0000001_29(f, 2));
            int iRoundToInt = MathKt__MathJVMKt.roundToInt(f);
            if (iRoundToInt != ((TextStickerEditText) this.LIZ).getEditFontSize()) {
                ((TextStickerEditText) this.LIZ).setFontSize(iRoundToInt);
            }
        }

        @Override // X.C0T28
        public final void LIZ(String str) {
            int min;
            MomentTextStickerSliderHelper momentTextStickerSliderHelper = this.LIZIZ;
            float progress = momentTextStickerSliderHelper.LIZ.getProgress();
            if (Build.VERSION.SDK_INT >= 26) {
                min = momentTextStickerSliderHelper.LIZ.getMin();
            } else {
                min = 0;
            }
            float f = min;
            float max = momentTextStickerSliderHelper.LIZ.getMax();
            float f2 = momentTextStickerSliderHelper.LIZJ;
            float f3 = momentTextStickerSliderHelper.LIZLLL;
            if (progress > f) {
                if (progress >= max) {
                    f2 = f3;
                } else {
                    f2 = ((f2 * (max - progress)) + (f3 * (progress - f))) / (max - f);
                }
            }
            C0T36 c0t36LJIIIIZZ = C0T36.LJIIIIZZ();
            if (str == null) {
                str = "";
            }
            c0t36LJIIIIZZ.getClass();
            this.LJIIIIZZ = Float.valueOf(C0T36.LJII(str));
            if (LIZJ() / LIZIZ() != f2) {
                LJFF(LIZIZ() * f2);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public TextStickerEditTextAdapter(MomentTextStickerEditText view, C1371600lgh viewModel, MomentTextStickerSliderHelper sizeHelper, Function1 textScaleListener) {
            super(view, sizeHelper, textScaleListener);
            Intrinsics.checkNotNullParameter(view, "view");
            Intrinsics.checkNotNullParameter(viewModel, "viewModel");
            Intrinsics.checkNotNullParameter(sizeHelper, "sizeHelper");
            Intrinsics.checkNotNullParameter(textScaleListener, "textScaleListener");
            this.LJII = viewModel;
        }
    }

    public MomentTextStickerSliderHelper(SeekBar seekBar) {
        Intrinsics.checkNotNullParameter(seekBar, "seekBar");
        this.LIZ = seekBar;
        this.LIZJ = 0.5f;
        this.LIZLLL = 2.6666667f;
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper(), new Handler.Callback() { // from class: X.1ALe
            @Override // android.os.Handler.Callback
            public final boolean handleMessage(Message it) {
                int min;
                try {
                    StackCarrier.replay(it);
                    Intrinsics.checkNotNullParameter(it, "it");
                    MomentTextStickerSliderHelper momentTextStickerSliderHelper = this.a;
                    C2182041ALf<?> c2182041ALf = momentTextStickerSliderHelper.LIZIZ;
                    if (c2182041ALf != null) {
                        float f = it.arg1;
                        if (Build.VERSION.SDK_INT >= 26) {
                            min = momentTextStickerSliderHelper.LIZ.getMin();
                        } else {
                            min = 0;
                        }
                        float f2 = min;
                        float max = momentTextStickerSliderHelper.LIZ.getMax();
                        float f3 = momentTextStickerSliderHelper.LIZJ;
                        float f4 = momentTextStickerSliderHelper.LIZLLL;
                        if (f > f2) {
                            if (f >= max) {
                                f3 = f4;
                            } else {
                                f3 = ((f3 * (max - f)) + (f4 * (f - f2))) / (max - f2);
                            }
                        }
                        c2182041ALf.LJFF(c2182041ALf.LIZIZ() * f3);
                    }
                    StackCarrier.restore();
                    return true;
                } catch (Throwable th) {
                    StackCarrier.restore();
                    throw th;
                }
            }
        });
        QmiHandler.setName2(transmitHandler, "MomentTextStickerSliderHelper_<init>_mainHandler");
        this.LJFF = transmitHandler;
        seekBar.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() { // from class: X.1ALg
            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public final void onStartTrackingTouch(SeekBar seekBar2) {
                Intrinsics.checkNotNullParameter(seekBar2, "seekBar");
            }

            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public final void onStopTrackingTouch(SeekBar seekBar2) {
                Intrinsics.checkNotNullParameter(seekBar2, "seekBar");
            }

            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public final void onProgressChanged(SeekBar seekBar2, int i, boolean z) {
                Intrinsics.checkNotNullParameter(seekBar2, "seekBar");
                MomentTextStickerSliderHelper momentTextStickerSliderHelper = this.a;
                if (momentTextStickerSliderHelper.LIZIZ != null) {
                    TransmitHandler transmitHandler2 = momentTextStickerSliderHelper.LJFF;
                    transmitHandler2.sendMessage(transmitHandler2.obtainMessage(0, i, 0));
                }
            }
        });
    }

    public final void LIZ(float f) {
        int min;
        if (this.LJ) {
            SeekBar seekBar = this.LIZ;
            float f2 = this.LIZJ;
            float f3 = this.LIZLLL;
            if (Build.VERSION.SDK_INT >= 26) {
                min = seekBar.getMin();
            } else {
                min = 0;
            }
            float f4 = min;
            float max = this.LIZ.getMax();
            if (f > f2) {
                if (f >= f3) {
                    f4 = max;
                } else {
                    f4 = ((f4 * (f3 - f)) + (max * (f - f2))) / (f3 - f2);
                }
            }
            seekBar.setProgress(MathKt__MathJVMKt.roundToInt(f4));
            this.LJ = false;
        }
    }
}
