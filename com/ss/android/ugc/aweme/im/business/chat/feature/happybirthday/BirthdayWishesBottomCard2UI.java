package com.ss.android.ugc.aweme.im.business.chat.feature.happybirthday;

import X.C1707880uR5;
import X.C1720520ulT;
import X.C1720650ulg;
import X.C1722330uoO;
import X.C1854550yFe;
import X.C1866710yZG;
import X.C23465091g;
import X.C541860L6v;
import X.C558270LoE;
import X.C778240UXz;
import X.InterfaceC1728110uxi;
import Y.ACListenerS42S0100000_4;
import Y.ASListenerS0S0000000_2;
import android.animation.Animator;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.widget.TextView;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.business.chat.feature.actionbar.ActionBarApi;
import com.ss.android.ugc.aweme.im.business.chat.root.ChatRoomRootUIApi;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.SingleSessionInfo;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.rips.DisplayTiming;
import com.ss.android.ugc.aweme.rips.RipsLiveDataDslKt;
import com.ss.android.ugc.aweme.rips.RipsUI;
import com.ss.android.ugc.aweme.rips.TaskPriority;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import java.util.ArrayList;
import java.util.HashMap;
import kotlin.jvm.internal.AFLambdaS365S0000000_12;
import kotlin.jvm.internal.ALambdaS896S0100000_12;
import kotlin.jvm.internal.ALambdaS918S0100000_34;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import t.TimonTransmit;

/* loaded from: classes29.dex */
public final class BirthdayWishesBottomCard2UI extends RipsUI<BirthdayWishesBottomCard2Logic, C778240UXz> {
    public static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    public static final C1720650ulg Companion;
    public final ReadOnlyProperty actionbarApi$delegate;
    public C541860L6v adapter;
    public View birthdayView;
    public final ReadOnlyProperty chatRoomRootUIApi$delegate;
    public boolean hasDismiss;
    public Drawable myViewBg;
    public final SingleSessionInfo sessionInfo;

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public int layoutResource() {
        return R.layout.__res_0x7f0d169b;
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public void onAttach() {
        super.onAttach();
        observeInstall();
    }

    private final ChatRoomRootUIApi getChatRoomRootUIApi() {
        return (ChatRoomRootUIApi) this.chatRoomRootUIApi$delegate.getValue(this, $$delegatedProperties[0]);
    }

    public final ActionBarApi getActionbarApi() {
        return (ActionBarApi) this.actionbarApi$delegate.getValue(this, $$delegatedProperties[1]);
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public C778240UXz initialState() {
        return new C778240UXz(false, new ArrayList());
    }

    public final void onDismiss() {
        C1707880uR5.LIZLLL(getMyView());
        getLogic().handleOnDismissed();
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [X.0ulg] */
    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(BirthdayWishesBottomCard2UI.class, "chatRoomRootUIApi", "getChatRoomRootUIApi()Lcom/ss/android/ugc/aweme/im/business/chat/root/ChatRoomRootUIApi;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(BirthdayWishesBottomCard2UI.class, "actionbarApi", "getActionbarApi()Lcom/ss/android/ugc/aweme/im/business/chat/feature/actionbar/ActionBarApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        $$delegatedProperties = new KProperty[]{propertyReference1Impl, propertyReference1Impl2};
        Companion = new Object() { // from class: X.0ulg
        };
    }

    private final void observeInstall() {
        RipsLiveDataDslKt.LJFF(RipsLiveDataDslKt.LIZIZ(getUiState(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.im.business.chat.feature.happybirthday.BirthdayWishesBottomCard2UI.observeInstall.1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Boolean.valueOf(((C778240UXz) obj).a);
            }
        }), AFLambdaS365S0000000_12.get$arr$(325)).observe(getLifecycleOwner(), new C23465091g(new ALambdaS918S0100000_34(this, 235)));
    }

    public final void dismissWithAnimation() {
        this.hasDismiss = true;
        View view = this.birthdayView;
        if (view == null) {
            return;
        }
        view.animate().alpha(0.0f).setDuration(320L).setListener(new Animator.AnimatorListener() { // from class: X.0ulf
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
                Intrinsics.checkNotNullParameter(animation, "animation");
                this.a.onDismiss();
                ActionBarApi actionbarApi = this.a.getActionbarApi();
                if (actionbarApi != null) {
                    actionbarApi.showBigCard();
                }
            }
        }).start();
    }

    public final void showWithAnimation() {
        String uid;
        IMUser fromUser;
        final View view = this.birthdayView;
        if (view == null) {
            return;
        }
        ActionBarApi actionbarApi = getActionbarApi();
        if (actionbarApi != null) {
            actionbarApi.forceCloseBigCard();
        }
        TimonTransmit.android_view_View_post(view, new Runnable() { // from class: X.03q8
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                view.setTranslationY(r1.getHeight());
                ViewPropertyAnimator interpolator = view.animate().translationY(0.0f).setDuration(320L).setInterpolator(new InterpolatorC827910WTa(0.15f, 0.12f, 0.0f, 1.0f));
                final View view2 = view;
                interpolator.setListener(new Animator.AnimatorListener() { // from class: X.03q9
                    public DelegateAnimatorListener _d_p;

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationCancel(Animator animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationEnd(Animator animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationRepeat(Animator animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationStart(Animator animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                        C1707880uR5.LJFF(view2);
                    }
                }).start();
            }
        });
        SingleSessionInfo singleSessionInfo = this.sessionInfo;
        if (singleSessionInfo != null && (fromUser = singleSessionInfo.getFromUser()) != null) {
            uid = fromUser.getUid();
        } else {
            uid = null;
        }
        new C1854550yFe();
        HashMap map = new HashMap();
        map.put("to_user_id", uid);
        C1866710yZG.LJFF("birthday_card_show", map);
    }

    private final void observeUIState() {
        RipsLiveDataDslKt.LIZIZ(getUiState(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.im.business.chat.feature.happybirthday.BirthdayWishesBottomCard2UI.observeUIState.1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Boolean.valueOf(((C778240UXz) obj).a);
            }
        }).observe(getLifecycleOwner(), new C23465091g(new ALambdaS918S0100000_34(this, 236)));
        RipsLiveDataDslKt.LIZIZ(getUiState(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.im.business.chat.feature.happybirthday.BirthdayWishesBottomCard2UI.observeUIState.3
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C778240UXz) obj).b;
            }
        }).observe(getLifecycleOwner(), new C23465091g(new ALambdaS896S0100000_12(this, 371)));
        LiveData<C558270LoE> chatBgChange = getChatRoomRootUIApi().getChatBgChange();
        if (chatBgChange != null) {
            chatBgChange.observe(getLifecycleOwner(), new C23465091g(new ALambdaS918S0100000_34(this, 237)));
        }
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public void onViewCreated(View myView) {
        Intrinsics.checkNotNullParameter(myView, "myView");
        super.onViewCreated(myView);
        initBirthdayWishesView(myView);
        observeUIState();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BirthdayWishesBottomCard2UI(InterfaceC1728110uxi ripsContext) {
        SingleSessionInfo singleSessionInfo;
        super(ripsContext, false, false, TaskPriority.Low, TaskPriority.Low, DisplayTiming.Lazy, false);
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
        Object obj = getInjectionAware().get(SessionInfo.class, null);
        if (obj instanceof SingleSessionInfo) {
            singleSessionInfo = (SingleSessionInfo) obj;
        } else {
            singleSessionInfo = null;
        }
        this.sessionInfo = singleSessionInfo;
        this.chatRoomRootUIApi$delegate = getInjectionAware().LJIIIZ(this, ChatRoomRootUIApi.class, null);
        this.actionbarApi$delegate = getInjectionAware().LJI(this, ActionBarApi.class, null);
    }

    private final void initBirthdayWishesView(View view) {
        IMUser fromUser;
        String nickName;
        String conversationId;
        String nickName2;
        SingleSessionInfo singleSessionInfo = this.sessionInfo;
        Boolean boolValueOf = null;
        if (singleSessionInfo != null) {
            fromUser = singleSessionInfo.getFromUser();
        } else {
            fromUser = null;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.k5n);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        TextView textView = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.k5k);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        RecyclerView recyclerView = (RecyclerView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.k5j);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.bz9);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        String str = C1720520ulT.LIZ;
        C1720520ulT.LIZJ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4);
        if (fromUser != null) {
            nickName = fromUser.getNickName();
        } else {
            nickName = null;
        }
        if (nickName != null && nickName.length() != 0) {
            if (fromUser != null) {
                nickName2 = fromUser.getNickName();
            } else {
                nickName2 = null;
            }
            textView.setText(nickName2);
        }
        this.birthdayView = getMyView();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, new ACListenerS42S0100000_4(this, 313));
        C541860L6v c541860L6v = new C541860L6v(this.sessionInfo);
        this.adapter = c541860L6v;
        recyclerView.setAdapter(c541860L6v);
        final int iDip2Px = (int) UIUtils.dip2Px(getMyView().getContext(), 12.0f);
        recyclerView.addItemDecoration(new RecyclerView.ItemDecoration(iDip2Px) { // from class: X.05V6
            public final int a;

            {
                this.a = iDip2Px;
            }

            @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
            public final void getItemOffsets(Rect outRect, View view2, RecyclerView parent, RecyclerView.State state) {
                Intrinsics.checkNotNullParameter(outRect, "outRect");
                Intrinsics.checkNotNullParameter(view2, "view");
                Intrinsics.checkNotNullParameter(parent, "parent");
                Intrinsics.checkNotNullParameter(state, "state");
                if (parent.getChildAdapterPosition(view2) == 0) {
                    outRect.left = this.a;
                }
                outRect.right = this.a;
            }
        });
        recyclerView.setLayoutManager(new LinearLayoutManager(getMyView().getContext(), 0, false));
        view.setVisibility(4);
        recyclerView.addOnScrollListener(new ASListenerS0S0000000_2(0));
        this.myViewBg = getMyView().getBackground();
        SingleSessionInfo singleSessionInfo2 = this.sessionInfo;
        if (singleSessionInfo2 != null) {
            conversationId = singleSessionInfo2.getConversationId();
        } else {
            conversationId = null;
        }
        SingleSessionInfo singleSessionInfo3 = this.sessionInfo;
        if (singleSessionInfo3 != null) {
            boolValueOf = Boolean.valueOf(singleSessionInfo3.getFromHalfScreen());
        }
        if (C1722330uoO.LIZ(boolValueOf, conversationId)) {
            getMyView().setBackgroundResource(R.drawable.im_chatroom_topbar_bg_chat_full_bg);
        }
    }
}
