package com.ss.android.ugc.aweme.im.picker.rips.container.page;

import X.AbstractC1123630fEk;
import X.C1123620fEj;
import X.C1708080uRP;
import X.C1841180xu5;
import X.C1844630xze;
import X.C572400MQh;
import X.InterfaceC1728110uxi;
import android.view.View;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.contactpicker.utils.CommonExtKt;
import com.ss.android.ugc.aweme.im.picker.rips.NothingNestedRipsLogic;
import com.ss.android.ugc.aweme.im.picker.rips.RipsDynamicChildContainerUI;
import com.ss.android.ugc.aweme.im.picker.rips.container.page.multi.PickerMultiPageUI;
import com.ss.android.ugc.aweme.im.picker.rips.container.page.single.PickerSinglePageUI;
import com.ss.android.ugc.aweme.im.picker.rips.search.result.PickerSearchListApi;
import com.ss.android.ugc.aweme.im.picker.rips.service.PickerPageServiceLogic;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.rips.RipsUI;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;

/* loaded from: classes31.dex */
public final class PickerPageContainerUI extends RipsDynamicChildContainerUI<NothingNestedRipsLogic, C1708080uRP> {
    public static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    public final ReadOnlyProperty pickerLogic$delegate;
    public final C1841180xu5 pickerParams;
    public final ReadOnlyProperty searchListApi$delegate;

    @Override // com.ss.android.ugc.aweme.im.picker.rips.RipsDynamicChildContainerUI, com.ss.android.ugc.aweme.rips.NestedRipsUI, com.ss.android.ugc.aweme.rips.RipsUI, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    private final List<AbstractC1123630fEk> getPages() {
        return this.pickerParams.LIZ.LIZ;
    }

    private final PickerPageServiceLogic getPickerLogic() {
        return (PickerPageServiceLogic) this.pickerLogic$delegate.getValue(this, $$delegatedProperties[0]);
    }

    private final PickerSearchListApi getSearchListApi() {
        return (PickerSearchListApi) this.searchListApi$delegate.getValue(this, $$delegatedProperties[1]);
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public C1708080uRP initialState() {
        return new C1708080uRP();
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(PickerPageContainerUI.class, "pickerLogic", "getPickerLogic()Lcom/ss/android/ugc/aweme/im/picker/rips/service/PickerPageServiceLogic;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(PickerPageContainerUI.class, "searchListApi", "getSearchListApi()Lcom/ss/android/ugc/aweme/im/picker/rips/search/result/PickerSearchListApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        $$delegatedProperties = new KProperty[]{propertyReference1Impl, propertyReference1Impl2};
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public void onCreate() {
        super.onCreate();
        for (AbstractC1123630fEk abstractC1123630fEk : getPages()) {
            if (abstractC1123630fEk instanceof C572400MQh) {
                PickerSinglePageUI pickerSinglePageUI = new PickerSinglePageUI(getRipsContext(), (C572400MQh) abstractC1123630fEk);
                linkToParent(pickerSinglePageUI);
                getRipsContext().LJFF(new C1844630xze(this, false), pickerSinglePageUI, pickerSinglePageUI.getClass(), NothingNestedRipsLogic.class, C1708080uRP.class);
            } else if (abstractC1123630fEk instanceof C1123620fEj) {
                PickerMultiPageUI pickerMultiPageUI = new PickerMultiPageUI(getRipsContext(), (C1123620fEj) abstractC1123630fEk);
                linkToParent(pickerMultiPageUI);
                getRipsContext().LJFF(new C1844630xze(this, false), pickerMultiPageUI, pickerMultiPageUI.getClass(), NothingNestedRipsLogic.class, C1708080uRP.class);
            } else {
                throw new NoWhenBranchMatchedException();
            }
        }
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.im.picker.rips.container.page.PickerPageContainerUI$onViewCreated$1", f = "PickerPageContainerUI.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.im.picker.rips.container.page.PickerPageContainerUI$onViewCreated$1, reason: invalid class name */
    /* loaded from: classes6.dex */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<AbstractC1123630fEk, Continuation<? super Unit>, Object> {
        public /* synthetic */ Object L$0;
        public int label;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass1 anonymousClass1 = PickerPageContainerUI.this.new AnonymousClass1(continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(AbstractC1123630fEk abstractC1123630fEk, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(abstractC1123630fEk, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                PickerPageContainerUI.this.changeSelectedPage((AbstractC1123630fEk) this.L$0, "observerChange");
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.im.picker.rips.container.page.PickerPageContainerUI$onViewCreated$2", f = "PickerPageContainerUI.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.im.picker.rips.container.page.PickerPageContainerUI$onViewCreated$2, reason: invalid class name */
    /* loaded from: classes45.dex */
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<Boolean, Continuation<? super Unit>, Object> {
        public final /* synthetic */ View $myView;
        public /* synthetic */ boolean Z$0;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(View view, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$myView = view;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.$myView, continuation);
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
            int i;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                boolean z = this.Z$0;
                View view = this.$myView;
                if (z) {
                    i = 8;
                } else {
                    i = 0;
                }
                view.setVisibility(i);
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PickerPageContainerUI(InterfaceC1728110uxi ripsContext) {
        super(ripsContext);
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
        this.pickerParams = (C1841180xu5) getInjectionAware().get(C1841180xu5.class, null);
        this.pickerLogic$delegate = getInjectionAware().LJIIIZ(this, PickerPageServiceLogic.class, null);
        this.searchListApi$delegate = getInjectionAware().LJIIIZ(this, PickerSearchListApi.class, null);
    }

    @Override // com.ss.android.ugc.aweme.im.picker.rips.RipsDynamicChildContainerUI, com.ss.android.ugc.aweme.rips.RipsUI
    public void onViewCreated(View myView) {
        Intrinsics.checkNotNullParameter(myView, "myView");
        super.onViewCreated(myView);
        CommonExtKt.LIZ(getPickerLogic().e, getLifecycleOwner(), new AnonymousClass1(null));
        CommonExtKt.LIZ(getSearchListApi().isListShow(), getLifecycleOwner(), new AnonymousClass2(myView, null));
    }

    @Override // com.ss.android.ugc.aweme.im.picker.rips.RipsDynamicChildContainerUI
    public void onChildViewInstalled(View childView, RipsUI<?, ?> ui) {
        Intrinsics.checkNotNullParameter(childView, "childView");
        Intrinsics.checkNotNullParameter(ui, "ui");
        super.onChildViewInstalled(childView, ui);
        ViewExtensionsKt.makeGone(childView);
    }

    public final void changeSelectedPage(AbstractC1123630fEk abstractC1123630fEk, String str) {
        String str2;
        IMModuleTag iMModuleTag = IMModuleTag.PICKER;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(" changeSelectedPage: ");
        if (abstractC1123630fEk != null) {
            str2 = abstractC1123630fEk.LIZ;
        } else {
            str2 = null;
        }
        sb.append(str2);
        sb.append(" from: ");
        sb.append(str);
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
        if (abstractC1123630fEk == null) {
            IMLog2.LIZJ(iMModuleTag, "changeSelectedPage: page is null");
            return;
        }
        Object orNull = CollectionsKt___CollectionsKt.getOrNull(getChildren(), getPages().indexOf(abstractC1123630fEk));
        if (orNull == null) {
            return;
        }
        for (RipsUI<?, ?> ripsUI : getChildren()) {
            if (Intrinsics.areEqual(orNull, ripsUI)) {
                dispatchChildViewCreated(ripsUI);
                ViewExtensionsKt.LJIIIIZZ(ripsUI.getMyView());
            } else if (ripsUI.getViewInstalled()) {
                ViewExtensionsKt.makeGone(ripsUI.getMyView());
            }
        }
    }
}
