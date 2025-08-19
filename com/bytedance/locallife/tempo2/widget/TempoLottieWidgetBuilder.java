package com.bytedance.locallife.tempo2.widget;

import X.AbstractC1870310yf4;
import X.C1872510yic;
import X.InterfaceC1869990yeY;
import X.InterfaceC1870000yeZ;
import X.InterfaceC1870010yea;
import X.InterfaceC1870330yf6;
import X.InterfaceC1870340yf7;
import android.content.Context;
import android.view.View;
import com.bytedance.locallife.tempo2.annotation.CallFromDsl;
import com.bytedance.locallife.tempo2.view.TempoLottieView;
import com.bytedance.locallife.tempo2.view.holder.NodeHolder;
import com.bytedance.locallife.tempo2.view.holder.NodeViewHolder;
import com.bytedance.locallife.tempo2.widget.TempoLottieWidgetBuilder;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS510S0200000_37;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsJVMKt;

/* loaded from: classes32.dex */
public final class TempoLottieWidgetBuilder extends C1872510yic {
    public TempoLottieWidgetBuilder() {
        super("lottie-view");
    }

    @Override // X.C1872510yic, X.AbstractC1870310yf4
    public final void LIZLLL() {
        super.LIZLLL();
        LJI(new String[]{"src", "json"}, new InterfaceC1870340yf7() { // from class: X.0yj2
            @Override // X.InterfaceC1870800yfr
            public final void LIZ(Object obj, NodeHolder holder) {
                List value = (List) obj;
                Intrinsics.checkNotNullParameter(value, "value");
                Intrinsics.checkNotNullParameter(holder, "holder");
                TempoLottieWidgetBuilder tempoLottieWidgetBuilder = this.LIZ;
                ALambdaS510S0200000_37 aLambdaS510S0200000_37 = new ALambdaS510S0200000_37(value, (List<Pair<String, Boolean>>) holder, (NodeHolder) 53);
                tempoLottieWidgetBuilder.getClass();
                TempoLottieWidgetBuilder.LJIILIIL(holder, aLambdaS510S0200000_37);
            }
        }, null);
        AbstractC1870310yf4.LJII(this, "speed", new InterfaceC1870000yeZ() { // from class: X.0yj4
            @Override // X.InterfaceC1870800yfr
            public final void LIZ(Double d, NodeHolder holder) {
                double dDoubleValue;
                Double d2 = d;
                Intrinsics.checkNotNullParameter(holder, "holder");
                this.LIZ.getClass();
                TempoLottieView tempoLottieViewLJIILIIL = TempoLottieWidgetBuilder.LJIILIIL(holder, null);
                if (tempoLottieViewLJIILIIL != null) {
                    if (d2 != null) {
                        dDoubleValue = d2.doubleValue();
                    } else {
                        dDoubleValue = 1.0d;
                    }
                    tempoLottieViewLJIILIIL.setSpeed(dDoubleValue);
                }
            }
        });
        AbstractC1870310yf4.LJII(this, "autoplay", new InterfaceC1869990yeY() { // from class: X.0yj8
            @Override // X.InterfaceC1870800yfr
            public final void LIZ(Boolean bool, NodeHolder holder) {
                boolean zBooleanValue;
                Boolean bool2 = bool;
                Intrinsics.checkNotNullParameter(holder, "holder");
                this.LIZ.getClass();
                TempoLottieView tempoLottieViewLJIILIIL = TempoLottieWidgetBuilder.LJIILIIL(holder, null);
                if (tempoLottieViewLJIILIIL != null) {
                    if (bool2 != null) {
                        zBooleanValue = bool2.booleanValue();
                    } else {
                        zBooleanValue = true;
                    }
                    tempoLottieViewLJIILIIL.setAutoplay(zBooleanValue);
                }
            }
        });
        AbstractC1870310yf4.LJII(this, "auto-reverse", new InterfaceC1869990yeY() { // from class: X.0yj9
            @Override // X.InterfaceC1870800yfr
            public final void LIZ(Boolean bool, NodeHolder holder) {
                boolean zBooleanValue;
                Boolean bool2 = bool;
                Intrinsics.checkNotNullParameter(holder, "holder");
                this.LIZ.getClass();
                TempoLottieView tempoLottieViewLJIILIIL = TempoLottieWidgetBuilder.LJIILIIL(holder, null);
                if (tempoLottieViewLJIILIIL != null) {
                    if (bool2 != null) {
                        zBooleanValue = bool2.booleanValue();
                    } else {
                        zBooleanValue = false;
                    }
                    tempoLottieViewLJIILIIL.setAutoReverse(zBooleanValue);
                }
            }
        });
        AbstractC1870310yf4.LJII(this, "loop-count", new InterfaceC1870010yea() { // from class: X.0yj7
            @Override // X.InterfaceC1870800yfr
            public final void LIZ(Integer num, NodeHolder holder) {
                int iIntValue;
                Integer num2 = num;
                Intrinsics.checkNotNullParameter(holder, "holder");
                this.LIZ.getClass();
                TempoLottieView tempoLottieViewLJIILIIL = TempoLottieWidgetBuilder.LJIILIIL(holder, null);
                if (tempoLottieViewLJIILIIL != null) {
                    if (num2 != null) {
                        iIntValue = num2.intValue();
                    } else {
                        iIntValue = 1;
                    }
                    tempoLottieViewLJIILIIL.setLoopCount(iIntValue);
                }
            }
        });
        AbstractC1870310yf4.LJII(this, "start-progress", new InterfaceC1870000yeZ() { // from class: X.0yj5
            @Override // X.InterfaceC1870800yfr
            public final void LIZ(Double d, NodeHolder holder) {
                double dDoubleValue;
                Double d2 = d;
                Intrinsics.checkNotNullParameter(holder, "holder");
                this.LIZ.getClass();
                TempoLottieView tempoLottieViewLJIILIIL = TempoLottieWidgetBuilder.LJIILIIL(holder, null);
                if (tempoLottieViewLJIILIIL != null) {
                    if (d2 != null) {
                        dDoubleValue = d2.doubleValue();
                    } else {
                        dDoubleValue = 0.0d;
                    }
                    tempoLottieViewLJIILIIL.setStartProgress(dDoubleValue);
                }
            }
        });
        AbstractC1870310yf4.LJII(this, "end-progress", new InterfaceC1870000yeZ() { // from class: X.0yj6
            @Override // X.InterfaceC1870800yfr
            public final void LIZ(Double d, NodeHolder holder) {
                double dDoubleValue;
                Double d2 = d;
                Intrinsics.checkNotNullParameter(holder, "holder");
                this.LIZ.getClass();
                TempoLottieView tempoLottieViewLJIILIIL = TempoLottieWidgetBuilder.LJIILIIL(holder, null);
                if (tempoLottieViewLJIILIIL != null) {
                    if (d2 != null) {
                        dDoubleValue = d2.doubleValue();
                    } else {
                        dDoubleValue = 1.0d;
                    }
                    tempoLottieViewLJIILIIL.setEndProgress(dDoubleValue);
                }
            }
        });
        LJIIIIZZ("onStart", new InterfaceC1870330yf6() { // from class: com.bytedance.locallife.tempo2.widget.TempoLottieWidgetBuilder$initWidget$8
            @Override // X.InterfaceC1870330yf6
            public final void LIZ(NodeHolder holder, final Function1<? super Map<String, ? extends Object>, Unit> action) {
                Intrinsics.checkNotNullParameter(holder, "holder");
                Intrinsics.checkNotNullParameter(action, "action");
                this.LIZ.getClass();
                TempoLottieView tempoLottieViewLJIILIIL = TempoLottieWidgetBuilder.LJIILIIL(holder, null);
                if (tempoLottieViewLJIILIIL != null) {
                    tempoLottieViewLJIILIIL.setOnStart(new Function0<Unit>() { // from class: com.bytedance.locallife.tempo2.widget.TempoLottieWidgetBuilder$initWidget$8.1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        /* JADX WARN: Multi-variable type inference failed */
                        {
                            super(0);
                        }

                        @Override // kotlin.jvm.functions.Function0
                        public /* bridge */ /* synthetic */ Unit invoke() {
                            action.invoke(null);
                            return Unit.INSTANCE;
                        }
                    });
                }
            }
        });
        LJIIIIZZ("onCompletion", new InterfaceC1870330yf6() { // from class: com.bytedance.locallife.tempo2.widget.TempoLottieWidgetBuilder$initWidget$9
            @Override // X.InterfaceC1870330yf6
            public final void LIZ(NodeHolder holder, final Function1<? super Map<String, ? extends Object>, Unit> action) {
                Intrinsics.checkNotNullParameter(holder, "holder");
                Intrinsics.checkNotNullParameter(action, "action");
                this.LIZ.getClass();
                TempoLottieView tempoLottieViewLJIILIIL = TempoLottieWidgetBuilder.LJIILIIL(holder, null);
                if (tempoLottieViewLJIILIIL != null) {
                    tempoLottieViewLJIILIIL.setOnCompletion(new Function0<Unit>() { // from class: com.bytedance.locallife.tempo2.widget.TempoLottieWidgetBuilder$initWidget$9.1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        /* JADX WARN: Multi-variable type inference failed */
                        {
                            super(0);
                        }

                        @Override // kotlin.jvm.functions.Function0
                        public /* bridge */ /* synthetic */ Unit invoke() {
                            action.invoke(null);
                            return Unit.INSTANCE;
                        }
                    });
                }
            }
        });
        LJIIIIZZ("onLoadFailed", new InterfaceC1870330yf6() { // from class: com.bytedance.locallife.tempo2.widget.TempoLottieWidgetBuilder$initWidget$10
            @Override // X.InterfaceC1870330yf6
            public final void LIZ(NodeHolder holder, final Function1<? super Map<String, ? extends Object>, Unit> action) {
                Intrinsics.checkNotNullParameter(holder, "holder");
                Intrinsics.checkNotNullParameter(action, "action");
                this.LIZ.getClass();
                TempoLottieView tempoLottieViewLJIILIIL = TempoLottieWidgetBuilder.LJIILIIL(holder, null);
                if (tempoLottieViewLJIILIIL != null) {
                    tempoLottieViewLJIILIIL.setOnFail(new Function0<Unit>() { // from class: com.bytedance.locallife.tempo2.widget.TempoLottieWidgetBuilder$initWidget$10.1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        /* JADX WARN: Multi-variable type inference failed */
                        {
                            super(0);
                        }

                        @Override // kotlin.jvm.functions.Function0
                        public /* bridge */ /* synthetic */ Unit invoke() {
                            action.invoke(null);
                            return Unit.INSTANCE;
                        }
                    });
                }
            }
        });
        LJIIIIZZ("onLoadSuccess", new InterfaceC1870330yf6() { // from class: com.bytedance.locallife.tempo2.widget.TempoLottieWidgetBuilder$initWidget$11
            @Override // X.InterfaceC1870330yf6
            public final void LIZ(NodeHolder holder, final Function1<? super Map<String, ? extends Object>, Unit> action) {
                Intrinsics.checkNotNullParameter(holder, "holder");
                Intrinsics.checkNotNullParameter(action, "action");
                this.LIZ.getClass();
                TempoLottieView tempoLottieViewLJIILIIL = TempoLottieWidgetBuilder.LJIILIIL(holder, null);
                if (tempoLottieViewLJIILIIL != null) {
                    tempoLottieViewLJIILIIL.setOnLoadSuccessCallback(new Function0<Unit>() { // from class: com.bytedance.locallife.tempo2.widget.TempoLottieWidgetBuilder$initWidget$11.1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        /* JADX WARN: Multi-variable type inference failed */
                        {
                            super(0);
                        }

                        @Override // kotlin.jvm.functions.Function0
                        public /* bridge */ /* synthetic */ Unit invoke() {
                            action.invoke(null);
                            return Unit.INSTANCE;
                        }
                    });
                }
            }
        });
    }

    @Override // X.AbstractC1870310yf4
    public final NodeHolder LIZ(final Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new NodeViewHolder(context, this) { // from class: X.0yl4
            public final TempoLottieView LJIILJJIL;

            @Override // com.bytedance.locallife.tempo2.view.holder.NodeHolder
            public final View LJIILL() {
                return this.LJIILJJIL;
            }

            @CallFromDsl(methodName = "getDuration")
            public final double getDuration() {
                return this.LJIILJJIL.getAnimDuration();
            }

            @CallFromDsl(methodName = "isPlaying")
            public final int isPlaying() {
                return this.LJIILJJIL.isAnimating() ? 1 : 0;
            }

            @CallFromDsl(methodName = "pause")
            public final void pause() {
                this.LJIILJJIL.pause();
            }

            @CallFromDsl(methodName = "play")
            public final void play() {
                this.LJIILJJIL.LJIIJJI();
            }

            @CallFromDsl(methodName = "resume")
            public final void resume() {
                this.LJIILJJIL.resume();
            }

            @CallFromDsl(methodName = "stop")
            public final void stop() {
                this.LJIILJJIL.stop();
            }

            @CallFromDsl(methodName = "seek")
            public final void seek(List<? extends Object> args) {
                Intrinsics.checkNotNullParameter(args, "args");
                Double doubleOrNull = StringsKt__StringNumberConversionsJVMKt.toDoubleOrNull(String.valueOf(CollectionsKt___CollectionsKt.getOrNull(args, 0)));
                if (doubleOrNull != null) {
                    this.LJIILJJIL.setProgress((float) doubleOrNull.doubleValue());
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(context, this);
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(this, "widget");
                this.LJIILJJIL = new TempoLottieView(context, null, 0);
            }
        };
    }

    public static TempoLottieView LJIILIIL(NodeHolder nodeHolder, Function1 function1) {
        View viewLJIILL = nodeHolder.LJIILL();
        if (viewLJIILL instanceof TempoLottieView) {
            if (function1 != null) {
                function1.invoke(viewLJIILL);
            }
            return (TempoLottieView) viewLJIILL;
        }
        return null;
    }
}
