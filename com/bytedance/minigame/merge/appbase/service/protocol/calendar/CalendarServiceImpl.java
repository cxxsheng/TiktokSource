package com.bytedance.minigame.merge.appbase.service.protocol.calendar;

import X.C482310Ip0;
import com.byted.mgl.merge.service.util.privacy.PrivacyTokenUtil;
import com.bytedance.bdp.appbase.auth.contextservice.AuthorizationService;
import com.bytedance.bdp.appbase.auth.contextservice.callback.AppAuthorizeCallback;
import com.bytedance.bdp.appbase.auth.contextservice.entity.AppPermissionRequest;
import com.bytedance.bdp.appbase.auth.contextservice.entity.AppPermissionResult;
import com.bytedance.bdp.appbase.auth.contextservice.entity.AuthorizeError;
import com.bytedance.bdp.appbase.auth.contextservice.entity.MiniGamePermissions;
import com.bytedance.bdp.appbase.auth.contextservice.manager.AuthorizeManager;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.context.service.ContextService;
import com.bytedance.bdp.appbase.context.service.operate.sync.ExtendDataFetchResult;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.merge.cpapi.impl.handler.calendar.AbsAddCalendarApiHandler;
import com.bytedance.minigame.merge.cpapi.impl.handler.calendar.CalendarResultCallback;
import com.bytedance.timon.calendar.Frequency;
import com.bytedance.timon.calendar.TimonCalendarManager;
import com.bytedance.timon.calendar.api.ICalendarLogger;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS919S0100000_35;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* loaded from: classes30.dex */
public final class CalendarServiceImpl extends ContextService<BdpAppContext> {
    public static final Companion Companion = new Companion();

    public static final class Companion {
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CalendarServiceImpl(BdpAppContext context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        TimonCalendarManager timonCalendarManager = TimonCalendarManager.INSTANCE;
        timonCalendarManager.init(getAppContext().getApplicationContext());
        timonCalendarManager.registerRequestPermissionInvoker(new ALambdaS919S0100000_35(this, 112));
        timonCalendarManager.registerCalendarLogger(new ICalendarLogger() { // from class: com.bytedance.minigame.merge.appbase.service.protocol.calendar.CalendarServiceImpl.2
            @Override // com.bytedance.timon.calendar.api.ICalendarLogger
            public void log(String eventName, JSONObject jSONObject, Throwable th) {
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
    }

    public final void requestPermission(final Function0<Unit> function0, final CalendarResultCallback calendarResultCallback) {
        AuthorizeManager authorizeManager = ((AuthorizationService) getAppContext().getService(AuthorizationService.class)).getAuthorizeManager();
        ArrayList arrayList = new ArrayList();
        arrayList.add(MiniGamePermissions.CALENDAR_EVENT);
        AppPermissionRequest.RequestExtra.Builder builder = new AppPermissionRequest.RequestExtra.Builder();
        builder.setApiName("addCalendar");
        builder.setAutoSystemAuth(true);
        authorizeManager.requestBdpAppPermission(new AppPermissionRequest(arrayList, builder.build()), new AppAuthorizeCallback() { // from class: com.bytedance.minigame.merge.appbase.service.protocol.calendar.CalendarServiceImpl.requestPermission.1
            @Override // com.bytedance.bdp.appbase.auth.contextservice.callback.AppAuthorizeCallback
            public void onGranted(AppPermissionResult result) {
                Intrinsics.checkNotNullParameter(result, "result");
                function0.invoke();
            }

            @Override // com.bytedance.bdp.appbase.auth.contextservice.callback.AppAuthorizeCallback
            public void onDenied(AppPermissionResult result) {
                Intrinsics.checkNotNullParameter(result, "result");
                C482310Ip0.LJIILJJIL(this.getAppContext(), "denied");
                calendarResultCallback.onFail(CalendarResultCallback.CalendarError.AUTH_DENY);
            }

            @Override // com.bytedance.bdp.appbase.auth.contextservice.callback.AppAuthorizeCallback
            public void onFail(ExtendDataFetchResult<AppPermissionResult, AuthorizeError> result) {
                Intrinsics.checkNotNullParameter(result, "result");
                C482310Ip0.LJIILJJIL(this.getAppContext(), "fail");
                calendarResultCallback.onFail(CalendarResultCallback.CalendarError.AUTH_DENY);
            }
        }, PrivacyTokenUtil.INSTANCE.getPermitToken("pe.a_c.engine"));
    }

    public final String getRepeatTimeRrule(String str, CalendarTool calendarTool) {
        switch (str.hashCode()) {
            case 99228:
                if (!str.equals("day")) {
                    return null;
                }
                return Frequency.DAILY.getValue();
            case 3645428:
                if (!str.equals("week")) {
                    return null;
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append(Frequency.WEEKLY.getValue());
                sb.append(";WKST=");
                sb.append(calendarTool.getStartDayForWeek());
                return StringBuilderCache.release(sb);
            case 3704893:
                if (!str.equals("year")) {
                    return null;
                }
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(Frequency.YEARLY.getValue());
                sb2.append(";BYMONTH=");
                sb2.append(calendarTool.getStartMonth());
                sb2.append(";BYMONTHDAY=");
                sb2.append(calendarTool.getStartDay());
                return StringBuilderCache.release(sb2);
            case 104080000:
                if (!str.equals("month")) {
                    return null;
                }
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append(Frequency.MONTHLY.getValue());
                sb3.append(";BYMONTHDAY=");
                sb3.append(calendarTool.getStartDay());
                return StringBuilderCache.release(sb3);
            default:
                return null;
        }
    }

    public final void addCalendarEvent(final boolean z, final AbsAddCalendarApiHandler.ParamParser paramParser, final CalendarResultCallback callback) {
        Intrinsics.checkNotNullParameter(paramParser, "paramParser");
        Intrinsics.checkNotNullParameter(callback, "callback");
        requestPermission(new Function0<Unit>() { // from class: com.bytedance.minigame.merge.appbase.service.protocol.calendar.CalendarServiceImpl.addCalendarEvent.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
            /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
            java.lang.NullPointerException
             */
            /* JADX WARN: Removed duplicated region for block: B:35:0x016d  */
            /* JADX WARN: Removed duplicated region for block: B:39:0x0195  */
            /* JADX WARN: Removed duplicated region for block: B:52:0x0269  */
            @Override // kotlin.jvm.functions.Function0
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public /* bridge */ /* synthetic */ kotlin.Unit invoke() {
                /*
                    Method dump skipped, instructions count: 638
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: com.bytedance.minigame.merge.appbase.service.protocol.calendar.CalendarServiceImpl.AnonymousClass1.invoke():java.lang.Object");
            }
        }, callback);
    }

    public final String getTargetEventId(String str, long j, long j2) {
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
}
