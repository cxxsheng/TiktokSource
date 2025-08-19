package com.ss.android.ugc.aweme.im.business.chat.feature.b2c.pigeondaren.topbar;

import X.C1726060uuP;
import X.C1750190vXK;
import X.C1750240vXP;
import X.C1866710yZG;
import Y.AObjectS171S0100000_34;
import androidx.lifecycle.LifecycleOwner;
import com.ss.android.ugc.aweme.im.abtest.ImToPigeonRollbackSetting;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.rips.service.AbsEnterChatRequestServiceLogic;
import com.ss.android.ugc.aweme.im.sdk.utils.IMKevaConfig;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.rips.InjectionAware;
import com.ss.android.ugc.aweme.rips.PriorityLogic;
import com.ss.android.ugc.aweme.utils.DateUtils;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.AFLambdaS392S0000000_34;
import kotlin.jvm.internal.ALambdaS865S0100000_34;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;

/* loaded from: classes29.dex */
public final class PigeonGuideTopBarLogic extends PriorityLogic<C1750240vXP> {
    public static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    public final ReadOnlyProperty enterChatServiceLogic$delegate;
    public final SessionInfo sessionInfo;
    public final Lazy toUserId$delegate;

    private final AbsEnterChatRequestServiceLogic getEnterChatServiceLogic() {
        return (AbsEnterChatRequestServiceLogic) this.enterChatServiceLogic$delegate.getValue(this, $$delegatedProperties[0]);
    }

    private final String getToUserId() {
        return (String) this.toUserId$delegate.getValue();
    }

    @Override // com.ss.android.ugc.aweme.rips.BasicPriorityLogic, X.InterfaceC1723540uqL
    public void performHide() {
        setState(AFLambdaS392S0000000_34.get$arr$(33));
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(PigeonGuideTopBarLogic.class, "enterChatServiceLogic", "getEnterChatServiceLogic()Lcom/ss/android/ugc/aweme/im/sdk/chat/rips/service/AbsEnterChatRequestServiceLogic;", 0);
        Reflection.property1(propertyReference1Impl);
        $$delegatedProperties = new KProperty[]{propertyReference1Impl};
    }

    @Override // com.ss.android.ugc.aweme.rips.BasicRipsLogic, X.InterfaceC1738350vEE
    public void onCreate() {
        AbsEnterChatRequestServiceLogic enterChatServiceLogic;
        super.onCreate();
        requestToHide();
        if (canShow() && (enterChatServiceLogic = getEnterChatServiceLogic()) != null) {
            enterChatServiceLogic.LJIIZILJ((LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null), new AObjectS171S0100000_34(this, 6));
        }
    }

    @Override // com.ss.android.ugc.aweme.rips.BasicPriorityLogic, X.InterfaceC1723540uqL
    public void performShow() {
        setState(AFLambdaS392S0000000_34.get$arr$(34));
        recordShowTime();
        String toUserId = getToUserId();
        HashMap map = new HashMap();
        map.put("banner_type", "influencer_ecom_service_guide");
        map.put("to_user_id", toUserId);
        C1866710yZG.LJFF("chat_banner_show", map);
    }

    private final void recordShowTime() {
        String conversationId = this.sessionInfo.getConversationId();
        long jCurrentTimeMillis = System.currentTimeMillis();
        IMKevaConfig.Companion.getClass();
        Map<String, List<Long>> pigeonGuideTopBarShowTime = C1750190vXK.LIZ().getPigeonGuideTopBarShowTime();
        if (pigeonGuideTopBarShowTime == null) {
            pigeonGuideTopBarShowTime = MapsKt__MapsKt.emptyMap();
        }
        Map<String, ? extends List<Long>> mutableMap = MapsKt__MapsKt.toMutableMap(pigeonGuideTopBarShowTime);
        List listEmptyList = (List) mutableMap.get(conversationId);
        if (listEmptyList == null) {
            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        List mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) listEmptyList);
        mutableList.add(Long.valueOf(jCurrentTimeMillis));
        mutableMap.put(conversationId, CollectionsKt___CollectionsKt.takeLast(mutableList, 2));
        C1750190vXK.LIZ().setPigeonGuideTopBarShowTime(mutableMap);
    }

    public final void handleClickClose() {
        String conversationId = this.sessionInfo.getConversationId();
        long jCurrentTimeMillis = System.currentTimeMillis();
        IMKevaConfig.Companion.getClass();
        Map<String, Long> pigeonGuideTopBarCloseTime = C1750190vXK.LIZ().getPigeonGuideTopBarCloseTime();
        if (pigeonGuideTopBarCloseTime == null) {
            pigeonGuideTopBarCloseTime = MapsKt__MapsKt.emptyMap();
        }
        Map<String, Long> mutableMap = MapsKt__MapsKt.toMutableMap(pigeonGuideTopBarCloseTime);
        mutableMap.put(conversationId, Long.valueOf(jCurrentTimeMillis));
        C1750190vXK.LIZ().setPigeonGuideTopBarCloseTime(mutableMap);
        clearShowTime(conversationId);
        requestToHide();
        String toUserId = getToUserId();
        HashMap map = new HashMap();
        map.put("click_type", "close");
        map.put("banner_type", "influencer_ecom_service_guide");
        map.put("to_user_id", toUserId);
        C1866710yZG.LJFF("chat_banner_click", map);
    }

    public final boolean canShow() {
        boolean z;
        List<Long> list;
        Long l;
        Long l2;
        if (((Number) ImToPigeonRollbackSetting.LIZ.getValue()).intValue() == 1) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            IMLog2.LJIIJ(IMModuleTag.IM_TO_PIGEON, "PigeonGuideTopBarLogic_canShow canNotShow due to exp", null);
            return false;
        }
        String conversationId = this.sessionInfo.getConversationId();
        IMKevaConfig.Companion.getClass();
        Map<String, Long> pigeonGuideTopBarCloseTime = C1750190vXK.LIZ().getPigeonGuideTopBarCloseTime();
        if (pigeonGuideTopBarCloseTime != null && (l2 = pigeonGuideTopBarCloseTime.get(conversationId)) != null && DateUtils.isSameDay(l2.longValue())) {
            IMLog2.LJIIJ(IMModuleTag.IM_TO_PIGEON, "PigeonGuideTopBarLogic_canShow canNotShow due to close", null);
            return false;
        }
        Map<String, Long> pigeonGuideTopBarClickTime = C1750190vXK.LIZ().getPigeonGuideTopBarClickTime();
        if (pigeonGuideTopBarClickTime != null && (l = pigeonGuideTopBarClickTime.get(conversationId)) != null && DateUtils.isSameDay(l.longValue())) {
            IMLog2.LJIIJ(IMModuleTag.IM_TO_PIGEON, "PigeonGuideTopBarLogic_canShow canNotShow due to click", null);
            return false;
        }
        Map<String, List<Long>> pigeonGuideTopBarShowTime = C1750190vXK.LIZ().getPigeonGuideTopBarShowTime();
        if (pigeonGuideTopBarShowTime == null || (list = pigeonGuideTopBarShowTime.get(conversationId)) == null || list.size() < 2 || !DateUtils.isSameDay(list.get(0).longValue()) || !DateUtils.isSameDay(list.get(1).longValue())) {
            return true;
        }
        IMLog2.LJIIJ(IMModuleTag.IM_TO_PIGEON, "PigeonGuideTopBarLogic_canShow canNotShow due to show", null);
        return false;
    }

    private final void clearShowTime(String str) {
        Map mutableMap;
        IMKevaConfig.Companion.getClass();
        Map<String, List<Long>> pigeonGuideTopBarShowTime = C1750190vXK.LIZ().getPigeonGuideTopBarShowTime();
        if (pigeonGuideTopBarShowTime != null && (mutableMap = MapsKt__MapsKt.toMutableMap(pigeonGuideTopBarShowTime)) != null) {
            mutableMap.put(str, CollectionsKt__CollectionsKt.emptyList());
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PigeonGuideTopBarLogic(InjectionAware injectionAware) {
        super(injectionAware);
        Intrinsics.checkNotNullParameter(injectionAware, "injectionAware");
        this.sessionInfo = (SessionInfo) getInjectionAware().get(SessionInfo.class, null);
        this.enterChatServiceLogic$delegate = getInjectionAware().LJI(this, AbsEnterChatRequestServiceLogic.class, null);
        this.toUserId$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(this, 182));
    }

    public final void handleClickBtn(String schema) {
        Intrinsics.checkNotNullParameter(schema, "schema");
        if (schema.length() == 0) {
            return;
        }
        String conversationId = this.sessionInfo.getConversationId();
        long jCurrentTimeMillis = System.currentTimeMillis();
        IMKevaConfig.Companion.getClass();
        Map<String, Long> pigeonGuideTopBarClickTime = C1750190vXK.LIZ().getPigeonGuideTopBarClickTime();
        if (pigeonGuideTopBarClickTime == null) {
            pigeonGuideTopBarClickTime = MapsKt__MapsKt.emptyMap();
        }
        Map<String, Long> mutableMap = MapsKt__MapsKt.toMutableMap(pigeonGuideTopBarClickTime);
        mutableMap.put(conversationId, Long.valueOf(jCurrentTimeMillis));
        C1750190vXK.LIZ().setPigeonGuideTopBarClickTime(mutableMap);
        clearShowTime(conversationId);
        requestToHide();
        C1726060uuP.LIZJ(schema, "conversation_top", "smart_router");
        String toUserId = getToUserId();
        HashMap map = new HashMap();
        map.put("click_type", "detail");
        map.put("banner_type", "influencer_ecom_service_guide");
        map.put("to_user_id", toUserId);
        C1866710yZG.LJFF("chat_banner_click", map);
    }
}
