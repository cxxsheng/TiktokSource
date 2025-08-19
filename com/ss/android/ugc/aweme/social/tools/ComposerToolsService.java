package com.ss.android.ugc.aweme.social.tools;

import X.C0G4C;
import X.C0G4E;
import X.C0G55;
import X.C0GDR;
import X.C0L7E;
import X.C0L7F;
import X.C1148530fsu;
import X.C1278650jGm;
import X.C1775980wCv;
import X.C1776050wD2;
import X.C1867940ybF;
import X.C1898770zOy;
import X.C1FNK;
import X.C677850Qbc;
import X.C782280Uff;
import X.CallableC413680G3v;
import X.InterfaceC1148510fss;
import X.InterfaceC683340QkT;
import Y.ACallableS2S1000000_9;
import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ilasdk.internal.ILASDKImpl;
import com.bytedance.ilasdk.jni.ILASDKDouyin;
import com.bytedance.ilasdk.jni.Search;
import com.bytedance.ilasdk.jni.SearchTypeEx;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.album.ilasdk.ILAScanRepo;
import com.ss.android.ugc.aweme.album.settings.ILAReverseExp;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.framework.services.dyext.AsyncService;
import com.ss.android.ugc.aweme.log.ToolsLogBusiness;
import com.ss.android.ugc.aweme.property.AlbumSearchConfig;
import com.ss.android.ugc.aweme.services.AsyncAVService;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.composer.IComposerToolsService;
import com.ss.android.ugc.aweme.services.composer.common.Creation;
import com.ss.android.ugc.aweme.services.composer.common.StartPage;
import com.ss.android.ugc.aweme.services.composer.edit.EditComposerCompat;
import com.ss.android.ugc.aweme.services.composer.tools.CheckResult;
import com.ss.android.ugc.aweme.services.composer.tools.IEffectCheckerResult;
import com.ss.android.ugc.aweme.services.social.composer.VideoComposer;
import com.ss.android.ugc.aweme.setting.EditServiceEnterInfiniBlockConfig;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.android.ugc.aweme.social.tools.ComposerToolsService;
import com.ss.android.ugc.aweme.social.tools.EffectCheckerImpl;
import com.ss.android.ugc.aweme.social.util.ComposerTarget;
import com.ss.android.ugc.effectmanager.common.task.ExceptionResult;
import com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListener;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.ugc.aweme.canvas.Canvas;
import com.ss.ugc.aweme.creation.BizData;
import com.ss.ugc.aweme.creation.base.Segment;
import com.ss.ugc.aweme.images.Image;
import com.ss.ugc.aweme.images.ImageAlbum;
import com.ss.ugc.aweme.importmodel.Import;
import com.ss.ugc.aweme.importmodel.ImportModel;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Callable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS305S0000000_9;
import kotlin.jvm.internal.ALambdaS150S1100000_25;
import kotlin.jvm.internal.ALambdaS900S0100000_16;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public final class ComposerToolsService implements IComposerToolsService {
    public static final ComposerToolsService LIZLLL = new ComposerToolsService();
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS305S0000000_9.get$arr$(596));
    public final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS305S0000000_9.get$arr$(595));
    public final Map<String, Effect> LIZJ = Collections.synchronizedMap(new LinkedHashMap());

    @Override // com.ss.android.ugc.aweme.services.composer.IComposerToolsService
    public final void prefetchFaceResource(final IFetchEffectListener effectListener) {
        Intrinsics.checkNotNullParameter(effectListener, "effectListener");
        ((ComposerEffectChecker) this.LIZ.getValue()).LIZ(C0G4C.LIZIZ, new IFetchEffectListener() { // from class: X.0G3I
            @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListener
            public final void onStart(Effect effect) {
                effectListener.onStart(effect);
            }

            @Override // com.ss.android.ugc.effectmanager.common.task.IEffectPlatformBaseListener
            public final void onSuccess(Effect effect) {
                effectListener.onSuccess(effect);
            }

            @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListener
            public final void onFail(Effect effect, ExceptionResult e) {
                Intrinsics.checkNotNullParameter(e, "e");
                effectListener.onFail(effect, e);
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.services.composer.IComposerToolsService
    public final boolean checkCanShowAlbumSearch(int i) {
        if (ILAReverseExp.LIZ()) {
            return false;
        }
        if (!AlbumSearchConfig.LIZ().LJIIIIZZ()) {
            return true;
        }
        if (!AlbumSearchConfig.LIZ().LIZJ()) {
            return false;
        }
        if (ILAScanRepo.LJFF() || ILAScanRepo.LIZLLL() >= AlbumSearchConfig.LIZ().LJFF()) {
            return true;
        }
        if (AlbumSearchConfig.LIZ().LJ() > 0 && ILAScanRepo.LIZJ() >= AlbumSearchConfig.LIZ().LJ()) {
            return true;
        }
        if (i <= 0 || ILAScanRepo.LJ() <= i) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.services.composer.IComposerToolsService
    public final void hookAfterCreationInit(Creation creation) throws IllegalAccessException, IllegalArgumentException {
        String page;
        List<Image> contents;
        boolean z;
        boolean z2;
        String shootWay;
        List<Segment> segments;
        List<ImportModel> contents2;
        String shootWay2;
        Intrinsics.checkNotNullParameter(creation, "creation");
        ToolsLogBusiness.ComposerScheme composerScheme = ToolsLogBusiness.ComposerScheme.LIZIZ;
        ToolsLogUtil.e(composerScheme, "[creationHook] start!");
        StartPage startPage = creation.getStartPage();
        String shootWay3 = null;
        if (startPage != null) {
            page = startPage.getPage();
        } else {
            page = null;
        }
        if (Intrinsics.areEqual(page, "publish")) {
            ToolsLogUtil.e(composerScheme, "[creationHook] skip slient publish end!");
            return;
        }
        ToolsLogUtil.e(composerScheme, "[transVideoComposer] check start!");
        VideoComposer oldEditor = creation.getOldEditor();
        if (oldEditor != null && !C0L7E.LIZ(oldEditor, ComposerTarget.EDIT_PAGE)) {
            EditServiceEnterInfiniBlockConfig editServiceEnterInfiniBlockConfig = EditServiceEnterInfiniBlockConfig.INSTANCE;
            BizData bizData = creation.getBizData();
            if (bizData != null) {
                shootWay2 = bizData.getShootWay();
            } else {
                shootWay2 = null;
            }
            if (editServiceEnterInfiniBlockConfig.canEnterInfini(shootWay2)) {
                ToolsLogUtil.e(composerScheme, "[transVideoComposer] start!");
                C0L7E.LIZIZ(creation, oldEditor);
                ToolsLogUtil.e(composerScheme, "[transVideoComposer] end!");
            }
        }
        ToolsLogUtil.e(composerScheme, "[transVideoComposer] check end!");
        ToolsLogUtil.e(composerScheme, "[transEditComposer] check start!");
        EditComposerCompat editor = creation.getEditor();
        if (editor != null) {
            ImageAlbum imageAlbum = editor.getImageAlbum();
            if (imageAlbum != null) {
                contents = imageAlbum.getContents();
            } else {
                contents = null;
            }
            boolean z3 = false;
            if (contents != null && !contents.isEmpty()) {
                z = false;
            } else {
                z = true;
            }
            boolean z4 = !z;
            if (editor != null) {
                Import r0 = editor.getImport();
                if (r0 != null && (contents2 = r0.getContents()) != null && !contents2.isEmpty()) {
                    z2 = false;
                } else {
                    z2 = true;
                }
                boolean z5 = !z2;
                if (editor != null) {
                    Canvas canvas = editor.getCanvas();
                    if (canvas == null || (segments = canvas.getSegments()) == null || segments.isEmpty()) {
                        z3 = true;
                    }
                    boolean z6 = !z3;
                    if (editor != null && (z4 || z5 || z6)) {
                        EditServiceEnterInfiniBlockConfig editServiceEnterInfiniBlockConfig2 = EditServiceEnterInfiniBlockConfig.INSTANCE;
                        BizData bizData2 = creation.getBizData();
                        if (bizData2 != null && (shootWay = bizData2.getShootWay()) != null) {
                            shootWay3 = shootWay;
                        } else {
                            BizData bizData3 = editor.getBizData();
                            if (bizData3 != null) {
                                shootWay3 = bizData3.getShootWay();
                            }
                        }
                        if (editServiceEnterInfiniBlockConfig2.canEnterInfini(shootWay3)) {
                            ToolsLogUtil.e(composerScheme, "[transEditComposer] start!");
                            C0L7F.LIZ(creation, editor);
                            ToolsLogUtil.e(composerScheme, "[transEditComposer] end!");
                        }
                    }
                }
            }
        }
        ToolsLogUtil.e(composerScheme, "[transEditComposer] check end!");
        ToolsLogUtil.e(composerScheme, "[creationHook] end!");
    }

    @Override // com.ss.android.ugc.aweme.services.composer.IComposerToolsService
    public final void deleteCachedVideoPath(Activity activity, String scene) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(scene, "scene");
        Task.callInBackground(new ACallableS2S1000000_9(scene, 4));
    }

    @Override // com.ss.android.ugc.aweme.services.composer.IComposerToolsService
    public final IComposerToolsService.ICreativeToast showToast(Activity activity, String text) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(text, "text");
        C677850Qbc c677850Qbc = new C677850Qbc();
        c677850Qbc.LIZ.LIZ = text;
        final InterfaceC683340QkT interfaceC683340QkTLIZ = CreativeStyleToastFactory.LIZ(activity, c677850Qbc);
        interfaceC683340QkTLIZ.show();
        return new IComposerToolsService.ICreativeToast() { // from class: X.0fsr
            @Override // com.ss.android.ugc.aweme.services.composer.IComposerToolsService.ICreativeToast
            public final void hide() {
                interfaceC683340QkTLIZ.hide();
            }

            @Override // com.ss.android.ugc.aweme.services.composer.IComposerToolsService.ICreativeToast
            public final void show() {
                interfaceC683340QkTLIZ.show();
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.services.composer.IComposerToolsService
    public final void preloadEffectResource(String scene, String effectID) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(effectID, "effectID");
        if (this.LIZJ.containsKey(scene)) {
            ComposerEffectChecker composerEffectChecker = (ComposerEffectChecker) this.LIZ.getValue();
            if (((C0GDR) composerEffectChecker.LIZ.getValue()).LJIJI(this.LIZJ.get(scene))) {
                return;
            }
        }
        Task.callInBackground(new CallableC413680G3v(this, effectID, new ALambdaS150S1100000_25(this, scene, 12)));
    }

    @Override // com.ss.android.ugc.aweme.services.composer.IComposerToolsService
    public final void albumSearchPreSplit(String text, int i) {
        Intrinsics.checkNotNullParameter(text, "text");
        Context context = AppContextManager.INSTANCE.getApplicationContext();
        Intrinsics.checkNotNullParameter(context, "context");
        ILASDKImpl iLASDKImpl = C1776050wD2.LIZ;
        iLASDKImpl.getClass();
        ILASDKImpl.LJIILJJIL(context);
        C1278650jGm dependency = C1278650jGm.LIZ;
        Intrinsics.checkNotNullParameter(dependency, "dependency");
        iLASDKImpl.getClass();
        if (ILASDKImpl.LJIILJJIL(null)) {
            ILASDKDouyin.UpdateABSettingDelegate(new C1775980wCv(dependency));
        }
        C1148530fsu c1148530fsu = InterfaceC1148510fss.LIZ;
        SearchTypeEx type = C782280Uff.LIZ(Integer.valueOf(i));
        c1148530fsu.getClass();
        Intrinsics.checkNotNullParameter(type, "type");
        iLASDKImpl.getClass();
        if (ILASDKImpl.LJIILJJIL(null)) {
            ILASDKDouyin.UpdateNetworkDelegate(C1867940ybF.LIZIZ.LIZ());
            Search.PreSplitText(text, type);
        }
    }

    public static String LIZIZ(String str, Bitmap bitmap, String str2) throws IOException {
        String absolutePath;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(C1FNK.LIZJ.LIZ);
        sb.append('/');
        sb.append(str);
        File fileLIZ = C1898770zOy.LIZ(StringBuilderCache.release(sb), false);
        if (!fileLIZ.exists()) {
            fileLIZ.mkdirs();
        }
        File fileLIZJ = C1898770zOy.LIZJ(fileLIZ, str2);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(fileLIZJ);
        FileOutputStream fileOutputStreamLJ = null;
        try {
            try {
                fileOutputStreamLJ = C1898770zOy.LJ(fileLIZJ);
                bitmap.compress(Bitmap.CompressFormat.JPEG, 100, fileOutputStreamLJ);
                fileOutputStreamLJ.flush();
            } catch (IOException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.so.t.ComposerToolsService", "transformBitmapToJPEG", "java/io/IOException", ProfileManager.VERSION);
                absolutePath = "";
                if (0 != 0) {
                }
            }
            if (bitmap.getHeight() > 16384) {
                BitmapFactory.Options options = new BitmapFactory.Options();
                options.inSampleSize = 2;
                Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile(fileLIZJ.getAbsolutePath(), options);
                Intrinsics.checkNotNullExpressionValue(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile, "decodeFile(...)");
                String strLIZIZ = LIZIZ(str, bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile, str2);
                fileOutputStreamLJ.close();
                return strLIZIZ;
            }
            absolutePath = fileLIZJ.getAbsolutePath();
            Intrinsics.checkNotNull(absolutePath);
            fileOutputStreamLJ.close();
            return absolutePath;
        } catch (Throwable th) {
            if (0 != 0) {
                fileOutputStreamLJ.close();
            }
            throw th;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r14v0, types: [X.0G57] */
    /* JADX WARN: Type inference failed for: r6v0, types: [X.0G56] */
    @Override // com.ss.android.ugc.aweme.services.composer.IComposerToolsService
    public final void checkFaceImage(Effect effect, String imagePath, IFetchEffectListener iFetchEffectListener, final IEffectCheckerResult checkListener, final Function0<Boolean> function0) {
        Object next;
        final C0G4E c0g4e;
        Intrinsics.checkNotNullParameter(imagePath, "imagePath");
        Intrinsics.checkNotNullParameter(checkListener, "checkListener");
        final ?? r14 = new IEffectCheckerResult() { // from class: X.0G57
            @Override // com.ss.android.ugc.aweme.services.composer.tools.IEffectCheckerResult
            public final void onStart() {
                Function0<Boolean> function02 = function0;
                if (function02 != null && function02.invoke().booleanValue()) {
                    return;
                }
                C1G59.LJIILJJIL(C418110GKw.LIZIZ, "ComposerToolsService", "startLocalCheck: real check start");
                checkListener.onStart();
            }

            @Override // com.ss.android.ugc.aweme.services.composer.tools.IEffectCheckerResult
            public final void onError(Exception exc, Integer num) {
                Function0<Boolean> function02 = function0;
                if (function02 != null && function02.invoke().booleanValue()) {
                    return;
                }
                checkListener.onError(exc, num);
            }

            @Override // com.ss.android.ugc.aweme.services.composer.tools.IEffectCheckerResult
            public final void onResult(List<Integer> validIndices, List<Integer> invalidIndices, List<? extends CheckResult> results) {
                Intrinsics.checkNotNullParameter(validIndices, "validIndices");
                Intrinsics.checkNotNullParameter(invalidIndices, "invalidIndices");
                Intrinsics.checkNotNullParameter(results, "results");
                Function0<Boolean> function02 = function0;
                if (function02 != null && function02.invoke().booleanValue()) {
                    return;
                }
                checkListener.onResult(validIndices, invalidIndices, results);
            }
        };
        final EffectCheckerImpl effectCheckerImpl = (EffectCheckerImpl) this.LIZIZ.getValue();
        EffectCheckerImpl.CheckItem item = EffectCheckerImpl.CheckItem.FACE_DETECT;
        List imagePaths = CollectionsKt__CollectionsJVMKt.listOf(imagePath);
        effectCheckerImpl.getClass();
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(imagePaths, "imagePaths");
        Iterator<T> it = effectCheckerImpl.LIZIZ.iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (((Pair) next).getFirst() == item) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        Pair pair = (Pair) next;
        if (pair != null && (c0g4e = (C0G4E) pair.getSecond()) != 0) {
            final long jCurrentTimeMillis = System.currentTimeMillis();
            c0g4e.LIZIZ(effect, imagePaths, new C0G55(effectCheckerImpl, c0g4e, jCurrentTimeMillis, iFetchEffectListener), new IEffectCheckerResult() { // from class: X.0G56
                @Override // com.ss.android.ugc.aweme.services.composer.tools.IEffectCheckerResult
                public final void onStart() {
                    r14.onStart();
                }

                @Override // com.ss.android.ugc.aweme.services.composer.tools.IEffectCheckerResult
                public final void onError(Exception exc, Integer num) {
                    String message;
                    EffectCheckerImpl effectCheckerImpl2 = effectCheckerImpl;
                    c0g4e.LIZ();
                    int iOrdinal = EffectCheckerImpl.Step.DETEACT.ordinal();
                    if (exc != null) {
                        message = exc.getMessage();
                    } else {
                        message = null;
                    }
                    long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                    effectCheckerImpl2.getClass();
                    EffectCheckerImpl.LIZ(0, "aweme-face-detect-model", num, iOrdinal, message, jCurrentTimeMillis2);
                    r14.onError(exc, num);
                }

                @Override // com.ss.android.ugc.aweme.services.composer.tools.IEffectCheckerResult
                public final void onResult(List<Integer> validIndices, List<Integer> invalidIndices, List<? extends CheckResult> results) {
                    Intrinsics.checkNotNullParameter(validIndices, "validIndices");
                    Intrinsics.checkNotNullParameter(invalidIndices, "invalidIndices");
                    Intrinsics.checkNotNullParameter(results, "results");
                    EffectCheckerImpl effectCheckerImpl2 = effectCheckerImpl;
                    c0g4e.LIZ();
                    int iOrdinal = EffectCheckerImpl.Step.DETEACT.ordinal();
                    long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                    effectCheckerImpl2.getClass();
                    EffectCheckerImpl.LIZ(1, "aweme-face-detect-model", 0, iOrdinal, null, jCurrentTimeMillis2);
                    r14.onResult(validIndices, invalidIndices, results);
                }
            }, function0);
        }
    }

    @Override // com.ss.android.ugc.aweme.services.composer.IComposerToolsService
    public final void produceVideoWithPicture(final Activity activity, final String scene, final Bitmap inputImageBitmap, final String effectID, final boolean z, final IComposerToolsService.VideoConfig videoConfig, final IComposerToolsService.MonitorParams monitorParams, final IComposerToolsService.ProduceVideoCallback callback) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(inputImageBitmap, "inputImageBitmap");
        Intrinsics.checkNotNullParameter(effectID, "effectID");
        Intrinsics.checkNotNullParameter(videoConfig, "videoConfig");
        Intrinsics.checkNotNullParameter(monitorParams, "monitorParams");
        Intrinsics.checkNotNullParameter(callback, "callback");
        AsyncService<IExternalService> asyncServiceAsyncSpi = IExternalService.Companion.asyncSpi(null);
        asyncServiceAsyncSpi.withDialog(activity);
        asyncServiceAsyncSpi.execute(new Function1<IExternalService, Unit>() { // from class: com.ss.android.ugc.aweme.social.tools.ComposerToolsService.produceVideoWithPicture.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(IExternalService iExternalService) {
                final IExternalService execute = iExternalService;
                Intrinsics.checkNotNullParameter(execute, "$this$execute");
                final Activity activity2 = activity;
                final String str = scene;
                final boolean z2 = z;
                final ComposerToolsService composerToolsService = this;
                final String str2 = effectID;
                final IComposerToolsService.VideoConfig videoConfig2 = videoConfig;
                final IComposerToolsService.MonitorParams monitorParams2 = monitorParams;
                final Bitmap bitmap = inputImageBitmap;
                final IComposerToolsService.ProduceVideoCallback produceVideoCallback = callback;
                execute.asyncService(activity2, str, new IExternalService.ServiceLoadCallback() { // from class: com.ss.android.ugc.aweme.social.tools.ComposerToolsService.produceVideoWithPicture.1.1
                    @Override // com.ss.android.ugc.aweme.services.IExternalService.ServiceLoadCallback
                    public final void onDismiss() {
                        IExternalService.ServiceLoadCallback.DefaultImpls.onDismiss(this);
                    }

                    @Override // com.ss.android.ugc.aweme.services.IExternalService.ServiceLoadCallback
                    public final void onFailed() {
                        IExternalService.ServiceLoadCallback.DefaultImpls.onFailed(this);
                    }

                    @Override // com.ss.android.ugc.aweme.services.IExternalService.ServiceLoadCallback
                    public final void onOK() {
                        IExternalService.ServiceLoadCallback.DefaultImpls.onOK(this);
                    }

                    @Override // com.ss.android.ugc.aweme.services.IExternalService.ServiceLoadCallback
                    public final void onLoad(AsyncAVService service, long j) {
                        Effect effect;
                        String unzipPath;
                        final String unzipPath2;
                        Intrinsics.checkNotNullParameter(service, "service");
                        final long jCurrentTimeMillis = System.currentTimeMillis();
                        if (!z2) {
                            execute.imService().preloadAvEnv();
                        }
                        final EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                        ComposerToolsService composerToolsService2 = composerToolsService;
                        Intrinsics.checkNotNull(eventMapBuilderNewBuilder);
                        String str3 = str;
                        String str4 = str2;
                        IComposerToolsService.VideoConfig videoConfig3 = videoConfig2;
                        IComposerToolsService.MonitorParams monitorParams3 = monitorParams2;
                        composerToolsService2.getClass();
                        eventMapBuilderNewBuilder.appendParam(Scene.SCENE_SERVICE, str3);
                        eventMapBuilderNewBuilder.appendParam("effect_id", str4);
                        eventMapBuilderNewBuilder.appendParam("scroll_time_per_page", videoConfig3.getScrollTimePerPage());
                        eventMapBuilderNewBuilder.appendParam("bitrate", videoConfig3.getBitrate());
                        eventMapBuilderNewBuilder.appendParam("fps", videoConfig3.getFps());
                        eventMapBuilderNewBuilder.appendParam("aspect_ratio", Float.valueOf(videoConfig3.getAspectRatio()));
                        eventMapBuilderNewBuilder.appendParam("output_video_width", 1080);
                        eventMapBuilderNewBuilder.appendParam("output_video_height", 1920);
                        eventMapBuilderNewBuilder.appendParam("output_video_duration", videoConfig3.getVideoTime());
                        eventMapBuilderNewBuilder.appendParam(monitorParams3.getExtras());
                        if (composerToolsService.LIZJ.get(str) != null && (effect = composerToolsService.LIZJ.get(str)) != null && (unzipPath = effect.getUnzipPath()) != null && unzipPath.length() > 0) {
                            if (((C0GDR) ((ComposerEffectChecker) composerToolsService.LIZ.getValue()).LIZ.getValue()).LJIJI(composerToolsService.LIZJ.get(str))) {
                                eventMapBuilderNewBuilder.appendParam("effect_cache_hit", 1);
                                eventMapBuilderNewBuilder.appendParam("effect_download_success", 1);
                                Effect effect2 = composerToolsService.LIZJ.get(str);
                                if (effect2 != null) {
                                    unzipPath2 = effect2.getUnzipPath();
                                } else {
                                    unzipPath2 = null;
                                }
                                final ComposerToolsService composerToolsService3 = composerToolsService;
                                final Activity activity3 = activity2;
                                final String str5 = str;
                                final Bitmap bitmap2 = bitmap;
                                final boolean z3 = z2;
                                final IComposerToolsService.VideoConfig videoConfig4 = videoConfig2;
                                final IComposerToolsService.ProduceVideoCallback produceVideoCallback2 = produceVideoCallback;
                                final IComposerToolsService.MonitorParams monitorParams4 = monitorParams2;
                                Task.callInBackground(new Callable() { // from class: X.0fsq
                                    @Override // java.util.concurrent.Callable
                                    public final Object call() throws Throwable {
                                        ComposerToolsService composerToolsService4 = composerToolsService3;
                                        Activity activity4 = activity3;
                                        String str6 = str5;
                                        Bitmap bitmap3 = bitmap2;
                                        String str7 = unzipPath2;
                                        Intrinsics.checkNotNull(str7);
                                        boolean z4 = z3;
                                        IComposerToolsService.VideoConfig videoConfig5 = videoConfig4;
                                        IComposerToolsService.ProduceVideoCallback produceVideoCallback3 = produceVideoCallback2;
                                        String name = monitorParams4.getName();
                                        EventMapBuilder eventMapBuilder = eventMapBuilderNewBuilder;
                                        Intrinsics.checkNotNull(eventMapBuilder);
                                        composerToolsService4.LIZ(activity4, str6, bitmap3, str7, z4, videoConfig5, produceVideoCallback3, name, eventMapBuilder, jCurrentTimeMillis);
                                        return Unit.INSTANCE;
                                    }
                                });
                                return;
                            }
                        }
                        eventMapBuilderNewBuilder.appendParam("effect_cache_hit", 0);
                        final long jCurrentTimeMillis2 = System.currentTimeMillis();
                        final ComposerToolsService composerToolsService4 = composerToolsService;
                        String str6 = str2;
                        final String str7 = str;
                        final Activity activity4 = activity2;
                        final Bitmap bitmap3 = bitmap;
                        final boolean z4 = z2;
                        final IComposerToolsService.VideoConfig videoConfig5 = videoConfig2;
                        final IComposerToolsService.ProduceVideoCallback produceVideoCallback3 = produceVideoCallback;
                        final IComposerToolsService.MonitorParams monitorParams5 = monitorParams2;
                        Function1<Effect, Unit> function1 = new Function1<Effect, Unit>() { // from class: com.ss.android.ugc.aweme.social.tools.ComposerToolsService$produceVideoWithPicture$1$1$onLoad$2
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Unit invoke(Effect effect3) throws Throwable {
                                Effect effect4 = effect3;
                                if (effect4 != null && effect4.getUnzipPath().length() > 0 && ((C0GDR) ((ComposerEffectChecker) composerToolsService4.LIZ.getValue()).LIZ.getValue()).LJIJI(effect4)) {
                                    eventMapBuilderNewBuilder.appendParam("effect_download_success", 1);
                                    eventMapBuilderNewBuilder.appendParam("effect_download_cost", System.currentTimeMillis() - jCurrentTimeMillis2);
                                    Map<String, Effect> map = composerToolsService4.LIZJ;
                                    Intrinsics.checkNotNullExpressionValue(map, "access$getEffectOfScenes$p(...)");
                                    map.put(str7, effect4);
                                    ComposerToolsService composerToolsService5 = composerToolsService4;
                                    Activity activity5 = activity4;
                                    String str8 = str7;
                                    Bitmap bitmap4 = bitmap3;
                                    String unzipPath3 = effect4.getUnzipPath();
                                    boolean z5 = z4;
                                    IComposerToolsService.VideoConfig videoConfig6 = videoConfig5;
                                    IComposerToolsService.ProduceVideoCallback produceVideoCallback4 = produceVideoCallback3;
                                    String name = monitorParams5.getName();
                                    EventMapBuilder eventMapBuilder = eventMapBuilderNewBuilder;
                                    Intrinsics.checkNotNull(eventMapBuilder);
                                    composerToolsService5.LIZ(activity5, str8, bitmap4, unzipPath3, z5, videoConfig6, produceVideoCallback4, name, eventMapBuilder, jCurrentTimeMillis);
                                } else {
                                    eventMapBuilderNewBuilder.appendParam("effect_download_success", 0);
                                    eventMapBuilderNewBuilder.appendParam("error_description", "特效包下载失败");
                                    eventMapBuilderNewBuilder.appendParam("success", 0);
                                    produceVideoCallback3.onFail("特效包下载失败");
                                    ComposerToolsService composerToolsService6 = composerToolsService4;
                                    String name2 = monitorParams5.getName();
                                    EventMapBuilder eventMapBuilder2 = eventMapBuilderNewBuilder;
                                    Intrinsics.checkNotNull(eventMapBuilder2);
                                    composerToolsService6.getClass();
                                    CreativeMonitorExperiment.LJII(name2, new ALambdaS900S0100000_16(eventMapBuilder2, 780));
                                }
                                return Unit.INSTANCE;
                            }
                        };
                        composerToolsService4.getClass();
                        Task.callInBackground(new CallableC413680G3v(composerToolsService4, str6, function1));
                    }
                });
                return Unit.INSTANCE;
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:17:0x011d  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x01b1  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x01b7  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x01dd  */
    /* JADX WARN: Type inference failed for: r10v1, types: [java.util.ArrayList, java.util.List] */
    /* JADX WARN: Type inference failed for: r10v3 */
    /* JADX WARN: Type inference failed for: r10v8, types: [java.lang.String] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ(android.app.Activity r29, java.lang.String r30, android.graphics.Bitmap r31, java.lang.String r32, boolean r33, final com.ss.android.ugc.aweme.services.composer.IComposerToolsService.VideoConfig r34, final com.ss.android.ugc.aweme.services.composer.IComposerToolsService.ProduceVideoCallback r35, final java.lang.String r36, final com.ss.android.ugc.aweme.app.event.EventMapBuilder r37, final long r38) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 835
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.social.tools.ComposerToolsService.LIZ(android.app.Activity, java.lang.String, android.graphics.Bitmap, java.lang.String, boolean, com.ss.android.ugc.aweme.services.composer.IComposerToolsService$VideoConfig, com.ss.android.ugc.aweme.services.composer.IComposerToolsService$ProduceVideoCallback, java.lang.String, com.ss.android.ugc.aweme.app.event.EventMapBuilder, long):void");
    }
}
