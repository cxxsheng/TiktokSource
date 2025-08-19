package com.ss.android.ugc.aweme.tools.mvtemplate.cutsame.singlelogic;

import X.C0MDV;
import X.C0RK7;
import X.C1095240eUx;
import X.C1113660eyf;
import X.C756850Tfk;
import X.C757620Tgz;
import X.InterfaceC757740ThB;
import android.app.Activity;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.cutsame.cut_android.TemplateSource;
import com.bytedance.ies.cutsame.effectfetcher.EffectManagerSingleton;
import com.bytedance.ies.cutsame.util.FileUtils;
import com.bytedance.ies.cutsameconsumer.templatemodel.Crop;
import com.bytedance.ies.cutsameconsumer.templatemodel.TemplateModel;
import com.bytedance.ies.cutsameconsumer.templatemodel.TextSegment;
import com.bytedance.ies.cutsameconsumer.templatemodel.VideoSegment;
import com.bytedance.ies.nle.editor_jni.CutSameConsumer;
import com.bytedance.ies.nle.editor_jni.INLEPlayer;
import com.bytedance.ies.nle.editor_jni.LogLevel;
import com.bytedance.ies.nle.editor_jni.NLEEditor;
import com.bytedance.ies.nle.editor_jni.NLEEditorListener;
import com.bytedance.ies.nle.editor_jni.NLELoggerListener;
import com.bytedance.ies.nle.editor_jni.NLEMediaConfig;
import com.bytedance.ies.nle.editor_jni.NLEModel;
import com.bytedance.ies.nle.editor_jni.NLETemplateModel;
import com.bytedance.ies.nle.mediapublic.NLEPlayerPublic;
import com.bytedance.ies.nle.mediapublic.nlesession.NLEMediaSessionPublic;
import com.bytedance.ies.nleeditor.NLE;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.lego.experiment.LandingPageClientInGroupValue;
import com.ss.android.ugc.aweme.shortvideo.edit.smartmovie.TemplateDavinciHelper;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.android.ugc.aweme.tools.mvtemplate.cutsame.CutSameTemplateLogicPresenter$startCutSameToEditActivity$1;
import com.ss.android.ugc.aweme.tools.mvtemplate.cutsame.singlelogic.SingleLogicPresenter;
import com.ss.android.ugc.cut_ui.ItemCrop;
import com.ss.android.ugc.cut_ui.MediaItem;
import com.ss.android.ugc.cut_ui.TextItem;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.AFLambdaS387S0000000_29;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.JobKt__JobKt;

/* loaded from: classes19.dex */
public final class SingleLogicPresenter implements CoroutineScope {
    public final CoroutineContext a;
    public NLEMediaSessionPublic b;
    public final NLEEditor c;
    public TemplateSource d;
    public NLETemplateModel e;
    public InterfaceC757740ThB f;
    public int g;
    public boolean h;
    public int i;
    public final int j;
    public final int k;
    public final C757620Tgz l;

    @Override // kotlinx.coroutines.CoroutineScope
    public final CoroutineContext getCoroutineContext() {
        return this.a;
    }

    /* JADX WARN: Type inference failed for: r0v12, types: [X.0Tgz] */
    public SingleLogicPresenter() {
        NLE.LIZ.LIZIZ(false);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_LoadSoLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_ExcludeSoLoadLancet_loadLibrary("CutSameConsumerJni");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_LoadSoLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_ExcludeSoLoadLancet_loadLibrary("CutSameJni");
        AFLambdaS387S0000000_29 interceptor = AFLambdaS387S0000000_29.get$arr$(408);
        Intrinsics.checkNotNullParameter(interceptor, "interceptor");
        EffectManagerSingleton.LJ = interceptor;
        TemplateDavinciHelper.LIZ();
        this.a = C0MDV.LIZ.plus(JobKt__JobKt.Job$default((Job) null, 1, (Object) null));
        this.c = new NLEEditor();
        this.g = 1000;
        this.j = 20;
        this.k = 10;
        this.l = new NLEEditorListener() { // from class: X.0Tgz
            @Override // com.bytedance.ies.nle.editor_jni.NLEEditorListener
            public final void onChanged() {
                SingleLogicPresenter singleLogicPresenter;
                NLEMediaSessionPublic nLEMediaSessionPublic;
                try {
                    if (this.LIZ.c.LJIIIZ() != null && (nLEMediaSessionPublic = (singleLogicPresenter = this.LIZ).b) != null) {
                        nLEMediaSessionPublic.LJIIIZ(singleLogicPresenter.c.LJIIIZ());
                    }
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.t.mv.cut1.singlelogic.SingleLogicPresenter$nleEditorListener$1", "ocha1", "java/lang/Throwable", ProfileManager.VERSION);
                    NLELoggerListener nLELoggerListener = NLE.LIZIZ;
                    if (nLELoggerListener != null) {
                        nLELoggerListener.onLog(LogLevel.LEVEL_DEBUG, "NLEEditor callback : " + th);
                    }
                }
            }
        };
    }

    public static ArrayList LIZ(String str) {
        if (!TextUtils.isEmpty(str)) {
            int i = C1113660eyf.LIZ;
            Intrinsics.checkNotNull(str);
            ArrayList arrayList = (ArrayList) C1113660eyf.LIZ(str);
            if (!arrayList.isEmpty()) {
                ArrayList arrayList2 = new ArrayList();
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    VideoSegment videoSegment = (VideoSegment) it.next();
                    videoSegment.LIZ();
                    String materialIdNative = VideoSegment.getMaterialIdNative(videoSegment.LIZ);
                    Intrinsics.checkNotNullExpressionValue(materialIdNative, "getMaterialId(...)");
                    videoSegment.LIZ();
                    long j = 1000;
                    long targetStartTimeNative = VideoSegment.getTargetStartTimeNative(videoSegment.LIZ) / j;
                    videoSegment.LIZ();
                    boolean isMutableNative = VideoSegment.getIsMutableNative(videoSegment.LIZ);
                    videoSegment.LIZ();
                    String alignModeNative = VideoSegment.getAlignModeNative(videoSegment.LIZ);
                    Intrinsics.checkNotNullExpressionValue(alignModeNative, "getAlignMode(...)");
                    videoSegment.LIZ();
                    boolean isSubVideoNative = VideoSegment.getIsSubVideoNative(videoSegment.LIZ);
                    videoSegment.LIZ();
                    boolean isReverseNative = VideoSegment.getIsReverseNative(videoSegment.LIZ);
                    videoSegment.LIZ();
                    int cartoonTypeNative = (int) VideoSegment.getCartoonTypeNative(videoSegment.LIZ);
                    videoSegment.LIZ();
                    String gameplayAlgorithmNative = VideoSegment.getGameplayAlgorithmNative(videoSegment.LIZ);
                    Intrinsics.checkNotNullExpressionValue(gameplayAlgorithmNative, "getGameplayAlgorithm(...)");
                    videoSegment.LIZ();
                    int widthNative = (int) VideoSegment.getWidthNative(videoSegment.LIZ);
                    videoSegment.LIZ();
                    int heightNative = (int) VideoSegment.getHeightNative(videoSegment.LIZ);
                    videoSegment.LIZ();
                    long durationNative = VideoSegment.getDurationNative(videoSegment.LIZ) / j;
                    String strLIZJ = videoSegment.LIZJ();
                    Intrinsics.checkNotNullExpressionValue(strLIZJ, "getPath(...)");
                    videoSegment.LIZ();
                    long sourceStartTimeNative = VideoSegment.getSourceStartTimeNative(videoSegment.LIZ) / j;
                    videoSegment.LIZ();
                    float cropScaleNative = (float) VideoSegment.getCropScaleNative(videoSegment.LIZ);
                    Crop cropLIZIZ = videoSegment.LIZIZ();
                    cropLIZIZ.LIZ();
                    float upperLeftXNative = (float) Crop.getUpperLeftXNative(cropLIZIZ.LIZ);
                    Crop cropLIZIZ2 = videoSegment.LIZIZ();
                    cropLIZIZ2.LIZ();
                    float upperLeftYNative = (float) Crop.getUpperLeftYNative(cropLIZIZ2.LIZ);
                    Crop cropLIZIZ3 = videoSegment.LIZIZ();
                    cropLIZIZ3.LIZ();
                    float lowerRightXNative = (float) Crop.getLowerRightXNative(cropLIZIZ3.LIZ);
                    Crop cropLIZIZ4 = videoSegment.LIZIZ();
                    cropLIZIZ4.LIZ();
                    ItemCrop itemCrop = new ItemCrop(upperLeftXNative, upperLeftYNative, lowerRightXNative, (float) Crop.getLowerRightYNative(cropLIZIZ4.LIZ));
                    videoSegment.LIZ();
                    String typeNative = VideoSegment.getTypeNative(videoSegment.LIZ);
                    Intrinsics.checkNotNullExpressionValue(typeNative, "getType(...)");
                    videoSegment.LIZ();
                    arrayList2.add(new MediaItem(materialIdNative, targetStartTimeNative, isMutableNative, alignModeNative, isSubVideoNative, isReverseNative, cartoonTypeNative, gameplayAlgorithmNative, widthNative, heightNative, durationNative, strLIZJ, sourceStartTimeNative, cropScaleNative, itemCrop, typeNative, 0L, 0.0f, (int) VideoSegment.getAiMattingNative(videoSegment.LIZ), LandingPageClientInGroupValue.MICRO_GAME_IN_GROUP));
                }
                return arrayList2;
            }
        }
        return null;
    }

    public final void LIZJ(Activity activity, SingleCutSameLogicParams cutSameLogicParams, CutSameTemplateLogicPresenter$startCutSameToEditActivity$1.AnonymousClass1 anonymousClass1) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(cutSameLogicParams, "cutSameLogicParams");
        C0RK7 c0rk7 = C0RK7.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("startHandleTemplate[] ");
        sb.append(cutSameLogicParams);
        ToolsLogUtil.i(c0rk7, "SingleLogicPresenter", StringBuilderCache.release(sb));
        this.f = anonymousClass1;
        this.c.addConsumer(this.l);
        String str = cutSameLogicParams.b;
        if (str != null && str.length() != 0) {
            ArrayList<String> arrayList = cutSameLogicParams.d;
            if (arrayList == null || arrayList.isEmpty() || activity.isFinishing()) {
                anonymousClass1.onError(-2002, "input path not valid");
                return;
            } else {
                BuildersKt__Builders_commonKt.launch$default(this, null, null, new SingleLogicPresenter$startHandleTemplate$1(this, activity, cutSameLogicParams, anonymousClass1, null), 3, null);
                return;
            }
        }
        anonymousClass1.onError(-2000, "invalid params");
    }

    public final boolean LIZIZ(Activity context, SingleCutSameLogicParams singleCutSameLogicParams, ArrayList<MediaItem> items, ArrayList<TextItem> items2) {
        TemplateModel templateModelLLJJIII;
        TemplateSource templateSource;
        INLEPlayer iNLEPlayerLJIIIIZZ;
        ArrayList<String> arrayList = singleCutSameLogicParams.d;
        Intrinsics.checkNotNullParameter(context, "context");
        if (arrayList != null && !arrayList.isEmpty() && items != null && !items.isEmpty()) {
            Iterator<MediaItem> it = items.iterator();
            int i = 0;
            while (it.hasNext()) {
                if (it.next().c) {
                    i++;
                }
            }
            if (arrayList.size() == i) {
                Iterator<MediaItem> it2 = items.iterator();
                int i2 = 0;
                int i3 = 0;
                while (it2.hasNext()) {
                    MediaItem next = it2.next();
                    int i4 = i2 + 1;
                    if (i2 < 0) {
                        CollectionsKt__CollectionsKt.throwIndexOverflow();
                    }
                    MediaItem mediaItem = next;
                    if (mediaItem.c) {
                        String str = arrayList.get(i3);
                        Intrinsics.checkNotNullExpressionValue(str, "get(...)");
                        String str2 = str;
                        FileUtils.LIZ.getClass();
                        if (FileUtils.LJFF(context, str2)) {
                            items.set(i2, MediaItem.LIZ(MediaItem.LIZ(MediaItem.LIZ(mediaItem, 0L, null, null, 0L, null, null, str2, 983039), 0L, null, str2, 0L, null, null, null, 1046527), 0L, null, null, 0L, null, UGCMonitor.TYPE_VIDEO, null, 1015807));
                            i3++;
                        }
                    }
                    i2 = i4;
                }
                NLEMediaConfig nLEMediaConfig = new NLEMediaConfig();
                nLEMediaConfig.LJIIZILJ(new File(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getCacheDir(context), "VEEditor").getAbsolutePath());
                this.b = C756850Tfk.LIZ(nLEMediaConfig, null, null);
                if (singleCutSameLogicParams.f) {
                    NLETemplateModel nLETemplateModel = this.e;
                    if (nLETemplateModel != null) {
                        C1095240eUx.LIZJ(nLETemplateModel, context, items);
                    }
                    NLETemplateModel nLETemplateModel2 = this.e;
                    if (nLETemplateModel2 != null) {
                        C1095240eUx.LIZLLL(nLETemplateModel2, items2);
                    }
                    this.c.LJIILLIIL(this.e);
                } else {
                    TemplateSource templateSource2 = this.d;
                    if (templateSource2 != null) {
                        Intrinsics.checkNotNull(items);
                        Intrinsics.checkNotNullParameter(items, "items");
                        ArrayList arrayList2 = new ArrayList();
                        Iterator<MediaItem> it3 = items.iterator();
                        while (it3.hasNext()) {
                            MediaItem next2 = it3.next();
                            VideoSegment videoSegment = new VideoSegment();
                            String str3 = next2.a;
                            videoSegment.LIZ();
                            VideoSegment.setMaterialIdNative(videoSegment.LIZ, str3);
                            String str4 = next2.l;
                            videoSegment.LIZ();
                            VideoSegment.setPathNative(videoSegment.LIZ, str4);
                            long j = 1000;
                            long j2 = next2.f13791m * j;
                            videoSegment.LIZ();
                            VideoSegment.setSourceStartTimeNative(videoSegment.LIZ, j2);
                            boolean z = next2.c;
                            videoSegment.LIZ();
                            VideoSegment.setIsMutableNative(videoSegment.LIZ, z);
                            boolean z2 = next2.f;
                            videoSegment.LIZ();
                            VideoSegment.setIsReverseNative(videoSegment.LIZ, z2);
                            boolean z3 = next2.e;
                            videoSegment.LIZ();
                            VideoSegment.setIsSubVideoNative(videoSegment.LIZ, z3);
                            long j3 = next2.g;
                            videoSegment.LIZ();
                            VideoSegment.setCartoonTypeNative(videoSegment.LIZ, j3);
                            String str5 = next2.d;
                            videoSegment.LIZ();
                            VideoSegment.setAlignModeNative(videoSegment.LIZ, str5);
                            long j4 = next2.b * j;
                            videoSegment.LIZ();
                            VideoSegment.setTargetStartTimeNative(videoSegment.LIZ, j4);
                            long j5 = next2.i;
                            videoSegment.LIZ();
                            VideoSegment.setWidthNative(videoSegment.LIZ, j5);
                            long j6 = next2.j;
                            videoSegment.LIZ();
                            VideoSegment.setHeightNative(videoSegment.LIZ, j6);
                            double d = next2.n;
                            videoSegment.LIZ();
                            VideoSegment.setCropScaleNative(videoSegment.LIZ, d);
                            String str6 = next2.p;
                            videoSegment.LIZ();
                            VideoSegment.setTypeNative(videoSegment.LIZ, str6);
                            double d2 = next2.s;
                            videoSegment.LIZ();
                            VideoSegment.setVolumeNative(videoSegment.LIZ, d2);
                            Crop cropLIZIZ = videoSegment.LIZIZ();
                            double d3 = next2.o.a;
                            cropLIZIZ.LIZ();
                            Crop.setUpperLeftXNative(cropLIZIZ.LIZ, d3);
                            Crop cropLIZIZ2 = videoSegment.LIZIZ();
                            double d4 = next2.o.b;
                            cropLIZIZ2.LIZ();
                            Crop.setUpperLeftYNative(cropLIZIZ2.LIZ, d4);
                            Crop cropLIZIZ3 = videoSegment.LIZIZ();
                            double d5 = next2.o.c;
                            cropLIZIZ3.LIZ();
                            Crop.setUpperRightXNative(cropLIZIZ3.LIZ, d5);
                            Crop cropLIZIZ4 = videoSegment.LIZIZ();
                            double d6 = next2.o.b;
                            cropLIZIZ4.LIZ();
                            Crop.setUpperRightYNative(cropLIZIZ4.LIZ, d6);
                            Crop cropLIZIZ5 = videoSegment.LIZIZ();
                            double d7 = next2.o.a;
                            cropLIZIZ5.LIZ();
                            Crop.setLowerLeftXNative(cropLIZIZ5.LIZ, d7);
                            Crop cropLIZIZ6 = videoSegment.LIZIZ();
                            double d8 = next2.o.d;
                            cropLIZIZ6.LIZ();
                            Crop.setLowerLeftYNative(cropLIZIZ6.LIZ, d8);
                            Crop cropLIZIZ7 = videoSegment.LIZIZ();
                            double d9 = next2.o.c;
                            cropLIZIZ7.LIZ();
                            Crop.setLowerRightXNative(cropLIZIZ7.LIZ, d9);
                            Crop cropLIZIZ8 = videoSegment.LIZIZ();
                            double d10 = next2.o.d;
                            cropLIZIZ8.LIZ();
                            Crop.setLowerRightYNative(cropLIZIZ8.LIZ, d10);
                            arrayList2.add(videoSegment);
                        }
                        templateSource2.LLJJLIIIJLLLLLLLZ(arrayList2);
                    }
                    if (items2 != null && !items2.isEmpty() && (templateSource = this.d) != null) {
                        Intrinsics.checkNotNullParameter(items2, "items");
                        ArrayList arrayList3 = new ArrayList();
                        Iterator<TextItem> it4 = items2.iterator();
                        while (it4.hasNext()) {
                            TextItem next3 = it4.next();
                            TextSegment textSegment = new TextSegment();
                            String materialId = next3.getMaterialId();
                            textSegment.LIZ();
                            TextSegment.setMaterialIdNative(textSegment.LIZ, materialId);
                            String text = next3.getText();
                            textSegment.LIZ();
                            TextSegment.setTextNative(textSegment.LIZ, text);
                            arrayList3.add(textSegment);
                        }
                        templateSource.LLJJL(arrayList3);
                    }
                    NLEModel nLEModelLJIIIZ = this.c.LJIIIZ();
                    TemplateSource templateSource3 = this.d;
                    if (templateSource3 != null) {
                        templateModelLLJJIII = templateSource3.LLJJIII();
                    } else {
                        templateModelLLJJIII = null;
                    }
                    CutSameConsumer.LIZ(nLEModelLJIIIZ, templateModelLLJJIII);
                }
                this.c.LIZJ();
                NLEMediaSessionPublic nLEMediaSessionPublic = this.b;
                if (nLEMediaSessionPublic != null && (iNLEPlayerLJIIIIZZ = nLEMediaSessionPublic.LJIIIIZZ()) != null) {
                    ((NLEPlayerPublic) iNLEPlayerLJIIIIZZ).prepare();
                }
                this.g = 1002;
                if (this.h) {
                    return false;
                }
                this.g = 1003;
                ToolsLogUtil.i(C0RK7.LIZIZ, "SingleLogicPresenter", "startCompile[]");
                BuildersKt__Builders_commonKt.launch$default(this, C0MDV.LIZ, null, new SingleLogicPresenter$startCompile$1(this, context, null), 2, null);
                return true;
            }
        }
        return false;
    }
}
