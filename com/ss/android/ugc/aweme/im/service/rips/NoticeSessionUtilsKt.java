package com.ss.android.ugc.aweme.im.service.rips;

import X.C503650JiK;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import com.GlobalProxyLancet;
import com.bytedance.im.core.utils.IHandle;
import com.bytedance.im.core.utils.IImHandler;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.im.IMInternalProxy;
import com.ss.android.ugc.aweme.im.service.rips.NoticeSessionUtilsKt;
import com.ss.android.ugc.aweme.im.service.service.IImUtilService;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.im.thread.ImHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.convergence.handler.HandlerHub;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import kotlin.Deprecated;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* loaded from: classes31.dex */
public final class NoticeSessionUtilsKt {
    public static final Set<Integer> LIZ = new LinkedHashSet();
    public static final HandlerThread LIZIZ;
    public static final IImHandler LIZJ;
    public static final TransmitHandler LIZLLL;
    public static final IImHandler LJ;
    public static final Map<Integer, Long> LJFF;
    public static volatile boolean LJI;
    public static String LJII;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v8, types: [X.0JiL] */
    static {
        HandlerThread handlerThreadObtainReuseHandlerThreadForASM = HandlerHub.obtainReuseHandlerThreadForASM("rips-session-list", 1);
        ThreadMethodProxy.start(handlerThreadObtainReuseHandlerThreadForASM);
        LIZIZ = handlerThreadObtainReuseHandlerThreadForASM;
        IImUtilService utilService = IMInternalProxy.get().getUtilService();
        Looper looper = handlerThreadObtainReuseHandlerThreadForASM.getLooper();
        Intrinsics.checkNotNullExpressionValue(looper, "getLooper(...)");
        ImHandler imHandlerLJIIIZ = utilService.LJIIIZ(looper);
        Intrinsics.checkNotNull(imHandlerLJIIIZ);
        LIZJ = imHandlerLJIIIZ;
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "NoticeSessionUtilsKt_<clinit>_mainHandler");
        LIZLLL = transmitHandler;
        IImUtilService utilService2 = IMInternalProxy.get().getUtilService();
        Looper looper2 = handlerThreadObtainReuseHandlerThreadForASM.getLooper();
        Intrinsics.checkNotNullExpressionValue(looper2, "getLooper(...)");
        ImHandler imHandlerLJI = utilService2.LJI(looper2, new IHandle() { // from class: X.0JiL
            @Override // com.bytedance.im.core.utils.IHandle
            public final void handleMsg(Message message) {
                if (message != null) {
                    int i = message.what;
                    Object obj = message.obj;
                    if (obj instanceof C503650JiK) {
                        C503650JiK c503650JiK = (C503650JiK) obj;
                        NoticeSessionUtilsKt.LJFF(i, c503650JiK.LIZIZ, c503650JiK.LIZ, c503650JiK.LIZJ);
                        return;
                    }
                    NoticeSessionUtilsKt.LJFF.remove(Integer.valueOf(i));
                }
            }
        });
        Intrinsics.checkNotNull(imHandlerLJI);
        LJ = imHandlerLJI;
        LJFF = new LinkedHashMap();
    }

    public static final void LJI(String from) {
        Intrinsics.checkNotNullParameter(from, "from");
        if (StringsKt__StringsJVMKt.startsWith$default(from, "MessageFragment3", false, 2, null)) {
            LJII = from;
        }
        IMLog2.LJIIJ(IMModuleTag.SESSION_LIST, "_startWork", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("from", from)));
        LJI = true;
    }

    public static final void LJ(long j, final Function0 block) {
        Intrinsics.checkNotNullParameter(block, "block");
        LIZLLL.postDelayed(new Runnable() { // from class: X.0Jb7
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                block.invoke();
            }
        }, j);
    }

    public static final <T> void runOnMain(T t2, final Function0<Unit> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        LIZLLL.post(new Runnable() { // from class: X.0Jb6
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                block.invoke();
            }
        });
    }

    @Deprecated(message = "使用IMLog2打印日志")
    public static final void LIZLLL(String tag, String txt) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(txt, "txt");
        IMModuleTag iMModuleTag = IMModuleTag.RIPS;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(tag);
        sb.append(' ');
        sb.append(txt);
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
    }

    public static final void LIZJ(final String taskName, final Function0 block, boolean z) {
        Intrinsics.checkNotNullParameter(taskName, "taskName");
        Intrinsics.checkNotNullParameter(block, "block");
        if (!LJI) {
            LIZLLL("ripsSession/error", "doAsync not in active");
        }
        if (!z) {
            block.invoke();
        } else if (Intrinsics.areEqual(Looper.myLooper(), LIZIZ.getLooper())) {
            IMInternalProxy.get().getMonitorService().LIZ(taskName, block);
        } else {
            LIZJ.post(new Runnable() { // from class: X.0yZ7
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    IMInternalProxy.get().getMonitorService().LIZ(taskName, block);
                }
            });
        }
    }

    public static final void LJFF(int i, long j, String str, Function0 function0) {
        LJFF.put(Integer.valueOf(i), Long.valueOf(System.currentTimeMillis()));
        IMInternalProxy.get().getMonitorService().LIZ(str, function0);
        IImHandler iImHandler = LJ;
        Message messageObtainMessage = iImHandler.obtainMessage(i);
        messageObtainMessage.obj = null;
        iImHandler.sendMessageDelayed(messageObtainMessage, j);
    }

    public static final <T> void LIZ(T t2, String taskName, long j, Function0<Unit> block) {
        int iHashCode;
        long jLongValue;
        Intrinsics.checkNotNullParameter(taskName, "taskName");
        Intrinsics.checkNotNullParameter(block, "block");
        if (Intrinsics.areEqual(Looper.myLooper(), LIZIZ.getLooper())) {
            if (t2 != null) {
                iHashCode = t2.hashCode();
            } else {
                iHashCode = 0;
            }
            int iHashCode2 = iHashCode + taskName.hashCode();
            Long l = (Long) ((LinkedHashMap) LJFF).get(Integer.valueOf(iHashCode2));
            if (l != null) {
                jLongValue = l.longValue();
            } else {
                jLongValue = 0;
            }
            long jCurrentTimeMillis = System.currentTimeMillis() - jLongValue;
            IImHandler iImHandler = LJ;
            iImHandler.removeMessages(iHashCode2);
            if (jCurrentTimeMillis >= j) {
                LJFF(iHashCode2, j, taskName, block);
                return;
            }
            Message messageObtainMessage = iImHandler.obtainMessage(iHashCode2);
            messageObtainMessage.obj = new C503650JiK(taskName, j, block);
            iImHandler.sendMessageDelayed(messageObtainMessage, j - jCurrentTimeMillis);
            return;
        }
        throw new RuntimeException("use delay func in wrong thread");
    }

    public static final <T> void LIZIZ(T t2, final String taskName, long j, final Function0<Unit> block) {
        int iHashCode;
        Intrinsics.checkNotNullParameter(taskName, "taskName");
        Intrinsics.checkNotNullParameter(block, "block");
        if (Intrinsics.areEqual(Looper.myLooper(), LIZIZ.getLooper())) {
            if (t2 != null) {
                iHashCode = t2.hashCode();
            } else {
                iHashCode = 0;
            }
            final int iHashCode2 = iHashCode + taskName.hashCode();
            Set<Integer> set = LIZ;
            if (set.contains(Integer.valueOf(iHashCode2))) {
                return;
            }
            set.add(Integer.valueOf(iHashCode2));
            LIZJ.postDelayed(new Runnable() { // from class: X.0yZ6
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    IMInternalProxy.get().getMonitorService().LIZ(taskName, block);
                    NoticeSessionUtilsKt.LIZ.remove(Integer.valueOf(iHashCode2));
                }
            }, j);
            return;
        }
        throw new RuntimeException("use delay func in wrong thread");
    }
}
