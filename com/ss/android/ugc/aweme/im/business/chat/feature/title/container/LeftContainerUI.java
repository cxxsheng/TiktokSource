package com.ss.android.ugc.aweme.im.business.chat.feature.title.container;

import X.AbstractC1721230umc;
import X.C0UU4;
import X.C1708080uRP;
import X.C1720900um5;
import X.C1720940um9;
import X.C1721220umb;
import X.C1721240umd;
import X.C514730K0m;
import X.InterfaceC1728110uxi;
import android.view.View;
import androidx.core.view.ViewCompat;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.business.chat.feature.title.TitleController;
import com.ss.android.ugc.aweme.im.business.chat.feature.title.component.LeaveChatUI;
import com.ss.android.ugc.aweme.im.business.chat.feature.title.component.LeaveHalfUI;
import com.ss.android.ugc.aweme.im.business.chat.feature.title.component.LeaveReportUI;
import com.ss.android.ugc.aweme.im.business.chat.feature.title.component.UnreadCountLogical;
import com.ss.android.ugc.aweme.im.business.chat.feature.title.component.UnreadCountUI;
import com.ss.android.ugc.aweme.im.business.chat.feature.title.foundation.ExtensionsKt;
import com.ss.android.ugc.aweme.im.business.chat.feature.title.foundation.NothingNestedLogical;
import com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.ChatPadServiceLogic;
import com.ss.android.ugc.aweme.im.rips.slot.BaseSlotRipsUI;
import com.ss.android.ugc.aweme.im.sdk.abtest.IMFixTalkBackDetailPageSetting;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.SingleSessionInfo;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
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
import kotlin.jvm.internal.ALambdaS918S0100000_34;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.StateFlow;

/* loaded from: classes29.dex */
public final class LeftContainerUI extends BaseSlotRipsUI<NothingNestedLogical, C1708080uRP> {
    public static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    public final ReadOnlyProperty padServiceLogic$delegate;
    public final SessionInfo sessionInfo;
    public final ReadOnlyProperty titleController$delegate;

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public int layoutResource() {
        return R.layout.__res_0x7f0d2177;
    }

    @Override // com.ss.android.ugc.aweme.im.rips.slot.BaseSlotRipsUI, com.ss.android.ugc.aweme.rips.NestedRipsUI, com.ss.android.ugc.aweme.rips.RipsUI, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    private final ChatPadServiceLogic getPadServiceLogic() {
        return (ChatPadServiceLogic) this.padServiceLogic$delegate.getValue(this, $$delegatedProperties[1]);
    }

    public final TitleController getTitleController() {
        return (TitleController) this.titleController$delegate.getValue(this, $$delegatedProperties[0]);
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public C1708080uRP initialState() {
        return new C1708080uRP();
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(LeftContainerUI.class, "titleController", "getTitleController()Lcom/ss/android/ugc/aweme/im/business/chat/feature/title/TitleController;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(LeftContainerUI.class, "padServiceLogic", "getPadServiceLogic()Lcom/ss/android/ugc/aweme/im/business/chat/root/servicelogic/ChatPadServiceLogic;", 0);
        Reflection.property1(propertyReference1Impl2);
        $$delegatedProperties = new KProperty[]{propertyReference1Impl, propertyReference1Impl2};
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public void onResume() {
        MutableLiveData<Boolean> mutableLiveData;
        super.onResume();
        ChatPadServiceLogic padServiceLogic = getPadServiceLogic();
        if (padServiceLogic != null && (mutableLiveData = padServiceLogic.d) != null) {
            mutableLiveData.observe((LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null), new C514730K0m(new ALambdaS918S0100000_34(this, 474)));
        }
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public void onCreate() {
        IMUser fromUser;
        super.onCreate();
        if (!((Boolean) getInjectionAware().get(Boolean.class, "in_composer")).booleanValue()) {
            SessionInfo sessionInfo = this.sessionInfo;
            boolean z = false;
            if ((sessionInfo instanceof SingleSessionInfo) && (fromUser = ((SingleSessionInfo) sessionInfo).getFromUser()) != null && fromUser.isOverSeaUser() == 1) {
                z = true;
            }
            if (!PlatformAbility.LIZIZ.getAccount().getCurUser().isOverseaNewUser() && !z) {
                Object obj = getInjectionAware().get(AbstractC1721230umc.class, "title_init_scene");
                if (obj instanceof C1721220umb) {
                    LeaveHalfUI leaveHalfUI = new LeaveHalfUI(getRipsContext(), true);
                    linkToParent(leaveHalfUI);
                    int iGenerateViewId = View.generateViewId();
                    getRipsContext().LJFF(new C1720940um9(this, iGenerateViewId), leaveHalfUI, LeaveHalfUI.class, NothingLogic.class, C1708080uRP.class);
                    Map<Integer, List<C1720900um5>> slotMap = getSlotMap();
                    Integer numValueOf = Integer.valueOf(R.id.opi);
                    List<C1720900um5> arrayList = slotMap.get(numValueOf);
                    if (arrayList == null) {
                        arrayList = new ArrayList<>();
                        slotMap.put(numValueOf, arrayList);
                    }
                    arrayList.add(new C1720900um5(leaveHalfUI, iGenerateViewId));
                    LeaveChatUI leaveChatUI = new LeaveChatUI(getRipsContext());
                    linkToParent(leaveChatUI);
                    int iGenerateViewId2 = View.generateViewId();
                    getRipsContext().LJFF(new C1720940um9(this, iGenerateViewId2), leaveChatUI, LeaveChatUI.class, NothingLogic.class, C1708080uRP.class);
                    Map<Integer, List<C1720900um5>> slotMap2 = getSlotMap();
                    Integer numValueOf2 = Integer.valueOf(R.id.opi);
                    List<C1720900um5> arrayList2 = slotMap2.get(numValueOf2);
                    if (arrayList2 == null) {
                        arrayList2 = new ArrayList<>();
                        slotMap2.put(numValueOf2, arrayList2);
                    }
                    arrayList2.add(new C1720900um5(leaveChatUI, iGenerateViewId2));
                } else if (obj instanceof C1721240umd) {
                    LeaveReportUI leaveReportUI = new LeaveReportUI(getRipsContext());
                    linkToParent(leaveReportUI);
                    int iGenerateViewId3 = View.generateViewId();
                    getRipsContext().LJFF(new C1720940um9(this, iGenerateViewId3), leaveReportUI, LeaveReportUI.class, NothingLogic.class, C1708080uRP.class);
                    Map<Integer, List<C1720900um5>> slotMap3 = getSlotMap();
                    Integer numValueOf3 = Integer.valueOf(R.id.opi);
                    List<C1720900um5> arrayList3 = slotMap3.get(numValueOf3);
                    if (arrayList3 == null) {
                        arrayList3 = new ArrayList<>();
                        slotMap3.put(numValueOf3, arrayList3);
                    }
                    arrayList3.add(new C1720900um5(leaveReportUI, iGenerateViewId3));
                } else {
                    throw new NoWhenBranchMatchedException();
                }
                if (!this.sessionInfo.isThreadChat()) {
                    RipsUI<?, ?> unreadCountUI = new UnreadCountUI(getRipsContext());
                    linkToParent(unreadCountUI);
                    getRipsContext().bindInternal(unreadCountUI, R.id._3uc_res_0x7f0ac194, UnreadCountUI.class, UnreadCountLogical.class, C0UU4.class);
                    return;
                }
                return;
            }
            LeaveChatUI leaveChatUI2 = new LeaveChatUI(getRipsContext());
            linkToParent(leaveChatUI2);
            int iGenerateViewId4 = View.generateViewId();
            getRipsContext().LJFF(new C1720940um9(this, iGenerateViewId4), leaveChatUI2, LeaveChatUI.class, NothingLogic.class, C1708080uRP.class);
            Map<Integer, List<C1720900um5>> slotMap4 = getSlotMap();
            Integer numValueOf4 = Integer.valueOf(R.id.opi);
            List<C1720900um5> arrayList4 = slotMap4.get(numValueOf4);
            if (arrayList4 == null) {
                arrayList4 = new ArrayList<>();
                slotMap4.put(numValueOf4, arrayList4);
            }
            arrayList4.add(new C1720900um5(leaveChatUI2, iGenerateViewId4));
        }
    }

    @Override // com.ss.android.ugc.aweme.im.rips.slot.BaseSlotRipsUI, com.ss.android.ugc.aweme.rips.RipsUI
    public void onViewCreated(View myView) {
        Intrinsics.checkNotNullParameter(myView, "myView");
        super.onViewCreated(myView);
        ExtensionsKt.LIZIZ(this, 0L, new AnonymousClass1(myView, null), 7);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LeftContainerUI(InterfaceC1728110uxi ripsContext) {
        super(ripsContext, false, false, TaskPriority.Low, TaskPriority.Low, DisplayTiming.WithFirstFrame);
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
        this.titleController$delegate = getInjectionAware().LJI(this, TitleController.class, null);
        this.padServiceLogic$delegate = getInjectionAware().LJI(this, ChatPadServiceLogic.class, null);
        this.sessionInfo = (SessionInfo) getInjectionAware().get(SessionInfo.class, null);
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.im.business.chat.feature.title.container.LeftContainerUI$onViewCreated$1", f = "LeftContainerUI.kt", i = {}, l = {100}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.im.business.chat.feature.title.container.LeftContainerUI$onViewCreated$1, reason: invalid class name */
    /* loaded from: classes5.dex */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ View $myView;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(View view, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$myView = view;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return LeftContainerUI.this.new AnonymousClass1(this.$myView, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            StateFlow<AbstractC1721230umc> titleScene;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            } else {
                ResultKt.throwOnFailure(obj);
                TitleController titleController = LeftContainerUI.this.getTitleController();
                if (titleController != null && (titleScene = titleController.getTitleScene()) != null) {
                    final LeftContainerUI leftContainerUI = LeftContainerUI.this;
                    FlowCollector<? super AbstractC1721230umc> flowCollector = new FlowCollector() { // from class: X.0KnY
                        @Override // kotlinx.coroutines.flow.FlowCollector
                        public final Object emit(Object obj2, Continuation continuation) {
                            leftContainerUI.refreshSlot(R.id.opi);
                            return Unit.INSTANCE;
                        }
                    };
                    this.label = 1;
                    if (titleScene.collect(flowCollector, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (IMFixTalkBackDetailPageSetting.LIZ()) {
                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.$myView, R.id.opi);
                        ViewCompat.setImportantForAccessibility(this.$myView, 2);
                        ViewCompat.setImportantForAccessibility(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, 2);
                    }
                    return Unit.INSTANCE;
                }
            }
            throw new KotlinNothingValueException();
        }
    }
}
