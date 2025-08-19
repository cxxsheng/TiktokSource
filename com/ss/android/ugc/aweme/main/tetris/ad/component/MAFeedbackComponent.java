package com.ss.android.ugc.aweme.main.tetris.ad.component;

import X.C039G;
import X.C0O4K;
import X.C0UEC;
import X.C215293197g;
import X.C966390b98;
import android.os.Bundle;
import bolts.Task;
import com.bytedance.ad.common.uaid.identity.UAIDDelegate;
import com.bytedance.ad.common.zaid.ZAIDUtils;
import com.bytedance.ies.android.base.runtime.depend.IAppLogDepend;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.commercialize.log.UAIDABConfig;
import com.ss.android.ugc.aweme.tetris.BaseComponent;
import com.ss.android.ugc.aweme.tetris.State;
import com.ss.android.ugc.aweme.utils.PrivacyPolicyAgreementUtils;
import defpackage.ZAIDABConfig;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.Callable;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class MAFeedbackComponent extends BaseComponent<C0UEC> {
    public static final /* synthetic */ Collection a;

    static {
        ArrayList arrayList = new ArrayList(2);
        a = arrayList;
        arrayList.add(new C0O4K(101, 0, State.ON_CREATE, false, "onCreate"));
        arrayList.add(new C0O4K(102, 0, State.ON_DESTROY, false, "onDestroy"));
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent, X.C0O4J
    public final Collection<C0O4K<State>> getComponentMessages() {
        return a;
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent, X.C0O4J
    public final String key() {
        return "MAFeedbackComponent";
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent
    public final void run(int i, State state, Bundle bundle, C039G c039g, boolean z) {
        super.run(i, state, bundle, c039g, z);
        if (i == 101) {
            C215293197g.LIZIZ.LJJJIL().LIZIZ();
            if (PrivacyPolicyAgreementUtils.isUserAgreePrivacyPolicy() && ((C966390b98) ZAIDABConfig.LIZIZ.getValue()).LIZ()) {
                Task.callInBackground(new Callable() { // from class: X.0HMb
                    @Override // java.util.concurrent.Callable
                    public final Object call() {
                        C443910HMc c443910HMc = (C443910HMc) UAIDABConfig.LIZIZ.getValue();
                        if (c443910HMc.LIZ()) {
                            C0HMQ c0hmq = UAIDDelegate.LIZ;
                            C0HMN c0hmn = new C0HMN() { // from class: X.0HMh
                                @Override // X.C0HMN
                                public final void LIZ(C443940HMf result, boolean z2) {
                                    Intrinsics.checkNotNullParameter(result, "result");
                                    IAppLogDepend iAppLogDepend = C1544500qBZ.LIZIZ;
                                    if (iAppLogDepend != null) {
                                        StringBuilder sb = StringBuilderCache.get();
                                        sb.append("fetch ");
                                        sb.append(z2);
                                        iAppLogDepend.onEventV3Map("uaid_fetch", MapsKt__MapsKt.mapOf(TuplesKt.to("msg", StringBuilderCache.release(sb)), TuplesKt.to("err_code", result.LIZIZ), TuplesKt.to("carrier", result.LIZJ), TuplesKt.to("vendor", result.LIZLLL)));
                                    }
                                }
                            };
                            Iterator it = ((Map) UAIDDelegate.LIZIZ.getValue()).entrySet().iterator();
                            while (it.hasNext()) {
                                C0HMM c0hmm = (C0HMM) ((Map.Entry) it.next()).getValue();
                                c0hmm.getClass();
                                c0hmm.LIZJ.add(c0hmn);
                            }
                        }
                        return ZAIDUtils.LIZIZ.LJFF(AppContextManager.INSTANCE.getApplicationContext(), new C0HMS(new C0HMQ(c443910HMc.LIZ(), new C0HMO(c443910HMc.LIZJ().LIZ(), c443910HMc.LIZJ().LIZJ()), new C0HMO(c443910HMc.LJ().LIZ(), c443910HMc.LJ().LIZJ()), new C0HMO(c443910HMc.LJFF().LIZ(), c443910HMc.LJFF().LIZJ())), c443910HMc.LIZIZ()));
                    }
                });
                return;
            }
            return;
        }
        if (i == 102) {
            C215293197g.LIZIZ.LJJJIL().LIZIZ();
        }
    }
}
