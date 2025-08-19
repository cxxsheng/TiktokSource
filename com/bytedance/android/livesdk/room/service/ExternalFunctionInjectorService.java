package com.bytedance.android.livesdk.room.service;

import X.C1130704Nq;
import X.C1447660nfN;
import X.C1461260o1J;
import X.C1461270o1K;
import X.C1560905x6;
import X.C1772406q7;
import X.InterfaceC1447630nfK;
import android.content.Context;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.room.IExternalFunctionInjector;
import com.bytedance.android.livesdk.room.RoomHookMethodMonitor;
import com.bytedance.android.livesdkapi.room.controller.ILiveMergeRoomController;
import com.bytedance.android.livesdkapi.room.controller.ILiveMergeRoomControllerProvider;
import com.bytedance.android.livesdkapi.room.controller.ILiveRoomController;
import com.bytedance.android.livesdkapi.room.controller.ILiveRoomControllerProvider;
import com.bytedance.android.livesdkapi.room.handler.IBaseLiveRoomFunctionHandler;
import com.bytedance.android.livesdkapi.room.state.IRoomState;
import com.bytedance.android.livesdkapi.roomplayer.IRoomEventHub;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.collections.SetsKt___SetsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS328S0000000_30;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import org.json.JSONException;

/* loaded from: classes25.dex */
public class ExternalFunctionInjectorService implements IExternalFunctionInjector {
    public static final C1772406q7 Companion = new C1772406q7();
    public boolean isFilterCommerceProvider;
    public boolean isFilterLiveAdProvider;
    public Set<? extends ILiveRoomControllerProvider> providers = SetsKt__SetsKt.emptySet();
    public final Lazy rejectList$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS328S0000000_30.get$arr$(457));
    public final Lazy secureImpl$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS328S0000000_30.get$arr$(458));

    @JvmStatic
    public static final void checkCommerceServiceState(String str) {
        Companion.getClass();
        C1772406q7.LIZ(str);
    }

    @JvmStatic
    public static final boolean hasCommerceInject() {
        Companion.getClass();
        return C1772406q7.LIZIZ();
    }

    @JvmStatic
    public static final void setIsBroadcast(boolean z) {
        Companion.getClass();
        C1772406q7.LIZLLL(z);
    }

    public final Set<ILiveRoomControllerProvider> getExposedProviders() {
        return this.providers;
    }

    public final boolean isFilterCommerceProvider() {
        return this.isFilterCommerceProvider;
    }

    public final boolean isFilterLiveAdProvider() {
        return this.isFilterLiveAdProvider;
    }

    private final List<String> getRejectList() {
        return (List) this.rejectList$delegate.getValue();
    }

    private final C1461270o1K getSecureImpl() {
        return (C1461270o1K) this.secureImpl$delegate.getValue();
    }

    @Override // com.bytedance.android.live.room.IExternalFunctionInjector
    public InterfaceC1447630nfK getStartLivePreviewController() {
        InterfaceC1447630nfK c1461260o1J;
        Collection<ILiveRoomControllerProvider> collectionFilterProvider = filterProvider();
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(collectionFilterProvider, 10));
        Iterator<T> it = collectionFilterProvider.iterator();
        while (it.hasNext()) {
            try {
                c1461260o1J = ((ILiveRoomControllerProvider) it.next()).getStartLivePreviewController();
                if (c1461260o1J == null) {
                    c1461260o1J = new C1461260o1J();
                }
            } catch (Error e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.r.se.ExternalFunctionInjectorService", "getStartLivePreviewController", "java/lang/Error", ProfileManager.VERSION);
                c1461260o1J = new C1461260o1J();
            }
            arrayList.add(c1461260o1J);
        }
        return new C1447660nfN(CollectionsKt___CollectionsKt.filterNotNull(arrayList));
    }

    private final Collection<ILiveRoomControllerProvider> filterProvider() {
        if (this.isFilterCommerceProvider) {
            Set<ILiveRoomControllerProvider> exposedProviders = getExposedProviders();
            ArrayList arrayList = new ArrayList();
            for (Object obj : exposedProviders) {
                Intrinsics.checkNotNullExpressionValue(obj.getClass().getName(), "getName(...)");
                if (!StringsKt__StringsJVMKt.startsWith$default(r2, "com.bytedance.android.ec", false, 2, null)) {
                    arrayList.add(obj);
                }
            }
            return arrayList;
        }
        if (this.isFilterLiveAdProvider) {
            Set<ILiveRoomControllerProvider> exposedProviders2 = getExposedProviders();
            ArrayList arrayList2 = new ArrayList();
            for (Object obj2 : exposedProviders2) {
                String name = obj2.getClass().getName();
                Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
                if (!StringsKt__StringsJVMKt.startsWith$default(name, "com.ss.android.ugc.aweme.live_ad", false, 2, null)) {
                    String name2 = obj2.getClass().getName();
                    Intrinsics.checkNotNullExpressionValue(name2, "getName(...)");
                    if (!StringsKt__StringsJVMKt.startsWith$default(name2, "com.bytedance.ad.room", false, 2, null)) {
                        arrayList2.add(obj2);
                    }
                }
            }
            return arrayList2;
        }
        return getExposedProviders();
    }

    public final void setFilterCommerceProvider(boolean z) {
        this.isFilterCommerceProvider = z;
    }

    public final void setFilterLiveAdProvider(boolean z) {
        this.isFilterLiveAdProvider = z;
    }

    @Override // com.bytedance.android.live.room.IExternalFunctionInjector
    public <T extends ILiveRoomControllerProvider> void injectRoomControllerProvider(T provider) {
        Intrinsics.checkNotNullParameter(provider, "provider");
        if (getRejectList().contains(provider.businessType())) {
            boolean z = C1560905x6.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("regiset ");
            sb.append(provider);
            sb.append(", provider=");
            sb.append(provider.hashCode());
            sb.append(" business ");
            sb.append(provider.businessType());
            sb.append(" reject for config");
            C1560905x6.LIZ(StringBuilderCache.release(sb));
            return;
        }
        this.providers = SetsKt___SetsKt.plus((Set<? extends T>) this.providers, provider);
        boolean z2 = C1560905x6.LIZ;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("regiset ");
        sb2.append(provider);
        sb2.append(", provider=");
        sb2.append(provider.hashCode());
        C1560905x6.LIZ(StringBuilderCache.release(sb2));
    }

    @Override // com.bytedance.android.live.room.IExternalFunctionInjector
    public void clearLiveRoomController(String roomId, int i) {
        Intrinsics.checkNotNullParameter(roomId, "roomId");
        clearLiveRoomController(roomId, i, ILiveRoomControllerProvider.ProviderSource.DEFAULT);
    }

    @Override // com.bytedance.android.live.room.IExternalFunctionInjector
    public ILiveRoomController getLiveRoomController(long j, int i) {
        return getLiveRoomController(String.valueOf(j), i);
    }

    @Override // com.bytedance.android.live.room.IExternalFunctionInjector
    public ILiveRoomController getLiveRoomController(String roomId, int i) {
        Intrinsics.checkNotNullParameter(roomId, "roomId");
        return getLiveRoomController(roomId, i, ILiveRoomControllerProvider.ProviderSource.DEFAULT);
    }

    @Override // com.bytedance.android.live.room.IExternalFunctionInjector
    public void clearLiveRoomController(String roomId, int i, ILiveRoomControllerProvider.ProviderSource source) {
        Intrinsics.checkNotNullParameter(roomId, "roomId");
        Intrinsics.checkNotNullParameter(source, "source");
        String strLIZ = C1130704Nq.LIZ(i, roomId);
        for (ILiveRoomControllerProvider iLiveRoomControllerProvider : filterProvider()) {
            boolean z = C1560905x6.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("clearLiveRoomController called. businessType = ");
            sb.append(iLiveRoomControllerProvider.businessType());
            sb.append(",code=");
            sb.append(iLiveRoomControllerProvider.hashCode());
            sb.append(" roomId = ");
            sb.append(roomId);
            sb.append(", identityCode = ");
            sb.append(i);
            C1560905x6.LIZ(StringBuilderCache.release(sb));
            if (iLiveRoomControllerProvider instanceof ILiveMergeRoomControllerProvider) {
                ((ILiveMergeRoomControllerProvider) iLiveRoomControllerProvider).substituteClearLiveRoomController(roomId, strLIZ, source);
            } else {
                iLiveRoomControllerProvider.substituteClearLiveRoomController(roomId, strLIZ);
            }
        }
    }

    @Override // com.bytedance.android.live.room.IExternalFunctionInjector
    public ILiveRoomController getLiveRoomController(String roomId, int i, ILiveRoomControllerProvider.ProviderSource source) {
        ILiveRoomController controller;
        Intrinsics.checkNotNullParameter(roomId, "roomId");
        Intrinsics.checkNotNullParameter(source, "source");
        final String strLIZ = C1130704Nq.LIZ(i, roomId);
        Collection<ILiveRoomControllerProvider> collectionFilterProvider = filterProvider();
        final ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(collectionFilterProvider, 10));
        for (ILiveRoomControllerProvider iLiveRoomControllerProvider : collectionFilterProvider) {
            boolean z = C1560905x6.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("getLiveRoomController ");
            sb.append(iLiveRoomControllerProvider);
            sb.append(", provider=");
            sb.append(iLiveRoomControllerProvider.hashCode());
            sb.append(", source=");
            sb.append(source);
            C1560905x6.LIZ(StringBuilderCache.release(sb));
            if (iLiveRoomControllerProvider instanceof ILiveMergeRoomControllerProvider) {
                controller = ((ILiveMergeRoomControllerProvider) iLiveRoomControllerProvider).getController(roomId, strLIZ, source);
            } else {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("getController ");
                sb2.append(iLiveRoomControllerProvider);
                sb2.append(", provider=");
                sb2.append(iLiveRoomControllerProvider.hashCode());
                String msg = StringBuilderCache.release(sb2);
                Intrinsics.checkNotNullParameter(msg, "msg");
                if (C1560905x6.LIZ) {
                    ALogger.i("ErrorRoomControllerTracer", msg);
                }
                controller = iLiveRoomControllerProvider.getController(roomId, strLIZ);
            }
            arrayList.add(controller);
        }
        return new ILiveMergeRoomController(arrayList, strLIZ) { // from class: X.1Gic
            public final List<ILiveRoomController> a;
            public final String b;

            @Override // com.bytedance.android.livesdkapi.room.controller.ILiveRoomController
            public final String businessType() {
                return "delegate";
            }

            @Override // com.bytedance.android.livesdkapi.room.controller.ILiveRoomController
            public final void onActivityCreated() {
                for (ILiveRoomController iLiveRoomController : this.a) {
                    boolean z2 = C1560905x6.LIZ;
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("onActivityCreated#");
                    sb3.append(iLiveRoomController.businessType());
                    sb3.append('#');
                    sb3.append(iLiveRoomController.hashCode());
                    sb3.append(", uniqueKey = ");
                    sb3.append(this.b);
                    C1560905x6.LIZJ(StringBuilderCache.release(sb3));
                    iLiveRoomController.onActivityCreated();
                }
            }

            @Override // com.bytedance.android.livesdkapi.room.controller.ILiveRoomController
            public final void onCreate() {
                for (ILiveRoomController iLiveRoomController : this.a) {
                    boolean z2 = C1560905x6.LIZ;
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("onCreate#");
                    sb3.append(iLiveRoomController.businessType());
                    sb3.append('#');
                    sb3.append(iLiveRoomController.hashCode());
                    sb3.append(", uniqueKey = ");
                    sb3.append(this.b);
                    C1560905x6.LIZJ(StringBuilderCache.release(sb3));
                    iLiveRoomController.onCreate();
                }
            }

            @Override // com.bytedance.android.livesdkapi.room.controller.ILiveRoomController
            public final void onDestroy() throws JSONException {
                for (ILiveRoomController iLiveRoomController : this.a) {
                    boolean z2 = C1560905x6.LIZ;
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("onDestroy#");
                    sb3.append(iLiveRoomController.businessType());
                    sb3.append('#');
                    sb3.append(iLiveRoomController.hashCode());
                    sb3.append(", uniqueKey = ");
                    sb3.append(this.b);
                    C1560905x6.LIZJ(StringBuilderCache.release(sb3));
                    iLiveRoomController.onDestroy();
                }
                Boolean bool = RoomHookMethodMonitor.LIZIZ;
                C929700aBx.LIZ().LIZ("ttlive_room_controller_apm");
            }

            @Override // com.bytedance.android.livesdkapi.room.controller.ILiveRoomController
            public final void onDestroyView() {
                for (ILiveRoomController iLiveRoomController : this.a) {
                    boolean z2 = C1560905x6.LIZ;
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("onDestroyView#");
                    sb3.append(iLiveRoomController.businessType());
                    sb3.append('#');
                    sb3.append(iLiveRoomController.hashCode());
                    sb3.append(", uniqueKey = ");
                    sb3.append(this.b);
                    C1560905x6.LIZJ(StringBuilderCache.release(sb3));
                    iLiveRoomController.onDestroyView();
                }
            }

            @Override // com.bytedance.android.livesdkapi.room.controller.ILiveRoomController
            public final void onEnterRoomPrepared() {
                for (ILiveRoomController iLiveRoomController : this.a) {
                    boolean z2 = C1560905x6.LIZ;
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("onEnterRoomPrepared#");
                    sb3.append(iLiveRoomController.businessType());
                    sb3.append('#');
                    sb3.append(iLiveRoomController.hashCode());
                    sb3.append(", uniqueKey = ");
                    sb3.append(this.b);
                    C1560905x6.LIZJ(StringBuilderCache.release(sb3));
                    iLiveRoomController.onEnterRoomPrepared();
                }
            }

            @Override // com.bytedance.android.livesdkapi.room.controller.ILiveRoomController
            public final void onExitRoom() {
                for (ILiveRoomController iLiveRoomController : this.a) {
                    boolean z2 = C1560905x6.LIZ;
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("onExitRoom#");
                    sb3.append(iLiveRoomController.businessType());
                    sb3.append('#');
                    sb3.append(iLiveRoomController.hashCode());
                    sb3.append(", uniqueKey = ");
                    sb3.append(this.b);
                    C1560905x6.LIZJ(StringBuilderCache.release(sb3));
                    iLiveRoomController.onExitRoom();
                }
            }

            @Override // com.bytedance.android.livesdkapi.room.controller.ILiveRoomController
            public final void onP0WidgetLoadFinished() {
                for (ILiveRoomController iLiveRoomController : this.a) {
                    boolean z2 = C1560905x6.LIZ;
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("onP0WidgetLoadFinished#");
                    sb3.append(iLiveRoomController.businessType());
                    sb3.append('#');
                    sb3.append(iLiveRoomController.hashCode());
                    sb3.append(", uniqueKey = ");
                    sb3.append(this.b);
                    C1560905x6.LIZJ(StringBuilderCache.release(sb3));
                    Boolean bool = RoomHookMethodMonitor.LIZIZ;
                    C929700aBx.LIZ().LIZIZ("onP0WidgetLoadFinished", iLiveRoomController.businessType());
                    iLiveRoomController.onP0WidgetLoadFinished();
                    C929700aBx.LIZ().LIZJ("onP0WidgetLoadFinished", iLiveRoomController.businessType());
                }
            }

            @Override // com.bytedance.android.livesdkapi.room.controller.ILiveMergeRoomController
            public final void onPause() {
                for (ILiveRoomController iLiveRoomController : this.a) {
                    boolean z2 = C1560905x6.LIZ;
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("onPause#");
                    sb3.append(iLiveRoomController.businessType());
                    sb3.append('#');
                    sb3.append(iLiveRoomController.hashCode());
                    sb3.append(", uniqueKey = ");
                    sb3.append(this.b);
                    C1560905x6.LIZJ(StringBuilderCache.release(sb3));
                    if (iLiveRoomController instanceof ILiveMergeRoomController) {
                        ((ILiveMergeRoomController) iLiveRoomController).onPause();
                    }
                }
            }

            @Override // com.bytedance.android.livesdkapi.room.controller.ILiveMergeRoomController
            public final void onResume() {
                for (ILiveRoomController iLiveRoomController : this.a) {
                    boolean z2 = C1560905x6.LIZ;
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("onResume#");
                    sb3.append(iLiveRoomController.businessType());
                    sb3.append('#');
                    sb3.append(iLiveRoomController.hashCode());
                    sb3.append(", uniqueKey = ");
                    sb3.append(this.b);
                    C1560905x6.LIZJ(StringBuilderCache.release(sb3));
                    if (iLiveRoomController instanceof ILiveMergeRoomController) {
                        ((ILiveMergeRoomController) iLiveRoomController).onResume();
                    }
                }
            }

            @Override // com.bytedance.android.livesdkapi.room.controller.ILiveRoomController
            public final void onStart() {
                for (ILiveRoomController iLiveRoomController : this.a) {
                    boolean z2 = C1560905x6.LIZ;
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("onStart#");
                    sb3.append(iLiveRoomController.businessType());
                    sb3.append('#');
                    sb3.append(iLiveRoomController.hashCode());
                    sb3.append(", uniqueKey = ");
                    sb3.append(this.b);
                    C1560905x6.LIZJ(StringBuilderCache.release(sb3));
                    iLiveRoomController.onStart();
                }
            }

            @Override // com.bytedance.android.livesdkapi.room.controller.ILiveRoomController
            public final void onStop() {
                for (ILiveRoomController iLiveRoomController : this.a) {
                    boolean z2 = C1560905x6.LIZ;
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("onStop#");
                    sb3.append(iLiveRoomController.businessType());
                    sb3.append('#');
                    sb3.append(iLiveRoomController.hashCode());
                    sb3.append(", uniqueKey = ");
                    sb3.append(this.b);
                    C1560905x6.LIZJ(StringBuilderCache.release(sb3));
                    iLiveRoomController.onStop();
                }
            }

            @Override // com.bytedance.android.livesdkapi.room.controller.ILiveRoomController
            public final void onWidgetLoadFinished() {
                for (ILiveRoomController iLiveRoomController : this.a) {
                    boolean z2 = C1560905x6.LIZ;
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("onWidgetLoadFinished#");
                    sb3.append(iLiveRoomController.businessType());
                    sb3.append('#');
                    sb3.append(iLiveRoomController.hashCode());
                    sb3.append(", uniqueKey = ");
                    sb3.append(this.b);
                    C1560905x6.LIZJ(StringBuilderCache.release(sb3));
                    Boolean bool = RoomHookMethodMonitor.LIZIZ;
                    C929700aBx.LIZ().LIZIZ("onWidgetLoadFinished", iLiveRoomController.businessType());
                    iLiveRoomController.onWidgetLoadFinished();
                    C929700aBx.LIZ().LIZJ("onWidgetLoadFinished", iLiveRoomController.businessType());
                }
            }

            @Override // com.bytedance.android.livesdkapi.room.controller.ILiveRoomController
            public final void LIZ(IRoomEventHub eventHub) {
                Intrinsics.checkNotNullParameter(eventHub, "eventHub");
                for (ILiveRoomController iLiveRoomController : this.a) {
                    boolean z2 = C1560905x6.LIZ;
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("onRoomEventHubAttached#");
                    sb3.append(iLiveRoomController.businessType());
                    sb3.append('#');
                    sb3.append(iLiveRoomController.hashCode());
                    sb3.append(", uniqueKey = ");
                    sb3.append(this.b);
                    C1560905x6.LIZJ(StringBuilderCache.release(sb3));
                    iLiveRoomController.LIZ(eventHub);
                }
            }

            @Override // com.bytedance.android.livesdkapi.room.controller.ILiveRoomController
            public final void LIZIZ(InterfaceC2344361Gj1 handler) {
                Intrinsics.checkNotNullParameter(handler, "handler");
                for (ILiveRoomController iLiveRoomController : this.a) {
                    boolean z2 = C1560905x6.LIZ;
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("onViewHandlerAttached#");
                    sb3.append(iLiveRoomController.businessType());
                    sb3.append('#');
                    sb3.append(iLiveRoomController.hashCode());
                    sb3.append("，uniqueKey = ");
                    sb3.append(this.b);
                    C1560905x6.LIZJ(StringBuilderCache.release(sb3));
                    iLiveRoomController.LIZIZ(handler);
                }
            }

            @Override // com.bytedance.android.livesdkapi.room.controller.ILiveRoomController
            public final void LIZJ(InterfaceC19703311wC messageHandler) {
                Intrinsics.checkNotNullParameter(messageHandler, "messageHandler");
                for (ILiveRoomController iLiveRoomController : this.a) {
                    boolean z2 = C1560905x6.LIZ;
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("onMessageHandlerAttached#");
                    sb3.append(iLiveRoomController.businessType());
                    sb3.append('#');
                    sb3.append(iLiveRoomController.hashCode());
                    sb3.append(", uniqueKey = ");
                    sb3.append(this.b);
                    C1560905x6.LIZJ(StringBuilderCache.release(sb3));
                    iLiveRoomController.LIZJ(messageHandler);
                }
            }

            @Override // com.bytedance.android.livesdkapi.room.controller.ILiveRoomController
            public final void LIZLLL(IBaseLiveRoomFunctionHandler functionHandler) {
                Intrinsics.checkNotNullParameter(functionHandler, "functionHandler");
                for (ILiveRoomController iLiveRoomController : this.a) {
                    boolean z2 = C1560905x6.LIZ;
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("onFunctionHandlerAttached#");
                    sb3.append(iLiveRoomController.businessType());
                    sb3.append('#');
                    sb3.append(iLiveRoomController.hashCode());
                    sb3.append(", uniqueKey = ");
                    sb3.append(this.b);
                    C1560905x6.LIZJ(StringBuilderCache.release(sb3));
                    iLiveRoomController.LIZLLL(functionHandler);
                }
            }

            @Override // com.bytedance.android.livesdkapi.room.controller.ILiveRoomController
            public final void LJFF(IRoomState state) {
                Intrinsics.checkNotNullParameter(state, "state");
                for (ILiveRoomController iLiveRoomController : this.a) {
                    boolean z2 = C1560905x6.LIZ;
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("onRoomStatusChanged#");
                    sb3.append(iLiveRoomController.businessType());
                    sb3.append('#');
                    sb3.append(iLiveRoomController.hashCode());
                    sb3.append(", uniqueKey = ");
                    sb3.append(this.b);
                    C1560905x6.LIZJ(StringBuilderCache.release(sb3));
                    iLiveRoomController.LJFF(state);
                }
            }

            @Override // com.bytedance.android.livesdkapi.room.controller.ILiveRoomController
            public final void onContextAttached(Context context) {
                Intrinsics.checkNotNullParameter(context, "context");
                for (ILiveRoomController iLiveRoomController : this.a) {
                    boolean z2 = C1560905x6.LIZ;
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("onContextAttached#");
                    sb3.append(iLiveRoomController.businessType());
                    sb3.append('#');
                    sb3.append(iLiveRoomController.hashCode());
                    sb3.append("，uniqueKey = ");
                    sb3.append(this.b);
                    C1560905x6.LIZJ(StringBuilderCache.release(sb3));
                    iLiveRoomController.onContextAttached(context);
                }
            }

            @Override // com.bytedance.android.livesdkapi.room.controller.ILiveRoomController
            public final void onSpecificViewAttached(String viewClassName) {
                Intrinsics.checkNotNullParameter(viewClassName, "viewClassName");
                for (ILiveRoomController iLiveRoomController : this.a) {
                    boolean z2 = C1560905x6.LIZ;
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("onSpecificViewAttached#");
                    sb3.append(iLiveRoomController.businessType());
                    sb3.append('#');
                    sb3.append(iLiveRoomController.hashCode());
                    sb3.append(", uniqueKey = ");
                    sb3.append(this.b);
                    C1560905x6.LIZJ(StringBuilderCache.release(sb3));
                    Boolean bool = RoomHookMethodMonitor.LIZIZ;
                    C929700aBx.LIZ().LIZIZ("onSpecificViewAttached", iLiveRoomController.businessType());
                    iLiveRoomController.onSpecificViewAttached(viewClassName);
                    C929700aBx.LIZ().LIZJ("onSpecificViewAttached", iLiveRoomController.businessType());
                }
            }

            @Override // com.bytedance.android.livesdkapi.room.controller.ILiveRoomController
            public final void onSpecificWidgetLoadFinished(String widgetClassName) {
                Intrinsics.checkNotNullParameter(widgetClassName, "widgetClassName");
                for (ILiveRoomController iLiveRoomController : this.a) {
                    boolean z2 = C1560905x6.LIZ;
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("onSpecificWidgetLoadFinished#");
                    sb3.append(iLiveRoomController.businessType());
                    sb3.append('#');
                    sb3.append(iLiveRoomController.hashCode());
                    sb3.append(", uniqueKey = ");
                    sb3.append(this.b);
                    C1560905x6.LIZJ(StringBuilderCache.release(sb3));
                    Boolean bool = RoomHookMethodMonitor.LIZIZ;
                    C929700aBx.LIZ().LIZIZ("onSpecificWidgetLoadFinished", iLiveRoomController.businessType());
                    iLiveRoomController.onSpecificWidgetLoadFinished(widgetClassName);
                    C929700aBx.LIZ().LIZJ("onSpecificWidgetLoadFinished", iLiveRoomController.businessType());
                }
            }

            /* JADX WARN: Multi-variable type inference failed */
            {
                Intrinsics.checkNotNullParameter(arrayList, "controllers");
                Intrinsics.checkNotNullParameter(strLIZ, "uniqueKey");
                this.a = arrayList;
                this.b = strLIZ;
            }

            @Override // com.bytedance.android.livesdkapi.room.controller.ILiveRoomController
            public final void LJII(Context context, IRoomState iRoomState) {
                for (ILiveRoomController iLiveRoomController : this.a) {
                    boolean z2 = C1560905x6.LIZ;
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("onLiveFinished#");
                    sb3.append(iLiveRoomController.businessType());
                    sb3.append('#');
                    sb3.append(iLiveRoomController.hashCode());
                    sb3.append(", uniqueKey = ");
                    sb3.append(this.b);
                    C1560905x6.LIZJ(StringBuilderCache.release(sb3));
                    iLiveRoomController.LJII(context, iRoomState);
                }
            }

            @Override // com.bytedance.android.livesdkapi.room.controller.ILiveRoomController
            public final void LJ(String behaviorClassName, boolean z2, boolean z3) {
                Intrinsics.checkNotNullParameter(behaviorClassName, "behaviorClassName");
                for (ILiveRoomController iLiveRoomController : this.a) {
                    boolean z4 = C1560905x6.LIZ;
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("onSpecificBehaviorLoad(3)#");
                    sb3.append(iLiveRoomController.businessType());
                    sb3.append('#');
                    sb3.append(iLiveRoomController.hashCode());
                    sb3.append(", uniqueKey = ");
                    sb3.append(this.b);
                    C1560905x6.LIZJ(StringBuilderCache.release(sb3));
                    iLiveRoomController.LJ(behaviorClassName, z2, z3);
                }
            }

            @Override // com.bytedance.android.livesdkapi.room.controller.ILiveRoomController
            public final void onSpecificBehaviorUnload(String behaviorClassName, boolean z2, boolean z3) {
                Intrinsics.checkNotNullParameter(behaviorClassName, "behaviorClassName");
                for (ILiveRoomController iLiveRoomController : this.a) {
                    boolean z4 = C1560905x6.LIZ;
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("onSpecificBehaviorUnload#");
                    sb3.append(iLiveRoomController.businessType());
                    sb3.append('#');
                    sb3.append(iLiveRoomController.hashCode());
                    sb3.append(", uniqueKey = ");
                    sb3.append(this.b);
                    C1560905x6.LIZJ(StringBuilderCache.release(sb3));
                    iLiveRoomController.onSpecificBehaviorUnload(behaviorClassName, z2, z3);
                }
            }

            @Override // com.bytedance.android.livesdkapi.room.controller.ILiveRoomController
            public final void onSpecificBehaviorLoad(String behaviorClassName, boolean z2, boolean z3, String extraData) {
                Intrinsics.checkNotNullParameter(behaviorClassName, "behaviorClassName");
                Intrinsics.checkNotNullParameter(extraData, "extraData");
                for (ILiveRoomController iLiveRoomController : this.a) {
                    boolean z4 = C1560905x6.LIZ;
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("onSpecificBehaviorLoad(4)#");
                    sb3.append(iLiveRoomController.businessType());
                    sb3.append('#');
                    sb3.append(iLiveRoomController.hashCode());
                    sb3.append(", uniqueKey = ");
                    sb3.append(this.b);
                    C1560905x6.LIZJ(StringBuilderCache.release(sb3));
                    iLiveRoomController.onSpecificBehaviorLoad(behaviorClassName, z2, z3, extraData);
                }
            }
        };
    }
}
