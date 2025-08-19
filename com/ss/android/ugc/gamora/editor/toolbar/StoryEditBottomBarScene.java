package com.ss.android.ugc.gamora.editor.toolbar;

import X.AbstractViewOnClickListenerC1386620m4v;
import X.AbstractViewOnClickListenerC1395280mIt;
import X.AbstractViewOnClickListenerC693200R0x;
import X.C05U6;
import X.C0L9S;
import X.C0R1K;
import X.C0S3S;
import X.C0SMT;
import X.C0TAY;
import X.C0TJM;
import X.C0TQX;
import X.C0TQZ;
import X.C0U8H;
import X.C1377880lqp;
import X.C1396490mKq;
import X.C1396530mKu;
import X.C1396540mKv;
import X.C1473905j4;
import X.C1FJO;
import X.C2268221DjV;
import X.C2276541Dwv;
import X.C2283708qO;
import X.C301800zV;
import X.C301900zW;
import X.C302000zX;
import X.C302100zY;
import X.C303100zi;
import X.C420420GTt;
import X.C423810Gcq;
import X.C428370GkC;
import X.C430240GnD;
import X.C430840GoB;
import X.C430850GoC;
import X.C433340GsD;
import X.C534990Krm;
import X.C679850Qeq;
import X.C680150QfK;
import X.C680160QfL;
import X.C680170QfM;
import X.C680400Qfj;
import X.C693630R2o;
import X.C715840Rvn;
import X.C716430Rwk;
import X.C716440Rwl;
import X.C716470Rwo;
import X.C716490Rwq;
import X.C722230SEo;
import X.C744800T3j;
import X.C746630TAk;
import X.C748490THo;
import X.C750690TQa;
import X.InterfaceC1080070e6U;
import X.InterfaceC497690JWy;
import X.InterfaceC680210QfQ;
import X.InterfaceC716300RwX;
import X.InterfaceC716480Rwp;
import X.InterfaceC716500Rwr;
import X.InterfaceC716520Rwt;
import X.InterfaceC719000S2d;
import X.InterfaceC765020Tsv;
import X.InterfaceC771570U8i;
import X.InterpolatorC729390ScY;
import Y.ACListenerS42S0100000_4;
import Y.ACListenerS46S0100000_9;
import Y.AConsumerS116S0100000_29;
import Y.AObjectS287S0100000_17;
import Y.AObjectS289S0100000_29;
import android.app.Activity;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.TranslateAnimation;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.activity.ComponentActivity;
import androidx.core.view.AccessibilityDelegateCompat;
import androidx.core.view.ViewCompat;
import androidx.core.view.ViewGroupKt;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.GamoraAlsExtKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.bullet.kit.resourceloader.loader.LoaderUtil;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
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
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.ScaleType;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.bytedance.scene.ktx.SceneExtensionsKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.experiment.StoryOptimizeSwitch;
import com.ss.android.ugc.aweme.familiar.BasicButtonConfig;
import com.ss.android.ugc.aweme.familiar.BtnAction;
import com.ss.android.ugc.aweme.familiar.EditNextBtnConfig;
import com.ss.android.ugc.aweme.familiar.EditUiConfig;
import com.ss.android.ugc.aweme.familiar.IFamiliarToolsServiceProxy;
import com.ss.android.ugc.aweme.familiar.QuickPublishBtnConfig;
import com.ss.android.ugc.aweme.familiar.QuickPublishSchoolCircleBtnConfig;
import com.ss.android.ugc.aweme.familiar.SaveBtnConfig;
import com.ss.android.ugc.aweme.familiar.ShareBtnConfig;
import com.ss.android.ugc.aweme.familiar.service.BrandService;
import com.ss.android.ugc.aweme.familiar.story.consumers.StoryBottomStrongGuideWorker;
import com.ss.android.ugc.aweme.framework.services.dyext.AsyncService;
import com.ss.android.ugc.aweme.photo.publish.AwemePermissionDependScene;
import com.ss.android.ugc.aweme.photo.publish.AwemePermissionModifierTag;
import com.ss.android.ugc.aweme.property.EditToolbarSupportShareMsg;
import com.ss.android.ugc.aweme.property.MomentStylePublisherBottomButtonColor;
import com.ss.android.ugc.aweme.property.SimplePublisherBottomRightBtn;
import com.ss.android.ugc.aweme.property.StudioCreateCameraSpecificationsRecord;
import com.ss.android.ugc.aweme.school.SchoolCircleBtnType;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.composer.common.Creation;
import com.ss.android.ugc.aweme.services.composer.edit.EditComposerCompat;
import com.ss.android.ugc.aweme.services.social.ISocialBrandService;
import com.ss.android.ugc.aweme.session.pojo.EditUiConfigSessionReference;
import com.ss.android.ugc.aweme.setting.CameraPositionConfigMaxFrameSize;
import com.ss.android.ugc.aweme.setting.performance.AssembleAdvancedSettingsWhenPublish;
import com.ss.android.ugc.aweme.setting.performance.FriendsDailyStoryPermissionChange;
import com.ss.android.ugc.aweme.shortvideo.VideoPublishEditModelExtKt;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoEditPageMobHelper;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModelExt;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditContextModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditPermissionModel;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.shortvideo.preview.ArrowLocation;
import com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.impl.EditModelPublishData;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import com.ss.android.ugc.aweme.utils.AVEditOptUtil;
import com.ss.android.ugc.aweme.utils.AVEditOptUtil$Companion$avEditOptimizer$2$1;
import com.ss.android.ugc.aweme.utils.CreativeLoginDSLKt;
import com.ss.android.ugc.aweme.utils.FamiliarGlobalState;
import com.ss.android.ugc.aweme.utils.StoryPublishPermissionChecker;
import com.ss.android.ugc.aweme.utils.ViewExtensionFunctionsKt;
import com.ss.android.ugc.gamora.editor.effectsticker.EditSlideSlipBottomStickerApi;
import com.ss.android.ugc.gamora.editor.music.EditMusicViewModel;
import com.ss.android.ugc.gamora.editor.toolbar.EditToolbarViewModel;
import com.ss.android.ugc.gamora.editor.toolbar.StoryEditBottomBarScene;
import com.ss.ugc.aweme.creative.QuickStoryModel;
import com.xiaomi.camera.sdk.BuildConfig;
import io.reactivex.Completable;
import io.reactivex.CompletableEmitter;
import io.reactivex.CompletableOnSubscribe;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Action;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.functions.Function6;
import kotlin.jvm.internal.AFLambdaS309S0000000_12;
import kotlin.jvm.internal.AFLambdaS316S0000000_18;
import kotlin.jvm.internal.AFLambdaS327S0000000_29;
import kotlin.jvm.internal.AFLambdaS356S0000000_4;
import kotlin.jvm.internal.ALambdaS303S0300000_29;
import kotlin.jvm.internal.ALambdaS542S0200000_17;
import kotlin.jvm.internal.ALambdaS847S0100000_16;
import kotlin.jvm.internal.ALambdaS848S0100000_17;
import kotlin.jvm.internal.ALambdaS849S0100000_18;
import kotlin.jvm.internal.ALambdaS860S0100000_29;
import kotlin.jvm.internal.ALambdaS88S0110000_18;
import kotlin.jvm.internal.ALambdaS893S0100000_9;
import kotlin.jvm.internal.ALambdaS901S0100000_17;
import kotlin.jvm.internal.ALambdaS913S0100000_29;
import kotlin.jvm.internal.ALambdaS954S0100000_17;
import kotlin.jvm.internal.ALambdaS966S0100000_29;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import kotlin.reflect.KProperty;
import kotlin.reflect.KProperty1;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.json.JSONException;

/* loaded from: classes24.dex */
public final class StoryEditBottomBarScene extends Scene implements BaseJediView, InterfaceC680210QfQ {
    public static final /* synthetic */ KProperty<Object>[] v2;
    public View A;
    public TextView B;
    public C744800T3j C;
    public final C716490Rwq C1;
    public boolean D;
    public final int E;
    public final int F;
    public final int G;
    public final int H;
    public long H0;
    public final C746630TAk H1;
    public final int I;

    /* renamed from: J, reason: collision with root package name */
    public final C680150QfK f13898J;
    public final C680160QfL K;
    public final C680160QfL L;
    public final Lazy L0;
    public final StoryEditBottomBarScene$quickPublishSchoolCircleAction$1 L1;
    public final C680160QfL M;
    public final C680160QfL N;

    /* renamed from: O, reason: collision with root package name */
    public final Lazy f13899O;
    public final Lazy P;
    public EditPermissionModule P0;
    public final C716470Rwo P1;
    public final C680160QfL Q;
    public final C680160QfL R;
    public final C680160QfL S;
    public final Lazy T;
    public final StoryEditBottomBarScene$saveLocalListener$1 T1;
    public final Lazy U;
    public Map<Integer, View> V;
    public final C680150QfK V0;
    public final C716430Rwk V1;
    public View W;

    /* renamed from: X, reason: collision with root package name */
    public boolean f13900X;

    /* renamed from: Y, reason: collision with root package name */
    public boolean f13901Y;
    public View Z;
    public final ObjectContainer a;
    public ViewGroup b;
    public final Lazy b1;
    public final C433340GsD b2;
    public ViewGroup c;
    public View d;
    public TextView e;
    public View f;
    public View g;
    public final Lazy g1;
    public final C716440Rwl g2;
    public TextView h;
    public View i;
    public DmtTextView j;
    public View k;
    public View l;

    /* renamed from: m, reason: collision with root package name */
    public View f13902m;
    public View n;
    public View o;
    public View p;
    public final Lazy p1;
    public final ACListenerS46S0100000_9 p2;
    public View q;
    public View r;
    public View s;

    /* renamed from: t, reason: collision with root package name */
    public View f13903t;
    public SmartImageView u;
    public final Lazy u1;
    public final StoryEditBottomBarScene$bottomPermissionBtnListener$1 u2;
    public TextView v;
    public boolean v1;
    public View w;
    public View x;
    public final Lazy x1;
    public SmartImageView y;
    public final Lazy y1;
    public TextView z;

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

    @Override // com.bytedance.jedi.arch.IdentitySubscriber, com.bytedance.jedi.arch.ReceiverHolder
    public final IdentitySubscriber getReceiver() {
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

    @Override // com.bytedance.scene.Scene
    public final void onDestroyView() {
        super.onDestroyView();
        C428370GkC.LIZJ(this);
    }

    public final InterfaceC716300RwX LLJJL() {
        return (InterfaceC716300RwX) this.V0.getValue(this, v2[11]);
    }

    public final VideoPublishEditModel LLJLIL() {
        return (VideoPublishEditModel) this.f13898J.getValue(this, v2[0]);
    }

    public final InterfaceC716520Rwt LLJLLIL() {
        return (InterfaceC716520Rwt) this.P.getValue();
    }

    public final EditToolbarViewModel LLJLLL() {
        return (EditToolbarViewModel) this.T.getValue();
    }

    public final IFamiliarToolsServiceProxy LLJZIJLIL() {
        Object value = this.p1.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (IFamiliarToolsServiceProxy) value;
    }

    public final C0TJM LLL() {
        return (C0TJM) this.S.getValue(this, v2[10]);
    }

    public final int LLLFF() {
        return ((Number) this.b1.getValue()).intValue();
    }

    public final boolean LLLIIIIL() {
        return ((Boolean) this.x1.getValue()).booleanValue();
    }

    @Override // com.bytedance.jedi.arch.ReceiverHolder
    public final IReceiver getReceiver() {
        JediView.DefaultImpls.getReceiver(this);
        return this;
    }

    @Override // com.bytedance.scene.Scene
    public final void onResume() {
        super.onResume();
        LLJJL().vW();
    }

    public final boolean LLLIIL() {
        return C0TQZ.LIZIZ(LLJLIL(), LLLFF(), LLJZIJLIL());
    }

    public final boolean LLLILZ() {
        return C0TQZ.LIZJ(LLJLIL(), LLLFF(), LLJZIJLIL());
    }

    public final boolean eK0() {
        if (!C0TQX.LIZLLL(LLJLIL(), LLLFF(), LLJZIJLIL()) && !EditToolbarSupportShareMsg.LIZ()) {
            return false;
        }
        return true;
    }

    @Override // com.bytedance.scene.Scene
    public final void onPause() {
        super.onPause();
        Activity activity = getActivity();
        if (activity != null && activity.isFinishing()) {
            C428370GkC.LIZJ(this);
        }
    }

    @Override // com.bytedance.scene.Scene
    public final void onStop() {
        super.onStop();
        if (this.H0 != -1) {
            long jCurrentTimeMillis = System.currentTimeMillis() - this.H0;
            if (jCurrentTimeMillis < ImSdkSlowDbOpCostLimitSettings.DEFAULT) {
                C679850Qeq.LIZ(jCurrentTimeMillis, "click_publish_daily");
            }
            this.H0 = -1L;
        }
        C716490Rwq c716490Rwq = this.C1;
        if (!c716490Rwq.b) {
            c716490Rwq.c = true;
        }
    }

    public final void LLLILZLLLI() {
        if (LLLIIIIL() && this.A != null) {
            String editBottomText = ((IExternalService) AsyncService.Companion.from(IExternalService.class).ensureReady()).publishPrivacyPermissionService().getEditBottomText(LLJLIL());
            TextView textView = this.B;
            if (textView != null) {
                BrandService brandService = BrandService.INSTANCE;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("{social_brand} · ");
                sb.append(editBottomText);
                textView.setText(brandService.getString(StringBuilderCache.release(sb)));
            }
            View view = this.A;
            if (view != null) {
                BrandService brandService2 = BrandService.INSTANCE;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("{social_brand}");
                sb2.append(editBottomText);
                view.setContentDescription(brandService2.getString(StringBuilderCache.release(sb2)));
            }
        }
    }

    public final void LLLJL() {
        LLLJIL();
        C0TQZ.LIZLLL(this.j, LLJLIL());
        if (!LLLILZ()) {
            return;
        }
        if (LLLIIIIL() && (this.f13900X || this.f13901Y)) {
            View view = this.w;
            if (view != null) {
                view.setAlpha(0.34f);
            }
            View view2 = this.i;
            if (view2 != null) {
                view2.setEnabled(false);
                return;
            }
            return;
        }
        if (this.f13900X && !this.f13901Y) {
            View view3 = this.i;
            if (view3 != null) {
                view3.setAlpha(0.34f);
                return;
            }
            return;
        }
        View view4 = this.i;
        if (view4 == null) {
            return;
        }
        view4.setVisibility(8);
    }

    public final void LLLLIILL() {
        View view = this.d;
        if (view == null || this.V.isEmpty()) {
            return;
        }
        if (VideoPublishEditModelExt.LJJLIIIJ(LLJLIL()) && this.W == null) {
            return;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.putAll(this.V);
        View view2 = this.W;
        if (view2 != null) {
            linkedHashMap.put(1, view2);
        }
        linkedHashMap.put(19, view);
        Activity activity = getActivity();
        Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        new C722230SEo((FragmentActivity) activity, linkedHashMap, LLJLIL(), LLJLLL());
    }

    public final void LLLLIILLL() {
        View view;
        LiveData<Boolean> showStatus;
        View view2 = this.d;
        if (view2 != null && !LLJLIL().fromDraft() && LLJLIL().mRestoreType != 2) {
            C680160QfL c680160QfL = this.Q;
            KProperty<?>[] kPropertyArr = v2;
            InterfaceC719000S2d interfaceC719000S2d = (InterfaceC719000S2d) c680160QfL.getValue(this, kPropertyArr[8]);
            if ((interfaceC719000S2d != null && interfaceC719000S2d.Uh()) || (view = this.d) == null || view.getVisibility() != 0 || LLJLIL().isOriginTextMode()) {
                return;
            }
            InterfaceC771570U8i interfaceC771570U8i = (InterfaceC771570U8i) this.R.getValue(this, kPropertyArr[9]);
            if (interfaceC771570U8i != null && (showStatus = interfaceC771570U8i.getShowStatus()) != null && Intrinsics.areEqual(showStatus.getValue(), Boolean.TRUE)) {
                return;
            }
            Lazy<AVEditOptUtil$Companion$avEditOptimizer$2$1> lazy = AVEditOptUtil.LIZ;
            C0L9S.LIZ().LJ(new ALambdaS542S0200000_17(this, view2, BuildConfig.VERSION_CODE));
        }
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(StoryEditBottomBarScene.class, "editModel", "getEditModel()Lcom/ss/android/ugc/aweme/shortvideo/edit/VideoPublishEditModel;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(StoryEditBottomBarScene.class, "staticImageVideoOptMusicLoader", "getStaticImageVideoOptMusicLoader()Lcom/ss/android/ugc/gamora/editor/toolbar/StaticImageVideoAutoMusicLoader;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(StoryEditBottomBarScene.class, "compositeDisposable", "getCompositeDisposable()Lio/reactivex/disposables/CompositeDisposable;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(StoryEditBottomBarScene.class, "editPageEventConsumeComponent", "getEditPageEventConsumeComponent()Lcom/ss/android/ugc/aweme/eventhook/EditPageEventConsumeComponent;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(StoryEditBottomBarScene.class, "editShareApi", "getEditShareApi()Lcom/ss/android/ugc/gamora/editor/share/EditShareApi;", 0);
        Reflection.property1(propertyReference1Impl5);
        PropertyReference1Impl propertyReference1Impl6 = new PropertyReference1Impl(StoryEditBottomBarScene.class, "editNextApi", "getEditNextApi()Lcom/ss/android/ugc/gamora/editor/story/EditNextApi;", 0);
        Reflection.property1(propertyReference1Impl6);
        PropertyReference1Impl propertyReference1Impl7 = new PropertyReference1Impl(StoryEditBottomBarScene.class, "editSlideSlipBottomStickerApi", "getEditSlideSlipBottomStickerApi()Lcom/ss/android/ugc/gamora/editor/effectsticker/EditSlideSlipBottomStickerApi;", 0);
        Reflection.property1(propertyReference1Impl7);
        PropertyReference1Impl propertyReference1Impl8 = new PropertyReference1Impl(StoryEditBottomBarScene.class, "infiniSlideGroupApi", "getInfiniSlideGroupApi()Lcom/ss/android/ugc/gamora/editor/effectsticker/InfiniSlideGroupApi;", 0);
        Reflection.property1(propertyReference1Impl8);
        PropertyReference1Impl propertyReference1Impl9 = new PropertyReference1Impl(StoryEditBottomBarScene.class, "fansInteractionStickerApi", "getFansInteractionStickerApi()Lcom/ss/android/ugc/gamora/editor/sticker/fansinteraction/FansInteractionStickerPanelApi;", 0);
        Reflection.property1(propertyReference1Impl9);
        PropertyReference1Impl propertyReference1Impl10 = new PropertyReference1Impl(StoryEditBottomBarScene.class, "slideEffectGuideApi", "getSlideEffectGuideApi()Lcom/ss/android/ugc/gamora/editor/effectsticker/guide/SlideEffectGuideApi;", 0);
        Reflection.property1(propertyReference1Impl10);
        PropertyReference1Impl propertyReference1Impl11 = new PropertyReference1Impl(StoryEditBottomBarScene.class, "storyTTLComponent", "getStoryTTLComponent()Lcom/ss/android/ugc/gamora/editor/story/IStoryTTLComponent;", 0);
        Reflection.property1(propertyReference1Impl11);
        PropertyReference1Impl propertyReference1Impl12 = new PropertyReference1Impl(StoryEditBottomBarScene.class, "awemeEditPreviewApi", "getAwemeEditPreviewApi()Lcom/ss/android/ugc/gamora/editor/preview/AwemeEditPreviewApi;", 0);
        Reflection.property1(propertyReference1Impl12);
        v2 = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5, propertyReference1Impl6, propertyReference1Impl7, propertyReference1Impl8, propertyReference1Impl9, propertyReference1Impl10, propertyReference1Impl11, propertyReference1Impl12};
    }

    public final int LLLIILIL() {
        EditContextModel editContextModel;
        if (LLLIIIIL()) {
            return R.layout.__res_0x7f0d2ddd;
        }
        if (this.v1) {
            return R.layout.__res_0x7f0d2ddf;
        }
        if (C2268221DjV.LIZ().LJJZ().LIZJ(SchoolCircleBtnType.EDIT, LLJLIL())) {
            return R.layout.__res_0x7f0d2dde;
        }
        if (C750690TQa.LIZ()) {
            if (ABManager.getInstance().getIntValue(true, "creation_edit_diary_bottom_style_v2", 31744, 0) == 1) {
                if (!LLLILZ() && !LLLIIL()) {
                    return R.layout.__res_0x7f0d2ddb;
                }
                return R.layout.__res_0x7f0d2dd8;
            }
            if (C750690TQa.LIZJ()) {
                if (!LLLILZ() && !LLLIIL() && !C0TQZ.LIZ(LLJLIL())) {
                    VideoPublishEditModel videoPublishEditModelLLJLIL = LLJLIL();
                    if (videoPublishEditModelLLJLIL != null && (editContextModel = videoPublishEditModelLLJLIL.getEditContextModel()) != null && editContextModel.getEditPageBottomButtonStyle() == 2) {
                        return R.layout.__res_0x7f0d2dd9;
                    }
                    return R.layout.__res_0x7f0d2ddc;
                }
                return R.layout.__res_0x7f0d2dd9;
            }
            if (C750690TQa.LIZIZ()) {
                if (LLLILZ() || LLLIIL()) {
                    return R.layout.__res_0x7f0d2dd7;
                }
                return R.layout.__res_0x7f0d2dda;
            }
            return R.layout.__res_0x7f0d2dda;
        }
        return R.layout.__res_0x7f0d2dd5;
    }

    public final void LLLL() throws Throwable {
        boolean z;
        View view = this.d;
        if (view == null) {
            return;
        }
        if (!LLJLIL().isTextMode) {
            LLLFF();
        }
        final boolean zLIZJ = C0TQX.LIZJ(LLJLIL(), LLJZIJLIL());
        if (zLIZJ) {
            if (LLLIIIIL()) {
                view.setAlpha(0.34f);
            } else {
                view.setVisibility(8);
            }
            ViewGroup viewGroup = this.b;
            if (viewGroup != null) {
                Iterator<View> it = ViewGroupKt.getChildren(viewGroup).iterator();
                loop0: while (true) {
                    z = false;
                    while (it.hasNext()) {
                        if (it.next().getVisibility() == 0) {
                            z = true;
                        }
                    }
                }
                if (!z) {
                    viewGroup.setVisibility(8);
                }
            }
        } else if (!LLJLIL().isOriginTextMode()) {
            view.setEnabled(true);
        }
        StoryBottomStrongGuideWorker.d.getClass();
        Completable.create(new CompletableOnSubscribe() { // from class: X.0TfP
            @Override // io.reactivex.CompletableOnSubscribe
            public final void subscribe(CompletableEmitter it2) {
                Intrinsics.checkNotNullParameter(it2, "it");
                this.LIZ.LLJZIJLIL().LJI();
                FamiliarGlobalState.LIZ.LIZIZ(this.LIZ.LLJLIL().getEditContextModel().getCreationId(), !zLIZJ);
            }
        }).subscribeOn(Schedulers.io()).subscribe(new Action() { // from class: X.0mKs
            @Override // io.reactivex.functions.Action
            public final void run() {
            }
        }, new AConsumerS116S0100000_29((Function1) AFLambdaS356S0000000_4.get$arr$(656), 154));
    }

    public final void LLLII() {
        QuickPublishBtnConfig quickPublishBtnConfig;
        SaveBtnConfig saveBtnConfig;
        TextView textView;
        ImageView imageView;
        ImageView imageView2;
        ShareBtnConfig shareBtnConfig;
        SaveBtnConfig saveBtnConfig2;
        EditNextBtnConfig nextBtnConfig;
        EditComposerCompat editor;
        EditUiConfig uiConfig;
        EditNextBtnConfig nextBtnConfig2;
        String text;
        CharSequence text2;
        QuickPublishSchoolCircleBtnConfig quickPublishSchoolCircleBtnConfig;
        Lazy<AVEditOptUtil$Companion$avEditOptimizer$2$1> lazy = AVEditOptUtil.LIZ;
        C0L9S.LIZ().LJ(new ALambdaS860S0100000_29(this, 1248));
        this.b = (ViewGroup) findViewById(R.id.pk_);
        this.c = (ViewGroup) findViewById(R.id.wax);
        C0L9S.LIZ().LJ(new ALambdaS860S0100000_29(this, 1249));
        this.d = requireViewById(R.id.sie);
        Activity activity = null;
        if (eK0()) {
            View view = this.d;
            Intrinsics.checkNotNull(view);
            if (view.getVisibility() == 0) {
                view.setAccessibilityTraversalAfter(R.id.vqr);
            }
        }
        View view2 = this.d;
        Intrinsics.checkNotNull(view2);
        EditUiConfigSessionReference editUiConfigSessionReference = LLJLIL().editUiConfig;
        if (editUiConfigSessionReference != null) {
            quickPublishBtnConfig = editUiConfigSessionReference.getQuickPublishBtnConfig();
        } else {
            quickPublishBtnConfig = null;
        }
        View.OnClickListener onClickListenerLLJJJIL = LLJJJIL(quickPublishBtnConfig);
        if (onClickListenerLLJJJIL == null) {
            onClickListenerLLJJJIL = this.H1;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view2, onClickListenerLLJJJIL);
        C05U6.LIZ(this.d);
        this.f = findViewById(R.id.ll_);
        TextView textView2 = (TextView) findViewById(R.id._22t_res_0x7f0abc95);
        this.e = textView2;
        if (textView2 != null) {
            ViewCompat.setAccessibilityDelegate(textView2, new AccessibilityDelegateCompat() { // from class: X.0LxA
                @Override // androidx.core.view.AccessibilityDelegateCompat
                public final void onInitializeAccessibilityNodeInfo(View host, AccessibilityNodeInfoCompat info) {
                    Intrinsics.checkNotNullParameter(host, "host");
                    Intrinsics.checkNotNullParameter(info, "info");
                    super.onInitializeAccessibilityNodeInfo(host, info);
                    info.setClassName(Button.class.getName());
                }
            });
        }
        LLLJIL();
        View viewFindViewById = findViewById(R.id.u___res_0x7f0a8bd7);
        if (viewFindViewById != null) {
            ViewCompat.setAccessibilityDelegate(viewFindViewById, new AccessibilityDelegateCompat() { // from class: X.0LxA
                @Override // androidx.core.view.AccessibilityDelegateCompat
                public final void onInitializeAccessibilityNodeInfo(View host, AccessibilityNodeInfoCompat info) {
                    Intrinsics.checkNotNullParameter(host, "host");
                    Intrinsics.checkNotNullParameter(info, "info");
                    super.onInitializeAccessibilityNodeInfo(host, info);
                    info.setClassName(Button.class.getName());
                }
            });
            C05U6.LIZ(viewFindViewById);
            EditUiConfigSessionReference editUiConfigSessionReference2 = LLJLIL().editUiConfig;
            if (editUiConfigSessionReference2 != null) {
                quickPublishSchoolCircleBtnConfig = editUiConfigSessionReference2.getQuickPublishSchoolCircleBtnConfig();
            } else {
                quickPublishSchoolCircleBtnConfig = null;
            }
            View.OnClickListener onClickListenerLLJJJIL2 = LLJJJIL(quickPublishSchoolCircleBtnConfig);
            if (onClickListenerLLJJJIL2 == null) {
                onClickListenerLLJJJIL2 = this.L1;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindViewById, onClickListenerLLJJJIL2);
        } else {
            viewFindViewById = null;
        }
        this.g = viewFindViewById;
        TextView textView3 = (TextView) findViewById(R.id._22u_res_0x7f0abc96);
        if (textView3 != null) {
            if (C2268221DjV.LIZ().LJJLIIIJLJLI().enableFontScaleModeInCamera()) {
                C2268221DjV.LIZ().LJJLIIIJLJLI().zoomView(textView3, true);
            }
            textView3.setText(((InterfaceC1080070e6U) this.y1.getValue()).LIZLLL());
            TextView textView4 = this.h;
            if (textView4 != null) {
                text2 = textView4.getText();
            } else {
                text2 = null;
            }
            textView3.setContentDescription(text2);
        } else {
            textView3 = null;
        }
        this.h = textView3;
        LLLL();
        this.i = findViewById(R.id.i3i);
        this.j = (DmtTextView) findViewById(R.id.r_v_res_0x7f0a786e);
        View view3 = this.i;
        if (view3 != null) {
            if (LLLIIL()) {
                view3.setVisibility(8);
            }
            EditUiConfigSessionReference editUiConfigSessionReference3 = LLJLIL().editUiConfig;
            if (editUiConfigSessionReference3 != null) {
                nextBtnConfig = editUiConfigSessionReference3.getNextBtnConfig();
            } else {
                nextBtnConfig = null;
            }
            View.OnClickListener onClickListenerLLJJJIL3 = LLJJJIL(nextBtnConfig);
            if (onClickListenerLLJJJIL3 == null) {
                onClickListenerLLJJJIL3 = this.C1;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view3, onClickListenerLLJJJIL3);
            Creation creation = LLJLIL().getCreation();
            if (creation != null && (editor = creation.getEditor()) != null && (uiConfig = editor.getUiConfig()) != null && (nextBtnConfig2 = uiConfig.getNextBtnConfig()) != null && (text = nextBtnConfig2.getText()) != null) {
                view3.setContentDescription(text);
            }
            C0TQZ.LIZLLL(this.j, LLJLIL());
            C05U6.LIZ(view3);
        }
        if (LLLILZ()) {
            this.f13901Y = true;
        }
        LLLJL();
        View viewFindViewById2 = findViewById(R.id.wtb);
        this.o = viewFindViewById2;
        if (viewFindViewById2 != null) {
            EditUiConfigSessionReference editUiConfigSessionReference4 = LLJLIL().editUiConfig;
            if (editUiConfigSessionReference4 != null) {
                saveBtnConfig2 = editUiConfigSessionReference4.getSaveBtnConfig();
            } else {
                saveBtnConfig2 = null;
            }
            View.OnClickListener onClickListenerLLJJJIL4 = LLJJJIL(saveBtnConfig2);
            if (onClickListenerLLJJJIL4 == null) {
                onClickListenerLLJJJIL4 = this.T1;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindViewById2, onClickListenerLLJJJIL4);
            viewFindViewById2.setVisibility(8);
        }
        this.n = findViewById(R.id.wtd);
        this.q = findViewById(R.id.ws_);
        this.p = findViewById(R.id.lb_);
        this.r = findViewById(R.id.x4d);
        View viewFindViewById3 = findViewById(R.id.xwl);
        this.f13902m = viewFindViewById3;
        if (viewFindViewById3 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindViewById3, new ACListenerS42S0100000_4(this, 590));
            viewFindViewById3.setVisibility(8);
        }
        View viewFindViewById4 = findViewById(R.id.lb6);
        this.k = viewFindViewById4;
        if (viewFindViewById4 != null) {
            EditUiConfigSessionReference editUiConfigSessionReference5 = LLJLIL().editUiConfig;
            if (editUiConfigSessionReference5 != null) {
                shareBtnConfig = editUiConfigSessionReference5.getShareBtnConfig();
            } else {
                shareBtnConfig = null;
            }
            View.OnClickListener onClickListenerLLJJJIL5 = LLJJJIL(shareBtnConfig);
            if (onClickListenerLLJJJIL5 == null) {
                onClickListenerLLJJJIL5 = this.b2;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindViewById4, onClickListenerLLJJJIL5);
            if (!eK0()) {
                viewFindViewById4.setVisibility(0);
            } else {
                viewFindViewById4.setVisibility(8);
            }
        }
        View view4 = this.k;
        if (view4 != null && (imageView2 = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view4, R.id.m6h)) != null) {
            imageView2.setImageResource(R.drawable.__res_0x7f082926);
        }
        View view5 = this.p;
        if ((view5 instanceof ImageView) && (imageView = (ImageView) view5) != null) {
            imageView.setImageResource(R.drawable.__res_0x7f082926);
        }
        View view6 = this.k;
        if (view6 != null && (textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view6, R.id.lcl)) != null) {
            textView.setText(R.string.__res_0x7f110e47);
        }
        View view7 = this.k;
        if (view7 != null) {
            C1473905j4.LIZIZ(view7);
        }
        this.l = findViewById(R.id.wst);
        View viewFindViewById5 = findViewById(R.id._270_res_0x7f0abd68);
        if (viewFindViewById5 != null) {
            ViewCompat.setAccessibilityDelegate(viewFindViewById5, new AccessibilityDelegateCompat() { // from class: X.0LxA
                @Override // androidx.core.view.AccessibilityDelegateCompat
                public final void onInitializeAccessibilityNodeInfo(View host, AccessibilityNodeInfoCompat info) {
                    Intrinsics.checkNotNullParameter(host, "host");
                    Intrinsics.checkNotNullParameter(info, "info");
                    super.onInitializeAccessibilityNodeInfo(host, info);
                    info.setClassName(Button.class.getName());
                }
            });
        }
        View view8 = this.l;
        if (view8 != null) {
            EditUiConfigSessionReference editUiConfigSessionReference6 = LLJLIL().editUiConfig;
            if (editUiConfigSessionReference6 != null) {
                saveBtnConfig = editUiConfigSessionReference6.getSaveBtnConfig();
            } else {
                saveBtnConfig = null;
            }
            View.OnClickListener onClickListenerLLJJJIL6 = LLJJJIL(saveBtnConfig);
            if (onClickListenerLLJJJIL6 == null) {
                onClickListenerLLJJJIL6 = this.V1;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view8, onClickListenerLLJJJIL6);
            view8.setVisibility(8);
        }
        if (StudioCreateCameraSpecificationsRecord.LIZ()) {
            int i = C2276541Dwv.LIZ;
            Scene parentScene = getParentScene();
            if (parentScene != null) {
                activity = parentScene.getActivity();
            }
            if (!C2276541Dwv.LIZLLL(activity)) {
                ViewExtensionFunctionsKt.setMargin(this.c, -1, -1, -1, 0);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:109:0x023b  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x03f1  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00ab  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LLLJIL() {
        /*
            Method dump skipped, instructions count: 1023
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.gamora.editor.toolbar.StoryEditBottomBarScene.LLLJIL():void");
    }

    @Subscribe
    public final void onPublishStory(C1396530mKu event) {
        Intrinsics.checkNotNullParameter(event, "event");
        Activity activity = getActivity();
        if (activity != null && activity.isFinishing()) {
        } else {
            throw null;
        }
    }

    public final void LLJJIJIL(boolean z) {
        float f;
        if (z) {
            f = 1.0f;
        } else {
            f = 0.34f;
        }
        View view = this.d;
        if (view != null) {
            view.setAlpha(f);
        }
        View view2 = this.d;
        if (view2 != null) {
            view2.setEnabled(z);
        }
        View view3 = this.i;
        if (view3 != null) {
            view3.setAlpha(f);
        }
        DmtTextView dmtTextView = this.j;
        if (dmtTextView != null) {
            dmtTextView.setAlpha(f);
        }
        View view4 = this.i;
        if (view4 != null) {
            view4.setEnabled(z);
        }
        LLLJL();
    }

    public final Drawable LLJJJ(String str) {
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(0);
        gradientDrawable.setCornerRadius(TypedValue.applyDimension(1, 12, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        gradientDrawable.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(str));
        return gradientDrawable;
    }

    public final void LLLILZJ(boolean z) {
        if (z) {
            SmartImageView smartImageView = this.u;
            if (smartImageView != null) {
                LLLIZZ(R.drawable.__res_0x7f080715, smartImageView, "", null);
            }
            TextView textView = this.v;
            if (textView != null) {
                textView.setVisibility(8);
            }
            TextView textView2 = this.z;
            if (textView2 != null) {
                textView2.setVisibility(8);
                return;
            }
            return;
        }
        SmartImageView smartImageView2 = this.u;
        if (smartImageView2 != null) {
            LLLIZZ(R.drawable.__res_0x7f083312, smartImageView2, C303100zi.LIZ(), null);
        }
        TextView textView3 = this.v;
        if (textView3 != null) {
            textView3.setVisibility(0);
        }
        TextView textView4 = this.z;
        if (textView4 == null) {
            return;
        }
        textView4.setVisibility(0);
    }

    @Override // com.bytedance.scene.Scene
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Activity activity = getActivity();
        Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        Intrinsics.checkNotNullExpressionValue(C680400Qfj.LIZIZ(this, (ComponentActivity) activity, SceneExtensionsKt.LJ(this)).LIZ(EditMusicViewModel.class), "get(...)");
        C428370GkC.LIZIZ(this);
        this.v1 = C0TQX.LIZIZ(LLJLIL());
    }

    @Subscribe
    public final void onSignatureUpdateComplete(C1396490mKq event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (event.LIZ) {
            LLJLLIL().lk1();
            LLJLLIL().c11();
        } else {
            CreativeStyleToastFactory.LIZJ(getActivity(), event.LIZIZ);
        }
    }

    public final View.OnClickListener LLJJJIL(BasicButtonConfig basicButtonConfig) {
        BtnAction action;
        if (basicButtonConfig == null || (action = basicButtonConfig.getAction()) == null) {
            return null;
        }
        switch (C1396540mKv.LIZ[action.ordinal()]) {
            case -1:
                return null;
            case 0:
            default:
                throw new NoWhenBranchMatchedException();
            case 1:
                return this.C1;
            case 2:
                return this.P1;
            case 3:
                return this.H1;
            case 4:
                return this.T1;
            case 5:
                return this.V1;
            case 6:
                return this.b2;
            case 7:
                return this.L1;
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onAnimBottom(C0SMT event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (event.LIZ) {
            View viewFindViewById = findViewById(R.id.wvz);
            TranslateAnimation translateAnimation = new TranslateAnimation(1, 0.0f, 1, 0.0f, 1, 1.2f, 1, 0.0f);
            translateAnimation.setDuration(400L);
            translateAnimation.setStartOffset(50L);
            translateAnimation.setFillAfter(true);
            translateAnimation.setInterpolator(new InterpolatorC729390ScY(4.0f));
            if (viewFindViewById != null) {
                viewFindViewById.startAnimation(translateAnimation);
                return;
            }
            return;
        }
        View viewFindViewById2 = findViewById(R.id.wvz);
        TranslateAnimation translateAnimation2 = new TranslateAnimation(1, 0.0f, 1, 0.0f, 1, 0.0f, 1, 1.2f);
        translateAnimation2.setDuration(500L);
        translateAnimation2.setFillAfter(true);
        translateAnimation2.setInterpolator(new InterpolatorC729390ScY(4.0f));
        if (viewFindViewById2 == null) {
            return;
        }
        viewFindViewById2.startAnimation(translateAnimation2);
    }

    @Subscribe
    public final void onAvatarUploadComplete(C748490THo event) throws JSONException {
        Intrinsics.checkNotNullParameter(event, "event");
        if (event.LIZ) {
            VideoPublishEditModelExt.LJJLI(LLJLIL(), event.LIZIZ);
            LLJLLIL().lk1();
            LLJLLIL().c11();
        } else if (TextUtils.isEmpty(event.LIZJ)) {
            CreativeStyleToastFactory.LIZJ(getActivity(), getString(R.string.__res_0x7f110830));
        } else {
            CreativeStyleToastFactory.LIZJ(getActivity(), event.LIZJ);
        }
    }

    public final void LLJJIJIIJIL(boolean z) {
        float f;
        if (z) {
            f = 1.0f;
        } else {
            f = 0.34f;
        }
        View view = this.d;
        if (view != null) {
            view.setAlpha(f);
        }
        View view2 = this.g;
        if (view2 != null) {
            view2.setAlpha(f);
        }
        View view3 = this.i;
        if (view3 != null) {
            view3.setAlpha(f);
        }
        View view4 = this.o;
        if (view4 != null) {
            view4.setAlpha(f);
        }
        View view5 = this.k;
        if (view5 != null) {
            view5.setAlpha(f);
        }
        View view6 = this.d;
        if (view6 != null) {
            view6.setEnabled(z);
        }
        View view7 = this.g;
        if (view7 != null) {
            view7.setEnabled(z);
        }
        View view8 = this.i;
        if (view8 != null) {
            view8.setEnabled(z);
        }
        View view9 = this.o;
        if (view9 != null) {
            view9.setEnabled(z);
        }
        View view10 = this.k;
        if (view10 != null) {
            view10.setEnabled(z);
        }
        TextView textView = this.e;
        if (textView != null) {
            textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), R.color.__res_0x7f061be9));
        }
        View view11 = this.d;
        if (view11 != null) {
            view11.setBackgroundDrawable(getResources().getDrawable(R.drawable.__res_0x7f080598));
        }
        View view12 = this.g;
        if (view12 != null) {
            view12.setBackgroundDrawable(getResources().getDrawable(R.drawable.__res_0x7f080598));
        }
        if (z) {
            View view13 = this.i;
            if (view13 != null) {
                view13.setBackgroundDrawable(getResources().getDrawable(R.drawable.__res_0x7f08059b));
                return;
            }
            return;
        }
        View view14 = this.i;
        if (view14 == null) {
            return;
        }
        view14.setBackgroundDrawable(getResources().getDrawable(R.drawable.__res_0x7f080598));
    }

    /* JADX WARN: Type inference failed for: r0v60, types: [X.0Rwq] */
    /* JADX WARN: Type inference failed for: r0v61, types: [X.0TAk] */
    /* JADX WARN: Type inference failed for: r0v62, types: [com.ss.android.ugc.gamora.editor.toolbar.StoryEditBottomBarScene$quickPublishSchoolCircleAction$1] */
    /* JADX WARN: Type inference failed for: r0v63, types: [X.0Rwo] */
    /* JADX WARN: Type inference failed for: r0v64, types: [com.ss.android.ugc.gamora.editor.toolbar.StoryEditBottomBarScene$saveLocalListener$1] */
    /* JADX WARN: Type inference failed for: r0v65, types: [X.0Rwk] */
    /* JADX WARN: Type inference failed for: r0v66, types: [X.0GsD] */
    /* JADX WARN: Type inference failed for: r0v67, types: [X.0Rwl] */
    /* JADX WARN: Type inference failed for: r0v69, types: [com.ss.android.ugc.gamora.editor.toolbar.StoryEditBottomBarScene$bottomPermissionBtnListener$1] */
    public StoryEditBottomBarScene(ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.E = C2276541Dwv.LIZIZ();
        this.F = C2276541Dwv.LIZJ();
        this.G = C2276541Dwv.LIZ();
        this.H = C423810Gcq.LIZ(55.0d);
        this.I = C423810Gcq.LIZ(43.0d);
        this.f13898J = C680170QfM.LIZ(diContainer, VideoPublishEditModel.class);
        C680170QfM.LIZIZ(diContainer, StaticImageVideoAutoMusicLoader.class);
        C680170QfM.LIZIZ(diContainer, CompositeDisposable.class);
        C680170QfM.LIZIZ(diContainer, C715840Rvn.class);
        this.K = C680170QfM.LIZIZ(diContainer, InterfaceC716500Rwr.class);
        this.L = C680170QfM.LIZIZ(diContainer, InterfaceC716480Rwp.class);
        this.M = C680170QfM.LIZIZ(diContainer, EditSlideSlipBottomStickerApi.class);
        this.N = C680170QfM.LIZIZ(diContainer, C0U8H.class);
        this.f13899O = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 1250));
        this.P = GamoraAlsExtKt.LIZ(this, InterfaceC716520Rwt.class);
        this.Q = C680170QfM.LIZIZ(diContainer, InterfaceC719000S2d.class);
        this.R = C680170QfM.LIZIZ(diContainer, InterfaceC771570U8i.class);
        this.S = C680170QfM.LIZIZ(diContainer, C0TJM.class);
        KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(EditToolbarViewModel.class);
        this.T = LazyKt__LazyJVMKt.lazy(new ALambdaS303S0300000_29(this, orCreateKotlinClass, orCreateKotlinClass, 47));
        this.U = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 1161));
        this.V = new LinkedHashMap();
        this.H0 = -1L;
        this.L0 = LazyKt__LazyJVMKt.lazy(AFLambdaS327S0000000_29.get$arr$(CameraPositionConfigMaxFrameSize.DEFAULT));
        this.V0 = C680170QfM.LIZ(diContainer, InterfaceC716300RwX.class);
        this.b1 = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 1049));
        this.g1 = GamoraAlsExtKt.LIZIZ(this, C0S3S.class);
        this.p1 = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) AFLambdaS309S0000000_12.get$arr$(553));
        this.u1 = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 1162));
        this.x1 = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 1047));
        this.y1 = LazyKt__LazyJVMKt.lazy(AFLambdaS316S0000000_18.get$arr$(912));
        this.C1 = new AbstractViewOnClickListenerC1386620m4v() { // from class: X.0Rwq
            @Override // X.AbstractViewOnClickListenerC1386620m4v
            public final boolean LIZIZ() {
                return true;
            }

            @Override // X.AbstractViewOnClickListenerC1386620m4v
            public final void LIZ() {
                EditToolbarViewModel editToolbarViewModelLLJLLL = this.e.LLJLLL();
                if (editToolbarViewModelLLJLLL != null && !editToolbarViewModelLLJLLL.c3()) {
                    return;
                }
                EditToolbarViewModel editToolbarViewModelLLJLLL2 = this.e.LLJLLL();
                if (editToolbarViewModelLLJLLL2 != null) {
                    editToolbarViewModelLLJLLL2.rg();
                }
                StoryEditBottomBarScene storyEditBottomBarScene = this.e;
                InterfaceC716480Rwp interfaceC716480Rwp = (InterfaceC716480Rwp) storyEditBottomBarScene.L.getValue(storyEditBottomBarScene, StoryEditBottomBarScene.v2[5]);
                if (interfaceC716480Rwp != null) {
                    interfaceC716480Rwp.we0(null, this.e.f13900X);
                }
            }

            {
                super(2000L);
            }
        };
        this.H1 = new AbstractViewOnClickListenerC693200R0x() { // from class: X.0TAk
            @Override // X.AbstractViewOnClickListenerC693200R0x
            public final boolean LIZIZ() {
                return true;
            }

            {
                super(1000L);
            }

            @Override // X.AbstractViewOnClickListenerC693200R0x
            public final void LIZ(View view) throws NumberFormatException {
                EditToolbarViewModel editToolbarViewModelLLJLLL = this.d.LLJLLL();
                if (editToolbarViewModelLLJLLL != null && !editToolbarViewModelLLJLLL.c3()) {
                    return;
                }
                EditToolbarViewModel editToolbarViewModelLLJLLL2 = this.d.LLJLLL();
                if (editToolbarViewModelLLJLLL2 != null) {
                    editToolbarViewModelLLJLLL2.rg();
                }
                long jLJJJJZI = VideoPublishEditModelExt.LJJJJZI(this.d.LLJLIL(), 0, 0, System.currentTimeMillis());
                if (CreativeLoginDSLKt.LJFF()) {
                    if (FriendsDailyStoryPermissionChange.INSTANCE.isOpen()) {
                        C747830TFa.LIZ(C0TSO.LIZ(false));
                        this.d.LLJLIL().getQuickStoryModel().setPermissionRefactor(1);
                        QuickStoryModel quickStoryModel = this.d.LLJLIL().getQuickStoryModel();
                        Intrinsics.checkNotNullExpressionValue(quickStoryModel, "getQuickStoryModel(...)");
                        C748930TJg.LJIIJJI(C0TSO.LIZ(false), new C1FTD(AwemePermissionModifierTag.OLD_EDIT_BOTTOM_STORY_PUBLISH, C0TDB.LJIILIIL(this.d.LLJLIL()).LIZ, C535410KsS.LIZ("story_edit_bottom_bar_scene")), quickStoryModel);
                        VideoPublishEditModel videoPublishEditModelLLJLIL = this.d.LLJLIL();
                        EditPermissionModel editPermissionModel = videoPublishEditModelLLJLIL.getEditPermissionModel();
                        if (editPermissionModel != null) {
                            C748930TJg.LJIIJ(C0TSO.LIZ(false), new C1FTD(AwemePermissionModifierTag.OLD_EDIT_BOTTOM_STORY_PUBLISH_ATTACH, C0TDB.LJIILIIL(videoPublishEditModelLLJLIL).LIZ, null), editPermissionModel);
                        }
                        if (!AssembleAdvancedSettingsWhenPublish.LIZ()) {
                            this.d.LLJLIL().getQuickStoryModel().setDownloadType("3");
                            this.d.LLJLIL().getQuickStoryModel().setItemShare(ProfileManager.VERSION);
                            this.d.LLJLIL().getQuickStoryModel().setItemDuet(ProfileManager.VERSION);
                            EditPermissionModel editPermissionModel2 = this.d.LLJLIL().getEditPermissionModel();
                            if (editPermissionModel2 != null) {
                                editPermissionModel2.setDownloadType("3");
                            }
                            EditPermissionModel editPermissionModel3 = this.d.LLJLIL().getEditPermissionModel();
                            if (editPermissionModel3 != null) {
                                editPermissionModel3.setShareToDailyType(ProfileManager.VERSION);
                            }
                            EditPermissionModel editPermissionModel4 = this.d.LLJLIL().getEditPermissionModel();
                            if (editPermissionModel4 != null) {
                                editPermissionModel4.setDuetType(ProfileManager.VERSION);
                            }
                        }
                    } else {
                        this.d.LLJLIL().getQuickStoryModel().setPermissionRefactor(1);
                        C747830TFa.LIZ(C0TSO.LIZ(false));
                        VideoPublishEditModel videoPublishEditModelLLJLIL2 = this.d.LLJLIL();
                        EditPermissionModel editPermissionModel5 = videoPublishEditModelLLJLIL2.getEditPermissionModel();
                        if (editPermissionModel5 != null) {
                            C748930TJg.LJIIJ(C0TSO.LIZ(false), new C1FTD(AwemePermissionModifierTag.OLD_EDIT_BOTTOM_STORY_PUBLISH, C0TDB.LJIILIIL(videoPublishEditModelLLJLIL2).LIZ, null), editPermissionModel5);
                        }
                        EditPermissionModel editPermissionModel6 = this.d.LLJLIL().getEditPermissionModel();
                        if (editPermissionModel6 != null) {
                            editPermissionModel6.setDownloadType("3");
                        }
                        EditPermissionModel editPermissionModel7 = this.d.LLJLIL().getEditPermissionModel();
                        if (editPermissionModel7 != null) {
                            editPermissionModel7.setShareToDailyType(ProfileManager.VERSION);
                        }
                        EditPermissionModel editPermissionModel8 = this.d.LLJLIL().getEditPermissionModel();
                        if (editPermissionModel8 != null) {
                            editPermissionModel8.setDuetType(ProfileManager.VERSION);
                        }
                    }
                    QuickStoryModel quickStoryModel2 = this.d.LLJLIL().getQuickStoryModel();
                    if (quickStoryModel2 != null) {
                        quickStoryModel2.setFriendPanel(1);
                    }
                    QuickStoryModel quickStoryModel3 = this.d.LLJLIL().getQuickStoryModel();
                    if (quickStoryModel3 != null) {
                        quickStoryModel3.set24Story(Boolean.TRUE);
                    }
                    Lazy lazy = StoryPublishPermissionChecker.LIZ;
                    String creationId = this.d.LLJLIL().getEditContextModel().getCreationId();
                    if (creationId == null) {
                        creationId = "";
                    }
                    int iLIZ = C0TSO.LIZ(false);
                    EditPermissionModel editPermissionModel9 = this.d.LLJLIL().getEditPermissionModel();
                    Intrinsics.checkNotNullExpressionValue(editPermissionModel9, "getEditPermissionModel(...)");
                    StoryPublishPermissionChecker.LIZJ(iLIZ, C748930TJg.LJ(new C745360T5n(AwemePermissionDependScene.STORY_PUBLISH_CHECK, C0TDB.LJIILIIL(this.d.LLJLIL()).LIZ), editPermissionModel9), creationId, new ArrayList());
                }
                StoryEditBottomBarScene storyEditBottomBarScene = this.d;
                InterfaceC716480Rwp interfaceC716480Rwp = (InterfaceC716480Rwp) storyEditBottomBarScene.L.getValue(storyEditBottomBarScene, StoryEditBottomBarScene.v2[5]);
                if (interfaceC716480Rwp != null) {
                    interfaceC716480Rwp.lz0(jLJJJJZI, null, true);
                }
            }
        };
        this.L1 = new AbstractViewOnClickListenerC693200R0x() { // from class: com.ss.android.ugc.gamora.editor.toolbar.StoryEditBottomBarScene$quickPublishSchoolCircleAction$1
            @Override // X.AbstractViewOnClickListenerC693200R0x
            public final boolean LIZIZ() {
                return true;
            }

            {
                super(1000L);
            }

            @Override // X.AbstractViewOnClickListenerC693200R0x
            public final void LIZ(View view) {
                C430850GoC.LIZ(this.d.getActivity(), new EditModelPublishData(this.d.LLJLIL()), new ALambdaS542S0200000_17(view, this.d, 120));
            }
        };
        this.P1 = new AbstractViewOnClickListenerC693200R0x() { // from class: X.0Rwo
            @Override // X.AbstractViewOnClickListenerC693200R0x
            public final boolean LIZIZ() {
                return true;
            }

            {
                super(1000L);
            }

            @Override // X.AbstractViewOnClickListenerC693200R0x
            public final void LIZ(View view) {
                EditToolbarViewModel editToolbarViewModelLLJLLL = this.d.LLJLLL();
                if (editToolbarViewModelLLJLLL != null && !editToolbarViewModelLLJLLL.c3()) {
                    return;
                }
                EditToolbarViewModel editToolbarViewModelLLJLLL2 = this.d.LLJLLL();
                if (editToolbarViewModelLLJLLL2 != null) {
                    editToolbarViewModelLLJLLL2.rg();
                }
                long jLJJJJZI = VideoPublishEditModelExt.LJJJJZI(this.d.LLJLIL(), 0, 0, System.currentTimeMillis());
                if (this.d.LLJLIL().hasLegalChapter()) {
                    CreativeStyleToastFactory.LIZJ(this.d.getActivity(), ISocialBrandService.DefaultImpls.replaceBrand$default(IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).socialBrandService(), R.string.__res_0x7f111198, (Map) null, 2, (Object) null));
                    return;
                }
                EditContextModel editContextModel = this.d.LLJLIL().getEditContextModel();
                if (editContextModel != null) {
                    editContextModel.setResetBizContext(Boolean.FALSE);
                }
                StoryEditBottomBarScene storyEditBottomBarScene = this.d;
                InterfaceC716480Rwp interfaceC716480Rwp = (InterfaceC716480Rwp) storyEditBottomBarScene.L.getValue(storyEditBottomBarScene, StoryEditBottomBarScene.v2[5]);
                if (interfaceC716480Rwp != null) {
                    interfaceC716480Rwp.lz0(jLJJJJZI, null, false);
                }
            }
        };
        this.T1 = new AbstractViewOnClickListenerC1395280mIt() { // from class: com.ss.android.ugc.gamora.editor.toolbar.StoryEditBottomBarScene$saveLocalListener$1
            {
                super(1000, 2);
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // X.AbstractViewOnClickListenerC1395280mIt
            public final void LIZ(View v) {
                boolean zIsLogin;
                T t2;
                int i;
                Pair pair;
                InterfaceC497690JWy accountService;
                Intrinsics.checkNotNullParameter(v, "v");
                StoryEditBottomBarScene storyEditBottomBarScene = this.f;
                InterfaceC765020Tsv interfaceC765020TsvLIZ = C2268221DjV.LIZ();
                if (interfaceC765020TsvLIZ != null && (accountService = interfaceC765020TsvLIZ.getAccountService()) != null) {
                    zIsLogin = accountService.isLogin();
                } else {
                    zIsLogin = false;
                }
                C420420GTt c420420GTt = new C420420GTt(zIsLogin);
                T t3 = 0;
                if (!zIsLogin) {
                    C430840GoB c430840GoB = new C430840GoB();
                    c430840GoB.LIZ.putString("shoot_way", storyEditBottomBarScene.LLJLIL().getEditReportModel().getShootWay());
                    c430840GoB.LIZ.putString("content_source", VideoEditPageMobHelper.LJII(storyEditBottomBarScene.LLJLIL()));
                    c430840GoB.LIZ.putString("content_type", VideoEditPageMobHelper.LJIIIIZZ(storyEditBottomBarScene.LLJLIL()));
                    CreativeLoginDSLKt.LIZJ(CreativeLoginDSLKt.LJ(c420420GTt, new C430240GnD(storyEditBottomBarScene.getActivity(), "video_edit_page", "save_local", c430840GoB.LIZ)), new ALambdaS848S0100000_17(storyEditBottomBarScene, 1048));
                    t2 = Unit.INSTANCE;
                } else {
                    t2 = 0;
                }
                c420420GTt.LIZJ = t2;
                if (zIsLogin) {
                    if (Intrinsics.areEqual(v, storyEditBottomBarScene.x) && SimplePublisherBottomRightBtn.LIZ()) {
                        i = 9;
                    } else {
                        i = 6;
                    }
                    Pair pair2 = (Pair) storyEditBottomBarScene.LLJLLIL().Xf().getValue();
                    if ((pair2 != null && ((Boolean) pair2.getFirst()).booleanValue()) || ((pair = (Pair) storyEditBottomBarScene.LLJLLIL().cJ0().getValue()) != null && ((Boolean) pair.getFirst()).booleanValue())) {
                        Pair pair3 = (Pair) storyEditBottomBarScene.LLJLLIL().cJ0().getValue();
                        if (pair3 == null || !((Boolean) pair3.getFirst()).booleanValue()) {
                            CreativeStyleToastFactory.LIZJ(storyEditBottomBarScene.getActivity(), "保存中");
                        }
                    } else {
                        storyEditBottomBarScene.LLJLIL().setQuickSaveType(i);
                        if (storyEditBottomBarScene.LLJLIL().isImageEditMode()) {
                            storyEditBottomBarScene.LLJLLL().Hx0(29, null);
                        } else {
                            storyEditBottomBarScene.LLJLLIL().vT0(null);
                        }
                    }
                    t3 = Unit.INSTANCE;
                }
                c420420GTt.LIZIZ = t3;
            }
        };
        this.V1 = new AbstractViewOnClickListenerC693200R0x() { // from class: X.0Rwk
            {
                super(1000L);
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // X.AbstractViewOnClickListenerC693200R0x
            public final void LIZ(View view) {
                boolean zIsLogin;
                T t2;
                InterfaceC497690JWy accountService;
                StoryEditBottomBarScene storyEditBottomBarScene = this.d;
                storyEditBottomBarScene.getClass();
                InterfaceC765020Tsv interfaceC765020TsvLIZ = C2268221DjV.LIZ();
                if (interfaceC765020TsvLIZ != null && (accountService = interfaceC765020TsvLIZ.getAccountService()) != null) {
                    zIsLogin = accountService.isLogin();
                } else {
                    zIsLogin = false;
                }
                C420420GTt c420420GTt = new C420420GTt(zIsLogin);
                T t3 = 0;
                if (!zIsLogin) {
                    C430840GoB c430840GoB = new C430840GoB();
                    c430840GoB.LIZ.putString("shoot_way", storyEditBottomBarScene.LLJLIL().getEditReportModel().getShootWay());
                    c430840GoB.LIZ.putString("content_source", VideoEditPageMobHelper.LJII(storyEditBottomBarScene.LLJLIL()));
                    c430840GoB.LIZ.putString("content_type", VideoEditPageMobHelper.LJIIIIZZ(storyEditBottomBarScene.LLJLIL()));
                    CreativeLoginDSLKt.LJ(c420420GTt, new C430240GnD(storyEditBottomBarScene.getActivity(), "video_edit_page", "save_draft", c430840GoB.LIZ));
                    t2 = Unit.INSTANCE;
                } else {
                    t2 = 0;
                }
                c420420GTt.LIZJ = t2;
                if (zIsLogin) {
                    if (storyEditBottomBarScene.LLJLIL().isImageEditMode()) {
                        storyEditBottomBarScene.LLJLLL().Hx0(28, null);
                    } else {
                        InterfaceC716520Rwt interfaceC716520RwtLLJLLIL = storyEditBottomBarScene.LLJLLIL();
                        if (interfaceC716520RwtLLJLLIL != null) {
                            interfaceC716520RwtLLJLLIL.fv(null);
                        }
                    }
                    t3 = Unit.INSTANCE;
                }
                c420420GTt.LIZIZ = t3;
            }
        };
        this.b2 = new AbstractViewOnClickListenerC693200R0x() { // from class: X.0GsD
            {
                super(1000L);
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // X.AbstractViewOnClickListenerC693200R0x
            public final void LIZ(View view) {
                boolean zIsLogin;
                T t2;
                InterfaceC497690JWy accountService;
                StoryEditBottomBarScene storyEditBottomBarScene = this.d;
                InterfaceC765020Tsv interfaceC765020TsvLIZ = C2268221DjV.LIZ();
                if (interfaceC765020TsvLIZ != null && (accountService = interfaceC765020TsvLIZ.getAccountService()) != null) {
                    zIsLogin = accountService.isLogin();
                } else {
                    zIsLogin = false;
                }
                C420420GTt c420420GTt = new C420420GTt(zIsLogin);
                T t3 = 0;
                if (!zIsLogin) {
                    C430840GoB c430840GoB = new C430840GoB();
                    c430840GoB.LIZ.putString("shoot_way", storyEditBottomBarScene.LLJLIL().getEditReportModel().getShootWay());
                    c430840GoB.LIZ.putString("content_source", VideoEditPageMobHelper.LJII(storyEditBottomBarScene.LLJLIL()));
                    c430840GoB.LIZ.putString("content_type", VideoEditPageMobHelper.LJIIIIZZ(storyEditBottomBarScene.LLJLIL()));
                    CreativeLoginDSLKt.LJ(c420420GTt, new C430240GnD(storyEditBottomBarScene.getActivity(), "video_edit_page", "share_btn", c430840GoB.LIZ));
                    t2 = Unit.INSTANCE;
                } else {
                    t2 = 0;
                }
                c420420GTt.LIZJ = t2;
                if (zIsLogin) {
                    InterfaceC716500Rwr interfaceC716500Rwr = (InterfaceC716500Rwr) storyEditBottomBarScene.K.getValue(storyEditBottomBarScene, StoryEditBottomBarScene.v2[4]);
                    if (interfaceC716500Rwr != null) {
                        interfaceC716500Rwr.LLIILII(false);
                    }
                    t3 = Unit.INSTANCE;
                }
                c420420GTt.LIZIZ = t3;
            }
        };
        this.g2 = new AbstractViewOnClickListenerC693200R0x() { // from class: X.0Rwl
            @Override // X.AbstractViewOnClickListenerC693200R0x
            public final boolean LIZIZ() {
                return true;
            }

            {
                super(100L);
            }

            @Override // X.AbstractViewOnClickListenerC693200R0x
            public final void LIZ(View view) {
                VideoEditPageMobHelper.LJJL(this.d.LLJLIL(), "down_btn");
                this.d.LLJLLIL().Lq(false, this.d.C);
            }
        };
        this.p2 = new ACListenerS46S0100000_9(this, 57);
        this.u2 = new AbstractViewOnClickListenerC693200R0x() { // from class: com.ss.android.ugc.gamora.editor.toolbar.StoryEditBottomBarScene$bottomPermissionBtnListener$1
            @Override // X.AbstractViewOnClickListenerC693200R0x
            public final boolean LIZIZ() {
                return true;
            }

            {
                super(1000L);
            }

            @Override // X.AbstractViewOnClickListenerC693200R0x
            public final void LIZ(View view) {
                FragmentActivity fragmentActivityLIZ = SceneExtensionsKt.LIZ(this.d);
                if (fragmentActivityLIZ != null) {
                    StoryEditBottomBarScene storyEditBottomBarScene = this.d;
                    if (storyEditBottomBarScene.P0 == null) {
                        storyEditBottomBarScene.P0 = new EditPermissionModule(fragmentActivityLIZ, storyEditBottomBarScene.LLJLIL());
                    }
                    EditPermissionModule editPermissionModule = storyEditBottomBarScene.P0;
                    if (editPermissionModule != null) {
                        editPermissionModule.LIZLLL(new C0TAY() { // from class: X.0Tz7
                            @Override // X.C0TAY
                            public final void LIZ() {
                            }

                            @Override // X.C0TAY
                            public final void LIZIZ() {
                            }
                        }, null, new ALambdaS849S0100000_18(storyEditBottomBarScene, 960));
                    }
                    CreativeMonitorExperiment.LJ("click_edit_page_bottom_setting");
                    CreativeMonitorExperiment.LJII("click_privacy_setting", new ALambdaS893S0100000_9(storyEditBottomBarScene, 1076));
                }
            }
        };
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
        MutableLiveData mutableLiveDataWC0;
        LiveData<Boolean> showStatus;
        LiveData<Boolean> showStatus2;
        InterfaceC716300RwX interfaceC716300RwX;
        MutableLiveData mutableLiveDataYO0;
        InterfaceC716300RwX interfaceC716300RwX2;
        MutableLiveData mutableLiveDataUo;
        InterfaceC716300RwX interfaceC716300RwX3;
        MutableLiveData mutableLiveDataCH0;
        DmtTextView dmtTextView;
        EditNextBtnConfig nextBtnConfig;
        String text;
        EditNextBtnConfig nextBtnConfig2;
        Typeface typefaceCreate;
        SaveBtnConfig saveBtnConfig;
        QuickPublishBtnConfig quickPublishBtnConfig;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        if (LLLIIIIL()) {
            StoryBottomStrongGuideWorker.d.getClass();
            View viewRequireViewById = requireViewById(R.id.sie);
            this.d = viewRequireViewById;
            int i = Build.VERSION.SDK_INT;
            Intrinsics.checkNotNull(viewRequireViewById);
            if (viewRequireViewById.getVisibility() == 0) {
                viewRequireViewById.setAccessibilityTraversalAfter(R.id.vqr);
            }
            View viewRequireViewById2 = requireViewById(R.id.ll_);
            this.f = viewRequireViewById2;
            Intrinsics.checkNotNull(viewRequireViewById2, "null cannot be cast to non-null type com.bytedance.lighten.loader.SmartImageView");
            String stringValue = SettingsManager.getInstance().getStringValue("moment_mini_publish_publish_image", "");
            Intrinsics.checkNotNullExpressionValue(stringValue, "getStringValue(...)");
            LLLIZZ(R.drawable.__res_0x7f082a1f, (SmartImageView) viewRequireViewById2, stringValue, null);
            View view2 = this.d;
            if (view2 != null) {
                String string = BrandService.INSTANCE.getString("发{social_brand}");
                C1473905j4.LIZJ(view2, string, string);
                EditUiConfigSessionReference editUiConfigSessionReference = LLJLIL().editUiConfig;
                if (editUiConfigSessionReference != null) {
                    quickPublishBtnConfig = editUiConfigSessionReference.getQuickPublishBtnConfig();
                } else {
                    quickPublishBtnConfig = null;
                }
                View.OnClickListener onClickListenerLLJJJIL = LLJJJIL(quickPublishBtnConfig);
                if (onClickListenerLLJJJIL == null) {
                    onClickListenerLLJJJIL = this.H1;
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view2, onClickListenerLLJJJIL);
                VideoPublishEditModel videoPublishEditModelLLJLIL = LLJLIL();
                LLLFF();
                if (C0TQX.LIZJ(videoPublishEditModelLLJLIL, LLJZIJLIL())) {
                    view2.setAlpha(0.34f);
                    this.D = true;
                    View view3 = this.d;
                    if (view3 != null) {
                        view3.setEnabled(false);
                    }
                } else {
                    View view4 = this.d;
                    if (view4 != null) {
                        view4.setEnabled(true);
                    }
                }
                LLLJIL();
            }
            this.s = findViewById(R.id.lnf);
            View viewFindViewById = findViewById(R.id.m8c);
            this.f13903t = viewFindViewById;
            if (viewFindViewById != null) {
                viewFindViewById.setBackground(LLJJJ(MomentStylePublisherBottomButtonColor.LIZ().LIZ()));
            }
            this.v = (TextView) findViewById(R.id.tv_left_text);
            this.u = (SmartImageView) findViewById(R.id.iv_left_icon);
            this.w = findViewById(R.id.r5__res_0x7f0a77b1);
            View viewFindViewById2 = findViewById(R.id.nf__res_0x7f0a5a76);
            this.x = viewFindViewById2;
            if (viewFindViewById2 != null) {
                viewFindViewById2.setBackground(LLJJJ(MomentStylePublisherBottomButtonColor.LIZ().LIZJ()));
            }
            this.z = (TextView) findViewById(R.id.tv_right_text);
            this.y = (SmartImageView) findViewById(R.id.iv_right_icon);
            C680160QfL c680160QfL = this.M;
            KProperty<?>[] kPropertyArr = v2;
            if ((c680160QfL.getValue(this, kPropertyArr[6]) != null || this.N.getValue(this, kPropertyArr[7]) != null) && !LLJLIL().isOriginTextMode() && !LLJLIL().isImageEditMode()) {
                TextView textView = this.v;
                if (textView != null) {
                    textView.setText(C301900zW.LIZ());
                }
                SmartImageView smartImageView = this.u;
                if (smartImageView != null) {
                    LLLIZZ(R.drawable.__res_0x7f083312, smartImageView, C303100zi.LIZ(), MomentStylePublisherBottomButtonColor.LIZ().LIZIZ());
                }
                View view5 = this.f13903t;
                if (view5 != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view5, this.p2);
                }
                View view6 = this.s;
                if (view6 != null) {
                    C1473905j4.LIZJ(view6, C301900zW.LIZ(), C301900zW.LIZ());
                }
            } else {
                TextView textView2 = this.v;
                if (textView2 != null) {
                    textView2.setText(C301800zV.LIZ());
                }
                SmartImageView smartImageView2 = this.u;
                if (smartImageView2 != null) {
                    String stringValue2 = SettingsManager.getInstance().getStringValue("moment_mini_publish_back_image", "");
                    Intrinsics.checkNotNullExpressionValue(stringValue2, "getStringValue(...)");
                    LLLIZZ(R.drawable.__res_0x7f08277e, smartImageView2, stringValue2, MomentStylePublisherBottomButtonColor.LIZ().LIZIZ());
                }
                View view7 = this.f13903t;
                if (view7 != null) {
                    this.C = new C744800T3j(view7, 48, ArrowLocation.MIDDLE);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view7, this.g2);
                }
                View view8 = this.s;
                if (view8 != null) {
                    C1473905j4.LIZJ(view8, C301800zV.LIZ(), C301800zV.LIZ());
                }
            }
            if (SimplePublisherBottomRightBtn.LIZ() && !this.D) {
                LLJLLL().hX(29, false);
                this.o = this.x;
                SmartImageView smartImageView3 = this.y;
                if (smartImageView3 != null) {
                    String stringValue3 = SettingsManager.getInstance().getStringValue("moment_mini_publish_save_image", "");
                    Intrinsics.checkNotNullExpressionValue(stringValue3, "getStringValue(...)");
                    LLLIZZ(R.drawable.__res_0x7f08277f, smartImageView3, stringValue3, MomentStylePublisherBottomButtonColor.LIZ().LIZLLL());
                }
                TextView textView3 = this.z;
                if (textView3 != null) {
                    textView3.setText(C302100zY.LIZ());
                }
                View view9 = this.o;
                if (view9 != null) {
                    EditUiConfigSessionReference editUiConfigSessionReference2 = LLJLIL().editUiConfig;
                    if (editUiConfigSessionReference2 != null) {
                        saveBtnConfig = editUiConfigSessionReference2.getSaveBtnConfig();
                    } else {
                        saveBtnConfig = null;
                    }
                    View.OnClickListener onClickListenerLLJJJIL2 = LLJJJIL(saveBtnConfig);
                    if (onClickListenerLLJJJIL2 == null) {
                        onClickListenerLLJJJIL2 = this.T1;
                    }
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view9, onClickListenerLLJJJIL2);
                }
                View view10 = this.w;
                if (view10 != null) {
                    C1473905j4.LIZJ(view10, C302100zY.LIZ(), C302100zY.LIZ());
                }
            } else {
                View view11 = this.x;
                this.i = view11;
                TextView textView4 = this.z;
                if (textView4 instanceof DmtTextView) {
                    dmtTextView = (DmtTextView) textView4;
                } else {
                    dmtTextView = null;
                }
                this.j = dmtTextView;
                if (view11 != null) {
                    EditUiConfigSessionReference editUiConfigSessionReference3 = LLJLIL().editUiConfig;
                    if (editUiConfigSessionReference3 != null) {
                        nextBtnConfig2 = editUiConfigSessionReference3.getNextBtnConfig();
                    } else {
                        nextBtnConfig2 = null;
                    }
                    View.OnClickListener onClickListenerLLJJJIL3 = LLJJJIL(nextBtnConfig2);
                    if (onClickListenerLLJJJIL3 == null) {
                        onClickListenerLLJJJIL3 = this.C1;
                    }
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view11, onClickListenerLLJJJIL3);
                }
                SmartImageView smartImageView4 = this.y;
                if (smartImageView4 != null) {
                    String stringValue4 = SettingsManager.getInstance().getStringValue("moment_mini_publish_next_image", "");
                    Intrinsics.checkNotNullExpressionValue(stringValue4, "getStringValue(...)");
                    LLLIZZ(R.drawable.__res_0x7f082786, smartImageView4, stringValue4, MomentStylePublisherBottomButtonColor.LIZ().LIZLLL());
                }
                DmtTextView dmtTextView2 = this.j;
                if (dmtTextView2 != null) {
                    dmtTextView2.setText(C302000zX.LIZ());
                }
                EditUiConfigSessionReference editUiConfigSessionReference4 = LLJLIL().editUiConfig;
                if (editUiConfigSessionReference4 != null && (nextBtnConfig = editUiConfigSessionReference4.getNextBtnConfig()) != null && (text = nextBtnConfig.getText()) != null) {
                    DmtTextView dmtTextView3 = this.j;
                    if ((dmtTextView3 instanceof TextView) && dmtTextView3 != null) {
                        dmtTextView3.setText(text);
                    }
                }
                if (LLJLIL().isOriginTextMode()) {
                    DmtTextView dmtTextView4 = this.j;
                    if ((dmtTextView4 instanceof TextView) && dmtTextView4 != null) {
                        dmtTextView4.setText(C534990Krm.LIZ(R.string.__res_0x7f1171b4));
                    }
                }
                View view12 = this.w;
                if (view12 != null) {
                    C1473905j4.LIZJ(view12, C302000zX.LIZ(), C302000zX.LIZ());
                }
                if (!LLLILZ() && !LLLIIL()) {
                    View view13 = this.i;
                    if (view13 != null) {
                        view13.setEnabled(true);
                    }
                } else {
                    this.f13901Y = true;
                    View view14 = this.i;
                    if (view14 != null) {
                        view14.setAlpha(0.34f);
                    }
                    DmtTextView dmtTextView5 = this.j;
                    if (dmtTextView5 != null) {
                        dmtTextView5.setAlpha(0.34f);
                    }
                    View view15 = this.i;
                    if (view15 != null) {
                        view15.setEnabled(false);
                    }
                }
            }
            this.A = findViewById(R.id.s_3_res_0x7f0a7eae);
            TextView textView5 = (TextView) findViewById(R.id.po6);
            this.B = textView5;
            if (textView5 != null) {
                if (i >= 28) {
                    typefaceCreate = Typeface.create(null, 600, false);
                } else {
                    typefaceCreate = Typeface.DEFAULT_BOLD;
                }
                textView5.setTypeface(typefaceCreate);
            }
            View view16 = this.A;
            if (view16 != null) {
                C1473905j4.LIZIZ(view16);
                LLLILZLLLI();
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view16, this.u2);
            }
        } else {
            LLLII();
        }
        LLJLLIL().Xf().observe(this, new C2283708qO(new ALambdaS913S0100000_29(this, 1186)));
        InterfaceC716520Rwt interfaceC716520RwtLLJLLIL = LLJLLIL();
        if ((interfaceC716520RwtLLJLLIL instanceof InterfaceC716300RwX) && (interfaceC716300RwX3 = (InterfaceC716300RwX) interfaceC716520RwtLLJLLIL) != null && (mutableLiveDataCH0 = interfaceC716300RwX3.cH0()) != null) {
            mutableLiveDataCH0.observe(this, new C2283708qO(new ALambdaS901S0100000_17(this, 889)));
        }
        ((C1377880lqp) this.U.getValue()).l.observe(this, new AObjectS287S0100000_17(this, 166));
        InterfaceC716520Rwt interfaceC716520RwtLLJLLIL2 = LLJLLIL();
        if ((interfaceC716520RwtLLJLLIL2 instanceof InterfaceC716300RwX) && (interfaceC716300RwX2 = (InterfaceC716300RwX) interfaceC716520RwtLLJLLIL2) != null && (mutableLiveDataUo = interfaceC716300RwX2.uo()) != null) {
            mutableLiveDataUo.observe(this, new C2283708qO(new ALambdaS913S0100000_29(this, 1187)));
        }
        InterfaceC716520Rwt interfaceC716520RwtLLJLLIL3 = LLJLLIL();
        if ((interfaceC716520RwtLLJLLIL3 instanceof InterfaceC716300RwX) && (interfaceC716300RwX = (InterfaceC716300RwX) interfaceC716520RwtLLJLLIL3) != null && (mutableLiveDataYO0 = interfaceC716300RwX.yO0()) != null) {
            mutableLiveDataYO0.observe(this, new C2283708qO(new ALambdaS913S0100000_29(this, 1188)));
        }
        C680160QfL c680160QfL2 = this.M;
        KProperty<?>[] kPropertyArr2 = v2;
        EditSlideSlipBottomStickerApi editSlideSlipBottomStickerApi = (EditSlideSlipBottomStickerApi) c680160QfL2.getValue(this, kPropertyArr2[6]);
        if (editSlideSlipBottomStickerApi != null && (showStatus2 = editSlideSlipBottomStickerApi.getShowStatus()) != null) {
            showStatus2.observe(this, new C2283708qO(new ALambdaS913S0100000_29(this, 1189)));
        }
        C0U8H c0u8h = (C0U8H) this.N.getValue(this, kPropertyArr2[7]);
        if (c0u8h != null && (showStatus = c0u8h.getShowStatus()) != null) {
            showStatus.observe(this, new C2283708qO(new ALambdaS913S0100000_29(this, 1190)));
        }
        MutableLiveData mutableLiveDataOA = LLJJL().oA();
        if (mutableLiveDataOA != null) {
            mutableLiveDataOA.observe(this, new C2283708qO(new ALambdaS913S0100000_29(this, 1191)));
        }
        LiveData liveData = (LiveData) LLJLLL().A.getValue();
        Activity activity = getActivity();
        Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        liveData.observe((androidx.core.app.ComponentActivity) activity, new AObjectS289S0100000_29(this, 100));
        LLJLLL().n.observe(this, new AObjectS289S0100000_29(this, 99));
        LLLIIIIL();
        selectNonNullSubscribe(LLJLLL(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.gamora.editor.toolbar.StoryEditBottomBarScene.onViewCreated.1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((EditToolbarState) obj).getPromptTitleBarViewMap();
            }
        }, new SubscriptionConfig(), new ALambdaS966S0100000_29(this, 90));
        selectNonNullSubscribe(LLJLLL(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.gamora.editor.toolbar.StoryEditBottomBarScene.onViewCreated.3
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((EditToolbarState) obj).getPromptMusicView();
            }
        }, new SubscriptionConfig(), new ALambdaS966S0100000_29(this, 91));
        selectNonNullSubscribe(LLJLLL(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.gamora.editor.toolbar.StoryEditBottomBarScene.onViewCreated.5
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((EditToolbarState) obj).isBottomBarEnable();
            }
        }, new SubscriptionConfig(), new ALambdaS966S0100000_29(this, 92));
        if (LLJLIL().isOriginTextMode()) {
            if (LLLIIIIL()) {
                LLJJIJIL(false);
            } else {
                LLJJIJIIJIL(false);
            }
        }
        LiveData liveData2 = (LiveData) LLJLLL().r.getValue();
        Activity activity2 = getActivity();
        Intrinsics.checkNotNull(activity2, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        liveData2.observe((androidx.core.app.ComponentActivity) activity2, new AObjectS289S0100000_29(this, 97));
        C0TJM c0tjmLLL = LLL();
        if (c0tjmLLL != null && (mutableLiveDataWC0 = c0tjmLLL.wC0()) != null) {
            mutableLiveDataWC0.observe(this, new C2283708qO(new ALambdaS913S0100000_29(this, 1192)));
        }
        LiveData liveData3 = (LiveData) LLJLLL().f13895t.getValue();
        Activity activity3 = getActivity();
        Intrinsics.checkNotNull(activity3, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        liveData3.observe((androidx.core.app.ComponentActivity) activity3, new AObjectS289S0100000_29(this, 98));
        LiveData liveData4 = (LiveData) LLJLLL().u.getValue();
        Activity activity4 = getActivity();
        Intrinsics.checkNotNull(activity4, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        liveData4.observe((androidx.core.app.ComponentActivity) activity4, new AObjectS289S0100000_29(this, 96));
        selectNonNullSubscribe(LLJLLL(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.gamora.editor.toolbar.StoryEditBottomBarScene.onViewCreated.11
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((EditToolbarState) obj).getDisableNextStepFromOut();
            }
        }, new SubscriptionConfig(), new ALambdaS954S0100000_17(this, 139));
        selectNonNullSubscribe(LLJLLL(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.gamora.editor.toolbar.StoryEditBottomBarScene.onViewCreated.13
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Boolean.valueOf(((EditToolbarState) obj).isGuideBubbleShowing());
            }
        }, new SubscriptionConfig(), new ALambdaS954S0100000_17(this, 140));
        Lazy<AVEditOptUtil$Companion$avEditOptimizer$2$1> lazy = AVEditOptUtil.LIZ;
        C0L9S.LIZ().LJ(AFLambdaS327S0000000_29.get$arr$(769));
        try {
            CreativeMonitorExperiment.LJII("story_edit_bottom_visible_change", new ALambdaS88S0110000_18(this, false, 33));
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.ga.ed.to.sto10", "tra1dis4bt", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
        if (!VideoPublishEditModelExtKt.LJLJL(LLJLIL())) {
            LLLLIILLL();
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
        if (StoryOptimizeSwitch.LIZLLL() && getActivity() != null) {
            Activity activity = getActivity();
            Intrinsics.checkNotNull(activity);
            View viewLIZ = C1FJO.LIZ(activity, LLLIILIL(), container);
            if (viewLIZ == null) {
                viewLIZ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, LLLIILIL(), container, false);
            }
            this.Z = viewLIZ;
        } else {
            this.Z = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, LLLIILIL(), container, false);
        }
        View view = this.Z;
        Intrinsics.checkNotNull(view);
        return view;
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

    public final void LLLIZZ(int i, SmartImageView smartImageView, String str, String str2) {
        if (LoaderUtil.INSTANCE.isNotNullOrEmpty(str)) {
            LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load((Object) str);
            lightenImageRequestBuilderLoad.into(smartImageView);
            lightenImageRequestBuilderLoad.LJIJI = i;
            lightenImageRequestBuilderLoad.actualImageScaleType(ScaleType.CENTER_CROP);
            lightenImageRequestBuilderLoad.display();
        } else {
            smartImageView.setActualImageResource(i);
        }
        if (str2 != null) {
            smartImageView.setColorFilter(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(str2));
        }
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
