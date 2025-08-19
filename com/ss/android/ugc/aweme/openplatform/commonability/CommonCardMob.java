package com.ss.android.ugc.aweme.openplatform.commonability;

import X.C0LHO;
import X.C544600LHj;
import android.os.Bundle;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.app.event.EventJsonBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS843S0100000_12;
import kotlin.jvm.internal.ALambdaS896S0100000_12;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public final class CommonCardMob {
    public final C544600LHj LIZ;
    public final Lazy LIZIZ;
    public final Lazy LIZJ;

    public final void LIZ() {
        LIZIZ(new ALambdaS896S0100000_12(this, 612));
    }

    public final void LIZJ() {
        LIZIZ(new ALambdaS896S0100000_12(this, 613));
    }

    public CommonCardMob(C544600LHj request) {
        Intrinsics.checkNotNullParameter(request, "request");
        this.LIZ = request;
        this.LIZIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS843S0100000_12(this, 225));
        this.LIZJ = LazyKt__LazyJVMKt.lazy(new ALambdaS843S0100000_12(this, 226));
    }

    public final void LIZIZ(Function1<? super EventJsonBuilder, Unit> function1) {
        String string;
        String str;
        Integer numValueOf;
        EventJsonBuilder eventJsonBuilderNewBuilder = EventJsonBuilder.newBuilder();
        String str2 = this.LIZ.LIZLLL;
        String str3 = "";
        if (str2 == null) {
            str2 = "";
        }
        eventJsonBuilderNewBuilder.addValuePair("client_key", str2);
        Bundle bundle = this.LIZ.extras;
        if (bundle == null || (string = bundle.getString("launch_method")) == null) {
            string = "";
        }
        eventJsonBuilderNewBuilder.addValuePair("launch_method", string);
        String str4 = this.LIZ.LJ;
        if (str4 != null) {
            str3 = str4;
        }
        eventJsonBuilderNewBuilder.addValuePair("sdk_version", str3);
        if (C0LHO.LIZ()) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        eventJsonBuilderNewBuilder.addValuePair("is_cold_start", str);
        Bundle bundle2 = this.LIZ.extras;
        if (bundle2 != null) {
            numValueOf = Integer.valueOf(bundle2.getInt("custom_max_video_count"));
        } else {
            numValueOf = null;
        }
        eventJsonBuilderNewBuilder.addValuePair("external_app_display_video_num", numValueOf);
        Intrinsics.checkNotNull(eventJsonBuilderNewBuilder);
        function1.invoke(eventJsonBuilderNewBuilder);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("dysdk_openplatform_card_sdk_callback", eventJsonBuilderNewBuilder.build(), "com.ss.android.ugc.aweme.openplatform.commonability.CommonCardMob", "com.ss.android.ugc.aweme.openplatform.commonability.CommonCardMob", "mob", "(Lkotlin/jvm/functions/Function1;)V", "0");
    }
}
