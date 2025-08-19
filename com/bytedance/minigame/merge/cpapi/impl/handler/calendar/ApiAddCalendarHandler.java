package com.bytedance.minigame.merge.cpapi.impl.handler.calendar;

import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.minigame.merge.appbase.service.protocol.calendar.CalendarServiceImpl;
import com.bytedance.minigame.merge.cpapi.impl.handler.calendar.AbsAddCalendarApiHandler;
import com.bytedance.minigame.merge.cpapi.impl.handler.calendar.CalendarResultCallback;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public final class ApiAddCalendarHandler extends AbsAddCalendarApiHandler {
    public boolean repeat;

    public final boolean getRepeat() {
        return this.repeat;
    }

    public final void setRepeat(boolean z) {
        this.repeat = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ApiAddCalendarHandler(IApiRuntime sandboxAppApiRuntime, ApiInfoEntity apiInfoEntity) {
        super(sandboxAppApiRuntime, apiInfoEntity);
        Intrinsics.checkNotNullParameter(sandboxAppApiRuntime, "sandboxAppApiRuntime");
        Intrinsics.checkNotNullParameter(apiInfoEntity, "apiInfoEntity");
        this.repeat = Intrinsics.areEqual(apiInfoEntity.getApi(), "addPhoneRepeatCalendar");
    }

    @Override // com.bytedance.minigame.merge.cpapi.impl.handler.calendar.AbsAddCalendarApiHandler
    public void handleApi(AbsAddCalendarApiHandler.ParamParser paramParser, ApiInvokeInfo apiInvokeInfo) {
        Intrinsics.checkNotNullParameter(paramParser, "paramParser");
        Intrinsics.checkNotNullParameter(apiInvokeInfo, "apiInvokeInfo");
        ((CalendarServiceImpl) getContext().getService(CalendarServiceImpl.class)).addCalendarEvent(this.repeat, paramParser, new CalendarResultCallback() { // from class: com.bytedance.minigame.merge.cpapi.impl.handler.calendar.ApiAddCalendarHandler.handleApi.1

            /* renamed from: com.bytedance.minigame.merge.cpapi.impl.handler.calendar.ApiAddCalendarHandler$handleApi$1$WhenMappings */
            public /* synthetic */ class WhenMappings {
                public static final /* synthetic */ int[] $EnumSwitchMapping$0;

                static {
                    int[] iArr = new int[CalendarResultCallback.CalendarError.values().length];
                    try {
                        iArr[CalendarResultCallback.CalendarError.AUTH_DENY.ordinal()] = 1;
                    } catch (NoSuchFieldError e) {
                        CatcherTrace.reportThrowable(e, "c.b.mi.me.cp.im.ha.cal.ApiAddCalendarHandler$handleApi$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
                    }
                    try {
                        iArr[CalendarResultCallback.CalendarError.SYSTEM_AUTH_DENY.ordinal()] = 2;
                    } catch (NoSuchFieldError e2) {
                        CatcherTrace.reportThrowable(e2, "c.b.mi.me.cp.im.ha.cal.ApiAddCalendarHandler$handleApi$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
                    }
                    try {
                        iArr[CalendarResultCallback.CalendarError.GET_APPLICATION_FAIL.ordinal()] = 3;
                    } catch (NoSuchFieldError e3) {
                        CatcherTrace.reportThrowable(e3, "c.b.mi.me.cp.im.ha.cal.ApiAddCalendarHandler$handleApi$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
                    }
                    try {
                        iArr[CalendarResultCallback.CalendarError.ADD_EVENT_FAIL.ordinal()] = 4;
                    } catch (NoSuchFieldError e4) {
                        CatcherTrace.reportThrowable(e4, "c.b.mi.me.cp.im.ha.cal.ApiAddCalendarHandler$handleApi$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
                    }
                    try {
                        iArr[CalendarResultCallback.CalendarError.CREATE_ACCOUNT_FAIL.ordinal()] = 5;
                    } catch (NoSuchFieldError e5) {
                        CatcherTrace.reportThrowable(e5, "c.b.mi.me.cp.im.ha.cal.ApiAddCalendarHandler$handleApi$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
                    }
                    $EnumSwitchMapping$0 = iArr;
                }
            }

            @Override // com.bytedance.minigame.merge.cpapi.impl.handler.calendar.CalendarResultCallback
            public void onSuccess() {
                ApiAddCalendarHandler.this.callbackOk();
            }

            @Override // com.bytedance.minigame.merge.cpapi.impl.handler.calendar.CalendarResultCallback
            public void onFail(CalendarResultCallback.CalendarError calendarError) {
                if (calendarError != null) {
                    int i = WhenMappings.$EnumSwitchMapping$0[calendarError.ordinal()];
                    if (i != 1) {
                        if (i != 2) {
                            if (i != 3) {
                                if (i != 4) {
                                    if (i == 5) {
                                        ApiAddCalendarHandler.this.callbackGetAccount();
                                        return;
                                    }
                                } else {
                                    ApiAddCalendarHandler.this.callbackFail();
                                    return;
                                }
                            } else {
                                ApiAddCalendarHandler apiAddCalendarHandler = ApiAddCalendarHandler.this;
                                String str = CalendarResultCallback.CalendarError.GET_APPLICATION_FAIL.value;
                                Intrinsics.checkNotNullExpressionValue(str, "GET_APPLICATION_FAIL.value");
                                apiAddCalendarHandler.callbackInternalError(str);
                                return;
                            }
                        } else {
                            ApiAddCalendarHandler.this.callbackPermissionDenied();
                            return;
                        }
                    } else {
                        ApiAddCalendarHandler.this.callbackAuthDeny();
                        return;
                    }
                }
                ApiAddCalendarHandler.this.callbackFail();
            }
        });
    }
}
