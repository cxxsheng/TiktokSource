package com.ss.android.ugc.gamora.editor.text.util;

import X.C0SDK;
import X.C0SDM;
import X.C0SDQ;
import X.C0SDR;
import X.C0SZY;
import X.C1776250wDM;
import X.C1898770zOy;
import X.C1G59;
import X.C2317371Fga;
import X.C502030Jfi;
import Y.AComparatorS796S0100000_12;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.images.ImageEditBean;
import com.ss.android.ugc.aweme.images.ImageSyntheticData;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.utils.FileUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.vesdk.VEUtils;
import com.xiaomi.mipush.sdk.Constants;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Semaphore;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt__MutableCollectionsJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final class OriginTextSyntheticTask implements Runnable {
    public CallbackRunnable _d_p;
    public final String a;
    public final C502030Jfi b;
    public final VideoPublishEditModel c;
    public final ImageEditBean d;
    public final int e;
    public final Object f;
    public final List<Pair<C0SDQ, Integer>> g;
    public final List<Semaphore> h;
    public final int i;
    public final boolean j;

    @Override // java.lang.Runnable
    public final void run() {
        try {
            LIZIZ();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.ga.ed.tex.uti.OriginTextSyntheticTask", "ru", "java/lang/Throwable", ProfileManager.VERSION);
            C1G59.LJIIIIZZ(C1776250wDM.LIZIZ, "OriginTextSyntheticTask", th);
        }
    }

    public final void LIZIZ() throws InterruptedException {
        String creationId;
        File parentFile;
        String syntheticPath;
        boolean z = true;
        if (this.j) {
            ImageSyntheticData syntheticData = this.d.getSyntheticData();
            if (syntheticData != null) {
                syntheticPath = syntheticData.getSyntheticPath();
            } else {
                syntheticPath = null;
            }
            if (FileUtils.LIZ(syntheticPath)) {
                if (this.d.getSyntheticData() != null) {
                    ImageSyntheticData syntheticData2 = this.d.getSyntheticData();
                    Intrinsics.checkNotNull(syntheticData2);
                    if (syntheticData2.getSyntheticScene() != 0) {
                        ImageSyntheticData syntheticData3 = this.d.getSyntheticData();
                        Intrinsics.checkNotNull(syntheticData3);
                        syntheticData3.setSyntheticScene(1);
                    }
                }
                ImageSyntheticData syntheticData4 = this.d.getSyntheticData();
                Intrinsics.checkNotNull(syntheticData4);
                String syntheticPath2 = syntheticData4.getSyntheticPath();
                Intrinsics.checkNotNull(syntheticPath2);
                ImageSyntheticData syntheticData5 = this.d.getSyntheticData();
                Intrinsics.checkNotNull(syntheticData5);
                float uiWidth = syntheticData5.getUiWidth();
                ImageSyntheticData syntheticData6 = this.d.getSyntheticData();
                Intrinsics.checkNotNull(syntheticData6);
                float uiHeight = syntheticData6.getUiHeight();
                ImageSyntheticData syntheticData7 = this.d.getSyntheticData();
                Intrinsics.checkNotNull(syntheticData7);
                float imageWidth = syntheticData7.getImageWidth();
                ImageSyntheticData syntheticData8 = this.d.getSyntheticData();
                Intrinsics.checkNotNull(syntheticData8);
                LIZ(syntheticPath2, new C0SDM(uiWidth, uiHeight, imageWidth, syntheticData8.getImageHeight()));
                return;
            }
        }
        this.d.setSyntheticData(null);
        C0SDR c0sdr = C0SDR.LIZ;
        if (TextUtils.isEmpty(this.a)) {
            creationId = this.c.getEditContextModel().getCreationId();
        } else {
            creationId = this.a;
        }
        String strLJ = c0sdr.LJ(this.e, creationId);
        File fileLIZ = C1898770zOy.LIZ(strLJ, false);
        File parentFile2 = fileLIZ.getParentFile();
        if (parentFile2 != null && !parentFile2.exists() && (parentFile = fileLIZ.getParentFile()) != null) {
            parentFile.mkdirs();
        }
        C2317371Fga.LJ();
        int iResizeImage = VEUtils.resizeImage(this.d.getEditPath(), strLJ, this.d.getWidth(), this.d.getHeight(), VEUtils.ImgType.Img_jpeg, 100, true);
        if (iResizeImage != 0) {
            z = false;
        }
        C0SDM c0sdm = new C0SDM(this.d.getWidth(), this.d.getHeight(), this.d.getWidth(), this.d.getHeight());
        if (z) {
            LIZ(strLJ, c0sdm);
            return;
        }
        if (FileUtils.LIZ(this.d.getEditPath())) {
            LIZ(this.d.getEditPath(), c0sdm);
            return;
        }
        Function2<Integer, String, Unit> function2 = this.b.LJFF;
        if (function2 == null) {
            return;
        }
        function2.invoke(Integer.valueOf(iResizeImage), "Synthetic Image failed");
    }

    public final void LIZ(String str, C0SDM c0sdm) throws InterruptedException {
        int i;
        if (this.e == 0) {
            Function1<C0SDQ, Unit> function1 = this.b.LIZ;
            if (function1 != null) {
                function1.invoke(new C0SDQ(c0sdm.LIZ, c0sdm.LIZIZ, c0sdm.LIZJ, c0sdm.LIZLLL, str, this.d.getEditPath()));
            }
            Function1<String, Unit> function12 = this.b.LIZIZ;
            if (function12 != null) {
                function12.invoke(str);
            }
        }
        if (this.j && this.d.getSyntheticData() == null) {
            ImageEditBean imageEditBean = this.d;
            float f = c0sdm.LIZ;
            float f2 = c0sdm.LIZIZ;
            float f3 = c0sdm.LIZJ;
            float f4 = c0sdm.LIZLLL;
            if (C0SDK.LIZIZ(imageEditBean)) {
                i = 2;
            } else {
                i = 0;
            }
            imageEditBean.setSyntheticData(new ImageSyntheticData(str, f, f2, f3, f4, i));
        }
        this.h.get(this.e).acquire();
        this.g.add(new Pair<>(new C0SDQ(c0sdm.LIZ, c0sdm.LIZIZ, c0sdm.LIZJ, c0sdm.LIZLLL, str, this.d.getEditPath()), Integer.valueOf(this.e)));
        Function2<Integer, C0SDQ, Unit> function2 = this.b.LJ;
        if (function2 != null) {
            function2.invoke(Integer.valueOf(this.e), new C0SDQ(c0sdm.LIZ, c0sdm.LIZIZ, c0sdm.LIZJ, c0sdm.LIZLLL, str, this.d.getEditPath()));
        }
        if (this.g.size() == this.i) {
            CollectionsKt__MutableCollectionsJVMKt.sortWith(this.g, new AComparatorS796S0100000_12((OriginTextSyntheticTask$doCallBack$1) new Function2<Pair<? extends C0SDQ, ? extends Integer>, Pair<? extends C0SDQ, ? extends Integer>, Integer>() { // from class: com.ss.android.ugc.gamora.editor.text.util.OriginTextSyntheticTask$doCallBack$1
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Integer invoke(Pair<? extends C0SDQ, ? extends Integer> pair, Pair<? extends C0SDQ, ? extends Integer> pair2) {
                    return Integer.valueOf(pair.getSecond().intValue() - pair2.getSecond().intValue());
                }
            }, 4));
            Function1<List<String>, Unit> function13 = this.b.LIZLLL;
            if (function13 != null) {
                List<Pair<C0SDQ, Integer>> list = this.g;
                ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    arrayList.add(((C0SDQ) ((Pair) it.next()).getFirst()).LIZ);
                }
                function13.invoke(arrayList);
            }
            List<Pair<C0SDQ, Integer>> list2 = this.g;
            ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10));
            Iterator<T> it2 = list2.iterator();
            while (it2.hasNext()) {
                arrayList2.add(((Pair) it2.next()).getFirst());
            }
            Function1<List<C0SDQ>, Unit> function14 = this.b.LIZJ;
            if (function14 != null) {
                function14.invoke(arrayList2);
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("all success, ");
            sb.append(CollectionsKt___CollectionsKt.joinToString$default(this.g, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null));
            StringBuilderCache.release(sb);
        }
        this.h.get(this.e + 1).release();
    }

    public OriginTextSyntheticTask(String creationId, C0SZY dispatcher, C502030Jfi callbackUnion, VideoPublishEditModel model, ImageEditBean imageEditBean, int i, Object lock, List syntheticImageList, List semaList, int i2, boolean z) {
        Intrinsics.checkNotNullParameter(creationId, "creationId");
        Intrinsics.checkNotNullParameter(dispatcher, "dispatcher");
        Intrinsics.checkNotNullParameter(callbackUnion, "callbackUnion");
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(imageEditBean, "imageEditBean");
        Intrinsics.checkNotNullParameter(lock, "lock");
        Intrinsics.checkNotNullParameter(syntheticImageList, "syntheticImageList");
        Intrinsics.checkNotNullParameter(semaList, "semaList");
        this.a = creationId;
        this.b = callbackUnion;
        this.c = model;
        this.d = imageEditBean;
        this.e = i;
        this.f = lock;
        this.g = syntheticImageList;
        this.h = semaList;
        this.i = i2;
        this.j = z;
    }
}
