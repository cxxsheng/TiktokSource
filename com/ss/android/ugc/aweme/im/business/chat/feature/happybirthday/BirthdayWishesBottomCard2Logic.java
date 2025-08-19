package com.ss.android.ugc.aweme.im.business.chat.feature.happybirthday;

import X.C1713050uZQ;
import X.C1713060uZR;
import X.C1723450uqC;
import X.C1733930v76;
import X.C1754620veT;
import X.C20433414qf;
import X.C568800MCl;
import X.C778240UXz;
import X.InterfaceC1725670utm;
import Y.AObjectS171S0100000_34;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.im.core.model.Conversation;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.im.abtest.ABIMBirthdayEmoji;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.SingleSessionInfo;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.rips.BasicRipsLogic;
import com.ss.android.ugc.aweme.rips.InjectionAware;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.AFLambdaS377S0000000_19;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;

/* loaded from: classes29.dex */
public final class BirthdayWishesBottomCard2Logic extends BasicRipsLogic<C778240UXz> implements InterfaceC1725670utm {
    public static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    public C1713060uZR birthdayWishesCardManger;
    public SingleSessionInfo currentSessionInfo;
    public final ReadOnlyProperty localCardApi$delegate;

    private final LocalCardApi getLocalCardApi() {
        return (LocalCardApi) this.localCardApi$delegate.getValue(this, $$delegatedProperties[0]);
    }

    public void hide() {
        setState(AFLambdaS377S0000000_19.get$arr$(362));
    }

    @Override // com.ss.android.ugc.aweme.rips.BasicRipsLogic, X.InterfaceC1738350vEE
    public void onCreate() {
        super.onCreate();
        getLocalCardApi().registerCardHandler(this);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(BirthdayWishesBottomCard2Logic.class, "localCardApi", "getLocalCardApi()Lcom/ss/android/ugc/aweme/im/business/chat/feature/happybirthday/LocalCardApi;", 0);
        Reflection.property1(propertyReference1Impl);
        $$delegatedProperties = new KProperty[]{propertyReference1Impl};
    }

    @Override // X.InterfaceC1725670utm
    public void show() {
        String conversationId;
        SingleSessionInfo singleSessionInfo = this.currentSessionInfo;
        if (singleSessionInfo != null && (conversationId = singleSessionInfo.getConversationId()) != null) {
            C1733930v76.LIZ.getClass();
            C1733930v76.LIZJ(conversationId);
        }
        loadData();
    }

    public final void loadData() {
        PlatformAbility.LIZIZ.getAvTools().LJIILJJIL((FragmentActivity) getInjectionAware().get(FragmentActivity.class, null), (LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null), new AObjectS171S0100000_34(this, 29), new AObjectS171S0100000_34(this, 30));
    }

    public final void handleOnDismissed() {
        String conversationId;
        C1713060uZR c1713060uZR = this.birthdayWishesCardManger;
        c1713060uZR.getClass();
        C20433414qf c20433414qfLIZ = C1723450uqC.LIZ();
        SingleSessionInfo singleSessionInfo = c1713060uZR.LIZ;
        if (singleSessionInfo != null) {
            conversationId = singleSessionInfo.getConversationId();
        } else {
            conversationId = null;
        }
        Conversation conversationLJII = c20433414qfLIZ.LJII(conversationId);
        if (conversationLJII != null) {
            Map<String, String> localExt = conversationLJII.getLocalExt();
            if (localExt == null) {
                localExt = new LinkedHashMap<>();
            }
            localExt.put("a:s_awe_birthday_greeting_closed", String.valueOf(System.currentTimeMillis()));
            conversationLJII.setLocalExt(localExt);
            String conversationId2 = conversationLJII.getConversationId();
            Intrinsics.checkNotNullExpressionValue(conversationId2, "getConversationId(...)");
            C1754620veT.LIZ(conversationId2).LJJ(localExt, null);
        }
    }

    @Override // X.InterfaceC1725670utm
    public boolean shouldShow() {
        SingleSessionInfo singleSessionInfo;
        IMUser fromUser;
        SingleSessionInfo singleSessionInfo2;
        IMUser fromUser2;
        if (!PlatformAbility.LIZIZ.getAvTools().LJIIZILJ()) {
            return false;
        }
        C1713060uZR c1713060uZR = this.birthdayWishesCardManger;
        c1713060uZR.getClass();
        if (ABIMBirthdayEmoji.LIZ() || (singleSessionInfo = c1713060uZR.LIZ) == null || !singleSessionInfo.isSingleChat() || (fromUser = c1713060uZR.LIZ.getFromUser()) == null || fromUser.getFollowStatus() != 2 || C568800MCl.LJI(c1713060uZR.LIZ.getFromUser()) || (singleSessionInfo2 = c1713060uZR.LIZ) == null || (fromUser2 = singleSessionInfo2.getFromUser()) == null || !fromUser2.isEnableWish() || C1713050uZQ.LIZ(c1713060uZR.LIZ.getConversationId())) {
            return false;
        }
        return true;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BirthdayWishesBottomCard2Logic(InjectionAware injectionAware) {
        super(injectionAware);
        Intrinsics.checkNotNullParameter(injectionAware, "injectionAware");
        this.localCardApi$delegate = getInjectionAware().LJIIIZ(this, LocalCardApi.class, null);
        Object obj = getInjectionAware().get(SessionInfo.class, null);
        this.currentSessionInfo = obj instanceof SingleSessionInfo ? (SingleSessionInfo) obj : null;
        this.birthdayWishesCardManger = new C1713060uZR(this.currentSessionInfo);
    }
}
