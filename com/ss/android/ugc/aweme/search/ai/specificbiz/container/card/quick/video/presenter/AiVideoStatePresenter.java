package com.ss.android.ugc.aweme.search.ai.specificbiz.container.card.quick.video.presenter;

import X.C1184770gpM;
import X.C1207240hPb;
import X.C1207430hPu;
import X.C866670XsU;
import X.C866680XsV;
import X.C882050YcC;
import X.InterfaceC1206770hOq;
import X.InterfaceC1206880hP1;
import X.InterfaceC1207070hPK;
import X.InterfaceC1207410hPs;
import X.InterfaceC1207420hPt;
import Y.AObjectS164S0100000_26;
import com.ss.android.ugc.aweme.discover.mixfeed.components.video.viewmodel.PauseActionType;
import com.ss.android.ugc.aweme.discover.mixfeed.components.video.viewmodel.VideoPlayState;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.entity.AiChatEntityStateValue;
import com.ss.android.ugc.aweme.search.ai.specificbiz.container.card.quick.video.data.AiVideoCardInfo;
import com.ss.android.ugc.aweme.search.ai.specificbiz.container.card.quick.video.presenter.AiVideoStatePresenter;
import com.ss.android.ugc.aweme.search.ai.specificbiz.container.module.model.AiChatCardState;
import com.ss.android.ugc.aweme.search.ai.specificbiz.container.module.state.activity.AiChatActivityStateModelValue;
import com.ss.android.ugc.aweme.search.ai.specificbiz.container.module.state.asr.AiAsrStateValue;
import com.ss.android.ugc.aweme.search.ai.specificbiz.container.module.state.context.AiMediaContextStateValue;
import com.ss.android.ugc.aweme.search.ai.specificbiz.container.module.state.core.StateType;
import com.ss.android.ugc.aweme.search.ai.specificbiz.container.module.state.ruyi.AiChatRuyiPlayerStateValue;
import com.ss.android.ugc.aweme.search.ai.specificbiz.container.module.state.share.AiChatShareStateValue;
import com.ss.android.ugc.aweme.search.ai.specificbiz.container.module.state.video.AiChatPlayerStateValue;
import com.ss.android.ugc.aweme.search.ai.specificbiz.container.module.state.voice.AiChatVoiceBroadcastStateValue;
import com.ss.ugc.android.cachalot.core.model.FeedStructModel;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS857S0100000_26;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class AiVideoStatePresenter extends C882050YcC<C1207240hPb<AiVideoCardInfo>> implements InterfaceC1207070hPK, InterfaceC1207420hPt {
    public final Lazy c = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 648));
    public final List<StateType> d;
    public final Map<StateType, InterfaceC1206770hOq> e;
    public final AObjectS164S0100000_26 f;

    public final C866680XsV U() {
        return (C866680XsV) this.c.getValue();
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onUnBind() {
        InterfaceC1207410hPs interfaceC1207410hPs;
        String id;
        InterfaceC1206880hP1 interfaceC1206880hP1;
        C1184770gpM<VideoPlayState> c1184770gpM;
        super.onUnBind();
        C866680XsV c866680XsVU = U();
        if (c866680XsVU != null && (c1184770gpM = c866680XsVU.b) != null) {
            c1184770gpM.removeObserver(this.f);
        }
        C1207240hPb c1207240hPb = (C1207240hPb) this.b;
        if (c1207240hPb != null && (interfaceC1206880hP1 = c1207240hPb.f) != null) {
            interfaceC1206880hP1.LIZIZ(this.d, this);
        }
        C1207240hPb c1207240hPb2 = (C1207240hPb) this.b;
        if (c1207240hPb2 != null && (interfaceC1207410hPs = c1207240hPb2.i) != null) {
            FeedStructModel feedStructModel = c1207240hPb2.d;
            if (feedStructModel != null) {
                id = feedStructModel.getId();
            } else {
                id = null;
            }
            C1207430hPu c1207430hPuLIZIZ = interfaceC1207410hPs.LIZIZ(id);
            if (c1207430hPuLIZIZ != null) {
                ((ArrayList) c1207430hPuLIZIZ.LJ).remove(this);
            }
        }
    }

    public AiVideoStatePresenter() {
        StateType stateType = StateType.VOICE_BROADCAST;
        StateType stateType2 = StateType.VIDEO;
        StateType stateType3 = StateType.ACTIVITY_STATE;
        StateType stateType4 = StateType.ASR;
        StateType stateType5 = StateType.SHARE;
        StateType stateType6 = StateType.RUYI_VIDEO;
        StateType stateType7 = StateType.RUYI_AUDIO;
        StateType stateType8 = StateType.AI_ENTITY;
        StateType stateType9 = StateType.MEDIA_CONTEXT;
        this.d = CollectionsKt__CollectionsKt.listOf((Object[]) new StateType[]{stateType, stateType2, stateType3, stateType4, stateType5, stateType6, stateType7, stateType8, stateType9});
        this.e = MapsKt__MapsKt.mapOf(TuplesKt.to(stateType, new InterfaceC1206770hOq() { // from class: X.0hPg
            @Override // X.InterfaceC1206770hOq
            public final void LIZ(Object obj) {
                C1206590hOY c1206590hOY;
                C866680XsV c866680XsVU;
                if ((obj instanceof C1206590hOY) && (c1206590hOY = (C1206590hOY) obj) != null) {
                    AiVideoStatePresenter aiVideoStatePresenter = this.LIZ;
                    if (c1206590hOY.LIZ == AiChatVoiceBroadcastStateValue.BROADCASTING && (c866680XsVU = aiVideoStatePresenter.U()) != null) {
                        c866680XsVU.Yk1(PauseActionType.FORCE_PAUSE);
                    }
                }
            }
        }), TuplesKt.to(stateType2, new InterfaceC1206770hOq() { // from class: X.0hPd
            /* JADX WARN: Multi-variable type inference failed */
            @Override // X.InterfaceC1206770hOq
            public final void LIZ(Object obj) {
                C0UO1 c0uo1;
                Integer numValueOf;
                C866680XsV c866680XsVU;
                AiVideoCardInfo aiVideoCardInfo;
                Aweme aweme;
                InterfaceC1206880hP1 interfaceC1206880hP1;
                AbstractC1206910hP4 abstractC1206910hP4;
                C0UO1 c0uo12;
                Aweme aweme2;
                Integer numValueOf2 = null;
                if ((obj instanceof C0UO1) && (c0uo1 = (C0UO1) obj) != null) {
                    AiVideoStatePresenter aiVideoStatePresenter = this.LIZ;
                    if (c0uo1.LIZ == AiChatPlayerStateValue.PLAYING) {
                        C1207240hPb c1207240hPb = (C1207240hPb) aiVideoStatePresenter.b;
                        if (c1207240hPb != null && (interfaceC1206880hP1 = c1207240hPb.f) != null && (abstractC1206910hP4 = (AbstractC1206910hP4) interfaceC1206880hP1.LIZ(StateType.VIDEO)) != null && (c0uo12 = (C0UO1) abstractC1206910hP4.LIZ) != null && (aweme2 = c0uo12.LIZIZ) != null) {
                            numValueOf = Integer.valueOf(aweme2.hashCode());
                        } else {
                            numValueOf = null;
                        }
                        C1207240hPb c1207240hPb2 = (C1207240hPb) aiVideoStatePresenter.b;
                        if (c1207240hPb2 != null && (aiVideoCardInfo = (AiVideoCardInfo) c1207240hPb2.c) != null && (aweme = aiVideoCardInfo.getAweme()) != null) {
                            numValueOf2 = Integer.valueOf(aweme.hashCode());
                        }
                        if (!Intrinsics.areEqual(numValueOf, numValueOf2) && (c866680XsVU = aiVideoStatePresenter.U()) != null) {
                            c866680XsVU.Yk1(PauseActionType.FORCE_PAUSE);
                        }
                    }
                }
            }
        }), TuplesKt.to(stateType3, new InterfaceC1206770hOq() { // from class: X.0UNl
            @Override // X.InterfaceC1206770hOq
            public final void LIZ(Object obj) {
                C775540UNp c775540UNp;
                AiChatActivityStateModelValue aiChatActivityStateModelValue;
                if ((obj instanceof C775540UNp) && (c775540UNp = (C775540UNp) obj) != null && (aiChatActivityStateModelValue = c775540UNp.LIZ) != null) {
                    int i = C775470UNi.LIZ[aiChatActivityStateModelValue.ordinal()];
                    if (i != 1) {
                        if (i != 2) {
                            throw new NoWhenBranchMatchedException();
                        }
                    } else {
                        C866680XsV c866680XsVU = this.LIZ.U();
                        if (c866680XsVU != null) {
                            c866680XsVU.Yk1(PauseActionType.FORCE_PAUSE);
                        }
                    }
                }
            }
        }), TuplesKt.to(stateType4, new InterfaceC1206770hOq() { // from class: X.0UO3
            @Override // X.InterfaceC1206770hOq
            public final void LIZ(Object obj) {
                C866680XsV c866680XsVU;
                C0UO5 c0uo5;
                AiAsrStateValue aiAsrStateValue = null;
                if ((obj instanceof C0UO5) && (c0uo5 = (C0UO5) obj) != null) {
                    aiAsrStateValue = c0uo5.LIZ;
                }
                if (aiAsrStateValue == AiAsrStateValue.RECORDING && (c866680XsVU = this.LIZ.U()) != null) {
                    c866680XsVU.Yk1(PauseActionType.FORCE_PAUSE);
                }
            }
        }), TuplesKt.to(stateType5, new InterfaceC1206770hOq() { // from class: X.0hPh
            @Override // X.InterfaceC1206770hOq
            public final void LIZ(Object obj) {
                C866680XsV c866680XsVU;
                C1205920hNT c1205920hNT;
                AiChatShareStateValue aiChatShareStateValue = null;
                if ((obj instanceof C1205920hNT) && (c1205920hNT = (C1205920hNT) obj) != null) {
                    aiChatShareStateValue = c1205920hNT.LIZ;
                }
                if (aiChatShareStateValue == AiChatShareStateValue.SELECTED && (c866680XsVU = this.LIZ.U()) != null) {
                    c866680XsVU.Yk1(PauseActionType.FORCE_PAUSE);
                }
            }
        }), TuplesKt.to(stateType8, new InterfaceC1206770hOq() { // from class: X.0UNm
            @Override // X.InterfaceC1206770hOq
            public final void LIZ(Object obj) {
                C866680XsV c866680XsVU;
                C775530UNo c775530UNo;
                AiChatEntityStateValue aiChatEntityStateValue = null;
                if ((obj instanceof C775530UNo) && (c775530UNo = (C775530UNo) obj) != null) {
                    aiChatEntityStateValue = c775530UNo.LIZ;
                }
                if (aiChatEntityStateValue == AiChatEntityStateValue.SHOW && (c866680XsVU = this.LIZ.U()) != null) {
                    c866680XsVU.Yk1(PauseActionType.FORCE_PAUSE);
                }
            }
        }), TuplesKt.to(stateType6, new InterfaceC1206770hOq() { // from class: X.0UNx
            @Override // X.InterfaceC1206770hOq
            public final void LIZ(Object obj) {
                C866680XsV c866680XsVU;
                C0UO0 c0uo0;
                AiChatRuyiPlayerStateValue aiChatRuyiPlayerStateValue = null;
                if ((obj instanceof C0UO0) && (c0uo0 = (C0UO0) obj) != null) {
                    aiChatRuyiPlayerStateValue = c0uo0.LIZ;
                }
                if (aiChatRuyiPlayerStateValue == AiChatRuyiPlayerStateValue.PLAYING && (c866680XsVU = this.LIZ.U()) != null) {
                    c866680XsVU.Yk1(PauseActionType.FORCE_PAUSE);
                }
            }
        }), TuplesKt.to(stateType7, new InterfaceC1206770hOq() { // from class: X.0UNy
            @Override // X.InterfaceC1206770hOq
            public final void LIZ(Object obj) {
                C866680XsV c866680XsVU;
                C0UO0 c0uo0;
                AiChatRuyiPlayerStateValue aiChatRuyiPlayerStateValue = null;
                if ((obj instanceof C0UO0) && (c0uo0 = (C0UO0) obj) != null) {
                    aiChatRuyiPlayerStateValue = c0uo0.LIZ;
                }
                if (aiChatRuyiPlayerStateValue == AiChatRuyiPlayerStateValue.PLAYING && (c866680XsVU = this.LIZ.U()) != null) {
                    c866680XsVU.Yk1(PauseActionType.FORCE_PAUSE);
                }
            }
        }), TuplesKt.to(stateType9, new InterfaceC1206770hOq() { // from class: X.0UNr
            @Override // X.InterfaceC1206770hOq
            public final void LIZ(Object obj) {
                C866680XsV c866680XsVU;
                C775570UNs c775570UNs;
                AiMediaContextStateValue aiMediaContextStateValue = null;
                if ((obj instanceof C775570UNs) && (c775570UNs = (C775570UNs) obj) != null) {
                    aiMediaContextStateValue = c775570UNs.LIZ;
                }
                if (aiMediaContextStateValue == AiMediaContextStateValue.PAUSE && (c866680XsVU = this.LIZ.U()) != null) {
                    c866680XsVU.Yk1(PauseActionType.FORCE_PAUSE);
                }
            }
        }));
        this.f = new AObjectS164S0100000_26(this, 130);
    }

    @Override // X.C882050YcC
    public final void T(C1207240hPb<AiVideoCardInfo> c1207240hPb) {
        String id;
        C1184770gpM<VideoPlayState> c1184770gpM;
        C1207240hPb<AiVideoCardInfo> model = c1207240hPb;
        Intrinsics.checkNotNullParameter(model, "model");
        C866680XsV c866680XsVU = U();
        if (c866680XsVU != null && (c1184770gpM = c866680XsVU.b) != null) {
            c1184770gpM.observeForever(this.f);
        }
        InterfaceC1206880hP1 interfaceC1206880hP1 = model.f;
        if (interfaceC1206880hP1 != null) {
            interfaceC1206880hP1.LJIJJLI(this.d, this);
        }
        InterfaceC1207410hPs interfaceC1207410hPs = model.i;
        if (interfaceC1207410hPs != null) {
            FeedStructModel feedStructModel = model.d;
            if (feedStructModel != null) {
                id = feedStructModel.getId();
            } else {
                id = null;
            }
            C1207430hPu c1207430hPuLIZIZ = interfaceC1207410hPs.LIZIZ(id);
            if (c1207430hPuLIZIZ != null) {
                ((ArrayList) c1207430hPuLIZIZ.LJ).add(this);
            }
        }
    }

    @Override // X.InterfaceC1207070hPK
    public final void LJLIIIL(StateType stateType, Object obj) {
        Intrinsics.checkNotNullParameter(stateType, "stateType");
        InterfaceC1206770hOq interfaceC1206770hOq = this.e.get(stateType);
        if (interfaceC1206770hOq != null) {
            interfaceC1206770hOq.LIZ(obj);
        }
    }

    @Override // X.InterfaceC1207420hPt
    public final void LLLLZ(AiChatCardState oldState, AiChatCardState newState, C1207430hPu model) {
        C866680XsV c866680XsVU;
        Intrinsics.checkNotNullParameter(oldState, "oldState");
        Intrinsics.checkNotNullParameter(newState, "newState");
        Intrinsics.checkNotNullParameter(model, "model");
        if (newState == AiChatCardState.DETACH) {
            C866680XsV c866680XsVU2 = U();
            if (c866680XsVU2 != null) {
                c866680XsVU2.q.postValue(new C866670XsU(false));
            }
            C866680XsV c866680XsVU3 = U();
            if (c866680XsVU3 != null) {
                c866680XsVU3.Yk1(PauseActionType.FORCE_PAUSE);
                c866680XsVU3.b.postValue(VideoPlayState.IDLE);
                return;
            }
            return;
        }
        if (newState != AiChatCardState.ATTACH || (c866680XsVU = U()) == null) {
            return;
        }
        c866680XsVU.q.postValue(new C866670XsU(true));
    }
}
