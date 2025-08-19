package com.ss.android.ugc.aweme.feedliveshare.view;

import X.AnonymousClass1477;
import X.C10LS;
import X.C147Q;
import X.C202522146b;
import X.C777350UUo;
import android.text.TextUtils;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feedliveshare.api.FeedLiveShareConstants$FeedShareRequestActionType;
import com.ss.android.ugc.aweme.feedliveshare.api.model.AwemeListPanelParams;
import com.ss.android.ugc.aweme.feedliveshare.operators.FeedShareReplaceRequestParams;
import com.ss.android.ugc.aweme.feedliveshare.viewmodel.FeedShareCommandViewModel;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.feedliveshare.view.FeedVideoViewManager$autoPlayNextEpisodeAweme$1", f = "FeedVideoViewManager.kt", i = {}, l = {1436, 1437}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes6.dex */
public final class FeedVideoViewManager$autoPlayNextEpisodeAweme$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Aweme $aweme;
    public int label;
    public final /* synthetic */ C202522146b this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FeedVideoViewManager$autoPlayNextEpisodeAweme$1(Aweme aweme, C202522146b c202522146b, Continuation<? super FeedVideoViewManager$autoPlayNextEpisodeAweme$1> continuation) {
        super(2, continuation);
        this.$aweme = aweme;
        this.this$0 = c202522146b;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new FeedVideoViewManager$autoPlayNextEpisodeAweme$1(this.$aweme, this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x004b A[RETURN] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r8) {
        /*
            r7 = this;
            java.lang.Object r6 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r7.label
            r5 = 0
            r4 = 2
            r3 = 1
            if (r0 == 0) goto L18
            if (r0 == r3) goto L31
            if (r0 != r4) goto L10
            goto L4c
        L10:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        L18:
            kotlin.ResultKt.throwOnFailure(r8)
            com.ss.android.ugc.aweme.IRelatedVideoService$Companion r0 = com.ss.android.ugc.aweme.IRelatedVideoService.Companion     // Catch: java.lang.Exception -> L52
            com.ss.android.ugc.aweme.IRelatedVideoService r2 = r0.get()     // Catch: java.lang.Exception -> L52
            if (r2 == 0) goto L2f
            com.ss.android.ugc.aweme.feed.model.Aweme r1 = r7.$aweme     // Catch: java.lang.Exception -> L52
            r7.label = r3     // Catch: java.lang.Exception -> L52
            r0 = 0
            java.lang.Object r8 = r2.LJJI(r1, r0, r7)     // Catch: java.lang.Exception -> L52
            if (r8 != r6) goto L34
            return r6
        L2f:
            r8 = r5
            goto L36
        L31:
            kotlin.ResultKt.throwOnFailure(r8)     // Catch: java.lang.Exception -> L52
        L34:
            com.ss.android.ugc.aweme.feed.model.Aweme r8 = (com.ss.android.ugc.aweme.feed.model.Aweme) r8     // Catch: java.lang.Exception -> L52
        L36:
            kotlinx.coroutines.MainCoroutineDispatcher r3 = kotlinx.coroutines.Dispatchers.getMain()     // Catch: java.lang.Exception -> L52
            com.ss.android.ugc.aweme.feedliveshare.view.FeedVideoViewManager$autoPlayNextEpisodeAweme$1$1 r2 = new com.ss.android.ugc.aweme.feedliveshare.view.FeedVideoViewManager$autoPlayNextEpisodeAweme$1$1     // Catch: java.lang.Exception -> L52
            X.146b r1 = r7.this$0     // Catch: java.lang.Exception -> L52
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r7.$aweme     // Catch: java.lang.Exception -> L52
            r2.<init>(r8, r1, r0, r5)     // Catch: java.lang.Exception -> L52
            r7.label = r4     // Catch: java.lang.Exception -> L52
            java.lang.Object r8 = kotlinx.coroutines.BuildersKt.withContext(r3, r2, r7)     // Catch: java.lang.Exception -> L52
            if (r8 != r6) goto L4f
            return r6
        L4c:
            kotlin.ResultKt.throwOnFailure(r8)     // Catch: java.lang.Exception -> L52
        L4f:
            kotlin.Unit r8 = (kotlin.Unit) r8     // Catch: java.lang.Exception -> L52
            goto L5e
        L52:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Exception"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.s.a.u.aw.fee4.v.FeedVideoViewManager$autoPlayNextEpisodeAweme$1"
            java.lang.String r0 = "invokeSuspend"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
        L5e:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feedliveshare.view.FeedVideoViewManager$autoPlayNextEpisodeAweme$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.feedliveshare.view.FeedVideoViewManager$autoPlayNextEpisodeAweme$1$1", f = "FeedVideoViewManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.feedliveshare.view.FeedVideoViewManager$autoPlayNextEpisodeAweme$1$1, reason: invalid class name */
    /* loaded from: classes36.dex */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ Aweme $aweme;
        public final /* synthetic */ Aweme $nextAweme;
        public int label;
        public final /* synthetic */ C202522146b this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(Aweme aweme, C202522146b c202522146b, Aweme aweme2, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$nextAweme = aweme;
            this.this$0 = c202522146b;
            this.$aweme = aweme2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$nextAweme, this.this$0, this.$aweme, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            String aid;
            String aid2;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                Long lBoxLong = null;
                Integer numBoxInt = null;
                if (this.$nextAweme != null) {
                    C202522146b c202522146b = this.this$0;
                    Aweme aweme = this.$aweme;
                    if (aweme != null) {
                        aid = aweme.getAid();
                    } else {
                        aid = null;
                    }
                    Aweme aweme2 = this.$nextAweme;
                    if (aweme2 != null) {
                        aid2 = aweme2.getAid();
                    } else {
                        aid2 = null;
                    }
                    Aweme aweme3 = this.$nextAweme;
                    if (aweme3 != null) {
                        numBoxInt = Boxing.boxInt(aweme3.getAwemeType());
                    }
                    Aweme aweme4 = this.$nextAweme;
                    c202522146b.getClass();
                    if (!TextUtils.isEmpty(aid) && !TextUtils.isEmpty(aid2) && numBoxInt != null) {
                        List<Aweme> list = c202522146b.f.b;
                        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
                        Iterator it = ((ArrayList) list).iterator();
                        while (it.hasNext()) {
                            arrayList.add(((Aweme) it.next()).getAid());
                        }
                        int iIndexOf = arrayList.indexOf(aid);
                        if (iIndexOf >= 0) {
                            if (c202522146b.T != null && AnonymousClass1477.a.LJIIIIZZ()) {
                                c202522146b.LJIIZILJ(String.valueOf(aid), aweme4, String.valueOf(aid2), iIndexOf, numBoxInt.intValue());
                            } else {
                                EventBusWrapper.post(new C777350UUo(null, Integer.valueOf(FeedLiveShareConstants$FeedShareRequestActionType.REPLACE.getValue()), Long.valueOf(C147Q.LIZIZ()), GsonUtil.toJson(new FeedShareReplaceRequestParams(iIndexOf, String.valueOf(aid), String.valueOf(aid2), numBoxInt.intValue())), 4));
                            }
                        }
                    }
                    return Unit.INSTANCE;
                }
                int size = ((ArrayList) this.this$0.f.b).size();
                C202522146b c202522146b2 = this.this$0;
                int i = c202522146b2.z;
                int i2 = i + 1;
                if (size > i2) {
                    c202522146b2.LJIJJLI(i, i2);
                    return Unit.INSTANCE;
                }
                FeedShareCommandViewModel feedShareCommandViewModel = AnonymousClass1477.n;
                if (feedShareCommandViewModel == null) {
                    return null;
                }
                C10LS c10ls = new C10LS();
                C202522146b c202522146b3 = this.this$0;
                c10ls.LIZJ(AwemeListPanelParams.ShareFeedStreamType.RECOMMEND);
                String str = c202522146b3.a;
                if (str != null) {
                    lBoxLong = Boxing.boxLong(Long.parseLong(str));
                }
                c10ls.LJIIJJI = lBoxLong;
                feedShareCommandViewModel.Yk1(c10ls);
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
