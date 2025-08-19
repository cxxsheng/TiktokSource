package com.ss.android.ugc.aweme.im.business.chat.feature.inputtips.idletips;

import X.C0K0M;
import X.C1712750uYw;
import X.C1713000uZL;
import X.C1713070uZS;
import X.C1713080uZT;
import X.C1713130uZY;
import X.C1719990ukc;
import X.C3258018b;
import X.C568870MCs;
import X.C568890MCu;
import X.InterfaceC1728110uxi;
import android.view.View;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import com.bytedance.vcloud.vctrace.BuildConfig;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.business.chat.feature.b2c.guessUAsk.InputFaqRecommendLogic;
import com.ss.android.ugc.aweme.im.business.chat.feature.b2c.guessUAsk.InputFaqRecommendUI;
import com.ss.android.ugc.aweme.im.business.chat.feature.b2c.pigeondaren.PigeonDarenTipLogic;
import com.ss.android.ugc.aweme.im.business.chat.feature.b2c.pigeondaren.PigeonDarenTipUI;
import com.ss.android.ugc.aweme.im.business.chat.feature.bottomarea.RefPanelApi;
import com.ss.android.ugc.aweme.im.business.chat.feature.emojihorizontal.sayhello.SayHelloBarUI;
import com.ss.android.ugc.aweme.im.business.chat.feature.emojihorizontal.sayhello.SayHelloLogic;
import com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.group.GroupSilentServiceLogic;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.rips.DisplayTiming;
import com.ss.android.ugc.aweme.rips.NestedRipsUI;
import com.ss.android.ugc.aweme.rips.RipsLiveDataDslKt;
import com.ss.android.ugc.aweme.rips.TaskPriority;
import kotlin.jvm.internal.AFLambdaS365S0000000_12;
import kotlin.jvm.internal.ALambdaS486S0200000_13;
import kotlin.jvm.internal.ALambdaS865S0100000_34;
import kotlin.jvm.internal.ALambdaS897S0100000_13;
import kotlin.jvm.internal.ALambdaS918S0100000_34;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;

/* loaded from: classes29.dex */
public class IdleTipsUI extends NestedRipsUI<IdleTipsLogic, C1713070uZS> {
    public static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    public final IMUser curUser;
    public final ReadOnlyProperty groupSilentServiceLogic$delegate;
    public final ReadOnlyProperty refPanelApi$delegate;
    public final SessionInfo sessionInfo;

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public int layoutResource() {
        return R.layout.__res_0x7f0d1ad2;
    }

    @Override // com.ss.android.ugc.aweme.rips.NestedRipsUI, com.ss.android.ugc.aweme.rips.RipsUI, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    public final IMUser getCurUser() {
        return this.curUser;
    }

    public final SessionInfo getSessionInfo() {
        return this.sessionInfo;
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public C1713070uZS initialState() {
        return new C1713070uZS(true);
    }

    private final RefPanelApi getRefPanelApi() {
        return (RefPanelApi) this.refPanelApi$delegate.getValue(this, $$delegatedProperties[1]);
    }

    public final GroupSilentServiceLogic getGroupSilentServiceLogic() {
        return (GroupSilentServiceLogic) this.groupSilentServiceLogic$delegate.getValue(this, $$delegatedProperties[0]);
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public void onCreate() {
        super.onCreate();
        attach(new ALambdaS865S0100000_34(this, 313));
    }

    public void bindPigeonDaren() {
        PigeonDarenTipUI pigeonDarenTipUI = new PigeonDarenTipUI(getRipsContext());
        linkToParent(pigeonDarenTipUI);
        getRipsContext().bindInternal(pigeonDarenTipUI, R.id.tde, PigeonDarenTipUI.class, PigeonDarenTipLogic.class, C1713080uZT.class);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(IdleTipsUI.class, "groupSilentServiceLogic", "getGroupSilentServiceLogic()Lcom/ss/android/ugc/aweme/im/business/chat/root/servicelogic/group/GroupSilentServiceLogic;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(IdleTipsUI.class, "refPanelApi", "getRefPanelApi()Lcom/ss/android/ugc/aweme/im/business/chat/feature/bottomarea/RefPanelApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        $$delegatedProperties = new KProperty[]{propertyReference1Impl, propertyReference1Impl2};
    }

    public void bindGreetEmojiBar() {
        boolean z = C3258018b.LIZ;
        if (!C3258018b.LIZ) {
            SayHelloBarUI sayHelloBarUI = new SayHelloBarUI(getRipsContext());
            linkToParent(sayHelloBarUI);
            getRipsContext().bindInternal(sayHelloBarUI, R.id.wt9, SayHelloBarUI.class, SayHelloLogic.class, C1713000uZL.class);
        }
    }

    public void bindInputFaq() {
        C1712750uYw c1712750uYw = InputFaqRecommendLogic.Companion;
        SessionInfo sessionInfo = this.sessionInfo;
        c1712750uYw.getClass();
        if (C1712750uYw.LIZ(sessionInfo)) {
            InputFaqRecommendUI inputFaqRecommendUI = new InputFaqRecommendUI(getRipsContext());
            linkToParent(inputFaqRecommendUI);
            getRipsContext().bindInternal(inputFaqRecommendUI, R.id.lxn, InputFaqRecommendUI.class, InputFaqRecommendLogic.class, C1713130uZY.class);
        }
    }

    public void bindSmartAssistantUI() {
        if (this.curUser.isEnterprise() && this.sessionInfo.isSingleChat()) {
            C1719990ukc c1719990ukc = C1719990ukc.LIZIZ;
            c1719990ukc.LJFF(this, getRipsContext());
            c1719990ukc.LJIIJJI(this, getRipsContext());
        }
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public void onAttach() {
        super.onAttach();
        RipsLiveDataDslKt.LJFF(RipsLiveDataDslKt.LIZIZ(getUiState(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.im.business.chat.feature.inputtips.idletips.IdleTipsUI.onAttach.1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Boolean.valueOf(((C1713070uZS) obj).a);
            }
        }), AFLambdaS365S0000000_12.get$arr$(327)).observe(getLifecycleOwner(), new C0K0M(new ALambdaS918S0100000_34(this, 337)));
        RipsLiveDataDslKt.LIZIZ(getUiState(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.im.business.chat.feature.inputtips.idletips.IdleTipsUI.onAttach.4
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Boolean.valueOf(((C1713070uZS) obj).a);
            }
        }).observe(getLifecycleOwner(), new C0K0M(new ALambdaS897S0100000_13(this, BuildConfig.VERSION_CODE)));
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public void onViewCreated(View myView) {
        RefPanelApi refPanelApi;
        LiveData<C568890MCu> refPanelShowLiveData;
        Intrinsics.checkNotNullParameter(myView, "myView");
        super.onViewCreated(myView);
        boolean z = C568870MCs.LIZ;
        if (C568870MCs.LIZ && (refPanelApi = getRefPanelApi()) != null && (refPanelShowLiveData = refPanelApi.getRefPanelShowLiveData()) != null) {
            refPanelShowLiveData.observe((LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null), new C0K0M(new ALambdaS486S0200000_13(myView, this, 42)));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IdleTipsUI(InterfaceC1728110uxi ripsContext) {
        super(ripsContext, false, false, TaskPriority.Low, TaskPriority.Low, DisplayTiming.WithFirstFrame);
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
        this.sessionInfo = (SessionInfo) getInjectionAware().get(SessionInfo.class, null);
        this.groupSilentServiceLogic$delegate = getInjectionAware().LJI(this, GroupSilentServiceLogic.class, null);
        this.curUser = (IMUser) getInjectionAware().get(IMUser.class, "mine");
        this.refPanelApi$delegate = getInjectionAware().LJI(this, RefPanelApi.class, null);
    }
}
