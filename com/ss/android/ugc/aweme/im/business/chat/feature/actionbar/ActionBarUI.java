package com.ss.android.ugc.aweme.im.business.chat.feature.actionbar;

import X.C1032750csA;
import X.C1220440hkt;
import X.C1718430ui6;
import X.C1720120ukp;
import X.C1720140ukr;
import X.C1720520ulT;
import X.C1721630unG;
import X.C1721640unH;
import X.C1721670unK;
import X.C1721850unc;
import X.C1722330uoO;
import X.C1723700uqb;
import X.C1728870uyw;
import X.C1729980v0j;
import X.C1750190vXK;
import X.C2257108m6;
import X.C514290JzU;
import X.C558270LoE;
import X.InterfaceC1216830hf4;
import X.InterfaceC1728110uxi;
import X.InterfaceC1734620v8D;
import Y.AUListenerS189S0100000_1;
import Y.AUListenerS190S0100000_2;
import Y.AUListenerS214S0200000_13;
import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.LinearInterpolator;
import android.view.animation.PathInterpolator;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.im.sugar.input.IMViewExtKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.common.utils.UExKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.abtest.ABIMExperienceOptPart1;
import com.ss.android.ugc.aweme.im.business.chat.feature.actionbar.ActionBarUI;
import com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.rips.ListApi;
import com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.rips.ListLogicApi;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.drawer.ImInputDrawerExp;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.old.InputApi;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.panel.PanelApi;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.panel.SoftInputResizeFuncLayoutView;
import com.ss.android.ugc.aweme.im.business.chat.feature.quickalbum.AlbumQuickSendApi;
import com.ss.android.ugc.aweme.im.business.chat.root.ChatRoomRootUIApi;
import com.ss.android.ugc.aweme.im.business.chat.root.monitor.imperf.ImPerfMonitor;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.input.actionbar.schema.SupportSchemaUtils;
import com.ss.android.ugc.aweme.im.sdk.resource.ActionbarButtonConf;
import com.ss.android.ugc.aweme.im.sdk.resource.StraExitConfig;
import com.ss.android.ugc.aweme.im.sdk.utils.IMKevaConfig;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.rips.DisplayTiming;
import com.ss.android.ugc.aweme.rips.RipsLiveDataDslKt;
import com.ss.android.ugc.aweme.rips.RipsUI;
import com.ss.android.ugc.aweme.rips.TaskPriority;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;
import kotlin.jvm.internal.AFLambdaS332S0000000_34;
import kotlin.jvm.internal.ALambdaS865S0100000_34;
import kotlin.jvm.internal.ALambdaS918S0100000_34;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import t.TimonTransmit;

/* loaded from: classes29.dex */
public class ActionBarUI extends RipsUI<ActionBarLogic, C1720120ukp> {
    public static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    public final int BG_PRIMARY;
    public final Drawable DRAWABLE_ORIGIN_ROOT_BG;
    public final int MIN_HEIGHT;
    public final Lazy actionDecoration$delegate;
    public final Lazy actionDecorationFansGroup$delegate;
    public final long animateDuration;
    public final Lazy bigActionBarItemDecoration$delegate;
    public final ReadOnlyProperty chatRoomRootUIApi$delegate;
    public int curBtnStyle;
    public final List<C1721670unK> data;
    public boolean inited;
    public final ReadOnlyProperty inputApi$delegate;
    public final Lazy linearLayoutManager$delegate;
    public final ReadOnlyProperty listApi$delegate;
    public final ReadOnlyProperty listLogicApi$delegate;
    public C1720140ukr monitor;
    public int originRootBG;
    public final ReadOnlyProperty panelApi$delegate;
    public final ReadOnlyProperty quickAlbumApi$delegate;
    public RecyclerView recyclerView;
    public final SessionInfo sessionInfo;
    public final boolean showStrangerBar;
    public long time;
    public View uiView;

    private final void initListener() {
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public int layoutResource() {
        return R.layout.__res_0x7f0d18d6;
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    public final long getAnimateDuration() {
        return this.animateDuration;
    }

    public final List<C1721670unK> getData() {
        return this.data;
    }

    public final boolean getInited() {
        return this.inited;
    }

    public final RecyclerView getRecyclerView() {
        return this.recyclerView;
    }

    public final SessionInfo getSessionInfo() {
        return this.sessionInfo;
    }

    public final long getTime() {
        return this.time;
    }

    private final void adjustWallpaper() {
        View view = this.uiView;
        if (view != null) {
            view.setBackgroundColor(0);
        }
    }

    private final ChatRoomRootUIApi getChatRoomRootUIApi() {
        return (ChatRoomRootUIApi) this.chatRoomRootUIApi$delegate.getValue(this, $$delegatedProperties[4]);
    }

    private final LinearLayoutManager getLinearLayoutManager() {
        return (LinearLayoutManager) this.linearLayoutManager$delegate.getValue();
    }

    public final C1220440hkt getActionDecoration() {
        return (C1220440hkt) this.actionDecoration$delegate.getValue();
    }

    public final C1220440hkt getActionDecorationFansGroup() {
        return (C1220440hkt) this.actionDecorationFansGroup$delegate.getValue();
    }

    public final C2257108m6 getBigActionBarItemDecoration() {
        return (C2257108m6) this.bigActionBarItemDecoration$delegate.getValue();
    }

    public final InputApi getInputApi() {
        return (InputApi) this.inputApi$delegate.getValue(this, $$delegatedProperties[1]);
    }

    public final ListApi getListApi() {
        return (ListApi) this.listApi$delegate.getValue(this, $$delegatedProperties[0]);
    }

    public final ListLogicApi getListLogicApi() {
        return (ListLogicApi) this.listLogicApi$delegate.getValue(this, $$delegatedProperties[3]);
    }

    public final PanelApi getPanelApi() {
        return (PanelApi) this.panelApi$delegate.getValue(this, $$delegatedProperties[2]);
    }

    public final AlbumQuickSendApi getQuickAlbumApi() {
        return (AlbumQuickSendApi) this.quickAlbumApi$delegate.getValue(this, $$delegatedProperties[5]);
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public C1720120ukp initialState() {
        return new C1720120ukp(new ArrayList(), 96);
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public void onCreate() {
        super.onCreate();
        this.time = System.currentTimeMillis();
    }

    private final void resetToNoWallpaper() {
        int i;
        View view = this.uiView;
        if (view != null) {
            String str = C1720520ulT.LIZ;
            if (C1720520ulT.LIZJ) {
                i = C1720520ulT.LIZLLL;
            } else {
                i = this.BG_PRIMARY;
            }
            view.setBackgroundColor(i);
        }
        View view2 = this.uiView;
        if (view2 != null) {
            view2.setBackground(this.DRAWABLE_ORIGIN_ROOT_BG);
        }
    }

    private final void showRecycleView() {
        RecyclerView recyclerView = this.recyclerView;
        if (recyclerView != null) {
            recyclerView.setAlpha(1.0f);
        }
        RecyclerView recyclerView2 = this.recyclerView;
        if (recyclerView2 != null) {
            recyclerView2.setVisibility(0);
        }
        RecyclerView recyclerView3 = this.recyclerView;
        if (recyclerView3 != null) {
            IMViewExtKt.LIZIZ(recyclerView3, -2);
        }
    }

    public final void checkRootColor() {
        if (C1722330uoO.LIZ(Boolean.valueOf(this.sessionInfo.getFromHalfScreen()), this.sessionInfo.getConversationId())) {
            adjustWallpaper();
        } else {
            resetToNoWallpaper();
        }
    }

    public final void hideRecycleView() {
        RecyclerView recyclerView = this.recyclerView;
        if (recyclerView != null) {
            recyclerView.setAlpha(1.0f);
        }
        RecyclerView recyclerView2 = this.recyclerView;
        if (recyclerView2 != null) {
            recyclerView2.setVisibility(8);
        }
        RecyclerView recyclerView3 = this.recyclerView;
        if (recyclerView3 != null) {
            IMViewExtKt.LIZIZ(recyclerView3, -2);
        }
    }

    private final void listenChatBGChange() {
        LiveData<C558270LoE> chatBgChange;
        ChatRoomRootUIApi chatRoomRootUIApi = getChatRoomRootUIApi();
        if (chatRoomRootUIApi != null && (chatBgChange = chatRoomRootUIApi.getChatBgChange()) != null) {
            chatBgChange.observe((LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null), new C514290JzU(new ALambdaS918S0100000_34(this, 48)));
        }
    }

    private final void observeUIEvent() {
        getLogic().getNotifyEvent().observe((LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null), new C514290JzU(new ALambdaS918S0100000_34(this, 49)));
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(ActionBarUI.class, "listApi", "getListApi()Lcom/ss/android/ugc/aweme/im/business/chat/feature/chatlist/rips/ListApi;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(ActionBarUI.class, "inputApi", "getInputApi()Lcom/ss/android/ugc/aweme/im/business/chat/feature/input/old/InputApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(ActionBarUI.class, "panelApi", "getPanelApi()Lcom/ss/android/ugc/aweme/im/business/chat/feature/input/panel/PanelApi;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(ActionBarUI.class, "listLogicApi", "getListLogicApi()Lcom/ss/android/ugc/aweme/im/business/chat/feature/chatlist/rips/ListLogicApi;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(ActionBarUI.class, "chatRoomRootUIApi", "getChatRoomRootUIApi()Lcom/ss/android/ugc/aweme/im/business/chat/root/ChatRoomRootUIApi;", 0);
        Reflection.property1(propertyReference1Impl5);
        PropertyReference1Impl propertyReference1Impl6 = new PropertyReference1Impl(ActionBarUI.class, "quickAlbumApi", "getQuickAlbumApi()Lcom/ss/android/ugc/aweme/im/business/chat/feature/quickalbum/AlbumQuickSendApi;", 0);
        Reflection.property1(propertyReference1Impl6);
        $$delegatedProperties = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5, propertyReference1Impl6};
    }

    private final void observeUIState() {
        LiveData<C558270LoE> chatBgChange;
        RecyclerView recyclerView = this.recyclerView;
        if (recyclerView != null) {
            recyclerView.setLayoutManager(getLinearLayoutManager());
        }
        RecyclerView recyclerView2 = this.recyclerView;
        if (recyclerView2 != null) {
            recyclerView2.addItemDecoration(getActionDecoration());
        }
        RecyclerView recyclerView3 = this.recyclerView;
        if (recyclerView3 != null) {
            getInjectionAware().get(FragmentActivity.class, null);
            recyclerView3.setAdapter(new C1721630unG(this.monitor));
        }
        RipsLiveDataDslKt.LIZIZ(getUiState(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.im.business.chat.feature.actionbar.ActionBarUI.observeUIState.1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C1720120ukp) obj).b;
            }
        }).observe((LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null), new C514290JzU(new ALambdaS918S0100000_34(this, 50)));
        RipsLiveDataDslKt.LIZIZ(getUiState(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.im.business.chat.feature.actionbar.ActionBarUI.observeUIState.3
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Boolean.valueOf(((C1720120ukp) obj).f);
            }
        }).observe((LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null), new C514290JzU(new ALambdaS918S0100000_34(this, 51)));
        RipsLiveDataDslKt.LIZIZ(getUiState(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.im.business.chat.feature.actionbar.ActionBarUI.observeUIState.5
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Boolean.valueOf(((C1720120ukp) obj).e);
            }
        }).observe((LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null), new C514290JzU(new ALambdaS918S0100000_34(this, 52)));
        if (!ImInputDrawerExp.LIZ(Integer.valueOf(this.sessionInfo.getChatType())) && (chatBgChange = getChatRoomRootUIApi().getChatBgChange()) != null) {
            chatBgChange.observe((LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null), new C514290JzU(new ALambdaS918S0100000_34(this, 53)));
        }
        if (this.showStrangerBar) {
            hideWithOwnTransition$default(this, false, "strangerBar-show", null, 4, null);
        }
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public void onDestroy() {
        RecyclerView.Adapter adapter;
        C1721630unG c1721630unG;
        String conversationId;
        Map<String, String> map;
        String conversationId2;
        List<C1721670unK> list;
        List<StraExitConfig> listLJFF;
        ActionbarButtonConf actionbarButtonConf;
        super.onDestroy();
        C1720120ukp value = getUiState().getValue();
        if (value != null && (list = value.b) != null) {
            for (C1721670unK c1721670unK : list) {
                String conveId = this.sessionInfo.getConversationId();
                C1721850unc c1721850unc = c1721670unK.LJJII;
                if (c1721850unc != null && (actionbarButtonConf = c1721850unc.LJJI) != null) {
                    listLJFF = actionbarButtonConf.LJFF();
                } else {
                    listLJFF = null;
                }
                Intrinsics.checkNotNullParameter(conveId, "conveId");
                if (listLJFF != null && !listLJFF.isEmpty()) {
                    for (StraExitConfig straExitConfig : listLJFF) {
                        String exitTrigger = straExitConfig.getExitTrigger();
                        StraExitConfig.Companion.getClass();
                        if (Intrinsics.areEqual(exitTrigger, StraExitConfig.EXIT_TRIGGER_EXIT_CONVERSATION)) {
                            C1729980v0j.LJ(conveId, straExitConfig, false);
                        }
                    }
                }
            }
        }
        RecyclerView recyclerView = this.recyclerView;
        if (recyclerView != null) {
            adapter = recyclerView.getAdapter();
        } else {
            adapter = null;
        }
        if (adapter instanceof C1721630unG) {
            c1721630unG = (C1721630unG) adapter;
        } else {
            c1721630unG = null;
        }
        if (c1721630unG != null) {
            c1721630unG.hide();
            for (C1721670unK data : c1721630unG.c) {
                SessionInfo sessionInfo = c1721630unG.d;
                if (sessionInfo == null || (conversationId = sessionInfo.getConversationId()) == null) {
                    conversationId = "";
                }
                Intrinsics.checkNotNullParameter(data, "data");
                if (ActionbarMobHelper.LIZJ(conversationId).LIZ.containsKey(ActionbarMobHelper.LIZLLL(data))) {
                    List<? extends Map<String, String>> list2 = data.LJJ;
                    if (list2 != null) {
                        map = list2.get(0);
                    } else {
                        map = null;
                    }
                    String strLIZ = C1723700uqb.LIZ(null, map);
                    SessionInfo sessionInfo2 = c1721630unG.d;
                    if (sessionInfo2 != null) {
                        conversationId2 = sessionInfo2.getConversationId();
                    } else {
                        conversationId2 = null;
                    }
                    SupportSchemaUtils.LIZJ("exit_conversation", strLIZ, conversationId2);
                }
            }
        }
        String conversationId3 = this.sessionInfo.getConversationId();
        Intrinsics.checkNotNullParameter(conversationId3, "conversationId");
        C1721640unH c1721640unHLIZJ = ActionbarMobHelper.LIZIZ;
        if (c1721640unHLIZJ == null) {
            c1721640unHLIZJ = ActionbarMobHelper.LIZJ(conversationId3);
        }
        ((LinkedHashMap) c1721640unHLIZJ.LIZ).clear();
        ((LinkedHashMap) c1721640unHLIZJ.LIZIZ).clear();
        ActionbarMobHelper.LIZIZ = null;
    }

    public final void setInited(boolean z) {
        this.inited = z;
    }

    public final void setRecyclerView(RecyclerView recyclerView) {
        this.recyclerView = recyclerView;
    }

    public final void setTime(long j) {
        this.time = j;
    }

    public final void initAdapter(List<C1721670unK> list) {
        C1721630unG c1721630unG;
        RecyclerView recyclerView = this.recyclerView;
        RecyclerView.Adapter adapter = null;
        if (recyclerView != null) {
            adapter = recyclerView.getAdapter();
        }
        if ((adapter instanceof C1721630unG) && (c1721630unG = (C1721630unG) adapter) != null) {
            SessionInfo sessionInfo = this.sessionInfo;
            c1721630unG.d = sessionInfo;
            if (C1722330uoO.LIZ(Boolean.valueOf(this.sessionInfo.getFromHalfScreen()), sessionInfo.getConversationId())) {
                c1721630unG.e = Boolean.TRUE;
            }
            List<C1721670unK> list2 = this.data;
            Intrinsics.checkNotNullParameter(list2, "<set-?>");
            c1721630unG.c = list2;
        }
    }

    public final void notifyRvItems(C558270LoE c558270LoE) {
        C1721630unG c1721630unG;
        if (!this.sessionInfo.getFromHalfScreen()) {
            RecyclerView recyclerView = this.recyclerView;
            RecyclerView.Adapter adapter = null;
            if (recyclerView != null) {
                adapter = recyclerView.getAdapter();
            }
            if ((adapter instanceof C1721630unG) && (c1721630unG = (C1721630unG) adapter) != null) {
                c1721630unG.e = Boolean.valueOf(c558270LoE.LIZIZ);
                c1721630unG.notifyDataSetChanged();
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public View onCreateView(ViewGroup parent) {
        RecyclerView recyclerView;
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewOnCreateView = super.onCreateView(parent);
        this.uiView = viewOnCreateView;
        if (viewOnCreateView != null) {
            recyclerView = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewOnCreateView, R.id.wl1);
        } else {
            recyclerView = null;
        }
        this.recyclerView = recyclerView;
        if (ImInputDrawerExp.LIZ(Integer.valueOf(this.sessionInfo.getChatType()))) {
            checkRootColor();
            listenChatBGChange();
        }
        View view = this.uiView;
        Intrinsics.checkNotNull(view);
        return view;
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public void onViewCreated(View myView) {
        Intrinsics.checkNotNullParameter(myView, "myView");
        super.onViewCreated(myView);
        C1720140ukr c1720140ukr = new C1720140ukr(this.sessionInfo);
        c1720140ukr.LJFF = ImPerfMonitor.LJJ(this.sessionInfo.getConversationId());
        this.monitor = c1720140ukr;
        c1720140ukr.LIZLLL = System.currentTimeMillis();
        initView(getRootView());
        observeUIState();
        observeUIEvent();
        initListener();
    }

    private final void hideBigAcb(boolean z) {
        long jLIZJ;
        final RecyclerView recyclerView = this.recyclerView;
        if (recyclerView != null) {
            final SoftInputResizeFuncLayoutView softInputResizeFuncLayoutView = (SoftInputResizeFuncLayoutView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getRootView(), R.id.s16);
            final int height = recyclerView.getHeight();
            InterfaceC1216830hf4 interfaceC1216830hf4OnKeyBoardAnimator = getPanelApi().onKeyBoardAnimator();
            if (interfaceC1216830hf4OnKeyBoardAnimator != null) {
                jLIZJ = interfaceC1216830hf4OnKeyBoardAnimator.LIZJ(true);
            } else {
                jLIZJ = this.animateDuration;
            }
            if (softInputResizeFuncLayoutView != null && z) {
                softInputResizeFuncLayoutView.getAnimatorHelper().LJIILLIIL = new InterfaceC1734620v8D() { // from class: X.0unS
                    @Override // X.InterfaceC1734620v8D
                    public final void onAnimationStart() {
                    }

                    @Override // X.InterfaceC1734620v8D
                    public final void onAnimationEnd() {
                        this.hideRecycleView();
                        softInputResizeFuncLayoutView.getAnimatorHelper().LJIILLIIL = null;
                    }

                    @Override // X.InterfaceC1734620v8D
                    public final void LIZ(int i, int i2) {
                        IMModuleTag iMModuleTag = IMModuleTag.ActionBar;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("hideBigAcb onUpdateBottomMargin aniHeight = ");
                        sb.append(i);
                        sb.append(" fromHeight = ");
                        sb.append(i2);
                        sb.append(" maxHeight = ");
                        sb.append(height);
                        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
                        int iMax = Math.max(height - (i - i2), 0);
                        IMViewExtKt.LIZIZ(recyclerView, iMax);
                        if (iMax == 0) {
                            this.hideRecycleView();
                            softInputResizeFuncLayoutView.getAnimatorHelper().LJIILLIIL = null;
                        }
                    }
                };
            } else {
                ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(height, 0);
                valueAnimatorOfInt.addUpdateListener(new AUListenerS190S0100000_2(recyclerView, 20));
                Intrinsics.checkNotNull(valueAnimatorOfInt);
                TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfInt, new Animator.AnimatorListener() { // from class: X.0unW
                    public DelegateAnimatorListener _d_p;

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationCancel(Animator animator) {
                        Intrinsics.checkNotNullParameter(animator, "animator");
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationRepeat(Animator animator) {
                        Intrinsics.checkNotNullParameter(animator, "animator");
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationStart(Animator animator) {
                        Intrinsics.checkNotNullParameter(animator, "animator");
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationEnd(Animator animator) {
                        Intrinsics.checkNotNullParameter(animator, "animator");
                        this.a.hideRecycleView();
                    }
                });
                valueAnimatorOfInt.setDuration(jLIZJ / 2);
                valueAnimatorOfInt.start();
            }
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
            valueAnimatorOfFloat.addUpdateListener(new AUListenerS189S0100000_1((Object) recyclerView, 167));
            valueAnimatorOfFloat.setInterpolator(new LinearInterpolator());
            valueAnimatorOfFloat.setDuration(jLIZJ / 2);
            valueAnimatorOfFloat.start();
        }
    }

    private final void initView(View view) {
        List<C1721670unK> list;
        Integer numValueOf;
        RecyclerView recyclerView = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.wl1);
        this.recyclerView = recyclerView;
        C1720140ukr c1720140ukr = this.monitor;
        if (c1720140ukr != null) {
            C1728870uyw c1728870uyw = new C1728870uyw();
            C1032750csA c1032750csA = c1720140ukr.LIZIZ;
            c1728870uyw.LIZ = c1032750csA;
            c1032750csA.LIZLLL();
            if (recyclerView != null) {
                recyclerView.setRecycledViewPool(c1728870uyw);
            }
        }
        C1720120ukp value = getUiState().getValue();
        if (value != null) {
            list = value.b;
        } else {
            list = null;
        }
        IMModuleTag iMModuleTag = IMModuleTag.ActionBar;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("initView dataList.size=");
        if (list != null) {
            numValueOf = Integer.valueOf(list.size());
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        IMLog2.LIZ(iMModuleTag, StringBuilderCache.release(sb), null);
        IMKevaConfig.Companion.getClass();
        if (C1750190vXK.LIZ().hasActionbar(this.sessionInfo.getConversationId()) && getLogic().shouldShow() && getLogic().shouldPreShow()) {
            getMyView().setMinimumHeight(this.MIN_HEIGHT);
            EventBusWrapper.post(new C1718430ui6(false));
        }
        if (list == null || list.isEmpty()) {
            getInputApi().adjustActionBar(false);
            hideWithOwnTransition$default(this, false, "init", null, 4, null);
        }
    }

    public final void initLayoutManager(List<C1721670unK> list) {
        if (list != null && !list.isEmpty()) {
            int i = list.get(0).LJIILJJIL;
            if (i == this.curBtnStyle) {
                return;
            }
            this.curBtnStyle = i;
            RecyclerView recyclerView = this.recyclerView;
            if (recyclerView == null) {
                return;
            }
            if (i == 1) {
                recyclerView.setLayoutManager(new GridLayoutManager(getMyView().getContext(), 3, 1, false));
            } else {
                recyclerView.setLayoutManager(getLinearLayoutManager());
                if (i != -400 && i != -300) {
                    if (i != 1) {
                        removeItemDecorIf(recyclerView, new ALambdaS918S0100000_34(this, 47));
                        if (hasDecor(recyclerView, getActionDecoration())) {
                            return;
                        }
                        recyclerView.addItemDecoration(getActionDecoration());
                        return;
                    }
                } else {
                    removeItemDecorIf(recyclerView, new ALambdaS918S0100000_34(this, 45));
                    if (hasDecor(recyclerView, getActionDecorationFansGroup())) {
                        return;
                    }
                    recyclerView.addItemDecoration(getActionDecorationFansGroup());
                    return;
                }
            }
            removeItemDecorIf(recyclerView, new ALambdaS918S0100000_34(this, 46));
            if (!hasDecor(recyclerView, getBigActionBarItemDecoration())) {
                recyclerView.addItemDecoration(getBigActionBarItemDecoration());
                return;
            }
            return;
        }
        this.curBtnStyle = -1;
    }

    private final boolean hasDecor(RecyclerView recyclerView, RecyclerView.ItemDecoration itemDecoration) {
        int itemDecorationCount = recyclerView.getItemDecorationCount();
        for (int i = 0; i < itemDecorationCount; i++) {
            RecyclerView.ItemDecoration itemDecorationAt = recyclerView.getItemDecorationAt(i);
            Intrinsics.checkNotNullExpressionValue(itemDecorationAt, "getItemDecorationAt(...)");
            if (Intrinsics.areEqual(itemDecorationAt, itemDecoration)) {
                return true;
            }
        }
        return false;
    }

    private final void removeItemDecorIf(RecyclerView recyclerView, Function1<? super RecyclerView.ItemDecoration, Boolean> function1) {
        int itemDecorationCount = recyclerView.getItemDecorationCount();
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < itemDecorationCount; i++) {
            RecyclerView.ItemDecoration itemDecorationAt = recyclerView.getItemDecorationAt(i);
            Intrinsics.checkNotNullExpressionValue(itemDecorationAt, "getItemDecorationAt(...)");
            if (function1.invoke(itemDecorationAt).booleanValue()) {
                arrayList.add(itemDecorationAt);
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            recyclerView.removeItemDecoration((RecyclerView.ItemDecoration) it.next());
        }
    }

    public final void switchAcb(final RecyclerView recyclerView, final List<C1721670unK> list) {
        final int i = this.MIN_HEIGHT;
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(BigCardActionbarButtonViewHolder.g.getValue().intValue() * (((this.data.size() - 1) / 3) + 1), 0);
        valueAnimatorOfInt.addUpdateListener(new AUListenerS190S0100000_2(recyclerView, 21));
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
        valueAnimatorOfFloat.addUpdateListener(new AUListenerS189S0100000_1((Object) recyclerView, 170));
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(valueAnimatorOfFloat);
        animatorSet.playTogether(valueAnimatorOfInt);
        AnimatorSet duration = animatorSet.setDuration(100L);
        if (duration != null) {
            TimonTransmit.android_animation_Animator_addListener(duration, new Animator.AnimatorListener() { // from class: X.0MAq
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationCancel(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationRepeat(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationStart(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animation) {
                    RecyclerView.Adapter adapter;
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    this.a.initLayoutManager(list);
                    this.a.getData().clear();
                    this.a.getData().addAll(list);
                    RecyclerView recyclerView2 = recyclerView;
                    if (recyclerView2 != null && (adapter = recyclerView2.getAdapter()) != null) {
                        adapter.notifyDataSetChanged();
                    }
                    ValueAnimator valueAnimatorOfInt2 = ValueAnimator.ofInt(0, i);
                    valueAnimatorOfInt2.addUpdateListener(new AUListenerS214S0200000_13(recyclerView, this.a, 2));
                    ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
                    valueAnimatorOfFloat2.addUpdateListener(new AUListenerS189S0100000_1((Object) recyclerView, 169));
                    AnimatorSet animatorSet2 = new AnimatorSet();
                    animatorSet2.playTogether(valueAnimatorOfFloat2);
                    animatorSet2.playTogether(valueAnimatorOfInt2);
                    final RecyclerView recyclerView3 = recyclerView;
                    TimonTransmit.android_animation_Animator_addListener(animatorSet2, new Animator.AnimatorListener() { // from class: X.0LlA
                        public DelegateAnimatorListener _d_p;

                        @Override // android.animation.Animator.AnimatorListener
                        public final void onAnimationCancel(Animator animator) {
                            Intrinsics.checkNotNullParameter(animator, "animator");
                        }

                        @Override // android.animation.Animator.AnimatorListener
                        public final void onAnimationRepeat(Animator animator) {
                            Intrinsics.checkNotNullParameter(animator, "animator");
                        }

                        @Override // android.animation.Animator.AnimatorListener
                        public final void onAnimationStart(Animator animator) {
                            Intrinsics.checkNotNullParameter(animator, "animator");
                        }

                        @Override // android.animation.Animator.AnimatorListener
                        public final void onAnimationEnd(Animator animator) {
                            Intrinsics.checkNotNullParameter(animator, "animator");
                            IMViewExtKt.LIZIZ(recyclerView3, -2);
                        }
                    });
                    animatorSet2.setDuration(200L);
                    animatorSet2.setInterpolator(new PathInterpolator(0.0f, 0.4f, 0.2f, 1.0f));
                    animatorSet2.start();
                }
            });
            duration.setInterpolator(new LinearInterpolator());
            duration.start();
        }
    }

    private final void showBigAcb(boolean z, final boolean z2) {
        final int iIntValue;
        long jLIZJ;
        InterfaceC1216830hf4 interfaceC1216830hf4OnKeyBoardAnimator;
        final RecyclerView recyclerView = this.recyclerView;
        if (recyclerView != null) {
            final SoftInputResizeFuncLayoutView softInputResizeFuncLayoutView = (SoftInputResizeFuncLayoutView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getRootView(), R.id.s16);
            if (this.curBtnStyle == 1) {
                iIntValue = BigCardActionbarButtonViewHolder.g.getValue().intValue() * (((this.data.size() - 1) / 3) + 1);
            } else {
                iIntValue = this.MIN_HEIGHT;
            }
            PanelApi panelApi = getPanelApi();
            if (panelApi != null && (interfaceC1216830hf4OnKeyBoardAnimator = panelApi.onKeyBoardAnimator()) != null) {
                jLIZJ = interfaceC1216830hf4OnKeyBoardAnimator.LIZJ(false);
            } else {
                jLIZJ = this.animateDuration;
            }
            if (softInputResizeFuncLayoutView != null && z) {
                softInputResizeFuncLayoutView.getAnimatorHelper().LJIILLIIL = new InterfaceC1734620v8D() { // from class: X.0unR
                    @Override // X.InterfaceC1734620v8D
                    public final void onAnimationEnd() {
                        softInputResizeFuncLayoutView.getAnimatorHelper().LJIILLIIL = null;
                        IMViewExtKt.LIZIZ(recyclerView, -2);
                    }

                    @Override // X.InterfaceC1734620v8D
                    public final void onAnimationStart() {
                        AlbumQuickSendApi quickAlbumApi = this.getQuickAlbumApi();
                        if (quickAlbumApi != null) {
                            quickAlbumApi.forceEndAnima();
                        }
                        recyclerView.setVisibility(0);
                    }

                    @Override // X.InterfaceC1734620v8D
                    public final void LIZ(int i, int i2) {
                        IMModuleTag iMModuleTag = IMModuleTag.ActionBar;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("showBigAcb onUpdateBottomMargin aniHeight = ");
                        sb.append(i);
                        sb.append(" fromHeight = ");
                        sb.append(i2);
                        sb.append(" maxHeight =");
                        sb.append(iIntValue);
                        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
                        if (z2) {
                            recyclerView.setVisibility(0);
                        }
                        int iMin = Math.min(i2 - i, iIntValue);
                        IMViewExtKt.LIZIZ(recyclerView, iMin);
                        if (iMin == iIntValue) {
                            softInputResizeFuncLayoutView.getAnimatorHelper().LJIILLIIL = null;
                        }
                    }
                };
            } else {
                ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(0, iIntValue);
                valueAnimatorOfInt.addUpdateListener(new AUListenerS214S0200000_13(recyclerView, this, 1));
                Intrinsics.checkNotNull(valueAnimatorOfInt);
                TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfInt, new Animator.AnimatorListener() { // from class: X.0MAs
                    public DelegateAnimatorListener _d_p;

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationCancel(Animator animator) {
                        Intrinsics.checkNotNullParameter(animator, "animator");
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationRepeat(Animator animator) {
                        Intrinsics.checkNotNullParameter(animator, "animator");
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationStart(Animator animator) {
                        Intrinsics.checkNotNullParameter(animator, "animator");
                        recyclerView.setVisibility(0);
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationEnd(Animator animator) {
                        Intrinsics.checkNotNullParameter(animator, "animator");
                        IMViewExtKt.LIZIZ(recyclerView, -2);
                        RecyclerView recyclerView2 = recyclerView;
                        final ActionBarUI actionBarUI = this;
                        TimonTransmit.android_view_View_post(recyclerView2, new Runnable() { // from class: X.0MAr
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                actionBarUI.getLogic().updateInputPanelHeight();
                            }
                        });
                    }
                });
                valueAnimatorOfInt.setDuration(jLIZJ / 2);
                valueAnimatorOfInt.start();
            }
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            valueAnimatorOfFloat.addUpdateListener(new AUListenerS189S0100000_1((Object) recyclerView, 168));
            valueAnimatorOfFloat.setInterpolator(new LinearInterpolator());
            valueAnimatorOfFloat.setDuration(jLIZJ / 2);
            valueAnimatorOfFloat.start();
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public ActionBarUI(InterfaceC1728110uxi ripsContext, DisplayTiming displayTiming) {
        boolean zBooleanValue;
        Drawable drawable;
        DisplayTiming displayTiming2 = displayTiming;
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
        super(ripsContext, false, true, TaskPriority.Low, TaskPriority.Low, displayTiming2 == null ? DisplayTiming.WithFirstFrame : displayTiming2, false);
        this.data = new ArrayList();
        this.sessionInfo = (SessionInfo) getInjectionAware().get(SessionInfo.class, null);
        this.listApi$delegate = getInjectionAware().LJIIIZ(this, ListApi.class, null);
        this.inputApi$delegate = getInjectionAware().LJIIIZ(this, InputApi.class, null);
        this.panelApi$delegate = getInjectionAware().LJIIIZ(this, PanelApi.class, null);
        this.listLogicApi$delegate = getInjectionAware().LJIIIZ(this, ListLogicApi.class, null);
        this.chatRoomRootUIApi$delegate = getInjectionAware().LJIIIZ(this, ChatRoomRootUIApi.class, null);
        Boolean bool = (Boolean) getInjectionAware().LIZ(Boolean.class, "showStrangerBar");
        if (bool != null) {
            zBooleanValue = bool.booleanValue();
        } else {
            zBooleanValue = false;
        }
        this.showStrangerBar = zBooleanValue;
        this.animateDuration = 200L;
        this.curBtnStyle = -1;
        this.quickAlbumApi$delegate = getInjectionAware().LJI(this, AlbumQuickSendApi.class, null);
        this.MIN_HEIGHT = UExKt.LIZIZ(42);
        this.actionDecoration$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS332S0000000_34.get$arr$(298));
        this.actionDecorationFansGroup$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS332S0000000_34.get$arr$(299));
        this.bigActionBarItemDecoration$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(506));
        this.linearLayoutManager$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(this, 159));
        this.originRootBG = R.drawable.im_bg_layout_chat_foot_unselected;
        this.BG_PRIMARY = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(((Context) getInjectionAware().get(Context.class, null)).getResources(), R.color.BGPrimary);
        if (ABIMExperienceOptPart1.LJIILJJIL()) {
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setColor(ABIMExperienceOptPart1.LIZIZ());
            drawable = gradientDrawable;
        } else {
            drawable = AppCompatResources.getDrawable((Context) getInjectionAware().get(Context.class, null), R.drawable.im_bg_layout_chat_foot_unselected);
        }
        this.DRAWABLE_ORIGIN_ROOT_BG = drawable;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0058, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r0, "panelChange") != false) goto L11;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void showWithOwnTransition(boolean r10, java.lang.String r11, java.lang.Boolean r12) {
        /*
            r9 = this;
            com.ss.android.ugc.aweme.im.service.utils.IMModuleTag r3 = com.ss.android.ugc.aweme.im.service.utils.IMModuleTag.ActionBar
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "showWithOwnTransition withAnimation:"
            r1.append(r0)
            r1.append(r10)
            java.lang.String r0 = " from:"
            r1.append(r0)
            r1.append(r11)
            r0 = 32
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r2 = 0
            com.ss.android.ugc.aweme.im.service.utils.IMLog2.LJIIJ(r3, r0, r2)
            android.view.View r0 = r9.getMyView()
            java.lang.String r7 = "null cannot be cast to non-null type android.view.ViewGroup"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0, r7)
            android.view.ViewGroup r0 = (android.view.ViewGroup) r0
            androidx.transition.TransitionManager.LIZ(r0)
            android.view.View r1 = r9.getMyView()
            r0 = 2131399679(0x7f0a93ff, float:1.842019E38)
            android.view.View r6 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r1, r0)
            int r0 = r9.curBtnStyle
            r5 = 0
            r8 = 1
            if (r0 != r8) goto L72
            java.lang.String r1 = "panelChange"
            if (r10 != 0) goto L5a
            androidx.lifecycle.LiveData r0 = r9.getUiState()
            java.lang.Object r0 = r0.getValue()
            X.0ukp r0 = (X.C1720120ukp) r0
            if (r0 == 0) goto L70
            java.lang.String r0 = r0.h
        L54:
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r1)
            if (r0 == 0) goto L72
        L5a:
            androidx.lifecycle.LiveData r0 = r9.getUiState()
            java.lang.Object r0 = r0.getValue()
            X.0ukp r0 = (X.C1720120ukp) r0
            if (r0 == 0) goto L68
            java.lang.String r2 = r0.h
        L68:
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r1)
            r9.showBigAcb(r0, r5)
            return
        L70:
            r0 = r2
            goto L54
        L72:
            long r2 = r9.animateDuration
            if (r10 == 0) goto Lb2
            androidx.transition.TransitionSet r4 = new androidx.transition.TransitionSet
            r4.<init>()
            androidx.transition.Slide r1 = new androidx.transition.Slide
            r0 = 80
            r1.<init>(r0)
            r4.addTransition(r1)
            androidx.transition.Fade r0 = new androidx.transition.Fade
            r0.<init>(r8)
            r4.addTransition(r0)
            r0 = 2
            long r0 = (long) r0
            long r2 = r2 / r0
            r4.setDuration(r2)
            r4.addTarget(r6)
            android.view.View r0 = r9.getMyView()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0, r7)
            android.view.ViewGroup r0 = (android.view.ViewGroup) r0
            androidx.transition.TransitionManager.beginDelayedTransition(r0, r4)
            r6.setVisibility(r5)
            android.view.View r1 = r9.getMyView()
            X.0MAt r0 = new X.0MAt
            r0.<init>()
            t.TimonTransmit.android_view_View_postDelayed(r1, r0, r2)
            return
        Lb2:
            r6.setVisibility(r5)
            android.view.View r1 = r9.getMyView()
            X.0MAu r0 = new X.0MAu
            r0.<init>()
            t.TimonTransmit.android_view_View_post(r1, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.business.chat.feature.actionbar.ActionBarUI.showWithOwnTransition(boolean, java.lang.String, java.lang.Boolean):void");
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x004d, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r0, "panelChange") != false) goto L12;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void hideWithOwnTransition(boolean r12, java.lang.String r13, java.lang.Boolean r14) {
        /*
            Method dump skipped, instructions count: 306
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.business.chat.feature.actionbar.ActionBarUI.hideWithOwnTransition(boolean, java.lang.String, java.lang.Boolean):void");
    }

    public static /* synthetic */ void hideWithOwnTransition$default(ActionBarUI actionBarUI, boolean z, String str, Boolean bool, int i, Object obj) {
        if (obj == null) {
            if ((i & 4) != 0) {
                bool = Boolean.FALSE;
            }
            actionBarUI.hideWithOwnTransition(z, str, bool);
            return;
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: hideWithOwnTransition");
    }
}
