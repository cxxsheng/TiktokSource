package com.ss.android.ugc.aweme.im.streak.pet.space;

import X.AbstractC1747980vTl;
import X.C0FXG;
import X.C15NB;
import X.C15NF;
import X.C1723450uqC;
import X.C1747500vSz;
import X.C1747580vT7;
import X.C1747880vTb;
import X.C1755000vf5;
import X.C20553215Nv;
import X.C970260bFN;
import X.InterfaceC1748030vTq;
import Y.AObserverS264S0100000_34;
import android.content.Context;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.ies.xbridge.event.EventCenter;
import com.bytedance.im.core.model.Conversation;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.panel.PanelApi;
import com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.ChatPadServiceLogic;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.im.streak.StreakDataFinder;
import com.ss.android.ugc.aweme.im.streak.core.model.repo.StreakDataRepository;
import com.ss.android.ugc.aweme.im.streak.experiment.IMPetAnrOpt;
import com.ss.android.ugc.aweme.im.streak.pet.util.track.PetElfReportManager;
import com.ss.android.ugc.aweme.im.streak.pet.widget.FloatingViewState;
import com.ss.android.ugc.aweme.rips.InjectionAware;
import com.ss.android.ugc.aweme.utils.ConcurrentHashSet;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.ALambdaS918S0100000_34;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;

/* loaded from: classes29.dex */
public final class GroupPetSpaceWindowLogic extends C1747580vT7 implements InterfaceC1748030vTq {
    public static final /* synthetic */ KProperty<Object>[] i;
    public final SessionInfo b;
    public final ReadOnlyProperty c;
    public final ReadOnlyProperty d;
    public final C1747880vTb e;
    public boolean f;
    public boolean g;
    public final GroupPetSpaceWindowLogic$dataUpdateListener$1 h;

    @Override // X.C1747580vT7
    public final void LIZJ() {
        this.f = true;
        String conversationId = this.b.getConversationId();
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        PetElfReportManager.LIZIZ(conversationId);
        IMLog2.LIZ(IMModuleTag.STREAK_PET_SPACE, "GroupPetSpaceWindowLogic onPause", null);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(GroupPetSpaceWindowLogic.class, "panelApi", "getPanelApi()Lcom/ss/android/ugc/aweme/im/business/chat/feature/input/panel/PanelApi;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(GroupPetSpaceWindowLogic.class, "chatPadServiceLogic", "getChatPadServiceLogic()Lcom/ss/android/ugc/aweme/im/business/chat/root/servicelogic/ChatPadServiceLogic;", 0);
        Reflection.property1(propertyReference1Impl2);
        i = new KProperty[]{propertyReference1Impl, propertyReference1Impl2};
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
        return new GroupPetSpaceWindow(context, zBooleanValue);
    }

    @Override // X.C1747580vT7
    public final void LIZLLL() {
        C970260bFN c970260bFN;
        AbstractC1747980vTl abstractC1747980vTl = this.e.LIZIZ;
        if (abstractC1747980vTl != null) {
            abstractC1747980vTl.LJIILL(false, false, true);
        }
        if (this.f) {
            FloatingViewState value = this.e.LIZLLL.getValue();
            if (value != null) {
                c970260bFN = value.LIZIZ;
            } else {
                c970260bFN = null;
            }
            LJ(c970260bFN, "resume");
        }
        this.f = false;
        PetElfReportManager.LJII(this.b.getConversationId());
        IMLog2.LIZ(IMModuleTag.STREAK_PET_SPACE, "GroupPetSpaceWindowLogic onResume", null);
    }

    @Override // X.C1747580vT7
    public final void onDestroy() {
        IMLog2.LIZ(IMModuleTag.STREAK_PET_SPACE, "GroupPetSpaceWindowLogic onDestroy", null);
        this.e.LJFF(FloatingViewState.State.HIDE, null, "页面销毁");
        C1747880vTb c1747880vTb = this.e;
        EventCenter.unregisterJsEventSubscriber("im_spark_pet_animation_front_state_event", c1747880vTb.LJII);
        c1747880vTb.LIZ("页面销毁");
        ConcurrentHashMap<String, ConcurrentHashSet<C15NF>> concurrentHashMap = StreakDataRepository.LIZ;
        StreakDataRepository.LJIIJJI(this.b.getConversationId(), this.h);
        String conversationId = this.b.getConversationId();
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        PetElfReportManager.LIZIZ(conversationId);
    }

    @Override // X.C1747580vT7
    public final void LIZIZ() {
        PetElfReportManager.LJII(this.b.getConversationId());
        ConcurrentHashMap<String, ConcurrentHashSet<C15NF>> concurrentHashMap = StreakDataRepository.LIZ;
        StreakDataRepository.LJIIIIZZ(this.b.getConversationId(), this.h, true);
        C1747880vTb c1747880vTb = this.e;
        LifecycleOwner lifecycleOwner = (LifecycleOwner) this.a.get(LifecycleOwner.class, null);
        ReadOnlyProperty readOnlyProperty = this.c;
        KProperty<?>[] kPropertyArr = i;
        c1747880vTb.LIZLLL(lifecycleOwner, (PanelApi) readOnlyProperty.getValue(this, kPropertyArr[0]), (ChatPadServiceLogic) this.d.getValue(this, kPropertyArr[1]));
        AObserverS264S0100000_34 aObserverS264S0100000_34 = new AObserverS264S0100000_34(this, 13);
        if (IMPetAnrOpt.LIZ()) {
            C0FXG.LIZ(this.e.LIZLLL, (LifecycleOwner) this.a.get(LifecycleOwner.class, null), aObserverS264S0100000_34);
        } else {
            this.e.LIZLLL.observe((LifecycleOwner) this.a.get(LifecycleOwner.class, null), aObserverS264S0100000_34);
        }
        StreakDataFinder streakDataFinder = StreakDataFinder.LIZ;
        String conversationId = this.b.getConversationId();
        ALambdaS918S0100000_34 aLambdaS918S0100000_34 = new ALambdaS918S0100000_34(this, 874);
        streakDataFinder.getClass();
        StreakDataFinder.LIZJ(conversationId, aLambdaS918S0100000_34, false);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v8, types: [com.ss.android.ugc.aweme.im.streak.pet.space.GroupPetSpaceWindowLogic$dataUpdateListener$1] */
    public GroupPetSpaceWindowLogic(InjectionAware injectionAware) {
        super(injectionAware);
        Intrinsics.checkNotNullParameter(injectionAware, "injectionAware");
        SessionInfo sessionInfo = (SessionInfo) this.a.get(SessionInfo.class, null);
        this.b = sessionInfo;
        this.c = this.a.LJIIIZ(this, PanelApi.class, null);
        this.d = this.a.LJI(this, ChatPadServiceLogic.class, null);
        C1723450uqC.LIZ().LJII(sessionInfo.getConversationId());
        this.e = new C1747880vTb(this);
        this.h = new C15NF() { // from class: com.ss.android.ugc.aweme.im.streak.pet.space.GroupPetSpaceWindowLogic$dataUpdateListener$1
            @Override // X.C15NF
            public final void LIZ(String conversationId, C15NB data) {
                Intrinsics.checkNotNullParameter(conversationId, "conversationId");
                Intrinsics.checkNotNullParameter(data, "data");
                if (!Intrinsics.areEqual(conversationId, this.LIZ.b.getConversationId())) {
                    return;
                }
                StreakDataFinder streakDataFinder = StreakDataFinder.LIZ;
                ALambdaS918S0100000_34 aLambdaS918S0100000_34 = new ALambdaS918S0100000_34(this.LIZ, 873);
                streakDataFinder.getClass();
                StreakDataFinder.LIZJ(conversationId, aLambdaS918S0100000_34, false);
            }
        };
    }

    public final void LJ(C970260bFN c970260bFN, String str) {
        Conversation conversation;
        if (c970260bFN != null && (conversation = c970260bFN.LIZ) != null && C1747500vSz.LIZLLL(conversation)) {
            if (!C20553215Nv.LIZIZ.LJIJJLI().LJIIJJI(c970260bFN.LIZ) && C1755000vf5.LIZ(c970260bFN.LIZ)) {
                this.e.LJFF(FloatingViewState.State.CHECK_INIT, c970260bFN, str);
                return;
            }
        }
        this.e.LJFF(FloatingViewState.State.HIDE, c970260bFN, str);
    }
}
