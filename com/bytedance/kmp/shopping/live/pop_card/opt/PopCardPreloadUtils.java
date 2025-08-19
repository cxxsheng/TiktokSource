package com.bytedance.kmp.shopping.live.pop_card.opt;

import com.GlobalProxyLancet;
import com.bytedance.kmp.shopping.live.api.pop_card.model.PopCardResponse;
import com.bytedance.kmp.shopping.live.pop_card.repository.PopCardRepository;
import com.bytedance.kmp.shopping.live.room.LiveRoomInfo;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Deferred;

/* loaded from: classes54.dex */
public final class PopCardPreloadUtils {
    public static final /* synthetic */ int LJI = 0;
    public final LiveRoomInfo LIZ;
    public final PopCardRepository LIZIZ;
    public final CoroutineScope LIZJ;
    public Deferred<PopCardResponse> LIZLLL;
    public long LJ;
    public long LJFF;

    public final void LIZIZ() {
        this.LIZLLL = BuildersKt__Builders_commonKt.async$default(this.LIZJ, null, null, new PopCardPreloadUtils$preloadCardEnter$1(this, null), 3, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x0074  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LIZ(kotlin.coroutines.Continuation<? super X.C0FGB> r16) {
        /*
            Method dump skipped, instructions count: 327
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.kmp.shopping.live.pop_card.opt.PopCardPreloadUtils.LIZ(kotlin.coroutines.Continuation):java.lang.Object");
    }

    public PopCardPreloadUtils(LiveRoomInfo roomInfo, PopCardRepository repository) {
        CoroutineScope coroutineScope = CoroutineScopeKt.CoroutineScope(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookDefault());
        Intrinsics.checkNotNullParameter(roomInfo, "roomInfo");
        Intrinsics.checkNotNullParameter(repository, "repository");
        Intrinsics.checkNotNullParameter(coroutineScope, "coroutineScope");
        this.LIZ = roomInfo;
        this.LIZIZ = repository;
        this.LIZJ = coroutineScope;
    }
}
