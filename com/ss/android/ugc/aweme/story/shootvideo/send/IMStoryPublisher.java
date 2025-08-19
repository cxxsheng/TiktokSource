package com.ss.android.ugc.aweme.story.shootvideo.send;

import X.C0HJ8;
import X.C0TRS;
import X.C0TU4;
import X.C1776250wDM;
import X.C1893040zFj;
import X.C1G59;
import X.C2268221DjV;
import X.C2317371Fga;
import X.C410370FwG;
import X.C542850LAq;
import X.C559490LqC;
import X.C701330RWe;
import X.C705370Reu;
import X.C708630RkA;
import X.C755690Tds;
import X.C755790Te2;
import X.C757900ThR;
import X.InterfaceC744470T2c;
import android.app.Activity;
import android.app.Application;
import android.graphics.Bitmap;
import android.text.TextUtils;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import bolts.Task;
import bolts.TaskCompletionSource;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.service.shoot.IImPublishShareService;
import com.ss.android.ugc.aweme.images.ImageEditBean;
import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;
import com.ss.android.ugc.aweme.mvtheme.MvCreateVideoData;
import com.ss.android.ugc.aweme.shortvideo.SynthetiseResult;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModelExt;
import com.ss.android.ugc.aweme.shortvideo.model.FrameItem;
import com.ss.android.ugc.aweme.shortvideo.permission.CreativePermissionManager;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import com.ss.android.ugc.aweme.tools.extract.UploadFrameExtractorHelper;
import com.ss.android.ugc.gamora.editor.image.VEImagePublishEditPresenter;
import com.ss.android.vesdk.VEUtils;
import java.io.File;
import java.io.FileOutputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Pair;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS425S0000000_12;
import kotlin.jvm.internal.ALambdaS50S1300000_18;
import kotlin.jvm.internal.ALambdaS585S0200000_9;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes11.dex */
public final class IMStoryPublisher {
    public static final List<C755690Tds<SynthetiseResult>> LJ = new ArrayList();
    public static final List<C755790Te2> LJFF = new CopyOnWriteArrayList();
    public final Activity LIZ;
    public final VideoPublishEditModel LIZIZ;
    public final String LIZJ;
    public boolean LIZLLL;

    public final void LIZ(Runnable runnable) {
        this.LIZIZ.setEditPageIMShare(false);
        CreativeStyleToastFactory.LIZIZ(R.string.__res_0x7f11577e, this.LIZ);
        if (runnable != null) {
            runnable.run();
        }
    }

    public static String LIZIZ(String str) {
        File file = new File(str);
        if (file.length() > 524288) {
            return C0HJ8.LIZJ(C757900ThR.LIZLLL(C757900ThR.LIZJ(new File(str))));
        }
        return C0HJ8.LIZ(file, null);
    }

    public static String LIZJ(VideoPublishEditModel videoPublishEditModel) {
        List<C0TRS> listLIZIZ;
        String str;
        C0TRS c0trs;
        ArrayList<FrameItem> arrayList;
        FrameItem frameItem;
        Application application = C2317371Fga.LIZ;
        Intrinsics.checkNotNullExpressionValue(application, "application");
        C0TU4 c0tu4LIZ = UploadFrameExtractorHelper.LIZ(application, videoPublishEditModel);
        String path = null;
        if (c0tu4LIZ != null) {
            listLIZIZ = c0tu4LIZ.LIZIZ();
        } else {
            listLIZIZ = null;
        }
        if (C410370FwG.LIZ(listLIZIZ)) {
            str = "";
        } else if (listLIZIZ != null && (c0trs = listLIZIZ.get(0)) != null) {
            str = c0trs.LIZ;
        } else {
            str = null;
        }
        if (TextUtils.isEmpty(str)) {
            try {
                HashMap<Integer, ArrayList<FrameItem>> framesV1 = videoPublishEditModel.extractFramesModel.getFramesV1();
                if (framesV1 != null && (arrayList = framesV1.get(0)) != null && (frameItem = arrayList.get(0)) != null) {
                    path = frameItem.getPath();
                }
                if (!TextUtils.isEmpty(path)) {
                    return path;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sto2.sho9.sen4.ims2", "gfirpat", "java/lang/Exception", ProfileManager.VERSION);
                return str;
            }
        }
        return str;
    }

    public static void LJIIIIZZ(String str) throws Throwable {
        float width;
        float height;
        Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile(str);
        if (bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile != null && 240 <= bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile.getWidth() && 240 <= bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile.getHeight()) {
            if (bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile.getWidth() < bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile.getHeight()) {
                height = ReportExperiment.MASK_REPORT;
                width = (height / bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile.getWidth()) * bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile.getHeight();
            } else {
                width = ReportExperiment.MASK_REPORT;
                height = (width / bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile.getHeight()) * bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile.getWidth();
            }
            Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile, (int) height, (int) width, true);
            Intrinsics.checkNotNullExpressionValue(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap, "createScaledBitmap(...)");
            LJI(str, bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap, false);
        }
    }

    public final void LJII(String str) {
        Object obj;
        Object obj2;
        if (!CreativePermissionManager.LJFF(9, this.LIZ)) {
            return;
        }
        Map<String, Object> map = this.LIZIZ.mutiData;
        Object obj3 = null;
        if (map != null) {
            obj = map.get("is_select_publish");
        } else {
            obj = null;
        }
        Map<String, Object> map2 = this.LIZIZ.mutiData;
        if (map2 != null) {
            obj2 = map2.get("from_long_press_panel");
        } else {
            obj2 = null;
        }
        if (obj2 instanceof Boolean) {
            obj3 = obj2;
        }
        Boolean bool = Boolean.TRUE;
        if (Intrinsics.areEqual(obj3, bool)) {
            C559490LqC.LIZIZ(30L);
        }
        if (!this.LIZIZ.isOnlySeeOne) {
            if ((obj == null || ((obj instanceof Boolean) && Intrinsics.areEqual(obj, Boolean.FALSE))) && !Intrinsics.areEqual(obj3, bool) && !C701330RWe.LJJIJ(this.LIZIZ.getEditReportModel().getShootWay())) {
                C1893040zFj.LJFF(11, str, C542850LAq.LJII(".png"), false, false, null);
            }
        }
    }

    public final void LJIIJ(Runnable runnable, IImPublishShareService.IPublishShareCallBack<Boolean> iPublishShareCallBack) {
        LJIIJJI(AFLambdaS425S0000000_12.get$arr$(30), runnable, iPublishShareCallBack);
    }

    public IMStoryPublisher(Activity activity, VideoPublishEditModel mModel) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(mModel, "mModel");
        this.LIZ = activity;
        this.LIZIZ = mModel;
        this.LIZJ = "_video_cover";
    }

    public final Task<String> LJ(String str, boolean z) throws Throwable {
        Pair pair;
        float f;
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        if (z) {
            int outputWidth = this.LIZIZ.getTranscodingModel().getOutputWidth();
            int outputHeight = this.LIZIZ.getTranscodingModel().getOutputHeight();
            if (240 <= outputWidth && 240 <= outputHeight) {
                float f2 = ReportExperiment.MASK_REPORT;
                if (outputWidth < outputHeight) {
                    f = (f2 / outputWidth) * outputHeight;
                } else {
                    float f3 = outputWidth * (f2 / outputHeight);
                    f = f2;
                    f2 = f3;
                }
                pair = new Pair(Float.valueOf(f2), Float.valueOf(f));
            } else {
                pair = new Pair(Float.valueOf(outputWidth), Float.valueOf(outputHeight));
            }
        } else {
            pair = new Pair(-1, -1);
        }
        Bitmap videoFrame = VEUtils.getVideoFrame(str, 0, ((Number) pair.getFirst()).intValue(), ((Number) pair.getSecond()).intValue(), false);
        if (videoFrame != null) {
            String strLIZIZ = new C705370Reu(this.LIZ.getApplication()).LIZIZ();
            Intrinsics.checkNotNullExpressionValue(strLIZIZ, "generatePhotoPath(...)");
            LJI(strLIZIZ, videoFrame, z);
            taskCompletionSource.LIZJ(strLIZIZ);
        } else {
            taskCompletionSource.LIZJ("");
        }
        Task<String> task = taskCompletionSource.getTask();
        Intrinsics.checkNotNullExpressionValue(task, "getTask(...)");
        return task;
    }

    public static void LJI(String str, Bitmap bitmap, boolean z) throws Throwable {
        FileOutputStream fileOutputStream;
        File file = new File(str);
        if (file.exists()) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file);
        }
        FileOutputStream fileOutputStream2 = null;
        try {
            try {
                try {
                    fileOutputStream = new FileOutputStream(file);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sto2.sho9.sen4.ims2", "sabittloc", "java/lang/Exception", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    return;
                }
            } catch (Exception e2) {
                e = e2;
            }
        } catch (Throwable th) {
            th = th;
            fileOutputStream = fileOutputStream2;
        }
        try {
            bitmap.compress(Bitmap.CompressFormat.JPEG, 80, fileOutputStream);
            fileOutputStream.flush();
            if (z) {
                LJIIIIZZ(str);
            }
            bitmap.recycle();
            fileOutputStream.close();
        } catch (Exception e3) {
            e = e3;
            fileOutputStream2 = fileOutputStream;
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sto2.sho9.sen4.ims2", "sabittloc", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            bitmap.recycle();
            if (fileOutputStream2 != null) {
                fileOutputStream2.close();
            }
        } catch (Throwable th2) {
            th = th2;
            bitmap.recycle();
            if (fileOutputStream != null) {
                try {
                    fileOutputStream.close();
                    throw th;
                } catch (Exception e4) {
                    CatcherTrace.reportThrowable(e4, "c.s.a.u.aw.sto2.sho9.sen4.ims2", "sabittloc", "java/lang/Exception", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e4);
                    throw th;
                }
            }
            throw th;
        }
    }

    public final void LJIIIZ(Function2<? super Integer, ? super ImageEditBean, Boolean> function2, Runnable runnable, IImPublishShareService.IPublishShareCallBack<Boolean> iPublishShareCallBack) {
        VideoPublishEditModel videoPublishEditModelMakeCopy = VideoPublishEditModel.makeCopy(this.LIZIZ);
        InterfaceC744470T2c interfaceC744470T2cLJIIZILJ = C2268221DjV.LIZ().LJIIZILJ();
        Activity activity = this.LIZ;
        Intrinsics.checkNotNull(videoPublishEditModelMakeCopy);
        interfaceC744470T2cLJIIZILJ.LJJJJI(activity, videoPublishEditModelMakeCopy);
        String strLIZJ = LIZJ(videoPublishEditModelMakeCopy);
        if (!(this.LIZ instanceof FragmentActivity)) {
            C1G59.LJI(C1776250wDM.LIZIZ, "shareImageFromEditPage >>>  firstFramePath is empty");
            LIZ(runnable);
            return;
        }
        VEImagePublishEditPresenter vEImagePublishEditPresenter = new VEImagePublishEditPresenter((LifecycleOwner) this.LIZ, false, false, 14);
        String creationId = videoPublishEditModelMakeCopy.getEditContextModel().getCreationId();
        if (creationId == null) {
            creationId = "";
        }
        vEImagePublishEditPresenter.LIZIZ(videoPublishEditModelMakeCopy, creationId, function2, new ALambdaS50S1300000_18(this, (IMStoryPublisher) runnable, (Runnable) strLIZJ, (String) iPublishShareCallBack, (IImPublishShareService.IPublishShareCallBack<Boolean>) 4), new ALambdaS585S0200000_9(this, runnable, 15));
    }

    public final Task LIZLLL(VideoPublishEditModel videoPublishEditModel, String str, boolean z) throws Throwable {
        List<String> listLIZIZ;
        String str2;
        String str3 = "";
        if (VideoPublishEditModelExt.LJJJ(videoPublishEditModel) && videoPublishEditModel.isBirthdayBlessMv() && z) {
            MvCreateVideoData mvCreateVideoData = videoPublishEditModel.mvCreateVideoData;
            if (mvCreateVideoData != null && (listLIZIZ = C708630RkA.LIZIZ(mvCreateVideoData)) != null && (str2 = listLIZIZ.get(0)) != null) {
                str3 = str2;
            }
            Task taskForResult = Task.forResult(str3);
            Intrinsics.checkNotNullExpressionValue(taskForResult, "forResult(...)");
            return taskForResult;
        }
        VideoPublishEditModel videoPublishEditModel2 = this.LIZIZ;
        if (videoPublishEditModel2.isIMForceConvertToImage && videoPublishEditModel2.isCanvasPhoto()) {
            Task taskForResult2 = Task.forResult("");
            Intrinsics.checkNotNullExpressionValue(taskForResult2, "forResult(...)");
            return taskForResult2;
        }
        int videoType = videoPublishEditModel.getEditContextModel().getVideoType();
        if (videoType != 7) {
            if (videoType != 9) {
                Task taskForResult3 = Task.forResult("");
                Intrinsics.checkNotNullExpressionValue(taskForResult3, "forResult(...)");
                return taskForResult3;
            }
            if (z) {
                StringBuilder sb = StringBuilderCache.get();
                String strSubstring = str.substring(0, StringsKt__StringsKt.lastIndexOf$default((CharSequence) str, ".", 0, false, 6, (Object) null));
                Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                sb.append(strSubstring);
                sb.append(this.LIZJ);
                String strRelease = StringBuilderCache.release(sb);
                Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile(str);
                Intrinsics.checkNotNullExpressionValue(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile, "decodeFile(...)");
                LJI(strRelease, bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile, z);
                Task taskForResult4 = Task.forResult(strRelease);
                Intrinsics.checkNotNull(taskForResult4);
                return taskForResult4;
            }
            return LJ(str, z);
        }
        return LJ(str, z);
    }

    /* JADX WARN: Removed duplicated region for block: B:45:0x00e5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIJJI(kotlin.jvm.functions.Function2<? super java.lang.Integer, ? super com.ss.android.ugc.aweme.images.ImageEditBean, java.lang.Boolean> r14, final java.lang.Runnable r15, final com.ss.android.ugc.aweme.im.service.shoot.IImPublishShareService.IPublishShareCallBack<java.lang.Boolean> r16) {
        /*
            Method dump skipped, instructions count: 322
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.story.shootvideo.send.IMStoryPublisher.LJIIJJI(kotlin.jvm.functions.Function2, java.lang.Runnable, com.ss.android.ugc.aweme.im.service.shoot.IImPublishShareService$IPublishShareCallBack):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:101:0x024b  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x0260  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x007b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJFF(com.ss.android.ugc.aweme.shortvideo.SynthetiseResult r19, boolean r20, java.lang.String r21, java.lang.String r22, java.lang.String r23, final com.ss.android.ugc.aweme.im.service.shoot.IImPublishShareService.IPublishShareCallBack<java.lang.Boolean> r24) {
        /*
            Method dump skipped, instructions count: 1008
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.story.shootvideo.send.IMStoryPublisher.LJFF(com.ss.android.ugc.aweme.shortvideo.SynthetiseResult, boolean, java.lang.String, java.lang.String, java.lang.String, com.ss.android.ugc.aweme.im.service.shoot.IImPublishShareService$IPublishShareCallBack):void");
    }
}
