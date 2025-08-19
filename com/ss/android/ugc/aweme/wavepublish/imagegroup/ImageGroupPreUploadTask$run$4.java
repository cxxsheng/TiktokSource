package com.ss.android.ugc.aweme.wavepublish.imagegroup;

import X.C0GHI;
import X.C0R93;
import X.C0T42;
import X.C0T4S;
import X.C0T4Z;
import X.C0T50;
import X.C1374160lkp;
import X.C1G59;
import X.C532740Ko9;
import X.C753040TZb;
import X.C753150TZm;
import X.C753890Tay;
import X.C753920Tb1;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.services.apm.api.EnsureManager;
import com.bytedance.wave.core.DispatchPath;
import com.bytedance.wave.core.WaveNode;
import com.ss.android.ugc.aweme.images.ImageEditBean;
import com.ss.android.ugc.aweme.property.EnableOpenImageQualityReport;
import com.ss.android.ugc.aweme.shortvideo.UploadAuthKeyConfig;
import com.ss.android.ugc.aweme.shortvideo.model.PublishImageModel;
import com.ss.android.ugc.aweme.shortvideo.model.VideoCreation;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.shortvideo.publish.PublishModel;
import com.ss.android.ugc.aweme.shortvideo.upload.UploadException;
import com.ss.bduploader.BDImageInfo;
import com.ss.bduploader.BDImageUploader;
import com.ss.bduploader.BDImageUploaderListener;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS337S0300000_18;
import kotlin.jvm.internal.ALambdaS594S0200000_18;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class ImageGroupPreUploadTask$run$4 implements BDImageUploaderListener {
    public final /* synthetic */ ImageGroupPreUploadTask LIZ;
    public final /* synthetic */ List<PublishImageModel> LIZIZ;
    public final /* synthetic */ C0T42 LIZJ;
    public final /* synthetic */ C0R93 LIZLLL;
    public final /* synthetic */ Map<String, PublishImageModel> LJ;
    public final /* synthetic */ List<String> LJFF;
    public final /* synthetic */ UploadAuthKeyConfig LJI;

    @Override // com.ss.bduploader.BDImageUploaderListener
    public final int imageUploadCheckNetState(int i, int i2) {
        return C532740Ko9.LIZIZ("ImageListPreUploader");
    }

    public static final void LIZIZ(C0R93 c0r93, BDImageInfo bDImageInfo) {
        UploadException.Companion.getClass();
        RuntimeException runtimeExceptionLIZ = C753890Tay.LIZ(bDImageInfo, "ImageGroupPreUploadTask");
        if (runtimeExceptionLIZ instanceof UploadException) {
            c0r93.LIZJ(((UploadException) runtimeExceptionLIZ).getErrorCode(), runtimeExceptionLIZ);
        } else {
            c0r93.LIZJ(1, runtimeExceptionLIZ);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("upload error:");
        sb.append(runtimeExceptionLIZ);
        C753920Tb1.LIZ(StringBuilderCache.release(sb));
    }

    @Override // com.ss.bduploader.BDImageUploaderListener
    public final void onLog(int i, int i2, String str) {
        C1G59.LJIILJJIL(C0GHI.LIZIZ, "ttmn", str);
    }

    @Override // com.ss.bduploader.BDImageUploaderListener
    public final void onNotify(int i, final long j, BDImageInfo bDImageInfo) {
        Object next;
        PublishModel publishModel;
        Pair pair;
        Object next2;
        PublishModel publishModel2;
        Pair pair2;
        String str = "";
        if (i != 0) {
            if (i != 1) {
                if (i != 3) {
                    if (i != 122) {
                        if (i != 6) {
                            if (i == 7) {
                                ImageGroupPreUploadTask imageGroupPreUploadTask = this.LIZ;
                                C0R93 c0r93 = this.LIZLLL;
                                LIZ(bDImageInfo, imageGroupPreUploadTask, c0r93, "MSG_NOTIFY_UPLOAD_SINGLE_FAIL", new ALambdaS337S0300000_18(imageGroupPreUploadTask, bDImageInfo, c0r93, 1));
                                C1374160lkp.LIZJ();
                                return;
                            }
                            return;
                        }
                        ImageGroupPreUploadTask imageGroupPreUploadTask2 = this.LIZ;
                        LIZ(bDImageInfo, imageGroupPreUploadTask2, this.LIZLLL, "MSG_NOTIFY_UPLOAD_SINGLE_COMPLETE", new ALambdaS594S0200000_18(imageGroupPreUploadTask2, (ImageGroupPreUploadTask) this.LJFF, (List<String>) 9));
                        C1374160lkp.LIZJ();
                        return;
                    }
                    if (!EnableOpenImageQualityReport.LIZ()) {
                        return;
                    }
                    List<PublishImageModel> list = this.LIZIZ;
                    C0T42 c0t42 = this.LIZJ;
                    ImageGroupPreUploadTask imageGroupPreUploadTask3 = this.LIZ;
                    C0R93 c0r932 = this.LIZLLL;
                    Map<String, PublishImageModel> map = this.LJ;
                    C753920Tb1.LIZIZ("pre upload complete start assemble models");
                    int i2 = 0;
                    for (Object obj : list) {
                        int i3 = i2 + 1;
                        if (i2 < 0) {
                            CollectionsKt__CollectionsKt.throwIndexOverflow();
                        }
                        PublishImageModel publishImageModel = (PublishImageModel) obj;
                        if (((LinkedHashMap) imageGroupPreUploadTask3.b).get(publishImageModel.getPath()) == null) {
                            Pair[] pairArr = new Pair[5];
                            pairArr[0] = TuplesKt.to("currentIndex", String.valueOf(i2));
                            pairArr[1] = TuplesKt.to("bdImageUploadResponseSize", String.valueOf(imageGroupPreUploadTask3.b.size()));
                            pairArr[2] = TuplesKt.to("preUploadedPaths", CollectionsKt___CollectionsKt.joinToString$default(((LinkedHashMap) imageGroupPreUploadTask3.b).keySet(), Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null));
                            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
                            Iterator it = list.iterator();
                            while (it.hasNext()) {
                                arrayList.add(((PublishImageModel) it.next()).getPath());
                            }
                            pairArr[3] = TuplesKt.to("neededUploadPaths", CollectionsKt___CollectionsKt.joinToString$default(arrayList, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null));
                            List<ImageEditBean> listLIZLLL = ImageGroupPreUploadTask.LIZLLL(c0t42);
                            if (listLIZLLL != null) {
                                ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listLIZLLL, 10));
                                Iterator<T> it2 = listLIZLLL.iterator();
                                while (it2.hasNext()) {
                                    arrayList2.add(((ImageEditBean) it2.next()).getEditPath());
                                }
                                String strJoinToString$default = CollectionsKt___CollectionsKt.joinToString$default(arrayList2, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null);
                                if (strJoinToString$default != null) {
                                    str = strJoinToString$default;
                                }
                            }
                            pairArr[4] = TuplesKt.to("finalImagePaths", str);
                            Map mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(pairArr);
                            CreativeMonitorExperiment creativeMonitorExperiment = CreativeMonitorExperiment.LIZ;
                            EnsureManager.ensureNotReachHere(new Throwable("preUpload"), "preUpload:" + mapMutableMapOf);
                            c0r932.LIZJ(1, new RuntimeException("ImageGroupPreUploadTask，tosUri mapping failed"));
                            return;
                        }
                        Object obj2 = ((LinkedHashMap) imageGroupPreUploadTask3.b).get(publishImageModel.getPath());
                        Intrinsics.checkNotNull(obj2);
                        publishImageModel.setUri(((BDImageInfo) obj2).mImageTosKey);
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("pre upload complete , current index:");
                        sb.append(i2);
                        sb.append(", publishImageModel.localPath:");
                        sb.append(publishImageModel.getPath());
                        sb.append(", set uri:");
                        sb.append(publishImageModel.getUri());
                        C753920Tb1.LIZIZ(StringBuilderCache.release(sb));
                        i2 = i3;
                    }
                    C753920Tb1.LIZIZ("pre upload complete, start update image order");
                    List<ImageEditBean> listLIZLLL2 = ImageGroupPreUploadTask.LIZLLL(c0t42);
                    if (listLIZLLL2 != null) {
                        int i4 = 0;
                        for (Object obj3 : listLIZLLL2) {
                            int i5 = i4 + 1;
                            if (i4 < 0) {
                                CollectionsKt__CollectionsKt.throwIndexOverflow();
                            }
                            ImageEditBean imageEditBean = (ImageEditBean) obj3;
                            PublishImageModel publishImageModel2 = map.get(imageEditBean.getOriginalImageInfo().getOriginPath());
                            if (publishImageModel2 == null) {
                                publishImageModel2 = list.get(i4);
                            }
                            list.set(i4, publishImageModel2);
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("pre upload complete, currentIndex:");
                            sb2.append(i4);
                            sb2.append(", originIndex:");
                            sb2.append(CollectionsKt___CollectionsKt.indexOf(map.keySet(), imageEditBean.getOriginalImageInfo().getOriginPath()));
                            sb2.append("current localPath:");
                            sb2.append(list.get(i4).getPath());
                            sb2.append(", currentUri:");
                            sb2.append(list.get(i4).getUri());
                            C753920Tb1.LIZIZ(StringBuilderCache.release(sb2));
                            i4 = i5;
                        }
                    }
                    VideoCreation videoCreation = new VideoCreation();
                    videoCreation.imageGroupModel = list;
                    StringBuilder sb3 = new StringBuilder("upload success ");
                    List<PublishImageModel> imageGroupModel = videoCreation.imageGroupModel;
                    Intrinsics.checkNotNullExpressionValue(imageGroupModel, "imageGroupModel");
                    ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(imageGroupModel, 10));
                    Iterator<T> it3 = imageGroupModel.iterator();
                    while (it3.hasNext()) {
                        arrayList3.add(((PublishImageModel) it3.next()).getUri());
                    }
                    sb3.append(arrayList3);
                    C753150TZm.LIZ(sb3.toString());
                    Iterator<T> it4 = c0t42.LIZ.iterator();
                    while (true) {
                        if (it4.hasNext()) {
                            next2 = it4.next();
                            if (next2 instanceof C0T50) {
                                break;
                            }
                        } else {
                            next2 = null;
                            break;
                        }
                    }
                    if (!(next2 instanceof C0T50)) {
                        next2 = null;
                    }
                    C0T50 c0t50 = (C0T50) next2;
                    if (c0t50 != null && (publishModel2 = c0t50.LIZ) != null) {
                        ArrayList arrayList4 = new ArrayList();
                        for (PublishImageModel publishImageModel3 : list) {
                            String uri = publishImageModel3.getUri();
                            if (uri != null && (pair2 = TuplesKt.to(uri, publishImageModel3.getPath())) != null) {
                                arrayList4.add(pair2);
                            }
                        }
                        publishModel2.setLocalImages(arrayList4);
                    }
                    C753920Tb1.LIZIZ("upload success, cost " + ((System.currentTimeMillis() - imageGroupPreUploadTask3.f) + (imageGroupPreUploadTask3.e - imageGroupPreUploadTask3.d)));
                    c0r932.LIZIZ(new C0T4Z(videoCreation, new C0T4S(0L, 0L, 0L, 0L, 0L, 0, 0L, 0L, 0L, 1023)), false);
                    C1374160lkp.LIZJ();
                    return;
                }
                C753920Tb1.LIZIZ("pre upload cancel success");
                BDImageUploader bDImageUploader = this.LIZ.a;
                if (bDImageUploader == null) {
                    return;
                }
                bDImageUploader.close();
                return;
            }
            final ImageGroupPreUploadTask imageGroupPreUploadTask4 = this.LIZ;
            final C0R93 c0r933 = this.LIZLLL;
            final List<String> list2 = this.LJFF;
            LIZ(bDImageInfo, imageGroupPreUploadTask4, c0r933, "MSG_NOTIFY_UPLOAD_PROGRESS_UPDATE", new Function2<Integer, BDImageInfo, Unit>() { // from class: com.ss.android.ugc.aweme.wavepublish.imagegroup.ImageGroupPreUploadTask$run$4$onNotify$6
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(Integer num, BDImageInfo bDImageInfo2) {
                    int iIntValue = num.intValue();
                    BDImageInfo infoNotNull = bDImageInfo2;
                    Intrinsics.checkNotNullParameter(infoNotNull, "infoNotNull");
                    ImageGroupPreUploadTask imageGroupPreUploadTask5 = imageGroupPreUploadTask4;
                    List<String> list3 = list2;
                    int i6 = (int) j;
                    imageGroupPreUploadTask5.c.put(list3.get(iIntValue), Integer.valueOf(i6));
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("index:");
                    sb4.append(iIntValue);
                    sb4.append(" progress:");
                    sb4.append(i6);
                    C753920Tb1.LIZIZ(StringBuilderCache.release(sb4));
                    Iterator it5 = ((LinkedHashMap) imageGroupPreUploadTask5.c).values().iterator();
                    int iIntValue2 = 0;
                    while (it5.hasNext()) {
                        iIntValue2 += ((Number) it5.next()).intValue();
                    }
                    int size = iIntValue2 / list3.size();
                    StringBuilder sb5 = StringBuilderCache.get();
                    sb5.append("totalProgress:");
                    sb5.append(size);
                    C753920Tb1.LIZIZ(StringBuilderCache.release(sb5));
                    c0r933.LIZ(new C753040TZb(size / 100), DispatchPath.OUTER);
                    return Unit.INSTANCE;
                }
            });
            return;
        }
        BDImageUploader bDImageUploader2 = this.LIZ.a;
        if (bDImageUploader2 != null) {
            bDImageUploader2.close();
        }
        if (EnableOpenImageQualityReport.LIZ()) {
            return;
        }
        C753920Tb1.LIZIZ("pre upload complete start assemble models");
        List<PublishImageModel> list3 = this.LIZIZ;
        ImageGroupPreUploadTask imageGroupPreUploadTask5 = this.LIZ;
        C0R93 c0r934 = this.LIZLLL;
        C0T42 c0t422 = this.LIZJ;
        int i6 = 0;
        for (Object obj4 : list3) {
            int i7 = i6 + 1;
            if (i6 < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            PublishImageModel publishImageModel4 = (PublishImageModel) obj4;
            if (((LinkedHashMap) imageGroupPreUploadTask5.b).get(publishImageModel4.getPath()) == null) {
                Pair[] pairArr2 = new Pair[5];
                pairArr2[0] = TuplesKt.to("currentIndex", String.valueOf(i6));
                pairArr2[1] = TuplesKt.to("bdImageUploadResponseSize", String.valueOf(imageGroupPreUploadTask5.b.size()));
                pairArr2[2] = TuplesKt.to("preUploadedPaths", CollectionsKt___CollectionsKt.joinToString$default(((LinkedHashMap) imageGroupPreUploadTask5.b).keySet(), Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null));
                ArrayList arrayList5 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list3, 10));
                Iterator<T> it5 = list3.iterator();
                while (it5.hasNext()) {
                    arrayList5.add(((PublishImageModel) it5.next()).getPath());
                }
                pairArr2[3] = TuplesKt.to("neededUploadPaths", CollectionsKt___CollectionsKt.joinToString$default(arrayList5, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null));
                List<ImageEditBean> listLIZLLL3 = ImageGroupPreUploadTask.LIZLLL(c0t422);
                if (listLIZLLL3 != null) {
                    ArrayList arrayList6 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listLIZLLL3, 10));
                    Iterator<T> it6 = listLIZLLL3.iterator();
                    while (it6.hasNext()) {
                        arrayList6.add(((ImageEditBean) it6.next()).getEditPath());
                    }
                    String strJoinToString$default2 = CollectionsKt___CollectionsKt.joinToString$default(arrayList6, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null);
                    if (strJoinToString$default2 != null) {
                        str = strJoinToString$default2;
                    }
                }
                pairArr2[4] = TuplesKt.to("finalImagePaths", str);
                Map mapMutableMapOf2 = MapsKt__MapsKt.mutableMapOf(pairArr2);
                CreativeMonitorExperiment creativeMonitorExperiment2 = CreativeMonitorExperiment.LIZ;
                EnsureManager.ensureNotReachHere(new Throwable("preUpload"), "preUpload:" + mapMutableMapOf2);
                c0r934.LIZJ(1, new RuntimeException("ImageGroupPreUploadTask，tosUri mapping failed"));
                return;
            }
            Object obj5 = ((LinkedHashMap) imageGroupPreUploadTask5.b).get(publishImageModel4.getPath());
            Intrinsics.checkNotNull(obj5);
            publishImageModel4.setUri(((BDImageInfo) obj5).mImageTosKey);
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("pre upload complete , current index:");
            sb4.append(i6);
            sb4.append(", publishImageModel.localPath:");
            sb4.append(publishImageModel4.getPath());
            sb4.append(", set uri:");
            sb4.append(publishImageModel4.getUri());
            C753920Tb1.LIZIZ(StringBuilderCache.release(sb4));
            i6 = i7;
        }
        C753920Tb1.LIZIZ("pre upload complete, start update image order");
        List<ImageEditBean> listLIZLLL4 = ImageGroupPreUploadTask.LIZLLL(this.LIZJ);
        if (listLIZLLL4 != null) {
            List<PublishImageModel> list4 = this.LIZIZ;
            Map<String, PublishImageModel> map2 = this.LJ;
            int i8 = 0;
            for (Object obj6 : listLIZLLL4) {
                int i9 = i8 + 1;
                if (i8 < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                ImageEditBean imageEditBean2 = (ImageEditBean) obj6;
                PublishImageModel publishImageModel5 = map2.get(imageEditBean2.getOriginalImageInfo().getOriginPath());
                if (publishImageModel5 == null) {
                    publishImageModel5 = list4.get(i8);
                }
                list4.set(i8, publishImageModel5);
                StringBuilder sb5 = StringBuilderCache.get();
                sb5.append("pre upload complete, currentIndex:");
                sb5.append(i8);
                sb5.append(", originIndex:");
                sb5.append(CollectionsKt___CollectionsKt.indexOf(map2.keySet(), imageEditBean2.getOriginalImageInfo().getOriginPath()));
                sb5.append("current localPath:");
                sb5.append(list4.get(i8).getPath());
                sb5.append(", currentUri:");
                sb5.append(list4.get(i8).getUri());
                C753920Tb1.LIZIZ(StringBuilderCache.release(sb5));
                i8 = i9;
            }
        }
        VideoCreation videoCreation2 = new VideoCreation();
        videoCreation2.imageGroupModel = this.LIZIZ;
        StringBuilder sb6 = new StringBuilder("upload success ");
        List<PublishImageModel> imageGroupModel2 = videoCreation2.imageGroupModel;
        Intrinsics.checkNotNullExpressionValue(imageGroupModel2, "imageGroupModel");
        ArrayList arrayList7 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(imageGroupModel2, 10));
        Iterator<T> it7 = imageGroupModel2.iterator();
        while (it7.hasNext()) {
            arrayList7.add(((PublishImageModel) it7.next()).getUri());
        }
        sb6.append(arrayList7);
        C753150TZm.LIZ(sb6.toString());
        Iterator<T> it8 = this.LIZJ.LIZ.iterator();
        while (true) {
            if (it8.hasNext()) {
                next = it8.next();
                if (next instanceof C0T50) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        if (!(next instanceof C0T50)) {
            next = null;
        }
        C0T50 c0t502 = (C0T50) next;
        if (c0t502 != null && (publishModel = c0t502.LIZ) != null) {
            List<PublishImageModel> list5 = this.LIZIZ;
            ArrayList arrayList8 = new ArrayList();
            for (PublishImageModel publishImageModel6 : list5) {
                String uri2 = publishImageModel6.getUri();
                if (uri2 != null && (pair = TuplesKt.to(uri2, publishImageModel6.getPath())) != null) {
                    arrayList8.add(pair);
                }
            }
            publishModel.setLocalImages(arrayList8);
        }
        StringBuilder sb7 = new StringBuilder("upload success, cost ");
        long jCurrentTimeMillis = System.currentTimeMillis();
        ImageGroupPreUploadTask imageGroupPreUploadTask6 = this.LIZ;
        sb7.append((jCurrentTimeMillis - imageGroupPreUploadTask6.f) + (imageGroupPreUploadTask6.e - imageGroupPreUploadTask6.d));
        C753920Tb1.LIZIZ(sb7.toString());
        this.LIZLLL.LIZIZ(new C0T4Z(videoCreation2, new C0T4S(0L, 0L, 0L, 0L, 0L, 0, 0L, 0L, 0L, 1023)), false);
        C1374160lkp.LIZJ();
    }

    public static final void LIZ(BDImageInfo bDImageInfo, ImageGroupPreUploadTask imageGroupPreUploadTask, C0R93 c0r93, String str, Function2<? super Integer, ? super BDImageInfo, Unit> function2) {
        if (bDImageInfo == null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(str);
            sb.append(" and Null info ImageGroupPreUploadTask");
            String strRelease = StringBuilderCache.release(sb);
            Throwable th = new Throwable();
            CreativeMonitorExperiment creativeMonitorExperiment = CreativeMonitorExperiment.LIZ;
            EnsureManager.ensureNotReachHere(th, strRelease);
            BDImageUploader bDImageUploader = imageGroupPreUploadTask.a;
            if (bDImageUploader != null) {
                bDImageUploader.close();
            }
            LIZIZ(c0r93, bDImageInfo);
            return;
        }
        function2.invoke(Integer.valueOf(bDImageInfo.mFileIndex), bDImageInfo);
    }

    public ImageGroupPreUploadTask$run$4(ImageGroupPreUploadTask imageGroupPreUploadTask, List list, C0T42 c0t42, WaveNode.StartNodeCallback startNodeCallback, Map map, List list2, UploadAuthKeyConfig uploadAuthKeyConfig) {
        this.LIZ = imageGroupPreUploadTask;
        this.LIZIZ = list;
        this.LIZJ = c0t42;
        this.LIZLLL = startNodeCallback;
        this.LJ = map;
        this.LJFF = list2;
        this.LJI = uploadAuthKeyConfig;
    }
}
