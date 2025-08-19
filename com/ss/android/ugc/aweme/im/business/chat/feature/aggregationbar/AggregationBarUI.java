package com.ss.android.ugc.aweme.im.business.chat.feature.aggregationbar;

import X.C05FQ;
import X.C0BDN;
import X.C1723450uqC;
import X.C1737900vDV;
import X.C1740710vI2;
import X.C1753150vc6;
import X.C1753180vc9;
import X.C1753210vcC;
import X.C1753290vcK;
import X.C1848800y6N;
import X.C514330JzY;
import X.InterfaceC1728110uxi;
import Y.AUListenerS189S0100000_1;
import Y.AUListenerS191S0100000_3;
import Y.AUListenerS7S0102000_34;
import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.ConversationCoreInfo;
import com.bytedance.im.core.model.Member;
import com.bytedance.im.core.proto.GroupRole;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.business.chat.feature.aggregationbar.AggregationBarLogic;
import com.ss.android.ugc.aweme.im.business.chat.feature.aggregationbar.AggregationBarUI;
import com.ss.android.ugc.aweme.im.business.chat.feature.announcement.BottomLitterBarContainer;
import com.ss.android.ugc.aweme.im.business.chat.feature.announcement.GroupAnnouncementUIApi;
import com.ss.android.ugc.aweme.im.business.chat.feature.title.TitleApi;
import com.ss.android.ugc.aweme.im.business.chat.feature.topmsg.mask.TopMessageChatMaskApi;
import com.ss.android.ugc.aweme.im.business.chat.feature.topmsg.mask.TopMessageInputMaskApi;
import com.ss.android.ugc.aweme.im.business.chat.feature.topmsgdeprecated.TopMessageUIApi;
import com.ss.android.ugc.aweme.im.business.chat.root.ChatRoomRootUIApi;
import com.ss.android.ugc.aweme.im.sdk.abtest.ABIMBigFontOptExp;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.widget.ShadowLinearLayout;
import com.ss.android.ugc.aweme.im.zoom.ZoomUtils;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.rips.DisplayTiming;
import com.ss.android.ugc.aweme.rips.NestedPriorityLogic;
import com.ss.android.ugc.aweme.rips.NestedRipsUI;
import com.ss.android.ugc.aweme.rips.RipsLiveDataDslKt;
import com.ss.android.ugc.aweme.rips.TaskPriority;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.ArrayList;
import kotlin.Deprecated;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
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
import org.greenrobot.eventbus.Subscribe;
import t.TimonTransmit;

@Deprecated(message = "server支持官方群浮条新框架后删除")
/* loaded from: classes29.dex */
public final class AggregationBarUI extends NestedRipsUI<AggregationBarLogic, C1753210vcC> implements AggregationBarUIApi {
    public static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    public static final C1753290vcK Companion;
    public final MutableLiveData<Boolean> aggregationBarShow;
    public BottomLitterBarContainer bottomLitterBarContainer;
    public final boolean canShowAnnounce;
    public final boolean canShowTopMsg;
    public final ReadOnlyProperty chatRoomRootUIApi$delegate;
    public C1753150vc6 curFoldStatus;
    public ShadowLinearLayout foldBgLayer;
    public final ReadOnlyProperty groupAnnouncementUIApi$delegate;
    public boolean hasInit;
    public Boolean isFirstBarState;
    public ShadowLinearLayout lastShowShadowLayout;
    public LinearLayout rootContainer;
    public final SessionInfo sessionInfo;
    public final ReadOnlyProperty titleApi$delegate;
    public LinearLayout topBarContainer;
    public final ReadOnlyProperty topMessageChatMaskApi$delegate;
    public final ReadOnlyProperty topMessageInputMaskApi$delegate;
    public final ReadOnlyProperty topMessageUIApi$delegate;

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public int layoutResource() {
        return R.layout.__res_0x7f0d18b7;
    }

    @Override // com.ss.android.ugc.aweme.rips.NestedRipsUI, com.ss.android.ugc.aweme.rips.RipsUI, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.aggregationbar.AggregationBarUIApi
    public MutableLiveData<Boolean> getAggregationBarShow() {
        return this.aggregationBarShow;
    }

    public final C0BDN getAggregationClickInterceptor() {
        return new C0BDN() { // from class: com.ss.android.ugc.aweme.im.business.chat.feature.aggregationbar.AggregationBarUI.getAggregationClickInterceptor.1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // X.C0BDN
            public final void LIZ(int i, boolean z, final LinearLayout linearLayout, boolean z2, Function1<? super Boolean, Unit> callback) {
                final int iDip2Px;
                Intrinsics.checkNotNullParameter(callback, "callback");
                AggregationBarUI aggregationBarUI = AggregationBarUI.this;
                if (aggregationBarUI.curFoldStatus.LIZ == 2) {
                    aggregationBarUI.changeFoldStatusWithAnim(false);
                    AggregationBarUI.this.mobClickBanner();
                    callback.invoke(Boolean.TRUE);
                    return;
                }
                if (z && linearLayout != null) {
                    int i2 = C1753180vc9.LIZ;
                    final LinearLayout topBarRoot = aggregationBarUI.rootContainer;
                    if (topBarRoot == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("rootContainer");
                        topBarRoot = null;
                    }
                    int showingChildCount = ((AggregationBarLogic) AggregationBarUI.this.getLogic()).getShowingChildCount();
                    final ALambdaS559S0200000_34 aLambdaS559S0200000_34 = new ALambdaS559S0200000_34((Function1) callback, (Function1<? super Boolean, Unit>) AggregationBarUI.this, (AggregationBarUI) 7);
                    Intrinsics.checkNotNullParameter(topBarRoot, "topBarRoot");
                    AnimatorSet animatorSet = new AnimatorSet();
                    int i3 = topBarRoot.getLayoutParams().height;
                    float f = 54.0f;
                    if (showingChildCount == 2) {
                        iDip2Px = (int) UIUtils.dip2Px(C1740710vI2.LIZJ(), 80.0f);
                    } else {
                        iDip2Px = i3 - ((int) UIUtils.dip2Px(C1740710vI2.LIZJ(), 54.0f));
                    }
                    ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(i3, iDip2Px);
                    valueAnimatorOfInt.addUpdateListener(new AUListenerS189S0100000_1((View) topBarRoot, 172));
                    Intrinsics.checkNotNull(valueAnimatorOfInt);
                    TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfInt, new Animator.AnimatorListener() { // from class: X.03cW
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
                            ViewGroup.LayoutParams layoutParams = topBarRoot.getLayoutParams();
                            if (layoutParams != null) {
                                layoutParams.height = iDip2Px;
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(topBarRoot, layoutParams);
                            }
                        }
                    });
                    Context contextLIZJ = C1740710vI2.LIZJ();
                    if (!(linearLayout instanceof ShadowLinearLayout)) {
                        f = 48.0f;
                    }
                    final int iDip2Px2 = (int) UIUtils.dip2Px(contextLIZJ, f);
                    final int iDip2Px3 = (int) UIUtils.dip2Px(C1740710vI2.LIZJ(), 6.0f);
                    ValueAnimator valueAnimatorOfInt2 = ValueAnimator.ofInt(255, 0);
                    valueAnimatorOfInt2.addUpdateListener(new AUListenerS7S0102000_34(iDip2Px2, iDip2Px3, linearLayout, 0));
                    Intrinsics.checkNotNull(valueAnimatorOfInt2);
                    TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfInt2, new Animator.AnimatorListener() { // from class: X.0vcA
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
                            Drawable drawableMutate;
                            Intrinsics.checkNotNullParameter(animator, "animator");
                            linearLayout.setVisibility(8);
                            Drawable background = linearLayout.getBackground();
                            if (background != null && (drawableMutate = background.mutate()) != null) {
                                drawableMutate.setAlpha(255);
                            }
                            int i4 = C1753180vc9.LIZ;
                            C1753180vc9.LIZJ(linearLayout, iDip2Px2, iDip2Px3);
                            aLambdaS559S0200000_34.invoke();
                        }
                    });
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(valueAnimatorOfInt);
                    arrayList.add(valueAnimatorOfInt2);
                    if (!arrayList.isEmpty()) {
                        animatorSet.playTogether(arrayList);
                        animatorSet.setDuration(200L);
                        animatorSet.start();
                        return;
                    }
                    return;
                }
                if (aggregationBarUI.getTopMessageUIApi().tryResetRemoveTv(i) && z2) {
                    callback.invoke(Boolean.TRUE);
                } else {
                    callback.invoke(Boolean.FALSE);
                }
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public void onCreate() {
        super.onCreate();
        bindBarInternal();
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public void onDestroy() {
        super.onDestroy();
        EventBusWrapper.unregister(this);
    }

    private final void bindBarInternal() {
        attach(new ALambdaS865S0100000_34(this, 172));
    }

    private final TitleApi getTitleApi() {
        return (TitleApi) this.titleApi$delegate.getValue(this, $$delegatedProperties[4]);
    }

    private final TopMessageChatMaskApi getTopMessageChatMaskApi() {
        return (TopMessageChatMaskApi) this.topMessageChatMaskApi$delegate.getValue(this, $$delegatedProperties[1]);
    }

    private final TopMessageInputMaskApi getTopMessageInputMaskApi() {
        return (TopMessageInputMaskApi) this.topMessageInputMaskApi$delegate.getValue(this, $$delegatedProperties[2]);
    }

    public final ChatRoomRootUIApi getChatRoomRootUIApi() {
        return (ChatRoomRootUIApi) this.chatRoomRootUIApi$delegate.getValue(this, $$delegatedProperties[5]);
    }

    public final GroupAnnouncementUIApi getGroupAnnouncementUIApi() {
        return (GroupAnnouncementUIApi) this.groupAnnouncementUIApi$delegate.getValue(this, $$delegatedProperties[0]);
    }

    public final TopMessageUIApi getTopMessageUIApi() {
        return (TopMessageUIApi) this.topMessageUIApi$delegate.getValue(this, $$delegatedProperties[3]);
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public C1753210vcC initialState() {
        return new C1753210vcC(false, new C1753150vc6(0, -1));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.aggregationbar.AggregationBarUIApi
    public boolean isFold() {
        return ((AggregationBarLogic) getLogic()).curIsFold();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void onMaskClicked() {
        if (!((AggregationBarLogic) getLogic()).curIsFold() && ((AggregationBarLogic) getLogic()).getShowingChildCount() != 1) {
            changeFoldStatusWithAnim(true);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.aggregationbar.AggregationBarUIApi
    public void foldAggregationBar() {
        if (!((AggregationBarLogic) getLogic()).curIsFold() && ((AggregationBarLogic) getLogic()).getShowingChildCount() != 1) {
            changeFoldStatusWithAnim(true);
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.aggregationbar.AggregationBarUIApi
    public boolean isVisible() {
        if (getViewInstalled()) {
            LinearLayout linearLayout = this.rootContainer;
            if (linearLayout == null) {
                Intrinsics.throwUninitializedPropertyAccessException("rootContainer");
                linearLayout = null;
            }
            if (linearLayout.getVisibility() == 0) {
                return true;
            }
            return false;
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final ShadowLinearLayout getFirstShowingShadowLayout() {
        int firstShowingChildType = ((AggregationBarLogic) getLogic()).getFirstShowingChildType();
        if (firstShowingChildType != 0) {
            if (firstShowingChildType != 1) {
                return null;
            }
            return getGroupAnnouncementUIApi().getShadowLayout();
        }
        return getTopMessageUIApi().getShadowLayout();
    }

    /* JADX WARN: Type inference failed for: r0v12, types: [X.0vcK] */
    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(AggregationBarUI.class, "groupAnnouncementUIApi", "getGroupAnnouncementUIApi()Lcom/ss/android/ugc/aweme/im/business/chat/feature/announcement/GroupAnnouncementUIApi;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(AggregationBarUI.class, "topMessageChatMaskApi", "getTopMessageChatMaskApi()Lcom/ss/android/ugc/aweme/im/business/chat/feature/topmsg/mask/TopMessageChatMaskApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(AggregationBarUI.class, "topMessageInputMaskApi", "getTopMessageInputMaskApi()Lcom/ss/android/ugc/aweme/im/business/chat/feature/topmsg/mask/TopMessageInputMaskApi;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(AggregationBarUI.class, "topMessageUIApi", "getTopMessageUIApi()Lcom/ss/android/ugc/aweme/im/business/chat/feature/topmsgdeprecated/TopMessageUIApi;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(AggregationBarUI.class, "titleApi", "getTitleApi()Lcom/ss/android/ugc/aweme/im/business/chat/feature/title/TitleApi;", 0);
        Reflection.property1(propertyReference1Impl5);
        PropertyReference1Impl propertyReference1Impl6 = new PropertyReference1Impl(AggregationBarUI.class, "chatRoomRootUIApi", "getChatRoomRootUIApi()Lcom/ss/android/ugc/aweme/im/business/chat/root/ChatRoomRootUIApi;", 0);
        Reflection.property1(propertyReference1Impl6);
        $$delegatedProperties = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5, propertyReference1Impl6};
        Companion = new Object() { // from class: X.0vcK
        };
    }

    private final void mobAggregationBarShow() {
        Integer numValueOf;
        String str;
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(this.sessionInfo.getConversationId());
        if (conversationLJII == null) {
            return;
        }
        Member member = conversationLJII.getMember();
        if (member != null) {
            numValueOf = Integer.valueOf(member.getRole());
        } else {
            numValueOf = null;
        }
        int value = GroupRole.OWNER.getValue();
        if (numValueOf != null && numValueOf.intValue() == value) {
            str = "owner";
        } else {
            int value2 = GroupRole.MANAGER.getValue();
            if (numValueOf != null && numValueOf.intValue() == value2) {
                str = "manager";
            } else {
                str = "member";
            }
        }
        C1848800y6N.LJLLLLLL("multiple", conversationLJII, ConversationExtKt.LJJJLZIJ(conversationLJII), str);
    }

    public final void mobClickBanner() {
        Integer numValueOf;
        String str;
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(this.sessionInfo.getConversationId());
        if (conversationLJII == null) {
            return;
        }
        Member member = conversationLJII.getMember();
        Long lValueOf = null;
        if (member != null) {
            numValueOf = Integer.valueOf(member.getRole());
        } else {
            numValueOf = null;
        }
        int value = GroupRole.OWNER.getValue();
        if (numValueOf != null && numValueOf.intValue() == value) {
            str = "owner";
        } else {
            int value2 = GroupRole.MANAGER.getValue();
            if (numValueOf != null && numValueOf.intValue() == value2) {
                str = "manager";
            } else {
                str = "member";
            }
        }
        ConversationCoreInfo coreInfo = conversationLJII.getCoreInfo();
        if (coreInfo != null) {
            lValueOf = Long.valueOf(coreInfo.getOwner());
        }
        String strValueOf = String.valueOf(lValueOf);
        String conversationId = conversationLJII.getConversationId();
        Intrinsics.checkNotNullExpressionValue(conversationId, "getConversationId(...)");
        C1848800y6N.LJIL(strValueOf, conversationId, "multiple", "expand", ConversationExtKt.LJJJLZIJ(conversationLJII), str, null, null, null, null, null);
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public void onAttach() {
        super.onAttach();
        RipsLiveDataDslKt.LJFF(RipsLiveDataDslKt.LIZIZ(getUiState(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.im.business.chat.feature.aggregationbar.AggregationBarUI.onAttach.1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Boolean.valueOf(((C1753210vcC) obj).b);
            }
        }), AFLambdaS365S0000000_12.get$arr$(305)).observe(getLifecycleOwner(), new C514330JzY(new ALambdaS918S0100000_34(this, 73)));
        RipsLiveDataDslKt.LIZIZ(getUiState(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.im.business.chat.feature.aggregationbar.AggregationBarUI.onAttach.4
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Boolean.valueOf(((C1753210vcC) obj).b);
            }
        }).observe(getLifecycleOwner(), new C514330JzY(new ALambdaS918S0100000_34(this, 74)));
        RipsLiveDataDslKt.LIZIZ(getUiState(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.im.business.chat.feature.aggregationbar.AggregationBarUI.onAttach.6
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C1753210vcC) obj).c;
            }
        }).observe(getLifecycleOwner(), new C514330JzY(new ALambdaS918S0100000_34(this, 75)));
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void resetLayoutParams() {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        ViewGroup.MarginLayoutParams marginLayoutParams2;
        if (!getViewInstalled()) {
            return;
        }
        LinearLayout linearLayout = this.rootContainer;
        LinearLayout linearLayout2 = null;
        if (linearLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootContainer");
            linearLayout = null;
        }
        linearLayout.getBackground().mutate().setAlpha(0);
        ShadowLinearLayout shadowLinearLayout = this.foldBgLayer;
        if (shadowLinearLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("foldBgLayer");
            shadowLinearLayout = null;
        }
        shadowLinearLayout.setAlpha(0.0f);
        int i = C1753180vc9.LIZ;
        setRootContainerHeight((int) UIUtils.dip2Px(C1740710vI2.LIZJ(), 80.0f));
        getTopMessageChatMaskApi().resetMaskLayoutParams();
        getTopMessageInputMaskApi().resetMaskLayoutParams();
        getChatRoomRootUIApi().resetTitleDividerColor();
        getTitleApi().resetTitleBg();
        BottomLitterBarContainer bottomLitterBarContainer = this.bottomLitterBarContainer;
        if (bottomLitterBarContainer == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bottomLitterBarContainer");
            bottomLitterBarContainer = null;
        }
        bottomLitterBarContainer.setVisibility(8);
        ((AggregationBarLogic) getLogic()).setCurIsFold(true);
        getTopMessageUIApi().tryResetRemoveTv(-1);
        ShadowLinearLayout firstShowingShadowLayout = getFirstShowingShadowLayout();
        if (firstShowingShadowLayout != null) {
            firstShowingShadowLayout.setPadding(firstShowingShadowLayout.getPaddingLeft(), (int) UIUtils.dip2Px(C1740710vI2.LIZJ(), 8.0f), firstShowingShadowLayout.getPaddingRight(), (int) UIUtils.dip2Px(C1740710vI2.LIZJ(), 24.0f));
            ViewGroup.LayoutParams layoutParams = firstShowingShadowLayout.getLayoutParams();
            if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
                marginLayoutParams2.height = (int) UIUtils.dip2Px(C1740710vI2.LIZJ(), 80.0f);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(firstShowingShadowLayout, marginLayoutParams2);
            }
            firstShowingShadowLayout.f = UIUtils.dip2Px(C1740710vI2.LIZJ(), 8.0f);
            firstShowingShadowLayout.k = 31;
            firstShowingShadowLayout.requestLayout();
        }
        LinearLayout linearLayout3 = this.topBarContainer;
        if (linearLayout3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("topBarContainer");
            linearLayout3 = null;
        }
        ViewGroup.LayoutParams layoutParams2 = linearLayout3.getLayoutParams();
        if ((layoutParams2 instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams2) != null) {
            marginLayoutParams.topMargin = 0;
            LinearLayout linearLayout4 = this.topBarContainer;
            if (linearLayout4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("topBarContainer");
            } else {
                linearLayout2 = linearLayout4;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(linearLayout2, marginLayoutParams);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void initFoldStatus() {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        LinearLayout linearLayout = null;
        if (this.curFoldStatus.LIZ == 2) {
            ShadowLinearLayout shadowLinearLayout = this.foldBgLayer;
            if (shadowLinearLayout == null) {
                Intrinsics.throwUninitializedPropertyAccessException("foldBgLayer");
                shadowLinearLayout = null;
            }
            shadowLinearLayout.setVisibility(0);
        } else {
            ShadowLinearLayout shadowLinearLayout2 = this.foldBgLayer;
            if (shadowLinearLayout2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("foldBgLayer");
                shadowLinearLayout2 = null;
            }
            shadowLinearLayout2.setVisibility(8);
        }
        LinearLayout linearLayout2 = this.rootContainer;
        if (linearLayout2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootContainer");
            linearLayout2 = null;
        }
        linearLayout2.getBackground().mutate().setAlpha(0);
        setRootContainerHeight((int) UIUtils.dip2Px(C1740710vI2.LIZJ(), 80.0f));
        BottomLitterBarContainer bottomLitterBarContainer = this.bottomLitterBarContainer;
        if (bottomLitterBarContainer == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bottomLitterBarContainer");
            bottomLitterBarContainer = null;
        }
        bottomLitterBarContainer.setVisibility(8);
        LinearLayout linearLayout3 = this.topBarContainer;
        if (linearLayout3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("topBarContainer");
            linearLayout3 = null;
        }
        ViewGroup.LayoutParams layoutParams = linearLayout3.getLayoutParams();
        if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
            marginLayoutParams.topMargin = 0;
            LinearLayout linearLayout4 = this.topBarContainer;
            if (linearLayout4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("topBarContainer");
            } else {
                linearLayout = linearLayout4;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(linearLayout, marginLayoutParams);
        }
        ((AggregationBarLogic) getLogic()).setCurIsFold(true);
    }

    @Subscribe
    public final void onEvent(C05FQ event) {
        Intrinsics.checkNotNullParameter(event, "event");
        onMaskClicked();
    }

    public final void setRootContainerHeight(int i) {
        LinearLayout linearLayout = this.rootContainer;
        LinearLayout linearLayout2 = null;
        if (linearLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootContainer");
            linearLayout = null;
        }
        ViewGroup.LayoutParams layoutParams = linearLayout.getLayoutParams();
        if (layoutParams != null) {
            layoutParams.height = i;
            LinearLayout linearLayout3 = this.rootContainer;
            if (linearLayout3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("rootContainer");
            } else {
                linearLayout2 = linearLayout3;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(linearLayout2, layoutParams);
        }
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public View onCreateView(ViewGroup parent) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RipsUI call onCreateView ");
        sb.append(this);
        C1737900vDV.LIZIZ(StringBuilderCache.release(sb));
        Context contextLJIIIIZZ = ZoomUtils.LJIIIIZZ(parent.getContext());
        if (contextLJIIIIZZ == null) {
            contextLJIIIIZZ = parent.getContext();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(contextLJIIIIZZ), layoutResource(), parent, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public void onHidden(boolean z) {
        super.onHidden(z);
        if (z && !((AggregationBarLogic) getLogic()).curIsFold() && ((AggregationBarLogic) getLogic()).getShowingChildCount() != 1) {
            changeFoldStatusWithAnim(true);
        }
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public void onViewCreated(View myView) {
        Intrinsics.checkNotNullParameter(myView, "myView");
        super.onViewCreated(myView);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(myView, R.id.pub);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.rootContainer = (LinearLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(myView, R.id._9t_res_0x7f0a05ec);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.topBarContainer = (LinearLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(myView, R.id._9u_res_0x7f0a05ed);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.foldBgLayer = (ShadowLinearLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(myView, R.id._9s_res_0x7f0a05eb);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        BottomLitterBarContainer bottomLitterBarContainer = (BottomLitterBarContainer) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        this.bottomLitterBarContainer = bottomLitterBarContainer;
        LinearLayout linearLayout = null;
        if (bottomLitterBarContainer == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bottomLitterBarContainer");
            bottomLitterBarContainer = null;
        }
        bottomLitterBarContainer.setCallback(new ALambdaS865S0100000_34(this, 173));
        LinearLayout linearLayout2 = this.rootContainer;
        if (linearLayout2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootContainer");
        } else {
            linearLayout = linearLayout2;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(linearLayout, new View.OnClickListener() { // from class: X.04jE
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ViewEventTracker.onViewClick(view);
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    LIZ(this, view);
                } else {
                    OperateMonitor.onClick(view, ViewOnClickListenerC1220104jE.class.getName());
                    LIZ(this, view);
                }
            }

            public static void LIZ(ViewOnClickListenerC1220104jE viewOnClickListenerC1220104jE, View view) {
                String simpleName;
                viewOnClickListenerC1220104jE.getClass();
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",2,");
                        sb.append(viewOnClickListenerC1220104jE.toString());
                        sb.append(',');
                        if (view == null) {
                            simpleName = null;
                        } else {
                            simpleName = view.getClass().getSimpleName();
                        }
                        sb.append(simpleName);
                        sb.append(',');
                        sb.append(strLIZ);
                        C0XNL.LIZJ.LIZ(sb.toString());
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.cha.fea.aggregationbar.AggregationBarUI$onViewCreated$2", "com_ss_android_ugc_aweme_im_business_chat_feature_aggregationbar_AggregationBarUI$onViewCreated$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
        EventBusWrapper.register(this);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void onFoldStatusChanged(C1753150vc6 c1753150vc6) {
        if (!getViewInstalled()) {
            return;
        }
        if (this.curFoldStatus.LIZ != 2 && c1753150vc6.LIZ == 2) {
            mobAggregationBarShow();
        }
        this.curFoldStatus = c1753150vc6;
        int i = c1753150vc6.LIZ;
        ShadowLinearLayout shadowLinearLayout = null;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i == 3) {
                        BottomLitterBarContainer bottomLitterBarContainer = this.bottomLitterBarContainer;
                        if (bottomLitterBarContainer == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("bottomLitterBarContainer");
                            bottomLitterBarContainer = null;
                        }
                        bottomLitterBarContainer.setVisibility(0);
                        ShadowLinearLayout shadowLinearLayout2 = this.foldBgLayer;
                        if (shadowLinearLayout2 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("foldBgLayer");
                        } else {
                            shadowLinearLayout = shadowLinearLayout2;
                        }
                        shadowLinearLayout.setVisibility(8);
                        int i2 = C1753180vc9.LIZ;
                        setRootContainerHeight(C1753180vc9.LIZ(((AggregationBarLogic) getLogic()).getShowingChildCount()));
                        return;
                    }
                    return;
                }
                BottomLitterBarContainer bottomLitterBarContainer2 = this.bottomLitterBarContainer;
                if (bottomLitterBarContainer2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("bottomLitterBarContainer");
                    bottomLitterBarContainer2 = null;
                }
                bottomLitterBarContainer2.setVisibility(8);
                ShadowLinearLayout shadowLinearLayout3 = this.foldBgLayer;
                if (shadowLinearLayout3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("foldBgLayer");
                    shadowLinearLayout3 = null;
                }
                shadowLinearLayout3.setVisibility(0);
                ShadowLinearLayout shadowLinearLayout4 = this.foldBgLayer;
                if (shadowLinearLayout4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("foldBgLayer");
                } else {
                    shadowLinearLayout = shadowLinearLayout4;
                }
                shadowLinearLayout.setAlpha(1.0f);
                setRootContainerHeight((int) UIUtils.dip2Px(C1740710vI2.LIZJ(), 80.0f));
                return;
            }
            BottomLitterBarContainer bottomLitterBarContainer3 = this.bottomLitterBarContainer;
            if (bottomLitterBarContainer3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("bottomLitterBarContainer");
                bottomLitterBarContainer3 = null;
            }
            bottomLitterBarContainer3.setVisibility(8);
            ShadowLinearLayout shadowLinearLayout5 = this.foldBgLayer;
            if (shadowLinearLayout5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("foldBgLayer");
            } else {
                shadowLinearLayout = shadowLinearLayout5;
            }
            shadowLinearLayout.setVisibility(8);
            setRootContainerHeight((int) UIUtils.dip2Px(C1740710vI2.LIZJ(), 80.0f));
            resetLayoutParams();
            return;
        }
        BottomLitterBarContainer bottomLitterBarContainer4 = this.bottomLitterBarContainer;
        if (bottomLitterBarContainer4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bottomLitterBarContainer");
            bottomLitterBarContainer4 = null;
        }
        bottomLitterBarContainer4.setVisibility(8);
        ShadowLinearLayout shadowLinearLayout6 = this.foldBgLayer;
        if (shadowLinearLayout6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("foldBgLayer");
        } else {
            shadowLinearLayout = shadowLinearLayout6;
        }
        shadowLinearLayout.setVisibility(8);
        if (!Intrinsics.areEqual(this.isFirstBarState, Boolean.TRUE)) {
            resetLayoutParams();
        }
        ((NestedPriorityLogic) getLogic()).requestToHide();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void changeFoldStatusWithAnim(boolean z) {
        boolean z2;
        float f;
        float f2;
        int i;
        int i2;
        float f3;
        if (!getViewInstalled()) {
            return;
        }
        if ((!((AggregationBarLogic) getLogic()).curIsFold() && z) || (((AggregationBarLogic) getLogic()).curIsFold() && !z)) {
            if (!((AggregationBarLogic) getLogic()).curIsFold() && z) {
                z2 = true;
            } else {
                z2 = false;
            }
            ShadowLinearLayout firstShowingShadowLayout = getFirstShowingShadowLayout();
            ShadowLinearLayout shadowLinearLayout = this.foldBgLayer;
            LinearLayout rootContainer = null;
            if (shadowLinearLayout == null) {
                Intrinsics.throwUninitializedPropertyAccessException("foldBgLayer");
                shadowLinearLayout = null;
            }
            float[] fArr = new float[2];
            float f4 = 0.0f;
            if (z2) {
                f = 0.0f;
            } else {
                f = 1.0f;
            }
            fArr[0] = f;
            if (z2) {
                f2 = 1.0f;
            } else {
                f2 = 0.0f;
            }
            fArr[1] = f2;
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(shadowLinearLayout, "alpha", fArr);
            int i3 = C1753180vc9.LIZ;
            LinearLayout rootContainer2 = this.rootContainer;
            if (rootContainer2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("rootContainer");
                rootContainer2 = null;
            }
            Intrinsics.checkNotNullParameter(rootContainer2, "rootContainer");
            int i4 = 255;
            if (z2) {
                i = 255;
                i4 = 0;
            } else {
                i = 0;
            }
            ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(i, i4);
            valueAnimatorOfInt.addUpdateListener(new AUListenerS191S0100000_3(rootContainer2, 43));
            int showingChildCount = ((AggregationBarLogic) getLogic()).getShowingChildCount();
            LinearLayout linearLayout = this.rootContainer;
            if (linearLayout == null) {
                Intrinsics.throwUninitializedPropertyAccessException("rootContainer");
            } else {
                rootContainer = linearLayout;
            }
            Intrinsics.checkNotNullParameter(rootContainer, "rootContainer");
            int iLIZ = C1753180vc9.LIZ(showingChildCount);
            int iDip2Px = (int) UIUtils.dip2Px(C1740710vI2.LIZJ(), 62.0f);
            if (z2) {
                i2 = iLIZ;
                iLIZ = iDip2Px;
            } else {
                i2 = iDip2Px;
            }
            ValueAnimator valueAnimatorOfInt2 = ValueAnimator.ofInt(i2, iLIZ);
            valueAnimatorOfInt2.addUpdateListener(new AUListenerS189S0100000_1((View) rootContainer, 171));
            Triple triple = new Triple(valueAnimatorOfInt2, Integer.valueOf(i2), Integer.valueOf(iLIZ));
            if (z2) {
                f3 = 0.0f;
                f4 = 1.0f;
            } else {
                f3 = 1.0f;
            }
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(f3, f4);
            valueAnimatorOfFloat.addUpdateListener(new AUListenerS189S0100000_1((Object) firstShowingShadowLayout, 173));
            Animator maskAlphaAnimator = getTopMessageChatMaskApi().getMaskAlphaAnimator(z2);
            Animator maskAlphaAnimator2 = getTopMessageInputMaskApi().getMaskAlphaAnimator(z2);
            Animator titleDividerColorAnimator = getChatRoomRootUIApi().getTitleDividerColorAnimator(z2);
            Animator titleBgAnimator = getTitleApi().getTitleBgAnimator(z2);
            Animator removeTvFoldAnim = getTopMessageUIApi().getRemoveTvFoldAnim(z2);
            ArrayList arrayList = new ArrayList();
            Intrinsics.checkNotNull(objectAnimatorOfFloat);
            arrayList.add(objectAnimatorOfFloat);
            arrayList.add(valueAnimatorOfInt);
            arrayList.add(triple.getFirst());
            arrayList.add(valueAnimatorOfFloat);
            if (titleDividerColorAnimator != null) {
                arrayList.add(titleDividerColorAnimator);
            }
            if (titleBgAnimator != null) {
                arrayList.add(titleBgAnimator);
            }
            if (maskAlphaAnimator != null) {
                arrayList.add(maskAlphaAnimator);
            }
            if (maskAlphaAnimator2 != null) {
                arrayList.add(maskAlphaAnimator2);
            }
            if (removeTvFoldAnim != null) {
                arrayList.add(removeTvFoldAnim);
            }
            Animator.AnimatorListener animatorListener = getAnimatorListener(z2, ((Number) triple.getSecond()).intValue(), ((Number) triple.getThird()).intValue());
            AnimatorSet animatorSet = new AnimatorSet();
            animatorSet.playTogether(arrayList);
            TimonTransmit.android_animation_Animator_addListener(animatorSet, animatorListener);
            animatorSet.setDuration(200L);
            animatorSet.start();
        }
    }

    private final Animator.AnimatorListener getAnimatorListener(final boolean z, final int i, final int i2) {
        final ShadowLinearLayout firstShowingShadowLayout = getFirstShowingShadowLayout();
        return new Animator.AnimatorListener() { // from class: X.0vcB
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationRepeat(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                int i3;
                int i4;
                ShadowLinearLayout shadowLinearLayout;
                ViewGroup.MarginLayoutParams marginLayoutParams;
                Intrinsics.checkNotNullParameter(animation, "animation");
                LinearLayout linearLayout = this.a.rootContainer;
                if (linearLayout == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("rootContainer");
                    linearLayout = null;
                }
                Drawable drawableMutate = linearLayout.getBackground().mutate();
                if (z) {
                    i3 = 0;
                } else {
                    i3 = 255;
                }
                drawableMutate.setAlpha(i3);
                ShadowLinearLayout shadowLinearLayout2 = this.a.foldBgLayer;
                if (shadowLinearLayout2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("foldBgLayer");
                    shadowLinearLayout2 = null;
                }
                if (z) {
                    i4 = 0;
                } else {
                    i4 = 8;
                }
                shadowLinearLayout2.setVisibility(i4);
                this.a.setRootContainerHeight(i2);
                if (z) {
                    BottomLitterBarContainer bottomLitterBarContainer = this.a.bottomLitterBarContainer;
                    if (bottomLitterBarContainer == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("bottomLitterBarContainer");
                        bottomLitterBarContainer = null;
                    }
                    bottomLitterBarContainer.setVisibility(8);
                    ((AggregationBarLogic) this.a.getLogic()).setCurIsFold(true);
                } else {
                    ((AggregationBarLogic) this.a.getLogic()).setCurIsFold(false);
                }
                ((AggregationBarLogic) this.a.getLogic()).updateFoldStatus();
                this.a.getTopMessageUIApi().tryResetRemoveTv(-1);
                if (z && (shadowLinearLayout = firstShowingShadowLayout) != null) {
                    shadowLinearLayout.setPadding(shadowLinearLayout.getPaddingLeft(), shadowLinearLayout.getPaddingTop(), shadowLinearLayout.getPaddingRight(), (int) UIUtils.dip2Px(C1740710vI2.LIZJ(), 24.0f));
                    ViewGroup.LayoutParams layoutParams = shadowLinearLayout.getLayoutParams();
                    if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
                        marginLayoutParams.height = (int) UIUtils.dip2Px(C1740710vI2.LIZJ(), 80.0f);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(shadowLinearLayout, marginLayoutParams);
                    }
                }
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animation) {
                int i3;
                ViewGroup.MarginLayoutParams marginLayoutParams;
                int i4;
                float f;
                ViewGroup.MarginLayoutParams marginLayoutParams2;
                Intrinsics.checkNotNullParameter(animation, "animation");
                ShadowLinearLayout shadowLinearLayout = this.a.foldBgLayer;
                LinearLayout linearLayout = null;
                if (shadowLinearLayout == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("foldBgLayer");
                    shadowLinearLayout = null;
                }
                int iRoundToInt = 0;
                if (shadowLinearLayout.getVisibility() != 0) {
                    ShadowLinearLayout shadowLinearLayout2 = this.a.foldBgLayer;
                    if (shadowLinearLayout2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("foldBgLayer");
                        shadowLinearLayout2 = null;
                    }
                    shadowLinearLayout2.setVisibility(0);
                }
                this.a.setRootContainerHeight(i);
                if (!z) {
                    BottomLitterBarContainer bottomLitterBarContainer = this.a.bottomLitterBarContainer;
                    if (bottomLitterBarContainer == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("bottomLitterBarContainer");
                        bottomLitterBarContainer = null;
                    }
                    bottomLitterBarContainer.setVisibility(0);
                }
                ChatRoomRootUIApi chatRoomRootUIApi = this.a.getChatRoomRootUIApi();
                if (z) {
                    i3 = 0;
                } else {
                    i3 = 8;
                }
                chatRoomRootUIApi.setTopDividerVisible(i3);
                int iDip2Px = (int) UIUtils.dip2Px(C1740710vI2.LIZJ(), 8.0f);
                ShadowLinearLayout shadowLinearLayout3 = firstShowingShadowLayout;
                if (shadowLinearLayout3 != null) {
                    boolean z2 = z;
                    if (z2) {
                        i4 = iDip2Px;
                    } else {
                        i4 = 0;
                    }
                    int iDip2Px2 = (int) UIUtils.dip2Px(C1740710vI2.LIZJ(), 6.0f);
                    Context contextLIZJ = C1740710vI2.LIZJ();
                    if (z2) {
                        f = 62.0f;
                    } else {
                        f = 54.0f;
                    }
                    int iDip2Px3 = (int) UIUtils.dip2Px(contextLIZJ, f);
                    shadowLinearLayout3.setPadding(shadowLinearLayout3.getPaddingLeft(), i4, shadowLinearLayout3.getPaddingRight(), iDip2Px2);
                    ViewGroup.LayoutParams layoutParams = shadowLinearLayout3.getLayoutParams();
                    if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
                        marginLayoutParams2.height = iDip2Px3;
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(shadowLinearLayout3, marginLayoutParams2);
                    }
                }
                if (!z) {
                    if (ABIMBigFontOptExp.LIZ()) {
                        iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 9, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                    } else {
                        iRoundToInt = iDip2Px;
                    }
                }
                LinearLayout linearLayout2 = this.a.topBarContainer;
                if (linearLayout2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("topBarContainer");
                    linearLayout2 = null;
                }
                ViewGroup.LayoutParams layoutParams2 = linearLayout2.getLayoutParams();
                if ((layoutParams2 instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams2) != null) {
                    AggregationBarUI aggregationBarUI = this.a;
                    marginLayoutParams.topMargin = iRoundToInt;
                    LinearLayout linearLayout3 = aggregationBarUI.topBarContainer;
                    if (linearLayout3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("topBarContainer");
                    } else {
                        linearLayout = linearLayout3;
                    }
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(linearLayout, marginLayoutParams);
                }
            }
        };
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AggregationBarUI(boolean z, boolean z2, InterfaceC1728110uxi ripsContext) {
        super(ripsContext, false, false, TaskPriority.Low, TaskPriority.Low, DisplayTiming.AfterFirstFrame);
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
        this.canShowTopMsg = z;
        this.canShowAnnounce = z2;
        this.groupAnnouncementUIApi$delegate = getInjectionAware().LJIIIZ(this, GroupAnnouncementUIApi.class, null);
        this.topMessageChatMaskApi$delegate = getInjectionAware().LJIIIZ(this, TopMessageChatMaskApi.class, null);
        this.topMessageInputMaskApi$delegate = getInjectionAware().LJIIIZ(this, TopMessageInputMaskApi.class, null);
        this.topMessageUIApi$delegate = getInjectionAware().LJIIIZ(this, TopMessageUIApi.class, null);
        this.titleApi$delegate = getInjectionAware().LJIIIZ(this, TitleApi.class, null);
        this.chatRoomRootUIApi$delegate = getInjectionAware().LJIIIZ(this, ChatRoomRootUIApi.class, null);
        this.curFoldStatus = new C1753150vc6(0, -1);
        this.sessionInfo = (SessionInfo) getInjectionAware().get(SessionInfo.class, null);
        this.aggregationBarShow = new MutableLiveData<>();
    }
}
