package com.ss.android.ugc.aweme.familiar.friends_story.ui;

import com.ss.android.ugc.aweme.familiar.story.StoryFlowPageState;
import com.ss.android.ugc.aweme.feed.bean.FamiliarFeed;
import com.ss.android.ugc.aweme.feed.bean.FamiliarFeedList;
import com.ss.android.ugc.aweme.feed.preload.refactor.FamiliarFeedStashType;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.familiar.friends_story.ui.StoryFlowFragment$loadLocalStashedList$1", f = "StoryFlowFragment.kt", i = {}, l = {683}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes21.dex */
public final class StoryFlowFragment$loadLocalStashedList$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public int label;
    public final /* synthetic */ StoryFlowFragment this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StoryFlowFragment$loadLocalStashedList$1(StoryFlowFragment storyFlowFragment, Continuation<? super StoryFlowFragment$loadLocalStashedList$1> continuation) {
        super(2, continuation);
        this.this$0 = storyFlowFragment;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new StoryFlowFragment$loadLocalStashedList$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.familiar.friends_story.ui.StoryFlowFragment$loadLocalStashedList$1$1", f = "StoryFlowFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.familiar.friends_story.ui.StoryFlowFragment$loadLocalStashedList$1$1, reason: invalid class name */
    /* loaded from: classes17.dex */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ FamiliarFeedList $list;
        public int label;
        public final /* synthetic */ StoryFlowFragment this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(FamiliarFeedList familiarFeedList, StoryFlowFragment storyFlowFragment, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$list = familiarFeedList;
            this.this$0 = storyFlowFragment;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$list, this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                Ref.BooleanRef booleanRef = new Ref.BooleanRef();
                FamiliarFeedList familiarFeedList = this.$list;
                if (familiarFeedList != null) {
                    StoryFlowFragment storyFlowFragment = this.this$0;
                    List<FamiliarFeed> items = familiarFeedList.getItems();
                    if (items != null && !items.isEmpty()) {
                        storyFlowFragment.s.LJJLIIIJ(FamiliarFeedStashType.CACHE, familiarFeedList.getItems());
                        booleanRef.element = true;
                    }
                }
                if (!booleanRef.element) {
                    this.this$0.HV(StoryFlowPageState.LOADING);
                }
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x00cc A[RETURN] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r12) throws java.lang.Throwable {
        /*
            r11 = this;
            java.lang.Object r8 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r11.label
            r7 = 1
            if (r0 == 0) goto L11
            if (r0 != r7) goto Lcd
            kotlin.ResultKt.throwOnFailure(r12)
        Le:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L11:
            kotlin.ResultKt.throwOnFailure(r12)
            X.0jg1 r2 = com.ss.android.ugc.aweme.familiar.friends_story.util.Story2DiskCache.LIZIZ
            r6 = 0
            r5 = 0
            if (r2 == 0) goto Lb3
            java.lang.String r1 = com.ss.android.ugc.aweme.familiar.friends_story.util.Story2DiskCache.LIZ()
            java.util.concurrent.locks.ReentrantReadWriteLock r0 = com.ss.android.ugc.aweme.familiar.friends_story.util.Story2DiskCache.LIZIZ()     // Catch: java.lang.Exception -> L73 java.lang.Throwable -> Ld8
            java.util.concurrent.locks.ReentrantReadWriteLock$ReadLock r0 = r0.readLock()     // Catch: java.lang.Exception -> L73 java.lang.Throwable -> Ld8
            r0.lock()     // Catch: java.lang.Exception -> L73 java.lang.Throwable -> Ld8
            java.util.Map<java.lang.String, com.ss.android.ugc.aweme.feed.bean.InteractiveInfo> r0 = com.ss.android.ugc.aweme.familiar.friends_story.util.Story2DiskCache.LIZJ     // Catch: java.lang.Exception -> L73 java.lang.Throwable -> Ld8
            java.util.LinkedHashMap r0 = (java.util.LinkedHashMap) r0     // Catch: java.lang.Exception -> L73 java.lang.Throwable -> Ld8
            r0.clear()     // Catch: java.lang.Exception -> L73 java.lang.Throwable -> Ld8
            X.0jfu r0 = r2.LJI(r1)     // Catch: java.lang.Exception -> L73 java.lang.Throwable -> Ld8
            if (r0 == 0) goto L3b
            java.io.InputStream[] r0 = r0.a     // Catch: java.lang.Exception -> L73 java.lang.Throwable -> Ld8
            r0 = r0[r6]     // Catch: java.lang.Exception -> L73 java.lang.Throwable -> Ld8
            goto L3c
        L3b:
            r0 = r5
        L3c:
            if (r0 == 0) goto La4
            java.io.ObjectInputStream r9 = new java.io.ObjectInputStream     // Catch: java.lang.Exception -> L73 java.lang.Throwable -> Ld8
            r9.<init>(r0)     // Catch: java.lang.Exception -> L73 java.lang.Throwable -> Ld8
            java.lang.Object r1 = r9.readObject()     // Catch: java.lang.Exception -> L71 java.lang.Throwable -> Ldb
            boolean r0 = r1 instanceof java.util.List     // Catch: java.lang.Exception -> L71 java.lang.Throwable -> Ldb
            if (r0 == 0) goto L4e
            java.util.List r1 = (java.util.List) r1     // Catch: java.lang.Exception -> L71 java.lang.Throwable -> Ldb
            goto L4f
        L4e:
            r1 = r5
        L4f:
            if (r1 == 0) goto La5
            java.util.Iterator r3 = r1.iterator()     // Catch: java.lang.Exception -> L71 java.lang.Throwable -> Ldb
        L55:
            boolean r0 = r3.hasNext()     // Catch: java.lang.Exception -> L71 java.lang.Throwable -> Ldb
            if (r0 == 0) goto La5
            java.lang.Object r0 = r3.next()     // Catch: java.lang.Exception -> L71 java.lang.Throwable -> Ldb
            com.ss.android.ugc.aweme.familiar.friends_story.util.Story2DiskModel r0 = (com.ss.android.ugc.aweme.familiar.friends_story.util.Story2DiskModel) r0     // Catch: java.lang.Exception -> L71 java.lang.Throwable -> Ldb
            java.lang.String r2 = r0.getAid()     // Catch: java.lang.Exception -> L71 java.lang.Throwable -> Ldb
            if (r2 == 0) goto L55
            com.ss.android.ugc.aweme.feed.bean.InteractiveInfo r1 = r0.getInteractiveInfo()     // Catch: java.lang.Exception -> L71 java.lang.Throwable -> Ldb
            java.util.Map<java.lang.String, com.ss.android.ugc.aweme.feed.bean.InteractiveInfo> r0 = com.ss.android.ugc.aweme.familiar.friends_story.util.Story2DiskCache.LIZJ     // Catch: java.lang.Exception -> L71 java.lang.Throwable -> Ldb
            r0.put(r2, r1)     // Catch: java.lang.Exception -> L71 java.lang.Throwable -> Ldb
            goto L55
        L71:
            r10 = move-exception
            goto L75
        L73:
            r10 = move-exception
            r9 = r5
        L75:
            java.lang.String r3 = "c.s.a.u.aw.fa.fri2.uti.sto9"
            java.lang.String r2 = "lodfdis3"
            java.lang.String r1 = "java/lang/Exception"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r10, r3, r2, r1, r0)     // Catch: java.lang.Throwable -> Ld5
            java.lang.String r4 = "Story2DiskCache"
            java.lang.StringBuilder r0 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> Ld5
            r0.<init>()     // Catch: java.lang.Throwable -> Ld5
            java.lang.String r3 = "getCommentListFromDisk error, uid = "
            com.ss.android.ugc.aweme.account.service.IAccountUserService r0 = com.ss.android.ugc.aweme.account.AccountProxyService.userService()     // Catch: java.lang.Throwable -> Ld5
            java.lang.String r2 = r0.getCurUserId()     // Catch: java.lang.Throwable -> Ld5
            java.lang.String r0 = "getCurUserId(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r2, r0)     // Catch: java.lang.Throwable -> Ld5
            java.lang.String r1 = ", e = "
            java.lang.String r0 = r10.getMessage()     // Catch: java.lang.Throwable -> Ld5
            java.lang.String r0 = O.O.C(r3, r2, r1, r0)     // Catch: java.lang.Throwable -> Ld5
            com.ss.android.agilelogger.ALog.i(r4, r0)     // Catch: java.lang.Throwable -> Ld5
            goto La5
        La4:
            r9 = r5
        La5:
            com.bytedance.common.utility.io.IOUtils.close(r9)
            java.util.concurrent.locks.ReentrantReadWriteLock r0 = com.ss.android.ugc.aweme.familiar.friends_story.util.Story2DiskCache.LIZIZ()
            java.util.concurrent.locks.ReentrantReadWriteLock$ReadLock r0 = r0.readLock()
            r0.unlock()
        Lb3:
            X.0ceG r0 = X.C1024130ceG.h
            com.ss.android.ugc.aweme.feed.bean.FamiliarFeedList r3 = r0.LJ(r6)
            kotlinx.coroutines.MainCoroutineDispatcher r2 = kotlinx.coroutines.Dispatchers.getMain()
            com.ss.android.ugc.aweme.familiar.friends_story.ui.StoryFlowFragment$loadLocalStashedList$1$1 r1 = new com.ss.android.ugc.aweme.familiar.friends_story.ui.StoryFlowFragment$loadLocalStashedList$1$1
            com.ss.android.ugc.aweme.familiar.friends_story.ui.StoryFlowFragment r0 = r11.this$0
            r1.<init>(r3, r0, r5)
            r11.label = r7
            java.lang.Object r0 = kotlinx.coroutines.BuildersKt.withContext(r2, r1, r11)
            if (r0 != r8) goto Le
            return r8
        Lcd:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        Ld5:
            r1 = move-exception
            r5 = r9
            goto Ld9
        Ld8:
            r1 = move-exception
        Ld9:
            r9 = r5
            goto Ldc
        Ldb:
            r1 = move-exception
        Ldc:
            com.bytedance.common.utility.io.IOUtils.close(r9)
            java.util.concurrent.locks.ReentrantReadWriteLock r0 = com.ss.android.ugc.aweme.familiar.friends_story.util.Story2DiskCache.LIZIZ()
            java.util.concurrent.locks.ReentrantReadWriteLock$ReadLock r0 = r0.readLock()
            r0.unlock()
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.familiar.friends_story.ui.StoryFlowFragment$loadLocalStashedList$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
