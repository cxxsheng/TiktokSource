package com.ss.android.ugc.aweme.material.videocut;

import X.C0G26;
import X.C1006140cBF;
import X.C1324910kTO;
import X.C1325050kTc;
import X.C1325180kTp;
import X.C1972707hK;
import androidx.core.view.MotionEventCompat;
import com.ss.android.ugc.aweme.awemeservice.AwemeService;
import com.ss.android.ugc.aweme.detail.extensions.data.CommonDataExtension;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import com.ss.android.ugc.aweme.material.VideoCutDetailApi;
import com.ss.android.ugc.aweme.material.ui.videocutv2.listfragment.model.VideoCutDetailAwemeList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* loaded from: classes22.dex */
public final class VideoCutDataExtension extends CommonDataExtension<VideoCutDetailFeedParamNew, C0G26> {
    public static final C1325180kTp Companion = new Object() { // from class: X.0kTp
    };
    public VideoCutDetailAwemeList awemeList;

    @DebugMetadata(c = "com.ss.android.ugc.aweme.material.videocut.VideoCutDataExtension", f = "VideoCutDataExtension.kt", i = {0}, l = {MotionEventCompat.AXIS_GENERIC_8}, m = "doRefresh", n = {"this"}, s = {"L$0"})
    /* renamed from: com.ss.android.ugc.aweme.material.videocut.VideoCutDataExtension$doRefresh$1, reason: invalid class name */
    public static final class AnonymousClass1 extends ContinuationImpl {
        public Object L$0;
        public Object L$1;
        public int label;
        public /* synthetic */ Object result;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return VideoCutDataExtension.this.doRefresh(this);
        }
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.data.DetailFeedDataExtension
    public boolean hasLatest() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.data.DetailFeedDataExtension
    public boolean hasMore() {
        VideoCutDetailAwemeList videoCutDetailAwemeList = this.awemeList;
        if (videoCutDetailAwemeList != null) {
            return videoCutDetailAwemeList.getHasMore();
        }
        return false;
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.material.videocut.VideoCutDataExtension$doRefresh$3", f = "VideoCutDataExtension.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.material.videocut.VideoCutDataExtension$doRefresh$3, reason: invalid class name */
    public static final class AnonymousClass3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public int label;

        public AnonymousClass3(Continuation<? super AnonymousClass3> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return VideoCutDataExtension.this.new AnonymousClass3(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                VideoCutDataExtension videoCutDataExtension = VideoCutDataExtension.this;
                videoCutDataExtension.awemeList = videoCutDataExtension.fetchList(((VideoCutDetailFeedParamNew) videoCutDataExtension.getFeedParam()).getTemplateId(), 0L);
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.detail.extensions.data.CommonDataExtension
    public Object doLoadMore(Continuation<? super List<? extends Aweme>> continuation) {
        long cursor;
        List<Aweme> items;
        long templateId = ((VideoCutDetailFeedParamNew) getFeedParam()).getTemplateId();
        VideoCutDetailAwemeList videoCutDetailAwemeList = this.awemeList;
        if (videoCutDetailAwemeList != null) {
            cursor = videoCutDetailAwemeList.getCursor();
        } else {
            cursor = 0;
        }
        handleData(fetchList(templateId, cursor));
        VideoCutDetailAwemeList videoCutDetailAwemeList2 = this.awemeList;
        if (videoCutDetailAwemeList2 == null || (items = videoCutDetailAwemeList2.getItems()) == null) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        return items;
    }

    private final void handleData(VideoCutDetailAwemeList videoCutDetailAwemeList) {
        ArrayList arrayList;
        List<Aweme> items = videoCutDetailAwemeList.getItems();
        List<Aweme> mutableList = null;
        if (items != null) {
            arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(items, 10));
            Iterator<T> it = items.iterator();
            while (it.hasNext()) {
                arrayList.add(AwemeService.LJIJI().LLIIIZ((Aweme) it.next()));
            }
        } else {
            arrayList = null;
        }
        LogPbBean logPb = videoCutDetailAwemeList.getLogPb();
        if (logPb != null) {
            C1972707hK.LIZ.LJII(logPb, videoCutDetailAwemeList.getRequestId());
        }
        VideoCutDetailAwemeList videoCutDetailAwemeList2 = this.awemeList;
        if (videoCutDetailAwemeList2 != null) {
            if (arrayList != null) {
                mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList);
            }
            videoCutDetailAwemeList2.setItems(mutableList);
            videoCutDetailAwemeList2.setCursor(videoCutDetailAwemeList.getCursor());
            videoCutDetailAwemeList2.setHasMore(videoCutDetailAwemeList.getHasMore());
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0070  */
    @Override // com.ss.android.ugc.aweme.detail.extensions.data.CommonDataExtension
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object doRefresh(kotlin.coroutines.Continuation<? super java.util.List<? extends com.ss.android.ugc.aweme.feed.model.Aweme>> r14) {
        /*
            r13 = this;
            boolean r0 = r14 instanceof com.ss.android.ugc.aweme.material.videocut.VideoCutDataExtension.AnonymousClass1
            r7 = r13
            if (r0 == 0) goto L70
            r5 = r14
            com.ss.android.ugc.aweme.material.videocut.VideoCutDataExtension$doRefresh$1 r5 = (com.ss.android.ugc.aweme.material.videocut.VideoCutDataExtension.AnonymousClass1) r5
            int r2 = r5.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L70
            int r2 = r2 - r1
            r5.label = r2
        L13:
            java.lang.Object r3 = r5.result
            java.lang.Object r6 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r5.label
            r4 = 1
            if (r0 == 0) goto L44
            if (r0 != r4) goto L8c
            java.lang.Object r2 = r5.L$1
            java.util.Iterator r2 = (java.util.Iterator) r2
            java.lang.Object r1 = r5.L$0
            com.ss.android.ugc.aweme.material.videocut.VideoCutDataExtension r1 = (com.ss.android.ugc.aweme.material.videocut.VideoCutDataExtension) r1
            kotlin.ResultKt.throwOnFailure(r3)
        L2b:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L76
            java.lang.Object r0 = r2.next()
            kotlinx.coroutines.Job r0 = (kotlinx.coroutines.Job) r0
            r5.L$0 = r1
            r5.L$1 = r2
            r5.label = r4
            java.lang.Object r0 = r0.join(r5)
            if (r0 != r6) goto L2b
            return r6
        L44:
            kotlin.ResultKt.throwOnFailure(r3)
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
            kotlinx.coroutines.CoroutineDispatcher r2 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()
            kotlinx.coroutines.CoroutineExceptionHandler$Key r1 = kotlinx.coroutines.CoroutineExceptionHandler.Key
            X.08wu r0 = new X.08wu
            r0.<init>(r1)
            kotlin.coroutines.CoroutineContext r8 = r2.plus(r0)
            r9 = 0
            com.ss.android.ugc.aweme.material.videocut.VideoCutDataExtension$doRefresh$3 r10 = new com.ss.android.ugc.aweme.material.videocut.VideoCutDataExtension$doRefresh$3
            r10.<init>(r9)
            r11 = 2
            r12 = r9
            kotlinx.coroutines.Job r0 = kotlinx.coroutines.BuildersKt.launch$default(r7, r8, r9, r10, r11, r12)
            r3.add(r0)
            java.util.Iterator r2 = r3.iterator()
            r1 = r7
            goto L2b
        L70:
            com.ss.android.ugc.aweme.material.videocut.VideoCutDataExtension$doRefresh$1 r5 = new com.ss.android.ugc.aweme.material.videocut.VideoCutDataExtension$doRefresh$1
            r5.<init>(r14)
            goto L13
        L76:
            com.ss.android.ugc.aweme.material.ui.videocutv2.listfragment.model.VideoCutDetailAwemeList r0 = r1.awemeList
            if (r0 == 0) goto L81
            java.util.List r0 = r0.getItems()
            if (r0 == 0) goto L81
            return r0
        L81:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "network error"
            r0.toString()
            r1.<init>(r0)
            throw r1
        L8c:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.material.videocut.VideoCutDataExtension.doRefresh(kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final VideoCutDetailAwemeList fetchList(long j, long j2) {
        C1325050kTc c1325050kTc = VideoCutDetailApi.LIZ;
        String strLIZIZ = C1324910kTO.LIZIZ();
        String strLIZJ = C1006140cBF.LIZJ();
        Intrinsics.checkNotNullExpressionValue(strLIZJ, "getCurrentCityCode(...)");
        c1325050kTc.getClass();
        return C1325050kTc.LIZJ(j, j2, strLIZIZ, strLIZJ);
    }
}
