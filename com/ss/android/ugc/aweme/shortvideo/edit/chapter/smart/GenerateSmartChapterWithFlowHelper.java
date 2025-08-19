package com.ss.android.ugc.aweme.shortvideo.edit.chapter.smart;

import X.C1898770zOy;
import X.C407880FsF;
import X.C428930Gl6;
import X.C547340LRx;
import X.C547570LSu;
import X.C548050LUq;
import X.C548070LUs;
import X.C765500Tth;
import X.InterfaceC548090LUu;
import X.InterfaceC548100LUv;
import Y.AUListenerS198S0100000_13;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import androidx.core.view.ViewCompat;
import androidx.interpolator.view.animation.FastOutSlowInInterpolator;
import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.shortvideo.chapter.IChapterEditData;
import com.ss.android.ugc.aweme.shortvideo.edit.chapter.ChapterMob;
import com.ss.android.ugc.aweme.shortvideo.edit.chapter.VideoChapterManager;
import com.ss.android.ugc.aweme.shortvideo.edit.chapter.edit.SmartChapterApi;
import com.ss.android.ugc.aweme.shortvideo.edit.chapter.smart.SmartChapterMobUtil;
import com.ss.android.ugc.aweme.shortvideo.net.NetUtils;
import java.io.FileOutputStream;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.io.CloseableKt;
import kotlin.io.FilesKt__UtilsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Deferred;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* loaded from: classes6.dex */
public final class GenerateSmartChapterWithFlowHelper {
    public static final C548050LUq LJJIIJ = new C548050LUq();
    public static final int LJJIIJZLJL;
    public static final int LJJIIZ;
    public static final MutableLiveData<String> LJJIIZI;
    public static final MutableLiveData<String> LJJIJ;
    public static volatile GenerateSmartChapterWithFlowHelper LJJIJIIJI;
    public VideoChapterManager LIZ;
    public IChapterEditData LIZIZ;
    public InterfaceC548090LUu LIZJ;
    public InterfaceC548100LUv LIZLLL;
    public ChapterMob LJ;
    public Function1<? super Boolean, Unit> LJFF;
    public C428930Gl6 LJI;
    public int LJIIL;
    public boolean LJIILL;
    public boolean LJIILLIIL;
    public Job LJIIZILJ;
    public Job LJIJ;
    public long LJIJI;
    public long LJIJJ;
    public int LJIJJLI;
    public Job LJIL;
    public int LJJI;
    public int LJJIFFI;
    public ValueAnimator LJJII;
    public LifecycleCoroutineScope LJJIII;
    public String LJII = "";
    public String LJIIIIZZ = "";
    public final List<String> LJIIIZ = new ArrayList();
    public final List<String> LJIIJ = new ArrayList();
    public String LJIIJJI = "";
    public final List<Deferred<C547570LSu>> LJIILIIL = new ArrayList();
    public final List<ArrayList<Long>> LJIILJJIL = new ArrayList();
    public int LJJ = 1;

    public final void LIZIZ() {
        Iterator<Deferred<C547570LSu>> it = this.LJIILIIL.iterator();
        while (it.hasNext()) {
            Job.DefaultImpls.cancel$default((Job) it.next(), (CancellationException) null, 1, (Object) null);
        }
        ((ArrayList) this.LJIILIIL).clear();
    }

    public final boolean LJIIIZ() {
        Context contextLIZIZ;
        if (!this.LJIILL && !this.LJIILLIIL && (contextLIZIZ = C765500Tth.LIZIZ()) != null && NetUtils.LIZJ(contextLIZIZ)) {
            return false;
        }
        LIZIZ();
        return true;
    }

    public final void LJ() {
        LJIIIIZZ();
        ValueAnimator valueAnimator = this.LJJII;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        Job job = this.LJIL;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        Job job2 = this.LJIJ;
        if (job2 != null) {
            Job.DefaultImpls.cancel$default(job2, (CancellationException) null, 1, (Object) null);
        }
        Job job3 = this.LJIIZILJ;
        if (job3 != null) {
            Job.DefaultImpls.cancel$default(job3, (CancellationException) null, 1, (Object) null);
        }
        FilesKt__UtilsKt.deleteRecursively(C548070LUs.LIZIZ(C765500Tth.LIZIZ()));
        FilesKt__UtilsKt.deleteRecursively(C548070LUs.LIZ(C765500Tth.LIZIZ()));
    }

    public final void LJIIIIZZ() {
        this.LJIILL = false;
        this.LJIILLIIL = false;
        this.LJIIL = 0;
        this.LJIIIIZZ = "";
        ((ArrayList) this.LJIIIZ).clear();
        this.LJIIJJI = "";
        ((ArrayList) this.LJIIJ).clear();
        ((ArrayList) this.LJIILJJIL).clear();
        this.LJIJJLI = 0;
        LIZIZ();
    }

    static {
        C547340LRx c547340LRx;
        int iLIZIZ;
        C547340LRx c547340LRx2;
        int iLIZIZ2;
        if ((SmartChapterOptExperiment.LIZIZ() || SmartChapterOptExperiment.LIZ()) && (c547340LRx = (C547340LRx) SmartChapterOptExperiment.LIZIZ.getValue()) != null) {
            iLIZIZ = (int) (100 * (c547340LRx.LIZIZ() + c547340LRx.LIZ()));
        } else {
            iLIZIZ = 70;
        }
        LJJIIJZLJL = iLIZIZ;
        if ((SmartChapterOptExperiment.LIZIZ() || SmartChapterOptExperiment.LIZ()) && (c547340LRx2 = (C547340LRx) SmartChapterOptExperiment.LIZIZ.getValue()) != null) {
            iLIZIZ2 = (int) (100 * (c547340LRx2.LIZIZ() + c547340LRx2.LIZ() + c547340LRx2.LJII() + c547340LRx2.LJI() + c547340LRx2.LJIIIIZZ()));
        } else {
            iLIZIZ2 = 90;
        }
        LJJIIZ = iLIZIZ2;
        MutableLiveData<String> mutableLiveData = new MutableLiveData<>("init");
        LJJIIZI = mutableLiveData;
        LJJIJ = mutableLiveData;
    }

    public final Object LJIJJLI(Continuation<? super C407880FsF> continuation) {
        if (SmartChapterOptExperiment.LIZIZ()) {
            return SmartChapterApi.LIZ.LIZLLL(this.LJII, this.LJIIIZ, this.LJIJJ, false, continuation);
        }
        if (SmartChapterOptExperiment.LIZ()) {
            return SmartChapterApi.LIZ.LIZLLL(this.LJII, null, this.LJIJJ, true, continuation);
        }
        return SmartChapterApi.LIZ.LIZLLL(this.LJII, this.LJIIIZ, this.LJIJJ, false, continuation);
    }

    public final void LIZ(boolean z) {
        this.LJIILL = true;
        Job job = this.LJIIZILJ;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        Job job2 = this.LJIL;
        if (job2 != null) {
            Job.DefaultImpls.cancel$default(job2, (CancellationException) null, 1, (Object) null);
        }
        Job job3 = this.LJIJ;
        if (job3 != null) {
            Job.DefaultImpls.cancel$default(job3, (CancellationException) null, 1, (Object) null);
        }
        ValueAnimator valueAnimator = this.LJJII;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        C548050LUq.LIZJ("init");
        this.LJJ = 1;
        this.LJJIFFI = 0;
        this.LJJI = 0;
        LIZIZ();
        long videoDurationMS = 0;
        if (this.LJIJI != 0) {
            SmartChapterMobUtil smartChapterMobUtil = SmartChapterMobUtil.LIZ;
            SmartChapterMobUtil.LIZIZ = System.currentTimeMillis() - this.LJIJI;
            IChapterEditData iChapterEditData = this.LIZIZ;
            if (iChapterEditData != null) {
                videoDurationMS = iChapterEditData.getVideoDurationMS();
            }
            SmartChapterMobUtil.LJIILIIL = videoDurationMS;
            if (z) {
                SmartChapterMobUtil.LIZIZ(SmartChapterMobUtil.ResultType.FAIL_CANCEL);
                ChapterMob chapterMob = this.LJ;
                if (chapterMob != null) {
                    chapterMob.LJJIIJ("fail", "cancel", this.LJII);
                }
                ChapterMob chapterMob2 = this.LJ;
                if (chapterMob2 != null) {
                    chapterMob2.LJJIFFI(SmartChapterMobUtil.LIZIZ, "cancel");
                }
            } else {
                SmartChapterMobUtil.LIZIZ(SmartChapterMobUtil.ResultType.FAIL_ASYNC);
                ChapterMob chapterMob3 = this.LJ;
                if (chapterMob3 != null) {
                    chapterMob3.LJJIIJ("fail", "asyn", this.LJII);
                }
            }
            smartChapterMobUtil.LIZ();
        }
        VideoChapterManager videoChapterManager = this.LIZ;
        if (videoChapterManager != null) {
            videoChapterManager.o = GeckoXAdapter.INVALID_BUCKET_ID;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0037  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0085  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LJI(kotlin.coroutines.Continuation<? super kotlin.Unit> r15) {
        /*
            r14 = this;
            boolean r0 = r15 instanceof com.ss.android.ugc.aweme.shortvideo.edit.chapter.smart.GenerateSmartChapterWithFlowHelper$processUploadResponses$1
            if (r0 == 0) goto L85
            r12 = r15
            com.ss.android.ugc.aweme.shortvideo.edit.chapter.smart.GenerateSmartChapterWithFlowHelper$processUploadResponses$1 r12 = (com.ss.android.ugc.aweme.shortvideo.edit.chapter.smart.GenerateSmartChapterWithFlowHelper$processUploadResponses$1) r12
            int r2 = r12.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L85
            int r2 = r2 - r1
            r12.label = r2
        L12:
            java.lang.Object r6 = r12.result
            java.lang.Object r5 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r12.label
            r7 = 2
            r4 = 1
            if (r0 == 0) goto L55
            if (r0 == r4) goto L4d
            if (r0 != r7) goto L8e
            java.lang.Object r0 = r12.L$1
            java.util.List r0 = (java.util.List) r0
            java.lang.Object r8 = r12.L$0
            com.ss.android.ugc.aweme.shortvideo.edit.chapter.smart.GenerateSmartChapterWithFlowHelper r8 = (com.ss.android.ugc.aweme.shortvideo.edit.chapter.smart.GenerateSmartChapterWithFlowHelper) r8
            kotlin.ResultKt.throwOnFailure(r6)
        L2d:
            java.util.Iterator r3 = r0.iterator()
        L31:
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto L8b
            java.lang.Object r2 = r3.next()
            X.0LSu r2 = (X.C547570LSu) r2
            if (r2 == 0) goto L31
            boolean r0 = r2.LIZ
            if (r0 != r4) goto L31
            java.util.List<java.lang.String> r1 = r8.LJIIIZ
            java.lang.String r0 = r2.LIZIZ
            java.util.ArrayList r1 = (java.util.ArrayList) r1
            r1.add(r0)
            goto L31
        L4d:
            java.lang.Object r8 = r12.L$0
            com.ss.android.ugc.aweme.shortvideo.edit.chapter.smart.GenerateSmartChapterWithFlowHelper r8 = (com.ss.android.ugc.aweme.shortvideo.edit.chapter.smart.GenerateSmartChapterWithFlowHelper) r8
            kotlin.ResultKt.throwOnFailure(r6)
            goto L66
        L55:
            kotlin.ResultKt.throwOnFailure(r6)
            java.util.List<kotlinx.coroutines.Deferred<X.0LSu>> r0 = r14.LJIILIIL
            r12.L$0 = r14
            r12.label = r4
            java.lang.Object r6 = kotlinx.coroutines.AwaitKt.awaitAll(r0, r12)
            if (r6 != r5) goto L65
            return r5
        L65:
            r8 = r14
        L66:
            java.util.List r6 = (java.util.List) r6
            long r2 = java.lang.System.currentTimeMillis()
            long r0 = r8.LJIJI
            long r2 = r2 - r0
            com.ss.android.ugc.aweme.shortvideo.edit.chapter.smart.SmartChapterMobUtil.LJII = r2
            r10 = 0
            int r11 = com.ss.android.ugc.aweme.shortvideo.edit.chapter.smart.GenerateSmartChapterWithFlowHelper.LJJIIZ
            r13 = 3
            r12.L$0 = r8
            r12.L$1 = r6
            r12.label = r7
            r9 = 0
            java.lang.Object r0 = LJIILJJIL(r8, r9, r10, r11, r12, r13)
            if (r0 != r5) goto L83
            return r5
        L83:
            r0 = r6
            goto L2d
        L85:
            com.ss.android.ugc.aweme.shortvideo.edit.chapter.smart.GenerateSmartChapterWithFlowHelper$processUploadResponses$1 r12 = new com.ss.android.ugc.aweme.shortvideo.edit.chapter.smart.GenerateSmartChapterWithFlowHelper$processUploadResponses$1
            r12.<init>(r14, r15)
            goto L12
        L8b:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L8e:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.shortvideo.edit.chapter.smart.GenerateSmartChapterWithFlowHelper.LJI(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x0096  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LJIIZILJ(kotlin.coroutines.Continuation<? super kotlin.Unit> r10) {
        /*
            r9 = this;
            boolean r0 = r10 instanceof com.ss.android.ugc.aweme.shortvideo.edit.chapter.smart.GenerateSmartChapterWithFlowHelper$updateGenerateUIError2$1
            if (r0 == 0) goto L96
            r5 = r10
            com.ss.android.ugc.aweme.shortvideo.edit.chapter.smart.GenerateSmartChapterWithFlowHelper$updateGenerateUIError2$1 r5 = (com.ss.android.ugc.aweme.shortvideo.edit.chapter.smart.GenerateSmartChapterWithFlowHelper$updateGenerateUIError2$1) r5
            int r2 = r5.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L96
            int r2 = r2 - r1
            r5.label = r2
        L12:
            java.lang.Object r1 = r5.result
            java.lang.Object r2 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r5.label
            r4 = 1
            r3 = 0
            if (r0 == 0) goto L7d
            if (r0 != r4) goto L9d
            java.lang.Object r6 = r5.L$0
            com.ss.android.ugc.aweme.shortvideo.edit.chapter.smart.GenerateSmartChapterWithFlowHelper r6 = (com.ss.android.ugc.aweme.shortvideo.edit.chapter.smart.GenerateSmartChapterWithFlowHelper) r6
            kotlin.ResultKt.throwOnFailure(r1)
        L27:
            com.ss.android.ugc.aweme.shortvideo.edit.chapter.smart.SmartChapterMobUtil r2 = com.ss.android.ugc.aweme.shortvideo.edit.chapter.smart.SmartChapterMobUtil.LIZ
            long r7 = java.lang.System.currentTimeMillis()
            long r0 = r6.LJIJI
            long r7 = r7 - r0
            com.ss.android.ugc.aweme.shortvideo.edit.chapter.smart.SmartChapterMobUtil.LIZIZ = r7
            com.ss.android.ugc.aweme.shortvideo.chapter.IChapterEditData r0 = r6.LIZIZ
            if (r0 == 0) goto L7a
            long r0 = r0.getVideoDurationMS()
        L3a:
            com.ss.android.ugc.aweme.shortvideo.edit.chapter.smart.SmartChapterMobUtil.LJIILIIL = r0
            com.ss.android.ugc.aweme.shortvideo.edit.chapter.smart.SmartChapterMobUtil$ResultType r0 = com.ss.android.ugc.aweme.shortvideo.edit.chapter.smart.SmartChapterMobUtil.ResultType.FAIL_NOT_SUPPORT
            com.ss.android.ugc.aweme.shortvideo.edit.chapter.smart.SmartChapterMobUtil.LIZIZ(r0)
            r2.LIZ()
            com.ss.android.ugc.aweme.shortvideo.edit.chapter.ChapterMob r2 = r6.LJ
            java.lang.String r5 = "item_fail"
            if (r2 == 0) goto L4f
            long r0 = com.ss.android.ugc.aweme.shortvideo.edit.chapter.smart.SmartChapterMobUtil.LIZIZ
            r2.LJJIFFI(r0, r5)
        L4f:
            com.ss.android.ugc.aweme.shortvideo.edit.chapter.ChapterMob r2 = r6.LJ
            if (r2 == 0) goto L5a
            java.lang.String r1 = "fail"
            java.lang.String r0 = r6.LJII
            r2.LJJIIJ(r1, r5, r0)
        L5a:
            com.ss.android.ugc.aweme.shortvideo.edit.chapter.VideoChapterManager r1 = r6.LIZ
            if (r1 == 0) goto L62
            java.lang.String r0 = "-1"
            r1.o = r0
        L62:
            kotlinx.coroutines.Job r0 = r6.LJIL
            if (r0 == 0) goto L69
            kotlinx.coroutines.Job.DefaultImpls.cancel$default(r0, r3, r4, r3)
        L69:
            kotlinx.coroutines.Job r0 = r6.LJIJ
            if (r0 == 0) goto L70
            kotlinx.coroutines.Job.DefaultImpls.cancel$default(r0, r3, r4, r3)
        L70:
            kotlinx.coroutines.Job r0 = r6.LJIIZILJ
            if (r0 == 0) goto L77
            kotlinx.coroutines.Job.DefaultImpls.cancel$default(r0, r3, r4, r3)
        L77:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L7a:
            r0 = 0
            goto L3a
        L7d:
            kotlin.ResultKt.throwOnFailure(r1)
            kotlinx.coroutines.MainCoroutineDispatcher r1 = kotlinx.coroutines.Dispatchers.getMain()
            com.ss.android.ugc.aweme.shortvideo.edit.chapter.smart.GenerateSmartChapterWithFlowHelper$updateGenerateUIError2$2 r0 = new com.ss.android.ugc.aweme.shortvideo.edit.chapter.smart.GenerateSmartChapterWithFlowHelper$updateGenerateUIError2$2
            r0.<init>(r9, r3)
            r5.L$0 = r9
            r5.label = r4
            java.lang.Object r0 = kotlinx.coroutines.BuildersKt.withContext(r1, r0, r5)
            if (r0 != r2) goto L94
            return r2
        L94:
            r6 = r9
            goto L27
        L96:
            com.ss.android.ugc.aweme.shortvideo.edit.chapter.smart.GenerateSmartChapterWithFlowHelper$updateGenerateUIError2$1 r5 = new com.ss.android.ugc.aweme.shortvideo.edit.chapter.smart.GenerateSmartChapterWithFlowHelper$updateGenerateUIError2$1
            r5.<init>(r9, r10)
            goto L12
        L9d:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.shortvideo.edit.chapter.smart.GenerateSmartChapterWithFlowHelper.LJIIZILJ(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x002d  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0077 A[Catch: Exception -> 0x0199, TryCatch #2 {Exception -> 0x0199, blocks: (B:24:0x0072, B:26:0x0077, B:28:0x007b, B:34:0x008a, B:38:0x009f, B:72:0x0156, B:69:0x0146, B:71:0x014f, B:31:0x0082, B:80:0x0173, B:82:0x0177, B:84:0x017d, B:86:0x0183, B:37:0x009c, B:19:0x005a, B:68:0x0143, B:22:0x006d, B:90:0x0195), top: B:104:0x0022 }] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0082 A[Catch: Exception -> 0x0199, TryCatch #2 {Exception -> 0x0199, blocks: (B:24:0x0072, B:26:0x0077, B:28:0x007b, B:34:0x008a, B:38:0x009f, B:72:0x0156, B:69:0x0146, B:71:0x014f, B:31:0x0082, B:80:0x0173, B:82:0x0177, B:84:0x017d, B:86:0x0183, B:37:0x009c, B:19:0x005a, B:68:0x0143, B:22:0x006d, B:90:0x0195), top: B:104:0x0022 }] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x008a A[Catch: Exception -> 0x0199, TryCatch #2 {Exception -> 0x0199, blocks: (B:24:0x0072, B:26:0x0077, B:28:0x007b, B:34:0x008a, B:38:0x009f, B:72:0x0156, B:69:0x0146, B:71:0x014f, B:31:0x0082, B:80:0x0173, B:82:0x0177, B:84:0x017d, B:86:0x0183, B:37:0x009c, B:19:0x005a, B:68:0x0143, B:22:0x006d, B:90:0x0195), top: B:104:0x0022 }] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00c2 A[Catch: Exception -> 0x019b, TryCatch #1 {Exception -> 0x019b, blocks: (B:43:0x00bc, B:45:0x00c2, B:48:0x00d6, B:50:0x00dc, B:53:0x00ef, B:55:0x00f5, B:57:0x0109, B:58:0x010d, B:60:0x011c, B:61:0x011f, B:63:0x0123, B:64:0x0126, B:42:0x00b9), top: B:102:0x00b9 }] */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00d6 A[Catch: Exception -> 0x019b, TryCatch #1 {Exception -> 0x019b, blocks: (B:43:0x00bc, B:45:0x00c2, B:48:0x00d6, B:50:0x00dc, B:53:0x00ef, B:55:0x00f5, B:57:0x0109, B:58:0x010d, B:60:0x011c, B:61:0x011f, B:63:0x0123, B:64:0x0126, B:42:0x00b9), top: B:102:0x00b9 }] */
    /* JADX WARN: Removed duplicated region for block: B:71:0x014f A[Catch: Exception -> 0x0199, TryCatch #2 {Exception -> 0x0199, blocks: (B:24:0x0072, B:26:0x0077, B:28:0x007b, B:34:0x008a, B:38:0x009f, B:72:0x0156, B:69:0x0146, B:71:0x014f, B:31:0x0082, B:80:0x0173, B:82:0x0177, B:84:0x017d, B:86:0x0183, B:37:0x009c, B:19:0x005a, B:68:0x0143, B:22:0x006d, B:90:0x0195), top: B:104:0x0022 }] */
    /* JADX WARN: Removed duplicated region for block: B:74:0x016d  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0177 A[Catch: Exception -> 0x0199, TryCatch #2 {Exception -> 0x0199, blocks: (B:24:0x0072, B:26:0x0077, B:28:0x007b, B:34:0x008a, B:38:0x009f, B:72:0x0156, B:69:0x0146, B:71:0x014f, B:31:0x0082, B:80:0x0173, B:82:0x0177, B:84:0x017d, B:86:0x0183, B:37:0x009c, B:19:0x005a, B:68:0x0143, B:22:0x006d, B:90:0x0195), top: B:104:0x0022 }] */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0183 A[Catch: Exception -> 0x0199, TryCatch #2 {Exception -> 0x0199, blocks: (B:24:0x0072, B:26:0x0077, B:28:0x007b, B:34:0x008a, B:38:0x009f, B:72:0x0156, B:69:0x0146, B:71:0x014f, B:31:0x0082, B:80:0x0173, B:82:0x0177, B:84:0x017d, B:86:0x0183, B:37:0x009c, B:19:0x005a, B:68:0x0143, B:22:0x006d, B:90:0x0195), top: B:104:0x0022 }] */
    /* JADX WARN: Removed duplicated region for block: B:96:0x01b7 A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LJFF(kotlin.coroutines.Continuation<? super kotlin.Unit> r20) {
        /*
            Method dump skipped, instructions count: 468
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.shortvideo.edit.chapter.smart.GenerateSmartChapterWithFlowHelper.LJFF(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:76:0x032d  */
    /* JADX WARN: Type inference failed for: r0v25, types: [T, java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r0v39, types: [T, java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r0v61, types: [T, java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r0v82, types: [T, java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r2v7, types: [T, com.bytedance.scene.Scene] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIILIIL(androidx.lifecycle.LifecycleCoroutineScope r20) {
        /*
            Method dump skipped, instructions count: 816
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.shortvideo.edit.chapter.smart.GenerateSmartChapterWithFlowHelper.LJIILIIL(androidx.lifecycle.LifecycleCoroutineScope):void");
    }

    public static Pair LIZLLL(int i, int i2) {
        int i3;
        if (i > 0 && i2 > 0) {
            int iLIZJ = SmartChapterConfigSettings.LIZIZ().LIZJ();
            if (i > i2) {
                i3 = iLIZJ;
                iLIZJ = (int) ((i / i2) * iLIZJ);
            } else {
                i3 = (int) ((i2 / i) * iLIZJ);
            }
            return new Pair(Integer.valueOf(iLIZJ), Integer.valueOf(i3));
        }
        return new Pair(0, 0);
    }

    public final Object LJIJI(LifecycleCoroutineScope lifecycleCoroutineScope, String str) {
        boolean z = false;
        try {
            ((ArrayList) this.LJIILIIL).add(BuildersKt__Builders_commonKt.async$default(lifecycleCoroutineScope, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new GenerateSmartChapterWithFlowHelper$uploadBlankFrame$uploadDeferred$1(this, str, null), 2, null));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.edi.cha3.sma.gen3", "uploadBlankFrame", "java/lang/Exception", ProfileManager.VERSION);
        }
        if (LJIIIZ()) {
            return Boxing.boxBoolean(false);
        }
        z = true;
        return Boxing.boxBoolean(z);
    }

    public static String LIZJ(int i, int i2) throws Throwable {
        Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap;
        Pair pairLIZLLL = LIZLLL(i, i2);
        String absolutePath = C1898770zOy.LIZJ(C548070LUs.LIZIZ(C765500Tth.LIZIZ()), "blank_frame.jpg").getAbsolutePath();
        Bitmap bitmap = null;
        Throwable th = null;
        bitmap = null;
        try {
            try {
                bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(((Number) pairLIZLLL.getFirst()).intValue(), ((Number) pairLIZLLL.getSecond()).intValue(), Bitmap.Config.ARGB_8888);
                new Canvas(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap).drawColor(ViewCompat.MEASURED_STATE_MASK);
            } catch (Exception e) {
                e = e;
            }
        } catch (Throwable th2) {
            th = th2;
            bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = bitmap;
        }
        try {
            Intrinsics.checkNotNull(absolutePath);
            FileOutputStream fileOutputStreamLJFF = C1898770zOy.LJFF(absolutePath);
            try {
                bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap.compress(Bitmap.CompressFormat.JPEG, 90, fileOutputStreamLJFF);
                CloseableKt.closeFinally(fileOutputStreamLJFF, null);
                bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap.recycle();
                return absolutePath;
            } finally {
            }
        } catch (Exception e2) {
            e = e2;
            bitmap = bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap;
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.edi.cha3.sma.gen3", "generateBlankFrameFile", "java/lang/Exception", ProfileManager.VERSION);
            if (bitmap != null) {
                bitmap.recycle();
            }
            return "";
        } catch (Throwable th3) {
            th = th3;
            if (bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap != null) {
                bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap.recycle();
            }
            throw th;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00df  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00f5 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00f6 A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LJIIJ(long r25, kotlin.coroutines.Continuation<? super java.lang.String> r27) {
        /*
            Method dump skipped, instructions count: 247
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.shortvideo.edit.chapter.smart.GenerateSmartChapterWithFlowHelper.LJIIJ(long, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x00a5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LJIILL(com.ss.android.ugc.aweme.shortvideo.edit.chapter.smart.SmartChapterMobUtil.ResultType r9, kotlin.coroutines.Continuation<? super kotlin.Unit> r10) {
        /*
            r8 = this;
            boolean r0 = r10 instanceof com.ss.android.ugc.aweme.shortvideo.edit.chapter.smart.GenerateSmartChapterWithFlowHelper$updateGenerateUIError1$1
            if (r0 == 0) goto La5
            r5 = r10
            com.ss.android.ugc.aweme.shortvideo.edit.chapter.smart.GenerateSmartChapterWithFlowHelper$updateGenerateUIError1$1 r5 = (com.ss.android.ugc.aweme.shortvideo.edit.chapter.smart.GenerateSmartChapterWithFlowHelper$updateGenerateUIError1$1) r5
            int r2 = r5.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto La5
            int r2 = r2 - r1
            r5.label = r2
        L12:
            java.lang.Object r1 = r5.result
            java.lang.Object r4 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r5.label
            r3 = 1
            r2 = 0
            if (r0 == 0) goto L8a
            if (r0 != r3) goto Lac
            java.lang.Object r9 = r5.L$1
            com.ss.android.ugc.aweme.shortvideo.edit.chapter.smart.SmartChapterMobUtil$ResultType r9 = (com.ss.android.ugc.aweme.shortvideo.edit.chapter.smart.SmartChapterMobUtil.ResultType) r9
            java.lang.Object r5 = r5.L$0
            com.ss.android.ugc.aweme.shortvideo.edit.chapter.smart.GenerateSmartChapterWithFlowHelper r5 = (com.ss.android.ugc.aweme.shortvideo.edit.chapter.smart.GenerateSmartChapterWithFlowHelper) r5
            kotlin.ResultKt.throwOnFailure(r1)
        L2b:
            com.ss.android.ugc.aweme.shortvideo.edit.chapter.smart.SmartChapterMobUtil r4 = com.ss.android.ugc.aweme.shortvideo.edit.chapter.smart.SmartChapterMobUtil.LIZ
            long r6 = java.lang.System.currentTimeMillis()
            long r0 = r5.LJIJI
            long r6 = r6 - r0
            com.ss.android.ugc.aweme.shortvideo.edit.chapter.smart.SmartChapterMobUtil.LIZIZ = r6
            com.ss.android.ugc.aweme.shortvideo.chapter.IChapterEditData r0 = r5.LIZIZ
            if (r0 == 0) goto L87
            long r0 = r0.getVideoDurationMS()
        L3e:
            com.ss.android.ugc.aweme.shortvideo.edit.chapter.smart.SmartChapterMobUtil.LJIILIIL = r0
            com.ss.android.ugc.aweme.shortvideo.edit.chapter.smart.SmartChapterMobUtil.LIZIZ(r9)
            r4.LIZ()
            com.ss.android.ugc.aweme.shortvideo.edit.chapter.VideoChapterManager r1 = r5.LIZ
            if (r1 == 0) goto L4e
            java.lang.String r0 = "-1"
            r1.o = r0
        L4e:
            kotlinx.coroutines.Job r0 = r5.LJIL
            if (r0 == 0) goto L55
            kotlinx.coroutines.Job.DefaultImpls.cancel$default(r0, r2, r3, r2)
        L55:
            kotlinx.coroutines.Job r0 = r5.LJIJ
            if (r0 == 0) goto L5c
            kotlinx.coroutines.Job.DefaultImpls.cancel$default(r0, r2, r3, r2)
        L5c:
            kotlinx.coroutines.Job r0 = r5.LJIIZILJ
            if (r0 == 0) goto L63
            kotlinx.coroutines.Job.DefaultImpls.cancel$default(r0, r2, r3, r2)
        L63:
            long r1 = java.lang.System.currentTimeMillis()
            long r3 = r5.LJIJI
            long r1 = r1 - r3
            com.ss.android.ugc.aweme.shortvideo.edit.chapter.ChapterMob r0 = r5.LJ
            java.lang.String r3 = "overtime"
            if (r0 == 0) goto L73
            r0.LJJIFFI(r1, r3)
        L73:
            com.ss.android.ugc.aweme.shortvideo.edit.chapter.smart.SmartChapterMobUtil$ResultType r0 = com.ss.android.ugc.aweme.shortvideo.edit.chapter.smart.SmartChapterMobUtil.ResultType.TIME_OUT
            if (r9 == r0) goto L79
            java.lang.String r3 = "upload_fail"
        L79:
            com.ss.android.ugc.aweme.shortvideo.edit.chapter.ChapterMob r2 = r5.LJ
            if (r2 == 0) goto L84
            java.lang.String r1 = "fail"
            java.lang.String r0 = r5.LJII
            r2.LJJIIJ(r1, r3, r0)
        L84:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L87:
            r0 = 0
            goto L3e
        L8a:
            kotlin.ResultKt.throwOnFailure(r1)
            kotlinx.coroutines.MainCoroutineDispatcher r1 = kotlinx.coroutines.Dispatchers.getMain()
            com.ss.android.ugc.aweme.shortvideo.edit.chapter.smart.GenerateSmartChapterWithFlowHelper$updateGenerateUIError1$2 r0 = new com.ss.android.ugc.aweme.shortvideo.edit.chapter.smart.GenerateSmartChapterWithFlowHelper$updateGenerateUIError1$2
            r0.<init>(r8, r2)
            r5.L$0 = r8
            r5.L$1 = r9
            r5.label = r3
            java.lang.Object r0 = kotlinx.coroutines.BuildersKt.withContext(r1, r0, r5)
            if (r0 != r4) goto La3
            return r4
        La3:
            r5 = r8
            goto L2b
        La5:
            com.ss.android.ugc.aweme.shortvideo.edit.chapter.smart.GenerateSmartChapterWithFlowHelper$updateGenerateUIError1$1 r5 = new com.ss.android.ugc.aweme.shortvideo.edit.chapter.smart.GenerateSmartChapterWithFlowHelper$updateGenerateUIError1$1
            r5.<init>(r8, r10)
            goto L12
        Lac:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.shortvideo.edit.chapter.smart.GenerateSmartChapterWithFlowHelper.LJIILL(com.ss.android.ugc.aweme.shortvideo.edit.chapter.smart.SmartChapterMobUtil$ResultType, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0045  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00e9 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00ea  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00ed  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LJIJJ(androidx.lifecycle.LifecycleCoroutineScope r22, kotlin.coroutines.Continuation<? super kotlin.Unit> r23) {
        /*
            Method dump skipped, instructions count: 255
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.shortvideo.edit.chapter.smart.GenerateSmartChapterWithFlowHelper.LJIJJ(androidx.lifecycle.LifecycleCoroutineScope, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0090  */
    /* JADX WARN: Type inference failed for: r0v14, types: [T, java.lang.Object] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LJIL(java.lang.String r10, kotlin.coroutines.Continuation<? super X.C547570LSu> r11) {
        /*
            r9 = this;
            kotlinx.coroutines.CancellableContinuationImpl r8 = new kotlinx.coroutines.CancellableContinuationImpl
            kotlin.coroutines.Continuation r0 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt.intercepted(r11)
            r4 = 1
            r8.<init>(r0, r4)
            r8.initCancellability()
            X.0LSu r7 = new X.0LSu
            r6 = 0
            r7.<init>(r6)
            X.0Tsv r0 = X.C2268221DjV.LIZ()
            com.ss.android.ugc.aweme.property.AVPreferences r1 = r0.LJIJJLI()
            java.lang.String r0 = ""
            java.lang.String r2 = r1.getSdkV4AuthKey(r0)
            boolean r0 = android.text.TextUtils.isEmpty(r2)
            if (r0 == 0) goto L2b
            java.lang.String r2 = X.C1382910lyw.LIZ()
        L2b:
            boolean r0 = android.text.TextUtils.isEmpty(r2)
            r5 = 0
            if (r0 != 0) goto L90
            int r0 = r10.length()
            if (r0 != 0) goto L41
            r0 = 1
        L39:
            if (r0 != 0) goto L90
            kotlin.jvm.internal.Ref$ObjectRef r3 = new kotlin.jvm.internal.Ref$ObjectRef
            r3.<init>()
            goto L43
        L41:
            r0 = 0
            goto L39
        L43:
            boolean r0 = r9.LJIIIZ()     // Catch: java.lang.Exception -> L96
            if (r0 == 0) goto L4f
            r7.LIZ = r6     // Catch: java.lang.Exception -> L96
            r8.resume(r7, r5)     // Catch: java.lang.Exception -> L96
            goto La7
        L4f:
            X.0Tsv r0 = X.C2268221DjV.LIZ()     // Catch: java.lang.Exception -> L96
            X.0RSX r0 = r0.LJJLIIIJLJLI()     // Catch: java.lang.Exception -> L96
            com.google.gson.Gson r1 = r0.getGson()     // Catch: java.lang.Exception -> L96
            java.lang.Class<com.ss.android.ugc.aweme.shortvideo.UploadAuthKeyConfig> r0 = com.ss.android.ugc.aweme.shortvideo.UploadAuthKeyConfig.class
            java.lang.Object r0 = r1.fromJson(r2, r0)     // Catch: java.lang.Exception -> L96
            r3.element = r0     // Catch: java.lang.Exception -> L96
            com.ss.android.ugc.aweme.shortvideo.UploadAuthKeyConfig r0 = (com.ss.android.ugc.aweme.shortvideo.UploadAuthKeyConfig) r0     // Catch: java.lang.Exception -> L96
            com.ss.android.ugc.aweme.shortvideo.UploadImageConfig r2 = r0.d     // Catch: java.lang.Exception -> L96
            java.lang.String r0 = "frameUploadConfig"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r2, r0)     // Catch: java.lang.Exception -> L96
            T r0 = r3.element     // Catch: java.lang.Exception -> L96
            com.ss.android.ugc.aweme.shortvideo.UploadAuthKeyConfig r0 = (com.ss.android.ugc.aweme.shortvideo.UploadAuthKeyConfig) r0     // Catch: java.lang.Exception -> L96
            com.ss.android.ugc.aweme.shortvideo.UploadSettingConfig r1 = r0.b     // Catch: java.lang.Exception -> L96
            java.lang.String r0 = "uploadSettingConfig"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)     // Catch: java.lang.Exception -> L96
            java.lang.String r0 = "frameExtractTest"
            com.ss.bduploader.BDImageUploader r1 = X.C21442218oz.LJ(r2, r1, r0)     // Catch: java.lang.Exception -> L96
            java.lang.String[] r0 = new java.lang.String[r4]     // Catch: java.lang.Exception -> L96
            r0[r6] = r10     // Catch: java.lang.Exception -> L96
            r1.setFilePath(r4, r0)     // Catch: java.lang.Exception -> L96
            X.0LV1 r0 = new X.0LV1     // Catch: java.lang.Exception -> L96
            r0.<init>()     // Catch: java.lang.Exception -> L96
            r1.setListener(r0)     // Catch: java.lang.Exception -> L96
            r1.start()     // Catch: java.lang.Exception -> L96
            goto La7
        L90:
            r7.LIZ = r6
            r8.resume(r7, r5)
            goto La7
        L96:
            r4 = move-exception
            java.lang.String r3 = "c.s.a.u.aw.sho.edi.cha3.sma.gen3"
            java.lang.String r2 = "upttos1bbdsdk"
            java.lang.String r1 = "java/lang/Exception"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            r7.LIZ = r6
            r8.resume(r7, r5)
        La7:
            java.lang.Object r1 = r8.getResult()
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            if (r1 != r0) goto Lb4
            kotlin.coroutines.jvm.internal.DebugProbesKt.probeCoroutineSuspended(r11)
        Lb4:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.shortvideo.edit.chapter.smart.GenerateSmartChapterWithFlowHelper.LJIL(java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public static void LJIJ(GenerateSmartChapterWithFlowHelper generateSmartChapterWithFlowHelper, int i, long j, int i2) {
        boolean z;
        if ((i2 & 2) != 0) {
            j = 200;
        }
        if ((i2 & 4) != 0) {
            z = true;
        } else {
            z = false;
        }
        synchronized (generateSmartChapterWithFlowHelper) {
            if (i > 100) {
                return;
            }
            if (generateSmartChapterWithFlowHelper.LJJI >= i) {
                return;
            }
            if (z) {
                ValueAnimator valueAnimator = generateSmartChapterWithFlowHelper.LJJII;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                }
                ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(generateSmartChapterWithFlowHelper.LJJIFFI, i);
                valueAnimatorOfInt.addUpdateListener(new AUListenerS198S0100000_13(generateSmartChapterWithFlowHelper, 25));
                valueAnimatorOfInt.setDuration(j);
                valueAnimatorOfInt.setInterpolator(new FastOutSlowInInterpolator());
                valueAnimatorOfInt.start();
                generateSmartChapterWithFlowHelper.LJJII = valueAnimatorOfInt;
                generateSmartChapterWithFlowHelper.LJJI = i;
            } else {
                InterfaceC548090LUu interfaceC548090LUu = generateSmartChapterWithFlowHelper.LIZJ;
                if (interfaceC548090LUu != null) {
                    interfaceC548090LUu.T1(generateSmartChapterWithFlowHelper.LJJIFFI);
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x002a  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x009d A[Catch: Exception -> 0x00ae, TryCatch #0 {Exception -> 0x00ae, blocks: (B:14:0x0030, B:38:0x0092, B:39:0x0095, B:41:0x009d, B:43:0x00a0, B:34:0x0080, B:35:0x0083, B:23:0x005a, B:28:0x0069, B:30:0x006c), top: B:51:0x0021 }] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00a0 A[Catch: Exception -> 0x00ae, TryCatch #0 {Exception -> 0x00ae, blocks: (B:14:0x0030, B:38:0x0092, B:39:0x0095, B:41:0x009d, B:43:0x00a0, B:34:0x0080, B:35:0x0083, B:23:0x005a, B:28:0x0069, B:30:0x006c), top: B:51:0x0021 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LJIIL(androidx.lifecycle.LifecycleCoroutineScope r13, int r14, int r15, kotlin.coroutines.Continuation<? super kotlin.Unit> r16) throws java.lang.Throwable {
        /*
            r12 = this;
            r3 = r16
            boolean r0 = r3 instanceof com.ss.android.ugc.aweme.shortvideo.edit.chapter.smart.GenerateSmartChapterWithFlowHelper$startUploadABlankFrameToTos$1
            r6 = r12
            if (r0 == 0) goto L2a
            r10 = r3
            com.ss.android.ugc.aweme.shortvideo.edit.chapter.smart.GenerateSmartChapterWithFlowHelper$startUploadABlankFrameToTos$1 r10 = (com.ss.android.ugc.aweme.shortvideo.edit.chapter.smart.GenerateSmartChapterWithFlowHelper$startUploadABlankFrameToTos$1) r10
            int r2 = r10.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L2a
            int r2 = r2 - r1
            r10.label = r2
        L15:
            java.lang.Object r5 = r10.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r10.label
            r11 = 3
            r3 = 2
            r8 = 0
            r2 = 1
            if (r0 == 0) goto L4e
            if (r0 == r2) goto L41
            if (r0 == r3) goto L3c
            if (r0 != r11) goto L34
            goto L30
        L2a:
            com.ss.android.ugc.aweme.shortvideo.edit.chapter.smart.GenerateSmartChapterWithFlowHelper$startUploadABlankFrameToTos$1 r10 = new com.ss.android.ugc.aweme.shortvideo.edit.chapter.smart.GenerateSmartChapterWithFlowHelper$startUploadABlankFrameToTos$1
            r10.<init>(r6, r3)
            goto L15
        L30:
            kotlin.ResultKt.throwOnFailure(r5)     // Catch: java.lang.Exception -> Lae
            goto Lab
        L34:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        L3c:
            java.lang.Object r2 = r10.L$0
            com.ss.android.ugc.aweme.shortvideo.edit.chapter.smart.GenerateSmartChapterWithFlowHelper r2 = (com.ss.android.ugc.aweme.shortvideo.edit.chapter.smart.GenerateSmartChapterWithFlowHelper) r2
            goto L92
        L41:
            java.lang.Object r4 = r10.L$2
            java.lang.String r4 = (java.lang.String) r4
            java.lang.Object r13 = r10.L$1
            androidx.lifecycle.LifecycleCoroutineScope r13 = (androidx.lifecycle.LifecycleCoroutineScope) r13
            java.lang.Object r2 = r10.L$0
            com.ss.android.ugc.aweme.shortvideo.edit.chapter.smart.GenerateSmartChapterWithFlowHelper r2 = (com.ss.android.ugc.aweme.shortvideo.edit.chapter.smart.GenerateSmartChapterWithFlowHelper) r2
            goto L80
        L4e:
            kotlin.ResultKt.throwOnFailure(r5)
            boolean r0 = r6.LJIIIZ()
            if (r0 == 0) goto L5a
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L5a:
            java.lang.String r4 = LIZJ(r14, r15)     // Catch: java.lang.Exception -> Lae
            int r0 = r4.length()     // Catch: java.lang.Exception -> Lae
            if (r0 != 0) goto L66
            r0 = 1
            goto L67
        L66:
            r0 = 0
        L67:
            if (r0 == 0) goto L6c
            kotlin.Unit r0 = kotlin.Unit.INSTANCE     // Catch: java.lang.Exception -> Lae
            return r0
        L6c:
            r7 = 0
            int r9 = com.ss.android.ugc.aweme.shortvideo.edit.chapter.smart.GenerateSmartChapterWithFlowHelper.LJJIIJZLJL     // Catch: java.lang.Exception -> Lae
            r10.L$0 = r6     // Catch: java.lang.Exception -> Lae
            r10.L$1 = r13     // Catch: java.lang.Exception -> Lae
            r10.L$2 = r4     // Catch: java.lang.Exception -> Lae
            r10.label = r2     // Catch: java.lang.Exception -> Lae
            java.lang.Object r0 = LJIILJJIL(r6, r7, r8, r9, r10, r11)     // Catch: java.lang.Exception -> Lae
            if (r0 != r1) goto L7e
            return r1
        L7e:
            r2 = r6
            goto L83
        L80:
            kotlin.ResultKt.throwOnFailure(r5)     // Catch: java.lang.Exception -> Lae
        L83:
            r10.L$0 = r2     // Catch: java.lang.Exception -> Lae
            r10.L$1 = r8     // Catch: java.lang.Exception -> Lae
            r10.L$2 = r8     // Catch: java.lang.Exception -> Lae
            r10.label = r3     // Catch: java.lang.Exception -> Lae
            java.lang.Object r5 = r2.LJIJI(r13, r4)     // Catch: java.lang.Exception -> Lae
            if (r5 != r1) goto L95
            return r1
        L92:
            kotlin.ResultKt.throwOnFailure(r5)     // Catch: java.lang.Exception -> Lae
        L95:
            java.lang.Boolean r5 = (java.lang.Boolean) r5     // Catch: java.lang.Exception -> Lae
            boolean r0 = r5.booleanValue()     // Catch: java.lang.Exception -> Lae
            if (r0 != 0) goto La0
            kotlin.Unit r0 = kotlin.Unit.INSTANCE     // Catch: java.lang.Exception -> Lae
            return r0
        La0:
            r10.L$0 = r8     // Catch: java.lang.Exception -> Lae
            r10.label = r11     // Catch: java.lang.Exception -> Lae
            java.lang.Object r0 = r2.LJI(r10)     // Catch: java.lang.Exception -> Lae
            if (r0 != r1) goto Lab
            return r1
        Lab:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        Lae:
            r4 = move-exception
            java.lang.String r3 = "c.s.a.u.aw.sho.edi.cha3.sma.gen3"
            java.lang.String r2 = "startUploadABlankFrameToTos"
            java.lang.String r1 = "java/lang/Exception"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.shortvideo.edit.chapter.smart.GenerateSmartChapterWithFlowHelper.LJIIL(androidx.lifecycle.LifecycleCoroutineScope, int, int, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x003e  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x012c  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0133  */
    /* JADX WARN: Type inference failed for: r0v8, types: [X.0Gl6] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LJII(androidx.lifecycle.LifecycleCoroutineScope r23, java.util.HashMap<java.lang.String, java.lang.Object> r24, int r25, int r26, kotlin.coroutines.Continuation<? super kotlin.Unit> r27) {
        /*
            Method dump skipped, instructions count: 346
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.shortvideo.edit.chapter.smart.GenerateSmartChapterWithFlowHelper.LJII(androidx.lifecycle.LifecycleCoroutineScope, java.util.HashMap, int, int, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public GenerateSmartChapterWithFlowHelper(VideoChapterManager videoChapterManager, IChapterEditData iChapterEditData, InterfaceC548090LUu interfaceC548090LUu, InterfaceC548100LUv interfaceC548100LUv, ChapterMob chapterMob, Function1<? super Boolean, Unit> function1) {
        this.LIZ = videoChapterManager;
        this.LIZIZ = iChapterEditData;
        this.LIZJ = interfaceC548090LUu;
        this.LIZLLL = interfaceC548100LUv;
        this.LJ = chapterMob;
        this.LJFF = function1;
    }

    public static Object LJIILJJIL(GenerateSmartChapterWithFlowHelper generateSmartChapterWithFlowHelper, int i, Integer num, int i2, Continuation continuation, int i3) {
        int i4 = i2;
        Integer num2 = num;
        int i5 = i;
        if ((i3 & 1) != 0) {
            i5 = 5;
        }
        if ((i3 & 2) != 0) {
            num2 = null;
        }
        if ((i3 & 4) != 0) {
            i4 = 100;
        }
        generateSmartChapterWithFlowHelper.getClass();
        return BuildersKt.withContext(Dispatchers.getMain(), new GenerateSmartChapterWithFlowHelper$updateGenerateProgressUI$2(generateSmartChapterWithFlowHelper, i5, num2, i4, null), continuation);
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0046  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x011c  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x016f  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0172  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x01b1 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:63:0x01b2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LJIIJJI(androidx.lifecycle.LifecycleCoroutineScope r25, long r26, int r28, int r29, int r30, kotlin.coroutines.Continuation<? super kotlin.Unit> r31) {
        /*
            Method dump skipped, instructions count: 452
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.shortvideo.edit.chapter.smart.GenerateSmartChapterWithFlowHelper.LJIIJJI(androidx.lifecycle.LifecycleCoroutineScope, long, int, int, int, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
