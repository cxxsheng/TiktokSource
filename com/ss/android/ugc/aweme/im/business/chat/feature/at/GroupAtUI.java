package com.ss.android.ugc.aweme.im.business.chat.feature.at;

import X.C1390910mBq;
import X.C1707350uQE;
import X.C1719790ukI;
import X.C1720520ulT;
import X.C2285308qe;
import X.C558270LoE;
import X.InterfaceC1728110uxi;
import Y.ACListenerS42S0100000_4;
import Y.AUListenerS6S0100001_34;
import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ArgbEvaluator;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.view.View;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.ui.AvatarImageView;
import com.ss.android.ugc.aweme.im.abtest.ABIMExperienceOptPart1;
import com.ss.android.ugc.aweme.im.business.chat.root.ChatRoomRootUIApi;
import com.ss.android.ugc.aweme.im.business.group.adapter.NewAtMemberAdapter;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.group.view.AtCollectionType;
import com.ss.android.ugc.aweme.im.widget.CompatFgLinearLayout;
import com.ss.android.ugc.aweme.im.zoom.ZoomUtils;
import com.ss.android.ugc.aweme.rips.DisplayTiming;
import com.ss.android.ugc.aweme.rips.RipsLiveDataDslKt;
import com.ss.android.ugc.aweme.rips.RipsUI;
import com.ss.android.ugc.aweme.rips.TaskPriority;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.AFLambdaS365S0000000_12;
import kotlin.jvm.internal.ALambdaS918S0100000_34;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import t.TimonTransmit;

/* loaded from: classes29.dex */
public final class GroupAtUI extends RipsUI<GroupAtLogic, C1719790ukI> {
    public static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    public final long DURATION;
    public View blackBgView;
    public Drawable blackBgViewBg;
    public final ReadOnlyProperty chatRoomRootUIApi$delegate;
    public boolean checkFullScreen;
    public View inputBlackBgView;
    public Drawable inputBlackBgViewBg;
    public final boolean isInDetailReplyFragment;
    public CompatFgLinearLayout llTitleBar;
    public NewAtMemberAdapter mAdapter;
    public C1707350uQE mAtAllItemView;
    public RecyclerView mMemberListView;
    public Drawable mMemberListViewBg;
    public int panelHeight;
    public ValueAnimator popUpAnimator;
    public SessionInfo sessionInfo;
    public View topBlackBgView;
    public Drawable topBlackFgDrawable;
    public boolean useBlackBgView;

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public int layoutResource() {
        return R.layout.__res_0x7f0d1aac;
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    public final long getDURATION() {
        return this.DURATION;
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public C1719790ukI initialState() {
        return new C1719790ukI(false, false);
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public C1719790ukI provideInitialState() {
        return new C1719790ukI(false, false);
    }

    private final ChatRoomRootUIApi getChatRoomRootUIApi() {
        return (ChatRoomRootUIApi) this.chatRoomRootUIApi$delegate.getValue(this, $$delegatedProperties[0]);
    }

    private final void modifyBackGroundColor() {
        String str = C1720520ulT.LIZ;
        C1720520ulT.LIZIZ(this.inputBlackBgView);
        C1720520ulT.LIZLLL(1, this.mMemberListView);
    }

    public final void dismiss() {
        getLogic().dismiss(true);
    }

    public final boolean isShowing() {
        return getLogic().isShowing();
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public void onAttach() {
        super.onAttach();
        observeInstall();
        observeBgChangeEvent();
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public GroupAtLogic provideLogic() {
        return new GroupAtLogic(getInjectionAware());
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(GroupAtUI.class, "chatRoomRootUIApi", "getChatRoomRootUIApi()Lcom/ss/android/ugc/aweme/im/business/chat/root/ChatRoomRootUIApi;", 0);
        Reflection.property1(propertyReference1Impl);
        $$delegatedProperties = new KProperty[]{propertyReference1Impl};
    }

    private final void observeBgChangeEvent() {
        LiveData<C558270LoE> chatBgChange;
        ChatRoomRootUIApi chatRoomRootUIApi = getChatRoomRootUIApi();
        if (chatRoomRootUIApi != null && (chatBgChange = chatRoomRootUIApi.getChatBgChange()) != null) {
            chatBgChange.observe(getLifecycleOwner(), new C2285308qe(new ALambdaS918S0100000_34(this, 95)));
        }
    }

    private final void observeUIState() {
        RipsLiveDataDslKt.LIZIZ(getUiState(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.im.business.chat.feature.at.GroupAtUI.observeUIState.1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Boolean.valueOf(((C1719790ukI) obj).a);
            }
        }).observe(getLifecycleOwner(), new C2285308qe(new ALambdaS918S0100000_34(this, 102)));
    }

    private final void observeInstall() {
        RipsLiveDataDslKt.LJFF(RipsLiveDataDslKt.LIZIZ(getUiState(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.im.business.chat.feature.at.GroupAtUI.observeInstall.1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Boolean.valueOf(((C1719790ukI) obj).a);
            }
        }), AFLambdaS365S0000000_12.get$arr$(308)).observe(getLifecycleOwner(), new C2285308qe(new ALambdaS918S0100000_34(this, 96)));
    }

    public final void show() {
        if (!getLogic().isShowing()) {
            if (this.checkFullScreen && getLogic().canFullScreenChange()) {
                RecyclerView recyclerView = this.mMemberListView;
                if (recyclerView != null) {
                    recyclerView.setBackgroundColor(0);
                }
                View view = this.blackBgView;
                if (view != null) {
                    view.setBackgroundResource(R.color.__res_0x7f060f4c);
                }
                showOrHideForeground(true);
            }
            getLogic().setShowing(true);
            startAnimation(true);
            getLogic().onRealShow();
        }
    }

    private final void observeUIData() {
        getLogic().getAtMembersListLiveData().observe(getLifecycleOwner(), new C2285308qe(new ALambdaS918S0100000_34(this, 97)));
        getLogic().getForceNotifyLiveData().observe(getLifecycleOwner(), new C2285308qe(new ALambdaS918S0100000_34(this, 98)));
        getLogic().getRemoveOrAddHeaderViewLiveData().observe(getLifecycleOwner(), new C2285308qe(new ALambdaS918S0100000_34(this, 99)));
        getLogic().getRefreshHeaderViewLiveData().observe(getLifecycleOwner(), new C2285308qe(new ALambdaS918S0100000_34(this, 100)));
        getLogic().getScrollToTopLiveData().observe(getLifecycleOwner(), new C2285308qe(new ALambdaS918S0100000_34(this, 101)));
    }

    public final void tryAddHeaderView() {
        NewAtMemberAdapter newAtMemberAdapter;
        NewAtMemberAdapter newAtMemberAdapter2 = this.mAdapter;
        if (newAtMemberAdapter2 != null && newAtMemberAdapter2.LLLLZIL() == 0 && getLogic().supportAtAllMember()) {
            if (this.mAtAllItemView == null) {
                View view = null;
                C1707350uQE c1707350uQE = new C1707350uQE((Context) getInjectionAware().get(Context.class, null), null, 0);
                View.inflate(c1707350uQE.getContext(), R.layout.__res_0x7f0d18e6, c1707350uQE);
                c1707350uQE.c = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c1707350uQE, R.id.dh3);
                c1707350uQE.d = (AvatarImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c1707350uQE, R.id.a50);
                c1707350uQE.e = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c1707350uQE, R.id.a51);
                View view2 = c1707350uQE.c;
                if (view2 != null) {
                    view2.setSelected(true);
                }
                c1707350uQE.E1();
                AtCollectionType type = AtCollectionType.MentionLabelAll;
                Intrinsics.checkNotNullParameter(type, "type");
                c1707350uQE.b = type;
                if (c1707350uQE.a == null) {
                    c1707350uQE.a = new LinkedHashMap();
                }
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = (View) ((LinkedHashMap) c1707350uQE.a).get(Integer.valueOf(R.id.a51));
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c1707350uQE, R.id.a51);
                    if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                        c1707350uQE.a.put(Integer.valueOf(R.id.a51), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
                        view = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
                    }
                    ((TextView) view).setText(type.getTitle());
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c1707350uQE, new ACListenerS42S0100000_4(this, 306));
                    this.mAtAllItemView = c1707350uQE;
                } else {
                    view = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
                    ((TextView) view).setText(type.getTitle());
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c1707350uQE, new ACListenerS42S0100000_4(this, 306));
                    this.mAtAllItemView = c1707350uQE;
                }
            }
            C1707350uQE c1707350uQE2 = this.mAtAllItemView;
            if (c1707350uQE2 != null && (newAtMemberAdapter = this.mAdapter) != null) {
                newAtMemberAdapter.LLLLZLLIL(c1707350uQE2);
            }
        }
    }

    private final void initView() {
        CompatFgLinearLayout compatFgLinearLayout;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        Drawable background;
        Drawable background2;
        RecyclerView recyclerView;
        this.mMemberListView = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getMyView(), R.id.vp6);
        if (this.useBlackBgView) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getMyView(), R.id.b0d);
            this.blackBgView = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setVisibility(0);
            }
        }
        Drawable background3 = null;
        View view = ((Fragment) getInjectionAware().get(Fragment.class, null)).getView();
        if (view != null) {
            compatFgLinearLayout = (CompatFgLinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.qi0);
        } else {
            compatFgLinearLayout = null;
        }
        this.llTitleBar = compatFgLinearLayout;
        if (this.topBlackFgDrawable == null) {
            ColorDrawable colorDrawable = new ColorDrawable();
            colorDrawable.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#BF000000"));
            this.topBlackFgDrawable = colorDrawable;
        }
        showOrHideForeground(false);
        if (view != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.jdc);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
        }
        this.inputBlackBgView = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            background = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getBackground();
        } else {
            background = null;
        }
        this.inputBlackBgViewBg = background;
        View view2 = this.blackBgView;
        if (view2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view2, new ACListenerS42S0100000_4(this, 305));
        }
        this.mAdapter = getLogic().generateRvAdapter(this.mMemberListView);
        RecyclerView recyclerView2 = this.mMemberListView;
        if (recyclerView2 != null) {
            LinearLayoutManager linearLayoutManager = new LinearLayoutManager(getMyView().getContext());
            linearLayoutManager.setOrientation(0);
            recyclerView2.setLayoutManager(linearLayoutManager);
        }
        RecyclerView recyclerView3 = this.mMemberListView;
        if (recyclerView3 != null) {
            recyclerView3.setAdapter(this.mAdapter);
        }
        if (ABIMExperienceOptPart1.LJIILJJIL() && (recyclerView = this.mMemberListView) != null) {
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setColor(ABIMExperienceOptPart1.LIZIZ());
            float fLJI = ZoomUtils.LJI((Context) getInjectionAware().get(Context.class, null), 8);
            gradientDrawable.setCornerRadii(new float[]{fLJI, fLJI, fLJI, fLJI, 0.0f, 0.0f, 0.0f, 0.0f});
            recyclerView.setBackground(gradientDrawable);
        }
        RecyclerView recyclerView4 = this.mMemberListView;
        if (recyclerView4 != null) {
            background2 = recyclerView4.getBackground();
        } else {
            background2 = null;
        }
        this.mMemberListViewBg = background2;
        View view3 = this.blackBgView;
        if (view3 != null) {
            background3 = view3.getBackground();
        }
        this.blackBgViewBg = background3;
    }

    public final void changeForegroundAlpha(int i) {
        CompatFgLinearLayout compatFgLinearLayout = this.llTitleBar;
        if (compatFgLinearLayout != null) {
            compatFgLinearLayout.setCompatFgAlpha(i);
        }
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public void onViewCreated(View myView) {
        Intrinsics.checkNotNullParameter(myView, "myView");
        super.onViewCreated(myView);
        initView();
        observeUIState();
        observeUIData();
        modifyBackGroundColor();
    }

    public final void showOrHideForeground(boolean z) {
        if (z) {
            CompatFgLinearLayout compatFgLinearLayout = this.llTitleBar;
            if (compatFgLinearLayout != null) {
                compatFgLinearLayout.setCompatFg(this.topBlackFgDrawable);
                return;
            }
            return;
        }
        CompatFgLinearLayout compatFgLinearLayout2 = this.llTitleBar;
        if (compatFgLinearLayout2 == null) {
            return;
        }
        compatFgLinearLayout2.setCompatFg(null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GroupAtUI(InterfaceC1728110uxi ripsContext) {
        boolean zBooleanValue;
        super(ripsContext, false, false, TaskPriority.Low, TaskPriority.Low, DisplayTiming.Lazy, false);
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
        this.sessionInfo = (SessionInfo) getInjectionAware().get(SessionInfo.class, null);
        this.chatRoomRootUIApi$delegate = getInjectionAware().LJI(this, ChatRoomRootUIApi.class, null);
        Boolean bool = (Boolean) getInjectionAware().LIZ(Boolean.class, "inDetailReplyFragment");
        if (bool != null) {
            zBooleanValue = bool.booleanValue();
        } else {
            zBooleanValue = false;
        }
        this.isInDetailReplyFragment = zBooleanValue;
        boolean z = !zBooleanValue;
        this.useBlackBgView = z;
        this.checkFullScreen = z;
        this.DURATION = 350L;
    }

    public final void dismiss(boolean z) {
        if (getLogic().isShowing()) {
            getLogic().setShowing(false);
            if (z) {
                startAnimation(false);
            } else {
                getMyView().setVisibility(8);
                if (this.checkFullScreen && getLogic().canFullScreenChange()) {
                    showOrHideForeground(false);
                    View view = this.inputBlackBgView;
                    if (view != null) {
                        view.setBackgroundColor(0);
                    }
                }
            }
            getLogic().afterRealDismiss();
        }
    }

    private final void startAnimation(final boolean z) {
        ValueAnimator valueAnimatorOfFloat;
        if (z) {
            valueAnimatorOfFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
        } else {
            valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        }
        this.popUpAnimator = valueAnimatorOfFloat;
        View view = this.inputBlackBgView;
        ObjectAnimator objectAnimatorOfInt = null;
        if (view != null && this.checkFullScreen && getLogic().canFullScreenChange()) {
            if (z) {
                View view2 = this.inputBlackBgView;
                Intrinsics.checkNotNull(view2);
                objectAnimatorOfInt = ObjectAnimator.ofInt(view, "BackgroundColor", 0, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(view2.getResources(), R.color.__res_0x7f060f4c));
            } else {
                View view3 = this.inputBlackBgView;
                Intrinsics.checkNotNull(view3);
                objectAnimatorOfInt = ObjectAnimator.ofInt(view, "BackgroundColor", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(view3.getResources(), R.color.__res_0x7f060f4c), 0);
            }
            if (objectAnimatorOfInt != null) {
                objectAnimatorOfInt.setDuration(this.DURATION);
                objectAnimatorOfInt.setEvaluator(new ArgbEvaluator());
            } else if (objectAnimatorOfInt != null) {
            }
            objectAnimatorOfInt.setInterpolator(new C1390910mBq());
        }
        ValueAnimator valueAnimator = this.popUpAnimator;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
        }
        ValueAnimator valueAnimator2 = this.popUpAnimator;
        if (valueAnimator2 != null) {
            valueAnimator2.removeAllUpdateListeners();
        }
        ValueAnimator valueAnimator3 = this.popUpAnimator;
        if (valueAnimator3 != null) {
            valueAnimator3.cancel();
        }
        ValueAnimator valueAnimator4 = this.popUpAnimator;
        if (valueAnimator4 != null) {
            valueAnimator4.setInterpolator(new C1390910mBq());
        }
        ValueAnimator valueAnimator5 = this.popUpAnimator;
        if (valueAnimator5 != null) {
            valueAnimator5.setDuration(this.DURATION);
        }
        int height = this.panelHeight;
        if (height <= 0) {
            RecyclerView recyclerView = this.mMemberListView;
            if (recyclerView != null) {
                height = recyclerView.getHeight();
            } else {
                height = 0;
            }
        }
        float f = height;
        ValueAnimator valueAnimator6 = this.popUpAnimator;
        if (valueAnimator6 != null) {
            valueAnimator6.addUpdateListener(new AUListenerS6S0100001_34(this, f, 0));
        }
        ValueAnimator valueAnimator7 = this.popUpAnimator;
        if (valueAnimator7 != null) {
            TimonTransmit.android_animation_Animator_addListener(valueAnimator7, new Animator.AnimatorListener() { // from class: X.0ukD
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animator) {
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
                public final void onAnimationCancel(Animator animator) {
                    Intrinsics.checkNotNullParameter(animator, "animator");
                    this.a.getLogic().setAnimating(false);
                }
            });
        }
        ValueAnimator valueAnimator8 = this.popUpAnimator;
        if (valueAnimator8 != null) {
            TimonTransmit.android_animation_Animator_addListener(valueAnimator8, new Animator.AnimatorListener() { // from class: X.0ukC
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationCancel(Animator animator) {
                    Intrinsics.checkNotNullParameter(animator, "animator");
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animator) {
                    Intrinsics.checkNotNullParameter(animator, "animator");
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationRepeat(Animator animator) {
                    Intrinsics.checkNotNullParameter(animator, "animator");
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationStart(Animator animator) {
                    Intrinsics.checkNotNullParameter(animator, "animator");
                    this.a.getMyView().setVisibility(0);
                    this.a.getLogic().setAnimating(true);
                }
            });
        }
        ValueAnimator valueAnimator9 = this.popUpAnimator;
        if (valueAnimator9 != null) {
            TimonTransmit.android_animation_Animator_addListener(valueAnimator9, new Animator.AnimatorListener() { // from class: X.0ukE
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
                    if (!z) {
                        this.getMyView().setVisibility(8);
                        this.showOrHideForeground(false);
                    }
                    this.getLogic().setAnimating(false);
                }
            });
        }
        if (objectAnimatorOfInt != null) {
            AnimatorSet animatorSet = new AnimatorSet();
            animatorSet.playTogether(this.popUpAnimator, objectAnimatorOfInt);
            animatorSet.start();
        } else {
            ValueAnimator valueAnimator10 = this.popUpAnimator;
            if (valueAnimator10 == null) {
                return;
            }
            valueAnimator10.start();
        }
    }
}
