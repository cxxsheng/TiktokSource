package com.ss.android.ugc.aweme.detail.extensions.mob;

import X.C03BA;
import X.C0M1U;
import X.InterfaceC1351270l9u;
import X.InterfaceC566440M3j;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import com.ss.android.ugc.aweme.analysis.Analysis;
import com.ss.android.ugc.aweme.analysis.AnalysisProvider;
import com.ss.android.ugc.aweme.base.component.AnalysisStayTimeFragmentComponent;
import com.ss.android.ugc.aweme.detail.extensions.DetailFeedContext;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.ArrayList;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS538S0200000_13;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public final class DetailMobAbility implements InterfaceC1351270l9u, AnalysisProvider {
    public final FragmentActivity a;
    public final Lazy b;
    public AnalysisStayTimeFragmentComponent c;

    @Override // com.ss.android.ugc.aweme.analysis.AnalysisProvider
    public final Analysis getAnalysis() {
        Analysis analysis = new Analysis();
        analysis.setLabelName("others_homepage");
        return analysis;
    }

    @Override // X.InterfaceC1351270l9u
    public final void LJJIIZI() {
        final DetailFeedMobExtension detailFeedMobExtension = (DetailFeedMobExtension) this.b.getValue();
        if (detailFeedMobExtension != null) {
            ((ArrayList) ((C0M1U) ViewModelProviders.of(this.a).get(C0M1U.class)).a).add(new C03BA() { // from class: X.0M3D
                @Override // X.C03BA
                public final void LIZ(C03B7 trackParams, Aweme aweme, IFeedViewHolder videoViewHolder) {
                    Intrinsics.checkNotNullParameter(trackParams, "trackParams");
                    Intrinsics.checkNotNullParameter(videoViewHolder, "videoViewHolder");
                    detailFeedMobExtension.provideViewHolderParams(trackParams, aweme, videoViewHolder);
                }
            });
        }
    }

    @Override // X.InterfaceC1351270l9u
    public final void LJJJLZIJ(boolean z) {
        AnalysisStayTimeFragmentComponent analysisStayTimeFragmentComponent = this.c;
        if (analysisStayTimeFragmentComponent != null) {
            analysisStayTimeFragmentComponent.LIZIZ(z);
        }
    }

    @Override // X.InterfaceC1351270l9u
    public final void LJJLI(Fragment detailPageFragment) {
        AnalysisStayTimeFragmentComponent.IEvent iEventStayTimeEvent;
        Intrinsics.checkNotNullParameter(detailPageFragment, "detailPageFragment");
        DetailFeedMobExtension detailFeedMobExtension = (DetailFeedMobExtension) this.b.getValue();
        if (detailFeedMobExtension != null && detailFeedMobExtension.enableStayTime()) {
            this.c = new AnalysisStayTimeFragmentComponent(detailPageFragment, true, false, this);
            DetailFeedMobExtension detailFeedMobExtension2 = (DetailFeedMobExtension) this.b.getValue();
            if (detailFeedMobExtension2 != null && (iEventStayTimeEvent = detailFeedMobExtension2.stayTimeEvent()) != null) {
                AnalysisStayTimeFragmentComponent analysisStayTimeFragmentComponent = this.c;
                Intrinsics.checkNotNull(analysisStayTimeFragmentComponent);
                analysisStayTimeFragmentComponent.getClass();
                analysisStayTimeFragmentComponent.e = iEventStayTimeEvent;
            }
        }
    }

    public DetailMobAbility(FragmentActivity detailActivity, DetailFeedContext detailFeedContext) {
        Intrinsics.checkNotNullParameter(detailActivity, "detailActivity");
        Intrinsics.checkNotNullParameter(detailFeedContext, "detailFeedContext");
        this.a = detailActivity;
        this.b = LazyKt__LazyJVMKt.lazy(new ALambdaS538S0200000_13(detailActivity, detailFeedContext, 10));
    }

    @Override // X.InterfaceC1351270l9u
    public final boolean LJJLIIIJ(final Object obj, String panelEventName) {
        DetailFeedMobExtension detailFeedMobExtension;
        Intrinsics.checkNotNullParameter(panelEventName, "panelEventName");
        Object obj2 = null;
        if (TypeIntrinsics.isMutableMap(obj)) {
            obj2 = obj;
        }
        if (obj2 != null) {
            DetailFeedMobExtension detailFeedMobExtension2 = (DetailFeedMobExtension) this.b.getValue();
            if (detailFeedMobExtension2 == null) {
                return false;
            }
            return detailFeedMobExtension2.appendParamForPanelEvent(panelEventName, new InterfaceC566440M3j() { // from class: X.0M3E
                @Override // X.InterfaceC566440M3j
                public final InterfaceC566440M3j LJI(Object value, String key) {
                    Intrinsics.checkNotNullParameter(key, "key");
                    Intrinsics.checkNotNullParameter(value, "value");
                    ((Map) obj).put(key, String.valueOf(value));
                    return this;
                }
            });
        }
        if (!(obj instanceof JSONObject) || obj == null || (detailFeedMobExtension = (DetailFeedMobExtension) this.b.getValue()) == null) {
            return false;
        }
        return detailFeedMobExtension.appendParamForPanelEvent(panelEventName, new InterfaceC566440M3j() { // from class: X.0M3F
            @Override // X.InterfaceC566440M3j
            public final InterfaceC566440M3j LJI(Object value, String key) throws JSONException {
                Intrinsics.checkNotNullParameter(key, "key");
                Intrinsics.checkNotNullParameter(value, "value");
                ((JSONObject) obj).putOpt(key, value);
                return this;
            }
        });
    }
}
