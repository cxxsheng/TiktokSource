package com.ss.android.ugc.aweme.feed.alien_card.real_time;

import X.C08E2;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.Query;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.AFLambdaS331S0000000_33;

/* loaded from: classes28.dex */
public final class AlienCardTemplateRealTimeApi {
    public static final AlienCardTemplateRealTimeApi LIZ = new AlienCardTemplateRealTimeApi();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS331S0000000_33.get$arr$(223));

    public interface API {
        @GET("/aweme/v2/feed_card/detail/")
        Object getFeedCardDetail(@Query("aweme_id") long j, @Query("card_id") long j2, @Query("biz_id") String str, @Query("notify_type") Integer num, @Query("is_enter_front") boolean z, @Query("notify_extra") String str2, Continuation<? super C08E2> continuation);
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x0222  */
    /* JADX WARN: Removed duplicated region for block: B:114:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:11:0x002d  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0166 A[Catch: all -> 0x0190, TryCatch #0 {all -> 0x0190, blocks: (B:75:0x015e, B:77:0x0166, B:78:0x016a, B:79:0x018f), top: B:105:0x015e }] */
    /* JADX WARN: Removed duplicated region for block: B:78:0x016a A[Catch: all -> 0x0190, TryCatch #0 {all -> 0x0190, blocks: (B:75:0x015e, B:77:0x0166, B:78:0x016a, B:79:0x018f), top: B:105:0x015e }] */
    /* JADX WARN: Removed duplicated region for block: B:92:0x01b1  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x01ea  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x021d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LIZ(java.lang.String r24, com.ss.android.ugc.aweme.feed.alien_card.real_time.AlienCardTemplateRefreshMessage r25, com.ss.android.ugc.aweme.feed.model.Aweme r26, kotlin.coroutines.Continuation<? super com.ss.android.ugc.aweme.feed.model.Aweme> r27) {
        /*
            Method dump skipped, instructions count: 557
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.alien_card.real_time.AlienCardTemplateRealTimeApi.LIZ(java.lang.String, com.ss.android.ugc.aweme.feed.alien_card.real_time.AlienCardTemplateRefreshMessage, com.ss.android.ugc.aweme.feed.model.Aweme, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
