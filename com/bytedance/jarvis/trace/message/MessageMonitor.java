package com.bytedance.jarvis.trace.message;

import X.AbstractC1239610iFo;
import X.C1260390inK;
import X.C1260970ioG;
import X.C1260980ioH;
import X.C1260990ioI;
import X.C1261000ioJ;
import X.InterfaceC1252310iaI;
import X.InterfaceC1261030ioM;
import android.content.Context;
import android.os.Message;
import android.os.MessageQueue;
import android.os.SystemClock;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.jarvis.trace.SimpleNativePerfMonitor;
import com.bytedance.jarvis.trace.message.IdleHandlerMonitor;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;

/* loaded from: classes21.dex */
public class MessageMonitor extends SimpleNativePerfMonitor<MessageMonitorConfig, C1261000ioJ> implements InterfaceC1252310iaI, InterfaceC1261030ioM {
    public static final MessageMonitor INSTANCE = new MessageMonitor(C1260390inK.LIZ());
    public String curCallback;
    public String curHandler;
    public int curHasSyncBarrier;
    public long curMessageId;
    public boolean curMsgAsync;
    public long curMsgStart;
    public boolean curMsgUpdatedOnPostStart;
    public int curMsgWhat;
    public long curMsgWhen;
    public long curSenderStackIndex;
    public long durationThreadhold;
    public final C1260970ioG extras;

    private int hasSyncBarrier(Message message) {
        return -1;
    }

    public static native String nativeDecodeHandler(long j);

    private native void nativeNotifyIdleHandlerEnd(long j);

    private native void nativeNotifyMessageEnd(int i, long j, long j2, boolean z);

    private native void nativeNotifyMessageStart(long j, long j2);

    @Override // com.bytedance.jarvis.trace.SimpleNativePerfMonitor
    public long[] getAsyncConfigs() {
        return null;
    }

    @Override // com.bytedance.jarvis.trace.SimpleNativePerfMonitor
    public long getCollectorBufferCapacity() {
        return 1024L;
    }

    @Override // X.AbstractC1260740int
    public String getName() {
        return "cprf_jarvis_main_looper_message";
    }

    @Override // com.bytedance.jarvis.trace.SimpleNativePerfMonitor
    public int getType() {
        return 6;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.jarvis.trace.SimpleNativePerfMonitor
    public long[] getConfigs() {
        MessageMonitorConfig messageMonitorConfig = (MessageMonitorConfig) getMonitorConfig();
        long[] jArr = new long[1];
        if (messageMonitorConfig != null) {
            jArr[0] = messageMonitorConfig.getDurationThresholdMs();
        }
        return jArr;
    }

    @Override // X.InterfaceC1261030ioM
    public void onIdleHandlerStart() {
        this.curMessageId = -1L;
        long jUptimeMillis = SystemClock.uptimeMillis();
        this.curMsgStart = jUptimeMillis;
        this.curMsgWhat = -1;
        this.curMsgWhen = -1L;
        this.curHandler = null;
        this.curCallback = null;
        this.curSenderStackIndex = -1L;
        this.curMsgAsync = false;
        this.curHasSyncBarrier = -1;
        this.curMsgUpdatedOnPostStart = false;
        nativeNotifyMessageStart(-1L, jUptimeMillis);
    }

    @Override // X.InterfaceC1252310iaI
    public void onMessageStart() {
        this.curMessageId = -1L;
        long jUptimeMillis = SystemClock.uptimeMillis();
        this.curMsgStart = jUptimeMillis;
        this.curMsgWhat = -1;
        this.curMsgWhen = -1L;
        this.curHandler = null;
        this.curCallback = null;
        this.curSenderStackIndex = -1L;
        this.curMsgAsync = false;
        this.curHasSyncBarrier = -1;
        this.curMsgUpdatedOnPostStart = false;
        nativeNotifyMessageStart(-1L, jUptimeMillis);
    }

    @Override // com.bytedance.jarvis.trace.SimpleNativePerfMonitor, X.AbstractC1260730ins
    public void stop() {
        super.stop();
        if (C1260990ioI.LIZ.contains(this)) {
            HashSet<InterfaceC1252310iaI> hashSet = new HashSet<>(C1260990ioI.LIZ);
            hashSet.remove(this);
            C1260990ioI.LIZ = hashSet;
        }
        if (C1260990ioI.LIZIZ.contains(this)) {
            HashSet<InterfaceC1261030ioM> hashSet2 = new HashSet<>(C1260990ioI.LIZIZ);
            hashSet2.remove(this);
            C1260990ioI.LIZIZ = hashSet2;
        }
    }

    @Override // com.bytedance.jarvis.trace.SimpleNativePerfMonitor, X.AbstractC1260730ins
    public void start() throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        super.start();
        if (!C1260990ioI.LIZ.contains(this)) {
            HashSet<InterfaceC1252310iaI> hashSet = new HashSet<>(C1260990ioI.LIZ);
            hashSet.add(this);
            C1260990ioI.LIZ = hashSet;
        }
        if (!C1260990ioI.LIZIZ.contains(this)) {
            HashSet<InterfaceC1261030ioM> hashSet2 = new HashSet<>(C1260990ioI.LIZIZ);
            hashSet2.add(this);
            C1260990ioI.LIZIZ = hashSet2;
        }
        getMonitorConfig();
        MessageQueue queue = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper().getQueue();
        try {
            Field declaredField = MessageQueue.class.getDeclaredField("mIdleHandlers");
            declaredField.setAccessible(true);
            ArrayList arrayList = (ArrayList) declaredField.get(queue);
            if (!(arrayList instanceof IdleHandlerMonitor.MonitoredIdleHandlers)) {
                declaredField.set(queue, new IdleHandlerMonitor.MonitoredIdleHandlers(arrayList));
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ja.tra2.mes.IdleHandlerMonitor", "st", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    public static String decodeNativeHandlers(long j) {
        return nativeDecodeHandler(j);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.0ioJ] */
    @Override // com.bytedance.jarvis.trace.SimpleNativePerfMonitor
    public C1261000ioJ wrapNativeCollectResult(Object obj) {
        final MessageRecord[] messageRecordArr = (MessageRecord[]) obj;
        return new AbstractC1239610iFo(messageRecordArr) { // from class: X.0ioJ
        };
    }

    public MessageMonitor(Context context) {
        super(context, true);
        this.curMessageId = -1L;
        this.curMsgWhat = -1;
        this.curMsgWhen = -1L;
        this.curSenderStackIndex = -1L;
        this.curHasSyncBarrier = -1;
        this.extras = new C1260970ioG();
    }

    @Override // X.InterfaceC1261030ioM
    public void onIdleHandlerEnd(MessageQueue.IdleHandler idleHandler) {
        this.extras.LIZ(-1, idleHandler.getClass().getName(), this.curMessageId, null, -1L);
        nativeNotifyIdleHandlerEnd(SystemClock.uptimeMillis() - this.curMsgStart);
    }

    public static void completeJavaMessage(MessageRecord messageRecord) {
        C1260980ioH c1260980ioH;
        C1260970ioG c1260970ioG = INSTANCE.extras;
        synchronized (c1260970ioG.LIZ) {
            c1260980ioH = c1260970ioG.LIZIZ.get(messageRecord.getId());
        }
        if (c1260980ioH != null) {
            messageRecord.updateJavaExtra(c1260980ioH.LIZIZ, c1260980ioH.LIZJ, c1260980ioH.LIZLLL, c1260980ioH.LJ);
        }
    }

    @Override // X.InterfaceC1252310iaI
    public void onMessageEnd(Message message) {
        if (!this.curMsgUpdatedOnPostStart && message != null) {
            updateCurrentMessage(null, message, -1L);
        }
        long jUptimeMillis = SystemClock.uptimeMillis();
        String str = this.curHandler;
        if (str != null && jUptimeMillis - this.curMsgStart > this.durationThreadhold) {
            this.extras.LIZ(this.curHasSyncBarrier, str, this.curMessageId, this.curCallback, this.curSenderStackIndex);
        }
        nativeNotifyMessageEnd(this.curMsgWhat, this.curMsgWhen, jUptimeMillis - this.curMsgStart, this.curMsgAsync);
    }

    @Override // X.InterfaceC1252310iaI
    public void onMessagePostStart(String str, Message message) {
        updateCurrentMessage(str, message, -1L);
        this.curMsgUpdatedOnPostStart = true;
    }

    @Override // com.bytedance.jarvis.trace.SimpleNativePerfMonitor, X.AbstractC1260720inr
    public void onFlush(String str, String str2) throws IOException {
        ArrayList arrayList;
        super.onFlush(str, str2);
        C1260970ioG c1260970ioG = this.extras;
        synchronized (c1260970ioG.LIZ) {
            arrayList = new ArrayList(c1260970ioG.LIZ);
        }
        if (arrayList.isEmpty()) {
            return;
        }
        try {
            BufferedWriter bufferedWriter = new BufferedWriter(new FileWriter(new File(new File(str), "message-java-mapping")));
            try {
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    bufferedWriter.write(((C1260980ioH) it.next()).toString());
                    bufferedWriter.write(10);
                }
                bufferedWriter.close();
            } catch (Throwable th) {
                try {
                    CatcherTrace.reportThrowable(th, "c.b.ja.tra2.mes.MessageMonitor", "onFlush", "java/lang/Throwable", ProfileManager.VERSION);
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        try {
                            throw th2;
                        } catch (Throwable th3) {
                            CatcherTrace.reportThrowable(th3, "c.b.ja.tra2.mes.MessageMonitor", "onFlush", "java/lang/Throwable", ProfileManager.VERSION);
                            th.addSuppressed(th3);
                            throw th2;
                        }
                    }
                } finally {
                    bufferedWriter.close();
                }
            }
        } catch (IOException e) {
            CatcherTrace.reportThrowable(e, "c.b.ja.tra2.mes.MessageMonitor", "onFlush", "java/io/IOException", ProfileManager.VERSION);
        }
    }

    private void updateCurrentMessage(String str, Message message, long j) {
        this.curMsgWhat = message.what;
        this.curMsgWhen = message.getWhen();
        if (str != null) {
            this.curHandler = str;
        } else {
            this.curHandler = message.getTarget().getClass().getName();
        }
        Runnable callback = message.getCallback();
        if (callback != null) {
            this.curCallback = callback.getClass().getName();
        } else {
            this.curCallback = null;
        }
        this.curSenderStackIndex = j;
        this.curMsgAsync = message.isAsynchronous();
        this.curHasSyncBarrier = hasSyncBarrier(message);
    }
}
