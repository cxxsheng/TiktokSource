package com.bytedance.xbridge.cn.gen;

import X.AbstractC520470KMo;
import X.C520480KMp;
import android.content.Context;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.xbridge.IDLXBridgeMethod;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.model.context.XContextProviderFactory;
import com.bytedance.ies.xbridge.model.idl.CompletionBlock;
import com.bytedance.ies.xbridge.model.idl.XBaseParamModel;
import com.bytedance.ies.xbridge.utils.XBridgeKTXKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.socialbase.downloader.depend.AbsDownloadListener;
import com.ss.android.socialbase.downloader.exception.BaseException;
import com.ss.android.socialbase.downloader.model.DownloadInfo;
import com.ss.android.ugc.aweme.crossplatform.business.AVPublishInfo;
import com.ss.android.ugc.aweme.download.component_api.AbsDownloadTask;
import com.ss.android.ugc.aweme.download.component_api.DownloadScene;
import com.ss.android.ugc.aweme.download.component_api.DownloadServiceManager;
import com.ss.android.ugc.aweme.download.component_api.service.IDownloadService;
import com.ss.android.ugc.aweme.poi.bridge.helper.PoiImageDownloadHelper;
import com.ss.android.ugc.aweme.poi.data.PoiCommentImage;
import com.ss.android.ugc.aweme.poi.utils.CommentUploadUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS110S1300000_12;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public class xbridge2_Creator_poiInjectCommentPostFile {
    public static IDLXBridgeMethod create() {
        return new AbstractC520470KMo() { // from class: X.0KMi
            public final AVPublishInfo LIZJ() {
                Object obj;
                C0KLP c0klp;
                ContextProviderFactory contextProviderFactory;
                XContextProviderFactory contextProviderFactory2 = getContextProviderFactory();
                if (contextProviderFactory2 == null || (contextProviderFactory = (ContextProviderFactory) contextProviderFactory2.provideInstance(ContextProviderFactory.class)) == null || (obj = (Context) contextProviderFactory.provideInstance(Context.class)) == null) {
                    XContextProviderFactory contextProviderFactory3 = getContextProviderFactory();
                    if (contextProviderFactory3 != null) {
                        obj = (Context) contextProviderFactory3.provideInstance(Context.class);
                    } else {
                        obj = null;
                    }
                }
                if (!(obj instanceof C0KLP) || (c0klp = (C0KLP) obj) == null) {
                    return null;
                }
                return c0klp.N();
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.bytedance.ies.xbridge.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(XBaseParamModel xBaseParamModel, CompletionBlock callback, XBridgePlatformType type) {
                InterfaceC520570KMy params = (InterfaceC520570KMy) xBaseParamModel;
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                Intrinsics.checkNotNullParameter(type, "type");
                final String strLIZ = C0KPX.LIZ(getContextProviderFactory());
                if (strLIZ == null) {
                    strLIZ = "";
                }
                C520400KMh.LJIIL(strLIZ, params, null, 28);
                List<InterfaceC520540KMv> materials = params.getMaterials();
                ArrayList arrayList = new ArrayList();
                for (Object obj : materials) {
                    if (Intrinsics.areEqual((Object) ((InterfaceC520540KMv) obj).getMediaType(), (Object) 1)) {
                        arrayList.add(obj);
                    }
                }
                if (!arrayList.isEmpty()) {
                    AVPublishInfo aVPublishInfoLIZJ = LIZJ();
                    int i = 0;
                    boolean z = 0;
                    if (aVPublishInfoLIZJ != null) {
                        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
                        Iterator it = arrayList.iterator();
                        while (it.hasNext()) {
                            InterfaceC520540KMv interfaceC520540KMv = (InterfaceC520540KMv) it.next();
                            C520490KMq c520490KMq = new C520490KMq();
                            c520490KMq.LIZ = z;
                            c520490KMq.LIZ(interfaceC520540KMv.getMediaId());
                            c520490KMq.LIZJ = interfaceC520540KMv.getMediaUrl();
                            c520490KMq.LJI = interfaceC520540KMv.getUri();
                            arrayList2.add(c520490KMq);
                            z = 0;
                        }
                        aVPublishInfoLIZJ.addImageItems(arrayList2);
                        i = z;
                    }
                    ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
                    Iterator it2 = arrayList.iterator();
                    int i2 = i;
                    while (it2.hasNext()) {
                        InterfaceC520540KMv interfaceC520540KMv2 = (InterfaceC520540KMv) it2.next();
                        String mediaId = interfaceC520540KMv2.getMediaId();
                        String mediaUrl = interfaceC520540KMv2.getMediaUrl();
                        String uri = interfaceC520540KMv2.getUri();
                        if (uri == null) {
                            uri = "";
                        }
                        arrayList3.add(new PoiCommentImage(mediaId, mediaUrl, uri, i2));
                        i2++;
                    }
                    final AVPublishInfo aVPublishInfoLIZJ2 = LIZJ();
                    if (aVPublishInfoLIZJ2 != null) {
                        Iterator it3 = arrayList3.iterator();
                        while (it3.hasNext()) {
                            final PoiCommentImage poiCommentImage = (PoiCommentImage) it3.next();
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append(poiCommentImage.getIndex());
                            sb.append(".png");
                            final String strRelease = StringBuilderCache.release(sb);
                            final String strLJI = PoiImageDownloadHelper.LJI(strLIZ);
                            AbsDownloadTask absDownloadTaskWith = DownloadServiceManager.INSTANCE.getDownloadService().with(poiCommentImage.getUrl(), "y+2X0bfqfIqkZDbYHfFiN/8XI5L6pbEB5cybYyNe2ydy6rP54k3mNQ==");
                            absDownloadTaskWith.savePath(strLJI);
                            absDownloadTaskWith.name(strRelease);
                            absDownloadTaskWith.monitorScene("PoiImageDownloadHelper");
                            absDownloadTaskWith.mainThreadListener(new AbsDownloadListener() { // from class: X.0Jh7
                                @Override // com.ss.android.socialbase.downloader.depend.AbsDownloadListener, com.ss.android.socialbase.downloader.depend.IDownloadListener
                                public final void onCanceled(DownloadInfo downloadInfo) {
                                    ExecutorC438800H2l executorC438800H2l = C438810H2m.LIZ;
                                    final PoiCommentImage poiCommentImage2 = poiCommentImage;
                                    final AVPublishInfo aVPublishInfo = aVPublishInfoLIZJ2;
                                    executorC438800H2l.execute(new Runnable() { // from class: X.0Jh8
                                        public CallbackRunnable _d_p;

                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            String id = poiCommentImage2.getId();
                                            int index = poiCommentImage2.getIndex();
                                            AVPublishInfo aVPublishInfo2 = aVPublishInfo;
                                            PoiImageDownloadHelper.LJIIIIZZ(id, index, aVPublishInfo2, aVPublishInfo2.getCreationId());
                                        }
                                    });
                                }

                                @Override // com.ss.android.socialbase.downloader.depend.AbsDownloadListener, com.ss.android.socialbase.downloader.depend.IDownloadListener
                                public final void onSuccessed(DownloadInfo downloadInfo) {
                                    StringBuilder sb2 = StringBuilderCache.get();
                                    sb2.append(strLJI);
                                    sb2.append(File.separator);
                                    sb2.append(strRelease);
                                    final File file = new File(StringBuilderCache.release(sb2));
                                    ExecutorC438800H2l executorC438800H2l = C438810H2m.LIZ;
                                    final PoiCommentImage poiCommentImage2 = poiCommentImage;
                                    final AVPublishInfo aVPublishInfo = aVPublishInfoLIZJ2;
                                    final String str = strLIZ;
                                    executorC438800H2l.execute(new Runnable() { // from class: X.0Jh4
                                        public CallbackRunnable _d_p;

                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            if (file.exists()) {
                                                String id = poiCommentImage2.getId();
                                                String absolutePath = file.getAbsolutePath();
                                                Intrinsics.checkNotNullExpressionValue(absolutePath, "getAbsolutePath(...)");
                                                PoiImageDownloadHelper.LJIIL(id, absolutePath, "", aVPublishInfo, null);
                                                String absolutePath2 = file.getAbsolutePath();
                                                Intrinsics.checkNotNullExpressionValue(absolutePath2, "getAbsolutePath(...)");
                                                PoiImageDownloadHelper.LJIIIZ(poiCommentImage2.getIndex(), absolutePath2, "", poiCommentImage2.getId(), poiCommentImage2.getUri(), str, null);
                                            }
                                        }
                                    });
                                }

                                @Override // com.ss.android.socialbase.downloader.depend.AbsDownloadListener, com.ss.android.socialbase.downloader.depend.IDownloadListener
                                public final void onFailed(DownloadInfo downloadInfo, BaseException baseException) {
                                    ExecutorC438800H2l executorC438800H2l = C438810H2m.LIZ;
                                    final PoiCommentImage poiCommentImage2 = poiCommentImage;
                                    final AVPublishInfo aVPublishInfo = aVPublishInfoLIZJ2;
                                    final String str = strLIZ;
                                    executorC438800H2l.execute(new Runnable() { // from class: X.0Jh9
                                        public CallbackRunnable _d_p;

                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            PoiImageDownloadHelper.LJIIIIZZ(poiCommentImage2.getId(), poiCommentImage2.getIndex(), aVPublishInfo, str);
                                        }
                                    });
                                }
                            });
                            absDownloadTaskWith.download();
                        }
                    }
                    InterfaceC520580KMz interfaceC520580KMz = (InterfaceC520580KMz) XBridgeKTXKt.createXModel(InterfaceC520580KMz.class);
                    interfaceC520580KMz.setCode(1);
                    C520400KMh.LJIIL(strLIZ, params, interfaceC520580KMz, 24);
                    CompletionBlock.DefaultImpls.onSuccess$default(callback, interfaceC520580KMz, null, 2, null);
                    return;
                }
                List<InterfaceC520540KMv> materials2 = params.getMaterials();
                ArrayList arrayList4 = new ArrayList();
                for (Object obj2 : materials2) {
                    if (Intrinsics.areEqual((Object) ((InterfaceC520540KMv) obj2).getMediaType(), (Object) 2)) {
                        arrayList4.add(obj2);
                    }
                }
                if (!arrayList4.isEmpty()) {
                    AVPublishInfo aVPublishInfoLIZJ3 = LIZJ();
                    if (aVPublishInfoLIZJ3 != null) {
                        ArrayList arrayList5 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList4, 10));
                        Iterator it4 = arrayList4.iterator();
                        while (it4.hasNext()) {
                            InterfaceC520540KMv interfaceC520540KMv3 = (InterfaceC520540KMv) it4.next();
                            C520490KMq c520490KMq2 = new C520490KMq();
                            c520490KMq2.LIZ = true;
                            c520490KMq2.LIZ(interfaceC520540KMv3.getMediaId());
                            c520490KMq2.LJI = interfaceC520540KMv3.getUri();
                            c520490KMq2.LJIIL = interfaceC520540KMv3.getVid();
                            c520490KMq2.LJIILIIL = interfaceC520540KMv3.getDuration();
                            c520490KMq2.LJIILLIIL = interfaceC520540KMv3.getVideoCoverURL();
                            arrayList5.add(c520490KMq2);
                        }
                        aVPublishInfoLIZJ3.addImageItems(arrayList5);
                    }
                    final InterfaceC520540KMv interfaceC520540KMv4 = (InterfaceC520540KMv) CollectionsKt___CollectionsKt.firstOrNull((List) arrayList4);
                    if (interfaceC520540KMv4 != null) {
                        IDownloadService downloadService = DownloadServiceManager.INSTANCE.getDownloadService();
                        final AVPublishInfo aVPublishInfoLIZJ4 = LIZJ();
                        if (aVPublishInfoLIZJ4 != null) {
                            final String strLJI2 = PoiImageDownloadHelper.LJI(strLIZ);
                            AbsDownloadTask absDownloadTaskWith2 = downloadService.with(interfaceC520540KMv4.getMediaUrl());
                            absDownloadTaskWith2.savePath(strLJI2);
                            absDownloadTaskWith2.name("tempVideo");
                            absDownloadTaskWith2.needCommonParams(true);
                            absDownloadTaskWith2.mainThreadListener(new AbsDownloadListener() { // from class: com.ss.android.ugc.aweme.poi.bridge.xbridge.XPoiInjectCommentPostFileMethodIDL$downloadVideo$taskId$1
                                @Override // com.ss.android.socialbase.downloader.depend.AbsDownloadListener, com.ss.android.socialbase.downloader.depend.IDownloadListener
                                public final void onSuccessed(DownloadInfo downloadInfo) {
                                    super.onSuccessed(downloadInfo);
                                    StringBuilder sb2 = StringBuilderCache.get();
                                    sb2.append(strLJI2);
                                    sb2.append(File.separator);
                                    sb2.append("tempVideo");
                                    File file = new File(StringBuilderCache.release(sb2));
                                    CommentUploadUtils.LJIJI(CollectionsKt__CollectionsJVMKt.listOf(new C520480KMp(interfaceC520540KMv4.getMediaId(), file.getAbsolutePath(), null, 2, "shoot", null, null, null, 992)), "", MapsKt__MapsKt.emptyMap(), new ALambdaS110S1300000_12(interfaceC520540KMv4, file, aVPublishInfoLIZJ4, strLIZ, 1));
                                }
                            });
                            downloadService.restart(absDownloadTaskWith2.download(DownloadScene.VIDEO));
                        }
                    }
                    InterfaceC520580KMz interfaceC520580KMz2 = (InterfaceC520580KMz) XBridgeKTXKt.createXModel(InterfaceC520580KMz.class);
                    interfaceC520580KMz2.setCode(1);
                    C520400KMh.LJIIL(strLIZ, params, interfaceC520580KMz2, 24);
                    CompletionBlock.DefaultImpls.onSuccess$default(callback, interfaceC520580KMz2, null, 2, null);
                }
            }
        };
    }
}
