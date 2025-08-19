package com.ss.android.ugc.aweme.tools.infini.effect.slide.apply;

import X.C0GPW;
import X.C0S6S;
import X.C0U6Q;
import X.C0U8I;
import X.C1879590yu2;
import X.C1900370zRY;
import X.C1900810zSG;
import X.C1AOH;
import X.C1DR4;
import X.C1G59;
import X.C2122308Da;
import X.C2268221DjV;
import X.C2317371Fga;
import X.C418880GNv;
import X.C428430GkI;
import X.C428640Gkd;
import X.C428650Gke;
import X.C428660Gkf;
import X.C433200Grz;
import X.C545170LJo;
import X.InterfaceC1876150yoU;
import X.InterfaceC1879410ytk;
import X.InterfaceC1879520ytv;
import X.InterfaceC428450GkK;
import android.content.Context;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.creationkit.jni.INPDynamicTemplateDelegate;
import com.bytedance.creationkit.jni.INPDynamicTemplateResultCallback;
import com.bytedance.creationkit.jni.INPPreprocessAIGCDelegate;
import com.bytedance.creationkit.jni.INPPreprocessTTSDelegate;
import com.bytedance.creationkit.jni.NPAIGCRequestInfo;
import com.bytedance.creationkit.jni.NPDynamicResult;
import com.bytedance.creationkit.jni.NPDynamicResultType;
import com.bytedance.creationkit.jni.NPError;
import com.bytedance.ies.ckresource_combined_impl.model.CKGenericTemplateFile;
import com.bytedance.ies.ckresource_combined_impl.model.CKGenericTemplateModel;
import com.bytedance.ies.nle.editor_jni.NLEAlgorithmPath;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.aigc.detector.ImageDetectorProcessor;
import com.ss.android.ugc.aweme.shortvideo.AVMusic;
import com.ss.android.ugc.aweme.shortvideo.StickPointMusicAlg;
import com.ss.android.ugc.aweme.shortvideo.cut.stickingpoint.StickPointAlgorithmHandler;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.DynamicTemplateInfo;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniEditEffectData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData;
import com.ss.android.ugc.aweme.shortvideo.model.MusicWaveBean;
import com.ss.android.ugc.aweme.sticker.template.GenericTemplate;
import com.ss.android.ugc.aweme.template.ToolAigcTemplateSupportAsync;
import com.ss.android.ugc.aweme.tools.infini.applytemplate.async.AigcTemplateAsyncComponent$createAigcAsyncDelegate$delegate$1;
import com.ss.android.ugc.aweme.tools.infini.applytemplate.async.ToolAigcTemplatePerformanceMob;
import com.ss.android.ugc.aweme.tools.infini.applytemplate.async.ToolsUtilKt;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.android.ugc.gamora.editor.effectsticker.utils.AppGenericTemplateService;
import com.ss.android.vesdk.clipparam.VEAlgorithmPath;
import io.reactivex.disposables.CompositeDisposable;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS232S0300000_9;
import kotlin.jvm.internal.ALambdaS28S2200000_37;
import kotlin.jvm.internal.ALambdaS51S2100000_37;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.random.RandomKt;

/* loaded from: classes2.dex */
public final class OptimizeApplyGenericTemplateActionWithProcessKt {
    /* JADX WARN: Type inference failed for: r0v2, types: [X.0Gkf] */
    public static final C428660Gkf LIZLLL(final CreationData creationData) {
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        C1G59.LIZJ(C433200Grz.LIZIZ, "createTTSDelegate");
        return new INPPreprocessTTSDelegate() { // from class: X.0Gkf
            /* JADX WARN: Removed duplicated region for block: B:16:0x0058  */
            @Override // com.bytedance.creationkit.jni.INPPreprocessTTSDelegate
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void requestTTSResults(final com.bytedance.creationkit.jni.NPTTSRequestInfo r15, java.util.ArrayList<com.bytedance.creationkit.jni.NPTTSSlotInfo> r16, final com.bytedance.creationkit.jni.INPPreprocessTTSCallback r17) {
                /*
                    r14 = this;
                    java.lang.String r4 = "tts"
                    boolean r0 = com.ss.android.ugc.aweme.template.TemplateMob.LJ
                    r5 = 0
                    if (r0 != 0) goto L6d
                    java.util.Map<java.lang.String, java.util.List<X.0Gf2>> r1 = com.ss.android.ugc.aweme.template.TemplateMob.LIZ     // Catch: java.lang.Throwable -> L5a
                    java.lang.String r0 = com.ss.android.ugc.aweme.template.TemplateMob.LIZIZ     // Catch: java.lang.Throwable -> L5a
                    java.util.LinkedHashMap r1 = (java.util.LinkedHashMap) r1     // Catch: java.lang.Throwable -> L5a
                    java.lang.Object r0 = r1.get(r0)     // Catch: java.lang.Throwable -> L5a
                    java.util.List r0 = (java.util.List) r0     // Catch: java.lang.Throwable -> L5a
                    if (r0 == 0) goto L58
                    java.util.Iterator r2 = r0.iterator()     // Catch: java.lang.Throwable -> L5a
                L19:
                    boolean r0 = r2.hasNext()     // Catch: java.lang.Throwable -> L5a
                    if (r0 == 0) goto L56
                    java.lang.Object r3 = r2.next()     // Catch: java.lang.Throwable -> L5a
                    r0 = r3
                    X.0Gf2 r0 = (X.C425170Gf2) r0     // Catch: java.lang.Throwable -> L5a
                    java.lang.String r1 = r0.LIZ     // Catch: java.lang.Throwable -> L5a
                    java.lang.String r0 = "generate_video"
                    boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)     // Catch: java.lang.Throwable -> L5a
                    if (r0 == 0) goto L19
                L30:
                    X.0Gf2 r3 = (X.C425170Gf2) r3     // Catch: java.lang.Throwable -> L5a
                    if (r3 == 0) goto L58
                    X.0L4K r2 = new X.0L4K     // Catch: java.lang.Throwable -> L5a
                    r0 = 2047(0x7ff, float:2.868E-42)
                    r2.<init>(r5, r5, r0)     // Catch: java.lang.Throwable -> L5a
                    r2.LIZ = r4     // Catch: java.lang.Throwable -> L5a
                    r0 = -1
                    r2.LJ = r0     // Catch: java.lang.Throwable -> L5a
                    java.lang.String r0 = com.ss.android.ugc.aweme.template.TemplateMob.LIZIZ     // Catch: java.lang.Throwable -> L5a
                    r2.LIZ(r0)     // Catch: java.lang.Throwable -> L5a
                    long r0 = java.lang.System.currentTimeMillis()     // Catch: java.lang.Throwable -> L5a
                    r2.LIZJ = r0     // Catch: java.lang.Throwable -> L5a
                    java.util.Map<java.lang.String, X.0L4K> r0 = r3.LJI     // Catch: java.lang.Throwable -> L5a
                    r0.put(r4, r2)     // Catch: java.lang.Throwable -> L5a
                    kotlin.Unit r0 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L5a
                L52:
                    kotlin.Result.m1866constructorimpl(r0)     // Catch: java.lang.Throwable -> L5a
                    goto L6d
                L56:
                    r3 = r5
                    goto L30
                L58:
                    r0 = r5
                    goto L52
                L5a:
                    r4 = move-exception
                    java.lang.String r3 = "java/lang/Throwable"
                    java.lang.String r2 = "1"
                    java.lang.String r1 = "c.s.a.u.aw.tem.TemplateMob"
                    java.lang.String r0 = "startTTSRequest"
                    com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
                    java.lang.Object r0 = kotlin.ResultKt.createFailure(r4)
                    kotlin.Result.m1866constructorimpl(r0)
                L6d:
                    X.0Grz r2 = X.C433200Grz.LIZIZ
                    java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
                    java.lang.String r0 = "requestTTSResults requestID:"
                    r1.append(r0)
                    if (r15 == 0) goto Ld1
                    java.lang.String r0 = r15.getRequestID()
                L7e:
                    r1.append(r0)
                    java.lang.String r0 = " templateID:"
                    r1.append(r0)
                    if (r15 == 0) goto Lcf
                    java.lang.String r0 = r15.getTemplateID()
                L8c:
                    r1.append(r0)
                    java.lang.String r0 = " slotInfo size:"
                    r1.append(r0)
                    r3 = r16
                    if (r3 == 0) goto La0
                    int r0 = r3.size()
                    java.lang.Integer r5 = java.lang.Integer.valueOf(r0)
                La0:
                    r1.append(r5)
                    java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
                    X.C1G59.LIZJ(r2, r0)
                    com.ss.android.ugc.aweme.shortvideo.infini.CreationData r5 = r1
                    X.0Gkg r6 = new X.0Gkg
                    r0 = r17
                    r6.<init>()
                    java.util.ArrayList r4 = new java.util.ArrayList
                    r4.<init>()
                    kotlinx.coroutines.CoroutineDispatcher r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()
                    kotlinx.coroutines.CoroutineScope r8 = kotlinx.coroutines.CoroutineScopeKt.CoroutineScope(r0)
                    r7 = 0
                    com.ss.android.ugc.aweme.tools.infini.effect.slide.apply.OptimizeApplyGenericTemplateActionWithProcessKt$doRequestTTS$1 r2 = new com.ss.android.ugc.aweme.tools.infini.effect.slide.apply.OptimizeApplyGenericTemplateActionWithProcessKt$doRequestTTS$1
                    r2.<init>(r3, r4, r5, r6, r7)
                    r12 = 3
                    r9 = r7
                    r10 = r7
                    r11 = r2
                    r13 = r7
                    kotlinx.coroutines.BuildersKt.async$default(r8, r9, r10, r11, r12, r13)
                    return
                Lcf:
                    r0 = r5
                    goto L8c
                Ld1:
                    r0 = r5
                    goto L7e
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C428660Gkf.requestTTSResults(com.bytedance.creationkit.jni.NPTTSRequestInfo, java.util.ArrayList, com.bytedance.creationkit.jni.INPPreprocessTTSCallback):void");
            }
        };
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [com.ss.android.ugc.aweme.tools.infini.effect.slide.apply.OptimizeApplyGenericTemplateActionWithProcessKt$createMusicBeatDelegate$1] */
    public static final OptimizeApplyGenericTemplateActionWithProcessKt$createMusicBeatDelegate$1 LIZJ(final CreationData creationData, final GenericTemplate genericTemplate) {
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        Intrinsics.checkNotNullParameter(genericTemplate, "genericTemplate");
        C1G59.LIZJ(C428640Gkd.LIZIZ, "createMusicBeatDelegate");
        return new INPDynamicTemplateDelegate() { // from class: com.ss.android.ugc.aweme.tools.infini.effect.slide.apply.OptimizeApplyGenericTemplateActionWithProcessKt$createMusicBeatDelegate$1
            @Override // com.bytedance.creationkit.jni.INPDynamicTemplateDelegate
            public final void cancel(String str, String str2) {
                super.cancel(str, str2);
            }

            @Override // com.bytedance.creationkit.jni.INPDynamicTemplateDelegate
            public final void start(String str, String str2) {
                super.start(str, str2);
            }

            @Override // com.bytedance.creationkit.jni.INPDynamicTemplateDelegate
            public final void error(String str, String str2, NPError nPError) {
                super.error(str, str2, nPError);
            }

            @Override // com.bytedance.creationkit.jni.INPDynamicTemplateDelegate
            public final void finish(String str, String str2, NPError nPError) {
                super.finish(str, str2, nPError);
            }

            /* JADX WARN: Type inference failed for: r2v1, types: [com.ss.android.ugc.aweme.tools.infini.effect.slide.apply.OptimizeApplyGenericTemplateActionWithProcessKt$createMusicBeatDelegate$1$requestMusicBeatsInfo$2] */
            @Override // com.bytedance.creationkit.jni.INPDynamicTemplateDelegate
            public final void requestMusicBeatsInfo(final String requestID, final String templateID, final INPDynamicTemplateResultCallback requestCallback) {
                InfiniEditEffectData editPageEffectData;
                DynamicTemplateInfo dynamicTemplateInfo;
                final AVMusic dynamicTemplateMusic;
                Intrinsics.checkNotNullParameter(requestID, "requestID");
                Intrinsics.checkNotNullParameter(templateID, "templateID");
                Intrinsics.checkNotNullParameter(requestCallback, "requestCallback");
                InfiniPackData infiniPackData = (InfiniPackData) CollectionsKt___CollectionsKt.firstOrNull((List) creationData.getEditorData().getPackData());
                if (infiniPackData != null && (editPageEffectData = infiniPackData.getEditPageEffectData()) != null && (dynamicTemplateInfo = editPageEffectData.getDynamicTemplateInfo()) != null && (dynamicTemplateMusic = dynamicTemplateInfo.getDynamicTemplateMusic()) != null) {
                    C428640Gkd c428640Gkd = C428640Gkd.LIZIZ;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("requestMusicBeatsInfo requestID:");
                    sb.append(requestID);
                    sb.append(" templateID:");
                    sb.append(templateID);
                    sb.append(" music:");
                    sb.append(dynamicTemplateMusic.getMusicId());
                    C1G59.LIZJ(c428640Gkd, StringBuilderCache.release(sb));
                    new WeakReference(C2268221DjV.LIZIZ().getApplicationContext());
                    C1900810zSG.LJIIIIZZ(dynamicTemplateMusic);
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("requestMusicBeatsInfo start downloadMusicAlgorithmFileV2 ");
                    sb2.append(dynamicTemplateMusic.extra);
                    sb2.append(" {music.stickPointMusicAlg}");
                    C1G59.LIZJ(c428640Gkd, StringBuilderCache.release(sb2));
                    CompositeDisposable compositeDisposable = C1879590yu2.LIZ;
                    final CreationData creationData2 = creationData;
                    final GenericTemplate genericTemplate2 = genericTemplate;
                    final ?? r2 = new InterfaceC1879520ytv() { // from class: com.ss.android.ugc.aweme.tools.infini.effect.slide.apply.OptimizeApplyGenericTemplateActionWithProcessKt$createMusicBeatDelegate$1$requestMusicBeatsInfo$2
                        @Override // X.InterfaceC1879520ytv
                        public final void LIZIZ(AVMusic aVMusic, boolean z) {
                        }

                        @Override // X.InterfaceC1879520ytv
                        public final void LIZ(AVMusic aVMusic, boolean z) {
                            long musicStartTime;
                            String strLIZ;
                            String strLIZJ;
                            String strLJFF;
                            String strLJI;
                            InfiniEditEffectData editPageEffectData2;
                            DynamicTemplateInfo dynamicTemplateInfo2;
                            InfiniEditEffectData editPageEffectData3;
                            DynamicTemplateInfo dynamicTemplateInfo3;
                            NPDynamicResult nPDynamicResult = new NPDynamicResult(NPDynamicResultType.Music);
                            nPDynamicResult.setRequestID(requestID);
                            nPDynamicResult.setTemplateID(templateID);
                            InfiniPackData infiniPackData2 = (InfiniPackData) CollectionsKt___CollectionsKt.firstOrNull((List) creationData2.getEditorData().getPackData());
                            long musicEndTime = 0;
                            if (infiniPackData2 != null && (editPageEffectData3 = infiniPackData2.getEditPageEffectData()) != null && (dynamicTemplateInfo3 = editPageEffectData3.getDynamicTemplateInfo()) != null) {
                                musicStartTime = dynamicTemplateInfo3.getMusicStartTime();
                            } else {
                                musicStartTime = 0;
                            }
                            nPDynamicResult.setMusicClipStartTime(musicStartTime);
                            InfiniPackData infiniPackData3 = (InfiniPackData) CollectionsKt___CollectionsKt.firstOrNull((List) creationData2.getEditorData().getPackData());
                            if (infiniPackData3 != null && (editPageEffectData2 = infiniPackData3.getEditPageEffectData()) != null && (dynamicTemplateInfo2 = editPageEffectData2.getDynamicTemplateInfo()) != null) {
                                musicEndTime = dynamicTemplateInfo2.getMusicEndTime();
                            }
                            nPDynamicResult.setMusicClipEndTime(musicEndTime);
                            if (z) {
                                VEAlgorithmPath vEAlgorithmPathLIZIZ = StickPointAlgorithmHandler.LIZIZ(aVMusic);
                                C428640Gkd c428640Gkd2 = C428640Gkd.LIZIZ;
                                StringBuilder sb3 = StringBuilderCache.get();
                                sb3.append("requestMusicBeatsInfo downloadMusicAlgorithmFileV2 onSuccess ");
                                sb3.append(vEAlgorithmPathLIZIZ.getVeBeatsPath());
                                C1G59.LIZJ(c428640Gkd2, StringBuilderCache.release(sb3));
                                C2268221DjV.LIZ().LJJJLZIJ();
                                nPDynamicResult.setBeatsPath(AppGenericTemplateService.LIZ.LJIJJ(genericTemplate2, vEAlgorithmPathLIZIZ));
                                requestCallback.onSuccess(requestID, templateID, nPDynamicResult);
                                getClass();
                                StringBuilder sb4 = StringBuilderCache.get();
                                sb4.append("requestMusicBeatsInfo onSuccess result:");
                                sb4.append(nPDynamicResult.getRequestID());
                                sb4.append(" \ntemplateID: ");
                                sb4.append(nPDynamicResult.getTemplateID());
                                sb4.append("\nmusicClipStartTime: ");
                                sb4.append(nPDynamicResult.getMusicClipStartTime());
                                sb4.append("\nmusicClipEndTime: ");
                                sb4.append(nPDynamicResult.getMusicClipEndTime());
                                sb4.append("\nmusicPath: ");
                                sb4.append(nPDynamicResult.getMusicPath());
                                sb4.append("\nbeatsPath: beatsPath:");
                                NLEAlgorithmPath beatsPath = nPDynamicResult.getBeatsPath();
                                String strLIZLLL = null;
                                if (beatsPath != null) {
                                    strLIZ = beatsPath.LIZ();
                                } else {
                                    strLIZ = null;
                                }
                                sb4.append(strLIZ);
                                sb4.append(" downBeatsPath:");
                                NLEAlgorithmPath beatsPath2 = nPDynamicResult.getBeatsPath();
                                if (beatsPath2 != null) {
                                    strLIZJ = beatsPath2.LIZJ();
                                } else {
                                    strLIZJ = null;
                                }
                                sb4.append(strLIZJ);
                                sb4.append(" noStrengthBeatsPath:");
                                NLEAlgorithmPath beatsPath3 = nPDynamicResult.getBeatsPath();
                                if (beatsPath3 != null) {
                                    strLJFF = beatsPath3.LJFF();
                                } else {
                                    strLJFF = null;
                                }
                                sb4.append(strLJFF);
                                sb4.append(" onlineBeatsPath:");
                                NLEAlgorithmPath beatsPath4 = nPDynamicResult.getBeatsPath();
                                if (beatsPath4 != null) {
                                    strLJI = beatsPath4.LJI();
                                } else {
                                    strLJI = null;
                                }
                                sb4.append(strLJI);
                                sb4.append(" setManMadePath:");
                                NLEAlgorithmPath beatsPath5 = nPDynamicResult.getBeatsPath();
                                if (beatsPath5 != null) {
                                    strLIZLLL = beatsPath5.LIZLLL();
                                }
                                sb4.append(strLIZLLL);
                                C1G59.LIZJ(c428640Gkd2, StringBuilderCache.release(sb4));
                                return;
                            }
                            OptimizeApplyGenericTemplateActionWithProcessKt$createMusicBeatDelegate$1 optimizeApplyGenericTemplateActionWithProcessKt$createMusicBeatDelegate$1 = this;
                            AVMusic aVMusic2 = dynamicTemplateMusic;
                            final ALambdaS28S2200000_37 aLambdaS28S2200000_37 = new ALambdaS28S2200000_37(nPDynamicResult, requestCallback, requestID, templateID, 5);
                            final ALambdaS51S2100000_37 aLambdaS51S2100000_37 = new ALambdaS51S2100000_37(requestCallback, requestID, templateID, 7);
                            optimizeApplyGenericTemplateActionWithProcessKt$createMusicBeatDelegate$1.getClass();
                            Context applicationContext = C2268221DjV.LIZIZ().getApplicationContext();
                            C1AOH c1aoh = C2317371Fga.LJII;
                            Intrinsics.checkNotNull(applicationContext);
                            c1aoh.LJJJLIIL(applicationContext, aVMusic2, 6, false, new C1DR4() { // from class: X.0GoY
                                @Override // X.C1DR4
                                public final void onStart() {
                                    C1G59.LIZJ(C428640Gkd.LIZIZ, "requestMusicBeatsInfo downloadMusicInfoWithLocal onStart");
                                }

                                @Override // X.C1DR4
                                public final void onProgress(int i) {
                                    C428640Gkd c428640Gkd3 = C428640Gkd.LIZIZ;
                                    StringBuilder sb5 = StringBuilderCache.get();
                                    sb5.append("requestMusicBeatsInfo downloadMusicInfoWithLocal onProgress ");
                                    sb5.append(i);
                                    C1G59.LIZJ(c428640Gkd3, StringBuilderCache.release(sb5));
                                }

                                @Override // X.C1DR4
                                public final void LIZIZ(Integer num, String str) {
                                    NPError nPError = new NPError();
                                    nPError.setMsg("download music and download algorithm fail");
                                    aLambdaS51S2100000_37.invoke(nPError);
                                }

                                @Override // X.C1DR4
                                public final void LIZ(String musicFile, MusicWaveBean musicWaveBean) {
                                    Intrinsics.checkNotNullParameter(musicFile, "musicFile");
                                    aLambdaS28S2200000_37.invoke(musicFile);
                                    C428640Gkd c428640Gkd3 = C428640Gkd.LIZIZ;
                                    StringBuilder sb5 = StringBuilderCache.get();
                                    sb5.append("requestMusicBeatsInfo downloadMusicInfoWithLocal onSuccess  musicFile:");
                                    sb5.append(musicFile);
                                    C1G59.LIZJ(c428640Gkd3, StringBuilderCache.release(sb5));
                                }
                            });
                        }
                    };
                    C0S6S c0s6s = C0S6S.LIZIZ;
                    C1G59.LJIILIIL(c0s6s, "downloadMusicAlgorithmFile start");
                    if (dynamicTemplateMusic.getStickPointMusicAlg() == null) {
                        r2.LIZ(dynamicTemplateMusic, false);
                        C1G59.LJI(c0s6s, "downloadMusicAlgorithmFile error musicModel.stickPointMusicAlg is null");
                        return;
                    } else {
                        C1900370zRY c1900370zRY = new C1900370zRY();
                        c1900370zRY.LIZLLL = new InterfaceC1879410ytk() { // from class: X.0ytl
                            @Override // X.InterfaceC1879410ytk
                            public final void LIZ(StickPointMusicAlg stickPointMusicAlg, boolean z) {
                                String veBeatsPath;
                                Boolean boolValueOf;
                                C0S6S c0s6s2 = C0S6S.LIZIZ;
                                StringBuilder sb3 = StringBuilderCache.get();
                                sb3.append("downloadMusicAlgorithmFile end ");
                                sb3.append(z);
                                C1G59.LJIILIIL(c0s6s2, StringBuilderCache.release(sb3));
                                if (z) {
                                    StringBuilder sb4 = StringBuilderCache.get();
                                    sb4.append("downloadMusicAlgorithmFile veBeatsPath:");
                                    Boolean boolValueOf2 = null;
                                    if (stickPointMusicAlg != null) {
                                        veBeatsPath = stickPointMusicAlg.getVeBeatsPath();
                                    } else {
                                        veBeatsPath = null;
                                    }
                                    sb4.append(veBeatsPath);
                                    sb4.append(" exist:");
                                    if (stickPointMusicAlg != null) {
                                        boolValueOf = Boolean.valueOf(stickPointMusicAlg.existOnSetAlgFile());
                                    } else {
                                        boolValueOf = null;
                                    }
                                    sb4.append(boolValueOf);
                                    C1G59.LJIILIIL(c0s6s2, StringBuilderCache.release(sb4));
                                    if (stickPointMusicAlg != null) {
                                        boolValueOf2 = Boolean.valueOf(stickPointMusicAlg.existOnSetAlgFile());
                                    }
                                    Intrinsics.checkNotNull(boolValueOf2);
                                    if (boolValueOf2.booleanValue()) {
                                        InterfaceC1879520ytv interfaceC1879520ytv = r2;
                                        if (interfaceC1879520ytv != null) {
                                            interfaceC1879520ytv.LIZ(dynamicTemplateMusic, true);
                                            return;
                                        }
                                        return;
                                    }
                                    C1G59.LJIILIIL(c0s6s2, "downloadMusicAlgorithmFile file not exist");
                                    InterfaceC1879520ytv interfaceC1879520ytv2 = r2;
                                    if (interfaceC1879520ytv2 == null) {
                                        return;
                                    }
                                    interfaceC1879520ytv2.LIZ(dynamicTemplateMusic, false);
                                    return;
                                }
                                C1G59.LJIILIIL(c0s6s2, "downloadMusicAlgorithmFile download failed");
                                InterfaceC1879520ytv interfaceC1879520ytv3 = r2;
                                if (interfaceC1879520ytv3 == null) {
                                    return;
                                }
                                interfaceC1879520ytv3.LIZ(dynamicTemplateMusic, false);
                            }
                        };
                        c1900370zRY.LIZIZ(dynamicTemplateMusic.getStickPointMusicAlg());
                        return;
                    }
                }
                C1G59.LIZJ(C428640Gkd.LIZIZ, "requestMusicBeatsInfo music is null failed!!!!");
                NPError nPError = new NPError();
                nPError.setMsg("Music is null");
                requestCallback.onFailure(requestID, templateID, nPError);
            }

            @Override // com.bytedance.creationkit.jni.INPDynamicTemplateDelegate
            public final void requestTransitionInfo(String str, String str2, INPDynamicTemplateResultCallback iNPDynamicTemplateResultCallback) {
                String dynamicTemplateTransition;
                Object obj;
                List<String> dynamic_transitions;
                HashMap<String, CKGenericTemplateFile> file_map;
                CKGenericTemplateFile cKGenericTemplateFile;
                InfiniEditEffectData editPageEffectData;
                DynamicTemplateInfo dynamicTemplateInfo;
                super.requestTransitionInfo(str, str2, iNPDynamicTemplateResultCallback);
                CreationData creationData2 = creationData;
                GenericTemplate genericTemplate2 = genericTemplate;
                Object obj2 = null;
                try {
                    InfiniPackData infiniPackData = (InfiniPackData) CollectionsKt___CollectionsKt.firstOrNull((List) creationData2.getEditorData().getPackData());
                    if (infiniPackData != null && (editPageEffectData = infiniPackData.getEditPageEffectData()) != null && (dynamicTemplateInfo = editPageEffectData.getDynamicTemplateInfo()) != null) {
                        dynamicTemplateTransition = dynamicTemplateInfo.getDynamicTemplateTransition();
                    } else {
                        dynamicTemplateTransition = null;
                    }
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.t.inf.ef.sli9.app30.OptimizeApplyGenericTemplateActionWithProcessKt$createMusicBeatDelegate$1", "getTransitionUrs", "java/lang/Throwable", ProfileManager.VERSION);
                    Object objCreateFailure = ResultKt.createFailure(th);
                    Result.m1866constructorimpl(objCreateFailure);
                    obj = objCreateFailure;
                }
                if (!StringExtKt.isNotNullOrEmpty(dynamicTemplateTransition)) {
                    CKGenericTemplateModel genericTemplateModel = genericTemplate2.getGenericTemplateModel();
                    if (genericTemplateModel != null && (file_map = genericTemplateModel.getFile_map()) != null && (cKGenericTemplateFile = file_map.get("file_info")) != null) {
                        dynamic_transitions = cKGenericTemplateFile.getDynamic_transitions();
                    } else {
                        dynamic_transitions = null;
                    }
                    C428640Gkd c428640Gkd = C428640Gkd.LIZIZ;
                    C1G59.LIZJ(c428640Gkd, "createMusicBeatDelegate dynamic_transitions = " + GsonUtil.toJson(dynamic_transitions));
                    Object obj3 = "";
                    Object obj4 = obj3;
                    if (dynamic_transitions != null) {
                        obj4 = obj3;
                        if (!dynamic_transitions.isEmpty()) {
                            int iNextInt = RandomKt.Random(System.currentTimeMillis()).nextInt(dynamic_transitions.size());
                            C1G59.LIZJ(c428640Gkd, "createMusicBeatDelegate random = " + iNextInt);
                            String str3 = dynamic_transitions.get(iNextInt);
                            InfiniPackData infiniPackData2 = (InfiniPackData) CollectionsKt___CollectionsKt.firstOrNull((List) creationData2.getEditorData().getPackData());
                            obj4 = str3;
                            if (infiniPackData2 != null) {
                                InfiniEditEffectData editPageEffectData2 = infiniPackData2.getEditPageEffectData();
                                obj4 = str3;
                                if (editPageEffectData2 != null) {
                                    DynamicTemplateInfo dynamicTemplateInfo2 = editPageEffectData2.getDynamicTemplateInfo();
                                    obj4 = str3;
                                    if (dynamicTemplateInfo2 != null) {
                                        dynamicTemplateInfo2.setDynamicTemplateTransition(str3);
                                        obj4 = str3;
                                    }
                                }
                            }
                        }
                    }
                    Result.m1866constructorimpl(obj4);
                    obj = obj4;
                    if (!Result.m1872isFailureimpl(obj)) {
                        obj2 = obj;
                    }
                    dynamicTemplateTransition = (String) obj2;
                }
                C428640Gkd c428640Gkd2 = C428640Gkd.LIZIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("requestTransitionInfo transition is ");
                sb.append(dynamicTemplateTransition);
                C1G59.LIZJ(c428640Gkd2, StringBuilderCache.release(sb));
                if (dynamicTemplateTransition != null && dynamicTemplateTransition.length() != 0) {
                    NPDynamicResult nPDynamicResult = new NPDynamicResult(NPDynamicResultType.Transition);
                    nPDynamicResult.setEffectURS(dynamicTemplateTransition);
                    if (iNPDynamicTemplateResultCallback != null) {
                        iNPDynamicTemplateResultCallback.onSuccess(str, str2, nPDynamicResult);
                        return;
                    }
                    return;
                }
                if (iNPDynamicTemplateResultCallback == null) {
                    return;
                }
                NPError nPError = new NPError();
                nPError.setMsg("Transition is empty");
                iNPDynamicTemplateResultCallback.onFailure(str, str2, nPError);
            }
        };
    }

    public static final INPPreprocessAIGCDelegate LIZ(final LifecycleOwner lifecycleOwner, final C0GPW scene, final CreationData creationData, final GenericTemplate genericTemplate, final InterfaceC1876150yoU templateService, final Function2<? super String, ? super Boolean, Unit> function2, boolean z, boolean z2, boolean z3, final C0U6Q c0u6q) {
        AigcTemplateAsyncComponent$createAigcAsyncDelegate$delegate$1 aigcTemplateAsyncComponent$createAigcAsyncDelegate$delegate$1JH;
        C0U8I c0u8i;
        C428430GkI c428430GkIQw0;
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        Intrinsics.checkNotNullParameter(genericTemplate, "genericTemplate");
        Intrinsics.checkNotNullParameter(templateService, "templateService");
        if (z && z2 && C2122308Da.LIZ(genericTemplate) && (c0u8i = C428650Gke.LIZ) != null && (c428430GkIQw0 = c0u8i.qw0()) != null) {
            return c428430GkIQw0;
        }
        if ((ToolAigcTemplateSupportAsync.LIZ() || z3 || ToolsUtilKt.LJ(creationData)) && z && z2) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("createAigcAsyncDelegate aigcTemplateAsyncApi:");
            sb.append(C418880GNv.LIZ);
            ToolsUtilKt.LJI(StringBuilderCache.release(sb));
            InterfaceC428450GkK interfaceC428450GkK = C418880GNv.LIZ;
            if (interfaceC428450GkK != null && (aigcTemplateAsyncComponent$createAigcAsyncDelegate$delegate$1JH = interfaceC428450GkK.JH(lifecycleOwner, scene, creationData, genericTemplate, templateService, function2, z3, c0u6q)) != null) {
                return aigcTemplateAsyncComponent$createAigcAsyncDelegate$delegate$1JH;
            }
        }
        return new INPPreprocessAIGCDelegate(c0u6q, creationData, scene, genericTemplate, templateService, function2, lifecycleOwner) { // from class: com.ss.android.ugc.aweme.tools.infini.effect.slide.apply.OptimizeApplyGenericTemplateActionWithProcessKt$createAigcDelegate$1
            public final AigcMonitor LIZ;
            public final /* synthetic */ CreationData LIZIZ;
            public final /* synthetic */ C0GPW LIZJ;
            public final /* synthetic */ GenericTemplate LIZLLL;
            public final /* synthetic */ InterfaceC1876150yoU LJ;
            public final /* synthetic */ Function2<String, Boolean, Unit> LJFF;
            public final /* synthetic */ LifecycleOwner LJI;

            @Override // com.bytedance.creationkit.jni.INPPreprocessAIGCDelegate
            public final void preparedAIGCTaskIDList(ArrayList<NPAIGCRequestInfo> arrayList) {
                int size;
                AigcMonitor aigcMonitor = this.LIZ;
                if (aigcMonitor != null) {
                    if (arrayList != null) {
                        size = arrayList.size();
                    } else {
                        size = 0;
                    }
                    aigcMonitor.LIZIZ = size;
                }
            }

            @Override // com.bytedance.creationkit.jni.INPPreprocessAIGCDelegate
            public final void cancel(NPAIGCRequestInfo nPAIGCRequestInfo) {
                String requestID;
                AigcMonitor aigcMonitor;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("【AIGC】  AIGC cancel ");
                String templateID = null;
                if (nPAIGCRequestInfo != null) {
                    requestID = nPAIGCRequestInfo.getRequestID();
                } else {
                    requestID = null;
                }
                sb2.append(requestID);
                sb2.append("  ");
                if (nPAIGCRequestInfo != null) {
                    templateID = nPAIGCRequestInfo.getTemplateID();
                }
                sb2.append(templateID);
                C545170LJo.LIZ(StringBuilderCache.release(sb2));
                if (nPAIGCRequestInfo != null && (aigcMonitor = this.LIZ) != null) {
                    String requestID2 = nPAIGCRequestInfo.getRequestID();
                    if (requestID2 == null) {
                        requestID2 = "";
                    }
                    aigcMonitor.LIZ(requestID2);
                }
            }

            @Override // com.bytedance.creationkit.jni.INPPreprocessAIGCDelegate
            public final void start(NPAIGCRequestInfo nPAIGCRequestInfo) {
                String requestID;
                AigcMonitor aigcMonitor;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("【AIGC】  AIGC start ");
                String templateID = null;
                if (nPAIGCRequestInfo != null) {
                    requestID = nPAIGCRequestInfo.getRequestID();
                } else {
                    requestID = null;
                }
                sb2.append(requestID);
                sb2.append("  ");
                if (nPAIGCRequestInfo != null) {
                    templateID = nPAIGCRequestInfo.getTemplateID();
                }
                sb2.append(templateID);
                C545170LJo.LIZ(StringBuilderCache.release(sb2));
                if (nPAIGCRequestInfo != null && (aigcMonitor = this.LIZ) != null) {
                    String requestID2 = nPAIGCRequestInfo.getRequestID();
                    if (requestID2 == null) {
                        requestID2 = "";
                    }
                    aigcMonitor.LIZLLL(requestID2);
                }
            }

            @Override // com.bytedance.creationkit.jni.INPPreprocessAIGCDelegate
            public final boolean checkContentWithAlg(String str, String str2) throws InterruptedException {
                C545170LJo.LIZ("【AIGC】  AIGC checkContentWithAlg");
                LifecycleOwner lifecycleOwner2 = this.LJI;
                if (lifecycleOwner2 == null) {
                    C545170LJo.LIZ("【AIGC】  AIGC checkContentWithAlg true1");
                    return true;
                }
                if (str != null) {
                    try {
                        Function2<String, Boolean, Unit> function22 = this.LJFF;
                        Ref.BooleanRef booleanRef = new Ref.BooleanRef();
                        booleanRef.element = true;
                        CountDownLatch countDownLatch = new CountDownLatch(1);
                        ImageDetectorProcessor.LIZ(lifecycleOwner2, str, new ALambdaS232S0300000_9(booleanRef, (Ref.BooleanRef) countDownLatch, (CountDownLatch) function22, (Function2<? super String, ? super Boolean, Unit>) 93));
                        countDownLatch.await(2000L, TimeUnit.MILLISECONDS);
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("【AIGC】  AIGC checkContentWithAlg valid:");
                        sb2.append(booleanRef.element);
                        C545170LJo.LIZ(StringBuilderCache.release(sb2));
                        return booleanRef.element;
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.inf.ef.sli9.app30.OptimizeApplyGenericTemplateActionWithProcessKt$createAigcDelegate$1", "checkContentWithAlg", "java/lang/Exception", ProfileManager.VERSION);
                        C545170LJo.LIZ("【AIGC】  AIGC checkContentWithAlg true2");
                        return true;
                    }
                }
                C545170LJo.LIZ("【AIGC】  AIGC checkContentWithAlg true3");
                return true;
            }

            @Override // com.bytedance.creationkit.jni.INPPreprocessAIGCDelegate
            public final void finish(NPAIGCRequestInfo nPAIGCRequestInfo, NPError nPError) {
                String requestID;
                AigcMonitor aigcMonitor;
                boolean z4;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("【AIGC】  AIGC finish ");
                String templateID = null;
                if (nPAIGCRequestInfo != null) {
                    requestID = nPAIGCRequestInfo.getRequestID();
                } else {
                    requestID = null;
                }
                sb2.append(requestID);
                sb2.append("  ");
                if (nPAIGCRequestInfo != null) {
                    templateID = nPAIGCRequestInfo.getTemplateID();
                }
                sb2.append(templateID);
                C545170LJo.LIZ(StringBuilderCache.release(sb2));
                if (nPAIGCRequestInfo != null && (aigcMonitor = this.LIZ) != null) {
                    String requestID2 = nPAIGCRequestInfo.getRequestID();
                    if (requestID2 == null) {
                        requestID2 = "";
                    }
                    if (nPError == null) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    aigcMonitor.LIZIZ(requestID2, z4);
                }
            }

            /* JADX WARN: Removed duplicated region for block: B:59:0x0177  */
            @Override // com.bytedance.creationkit.jni.INPPreprocessAIGCDelegate
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void requesetAIGCResults(com.bytedance.creationkit.jni.NPAIGCRequestInfo r33, java.util.ArrayList<com.bytedance.creationkit.jni.NPAIGCSlotInfo> r34, com.bytedance.creationkit.jni.INPPreprocessAIGCCallback r35) {
                /*
                    Method dump skipped, instructions count: 538
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.infini.effect.slide.apply.OptimizeApplyGenericTemplateActionWithProcessKt$createAigcDelegate$1.requesetAIGCResults(com.bytedance.creationkit.jni.NPAIGCRequestInfo, java.util.ArrayList, com.bytedance.creationkit.jni.INPPreprocessAIGCCallback):void");
            }

            /* JADX WARN: Multi-variable type inference failed */
            {
                AigcMonitor aigcMonitor;
                this.LIZIZ = creationData;
                this.LIZJ = scene;
                this.LIZLLL = genericTemplate;
                this.LJ = templateService;
                this.LJFF = function2;
                this.LJI = lifecycleOwner;
                if (c0u6q != null && ((Boolean) ToolAigcTemplatePerformanceMob.LIZ.getValue()).booleanValue()) {
                    aigcMonitor = new AigcMonitor(c0u6q);
                } else {
                    aigcMonitor = null;
                }
                this.LIZ = aigcMonitor;
            }
        };
    }
}
