package com.bytedance.android.livesdk.liveinit.other;

import X.C09T2;
import X.C1486130ofQ;
import X.C1606010rmm;
import bolts.Task;
import com.bytedance.android.live.base.LiveServiceProviderManager;
import com.bytedance.android.live.livelink.LiveLinkService;
import com.bytedance.android.live.network.api.INetworkService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.init.AbsLiveInitUnit;
import com.bytedance.android.livesdk.init.LiveInitPoint;
import com.bytedance.android.livesdk.init.LiveInitUnitKey;
import com.bytedance.android.livesdk.init.ProtoDecoderInjectTask;
import com.bytedance.android.livesdk.init.SDKServiceInitTask;
import com.bytedance.android.livesdk.init.TaskManagerInitTask;
import com.bytedance.android.livesdk.provideservices.LiveServiceApiImpl;
import com.bytedance.android.livesdk.provideservices.WidgetLiveServiceImpl;
import com.bytedance.android.livesdkapi.model.com.bytedance.android.livesdk.link.LiveDynamicLayoutInit;
import com.bytedance.android.livesdkapi.service.ILiveService;
import com.bytedance.android.livesdkapi.service.IWidgetLiveService;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.concurrent.Callable;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes47.dex */
public final class LiveCompleteAfterInitUnit extends AbsLiveInitUnit {
    public static final LiveCompleteAfterInitUnit INSTANCE = new LiveCompleteAfterInitUnit();

    @Override // com.bytedance.android.livesdk.init.AbsLiveInitUnit
    public LiveInitUnitKey getUnitKey() {
        return LiveInitUnitKey.LiveCompleteAfterInitUnit;
    }

    @Override // com.bytedance.android.livesdk.init.AbsLiveInitUnit
    public LiveInitPoint initPoint() {
        return LiveInitPoint.COMPLETE_AFTER;
    }

    @Override // com.bytedance.android.livesdk.init.AbsLiveInitUnit
    public void initialize() {
        new LiveLinkService();
        C09T2.LIZ();
        ServiceManager.registerService(ILiveService.class, new LiveServiceApiImpl());
        INetworkService iNetworkService = (INetworkService) ServiceManager.getService(INetworkService.class);
        if (iNetworkService != null) {
            iNetworkService.setEnsureProtoDecodersInjected(new Runnable() { // from class: X.1GJO
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    new ProtoDecoderInjectTask().run();
                }
            });
        }
        ServiceManager.registerService(IWidgetLiveService.class, new WidgetLiveServiceImpl());
        LiveDynamicLayoutInit.INSTANCE.initLiveDynamicLayout();
        Task.callInBackground(new Callable() { // from class: X.0H3s
            @Override // java.util.concurrent.Callable
            public final Object call() {
                Lazy lazy = LiveServiceProviderManager.LIZ;
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                linkedHashMap.putAll((ConcurrentHashMap) LiveServiceProviderManager.LIZ.getValue());
                Iterator it = linkedHashMap.keySet().iterator();
                while (it.hasNext()) {
                    ServiceManager.LIZ((Class) it.next());
                }
                return Unit.INSTANCE;
            }
        });
        C1486130ofQ c1486130ofQ = C1606010rmm.LIZIZ;
        Intrinsics.checkNotNull(c1486130ofQ, "null cannot be cast to non-null type com.bytedance.android.livehostapi.IHostService");
        new SDKServiceInitTask(c1486130ofQ).start();
        new TaskManagerInitTask().start();
    }
}
