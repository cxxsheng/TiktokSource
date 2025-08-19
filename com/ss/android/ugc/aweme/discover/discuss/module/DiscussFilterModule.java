package com.ss.android.ugc.aweme.discover.discuss.module;

import X.C0Z4G;
import X.C0Z4H;
import X.C0Z4L;
import X.C0ZCK;
import X.C0ZCL;
import X.C0ZHL;
import X.C1181120gjT;
import X.C897930Z4i;
import Y.AObjectS159S0100000_21;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.net.RequestType;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.net.ResponseType;
import com.ss.android.ugc.aweme.search.model.SearchResultParam;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS852S0100000_21;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes15.dex */
public final class DiscussFilterModule extends BaseModule implements C0Z4L {
    public final Lazy d = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 312));
    public final Lazy e = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 313));
    public final Lazy f = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 311));
    public final MutableLiveData<C0Z4G> g = new MutableLiveData<>();

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule
    public final void LLLLLLLZIL(C0ZHL moduleContext) {
        Intrinsics.checkNotNullParameter(moduleContext, "moduleContext");
        super.LLLLLLLZIL(moduleContext);
        C0Z4H c0z4h = (C0Z4H) this.d.getValue();
        if (c0z4h != null) {
            c0z4h.LJJIIZI(moduleContext.LIZIZ, new AObjectS159S0100000_21(this, 149));
        }
        C0Z4H c0z4h2 = (C0Z4H) this.d.getValue();
        if (c0z4h2 != null) {
            c0z4h2.LJLJJL(this);
        }
    }

    @Override // X.C0Z4L
    public final void LLLLLZL(RequestType requestType, ResponseType responseType, Map<String, Object> params) {
        String str;
        SearchResultParam searchResultParamLJIIIZ;
        JSONObject jSONObject;
        Intrinsics.checkNotNullParameter(requestType, "requestType");
        Intrinsics.checkNotNullParameter(responseType, "responseType");
        Intrinsics.checkNotNullParameter(params, "params");
        if (requestType == RequestType.REFRESH) {
            C0ZCK.N3.getClass();
            if (!C0ZCL.LIZIZ(params)) {
                C0ZHL c0zhlB0 = B0();
                if (c0zhlB0 != null && (searchResultParamLJIIIZ = C897930Z4i.LJIIIZ(c0zhlB0)) != null) {
                    try {
                        String clientEngineExtra = searchResultParamLJIIIZ.getClientEngineExtra();
                        if (clientEngineExtra != null && clientEngineExtra.length() > 0) {
                            jSONObject = new JSONObject(clientEngineExtra);
                        } else {
                            jSONObject = new JSONObject();
                        }
                        jSONObject.remove("discuss_sort_type");
                        jSONObject.remove("discuss_extra");
                        searchResultParamLJIIIZ.setClientEngineExtra(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.d.dis5.mod.DiscussFilterModule$Companion", "removeDiscussParam", "java/lang/Throwable", ProfileManager.VERSION);
                        C1181120gjT.LIZJ("DiscussFilterModule", "removeDiscussParam failed", th);
                    }
                }
                Object obj = params.get("client_engine_extra");
                if ((obj instanceof String) && (str = (String) obj) != null && str.length() != 0) {
                    JSONObject jSONObject2 = new JSONObject(str);
                    jSONObject2.remove("discuss_sort_type");
                    jSONObject2.remove("discuss_extra");
                    params.put("client_engine_extra", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2));
                    return;
                }
                return;
            }
            C0Z4G value = this.g.getValue();
            if (value != null) {
                params.put("_is_independent_recall", Boolean.valueOf(value.LIZLLL()));
            }
        }
    }
}
