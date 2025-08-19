package com.ss.android.ugc.pendant_base.enhance_pendant.feed;

import X.C1132310fSk;
import X.C1132970fTo;
import X.C1132990fTq;
import X.C1133650fUu;
import X.C1135420fXl;
import X.C1139710feg;
import X.C1397970mNE;
import X.C1690660tzJ;
import X.InterfaceC1132230fSc;
import X.InterfaceC1659530tB6;
import Y.ACallableS120S0200000_25;
import Y.ACallableS412S0100000_25;
import Y.AConsumerS112S0100000_25;
import bolts.Task;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent;
import com.ss.android.ugc.aweme.goldbooster.GoldBoosterDowngradeImpl;
import com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterService;
import com.ss.android.ugc.aweme.normalize.NormalizedExtendData;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import com.ss.android.ugc.pendant.ability.GoldPendantService;
import com.ss.android.ugc.pendant_base.enhance_pendant.EnhanceMainSwitch;
import io.reactivex.subjects.PublishSubject;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS498S0200000_25;
import kotlin.jvm.internal.ALambdaS856S0100000_25;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes19.dex */
public final class EnhancePendantComponent extends AbsFeedComponent {
    public String j;
    public int k;
    public final Lazy l;

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, X.C0O4J
    public final String key() {
        return "EnhancePendantComponent";
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EnhancePendantComponent(InterfaceC1659530tB6 feedContext) {
        super(feedContext);
        Intrinsics.checkNotNullParameter(feedContext, "feedContext");
        this.j = "";
        this.k = 10;
        this.l = LazyKt__LazyJVMKt.lazy(new ALambdaS856S0100000_25(this, 457));
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void handlePauseP(C1690660tzJ params) {
        Intrinsics.checkNotNullParameter(params, "params");
        super.handlePauseP(params);
        this.a.feedPlayerContext().removeObserverForever((C1397970mNE) this.l.getValue());
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void handleResumeP(C1690660tzJ params) {
        Intrinsics.checkNotNullParameter(params, "params");
        super.handleResumeP(params);
        this.a.feedPlayerContext().observerForever((C1397970mNE) this.l.getValue());
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onPageSelected(int i) {
        InterfaceC1132230fSc interfaceC1132230fSc;
        String str;
        super.onPageSelected(i);
        if (C1132310fSk.LIZJ != null && C1132310fSk.LJFF && (interfaceC1132230fSc = (InterfaceC1132230fSc) GoldPendantService.INSTANCE.query(InterfaceC1132230fSc.class)) != null) {
            NormalizedExtendData normalizedExtendData = C1132310fSk.LIZJ;
            if (normalizedExtendData != null) {
                str = normalizedExtendData.LIZIZ;
            } else {
                str = null;
            }
            interfaceC1132230fSc.LLI(str, null);
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void LJJLIIIJJI(List<? extends Aweme> list, boolean z) {
        Intrinsics.checkNotNullParameter(list, "list");
        if (!EnhanceMainSwitch.LIZ()) {
            return;
        }
        Task.callInBackground(new ACallableS120S0200000_25(list, this, 8));
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void LJJJLZIJ(List<? extends Aweme> list, boolean z) {
        PublishSubject<C1139710feg<C1133650fUu>> publishSubjectProcessBarResponse;
        String requestId;
        int iOptInt;
        C1132970fTo c1132970fToLJFF;
        String strLIZJ;
        JSONObject jSONObject;
        Intrinsics.checkNotNullParameter(list, "list");
        if (EnhanceMainSwitch.LIZ()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("EnhancePendantComponent, handleRefreshResult listsize=");
            sb.append(list.size());
            C1135420fXl.LIZ(StringBuilderCache.release(sb));
            C1133650fUu barResponse = GoldBoosterDowngradeImpl.LIZ().getBarResponse();
            if (barResponse != null) {
                Task.callInBackground(new ACallableS412S0100000_25(list, 34));
                try {
                    C1132990fTq c1132990fTqLJJIJIIJIL = barResponse.LJJIJIIJIL();
                    if (c1132990fTqLJJIJIIJIL != null && (c1132970fToLJFF = c1132990fTqLJJIJIIJIL.LJFF()) != null && (strLIZJ = c1132970fToLJFF.LIZJ()) != null && (jSONObject = FormatExtensionKtKt.toJSONObject(strLIZJ)) != null) {
                        iOptInt = jSONObject.optInt("video_show_time");
                    } else {
                        iOptInt = 10;
                    }
                    this.k = iOptInt;
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.pen.enhance_pendant.f.EnhancePendantComponent", "handleRefreshResult", "java/lang/Throwable", ProfileManager.VERSION);
                }
            } else {
                IGoldBoosterService iGoldBoosterServiceLIZ = GoldBoosterDowngradeImpl.LIZ();
                if (iGoldBoosterServiceLIZ != null && (publishSubjectProcessBarResponse = iGoldBoosterServiceLIZ.processBarResponse()) != null) {
                    publishSubjectProcessBarResponse.subscribe(new AConsumerS112S0100000_25((Function1) new ALambdaS498S0200000_25(this, (EnhancePendantComponent) list, (List<? extends Aweme>) 76), 154));
                }
            }
            if ((!list.isEmpty()) && list.get(0).getRequestId() != null && (requestId = list.get(0).getRequestId()) != null && requestId.length() > 0) {
                this.j = list.get(0).getRequestId();
            }
        }
    }
}
