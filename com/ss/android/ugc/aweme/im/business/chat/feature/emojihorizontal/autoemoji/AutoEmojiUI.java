package com.ss.android.ugc.aweme.im.business.chat.feature.emojihorizontal.autoemoji;

import X.C08TK;
import X.C0FQE;
import X.C1718860uin;
import X.C1722330uoO;
import X.C1734760v8R;
import X.C1735280v9H;
import X.C1735290v9I;
import X.C1735370v9Q;
import X.C1735400v9T;
import X.C1754620veT;
import X.C1854550yFe;
import X.C1866710yZG;
import X.C514600Jzz;
import X.C557700LnJ;
import X.C558270LoE;
import X.C559630LqQ;
import X.C564330Ly0;
import X.InterfaceC1728110uxi;
import Y.ATListenerS640S0100000_34;
import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.LinearInterpolator;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.im.sugar.input.IMViewExtKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.abtest.ABIMExperienceOptPart1;
import com.ss.android.ugc.aweme.im.business.chat.feature.emojihorizontal.gifreply.GifSearchPanelLayout;
import com.ss.android.ugc.aweme.im.business.chat.root.ChatRoomRootUIApi;
import com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.ChatScreenSizeLogic;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.zoom.ZoomUtils;
import com.ss.android.ugc.aweme.rips.DisplayTiming;
import com.ss.android.ugc.aweme.rips.RipsLiveDataDslKt;
import com.ss.android.ugc.aweme.rips.RipsUI;
import com.ss.android.ugc.aweme.rips.TaskPriority;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS332S0000000_34;
import kotlin.jvm.internal.AFLambdaS365S0000000_12;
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
public final class AutoEmojiUI extends RipsUI<AutoEmojiLogic, C1735280v9H> {
    public static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    public final C1718860uin actionParam;
    public final Lazy adapter$delegate;
    public View barView;
    public final ReadOnlyProperty chatRoomRootUIApi$delegate;
    public final ReadOnlyProperty chatScreenSizeLogic$delegate;
    public final C557700LnJ itemDecoration;
    public GifSearchPanelLayout panelLayout;
    public Drawable panelLayoutBg;
    public RecyclerView recyclerView;
    public C1735290v9I scrollBar;
    public final Lazy scrollYClosDetector$delegate;
    public final SessionInfo sessionInfo;
    public long showTimeStamp;
    public int viewHeight;

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public int layoutResource() {
        return R.layout.__res_0x7f0d1ad1;
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    public C1718860uin getActionParam() {
        return this.actionParam;
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public C1735280v9H initialState() {
        return new C1735280v9H(false);
    }

    private final ChatRoomRootUIApi getChatRoomRootUIApi() {
        return (ChatRoomRootUIApi) this.chatRoomRootUIApi$delegate.getValue(this, $$delegatedProperties[0]);
    }

    private final ChatScreenSizeLogic getChatScreenSizeLogic() {
        return (ChatScreenSizeLogic) this.chatScreenSizeLogic$delegate.getValue(this, $$delegatedProperties[1]);
    }

    private final GestureDetector getScrollYClosDetector() {
        return (GestureDetector) this.scrollYClosDetector$delegate.getValue();
    }

    public final AutoEmojiAdapter getAdapter() {
        return (AutoEmojiAdapter) this.adapter$delegate.getValue();
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public AutoEmojiLogic provideLogic() {
        return new AutoEmojiLogic(getInjectionAware(), getActionParam());
    }

    public final void updatePanelLayoutBgByChatFullBg() {
        GifSearchPanelLayout gifSearchPanelLayout = this.panelLayout;
        if (gifSearchPanelLayout != null) {
            gifSearchPanelLayout.setBackgroundColor(0);
        }
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(AutoEmojiUI.class, "chatRoomRootUIApi", "getChatRoomRootUIApi()Lcom/ss/android/ugc/aweme/im/business/chat/root/ChatRoomRootUIApi;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(AutoEmojiUI.class, "chatScreenSizeLogic", "getChatScreenSizeLogic()Lcom/ss/android/ugc/aweme/im/business/chat/root/servicelogic/ChatScreenSizeLogic;", 0);
        Reflection.property1(propertyReference1Impl2);
        $$delegatedProperties = new KProperty[]{propertyReference1Impl, propertyReference1Impl2};
    }

    private final void adjustBackground() {
        if (C1722330uoO.LIZ(Boolean.valueOf(this.sessionInfo.getFromHalfScreen()), this.sessionInfo.getConversationId())) {
            updatePanelLayoutBgByChatFullBg();
            return;
        }
        if (ABIMExperienceOptPart1.LJIILJJIL()) {
            GifSearchPanelLayout gifSearchPanelLayout = this.panelLayout;
            if (gifSearchPanelLayout == null) {
                return;
            }
            gifSearchPanelLayout.setBackgroundColor(ABIMExperienceOptPart1.LIZIZ());
            return;
        }
        GifSearchPanelLayout gifSearchPanelLayout2 = this.panelLayout;
        if (gifSearchPanelLayout2 == null) {
            return;
        }
        gifSearchPanelLayout2.setBackgroundResource(R.color.BGPrimary);
    }

    private final void observeUIState() {
        RipsLiveDataDslKt.LIZIZ(getUiState(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.im.business.chat.feature.emojihorizontal.autoemoji.AutoEmojiUI.observeUIState.1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Boolean.valueOf(((C1735280v9H) obj).a);
            }
        }).observe((LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null), new C514600Jzz(new ALambdaS918S0100000_34(this, 209)));
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public void onAttach() {
        super.onAttach();
        RipsLiveDataDslKt.LJFF(RipsLiveDataDslKt.LIZIZ(getUiState(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.im.business.chat.feature.emojihorizontal.autoemoji.AutoEmojiUI.onAttach.1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Boolean.valueOf(((C1735280v9H) obj).a);
            }
        }), AFLambdaS365S0000000_12.get$arr$(318)).observe(getLifecycleOwner(), new C514600Jzz(new ALambdaS918S0100000_34(this, 210)));
    }

    private final void initView() {
        RecyclerView recyclerView;
        GifSearchPanelLayout gifSearchPanelLayout;
        ViewGroup.LayoutParams layoutParams;
        GifSearchPanelLayout gifSearchPanelLayout2 = (GifSearchPanelLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getMyView(), R.id.oep);
        this.panelLayout = gifSearchPanelLayout2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
        if (gifSearchPanelLayout2 != null) {
            recyclerView = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(gifSearchPanelLayout2, R.id.vp6);
        } else {
            recyclerView = null;
        }
        this.recyclerView = recyclerView;
        GifSearchPanelLayout gifSearchPanelLayout3 = this.panelLayout;
        if (gifSearchPanelLayout3 != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(gifSearchPanelLayout3, R.id.wyw);
        }
        this.barView = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View view = this.barView;
        Intrinsics.checkNotNull(view);
        this.scrollBar = new C1735290v9I(view, getChatScreenSizeLogic());
        RecyclerView recyclerView2 = this.recyclerView;
        if (recyclerView2 != null && (layoutParams = recyclerView2.getLayoutParams()) != null) {
            layoutParams.height = this.viewHeight;
            RecyclerView recyclerView3 = this.recyclerView;
            if (recyclerView3 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(recyclerView3, layoutParams);
            }
        }
        if (ABIMExperienceOptPart1.LJIILJJIL() && (gifSearchPanelLayout = this.panelLayout) != null) {
            gifSearchPanelLayout.setBackgroundColor(ABIMExperienceOptPart1.LIZIZ());
        }
    }

    private final void observeEvent() {
        getLogic().getDataChangeEvent().observe(getLifecycleOwner(), new C514600Jzz(new ALambdaS918S0100000_34(this, 206)));
        LiveData<C558270LoE> chatBgChange = getChatRoomRootUIApi().getChatBgChange();
        if (chatBgChange != null) {
            chatBgChange.observe(getLifecycleOwner(), new C514600Jzz(new ALambdaS918S0100000_34(this, 207)));
        }
        getLogic().getReplaceDataEvent().observe(getLifecycleOwner(), new C514600Jzz(new ALambdaS918S0100000_34(this, 208)));
    }

    private final void initPanelView() {
        IMLog iMLog = IMLog.LIZ;
        AutoEmojiAdapter adapter = getAdapter();
        ALambdaS865S0100000_34 aLambdaS865S0100000_34 = new ALambdaS865S0100000_34(this, 241);
        adapter.getClass();
        adapter.a = aLambdaS865S0100000_34;
        AutoEmojiAdapter adapter2 = getAdapter();
        C08TK c08tk = new C08TK() { // from class: X.0v9C
            @Override // X.C08TK
            public final void LIZ(C1734760v8R c1734760v8R, int i) {
                this.LIZ.getLogic().onEmojiShow(c1734760v8R, i);
            }

            @Override // X.C08TK
            public final boolean LIZIZ(View view, C1734760v8R c1734760v8R, int i) {
                Intrinsics.checkNotNullParameter(view, "view");
                return true;
            }

            @Override // X.C08TK
            public final void LIZJ(View view, C1734760v8R c1734760v8R, int i, List<C1734760v8R> list) {
                Intrinsics.checkNotNullParameter(view, "view");
                this.LIZ.getLogic().onEmojiClick(c1734760v8R, i, list);
            }
        };
        adapter2.getClass();
        adapter2.h = c08tk;
        RecyclerView recyclerView = this.recyclerView;
        if (recyclerView != null) {
            recyclerView.setAdapter(getAdapter());
            LinearLayoutManager linearLayoutManager = new LinearLayoutManager(getMyView().getContext(), 0, false);
            linearLayoutManager.canScrollVertically();
            getAdapter().d = recyclerView;
            AutoEmojiAdapter adapter3 = getAdapter();
            C1735370v9Q techMonitor = getLogic().getTechMonitor();
            adapter3.getClass();
            Intrinsics.checkNotNullParameter(techMonitor, "techMonitor");
            adapter3.f = techMonitor;
            recyclerView.setLayoutManager(linearLayoutManager);
            recyclerView.addItemDecoration(this.itemDecoration);
            recyclerView.addOnItemTouchListener(new C564330Ly0());
            IMViewExtKt.setTopMargin(recyclerView, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 10, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
            View view = this.barView;
            if (view != null) {
                view.setVisibility(8);
            }
        }
        GifSearchPanelLayout gifSearchPanelLayout = this.panelLayout;
        if (gifSearchPanelLayout != null) {
            gifSearchPanelLayout.setOnGlobalTouchListener(new ATListenerS640S0100000_34(this, 8));
        }
    }

    public final boolean onPanelTouch(MotionEvent motionEvent) {
        return getScrollYClosDetector().onTouchEvent(motionEvent);
    }

    private final String getFinalStr(StringBuilder sb) {
        if (TextUtils.isEmpty(sb)) {
            sb.append("");
            return sb.toString();
        }
        return sb.substring(0, sb.length() - 1);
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

    public final void showOrHidePanel(final boolean z) {
        float f;
        if (z && getMyView().getVisibility() == 8) {
            return;
        }
        float f2 = 1.0f;
        if (z) {
            f = 1.0f;
            f2 = 0.0f;
        } else {
            f = 0.0f;
        }
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.panelLayout, "alpha", f, f2);
        Animator.AnimatorListener animatorListener = new Animator.AnimatorListener() { // from class: X.0v9D
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationRepeat(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animation) {
                GifSearchPanelLayout gifSearchPanelLayout;
                Intrinsics.checkNotNullParameter(animation, "animation");
                if (z && (gifSearchPanelLayout = this.panelLayout) != null) {
                    gifSearchPanelLayout.setVisibility(8);
                }
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animation) {
                GifSearchPanelLayout gifSearchPanelLayout;
                Intrinsics.checkNotNullParameter(animation, "animation");
                if (!z && (gifSearchPanelLayout = this.panelLayout) != null) {
                    gifSearchPanelLayout.setVisibility(0);
                }
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                long jCurrentTimeMillis;
                Intrinsics.checkNotNullParameter(animation, "animation");
                if (z) {
                    GifSearchPanelLayout gifSearchPanelLayout = this.panelLayout;
                    if (gifSearchPanelLayout != null) {
                        gifSearchPanelLayout.setVisibility(8);
                    }
                    if (this.showTimeStamp != 0) {
                        jCurrentTimeMillis = System.currentTimeMillis() - this.showTimeStamp;
                    } else {
                        jCurrentTimeMillis = -1;
                    }
                    this.logPanelDismiss(jCurrentTimeMillis, false);
                    this.getLogic().setNeedRefresh(true);
                    return;
                }
                this.showTimeStamp = System.currentTimeMillis();
            }
        };
        objectAnimatorOfFloat.setDuration(40L);
        objectAnimatorOfFloat.setInterpolator(new LinearInterpolator());
        AnimatorSet animatorSet = new AnimatorSet();
        TimonTransmit.android_animation_Animator_addListener(animatorSet, animatorListener);
        animatorSet.playTogether(objectAnimatorOfFloat);
        animatorSet.start();
    }

    private final void logGifSearchShow(List<C1734760v8R> list) {
        String strValueOf;
        if (list.isEmpty()) {
            return;
        }
        String conversationId = this.sessionInfo.getConversationId();
        String strLIZ = C0FQE.LIZ();
        strLIZ.toString();
        if (this.sessionInfo.isGroupChat()) {
            strValueOf = "";
        } else {
            strValueOf = String.valueOf(C1754620veT.LJ(conversationId));
        }
        String str = ((C1734760v8R) CollectionsKt___CollectionsKt.first((List) list)).LJIIL;
        int i = ((C1734760v8R) CollectionsKt___CollectionsKt.first((List) list)).LJIILIIL;
        int i2 = ((C1734760v8R) CollectionsKt___CollectionsKt.first((List) list)).LJIILLIIL;
        String str2 = ((C1734760v8R) CollectionsKt___CollectionsKt.first((List) list)).LJIIZILJ;
        int i3 = ((C1734760v8R) CollectionsKt___CollectionsKt.first((List) list)).LJIJ;
        HashMap map = new HashMap();
        map.put("is_from_cache", String.valueOf(i3));
        HashMap map2 = new HashMap();
        map2.put("conversation_id", conversationId);
        map2.put("to_user_id", strValueOf);
        map2.put("from_user_id", strLIZ);
        map2.put("search_query", str);
        map2.put("search_log_id", str2);
        map2.put("query_index", String.valueOf(i));
        map2.put("timing", String.valueOf(i2));
        map2.put("is_from_cache", map.get("is_from_cache"));
        C1866710yZG.LJFF("auto_emoji_show", map2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v15, types: [X.0LnJ] */
    public AutoEmojiUI(InterfaceC1728110uxi ripsContext, C1718860uin c1718860uin) {
        super(ripsContext, false, false, TaskPriority.Low, TaskPriority.Low, DisplayTiming.Lazy, false);
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
        this.actionParam = c1718860uin;
        this.sessionInfo = (SessionInfo) getInjectionAware().get(SessionInfo.class, null);
        this.adapter$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS332S0000000_34.get$arr$(332));
        this.chatRoomRootUIApi$delegate = getInjectionAware().LJIIIZ(this, ChatRoomRootUIApi.class, null);
        this.chatScreenSizeLogic$delegate = getInjectionAware().LJIIIZ(this, ChatScreenSizeLogic.class, null);
        this.viewHeight = ZoomUtils.LJI((Context) getInjectionAware().get(Context.class, null), 72);
        this.itemDecoration = new RecyclerView.ItemDecoration() { // from class: X.0LnJ
            @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
            public final void getItemOffsets(Rect outRect, View view, RecyclerView parent, RecyclerView.State state) {
                Intrinsics.checkNotNullParameter(outRect, "outRect");
                Intrinsics.checkNotNullParameter(view, "view");
                Intrinsics.checkNotNullParameter(parent, "parent");
                Intrinsics.checkNotNullParameter(state, "state");
                int childAdapterPosition = parent.getChildAdapterPosition(view);
                Context context = this.a.getMyView().getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                outRect.left = ZoomUtils.LJ(context, 8.0d);
                Intrinsics.checkNotNull(parent.getAdapter());
                if (childAdapterPosition == r0.getItemCount() - 1) {
                    Context context2 = this.a.getMyView().getContext();
                    Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                    outRect.right = ZoomUtils.LJ(context2, 8.0d);
                }
            }
        };
        this.scrollYClosDetector$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(this, 243));
    }

    public final void handleLoadData(List<C1734760v8R> list, boolean z) {
        if (list != null && !list.isEmpty()) {
            AutoEmojiAdapter adapter = getAdapter();
            int i = this.viewHeight;
            adapter.getClass();
            Intrinsics.checkNotNullParameter(list, "list");
            adapter.getData().clear();
            adapter.getData().addAll(list);
            adapter.c = z;
            if (adapter.i == 0 && i > 0) {
                adapter.i = i;
            }
            adapter.e = new C1735400v9T(adapter.LLLLJI(), false);
            adapter.notifyDataSetChanged();
            RecyclerView recyclerView = this.recyclerView;
            if (recyclerView != null) {
                recyclerView.scrollToPosition(0);
            }
            adjustBackground();
            logGifSearchShow(list);
        }
    }

    public final void handleLoadMoreData(List<C1734760v8R> list, boolean z) {
        AutoEmojiAdapter adapter = getAdapter();
        if (list == null) {
            list = new ArrayList<>();
        }
        adapter.getClass();
        if (!list.isEmpty() && list.size() >= adapter.getData().size()) {
            int size = adapter.getData().size();
            adapter.getData().clear();
            adapter.getData().addAll(list);
            adapter.c = z;
            adapter.g = 0;
            adapter.notifyItemRangeInserted(size, list.size() - size);
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setDataAfterLoadMore invalid: ");
        sb.append(list.size());
        sb.append(", ");
        sb.append(adapter.getData().size());
        IMLog.LIZJ(StringBuilderCache.release(sb));
    }

    public final void logPanelDismiss(long j, boolean z) {
        List<C1734760v8R> listLLLLIL;
        String str;
        String strValueOf;
        String strLJII;
        String str2;
        String str3;
        Integer numValueOf;
        try {
            listLLLLIL = getAdapter().LLLLIL();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.cha.fea.emojihorizontal.aut20.aut33", "lpandis", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("logPanelDismiss ");
            sb.append(e);
            IMLog.i(StringBuilderCache.release(sb));
            C559630LqQ.LJI(e, false, false, 14);
        }
        if (listLLLLIL != null && !listLLLLIL.isEmpty()) {
            SessionInfo sessionInfo = (SessionInfo) getInjectionAware().get(SessionInfo.class, null);
            if (sessionInfo.isGroupChat()) {
                str = "group";
            } else {
                str = "private";
            }
            String conversationId = sessionInfo.getConversationId();
            String str4 = "";
            if (conversationId == null) {
                conversationId = "";
            }
            if (sessionInfo.isGroupChat()) {
                strValueOf = "";
            } else {
                strValueOf = String.valueOf(C1754620veT.LJ(conversationId));
            }
            StringBuilder sb2 = new StringBuilder();
            StringBuilder sb3 = new StringBuilder();
            StringBuilder sb4 = new StringBuilder();
            for (C1734760v8R c1734760v8R : listLLLLIL) {
                sb2.append(c1734760v8R.LIZLLL());
                sb2.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                String strLIZIZ = c1734760v8R.LIZIZ();
                if (strLIZIZ == null) {
                    strLIZIZ = "";
                }
                sb3.append(strLIZIZ);
                sb3.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                String strLJII2 = c1734760v8R.LJII();
                if (strLJII2 == null) {
                    strLJII2 = "";
                }
                sb4.append(strLJII2);
                sb4.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
            }
            C1734760v8R clickStickerBean = getLogic().getClickStickerBean();
            if (clickStickerBean != null) {
                strLJII = clickStickerBean.LJII();
            } else {
                strLJII = null;
            }
            C1734760v8R c1734760v8R2 = (C1734760v8R) CollectionsKt___CollectionsKt.firstOrNull((List) listLLLLIL);
            if (c1734760v8R2 == null || (str2 = c1734760v8R2.LJIIL) == null) {
                str2 = "";
            }
            C1734760v8R clickStickerBean2 = getLogic().getClickStickerBean();
            String str5 = "cancel";
            if (clickStickerBean2 != null) {
                str5 = "click";
                String strLIZLLL = clickStickerBean2.LIZLLL();
                if (strLIZLLL != null) {
                    str4 = strLIZLLL;
                }
            }
            if (z) {
                str5 = "replace";
            }
            C1734760v8R c1734760v8R3 = (C1734760v8R) CollectionsKt___CollectionsKt.firstOrNull((List) getAdapter().getData());
            if (c1734760v8R3 != null) {
                str3 = c1734760v8R3.LJIIZILJ;
            } else {
                str3 = null;
            }
            String str6 = GeckoXAdapter.INVALID_BUCKET_ID;
            if (c1734760v8R3 != null && c1734760v8R3.LJIIL()) {
                c1734760v8R3.getClass();
                str6 = "0";
            }
            String finalStr = getFinalStr(sb4);
            String finalStr2 = getFinalStr(sb3);
            String finalStr3 = getFinalStr(sb2);
            Long lValueOf = Long.valueOf(j);
            HashMap map = new HashMap();
            if (c1734760v8R3 != null) {
                numValueOf = Integer.valueOf(c1734760v8R3.LJIJ);
            } else {
                numValueOf = null;
            }
            map.put("is_from_cache", String.valueOf(numValueOf));
            C1854550yFe.LJJJI(finalStr, strLJII, str4, str5, str, finalStr2, finalStr3, conversationId, strValueOf, str2, str3, lValueOf, str6, map);
            getLogic().setClickStickerBean(null);
        }
    }
}
