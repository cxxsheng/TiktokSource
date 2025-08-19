package com.ss.android.ugc.aweme.im.business.chat.feature.fullscreenemoji;

import X.C0K05;
import X.C1708080uRP;
import X.C1710510uVK;
import X.C1711610uX6;
import X.C1716050ueG;
import X.C1716060ueH;
import X.C1723450uqC;
import X.C1725020usj;
import X.C1725030usk;
import X.C1725070uso;
import X.C1725080usp;
import X.C1725140usv;
import X.C1725160usx;
import X.C1725410utM;
import X.C1725470utS;
import X.C1738210vE0;
import X.C1748690vUu;
import X.C1855830yHi;
import X.InterfaceC1725130usu;
import X.InterfaceC1725230ut4;
import X.InterfaceC1725340utF;
import X.InterfaceC1730220v17;
import android.text.TextUtils;
import android.view.View;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.emoji.experiment.DanmuEmojiSetting;
import com.ss.android.ugc.aweme.emoji.model.Relation;
import com.ss.android.ugc.aweme.emoji.service.EmojiServiceProxy;
import com.ss.android.ugc.aweme.im.abtest.ABIMWidgetContinuesChat;
import com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.rips.ListApi;
import com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.rips.ListLogicApi;
import com.ss.android.ugc.aweme.im.business.chat.feature.fullscreenemoji.IndexType;
import com.ss.android.ugc.aweme.im.business.chat.feature.fullscreenemoji.ResourceTriggerType;
import com.ss.android.ugc.aweme.im.business.chat.feature.fullscreenemoji.incentivechat.IncentiveAnimationHandler;
import com.ss.android.ugc.aweme.im.business.chat.feature.fullscreenemoji.players.PlaySourceRacePolicy;
import com.ss.android.ugc.aweme.im.business.chat.feature.fullscreenemoji.tickle.TickleMsgHandler;
import com.ss.android.ugc.aweme.im.business.chat.feature.fullscreenemoji.tickle.TickleMsgHandlerKt;
import com.ss.android.ugc.aweme.im.business.chat.feature.tickle.logic.TickleServiceLogic;
import com.ss.android.ugc.aweme.im.business.chat.feature.title.TitleLogicApi;
import com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.ConversationInfoServiceLogic;
import com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.IncentiveChatServiceLogic;
import com.ss.android.ugc.aweme.im.business.danmuemojipage.DanmuEmojiUtil;
import com.ss.android.ugc.aweme.im.commonresource.CommonResourceManager;
import com.ss.android.ugc.aweme.im.compatible.CommonExtKt;
import com.ss.android.ugc.aweme.im.incentive_chat.api.settings.IncentiveChatEntranceSetting;
import com.ss.android.ugc.aweme.im.sdk.abtest.ABImDiskOptimize;
import com.ss.android.ugc.aweme.im.sdk.abtest.InteractiveEmojiSwitchSettings;
import com.ss.android.ugc.aweme.im.sdk.chat.MagicTextResourceDownloadManager;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.TextContent;
import com.ss.android.ugc.aweme.im.sdk.resource.FallingAnimate;
import com.ss.android.ugc.aweme.im.sdk.resource.IMResourceManager;
import com.ss.android.ugc.aweme.im.sdk.resource.KeywordAnimate;
import com.ss.android.ugc.aweme.im.sdk.resource.ResourceConfig;
import com.ss.android.ugc.aweme.im.sdk.resource.SpecialInfo;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.utils.specialemoji.check.SpecialEmojiType;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.rips.BasicRipsLogic;
import com.ss.android.ugc.aweme.rips.InjectionAware;
import com.ss.android.ugc.aweme.utils.ConcurrentHashSet;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import com.ss.android.ugc.im.fps.ImDropMonitor;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import java.util.regex.Pattern;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS507S0200000_34;
import kotlin.jvm.internal.ALambdaS918S0100000_34;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;

/* loaded from: classes29.dex */
public class InteractiveLogic extends BasicRipsLogic<C1708080uRP> implements InteractiveLogicApi, InteractiveCommonApi {
    public static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    public static final C1725080usp Companion;
    public final ReadOnlyProperty conversationInfo$delegate;
    public C1738210vE0 event;
    public final ReadOnlyProperty incentiveServiceLogic$delegate;
    public final MutableLiveData<Boolean> interactiveAnimStatusLiveData;
    public final C1725140usv interactiveCommonLogic;
    public final ReadOnlyProperty mListApi$delegate;
    public final ReadOnlyProperty mListLogicApi$delegate;
    public final MutableLiveData<InterfaceC1725230ut4> mPlayEvent;
    public final SessionInfo mSessionInfo;
    public final List<InterfaceC1725130usu> mStrategyHandlers;
    public final ReadOnlyProperty tickleServiceLogic$delegate;
    public final ReadOnlyProperty titleApi$delegate;

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.fullscreenemoji.InteractiveCommonApi
    public MutableLiveData<Boolean> getInteractiveAnimStatusLiveData() {
        return this.interactiveAnimStatusLiveData;
    }

    public C1725140usv getInteractiveCommonLogic() {
        return this.interactiveCommonLogic;
    }

    public final MutableLiveData<InterfaceC1725230ut4> getMPlayEvent() {
        return this.mPlayEvent;
    }

    public final SessionInfo getMSessionInfo() {
        return this.mSessionInfo;
    }

    public final List<InterfaceC1725130usu> getMStrategyHandlers() {
        return this.mStrategyHandlers;
    }

    private final InterfaceC1730220v17 getIncentiveAnimatorListener() {
        return new InterfaceC1730220v17() { // from class: X.0usm
            @Override // X.InterfaceC1730220v17
            public final void LIZ() {
                TitleLogicApi titleApi = this.LIZ.getTitleApi();
                if (titleApi != null) {
                    titleApi.markHideIncentiveProgress(false);
                }
            }

            @Override // X.InterfaceC1730220v17
            public final void LIZIZ() {
                TitleLogicApi titleApi = this.LIZ.getTitleApi();
                if (titleApi != null) {
                    titleApi.markHideIncentiveProgress(true);
                }
            }
        };
    }

    private final void releaseHandlers() {
        this.mStrategyHandlers.clear();
    }

    @Override // com.ss.android.ugc.aweme.rips.BasicRipsLogic
    public void onDestroy() {
        super.onDestroy();
        releaseHandlers();
    }

    private final ConversationInfoServiceLogic getConversationInfo() {
        return (ConversationInfoServiceLogic) this.conversationInfo$delegate.getValue(this, $$delegatedProperties[2]);
    }

    private final IncentiveChatServiceLogic getIncentiveServiceLogic() {
        return (IncentiveChatServiceLogic) this.incentiveServiceLogic$delegate.getValue(this, $$delegatedProperties[3]);
    }

    private final ListApi getMListApi() {
        return (ListApi) this.mListApi$delegate.getValue(this, $$delegatedProperties[0]);
    }

    private final ListLogicApi getMListLogicApi() {
        return (ListLogicApi) this.mListLogicApi$delegate.getValue(this, $$delegatedProperties[1]);
    }

    private final TickleServiceLogic getTickleServiceLogic() {
        return (TickleServiceLogic) this.tickleServiceLogic$delegate.getValue(this, $$delegatedProperties[4]);
    }

    public final TitleLogicApi getTitleApi() {
        return (TitleLogicApi) this.titleApi$delegate.getValue(this, $$delegatedProperties[5]);
    }

    @Override // com.ss.android.ugc.aweme.rips.BasicRipsLogic, X.InterfaceC1738350vEE
    public void onCreate() {
        super.onCreate();
        initHandlers();
        observeUpdate();
    }

    @Override // com.ss.android.ugc.aweme.rips.BasicRipsLogic
    public void onPause() {
        super.onPause();
        C1725140usv interactiveCommonLogic = getInteractiveCommonLogic();
        interactiveCommonLogic.LJFF = true;
        interactiveCommonLogic.LJI = false;
    }

    @Override // com.ss.android.ugc.aweme.rips.BasicRipsLogic
    public void onResume() {
        super.onResume();
        getInteractiveCommonLogic().LJI = true;
    }

    @Override // com.ss.android.ugc.aweme.rips.BasicRipsLogic
    public void onStop() {
        super.onStop();
        C1725140usv interactiveCommonLogic = getInteractiveCommonLogic();
        interactiveCommonLogic.LJFF = true;
        interactiveCommonLogic.LJI = false;
    }

    private final boolean checkIncentiveChatFeature() {
        if (!this.mSessionInfo.isSingleChat() || !Intrinsics.areEqual(IncentiveChatEntranceSetting.LIZ().LIZLLL(), Boolean.TRUE)) {
            if (this.mSessionInfo.isGroupChat() && Intrinsics.areEqual(IncentiveChatEntranceSetting.LIZ().LJIIIIZZ(), Boolean.TRUE)) {
                return true;
            }
            return false;
        }
        return true;
    }

    /* JADX WARN: Type inference failed for: r0v12, types: [X.0usp] */
    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(InteractiveLogic.class, "mListApi", "getMListApi()Lcom/ss/android/ugc/aweme/im/business/chat/feature/chatlist/rips/ListApi;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(InteractiveLogic.class, "mListLogicApi", "getMListLogicApi()Lcom/ss/android/ugc/aweme/im/business/chat/feature/chatlist/rips/ListLogicApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(InteractiveLogic.class, "conversationInfo", "getConversationInfo()Lcom/ss/android/ugc/aweme/im/business/chat/root/servicelogic/ConversationInfoServiceLogic;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(InteractiveLogic.class, "incentiveServiceLogic", "getIncentiveServiceLogic()Lcom/ss/android/ugc/aweme/im/business/chat/root/servicelogic/IncentiveChatServiceLogic;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(InteractiveLogic.class, "tickleServiceLogic", "getTickleServiceLogic()Lcom/ss/android/ugc/aweme/im/business/chat/feature/tickle/logic/TickleServiceLogic;", 0);
        Reflection.property1(propertyReference1Impl5);
        PropertyReference1Impl propertyReference1Impl6 = new PropertyReference1Impl(InteractiveLogic.class, "titleApi", "getTitleApi()Lcom/ss/android/ugc/aweme/im/business/chat/feature/title/TitleLogicApi;", 0);
        Reflection.property1(propertyReference1Impl6);
        $$delegatedProperties = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5, propertyReference1Impl6};
        Companion = new Object() { // from class: X.0usp
        };
    }

    private final void observeUpdate() {
        C1725140usv interactiveCommonLogic = getInteractiveCommonLogic();
        interactiveCommonLogic.getClass();
        observeChatList(new C1716050ueG(interactiveCommonLogic));
        C1725140usv interactiveCommonLogic2 = getInteractiveCommonLogic();
        interactiveCommonLogic2.getClass();
        observeConversation(new C1725020usj(interactiveCommonLogic2));
        if (checkIncentiveChatFeature()) {
            C1725140usv interactiveCommonLogic3 = getInteractiveCommonLogic();
            interactiveCommonLogic3.getClass();
            observeIncentive(new C1725030usk(interactiveCommonLogic3));
        }
        if (C1725410utM.LIZ.LJ(this.mSessionInfo.getConversationId(), true, !this.mSessionInfo.isSingleChat())) {
            C1725140usv interactiveCommonLogic4 = getInteractiveCommonLogic();
            interactiveCommonLogic4.getClass();
            observeTickle(new C1725070uso(interactiveCommonLogic4));
        }
    }

    public void initHandlers() {
        ResourceConfig resourceConfig;
        List<FallingAnimate> listLJJLIIJ;
        this.mStrategyHandlers.add(new C1725160usx(this.mSessionInfo));
        List<InterfaceC1725130usu> list = this.mStrategyHandlers;
        final SessionInfo sessionInfo = this.mSessionInfo;
        list.add(new InterfaceC1725130usu(sessionInfo) { // from class: X.0vAQ
            public final SessionInfo LIZ;

            @Override // X.InterfaceC1725130usu
            public final void LIZ(InterfaceC1725340utF<?> player, InterfaceC1725230ut4 interfaceC1725230ut4, boolean z) {
                Intrinsics.checkNotNullParameter(player, "player");
            }

            @Override // X.InterfaceC1725130usu
            public final int LIZJ() {
                return C1725190ut0.LIZ();
            }

            static {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile("[a-zA-Z0-9\\u4E00-\\u9FA5]*");
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile("(\\[)([^\\[\\]]+)(])");
            }

            {
                Intrinsics.checkNotNullParameter(sessionInfo, "sessionInfo");
                this.LIZ = sessionInfo;
            }

            @Override // X.InterfaceC1725130usu
            public final InterfaceC1725230ut4 LIZLLL(InterfaceC1711580uX3 resourceTrigger) {
                C1725210ut2 c1725210ut2;
                List<Message> list2;
                IMUser iMUserFromUser;
                Set<String> set;
                boolean zIsSelf;
                boolean z;
                SpecialInfo specialInfoLIZ;
                Intrinsics.checkNotNullParameter(resourceTrigger, "resourceTrigger");
                if (!(resourceTrigger instanceof C1725210ut2) || (c1725210ut2 = (C1725210ut2) resourceTrigger) == null || (list2 = c1725210ut2.LIZ) == null || (iMUserFromUser = IMUser.Companion.fromUser(PlatformAbility.LIZIZ.getAccount().getCurUser())) == null || !C1736020vAT.LIZIZ(this.LIZ, iMUserFromUser)) {
                    return null;
                }
                Iterator<T> it = list2.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    Message message = (Message) it.next();
                    if (message.getOrderIndex() <= ((Number) C785120UkF.LIZ(message.getConversationId()).getFirst()).longValue()) {
                        return null;
                    }
                    String str = "";
                    if (IMResourceManager.LJIIIZ()) {
                        String strLIZJ = C1729600v07.LIZJ(message);
                        if (strLIZJ == null) {
                            strLIZJ = "";
                        }
                        if (TextUtils.isEmpty(strLIZJ)) {
                            continue;
                        } else {
                            Pattern pattern = C1736030vAU.LIZ;
                            String strLIZIZ = C1736010vAS.LIZIZ(C1736010vAS.LIZ(strLIZJ));
                            if (strLIZIZ != null && (set = C1736020vAT.LIZ) != null && set.contains(strLIZIZ)) {
                                String strLIZJ2 = C1729600v07.LIZJ(message);
                                if (strLIZJ2 != null) {
                                    str = strLIZJ2;
                                }
                                if (!TextUtils.isEmpty(str) && (specialInfoLIZ = C1736020vAT.LIZ(str, (zIsSelf = message.isSelf()), (z = ABImDiskOptimize.LIZIZ))) != null) {
                                    specialInfoLIZ.f = zIsSelf;
                                    specialInfoLIZ.h = C20456814uR.LIZIZ(message);
                                    String strLIZ = C1736060vAX.LIZ(specialInfoLIZ, z);
                                    C531270Klm.LJ(specialInfoLIZ.getName(), StringExtKt.isNotNullOrEmpty(strLIZ));
                                    if (strLIZ.length() == 0) {
                                        StringBuilder sb = StringBuilderCache.get();
                                        sb.append("play error--->local file is not available.  path--->");
                                        sb.append(C1736060vAX.LIZ(specialInfoLIZ, true));
                                        IMLog.LIZ(StringBuilderCache.release(sb));
                                        C1736190vAk.LIZ(specialInfoLIZ.getName(), "videoPathNull", false);
                                    } else {
                                        C1736190vAk.LIZ(specialInfoLIZ.getName(), null, true);
                                        C1711700uXF.LIZJ(message.getConversationId(), IndexType.SUC_INDEX, message.getOrderIndex());
                                        return new C1735970vAO(strLIZ, specialInfoLIZ, message);
                                    }
                                }
                            }
                        }
                    }
                }
                return null;
            }

            @Override // X.InterfaceC1725130usu
            public final boolean LIZIZ(final Function2 callback, InterfaceC1725230ut4 interfaceC1725230ut4) {
                Intrinsics.checkNotNullParameter(callback, "callback");
                if (interfaceC1725230ut4 instanceof C1735970vAO) {
                    SpecialInfo specialInfo = ((C1735970vAO) interfaceC1725230ut4).LIZIZ;
                    if (specialInfo != null) {
                        ConcurrentHashSet<String> concurrentHashSet = MagicTextResourceDownloadManager.LIZ;
                        MagicTextResourceDownloadManager.LIZLLL(specialInfo, new Function2<Boolean, String, Unit>() { // from class: com.ss.android.ugc.aweme.im.business.chat.feature.fullscreenemoji.magicText.MagicTextHandler$tryDownloadPlaySource$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            /* JADX WARN: Multi-variable type inference failed */
                            {
                                super(2);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Unit invoke(Boolean bool, String str) {
                                callback.invoke(Boolean.valueOf(bool.booleanValue()), null);
                                return Unit.INSTANCE;
                            }
                        });
                        return true;
                    }
                    return true;
                }
                return false;
            }

            @Override // X.InterfaceC1725130usu
            public final void LJ(InterfaceC1725340utF<?> player, InterfaceC1725230ut4 source) {
                C1735970vAO c1735970vAO;
                SpecialInfo specialInfo;
                boolean zLIZ;
                String str;
                String str2;
                Intrinsics.checkNotNullParameter(player, "player");
                Intrinsics.checkNotNullParameter(source, "source");
                if (!(source instanceof C1735970vAO) || (source instanceof C1736040vAV) || (specialInfo = (c1735970vAO = (C1735970vAO) source).LIZIZ) == null) {
                    return;
                }
                Message message = c1735970vAO.LIZJ;
                if (message != null) {
                    zLIZ = C1736080vAZ.LIZ(message);
                } else {
                    zLIZ = false;
                }
                String str3 = specialInfo.g;
                boolean z = specialInfo.h;
                boolean z2 = specialInfo.f;
                InterfaceC559030LpS interfaceC559030LpSLIZLLL = C1866710yZG.LIZLLL();
                if (z) {
                    str = "group";
                } else {
                    str = "private";
                }
                C1849320y7D c1849320y7D = (C1849320y7D) interfaceC559030LpSLIZLLL;
                c1849320y7D.LJJIFFI("chat_type", str);
                c1849320y7D.LJJIFFI("effect_keyword", str3);
                String str4 = ProfileManager.VERSION;
                if (!zLIZ) {
                    str2 = "0";
                } else {
                    str2 = ProfileManager.VERSION;
                }
                c1849320y7D.LJJIFFI("is_last_message", str2);
                if (!z2) {
                    str4 = "0";
                }
                c1849320y7D.LJJIFFI("is_self", str4);
                C1866710yZG.LJFF("im_effect_text_show", c1849320y7D.builder());
            }
        });
        List<InterfaceC1725130usu> list2 = this.mStrategyHandlers;
        final SessionInfo sessionInfo2 = this.mSessionInfo;
        list2.add(new InterfaceC1725130usu(sessionInfo2) { // from class: X.0vAR
            public final SessionInfo LIZ;
            public final Set<String> LIZIZ;

            @Override // X.InterfaceC1725130usu
            public final void LIZ(InterfaceC1725340utF<?> player, InterfaceC1725230ut4 interfaceC1725230ut4, boolean z) {
                Intrinsics.checkNotNullParameter(player, "player");
            }

            @Override // X.InterfaceC1725130usu
            public final int LIZJ() {
                return C1725190ut0.LIZ();
            }

            {
                Intrinsics.checkNotNullParameter(sessionInfo2, "sessionInfo");
                this.LIZ = sessionInfo2;
                this.LIZIZ = new LinkedHashSet();
            }

            @Override // X.InterfaceC1725130usu
            public final InterfaceC1725230ut4 LIZLLL(InterfaceC1711580uX3 resourceTrigger) throws NumberFormatException {
                C1725210ut2 c1725210ut2;
                List<Message> list3;
                IMUser iMUserFromUser;
                boolean z;
                long j;
                Set<String> set;
                boolean zIsSelf;
                boolean z2;
                final SpecialInfo specialInfoLIZ;
                Intrinsics.checkNotNullParameter(resourceTrigger, "resourceTrigger");
                if (!(resourceTrigger instanceof C1725210ut2) || (c1725210ut2 = (C1725210ut2) resourceTrigger) == null || (list3 = c1725210ut2.LIZ) == null || (iMUserFromUser = IMUser.Companion.fromUser(PlatformAbility.LIZIZ.getAccount().getCurUser())) == null || !C1736020vAT.LIZIZ(this.LIZ, iMUserFromUser)) {
                    return null;
                }
                Iterator<T> it = list3.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    final Message message = (Message) it.next();
                    if (message.getOrderIndex() > ((Number) C785120UkF.LIZ(message.getConversationId()).getFirst()).longValue()) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (!z) {
                        IMLog.LIZIZ("SpecialMagicTextHandler", "msgOrderIndex < LastShowOrderIndex");
                        return null;
                    }
                    String str = message.getExt().get("a:magic_effect_expire_at");
                    if (str != null) {
                        j = Long.parseLong(str);
                    } else {
                        j = 0;
                    }
                    if (System.currentTimeMillis() / 1000 >= j) {
                        IMLog.LIZIZ("SpecialMagicTextHandler", "magic has expired");
                        return null;
                    }
                    if (CommonExtKt.LJJIJLIJ(message)) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("redpackt: ");
                        sb.append(message.getUuid());
                        sb.append("  ");
                        sb.append(message.getMsgId());
                        sb.append("  ");
                        sb.append(message.getExt().get("a:magic_effect_key"));
                        IMLog.i(StringBuilderCache.release(sb));
                    }
                    if (this.LIZIZ.contains(message.getUuid())) {
                        IMLog.LIZIZ("SpecialMagicTextHandler", "has shown");
                        return null;
                    }
                    String str2 = "";
                    if (IMResourceManager.LJIIIZ()) {
                        String str3 = message.getExt().get("a:magic_effect_key");
                        if (str3 == null) {
                            str3 = "";
                        }
                        if (TextUtils.isEmpty(str3)) {
                            continue;
                        } else {
                            Pattern pattern = C1736030vAU.LIZ;
                            String strLIZIZ = C1736010vAS.LIZIZ(C1736010vAS.LIZ(str3));
                            if (strLIZIZ != null && (set = C1736020vAT.LIZ) != null && set.contains(strLIZIZ)) {
                                String str4 = message.getExt().get("a:magic_effect_key");
                                if (str4 != null) {
                                    str2 = str4;
                                }
                                if (!TextUtils.isEmpty(str2) && (specialInfoLIZ = C1736020vAT.LIZ(str2, (zIsSelf = message.isSelf()), (z2 = ABImDiskOptimize.LIZIZ))) != null) {
                                    specialInfoLIZ.f = zIsSelf;
                                    specialInfoLIZ.h = C20456814uR.LIZIZ(message);
                                    final String strLIZ = C1736060vAX.LIZ(specialInfoLIZ, z2);
                                    C531270Klm.LJ(specialInfoLIZ.getName(), StringExtKt.isNotNullOrEmpty(strLIZ));
                                    if (strLIZ.length() == 0) {
                                        StringBuilder sb2 = StringBuilderCache.get();
                                        sb2.append("play error--->local file is not available.  path--->");
                                        sb2.append(C1736060vAX.LIZ(specialInfoLIZ, true));
                                        IMLog.LIZ(StringBuilderCache.release(sb2));
                                        C1736190vAk.LIZ(specialInfoLIZ.getName(), "videoPathNull", false);
                                        return null;
                                    }
                                    C1736190vAk.LIZ(specialInfoLIZ.getName(), null, true);
                                    C1711700uXF.LIZJ(message.getConversationId(), IndexType.SUC_INDEX, message.getOrderIndex());
                                    return new C1735970vAO(strLIZ, specialInfoLIZ, message) { // from class: X.0vAV
                                    };
                                }
                            }
                        }
                    }
                }
                return null;
            }

            @Override // X.InterfaceC1725130usu
            public final boolean LIZIZ(final Function2 callback, InterfaceC1725230ut4 interfaceC1725230ut4) {
                Intrinsics.checkNotNullParameter(callback, "callback");
                if (interfaceC1725230ut4 instanceof C1736040vAV) {
                    SpecialInfo specialInfo = ((C1735970vAO) interfaceC1725230ut4).LIZIZ;
                    if (specialInfo != null) {
                        ConcurrentHashSet<String> concurrentHashSet = MagicTextResourceDownloadManager.LIZ;
                        MagicTextResourceDownloadManager.LIZLLL(specialInfo, new Function2<Boolean, String, Unit>() { // from class: com.ss.android.ugc.aweme.im.business.chat.feature.fullscreenemoji.magicText.SpecialMagicTextHandler$tryDownloadPlaySource$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            /* JADX WARN: Multi-variable type inference failed */
                            {
                                super(2);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Unit invoke(Boolean bool, String str) {
                                callback.invoke(Boolean.valueOf(bool.booleanValue()), null);
                                return Unit.INSTANCE;
                            }
                        });
                        return true;
                    }
                    return true;
                }
                return false;
            }

            @Override // X.InterfaceC1725130usu
            public final void LJ(InterfaceC1725340utF<?> player, InterfaceC1725230ut4 source) {
                String uuid;
                boolean zLIZ;
                String str;
                String str2;
                Intrinsics.checkNotNullParameter(player, "player");
                Intrinsics.checkNotNullParameter(source, "source");
                if (source instanceof C1736040vAV) {
                    Set<String> set = this.LIZIZ;
                    C1735970vAO c1735970vAO = (C1735970vAO) source;
                    Message message = c1735970vAO.LIZJ;
                    if (message == null || (uuid = message.getUuid()) == null) {
                        uuid = "";
                    }
                    set.add(uuid);
                    SpecialInfo specialInfo = c1735970vAO.LIZIZ;
                    if (specialInfo == null) {
                        return;
                    }
                    Message message2 = c1735970vAO.LIZJ;
                    if (message2 != null) {
                        zLIZ = C1736080vAZ.LIZ(message2);
                    } else {
                        zLIZ = false;
                    }
                    String str3 = specialInfo.g;
                    boolean z = specialInfo.h;
                    boolean z2 = specialInfo.f;
                    InterfaceC559030LpS interfaceC559030LpSLIZLLL = C1866710yZG.LIZLLL();
                    if (z) {
                        str = "group";
                    } else {
                        str = "private";
                    }
                    C1849320y7D c1849320y7D = (C1849320y7D) interfaceC559030LpSLIZLLL;
                    c1849320y7D.LJJIFFI("chat_type", str);
                    c1849320y7D.LJJIFFI("effect_keyword", str3);
                    String str4 = ProfileManager.VERSION;
                    if (!zLIZ) {
                        str2 = "0";
                    } else {
                        str2 = ProfileManager.VERSION;
                    }
                    c1849320y7D.LJJIFFI("is_last_message", str2);
                    if (!z2) {
                        str4 = "0";
                    }
                    c1849320y7D.LJJIFFI("is_self", str4);
                    C1866710yZG.LJFF("im_effect_text_show", c1849320y7D.builder());
                }
            }
        });
        this.mStrategyHandlers.add(new C1711610uX6(this.mSessionInfo));
        List<InterfaceC1725130usu> list3 = this.mStrategyHandlers;
        final ListApi mListApi = getMListApi();
        final ListLogicApi mListLogicApi = getMListLogicApi();
        list3.add(new InterfaceC1725130usu(mListApi, mListLogicApi) { // from class: X.0vAb
            public final ListApi LIZ;
            public final ListLogicApi LIZIZ;
            public final List<InterfaceC1725130usu> LIZJ;

            @Override // X.InterfaceC1725130usu
            public final void LIZ(InterfaceC1725340utF<?> player, InterfaceC1725230ut4 interfaceC1725230ut4, boolean z) {
                Intrinsics.checkNotNullParameter(player, "player");
            }

            @Override // X.InterfaceC1725130usu
            public final int LIZJ() {
                return C1725190ut0.LIZ();
            }

            @Override // X.InterfaceC1725130usu
            public final InterfaceC1725230ut4 LIZLLL(InterfaceC1711580uX3 resourceTrigger) {
                C1725210ut2 c1725210ut2;
                List<Message> list4;
                Intrinsics.checkNotNullParameter(resourceTrigger, "resourceTrigger");
                if (!(resourceTrigger instanceof C1725210ut2) || (c1725210ut2 = (C1725210ut2) resourceTrigger) == null || (list4 = c1725210ut2.LIZ) == null || ((Number) InteractiveEmojiSwitchSettings.LIZ.getValue()).intValue() == 0 || list4.isEmpty()) {
                    return null;
                }
                Iterator it = ((ArrayList) this.LIZJ).iterator();
                while (it.hasNext()) {
                    InterfaceC1725230ut4 interfaceC1725230ut4LIZLLL = ((InterfaceC1725130usu) it.next()).LIZLLL(resourceTrigger);
                    if (interfaceC1725230ut4LIZLLL != null) {
                        return interfaceC1725230ut4LIZLLL;
                    }
                }
                return null;
            }

            @Override // X.InterfaceC1725130usu
            public final boolean LIZIZ(Function2 callback, InterfaceC1725230ut4 interfaceC1725230ut4) {
                Intrinsics.checkNotNullParameter(callback, "callback");
                Iterator it = ((ArrayList) this.LIZJ).iterator();
                while (it.hasNext()) {
                    if (((InterfaceC1725130usu) it.next()).LIZIZ(callback, interfaceC1725230ut4)) {
                        return true;
                    }
                }
                return false;
            }

            /* JADX WARN: Type inference failed for: r1v0, types: [X.0vAi] */
            /* JADX WARN: Type inference failed for: r1v1, types: [X.0vAi] */
            /* JADX WARN: Type inference failed for: r1v2, types: [X.0vAi] */
            /* JADX WARN: Type inference failed for: r2v0, types: [X.0vAj] */
            /* JADX WARN: Type inference failed for: r2v1, types: [X.0vAj] */
            /* JADX WARN: Type inference failed for: r2v2, types: [X.0vAj] */
            {
                this.LIZ = mListApi;
                this.LIZIZ = mListLogicApi;
                ArrayList arrayList = new ArrayList();
                final ArrayList arrayList2 = new ArrayList();
                arrayList2.add(new InterfaceC1736300vAv<Message>() { // from class: X.0vAq
                    @Override // X.InterfaceC1736300vAv
                    public final boolean LIZ() {
                        return false;
                    }

                    @Override // X.InterfaceC1736300vAv
                    public final boolean LIZIZ(List<? extends Message> messageList) {
                        Intrinsics.checkNotNullParameter(messageList, "messageList");
                        if (InteractiveEmojiSwitchSettings.LIZ(1)) {
                            return true;
                        }
                        return false;
                    }
                });
                arrayList2.add(new InterfaceC1736300vAv<Message>() { // from class: X.0vAl
                    @Override // X.InterfaceC1736300vAv
                    public final boolean LIZ() {
                        return false;
                    }

                    @Override // X.InterfaceC1736300vAv
                    public final boolean LIZIZ(List<? extends Message> messageList) {
                        Intrinsics.checkNotNullParameter(messageList, "messageList");
                        Iterator<T> it = messageList.iterator();
                        while (it.hasNext()) {
                            if (!C1735950vAM.LIZIZ((Message) it.next())) {
                                return false;
                            }
                        }
                        return true;
                    }
                });
                arrayList2.add(new InterfaceC1736300vAv<Message>() { // from class: X.0vAs
                    @Override // X.InterfaceC1736300vAv
                    public final boolean LIZ() {
                        return false;
                    }

                    @Override // X.InterfaceC1736300vAv
                    public final boolean LIZIZ(List<? extends Message> messageList) {
                        Intrinsics.checkNotNullParameter(messageList, "messageList");
                        return true;
                    }
                });
                arrayList2.add(new InterfaceC1736300vAv<Message>() { // from class: X.0vAh
                    @Override // X.InterfaceC1736300vAv
                    public final boolean LIZ() {
                        return false;
                    }

                    @Override // X.InterfaceC1736300vAv
                    public final boolean LIZIZ(List<? extends Message> messageList) {
                        Intrinsics.checkNotNullParameter(messageList, "messageList");
                        String conversationId = messageList.get(0).getConversationId();
                        long jLIZ = C1711700uXF.LIZ(conversationId, IndexType.CHECKED_INDEX);
                        long jLIZ2 = C1711700uXF.LIZ(conversationId, IndexType.CONTINUOUS_INDEX);
                        boolean z = false;
                        for (Message message : messageList) {
                            if (message.getOrderIndex() <= jLIZ2) {
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("MixMessageIndexChecker ");
                                sb.append(SpecialEmojiType.CONTINUOUS);
                                sb.append(" ,is continuous old msg");
                                IMLog.i("SpecialResManager", StringBuilderCache.release(sb));
                                return false;
                            }
                            if (message.getOrderIndex() > jLIZ) {
                                z = true;
                            }
                        }
                        if (!z) {
                            return false;
                        }
                        return true;
                    }
                });
                if (mListApi != null && mListLogicApi != null) {
                    arrayList2.add(new C1725360utH(mListApi, mListLogicApi) { // from class: X.0utI
                        @Override // X.C1725360utH, X.InterfaceC1736300vAv
                        public final boolean LIZIZ(List<? extends Message> messageList) {
                            Intrinsics.checkNotNullParameter(messageList, "messageList");
                            return LIZJ(messageList.get(0));
                        }

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(mListApi, mListLogicApi);
                            Intrinsics.checkNotNullParameter(mListApi, "listApi");
                            Intrinsics.checkNotNullParameter(mListLogicApi, "logicApi");
                        }
                    });
                }
                final ?? r2 = new InterfaceC1736290vAu<Message>() { // from class: X.0vAj
                    /* JADX WARN: Type inference failed for: r0v8, types: [X.0utL] */
                    @Override // X.InterfaceC1736290vAu
                    public final C1725400utL LIZ(SpecialEmojiType specialEmojiType, List messageList) {
                        Intrinsics.checkNotNullParameter(messageList, "messageList");
                        Intrinsics.checkNotNullParameter(specialEmojiType, "specialEmojiType");
                        String strLIZ = C1736440vB9.LIZ(specialEmojiType, CollectionsKt___CollectionsKt.toMutableList((Collection) messageList));
                        EmojiServiceProxy.get().LJJIL();
                        String strLJIIIIZZ = C1737240vCR.LIZ.LJIIIIZZ(strLIZ, ABImDiskOptimize.LIZIZ, true);
                        if (!TextUtils.isEmpty(strLIZ) && !TextUtils.isEmpty(strLJIIIIZZ)) {
                            C1736190vAk.LIZJ(true, specialEmojiType, strLIZ, null);
                            Intrinsics.checkNotNull(strLIZ);
                            return new InterfaceC1726320uup(strLIZ, strLJIIIIZZ) { // from class: X.0utL
                                public final String LIZ;
                                public final String LIZIZ;

                                public final Object[] LJFF() {
                                    return new Object[]{this.LIZ, this.LIZIZ};
                                }

                                public final boolean equals(Object obj) {
                                    if (this == obj) {
                                        return true;
                                    }
                                    if (obj instanceof C1725400utL) {
                                        return CheckNpe.checkEqual(((C1725400utL) obj).LJFF(), LJFF());
                                    }
                                    return false;
                                }

                                public final int hashCode() {
                                    return Objects.hash(LJFF());
                                }

                                public final String toString() {
                                    return CheckNpe.toStringFormat("VideoPlaySource:%s,%s", LJFF());
                                }

                                @Override // X.InterfaceC1726320uup
                                public final String LIZIZ() {
                                    return this.LIZ;
                                }

                                @Override // X.InterfaceC1725230ut4
                                public final PlaySourceRacePolicy LIZJ() {
                                    return PlaySourceRacePolicy.DISCARD;
                                }

                                @Override // X.InterfaceC1726320uup
                                public final String LIZLLL() {
                                    return this.LIZIZ;
                                }

                                @Override // X.InterfaceC1725230ut4
                                public final boolean LIZ() {
                                    return C1900090zR6.LIZ(C1743750vMw.LIZ(this.LIZIZ));
                                }

                                @Override // X.InterfaceC1725230ut4
                                public final boolean LJ(InterfaceC1725230ut4 playSource) {
                                    Intrinsics.checkNotNullParameter(playSource, "playSource");
                                    return false;
                                }

                                {
                                    Intrinsics.checkNotNullParameter(strLIZ, "videoName");
                                    Intrinsics.checkNotNullParameter(strLJIIIIZZ, "videoPath");
                                    this.LIZ = strLIZ;
                                    this.LIZIZ = strLJIIIIZZ;
                                }
                            };
                        }
                        C1736190vAk.LIZJ(false, specialEmojiType, strLIZ, strLJIIIIZZ);
                        return null;
                    }
                };
                final SpecialEmojiType specialEmojiType = SpecialEmojiType.CONTINUOUS;
                arrayList.add(new InterfaceC1725130usu(new InterfaceC1736310vAw<Message>(arrayList2, r2, specialEmojiType) { // from class: X.0vAi
                    public final List<InterfaceC1736300vAv<Message>> LIZ;
                    public final InterfaceC1736290vAu<Message> LIZIZ;
                    public final SpecialEmojiType LIZJ;

                    @Override // X.InterfaceC1736310vAw
                    public final InterfaceC1725230ut4 LIZ(List messageList) {
                        Intrinsics.checkNotNullParameter(messageList, "messageList");
                        Iterator<T> it = this.LIZ.iterator();
                        while (it.hasNext()) {
                            InterfaceC1736300vAv interfaceC1736300vAv = (InterfaceC1736300vAv) it.next();
                            if (!interfaceC1736300vAv.LIZ() && !interfaceC1736300vAv.LIZIZ(messageList)) {
                                return null;
                            }
                        }
                        return this.LIZIZ.LIZ(this.LIZJ, messageList);
                    }

                    {
                        Intrinsics.checkNotNullParameter(arrayList2, "checkers");
                        Intrinsics.checkNotNullParameter(r2, "resolver");
                        Intrinsics.checkNotNullParameter(specialEmojiType, "specialEmojiType");
                        this.LIZ = arrayList2;
                        this.LIZIZ = r2;
                        this.LIZJ = specialEmojiType;
                    }
                }) { // from class: X.0vAa
                    public final InterfaceC1736310vAw<Message> LIZ;

                    @Override // X.InterfaceC1725130usu
                    public final int LIZJ() {
                        return C1725190ut0.LIZ();
                    }

                    {
                        Intrinsics.checkNotNullParameter(combiner, "combiner");
                        this.LIZ = combiner;
                    }

                    @Override // X.InterfaceC1725130usu
                    public final InterfaceC1725230ut4 LIZLLL(InterfaceC1711580uX3 resourceTrigger) {
                        C1725210ut2 c1725210ut2;
                        List<Message> list4;
                        Message message;
                        Intrinsics.checkNotNullParameter(resourceTrigger, "resourceTrigger");
                        if (!(resourceTrigger instanceof C1725210ut2) || (c1725210ut2 = (C1725210ut2) resourceTrigger) == null || (list4 = c1725210ut2.LIZ) == null || (message = (Message) CollectionsKt___CollectionsKt.getOrNull(list4, 0)) == null) {
                            return null;
                        }
                        EmojiServiceProxy.get().LJJIL();
                        List<Relation> listLIZLLL = C1737240vCR.LIZ.LIZLLL(C1735950vAM.LIZ(message));
                        if (listLIZLLL == null || listLIZLLL.isEmpty()) {
                            return null;
                        }
                        Iterator<T> it = listLIZLLL.iterator();
                        while (it.hasNext()) {
                            int continuousShowCount = ((Relation) it.next()).getContinuousShowCount();
                            if (list4.size() >= continuousShowCount) {
                                SpecialEmojiType specialEmojiType2 = SpecialEmojiType.CONTINUOUS;
                                specialEmojiType2.setValue(continuousShowCount);
                                InterfaceC1725230ut4 interfaceC1725230ut4LIZ = this.LIZ.LIZ(list4.subList(0, continuousShowCount));
                                if (interfaceC1725230ut4LIZ != null && (interfaceC1725230ut4LIZ instanceof InterfaceC1726320uup)) {
                                    C1711700uXF.LIZJ(message.getConversationId(), IndexType.SUC_INDEX, message.getOrderIndex());
                                    C1711700uXF.LIZJ(message.getConversationId(), IndexType.CONTINUOUS_INDEX, message.getOrderIndex());
                                    return new C1735930vAK(message, (InterfaceC1726320uup) interfaceC1725230ut4LIZ, specialEmojiType2) { // from class: X.0vAL
                                        @Override // X.C1735930vAK, X.InterfaceC1725230ut4
                                        public final PlaySourceRacePolicy LIZJ() {
                                            return PlaySourceRacePolicy.InQueue;
                                        }

                                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                        {
                                            super(message, playSource, specialEmojiType2);
                                            Intrinsics.checkNotNullParameter(message, "message");
                                            Intrinsics.checkNotNullParameter(playSource, "playSource");
                                            Intrinsics.checkNotNullParameter(specialEmojiType2, "type");
                                        }
                                    };
                                }
                            }
                        }
                        return null;
                    }

                    @Override // X.InterfaceC1725130usu
                    public final void LJ(InterfaceC1725340utF<?> interfaceC1725340utF, InterfaceC1725230ut4 interfaceC1725230ut4) {
                        C1725190ut0.LIZIZ(interfaceC1725340utF, interfaceC1725230ut4);
                    }

                    @Override // X.InterfaceC1725130usu
                    public final boolean LIZIZ(Function2 callback, InterfaceC1725230ut4 interfaceC1725230ut4) {
                        Intrinsics.checkNotNullParameter(callback, "callback");
                        if (interfaceC1725230ut4 instanceof C1735940vAL) {
                            EmojiServiceProxy.get().LJJIL();
                            C1737240vCR.LIZ.LIZ(((C1735930vAK) interfaceC1725230ut4).LIZIZ(), new ALambdaS507S0200000_34(callback, (Function2<? super Boolean, ? super String, Unit>) interfaceC1725230ut4, (InterfaceC1725230ut4) 36));
                            return true;
                        }
                        return false;
                    }

                    @Override // X.InterfaceC1725130usu
                    public final void LIZ(InterfaceC1725340utF<?> player, InterfaceC1725230ut4 interfaceC1725230ut4, boolean z) {
                        Intrinsics.checkNotNullParameter(player, "player");
                    }
                });
                final ArrayList arrayList3 = new ArrayList();
                arrayList3.add(new InterfaceC1736300vAv<Message>() { // from class: X.0vAr
                    @Override // X.InterfaceC1736300vAv
                    public final boolean LIZ() {
                        return false;
                    }

                    @Override // X.InterfaceC1736300vAv
                    public final boolean LIZIZ(List<? extends Message> messageList) {
                        Intrinsics.checkNotNullParameter(messageList, "messageList");
                        if (!InteractiveEmojiSwitchSettings.LIZ(2)) {
                            return false;
                        }
                        return true;
                    }
                });
                arrayList3.add(new InterfaceC1736300vAv<Message>() { // from class: X.0vAl
                    @Override // X.InterfaceC1736300vAv
                    public final boolean LIZ() {
                        return false;
                    }

                    @Override // X.InterfaceC1736300vAv
                    public final boolean LIZIZ(List<? extends Message> messageList) {
                        Intrinsics.checkNotNullParameter(messageList, "messageList");
                        Iterator<T> it = messageList.iterator();
                        while (it.hasNext()) {
                            if (!C1735950vAM.LIZIZ((Message) it.next())) {
                                return false;
                            }
                        }
                        return true;
                    }
                });
                arrayList3.add(new InterfaceC1736300vAv<Message>() { // from class: X.0vAs
                    @Override // X.InterfaceC1736300vAv
                    public final boolean LIZ() {
                        return false;
                    }

                    @Override // X.InterfaceC1736300vAv
                    public final boolean LIZIZ(List<? extends Message> messageList) {
                        Intrinsics.checkNotNullParameter(messageList, "messageList");
                        return true;
                    }
                });
                arrayList3.add(new InterfaceC1736300vAv<Message>() { // from class: X.0vAe
                    @Override // X.InterfaceC1736300vAv
                    public final boolean LIZ() {
                        return Intrinsics.areEqual("play", "reply");
                    }

                    @Override // X.InterfaceC1736300vAv
                    public final boolean LIZIZ(List<? extends Message> messageList) {
                        Intrinsics.checkNotNullParameter(messageList, "messageList");
                        long jLIZ = C1711700uXF.LIZ(messageList.get(0).getConversationId(), IndexType.CHECKED_INDEX);
                        Iterator<T> it = messageList.iterator();
                        while (it.hasNext()) {
                            if (((Message) it.next()).getOrderIndex() <= jLIZ) {
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("MixMessageIndexChecker ");
                                sb.append(SpecialEmojiType.SINGLE);
                                sb.append(" ,is old msg");
                                IMLog.i("SpecialResManager", StringBuilderCache.release(sb));
                                return false;
                            }
                        }
                        return true;
                    }
                });
                if (mListApi != null && mListLogicApi != null) {
                    arrayList3.add(new C1725360utH(mListApi, mListLogicApi));
                }
                final ?? r22 = new InterfaceC1736290vAu<Message>() { // from class: X.0vAj
                    /* JADX WARN: Type inference failed for: r0v8, types: [X.0utL] */
                    @Override // X.InterfaceC1736290vAu
                    public final C1725400utL LIZ(SpecialEmojiType specialEmojiType2, List messageList) {
                        Intrinsics.checkNotNullParameter(messageList, "messageList");
                        Intrinsics.checkNotNullParameter(specialEmojiType2, "specialEmojiType");
                        String strLIZ = C1736440vB9.LIZ(specialEmojiType2, CollectionsKt___CollectionsKt.toMutableList((Collection) messageList));
                        EmojiServiceProxy.get().LJJIL();
                        String strLJIIIIZZ = C1737240vCR.LIZ.LJIIIIZZ(strLIZ, ABImDiskOptimize.LIZIZ, true);
                        if (!TextUtils.isEmpty(strLIZ) && !TextUtils.isEmpty(strLJIIIIZZ)) {
                            C1736190vAk.LIZJ(true, specialEmojiType2, strLIZ, null);
                            Intrinsics.checkNotNull(strLIZ);
                            return new InterfaceC1726320uup(strLIZ, strLJIIIIZZ) { // from class: X.0utL
                                public final String LIZ;
                                public final String LIZIZ;

                                public final Object[] LJFF() {
                                    return new Object[]{this.LIZ, this.LIZIZ};
                                }

                                public final boolean equals(Object obj) {
                                    if (this == obj) {
                                        return true;
                                    }
                                    if (obj instanceof C1725400utL) {
                                        return CheckNpe.checkEqual(((C1725400utL) obj).LJFF(), LJFF());
                                    }
                                    return false;
                                }

                                public final int hashCode() {
                                    return Objects.hash(LJFF());
                                }

                                public final String toString() {
                                    return CheckNpe.toStringFormat("VideoPlaySource:%s,%s", LJFF());
                                }

                                @Override // X.InterfaceC1726320uup
                                public final String LIZIZ() {
                                    return this.LIZ;
                                }

                                @Override // X.InterfaceC1725230ut4
                                public final PlaySourceRacePolicy LIZJ() {
                                    return PlaySourceRacePolicy.DISCARD;
                                }

                                @Override // X.InterfaceC1726320uup
                                public final String LIZLLL() {
                                    return this.LIZIZ;
                                }

                                @Override // X.InterfaceC1725230ut4
                                public final boolean LIZ() {
                                    return C1900090zR6.LIZ(C1743750vMw.LIZ(this.LIZIZ));
                                }

                                @Override // X.InterfaceC1725230ut4
                                public final boolean LJ(InterfaceC1725230ut4 playSource) {
                                    Intrinsics.checkNotNullParameter(playSource, "playSource");
                                    return false;
                                }

                                {
                                    Intrinsics.checkNotNullParameter(strLIZ, "videoName");
                                    Intrinsics.checkNotNullParameter(strLJIIIIZZ, "videoPath");
                                    this.LIZ = strLIZ;
                                    this.LIZIZ = strLJIIIIZZ;
                                }
                            };
                        }
                        C1736190vAk.LIZJ(false, specialEmojiType2, strLIZ, strLJIIIIZZ);
                        return null;
                    }
                };
                final SpecialEmojiType specialEmojiType2 = SpecialEmojiType.SINGLE;
                final ?? r1 = new InterfaceC1736310vAw<Message>(arrayList3, r22, specialEmojiType2) { // from class: X.0vAi
                    public final List<InterfaceC1736300vAv<Message>> LIZ;
                    public final InterfaceC1736290vAu<Message> LIZIZ;
                    public final SpecialEmojiType LIZJ;

                    @Override // X.InterfaceC1736310vAw
                    public final InterfaceC1725230ut4 LIZ(List messageList) {
                        Intrinsics.checkNotNullParameter(messageList, "messageList");
                        Iterator<T> it = this.LIZ.iterator();
                        while (it.hasNext()) {
                            InterfaceC1736300vAv interfaceC1736300vAv = (InterfaceC1736300vAv) it.next();
                            if (!interfaceC1736300vAv.LIZ() && !interfaceC1736300vAv.LIZIZ(messageList)) {
                                return null;
                            }
                        }
                        return this.LIZIZ.LIZ(this.LIZJ, messageList);
                    }

                    {
                        Intrinsics.checkNotNullParameter(arrayList3, "checkers");
                        Intrinsics.checkNotNullParameter(r22, "resolver");
                        Intrinsics.checkNotNullParameter(specialEmojiType2, "specialEmojiType");
                        this.LIZ = arrayList3;
                        this.LIZIZ = r22;
                        this.LIZJ = specialEmojiType2;
                    }
                };
                arrayList.add(new InterfaceC1725130usu(r1) { // from class: X.0vAd
                    public final InterfaceC1736310vAw<Message> LIZ;

                    @Override // X.InterfaceC1725130usu
                    public final int LIZJ() {
                        return C1725190ut0.LIZ();
                    }

                    {
                        Intrinsics.checkNotNullParameter(r1, "combiner");
                        this.LIZ = r1;
                    }

                    @Override // X.InterfaceC1725130usu
                    public final InterfaceC1725230ut4 LIZLLL(InterfaceC1711580uX3 resourceTrigger) {
                        C1725210ut2 c1725210ut2;
                        List<Message> list4;
                        Message message;
                        Intrinsics.checkNotNullParameter(resourceTrigger, "resourceTrigger");
                        if (!(resourceTrigger instanceof C1725210ut2) || (c1725210ut2 = (C1725210ut2) resourceTrigger) == null || (list4 = c1725210ut2.LIZ) == null || (message = (Message) CollectionsKt___CollectionsKt.getOrNull(list4, 0)) == null) {
                            return null;
                        }
                        InterfaceC1736310vAw<Message> interfaceC1736310vAw = this.LIZ;
                        ArrayList arrayList4 = new ArrayList();
                        arrayList4.add(message);
                        InterfaceC1725230ut4 interfaceC1725230ut4LIZ = interfaceC1736310vAw.LIZ(arrayList4);
                        if (interfaceC1725230ut4LIZ == null || !(interfaceC1725230ut4LIZ instanceof InterfaceC1726320uup)) {
                            return null;
                        }
                        C1711700uXF.LIZJ(message.getConversationId(), IndexType.SUC_INDEX, message.getOrderIndex());
                        return new C1735930vAK(message, (InterfaceC1726320uup) interfaceC1725230ut4LIZ, SpecialEmojiType.SINGLE);
                    }

                    @Override // X.InterfaceC1725130usu
                    public final void LJ(InterfaceC1725340utF<?> interfaceC1725340utF, InterfaceC1725230ut4 interfaceC1725230ut4) {
                        C1725190ut0.LIZIZ(interfaceC1725340utF, interfaceC1725230ut4);
                    }

                    @Override // X.InterfaceC1725130usu
                    public final boolean LIZIZ(Function2 callback, InterfaceC1725230ut4 interfaceC1725230ut4) {
                        Intrinsics.checkNotNullParameter(callback, "callback");
                        if (interfaceC1725230ut4 instanceof C1735930vAK) {
                            EmojiServiceProxy.get().LJJIL();
                            C1737240vCR.LIZ.LIZ(((C1735930vAK) interfaceC1725230ut4).LIZIZ(), new ALambdaS507S0200000_34(callback, (Function2<? super Boolean, ? super String, Unit>) interfaceC1725230ut4, (InterfaceC1725230ut4) 37));
                            return true;
                        }
                        return false;
                    }

                    @Override // X.InterfaceC1725130usu
                    public final void LIZ(InterfaceC1725340utF<?> player, InterfaceC1725230ut4 interfaceC1725230ut4, boolean z) {
                        Intrinsics.checkNotNullParameter(player, "player");
                    }
                });
                final ArrayList arrayList4 = new ArrayList();
                arrayList4.add(new InterfaceC1736300vAv<Message>() { // from class: X.0vAp
                    @Override // X.InterfaceC1736300vAv
                    public final boolean LIZ() {
                        return false;
                    }

                    @Override // X.InterfaceC1736300vAv
                    public final boolean LIZIZ(List<? extends Message> messageList) {
                        Intrinsics.checkNotNullParameter(messageList, "messageList");
                        return InteractiveEmojiSwitchSettings.LIZ(4);
                    }
                });
                arrayList4.add(new InterfaceC1736300vAv<Message>() { // from class: X.0vAl
                    @Override // X.InterfaceC1736300vAv
                    public final boolean LIZ() {
                        return false;
                    }

                    @Override // X.InterfaceC1736300vAv
                    public final boolean LIZIZ(List<? extends Message> messageList) {
                        Intrinsics.checkNotNullParameter(messageList, "messageList");
                        Iterator<T> it = messageList.iterator();
                        while (it.hasNext()) {
                            if (!C1735950vAM.LIZIZ((Message) it.next())) {
                                return false;
                            }
                        }
                        return true;
                    }
                });
                arrayList4.add(new InterfaceC1736300vAv<Message>() { // from class: X.0vAs
                    @Override // X.InterfaceC1736300vAv
                    public final boolean LIZ() {
                        return false;
                    }

                    @Override // X.InterfaceC1736300vAv
                    public final boolean LIZIZ(List<? extends Message> messageList) {
                        Intrinsics.checkNotNullParameter(messageList, "messageList");
                        return true;
                    }
                });
                arrayList4.add(new InterfaceC1736300vAv<Message>() { // from class: X.0vAf
                    @Override // X.InterfaceC1736300vAv
                    public final boolean LIZ() {
                        return false;
                    }

                    @Override // X.InterfaceC1736300vAv
                    public final boolean LIZIZ(List<? extends Message> messageList) {
                        Intrinsics.checkNotNullParameter(messageList, "messageList");
                        String conversationId = messageList.get(0).getConversationId();
                        long jLIZ = C1711700uXF.LIZ(conversationId, IndexType.CHECKED_INDEX);
                        long jLIZ2 = C1711700uXF.LIZ(conversationId, IndexType.COMBINE_INDEX);
                        long jLIZ3 = C1711700uXF.LIZ(conversationId, IndexType.CONTINUOUS_INDEX);
                        boolean z = false;
                        for (Message message : messageList) {
                            if (message.getOrderIndex() <= jLIZ3) {
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("MixMessageIndexChecker, ");
                                sb.append(SpecialEmojiType.COMBINE);
                                sb.append(" is continuous old msg");
                                IMLog.i("SpecialResManager", StringBuilderCache.release(sb));
                                return false;
                            }
                            if (message.getOrderIndex() <= jLIZ2) {
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append("MixMessageIndexChecker, ");
                                sb2.append(SpecialEmojiType.COMBINE);
                                sb2.append(" is combine old msg");
                                IMLog.i("SpecialResManager", StringBuilderCache.release(sb2));
                                return false;
                            }
                            if (message.getOrderIndex() > jLIZ) {
                                z = true;
                            }
                        }
                        if (!z) {
                            return false;
                        }
                        return true;
                    }
                });
                if (mListApi != null && mListLogicApi != null) {
                    arrayList4.add(new C1725360utH(mListApi, mListLogicApi));
                }
                final ?? r23 = new InterfaceC1736290vAu<Message>() { // from class: X.0vAj
                    /* JADX WARN: Type inference failed for: r0v8, types: [X.0utL] */
                    @Override // X.InterfaceC1736290vAu
                    public final C1725400utL LIZ(SpecialEmojiType specialEmojiType22, List messageList) {
                        Intrinsics.checkNotNullParameter(messageList, "messageList");
                        Intrinsics.checkNotNullParameter(specialEmojiType22, "specialEmojiType");
                        String strLIZ = C1736440vB9.LIZ(specialEmojiType22, CollectionsKt___CollectionsKt.toMutableList((Collection) messageList));
                        EmojiServiceProxy.get().LJJIL();
                        String strLJIIIIZZ = C1737240vCR.LIZ.LJIIIIZZ(strLIZ, ABImDiskOptimize.LIZIZ, true);
                        if (!TextUtils.isEmpty(strLIZ) && !TextUtils.isEmpty(strLJIIIIZZ)) {
                            C1736190vAk.LIZJ(true, specialEmojiType22, strLIZ, null);
                            Intrinsics.checkNotNull(strLIZ);
                            return new InterfaceC1726320uup(strLIZ, strLJIIIIZZ) { // from class: X.0utL
                                public final String LIZ;
                                public final String LIZIZ;

                                public final Object[] LJFF() {
                                    return new Object[]{this.LIZ, this.LIZIZ};
                                }

                                public final boolean equals(Object obj) {
                                    if (this == obj) {
                                        return true;
                                    }
                                    if (obj instanceof C1725400utL) {
                                        return CheckNpe.checkEqual(((C1725400utL) obj).LJFF(), LJFF());
                                    }
                                    return false;
                                }

                                public final int hashCode() {
                                    return Objects.hash(LJFF());
                                }

                                public final String toString() {
                                    return CheckNpe.toStringFormat("VideoPlaySource:%s,%s", LJFF());
                                }

                                @Override // X.InterfaceC1726320uup
                                public final String LIZIZ() {
                                    return this.LIZ;
                                }

                                @Override // X.InterfaceC1725230ut4
                                public final PlaySourceRacePolicy LIZJ() {
                                    return PlaySourceRacePolicy.DISCARD;
                                }

                                @Override // X.InterfaceC1726320uup
                                public final String LIZLLL() {
                                    return this.LIZIZ;
                                }

                                @Override // X.InterfaceC1725230ut4
                                public final boolean LIZ() {
                                    return C1900090zR6.LIZ(C1743750vMw.LIZ(this.LIZIZ));
                                }

                                @Override // X.InterfaceC1725230ut4
                                public final boolean LJ(InterfaceC1725230ut4 playSource) {
                                    Intrinsics.checkNotNullParameter(playSource, "playSource");
                                    return false;
                                }

                                {
                                    Intrinsics.checkNotNullParameter(strLIZ, "videoName");
                                    Intrinsics.checkNotNullParameter(strLJIIIIZZ, "videoPath");
                                    this.LIZ = strLIZ;
                                    this.LIZIZ = strLJIIIIZZ;
                                }
                            };
                        }
                        C1736190vAk.LIZJ(false, specialEmojiType22, strLIZ, strLJIIIIZZ);
                        return null;
                    }
                };
                final SpecialEmojiType specialEmojiType3 = SpecialEmojiType.COMBINE;
                final ?? r12 = new InterfaceC1736310vAw<Message>(arrayList4, r23, specialEmojiType3) { // from class: X.0vAi
                    public final List<InterfaceC1736300vAv<Message>> LIZ;
                    public final InterfaceC1736290vAu<Message> LIZIZ;
                    public final SpecialEmojiType LIZJ;

                    @Override // X.InterfaceC1736310vAw
                    public final InterfaceC1725230ut4 LIZ(List messageList) {
                        Intrinsics.checkNotNullParameter(messageList, "messageList");
                        Iterator<T> it = this.LIZ.iterator();
                        while (it.hasNext()) {
                            InterfaceC1736300vAv interfaceC1736300vAv = (InterfaceC1736300vAv) it.next();
                            if (!interfaceC1736300vAv.LIZ() && !interfaceC1736300vAv.LIZIZ(messageList)) {
                                return null;
                            }
                        }
                        return this.LIZIZ.LIZ(this.LIZJ, messageList);
                    }

                    {
                        Intrinsics.checkNotNullParameter(arrayList4, "checkers");
                        Intrinsics.checkNotNullParameter(r23, "resolver");
                        Intrinsics.checkNotNullParameter(specialEmojiType3, "specialEmojiType");
                        this.LIZ = arrayList4;
                        this.LIZIZ = r23;
                        this.LIZJ = specialEmojiType3;
                    }
                };
                arrayList.add(new InterfaceC1725130usu(r12) { // from class: X.0vAc
                    public final InterfaceC1736310vAw<Message> LIZ;

                    @Override // X.InterfaceC1725130usu
                    public final int LIZJ() {
                        return C1725190ut0.LIZ();
                    }

                    {
                        Intrinsics.checkNotNullParameter(r12, "combiner");
                        this.LIZ = r12;
                    }

                    @Override // X.InterfaceC1725130usu
                    public final InterfaceC1725230ut4 LIZLLL(InterfaceC1711580uX3 resourceTrigger) {
                        C1725210ut2 c1725210ut2;
                        List<Message> list4;
                        Intrinsics.checkNotNullParameter(resourceTrigger, "resourceTrigger");
                        if (!(resourceTrigger instanceof C1725210ut2) || (c1725210ut2 = (C1725210ut2) resourceTrigger) == null || (list4 = c1725210ut2.LIZ) == null || list4.size() < 2) {
                            return null;
                        }
                        Message message = list4.get(0);
                        Message message2 = list4.get(1);
                        InterfaceC1736310vAw<Message> interfaceC1736310vAw = this.LIZ;
                        ArrayList arrayList5 = new ArrayList();
                        arrayList5.add(message2);
                        arrayList5.add(message);
                        InterfaceC1725230ut4 interfaceC1725230ut4LIZ = interfaceC1736310vAw.LIZ(arrayList5);
                        if (interfaceC1725230ut4LIZ == null || !(interfaceC1725230ut4LIZ instanceof InterfaceC1726320uup)) {
                            return null;
                        }
                        C1711700uXF.LIZJ(message.getConversationId(), IndexType.SUC_INDEX, message.getOrderIndex());
                        C1711700uXF.LIZJ(message.getConversationId(), IndexType.COMBINE_INDEX, message.getOrderIndex());
                        return new C1735930vAK(message, (InterfaceC1726320uup) interfaceC1725230ut4LIZ, SpecialEmojiType.COMBINE);
                    }

                    @Override // X.InterfaceC1725130usu
                    public final void LJ(InterfaceC1725340utF<?> interfaceC1725340utF, InterfaceC1725230ut4 interfaceC1725230ut4) {
                        C1725190ut0.LIZIZ(interfaceC1725340utF, interfaceC1725230ut4);
                    }

                    @Override // X.InterfaceC1725130usu
                    public final boolean LIZIZ(Function2 callback, InterfaceC1725230ut4 interfaceC1725230ut4) {
                        Intrinsics.checkNotNullParameter(callback, "callback");
                        if (interfaceC1725230ut4 instanceof C1735930vAK) {
                            EmojiServiceProxy.get().LJJIL();
                            C1737240vCR.LIZ.LIZ(((C1735930vAK) interfaceC1725230ut4).LIZIZ(), new ALambdaS507S0200000_34(callback, (Function2<? super Boolean, ? super String, Unit>) interfaceC1725230ut4, (InterfaceC1725230ut4) 35));
                            return true;
                        }
                        return false;
                    }

                    @Override // X.InterfaceC1725130usu
                    public final void LIZ(InterfaceC1725340utF<?> player, InterfaceC1725230ut4 interfaceC1725230ut4, boolean z) {
                        Intrinsics.checkNotNullParameter(player, "player");
                    }
                });
                this.LIZJ = arrayList;
            }

            @Override // X.InterfaceC1725130usu
            public final void LJ(InterfaceC1725340utF<?> player, InterfaceC1725230ut4 source) {
                boolean zLIZ;
                boolean zBooleanValue;
                String str;
                String uid;
                Intrinsics.checkNotNullParameter(player, "player");
                Intrinsics.checkNotNullParameter(source, "source");
                if (source instanceof C1735930vAK) {
                    C1735930vAK c1735930vAK = (C1735930vAK) source;
                    SpecialEmojiType specialEmojiType = c1735930vAK.LIZJ;
                    Message message = c1735930vAK.LIZ;
                    String strLIZIZ = c1735930vAK.LIZIZ();
                    Message message2 = c1735930vAK.LIZ;
                    int i = 0;
                    if (message2 != null) {
                        zLIZ = C1736080vAZ.LIZ(message2);
                    } else {
                        zLIZ = false;
                    }
                    if (c1735930vAK.LIZ != null) {
                        KProperty<Object>[] kPropertyArr = C1736080vAZ.LIZ;
                        C1736620vBR c1736620vBR = C1736080vAZ.LIZJ;
                        KProperty<Object> property = C1736080vAZ.LIZ[1];
                        c1736620vBR.getClass();
                        Intrinsics.checkNotNullParameter(property, "property");
                        zBooleanValue = Boolean.valueOf(c1736620vBR.a).booleanValue();
                    } else {
                        zBooleanValue = false;
                    }
                    if (message != null && specialEmojiType != null) {
                        C1735960vAN c1735960vANLIZ = C1735950vAM.LIZ(message);
                        if (c1735960vANLIZ == null || (str = c1735960vANLIZ.LIZ) == null) {
                            str = "";
                        }
                        int i2 = C1736210vAm.LIZ[specialEmojiType.ordinal()];
                        if (i2 != 1) {
                            i = 2;
                            if (i2 != 2) {
                                if (i2 != 3) {
                                    return;
                                }
                            } else {
                                i = 1;
                            }
                        }
                        User userLIZIZ = C0FQE.LIZIZ();
                        if (userLIZIZ != null) {
                            uid = userLIZIZ.getUid();
                        } else {
                            uid = null;
                        }
                        C1848800y6N.LJJLIIIJLJLI(uid, str, message.getConversationId(), strLIZIZ, String.valueOf(i), C20456814uR.LIZIZ(message), zLIZ, zBooleanValue);
                    }
                }
            }
        });
        if ((IMResourceManager.LJII() || (((resourceConfig = IMResourceManager.LIZLLL) != null && (listLJJLIIJ = resourceConfig.LJJLIIJ()) != null && C1748690vUu.LIZIZ(listLJJLIIJ)) || IMResourceManager.LJIIIZ())) && C1723450uqC.LIZ().LJII(this.mSessionInfo.getConversationId()) != null) {
            this.mStrategyHandlers.add(new InterfaceC1725130usu() { // from class: X.0um2
                public long LIZ = -1;

                @Override // X.InterfaceC1725130usu
                public final int LIZJ() {
                    return C1725190ut0.LIZ();
                }

                @Override // X.InterfaceC1725130usu
                public final InterfaceC1725230ut4 LIZLLL(InterfaceC1711580uX3 resourceTrigger) {
                    C1725210ut2 c1725210ut2;
                    List<Message> list4;
                    Message message;
                    TextContent textContent;
                    KeywordAnimate keywordAnimateLJ;
                    Intrinsics.checkNotNullParameter(resourceTrigger, "resourceTrigger");
                    if (!(resourceTrigger instanceof C1725210ut2) || (c1725210ut2 = (C1725210ut2) resourceTrigger) == null || (list4 = c1725210ut2.LIZ) == null || (message = (Message) CollectionsKt___CollectionsKt.getOrNull(list4, 0)) == null || message.getOrderIndex() <= this.LIZ) {
                        return null;
                    }
                    this.LIZ = message.getOrderIndex();
                    for (Message message2 : list4) {
                        if (message2.getMsgType() == 7) {
                            BaseContent baseContentLIZ = C576640Mcl.LIZ(message2);
                            if ((baseContentLIZ instanceof TextContent) && (textContent = (TextContent) baseContentLIZ) != null && (keywordAnimateLJ = IMResourceManager.LJ(textContent.getText())) != null) {
                                keywordAnimateLJ.l = message2.isSelf();
                                return new C1720880um3(keywordAnimateLJ);
                            }
                        }
                    }
                    return null;
                }

                @Override // X.InterfaceC1725130usu
                public final void LJ(InterfaceC1725340utF<?> interfaceC1725340utF, InterfaceC1725230ut4 interfaceC1725230ut4) {
                    C1725190ut0.LIZIZ(interfaceC1725340utF, interfaceC1725230ut4);
                }

                @Override // X.InterfaceC1725130usu
                public final boolean LIZIZ(Function2 callback, InterfaceC1725230ut4 interfaceC1725230ut4) {
                    Intrinsics.checkNotNullParameter(callback, "callback");
                    return false;
                }

                @Override // X.InterfaceC1725130usu
                public final void LIZ(InterfaceC1725340utF<?> player, InterfaceC1725230ut4 interfaceC1725230ut4, boolean z) {
                    Intrinsics.checkNotNullParameter(player, "player");
                }
            });
        }
        List<InterfaceC1725130usu> list4 = this.mStrategyHandlers;
        final SessionInfo sessionInfo3 = this.mSessionInfo;
        list4.add(new InterfaceC1725130usu(sessionInfo3) { // from class: X.0utA
            @Override // X.InterfaceC1725130usu
            public final void LIZ(InterfaceC1725340utF<?> player, InterfaceC1725230ut4 interfaceC1725230ut4, boolean z) {
                Intrinsics.checkNotNullParameter(player, "player");
            }

            @Override // X.InterfaceC1725130usu
            public final void LJ(InterfaceC1725340utF<?> player, InterfaceC1725230ut4 source) {
                Intrinsics.checkNotNullParameter(player, "player");
                Intrinsics.checkNotNullParameter(source, "source");
            }

            @Override // X.InterfaceC1725130usu
            public final int LIZJ() {
                return ResourceTriggerType.CONVERSATION.getValue();
            }

            {
                Intrinsics.checkNotNullParameter(sessionInfo3, "sessionInfo");
            }

            public static boolean LJFF(Long l) {
                if (l != null) {
                    l.longValue();
                    if (C1752220vab.LIZ(C539460Kyz.LIZ()) == C1752220vab.LIZ(l.longValue())) {
                        return true;
                    }
                    return false;
                }
                return false;
            }

            /* JADX WARN: Code restructure failed: missing block: B:68:0x015f, code lost:
            
                if (r10 != false) goto L49;
             */
            @Override // X.InterfaceC1725130usu
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final X.InterfaceC1725230ut4 LIZLLL(X.InterfaceC1711580uX3 r17) throws java.lang.NumberFormatException {
                /*
                    Method dump skipped, instructions count: 468
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1725290utA.LIZLLL(X.0uX3):X.0ut4");
            }

            @Override // X.InterfaceC1725130usu
            public final boolean LIZIZ(Function2 callback, InterfaceC1725230ut4 interfaceC1725230ut4) {
                Intrinsics.checkNotNullParameter(callback, "callback");
                if (interfaceC1725230ut4 instanceof C1725280ut9) {
                    C1736990vC2 c1736990vC2 = CommonResourceManager.LIZ;
                    CommonResourceManager.LIZIZ(((C1725280ut9) interfaceC1725230ut4).LIZIZ, CommonResourceManager.SceneFrom.SCENE_STRATEGY.getValue(), null);
                    return true;
                }
                return false;
            }
        });
        if (checkIncentiveChatFeature()) {
            this.mStrategyHandlers.add(new IncentiveAnimationHandler(this.mSessionInfo, getIncentiveAnimatorListener()));
        }
        if (DanmuEmojiSetting.LIZ().getEnablePlayAnim() == 1) {
            List<InterfaceC1725130usu> list5 = this.mStrategyHandlers;
            final ListApi mListApi2 = getMListApi();
            final ListLogicApi mListLogicApi2 = getMListLogicApi();
            list5.add(new InterfaceC1725130usu(mListApi2, mListLogicApi2) { // from class: X.0usg
                public final ListApi LIZ;
                public final ListLogicApi LIZIZ;

                @Override // X.InterfaceC1725130usu
                public final int LIZJ() {
                    return C1725190ut0.LIZ();
                }

                @Override // X.InterfaceC1725130usu
                public final InterfaceC1725230ut4 LIZLLL(InterfaceC1711580uX3 resourceTrigger) {
                    C1725210ut2 c1725210ut2;
                    List<Message> list6;
                    Intrinsics.checkNotNullParameter(resourceTrigger, "resourceTrigger");
                    boolean z = true;
                    if (DanmuEmojiSetting.LIZ().getEnablePlayAnim() != 1) {
                        DanmuEmojiUtil.LJIIL("switch disable");
                        return null;
                    }
                    if ((resourceTrigger instanceof C1725210ut2) && (c1725210ut2 = (C1725210ut2) resourceTrigger) != null && (list6 = c1725210ut2.LIZ) != null) {
                        if (list6.isEmpty()) {
                            DanmuEmojiUtil.LJIIL("messageList.isEmpty()");
                            return null;
                        }
                        Message message = (Message) CollectionsKt___CollectionsKt.getOrNull(list6, 0);
                        if (message == null) {
                            DanmuEmojiUtil.LJIIL("lastMessage is null");
                            return null;
                        }
                        String conversationId = message.getConversationId();
                        IndexType indexType = IndexType.DANMU_CHECKED_INDEX;
                        long jLIZ = C1711700uXF.LIZ(conversationId, indexType);
                        if (message.getOrderIndex() <= jLIZ) {
                            int i = DanmuEmojiUtil.LIZ;
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("old msg, id: ");
                            sb.append(message.getMsgId());
                            sb.append(", orderIndex: ");
                            sb.append(message.getOrderIndex());
                            sb.append(", lastCheckEmojiIndex: ");
                            sb.append(jLIZ);
                            DanmuEmojiUtil.LJIIL(StringBuilderCache.release(sb));
                            return null;
                        }
                        if (!CommonExtKt.LJJI(message)) {
                            DanmuEmojiUtil.LJIIL("lastMessage is not danmuEmojiMessage");
                            return null;
                        }
                        if (!DanmuEmojiUtil.LIZ(conversationId)) {
                            DanmuEmojiUtil.LJIIL("disable play animation");
                            return null;
                        }
                        boolean zAreEqual = Intrinsics.areEqual(message.getLocalExtValue("ext_danmu_emoji_force_show_anim"), ProfileManager.VERSION);
                        ListApi listApi = this.LIZ;
                        ListLogicApi listLogicApi = this.LIZIZ;
                        if (listApi == null) {
                            DanmuEmojiUtil.LJIIL("listApi is null");
                        } else if (listLogicApi == null) {
                            DanmuEmojiUtil.LJIIL("listLogicApi is null");
                        } else {
                            int iFindFirstVisibleItemPositionInScreen = listApi.findFirstVisibleItemPositionInScreen();
                            int iFindLastVisibleItemPositionInScreen = listApi.findLastVisibleItemPositionInScreen();
                            int sizeInAdapter = listLogicApi.getSizeInAdapter();
                            int messagePositionInAdapter = listLogicApi.getMessagePositionInAdapter(message);
                            if (messagePositionInAdapter < (sizeInAdapter - iFindLastVisibleItemPositionInScreen) - 1 || messagePositionInAdapter > (sizeInAdapter - iFindFirstVisibleItemPositionInScreen) - 1) {
                                z = false;
                            }
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("isMsgInScreen ");
                            sb2.append(z);
                            sb2.append(' ');
                            sb2.append(iFindFirstVisibleItemPositionInScreen);
                            sb2.append(' ');
                            sb2.append(iFindLastVisibleItemPositionInScreen);
                            sb2.append(' ');
                            sb2.append(sizeInAdapter);
                            sb2.append(' ');
                            sb2.append(messagePositionInAdapter);
                            DanmuEmojiUtil.LJIIL(StringBuilderCache.release(sb2));
                            if (z) {
                                if (zAreEqual) {
                                }
                                C1711700uXF.LIZJ(message.getConversationId(), indexType, message.getOrderIndex());
                                StringBuilder sb3 = StringBuilderCache.get();
                                sb3.append("recordIndex, id: ");
                                sb3.append(message.getMsgId());
                                sb3.append(", orderIndex: ");
                                sb3.append(message.getOrderIndex());
                                DanmuEmojiUtil.LJIIL(StringBuilderCache.release(sb3));
                                return new C1725010usi(message);
                            }
                            DanmuEmojiUtil.LJIIL("forceShowAnim");
                            message.addLocalExt("ext_danmu_emoji_force_show_anim", "0");
                            C1711700uXF.LIZJ(message.getConversationId(), indexType, message.getOrderIndex());
                            StringBuilder sb32 = StringBuilderCache.get();
                            sb32.append("recordIndex, id: ");
                            sb32.append(message.getMsgId());
                            sb32.append(", orderIndex: ");
                            sb32.append(message.getOrderIndex());
                            DanmuEmojiUtil.LJIIL(StringBuilderCache.release(sb32));
                            return new C1725010usi(message);
                        }
                        if (!zAreEqual) {
                            DanmuEmojiUtil.LJIIL("msg not in screen");
                            return null;
                        }
                        DanmuEmojiUtil.LJIIL("forceShowAnim");
                        message.addLocalExt("ext_danmu_emoji_force_show_anim", "0");
                        C1711700uXF.LIZJ(message.getConversationId(), indexType, message.getOrderIndex());
                        StringBuilder sb322 = StringBuilderCache.get();
                        sb322.append("recordIndex, id: ");
                        sb322.append(message.getMsgId());
                        sb322.append(", orderIndex: ");
                        sb322.append(message.getOrderIndex());
                        DanmuEmojiUtil.LJIIL(StringBuilderCache.release(sb322));
                        return new C1725010usi(message);
                    }
                    DanmuEmojiUtil.LJIIL("messageList is null");
                    return null;
                }

                {
                    this.LIZ = mListApi2;
                    this.LIZIZ = mListLogicApi2;
                }

                @Override // X.InterfaceC1725130usu
                public final boolean LIZIZ(Function2 callback, InterfaceC1725230ut4 interfaceC1725230ut4) {
                    Intrinsics.checkNotNullParameter(callback, "callback");
                    return false;
                }

                @Override // X.InterfaceC1725130usu
                public final void LJ(InterfaceC1725340utF<?> player, InterfaceC1725230ut4 source) {
                    Intrinsics.checkNotNullParameter(player, "player");
                    Intrinsics.checkNotNullParameter(source, "source");
                    C1725190ut0.LIZIZ(player, source);
                }

                @Override // X.InterfaceC1725130usu
                public final void LIZ(InterfaceC1725340utF<?> player, InterfaceC1725230ut4 interfaceC1725230ut4, boolean z) {
                    Intrinsics.checkNotNullParameter(player, "player");
                }
            });
        }
        if (C1725410utM.LIZ.LJ(this.mSessionInfo.getConversationId(), true, !this.mSessionInfo.isSingleChat())) {
            this.mStrategyHandlers.add(new TickleMsgHandler(this.mSessionInfo, getMListApi(), getMListLogicApi(), getInjectionAware()));
            List<InterfaceC1725130usu> list6 = this.mStrategyHandlers;
            final SessionInfo sessionInfo4 = this.mSessionInfo;
            list6.add(new InterfaceC1725130usu(sessionInfo4) { // from class: X.0usw
                @Override // X.InterfaceC1725130usu
                public final void LIZ(InterfaceC1725340utF<?> player, InterfaceC1725230ut4 interfaceC1725230ut4, boolean z) {
                    Intrinsics.checkNotNullParameter(player, "player");
                }

                @Override // X.InterfaceC1725130usu
                public final void LJ(InterfaceC1725340utF<?> player, InterfaceC1725230ut4 source) {
                    Intrinsics.checkNotNullParameter(player, "player");
                    Intrinsics.checkNotNullParameter(source, "source");
                }

                @Override // X.InterfaceC1725130usu
                public final int LIZJ() {
                    return ResourceTriggerType.TICKLE_MANUAL.getValue();
                }

                {
                    Intrinsics.checkNotNullParameter(sessionInfo4, "sessionInfo");
                }

                @Override // X.InterfaceC1725130usu
                public final InterfaceC1725230ut4 LIZLLL(InterfaceC1711580uX3 resourceTrigger) {
                    C1725220ut3 c1725220ut3;
                    C1725470utS c1725470utS;
                    Intrinsics.checkNotNullParameter(resourceTrigger, "resourceTrigger");
                    if (!(resourceTrigger instanceof C1725220ut3) || (c1725220ut3 = (C1725220ut3) resourceTrigger) == null || (c1725470utS = c1725220ut3.LIZ) == null) {
                        return null;
                    }
                    return new C1725270ut8(c1725470utS);
                }

                @Override // X.InterfaceC1725130usu
                public final boolean LIZIZ(Function2 callback, InterfaceC1725230ut4 interfaceC1725230ut4) {
                    Intrinsics.checkNotNullParameter(callback, "callback");
                    return TickleMsgHandlerKt.LIZ(interfaceC1725230ut4, "TickleManualHandler", callback);
                }
            });
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.fullscreenemoji.InteractiveLogicApi
    public void play(InterfaceC1725230ut4 playSource) {
        Intrinsics.checkNotNullParameter(playSource, "playSource");
        getInteractiveCommonLogic().LIZLLL(playSource);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void observeChatList(Observer<C1716060ueH> observer) {
        getMListLogicApi().getListUpdateLiveEvent().observe((LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null), observer);
        if ((observer instanceof RecyclerView.OnScrollListener) && observer != 0) {
            getMListApi().addOnScrollListener((RecyclerView.OnScrollListener) observer);
        }
    }

    private final void observeConversation(C1725020usj c1725020usj) {
        MutableLiveData<C1710510uVK> mutableLiveData;
        ConversationInfoServiceLogic conversationInfo = getConversationInfo();
        if (conversationInfo != null && (mutableLiveData = conversationInfo.h) != null) {
            mutableLiveData.observe((LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null), new C0K05(new ALambdaS918S0100000_34(c1725020usj, 231)));
        }
    }

    private final void observeIncentive(C1725030usk c1725030usk) {
        MutableLiveData<C1855830yHi> mutableLiveData;
        IncentiveChatServiceLogic incentiveServiceLogic = getIncentiveServiceLogic();
        if (incentiveServiceLogic != null && (mutableLiveData = incentiveServiceLogic.f) != null) {
            mutableLiveData.observe((LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null), new C0K05(new ALambdaS918S0100000_34(c1725030usk, 232)));
        }
    }

    private final void observeTickle(C1725070uso c1725070uso) {
        MutableLiveData<C1725470utS> mutableLiveData;
        TickleServiceLogic tickleServiceLogic = getTickleServiceLogic();
        if (tickleServiceLogic != null && (mutableLiveData = tickleServiceLogic.c) != null) {
            mutableLiveData.observe((LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null), new C0K05(new ALambdaS918S0100000_34(c1725070uso, 233)));
        }
    }

    public final void setLogView(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        for (InterfaceC1725130usu interfaceC1725130usu : this.mStrategyHandlers) {
            if (interfaceC1725130usu instanceof C1725160usx) {
                ((C1725160usx) interfaceC1725130usu).LIZIZ = view;
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InteractiveLogic(InjectionAware injectionAware) {
        super(injectionAware);
        Intrinsics.checkNotNullParameter(injectionAware, "injectionAware");
        this.mListApi$delegate = getInjectionAware().LJIIIZ(this, ListApi.class, null);
        this.mListLogicApi$delegate = getInjectionAware().LJIIIZ(this, ListLogicApi.class, null);
        SessionInfo sessionInfo = (SessionInfo) getInjectionAware().get(SessionInfo.class, null);
        this.mSessionInfo = sessionInfo;
        this.conversationInfo$delegate = getInjectionAware().LJI(this, ConversationInfoServiceLogic.class, null);
        this.incentiveServiceLogic$delegate = getInjectionAware().LJI(this, IncentiveChatServiceLogic.class, null);
        this.tickleServiceLogic$delegate = getInjectionAware().LJI(this, TickleServiceLogic.class, null);
        this.titleApi$delegate = getInjectionAware().LJI(this, TitleLogicApi.class, null);
        ArrayList arrayList = new ArrayList();
        this.mStrategyHandlers = arrayList;
        MutableLiveData<InterfaceC1725230ut4> mutableLiveData = new MutableLiveData<>();
        this.mPlayEvent = mutableLiveData;
        this.interactiveAnimStatusLiveData = new MutableLiveData<>();
        this.interactiveCommonLogic = new C1725140usv(sessionInfo, arrayList, mutableLiveData, ABIMWidgetContinuesChat.LIZLLL ? getInteractiveAnimStatusLiveData() : null);
    }

    public final void handlePlayerStarted(InterfaceC1725340utF<?> player, InterfaceC1725230ut4 source) {
        Intrinsics.checkNotNullParameter(player, "player");
        Intrinsics.checkNotNullParameter(source, "source");
        List<Long> list = ImDropMonitor.LIZ;
        this.event = ImDropMonitor.LJI("210");
        C1725140usv interactiveCommonLogic = getInteractiveCommonLogic();
        interactiveCommonLogic.getClass();
        interactiveCommonLogic.LJIIIIZZ = player;
        interactiveCommonLogic.LJII = true;
        interactiveCommonLogic.LJIIIZ = source;
        Iterator<T> it = interactiveCommonLogic.LIZIZ.iterator();
        while (it.hasNext()) {
            ((InterfaceC1725130usu) it.next()).LJ(player, source);
        }
    }

    public final void handlePlayerStopped(InterfaceC1725340utF<?> player, boolean z) {
        Intrinsics.checkNotNullParameter(player, "player");
        C1725140usv interactiveCommonLogic = getInteractiveCommonLogic();
        interactiveCommonLogic.getClass();
        interactiveCommonLogic.LJIIIIZZ = null;
        interactiveCommonLogic.LJII = false;
        Iterator<T> it = interactiveCommonLogic.LIZIZ.iterator();
        while (it.hasNext()) {
            ((InterfaceC1725130usu) it.next()).LIZ(player, interactiveCommonLogic.LJIIIZ, z);
        }
        interactiveCommonLogic.LJIIIZ = null;
        if (interactiveCommonLogic.LJ.size() > 0) {
            interactiveCommonLogic.LIZJ.postValue(interactiveCommonLogic.LJ.remove(0));
        }
        C1738210vE0 c1738210vE0 = this.event;
        if (c1738210vE0 != null) {
            c1738210vE0.LIZJ = System.nanoTime();
        }
        this.event = null;
    }
}
