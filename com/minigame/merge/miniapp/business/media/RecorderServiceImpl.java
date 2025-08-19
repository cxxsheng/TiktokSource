package com.minigame.merge.miniapp.business.media;

import X.AsyncTaskC1783620wPF;
import X.C0JTV;
import X.C1783630wPG;
import X.C1783640wPH;
import X.C1783680wPL;
import X.InterfaceC1783610wPE;
import android.text.TextUtils;
import com.bytedance.bdp.appbase.auth.contextservice.entity.MiniGamePermissions;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.minigame.merge.appbase.service.protocol.media.RecorderService;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.delegate.hook.AsyncTaskHook;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public final class RecorderServiceImpl extends RecorderService {
    public final String a;
    public final C1783630wPG b;

    @Override // com.bytedance.bdp.appbase.context.service.ContextService
    public void onDestroy() {
    }

    @Override // com.bytedance.minigame.merge.appbase.service.protocol.media.RecorderService
    public void registerRecorderCallback(final RecorderService.Callback callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.b.LJII = new InterfaceC1783610wPE() { // from class: X.0wPO
            @Override // X.InterfaceC1783610wPE
            public final void onFrameRecorded(byte[] bArr, boolean z) {
                callback.onFrameRecorded(bArr, z);
            }

            @Override // X.InterfaceC1783610wPE
            public final void onRecorderStateChange(String str, String str2) {
                RecorderService.Callback callback2 = callback;
                if (str2 == null) {
                    str2 = "";
                }
                callback2.onRecorderStateChange(str, str2);
            }
        };
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RecorderServiceImpl(BdpAppContext context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = "RecorderServiceImpl";
        this.b = new C1783630wPG(context);
    }

    @Override // com.bytedance.minigame.merge.appbase.service.protocol.media.RecorderService
    public void operateRecorder(int i, Object... args) {
        Intrinsics.checkNotNullParameter(args, "args");
        RecorderService.Companion companion = RecorderService.Companion;
        if (i == companion.getCOMMAND_START()) {
            Object obj = args[0];
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.Int");
            long jIntValue = ((Integer) obj).intValue();
            Object obj2 = args[1];
            Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type kotlin.Int");
            int iIntValue = ((Integer) obj2).intValue();
            Object obj3 = args[2];
            Intrinsics.checkNotNull(obj3, "null cannot be cast to non-null type kotlin.Int");
            int iIntValue2 = ((Integer) obj3).intValue();
            Object obj4 = args[3];
            Intrinsics.checkNotNull(obj4, "null cannot be cast to non-null type kotlin.Int");
            short sIntValue = (short) ((Integer) obj4).intValue();
            String str = (String) args[4];
            Object obj5 = args[5];
            Intrinsics.checkNotNull(obj5, "null cannot be cast to non-null type kotlin.Int");
            C1783680wPL c1783680wPL = new C1783680wPL(jIntValue, iIntValue, iIntValue2, sIntValue, str, ((Integer) obj5).intValue());
            C1783630wPG c1783630wPG = this.b;
            synchronized (c1783630wPG) {
                if (!c1783630wPG.LIZJ().LIZIZ) {
                    c1783630wPG.LJ("app in background");
                    return;
                }
                c1783630wPG.LIZIZ(c1783680wPL);
                c1783680wPL.LJ = "wav";
                if (!TextUtils.equals("wav", "wav")) {
                    c1783630wPG.LJ("format is error");
                    return;
                }
                if (c1783630wPG.LIZIZ) {
                    c1783630wPG.LJ("start error record is running");
                    return;
                }
                c1783630wPG.LJI();
                c1783630wPG.LJIIIIZZ = c1783680wPL;
                if (c1783630wPG.LIZJ == null) {
                    c1783630wPG.LIZLLL(c1783680wPL);
                }
                c1783630wPG.LIZIZ = true;
                AsyncTaskHook.execute(new AsyncTaskC1783620wPF(c1783630wPG), new Void[0]);
                InterfaceC1783610wPE interfaceC1783610wPE = c1783630wPG.LJII;
                if (interfaceC1783610wPE != null) {
                    interfaceC1783610wPE.onRecorderStateChange("start", null);
                }
                final C1783640wPH c1783640wPH = c1783630wPG.LJIIIZ;
                final long j = c1783680wPL.LIZ;
                c1783640wPH.LIZLLL.post(new Runnable() { // from class: X.0wPK
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        C1783640wPH c1783640wPH2 = c1783640wPH;
                        long j2 = j;
                        c1783640wPH2.getClass();
                        c1783640wPH2.LIZIZ = new CountDownTimerC1783650wPI(c1783640wPH2, j2);
                        CountDownTimerC1783650wPI countDownTimerC1783650wPI = c1783640wPH.LIZIZ;
                        if (countDownTimerC1783650wPI != null) {
                            CallbackContextCarrier.captureAndSet(countDownTimerC1783650wPI);
                            countDownTimerC1783650wPI.start();
                        }
                    }
                });
                c1783630wPG.LJIIL.notifyStateStart(MiniGamePermissions.RECORD_AUDIO.getPermissionId());
                return;
            }
        }
        if (i == companion.getCOMMAND_PAUSE()) {
            this.b.LJFF();
            return;
        }
        if (i == companion.getCOMMAND_RESUME()) {
            this.b.LJII();
        } else if (i == companion.getCOMMAND_STOP()) {
            this.b.LJIIIIZZ();
        } else {
            C0JTV.LIZJ(this.a, "Unknown operate recorder command: ", Integer.valueOf(i), " with args: ", args);
        }
    }
}
