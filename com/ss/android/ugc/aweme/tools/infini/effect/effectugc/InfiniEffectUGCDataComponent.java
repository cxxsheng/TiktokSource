package com.ss.android.ugc.aweme.tools.infini.effect.effectugc;

import X.C422590Gas;
import X.C680150QfK;
import X.C680170QfM;
import X.InterfaceC1882870yzK;
import X.InterfaceC383470Ety;
import X.InterfaceC680210QfQ;
import X.InterfaceC760380TlR;
import Y.AObjectS282S0100000_9;
import android.text.TextUtils;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.als.LogicComponent;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi;
import com.ss.android.ugc.aweme.tools.infini.effect.effectugc.InfiniEffectUGCDataComponent;
import com.ss.android.ugc.tools.performance.ALSComponentFirstFrameMonitor$MonitorScene;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS305S0000000_9;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes2.dex */
public final class InfiniEffectUGCDataComponent extends LogicComponent<InterfaceC760380TlR> implements InterfaceC760380TlR, InterfaceC680210QfQ, InterfaceC1882870yzK {
    public static final /* synthetic */ KProperty<Object>[] h;
    public final ObjectContainer a;
    public final C680150QfK b;
    public final C680150QfK c;
    public final Lazy d;
    public boolean e;
    public final MutableLiveData<String> f;
    public final ConcurrentHashMap<String, C422590Gas> g;

    @Override // com.bytedance.als.LogicComponent
    public final InterfaceC383470Ety getApiComponent() {
        return this;
    }

    @Override // X.InterfaceC1882870yzK
    public final String getForceComponentName() {
        return "InfiniEffectUGCDataComponent";
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class EventType {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ EventType[] $VALUES;
        public static final EventType FAILED;
        public static final EventType START;
        public static final EventType SUCCESS;
        public final String value;

        public static EnumEntries<EventType> getEntries() {
            return $ENTRIES;
        }

        public final String getValue() {
            return this.value;
        }

        public static EventType[] values() {
            return (EventType[]) $VALUES.clone();
        }

        static {
            EventType eventType = new EventType("START", 0, "start");
            START = eventType;
            EventType eventType2 = new EventType("SUCCESS", 1, "success");
            SUCCESS = eventType2;
            EventType eventType3 = new EventType("FAILED", 2, "failed");
            FAILED = eventType3;
            EventType[] eventTypeArr = {eventType, eventType2, eventType3};
            $VALUES = eventTypeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(eventTypeArr);
        }

        public static EventType valueOf(String str) {
            return (EventType) Enum.valueOf(EventType.class, str);
        }

        public EventType(String str, int i, String str2) {
            this.value = str2;
        }
    }

    @Override // X.InterfaceC760380TlR
    public final MutableLiveData Jo0() {
        return this.f;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    @Override // X.InterfaceC1882870yzK
    public final ALSComponentFirstFrameMonitor$MonitorScene getForceMonitorScene() {
        return ALSComponentFirstFrameMonitor$MonitorScene.EDIT_PAGE;
    }

    @Override // X.InterfaceC760380TlR
    public final boolean h40() {
        return this.e;
    }

    public final CreationData getCreationData() {
        return (CreationData) this.c.getValue(this, h[1]);
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onDestroy() {
        super.onDestroy();
        this.g.clear();
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(InfiniEffectUGCDataComponent.class, "infiniWindowsPreviewApi", "getInfiniWindowsPreviewApi()Lcom/ss/android/ugc/aweme/tools/infini/core/window/InfiniWindowsPreviewApi;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(InfiniEffectUGCDataComponent.class, "creationData", "getCreationData()Lcom/ss/android/ugc/aweme/shortvideo/infini/CreationData;", 0);
        Reflection.property1(propertyReference1Impl2);
        h = new KProperty[]{propertyReference1Impl, propertyReference1Impl2};
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onCreate() {
        super.onCreate();
        if ((getCreationData().isFromCrash() || getCreationData().fromDraft()) && (!TextUtils.isEmpty(CreationReviewerExtKt.LJJJJZ(getCreationData())) || TextUtils.isEmpty(CreationReviewerExtKt.LJJJJZI(getCreationData())))) {
            return;
        }
        ((InfiniWindowsPreviewApi) this.b.getValue(this, h[0])).Yh().observe(this, new AObjectS282S0100000_9(this, 45));
    }

    public InfiniEffectUGCDataComponent(ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.b = C680170QfM.LIZ(diContainer, InfiniWindowsPreviewApi.class);
        this.c = C680170QfM.LIZ(diContainer, CreationData.class);
        this.d = LazyKt__LazyJVMKt.lazy(AFLambdaS305S0000000_9.get$arr$(780));
        this.f = new MutableLiveData<>();
        this.g = new ConcurrentHashMap<>();
    }

    public final void s0(final int i, final long j, final String str, final String str2) {
        final C422590Gas c422590Gas = this.g.get(str);
        if (c422590Gas != null) {
            CreativeMonitorExperiment.LJII("effect_ugc_data_creation", new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.aweme.tools.infini.effect.effectugc.InfiniEffectUGCDataComponent$mobEffectUGCDataCreationFailed$1$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
                    EventMapBuilder creativeMobEvent = eventMapBuilder;
                    Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
                    creativeMobEvent.appendParam("shoot_way", this.this$0.getCreationData().getEditReportModel().getShootWay());
                    creativeMobEvent.appendParam("event_type", InfiniEffectUGCDataComponent.EventType.FAILED.getValue());
                    creativeMobEvent.appendParam("effect_id", str);
                    creativeMobEvent.appendParam("dur_ms", j - c422590Gas.LJ);
                    C422590Gas c422590Gas2 = c422590Gas;
                    creativeMobEvent.appendParam("dur_compress", c422590Gas2.LJII - c422590Gas2.LJFF);
                    C422590Gas c422590Gas3 = c422590Gas;
                    creativeMobEvent.appendParam("dur_md5", c422590Gas3.LJI - c422590Gas3.LJII);
                    C422590Gas c422590Gas4 = c422590Gas;
                    creativeMobEvent.appendParam("dur_get_auth_key", c422590Gas4.LJIIIIZZ - c422590Gas4.LJI);
                    C422590Gas c422590Gas5 = c422590Gas;
                    creativeMobEvent.appendParam("dur_upload_tos", c422590Gas5.LJIIIZ - c422590Gas5.LJIIIIZZ);
                    creativeMobEvent.appendParam("dur_get_ugc_id", j - c422590Gas.LJIIIZ);
                    creativeMobEvent.appendParam("file_cnt", c422590Gas.LJIIJJI);
                    creativeMobEvent.appendParam("upload_zip_size", c422590Gas.LJIIL);
                    creativeMobEvent.appendParam("err_code", i);
                    creativeMobEvent.appendParam("err_msg", str2);
                    return Unit.INSTANCE;
                }
            });
        }
    }
}
