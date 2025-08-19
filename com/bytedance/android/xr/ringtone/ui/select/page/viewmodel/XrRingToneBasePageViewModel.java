package com.bytedance.android.xr.ringtone.ui.select.page.viewmodel;

import X.AbstractC374660Efl;
import X.C506160JmN;
import androidx.lifecycle.MediatorLiveData;
import com.bytedance.android.xr.ringtone.ui.viewmodel.XrRingToneMediatorViewModel;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.music.model.Music;
import java.util.List;
import java.util.UUID;
import kotlin.jvm.internal.ALambdaS896S0100000_12;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public abstract class XrRingToneBasePageViewModel extends AbstractC374660Efl {
    public static final /* synthetic */ int k = 0;
    public final String c;
    public boolean d;
    public int e;
    public boolean f;
    public final MediatorLiveData<List<Music>> g;
    public final MediatorLiveData h;
    public long i;
    public long j;

    public abstract String getScene();

    public void fetch() {
        this.i = System.currentTimeMillis();
    }

    public void loadMore() {
        this.j = System.currentTimeMillis();
    }

    public XrRingToneBasePageViewModel() {
        String string = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        this.c = string;
        MediatorLiveData<List<Music>> mediatorLiveData = new MediatorLiveData<>();
        this.g = mediatorLiveData;
        this.h = mediatorLiveData;
    }

    public void Yk1(XrRingToneMediatorViewModel mediratorViewModel) {
        Intrinsics.checkNotNullParameter(mediratorViewModel, "mediratorViewModel");
        this.b = mediratorViewModel;
        this.g.addSource(mediratorViewModel.j, new C506160JmN(new ALambdaS896S0100000_12(this, 55)));
    }

    public final void Zk1(List<? extends Music> data, boolean z) {
        Intrinsics.checkNotNullParameter(data, "data");
        if (z) {
            int size = data.size();
            long jCurrentTimeMillis = System.currentTimeMillis() - this.i;
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam(Scene.SCENE_SERVICE, getScene());
            eventMapBuilderNewBuilder.appendParam("action", "fetch");
            eventMapBuilderNewBuilder.appendParam("cost_time", jCurrentTimeMillis);
            eventMapBuilderNewBuilder.appendParam("data_size", size);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("xr_ringtone_net_monitor_event", eventMapBuilderNewBuilder.builder(), "com.bytedance.android.xr.ringtone.ui.select.page.viewmodel.XrRingToneBasePageViewModel", "com.bytedance.android.xr.ringtone.ui.select.page.viewmodel.XrRingToneBasePageViewModel", "finishFetch", "(I)V", "0");
        } else {
            long jCurrentTimeMillis2 = System.currentTimeMillis() - this.j;
            EventMapBuilder eventMapBuilderNewBuilder2 = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder2.appendParam(Scene.SCENE_SERVICE, getScene());
            eventMapBuilderNewBuilder2.appendParam("action", "load_more");
            eventMapBuilderNewBuilder2.appendParam("cost_time", jCurrentTimeMillis2);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("xr_ringtone_net_monitor_event", eventMapBuilderNewBuilder2.builder(), "com.bytedance.android.xr.ringtone.ui.select.page.viewmodel.XrRingToneBasePageViewModel", "com.bytedance.android.xr.ringtone.ui.select.page.viewmodel.XrRingToneBasePageViewModel", "finishLoadMore", "()V", "0");
        }
        this.g.setValue(data);
    }
}
