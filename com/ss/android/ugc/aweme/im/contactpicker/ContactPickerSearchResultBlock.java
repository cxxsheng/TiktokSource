package com.ss.android.ugc.aweme.im.contactpicker;

import X.AbstractC1832320xfn;
import X.C375970Ehs;
import X.InterfaceC375670EhO;
import Y.ASListenerS3S0000000_8;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.common.adapter.BaseAdapter;
import com.ss.android.ugc.aweme.im.contactpicker.ContactPickerAdapter;
import kotlin.KotlinNothingValueException;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS839S0100000_8;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.MutableStateFlow;

/* loaded from: classes54.dex */
public final class ContactPickerSearchResultBlock extends AbstractC1832320xfn<ContactPickerSearchResultBlock> {
    public final InterfaceC375670EhO s;

    /* renamed from: t, reason: collision with root package name */
    public final C375970Ehs f10571t;
    public final boolean u;
    public RecyclerView v;
    public View w;
    public final Lazy x;

    @Override // X.AbstractC1832320xfn, com.ss.android.ugc.aweme.im.sdk.chatprofile.block.core.Block, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // X.AbstractC1832320xfn, com.ss.android.ugc.aweme.im.sdk.chatprofile.block.core.Block
    public final void onCreate() {
        super.onCreate();
        LJIILJJIL().setVisibility(8);
        BuildersKt__Builders_commonKt.launch$default(this, null, null, new AnonymousClass1(null), 3, null);
    }

    @Override // X.AbstractC1832320xfn, com.ss.android.ugc.aweme.im.sdk.chatprofile.block.core.Block
    public final void onDestroy() {
        super.onDestroy();
        ContactPickerAdapter contactPickerAdapter = (ContactPickerAdapter) this.x.getValue();
        contactPickerAdapter.x.LIZIZ.release();
        CoroutineScopeKt.cancel$default(contactPickerAdapter.z, null, 1, null);
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.im.contactpicker.ContactPickerSearchResultBlock$onCreate$1", f = "ContactPickerSearchResultBlock.kt", i = {}, l = {50}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.im.contactpicker.ContactPickerSearchResultBlock$onCreate$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public int label;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ContactPickerSearchResultBlock.this.new AnonymousClass1(continuation);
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
                MutableStateFlow mutableStateFlowLIZIZ = ContactPickerSearchResultBlock.this.s.LIZIZ();
                final ContactPickerSearchResultBlock contactPickerSearchResultBlock = ContactPickerSearchResultBlock.this;
                FlowCollector flowCollector = new FlowCollector() { // from class: X.0EhN
                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public final Object emit(Object obj2, Continuation continuation) {
                        InterfaceC375350Egs interfaceC375350Egs = (InterfaceC375350Egs) obj2;
                        if (interfaceC375350Egs instanceof C375340Egr) {
                            contactPickerSearchResultBlock.LJIILJJIL().setVisibility(8);
                        } else {
                            View view = null;
                            if (interfaceC375350Egs instanceof C375330Egq) {
                                contactPickerSearchResultBlock.LJIILJJIL().setVisibility(0);
                                RecyclerView recyclerView = contactPickerSearchResultBlock.v;
                                if (recyclerView == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("searchResultView");
                                    recyclerView = null;
                                }
                                recyclerView.setVisibility(0);
                                C375330Egq c375330Egq = (C375330Egq) interfaceC375350Egs;
                                ((ContactPickerAdapter) contactPickerSearchResultBlock.x.getValue()).C = c375330Egq.LIZ;
                                ((BaseAdapter) contactPickerSearchResultBlock.x.getValue()).setData(c375330Egq.LIZIZ);
                                RecyclerView recyclerView2 = contactPickerSearchResultBlock.v;
                                if (recyclerView2 == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("searchResultView");
                                    recyclerView2 = null;
                                }
                                recyclerView2.scrollToPosition(0);
                                View view2 = contactPickerSearchResultBlock.w;
                                if (view2 == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("noResultView");
                                } else {
                                    view = view2;
                                }
                                view.setVisibility(8);
                            } else if (interfaceC375350Egs instanceof C375320Egp) {
                                contactPickerSearchResultBlock.LJIILJJIL().setVisibility(0);
                                RecyclerView recyclerView3 = contactPickerSearchResultBlock.v;
                                if (recyclerView3 == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("searchResultView");
                                    recyclerView3 = null;
                                }
                                recyclerView3.setVisibility(8);
                                View view3 = contactPickerSearchResultBlock.w;
                                if (view3 == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("noResultView");
                                } else {
                                    view = view3;
                                }
                                view.setVisibility(0);
                            } else {
                                throw new NoWhenBranchMatchedException();
                            }
                        }
                        return Unit.INSTANCE;
                    }
                };
                this.label = 1;
                if (mutableStateFlowLIZIZ.collect(flowCollector, this) == coroutine_suspended) {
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
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d1748, (ViewGroup) null);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.tc9);
        RecyclerView recyclerView = (RecyclerView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        recyclerView.setLayoutManager(new LinearLayoutManager(context, 1, false));
        recyclerView.setAdapter((RecyclerView.Adapter) this.x.getValue());
        recyclerView.setItemAnimator(null);
        recyclerView.addOnScrollListener(new ASListenerS3S0000000_8(1));
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "apply(...)");
        this.v = recyclerView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.f83);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.w = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        Intrinsics.checkNotNull(viewInflate);
        return viewInflate;
    }

    public ContactPickerSearchResultBlock(ContactPickerSearchBoxBlock searchBlockApi, C375970Ehs listConfig, boolean z) {
        Intrinsics.checkNotNullParameter(searchBlockApi, "searchBlockApi");
        Intrinsics.checkNotNullParameter(listConfig, "listConfig");
        this.s = searchBlockApi;
        this.f10571t = listConfig;
        this.u = z;
        this.x = LazyKt__LazyJVMKt.lazy(new ALambdaS839S0100000_8(this, 172));
    }
}
