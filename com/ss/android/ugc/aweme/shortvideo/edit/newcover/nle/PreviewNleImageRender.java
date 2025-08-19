package com.ss.android.ugc.aweme.shortvideo.edit.newcover.nle;

import X.AbstractC1371610lgi;
import X.AbstractC1371620lgj;
import X.AbstractC714320RtL;
import X.C0U1B;
import X.C0U1U;
import X.C1371280lgB;
import X.C1371550lgc;
import X.C1371560lgd;
import X.C1371570lge;
import X.C1371580lgf;
import X.C1371670lgo;
import X.C1371680lgp;
import X.C1384460m1R;
import X.C1GHZ;
import X.C1GVY;
import X.C1GVZ;
import X.C1H2L;
import X.C1H2M;
import X.C1IGD;
import X.C1IGE;
import X.C1IGS;
import X.C1IGT;
import X.C1IGW;
import X.C1IGX;
import X.C1IGY;
import X.C1IGZ;
import X.C2018407oh;
import X.C2268221DjV;
import X.C758310Ti6;
import X.C765500Tth;
import X.C765610Tts;
import X.C765800TuB;
import X.C769620U0v;
import X.C770860U5p;
import X.InterfaceC1371250lg8;
import X.InterfaceC766050Tua;
import X.InterfaceC769530U0m;
import android.content.Context;
import android.graphics.Bitmap;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import android.view.Surface;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import androidx.core.view.MotionEventCompat;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.nleimage.jni.ImageLayer;
import com.bytedance.ies.nleimage.jni.Layer;
import com.bytedance.ies.nleimage.jni.LayerVector;
import com.bytedance.ies.nleimage.jni.NLEImage;
import com.bytedance.ies.nleimage.jni.NLEImageRender;
import com.bytedance.ies.nleimage.jni.NLEImageSwigJNI;
import com.bytedance.ies.nleimage.jni.RedrawCallback;
import com.bytedance.ies.nleimage.jni.Resource;
import com.bytedance.ies.nleimage.jni.ResourceType;
import com.bytedance.ies.nleimage.jni.ResourceVector;
import com.bytedance.ies.nleimage.jni.TextLayer;
import com.bytedance.ies.nleimage.jni.TextTemplateLayer;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.setting.CoverSaveAsyncExperiment;
import com.ss.android.ugc.aweme.setting.CoverToolsExperienceOpt;
import com.ss.android.ugc.aweme.setting.EnableCoverEditImageMove;
import com.ss.android.ugc.aweme.shortvideo.edit.newcover.nle.PreviewNleImageRender;
import com.ss.android.ugc.aweme.shortvideo.edit.newcover.revert.QuantityType;
import com.ss.android.ugc.aweme.shortvideo.edit.newcover.utils.NewCoverEditResUtils;
import com.ss.android.ugc.aweme.shortvideo.edit.newcover.utils.NewCoverMob;
import com.ss.android.ugc.aweme.shortvideo.newcover.NewCoverLayerMobParams;
import com.ss.android.ugc.aweme.shortvideo.newcover.NleCoverEditExportModel;
import com.ss.android.ugc.aweme.tools.imagetemplate.CreativeImageTemplateService;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadHandlerThreadV2;
import com.ss.android.ugc.tools.CukaieManifest;
import com.ss.android.ugc.tools.utils.FileUtils;
import com.ss.ugc.aweme.creative.CoverClipParams;
import com.ss.ugc.aweme.creative.NewCoverMobParams;
import com.ss.ugc.aweme.creative.NleCoverEditDraftModel;
import com.ss.ugc.aweme.creative.NleDraftMobLayer;
import com.xiaomi.push.BuildConfig;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Triple;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.io.CloseableKt;
import kotlin.io.FilesKt__FileReadWriteKt;
import kotlin.io.TextStreamsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS144S1100000_19;
import kotlin.jvm.internal.ALambdaS492S0200000_19;
import kotlin.jvm.internal.ALambdaS523S0200000_51;
import kotlin.jvm.internal.ALambdaS883S0100000_52;
import kotlin.jvm.internal.ALambdaS903S0100000_19;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CompletableJob;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.JobKt__JobKt;

/* loaded from: classes49.dex */
public final class PreviewNleImageRender implements SurfaceHolder.Callback2, InterfaceC769530U0m {
    public static boolean y;
    public AsyncContext _async_context;
    public final C769620U0v a;
    public final Lazy b;
    public final PreviewNleResourceManager c;
    public boolean d;
    public boolean e;
    public ImageLayer f;
    public String g;
    public final RenderHandler h;
    public final C765800TuB i;
    public boolean j;
    public final CompletableJob k;
    public final CoroutineScope l;

    /* renamed from: m, reason: collision with root package name */
    public volatile boolean f12452m;
    public volatile boolean n;
    public NLEImage o;
    public Surface p;
    public final C1IGS q;
    public final CopyOnWriteArrayList<C1H2L> r;
    public final C1IGT s;

    /* renamed from: t, reason: collision with root package name */
    public final List<C1IGZ> f12453t;
    public final C1GHZ u;
    public final C1GVY v;
    public InterfaceC1371250lg8 w;
    public Function1<? super Boolean, Unit> x;

    @Override // android.view.SurfaceHolder.Callback
    public final void surfaceChanged(SurfaceHolder holder, int i, int i2, int i3) {
        Intrinsics.checkNotNullParameter(holder, "holder");
    }

    @Override // X.InterfaceC769530U0m
    public final C0U1U LJIJI() {
        return this.q;
    }

    public final class RenderHandler extends TransmitHandler {
        public static final /* synthetic */ int z = 0;
        public C1GVZ r;
        public C1IGW s;

        /* renamed from: t, reason: collision with root package name */
        public NleCoverEditDraftModel f12454t;
        public C1IGW u;
        public NleCoverEditDraftModel v;
        public RedrawCallback w;
        public final C1H2M x;
        public final /* synthetic */ PreviewNleImageRender y;

        @Override // android.os.Handler
        public final void handleMessage(Message message) {
            try {
                StackCarrier.replay(message);
                LJIIJ(message);
            } finally {
                StackCarrier.restore();
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public final void LJIIJ(Message msg) {
            C765800TuB c765800TuB;
            String str;
            NLEImageRender nLEImageRenderLJIJJLI;
            String str2;
            String strLIZLLL;
            List<String> arrayList;
            List<String> arrayList2;
            List<String> arrayList3;
            int iIsDragCover;
            int iValueOf;
            Set<String> recommendTextList;
            String strLIZ;
            Set<String> setLIZJ;
            boolean z2;
            NLEImage nLEImage;
            boolean z3;
            NLEImage nLEImage2;
            Intrinsics.checkNotNullParameter(msg, "msg");
            int i = msg.what;
            if ((i == 1 || i == 5 || i == 6 || i == 11) && (c765800TuB = this.y.i) != null) {
                c765800TuB.LIZIZ = true;
            }
            str = "";
            boolean z4 = false;
            switch (i) {
                case 0:
                    PreviewNleImageRender previewNleImageRender = this.y;
                    Object obj = msg.obj;
                    Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.Triple<com.ss.android.ugc.aweme.shortvideo.edit.newcover.nle.PreviewNleImageRender.NlePreviewDataModel, kotlin.Boolean, kotlin.Boolean>");
                    Triple triple = (Triple) obj;
                    C1IGW c1igw = (C1IGW) triple.getFirst();
                    boolean zBooleanValue = ((Boolean) triple.getSecond()).booleanValue();
                    boolean zBooleanValue2 = ((Boolean) triple.getThird()).booleanValue();
                    if (CoverToolsExperienceOpt.INSTANCE.enable()) {
                        previewNleImageRender.e = true;
                    }
                    LJIILJJIL(c1igw, zBooleanValue, zBooleanValue2);
                    break;
                case 1:
                case 18:
                    final PreviewNleImageRender previewNleImageRender2 = this.y;
                    Object obj2 = msg.obj;
                    Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type kotlin.Pair<com.ss.android.ugc.aweme.shortvideo.edit.newcover.nle.PreviewNleImageRender.NleCoverTemplateModel, kotlin.collections.List<com.ss.android.ugc.aweme.shortvideo.edit.newcover.revert.LayerInfo>>");
                    Pair pair = (Pair) obj2;
                    C1GVZ c1gvz = (C1GVZ) pair.getFirst();
                    List list = (List) pair.getSecond();
                    Iterator<C1H2L> it = previewNleImageRender2.r.iterator();
                    while (it.hasNext()) {
                        it.next().LJ();
                    }
                    previewNleImageRender2.h.postDelayed(previewNleImageRender2.v, 5000L);
                    C1IGW c1igw2 = this.s;
                    NLEImage nLEImage3 = previewNleImageRender2.o;
                    if (CoverToolsExperienceOpt.INSTANCE.enable()) {
                        previewNleImageRender2.e = false;
                    }
                    if (c1igw2 != null && nLEImage3 != null) {
                        LJIILIIL(c1igw2, c1gvz, LJIIL(nLEImage3), new RedrawCallback() { // from class: X.1H2N
                            @Override // com.bytedance.ies.nleimage.jni.RedrawCallback
                            public final void onRedrawFinish(String str3) {
                                PreviewNleImageRender previewNleImageRender3 = previewNleImageRender2;
                                QmiHandler.removeCallbacks2(previewNleImageRender3.h, previewNleImageRender3.v);
                                previewNleImageRender2.v.run();
                            }
                        }, msg.what == 18, true);
                    }
                    C1GVZ c1gvz2 = this.r;
                    if (c1gvz2 != null && (nLEImage2 = c1gvz2.LIZ) != null) {
                        if (msg.what == 18) {
                            LayerVector layerVectorLJFF = nLEImage2.LJFF();
                            Intrinsics.checkNotNullExpressionValue(layerVectorLJFF, "getLayers(...)");
                            ArrayList arrayList4 = new ArrayList();
                            Iterator<Layer> it2 = layerVectorLJFF.iterator();
                            while (it2.hasNext()) {
                                Layer next = it2.next();
                                Layer layer = next;
                                Iterator it3 = list.iterator();
                                while (true) {
                                    if (it3.hasNext()) {
                                        Object next2 = it3.next();
                                        if (Intrinsics.areEqual(((C1IGX) next2).LIZIZ.LIZJ(), layer.LIZJ())) {
                                            if (next2 != null) {
                                                arrayList4.add(next);
                                            }
                                        }
                                    }
                                }
                            }
                            Iterator it4 = arrayList4.iterator();
                            while (it4.hasNext()) {
                                String strLIZJ = ((Layer) it4.next()).LIZJ();
                                Intrinsics.checkNotNullExpressionValue(strLIZJ, "getId(...)");
                                LJIILLIIL(strLIZJ, false);
                            }
                            previewNleImageRender2.s.LIZ();
                            Iterator it5 = list.iterator();
                            while (it5.hasNext()) {
                                previewNleImageRender2.h.LJIIZILJ(16, TuplesKt.to(it5.next(), Boolean.FALSE));
                            }
                            RenderHandler renderHandler = this.y.h;
                            renderHandler.sendMessage(Message.obtain(renderHandler, 3));
                            break;
                        } else {
                            C1IGT c1igt = previewNleImageRender2.s;
                            String str3 = c1gvz2.LIZIZ;
                            str = str3 != null ? str3 : "";
                            c1igt.getClass();
                            c1igt.LIZ();
                            LayerVector layerVectorLJFF2 = nLEImage2.LJFF();
                            Intrinsics.checkNotNullExpressionValue(layerVectorLJFF2, "getLayers(...)");
                            ArrayList arrayList5 = new ArrayList();
                            Iterator<Layer> it6 = layerVectorLJFF2.iterator();
                            while (it6.hasNext()) {
                                Layer next3 = it6.next();
                                if (!c1igt.LIZLLL.containsKey(next3.LIZJ())) {
                                    arrayList5.add(next3);
                                }
                            }
                            Iterator it7 = arrayList5.iterator();
                            while (it7.hasNext()) {
                                Layer layer2 = (Layer) it7.next();
                                c1igt.LJ.put(layer2.LIZJ(), layer2);
                                Intrinsics.checkNotNull(layer2);
                                if (Intrinsics.areEqual(layer2.LJIIIIZZ(), "sticker")) {
                                    AbstractC1371610lgi abstractC1371610lgiLJIIJ = C1384460m1R.LJIIJ(layer2);
                                    Intrinsics.checkNotNull(abstractC1371610lgiLJIIJ, "null cannot be cast to non-null type com.ss.android.ugc.aweme.shortvideo.edit.newcover.nle.model.NleStickerLayer");
                                    C1371680lgp c1371680lgp = (C1371680lgp) abstractC1371610lgiLJIIJ;
                                    c1371680lgp.LJII = str;
                                    c1igt.LJFF.put(layer2.LIZJ(), c1371680lgp);
                                    c1igt.LIZIZ.LJ(str);
                                } else if (C1384460m1R.LIZLLL(layer2) || C1384460m1R.LJFF(layer2)) {
                                    AbstractC1371610lgi abstractC1371610lgiLJIIJ2 = C1384460m1R.LJIIJ(layer2);
                                    Intrinsics.checkNotNull(abstractC1371610lgiLJIIJ2, "null cannot be cast to non-null type com.ss.android.ugc.aweme.shortvideo.edit.newcover.nle.model.NleAbsTextLayer");
                                    AbstractC714320RtL abstractC714320RtL = (AbstractC714320RtL) abstractC1371610lgiLJIIJ2;
                                    abstractC714320RtL.LJII = "cover_template";
                                    abstractC714320RtL.LJIIIIZZ = str;
                                    abstractC714320RtL.LJIIJ = "cover_template";
                                    c1igt.LJFF.put(layer2.LIZJ(), abstractC1371610lgiLJIIJ2);
                                    c1igt.LIZIZ.LJFF(C770860U5p.LIZ(layer2), str);
                                } else if (EnableCoverEditImageMove.INSTANCE.isAllowed() && C1384460m1R.LIZ(layer2)) {
                                    c1igt.LJFF.put(layer2.LIZJ(), C1384460m1R.LJIIJ(layer2));
                                }
                            }
                            break;
                        }
                    }
                    break;
                case 3:
                    LJIILL(this.x);
                    break;
                case 4:
                    PreviewNleImageRender previewNleImageRender3 = this.y;
                    Object obj3 = msg.obj;
                    CoverClipParams coverClipParams = obj3 instanceof CoverClipParams ? (CoverClipParams) obj3 : null;
                    if (CoverToolsExperienceOpt.INSTANCE.enable()) {
                        previewNleImageRender3.e = true;
                        C1IGW c1igw3 = this.s;
                        LJIILJJIL(c1igw3 != null ? C1IGW.LIZ(c1igw3, coverClipParams, coverClipParams != null ? coverClipParams.getPreviewCoverOriginPath() : null, 26) : null, true, true);
                        break;
                    } else {
                        C1IGW c1igw4 = this.s;
                        LJIILJJIL(c1igw4 != null ? C1IGW.LIZ(c1igw4, null, coverClipParams != null ? coverClipParams.getDraftClipImageFilePath() : null, 27) : null, true, true);
                        break;
                    }
                case 5:
                case 15:
                    Object obj4 = msg.obj;
                    Intrinsics.checkNotNull(obj4, "null cannot be cast to non-null type kotlin.Pair<com.ss.android.ugc.aweme.shortvideo.edit.newcover.nle.model.NleBaseLayer, kotlin.Boolean>");
                    Pair pair2 = (Pair) obj4;
                    AbstractC1371610lgi abstractC1371610lgi = (AbstractC1371610lgi) pair2.getFirst();
                    boolean zBooleanValue3 = ((Boolean) pair2.getSecond()).booleanValue();
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("message_nle_add_or_update_layer ");
                    sb.append(abstractC1371610lgi);
                    sb.append(",selected=");
                    sb.append(zBooleanValue3);
                    StringBuilderCache.release(sb);
                    PreviewNleImageRender previewNleImageRender4 = this.y;
                    NLEImage nLEImage4 = previewNleImageRender4.o;
                    if (nLEImage4 == null) {
                        previewNleImageRender4.LJJ(1004, "增加或者更新layer失败，nleImage is null");
                        break;
                    } else {
                        z3 = msg.what == 15;
                        Layer layerLIZLLL = nLEImage4.LIZLLL(abstractC1371610lgi.LIZ);
                        AbstractC1371620lgj abstractC1371620lgjLIZ = abstractC1371610lgi.LIZ();
                        if (Intrinsics.areEqual(abstractC1371620lgjLIZ, C1371570lge.LIZIZ)) {
                            Intrinsics.checkNotNull(abstractC1371610lgi, "null cannot be cast to non-null type com.ss.android.ugc.aweme.shortvideo.edit.newcover.nle.model.NleTextLayer");
                            C1371560lgd c1371560lgd = (C1371560lgd) abstractC1371610lgi;
                            if (layerLIZLLL == null) {
                                Intrinsics.checkNotNullParameter(c1371560lgd, "<this>");
                                TextLayer textLayer = new TextLayer(NLEImageSwigJNI.new_TextLayer(c1371560lgd.LIZ, c1371560lgd.LJIIL));
                                NLEImageSwigJNI.TextLayer_setFontSize(textLayer.LIZJ, textLayer, c1371560lgd.LJIILIIL);
                                NLEImageSwigJNI.TextLayer_setForegroundColor(textLayer.LIZJ, textLayer, c1371560lgd.LJIILJJIL.LIZ);
                                NLEImageSwigJNI.TextLayer_setBackgroundColor(textLayer.LIZJ, textLayer, c1371560lgd.LJIILJJIL.LIZIZ);
                                NLEImageSwigJNI.TextLayer_setAlignType(textLayer.LIZJ, textLayer, c1371560lgd.LJIILJJIL.LJFF);
                                NLEImageSwigJNI.TextLayer_setOutline(textLayer.LIZJ, textLayer, c1371560lgd.LJIILJJIL.LIZJ);
                                NLEImageSwigJNI.TextLayer_setOutlineWidth(textLayer.LIZJ, textLayer, c1371560lgd.LJIILJJIL.LJ);
                                NLEImageSwigJNI.TextLayer_setOutlineColor(textLayer.LIZJ, textLayer, c1371560lgd.LJIILJJIL.LIZLLL);
                                Resource resource = c1371560lgd.LJIILJJIL.LJII;
                                NLEImageSwigJNI.TextLayer_setFont(textLayer.LIZJ, textLayer, Resource.LIZ(resource), resource);
                                Resource resource2 = c1371560lgd.LJIILJJIL.LJI;
                                NLEImageSwigJNI.TextLayer_setStyleFont(textLayer.LIZJ, textLayer, Resource.LIZ(resource2), resource2);
                                C1384460m1R.LJII(textLayer, c1371560lgd);
                                LJII(textLayer, abstractC1371610lgi, false, z3);
                            } else if (C1384460m1R.LIZLLL(layerLIZLLL)) {
                                TextLayer textLayerLJIILIIL = TextLayer.LJIILIIL(layerLIZLLL);
                                if (textLayerLJIILIIL != null) {
                                    Intrinsics.checkNotNullParameter(c1371560lgd, "<this>");
                                    NLEImageSwigJNI.TextLayer_setText(textLayerLJIILIIL.LIZJ, textLayerLJIILIIL, c1371560lgd.LJIIL);
                                    NLEImageSwigJNI.TextLayer_setFontSize(textLayerLJIILIIL.LIZJ, textLayerLJIILIIL, c1371560lgd.LJIILIIL);
                                    NLEImageSwigJNI.TextLayer_setForegroundColor(textLayerLJIILIIL.LIZJ, textLayerLJIILIIL, c1371560lgd.LJIILJJIL.LIZ);
                                    NLEImageSwigJNI.TextLayer_setBackgroundColor(textLayerLJIILIIL.LIZJ, textLayerLJIILIIL, c1371560lgd.LJIILJJIL.LIZIZ);
                                    NLEImageSwigJNI.TextLayer_setAlignType(textLayerLJIILIIL.LIZJ, textLayerLJIILIIL, c1371560lgd.LJIILJJIL.LJFF);
                                    NLEImageSwigJNI.TextLayer_setOutline(textLayerLJIILIIL.LIZJ, textLayerLJIILIIL, c1371560lgd.LJIILJJIL.LIZJ);
                                    NLEImageSwigJNI.TextLayer_setOutlineWidth(textLayerLJIILIIL.LIZJ, textLayerLJIILIIL, c1371560lgd.LJIILJJIL.LJ);
                                    NLEImageSwigJNI.TextLayer_setOutlineColor(textLayerLJIILIIL.LIZJ, textLayerLJIILIIL, c1371560lgd.LJIILJJIL.LIZLLL);
                                    Resource resource3 = c1371560lgd.LJIILJJIL.LJII;
                                    NLEImageSwigJNI.TextLayer_setFont(textLayerLJIILIIL.LIZJ, textLayerLJIILIIL, Resource.LIZ(resource3), resource3);
                                    Resource resource4 = c1371560lgd.LJIILJJIL.LJI;
                                    NLEImageSwigJNI.TextLayer_setStyleFont(textLayerLJIILIIL.LIZJ, textLayerLJIILIIL, Resource.LIZ(resource4), resource4);
                                    LJIJI(layerLIZLLL, abstractC1371610lgi);
                                }
                            } else {
                                PreviewNleImageRender previewNleImageRender5 = this.y;
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append("layerid(");
                                sb2.append(abstractC1371610lgi.LIZ);
                                sb2.append(") is not textLayer , is ");
                                sb2.append(layerLIZLLL.LJIIIIZZ());
                                previewNleImageRender5.LJJ(1004, StringBuilderCache.release(sb2));
                            }
                        } else if (Intrinsics.areEqual(abstractC1371620lgjLIZ, C1371580lgf.LIZIZ)) {
                            Intrinsics.checkNotNull(abstractC1371610lgi, "null cannot be cast to non-null type com.ss.android.ugc.aweme.shortvideo.edit.newcover.nle.model.NleTextTemplateLayer");
                            C1371550lgc c1371550lgc = (C1371550lgc) abstractC1371610lgi;
                            if (layerLIZLLL == null) {
                                LJIIIIZZ(c1371550lgc, z3);
                            } else if (C1384460m1R.LJFF(layerLIZLLL)) {
                                TextTemplateLayer textTemplateLayerLJIILIIL = TextTemplateLayer.LJIILIIL(layerLIZLLL);
                                Intrinsics.checkNotNull(textTemplateLayerLJIILIIL);
                                C1384460m1R.LJIIIZ(c1371550lgc, textTemplateLayerLJIILIIL);
                                LJIJI(layerLIZLLL, abstractC1371610lgi);
                            } else {
                                PreviewNleImageRender previewNleImageRender6 = this.y;
                                StringBuilder sb3 = StringBuilderCache.get();
                                sb3.append("layerid(");
                                sb3.append(abstractC1371610lgi.LIZ);
                                sb3.append(") is not textLayer , is ");
                                sb3.append(layerLIZLLL.LJIIIIZZ());
                                previewNleImageRender6.LJJ(1004, StringBuilderCache.release(sb3));
                            }
                        } else {
                            PreviewNleImageRender previewNleImageRender7 = this.y;
                            StringBuilder sb4 = StringBuilderCache.get();
                            sb4.append("增加或者更新layer失败，baseLayer type = ");
                            sb4.append(abstractC1371610lgi.LIZ());
                            sb4.append(" is not support");
                            previewNleImageRender7.LJJ(1004, StringBuilderCache.release(sb4));
                        }
                        if (zBooleanValue3) {
                            previewNleImageRender4.s.LJ(nLEImage4, abstractC1371610lgi.LIZ);
                            break;
                        }
                    }
                    break;
                case 6:
                case 14:
                    PreviewNleImageRender previewNleImageRender8 = this.y;
                    Object obj5 = msg.obj;
                    Intrinsics.checkNotNull(obj5, "null cannot be cast to non-null type kotlin.String");
                    String layerID = (String) obj5;
                    NLEImage nLEImage5 = previewNleImageRender8.o;
                    int iNLEImage_getLayerIndexInGroup = nLEImage5 != null ? NLEImageSwigJNI.NLEImage_getLayerIndexInGroup(nLEImage5.LIZ, nLEImage5, layerID) : 0;
                    if (LJIILLIIL(layerID, true)) {
                        C1IGT c1igt2 = previewNleImageRender8.s;
                        z3 = msg.what == 14;
                        c1igt2.getClass();
                        Intrinsics.checkNotNullParameter(layerID, "layerID");
                        AbstractC1371610lgi abstractC1371610lgi2 = (AbstractC1371610lgi) ((LinkedHashMap) c1igt2.LIZLLL).get(layerID);
                        if (abstractC1371610lgi2 == null) {
                            abstractC1371610lgi2 = c1igt2.LJFF.get(layerID);
                        }
                        Layer layer3 = (Layer) ((LinkedHashMap) c1igt2.LIZJ).get(layerID);
                        if (layer3 == null) {
                            layer3 = c1igt2.LJ.get(layerID);
                        }
                        boolean zContainsKey = c1igt2.LJ.containsKey(layerID);
                        c1igt2.LIZJ.remove(layerID);
                        c1igt2.LIZLLL.remove(layerID);
                        c1igt2.LJFF.remove(layerID);
                        c1igt2.LJ.remove(layerID);
                        AbstractC1371610lgi abstractC1371610lgi3 = c1igt2.LJI;
                        if (Intrinsics.areEqual(abstractC1371610lgi3 != null ? abstractC1371610lgi3.LIZ : null, layerID)) {
                            c1igt2.LJI = null;
                        }
                        Iterator it8 = ((ArrayList) c1igt2.LIZ.f12453t).iterator();
                        while (it8.hasNext()) {
                            ((C1IGZ) it8.next()).LJJJI(layerID);
                        }
                        if (!z3 && abstractC1371610lgi2 != null && layer3 != null) {
                            c1igt2.LIZ.LJIILLIIL(new C1IGY(QuantityType.DELETE, new C1IGX(abstractC1371610lgi2, layer3, zContainsKey, iNLEImage_getLayerIndexInGroup)));
                            break;
                        }
                    }
                    break;
                case 7:
                    Object obj6 = msg.obj;
                    Intrinsics.checkNotNull(obj6, "null cannot be cast to non-null type kotlin.String");
                    String str4 = (String) obj6;
                    PreviewNleImageRender previewNleImageRender9 = this.y;
                    NLEImage nLEImage6 = previewNleImageRender9.o;
                    if (nLEImage6 == null) {
                        previewNleImageRender9.LJJ(1004, "增加或者更新layer失败，nleImage is null");
                        break;
                    } else {
                        NLEImageSwigJNI.NLEImage_moveLayerOnTop(nLEImage6.LIZ, nLEImage6, str4);
                        LJIILL(this.x);
                        break;
                    }
                case 9:
                case MotionEventCompat.AXIS_GAS /* 22 */:
                    PreviewNleImageRender previewNleImageRender10 = this.y;
                    Object obj7 = msg.obj;
                    Intrinsics.checkNotNull(obj7, "null cannot be cast to non-null type kotlin.Pair<kotlin.String, com.ss.android.ugc.aweme.shortvideo.edit.newcover.nle.IPreviewNleImageRender.NleImageRenderExportCallback>");
                    Pair pair3 = (Pair) obj7;
                    String str5 = (String) pair3.getFirst();
                    InterfaceC766050Tua interfaceC766050Tua = (InterfaceC766050Tua) pair3.getSecond();
                    NLEImage nLEImage7 = previewNleImageRender10.o;
                    if (!previewNleImageRender10.LJIL() || nLEImage7 == null) {
                        interfaceC766050Tua.onFail(1006, "nleImage is not active");
                        break;
                    } else if (!C2018407oh.LIZIZ(NLEImageSwigJNI.NLEImage_exportImage(nLEImage7.LIZ, nLEImage7, str5), null)) {
                        interfaceC766050Tua.onFail(1007, "exportImage fail ");
                        break;
                    } else {
                        Context context = C765500Tth.LIZIZ();
                        C765800TuB c765800TuB2 = previewNleImageRender10.i;
                        if (c765800TuB2 == null || (str2 = c765800TuB2.LIZ) == null) {
                            str2 = ProfileManager.VERSION;
                        }
                        Intrinsics.checkNotNullParameter(context, "context");
                        File file = new File(NewCoverEditResUtils.LJFF(str2), "nleimage_save.json");
                        FileUtils.LJII(file.getAbsolutePath(), true);
                        String absolutePath = file.getAbsolutePath();
                        Intrinsics.checkNotNullExpressionValue(absolutePath, "getAbsolutePath(...)");
                        String content = NLEImageSwigJNI.NLEImage_save(nLEImage7.LIZ, nLEImage7);
                        try {
                            Intrinsics.checkNotNull(content);
                            Intrinsics.checkNotNullParameter(content, "content");
                            FilesKt__FileReadWriteKt.writeText$default(new File(absolutePath), content, null, 2, null);
                            NleCoverEditExportModel nleCoverEditExportModel = new NleCoverEditExportModel(str5);
                            NleCoverEditDraftModel nleCoverEditDraftModel = new NleCoverEditDraftModel(null, null, null, null, null, null, null, new ArrayList(), new ArrayList(), false, null, null);
                            nleCoverEditDraftModel.setDraftFilePath(absolutePath);
                            nleCoverEditDraftModel.setEditCoverPath(str5);
                            C1IGW c1igw5 = this.s;
                            if (c1igw5 != null) {
                                if (c1igw5.LIZIZ != null) {
                                    if (CoverSaveAsyncExperiment.INSTANCE.enable()) {
                                        CoroutineScope coroutineScope = this.y.l;
                                        Bitmap bitmap = c1igw5.LIZIZ;
                                        Intrinsics.checkNotNull(bitmap);
                                        String str6 = c1igw5.LIZJ;
                                        if (str6 == null) {
                                            str6 = "";
                                        }
                                        NewCoverEditResUtils.LJIIIZ(coroutineScope, bitmap, str6, null);
                                    } else {
                                        Bitmap bitmap2 = c1igw5.LIZIZ;
                                        Intrinsics.checkNotNull(bitmap2);
                                        String str7 = c1igw5.LIZJ;
                                        if (str7 == null) {
                                            str7 = "";
                                        }
                                        NewCoverEditResUtils.LJIIIIZZ(bitmap2, str7, null);
                                    }
                                }
                                nleCoverEditDraftModel.setCoverClipParams(new CoverClipParams(0L, false, null, 0, 0, 0, null, 0, 0, new ArrayList(), new ArrayList()));
                                CoverClipParams coverClipParams2 = nleCoverEditDraftModel.getCoverClipParams();
                                if (coverClipParams2 != null) {
                                    coverClipParams2.setDraftClipImageFilePath(c1igw5.LIZJ);
                                }
                                CoverClipParams coverClipParams3 = nleCoverEditDraftModel.getCoverClipParams();
                                if (coverClipParams3 != null) {
                                    coverClipParams3.setDraftCoverWidth(c1igw5.LIZLLL);
                                }
                                CoverClipParams coverClipParams4 = nleCoverEditDraftModel.getCoverClipParams();
                                if (coverClipParams4 != null) {
                                    coverClipParams4.setDraftCoverHeight(c1igw5.LIZIZ());
                                }
                            }
                            C1GVZ c1gvz3 = this.r;
                            if (c1gvz3 != null) {
                                nleCoverEditDraftModel.setDraftCoverTemplateFilePath(c1gvz3.LIZJ);
                                nleCoverEditDraftModel.setDraftCoverTemplateResFilePath(c1gvz3.LIZLLL);
                                nleCoverEditDraftModel.setDraftCoverTemplateId(c1gvz3.LIZIZ);
                            }
                            nleCoverEditExportModel.setNleCoverEditDraftModel(nleCoverEditDraftModel);
                            ArrayList arrayList6 = new ArrayList();
                            ArrayList arrayList7 = new ArrayList();
                            NleCoverEditDraftModel nleCoverEditDraftModel2 = nleCoverEditExportModel.getNleCoverEditDraftModel();
                            if (nleCoverEditDraftModel2 != null) {
                                nleCoverEditDraftModel2.setDraftNleMobLayers(arrayList6);
                            }
                            NleCoverEditDraftModel nleCoverEditDraftModel3 = nleCoverEditExportModel.getNleCoverEditDraftModel();
                            if (nleCoverEditDraftModel3 != null) {
                                nleCoverEditDraftModel3.setTextStickerReview(arrayList7);
                            }
                            NewCoverLayerMobParams newCoverLayerMobParams = new NewCoverLayerMobParams();
                            C1IGT c1igt3 = previewNleImageRender10.s;
                            c1igt3.getClass();
                            ArrayList arrayList8 = new ArrayList();
                            arrayList8.addAll(((LinkedHashMap) c1igt3.LIZLLL).values());
                            Collection<AbstractC1371610lgi> collectionValues = c1igt3.LJFF.values();
                            Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
                            arrayList8.addAll(collectionValues);
                            Iterator it9 = arrayList8.iterator();
                            int i2 = 0;
                            while (it9.hasNext()) {
                                AbstractC1371610lgi abstractC1371610lgi4 = (AbstractC1371610lgi) it9.next();
                                if (C1384460m1R.LJ(abstractC1371610lgi4) && (abstractC1371610lgi4 instanceof C1371560lgd)) {
                                    List<String> fontName = newCoverLayerMobParams.getFontName();
                                    C1371560lgd c1371560lgd2 = (C1371560lgd) abstractC1371610lgi4;
                                    String str8 = c1371560lgd2.LJIILJJIL.LJIIIIZZ;
                                    if (str8 == null) {
                                        str8 = "";
                                    }
                                    fontName.add(str8);
                                    List<String> fontID = newCoverLayerMobParams.getFontID();
                                    String str9 = c1371560lgd2.LJIILJJIL.LJIIIZ;
                                    if (str9 == null) {
                                        str9 = "";
                                    }
                                    fontID.add(str9);
                                    newCoverLayerMobParams.getTextColor().add(NewCoverMob.Companion.LIZIZ(c1371560lgd2.LJIILJJIL.LIZ));
                                    newCoverLayerMobParams.getCoverTitleID().add(c1371560lgd2.LJIIJ);
                                    if (Intrinsics.areEqual(c1371560lgd2.LJII, "recommend")) {
                                        z2 = true;
                                        newCoverLayerMobParams.setRecTitleBefore(true);
                                    } else {
                                        z2 = true;
                                    }
                                    if (!Intrinsics.areEqual(c1371560lgd2.LJII, "cover_template")) {
                                        newCoverLayerMobParams.setNewText(z2);
                                        newCoverLayerMobParams.getTextContent().add(c1371560lgd2.LIZLLL());
                                        i2++;
                                    }
                                    newCoverLayerMobParams.setText(z2);
                                    NleDraftMobLayer nleDraftMobLayer = new NleDraftMobLayer(null, null, null, null, null, null, null, null);
                                    nleDraftMobLayer.setLayerId(abstractC1371610lgi4.LIZ);
                                    nleDraftMobLayer.setLayerType("text");
                                    nleDraftMobLayer.setFontId(c1371560lgd2.LJIILJJIL.LJIIIZ);
                                    nleDraftMobLayer.setFontName(c1371560lgd2.LJIILJJIL.LJIIIIZZ);
                                    nleDraftMobLayer.setTitleId(c1371560lgd2.LJIIJ);
                                    nleDraftMobLayer.setTitleSource(c1371560lgd2.LJII);
                                    nleDraftMobLayer.setCoverTemplateId(c1371560lgd2.LJIIIIZZ);
                                    arrayList6.add(nleDraftMobLayer);
                                    String str10 = c1371560lgd2.LJIIL;
                                    if (str10 == null) {
                                        str10 = "";
                                    }
                                    arrayList7.add(str10);
                                } else if (C1384460m1R.LIZJ(abstractC1371610lgi4) && (abstractC1371610lgi4 instanceof C1371680lgp)) {
                                    newCoverLayerMobParams.setSticker(true);
                                    NleDraftMobLayer nleDraftMobLayer2 = new NleDraftMobLayer(null, null, null, null, null, null, null, null);
                                    nleDraftMobLayer2.setLayerId(abstractC1371610lgi4.LIZ);
                                    nleDraftMobLayer2.setLayerType("sticker");
                                    nleDraftMobLayer2.setCoverTemplateId(((C1371680lgp) abstractC1371610lgi4).LJII);
                                    arrayList6.add(nleDraftMobLayer2);
                                } else if (C1384460m1R.LJI(abstractC1371610lgi4) && (abstractC1371610lgi4 instanceof C1371550lgc)) {
                                    NleDraftMobLayer nleDraftMobLayer3 = new NleDraftMobLayer(null, null, null, null, null, null, null, null);
                                    C1371550lgc c1371550lgc2 = (C1371550lgc) abstractC1371610lgi4;
                                    C1371280lgB c1371280lgB = (C1371280lgB) CollectionsKt___CollectionsKt.getOrNull(c1371550lgc2.LJIILIIL, 0);
                                    if (c1371280lgB != null) {
                                        List<String> fontName2 = newCoverLayerMobParams.getFontName();
                                        String str11 = c1371280lgB.LJIIIIZZ;
                                        if (str11 == null) {
                                            str11 = "";
                                        }
                                        fontName2.add(str11);
                                        List<String> fontID2 = newCoverLayerMobParams.getFontID();
                                        String str12 = c1371280lgB.LJIIIZ;
                                        if (str12 == null) {
                                            str12 = "";
                                        }
                                        fontID2.add(str12);
                                        newCoverLayerMobParams.getTextColor().add(NewCoverMob.Companion.LIZIZ(c1371280lgB.LIZ));
                                        nleDraftMobLayer3.setFontId(c1371280lgB.LJIIIZ);
                                        nleDraftMobLayer3.setFontName(c1371280lgB.LJIIIIZZ);
                                    }
                                    newCoverLayerMobParams.getCoverTitleID().add(c1371550lgc2.LJIIJ);
                                    if (Intrinsics.areEqual(c1371550lgc2.LJII, "text_template") || Intrinsics.areEqual(c1371550lgc2.LJII, "recommend")) {
                                        newCoverLayerMobParams.setTextTemplate(true);
                                        List<String> textTemplateID = newCoverLayerMobParams.getTextTemplateID();
                                        String str13 = c1371550lgc2.LJIIIZ;
                                        Intrinsics.checkNotNull(str13);
                                        textTemplateID.add(str13);
                                        newCoverLayerMobParams.getTextTemplateContent().add(c1371550lgc2.LIZLLL());
                                    } else if (!Intrinsics.areEqual(c1371550lgc2.LJII, "cover_template")) {
                                        newCoverLayerMobParams.setNewText(true);
                                        newCoverLayerMobParams.getTextContent().add(c1371550lgc2.LIZLLL());
                                        i2++;
                                    }
                                    nleDraftMobLayer3.setLayerId(abstractC1371610lgi4.LIZ);
                                    nleDraftMobLayer3.setLayerType("text_style");
                                    nleDraftMobLayer3.setTitleId(c1371550lgc2.LJIIJ);
                                    nleDraftMobLayer3.setTitleSource(c1371550lgc2.LJII);
                                    nleDraftMobLayer3.setTextTemplateid(c1371550lgc2.LJIIIZ);
                                    nleDraftMobLayer3.setCoverTemplateId(c1371550lgc2.LJIIIIZZ);
                                    arrayList6.add(nleDraftMobLayer3);
                                    arrayList7.add(c1371550lgc2.LIZLLL());
                                } else if (EnableCoverEditImageMove.INSTANCE.isAllowed() && C1384460m1R.LIZIZ(abstractC1371610lgi4) && (abstractC1371610lgi4 instanceof C1371670lgo)) {
                                    NleDraftMobLayer nleDraftMobLayer4 = new NleDraftMobLayer(null, null, null, null, null, null, null, null);
                                    nleDraftMobLayer4.setLayerId(abstractC1371610lgi4.LIZ);
                                    nleDraftMobLayer4.setLayerType("image");
                                    arrayList6.add(nleDraftMobLayer4);
                                }
                            }
                            newCoverLayerMobParams.setTextNum(i2);
                            C765800TuB c765800TuB3 = previewNleImageRender10.i;
                            newCoverLayerMobParams.setPicAdjust(c765800TuB3 != null ? c765800TuB3.LJFF() : false);
                            C765800TuB c765800TuB4 = previewNleImageRender10.i;
                            newCoverLayerMobParams.setRecommendPic(c765800TuB4 != null ? c765800TuB4.LJI() : false);
                            C765800TuB c765800TuB5 = previewNleImageRender10.i;
                            if (c765800TuB5 == null || (strLIZLLL = c765800TuB5.LIZLLL()) == null) {
                                strLIZLLL = "";
                            }
                            newCoverLayerMobParams.setVideoCoverSource(strLIZLLL);
                            C765800TuB c765800TuB6 = previewNleImageRender10.i;
                            newCoverLayerMobParams.setRecommendText(c765800TuB6 != null ? c765800TuB6.LJII() : 0);
                            C765800TuB c765800TuB7 = previewNleImageRender10.i;
                            newCoverLayerMobParams.setDragCover(c765800TuB7 != null ? c765800TuB7.LJ() : 0);
                            C765800TuB c765800TuB8 = previewNleImageRender10.i;
                            if (c765800TuB8 != null && (setLIZJ = c765800TuB8.LIZJ()) != null) {
                                newCoverLayerMobParams.setRecommendTextList(setLIZJ);
                            }
                            C1GVZ c1gvz4 = this.r;
                            if (c1gvz4 != null) {
                                newCoverLayerMobParams.setCoverTemplate(true);
                                String strLIZ2 = c1gvz4.LIZ();
                                if (strLIZ2 == null) {
                                    strLIZ2 = "";
                                }
                                newCoverLayerMobParams.setCoverTemplateID(strLIZ2);
                                String strLIZJ2 = previewNleImageRender10.a.LIZ().LIZJ();
                                if (strLIZJ2 == null) {
                                    strLIZJ2 = "";
                                }
                                newCoverLayerMobParams.setCoverTabName(strLIZJ2);
                            }
                            C1IGW c1igw6 = this.s;
                            if (c1igw6 != null) {
                                newCoverLayerMobParams.setCoverWidth(c1igw6.LIZJ());
                                newCoverLayerMobParams.setCoverHeight(c1igw6.LIZIZ());
                                newCoverLayerMobParams.setCoverWhratio(newCoverLayerMobParams.getCoverWidth() / newCoverLayerMobParams.getCoverHeight());
                            }
                            nleCoverEditExportModel.setNewCoverLayerMobParams(newCoverLayerMobParams);
                            NleCoverEditDraftModel nleCoverEditDraftModel4 = nleCoverEditExportModel.getNleCoverEditDraftModel();
                            if (nleCoverEditDraftModel4 != null) {
                                NewCoverMobParams newCoverMobParams = new NewCoverMobParams(false, false, false, false, null, null, null, null, null, new ArrayList(), null, null, new ArrayList(), new ArrayList(), null, new ArrayList(), null);
                                NewCoverLayerMobParams newCoverLayerMobParams2 = nleCoverEditExportModel.getNewCoverLayerMobParams();
                                newCoverMobParams.setText(newCoverLayerMobParams2 != null ? newCoverLayerMobParams2.isText() : false);
                                NewCoverLayerMobParams newCoverLayerMobParams3 = nleCoverEditExportModel.getNewCoverLayerMobParams();
                                newCoverMobParams.setNewText(newCoverLayerMobParams3 != null ? Boolean.valueOf(newCoverLayerMobParams3.isNewText()) : null);
                                NewCoverLayerMobParams newCoverLayerMobParams4 = nleCoverEditExportModel.getNewCoverLayerMobParams();
                                newCoverMobParams.setTextNum(newCoverLayerMobParams4 != null ? Integer.valueOf(newCoverLayerMobParams4.getTextNum()) : null);
                                NewCoverLayerMobParams newCoverLayerMobParams5 = nleCoverEditExportModel.getNewCoverLayerMobParams();
                                if (newCoverLayerMobParams5 == null || (arrayList = newCoverLayerMobParams5.getTextContent()) == null) {
                                    arrayList = new ArrayList<>();
                                }
                                newCoverMobParams.setTextContent(arrayList);
                                NewCoverLayerMobParams newCoverLayerMobParams6 = nleCoverEditExportModel.getNewCoverLayerMobParams();
                                newCoverMobParams.setTextTemplate(newCoverLayerMobParams6 != null ? newCoverLayerMobParams6.isTextTemplate() : false);
                                NewCoverLayerMobParams newCoverLayerMobParams7 = nleCoverEditExportModel.getNewCoverLayerMobParams();
                                if (newCoverLayerMobParams7 == null || (arrayList2 = newCoverLayerMobParams7.getTextTemplateID()) == null) {
                                    arrayList2 = new ArrayList<>();
                                }
                                newCoverMobParams.setTextTemplateId(arrayList2);
                                NewCoverLayerMobParams newCoverLayerMobParams8 = nleCoverEditExportModel.getNewCoverLayerMobParams();
                                if (newCoverLayerMobParams8 == null || (arrayList3 = newCoverLayerMobParams8.getTextTemplateContent()) == null) {
                                    arrayList3 = new ArrayList<>();
                                }
                                newCoverMobParams.setTextTemplateContent(arrayList3);
                                NewCoverLayerMobParams newCoverLayerMobParams9 = nleCoverEditExportModel.getNewCoverLayerMobParams();
                                newCoverMobParams.setCoverTemplate(newCoverLayerMobParams9 != null ? newCoverLayerMobParams9.isCoverTemplate() : false);
                                NewCoverLayerMobParams newCoverLayerMobParams10 = nleCoverEditExportModel.getNewCoverLayerMobParams();
                                newCoverMobParams.setCoverTemplateId(newCoverLayerMobParams10 != null ? newCoverLayerMobParams10.getCoverTemplateID() : null);
                                NewCoverLayerMobParams newCoverLayerMobParams11 = nleCoverEditExportModel.getNewCoverLayerMobParams();
                                newCoverMobParams.setCoverTabName(newCoverLayerMobParams11 != null ? newCoverLayerMobParams11.getCoverTabName() : null);
                                C765800TuB c765800TuB9 = previewNleImageRender10.i;
                                newCoverMobParams.setPicAdjust(c765800TuB9 != null ? c765800TuB9.LJFF() : false);
                                C765800TuB c765800TuB10 = previewNleImageRender10.i;
                                if (c765800TuB10 != null && (strLIZ = c765800TuB10.LIZ()) != null) {
                                    str = strLIZ;
                                }
                                newCoverMobParams.setCoverTimestamp(str);
                                C765800TuB c765800TuB11 = previewNleImageRender10.i;
                                newCoverMobParams.setRecommendCoverIndex(Integer.valueOf(c765800TuB11 != null ? c765800TuB11.LIZIZ() : -1));
                                NewCoverLayerMobParams newCoverLayerMobParams12 = nleCoverEditExportModel.getNewCoverLayerMobParams();
                                if (newCoverLayerMobParams12 != null) {
                                    iValueOf = Integer.valueOf(newCoverLayerMobParams12.isRecommendText());
                                    iIsDragCover = 0;
                                } else {
                                    iIsDragCover = 0;
                                    iValueOf = 0;
                                }
                                newCoverMobParams.setRecommendText(iValueOf);
                                NewCoverLayerMobParams newCoverLayerMobParams13 = nleCoverEditExportModel.getNewCoverLayerMobParams();
                                if (newCoverLayerMobParams13 != null) {
                                    iIsDragCover = newCoverLayerMobParams13.isDragCover();
                                }
                                newCoverMobParams.setDragCover(Integer.valueOf(iIsDragCover));
                                NewCoverLayerMobParams newCoverLayerMobParams14 = nleCoverEditExportModel.getNewCoverLayerMobParams();
                                if (newCoverLayerMobParams14 != null && (recommendTextList = newCoverLayerMobParams14.getRecommendTextList()) != null) {
                                    for (Object obj8 : recommendTextList) {
                                        if (newCoverMobParams.getRecommendTextContent().size() < 3 && !newCoverMobParams.getRecommendTextContent().contains(obj8)) {
                                            newCoverMobParams.getRecommendTextContent().add(obj8);
                                        }
                                    }
                                }
                                nleCoverEditDraftModel4.setNewCoverMobParams(newCoverMobParams);
                            }
                            interfaceC766050Tua.LIZ(nleCoverEditExportModel);
                            break;
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.edi.new4.nl.pre16", "com_ss_android_ugc_aweme_shortvideo_edit_newcover_nle_PreviewNleImageRender$RenderHandler_fork_by_async_handleMessage", "java/lang/Exception", ProfileManager.VERSION);
                            String message = e.getMessage();
                            if (message == null) {
                                message = "write file fail";
                            }
                            interfaceC766050Tua.onFail(1008, message);
                            return;
                        }
                    }
                    break;
                case 10:
                    if (this.v == null) {
                        PreviewNleImageRender previewNleImageRender11 = this.y;
                        previewNleImageRender11.h.postDelayed(previewNleImageRender11.v, 5000L);
                        Object obj9 = msg.obj;
                        Intrinsics.checkNotNull(obj9, "null cannot be cast to non-null type kotlin.Pair<com.ss.ugc.aweme.creative.NleCoverEditDraftModel, com.ss.android.ugc.aweme.shortvideo.edit.newcover.nle.PreviewNleImageRender.NlePreviewDataModel?>");
                        Pair pair4 = (Pair) obj9;
                        NleCoverEditDraftModel nleCoverEditDraftModel5 = (NleCoverEditDraftModel) pair4.getFirst();
                        C1IGW c1igw7 = (C1IGW) pair4.getSecond();
                        this.v = nleCoverEditDraftModel5;
                        this.f12454t = nleCoverEditDraftModel5;
                        this.u = c1igw7;
                        if (CoverToolsExperienceOpt.INSTANCE.enable()) {
                            this.y.e = true;
                        }
                        LJIIJJI();
                        break;
                    }
                    break;
                case 11:
                    PreviewNleImageRender previewNleImageRender12 = this.y;
                    if (this.s != null && previewNleImageRender12.o != null && this.r != null) {
                        if (CoverToolsExperienceOpt.INSTANCE.enable()) {
                            previewNleImageRender12.e = false;
                        }
                        LJIILJJIL(this.s, false, true);
                        previewNleImageRender12.s.LIZ();
                        break;
                    }
                    break;
                case 12:
                    Object obj10 = msg.obj;
                    Intrinsics.checkNotNull(obj10, "null cannot be cast to non-null type kotlin.Triple<android.view.Surface, kotlin.Int, kotlin.Int>");
                    Triple triple2 = (Triple) obj10;
                    Surface surface = (Surface) triple2.getFirst();
                    int iIntValue = ((Number) triple2.getSecond()).intValue();
                    int iIntValue2 = ((Number) triple2.getThird()).intValue();
                    StringBuilder sb5 = StringBuilderCache.get();
                    sb5.append("message_nle_attach_surface (");
                    sb5.append(iIntValue);
                    sb5.append(',');
                    sb5.append(iIntValue2);
                    sb5.append(") currentSurface=");
                    sb5.append(this.y.p);
                    sb5.append(",newSurface =");
                    sb5.append(surface);
                    C765610Tts.LIZ("PreviewNLEImageRender", StringBuilderCache.release(sb5));
                    PreviewNleImageRender previewNleImageRender13 = this.y;
                    if (previewNleImageRender13.p != null && (nLEImageRenderLJIJJLI = previewNleImageRender13.LJIJJLI()) != null) {
                        NLEImageSwigJNI.NLEImageRender_detachNativeSurface(nLEImageRenderLJIJJLI.LIZ, nLEImageRenderLJIJJLI, this.y.p);
                    }
                    NLEImageRender nLEImageRenderLJIJJLI2 = this.y.LJIJJLI();
                    if (nLEImageRenderLJIJJLI2 != null) {
                        NLEImageSwigJNI.NLEImageRender_attachNativeSurface(nLEImageRenderLJIJJLI2.LIZ, nLEImageRenderLJIJJLI2, surface);
                    }
                    RenderHandler renderHandler2 = this.y.h.y.h;
                    renderHandler2.sendMessage(Message.obtain(renderHandler2, 3));
                    PreviewNleImageRender previewNleImageRender14 = this.y;
                    previewNleImageRender14.j = true;
                    previewNleImageRender14.f12452m = true;
                    PreviewNleImageRender previewNleImageRender15 = this.y;
                    previewNleImageRender15.p = surface;
                    previewNleImageRender15.getClass();
                    break;
                case 13:
                    C765610Tts.LIZ("PreviewNLEImageRender", "message_nle_detach_surface");
                    PreviewNleImageRender previewNleImageRender16 = this.y;
                    if (!previewNleImageRender16.d && previewNleImageRender16.f12452m) {
                        Object obj11 = msg.obj;
                        Intrinsics.checkNotNull(obj11, "null cannot be cast to non-null type android.view.Surface");
                        NLEImageRender nLEImageRenderLJIJJLI3 = this.y.LJIJJLI();
                        if (nLEImageRenderLJIJJLI3 != null) {
                            NLEImageSwigJNI.NLEImageRender_detachNativeSurface(nLEImageRenderLJIJJLI3.LIZ, nLEImageRenderLJIJJLI3, obj11);
                        }
                        PreviewNleImageRender previewNleImageRender17 = this.y;
                        previewNleImageRender17.p = null;
                        previewNleImageRender17.f12452m = false;
                        break;
                    }
                    break;
                case 16:
                    PreviewNleImageRender previewNleImageRender18 = this.y;
                    Object obj12 = msg.obj;
                    Intrinsics.checkNotNull(obj12, "null cannot be cast to non-null type kotlin.Pair<com.ss.android.ugc.aweme.shortvideo.edit.newcover.revert.LayerInfo, kotlin.Boolean>");
                    Pair pair5 = (Pair) obj12;
                    C1IGX c1igx = (C1IGX) pair5.getFirst();
                    boolean zBooleanValue4 = ((Boolean) pair5.getSecond()).booleanValue();
                    int i3 = c1igx.LIZLLL;
                    if (i3 != -1) {
                        NLEImage nLEImage8 = previewNleImageRender18.o;
                        if (i3 < (nLEImage8 != null ? nLEImage8.LJFF().size() : 0)) {
                            z4 = true;
                        }
                    }
                    LJII(c1igx.LIZIZ, c1igx.LIZ, c1igx.LIZJ, true);
                    if (z4) {
                        if (c1igx.LIZJ) {
                            C1GVZ c1gvz5 = this.r;
                            if (c1gvz5 != null && (nLEImage = c1gvz5.LIZ) != null) {
                                NLEImageSwigJNI.NLEImage_moveLayerTo(nLEImage.LIZ, nLEImage, c1igx.LIZ.LIZ, "", c1igx.LIZLLL);
                            }
                        } else {
                            String str14 = c1igx.LIZ.LIZ;
                            int i4 = c1igx.LIZLLL;
                            NLEImage nLEImage9 = this.y.o;
                            if (nLEImage9 != null) {
                                NLEImageSwigJNI.NLEImage_moveLayerTo(nLEImage9.LIZ, nLEImage9, str14, "", i4);
                            }
                        }
                    }
                    if (zBooleanValue4) {
                        RenderHandler renderHandler3 = this.y.h;
                        renderHandler3.sendMessage(Message.obtain(renderHandler3, 3));
                        break;
                    }
                    break;
                case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                    Object obj13 = msg.obj;
                    Intrinsics.checkNotNull(obj13, "null cannot be cast to non-null type com.ss.android.ugc.aweme.shortvideo.edit.newcover.revert.ModifyRecord");
                    this.y.LJIILLIIL((C0U1B) obj13);
                    break;
                case 19:
                    Object obj14 = msg.obj;
                    Intrinsics.checkNotNull(obj14, "null cannot be cast to non-null type com.ss.android.ugc.aweme.shortvideo.edit.newcover.nle.model.NleBaseLayer");
                    AbstractC1371610lgi abstractC1371610lgi5 = (AbstractC1371610lgi) obj14;
                    if (abstractC1371610lgi5.LIZ() instanceof C1371580lgf) {
                        LJIILLIIL(abstractC1371610lgi5.LIZ, false);
                        Intrinsics.checkNotNull(abstractC1371610lgi5, "null cannot be cast to non-null type com.ss.android.ugc.aweme.shortvideo.edit.newcover.nle.model.NleTextTemplateLayer");
                        LJIIIIZZ((C1371550lgc) abstractC1371610lgi5, true);
                        break;
                    }
                    break;
                case 21:
                    Object obj15 = msg.obj;
                    Intrinsics.checkNotNull(obj15, "null cannot be cast to non-null type kotlin.String");
                    String str15 = (String) obj15;
                    C1IGW c1igw8 = this.s;
                    this.s = c1igw8 != null ? C1IGW.LIZ(c1igw8, null, str15, 27) : null;
                    break;
            }
        }

        public final boolean LJIIJJI() {
            boolean z2;
            C1GVZ c1gvz;
            Layer layerLIZLLL;
            C1371280lgB c1371280lgB;
            CoverClipParams coverClipParams;
            String draftClipImageFilePath;
            int draftCoverWidth;
            int draftCoverHeight;
            String strLIZJ;
            NleCoverEditDraftModel nleCoverEditDraftModel = this.f12454t;
            if (nleCoverEditDraftModel == null) {
                return false;
            }
            PreviewNleImageRender previewNleImageRender = this.y;
            Iterator<C1H2L> it = previewNleImageRender.r.iterator();
            while (it.hasNext()) {
                it.next().LJFF();
            }
            if (!C758310Ti6.LIZ(nleCoverEditDraftModel)) {
                this.f12454t = null;
                Iterator<C1H2L> it2 = previewNleImageRender.r.iterator();
                while (it2.hasNext()) {
                    it2.next().LIZLLL(false, nleCoverEditDraftModel);
                }
                return false;
            }
            String draftCoverTemplateId = nleCoverEditDraftModel.getDraftCoverTemplateId();
            if (draftCoverTemplateId != null && draftCoverTemplateId.length() != 0) {
                C2268221DjV.LIZ().LJJIJIIJI();
                CreativeImageTemplateService creativeImageTemplateService = CreativeImageTemplateService.LIZ;
                Intrinsics.checkNotNull(draftCoverTemplateId);
                creativeImageTemplateService.LIZJ(draftCoverTemplateId);
            }
            PreviewNleResourceManager previewNleResourceManager = previewNleImageRender.c;
            if (previewNleResourceManager != null) {
                previewNleResourceManager.LIZJ = nleCoverEditDraftModel.getDraftCoverTemplateFilePath();
            }
            C765610Tts.LIZ("PreviewNLEImageRender", "consumeNleDraftIfNeed begin");
            String draftFilePath = nleCoverEditDraftModel.getDraftFilePath();
            String str = "";
            if (draftFilePath == null) {
                draftFilePath = "";
            }
            NLEImage nleImage = NLEImage.LJIILIIL(FilesKt__FileReadWriteKt.readText$default(new File(draftFilePath), null, 1, null));
            C1IGW c1igw = this.u;
            if (nleImage != null && C2018407oh.LIZIZ(nleImage.LIZ(previewNleImageRender.LJIJJLI()), null)) {
                if (c1igw != null) {
                    ImageLayer imageLayerLJI = nleImage.LJI();
                    if (imageLayerLJI == null || (strLIZJ = imageLayerLJI.LIZJ()) == null) {
                        strLIZJ = "";
                    }
                    previewNleImageRender.g = strLIZJ;
                    if (imageLayerLJI != null) {
                        String str2 = c1igw.LIZJ;
                        if (str2 != null) {
                            str = str2;
                        }
                        NLEImageSwigJNI.ImageLayer_setPath(imageLayerLJI.LIZJ, imageLayerLJI, str);
                    }
                    if (CoverToolsExperienceOpt.INSTANCE.enable()) {
                        previewNleImageRender.LJJI(nleImage, c1igw);
                    }
                    if (imageLayerLJI != null) {
                        LJIJ(imageLayerLJI);
                    }
                }
                previewNleImageRender.o = nleImage;
                this.w = null;
                LJIILL(this.x);
                z2 = true;
                if (c1igw == null) {
                    if (CoverToolsExperienceOpt.INSTANCE.enable()) {
                        coverClipParams = nleCoverEditDraftModel.getCoverClipParams();
                    } else {
                        coverClipParams = null;
                    }
                    CoverClipParams coverClipParams2 = nleCoverEditDraftModel.getCoverClipParams();
                    if (coverClipParams2 != null) {
                        draftClipImageFilePath = coverClipParams2.getDraftClipImageFilePath();
                    } else {
                        draftClipImageFilePath = null;
                    }
                    CoverClipParams coverClipParams3 = nleCoverEditDraftModel.getCoverClipParams();
                    if (coverClipParams3 != null) {
                        draftCoverWidth = coverClipParams3.getDraftCoverWidth();
                    } else {
                        draftCoverWidth = 0;
                    }
                    CoverClipParams coverClipParams4 = nleCoverEditDraftModel.getCoverClipParams();
                    if (coverClipParams4 != null) {
                        draftCoverHeight = coverClipParams4.getDraftCoverHeight();
                    } else {
                        draftCoverHeight = 0;
                    }
                    c1igw = new C1IGW(coverClipParams, null, draftClipImageFilePath, draftCoverWidth, draftCoverHeight);
                }
                this.s = c1igw;
                C1IGT c1igt = previewNleImageRender.s;
                Intrinsics.checkNotNull(nleImage);
                List<NleDraftMobLayer> nleDraftMobLayers = nleCoverEditDraftModel.getDraftNleMobLayers();
                c1igt.getClass();
                Intrinsics.checkNotNullParameter(nleImage, "nleImage");
                Intrinsics.checkNotNullParameter(nleDraftMobLayers, "nleDraftMobLayers");
                for (NleDraftMobLayer nleDraftMobLayer : nleDraftMobLayers) {
                    String layerId = nleDraftMobLayer.getLayerId();
                    if (layerId != null && (layerLIZLLL = nleImage.LIZLLL(layerId)) != null) {
                        AbstractC1371610lgi abstractC1371610lgiLJIIJ = C1384460m1R.LJIIJ(layerLIZLLL);
                        Intrinsics.checkNotNullParameter(abstractC1371610lgiLJIIJ, "<this>");
                        if (abstractC1371610lgiLJIIJ instanceof AbstractC714320RtL) {
                            AbstractC714320RtL abstractC714320RtL = (AbstractC714320RtL) abstractC1371610lgiLJIIJ;
                            abstractC714320RtL.LJIIIZ = nleDraftMobLayer.getTextTemplateid();
                            abstractC714320RtL.LJIIIIZZ = nleDraftMobLayer.getCoverTemplateId();
                            String titleSource = nleDraftMobLayer.getTitleSource();
                            if (titleSource == null) {
                                titleSource = "default";
                            }
                            abstractC714320RtL.LJII = titleSource;
                            String titleId = nleDraftMobLayer.getTitleId();
                            if (titleId == null) {
                                titleId = "default";
                            }
                            abstractC714320RtL.LJIIJ = titleId;
                            if (abstractC1371610lgiLJIIJ instanceof C1371560lgd) {
                                C1371560lgd c1371560lgd = (C1371560lgd) abstractC1371610lgiLJIIJ;
                                c1371560lgd.LJIILJJIL.LJIIIZ = nleDraftMobLayer.getFontId();
                                c1371560lgd.LJIILJJIL.LJIIIIZZ = nleDraftMobLayer.getFontName();
                            } else if ((abstractC1371610lgiLJIIJ instanceof C1371550lgc) && (c1371280lgB = (C1371280lgB) CollectionsKt___CollectionsKt.firstOrNull((List) ((C1371550lgc) abstractC1371610lgiLJIIJ).LJIILIIL)) != null) {
                                c1371280lgB.LJIIIZ = nleDraftMobLayer.getFontId();
                                c1371280lgB.LJIIIIZZ = nleDraftMobLayer.getFontName();
                            }
                        } else if (C1384460m1R.LIZJ(abstractC1371610lgiLJIIJ) && (abstractC1371610lgiLJIIJ instanceof C1371680lgp)) {
                            ((C1371680lgp) abstractC1371610lgiLJIIJ).LJII = nleDraftMobLayer.getCoverTemplateId();
                        }
                        if (Intrinsics.areEqual(nleDraftMobLayer.getTitleSource(), "cover_template")) {
                            c1igt.LJ.put(layerId, layerLIZLLL);
                            c1igt.LJFF.put(layerId, abstractC1371610lgiLJIIJ);
                        } else {
                            c1igt.LIZJ.put(layerId, layerLIZLLL);
                            c1igt.LIZLLL.put(layerId, abstractC1371610lgiLJIIJ);
                        }
                    }
                }
                String draftCoverTemplateId2 = nleCoverEditDraftModel.getDraftCoverTemplateId();
                if (draftCoverTemplateId2 != null && draftCoverTemplateId2.length() != 0) {
                    try {
                        BufferedReader bufferedReader = new BufferedReader(new FileReader(new File(nleCoverEditDraftModel.getDraftCoverTemplateFilePath(), "template.json")));
                        try {
                            String text = TextStreamsKt.readText(bufferedReader);
                            CloseableKt.closeFinally(bufferedReader, null);
                            c1gvz = new C1GVZ(NLEImage.LJIIJJI(text), nleCoverEditDraftModel.getDraftCoverTemplateId(), nleCoverEditDraftModel.getDraftCoverTemplateFilePath(), 8);
                        } finally {
                            th = th;
                        }
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sho.edi.new4.nl.pre16", "bunlcovtemmodfdr", "java/lang/Throwable", ProfileManager.VERSION);
                        Result.m1866constructorimpl(ResultKt.createFailure(th));
                    }
                    this.r = c1gvz;
                } else {
                    c1gvz = null;
                    this.r = c1gvz;
                }
            } else {
                z2 = false;
            }
            this.f12454t = null;
            C765610Tts.LIZ("PreviewNLEImageRender", "consumeNleDraftIfNeed end ");
            Iterator<C1H2L> it3 = previewNleImageRender.r.iterator();
            while (it3.hasNext()) {
                it3.next().LIZLLL(z2, nleCoverEditDraftModel);
            }
            return true;
        }

        public final void LJIIIZ(C1GVZ c1gvz) {
            NLEImage nLEImage;
            NLEImage nLEImage2 = this.y.o;
            if (nLEImage2 != null && (nLEImage = c1gvz.LIZ) != null && C2018407oh.LIZIZ(NLEImageSwigJNI.NLEImage_applyTemplateWithAutoFit(nLEImage2.LIZ, nLEImage2, nLEImage.LIZ, nLEImage), new ALambdaS523S0200000_51(this.y, c1gvz, 47))) {
                this.r = c1gvz;
            }
        }

        public final boolean LJIJ(Layer nativeLayer) {
            Intrinsics.checkNotNullParameter(nativeLayer, "nativeLayer");
            NLEImage nLEImage = this.y.o;
            if (nLEImage == null || !C2018407oh.LIZIZ(nLEImage.LJIILJJIL(nativeLayer), new ALambdaS492S0200000_19(this.y, nativeLayer, 117))) {
                return false;
            }
            return LJIILL(this.x);
        }

        public final List<Layer> LJIIL(NLEImage nLEImage) {
            try {
                List<String> listLIZJ = this.y.s.LIZJ();
                LayerVector layerVectorLJFF = nLEImage.LJFF();
                Intrinsics.checkNotNullExpressionValue(layerVectorLJFF, "getLayers(...)");
                ArrayList arrayList = new ArrayList();
                Iterator<Layer> it = layerVectorLJFF.iterator();
                while (it.hasNext()) {
                    Layer next = it.next();
                    if (listLIZJ.contains(next.LIZJ())) {
                        arrayList.add(next);
                    }
                }
                return CollectionsKt___CollectionsKt.toList(arrayList);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.edi.new4.nl.pre16", "locuman1tenllay4", "java/lang/Exception", ProfileManager.VERSION);
                return CollectionsKt__CollectionsKt.emptyList();
            }
        }

        public final boolean LJIILL(RedrawCallback redrawCallback) {
            Intrinsics.checkNotNullParameter(redrawCallback, "redrawCallback");
            PreviewNleImageRender previewNleImageRender = this.y;
            NLEImage nLEImage = previewNleImageRender.o;
            if (nLEImage != null && previewNleImageRender.f12452m) {
                if (!Intrinsics.areEqual(this.w, redrawCallback)) {
                    this.w = redrawCallback;
                    C2018407oh.LIZIZ(NLEImageSwigJNI.NLEImage_setRedrawCallback(nLEImage.LIZ, nLEImage, RedrawCallback.getCPtr(redrawCallback), redrawCallback, "redrawSync"), new ALambdaS523S0200000_51(this, this.y, 48));
                }
                return C2018407oh.LIZIZ(nLEImage.LJIIL(), new ALambdaS903S0100000_19(this.y, 649));
            }
            return false;
        }

        public final void LJIIZILJ(int i, Object obj) {
            sendMessage(Message.obtain(this, i, obj));
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Type inference failed for: r0v1, types: [X.1H2M] */
        public RenderHandler(final PreviewNleImageRender previewNleImageRender, Looper looper) {
            super(looper);
            Intrinsics.checkNotNullParameter(looper, "looper");
            this.y = previewNleImageRender;
            this.x = new RedrawCallback() { // from class: X.1H2M
                @Override // com.bytedance.ies.nleimage.jni.RedrawCallback
                public final void onRedrawFinish(String str) {
                    previewNleImageRender.n = true;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("onRedrawFinish ");
                    sb.append(str);
                    C765610Tts.LIZ("PreviewNLEImageRender", StringBuilderCache.release(sb));
                    Iterator<C1H2L> it = previewNleImageRender.r.iterator();
                    while (it.hasNext()) {
                        it.next().onRenderComplete();
                    }
                }
            };
        }

        @Override // com.ss.android.ugc.bytex.async.stack.TransmitHandler, com.bytedance.qmi.handler.base.QmiHandler, android.os.Handler
        public final boolean sendMessageAtTime(Message msg, long j) {
            Intrinsics.checkNotNullParameter(msg, "msg");
            if (this.y.d) {
                return true;
            }
            return super.sendMessageAtTime(msg, j);
        }

        public final boolean LJI(Layer layer, boolean z2) {
            NLEImage nLEImage = this.y.o;
            if (nLEImage == null || !C2018407oh.LIZIZ(NLEImageSwigJNI.NLEImage_addLayer__SWIG_0(nLEImage.LIZ, nLEImage, Layer.LIZIZ(layer), layer), new ALambdaS492S0200000_19(this.y, layer, 116))) {
                return false;
            }
            if (z2) {
                return LJIILL(this.x);
            }
            return true;
        }

        public final boolean LJIILLIIL(String str, boolean z2) {
            NLEImage nLEImage = this.y.o;
            if (nLEImage == null || !C2018407oh.LIZIZ(nLEImage.LIZIZ(str), new ALambdaS144S1100000_19(this.y, str, 28))) {
                return false;
            }
            if (z2) {
                return LJIILL(this.x);
            }
            return true;
        }

        public final void LJIJI(Layer nativeLayer, AbstractC1371610lgi nleBaseLayer) {
            Intrinsics.checkNotNullParameter(nativeLayer, "nativeLayer");
            Intrinsics.checkNotNullParameter(nleBaseLayer, "nleBaseLayer");
            if (LJIJ(nativeLayer)) {
                C1IGT c1igt = this.y.s;
                c1igt.getClass();
                if (c1igt.LIZJ.containsKey(nleBaseLayer.LIZ)) {
                    c1igt.LIZJ.put(nleBaseLayer.LIZ, nativeLayer);
                    c1igt.LIZLLL.put(nleBaseLayer.LIZ, nleBaseLayer);
                } else if (c1igt.LJ.containsKey(nleBaseLayer.LIZ)) {
                    c1igt.LJ.put(nleBaseLayer.LIZ, nativeLayer);
                    c1igt.LJFF.put(nleBaseLayer.LIZ, nleBaseLayer);
                }
                nleBaseLayer.LIZIZ = true;
                Iterator it = ((ArrayList) c1igt.LIZ.f12453t).iterator();
                while (it.hasNext()) {
                    ((C1IGZ) it.next()).LLJI(nleBaseLayer);
                }
            }
        }

        public final void LJIIIIZZ(C1371550lgc c1371550lgc, boolean z2) {
            C1IGD[] c1igdArrLIZ;
            Intrinsics.checkNotNullParameter(c1371550lgc, "<this>");
            Resource resource = new Resource();
            resource.LJI(ResourceType.kResourceTypeFile);
            if (!TextUtils.isEmpty(c1371550lgc.LJIILL)) {
                String str = c1371550lgc.LJIILL;
                String str2 = "";
                if (str == null) {
                    str = "";
                }
                resource.LJFF(str);
                String str3 = c1371550lgc.LJIILJJIL;
                if (str3 != null) {
                    str2 = str3;
                }
                resource.LJ(str2);
            }
            ResourceVector resourceVector = new ResourceVector();
            int iNLEImage_getLayerIndexInGroup = 0;
            if (!TextUtils.isEmpty(c1371550lgc.LJIILLIIL) && (c1igdArrLIZ = ((C1IGE) GsonProtectorUtils.fromJson(CukaieManifest.LJ(), c1371550lgc.LJIILLIIL, C1IGE.class)).LIZ()) != null) {
                for (C1IGD c1igd : c1igdArrLIZ) {
                    if (!TextUtils.isEmpty(c1igd.LIZ()) && !TextUtils.isEmpty(c1igd.LIZIZ())) {
                        Resource resource2 = new Resource();
                        resource2.LJI(ResourceType.kResourceTypeFile);
                        resource2.LJFF(c1igd.LIZ());
                        resource2.LJ(c1igd.LIZIZ());
                        resourceVector.LIZ(resource2);
                    }
                }
            }
            TextTemplateLayer textTemplateLayer = new TextTemplateLayer(c1371550lgc.LIZ, resource, resourceVector);
            C1384460m1R.LJII(textTemplateLayer, c1371550lgc);
            if (!LJI(textTemplateLayer, !z2)) {
                return;
            }
            C1371550lgc c1371550lgcLJIIJJI = C1384460m1R.LJIIJJI(textTemplateLayer);
            if (c1371550lgc.LJIIL.size() > 0) {
                List<String> list = c1371550lgcLJIIJJI.LJIIL;
                String str4 = c1371550lgc.LJIIL.get(0);
                Intrinsics.checkNotNullParameter(list, "<this>");
                if (list.size() > 0) {
                    list.add(0, str4);
                } else {
                    list.add(str4);
                }
                NLEImageSwigJNI.TextTemplateLayer_setText(textTemplateLayer.LIZJ, textTemplateLayer, 0, c1371550lgc.LJIIL.get(0));
                LJIJ(textTemplateLayer);
            } else {
                c1371550lgc.LJIIL.addAll(c1371550lgcLJIIJJI.LJIIL);
            }
            ((ArrayList) c1371550lgc.LJIILIIL).addAll(c1371550lgcLJIIJJI.LJIILIIL);
            NLEImage nLEImage = this.y.o;
            if (nLEImage != null) {
                iNLEImage_getLayerIndexInGroup = NLEImageSwigJNI.NLEImage_getLayerIndexInGroup(nLEImage.LIZ, nLEImage, c1371550lgc.LIZ);
            }
            this.y.s.LIZLLL(c1371550lgc, textTemplateLayer, iNLEImage_getLayerIndexInGroup, false, z2);
            Iterator<C1H2L> it = this.y.r.iterator();
            while (it.hasNext()) {
                if (it.next().LIZJ(c1371550lgc.LIZ)) {
                    C1384460m1R.LJIIIZ(c1371550lgc, textTemplateLayer);
                    LJIJ(textTemplateLayer);
                }
            }
        }

        /* JADX WARN: Removed duplicated region for block: B:53:0x00bd  */
        /* JADX WARN: Removed duplicated region for block: B:54:0x00bf  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final void LJIILJJIL(X.C1IGW r15, boolean r16, boolean r17) {
            /*
                Method dump skipped, instructions count: 259
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.shortvideo.edit.newcover.nle.PreviewNleImageRender.RenderHandler.LJIILJJIL(X.1IGW, boolean, boolean):void");
        }

        public final void LJII(Layer layer, AbstractC1371610lgi abstractC1371610lgi, boolean z2, boolean z3) {
            int iNLEImage_getLayerIndexInGroup;
            if (LJI(layer, !z3)) {
                NLEImage nLEImage = this.y.o;
                if (nLEImage != null) {
                    iNLEImage_getLayerIndexInGroup = NLEImageSwigJNI.NLEImage_getLayerIndexInGroup(nLEImage.LIZ, nLEImage, abstractC1371610lgi.LIZ);
                } else {
                    iNLEImage_getLayerIndexInGroup = 0;
                }
                this.y.s.LIZLLL(abstractC1371610lgi, layer, iNLEImage_getLayerIndexInGroup, z2, z3);
            }
        }

        /* JADX WARN: Removed duplicated region for block: B:23:0x005d  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final void LJIILIIL(X.C1IGW r12, X.C1GVZ r13, java.util.List<? extends com.bytedance.ies.nleimage.jni.Layer> r14, com.bytedance.ies.nleimage.jni.RedrawCallback r15, boolean r16, boolean r17) {
            /*
                Method dump skipped, instructions count: 496
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.shortvideo.edit.newcover.nle.PreviewNleImageRender.RenderHandler.LJIILIIL(X.1IGW, X.1GVZ, java.util.List, com.bytedance.ies.nleimage.jni.RedrawCallback, boolean, boolean):void");
        }
    }

    @Override // X.InterfaceC769530U0m
    public final void LJIIL() {
        C765800TuB c765800TuB = this.i;
        if (c765800TuB != null) {
            c765800TuB.LJIIIZ = 1;
        }
    }

    @Override // X.InterfaceC769530U0m
    public final boolean LJIJ() {
        return !this.u.LIZ.isEmpty();
    }

    @Override // X.InterfaceC769530U0m
    public final void LJIJJ() {
        this.h.LJIIZILJ(11, null);
    }

    public final NLEImageRender LJIJJLI() {
        return (NLEImageRender) this.b.getValue();
    }

    public final boolean LJIL() {
        if (this.f12452m && this.n && this.o != null) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC769530U0m
    public final void release() {
        this.h.post(new Runnable() { // from class: X.1IGV
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C765610Tts.LIZ("PreviewNLEImageRender", BuildConfig.BUILD_TYPE);
                PreviewNleImageRender previewNleImageRender = this.a;
                previewNleImageRender.d = true;
                NLEImage nLEImage = previewNleImageRender.o;
                if (nLEImage != null) {
                    NLEImageSwigJNI.NLEImage_detachRender(nLEImage.LIZ, nLEImage);
                    previewNleImageRender.o = null;
                }
                NLEImageRender nLEImageRenderLJIJJLI = this.a.LJIJJLI();
                if (nLEImageRenderLJIJJLI != null) {
                    NLEImageSwigJNI.NLEImageRender_destroy(nLEImageRenderLJIJJLI.LIZ, nLEImageRenderLJIJJLI);
                }
                QmiHandler.removeCallbacksAndMessages2(this.a.h, null);
                ThreadMethodProxy.quit(this.a.h.getLooper());
                CoroutineScopeKt.cancel$default(this.a.l, null, 1, null);
            }
        });
    }

    /* JADX WARN: Removed duplicated region for block: B:69:0x0180  */
    @Override // X.InterfaceC769530U0m
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIJ() {
        /*
            Method dump skipped, instructions count: 505
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.shortvideo.edit.newcover.nle.PreviewNleImageRender.LJIIJ():void");
    }

    @Override // X.InterfaceC769530U0m
    public final Map<String, Object> LJIIJJI() {
        String strLJFF;
        String strLJFF2;
        Pair[] pairArr = new Pair[2];
        C1IGT c1igt = this.s;
        c1igt.getClass();
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        Collection<AbstractC1371610lgi> collectionValues = c1igt.LJFF.values();
        Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
        ArrayList arrayList = new ArrayList();
        for (Object obj : collectionValues) {
            if (obj instanceof AbstractC714320RtL) {
                arrayList.add(obj);
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            String str = ((AbstractC714320RtL) it.next()).LJIIIIZZ;
            if (str != null) {
                linkedHashSet.add(str);
            }
        }
        pairArr[0] = TuplesKt.to("cover_template", linkedHashSet);
        C1IGT c1igt2 = this.s;
        c1igt2.getClass();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Collection collectionValues2 = ((LinkedHashMap) c1igt2.LIZLLL).values();
        ArrayList arrayList2 = new ArrayList();
        for (Object obj2 : collectionValues2) {
            if (obj2 instanceof C1371550lgc) {
                arrayList2.add(obj2);
            }
        }
        Iterator it2 = arrayList2.iterator();
        while (it2.hasNext()) {
            C1371550lgc c1371550lgc = (C1371550lgc) it2.next();
            C1371280lgB c1371280lgB = (C1371280lgB) CollectionsKt___CollectionsKt.getOrNull(c1371550lgc.LJIILIIL, 0);
            if (c1371280lgB != null) {
                HashMap map = new HashMap();
                int i = c1371280lgB.LIZIZ;
                String strLJFF3 = "00000000";
                if (i == 0) {
                    strLJFF = "00000000";
                } else {
                    strLJFF = C1IGT.LJFF(i);
                }
                map.put("background_color", strLJFF);
                int i2 = c1371280lgB.LIZ;
                if (i2 == 0) {
                    strLJFF2 = "00000000";
                } else {
                    strLJFF2 = C1IGT.LJFF(i2);
                }
                map.put("foreground_color", strLJFF2);
                map.put("outline", Boolean.valueOf(c1371280lgB.LIZJ));
                map.put("align_type", Integer.valueOf(c1371280lgB.LJFF));
                map.put("outline_width", Float.valueOf(c1371280lgB.LJ));
                int i3 = c1371280lgB.LIZLLL;
                if (i3 != 0) {
                    strLJFF3 = C1IGT.LJFF(i3);
                }
                map.put("outline_color", strLJFF3);
                String str2 = c1371550lgc.LJIILJJIL;
                if (str2 != null) {
                    linkedHashMap.put(str2, map);
                }
            }
        }
        pairArr[1] = TuplesKt.to("text_template", linkedHashMap);
        return MapsKt__MapsKt.mapOf(pairArr);
    }

    @Override // X.InterfaceC769530U0m
    public final void LIZLLL(Function1<? super Boolean, Unit> action) {
        Intrinsics.checkNotNullParameter(action, "action");
        this.x = action;
    }

    @Override // X.InterfaceC769530U0m
    public final void LJII(InterfaceC1371250lg8 listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.w = listener;
    }

    @Override // X.InterfaceC769530U0m
    public final void LIZ(SurfaceView surfaceView) {
        Intrinsics.checkNotNullParameter(surfaceView, "surfaceView");
        SurfaceHolder holder = surfaceView.getHolder();
        CallbackContextCarrier.captureAndSet(this);
        holder.addCallback(this);
    }

    @Override // X.InterfaceC769530U0m
    public final void LJIIIZ(String path) {
        Intrinsics.checkNotNullParameter(path, "path");
        this.h.LJIIZILJ(21, path);
    }

    @Override // android.view.SurfaceHolder.Callback2
    public final void surfaceRedrawNeeded(SurfaceHolder holder) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        C765610Tts.LIZ("PreviewNLEImageRender", "surfaceRedrawNeeded");
    }

    @Override // X.InterfaceC769530U0m
    public final void LJFF(C1H2L previewNleCallback) {
        Intrinsics.checkNotNullParameter(previewNleCallback, "previewNleCallback");
        if (!this.r.contains(previewNleCallback)) {
            this.r.add(previewNleCallback);
        }
    }

    @Override // X.InterfaceC769530U0m
    public final void LJIIZILJ(C1H2L previewNLECallback) {
        Intrinsics.checkNotNullParameter(previewNLECallback, "previewNLECallback");
        if (this.r.contains(previewNLECallback)) {
            this.r.remove(previewNLECallback);
        }
    }

    @Override // android.view.SurfaceHolder.Callback
    public final void surfaceDestroyed(SurfaceHolder holder) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        this.h.LJIIZILJ(13, holder.getSurface());
    }

    @Override // X.InterfaceC769530U0m
    public final void LJIILIIL(SurfaceView surfaceView) {
        Intrinsics.checkNotNullParameter(surfaceView, "surfaceView");
        if (this.p != null) {
            NLEImageRender nLEImageRenderLJIJJLI = LJIJJLI();
            if (nLEImageRenderLJIJJLI != null) {
                NLEImageSwigJNI.NLEImageRender_detachNativeSurface(nLEImageRenderLJIJJLI.LIZ, nLEImageRenderLJIJJLI, this.p);
            }
            this.p = null;
        }
        surfaceView.getHolder().removeCallback(this);
    }

    @Override // X.InterfaceC769530U0m
    public final void LJIILLIIL(C0U1B record) {
        Intrinsics.checkNotNullParameter(record, "record");
        C1GHZ c1ghz = this.u;
        c1ghz.getClass();
        c1ghz.LIZ.addFirst(record);
        Function1<? super Boolean, Unit> function1 = this.x;
        if (function1 != null) {
            function1.invoke(Boolean.valueOf(!this.u.LIZ.isEmpty()));
        }
    }

    @Override // android.view.SurfaceHolder.Callback
    public final void surfaceCreated(SurfaceHolder holder) {
        boolean zReplay = CallbackContextCarrier.replay(this._async_context);
        try {
            Intrinsics.checkNotNullParameter(holder, "holder");
            this.h.LJIIZILJ(12, new Triple(holder.getSurface(), 0, 0));
        } finally {
            CallbackContextCarrier.restore(zReplay);
        }
    }

    public PreviewNleImageRender(C769620U0v previewNleImageRenderConfig) {
        Intrinsics.checkNotNullParameter(previewNleImageRenderConfig, "previewNleImageRenderConfig");
        this.a = previewNleImageRenderConfig;
        this.b = LazyKt__LazyJVMKt.lazy(new ALambdaS883S0100000_52(this, 182));
        this.c = previewNleImageRenderConfig.LIZ;
        this.g = "";
        this.i = previewNleImageRenderConfig.LIZLLL;
        CompletableJob completableJobJob$default = JobKt__JobKt.Job$default((Job) null, 1, (Object) null);
        this.k = completableJobJob$default;
        this.l = CoroutineScopeKt.CoroutineScope(Dispatchers.getMain().plus(completableJobJob$default));
        PthreadHandlerThreadV2 pthreadHandlerThreadV2 = new PthreadHandlerThreadV2("nle-render");
        ThreadMethodProxy.start(pthreadHandlerThreadV2);
        Looper looper = pthreadHandlerThreadV2.getLooper();
        Intrinsics.checkNotNullExpressionValue(looper, "getLooper(...)");
        RenderHandler renderHandler = new RenderHandler(this, looper);
        QmiHandler.setName2(renderHandler, "PreviewNleImageRender_<init>_renderHandler");
        this.h = renderHandler;
        this.q = new C1IGS(this);
        this.r = new CopyOnWriteArrayList<>();
        this.s = new C1IGT(this, previewNleImageRenderConfig.LJ);
        this.f12453t = new ArrayList();
        this.u = new C1GHZ();
        this.v = new C1GVY(this);
    }

    @Override // X.InterfaceC769530U0m
    public final void LJIILL(String coverPath, InterfaceC766050Tua nleImageRenderExportCallback) {
        Intrinsics.checkNotNullParameter(coverPath, "coverPath");
        Intrinsics.checkNotNullParameter(nleImageRenderExportCallback, "nleImageRenderExportCallback");
        this.h.LJIIZILJ(9, TuplesKt.to(coverPath, nleImageRenderExportCallback));
    }

    public final void LJJ(int i, String str) {
        Iterator<C1H2L> it = this.r.iterator();
        while (it.hasNext()) {
            it.next().LIZ(i, str, null);
        }
    }

    @Override // X.InterfaceC769530U0m
    public final void LIZJ(CoverClipParams coverClipParams, NleCoverEditDraftModel nleCoverEditDraftModel) {
        Intrinsics.checkNotNullParameter(coverClipParams, "coverClipParams");
        Intrinsics.checkNotNullParameter(nleCoverEditDraftModel, "nleCoverEditDraftModel");
        String previewCoverOriginPath = coverClipParams.getPreviewCoverOriginPath();
        if (previewCoverOriginPath == null) {
            previewCoverOriginPath = "";
        }
        this.h.LJIIZILJ(10, TuplesKt.to(nleCoverEditDraftModel, new C1IGW(coverClipParams, null, previewCoverOriginPath, coverClipParams.getDraftCoverWidth(), coverClipParams.getDraftCoverHeight(), 2)));
    }

    /* JADX WARN: Removed duplicated region for block: B:75:0x0125  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJI(com.bytedance.ies.nleimage.jni.NLEImage r17, X.C1IGW r18) {
        /*
            Method dump skipped, instructions count: 478
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.shortvideo.edit.newcover.nle.PreviewNleImageRender.LJJI(com.bytedance.ies.nleimage.jni.NLEImage, X.1IGW):void");
    }

    @Override // X.InterfaceC769530U0m
    public final void LJI(Bitmap bitmap, boolean z, boolean z2) {
        String str;
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        RenderHandler renderHandler = this.h;
        C765800TuB c765800TuB = this.i;
        if (c765800TuB == null || (str = c765800TuB.LIZ) == null) {
            str = "";
        }
        renderHandler.LJIIZILJ(0, new Triple(new C1IGW(null, bitmap, NewCoverEditResUtils.LJI(str).getAbsolutePath(), bitmap.getWidth(), bitmap.getHeight(), 1), Boolean.valueOf(z), Boolean.valueOf(z2)));
    }

    @Override // X.InterfaceC769530U0m
    public final void LJIILJJIL(CoverClipParams coverClipParams, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(coverClipParams, "coverClipParams");
        RenderHandler renderHandler = this.h;
        String previewCoverOriginPath = coverClipParams.getPreviewCoverOriginPath();
        if (previewCoverOriginPath == null) {
            previewCoverOriginPath = "";
        }
        renderHandler.LJIIZILJ(0, new Triple(new C1IGW(coverClipParams, null, previewCoverOriginPath, coverClipParams.getDraftCoverWidth(), coverClipParams.getDraftCoverHeight(), 2), Boolean.valueOf(z), Boolean.valueOf(z2)));
    }

    @Override // X.InterfaceC769530U0m
    public final void LJIIIIZZ(NleCoverEditDraftModel nleCoverEditDraftModel, String newCoverPath, int i, int i2) {
        Intrinsics.checkNotNullParameter(nleCoverEditDraftModel, "nleCoverEditDraftModel");
        Intrinsics.checkNotNullParameter(newCoverPath, "newCoverPath");
        this.h.LJIIZILJ(10, TuplesKt.to(nleCoverEditDraftModel, new C1IGW(null, null, newCoverPath, i, i2, 3)));
    }

    @Override // X.InterfaceC769530U0m
    public final void LIZIZ(NLEImage coverTemplate, String coverTemplateId, String coverTemplateDir, boolean z, List<C1IGX> layerInfo) {
        int i;
        Intrinsics.checkNotNullParameter(coverTemplate, "coverTemplate");
        Intrinsics.checkNotNullParameter(coverTemplateId, "coverTemplateId");
        Intrinsics.checkNotNullParameter(coverTemplateDir, "coverTemplateDir");
        Intrinsics.checkNotNullParameter(layerInfo, "layerInfo");
        RenderHandler renderHandler = this.h;
        if (z) {
            i = 18;
        } else {
            i = 1;
        }
        renderHandler.LJIIZILJ(i, TuplesKt.to(new C1GVZ(coverTemplate, coverTemplateId, coverTemplateDir, 8), layerInfo));
    }

    @Override // X.InterfaceC769530U0m
    public final void LJ(int i, int i2, String filePath, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(filePath, "filePath");
        this.h.LJIIZILJ(0, new Triple(new C1IGW(null, null, filePath, i, i2, 3), Boolean.valueOf(z), Boolean.valueOf(z2)));
    }
}
