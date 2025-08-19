package com.ss.android.ugc.aweme.im.business.chat.feature.fullscreenemoji;

import X.C0K06;
import X.C0USW;
import X.C1708080uRP;
import X.C1725010usi;
import X.C1725260ut7;
import X.C1725410utM;
import X.C1735890vAG;
import X.C1735910vAI;
import X.C1736710vBa;
import X.C1748690vUu;
import X.C2331811G9g;
import X.C503590JiE;
import X.C569360MEp;
import X.InterfaceC1709380uTV;
import X.InterfaceC1715960ue7;
import X.InterfaceC1725230ut4;
import X.InterfaceC1725340utF;
import X.InterfaceC1728110uxi;
import X.InterfaceC1734660v8H;
import X.InterfaceC569380MEr;
import Y.AObjectS171S0100000_34;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.FrameLayout;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.OnLifecycleEvent;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.im.infra.utils.IMExtKt;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.KeyboardUtils;
import com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.rips.ListApi;
import com.ss.android.ugc.aweme.im.business.chat.feature.fullscreenemoji.InteractiveUI;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.panel.PanelApi;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.ai.markdown.alphaplayer.AlphaVideoView;
import com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.ChatScreenSizeLogic;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.resource.FallingAnimate;
import com.ss.android.ugc.aweme.im.sdk.resource.IMResourceManager;
import com.ss.android.ugc.aweme.im.sdk.resource.ResourceConfig;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.rips.DisplayTiming;
import com.ss.android.ugc.aweme.rips.RipsUI;
import com.ss.android.ugc.aweme.rips.TaskPriority;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS332S0000000_34;
import kotlin.jvm.internal.ALambdaS918S0100000_34;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* loaded from: classes29.dex */
public class InteractiveUI extends RipsUI<InteractiveLogic, C1708080uRP> {
    public static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    public final InterfaceC1715960ue7 actionParam;
    public final ReadOnlyProperty chatScreenSizeLogic$delegate;
    public boolean disablePlay;
    public final Lazy enableDanmuEmojiAnimate$delegate;
    public final Lazy enableDanmuEmojiSwitch$delegate;
    public boolean isPlaying;
    public final ReadOnlyProperty listApi$delegate;
    public final List<InterfaceC1725340utF<InterfaceC1725230ut4>> mIPlayers;
    public final ReadOnlyProperty panelApi$delegate;
    public final SessionInfo sessionInfo;

    /* renamed from: getActionParam, reason: collision with other method in class */
    public InterfaceC1715960ue7 mo865getActionParam() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public int layoutResource() {
        return R.layout.__res_0x7f0d18de;
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public void afterLogicCreate() {
        super.afterLogicCreate();
        observeInstall();
    }

    public /* bridge */ /* synthetic */ InterfaceC1709380uTV getActionParam() {
        mo865getActionParam();
        return null;
    }

    private final ChatScreenSizeLogic getChatScreenSizeLogic() {
        return (ChatScreenSizeLogic) this.chatScreenSizeLogic$delegate.getValue(this, $$delegatedProperties[2]);
    }

    private final boolean getEnableDanmuEmojiAnimate() {
        return ((Boolean) this.enableDanmuEmojiAnimate$delegate.getValue()).booleanValue();
    }

    private final boolean getEnableDanmuEmojiSwitch() {
        return ((Boolean) this.enableDanmuEmojiSwitch$delegate.getValue()).booleanValue();
    }

    private final ListApi getListApi() {
        return (ListApi) this.listApi$delegate.getValue(this, $$delegatedProperties[0]);
    }

    private final void observePanelEvent() {
        getPanelApi().addOnPanelChangeListener(new InterfaceC1734660v8H() { // from class: X.0utC
            @Override // X.InterfaceC1734660v8H
            public final /* synthetic */ void resetToTextPanel() {
            }

            {
                boolean z;
                if (this.a.getPanelApi().getPanelType() == -2) {
                    z = true;
                } else {
                    z = false;
                }
                LIZ(z);
            }

            public final void LIZ(boolean z) {
                int screenHeight;
                if (z) {
                    screenHeight = UIUtils.getScreenHeight(C1740710vI2.LIZJ()) - KeyboardUtils.getKeyBoardHeightInPx();
                } else {
                    screenHeight = -1;
                }
                ViewGroup.LayoutParams layoutParams = this.a.getMyView().getLayoutParams();
                if (layoutParams == null || layoutParams.height == screenHeight) {
                    return;
                }
                layoutParams.height = screenHeight;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.a.getMyView(), layoutParams);
            }

            @Override // X.InterfaceC1734660v8H
            public final void onPanelChange(int i, View view) {
                boolean z;
                if (i == -2) {
                    z = true;
                } else {
                    z = false;
                }
                LIZ(z);
            }
        });
    }

    public final PanelApi getPanelApi() {
        return (PanelApi) this.panelApi$delegate.getValue(this, $$delegatedProperties[1]);
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public C1708080uRP initialState() {
        return new C1708080uRP();
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public void onCreate() {
        super.onCreate();
        if (getEnableDanmuEmojiSwitch()) {
            getLifecycleOwner().getLifecycle().addObserver(new ByteXGenericLifecycleObserver() { // from class: X.0KNq
                @Override // androidx.lifecycle.LifecycleEventObserver
                public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                    if (event == Lifecycle.Event.ON_CREATE) {
                        onCreate();
                    } else if (event == Lifecycle.Event.ON_DESTROY) {
                        destroy();
                    }
                }

                @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
                public final void destroy() {
                    EventBusWrapper.unregister(this.a);
                }

                @OnLifecycleEvent(Lifecycle.Event.ON_CREATE)
                public final void onCreate() {
                    EventBusWrapper.register(this.a);
                }
            });
        }
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(InteractiveUI.class, "listApi", "getListApi()Lcom/ss/android/ugc/aweme/im/business/chat/feature/chatlist/rips/ListApi;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(InteractiveUI.class, "panelApi", "getPanelApi()Lcom/ss/android/ugc/aweme/im/business/chat/feature/input/panel/PanelApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(InteractiveUI.class, "chatScreenSizeLogic", "getChatScreenSizeLogic()Lcom/ss/android/ugc/aweme/im/business/chat/root/servicelogic/ChatScreenSizeLogic;", 0);
        Reflection.property1(propertyReference1Impl3);
        $$delegatedProperties = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3};
    }

    private final void observeInstall() {
        IMExtKt.LJIIJ(getLogic().getMPlayEvent(), (LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null), new AObjectS171S0100000_34(this, 28));
    }

    private final void observeListScrollListener() {
        if (C1725410utM.LIZ.LJ(this.sessionInfo.getConversationId(), true, !this.sessionInfo.isSingleChat())) {
            ListApi listApi = getListApi();
            final List<InterfaceC1725340utF<InterfaceC1725230ut4>> list = this.mIPlayers;
            listApi.addOnScrollListener(new RecyclerView.OnScrollListener(list) { // from class: X.0utE
                public final List<InterfaceC1725340utF<InterfaceC1725230ut4>> a;

                {
                    Intrinsics.checkNotNullParameter(list, "players");
                    this.a = list;
                }

                @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
                public final void onScrollStateChanged(RecyclerView recyclerView, int i) {
                    Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
                    List<InterfaceC1725340utF<InterfaceC1725230ut4>> list2 = this.a;
                    if (list2 != null) {
                        Iterator<T> it = list2.iterator();
                        while (it.hasNext()) {
                            ((InterfaceC1725340utF) it.next()).onScrollStateChanged(recyclerView, i);
                        }
                    }
                }

                @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
                public final void onScrolled(RecyclerView recyclerView, int i, int i2) {
                    Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
                    List<InterfaceC1725340utF<InterfaceC1725230ut4>> list2 = this.a;
                    if (list2 != null) {
                        Iterator<T> it = list2.iterator();
                        while (it.hasNext()) {
                            ((InterfaceC1725340utF) it.next()).onScrolled(recyclerView, i, i2);
                        }
                    }
                }
            });
        }
    }

    private final void observePlayEvent() {
        getLogic().getMPlayEvent().observe((LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null), new C0K06(new ALambdaS918S0100000_34(this, 234)));
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public InteractiveUI(InterfaceC1728110uxi ripsContext) {
        this(ripsContext, null);
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
    }

    private final void setLogView(View view) {
        getLogic().setLogView(view);
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public void onHidden(boolean z) {
        super.onHidden(z);
        if (z) {
            Iterator<InterfaceC1725340utF<InterfaceC1725230ut4>> it = this.mIPlayers.iterator();
            while (it.hasNext()) {
                it.next().stop();
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public void onViewCreated(View myView) {
        Intrinsics.checkNotNullParameter(myView, "myView");
        super.onViewCreated(myView);
        setLogView(myView);
        attachPlayers(getRootView());
        observePlayEvent();
        observePanelEvent();
        observeListScrollListener();
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onEvent(C1725260ut7 event) {
        Intrinsics.checkNotNullParameter(event, "event");
        IMModuleTag iMModuleTag = IMModuleTag.MANGO_DANMU;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("StopPlayInteractiveAnimateEvent, player size: ");
        sb.append(this.mIPlayers.size());
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
        Iterator<InterfaceC1725340utF<InterfaceC1725230ut4>> it = this.mIPlayers.iterator();
        while (it.hasNext()) {
            it.next().stop();
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onEvent(C503590JiE event) {
        Long lValueOf;
        Intrinsics.checkNotNullParameter(event, "event");
        if (!getEnableDanmuEmojiAnimate()) {
            IMLog2.LJIIJ(IMModuleTag.MANGO_DANMU, "!enableDanmuEmojiAnimate, return", null);
            return;
        }
        if (this.isPlaying) {
            IMLog2.LJIIJ(IMModuleTag.MANGO_DANMU, "playing, restart", null);
        }
        IMModuleTag iMModuleTag = IMModuleTag.MANGO_DANMU;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DanmuEmojiPlayEvent, msgId: ");
        Message message = event.LIZ;
        if (message != null) {
            lValueOf = Long.valueOf(message.getMsgId());
        } else {
            lValueOf = null;
        }
        sb.append(lValueOf);
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
        MutableLiveData<InterfaceC1725230ut4> mPlayEvent = getLogic().getMPlayEvent();
        C1725010usi c1725010usi = new C1725010usi(event.LIZ);
        c1725010usi.LIZIZ = "replay";
        mPlayEvent.postValue(c1725010usi);
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onEvent(C0USW event) {
        Intrinsics.checkNotNullParameter(event, "event");
        this.disablePlay = !event.LIZ;
        IMModuleTag iMModuleTag = IMModuleTag.MANGO_DANMU;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("disablePlay: ");
        sb.append(this.disablePlay);
        sb.append(", player size: ");
        sb.append(this.mIPlayers.size());
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
        if (this.disablePlay) {
            Iterator<InterfaceC1725340utF<InterfaceC1725230ut4>> it = this.mIPlayers.iterator();
            while (it.hasNext()) {
                it.next().stop();
            }
        }
    }

    private final void attachPlayers(View view) {
        List<FallingAnimate> listLJJLIIJ;
        SessionInfo sessionInfo = (SessionInfo) getInjectionAware().get(SessionInfo.class, null);
        if (sessionInfo.isInPadMode()) {
            final LifecycleOwner lifecycleOwner = (LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null);
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.k_r_res_0x7f0a4c50);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
            final ViewStub viewStub = (ViewStub) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
            final ChatScreenSizeLogic chatScreenSizeLogic = getChatScreenSizeLogic();
            final C1735910vAI c1735910vAI = new C1735910vAI(lifecycleOwner, viewStub, chatScreenSizeLogic) { // from class: X.0utD
                public final ChatScreenSizeLogic k;

                @Override // X.C1735910vAI
                public final void LIZJ() {
                    ViewGroup.LayoutParams layoutParams;
                    int iLJIJI;
                    AlphaVideoView alphaVideoView = this.c;
                    if (alphaVideoView != null && (layoutParams = alphaVideoView.getLayoutParams()) != null) {
                        ChatScreenSizeLogic chatScreenSizeLogic2 = this.k;
                        int iLJIJ = 0;
                        if (chatScreenSizeLogic2 != null) {
                            iLJIJI = chatScreenSizeLogic2.LJIJI();
                        } else {
                            iLJIJI = 0;
                        }
                        ChatScreenSizeLogic chatScreenSizeLogic3 = this.k;
                        if (chatScreenSizeLogic3 != null) {
                            iLJIJ = chatScreenSizeLogic3.LJIJ();
                        }
                        if (iLJIJI > iLJIJ) {
                            layoutParams.height = iLJIJ;
                            layoutParams.width = (int) (iLJIJ * 0.7d);
                            if (layoutParams instanceof FrameLayout.LayoutParams) {
                                ((FrameLayout.LayoutParams) layoutParams).gravity = 1;
                                return;
                            }
                            return;
                        }
                        layoutParams.height = -1;
                        layoutParams.width = -1;
                        if (!(layoutParams instanceof FrameLayout.LayoutParams)) {
                            return;
                        }
                        ((FrameLayout.LayoutParams) layoutParams).gravity = 17;
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(lifecycleOwner, viewStub);
                    Intrinsics.checkNotNullParameter(lifecycleOwner, "owner");
                    Intrinsics.checkNotNullParameter(viewStub, "viewStub");
                    this.k = chatScreenSizeLogic;
                }
            };
            InterfaceC569380MEr interfaceC569380MEr = new InterfaceC569380MEr(this, c1735910vAI) { // from class: X.0utB
                public final InterfaceC1725340utF<SOURCE> LIZ;
                public final /* synthetic */ InteractiveUI LIZIZ;

                @Override // X.InterfaceC569380MEr
                public final void LIZJ(InterfaceC1725230ut4 source) {
                    Intrinsics.checkNotNullParameter(source, "source");
                }

                @Override // X.InterfaceC569380MEr
                public final void LIZIZ(boolean z) {
                    this.LIZIZ.getLogic().handlePlayerStopped(this.LIZ, z);
                    this.LIZIZ.isPlaying = false;
                    IMLog2.LJIIJ(IMModuleTag.MANGO_DANMU, "isPlaying = false", null);
                }

                {
                    Intrinsics.checkNotNullParameter(c1735910vAI, "player");
                    this.LIZIZ = this;
                    this.LIZ = c1735910vAI;
                }

                @Override // X.InterfaceC569380MEr
                public final void LIZ(InterfaceC1725230ut4 source, int i) {
                    Intrinsics.checkNotNullParameter(source, "source");
                    this.LIZIZ.getLogic().handlePlayerStarted(this.LIZ, source);
                    this.LIZIZ.isPlaying = true;
                    IMLog2.LJIIJ(IMModuleTag.MANGO_DANMU, "isPlaying = true", null);
                }
            };
            Set<InterfaceC569380MEr> set = c1735910vAI.e;
            if (set != null) {
                set.add(interfaceC569380MEr);
            }
            this.mIPlayers.add(c1735910vAI);
        } else {
            LifecycleOwner lifecycleOwner2 = (LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null);
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.k_r_res_0x7f0a4c50);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
            final C1735910vAI c1735910vAI2 = new C1735910vAI(lifecycleOwner2, (ViewStub) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2);
            InterfaceC569380MEr interfaceC569380MEr2 = new InterfaceC569380MEr(this, c1735910vAI2) { // from class: X.0utB
                public final InterfaceC1725340utF<SOURCE> LIZ;
                public final /* synthetic */ InteractiveUI LIZIZ;

                @Override // X.InterfaceC569380MEr
                public final void LIZJ(InterfaceC1725230ut4 source) {
                    Intrinsics.checkNotNullParameter(source, "source");
                }

                @Override // X.InterfaceC569380MEr
                public final void LIZIZ(boolean z) {
                    this.LIZIZ.getLogic().handlePlayerStopped(this.LIZ, z);
                    this.LIZIZ.isPlaying = false;
                    IMLog2.LJIIJ(IMModuleTag.MANGO_DANMU, "isPlaying = false", null);
                }

                {
                    Intrinsics.checkNotNullParameter(c1735910vAI2, "player");
                    this.LIZIZ = this;
                    this.LIZ = c1735910vAI2;
                }

                @Override // X.InterfaceC569380MEr
                public final void LIZ(InterfaceC1725230ut4 source, int i) {
                    Intrinsics.checkNotNullParameter(source, "source");
                    this.LIZIZ.getLogic().handlePlayerStarted(this.LIZ, source);
                    this.LIZIZ.isPlaying = true;
                    IMLog2.LJIIJ(IMModuleTag.MANGO_DANMU, "isPlaying = true", null);
                }
            };
            Set<InterfaceC569380MEr> set2 = c1735910vAI2.e;
            if (set2 != null) {
                set2.add(interfaceC569380MEr2);
            }
            this.mIPlayers.add(c1735910vAI2);
        }
        ResourceConfig resourceConfig = IMResourceManager.LIZLLL;
        if ((resourceConfig != null && (listLJJLIIJ = resourceConfig.LJJLIIJ()) != null && C1748690vUu.LIZIZ(listLJJLIIJ)) || IMResourceManager.LJII()) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.e1t);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
            final C2331811G9g c2331811G9g = new C2331811G9g((ViewStub) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3);
            new InterfaceC569380MEr(this, c2331811G9g) { // from class: X.0utB
                public final InterfaceC1725340utF<SOURCE> LIZ;
                public final /* synthetic */ InteractiveUI LIZIZ;

                @Override // X.InterfaceC569380MEr
                public final void LIZJ(InterfaceC1725230ut4 source) {
                    Intrinsics.checkNotNullParameter(source, "source");
                }

                @Override // X.InterfaceC569380MEr
                public final void LIZIZ(boolean z) {
                    this.LIZIZ.getLogic().handlePlayerStopped(this.LIZ, z);
                    this.LIZIZ.isPlaying = false;
                    IMLog2.LJIIJ(IMModuleTag.MANGO_DANMU, "isPlaying = false", null);
                }

                {
                    Intrinsics.checkNotNullParameter(c2331811G9g, "player");
                    this.LIZIZ = this;
                    this.LIZ = c2331811G9g;
                }

                @Override // X.InterfaceC569380MEr
                public final void LIZ(InterfaceC1725230ut4 source, int i) {
                    Intrinsics.checkNotNullParameter(source, "source");
                    this.LIZIZ.getLogic().handlePlayerStarted(this.LIZ, source);
                    this.LIZIZ.isPlaying = true;
                    IMLog2.LJIIJ(IMModuleTag.MANGO_DANMU, "isPlaying = true", null);
                }
            };
            this.mIPlayers.add(c2331811G9g);
        }
        final C1736710vBa c1736710vBa = new C1736710vBa((LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null), (ViewStub) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.k6y));
        c1736710vBa.e = new InterfaceC569380MEr(this, c1736710vBa) { // from class: X.0utB
            public final InterfaceC1725340utF<SOURCE> LIZ;
            public final /* synthetic */ InteractiveUI LIZIZ;

            @Override // X.InterfaceC569380MEr
            public final void LIZJ(InterfaceC1725230ut4 source) {
                Intrinsics.checkNotNullParameter(source, "source");
            }

            @Override // X.InterfaceC569380MEr
            public final void LIZIZ(boolean z) {
                this.LIZIZ.getLogic().handlePlayerStopped(this.LIZ, z);
                this.LIZIZ.isPlaying = false;
                IMLog2.LJIIJ(IMModuleTag.MANGO_DANMU, "isPlaying = false", null);
            }

            {
                Intrinsics.checkNotNullParameter(c1736710vBa, "player");
                this.LIZIZ = this;
                this.LIZ = c1736710vBa;
            }

            @Override // X.InterfaceC569380MEr
            public final void LIZ(InterfaceC1725230ut4 source, int i) {
                Intrinsics.checkNotNullParameter(source, "source");
                this.LIZIZ.getLogic().handlePlayerStarted(this.LIZ, source);
                this.LIZIZ.isPlaying = true;
                IMLog2.LJIIJ(IMModuleTag.MANGO_DANMU, "isPlaying = true", null);
            }
        };
        this.mIPlayers.add(c1736710vBa);
        if (getEnableDanmuEmojiAnimate()) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.k6b);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
            final C1735890vAG c1735890vAG = new C1735890vAG((ViewStub) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4);
            c1735890vAG.b.add(new InterfaceC569380MEr(this, c1735890vAG) { // from class: X.0utB
                public final InterfaceC1725340utF<SOURCE> LIZ;
                public final /* synthetic */ InteractiveUI LIZIZ;

                @Override // X.InterfaceC569380MEr
                public final void LIZJ(InterfaceC1725230ut4 source) {
                    Intrinsics.checkNotNullParameter(source, "source");
                }

                @Override // X.InterfaceC569380MEr
                public final void LIZIZ(boolean z) {
                    this.LIZIZ.getLogic().handlePlayerStopped(this.LIZ, z);
                    this.LIZIZ.isPlaying = false;
                    IMLog2.LJIIJ(IMModuleTag.MANGO_DANMU, "isPlaying = false", null);
                }

                {
                    Intrinsics.checkNotNullParameter(c1735890vAG, "player");
                    this.LIZIZ = this;
                    this.LIZ = c1735890vAG;
                }

                @Override // X.InterfaceC569380MEr
                public final void LIZ(InterfaceC1725230ut4 source, int i) {
                    Intrinsics.checkNotNullParameter(source, "source");
                    this.LIZIZ.getLogic().handlePlayerStarted(this.LIZ, source);
                    this.LIZIZ.isPlaying = true;
                    IMLog2.LJIIJ(IMModuleTag.MANGO_DANMU, "isPlaying = true", null);
                }
            });
            this.mIPlayers.add(c1735890vAG);
        }
        if (C1725410utM.LIZ.LJ(sessionInfo.getConversationId(), true, !sessionInfo.isSingleChat())) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ld__res_0x7f0a4d7e);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
            final C569360MEp c569360MEp = new C569360MEp((ViewStub) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5);
            c569360MEp.b.add(new InterfaceC569380MEr(this, c569360MEp) { // from class: X.0utB
                public final InterfaceC1725340utF<SOURCE> LIZ;
                public final /* synthetic */ InteractiveUI LIZIZ;

                @Override // X.InterfaceC569380MEr
                public final void LIZJ(InterfaceC1725230ut4 source) {
                    Intrinsics.checkNotNullParameter(source, "source");
                }

                @Override // X.InterfaceC569380MEr
                public final void LIZIZ(boolean z) {
                    this.LIZIZ.getLogic().handlePlayerStopped(this.LIZ, z);
                    this.LIZIZ.isPlaying = false;
                    IMLog2.LJIIJ(IMModuleTag.MANGO_DANMU, "isPlaying = false", null);
                }

                {
                    Intrinsics.checkNotNullParameter(c569360MEp, "player");
                    this.LIZIZ = this;
                    this.LIZ = c569360MEp;
                }

                @Override // X.InterfaceC569380MEr
                public final void LIZ(InterfaceC1725230ut4 source, int i) {
                    Intrinsics.checkNotNullParameter(source, "source");
                    this.LIZIZ.getLogic().handlePlayerStarted(this.LIZ, source);
                    this.LIZIZ.isPlaying = true;
                    IMLog2.LJIIJ(IMModuleTag.MANGO_DANMU, "isPlaying = true", null);
                }
            });
            this.mIPlayers.add(c569360MEp);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InteractiveUI(InterfaceC1728110uxi ripsContext, InterfaceC1715960ue7 interfaceC1715960ue7) {
        super(ripsContext, false, false, TaskPriority.Low, TaskPriority.Low, DisplayTiming.AfterFirstFrame, false);
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
        setDisplayTiming(DisplayTiming.Lazy);
        this.listApi$delegate = getInjectionAware().LJIIIZ(this, ListApi.class, null);
        this.mIPlayers = new ArrayList();
        this.panelApi$delegate = getInjectionAware().LJIIIZ(this, PanelApi.class, null);
        this.chatScreenSizeLogic$delegate = getInjectionAware().LJI(this, ChatScreenSizeLogic.class, null);
        this.enableDanmuEmojiAnimate$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS332S0000000_34.get$arr$(342));
        this.enableDanmuEmojiSwitch$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS332S0000000_34.get$arr$(343));
        this.sessionInfo = (SessionInfo) getInjectionAware().get(SessionInfo.class, null);
    }
}
