package com.ss.android.ugc.gamora.editor.toolbar;

import X.AbstractViewOnClickListenerC693200R0x;
import X.C0R1K;
import X.C0R66;
import X.C0RSX;
import X.C0S9Q;
import X.C0S9S;
import X.C1072340du1;
import X.C1373670lk2;
import X.C1454005fr;
import X.C2268221DjV;
import X.C411830Fyc;
import X.C680150QfK;
import X.C680160QfL;
import X.C680170QfM;
import X.C680400Qfj;
import X.C692300Qyv;
import X.C693630R2o;
import X.C701690RXo;
import X.C719970S5w;
import X.C722400SFf;
import X.InterfaceC680210QfQ;
import X.InterfaceC716520Rwt;
import X.InterfaceC716750RxG;
import X.InterfaceC719620S4n;
import Y.AConsumerS104S0100000_17;
import Y.AObjectS286S0100000_16;
import Y.AObjectS287S0100000_17;
import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Handler;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.activity.ComponentActivity;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.ConstraintSet;
import androidx.core.graphics.drawable.DrawableCompat;
import androidx.core.view.AccessibilityDelegateCompat;
import androidx.core.view.ViewCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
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
import com.ss.android.ugc.aweme.music.model.MatchedPGCSoundInfo;
import com.ss.android.ugc.aweme.national_task_api.monitor.CommerceMaterialType;
import com.ss.android.ugc.aweme.national_task_api.monitor.ICommerceMaterialService;
import com.ss.android.ugc.aweme.national_task_impl.monitor.CommerceMaterialService;
import com.ss.android.ugc.aweme.property.StudioCreateCameraSpecificationsRecordMusicScroll;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import com.ss.android.ugc.aweme.shortvideo.AVMusic;
import com.ss.android.ugc.aweme.shortvideo.VideoPublishEditModelExtKt;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoEditPageMobHelper;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModelExt;
import com.ss.android.ugc.aweme.sticker.delegate.IEditPageEventsDelegate;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.gamora.editor.music.EditMusicState;
import com.ss.android.ugc.gamora.editor.music.EditMusicViewModel;
import com.ss.android.ugc.gamora.editor.toolbar.EditToolbarViewModel;
import com.ss.android.ugc.gamora.editor.toolbar.StoryChooseMusicScene;
import com.ss.android.ugc.gamora.editor.v2.sticker.core.EditStickerAdaptApi;
import com.ss.ugc.aweme.social.SocialData;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.functions.Function6;
import kotlin.jvm.internal.ALambdaS303S0300000_29;
import kotlin.jvm.internal.ALambdaS593S0200000_17;
import kotlin.jvm.internal.ALambdaS848S0100000_17;
import kotlin.jvm.internal.ALambdaS901S0100000_17;
import kotlin.jvm.internal.ALambdaS937S0100000_53;
import kotlin.jvm.internal.ALambdaS954S0100000_17;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.reflect.KClass;
import kotlin.reflect.KProperty;
import kotlin.reflect.KProperty1;
import t.TimonTransmit;

/* loaded from: classes10.dex */
public final class StoryChooseMusicScene extends Scene implements BaseJediView, InterfaceC680210QfQ {
    public static final /* synthetic */ KProperty<Object>[] y;
    public final ObjectContainer a;
    public ImageView b;
    public View c;
    public TextView d;
    public View e;
    public View f;
    public LinearLayout g;
    public ImageView h;
    public ConstraintLayout i;
    public AVMusic j;
    public View k;
    public final C680150QfK l;

    /* renamed from: m, reason: collision with root package name */
    public final C680150QfK f13896m;
    public final C680150QfK n;
    public final Lazy o;
    public EditMusicViewModel p;
    public final Lazy q;
    public final Lazy r;
    public final Lazy s;

    /* renamed from: t, reason: collision with root package name */
    public final Lazy f13897t;
    public final Lazy u;
    public final Lazy v;
    public final C680160QfL w;
    public final Lazy x;

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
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

    public final View LLJJJ() {
        View view = this.e;
        if (view != null) {
            return view;
        }
        Intrinsics.throwUninitializedPropertyAccessException("chooseMusicContainer");
        return null;
    }

    public final VideoPublishEditModel LLJJJIL() {
        return (VideoPublishEditModel) this.l.getValue(this, y[0]);
    }

    public final TextView LLJLIL() {
        TextView textView = this.d;
        if (textView != null) {
            return textView;
        }
        Intrinsics.throwUninitializedPropertyAccessException("tvChooseMusic");
        return null;
    }

    @Override // com.bytedance.jedi.arch.IdentitySubscriber, com.bytedance.jedi.arch.ReceiverHolder
    public final IdentitySubscriber getReceiver() {
        JediView.DefaultImpls.getReceiver(this);
        return this;
    }

    public final void LLJJIJIIJIL() {
        if (this.e != null && getSceneContext() != null) {
            TimonTransmit.android_view_View_postDelayed(LLJJJ(), new Runnable() { // from class: X.0S4J
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    String string;
                    View viewLLJJJ = this.a.LLJJJ();
                    Context sceneContext = this.a.getSceneContext();
                    if (sceneContext != null) {
                        string = sceneContext.getString(R.string.__res_0x7f115f97);
                    } else {
                        string = null;
                    }
                    C1473905j4.LIZ(viewLLJJJ, string);
                    ((InterfaceC716520Rwt) this.a.q.getValue()).tc(true, false, true);
                }
            }, 1000L);
        }
    }

    public final void hideLoading() {
        View view = this.c;
        View view2 = null;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivLoadingMusic");
            view = null;
        }
        view.clearAnimation();
        View view3 = this.c;
        if (view3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivLoadingMusic");
        } else {
            view2 = view3;
        }
        view2.setVisibility(8);
    }

    @Override // com.bytedance.scene.Scene
    public final void onDestroyView() {
        super.onDestroyView();
        C0S9Q c0s9q = (C0S9Q) this.w.getValue(this, y[3]);
        if (c0s9q != null) {
            c0s9q.wX0((C0S9S) this.x.getValue());
        }
    }

    public final void LLJJIJIL() {
        LLJLIL().setText(R.string.__res_0x7f11138e);
        ImageView imageView = this.b;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivChooseMusic");
            imageView = null;
        }
        imageView.setImageDrawable(LLJJL());
        ((Handler) this.r.getValue()).post(new Runnable() { // from class: X.0S9P
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.LLJLIL().clearFocus();
                this.a.LLJLIL().setEllipsize(TextUtils.TruncateAt.MIDDLE);
            }
        });
        LLJZIJLIL(false);
        this.j = null;
    }

    public final void showLoading() {
        ImageView imageView = this.b;
        View view = null;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivChooseMusic");
            imageView = null;
        }
        imageView.setVisibility(8);
        View view2 = this.c;
        if (view2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivLoadingMusic");
        } else {
            view = view2;
        }
        view.setVisibility(0);
        LLJLIL().setText(getString(R.string.__res_0x7f11602b));
        LLJZIJLIL(false);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(StoryChooseMusicScene.class, "mModel", "getMModel()Lcom/ss/android/ugc/aweme/shortvideo/edit/VideoPublishEditModel;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(StoryChooseMusicScene.class, "staticImageVideoOptMusicLoader", "getStaticImageVideoOptMusicLoader()Lcom/ss/android/ugc/gamora/editor/toolbar/StaticImageVideoAutoMusicLoader;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(StoryChooseMusicScene.class, "compositeDisposable", "getCompositeDisposable()Lio/reactivex/disposables/CompositeDisposable;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(StoryChooseMusicScene.class, "musicStreamApi", "getMusicStreamApi()Lcom/ss/android/ugc/gamora/editor/IEditMusicStreamApi;", 0);
        Reflection.property1(propertyReference1Impl4);
        y = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4};
    }

    public final Drawable LLJJL() throws Resources.NotFoundException {
        boolean zAreEqual;
        C692300Qyv<Boolean> c692300QyvFN0;
        InterfaceC719620S4n interfaceC719620S4n = (InterfaceC719620S4n) this.f13897t.getValue();
        if (interfaceC719620S4n != null && (c692300QyvFN0 = interfaceC719620S4n.FN0()) != null) {
            zAreEqual = Intrinsics.areEqual(c692300QyvFN0.getValue(), Boolean.TRUE);
        } else {
            zAreEqual = false;
        }
        if (zAreEqual) {
            Drawable drawableMutate = getResources().getDrawable(R.drawable.__res_0x7f08326a).mutate();
            Intrinsics.checkNotNullExpressionValue(drawableMutate, "mutate(...)");
            DrawableCompat.setTint(drawableMutate, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), R.color.TextReverse));
            return drawableMutate;
        }
        Drawable drawable = getResources().getDrawable(R.drawable.__res_0x7f08326a);
        Intrinsics.checkNotNull(drawable);
        return drawable;
    }

    public final void LLJLLIL(boolean z) {
        LinearLayout linearLayout;
        int iRoundToInt;
        if (StudioCreateCameraSpecificationsRecordMusicScroll.LIZ() && (linearLayout = this.g) != null) {
            if (z) {
                iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 20, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            } else {
                iRoundToInt = 0;
            }
            C1072340du1.LIZLLL(linearLayout, iRoundToInt);
        }
    }

    public final void LLJZIJLIL(boolean z) {
        int i = 8;
        if (!z) {
            View view = this.f;
            if (view != null) {
                view.setVisibility(8);
            }
            LLJLLIL(true);
        } else {
            LLJLLIL(!z);
        }
        View view2 = this.f;
        if (view2 != null) {
            if (z) {
                i = 0;
            }
            view2.setVisibility(i);
        }
        LinearLayout linearLayout = this.g;
        if (linearLayout != null) {
            Context contextRequireApplicationContext = requireApplicationContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireApplicationContext, "requireApplicationContext(...)");
            linearLayout.setBackground(C1454005fr.LIZ(contextRequireApplicationContext, !z));
        }
    }

    @Override // com.bytedance.scene.Scene
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Activity activity = getActivity();
        Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        JediViewModel jediViewModelLIZ = C680400Qfj.LIZIZ(this, (ComponentActivity) activity, SceneExtensionsKt.LJ(this)).LIZ(EditMusicViewModel.class);
        Intrinsics.checkNotNullExpressionValue(jediViewModelLIZ, "get(...)");
        this.p = (EditMusicViewModel) jediViewModelLIZ;
    }

    public final void LLJLLL(AVMusic aVMusic) {
        String showInfo;
        StringBuilder sb = new StringBuilder("");
        String name = aVMusic.getName();
        if (name != null && name.length() != 0) {
            sb.append(aVMusic.getName());
        }
        MatchedPGCSoundInfo matchedPGCSoundInfo = aVMusic.matchedPGCSoundInfo;
        ImageView imageView = null;
        if (matchedPGCSoundInfo != null) {
            showInfo = matchedPGCSoundInfo.getShowInfo();
        } else {
            showInfo = null;
        }
        if (!aVMusic.isPgc() && !TextUtils.isEmpty(showInfo)) {
            sb.append(getResources().getString(R.string.__res_0x7f111edd, showInfo));
        }
        LLJLIL().setText(sb);
        ImageView imageView2 = this.b;
        if (imageView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivChooseMusic");
        } else {
            imageView = imageView2;
        }
        imageView.setImageDrawable(LLJJL());
        ((Handler) this.r.getValue()).post(new Runnable() { // from class: X.0S9M
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                if (StudioCreateCameraSpecificationsRecordMusicScroll.LIZ()) {
                    this.a.LLJLIL().setEllipsize(TextUtils.TruncateAt.MARQUEE);
                } else {
                    this.a.LLJLIL().setEllipsize(TextUtils.TruncateAt.END);
                }
                SocialData socialData = this.a.LLJJJIL().getSocialData();
                if (socialData != null && socialData.getExtraSocialExpressType() == 5 && !VideoPublishEditModelExt.LIZ(this.a.LLJJJIL(), this.a.LLJJJIL().getMusicPath(), C701690RXo.LJ().LIZ)) {
                    this.a.LLJJJ().setEnabled(false);
                    this.a.LLJJJ().setAlpha(0.5f);
                }
            }
        });
        LLL(false);
        LLJZIJLIL(VideoPublishEditModelExt.LJJJIL(LLJJJIL()));
        this.j = aVMusic;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v9, types: [android.view.View] */
    public final void LLL(boolean z) {
        ImageView imageView = null;
        if (z) {
            ImageView imageView2 = this.b;
            if (imageView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("ivChooseMusic");
                imageView2 = null;
            }
            imageView2.setVisibility(8);
            ?? r0 = this.c;
            if (r0 == 0) {
                Intrinsics.throwUninitializedPropertyAccessException("ivLoadingMusic");
            } else {
                imageView = r0;
            }
            imageView.setVisibility(0);
            return;
        }
        View view = this.c;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivLoadingMusic");
            view = null;
        }
        view.clearAnimation();
        View view2 = this.c;
        if (view2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivLoadingMusic");
            view2 = null;
        }
        view2.setVisibility(8);
        ImageView imageView3 = this.b;
        if (imageView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivChooseMusic");
        } else {
            imageView = imageView3;
        }
        imageView.setVisibility(0);
    }

    public StoryChooseMusicScene(ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.l = C680170QfM.LIZ(diContainer, VideoPublishEditModel.class);
        this.f13896m = C680170QfM.LIZ(diContainer, StaticImageVideoAutoMusicLoader.class);
        this.n = C680170QfM.LIZ(diContainer, CompositeDisposable.class);
        KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(EditToolbarViewModel.class);
        this.o = LazyKt__LazyJVMKt.lazy(new ALambdaS303S0300000_29(this, orCreateKotlinClass, orCreateKotlinClass, 46));
        this.q = GamoraAlsExtKt.LIZ(this, InterfaceC716520Rwt.class);
        this.r = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 1046));
        this.s = GamoraAlsExtKt.LIZIZ(this, InterfaceC716750RxG.class);
        this.f13897t = GamoraAlsExtKt.LIZIZ(this, InterfaceC719620S4n.class);
        this.u = GamoraAlsExtKt.LIZIZ(this, EditStickerAdaptApi.class);
        this.v = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 1043));
        this.w = C680170QfM.LIZIZ(diContainer, C0S9Q.class);
        this.x = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 1045));
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <VM1 extends JediViewModel<S1>, S1 extends State, R> R withState(VM1 vm1, Function1<? super S1, ? extends R> function1) {
        return (R) BaseJediView.DefaultImpls.LJIJ(this, vm1, function1);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <M1 extends Middleware<S1, PROP1>, PROP1 extends State, S1 extends State, R> R withSubstate(Middleware<S1, PROP1> middleware, Function1<? super PROP1, ? extends R> function1) {
        return (R) BaseJediView.DefaultImpls.LJJ(this, middleware, function1);
    }

    @Override // com.bytedance.scene.Scene
    public final void onViewCreated(View view, Bundle bundle) {
        boolean z;
        C692300Qyv<Boolean> c692300QyvFN0;
        View viewFindViewById;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        View viewRequireViewById = requireViewById(R.id.wcp);
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById, "requireViewById(...)");
        this.e = viewRequireViewById;
        View viewRequireViewById2 = requireViewById(R.id.mqo);
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById2, "requireViewById(...)");
        this.b = (ImageView) viewRequireViewById2;
        View viewRequireViewById3 = requireViewById(R.id._1xi_res_0x7f0ab575);
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById3, "requireViewById(...)");
        TextView textView = (TextView) viewRequireViewById3;
        Intrinsics.checkNotNullParameter(textView, "<set-?>");
        this.d = textView;
        View viewRequireViewById4 = requireViewById(R.id.divider);
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById4, "requireViewById(...)");
        this.k = viewRequireViewById4;
        ViewCompat.setAccessibilityDelegate(LLJLIL(), new AccessibilityDelegateCompat() { // from class: X.0S9W
            @Override // androidx.core.view.AccessibilityDelegateCompat
            public final void onInitializeAccessibilityNodeInfo(View host, AccessibilityNodeInfoCompat info) {
                Intrinsics.checkNotNullParameter(host, "host");
                Intrinsics.checkNotNullParameter(info, "info");
                super.onInitializeAccessibilityNodeInfo(host, info);
                info.setClassName(Button.class.getName());
                if (!TextUtils.isEmpty(this.a.LLJLIL().getText())) {
                    host.setContentDescription(this.a.LLJLIL().getText());
                }
            }
        });
        this.f = findViewById(R.id._36x_res_0x7f0ac38b);
        this.h = (ImageView) findViewById(R.id.mut);
        this.g = (LinearLayout) findViewById(R.id._357_res_0x7f0ac36d);
        this.i = (ConstraintLayout) findViewById(R.id._39a_res_0x7f0ac3ed);
        View viewRequireViewById5 = requireViewById(R.id.hgb);
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById5, "requireViewById(...)");
        this.c = viewRequireViewById5;
        ICommerceMaterialService iCommerceMaterialServiceCreateICommerceMaterialServicebyMonsterPlugin = CommerceMaterialService.createICommerceMaterialServicebyMonsterPlugin(false);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(LLJJJ(), new AbstractViewOnClickListenerC693200R0x() { // from class: X.0S9O
            {
                super(600L);
            }

            @Override // X.AbstractViewOnClickListenerC693200R0x
            public final void LIZ(View view2) {
                IEditPageEventsDelegate iEditPageEventsDelegate;
                C0S9R c0s9rLJ;
                ((EditToolbarViewModel) this.d.o.getValue()).Hx0(1, null);
                VideoEditPageMobHelper.LJJJJ(this.d.LLJJJIL());
                StoryChooseMusicScene storyChooseMusicScene = this.d;
                storyChooseMusicScene.getClass();
                if (C703630Rc6.LIZ() && (iEditPageEventsDelegate = (IEditPageEventsDelegate) storyChooseMusicScene.v.getValue()) != null && (c0s9rLJ = iEditPageEventsDelegate.LJ()) != null) {
                    c0s9rLJ.T6();
                }
            }
        });
        JediViewModel jediViewModel = (JediViewModel) this.o.getValue();
        View view2 = LLJJJ();
        jediViewModel.getClass();
        Intrinsics.checkNotNullParameter(view2, "view");
        jediViewModel.setState(new ALambdaS937S0100000_53(view2, 171));
        EditMusicViewModel editMusicViewModel = null;
        if (VideoPublishEditModelExt.LJJLIIIJ(LLJJJIL())) {
            LLJLIL().setVisibility(0);
            ImageView imageView = this.b;
            if (imageView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("ivChooseMusic");
                imageView = null;
            }
            imageView.setVisibility(0);
        } else {
            LLJLIL().setVisibility(8);
            ImageView imageView2 = this.b;
            if (imageView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("ivChooseMusic");
                imageView2 = null;
            }
            imageView2.setVisibility(8);
        }
        VideoPublishEditModel videoPublishEditModelLLJJJIL = LLJJJIL();
        Intrinsics.checkNotNullParameter(videoPublishEditModelLLJJJIL, "<this>");
        if (videoPublishEditModelLLJJJIL.isStickPointMode()) {
            ImageView imageView3 = this.b;
            if (imageView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("ivChooseMusic");
                imageView3 = null;
            }
            imageView3.setImageAlpha(NitaOptAB.OPEN_ALL);
            LLJLIL().setAlpha(0.5f);
        }
        LLJJJIL().getMusicPath();
        if (StudioCreateCameraSpecificationsRecordMusicScroll.LIZ()) {
            ConstraintSet constraintSet = new ConstraintSet();
            constraintSet.clone(this.i);
            LinearLayout linearLayout = this.g;
            if (linearLayout != null) {
                ViewGroup.LayoutParams layoutParams = linearLayout.getLayoutParams();
                Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                marginLayoutParams.width = 0;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(linearLayout, marginLayoutParams);
                constraintSet.setHorizontalChainStyle(linearLayout.getId(), 1);
                constraintSet.LJII(linearLayout.getId(), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 106, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                constraintSet.LJFF(linearLayout.getId(), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 210, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                constraintSet.applyTo(this.i);
            }
            View view3 = this.k;
            if (view3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("dividerLine");
                view3 = null;
            }
            view3.setVisibility(8);
            LLJLIL().setHorizontalFadingEdgeEnabled(true);
            LLJLIL().setFadingEdgeLength(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 20, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        }
        EditMusicViewModel editMusicViewModel2 = this.p;
        if (editMusicViewModel2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("musicViewModel");
            editMusicViewModel2 = null;
        }
        subscribeMultiEvent(editMusicViewModel2, new PropertyReference1Impl() { // from class: com.ss.android.ugc.gamora.editor.toolbar.StoryChooseMusicScene.onViewCreated.4
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((EditMusicState) obj).getSelectMusic();
            }
        }, new SubscriptionConfig(), new ALambdaS593S0200000_17(this, iCommerceMaterialServiceCreateICommerceMaterialServicebyMonsterPlugin, 8));
        EditMusicViewModel editMusicViewModel3 = this.p;
        if (editMusicViewModel3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("musicViewModel");
        } else {
            editMusicViewModel = editMusicViewModel3;
        }
        subscribeEvent(editMusicViewModel, new PropertyReference1Impl() { // from class: com.ss.android.ugc.gamora.editor.toolbar.StoryChooseMusicScene.onViewCreated.6
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((EditMusicState) obj).getShowEditMusicTip();
            }
        }, new SubscriptionConfig(), new ALambdaS954S0100000_17(this, 138));
        LiveData liveData = (LiveData) ((Map) ((EditToolbarViewModel) this.o.getValue()).B.getValue()).get(1);
        if (liveData != null) {
            Activity activity = getActivity();
            Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
            liveData.observe(C0R66.LJIIIZ(this, (ComponentActivity) activity), new AObjectS286S0100000_16(this, 591));
        }
        if (C719970S5w.LIZ(LLJJJIL())) {
            AVMusic aVMusic = C701690RXo.LJ().LIZ;
            if (aVMusic != null) {
                LLJLLL(aVMusic);
                ICommerceMaterialService iCommerceMaterialServiceCreateICommerceMaterialServicebyMonsterPlugin2 = CommerceMaterialService.createICommerceMaterialServicebyMonsterPlugin(false);
                if (iCommerceMaterialServiceCreateICommerceMaterialServicebyMonsterPlugin2 != null) {
                    CommerceMaterialType commerceMaterialType = CommerceMaterialType.MUSIC;
                    String musicId = aVMusic.getMusicId();
                    if (musicId == null) {
                        musicId = "";
                    }
                    iCommerceMaterialServiceCreateICommerceMaterialServicebyMonsterPlugin2.onMaterialChangedByUser(commerceMaterialType, musicId);
                }
            }
        } else {
            StaticImageVideoAutoMusicLoader staticImageVideoAutoMusicLoader = (StaticImageVideoAutoMusicLoader) this.f13896m.getValue(this, y[1]);
            synchronized (staticImageVideoAutoMusicLoader) {
                z = staticImageVideoAutoMusicLoader.LIZ;
            }
            if (z || (VideoPublishEditModelExtKt.LIZLLL(LLJJJIL()) && LLJJJIL().getEditMusicModel().isLazyGetStreamMusicUrl())) {
                showLoading();
            } else {
                LLJJIJIL();
            }
        }
        C680150QfK c680150QfK = this.f13896m;
        KProperty<?>[] kPropertyArr = y;
        if (((StaticImageVideoAutoMusicLoader) c680150QfK.getValue(this, kPropertyArr[1])).LJI(LLJJJIL())) {
            Observable<C722400SFf<C411830Fyc>> observableObserveOn = ((StaticImageVideoAutoMusicLoader) this.f13896m.getValue(this, kPropertyArr[1])).LJI.observeOn(AndroidSchedulers.mainThread());
            Intrinsics.checkNotNullExpressionValue(observableObserveOn, "observeOn(...)");
            Disposable disposableSubscribe = observableObserveOn.subscribe(new AConsumerS104S0100000_17(new ALambdaS901S0100000_17(this, 885), 34), new AConsumerS104S0100000_17(new ALambdaS901S0100000_17(this, 886), 34));
            if (disposableSubscribe != null) {
                ((CompositeDisposable) this.n.getValue(this, kPropertyArr[2])).add(disposableSubscribe);
            }
        }
        View view4 = this.f;
        if (view4 != null) {
            C1373670lk2.LIZLLL(view4, new ALambdaS848S0100000_17(this, 1044));
        }
        C0S9Q c0s9q = (C0S9Q) this.w.getValue(this, kPropertyArr[3]);
        if (c0s9q != null) {
            c0s9q.Yy((C0S9S) this.x.getValue());
        }
        if (LLJJJIL().isOriginTextMode() && (viewFindViewById = findViewById(R.id.divider)) != null) {
            viewFindViewById.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#1A000000"));
        }
        InterfaceC719620S4n interfaceC719620S4n = (InterfaceC719620S4n) this.f13897t.getValue();
        if (interfaceC719620S4n != null && (c692300QyvFN0 = interfaceC719620S4n.FN0()) != null) {
            c692300QyvFN0.observe(this, new AObjectS287S0100000_17(this, 165));
        }
        if (C2268221DjV.LIZ().LJJLIIIJLJLI().enableFontScaleModeInCamera()) {
            TimonTransmit.android_view_View_post(LLJJJ(), new Runnable() { // from class: X.0S4K
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.LLJJJ().getLayoutParams().height = (int) (this.a.LLJJJ().getHeight() * C2268221DjV.LIZ().LJJLIIIJLJLI().viewZoomRatio());
                    this.a.LLJJJ().requestLayout();
                }
            });
            C0RSX c0rsxLJJLIIIJLJLI = C2268221DjV.LIZ().LJJLIIIJLJLI();
            View viewLLJJJ = LLJJJ();
            Intrinsics.checkNotNull(viewLLJJJ, "null cannot be cast to non-null type android.view.ViewGroup");
            c0rsxLJJLIIIJLJLI.zoomView(viewLLJJJ, true);
        }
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
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d0f47, container, false);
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
