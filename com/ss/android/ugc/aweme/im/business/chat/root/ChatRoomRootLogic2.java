package com.ss.android.ugc.aweme.im.business.chat.root;

import X.C1719260ujR;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.model.Conversation;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.im.abtest.IMEnterChatServiceLogicBlackClassNameSetting;
import com.ss.android.ugc.aweme.im.abtest.IMEnterChatServiceLogicBlackEnterFromSetting;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.GreetingEmojiServiceLogic;
import com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.ChatAutoEmojiUselessKeywordCacheServiceLogic;
import com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.ChatMobServiceLogic;
import com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.CoverOffsetServiceLogic;
import com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.LoadMapPluginServiceLogic;
import com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.MessageConfigServiceLogic;
import com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.OpenBulletServiceLogic;
import com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.PluginInstallServiceLogic;
import com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.PushRefreshServiceLogic;
import com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.RedPackageServiceLogic;
import com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.ResourceFetchServiceLogic;
import com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.SchemaActionServiceLogic;
import com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.StoryVideoPreloadServiceLogic;
import com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.UnderAgeDialogServiceLogic;
import com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.UpdateExtServiceLogic;
import com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.VipEmojiServiceLogic;
import com.ss.android.ugc.aweme.im.sdk.chat.GroupSessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.SingleSessionInfo;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.rips.InjectionAware;
import com.ss.android.ugc.aweme.rips.RootLogic;
import com.ss.android.ugc.aweme.rips2.RipsServiceLogic;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS365S0000000_12;
import kotlin.jvm.internal.AFLambdaS392S0000000_34;
import kotlin.jvm.internal.ALambdaS865S0100000_34;
import kotlin.jvm.internal.ALambdaS918S0100000_34;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public class ChatRoomRootLogic2 extends RootLogic {
    public final Lazy conversation$delegate;
    public final SessionInfo sessionInfo;

    public final SessionInfo getSessionInfo() {
        return this.sessionInfo;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Conversation getConversation() {
        return (Conversation) this.conversation$delegate.getValue();
    }

    public final C1719260ujR generateStickBarConfig() {
        SessionInfo sessionInfo = this.sessionInfo;
        if (sessionInfo instanceof SingleSessionInfo) {
            return new C1719260ujR(ProfileManager.VERSION, AFLambdaS365S0000000_12.get$arr$(353));
        }
        if (sessionInfo instanceof GroupSessionInfo) {
            return new C1719260ujR("2", AFLambdaS392S0000000_34.get$arr$(192));
        }
        return new C1719260ujR("", AFLambdaS365S0000000_12.get$arr$(354));
    }

    @Override // com.ss.android.ugc.aweme.rips.BasicRipsLogic, X.InterfaceC1738350vEE
    public void onCreate() {
        IMUser fromUser;
        super.onCreate();
        SessionInfo sessionInfo = this.sessionInfo;
        boolean z = false;
        if ((sessionInfo instanceof SingleSessionInfo) && (fromUser = ((SingleSessionInfo) sessionInfo).getFromUser()) != null && fromUser.isOverSeaUser() == 1) {
            z = true;
        }
        if (!PlatformAbility.LIZIZ.getAccount().getCurUser().isOverseaNewUser() && !z) {
            attach(new ALambdaS918S0100000_34(this, 647));
        } else {
            attach(AFLambdaS392S0000000_34.get$arr$(193));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ChatRoomRootLogic2(InjectionAware injectionAware) {
        super(injectionAware);
        Intrinsics.checkNotNullParameter(injectionAware, "injectionAware");
        this.sessionInfo = (SessionInfo) getInjectionAware().get(SessionInfo.class, null);
        this.conversation$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(this, 552));
    }

    public final RipsServiceLogic.ServiceType getBusinessServiceLogicType(Class<? extends RipsServiceLogic> clazz) {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        String[] strArr = IMEnterChatServiceLogicBlackEnterFromSetting.LIZ;
        String enterFromForMob = this.sessionInfo.getEnterFromForMob();
        if (enterFromForMob == null) {
            enterFromForMob = "";
        }
        if (((Set) IMEnterChatServiceLogicBlackEnterFromSetting.LIZJ.getValue()).contains(enterFromForMob)) {
            return RipsServiceLogic.ServiceType.Business;
        }
        String[] strArr2 = IMEnterChatServiceLogicBlackClassNameSetting.LIZ;
        String simpleName = clazz.getSimpleName();
        Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
        if (((Set) IMEnterChatServiceLogicBlackClassNameSetting.LIZJ.getValue()).contains(simpleName)) {
            return RipsServiceLogic.ServiceType.Business;
        }
        if (serviceLogicCanOptInner(clazz)) {
            return RipsServiceLogic.ServiceType.BusinessAfterFirstFrame;
        }
        return RipsServiceLogic.ServiceType.Business;
    }

    public boolean serviceLogicCanOptInner(Class<? extends RipsServiceLogic> clazz) {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        if (Intrinsics.areEqual(clazz, CoverOffsetServiceLogic.class) || Intrinsics.areEqual(clazz, LoadMapPluginServiceLogic.class) || Intrinsics.areEqual(clazz, MessageConfigServiceLogic.class) || Intrinsics.areEqual(clazz, SchemaActionServiceLogic.class) || Intrinsics.areEqual(clazz, RedPackageServiceLogic.class) || Intrinsics.areEqual(clazz, PluginInstallServiceLogic.class) || Intrinsics.areEqual(clazz, StoryVideoPreloadServiceLogic.class) || Intrinsics.areEqual(clazz, ResourceFetchServiceLogic.class) || Intrinsics.areEqual(clazz, UnderAgeDialogServiceLogic.class) || Intrinsics.areEqual(clazz, UpdateExtServiceLogic.class) || Intrinsics.areEqual(clazz, PushRefreshServiceLogic.class) || Intrinsics.areEqual(clazz, ChatMobServiceLogic.class) || Intrinsics.areEqual(clazz, ChatAutoEmojiUselessKeywordCacheServiceLogic.class) || Intrinsics.areEqual(clazz, VipEmojiServiceLogic.class) || Intrinsics.areEqual(clazz, GreetingEmojiServiceLogic.class) || Intrinsics.areEqual(clazz, OpenBulletServiceLogic.class) || Intrinsics.areEqual(clazz.getSimpleName(), "OpenLiveRoomServiceLogic") || Intrinsics.areEqual(clazz.getSimpleName(), "PetElfHostLogic")) {
            return true;
        }
        return false;
    }
}
