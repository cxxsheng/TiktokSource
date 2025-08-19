package com.ss.android.ugc.aweme.im.business.chat.feature.title.container;

import X.AbstractC1721230umc;
import X.C1708080uRP;
import X.C1719990ukc;
import X.C1720900um5;
import X.C1720940um9;
import X.C1720980umD;
import X.C1721070umM;
import X.C1721090umO;
import X.C1721220umb;
import X.C1722640uot;
import X.C1722680uox;
import X.C1754270vdu;
import X.C1855720yHX;
import X.InterfaceC1728110uxi;
import Y.AObjectS277S0000000_34;
import android.view.View;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.business.chat.feature.b2c.highintention.HighIntentionLogic;
import com.ss.android.ugc.aweme.im.business.chat.feature.b2c.highintention.HighIntentionUI;
import com.ss.android.ugc.aweme.im.business.chat.feature.redpackincentive.IncentiveIconLogical2;
import com.ss.android.ugc.aweme.im.business.chat.feature.redpackincentive.IncentiveIconUI2;
import com.ss.android.ugc.aweme.im.business.chat.feature.title.TitleController;
import com.ss.android.ugc.aweme.im.business.chat.feature.title.component.ChatCallUI;
import com.ss.android.ugc.aweme.im.business.chat.feature.title.foundation.ExtensionsKt;
import com.ss.android.ugc.aweme.im.business.chat.feature.title.foundation.NothingNestedLogical;
import com.ss.android.ugc.aweme.im.business.chat.foundation.dynamicarea.DynamicAreaLogical;
import com.ss.android.ugc.aweme.im.business.chat.foundation.dynamicarea.DynamicAreaUI;
import com.ss.android.ugc.aweme.im.rips.slot.BaseSlotRipsUI;
import com.ss.android.ugc.aweme.im.sdk.chat.GroupSessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.SingleSessionInfo;
import com.ss.android.ugc.aweme.rips.DisplayTiming;
import com.ss.android.ugc.aweme.rips.RipsUI;
import com.ss.android.ugc.aweme.rips.TaskPriority;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.KotlinNothingValueException;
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
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.StateFlow;

/* loaded from: classes29.dex */
public final class FunctionContainerUI extends BaseSlotRipsUI<NothingNestedLogical, C1708080uRP> implements FunctionContainerApi {
    public static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    public final ReadOnlyProperty titleController$delegate;

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public int layoutResource() {
        return R.layout.__res_0x7f0d1348;
    }

    @Override // com.ss.android.ugc.aweme.im.rips.slot.BaseSlotRipsUI, com.ss.android.ugc.aweme.rips.NestedRipsUI, com.ss.android.ugc.aweme.rips.RipsUI, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    public final TitleController getTitleController() {
        return (TitleController) this.titleController$delegate.getValue(this, $$delegatedProperties[0]);
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public C1708080uRP initialState() {
        return new C1708080uRP();
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.title.container.FunctionContainerApi
    public boolean isCallShow() {
        return getSlotElement(R.id.jpg) instanceof ChatCallUI;
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(FunctionContainerUI.class, "titleController", "getTitleController()Lcom/ss/android/ugc/aweme/im/business/chat/feature/title/TitleController;", 0);
        Reflection.property1(propertyReference1Impl);
        $$delegatedProperties = new KProperty[]{propertyReference1Impl};
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public void onCreate() {
        AObjectS277S0000000_34 aObjectS277S0000000_34;
        super.onCreate();
        if (!((Boolean) getInjectionAware().get(Boolean.class, "in_composer")).booleanValue()) {
            SessionInfo sessionInfo = (SessionInfo) getInjectionAware().get(SessionInfo.class, null);
            if (C1754270vdu.LJI().LJIIIIZZ()) {
                HighIntentionUI highIntentionUI = new HighIntentionUI(getRipsContext());
                linkToParent(highIntentionUI);
                int iGenerateViewId = View.generateViewId();
                getRipsContext().LJFF(new C1720940um9(this, iGenerateViewId), highIntentionUI, HighIntentionUI.class, HighIntentionLogic.class, C1722680uox.class);
                Map<Integer, List<C1720900um5>> slotMap = getSlotMap();
                Integer numValueOf = Integer.valueOf(R.id.jpg);
                List<C1720900um5> arrayList = slotMap.get(numValueOf);
                if (arrayList == null) {
                    arrayList = new ArrayList<>();
                    slotMap.put(numValueOf, arrayList);
                }
                arrayList.add(new C1720900um5(highIntentionUI, iGenerateViewId));
            }
            DynamicAreaUI dynamicAreaUI = new DynamicAreaUI(getRipsContext());
            linkToParent(dynamicAreaUI);
            int iGenerateViewId2 = View.generateViewId();
            getRipsContext().LJFF(new C1720940um9(this, iGenerateViewId2), dynamicAreaUI, DynamicAreaUI.class, DynamicAreaLogical.class, C1722640uot.class);
            Map<Integer, List<C1720900um5>> slotMap2 = getSlotMap();
            Integer numValueOf2 = Integer.valueOf(R.id.jpg);
            List<C1720900um5> arrayList2 = slotMap2.get(numValueOf2);
            if (arrayList2 == null) {
                arrayList2 = new ArrayList<>();
                slotMap2.put(numValueOf2, arrayList2);
            }
            arrayList2.add(new C1720900um5(dynamicAreaUI, iGenerateViewId2));
            if (getInjectionAware().get(AbstractC1721230umc.class, "title_init_scene") instanceof C1721220umb) {
                InterfaceC1728110uxi ripsContext = getRipsContext();
                InterfaceC1728110uxi ripsContext2 = getRipsContext();
                if (sessionInfo instanceof SingleSessionInfo) {
                    aObjectS277S0000000_34 = C1721090umO.LIZIZ;
                } else if (sessionInfo instanceof GroupSessionInfo) {
                    aObjectS277S0000000_34 = C1721090umO.LIZJ;
                } else {
                    aObjectS277S0000000_34 = C1721090umO.LIZ;
                }
                RipsUI<?, ?> incentiveIconUI2 = new IncentiveIconUI2(ripsContext, new C1721070umM(ripsContext2, aObjectS277S0000000_34));
                linkToParent(incentiveIconUI2);
                getRipsContext().bindInternal(incentiveIconUI2, R.id.lo__res_0x7f0a4f38, IncentiveIconUI2.class, IncentiveIconLogical2.class, C1855720yHX.class);
                if (sessionInfo.isGroupChat()) {
                    C1720980umD.LIZIZ.LIZJ(this, getRipsContext());
                } else {
                    C1719990ukc.LIZIZ.LJIIIIZZ(this, getRipsContext());
                }
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FunctionContainerUI(InterfaceC1728110uxi ripsContext) {
        super(ripsContext, false, false, TaskPriority.Low, TaskPriority.Low, DisplayTiming.WithFirstFrame);
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
        this.titleController$delegate = getInjectionAware().LJIIIZ(this, TitleController.class, null);
    }

    @Override // com.ss.android.ugc.aweme.im.rips.slot.BaseSlotRipsUI, com.ss.android.ugc.aweme.rips.RipsUI
    public void onViewCreated(View myView) {
        Intrinsics.checkNotNullParameter(myView, "myView");
        super.onViewCreated(myView);
        ExtensionsKt.LIZIZ(this, 0L, new AnonymousClass1(null), 7);
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.im.business.chat.feature.title.container.FunctionContainerUI$onViewCreated$1", f = "FunctionContainerUI.kt", i = {}, l = {91}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.im.business.chat.feature.title.container.FunctionContainerUI$onViewCreated$1, reason: invalid class name */
    /* loaded from: classes5.dex */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public int label;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return FunctionContainerUI.this.new AnonymousClass1(continuation);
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
                StateFlow<AbstractC1721230umc> titleScene = FunctionContainerUI.this.getTitleController().getTitleScene();
                final FunctionContainerUI functionContainerUI = FunctionContainerUI.this;
                FlowCollector<? super AbstractC1721230umc> flowCollector = new FlowCollector() { // from class: X.0KnX
                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public final Object emit(Object obj2, Continuation continuation) {
                        functionContainerUI.refreshSlot(R.id.jpg);
                        return Unit.INSTANCE;
                    }
                };
                this.label = 1;
                if (titleScene.collect(flowCollector, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            throw new KotlinNothingValueException();
        }
    }
}
