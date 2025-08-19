package com.ss.android.ugc.gamora.editor.image;

import X.C0GHI;
import X.C0SDQ;
import X.C0SDR;
import X.C0SZY;
import X.C1G59;
import X.C2268221DjV;
import X.C2274461DtZ;
import X.C501980Jfd;
import X.C502030Jfi;
import X.C542530L9k;
import X.HandlerC285110Azi;
import android.app.Application;
import android.content.Context;
import android.os.Looper;
import android.text.TextUtils;
import androidx.lifecycle.LifecycleOwner;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.adaptation.singlecreation.SCreationPreventionActivity;
import com.ss.android.ugc.aweme.images.ImageAlbumData;
import com.ss.android.ugc.aweme.images.ImageEditBean;
import com.ss.android.ugc.aweme.images.ImagesBizModel;
import com.ss.android.ugc.aweme.property.OptimizeOriginTextPublish;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.android.ugc.gamora.editor.text.util.OriginTextSyntheticTask;
import com.ss.ugc.aweme.creative.PublishModel;
import com.ss.ugc.aweme.creative.UploadSaveModel;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Semaphore;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS309S0000000_12;
import kotlin.jvm.internal.AFLambdaS425S0000000_12;
import kotlin.jvm.internal.ALambdaS537S0200000_12;
import kotlin.jvm.internal.ALambdaS843S0100000_12;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;

/* loaded from: classes5.dex */
public final class VEImagePublishEditPresenter {
    public final LifecycleOwner LIZ;
    public final boolean LIZIZ;
    public final boolean LIZJ;
    public final TransmitHandler LIZLLL;
    public final Context LJ;
    public final ArrayList<Pair<C0SDQ, Integer>> LJFF;
    public final Object LJI;
    public final Lazy LJII;

    public final C0SZY LJFF() {
        return (C0SZY) this.LJII.getValue();
    }

    public static ArrayList LIZJ(int i) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new Semaphore(1));
        for (int i2 = 0; i2 < i; i2++) {
            arrayList.add(new Semaphore(0));
        }
        return arrayList;
    }

    public final void LJIIIIZZ(final Function0<Unit> function0) {
        TransmitHandler transmitHandler = this.LIZLLL;
        if (transmitHandler == null) {
            function0.invoke();
        } else {
            transmitHandler.post(new Runnable() { // from class: X.0Jbg
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    function0.invoke();
                }
            });
        }
    }

    public static boolean LJI(VideoPublishEditModel videoPublishEditModel, ImageAlbumData imageAlbumData) {
        List<ImageEditBean> imageAlbumItems;
        ImagesBizModel bizModel;
        if (imageAlbumData != null && (imageAlbumItems = imageAlbumData.getImageAlbumItems()) != null && imageAlbumItems.size() == 1 && (bizModel = imageAlbumData.getBizModel()) != null && bizModel.getFromCanvasTransfer() && !videoPublishEditModel.isOriginTextMode()) {
            return true;
        }
        return false;
    }

    public final void LIZ(VideoPublishEditModel model, String creationId, Function1<? super List<C0SDQ>, Unit> onAllImageFinishSynthetic, Function2<? super Integer, ? super String, Unit> function2) {
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(creationId, "creationId");
        Intrinsics.checkNotNullParameter(onAllImageFinishSynthetic, "onAllImageFinishSynthetic");
        LIZIZ(model, creationId, AFLambdaS425S0000000_12.get$arr$(39), onAllImageFinishSynthetic, function2);
    }

    public VEImagePublishEditPresenter(LifecycleOwner lifecycleOwner, boolean z, boolean z2, int i) {
        boolean z3;
        Object objInvoke;
        z = (i & 2) != 0 ? false : z;
        if ((i & 4) != 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        z2 = (i & 8) != 0 ? false : z2;
        this.LIZ = lifecycleOwner;
        this.LIZIZ = z;
        this.LIZJ = z3;
        TransmitHandler transmitHandler = null;
        if (lifecycleOwner != null) {
            if (z2) {
                ALambdaS843S0100000_12 aLambdaS843S0100000_12 = new ALambdaS843S0100000_12(this, 378);
                if (lifecycleOwner instanceof SCreationPreventionActivity) {
                    objInvoke = C2274461DtZ.LIZIZ((SCreationPreventionActivity) lifecycleOwner, aLambdaS843S0100000_12);
                } else {
                    objInvoke = aLambdaS843S0100000_12.invoke();
                }
                transmitHandler = (TransmitHandler) objInvoke;
            } else {
                HandlerC285110Azi handlerC285110Azi = new HandlerC285110Azi(lifecycleOwner);
                QmiHandler.setName2(handlerC285110Azi, "VEImagePublishEditPresenter_<init>");
                transmitHandler = handlerC285110Azi;
            }
        } else if (Looper.myLooper() != null) {
            TransmitHandler transmitHandler2 = new TransmitHandler();
            QmiHandler.setName2(transmitHandler2, "VEImagePublishEditPresenter_<init>");
            transmitHandler = transmitHandler2;
        }
        this.LIZLLL = transmitHandler;
        Application applicationLIZIZ = C2268221DjV.LIZIZ();
        Intrinsics.checkNotNullExpressionValue(applicationLIZIZ, "getApplication(...)");
        this.LJ = applicationLIZIZ;
        this.LJFF = new ArrayList<>();
        this.LJI = new Object();
        this.LJII = LazyKt__LazyJVMKt.lazy(AFLambdaS309S0000000_12.get$arr$(547));
    }

    public final void LJIIIZ(String str, final C502030Jfi c502030Jfi, final VideoPublishEditModel videoPublishEditModel, final List<? extends Semaphore> list) {
        File parentFile;
        String creationId = str;
        C1G59.LJIILIIL(C0GHI.LIZIZ, "useVEEditorSyntheticSingleImage start");
        C0SDR c0sdr = C0SDR.LIZ;
        if (TextUtils.isEmpty(creationId)) {
            creationId = videoPublishEditModel.getEditContextModel().getCreationId();
        }
        final String path = c0sdr.LJ(0, creationId);
        File file = new File(path);
        File parentFile2 = file.getParentFile();
        if (parentFile2 != null && !parentFile2.exists() && (parentFile = file.getParentFile()) != null) {
            parentFile.mkdir();
        }
        PublishModel publishModel = videoPublishEditModel.getPublishModel();
        Intrinsics.checkNotNullParameter(path, "path");
        UploadSaveModel uploadSaveModel = new UploadSaveModel(false, false, null, null, 0, false, false, false, 0);
        if (TextUtils.isEmpty(uploadSaveModel.getLocalTempPath())) {
            uploadSaveModel.setLocalTempPath(path);
            File file2 = new File(uploadSaveModel.getLocalTempPath());
            if (!file2.getParentFile().exists()) {
                file2.getParentFile().mkdir();
            }
        }
        uploadSaveModel.setSaveType(1);
        publishModel.setSaveModel(uploadSaveModel);
        C2268221DjV.LIZ().LJIIJJI().LJJI().createSingleImageSynthesisFuture(this.LJ, videoPublishEditModel).LIZLLL(Task.BACKGROUND_EXECUTOR, new Runnable() { // from class: com.ss.android.ugc.gamora.editor.image.VEImagePublishEditPresenter$useVEEditorSyntheticSingleImage$1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                File file3 = new File(path);
                final C502030Jfi c502030Jfi2 = c502030Jfi;
                VEImagePublishEditPresenter vEImagePublishEditPresenter = this;
                List<Semaphore> list2 = list;
                VideoPublishEditModel videoPublishEditModel2 = videoPublishEditModel;
                final String str2 = path;
                if (!file3.exists()) {
                    Function2<Integer, String, Unit> function2 = c502030Jfi2.LJFF;
                    if (function2 != null) {
                        function2.invoke(-1, "Synthetic Image failed");
                    }
                    vEImagePublishEditPresenter.LJIIIIZZ(new ALambdaS843S0100000_12(c502030Jfi2, 379));
                    C1G59.LJI(C0GHI.LIZIZ, "useVEEditorSyntheticSingleImage synthetic Image failed");
                    list2.get(1).release();
                    return;
                }
                C501980Jfd c501980JfdLIZIZ = C542530L9k.LIZIZ(vEImagePublishEditPresenter.LJ, videoPublishEditModel2);
                final int i = c501980JfdLIZIZ.LIZ;
                final int i2 = c501980JfdLIZIZ.LIZIZ;
                vEImagePublishEditPresenter.LJIIIIZZ(new Function0<Unit>() { // from class: com.ss.android.ugc.gamora.editor.image.VEImagePublishEditPresenter$useVEEditorSyntheticSingleImage$1$1$2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public /* bridge */ /* synthetic */ Unit invoke() {
                        Function2<Integer, C0SDQ, Unit> function22 = c502030Jfi2.LJ;
                        if (function22 != null) {
                            String str3 = str2;
                            float f = i;
                            float f2 = i2;
                            function22.invoke(0, new C0SDQ(str3, f, f2, f, f2, 8));
                        }
                        return Unit.INSTANCE;
                    }
                });
                float f = i;
                float f2 = i2;
                vEImagePublishEditPresenter.LJFF.add(new Pair<>(new C0SDQ(str2, f, f2, f, f2, 8), 0));
                vEImagePublishEditPresenter.LJIIIIZZ(new ALambdaS537S0200000_12(c502030Jfi2, vEImagePublishEditPresenter, 99));
                ArrayList<Pair<C0SDQ, Integer>> arrayList = vEImagePublishEditPresenter.LJFF;
                ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
                Iterator<Pair<C0SDQ, Integer>> it = arrayList.iterator();
                while (it.hasNext()) {
                    arrayList2.add(it.next().getFirst());
                }
                vEImagePublishEditPresenter.LJIIIIZZ(new ALambdaS537S0200000_12(c502030Jfi2, (C502030Jfi) arrayList2, (List<C0SDQ>) 100));
                C1G59.LJI(C0GHI.LIZIZ, "useVEEditorSyntheticSingleImage synthetic Image success");
                videoPublishEditModel2.canvasVideoData = null;
                list2.get(1).release();
            }
        });
    }

    public final void LIZIZ(VideoPublishEditModel model, String creationId, Function2<? super Integer, ? super ImageEditBean, Boolean> imageFilter, Function1<? super List<C0SDQ>, Unit> onAllImageFinishSynthetic, Function2<? super Integer, ? super String, Unit> function2) {
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(creationId, "creationId");
        Intrinsics.checkNotNullParameter(imageFilter, "imageFilter");
        Intrinsics.checkNotNullParameter(onAllImageFinishSynthetic, "onAllImageFinishSynthetic");
        LJII(this, model, creationId, imageFilter, null, null, onAllImageFinishSynthetic, null, null, function2, 864);
    }

    public static void LJ(VEImagePublishEditPresenter vEImagePublishEditPresenter, VideoPublishEditModel model, IntRange indices, Function1 function1, Function2 function2, int i) {
        Function2 function22 = function2;
        Function1 function12 = function1;
        final Function1 function13 = null;
        if ((i & 32) != 0) {
            function12 = null;
        }
        if ((i & 64) != 0) {
            function22 = null;
        }
        vEImagePublishEditPresenter.getClass();
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(indices, "indices");
        String str = "";
        if (model.getImageAlbumData() == null) {
            vEImagePublishEditPresenter.LJIIIIZZ(new Function0<Unit>() { // from class: com.ss.android.ugc.gamora.editor.image.VEImagePublishEditPresenter$restoreVeImageFromModel$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Unit invoke() {
                    Function1<List<C0SDQ>, Unit> function14 = function13;
                    if (function14 != null) {
                        function14.invoke(new ArrayList());
                    }
                    return Unit.INSTANCE;
                }
            });
            C1G59.LJI(C0GHI.LIZIZ, "imageAlbumData is null !!");
            return;
        }
        List listSlice = CollectionsKt___CollectionsKt.slice((List) model.getImageAlbumData().getImageAlbumItems(), indices);
        int size = listSlice.size();
        ArrayList arrayListLIZJ = LIZJ(size);
        C502030Jfi c502030Jfi = new C502030Jfi(function22, null, null, null, null, function12);
        if (model.isOriginTextMode() && ((Boolean) OptimizeOriginTextPublish.LIZ.getValue()).booleanValue()) {
            ArrayList arrayList = new ArrayList();
            int i2 = 0;
            for (Object obj : listSlice) {
                int i3 = i2 + 1;
                if (i2 < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                String str2 = str;
                OriginTextSyntheticTask originTextSyntheticTaskLJIILJJIL = C2268221DjV.LIZ().LJIIZILJ().LJIILJJIL(str2, vEImagePublishEditPresenter.LJFF(), c502030Jfi, model, (ImageEditBean) obj, i2, vEImagePublishEditPresenter.LIZLLL, vEImagePublishEditPresenter.LJI, arrayList, arrayListLIZJ, size, vEImagePublishEditPresenter.LIZIZ);
                if (!Intrinsics.areEqual(ThreadMethodProxy.getLooperThread(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()), ThreadMethodProxy.currentThread())) {
                    originTextSyntheticTaskLJIILJJIL.run();
                } else {
                    vEImagePublishEditPresenter.LJFF().LIZIZ(originTextSyntheticTaskLJIILJJIL);
                }
                i2 = i3;
                str = str2;
            }
            return;
        }
        if (LJI(model, model.getImageAlbumData())) {
            vEImagePublishEditPresenter.LJIIIZ("", c502030Jfi, model, arrayListLIZJ);
            return;
        }
        ArrayList arrayList2 = new ArrayList();
        int i4 = 0;
        for (Object obj2 : listSlice) {
            int i5 = i4 + 1;
            if (i4 < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            vEImagePublishEditPresenter.LJFF().LIZIZ(C2268221DjV.LIZ().LJJLI().LJIIL(str, vEImagePublishEditPresenter.LJFF(), c502030Jfi, model, (ImageEditBean) obj2, i4, vEImagePublishEditPresenter.LIZLLL, vEImagePublishEditPresenter.LJI, arrayList2, arrayListLIZJ, size, false, vEImagePublishEditPresenter.LIZIZ, true));
            i4 = i5;
            str = str;
        }
    }

    public static void LIZLLL(VEImagePublishEditPresenter vEImagePublishEditPresenter, VideoPublishEditModel model, int i, int i2, Function1 function1, Function1 function12, Function1 function13, Function1 function14, Function2 function2) {
        vEImagePublishEditPresenter.getClass();
        Intrinsics.checkNotNullParameter(model, "model");
        LJII(vEImagePublishEditPresenter, model, "", null, function1, function12, function13, function14, function2, null, 16);
    }

    public static void LJII(VEImagePublishEditPresenter vEImagePublishEditPresenter, VideoPublishEditModel videoPublishEditModel, String str, Function2 function2, Function1 function1, Function1 function12, Function1 function13, Function1 function14, Function2 function22, Function2 function23, int i) {
        Function2 function24 = function22;
        Function1 function15 = function14;
        AFLambdaS425S0000000_12 aFLambdaS425S0000000_12 = function2;
        Function1 function16 = function12;
        Function1 function17 = function1;
        final Function1 function18 = function13;
        String str2 = str;
        if ((i & 2) != 0) {
            str2 = "";
        }
        if ((i & 16) != 0) {
            aFLambdaS425S0000000_12 = AFLambdaS425S0000000_12.get$arr$(40);
        }
        Function2 function25 = null;
        if ((i & 32) != 0) {
            function17 = null;
        }
        if ((i & 64) != 0) {
            function16 = null;
        }
        if ((i & 128) != 0) {
            function18 = null;
        }
        if ((i & 256) != 0) {
            function15 = null;
        }
        if ((i & 512) != 0) {
            function24 = null;
        }
        if ((i & 1024) == 0) {
            function25 = function23;
        }
        vEImagePublishEditPresenter.getClass();
        vEImagePublishEditPresenter.LJFF.clear();
        if (videoPublishEditModel.getImageAlbumData() == null) {
            if (function25 != null) {
                function25.invoke(-1, "Synthetic Image failed");
            }
            vEImagePublishEditPresenter.LJIIIIZZ(new Function0<Unit>() { // from class: com.ss.android.ugc.gamora.editor.image.VEImagePublishEditPresenter$restoreVeImageFromModelWithImageFilter$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Unit invoke() {
                    Function1<List<C0SDQ>, Unit> function19 = function18;
                    if (function19 != null) {
                        function19.invoke(new ArrayList());
                    }
                    return Unit.INSTANCE;
                }
            });
            C1G59.LJI(C0GHI.LIZIZ, "imageAlbumData is null !!");
            return;
        }
        List<ImageEditBean> imageAlbumItems = videoPublishEditModel.getImageAlbumData().getImageAlbumItems();
        ArrayList arrayList = new ArrayList();
        int i2 = 0;
        for (Object obj : imageAlbumItems) {
            int i3 = i2 + 1;
            if (i2 < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            if (((Boolean) aFLambdaS425S0000000_12.invoke(Integer.valueOf(i2), obj)).booleanValue()) {
                arrayList.add(obj);
            }
            i2 = i3;
        }
        int size = arrayList.size();
        ArrayList arrayListLIZJ = LIZJ(size);
        C502030Jfi c502030Jfi = new C502030Jfi(function24, function25, function17, function16, function18, function15);
        if (videoPublishEditModel.isOriginTextMode() && ((Boolean) OptimizeOriginTextPublish.LIZ.getValue()).booleanValue()) {
            Iterator it = arrayList.iterator();
            int i4 = 0;
            while (it.hasNext()) {
                Object next = it.next();
                int i5 = i4 + 1;
                if (i4 < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                String str3 = str2;
                OriginTextSyntheticTask originTextSyntheticTaskLJIILJJIL = C2268221DjV.LIZ().LJIIZILJ().LJIILJJIL(str2, vEImagePublishEditPresenter.LJFF(), c502030Jfi, videoPublishEditModel, (ImageEditBean) next, i4, vEImagePublishEditPresenter.LIZLLL, vEImagePublishEditPresenter.LJI, vEImagePublishEditPresenter.LJFF, arrayListLIZJ, size, vEImagePublishEditPresenter.LIZIZ);
                if (!Intrinsics.areEqual(ThreadMethodProxy.getLooperThread(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()), ThreadMethodProxy.currentThread())) {
                    originTextSyntheticTaskLJIILJJIL.run();
                } else {
                    vEImagePublishEditPresenter.LJFF().LIZIZ(originTextSyntheticTaskLJIILJJIL);
                }
                i4 = i5;
                str2 = str3;
            }
            return;
        }
        if (LJI(videoPublishEditModel, videoPublishEditModel.getImageAlbumData())) {
            vEImagePublishEditPresenter.LJIIIZ(str2, c502030Jfi, videoPublishEditModel, arrayListLIZJ);
            return;
        }
        Iterator it2 = arrayList.iterator();
        int i6 = 0;
        while (it2.hasNext()) {
            Object next2 = it2.next();
            int i7 = i6 + 1;
            if (i6 < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            vEImagePublishEditPresenter.LJFF().LIZIZ(C2268221DjV.LIZ().LJJLI().LJIIL(str2, vEImagePublishEditPresenter.LJFF(), c502030Jfi, videoPublishEditModel, (ImageEditBean) next2, i6, vEImagePublishEditPresenter.LIZLLL, vEImagePublishEditPresenter.LJI, vEImagePublishEditPresenter.LJFF, arrayListLIZJ, size, false, vEImagePublishEditPresenter.LIZIZ, vEImagePublishEditPresenter.LIZJ));
            i6 = i7;
        }
    }
}
