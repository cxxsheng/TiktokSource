package com.bytedance.timon.calendar;

import android.content.Context;
import androidx.core.content.ContextCompat;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.timon.calendar.ResultCode;
import com.bytedance.timon.calendar.api.ICalendarLogger;
import com.bytedance.timon.calendar.impl.TimonCalendarImpl;
import com.google.gson.Gson;
import com.google.gson.JsonSyntaxException;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.TypeCastException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes40.dex */
public final class TimonCalendarManager {
    public static final TimonCalendarManager INSTANCE = new TimonCalendarManager();
    public static Function1<? super PermissionRequestHandler, Unit> LIZ;

    public final void registerCalendarLogger(ICalendarLogger iCalendarLogger) {
        TimonCalendarImpl.LIZIZ = iCalendarLogger;
    }

    public final void registerRequestPermissionInvoker(Function1<? super PermissionRequestHandler, Unit> function1) {
        LIZ = function1;
    }

    public final void init(Context context) {
        TimonCalendarImpl.LIZ.LJ(context);
    }

    public static boolean LIZ(Context context) {
        if (ContextCompat.checkSelfPermission(context, "android.permission.WRITE_CALENDAR") == 0) {
            return true;
        }
        return false;
    }

    public final EventRecord readEventByEventId(String str) {
        TimonCalendarImpl timonCalendarImpl = TimonCalendarImpl.LJ;
        try {
            if (str.length() != 0) {
                EventRecord eventRecord = (EventRecord) GsonProtectorUtils.fromJson(new Gson(), TimonCalendarImpl.LIZ.getString(str), EventRecord.class);
                Long l = TimonCalendarImpl.LIZLLL;
                String strLIZJ = TimonCalendarImpl.LIZJ();
                timonCalendarImpl.getClass();
                TimonCalendarImpl.LIZLLL("readEventByEventId", l, strLIZJ, str, 1, null, null, null);
                return eventRecord;
            }
            return null;
        } catch (JsonSyntaxException e) {
            CatcherTrace.reportThrowable(e, "c.b.tim.cal.im.TimonCalendarImpl", "readEventByEventId$permission_keeper_calendar_release", "com/google/gson/JsonSyntaxException", ProfileManager.VERSION);
            TimonCalendarImpl.LIZLLL("readEventByEventId", TimonCalendarImpl.LIZLLL, TimonCalendarImpl.LIZJ(), str, 0, Integer.valueOf(ResultCode.Unknown.getValue()), e.getMessage(), e);
            return null;
        }
    }

    public static List LIZIZ(String str) {
        boolean z;
        TimonCalendarImpl timonCalendarImpl = TimonCalendarImpl.LJ;
        try {
            ArrayList arrayList = new ArrayList();
            if (str.length() != 0) {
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
                            String title = eventRecord.getTitle();
                            if (title != null && StringsKt__StringsKt.contains$default((CharSequence) title, (CharSequence) str, false, 2, (Object) null)) {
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
                TimonCalendarImpl.LIZLLL("readEventByContainsTitle", l, strLIZJ, null, 1, null, null, null);
                return arrayList;
            }
            return arrayList;
        } catch (JsonSyntaxException e) {
            CatcherTrace.reportThrowable(e, "c.b.tim.cal.im.TimonCalendarImpl", "readEventByContainsTitle$permission_keeper_calendar_release", "com/google/gson/JsonSyntaxException", ProfileManager.VERSION);
            TimonCalendarImpl.LIZLLL("readEventByContainsTitle", TimonCalendarImpl.LIZLLL, TimonCalendarImpl.LIZJ(), null, 0, Integer.valueOf(ResultCode.Unknown.getValue()), e.getMessage(), e);
            return new ArrayList();
        }
    }

    public final void deleteEvent(final Context context, final String str, final ICalendarEventCallback iCalendarEventCallback) {
        if (LIZ(context)) {
            TimonCalendarImpl.LJ.LJFF(context, str, iCalendarEventCallback, 1);
            return;
        }
        Function1<? super PermissionRequestHandler, Unit> function1 = LIZ;
        if (function1 != null) {
            function1.invoke(new PermissionRequestHandler() { // from class: X.18Lu
                @Override // com.bytedance.timon.calendar.PermissionRequestHandler
                public final void onPermissionDenied() {
                    iCalendarEventCallback.onResult(false, ResultCode.NoPermission, "user denied WRITE_CALENDAR permission");
                }

                @Override // com.bytedance.timon.calendar.PermissionRequestHandler
                public final void onPermissionGranted(String[] strArr) {
                    TimonCalendarImpl.LJ.LJFF(context, str, iCalendarEventCallback, 1);
                }
            });
        } else {
            iCalendarEventCallback.onResult(false, ResultCode.NoRequestPermissionInvoker, "no register request permission invoker");
        }
    }

    public final void insertOrUpdate(final Context context, final EventRecord eventRecord, final ICalendarEventCallback iCalendarEventCallback) {
        if (LIZ(context)) {
            TimonCalendarImpl.LJ.LIZ(context, eventRecord, iCalendarEventCallback);
            return;
        }
        Function1<? super PermissionRequestHandler, Unit> function1 = LIZ;
        if (function1 != null) {
            function1.invoke(new PermissionRequestHandler() { // from class: X.18Lt
                @Override // com.bytedance.timon.calendar.PermissionRequestHandler
                public final void onPermissionDenied() {
                    iCalendarEventCallback.onResult(false, ResultCode.NoPermission, "user denied WRITE_CALENDAR permission");
                }

                @Override // com.bytedance.timon.calendar.PermissionRequestHandler
                public final void onPermissionGranted(String[] strArr) {
                    TimonCalendarImpl.LJ.LIZ(context, eventRecord, iCalendarEventCallback);
                }
            });
        } else {
            iCalendarEventCallback.onResult(false, ResultCode.NoRequestPermissionInvoker, "no register request permission invoker");
        }
    }
}
