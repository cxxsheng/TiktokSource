package com.ss.android.ugc.aweme.search.ai.specificbiz.container.module.autoplay;

import X.AbstractC1206910hP4;
import X.C0UO0;
import X.C0Z4V;
import X.C0ZHL;
import X.C1205140hMD;
import X.C775570UNs;
import X.C874120YAt;
import X.C898510Z6o;
import X.InterfaceC1206750hOo;
import X.InterfaceC1206770hOq;
import X.InterfaceC1206880hP1;
import X.InterfaceC1207070hPK;
import X.InterfaceC880820YaD;
import X.InterfaceC880840YaF;
import X.InterfaceC880980YaT;
import X.InterfaceC891850Ys0;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.search.ai.specificbiz.container.module.autoplay.AiAutoPlayHolder;
import com.ss.android.ugc.aweme.search.ai.specificbiz.container.module.state.asr.AiAsrStateValue;
import com.ss.android.ugc.aweme.search.ai.specificbiz.container.module.state.context.AiMediaContextStateValue;
import com.ss.android.ugc.aweme.search.ai.specificbiz.container.module.state.core.StateType;
import com.ss.android.ugc.aweme.search.ai.specificbiz.container.module.state.ruyi.AiChatRuyiPlayerStateValue;
import com.ss.android.ugc.aweme.search.ai.specificbiz.container.module.state.share.AiChatShareStateValue;
import com.ss.android.ugc.aweme.search.ai.specificbiz.container.module.state.video.AiChatPlayerStateValue;
import com.ss.android.ugc.aweme.search.ai.specificbiz.container.module.state.voice.AiChatVoiceBroadcastStateValue;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS857S0100000_26;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class AiAutoPlayHolder implements InterfaceC1207070hPK, InterfaceC880980YaT {
    public final Function0<Object> a;
    public final Function0<InterfaceC1206750hOo> b;
    public final List<StateType> c;
    public final Map<StateType, InterfaceC1206770hOq> d;
    public final Lazy e;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v2, types: [X.0UNu] */
    @Override // X.InterfaceC880980YaT
    public final void LIZ() {
        InterfaceC1206750hOo interfaceC1206750hOoInvoke = this.b.invoke();
        if (interfaceC1206750hOoInvoke instanceof InterfaceC880840YaF) {
            ((InterfaceC880840YaF) interfaceC1206750hOoInvoke).LIZ(new InterfaceC880820YaD() { // from class: X.0UNu
                @Override // X.InterfaceC880820YaD
                public final void LIZ() {
                    this.LIZ.LIZJ(AiMediaContextStateValue.PAUSE);
                }

                @Override // X.InterfaceC880820YaD
                public final void LIZIZ() {
                    this.LIZ.LIZJ(AiMediaContextStateValue.RESUME);
                }

                @Override // X.InterfaceC880820YaD
                public final void onVideoPause() {
                    this.LIZ.LIZLLL(null, AiChatRuyiPlayerStateValue.IDLE);
                }

                @Override // X.InterfaceC880820YaD
                public final void LIZJ(Aweme aweme) {
                    this.LIZ.LIZLLL(aweme, AiChatRuyiPlayerStateValue.PLAYING);
                }
            });
        }
    }

    @Override // X.InterfaceC880980YaT
    public final void LIZIZ(Object moduleContext) {
        C1205140hMD c1205140hMD;
        InterfaceC891850Ys0<C898510Z6o> interfaceC891850Ys0LJIILIIL;
        InterfaceC1206880hP1 interfaceC1206880hP1;
        Intrinsics.checkNotNullParameter(moduleContext, "moduleContext");
        C0Z4V c0z4v = (C0Z4V) this.e.getValue();
        if (c0z4v != null && (c1205140hMD = c0z4v.b) != null && (interfaceC891850Ys0LJIILIIL = c1205140hMD.LJIILIIL()) != null && (interfaceC1206880hP1 = (InterfaceC1206880hP1) interfaceC891850Ys0LJIILIIL.LLZLI(InterfaceC1206880hP1.class)) != null) {
            interfaceC1206880hP1.LJIJJLI(this.c, this);
        }
    }

    public final void LIZJ(AiMediaContextStateValue aiMediaContextStateValue) {
        C0ZHL c0zhl;
        C874120YAt c874120YAt;
        Object next;
        InterfaceC1206880hP1 interfaceC1206880hP1;
        AbstractC1206910hP4 abstractC1206910hP4;
        Object objInvoke = this.a.invoke();
        Object obj = null;
        if ((objInvoke instanceof C0ZHL) && (c0zhl = (C0ZHL) objInvoke) != null && (c874120YAt = c0zhl.LIZLLL) != null) {
            Iterator<T> it = c874120YAt.LIZIZ().iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    if (next instanceof InterfaceC891850Ys0) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            if (next instanceof InterfaceC891850Ys0) {
                obj = next;
            }
            InterfaceC891850Ys0 interfaceC891850Ys0 = (InterfaceC891850Ys0) obj;
            if (interfaceC891850Ys0 != null && (interfaceC1206880hP1 = (InterfaceC1206880hP1) interfaceC891850Ys0.LLZLI(InterfaceC1206880hP1.class)) != null && (abstractC1206910hP4 = (AbstractC1206910hP4) interfaceC1206880hP1.LIZ(StateType.MEDIA_CONTEXT)) != null) {
                C775570UNs c775570UNs = new C775570UNs();
                c775570UNs.LIZ = aiMediaContextStateValue;
                abstractC1206910hP4.LIZIZ(c775570UNs);
            }
        }
    }

    @Override // X.InterfaceC1207070hPK
    public final void LJLIIIL(StateType stateType, Object obj) {
        Intrinsics.checkNotNullParameter(stateType, "stateType");
        InterfaceC1206770hOq interfaceC1206770hOq = this.d.get(stateType);
        if (interfaceC1206770hOq != null) {
            interfaceC1206770hOq.LIZ(obj);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public AiAutoPlayHolder(Function0<? extends Object> moduleContextProvider, Function0<? extends InterfaceC1206750hOo> autoPlayManagerProvider) {
        Intrinsics.checkNotNullParameter(moduleContextProvider, "moduleContextProvider");
        Intrinsics.checkNotNullParameter(autoPlayManagerProvider, "autoPlayManagerProvider");
        this.a = moduleContextProvider;
        this.b = autoPlayManagerProvider;
        StateType stateType = StateType.VOICE_BROADCAST;
        StateType stateType2 = StateType.VIDEO;
        StateType stateType3 = StateType.ASR;
        StateType stateType4 = StateType.SHARE;
        this.c = CollectionsKt__CollectionsKt.listOf((Object[]) new StateType[]{stateType, stateType2, stateType3, stateType4});
        this.d = MapsKt__MapsKt.mapOf(TuplesKt.to(stateType, new InterfaceC1206770hOq() { // from class: X.0hOj
            @Override // X.InterfaceC1206770hOq
            public final void LIZ(Object obj) {
                C1206590hOY c1206590hOY;
                InterfaceC1206750hOo interfaceC1206750hOoInvoke;
                if ((obj instanceof C1206590hOY) && (c1206590hOY = (C1206590hOY) obj) != null) {
                    AiAutoPlayHolder aiAutoPlayHolder = this.LIZ;
                    if (c1206590hOY.LIZ == AiChatVoiceBroadcastStateValue.BROADCASTING && (interfaceC1206750hOoInvoke = aiAutoPlayHolder.b.invoke()) != null) {
                        interfaceC1206750hOoInvoke.pauseVideo();
                    }
                }
            }
        }), TuplesKt.to(stateType2, new InterfaceC1206770hOq() { // from class: X.0hOl
            @Override // X.InterfaceC1206770hOq
            public final void LIZ(Object obj) {
                C0UO1 c0uo1;
                InterfaceC1206750hOo interfaceC1206750hOoInvoke;
                if ((obj instanceof C0UO1) && (c0uo1 = (C0UO1) obj) != null) {
                    AiAutoPlayHolder aiAutoPlayHolder = this.LIZ;
                    if (c0uo1.LIZ == AiChatPlayerStateValue.PLAYING && (interfaceC1206750hOoInvoke = aiAutoPlayHolder.b.invoke()) != null) {
                        interfaceC1206750hOoInvoke.pauseVideo();
                    }
                }
            }
        }), TuplesKt.to(stateType3, new InterfaceC1206770hOq() { // from class: X.0hOh
            @Override // X.InterfaceC1206770hOq
            public final void LIZ(Object obj) {
                InterfaceC1206750hOo interfaceC1206750hOoInvoke;
                C0UO5 c0uo5;
                AiAsrStateValue aiAsrStateValue = null;
                if ((obj instanceof C0UO5) && (c0uo5 = (C0UO5) obj) != null) {
                    aiAsrStateValue = c0uo5.LIZ;
                }
                if (aiAsrStateValue == AiAsrStateValue.RECORDING && (interfaceC1206750hOoInvoke = this.LIZ.b.invoke()) != null) {
                    interfaceC1206750hOoInvoke.pauseVideo();
                }
            }
        }), TuplesKt.to(stateType4, new InterfaceC1206770hOq() { // from class: X.0hOk
            @Override // X.InterfaceC1206770hOq
            public final void LIZ(Object obj) {
                InterfaceC1206750hOo interfaceC1206750hOoInvoke;
                C1205920hNT c1205920hNT;
                AiChatShareStateValue aiChatShareStateValue = null;
                if ((obj instanceof C1205920hNT) && (c1205920hNT = (C1205920hNT) obj) != null) {
                    aiChatShareStateValue = c1205920hNT.LIZ;
                }
                if (aiChatShareStateValue == AiChatShareStateValue.SELECTED && (interfaceC1206750hOoInvoke = this.LIZ.b.invoke()) != null) {
                    interfaceC1206750hOoInvoke.pauseVideo();
                }
            }
        }));
        this.e = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 673));
    }

    public final void LIZLLL(Aweme aweme, AiChatRuyiPlayerStateValue aiChatRuyiPlayerStateValue) {
        C0ZHL c0zhl;
        C874120YAt c874120YAt;
        Object next;
        InterfaceC1206880hP1 interfaceC1206880hP1;
        AbstractC1206910hP4 abstractC1206910hP4;
        Object objInvoke = this.a.invoke();
        Object obj = null;
        if ((objInvoke instanceof C0ZHL) && (c0zhl = (C0ZHL) objInvoke) != null && (c874120YAt = c0zhl.LIZLLL) != null) {
            Iterator<T> it = c874120YAt.LIZIZ().iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    if (next instanceof InterfaceC891850Ys0) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            if (next instanceof InterfaceC891850Ys0) {
                obj = next;
            }
            InterfaceC891850Ys0 interfaceC891850Ys0 = (InterfaceC891850Ys0) obj;
            if (interfaceC891850Ys0 != null && (interfaceC1206880hP1 = (InterfaceC1206880hP1) interfaceC891850Ys0.LLZLI(InterfaceC1206880hP1.class)) != null && (abstractC1206910hP4 = (AbstractC1206910hP4) interfaceC1206880hP1.LIZ(StateType.RUYI_VIDEO)) != null) {
                C0UO0 c0uo0 = new C0UO0();
                c0uo0.LIZIZ = aweme;
                c0uo0.LIZ = aiChatRuyiPlayerStateValue;
                abstractC1206910hP4.LIZIZ(c0uo0);
            }
        }
    }
}
