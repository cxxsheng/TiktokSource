package com.ss.android.ugc.aweme.im.streak.pet.widget;

import X.AbstractC1747980vTl;
import X.C0FXG;
import X.C15NB;
import X.C15NF;
import X.C1723450uqC;
import X.C1747500vSz;
import X.C1747580vT7;
import X.C1747630vTC;
import X.C1747730vTM;
import X.C1747820vTV;
import X.C1747830vTW;
import X.C1747880vTb;
import X.C1748100vTx;
import X.C1748600vUl;
import X.C1755000vf5;
import X.C20553215Nv;
import X.C558860LpB;
import X.C970260bFN;
import X.InterfaceC1748030vTq;
import X.InterfaceC1748040vTr;
import Y.ACallableS1S2200000_12;
import Y.AObjectS171S0100000_34;
import Y.AObserverS264S0100000_34;
import android.content.Context;
import androidx.lifecycle.LifecycleOwner;
import bolts.Task;
import com.bytedance.ies.xbridge.event.Event;
import com.bytedance.ies.xbridge.event.EventCenter;
import com.bytedance.ies.xbridge.model.collections.defaultimpl.DefaultXReadableMapImpl;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.im.business.chat.feature.at.ISingleChatAtApi;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.panel.PanelApi;
import com.ss.android.ugc.aweme.im.business.chat.feature.tickle.logic.TickleServiceLogic;
import com.ss.android.ugc.aweme.im.business.chat.feature.title.foundation.ExtensionsKt;
import com.ss.android.ugc.aweme.im.business.chat.root.ChatRoomState;
import com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.ChatPadServiceLogic;
import com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.ChatRoomStateServiceLogic;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.im.streak.StreakDataFinder;
import com.ss.android.ugc.aweme.im.streak.core.model.repo.StreakDataRepository;
import com.ss.android.ugc.aweme.im.streak.experiment.IMPetAnrOpt;
import com.ss.android.ugc.aweme.im.streak.pet.util.track.PetElfReportManager;
import com.ss.android.ugc.aweme.im.streak.pet.util.track.PetElfWidgetMobUtils;
import com.ss.android.ugc.aweme.im.streak.pet.widget.FloatingViewState;
import com.ss.android.ugc.aweme.im.streak.pet.widget.SinglePetElfLogic;
import com.ss.android.ugc.aweme.im.streak.settings.IMAchieveAddPetWidgetGuideExp;
import com.ss.android.ugc.aweme.im.streak.widget.ImStreakPetWidgetGuideHelper;
import com.ss.android.ugc.aweme.rips.InjectionAware;
import com.ss.android.ugc.aweme.utils.ConcurrentHashSet;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.xiaomi.mipush.sdk.Constants;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.jvm.internal.AFLambdaS392S0000000_34;
import kotlin.jvm.internal.ALambdaS159S1100000_34;
import kotlin.jvm.internal.ALambdaS865S0100000_34;
import kotlin.jvm.internal.ALambdaS918S0100000_34;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes29.dex */
public final class SinglePetElfLogic extends C1747580vT7 implements InterfaceC1748030vTq {
    public static final /* synthetic */ KProperty<Object>[] r;
    public final C1747880vTb b;
    public final SessionInfo c;
    public final ReadOnlyProperty d;
    public final ReadOnlyProperty e;
    public final ReadOnlyProperty f;
    public final ReadOnlyProperty g;
    public final ReadOnlyProperty h;
    public Conversation i;
    public final C1747630vTC j;
    public String k;
    public String l;

    /* renamed from: m, reason: collision with root package name */
    public volatile boolean f10902m;
    public boolean n;
    public final TransmitHandler o;
    public final SinglePetElfLogic$dataUpdateListener$1 p;
    public boolean q;

    @Override // X.C1747580vT7
    public final void LIZJ() {
        this.n = true;
        String conversationId = this.c.getConversationId();
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        PetElfReportManager.LIZIZ(conversationId);
        IMLog2.LIZ(IMModuleTag.STREAK_PET, "zyh ttt PetElfLogic onResume", null);
    }

    @Override // X.InterfaceC1748030vTq
    public final AbstractC1747980vTl LIZ() {
        boolean zBooleanValue;
        Context context = (Context) this.a.get(Context.class, null);
        Boolean bool = (Boolean) this.a.LIZ(Boolean.class, "halfMode");
        if (bool != null) {
            zBooleanValue = bool.booleanValue();
        } else {
            zBooleanValue = false;
        }
        return new PetFloatingWindow(context, zBooleanValue, (TickleServiceLogic) this.g.getValue(this, r[3]));
    }

    @Override // X.C1747580vT7
    public final void LIZLLL() {
        C970260bFN c970260bFN;
        AbstractC1747980vTl abstractC1747980vTl = this.b.LIZIZ;
        if (abstractC1747980vTl != null) {
            abstractC1747980vTl.LJIILL(false, false, true);
        }
        if (this.n) {
            FloatingViewState value = this.b.LIZLLL.getValue();
            if (value != null) {
                c970260bFN = value.LIZIZ;
            } else {
                c970260bFN = null;
            }
            LJFF(c970260bFN, "resume");
        }
        this.n = false;
        PetElfReportManager.LJII(this.c.getConversationId());
        IMLog2.LIZ(IMModuleTag.STREAK_PET, "zyh ttt PetElfLogic onResume", null);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(SinglePetElfLogic.class, "panelApi", "getPanelApi()Lcom/ss/android/ugc/aweme/im/business/chat/feature/input/panel/PanelApi;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(SinglePetElfLogic.class, "chatPadServiceLogic", "getChatPadServiceLogic()Lcom/ss/android/ugc/aweme/im/business/chat/root/servicelogic/ChatPadServiceLogic;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(SinglePetElfLogic.class, "singChatAtApi", "getSingChatAtApi()Lcom/ss/android/ugc/aweme/im/business/chat/feature/at/ISingleChatAtApi;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(SinglePetElfLogic.class, "tickleServiceLogic", "getTickleServiceLogic()Lcom/ss/android/ugc/aweme/im/business/chat/feature/tickle/logic/TickleServiceLogic;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(SinglePetElfLogic.class, "chatRoomStateServiceLogic", "getChatRoomStateServiceLogic()Lcom/ss/android/ugc/aweme/im/business/chat/root/servicelogic/ChatRoomStateServiceLogic;", 0);
        Reflection.property1(propertyReference1Impl5);
        r = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5};
    }

    @Override // X.C1747580vT7
    public final void onDestroy() {
        IMLog2.LJIIJ(IMModuleTag.STREAK_PET, "zyh ttt 火花宠物挂件 PetElfLogic onDestroy", null);
        C1747880vTb c1747880vTb = this.b;
        EventCenter.unregisterJsEventSubscriber("im_spark_pet_animation_front_state_event", c1747880vTb.LJII);
        c1747880vTb.LIZ("页面销毁");
        IMLog2.LJIIJ(IMModuleTag.IM_WIDGET, "ImStreakPetWidgetGuideHelper unRegisterRequsetStreakWidgetInstallEvent", null);
        EventCenter.unregisterJsEventSubscriber("im.requestStreakElfWidgetInstall", ImStreakPetWidgetGuideHelper.LIZIZ);
        QmiHandler.removeCallbacksAndMessages2(this.o, null);
        ConcurrentHashMap<String, ConcurrentHashSet<C15NF>> concurrentHashMap = StreakDataRepository.LIZ;
        StreakDataRepository.LJIIJJI(this.c.getConversationId(), this.p);
        String conversationId = this.c.getConversationId();
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        PetElfReportManager.LIZIZ(conversationId);
    }

    @Override // X.C1747580vT7
    public final void LIZIZ() {
        PetElfReportManager.LJII(this.c.getConversationId());
        ConcurrentHashMap<String, ConcurrentHashSet<C15NF>> concurrentHashMap = StreakDataRepository.LIZ;
        StreakDataRepository.LJIIIIZZ(this.c.getConversationId(), this.p, true);
        C1747880vTb c1747880vTb = this.b;
        LifecycleOwner lifecycleOwner = (LifecycleOwner) this.a.get(LifecycleOwner.class, null);
        ReadOnlyProperty readOnlyProperty = this.d;
        KProperty<?>[] kPropertyArr = r;
        c1747880vTb.LIZLLL(lifecycleOwner, (PanelApi) readOnlyProperty.getValue(this, kPropertyArr[0]), (ChatPadServiceLogic) this.e.getValue(this, kPropertyArr[1]));
        AObserverS264S0100000_34 aObserverS264S0100000_34 = new AObserverS264S0100000_34(this, 14);
        if (IMPetAnrOpt.LIZ()) {
            C0FXG.LIZ(this.b.LIZLLL, (LifecycleOwner) this.a.get(LifecycleOwner.class, null), aObserverS264S0100000_34);
        } else {
            this.b.LIZLLL.observe((LifecycleOwner) this.a.get(LifecycleOwner.class, null), aObserverS264S0100000_34);
        }
        IMModuleTag iMModuleTag = IMModuleTag.IM_WIDGET;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ImStreakPetWidgetGuideHelper registerRequsetStreakWidgetInstallEvent ");
        Lazy lazy = IMAchieveAddPetWidgetGuideExp.LIZ;
        sb.append(((Boolean) lazy.getValue()).booleanValue());
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
        if (((Boolean) lazy.getValue()).booleanValue()) {
            EventCenter.registerJsEventSubscriber("im.requestStreakElfWidgetInstall", ImStreakPetWidgetGuideHelper.LIZIZ);
        }
        this.b.LJI = this.j;
        StreakDataFinder streakDataFinder = StreakDataFinder.LIZ;
        String conversationId = this.c.getConversationId();
        ALambdaS918S0100000_34 aLambdaS918S0100000_34 = new ALambdaS918S0100000_34(this, 889);
        streakDataFinder.getClass();
        StreakDataFinder.LIZJ(conversationId, aLambdaS918S0100000_34, false);
        ChatRoomStateServiceLogic chatRoomStateServiceLogic = (ChatRoomStateServiceLogic) this.h.getValue(this, kPropertyArr[4]);
        if (chatRoomStateServiceLogic != null) {
            chatRoomStateServiceLogic.LJIILLIIL(new AObjectS171S0100000_34(this, 133));
        }
        C1748600vUl.LJFF(C1748600vUl.LIZ, "PetElfLogic onBootFinished", null, 6);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v15, types: [X.0vTC] */
    /* JADX WARN: Type inference failed for: r0v18, types: [com.ss.android.ugc.aweme.im.streak.pet.widget.SinglePetElfLogic$dataUpdateListener$1] */
    public SinglePetElfLogic(InjectionAware injectionAware) {
        super(injectionAware);
        Intrinsics.checkNotNullParameter(injectionAware, "injectionAware");
        this.b = new C1747880vTb(this);
        SessionInfo sessionInfo = (SessionInfo) this.a.get(SessionInfo.class, null);
        this.c = sessionInfo;
        this.d = this.a.LJIIIZ(this, PanelApi.class, null);
        this.e = this.a.LJI(this, ChatPadServiceLogic.class, null);
        this.f = this.a.LJI(this, ISingleChatAtApi.class, null);
        this.g = this.a.LJI(this, TickleServiceLogic.class, null);
        this.h = this.a.LJI(this, ChatRoomStateServiceLogic.class, null);
        this.i = C1723450uqC.LIZ().LJII(sessionInfo.getConversationId());
        this.j = new InterfaceC1748040vTr() { // from class: X.0vTC
            @Override // X.InterfaceC1748040vTr
            public final void LIZIZ() {
                SinglePetElfLogic singlePetElfLogic = this.LIZ;
                ISingleChatAtApi iSingleChatAtApi = (ISingleChatAtApi) singlePetElfLogic.f.getValue(singlePetElfLogic, SinglePetElfLogic.r[2]);
                if (iSingleChatAtApi != null) {
                    iSingleChatAtApi.addAIMention(AFLambdaS392S0000000_34.get$arr$(269), "touch", null, null);
                }
            }

            @Override // X.InterfaceC1748040vTr
            public final void LIZ(String button) {
                Intrinsics.checkNotNullParameter(button, "button");
                Conversation conversation = this.LIZ.i;
                if (C01N7.LIZ && conversation != null) {
                    Task.call(new ACallableS1S2200000_12(conversation, null, "menu_click", button, 0));
                }
            }
        };
        TransmitHandler transmitHandler = new TransmitHandler(C558860LpB.LIZ());
        QmiHandler.setName2(transmitHandler, "SinglePetElfLogic_<init>_handler");
        this.o = transmitHandler;
        this.p = new C15NF() { // from class: com.ss.android.ugc.aweme.im.streak.pet.widget.SinglePetElfLogic$dataUpdateListener$1
            @Override // X.C15NF
            public final void LIZ(String conversationId, C15NB data) {
                Intrinsics.checkNotNullParameter(conversationId, "conversationId");
                Intrinsics.checkNotNullParameter(data, "data");
                if (!Intrinsics.areEqual(conversationId, this.LIZ.c.getConversationId())) {
                    return;
                }
                StreakDataFinder streakDataFinder = StreakDataFinder.LIZ;
                ALambdaS159S1100000_34 aLambdaS159S1100000_34 = new ALambdaS159S1100000_34(this.LIZ, conversationId, 10);
                streakDataFinder.getClass();
                StreakDataFinder.LIZJ(conversationId, aLambdaS159S1100000_34, false);
            }
        };
    }

    public final void LJ(C970260bFN c970260bFN) {
        String string;
        String conversationId;
        String string2;
        String string3;
        if (C1747830vTW.LIZIZ(c970260bFN.LIZIZ) == null) {
            IMModuleTag iMModuleTag = IMModuleTag.STREAK_PET;
            IMLog2.LJIIJ(iMModuleTag, "zyh ttt 火花宠物挂件 暂无宠物信息，有的话需要隐藏", null);
            Conversation conversation = this.i;
            if (conversation != null) {
                string3 = Long.valueOf(conversation.getConversationShortId()).toString();
            } else {
                string3 = null;
            }
            IMLog2.LJIIJ(iMModuleTag, C1748100vTx.LIZ("火花挂件-初始化失败-没有宠物信息", "pet_widegt", string3, null, "PetElfFloatingViewManager.kt", "ShowCheck", "判断挂件是否可以展示", 18), null);
            BuildersKt__Builders_commonKt.launch$default(ExtensionsKt.LIZJ(this), null, null, new SinglePetElfLogic$tryInit$1(this, null), 3, null);
            this.b.LJFF(FloatingViewState.State.INITIALIZED_FAILED, null, "无宠物信息");
            return;
        }
        IMUser iMUserLJIJJLI = ConversationExtKt.LJIJJLI(this.i, "tryShowPetElfFloatingView");
        int iLIZIZ = 1;
        if (iMUserLJIJJLI != null && iMUserLJIJJLI.getFollowStatus() == 2) {
            Conversation conversation2 = this.i;
            if (conversation2 != null) {
                iLIZIZ = C1747500vSz.LIZIZ(conversation2);
            }
            Conversation conversation3 = this.i;
            if (conversation3 != null) {
                conversationId = conversation3.getConversationId();
            } else {
                conversationId = null;
            }
            boolean zLIZIZ = C1755000vf5.LIZIZ(conversationId);
            if (iLIZIZ != 0 && zLIZIZ) {
                if (this.k == null) {
                    this.k = C1747730vTM.LJFF(c970260bFN.LIZIZ);
                }
                this.b.LJFF(FloatingViewState.State.INITIALIZING, null, null);
                return;
            }
            IMModuleTag iMModuleTag2 = IMModuleTag.STREAK_PET;
            IMLog2.LJIIJ(iMModuleTag2, "zyh ttt 火花宠物挂件 隐藏挂件，直接不展示，不需要", null);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("火花挂件-初始化失败-隐藏挂件或者关闭了连续聊天开关 ");
            sb.append(iLIZIZ);
            sb.append(' ');
            sb.append(zLIZIZ);
            String strRelease = StringBuilderCache.release(sb);
            Conversation conversation4 = this.i;
            if (conversation4 != null) {
                string2 = Long.valueOf(conversation4.getConversationShortId()).toString();
            } else {
                string2 = null;
            }
            IMLog2.LJIIJ(iMModuleTag2, C1748100vTx.LIZ(strRelease, "pet_widegt", string2, null, "PetElfFloatingViewManager.kt", "ShowCheck", "判断挂件是否可以展示", 18), null);
            this.b.LJFF(FloatingViewState.State.INITIALIZED_FAILED, null, "not_show_widget");
            return;
        }
        IMModuleTag iMModuleTag3 = IMModuleTag.STREAK_PET;
        IMLog2.LJIIJ(iMModuleTag3, "zyh ttt 火花宠物挂件 非双关状态，不能展示挂件哦", null);
        Conversation conversation5 = this.i;
        if (conversation5 != null) {
            string = Long.valueOf(conversation5.getConversationShortId()).toString();
        } else {
            string = null;
        }
        IMLog2.LJIIJ(iMModuleTag3, C1748100vTx.LIZ("火花挂件-初始化失败-不是双关状态", "pet_widegt", string, null, "PetElfFloatingViewManager.kt", "ShowCheck", "判断挂件是否可以展示", 18), null);
        this.b.LJFF(FloatingViewState.State.INITIALIZED_FAILED, null, "no_follow_each_other");
        if (!this.q) {
            PetElfWidgetMobUtils.LIZ(c970260bFN, true);
            this.q = true;
        }
    }

    public final void LJFF(C970260bFN c970260bFN, String str) {
        C15NB c15nb;
        C1747820vTV c1747820vTV;
        String strLIZ;
        IMUser iMUserLJIJJLI;
        ChatRoomStateServiceLogic chatRoomStateServiceLogic;
        if (c970260bFN != null && (c15nb = c970260bFN.LIZIZ) != null && (c1747820vTV = c15nb.i) != null && (strLIZ = c1747820vTV.LIZ()) != null && strLIZ.length() != 0 && !Intrinsics.areEqual(strLIZ, "0")) {
            if (!C20553215Nv.LIZIZ.LJIJJLI().LJIIJJI(c970260bFN.LIZ) && C1755000vf5.LIZ(c970260bFN.LIZ) && (iMUserLJIJJLI = ConversationExtKt.LJIJJLI(c970260bFN.LIZ, "tryShowPetElfFloatingView")) != null && iMUserLJIJJLI.getFollowStatus() == 2 && ((chatRoomStateServiceLogic = (ChatRoomStateServiceLogic) this.h.getValue(this, r[4])) == null || chatRoomStateServiceLogic.LJIJI(ChatRoomState.NORMAL))) {
                this.b.LJFF(FloatingViewState.State.CHECK_INIT, c970260bFN, str);
                return;
            }
        }
        this.b.LJFF(FloatingViewState.State.HIDE, c970260bFN, str);
    }

    public final void LJI(Long l, String str) throws JSONException {
        List listSplit$default;
        ALambdaS865S0100000_34 aLambdaS865S0100000_34 = new ALambdaS865S0100000_34(this, 944);
        ALambdaS865S0100000_34 aLambdaS865S0100000_342 = new ALambdaS865S0100000_34(this, 945);
        String string = null;
        if (str != null && (listSplit$default = StringsKt__StringsKt.split$default((CharSequence) str, new String[]{Constants.COLON_SEPARATOR}, false, 0, 6, (Object) null)) != null) {
            if (listSplit$default.size() == 3) {
                aLambdaS865S0100000_342.invoke();
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("pet_id", listSplit$default.get(0));
                jSONObject.put("stage", listSplit$default.get(1));
                jSONObject.put("color", listSplit$default.get(2));
                EventCenter.enqueueEvent(new Event("im_spark_pet_info_update_event", System.currentTimeMillis(), new DefaultXReadableMapImpl(jSONObject)));
                StringBuilder sb = StringBuilderCache.get();
                sb.append("火花挂件- im_spark_pet_info_update_event ");
                sb.append(jSONObject);
                String strRelease = StringBuilderCache.release(sb);
                if (l != null) {
                    string = l.toString();
                }
                IMLog.i(C1748100vTx.LIZ(strRelease, "pet_widegt", string, null, "PetElfLogic.kt", "SendEvent", "发送挂件事件给前端", 18));
                return;
            }
            return;
        }
        aLambdaS865S0100000_34.invoke();
    }
}
