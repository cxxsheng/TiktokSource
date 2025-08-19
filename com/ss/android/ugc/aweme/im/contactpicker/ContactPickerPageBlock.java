package com.ss.android.ugc.aweme.im.contactpicker;

import X.AbstractC1832310xfm;
import X.C0FDP;
import X.C0FDQ;
import X.C0FDR;
import X.C0FEJ;
import X.C375640EhL;
import X.C375960Ehr;
import X.C383870Euc;
import X.InterfaceC375350Egs;
import X.InterfaceC375920Ehn;
import X.InterfaceC390660FDh;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.sdk.chatprofile.block.core.Block;
import com.ss.android.ugc.aweme.im.sdk.chatprofile.block.core.RelationType;
import com.xiaomi.camera.sdk.BuildConfig;
import java.util.List;
import kotlin.KotlinNothingValueException;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.MutableStateFlow;

/* loaded from: classes54.dex */
public final class ContactPickerPageBlock extends AbstractC1832310xfm<ContactPickerPageBlock, ConstraintLayout.LayoutParams> {
    public final InterfaceC390660FDh u;
    public final C0FEJ v;
    public final C0FDQ w;

    @Override // X.AbstractC1832310xfm, X.AbstractC1832320xfn, com.ss.android.ugc.aweme.im.sdk.chatprofile.block.core.Block, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // X.AbstractC1832310xfm
    public final RelationType LJJIJLIJ() {
        return RelationType.INDEPENDENT;
    }

    @Override // X.AbstractC1832310xfm
    public final ViewGroup.MarginLayoutParams LJJIJL() {
        return new ConstraintLayout.LayoutParams(0, -2);
    }

    public final void LJJJ() {
        InterfaceC390660FDh interfaceC390660FDh = this.u;
        if (interfaceC390660FDh instanceof C0FDP) {
            for (C383870Euc c383870Euc : ((C0FDP) interfaceC390660FDh).LIZIZ) {
                InterfaceC375920Ehn interfaceC375920Ehn = this.v.LIZLLL.LIZIZ;
                if (interfaceC375920Ehn != null) {
                    interfaceC375920Ehn.LIZIZ(c383870Euc);
                }
            }
        }
    }

    @Override // X.AbstractC1832320xfn, com.ss.android.ugc.aweme.im.sdk.chatprofile.block.core.Block
    public final void onCreate() {
        super.onCreate();
        ContactPickerSearchBoxBlock contactPickerSearchBoxBlock = new ContactPickerSearchBoxBlock(this.v.LIZJ);
        contactPickerSearchBoxBlock.f = R.id.k55;
        ConstraintLayout.LayoutParams layoutParams = new ConstraintLayout.LayoutParams(0, -2);
        layoutParams.topToTop = 0;
        layoutParams.startToStart = 0;
        layoutParams.endToEnd = 0;
        LJJIIJZLJL(contactPickerSearchBoxBlock, layoutParams, true);
        InterfaceC390660FDh interfaceC390660FDh = this.u;
        if (interfaceC390660FDh instanceof C383870Euc) {
            C375640EhL c375640EhL = new C375640EhL(this);
            Block contactPickerListContainerBlock = new ContactPickerListContainerBlock(CollectionsKt__CollectionsJVMKt.listOf(this.u), c375640EhL, 8.0f, this.w);
            ConstraintLayout.LayoutParams layoutParams2 = new ConstraintLayout.LayoutParams(0, 0);
            layoutParams2.topToBottom = R.id.k55;
            layoutParams2.startToStart = 0;
            layoutParams2.endToEnd = 0;
            layoutParams2.bottomToBottom = 0;
            LJJIIJZLJL(contactPickerListContainerBlock, layoutParams2, true);
            BuildersKt__Builders_commonKt.launch$default(this, null, null, new AnonymousClass4(c375640EhL, contactPickerSearchBoxBlock, null), 3, null);
        } else if (interfaceC390660FDh instanceof C0FDP) {
            ContactPickerFilterBlock contactPickerFilterBlock = new ContactPickerFilterBlock(((C0FDP) interfaceC390660FDh).LIZIZ, this.v.LIZLLL);
            contactPickerFilterBlock.f = R.id.k52;
            ConstraintLayout.LayoutParams layoutParams3 = new ConstraintLayout.LayoutParams(0, -2);
            layoutParams3.topToBottom = R.id.k55;
            layoutParams3.startToStart = 0;
            layoutParams3.endToEnd = 0;
            LJJIIJZLJL(contactPickerFilterBlock, layoutParams3, true);
            Block contactPickerListContainerBlock2 = new ContactPickerListContainerBlock(((C0FDP) this.u).LIZIZ, contactPickerFilterBlock, 0.0f, this.w);
            ConstraintLayout.LayoutParams layoutParams4 = new ConstraintLayout.LayoutParams(0, 0);
            layoutParams4.topToBottom = R.id.k52;
            layoutParams4.startToStart = 0;
            layoutParams4.endToEnd = 0;
            layoutParams4.bottomToBottom = 0;
            LJJIIJZLJL(contactPickerListContainerBlock2, layoutParams4, true);
            BuildersKt__Builders_commonKt.launch$default(this, null, null, new AnonymousClass8(contactPickerFilterBlock, contactPickerSearchBoxBlock, null), 3, null);
            BuildersKt__Builders_commonKt.launch$default(this, null, null, new AnonymousClass9(contactPickerSearchBoxBlock, this, null), 3, null);
        } else {
            throw new NoWhenBranchMatchedException();
        }
        C375960Ehr c375960Ehr = this.v.LIZJ;
        Block contactPickerSearchResultBlock = new ContactPickerSearchResultBlock(contactPickerSearchBoxBlock, c375960Ehr.LIZIZ, c375960Ehr.LIZJ);
        ConstraintLayout.LayoutParams layoutParams5 = new ConstraintLayout.LayoutParams(0, 0);
        layoutParams5.topToBottom = R.id.k55;
        layoutParams5.startToStart = 0;
        layoutParams5.endToEnd = 0;
        layoutParams5.bottomToBottom = 0;
        LJJIIJZLJL(contactPickerSearchResultBlock, layoutParams5, true);
        InterfaceC390660FDh interfaceC390660FDh2 = this.u;
        if (interfaceC390660FDh2 instanceof C383870Euc) {
            interfaceC390660FDh2.getClass();
        } else {
            if (interfaceC390660FDh2 instanceof C0FDP) {
                CollectionsKt___CollectionsKt.first((List) ((C0FDP) interfaceC390660FDh2).LIZIZ).getClass();
                return;
            }
            throw new NoWhenBranchMatchedException();
        }
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.im.contactpicker.ContactPickerPageBlock$onCreate$4", f = "ContactPickerPageBlock.kt", i = {}, l = {81}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.im.contactpicker.ContactPickerPageBlock$onCreate$4, reason: invalid class name */
    public static final class AnonymousClass4 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ C375640EhL $filterBlockApi;
        public final /* synthetic */ ContactPickerSearchBoxBlock $searchBlock;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass4(C375640EhL c375640EhL, ContactPickerSearchBoxBlock contactPickerSearchBoxBlock, Continuation<? super AnonymousClass4> continuation) {
            super(2, continuation);
            this.$filterBlockApi = c375640EhL;
            this.$searchBlock = contactPickerSearchBoxBlock;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass4(this.$filterBlockApi, this.$searchBlock, continuation);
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
                MutableStateFlow mutableStateFlow = this.$filterBlockApi.a;
                final ContactPickerSearchBoxBlock contactPickerSearchBoxBlock = this.$searchBlock;
                FlowCollector flowCollector = new FlowCollector() { // from class: X.0Egt
                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public final Object emit(Object obj2, Continuation continuation) {
                        C383870Euc c383870Euc = (C383870Euc) obj2;
                        if (c383870Euc == null) {
                            return Unit.INSTANCE;
                        }
                        contactPickerSearchBoxBlock.LJJIIJZLJL(c383870Euc.LIZJ);
                        return Unit.INSTANCE;
                    }
                };
                this.label = 1;
                if (mutableStateFlow.collect(flowCollector, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            throw new KotlinNothingValueException();
        }
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.im.contactpicker.ContactPickerPageBlock$onCreate$8", f = "ContactPickerPageBlock.kt", i = {}, l = {114}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.im.contactpicker.ContactPickerPageBlock$onCreate$8, reason: invalid class name */
    public static final class AnonymousClass8 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ ContactPickerFilterBlock $filterBlock;
        public final /* synthetic */ ContactPickerSearchBoxBlock $searchBlock;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass8(ContactPickerFilterBlock contactPickerFilterBlock, ContactPickerSearchBoxBlock contactPickerSearchBoxBlock, Continuation<? super AnonymousClass8> continuation) {
            super(2, continuation);
            this.$filterBlock = contactPickerFilterBlock;
            this.$searchBlock = contactPickerSearchBoxBlock;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass8(this.$filterBlock, this.$searchBlock, continuation);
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
                MutableStateFlow<C383870Euc> mutableStateFlow = this.$filterBlock.u;
                final ContactPickerSearchBoxBlock contactPickerSearchBoxBlock = this.$searchBlock;
                FlowCollector<? super C383870Euc> flowCollector = new FlowCollector() { // from class: X.0Egu
                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public final Object emit(Object obj2, Continuation continuation) {
                        C383870Euc c383870Euc = (C383870Euc) obj2;
                        if (c383870Euc == null) {
                            return Unit.INSTANCE;
                        }
                        contactPickerSearchBoxBlock.LJJIIJZLJL(c383870Euc.LIZJ);
                        return Unit.INSTANCE;
                    }
                };
                this.label = 1;
                if (mutableStateFlow.collect(flowCollector, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            throw new KotlinNothingValueException();
        }
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.im.contactpicker.ContactPickerPageBlock$onCreate$9", f = "ContactPickerPageBlock.kt", i = {}, l = {BuildConfig.VERSION_CODE}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.im.contactpicker.ContactPickerPageBlock$onCreate$9, reason: invalid class name */
    public static final class AnonymousClass9 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ ContactPickerSearchBoxBlock $searchBlock;
        public int label;
        public final /* synthetic */ ContactPickerPageBlock this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass9(ContactPickerSearchBoxBlock contactPickerSearchBoxBlock, ContactPickerPageBlock contactPickerPageBlock, Continuation<? super AnonymousClass9> continuation) {
            super(2, continuation);
            this.$searchBlock = contactPickerSearchBoxBlock;
            this.this$0 = contactPickerPageBlock;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass9(this.$searchBlock, this.this$0, continuation);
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
                final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
                booleanRef.element = true;
                MutableStateFlow<InterfaceC375350Egs> mutableStateFlow = this.$searchBlock.f10570t;
                final ContactPickerPageBlock contactPickerPageBlock = this.this$0;
                FlowCollector<? super InterfaceC375350Egs> flowCollector = new FlowCollector() { // from class: X.0EhK
                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public final Object emit(Object obj2, Continuation continuation) {
                        if (Intrinsics.areEqual(obj2, C375340Egr.LIZ)) {
                            Ref.BooleanRef booleanRef2 = booleanRef;
                            if (booleanRef2.element) {
                                booleanRef2.element = false;
                            } else {
                                contactPickerPageBlock.LJJJ();
                            }
                        }
                        return Unit.INSTANCE;
                    }
                };
                this.label = 1;
                if (mutableStateFlow.collect(flowCollector, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            throw new KotlinNothingValueException();
        }
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chatprofile.block.core.Block
    public final View LJIIZILJ(Context context, ViewGroup.MarginLayoutParams layoutConfig) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(layoutConfig, "layoutConfig");
        return new ConstraintLayout(context);
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [X.0FDQ] */
    public ContactPickerPageBlock(InterfaceC390660FDh page, C0FEJ params) {
        Intrinsics.checkNotNullParameter(page, "page");
        Intrinsics.checkNotNullParameter(params, "params");
        this.u = page;
        this.v = params;
        this.w = new C0FDR() { // from class: X.0FDQ
            @Override // X.C0FDR
            public final void onLoading() {
                this.LIZ.getClass();
            }

            @Override // X.C0FDR
            public final void onSuccess() {
                this.LIZ.getClass();
                this.LIZ.LJJJ();
            }

            @Override // X.C0FDR
            public final void LIZ(Function0<Unit> retry) {
                Intrinsics.checkNotNullParameter(retry, "retry");
                this.LIZ.getClass();
            }
        };
    }
}
