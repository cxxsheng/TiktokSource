package com.ss.android.ugc.gamora.editor.v2.sticker.interact2.business.sticker.mention.edit;

import X.AbstractC2274651Dts;
import X.AbstractViewOnClickListenerC693200R0x;
import X.C0R1K;
import X.C0RKH;
import X.C680150QfK;
import X.C680170QfM;
import X.C693630R2o;
import X.C706770RhA;
import X.InterfaceC1385060m2P;
import X.InterfaceC738680SrX;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.GamoraAlsExtKt;
import com.bytedance.jedi.arch.Async;
import com.bytedance.jedi.arch.BaseJediView;
import com.bytedance.jedi.arch.IReceiver;
import com.bytedance.jedi.arch.IdentitySubscriber;
import com.bytedance.jedi.arch.JediView;
import com.bytedance.jedi.arch.JediViewModel;
import com.bytedance.jedi.arch.LifecycleOwnerHolder;
import com.bytedance.jedi.arch.Middleware;
import com.bytedance.jedi.arch.ReceiverHolder;
import com.bytedance.jedi.arch.State;
import com.bytedance.jedi.arch.SubscriptionConfig;
import com.bytedance.jedi.arch.Tuple1;
import com.bytedance.jedi.arch.Tuple2;
import com.bytedance.jedi.arch.Tuple3;
import com.bytedance.jedi.arch.Tuple4;
import com.bytedance.jedi.arch.Tuple5;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.scene.Scene;
import com.bytedance.scene.ktx.SceneExtensionsKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.editSticker.model.StickerMobParams;
import com.ss.android.ugc.aweme.lancet.OnPreDrawLancet;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.sticker.delegate.IEditPageEventsDelegate;
import com.ss.android.ugc.aweme.sticker.interact.animator.InteractStickerAnimatorHelper;
import com.ss.android.ugc.aweme.sticker.interact.animator.mention.AtFriendViewDelegate;
import com.ss.android.ugc.aweme.sticker.view.MeasureFrameLayout;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.ss.android.ugc.gamora.editor.v2.sticker.interact2.business.sticker.mention.edit.MentionStickerEditScene;
import com.ss.android.ugc.gamora.editor.v2.sticker.interact2.business.sticker.mention.edit.MentionStickerEditViewModel;
import com.ss.android.ugc.gamora.editor.v2.sticker.interact2.runtime.sticker.mention.ui.MentionStickerCoreView;
import com.ss.android.ugc.gamora.scene.KeyEventScene;
import io.reactivex.disposables.Disposable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.functions.Function6;
import kotlin.jvm.internal.AFLambdaS373S0000000_17;
import kotlin.jvm.internal.ALambdaS290S0300000_16;
import kotlin.jvm.internal.ALambdaS848S0100000_17;
import kotlin.jvm.internal.ALambdaS954S0100000_17;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import kotlin.reflect.KProperty;
import kotlin.reflect.KProperty1;

/* loaded from: classes10.dex */
public final class MentionStickerEditScene extends KeyEventScene implements BaseJediView {
    public static final /* synthetic */ KProperty<Object>[] p;
    public final ObjectContainer c;
    public final C680150QfK d;
    public final Lazy e;
    public final Lazy f;
    public final Lazy g;
    public StickerMobParams h;
    public int i;
    public final Lazy j;
    public final Lazy k;
    public final Lazy l;

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f13938m;
    public final Lazy n;
    public final Lazy o;

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.c;
    }

    @Override // com.bytedance.jedi.arch.IdentitySubscriber, com.bytedance.jedi.arch.LifecycleOwnerHolder
    public final LifecycleOwner getLifecycleOwner() {
        JediView.DefaultImpls.getLifecycleOwner(this);
        return this;
    }

    @Override // com.bytedance.jedi.arch.IdentitySubscriber, com.bytedance.jedi.arch.ISubscriber
    public final LifecycleOwnerHolder getLifecycleOwnerHolder() {
        JediView.DefaultImpls.getLifecycleOwnerHolder(this);
        return this;
    }

    @Override // com.bytedance.jedi.arch.ReceiverHolder
    public final IReceiver getReceiver() {
        JediView.DefaultImpls.getReceiver(this);
        return this;
    }

    @Override // com.bytedance.jedi.arch.IdentitySubscriber, com.bytedance.jedi.arch.ISubscriber
    public final ReceiverHolder<IdentitySubscriber> getReceiverHolder() {
        JediView.DefaultImpls.getReceiverHolder(this);
        return this;
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final boolean getUniqueOnlyGlobal() {
        return JediView.DefaultImpls.getUniqueOnlyGlobal(this);
    }

    public final InteractStickerAnimatorHelper LLJJIJIIJIL() {
        return (InteractStickerAnimatorHelper) this.o.getValue();
    }

    public final MentionStickerCoreView LLJJIJIL() {
        return (MentionStickerCoreView) this.l.getValue();
    }

    public final MentionStickerCoreView LLJJJ() {
        return (MentionStickerCoreView) this.f13938m.getValue();
    }

    public final MeasureFrameLayout LLJJJIL() {
        return (MeasureFrameLayout) this.j.getValue();
    }

    public final AtFriendViewDelegate LLJJL() {
        return (AtFriendViewDelegate) this.k.getValue();
    }

    public final InterfaceC738680SrX LLJLIL() {
        return (InterfaceC738680SrX) this.f.getValue();
    }

    public final MentionStickerEditViewModel LLJLLIL() {
        return (MentionStickerEditViewModel) this.e.getValue();
    }

    @Override // com.bytedance.jedi.arch.IdentitySubscriber, com.bytedance.jedi.arch.ReceiverHolder
    public final IdentitySubscriber getReceiver() {
        JediView.DefaultImpls.getReceiver(this);
        return this;
    }

    public final IEditPageEventsDelegate jy() {
        return (IEditPageEventsDelegate) this.d.getValue(this, p[0]);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(MentionStickerEditScene.class, "eventsDelegate", "getEventsDelegate()Lcom/ss/android/ugc/aweme/sticker/delegate/IEditPageEventsDelegate;", 0);
        Reflection.property1(propertyReference1Impl);
        p = new KProperty[]{propertyReference1Impl};
    }

    public final void LLJZIJLIL() {
        jy().LJIIJJI().tc(true, true, true);
        LLJLLL(4);
        LLJJJ().setVisibility(4);
        LLJJIJIL().setVisibility(4);
        MentionStickerEditViewModel mentionStickerEditViewModelLLJLLIL = LLJLLIL();
        mentionStickerEditViewModelLLJLLIL.getClass();
        mentionStickerEditViewModelLLJLLIL.setState(AFLambdaS373S0000000_17.get$arr$(339));
    }

    @Override // com.ss.android.ugc.gamora.scene.KeyEventScene
    public final boolean onBackPressed() {
        AbstractC2274651Dts abstractC2274651Dts;
        Scene parentScene = getParentScene();
        if ((parentScene instanceof AbstractC2274651Dts) && (abstractC2274651Dts = (AbstractC2274651Dts) parentScene) != null && abstractC2274651Dts.isShowing(this)) {
            ((View) this.n.getValue()).performClick();
            return true;
        }
        return false;
    }

    public final void LLJLLL(int i) {
        LLJJL().setVisibility(i);
        if (i == 0) {
            LLJJL().setAlpha(1.0f);
        }
    }

    @Override // com.ss.android.ugc.gamora.scene.KeyEventScene, com.bytedance.scene.Scene
    public final void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        ViewGroup.LayoutParams layoutParams = ((View) this.n.getValue()).getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        marginLayoutParams.topMargin = C706770RhA.LJIILIIL(SceneExtensionsKt.LJ(this));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams((View) this.n.getValue(), marginLayoutParams);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnPreDrawListener(LLJJJIL().getViewTreeObserver(), new ViewTreeObserver.OnPreDrawListener() { // from class: X.0Sx7
            @Override // android.view.ViewTreeObserver.OnPreDrawListener
            public final boolean onPreDraw() {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnPreDrawListener(this.a.LLJJJIL().getViewTreeObserver(), this);
                int[] iArr = new int[2];
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(this.a.LLJJJIL(), iArr);
                this.a.LLJJIJIIJIL().LJIIIIZZ(this.a.LLJJJIL().getWidth(), this.a.LLJJJIL().getHeight(), iArr[0], iArr[1]);
                final MentionStickerEditScene mentionStickerEditScene = this.a;
                SceneExtensionsKt.LIZJ(mentionStickerEditScene, new Runnable() { // from class: X.0Sx9
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        MentionStickerEditScene mentionStickerEditScene2 = mentionStickerEditScene;
                        mentionStickerEditScene2.selectNonNullSubscribe(mentionStickerEditScene2.LLJLLIL(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.gamora.editor.v2.sticker.interact2.business.sticker.mention.edit.MentionStickerEditScene$initObservers$1
                            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
                            public Object get(Object obj) {
                                return ((MentionStickerEditState) obj).getEnterEditPanel();
                            }
                        }, new SubscriptionConfig(), new ALambdaS954S0100000_17(mentionStickerEditScene2, 158));
                    }
                });
                OnPreDrawLancet.cancelCount = 0;
                return true;
            }
        });
        AbstractViewOnClickListenerC693200R0x abstractViewOnClickListenerC693200R0x = new AbstractViewOnClickListenerC693200R0x() { // from class: X.0SxA
            @Override // X.AbstractViewOnClickListenerC693200R0x
            public final void LIZ(View view) {
                C1365670lX8.LIZ(this.d.requireSceneContext(), this.d.LLJJJ().getEditText());
            }
        };
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(LLJJJIL(), abstractViewOnClickListenerC693200R0x);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener((View) this.n.getValue(), abstractViewOnClickListenerC693200R0x);
        LLJJL().setAtFriendViewCallback(new InterfaceC1385060m2P() { // from class: X.0Sx8
            @Override // X.InterfaceC1385060m2P
            public final void LJJJJ(User user) {
                String nickname;
                this.a.LLJLLIL().b.setValue(user);
                if (user != null) {
                    nickname = user.getNickname();
                } else {
                    nickname = null;
                }
                this.a.LLJJIJIL().LIZJ(nickname);
                this.a.LLJJJ().LIZJ(nickname);
                C1365670lX8.LIZ(this.a.requireSceneContext(), this.a.LLJJJ().getEditText());
            }
        });
        LLJJJ().getEditText().addTextChangedListener(new TextWatcher() { // from class: X.0Sx5
            @Override // android.text.TextWatcher
            public final void beforeTextChanged(CharSequence s, int i, int i2, int i3) {
                Intrinsics.checkNotNullParameter(s, "s");
            }

            @Override // android.text.TextWatcher
            public final void onTextChanged(CharSequence s, int i, int i2, int i3) {
                Intrinsics.checkNotNullParameter(s, "s");
            }

            @Override // android.text.TextWatcher
            public final void afterTextChanged(Editable s) {
                String nickname;
                Intrinsics.checkNotNullParameter(s, "s");
                String string = s.toString();
                this.a.LLJJJ().LIZ(true);
                User value = this.a.LLJLLIL().b.getValue();
                if (value != null) {
                    nickname = value.getNickname();
                } else {
                    nickname = null;
                }
                if (Intrinsics.areEqual(string, nickname)) {
                    return;
                }
                this.a.LLJJIJIL().LIZJ(string);
                MentionStickerEditViewModel mentionStickerEditViewModelLLJLLIL = this.a.LLJLLIL();
                User user = new User();
                user.setNickname(string);
                mentionStickerEditViewModelLLJLLIL.b.setValue(user);
                this.a.LLJJL().LIZLLL(this.a.LLJLLIL().b.getValue(), string);
            }
        });
        LLJJJIL().LIZ(new C0RKH() { // from class: X.0Sx3
            @Override // X.C0RKH
            public final void LIZ(int i, boolean z) {
                boolean z2;
                if (z && i > 0) {
                    MentionStickerEditScene mentionStickerEditScene = this.LIZ;
                    mentionStickerEditScene.i = i;
                    InteractStickerAnimatorHelper interactStickerAnimatorHelperLLJJIJIIJIL = mentionStickerEditScene.LLJJIJIIJIL();
                    AtFriendViewDelegate atFriendViewDelegateLLJJL = this.LIZ.LLJJL();
                    int i2 = this.LIZ.i;
                    interactStickerAnimatorHelperLLJJIJIIJIL.getClass();
                    InteractStickerAnimatorHelper.LIZ(i2, atFriendViewDelegateLLJJL);
                    InteractStickerAnimatorHelper interactStickerAnimatorHelperLLJJIJIIJIL2 = this.LIZ.LLJJIJIIJIL();
                    MentionStickerCoreView mentionStickerCoreViewLLJJJ = this.LIZ.LLJJJ();
                    MeasureFrameLayout measureFrameLayoutLLJJJIL = this.LIZ.LLJJJIL();
                    int i3 = this.LIZ.i;
                    interactStickerAnimatorHelperLLJJIJIIJIL2.getClass();
                    InteractStickerAnimatorHelper.LJIIIZ(i3, mentionStickerCoreViewLLJJJ, measureFrameLayoutLLJJJIL);
                    final MentionStickerEditScene mentionStickerEditScene2 = this.LIZ;
                    InteractStickerAnimatorHelper interactStickerAnimatorHelperLLJJIJIIJIL3 = mentionStickerEditScene2.LLJJIJIIJIL();
                    MeasureFrameLayout measureFrameLayoutLLJJJIL2 = mentionStickerEditScene2.LLJJJIL();
                    MentionStickerCoreView mentionStickerCoreViewLLJJJ2 = mentionStickerEditScene2.LLJJJ();
                    MentionStickerCoreView mentionStickerCoreViewLLJJIJIL = mentionStickerEditScene2.LLJJIJIL();
                    if (mentionStickerEditScene2.LLJLLIL().a.getValue() == null) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    InteractStickerAnimatorHelper.LJFF(interactStickerAnimatorHelperLLJJIJIIJIL3, measureFrameLayoutLLJJJIL2, mentionStickerCoreViewLLJJJ2, mentionStickerCoreViewLLJJIJIL, z2, mentionStickerEditScene2.i, new AnimatorListenerAdapter() { // from class: X.0Sx4
                        public DelegateAnimatorListener _d_p;

                        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                        public final void onAnimationEnd(Animator animation) {
                            Intrinsics.checkNotNullParameter(animation, "animation");
                            C737430SpW.LIZ("MentionStickerEditScene doEnterAnimator onAnimationEnd");
                            mentionStickerEditScene2.LLJJJIL().setEnabled(true);
                            mentionStickerEditScene2.LLJLLL(0);
                            mentionStickerEditScene2.LLJJIJIL().setVisibility(4);
                            mentionStickerEditScene2.LLJJJ().setVisibility(0);
                            mentionStickerEditScene2.LLJJL().LIZLLL(mentionStickerEditScene2.LLJLLIL().b.getValue(), mentionStickerEditScene2.LLJJJ().getContent());
                        }

                        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                        public final void onAnimationStart(Animator animation) {
                            Intrinsics.checkNotNullParameter(animation, "animation");
                            C737430SpW.LIZ("MentionStickerEditScene doEnterAnimator onAnimationStart");
                            mentionStickerEditScene2.LLJJJIL().setEnabled(false);
                            mentionStickerEditScene2.LLJJIJIL().setVisibility(0);
                            mentionStickerEditScene2.LLJJJ().setVisibility(4);
                            mentionStickerEditScene2.LLJLIL().Tw(mentionStickerEditScene2.LLJLLIL().a.getValue(), false);
                            mentionStickerEditScene2.LLJLIL().fU0(mentionStickerEditScene2.LLJLLIL().a.getValue(), false);
                        }
                    }, 64);
                    return;
                }
                final MentionStickerEditScene mentionStickerEditScene3 = this.LIZ;
                mentionStickerEditScene3.LLJJJIL().setKeyboardCallbackEnabled(false);
                if (mentionStickerEditScene3.LLJJJ().getContent().length() == 0) {
                    mentionStickerEditScene3.LLJZIJLIL();
                    MentionStickerEditViewModel mentionStickerEditViewModelLLJLLIL = mentionStickerEditScene3.LLJLLIL();
                    mentionStickerEditViewModelLLJLLIL.getClass();
                    mentionStickerEditViewModelLLJLLIL.setState(AFLambdaS373S0000000_17.get$arr$(339));
                    mentionStickerEditScene3.LLJLIL().ms0(mentionStickerEditScene3.LLJLLIL().a.getValue());
                    return;
                }
                InteractStickerAnimatorHelper interactStickerAnimatorHelperLLJJIJIIJIL4 = mentionStickerEditScene3.LLJJIJIIJIL();
                AtFriendViewDelegate atFriendViewDelegateLLJJL2 = mentionStickerEditScene3.LLJJL();
                interactStickerAnimatorHelperLLJJIJIIJIL4.getClass();
                InteractStickerAnimatorHelper.LJI(mentionStickerEditScene3.LLJJIJIIJIL(), mentionStickerEditScene3.LLJJJIL(), mentionStickerEditScene3.LLJJJ(), mentionStickerEditScene3.LLJJIJIL(), mentionStickerEditScene3.i, InteractStickerAnimatorHelper.LIZIZ(atFriendViewDelegateLLJJL2, 200L, 1.0f, 0.0f), new AnimatorListenerAdapter() { // from class: X.0Sx6
                    public DelegateAnimatorListener _d_p;

                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public final void onAnimationEnd(Animator animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                        C737430SpW.LIZ("MentionStickerEditScene doExitAnimator onAnimationEnd");
                        mentionStickerEditScene3.LLJJJIL().setEnabled(true);
                        MentionStickerEditScene mentionStickerEditScene4 = mentionStickerEditScene3;
                        SceneExtensionsKt.LIZJ(mentionStickerEditScene4, new Runnable(this) { // from class: X.0Sx2
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                this.a.LLJZIJLIL();
                                MentionStickerEditViewModel mentionStickerEditViewModelLLJLLIL2 = this.a.LLJLLIL();
                                mentionStickerEditViewModelLLJLLIL2.getClass();
                                mentionStickerEditViewModelLLJLLIL2.setState(AFLambdaS373S0000000_17.get$arr$(339));
                                this.a.LLJLIL().fU0(this.a.LLJLLIL().a.getValue(), true);
                                User value = this.a.LLJLLIL().b.getValue();
                                if (value != null) {
                                    MentionStickerEditScene mentionStickerEditScene5 = this.a;
                                    C737040Sot value2 = mentionStickerEditScene5.LLJLLIL().a.getValue();
                                    if (value2 != null) {
                                        value2.N.LJ.getCoreView().setX(C734770SlE.LIZJ(mentionStickerEditScene5.LLJJIJIL().getX(), mentionStickerEditScene5.LLJJJIL()));
                                        mentionStickerEditScene5.LLJLIL().q60(value2, C738640SrT.LIZJ(value));
                                    } else {
                                        mentionStickerEditScene5.LLJLIL().mL(SceneExtensionsKt.LJ(mentionStickerEditScene5), C738640SrT.LIZJ(value), mentionStickerEditScene5.h, null, AFLambdaS373S0000000_17.get$arr$(336)).N.LJ.getCoreView().setX(C734770SlE.LIZJ(mentionStickerEditScene5.LLJJIJIL().getX(), mentionStickerEditScene5.LLJJJIL()));
                                    }
                                }
                                this.a.LLJLIL().Tw(this.a.LLJLLIL().a.getValue(), true);
                            }
                        });
                    }

                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public final void onAnimationStart(Animator animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                        C737430SpW.LIZ("MentionStickerEditScene doExitAnimator onAnimationStart");
                        mentionStickerEditScene3.LLJJJIL().setEnabled(false);
                        mentionStickerEditScene3.LLJJIJIL().setVisibility(0);
                        mentionStickerEditScene3.LLJJJ().setVisibility(4);
                    }
                }, 192);
            }
        });
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MentionStickerEditScene(ObjectContainer diContainer) {
        super(diContainer);
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.c = diContainer;
        this.d = C680170QfM.LIZ(diContainer, IEditPageEventsDelegate.class);
        KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(MentionStickerEditViewModel.class);
        this.e = LazyKt__LazyJVMKt.lazy(new ALambdaS290S0300000_16(this, orCreateKotlinClass, orCreateKotlinClass, 48));
        this.f = GamoraAlsExtKt.LIZ(this, InterfaceC738680SrX.class);
        this.g = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 1234));
        this.j = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 1233));
        this.k = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 1235));
        this.l = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 1230));
        this.f13938m = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 1232));
        this.n = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 1231));
        this.o = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 1229));
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <VM1 extends JediViewModel<S1>, S1 extends State, R> R withState(VM1 vm1, Function1<? super S1, ? extends R> function1) {
        return (R) BaseJediView.DefaultImpls.LJIJ(this, vm1, function1);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <M1 extends Middleware<S1, PROP1>, PROP1 extends State, S1 extends State, R> R withSubstate(Middleware<S1, PROP1> middleware, Function1<? super PROP1, ? extends R> function1) {
        return (R) BaseJediView.DefaultImpls.LJJ(this, middleware, function1);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <S extends State> Disposable subscribe(JediViewModel<S> jediViewModel, SubscriptionConfig<S> subscriptionConfig, Function2<? super IdentitySubscriber, ? super S, Unit> function2) {
        return BaseJediView.DefaultImpls.LJIIIZ(this, jediViewModel, subscriptionConfig, function2);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <VM1 extends JediViewModel<S1>, S1 extends State, VM2 extends JediViewModel<S2>, S2 extends State, R> R withState(VM1 vm1, VM2 vm2, Function2<? super S1, ? super S2, ? extends R> function2) {
        return (R) BaseJediView.DefaultImpls.LJIIZILJ(this, vm1, vm2, function2);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <M1 extends Middleware<S1, PROP1>, PROP1 extends State, S1 extends State, M2 extends Middleware<S2, PROP2>, PROP2 extends State, S2 extends State, R> R withSubstate(Middleware<S1, PROP1> middleware, Middleware<S2, PROP2> middleware2, Function2<? super PROP1, ? super PROP2, ? extends R> function2) {
        return (R) BaseJediView.DefaultImpls.LJIL(this, middleware, middleware2, function2);
    }

    @Override // com.bytedance.scene.Scene
    public final View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Intrinsics.checkNotNullParameter(container, "container");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d0fd2, container, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    @Override // com.bytedance.jedi.arch.BaseJediView
    public final <S extends State, A> void selectNonNullSubscribe(JediViewModel<S> jediViewModel, KProperty1<S, ? extends A> kProperty1, SubscriptionConfig<Tuple1<A>> subscriptionConfig, Function2<? super BaseJediView, ? super A, Unit> function2) {
        BaseJediView.DefaultImpls.LIZJ(this, jediViewModel, kProperty1, subscriptionConfig, function2);
    }

    @Override // com.bytedance.jedi.arch.BaseJediView
    public final <S extends State, A> void subscribeEvent(JediViewModel<S> jediViewModel, KProperty1<S, ? extends C693630R2o<? extends A>> kProperty1, SubscriptionConfig<Tuple1<C693630R2o<A>>> subscriptionConfig, Function2<? super BaseJediView, ? super A, Unit> function2) {
        BaseJediView.DefaultImpls.LJIIJ(this, jediViewModel, kProperty1, subscriptionConfig, function2);
    }

    @Override // com.bytedance.jedi.arch.BaseJediView
    public final <S extends State, A> void subscribeMultiEvent(JediViewModel<S> jediViewModel, KProperty1<S, ? extends C0R1K<? extends A>> kProperty1, SubscriptionConfig<Tuple1<C0R1K<A>>> subscriptionConfig, Function2<? super BaseJediView, ? super A, Unit> function2) {
        BaseJediView.DefaultImpls.LJIIL(this, jediViewModel, kProperty1, subscriptionConfig, function2);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <S extends State, A> Disposable selectSubscribe(JediViewModel<S> jediViewModel, KProperty1<S, ? extends A> kProperty1, SubscriptionConfig<Tuple1<A>> subscriptionConfig, Function2<? super IdentitySubscriber, ? super A, Unit> function2) {
        return BaseJediView.DefaultImpls.LJ(this, jediViewModel, kProperty1, subscriptionConfig, function2);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <VM1 extends JediViewModel<S1>, S1 extends State, VM2 extends JediViewModel<S2>, S2 extends State, VM3 extends JediViewModel<S3>, S3 extends State, R> R withState(VM1 vm1, VM2 vm2, VM3 vm3, Function3<? super S1, ? super S2, ? super S3, ? extends R> function3) {
        return (R) BaseJediView.DefaultImpls.LJIILLIIL(this, vm1, vm2, vm3, function3);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <M1 extends Middleware<S1, PROP1>, PROP1 extends State, S1 extends State, M2 extends Middleware<S2, PROP2>, PROP2 extends State, S2 extends State, M3 extends Middleware<S3, PROP3>, PROP3 extends State, S3 extends State, R> R withSubstate(Middleware<S1, PROP1> middleware, Middleware<S2, PROP2> middleware2, Middleware<S3, PROP3> middleware3, Function3<? super PROP1, ? super PROP2, ? super PROP3, ? extends R> function3) {
        return (R) BaseJediView.DefaultImpls.LJIJJLI(this, middleware, middleware2, middleware3, function3);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <S extends State, A, B> Disposable selectSubscribe(JediViewModel<S> jediViewModel, KProperty1<S, ? extends A> kProperty1, KProperty1<S, ? extends B> kProperty12, SubscriptionConfig<Tuple2<A, B>> subscriptionConfig, Function3<? super IdentitySubscriber, ? super A, ? super B, Unit> function3) {
        return BaseJediView.DefaultImpls.LJFF(this, jediViewModel, kProperty1, kProperty12, subscriptionConfig, function3);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <VM1 extends JediViewModel<S1>, S1 extends State, VM2 extends JediViewModel<S2>, S2 extends State, VM3 extends JediViewModel<S3>, S3 extends State, VM4 extends JediViewModel<S4>, S4 extends State, R> R withState(VM1 vm1, VM2 vm2, VM3 vm3, VM4 vm4, Function4<? super S1, ? super S2, ? super S3, ? super S4, ? extends R> function4) {
        return (R) BaseJediView.DefaultImpls.LJIILL(this, vm1, vm2, vm3, vm4, function4);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <M1 extends Middleware<S1, PROP1>, PROP1 extends State, S1 extends State, M2 extends Middleware<S2, PROP2>, PROP2 extends State, S2 extends State, M3 extends Middleware<S3, PROP3>, PROP3 extends State, S3 extends State, M4 extends Middleware<S4, PROP4>, PROP4 extends State, S4 extends State, R> R withSubstate(Middleware<S1, PROP1> middleware, Middleware<S2, PROP2> middleware2, Middleware<S3, PROP3> middleware3, Middleware<S4, PROP4> middleware4, Function4<? super PROP1, ? super PROP2, ? super PROP3, ? super PROP4, ? extends R> function4) {
        return (R) BaseJediView.DefaultImpls.LJIJJ(this, middleware, middleware2, middleware3, middleware4, function4);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <S extends State, T> Disposable asyncSubscribe(JediViewModel<S> jediViewModel, KProperty1<S, ? extends Async<? extends T>> kProperty1, SubscriptionConfig<Tuple1<Async<T>>> subscriptionConfig, Function2<? super IdentitySubscriber, ? super Throwable, Unit> function2, Function1<? super IdentitySubscriber, Unit> function1, Function2<? super IdentitySubscriber, ? super T, Unit> function22) {
        return BaseJediView.DefaultImpls.LIZ(this, jediViewModel, kProperty1, subscriptionConfig, function2, function1, function22);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <S extends State, A, B, C> Disposable selectSubscribe(JediViewModel<S> jediViewModel, KProperty1<S, ? extends A> kProperty1, KProperty1<S, ? extends B> kProperty12, KProperty1<S, ? extends C> kProperty13, SubscriptionConfig<Tuple3<A, B, C>> subscriptionConfig, Function4<? super IdentitySubscriber, ? super A, ? super B, ? super C, Unit> function4) {
        return BaseJediView.DefaultImpls.LJI(this, jediViewModel, kProperty1, kProperty12, kProperty13, subscriptionConfig, function4);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <VM1 extends JediViewModel<S1>, S1 extends State, VM2 extends JediViewModel<S2>, S2 extends State, VM3 extends JediViewModel<S3>, S3 extends State, VM4 extends JediViewModel<S4>, S4 extends State, VM5 extends JediViewModel<S5>, S5 extends State, R> R withState(VM1 vm1, VM2 vm2, VM3 vm3, VM4 vm4, VM5 vm5, Function5<? super S1, ? super S2, ? super S3, ? super S4, ? super S5, ? extends R> function5) {
        return (R) BaseJediView.DefaultImpls.LJIILJJIL(this, vm1, vm2, vm3, vm4, vm5, function5);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <M1 extends Middleware<S1, PROP1>, PROP1 extends State, S1 extends State, M2 extends Middleware<S2, PROP2>, PROP2 extends State, S2 extends State, M3 extends Middleware<S3, PROP3>, PROP3 extends State, S3 extends State, M4 extends Middleware<S4, PROP4>, PROP4 extends State, S4 extends State, M5 extends Middleware<S5, PROP5>, PROP5 extends State, S5 extends State, R> R withSubstate(Middleware<S1, PROP1> middleware, Middleware<S2, PROP2> middleware2, Middleware<S3, PROP3> middleware3, Middleware<S4, PROP4> middleware4, Middleware<S5, PROP5> middleware5, Function5<? super PROP1, ? super PROP2, ? super PROP3, ? super PROP4, ? super PROP5, ? extends R> function5) {
        return (R) BaseJediView.DefaultImpls.LJIJI(this, middleware, middleware2, middleware3, middleware4, middleware5, function5);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <S extends State, A, B, C, D> Disposable selectSubscribe(JediViewModel<S> jediViewModel, KProperty1<S, ? extends A> kProperty1, KProperty1<S, ? extends B> kProperty12, KProperty1<S, ? extends C> kProperty13, KProperty1<S, ? extends D> kProperty14, SubscriptionConfig<Tuple4<A, B, C, D>> subscriptionConfig, Function5<? super IdentitySubscriber, ? super A, ? super B, ? super C, ? super D, Unit> function5) {
        return BaseJediView.DefaultImpls.LJII(this, jediViewModel, kProperty1, kProperty12, kProperty13, kProperty14, subscriptionConfig, function5);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <S extends State, A, B, C, D, E> Disposable selectSubscribe(JediViewModel<S> jediViewModel, KProperty1<S, ? extends A> kProperty1, KProperty1<S, ? extends B> kProperty12, KProperty1<S, ? extends C> kProperty13, KProperty1<S, ? extends D> kProperty14, KProperty1<S, ? extends E> kProperty15, SubscriptionConfig<Tuple5<A, B, C, D, E>> subscriptionConfig, Function6<? super IdentitySubscriber, ? super A, ? super B, ? super C, ? super D, ? super E, Unit> function6) {
        return BaseJediView.DefaultImpls.LJIIIIZZ(this, jediViewModel, kProperty1, kProperty12, kProperty13, kProperty14, kProperty15, subscriptionConfig, function6);
    }
}
