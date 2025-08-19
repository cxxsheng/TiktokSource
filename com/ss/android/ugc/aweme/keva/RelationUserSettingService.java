package com.ss.android.ugc.aweme.keva;

import com.bytedance.keva.Keva;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS317S0000000_19;

/* loaded from: classes13.dex */
public final class RelationUserSettingService {
    public static final RelationUserSettingService INSTANCE = new RelationUserSettingService();
    public static final Lazy userRepo$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS317S0000000_19.get$arr$(739));

    private final Keva getUserRepo() {
        return (Keva) userRepo$delegate.getValue();
    }

    public final int getAutoFollowBackToggleStatus() {
        return getUserRepo().getInt("secret_auto_follow_back", 0);
    }

    public final void saveAutoFollowBackToggleStatus(int i) {
        getUserRepo().storeInt("secret_auto_follow_back", i);
    }
}
