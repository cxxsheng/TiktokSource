package com.ss.android.ugc.aweme.commercialize.feed.loki.xbridgeadapter.xbridges;

import X.AbstractC1506330pC0;
import X.C1558760qYZ;
import X.C1569040qp9;
import X.C1673830tYA;
import X.C951690alQ;
import X.InterfaceC537170KvI;
import Y.AObjectS168S0100000_31;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewModelProvider;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.ss.android.ugc.aweme.ad.base.lifecycle.player.AdFeedPlayerVM;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS968S0100000_31;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes26.dex */
public final class SlidesPlayProgressMethod extends AbstractC1506330pC0 {
    public final String a;
    public boolean b;
    public final AObjectS168S0100000_31 c;
    public final Map<Integer, C1558760qYZ> d;

    @Override // X.AbstractC1506330pC0, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.ies.bullet.service.base.bridge.IGenericBridgeMethod
    public final String getName() {
        return this.a;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SlidesPlayProgressMethod(ContextProviderFactory contextProviderFactory) {
        super(contextProviderFactory);
        Intrinsics.checkNotNullParameter(contextProviderFactory, "contextProviderFactory");
        this.a = "slides_video_playback_time_add_observer";
        this.c = new AObjectS168S0100000_31(this, 56);
        this.d = new LinkedHashMap();
    }

    @Override // X.AbstractC1506330pC0
    public final void handle(JSONObject params, InterfaceC537170KvI iReturn) {
        Fragment fragmentLIZLLL;
        ViewModelProvider viewModelProviderLIZ;
        AdFeedPlayerVM adFeedPlayerVM;
        C1673830tYA<Pair<Integer, Long>> c1673830tYA;
        Fragment fragmentLIZLLL2;
        ViewModelProvider viewModelProviderLIZ2;
        AdFeedPlayerVM adFeedPlayerVM2;
        C1673830tYA<Pair<Integer, Long>> c1673830tYA2;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(iReturn, "iReturn");
        C1569040qp9 c1569040qp9 = (C1569040qp9) getContextProviderFactory().provideInstance(C1569040qp9.class);
        JSONArray jSONArrayOptJSONArray = params.optJSONArray("times");
        if (jSONArrayOptJSONArray == null) {
            return;
        }
        int iOptInt = params.optInt("index", -1);
        if (iOptInt >= 0) {
            if (c1569040qp9 != null) {
                fragmentLIZLLL2 = c1569040qp9.LIZLLL();
            } else {
                fragmentLIZLLL2 = null;
            }
            if (!this.b) {
                if (fragmentLIZLLL2 != null && (viewModelProviderLIZ2 = C951690alQ.LIZ(fragmentLIZLLL2, null, true)) != null && (adFeedPlayerVM2 = (AdFeedPlayerVM) viewModelProviderLIZ2.get(AdFeedPlayerVM.class)) != null && (c1673830tYA2 = adFeedPlayerVM2.w) != null) {
                    c1673830tYA2.observe(fragmentLIZLLL2, this.c, false);
                }
                this.b = true;
            }
            ArrayList arrayList = new ArrayList();
            int length = jSONArrayOptJSONArray.length();
            for (int i = 0; i < length; i++) {
                arrayList.add(Long.valueOf(jSONArrayOptJSONArray.optLong(i)));
            }
            if (!arrayList.isEmpty()) {
                this.d.put(Integer.valueOf(iOptInt), new C1558760qYZ(iOptInt, CollectionsKt___CollectionsKt.toLongArray(arrayList), new ALambdaS968S0100000_31(c1569040qp9, 15)));
                return;
            }
            return;
        }
        if (c1569040qp9 != null) {
            fragmentLIZLLL = c1569040qp9.LIZLLL();
        } else {
            fragmentLIZLLL = null;
        }
        if (this.b) {
            if (fragmentLIZLLL != null && (viewModelProviderLIZ = C951690alQ.LIZ(fragmentLIZLLL, null, true)) != null && (adFeedPlayerVM = (AdFeedPlayerVM) viewModelProviderLIZ.get(AdFeedPlayerVM.class)) != null && (c1673830tYA = adFeedPlayerVM.w) != null) {
                c1673830tYA.removeObserver(this.c);
            }
            this.b = false;
        }
    }
}
