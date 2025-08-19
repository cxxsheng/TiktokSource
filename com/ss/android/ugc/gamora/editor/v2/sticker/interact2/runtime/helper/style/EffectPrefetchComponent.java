package com.ss.android.ugc.gamora.editor.v2.sticker.interact2.runtime.helper.style;

import X.C0A26;
import X.C0GDR;
import X.InterfaceC1882870yzK;
import X.InterfaceC383470Ety;
import X.InterfaceC415280G9z;
import X.InterfaceC680210QfQ;
import X.InterfaceC737480Spb;
import com.bytedance.als.LogicComponent;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.gamora.editor.v2.sticker.interact2.runtime.helper.style.EffectPrefetchComponent;
import com.ss.android.ugc.gamora.editor.v2.sticker.interact2.runtime.helper.style.fetcher.HashTagExtraStyleFetcher;
import com.ss.android.ugc.gamora.editor.v2.sticker.interact2.runtime.helper.style.fetcher.MentionExtraStyleFetcher;
import com.ss.android.ugc.tools.performance.ALSComponentFirstFrameMonitor$MonitorScene;
import com.ss.ttm.player.MediaPlayer;
import com.ss.ugc.effectplatform.listener.IEffectPlatformBaseListener;
import com.ss.ugc.effectplatform.model.ExceptionResult;
import com.ss.ugc.effectplatform.model.net.InfoStickerEffect;
import com.ss.ugc.effectplatform.model.net.QueryInfoStickerListModel;
import com.ss.ugc.effectplatform.model.net.QueryInfoStickerResponse;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS305S0000000_9;
import kotlin.jvm.internal.ALambdaS482S0200000_9;
import kotlin.jvm.internal.ALambdaS840S0100000_9;
import kotlin.jvm.internal.ALambdaS91S1200000_9;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CompletableJob;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;

/* loaded from: classes2.dex */
public final class EffectPrefetchComponent extends LogicComponent<InterfaceC737480Spb> implements InterfaceC737480Spb, InterfaceC680210QfQ, CoroutineScope, InterfaceC1882870yzK {
    public final ObjectContainer a;
    public final CompletableJob b;
    public final Lazy c;
    public final Lazy d;
    public final Lazy e;
    public final Lazy f;
    public final String g;
    public final EffectPrefetchComponent h;
    public final CoroutineContext i;

    @Override // com.bytedance.als.LogicComponent
    public final InterfaceC383470Ety getApiComponent() {
        return this.h;
    }

    @Override // kotlinx.coroutines.CoroutineScope
    public final CoroutineContext getCoroutineContext() {
        return this.i;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    @Override // X.InterfaceC1882870yzK
    public final String getForceComponentName() {
        return this.g;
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

    @Override // com.bytedance.als.LogicComponent
    public final void onCreate() {
        super.onCreate();
        ((HashMap) this.f.getValue()).put("1230236", this.a.LJII(null, HashTagExtraStyleFetcher.class));
        ((HashMap) this.f.getValue()).put("1230232", this.a.LJII(null, MentionExtraStyleFetcher.class));
    }

    public EffectPrefetchComponent(ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        CompletableJob completableJobSupervisorJob$default = SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null);
        this.b = completableJobSupervisorJob$default;
        this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS840S0100000_9(this, MediaPlayer.MEDIA_PLAYER_OPTION_LICENSE_FILENAME));
        this.d = LazyKt__LazyJVMKt.lazy(AFLambdaS305S0000000_9.get$arr$(831));
        this.e = LazyKt__LazyJVMKt.lazy(AFLambdaS305S0000000_9.get$arr$(832));
        this.f = LazyKt__LazyJVMKt.lazy(AFLambdaS305S0000000_9.get$arr$(833));
        this.g = "EffectPrefetchComponent";
        this.h = this;
        this.i = Dispatchers.getMain().plus(completableJobSupervisorJob$default);
    }

    @Override // X.InterfaceC737480Spb
    public final void D00(String effectId, Function0<Unit> block) {
        Intrinsics.checkNotNullParameter(effectId, "effectId");
        Intrinsics.checkNotNullParameter(block, "block");
        s0(effectId, null, block);
    }

    @Override // X.InterfaceC737480Spb
    public final void Wk1(Effect effect, Function0<Unit> block) {
        Intrinsics.checkNotNullParameter(effect, "effect");
        Intrinsics.checkNotNullParameter(block, "block");
        ((HashMap) this.d.getValue()).put(effect.getEffectId(), effect);
        s0(effect.getEffectId(), effect, block);
    }

    @Override // X.InterfaceC737480Spb
    public final void LF0(String effectId, Function1<? super Effect, Unit> block) {
        Intrinsics.checkNotNullParameter(effectId, "effectId");
        Intrinsics.checkNotNullParameter(block, "block");
        if (effectId.length() == 0) {
            block.invoke(null);
            return;
        }
        if (((HashMap) this.d.getValue()).containsKey(effectId)) {
            block.invoke(((HashMap) this.d.getValue()).get(effectId));
            return;
        }
        ALambdaS91S1200000_9 aLambdaS91S1200000_9 = new ALambdaS91S1200000_9(this, (EffectPrefetchComponent) effectId, (String) block, (Function1<? super Effect, Unit>) 52);
        final ALambdaS91S1200000_9 aLambdaS91S1200000_92 = new ALambdaS91S1200000_9(this, (EffectPrefetchComponent) effectId, (String) aLambdaS91S1200000_9, (Function1<? super Effect, Unit>) 50);
        final ALambdaS91S1200000_9 aLambdaS91S1200000_93 = new ALambdaS91S1200000_9(this, (EffectPrefetchComponent) effectId, (String) aLambdaS91S1200000_9, (Function1<? super Effect, Unit>) 51);
        if (!((ArrayList) this.e.getValue()).isEmpty()) {
            aLambdaS91S1200000_92.invoke(this.e.getValue());
        } else {
            ((C0GDR) this.c.getValue()).LJJJJZI("dy_edit_video_sticker", 0, 0, null, new IEffectPlatformBaseListener<QueryInfoStickerResponse>() { // from class: X.0G0u
                @Override // com.ss.ugc.effectplatform.listener.IEffectPlatformBaseListener
                public final void onSuccess(QueryInfoStickerResponse queryInfoStickerResponse) {
                    List<InfoStickerEffect> effects;
                    QueryInfoStickerResponse response = queryInfoStickerResponse;
                    Intrinsics.checkNotNullParameter(response, "response");
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("[EffectPrefetchComponent:queryInfoStickerListFromCache] onSuccess response: ");
                    sb.append(response);
                    C737430SpW.LIZ(StringBuilderCache.release(sb));
                    QueryInfoStickerListModel data = response.getData();
                    if (data != null && (effects = data.getEffects()) != null) {
                        EffectPrefetchComponent effectPrefetchComponent = this;
                        Function1<List<InfoStickerEffect>, Unit> function1 = aLambdaS91S1200000_92;
                        ((ArrayList) effectPrefetchComponent.e.getValue()).clear();
                        ((ArrayList) effectPrefetchComponent.e.getValue()).addAll(effects);
                        function1.invoke(effects);
                        return;
                    }
                    aLambdaS91S1200000_93.invoke("list is null");
                }

                @Override // com.ss.ugc.effectplatform.listener.IEffectPlatformBaseListener
                public final void onFail(QueryInfoStickerResponse queryInfoStickerResponse, ExceptionResult exception) {
                    Intrinsics.checkNotNullParameter(exception, "exception");
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("[EffectPrefetchComponent:queryInfoStickerListFromCache] onFail e: ");
                    sb.append(exception.LIZIZ);
                    C737430SpW.LIZ(StringBuilderCache.release(sb));
                    aLambdaS91S1200000_93.invoke(exception.LIZIZ);
                }
            });
        }
    }

    public final void s0(String str, Effect effect, Function0<Unit> function0) {
        InterfaceC415280G9z interfaceC415280G9z = (InterfaceC415280G9z) ((HashMap) this.f.getValue()).get(str);
        if (interfaceC415280G9z == null) {
            function0.invoke();
            return;
        }
        if (interfaceC415280G9z.LIZIZ()) {
            function0.invoke();
        } else if (effect != null) {
            interfaceC415280G9z.LIZ(effect.getExtra(), new ALambdaS840S0100000_9(function0, (Function0<? extends ArrayList<C0A26>>) 512));
        } else {
            LF0(str, new ALambdaS482S0200000_9((Function0) function0, (Function0<Unit>) interfaceC415280G9z, (InterfaceC415280G9z) 266));
        }
    }
}
