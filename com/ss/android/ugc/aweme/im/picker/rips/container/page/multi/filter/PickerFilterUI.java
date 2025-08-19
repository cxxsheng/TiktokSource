package com.ss.android.ugc.aweme.im.picker.rips.container.page.multi.filter;

import X.AbstractC1123630fEk;
import X.C05VN;
import X.C1123620fEj;
import X.C1708080uRP;
import X.C1841180xu5;
import X.C572400MQh;
import X.C817760Vvn;
import X.InterfaceC1101400eet;
import X.InterfaceC1728110uxi;
import X.InterfaceC1841320xuJ;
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
import com.ss.android.ugc.aweme.im.contactpicker.utils.CommonExtKt;
import com.ss.android.ugc.aweme.im.picker.rips.search.result.PickerSearchListApi;
import com.ss.android.ugc.aweme.im.picker.rips.service.PickerPageServiceLogic;
import com.ss.android.ugc.aweme.rips.DisplayTiming;
import com.ss.android.ugc.aweme.rips.NothingLogic;
import com.ss.android.ugc.aweme.rips.RipsUI;
import com.ss.android.ugc.aweme.rips.TaskPriority;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS909S0100000_25;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* loaded from: classes31.dex */
public final class PickerFilterUI extends RipsUI<NothingLogic, C1708080uRP> implements PickerFilterApi {
    public static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    public final MutableStateFlow<C572400MQh> curTabPage;
    public final InterfaceC1101400eet filterCallback;
    public final C1123620fEj multiPage;
    public final ReadOnlyProperty pageLogic$delegate;
    public final ReadOnlyProperty searchUiApi$delegate;

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public int layoutResource() {
        return -1;
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.ss.android.ugc.aweme.im.picker.rips.container.page.multi.filter.PickerFilterApi
    public Flow<C572400MQh> curTabPage() {
        return FlowKt.filterNotNull(this.curTabPage);
    }

    private final PickerPageServiceLogic getPageLogic() {
        return (PickerPageServiceLogic) this.pageLogic$delegate.getValue(this, $$delegatedProperties[0]);
    }

    private final PickerSearchListApi getSearchUiApi() {
        return (PickerSearchListApi) this.searchUiApi$delegate.getValue(this, $$delegatedProperties[1]);
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public C1708080uRP initialState() {
        return new C1708080uRP();
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(PickerFilterUI.class, "pageLogic", "getPageLogic()Lcom/ss/android/ugc/aweme/im/picker/rips/service/PickerPageServiceLogic;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(PickerFilterUI.class, "searchUiApi", "getSearchUiApi()Lcom/ss/android/ugc/aweme/im/picker/rips/search/result/PickerSearchListApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        $$delegatedProperties = new KProperty[]{propertyReference1Impl, propertyReference1Impl2};
    }

    private final void initObserver() {
        CommonExtKt.LIZ(getPageLogic().e, getLifecycleOwner(), new AnonymousClass1(null));
        CommonExtKt.LIZ(getSearchUiApi().isListShow(), getLifecycleOwner(), new AnonymousClass2(null));
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public View onCreateView(ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        return new RecyclerView(parent.getContext());
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.im.picker.rips.container.page.multi.filter.PickerFilterUI$initObserver$2", f = "PickerFilterUI.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.im.picker.rips.container.page.multi.filter.PickerFilterUI$initObserver$2, reason: invalid class name */
    /* loaded from: classes19.dex */
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<Boolean, Continuation<? super Unit>, Object> {
        public /* synthetic */ boolean Z$0;
        public int label;

        public AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass2 anonymousClass2 = PickerFilterUI.this.new AnonymousClass2(continuation);
            anonymousClass2.Z$0 = ((Boolean) obj).booleanValue();
            return anonymousClass2;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Boolean bool, Continuation<? super Unit> continuation) {
            return invoke(bool.booleanValue(), continuation);
        }

        public final Object invoke(boolean z, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(Boolean.valueOf(z), continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                if (!this.Z$0) {
                    PickerFilterUI pickerFilterUI = PickerFilterUI.this;
                    List<C572400MQh> list = pickerFilterUI.multiPage.LIZJ;
                    if (list != null) {
                        for (C572400MQh c572400MQh : list) {
                            InterfaceC1101400eet interfaceC1101400eet = pickerFilterUI.filterCallback;
                            if (interfaceC1101400eet != null) {
                                interfaceC1101400eet.LIZIZ(c572400MQh);
                            }
                        }
                    }
                }
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public void onViewCreated(View myView) {
        Intrinsics.checkNotNullParameter(myView, "myView");
        RecyclerView recyclerView = (RecyclerView) myView;
        super.onViewCreated(myView);
        recyclerView.setItemAnimator(null);
        recyclerView.setNestedScrollingEnabled(false);
        recyclerView.setPadding(0, (int) UIUtils.dip2Px(recyclerView.getContext(), 12.0f), 0, (int) UIUtils.dip2Px(recyclerView.getContext(), 8.0f));
        recyclerView.setBackgroundColor(C817760Vvn.LIZIZ(R.color.__res_0x7f060004));
        recyclerView.setLayoutManager(new LinearLayoutManager(recyclerView.getContext(), 0, false));
        final Context context = recyclerView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        recyclerView.addItemDecoration(new RecyclerView.ItemDecoration(context) { // from class: X.05VP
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
        List<C572400MQh> list = this.multiPage.LIZJ;
        if (list != null) {
            recyclerView.setAdapter(new C05VN(list, new ALambdaS909S0100000_25(this, NitaOptAB.OPEN_ALL)));
            initObserver();
        }
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.im.picker.rips.container.page.multi.filter.PickerFilterUI$initObserver$1", f = "PickerFilterUI.kt", i = {0}, l = {106}, m = "invokeSuspend", n = {"firstPage"}, s = {"L$1"})
    /* renamed from: com.ss.android.ugc.aweme.im.picker.rips.container.page.multi.filter.PickerFilterUI$initObserver$1, reason: invalid class name */
    /* loaded from: classes19.dex */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<AbstractC1123630fEk, Continuation<? super Unit>, Object> {
        public /* synthetic */ Object L$0;
        public Object L$1;
        public int label;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass1 anonymousClass1 = PickerFilterUI.this.new AnonymousClass1(continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(AbstractC1123630fEk abstractC1123630fEk, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(abstractC1123630fEk, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Removed duplicated region for block: B:11:0x0026  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r9) {
            /*
                r8 = this;
                java.lang.Object r5 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r0 = r8.label
                r4 = 0
                r6 = 1
                if (r0 == 0) goto L3e
                if (r0 != r6) goto La0
                java.lang.Object r3 = r8.L$1
                X.0MQh r3 = (X.C572400MQh) r3
                java.lang.Object r7 = r8.L$0
                com.ss.android.ugc.aweme.im.picker.rips.container.page.multi.filter.PickerFilterUI r7 = (com.ss.android.ugc.aweme.im.picker.rips.container.page.multi.filter.PickerFilterUI) r7
                kotlin.ResultKt.throwOnFailure(r9)
            L17:
                X.0eet r0 = r7.filterCallback
                if (r0 == 0) goto L1e
                r0.LIZ(r3, r4)
            L1e:
                com.ss.android.ugc.aweme.im.picker.rips.container.page.multi.filter.PickerFilterUI r3 = com.ss.android.ugc.aweme.im.picker.rips.container.page.multi.filter.PickerFilterUI.this
                X.0fEj r0 = r3.multiPage
                java.util.List<X.0MQh> r0 = r0.LIZJ
                if (r0 == 0) goto L9d
                java.util.Iterator r2 = r0.iterator()
            L2a:
                boolean r0 = r2.hasNext()
                if (r0 == 0) goto L9d
                java.lang.Object r1 = r2.next()
                X.0MQh r1 = (X.C572400MQh) r1
                X.0eet r0 = r3.filterCallback
                if (r0 == 0) goto L2a
                r0.LIZIZ(r1)
                goto L2a
            L3e:
                kotlin.ResultKt.throwOnFailure(r9)
                java.lang.Object r1 = r8.L$0
                com.ss.android.ugc.aweme.im.picker.rips.container.page.multi.filter.PickerFilterUI r0 = com.ss.android.ugc.aweme.im.picker.rips.container.page.multi.filter.PickerFilterUI.this
                X.0fEj r0 = r0.multiPage
                boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
                if (r0 != 0) goto L50
                kotlin.Unit r0 = kotlin.Unit.INSTANCE
                return r0
            L50:
                com.ss.android.ugc.aweme.im.picker.rips.container.page.multi.filter.PickerFilterUI r0 = com.ss.android.ugc.aweme.im.picker.rips.container.page.multi.filter.PickerFilterUI.this
                kotlinx.coroutines.flow.MutableStateFlow<X.0MQh> r0 = r0.curTabPage
                java.lang.Object r0 = r0.getValue()
                if (r0 != 0) goto L1e
                com.ss.android.ugc.aweme.im.picker.rips.container.page.multi.filter.PickerFilterUI r0 = com.ss.android.ugc.aweme.im.picker.rips.container.page.multi.filter.PickerFilterUI.this
                X.0fEj r0 = r0.multiPage
                java.util.List<X.0MQh> r0 = r0.LIZJ
                if (r0 == 0) goto L1e
                java.lang.Object r3 = kotlin.collections.CollectionsKt.firstOrNull(r0)
                X.0MQh r3 = (X.C572400MQh) r3
                if (r3 == 0) goto L1e
                com.ss.android.ugc.aweme.im.picker.rips.container.page.multi.filter.PickerFilterUI r7 = com.ss.android.ugc.aweme.im.picker.rips.container.page.multi.filter.PickerFilterUI.this
                android.view.View r1 = r7.getMyView()
                boolean r0 = r1 instanceof androidx.recyclerview.widget.RecyclerView
                r2 = 0
                if (r0 != 0) goto L76
                r1 = r2
            L76:
                androidx.recyclerview.widget.RecyclerView r1 = (androidx.recyclerview.widget.RecyclerView) r1
                if (r1 == 0) goto L8e
                androidx.recyclerview.widget.RecyclerView$Adapter r1 = r1.getAdapter()
                if (r1 == 0) goto L8e
                boolean r0 = r1 instanceof X.C05VN
                if (r0 == 0) goto L85
                r2 = r1
            L85:
                X.05VN r2 = (X.C05VN) r2
                if (r2 == 0) goto L8e
                r2.c = r4
                r2.notifyItemChanged(r4)
            L8e:
                kotlinx.coroutines.flow.MutableStateFlow<X.0MQh> r0 = r7.curTabPage
                r8.L$0 = r7
                r8.L$1 = r3
                r8.label = r6
                java.lang.Object r0 = r0.emit(r3, r8)
                if (r0 != r5) goto L17
                return r5
            L9d:
                kotlin.Unit r0 = kotlin.Unit.INSTANCE
                return r0
            La0:
                java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r1.<init>(r0)
                throw r1
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.picker.rips.container.page.multi.filter.PickerFilterUI.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PickerFilterUI(InterfaceC1728110uxi ripsContext, C1123620fEj multiPage) {
        InterfaceC1101400eet interfaceC1101400eetLIZIZ;
        super(ripsContext, false, false, TaskPriority.Low, TaskPriority.Low, DisplayTiming.AfterFirstFrame, false);
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
        Intrinsics.checkNotNullParameter(multiPage, "multiPage");
        this.multiPage = multiPage;
        InterfaceC1841320xuJ interfaceC1841320xuJ = ((C1841180xu5) getInjectionAware().get(C1841180xu5.class, null)).LIZIZ;
        if (interfaceC1841320xuJ != null) {
            interfaceC1101400eetLIZIZ = interfaceC1841320xuJ.LIZIZ();
        } else {
            interfaceC1101400eetLIZIZ = null;
        }
        this.filterCallback = interfaceC1101400eetLIZIZ;
        this.pageLogic$delegate = getInjectionAware().LJIIIZ(this, PickerPageServiceLogic.class, null);
        this.curTabPage = StateFlowKt.MutableStateFlow(null);
        this.searchUiApi$delegate = getInjectionAware().LJIIIZ(this, PickerSearchListApi.class, null);
    }
}
