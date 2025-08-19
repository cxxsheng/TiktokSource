package com.ss.android.ugc.aweme.tools.mvtemplate.choosemedia.next;

import X.C0RX0;
import X.C0RX1;
import X.C1120920fAN;
import X.C1AOH;
import X.C3158014f;
import X.C429360Gln;
import X.C542850LAq;
import X.C708160RjP;
import X.C708350Rji;
import android.content.Intent;
import android.graphics.Bitmap;
import android.os.Build;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.base.TerminalMonitor;
import com.ss.android.ugc.aweme.editSticker.text.bean.TextStickerData;
import com.ss.android.ugc.aweme.familiar.canvas.PhotoCanvasEnterEditNextImpl;
import com.ss.android.ugc.aweme.mediachoose.helper.MediaModel;
import com.ss.android.ugc.aweme.mvtheme.MvCreateVideoData;
import com.ss.android.ugc.aweme.mvtheme.MvSourceItemInfo;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.model.MusicModel;
import com.ss.android.ugc.aweme.sticker.model.FaceStickerBean;
import com.ss.android.ugc.aweme.tools.mvtemplate.MvThemeData;
import com.ss.android.ugc.aweme.tools.mvtemplate.choosemedia.download.PicResDownManager;
import com.ss.android.ugc.aweme.tools.mvtemplate.utils.EnterInfiniUtilsKt;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.android.ugc.aweme.videoquality.watch.VideoQualityWatchDog;
import com.ss.android.ugc.tools.utils.FileUtils;
import com.ss.android.vesdk.VEUtils;
import com.ss.ugc.aweme.creative.SourceStageCanvasSceneParams;
import dmt.av.video.SingleImageCoverBitmapData;
import java.util.List;
import java.util.concurrent.ExecutorService;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS314S0000000_16;
import kotlin.jvm.internal.AFLambdaS365S0000000_12;
import kotlin.jvm.internal.ALambdaS900S0100000_16;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes9.dex */
public final class PhotoMvGoNextImpl {
    public static final Companion LJJIII = new Companion(0);
    public final FragmentActivity LIZ;
    public final LifecycleOwner LIZIZ;
    public final boolean LIZJ;
    public final boolean LIZLLL;
    public final int LJ;
    public final boolean LJFF;
    public final boolean LJI;
    public final PicResDownManager LJII;
    public MvThemeData LJIIIIZZ;
    public long LJIIIZ;
    public MusicModel LJIIJ;
    public String LJIIJJI;
    public ShortVideoContext LJIIL;
    public PhotoMvGoNextListener LJIILIIL;
    public FaceStickerBean LJIILJJIL;
    public String LJIILL;
    public boolean LJIILLIIL;
    public TextStickerData LJIIZILJ;
    public boolean LJIJ;
    public List<? extends MediaModel> LJIJI;
    public final C708350Rji LJIJJ;
    public final C708160RjP LJIJJLI;
    public boolean LJIL;
    public boolean LJJ;
    public PhotoCanvasEnterEditNextImpl LJJI;
    public final Lazy LJJIFFI;
    public Function0<Boolean> LJJII;

    public interface PhotoMvGoNextListener {
        void LIZ(int i, boolean z);

        void onFinish();

        void onFinish(int i);
    }

    public static final class Companion {
        public /* synthetic */ Companion(int i) {
            this();
        }

        public Companion() {
        }

        /* JADX WARN: Removed duplicated region for block: B:54:0x00e3  */
        /* JADX WARN: Type inference failed for: r2v165, types: [T, kotlin.Unit] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public static void LIZ(final androidx.fragment.app.FragmentActivity r51, final com.ss.android.ugc.aweme.shortvideo.mvtemplate.choosemedia.music.AlbumPreMusicComponent r52, final com.ss.android.ugc.aweme.shortvideo.ShortVideoContext r53, final com.ss.android.ugc.aweme.mvtheme.MvCreateVideoData r54, boolean r55, boolean r56, boolean r57, com.ss.android.ugc.aweme.tools.mvtemplate.MvThemeData r58, com.ss.android.ugc.aweme.sticker.model.FaceStickerBean r59, boolean r60, final java.util.List r61, com.ss.android.ugc.aweme.shortvideo.model.MusicModel r62, java.lang.String r63, boolean r64, com.ss.android.ugc.aweme.editSticker.text.bean.TextStickerData r65, boolean r66, final boolean r67, boolean r68, final com.ss.android.ugc.aweme.tools.mvtemplate.choosemedia.next.PhotoMvGoNextImpl.PhotoMvGoNextListener r69, final kotlin.jvm.functions.Function0 r70) {
            /*
                Method dump skipped, instructions count: 1794
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.mvtemplate.choosemedia.next.PhotoMvGoNextImpl.Companion.LIZ(androidx.fragment.app.FragmentActivity, com.ss.android.ugc.aweme.shortvideo.mvtemplate.choosemedia.music.AlbumPreMusicComponent, com.ss.android.ugc.aweme.shortvideo.ShortVideoContext, com.ss.android.ugc.aweme.mvtheme.MvCreateVideoData, boolean, boolean, boolean, com.ss.android.ugc.aweme.tools.mvtemplate.MvThemeData, com.ss.android.ugc.aweme.sticker.model.FaceStickerBean, boolean, java.util.List, com.ss.android.ugc.aweme.shortvideo.model.MusicModel, java.lang.String, boolean, com.ss.android.ugc.aweme.editSticker.text.bean.TextStickerData, boolean, boolean, boolean, com.ss.android.ugc.aweme.tools.mvtemplate.choosemedia.next.PhotoMvGoNextImpl$PhotoMvGoNextListener, kotlin.jvm.functions.Function0):void");
        }
    }

    public static boolean LIZJ(MvCreateVideoData mvCreateVideoData, ShortVideoContext shortVideoContext) {
        boolean z;
        if (mvCreateVideoData.srcSelectMediaList.size() > 1) {
            z = true;
        } else {
            z = false;
        }
        boolean z2 = shortVideoContext.I5;
        boolean z3 = shortVideoContext.J5;
        if (!C3158014f.LIZ() || !z || z2 || z3) {
            return false;
        }
        if (StringUtils.equal("MI 6", Build.MODEL) && !SettingsManager.getInstance().getBooleanValue("support_MISIX_image_group", true)) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0045  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZIZ(final com.ss.android.ugc.aweme.mvtheme.MvCreateVideoData r9, kotlin.jvm.functions.Function1<? super java.lang.Boolean, kotlin.Unit> r10) {
        /*
            r8 = this;
            com.ss.android.ugc.aweme.shortvideo.ShortVideoContext r0 = r8.LJIIL
            java.lang.String r7 = "shortVideoContext"
            r6 = 0
            if (r0 != 0) goto Lb
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r7)
            r0 = r6
        Lb:
            boolean r0 = r0.I5
            if (r0 == 0) goto L15
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            r10.invoke(r0)
            return
        L15:
            com.ss.android.ugc.aweme.shortvideo.ShortVideoContext r0 = r8.LJIIL
            if (r0 != 0) goto L1d
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r7)
            r0 = r6
        L1d:
            com.ss.android.ugc.aweme.shortvideo.editmodel.EditReportModel r0 = r0.getEditReportModel()
            java.lang.String r1 = r0.getEnterFrom()
            java.lang.String r0 = "open_platform_share"
            boolean r0 = android.text.TextUtils.equals(r1, r0)
            if (r0 != 0) goto L45
            com.ss.android.ugc.aweme.shortvideo.ShortVideoContext r0 = r8.LJIIL
            if (r0 != 0) goto L35
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r7)
            r0 = r6
        L35:
            com.ss.android.ugc.aweme.shortvideo.editmodel.EditReportModel r0 = r0.getEditReportModel()
            java.lang.String r1 = r0.getEnterFrom()
            java.lang.String r0 = "cloud_album"
            boolean r0 = android.text.TextUtils.equals(r1, r0)
            if (r0 == 0) goto L87
        L45:
            java.util.ArrayList<java.lang.String> r1 = r9.srcSelectMediaList
            java.lang.String r0 = "srcSelectMediaList"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            java.util.ArrayList r5 = new java.util.ArrayList
            r0 = 10
            int r0 = kotlin.collections.CollectionsKt.collectionSizeOrDefault(r1, r0)
            r5.<init>(r0)
            java.util.Iterator r4 = r1.iterator()
        L5b:
            boolean r0 = r4.hasNext()
            if (r0 == 0) goto L75
            java.lang.Object r3 = r4.next()
            java.lang.String r3 = (java.lang.String) r3
            com.ss.android.ugc.aweme.mediachoose.helper.MediaModel r2 = new com.ss.android.ugc.aweme.mediachoose.helper.MediaModel
            r0 = -1
            r2.<init>(r0)
            r2.setFileLocalUriPath(r3)
            r5.add(r2)
            goto L5b
        L75:
            com.ss.android.ugc.aweme.shortvideo.ShortVideoContext r1 = r8.LJIIL
            if (r1 != 0) goto L7d
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r7)
            r1 = r6
        L7d:
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r0.addAll(r5)
            r1.G5 = r0
        L87:
            kotlin.jvm.internal.ALambdaS489S0200000_16 r3 = new kotlin.jvm.internal.ALambdaS489S0200000_16
            r0 = 384(0x180, float:5.38E-43)
            r3.<init>(r10, r8, r0)
            X.0GTt r1 = new X.0GTt
            X.0Tsv r0 = X.C2268221DjV.LIZ()
            if (r0 == 0) goto Le6
            X.0JWy r0 = r0.getAccountService()
            if (r0 == 0) goto Le6
            boolean r4 = r0.isLogin()
        La0:
            r1.<init>(r4)
            if (r4 == 0) goto Lc8
            boolean r0 = r8.LIZJ
            if (r0 == 0) goto Ld7
            boolean r0 = r8.LIZLLL
            if (r0 == 0) goto Ld7
            com.ss.android.ugc.aweme.tools.mvtemplate.choosemedia.next.PhotoMvGoNextImpl$transformImage$1$1$1 r1 = new com.ss.android.ugc.aweme.tools.mvtemplate.choosemedia.next.PhotoMvGoNextImpl$transformImage$1$1$1
            r1.<init>()
            java.util.concurrent.ExecutorService r0 = com.ss.android.ugc.aweme.thread.ThreadPoolHelper.getIOExecutor()
            bolts.Task r2 = bolts.Task.call(r1, r0)
            com.ss.android.ugc.aweme.tools.mvtemplate.choosemedia.next.PhotoMvGoNextImpl$transformImage$1$1$2 r1 = new com.ss.android.ugc.aweme.tools.mvtemplate.choosemedia.next.PhotoMvGoNextImpl$transformImage$1$1$2
            r1.<init>()
            java.util.concurrent.Executor r0 = bolts.Task.UI_THREAD_EXECUTOR
            bolts.Task r0 = r2.continueWith(r1, r0)
        Lc5:
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
        Lc8:
            if (r4 != 0) goto Ld6
            kotlin.Pair r2 = new kotlin.Pair
            java.util.ArrayList<java.lang.String> r1 = r9.srcSelectMediaList
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            r2.<init>(r1, r0)
            r3.invoke(r2)
        Ld6:
            return
        Ld7:
            kotlin.Pair r2 = new kotlin.Pair
            java.util.ArrayList<java.lang.String> r1 = r9.srcSelectMediaList
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            r2.<init>(r1, r0)
            r3.invoke(r2)
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            goto Lc5
        Le6:
            r4 = 0
            goto La0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.mvtemplate.choosemedia.next.PhotoMvGoNextImpl.LIZIZ(com.ss.android.ugc.aweme.mvtheme.MvCreateVideoData, kotlin.jvm.functions.Function1):void");
    }

    public final void LIZLLL(int i, C708160RjP result, int i2) {
        String str;
        Intrinsics.checkNotNullParameter(result, "result");
        try {
            JSONObject jSONObject = new JSONObject();
            if (i2 > 1) {
                str = "multi";
            } else {
                str = "single";
            }
            jSONObject.put("photo_import_mode", str);
            jSONObject.put("mvtemplate_list_download_time", result.LIZ);
            jSONObject.put("mvtemplate_download_time", result.LIZIZ);
            jSONObject.put("mvtemplate_use_predownload", result.LIZJ);
            jSONObject.put("hot_music_list_download_time", result.LIZLLL);
            jSONObject.put("hot_music_list_list_size", result.LJ);
            jSONObject.put("music_download_time", result.LJFF);
            jSONObject.put("music_id", result.LJI);
            jSONObject.put("failed_step", result.LJIIIIZZ);
            jSONObject.put("failed_reason", result.LJIIIZ);
            String str2 = "";
            if (!this.LJIJ) {
                ShortVideoContext shortVideoContext = this.LJIIL;
                if (shortVideoContext == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("shortVideoContext");
                    shortVideoContext = null;
                }
                if (shortVideoContext.I5) {
                    str2 = "imageEdit";
                }
            }
            jSONObject.put("from", str2);
            TerminalMonitor.monitorStatusRate("aweme_photomv_synthesis_error_rate", i, jSONObject);
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.t.mv.cho2.nex.pho30", "mophmvsta37rat", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }

    public static MvSourceItemInfo LIZ(String str, Triple triple, String str2, String str3, int i) {
        if (!FileUtils.LIZJ(str)) {
            return null;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str2);
        sb.append(i);
        sb.append(C542850LAq.LJII(".rgba"));
        String strRelease = StringBuilderCache.release(sb);
        Bitmap bitmapLIZJ = C542850LAq.LIZJ(str, ((Number) triple.getFirst()).intValue(), ((Number) triple.getSecond()).intValue(), ((Number) triple.getThird()).intValue(), Bitmap.Config.ARGB_8888, false);
        if (bitmapLIZJ == null) {
            return null;
        }
        if (VEUtils.ConvertBitmapToRGBA(bitmapLIZJ, strRelease) == 0) {
            MvSourceItemInfo mvSourceItemInfo = new MvSourceItemInfo(str);
            mvSourceItemInfo.setType("rgba");
            mvSourceItemInfo.setSource(strRelease);
            mvSourceItemInfo.setWidth(bitmapLIZJ.getWidth());
            mvSourceItemInfo.setHeight(bitmapLIZJ.getHeight());
            C1120920fAN.LIZJ(bitmapLIZJ);
            return mvSourceItemInfo;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(str3);
        sb2.append(C542850LAq.LJII(".bmp"));
        String strRelease2 = StringBuilderCache.release(sb2);
        boolean zLJIIJJI = C542850LAq.LJIIJJI(str, strRelease2, ((Number) triple.getFirst()).intValue(), ((Number) triple.getSecond()).intValue(), ((Number) triple.getThird()).intValue(), Bitmap.CompressFormat.PNG);
        MvSourceItemInfo mvSourceItemInfo2 = new MvSourceItemInfo(str);
        mvSourceItemInfo2.setType("image");
        mvSourceItemInfo2.setWidth(bitmapLIZJ.getWidth());
        mvSourceItemInfo2.setHeight(bitmapLIZJ.getHeight());
        if (zLJIIJJI) {
            mvSourceItemInfo2.setSource(strRelease2);
        } else {
            mvSourceItemInfo2.setSource(str);
        }
        C1120920fAN.LIZJ(bitmapLIZJ);
        return mvSourceItemInfo2;
    }

    public static final void LJI(List<String> list, final PhotoMvGoNextImpl photoMvGoNextImpl, List<? extends MediaModel> list2, ShortVideoContext shortVideoContext, PhotoMvGoNextListener photoMvGoNextListener) {
        MediaModel mediaModel;
        Integer numValueOf;
        Integer numValueOf2;
        final String str = (String) CollectionsKt___CollectionsKt.first((List) list);
        if (photoMvGoNextImpl.LJJ) {
            ShortVideoContext shortVideoContext2 = null;
            if (list2 != null) {
                mediaModel = (MediaModel) CollectionsKt___CollectionsKt.first((List) list2);
            } else {
                mediaModel = null;
            }
            ExecutorService executorService = VideoQualityWatchDog.LIZ;
            if (mediaModel != null) {
                numValueOf = Integer.valueOf(mediaModel.getWidth());
                numValueOf2 = Integer.valueOf(mediaModel.getHeight());
            } else {
                numValueOf = null;
                numValueOf2 = null;
            }
            if (shortVideoContext != null) {
                SourceStageCanvasSceneParams sourceStageCanvasSceneParamsLJII = VideoQualityWatchDog.LJII(shortVideoContext);
                StringBuilder sb = StringBuilderCache.get();
                sb.append(numValueOf);
                sb.append('*');
                sb.append(numValueOf2);
                sourceStageCanvasSceneParamsLJII.setFileResolution(StringBuilderCache.release(sb));
            }
            C429360Gln.LIZJ(str);
            SingleImageCoverBitmapData singleImageCoverBitmapData = shortVideoContext.H5;
            final ALambdaS900S0100000_16 aLambdaS900S0100000_16 = new ALambdaS900S0100000_16(photoMvGoNextListener, 1167);
            final long jCurrentTimeMillis = System.currentTimeMillis();
            FragmentActivity fragmentActivity = photoMvGoNextImpl.LIZ;
            LifecycleOwner lifecycleOwner = photoMvGoNextImpl.LIZIZ;
            ShortVideoContext shortVideoContext3 = photoMvGoNextImpl.LJIIL;
            if (shortVideoContext3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("shortVideoContext");
            } else {
                shortVideoContext2 = shortVideoContext3;
            }
            final C0RX0 c0rx0 = new C0RX0(fragmentActivity, lifecycleOwner, shortVideoContext2, photoMvGoNextImpl.LIZJ, photoMvGoNextImpl.LJIILJJIL, null, null, null, null, null, null);
            final MediaModel mediaModel2 = mediaModel;
            C0RX1 c0rx1 = new C0RX1(c0rx0, str, str, true, mediaModel, 2, new Function1<Boolean, Unit>() { // from class: com.ss.android.ugc.aweme.tools.mvtemplate.choosemedia.next.PhotoMvGoNextImpl$startPhotoCanvas$param$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
                    aLambdaS900S0100000_16.invoke(Boolean.valueOf(bool.booleanValue()));
                    return Unit.INSTANCE;
                }
            }, new Function1<Intent, Unit>() { // from class: com.ss.android.ugc.aweme.tools.mvtemplate.choosemedia.next.PhotoMvGoNextImpl$startPhotoCanvas$param$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Intent intent) {
                    Intent intent2 = intent;
                    Intrinsics.checkNotNullParameter(intent2, "intent");
                    FragmentActivity fragmentActivity2 = this.this$0.LIZ;
                    long j = jCurrentTimeMillis;
                    C0RX1 c0rx12 = new C0RX1(c0rx0, str, str, true, mediaModel2, 2, null, AFLambdaS365S0000000_12.get$arr$(897), 64);
                    ShortVideoContext shortVideoContext4 = this.this$0.LJIIL;
                    if (shortVideoContext4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("shortVideoContext");
                        shortVideoContext4 = null;
                    }
                    EnterInfiniUtilsKt.LIZ(fragmentActivity2, j, c0rx12, shortVideoContext4, intent2, this.this$0.LIZIZ);
                    return Unit.INSTANCE;
                }
            }, 64);
            if (StringExtKt.isNotNullOrEmpty(photoMvGoNextImpl.LJIILL)) {
                c0rx1.LJIIIZ = photoMvGoNextImpl.LJIILL;
            }
            PhotoCanvasEnterEditNextImpl photoCanvasEnterEditNextImpl = new PhotoCanvasEnterEditNextImpl(c0rx1, singleImageCoverBitmapData);
            photoMvGoNextImpl.LJJI = photoCanvasEnterEditNextImpl;
            photoCanvasEnterEditNextImpl.LJFF();
        }
    }

    public PhotoMvGoNextImpl(FragmentActivity activity, LifecycleOwner lifecycleOwner, boolean z, boolean z2, boolean z3, boolean z4, int i) {
        z2 = (i & 8) != 0 ? false : z2;
        z3 = (i & 32) != 0 ? false : z3;
        z4 = (i & 64) != 0 ? true : z4;
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.LIZ = activity;
        this.LIZIZ = lifecycleOwner;
        this.LIZJ = z;
        this.LIZLLL = z2;
        this.LJ = 0;
        this.LJFF = z3;
        this.LJI = z4;
        this.LJII = new PicResDownManager(activity, lifecycleOwner);
        this.LJIJJ = new C708350Rji();
        this.LJIJJLI = new C708160RjP();
        Lazy lazy = LazyKt__LazyJVMKt.lazy(AFLambdaS314S0000000_16.get$arr$(799));
        this.LJJIFFI = lazy;
        ((C1AOH) lazy.getValue()).LJJJJJL();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0187  */
    /* JADX WARN: Type inference failed for: r16v0, types: [X.0RjR, com.ss.android.ugc.aweme.tools.mvtemplate.choosemedia.next.PhotoMvGoNextImpl$startGoNext$1] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJ(final com.ss.android.ugc.aweme.shortvideo.ShortVideoContext r51, final java.util.List<java.lang.String> r52, final com.ss.android.ugc.aweme.tools.mvtemplate.choosemedia.next.PhotoMvGoNextImpl.PhotoMvGoNextListener r53, boolean r54, final com.ss.android.ugc.aweme.sticker.model.FaceStickerBean r55, final boolean r56, final com.ss.android.ugc.aweme.services.upload.IPhotoPreDownloadMusic r57, final com.ss.android.ugc.aweme.editSticker.text.bean.TextStickerData r58, boolean r59, final com.ss.android.ugc.aweme.shortvideo.mvtemplate.choosemedia.music.AlbumPreMusicComponent r60, final java.util.List<? extends com.ss.android.ugc.aweme.mediachoose.helper.MediaModel> r61, final kotlin.jvm.functions.Function0<java.lang.Boolean> r62) {
        /*
            Method dump skipped, instructions count: 480
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.mvtemplate.choosemedia.next.PhotoMvGoNextImpl.LJ(com.ss.android.ugc.aweme.shortvideo.ShortVideoContext, java.util.List, com.ss.android.ugc.aweme.tools.mvtemplate.choosemedia.next.PhotoMvGoNextImpl$PhotoMvGoNextListener, boolean, com.ss.android.ugc.aweme.sticker.model.FaceStickerBean, boolean, com.ss.android.ugc.aweme.services.upload.IPhotoPreDownloadMusic, com.ss.android.ugc.aweme.editSticker.text.bean.TextStickerData, boolean, com.ss.android.ugc.aweme.shortvideo.mvtemplate.choosemedia.music.AlbumPreMusicComponent, java.util.List, kotlin.jvm.functions.Function0):void");
    }
}
