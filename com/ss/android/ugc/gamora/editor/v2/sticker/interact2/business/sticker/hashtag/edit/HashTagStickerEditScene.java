package com.ss.android.ugc.gamora.editor.v2.sticker.interact2.business.sticker.hashtag.edit;

import X.AbstractC2274651Dts;
import X.AbstractViewOnClickListenerC693200R0x;
import X.C0R1K;
import X.C0RKH;
import X.C0U3E;
import X.C0U4F;
import X.C680150QfK;
import X.C680170QfM;
import X.C693630R2o;
import X.C706770RhA;
import X.InterfaceC738150Sqg;
import X.InterfaceC742220SxF;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import androidx.fragment.app.FragmentActivity;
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
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.editSticker.model.StickerMobParams;
import com.ss.android.ugc.aweme.lancet.OnPreDrawLancet;
import com.ss.android.ugc.aweme.shortvideo.AVChallenge;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.sticker.data.HashtagStruct;
import com.ss.android.ugc.aweme.sticker.delegate.IEditPageEventsDelegate;
import com.ss.android.ugc.aweme.sticker.interact.animator.InteractStickerAnimatorHelper;
import com.ss.android.ugc.aweme.sticker.interact.animator.hashtag.HashTagStickerListView;
import com.ss.android.ugc.aweme.sticker.view.MeasureFrameLayout;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.ss.android.ugc.gamora.editor.v2.sticker.interact2.business.sticker.hashtag.edit.HashTagStickerEditScene;
import com.ss.android.ugc.gamora.editor.v2.sticker.interact2.business.sticker.hashtag.edit.HashTagStickerEditViewModel;
import com.ss.android.ugc.gamora.editor.v2.sticker.interact2.runtime.sticker.hashtag.HashTagSticker;
import com.ss.android.ugc.gamora.editor.v2.sticker.interact2.runtime.sticker.hashtag.model.HashTagStickerBizModel;
import com.ss.android.ugc.gamora.editor.v2.sticker.interact2.runtime.sticker.hashtag.ui.HashTagStickerCoreView;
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
import kotlin.jvm.internal.ALambdaS68S0201000_17;
import kotlin.jvm.internal.ALambdaS848S0100000_17;
import kotlin.jvm.internal.ALambdaS954S0100000_17;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import kotlin.reflect.KProperty;
import kotlin.reflect.KProperty1;

/* loaded from: classes10.dex */
public final class HashTagStickerEditScene extends KeyEventScene implements BaseJediView {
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
    public final Lazy f13932m;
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

    public final InteractStickerAnimatorHelper LLJJJ() {
        return (InteractStickerAnimatorHelper) this.o.getValue();
    }

    public final HashTagStickerCoreView LLJJJIL() {
        return (HashTagStickerCoreView) this.l.getValue();
    }

    public final HashTagStickerCoreView LLJJL() {
        return (HashTagStickerCoreView) this.f13932m.getValue();
    }

    public final MeasureFrameLayout LLJLIL() {
        return (MeasureFrameLayout) this.j.getValue();
    }

    public final HashTagStickerListView LLJLLIL() {
        return (HashTagStickerListView) this.k.getValue();
    }

    public final InterfaceC738150Sqg LLJLLL() {
        return (InterfaceC738150Sqg) this.g.getValue();
    }

    public final HashTagStickerEditViewModel LLJZIJLIL() {
        return (HashTagStickerEditViewModel) this.e.getValue();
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
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(HashTagStickerEditScene.class, "eventsDelegate", "getEventsDelegate()Lcom/ss/android/ugc/aweme/sticker/delegate/IEditPageEventsDelegate;", 0);
        Reflection.property1(propertyReference1Impl);
        p = new KProperty[]{propertyReference1Impl};
    }

    public final void LLLFF() {
        jy().LJIIJJI().tc(true, true, true);
        LLL(4);
        LLJJL().setVisibility(4);
        LLJJJIL().setVisibility(4);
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

    public final void LLL(int i) {
        LLJLLIL().setVisibility(i);
        if (i == 0) {
            LLJLLIL().setAlpha(1.0f);
        }
    }

    public final void LLJJIJIIJIL(EventMapBuilder eventMapBuilder) {
        eventMapBuilder.appendParam("content_source", jy().LIZLLL().getMobData().getContentType());
        eventMapBuilder.appendParam("content_type", jy().LIZLLL().getMobData().getContentSource());
        eventMapBuilder.appendParam("enter_from", jy().LIZLLL().getMobData().getEnterFrom());
        eventMapBuilder.appendParam("shoot_way", jy().LIZLLL().getShortVideoContext().getEditReportModel().getShootWay());
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HashTagStickerEditScene(ObjectContainer diContainer) {
        super(diContainer);
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.c = diContainer;
        this.d = C680170QfM.LIZ(diContainer, IEditPageEventsDelegate.class);
        KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(HashTagStickerEditViewModel.class);
        this.e = LazyKt__LazyJVMKt.lazy(new ALambdaS290S0300000_16(this, orCreateKotlinClass, orCreateKotlinClass, 47));
        this.f = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 1203));
        this.g = GamoraAlsExtKt.LIZ(this, InterfaceC738150Sqg.class);
        this.j = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 1202));
        this.k = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 1205));
        this.l = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 1199));
        this.f13932m = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 1201));
        this.n = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 1200));
        this.o = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 1198));
    }

    @Override // com.ss.android.ugc.gamora.scene.KeyEventScene, com.bytedance.scene.Scene
    public final void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        ViewGroup.LayoutParams layoutParams = ((View) this.n.getValue()).getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        marginLayoutParams.topMargin = C706770RhA.LJIILIIL(SceneExtensionsKt.LJ(this));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams((View) this.n.getValue(), marginLayoutParams);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnPreDrawListener(LLJLIL().getViewTreeObserver(), new ViewTreeObserver.OnPreDrawListener() { // from class: X.0Sww
            @Override // android.view.ViewTreeObserver.OnPreDrawListener
            public final boolean onPreDraw() {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnPreDrawListener(this.a.LLJLIL().getViewTreeObserver(), this);
                int[] iArr = new int[2];
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(this.a.LLJLIL(), iArr);
                this.a.LLJJJ().LJIIIIZZ(this.a.LLJLIL().getWidth(), this.a.LLJLIL().getHeight(), iArr[0], iArr[1]);
                final HashTagStickerEditScene hashTagStickerEditScene = this.a;
                SceneExtensionsKt.LIZJ(hashTagStickerEditScene, new Runnable() { // from class: X.0Swx
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        HashTagStickerEditScene hashTagStickerEditScene2 = hashTagStickerEditScene;
                        hashTagStickerEditScene2.selectNonNullSubscribe(hashTagStickerEditScene2.LLJZIJLIL(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.gamora.editor.v2.sticker.interact2.business.sticker.hashtag.edit.HashTagStickerEditScene$initObservers$1
                            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
                            public Object get(Object obj) {
                                return ((HashTagStickerEditState) obj).getEnterEditPanel();
                            }
                        }, new SubscriptionConfig(), new ALambdaS954S0100000_17(hashTagStickerEditScene2, 157));
                    }
                });
                OnPreDrawLancet.cancelCount = 0;
                return true;
            }
        });
        AbstractViewOnClickListenerC693200R0x abstractViewOnClickListenerC693200R0x = new AbstractViewOnClickListenerC693200R0x() { // from class: X.0Swy
            @Override // X.AbstractViewOnClickListenerC693200R0x
            public final void LIZ(View view) {
                C1365670lX8.LIZ(this.d.requireSceneContext(), this.d.LLJJL().getEditText());
            }
        };
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(LLJLIL(), abstractViewOnClickListenerC693200R0x);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener((View) this.n.getValue(), abstractViewOnClickListenerC693200R0x);
        LLJLLIL().setCommonMobParams(new ALambdaS848S0100000_17(this, 1206));
        LLJLLIL().setOnHashTagItemClickListener(new C0U3E<C0U4F>() { // from class: X.0Swt
            @Override // X.C0U3E
            public final void LJJII(View view, int i, C0U4F c0u4f) {
                String str;
                C739080SsB c739080SsB;
                HashTagStickerBizModel hashTagStickerBizModel;
                AVChallenge aVChallenge;
                if (c0u4f != null && (aVChallenge = c0u4f.LIZ) != null) {
                    str = aVChallenge.challengeName;
                } else {
                    str = null;
                }
                HashtagStruct hashtagStructLIZIZ = C739010Ss4.LIZIZ(c0u4f);
                HashTagStickerEditViewModel hashTagStickerEditViewModelLLJZIJLIL = this.a.LLJZIJLIL();
                HashtagStruct content = C739010Ss4.LIZIZ(c0u4f);
                hashTagStickerEditViewModelLLJZIJLIL.getClass();
                Intrinsics.checkNotNullParameter(content, "content");
                HashTagSticker value = hashTagStickerEditViewModelLLJZIJLIL.a.getValue();
                if (value != null && (c739080SsB = value.M) != null && (hashTagStickerBizModel = c739080SsB.LIZIZ) != null) {
                    hashTagStickerBizModel.setContent(content);
                }
                this.a.LLJJJIL().LIZJ(str);
                this.a.LLJJL().LIZJ(str);
                this.a.LLJZIJLIL().b.setValue(hashtagStructLIZIZ);
                HashTagStickerEditScene hashTagStickerEditScene = this.a;
                hashTagStickerEditScene.getClass();
                if (c0u4f != null) {
                    CreativeMonitorExperiment.LJII("add_tag", new ALambdaS68S0201000_17(hashTagStickerEditScene, c0u4f, i, 13));
                }
                C1365670lX8.LIZ(this.a.requireSceneContext(), this.a.LLJJL().getEditText());
            }
        });
        LLJLLIL().setOnHashTagItemShowClickListener(new InterfaceC742220SxF<C0U4F>() { // from class: X.0Swz
            @Override // X.InterfaceC742220SxF
            public final void LIZ(int i, C0U4F c0u4f) {
                HashTagStickerEditScene hashTagStickerEditScene = this.LIZ;
                hashTagStickerEditScene.getClass();
                if (c0u4f != null) {
                    CreativeMonitorExperiment.LJII("show_tag_words", new ALambdaS68S0201000_17(hashTagStickerEditScene, c0u4f, i, 14));
                }
            }
        });
        LLJJL().getEditText().addTextChangedListener(new TextWatcher() { // from class: X.0Swv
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
                String hashtagName;
                String str;
                C739080SsB c739080SsB;
                HashTagStickerBizModel hashTagStickerBizModel;
                C739080SsB c739080SsB2;
                HashTagStickerBizModel hashTagStickerBizModel2;
                HashtagStruct content;
                Intrinsics.checkNotNullParameter(s, "s");
                String string = s.toString();
                this.a.LLJJL().LIZ(true);
                HashTagSticker value = this.a.LLJZIJLIL().a.getValue();
                if (value != null && (c739080SsB2 = value.M) != null && (hashTagStickerBizModel2 = c739080SsB2.LIZIZ) != null && (content = hashTagStickerBizModel2.getContent()) != null) {
                    hashtagName = content.getHashtagName();
                } else {
                    hashtagName = null;
                }
                if (Intrinsics.areEqual(string, hashtagName)) {
                    return;
                }
                HashTagStickerEditViewModel hashTagStickerEditViewModelLLJZIJLIL = this.a.LLJZIJLIL();
                HashtagStruct hashtagStruct = new HashtagStruct();
                if (string == null) {
                    str = "";
                } else {
                    str = string;
                }
                hashtagStruct.setHashtagName(str);
                hashTagStickerEditViewModelLLJZIJLIL.getClass();
                HashTagSticker value2 = hashTagStickerEditViewModelLLJZIJLIL.a.getValue();
                if (value2 != null && (c739080SsB = value2.M) != null && (hashTagStickerBizModel = c739080SsB.LIZIZ) != null) {
                    hashTagStickerBizModel.setContent(hashtagStruct);
                }
                this.a.LLJJJIL().LIZJ(string);
                this.a.LLJJL().LIZJ(string);
                this.a.LLJLLIL().LIZLLL(string);
            }
        });
        LLJLIL().LIZ(new C0RKH() { // from class: X.0Sws
            @Override // X.C0RKH
            public final void LIZ(int i, boolean z) {
                boolean z2;
                if (z && i > 0) {
                    HashTagStickerEditScene hashTagStickerEditScene = this.LIZ;
                    hashTagStickerEditScene.i = i;
                    InteractStickerAnimatorHelper interactStickerAnimatorHelperLLJJJ = hashTagStickerEditScene.LLJJJ();
                    HashTagStickerListView hashTagStickerListViewLLJLLIL = this.LIZ.LLJLLIL();
                    int i2 = this.LIZ.i;
                    interactStickerAnimatorHelperLLJJJ.getClass();
                    InteractStickerAnimatorHelper.LIZ(i2, hashTagStickerListViewLLJLLIL);
                    InteractStickerAnimatorHelper interactStickerAnimatorHelperLLJJJ2 = this.LIZ.LLJJJ();
                    HashTagStickerCoreView hashTagStickerCoreViewLLJJL = this.LIZ.LLJJL();
                    MeasureFrameLayout measureFrameLayoutLLJLIL = this.LIZ.LLJLIL();
                    int i3 = this.LIZ.i;
                    interactStickerAnimatorHelperLLJJJ2.getClass();
                    InteractStickerAnimatorHelper.LJIIIZ(i3, hashTagStickerCoreViewLLJJL, measureFrameLayoutLLJLIL);
                    final HashTagStickerEditScene hashTagStickerEditScene2 = this.LIZ;
                    InteractStickerAnimatorHelper interactStickerAnimatorHelperLLJJJ3 = hashTagStickerEditScene2.LLJJJ();
                    MeasureFrameLayout measureFrameLayoutLLJLIL2 = hashTagStickerEditScene2.LLJLIL();
                    HashTagStickerCoreView hashTagStickerCoreViewLLJJL2 = hashTagStickerEditScene2.LLJJL();
                    HashTagStickerCoreView hashTagStickerCoreViewLLJJJIL = hashTagStickerEditScene2.LLJJJIL();
                    if (hashTagStickerEditScene2.LLJZIJLIL().a.getValue() == null) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    InteractStickerAnimatorHelper.LJFF(interactStickerAnimatorHelperLLJJJ3, measureFrameLayoutLLJLIL2, hashTagStickerCoreViewLLJJL2, hashTagStickerCoreViewLLJJJIL, z2, hashTagStickerEditScene2.i, new AnimatorListenerAdapter() { // from class: X.0Swu
                        public DelegateAnimatorListener _d_p;

                        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                        public final void onAnimationEnd(Animator animation) {
                            Intrinsics.checkNotNullParameter(animation, "animation");
                            C737430SpW.LIZ("HashTagStickerEditScene doEnterAnimator onAnimationEnd");
                            hashTagStickerEditScene2.LLJLIL().setEnabled(true);
                            hashTagStickerEditScene2.LLL(0);
                            hashTagStickerEditScene2.LLJJJIL().setVisibility(4);
                            hashTagStickerEditScene2.LLJJL().setVisibility(0);
                            hashTagStickerEditScene2.LLJLLIL().LIZLLL(hashTagStickerEditScene2.LLJJL().getContent());
                        }

                        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                        public final void onAnimationStart(Animator animation) {
                            Intrinsics.checkNotNullParameter(animation, "animation");
                            C737430SpW.LIZ("HashTagStickerEditScene doEnterAnimator onAnimationStart");
                            hashTagStickerEditScene2.LLJLIL().setEnabled(false);
                            hashTagStickerEditScene2.LLJJJIL().setVisibility(0);
                            hashTagStickerEditScene2.LLJJL().setVisibility(4);
                            hashTagStickerEditScene2.LLJLLL().zc1(hashTagStickerEditScene2.LLJZIJLIL().a.getValue(), false);
                            hashTagStickerEditScene2.LLJLLL().to0(hashTagStickerEditScene2.LLJZIJLIL().a.getValue(), false);
                        }
                    }, 64);
                    return;
                }
                final HashTagStickerEditScene hashTagStickerEditScene3 = this.LIZ;
                hashTagStickerEditScene3.LLJLIL().setKeyboardCallbackEnabled(false);
                final String content = hashTagStickerEditScene3.LLJJL().getContent();
                if (content.length() > 0) {
                    InteractStickerAnimatorHelper interactStickerAnimatorHelperLLJJJ4 = hashTagStickerEditScene3.LLJJJ();
                    HashTagStickerListView hashTagStickerListViewLLJLLIL2 = hashTagStickerEditScene3.LLJLLIL();
                    interactStickerAnimatorHelperLLJJJ4.getClass();
                    InteractStickerAnimatorHelper.LJI(hashTagStickerEditScene3.LLJJJ(), hashTagStickerEditScene3.LLJLIL(), hashTagStickerEditScene3.LLJJL(), hashTagStickerEditScene3.LLJJJIL(), hashTagStickerEditScene3.i, InteractStickerAnimatorHelper.LIZIZ(hashTagStickerListViewLLJLLIL2, 200L, 1.0f, 0.0f), new AnimatorListenerAdapter() { // from class: X.0Swr
                        public DelegateAnimatorListener _d_p;

                        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                        public final void onAnimationEnd(Animator animation) {
                            Intrinsics.checkNotNullParameter(animation, "animation");
                            C737430SpW.LIZ("HashTagStickerEditScene doExitAnimator onAnimationEnd");
                            hashTagStickerEditScene3.LLJLIL().setEnabled(true);
                            hashTagStickerEditScene3.LLJLLL().to0(hashTagStickerEditScene3.LLJZIJLIL().a.getValue(), true);
                            HashTagStickerEditScene hashTagStickerEditScene4 = hashTagStickerEditScene3;
                            SceneExtensionsKt.LIZJ(hashTagStickerEditScene4, new Runnable(this, content) { // from class: X.0Swq
                                public CallbackRunnable _d_p;
                                public final /* synthetic */ String b;

                                {
                                    this.b = str;
                                }

                                @Override // java.lang.Runnable
                                public final void run() {
                                    this.a.LLLFF();
                                    HashTagStickerEditViewModel hashTagStickerEditViewModelLLJZIJLIL = this.a.LLJZIJLIL();
                                    hashTagStickerEditViewModelLLJZIJLIL.getClass();
                                    hashTagStickerEditViewModelLLJZIJLIL.setState(AFLambdaS373S0000000_17.get$arr$(333));
                                    HashTagSticker value = this.a.LLJZIJLIL().a.getValue();
                                    if (value != null) {
                                        HashTagStickerEditScene hashTagStickerEditScene5 = this.a;
                                        if (C0S4R.LIZ()) {
                                            value.N.LJ.getCoreView().setX(hashTagStickerEditScene5.LLJLLL().LJJIIZI().LJII(hashTagStickerEditScene5.LLJJJIL().getX()));
                                        } else {
                                            value.N.LJ.getCoreView().setX(C734770SlE.LIZJ(hashTagStickerEditScene5.LLJJJIL().getX(), hashTagStickerEditScene5.LLJLIL()));
                                        }
                                        hashTagStickerEditScene5.LLJLLL().V3(value, value.M.LIZIZ.getContent());
                                    } else {
                                        HashTagStickerEditScene hashTagStickerEditScene6 = this.a;
                                        String str = this.b;
                                        InterfaceC738150Sqg interfaceC738150SqgLLJLLL = hashTagStickerEditScene6.LLJLLL();
                                        FragmentActivity fragmentActivityLJ = SceneExtensionsKt.LJ(hashTagStickerEditScene6);
                                        HashtagStruct value2 = hashTagStickerEditScene6.LLJZIJLIL().b.getValue();
                                        if (value2 == null) {
                                            value2 = new HashtagStruct();
                                            if (str == null) {
                                                str = "";
                                            }
                                            value2.setHashtagName(str);
                                        }
                                        HashTagSticker hashTagStickerWi0 = interfaceC738150SqgLLJLLL.wi0(fragmentActivityLJ, value2, hashTagStickerEditScene6.h, null, AFLambdaS373S0000000_17.get$arr$(330));
                                        if (C0S4R.LIZ()) {
                                            hashTagStickerWi0.N.LJ.getCoreView().setX(hashTagStickerEditScene6.LLJLLL().LJJIIZI().LJII(hashTagStickerEditScene6.LLJJJIL().getX()));
                                        } else {
                                            hashTagStickerWi0.N.LJ.getCoreView().setX(C734770SlE.LIZJ(hashTagStickerEditScene6.LLJJJIL().getX(), hashTagStickerEditScene6.LLJLIL()));
                                        }
                                    }
                                    this.a.LLJZIJLIL().b.setValue(null);
                                    this.a.LLJLLL().zc1(this.a.LLJZIJLIL().a.getValue(), true);
                                }
                            });
                        }

                        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                        public final void onAnimationStart(Animator animation) {
                            Intrinsics.checkNotNullParameter(animation, "animation");
                            C737430SpW.LIZ("HashTagStickerEditScene doExitAnimator onAnimationStart");
                            hashTagStickerEditScene3.LLJLIL().setEnabled(false);
                            hashTagStickerEditScene3.LLJJJIL().setVisibility(0);
                            hashTagStickerEditScene3.LLJJL().setVisibility(4);
                        }
                    }, 192);
                    return;
                }
                hashTagStickerEditScene3.LLLFF();
                HashTagStickerEditViewModel hashTagStickerEditViewModelLLJZIJLIL = hashTagStickerEditScene3.LLJZIJLIL();
                hashTagStickerEditViewModelLLJZIJLIL.getClass();
                hashTagStickerEditViewModelLLJZIJLIL.setState(AFLambdaS373S0000000_17.get$arr$(333));
                hashTagStickerEditScene3.LLJLLL().mK0(hashTagStickerEditScene3.LLJZIJLIL().a.getValue());
            }
        });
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
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d0fce, container, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    public static void LLJJIJIL(EventMapBuilder eventMapBuilder, C0U4F c0u4f, Integer num) {
        String str;
        String str2;
        if (c0u4f == null) {
            return;
        }
        eventMapBuilder.appendParam("enter_method", "click");
        AVChallenge aVChallenge = c0u4f.LIZ;
        String str3 = null;
        if (aVChallenge != null) {
            str = aVChallenge.cid;
        } else {
            str = null;
        }
        eventMapBuilder.appendParam("tag_id", str);
        AVChallenge aVChallenge2 = c0u4f.LIZ;
        if (aVChallenge2 != null) {
            str2 = aVChallenge2.inspireId;
        } else {
            str2 = null;
        }
        eventMapBuilder.appendParam("inspiration_id", str2);
        eventMapBuilder.appendParam("tag_source", "sticker");
        AVChallenge aVChallenge3 = c0u4f.LIZ;
        if (aVChallenge3 != null) {
            str3 = aVChallenge3.challengeName;
        }
        eventMapBuilder.appendParam("tag_content", str3);
        eventMapBuilder.appendParam("rank", num);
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
