package com.ss.android.ugc.aweme.challenge.api.preload;

import X.C0M1M;
import X.C1233480i5v;
import X.C1304140jvt;
import X.InterfaceC1882210yyG;
import android.os.Bundle;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.challenge.api.ChallengeApi;
import com.ss.android.ugc.aweme.challenge.api.ChallengeApiUtils;
import com.ss.android.ugc.aweme.challenge.model.ChallengeDetail;
import java.io.IOException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class ChallengeDetailNetPreload implements InterfaceC1882210yyG<Object, Unit> {
    @Override // X.InterfaceC1882230yyI
    public boolean enable(Bundle bundle) {
        return true;
    }

    @Override // X.InterfaceC1882210yyG
    public C1233480i5v getPreloadStrategy() {
        return C0M1M.LIZ();
    }

    @Override // X.InterfaceC1882210yyG
    public boolean handleException(IOException iOException) throws IOException {
        throw iOException;
    }

    @Override // X.InterfaceC1882210yyG
    public /* bridge */ /* synthetic */ Unit preload(Bundle bundle, Function1<? super Class<Object>, ? extends Object> function1) {
        preload2(bundle, function1);
        return Unit.INSTANCE;
    }

    /* renamed from: preload, reason: avoid collision after fix types in other method */
    public void preload2(Bundle bundle, Function1<? super Class<Object>, ? extends Object> create) {
        Intrinsics.checkNotNullParameter(create, "create");
        if (bundle == null) {
            return;
        }
        try {
            String string = bundle.getString("id");
            if (TextUtils.isEmpty(string)) {
                string = bundle.getString("cid");
            }
            int i = bundle.getInt("click_reason", 0);
            boolean z = bundle.getBoolean("extra_challenge_is_hashtag", false);
            String str = ChallengeApi.LIZ;
            ChallengeDetail challengeDetailLIZIZ = ChallengeApiUtils.LIZIZ(ChallengeApiUtils.LIZ(i, string, null, z));
            Intrinsics.checkNotNullExpressionValue(challengeDetailLIZIZ, "queryChallenge(...)");
            C1304140jvt.LIZ(challengeDetailLIZIZ);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.cha2.api.pre1.cha51", "pre", "java/lang/Exception", ProfileManager.VERSION);
        }
    }
}
