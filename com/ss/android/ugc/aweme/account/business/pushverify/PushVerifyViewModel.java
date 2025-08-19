package com.ss.android.ugc.aweme.account.business.pushverify;

import X.C0VJL;
import X.C793440Uxf;
import Y.AConsumerS106S0100000_19;
import android.app.Application;
import androidx.lifecycle.AndroidViewModel;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment;
import com.ss.android.ugc.aweme.account.business.common.Scene;
import com.ss.android.ugc.aweme.account.business.common.Step;
import com.ss.android.ugc.aweme.account.business.network.NetworkHelper;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS903S0100000_19;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class PushVerifyViewModel extends AndroidViewModel {
    public BaseAccountFlowFragment a;
    public C0VJL b;
    public String c;
    public TransmitHandler d;
    public String e;
    public String f;
    public boolean g;

    public final void Yk1() {
        String str = this.c;
        if (str != null) {
            BaseAccountFlowFragment fragment = this.a;
            if (fragment == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mFragment");
                fragment = null;
            }
            Scene scene = Scene.LOGIN;
            Step step = Step.PUSH_VERIFY;
            Intrinsics.checkNotNullParameter(fragment, "fragment");
            Intrinsics.checkNotNullParameter(scene, "scene");
            Intrinsics.checkNotNullParameter(step, "step");
            NetworkHelper.LJJIII(fragment, new C793440Uxf(fragment, scene, step, MapsKt__MapsKt.mapOf(TuplesKt.to("aid", String.valueOf(AppContextManager.INSTANCE.getAppId())), TuplesKt.to("token", str)))).doOnSuccess(new AConsumerS106S0100000_19((Function1) new ALambdaS903S0100000_19(this, 276), 85)).LJIIL();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PushVerifyViewModel(Application application) {
        super(application);
        Intrinsics.checkNotNullParameter(application, "application");
    }
}
