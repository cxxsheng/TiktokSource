package com.ss.android.ugc.aweme.im.sdk.chat.rips.inputtips.consult;

import X.C08RP;
import X.C08RS;
import X.C1720520ulT;
import X.C1722330uoO;
import X.C514890K1c;
import X.C558270LoE;
import X.C572500MQr;
import X.InterfaceC1728110uxi;
import Y.AUListenerS198S0100000_13;
import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.LinearInterpolator;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.common.utils.UExKt;
import com.im.infra.utils.DuxUnitExtensionKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.abtest.ABIMExperienceOptPart1;
import com.ss.android.ugc.aweme.im.business.chat.feature.bottomarea.ChatBottomApi;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.drawer.ImInputDrawerExp;
import com.ss.android.ugc.aweme.im.business.chat.root.ChatRoomRootUIApi;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.rips.DisplayTiming;
import com.ss.android.ugc.aweme.rips.RipsUI;
import com.ss.android.ugc.aweme.rips.TaskPriority;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import java.util.ArrayList;
import kotlin.jvm.internal.ALambdaS897S0100000_13;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import t.TimonTransmit;

/* loaded from: classes6.dex */
public final class ConsultTrayUI extends RipsUI<ConsultTrayLogic, C572500MQr> {
    public static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    public final int BG_PRIMARY;
    public final Drawable DRAWABLE_ORIGIN_ROOT_BG;
    public final int barHeight;
    public final ReadOnlyProperty bottomRipsApi$delegate;
    public final ReadOnlyProperty chatRoomRootUIApi$delegate;
    public AnimatorSet curAnimatorSet;
    public C08RS imTrayPhraseAdapter;
    public C08RP itemListener;
    public final SessionInfo sessionInfo;
    public RecyclerView trayPhraseListView;
    public View uiView;

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public int layoutResource() {
        return R.layout.__res_0x7f0d16bf;
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    public final SessionInfo getSessionInfo() {
        return this.sessionInfo;
    }

    private final void adjustWallpaper() {
        View view = this.uiView;
        if (view != null) {
            view.setBackgroundColor(0);
        }
    }

    private final ChatBottomApi getBottomRipsApi() {
        return (ChatBottomApi) this.bottomRipsApi$delegate.getValue(this, $$delegatedProperties[0]);
    }

    private final ChatRoomRootUIApi getChatRoomRootUIApi() {
        return (ChatRoomRootUIApi) this.chatRoomRootUIApi$delegate.getValue(this, $$delegatedProperties[1]);
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public C572500MQr initialState() {
        return new C572500MQr(new ArrayList(), false);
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

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(ConsultTrayUI.class, "bottomRipsApi", "getBottomRipsApi()Lcom/ss/android/ugc/aweme/im/business/chat/feature/bottomarea/ChatBottomApi;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(ConsultTrayUI.class, "chatRoomRootUIApi", "getChatRoomRootUIApi()Lcom/ss/android/ugc/aweme/im/business/chat/root/ChatRoomRootUIApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        $$delegatedProperties = new KProperty[]{propertyReference1Impl, propertyReference1Impl2};
    }

    private final void listenChatBGChange() {
        LiveData<C558270LoE> chatBgChange;
        ChatRoomRootUIApi chatRoomRootUIApi = getChatRoomRootUIApi();
        if (chatRoomRootUIApi != null && (chatBgChange = chatRoomRootUIApi.getChatBgChange()) != null) {
            chatBgChange.observe((LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null), new C514890K1c(new ALambdaS897S0100000_13(this, 507)));
        }
    }

    public final void hideWithAnimation() {
        AnimatorSet animatorSet;
        AnimatorSet animatorSet2 = this.curAnimatorSet;
        if (animatorSet2 != null && animatorSet2.isRunning() && (animatorSet = this.curAnimatorSet) != null) {
            animatorSet.end();
        }
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(this.barHeight, 0);
        valueAnimatorOfInt.addUpdateListener(new AUListenerS198S0100000_13(this, 16));
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
        valueAnimatorOfFloat.addUpdateListener(new AUListenerS198S0100000_13(this, 15));
        AnimatorSet animatorSet3 = new AnimatorSet();
        animatorSet3.playTogether(valueAnimatorOfFloat);
        animatorSet3.playTogether(valueAnimatorOfInt);
        this.curAnimatorSet = animatorSet3;
        AnimatorSet duration = animatorSet3.setDuration(100L);
        if (duration != null) {
            TimonTransmit.android_animation_Animator_addListener(duration, new Animator.AnimatorListener() { // from class: X.0LnM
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
                    this.a.getMyView().setVisibility(8);
                }
            });
            duration.setInterpolator(new LinearInterpolator());
            duration.start();
        }
    }

    public final void showWithAnimation() {
        AnimatorSet animatorSet;
        AnimatorSet animatorSet2 = this.curAnimatorSet;
        if (animatorSet2 != null && animatorSet2.isRunning() && (animatorSet = this.curAnimatorSet) != null) {
            animatorSet.end();
        }
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(0, this.barHeight);
        valueAnimatorOfInt.addUpdateListener(new AUListenerS198S0100000_13(this, 18));
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.addUpdateListener(new AUListenerS198S0100000_13(this, 17));
        AnimatorSet animatorSet3 = new AnimatorSet();
        animatorSet3.playTogether(valueAnimatorOfFloat);
        animatorSet3.playTogether(valueAnimatorOfInt);
        this.curAnimatorSet = animatorSet3;
        AnimatorSet duration = animatorSet3.setDuration(100L);
        if (duration != null) {
            TimonTransmit.android_animation_Animator_addListener(duration, new Animator.AnimatorListener() { // from class: X.0LnL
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
                public final void onAnimationEnd(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    this.a.getMyView().setAlpha(1.0f);
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationStart(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    this.a.getMyView().setVisibility(0);
                    this.a.getMyView().setAlpha(0.0f);
                }
            });
            duration.setInterpolator(new LinearInterpolator());
            duration.start();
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

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public void onViewCreated(View myView) {
        Intrinsics.checkNotNullParameter(myView, "myView");
        super.onViewCreated(myView);
        if (ImInputDrawerExp.LIZ(Integer.valueOf(this.sessionInfo.getChatType()))) {
            listenChatBGChange();
        }
        RecyclerView recyclerView = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(myView, R.id.wq8);
        this.trayPhraseListView = recyclerView;
        if (recyclerView != null) {
            recyclerView.setLayoutManager(new LinearLayoutManager(myView.getContext(), 0, false));
            C08RS c08rs = new C08RS(this.itemListener);
            recyclerView.addItemDecoration(new RecyclerView.ItemDecoration() { // from class: X.0MNI
                public final int a = DuxUnitExtensionKt.dp2px(8);
                public final float b = DuxUnitExtensionKt.LIZ(4.0f);

                @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
                public final void getItemOffsets(Rect outRect, int i, RecyclerView parent) {
                    int itemCount;
                    float f;
                    Intrinsics.checkNotNullParameter(outRect, "outRect");
                    Intrinsics.checkNotNullParameter(parent, "parent");
                    RecyclerView.Adapter adapter = parent.getAdapter();
                    if (adapter != null) {
                        itemCount = adapter.getItemCount();
                    } else {
                        itemCount = 0;
                    }
                    float f2 = this.b;
                    if (i == 0) {
                        f = this.a + f2;
                    } else {
                        f = f2;
                    }
                    if (i == itemCount - 1) {
                        f2 += this.a;
                    }
                    int i2 = (int) f;
                    int i3 = this.a;
                    outRect.set(i2, i3, (int) f2, i3);
                }
            });
            SessionInfo sessionInfo = (SessionInfo) getInjectionAware().get(SessionInfo.class, null);
            Intrinsics.checkNotNullParameter(sessionInfo, "sessionInfo");
            c08rs.c = sessionInfo;
            this.imTrayPhraseAdapter = c08rs;
            recyclerView.setAdapter(c08rs);
        }
        getUiState().observe(getLifecycleOwner(), new C514890K1c(new ALambdaS897S0100000_13(this, 508)));
        ChatBottomApi bottomRipsApi = getBottomRipsApi();
        if (bottomRipsApi != null) {
            bottomRipsApi.setDividerVisibility(8);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ConsultTrayUI(InterfaceC1728110uxi ripsContext) {
        Drawable drawable;
        super(ripsContext, false, false, TaskPriority.Low, TaskPriority.Low, DisplayTiming.WithFirstFrame, false);
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
        this.BG_PRIMARY = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(((Context) getInjectionAware().get(Context.class, null)).getResources(), R.color.BGPrimary);
        if (ABIMExperienceOptPart1.LJIILJJIL()) {
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setColor(ABIMExperienceOptPart1.LIZIZ());
            drawable = gradientDrawable;
        } else {
            drawable = AppCompatResources.getDrawable((Context) getInjectionAware().get(Context.class, null), R.drawable.im_bg_layout_chat_foot_unselected);
        }
        this.DRAWABLE_ORIGIN_ROOT_BG = drawable;
        this.itemListener = new C08RP() { // from class: X.0MQs
            @Override // X.C08RP
            public final void LIZ(C2166608Ub phrase) {
                Intrinsics.checkNotNullParameter(phrase, "phrase");
                this.LIZ.getLogic().sendMsgWithMonitor(phrase);
            }
        };
        this.barHeight = UExKt.LIZIZ(46);
        this.sessionInfo = (SessionInfo) getInjectionAware().get(SessionInfo.class, null);
        this.bottomRipsApi$delegate = getInjectionAware().LJIIIZ(this, ChatBottomApi.class, null);
        this.chatRoomRootUIApi$delegate = getInjectionAware().LJIIIZ(this, ChatRoomRootUIApi.class, null);
    }
}
