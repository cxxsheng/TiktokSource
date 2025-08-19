package com.ss.android.ugc.gamora.editor.v2.sticker.interact2.business.sticker.poi.style.list;

import X.C0GDR;
import X.C0GU1;
import X.C418520GMl;
import X.InterfaceC1882870yzK;
import X.InterfaceC383470Ety;
import X.InterfaceC680210QfQ;
import X.InterfaceC739900StV;
import X.InterfaceC741310Svm;
import com.bytedance.als.LogicComponent;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.android.ugc.effectmanager.common.task.ExceptionResult;
import com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListListener;
import com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListener;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.tools.performance.ALSComponentFirstFrameMonitor$MonitorScene;
import com.ss.ttm.player.MediaPlayer;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS840S0100000_9;
import kotlin.jvm.internal.ALambdaS848S0100000_17;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CompletableJob;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;

/* loaded from: classes2.dex */
public final class PoiStickerStyleDownloadComponent extends LogicComponent<InterfaceC739900StV> implements InterfaceC739900StV, InterfaceC680210QfQ, CoroutineScope, InterfaceC1882870yzK {
    public final ObjectContainer a;
    public final CompletableJob b;
    public final Lazy c;
    public final PoiStickerStyleDownloadComponent d;
    public final CoroutineContext e;
    public final String f;
    public final Lazy g;

    @Override // com.bytedance.als.LogicComponent
    public final InterfaceC383470Ety getApiComponent() {
        return this.d;
    }

    @Override // kotlinx.coroutines.CoroutineScope
    public final CoroutineContext getCoroutineContext() {
        return this.e;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    @Override // X.InterfaceC1882870yzK
    public final String getForceComponentName() {
        return this.f;
    }

    @Override // X.InterfaceC1882870yzK
    public final ALSComponentFirstFrameMonitor$MonitorScene getForceMonitorScene() {
        return ALSComponentFirstFrameMonitor$MonitorScene.EDIT_PAGE;
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onDestroy() {
        super.onDestroy();
        Job.DefaultImpls.cancel$default((Job) this.b, (CancellationException) null, 1, (Object) null);
    }

    @Override // X.InterfaceC739900StV
    public final InterfaceC741310Svm ws0() {
        return (InterfaceC741310Svm) this.g.getValue();
    }

    @Override // X.InterfaceC739900StV
    public final void PK(List<? extends Effect> list) {
        if (list == null) {
            return;
        }
        ws0().start(list);
    }

    @Override // X.InterfaceC739900StV
    public final void pz0(Effect effect) {
        if (effect == null) {
            return;
        }
        ws0().LJ(effect);
    }

    @Override // X.InterfaceC739900StV
    public final boolean rM(Effect effect) {
        return ((C0GDR) this.c.getValue()).LJIJI(effect);
    }

    public PoiStickerStyleDownloadComponent(ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        CompletableJob completableJobSupervisorJob$default = SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null);
        this.b = completableJobSupervisorJob$default;
        this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS840S0100000_9(this, MediaPlayer.MEDIA_PLAYER_OPTION_LICENSE_DIR));
        this.d = this;
        this.e = Dispatchers.getMain().plus(completableJobSupervisorJob$default);
        this.f = "PoiStickerStyleDownloadComponent";
        this.g = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 1246));
    }

    @Override // X.InterfaceC739900StV
    public final void N10(final Function1 onResult, final Effect effect) {
        Intrinsics.checkNotNullParameter(onResult, "onResult");
        ToolsLogUtil.d(C418520GMl.LIZIZ, "PoiStickerStyleDownloadComponent.kt, downloadPoiStyle, sticker load, poi贴纸, 下载单个Effect样式");
        ((C0GDR) this.c.getValue()).fetchEffect(effect, new IFetchEffectListener() { // from class: X.0GA1
            @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListener
            public final void onStart(Effect effect2) {
            }

            @Override // com.ss.android.ugc.effectmanager.common.task.IEffectPlatformBaseListener
            public final void onSuccess(Effect effect2) {
                C427760GjD.LIZJ(0);
                onResult.invoke(effect);
            }

            @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListener
            public final void onFail(Effect effect2, ExceptionResult e) {
                Intrinsics.checkNotNullParameter(e, "e");
                C427760GjD.LIZJ(1);
                onResult.invoke(null);
            }
        });
    }

    @Override // X.InterfaceC739900StV
    public final void qR(List list, final Function1 onResult, boolean z) {
        Intrinsics.checkNotNullParameter(onResult, "onResult");
        if (list != null && !list.isEmpty()) {
            ToolsLogUtil.d(C418520GMl.LIZIZ, "PoiStickerStyleDownloadComponent.kt, requestPoiStyles, sticker load, 获取POI样式对应的Effect模型");
            ((C0GU1) this.c.getValue()).LIZJ(list, z, null, new IFetchEffectListListener() { // from class: X.0G7O
                @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListListener
                public final void onFail(ExceptionResult exceptionResult) {
                    String msg;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("[PoiStickerStyleListComponent:requestPoiStyles] onFail: ");
                    if (exceptionResult != null) {
                        msg = exceptionResult.getMsg();
                    } else {
                        msg = null;
                    }
                    sb.append(msg);
                    C737430SpW.LIZIZ(StringBuilderCache.release(sb));
                    onResult.invoke(CollectionsKt__CollectionsKt.emptyList());
                }

                @Override // com.ss.android.ugc.effectmanager.common.task.IEffectPlatformBaseListener
                public final void onSuccess(List<Effect> list2) {
                    List<? extends Effect> listEmptyList;
                    List<Effect> list3 = list2;
                    if (list3 != null && !list3.isEmpty()) {
                        listEmptyList = new ArrayList<>(list3);
                    } else {
                        listEmptyList = CollectionsKt__CollectionsKt.emptyList();
                    }
                    onResult.invoke(listEmptyList);
                    for (Effect effect : listEmptyList) {
                        C418520GMl c418520GMl = C418520GMl.LIZIZ;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("PoiStickerStyleDownloadComponent.kt, requestPoiStyles, sticker load, 获取POI样式对应的Effect模型, size=");
                        sb.append(listEmptyList.size());
                        sb.append(", panel=");
                        sb.append(effect.getPanel());
                        ToolsLogUtil.d(c418520GMl, StringBuilderCache.release(sb));
                    }
                }
            });
        } else {
            onResult.invoke(CollectionsKt__CollectionsKt.emptyList());
        }
    }
}
