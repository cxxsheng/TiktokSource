package com.ss.android.ugc.aweme.inspire.detail.extension;

import X.C2268221DjV;
import X.InterfaceC2264641Ddj;
import androidx.core.view.MotionEventCompat;
import com.ss.android.ugc.aweme.detail.extensions.data.CommonDataExtension;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.inspire.IRecordInspireDetailService;
import com.ss.android.ugc.aweme.inspire.IRecordInspireListRepo;
import com.ss.android.ugc.aweme.inspire.detail.model.RecordInspireDetailFeedParam;
import java.util.List;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;

/* loaded from: classes42.dex */
public final class RecordInspireDetailDataExtension extends CommonDataExtension<RecordInspireDetailFeedParam, List<? extends Aweme>> {
    public static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    public final ReadOnlyProperty repo$delegate;

    @DebugMetadata(c = "com.ss.android.ugc.aweme.inspire.detail.extension.RecordInspireDetailDataExtension", f = "RecordInspireDetailDataExtension.kt", i = {0}, l = {MotionEventCompat.AXIS_GENERIC_8}, m = "doLoadMore", n = {"this"}, s = {"L$0"})
    /* renamed from: com.ss.android.ugc.aweme.inspire.detail.extension.RecordInspireDetailDataExtension$doLoadMore$1, reason: invalid class name */
    public static final class AnonymousClass1 extends ContinuationImpl {
        public Object L$0;
        public int label;
        public /* synthetic */ Object result;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return RecordInspireDetailDataExtension.this.doLoadMore(this);
        }
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.inspire.detail.extension.RecordInspireDetailDataExtension", f = "RecordInspireDetailDataExtension.kt", i = {0}, l = {28}, m = "doRefresh", n = {"this"}, s = {"L$0"})
    /* renamed from: com.ss.android.ugc.aweme.inspire.detail.extension.RecordInspireDetailDataExtension$doRefresh$1, reason: invalid class name and case insensitive filesystem */
    public static final class C2432031 extends ContinuationImpl {
        public Object L$0;
        public int label;
        public /* synthetic */ Object result;

        public C2432031(Continuation<? super C2432031> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return RecordInspireDetailDataExtension.this.doRefresh(this);
        }
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.data.DetailFeedDataExtension
    public boolean hasLatest() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.data.DetailFeedDataExtension
    public List<Aweme> initData() {
        return (List) getInjectData();
    }

    public final IRecordInspireListRepo getRepo() {
        return (IRecordInspireListRepo) this.repo$delegate.getValue(this, $$delegatedProperties[0]);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(RecordInspireDetailDataExtension.class, "repo", "getRepo()Lcom/ss/android/ugc/aweme/inspire/IRecordInspireListRepo;", 0);
        Reflection.property1(propertyReference1Impl);
        $$delegatedProperties = new KProperty[]{propertyReference1Impl};
    }

    public RecordInspireDetailDataExtension() {
        final IRecordInspireDetailService iRecordInspireDetailServiceLJJJJLI = C2268221DjV.LIZ().LJJJJLI();
        this.repo$delegate = new ReadOnlyProperty<Object, IRecordInspireListRepo>() { // from class: X.1AJj
            public IRecordInspireListRepo a;

            @Override // kotlin.properties.ReadOnlyProperty
            public final IRecordInspireListRepo getValue(Object thisRef, KProperty property) {
                Intrinsics.checkNotNullParameter(thisRef, "thisRef");
                Intrinsics.checkNotNullParameter(property, "property");
                IRecordInspireListRepo inspireRepo = this.a;
                if (inspireRepo == null) {
                    inspireRepo = iRecordInspireDetailServiceLJJJJLI.getInspireRepo();
                    if (inspireRepo != null) {
                        this.a = inspireRepo;
                    } else {
                        return null;
                    }
                }
                return inspireRepo;
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.data.DetailFeedDataExtension
    public boolean hasMore() {
        IRecordInspireListRepo repo = getRepo();
        if (repo != null) {
            return repo.hasMore(((RecordInspireDetailFeedParam) getDetailFeedContext().LJJIL()).getCategory());
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.data.CommonDataExtension, com.ss.android.ugc.aweme.detail.extensions.data.DetailFeedDataExtension
    public boolean onInit(InterfaceC2264641Ddj view) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onInit(view);
        if (getInjectData() != null && getRepo() != null) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0070  */
    @Override // com.ss.android.ugc.aweme.detail.extensions.data.CommonDataExtension
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object doLoadMore(kotlin.coroutines.Continuation<? super java.util.List<? extends com.ss.android.ugc.aweme.feed.model.Aweme>> r7) {
        /*
            r6 = this;
            boolean r0 = r7 instanceof com.ss.android.ugc.aweme.inspire.detail.extension.RecordInspireDetailDataExtension.AnonymousClass1
            if (r0 == 0) goto L70
            r5 = r7
            com.ss.android.ugc.aweme.inspire.detail.extension.RecordInspireDetailDataExtension$doLoadMore$1 r5 = (com.ss.android.ugc.aweme.inspire.detail.extension.RecordInspireDetailDataExtension.AnonymousClass1) r5
            int r2 = r5.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L70
            int r2 = r2 - r1
            r5.label = r2
        L12:
            java.lang.Object r4 = r5.result
            java.lang.Object r3 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r5.label
            r2 = 1
            if (r0 == 0) goto L4a
            if (r0 != r2) goto L76
            java.lang.Object r1 = r5.L$0
            com.ss.android.ugc.aweme.detail.extensions.BaseDetailFeedExtension r1 = (com.ss.android.ugc.aweme.detail.extensions.BaseDetailFeedExtension) r1
            kotlin.ResultKt.throwOnFailure(r4)
        L26:
            java.util.List r4 = (java.util.List) r4
            if (r4 == 0) goto L45
            boolean r0 = r4.isEmpty()
            if (r0 != 0) goto L45
            com.ss.android.ugc.aweme.detail.extensions.IDetailFeedContext r0 = r1.getDetailFeedContext()
            com.ss.android.ugc.aweme.feed.param.FeedParam r0 = r0.LJJIL()
            com.ss.android.ugc.aweme.inspire.detail.model.RecordInspireDetailFeedParam r0 = (com.ss.android.ugc.aweme.inspire.detail.model.RecordInspireDetailFeedParam) r0
            java.util.List r1 = r0.getDataList()
            java.util.List r0 = X.C0GY0.LIZJ(r4)
            r1.addAll(r0)
        L45:
            java.util.List r0 = X.C0GY0.LIZIZ(r4)
            return r0
        L4a:
            kotlin.ResultKt.throwOnFailure(r4)
            com.ss.android.ugc.aweme.inspire.IRecordInspireListRepo r1 = r6.getRepo()
            if (r1 == 0) goto L6e
            com.ss.android.ugc.aweme.detail.extensions.IDetailFeedContext r0 = r6.getDetailFeedContext()
            com.ss.android.ugc.aweme.feed.param.FeedParam r0 = r0.LJJIL()
            com.ss.android.ugc.aweme.inspire.detail.model.RecordInspireDetailFeedParam r0 = (com.ss.android.ugc.aweme.inspire.detail.model.RecordInspireDetailFeedParam) r0
            com.ss.android.ugc.aweme.rv.ICategory r0 = r0.getCategory()
            r5.L$0 = r6
            r5.label = r2
            java.lang.Object r4 = r1.loadMore(r0, r5)
            if (r4 != r3) goto L6c
            return r3
        L6c:
            r1 = r6
            goto L26
        L6e:
            r4 = 0
            goto L45
        L70:
            com.ss.android.ugc.aweme.inspire.detail.extension.RecordInspireDetailDataExtension$doLoadMore$1 r5 = new com.ss.android.ugc.aweme.inspire.detail.extension.RecordInspireDetailDataExtension$doLoadMore$1
            r5.<init>(r7)
            goto L12
        L76:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.inspire.detail.extension.RecordInspireDetailDataExtension.doLoadMore(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0074  */
    @Override // com.ss.android.ugc.aweme.detail.extensions.data.CommonDataExtension
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object doRefresh(kotlin.coroutines.Continuation<? super java.util.List<? extends com.ss.android.ugc.aweme.feed.model.Aweme>> r7) {
        /*
            r6 = this;
            boolean r0 = r7 instanceof com.ss.android.ugc.aweme.inspire.detail.extension.RecordInspireDetailDataExtension.C2432031
            if (r0 == 0) goto L74
            r5 = r7
            com.ss.android.ugc.aweme.inspire.detail.extension.RecordInspireDetailDataExtension$doRefresh$1 r5 = (com.ss.android.ugc.aweme.inspire.detail.extension.RecordInspireDetailDataExtension.C2432031) r5
            int r2 = r5.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L74
            int r2 = r2 - r1
            r5.label = r2
        L12:
            java.lang.Object r4 = r5.result
            java.lang.Object r3 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r5.label
            r2 = 1
            if (r0 == 0) goto L4d
            if (r0 != r2) goto L7a
            java.lang.Object r0 = r5.L$0
            com.ss.android.ugc.aweme.detail.extensions.BaseDetailFeedExtension r0 = (com.ss.android.ugc.aweme.detail.extensions.BaseDetailFeedExtension) r0
            kotlin.ResultKt.throwOnFailure(r4)
        L26:
            java.util.List r4 = (java.util.List) r4
        L28:
            com.ss.android.ugc.aweme.detail.extensions.IDetailFeedContext r0 = r0.getDetailFeedContext()
            com.ss.android.ugc.aweme.feed.param.FeedParam r0 = r0.LJJIL()
            com.ss.android.ugc.aweme.inspire.detail.model.RecordInspireDetailFeedParam r0 = (com.ss.android.ugc.aweme.inspire.detail.model.RecordInspireDetailFeedParam) r0
            java.util.List r1 = r0.getDataList()
            r1.clear()
            if (r4 == 0) goto L48
            boolean r0 = r4.isEmpty()
            if (r0 != 0) goto L48
            java.util.List r0 = X.C0GY0.LIZJ(r4)
            r1.addAll(r0)
        L48:
            java.util.List r0 = X.C0GY0.LIZIZ(r4)
            return r0
        L4d:
            kotlin.ResultKt.throwOnFailure(r4)
            com.ss.android.ugc.aweme.inspire.IRecordInspireListRepo r1 = r6.getRepo()
            if (r1 == 0) goto L71
            com.ss.android.ugc.aweme.detail.extensions.IDetailFeedContext r0 = r6.getDetailFeedContext()
            com.ss.android.ugc.aweme.feed.param.FeedParam r0 = r0.LJJIL()
            com.ss.android.ugc.aweme.inspire.detail.model.RecordInspireDetailFeedParam r0 = (com.ss.android.ugc.aweme.inspire.detail.model.RecordInspireDetailFeedParam) r0
            com.ss.android.ugc.aweme.rv.ICategory r0 = r0.getCategory()
            r5.L$0 = r6
            r5.label = r2
            java.lang.Object r4 = r1.refresh(r0, r5)
            if (r4 != r3) goto L6f
            return r3
        L6f:
            r0 = r6
            goto L26
        L71:
            r4 = 0
            r0 = r6
            goto L28
        L74:
            com.ss.android.ugc.aweme.inspire.detail.extension.RecordInspireDetailDataExtension$doRefresh$1 r5 = new com.ss.android.ugc.aweme.inspire.detail.extension.RecordInspireDetailDataExtension$doRefresh$1
            r5.<init>(r7)
            goto L12
        L7a:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.inspire.detail.extension.RecordInspireDetailDataExtension.doRefresh(kotlin.coroutines.Continuation):java.lang.Object");
    }
}
