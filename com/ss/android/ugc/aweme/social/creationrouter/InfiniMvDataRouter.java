package com.ss.android.ugc.aweme.social.creationrouter;

import X.AbstractC677400Qat;
import X.C1876970ypo;
import X.C1876980ypp;
import X.C1879630yu6;
import X.C1880310yvC;
import X.C545170LJo;
import X.C677380Qar;
import X.C677390Qas;
import X.C756160Ted;
import X.C756170Tee;
import X.InterfaceC1876150yoU;
import X.InterfaceC679930Qey;
import android.app.Activity;
import android.content.Intent;
import android.os.Handler;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.creationkit.jni.NPError;
import com.bytedance.creationkit.jni.NPFollowShootParam;
import com.bytedance.creationkit.jni.NPGenericTemplatePreprocessMaterialCallback;
import com.bytedance.creationkit.jni.NPGenericTemplatePresetProcessCallback;
import com.bytedance.creationkit.jni.NPMaterial;
import com.bytedance.creationkit.jni.NPPreprocessInfo;
import com.bytedance.creationkit.jni.NPPreset;
import com.bytedance.creationkit.jni.ResourcePriorityStrategy;
import com.bytedance.ies.ckresource_combined_impl.model.CKGenericTemplateModel;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.services.composer.common.Creation;
import com.ss.android.ugc.aweme.servicimpl.pixelplastic.PixelPlasticAlbumChosenImpl;
import com.ss.android.ugc.aweme.shortvideo.PresetPrepareMaxWaitTimeConfig;
import com.ss.android.ugc.aweme.sticker.template.GenericTemplate;
import com.ss.android.ugc.aweme.utils.FileUtils;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.gamora.editor.effectsticker.utils.AppGenericTemplateService;
import com.ss.ugc.aweme.pixelplastic.PixelRequireMaterial;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS335S0000000_37;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.CancellableContinuation;

/* loaded from: classes32.dex */
public final class InfiniMvDataRouter {
    public final Activity LIZ;
    public final Intent LIZIZ;
    public final Creation LIZJ;
    public final Lazy LIZLLL;
    public final Lazy LJ;
    public InterfaceC679930Qey LJFF;
    public int LJI;
    public boolean LJII;

    public final void LIZIZ() {
        InterfaceC679930Qey interfaceC679930Qey = this.LJFF;
        if (interfaceC679930Qey != null) {
            interfaceC679930Qey.dismiss();
        }
        QmiHandler.removeCallbacksAndMessages2((Handler) this.LJ.getValue(), null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0163  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x01aa  */
    /* JADX WARN: Type inference failed for: r19v1, types: [java.lang.Integer] */
    /* JADX WARN: Type inference failed for: r7v1, types: [java.lang.Integer] */
    /* JADX WARN: Type inference failed for: r7v32, types: [java.lang.Integer] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZLLL() {
        /*
            Method dump skipped, instructions count: 1221
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.social.creationrouter.InfiniMvDataRouter.LIZLLL():void");
    }

    public static C756170Tee LJ(C1879630yu6 c1879630yu6, PixelRequireMaterial requireMaterial) {
        int duration;
        AbstractC677400Qat abstractC677400Qat;
        Intrinsics.checkNotNullParameter(c1879630yu6, "<this>");
        Intrinsics.checkNotNullParameter(requireMaterial, "requireMaterial");
        String path = c1879630yu6.LIZ.LIZ.getPath();
        Intrinsics.checkNotNull(path);
        String path2 = c1879630yu6.LIZ.LIZ.getPath();
        Intrinsics.checkNotNull(path2);
        C756160Ted c756160Ted = c1879630yu6.LIZIZ;
        int i = c756160Ted.LIZ;
        int i2 = c756160Ted.LIZIZ;
        if (C1880310yvC.LIZIZ(c1879630yu6.LIZ)) {
            duration = c1879630yu6.LIZIZ.LJFF;
        } else {
            duration = requireMaterial.getDuration();
        }
        if (C1880310yvC.LIZIZ(c1879630yu6.LIZ)) {
            abstractC677400Qat = C677390Qas.LIZ;
        } else {
            abstractC677400Qat = C677380Qar.LIZ;
        }
        return new C756170Tee(path, path2, requireMaterial.getPrepare(), i, i2, duration, c1879630yu6.LIZIZ.LIZLLL, abstractC677400Qat, null, null, 6408);
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0043  */
    /* JADX WARN: Removed duplicated region for block: B:6:0x000e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static long LIZ(java.util.List r5, java.util.List r6) {
        /*
            boolean r2 = r5 instanceof java.util.Collection
            r4 = 0
            if (r2 == 0) goto L25
            r0 = r5
            java.util.Collection r0 = (java.util.Collection) r0
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto L25
        Le:
            r0 = r5
            java.util.Collection r0 = (java.util.Collection) r0
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto L43
        L17:
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.property.ToolsTemplateLoadingIntervalCommon.LIZ
            java.lang.Object r0 = r0.getValue()
            java.lang.Number r0 = (java.lang.Number) r0
            int r0 = r0.intValue()
        L23:
            long r2 = (long) r0
            return r2
        L25:
            java.util.Iterator r1 = r5.iterator()
        L29:
            boolean r0 = r1.hasNext()
            if (r0 == 0) goto L40
            java.lang.Object r0 = r1.next()
            com.ss.ugc.aweme.pixelplastic.PixelRequireMaterial r0 = (com.ss.ugc.aweme.pixelplastic.PixelRequireMaterial) r0
            boolean r0 = r0.isAigc()
            if (r0 == 0) goto L29
            int r0 = com.ss.android.ugc.aweme.property.ToolsTemplateLoadingIntervalAigc.LIZ()
            goto L23
        L40:
            if (r2 == 0) goto L43
            goto Le
        L43:
            java.util.Iterator r1 = r5.iterator()
        L47:
            boolean r0 = r1.hasNext()
            if (r0 == 0) goto L17
            java.lang.Object r0 = r1.next()
            com.ss.ugc.aweme.pixelplastic.PixelRequireMaterial r0 = (com.ss.ugc.aweme.pixelplastic.PixelRequireMaterial) r0
            boolean r0 = r0.getPrepare()
            if (r0 == 0) goto L47
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
            java.util.Iterator r2 = r6.iterator()
        L62:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L7b
            java.lang.Object r1 = r2.next()
            r0 = r1
            X.0yu6 r0 = (X.C1879630yu6) r0
            X.0yvc r0 = r0.LIZ
            boolean r0 = X.C1880310yvC.LIZIZ(r0)
            if (r0 == 0) goto L62
            r3.add(r1)
            goto L62
        L7b:
            java.util.Iterator r1 = r3.iterator()
        L7f:
            boolean r0 = r1.hasNext()
            if (r0 == 0) goto L91
            java.lang.Object r0 = r1.next()
            X.0yu6 r0 = (X.C1879630yu6) r0
            X.0Ted r0 = r0.LIZIZ
            int r0 = r0.LJFF
            int r4 = r4 + r0
            goto L7f
        L91:
            int r0 = com.ss.android.ugc.aweme.property.ToolsTemplateLoadingIntervalKoutu.LIZ()
            long r2 = (long) r0
            long r0 = (long) r4
            long r2 = r2 * r0
            r0 = 1000(0x3e8, float:1.401E-42)
            long r0 = (long) r0
            long r2 = r2 / r0
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.social.creationrouter.InfiniMvDataRouter.LIZ(java.util.List, java.util.List):long");
    }

    public InfiniMvDataRouter(Activity activity, Intent intent, Creation creation) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(intent, "intent");
        Intrinsics.checkNotNullParameter(creation, "creation");
        this.LIZ = activity;
        this.LIZIZ = intent;
        this.LIZJ = creation;
        this.LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS335S0000000_37.get$arr$(674));
        this.LJ = LazyKt__LazyJVMKt.lazy((InfiniMvDataRouter$handler$2) new Function0<Handler>() { // from class: com.ss.android.ugc.aweme.social.creationrouter.InfiniMvDataRouter$handler$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Handler invoke() {
                TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                QmiHandler.setName2(transmitHandler, "InfiniMvDataRouter$handler$2_invoke");
                return transmitHandler;
            }
        });
    }

    public final void LIZJ(final CancellableContinuation<? super C1876970ypo> cancellableContinuation, final CKGenericTemplateModel cKGenericTemplateModel, final Function0<Unit> function0) {
        if (((InterfaceC1876150yoU) this.LIZLLL.getValue()).isGenericTemplateReady(new GenericTemplate(cKGenericTemplateModel))) {
            function0.invoke();
            C1876970ypo c1876970ypo = new C1876970ypo(true, 0, PixelPlasticAlbumChosenImpl.DownloadResult.HIT_CACHE, CollectionsKt__CollectionsKt.emptyList(), 100, "", 0, 0L, null, null, null, 0L, 7936);
            Result.m1866constructorimpl(c1876970ypo);
            cancellableContinuation.resumeWith(c1876970ypo);
            return;
        }
        final long jCurrentTimeMillis = System.currentTimeMillis();
        ((InterfaceC1876150yoU) this.LIZLLL.getValue()).LJIIIIZZ(new GenericTemplate(cKGenericTemplateModel), ResourcePriorityStrategy.InsertFrontAndPauseRunning, new NPGenericTemplatePresetProcessCallback() { // from class: X.0ypj
            @Override // com.bytedance.creationkit.jni.NPGenericTemplatePresetProcessCallback
            public final void onProgress(float f) {
                super.onProgress(f);
            }

            @Override // com.bytedance.creationkit.jni.NPGenericTemplatePresetProcessCallback
            public final void onFailure(NPError nPError) {
                String msg;
                int code;
                super.onFailure(nPError);
                CancellableContinuation<C1876970ypo> cancellableContinuation2 = cancellableContinuation;
                PixelPlasticAlbumChosenImpl.DownloadResult downloadResult = PixelPlasticAlbumChosenImpl.DownloadResult.DOWNLOAD_FAIL;
                List listEmptyList = CollectionsKt__CollectionsKt.emptyList();
                if (nPError == null || (msg = nPError.getMsg()) == null) {
                    msg = "fail";
                }
                if (nPError != null) {
                    code = nPError.getCode();
                } else {
                    code = -1;
                }
                long jCurrentTimeMillis2 = System.currentTimeMillis();
                long j = jCurrentTimeMillis;
                C1876970ypo c1876970ypo2 = new C1876970ypo(true, 0, downloadResult, listEmptyList, 0, msg, code, jCurrentTimeMillis2 - j, null, Long.valueOf(j), Long.valueOf(System.currentTimeMillis()), 0L, 4864);
                Result.m1866constructorimpl(c1876970ypo2);
                cancellableContinuation2.resumeWith(c1876970ypo2);
            }

            @Override // com.bytedance.creationkit.jni.NPGenericTemplatePresetProcessCallback
            public final void onSuccess(NPPreset nPPreset) {
                super.onSuccess(nPPreset);
                C2268221DjV.LIZ().LJJJLZIJ();
                AppGenericTemplateService.LIZ.LJIIJJI(cKGenericTemplateModel.getTemplate_id(), nPPreset);
                function0.invoke();
                CancellableContinuation<C1876970ypo> cancellableContinuation2 = cancellableContinuation;
                PixelPlasticAlbumChosenImpl.DownloadResult downloadResult = PixelPlasticAlbumChosenImpl.DownloadResult.DOWNLOAD_SUCCESS;
                List listEmptyList = CollectionsKt__CollectionsKt.emptyList();
                long jCurrentTimeMillis2 = System.currentTimeMillis();
                long j = jCurrentTimeMillis;
                C1876970ypo c1876970ypo2 = new C1876970ypo(true, 0, downloadResult, listEmptyList, 100, "", 0, jCurrentTimeMillis2 - j, null, Long.valueOf(j), Long.valueOf(System.currentTimeMillis()), 0L, 4864);
                Result.m1866constructorimpl(c1876970ypo2);
                cancellableContinuation2.resumeWith(c1876970ypo2);
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final C1876980ypp LJFF(CKGenericTemplateModel cKGenericTemplateModel, final List<C756170Tee> list, ArrayList<NPFollowShootParam> arrayList) throws InterruptedException {
        if (!(list instanceof Collection) || !list.isEmpty()) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                if (((C756170Tee) it.next()).LIZJ) {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
                    final Ref.ObjectRef objectRef = new Ref.ObjectRef();
                    objectRef.element = "default";
                    ArrayList arrayList2 = new ArrayList();
                    Iterator<T> it2 = list.iterator();
                    while (it2.hasNext()) {
                        arrayList2.add(new NPMaterial("", ((C756170Tee) it2.next()).LIZIZ));
                    }
                    final CountDownLatch countDownLatch = new CountDownLatch(1);
                    C545170LJo.LIZ("PixelPlasticAlbumChosenImpl preProcessGenericTemplate ing");
                    final Ref.BooleanRef booleanRef2 = new Ref.BooleanRef();
                    long jLIZJ = ((InterfaceC1876150yoU) this.LIZLLL.getValue()).LIZJ(new GenericTemplate(cKGenericTemplateModel), arrayList2, arrayList, new NPGenericTemplatePreprocessMaterialCallback() { // from class: X.0ytW
                        @Override // com.bytedance.creationkit.jni.NPGenericTemplatePreprocessMaterialCallback
                        public final void onProgress(float f) {
                            super.onProgress(f);
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("PixelPlasticAlbumChosenImpl onSuccess preProcessGenericTemplate onProgress ");
                            sb.append(f);
                            C545170LJo.LIZ(StringBuilderCache.release(sb));
                        }

                        /* JADX WARN: Type inference failed for: r0v5, types: [T, java.lang.String] */
                        @Override // com.bytedance.creationkit.jni.NPGenericTemplatePreprocessMaterialCallback
                        public final void onFailure(ArrayList<NPMaterial> arrayList3, NPError nPError) {
                            String msg;
                            super.onFailure(arrayList3, nPError);
                            C545170LJo.LIZ("PixelPlasticAlbumChosenImpl preProcessGenericTemplate onFailure");
                            booleanRef.element = false;
                            Ref.ObjectRef<String> objectRef2 = objectRef;
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("onFailure, error is ");
                            if (nPError != null) {
                                msg = nPError.getMsg();
                            } else {
                                msg = null;
                            }
                            sb.append(msg);
                            objectRef2.element = StringBuilderCache.release(sb);
                            booleanRef2.element = true;
                            countDownLatch.countDown();
                        }

                        /* JADX WARN: Type inference failed for: r1v3, types: [T, java.lang.Object, java.lang.String] */
                        @Override // com.bytedance.creationkit.jni.NPGenericTemplatePreprocessMaterialCallback
                        public final void onSuccess(boolean z, ArrayList<NPMaterial> arrayList3) {
                            String preprocessFailMsg;
                            super.onSuccess(z, arrayList3);
                            C545170LJo.LIZ("PixelPlasticAlbumChosenImpl onSuccess preProcessGenericTemplate");
                            Ref.BooleanRef booleanRef3 = booleanRef;
                            booleanRef3.element = true;
                            if (arrayList3 != null) {
                                List<C756170Tee> list2 = list;
                                Ref.ObjectRef<String> objectRef2 = objectRef;
                                Iterator<NPMaterial> it3 = arrayList3.iterator();
                                int i = 0;
                                while (it3.hasNext()) {
                                    NPMaterial next = it3.next();
                                    int i2 = i + 1;
                                    if (i < 0) {
                                        CollectionsKt__CollectionsKt.throwIndexOverflow();
                                    }
                                    NPMaterial nPMaterial = next;
                                    C756170Tee c756170Tee = (C756170Tee) CollectionsKt___CollectionsKt.getOrNull(list2, i);
                                    if (c756170Tee != null && c756170Tee.LIZJ) {
                                        if (nPMaterial.getPreprocessInfo() != null) {
                                            if (nPMaterial.getPreprocessInfo().getPreprocessType() != NPPreprocessInfo.NPPreprocessType.Matting) {
                                                if (FileUtils.LIZ(nPMaterial.getPreprocessInfo().getPreprocessMaterialPath())) {
                                                    String preprocessMaterialPath = nPMaterial.getPreprocessInfo().getPreprocessMaterialPath();
                                                    Intrinsics.checkNotNullExpressionValue(preprocessMaterialPath, "getPreprocessMaterialPath(...)");
                                                    c756170Tee.LIZLLL = preprocessMaterialPath;
                                                } else {
                                                    booleanRef3.element = false;
                                                    objectRef2.element = "preprocessInfo exist, but file do not exist";
                                                }
                                            }
                                        } else {
                                            booleanRef3.element = false;
                                            objectRef2.element = "preprocessInfo is null";
                                        }
                                    }
                                    NPPreprocessInfo preprocessInfo = nPMaterial.getPreprocessInfo();
                                    if (preprocessInfo != null) {
                                        preprocessFailMsg = preprocessInfo.getPreprocessFailMsg();
                                    } else {
                                        preprocessFailMsg = null;
                                    }
                                    if (!TextUtils.isEmpty(preprocessFailMsg)) {
                                        booleanRef3.element = false;
                                        ?? preprocessFailMsg2 = nPMaterial.getPreprocessInfo().getPreprocessFailMsg();
                                        Intrinsics.checkNotNullExpressionValue(preprocessFailMsg2, "getPreprocessFailMsg(...)");
                                        objectRef2.element = preprocessFailMsg2;
                                        StringBuilder sb = StringBuilderCache.get();
                                        sb.append("PixelPlasticAlbumChosenImpl onSuccess ，but has error info, ");
                                        sb.append(objectRef2.element);
                                        C545170LJo.LIZ(StringBuilderCache.release(sb));
                                    }
                                    i = i2;
                                }
                            }
                            booleanRef2.element = true;
                            countDownLatch.countDown();
                        }
                    });
                    countDownLatch.await(PresetPrepareMaxWaitTimeConfig.getValue(), TimeUnit.MILLISECONDS);
                    if (!booleanRef2.element) {
                        C545170LJo.LIZ("PixelPlasticAlbumChosenImpl invoke cancelPreProcessGenericTemplate start");
                        ((InterfaceC1876150yoU) this.LIZLLL.getValue()).LJFF(jLIZJ, new GenericTemplate(cKGenericTemplateModel), true);
                        C545170LJo.LIZ("PixelPlasticAlbumChosenImpl invoke cancelPreProcessGenericTemplate end");
                    }
                    return new C1876980ypp(true, booleanRef.element, System.currentTimeMillis() - jCurrentTimeMillis, (String) objectRef.element);
                }
            }
        }
        C545170LJo.LIZ("PixelPlasticAlbumChosenImpl tryPrepareMaterialForPreset needPrePare=false");
        return new C1876980ypp(false, true, 0L, "");
    }
}
