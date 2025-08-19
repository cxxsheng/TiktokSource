package com.ss.android.ugc.aweme.im.business.chat.feature.announcement;

import X.C03MW;
import X.C0BDN;
import X.C1723450uqC;
import X.C1753150vc6;
import X.C1753180vc9;
import X.C1753300vcL;
import X.C1753310vcM;
import X.C1753320vcN;
import X.C1848800y6N;
import X.InterfaceC1728110uxi;
import android.graphics.drawable.Drawable;
import android.view.View;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.Member;
import com.bytedance.im.core.proto.GroupRole;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.business.chat.feature.aggregationbar.AggregationBarLogicApi;
import com.ss.android.ugc.aweme.im.business.group.fansgroup.viewmodel.AnnouncementInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.widget.ShadowLinearLayout;
import com.ss.android.ugc.aweme.rips.DisplayTiming;
import com.ss.android.ugc.aweme.rips.RipsLiveDataDslKt;
import com.ss.android.ugc.aweme.rips.RipsUI;
import com.ss.android.ugc.aweme.rips.TaskPriority;
import kotlin.Deprecated;
import kotlin.jvm.internal.AFLambdaS365S0000000_12;
import kotlin.jvm.internal.ALambdaS903S0100000_19;
import kotlin.jvm.internal.ALambdaS918S0100000_34;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;

@Deprecated(message = "server支持官方群浮条新框架后删除")
/* loaded from: classes29.dex */
public abstract class AnnounceUINew extends RipsUI<AnnounceLogicNew, C1753320vcN> {
    public static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    public final ReadOnlyProperty aggregationBarApi$delegate;
    public C1753310vcM announceMobFlag;
    public final C0BDN clickInterceptor;
    public C1753150vc6 lastFoldStatus;
    public Drawable myViewBg;
    public ShadowLinearLayout rootContainer;
    public final SessionInfo sessionInfo;
    public C1753300vcL viewHolder;

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public int layoutResource() {
        return R.layout.__res_0x7f0d1887;
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    public final AggregationBarLogicApi getAggregationBarApi() {
        return (AggregationBarLogicApi) this.aggregationBarApi$delegate.getValue(this, $$delegatedProperties[0]);
    }

    public final ShadowLinearLayout getRootContainer() {
        ShadowLinearLayout shadowLinearLayout = this.rootContainer;
        if (shadowLinearLayout != null) {
            return shadowLinearLayout;
        }
        Intrinsics.throwUninitializedPropertyAccessException("rootContainer");
        return null;
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public C1753320vcN initialState() {
        return new C1753320vcN(null, false);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(AnnounceUINew.class, "aggregationBarApi", "getAggregationBarApi()Lcom/ss/android/ugc/aweme/im/business/chat/feature/aggregationbar/AggregationBarLogicApi;", 0);
        Reflection.property1(propertyReference1Impl);
        $$delegatedProperties = new KProperty[]{propertyReference1Impl};
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public void onAttach() {
        super.onAttach();
        RipsLiveDataDslKt.LJFF(RipsLiveDataDslKt.LIZIZ(getUiState(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.im.business.chat.feature.announcement.AnnounceUINew.onAttach.1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Boolean.valueOf(((C1753320vcN) obj).b);
            }
        }), AFLambdaS365S0000000_12.get$arr$(306)).observe(getLifecycleOwner(), new C03MW(new ALambdaS918S0100000_34(this, 83)));
    }

    private final void checkMobShow() {
        String str;
        Integer numValueOf;
        String str2;
        C1753310vcM c1753310vcM = this.announceMobFlag;
        if (c1753310vcM.LIZ != null && !c1753310vcM.LIZIZ) {
            C1753300vcL c1753300vcL = this.viewHolder;
            if (c1753300vcL != null) {
                AnnouncementInfo announcementInfo = c1753300vcL.LJ;
                if (announcementInfo != null && announcementInfo.getType() == 1) {
                    str = "live_notice";
                } else {
                    str = "group_notice";
                }
                Conversation conversationLJII = C1723450uqC.LIZ().LJII(c1753300vcL.LIZIZ.getSessionInfo().getConversationId());
                if (conversationLJII != null) {
                    Member member = conversationLJII.getMember();
                    if (member != null) {
                        numValueOf = Integer.valueOf(member.getRole());
                    } else {
                        numValueOf = null;
                    }
                    int value = GroupRole.OWNER.getValue();
                    if (numValueOf != null && numValueOf.intValue() == value) {
                        str2 = "owner";
                    } else {
                        int value2 = GroupRole.MANAGER.getValue();
                        if (numValueOf != null && numValueOf.intValue() == value2) {
                            str2 = "manager";
                        } else {
                            str2 = "member";
                        }
                    }
                    C1848800y6N.LJLLLLLL(str, conversationLJII, ConversationExtKt.LJJJLZIJ(conversationLJII), str2);
                }
            }
            this.announceMobFlag = new C1753310vcM(this.announceMobFlag.LIZ, true);
        }
    }

    public final void setRootContainer(ShadowLinearLayout shadowLinearLayout) {
        Intrinsics.checkNotNullParameter(shadowLinearLayout, "<set-?>");
        this.rootContainer = shadowLinearLayout;
    }

    public final void updateMobConfig(AnnouncementInfo announcementInfo) {
        AnnouncementInfo announcementInfo2 = this.announceMobFlag.LIZ;
        if (announcementInfo2 == null || !Intrinsics.areEqual(announcementInfo2, announcementInfo)) {
            this.announceMobFlag = new C1753310vcM(announcementInfo, false);
        }
    }

    public final void foldStatusChanged(C1753150vc6 foldStatus) {
        Intrinsics.checkNotNullParameter(foldStatus, "foldStatus");
        this.lastFoldStatus = foldStatus;
        if (!getViewInstalled()) {
            return;
        }
        int i = foldStatus.LIZ;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i == 3) {
                        int i2 = C1753180vc9.LIZ;
                        C1753180vc9.LIZIZ(getRootContainer());
                        checkMobShow();
                        return;
                    }
                    return;
                }
                if (foldStatus.LIZIZ == 1) {
                    int i3 = C1753180vc9.LIZ;
                    C1753180vc9.LIZLLL(getRootContainer());
                } else {
                    int i4 = C1753180vc9.LIZ;
                    C1753180vc9.LIZIZ(getRootContainer());
                }
                this.announceMobFlag = new C1753310vcM(this.announceMobFlag.LIZ, false);
                return;
            }
            if (foldStatus.LIZIZ == 1) {
                int i5 = C1753180vc9.LIZ;
                C1753180vc9.LIZLLL(getRootContainer());
                checkMobShow();
                return;
            }
            getRootContainer().setVisibility(8);
            return;
        }
        getRootContainer().setVisibility(8);
        this.announceMobFlag = new C1753310vcM(null, false);
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public void onViewCreated(View myView) {
        Intrinsics.checkNotNullParameter(myView, "myView");
        super.onViewCreated(myView);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(myView, R.id.pcr);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        setRootContainer((ShadowLinearLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
        this.viewHolder = new C1753300vcL(getRootContainer(), getLogic(), this.clickInterceptor);
        this.myViewBg = myView.getBackground();
        RipsLiveDataDslKt.LIZIZ(getUiState(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.im.business.chat.feature.announcement.AnnounceUINew.onViewCreated.1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Boolean.valueOf(((C1753320vcN) obj).b);
            }
        }).observe((LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null), new C03MW(new ALambdaS903S0100000_19(myView, 485)));
        RipsLiveDataDslKt.LIZIZ(getUiState(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.im.business.chat.feature.announcement.AnnounceUINew.onViewCreated.3
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C1753320vcN) obj).c;
            }
        }).observe((LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null), new C03MW(new ALambdaS918S0100000_34(this, 84)));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AnnounceUINew(InterfaceC1728110uxi ripsContext, C0BDN clickInterceptor) {
        super(ripsContext, false, false, TaskPriority.Low, TaskPriority.Low, DisplayTiming.Lazy, false);
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
        Intrinsics.checkNotNullParameter(clickInterceptor, "clickInterceptor");
        this.clickInterceptor = clickInterceptor;
        this.sessionInfo = (SessionInfo) getInjectionAware().get(SessionInfo.class, null);
        this.aggregationBarApi$delegate = getInjectionAware().LJIIIZ(this, AggregationBarLogicApi.class, null);
        this.lastFoldStatus = new C1753150vc6(0, -1);
        this.announceMobFlag = new C1753310vcM(null, false);
    }
}
