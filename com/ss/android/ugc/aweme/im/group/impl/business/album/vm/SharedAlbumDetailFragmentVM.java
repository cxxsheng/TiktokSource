package com.ss.android.ugc.aweme.im.group.impl.business.album.vm;

import X.C0LT6;
import X.C547610LSy;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.im.group.impl.business.album.repo.SharedAlbumRepository;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import kotlin.KotlinNothingValueException;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import org.greenrobot.eventbus.Subscribe;

/* loaded from: classes6.dex */
public final class SharedAlbumDetailFragmentVM extends ViewModel {
    public static final /* synthetic */ int i = 0;
    public String a;
    public String b;
    public String c;
    public boolean d;
    public boolean e;
    public final Set<String> f = new LinkedHashSet();
    public final MutableStateFlow<C0LT6> g = StateFlowKt.MutableStateFlow(null);
    public SharedAlbumRepository h;

    @Override // androidx.lifecycle.ViewModel
    public final void onCleared() {
        EventBusWrapper.unregister(this);
        SharedAlbumRepository sharedAlbumRepository = this.h;
        if (sharedAlbumRepository != null) {
            CoroutineScopeKt.cancel$default(sharedAlbumRepository, null, 1, null);
        }
        super.onCleared();
    }

    public final Map<String, String> Yk1() {
        Pair[] pairArr = new Pair[2];
        String str = this.b;
        String str2 = "";
        if (str == null) {
            str = "";
        }
        pairArr[0] = TuplesKt.to("enter_from", str);
        String str3 = this.c;
        if (str3 != null) {
            str2 = str3;
        }
        pairArr[1] = TuplesKt.to("enter_method", str2);
        return MapsKt__MapsKt.mutableMapOf(pairArr);
    }

    public final void start() {
        EventBusWrapper.register(this);
        this.h = new SharedAlbumRepository(this.a, null);
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new AnonymousClass1(null), 2, null);
        SharedAlbumRepository sharedAlbumRepository = this.h;
        if (sharedAlbumRepository != null) {
            sharedAlbumRepository.ni0();
        }
    }

    @Subscribe
    public final void onMediaDelete(C547610LSy event) {
        SharedAlbumRepository sharedAlbumRepository;
        Intrinsics.checkNotNullParameter(event, "event");
        if (Intrinsics.areEqual(event.LIZ, this.a) && (sharedAlbumRepository = this.h) != null) {
            sharedAlbumRepository.LIZ(event.LIZIZ);
        }
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.im.group.impl.business.album.vm.SharedAlbumDetailFragmentVM$start$1", f = "SharedAlbumDetailFragmentVM.kt", i = {}, l = {75}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.im.group.impl.business.album.vm.SharedAlbumDetailFragmentVM$start$1, reason: invalid class name */
    /* loaded from: classes54.dex */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public int label;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return SharedAlbumDetailFragmentVM.this.new AnonymousClass1(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            MutableStateFlow<C0LT6> mutableStateFlow;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            } else {
                ResultKt.throwOnFailure(obj);
                final SharedAlbumDetailFragmentVM sharedAlbumDetailFragmentVM = SharedAlbumDetailFragmentVM.this;
                SharedAlbumRepository sharedAlbumRepository = sharedAlbumDetailFragmentVM.h;
                if (sharedAlbumRepository != null && (mutableStateFlow = sharedAlbumRepository.h) != null) {
                    FlowCollector<? super C0LT6> flowCollector = new FlowCollector() { // from class: X.0FeF
                        @Override // kotlinx.coroutines.flow.FlowCollector
                        public final Object emit(Object obj2, Continuation continuation) {
                            Object objEmit = sharedAlbumDetailFragmentVM.g.emit(obj2, continuation);
                            if (objEmit != IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                                return Unit.INSTANCE;
                            }
                            return objEmit;
                        }
                    };
                    this.label = 1;
                    if (mutableStateFlow.collect(flowCollector, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    return Unit.INSTANCE;
                }
            }
            throw new KotlinNothingValueException();
        }
    }
}
