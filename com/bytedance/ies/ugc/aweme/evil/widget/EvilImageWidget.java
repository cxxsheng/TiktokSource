package com.bytedance.ies.ugc.aweme.evil.widget;

import X.AbstractC1868520ycB;
import X.AbstractC1870930yg4;
import X.InterfaceC1868450yc4;
import X.InterfaceC1868480yc7;
import X.InterfaceC1868510ycA;
import X.InterfaceC1868530ycC;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.ColorFilter;
import android.net.Uri;
import android.view.View;
import android.widget.ImageView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.evil.Card;
import com.bytedance.ies.ugc.aweme.evil.annotation.CallFromDsl;
import com.bytedance.ies.ugc.aweme.evil.view.EvilImageView;
import com.bytedance.ies.ugc.aweme.evil.view.EvilImageView$loadFromURL$controllerListener$1;
import com.bytedance.ies.ugc.aweme.evil.view.holder.NodeHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.backends.pipeline.Fresco;
import com.facebook.drawee.backends.pipeline.PipelineDraweeControllerBuilder;
import com.facebook.drawee.controller.AbstractDraweeController;
import com.facebook.drawee.drawable.ScalingUtils;
import com.facebook.drawee.generic.GenericDraweeHierarchy;
import com.facebook.drawee.view.DraweeView;
import com.facebook.fresco.animation.drawable.AnimatedDrawable2;
import com.facebook.imagepipeline.common.RotationOptions;
import com.facebook.imagepipeline.request.ImageRequestBuilder;
import com.ss.android.ugc.aweme.R;
import java.util.ArrayList;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS921S0100000_37;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;

/* loaded from: classes32.dex */
public final class EvilImageWidget extends EvilViewWidget {
    public EvilImageWidget() {
        super("image");
    }

    @Override // com.bytedance.ies.ugc.aweme.evil.widget.EvilViewWidget, X.AbstractC1868520ycB
    public final void LIZLLL() {
        super.LIZLLL();
        AbstractC1868520ycB.LJI(this, "tint-color", new InterfaceC1868480yc7() { // from class: X.0yjg
            @Override // X.InterfaceC1870790yfq
            public final void LIZ(String str, NodeHolder holder) {
                String str2 = str;
                Intrinsics.checkNotNullParameter(holder, "holder");
                View viewLJIL = holder.LJIL();
                if (viewLJIL instanceof EvilImageView) {
                    if (str2 != null && (!StringsKt__StringsKt.isBlank(str2))) {
                        ((ImageView) viewLJIL).setColorFilter(C470930ISa.LIZ(C2404901IyT.LIZ(str2, null)));
                    } else {
                        ((ImageView) viewLJIL).setColorFilter((ColorFilter) null);
                    }
                }
            }
        });
        AbstractC1868520ycB.LJI(this, "mode", new InterfaceC1868480yc7() { // from class: X.0yko
            /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
            java.lang.NullPointerException
             */
            @Override // X.InterfaceC1870790yfq
            public final void LIZ(String str, NodeHolder holder) {
                String str2 = str;
                Intrinsics.checkNotNullParameter(holder, "holder");
                View viewLJIL = holder.LJIL();
                if (viewLJIL instanceof EvilImageView) {
                    if (str2 != null) {
                        switch (str2.hashCode()) {
                            case -1364013995:
                                if (str2.equals("center")) {
                                    GenericDraweeHierarchy genericDraweeHierarchy = (GenericDraweeHierarchy) ((DraweeView) viewLJIL).getHierarchy();
                                    Intrinsics.checkNotNullExpressionValue(genericDraweeHierarchy, "view.hierarchy");
                                    genericDraweeHierarchy.setActualImageScaleType(ScalingUtils.ScaleType.CENTER);
                                    return;
                                }
                                break;
                            case -1362001767:
                                if (str2.equals("aspectFit")) {
                                    GenericDraweeHierarchy genericDraweeHierarchy2 = (GenericDraweeHierarchy) ((DraweeView) viewLJIL).getHierarchy();
                                    Intrinsics.checkNotNullExpressionValue(genericDraweeHierarchy2, "view.hierarchy");
                                    genericDraweeHierarchy2.setActualImageScaleType(ScalingUtils.ScaleType.FIT_CENTER);
                                    return;
                                }
                                break;
                            case -797304696:
                                if (str2.equals("scaleToFill")) {
                                    GenericDraweeHierarchy genericDraweeHierarchy3 = (GenericDraweeHierarchy) ((DraweeView) viewLJIL).getHierarchy();
                                    Intrinsics.checkNotNullExpressionValue(genericDraweeHierarchy3, "view.hierarchy");
                                    genericDraweeHierarchy3.setActualImageScaleType(ScalingUtils.ScaleType.FIT_XY);
                                    return;
                                }
                                break;
                            case 727618043:
                                if (str2.equals("aspectFill")) {
                                    GenericDraweeHierarchy genericDraweeHierarchy4 = (GenericDraweeHierarchy) ((DraweeView) viewLJIL).getHierarchy();
                                    Intrinsics.checkNotNullExpressionValue(genericDraweeHierarchy4, "view.hierarchy");
                                    genericDraweeHierarchy4.setActualImageScaleType(ScalingUtils.ScaleType.CENTER_CROP);
                                    return;
                                }
                                break;
                        }
                    }
                    GenericDraweeHierarchy genericDraweeHierarchy5 = (GenericDraweeHierarchy) ((DraweeView) viewLJIL).getHierarchy();
                    Intrinsics.checkNotNullExpressionValue(genericDraweeHierarchy5, "view.hierarchy");
                    genericDraweeHierarchy5.setActualImageScaleType(ScalingUtils.ScaleType.FIT_XY);
                }
            }
        });
        LJFF(new String[]{"src", "loop-count", "autoplay"}, new InterfaceC1868510ycA() { // from class: X.0yjj
            @Override // X.InterfaceC1870790yfq
            public final void LIZ(Object obj, NodeHolder holder) {
                String string;
                boolean z;
                Object first;
                String string2;
                Object first2;
                List list = (List) obj;
                Intrinsics.checkNotNullParameter(list, "list");
                Intrinsics.checkNotNullParameter(holder, "holder");
                View viewLJIL = holder.LJIL();
                if (viewLJIL instanceof EvilImageView) {
                    Pair pair = (Pair) CollectionsKt___CollectionsKt.getOrNull(list, 0);
                    Integer intOrNull = null;
                    if (pair != null && (first2 = pair.getFirst()) != null) {
                        string = first2.toString();
                    } else {
                        string = null;
                    }
                    EvilImageView evilImageView = (EvilImageView) viewLJIL;
                    String lastLoadUrl = evilImageView.getLastLoadUrl();
                    boolean zLIZIZ = true;
                    if (holder.LJFF().LIZIZ == Card.RefreshFrom.SET_STATE) {
                        z = true;
                    } else {
                        z = false;
                    }
                    Pair pair2 = (Pair) CollectionsKt___CollectionsKt.getOrNull(list, 1);
                    if (pair2 != null && (first = pair2.getFirst()) != null && (string2 = first.toString()) != null) {
                        intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(string2);
                    }
                    if (string != null && lastLoadUrl != null && Intrinsics.areEqual(lastLoadUrl, string) && z) {
                        evilImageView.setLoopCount(intOrNull);
                        return;
                    }
                    Pair pair3 = (Pair) CollectionsKt___CollectionsKt.getOrNull(list, 2);
                    if (pair3 != null && !((Boolean) pair3.getSecond()).booleanValue()) {
                        zLIZIZ = C520301te.LIZIZ(pair3.getFirst());
                    }
                    if (string == null) {
                        evilImageView.setActualImageResource(R.drawable.__res_0x7f085f4f);
                        return;
                    }
                    evilImageView.g = string;
                    evilImageView.setLoopCount(intOrNull);
                    EvilImageView$loadFromURL$controllerListener$1 evilImageView$loadFromURL$controllerListener$1 = new EvilImageView$loadFromURL$controllerListener$1(evilImageView, zLIZIZ);
                    PipelineDraweeControllerBuilder pipelineDraweeControllerBuilderNewDraweeControllerBuilder = Fresco.newDraweeControllerBuilder();
                    pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setUri(Uri.parse(string));
                    pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setAutoPlayAnimations(false);
                    pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setControllerListener(evilImageView$loadFromURL$controllerListener$1);
                    AbstractDraweeController abstractDraweeControllerBuild = pipelineDraweeControllerBuilderNewDraweeControllerBuilder.build();
                    Intrinsics.checkNotNullExpressionValue(abstractDraweeControllerBuild, "Fresco.newDraweeControll…ner)\n            .build()");
                    evilImageView.setController(abstractDraweeControllerBuild);
                }
            }
        }, new InterfaceC1868450yc4() { // from class: X.0yjc
            /* JADX WARN: Multi-variable type inference failed */
            @Override // X.InterfaceC1868450yc4
            public final List<Pair<String, Object>> call(List<? extends Pair<String, ? extends Object>> it) {
                Intrinsics.checkNotNullParameter(it, "it");
                if (!Intrinsics.areEqual(C1868550ycE.LIZ.get(), Boolean.TRUE)) {
                    try {
                        ImageRequestBuilder imageRequestBuilderNewBuilderWithSource = ImageRequestBuilder.newBuilderWithSource(Uri.parse(String.valueOf(((Pair) ((ArrayList) it).get(0)).getSecond())));
                        imageRequestBuilderNewBuilderWithSource.setRotationOptions(RotationOptions.autoRotateAtRenderTime());
                        Fresco.getImagePipeline().prefetchToBitmapCache(imageRequestBuilderNewBuilderWithSource.build(), null);
                        return it;
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.ie.u.aw.evi.w.EvilImageWidget$initWidget$4", "cal", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
                return it;
            }
        });
        LJII("onStart", new InterfaceC1868530ycC() { // from class: com.bytedance.ies.ugc.aweme.evil.widget.EvilImageWidget$initWidget$5
            @Override // X.InterfaceC1868530ycC
            public final void LIZ(NodeHolder holder, Function0<Unit> function) throws JSONException, IllegalAccessException, NoSuchFieldException, Resources.NotFoundException, SecurityException, IllegalArgumentException {
                Intrinsics.checkNotNullParameter(holder, "holder");
                Intrinsics.checkNotNullParameter(function, "function");
                EvilImageWidget evilImageWidget = this.LIZ;
                ALambdaS921S0100000_37 aLambdaS921S0100000_37 = new ALambdaS921S0100000_37(function, (Function0<Unit>) 215);
                evilImageWidget.getClass();
                View viewLJIL = holder.LJIL();
                if (viewLJIL instanceof EvilImageView) {
                    aLambdaS921S0100000_37.invoke(viewLJIL);
                }
            }
        });
        LJII("onCompletion", new InterfaceC1868530ycC() { // from class: com.bytedance.ies.ugc.aweme.evil.widget.EvilImageWidget$initWidget$6
            @Override // X.InterfaceC1868530ycC
            public final void LIZ(NodeHolder holder, Function0<Unit> function) throws JSONException, IllegalAccessException, NoSuchFieldException, Resources.NotFoundException, SecurityException, IllegalArgumentException {
                Intrinsics.checkNotNullParameter(holder, "holder");
                Intrinsics.checkNotNullParameter(function, "function");
                EvilImageWidget evilImageWidget = this.LIZ;
                ALambdaS921S0100000_37 aLambdaS921S0100000_37 = new ALambdaS921S0100000_37(function, (Function0<Unit>) 217);
                evilImageWidget.getClass();
                View viewLJIL = holder.LJIL();
                if (viewLJIL instanceof EvilImageView) {
                    aLambdaS921S0100000_37.invoke(viewLJIL);
                }
            }
        });
        LJII("onLoadFailed", new InterfaceC1868530ycC() { // from class: com.bytedance.ies.ugc.aweme.evil.widget.EvilImageWidget$initWidget$7
            @Override // X.InterfaceC1868530ycC
            public final void LIZ(NodeHolder holder, Function0<Unit> function) throws JSONException, IllegalAccessException, NoSuchFieldException, Resources.NotFoundException, SecurityException, IllegalArgumentException {
                Intrinsics.checkNotNullParameter(holder, "holder");
                Intrinsics.checkNotNullParameter(function, "function");
                EvilImageWidget evilImageWidget = this.LIZ;
                ALambdaS921S0100000_37 aLambdaS921S0100000_37 = new ALambdaS921S0100000_37(function, (Function0<Unit>) 218);
                evilImageWidget.getClass();
                View viewLJIL = holder.LJIL();
                if (viewLJIL instanceof EvilImageView) {
                    aLambdaS921S0100000_37.invoke(viewLJIL);
                }
            }
        });
        LJII("onLoadSuccess", new InterfaceC1868530ycC() { // from class: com.bytedance.ies.ugc.aweme.evil.widget.EvilImageWidget$initWidget$8
            @Override // X.InterfaceC1868530ycC
            public final void LIZ(NodeHolder holder, Function0<Unit> function) throws JSONException, IllegalAccessException, NoSuchFieldException, Resources.NotFoundException, SecurityException, IllegalArgumentException {
                Intrinsics.checkNotNullParameter(holder, "holder");
                Intrinsics.checkNotNullParameter(function, "function");
                EvilImageWidget evilImageWidget = this.LIZ;
                ALambdaS921S0100000_37 aLambdaS921S0100000_37 = new ALambdaS921S0100000_37(function, (Function0<Unit>) 219);
                evilImageWidget.getClass();
                View viewLJIL = holder.LJIL();
                if (viewLJIL instanceof EvilImageView) {
                    aLambdaS921S0100000_37.invoke(viewLJIL);
                }
            }
        });
    }

    @Override // X.AbstractC1868520ycB
    public final NodeHolder LIZ(final Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new AbstractC1870930yg4(context, this) { // from class: X.0yjf
            public final EvilImageView LJIIJ;

            @Override // com.bytedance.ies.ugc.aweme.evil.view.holder.NodeHolder
            public final View LJIL() {
                return this.LJIIJ;
            }

            @CallFromDsl(methodName = "play")
            public final void play() {
                AnimatedDrawable2 animatedDrawable2 = this.LJIIJ.e;
                if (animatedDrawable2 != null) {
                    animatedDrawable2.start();
                }
            }

            @CallFromDsl(methodName = "stop")
            public final void stop() {
                AnimatedDrawable2 animatedDrawable2 = this.LJIIJ.e;
                if (animatedDrawable2 != null) {
                    animatedDrawable2.stop();
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(context, this);
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(this, "widget");
                this.LJIIJ = new EvilImageView(context);
            }
        };
    }
}
