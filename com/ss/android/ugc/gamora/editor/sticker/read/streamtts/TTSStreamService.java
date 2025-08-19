package com.ss.android.ugc.gamora.editor.sticker.read.streamtts;

import X.C1882640yyx;
import X.C2268221DjV;
import X.C2308251FGq;
import X.C2308271FGs;
import X.InterfaceC1101350eeo;
import X.InterfaceC1882660yyz;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.util.BtmExtKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.log.ToolsLogBusiness;
import com.ss.android.ugc.aweme.services.audio.IAudioParams;
import com.ss.android.ugc.aweme.services.audio.IAudioService;
import com.ss.android.ugc.aweme.services.audio.IAudioServiceFactory;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import java.io.File;
import java.util.concurrent.ConcurrentLinkedQueue;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.AFLambdaS348S0000000_50;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes47.dex */
public final class TTSStreamService implements InterfaceC1882660yyz, IAudioServiceFactory<IAudioParams> {
    public static final Lazy<TTSStreamService> LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS348S0000000_50.get$arr$(690));
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS348S0000000_50.get$arr$(691));

    @Override // com.ss.android.ugc.aweme.services.audio.IAudioServiceFactory
    public final IAudioService getAudioService(IAudioParams iAudioParams) {
        return this;
    }

    @Override // X.InterfaceC1882660yyz
    public final void LJII() {
        TTSStreamManager tTSStreamManager = (TTSStreamManager) this.LIZ.getValue();
        tTSStreamManager.getClass();
        ToolsLogUtil.d(ToolsLogBusiness.StreamTTS.INSTANCE, "streamtts stopReading");
        InterfaceC1101350eeo interfaceC1101350eeo = tTSStreamManager.LJ;
        if (interfaceC1101350eeo != null) {
            interfaceC1101350eeo.onCancel(tTSStreamManager.LIZIZ);
        }
        tTSStreamManager.LIZLLL.clear();
        tTSStreamManager.LIZLLL.add(new C2308251FGq(2));
        tTSStreamManager.LIZ();
    }

    @Override // X.InterfaceC1882660yyz
    public final void destroy() {
        TTSStreamManager tTSStreamManager = (TTSStreamManager) this.LIZ.getValue();
        tTSStreamManager.getClass();
        ToolsLogUtil.d(ToolsLogBusiness.StreamTTS.INSTANCE, "destroySDK");
        tTSStreamManager.LIZLLL.add(new C2308251FGq(3));
        tTSStreamManager.LIZ();
    }

    @Override // X.InterfaceC1882660yyz
    public final int LJFF(String audioFilePathDir, C1882640yyx callback) {
        Intrinsics.checkNotNullParameter(audioFilePathDir, "audioFilePathDir");
        Intrinsics.checkNotNullParameter(callback, "callback");
        TTSStreamManager tTSStreamManager = (TTSStreamManager) this.LIZ.getValue();
        tTSStreamManager.getClass();
        ToolsLogBusiness.StreamTTS streamTTS = ToolsLogBusiness.StreamTTS.INSTANCE;
        ToolsLogUtil.d(streamTTS, "createSDKHandler");
        ToolsLogUtil.d(streamTTS, "taskQueue.clear");
        tTSStreamManager.LIZLLL.clear();
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(BtmExtKt.toJSONObject(MapsKt__MapsKt.mapOf(TuplesKt.to("passport-auth", "session"), TuplesKt.to("sdk-version", C2268221DjV.LIZ().getAccountService().getSDKVersion()), TuplesKt.to("x-tt-token", C2268221DjV.LIZ().getAccountService().getXTTToken()))));
        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
        File file = new File(audioFilePathDir);
        if (!file.exists()) {
            return -4;
        }
        String absolutePath = file.getAbsolutePath();
        if (absolutePath == null) {
            absolutePath = "";
        }
        File file2 = new File(absolutePath);
        if (!file2.exists() || !file2.isDirectory()) {
            file2.mkdirs();
        }
        tTSStreamManager.LJ = callback;
        C2308271FGs c2308271FGs = tTSStreamManager.LIZ;
        TTSStreamManager$listener$1 callback2 = tTSStreamManager.LJI;
        c2308271FGs.getClass();
        Intrinsics.checkNotNullParameter(callback2, "callback");
        c2308271FGs.LIZJ = callback2;
        ConcurrentLinkedQueue<C2308251FGq> concurrentLinkedQueue = tTSStreamManager.LIZLLL;
        C2308251FGq c2308251FGq = new C2308251FGq(0);
        c2308251FGq.LIZIZ = strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
        c2308251FGq.LIZJ = absolutePath;
        concurrentLinkedQueue.add(c2308251FGq);
        tTSStreamManager.LIZ();
        return 0;
    }

    @Override // X.InterfaceC1882660yyz
    public final void LJIIJJI(String text, String speakerId, String enterFrom, boolean z) {
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(speakerId, "speakerId");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        TTSStreamManager tTSStreamManager = (TTSStreamManager) this.LIZ.getValue();
        tTSStreamManager.getClass();
        ToolsLogBusiness.StreamTTS streamTTS = ToolsLogBusiness.StreamTTS.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("startReading-->speakerId:");
        sb.append(speakerId);
        ToolsLogUtil.d(streamTTS, StringBuilderCache.release(sb));
        ConcurrentLinkedQueue<C2308251FGq> concurrentLinkedQueue = tTSStreamManager.LIZLLL;
        C2308251FGq c2308251FGq = new C2308251FGq(1);
        c2308251FGq.LJFF = 1.0f;
        c2308251FGq.LJ = 24000;
        c2308251FGq.LJI = text;
        c2308251FGq.LJII = speakerId;
        c2308251FGq.LJIIIZ = z;
        concurrentLinkedQueue.add(c2308251FGq);
        tTSStreamManager.LIZ();
    }
}
