package com.ss.android.ugc.aweme.im.business.chat.feature.push.warning;

import X.C0HDD;
import X.C1179804cj;
import X.C15HX;
import X.C1709240uTH;
import X.C1710510uVK;
import X.C1740710vI2;
import X.C1755000vf5;
import X.C19908112o8;
import X.C20553215Nv;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.ConversationInfoServiceLogic;
import com.ss.android.ugc.aweme.im.sdk.abtest.ContinueChatIconSetting;
import com.ss.android.ugc.aweme.im.sdk.abtest.ImPushGuideBannerSettings;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.SingleSessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.rips.topbar.pushbanner.tabview.BasicPushBannerLogic;
import com.ss.android.ugc.aweme.im.sdk.notification.bean.guide.IMPushBannerManager;
import com.ss.android.ugc.aweme.im.service.openpush.DefaultIMOpenPushService;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.rips.InjectionAware;
import com.ss.android.ugc.awemepushapi.PushGuideMessage;
import com.ss.android.ugc.awemepushapi.PushGuideSelection;
import java.util.Map;
import kotlin.Lazy;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.AFLambdaS401S0000000_42;
import kotlin.jvm.internal.ALambdaS926S0100000_42;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;

/* loaded from: classes38.dex */
public class PushBannerLogic extends BasicPushBannerLogic {
    public static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    public final int continueDaysLimit;
    public final ReadOnlyProperty conversationInfoServiceLogic$delegate;
    public IMPushBannerManager pushBannerManager;
    public final SessionInfo sessionInfo;
    public String tagKey;

    public void appendMobExt() {
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.rips.topbar.pushbanner.tabview.BasicPushBannerLogic, X.C15HU
    public boolean tryInflate() {
        return true;
    }

    public final int getContinueDaysLimit() {
        return this.continueDaysLimit;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.rips.topbar.pushbanner.tabview.BasicPushBannerLogic
    public IMPushBannerManager getPushBannerManager() {
        return this.pushBannerManager;
    }

    public final SessionInfo getSessionInfo() {
        return this.sessionInfo;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.rips.topbar.pushbanner.tabview.BasicPushBannerLogic
    public String getTagKey() {
        return this.tagKey;
    }

    @Override // com.ss.android.ugc.aweme.rips.BasicRipsLogic
    public void onResume() {
        super.onResume();
        checkAndTryShow();
    }

    public void checkAndTryShow() {
        SessionInfo sessionInfo = this.sessionInfo;
        if ((sessionInfo instanceof SingleSessionInfo) && sessionInfo != null) {
            updatePushData();
            tryShowBanner();
        }
    }

    public final int getChatDay() {
        return C20553215Nv.LIZIZ.LJIIIIZZ(this.sessionInfo.getConversationId());
    }

    public final ConversationInfoServiceLogic getConversationInfoServiceLogic() {
        return (ConversationInfoServiceLogic) this.conversationInfoServiceLogic$delegate.getValue(this, $$delegatedProperties[0]);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.rips.topbar.pushbanner.tabview.BasicPushBannerLogic, com.ss.android.ugc.aweme.rips.BasicRipsLogic, X.InterfaceC1738350vEE
    public void onCreate() {
        super.onCreate();
        requestToHide();
        observeConversationUpdate();
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.rips.topbar.pushbanner.tabview.BasicPushBannerLogic, com.ss.android.ugc.aweme.rips.BasicPriorityLogic, X.InterfaceC1723540uqL
    public void performHide() {
        postState(AFLambdaS401S0000000_42.get$arr$(46));
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(PushBannerLogic.class, "conversationInfoServiceLogic", "getConversationInfoServiceLogic()Lcom/ss/android/ugc/aweme/im/business/chat/root/servicelogic/ConversationInfoServiceLogic;", 0);
        Reflection.property1(propertyReference1Impl);
        $$delegatedProperties = new KProperty[]{propertyReference1Impl};
    }

    public void observeConversationUpdate() {
        MutableLiveData<C1710510uVK> mutableLiveData;
        ConversationInfoServiceLogic conversationInfoServiceLogic = getConversationInfoServiceLogic();
        if (conversationInfoServiceLogic != null && (mutableLiveData = conversationInfoServiceLogic.h) != null) {
            mutableLiveData.observe((LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null), new C1179804cj(new ALambdaS926S0100000_42(this, 243)));
        }
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.rips.topbar.pushbanner.tabview.BasicPushBannerLogic, com.ss.android.ugc.aweme.rips.BasicPriorityLogic, X.InterfaceC1723540uqL
    public void performShow() {
        postState(new ALambdaS926S0100000_42(this, 244));
        appendMobExt();
        getPushBannerManager().LJIIIIZZ(getMobExt());
        DefaultIMOpenPushService.LJIILIIL().LJ("chat_page_banner");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void tryShowBanner() {
        C1709240uTH c1709240uTH;
        IMPushBannerManager pushBannerManager = getPushBannerManager();
        DefaultIMOpenPushService.LJIILIIL().LIZ();
        pushBannerManager.getClass();
        if (IMPushBannerManager.LJ(false) && (c1709240uTH = (C1709240uTH) getState()) != null && !c1709240uTH.b) {
            pushBannerManager.LJIIL(this, null, null, null);
            return;
        }
        C1709240uTH c1709240uTH2 = (C1709240uTH) getState();
        if (c1709240uTH2 == null || !c1709240uTH2.b) {
            return;
        }
        if (!IMPushBannerManager.LIZ && !C0HDD.LIZJ(C1740710vI2.LIZJ())) {
            return;
        }
        setState(AFLambdaS401S0000000_42.get$arr$(47));
        requestToHide();
    }

    public void updatePushData() {
        String str;
        Lazy lazy = ImPushGuideBannerSettings.LIZLLL;
        if (((C19908112o8) lazy.getValue()).LIZIZ() != 1) {
            int chatDay = getChatDay();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("set banner data, chatDay:");
            sb.append(chatDay);
            IMLog.i(StringBuilderCache.release(sb));
            if (chatDay >= this.continueDaysLimit && C1755000vf5.LIZIZ(this.sessionInfo.getConversationId())) {
                IMPushBannerManager pushBannerManager = getPushBannerManager();
                Map<String, Object> map = ContinueChatIconSetting.LIZ;
                PushGuideMessage pushGuideMessage = new PushGuideMessage();
                Object obj = ((Map) ContinueChatIconSetting.LIZIZ.getValue()).get("push_guide_config");
                if (obj instanceof String) {
                    str = (String) obj;
                } else {
                    str = null;
                }
                if (str == null) {
                    str = "";
                }
                pushGuideMessage.setSelectionTitle(str);
                PushGuideSelection pushGuideSelection = new PushGuideSelection();
                pushGuideSelection.setIconUrl("");
                pushGuideSelection.setActionMap(ImPushGuideBannerSettings.LIZ);
                pushGuideSelection.setSelectionType("only_friend");
                pushGuideMessage.setSelections(CollectionsKt__CollectionsJVMKt.listOf(pushGuideSelection));
                pushBannerManager.LJIIJ(pushGuideMessage);
            } else {
                IMPushBannerManager pushBannerManager2 = getPushBannerManager();
                PushGuideMessage pushGuideMessageLIZ = ((C19908112o8) lazy.getValue()).LIZ();
                if (pushGuideMessageLIZ == null) {
                    pushGuideMessageLIZ = (PushGuideMessage) ImPushGuideBannerSettings.LIZIZ.getValue();
                }
                pushBannerManager2.LJIIJ(pushGuideMessageLIZ);
            }
            setState(new ALambdaS926S0100000_42(this, 245));
        }
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.rips.topbar.pushbanner.tabview.BasicPushBannerLogic
    public void setPushBannerManager(IMPushBannerManager iMPushBannerManager) {
        Intrinsics.checkNotNullParameter(iMPushBannerManager, "<set-?>");
        this.pushBannerManager = iMPushBannerManager;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.rips.topbar.pushbanner.tabview.BasicPushBannerLogic
    public void setTagKey(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.tagKey = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PushBannerLogic(InjectionAware injectionAware) {
        super(injectionAware);
        Intrinsics.checkNotNullParameter(injectionAware, "injectionAware");
        this.pushBannerManager = new C15HX();
        this.tagKey = "message_detail_banner";
        this.sessionInfo = (SessionInfo) getInjectionAware().get(SessionInfo.class, null);
        this.continueDaysLimit = 7;
        this.conversationInfoServiceLogic$delegate = getInjectionAware().LJI(this, ConversationInfoServiceLogic.class, null);
    }
}
