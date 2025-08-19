package com.ss.android.ugc.aweme.hubble.feed.component;

import X.C0ME3;
import X.C1224770hrs;
import X.C1230330i0q;
import X.C1231710i34;
import X.C1B8J;
import X.C20296014Mx;
import X.C20296114My;
import X.C20296214Mz;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import kotlin.jvm.internal.ALambdaS249S0300000_26;
import kotlin.jvm.internal.ALambdaS910S0100000_26;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.Reflection;
import kotlinx.coroutines.Dispatchers;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* loaded from: classes20.dex */
public final class MiddlePageMonitorComponent extends C1B8J {
    public final C1231710i34 b = new C1231710i34(0);

    @Override // X.C1B8J
    public final void LJIJ() {
        EventBusWrapper.register(this);
    }

    @Override // X.C1B8J
    public final void onDestroy() {
        EventBusWrapper.unregister(this);
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onInnerPageRequestDurationEvent(C1224770hrs event) {
        Intrinsics.checkNotNullParameter(event, "event");
        boolean z = event.LIZ;
        boolean z2 = event.LIZJ;
        long j = event.LIZIZ;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", "search_middle_page");
        eventMapBuilderNewBuilder.appendParam("inner_page_is_refresh", z ? 1 : 0);
        eventMapBuilderNewBuilder.appendParam("inner_page_is_success", z2 ? 1 : 0);
        eventMapBuilderNewBuilder.appendParam("inner_page_api_cost_time", j);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("search_middle_page_inner_monitor", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.hubble.feed.mob.MobEventsKt", "com.ss.android.ugc.aweme.hubble.feed.mob.MobEventsKt", "C2MobInnerPageMonitor", "(ZZJ)V", ProfileManager.VERSION);
    }

    @Override // X.C1B8J
    public final void LJIJJLI(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        C0ME3 c0me3LJIILIIL = LJIILIIL();
        c0me3LJIILIIL.WE0(Reflection.getOrCreateKotlinClass(C20296014Mx.class), c0me3LJIILIIL.getFragment(), Dispatchers.getMain().getImmediate(), new ALambdaS910S0100000_26(this, 215));
        c0me3LJIILIIL.WE0(Reflection.getOrCreateKotlinClass(C20296214Mz.class), c0me3LJIILIIL.getFragment(), Dispatchers.getMain().getImmediate(), new ALambdaS910S0100000_26(this, 216));
        c0me3LJIILIIL.WE0(Reflection.getOrCreateKotlinClass(C20296114My.class), c0me3LJIILIIL.getFragment(), Dispatchers.getMain().getImmediate(), new ALambdaS910S0100000_26(this, 217));
        C0ME3 c0me3LJIILIIL2 = LJIILIIL();
        c0me3LJIILIIL2.WE0(Reflection.getOrCreateKotlinClass(C1230330i0q.class), c0me3LJIILIIL2.getFragment(), Dispatchers.getMain().getImmediate(), new ALambdaS910S0100000_26(this, 218));
        Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        booleanRef.element = true;
        Ref.LongRef longRef = new Ref.LongRef();
        longRef.element = -1L;
        LJIILIIL().y31().LJIIIZ(new ALambdaS249S0300000_26(longRef, this, booleanRef, 13));
    }
}
