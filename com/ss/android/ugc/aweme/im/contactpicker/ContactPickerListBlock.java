package com.ss.android.ugc.aweme.im.contactpicker;

import X.AbstractC1832320xfn;
import X.C041R;
import X.C0FDR;
import X.C0FDV;
import X.C0FDZ;
import X.C375970Ehs;
import X.C383870Euc;
import X.InterfaceC1512505pI;
import Y.ACListenerS42S0100000_4;
import Y.ASListenerS3S0000000_8;
import android.content.Context;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.dmt.ui.widget.ButtonStyle;
import com.bytedance.ies.dmt.ui.widget.DmtDefaultStatus;
import com.bytedance.ies.dmt.ui.widget.DmtDefaultView;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.contactpicker.ContactPickerListBlock;
import com.ss.android.ugc.aweme.im.contactpicker.ContactPickerListViewModel;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import kotlin.KotlinNothingValueException;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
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
public final class ContactPickerListBlock extends AbstractC1832320xfn<ContactPickerListBlock> {
    public final C383870Euc s;

    /* renamed from: t, reason: collision with root package name */
    public final C375970Ehs f10569t;
    public final float u;
    public final C0FDR v;
    public final boolean w;
    public DmtStatusView x;
    public ContactPickerListViewModel y;
    public final Lazy z;

    @Override // X.AbstractC1832320xfn, com.ss.android.ugc.aweme.im.sdk.chatprofile.block.core.Block, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    public final ContactPickerAdapter LJJIIJZLJL() {
        return (ContactPickerAdapter) this.z.getValue();
    }

    @Override // X.AbstractC1832320xfn, com.ss.android.ugc.aweme.im.sdk.chatprofile.block.core.Block
    public final void onCreate() {
        super.onCreate();
        this.y = new ContactPickerListViewModel(this.s, this.f10569t);
        LJJIIJZLJL().o = new InterfaceC1512505pI() { // from class: X.0EtJ
            @Override // X.InterfaceC1512505pI
            public final void loadMore() {
                IMModuleTag iMModuleTag = IMModuleTag.CONTACT_PICKER;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("ContactPickerListBlock, loadMore, hasMore: ");
                ContactPickerListViewModel contactPickerListViewModel = this.a.y;
                if (contactPickerListViewModel == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                    contactPickerListViewModel = null;
                }
                sb.append(contactPickerListViewModel.hasMore());
                sb.append(", isLoading: ");
                ContactPickerListViewModel contactPickerListViewModel2 = this.a.y;
                if (contactPickerListViewModel2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                    contactPickerListViewModel2 = null;
                }
                sb.append(contactPickerListViewModel2.isLoading());
                IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
                ContactPickerListViewModel contactPickerListViewModel3 = this.a.y;
                if (contactPickerListViewModel3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                    contactPickerListViewModel3 = null;
                }
                if (!contactPickerListViewModel3.hasMore()) {
                    return;
                }
                ContactPickerListViewModel contactPickerListViewModel4 = this.a.y;
                if (contactPickerListViewModel4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                    contactPickerListViewModel4 = null;
                }
                if (contactPickerListViewModel4.isLoading()) {
                    return;
                }
                ContactPickerListViewModel contactPickerListViewModel5 = this.a.y;
                if (contactPickerListViewModel5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                    contactPickerListViewModel5 = null;
                }
                contactPickerListViewModel5.getClass();
                IMLog2.LJIIJ(iMModuleTag, "ContactPickerListViewModel, loadMore", null);
                contactPickerListViewModel5.c.loadMore();
                this.a.LJJIIJZLJL().showLoadMoreLoading();
            }
        };
        BuildersKt__Builders_commonKt.launch$default(this, null, null, new AnonymousClass2(null), 3, null);
        C0FDR c0fdr = this.v;
        if (c0fdr != null) {
            c0fdr.onLoading();
        }
        DmtStatusView dmtStatusView = this.x;
        if (dmtStatusView != null) {
            dmtStatusView.showLoading();
        }
        BuildersKt__Builders_commonKt.launch$default(this, null, null, new AnonymousClass3(null), 3, null);
    }

    @Override // X.AbstractC1832320xfn, com.ss.android.ugc.aweme.im.sdk.chatprofile.block.core.Block
    public final void onDestroy() {
        super.onDestroy();
        ContactPickerListViewModel contactPickerListViewModel = this.y;
        if (contactPickerListViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            contactPickerListViewModel = null;
        }
        contactPickerListViewModel.c.onDestroy();
        CoroutineScopeKt.cancel$default(contactPickerListViewModel, null, 1, null);
        ContactPickerAdapter contactPickerAdapterLJJIIJZLJL = LJJIIJZLJL();
        contactPickerAdapterLJJIIJZLJL.x.LIZIZ.release();
        CoroutineScopeKt.cancel$default(contactPickerAdapterLJJIIJZLJL.z, null, 1, null);
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.im.contactpicker.ContactPickerListBlock$onCreate$2", f = "ContactPickerListBlock.kt", i = {}, l = {105}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.im.contactpicker.ContactPickerListBlock$onCreate$2, reason: invalid class name */
    /* loaded from: classes45.dex */
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public int label;

        public AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ContactPickerListBlock.this.new AnonymousClass2(continuation);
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
                ContactPickerListViewModel contactPickerListViewModel = ContactPickerListBlock.this.y;
                if (contactPickerListViewModel == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                    contactPickerListViewModel = null;
                }
                MutableStateFlow<C0FDV> mutableStateFlow = contactPickerListViewModel.d;
                final ContactPickerListBlock contactPickerListBlock = ContactPickerListBlock.this;
                FlowCollector<? super C0FDV> flowCollector = new FlowCollector() { // from class: X.0FDS
                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public final Object emit(Object obj2, Continuation continuation) {
                        C0FDV c0fdv = (C0FDV) obj2;
                        if (c0fdv == null) {
                            return Unit.INSTANCE;
                        }
                        if (c0fdv instanceof C0FDT) {
                            C0FDT c0fdt = (C0FDT) c0fdv;
                            if (c0fdt.LIZJ) {
                                contactPickerListBlock.LJJIIJZLJL().LLLLZI(c0fdt.LIZ);
                                if (!c0fdt.LIZIZ.isEmpty() && c0fdt.LIZLLL) {
                                    contactPickerListBlock.LJJIIJZLJL().resetLoadMoreState();
                                } else {
                                    contactPickerListBlock.LJJIIJZLJL().resetShowFooter(false);
                                }
                            } else if (c0fdt.LIZ.isEmpty()) {
                                C0FDR c0fdr = contactPickerListBlock.v;
                                if (c0fdr != null) {
                                    c0fdr.onSuccess();
                                }
                                DmtStatusView dmtStatusView = contactPickerListBlock.x;
                                if (dmtStatusView != null) {
                                    dmtStatusView.setVisibility(0);
                                }
                                DmtStatusView dmtStatusView2 = contactPickerListBlock.x;
                                if (dmtStatusView2 != null) {
                                    dmtStatusView2.showEmpty();
                                }
                            } else {
                                C0FDR c0fdr2 = contactPickerListBlock.v;
                                if (c0fdr2 != null) {
                                    c0fdr2.onSuccess();
                                }
                                contactPickerListBlock.LJJIIJZLJL().LLLLZ(c0fdt.LIZ);
                                DmtStatusView dmtStatusView3 = contactPickerListBlock.x;
                                if (dmtStatusView3 != null) {
                                    dmtStatusView3.setVisibility(8);
                                }
                                if (!c0fdt.LIZLLL) {
                                    contactPickerListBlock.LJJIIJZLJL().resetShowFooter(false);
                                }
                            }
                        } else if (c0fdv instanceof C0FDU) {
                            if (((C0FDU) c0fdv).LIZIZ) {
                                contactPickerListBlock.LJJIIJZLJL().LLLLLLZZ();
                            } else {
                                ContactPickerListBlock contactPickerListBlock2 = contactPickerListBlock;
                                C0FDR c0fdr3 = contactPickerListBlock2.v;
                                if (c0fdr3 != null) {
                                    c0fdr3.LIZ(new ALambdaS839S0100000_8(contactPickerListBlock2, 169));
                                }
                                DmtStatusView dmtStatusView4 = contactPickerListBlock.x;
                                if (dmtStatusView4 != null) {
                                    dmtStatusView4.setVisibility(0);
                                }
                                DmtStatusView dmtStatusView5 = contactPickerListBlock.x;
                                if (dmtStatusView5 != null) {
                                    dmtStatusView5.showError();
                                }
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

    @DebugMetadata(c = "com.ss.android.ugc.aweme.im.contactpicker.ContactPickerListBlock$onCreate$3", f = "ContactPickerListBlock.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.im.contactpicker.ContactPickerListBlock$onCreate$3, reason: invalid class name */
    /* loaded from: classes45.dex */
    public static final class AnonymousClass3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public int label;

        public AnonymousClass3(Continuation<? super AnonymousClass3> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ContactPickerListBlock.this.new AnonymousClass3(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                ContactPickerListViewModel contactPickerListViewModel = ContactPickerListBlock.this.y;
                if (contactPickerListViewModel == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                    contactPickerListViewModel = null;
                }
                contactPickerListViewModel.ni0();
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chatprofile.block.core.Block
    public final View LJIIZILJ(final Context context, ViewGroup.MarginLayoutParams layoutConfig) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(layoutConfig, "layoutConfig");
        FrameLayout frameLayout = new FrameLayout(context);
        RecyclerView recyclerView = new RecyclerView(context);
        recyclerView.setLayoutManager(new LinearLayoutManager(context, 1, false));
        recyclerView.setAdapter(LJJIIJZLJL());
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(recyclerView, new FrameLayout.LayoutParams(-1, -1));
        recyclerView.setItemAnimator(null);
        final float f = this.u;
        recyclerView.addItemDecoration(new RecyclerView.ItemDecoration(f, context) { // from class: X.08jv
            public final int a;

            {
                Intrinsics.checkNotNullParameter(context, "context");
                this.a = (int) UIUtils.dip2Px(context, f);
            }

            @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
            public final void getItemOffsets(Rect outRect, View view, RecyclerView parent, RecyclerView.State state) {
                Intrinsics.checkNotNullParameter(outRect, "outRect");
                Intrinsics.checkNotNullParameter(view, "view");
                Intrinsics.checkNotNullParameter(parent, "parent");
                Intrinsics.checkNotNullParameter(state, "state");
                if (parent.getChildAdapterPosition(view) == 0) {
                    outRect.top = this.a;
                }
            }
        });
        recyclerView.addOnScrollListener(new ASListenerS3S0000000_8(0));
        frameLayout.addView(recyclerView);
        if (this.w) {
            C041R c041r = new C041R(context, this.s.LIZLLL);
            DmtDefaultView dmtDefaultView = new DmtDefaultView(context, null);
            DmtDefaultStatus.Builder builder = new DmtDefaultStatus.Builder(context);
            builder.title(R.string.__res_0x7f113da2);
            builder.desc(R.string.__res_0x7f113da1);
            builder.LIZLLL(R.drawable.__res_0x7f08348a);
            builder.LJ(C0FDZ.LIZ(80), C0FDZ.LIZ(80));
            builder.button(ButtonStyle.BORDER, R.string.__res_0x7f114869, new ACListenerS42S0100000_4(this, 343));
            dmtDefaultView.setStatus(builder.build());
            DmtStatusView.Builder builderCreateDefaultBuilder = DmtStatusView.Builder.createDefaultBuilder(context);
            builderCreateDefaultBuilder.useDefaultLoadingView();
            builderCreateDefaultBuilder.setEmptyView(c041r);
            builderCreateDefaultBuilder.setErrorView(dmtDefaultView);
            DmtStatusView dmtStatusView = new DmtStatusView(context);
            dmtStatusView.setBuilder(builderCreateDefaultBuilder);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(dmtStatusView, new FrameLayout.LayoutParams(-1, -1));
            this.x = dmtStatusView;
            frameLayout.addView(dmtStatusView);
        }
        return frameLayout;
    }

    public ContactPickerListBlock(C383870Euc page, C375970Ehs listConfig, float f, C0FDR c0fdr, boolean z) {
        Intrinsics.checkNotNullParameter(page, "page");
        Intrinsics.checkNotNullParameter(listConfig, "listConfig");
        this.s = page;
        this.f10569t = listConfig;
        this.u = f;
        this.v = c0fdr;
        this.w = z;
        this.z = LazyKt__LazyJVMKt.lazy(new ALambdaS839S0100000_8(this, 168));
    }
}
