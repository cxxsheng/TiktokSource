package com.ss.android.ugc.aweme.im.picker.rips.container.page.multi;

import X.C0MQQ;
import X.C1123620fEj;
import X.C1708080uRP;
import X.C1844630xze;
import X.C572400MQh;
import X.InterfaceC1728110uxi;
import android.view.View;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.ss.android.ugc.aweme.im.contactpicker.utils.CommonExtKt;
import com.ss.android.ugc.aweme.im.picker.rips.NothingNestedRipsLogic;
import com.ss.android.ugc.aweme.im.picker.rips.RipsDynamicChildContainerUI;
import com.ss.android.ugc.aweme.im.picker.rips.container.page.multi.filter.PickerFilterApi;
import com.ss.android.ugc.aweme.im.picker.rips.list.BasePickerListLogic;
import com.ss.android.ugc.aweme.im.picker.rips.list.PickerListUI;
import com.ss.android.ugc.aweme.im.picker.rips.service.PickerPageServiceLogic;
import com.ss.android.ugc.aweme.rips.RipsUI;
import java.util.Iterator;
import java.util.List;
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
public final class PickerMultiListUI extends RipsDynamicChildContainerUI<NothingNestedRipsLogic, C1708080uRP> {
    public static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    public final C1123620fEj page;
    public final ReadOnlyProperty pageLogic$delegate;
    public final ReadOnlyProperty pickerFilterApi$delegate;

    @Override // com.ss.android.ugc.aweme.im.picker.rips.RipsDynamicChildContainerUI, com.ss.android.ugc.aweme.rips.NestedRipsUI, com.ss.android.ugc.aweme.rips.RipsUI, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    private final PickerFilterApi getPickerFilterApi() {
        return (PickerFilterApi) this.pickerFilterApi$delegate.getValue(this, $$delegatedProperties[1]);
    }

    public final PickerPageServiceLogic getPageLogic() {
        return (PickerPageServiceLogic) this.pageLogic$delegate.getValue(this, $$delegatedProperties[0]);
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public C1708080uRP initialState() {
        return new C1708080uRP();
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(PickerMultiListUI.class, "pageLogic", "getPageLogic()Lcom/ss/android/ugc/aweme/im/picker/rips/service/PickerPageServiceLogic;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(PickerMultiListUI.class, "pickerFilterApi", "getPickerFilterApi()Lcom/ss/android/ugc/aweme/im/picker/rips/container/page/multi/filter/PickerFilterApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        $$delegatedProperties = new KProperty[]{propertyReference1Impl, propertyReference1Impl2};
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public void onCreate() {
        super.onCreate();
        List<C572400MQh> list = this.page.LIZJ;
        if (list != null) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                PickerListUI pickerListUI = new PickerListUI(getRipsContext(), (C572400MQh) it.next(), this.page);
                linkToParent(pickerListUI);
                getRipsContext().LJFF(new C1844630xze(this, false), pickerListUI, pickerListUI.getClass(), BasePickerListLogic.class, C0MQQ.class);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.im.picker.rips.RipsDynamicChildContainerUI, com.ss.android.ugc.aweme.rips.RipsUI
    public void onViewCreated(View myView) {
        Intrinsics.checkNotNullParameter(myView, "myView");
        super.onViewCreated(myView);
        CommonExtKt.LIZ(getPickerFilterApi().curTabPage(), getLifecycleOwner(), new AnonymousClass1(null));
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.im.picker.rips.container.page.multi.PickerMultiListUI$onViewCreated$1", f = "PickerMultiListUI.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.im.picker.rips.container.page.multi.PickerMultiListUI$onViewCreated$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<C572400MQh, Continuation<? super Unit>, Object> {
        public /* synthetic */ Object L$0;
        public int label;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass1 anonymousClass1 = PickerMultiListUI.this.new AnonymousClass1(continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(C572400MQh c572400MQh, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(c572400MQh, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                C572400MQh c572400MQh = (C572400MQh) this.L$0;
                List<C572400MQh> list = PickerMultiListUI.this.page.LIZJ;
                if (list != null) {
                    Object orNull = CollectionsKt___CollectionsKt.getOrNull(PickerMultiListUI.this.getChildren(), list.indexOf(c572400MQh));
                    if (orNull == null) {
                        return Unit.INSTANCE;
                    }
                    List<RipsUI<?, ?>> children = PickerMultiListUI.this.getChildren();
                    PickerMultiListUI pickerMultiListUI = PickerMultiListUI.this;
                    for (RipsUI<?, ?> ripsUI : children) {
                        if (Intrinsics.areEqual(orNull, ripsUI)) {
                            pickerMultiListUI.dispatchChildViewCreated(ripsUI);
                            ViewExtensionsKt.LJIIIIZZ(ripsUI.getMyView());
                        } else if (ripsUI.getViewInstalled()) {
                            ViewExtensionsKt.makeGone(ripsUI.getMyView());
                        }
                    }
                    PickerMultiListUI.this.getPageLogic().LJIIZILJ(c572400MQh, "PickerMultiListUI");
                    return Unit.INSTANCE;
                }
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    @Override // com.ss.android.ugc.aweme.im.picker.rips.RipsDynamicChildContainerUI
    public void onChildViewInstalled(View childView, RipsUI<?, ?> ui) {
        Intrinsics.checkNotNullParameter(childView, "childView");
        Intrinsics.checkNotNullParameter(ui, "ui");
        super.onChildViewInstalled(childView, ui);
        ViewExtensionsKt.makeGone(childView);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PickerMultiListUI(InterfaceC1728110uxi ripsContext, C1123620fEj page) {
        super(ripsContext);
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
        Intrinsics.checkNotNullParameter(page, "page");
        this.page = page;
        this.pageLogic$delegate = getInjectionAware().LJIIIZ(this, PickerPageServiceLogic.class, null);
        this.pickerFilterApi$delegate = getInjectionAware().LJIIIZ(this, PickerFilterApi.class, null);
    }
}
