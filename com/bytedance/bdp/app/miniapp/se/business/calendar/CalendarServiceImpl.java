package com.bytedance.bdp.app.miniapp.se.business.calendar;

import X.C1802920wuN;
import X.C1802930wuO;
import X.C1803000wuV;
import X.C1803030wuY;
import android.app.Activity;
import android.content.ContentResolver;
import android.content.ContentUris;
import android.content.ContentValues;
import android.database.Cursor;
import android.net.Uri;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.bdp.app.miniapp.se.business.calendar.CalendarServiceImpl;
import com.bytedance.bdp.app.miniapp.se.cpapi.handler.calendar.CalendarResultCallback;
import com.bytedance.bdp.appbase.auth.contextservice.AuthorizationService;
import com.bytedance.bdp.appbase.auth.contextservice.callback.AppAuthorizeCallback;
import com.bytedance.bdp.appbase.auth.contextservice.entity.AppPermissionRequest;
import com.bytedance.bdp.appbase.auth.contextservice.entity.AppPermissionResult;
import com.bytedance.bdp.appbase.auth.contextservice.entity.AuthorizeError;
import com.bytedance.bdp.appbase.auth.contextservice.entity.MiniAppPermissions;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.context.service.ContextService;
import com.bytedance.bdp.appbase.context.service.operate.sync.ExtendDataFetchResult;
import com.bytedance.bdp.appbase.util.ResUtils;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.serviceapi.defaults.ui.BdpHostBaseUIService;
import com.bytedance.bdp.serviceapi.defaults.ui.listener.BdpShowModalCallback;
import com.bytedance.bdp.serviceapi.defaults.ui.model.BdpModalConfig;
import com.bytedance.bdp.serviceapi.hostimpl.bpea.BdpBpeaContentProviderService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.timon.calendar.ICalendarEventCallback;
import com.bytedance.timon.calendar.ResultCode;
import com.bytedance.timon.calendar.TimonCalendarManager;
import com.bytedance.timon.calendar.api.ICalendarLogger;
import com.ss.android.ugc.aweme.R;
import java.util.ArrayList;
import java.util.List;
import java.util.TimeZone;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS333S0000000_35;
import kotlin.jvm.internal.ALambdaS309S0300000_35;
import kotlin.jvm.internal.ALambdaS866S0100000_35;
import kotlin.jvm.internal.ALambdaS919S0100000_35;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* loaded from: classes30.dex */
public final class CalendarServiceImpl extends ContextService<BdpAppContext> {
    public static final C1803030wuY Companion = new Object() { // from class: X.0wuY
    };
    public final Lazy a;
    public boolean loaded;
    public final Object lock;

    public static int LIZ(Cursor cursor) {
        if (HeliosOptimize.shouldSkip(104503, cursor)) {
            return cursor.getColumnIndex("_id");
        }
        Object[] objArr = {"_id"};
        if (HeliosOptimize.shouldSkip(104503, cursor, objArr)) {
            return cursor.getColumnIndex("_id");
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(Ljava/lang/String;)I");
        extraInfo.setHashTokenValue(-2029044369);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(104503, "android/database/Cursor", "getColumnIndex", cursor, objArr, "int", extraInfo);
        if (resultPreInvoke.isIntercept()) {
            heliosApiHook.postInvoke(104503, "android/database/Cursor", "getColumnIndex", cursor, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
            return ((Integer) resultPreInvoke.getReturnValue()).intValue();
        }
        int columnIndex = cursor.getColumnIndex("_id");
        heliosApiHook.postInvoke(104503, "android/database/Cursor", "getColumnIndex", cursor, objArr, Integer.valueOf(columnIndex), extraInfo, true);
        return columnIndex;
    }

    public static int LIZIZ(Cursor cursor) {
        if (HeliosOptimize.shouldSkip(104503, cursor)) {
            return cursor.getColumnIndex("_id");
        }
        Object[] objArr = {"_id"};
        if (HeliosOptimize.shouldSkip(104503, cursor, objArr)) {
            return cursor.getColumnIndex("_id");
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(Ljava/lang/String;)I");
        extraInfo.setHashTokenValue(1376967822);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(104503, "android/database/Cursor", "getColumnIndex", cursor, objArr, "int", extraInfo);
        if (resultPreInvoke.isIntercept()) {
            heliosApiHook.postInvoke(104503, "android/database/Cursor", "getColumnIndex", cursor, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
            return ((Integer) resultPreInvoke.getReturnValue()).intValue();
        }
        int columnIndex = cursor.getColumnIndex("_id");
        heliosApiHook.postInvoke(104503, "android/database/Cursor", "getColumnIndex", cursor, objArr, Integer.valueOf(columnIndex), extraInfo, true);
        return columnIndex;
    }

    public final BdpBpeaContentProviderService LIZJ() {
        return (BdpBpeaContentProviderService) this.a.getValue();
    }

    public final long checkCalendarAccount() throws Throwable {
        BdpBpeaContentProviderService bdpBpeaContentProviderServiceLIZJ = LIZJ();
        ContentResolver contentResolver = getAppContext().getApplicationContext().getContentResolver();
        Intrinsics.checkNotNullExpressionValue(contentResolver, "appContext.applicationContext.contentResolver");
        Uri uri = Uri.parse("content://com.android.calendar/calendars");
        Intrinsics.checkNotNullExpressionValue(uri, "parse(CALENDER_URL)");
        Cursor cursorQuery = bdpBpeaContentProviderServiceLIZJ.query(contentResolver, uri, new String[]{"_id"}, "((calendar_displayName = ?) AND (account_name = ?))", new String[]{"字节小程序", "字节小程序"}, null, "bpea-miniapp_query_calendar_account");
        long j = -1;
        Throwable th = null;
        if (cursorQuery == null) {
            CloseableKt.closeFinally(cursorQuery, null);
            return -1L;
        }
        try {
            if (cursorQuery.getCount() > 0) {
                cursorQuery.moveToFirst();
                j = cursorQuery.getLong(LIZIZ(cursorQuery));
            }
            CloseableKt.closeFinally(cursorQuery, null);
            return j;
        } catch (Throwable th2) {
            try {
                CatcherTrace.reportThrowable(th2, "c.b.bd.ap.m.se.bu.cal.CalendarServiceImpl", "chcal4acc1", "java/lang/Throwable", ProfileManager.VERSION);
                try {
                    throw th2;
                } catch (Throwable th3) {
                    th = th3;
                    th = th2;
                    CloseableKt.closeFinally(cursorQuery, th);
                    throw th;
                }
            } catch (Throwable th4) {
                th = th4;
            }
        }
    }

    public final long addCalendarAccount() {
        ContentValues contentValues = new ContentValues();
        contentValues.put("name", "字节小程序");
        contentValues.put("account_name", "字节小程序");
        contentValues.put("account_type", "字节小程序");
        contentValues.put("calendar_displayName", "字节小程序");
        contentValues.put("visible", (Integer) 1);
        contentValues.put("calendar_color", (Integer) (-16776961));
        contentValues.put("calendar_access_level", (Integer) 700);
        contentValues.put("sync_events", (Integer) 1);
        contentValues.put("calendar_timezone", TimeZone.getDefault().getID());
        contentValues.put("ownerAccount", "字节小程序");
        contentValues.put("canOrganizerRespond", (Integer) 0);
        Uri calendarUri = Uri.parse("content://com.android.calendar/calendars").buildUpon().appendQueryParameter("caller_is_syncadapter", "true").appendQueryParameter("account_name", "字节小程序").appendQueryParameter("account_type", "字节小程序").build();
        BdpBpeaContentProviderService bdpBpeaContentProviderServiceLIZJ = LIZJ();
        ContentResolver contentResolver = getAppContext().getApplicationContext().getContentResolver();
        Intrinsics.checkNotNullExpressionValue(contentResolver, "appContext.applicationContext.contentResolver");
        Intrinsics.checkNotNullExpressionValue(calendarUri, "calendarUri");
        Uri uriInsert = bdpBpeaContentProviderServiceLIZJ.insert(contentResolver, calendarUri, contentValues, "bpea-miniapp_insert_calendar_account");
        if (uriInsert == null) {
            return -1L;
        }
        return ContentUris.parseId(uriInsert);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CalendarServiceImpl(BdpAppContext appContext) {
        super(appContext);
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        TimonCalendarManager timonCalendarManager = TimonCalendarManager.INSTANCE;
        timonCalendarManager.init(appContext.getApplicationContext());
        timonCalendarManager.registerRequestPermissionInvoker(new ALambdaS919S0100000_35(this, 94));
        timonCalendarManager.registerCalendarLogger(new ICalendarLogger() { // from class: X.0wuW
            @Override // com.bytedance.timon.calendar.api.ICalendarLogger
            public final void log(String eventName, JSONObject jSONObject, Throwable th) {
                Intrinsics.checkNotNullParameter(eventName, "eventName");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("timon calendar logger: eventName=");
                sb.append(eventName);
                sb.append(";eventParams=");
                sb.append(jSONObject);
                sb.append(";throwable=");
                sb.append(th);
                BdpLogger.i("CalendarServiceImpl", StringBuilderCache.release(sb));
            }
        });
        this.lock = new Object();
        this.a = LazyKt__LazyJVMKt.lazy(AFLambdaS333S0000000_35.get$arr$(47));
    }

    public final void checkCalendarEvent(C1802920wuN paramParser, CalendarResultCallback calendarResultCallback) {
        Intrinsics.checkNotNullParameter(paramParser, "paramParser");
        requestPermissionListAndDoInvoke(new ALambdaS309S0300000_35(this, paramParser, calendarResultCallback, 3), calendarResultCallback);
    }

    public final void deleteCalendarEvent(C1802930wuO paramParser, final CalendarResultCallback calendarResultCallback) {
        Intrinsics.checkNotNullParameter(paramParser, "paramParser");
        requestPermissionListAndDoInvoke(new ALambdaS309S0300000_35(this, paramParser, calendarResultCallback, 4), new CalendarResultCallback() { // from class: X.0wuE
            @Override // com.bytedance.bdp.app.miniapp.se.cpapi.handler.calendar.CalendarResultCallback
            public final void LIZIZ(Boolean bool, Boolean bool2) {
            }

            @Override // com.bytedance.bdp.app.miniapp.se.cpapi.handler.calendar.CalendarResultCallback
            public final void LIZ(String msg) {
                Intrinsics.checkNotNullParameter(msg, "msg");
                CalendarResultCallback calendarResultCallback2 = calendarResultCallback;
                if (calendarResultCallback2 != null) {
                    calendarResultCallback2.LIZJ(CalendarResultCallback.CalendarError.SYSTEM_AUTH_DENY);
                }
            }

            @Override // com.bytedance.bdp.app.miniapp.se.cpapi.handler.calendar.CalendarResultCallback
            public final void LIZJ(CalendarResultCallback.CalendarError error) {
                Intrinsics.checkNotNullParameter(error, "error");
                CalendarResultCallback calendarResultCallback2 = calendarResultCallback;
                if (calendarResultCallback2 != null) {
                    calendarResultCallback2.LIZJ(CalendarResultCallback.CalendarError.SYSTEM_AUTH_DENY);
                }
            }
        });
    }

    public final void realDeleteCalendarEventV2(String str, final CalendarResultCallback calendarResultCallback) {
        TimonCalendarManager.INSTANCE.deleteEvent(getAppContext().getApplicationContext(), str, new ICalendarEventCallback() { // from class: X.0wuT
            @Override // com.bytedance.timon.calendar.ICalendarEventCallback
            public final void onResult(boolean z, ResultCode errorCode, String msg) {
                Intrinsics.checkNotNullParameter(errorCode, "errorCode");
                Intrinsics.checkNotNullParameter(msg, "msg");
                switch (C21283918Aw.LIZ[errorCode.ordinal()]) {
                    case 1:
                        CalendarResultCallback calendarResultCallback2 = calendarResultCallback;
                        if (calendarResultCallback2 != null) {
                            calendarResultCallback2.LIZIZ(null, null);
                            break;
                        }
                        break;
                    case 2:
                        CalendarResultCallback calendarResultCallback3 = calendarResultCallback;
                        if (calendarResultCallback3 != null) {
                            calendarResultCallback3.LIZJ(CalendarResultCallback.CalendarError.DELETE_EVENT_FAIL);
                            break;
                        }
                        break;
                    case 3:
                        CalendarResultCallback calendarResultCallback4 = calendarResultCallback;
                        if (calendarResultCallback4 != null) {
                            calendarResultCallback4.LIZJ(CalendarResultCallback.CalendarError.SYSTEM_AUTH_DENY);
                            break;
                        }
                        break;
                    case 4:
                        CalendarResultCallback calendarResultCallback5 = calendarResultCallback;
                        if (calendarResultCallback5 != null) {
                            calendarResultCallback5.LIZJ(CalendarResultCallback.CalendarError.DELETE_EVENT_FAIL);
                            break;
                        }
                        break;
                    case 5:
                        CalendarResultCallback calendarResultCallback6 = calendarResultCallback;
                        if (calendarResultCallback6 != null) {
                            calendarResultCallback6.LIZJ(CalendarResultCallback.CalendarError.CREATE_ACCOUNT_FAIL);
                            break;
                        }
                        break;
                    case 6:
                        CalendarResultCallback calendarResultCallback7 = calendarResultCallback;
                        if (calendarResultCallback7 != null) {
                            calendarResultCallback7.LIZJ(CalendarResultCallback.CalendarError.NOTHING_CAN_DELETE);
                            break;
                        }
                        break;
                    case 7:
                        CalendarResultCallback calendarResultCallback8 = calendarResultCallback;
                        if (calendarResultCallback8 != null) {
                            calendarResultCallback8.LIZJ(CalendarResultCallback.CalendarError.DELETE_EVENT_FAIL);
                            break;
                        }
                        break;
                    case 8:
                        CalendarResultCallback calendarResultCallback9 = calendarResultCallback;
                        if (calendarResultCallback9 != null) {
                            calendarResultCallback9.LIZJ(CalendarResultCallback.CalendarError.SYSTEM_AUTH_DENY);
                            break;
                        }
                        break;
                }
            }
        });
    }

    public final void requestPermissionListAndDoInvoke(final Function0<Unit> function0, final CalendarResultCallback calendarResultCallback) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(MiniAppPermissions.CALENDAR);
        AppPermissionRequest.RequestExtra.Builder builder = new AppPermissionRequest.RequestExtra.Builder();
        builder.setAutoSystemAuth(true);
        builder.setNeedAuthPrivacyScopes(CollectionsKt__CollectionsJVMKt.listOf(7));
        ((AuthorizationService) getAppContext().getService(AuthorizationService.class)).getAuthorizeManager().requestBdpAppPermission(new AppPermissionRequest(arrayList, builder.build()), new AppAuthorizeCallback() { // from class: X.0wnT
            @Override // com.bytedance.bdp.appbase.auth.contextservice.callback.AppAuthorizeCallback
            public final void onFail(ExtendDataFetchResult<AppPermissionResult, AuthorizeError> result) {
                Intrinsics.checkNotNullParameter(result, "result");
                if (result.isPrivacyScopeBeyondError()) {
                    CalendarResultCallback calendarResultCallback2 = calendarResultCallback;
                    if (calendarResultCallback2 != null) {
                        calendarResultCallback2.LIZJ(CalendarResultCallback.CalendarError.PRIVACY_SCOPE_BEYOND);
                        return;
                    }
                    return;
                }
                if (result.isPrivacyAuthDeny()) {
                    CalendarResultCallback calendarResultCallback3 = calendarResultCallback;
                    if (calendarResultCallback3 == null) {
                        return;
                    }
                    calendarResultCallback3.LIZJ(CalendarResultCallback.CalendarError.PRIVACY_AUTH_DENY);
                    return;
                }
                CalendarResultCallback calendarResultCallback4 = calendarResultCallback;
                if (calendarResultCallback4 == null) {
                    return;
                }
                String errMsg = result.getErrMsg();
                if (errMsg == null) {
                    errMsg = "auth fail";
                }
                calendarResultCallback4.LIZ(errMsg);
            }

            @Override // com.bytedance.bdp.appbase.auth.contextservice.callback.AppAuthorizeCallback
            public final void onGranted(AppPermissionResult result) {
                Intrinsics.checkNotNullParameter(result, "result");
                function0.invoke();
                List<AppPermissionResult.ResultEntity> list = result.authResult;
                CalendarServiceImpl calendarServiceImpl = this;
                for (AppPermissionResult.ResultEntity resultEntity : list) {
                    if (resultEntity.appAuthResult.isFirstAuth) {
                        ((AuthorizationService) calendarServiceImpl.getAppContext().getService(AuthorizationService.class)).getAuthorizeEventManager().reportAppPermissionSuccess(resultEntity.permission.getPermissionId());
                    }
                }
            }

            @Override // com.bytedance.bdp.appbase.auth.contextservice.callback.AppAuthorizeCallback
            public final void onDenied(AppPermissionResult result) {
                Intrinsics.checkNotNullParameter(result, "result");
                List<AppPermissionResult.ResultEntity> list = result.authResult;
                if (!list.isEmpty()) {
                    AppPermissionResult.ResultEntity resultEntity = list.get(list.size() - 1);
                    AppPermissionResult.AppAuthResult appAuthResult = resultEntity.appAuthResult;
                    boolean z = appAuthResult.isFirstAuth;
                    if (!appAuthResult.isGranted) {
                        CalendarResultCallback calendarResultCallback2 = calendarResultCallback;
                        if (calendarResultCallback2 != null) {
                            calendarResultCallback2.LIZJ(CalendarResultCallback.CalendarError.AUTH_DENY);
                        }
                        if (z) {
                            ((AuthorizationService) this.getAppContext().getService(AuthorizationService.class)).getAuthorizeEventManager().reportAppPermissionAuthDeny(resultEntity.permission.getPermissionId());
                            return;
                        }
                        return;
                    }
                    CalendarResultCallback calendarResultCallback3 = calendarResultCallback;
                    if (calendarResultCallback3 != null) {
                        calendarResultCallback3.LIZJ(CalendarResultCallback.CalendarError.SYSTEM_AUTH_DENY);
                    }
                    if (!z) {
                        return;
                    }
                    ((AuthorizationService) this.getAppContext().getService(AuthorizationService.class)).getAuthorizeEventManager().reportAppPermissionSystemAuthDeny(resultEntity.permission.getPermissionId());
                    return;
                }
                CalendarResultCallback calendarResultCallback4 = calendarResultCallback;
                if (calendarResultCallback4 == null) {
                    return;
                }
                calendarResultCallback4.LIZ("auth error");
            }
        }, "bpea-miniapp_CalendarServiceImpl_permission");
    }

    public final void addCalendarEvent(final C1803000wuV paramParser, final CalendarResultCallback calendarResultCallback) {
        final boolean z;
        Unit unit;
        int i;
        Intrinsics.checkNotNullParameter(paramParser, "paramParser");
        String str = paramParser.LIZIZ;
        Intrinsics.checkNotNullExpressionValue(str, "paramParser.title");
        Long l = paramParser.LIZJ;
        Intrinsics.checkNotNullExpressionValue(l, "paramParser.startTime");
        long jLongValue = l.longValue();
        Long l2 = paramParser.LIZLLL;
        Intrinsics.checkNotNullExpressionValue(l2, "paramParser.endTime");
        final String targetEventIdV2 = getTargetEventIdV2(str, jLongValue, l2.longValue());
        if (targetEventIdV2 != null) {
            if (TimonCalendarManager.INSTANCE.readEventByEventId(targetEventIdV2) != null) {
                z = true;
            } else {
                z = false;
            }
            Activity currentActivity = getAppContext().getCurrentActivity();
            if (currentActivity != null) {
                if (z) {
                    i = R.string.__res_0x7f110c8c;
                } else {
                    i = R.string.__res_0x7f110c8a;
                }
                String popupTitle = ResUtils.getString(i);
                Intrinsics.checkNotNullExpressionValue(popupTitle, "popupTitle");
                String str2 = paramParser.LIZIZ;
                Intrinsics.checkNotNullExpressionValue(str2, "paramParser.title");
                Long l3 = paramParser.LIZJ;
                Intrinsics.checkNotNullExpressionValue(l3, "paramParser.startTime");
                long jLongValue2 = l3.longValue();
                Long l4 = paramParser.LIZLLL;
                Intrinsics.checkNotNullExpressionValue(l4, "paramParser.endTime");
                popupWindowAndAction(currentActivity, popupTitle, generateContent(currentActivity, str2, jLongValue2, l4.longValue()), new Function0<Unit>() { // from class: com.bytedance.bdp.app.miniapp.se.business.calendar.CalendarServiceImpl$startAddCalendarEventV2$1$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
                    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
                    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
                    java.lang.NullPointerException
                     */
                    /* JADX WARN: Removed duplicated region for block: B:23:0x00b8  */
                    /* JADX WARN: Removed duplicated region for block: B:54:0x01dd  */
                    @Override // kotlin.jvm.functions.Function0
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct add '--show-bad-code' argument
                    */
                    public /* bridge */ /* synthetic */ kotlin.Unit invoke() {
                        /*
                            Method dump skipped, instructions count: 516
                            To view this dump add '--comments-level debug' option
                        */
                        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.bdp.app.miniapp.se.business.calendar.CalendarServiceImpl$startAddCalendarEventV2$1$1.invoke():java.lang.Object");
                    }
                }, new ALambdaS866S0100000_35(calendarResultCallback, 98), calendarResultCallback);
                unit = Unit.INSTANCE;
            } else {
                if (calendarResultCallback == null) {
                    return;
                }
                calendarResultCallback.LIZJ(CalendarResultCallback.CalendarError.GET_APPLICATION_FAIL);
                unit = Unit.INSTANCE;
            }
            if (unit != null) {
                return;
            }
        }
        if (calendarResultCallback != null) {
            calendarResultCallback.LIZJ(CalendarResultCallback.CalendarError.ADD_EVENT_FAIL);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x0114  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void startCheckCalendar(X.C1802920wuN r21, com.bytedance.bdp.app.miniapp.se.cpapi.handler.calendar.CalendarResultCallback r22) {
        /*
            Method dump skipped, instructions count: 287
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.bdp.app.miniapp.se.business.calendar.CalendarServiceImpl.startCheckCalendar(X.0wuN, com.bytedance.bdp.app.miniapp.se.cpapi.handler.calendar.CalendarResultCallback):void");
    }

    public final String getTargetEventIdV2(String str, long j, long j2) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(j);
        sb.append(j2);
        sb.append(StringsKt__StringsKt.trim((CharSequence) str).toString());
        String strRelease = StringBuilderCache.release(sb);
        if (!(!StringsKt__StringsKt.isBlank(strRelease))) {
            return null;
        }
        return strRelease;
    }

    public final boolean deleteCalendarEventById(long j, long[] jArr, CalendarResultCallback calendarResultCallback) {
        String[] strArr = {String.valueOf(j), ""};
        boolean z = true;
        for (long j2 : jArr) {
            strArr[1] = String.valueOf(j2);
            BdpBpeaContentProviderService bdpBpeaContentProviderServiceLIZJ = LIZJ();
            ContentResolver contentResolver = getAppContext().getApplicationContext().getContentResolver();
            Intrinsics.checkNotNullExpressionValue(contentResolver, "appContext.applicationContext.contentResolver");
            Uri uri = Uri.parse("content://com.android.calendar/events");
            Intrinsics.checkNotNullExpressionValue(uri, "parse(CALENDER_EVENT_URL)");
            if (bdpBpeaContentProviderServiceLIZJ.delete(contentResolver, uri, "((calendar_id = ?) AND (_id = ?))", strArr, "bpea-miniapp_delete_calendar_event") == -1) {
                z = false;
            }
        }
        if (z) {
            if (calendarResultCallback != null) {
                calendarResultCallback.LIZIZ(null, null);
            }
        } else if (calendarResultCallback != null) {
            calendarResultCallback.LIZJ(CalendarResultCallback.CalendarError.DELETE_EVENT_FAIL);
            return z;
        }
        return z;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:28:0x01d5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void realAddCalendarEvent(long r13, X.C1803000wuV r15, com.bytedance.bdp.app.miniapp.se.cpapi.handler.calendar.CalendarResultCallback r16) {
        /*
            Method dump skipped, instructions count: 616
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.bdp.app.miniapp.se.business.calendar.CalendarServiceImpl.realAddCalendarEvent(long, X.0wuV, com.bytedance.bdp.app.miniapp.se.cpapi.handler.calendar.CalendarResultCallback):void");
    }

    public final View generateContent(Activity activity, String str, long j, long j2) {
        long j3 = 1000;
        CalendarTool calendarTool = new CalendarTool(j * j3, j2 * j3);
        View rootView = LayoutInflater.from(activity).inflate(R.layout.__res_0x7f0d24e5, (ViewGroup) null);
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.c0o);
        Object value = calendarTool.LIZJ.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "<get-startYearMonthDay>(...)");
        textView.setText((String) value);
        TextView textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.c0n);
        Object value2 = calendarTool.LJFF.getValue();
        Intrinsics.checkNotNullExpressionValue(value2, "<get-endYearMonthDay>(...)");
        textView2.setText((String) value2);
        ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.c0p)).setText(str);
        Intrinsics.checkNotNullExpressionValue(rootView, "rootView");
        return rootView;
    }

    public final void popupWindowAndAction(Activity activity, String str, View view, final Function0<Unit> function0, final Function0<Unit> function02, CalendarResultCallback calendarResultCallback) {
        BdpModalConfig.Builder builder = new BdpModalConfig.Builder();
        builder.setParams(null);
        builder.setTitle(str);
        builder.setTitleSize(18);
        builder.setTitleBold(true);
        builder.showCancel(true);
        builder.cancelable(true);
        builder.setCancelText(ResUtils.getString(R.string.bdpapp_m_micro_apk_cancel));
        builder.setConfirmText(ResUtils.getString(R.string.bdpapp_m_micro_apk_confirm));
        BdpModalConfig bdpModalConfigBuild = builder.build();
        synchronized (this.lock) {
            if (!this.loaded) {
                this.loaded = true;
                this.lock.notifyAll();
                ((BdpHostBaseUIService) BdpManager.getInst().getService(BdpHostBaseUIService.class)).showDialog(activity, bdpModalConfigBuild, view, new BdpShowModalCallback() { // from class: X.0wrQ
                    @Override // com.bytedance.bdp.serviceapi.defaults.ui.listener.BdpShowModalCallback
                    public final /* synthetic */ void onConfirmClickWithContent(String str2) {
                        BdpShowModalCallback.CC.$default$onConfirmClickWithContent(this, str2);
                    }

                    @Override // com.bytedance.bdp.serviceapi.defaults.ui.listener.BdpShowModalCallback
                    public final /* synthetic */ void onShow() {
                        BdpShowModalCallback.CC.$default$onShow(this);
                    }

                    @Override // com.bytedance.bdp.serviceapi.defaults.ui.listener.BdpShowModalCallback
                    public final void onCancelClick() {
                        function02.invoke();
                        CalendarServiceImpl calendarServiceImpl = this;
                        synchronized (calendarServiceImpl.lock) {
                            calendarServiceImpl.loaded = false;
                            calendarServiceImpl.lock.notifyAll();
                        }
                    }

                    @Override // com.bytedance.bdp.serviceapi.defaults.ui.listener.BdpShowModalCallback
                    public final void onConfirmClick() {
                        function0.invoke();
                        CalendarServiceImpl calendarServiceImpl = this;
                        synchronized (calendarServiceImpl.lock) {
                            calendarServiceImpl.loaded = false;
                            calendarServiceImpl.lock.notifyAll();
                        }
                    }
                });
            } else {
                BdpLogger.i("CalendarServiceImpl", "invoke is too frequently");
                if (calendarResultCallback != null) {
                    calendarResultCallback.LIZJ(CalendarResultCallback.CalendarError.INVOKE_FREQUENTLY);
                }
                this.lock.notifyAll();
            }
        }
    }
}
