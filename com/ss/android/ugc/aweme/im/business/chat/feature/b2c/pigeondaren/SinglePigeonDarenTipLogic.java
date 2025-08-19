package com.ss.android.ugc.aweme.im.business.chat.feature.b2c.pigeondaren;

import X.C1754050vdY;
import X.C1AK7;
import Y.AObjectS171S0100000_34;
import android.text.TextUtils;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.ConversationSettingInfo;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.abtest.ImPigeonTipSetting;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.SingleSessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.rips.service.AbsUserInfoServiceLogic;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.rips.InjectionAware;
import java.util.Map;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS918S0100000_34;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;

/* loaded from: classes29.dex */
public final class SinglePigeonDarenTipLogic extends PigeonDarenTipLogic {
    public static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    public final ReadOnlyProperty userInfoServiceLogic$delegate;

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.b2c.pigeondaren.PigeonDarenTipLogic, com.ss.android.ugc.aweme.rips.SimplePriorityLogic
    public boolean shouldShow() {
        return enableShowPigeonBar();
    }

    private final AbsUserInfoServiceLogic getUserInfoServiceLogic() {
        return (AbsUserInfoServiceLogic) this.userInfoServiceLogic$delegate.getValue(this, $$delegatedProperties[0]);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(SinglePigeonDarenTipLogic.class, "userInfoServiceLogic", "getUserInfoServiceLogic()Lcom/ss/android/ugc/aweme/im/sdk/chat/rips/service/AbsUserInfoServiceLogic;", 0);
        Reflection.property1(propertyReference1Impl);
        $$delegatedProperties = new KProperty[]{propertyReference1Impl};
    }

    private final boolean enablePigeonSync() {
        String str;
        Map<String, String> ext;
        Conversation conversation = getConversation();
        if (conversation != null) {
            ConversationSettingInfo settingInfo = conversation.getSettingInfo();
            if (settingInfo != null && (ext = settingInfo.getExt()) != null) {
                str = ext.get("a:enable_pigeon_sync");
            } else {
                str = null;
            }
            return !Intrinsics.areEqual(str, "0");
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.b2c.pigeondaren.PigeonDarenTipLogic
    public boolean enableShowPigeonBar() {
        SingleSessionInfo singleSessionInfo;
        IMUser fromUser;
        SessionInfo sessionInfo = getSessionInfo();
        String pigeonDarenWarnTag = null;
        if ((sessionInfo instanceof SingleSessionInfo) && (singleSessionInfo = (SingleSessionInfo) sessionInfo) != null && (fromUser = singleSessionInfo.getFromUser()) != null) {
            pigeonDarenWarnTag = fromUser.getPigeonDarenWarnTag();
        }
        if (Intrinsics.areEqual(pigeonDarenWarnTag, ProfileManager.VERSION) && !checkPigeonTipShowTimeOut3Days(getSessionInfo().getConversationId()) && !hasPigeonTipShowed() && enablePigeonSync()) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.b2c.pigeondaren.PigeonDarenTipLogic, com.ss.android.ugc.aweme.im.business.chat.feature.b2c.pigeondaren.PigeonDarenTipApi
    public String getPigeonTipShowHint() {
        SingleSessionInfo singleSessionInfo;
        IMUser fromUser;
        SessionInfo sessionInfo = getSessionInfo();
        String pigeonDarenWarnTag = null;
        if ((sessionInfo instanceof SingleSessionInfo) && (singleSessionInfo = (SingleSessionInfo) sessionInfo) != null && (fromUser = singleSessionInfo.getFromUser()) != null) {
            pigeonDarenWarnTag = fromUser.getPigeonDarenWarnTag();
        }
        if (Intrinsics.areEqual(pigeonDarenWarnTag, ProfileManager.VERSION) && enablePigeonSync()) {
            return (String) ImPigeonTipSetting.LIZJ.getValue();
        }
        return "";
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.b2c.pigeondaren.PigeonDarenTipLogic, com.ss.android.ugc.aweme.rips.BasicRipsLogic, X.InterfaceC1738350vEE
    public void onCreate() {
        C1AK7<IMUser> c1ak7LJIJ;
        super.onCreate();
        AbsUserInfoServiceLogic userInfoServiceLogic = getUserInfoServiceLogic();
        if (userInfoServiceLogic != null && (c1ak7LJIJ = userInfoServiceLogic.LJIJ()) != null) {
            c1ak7LJIJ.LIZLLL((LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null), new AObjectS171S0100000_34((Function1) new ALambdaS918S0100000_34(this, 131), 5));
        }
    }

    private final boolean hasPigeonTipShowed() {
        String str;
        ConversationSettingInfo settingInfo;
        Map<String, String> ext;
        if (getConversation() == null) {
            return true;
        }
        Conversation conversation = getConversation();
        String conversationId = null;
        if (conversation != null && (settingInfo = conversation.getSettingInfo()) != null && (ext = settingInfo.getExt()) != null) {
            str = ext.get("a:pigeon_sync_notice_sent");
        } else {
            str = null;
        }
        if (Intrinsics.areEqual(str, ProfileManager.VERSION)) {
            return true;
        }
        C1754050vdY c1754050vdYLJ = C1754050vdY.LJ();
        Conversation conversation2 = getConversation();
        if (conversation2 != null) {
            conversationId = conversation2.getConversationId();
        }
        c1754050vdYLJ.getClass();
        if (TextUtils.isEmpty(conversationId)) {
            return true;
        }
        Keva keva = c1754050vdYLJ.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("pigeon_daren_tip_clicked_");
        sb.append(conversationId);
        if (keva.getBoolean(StringBuilderCache.release(sb), false)) {
            return true;
        }
        return false;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SinglePigeonDarenTipLogic(InjectionAware injectionAware) {
        super(injectionAware);
        Intrinsics.checkNotNullParameter(injectionAware, "injectionAware");
        this.userInfoServiceLogic$delegate = getInjectionAware().LJI(this, AbsUserInfoServiceLogic.class, null);
    }

    private final boolean checkPigeonTipShowTimeOut3Days(String str) {
        if (str == null) {
            return true;
        }
        Keva keva = C1754050vdY.LJ().LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("first_show_pigeon_daren_tip_");
        sb.append(str);
        long j = keva.getLong(StringBuilderCache.release(sb), 0L);
        if (j > 0 && System.currentTimeMillis() - j > ((Number) ImPigeonTipSetting.LIZLLL.getValue()).longValue()) {
            return true;
        }
        return false;
    }
}
