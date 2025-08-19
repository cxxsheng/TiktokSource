package com.ss.android.ugc.aweme.openplatform.auth;

import X.AbstractC2334861GKz;
import X.C1314010kBo;
import X.C535900KtF;
import X.C807920Vfv;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.openplatform.entity.auth.AuthInfoV4Response;
import com.ss.android.ugc.aweme.openplatform.viewmodel.AuthLevelViewModel;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS903S0100000_19;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes47.dex */
public final class LynxAuthFragment$Companion$newInstance$1 extends AbstractC2334861GKz {
    public final /* synthetic */ LynxAuthFragment LIZ;
    public final /* synthetic */ AuthLevelViewModel LIZIZ;

    @Override // X.AbstractC2334861GKz
    public final void LIZ(AuthInfoV4Response auth) {
        Intrinsics.checkNotNullParameter(auth, "auth");
        final String str = this.LIZIZ.d;
        final LynxAuthFragment lynxAuthFragment = this.LIZ;
        if (auth.status_code == 0 && auth.error_code == 0 && 1 != 0) {
            try {
                final String json = new Gson().toJson(auth);
                C807920Vfv.LIZ.LIZIZ(str, json);
                if (C1314010kBo.LIZ().LJIIIIZZ()) {
                    ThreadUtils.runOnUiThread(new Runnable() { // from class: X.1GKp
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            lynxAuthFragment.vV().updateGlobalProps(MapsKt__MapsKt.mutableMapOf(TuplesKt.to("aweme_auth_lynx_auth_info", json)));
                            lynxAuthFragment.onEvent("aweme_auth_lynx_auth_info", new JSONObject().put(str, json));
                        }
                    });
                } else {
                    lynxAuthFragment.vV().updateGlobalProps(MapsKt__MapsKt.mutableMapOf(TuplesKt.to("aweme_auth_lynx_auth_info", json)));
                    lynxAuthFragment.onEvent("aweme_auth_lynx_auth_info", new JSONObject().put(str, json));
                }
                lynxAuthFragment.mobEvent("aweme_auth_lynx_auth_info_get", null);
                C535900KtF.LJ("LynxAuthFragment", "request authInfo opt");
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.o.aut.LynxAuthFragment$Companion$newInstance$1", "onAuthInfoGet", "java/lang/Exception", ProfileManager.VERSION);
                C535900KtF.LIZLLL("LynxAuthFragment", e);
                lynxAuthFragment.mobEvent("aweme_auth_lynx_auth_info_error", new ALambdaS903S0100000_19(e, 527));
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LynxAuthFragment$Companion$newInstance$1(LynxAuthFragment lynxAuthFragment, AuthLevelViewModel authLevelViewModel) {
        super(lynxAuthFragment);
        this.LIZ = lynxAuthFragment;
        this.LIZIZ = authLevelViewModel;
    }
}
