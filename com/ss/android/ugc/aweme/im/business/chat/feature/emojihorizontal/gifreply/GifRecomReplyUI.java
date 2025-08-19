package com.ss.android.ugc.aweme.im.business.chat.feature.emojihorizontal.gifreply;

import X.C05S6;
import X.C0K01;
import X.C1215230hcU;
import X.C1734270v7e;
import X.C1734380v7p;
import X.C558270LoE;
import X.C558860LpB;
import X.C559630LqQ;
import X.C564330Ly0;
import X.HandlerC1734350v7m;
import X.InterfaceC1215250hcW;
import X.InterfaceC1728110uxi;
import Y.ASListenerS16S0100000_26;
import Y.ATListenerS640S0100000_34;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Looper;
import android.os.Message;
import android.util.TypedValue;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.transition.TransitionManager;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.sugar.input.IMViewExtKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.rips.ListApi;
import com.ss.android.ugc.aweme.im.business.chat.feature.emojihorizontal.gifreply.GifRecomReplyUI;
import com.ss.android.ugc.aweme.im.business.chat.feature.emojihorizontal.gifreply.GifSearchPanelLayout;
import com.ss.android.ugc.aweme.im.business.chat.feature.emojihorizontal.gifreply.model.GifReplyBean;
import com.ss.android.ugc.aweme.im.business.chat.feature.emojihorizontal.gifreply.ui.GifRecomReplyAdapter;
import com.ss.android.ugc.aweme.im.business.chat.root.ChatRoomRootUIApi;
import com.ss.android.ugc.aweme.im.sdk.abtest.ImEnterChatRipsOptExp;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.rips.DisplayTiming;
import com.ss.android.ugc.aweme.rips.RipsLiveDataDslKt;
import com.ss.android.ugc.aweme.rips.RipsUI;
import com.ss.android.ugc.aweme.rips.TaskPriority;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.List;
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.ReplaceWith;
import kotlin.jvm.internal.AFLambdaS332S0000000_34;
import kotlin.jvm.internal.AFLambdaS365S0000000_12;
import kotlin.jvm.internal.ALambdaS559S0200000_34;
import kotlin.jvm.internal.ALambdaS865S0100000_34;
import kotlin.jvm.internal.ALambdaS918S0100000_34;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import t.TimonTransmit;

/* loaded from: classes29.dex */
public final class GifRecomReplyUI extends RipsUI<GifRecomReplyLogic, C1734270v7e> {
    public static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    public static final C1734380v7p Companion;
    public final Lazy adapter$delegate;
    public final long animateDuration;
    public View barView;
    public final ReadOnlyProperty chatRoomRootUIApi$delegate;
    public C1215230hcU exposureListener;
    public final C05S6 itemDecoration;
    public final ReadOnlyProperty listApi$delegate;
    public HandlerC1734350v7m mainHandler;
    public GifSearchPanelLayout panelLayout;
    public Drawable panelLayoutBg;
    public RecyclerView recyclerView;
    public final Lazy scrollYClosDetector$delegate;
    public final SessionInfo sessionInfo;

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public int layoutResource() {
        return R.layout.__res_0x7f0d1ace;
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    public final long getAnimateDuration() {
        return this.animateDuration;
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public boolean needDoFirstFrameOpt() {
        return ImEnterChatRipsOptExp.LIZ();
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public void observerDataAfterBootFinish() {
        observeUIState();
        observeEvent();
    }

    private final ChatRoomRootUIApi getChatRoomRootUIApi() {
        return (ChatRoomRootUIApi) this.chatRoomRootUIApi$delegate.getValue(this, $$delegatedProperties[0]);
    }

    private final GestureDetector getScrollYClosDetector() {
        return (GestureDetector) this.scrollYClosDetector$delegate.getValue();
    }

    public final GifRecomReplyAdapter getAdapter() {
        return (GifRecomReplyAdapter) this.adapter$delegate.getValue();
    }

    public final ListApi getListApi() {
        return (ListApi) this.listApi$delegate.getValue(this, $$delegatedProperties[1]);
    }

    public final void updatePanelLayoutBgByChatFullBg() {
        GifSearchPanelLayout gifSearchPanelLayout = this.panelLayout;
        if (gifSearchPanelLayout != null) {
            gifSearchPanelLayout.setBackgroundColor(0);
        }
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    @Deprecated(message = "rips3可以不用覆写这个函数，只要相应的State有默认参数即可", replaceWith = @ReplaceWith(expression = "provideInitialState", imports = {}))
    public C1734270v7e initialState() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("initialState.firstVisible=");
        sb.append(false);
        IMLog.i("GifRecomReplyUI", StringBuilderCache.release(sb));
        return new C1734270v7e(false, false, 4);
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [X.0v7p] */
    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(GifRecomReplyUI.class, "chatRoomRootUIApi", "getChatRoomRootUIApi()Lcom/ss/android/ugc/aweme/im/business/chat/root/ChatRoomRootUIApi;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(GifRecomReplyUI.class, "listApi", "getListApi()Lcom/ss/android/ugc/aweme/im/business/chat/feature/chatlist/rips/ListApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        $$delegatedProperties = new KProperty[]{propertyReference1Impl, propertyReference1Impl2};
        Companion = new Object() { // from class: X.0v7p
        };
    }

    private final void initView() {
        RecyclerView recyclerView;
        GifSearchPanelLayout gifSearchPanelLayout = (GifSearchPanelLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getMyView(), R.id.oep);
        this.panelLayout = gifSearchPanelLayout;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
        if (gifSearchPanelLayout != null) {
            recyclerView = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(gifSearchPanelLayout, R.id.vp6);
        } else {
            recyclerView = null;
        }
        this.recyclerView = recyclerView;
        GifSearchPanelLayout gifSearchPanelLayout2 = this.panelLayout;
        if (gifSearchPanelLayout2 != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(gifSearchPanelLayout2, R.id.wyw);
        }
        this.barView = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    private final void observeUIState() {
        RipsLiveDataDslKt.LIZIZ(getUiState(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.im.business.chat.feature.emojihorizontal.gifreply.GifRecomReplyUI.observeUIState.1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Boolean.valueOf(((C1734270v7e) obj).a);
            }
        }).observe((LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null), new C0K01(new ALambdaS918S0100000_34(this, 222)));
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public void onCreate() {
        super.onCreate();
        RipsLiveDataDslKt.LJFF(RipsLiveDataDslKt.LIZIZ(getUiState(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.im.business.chat.feature.emojihorizontal.gifreply.GifRecomReplyUI.onCreate.1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Boolean.valueOf(((C1734270v7e) obj).a);
            }
        }), AFLambdaS365S0000000_12.get$arr$(320)).observe((LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null), new C0K01(new ALambdaS918S0100000_34(this, 223)));
    }

    private final void observeEvent() {
        getLogic().getDataChangeEvent().observe((LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null), new C0K01(new ALambdaS918S0100000_34(this, 220)));
        LiveData<C558270LoE> chatBgChange = getChatRoomRootUIApi().getChatBgChange();
        if (chatBgChange != null) {
            chatBgChange.observe((LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null), new C0K01(new ALambdaS918S0100000_34(this, 221)));
        }
    }

    /* JADX WARN: Type inference failed for: r0v10, types: [X.0v7n] */
    private final void initPanelView() {
        IMLog.LIZIZ("GifRecomReplyUI", "initPanel");
        GifRecomReplyAdapter adapter = getAdapter();
        AFLambdaS332S0000000_34 listener = AFLambdaS332S0000000_34.get$arr$(334);
        adapter.getClass();
        Intrinsics.checkNotNullParameter(listener, "listener");
        adapter.a = listener;
        RecyclerView recyclerView = this.recyclerView;
        if (recyclerView != null) {
            recyclerView.setAdapter(getAdapter());
            LinearLayoutManager linearLayoutManager = new LinearLayoutManager(getMyView().getContext(), 0, false);
            linearLayoutManager.canScrollVertically();
            getAdapter().d = recyclerView;
            recyclerView.setLayoutManager(linearLayoutManager);
            recyclerView.addItemDecoration(this.itemDecoration);
            recyclerView.addOnItemTouchListener(new C564330Ly0());
            C1215230hcU c1215230hcU = new C1215230hcU(recyclerView, new InterfaceC1215250hcW() { // from class: X.0v7n
                @Override // X.InterfaceC1215250hcW
                public final void LIZ(int i) {
                    RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition;
                    C1735480v9b c1735480v9b;
                    GifReplyBean gifReplyBean = this.LIZ.getAdapter().getData().get(i);
                    RecyclerView recyclerView2 = this.LIZ.recyclerView;
                    if (recyclerView2 != null && (viewHolderFindViewHolderForAdapterPosition = recyclerView2.findViewHolderForAdapterPosition(i)) != null && (viewHolderFindViewHolderForAdapterPosition instanceof C1735480v9b) && (c1735480v9b = (C1735480v9b) viewHolderFindViewHolderForAdapterPosition) != null) {
                        c1735480v9b.j2(gifReplyBean, i);
                    }
                }
            });
            recyclerView.addOnScrollListener(new ASListenerS16S0100000_26(c1215230hcU, 4));
            this.exposureListener = c1215230hcU;
            IMViewExtKt.setTopMargin(recyclerView, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 10, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
            IMViewExtKt.setBottomMargin(recyclerView, 0);
        }
        GifSearchPanelLayout gifSearchPanelLayout = this.panelLayout;
        if (gifSearchPanelLayout != null) {
            gifSearchPanelLayout.setOnGlobalTouchListener(new ATListenerS640S0100000_34(this, 9));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:50:0x00ff  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void mobPanelShow() {
        /*
            r5 = this;
            com.ss.android.ugc.aweme.rips.BasicRipsLogic r0 = r5.getLogic()
            com.ss.android.ugc.aweme.im.business.chat.feature.emojihorizontal.gifreply.GifRecomReplyLogic r0 = (com.ss.android.ugc.aweme.im.business.chat.feature.emojihorizontal.gifreply.GifRecomReplyLogic) r0
            com.bytedance.im.core.model.Message r0 = r0.getCurrentReplyMsg()
            com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent r0 = X.C576640Mcl.LIZ(r0)
            int r1 = r0.getType()
            r0 = 511(0x1ff, float:7.16E-43)
            r3 = 0
            if (r1 == r0) goto Le2
            r0 = 5101(0x13ed, float:7.148E-42)
            r4 = 1
            if (r1 == r0) goto Lb9
            com.ss.android.ugc.aweme.rips.BasicRipsLogic r0 = r5.getLogic()
            com.ss.android.ugc.aweme.im.business.chat.feature.emojihorizontal.gifreply.GifRecomReplyLogic r0 = (com.ss.android.ugc.aweme.im.business.chat.feature.emojihorizontal.gifreply.GifRecomReplyLogic) r0
            com.bytedance.im.core.model.Message r1 = r0.getCurrentReplyMsg()
            if (r1 == 0) goto Lb7
            java.lang.Object r2 = r1.getContentObj()
            if (r2 != 0) goto L36
            com.ss.android.ugc.aweme.im.internal.IChatRoomService r0 = X.C1754270vdu.LIZIZ()
            com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent r2 = r0.LJLIL(r1, r4)
        L36:
            boolean r0 = r2 instanceof com.ss.android.ugc.aweme.im.sdk.chat.model.EmojiContent
            if (r0 != 0) goto L3b
            r2 = r3
        L3b:
            com.ss.android.ugc.aweme.im.sdk.chat.model.EmojiContent r2 = (com.ss.android.ugc.aweme.im.sdk.chat.model.EmojiContent) r2
        L3d:
            java.lang.String r1 = r2.getEmojiId()
            java.lang.String r0 = "0"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 != 0) goto Lae
            java.lang.String r2 = r2.getEmojiId()
        L4d:
            X.0LpS r4 = X.C1866710yZG.LIZLLL()
            com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo r0 = r5.sessionInfo
            java.lang.String r1 = r0.getConversationId()
            X.0y7D r4 = (X.C1849320y7D) r4
            java.lang.String r0 = "conversation_id"
            r4.LJJIFFI(r0, r1)
            java.lang.String r1 = "enter_from"
            java.lang.String r0 = "chat"
            r4.LJJIFFI(r1, r0)
            if (r2 != 0) goto L69
            java.lang.String r2 = ""
        L69:
            java.lang.String r0 = "emoji_id"
            r4.LJI(r2, r0)
            com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo r0 = r5.sessionInfo
            boolean r0 = r0.isSingleChat()
            java.lang.String r2 = "chat_type"
            if (r0 == 0) goto La0
            com.ss.android.ugc.aweme.rips.BasicRipsLogic r0 = r5.getLogic()
            com.ss.android.ugc.aweme.im.business.chat.feature.emojihorizontal.gifreply.GifRecomReplyLogic r0 = (com.ss.android.ugc.aweme.im.business.chat.feature.emojihorizontal.gifreply.GifRecomReplyLogic) r0
            com.bytedance.im.core.model.Message r0 = r0.getCurrentReplyMsg()
            if (r0 == 0) goto L8c
            long r0 = r0.getSender()
            java.lang.Long r3 = java.lang.Long.valueOf(r0)
        L8c:
            java.lang.String r0 = "to_user_id"
            r4.LJI(r3, r0)
            java.lang.String r0 = "private"
            r4.LJJIFFI(r2, r0)
        L96:
            java.util.Map r1 = r4.builder()
            java.lang.String r0 = "im_emoji_reply_panel_show"
            X.C1866710yZG.LJFF(r0, r1)
            return
        La0:
            com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo r0 = r5.sessionInfo
            boolean r0 = r0.isGroupChat()
            if (r0 == 0) goto L96
            java.lang.String r0 = "group"
            r4.LJJIFFI(r2, r0)
            goto L96
        Lae:
            long r0 = r2.getImageId()
            java.lang.Long r2 = java.lang.Long.valueOf(r0)
            goto L4d
        Lb7:
            r2 = r3
            goto L3d
        Lb9:
            com.ss.android.ugc.aweme.rips.BasicRipsLogic r0 = r5.getLogic()
            com.ss.android.ugc.aweme.im.business.chat.feature.emojihorizontal.gifreply.GifRecomReplyLogic r0 = (com.ss.android.ugc.aweme.im.business.chat.feature.emojihorizontal.gifreply.GifRecomReplyLogic) r0
            com.bytedance.im.core.model.Message r2 = r0.getCurrentReplyMsg()
            if (r2 == 0) goto Lff
            java.lang.Object r1 = r2.getContentObj()
            if (r1 != 0) goto Ld3
            com.ss.android.ugc.aweme.im.internal.IChatRoomService r0 = X.C1754270vdu.LIZIZ()
            com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent r1 = r0.LJLIL(r2, r4)
        Ld3:
            boolean r0 = r1 instanceof com.ss.android.ugc.aweme.im.sdk.chat.model.StickerEmojiContent
            if (r0 != 0) goto Ld8
            r1 = r3
        Ld8:
            com.ss.android.ugc.aweme.im.sdk.chat.model.StickerEmojiContent r1 = (com.ss.android.ugc.aweme.im.sdk.chat.model.StickerEmojiContent) r1
            if (r1 == 0) goto Lff
            java.lang.String r2 = r1.getXmojiId()
            goto L4d
        Le2:
            com.ss.android.ugc.aweme.rips.BasicRipsLogic r0 = r5.getLogic()
            com.ss.android.ugc.aweme.im.business.chat.feature.emojihorizontal.gifreply.GifRecomReplyLogic r0 = (com.ss.android.ugc.aweme.im.business.chat.feature.emojihorizontal.gifreply.GifRecomReplyLogic) r0
            com.bytedance.im.core.model.Message r2 = r0.getCurrentReplyMsg()
            if (r2 == 0) goto Lff
            java.lang.Class<com.ss.android.ugc.aweme.im.sdk.chat.model.CloneXEmojiContent> r1 = com.ss.android.ugc.aweme.im.sdk.chat.model.CloneXEmojiContent.class
            r0 = 0
            java.lang.Object r0 = com.ss.android.ugc.aweme.im.compatible.CommonExtKt.LJJJZ(r2, r1, r0)
            com.ss.android.ugc.aweme.im.sdk.chat.model.CloneXEmojiContent r0 = (com.ss.android.ugc.aweme.im.sdk.chat.model.CloneXEmojiContent) r0
            if (r0 == 0) goto Lff
            java.lang.String r2 = r0.getCloneXEmojiId()
            goto L4d
        Lff:
            r2 = r3
            goto L4d
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.business.chat.feature.emojihorizontal.gifreply.GifRecomReplyUI.mobPanelShow():void");
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public void onViewCreatedOpt(View myView) {
        Intrinsics.checkNotNullParameter(myView, "myView");
        super.onViewCreatedOpt(myView);
        initView();
        initPanelView();
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public void onViewCreated(View myView) {
        Intrinsics.checkNotNullParameter(myView, "myView");
        super.onViewCreated(myView);
        initView();
        initPanelView();
        observeUIState();
        observeEvent();
    }

    public final boolean onPanelTouch(MotionEvent motionEvent) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onPanelTouch: [");
        sb.append(motionEvent.getAction());
        sb.append(": ");
        sb.append(motionEvent.getRawX());
        sb.append(", ");
        sb.append(motionEvent.getRawY());
        sb.append(']');
        IMLog.LIZIZ("GifRecomReplyUI", StringBuilderCache.release(sb));
        return getScrollYClosDetector().onTouchEvent(motionEvent);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v15, types: [X.05S6] */
    public GifRecomReplyUI(InterfaceC1728110uxi ripsContext) {
        super(ripsContext, false, false, TaskPriority.Low, TaskPriority.Low, DisplayTiming.WithFirstFrame, false);
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
        final Looper looperLIZ = C558860LpB.LIZ();
        TransmitHandler transmitHandler = new TransmitHandler(looperLIZ) { // from class: X.0v7m
            @Override // android.os.Handler
            public final void handleMessage(Message message) {
                try {
                    StackCarrier.replay(message);
                    LJI(message);
                } finally {
                    StackCarrier.restore();
                }
            }

            public final void LJI(Message msg) {
                Intrinsics.checkNotNullParameter(msg, "msg");
                int i = msg.what;
                if (i != 1) {
                    if (i == 2) {
                        this.r.getLogic().updateInputPanelHeight();
                        return;
                    }
                    return;
                }
                GifRecomReplyUI gifRecomReplyUI = this.r;
                GifSearchPanelLayout gifSearchPanelLayout = gifRecomReplyUI.panelLayout;
                if (gifSearchPanelLayout == null) {
                    return;
                }
                View myView = gifRecomReplyUI.getMyView();
                Intrinsics.checkNotNull(myView, "null cannot be cast to non-null type android.view.ViewGroup");
                TransitionManager.LIZ((ViewGroup) myView);
                View myView2 = this.r.getMyView();
                Intrinsics.checkNotNull(myView2, "null cannot be cast to non-null type android.view.ViewGroup");
                TransitionManager.beginDelayedTransition((ViewGroup) myView2, null);
                gifSearchPanelLayout.setVisibility(8);
            }
        };
        QmiHandler.setName2(transmitHandler, "GifRecomReplyUI_<init>_mainHandler");
        this.mainHandler = (HandlerC1734350v7m) transmitHandler;
        this.sessionInfo = (SessionInfo) getInjectionAware().get(SessionInfo.class, null);
        this.adapter$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS332S0000000_34.get$arr$(333));
        this.chatRoomRootUIApi$delegate = getInjectionAware().LJIIIZ(this, ChatRoomRootUIApi.class, null);
        this.listApi$delegate = getInjectionAware().LJIIIZ(this, ListApi.class, null);
        this.animateDuration = 100L;
        this.itemDecoration = new RecyclerView.ItemDecoration() { // from class: X.05S6
            @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
            public final void getItemOffsets(Rect outRect, View view, RecyclerView parent, RecyclerView.State state) {
                Intrinsics.checkNotNullParameter(outRect, "outRect");
                Intrinsics.checkNotNullParameter(view, "view");
                Intrinsics.checkNotNullParameter(parent, "parent");
                Intrinsics.checkNotNullParameter(state, "state");
                int childAdapterPosition = parent.getChildAdapterPosition(view);
                outRect.left = UnitUtils.dp2px(12.0d);
                Intrinsics.checkNotNull(parent.getAdapter());
                if (childAdapterPosition == r0.getItemCount() - 1) {
                    outRect.right = UnitUtils.dp2px(12.0d);
                }
            }
        };
        this.scrollYClosDetector$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(this, 248));
    }

    public final void handleLoadData(List<GifReplyBean> list) {
        if (list != null && !list.isEmpty()) {
            C1215230hcU c1215230hcU = this.exposureListener;
            if (c1215230hcU != null) {
                c1215230hcU.LIZJ.clear();
                c1215230hcU.LIZ();
            }
            GifRecomReplyAdapter adapter = getAdapter();
            GifRecomReplyViewModel viewModel = getLogic().getViewModel();
            adapter.getClass();
            Intrinsics.checkNotNullParameter(list, "list");
            Intrinsics.checkNotNullParameter(viewModel, "viewModel");
            adapter.getData().clear();
            adapter.getData().addAll(list);
            adapter.c = false;
            adapter.e = viewModel;
            adapter.notifyDataSetChanged();
            RecyclerView recyclerView = this.recyclerView;
            if (recyclerView != null) {
                recyclerView.scrollToPosition(0);
            }
        }
    }

    public final void showWithOwnTransition(boolean z) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("showWithOwnTransition-withAnimation=");
        sb.append(z);
        IMLog.LIZIZ("GifRecomReplyUI", StringBuilderCache.release(sb));
        View myView = getMyView();
        Intrinsics.checkNotNull(myView, "null cannot be cast to non-null type android.view.ViewGroup");
        TransitionManager.LIZ((ViewGroup) myView);
        GifSearchPanelLayout gifSearchPanelLayout = this.panelLayout;
        if (gifSearchPanelLayout == null) {
            return;
        }
        QmiHandler.removeMessages2(this.mainHandler, 1);
        C1215230hcU c1215230hcU = this.exposureListener;
        if (c1215230hcU != null) {
            c1215230hcU.LIZJ.clear();
            c1215230hcU.LIZ();
        }
        if (z) {
            ((Boolean) new ALambdaS559S0200000_34(this, gifSearchPanelLayout, 20).invoke()).booleanValue();
        } else {
            gifSearchPanelLayout.setVisibility(0);
            TimonTransmit.android_view_View_post(getMyView(), new Runnable() { // from class: X.0v7l
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.getLogic().updateInputPanelHeight();
                }
            });
        }
    }

    private final void hideWithOwnTransition(boolean z, String str) {
        try {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("hideWithOwnTransition-withAnimation=");
            sb.append(z);
            IMLog.LIZIZ("GifRecomReplyUI", StringBuilderCache.release(sb));
            View myView = getMyView();
            Intrinsics.checkNotNull(myView, "null cannot be cast to non-null type android.view.ViewGroup");
            TransitionManager.LIZ((ViewGroup) myView);
            GifSearchPanelLayout gifSearchPanelLayout = this.panelLayout;
            if (gifSearchPanelLayout == null) {
                return;
            }
            if (z) {
                new ALambdaS559S0200000_34(this, gifSearchPanelLayout, 19).invoke();
            } else {
                gifSearchPanelLayout.setVisibility(8);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.cha.fea.emojihorizontal.gif61.gif62", "hiwowntra6", "java/lang/Exception", ProfileManager.VERSION);
            C559630LqQ.LJI(e, false, false, 14);
            GifSearchPanelLayout gifSearchPanelLayout2 = this.panelLayout;
            if (gifSearchPanelLayout2 != null) {
                gifSearchPanelLayout2.setVisibility(8);
            }
        }
    }

    public static /* synthetic */ void hideWithOwnTransition$default(GifRecomReplyUI gifRecomReplyUI, boolean z, String str, int i, Object obj) {
        if ((i & 2) != 0) {
            str = null;
        }
        gifRecomReplyUI.hideWithOwnTransition(z, str);
    }
}
