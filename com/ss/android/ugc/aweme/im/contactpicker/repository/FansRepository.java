package com.ss.android.ugc.aweme.im.contactpicker.repository;

import X.C0FDV;
import X.C375310Ego;
import X.InterfaceC375460Eh3;
import X.InterfaceC375520Eh9;
import Y.AConsumerS96S0100000_8;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.scene.Scene;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.im.sdk.group.fansgroup.model.RecommendFansResponse;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS309S0000000_12;
import kotlin.jvm.internal.ALambdaS79S0110000_8;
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
import retrofit2.http.GET;
import retrofit2.http.Query;

/* loaded from: classes54.dex */
public final class FansRepository implements InterfaceC375460Eh3 {
    public final int a;
    public Disposable f;
    public int h;
    public boolean j;
    public final CoroutineContext b = Dispatchers.getMain().plus(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null));
    public final List<IMContact> c = new ArrayList();
    public final MutableStateFlow<C0FDV> d = StateFlowKt.MutableStateFlow(null);
    public final MutableStateFlow<C375310Ego> e = StateFlowKt.MutableStateFlow(null);
    public final Lazy g = LazyKt__LazyJVMKt.lazy(AFLambdaS309S0000000_12.get$arr$(202));
    public boolean i = true;

    public interface FansListApi {
        @GET("/aweme/v1/im/group/invite/fans_list")
        Observable<RecommendFansResponse> getInviteFansList(@Query(Scene.SCENE_SERVICE) int i, @Query("cursor") int i2);
    }

    @Override // X.InterfaceC375460Eh3
    public final StateFlow<C0FDV> Lh1() {
        return this.d;
    }

    @Override // X.InterfaceC375460Eh3
    public final MutableStateFlow WX() {
        return this.e;
    }

    @Override // kotlinx.coroutines.CoroutineScope
    public final CoroutineContext getCoroutineContext() {
        return this.b;
    }

    @Override // X.InterfaceC375460Eh3
    public final boolean hasMore() {
        return this.i;
    }

    @Override // X.InterfaceC375460Eh3
    public final boolean isLoading() {
        return this.j;
    }

    @Override // X.InterfaceC375460Eh3
    public final void loadMore() {
        IMLog2.LJIIJ(IMModuleTag.CONTACT_PICKER, "FansContactPickerRepository loadMore", null);
        LIZ();
    }

    @Override // X.InterfaceC375460Eh3
    public final void ni0() {
        IMLog2.LJIIJ(IMModuleTag.CONTACT_PICKER, "FansContactPickerRepository loadFirstPage", null);
        LIZ();
    }

    @Override // X.InterfaceC375460Eh3
    public final void onDestroy() {
        CoroutineScopeKt.cancel$default(this, null, 1, null);
        Disposable disposable = this.f;
        if (disposable != null) {
            disposable.dispose();
        }
    }

    public final void LIZ() {
        if (this.j) {
            IMLog2.LJIIJ(IMModuleTag.CONTACT_PICKER, "FansContactPickerRepository loadData, is loading, return", null);
            return;
        }
        IMModuleTag iMModuleTag = IMModuleTag.CONTACT_PICKER;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FansContactPickerRepository loadData, cursor: ");
        sb.append(this.h);
        sb.append(", scene ");
        sb.append(this.a);
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
        boolean z = true;
        this.j = true;
        if (this.h != 0) {
            z = false;
        }
        Disposable disposable = this.f;
        if (disposable != null) {
            disposable.dispose();
        }
        this.f = ((FansListApi) this.g.getValue()).getInviteFansList(this.a, this.h).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS96S0100000_8(new ALambdaS79S0110000_8(this, z, 3), 7), new AConsumerS96S0100000_8(new ALambdaS79S0110000_8(this, z, 4), 7));
    }

    @Override // X.InterfaceC375460Eh3
    public final void search(String keyword) {
        Intrinsics.checkNotNullParameter(keyword, "keyword");
        BuildersKt__Builders_commonKt.launch$default(this, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new AnonymousClass1(keyword, this, null), 2, null);
    }

    public FansRepository(int i) {
        this.a = i;
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.im.contactpicker.repository.FansRepository$search$1", f = "FansRepository.kt", i = {}, l = {149}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.im.contactpicker.repository.FansRepository$search$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ String $keyword;
        public int label;
        public final /* synthetic */ FansRepository this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(String str, FansRepository fansRepository, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$keyword = str;
            this.this$0 = fansRepository;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$keyword, this.this$0, continuation);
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
                List<InterfaceC375520Eh9> listLIZIZ = PlatformAbility.LIZIZ.getFollowRelation().LIZIZ(this.$keyword);
                ArrayList arrayList = new ArrayList();
                for (Object obj2 : listLIZIZ) {
                    if (obj2 instanceof IMContact) {
                        arrayList.add(obj2);
                    }
                }
                ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    InterfaceC375520Eh9 interfaceC375520Eh9 = (InterfaceC375520Eh9) it.next();
                    Intrinsics.checkNotNull(interfaceC375520Eh9, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.service.model.IMContact");
                    arrayList2.add(interfaceC375520Eh9);
                }
                MutableStateFlow<C375310Ego> mutableStateFlow = this.this$0.e;
                C375310Ego c375310Ego = new C375310Ego(arrayList2, this.$keyword);
                this.label = 1;
                if (mutableStateFlow.emit(c375310Ego, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return Unit.INSTANCE;
        }
    }
}
