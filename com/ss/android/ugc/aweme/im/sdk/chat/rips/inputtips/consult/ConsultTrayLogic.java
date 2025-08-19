package com.ss.android.ugc.aweme.im.sdk.chat.rips.inputtips.consult;

import X.C1712990uZK;
import X.C1713430ua2;
import X.C1743650vMm;
import X.C1743660vMn;
import X.C1748690vUu;
import X.C1858710yMM;
import X.C2166608Ub;
import X.C532230KnK;
import X.C572500MQr;
import X.InterfaceC1709990uUU;
import X.InterfaceC1734660v8H;
import Y.AObjectS171S0100000_34;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.IMError;
import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.panel.PanelApi;
import com.ss.android.ugc.aweme.im.consult.IMConsultViewModel;
import com.ss.android.ugc.aweme.im.consult.chat.IMConsultSessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.config.PrivateConfigManager;
import com.ss.android.ugc.aweme.im.sdk.chat.model.TextContent;
import com.ss.android.ugc.aweme.rips.BasicRipsLogic;
import com.ss.android.ugc.aweme.rips.InjectionAware;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.ALambdaS918S0100000_34;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;

/* loaded from: classes29.dex */
public final class ConsultTrayLogic extends BasicRipsLogic<C572500MQr> {
    public static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    public boolean hasShown;
    public final ReadOnlyProperty panelApi$delegate;
    public List<C2166608Ub> phraseList;
    public final IMConsultSessionInfo sessionInfo;

    private final PanelApi getPanelApi() {
        return (PanelApi) this.panelApi$delegate.getValue(this, $$delegatedProperties[0]);
    }

    private final void observePanelChange() {
        getPanelApi().addOnPanelChangeListener(new InterfaceC1734660v8H() { // from class: com.ss.android.ugc.aweme.im.sdk.chat.rips.inputtips.consult.ConsultTrayLogic.observePanelChange.1
            @Override // X.InterfaceC1734660v8H
            public final /* synthetic */ void resetToTextPanel() {
            }

            @Override // X.InterfaceC1734660v8H
            public final void onPanelChange(int i, View view) {
                if (i == -1) {
                    ConsultTrayLogic consultTrayLogic = ConsultTrayLogic.this;
                    consultTrayLogic.setState(new ALambdaS918S0100000_34(consultTrayLogic, 813));
                } else {
                    ConsultTrayLogic consultTrayLogic2 = ConsultTrayLogic.this;
                    consultTrayLogic2.setState(new ALambdaS918S0100000_34(consultTrayLogic2, 814));
                }
            }
        });
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(ConsultTrayLogic.class, "panelApi", "getPanelApi()Lcom/ss/android/ugc/aweme/im/business/chat/feature/input/panel/PanelApi;", 0);
        Reflection.property1(propertyReference1Impl);
        $$delegatedProperties = new KProperty[]{propertyReference1Impl};
    }

    public final boolean canShow() {
        if (PrivateConfigManager.LJ(this.sessionInfo) && C1858710yMM.LIZ == ((int) this.sessionInfo.getConsultRole()) && C1748690vUu.LIZIZ(this.phraseList)) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.rips.BasicRipsLogic, X.InterfaceC1738350vEE
    public void onCreate() {
        NextLiveData<C1712990uZK> nextLiveDataYk1;
        super.onCreate();
        IMConsultViewModel iMConsultViewModelLIZJ = C1713430ua2.LIZJ((Fragment) getInjectionAware().get(Fragment.class, null));
        if (iMConsultViewModelLIZJ != null && (nextLiveDataYk1 = iMConsultViewModelLIZJ.Yk1()) != null) {
            nextLiveDataYk1.observe((LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null), new AObjectS171S0100000_34(this, NitaOptAB.OPEN_ALL), true);
        }
        observePanelChange();
    }

    public final void sendMsgWithMonitor(C2166608Ub phrase) {
        Intrinsics.checkNotNullParameter(phrase, "phrase");
        sendMsg(phrase);
        C1713430ua2.LIZ("short_terms", this.sessionInfo);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ConsultTrayLogic(InjectionAware injectionAware) {
        super(injectionAware);
        Intrinsics.checkNotNullParameter(injectionAware, "injectionAware");
        Object obj = getInjectionAware().get(SessionInfo.class, null);
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.consult.chat.IMConsultSessionInfo");
        this.sessionInfo = (IMConsultSessionInfo) obj;
        this.phraseList = new ArrayList();
        this.panelApi$delegate = getInjectionAware().LJIIIZ(this, PanelApi.class, null);
    }

    private final void sendMsg(C2166608Ub c2166608Ub) {
        TextContent textContentObtain = TextContent.obtain(c2166608Ub.LIZJ(), 709);
        C532230KnK.LIZIZ(textContentObtain, this.sessionInfo.getConversationId());
        C1743650vMm c1743650vMmLIZIZ = C1743660vMn.LIZIZ(null);
        HashMap map = new HashMap();
        map.put("a:item_label", c2166608Ub.LIZIZ());
        map.put("a:s_sender_role", String.valueOf(C1858710yMM.LIZ));
        c1743650vMmLIZIZ.LIZ.LIZIZ = this.sessionInfo.getConversationId();
        c1743650vMmLIZIZ.LJIIJ(textContentObtain);
        c1743650vMmLIZIZ.LIZ.LJFF = map;
        c1743650vMmLIZIZ.LJFF(new InterfaceC1709990uUU() { // from class: X.0uSm
            @Override // X.InterfaceC1709990uUU
            public final void LIZ(Conversation conversation, Message msg) {
                Intrinsics.checkNotNullParameter(conversation, "conversation");
                Intrinsics.checkNotNullParameter(msg, "msg");
            }

            @Override // X.InterfaceC1709990uUU
            public final void LIZIZ(Conversation conversation, Message msg, IMError error) {
                Intrinsics.checkNotNullParameter(conversation, "conversation");
                Intrinsics.checkNotNullParameter(msg, "msg");
                Intrinsics.checkNotNullParameter(error, "error");
            }

            @Override // X.InterfaceC1754480veF
            public final /* synthetic */ void LIZJ(Conversation conversation, List list) {
            }

            @Override // X.InterfaceC1754480veF
            public final /* synthetic */ void LIZLLL(Conversation conversation, Message message) {
            }

            @Override // X.InterfaceC1709990uUU
            public final /* synthetic */ void LJ(Conversation conversation, List list, Map map2) {
            }
        });
    }
}
