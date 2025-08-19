package com.ss.android.ugc.aweme.challenge.api.preload;

import X.C0M1M;
import X.C1233480i5v;
import X.C1304140jvt;
import X.InterfaceC1882210yyG;
import android.os.Bundle;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.challenge.ab.ChallengeFirstPageLoadNum;
import com.ss.android.ugc.aweme.challenge.api.ChallengeApi;
import com.ss.android.ugc.aweme.challenge.model.ChallengeAwemeList;
import java.io.IOException;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class ChallengeAwemeListNetPreload implements InterfaceC1882210yyG<Object, Unit> {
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
            boolean z = bundle.getBoolean("extra_challenge_is_hashtag", false);
            String string2 = bundle.getString("aweme_id", "");
            String string3 = bundle.getString("extra_challenge_from");
            if (string3 == null || string3.length() == 0) {
                string3 = bundle.getString("enter_from");
            }
            Lazy lazy = ChallengeFirstPageLoadNum.LIZ;
            ChallengeAwemeList challengeAwemeListLIZ = ChallengeApi.LIZ(string, string2, 0L, ((Number) ChallengeFirstPageLoadNum.LIZ.getValue()).intValue(), 2, z, "challenge_video", null, 0, null, string3, 0L, false, false);
            Intrinsics.checkNotNullExpressionValue(challengeAwemeListLIZ, "getChallengeAwemeList(...)");
            C1304140jvt.LIZ(challengeAwemeListLIZ);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.cha2.api.pre1.cha83", "pre", "java/lang/Exception", ProfileManager.VERSION);
        }
    }
}
