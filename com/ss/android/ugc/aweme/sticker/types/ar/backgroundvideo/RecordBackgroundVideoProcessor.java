package com.ss.android.ugc.aweme.sticker.types.ar.backgroundvideo;

import X.C0HJ8;
import X.C0R63;
import X.C0RHY;
import X.C0RQX;
import X.C0RUM;
import X.C0RUN;
import X.C0RUV;
import X.C1339120kqJ;
import X.C1G59;
import X.C2268221DjV;
import X.C692300Qyv;
import X.C692560QzL;
import X.C694390R5m;
import X.C694460R5t;
import X.C700060RRh;
import X.C701690RXo;
import X.InterfaceC687550QrG;
import X.InterfaceC692890Qzs;
import X.InterfaceC697230RGk;
import X.InterfaceC699540RPh;
import X.InterfaceC700170RRs;
import android.content.Context;
import android.text.TextUtils;
import androidx.appcompat.app.AppCompatActivity;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONArrayProtectorUtils;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.asve.recorder.effect.IEffectController;
import com.ss.android.ugc.aweme.out.AVServiceImpl;
import com.ss.android.ugc.aweme.services.ISDKService;
import com.ss.android.ugc.aweme.services.SplitParams;
import com.ss.android.ugc.aweme.shortvideo.AVMusic;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoSegments;
import com.ss.android.ugc.aweme.shortvideo.ui.TimeSpeedModelExtension;
import com.ss.android.ugc.aweme.sticker.core.RecordStickerLogicComponent;
import com.ss.android.ugc.aweme.sticker.model.BackgroundVideo;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.tools.utils.FileUtils;
import com.ss.android.vesdk.VEUtils;
import java.io.File;
import java.util.Iterator;
import java.util.UUID;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.AFLambdaS314S0000000_16;
import kotlin.jvm.internal.AFLambdaS371S0000000_16;
import kotlin.jvm.internal.ALambdaS636S0200000_16;
import kotlin.jvm.internal.ALambdaS847S0100000_16;
import kotlin.jvm.internal.Intrinsics;
import kotlin.random.Random;
import kotlin.ranges.RangesKt___RangesKt;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes9.dex */
public final class RecordBackgroundVideoProcessor implements InterfaceC699540RPh {
    public final AppCompatActivity LIZ;
    public final ObjectContainer LIZIZ;
    public final ShortVideoContext LIZJ;
    public final InterfaceC687550QrG LIZLLL;
    public final Function0<InterfaceC692890Qzs> LJ;
    public final IEffectController LJFF;
    public final InterfaceC697230RGk LJI;
    public boolean LJII;
    public String LJIIIIZZ;
    public String LJIIIZ;
    public String LJIIJ;
    public boolean LJIIJJI;
    public boolean LJIIL;
    public final Lazy LJIILIIL;

    @Override // X.InterfaceC699540RPh
    public final void LJ() {
        this.LJII = true;
    }

    @Override // X.InterfaceC699540RPh
    public final void LJFF() {
        this.LJIIJ = "backGroundInput";
    }

    @Override // X.InterfaceC699540RPh
    public final void te() {
        this.LJII = this.LJIIJJI;
    }

    @Override // X.InterfaceC699540RPh
    public final void Dg() {
        if (this.LJIIJJI) {
            LJIIIZ(this.LIZ, this.LJIIJ, this.LJIIIIZZ, this.LJIIIZ);
        }
    }

    @Override // X.InterfaceC699540RPh
    public final void Ue() {
        if (this.LJIIJJI) {
            LJIIIZ(this.LIZ, null, null, null);
        }
    }

    @Override // X.InterfaceC699540RPh
    public final void LIZIZ() {
        ShortVideoContext shortVideoContext = ((C694390R5m) C0R63.LIZJ(this.LIZIZ, this.LIZ).get(C694390R5m.class)).a;
        if (shortVideoContext == null || !this.LJIIJJI) {
            return;
        }
        ShortVideoSegments shortVideoSegments = shortVideoContext.b.g;
        Intrinsics.checkNotNullExpressionValue(shortVideoSegments, "getDurings(...)");
        BackgroundVideo backgroundVideo = shortVideoContext.b.u;
        if (backgroundVideo != null) {
            Iterator<TimeSpeedModelExtension> it = shortVideoSegments.iterator();
            boolean z = true;
            while (it.hasNext()) {
                if (Intrinsics.areEqual(it.next().getBackgroundVideo(), backgroundVideo)) {
                    z = false;
                }
            }
            if (z) {
                C0RUV.LIZJ(backgroundVideo.getVideoPath(), backgroundVideo.getAudioPath());
            }
        }
        shortVideoContext.b.u = null;
        this.LJIIIIZZ = "";
        this.LJIIIZ = "";
        LJIIIZ(this.LIZ, null, null, null);
        C1G59.LIZJ(C1339120kqJ.LIZIZ, "BackgroundVideo remove BGV");
        this.LJIIJJI = false;
        LJII(0L);
    }

    @Override // X.InterfaceC699540RPh
    public final void LJI(Double d) {
        if (d != null) {
            double dDoubleValue = d.doubleValue();
            if (this.LJIIJJI) {
                C1339120kqJ c1339120kqJ = C1339120kqJ.LIZIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("BackgroundVideo set speed：");
                sb.append(dDoubleValue);
                C1G59.LIZJ(c1339120kqJ, StringBuilderCache.release(sb));
                this.LJFF.LJJIIJZLJL(d.doubleValue());
            }
        }
    }

    public final void LJII(long j) {
        long jCoerceAtLeast;
        ShortVideoContext shortVideoContext = ((C694390R5m) C0R63.LIZJ(this.LIZIZ, this.LIZ).get(C694390R5m.class)).a;
        Intrinsics.checkNotNullExpressionValue(shortVideoContext, "getShortVideoContext(...)");
        long jLIZJ = C694460R5t.LIZJ(shortVideoContext);
        AVMusic aVMusic = C701690RXo.LJ().LIZ;
        String str = shortVideoContext.b.D;
        if (aVMusic != null && !TextUtils.isEmpty(str)) {
            jCoerceAtLeast = RangesKt___RangesKt.coerceAtMost(jLIZJ, C2268221DjV.LIZ().LJIILLIIL().getMusicService().resolveMusicDuration(aVMusic, str));
        } else {
            jCoerceAtLeast = RangesKt___RangesKt.coerceAtLeast(jLIZJ, j);
        }
        if (j > 0) {
            jCoerceAtLeast = RangesKt___RangesKt.coerceAtMost(jCoerceAtLeast, j);
        }
        long jCoerceAtMost = jCoerceAtLeast - shortVideoContext.b.i;
        if (!this.LJIIL && j > 0) {
            jCoerceAtMost = RangesKt___RangesKt.coerceAtMost(jCoerceAtMost, j);
        }
        long j2 = shortVideoContext.b.i + jCoerceAtMost;
        shortVideoContext.LJJLJ(j2);
        C1339120kqJ c1339120kqJ = C1339120kqJ.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("changeShootDuration：maxDuration=");
        sb.append(j2);
        C1G59.LJIILIIL(c1339120kqJ, StringBuilderCache.release(sb));
        C692560QzL c692560QzL = new C692560QzL(j2);
        InterfaceC692890Qzs interfaceC692890QzsInvoke = this.LJ.invoke();
        if (interfaceC692890QzsInvoke != null) {
            interfaceC692890QzsInvoke.uv0(c692560QzL);
        }
        this.LIZLLL.l0().getMediaController().LJJIJIIJI(j2);
    }

    @Override // X.InterfaceC699540RPh
    public final void LIZ(Effect faceStickerBean) {
        JSONArray jSONArrayOptJSONArray;
        Intrinsics.checkNotNullParameter(faceStickerBean, "faceStickerBean");
        if (this.LJII) {
            LJIIIIZZ(this.LJIIIIZZ, this.LJIIIZ);
            this.LJII = false;
            return;
        }
        boolean zLJJIFFI = C0RQX.LJJIFFI(faceStickerBean);
        this.LJIIL = zLJJIFFI;
        String str = "";
        if (zLJJIFFI) {
            final C0RUN c0run = new C0RUN(this.LIZ, this.LIZJ, faceStickerBean);
            AFLambdaS314S0000000_16 startCallback = AFLambdaS314S0000000_16.get$arr$(735);
            final ALambdaS636S0200000_16 aLambdaS636S0200000_16 = new ALambdaS636S0200000_16(this, faceStickerBean, 0);
            Intrinsics.checkNotNullParameter(startCallback, "startCallback");
            startCallback.invoke();
            if (!FileUtils.LIZJ(C0RUV.LIZ(c0run.LIZIZ.F))) {
                FileUtils.LJII(C0RUV.LIZ(c0run.LIZIZ.F), false);
            }
            String[] strArr = {"", ""};
            if (!TextUtils.isEmpty(c0run.LIZJ.getSdkExtra())) {
                try {
                    JSONObject jSONObjectOptJSONObject = new JSONObject(c0run.LIZJ.getSdkExtra()).optJSONObject("vl");
                    if (jSONObjectOptJSONObject != null && (jSONArrayOptJSONArray = jSONObjectOptJSONObject.optJSONArray("multi_vPath")) != null && jSONArrayOptJSONArray.length() > 0) {
                        JSONArray jSONArrayOptJSONArray2 = jSONObjectOptJSONObject.optJSONArray("multi_aPath");
                        int iRandom = RangesKt___RangesKt.random(RangesKt___RangesKt.until(0, jSONArrayOptJSONArray.length()), Random.Default);
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append(c0run.LIZJ.getUnzipPath());
                        sb.append(JSONArrayProtectorUtils.getString(jSONArrayOptJSONArray, iRandom));
                        strArr[0] = StringBuilderCache.release(sb);
                        if (jSONArrayOptJSONArray2 != null && iRandom < jSONArrayOptJSONArray2.length()) {
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append(c0run.LIZJ.getUnzipPath());
                            sb2.append(JSONArrayProtectorUtils.getString(jSONArrayOptJSONArray2, iRandom));
                            strArr[1] = StringBuilderCache.release(sb2);
                        }
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.st.ty.ar.bac9.def48", "goriviaupat", "java/lang/Exception", ProfileManager.VERSION);
                    C1339120kqJ c1339120kqJ = C1339120kqJ.LIZIZ;
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("BackgroundVideo, parse sticker extra fail, ");
                    sb3.append(c0run.LIZJ);
                    sb3.append(".sdkExtra");
                    C1G59.LJI(c1339120kqJ, StringBuilderCache.release(sb3));
                }
            }
            String str2 = strArr[0];
            String str3 = strArr[1];
            if (FileUtils.LIZJ(str3)) {
                c0run.LJ = str2;
                c0run.LJFF = str3;
            } else if (!TextUtils.isEmpty(str2)) {
                String strLIZIZ = C0HJ8.LIZIZ(str2);
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append(c0run.LIZLLL);
                String str4 = File.separator;
                sb4.append(str4);
                sb4.append(strLIZIZ);
                sb4.append("_background_v");
                c0run.LJ = StringBuilderCache.release(sb4);
                StringBuilder sb5 = StringBuilderCache.get();
                sb5.append(c0run.LIZLLL);
                sb5.append(str4);
                sb5.append(strLIZIZ);
                sb5.append("_background_a");
                c0run.LJFF = StringBuilderCache.release(sb5);
            }
            if (FileUtils.LIZJ(c0run.LIZLLL) && FileUtils.LIZJ(c0run.LJ) && FileUtils.LIZJ(c0run.LJFF) && VEUtils.getVideoFileInfo(c0run.LJ) != null && VEUtils.getAudioFileInfo(c0run.LJFF) != null) {
                FileUtils.LJFF(c0run.LJ, c0run.LJI);
                FileUtils.LJFF(c0run.LJFF, c0run.LJII);
                aLambdaS636S0200000_16.invoke(Boolean.TRUE, c0run.LJI, c0run.LJII);
                return;
            }
            if (!FileUtils.LIZJ(c0run.LIZLLL)) {
                FileUtils.LJII(c0run.LIZLLL, false);
                if (!FileUtils.LIZJ(c0run.LIZLLL)) {
                    C1G59.LJI(C1339120kqJ.LIZIZ, "BackgroundVideo, splitDir create fail");
                    aLambdaS636S0200000_16.invoke(Boolean.FALSE, c0run.LJI, c0run.LJII);
                    return;
                }
            }
            if (!FileUtils.LIZJ(str2)) {
                C1G59.LJI(C1339120kqJ.LIZIZ, "BackgroundVideo, default video not exist");
                aLambdaS636S0200000_16.invoke(Boolean.FALSE, c0run.LJI, c0run.LJII);
                return;
            } else {
                ISDKService sDKService = AVServiceImpl.LIZ().getSDKService();
                Context applicationContext = C2268221DjV.LIZIZ().getApplicationContext();
                Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
                ISDKService.DefaultImpls.split$default(sDKService, new SplitParams(applicationContext, 1000, c0run.LIZLLL, str2, c0run.LJFF, c0run.LJ, true, new ISDKService.SplitCallback() { // from class: X.0RUP
                    @Override // com.ss.android.ugc.aweme.services.ISDKService.SplitCallback
                    public final void onFail(String errorCode, String errorMsg) {
                        Intrinsics.checkNotNullParameter(errorCode, "errorCode");
                        Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
                        Function3<Boolean, String, String, Unit> function3 = aLambdaS636S0200000_16;
                        Boolean bool = Boolean.FALSE;
                        C0RUN c0run2 = c0run;
                        function3.invoke(bool, c0run2.LJI, c0run2.LJII);
                    }

                    @Override // com.ss.android.ugc.aweme.services.ISDKService.SplitCallback
                    public final void onSuccess(int i, int i2) {
                        C0RUN c0run2 = c0run;
                        FileUtils.LJFF(c0run2.LJ, c0run2.LJI);
                        C0RUN c0run3 = c0run;
                        FileUtils.LJFF(c0run3.LJFF, c0run3.LJII);
                        Function3<Boolean, String, String, Unit> function3 = aLambdaS636S0200000_16;
                        Boolean bool = Boolean.TRUE;
                        C0RUN c0run4 = c0run;
                        function3.invoke(bool, c0run4.LJI, c0run4.LJII);
                    }
                }), false, 2, null);
                return;
            }
        }
        final C0RUM c0rum = new C0RUM(this.LIZ, this.LIZJ, faceStickerBean);
        AFLambdaS314S0000000_16 startCallback2 = AFLambdaS314S0000000_16.get$arr$(736);
        final ALambdaS636S0200000_16 aLambdaS636S0200000_162 = new ALambdaS636S0200000_16(this, faceStickerBean, 1);
        Intrinsics.checkNotNullParameter(startCallback2, "startCallback");
        startCallback2.invoke();
        if (!FileUtils.LIZJ(C0RUV.LIZ(c0rum.LIZIZ.F))) {
            FileUtils.LJII(C0RUV.LIZ(c0rum.LIZIZ.F), false);
        }
        if (FileUtils.LIZJ(c0rum.LIZLLL) && FileUtils.LIZJ(c0rum.LJ) && FileUtils.LIZJ(c0rum.LJFF) && VEUtils.getVideoFileInfo(c0rum.LJ) != null && VEUtils.getAudioFileInfo(c0rum.LJFF) != null) {
            FileUtils.LJFF(c0rum.LJ, c0rum.LJI);
            FileUtils.LJFF(c0rum.LJFF, c0rum.LJII);
            aLambdaS636S0200000_162.invoke(Boolean.TRUE, c0rum.LJI, c0rum.LJII);
            return;
        }
        if (!FileUtils.LIZJ(c0rum.LIZLLL)) {
            FileUtils.LJII(c0rum.LIZLLL, false);
            if (!FileUtils.LIZJ(c0rum.LIZLLL)) {
                C1G59.LJI(C1339120kqJ.LIZIZ, "BackgroundVideo, splitDir create fail");
                aLambdaS636S0200000_162.invoke(Boolean.FALSE, c0rum.LJI, c0rum.LJII);
                return;
            }
        }
        try {
            str = c0rum.LIZJ.getUnzipPath() + new JSONObject(c0rum.LIZJ.getSdkExtra()).optJSONObject("vl").optString("vPath");
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.st.ty.ar.bac9.def49", "gori1vipat", "java/lang/Exception", ProfileManager.VERSION);
            C1G59.LJI(C1339120kqJ.LIZIZ, "BackgroundVideo, parse sticker extra fail, " + c0rum.LIZJ + ".sdkExtra");
        }
        if (!FileUtils.LIZJ(str)) {
            C1G59.LJI(C1339120kqJ.LIZIZ, "BackgroundVideo, default video not exist");
            aLambdaS636S0200000_162.invoke(Boolean.FALSE, c0rum.LJI, c0rum.LJII);
        } else {
            ISDKService sDKService2 = AVServiceImpl.LIZ().getSDKService();
            Context applicationContext2 = C2268221DjV.LIZIZ().getApplicationContext();
            Intrinsics.checkNotNullExpressionValue(applicationContext2, "getApplicationContext(...)");
            ISDKService.DefaultImpls.split$default(sDKService2, new SplitParams(applicationContext2, 1000, c0rum.LIZLLL, str, c0rum.LJFF, c0rum.LJ, true, new ISDKService.SplitCallback() { // from class: X.0RUO
                @Override // com.ss.android.ugc.aweme.services.ISDKService.SplitCallback
                public final void onFail(String errorCode, String errorMsg) {
                    Intrinsics.checkNotNullParameter(errorCode, "errorCode");
                    Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
                    Function3<Boolean, String, String, Unit> function3 = aLambdaS636S0200000_162;
                    Boolean bool = Boolean.FALSE;
                    C0RUM c0rum2 = c0rum;
                    function3.invoke(bool, c0rum2.LJI, c0rum2.LJII);
                }

                @Override // com.ss.android.ugc.aweme.services.ISDKService.SplitCallback
                public final void onSuccess(int i, int i2) {
                    C0RUM c0rum2 = c0rum;
                    FileUtils.LJFF(c0rum2.LJ, c0rum2.LJI);
                    C0RUM c0rum3 = c0rum;
                    FileUtils.LJFF(c0rum3.LJFF, c0rum3.LJII);
                    Function3<Boolean, String, String, Unit> function3 = aLambdaS636S0200000_162;
                    Boolean bool = Boolean.TRUE;
                    C0RUM c0rum4 = c0rum;
                    function3.invoke(bool, c0rum4.LJI, c0rum4.LJII);
                }
            }), false, 2, null);
        }
    }

    @Override // X.InterfaceC699540RPh
    public final void LIZLLL(String videoPath, String audioPath) {
        Intrinsics.checkNotNullParameter(videoPath, "videoPath");
        Intrinsics.checkNotNullParameter(audioPath, "audioPath");
        this.LJIIIIZZ = videoPath;
        this.LJIIIZ = audioPath;
    }

    @Override // X.InterfaceC699540RPh
    public final void LIZJ(String path, Function0 onResult) {
        Intrinsics.checkNotNullParameter(path, "path");
        Intrinsics.checkNotNullParameter(onResult, "onResult");
        AVServiceImpl.LIZ().getVideoLegalCheckerAndToastService(this.LIZ).isVideoLengthOrTypeSupportedAndShowErrToast(path, true, 3600000, onResult);
    }

    public final void LJIIIIZZ(String str, String str2) {
        C692300Qyv c692300QyvHe0;
        InterfaceC692890Qzs interfaceC692890QzsInvoke = this.LJ.invoke();
        if (interfaceC692890QzsInvoke != null && (c692300QyvHe0 = interfaceC692890QzsInvoke.he0()) != null && Intrinsics.areEqual(c692300QyvHe0.getValue(), Boolean.TRUE)) {
            ShortVideoContext shortVideoContext = ((C694390R5m) C0R63.LIZJ(this.LIZIZ, this.LIZ).get(C694390R5m.class)).a;
            if (shortVideoContext == null) {
                C1G59.LIZJ(C1339120kqJ.LIZIZ, "BackgroundVideo set BGV error, shortVideo context is null");
                return;
            }
            if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
                Intrinsics.checkNotNull(str);
                VEUtils.VEVideoFileInfo videoFileInfo = VEUtils.getVideoFileInfo(str);
                if (videoFileInfo != null) {
                    int i = videoFileInfo.duration;
                    if (i > 0) {
                        this.LJIIIIZZ = str;
                        this.LJIIIZ = str2;
                        long j = i;
                        shortVideoContext.b.u = new BackgroundVideo(str, str2, j, this.LJIIL, 0L, UUID.randomUUID().toString());
                        LJII(j);
                        C1339120kqJ c1339120kqJ = C1339120kqJ.LIZIZ;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("BackgroundVideo set BGV, videoPath: ");
                        sb.append(str);
                        sb.append(" audioPath: ");
                        sb.append(str2);
                        C1G59.LIZJ(c1339120kqJ, StringBuilderCache.release(sb));
                        LJIIIZ(this.LIZ, this.LJIIJ, str, str2);
                        LJI(Double.valueOf(this.LIZLLL.getSpeed().value()));
                        this.LJIIJJI = true;
                        return;
                    }
                    return;
                }
                C1339120kqJ c1339120kqJ2 = C1339120kqJ.LIZIZ;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("BackgroundVideo getVideoInfo fail, videoPath: ");
                sb2.append(str);
                sb2.append(" audioPath: ");
                sb2.append(str2);
                C1G59.LJI(c1339120kqJ2, StringBuilderCache.release(sb2));
                return;
            }
            C1339120kqJ c1339120kqJ3 = C1339120kqJ.LIZIZ;
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("BackgroundVideo path invalid, videoPath: ");
            sb3.append(str);
            sb3.append(" audioPath: ");
            sb3.append(str2);
            C1G59.LJI(c1339120kqJ3, StringBuilderCache.release(sb3));
            return;
        }
        C700060RRh.LIZ(this.LJI);
    }

    public final void LJIIIZ(AppCompatActivity appCompatActivity, String str, String str2, String str3) {
        C692300Qyv c692300QyvHe0;
        InterfaceC692890Qzs interfaceC692890QzsInvoke = this.LJ.invoke();
        if (interfaceC692890QzsInvoke != null && (c692300QyvHe0 = interfaceC692890QzsInvoke.he0()) != null && Intrinsics.areEqual(c692300QyvHe0.getValue(), Boolean.TRUE)) {
            this.LJFF.LJJLIL(str, str2, str3);
        }
        InterfaceC697230RGk interfaceC697230RGk = this.LJI;
        Intrinsics.checkNotNullParameter(interfaceC697230RGk, "<this>");
        InterfaceC700170RRs interfaceC700170RRsFindStickerHandler = interfaceC697230RGk.findStickerHandler(AFLambdaS371S0000000_16.get$arr$(564));
        if (!(interfaceC700170RRsFindStickerHandler instanceof C0RHY)) {
            interfaceC700170RRsFindStickerHandler = null;
        }
        C0RHY c0rhy = (C0RHY) interfaceC700170RRsFindStickerHandler;
        if (c0rhy != null && C0RQX.LJJIFFI(c0rhy.c)) {
            if (c0rhy.d == 1) {
                c0rhy.b.start();
            } else {
                c0rhy.b.pause();
            }
        }
    }

    public RecordBackgroundVideoProcessor(AppCompatActivity activity, ObjectContainer diContainer, ShortVideoContext shortVideoContext, InterfaceC687550QrG cameraApi, Function0 recordControlApi, IEffectController effectController, RecordStickerLogicComponent stickerModule) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(shortVideoContext, "shortVideoContext");
        Intrinsics.checkNotNullParameter(cameraApi, "cameraApi");
        Intrinsics.checkNotNullParameter(recordControlApi, "recordControlApi");
        Intrinsics.checkNotNullParameter(effectController, "effectController");
        Intrinsics.checkNotNullParameter(stickerModule, "stickerModule");
        this.LIZ = activity;
        this.LIZIZ = diContainer;
        this.LIZJ = shortVideoContext;
        this.LIZLLL = cameraApi;
        this.LJ = recordControlApi;
        this.LJFF = effectController;
        this.LJI = stickerModule;
        this.LJIIIIZZ = "";
        this.LJIIIZ = "";
        this.LJIILIIL = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 889));
    }
}
