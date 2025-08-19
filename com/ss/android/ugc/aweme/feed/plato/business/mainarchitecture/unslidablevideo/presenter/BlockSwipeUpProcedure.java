package com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.unslidablevideo.presenter;

import X.C0HQ8;
import X.C1025120cfr;
import X.C1302010jsS;
import X.C1362740lSP;
import X.C1375050lmG;
import X.C1375090lmK;
import X.C1397550mMY;
import X.C14BT;
import X.C14PW;
import X.C14PX;
import X.C1540750q5W;
import X.C197304121j;
import X.C19901612n5;
import X.C1IHV;
import X.C2350921Gtb;
import X.C2350961Gtf;
import X.C440190H7u;
import X.C444930HQa;
import X.C898903Wm;
import X.HandlerC1375070lmI;
import X.InterfaceC1659530tB6;
import X.InterfaceC2351001Gtj;
import X.RunnableC2350971Gtg;
import Y.AObjectS186S0100000_51;
import android.app.Application;
import android.content.Context;
import android.media.AudioAttributes;
import android.media.SoundPool;
import android.net.Uri;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.airbnb.lottie.ImageAssetDelegate;
import com.airbnb.lottie.LottieAnimationView;
import com.airbnb.lottie.LottieComposition;
import com.airbnb.lottie.LottieCompositionFactory;
import com.airbnb.lottie.LottieListener;
import com.airbnb.lottie.LottieTask;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.FeedFirstFrameFromResumeParam;
import com.ss.android.ugc.aweme.feed.model.FeedFirstFrameParam;
import com.ss.android.ugc.aweme.feed.model.FeedPausePlayParam;
import com.ss.android.ugc.aweme.feed.model.FeedPlayBaseParam;
import com.ss.android.ugc.aweme.feed.model.FeedPlayBufferingParam;
import com.ss.android.ugc.aweme.feed.model.FeedPlayCompletedParam;
import com.ss.android.ugc.aweme.feed.model.FeedPlayFailedParam;
import com.ss.android.ugc.aweme.feed.model.FeedPlayPrepareParam;
import com.ss.android.ugc.aweme.feed.model.FeedPlayProgressParam;
import com.ss.android.ugc.aweme.feed.model.FeedPlayReadyParam;
import com.ss.android.ugc.aweme.feed.model.FeedPlayStopParam;
import com.ss.android.ugc.aweme.feed.model.FeedPlayingParam;
import com.ss.android.ugc.aweme.feed.model.FeedResumeParam;
import com.ss.android.ugc.aweme.feed.model.FeedResumePlayParam;
import com.ss.android.ugc.aweme.feed.model.FeedSeekEndParam;
import com.ss.android.ugc.aweme.feed.model.FeedSeekStartParam;
import com.ss.android.ugc.aweme.feed.model.FeedSpeedChangedParam;
import com.ss.android.ugc.aweme.feed.model.FeedSubtitleInfoParam;
import com.ss.android.ugc.aweme.feed.model.FeedTryPreRenderParam;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.unslidablevideo.helper.FeedPageChangedAwareComponent;
import com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.unslidablevideo.presenter.BlockSwipeUpProcedure;
import com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.unslidablevideo.resource.UnslidableGeckoHelper;
import com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayContextObserver;
import com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayerContext;
import com.ss.android.ugc.aweme.feed.quick.uimodule.FeedLeftModule;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.kiwi.presenter.QContext;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.player.sdk.model.IResolution;
import com.ss.android.ugc.aweme.player.sdk.model.ManualResolution;
import com.ss.android.ugc.aweme.video.IPlayerManager;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.util.HashSet;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS324S0300000_51;
import kotlin.jvm.internal.ALambdaS871S0100000_40;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes48.dex */
public final class BlockSwipeUpProcedure {
    public static final AtomicInteger LJIJJ = new AtomicInteger();
    public final QContext LIZ;
    public final VideoItemParams LIZIZ;
    public final ViewGroup LIZJ;
    public final InterfaceC2351001Gtj LIZLLL;
    public long LJ;
    public long LJFF;
    public final C1025120cfr LJI;
    public final FeedItemFragmentVM LJII;
    public final QLiveData<Boolean> LJIIIIZZ;
    public C2350921Gtb LJIIIZ;
    public C1375050lmG LJIIJ;
    public boolean LJIIJJI;
    public C1397550mMY LJIIL;
    public C2350961Gtf LJIILIIL;
    public AObjectS186S0100000_51 LJIILJJIL;
    public final Lazy LJIILL;
    public final TransmitHandler LJIILLIIL;
    public final RunnableC2350971Gtg LJIIZILJ;
    public boolean LJIJ;
    public final String LJIJI;

    public final int LIZ() {
        int iIntValue;
        Integer value;
        Integer value2;
        long j = this.LJ;
        C1397550mMY c1397550mMY = this.LJIIL;
        if (c1397550mMY != null && (value2 = c1397550mMY.getValue()) != null) {
            iIntValue = value2.intValue();
        } else {
            iIntValue = 0;
        }
        long j2 = j - iIntValue;
        String str = this.LJIJI;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getRemainDuration >> playDurationLimitation=");
        sb.append(this.LJ);
        sb.append(", progress=");
        C1397550mMY c1397550mMY2 = this.LJIIL;
        if (c1397550mMY2 != null) {
            value = c1397550mMY2.getValue();
        } else {
            value = null;
        }
        sb.append(value);
        sb.append(", remain=");
        sb.append(j2);
        ALog.i(str, StringBuilderCache.release(sb));
        return (int) TimeUnit.MILLISECONDS.toSeconds(j2);
    }

    public final void LIZIZ() {
        this.LJIIJJI = false;
        this.LJ = 7000L;
        this.LJFF = 7000L;
        this.LIZ.getUiManager().setVisibility(FeedLeftModule.class, 0);
        this.LIZLLL.LIZ();
        MutableLiveData<Boolean> mutableLiveData = FeedPageChangedAwareComponent.j;
        AObjectS186S0100000_51 aObjectS186S0100000_51 = this.LJIILJJIL;
        if (aObjectS186S0100000_51 != null) {
            mutableLiveData.removeObserver(aObjectS186S0100000_51);
            this.LJIILJJIL = null;
        }
        C1397550mMY c1397550mMY = this.LJIIL;
        if (c1397550mMY != null) {
            C2350961Gtf c2350961Gtf = this.LJIILIIL;
            if (c2350961Gtf != null) {
                c1397550mMY.removeObserver(c2350961Gtf);
                this.LJIILIIL = null;
            }
        } else {
            this.LJIILIIL = null;
        }
        QmiHandler.removeCallbacks2(this.LJIILLIIL, this.LJIIZILJ);
        this.LJIJ = false;
        this.LJIIL = null;
        C2350921Gtb c2350921Gtb = this.LJIIIZ;
        if (c2350921Gtb != null) {
            c2350921Gtb.LIZ();
        }
        this.LJIIIZ = null;
        C1375050lmG c1375050lmG = this.LJIIJ;
        if (c1375050lmG != null) {
            c1375050lmG.LJIJJLI = null;
            c1375050lmG.LJ();
        }
        C1375050lmG c1375050lmG2 = this.LJIIJ;
        if (c1375050lmG2 != null) {
            if (c1375050lmG2.LIZJ.compareAndSet(true, false)) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(c1375050lmG2.LJIILLIIL, c1375050lmG2.LJIIJ);
                c1375050lmG2.LIZIZ = null;
                C1375090lmK c1375090lmK = c1375050lmG2.LJFF;
                if (c1375090lmK != null) {
                    SoundPool soundPool = c1375090lmK.LIZ;
                    if (soundPool != null) {
                        soundPool.release();
                    }
                    c1375090lmK.LIZ = null;
                    c1375090lmK.LIZIZ = 0;
                }
            }
            HandlerC1375070lmI handlerC1375070lmI = c1375050lmG2.LJIL;
            QmiHandler.removeMessages2(handlerC1375070lmI, handlerC1375070lmI.r);
        }
        this.LJIIJ = null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v52, types: [X.1Gtf, androidx.lifecycle.Observer] */
    /* JADX WARN: Type inference failed for: r2v10, types: [X.07kI] */
    /* JADX WARN: Type inference failed for: r5v3, types: [X.0mMY, androidx.lifecycle.LiveData] */
    public final void LIZJ() throws IOException {
        Uri uri;
        Uri uri2;
        C2350921Gtb c2350921Gtb;
        int iLIZ;
        IPlayerManager iPlayerManagerLJIIJ;
        FeedPlayerContext feedPlayerContext;
        String strLIZIZ;
        InputStream inputStreamLJ;
        Map<String, C14PW> mapLIZIZ;
        C14PW c14pw;
        if (!((Boolean) this.LJIILL.getValue()).booleanValue()) {
            return;
        }
        LIZIZ();
        final Aweme aweme = this.LIZIZ.getAweme();
        C19901612n5 c19901612n5 = C14BT.LIZ;
        Intrinsics.checkNotNull(aweme);
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        HashSet<String> hashSet = C14BT.LIZ.get(String.valueOf(ComplianceServiceProvider.antiAddictionService().LJFF()));
        StringBuilder sb = StringBuilderCache.get();
        sb.append(System.identityHashCode(aweme));
        sb.append(':');
        sb.append(aweme.getAid());
        if (hashSet.contains(StringBuilderCache.release(sb))) {
            String str = this.LJIJI;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("viewed, ");
            sb2.append(aweme.getDesc());
            sb2.append(", ");
            sb2.append(aweme.getAid());
            ALog.i(str, StringBuilderCache.release(sb2));
            return;
        }
        C14PX c14px = C14PX.LIZ;
        String aid = aweme.getAid();
        if (aid == null) {
            aid = "";
        }
        c14px.getClass();
        long jLIZIZ = C14PX.LIZIZ(aid);
        if (jLIZIZ <= 0) {
            String str2 = this.LJIJI;
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("playDurationSecond less than 0, ");
            sb3.append(jLIZIZ);
            ALog.i(str2, StringBuilderCache.release(sb3));
            return;
        }
        MutableLiveData<Boolean> mutableLiveData = FeedPageChangedAwareComponent.j;
        C1025120cfr c1025120cfr = this.LJI;
        AObjectS186S0100000_51 aObjectS186S0100000_51 = new AObjectS186S0100000_51(this, 7);
        this.LJIILJJIL = aObjectS186S0100000_51;
        mutableLiveData.observe(c1025120cfr, aObjectS186S0100000_51);
        long millis = TimeUnit.SECONDS.toMillis(jLIZIZ);
        this.LJ = millis;
        this.LJFF = millis;
        final C1375050lmG c1375050lmG = new C1375050lmG(this.LIZJ, this.LIZ.context(), this.LJII.Z4);
        this.LJIIJ = c1375050lmG;
        String aid2 = this.LIZIZ.getAweme().getAid();
        if (aid2 == null) {
            aid2 = "";
        }
        final FragmentActivity context = this.LIZ.activity();
        Intrinsics.checkNotNullParameter(context, "context");
        c1375050lmG.LJ = aid2;
        final String resChannel = C14PX.LIZ(aid2);
        final String cdnUrl = C14PX.LIZJ(aid2);
        C197304121j c197304121j = C197304121j.LIZ;
        Intrinsics.checkNotNullParameter(resChannel, "resChannel");
        Intrinsics.checkNotNullParameter(cdnUrl, "cdnUrl");
        C197304121j.LIZIZ = resChannel;
        C197304121j.LIZJ = cdnUrl;
        String strLIZ = c197304121j.LIZ("anti_text_background@3x.png");
        if (strLIZ != null && C0HQ8.LJIILL(strLIZ)) {
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("file://");
            sb4.append(strLIZ);
            uri = Uri.parse(StringBuilderCache.release(sb4));
        } else {
            uri = null;
        }
        C197304121j.LIZIZ = resChannel;
        C197304121j.LIZJ = cdnUrl;
        String strLIZ2 = c197304121j.LIZ("anti_lottie_background@3x.png");
        if (strLIZ2 != null && C0HQ8.LJIILL(strLIZ2)) {
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append("file://");
            sb5.append(strLIZ2);
            uri2 = Uri.parse(StringBuilderCache.release(sb5));
        } else {
            uri2 = null;
        }
        if (uri2 != null && uri != null && C1302010jsS.LIZ(uri2) && C1302010jsS.LIZ(uri)) {
            C898903Wm c898903Wm = C14PX.LIZLLL;
            if ((c898903Wm == null || (mapLIZIZ = c898903Wm.LIZIZ()) == null || (c14pw = mapLIZIZ.get(aid2)) == null || (strLIZIZ = c14pw.LIZIZ()) == null) && (strLIZIZ = C14PX.LIZIZ.LIZIZ()) == null) {
                strLIZIZ = "";
            }
            C1362740lSP c1362740lSP = c1375050lmG.LJIIIZ;
            c1362740lSP.getClass();
            c1362740lSP.LJIIIZ = strLIZIZ;
            c1375050lmG.LIZJ();
            File fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir = null;
            c1375050lmG.LJIIJJI.setImageURI(uri2, (Object) null);
            c1375050lmG.LJIILL.setImageURI(uri, (Object) null);
            C197304121j.LIZIZ = resChannel;
            C197304121j.LIZJ = cdnUrl;
            StringBuilder sb6 = StringBuilderCache.get();
            sb6.append(resChannel);
            sb6.append("/anti_lottie_data.json");
            String strRelease = StringBuilderCache.release(sb6);
            if (C197304121j.LIZIZ(C197304121j.LIZIZ)) {
                String strLIZ3 = UnslidableGeckoHelper.LIZ();
                Application application = C440190H7u.LIZ;
                if (application != null) {
                    fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(application);
                }
                C1540750q5W c1540750q5W = new C1540750q5W(context, new File(fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir, "offlineX"), strLIZ3);
                try {
                    inputStreamLJ = c1540750q5W.LJ(strRelease);
                } catch (Throwable th) {
                    try {
                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.f.pla1.bu.mai1.uns.res2.uns4", "dolores4inpstr1frel5pat", "java/lang/Throwable", ProfileManager.VERSION);
                        StringBuilder sb7 = StringBuilderCache.get();
                        sb7.append("failed to load resource by VersionedResLoader, e.msg=");
                        sb7.append(th.getMessage());
                        C444930HQa.LIZIZ("UnslidableResManager", StringBuilderCache.release(sb7));
                        inputStreamLJ = null;
                    } finally {
                        c1540750q5W.LJFF();
                    }
                }
                if (inputStreamLJ != null) {
                    LottieTask<LottieComposition> lottieTaskFromJsonInputStream = LottieCompositionFactory.fromJsonInputStream(inputStreamLJ, String.valueOf(inputStreamLJ.hashCode()));
                    lottieTaskFromJsonInputStream.addListener(new LottieListener() { // from class: X.1Gti
                        @Override // com.airbnb.lottie.LottieListener
                        public final void onResult(Object obj) throws IOException {
                            LottieComposition lottieComposition = (LottieComposition) obj;
                            C197304121j c197304121j2 = C197304121j.LIZ;
                            String resChannel2 = resChannel;
                            String cdnUrl2 = cdnUrl;
                            Intrinsics.checkNotNullParameter(resChannel2, "resChannel");
                            Intrinsics.checkNotNullParameter(cdnUrl2, "cdnUrl");
                            C197304121j.LIZIZ = resChannel2;
                            C197304121j.LIZJ = cdnUrl2;
                            final String lottieImagesFolder = c197304121j2.LIZ("images");
                            if (lottieImagesFolder != null && !StringsKt__StringsKt.isBlank(lottieImagesFolder)) {
                                Intrinsics.checkNotNull(lottieComposition);
                                LottieAnimationView lottieAnimationView = c1375050lmG.LJIIL;
                                Intrinsics.checkNotNullParameter(lottieAnimationView, "<this>");
                                Intrinsics.checkNotNullParameter(lottieImagesFolder, "lottieImagesFolder");
                                lottieAnimationView.setImageAssetDelegate(new ImageAssetDelegate() { // from class: X.0zXW
                                    /* JADX WARN: Removed duplicated region for block: B:41:0x00a2  */
                                    @Override // com.airbnb.lottie.ImageAssetDelegate
                                    /*
                                        Code decompiled incorrectly, please refer to instructions dump.
                                        To view partially-correct add '--show-bad-code' argument
                                    */
                                    public final android.graphics.Bitmap fetchBitmap(com.airbnb.lottie.LottieImageAsset r9) {
                                        /*
                                            r8 = this;
                                            android.graphics.BitmapFactory$Options r3 = new android.graphics.BitmapFactory$Options
                                            r3.<init>()
                                            r6 = 1
                                            r3.inScaled = r6
                                            r0 = 160(0xa0, float:2.24E-43)
                                            r3.inDensity = r0
                                            X.1HgY r0 = X.C2368421Hgj.LIZJ
                                            boolean r0 = r0.LIZ
                                            if (r0 == 0) goto L19
                                            boolean r0 = r9.canDownSampleBitmap
                                            if (r0 == 0) goto L19
                                            r0 = 2
                                            r3.inSampleSize = r0
                                        L19:
                                            java.lang.StringBuilder r0 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> L2f
                                            r0.<init>()     // Catch: java.lang.Exception -> L2f
                                            java.lang.String r2 = r1     // Catch: java.lang.Exception -> L2f
                                            java.lang.String r1 = java.io.File.separator     // Catch: java.lang.Exception -> L2f
                                            java.lang.String r0 = r9.getFileName()     // Catch: java.lang.Exception -> L2f
                                            java.lang.String r0 = O.O.C(r2, r1, r0)     // Catch: java.lang.Exception -> L2f
                                            android.graphics.Bitmap r3 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile(r0, r3)     // Catch: java.lang.Exception -> L2f
                                            goto L3c
                                        L2f:
                                            r4 = move-exception
                                            java.lang.String r3 = "java/lang/Exception"
                                            java.lang.String r2 = "1"
                                            java.lang.String r1 = "c.s.a.u.aw.f.pla1.bu.mai1.uns.res2.ResourcesLoaderKt$setImageAssetDelegate$1"
                                            java.lang.String r0 = "fetbit"
                                            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
                                            r3 = 0
                                        L3c:
                                            X.1HgY r1 = X.C2368421Hgj.LIZJ
                                            boolean r0 = r1.LIZ
                                            if (r0 == 0) goto Lbd
                                            int r4 = r9.getWidth()
                                            int r5 = r9.getHeight()
                                            if (r3 == 0) goto Lbd
                                            if (r4 <= 0) goto Lbd
                                            if (r5 <= 0) goto Lbd
                                            boolean r0 = r1.LJFF
                                            java.lang.String r7 = "createScaledBitmap(...)"
                                            if (r0 == 0) goto La5
                                            boolean r0 = X.C2367691HfY.LIZIZ()
                                            if (r0 == 0) goto La2
                                            int r2 = r9.getWidth()
                                            int r1 = r9.getHeight()
                                            r0 = 32
                                            if (r2 < r0) goto La2
                                            if (r1 < r0) goto La2
                                            int r2 = r4 / 2
                                            int r1 = r5 / 2
                                        L6e:
                                            int r0 = r3.getWidth()
                                            if (r0 > r2) goto L97
                                            int r0 = r3.getHeight()
                                            if (r0 > r1) goto L97
                                            r1 = r3
                                        L7b:
                                            int r0 = r1.getWidth()
                                            if (r0 < r4) goto L87
                                            int r0 = r1.getHeight()
                                            if (r0 >= r5) goto L89
                                        L87:
                                            r9.bitmapHasBeenOptMemory = r6
                                        L89:
                                            boolean r0 = X.C2368421Hgj.LIZ
                                            if (r0 == 0) goto L96
                                            int r0 = r3.getWidth()
                                            if (r0 != r4) goto L96
                                            r3.getHeight()
                                        L96:
                                            return r1
                                        L97:
                                            android.graphics.Bitmap r1 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap(r3, r2, r1, r6)
                                            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r7)
                                            r3.recycle()
                                            goto L7b
                                        La2:
                                            r2 = r4
                                            r1 = r5
                                            goto L6e
                                        La5:
                                            int r0 = r3.getWidth()
                                            if (r0 != r4) goto Lb2
                                            int r0 = r3.getHeight()
                                            if (r0 != r5) goto Lb2
                                            return r3
                                        Lb2:
                                            android.graphics.Bitmap r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap(r3, r4, r5, r6)
                                            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r7)
                                            r3.recycle()
                                            return r0
                                        Lbd:
                                            return r3
                                        */
                                        throw new UnsupportedOperationException("Method not decompiled: X.C1904070zXW.fetchBitmap(com.airbnb.lottie.LottieImageAsset):android.graphics.Bitmap");
                                    }
                                });
                                lottieAnimationView.setComposition(lottieComposition);
                                c1375050lmG.LJII = true;
                                return;
                            }
                            c1375050lmG.LIZ(context);
                        }
                    });
                    lottieTaskFromJsonInputStream.addFailureListener(new LottieListener() { // from class: X.0lmP
                        @Override // com.airbnb.lottie.LottieListener
                        public final void onResult(Object obj) throws IOException {
                            c1375050lmG.LIZ(context);
                        }
                    });
                }
            } else {
                C197304121j.LIZJ(c197304121j);
            }
            c1375050lmG.LIZ(context);
        } else {
            c1375050lmG.LIZ(context);
        }
        C1375090lmK c1375090lmK = new C1375090lmK();
        SoundPool soundPoolBuild = new SoundPool.Builder().setMaxStreams(1).setAudioAttributes(new AudioAttributes.Builder().setLegacyStreamType(3).build()).build();
        c1375090lmK.LIZ = soundPoolBuild;
        if (soundPoolBuild != null) {
            try {
                c1375090lmK.LIZIZ = soundPoolBuild.load(context, R.raw.anti_addiction_remind_not_slide_up_siu_music, 1);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.pla1.bu.mai1.uns.h.ani8", "insoupoo", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        c1375050lmG.LJFF = c1375090lmK;
        C1375050lmG c1375050lmG2 = this.LJIIJ;
        if (c1375050lmG2 != null) {
            c1375050lmG2.LJIJJLI = new Runnable() { // from class: X.1Gth
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    String str3 = this.a.LJIJI;
                    StringBuilder sb8 = StringBuilderCache.get();
                    sb8.append("onAnimationComplete, isDelayAutoRestAction=");
                    sb8.append(this.a.LJIJ);
                    ALog.i(str3, StringBuilderCache.release(sb8));
                    BlockSwipeUpProcedure blockSwipeUpProcedure = this.a;
                    if (blockSwipeUpProcedure.LJIJ) {
                        C19901612n5 c19901612n52 = C14BT.LIZ;
                        Aweme aweme2 = blockSwipeUpProcedure.LIZIZ.getAweme();
                        Intrinsics.checkNotNullExpressionValue(aweme2, "getAweme(...)");
                        C14BT.LIZ(aweme2);
                        this.a.LIZLLL.LIZ();
                    }
                }
            };
        }
        C14PX c14px2 = C14PX.LIZ;
        String aid3 = aweme.getAid();
        if (aid3 == null) {
            aid3 = "";
        }
        c14px2.getClass();
        String resChannel2 = C14PX.LIZ(aid3);
        String aid4 = aweme.getAid();
        if (aid4 == null) {
            aid4 = "";
        }
        String cdnUrl2 = C14PX.LIZJ(aid4);
        C197304121j c197304121j2 = C197304121j.LIZ;
        Intrinsics.checkNotNullParameter(resChannel2, "resChannel");
        Intrinsics.checkNotNullParameter(cdnUrl2, "cdnUrl");
        C197304121j.LIZIZ = resChannel2;
        C197304121j.LIZJ = cdnUrl2;
        String strLIZ4 = c197304121j2.LIZ("anti_audio.m4a");
        if (strLIZ4 != null && !StringsKt__StringsKt.isBlank(strLIZ4) && new File(strLIZ4).exists()) {
            Context context2 = this.LIZ.context();
            InterfaceC1659530tB6 interfaceC1659530tB6 = this.LIZIZ.mFeedContext;
            if (interfaceC1659530tB6 != null && (feedPlayerContext = interfaceC1659530tB6.feedPlayerContext()) != null) {
                iPlayerManagerLJIIJ = feedPlayerContext.LJIIJ();
            } else {
                iPlayerManagerLJIIJ = null;
            }
            c2350921Gtb = new C2350921Gtb(strLIZ4, context2, iPlayerManagerLJIIJ);
        } else {
            String str3 = this.LJIJI;
            StringBuilder sb8 = StringBuilderCache.get();
            sb8.append("audioPath=");
            sb8.append(strLIZ4);
            sb8.append(", exist=");
            if (strLIZ4 == null) {
                strLIZ4 = "";
            }
            sb8.append(new File(strLIZ4).exists());
            ALog.i(str3, StringBuilderCache.release(sb8));
            c2350921Gtb = null;
        }
        this.LJIIIZ = c2350921Gtb;
        final FeedPlayerContext feedPlayerContext2 = this.LIZIZ.mFeedContext.feedPlayerContext();
        final QLiveData<Boolean> isSelected = this.LJIIIIZZ;
        final C1025120cfr lifecycleOwner = this.LJI;
        Intrinsics.checkNotNullParameter(feedPlayerContext2, "<this>");
        Intrinsics.checkNotNullParameter(isSelected, "isSelected");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        final ?? r5 = new MutableLiveData<Integer>(lifecycleOwner, feedPlayerContext2, isSelected) { // from class: X.0mMY
            public final C1397540mMX a;
            public final /* synthetic */ FeedPlayerContext b;
            public final /* synthetic */ LifecycleOwner c;

            @Override // androidx.lifecycle.LiveData
            public final void onActive() {
                super.onActive();
                this.b.observer(this.c, this.a);
            }

            @Override // androidx.lifecycle.LiveData
            public final void onInactive() {
                super.onInactive();
                this.b.removeObserverForever(this.a);
            }

            /* JADX WARN: Type inference failed for: r0v0, types: [X.0mMX] */
            {
                this.a = new FeedPlayContextObserver() { // from class: X.0mMX
                    @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                    public final void onManualResolutionChanged(String str4, ManualResolution manualResolution, int i) {
                    }

                    @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                    public final void onVideoBitrateChanged(String str4, IResolution iResolution, int i) {
                    }

                    @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayContextObserver
                    public final long getFeedPlayerContextFlags() {
                        return FeedPlayContextObserver.C0;
                    }

                    @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                    public final void Ao(FeedFirstFrameFromResumeParam feedFirstFrameFromResumeParam) {
                        FeedPlayContextObserver.DefaultImpls.onRenderFirstFrameFromResume(this, feedFirstFrameFromResumeParam);
                    }

                    @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                    public final void LI(FeedPausePlayParam feedPausePlayParam) {
                        FeedPlayContextObserver.DefaultImpls.onPausePlay(this, feedPausePlayParam);
                    }

                    @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                    public final void LLLJ(FeedPlayReadyParam feedPlayReadyParam) {
                        FeedPlayContextObserver.DefaultImpls.onRenderReady(this, feedPlayReadyParam);
                    }

                    @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                    public final void Na(FeedResumePlayParam feedResumePlayParam) {
                        FeedPlayContextObserver.DefaultImpls.onResumePlay(this, feedResumePlayParam);
                    }

                    @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                    public final void cI(FeedPlayFailedParam feedPlayFailedParam) {
                        FeedPlayContextObserver.DefaultImpls.onPlayFailed(this, feedPlayFailedParam);
                    }

                    @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                    public final void eN(FeedPlayingParam feedPlayingParam) {
                        FeedPlayContextObserver.DefaultImpls.onPlaying(this, feedPlayingParam);
                    }

                    @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                    public final void ip(FeedPlayCompletedParam feedPlayCompletedParam) {
                        FeedPlayContextObserver.DefaultImpls.onPlayCompleted(this, feedPlayCompletedParam);
                    }

                    @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                    public final void j9(FeedFirstFrameParam feedFirstFrameParam) {
                        FeedPlayContextObserver.DefaultImpls.onRenderFirstFrame(this, feedFirstFrameParam);
                    }

                    @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                    public final void k4(FeedPlayBaseParam feedPlayBaseParam) {
                        FeedPlayContextObserver.DefaultImpls.onPlayRelease(this, feedPlayBaseParam);
                    }

                    @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                    public final void nj(FeedPlayBufferingParam feedPlayBufferingParam) {
                        FeedPlayContextObserver.DefaultImpls.onBuffering(this, feedPlayBufferingParam);
                    }

                    @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                    public final void nm(FeedPlayCompletedParam feedPlayCompletedParam) {
                        FeedPlayContextObserver.DefaultImpls.beforeNotifyCompletedPlay(this, feedPlayCompletedParam);
                    }

                    @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                    public final void onSpeedChanged(FeedSpeedChangedParam feedSpeedChangedParam) {
                        FeedPlayContextObserver.DefaultImpls.onSpeedChanged(this, feedSpeedChangedParam);
                    }

                    @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                    public final void pz(FeedPlayCompletedParam feedPlayCompletedParam) {
                        FeedPlayContextObserver.DefaultImpls.onPlayCompletedFirst(this, feedPlayCompletedParam);
                    }

                    @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                    public final void qe(FeedPlayPrepareParam feedPlayPrepareParam) {
                        FeedPlayContextObserver.DefaultImpls.onPlayPrepare(this, feedPlayPrepareParam);
                    }

                    @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                    public final void wm(FeedResumeParam feedResumeParam) {
                        FeedPlayContextObserver.DefaultImpls.onResumeByUser(this, feedResumeParam);
                    }

                    @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                    public final void yF(boolean z) {
                        FeedPlayContextObserver.DefaultImpls.onHandlePlay(this, z);
                    }

                    @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                    public final void I1(FeedTryPreRenderParam param) {
                        Intrinsics.checkNotNullParameter(param, "param");
                    }

                    @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                    public final void In(FeedPlayReadyParam param) {
                        Intrinsics.checkNotNullParameter(param, "param");
                    }

                    @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                    public final void Ks(FeedSeekStartParam param) {
                        Intrinsics.checkNotNullParameter(param, "param");
                    }

                    @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                    public final void OG(FeedPlayReadyParam param) {
                        Intrinsics.checkNotNullParameter(param, "param");
                    }

                    @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                    public final void PJ(FeedSeekEndParam param) {
                        Intrinsics.checkNotNullParameter(param, "param");
                    }

                    @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                    public final void SL(FeedSubtitleInfoParam param) {
                        Intrinsics.checkNotNullParameter(param, "param");
                    }

                    @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                    public final void a4(FeedPlayStopParam param) {
                        Intrinsics.checkNotNullParameter(param, "param");
                    }

                    @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                    public final void yD(FeedResumePlayParam param) {
                        Intrinsics.checkNotNullParameter(param, "param");
                    }

                    @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                    public final void Pz(FeedPlayProgressParam param) {
                        Intrinsics.checkNotNullParameter(param, "param");
                        FeedPlayContextObserver.DefaultImpls.onPlayProgressChanged(this, param);
                        if (!Intrinsics.areEqual(isSelected.getValue(), Boolean.TRUE)) {
                            return;
                        }
                        postValue(Integer.valueOf((int) ((param.LIZLLL() * param.LJFF()) / 100.0f)));
                    }

                    @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                    public final void VC(FeedPlayProgressParam feedPlayProgressParam, String str4) {
                        FeedPlayContextObserver.DefaultImpls.onPlayProgressChanged(this, feedPlayProgressParam, str4);
                    }

                    @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                    public final void Xu(FeedPlayProgressParam param, String str4, boolean z) {
                        Intrinsics.checkNotNullParameter(param, "param");
                    }
                };
            }
        };
        this.LJIIL = r5;
        C1025120cfr c1025120cfr2 = this.LJI;
        ?? r0 = new Observer<Integer>() { // from class: X.1Gtf
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                Boolean boolValueOf;
                int iIntValue;
                C1375050lmG c1375050lmG3;
                Integer num = (Integer) obj;
                String str4 = this.a.LJIJI;
                StringBuilder sb9 = StringBuilderCache.get();
                sb9.append("[#");
                sb9.append(hashCode());
                sb9.append("]playProgress[");
                sb9.append(hashCode());
                sb9.append("] >> ");
                sb9.append(num);
                sb9.append(", ");
                sb9.append(this.a.LJ);
                sb9.append(", ");
                sb9.append(this.a.LJFF);
                sb9.append(", isPlaying=");
                C1375050lmG c1375050lmG4 = this.a.LJIIJ;
                if (c1375050lmG4 != null) {
                    boolValueOf = Boolean.valueOf(c1375050lmG4.LIZLLL());
                } else {
                    boolValueOf = null;
                }
                sb9.append(boolValueOf);
                ALog.i(str4, StringBuilderCache.release(sb9));
                if (num != null) {
                    iIntValue = num.intValue();
                } else {
                    iIntValue = 0;
                }
                long j = iIntValue;
                BlockSwipeUpProcedure blockSwipeUpProcedure = this.a;
                if (j >= blockSwipeUpProcedure.LJFF && ((c1375050lmG3 = blockSwipeUpProcedure.LJIIJ) == null || !c1375050lmG3.LIZLLL())) {
                    C19901612n5 c19901612n52 = C14BT.LIZ;
                    Aweme aweme2 = aweme;
                    Intrinsics.checkNotNull(aweme2);
                    C14BT.LIZ(aweme2);
                    this.a.LIZLLL.LIZ();
                    String str5 = this.a.LJIJI;
                    StringBuilder sb10 = StringBuilderCache.get();
                    sb10.append("[#");
                    sb10.append(hashCode());
                    sb10.append("]playProgress[");
                    sb10.append(hashCode());
                    sb10.append("] >> disableOverScroll && markViewed");
                    ALog.i(str5, StringBuilderCache.release(sb10));
                }
                BlockSwipeUpProcedure blockSwipeUpProcedure2 = this.a;
                long j2 = blockSwipeUpProcedure2.LJ - j;
                C1375050lmG c1375050lmG5 = blockSwipeUpProcedure2.LJIIJ;
                if (c1375050lmG5 != null) {
                    c1375050lmG5.LJI((int) TimeUnit.MILLISECONDS.toSeconds(j2));
                }
                BlockSwipeUpProcedure blockSwipeUpProcedure3 = this.a;
                if (j >= blockSwipeUpProcedure3.LJ) {
                    C1375050lmG c1375050lmG6 = blockSwipeUpProcedure3.LJIIJ;
                    if (c1375050lmG6 != null && c1375050lmG6.LIZLLL()) {
                        return;
                    }
                    r5.removeObserver(this);
                    String str6 = this.a.LJIJI;
                    StringBuilder sb11 = StringBuilderCache.get();
                    sb11.append("[#");
                    sb11.append(hashCode());
                    sb11.append("]playProgress[");
                    sb11.append(hashCode());
                    sb11.append("] >> removeObserver, remain=");
                    sb11.append(j2);
                    ALog.i(str6, StringBuilderCache.release(sb11));
                }
            }
        };
        this.LJIILIIL = r0;
        r5.observe(c1025120cfr2, r0);
        InterfaceC2351001Gtj interfaceC2351001Gtj = this.LIZLLL;
        final ALambdaS324S0300000_51 aLambdaS324S0300000_51 = new ALambdaS324S0300000_51(this, (BlockSwipeUpProcedure) r5, (LiveData<Integer>) aweme, (Aweme) 24);
        interfaceC2351001Gtj.LIZIZ(new C1IHV(aLambdaS324S0300000_51) { // from class: X.07kI
            public final Function0<Unit> LIZ;

            {
                Intrinsics.checkNotNullParameter(aLambdaS324S0300000_51, "onSwiped");
                this.LIZ = aLambdaS324S0300000_51;
            }

            @Override // X.C1IHV
            public final void LIZ(int i, int i2) {
                if (i != 0 && i2 == 0) {
                    this.LIZ.invoke();
                }
            }
        });
        C898903Wm c898903Wm2 = C14PX.LIZLLL;
        if (c898903Wm2 != null && (iLIZ = c898903Wm2.LIZ()) > 0) {
            ALog.i(this.LJIJI, "schedule autoResetScrollerAction for " + iLIZ + " seconds");
            this.LJIILLIIL.postDelayed(this.LJIIZILJ, TimeUnit.SECONDS.toMillis((long) iLIZ));
        }
    }

    /* JADX WARN: Type inference failed for: r0v13, types: [X.1Gtg] */
    public BlockSwipeUpProcedure(QContext qContext, VideoItemParams videoItemParam, ViewGroup root, InterfaceC2351001Gtj overScroller) {
        Intrinsics.checkNotNullParameter(qContext, "qContext");
        Intrinsics.checkNotNullParameter(videoItemParam, "videoItemParam");
        Intrinsics.checkNotNullParameter(root, "root");
        Intrinsics.checkNotNullParameter(overScroller, "overScroller");
        this.LIZ = qContext;
        this.LIZIZ = videoItemParam;
        this.LIZJ = root;
        this.LIZLLL = overScroller;
        this.LJ = 7000L;
        this.LJFF = 7000L;
        C1025120cfr c1025120cfr = videoItemParam.feedItemFragment;
        Intrinsics.checkNotNull(c1025120cfr);
        this.LJI = c1025120cfr;
        FeedItemFragmentVM feedItemFragmentVM = (FeedItemFragmentVM) qContext.vmOfFragment(FeedItemFragmentVM.class, c1025120cfr);
        this.LJII = feedItemFragmentVM;
        this.LJIIIIZZ = feedItemFragmentVM.b;
        this.LJIILL = LazyKt__LazyJVMKt.lazy(new ALambdaS871S0100000_40(this, 122));
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "BlockSwipeUpProcedure_<init>_handler");
        this.LJIILLIIL = transmitHandler;
        this.LJIIZILJ = new Runnable() { // from class: X.1Gtg
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                Boolean boolValueOf;
                String str = this.a.LJIJI;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("timeout, execute autoResetScrollerAction, isPlaying=");
                C1375050lmG c1375050lmG = this.a.LJIIJ;
                if (c1375050lmG != null) {
                    boolValueOf = Boolean.valueOf(c1375050lmG.LIZLLL());
                } else {
                    boolValueOf = null;
                }
                sb.append(boolValueOf);
                ALog.i(str, StringBuilderCache.release(sb));
                C1375050lmG c1375050lmG2 = this.a.LJIIJ;
                if (c1375050lmG2 != null && c1375050lmG2.LIZLLL()) {
                    ALog.i(this.a.LJIJI, "delay execute autoResetScrollerAction");
                    this.a.LJIJ = true;
                    return;
                }
                C19901612n5 c19901612n5 = C14BT.LIZ;
                Aweme aweme = this.a.LIZIZ.getAweme();
                Intrinsics.checkNotNullExpressionValue(aweme, "getAweme(...)");
                C14BT.LIZ(aweme);
                this.a.LIZLLL.LIZ();
            }
        };
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BlockSwipeUpProcedure:");
        sb.append(LJIJJ.getAndIncrement());
        this.LJIJI = StringBuilderCache.release(sb);
    }
}
