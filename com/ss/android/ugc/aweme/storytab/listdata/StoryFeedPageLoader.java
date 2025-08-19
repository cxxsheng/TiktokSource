package com.ss.android.ugc.aweme.storytab.listdata;

import X.C19512111Fk;
import X.C2253271D1e;
import X.C972660bJF;
import X.C982190bYc;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.service.IAccountUserService;
import com.ss.android.ugc.aweme.closefriends.service.MomentService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.FeedItemList;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.storytab.data.Story24FeedListResp;
import com.ss.android.ugc.aweme.storytab.data.Story24NetRepo;
import com.ss.android.ugc.aweme.storytab.exp.StoryTabSettings;
import com.xiaomi.mipush.sdk.Constants;
import io.reactivex.subjects.PublishSubject;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class StoryFeedPageLoader {
    public final User LIZ;
    public final Story24NetRepo LIZIZ = Story24NetRepo.LIZ;
    public final PublishSubject<C982190bYc> LIZJ;
    public Story24FeedListResp LIZLLL;
    public final int LJ;
    public Boolean LJFF;

    public StoryFeedPageLoader(User user) {
        this.LIZ = user;
        PublishSubject<C982190bYc> publishSubjectCreate = PublishSubject.create();
        Intrinsics.checkNotNullExpressionValue(publishSubjectCreate, "create(...)");
        this.LIZJ = publishSubjectCreate;
        this.LJ = StoryTabSettings.LIZ().LIZLLL();
    }

    public final void LIZJ(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PageLoader, ");
        sb.append(hashCode());
        sb.append(", ");
        sb.append(str);
        C2253271D1e.LJ("post_data", StringBuilderCache.release(sb));
    }

    public final void LJFF(Story24FeedListResp story24FeedListResp) {
        List<Aweme> arrayList;
        String uid;
        int i;
        List<Aweme> awemeList = story24FeedListResp.getAwemeList();
        if (awemeList == null || (arrayList = CollectionsKt___CollectionsKt.toMutableList((Collection) awemeList)) == null) {
            arrayList = new ArrayList<>();
        }
        if (arrayList.isEmpty()) {
            return;
        }
        FeedItemList feedItemList = new FeedItemList();
        feedItemList.setItems(arrayList);
        IAccountUserService iAccountUserServiceUserService = AccountProxyService.get().userService();
        User user = this.LIZ;
        if (user == null || (uid = user.getUid()) == null) {
            uid = "";
        }
        if (iAccountUserServiceUserService.isMe(uid)) {
            i = 1000;
        } else {
            i = Constants.ASSEMBLE_PUSH_RETRY_INTERVAL;
        }
        C19512111Fk.LIZIZ.syncAwemeItemToManager(feedItemList, false, 38, i);
        story24FeedListResp.setAwemeList(arrayList);
    }

    public static C982190bYc LJI(Story24FeedListResp story24FeedListResp, boolean z) {
        boolean hasMore;
        List<Aweme> awemeList = story24FeedListResp.getAwemeList();
        if (awemeList == null) {
            awemeList = CollectionsKt__CollectionsKt.emptyList();
        }
        if (!z && story24FeedListResp.f != null) {
            hasMore = false;
        } else {
            hasMore = story24FeedListResp.getHasMore();
        }
        return new C982190bYc(z, awemeList, hasMore, story24FeedListResp.LJJLIIIJLLLLLLLZ());
    }

    public static void LIZ(C972660bJF c972660bJF, boolean z) {
        int i;
        int i2;
        if (MomentService.INSTANCE.LJFF()) {
            i = 8;
        } else {
            i = 0;
        }
        c972660bJF.LJIIJJI(i);
        if (z) {
            i2 = 2;
        } else {
            i2 = 1;
        }
        c972660bJF.LJIIJ(Integer.valueOf(i2));
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x00bb  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LIZIZ(boolean r12, kotlin.coroutines.Continuation<? super kotlin.Result<com.ss.android.ugc.aweme.storytab.data.Story24FeedListResp>> r13) {
        /*
            r11 = this;
            r7 = r12
            boolean r0 = r13 instanceof com.ss.android.ugc.aweme.storytab.listdata.StoryFeedPageLoader$loadMore$1
            if (r0 == 0) goto Lbb
            r5 = r13
            com.ss.android.ugc.aweme.storytab.listdata.StoryFeedPageLoader$loadMore$1 r5 = (com.ss.android.ugc.aweme.storytab.listdata.StoryFeedPageLoader$loadMore$1) r5
            int r2 = r5.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto Lbb
            int r2 = r2 - r1
            r5.label = r2
        L13:
            java.lang.Object r1 = r5.result
            java.lang.Object r4 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r5.label
            r6 = 1
            if (r0 == 0) goto L5b
            if (r0 != r6) goto Lc2
            long r9 = r5.J$0
            boolean r7 = r5.Z$0
            java.lang.Object r5 = r5.L$0
            com.ss.android.ugc.aweme.storytab.listdata.StoryFeedPageLoader r5 = (com.ss.android.ugc.aweme.storytab.listdata.StoryFeedPageLoader) r5
            kotlin.ResultKt.throwOnFailure(r1)
            kotlin.Result r1 = (kotlin.Result) r1
            java.lang.Object r6 = r1.m1875unboximpl()
        L31:
            r8 = 0
            r5.LIZLLL(r6, r7, r8, r9)
            boolean r0 = kotlin.Result.m1873isSuccessimpl(r6)
            if (r0 == 0) goto L58
            boolean r0 = kotlin.Result.m1872isFailureimpl(r6)
            if (r0 == 0) goto L59
            r0 = 0
        L42:
            com.ss.android.ugc.aweme.storytab.data.Story24FeedListResp r0 = (com.ss.android.ugc.aweme.storytab.data.Story24FeedListResp) r0
            if (r0 == 0) goto L49
            r5.LJFF(r0)
        L49:
            r5.LIZLLL = r0
            if (r7 == 0) goto L58
            if (r0 == 0) goto L58
            io.reactivex.subjects.PublishSubject<X.0bYc> r1 = r5.LIZJ
            X.0bYc r0 = LJI(r0, r8)
            r1.onNext(r0)
        L58:
            return r6
        L59:
            r0 = r6
            goto L42
        L5b:
            kotlin.ResultKt.throwOnFailure(r1)
            com.ss.android.ugc.aweme.storytab.data.Story24FeedListResp r0 = r11.LIZLLL
            if (r0 == 0) goto Lb5
            long r1 = r0.LJJLIIIJLJLI()
        L66:
            java.lang.StringBuilder r3 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "loadMore, fromDetail:"
            r3.append(r0)
            r3.append(r7)
            java.lang.String r0 = ", maxTimestamp:"
            r3.append(r0)
            r3.append(r1)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r3)
            r11.LIZJ(r0)
            X.0bJF r3 = new X.0bJF
            r3.<init>()
            com.ss.android.ugc.aweme.profile.model.User r0 = r11.LIZ
            if (r0 == 0) goto L90
            java.lang.String r0 = r0.getUid()
            if (r0 != 0) goto L92
        L90:
            java.lang.String r0 = ""
        L92:
            r3.LJIIL(r0)
            r3.LJIIIIZZ(r1)
            int r0 = r11.LJ
            r3.LJI(r0)
            LIZ(r3, r6)
            long r9 = java.lang.System.currentTimeMillis()
            com.ss.android.ugc.aweme.storytab.data.Story24NetRepo r0 = r11.LIZIZ
            r5.L$0 = r11
            r5.Z$0 = r7
            r5.J$0 = r9
            r5.label = r6
            java.lang.Object r6 = r0.LIZ(r3, r5)
            if (r6 != r4) goto Lb8
            return r4
        Lb5:
            r1 = 0
            goto L66
        Lb8:
            r5 = r11
            goto L31
        Lbb:
            com.ss.android.ugc.aweme.storytab.listdata.StoryFeedPageLoader$loadMore$1 r5 = new com.ss.android.ugc.aweme.storytab.listdata.StoryFeedPageLoader$loadMore$1
            r5.<init>(r11, r13)
            goto L13
        Lc2:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.storytab.listdata.StoryFeedPageLoader.LIZIZ(boolean, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:54:0x010f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LJ(boolean r15, kotlin.coroutines.Continuation<? super kotlin.Result<com.ss.android.ugc.aweme.storytab.data.Story24FeedListResp>> r16) {
        /*
            Method dump skipped, instructions count: 286
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.storytab.listdata.StoryFeedPageLoader.LJ(boolean, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0069  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZLLL(java.lang.Object r10, boolean r11, boolean r12, long r13) {
        /*
            Method dump skipped, instructions count: 290
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.storytab.listdata.StoryFeedPageLoader.LIZLLL(java.lang.Object, boolean, boolean, long):void");
    }
}
