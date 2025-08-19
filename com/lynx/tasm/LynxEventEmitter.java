package com.lynx.tasm;

import android.os.Handler;
import android.os.Looper;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.lynx.tasm.EventEmitter;
import com.lynx.tasm.base.LLog;
import com.lynx.tasm.behavior.LynxContext;
import com.lynx.tasm.behavior.LynxIntersectionObserverManager;
import com.lynx.tasm.behavior.event.EventTarget;
import com.lynx.tasm.common.LepusBuffer;
import com.lynx.tasm.core.LynxEngineProxy;
import com.lynx.tasm.event.LynxCustomEvent;
import com.lynx.tasm.event.LynxEvent;
import com.lynx.tasm.event.LynxTouchEvent;
import com.lynx.tasm.utils.UIThreadUtils;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.lang.ref.WeakReference;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes46.dex */
public class LynxEventEmitter extends EventEmitter {
    public LynxEngineProxyWrapper mEngineProxy;
    public long mEventID;
    public final ArrayList<EventEmitter.LynxEventObserver> mEventObservers = new ArrayList<>();
    public WeakReference<EventEmitter.LynxEventReporter> mEventReporter;
    public final Handler mHandler;
    public boolean mInPreLoad;
    public EventEmitter.ITestTapTrack mTrack;

    @Override // com.lynx.tasm.EventEmitter
    public void sendLayoutEvent() {
        notifyEventObservers(EventEmitter.LynxEventType.kLynxEventTypeLayoutEvent, null);
    }

    @Override // com.lynx.tasm.EventEmitter
    public void setEventID(long j) {
        this.mEventID = j;
    }

    @Override // com.lynx.tasm.EventEmitter
    public void setInPreLoad(boolean z) {
        this.mInPreLoad = z;
    }

    @Override // com.lynx.tasm.EventEmitter
    public void setTestTapTracker(EventEmitter.ITestTapTrack iTestTapTrack) {
        this.mTrack = iTestTapTrack;
    }

    public static class LynxEngineProxyWrapper {
        public LynxEngineProxy mEngineProxy;

        public LynxEngineProxyWrapper(LynxEngineProxy lynxEngineProxy) {
            this.mEngineProxy = lynxEngineProxy;
        }

        public void sendCustomEvent(LynxCustomEvent lynxCustomEvent) {
            LynxEngineProxy lynxEngineProxy = this.mEngineProxy;
            if (lynxEngineProxy != null) {
                lynxEngineProxy.sendCustomEvent(lynxCustomEvent);
            }
        }

        public void sendMultiTouchEvent(LynxTouchEvent lynxTouchEvent) {
            LynxEngineProxy lynxEngineProxy = this.mEngineProxy;
            if (lynxEngineProxy != null) {
                lynxEngineProxy.sendMultiTouchEvent(lynxTouchEvent);
            }
        }

        public void sendTouchEvent(LynxTouchEvent lynxTouchEvent) {
            LynxEngineProxy lynxEngineProxy = this.mEngineProxy;
            if (lynxEngineProxy != null) {
                lynxEngineProxy.sendTouchEvent(lynxTouchEvent);
            }
        }

        public void startEventBubble(long j) {
            LynxEngineProxy lynxEngineProxy = this.mEngineProxy;
            if (lynxEngineProxy != null) {
                lynxEngineProxy.startEventBubble(j);
            }
        }

        public void startEventCapture(long j) {
            LynxEngineProxy lynxEngineProxy = this.mEngineProxy;
            if (lynxEngineProxy != null) {
                lynxEngineProxy.startEventCapture(j);
            }
        }

        public void startEventGenerate(LynxEvent lynxEvent) {
            LynxEngineProxy lynxEngineProxy = this.mEngineProxy;
            if (lynxEngineProxy != null) {
                lynxEngineProxy.startEventGenerate(lynxEvent);
            }
        }

        public void startEventFire(boolean z, long j) {
            LynxEngineProxy lynxEngineProxy = this.mEngineProxy;
            if (lynxEngineProxy != null) {
                lynxEngineProxy.startEventFire(z, j);
            }
        }

        public void onPseudoStatusChanged(int i, int i2, int i3) {
            LynxEngineProxy lynxEngineProxy = this.mEngineProxy;
            if (lynxEngineProxy != null) {
                lynxEngineProxy.onPseudoStatusChanged(i, i2, i3);
            }
        }

        public void sendGestureEvent(String str, int i, int i2, ByteBuffer byteBuffer, int i3) {
            LynxEngineProxy lynxEngineProxy = this.mEngineProxy;
            if (lynxEngineProxy != null) {
                lynxEngineProxy.sendGestureEvent(str, i, i2, byteBuffer, i3);
            }
        }
    }

    @Override // com.lynx.tasm.EventEmitter
    public void registerEventReporter(EventEmitter.LynxEventReporter lynxEventReporter) {
        this.mEventReporter = new WeakReference<>(lynxEventReporter);
    }

    @Override // com.lynx.tasm.EventEmitter
    public void startEventBubble(long j) {
        LynxEngineProxyWrapper lynxEngineProxyWrapper = this.mEngineProxy;
        if (lynxEngineProxyWrapper != null) {
            lynxEngineProxyWrapper.startEventBubble(j);
        }
    }

    @Override // com.lynx.tasm.EventEmitter
    public void startEventCapture(long j) {
        LynxEngineProxyWrapper lynxEngineProxyWrapper = this.mEngineProxy;
        if (lynxEngineProxyWrapper != null) {
            lynxEngineProxyWrapper.startEventCapture(j);
        }
    }

    @Override // com.lynx.tasm.EventEmitter
    public void startEventGenerate(LynxEvent lynxEvent) {
        LynxEngineProxyWrapper lynxEngineProxyWrapper = this.mEngineProxy;
        if (lynxEngineProxyWrapper != null) {
            lynxEngineProxyWrapper.startEventGenerate(lynxEvent);
        }
    }

    @Override // com.lynx.tasm.EventEmitter
    public void addObserver(EventEmitter.LynxEventObserver lynxEventObserver) {
        if (this.mEventObservers.contains(lynxEventObserver)) {
            return;
        }
        this.mEventObservers.add(lynxEventObserver);
    }

    @Override // com.lynx.tasm.EventEmitter
    public void removeObserver(EventEmitter.LynxEventObserver lynxEventObserver) {
        if (!this.mEventObservers.contains(lynxEventObserver)) {
            return;
        }
        this.mEventObservers.remove(lynxEventObserver);
    }

    @Override // com.lynx.tasm.EventEmitter
    public void sendCustomEvent(final LynxCustomEvent lynxCustomEvent) {
        UIThreadUtils.runOnUiThreadImmediately(new Runnable() { // from class: com.lynx.tasm.LynxEventEmitter.1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                lynxCustomEvent.getName();
                LynxEventEmitter lynxEventEmitter = LynxEventEmitter.this;
                if (lynxEventEmitter.mEngineProxy != null && !lynxEventEmitter.mInPreLoad) {
                    if (lynxEventEmitter.onLynxEvent(lynxCustomEvent)) {
                        return;
                    }
                    LynxCustomEvent lynxCustomEvent2 = lynxCustomEvent;
                    lynxCustomEvent2.addDetail("timestamp", Long.valueOf(lynxCustomEvent2.getTimestamp()));
                    LynxEventEmitter.this.mEngineProxy.sendCustomEvent(lynxCustomEvent);
                } else {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("sendCustomEvent event: ");
                    sb.append(lynxCustomEvent.getName());
                    sb.append(" failed since mEngineProxy is null or in preload.");
                    LLog.e("EventEmitter", StringBuilderCache.release(sb));
                }
                LynxEventEmitter.this.notifyEventObservers(EventEmitter.LynxEventType.kLynxEventTypeCustomEvent, lynxCustomEvent);
            }
        });
    }

    public LynxEventEmitter(LynxEngineProxy lynxEngineProxy) {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "LynxEventEmitter_<init>_mHandler");
        this.mHandler = transmitHandler;
        this.mEngineProxy = new LynxEngineProxyWrapper(lynxEngineProxy);
        this.mEventReporter = new WeakReference<>(null);
    }

    @Override // com.lynx.tasm.EventEmitter
    public boolean onLynxEvent(LynxEvent lynxEvent) {
        EventEmitter.LynxEventReporter lynxEventReporter = this.mEventReporter.get();
        if (lynxEventReporter != null) {
            return lynxEventReporter.onLynxEvent(lynxEvent);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onLynxEvent event: ");
        sb.append(lynxEvent.getName());
        sb.append(" failed since mEventReporter is null.");
        LLog.e("EventEmitter", StringBuilderCache.release(sb));
        return false;
    }

    @Override // com.lynx.tasm.EventEmitter
    public void sendMultiTouchEvent(LynxTouchEvent lynxTouchEvent) {
        if (this.mEngineProxy != null && !this.mInPreLoad) {
            if (onLynxEvent(lynxTouchEvent)) {
                return;
            }
            EventTarget eventTarget = (EventTarget) lynxTouchEvent.getTarget();
            if (eventTarget != null && (eventTarget.getParentLynxPageUI() != null || eventTarget.getChildrenLynxPageUI() != null)) {
                if (eventTarget.getParentLynxPageUI() == null) {
                    this.mEventID = (this.mEventID + 1) % 9223372036854775806L;
                }
                lynxTouchEvent.setEventID(this.mEventID);
                eventTarget.setEventID(this.mEventID);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("TouchEventHandler ");
                sb.append(lynxTouchEvent.getName());
                sb.append(" ");
                sb.append(lynxTouchEvent.getEventID());
                sb.append(" ");
                sb.append(this);
                LLog.i("LynxEventEmitter", StringBuilderCache.release(sb));
                startEventGenerate(lynxTouchEvent);
                if (eventTarget.getChildrenLynxPageUI() == null || eventTarget.getChildrenLynxPageUI().get(String.valueOf(System.identityHashCode(eventTarget))) == null) {
                    eventTarget.getRootLynxPageUI().startEventCapture(this.mEventID);
                    return;
                }
                return;
            }
            this.mEngineProxy.sendMultiTouchEvent(lynxTouchEvent);
            return;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("sendMultiTouchEvent event: ");
        sb2.append(lynxTouchEvent.getName());
        sb2.append(" failed since mEngineProxy is null or in preload.");
        LLog.e("EventEmitter", StringBuilderCache.release(sb2));
    }

    @Override // com.lynx.tasm.EventEmitter
    public void sendTouchEvent(LynxTouchEvent lynxTouchEvent) {
        String name = lynxTouchEvent.getName();
        if (this.mEngineProxy != null && !this.mInPreLoad) {
            if (onLynxEvent(lynxTouchEvent)) {
                return;
            }
            if (this.mTrack != null && "tap".equals(name)) {
                this.mTrack.onTap();
            }
            EventTarget eventTarget = (EventTarget) lynxTouchEvent.getTarget();
            if (eventTarget != null && (eventTarget.getParentLynxPageUI() != null || eventTarget.getChildrenLynxPageUI() != null)) {
                if (eventTarget.getParentLynxPageUI() == null) {
                    this.mEventID = (this.mEventID + 1) % 9223372036854775806L;
                }
                lynxTouchEvent.setEventID(this.mEventID);
                eventTarget.setEventID(this.mEventID);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("TouchEventHandler ");
                sb.append(lynxTouchEvent.getName());
                sb.append(" ");
                sb.append(lynxTouchEvent.getEventID());
                sb.append(" ");
                sb.append(this);
                LLog.i("LynxEventEmitter", StringBuilderCache.release(sb));
                startEventGenerate(lynxTouchEvent);
                if (eventTarget.getChildrenLynxPageUI() == null || eventTarget.getChildrenLynxPageUI().get(String.valueOf(System.identityHashCode(eventTarget))) == null) {
                    eventTarget.getRootLynxPageUI().startEventCapture(this.mEventID);
                    return;
                }
                return;
            }
            this.mEngineProxy.sendTouchEvent(lynxTouchEvent);
            return;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("sendTouchEvent event: ");
        sb2.append(name);
        sb2.append(" failed since mEngineProxy is null or in preload.");
        LLog.e("EventEmitter", StringBuilderCache.release(sb2));
    }

    @Override // com.lynx.tasm.EventEmitter
    public void startEventFire(boolean z, long j) {
        LynxEngineProxyWrapper lynxEngineProxyWrapper = this.mEngineProxy;
        if (lynxEngineProxyWrapper != null) {
            lynxEngineProxyWrapper.startEventFire(z, j);
        }
    }

    public void notifyEventObservers(final EventEmitter.LynxEventType lynxEventType, final LynxEvent lynxEvent) {
        Runnable runnable = new Runnable() { // from class: com.lynx.tasm.LynxEventEmitter.2
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                LynxContext context;
                Iterator<EventEmitter.LynxEventObserver> it = LynxEventEmitter.this.mEventObservers.iterator();
                while (it.hasNext()) {
                    EventEmitter.LynxEventObserver next = it.next();
                    if (!(next instanceof LynxIntersectionObserverManager) || (context = ((LynxIntersectionObserverManager) next).getContext()) == null || !context.getEnableNewIntersectionObserver()) {
                        next.onLynxEvent(lynxEventType, lynxEvent);
                    }
                }
            }
        };
        if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper() == Looper.myLooper()) {
            runnable.run();
        } else {
            this.mHandler.post(runnable);
        }
    }

    @Override // com.lynx.tasm.EventEmitter
    public void sendGestureEvent(int i, LynxCustomEvent lynxCustomEvent) {
        int iPosition;
        String name = lynxCustomEvent.getName();
        if (this.mEngineProxy != null && !this.mInPreLoad) {
            ByteBuffer byteBufferEncodeMessage = LepusBuffer.INSTANCE.encodeMessage(lynxCustomEvent.eventParams());
            if (byteBufferEncodeMessage == null) {
                iPosition = 0;
            } else {
                iPosition = byteBufferEncodeMessage.position();
            }
            this.mEngineProxy.sendGestureEvent(name, lynxCustomEvent.getTag(), i, byteBufferEncodeMessage, iPosition);
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("sendGestureEvent event: ");
        sb.append(name);
        sb.append(" failed since mEngineProxy is null or in preload.");
        LLog.e("EventEmitter", StringBuilderCache.release(sb));
    }

    @Override // com.lynx.tasm.EventEmitter
    public void onPseudoStatusChanged(int i, int i2, int i3) {
        if (i2 == i3) {
            return;
        }
        LynxEngineProxyWrapper lynxEngineProxyWrapper = this.mEngineProxy;
        if (lynxEngineProxyWrapper != null) {
            lynxEngineProxyWrapper.onPseudoStatusChanged(i, i2, i3);
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onPseudoStatusChanged id: ");
        sb.append(i);
        sb.append(" failed since mEngineProxy is null.");
        LLog.e("EventEmitter", StringBuilderCache.release(sb));
    }
}
