package com.ss.android.ugc.aweme.xbridge.depend.runtime;

import X.C21311918Lq;
import android.app.Activity;
import android.content.Context;
import com.bytedance.ies.bullet.base.utils.logger.HybridLogger;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.bytedance.sdk.xbridge.cn.runtime.depend.IHostCalendarDepend;
import com.bytedance.sdk.xbridge.cn.runtime.depend.IHostCalendarEventCallback;
import com.bytedance.timon.calendar.EventRecord;
import com.bytedance.timon.calendar.ICalendarEventCallback;
import com.bytedance.timon.calendar.ResultCode;
import com.bytedance.timon.calendar.TimonCalendarManager;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.ALambdaS59S1300000_31;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public final class BDXHostCalendarDependImpl implements IHostCalendarDepend {
    public BDXHostCalendarDependImpl() {
        TimonCalendarManager.INSTANCE.init(AppContextManager.INSTANCE.getApplicationContext());
        HybridLogger.INSTANCE.i("BDXHostCalendarDependImpl", "TimonCalendarManager init...", null, null);
    }

    @Override // com.bytedance.sdk.xbridge.cn.runtime.depend.IHostCalendarDepend
    public final C21311918Lq readEvent(IBDXBridgeContext bridgeContext, String eventId) {
        Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
        Intrinsics.checkNotNullParameter(eventId, "eventId");
        Activity ownerActivity = bridgeContext.getOwnerActivity();
        if (ownerActivity == null) {
            return null;
        }
        LIZ(ownerActivity, bridgeContext, "x.readCalendarEvent");
        EventRecord eventByEventId = TimonCalendarManager.INSTANCE.readEventByEventId(eventId);
        HybridLogger hybridLogger = HybridLogger.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TimonCalendarManager readEvent， eventRecord：");
        sb.append(eventByEventId);
        hybridLogger.i("BDXHostCalendarDependImpl", StringBuilderCache.release(sb), null, null);
        if (eventByEventId == null) {
            return null;
        }
        return new C21311918Lq(eventByEventId.getTitle(), eventByEventId.getDescription(), eventByEventId.getStartTime(), eventByEventId.getEndTime(), eventByEventId.getAlarmMinutes(), eventByEventId.getEventId(), eventByEventId.LIZIZ(), eventByEventId.LIZLLL(), eventByEventId.LIZ(), eventByEventId.LJIIIIZZ(), eventByEventId.LJII(), eventByEventId.LJFF(), eventByEventId.LJI(), eventByEventId.LJ());
    }

    public final void LIZ(Context context, IBDXBridgeContext iBDXBridgeContext, String str) {
        HybridLogger.INSTANCE.i("BDXHostCalendarDependImpl", "TimonCalendarManager registerInvoker...", null, null);
        TimonCalendarManager.INSTANCE.registerRequestPermissionInvoker(new ALambdaS59S1300000_31(iBDXBridgeContext, (IBDXBridgeContext) new WeakReference(context), (WeakReference<Context>) this, (BDXHostCalendarDependImpl) str, (String) 8));
    }

    @Override // com.bytedance.sdk.xbridge.cn.runtime.depend.IHostCalendarDepend
    public final void deleteEvent(IBDXBridgeContext bridgeContext, String eventId, final IHostCalendarEventCallback callback) {
        Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
        Intrinsics.checkNotNullParameter(eventId, "eventId");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Activity ownerActivity = bridgeContext.getOwnerActivity();
        if (ownerActivity == null) {
            callback.onResult(false, 0, "context is null.");
            return;
        }
        LIZ(ownerActivity, bridgeContext, "x.deleteCalendarEvent");
        HybridLogger.INSTANCE.i("BDXHostCalendarDependImpl", "TimonCalendarManager deleteEvent...", null, null);
        TimonCalendarManager.INSTANCE.deleteEvent(ownerActivity, eventId, new ICalendarEventCallback() { // from class: X.18Lv
            @Override // com.bytedance.timon.calendar.ICalendarEventCallback
            public final void onResult(boolean z, ResultCode errorCode, String msg) {
                Intrinsics.checkNotNullParameter(errorCode, "errorCode");
                Intrinsics.checkNotNullParameter(msg, "msg");
                callback.onResult(z, errorCode.getValue(), msg);
            }
        });
    }

    @Override // com.bytedance.sdk.xbridge.cn.runtime.depend.IHostCalendarDepend
    public final void insertOrUpdate(IBDXBridgeContext bridgeContext, C21311918Lq event, final IHostCalendarEventCallback callback) {
        Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Activity ownerActivity = bridgeContext.getOwnerActivity();
        if (ownerActivity == null) {
            callback.onResult(false, 0, "context is null.");
            return;
        }
        LIZ(ownerActivity, bridgeContext, "x.createCalendarEvent");
        HybridLogger.INSTANCE.i("BDXHostCalendarDependImpl", "TimonCalendarManager insertOrUpdate...", null, null);
        TimonCalendarManager timonCalendarManager = TimonCalendarManager.INSTANCE;
        EventRecord eventRecord = new EventRecord();
        eventRecord.setTitle(event.LIZ);
        eventRecord.setDescription(event.LIZIZ);
        eventRecord.setStartTime(event.LIZJ);
        eventRecord.setEndTime(event.LIZLLL);
        eventRecord.setAlarmMinutes(event.LJ);
        eventRecord.setEventId(event.LJFF);
        eventRecord.setAppUrl(event.LJI);
        eventRecord.setLocation(event.LJII);
        eventRecord.setAllDay(event.LJIIIIZZ);
        eventRecord.setRepeat(event.LJIIIZ);
        eventRecord.setScheduledWeekDays(event.LJIIJ);
        eventRecord.setRepeatFrequency(event.LJIIJJI);
        eventRecord.setRepeatInterval(event.LJIIL);
        eventRecord.setRepeatCount(event.LJIILIIL);
        timonCalendarManager.insertOrUpdate(ownerActivity, eventRecord, new ICalendarEventCallback() { // from class: X.18Lw
            @Override // com.bytedance.timon.calendar.ICalendarEventCallback
            public final void onResult(boolean z, ResultCode errorCode, String msg) {
                Intrinsics.checkNotNullParameter(errorCode, "errorCode");
                Intrinsics.checkNotNullParameter(msg, "msg");
                callback.onResult(z, errorCode.getValue(), msg);
            }
        });
    }
}
