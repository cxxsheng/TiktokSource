package com.ss.android.ugc.aweme.search.ai.specificbiz.container.card.quick.text.presenter;

import X.AbstractC1206910hP4;
import X.C1184770gpM;
import X.C1184790gpO;
import X.C1200500hEj;
import X.C1204130hKa;
import X.C1205890hNQ;
import X.C1207090hPM;
import X.C1207210hPY;
import X.C1207240hPb;
import X.C1207330hPk;
import X.C1207620hQD;
import X.C1208130hR2;
import X.C1208250hRE;
import X.C1208270hRG;
import X.C1208350hRO;
import X.C1208570hRk;
import X.C1209580hTN;
import X.C963880b55;
import X.InterfaceC1206880hP1;
import X.InterfaceC1206940hP7;
import Y.AObjectS164S0100000_26;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.search.ai.commonbiz.component.text.viewmodel.AiTextRenderState;
import com.ss.android.ugc.aweme.search.ai.commonbiz.component.text.viewmodel.AiTextTypeWriterState;
import com.ss.android.ugc.aweme.search.ai.specificbiz.container.card.quick.text.AiTextCardState;
import com.ss.android.ugc.aweme.search.ai.specificbiz.container.module.state.core.StateType;
import com.ss.android.ugc.aweme.search.ai.specificbiz.container.module.stream.AiStreamTypingStateValue;
import com.ss.ugc.android.cachalot.core.model.FeedStructModel;
import com.xiaomi.camera.sdk.BuildConfig;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.ALambdaS857S0100000_26;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class AiTextPresenter extends BaseTextCardPresenter {
    public final Lazy i = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 640));
    public final AObjectS164S0100000_26 j = new AObjectS164S0100000_26(this, 123);
    public final AObjectS164S0100000_26 k = new AObjectS164S0100000_26(this, 122);
    public final AObjectS164S0100000_26 l = new AObjectS164S0100000_26(this, 125);

    /* renamed from: m, reason: collision with root package name */
    public final AObjectS164S0100000_26 f12024m = new AObjectS164S0100000_26(this, 124);
    public final C1207090hPM n = new InterfaceC1206940hP7<C1204130hKa>() { // from class: X.0hPM
        @Override // X.InterfaceC1206940hP7
        public final void LLIZ(C1204130hKa c1204130hKa, C1204130hKa c1204130hKa2) {
            String id;
            FeedStructModel feedStructModel;
            C1204130hKa c1204130hKa3 = c1204130hKa2;
            StringBuilder sb = StringBuilderCache.get();
            C1207240hPb c1207240hPb = (C1207240hPb) this.a.b;
            if (c1207240hPb != null && (feedStructModel = c1207240hPb.d) != null) {
                id = feedStructModel.getId();
            } else {
                id = null;
            }
            sb.append(id);
            sb.append(' ');
            sb.append(c1204130hKa);
            sb.append(" -> ");
            sb.append(c1204130hKa3);
            StringBuilderCache.release(sb);
            AiStreamTypingStateValue aiStreamTypingStateValue = c1204130hKa3.LIZ;
            AiStreamTypingStateValue aiStreamTypingStateValue2 = AiStreamTypingStateValue.PAUSE;
            if (aiStreamTypingStateValue == aiStreamTypingStateValue2) {
                C1208270hRG c1208270hRGZ = this.a.Z();
                if (c1208270hRGZ != null) {
                    c1208270hRGZ.c.setValue(aiStreamTypingStateValue2);
                    return;
                }
                return;
            }
            C1208270hRG c1208270hRGZ2 = this.a.Z();
            if (c1208270hRGZ2 == null) {
                return;
            }
            c1208270hRGZ2.c.setValue(AiStreamTypingStateValue.RESUME);
        }
    };
    public final AObjectS164S0100000_26 o = new AObjectS164S0100000_26(this, BuildConfig.VERSION_CODE);

    public final C1208270hRG Z() {
        return (C1208270hRG) this.i.getValue();
    }

    @Override // com.ss.android.ugc.aweme.search.ai.specificbiz.container.card.quick.text.presenter.BaseTextCardPresenter, com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onUnBind() {
        C1184790gpO<AiTextTypeWriterState> c1184790gpO;
        C1184790gpO<C1208570hRk> c1184790gpO2;
        C1184770gpM<List<C1205890hNQ>> c1184770gpM;
        C1184790gpO<AiTextRenderState> c1184790gpO3;
        C1184790gpO<C1209580hTN> c1184790gpO4;
        InterfaceC1206880hP1 interfaceC1206880hP1;
        AbstractC1206910hP4 abstractC1206910hP4;
        super.onUnBind();
        C1207240hPb c1207240hPb = (C1207240hPb) this.b;
        if (c1207240hPb != null && (interfaceC1206880hP1 = c1207240hPb.f) != null && (abstractC1206910hP4 = (AbstractC1206910hP4) interfaceC1206880hP1.LIZ(StateType.STREAM_TYPING)) != null) {
            C1207090hPM observer = this.n;
            Intrinsics.checkNotNullParameter(observer, "observer");
            ((ArrayList) abstractC1206910hP4.LIZIZ).remove(observer);
        }
        C1208270hRG c1208270hRGZ = Z();
        if (c1208270hRGZ != null && (c1184790gpO4 = c1208270hRGZ.f) != null) {
            c1184790gpO4.removeObserver(this.j);
        }
        C1208270hRG c1208270hRGZ2 = Z();
        if (c1208270hRGZ2 != null && (c1184790gpO3 = c1208270hRGZ2.b) != null) {
            c1184790gpO3.removeObserver(this.l);
        }
        C1208250hRE c1208250hREV = V();
        if (c1208250hREV != null && (c1184770gpM = c1208250hREV.d) != null) {
            c1184770gpM.removeObserver(this.k);
        }
        C1208270hRG c1208270hRGZ3 = Z();
        if (c1208270hRGZ3 != null && (c1184790gpO2 = c1208270hRGZ3.g) != null) {
            c1184790gpO2.removeObserver(this.f12024m);
        }
        C1208270hRG c1208270hRGZ4 = Z();
        if (c1208270hRGZ4 != null && (c1184790gpO = c1208270hRGZ4.d) != null) {
            c1184790gpO.removeObserver(this.o);
        }
    }

    @Override // com.ss.android.ugc.aweme.search.ai.specificbiz.container.card.quick.text.presenter.BaseTextCardPresenter, X.C882050YcC
    public final /* bridge */ /* synthetic */ void T(C1207240hPb<C1207210hPY> c1207240hPb) {
        T(c1207240hPb);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.search.ai.specificbiz.container.card.quick.text.presenter.BaseTextCardPresenter
    public final void Y(AiTextCardState textCardState) {
        String strLJI;
        FeedStructModel feedStructModel;
        C1207210hPY c1207210hPY;
        C1208130hR2 c1208130hR2LIZLLL;
        C963880b55 c963880b55LIZLLL;
        C1207620hQD c1207620hQDLIZ;
        Intrinsics.checkNotNullParameter(textCardState, "textCardState");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AiTextPresenter: updateRenderStateFrom ");
        sb.append(textCardState);
        sb.append(", searchId=");
        C1207240hPb c1207240hPb = (C1207240hPb) this.b;
        String id = null;
        if (c1207240hPb != null && (c1207210hPY = (C1207210hPY) c1207240hPb.c) != null && (c1208130hR2LIZLLL = c1207210hPY.LIZLLL()) != null && (c963880b55LIZLLL = c1208130hR2LIZLLL.LIZLLL()) != null && (c1207620hQDLIZ = c963880b55LIZLLL.LIZ()) != null) {
            strLJI = c1207620hQDLIZ.LJI();
        } else {
            strLJI = null;
        }
        sb.append(strLJI);
        sb.append(", cardId=");
        C1207240hPb c1207240hPb2 = (C1207240hPb) this.b;
        if (c1207240hPb2 != null && (feedStructModel = c1207240hPb2.d) != null) {
            id = feedStructModel.getId();
        }
        sb.append(id);
        C1200500hEj.LJII("AiTextCard", StringBuilderCache.release(sb));
        a0(textCardState);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.search.ai.specificbiz.container.card.quick.text.presenter.BaseTextCardPresenter
    /* renamed from: W */
    public final void T(C1207240hPb<C1207210hPY> model) {
        AiTextCardState value;
        AiTextCardState value2;
        C1184790gpO<AiTextTypeWriterState> c1184790gpO;
        C1184790gpO<C1208570hRk> c1184790gpO2;
        C1184770gpM<List<C1205890hNQ>> c1184770gpM;
        C1184790gpO<AiTextRenderState> c1184790gpO3;
        C1184790gpO<C1209580hTN> c1184790gpO4;
        AbstractC1206910hP4 abstractC1206910hP4;
        C1184770gpM<AiTextCardState> c1184770gpM2;
        C1184770gpM<AiTextCardState> c1184770gpM3;
        Intrinsics.checkNotNullParameter(model, "model");
        super.T(model);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AiTextPresenter: onBind updateRenderStateFrom ");
        C1208250hRE c1208250hREV = V();
        AiStreamTypingStateValue aiStreamTypingStateValue = null;
        if (c1208250hREV != null && (c1184770gpM3 = c1208250hREV.c) != null) {
            value = c1184770gpM3.getValue();
        } else {
            value = null;
        }
        sb.append(value);
        C1200500hEj.LJII("AiTextCard", StringBuilderCache.release(sb));
        C1208250hRE c1208250hREV2 = V();
        if (c1208250hREV2 != null && (c1184770gpM2 = c1208250hREV2.c) != null) {
            value2 = c1184770gpM2.getValue();
        } else {
            value2 = null;
        }
        a0(value2);
        InterfaceC1206880hP1 interfaceC1206880hP1 = model.f;
        if (interfaceC1206880hP1 != null && (abstractC1206910hP4 = (AbstractC1206910hP4) interfaceC1206880hP1.LIZ(StateType.STREAM_TYPING)) != null) {
            abstractC1206910hP4.LIZ(this.n);
            C1204130hKa c1204130hKa = (C1204130hKa) abstractC1206910hP4.LIZ;
            if (c1204130hKa != null) {
                aiStreamTypingStateValue = c1204130hKa.LIZ;
            }
            AiStreamTypingStateValue aiStreamTypingStateValue2 = AiStreamTypingStateValue.PAUSE;
            if (aiStreamTypingStateValue == aiStreamTypingStateValue2) {
                C1208270hRG c1208270hRGZ = Z();
                if (c1208270hRGZ != null) {
                    c1208270hRGZ.c.setValue(aiStreamTypingStateValue2);
                }
            } else {
                C1208270hRG c1208270hRGZ2 = Z();
                if (c1208270hRGZ2 != null) {
                    c1208270hRGZ2.c.setValue(AiStreamTypingStateValue.RESUME);
                }
            }
        }
        C1208270hRG c1208270hRGZ3 = Z();
        if (c1208270hRGZ3 != null && (c1184790gpO4 = c1208270hRGZ3.f) != null) {
            c1184790gpO4.observe(getQContext().lifecycleOwner(), this.j);
        }
        C1208270hRG c1208270hRGZ4 = Z();
        if (c1208270hRGZ4 != null && (c1184790gpO3 = c1208270hRGZ4.b) != null) {
            c1184790gpO3.observe(getQContext().lifecycleOwner(), this.l);
        }
        C1208250hRE c1208250hREV3 = V();
        if (c1208250hREV3 != null && (c1184770gpM = c1208250hREV3.d) != null) {
            c1184770gpM.observe(getQContext().lifecycleOwner(), this.k);
        }
        C1208270hRG c1208270hRGZ5 = Z();
        if (c1208270hRGZ5 != null && (c1184790gpO2 = c1208270hRGZ5.g) != null) {
            c1184790gpO2.observe(getQContext().lifecycleOwner(), this.f12024m);
        }
        C1208270hRG c1208270hRGZ6 = Z();
        if (c1208270hRGZ6 != null && (c1184790gpO = c1208270hRGZ6.d) != null) {
            c1184790gpO.observe(getQContext().lifecycleOwner(), this.o);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void a0(AiTextCardState aiTextCardState) {
        C1207210hPY c1207210hPY;
        C1207330hPk c1207330hPkLJ;
        AiTextRenderState value;
        C1208270hRG c1208270hRGZ;
        C1184790gpO<AiTextRenderState> c1184790gpO;
        if (aiTextCardState != null) {
            int i = C1208350hRO.LIZ[aiTextCardState.ordinal()];
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i == 4) {
                            C1208270hRG c1208270hRGZ2 = Z();
                            if (c1208270hRGZ2 != null) {
                                c1208270hRGZ2.b.setValue(AiTextRenderState.TIMEOUT);
                                return;
                            }
                            return;
                        }
                    } else {
                        C1208270hRG c1208270hRGZ3 = Z();
                        if (c1208270hRGZ3 == null) {
                            return;
                        }
                        c1208270hRGZ3.b.setValue(AiTextRenderState.INTERRUPTED);
                        return;
                    }
                } else {
                    C1208270hRG c1208270hRGZ4 = Z();
                    if (c1208270hRGZ4 == null) {
                        return;
                    }
                    c1208270hRGZ4.b.setValue(AiTextRenderState.STREAMING);
                    return;
                }
            } else {
                C1208270hRG c1208270hRGZ5 = Z();
                if (c1208270hRGZ5 == null) {
                    return;
                }
                c1208270hRGZ5.b.postValue(AiTextRenderState.INIT);
                c1208270hRGZ5.a.setValue(CollectionsKt__CollectionsKt.emptyList());
                return;
            }
        }
        C1207240hPb c1207240hPb = (C1207240hPb) this.b;
        if (c1207240hPb == null || (c1207210hPY = (C1207210hPY) c1207240hPb.c) == null || (c1207330hPkLJ = c1207210hPY.LJ()) == null || !c1207330hPkLJ.LIZ()) {
            return;
        }
        C1208270hRG c1208270hRGZ6 = Z();
        if (c1208270hRGZ6 != null && (c1184790gpO = c1208270hRGZ6.b) != null) {
            value = c1184790gpO.getValue();
        } else {
            value = null;
        }
        AiTextRenderState aiTextRenderState = AiTextRenderState.END;
        if (value == aiTextRenderState || (c1208270hRGZ = Z()) == null) {
            return;
        }
        c1208270hRGZ.b.setValue(aiTextRenderState);
    }
}
