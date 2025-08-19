package com.ss.android.ugc.aweme.im.business.chat.feature.title.container;

import X.AbstractC1721230umc;
import X.C0UUQ;
import X.C1708080uRP;
import X.C1711480uWt;
import X.C1720900um5;
import X.C1720940um9;
import X.C1720990umE;
import X.C1721000umF;
import X.C1721120umR;
import X.C1721220umb;
import X.C1721240umd;
import X.C970080bF5;
import X.InterfaceC1728110uxi;
import android.view.View;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.business.chat.feature.b2c.adreport.AdReportLogic;
import com.ss.android.ugc.aweme.im.business.chat.feature.b2c.adreport.AdReportUI;
import com.ss.android.ugc.aweme.im.business.chat.feature.messagereport.ReportConfirmLogical;
import com.ss.android.ugc.aweme.im.business.chat.feature.messagereport.ReportConfirmUI;
import com.ss.android.ugc.aweme.im.business.chat.feature.multichoosemessage.ChooseCancelUI;
import com.ss.android.ugc.aweme.im.business.chat.feature.multichoosemessage.HalfChooseCancelUI;
import com.ss.android.ugc.aweme.im.business.chat.feature.title.TitleController;
import com.ss.android.ugc.aweme.im.business.chat.feature.title.component.ChatProfileLogical;
import com.ss.android.ugc.aweme.im.business.chat.feature.title.component.ChatProfileUI;
import com.ss.android.ugc.aweme.im.business.chat.feature.title.component.DefaultPlaceholderUI;
import com.ss.android.ugc.aweme.im.business.chat.feature.title.component.ExpandChatUI;
import com.ss.android.ugc.aweme.im.business.chat.feature.title.component.ThreadProfileLogical;
import com.ss.android.ugc.aweme.im.business.chat.feature.title.component.ThreadProfileUI;
import com.ss.android.ugc.aweme.im.business.chat.feature.title.foundation.ExtensionsKt;
import com.ss.android.ugc.aweme.im.business.chat.feature.title.foundation.NothingNestedLogical;
import com.ss.android.ugc.aweme.im.rips.slot.BaseSlotRipsUI;
import com.ss.android.ugc.aweme.im.sdk.chat.GroupSessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.SingleSessionInfo;
import com.ss.android.ugc.aweme.rips.DisplayTiming;
import com.ss.android.ugc.aweme.rips.NothingLogic;
import com.ss.android.ugc.aweme.rips.RipsUI;
import com.ss.android.ugc.aweme.rips.TaskPriority;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.KotlinNothingValueException;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.StateFlow;

/* loaded from: classes29.dex */
public final class RightContainerUI extends BaseSlotRipsUI<NothingNestedLogical, C1708080uRP> {
    public static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    public final ReadOnlyProperty titleController$delegate;

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public int layoutResource() {
        return R.layout.__res_0x7f0d2cee;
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

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(RightContainerUI.class, "titleController", "getTitleController()Lcom/ss/android/ugc/aweme/im/business/chat/feature/title/TitleController;", 0);
        Reflection.property1(propertyReference1Impl);
        $$delegatedProperties = new KProperty[]{propertyReference1Impl};
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public void onCreate() {
        Function4 function4;
        super.onCreate();
        if (!((Boolean) getInjectionAware().get(Boolean.class, "in_composer")).booleanValue()) {
            SessionInfo sessionInfo = (SessionInfo) getInjectionAware().get(SessionInfo.class, null);
            Object obj = getInjectionAware().get(AbstractC1721230umc.class, "title_init_scene");
            if (obj instanceof C1721220umb) {
                if (sessionInfo.getNeedShowAdReportBtn()) {
                    RipsUI<?, ?> adReportUI = new AdReportUI(getRipsContext());
                    linkToParent(adReportUI);
                    getRipsContext().bindInternal(adReportUI, R.id._2d_res_0x7f0a04c4, AdReportUI.class, AdReportLogic.class, C970080bF5.class);
                }
                ChooseCancelUI chooseCancelUI = new ChooseCancelUI(getRipsContext());
                linkToParent(chooseCancelUI);
                int iGenerateViewId = View.generateViewId();
                getRipsContext().LJFF(new C1720940um9(this, iGenerateViewId), chooseCancelUI, ChooseCancelUI.class, NothingLogic.class, C1708080uRP.class);
                Map<Integer, List<C1720900um5>> slotMap = getSlotMap();
                Integer numValueOf = Integer.valueOf(R.id.v_o_res_0x7f0a91e9);
                List<C1720900um5> arrayList = slotMap.get(numValueOf);
                if (arrayList == null) {
                    arrayList = new ArrayList<>();
                    slotMap.put(numValueOf, arrayList);
                }
                arrayList.add(new C1720900um5(chooseCancelUI, iGenerateViewId));
                if (sessionInfo.getFromHalfScreen()) {
                    RipsUI<?, ?> halfChooseCancelUI = new HalfChooseCancelUI(getRipsContext());
                    linkToParent(halfChooseCancelUI);
                    getRipsContext().bindInternal(halfChooseCancelUI, R.id.kg7, HalfChooseCancelUI.class, NothingLogic.class, C1708080uRP.class);
                }
                ExpandChatUI expandChatUI = new ExpandChatUI(getRipsContext(), false);
                linkToParent(expandChatUI);
                int iGenerateViewId2 = View.generateViewId();
                getRipsContext().LJFF(new C1720940um9(this, iGenerateViewId2), expandChatUI, ExpandChatUI.class, NothingLogic.class, C1708080uRP.class);
                Map<Integer, List<C1720900um5>> slotMap2 = getSlotMap();
                Integer numValueOf2 = Integer.valueOf(R.id.v_o_res_0x7f0a91e9);
                List<C1720900um5> arrayList2 = slotMap2.get(numValueOf2);
                if (arrayList2 == null) {
                    arrayList2 = new ArrayList<>();
                    slotMap2.put(numValueOf2, arrayList2);
                }
                arrayList2.add(new C1720900um5(expandChatUI, iGenerateViewId2));
                InterfaceC1728110uxi ripsContext = getRipsContext();
                InterfaceC1728110uxi ripsContext2 = getRipsContext();
                if (sessionInfo instanceof SingleSessionInfo) {
                    function4 = C1711480uWt.LIZIZ;
                } else if (sessionInfo instanceof GroupSessionInfo) {
                    function4 = C1711480uWt.LIZJ;
                } else {
                    function4 = C1711480uWt.LIZ;
                }
                ChatProfileUI chatProfileUI = new ChatProfileUI(ripsContext, new C1721000umF(ripsContext2, function4));
                linkToParent(chatProfileUI);
                int iGenerateViewId3 = View.generateViewId();
                getRipsContext().LJFF(new C1720940um9(this, iGenerateViewId3), chatProfileUI, ChatProfileUI.class, ChatProfileLogical.class, C1721120umR.class);
                Map<Integer, List<C1720900um5>> slotMap3 = getSlotMap();
                Integer numValueOf3 = Integer.valueOf(R.id.v_o_res_0x7f0a91e9);
                List<C1720900um5> arrayList3 = slotMap3.get(numValueOf3);
                if (arrayList3 == null) {
                    arrayList3 = new ArrayList<>();
                    slotMap3.put(numValueOf3, arrayList3);
                }
                arrayList3.add(new C1720900um5(chatProfileUI, iGenerateViewId3));
                ThreadProfileUI threadProfileUI = new ThreadProfileUI(getRipsContext());
                linkToParent(threadProfileUI);
                int iGenerateViewId4 = View.generateViewId();
                getRipsContext().LJFF(new C1720940um9(this, iGenerateViewId4), threadProfileUI, ThreadProfileUI.class, ThreadProfileLogical.class, C1720990umE.class);
                Map<Integer, List<C1720900um5>> slotMap4 = getSlotMap();
                Integer numValueOf4 = Integer.valueOf(R.id.v_o_res_0x7f0a91e9);
                List<C1720900um5> arrayList4 = slotMap4.get(numValueOf4);
                if (arrayList4 == null) {
                    arrayList4 = new ArrayList<>();
                    slotMap4.put(numValueOf4, arrayList4);
                }
                arrayList4.add(new C1720900um5(threadProfileUI, iGenerateViewId4));
                DefaultPlaceholderUI defaultPlaceholderUI = new DefaultPlaceholderUI(getRipsContext());
                linkToParent(defaultPlaceholderUI);
                int iGenerateViewId5 = View.generateViewId();
                getRipsContext().LJFF(new C1720940um9(this, iGenerateViewId5), defaultPlaceholderUI, DefaultPlaceholderUI.class, NothingNestedLogical.class, C1708080uRP.class);
                Map<Integer, List<C1720900um5>> slotMap5 = getSlotMap();
                Integer numValueOf5 = Integer.valueOf(R.id.v_o_res_0x7f0a91e9);
                List<C1720900um5> arrayList5 = slotMap5.get(numValueOf5);
                if (arrayList5 == null) {
                    arrayList5 = new ArrayList<>();
                    slotMap5.put(numValueOf5, arrayList5);
                }
                arrayList5.add(new C1720900um5(defaultPlaceholderUI, iGenerateViewId5));
                return;
            }
            if (obj instanceof C1721240umd) {
                ReportConfirmUI reportConfirmUI = new ReportConfirmUI(getRipsContext());
                linkToParent(reportConfirmUI);
                int iGenerateViewId6 = View.generateViewId();
                getRipsContext().LJFF(new C1720940um9(this, iGenerateViewId6), reportConfirmUI, ReportConfirmUI.class, ReportConfirmLogical.class, C0UUQ.class);
                Map<Integer, List<C1720900um5>> slotMap6 = getSlotMap();
                Integer numValueOf6 = Integer.valueOf(R.id.v_o_res_0x7f0a91e9);
                List<C1720900um5> arrayList6 = slotMap6.get(numValueOf6);
                if (arrayList6 == null) {
                    arrayList6 = new ArrayList<>();
                    slotMap6.put(numValueOf6, arrayList6);
                }
                arrayList6.add(new C1720900um5(reportConfirmUI, iGenerateViewId6));
                return;
            }
            throw new NoWhenBranchMatchedException();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RightContainerUI(InterfaceC1728110uxi ripsContext) {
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

    @DebugMetadata(c = "com.ss.android.ugc.aweme.im.business.chat.feature.title.container.RightContainerUI$onViewCreated$1", f = "RightContainerUI.kt", i = {}, l = {100}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.im.business.chat.feature.title.container.RightContainerUI$onViewCreated$1, reason: invalid class name */
    /* loaded from: classes5.dex */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public int label;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return RightContainerUI.this.new AnonymousClass1(continuation);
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
                StateFlow<AbstractC1721230umc> titleScene = RightContainerUI.this.getTitleController().getTitleScene();
                final RightContainerUI rightContainerUI = RightContainerUI.this;
                FlowCollector<? super AbstractC1721230umc> flowCollector = new FlowCollector() { // from class: X.0Kna
                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public final Object emit(Object obj2, Continuation continuation) {
                        rightContainerUI.refreshSlot(R.id.v_o_res_0x7f0a91e9);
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
