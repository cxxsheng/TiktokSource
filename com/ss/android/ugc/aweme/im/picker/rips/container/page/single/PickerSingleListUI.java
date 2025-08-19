package com.ss.android.ugc.aweme.im.picker.rips.container.page.single;

import X.AbstractC1123630fEk;
import X.C0MQQ;
import X.C1708080uRP;
import X.C1844630xze;
import X.C572400MQh;
import X.InterfaceC1728110uxi;
import android.view.View;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.contactpicker.utils.CommonExtKt;
import com.ss.android.ugc.aweme.im.picker.rips.NothingNestedRipsLogic;
import com.ss.android.ugc.aweme.im.picker.rips.RipsDynamicChildContainerUI;
import com.ss.android.ugc.aweme.im.picker.rips.list.BasePickerListLogic;
import com.ss.android.ugc.aweme.im.picker.rips.list.PickerListUI;
import com.ss.android.ugc.aweme.im.picker.rips.service.PickerPageServiceLogic;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.rips.RipsUI;
import java.util.Iterator;
import kotlin.ResultKt;
import kotlin.Unit;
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
public final class PickerSingleListUI extends RipsDynamicChildContainerUI<NothingNestedRipsLogic, C1708080uRP> {
    public static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    public final C572400MQh page;
    public final ReadOnlyProperty pageLogic$delegate;

    @Override // com.ss.android.ugc.aweme.im.picker.rips.RipsDynamicChildContainerUI, com.ss.android.ugc.aweme.rips.NestedRipsUI, com.ss.android.ugc.aweme.rips.RipsUI, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    public final C572400MQh getPage() {
        return this.page;
    }

    private final PickerPageServiceLogic getPageLogic() {
        return (PickerPageServiceLogic) this.pageLogic$delegate.getValue(this, $$delegatedProperties[0]);
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public C1708080uRP initialState() {
        return new C1708080uRP();
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(PickerSingleListUI.class, "pageLogic", "getPageLogic()Lcom/ss/android/ugc/aweme/im/picker/rips/service/PickerPageServiceLogic;", 0);
        Reflection.property1(propertyReference1Impl);
        $$delegatedProperties = new KProperty[]{propertyReference1Impl};
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public void onCreate() {
        super.onCreate();
        PickerListUI pickerListUI = new PickerListUI(getRipsContext(), this.page, null);
        linkToParent(pickerListUI);
        getRipsContext().LJFF(new C1844630xze(this, false), pickerListUI, pickerListUI.getClass(), BasePickerListLogic.class, C0MQQ.class);
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.im.picker.rips.container.page.single.PickerSingleListUI$onViewCreated$1", f = "PickerSingleListUI.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.im.picker.rips.container.page.single.PickerSingleListUI$onViewCreated$1, reason: invalid class name */
    /* loaded from: classes6.dex */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<AbstractC1123630fEk, Continuation<? super Unit>, Object> {
        public /* synthetic */ Object L$0;
        public int label;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass1 anonymousClass1 = PickerSingleListUI.this.new AnonymousClass1(continuation);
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
                PickerSingleListUI.this.setPage((AbstractC1123630fEk) this.L$0, "observerChange");
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    @Override // com.ss.android.ugc.aweme.im.picker.rips.RipsDynamicChildContainerUI, com.ss.android.ugc.aweme.rips.RipsUI
    public void onViewCreated(View myView) {
        Intrinsics.checkNotNullParameter(myView, "myView");
        super.onViewCreated(myView);
        CommonExtKt.LIZ(getPageLogic().e, getLifecycleOwner(), new AnonymousClass1(null));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PickerSingleListUI(InterfaceC1728110uxi ripsContext, C572400MQh page) {
        super(ripsContext);
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
        Intrinsics.checkNotNullParameter(page, "page");
        this.page = page;
        this.pageLogic$delegate = getInjectionAware().LJIIIZ(this, PickerPageServiceLogic.class, null);
    }

    public final void setPage(AbstractC1123630fEk abstractC1123630fEk, String str) {
        String str2;
        IMModuleTag iMModuleTag = IMModuleTag.PICKER;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PickerSingleListUI selectPage: ");
        if (abstractC1123630fEk != null) {
            str2 = abstractC1123630fEk.LIZ;
        } else {
            str2 = null;
        }
        sb.append(str2);
        sb.append(" from: ");
        sb.append(str);
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
        if (Intrinsics.areEqual(abstractC1123630fEk, this.page)) {
            Iterator<T> it = getChildren().iterator();
            while (it.hasNext()) {
                dispatchChildViewCreated((RipsUI) it.next());
            }
            getPageLogic().LJIIZILJ(this.page, "PickerSingleListUI");
        }
    }
}
