package com.ss.android.ugc.aweme.im.business.chat.feature.emojihorizontal.birthday;

import X.C1712950uZG;
import X.C1712960uZH;
import X.C1712970uZI;
import X.C1720520ulT;
import X.C1722330uoO;
import X.C1730810v24;
import X.C1754620veT;
import X.C1854550yFe;
import X.C2286008ql;
import X.C2348771Gq8;
import X.C558270LoE;
import X.InterfaceC1728110uxi;
import X.InterfaceC2348781Gq9;
import Y.ACListenerS42S0100000_4;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.transition.Fade;
import androidx.transition.Slide;
import androidx.transition.TransitionManager;
import androidx.transition.TransitionSet;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.emoji.mob.EmojiBusinessMobHelper;
import com.ss.android.ugc.aweme.emoji.model.Emoji;
import com.ss.android.ugc.aweme.im.business.chat.feature.emojihorizontal.birthday.BirthdayBarUI;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.drawer.ImInputDrawerExp;
import com.ss.android.ugc.aweme.im.business.chat.root.ChatRoomRootUIApi;
import com.ss.android.ugc.aweme.im.business.chat.root.ChatRoomState;
import com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.ChatRoomStateServiceLogic;
import com.ss.android.ugc.aweme.im.sdk.abtest.ABIMSendMessageResponseMobRefactor;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.SingleSessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.model.EmojiContent;
import com.ss.android.ugc.aweme.im.service.experiment.ABIMEmojiMobOpt;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.rips.DisplayTiming;
import com.ss.android.ugc.aweme.rips.RipsLiveDataDslKt;
import com.ss.android.ugc.aweme.rips.RipsUI;
import com.ss.android.ugc.aweme.rips.TaskPriority;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.views.InterceptTouchLinearLayout;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS365S0000000_12;
import kotlin.jvm.internal.ALambdaS507S0200000_34;
import kotlin.jvm.internal.ALambdaS865S0100000_34;
import kotlin.jvm.internal.ALambdaS918S0100000_34;
import kotlin.jvm.internal.ALambdaS971S0100000_34;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import org.greenrobot.eventbus.Subscribe;

/* loaded from: classes29.dex */
public final class BirthdayBarUI extends RipsUI<BirthdayLogic, C1712950uZG> {
    public static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    public static final C1712970uZI Companion;
    public final int BG_PRIMARY;
    public final Drawable DRAWABLE_ORIGIN_ROOT_BG;
    public C1730810v24 adapter;
    public final Lazy chatRoomObserver$delegate;
    public final ReadOnlyProperty chatRoomRootUIApi$delegate;
    public final ReadOnlyProperty chatRoomStateServiceLogic$delegate;
    public View closeIv;
    public View dividerTop;
    public final List<Emoji> emojiList;
    public RecyclerView recyclerView;
    public InterceptTouchLinearLayout rootLayout;
    public RelativeLayout sayHelloContainer;
    public DmtTextView sayHelloTv;
    public final SessionInfo sessionInfo;
    public View uiView;

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public int layoutResource() {
        return R.layout.__res_0x7f0d05b0;
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public C1712950uZG initialState() {
        return new C1712950uZG(2);
    }

    private final void adjustWallpaper() {
        View view = this.uiView;
        if (view != null) {
            view.setBackgroundColor(0);
        }
    }

    private final Observer<ChatRoomState> getChatRoomObserver() {
        return (Observer) this.chatRoomObserver$delegate.getValue();
    }

    private final ChatRoomRootUIApi getChatRoomRootUIApi() {
        return (ChatRoomRootUIApi) this.chatRoomRootUIApi$delegate.getValue(this, $$delegatedProperties[1]);
    }

    private final ChatRoomStateServiceLogic getChatRoomStateServiceLogic() {
        return (ChatRoomStateServiceLogic) this.chatRoomStateServiceLogic$delegate.getValue(this, $$delegatedProperties[0]);
    }

    public final long getToUserId() {
        return C1754620veT.LJ(this.sessionInfo.getConversationId());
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

    public final void checkRootColor() {
        if (C1722330uoO.LIZ(Boolean.valueOf(this.sessionInfo.getFromHalfScreen()), this.sessionInfo.getConversationId())) {
            adjustWallpaper();
        } else {
            resetToNoWallpaper();
        }
    }

    public final String getToUserIdStr() {
        String strValueOf = String.valueOf(C1754620veT.LJ(this.sessionInfo.getConversationId()));
        Intrinsics.checkNotNullExpressionValue(strValueOf, "valueOf(...)");
        return strValueOf;
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public void onDestroy() {
        super.onDestroy();
        ChatRoomStateServiceLogic chatRoomStateServiceLogic = getChatRoomStateServiceLogic();
        if (chatRoomStateServiceLogic != null) {
            chatRoomStateServiceLogic.LJIJJLI(getChatRoomObserver());
        }
        EventBusWrapper.unregister(this);
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [X.0uZI] */
    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(BirthdayBarUI.class, "chatRoomStateServiceLogic", "getChatRoomStateServiceLogic()Lcom/ss/android/ugc/aweme/im/business/chat/root/servicelogic/ChatRoomStateServiceLogic;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(BirthdayBarUI.class, "chatRoomRootUIApi", "getChatRoomRootUIApi()Lcom/ss/android/ugc/aweme/im/business/chat/root/ChatRoomRootUIApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        $$delegatedProperties = new KProperty[]{propertyReference1Impl, propertyReference1Impl2};
        Companion = new Object() { // from class: X.0uZI
        };
    }

    private final void listenChatBGChange() {
        LiveData<C558270LoE> chatBgChange = getChatRoomRootUIApi().getChatBgChange();
        if (chatBgChange != null) {
            chatBgChange.observe((LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null), new C2286008ql(new ALambdaS918S0100000_34(this, 211)));
        }
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public void onAttach() {
        super.onAttach();
        RipsLiveDataDslKt.LJFF(RipsLiveDataDslKt.LIZIZ(getUiState(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.im.business.chat.feature.emojihorizontal.birthday.BirthdayBarUI.onAttach.1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Boolean.valueOf(((C1712950uZG) obj).a);
            }
        }), AFLambdaS365S0000000_12.get$arr$(319)).observe(getLifecycleOwner(), new C2286008ql(new ALambdaS918S0100000_34(this, 212)));
    }

    public final void showWithAnimation() {
        InterceptTouchLinearLayout interceptTouchLinearLayout = this.rootLayout;
        if (interceptTouchLinearLayout == null) {
            return;
        }
        interceptTouchLinearLayout.setVisibility(8);
        TransitionSet transitionSet = new TransitionSet();
        transitionSet.addTransition(new Slide(80));
        transitionSet.addTransition(new Fade(1));
        transitionSet.setDuration(1000 / 2);
        transitionSet.addTarget((View) interceptTouchLinearLayout);
        View myView = getMyView();
        Intrinsics.checkNotNull(myView, "null cannot be cast to non-null type android.view.ViewGroup");
        TransitionManager.beginDelayedTransition((ViewGroup) myView, transitionSet);
        interceptTouchLinearLayout.setVisibility(0);
    }

    private final String getGender() {
        SingleSessionInfo singleSessionInfo;
        IMUser fromUser;
        SessionInfo sessionInfo = this.sessionInfo;
        if (sessionInfo instanceof SingleSessionInfo) {
            singleSessionInfo = (SingleSessionInfo) sessionInfo;
        } else {
            singleSessionInfo = null;
        }
        if (singleSessionInfo != null && (fromUser = singleSessionInfo.getFromUser()) != null) {
            if (fromUser.getGender() == 2) {
                String string = getMyView().getContext().getString(R.string.__res_0x7f113ff6);
                Intrinsics.checkNotNull(string);
                return string;
            }
            if (fromUser.getGender() == 1) {
                String string2 = getMyView().getContext().getString(R.string.__res_0x7f113ffa);
                Intrinsics.checkNotNull(string2);
                return string2;
            }
            String string3 = getMyView().getContext().getString(R.string.__res_0x7f113ff4);
            Intrinsics.checkNotNull(string3);
            return string3;
        }
        String string4 = getMyView().getContext().getString(R.string.__res_0x7f113ff4);
        Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
        return string4;
    }

    @Subscribe
    public final void onEmojiBarDismiss(C1712960uZH event) {
        View view;
        Intrinsics.checkNotNullParameter(event, "event");
        if (this.sessionInfo.isSameConversation(event.LIZ) && (view = this.closeIv) != null) {
            view.performClick();
        }
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public View onCreateView(ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        this.uiView = super.onCreateView(parent);
        if (ImInputDrawerExp.LIZ(Integer.valueOf(this.sessionInfo.getChatType()))) {
            checkRootColor();
        }
        View view = this.uiView;
        Intrinsics.checkNotNull(view);
        return view;
    }

    public final void sendEmoji(int i) {
        if (i >= this.emojiList.size()) {
            return;
        }
        final Emoji emoji = this.emojiList.get(i);
        new C2348771Gq8(getMyView().getContext(), new InterfaceC2348781Gq9() { // from class: X.0uZB
            @Override // X.InterfaceC2348781Gq9
            public final void sendMsg() {
                String str;
                String str2;
                C1743650vMm c1743650vMmLIZIZ = C1743660vMn.LIZIZ(null);
                c1743650vMmLIZIZ.LIZJ(this.LIZ.getToUserIdStr());
                c1743650vMmLIZIZ.LJIIJ(EmojiContent.obtain(emoji));
                C1724660us9 c1724660us9 = new C1724660us9();
                BirthdayBarUI birthdayBarUI = this.LIZ;
                Emoji emoji2 = emoji;
                c1724660us9.LIZIZ = "click_birthday_wishes_module";
                if (ABIMEmojiMobOpt.LIZ()) {
                    if (birthdayBarUI.sessionInfo.getFromHalfScreen()) {
                        str2 = "chat_half";
                    } else {
                        str2 = "chat";
                    }
                    c1724660us9.LIZ = str2;
                }
                Map<String, String> map = c1724660us9.LJIIJJI;
                if (ABIMSendMessageResponseMobRefactor.LIZ()) {
                    str = "greet";
                } else {
                    str = "click_greet_emoji";
                }
                map.put("emoji_from", str);
                Map<String, String> map2 = c1724660us9.LJIIJJI;
                Lazy lazy = EmojiBusinessMobHelper.LIZ;
                map2.put("emoji_type", EmojiBusinessMobHelper.LJJIII(Integer.valueOf(emoji2.getStickerType())));
                c1743650vMmLIZIZ.LJI(c1724660us9);
                c1743650vMmLIZIZ.LJII();
            }
        }).sendMsg();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BirthdayBarUI(InterfaceC1728110uxi ripsContext) {
        super(ripsContext, false, false, TaskPriority.Low, TaskPriority.Low, DisplayTiming.Lazy, false);
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
        this.chatRoomStateServiceLogic$delegate = getInjectionAware().LJI(this, ChatRoomStateServiceLogic.class, null);
        this.sessionInfo = (SessionInfo) getInjectionAware().get(SessionInfo.class, null);
        this.chatRoomRootUIApi$delegate = getInjectionAware().LJIIIZ(this, ChatRoomRootUIApi.class, null);
        this.BG_PRIMARY = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(((Context) getInjectionAware().get(Context.class, null)).getResources(), R.color.BGPrimary);
        this.DRAWABLE_ORIGIN_ROOT_BG = AppCompatResources.getDrawable((Context) getInjectionAware().get(Context.class, null), R.drawable.im_bg_layout_chat_foot_unselected);
        this.emojiList = new ArrayList();
        this.chatRoomObserver$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(this, 244));
    }

    public final void initView(View view) {
        this.rootLayout = (InterceptTouchLinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.wt6);
        this.sayHelloTv = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.wt8);
        this.sayHelloContainer = (RelativeLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.wt5);
        this.closeIv = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.cjk);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.evc);
        this.dividerTop = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(0);
        }
        View view2 = this.closeIv;
        if (view2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view2, new ACListenerS42S0100000_4(this, 310));
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.wnb);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.recyclerView = (RecyclerView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public void onViewCreated(View myView) {
        Intrinsics.checkNotNullParameter(myView, "myView");
        super.onViewCreated(myView);
        if (ImInputDrawerExp.LIZ(Integer.valueOf(this.sessionInfo.getChatType()))) {
            listenChatBGChange();
        }
        RipsLiveDataDslKt.LIZIZ(getUiState(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.im.business.chat.feature.emojihorizontal.birthday.BirthdayBarUI.onViewCreated.1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C1712950uZG) obj).b;
            }
        }).observe((LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null), new C2286008ql(new ALambdaS507S0200000_34(this, myView, 30)));
        RipsLiveDataDslKt.LIZIZ(getUiState(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.im.business.chat.feature.emojihorizontal.birthday.BirthdayBarUI.onViewCreated.3
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Boolean.valueOf(((C1712950uZG) obj).a);
            }
        }).observe((LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null), new C2286008ql(new ALambdaS507S0200000_34(this, myView, 31)));
    }

    public final void initData(List<? extends Emoji> list) {
        EventBusWrapper.register(this);
        ChatRoomStateServiceLogic chatRoomStateServiceLogic = getChatRoomStateServiceLogic();
        if (chatRoomStateServiceLogic != null) {
            chatRoomStateServiceLogic.LJIILLIIL(getChatRoomObserver());
        }
        InterceptTouchLinearLayout interceptTouchLinearLayout = this.rootLayout;
        if (interceptTouchLinearLayout != null) {
            interceptTouchLinearLayout.setVisibility(0);
        }
        RecyclerView recyclerView = this.recyclerView;
        Integer numValueOf = null;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
            recyclerView = null;
        }
        recyclerView.setVisibility(0);
        C1730810v24 c1730810v24 = new C1730810v24();
        this.adapter = c1730810v24;
        c1730810v24.z = this.sessionInfo;
        c1730810v24.A = "birthday_wishes";
        C1730810v24 c1730810v242 = this.adapter;
        if (c1730810v242 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
            c1730810v242 = null;
        }
        c1730810v242.y = new ALambdaS971S0100000_34(this, 17);
        RecyclerView recyclerView2 = this.recyclerView;
        if (recyclerView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
            recyclerView2 = null;
        }
        C1730810v24 c1730810v243 = this.adapter;
        if (c1730810v243 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
            c1730810v243 = null;
        }
        recyclerView2.setAdapter(c1730810v243);
        RecyclerView recyclerView3 = this.recyclerView;
        if (recyclerView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
            recyclerView3 = null;
        }
        recyclerView3.setLayoutManager(new LinearLayoutManager(getMyView().getContext(), 0, false));
        C1730810v24 c1730810v244 = this.adapter;
        if (c1730810v244 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
            c1730810v244 = null;
        }
        c1730810v244.submitList(list, null);
        DmtTextView dmtTextView = this.sayHelloTv;
        if (dmtTextView != null) {
            dmtTextView.setText(getMyView().getContext().getString(R.string.__res_0x7f113bb6, getGender()));
        }
        this.emojiList.clear();
        this.emojiList.addAll(list);
        HashMap map = new HashMap();
        map.put("chat_type", "private");
        map.put("emoji_situation", "birthday_wishes");
        IMUser singleChatFromUser = this.sessionInfo.getSingleChatFromUser();
        if (singleChatFromUser != null) {
            numValueOf = Integer.valueOf(singleChatFromUser.getFollowStatus());
        }
        map.put("relation_tag", String.valueOf(numValueOf));
        new C1854550yFe();
        C1854550yFe.LLILII(getToUserIdStr(), this.sessionInfo.getConversationId(), list, false, map);
    }
}
