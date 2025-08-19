package com.ss.android.ugc.aweme.friends.viewmodel;

import X.C113P;
import Y.AConsumerS125S0100000_38;
import android.os.SystemClock;
import com.ss.android.ugc.aweme.app.event.EventJsonBuilder;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import io.reactivex.Observable;
import kotlin.Deprecated;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS888S0100000_4;
import kotlin.jvm.internal.ALambdaS922S0100000_38;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.json.JSONObject;

/* loaded from: classes33.dex */
public final class FriendsListMonitor {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZLLL(C113P builder) {
        Intrinsics.checkNotNullParameter(builder, "builder");
        EventJsonBuilder eventJsonBuilder = new EventJsonBuilder();
        eventJsonBuilder.addValuePair("from_uc", Boolean.valueOf(builder.LIZIZ));
        eventJsonBuilder.addValuePair("target_count", Integer.valueOf(builder.LIZJ));
        eventJsonBuilder.addValuePair("result_count", Integer.valueOf(builder.LIZLLL));
        eventJsonBuilder.addValuePair("duration", Long.valueOf(builder.LJ));
        eventJsonBuilder.addValuePair("from_cache", String.valueOf(builder.LJFF));
        eventJsonBuilder.addValuePair("data_type", builder.LIZ);
        eventJsonBuilder.addValuePair("success", Boolean.valueOf(builder.LJI));
        JSONObject jSONObjectBuild = eventJsonBuilder.build();
        Intrinsics.checkNotNullExpressionValue(jSONObjectBuild, "build(...)");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("friends_list_data_monitor", jSONObjectBuild, "com.ss.android.ugc.aweme.friends.viewmodel.FriendsListMonitor", "com.ss.android.ugc.aweme.friends.viewmodel.FriendsListMonitor", "monitorFriendsListLoad", "(Lcom/ss/android/ugc/aweme/friends/viewmodel/FriendsListDataMonitorBuilder;)V", "0");
    }

    public static Observable LJ(Observable source) {
        Intrinsics.checkNotNullParameter(source, "source");
        Ref.LongRef longRef = new Ref.LongRef();
        Observable observableDoOnError = source.doOnSubscribe(new AConsumerS125S0100000_38((Function1) new ALambdaS888S0100000_4(longRef, 241), 97)).doOnNext(new AConsumerS125S0100000_38((Function1) new ALambdaS922S0100000_38(longRef, 523), 97)).doOnError(new AConsumerS125S0100000_38((Function1) new ALambdaS922S0100000_38(longRef, 524), 97));
        Intrinsics.checkNotNullExpressionValue(observableDoOnError, "doOnError(...)");
        return observableDoOnError;
    }

    public static void LIZ(int i, long j, Function1 function1, boolean z) {
        int i2;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        if (z) {
            i2 = 1;
        } else {
            i2 = 0;
        }
        eventMapBuilderNewBuilder.appendParam("result", i2);
        eventMapBuilderNewBuilder.appendParam("error_code", i);
        eventMapBuilderNewBuilder.appendParam("duration", SystemClock.elapsedRealtime() - j);
        Intrinsics.checkNotNull(eventMapBuilderNewBuilder);
        function1.invoke(eventMapBuilderNewBuilder);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("cf_monitor_friends_info_list_load", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.friends.viewmodel.FriendsListMonitor", "com.ss.android.ugc.aweme.friends.viewmodel.FriendsListMonitor", "mobFriendsInfoListLoad", "(ZIJLkotlin/jvm/functions/Function1;)V", "0");
    }

    public static void LIZIZ(int i, long j, Function1 function1, boolean z) {
        int i2;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        if (z) {
            i2 = 1;
        } else {
            i2 = 0;
        }
        eventMapBuilderNewBuilder.appendParam("result", i2);
        eventMapBuilderNewBuilder.appendParam("error_code", i);
        eventMapBuilderNewBuilder.appendParam("duration", SystemClock.elapsedRealtime() - j);
        Intrinsics.checkNotNull(eventMapBuilderNewBuilder);
        function1.invoke(eventMapBuilderNewBuilder);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("cf_monitor_friends_list_load", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.friends.viewmodel.FriendsListMonitor", "com.ss.android.ugc.aweme.friends.viewmodel.FriendsListMonitor", "mobFriendsLoad", "(ZIJLkotlin/jvm/functions/Function1;)V", "0");
    }

    @Deprecated(message = "use monitorFriendsListLoad(FriendsListDataMonitorBuilder)")
    public static void LIZJ(int i, int i2, boolean z, long j) {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("from_uc", Boolean.TRUE);
        eventMapBuilderNewBuilder.appendParam("target_count", i);
        eventMapBuilderNewBuilder.appendParam("result_count", i2);
        eventMapBuilderNewBuilder.appendParam("duration", j);
        eventMapBuilderNewBuilder.appendParam("from_cache", Boolean.valueOf(z));
        eventMapBuilderNewBuilder.appendParam("data_type", "old_friend");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("friends_list_data_monitor", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.friends.viewmodel.FriendsListMonitor", "com.ss.android.ugc.aweme.friends.viewmodel.FriendsListMonitor", "monitorFriendsListLoad", "(ZIIJZ)V", "0");
    }
}
