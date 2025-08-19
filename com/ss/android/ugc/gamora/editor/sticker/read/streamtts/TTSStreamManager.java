package com.ss.android.ugc.gamora.editor.sticker.read.streamtts;

import X.C2308251FGq;
import X.C2308271FGs;
import X.InterfaceC1101350eeo;
import X.InterfaceC2308291FGu;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.log.ToolsLogBusiness;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import java.util.NoSuchElementException;
import java.util.concurrent.ConcurrentLinkedQueue;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;

/* loaded from: classes47.dex */
public final class TTSStreamManager {
    public InterfaceC1101350eeo LJ;
    public final C2308271FGs LIZ = new C2308271FGs();
    public final int LIZIZ = 1;
    public final CoroutineScope LIZJ = CoroutineScopeKt.MainScope();
    public final ConcurrentLinkedQueue<C2308251FGq> LIZLLL = new ConcurrentLinkedQueue<>();
    public final Lazy LJFF = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(1014));
    public final TTSStreamManager$listener$1 LJI = new InterfaceC2308291FGu() { // from class: com.ss.android.ugc.gamora.editor.sticker.read.streamtts.TTSStreamManager$listener$1
        @Override // X.InterfaceC2308291FGu
        public final void onDestroy() {
            this.LIZ.LJ = null;
        }

        @Override // X.InterfaceC2308291FGu
        public final void LIZIZ() {
            BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getMain()), null, null, new TTSStreamManager$listener$1$onFirstAudio$1(this.LIZ, null), 3, null);
        }

        @Override // X.InterfaceC2308291FGu
        public final void LIZJ() {
            BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getMain()), null, null, new TTSStreamManager$listener$1$onStarted$1(this.LIZ, null), 3, null);
        }

        @Override // X.InterfaceC2308291FGu
        public final void LIZLLL(String result) {
            Intrinsics.checkNotNullParameter(result, "result");
            BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getMain()), null, null, new TTSStreamManager$listener$1$onGetResulted$1(this.LIZ, result, null), 3, null);
        }

        @Override // X.InterfaceC2308291FGu
        public final void LIZ(String filePath, String str) {
            Intrinsics.checkNotNullParameter(filePath, "filePath");
            BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getMain()), null, null, new TTSStreamManager$listener$1$onFinished$1(this.LIZ, filePath, str, null), 3, null);
        }

        @Override // X.InterfaceC2308291FGu
        public final void LJLL(int i, String statusText, String taskId) {
            Intrinsics.checkNotNullParameter(statusText, "statusText");
            Intrinsics.checkNotNullParameter(taskId, "taskId");
            BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getMain()), null, null, new TTSStreamManager$listener$1$onFailed$1(this.LIZ, i, statusText, taskId, null), 3, null);
        }
    };

    public final void LIZ() {
        if (!this.LIZLLL.isEmpty()) {
            try {
                C2308251FGq c2308251FGqRemove = this.LIZLLL.remove();
                if (c2308251FGqRemove == null) {
                    return;
                }
                BuildersKt__Builders_commonKt.launch$default((CoroutineScope) this.LJFF.getValue(), null, null, new TTSStreamManager$next$1$1(this, c2308251FGqRemove, null), 3, null);
            } catch (NoSuchElementException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.ga.ed.st.rea4.str26.tts4", "nex", "java/util/NoSuchElementException", ProfileManager.VERSION);
                ToolsLogBusiness.StreamTTS streamTTS = ToolsLogBusiness.StreamTTS.INSTANCE;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                ToolsLogUtil.e(streamTTS, Unit.INSTANCE.toString());
            }
        }
    }
}
