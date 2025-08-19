package com.bytedance.kmp.live.ug.livetab.skylight;

import X.C885703Rk;
import X.C921003c5;
import X.InterfaceC384360EvP;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.kmp.live.ug.livetab.skylight.tabs.SkylightTabsViewModel;
import com.bytedance.kmp.live.ug.livetab.skylight.tabs.model.KMPTabUIInfo;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.json.Json;

@DebugMetadata(c = "com.bytedance.kmp.live.ug.livetab.skylight.LiveTabSkylightViewModel$preloadTabs$1", f = "LiveTabSkylightViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class LiveTabSkylightViewModel$preloadTabs$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public int label;
    public final /* synthetic */ LiveTabSkylightViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LiveTabSkylightViewModel$preloadTabs$1(LiveTabSkylightViewModel liveTabSkylightViewModel, Continuation<? super LiveTabSkylightViewModel$preloadTabs$1> continuation) {
        super(2, continuation);
        this.this$0 = liveTabSkylightViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new LiveTabSkylightViewModel$preloadTabs$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        ArrayList<KMPTabUIInfo> tabs;
        Object next;
        LiveTabSkylightEnvironment liveTabSkylightEnvironment;
        InterfaceC384360EvP interfaceC384360EvP;
        KMPTabUIInfo next2;
        MutableStateFlow<Boolean> mutableStateFlow;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            try {
                Json.Default r3 = Json.Default;
                String strLIZIZ = ((C885703Rk) C921003c5.LIZ("kmpLiveTabStore")).LIZIZ();
                r3.getSerializersModule();
                tabs = (ArrayList) r3.decodeFromString(new ArrayListSerializer(KMPTabUIInfo.Companion.serializer()), strLIZIZ);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.km.l.ug.liv254.sky.uti.KMPLiveTabListStore", "getTabs", "java/lang/Throwable", ProfileManager.VERSION);
                tabs = new ArrayList<>();
            }
            SkylightTabsViewModel skylightTabsViewModel = this.this$0.LJ;
            skylightTabsViewModel.getClass();
            Intrinsics.checkNotNullParameter(tabs, "tabs");
            if (tabs.isEmpty()) {
                KMPTabUIInfo kMPTabUIInfo = new KMPTabUIInfo();
                kMPTabUIInfo.LIZ = 1;
                kMPTabUIInfo.LIZIZ = "精选";
                kMPTabUIInfo.LIZJ = 0;
                tabs.add(kMPTabUIInfo);
            }
            Iterator<T> it = skylightTabsViewModel.LJI.LIZ.getValue().iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    if (((KMPTabUIInfo) next).LIZJ == skylightTabsViewModel.LJI.LIZIZ) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            KMPTabUIInfo kMPTabUIInfo2 = (KMPTabUIInfo) next;
            if (!Intrinsics.areEqual(skylightTabsViewModel.LJI.LIZ.getValue(), tabs) && tabs.size() > 0) {
                if (kMPTabUIInfo2 != null && tabs.contains(kMPTabUIInfo2)) {
                    skylightTabsViewModel.LJI.LIZIZ = kMPTabUIInfo2.LIZJ;
                    Iterator<KMPTabUIInfo> it2 = tabs.iterator();
                    while (true) {
                        if (it2.hasNext()) {
                            next2 = it2.next();
                            if (next2.LIZJ == kMPTabUIInfo2.LIZJ) {
                                break;
                            }
                        } else {
                            next2 = null;
                            break;
                        }
                    }
                    KMPTabUIInfo kMPTabUIInfo3 = next2;
                    if (kMPTabUIInfo3 != null && (mutableStateFlow = kMPTabUIInfo3.LJFF) != null) {
                        mutableStateFlow.setValue(Boolean.TRUE);
                    }
                } else {
                    skylightTabsViewModel.LJI.LIZIZ = 0;
                    tabs.get(0).LJFF.setValue(Boolean.TRUE);
                }
                if (skylightTabsViewModel.LJI.LIZ.getValue().isEmpty() && (liveTabSkylightEnvironment = skylightTabsViewModel.LIZ.LIZIZ) != null && (interfaceC384360EvP = liveTabSkylightEnvironment.LIZIZ) != null) {
                    Integer numValueOf = Integer.valueOf(interfaceC384360EvP.LJFF());
                    if (numValueOf.intValue() > 0) {
                        skylightTabsViewModel.LJIIJJI(numValueOf.intValue(), tabs);
                    }
                }
                skylightTabsViewModel.LJI.LIZ.setValue(tabs);
            } else {
                skylightTabsViewModel.LJII();
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
