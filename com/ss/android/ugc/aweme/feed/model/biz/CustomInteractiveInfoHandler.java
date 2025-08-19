package com.ss.android.ugc.aweme.feed.model.biz;

import X.C1020750cYo;
import X.InterfaceC1020310cY6;
import X.InterfaceC1020340cY9;
import X.InterfaceC1020390cYE;
import com.ss.android.ugc.aweme.feed.bean.FamiliarFeedList;
import com.ss.android.ugc.aweme.feed.model.BaseFamiliarModel;
import kotlin.Deprecated;
import kotlin.ReplaceWith;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineDispatcher;

@Deprecated(message = "FTFeedOptExp 全量后删除", replaceWith = @ReplaceWith(expression = "瀑布流逻辑,暂不迁移", imports = {}))
/* loaded from: classes21.dex */
public final class CustomInteractiveInfoHandler implements InterfaceC1020310cY6<C1020750cYo<FamiliarFeedList>, BaseFamiliarModel<InterfaceC1020390cYE>> {
    @Override // X.InterfaceC1020310cY6
    public CoroutineDispatcher dispatcher() {
        return null;
    }

    @Override // X.InterfaceC1020310cY6
    public boolean canHandle(InterfaceC1020340cY9<C1020750cYo<FamiliarFeedList>, BaseFamiliarModel<InterfaceC1020390cYE>> chain) {
        Intrinsics.checkNotNullParameter(chain, "chain");
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x00de A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00df  */
    @Override // X.InterfaceC1020310cY6
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object handle(X.InterfaceC1020340cY9<X.C1020750cYo<com.ss.android.ugc.aweme.feed.bean.FamiliarFeedList>, com.ss.android.ugc.aweme.feed.model.BaseFamiliarModel<X.InterfaceC1020390cYE>> r9, kotlin.coroutines.Continuation<? super kotlin.Unit> r10) throws java.lang.Throwable {
        /*
            r8 = this;
            com.ss.android.ugc.aweme.familiar.story.exp.StoryExpService r0 = com.ss.android.ugc.aweme.familiar.story.exp.StoryExpService.INSTANCE
            boolean r0 = r0.isNewStoryListEnable()
            if (r0 == 0) goto Ld0
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
            java.lang.Object r0 = r9.request()
            X.0cYo r0 = (X.C1020750cYo) r0
            DATA r0 = r0.LIZ
            com.ss.android.ugc.aweme.feed.bean.FamiliarFeedList r0 = (com.ss.android.ugc.aweme.feed.bean.FamiliarFeedList) r0
            if (r0 == 0) goto L4a
            java.util.List r0 = r0.getItems()
            if (r0 == 0) goto L4a
            java.util.Iterator r5 = r0.iterator()
        L23:
            boolean r0 = r5.hasNext()
            if (r0 == 0) goto L4a
            java.lang.Object r4 = r5.next()
            com.ss.android.ugc.aweme.feed.bean.FamiliarFeed r4 = (com.ss.android.ugc.aweme.feed.bean.FamiliarFeed) r4
            com.ss.android.ugc.aweme.familiar.friends_story.util.Story2DiskModel r2 = new com.ss.android.ugc.aweme.familiar.friends_story.util.Story2DiskModel
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r4.getAweme()
            if (r0 == 0) goto L3d
            java.lang.String r1 = r0.getAid()
            if (r1 != 0) goto L3f
        L3d:
            java.lang.String r1 = ""
        L3f:
            com.ss.android.ugc.aweme.feed.bean.InteractiveInfo r0 = r4.LJJLIIIJLJLI()
            r2.<init>(r1, r0)
            r3.add(r2)
            goto L23
        L4a:
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.familiar.friends_story.util.Story2DiskCache.LIZ
            java.lang.String r6 = "putCommentToDisk error, uid = "
            X.0jg1 r4 = com.ss.android.ugc.aweme.familiar.friends_story.util.Story2DiskCache.LIZIZ
            if (r4 == 0) goto Ld0
            java.lang.String r1 = com.ss.android.ugc.aweme.familiar.friends_story.util.Story2DiskCache.LIZ()
            r7 = 0
            java.util.concurrent.locks.ReentrantReadWriteLock r0 = com.ss.android.ugc.aweme.familiar.friends_story.util.Story2DiskCache.LIZIZ()     // Catch: java.lang.Exception -> L7f java.lang.Throwable -> La8
            java.util.concurrent.locks.ReentrantReadWriteLock$WriteLock r0 = r0.writeLock()     // Catch: java.lang.Exception -> L7f java.lang.Throwable -> La8
            r0.lock()     // Catch: java.lang.Exception -> L7f java.lang.Throwable -> La8
            X.0jfz r2 = r4.LJFF(r1)     // Catch: java.lang.Exception -> L7f java.lang.Throwable -> La8
            if (r2 == 0) goto L6d
            X.0jfv r1 = r2.LIZJ()     // Catch: java.lang.Exception -> L7f java.lang.Throwable -> La8
            goto L6e
        L6d:
            r1 = r7
        L6e:
            if (r1 == 0) goto Lbf
            java.io.ObjectOutputStream r0 = new java.io.ObjectOutputStream     // Catch: java.lang.Exception -> L7f java.lang.Throwable -> La8
            r0.<init>(r1)     // Catch: java.lang.Exception -> L7f java.lang.Throwable -> La8
            r0.writeObject(r3)     // Catch: java.lang.Exception -> L7c java.lang.Throwable -> Lab
            r2.LIZIZ()     // Catch: java.lang.Exception -> L7c java.lang.Throwable -> Lab
            goto Lbe
        L7c:
            r5 = move-exception
            r7 = r0
            goto L80
        L7f:
            r5 = move-exception
        L80:
            java.lang.String r3 = "c.s.a.u.aw.fa.fri2.uti.sto9"
            java.lang.String r2 = "putdis3"
            java.lang.String r1 = "java/lang/Exception"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r5, r3, r2, r1, r0)     // Catch: java.lang.Throwable -> La8
            java.lang.String r3 = "Story2DiskCache"
            com.ss.android.ugc.aweme.account.service.IAccountUserService r0 = com.ss.android.ugc.aweme.account.AccountProxyService.userService()     // Catch: java.lang.Throwable -> La8
            java.lang.String r2 = r0.getCurUserId()     // Catch: java.lang.Throwable -> La8
            java.lang.String r0 = "getCurUserId(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r2, r0)     // Catch: java.lang.Throwable -> La8
            java.lang.String r1 = ", e = "
            java.lang.String r0 = r5.getMessage()     // Catch: java.lang.Throwable -> La8
            java.lang.String r0 = O.O.C(r6, r2, r1, r0)     // Catch: java.lang.Throwable -> La8
            com.ss.android.agilelogger.ALog.i(r3, r0)     // Catch: java.lang.Throwable -> La8
            goto Lbf
        La8:
            r1 = move-exception
            r0 = r7
            goto Lac
        Lab:
            r1 = move-exception
        Lac:
            com.bytedance.common.utility.io.IOUtils.close(r0)
            java.util.concurrent.locks.ReentrantReadWriteLock r0 = com.ss.android.ugc.aweme.familiar.friends_story.util.Story2DiskCache.LIZIZ()
            java.util.concurrent.locks.ReentrantReadWriteLock$WriteLock r0 = r0.writeLock()
            r0.unlock()
            r4.flush()
            throw r1
        Lbe:
            r7 = r0
        Lbf:
            com.bytedance.common.utility.io.IOUtils.close(r7)
            java.util.concurrent.locks.ReentrantReadWriteLock r0 = com.ss.android.ugc.aweme.familiar.friends_story.util.Story2DiskCache.LIZIZ()
            java.util.concurrent.locks.ReentrantReadWriteLock$WriteLock r0 = r0.writeLock()
            r0.unlock()
            r4.flush()
        Ld0:
            java.lang.Object r0 = r9.request()
            java.lang.Object r1 = r9.LIZ(r0, r10)
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            if (r1 != r0) goto Ldf
            return r1
        Ldf:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.model.biz.CustomInteractiveInfoHandler.handle(X.0cY9, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
