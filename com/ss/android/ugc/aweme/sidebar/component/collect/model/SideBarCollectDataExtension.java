package com.ss.android.ugc.aweme.sidebar.component.collect.model;

import X.InterfaceC2264641Ddj;
import androidx.core.view.MotionEventCompat;
import com.ss.android.ugc.aweme.detail.extensions.data.CommonDataExtension;
import com.ss.android.ugc.aweme.detail.param.DetailFeedParam;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.sidebar.component.collect.SideBarCollectViewModel;
import java.util.List;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class SideBarCollectDataExtension extends CommonDataExtension<DetailFeedParam, SideBarCollectViewModel> {

    @DebugMetadata(c = "com.ss.android.ugc.aweme.sidebar.component.collect.model.SideBarCollectDataExtension", f = "SideBarCollectDataExtension.kt", i = {}, l = {MotionEventCompat.AXIS_GENERIC_10}, m = "doLoadMore", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.sidebar.component.collect.model.SideBarCollectDataExtension$doLoadMore$1, reason: invalid class name */
    public static final class AnonymousClass1 extends ContinuationImpl {
        public int label;
        public /* synthetic */ Object result;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return SideBarCollectDataExtension.this.doLoadMore(this);
        }
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.sidebar.component.collect.model.SideBarCollectDataExtension", f = "SideBarCollectDataExtension.kt", i = {}, l = {29}, m = "doRefresh", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.sidebar.component.collect.model.SideBarCollectDataExtension$doRefresh$1, reason: invalid class name and case insensitive filesystem */
    public static final class C2433821 extends ContinuationImpl {
        public int label;
        public /* synthetic */ Object result;

        public C2433821(Continuation<? super C2433821> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return SideBarCollectDataExtension.this.doRefresh(this);
        }
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.data.DetailFeedDataExtension
    public boolean hasLatest() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.data.DetailFeedDataExtension
    public List<Aweme> initData() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.data.DetailFeedDataExtension
    public boolean hasMore() {
        SideBarCollectViewModel injectData = getInjectData();
        if (injectData != null) {
            return injectData.c;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.data.CommonDataExtension, com.ss.android.ugc.aweme.detail.extensions.data.DetailFeedDataExtension
    public boolean onInit(InterfaceC2264641Ddj view) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onInit(view);
        if (getInjectData() != null) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x003e  */
    @Override // com.ss.android.ugc.aweme.detail.extensions.data.CommonDataExtension
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object doLoadMore(kotlin.coroutines.Continuation<? super java.util.List<? extends com.ss.android.ugc.aweme.feed.model.Aweme>> r6) {
        /*
            r5 = this;
            boolean r0 = r6 instanceof com.ss.android.ugc.aweme.sidebar.component.collect.model.SideBarCollectDataExtension.AnonymousClass1
            if (r0 == 0) goto L3e
            r4 = r6
            com.ss.android.ugc.aweme.sidebar.component.collect.model.SideBarCollectDataExtension$doLoadMore$1 r4 = (com.ss.android.ugc.aweme.sidebar.component.collect.model.SideBarCollectDataExtension.AnonymousClass1) r4
            int r2 = r4.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L3e
            int r2 = r2 - r1
            r4.label = r2
        L12:
            java.lang.Object r3 = r4.result
            java.lang.Object r2 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r4.label
            r1 = 1
            if (r0 == 0) goto L2a
            if (r0 != r1) goto L44
            kotlin.ResultKt.throwOnFailure(r3)
        L22:
            if (r3 != 0) goto L29
        L24:
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
        L29:
            return r3
        L2a:
            kotlin.ResultKt.throwOnFailure(r3)
            java.lang.Object r0 = r5.getInjectData()
            com.ss.android.ugc.aweme.sidebar.component.collect.SideBarCollectViewModel r0 = (com.ss.android.ugc.aweme.sidebar.component.collect.SideBarCollectViewModel) r0
            if (r0 == 0) goto L24
            r4.label = r1
            java.lang.Object r3 = r0.g7(r4)
            if (r3 != r2) goto L22
            return r2
        L3e:
            com.ss.android.ugc.aweme.sidebar.component.collect.model.SideBarCollectDataExtension$doLoadMore$1 r4 = new com.ss.android.ugc.aweme.sidebar.component.collect.model.SideBarCollectDataExtension$doLoadMore$1
            r4.<init>(r6)
            goto L12
        L44:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.sidebar.component.collect.model.SideBarCollectDataExtension.doLoadMore(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x003d  */
    @Override // com.ss.android.ugc.aweme.detail.extensions.data.CommonDataExtension
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object doRefresh(kotlin.coroutines.Continuation<? super java.util.List<? extends com.ss.android.ugc.aweme.feed.model.Aweme>> r6) {
        /*
            r5 = this;
            boolean r0 = r6 instanceof com.ss.android.ugc.aweme.sidebar.component.collect.model.SideBarCollectDataExtension.C2433821
            if (r0 == 0) goto L3d
            r4 = r6
            com.ss.android.ugc.aweme.sidebar.component.collect.model.SideBarCollectDataExtension$doRefresh$1 r4 = (com.ss.android.ugc.aweme.sidebar.component.collect.model.SideBarCollectDataExtension.C2433821) r4
            int r2 = r4.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L3d
            int r2 = r2 - r1
            r4.label = r2
        L12:
            java.lang.Object r3 = r4.result
            java.lang.Object r2 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r4.label
            r1 = 1
            if (r0 == 0) goto L29
            if (r0 != r1) goto L43
            kotlin.ResultKt.throwOnFailure(r3)
        L22:
            if (r3 != 0) goto L28
        L24:
            java.util.List r3 = kotlin.collections.CollectionsKt.emptyList()
        L28:
            return r3
        L29:
            kotlin.ResultKt.throwOnFailure(r3)
            java.lang.Object r0 = r5.getInjectData()
            com.ss.android.ugc.aweme.sidebar.component.collect.SideBarCollectViewModel r0 = (com.ss.android.ugc.aweme.sidebar.component.collect.SideBarCollectViewModel) r0
            if (r0 == 0) goto L24
            r4.label = r1
            java.lang.Object r3 = r0.e40(r4)
            if (r3 != r2) goto L22
            return r2
        L3d:
            com.ss.android.ugc.aweme.sidebar.component.collect.model.SideBarCollectDataExtension$doRefresh$1 r4 = new com.ss.android.ugc.aweme.sidebar.component.collect.model.SideBarCollectDataExtension$doRefresh$1
            r4.<init>(r6)
            goto L12
        L43:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.sidebar.component.collect.model.SideBarCollectDataExtension.doRefresh(kotlin.coroutines.Continuation):java.lang.Object");
    }
}
