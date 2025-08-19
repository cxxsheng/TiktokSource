package com.ss.android.ugc.aweme.tools.imagetemplate.utils;

import X.C0U52;
import X.C0UBB;
import X.C0UBD;
import X.C0UBE;
import X.C0UBH;
import X.C0UBI;
import X.C0UBK;
import X.C0UBL;
import X.C0UBM;
import X.C0UBN;
import X.C0UBP;
import X.C0UBT;
import X.C0UBU;
import X.C0UC3;
import X.C1G59;
import X.C20845416av;
import X.C2325508x8;
import X.C544310LGg;
import X.C762000To3;
import X.C772290UBc;
import X.InterfaceC679930Qey;
import Y.ACListenerS40S0100000_2;
import Y.AConsumerS105S0100000_18;
import android.app.Activity;
import android.app.Dialog;
import android.graphics.BitmapFactory;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.nleimage.jni.NLEImage;
import com.bytedance.ies.nleimage.jni.NLEImageSwigJNI;
import com.bytedance.ies.nleimage.jni.Resource;
import com.bytedance.ies.nleimage.jni.ResourceType;
import com.bytedance.ies.nleimage.jni.ResourceVector;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonParser;
import com.ss.android.ugc.aweme.images.ImageEditBean;
import com.ss.android.ugc.aweme.images.OriginalImageInfo;
import com.ss.android.ugc.aweme.imgtemplate.ImageTemplateParams;
import com.ss.android.ugc.aweme.imgtemplate.ImageTemplateScene;
import com.ss.android.ugc.aweme.shortvideo.uikit.CreativeStyleProgressBuilder;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleProgressFactory;
import com.ss.android.ugc.aweme.tools.imagetemplate.api.TemplatePanelApi;
import com.ss.android.ugc.aweme.tools.imagetemplate.davinci.DavinciAPI;
import com.ss.android.ugc.aweme.utils.FileMetaInfoQueryManager;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.android.ugc.tools.utils.FileAdapterUtils;
import com.ss.ugc.android.davinciresource.jni.ArtistResourceProtocol;
import com.ss.ugc.android.davinciresource.jni.DAVResource;
import com.ss.ugc.android.davinciresource.jni.DAVResourceFetchCallback;
import com.ss.ugc.android.davinciresource.jni.LokiResourceProtocol;
import com.ss.ugc.android.davinciresource.jni.MapStringString;
import com.ss.ugc.android.davinciresource.jni.MediaResourceProtocol;
import io.reactivex.Observable;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.Result;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.io.CloseableKt;
import kotlin.io.TextStreamsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS46S0100100_18;
import kotlin.jvm.internal.ALambdaS8S1200100_18;
import kotlin.jvm.internal.ALambdaS902S0100000_18;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.TimeoutKt;

/* loaded from: classes11.dex */
public final class ImageTemplateUtils {
    public static final ImageTemplateUtils LIZ = new ImageTemplateUtils();
    public static final C0UBI LIZIZ = new C0UBI();

    public static void LJI(String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        C544310LGg c544310LGg = C544310LGg.LIZJ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(msg);
        sb.append(" Thread:");
        sb.append(ThreadMethodProxy.currentThread().getName());
        StringBuilderCache.release(sb);
        c544310LGg.LIZJ();
    }

    public static C0UBN LJ(ImageTemplateParams templateParams) {
        Intrinsics.checkNotNullParameter(templateParams, "templateParams");
        File file = new File(templateParams.getOutputDir());
        if (!file.exists() && !file.mkdirs()) {
            return null;
        }
        String string = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(string);
        sb.append("_img_template.jpg");
        String absolutePath = new File(file, StringBuilderCache.release(sb)).getAbsolutePath();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(string);
        sb2.append("_img_template.data");
        String absolutePath2 = new File(file, StringBuilderCache.release(sb2)).getAbsolutePath();
        Intrinsics.checkNotNull(absolutePath);
        Intrinsics.checkNotNull(absolutePath2);
        return new C0UBN(absolutePath, absolutePath2);
    }

    public static Pair LJIIIIZZ(String imagePath) {
        int iLJ;
        Intrinsics.checkNotNullParameter(imagePath, "imagePath");
        if (!TextUtils.isEmpty(imagePath)) {
            try {
                BitmapFactory.Options options = new BitmapFactory.Options();
                options.inJustDecodeBounds = true;
                FileAdapterUtils.LIZLLL(imagePath, options);
                if (options.outWidth <= 0 || options.outHeight <= 0) {
                    return null;
                }
                try {
                    iLJ = FileMetaInfoQueryManager.LJ(23, imagePath);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.ima1.ut.ima9", "obtimsi", "java/lang/Exception", ProfileManager.VERSION);
                    C544310LGg.LIZJ.LJII(e);
                }
                if (iLJ == 90 || iLJ == 270) {
                    return new Pair(Integer.valueOf(options.outHeight), Integer.valueOf(options.outWidth));
                }
                return new Pair(Integer.valueOf(options.outWidth), Integer.valueOf(options.outHeight));
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.t.ima1.ut.ima9", "obtimsi", "java/lang/Exception", ProfileManager.VERSION);
                C1G59.LJIIIZ(C20845416av.LIZIZ, e2);
            }
        }
        return null;
    }

    public static String LJIIIZ(C0UBD c0ubd) {
        List<C0UBH> listLIZ;
        List<C0UBH> listLIZ2;
        C0UBE c0ubeLIZ = c0ubd.LIZ();
        String string = null;
        if (c0ubeLIZ != null) {
            listLIZ = c0ubeLIZ.LIZ();
        } else {
            listLIZ = null;
        }
        if (listLIZ != null) {
            C0UBE c0ubeLIZ2 = c0ubd.LIZ();
            if (c0ubeLIZ2 != null) {
                listLIZ2 = c0ubeLIZ2.LIZ();
            } else {
                listLIZ2 = null;
            }
            Intrinsics.checkNotNull(listLIZ2);
            if (!listLIZ2.isEmpty()) {
                C0UBE c0ubeLIZ3 = c0ubd.LIZ();
                Intrinsics.checkNotNull(c0ubeLIZ3);
                List<C0UBH> listLIZ3 = c0ubeLIZ3.LIZ();
                Intrinsics.checkNotNull(listLIZ3);
                try {
                    string = new JsonParser().parse(listLIZ3.get(0).LIZ()).getAsJsonObject().get("json_diff").toString();
                    return string;
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.t.ima1.ut.ima9", "par5adjalgpar", "java/lang/Throwable", ProfileManager.VERSION);
                    C544310LGg.LIZJ.LJII(th);
                }
            }
        }
        return string;
    }

    public static Dialog LJIIJJI(Activity activity, Function0 cancelCallback) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(cancelCallback, "cancelCallback");
        CreativeStyleProgressBuilder creativeStyleProgressBuilder = new CreativeStyleProgressBuilder();
        creativeStyleProgressBuilder.LIZ.LIZJ = "模板效果保存中";
        creativeStyleProgressBuilder.LIZ(CreativeStyleProgressBuilder.CancelType.VISIBLE);
        creativeStyleProgressBuilder.LIZ.LJII = new ACListenerS40S0100000_2(cancelCallback, 4223);
        InterfaceC679930Qey interfaceC679930QeyLIZ = CreativeStyleProgressFactory.LIZ(activity, 1105, creativeStyleProgressBuilder);
        interfaceC679930QeyLIZ.show();
        return interfaceC679930QeyLIZ.LIZ();
    }

    public static Disposable LIZ(ImageTemplateParams templateParams, String mediaId, Function1 callback) {
        String originFilePath;
        OriginalImageInfo originalImageInfo;
        Intrinsics.checkNotNullParameter(templateParams, "templateParams");
        Intrinsics.checkNotNullParameter(mediaId, "mediaId");
        Intrinsics.checkNotNullParameter(callback, "callback");
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (templateParams.getOriginalWidth() <= 0 || templateParams.getOriginalHeight() <= 0) {
            BitmapFactory.Options options = new BitmapFactory.Options();
            options.inJustDecodeBounds = true;
            ImageEditBean imageEditBean = templateParams.getImageEditBean();
            if (imageEditBean != null && (originalImageInfo = imageEditBean.getOriginalImageInfo()) != null) {
                originFilePath = originalImageInfo.getOriginFilePath();
            } else {
                originFilePath = null;
            }
            FileAdapterUtils.LIZLLL(originFilePath, options);
            templateParams.setOriginalWidth(options.outWidth);
            templateParams.setOriginalHeight(options.outHeight);
        }
        Lazy lazy = TemplatePanelApi.LIZ;
        ImageTemplateScene scene = templateParams.getScene();
        int originalWidth = templateParams.getOriginalWidth();
        int originalHeight = templateParams.getOriginalHeight();
        C0UBB c0ubbLIZ = C762000To3.LIZ(templateParams);
        Intrinsics.checkNotNullParameter(scene, "scene");
        HashMap map = new HashMap();
        map.put("t_id", Long.valueOf(Long.parseLong(mediaId)));
        map.put("img_width", Integer.valueOf(originalWidth));
        map.put("img_height", Integer.valueOf(originalHeight));
        map.put("img_feature", "[]");
        map.put("req_key", TemplatePanelApi.LJFF(scene));
        map.put("img_uri", "");
        if (c0ubbLIZ != null) {
            map.put("offset_x", Float.valueOf(c0ubbLIZ.LIZ));
            map.put("offset_y", Float.valueOf(c0ubbLIZ.LIZIZ));
            map.put("scale", Float.valueOf(c0ubbLIZ.LIZJ));
            map.put("crop_img_width", Float.valueOf(c0ubbLIZ.LIZLLL));
            map.put("crop_img_height", Float.valueOf(c0ubbLIZ.LJ));
        }
        TemplatePanelApi.Api api = (TemplatePanelApi.Api) TemplatePanelApi.LIZJ.getValue();
        String strLJFF = TemplatePanelApi.LJFF(scene);
        String strLIZJ = C2325508x8.LIZJ(map);
        Intrinsics.checkNotNullExpressionValue(strLIZJ, "toJson(...)");
        return api.callAlgorithm(strLJFF, strLIZJ).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS105S0100000_18((Function1) new ALambdaS8S1200100_18(jCurrentTimeMillis, mediaId, templateParams, callback, 0), 46), new AConsumerS105S0100000_18((Function1) new ALambdaS8S1200100_18(jCurrentTimeMillis, mediaId, templateParams, callback, 1), 46));
    }

    public static Object LJIIJ(ResourceManager resourceManager, String str, long j, Continuation continuation) {
        return TimeoutKt.withTimeoutOrNull(j, new ImageTemplateUtils$serialLoadTemplateResources$2(resourceManager, str, null), continuation);
    }

    public static Object LIZJ(ResourceManager resourceManager, String str, CoroutineScope coroutineScope, Continuation continuation) {
        CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt__IntrinsicsJvmKt.intercepted(continuation), 1);
        cancellableContinuationImpl.initCancellability();
        if (cancellableContinuationImpl.isActive()) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            ImageTemplateUtils imageTemplateUtils = LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("[loadTemplateResource:downloadTemplate] start ======> start download template = ");
            sb.append(str);
            String strRelease = StringBuilderCache.release(sb);
            imageTemplateUtils.getClass();
            LJI(strRelease);
            BuildersKt__Builders_commonKt.launch$default(coroutineScope, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new ImageTemplateUtils$downloadTemplate$2$1(resourceManager, str, jCurrentTimeMillis, cancellableContinuationImpl, null), 2, null);
        }
        Object result = cancellableContinuationImpl.getResult();
        if (result == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return result;
    }

    public static Disposable LJFF(final ResourceManager mResourceManager, final String mediaId, final String str, C0UC3 callback) {
        Intrinsics.checkNotNullParameter(mResourceManager, "mResourceManager");
        Intrinsics.checkNotNullParameter(mediaId, "mediaId");
        Intrinsics.checkNotNullParameter(callback, "callback");
        final long jCurrentTimeMillis = System.currentTimeMillis();
        LJI("[loadTemplateResource] start loadTemplateResource!");
        Disposable disposableSubscribe = Observable.create(new ObservableOnSubscribe() { // from class: com.ss.android.ugc.aweme.tools.imagetemplate.utils.ImageTemplateUtils$loadTemplateResource$disposable$1
            @Override // io.reactivex.ObservableOnSubscribe
            public final void subscribe(final ObservableEmitter<C0UBL> emitter) {
                Intrinsics.checkNotNullParameter(emitter, "emitter");
                final ResourceManager resourceManager = mResourceManager;
                final String mediaId2 = mediaId;
                final long j = jCurrentTimeMillis;
                final String str2 = str;
                final Function1<DAVResource, Unit> function1 = new Function1<DAVResource, Unit>() { // from class: com.ss.android.ugc.aweme.tools.imagetemplate.utils.ImageTemplateUtils$loadTemplateResource$disposable$1.1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(DAVResource dAVResource) {
                        boolean z;
                        int i;
                        DAVResource dAVResource2;
                        DAVResource dAVResource3 = dAVResource;
                        if (!emitter.isDisposed()) {
                            long jCurrentTimeMillis2 = System.currentTimeMillis() - j;
                            String str3 = mediaId2;
                            if (dAVResource3 != null) {
                                z = true;
                            } else {
                                z = false;
                            }
                            MobHelper.LJIILLIIL(jCurrentTimeMillis2, str3, resourceManager.LIZ, z);
                            if (dAVResource3 == null) {
                                emitter.onNext(C0UBM.LIZ);
                                emitter.onComplete();
                            } else {
                                long jCurrentTimeMillis3 = System.currentTimeMillis();
                                ImageTemplateUtils.LIZ.getClass();
                                ImageTemplateUtils.LIZIZ.getClass();
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("[loadTemplateResource:downloadTemplate] downloadTemplate cost:");
                                sb.append(jCurrentTimeMillis3 - j);
                                ImageTemplateUtils.LJI(StringBuilderCache.release(sb));
                                final String resourceFile = dAVResource3.getResourceFile();
                                BufferedReader bufferedReader = new BufferedReader(new FileReader(new File(resourceFile, "template.json")));
                                try {
                                    String text = TextStreamsKt.readText(bufferedReader);
                                    CloseableKt.closeFinally(bufferedReader, null);
                                    long jCurrentTimeMillis4 = System.currentTimeMillis();
                                    StringBuilder sb2 = StringBuilderCache.get();
                                    sb2.append("[loadTemplateResource:readFile] read file cost:");
                                    sb2.append(jCurrentTimeMillis4 - jCurrentTimeMillis3);
                                    ImageTemplateUtils.LJI(StringBuilderCache.release(sb2));
                                    String str4 = str2;
                                    if (str4 != null && str4.length() > 0) {
                                        long jCurrentTimeMillis5 = System.currentTimeMillis();
                                        String strNLEImage_applyDiff6902 = NLEImageSwigJNI.NLEImage_applyDiff6902(text, str2);
                                        StringBuilder sb3 = StringBuilderCache.get();
                                        sb3.append("[loadTemplateResource:adjust] adjust cost:");
                                        sb3.append(System.currentTimeMillis() - jCurrentTimeMillis5);
                                        ImageTemplateUtils.LJI(StringBuilderCache.release(sb3));
                                        if (!TextUtils.isEmpty(strNLEImage_applyDiff6902)) {
                                            Intrinsics.checkNotNull(strNLEImage_applyDiff6902);
                                            text = strNLEImage_applyDiff6902;
                                        }
                                    }
                                    final NLEImage nLEImageLJIIJJI = NLEImage.LJIIJJI(text);
                                    long jCurrentTimeMillis6 = System.currentTimeMillis();
                                    StringBuilder sb4 = StringBuilderCache.get();
                                    sb4.append("[loadTemplateResource:openTemplate] openTemplate cost ");
                                    sb4.append(jCurrentTimeMillis6 - jCurrentTimeMillis4);
                                    ImageTemplateUtils.LJI(StringBuilderCache.release(sb4));
                                    if (!emitter.isDisposed()) {
                                        if (nLEImageLJIIJJI == null) {
                                            emitter.onNext(C0UBM.LIZ);
                                            emitter.onComplete();
                                        } else {
                                            final long jCurrentTimeMillis7 = System.currentTimeMillis();
                                            ResourceManager resourceManager2 = resourceManager;
                                            ResourceVector resourceVectorLJII = nLEImageLJIIJJI.LJII();
                                            final String str5 = mediaId2;
                                            final ResourceManager resourceManager3 = resourceManager;
                                            final ObservableEmitter<C0UBL> observableEmitter = emitter;
                                            final long j2 = j;
                                            Function1<Boolean, Unit> function12 = new Function1<Boolean, Unit>() { // from class: com.ss.android.ugc.aweme.tools.imagetemplate.utils.ImageTemplateUtils.loadTemplateResource.disposable.1.1.1
                                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                                {
                                                    super(1);
                                                }

                                                @Override // kotlin.jvm.functions.Function1
                                                public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
                                                    boolean zBooleanValue = bool.booleanValue();
                                                    MobHelper.LJIILL(System.currentTimeMillis() - jCurrentTimeMillis7, str5, resourceManager3.LIZ, zBooleanValue, false);
                                                    if (!observableEmitter.isDisposed()) {
                                                        ImageTemplateUtils.LIZ.getClass();
                                                        C0UBI c0ubi = ImageTemplateUtils.LIZIZ;
                                                        System.currentTimeMillis();
                                                        c0ubi.getClass();
                                                        StringBuilder sb5 = StringBuilderCache.get();
                                                        sb5.append("[loadTemplateResource:downloadResources] downloadResources cost ");
                                                        sb5.append(System.currentTimeMillis() - jCurrentTimeMillis7);
                                                        ImageTemplateUtils.LJI(StringBuilderCache.release(sb5));
                                                        StringBuilder sb6 = StringBuilderCache.get();
                                                        sb6.append("[loadTemplateResource] download template, templateResources and merge adjustData total cost ");
                                                        sb6.append(System.currentTimeMillis() - j2);
                                                        ImageTemplateUtils.LJI(StringBuilderCache.release(sb6));
                                                        if (zBooleanValue) {
                                                            ObservableEmitter<C0UBL> observableEmitter2 = observableEmitter;
                                                            NLEImage nLEImage = nLEImageLJIIJJI;
                                                            String str6 = resourceFile;
                                                            Intrinsics.checkNotNull(str6);
                                                            observableEmitter2.onNext(new C0UBK(nLEImage, str6));
                                                        } else {
                                                            observableEmitter.onNext(C0UBM.LIZ);
                                                        }
                                                        StringBuilder sb7 = StringBuilderCache.get();
                                                        sb7.append("[loadTemplateResource:beforeComplete] before complete total cost ");
                                                        sb7.append(System.currentTimeMillis() - j2);
                                                        ImageTemplateUtils.LJI(StringBuilderCache.release(sb7));
                                                        observableEmitter.onComplete();
                                                    }
                                                    return Unit.INSTANCE;
                                                }
                                            };
                                            resourceManager2.getClass();
                                            if (resourceVectorLJII.isEmpty()) {
                                                function12.invoke(Boolean.TRUE);
                                            } else {
                                                List<C0UBP> listSynchronizedList = Collections.synchronizedList(new ArrayList());
                                                Iterator<Resource> it = resourceVectorLJII.iterator();
                                                Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
                                                while (it.hasNext()) {
                                                    Resource next = it.next();
                                                    ResourceType resourceTypeLIZLLL = next.LIZLLL();
                                                    if (resourceTypeLIZLLL == null) {
                                                        i = -1;
                                                    } else {
                                                        i = C772290UBc.LIZ[resourceTypeLIZLLL.ordinal()];
                                                    }
                                                    if (i != 6) {
                                                        if (i != 7) {
                                                            if (i != 8) {
                                                            }
                                                        } else {
                                                            String resourceId = new ArtistResourceProtocol(next.LIZIZ()).toResourceId();
                                                            Intrinsics.checkNotNullExpressionValue(resourceId, "toResourceId(...)");
                                                            dAVResource2 = new DAVResource(resourceId);
                                                            MapStringString mapStringString = new MapStringString();
                                                            ResourceType resourceTypeLIZLLL2 = next.LIZLLL();
                                                            Intrinsics.checkNotNullExpressionValue(resourceTypeLIZLLL2, "getType(...)");
                                                            String strLIZJ = next.LIZJ();
                                                            Intrinsics.checkNotNullExpressionValue(strLIZJ, "getResource_id(...)");
                                                            String strLIZIZ = next.LIZIZ();
                                                            Intrinsics.checkNotNullExpressionValue(strLIZIZ, "getEffect_id(...)");
                                                            listSynchronizedList.add(new C0UBP(dAVResource2, mapStringString, new C0UBU(resourceTypeLIZLLL2, strLIZJ, strLIZIZ)));
                                                        }
                                                    }
                                                    String strLIZJ2 = next.LIZJ();
                                                    Intrinsics.checkNotNullExpressionValue(strLIZJ2, "getResource_id(...)");
                                                    if (resourceManager2.LIZLLL.contains(strLIZJ2)) {
                                                        String resourceId2 = new MediaResourceProtocol(NLEImageSwigJNI.FixedResourceIds_GetMuseId(next.LIZJ())).toResourceId();
                                                        Intrinsics.checkNotNullExpressionValue(resourceId2, "toResourceId(...)");
                                                        dAVResource2 = new DAVResource(resourceId2);
                                                    } else {
                                                        String resourceId3 = new LokiResourceProtocol(next.LIZIZ()).toResourceId();
                                                        Intrinsics.checkNotNullExpressionValue(resourceId3, "toResourceId(...)");
                                                        dAVResource2 = new DAVResource(resourceId3);
                                                    }
                                                    MapStringString mapStringString2 = new MapStringString();
                                                    ResourceType resourceTypeLIZLLL22 = next.LIZLLL();
                                                    Intrinsics.checkNotNullExpressionValue(resourceTypeLIZLLL22, "getType(...)");
                                                    String strLIZJ3 = next.LIZJ();
                                                    Intrinsics.checkNotNullExpressionValue(strLIZJ3, "getResource_id(...)");
                                                    String strLIZIZ2 = next.LIZIZ();
                                                    Intrinsics.checkNotNullExpressionValue(strLIZIZ2, "getEffect_id(...)");
                                                    listSynchronizedList.add(new C0UBP(dAVResource2, mapStringString2, new C0UBU(resourceTypeLIZLLL22, strLIZJ3, strLIZIZ2)));
                                                }
                                                Intrinsics.checkNotNull(listSynchronizedList);
                                                if (!listSynchronizedList.isEmpty()) {
                                                    AtomicInteger atomicInteger = new AtomicInteger(listSynchronizedList.size());
                                                    AtomicBoolean atomicBoolean = new AtomicBoolean(false);
                                                    for (C0UBP c0ubp : listSynchronizedList) {
                                                        C0UBT c0ubt = new C0UBT(atomicBoolean, atomicInteger, function12, resourceManager2, c0ubp);
                                                        c0ubt.LIZ = System.currentTimeMillis();
                                                        DavinciAPI.LIZ.LIZLLL(c0ubp.LIZ, c0ubp.LIZIZ, c0ubt);
                                                    }
                                                } else {
                                                    function12.invoke(Boolean.TRUE);
                                                }
                                            }
                                        }
                                    }
                                } finally {
                                    th = th;
                                }
                            }
                        }
                        return Unit.INSTANCE;
                    }
                };
                resourceManager.getClass();
                Intrinsics.checkNotNullParameter(mediaId2, "mediaId");
                DavinciAPI.LIZ.LJ(mediaId2, new DAVResourceFetchCallback() { // from class: X.0UBC
                    @Override // com.ss.ugc.android.davinciresource.jni.DAVResourceFetchCallback
                    public final void onProgress(int i) {
                    }

                    @Override // com.ss.ugc.android.davinciresource.jni.DAVResourceFetchCallback
                    public final void onError(int i) {
                        function1.invoke(null);
                    }

                    @Override // com.ss.ugc.android.davinciresource.jni.DAVResourceFetchCallback
                    public final void onSuccess(DAVResource dAVResource) {
                        function1.invoke(dAVResource);
                    }
                });
            }
        }).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS105S0100000_18((Function1) new ALambdaS46S0100100_18(jCurrentTimeMillis, (long) callback, (C0UC3<C0UBK>) 9), 46), new AConsumerS105S0100000_18((Function1) new ALambdaS902S0100000_18(callback, (C0UC3<C0UBK>) 440), 46));
        Intrinsics.checkNotNull(disposableSubscribe);
        return disposableSubscribe;
    }

    public static Object LJII(String str, String str2, String str3, Continuation continuation) {
        C0UBK c0ubk;
        CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt__IntrinsicsJvmKt.intercepted(continuation), 1);
        cancellableContinuationImpl.initCancellability();
        if (cancellableContinuationImpl.isActive()) {
            if (TextUtils.isEmpty(str2)) {
                Result.m1866constructorimpl(null);
                cancellableContinuationImpl.resumeWith(null);
            } else {
                try {
                    BufferedReader bufferedReader = new BufferedReader(new FileReader(new File(str2, "template.json")));
                    try {
                        String text = TextStreamsKt.readText(bufferedReader);
                        CloseableKt.closeFinally(bufferedReader, null);
                        if (!TextUtils.isEmpty(str3)) {
                            long jCurrentTimeMillis = System.currentTimeMillis();
                            ImageTemplateUtils imageTemplateUtils = LIZ;
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("[loadTemplateResource:mergeAdjustData] start ======> mediaId = ");
                            sb.append(str);
                            String strRelease = StringBuilderCache.release(sb);
                            imageTemplateUtils.getClass();
                            LJI(strRelease);
                            String strNLEImage_applyDiff6902 = NLEImageSwigJNI.NLEImage_applyDiff6902(text, str3);
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("[loadTemplateResource:mergeAdjustData] end ======> mediaId = ");
                            sb2.append(str);
                            sb2.append(", cost:");
                            sb2.append(System.currentTimeMillis() - jCurrentTimeMillis);
                            LJI(StringBuilderCache.release(sb2));
                            if (!TextUtils.isEmpty(strNLEImage_applyDiff6902)) {
                                Intrinsics.checkNotNull(strNLEImage_applyDiff6902);
                                text = strNLEImage_applyDiff6902;
                            }
                        }
                        long jCurrentTimeMillis2 = System.currentTimeMillis();
                        NLEImage nLEImageLJIIJJI = NLEImage.LJIIJJI(text);
                        LIZ.getClass();
                        long jCurrentTimeMillis3 = System.currentTimeMillis();
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("[loadTemplateResource:openTemplate] openTemplate cost ");
                        sb3.append(jCurrentTimeMillis3 - jCurrentTimeMillis2);
                        sb3.append(", mediaId = ");
                        sb3.append(str);
                        LJI(StringBuilderCache.release(sb3));
                        if (nLEImageLJIIJJI == null) {
                            c0ubk = null;
                        } else {
                            Intrinsics.checkNotNull(str2);
                            c0ubk = new C0UBK(nLEImageLJIIJJI, str2);
                        }
                        Result.m1866constructorimpl(c0ubk);
                        cancellableContinuationImpl.resumeWith(c0ubk);
                    } finally {
                        th = th;
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.ima1.ut.ima9", "meradjdandpod", "java/lang/Exception", ProfileManager.VERSION);
                    C544310LGg c544310LGg = C544310LGg.LIZJ;
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("[loadTemplateResource: mergeAdjustDataAndPostData] failed due to: ");
                    sb4.append(e.getMessage());
                    sb4.append(", mediaId = ");
                    sb4.append(str);
                    c544310LGg.LJIILJJIL(StringBuilderCache.release(sb4));
                    Result.m1866constructorimpl(null);
                    cancellableContinuationImpl.resumeWith(null);
                }
            }
        }
        Object result = cancellableContinuationImpl.getResult();
        if (result == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return result;
    }

    public static Object LIZIZ(ImageTemplateParams imageTemplateParams, String str, String str2, CoroutineScope coroutineScope, Continuation continuation) {
        CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt__IntrinsicsJvmKt.intercepted(continuation), 1);
        cancellableContinuationImpl.initCancellability();
        if (cancellableContinuationImpl.isActive()) {
            BuildersKt__Builders_commonKt.launch$default(coroutineScope, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new ImageTemplateUtils$callAdjustAlgorithmOpti$2$1(str, imageTemplateParams, str2, cancellableContinuationImpl, null), 2, null);
        }
        Object result = cancellableContinuationImpl.getResult();
        if (result == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return result;
    }

    public static Object LIZLLL(ResourceManager resourceManager, C0U52 c0u52, boolean z, CoroutineScope coroutineScope, Continuation continuation) {
        CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt__IntrinsicsJvmKt.intercepted(continuation), 1);
        cancellableContinuationImpl.initCancellability();
        if (cancellableContinuationImpl.isActive()) {
            String strLIZIZ = c0u52.LIZIZ();
            if (strLIZIZ != null && strLIZIZ.length() != 0) {
                long jCurrentTimeMillis = System.currentTimeMillis();
                ImageTemplateUtils imageTemplateUtils = LIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("[loadTemplateResource:downloadTemplateResources] start ======> mediaId = ");
                sb.append(c0u52.LIZLLL());
                sb.append(", isBuildIn = ");
                sb.append(z);
                String strRelease = StringBuilderCache.release(sb);
                imageTemplateUtils.getClass();
                LJI(strRelease);
                BuildersKt__Builders_commonKt.launch$default(coroutineScope, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new ImageTemplateUtils$downloadTemplateResources$2$1(z, c0u52, resourceManager, jCurrentTimeMillis, cancellableContinuationImpl, null), 2, null);
            } else {
                Unit unit = Unit.INSTANCE;
                Result.m1866constructorimpl(unit);
                cancellableContinuationImpl.resumeWith(unit);
            }
        }
        Object result = cancellableContinuationImpl.getResult();
        if (result == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        if (result == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            return result;
        }
        return Unit.INSTANCE;
    }
}
