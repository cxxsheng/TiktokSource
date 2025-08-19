package com.ss.android.ugc.aweme.album.als.biz;

import X.C0QRP;
import X.C0QRR;
import X.C2268221DjV;
import X.C680150QfK;
import X.C680170QfM;
import X.InterfaceC383470Ety;
import X.InterfaceC673950QOw;
import X.InterfaceC680210QfQ;
import androidx.lifecycle.LifecycleOwnerKt;
import com.bytedance.als.LogicComponent;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.album.als.biz.CreationXBizAlbumComponent;
import com.ss.android.ugc.aweme.album.model.AvAlbumModel;
import com.ss.android.ugc.aweme.album.model.ChooseMediaViewModel;
import com.ss.android.ugc.aweme.album.model.MyMediaModel;
import com.ss.android.ugc.aweme.album.ui.fragment.MvImageChooseAdapter;
import com.ss.android.ugc.aweme.tools.draft.security.CreationXBizServiceImpl;
import kotlin.KotlinNothingValueException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS129S0110000_16;
import kotlin.jvm.internal.ALambdaS541S0200000_16;
import kotlin.jvm.internal.ALambdaS847S0100000_16;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.MutableSharedFlow;

/* loaded from: classes9.dex */
public final class CreationXBizAlbumComponent extends LogicComponent<InterfaceC673950QOw> implements InterfaceC673950QOw, InterfaceC680210QfQ {
    public static final /* synthetic */ KProperty<Object>[] e;
    public final ObjectContainer a;
    public final C680150QfK b;
    public final C680150QfK c;
    public final C680150QfK d;

    @Override // com.bytedance.als.LogicComponent
    public final InterfaceC383470Ety getApiComponent() {
        return this;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    public final AvAlbumModel s0() {
        return (AvAlbumModel) this.c.getValue(this, e[1]);
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onStart() {
        super.onStart();
        C2268221DjV.LIZ().LJIJ();
        CreationXBizServiceImpl.LIZ.LIZJ(new ALambdaS847S0100000_16(this, 119));
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onStop() {
        super.onStop();
        C2268221DjV.LIZ().LJIJ();
        CreationXBizServiceImpl.LIZ.LIZJ(new ALambdaS847S0100000_16(this, 120));
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(CreationXBizAlbumComponent.class, "viewModel", "getViewModel()Lcom/ss/android/ugc/aweme/album/model/ChooseMediaViewModel;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(CreationXBizAlbumComponent.class, "avAlbumModel", "getAvAlbumModel()Lcom/ss/android/ugc/aweme/album/model/AvAlbumModel;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(CreationXBizAlbumComponent.class, "albumEventApi", "getAlbumEventApi()Lcom/ss/android/ugc/aweme/album/als/eventDispatch/AlbumEventApi;", 0);
        Reflection.property1(propertyReference1Impl3);
        e = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3};
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onCreate() {
        super.onCreate();
        ((C0QRP) this.d.getValue(this, e[2])).cx0().LIZ(new C0QRR() { // from class: X.0QRZ
            @Override // X.InterfaceC676910Qa6
            public final void getPriority() {
            }

            @Override // X.C0QRR
            public final void LJJJZ(MyMediaModel myMediaModel, MvImageChooseAdapter.ClickFrom clickFrom) {
                if (myMediaModel != null) {
                    CreationXBizAlbumComponent creationXBizAlbumComponent = this.a;
                    creationXBizAlbumComponent.getClass();
                    C2268221DjV.LIZ().LJIJ();
                    CreationXBizServiceImpl.LIZ.LIZJ(new ALambdaS541S0200000_16(creationXBizAlbumComponent, myMediaModel, 15));
                }
            }

            @Override // X.C0QRR
            public final void LLLZZ(MyMediaModel myMediaModel, boolean z) {
                if (myMediaModel != null) {
                    CreationXBizAlbumComponent creationXBizAlbumComponent = this.a;
                    creationXBizAlbumComponent.getClass();
                    if (z) {
                        C2268221DjV.LIZ().LJIJ();
                        CreationXBizServiceImpl.LIZ.LIZJ(new ALambdaS541S0200000_16(creationXBizAlbumComponent, myMediaModel, 15));
                    }
                }
            }
        });
        BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), Dispatchers.getMain().getImmediate(), null, new AnonymousClass2(null), 2, null);
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.album.als.biz.CreationXBizAlbumComponent$onCreate$2", f = "CreationXBizAlbumComponent.kt", i = {}, l = {55}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.album.als.biz.CreationXBizAlbumComponent$onCreate$2, reason: invalid class name */
    /* loaded from: classes45.dex */
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public int label;

        public AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return CreationXBizAlbumComponent.this.new AnonymousClass2(continuation);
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
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            } else {
                ResultKt.throwOnFailure(obj);
                CreationXBizAlbumComponent creationXBizAlbumComponent = CreationXBizAlbumComponent.this;
                MutableSharedFlow<Boolean> mutableSharedFlow = ((ChooseMediaViewModel) creationXBizAlbumComponent.b.getValue(creationXBizAlbumComponent, CreationXBizAlbumComponent.e[0])).s;
                final CreationXBizAlbumComponent creationXBizAlbumComponent2 = CreationXBizAlbumComponent.this;
                FlowCollector<? super Boolean> flowCollector = new FlowCollector() { // from class: X.0QUx
                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public final Object emit(Object obj2, Continuation continuation) {
                        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
                        C2268221DjV.LIZ().LJIJ();
                        CreationXBizServiceImpl.LIZ.LIZJ(new ALambdaS129S0110000_16(creationXBizAlbumComponent2, zBooleanValue, 0));
                        return Unit.INSTANCE;
                    }
                };
                this.label = 1;
                if (mutableSharedFlow.collect(flowCollector, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            throw new KotlinNothingValueException();
        }
    }

    public CreationXBizAlbumComponent(ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.b = C680170QfM.LIZ(diContainer, ChooseMediaViewModel.class);
        this.c = C680170QfM.LIZ(diContainer, AvAlbumModel.class);
        this.d = C680170QfM.LIZ(diContainer, C0QRP.class);
    }
}
