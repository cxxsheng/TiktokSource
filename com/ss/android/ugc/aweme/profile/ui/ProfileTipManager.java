package com.ss.android.ugc.aweme.profile.ui;

import X.C19501111Be;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.profile.api.ProfileTipActionType;
import io.reactivex.disposables.CompositeDisposable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS336S0000000_38;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class ProfileTipManager {
    public static final Lazy<Keva> LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS336S0000000_38.get$arr$(600));
    public static boolean LJ;
    public final CompositeDisposable LIZ = new CompositeDisposable();
    public boolean LIZIZ;
    public long LIZJ;

    public static String LIZJ(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append('_');
        sb.append(AccountProxyService.userService().getCurUserId());
        return StringBuilderCache.release(sb);
    }

    public static String LIZLLL(int i, String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append('_');
        sb.append(i);
        return StringBuilderCache.release(sb);
    }

    public final void LIZIZ(int i, C19501111Be c19501111Be, ProfileTipActionType profileTipActionType, long j) {
        if (c19501111Be != null && Intrinsics.areEqual(c19501111Be.LIZLLL(), Boolean.FALSE)) {
            Keva repo = Keva.getRepo("PROFILE_SHOWED_TIP_INFO");
            repo.storeInt(LIZLLL(i, LIZJ("profile_showed_bottom_tip_id")), c19501111Be.LIZJ());
            repo.storeInt(LIZLLL(i, LIZJ("profile_showed_scene_type_id")), c19501111Be.LIZIZ());
            repo.storeInt(LIZLLL(i, LIZJ("profile_showed_bottom_tip_count")), c19501111Be.LIZ());
            repo.storeLong(LIZLLL(i, LIZJ("profile_showed_bottom_tip_time")), (System.currentTimeMillis() / 1000) - this.LIZJ);
            repo.storeInt(LIZLLL(i, LIZJ("profile_tips_action_type")), profileTipActionType.getValue());
            long j2 = 0;
            if (j != 0) {
                j2 = (j / 1000) - this.LIZJ;
            }
            repo.storeLong(LIZLLL(i, LIZJ("profile_tips_action_time")), j2);
        }
    }

    public static EventMapBuilder LIZ(EventMapBuilder eventMapBuilder, String str, Integer num, String str2, int i) {
        eventMapBuilder.appendParam("uid", str);
        eventMapBuilder.appendParam("tips_id", num);
        eventMapBuilder.appendParam("tips_title", str2);
        eventMapBuilder.appendParam("is_click", i);
        return eventMapBuilder;
    }
}
