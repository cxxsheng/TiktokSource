package com.ss.android.ugc.aweme.im.format.rips.actionbar;

import X.C0K1M;
import X.C1720070ukk;
import X.C1AK7;
import X.C403230Fkk;
import Y.AObjectS171S0100000_34;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.im.core.model.Conversation;
import com.ss.android.ugc.aweme.im.business.chat.feature.actionbar.ActionBarLogic;
import com.ss.android.ugc.aweme.im.sdk.chat.rips.service.AbsUserInfoServiceLogic;
import com.ss.android.ugc.aweme.im.sdk.chat.rips.service.BaseChatBusinessServiceLogic;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.rips.InjectionAware;
import java.util.List;
import kotlin.jvm.internal.ALambdaS896S0100000_12;
import kotlin.jvm.internal.ALambdaS918S0100000_34;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import org.greenrobot.eventbus.Subscribe;

/* loaded from: classes29.dex */
public final class FormatActionBarLogic extends ActionBarLogic {
    public static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    public final ReadOnlyProperty chatBusinessServiceLogic$delegate;
    public final ReadOnlyProperty userInfoServiceLogic$delegate;

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.actionbar.ActionBarLogic
    public boolean canDoSnapOp() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.actionbar.ActionBarLogic
    public boolean shouldPreShow() {
        return true;
    }

    private final BaseChatBusinessServiceLogic getChatBusinessServiceLogic() {
        return (BaseChatBusinessServiceLogic) this.chatBusinessServiceLogic$delegate.getValue(this, $$delegatedProperties[1]);
    }

    public final AbsUserInfoServiceLogic getUserInfoServiceLogic() {
        return (AbsUserInfoServiceLogic) this.userInfoServiceLogic$delegate.getValue(this, $$delegatedProperties[0]);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.actionbar.ActionBarLogic, com.ss.android.ugc.aweme.rips.BasicRipsLogic, X.InterfaceC1738350vEE
    public void onCreate() {
        super.onCreate();
        observeLoadedUser();
        observeInputUI();
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(FormatActionBarLogic.class, "userInfoServiceLogic", "getUserInfoServiceLogic()Lcom/ss/android/ugc/aweme/im/sdk/chat/rips/service/AbsUserInfoServiceLogic;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(FormatActionBarLogic.class, "chatBusinessServiceLogic", "getChatBusinessServiceLogic()Lcom/ss/android/ugc/aweme/im/sdk/chat/rips/service/BaseChatBusinessServiceLogic;", 0);
        Reflection.property1(propertyReference1Impl2);
        $$delegatedProperties = new KProperty[]{propertyReference1Impl, propertyReference1Impl2};
    }

    private final void observeInputUI() {
        getInputApi().getImPrivateChatMenuShowStatus().observe((LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null), new C0K1M(new ALambdaS918S0100000_34(this, 723)));
    }

    private final void observeLoadedUser() {
        MutableLiveData<Conversation> mutableLiveDataLJIJ;
        C1AK7<IMUser> c1ak7LJIJ;
        AbsUserInfoServiceLogic userInfoServiceLogic = getUserInfoServiceLogic();
        if (userInfoServiceLogic != null && (c1ak7LJIJ = userInfoServiceLogic.LJIJ()) != null) {
            c1ak7LJIJ.LIZLLL(getOwner(), new AObjectS171S0100000_34(this, 120));
        }
        BaseChatBusinessServiceLogic chatBusinessServiceLogic = getChatBusinessServiceLogic();
        if (chatBusinessServiceLogic != null && (mutableLiveDataLJIJ = chatBusinessServiceLogic.LJIJ()) != null) {
            mutableLiveDataLJIJ.observe((LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null), new C0K1M(new ALambdaS896S0100000_12(this, 407)));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FormatActionBarLogic(InjectionAware injectionAware) {
        super(injectionAware);
        Intrinsics.checkNotNullParameter(injectionAware, "injectionAware");
        this.userInfoServiceLogic$delegate = getInjectionAware().LJI(this, AbsUserInfoServiceLogic.class, null);
        this.chatBusinessServiceLogic$delegate = getInjectionAware().LJI(this, BaseChatBusinessServiceLogic.class, null);
    }

    @Subscribe
    public final void onRefreshEvent(C403230Fkk event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (!Intrinsics.areEqual(getSessionInfo().getConversationId(), event.LIZIZ)) {
            return;
        }
        IMLog iMLog = IMLog.LIZ;
        ActionBarLogic.refresh$default(this, new C1720070ukk(true, false, false, 14), true, true, false, 8, null);
    }

    public final boolean isNeedRefreshWhenGetNetUser(IMUser iMUser, IMUser iMUser2) {
        List<Long> roleIds;
        if (iMUser == null) {
            return true;
        }
        if (iMUser2 != null && !iMUser2.isEnterprise()) {
            List<Long> roleIds2 = iMUser.getRoleIds();
            if (iMUser2 != null) {
                roleIds = iMUser2.getRoleIds();
            } else {
                roleIds = null;
            }
            if (!Intrinsics.areEqual(roleIds2, roleIds)) {
                return true;
            }
        }
        return false;
    }
}
