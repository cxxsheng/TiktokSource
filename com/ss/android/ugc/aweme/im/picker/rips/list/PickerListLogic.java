package com.ss.android.ugc.aweme.im.picker.rips.list;

import X.C1842120xvb;
import X.C572400MQh;
import com.ss.android.ugc.aweme.im.picker.data.repository.PickerRepository;
import com.ss.android.ugc.aweme.im.picker.rips.service.PickerPageServiceLogic;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.rips.InjectionAware;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS844S0100000_13;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;

/* loaded from: classes6.dex */
public final class PickerListLogic extends BasePickerListLogic {
    public static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    public Job loadJob;
    public final C572400MQh page;
    public final ReadOnlyProperty pageLogic$delegate;
    public final Lazy repository$delegate;

    public final C572400MQh getPage() {
        return this.page;
    }

    public final void forceRefresh() {
        IMLog2.LJIIJ(IMModuleTag.PICKER, "forceRefresh", null);
        loadData(false, true);
    }

    public final PickerPageServiceLogic getPageLogic() {
        return (PickerPageServiceLogic) this.pageLogic$delegate.getValue(this, $$delegatedProperties[0]);
    }

    public final PickerRepository getRepository() {
        return (PickerRepository) this.repository$delegate.getValue();
    }

    public final void init() {
        observerContactLoadResult();
        observeItemListChange();
        observeHeadChange();
        loadData(false, false);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(PickerListLogic.class, "pageLogic", "getPageLogic()Lcom/ss/android/ugc/aweme/im/picker/rips/service/PickerPageServiceLogic;", 0);
        Reflection.property1(propertyReference1Impl);
        $$delegatedProperties = new KProperty[]{propertyReference1Impl};
    }

    @Override // com.ss.android.ugc.aweme.im.picker.rips.list.BasePickerListLogic
    public boolean isCurrentPage() {
        return Intrinsics.areEqual(getPageLogic().f.getValue(), this.page);
    }

    @Override // com.ss.android.ugc.aweme.rips.BasicRipsLogic
    public void onDestroy() {
        super.onDestroy();
        Job job = this.loadJob;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        getRepository().LJ();
    }

    private final List<C1842120xvb> getHeaderDataList(String str) {
        ArrayList arrayList = new ArrayList();
        List<C1842120xvb> uiModelDataList = getUiModelDataList();
        if (uiModelDataList != null) {
            for (C1842120xvb c1842120xvb : uiModelDataList) {
                if (Intrinsics.areEqual(str, c1842120xvb.LIZIZ)) {
                    arrayList.add(c1842120xvb);
                }
            }
        }
        return arrayList;
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.im.picker.rips.list.PickerListLogic$loadData$2", f = "PickerListLogic.kt", i = {}, l = {105, 110, 115}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.im.picker.rips.list.PickerListLogic$loadData$2, reason: invalid class name */
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ boolean $forceRefresh;
        public final /* synthetic */ boolean $isLoadMore;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(boolean z, boolean z2, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$forceRefresh = z;
            this.$isLoadMore = z2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return PickerListLogic.this.new AnonymousClass2(this.$forceRefresh, this.$isLoadMore, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Removed duplicated region for block: B:23:0x0074  */
        /* JADX WARN: Removed duplicated region for block: B:27:0x0082  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r11) throws java.lang.Exception {
            /*
                r10 = this;
                java.lang.Object r2 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r0 = r10.label
                r3 = 3
                r6 = 2
                r5 = 1
                if (r0 == 0) goto L17
                if (r0 == r5) goto L2d
                if (r0 == r6) goto L5d
                if (r0 != r3) goto Lb8
                kotlin.ResultKt.throwOnFailure(r11)
            L14:
                kotlin.Unit r0 = kotlin.Unit.INSTANCE
                return r0
            L17:
                kotlin.ResultKt.throwOnFailure(r11)
                com.ss.android.ugc.aweme.im.picker.rips.list.PickerListLogic r0 = com.ss.android.ugc.aweme.im.picker.rips.list.PickerListLogic.this
                X.0xu5 r0 = r0.getParams()
                X.0xuD r0 = r0.LJIIIIZZ
                X.0MR9 r0 = r0.LIZIZ
                r10.label = r5
                java.lang.Object r0 = r0.LJIIIZ(r10)
                if (r0 != r2) goto L30
                return r2
            L2d:
                kotlin.ResultKt.throwOnFailure(r11)
            L30:
                boolean r0 = r10.$forceRefresh
                if (r0 == 0) goto L46
                com.ss.android.ugc.aweme.im.picker.rips.list.PickerListLogic r0 = com.ss.android.ugc.aweme.im.picker.rips.list.PickerListLogic.this
                com.ss.android.ugc.aweme.im.picker.data.repository.PickerRepository r0 = r0.getRepository()
                r0.LJ()
                com.ss.android.ugc.aweme.im.picker.rips.list.PickerListLogic r0 = com.ss.android.ugc.aweme.im.picker.rips.list.PickerListLogic.this
                com.ss.android.ugc.aweme.im.picker.data.repository.PickerRepository r0 = r0.getRepository()
                r0.LIZIZ()
            L46:
                com.ss.android.ugc.aweme.im.picker.rips.list.PickerListLogic r0 = com.ss.android.ugc.aweme.im.picker.rips.list.PickerListLogic.this
                com.ss.android.ugc.aweme.im.picker.data.repository.PickerRepository r4 = r0.getRepository()
                boolean r1 = r10.$isLoadMore
                com.ss.android.ugc.aweme.im.picker.rips.list.PickerListLogic r0 = com.ss.android.ugc.aweme.im.picker.rips.list.PickerListLogic.this
                int r0 = r0.getPAGE_SIZE()
                r10.label = r6
                java.lang.Object r9 = r4.LJFF(r0, r1, r10)
                if (r9 != r2) goto L66
                return r2
            L5d:
                kotlin.ResultKt.throwOnFailure(r11)
                kotlin.Result r11 = (kotlin.Result) r11
                java.lang.Object r9 = r11.m1875unboximpl()
            L66:
                java.lang.Boolean r0 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r5)
                r4 = 0
                com.ss.android.ugc.aweme.im.picker.monitor.ContactSelectPanelMonitor.LIZIZ(r4, r0)
                boolean r0 = kotlin.Result.m1872isFailureimpl(r9)
                if (r0 == 0) goto L82
                java.lang.Throwable r1 = kotlin.Result.m1869exceptionOrNullimpl(r9)
                if (r1 != 0) goto L81
                java.lang.Exception r1 = new java.lang.Exception
                java.lang.String r0 = "unknown error"
                r1.<init>(r0)
            L81:
                throw r1
            L82:
                com.ss.android.ugc.aweme.im.picker.rips.list.PickerListLogic r0 = com.ss.android.ugc.aweme.im.picker.rips.list.PickerListLogic.this
                kotlinx.coroutines.flow.MutableSharedFlow r1 = r0.getContactLoadResult()
                com.ss.android.ugc.aweme.im.picker.rips.list.PickerListLogic r0 = com.ss.android.ugc.aweme.im.picker.rips.list.PickerListLogic.this
                com.ss.android.ugc.aweme.im.picker.data.repository.PickerRepository r0 = r0.getRepository()
                java.util.List<X.0xvb> r8 = r0.LIZ
                boolean r0 = kotlin.Result.m1872isFailureimpl(r9)
                if (r0 == 0) goto L97
                r9 = r4
            L97:
                java.util.List r9 = (java.util.List) r9
                if (r9 != 0) goto L9f
                java.util.List r9 = kotlin.collections.CollectionsKt.emptyList()
            L9f:
                com.ss.android.ugc.aweme.im.picker.rips.list.PickerListLogic r0 = com.ss.android.ugc.aweme.im.picker.rips.list.PickerListLogic.this
                com.ss.android.ugc.aweme.im.picker.data.repository.PickerRepository r0 = r0.getRepository()
                boolean r7 = r0.LJ
                X.0LUK r4 = new X.0LUK
                boolean r6 = r10.$isLoadMore
                r5 = 0
                r4.<init>(r5, r6, r7, r8, r9)
                r10.label = r3
                java.lang.Object r0 = r1.emit(r4, r10)
                if (r0 != r2) goto L14
                return r2
            Lb8:
                java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r1.<init>(r0)
                throw r1
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.picker.rips.list.PickerListLogic.AnonymousClass2.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PickerListLogic(InjectionAware injectionAware, C572400MQh page) {
        super(injectionAware);
        Intrinsics.checkNotNullParameter(injectionAware, "injectionAware");
        Intrinsics.checkNotNullParameter(page, "page");
        this.page = page;
        this.pageLogic$delegate = getInjectionAware().LJIIIZ(this, PickerPageServiceLogic.class, null);
        this.repository$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(this, 528));
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void loadData(boolean r9, boolean r10) {
        /*
            r8 = this;
            kotlinx.coroutines.Job r0 = r8.loadJob
            if (r0 == 0) goto L16
            boolean r1 = r0.isActive()
            r0 = 1
            if (r1 != r0) goto L16
        Lb:
            r4 = 0
            if (r0 == 0) goto L18
            com.ss.android.ugc.aweme.im.service.utils.IMModuleTag r1 = com.ss.android.ugc.aweme.im.service.utils.IMModuleTag.PICKER
            java.lang.String r0 = "is loading..."
            com.ss.android.ugc.aweme.im.service.utils.IMLog2.LJIIJ(r1, r0, r4)
            return
        L16:
            r0 = 0
            goto Lb
        L18:
            com.ss.android.ugc.aweme.im.service.utils.IMModuleTag r2 = com.ss.android.ugc.aweme.im.service.utils.IMModuleTag.PICKER
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "loadData loadMore = "
            r1.append(r0)
            r1.append(r9)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            com.ss.android.ugc.aweme.im.service.utils.IMLog2.LJIIJ(r2, r0, r4)
            com.ss.android.ugc.aweme.im.picker.monitor.ContactSelectPanelMonitor.LIZLLL()
            kotlin.jvm.internal.ALambdaS23S0010000_13 r1 = new kotlin.jvm.internal.ALambdaS23S0010000_13
            r0 = 21
            r1.<init>(r9, r0)
            r8.setState(r1)
            com.ss.android.ugc.aweme.rips.InjectionAware r1 = r8.getInjectionAware()
            java.lang.Class<androidx.lifecycle.LifecycleOwner> r0 = androidx.lifecycle.LifecycleOwner.class
            java.lang.Object r0 = r1.get(r0, r4)
            androidx.lifecycle.LifecycleOwner r0 = (androidx.lifecycle.LifecycleOwner) r0
            androidx.lifecycle.LifecycleCoroutineScope r2 = androidx.lifecycle.LifecycleOwnerKt.getLifecycleScope(r0)
            kotlinx.coroutines.CoroutineExceptionHandler$Key r0 = kotlinx.coroutines.CoroutineExceptionHandler.Key
            X.0MQ3 r1 = new X.0MQ3
            r1.<init>(r0, r8, r2, r9)
            kotlinx.coroutines.CoroutineDispatcher r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()
            kotlin.coroutines.CoroutineContext r3 = r0.plus(r1)
            com.ss.android.ugc.aweme.im.picker.rips.list.PickerListLogic$loadData$2 r5 = new com.ss.android.ugc.aweme.im.picker.rips.list.PickerListLogic$loadData$2
            r5.<init>(r10, r9, r4)
            r6 = 2
            r7 = r4
            kotlinx.coroutines.Job r0 = kotlinx.coroutines.BuildersKt.launch$default(r2, r3, r4, r5, r6, r7)
            r8.loadJob = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.picker.rips.list.PickerListLogic.loadData(boolean, boolean):void");
    }
}
