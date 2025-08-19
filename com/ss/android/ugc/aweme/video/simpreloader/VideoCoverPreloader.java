package com.ss.android.ugc.aweme.video.simpreloader;

import X.C1654430t2s;
import X.C19924312qk;
import X.C19924512qm;
import X.C546480LOp;
import X.ExecutorC19894712ly;
import X.HandlerC19924412ql;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.video.preload.experiment.VideoCoverPreloadExp;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.playerkit.utils.ThreadUtil;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Executor;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

/* loaded from: classes36.dex */
public final class VideoCoverPreloader {
    public static final C546480LOp LJI = new Object() { // from class: X.0LOp
    };
    public static final Lazy<VideoCoverPreloader> LJII = LazyKt__LazyJVMKt.lazy((VideoCoverPreloader$Companion$videoCoverPreloader$2) new Function0<VideoCoverPreloader>() { // from class: com.ss.android.ugc.aweme.video.simpreloader.VideoCoverPreloader$Companion$videoCoverPreloader$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ VideoCoverPreloader invoke() {
            return new VideoCoverPreloader();
        }
    });
    public static final C1654430t2s LJIIIIZZ;
    public boolean LIZLLL;
    public final HandlerC19924412ql LJFF;
    public final ArrayList<C19924312qk> LIZ = new ArrayList<>();
    public String LIZIZ = "";
    public String LIZJ = "";
    public final ExecutorC19894712ly LJ = new Executor() { // from class: X.12ly
        @Override // java.util.concurrent.Executor
        public final void execute(Runnable runnable) {
            HandlerC19924412ql handlerC19924412ql = this.a.LJFF;
            if (handlerC19924412ql != null) {
                handlerC19924412ql.post(runnable);
            }
        }
    };

    public static final VideoCoverPreloader LIZJ() {
        LJI.getClass();
        return LJII.getValue();
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.0LOp] */
    static {
        VideoCoverPreloadExp.LIZ.getClass();
        LJIIIIZZ = (C1654430t2s) VideoCoverPreloadExp.LIZJ.getValue();
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [X.12ly] */
    public VideoCoverPreloader() {
        if (LJIIIIZZ.LIZ()) {
            final Looper looper = ThreadUtil.getHandlerThread("VideoCoverPreloader").getLooper();
            TransmitHandler transmitHandler = new TransmitHandler(looper) { // from class: X.12ql
                @Override // android.os.Handler
                public final void handleMessage(Message message) {
                    try {
                        StackCarrier.replay(message);
                        LJI(message);
                    } finally {
                        StackCarrier.restore();
                    }
                }

                /* JADX WARN: Removed duplicated region for block: B:16:0x005f  */
                /* JADX WARN: Removed duplicated region for block: B:34:0x00ee  */
                /* JADX WARN: Removed duplicated region for block: B:38:0x00fe A[LOOP:1: B:36:0x00f8->B:38:0x00fe, LOOP_END] */
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final void LJI(android.os.Message r10) {
                    /*
                        Method dump skipped, instructions count: 672
                        To view this dump add '--comments-level debug' option
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.HandlerC19924412ql.LJI(android.os.Message):void");
                }
            };
            QmiHandler.setName2(transmitHandler, "VideoCoverPreloader_<init>");
            this.LJFF = (HandlerC19924412ql) transmitHandler;
        }
    }

    public final int LIZIZ(String str) {
        int size = this.LIZ.size();
        for (int i = 0; i < size; i++) {
            if (TextUtils.equals(str, this.LIZ.get(i).LIZ)) {
                return i;
            }
        }
        return -1;
    }

    public final void LIZLLL(String str) {
        HandlerC19924412ql handlerC19924412ql;
        Message messageObtainMessage;
        if (LJIIIIZZ.LIZ() && str != null && str.length() != 0 && (handlerC19924412ql = this.LJFF) != null && (messageObtainMessage = handlerC19924412ql.obtainMessage(6, str)) != null) {
            messageObtainMessage.sendToTarget();
        }
    }

    public final void LIZ(String str, List list, boolean z) {
        HandlerC19924412ql handlerC19924412ql;
        Message messageObtainMessage;
        if (LJIIIIZZ.LIZ() && list != null && str != null && str.length() != 0) {
            try {
                ArrayList arrayList = new ArrayList(list);
                if (!arrayList.isEmpty() && (handlerC19924412ql = this.LJFF) != null && (messageObtainMessage = handlerC19924412ql.obtainMessage(1, new C19924512qm(arrayList, z, str))) != null) {
                    messageObtainMessage.sendToTarget();
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.vi.sim21.vid163", "amed1", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
    }
}
