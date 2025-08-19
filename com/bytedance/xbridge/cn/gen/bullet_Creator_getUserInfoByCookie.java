package com.bytedance.xbridge.cn.gen;

import X.AbstractC1506330pC0;
import Y.AComparatorS72S0000000_19;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.core.kit.bridge.BridgeMethod;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.ugc.aweme.account.business.common.LoginMethodManager;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS377S0000000_19;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.SequencesKt___SequencesKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes13.dex */
public class bullet_Creator_getUserInfoByCookie {
    public static BridgeMethod create(final ContextProviderFactory contextProviderFactory) {
        return new AbstractC1506330pC0(contextProviderFactory) { // from class: X.0VL7
            public final String a;

            @Override // X.AbstractC1506330pC0, androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                super.onStateChanged(lifecycleOwner, event);
            }

            @Override // com.bytedance.ies.bullet.service.base.bridge.IGenericBridgeMethod
            public final String getName() {
                return this.a;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(contextProviderFactory);
                Intrinsics.checkNotNullParameter(contextProviderFactory, "contextProviderFactory");
                this.a = "getUserInfoByCookie";
            }

            @Override // X.AbstractC1506330pC0
            public final void handle(JSONObject params, InterfaceC537170KvI iReturn) throws JSONException {
                int i;
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(iReturn, "iReturn");
                LoginMethodManager.LIZ.getClass();
                List list = SequencesKt___SequencesKt.toList(SequencesKt___SequencesKt.take(SequencesKt___SequencesKt.map(SequencesKt___SequencesKt.filter(SequencesKt___SequencesKt.sortedWith(CollectionsKt___CollectionsKt.asSequence(LoginMethodManager.LIZ()), new AComparatorS72S0000000_19(66)), AFLambdaS377S0000000_19.get$arr$(270)), AFLambdaS377S0000000_19.get$arr$(271)), 5));
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("response", new JSONArray(GsonUtil.toJson(list)));
                    i = 1;
                } catch (JSONException e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ac.web.bul.get53", "h", "org/json/JSONException", ProfileManager.VERSION);
                    EnsureManager.ensureNotReachHere(e, "aweme-account-throwable");
                    i = 0;
                }
                jSONObject.put("code", i);
                iReturn.onRawSuccess(jSONObject);
            }
        };
    }
}
