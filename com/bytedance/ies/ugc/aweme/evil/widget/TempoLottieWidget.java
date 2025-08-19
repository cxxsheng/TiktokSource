package com.bytedance.ies.ugc.aweme.evil.widget;

import X.AbstractC1868520ycB;
import X.AbstractC1870930yg4;
import X.InterfaceC1868350ybu;
import X.InterfaceC1868460yc5;
import X.InterfaceC1868470yc6;
import X.InterfaceC1868480yc7;
import X.InterfaceC1868530ycC;
import android.content.Context;
import android.view.View;
import com.bytedance.ies.ugc.aweme.evil.annotation.CallFromDsl;
import com.bytedance.ies.ugc.aweme.evil.view.TempoLottieView;
import com.bytedance.ies.ugc.aweme.evil.view.holder.NodeHolder;
import com.bytedance.ies.ugc.aweme.evil.widget.TempoLottieWidget;
import com.ss.ttm.player.MediaPlayer;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS162S1100000_37;
import kotlin.jvm.internal.ALambdaS868S0100000_37;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsJVMKt;

/* loaded from: classes32.dex */
public final class TempoLottieWidget extends EvilViewWidget {
    public TempoLottieWidget() {
        super("lottie-view");
    }

    @Override // com.bytedance.ies.ugc.aweme.evil.widget.EvilViewWidget, X.AbstractC1868520ycB
    public final void LIZLLL() {
        super.LIZLLL();
        AbstractC1868520ycB.LJI(this, "src", new InterfaceC1868480yc7() { // from class: X.0yiL
            @Override // X.InterfaceC1870790yfq
            public final void LIZ(String str, NodeHolder holder) {
                Intrinsics.checkNotNullParameter(holder, "holder");
                TempoLottieWidget tempoLottieWidget = this.LIZ;
                ALambdaS162S1100000_37 aLambdaS162S1100000_37 = new ALambdaS162S1100000_37(str, holder, 17);
                tempoLottieWidget.getClass();
                TempoLottieWidget.LJIIJ(holder, aLambdaS162S1100000_37);
            }
        });
        AbstractC1868520ycB.LJI(this, "speed", new InterfaceC1868470yc6() { // from class: X.0yjA
            @Override // X.InterfaceC1870790yfq
            public final void LIZ(Double d, NodeHolder holder) {
                double dDoubleValue;
                Double d2 = d;
                Intrinsics.checkNotNullParameter(holder, "holder");
                this.LIZ.getClass();
                TempoLottieView tempoLottieViewLJIIJ = TempoLottieWidget.LJIIJ(holder, null);
                if (tempoLottieViewLJIIJ != null) {
                    if (d2 != null) {
                        dDoubleValue = d2.doubleValue();
                    } else {
                        dDoubleValue = 1.0d;
                    }
                    tempoLottieViewLJIIJ.setSpeed(dDoubleValue);
                }
            }
        });
        AbstractC1868520ycB.LJI(this, "autoplay", new InterfaceC1868460yc5() { // from class: X.0yjD
            @Override // X.InterfaceC1870790yfq
            public final void LIZ(Boolean bool, NodeHolder holder) {
                boolean zBooleanValue;
                Boolean bool2 = bool;
                Intrinsics.checkNotNullParameter(holder, "holder");
                this.LIZ.getClass();
                TempoLottieView tempoLottieViewLJIIJ = TempoLottieWidget.LJIIJ(holder, null);
                if (tempoLottieViewLJIIJ != null) {
                    if (bool2 != null) {
                        zBooleanValue = bool2.booleanValue();
                    } else {
                        zBooleanValue = true;
                    }
                    tempoLottieViewLJIIJ.setAutoplay(zBooleanValue);
                }
            }
        });
        AbstractC1868520ycB.LJI(this, "auto-reverse", new InterfaceC1868460yc5() { // from class: X.0yjE
            @Override // X.InterfaceC1870790yfq
            public final void LIZ(Boolean bool, NodeHolder holder) {
                boolean zBooleanValue;
                Boolean bool2 = bool;
                Intrinsics.checkNotNullParameter(holder, "holder");
                this.LIZ.getClass();
                TempoLottieView tempoLottieViewLJIIJ = TempoLottieWidget.LJIIJ(holder, null);
                if (tempoLottieViewLJIIJ != null) {
                    if (bool2 != null) {
                        zBooleanValue = bool2.booleanValue();
                    } else {
                        zBooleanValue = false;
                    }
                    tempoLottieViewLJIIJ.setAutoReverse(zBooleanValue);
                }
            }
        });
        AbstractC1868520ycB.LJI(this, "loop-count", new InterfaceC1868350ybu() { // from class: X.0yiM
            @Override // X.InterfaceC1870790yfq
            public final void LIZ(Integer num, NodeHolder holder) {
                int iIntValue;
                Integer num2 = num;
                Intrinsics.checkNotNullParameter(holder, "holder");
                this.LIZ.getClass();
                TempoLottieView tempoLottieViewLJIIJ = TempoLottieWidget.LJIIJ(holder, null);
                if (tempoLottieViewLJIIJ != null) {
                    if (num2 != null) {
                        iIntValue = num2.intValue();
                    } else {
                        iIntValue = 1;
                    }
                    tempoLottieViewLJIIJ.setLoopCount(iIntValue);
                }
            }
        });
        AbstractC1868520ycB.LJI(this, "start-progress", new InterfaceC1868470yc6() { // from class: X.0yjB
            @Override // X.InterfaceC1870790yfq
            public final void LIZ(Double d, NodeHolder holder) {
                double dDoubleValue;
                Double d2 = d;
                Intrinsics.checkNotNullParameter(holder, "holder");
                this.LIZ.getClass();
                TempoLottieView tempoLottieViewLJIIJ = TempoLottieWidget.LJIIJ(holder, null);
                if (tempoLottieViewLJIIJ != null) {
                    if (d2 != null) {
                        dDoubleValue = d2.doubleValue();
                    } else {
                        dDoubleValue = 0.0d;
                    }
                    tempoLottieViewLJIIJ.setStartProgress(dDoubleValue);
                }
            }
        });
        AbstractC1868520ycB.LJI(this, "end-progress", new InterfaceC1868470yc6() { // from class: X.0yjC
            @Override // X.InterfaceC1870790yfq
            public final void LIZ(Double d, NodeHolder holder) {
                double dDoubleValue;
                Double d2 = d;
                Intrinsics.checkNotNullParameter(holder, "holder");
                this.LIZ.getClass();
                TempoLottieView tempoLottieViewLJIIJ = TempoLottieWidget.LJIIJ(holder, null);
                if (tempoLottieViewLJIIJ != null) {
                    if (d2 != null) {
                        dDoubleValue = d2.doubleValue();
                    } else {
                        dDoubleValue = 1.0d;
                    }
                    tempoLottieViewLJIIJ.setEndProgress(dDoubleValue);
                }
            }
        });
        LJII("onStart", new InterfaceC1868530ycC() { // from class: com.bytedance.ies.ugc.aweme.evil.widget.TempoLottieWidget$initWidget$8
            @Override // X.InterfaceC1868530ycC
            public final void LIZ(NodeHolder holder, Function0<Unit> action) {
                Intrinsics.checkNotNullParameter(holder, "holder");
                Intrinsics.checkNotNullParameter(action, "action");
                this.LIZ.getClass();
                TempoLottieView tempoLottieViewLJIIJ = TempoLottieWidget.LJIIJ(holder, null);
                if (tempoLottieViewLJIIJ != null) {
                    tempoLottieViewLJIIJ.setOnStart(new ALambdaS868S0100000_37(action, (Function0<Unit>) 148));
                }
            }
        });
        LJII("onCompletion", new InterfaceC1868530ycC() { // from class: com.bytedance.ies.ugc.aweme.evil.widget.TempoLottieWidget$initWidget$9
            @Override // X.InterfaceC1868530ycC
            public final void LIZ(NodeHolder holder, Function0<Unit> action) {
                Intrinsics.checkNotNullParameter(holder, "holder");
                Intrinsics.checkNotNullParameter(action, "action");
                this.LIZ.getClass();
                TempoLottieView tempoLottieViewLJIIJ = TempoLottieWidget.LJIIJ(holder, null);
                if (tempoLottieViewLJIIJ != null) {
                    tempoLottieViewLJIIJ.setOnCompletion(new ALambdaS868S0100000_37(action, (Function0<Unit>) 149));
                }
            }
        });
        LJII("onLoadFailed", new InterfaceC1868530ycC() { // from class: com.bytedance.ies.ugc.aweme.evil.widget.TempoLottieWidget$initWidget$10
            @Override // X.InterfaceC1868530ycC
            public final void LIZ(NodeHolder holder, Function0<Unit> action) {
                Intrinsics.checkNotNullParameter(holder, "holder");
                Intrinsics.checkNotNullParameter(action, "action");
                this.LIZ.getClass();
                TempoLottieView tempoLottieViewLJIIJ = TempoLottieWidget.LJIIJ(holder, null);
                if (tempoLottieViewLJIIJ != null) {
                    tempoLottieViewLJIIJ.setOnFail(new ALambdaS868S0100000_37(action, (Function0<Unit>) 146));
                }
            }
        });
        LJII("onLoadSuccess", new InterfaceC1868530ycC() { // from class: com.bytedance.ies.ugc.aweme.evil.widget.TempoLottieWidget$initWidget$11
            @Override // X.InterfaceC1868530ycC
            public final void LIZ(NodeHolder holder, Function0<Unit> action) {
                Intrinsics.checkNotNullParameter(holder, "holder");
                Intrinsics.checkNotNullParameter(action, "action");
                this.LIZ.getClass();
                TempoLottieView tempoLottieViewLJIIJ = TempoLottieWidget.LJIIJ(holder, null);
                if (tempoLottieViewLJIIJ != null) {
                    tempoLottieViewLJIIJ.setOnLoadSuccessCallback(new ALambdaS868S0100000_37(action, (Function0<Unit>) MediaPlayer.MEDIA_PLAYER_OPTION_ABR_STREAM_INFO));
                }
            }
        });
    }

    @Override // X.AbstractC1868520ycB
    public final NodeHolder LIZ(final Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new AbstractC1870930yg4(context, this) { // from class: X.0yl3
            public final TempoLottieView LJIIJ;

            @Override // com.bytedance.ies.ugc.aweme.evil.view.holder.NodeHolder
            public final View LJIL() {
                return this.LJIIJ;
            }

            @CallFromDsl(methodName = "getDuration")
            public final double getDuration() {
                return this.LJIIJ.getAnimDuration();
            }

            @CallFromDsl(methodName = "isPlaying")
            public final int isPlaying() {
                return this.LJIIJ.isAnimating() ? 1 : 0;
            }

            @CallFromDsl(methodName = "pause")
            public final void pause() {
                this.LJIIJ.pause();
            }

            @CallFromDsl(methodName = "play")
            public final void play() {
                this.LJIIJ.LJIIIIZZ();
            }

            @CallFromDsl(methodName = "resume")
            public final void resume() {
                this.LJIIJ.resume();
            }

            @CallFromDsl(methodName = "stop")
            public final void stop() {
                this.LJIIJ.stop();
            }

            @CallFromDsl(methodName = "seek")
            public final void seek(List<? extends Object> args) {
                Intrinsics.checkNotNullParameter(args, "args");
                Double doubleOrNull = StringsKt__StringNumberConversionsJVMKt.toDoubleOrNull(String.valueOf(CollectionsKt___CollectionsKt.getOrNull(args, 0)));
                if (doubleOrNull != null) {
                    this.LJIIJ.setProgress((float) doubleOrNull.doubleValue());
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(context, this);
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(this, "widget");
                this.LJIIJ = new TempoLottieView(context, null, 0);
            }
        };
    }

    public static TempoLottieView LJIIJ(NodeHolder nodeHolder, Function1 function1) {
        View viewLJIL = nodeHolder.LJIL();
        if (viewLJIL instanceof TempoLottieView) {
            if (function1 != null) {
                function1.invoke(viewLJIL);
            }
            return (TempoLottieView) viewLJIL;
        }
        return null;
    }
}
