package com.ss.android.ugc.aweme.common.frequency;

import X.C1D6Q;
import X.C1D6Z;
import X.C2254531D6a;
import X.C2254541D6b;
import android.content.Context;
import com.bytedance.ies.beat.IBeatInitConfigProvider;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.utils.RelationLog;
import kotlin.jvm.internal.AFLambdaS407S0000000_48;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes44.dex */
public final class BeatInitConfigProviderImpl implements IBeatInitConfigProvider {
    public static volatile BeatInitConfigProviderImpl LIZIZ;
    public final C2254541D6b LIZ = new C1D6Z() { // from class: X.1D6b
        @Override // X.C1D6Z
        public final String getUid() {
            return AccountProxyService.userService().getCurUserId();
        }
    };

    public static BeatInitConfigProviderImpl LIZIZ() {
        if (LIZIZ == null) {
            synchronized (BeatInitConfigProviderImpl.class) {
                if (LIZIZ == null) {
                    LIZIZ = new BeatInitConfigProviderImpl();
                }
            }
        }
        return LIZIZ;
    }

    @Override // com.bytedance.ies.beat.IBeatInitConfigProvider
    public final C1D6Q LIZ() {
        RelationLog.i("beat_init", "spi init getFrequencyInitConfig");
        Context context = AppContextManager.INSTANCE.getApplicationContext();
        C2254541D6b injectAbility = this.LIZ;
        AFLambdaS407S0000000_48 block = AFLambdaS407S0000000_48.get$arr$(13);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(injectAbility, "injectAbility");
        Intrinsics.checkNotNullParameter(block, "block");
        C2254531D6a c2254531D6a = new C2254531D6a(injectAbility);
        c2254531D6a.LIZ = context;
        block.invoke(c2254531D6a);
        Context context2 = c2254531D6a.LIZ;
        if (context2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
        }
        Context applicationContext = context2.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "context.applicationContext");
        return new C1D6Q(applicationContext, c2254531D6a.LIZIZ, c2254531D6a.LIZJ, c2254531D6a.LIZLLL);
    }
}
