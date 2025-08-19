package com.ss.android.ugc.aweme.sticker.text2.aitext;

import X.C1776250wDM;
import X.C1878590ysQ;
import X.C1878650ysW;
import X.C2315281FdD;
import X.C765500Tth;
import X.InterfaceC1736890vBs;
import X.InterfaceC1878610ysS;
import Y.AConsumerS124S0100000_37;
import android.content.Context;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.aitext.AiTextStickerConfigureExperiment;
import com.ss.android.ugc.aweme.im.IMProxy;
import com.ss.android.ugc.aweme.mediachoose.helper.MediaModel;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.android.vesdk.VEUtils;
import com.ss.ugc.aweme.AiTextStickerResult;
import io.reactivex.Observable;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.io.File;
import java.util.concurrent.TimeUnit;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS510S0200000_37;
import kotlin.jvm.internal.ALambdaS921S0100000_37;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public final class AiTextStickerTask {
    public MediaModel LIZ = new MediaModel(-1);
    public C1878590ysQ LIZIZ;
    public Disposable LIZJ;

    public final Pair<C1878590ysQ, Boolean> LIZIZ() {
        InterfaceC1878610ysS interfaceC1878610ysS;
        if (this.LIZ.isVideoType()) {
            final Context contextLIZIZ = C765500Tth.LIZIZ();
            final MediaModel mediaModel = this.LIZ;
            interfaceC1878610ysS = new InterfaceC1878610ysS(contextLIZIZ, mediaModel) { // from class: X.0ysU
                public final MediaModel LIZ;
                public final C1878590ysQ LIZIZ;

                @Override // X.InterfaceC1878610ysS
                public final boolean LIZLLL() {
                    return true;
                }

                @Override // X.InterfaceC1878610ysS
                public final C1878590ysQ LIZJ() {
                    return this.LIZIZ;
                }

                @Override // X.InterfaceC1878610ysS
                public final C1878650ysW LIZIZ(MediaModel model) {
                    Intrinsics.checkNotNullParameter(model, "model");
                    String fileLocalUriPath = this.LIZ.getFileLocalUriPath();
                    Intrinsics.checkNotNullExpressionValue(fileLocalUriPath, "getFileLocalUriPath(...)");
                    return new C1878650ysW(fileLocalUriPath, Math.max(this.LIZ.getWidth(), 1080), Math.max(this.LIZ.getHeight(), 1920));
                }

                @Override // X.InterfaceC1878610ysS
                public final void LIZ(C1878650ysW mediaInfo) {
                    Intrinsics.checkNotNullParameter(mediaInfo, "mediaInfo");
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    Pair<Float, Float> pairLIZ = C1878660ysX.LIZ(mediaInfo.LIZIZ, mediaInfo.LIZJ);
                    float fFloatValue = pairLIZ.getFirst().floatValue();
                    float fFloatValue2 = pairLIZ.getSecond().floatValue();
                    C1878590ysQ c1878590ysQ = this.LIZIZ;
                    int i = (int) fFloatValue;
                    c1878590ysQ.LJI = i;
                    int i2 = (int) fFloatValue2;
                    c1878590ysQ.LJII = i2;
                    VEUtils.resizeImage(mediaInfo.LIZ, c1878590ysQ.LIZ, i, i2, VEUtils.ImgType.Img_jpeg, AiTextStickerConfigureExperiment.LIZ().LJ(), true);
                    this.LIZIZ.LJIIIZ = System.currentTimeMillis() - jCurrentTimeMillis;
                    this.LIZIZ.LJ = C2315281FdD.LJII(mediaInfo.LIZ);
                    C1878590ysQ c1878590ysQ2 = this.LIZIZ;
                    c1878590ysQ2.LJFF = C2315281FdD.LJII(c1878590ysQ2.LIZ);
                }

                @Override // X.InterfaceC1878610ysS
                public final Pair<Boolean, C1878650ysW> LJ(C1878650ysW mediaInfo) {
                    String absolutePath;
                    File file;
                    Intrinsics.checkNotNullParameter(mediaInfo, "mediaInfo");
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    String str = mediaInfo.LIZ;
                    C1776250wDM c1776250wDM = C1776250wDM.LIZIZ;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("frameVideo sourcePath ");
                    sb.append(str);
                    ToolsLogUtil.d(c1776250wDM, StringBuilderCache.release(sb));
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(this.LIZIZ.LIZIZ);
                    sb2.append('/');
                    String strRelease = StringBuilderCache.release(sb2);
                    Pair<Float, Float> pairLIZ = C1878660ysX.LIZ(mediaInfo.LIZIZ, mediaInfo.LIZJ);
                    float fFloatValue = pairLIZ.getFirst().floatValue();
                    float fFloatValue2 = pairLIZ.getSecond().floatValue();
                    int i = (int) fFloatValue;
                    mediaInfo.LIZIZ = i;
                    int i2 = (int) fFloatValue2;
                    mediaInfo.LIZJ = i2;
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("frameVideo after mediaInfo ");
                    sb3.append(mediaInfo);
                    ToolsLogUtil.d(c1776250wDM, StringBuilderCache.release(sb3));
                    boolean z = true;
                    if (VEUtils.saveVideoFrames(str, new int[]{AiTextStickerConfigureExperiment.LIZ().LIZJ()}, i, i2, false, strRelease, "ai_text_video", 1, AiTextStickerConfigureExperiment.LIZ().LJ()) != 0) {
                        z = false;
                    }
                    C1878590ysQ c1878590ysQ = this.LIZIZ;
                    File[] fileArrListFiles = new File(strRelease).listFiles();
                    String str2 = "";
                    if (fileArrListFiles == null || (file = fileArrListFiles[0]) == null || (absolutePath = file.getAbsolutePath()) == null) {
                        absolutePath = "";
                    }
                    c1878590ysQ.LIZJ = absolutePath;
                    if (!z) {
                        this.LIZIZ.LJIIJJI = -1002;
                    }
                    this.LIZIZ.LJIIIIZZ = System.currentTimeMillis() - jCurrentTimeMillis;
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("frameVideo framePath ");
                    sb4.append(this.LIZIZ.LIZJ);
                    ToolsLogUtil.d(c1776250wDM, StringBuilderCache.release(sb4));
                    String str3 = this.LIZIZ.LIZJ;
                    if (str3 != null) {
                        str2 = str3;
                    }
                    return new Pair<>(Boolean.valueOf(z), new C1878650ysW(str2, mediaInfo.LIZIZ, mediaInfo.LIZJ));
                }

                {
                    Intrinsics.checkNotNullParameter(contextLIZIZ, "context");
                    Intrinsics.checkNotNullParameter(mediaModel, "mModel");
                    this.LIZ = mediaModel;
                    this.LIZIZ = C1878620ysT.LIZ(contextLIZIZ, !mediaModel.isVideoType());
                }
            };
        } else {
            final Context contextLIZIZ2 = C765500Tth.LIZIZ();
            final MediaModel mediaModel2 = this.LIZ;
            interfaceC1878610ysS = new InterfaceC1878610ysS(contextLIZIZ2, mediaModel2) { // from class: X.0ysV
                public final MediaModel LIZ;
                public final C1878590ysQ LIZIZ;

                @Override // X.InterfaceC1878610ysS
                public final boolean LIZLLL() {
                    return false;
                }

                @Override // X.InterfaceC1878610ysS
                public final C1878590ysQ LIZJ() {
                    return this.LIZIZ;
                }

                @Override // X.InterfaceC1878610ysS
                public final Pair<Boolean, C1878650ysW> LJ(C1878650ysW mediaInfo) {
                    Intrinsics.checkNotNullParameter(mediaInfo, "mediaInfo");
                    return new Pair<>(Boolean.FALSE, new C1878650ysW("", 0, 0));
                }

                @Override // X.InterfaceC1878610ysS
                public final C1878650ysW LIZIZ(MediaModel model) {
                    Intrinsics.checkNotNullParameter(model, "model");
                    String fileLocalUriPath = this.LIZ.getFileLocalUriPath();
                    Intrinsics.checkNotNullExpressionValue(fileLocalUriPath, "getFileLocalUriPath(...)");
                    return new C1878650ysW(fileLocalUriPath, Math.max(this.LIZ.getWidth(), 1080), Math.max(this.LIZ.getHeight(), 1920));
                }

                @Override // X.InterfaceC1878610ysS
                public final void LIZ(C1878650ysW mediaInfo) {
                    Intrinsics.checkNotNullParameter(mediaInfo, "mediaInfo");
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    Pair<Float, Float> pairLIZ = C1878660ysX.LIZ(mediaInfo.LIZIZ, mediaInfo.LIZJ);
                    float fFloatValue = pairLIZ.getFirst().floatValue();
                    float fFloatValue2 = pairLIZ.getSecond().floatValue();
                    C1878590ysQ c1878590ysQ = this.LIZIZ;
                    int i = (int) fFloatValue;
                    c1878590ysQ.LJI = i;
                    int i2 = (int) fFloatValue2;
                    c1878590ysQ.LJII = i2;
                    VEUtils.resizeImage(mediaInfo.LIZ, c1878590ysQ.LIZ, i, i2, VEUtils.ImgType.Img_jpeg, AiTextStickerConfigureExperiment.LIZ().LJ(), true);
                    this.LIZIZ.LJIIIZ = System.currentTimeMillis() - jCurrentTimeMillis;
                    this.LIZIZ.LJ = C2315281FdD.LJII(mediaInfo.LIZ);
                    C1878590ysQ c1878590ysQ2 = this.LIZIZ;
                    c1878590ysQ2.LJFF = C2315281FdD.LJII(c1878590ysQ2.LIZ);
                }

                {
                    Intrinsics.checkNotNullParameter(contextLIZIZ2, "context");
                    Intrinsics.checkNotNullParameter(mediaModel2, "mModel");
                    this.LIZ = mediaModel2;
                    this.LIZIZ = C1878620ysT.LIZ(contextLIZIZ2, !mediaModel2.isVideoType());
                }
            };
        }
        this.LIZIZ = interfaceC1878610ysS.LIZJ();
        C1878650ysW c1878650ysWLIZIZ = interfaceC1878610ysS.LIZIZ(this.LIZ);
        C1776250wDM c1776250wDM = C1776250wDM.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("handle originMediaInfo ");
        sb.append(c1878650ysWLIZIZ);
        ToolsLogUtil.d(c1776250wDM, StringBuilderCache.release(sb));
        boolean z = true;
        if (interfaceC1878610ysS.LIZLLL()) {
            Pair<Boolean, C1878650ysW> pairLJ = interfaceC1878610ysS.LJ(c1878650ysWLIZIZ);
            if (pairLJ.getFirst().booleanValue()) {
                interfaceC1878610ysS.LIZ(pairLJ.getSecond());
            } else {
                z = false;
            }
        } else {
            interfaceC1878610ysS.LIZ(c1878650ysWLIZIZ);
        }
        return new Pair<>(interfaceC1878610ysS.LIZJ(), Boolean.valueOf(z));
    }

    public static void LIZLLL(final C1878590ysQ c1878590ysQ, final Function1 function1) {
        boolean z;
        final long jCurrentTimeMillis = System.currentTimeMillis();
        String str = c1878590ysQ.LIZ;
        if (str != null && str.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            c1878590ysQ.LJIIJ = System.currentTimeMillis() - jCurrentTimeMillis;
            AiTextStickerResult aiTextStickerResult = new AiTextStickerResult();
            aiTextStickerResult.setRetCode(-1000);
            aiTextStickerResult.LIZJ = "路径为空";
            function1.invoke(aiTextStickerResult);
            return;
        }
        String str2 = c1878590ysQ.LIZ;
        if (str2 == null) {
            str2 = "";
        }
        if (!new File(str2).exists()) {
            c1878590ysQ.LJIIJ = System.currentTimeMillis() - jCurrentTimeMillis;
            AiTextStickerResult aiTextStickerResult2 = new AiTextStickerResult();
            aiTextStickerResult2.setRetCode(-1001);
            aiTextStickerResult2.LIZJ = "文件不存在";
            function1.invoke(aiTextStickerResult2);
            return;
        }
        IMProxy.get().getShootPublishShare().requestImageAiText(c1878590ysQ.LIZ, new InterfaceC1736890vBs() { // from class: X.0ysR
            @Override // X.InterfaceC1736890vBs
            public final void LIZ(AiTextStickerResult results) {
                Intrinsics.checkNotNullParameter(results, "results");
                c1878590ysQ.LJIIJ = System.currentTimeMillis() - jCurrentTimeMillis;
                function1.invoke(results);
            }
        });
    }

    public final void LIZJ(Function2<? super Boolean, ? super String, Unit> function2, AiTextStickerResult aiTextStickerResult) {
        String str;
        C1878590ysQ c1878590ysQ = this.LIZIZ;
        if (c1878590ysQ != null) {
            c1878590ysQ.LJIIJJI = aiTextStickerResult.LIZ;
        }
        String strSubstring = aiTextStickerResult.LIZLLL;
        if (strSubstring == null) {
            strSubstring = "";
        }
        boolean z = false;
        if (strSubstring.length() > AiTextStickerConfigureExperiment.LIZ().LJFF()) {
            strSubstring = strSubstring.substring(0, AiTextStickerConfigureExperiment.LIZ().LJFF());
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        }
        if (aiTextStickerResult.LIZ == 0) {
            z = true;
        }
        function2.invoke(Boolean.valueOf(z), strSubstring);
        C1878590ysQ c1878590ysQ2 = this.LIZIZ;
        if (c1878590ysQ2 != null && (str = c1878590ysQ2.LIZIZ) != null) {
            C2315281FdD.LJ(str);
        }
        try {
            C1776250wDM c1776250wDM = C1776250wDM.LIZIZ;
            ToolsLogUtil.d(c1776250wDM, " aiTraceInfo " + this.LIZIZ);
            ToolsLogUtil.d(c1776250wDM, " configInfo " + AiTextStickerConfigureExperiment.LIZ());
            if (this.LIZIZ != null) {
                CreativeMonitorExperiment.LJII("im_ai_text_sticker_trace", new ALambdaS921S0100000_37(this, 523));
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.st.tex8.ait.ait1", "maitesti", "java/lang/Exception", ProfileManager.VERSION);
            ToolsLogUtil.d(C1776250wDM.LIZIZ, "mobAiTextSticker error " + e);
        }
    }

    public final void LIZ(MediaModel model, Function0<Unit> onStart, Function2<? super Boolean, ? super String, Unit> onEnd) {
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(onStart, "onStart");
        Intrinsics.checkNotNullParameter(onEnd, "onEnd");
        this.LIZ = model;
        onStart.invoke();
        this.LIZJ = Observable.create(new ObservableOnSubscribe() { // from class: com.ss.android.ugc.aweme.sticker.text2.aitext.AiTextStickerTask$doAiTextTask$1
            @Override // io.reactivex.ObservableOnSubscribe
            public final void subscribe(ObservableEmitter<AiTextStickerResult> it) {
                Intrinsics.checkNotNullParameter(it, "it");
                try {
                    Pair<C1878590ysQ, Boolean> pairLIZIZ = this.LIZ.LIZIZ();
                    AiTextStickerTask aiTextStickerTask = this.LIZ;
                    C1776250wDM c1776250wDM = C1776250wDM.LIZIZ;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("handle ret ");
                    sb.append(pairLIZIZ.getSecond().booleanValue());
                    ToolsLogUtil.d(c1776250wDM, StringBuilderCache.release(sb));
                    if (pairLIZIZ.getSecond().booleanValue()) {
                        C1878590ysQ first = pairLIZIZ.getFirst();
                        ALambdaS921S0100000_37 aLambdaS921S0100000_37 = new ALambdaS921S0100000_37(it, (ObservableEmitter<AiTextStickerResult>) 522);
                        aiTextStickerTask.getClass();
                        AiTextStickerTask.LIZLLL(first, aLambdaS921S0100000_37);
                        return;
                    }
                    ToolsLogUtil.d(c1776250wDM, "handle fail ");
                    AiTextStickerResult aiTextStickerResult = new AiTextStickerResult();
                    aiTextStickerResult.setRetCode(-1002);
                    aiTextStickerResult.LIZJ = "压缩失败";
                    it.onNext(aiTextStickerResult);
                    it.onComplete();
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.st.tex8.ait.AiTextStickerTask$doAiTextTask$1", "sub1", "java/lang/Exception", ProfileManager.VERSION);
                    C1776250wDM c1776250wDM2 = C1776250wDM.LIZIZ;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("Exception happened, ");
                    sb2.append(e);
                    ToolsLogUtil.d(c1776250wDM2, StringBuilderCache.release(sb2));
                    it.onError(e);
                    it.onComplete();
                }
            }
        }).timeout(AiTextStickerConfigureExperiment.LIZ().LIZLLL(), TimeUnit.SECONDS).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS124S0100000_37((Function1) new ALambdaS510S0200000_37(this, (AiTextStickerTask) onEnd, (Function2<? super Boolean, ? super String, Unit>) 77), 43), new AConsumerS124S0100000_37((Function1) new ALambdaS510S0200000_37(this, (AiTextStickerTask) onEnd, (Function2<? super Boolean, ? super String, Unit>) 78), 43));
    }
}
