package com.ss.android.ugc.aweme.im.contactpicker.repository;

import X.C0FDU;
import X.C0FDV;
import X.C1839270xr0;
import X.C375310Ego;
import X.InterfaceC1845330y0m;
import X.InterfaceC1845380y0r;
import X.InterfaceC375380Egv;
import X.InterfaceC375460Eh3;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* loaded from: classes54.dex */
public final class FollowEachOtherRepository implements InterfaceC375460Eh3, InterfaceC1845330y0m<IMContact>, InterfaceC1845380y0r {
    public final CoroutineContext a = Dispatchers.getMain().plus(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null));
    public final InterfaceC375380Egv b;
    public final MutableStateFlow<C0FDV> c;
    public final MutableStateFlow<C375310Ego> d;

    @Override // X.InterfaceC375460Eh3
    public final StateFlow<C0FDV> Lh1() {
        return this.c;
    }

    @Override // X.InterfaceC375460Eh3
    public final MutableStateFlow WX() {
        return this.d;
    }

    @Override // kotlinx.coroutines.CoroutineScope
    public final CoroutineContext getCoroutineContext() {
        return this.a;
    }

    @Override // X.InterfaceC375460Eh3
    public final void onDestroy() {
        CoroutineScopeKt.cancel$default(this, null, 1, null);
        this.b.LJFF();
        this.b.LIZJ();
    }

    @Override // X.InterfaceC375460Eh3
    public final void loadMore() {
        IMLog2.LJIIJ(IMModuleTag.CONTACT_PICKER, "FollowEachOtherPickerRepository loadMore", null);
        if (this.b.isLoading()) {
            return;
        }
        this.b.LIZLLL();
    }

    @Override // X.InterfaceC375460Eh3
    public final void ni0() {
        IMLog2.LJIIJ(IMModuleTag.CONTACT_PICKER, "FollowEachOtherPickerRepository loadFirstPage", null);
        if (this.b.isLoading()) {
            return;
        }
        this.b.refreshData();
    }

    public FollowEachOtherRepository() {
        InterfaceC375380Egv interfaceC375380EgvLIZIZ = C1839270xr0.LIZIZ.LIZIZ();
        interfaceC375380EgvLIZIZ.LJ(this);
        interfaceC375380EgvLIZIZ.LIZIZ(this);
        this.b = interfaceC375380EgvLIZIZ;
        this.c = StateFlowKt.MutableStateFlow(null);
        this.d = StateFlowKt.MutableStateFlow(null);
    }

    @Override // X.InterfaceC375460Eh3
    public final boolean hasMore() {
        IMModuleTag iMModuleTag = IMModuleTag.CONTACT_PICKER;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FollowEachOtherPickerRepository hasMore: ");
        sb.append(this.b.hasMore());
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
        return this.b.hasMore();
    }

    @Override // X.InterfaceC375460Eh3
    public final boolean isLoading() {
        IMModuleTag iMModuleTag = IMModuleTag.CONTACT_PICKER;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FollowEachOtherPickerRepository isLoading: ");
        sb.append(this.b.isLoading());
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
        return this.b.isLoading();
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.im.contactpicker.repository.FollowEachOtherRepository$onLoadError$1", f = "FollowEachOtherRepository.kt", i = {}, l = {69}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.im.contactpicker.repository.FollowEachOtherRepository$onLoadError$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ Throwable $t;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(Throwable th, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$t = th;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return FollowEachOtherRepository.this.new AnonymousClass1(this.$t, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i == 1) {
                    ResultKt.throwOnFailure(obj);
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } else {
                ResultKt.throwOnFailure(obj);
                MutableStateFlow<C0FDV> mutableStateFlow = FollowEachOtherRepository.this.c;
                C0FDU c0fdu = new C0FDU(this.$t, false);
                this.label = 1;
                if (mutableStateFlow.emit(c0fdu, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return Unit.INSTANCE;
        }
    }

    @Override // X.InterfaceC1845380y0r
    public final void D2(Throwable t2) {
        Intrinsics.checkNotNullParameter(t2, "t");
        IMModuleTag iMModuleTag = IMModuleTag.CONTACT_PICKER;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FollowEachOtherPickerRepository onSearchError ");
        sb.append(t2);
        IMLog2.LIZJ(iMModuleTag, StringBuilderCache.release(sb));
        BuildersKt__Builders_commonKt.launch$default(this, null, null, new FollowEachOtherRepository$onSearchError$1(this, null), 3, null);
    }

    @Override // X.InterfaceC1845330y0m
    public final void d6(Throwable t2) {
        Intrinsics.checkNotNullParameter(t2, "t");
        IMModuleTag iMModuleTag = IMModuleTag.CONTACT_PICKER;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FollowEachOtherPickerRepository onLoadMoreError: ");
        sb.append(t2);
        IMLog2.LIZJ(iMModuleTag, StringBuilderCache.release(sb));
        BuildersKt__Builders_commonKt.launch$default(this, null, null, new FollowEachOtherRepository$onLoadMoreError$1(this, t2, null), 3, null);
    }

    @Override // X.InterfaceC1845330y0m
    public final void onLoadError(Throwable t2) {
        Intrinsics.checkNotNullParameter(t2, "t");
        IMModuleTag iMModuleTag = IMModuleTag.CONTACT_PICKER;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FollowEachOtherPickerRepository onLoadError: ");
        sb.append(t2);
        IMLog2.LIZJ(iMModuleTag, StringBuilderCache.release(sb));
        BuildersKt__Builders_commonKt.launch$default(this, null, null, new AnonymousClass1(t2, null), 3, null);
    }

    @Override // X.InterfaceC375460Eh3
    public final void search(String keyword) {
        Intrinsics.checkNotNullParameter(keyword, "keyword");
        IMModuleTag iMModuleTag = IMModuleTag.CONTACT_PICKER;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FollowEachOtherPickerRepository search: ");
        sb.append(keyword);
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
        this.b.search(keyword);
    }

    @Override // X.InterfaceC1845330y0m
    public final void CO(List<IMContact> list, boolean z) {
        Intrinsics.checkNotNullParameter(list, "list");
        IMLog2.LJIIJ(IMModuleTag.CONTACT_PICKER, "FollowEachOtherPickerRepository onLoadSuccess", null);
        BuildersKt__Builders_commonKt.launch$default(this, null, null, new FollowEachOtherRepository$onLoadSuccess$1(this, list, z, null), 3, null);
    }

    @Override // X.InterfaceC1845330y0m
    public final void Dh(List<IMContact> list, boolean z) {
        Intrinsics.checkNotNullParameter(list, "list");
        IMLog2.LJIIJ(IMModuleTag.CONTACT_PICKER, "FollowEachOtherPickerRepository onLoadMoreSuccess", null);
        BuildersKt__Builders_commonKt.launch$default(this, null, null, new FollowEachOtherRepository$onLoadMoreSuccess$1(this, list, z, null), 3, null);
    }

    @Override // X.InterfaceC1845380y0r
    public final void LLI(String keyword, List list) {
        Intrinsics.checkNotNullParameter(list, "list");
        Intrinsics.checkNotNullParameter(keyword, "keyword");
        IMLog2.LJIIJ(IMModuleTag.CONTACT_PICKER, "FollowEachOtherPickerRepository onSearchResult", null);
        BuildersKt__Builders_commonKt.launch$default(this, null, null, new FollowEachOtherRepository$onSearchResult$1(this, list, keyword, null), 3, null);
    }
}
