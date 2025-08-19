package com.ss.android.ugc.aweme.im.business.chat.feature.happybirthday;

import X.C09DH;
import X.C09DI;
import X.C1AK7;
import Y.AObjectS171S0100000_34;
import android.content.Context;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.im.core.model.Conversation;
import com.ss.android.ugc.aweme.im.business.chat.feature.happybirthday.card.LocalMessageMangerInitHelperSingleChat;
import com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.single.SingleUserLabelServiceLogic;
import com.ss.android.ugc.aweme.im.business.chat.root.viewmodel.UserLabelInfoViewModel;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.rips.service.AbsUserInfoServiceLogic;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;
import com.ss.android.ugc.aweme.rips.InjectionAware;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS865S0100000_34;
import kotlin.jvm.internal.ALambdaS918S0100000_34;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;

/* loaded from: classes29.dex */
public final class SingleLocalMessageLogic extends LocalMessageLogic {
    public static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    public final Lazy initHelper$delegate;
    public final ReadOnlyProperty userInfoServiceLogic$delegate;
    public final ReadOnlyProperty userLabelServiceLogic$delegate;

    private final AbsUserInfoServiceLogic getUserInfoServiceLogic() {
        return (AbsUserInfoServiceLogic) this.userInfoServiceLogic$delegate.getValue(this, $$delegatedProperties[0]);
    }

    private final SingleUserLabelServiceLogic getUserLabelServiceLogic() {
        return (SingleUserLabelServiceLogic) this.userLabelServiceLogic$delegate.getValue(this, $$delegatedProperties[1]);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.happybirthday.LocalMessageLogic
    public LocalMessageMangerInitHelperSingleChat getInitHelper() {
        return (LocalMessageMangerInitHelperSingleChat) this.initHelper$delegate.getValue();
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(SingleLocalMessageLogic.class, "userInfoServiceLogic", "getUserInfoServiceLogic()Lcom/ss/android/ugc/aweme/im/sdk/chat/rips/service/AbsUserInfoServiceLogic;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(SingleLocalMessageLogic.class, "userLabelServiceLogic", "getUserLabelServiceLogic()Lcom/ss/android/ugc/aweme/im/business/chat/root/servicelogic/single/SingleUserLabelServiceLogic;", 0);
        Reflection.property1(propertyReference1Impl2);
        $$delegatedProperties = new KProperty[]{propertyReference1Impl, propertyReference1Impl2};
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.happybirthday.LocalMessageLogic, com.ss.android.ugc.aweme.rips.BasicRipsLogic, X.InterfaceC1738350vEE
    public void onCreate() {
        UserLabelInfoViewModel userLabelInfoViewModel;
        C1AK7<IMUser> c1ak7LJIJ;
        super.onCreate();
        AbsUserInfoServiceLogic userInfoServiceLogic = getUserInfoServiceLogic();
        if (userInfoServiceLogic != null && (c1ak7LJIJ = userInfoServiceLogic.LJIJ()) != null) {
            c1ak7LJIJ.LIZLLL((LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null), new AObjectS171S0100000_34((Function1) new ALambdaS918S0100000_34(this, ReportExperiment.MASK_REPORT), 32));
        }
        SingleUserLabelServiceLogic userLabelServiceLogic = getUserLabelServiceLogic();
        if (userLabelServiceLogic != null) {
            userLabelServiceLogic.LJIILLIIL(new AObjectS171S0100000_34(this, 31));
        }
        SingleUserLabelServiceLogic userLabelServiceLogic2 = getUserLabelServiceLogic();
        if (userLabelServiceLogic2 != null && (userLabelInfoViewModel = userLabelServiceLogic2.c) != null) {
            regInsertCard2MsgListReq(userLabelInfoViewModel);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SingleLocalMessageLogic(InjectionAware injectionAware) {
        super(injectionAware);
        Intrinsics.checkNotNullParameter(injectionAware, "injectionAware");
        this.userInfoServiceLogic$delegate = getInjectionAware().LJI(this, AbsUserInfoServiceLogic.class, null);
        this.userLabelServiceLogic$delegate = getInjectionAware().LJI(this, SingleUserLabelServiceLogic.class, null);
        this.initHelper$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(this, 259));
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.happybirthday.LocalMessageLogic
    public C09DI getLocalCardRequestParams(Context context, Conversation conversation, SessionInfo sessionInfo) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(conversation, "conversation");
        Intrinsics.checkNotNullParameter(sessionInfo, "sessionInfo");
        return new C09DH(getInitMsg(), conversation, sessionInfo.getSingleChatFromUser(), context, sessionInfo);
    }
}
