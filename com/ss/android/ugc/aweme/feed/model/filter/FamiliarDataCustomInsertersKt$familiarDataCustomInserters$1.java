package com.ss.android.ugc.aweme.feed.model.filter;

import X.C1020750cYo;
import X.InterfaceC1020340cY9;
import X.InterfaceC1020390cYE;
import com.ss.android.ugc.aweme.feed.bean.FamiliarFeedList;
import com.ss.android.ugc.aweme.feed.model.BaseFamiliarModel;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendFunction;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes17.dex */
public /* synthetic */ class FamiliarDataCustomInsertersKt$familiarDataCustomInserters$1 extends FunctionReferenceImpl implements Function2<InterfaceC1020340cY9<C1020750cYo<FamiliarFeedList>, BaseFamiliarModel<InterfaceC1020390cYE>>, Continuation<? super Boolean>, Object>, SuspendFunction {
    public static final FamiliarDataCustomInsertersKt$familiarDataCustomInserters$1 INSTANCE = new FamiliarDataCustomInsertersKt$familiarDataCustomInserters$1();

    public FamiliarDataCustomInsertersKt$familiarDataCustomInserters$1() {
        super(2, FamiliarDataCustomInsertersKt.class, "newStoryFlowInserter", "newStoryFlowInserter(Lcom/ss/android/ugc/aweme/handler/TetrisHandler$Chain;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 1);
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x008a  */
    @Override // kotlin.jvm.functions.Function2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invoke(X.InterfaceC1020340cY9<X.C1020750cYo<com.ss.android.ugc.aweme.feed.bean.FamiliarFeedList>, com.ss.android.ugc.aweme.feed.model.BaseFamiliarModel<X.InterfaceC1020390cYE>> r7, kotlin.coroutines.Continuation<? super java.lang.Boolean> r8) {
        /*
            r6 = this;
            int r0 = com.ss.android.ugc.aweme.feed.model.filter.FamiliarDataCustomInsertersKt.LIZ
            boolean r0 = com.ss.android.ugc.aweme.familiar.friends_story.exp.StoryExpManager.LIZ()
            r3 = 0
            if (r0 == 0) goto Lbf
            com.ss.android.ugc.aweme.service.RelationService r0 = com.ss.android.ugc.aweme.service.RelationService.INSTANCE
            X.105g r1 = r0.recUserService()
            java.lang.Object r0 = r7.LIZIZ()
            X.0G80 r0 = (X.C0G80) r0
            java.lang.Object r0 = r0.getData()
            com.ss.android.ugc.aweme.feed.bean.FamiliarFeedList r0 = (com.ss.android.ugc.aweme.feed.bean.FamiliarFeedList) r0
            r2 = 0
            if (r0 == 0) goto Lbc
            java.util.List r0 = r0.LJJLIIJ()
        L22:
            r1.LJ(r0)
            X.119Z r5 = X.C119Z.LIZ
            java.lang.Object r0 = r7.LIZIZ()
            X.0G80 r0 = (X.C0G80) r0
            java.lang.Object r0 = r0.getData()
            com.ss.android.ugc.aweme.feed.bean.FamiliarFeedList r0 = (com.ss.android.ugc.aweme.feed.bean.FamiliarFeedList) r0
            if (r0 == 0) goto L39
            java.util.List r2 = r0.getItems()
        L39:
            r1 = 1
            if (r2 != 0) goto L46
            java.lang.String r0 = "tryInsertWaterfallNewFriendNotice fail, 列表为 null"
            X.C119Z.LJIIIZ(r0)
        L41:
            java.lang.Boolean r0 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r1)
            return r0
        L46:
            boolean r0 = r2.isEmpty()
            r0 = r0 ^ 1
            if (r0 == 0) goto L7e
            boolean r0 = r2 instanceof java.util.Collection
            if (r0 == 0) goto L61
            r0 = r2
            java.util.Collection r0 = (java.util.Collection) r0
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto L61
        L5b:
            java.lang.String r0 = "tryInsertWaterfallNewFriendNotice fail, curlist is cache"
            X.C119Z.LJIIIZ(r0)
            goto L41
        L61:
            java.util.Iterator r4 = r2.iterator()
        L65:
            boolean r0 = r4.hasNext()
            if (r0 == 0) goto L5b
            java.lang.Object r0 = r4.next()
            com.ss.android.ugc.aweme.newfollow.model.BaseFlowFeed r0 = (com.ss.android.ugc.aweme.newfollow.model.BaseFlowFeed) r0
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r0.getAweme()
            if (r0 == 0) goto L7e
            int r0 = r0.isFromFamiliarCache()
            if (r0 != r1) goto L7e
            goto L65
        L7e:
            boolean r0 = r5.LIZIZ(r2)
            if (r0 == 0) goto L8a
            java.lang.String r0 = "tryInsertWaterfallNewFriendNotice fail, 列表中已经存在朋友通知胶囊"
            X.C119Z.LJIIIZ(r0)
            goto L41
        L8a:
            com.ss.android.ugc.aweme.familiar.service.FamiliarTabService r0 = com.ss.android.ugc.aweme.familiar.service.FamiliarTabService.INSTANCE
            com.ss.android.ugc.aweme.familiar.service.IFamiliarTabBaseService r0 = r0.baseService()
            boolean r0 = r0.LLILZIL()
            if (r0 == 0) goto Laf
            int r0 = X.C119Z.LJII()
            if (r0 <= 0) goto La9
            java.lang.String r0 = "tryInsertWaterfallNewFriendNotice, 底 tab,有朋友通知时展示"
            X.C119Z.LJIIIZ(r0)
            com.ss.android.ugc.aweme.feed.bean.FamiliarFeed r0 = X.C986003mZ.LIZ()
            r2.add(r3, r0)
            goto L41
        La9:
            java.lang.String r0 = "tryInsertWaterfallNewFriendNotice, 底 tab,无朋友通知不展示"
            X.C119Z.LJIIIZ(r0)
            goto L41
        Laf:
            java.lang.String r0 = "tryInsertWaterfallNewFriendNotice, 顶 tab,常驻"
            X.C119Z.LJIIIZ(r0)
            com.ss.android.ugc.aweme.feed.bean.FamiliarFeed r0 = X.C986003mZ.LIZ()
            r2.add(r3, r0)
            goto L41
        Lbc:
            r0 = r2
            goto L22
        Lbf:
            java.lang.Boolean r0 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r3)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.model.filter.FamiliarDataCustomInsertersKt$familiarDataCustomInserters$1.invoke(X.0cY9, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
