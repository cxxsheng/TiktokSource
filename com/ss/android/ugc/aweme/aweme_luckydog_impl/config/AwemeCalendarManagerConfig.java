package com.ss.android.ugc.aweme.aweme_luckydog_impl.config;

import X.C21312118Ls;
import X.InterfaceC21308518Ki;
import X.InterfaceC21308618Kj;
import android.app.Application;
import android.content.Context;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.timon.calendar.EventRecord;
import com.bytedance.timon.calendar.ResultCode;
import com.bytedance.timon.calendar.TimonCalendarManager;
import com.bytedance.timon.calendar.impl.TimonCalendarImpl;
import com.bytedance.ug.sdk.luckycat.api.depend.SDKEventRecord;
import com.google.gson.Gson;
import com.google.gson.JsonSyntaxException;
import com.ss.android.agilelogger.ALog;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.TypeCastException;
import kotlin.jvm.internal.ALambdaS909S0100000_25;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public final class AwemeCalendarManagerConfig implements InterfaceC21308518Ki {
    public static final /* synthetic */ int LIZ = 0;

    @Override // X.InterfaceC21308518Ki
    public final boolean LJFF(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        TimonCalendarManager.INSTANCE.getClass();
        return TimonCalendarManager.LIZ(context);
    }

    public AwemeCalendarManagerConfig(Application application) {
        Intrinsics.checkNotNullParameter(application, "application");
        ALog.i("AwemeCalendarManagerConfig", "init");
        TimonCalendarManager timonCalendarManager = TimonCalendarManager.INSTANCE;
        timonCalendarManager.init(application);
        timonCalendarManager.registerRequestPermissionInvoker(new ALambdaS909S0100000_25(this, 50));
    }

    @Override // X.InterfaceC21308518Ki
    public final SDKEventRecord LIZ(String eventId) {
        Intrinsics.checkNotNullParameter(eventId, "eventId");
        EventRecord eventByEventId = TimonCalendarManager.INSTANCE.readEventByEventId(eventId);
        if (eventByEventId != null) {
            return LJI(eventByEventId);
        }
        return null;
    }

    @Override // X.InterfaceC21308518Ki
    public final List<SDKEventRecord> LIZLLL(String title) {
        Intrinsics.checkNotNullParameter(title, "title");
        ArrayList arrayList = new ArrayList();
        TimonCalendarManager.INSTANCE.getClass();
        Iterator it = TimonCalendarManager.LIZIZ(title).iterator();
        while (it.hasNext()) {
            arrayList.add(LJI((EventRecord) it.next()));
        }
        return arrayList;
    }

    public static SDKEventRecord LJI(EventRecord eventRecord) {
        SDKEventRecord sDKEventRecord = new SDKEventRecord();
        sDKEventRecord.LJJII(eventRecord.getStartTime());
        sDKEventRecord.LJIJ(eventRecord.getEndTime());
        sDKEventRecord.LJJIII(eventRecord.getTitle());
        sDKEventRecord.LJIIZILJ(eventRecord.getDescription());
        sDKEventRecord.LJIILJJIL(eventRecord.getAlarmMinutes());
        sDKEventRecord.LJIJI(eventRecord.getEventId());
        sDKEventRecord.LJIJJ(eventRecord.LIZLLL());
        sDKEventRecord.LJIILLIIL(eventRecord.LIZIZ());
        sDKEventRecord.LJIJJLI(eventRecord.LJIIIIZZ());
        sDKEventRecord.LJJIFFI(eventRecord.LJII());
        sDKEventRecord.LJJ(eventRecord.LJFF());
        sDKEventRecord.LJJI(eventRecord.LJI());
        sDKEventRecord.LJIL(eventRecord.LJ());
        sDKEventRecord.LJIILL(eventRecord.LIZ());
        return sDKEventRecord;
    }

    @Override // X.InterfaceC21308518Ki
    public final List<SDKEventRecord> LJ(String title) {
        ArrayList arrayList;
        boolean z;
        Intrinsics.checkNotNullParameter(title, "title");
        ArrayList arrayList2 = new ArrayList();
        TimonCalendarManager.INSTANCE.getClass();
        TimonCalendarImpl timonCalendarImpl = TimonCalendarImpl.LJ;
        try {
            arrayList = new ArrayList();
            if (title.length() != 0) {
                z = false;
            } else {
                z = true;
            }
            if (!z) {
                for (Map.Entry<String, ?> entry : TimonCalendarImpl.LIZ.getAll().entrySet()) {
                    if (!Intrinsics.areEqual(entry.getKey(), "timon_calendar_id")) {
                        Gson gson = new Gson();
                        Object value = entry.getValue();
                        if (value != null) {
                            EventRecord eventRecord = (EventRecord) GsonProtectorUtils.fromJson(gson, (String) value, EventRecord.class);
                            if (Intrinsics.areEqual(eventRecord.getTitle(), title)) {
                                arrayList.add(eventRecord);
                            }
                        } else {
                            throw new TypeCastException("null cannot be cast to non-null type kotlin.String");
                        }
                    }
                }
                Long l = TimonCalendarImpl.LIZLLL;
                String strLIZJ = TimonCalendarImpl.LIZJ();
                timonCalendarImpl.getClass();
                TimonCalendarImpl.LIZLLL("readEventByEqualsTitle", l, strLIZJ, null, 1, null, null, null);
            }
        } catch (JsonSyntaxException e) {
            CatcherTrace.reportThrowable(e, "c.b.tim.cal.im.TimonCalendarImpl", "readEventByEqualsTitle$permission_keeper_calendar_release", "com/google/gson/JsonSyntaxException", ProfileManager.VERSION);
            TimonCalendarImpl.LIZLLL("readEventByEqualsTitle", TimonCalendarImpl.LIZLLL, TimonCalendarImpl.LIZJ(), null, 0, Integer.valueOf(ResultCode.Unknown.getValue()), e.getMessage(), e);
            arrayList = new ArrayList();
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(LJI((EventRecord) it.next()));
        }
        return arrayList2;
    }

    @Override // X.InterfaceC21308518Ki
    public final void LIZJ(Context context, String eventId, InterfaceC21308618Kj callback) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(eventId, "eventId");
        Intrinsics.checkNotNullParameter(callback, "callback");
        TimonCalendarManager.INSTANCE.deleteEvent(context, eventId, new C21312118Ls(callback));
    }

    @Override // X.InterfaceC21308518Ki
    public final void LIZIZ(Context context, SDKEventRecord event, InterfaceC21308618Kj callBack) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(callBack, "callBack");
        TimonCalendarManager timonCalendarManager = TimonCalendarManager.INSTANCE;
        EventRecord eventRecord = new EventRecord();
        eventRecord.setStartTime(event.LJIIJJI());
        eventRecord.setEndTime(event.LJ());
        eventRecord.setTitle(event.LJIIL());
        eventRecord.setDescription(event.LIZLLL());
        eventRecord.setAlarmMinutes(event.LIZ());
        eventRecord.setEventId(event.LJFF());
        eventRecord.setLocation(event.LJI());
        eventRecord.setAppUrl(event.LIZJ());
        eventRecord.setRepeat(event.LJIILIIL());
        eventRecord.setScheduledWeekDays(event.LJIIJ());
        eventRecord.setRepeatFrequency(event.LJIIIIZZ());
        eventRecord.setRepeatInterval(event.LJIIIZ());
        eventRecord.setRepeatCount(event.LJII());
        eventRecord.setAllDay(event.LIZIZ());
        timonCalendarManager.insertOrUpdate(context, eventRecord, new C21312118Ls(callBack));
    }
}
