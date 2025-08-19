package com.ss.android.ugc.aweme.feed.pause_mode.framework.util;

import X.C1972707hK;
import X.C882420Ycn;
import bolts.Task;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.Map;
import java.util.concurrent.Callable;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS13S2200000_2;
import kotlin.jvm.internal.ALambdaS29S2100000_2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes23.dex */
public final class FeedPauseModeMobHelper {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(final String str, final Function1 function1) {
        Task.callInBackground(new Callable() { // from class: X.01xk
            @Override // java.util.concurrent.Callable
            public final Object call() {
                String str2 = str;
                EventMapBuilder eventMapBuilder = new EventMapBuilder();
                function1.invoke(eventMapBuilder);
                TrackerAttributionWrapper.mobClickHelperOnEventV3(str2, eventMapBuilder.builder(), "com.ss.android.ugc.aweme.feed.pause_mode.framework.util.FeedPauseModeMobHelper", "com.ss.android.ugc.aweme.feed.pause_mode.framework.util.FeedPauseModeMobHelper$mobAsync$1", "call", "()V", "0");
                return Unit.INSTANCE;
            }
        });
    }

    public static void LIZLLL(final String str, final boolean z) {
        LIZ("feed_pause_status_setting", new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.aweme.feed.pause_mode.framework.util.FeedPauseModeMobHelper$mobSetting$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
                String str2;
                EventMapBuilder mobAsync = eventMapBuilder;
                Intrinsics.checkNotNullParameter(mobAsync, "$this$mobAsync");
                mobAsync.appendParam("setting_from", str);
                if (z) {
                    str2 = "on";
                } else {
                    str2 = "off";
                }
                mobAsync.appendParam("to_status", str2);
                return Unit.INSTANCE;
            }
        });
    }

    public static void LJFF(Aweme aweme, String str, String btnType) {
        Intrinsics.checkNotNullParameter(btnType, "btnType");
        LIZ("feed_pause_status_setting_show", new ALambdaS29S2100000_2(str, aweme, btnType, 1));
    }

    public static void LIZIZ(String str, Aweme aweme, String btnType, Function0 function0) {
        Intrinsics.checkNotNullParameter(btnType, "btnType");
        LIZ("feed_pause_status_button_click", new ALambdaS13S2200000_2(str, (String) aweme, (Aweme) btnType, (String) function0, (Function0<? extends Map<String, String>>) 0));
    }

    public static void LJ(final Aweme aweme, final String str, final String btnType, final String clickMethod) {
        Intrinsics.checkNotNullParameter(btnType, "btnType");
        Intrinsics.checkNotNullParameter(clickMethod, "clickMethod");
        LIZ("feed_pause_status_setting_click", new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.aweme.feed.pause_mode.framework.util.FeedPauseModeMobHelper$mobSettingClick$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
                String aid;
                String authorUid;
                EventMapBuilder mobAsync = eventMapBuilder;
                Intrinsics.checkNotNullParameter(mobAsync, "$this$mobAsync");
                mobAsync.appendParam("enter_from", str);
                Aweme aweme2 = aweme;
                String requestId = null;
                if (aweme2 != null) {
                    aid = aweme2.getAid();
                } else {
                    aid = null;
                }
                mobAsync.appendParam("group_id", aid);
                Aweme aweme3 = aweme;
                if (aweme3 != null) {
                    authorUid = aweme3.getAuthorUid();
                } else {
                    authorUid = null;
                }
                mobAsync.appendParam("author_id", authorUid);
                C882420Ycn c882420Ycn = C1972707hK.LIZ;
                Aweme aweme4 = aweme;
                if (aweme4 != null) {
                    requestId = aweme4.getRequestId();
                }
                mobAsync.appendParam("log_pb", c882420Ycn.LIZIZ(requestId));
                mobAsync.appendParam("btn_type", btnType);
                mobAsync.appendParam("click_method", clickMethod);
                return Unit.INSTANCE;
            }
        });
    }

    public static void LJI(String str, Aweme aweme, String btnType, Function0 extras) {
        Intrinsics.checkNotNullParameter(btnType, "btnType");
        Intrinsics.checkNotNullParameter(extras, "extras");
        LIZ("feed_pause_status_button_show", new ALambdaS13S2200000_2(str, (String) aweme, (Aweme) btnType, (String) extras, (Function0<? extends Map<String, String>>) 1));
    }

    public static void LIZJ(final String str, final Aweme aweme, final String btnType, final String clickMethod, final Function0 extras) {
        Intrinsics.checkNotNullParameter(btnType, "btnType");
        Intrinsics.checkNotNullParameter(clickMethod, "clickMethod");
        Intrinsics.checkNotNullParameter(extras, "extras");
        LIZ("feed_pause_status_button_close", new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.aweme.feed.pause_mode.framework.util.FeedPauseModeMobHelper$mobBottomTabClose$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
                String aid;
                String authorUid;
                EventMapBuilder mobAsync = eventMapBuilder;
                Intrinsics.checkNotNullParameter(mobAsync, "$this$mobAsync");
                mobAsync.appendParam("enter_from", str);
                Aweme aweme2 = aweme;
                String requestId = null;
                if (aweme2 != null) {
                    aid = aweme2.getAid();
                } else {
                    aid = null;
                }
                mobAsync.appendParam("group_id", aid);
                Aweme aweme3 = aweme;
                if (aweme3 != null) {
                    authorUid = aweme3.getAuthorUid();
                } else {
                    authorUid = null;
                }
                mobAsync.appendParam("author_id", authorUid);
                C882420Ycn c882420Ycn = C1972707hK.LIZ;
                Aweme aweme4 = aweme;
                if (aweme4 != null) {
                    requestId = aweme4.getRequestId();
                }
                mobAsync.appendParam("log_pb", c882420Ycn.LIZIZ(requestId));
                mobAsync.appendParam("btn_type", btnType);
                mobAsync.appendParam("click_method", clickMethod);
                mobAsync.appendParam(extras.invoke());
                return Unit.INSTANCE;
            }
        });
    }
}
