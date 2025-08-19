package com.tt.miniapp.report.timeline;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import androidx.core.view.ViewCompat;
import com.bytedance.bdp.appbase.base.bdptask.BdpHandler;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.core.IAppInfo;
import com.bytedance.bdp.appbase.debug.DebugUtil;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;

/* loaded from: classes4.dex */
public abstract class AbsTimeLineSender implements Handler.Callback {
    public final BdpAppContext appContext;
    public final Looper looper;
    public final AtomicInteger mGroupIndex;
    public Handler mHandler;
    public final LinkedList<MpPoint> mStashPointList;
    public final LinkedList<String> mStashRawList;
    public int mTimelineType;
    public String mUniqueId;

    public boolean com_tt_miniapp_report_timeline_AbsTimeLineSender_fork_by_async_handleMessage(Message msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        return false;
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        try {
            StackCarrier.replay(message);
            return com_tt_miniapp_report_timeline_AbsTimeLineSender_fork_by_async_handleMessage(message);
        } finally {
            StackCarrier.restore();
        }
    }

    public abstract boolean isEnableRawTrace();

    public abstract boolean isEnableTrace();

    public abstract boolean isReadySend();

    public abstract boolean isThreshold();

    public abstract void onAppInfoInited(IAppInfo iAppInfo);

    public abstract void realSendData(String str);

    public abstract void realSendData(JSONArray jSONArray);

    public final BdpAppContext getAppContext() {
        return this.appContext;
    }

    public final Looper getLooper() {
        return this.looper;
    }

    public final AtomicInteger getMGroupIndex() {
        return this.mGroupIndex;
    }

    public final Handler getMHandler() {
        return this.mHandler;
    }

    public final LinkedList<MpPoint> getMStashPointList() {
        return this.mStashPointList;
    }

    public final LinkedList<String> getMStashRawList() {
        return this.mStashRawList;
    }

    public final int getMTimelineType() {
        return this.mTimelineType;
    }

    public final String getMUniqueId() {
        return this.mUniqueId;
    }

    public final void flush() {
        this.mHandler.post(new Runnable() { // from class: com.tt.miniapp.report.timeline.AbsTimeLineSender.flush.1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                AbsTimeLineSender.this.triggerFlushRaw();
                AbsTimeLineSender.this.triggerFlushPoints();
            }
        });
    }

    public final void release() {
        this.mHandler.post(new Runnable() { // from class: com.tt.miniapp.report.timeline.AbsTimeLineSender.release.1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                AbsTimeLineSender.this.getMStashRawList().clear();
                AbsTimeLineSender.this.getMStashPointList().clear();
                if (DebugUtil.DEBUG) {
                    BdpLogger.d(AbsTimeLineSender.this.getClass().getName(), "clear");
                }
            }
        });
    }

    public final void triggerFlushRaw() {
        if (!isReadySend()) {
            return;
        }
        Iterator<String> it = this.mStashRawList.iterator();
        while (it.hasNext()) {
            String p = it.next();
            Intrinsics.checkNotNullExpressionValue(p, "p");
            realSendData(p);
        }
        this.mStashRawList.clear();
    }

    public final void triggerFlushPoints() {
        if (!isReadySend() || this.mStashPointList.isEmpty()) {
            return;
        }
        JSONArray jSONArray = new JSONArray();
        Iterator<MpPoint> it = this.mStashPointList.iterator();
        while (it.hasNext()) {
            MpPoint next = it.next();
            if ((next.type & this.mTimelineType) > 0) {
                jSONArray.put(next.toJSON());
            } else if (DebugUtil.DEBUG) {
                BdpLogger.d(getClass().getName(), "dropPoint", next.toJSON());
            }
        }
        this.mStashPointList.clear();
        realSendData(jSONArray);
    }

    public final void setMTimelineType(int i) {
        this.mTimelineType = i;
    }

    public final void setMHandler(Handler handler) {
        Intrinsics.checkNotNullParameter(handler, "<set-?>");
        this.mHandler = handler;
    }

    public final void setMUniqueId(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.mUniqueId = str;
    }

    public final void addPoint(final MpPoint point) {
        Intrinsics.checkNotNullParameter(point, "point");
        this.mHandler.post(new Runnable() { // from class: com.tt.miniapp.report.timeline.AbsTimeLineSender.addPoint.1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                if (AbsTimeLineSender.this.isEnableTrace()) {
                    AbsTimeLineSender.this.getMStashPointList().add(point);
                    if (AbsTimeLineSender.this.isThreshold()) {
                        AbsTimeLineSender.this.triggerFlushPoints();
                    }
                }
            }
        });
    }

    public void sendPointsDirectly(final String points) {
        Intrinsics.checkNotNullParameter(points, "points");
        this.mHandler.post(new Runnable() { // from class: com.tt.miniapp.report.timeline.AbsTimeLineSender.sendPointsDirectly.1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                if (AbsTimeLineSender.this.isEnableRawTrace()) {
                    if (DebugUtil.DEBUG) {
                        BdpLogger.d(AbsTimeLineSender.this.getClass().getName(), "MSG_ADD_RAW_AND_FLUSH");
                    }
                    AbsTimeLineSender.this.getMStashRawList().add(points);
                    AbsTimeLineSender.this.triggerFlushRaw();
                }
            }
        });
    }

    public final void updateAppInfo(final IAppInfo appInfo) {
        Intrinsics.checkNotNullParameter(appInfo, "appInfo");
        this.mHandler.post(new Runnable() { // from class: com.tt.miniapp.report.timeline.AbsTimeLineSender.updateAppInfo.1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                AbsTimeLineSender.this.setMTimelineType(1);
                AbsTimeLineSender.this.onAppInfoInited(appInfo);
            }
        });
    }

    public AbsTimeLineSender(BdpAppContext appContext, Looper looper) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(looper, "looper");
        this.appContext = appContext;
        this.looper = looper;
        this.mUniqueId = appContext.getUniqueId();
        this.mGroupIndex = new AtomicInteger(0);
        BdpHandler bdpHandler = new BdpHandler(looper, this);
        QmiHandler.setName2(bdpHandler, "AbsTimeLineSender_<init>");
        this.mHandler = bdpHandler;
        this.mStashPointList = new LinkedList<>();
        this.mStashRawList = new LinkedList<>();
        this.mTimelineType = ViewCompat.MEASURED_SIZE_MASK;
    }
}
