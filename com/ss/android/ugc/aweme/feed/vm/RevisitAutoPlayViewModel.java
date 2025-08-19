package com.ss.android.ugc.aweme.feed.vm;

import X.C1093440eS3;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QViewModel;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS322S0000000_24;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class RevisitAutoPlayViewModel extends QViewModel {
    public static final /* synthetic */ int b = 0;
    public final Lazy a = LazyKt__LazyJVMKt.lazy(AFLambdaS322S0000000_24.get$arr$(466));

    @JvmStatic
    public static final boolean Zk1(String str, String str2) {
        return C1093440eS3.LIZIZ(str, str2);
    }

    public final QLiveData<Boolean> Yk1() {
        return (QLiveData) this.a.getValue();
    }

    public final void al1(String enterFrom, String str, String str2, String str3, boolean z) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        if (z) {
            Yk1().postValue(Boolean.TRUE);
        } else {
            Yk1().postValue(Boolean.FALSE);
        }
        EventMapBuilder eventMapBuilder = new EventMapBuilder();
        eventMapBuilder.appendParam("enter_from", enterFrom);
        if (str != null && str.length() != 0) {
            eventMapBuilder.appendParam("tab_name", str);
        }
        eventMapBuilder.appendParam("group_id", str2);
        eventMapBuilder.appendParam("author_id", str3);
        if (z) {
            eventMapBuilder.appendParam("click_type", "on");
        } else {
            eventMapBuilder.appendParam("click_type", "off");
        }
        eventMapBuilder.appendParam("enter_method", "long_press");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("auto_play_click", eventMapBuilder.builder(), "com.ss.android.ugc.aweme.feed.vm.RevisitAutoPlayViewModel", "com.ss.android.ugc.aweme.feed.vm.RevisitAutoPlayViewModel", "mobClickRevisitAutoPlay", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)V", "0");
    }
}
