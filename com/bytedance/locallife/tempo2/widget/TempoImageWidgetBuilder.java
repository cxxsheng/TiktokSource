package com.bytedance.locallife.tempo2.widget;

import X.AbstractC1870310yf4;
import X.C1758870vlK;
import X.C1872510yic;
import X.InterfaceC1869900yeP;
import X.InterfaceC1869990yeY;
import X.InterfaceC1870020yeb;
import X.InterfaceC1870330yf6;
import X.InterfaceC1870350yf8;
import android.content.Context;
import android.graphics.ColorFilter;
import android.net.Uri;
import android.view.View;
import android.widget.ImageView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.locallife.tempo2.TempoTemplateCard;
import com.bytedance.locallife.tempo2.annotation.CallFromDsl;
import com.bytedance.locallife.tempo2.basic.PreloadMode;
import com.bytedance.locallife.tempo2.view.TempoImageView;
import com.bytedance.locallife.tempo2.view.holder.NodeHolder;
import com.bytedance.locallife.tempo2.view.holder.NodeViewHolder;
import com.bytedance.locallife.tempo2.widget.TempoImageWidgetBuilder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.backends.pipeline.Fresco;
import com.facebook.fresco.animation.drawable.AnimatedDrawable2;
import com.facebook.imagepipeline.common.RotationOptions;
import com.facebook.imagepipeline.request.ImageRequest;
import com.facebook.imagepipeline.request.ImageRequestBuilder;
import com.ss.android.ugc.aweme.R;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS921S0100000_37;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes32.dex */
public final class TempoImageWidgetBuilder extends C1872510yic {
    public final C1758870vlK LJI;

    @Override // X.C1872510yic, X.AbstractC1870310yf4
    public final void LIZLLL() {
        super.LIZLLL();
        AbstractC1870310yf4.LJII(this, "tint-color", new InterfaceC1870020yeb() { // from class: X.0yjh
            @Override // X.InterfaceC1870800yfr
            public final void LIZ(String str, NodeHolder holder) {
                String str2 = str;
                Intrinsics.checkNotNullParameter(holder, "holder");
                View viewLJIILL = holder.LJIILL();
                if (viewLJIILL instanceof TempoImageView) {
                    if (str2 != null && (!StringsKt__StringsKt.isBlank(str2))) {
                        Integer numLIZIZ = C2404891IyS.LIZIZ(str2);
                        if (numLIZIZ != null) {
                            ((ImageView) viewLJIILL).setColorFilter(numLIZIZ.intValue());
                            return;
                        }
                        return;
                    }
                    ((ImageView) viewLJIILL).setColorFilter((ColorFilter) null);
                }
            }
        });
        AbstractC1870310yf4.LJII(this, "mode", new InterfaceC1870020yeb() { // from class: X.0ykp
            /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
            /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
            java.lang.NullPointerException
             */
            /* JADX WARN: Removed duplicated region for block: B:8:0x0020  */
            @Override // X.InterfaceC1870800yfr
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void LIZ(java.lang.String r3, com.bytedance.locallife.tempo2.view.holder.NodeHolder r4) {
                /*
                    r2 = this;
                    java.lang.String r3 = (java.lang.String) r3
                    java.lang.String r0 = "holder"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
                    android.view.View r1 = r4.LJIILL()
                    boolean r0 = r1 instanceof com.bytedance.locallife.tempo2.view.TempoImageView
                    if (r0 == 0) goto L25
                    com.facebook.drawee.view.DraweeView r1 = (com.facebook.drawee.view.DraweeView) r1
                    com.facebook.drawee.interfaces.DraweeHierarchy r1 = r1.getHierarchy()
                    com.facebook.drawee.generic.GenericDraweeHierarchy r1 = (com.facebook.drawee.generic.GenericDraweeHierarchy) r1
                    if (r3 == 0) goto L20
                    int r0 = r3.hashCode()
                    switch(r0) {
                        case -1364013995: goto L26;
                        case -1362001767: goto L31;
                        case -797304696: goto L3c;
                        case 727618043: goto L47;
                        default: goto L20;
                    }
                L20:
                    com.facebook.drawee.drawable.ScalingUtils$ScaleType r0 = com.facebook.drawee.drawable.ScalingUtils.ScaleType.FIT_XY
                L22:
                    r1.setActualImageScaleType(r0)
                L25:
                    return
                L26:
                    java.lang.String r0 = "center"
                    boolean r0 = r3.equals(r0)
                    if (r0 == 0) goto L20
                    com.facebook.drawee.drawable.ScalingUtils$ScaleType r0 = com.facebook.drawee.drawable.ScalingUtils.ScaleType.CENTER
                    goto L22
                L31:
                    java.lang.String r0 = "aspectFit"
                    boolean r0 = r3.equals(r0)
                    if (r0 == 0) goto L20
                    com.facebook.drawee.drawable.ScalingUtils$ScaleType r0 = com.facebook.drawee.drawable.ScalingUtils.ScaleType.FIT_CENTER
                    goto L22
                L3c:
                    java.lang.String r0 = "scaleToFill"
                    boolean r0 = r3.equals(r0)
                    if (r0 == 0) goto L20
                    com.facebook.drawee.drawable.ScalingUtils$ScaleType r0 = com.facebook.drawee.drawable.ScalingUtils.ScaleType.FIT_XY
                    goto L22
                L47:
                    java.lang.String r0 = "aspectFill"
                    boolean r0 = r3.equals(r0)
                    if (r0 == 0) goto L20
                    com.facebook.drawee.drawable.ScalingUtils$ScaleType r0 = com.facebook.drawee.drawable.ScalingUtils.ScaleType.CENTER_CROP
                    goto L22
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1873880ykp.LIZ(java.lang.Object, com.bytedance.locallife.tempo2.view.holder.NodeHolder):void");
            }
        });
        LJI(new String[]{"cap-insets", "cap-insets-scale"}, new InterfaceC1870350yf8() { // from class: X.0yj3
            @Override // X.InterfaceC1870800yfr
            public final void LIZ(Object obj, NodeHolder holder) {
                String string;
                Object first;
                Object first2;
                List list = (List) obj;
                Intrinsics.checkNotNullParameter(list, "list");
                Intrinsics.checkNotNullParameter(holder, "holder");
                View viewLJIILL = holder.LJIILL();
                if (viewLJIILL instanceof TempoImageView) {
                    Pair pair = (Pair) CollectionsKt___CollectionsKt.getOrNull(list, 0);
                    String string2 = null;
                    if (pair != null && (first2 = pair.getFirst()) != null) {
                        string = first2.toString();
                    } else {
                        string = null;
                    }
                    Pair pair2 = (Pair) CollectionsKt___CollectionsKt.getOrNull(list, 1);
                    if (pair2 != null && (first = pair2.getFirst()) != null) {
                        string2 = first.toString();
                    }
                    TempoImageView tempoImageView = (TempoImageView) viewLJIILL;
                    tempoImageView.h = string;
                    tempoImageView.i = string2;
                }
            }
        }, null);
        AbstractC1870310yf4.LJII(this, "auto-size", new InterfaceC1869990yeY() { // from class: X.0yjd
            @Override // X.InterfaceC1870800yfr
            public final void LIZ(Boolean bool, NodeHolder holder) {
                Intrinsics.checkNotNullParameter(holder, "holder");
                TempoImageWidgetBuilder tempoImageWidgetBuilder = this.LIZ;
                ALambdaS921S0100000_37 aLambdaS921S0100000_37 = new ALambdaS921S0100000_37(bool, 292);
                tempoImageWidgetBuilder.getClass();
                TempoImageWidgetBuilder.LJIILIIL(holder, aLambdaS921S0100000_37);
            }
        });
        LJI(new String[]{"src", "loop-count", "autoplay", "fetch-priority", "cache-choice", "placeholder", "blur-radius"}, new InterfaceC1870350yf8() { // from class: X.0yj1
            @Override // X.InterfaceC1870800yfr
            public final void LIZ(Object obj, NodeHolder holder) {
                String string;
                Integer intOrNull;
                boolean zLIZ;
                String string2;
                String string3;
                String string4;
                Integer numValueOf;
                TempoTemplateCard.RefreshFrom refreshFrom;
                boolean z;
                C1874200ylL c1874200ylL;
                Object first;
                Object first2;
                Object first3;
                Object first4;
                Object first5;
                String string5;
                Object first6;
                List list = (List) obj;
                Intrinsics.checkNotNullParameter(list, "list");
                Intrinsics.checkNotNullParameter(holder, "holder");
                View viewLJIILL = holder.LJIILL();
                if (viewLJIILL instanceof TempoImageView) {
                    Pair pair = (Pair) CollectionsKt___CollectionsKt.getOrNull(list, 0);
                    if (pair != null && (first6 = pair.getFirst()) != null) {
                        string = first6.toString();
                    } else {
                        string = null;
                    }
                    Pair pair2 = (Pair) CollectionsKt___CollectionsKt.getOrNull(list, 1);
                    if (pair2 != null && (first5 = pair2.getFirst()) != null && (string5 = first5.toString()) != null) {
                        intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(string5);
                    } else {
                        intOrNull = null;
                    }
                    Pair pair3 = (Pair) CollectionsKt___CollectionsKt.getOrNull(list, 2);
                    if (pair3 == null || ((Boolean) pair3.getSecond()).booleanValue()) {
                        zLIZ = true;
                    } else {
                        zLIZ = C1871320ygh.LIZ(pair3.getFirst());
                    }
                    Pair pair4 = (Pair) CollectionsKt___CollectionsKt.getOrNull(list, 3);
                    if (pair4 != null && (first4 = pair4.getFirst()) != null) {
                        string2 = first4.toString();
                    } else {
                        string2 = null;
                    }
                    Pair pair5 = (Pair) CollectionsKt___CollectionsKt.getOrNull(list, 4);
                    if (pair5 != null && (first3 = pair5.getFirst()) != null) {
                        string3 = first3.toString();
                    } else {
                        string3 = null;
                    }
                    Pair pair6 = (Pair) CollectionsKt___CollectionsKt.getOrNull(list, 5);
                    if (pair6 != null && (first2 = pair6.getFirst()) != null) {
                        string4 = first2.toString();
                    } else {
                        string4 = null;
                    }
                    Pair pair7 = (Pair) CollectionsKt___CollectionsKt.getOrNull(list, 6);
                    if (pair7 != null && (first = pair7.getFirst()) != null) {
                        numValueOf = Integer.valueOf((int) C1870700yfh.LIZ(first).LIZ);
                    } else {
                        numValueOf = null;
                    }
                    C1869320ydT c1869320ydT = holder.LJFF;
                    if (c1869320ydT != null) {
                        refreshFrom = c1869320ydT.LJIILIIL;
                    } else {
                        refreshFrom = null;
                    }
                    if (refreshFrom == TempoTemplateCard.RefreshFrom.SET_STATE) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (string == null) {
                        c1874200ylL = null;
                    } else {
                        c1874200ylL = new C1874200ylL(intOrNull, numValueOf, string, string3, string2, string4, zLIZ);
                    }
                    TempoImageView tempoImageView = (TempoImageView) viewLJIILL;
                    C1874200ylL lastLoadRequest = tempoImageView.getLastLoadRequest();
                    if (lastLoadRequest != null && lastLoadRequest.LIZ(c1874200ylL) && z) {
                        tempoImageView.setLoopCount(intOrNull);
                        return;
                    }
                    if (c1874200ylL == null) {
                        tempoImageView.setActualImageResource(R.drawable.__res_0x7f085f4f);
                        return;
                    }
                    tempoImageView.f8068m = System.currentTimeMillis();
                    if (tempoImageView.a) {
                        tempoImageView.r = c1874200ylL;
                    } else {
                        tempoImageView.LJIJ(c1874200ylL, null);
                    }
                }
            }
        }, new InterfaceC1869900yeP() { // from class: X.0yjb
            @Override // X.InterfaceC1869900yeP
            public final void LIZ(C1869320ydT loadConfig, List data) throws Throwable {
                Object objCreateFailure;
                Intrinsics.checkNotNullParameter(loadConfig, "loadConfig");
                Intrinsics.checkNotNullParameter(data, "data");
                if (loadConfig.LJIIJ == PreloadMode.NONE && loadConfig.LJIIL == null && loadConfig.LJIILIIL == TempoTemplateCard.RefreshFrom.LOAD) {
                    TempoImageWidgetBuilder tempoImageWidgetBuilder = this.LIZ;
                    try {
                        ImageRequestBuilder imageRequestBuilderNewBuilderWithSource = ImageRequestBuilder.newBuilderWithSource(Uri.parse(String.valueOf(((Pair) ((ArrayList) data).get(0)).getSecond())));
                        imageRequestBuilderNewBuilderWithSource.setRotationOptions(RotationOptions.autoRotateAtRenderTime());
                        ImageRequest imageRequestBuild = imageRequestBuilderNewBuilderWithSource.build();
                        if (tempoImageWidgetBuilder.LJI.LIZIZ == 1) {
                            objCreateFailure = Fresco.getImagePipeline().prefetchToDiskCache(imageRequestBuild, null);
                        } else {
                            objCreateFailure = Fresco.getImagePipeline().prefetchToBitmapCache(imageRequestBuild, null);
                        }
                        Result.m1866constructorimpl(objCreateFailure);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.lo.tempo2.w.TempoImageWidgetBuilder$initWidget$6", "cal", "java/lang/Throwable", ProfileManager.VERSION);
                        objCreateFailure = ResultKt.createFailure(th);
                        Result.m1866constructorimpl(objCreateFailure);
                    }
                    Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
                    if (thM1869exceptionOrNullimpl != null) {
                        C1871050ygG.LIZ(thM1869exceptionOrNullimpl);
                    }
                }
            }
        });
        LJIIIIZZ("onStart", new InterfaceC1870330yf6() { // from class: com.bytedance.locallife.tempo2.widget.TempoImageWidgetBuilder$initWidget$7
            @Override // X.InterfaceC1870330yf6
            public final void LIZ(NodeHolder holder, Function1<? super Map<String, ? extends Object>, Unit> function) {
                Intrinsics.checkNotNullParameter(holder, "holder");
                Intrinsics.checkNotNullParameter(function, "function");
                TempoImageWidgetBuilder tempoImageWidgetBuilder = this.LIZ;
                ALambdaS921S0100000_37 aLambdaS921S0100000_37 = new ALambdaS921S0100000_37(function, (Function1<? super Exception, Unit>) 293);
                tempoImageWidgetBuilder.getClass();
                TempoImageWidgetBuilder.LJIILIIL(holder, aLambdaS921S0100000_37);
            }
        });
        LJIIIIZZ("onCompletion", new InterfaceC1870330yf6() { // from class: com.bytedance.locallife.tempo2.widget.TempoImageWidgetBuilder$initWidget$8
            @Override // X.InterfaceC1870330yf6
            public final void LIZ(NodeHolder holder, Function1<? super Map<String, ? extends Object>, Unit> function) {
                Intrinsics.checkNotNullParameter(holder, "holder");
                Intrinsics.checkNotNullParameter(function, "function");
                TempoImageWidgetBuilder tempoImageWidgetBuilder = this.LIZ;
                ALambdaS921S0100000_37 aLambdaS921S0100000_37 = new ALambdaS921S0100000_37(function, (Function1<? super Exception, Unit>) 294);
                tempoImageWidgetBuilder.getClass();
                TempoImageWidgetBuilder.LJIILIIL(holder, aLambdaS921S0100000_37);
            }
        });
        LJIIIIZZ("onLoadFailed", new InterfaceC1870330yf6() { // from class: com.bytedance.locallife.tempo2.widget.TempoImageWidgetBuilder$initWidget$9
            @Override // X.InterfaceC1870330yf6
            public final void LIZ(NodeHolder holder, Function1<? super Map<String, ? extends Object>, Unit> function) {
                Intrinsics.checkNotNullParameter(holder, "holder");
                Intrinsics.checkNotNullParameter(function, "function");
                TempoImageWidgetBuilder tempoImageWidgetBuilder = this.LIZ;
                ALambdaS921S0100000_37 aLambdaS921S0100000_37 = new ALambdaS921S0100000_37(function, (Function1<? super Exception, Unit>) 295);
                tempoImageWidgetBuilder.getClass();
                TempoImageWidgetBuilder.LJIILIIL(holder, aLambdaS921S0100000_37);
            }
        });
        LJIIIIZZ("onLoadSuccess", new InterfaceC1870330yf6() { // from class: com.bytedance.locallife.tempo2.widget.TempoImageWidgetBuilder$initWidget$10
            @Override // X.InterfaceC1870330yf6
            public final void LIZ(NodeHolder holder, Function1<? super Map<String, ? extends Object>, Unit> function) {
                Intrinsics.checkNotNullParameter(holder, "holder");
                Intrinsics.checkNotNullParameter(function, "function");
                TempoImageWidgetBuilder tempoImageWidgetBuilder = this.LIZ;
                ALambdaS921S0100000_37 aLambdaS921S0100000_37 = new ALambdaS921S0100000_37(function, (Function1<? super Exception, Unit>) 291);
                tempoImageWidgetBuilder.getClass();
                TempoImageWidgetBuilder.LJIILIIL(holder, aLambdaS921S0100000_37);
            }
        });
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TempoImageWidgetBuilder(C1758870vlK imageOptions) {
        super("image");
        Intrinsics.checkNotNullParameter(imageOptions, "imageOptions");
        this.LJI = imageOptions;
    }

    @Override // X.AbstractC1870310yf4
    public final NodeHolder LIZ(final Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new NodeViewHolder(context, this) { // from class: X.0yje
            public final TempoImageView LJIILJJIL;

            @Override // com.bytedance.locallife.tempo2.view.holder.NodeHolder
            public final View LJIILL() {
                return this.LJIILJJIL;
            }

            @CallFromDsl(methodName = "play")
            public final void play() {
                AnimatedDrawable2 animatedDrawable2 = this.LJIILJJIL.f;
                if (animatedDrawable2 != null) {
                    animatedDrawable2.start();
                }
            }

            @CallFromDsl(methodName = "stop")
            public final void stop() {
                AnimatedDrawable2 animatedDrawable2 = this.LJIILJJIL.f;
                if (animatedDrawable2 != null) {
                    animatedDrawable2.stop();
                }
            }

            @Override // com.bytedance.locallife.tempo2.view.holder.NodeHolder
            public final void LJIIIIZZ() {
                C1874800ymJ c1874800ymJ = this.LJIILJJIL.k;
                if (c1874800ymJ != null) {
                    C1874360ylb c1874360ylb = c1874800ymJ.LIZIZ;
                    if (c1874360ylb != null) {
                        c1874360ylb.LIZ();
                    }
                    c1874800ymJ.LIZIZ = null;
                }
            }

            @Override // com.bytedance.locallife.tempo2.view.holder.NodeHolder
            public final void LJIIIZ() {
                C1870980yg9 c1870980yg9LJIIZILJ = LJIIZILJ();
                if (c1870980yg9LJIIZILJ == null) {
                    return;
                }
                this.LJIILJJIL.LJIJJLI(NodeViewHolder.LJIJJLI(c1870980yg9LJIIZILJ.LIZ), NodeViewHolder.LJIJJLI(c1870980yg9LJIIZILJ.LIZIZ));
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(context, this);
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(this, "widget");
                this.LJIILJJIL = new TempoImageView(context, this.LJI);
            }
        };
    }

    public static void LJIILIIL(NodeHolder nodeHolder, Function1 function1) {
        View viewLJIILL = nodeHolder.LJIILL();
        if (viewLJIILL instanceof TempoImageView) {
            function1.invoke(viewLJIILL);
        }
    }
}
