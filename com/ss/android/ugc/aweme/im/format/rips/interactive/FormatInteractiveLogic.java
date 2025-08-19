package com.ss.android.ugc.aweme.im.format.rips.interactive;

import X.C1709400uTX;
import X.C1711590uX4;
import X.C1711610uX6;
import X.C1723450uqC;
import X.C1725140usv;
import X.C504740Jk5;
import X.InterfaceC1725130usu;
import X.InterfaceC1725230ut4;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.Message;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.emoji.service.EmojiServiceProxy;
import com.ss.android.ugc.aweme.im.abtest.ABIMWidgetContinuesChat;
import com.ss.android.ugc.aweme.im.business.chat.feature.fullscreenemoji.IndexType;
import com.ss.android.ugc.aweme.im.business.chat.feature.fullscreenemoji.InteractiveLogic;
import com.ss.android.ugc.aweme.im.format.chatroom.FormatPlayServiceLogic;
import com.ss.android.ugc.aweme.im.format.log.FormatLoggerServiceLogic;
import com.ss.android.ugc.aweme.im.format.model.FormatRoom;
import com.ss.android.ugc.aweme.im.format.rips.interactive.FormatInteractiveEmojiDelayTimeSettings;
import com.ss.android.ugc.aweme.im.format.rips.interactive.FormatMagicTextSettings;
import com.ss.android.ugc.aweme.im.sdk.abtest.ABImDiskOptimize;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.TextContent;
import com.ss.android.ugc.aweme.im.service.utils.IMExtensionsKt;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.rips.InjectionAware;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.xiaomi.mipush.sdk.PushMessageHelper;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS507S0200000_34;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import org.greenrobot.eventbus.Subscribe;

/* loaded from: classes29.dex */
public final class FormatInteractiveLogic extends InteractiveLogic {
    public static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    public final ReadOnlyProperty formatLoggerServiceLogic$delegate;
    public final ReadOnlyProperty formatPlayServiceLogic$delegate;
    public final C1711590uX4 interactiveCommonLogic;
    public long readedIndex;

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.fullscreenemoji.InteractiveLogic
    public C1711590uX4 getInteractiveCommonLogic() {
        return this.interactiveCommonLogic;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.fullscreenemoji.InteractiveLogic, com.ss.android.ugc.aweme.rips.BasicRipsLogic, X.InterfaceC1738350vEE
    public void onCreate() {
        super.onCreate();
        EventBusWrapper.register(this);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.fullscreenemoji.InteractiveLogic, com.ss.android.ugc.aweme.rips.BasicRipsLogic
    public void onDestroy() {
        super.onDestroy();
        EventBusWrapper.unregister(this);
    }

    private final FormatLoggerServiceLogic getFormatLoggerServiceLogic() {
        return (FormatLoggerServiceLogic) this.formatLoggerServiceLogic$delegate.getValue(this, $$delegatedProperties[1]);
    }

    private final FormatPlayServiceLogic getFormatPlayServiceLogic() {
        return (FormatPlayServiceLogic) this.formatPlayServiceLogic$delegate.getValue(this, $$delegatedProperties[0]);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(FormatInteractiveLogic.class, "formatPlayServiceLogic", "getFormatPlayServiceLogic()Lcom/ss/android/ugc/aweme/im/format/chatroom/FormatPlayServiceLogic;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(FormatInteractiveLogic.class, "formatLoggerServiceLogic", "getFormatLoggerServiceLogic()Lcom/ss/android/ugc/aweme/im/format/log/FormatLoggerServiceLogic;", 0);
        Reflection.property1(propertyReference1Impl2);
        $$delegatedProperties = new KProperty[]{propertyReference1Impl, propertyReference1Impl2};
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.fullscreenemoji.InteractiveLogic
    public void initHandlers() {
        long readIndex;
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(getMSessionInfo().getConversationId());
        if (conversationLJII != null) {
            readIndex = conversationLJII.getReadIndex();
        } else {
            readIndex = 0;
        }
        this.readedIndex = readIndex;
        List<InterfaceC1725130usu> mStrategyHandlers = getMStrategyHandlers();
        final SessionInfo mSessionInfo = getMSessionInfo();
        final long j = this.readedIndex;
        mStrategyHandlers.add(new C1711610uX6(mSessionInfo, j) { // from class: X.0uX2
            public final long LIZIZ;

            @Override // X.C1711610uX6
            public final boolean LJFF(Message message) {
                Intrinsics.checkNotNullParameter(message, "message");
                if (super.LJFF(message) && message.getIndex() > this.LIZIZ) {
                    return true;
                }
                return false;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(mSessionInfo);
                Intrinsics.checkNotNullParameter(mSessionInfo, "sessionInfo");
                this.LIZIZ = j;
            }

            @Override // X.C1711610uX6, X.InterfaceC1725130usu
            public final void LJ(InterfaceC1725340utF<?> player, InterfaceC1725230ut4 source) {
                Intrinsics.checkNotNullParameter(player, "player");
                Intrinsics.checkNotNullParameter(source, "source");
                if (source instanceof C1711690uXE) {
                    C1711690uXE c1711690uXE = (C1711690uXE) source;
                    c1711690uXE.LIZ.addLocalExt("ext_anim_played", ProfileManager.VERSION);
                    IMLog2.LJIIJ(IMModuleTag.FORMAT, "FormatMsgExtAnimHandler onPlayerStart ", null);
                    C1736770vBg.LJJII(c1711690uXE.LIZ);
                    EventBusWrapper.post(new C504740Jk5(c1711690uXE.LIZ, c1711690uXE.LIZJ));
                }
            }
        });
        List<InterfaceC1725130usu> mStrategyHandlers2 = getMStrategyHandlers();
        final FormatPlayServiceLogic formatPlayServiceLogic = getFormatPlayServiceLogic();
        final FormatLoggerServiceLogic formatLoggerServiceLogic = getFormatLoggerServiceLogic();
        final long j2 = this.readedIndex;
        mStrategyHandlers2.add(new InterfaceC1725130usu(formatPlayServiceLogic, formatLoggerServiceLogic, j2) { // from class: X.0uX1
            public final FormatPlayServiceLogic LIZ;
            public final FormatLoggerServiceLogic LIZIZ;
            public final long LIZJ;

            @Override // X.InterfaceC1725130usu
            public final int LIZJ() {
                return C1725190ut0.LIZ();
            }

            public static Pair LJFF(Message message) {
                BaseContent baseContentLIZ = C576640Mcl.LIZ(message);
                if ((baseContentLIZ instanceof TextContent) && message.isSelf()) {
                    String query = ((TextContent) baseContentLIZ).getText();
                    C409200FuN c409200FuN = FormatMagicTextSettings.LIZ;
                    Intrinsics.checkNotNull(query);
                    Intrinsics.checkNotNullParameter(query, "query");
                    try {
                        for (Map.Entry<String, String> entry : ((C409200FuN) FormatMagicTextSettings.LIZIZ.getValue()).LIZ().entrySet()) {
                            MatchResult matchResultFind$default = Regex.find$default(new Regex(entry.getKey()), query, 0, 2, null);
                            if (matchResultFind$default != null) {
                                return new Pair(entry.getValue(), matchResultFind$default.getValue());
                            }
                        }
                        return new Pair(null, null);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.for.ri.int5.FormatMagicTextSettings", "getMatchResult", "java/lang/Throwable", ProfileManager.VERSION);
                        Object objCreateFailure = ResultKt.createFailure(th);
                        Result.m1866constructorimpl(objCreateFailure);
                        Result.m1872isFailureimpl(objCreateFailure);
                        return new Pair(null, null);
                    }
                }
                return new Pair(null, null);
            }

            @Override // X.InterfaceC1725130usu
            public final InterfaceC1725230ut4 LIZLLL(InterfaceC1711580uX3 resourceTrigger) {
                C1725210ut2 c1725210ut2;
                List<Message> list;
                String newYearSfxSwitch;
                InterfaceC1162704Zy<FormatRoom> interfaceC1162704ZyKl1;
                FormatRoom value;
                FormatRoom.Extra extra;
                Intrinsics.checkNotNullParameter(resourceTrigger, "resourceTrigger");
                if ((resourceTrigger instanceof C1725210ut2) && (c1725210ut2 = (C1725210ut2) resourceTrigger) != null && (list = c1725210ut2.LIZ) != null) {
                    for (Message message : list) {
                        if (message.getOrderIndex() <= C1711700uXF.LIZ(message.getConversationId(), IndexType.CHECKED_INDEX)) {
                            return null;
                        }
                        if (Intrinsics.areEqual(message.getLocalExt().get("ext_anim_played"), ProfileManager.VERSION)) {
                            IMLog2.LIZJ(IMModuleTag.FORMAT, "FormatMagicTextHandler msg already played");
                        } else {
                            C1711350uWg c1711350uWg = this.LIZ.e;
                            if (c1711350uWg != null && (interfaceC1162704ZyKl1 = c1711350uWg.kl1()) != null && (value = interfaceC1162704ZyKl1.getValue()) != null && (extra = value.getExtra()) != null) {
                                newYearSfxSwitch = extra.getNewYearSfxSwitch();
                            } else {
                                newYearSfxSwitch = null;
                            }
                            boolean zAreEqual = Intrinsics.areEqual(newYearSfxSwitch, "true");
                            if (IMExtensionsKt.isNonNullOrEmpty((String) LJFF(message).getFirst()) && zAreEqual && (message.getMsgId() == 0 || (message.getMsgId() != 0 && message.getIndex() > this.LIZJ))) {
                                Pair pairLJFF = LJFF(message);
                                String str = (String) pairLJFF.getFirst();
                                String str2 = (String) pairLJFF.getSecond();
                                CharSequence charSequence = (CharSequence) pairLJFF.getFirst();
                                if (charSequence != null && charSequence.length() != 0) {
                                    EmojiServiceProxy.get().LJJIL();
                                    String strLJIIIIZZ = C1737240vCR.LIZ.LJIIIIZZ(str, ABImDiskOptimize.LIZIZ, true);
                                    C1711700uXF.LIZJ(message.getConversationId(), IndexType.SUC_INDEX, message.getOrderIndex());
                                    return new C1711680uXD(message, str, str2, strLJIIIIZZ);
                                }
                            }
                        }
                    }
                }
                return null;
            }

            @Override // X.InterfaceC1725130usu
            public final boolean LIZIZ(Function2 callback, InterfaceC1725230ut4 interfaceC1725230ut4) {
                Intrinsics.checkNotNullParameter(callback, "callback");
                if (interfaceC1725230ut4 instanceof C1711680uXD) {
                    EmojiServiceProxy.get().LJJIL();
                    C1737240vCR.LIZ.LIZ(((C1711680uXD) interfaceC1725230ut4).LIZIZ(), new ALambdaS507S0200000_34(callback, (Function2<? super Boolean, ? super String, Unit>) interfaceC1725230ut4, (InterfaceC1725230ut4) 92));
                    return true;
                }
                return false;
            }

            @Override // X.InterfaceC1725130usu
            public final void LJ(InterfaceC1725340utF<?> player, InterfaceC1725230ut4 source) {
                Intrinsics.checkNotNullParameter(player, "player");
                Intrinsics.checkNotNullParameter(source, "source");
                if (source instanceof C1711680uXD) {
                    C1711680uXD c1711680uXD = (C1711680uXD) source;
                    Message message = c1711680uXD.LIZ;
                    message.addLocalExt("ext_anim_played", ProfileManager.VERSION);
                    IMLog2.LJIIJ(IMModuleTag.FORMAT, "FormatMagicTextHandler onPlayerStart ", null);
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    linkedHashMap.put("req_id", C1709400uTX.LJIIIZ(message));
                    linkedHashMap.put("message_id", String.valueOf(message.getMsgId()));
                    linkedHashMap.put("message_method", C1709400uTX.LJII(message));
                    linkedHashMap.put(PushMessageHelper.MESSAGE_TYPE, C1709400uTX.LJIIIIZZ(message));
                    linkedHashMap.put("effect_trigger_type", "query_keyword");
                    String str = c1711680uXD.LIZJ;
                    String str2 = "";
                    if (str == null) {
                        str = "";
                    }
                    linkedHashMap.put("effect_trigger_keyword", str);
                    String str3 = c1711680uXD.LIZIZ;
                    if (str3 != null) {
                        str2 = str3;
                    }
                    linkedHashMap.put("effect_source_name", str2);
                    HashMap<String, String> mapLJFF = C1709400uTX.LJFF(message);
                    if (mapLJFF != null) {
                        for (Map.Entry<String, String> entry : mapLJFF.entrySet()) {
                            linkedHashMap.put(entry.getKey(), entry.getValue());
                        }
                    }
                    this.LIZIZ.LJIJ("format_effect_show", linkedHashMap);
                }
            }

            @Override // X.InterfaceC1725130usu
            public final void LIZ(InterfaceC1725340utF<?> player, InterfaceC1725230ut4 interfaceC1725230ut4, boolean z) {
                Intrinsics.checkNotNullParameter(player, "player");
            }

            {
                Intrinsics.checkNotNullParameter(formatPlayServiceLogic, "playServiceLogic");
                Intrinsics.checkNotNullParameter(formatLoggerServiceLogic, "loggerServiceLogic");
                this.LIZ = formatPlayServiceLogic;
                this.LIZIZ = formatLoggerServiceLogic;
                this.LIZJ = j2;
            }
        });
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r4v0, types: [X.0uX4] */
    public FormatInteractiveLogic(InjectionAware injectionAware) {
        super(injectionAware);
        Intrinsics.checkNotNullParameter(injectionAware, "injectionAware");
        this.formatPlayServiceLogic$delegate = getInjectionAware().LJIIIZ(this, FormatPlayServiceLogic.class, null);
        this.formatLoggerServiceLogic$delegate = getInjectionAware().LJIIIZ(this, FormatLoggerServiceLogic.class, null);
        final SessionInfo mSessionInfo = getMSessionInfo();
        final List<InterfaceC1725130usu> mStrategyHandlers = getMStrategyHandlers();
        final MutableLiveData<InterfaceC1725230ut4> mPlayEvent = getMPlayEvent();
        final MutableLiveData<Boolean> interactiveAnimStatusLiveData = ABIMWidgetContinuesChat.LIZLLL ? getInteractiveAnimStatusLiveData() : null;
        this.interactiveCommonLogic = new C1725140usv(mSessionInfo, mStrategyHandlers, mPlayEvent, interactiveAnimStatusLiveData) { // from class: X.0uX4
            public final long LJIIL;

            @Override // X.C1725140usv
            public final long LIZJ() {
                return this.LJIIL;
            }

            @Override // X.C1725140usv
            public final void LJ(Message message) {
                Intrinsics.checkNotNullParameter(message, "message");
                Integer numLJII = C1708980uSr.LJII(message);
                if (numLJII == null || numLJII.intValue() == 2 || message.isSelf()) {
                    C1711700uXF.LIZJ(this.LIZ.getConversationId(), IndexType.CHECKED_INDEX, message.getOrderIndex());
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(mSessionInfo, mStrategyHandlers, mPlayEvent, interactiveAnimStatusLiveData);
                Intrinsics.checkNotNullParameter(mSessionInfo, "mSessionInfo");
                Intrinsics.checkNotNullParameter(mStrategyHandlers, "mStrategyHandlers");
                Intrinsics.checkNotNullParameter(mPlayEvent, "mPlayEvent");
                Lazy lazy = FormatInteractiveEmojiDelayTimeSettings.LIZ;
                this.LJIIL = ((Number) FormatInteractiveEmojiDelayTimeSettings.LIZ.getValue()).longValue();
            }
        };
    }

    @Subscribe
    public final void onReceiveMsgExtEffectEvent(C504740Jk5 event) {
        Intrinsics.checkNotNullParameter(event, "event");
        Message message = event.LIZ;
        String str = message.getExt().get("a:effect_trigger_keyword");
        String str2 = "";
        if (str == null) {
            str = "";
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("req_id", C1709400uTX.LJIIIZ(message));
        linkedHashMap.put("message_id", String.valueOf(message.getMsgId()));
        linkedHashMap.put("message_method", C1709400uTX.LJII(message));
        linkedHashMap.put(PushMessageHelper.MESSAGE_TYPE, C1709400uTX.LJIIIIZZ(message));
        linkedHashMap.put("effect_trigger_type", "response_keyword");
        linkedHashMap.put("effect_trigger_keyword", str);
        String str3 = event.LIZIZ;
        if (str3 != null) {
            str2 = str3;
        }
        linkedHashMap.put("effect_source_name", str2);
        HashMap<String, String> mapLJFF = C1709400uTX.LJFF(message);
        if (mapLJFF != null) {
            for (Map.Entry<String, String> entry : mapLJFF.entrySet()) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        getFormatLoggerServiceLogic().LJIJ("format_effect_show", linkedHashMap);
    }
}
