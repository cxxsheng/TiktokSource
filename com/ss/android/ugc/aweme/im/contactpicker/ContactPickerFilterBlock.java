package com.ss.android.ugc.aweme.im.contactpicker;

import X.AbstractC1832320xfn;
import X.C05VL;
import X.C375930Eho;
import X.C383870Euc;
import X.C817760Vvn;
import X.InterfaceC375650EhM;
import X.InterfaceC375920Ehn;
import X.InterfaceC390600FDb;
import Y.AObjectS299S0100000_8;
import android.content.Context;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.common.utility.UIUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import java.util.List;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* loaded from: classes54.dex */
public final class ContactPickerFilterBlock extends AbstractC1832320xfn<ContactPickerFilterBlock> implements InterfaceC390600FDb, InterfaceC375650EhM {
    public final List<C383870Euc> s;

    /* renamed from: t, reason: collision with root package name */
    public final C375930Eho f10568t;
    public final MutableStateFlow<C383870Euc> u;
    public final AObjectS299S0100000_8 v;

    @Override // X.AbstractC1832320xfn, com.ss.android.ugc.aweme.im.sdk.chatprofile.block.core.Block, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // X.InterfaceC375650EhM
    public final MutableStateFlow LIZ() {
        return this.u;
    }

    @Override // X.InterfaceC390600FDb
    public final Pair<Class<?>, Object> LJIIIZ() {
        return TuplesKt.to(InterfaceC375650EhM.class, this);
    }

    @Override // X.AbstractC1832320xfn, com.ss.android.ugc.aweme.im.sdk.chatprofile.block.core.Block
    public final void onCreate() {
        super.onCreate();
        BuildersKt__Builders_commonKt.launch$default(this, null, null, new AnonymousClass1(null), 3, null);
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.im.contactpicker.ContactPickerFilterBlock$onCreate$1", f = "ContactPickerFilterBlock.kt", i = {}, l = {GsonReflectExperiment.GSON_LAUNCH_TYPE_ALL}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.im.contactpicker.ContactPickerFilterBlock$onCreate$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public int label;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ContactPickerFilterBlock.this.new AnonymousClass1(continuation);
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
                ContactPickerFilterBlock contactPickerFilterBlock = ContactPickerFilterBlock.this;
                FlowCollector flowCollector = contactPickerFilterBlock.u;
                Object objFirst = CollectionsKt___CollectionsKt.first((List<? extends Object>) contactPickerFilterBlock.s);
                this.label = 1;
                if (flowCollector.emit(objFirst, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            ContactPickerFilterBlock contactPickerFilterBlock2 = ContactPickerFilterBlock.this;
            InterfaceC375920Ehn interfaceC375920Ehn = contactPickerFilterBlock2.f10568t.LIZIZ;
            if (interfaceC375920Ehn != null) {
                interfaceC375920Ehn.LIZ((C383870Euc) CollectionsKt___CollectionsKt.first((List) contactPickerFilterBlock2.s), false);
            }
            return Unit.INSTANCE;
        }
    }

    public ContactPickerFilterBlock(List<C383870Euc> subPages, C375930Eho filterConfig) {
        Intrinsics.checkNotNullParameter(subPages, "subPages");
        Intrinsics.checkNotNullParameter(filterConfig, "filterConfig");
        this.s = subPages;
        this.f10568t = filterConfig;
        this.u = StateFlowKt.MutableStateFlow(null);
        this.v = new AObjectS299S0100000_8(this, 24);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chatprofile.block.core.Block
    public final View LJIIZILJ(final Context context, ViewGroup.MarginLayoutParams layoutConfig) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(layoutConfig, "layoutConfig");
        RecyclerView recyclerView = new RecyclerView(context);
        recyclerView.setPadding(0, (int) UIUtils.dip2Px(context, 12.0f), 0, (int) UIUtils.dip2Px(context, 8.0f));
        recyclerView.setBackgroundColor(C817760Vvn.LIZIZ(R.color.__res_0x7f060004));
        recyclerView.setAdapter(new C05VL(this.s, this.v));
        recyclerView.setLayoutManager(new LinearLayoutManager(context, 0, false));
        recyclerView.setItemAnimator(null);
        recyclerView.addItemDecoration(new RecyclerView.ItemDecoration(context) { // from class: X.05VQ
            public final int a;
            public final int b;

            {
                Intrinsics.checkNotNullParameter(context, "context");
                this.a = (int) UIUtils.dip2Px(context, 16.0f);
                this.b = (int) UIUtils.dip2Px(context, 8.0f);
            }

            @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
            public final void getItemOffsets(Rect outRect, View view, RecyclerView parent, RecyclerView.State state) {
                int itemCount;
                Intrinsics.checkNotNullParameter(outRect, "outRect");
                Intrinsics.checkNotNullParameter(view, "view");
                Intrinsics.checkNotNullParameter(parent, "parent");
                Intrinsics.checkNotNullParameter(state, "state");
                int childAdapterPosition = parent.getChildAdapterPosition(view);
                RecyclerView.Adapter adapter = parent.getAdapter();
                if (adapter != null) {
                    itemCount = adapter.getItemCount();
                } else {
                    itemCount = 0;
                }
                if (childAdapterPosition == 0) {
                    outRect.left = this.a;
                    outRect.right = 0;
                } else if (childAdapterPosition == itemCount - 1) {
                    outRect.left = this.b;
                    outRect.right = this.a;
                } else {
                    outRect.left = this.b;
                    outRect.right = 0;
                }
            }
        });
        return recyclerView;
    }
}
