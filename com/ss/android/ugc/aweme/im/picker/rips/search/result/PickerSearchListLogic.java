package com.ss.android.ugc.aweme.im.picker.rips.search.result;

import X.C0MQ5;
import X.C0MQQ;
import X.C1748690vUu;
import X.C1848800y6N;
import X.C1849320y7D;
import X.C1866710yZG;
import com.ss.android.ugc.aweme.im.abtest.IMSharePanelSearchOpenKeyboardClickMob;
import com.ss.android.ugc.aweme.im.picker.data.repository.PickerRepository;
import com.ss.android.ugc.aweme.im.picker.rips.list.BasePickerListLogic;
import com.ss.android.ugc.aweme.im.picker.rips.service.PickerPageServiceLogic;
import com.ss.android.ugc.aweme.rips.InjectionAware;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import java.util.concurrent.CancellationException;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS367S0000000_13;
import kotlin.jvm.internal.ALambdaS844S0100000_13;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;

/* loaded from: classes6.dex */
public final class PickerSearchListLogic extends BasePickerListLogic implements PickerSearchLogicApi {
    public static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    public boolean editHasFocus;
    public boolean isSearchUIShow;
    public boolean isShowSearchList;
    public String lastKeyword;
    public final ReadOnlyProperty pageServiceLogic$delegate;
    public final Lazy repository$delegate;
    public final Lazy searchEditUICallback$delegate;
    public Job searchJob;

    public final void retrySearch() {
        String str = this.lastKeyword;
        if (str != null) {
            searchKeyword(str);
        }
    }

    private final PickerRepository getRepository() {
        return (PickerRepository) this.repository$delegate.getValue();
    }

    private final C0MQ5 getSearchEditUICallback() {
        return (C0MQ5) this.searchEditUICallback$delegate.getValue();
    }

    public final PickerPageServiceLogic getPageServiceLogic() {
        return (PickerPageServiceLogic) this.pageServiceLogic$delegate.getValue(this, $$delegatedProperties[0]);
    }

    @Override // com.ss.android.ugc.aweme.rips.BasicRipsLogic, X.InterfaceC1738350vEE
    public void onCreate() {
        super.onCreate();
        observerContactLoadResult();
        observeItemListChange();
        observeHeadChange();
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(PickerSearchListLogic.class, "pageServiceLogic", "getPageServiceLogic()Lcom/ss/android/ugc/aweme/im/picker/rips/service/PickerPageServiceLogic;", 0);
        Reflection.property1(propertyReference1Impl);
        $$delegatedProperties = new KProperty[]{propertyReference1Impl};
    }

    private final void refreshSearchUIEvent() {
        boolean z;
        if (!this.editHasFocus && !this.isShowSearchList) {
            z = false;
        } else {
            z = true;
        }
        if (this.isSearchUIShow == z) {
            return;
        }
        this.isSearchUIShow = z;
        C0MQ5 searchEditUICallback = getSearchEditUICallback();
        if (searchEditUICallback != null) {
            searchEditUICallback.LIZ(z);
        }
    }

    @Override // com.ss.android.ugc.aweme.im.picker.rips.list.BasePickerListLogic
    public boolean isCurrentPage() {
        String str;
        C0MQQ state = getState();
        if (state != null) {
            str = state.a;
        } else {
            str = null;
        }
        return C1748690vUu.LIZ(str);
    }

    @Override // com.ss.android.ugc.aweme.rips.BasicRipsLogic
    public void onDestroy() {
        super.onDestroy();
        Job job = this.searchJob;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        PickerRepository repository = getRepository();
        if (repository != null) {
            repository.LJ();
        }
    }

    @Override // com.ss.android.ugc.aweme.im.picker.rips.search.result.PickerSearchLogicApi
    public void onShowChange(boolean z) {
        C0MQ5 searchEditUICallback = getSearchEditUICallback();
        if (searchEditUICallback != null) {
            searchEditUICallback.LIZLLL();
        }
        this.isShowSearchList = z;
        refreshSearchUIEvent();
    }

    @Override // com.ss.android.ugc.aweme.im.picker.rips.search.result.PickerSearchLogicApi
    public void afterTextChanged(String str) {
        if (str != null && str.length() != 0) {
            searchKeyword(str);
        } else {
            setState(AFLambdaS367S0000000_13.get$arr$(152));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PickerSearchListLogic(InjectionAware injectionAware) {
        super(injectionAware);
        Intrinsics.checkNotNullParameter(injectionAware, "injectionAware");
        this.pageServiceLogic$delegate = getInjectionAware().LJIIIZ(this, PickerPageServiceLogic.class, null);
        this.searchEditUICallback$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(this, 531));
        this.repository$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(this, 530));
    }

    @Override // com.ss.android.ugc.aweme.im.picker.rips.search.result.PickerSearchLogicApi
    public void onEditFocusChange(boolean z) {
        C0MQ5 searchEditUICallback = getSearchEditUICallback();
        if (searchEditUICallback != null) {
            searchEditUICallback.LJI();
        }
        this.editHasFocus = z;
        refreshSearchUIEvent();
        if (z && IMSharePanelSearchOpenKeyboardClickMob.LIZ()) {
            String str = C1848800y6N.LIZ;
            C1866710yZG.LJFF("im_share_list_enter_search", ((C1849320y7D) C1866710yZG.LIZLLL()).builder());
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void searchKeyword(java.lang.String r10) {
        /*
            r9 = this;
            kotlinx.coroutines.Job r0 = r9.searchJob
            if (r0 == 0) goto L16
            boolean r1 = r0.isActive()
            r0 = 1
            if (r1 != r0) goto L16
        Lb:
            r5 = 0
            if (r0 == 0) goto L18
            com.ss.android.ugc.aweme.im.service.utils.IMModuleTag r1 = com.ss.android.ugc.aweme.im.service.utils.IMModuleTag.PICKER
            java.lang.String r0 = "is searching..."
            com.ss.android.ugc.aweme.im.service.utils.IMLog2.LJIIJ(r1, r0, r5)
            return
        L16:
            r0 = 0
            goto Lb
        L18:
            com.ss.android.ugc.aweme.im.service.utils.IMModuleTag r2 = com.ss.android.ugc.aweme.im.service.utils.IMModuleTag.PICKER
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "PickerSearchListLogic searchKeyword "
            r1.append(r0)
            r1.append(r10)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            com.ss.android.ugc.aweme.im.service.utils.IMLog2.LJIIJ(r2, r0, r5)
            java.lang.String r0 = r9.lastKeyword
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r10)
            if (r0 != 0) goto L3f
            kotlin.jvm.internal.ALambdaS64S1000000_13 r1 = new kotlin.jvm.internal.ALambdaS64S1000000_13
            r0 = 13
            r1.<init>(r10, r0)
            r9.setState(r1)
        L3f:
            r9.lastKeyword = r10
            com.ss.android.ugc.aweme.im.picker.data.repository.PickerRepository r2 = r9.getRepository()
            com.ss.android.ugc.aweme.rips.InjectionAware r1 = r9.getInjectionAware()
            java.lang.Class<androidx.lifecycle.LifecycleOwner> r0 = androidx.lifecycle.LifecycleOwner.class
            java.lang.Object r0 = r1.get(r0, r5)
            androidx.lifecycle.LifecycleOwner r0 = (androidx.lifecycle.LifecycleOwner) r0
            androidx.lifecycle.LifecycleCoroutineScope r3 = androidx.lifecycle.LifecycleOwnerKt.getLifecycleScope(r0)
            kotlinx.coroutines.CoroutineExceptionHandler$Key r0 = kotlinx.coroutines.CoroutineExceptionHandler.Key
            X.0MQ4 r1 = new X.0MQ4
            r1.<init>(r0, r9, r3, r10)
            kotlinx.coroutines.CoroutineDispatcher r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()
            kotlin.coroutines.CoroutineContext r4 = r0.plus(r1)
            com.ss.android.ugc.aweme.im.picker.rips.search.result.PickerSearchListLogic$searchKeyword$2 r6 = new com.ss.android.ugc.aweme.im.picker.rips.search.result.PickerSearchListLogic$searchKeyword$2
            r6.<init>(r2, r10, r9, r5)
            r7 = 2
            r8 = r5
            kotlinx.coroutines.Job r0 = kotlinx.coroutines.BuildersKt.launch$default(r3, r4, r5, r6, r7, r8)
            r9.searchJob = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.picker.rips.search.result.PickerSearchListLogic.searchKeyword(java.lang.String):void");
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.im.picker.rips.search.result.PickerSearchListLogic$searchKeyword$2", f = "PickerSearchListLogic.kt", i = {2}, l = {113, 117, NitaOptAB.OPEN_ALL, 131}, m = "invokeSuspend", n = {"curRepository"}, s = {"L$0"})
    /* renamed from: com.ss.android.ugc.aweme.im.picker.rips.search.result.PickerSearchListLogic$searchKeyword$2, reason: invalid class name */
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ String $keyword;
        public final /* synthetic */ PickerRepository $searchRepository;
        public Object L$0;
        public int label;
        public final /* synthetic */ PickerSearchListLogic this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(PickerRepository pickerRepository, String str, PickerSearchListLogic pickerSearchListLogic, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$searchRepository = pickerRepository;
            this.$keyword = str;
            this.this$0 = pickerSearchListLogic;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(this.$searchRepository, this.$keyword, this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Removed duplicated region for block: B:18:0x004b  */
        /* JADX WARN: Removed duplicated region for block: B:22:0x0057  */
        /* JADX WARN: Removed duplicated region for block: B:41:0x00bc  */
        /* JADX WARN: Type inference failed for: r7v4, types: [X.0LU7] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r21) throws java.lang.Exception {
            /*
                Method dump skipped, instructions count: 275
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.picker.rips.search.result.PickerSearchListLogic.AnonymousClass2.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }
}
