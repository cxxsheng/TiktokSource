package com.ss.android.ugc.aweme.xbridge.depend.runtime;

import X.C21311818Lp;
import android.app.Activity;
import android.content.Context;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.xbridge.base.runtime.depend.IHostCalendarDependOld;
import com.bytedance.ies.xbridge.base.runtime.depend.IHostCalendarEventCallback;
import com.bytedance.timon.calendar.EventRecord;
import com.bytedance.timon.calendar.ICalendarEventCallback;
import com.bytedance.timon.calendar.ResultCode;
import com.bytedance.timon.calendar.TimonCalendarManager;
import kotlin.jvm.internal.ALambdaS915S0100000_31;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public final class XHostCalendarDependImpl implements IHostCalendarDependOld {
    public boolean LIZ;

    public XHostCalendarDependImpl() {
        TimonCalendarManager.INSTANCE.init(AppContextManager.INSTANCE.getApplicationContext());
    }

    public final void LIZ(Activity activity) {
        if (this.LIZ) {
            return;
        }
        TimonCalendarManager.INSTANCE.registerRequestPermissionInvoker(new ALambdaS915S0100000_31(activity, 205));
        this.LIZ = true;
    }

    @Override // com.bytedance.ies.xbridge.base.runtime.depend.IHostCalendarDependOld
    public final C21311818Lp readEvent(Context context, String eventId) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(eventId, "eventId");
        if (!(context instanceof Activity)) {
            return null;
        }
        if (!this.LIZ) {
            LIZ((Activity) context);
        }
        EventRecord eventByEventId = TimonCalendarManager.INSTANCE.readEventByEventId(eventId);
        if (eventByEventId == null) {
            return null;
        }
        return new C21311818Lp(eventByEventId.getTitle(), eventByEventId.getDescription(), eventByEventId.getStartTime(), eventByEventId.getEndTime(), eventByEventId.getAlarmMinutes(), eventByEventId.getEventId(), eventByEventId.LIZIZ(), eventByEventId.LIZLLL(), eventByEventId.LIZ(), eventByEventId.LJIIIIZZ(), eventByEventId.LJII(), eventByEventId.LJFF(), eventByEventId.LJI(), eventByEventId.LJ());
    }

    @Override // com.bytedance.ies.xbridge.base.runtime.depend.IHostCalendarDependOld
    public final void deleteEvent(Context context, String eventId, final IHostCalendarEventCallback callback) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(eventId, "eventId");
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (!(context instanceof Activity)) {
            callback.onResult(false, 0, "context is not Activity.");
        }
        if (!this.LIZ) {
            LIZ((Activity) context);
        }
        TimonCalendarManager.INSTANCE.deleteEvent(context, eventId, new ICalendarEventCallback() { // from class: X.18Lx
            @Override // com.bytedance.timon.calendar.ICalendarEventCallback
            public final void onResult(boolean z, ResultCode errorCode, String msg) {
                Intrinsics.checkNotNullParameter(errorCode, "errorCode");
                Intrinsics.checkNotNullParameter(msg, "msg");
                callback.onResult(z, errorCode.getValue(), msg);
            }
        });
    }

    @Override // com.bytedance.ies.xbridge.base.runtime.depend.IHostCalendarDependOld
    public final void insertOrUpdate(Context context, C21311818Lp event, final IHostCalendarEventCallback callback) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (!(context instanceof Activity)) {
            callback.onResult(false, 0, "context is not Activity.");
        }
        if (!this.LIZ) {
            LIZ((Activity) context);
        }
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
        timonCalendarManager.insertOrUpdate(context, eventRecord, new ICalendarEventCallback() { // from class: X.18Ly
            @Override // com.bytedance.timon.calendar.ICalendarEventCallback
            public final void onResult(boolean z, ResultCode errorCode, String msg) {
                Intrinsics.checkNotNullParameter(errorCode, "errorCode");
                Intrinsics.checkNotNullParameter(msg, "msg");
                callback.onResult(z, errorCode.getValue(), msg);
            }
        });
    }
}
