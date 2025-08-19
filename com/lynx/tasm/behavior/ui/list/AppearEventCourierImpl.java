package com.lynx.tasm.behavior.ui.list;

import android.os.Handler;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.lynx.tasm.EventEmitter;
import com.lynx.tasm.base.LLog;
import com.lynx.tasm.behavior.ui.view.UIComponent;
import com.lynx.tasm.event.LynxListEvent;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.lang.ref.WeakReference;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedList;

/* loaded from: classes46.dex */
public class AppearEventCourierImpl implements AppearEventCourierInterface {
    public Callback mCallback;
    public boolean mEnableDisappear;
    public final EventEmitter mEventEmitter;
    public LinkedList<AppearEvent> mFlushingQueue;
    public final Handler mHandler;
    public LinkedList<AppearEvent> mPendingQueue;

    @Override // com.lynx.tasm.behavior.ui.list.AppearEventCourierInterface
    public void onListLayout() {
    }

    /* loaded from: classes35.dex */
    public static class Callback implements Runnable {
        public CallbackRunnable _d_p;
        public WeakReference<AppearEventCourierImpl> mCourier;

        @Override // java.lang.Runnable
        public void run() {
            AppearEventCourierImpl appearEventCourierImpl = this.mCourier.get();
            if (appearEventCourierImpl == null) {
                return;
            }
            appearEventCourierImpl.flush();
        }

        public Callback(AppearEventCourierImpl appearEventCourierImpl) {
            this.mCourier = new WeakReference<>(appearEventCourierImpl);
        }
    }

    private void startTimerIfNeeded() {
        if (this.mCallback != null) {
            return;
        }
        Callback callback = new Callback(this);
        this.mCallback = callback;
        this.mHandler.postDelayed(callback, 50);
    }

    public static class AppearEvent {
        public ListViewHolder holder;
        public String key;
        public int position;
        public int sign;
        public String type;

        public String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("{type='");
            sb.append(this.type);
            sb.append("', position=");
            sb.append(this.position);
            sb.append(", key='");
            sb.append(this.key);
            sb.append("'}");
            return StringBuilderCache.release(sb);
        }

        public AppearEvent(ListViewHolder listViewHolder, String str) {
            this.holder = listViewHolder;
            this.type = str;
            this.position = listViewHolder.getLayoutPosition();
            if (listViewHolder.getUIComponent() != null) {
                this.key = listViewHolder.getUIComponent().getItemKey();
                this.sign = listViewHolder.getUIComponent().getSign();
            }
        }
    }

    public void flush() {
        this.mCallback = null;
        if (UIList.DEBUG) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Courier flush pending ");
            sb.append(this.mPendingQueue.size());
            sb.append(" ");
            sb.append(Arrays.toString(this.mPendingQueue.toArray()));
            sb.append(" flushing ");
            sb.append(this.mFlushingQueue.size());
            sb.append(" ");
            sb.append(Arrays.toString(this.mFlushingQueue.toArray()));
            LLog.i("UIList", StringBuilderCache.release(sb));
        }
        while (this.mFlushingQueue.size() > 0) {
            AppearEvent appearEventRemoveFirst = this.mFlushingQueue.removeFirst();
            if (valid(appearEventRemoveFirst)) {
                Iterator<AppearEvent> it = this.mFlushingQueue.iterator();
                while (true) {
                    if (it.hasNext()) {
                        AppearEvent next = it.next();
                        if (isDuplicatedEvent(appearEventRemoveFirst, next)) {
                            this.mFlushingQueue.remove(next);
                            break;
                        }
                    } else {
                        Iterator<AppearEvent> it2 = this.mPendingQueue.iterator();
                        while (true) {
                            if (it2.hasNext()) {
                                AppearEvent next2 = it2.next();
                                if (isDuplicatedEvent(appearEventRemoveFirst, next2)) {
                                    this.mPendingQueue.remove(next2);
                                    break;
                                }
                            } else if (shouldSend(appearEventRemoveFirst)) {
                                sendNodeEvent(appearEventRemoveFirst);
                            }
                        }
                    }
                }
            }
        }
        this.mFlushingQueue = this.mPendingQueue;
        this.mPendingQueue = new LinkedList<>();
        if (this.mFlushingQueue.size() > 0) {
            startTimerIfNeeded();
        }
    }

    public void setDisappear(boolean z) {
        this.mEnableDisappear = z;
    }

    public boolean isAppearEvent(AppearEvent appearEvent) {
        return "nodeappear".equals(appearEvent.type);
    }

    public boolean isDisAppearEvent(AppearEvent appearEvent) {
        return "nodedisappear".equals(appearEvent.type);
    }

    public boolean valid(AppearEvent appearEvent) {
        if (appearEvent == null) {
            return false;
        }
        if (appearEvent.holder.getUIComponent() == null) {
            if (!this.mEnableDisappear) {
                return false;
            }
            return isDisAppearEvent(appearEvent);
        }
        if (appearEvent.type == null) {
            return false;
        }
        return true;
    }

    public AppearEventCourierImpl(EventEmitter eventEmitter) {
        this.mEventEmitter = eventEmitter;
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "AppearEventCourierImpl_<init>_mHandler");
        this.mHandler = transmitHandler;
        this.mPendingQueue = new LinkedList<>();
        this.mFlushingQueue = new LinkedList<>();
        Callback callback = new Callback(this);
        this.mCallback = callback;
        transmitHandler.postDelayed(callback, LivePhotoEditExperiments.DEFAULT);
    }

    @Override // com.lynx.tasm.behavior.ui.list.AppearEventCourierInterface
    public void onListNodeAttached(ListViewHolder listViewHolder) {
        if (UIList.DEBUG) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onNodeAppear ");
            sb.append(listViewHolder.getLayoutPosition());
            LLog.i("UIList", StringBuilderCache.release(sb));
        }
        this.mPendingQueue.push(new AppearEvent(listViewHolder, "nodeappear"));
        startTimerIfNeeded();
    }

    @Override // com.lynx.tasm.behavior.ui.list.AppearEventCourierInterface
    public void onListNodeDetached(ListViewHolder listViewHolder) {
        if (UIList.DEBUG) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onNodeDisappear ");
            sb.append(listViewHolder.getLayoutPosition());
            LLog.i("UIList", StringBuilderCache.release(sb));
        }
        this.mPendingQueue.push(new AppearEvent(listViewHolder, "nodedisappear"));
        startTimerIfNeeded();
    }

    public boolean shouldSend(AppearEvent appearEvent) {
        if (!valid(appearEvent)) {
            return false;
        }
        UIComponent uIComponent = appearEvent.holder.getUIComponent();
        if (uIComponent != null && uIComponent.getEvents() != null) {
            return uIComponent.getEvents().containsKey(appearEvent.type);
        }
        if (!this.mEnableDisappear) {
            return false;
        }
        return isDisAppearEvent(appearEvent);
    }

    @Override // com.lynx.tasm.behavior.ui.list.AppearEventCourierInterface
    public void holderAttached(ListViewHolder listViewHolder) {
        Iterator<AppearEvent> it = this.mFlushingQueue.iterator();
        while (it.hasNext()) {
            AppearEvent next = it.next();
            if (next.holder == listViewHolder && listViewHolder.getUIComponent() != null) {
                next.key = listViewHolder.getUIComponent().getItemKey();
            }
        }
        Iterator<AppearEvent> it2 = this.mPendingQueue.iterator();
        while (it2.hasNext()) {
            AppearEvent next2 = it2.next();
            if (next2.holder == listViewHolder) {
                next2.key = listViewHolder.getUIComponent().getItemKey();
            }
        }
    }

    public void sendNodeEvent(AppearEvent appearEvent) {
        if (!valid(appearEvent)) {
            return;
        }
        if (UIList.DEBUG) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("sendNodeEvent ");
            sb.append(appearEvent.type);
            sb.append("  ");
            sb.append(appearEvent.position);
            sb.append(" ");
            sb.append(appearEvent.key);
            LLog.i("UIList", StringBuilderCache.release(sb));
        }
        LynxListEvent lynxListEventCreateListEvent = LynxListEvent.createListEvent(appearEvent.sign, appearEvent.type);
        lynxListEventCreateListEvent.addDetail("position", Integer.valueOf(appearEvent.position));
        lynxListEventCreateListEvent.addDetail("key", appearEvent.key);
        this.mEventEmitter.sendCustomEvent(lynxListEventCreateListEvent);
    }

    private boolean isDuplicatedEvent(AppearEvent appearEvent, AppearEvent appearEvent2) {
        if (this.mEnableDisappear && !TextUtils.isEmpty(appearEvent.type) && !appearEvent.type.equals(appearEvent2.type)) {
            return false;
        }
        String str = appearEvent.key;
        if (str == null && appearEvent2.key == null) {
            if (appearEvent.position != appearEvent2.position) {
                return false;
            }
            return true;
        }
        return TextUtils.equals(str, appearEvent2.key);
    }
}
