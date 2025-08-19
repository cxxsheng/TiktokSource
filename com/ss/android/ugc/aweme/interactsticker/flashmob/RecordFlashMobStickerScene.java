package com.ss.android.ugc.aweme.interactsticker.flashmob;

import O.O;
import X.AbstractC2274651Dts;
import X.AbstractC707570RiS;
import X.C011E;
import X.C0R03;
import X.C0R1H;
import X.C0R1K;
import X.C0RCS;
import X.C0RKH;
import X.C0T31;
import X.C1339120kqJ;
import X.C1365670lX8;
import X.C1882970yzU;
import X.C1FYK;
import X.C1FYO;
import X.C1FYP;
import X.C1G59;
import X.C2250008kx;
import X.C2268221DjV;
import X.C2306101F8j;
import X.C2325508x8;
import X.C23661098u;
import X.C418520GMl;
import X.C500380Jd3;
import X.C509720Js7;
import X.C554500Li9;
import X.C559490LqC;
import X.C680150QfK;
import X.C680160QfL;
import X.C680170QfM;
import X.C693630R2o;
import X.C701330RWe;
import X.C704130Rcu;
import X.C706770RhA;
import X.C728860Sbh;
import X.C739390Ssg;
import X.C739590St0;
import X.C743200Syp;
import X.C743210Syq;
import X.C743250Syu;
import X.C743280Syx;
import X.C743300Syz;
import X.C743500SzJ;
import X.C743520SzL;
import X.C743550SzO;
import X.C743570SzQ;
import X.C743580SzR;
import X.C743760Szj;
import X.C743770Szk;
import X.C743850Szs;
import X.C743860Szt;
import X.InterfaceC2159208Rf;
import X.InterfaceC2306071F8g;
import X.InterfaceC2325308x6;
import X.InterfaceC680210QfQ;
import X.InterfaceC682780QjZ;
import X.InterfaceC687550QrG;
import X.InterfaceC688630Qt0;
import X.InterfaceC689590QuY;
import X.InterfaceC690730QwO;
import X.InterfaceC692890Qzs;
import X.InterfaceC726820SWf;
import X.InterfaceC742920SyN;
import Y.AConsumerS104S0100000_17;
import Y.AObjectS283S0100000_12;
import Y.AObjectS286S0100000_16;
import Y.AObjectS287S0100000_17;
import Y.AObjectS350S0200000_16;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.app.Activity;
import android.content.Context;
import android.graphics.Matrix;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.ScaleGestureDetector;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatEditText;
import androidx.lifecycle.LifecycleKt;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.ies.bullet.kit.resourceloader.loader.LoaderUtil;
import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.ies.xbridge.event.EventCenter;
import com.bytedance.ies.xbridge.event.Js2NativeEvent;
import com.bytedance.ies.xbridge.event.JsEventSubscriber;
import com.bytedance.jedi.arch.Async;
import com.bytedance.jedi.arch.BaseJediView;
import com.bytedance.jedi.arch.IReceiver;
import com.bytedance.jedi.arch.IdentitySubscriber;
import com.bytedance.jedi.arch.JediBooleanEvent;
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
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.bytedance.scene.ktx.SceneExtensionsKt;
import com.bytedance.timon.scenecontext.util.SceneContextHookUtil;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.adaptation.AVScreenAdaptPresenter;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.familiar.FamiliarRecordPageUtil;
import com.ss.android.ugc.aweme.interactsticker.flashmob.RecordFlashMobStickerScene;
import com.ss.android.ugc.aweme.interactsticker.flashmob.RecordFlashMobStickerScene$keyboardListener$1$onKeyboardStateChanged$1;
import com.ss.android.ugc.aweme.interactsticker.flashmob.RecordFlashMobStickerState;
import com.ss.android.ugc.aweme.interactsticker.flashmob.RecordFlashMobStickerView;
import com.ss.android.ugc.aweme.interactsticker.flashmob.RecordFlashMobStickerViewModel;
import com.ss.android.ugc.aweme.lancet.OnPreDrawLancet;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.setting.EnableTakeDownFlashMobSticker;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditReportModel;
import com.ss.android.ugc.aweme.shortvideo.sticker.FlashMobCreateFrom;
import com.ss.android.ugc.aweme.shortvideo.ui.camera.SupportRecordComponentsLoadOnDemand;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.android.ugc.aweme.sticker.data.InteractStickerStruct;
import com.ss.android.ugc.aweme.sticker.data.NormalTrackTimeStamp;
import com.ss.android.ugc.aweme.sticker.flash.FlashMobInteractCommonStickerView;
import com.ss.android.ugc.aweme.sticker.flash.FlashMobUtils;
import com.ss.android.ugc.aweme.sticker.flash_mob.FlashMobEffectBindResponse;
import com.ss.android.ugc.aweme.sticker.flash_mob.FlashMobInspirationApi;
import com.ss.android.ugc.aweme.sticker.flash_mob.FlashMobMobHelper;
import com.ss.android.ugc.aweme.sticker.flash_mob.FlashMobRecListKeva;
import com.ss.android.ugc.aweme.sticker.flash_mob.FlashMobRecListMobHelper;
import com.ss.android.ugc.aweme.sticker.flash_mob.FlashMobRecListModule;
import com.ss.android.ugc.aweme.sticker.flash_mob.FlashMobRecListNetworkApi;
import com.ss.android.ugc.aweme.sticker.flash_mob.FlashMobRecScene;
import com.ss.android.ugc.aweme.sticker.flash_mob.FlashMobStickerMobHelper;
import com.ss.android.ugc.aweme.sticker.flash_mob.ItemVisibleLinearLayoutManager;
import com.ss.android.ugc.aweme.sticker.view.MeasureFrameLayout;
import com.ss.android.ugc.aweme.utils.DebounceOnClickListener;
import com.ss.android.ugc.aweme.utils.ThreadExtensionKt;
import com.ss.android.ugc.aweme.utils.flashmob.FlashMobViewKeva;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.ss.ugc.aweme.FlashMobInfoStruct;
import com.ss.ugc.aweme.creative.FlashMobExtraData;
import com.xiaomi.camera.sdk.BuildConfig;
import com.xiaomi.mipush.sdk.MiPushMessage;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.functions.Function6;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;
import kotlin.jvm.internal.AFLambdaS315S0000000_17;
import kotlin.jvm.internal.AFLambdaS373S0000000_17;
import kotlin.jvm.internal.ALambdaS142S1100000_17;
import kotlin.jvm.internal.ALambdaS146S1200000_17;
import kotlin.jvm.internal.ALambdaS173S1200000_49;
import kotlin.jvm.internal.ALambdaS291S0300000_17;
import kotlin.jvm.internal.ALambdaS303S0300000_29;
import kotlin.jvm.internal.ALambdaS490S0200000_17;
import kotlin.jvm.internal.ALambdaS542S0200000_17;
import kotlin.jvm.internal.ALambdaS847S0100000_16;
import kotlin.jvm.internal.ALambdaS848S0100000_17;
import kotlin.jvm.internal.ALambdaS87S0110000_17;
import kotlin.jvm.internal.ALambdaS896S0100000_12;
import kotlin.jvm.internal.ALambdaS900S0100000_16;
import kotlin.jvm.internal.ALambdaS901S0100000_17;
import kotlin.jvm.internal.ALambdaS954S0100000_17;
import kotlin.jvm.internal.ArrayIteratorKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.reflect.KClass;
import kotlin.reflect.KProperty;
import kotlin.reflect.KProperty1;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Job;
import t.TimonTransmit;

/* loaded from: classes10.dex */
public final class RecordFlashMobStickerScene extends Scene implements BaseJediView, InterfaceC680210QfQ {
    public static final /* synthetic */ KProperty<Object>[] H1;
    public final Lazy A;
    public final Lazy B;
    public final Lazy C;
    public Job C1;
    public C23661098u D;
    public FlashMobRecListModule E;
    public final Lazy F;
    public final Lazy G;
    public final Lazy H;
    public String H0;
    public final Lazy I;

    /* renamed from: J, reason: collision with root package name */
    public final Lazy f10957J;
    public DuxTextView K;
    public final C743520SzL L;
    public int L0;
    public C743200Syp M;
    public final C743580SzR N;

    /* renamed from: O, reason: collision with root package name */
    public final C743580SzR f10958O;
    public int P;
    public String P0;
    public int Q;
    public int R;
    public Rect S;
    public final Lazy T;
    public boolean U;
    public boolean V;
    public List<C2306101F8j> V0;
    public boolean W;

    /* renamed from: X, reason: collision with root package name */
    public boolean f10959X;

    /* renamed from: Y, reason: collision with root package name */
    public boolean f10960Y;
    public String Z;
    public final AbstractC2274651Dts a;
    public final ObjectContainer b;
    public boolean b1;
    public final Lazy c;
    public final C680150QfK d;
    public final C680150QfK e;
    public final C680150QfK f;
    public final C680160QfL g;
    public boolean g1;
    public final C680150QfK h;
    public final C680160QfL i;
    public final Lazy j;
    public final C680160QfL k;
    public final C680160QfL l;

    /* renamed from: m, reason: collision with root package name */
    public AnimatorSet f10961m;
    public AnimatorSet n;
    public String o;
    public final C743210Syq p;
    public boolean p1;
    public final C743280Syx q;
    public final C743760Szj r;
    public final Lazy s;

    /* renamed from: t, reason: collision with root package name */
    public final Lazy f10962t;
    public final Lazy u;
    public final String u1;
    public C728860Sbh v;
    public final String v1;
    public C743860Szt w;
    public ViewGroup x;
    public final C743550SzO x1;
    public final Lazy y;
    public final Lazy y1;
    public final Lazy z;

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.b;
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

    public final boolean LLJLIL() {
        if (LLLFF().getVisibility() == 0) {
            return true;
        }
        return false;
    }

    public final LinearLayout LLJLLIL() {
        return (LinearLayout) this.A.getValue();
    }

    public final TextView LLJLLL() {
        return (TextView) this.f10962t.getValue();
    }

    public final MeasureFrameLayout LLJZIJLIL() {
        return (MeasureFrameLayout) this.z.getValue();
    }

    public final RecordFlashMobStickerView LLLFF() {
        return (RecordFlashMobStickerView) this.y.getValue();
    }

    public final View LLLII() {
        return (View) this.B.getValue();
    }

    public final RecyclerView LLLIIIIL() {
        return (RecyclerView) this.C.getValue();
    }

    public final InterfaceC688630Qt0 LLLIIL() {
        return (InterfaceC688630Qt0) this.k.getValue(this, H1[6]);
    }

    public final RecordFlashMobStickerViewModel LLLILZ() {
        return (RecordFlashMobStickerViewModel) this.c.getValue();
    }

    @Override // com.bytedance.jedi.arch.IdentitySubscriber, com.bytedance.jedi.arch.ReceiverHolder
    public final IdentitySubscriber getReceiver() {
        JediView.DefaultImpls.getReceiver(this);
        return this;
    }

    public final ShortVideoContext getShortVideoContext() {
        return (ShortVideoContext) this.e.getValue(this, H1[1]);
    }

    @Override // com.bytedance.scene.Scene
    public final void onResume() {
        super.onResume();
        EventCenter.registerJsEventSubscriber(this.v1, this.x1);
    }

    public final void LLLJL() {
        LLLII().setVisibility(8);
        LLLII().setAlpha(0.0f);
    }

    public final boolean LLLLIILLL() {
        FlashMobInfoStruct flashMobInfoStruct;
        InteractStickerStruct interactStickerStructLJIIIZ = getShortVideoContext().LJIIIZ();
        if (interactStickerStructLJIIIZ != null && (flashMobInfoStruct = interactStickerStructLJIIIZ.flashMobInfo) != null) {
            return flashMobInfoStruct.isJoinMode;
        }
        return false;
    }

    public final void b8() {
        Job job = this.C1;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        this.C1 = null;
        DuxTextView duxTextView = this.K;
        if (duxTextView != null) {
            duxTextView.setVisibility(4);
        }
    }

    @Override // com.bytedance.scene.Scene
    public final void onPause() throws NumberFormatException {
        super.onPause();
        LLLLLJLJLL();
        EventCenter.unregisterJsEventSubscriber(this.v1, this.x1);
        Job job = this.C1;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        this.C1 = null;
    }

    public final void LLJJJIL() {
        Editable text;
        AppCompatEditText titleEt;
        C559490LqC.LIZIZ(10L);
        FlashMobInteractCommonStickerView flashMobView = LLLFF().getFlashMobView();
        if (flashMobView != null && (titleEt = flashMobView.getTitleEt()) != null) {
            text = titleEt.getText();
        } else {
            text = null;
        }
        if (StringsKt__StringsKt.isBlank(String.valueOf(text))) {
            return;
        }
        LLLILZJ();
    }

    public final String LLL() {
        HashMap<String, String> params;
        String str = this.H0;
        if (str == null) {
            InteractStickerStruct flashMobStruct = getShortVideoContext().getEditReportModel().getFlashMobStruct();
            if (flashMobStruct != null && (params = flashMobStruct.getParams()) != null) {
                return params.get("flash_mob_title_from");
            }
            return null;
        }
        return str;
    }

    public final void LLLILZJ() {
        AppCompatEditText titleEt;
        LLLJL();
        AnimatorSet animatorSet = this.f10961m;
        if (animatorSet != null && animatorSet.isRunning()) {
            return;
        }
        AnimatorSet animatorSet2 = this.n;
        if (animatorSet2 != null && animatorSet2.isRunning()) {
            return;
        }
        b8();
        FlashMobInteractCommonStickerView flashMobView = LLLFF().getFlashMobView();
        if (flashMobView != null) {
            titleEt = flashMobView.getTitleEt();
        } else {
            titleEt = null;
        }
        C1365670lX8.LIZ(requireSceneContext(), titleEt);
    }

    public final void LLLL() {
        View view = (View) this.I.getValue();
        if (view != null) {
            view.setAlpha(0.0f);
        }
        View view2 = (View) this.f10957J.getValue();
        if (view2 != null) {
            view2.setAlpha(0.0f);
        }
        C680150QfK c680150QfK = this.h;
        KProperty<?>[] kPropertyArr = H1;
        ((C0R1H) c680150QfK.getValue(this, kPropertyArr[4])).gR(new C704130Rcu(false, false, false));
        InterfaceC690730QwO interfaceC690730QwO = (InterfaceC690730QwO) this.i.getValue(this, kPropertyArr[5]);
        if (interfaceC690730QwO != null) {
            interfaceC690730QwO.Qb(false);
        }
    }

    public final void LLLLLLZZ() {
        View view = (View) this.I.getValue();
        if (view != null) {
            view.setAlpha(1.0f);
        }
        View view2 = (View) this.f10957J.getValue();
        if (view2 != null) {
            view2.setAlpha(1.0f);
        }
        C680150QfK c680150QfK = this.h;
        KProperty<?>[] kPropertyArr = H1;
        ((C0R1H) c680150QfK.getValue(this, kPropertyArr[4])).gR(new C704130Rcu(true, false, false));
        InterfaceC690730QwO interfaceC690730QwO = (InterfaceC690730QwO) this.i.getValue(this, kPropertyArr[5]);
        if (interfaceC690730QwO != null) {
            interfaceC690730QwO.Qb(true);
        }
    }

    @Override // com.bytedance.scene.Scene
    public final void onDestroyView() {
        String str;
        FlashMobInfoStruct flashMobInfoStruct;
        FlashMobInfoStruct flashMobInfoStruct2;
        super.onDestroyView();
        FlashMobRecListKeva.LIZIZ.getValue().LIZ();
        this.Z = "";
        String str2 = null;
        this.V0 = null;
        LoaderUtil loaderUtil = LoaderUtil.INSTANCE;
        InteractStickerStruct interactStickerStructLJIIIZ = getShortVideoContext().LJIIIZ();
        if (interactStickerStructLJIIIZ != null && (flashMobInfoStruct2 = interactStickerStructLJIIIZ.flashMobInfo) != null) {
            str = flashMobInfoStruct2.text;
        } else {
            str = null;
        }
        if (loaderUtil.isNotNullOrEmpty(str)) {
            FlashMobViewKeva flashMobViewKeva = FlashMobViewKeva.INSTANCE;
            String creationId = this.u1;
            Intrinsics.checkNotNullExpressionValue(creationId, "creationId");
            InteractStickerStruct interactStickerStructLJIIIZ2 = getShortVideoContext().LJIIIZ();
            Intrinsics.checkNotNull(interactStickerStructLJIIIZ2);
            flashMobViewKeva.storeReCreateStruct(creationId, interactStickerStructLJIIIZ2);
            C418520GMl c418520GMl = C418520GMl.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("RecordFlashMobStickerScene.kt, onDestroyView, flash data, ");
            InteractStickerStruct interactStickerStructLJIIIZ3 = getShortVideoContext().LJIIIZ();
            if (interactStickerStructLJIIIZ3 != null && (flashMobInfoStruct = interactStickerStructLJIIIZ3.flashMobInfo) != null) {
                str2 = flashMobInfoStruct.text;
            }
            sb.append(str2);
            sb.append(", 缓存 ");
            String creationId2 = this.u1;
            Intrinsics.checkNotNullExpressionValue(creationId2, "creationId");
            sb.append(flashMobViewKeva.getReCreateStruct(creationId2));
            ToolsLogUtil.d(c418520GMl, StringBuilderCache.release(sb));
        }
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(RecordFlashMobStickerScene.class, "gestureApiComponent", "getGestureApiComponent()Lcom/bytedance/creativex/recorder/gesture/api/GestureApiComponent;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(RecordFlashMobStickerScene.class, "shortVideoContext", "getShortVideoContext()Lcom/ss/android/ugc/aweme/shortvideo/ShortVideoContext;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(RecordFlashMobStickerScene.class, "recordControlApi", "getRecordControlApi()Lcom/bytedance/creativex/recorder/camera/api/RecordControlApi;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(RecordFlashMobStickerScene.class, "recordPermissionApi", "getRecordPermissionApi()Lcom/ss/android/ugc/aweme/shortvideo/ui/component/RecordPermissionApiComponent;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(RecordFlashMobStickerScene.class, "cameraApiComponent", "getCameraApiComponent()Lcom/bytedance/creativex/recorder/camera/api/CameraApiComponent;", 0);
        Reflection.property1(propertyReference1Impl5);
        PropertyReference1Impl propertyReference1Impl6 = new PropertyReference1Impl(RecordFlashMobStickerScene.class, "recordControlProgressRootApi", "getRecordControlProgressRootApi()Lcom/ss/android/ugc/gamora/recorder/progress/root/RecordControlProgressRootApiComponent;", 0);
        Reflection.property1(propertyReference1Impl6);
        PropertyReference1Impl propertyReference1Impl7 = new PropertyReference1Impl(RecordFlashMobStickerScene.class, "stickerRootApi", "getStickerRootApi()Lcom/ss/android/ugc/aweme/sticker/root/StickerRootApiComponent;", 0);
        Reflection.property1(propertyReference1Impl7);
        PropertyReference1Impl propertyReference1Impl8 = new PropertyReference1Impl(RecordFlashMobStickerScene.class, "bottomTabRootApi", "getBottomTabRootApi()Lcom/ss/android/ugc/gamora/recorder/bottom/root/RecordBottomRootApiComponent;", 0);
        Reflection.property1(propertyReference1Impl8);
        H1 = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5, propertyReference1Impl6, propertyReference1Impl7, propertyReference1Impl8};
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x0030  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final kotlin.Pair<java.lang.Float, java.lang.Float> LLJJJ() {
        /*
            r7 = this;
            com.ss.android.ugc.aweme.adaptation.AVScreenAdaptPresenter r0 = com.ss.android.ugc.aweme.adaptation.AVScreenAdaptPresenter.LIZ
            int r0 = r0.LJIIIZ()
            if (r0 == 0) goto L30
            android.content.Context r2 = r7.requireSceneContext()
            java.lang.String r0 = "requireSceneContext(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r2, r0)
            androidx.fragment.app.FragmentActivity r0 = com.bytedance.scene.ktx.SceneExtensionsKt.LJ(r7)
            int r1 = X.C706770RhA.LJIIIZ(r0)
            androidx.fragment.app.FragmentActivity r0 = com.bytedance.scene.ktx.SceneExtensionsKt.LJ(r7)
            int r0 = X.C706770RhA.LJI(r0)
            int r0 = r0 * 9
            int r0 = r0 / 16
            int r1 = r1 - r0
            float r1 = (float) r1
            r0 = 1073741824(0x40000000, float:2.0)
            float r1 = r1 / r0
            int r6 = com.ss.android.ugc.tools.utils.UIUtils.px2dip(r2, r1)
            if (r6 >= 0) goto L31
        L30:
            r6 = 0
        L31:
            com.ss.android.ugc.aweme.interactsticker.flashmob.RecordFlashMobStickerView r0 = r7.LLLFF()
            com.ss.android.ugc.aweme.sticker.flash.FlashMobInteractCommonStickerView r5 = r0.getFlashMobView()
            if (r5 == 0) goto L68
            int r0 = r5.getMeasuredWidth()
            if (r0 != 0) goto L68
            android.view.ViewGroup r0 = r7.x
            r4 = 0
            java.lang.String r3 = "mContainer"
            if (r0 != 0) goto L4c
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r3)
            r0 = r4
        L4c:
            int r0 = r0.getWidth()
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            int r1 = android.view.View.MeasureSpec.makeMeasureSpec(r0, r2)
            android.view.ViewGroup r0 = r7.x
            if (r0 != 0) goto Laf
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r3)
        L5d:
            int r0 = r4.getHeight()
            int r0 = android.view.View.MeasureSpec.makeMeasureSpec(r0, r2)
            r5.measure(r1, r0)
        L68:
            r1 = 1103101952(0x41c00000, float:24.0)
            float r0 = (float) r6
            float r0 = r0 + r1
            int r0 = X.C698530RLk.LIZ(r0)
            float r2 = (float) r0
            com.ss.android.ugc.aweme.sticker.flash.FlashMobInteractCommonStickerView$Companion r0 = com.ss.android.ugc.aweme.sticker.flash.FlashMobInteractCommonStickerView.Companion
            float r0 = r0.getActualDefaultScale()
            r1 = 1065353216(0x3f800000, float:1.0)
            float r1 = r1 - r0
            r0 = 1056964608(0x3f000000, float:0.5)
            float r1 = r1 * r0
            com.ss.android.ugc.aweme.interactsticker.flashmob.RecordFlashMobStickerView r0 = r7.LLLFF()
            com.ss.android.ugc.aweme.sticker.flash.FlashMobInteractCommonStickerView r0 = r0.getFlashMobView()
            if (r0 == 0) goto La9
            int r0 = r0.getMeasuredWidth()
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
        L8f:
            float r0 = r0.floatValue()
            float r1 = r1 * r0
            float r2 = r2 - r1
            r0 = 1118568448(0x42ac0000, float:86.0)
            int r0 = X.C698530RLk.LIZ(r0)
            float r0 = (float) r0
            java.lang.Float r1 = java.lang.Float.valueOf(r2)
            java.lang.Float r0 = java.lang.Float.valueOf(r0)
            kotlin.Pair r0 = kotlin.TuplesKt.to(r1, r0)
            return r0
        La9:
            r0 = 0
            java.lang.Float r0 = java.lang.Float.valueOf(r0)
            goto L8f
        Laf:
            r4 = r0
            goto L5d
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.interactsticker.flashmob.RecordFlashMobStickerScene.LLJJJ():kotlin.Pair");
    }

    public final void LLJJL() {
        LLLLLLLLL(false);
        LLLFF().setVisibility(8);
        RecordFlashMobStickerView recordFlashMobStickerViewLLLFF = LLLFF();
        float rotateAngle = recordFlashMobStickerViewLLLFF.c - LLLFF().getRotateAngle();
        recordFlashMobStickerViewLLLFF.c = rotateAngle;
        recordFlashMobStickerViewLLLFF.g.setRotation(rotateAngle);
        recordFlashMobStickerViewLLLFF.f.LIZIZ(recordFlashMobStickerViewLLLFF.b, recordFlashMobStickerViewLLLFF.c);
        LLLFF().LJJII(1 / LLLFF().getScale());
        LLLFF().F = null;
        this.b1 = false;
        LLLILZ().p.setValue(Boolean.FALSE);
        FlashMobStickerMobHelper.LIZ("prop_delete", "video_shoot_page", getShortVideoContext().getEditReportModel().getContentType(), getShortVideoContext().getEditReportModel().getContentSource(), getShortVideoContext().F, getShortVideoContext().getEditReportModel().getShootWay(), new ALambdaS900S0100000_16(this, 273));
        LLLLLLLLL(false);
        getShortVideoContext().getEditReportModel().setFlashMobStruct(null);
        FlashMobExtraData flashMobExtraData = getShortVideoContext().getEditReportModel().getFlashMobExtraData();
        if (flashMobExtraData != null) {
            flashMobExtraData.setMode(null);
        }
        User user = C2268221DjV.LIZ().getAccountService().getCurUser();
        if (LLLFF().getFlashMobView() != null) {
            Intrinsics.checkNotNullParameter(user, "user");
        }
    }

    public final void LLLILZLLLI() {
        String str;
        FlashMobInfoStruct flashMobInfoStruct;
        FlashMobInfoStruct flashMobInfoStruct2;
        HashMap<String, String> params;
        InteractStickerStruct interactStickerStructLJIIIZ = getShortVideoContext().LJIIIZ();
        if (interactStickerStructLJIIIZ != null && (params = interactStickerStructLJIIIZ.getParams()) != null) {
            params.put("flash_mob_title_from", "auto");
        }
        InteractStickerStruct interactStickerStructLJIIIZ2 = getShortVideoContext().LJIIIZ();
        if (interactStickerStructLJIIIZ2 != null) {
            C743250Syu.LIZ(interactStickerStructLJIIIZ2, FlashMobCreateFrom.JOIN);
        }
        InteractStickerStruct interactStickerStructLJIIIZ3 = getShortVideoContext().LJIIIZ();
        if (interactStickerStructLJIIIZ3 != null && (flashMobInfoStruct2 = interactStickerStructLJIIIZ3.flashMobInfo) != null) {
            str = flashMobInfoStruct2.text;
        } else {
            str = null;
        }
        this.P0 = str;
        final FlashMobInteractCommonStickerView flashMobView = LLLFF().getFlashMobView();
        if (flashMobView != null) {
            LLLFF().setVisibility(4);
            InteractStickerStruct interactStickerStructLJIIIZ4 = getShortVideoContext().LJIIIZ();
            if (interactStickerStructLJIIIZ4 != null && (flashMobInfoStruct = interactStickerStructLJIIIZ4.flashMobInfo) != null) {
                String str2 = flashMobInfoStruct.text;
                if (str2 != null) {
                    flashMobInfoStruct.text = LLLLLIL(str2);
                }
                flashMobView.E1(C2268221DjV.LIZ().getAccountService().getCurUser(), flashMobInfoStruct);
                LLLFF().LJJII(FlashMobInteractCommonStickerView.Companion.getActualDefaultScale() / LLLFF().getScale());
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(flashMobView.getViewTreeObserver(), new ViewTreeObserver.OnGlobalLayoutListener() { // from class: X.0Sys
                    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
                    public final void onGlobalLayout() throws NumberFormatException {
                        boolean z;
                        PointF[] pointFArrLIZIZ;
                        long j;
                        FlashMobInfoStruct flashMobInfoStruct3;
                        Pair<Float, Float> pairLLJJJ = this.a.LLJJJ();
                        float fFloatValue = pairLLJJJ.getFirst().floatValue();
                        float fFloatValue2 = pairLLJJJ.getSecond().floatValue();
                        flashMobView.setX(fFloatValue);
                        flashMobView.setY(fFloatValue2);
                        RecordFlashMobStickerScene recordFlashMobStickerScene = this.a;
                        State stateLIZIZ = BaseJediView.DefaultImpls.LIZIZ(recordFlashMobStickerScene, recordFlashMobStickerScene.LLLILZ());
                        FlashMobInteractCommonStickerView flashMobInteractCommonStickerView = flashMobView;
                        RecordFlashMobStickerScene recordFlashMobStickerScene2 = this.a;
                        JediBooleanEvent showSticker = ((RecordFlashMobStickerState) stateLIZIZ).getShowSticker();
                        if (showSticker != null && !showSticker.peekContent().booleanValue()) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (z) {
                            flashMobInteractCommonStickerView.setVisibility(0);
                            recordFlashMobStickerScene2.LLLFF().setVisibility(4);
                            recordFlashMobStickerScene2.LLLLLL(0.7f);
                        } else {
                            flashMobInteractCommonStickerView.setVisibility(0);
                            recordFlashMobStickerScene2.LLLFF().setVisibility(0);
                            recordFlashMobStickerScene2.LLLLLL(0.7f);
                            MutableLiveData<PointF[]> mutableLiveData = recordFlashMobStickerScene2.LLLILZ().q;
                            FlashMobInteractCommonStickerView flashMobView2 = recordFlashMobStickerScene2.LLLFF().getFlashMobView();
                            if (flashMobView2 != null) {
                                pointFArrLIZIZ = C739390Ssg.LIZIZ(flashMobView2);
                            } else {
                                pointFArrLIZIZ = null;
                            }
                            mutableLiveData.setValue(pointFArrLIZIZ);
                        }
                        RecordFlashMobStickerScene recordFlashMobStickerScene3 = this.a;
                        InteractStickerStruct interactStickerStructLJIIIZ5 = recordFlashMobStickerScene3.getShortVideoContext().LJIIIZ();
                        if (interactStickerStructLJIIIZ5 != null && (flashMobInfoStruct3 = interactStickerStructLJIIIZ5.flashMobInfo) != null) {
                            j = flashMobInfoStruct3.count;
                        } else {
                            j = 0;
                        }
                        recordFlashMobStickerScene3.LLLLLLZ(Boolean.TRUE, recordFlashMobStickerScene3.LLLIILIL(j));
                        this.a.LLLLLJLJLL();
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnGlobalLayoutListener(flashMobView.getViewTreeObserver(), this);
                    }
                });
                LLLLLLLLL(true);
            }
        }
    }

    public final void LLLLIILL() {
        FlashMobInfoStruct flashMobInfoStruct;
        if (this.g1) {
            return;
        }
        this.g1 = true;
        subscribeEvent(LLLILZ(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.interactsticker.flashmob.RecordFlashMobStickerScene$initObservers$1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((RecordFlashMobStickerState) obj).getEnterEditPanel();
            }
        }, new SubscriptionConfig(), new ALambdaS954S0100000_17(this, 21));
        selectNonNullSubscribe(LLLILZ(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.interactsticker.flashmob.RecordFlashMobStickerScene$initObservers$3
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((RecordFlashMobStickerState) obj).getInitJoinMode();
            }
        }, new SubscriptionConfig(), new ALambdaS954S0100000_17(this, 22));
        selectNonNullSubscribe(LLLILZ(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.interactsticker.flashmob.RecordFlashMobStickerScene$initObservers$5
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((RecordFlashMobStickerState) obj).getShowSticker();
            }
        }, new SubscriptionConfig(), new ALambdaS954S0100000_17(this, 23));
        selectNonNullSubscribe(LLLILZ(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.interactsticker.flashmob.RecordFlashMobStickerScene$initObservers$7
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((RecordFlashMobStickerState) obj).getCreateFlashMobById();
            }
        }, new SubscriptionConfig(), new ALambdaS954S0100000_17(this, 24));
        C680150QfK c680150QfK = this.f;
        KProperty<?>[] kPropertyArr = H1;
        ((InterfaceC692890Qzs) c680150QfK.getValue(this, kPropertyArr[2])).yj1().observe(this, new AObjectS287S0100000_17(this, 8));
        ((InterfaceC692890Qzs) this.f.getValue(this, kPropertyArr[2])).XG().observe(this, new AObjectS287S0100000_17(this, 7));
        ((InterfaceC692890Qzs) this.f.getValue(this, kPropertyArr[2])).m31().observe(this, new AObjectS286S0100000_16(this, 92));
        LLLILZ().n.observe(this, new AObjectS283S0100000_12(this, 3));
        LLLILZ().f10963m.observe(this, new C509720Js7(new ALambdaS901S0100000_17(this, 81)));
        InterfaceC688630Qt0 interfaceC688630Qt0LLLIIL = LLLIIL();
        if (interfaceC688630Qt0LLLIIL != null) {
            InteractStickerStruct flashMobStruct = getShortVideoContext().getEditReportModel().getFlashMobStruct();
            if ((flashMobStruct == null || (flashMobInfoStruct = flashMobStruct.flashMobInfo) == null || !flashMobInfoStruct.memeFlash) && !getShortVideoContext().LJLLLL()) {
                ShortVideoContext shortVideoContext = getShortVideoContext();
                Intrinsics.checkNotNullParameter(shortVideoContext, "<this>");
                if (!CollectionsKt___CollectionsKt.contains(C554500Li9.LIZ, shortVideoContext.getEditReportModel().getShootWay())) {
                    interfaceC688630Qt0LLLIIL.B().stickerChanges().LIZIZ().observe(this, new AObjectS350S0200000_16(this, interfaceC688630Qt0LLLIIL, 11));
                }
            }
        }
    }

    public final void b3() {
        CharSequence text;
        List listLLLLIL;
        Integer numValueOf;
        Integer numValueOf2;
        CharSequence text2;
        Object parent;
        int measuredWidth;
        final AppCompatEditText titleEt;
        DuxTextView titleTv;
        C23661098u c23661098u;
        DuxTextView titleTv2;
        FlashMobInteractCommonStickerView flashMobView = LLLFF().getFlashMobView();
        Object parent2 = null;
        if (flashMobView != null && (titleTv2 = flashMobView.getTitleTv()) != null) {
            text = titleTv2.getText();
        } else {
            text = null;
        }
        int measuredHeight = 0;
        if (text != null && text.length() != 0 && (c23661098u = this.D) != null) {
            listLLLLIL = c23661098u.LLLLIL();
        } else {
            listLLLLIL = null;
        }
        this.V0 = listLLLLIL;
        C559490LqC.LIZIZ(10L);
        LLJZIJLIL().setKeyboardCallbackEnabled(true);
        LLLL();
        ((View) this.s.getValue()).setVisibility(4);
        LLJLLL().setVisibility(4);
        LLJLLIL().setVisibility(4);
        FlashMobInteractCommonStickerView flashMobView2 = LLLFF().getFlashMobView();
        if (flashMobView2 != null) {
            flashMobView2.V1();
        }
        if (LLLFF().getFlashMobView() != null) {
            getShortVideoContext().LJIIIZ();
        }
        FlashMobInteractCommonStickerView flashMobView3 = LLLFF().getFlashMobView();
        if (flashMobView3 != null) {
            flashMobView3.measure(0, 0);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("width: ");
        FlashMobInteractCommonStickerView flashMobView4 = LLLFF().getFlashMobView();
        if (flashMobView4 != null) {
            numValueOf = Integer.valueOf(flashMobView4.getWidth());
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        sb.append(" mw: ");
        FlashMobInteractCommonStickerView flashMobView5 = LLLFF().getFlashMobView();
        if (flashMobView5 != null) {
            numValueOf2 = Integer.valueOf(flashMobView5.getMeasuredWidth());
        } else {
            numValueOf2 = null;
        }
        sb.append(numValueOf2);
        StringBuilderCache.release(sb);
        FlashMobInteractCommonStickerView flashMobView6 = LLLFF().getFlashMobView();
        if (flashMobView6 != null && (titleTv = flashMobView6.getTitleTv()) != null) {
            text2 = titleTv.getText();
        } else {
            text2 = null;
        }
        if (!TextUtils.isEmpty(text2)) {
            this.Z = String.valueOf(text2);
            LLLLLZL(String.valueOf(text2));
        }
        C743580SzR c743580SzR = this.f10958O;
        FlashMobInteractCommonStickerView flashMobView7 = LLLFF().getFlashMobView();
        if (flashMobView7 != null) {
            parent = flashMobView7.getParent();
        } else {
            parent = null;
        }
        Intrinsics.checkNotNull(parent, "null cannot be cast to non-null type android.widget.FrameLayout");
        int measuredWidth2 = ((View) parent).getMeasuredWidth() / 2;
        FlashMobInteractCommonStickerView flashMobView8 = LLLFF().getFlashMobView();
        if (flashMobView8 != null) {
            measuredWidth = flashMobView8.getMeasuredWidth() / 2;
        } else {
            measuredWidth = 0;
        }
        c743580SzR.LIZLLL = measuredWidth2 - measuredWidth;
        C743580SzR c743580SzR2 = this.f10958O;
        FlashMobInteractCommonStickerView flashMobView9 = LLLFF().getFlashMobView();
        if (flashMobView9 != null) {
            parent2 = flashMobView9.getParent();
        }
        Intrinsics.checkNotNull(parent2, "null cannot be cast to non-null type android.widget.FrameLayout");
        int measuredHeight2 = (((View) parent2).getMeasuredHeight() - this.P) / 2;
        FlashMobInteractCommonStickerView flashMobView10 = LLLFF().getFlashMobView();
        if (flashMobView10 != null) {
            measuredHeight = flashMobView10.getMeasuredHeight() / 2;
        }
        c743580SzR2.LJ = measuredHeight2 - measuredHeight;
        FlashMobInteractCommonStickerView flashMobView11 = LLLFF().getFlashMobView();
        if (flashMobView11 != null && (titleEt = flashMobView11.getTitleEt()) != null) {
            titleEt.setSelection(titleEt.length());
            titleEt.requestFocus();
            if (SupportRecordComponentsLoadOnDemand.LIZ()) {
                C1365670lX8.LIZJ(titleEt.getContext(), titleEt);
            } else {
                TimonTransmit.android_view_View_post(titleEt, new Runnable() { // from class: X.0Szd
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        AppCompatEditText appCompatEditText = titleEt;
                        C1365670lX8.LIZJ(appCompatEditText.getContext(), appCompatEditText);
                    }
                });
            }
            this.p1 = true;
            ViewTreeObserver viewTreeObserver = titleEt.getViewTreeObserver();
            if (viewTreeObserver != null) {
                viewTreeObserver.addOnWindowFocusChangeListener(new ViewTreeObserver.OnWindowFocusChangeListener() { // from class: X.0SzZ
                    @Override // android.view.ViewTreeObserver.OnWindowFocusChangeListener
                    public final void onWindowFocusChanged(boolean z) {
                        if (this.a.p1) {
                            titleEt.requestFocus();
                            AppCompatEditText appCompatEditText = titleEt;
                            C1365670lX8.LIZJ(appCompatEditText.getContext(), appCompatEditText);
                        }
                    }
                });
            }
        }
    }

    public final void LLLLLJLJLL() throws NumberFormatException {
        float rotation;
        float scaleX;
        Editable text;
        String strValueOf;
        AppCompatEditText titleEt;
        Editable text2;
        FlashMobInfoStruct flashMobInfoStruct;
        HashMap<String, String> params;
        HashMap<String, String> params2;
        HashMap<String, String> params3;
        String uid;
        long j;
        DuxTextView titleTv;
        CharSequence text3;
        String string;
        AppCompatEditText titleEt2;
        DuxTextView titleTv2;
        CharSequence text4;
        if (!this.V) {
            return;
        }
        InteractStickerStruct interactStickerStructLJIIIZ = getShortVideoContext().LJIIIZ();
        if (interactStickerStructLJIIIZ == null) {
            interactStickerStructLJIIIZ = new InteractStickerStruct();
            interactStickerStructLJIIIZ.setType(24);
        }
        LinkedList linkedList = new LinkedList();
        NormalTrackTimeStamp normalTrackTimeStamp = new NormalTrackTimeStamp();
        FlashMobInteractCommonStickerView flashMobView = LLLFF().getFlashMobView();
        if (flashMobView != null) {
            rotation = flashMobView.getRotation();
        } else {
            rotation = 0.0f;
        }
        normalTrackTimeStamp.setRotation(rotation);
        FlashMobInteractCommonStickerView flashMobView2 = LLLFF().getFlashMobView();
        if (flashMobView2 != null) {
            scaleX = flashMobView2.getScaleX();
        } else {
            scaleX = 1.0f;
        }
        normalTrackTimeStamp.setScale(Float.valueOf(scaleX));
        PointF centerViewPoint = LLLFF().getCenterViewPoint();
        normalTrackTimeStamp.setX(centerViewPoint.x / LLLFF().getWidth());
        normalTrackTimeStamp.setY(centerViewPoint.y / LLLFF().getHeight());
        normalTrackTimeStamp.setWidth(LLLFF().getContentView().getWidth() * LLLFF().getContentView().getScaleX());
        normalTrackTimeStamp.setHeight(LLLFF().getContentView().getHeight() * LLLFF().getContentView().getScaleY());
        normalTrackTimeStamp.setCheckedPosition(true);
        LLLFF().LJJIII();
        linkedList.add(normalTrackTimeStamp);
        C739590St0.LIZLLL(interactStickerStructLJIIIZ, linkedList);
        String str = "";
        if (LLLLIILLL()) {
            FlashMobInteractCommonStickerView flashMobView3 = LLLFF().getFlashMobView();
            if (flashMobView3 == null || (titleTv2 = flashMobView3.getTitleTv()) == null || (text4 = titleTv2.getText()) == null || (strValueOf = text4.toString()) == null) {
                strValueOf = "";
            }
        } else {
            FlashMobInteractCommonStickerView flashMobView4 = LLLFF().getFlashMobView();
            if (flashMobView4 != null && (titleEt = flashMobView4.getTitleEt()) != null) {
                text = titleEt.getText();
            } else {
                text = null;
            }
            strValueOf = String.valueOf(text);
        }
        FlashMobInteractCommonStickerView flashMobView5 = LLLFF().getFlashMobView();
        if (flashMobView5 != null && (titleEt2 = flashMobView5.getTitleEt()) != null) {
            text2 = titleEt2.getText();
        } else {
            text2 = null;
        }
        if (TextUtils.isEmpty(text2)) {
            FlashMobInteractCommonStickerView flashMobView6 = LLLFF().getFlashMobView();
            if (flashMobView6 != null && (titleTv = flashMobView6.getTitleTv()) != null && (text3 = titleTv.getText()) != null && (string = text3.toString()) != null) {
                str = string;
            }
            strValueOf = str;
        }
        interactStickerStructLJIIIZ.setTextStruct(strValueOf);
        InteractStickerStruct interactStickerStructLJIIIZ2 = getShortVideoContext().LJIIIZ();
        if (interactStickerStructLJIIIZ2 == null || (flashMobInfoStruct = interactStickerStructLJIIIZ2.flashMobInfo) == null) {
            flashMobInfoStruct = new FlashMobInfoStruct();
        }
        flashMobInfoStruct.text = strValueOf;
        if (!flashMobInfoStruct.isJoinMode()) {
            LLLILZ().getClass();
            UrlModel avatarMedium = C2268221DjV.LIZ().getAccountService().getCurUser().getAvatarMedium();
            ArrayList arrayList = new ArrayList();
            if (avatarMedium != null) {
                arrayList.add(avatarMedium);
            }
            flashMobInfoStruct.userAvatarList = arrayList;
            LLLILZ().getClass();
            String uid2 = C2268221DjV.LIZ().getAccountService().getCurUser().getUid();
            if (uid2 != null) {
                j = Long.parseLong(uid2);
            } else {
                j = 0;
            }
            flashMobInfoStruct.creatorUid = j;
        }
        RecordFlashMobStickerViewModel recordFlashMobStickerViewModelLLLILZ = LLLILZ();
        recordFlashMobStickerViewModelLLLILZ.getClass();
        StringBuilder sb = new StringBuilder();
        sb.append('[');
        Iterator<C743770Szk> it = recordFlashMobStickerViewModelLLLILZ.k.iterator();
        while (it.hasNext()) {
            User user = it.next().LIZ;
            if (user != null) {
                uid = user.getUid();
            } else {
                uid = null;
            }
            sb.append(uid);
            sb.append(',');
        }
        if (StringsKt__StringsKt.endsWith$default((CharSequence) sb, ',', false, 2, (Object) null)) {
            sb.deleteCharAt(sb.length() - 1);
        }
        sb.append(']');
        String string2 = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
        flashMobInfoStruct.selectedFriendIds = string2;
        ArrayList<C743770Szk> arrayList2 = LLLILZ().k;
        ArrayList arrayList3 = new ArrayList();
        Iterator<C743770Szk> it2 = arrayList2.iterator();
        while (it2.hasNext()) {
            C743770Szk next = it2.next();
            if (next.LIZ != null) {
                arrayList3.add(next);
            }
        }
        ArrayList arrayList4 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList3, 10));
        Iterator it3 = arrayList3.iterator();
        while (it3.hasNext()) {
            User user2 = ((C743770Szk) it3.next()).LIZ;
            Intrinsics.checkNotNull(user2);
            arrayList4.add(user2);
        }
        flashMobInfoStruct.selectedFriends = arrayList4;
        flashMobInfoStruct.forceInsertInspirationIndex = LLLILZ().d;
        interactStickerStructLJIIIZ.flashMobInfo = flashMobInfoStruct;
        getShortVideoContext().getEditReportModel().setFlashMobStruct(interactStickerStructLJIIIZ);
        InteractStickerStruct flashMobStruct = getShortVideoContext().getEditReportModel().getFlashMobStruct();
        if (flashMobStruct != null && (params3 = flashMobStruct.getParams()) != null) {
            params3.put("flash_mob_title_from", LLL());
        }
        InteractStickerStruct flashMobStruct2 = getShortVideoContext().getEditReportModel().getFlashMobStruct();
        if (flashMobStruct2 != null && (params2 = flashMobStruct2.getParams()) != null) {
            params2.put("flash_report_delay", String.valueOf(this.L0));
        }
        InteractStickerStruct flashMobStruct3 = getShortVideoContext().getEditReportModel().getFlashMobStruct();
        if (flashMobStruct3 != null && (params = flashMobStruct3.getParams()) != null) {
            params.put("join_from_flash_mob_title", this.P0);
        }
    }

    public final void LLLLLL(float f) {
        FlashMobInteractCommonStickerView flashMobView = LLLFF().getFlashMobView();
        if (flashMobView != null) {
            flashMobView.setStickerAlpha(f);
        }
    }

    public final String LLLIILIL(long j) {
        try {
            FlashMobUtils flashMobUtils = FlashMobUtils.LIZ;
            Activity activityRequireActivity = requireActivity();
            Intrinsics.checkNotNullExpressionValue(activityRequireActivity, "requireActivity(...)");
            return flashMobUtils.generateTips(activityRequireActivity, j);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.int26.fla1.rec31", "gtipte", "java/lang/Exception", ProfileManager.VERSION);
            return "";
        }
    }

    public final void LLLLLILLIL(boolean z) {
        if (!this.W) {
            this.W = z;
            LLLILZ().o.setValue(Boolean.valueOf(z));
        }
        LLJJL();
    }

    public final void LLLLLLLLL(boolean z) {
        this.V = z;
        LLLILZ().n.setValue(Boolean.valueOf(z));
        if (!z) {
            LLLILZ().q.setValue(null);
        }
    }

    public final void LLLLLZL(String str) {
        FlashMobRecListModule flashMobRecListModule = this.E;
        if (flashMobRecListModule != null) {
            flashMobRecListModule.LIZ(new RecordFlashMobStickerScene$updateStickerTitle$1(this, str));
        } else {
            LLLLZI(this, str);
        }
    }

    public final String LLLLLIL(String str) {
        try {
            String strReplaceAll = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile("\r|\n").matcher(str).replaceAll("");
            Intrinsics.checkNotNullExpressionValue(strReplaceAll, "replaceAll(...)");
            return strReplaceAll;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.int26.fla1.rec31", "remnelin1", "java/lang/Throwable", ProfileManager.VERSION);
            ToolsLogUtil.e(C418520GMl.LIZIZ, O.C("[RecordFlashMobStickerScene.kt removeBlankChar] crash: ", th.getMessage()), th);
            return str;
        }
    }

    public final boolean LLLJIL(InteractStickerStruct interactStickerStruct) {
        if (((interactStickerStruct != null && interactStickerStruct.flashMobInfo != null) || getShortVideoContext().LJIIIZ() != null) && EnableTakeDownFlashMobSticker.getEnable()) {
            requireView().setVisibility(8);
            TimonTransmit.android_view_View_post(this.a.requireView(), new Runnable() { // from class: X.0SzT
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    View viewFindViewById = this.a.a.findViewById(R.id.i7r);
                    if (viewFindViewById != null) {
                        viewFindViewById.setVisibility(8);
                    }
                    RecordFlashMobStickerScene recordFlashMobStickerScene = this.a;
                    ((View) recordFlashMobStickerScene.s.getValue()).setVisibility(8);
                    recordFlashMobStickerScene.LLJLLL().setVisibility(8);
                    recordFlashMobStickerScene.LLJLLIL().setVisibility(8);
                }
            });
            ThreadExtensionKt.postOnUIThread(0L, new ALambdaS847S0100000_16(this, 319));
            getShortVideoContext().LJJLIIIJJIZ(null);
            return true;
        }
        return false;
    }

    public final void LLLLLZ(boolean z) {
        String strP1;
        C680160QfL c680160QfL = this.l;
        KProperty<?>[] kPropertyArr = H1;
        if (c680160QfL.getValue(this, kPropertyArr[7]) != null) {
            InterfaceC689590QuY interfaceC689590QuY = (InterfaceC689590QuY) this.l.getValue(this, kPropertyArr[7]);
            if (interfaceC689590QuY != null) {
                strP1 = interfaceC689590QuY.P1();
            } else {
                strP1 = null;
            }
            FamiliarRecordPageUtil.LIZJ.getClass();
            if (Intrinsics.areEqual(strP1, FamiliarRecordPageUtil.LJIILL) || Intrinsics.areEqual(strP1, FamiliarRecordPageUtil.LJIIL)) {
                return;
            }
        }
        if (z) {
            SceneExtensionsKt.LIZLLL(this, new Runnable() { // from class: X.0Sz0
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    long j;
                    FlashMobInfoStruct flashMobInfoStruct;
                    RecordFlashMobStickerScene recordFlashMobStickerScene = this.a;
                    InteractStickerStruct interactStickerStructLJIIIZ = recordFlashMobStickerScene.getShortVideoContext().LJIIIZ();
                    if (interactStickerStructLJIIIZ != null && (flashMobInfoStruct = interactStickerStructLJIIIZ.flashMobInfo) != null) {
                        j = flashMobInfoStruct.count;
                    } else {
                        j = 0;
                    }
                    recordFlashMobStickerScene.LLLLLLZ(Boolean.TRUE, recordFlashMobStickerScene.LLLIILIL(j));
                }
            }, 300L);
        }
        LLLFF().setVisibility(0);
        FlashMobInteractCommonStickerView flashMobView = LLLFF().getFlashMobView();
        if (flashMobView != null) {
            flashMobView.setVisibility(0);
        }
    }

    public final void LLJJIJIIJIL(InteractStickerStruct interactStickerStruct) {
        final String str;
        FlashMobInfoStruct flashMobInfoStruct;
        String string;
        FlashMobInteractCommonStickerView flashMobView;
        AppCompatEditText titleEt;
        FlashMobInteractCommonStickerView flashMobView2;
        AppCompatEditText titleEt2;
        DuxTextView titleTv;
        CharSequence text;
        if (LLLJIL(interactStickerStruct)) {
            return;
        }
        FlashMobInfoStruct flashMobInfoStruct2 = interactStickerStruct.flashMobInfo;
        if (flashMobInfoStruct2 != null && (str = flashMobInfoStruct2.text) != null && str.length() != 0) {
            if (this.V) {
                FlashMobInteractCommonStickerView flashMobView3 = LLLFF().getFlashMobView();
                if (flashMobView3 == null || (titleTv = flashMobView3.getTitleTv()) == null || (text = titleTv.getText()) == null || (string = text.toString()) == null) {
                    string = "";
                }
                if (Intrinsics.areEqual(str, string)) {
                    ToolsLogUtil.d(C418520GMl.LIZIZ, "[RecordFlashMobStickerScene.kt onBindingQuickFlashApply] flash bind, reason: 一致 不更新");
                    return;
                }
                ALambdaS542S0200000_17 aLambdaS542S0200000_17 = new ALambdaS542S0200000_17(this, interactStickerStruct, 11);
                if (this.M != null && (flashMobView2 = LLLFF().getFlashMobView()) != null && (titleEt2 = flashMobView2.getTitleEt()) != null) {
                    titleEt2.removeTextChangedListener(this.M);
                }
                aLambdaS542S0200000_17.invoke();
                if (this.M != null && (flashMobView = LLLFF().getFlashMobView()) != null && (titleEt = flashMobView.getTitleEt()) != null) {
                    titleEt.addTextChangedListener(this.M);
                }
                ToolsLogUtil.d(C418520GMl.LIZIZ, "[RecordFlashMobStickerScene.kt onBindingQuickFlashApply] flash bind, reason: 更新已有挑战");
                return;
            }
            getShortVideoContext().LJJLIIIJJIZ(interactStickerStruct);
            final FlashMobInteractCommonStickerView flashMobView4 = LLLFF().getFlashMobView();
            if (flashMobView4 != null) {
                LLLFF().setVisibility(4);
                InteractStickerStruct interactStickerStructLJIIIZ = getShortVideoContext().LJIIIZ();
                if (interactStickerStructLJIIIZ != null && (flashMobInfoStruct = interactStickerStructLJIIIZ.flashMobInfo) != null) {
                    String str2 = flashMobInfoStruct.text;
                    if (str2 != null) {
                        flashMobInfoStruct.text = LLLLLIL(str2);
                    }
                    flashMobView4.E1(C2268221DjV.LIZ().getAccountService().getCurUser(), flashMobInfoStruct);
                    LLLFF().LJJII(FlashMobInteractCommonStickerView.Companion.getActualDefaultScale() / LLLFF().getScale());
                    flashMobView4.addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: X.0Syr
                        @Override // android.view.View.OnLayoutChangeListener
                        public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) throws NumberFormatException {
                            PointF[] pointFArrLIZIZ;
                            long j;
                            FlashMobInfoStruct flashMobInfoStruct3;
                            view.removeOnLayoutChangeListener(this);
                            Pair<Float, Float> pairLLJJJ = this.a.LLJJJ();
                            float fFloatValue = pairLLJJJ.getFirst().floatValue();
                            float fFloatValue2 = pairLLJJJ.getSecond().floatValue();
                            flashMobView4.setX(fFloatValue);
                            flashMobView4.setY(fFloatValue2);
                            flashMobView4.e2(str);
                            flashMobView4.setVisibility(0);
                            this.a.LLLFF().setVisibility(0);
                            this.a.LLLLLL(0.7f);
                            MutableLiveData<PointF[]> mutableLiveData = this.a.LLLILZ().q;
                            FlashMobInteractCommonStickerView flashMobView5 = this.a.LLLFF().getFlashMobView();
                            if (flashMobView5 != null) {
                                pointFArrLIZIZ = C739390Ssg.LIZIZ(flashMobView5);
                            } else {
                                pointFArrLIZIZ = null;
                            }
                            mutableLiveData.setValue(pointFArrLIZIZ);
                            if (Intrinsics.areEqual(str, flashMobView4.getTitleTv().getText().toString())) {
                                InteractStickerStruct interactStickerStructLJIIIZ2 = this.a.getShortVideoContext().LJIIIZ();
                                if (interactStickerStructLJIIIZ2 != null && (flashMobInfoStruct3 = interactStickerStructLJIIIZ2.flashMobInfo) != null) {
                                    j = flashMobInfoStruct3.count;
                                } else {
                                    j = 0;
                                }
                                RecordFlashMobStickerScene recordFlashMobStickerScene = this.a;
                                recordFlashMobStickerScene.LLLLLLZ(Boolean.TRUE, recordFlashMobStickerScene.LLLIILIL(j));
                            }
                            this.a.LLLLLJLJLL();
                        }
                    });
                } else {
                    return;
                }
            }
            LLLLLLLLL(true);
            ToolsLogUtil.d(C418520GMl.LIZIZ, "[RecordFlashMobStickerScene.kt onBindingQuickFlashApply] flash bind, 新增挑战");
            return;
        }
        ToolsLogUtil.d(C418520GMl.LIZIZ, "[RecordFlashMobStickerScene.kt addOrUpdateFlashMobSticker] flash bind, reason: text is null");
    }

    public final void LLLIZZ(final FlashMobExtraData flashMobExtraData) {
        String str;
        String str2;
        HashMap<String, String> params;
        FlashMobInfoStruct flashMobInfoStruct;
        FlashMobInfoStruct flashMobInfoStruct2;
        String flashMobTitle = flashMobExtraData.getFlashMobTitle();
        int iIntValue = 0;
        if (flashMobTitle != null && LoaderUtil.INSTANCE.isNotNullOrEmpty(flashMobTitle)) {
            InteractStickerStruct interactStickerStruct = new InteractStickerStruct();
            FlashMobInfoStruct flashMobInfoStruct3 = new FlashMobInfoStruct();
            flashMobInfoStruct3.id = flashMobExtraData.getFlashMobId();
            flashMobInfoStruct3.text = flashMobExtraData.getFlashMobTitle();
            flashMobInfoStruct3.isJoinMode = true;
            Integer type = flashMobExtraData.getType();
            if (type != null) {
                iIntValue = type.intValue();
            }
            flashMobInfoStruct3.type = iIntValue;
            interactStickerStruct.setType(24);
            LoaderUtil loaderUtil = LoaderUtil.INSTANCE;
            InteractStickerStruct interactStickerStructLJIIIZ = getShortVideoContext().LJIIIZ();
            String str3 = null;
            if (interactStickerStructLJIIIZ != null && (flashMobInfoStruct2 = interactStickerStructLJIIIZ.flashMobInfo) != null) {
                str = flashMobInfoStruct2.typeExtra;
            } else {
                str = null;
            }
            if (loaderUtil.isNotNullOrEmpty(str)) {
                InteractStickerStruct interactStickerStructLJIIIZ2 = getShortVideoContext().LJIIIZ();
                if (interactStickerStructLJIIIZ2 != null && (flashMobInfoStruct = interactStickerStructLJIIIZ2.flashMobInfo) != null) {
                    str3 = flashMobInfoStruct.typeExtra;
                }
                flashMobInfoStruct3.typeExtra = str3;
            }
            interactStickerStruct.flashMobInfo = flashMobInfoStruct3;
            C743250Syu.LIZ(interactStickerStruct, FlashMobCreateFrom.JOIN);
            getShortVideoContext().LJJLIIIJJIZ(interactStickerStruct);
            InteractStickerStruct interactStickerStructLJIIIZ3 = getShortVideoContext().LJIIIZ();
            if (interactStickerStructLJIIIZ3 == null || (params = interactStickerStructLJIIIZ3.getParams()) == null || (str2 = params.get("flash_mob_title_from")) == null) {
                str2 = "auto";
            }
            this.H0 = str2;
        }
        String flashMobTitle2 = flashMobExtraData.getFlashMobTitle();
        if (flashMobTitle2 == null) {
            flashMobTitle2 = "";
        }
        LLLILZ().Yk1(flashMobTitle2, flashMobExtraData.getFlashMobId(), new InterfaceC2325308x6() { // from class: X.0SzN
            @Override // X.InterfaceC2325308x6
            public final void LIZ(Throwable e) {
                String flashMobTitle3;
                Intrinsics.checkNotNullParameter(e, "e");
                if (this.LIZ.V && (flashMobTitle3 = flashMobExtraData.getFlashMobTitle()) != null && flashMobTitle3.length() == 0) {
                    this.LIZ.LLLLLLLLL(false);
                }
            }

            @Override // X.InterfaceC2325308x6
            public final void LIZIZ(InteractStickerStruct interactStickerStruct2) {
                String str4;
                HashMap<String, String> params2;
                if (interactStickerStruct2 != null) {
                    FlashMobInfoStruct flashMobInfoStruct4 = interactStickerStruct2.flashMobInfo;
                    if (flashMobInfoStruct4 != null) {
                        flashMobInfoStruct4.isJoinMode = true;
                    }
                    FlashMobInteractCommonStickerView flashMobView = this.LIZ.LLLFF().getFlashMobView();
                    if (flashMobView != null && flashMobView.getVisibility() == 0) {
                        this.LIZ.LLLLLZIL(interactStickerStruct2);
                        return;
                    }
                    this.LIZ.getShortVideoContext().LJJLIIIJJIZ(interactStickerStruct2);
                    RecordFlashMobStickerScene recordFlashMobStickerScene = this.LIZ;
                    InteractStickerStruct interactStickerStructLJIIIZ4 = recordFlashMobStickerScene.getShortVideoContext().LJIIIZ();
                    if (interactStickerStructLJIIIZ4 == null || (params2 = interactStickerStructLJIIIZ4.getParams()) == null || (str4 = params2.get("flash_mob_title_from")) == null) {
                        str4 = "auto";
                    }
                    recordFlashMobStickerScene.H0 = str4;
                    this.LIZ.LLLILZLLLI();
                }
            }
        });
    }

    public final void LLLLIL(boolean z) {
        String str;
        FlashMobInfoStruct flashMobInfoStruct;
        String str2;
        FlashMobInfoStruct flashMobInfoStruct2;
        String str3;
        FlashMobInfoStruct flashMobInfoStruct3;
        FlashMobExtraData flashMobExtraData = getShortVideoContext().getEditReportModel().getFlashMobExtraData();
        FlashMobInfoStruct flashMobInfoStruct4 = null;
        if (flashMobExtraData != null) {
            InteractStickerStruct interactStickerStructLJIIIZ = getShortVideoContext().LJIIIZ();
            if (interactStickerStructLJIIIZ != null && (flashMobInfoStruct3 = interactStickerStructLJIIIZ.flashMobInfo) != null) {
                str3 = flashMobInfoStruct3.id;
            } else {
                str3 = null;
            }
            flashMobExtraData.setFlashMobId(str3);
        }
        FlashMobExtraData flashMobExtraData2 = getShortVideoContext().getEditReportModel().getFlashMobExtraData();
        if (flashMobExtraData2 != null) {
            InteractStickerStruct interactStickerStructLJIIIZ2 = getShortVideoContext().LJIIIZ();
            if (interactStickerStructLJIIIZ2 != null && (flashMobInfoStruct2 = interactStickerStructLJIIIZ2.flashMobInfo) != null) {
                str2 = flashMobInfoStruct2.text;
            } else {
                str2 = null;
            }
            flashMobExtraData2.setFlashMobTitle(str2);
        }
        getShortVideoContext().getEditReportModel().setFlashMobStruct(getShortVideoContext().LJIIIZ());
        String contentType = getShortVideoContext().getEditReportModel().getContentType();
        String contentSource = getShortVideoContext().getEditReportModel().getContentSource();
        String str4 = getShortVideoContext().F;
        String shootWay = getShortVideoContext().getEditReportModel().getShootWay();
        int i = 1;
        int i2 = !LLLLIILLL() ? 1 : 0;
        InteractStickerStruct interactStickerStructLJIIIZ3 = getShortVideoContext().LJIIIZ();
        if (interactStickerStructLJIIIZ3 == null || interactStickerStructLJIIIZ3.flashMobInfo == null) {
            i = 0;
        }
        InteractStickerStruct interactStickerStructLJIIIZ4 = getShortVideoContext().LJIIIZ();
        if (interactStickerStructLJIIIZ4 != null && (flashMobInfoStruct = interactStickerStructLJIIIZ4.flashMobInfo) != null) {
            str = flashMobInfoStruct.id;
        } else {
            str = null;
        }
        InteractStickerStruct interactStickerStructLJIIIZ5 = getShortVideoContext().LJIIIZ();
        if (interactStickerStructLJIIIZ5 != null) {
            flashMobInfoStruct4 = interactStickerStructLJIIIZ5.flashMobInfo;
        }
        FlashMobMobHelper.LIZIZ("flash_mob_status_update", "video_shoot_page", contentType, contentSource, str4, shootWay, "", i2, i, str, flashMobInfoStruct4, new ALambdaS87S0110000_17(this, z, 2));
    }

    public final void LLLLLZIL(InteractStickerStruct interactStickerStruct) {
        String str;
        FlashMobInfoStruct flashMobInfoStruct;
        FlashMobInfoStruct flashMobInfoStruct2;
        FlashMobInfoStruct flashMobInfoStruct3;
        FlashMobInfoStruct flashMobInfoStruct4;
        if (interactStickerStruct != null && (flashMobInfoStruct2 = interactStickerStruct.flashMobInfo) != null) {
            String str2 = flashMobInfoStruct2.text;
            if (str2 == null) {
                str2 = "";
            }
            flashMobInfoStruct2.text = LLLLLIL(str2);
            FlashMobInteractCommonStickerView flashMobView = LLLFF().getFlashMobView();
            if (flashMobView != null) {
                flashMobView.d2(C2268221DjV.LIZ().getAccountService().getCurUser(), flashMobInfoStruct2);
                getShortVideoContext().LJJLIIIJJIZ(interactStickerStruct);
                InteractStickerStruct interactStickerStructLJIIIZ = getShortVideoContext().LJIIIZ();
                if (interactStickerStructLJIIIZ != null && (flashMobInfoStruct4 = interactStickerStructLJIIIZ.flashMobInfo) != null) {
                    flashMobInfoStruct4.isJoinMode = true;
                }
            }
            InteractStickerStruct interactStickerStructLJIIIZ2 = getShortVideoContext().LJIIIZ();
            if (interactStickerStructLJIIIZ2 != null && (flashMobInfoStruct3 = interactStickerStructLJIIIZ2.flashMobInfo) != null) {
                flashMobInfoStruct3.id = flashMobInfoStruct2.id;
            }
        }
        getShortVideoContext().getEditReportModel().setFlashMobStruct(getShortVideoContext().LJIIIZ());
        FlashMobExtraData flashMobExtraData = getShortVideoContext().getEditReportModel().getFlashMobExtraData();
        if (flashMobExtraData != null) {
            InteractStickerStruct interactStickerStructLJIIIZ3 = getShortVideoContext().LJIIIZ();
            if (interactStickerStructLJIIIZ3 != null && (flashMobInfoStruct = interactStickerStructLJIIIZ3.flashMobInfo) != null) {
                str = flashMobInfoStruct.id;
            } else {
                str = null;
            }
            flashMobExtraData.setFlashMobId(str);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v94, types: [X.0Syp, android.text.TextWatcher] */
    @Override // com.bytedance.scene.Scene
    public final void onActivityCreated(Bundle bundle) {
        AppCompatEditText titleEt;
        final AppCompatEditText titleEt2;
        super.onActivityCreated(bundle);
        C728860Sbh c728860Sbh = null;
        if (LLLJIL(null)) {
            return;
        }
        if (C743300Syz.LIZ().getFlashTitleConfig().getStickerTitleMaxLine() == 1 && C706770RhA.LJIIIZ(requireSceneContext()) < MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 360, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))) {
            C743580SzR c743580SzR = this.f10958O;
            FlashMobInteractCommonStickerView.Companion companion = FlashMobInteractCommonStickerView.Companion;
            c743580SzR.LIZ = companion.getActualDefaultScale();
            this.f10958O.LIZIZ = companion.getActualDefaultScale();
        }
        RecordFlashMobStickerViewModel recordFlashMobStickerViewModelLLLILZ = LLLILZ();
        String shootWay = getShortVideoContext().getEditReportModel().getShootWay();
        if (shootWay == null) {
            shootWay = "";
        }
        recordFlashMobStickerViewModelLLLILZ.getClass();
        ((FlashMobInspirationApi) recordFlashMobStickerViewModelLLLILZ.i.getValue()).getInspirationList(shootWay).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS104S0100000_17(new ALambdaS142S1100000_17(recordFlashMobStickerViewModelLLLILZ, shootWay, 4), 4), new AConsumerS104S0100000_17(AFLambdaS373S0000000_17.get$arr$(11), 4));
        ((View) this.s.getValue()).setVisibility(8);
        LLJLLL().setVisibility(8);
        LLJLLIL().setVisibility(8);
        int iLJIILIIL = C706770RhA.LJIILIIL(SceneExtensionsKt.LJ(this));
        ViewGroup.LayoutParams layoutParams = LLJLLL().getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        marginLayoutParams.topMargin = iLJIILIIL;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(LLJLLL(), marginLayoutParams);
        ViewGroup.LayoutParams layoutParams2 = ((View) this.s.getValue()).getLayoutParams();
        Intrinsics.checkNotNull(layoutParams2, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams2;
        marginLayoutParams2.topMargin = iLJIILIIL;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams((View) this.s.getValue(), marginLayoutParams2);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(LLJLLL(), this.r);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnPreDrawListener(LLJZIJLIL().getViewTreeObserver(), new ViewTreeObserver.OnPreDrawListener() { // from class: X.0SzS
            @Override // android.view.ViewTreeObserver.OnPreDrawListener
            public final boolean onPreDraw() {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnPreDrawListener(this.a.LLJZIJLIL().getViewTreeObserver(), this);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(this.a.LLJZIJLIL(), new int[2]);
                final RecordFlashMobStickerScene recordFlashMobStickerScene = this.a;
                SceneExtensionsKt.LIZJ(recordFlashMobStickerScene, new Runnable() { // from class: X.0Szi
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        recordFlashMobStickerScene.LLLLIILL();
                    }
                });
                OnPreDrawLancet.cancelCount = 0;
                return true;
            }
        });
        LLJZIJLIL().LIZ(this.L);
        LLJZIJLIL().setKeyboardCallbackEnabled(false);
        LLLLLLLLLL(LLJLLL(), false);
        User user = C2268221DjV.LIZ().getAccountService().getCurUser();
        if (LLLFF().getFlashMobView() != null) {
            Intrinsics.checkNotNullParameter(user, "user");
        }
        FlashMobInteractCommonStickerView flashMobView = LLLFF().getFlashMobView();
        if (flashMobView != null && (titleEt2 = flashMobView.getTitleEt()) != 0) {
            titleEt2.setGravity(3);
            FlashMobUtils flashMobUtils = FlashMobUtils.LIZ;
            Context context = titleEt2.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            TextPaint paint = titleEt2.getPaint();
            flashMobUtils.getClass();
            FlashMobUtils.LJIIIZ(context, "定位标准定位标准标准.", paint);
            ?? r0 = new TextWatcher() { // from class: X.0Syp
                public String a = "";
                public CharSequence b;

                @Override // android.text.TextWatcher
                public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
                }

                @Override // android.text.TextWatcher
                public final void afterTextChanged(Editable editable) {
                    AppCompatEditText titleEt3;
                    HashMap<String, String> params;
                    AppCompatEditText titleEt4;
                    String flashMobTitleHint;
                    AppCompatEditText titleEt5;
                    AppCompatEditText titleEt6;
                    String string;
                    if (!TextUtils.isEmpty(this.b)) {
                        String string2 = null;
                        if (editable != null) {
                            string = editable.toString();
                        } else {
                            string = null;
                        }
                        CharSequence charSequence = this.b;
                        if (charSequence != null) {
                            string2 = charSequence.toString();
                        }
                        if (!Intrinsics.areEqual(string, string2)) {
                            RecordFlashMobStickerScene recordFlashMobStickerScene = this.c;
                            recordFlashMobStickerScene.b1 = true;
                            recordFlashMobStickerScene.LLLILZ().p.setValue(Boolean.TRUE);
                        }
                    }
                    if (editable == null) {
                        return;
                    }
                    FlashMobInteractCommonStickerView flashMobView2 = this.c.LLLFF().getFlashMobView();
                    if (flashMobView2 != null) {
                        flashMobView2.e2(editable.toString());
                    }
                    FlashMobInteractCommonStickerView flashMobView3 = this.c.LLLFF().getFlashMobView();
                    if (flashMobView3 != null && (titleEt6 = flashMobView3.getTitleEt()) != null) {
                        RecordFlashMobStickerScene recordFlashMobStickerScene2 = this.c;
                        int stickerTitleMaxLine = C743300Syz.LIZ().getFlashTitleConfig().getStickerTitleMaxLine();
                        if (stickerTitleMaxLine == 1) {
                            FlashMobUtils flashMobUtils2 = FlashMobUtils.LIZ;
                            String string3 = editable.toString();
                            TextPaint paint2 = titleEt6.getPaint();
                            Intrinsics.checkNotNullExpressionValue(paint2, "getPaint(...)");
                            FlashMobInteractCommonStickerView flashMobView4 = recordFlashMobStickerScene2.LLLFF().getFlashMobView();
                            Intrinsics.checkNotNull(flashMobView4);
                            flashMobUtils2.getClass();
                            if (FlashMobUtils.LJIIJJI(string3, paint2, flashMobView4)) {
                                recordFlashMobStickerScene2.LLLLLZL(this.a);
                                C559490LqC.LIZIZ(10L);
                            } else {
                                this.a = editable.toString();
                            }
                        } else {
                            FlashMobUtils flashMobUtils3 = FlashMobUtils.LIZ;
                            String string4 = editable.toString();
                            flashMobUtils3.getClass();
                            int iLJ = FlashMobUtils.LJ(titleEt6, string4, 15.0f);
                            String string5 = editable.toString();
                            TextPaint paint3 = titleEt6.getPaint();
                            Intrinsics.checkNotNullExpressionValue(paint3, "getPaint(...)");
                            FlashMobInteractCommonStickerView flashMobView5 = recordFlashMobStickerScene2.LLLFF().getFlashMobView();
                            Intrinsics.checkNotNull(flashMobView5);
                            flashMobUtils3.getClass();
                            if (!FlashMobUtils.LJIIJJI(string5, paint3, flashMobView5) && iLJ <= stickerTitleMaxLine) {
                                this.a = editable.toString();
                            } else {
                                recordFlashMobStickerScene2.LLLLLZL(this.a);
                                C559490LqC.LIZIZ(10L);
                            }
                        }
                    }
                    if (this.a.length() == 0) {
                        FlashMobInteractCommonStickerView flashMobView6 = this.c.LLLFF().getFlashMobView();
                        if (flashMobView6 != null && (titleEt5 = flashMobView6.getTitleEt()) != null) {
                            titleEt5.setGravity(3);
                        }
                        RecordFlashMobStickerScene recordFlashMobStickerScene3 = this.c;
                        recordFlashMobStickerScene3.LLLLLLLLLL(recordFlashMobStickerScene3.LLJLLL(), false);
                    } else {
                        FlashMobInteractCommonStickerView flashMobView7 = this.c.LLLFF().getFlashMobView();
                        if (flashMobView7 != null && (titleEt3 = flashMobView7.getTitleEt()) != null) {
                            titleEt3.setGravity(1);
                        }
                        RecordFlashMobStickerScene recordFlashMobStickerScene4 = this.c;
                        recordFlashMobStickerScene4.LLLLLLLLLL(recordFlashMobStickerScene4.LLJLLL(), true);
                    }
                    FlashMobInteractCommonStickerView flashMobView8 = this.c.LLLFF().getFlashMobView();
                    if (flashMobView8 != null && (titleEt4 = flashMobView8.getTitleEt()) != null) {
                        if (editable.length() == 0) {
                            flashMobTitleHint = C742640Sxv.LIZ().getFlashMobTitleHint();
                        } else {
                            flashMobTitleHint = "";
                        }
                        titleEt4.setHint(flashMobTitleHint);
                    }
                    AppCompatEditText appCompatEditText = titleEt2;
                    final RecordFlashMobStickerScene recordFlashMobStickerScene5 = this.c;
                    TimonTransmit.android_view_View_post(appCompatEditText, new Runnable() { // from class: X.0Syo
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            FlashMobInteractCommonStickerView flashMobView9 = recordFlashMobStickerScene5.LLLFF().getFlashMobView();
                            if (flashMobView9 != null) {
                                RecordFlashMobStickerScene recordFlashMobStickerScene6 = recordFlashMobStickerScene5;
                                FlashMobUtils flashMobUtils4 = FlashMobUtils.LIZ;
                                DuxTextView duxTextView = recordFlashMobStickerScene6.K;
                                flashMobUtils4.getClass();
                                FlashMobUtils.LJIILJJIL(flashMobView9, duxTextView);
                            }
                        }
                    });
                    if (!TextUtils.equals(this.c.Z, editable)) {
                        RecordFlashMobStickerScene recordFlashMobStickerScene6 = this.c;
                        if (recordFlashMobStickerScene6.f10959X) {
                            recordFlashMobStickerScene6.H0 = "input";
                            InteractStickerStruct flashMobStruct = recordFlashMobStickerScene6.getShortVideoContext().getEditReportModel().getFlashMobStruct();
                            if (flashMobStruct != null && (params = flashMobStruct.getParams()) != null) {
                                params.put("flash_mob_title_from", "input");
                            }
                            InteractStickerStruct flashMobStruct2 = this.c.getShortVideoContext().getEditReportModel().getFlashMobStruct();
                            if (flashMobStruct2 != null) {
                                C743250Syu.LIZ(flashMobStruct2, FlashMobCreateFrom.INPUT);
                            }
                        }
                    }
                }

                @Override // android.text.TextWatcher
                public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
                    this.b = charSequence;
                }
            };
            this.M = r0;
            titleEt2.addTextChangedListener(r0);
            titleEt2.setImeOptions(6);
            titleEt2.setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: X.0Sze
                @Override // android.widget.TextView.OnEditorActionListener
                public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
                    this.a.LLJJJIL();
                    return true;
                }
            });
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener((View) this.s.getValue(), this.p);
        LLJLLIL().setPadding(0, LLJLLIL().getPaddingTop(), 0, LLJLLIL().getPaddingBottom());
        ((View) this.u.getValue()).setVisibility(8);
        ((View) this.F.getValue()).setVisibility(8);
        LLLIIIIL().setVisibility(0);
        LLLIIIIL().setLayoutManager(new ItemVisibleLinearLayoutManager(SceneExtensionsKt.LJ(this)));
        InterfaceC2159208Rf interfaceC2159208Rf = new InterfaceC2159208Rf() { // from class: X.0Syl
            @Override // X.InterfaceC2159208Rf
            public final void LIZ(C2306101F8j recommendItem, RecyclerView.ViewHolder holder) {
                boolean z;
                AppCompatEditText titleEt3;
                Editable text;
                Intrinsics.checkNotNullParameter(recommendItem, "recommendItem");
                Intrinsics.checkNotNullParameter(holder, "holder");
                FlashMobInteractCommonStickerView flashMobView2 = this.LIZ.LLLFF().getFlashMobView();
                if (flashMobView2 != null && (titleEt3 = flashMobView2.getTitleEt()) != null && (text = titleEt3.getText()) != null && text.length() != 0) {
                    z = false;
                } else {
                    z = true;
                }
                FlashMobRecListMobHelper.LIZLLL(recommendItem, FlashMobRecScene.FLASH_MOB_EDIT_SCENE, !z, this.LIZ.getShortVideoContext());
            }

            @Override // X.InterfaceC2159208Rf
            public final void LIZIZ(C2306101F8j recommendItem, int i, C2320108wG holder) {
                boolean z;
                AppCompatEditText titleEt3;
                Intrinsics.checkNotNullParameter(recommendItem, "recommendItem");
                Intrinsics.checkNotNullParameter(holder, "holder");
                FlashMobInteractCommonStickerView flashMobView2 = this.LIZ.LLLFF().getFlashMobView();
                Editable text = null;
                if (flashMobView2 != null && (titleEt3 = flashMobView2.getTitleEt()) != null) {
                    text = titleEt3.getText();
                }
                if (text != null && text.length() != 0) {
                    z = false;
                } else {
                    z = true;
                }
                this.LIZ.H0 = "edit_page_recom";
                C559490LqC.LIZIZ(10L);
                FlashMobRecListMobHelper.LJI(recommendItem, FlashMobRecScene.FLASH_MOB_EDIT_SCENE, !z, this.LIZ.getShortVideoContext());
                String strLIZIZ = recommendItem.LIZIZ();
                if (strLIZIZ != null) {
                    RecordFlashMobStickerScene recordFlashMobStickerScene = this.LIZ;
                    Integer numValueOf = Integer.valueOf(i);
                    if (numValueOf.intValue() >= 0) {
                        numValueOf.intValue();
                        recordFlashMobStickerScene.LLLIIIIL().scrollToPosition(i);
                    }
                    recordFlashMobStickerScene.LLLLLZL(strLIZIZ);
                }
            }
        };
        int iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 12.0f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        LLLIIIIL().addItemDecoration(new C2250008kx(iRoundToInt, iRoundToInt));
        this.D = new C23661098u(interfaceC2159208Rf);
        LLLIIIIL().setAdapter(this.D);
        FlashMobInteractCommonStickerView flashMobView2 = LLLFF().getFlashMobView();
        if (flashMobView2 != null && (titleEt = flashMobView2.getTitleEt()) != null) {
            FlashMobRecListModule flashMobRecListModule = new FlashMobRecListModule(titleEt, FlashMobRecScene.FLASH_MOB_EDIT_SCENE, new InterfaceC2306071F8g() { // from class: X.0Syn
                @Override // X.InterfaceC2306071F8g
                public final void LIZ(String query) {
                    Intrinsics.checkNotNullParameter(query, "query");
                }

                @Override // X.InterfaceC2306071F8g
                public final String LJ() {
                    return "";
                }

                @Override // X.InterfaceC2306071F8g
                public final String LIZIZ() {
                    String str = this.LIZ.getShortVideoContext().F;
                    Intrinsics.checkNotNullExpressionValue(str, "getCreationId(...)");
                    return str;
                }

                @Override // X.InterfaceC2306071F8g
                public final void LIZLLL() {
                    C23661098u c23661098u = this.LIZ.D;
                    if (c23661098u == null) {
                        return;
                    }
                    c23661098u.LLLLLJIL();
                    this.LIZ.LLLIIIIL().scrollToPosition(0);
                }

                @Override // X.InterfaceC2306071F8g
                public final void LIZJ(String query, List<C2306101F8j> data, boolean z) {
                    String string;
                    AppCompatEditText titleEt3;
                    Editable text;
                    Intrinsics.checkNotNullParameter(query, "query");
                    Intrinsics.checkNotNullParameter(data, "data");
                    FlashMobInteractCommonStickerView flashMobView3 = this.LIZ.LLLFF().getFlashMobView();
                    if (flashMobView3 == null || (titleEt3 = flashMobView3.getTitleEt()) == null || (text = titleEt3.getText()) == null || (string = text.toString()) == null) {
                        string = query;
                    }
                    if (!z && Intrinsics.areEqual(query, string)) {
                        C23661098u c23661098u = this.LIZ.D;
                        if (c23661098u != null) {
                            c23661098u.LLLLLILLIL(CollectionsKt__CollectionsKt.emptyList());
                            return;
                        }
                        return;
                    }
                    if ((data.size() != 1 || !Intrinsics.areEqual(data.get(0).LIZIZ(), string)) && Intrinsics.areEqual(string, query) && !data.isEmpty()) {
                        C23661098u c23661098u2 = this.LIZ.D;
                        if (c23661098u2 != null) {
                            c23661098u2.LLLLLILLIL(data);
                        }
                        this.LIZ.LLLIIIIL().scrollToPosition(0);
                    }
                }
            });
            this.E = flashMobRecListModule;
            flashMobRecListModule.LIZIZ();
        }
        LLLFF().setLockMode(true);
        C743860Szt c743860Szt = this.w;
        if (c743860Szt == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mBorderLineView");
            c743860Szt = null;
        }
        ViewGroup.LayoutParams layoutParams3 = c743860Szt.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams3, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
        C743860Szt c743860Szt2 = this.w;
        if (c743860Szt2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mBorderLineView");
            c743860Szt2 = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c743860Szt2, layoutParams3);
        ViewGroup viewGroup = this.x;
        if (viewGroup == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mContainer");
            viewGroup = null;
        }
        C743860Szt c743860Szt3 = this.w;
        if (c743860Szt3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mBorderLineView");
            c743860Szt3 = null;
        }
        viewGroup.addView(c743860Szt3);
        ViewGroup viewGroup2 = this.x;
        if (viewGroup2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mContainer");
            viewGroup2 = null;
        }
        Context context2 = viewGroup2.getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        this.v = new C728860Sbh(context2);
        ViewGroup viewGroup3 = this.x;
        if (viewGroup3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mContainer");
            viewGroup3 = null;
        }
        C728860Sbh c728860Sbh2 = this.v;
        if (c728860Sbh2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mDeleteComponent");
        } else {
            c728860Sbh = c728860Sbh2;
        }
        viewGroup3.addView(c728860Sbh.getContentView());
        ((C0R03) this.d.getValue(this, H1[0])).TU(16, new AbstractC707570RiS() { // from class: com.ss.android.ugc.aweme.interactsticker.flashmob.RecordFlashMobStickerScene$getDelegateGestureListener$1
            @Override // X.C1FYZ
            public final C0RCS scene() {
                return new C0RCS() { // from class: X.0Sz3
                };
            }

            @Override // X.AbstractC707570RiS, X.C1FYZ
            public final boolean onTouchEvent(MotionEvent motionEvent) {
                return this.a.LLLFF().LJII(motionEvent);
            }

            @Override // X.AbstractC707580RiT, X.C1FYZ
            public final boolean onDoubleClick(MotionEvent motionEvent) {
                if (!this.a.LLJLIL()) {
                    return false;
                }
                return this.a.LLLFF().LJIIJJI(motionEvent);
            }

            @Override // X.AbstractC707580RiT, X.C1FYZ
            public final boolean onRotation(float f) {
                if (!this.a.LLJLIL()) {
                    return false;
                }
                return this.a.LLLFF().LJIILL(f);
            }

            @Override // X.AbstractC707580RiT, X.C1FYZ
            public final boolean onScaleBegin(ScaleGestureDetector scaleFactor) {
                Intrinsics.checkNotNullParameter(scaleFactor, "scaleFactor");
                if (!this.a.LLJLIL()) {
                    return false;
                }
                return this.a.LLLFF().LJIJ(scaleFactor);
            }

            @Override // X.AbstractC707580RiT, X.C1FYZ
            public final boolean onDown(MotionEvent event) {
                Intrinsics.checkNotNullParameter(event, "event");
                if (!this.a.LLJLIL()) {
                    return false;
                }
                boolean zLJIIL = this.a.LLLFF().LJIIL(event);
                if (zLJIIL) {
                    this.a.LLLLLL(1.0f);
                }
                this.a.b8();
                return zLJIIL;
            }

            @Override // X.AbstractC707580RiT, X.C1FYZ
            public final boolean onRotationBegin(C1FYP detector) {
                Intrinsics.checkNotNullParameter(detector, "detector");
                if (!this.a.LLJLIL()) {
                    return false;
                }
                RecordFlashMobStickerView recordFlashMobStickerViewLLLFF = this.a.LLLFF();
                Context context3 = this.a.LLLFF().getContext();
                Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
                return recordFlashMobStickerViewLLLFF.LJIILLIIL(C1FYO.LIZIZ(detector, context3));
            }

            @Override // X.AbstractC707580RiT, X.C1FYZ
            public final boolean onSingleTapConfirmed(MotionEvent e) {
                boolean zLJIJJ;
                Intrinsics.checkNotNullParameter(e, "e");
                if (!this.a.LLJLIL() || !(zLJIJJ = this.a.LLLFF().LJIJJ())) {
                    return false;
                }
                RecordFlashMobStickerScene recordFlashMobStickerScene = this.a;
                if (!recordFlashMobStickerScene.f10959X) {
                    recordFlashMobStickerScene.b3();
                    RecordFlashMobStickerScene recordFlashMobStickerScene2 = this.a;
                    recordFlashMobStickerScene2.o = "click_sticker";
                    FlashMobMobHelper.LIZ.LJI(recordFlashMobStickerScene2.getShortVideoContext(), this.a.o);
                    return true;
                }
                return zLJIJJ;
            }

            @Override // X.AbstractC707580RiT, X.C1FYZ
            public final boolean onMove(C1FYK detector) {
                Intrinsics.checkNotNullParameter(detector, "detector");
                if (!this.a.LLJLIL()) {
                    return false;
                }
                RecordFlashMobStickerView recordFlashMobStickerViewLLLFF = this.a.LLLFF();
                Context context3 = this.a.LLLFF().getContext();
                Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
                boolean zLJIILJJIL = recordFlashMobStickerViewLLLFF.LJIILJJIL(C1FYO.LIZ(detector, context3));
                if (zLJIILJJIL) {
                    FlashMobStickerMobHelper.LIZ("prop_move", "video_shoot_page", this.a.getShortVideoContext().getEditReportModel().getContentType(), this.a.getShortVideoContext().getEditReportModel().getContentSource(), this.a.getShortVideoContext().F, this.a.getShortVideoContext().getEditReportModel().getShootWay(), null);
                    this.a.LLLL();
                }
                return zLJIILJJIL;
            }

            @Override // X.AbstractC707580RiT, X.C1FYZ
            public final boolean onScale(ScaleGestureDetector scaleFactor) {
                Intrinsics.checkNotNullParameter(scaleFactor, "scaleFactor");
                if (!this.a.LLJLIL()) {
                    return false;
                }
                boolean zLJIIZILJ = this.a.LLLFF().LJIIZILJ(scaleFactor);
                if (zLJIIZILJ) {
                    FlashMobStickerMobHelper.LIZ("prop_adjust", "video_shoot_page", this.a.getShortVideoContext().getEditReportModel().getContentType(), this.a.getShortVideoContext().getEditReportModel().getContentSource(), this.a.getShortVideoContext().F, this.a.getShortVideoContext().getEditReportModel().getShootWay(), new ALambdaS901S0100000_17(scaleFactor, 80));
                }
                return zLJIIZILJ;
            }

            @Override // X.AbstractC707580RiT, X.C1FYZ
            public final boolean onUp(MotionEvent event) {
                Intrinsics.checkNotNullParameter(event, "event");
                if (!this.a.LLJLIL()) {
                    return false;
                }
                this.a.LLLLLLZZ();
                C728860Sbh c728860Sbh3 = this.a.v;
                PointF[] pointFArrLIZIZ = null;
                if (c728860Sbh3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mDeleteComponent");
                    c728860Sbh3 = null;
                }
                c728860Sbh3.hide();
                boolean zLJIJJLI = this.a.LLLFF().LJIJJLI(event);
                if (zLJIJJLI) {
                    MutableLiveData<PointF[]> mutableLiveData = this.a.LLLILZ().q;
                    FlashMobInteractCommonStickerView flashMobView3 = this.a.LLLFF().getFlashMobView();
                    if (flashMobView3 != null) {
                        pointFArrLIZIZ = C739390Ssg.LIZIZ(flashMobView3);
                    }
                    mutableLiveData.setValue(pointFArrLIZIZ);
                }
                final RecordFlashMobStickerScene recordFlashMobStickerScene = this.a;
                SceneExtensionsKt.LIZLLL(recordFlashMobStickerScene, new Runnable() { // from class: X.0Sz2
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() throws NumberFormatException {
                        recordFlashMobStickerScene.LLLLLJLJLL();
                    }
                }, 300L);
                return zLJIJJLI;
            }

            @Override // X.AbstractC707580RiT, X.C1FYZ
            public final boolean onMoveBegin(C1FYK detector, float f, float f2) {
                Intrinsics.checkNotNullParameter(detector, "detector");
                if (!this.a.LLJLIL()) {
                    return false;
                }
                RecordFlashMobStickerView recordFlashMobStickerViewLLLFF = this.a.LLLFF();
                Context context3 = this.a.LLLFF().getContext();
                Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
                C1FYO.LIZ(detector, context3);
                return recordFlashMobStickerViewLLLFF.LJFF();
            }

            @Override // X.AbstractC707580RiT, X.C1FYZ
            public final boolean onFling(MotionEvent e1, MotionEvent e2, float f, float f2) {
                Intrinsics.checkNotNullParameter(e1, "e1");
                Intrinsics.checkNotNullParameter(e2, "e2");
                if (!this.a.LLJLIL()) {
                    return false;
                }
                return this.a.LLLFF().LJIILIIL();
            }

            @Override // X.AbstractC707580RiT, X.C1FYZ
            public final boolean onScroll(MotionEvent e1, MotionEvent e2, float f, float f2) {
                Intrinsics.checkNotNullParameter(e1, "e1");
                Intrinsics.checkNotNullParameter(e2, "e2");
                if (!this.a.LLJLIL()) {
                    return false;
                }
                return this.a.LLLFF().LJIJI();
            }
        });
        LLLFF().setStickerEditListener(new InterfaceC742920SyN() { // from class: X.0SzA
            @Override // X.InterfaceC742920SyN
            public final void LJ() {
            }

            @Override // X.InterfaceC742920SyN
            public final void LJI(boolean z) {
            }

            @Override // X.InterfaceC742920SyN
            public final void LJIIIZ() {
                this.LIZ.LLLLLILLIL(true);
            }

            @Override // X.InterfaceC742920SyN
            public final void onClick() {
                this.LIZ.b3();
                RecordFlashMobStickerScene recordFlashMobStickerScene = this.LIZ;
                recordFlashMobStickerScene.o = "click_sticker";
                FlashMobMobHelper.LIZ.LJI(recordFlashMobStickerScene.getShortVideoContext(), this.LIZ.o);
            }

            @Override // X.InterfaceC742920SyN
            public final PointF LJFF() {
                PointF[] fourAnglePoint = this.LIZ.LLLFF().getFourAnglePoint();
                Iterator it = ArrayIteratorKt.iterator(fourAnglePoint);
                while (it.hasNext()) {
                    PointF pointF = (PointF) it.next();
                    pointF.x += 0.0f;
                    pointF.y += 0.0f;
                }
                C743860Szt c743860Szt4 = this.LIZ.w;
                if (c743860Szt4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mBorderLineView");
                    c743860Szt4 = null;
                }
                return c743860Szt4.LIZJ(fourAnglePoint, 0.0f, 0.0f);
            }

            @Override // X.InterfaceC742920SyN
            public final Float LIZ(float f) {
                C743860Szt c743860Szt4 = this.LIZ.w;
                if (c743860Szt4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mBorderLineView");
                    c743860Szt4 = null;
                }
                return Float.valueOf(c743860Szt4.LIZ(f));
            }

            @Override // X.InterfaceC742920SyN
            public final boolean LIZJ(float f) {
                C743860Szt c743860Szt4 = this.LIZ.w;
                if (c743860Szt4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mBorderLineView");
                    c743860Szt4 = null;
                }
                return c743860Szt4.LIZLLL(this.LIZ.LLLFF().getFourAnglePoint(), f);
            }

            @Override // X.InterfaceC742920SyN
            public final boolean LJIIIIZZ(float f) {
                C743860Szt c743860Szt4 = this.LIZ.w;
                if (c743860Szt4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mBorderLineView");
                    c743860Szt4 = null;
                }
                return c743860Szt4.LJ(this.LIZ.LLLFF().getFourAnglePoint(), f);
            }

            @Override // X.InterfaceC742920SyN
            public final boolean LJII(float f, float f2) {
                C743860Szt c743860Szt4 = this.LIZ.w;
                PointF[] pointFArr = null;
                if (c743860Szt4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mBorderLineView");
                    c743860Szt4 = null;
                }
                RecordFlashMobStickerView recordFlashMobStickerViewLLLFF = this.LIZ.LLLFF();
                FlashMobInteractCommonStickerView flashMobView3 = this.LIZ.LLLFF().getFlashMobView();
                recordFlashMobStickerViewLLLFF.getClass();
                if (flashMobView3 != null) {
                    float width = flashMobView3.getWidth();
                    float height = flashMobView3.getHeight();
                    float x = flashMobView3.getX();
                    float y = flashMobView3.getY();
                    int i = 0;
                    float[] fArr = {0.0f, 0.0f, width, 0.0f, width, height, 0.0f, height};
                    Matrix matrix = new Matrix();
                    matrix.postTranslate(x, y);
                    matrix.postRotate(flashMobView3.getRotation(), flashMobView3.getPivotX() + x, flashMobView3.getPivotY() + y);
                    matrix.postScale(flashMobView3.getScaleX(), flashMobView3.getScaleY(), flashMobView3.getPivotX() + x, flashMobView3.getPivotY() + y);
                    matrix.mapPoints(fArr);
                    pointFArr = new PointF[4];
                    do {
                        int i2 = i * 2;
                        pointFArr[i] = new PointF(fArr[i2], fArr[i2 + 1]);
                        i++;
                    } while (i < 4);
                }
                return c743860Szt4.LJI(pointFArr, f, f2);
            }

            @Override // X.InterfaceC742920SyN
            public final int LIZIZ(boolean z, boolean z2, boolean z3) {
                C743860Szt c743860Szt4 = null;
                if (z) {
                    C743860Szt c743860Szt5 = this.LIZ.w;
                    if (c743860Szt5 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mBorderLineView");
                    } else {
                        c743860Szt4 = c743860Szt5;
                    }
                    c743860Szt4.LIZIZ();
                    return -1;
                }
                C743860Szt c743860Szt6 = this.LIZ.w;
                if (c743860Szt6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mBorderLineView");
                } else {
                    c743860Szt4 = c743860Szt6;
                }
                return c743860Szt4.LJII(this.LIZ.LLLFF().getFourAnglePoint(), z2, z3, true);
            }

            @Override // X.InterfaceC742920SyN
            public final PointF LJIIJ(float f, float f2, boolean z) {
                PointF[] fourAnglePoint = this.LIZ.LLLFF().getFourAnglePoint();
                Iterator it = ArrayIteratorKt.iterator(fourAnglePoint);
                while (it.hasNext()) {
                    PointF pointF = (PointF) it.next();
                    pointF.x += f;
                    pointF.y += f2;
                }
                C743860Szt c743860Szt4 = this.LIZ.w;
                if (c743860Szt4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mBorderLineView");
                    c743860Szt4 = null;
                }
                return c743860Szt4.LJIIJ(fourAnglePoint, f, f2, z);
            }

            @Override // X.InterfaceC742920SyN
            public final int LIZLLL(float f, float f2, RectF helpBox, C726610SVk c726610SVk, C742870SyI view, boolean z) {
                Intrinsics.checkNotNullParameter(view, "view");
                Intrinsics.checkNotNullParameter(helpBox, "helpBox");
                RecordFlashMobStickerScene recordFlashMobStickerScene = this.LIZ;
                if (z) {
                    recordFlashMobStickerScene.LLLLLL(0.7f);
                } else {
                    recordFlashMobStickerScene.LLLLLL(1.0f);
                }
                boolean zLIZ = C726660SVp.LIZ(recordFlashMobStickerScene.S, recordFlashMobStickerScene.LLLFF().getFourAnglePoint());
                PointF centerViewPoint = recordFlashMobStickerScene.LLLFF().getCenterViewPoint();
                C728860Sbh c728860Sbh3 = recordFlashMobStickerScene.v;
                if (c728860Sbh3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mDeleteComponent");
                    c728860Sbh3 = null;
                }
                if (c728860Sbh3.LIZ(((int) centerViewPoint.x) + recordFlashMobStickerScene.Q, ((int) centerViewPoint.y) + recordFlashMobStickerScene.R, z, zLIZ) == 3) {
                    recordFlashMobStickerScene.LLLLLILLIL(true);
                    return 1;
                }
                return 0;
            }
        });
        LLLLIILL();
        LLLILZ().v.observe(this, new AObjectS287S0100000_17(this, 9));
        LLLILZ().u.observe(this, new C509720Js7(new ALambdaS901S0100000_17(this, 83)));
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <VM1 extends JediViewModel<S1>, S1 extends State, R> R withState(VM1 vm1, Function1<? super S1, ? extends R> function1) {
        return (R) BaseJediView.DefaultImpls.LJIJ(this, vm1, function1);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <M1 extends Middleware<S1, PROP1>, PROP1 extends State, S1 extends State, R> R withSubstate(Middleware<S1, PROP1> middleware, Function1<? super PROP1, ? extends R> function1) {
        return (R) BaseJediView.DefaultImpls.LJJ(this, middleware, function1);
    }

    public final void LLJJIJIL(String str, InterfaceC688630Qt0 interfaceC688630Qt0) {
        if (C011E.LIZIZ) {
            ThreadExtensionKt.postOnUIThread(0L, new ALambdaS173S1200000_49(this, str, interfaceC688630Qt0, 1));
        } else if (C011E.LIZ) {
            ThreadExtensionKt.postOnUIThread(0L, new ALambdaS146S1200000_17(this, str, interfaceC688630Qt0, 0));
        } else {
            LLLLJ(str, interfaceC688630Qt0);
        }
    }

    public final void LLLLLLLLLL(TextView textView, boolean z) {
        if (z) {
            textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(textView.getContext().getResources(), R.color.__res_0x7f061be9));
        } else {
            textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(textView.getContext().getResources(), R.color.__res_0x7f061bec));
        }
    }

    public static final void LLLLZI(RecordFlashMobStickerScene recordFlashMobStickerScene, String str) {
        AppCompatEditText titleEt;
        AppCompatEditText titleEt2;
        String strLLLLLIL = recordFlashMobStickerScene.LLLLLIL(str);
        FlashMobInteractCommonStickerView flashMobView = recordFlashMobStickerScene.LLLFF().getFlashMobView();
        if (flashMobView != null && (titleEt2 = flashMobView.getTitleEt()) != null) {
            titleEt2.setText(strLLLLLIL);
        }
        try {
            FlashMobInteractCommonStickerView flashMobView2 = recordFlashMobStickerScene.LLLFF().getFlashMobView();
            if (flashMobView2 != null && (titleEt = flashMobView2.getTitleEt()) != null) {
                titleEt.setSelection(titleEt.length());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.int26.fla1.rec31", "ustitit1ustitit", "java/lang/Exception", ProfileManager.VERSION);
            C743850Szs.LIZJ.LJIILL("RecordFlashMobStickerScene", O.C("recordUpdateStickerTitle#title:", str), e);
        }
    }

    public final void LLLLLLZ(Boolean bool, String str) {
        CharSequence text;
        if (!C743300Syz.LIZ().getFlashMobStickerConfig().getHasFlashTips()) {
            return;
        }
        boolean z = true;
        if (str.length() == 0) {
            return;
        }
        DuxTextView duxTextView = this.K;
        if (duxTextView == null || duxTextView.getVisibility() != 0) {
            z = false;
        }
        if (z) {
            DuxTextView duxTextView2 = this.K;
            if (duxTextView2 != null) {
                text = duxTextView2.getText();
            } else {
                text = null;
            }
            if (Intrinsics.areEqual(text, str)) {
                return;
            }
        }
        if (this.K == null) {
            ViewGroup viewGroup = this.x;
            if (viewGroup == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mContainer");
                viewGroup = null;
            }
            Context context = viewGroup.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            DuxTextView duxTextView3 = new DuxTextView(context, null, 0);
            LLLFF().addView(duxTextView3);
            FlashMobUtils.LIZ.getClass();
            FlashMobUtils.LJIILIIL(duxTextView3);
            this.K = duxTextView3;
            duxTextView3.setId(R.id.i9r);
            SceneContextHookUtil.setViewInvokePoint(duxTextView3, "com.ss.android.ugc.aweme.interactsticker.flashmob.RecordFlashMobStickerScene.showTipsViewActual()");
        }
        DuxTextView duxTextView4 = this.K;
        if (duxTextView4 != null) {
            duxTextView4.setVisibility(4);
        }
        DuxTextView duxTextView5 = this.K;
        if (duxTextView5 != null) {
            duxTextView5.setText(str);
        }
        this.C1 = BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), (CoroutineContext) this.y1.getValue(), null, new RecordFlashMobStickerScene$showTipsViewActual$2(this, bool, null), 2, null);
    }

    /* JADX WARN: Type inference failed for: r0v23, types: [X.0Syq] */
    /* JADX WARN: Type inference failed for: r0v24, types: [X.0Syx] */
    /* JADX WARN: Type inference failed for: r0v25, types: [X.0Szj] */
    /* JADX WARN: Type inference failed for: r0v52, types: [X.0SzL] */
    /* JADX WARN: Type inference failed for: r0v65, types: [X.0SzO] */
    public RecordFlashMobStickerScene(AbstractC2274651Dts rootScene, ObjectContainer diContainer) {
        String strLIZ;
        Intrinsics.checkNotNullParameter(rootScene, "rootScene");
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = rootScene;
        this.b = diContainer;
        KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(RecordFlashMobStickerViewModel.class);
        this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS303S0300000_29(this, orCreateKotlinClass, orCreateKotlinClass, 9));
        this.d = C680170QfM.LIZ(diContainer, C0R03.class);
        this.e = C680170QfM.LIZ(diContainer, ShortVideoContext.class);
        this.f = C680170QfM.LIZ(diContainer, InterfaceC692890Qzs.class);
        this.g = C680170QfM.LIZIZ(diContainer, InterfaceC682780QjZ.class);
        this.h = C680170QfM.LIZ(diContainer, InterfaceC687550QrG.class);
        this.i = C680170QfM.LIZIZ(diContainer, InterfaceC690730QwO.class);
        this.j = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 318));
        this.k = C680170QfM.LIZIZ(diContainer, InterfaceC688630Qt0.class);
        this.l = C680170QfM.LIZIZ(diContainer, InterfaceC689590QuY.class);
        this.o = "";
        this.p = new DebounceOnClickListener() { // from class: X.0Syq
            @Override // com.ss.android.ugc.aweme.utils.DebounceOnClickListener
            public final void doClick(View view) {
                AppCompatEditText titleEt;
                Editable text;
                C559490LqC.LIZIZ(10L);
                this.a.LLLILZJ();
                RecordFlashMobStickerScene recordFlashMobStickerScene = this.a;
                recordFlashMobStickerScene.f10960Y = true;
                try {
                    FlashMobInteractCommonStickerView flashMobView = recordFlashMobStickerScene.LLLFF().getFlashMobView();
                    if (flashMobView != null && (titleEt = flashMobView.getTitleEt()) != null && (text = titleEt.getText()) != null && !TextUtils.equals(text, recordFlashMobStickerScene.Z)) {
                        recordFlashMobStickerScene.LLLLLZL(recordFlashMobStickerScene.Z);
                        List<C2306101F8j> list = recordFlashMobStickerScene.V0;
                        if (list == null) {
                            C23661098u c23661098u = recordFlashMobStickerScene.D;
                            if (c23661098u != null) {
                                c23661098u.LLLLLJIL();
                                if (c23661098u.getItemCount() > 0) {
                                    recordFlashMobStickerScene.LLLIIIIL().scrollToPosition(0);
                                }
                            }
                        } else {
                            C23661098u c23661098u2 = recordFlashMobStickerScene.D;
                            if (c23661098u2 != null) {
                                Intrinsics.checkNotNull(list);
                                c23661098u2.LLLLLILLIL(list);
                                if (c23661098u2.getItemCount() > 0) {
                                    recordFlashMobStickerScene.LLLIIIIL().scrollToPosition(0);
                                }
                            }
                        }
                    }
                    Result.m1866constructorimpl(Unit.INSTANCE);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.int26.fla1.RecordFlashMobStickerScene$cancelClickListener$1", "docl", "java/lang/Throwable", ProfileManager.VERSION);
                    Result.m1866constructorimpl(ResultKt.createFailure(th));
                }
            }
        };
        this.q = new DebounceOnClickListener() { // from class: X.0Syx
            @Override // com.ss.android.ugc.aweme.utils.DebounceOnClickListener
            public final void doClick(View view) {
                C559490LqC.LIZIZ(10L);
                this.a.LLLILZJ();
            }
        };
        this.r = new DebounceOnClickListener() { // from class: X.0Szj
            @Override // com.ss.android.ugc.aweme.utils.DebounceOnClickListener
            public final void doClick(View view) {
                this.a.LLJJJIL();
            }
        };
        this.s = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 316));
        this.f10962t = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 317));
        this.u = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 118));
        this.y = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, BuildConfig.VERSION_CODE));
        this.z = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 116));
        this.A = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 115));
        this.B = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 122));
        this.C = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 123));
        this.F = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 126));
        this.G = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 119));
        this.H = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 120));
        this.I = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 124));
        this.f10957J = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 125));
        this.L = new C0RKH() { // from class: X.0SzL
            @Override // X.C0RKH
            public final void LIZ(int i, boolean z) {
                Editable text;
                boolean z2;
                AppCompatEditText titleEt;
                Editable text2;
                AppCompatEditText titleEt2;
                FlashMobInfoStruct flashMobInfoStruct;
                FlashMobInfoStruct flashMobInfoStruct2;
                final InterfaceC2325308x6 interfaceC2325308x6 = null;
                if (z && i > 0) {
                    RecordFlashMobStickerScene recordFlashMobStickerScene = this.LIZ;
                    recordFlashMobStickerScene.p1 = false;
                    recordFlashMobStickerScene.P = i;
                    C679090Qdc.LIZJ(recordFlashMobStickerScene.LLJLLIL(), 0, 0, 0, Integer.valueOf(i));
                    RecordFlashMobStickerScene recordFlashMobStickerScene2 = this.LIZ;
                    FlashMobInteractCommonStickerView flashMobView = recordFlashMobStickerScene2.LLLFF().getFlashMobView();
                    if (flashMobView != null) {
                        flashMobView.requestLayout();
                    }
                    ThreadExtensionKt.postOnUIThread(0L, new ALambdaS848S0100000_17(recordFlashMobStickerScene2, 117));
                    if (!TextUtils.isEmpty(this.LIZ.Z)) {
                        RecordFlashMobStickerScene recordFlashMobStickerScene3 = this.LIZ;
                        RecordFlashMobStickerScene$keyboardListener$1$onKeyboardStateChanged$1 recordFlashMobStickerScene$keyboardListener$1$onKeyboardStateChanged$1 = new RecordFlashMobStickerScene$keyboardListener$1$onKeyboardStateChanged$1(this.LIZ);
                        if (!recordFlashMobStickerScene3.U) {
                            if (recordFlashMobStickerScene3.D != null && (!((ArrayList) r0.c).isEmpty())) {
                                return;
                            }
                            recordFlashMobStickerScene3.U = true;
                            C743850Szs c743850Szs = C743850Szs.LIZJ;
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("request query: creationId=");
                            sb.append(recordFlashMobStickerScene3.u1);
                            sb.append(", type=1, creationId=");
                            sb.append(recordFlashMobStickerScene3.getShortVideoContext().F);
                            c743850Szs.LJIILIIL("FlashMobRec", "fetchFlashMobDefaultRecData", StringBuilderCache.release(sb));
                            FlashMobRecListNetworkApi.Api api = (FlashMobRecListNetworkApi.Api) ((FlashMobRecListNetworkApi) recordFlashMobStickerScene3.T.getValue()).LIZ.getValue();
                            String str = recordFlashMobStickerScene3.getShortVideoContext().F;
                            Intrinsics.checkNotNullExpressionValue(str, "getCreationId(...)");
                            api.fetchFlashMobRecList(1, "", str, "", "", "", "", "").subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS104S0100000_17(new ALambdaS490S0200000_17(recordFlashMobStickerScene3, (RecordFlashMobStickerScene) recordFlashMobStickerScene$keyboardListener$1$onKeyboardStateChanged$1, (Function1<? super List<C2306101F8j>, Unit>) 54), 3), new AConsumerS104S0100000_17(new ALambdaS896S0100000_12(recordFlashMobStickerScene3, 502), 3));
                            return;
                        }
                        return;
                    }
                    return;
                }
                final RecordFlashMobStickerScene recordFlashMobStickerScene4 = this.LIZ;
                recordFlashMobStickerScene4.getClass();
                recordFlashMobStickerScene4.L0 = 1;
                InteractStickerStruct interactStickerStructLJIIIZ = recordFlashMobStickerScene4.getShortVideoContext().LJIIIZ();
                if (interactStickerStructLJIIIZ != null && (flashMobInfoStruct2 = interactStickerStructLJIIIZ.flashMobInfo) != null) {
                    flashMobInfoStruct2.id = "";
                }
                InteractStickerStruct interactStickerStructLJIIIZ2 = recordFlashMobStickerScene4.getShortVideoContext().LJIIIZ();
                if (interactStickerStructLJIIIZ2 != null && (flashMobInfoStruct = interactStickerStructLJIIIZ2.flashMobInfo) != null) {
                    flashMobInfoStruct.creatorUid = 0L;
                }
                FlashMobInteractCommonStickerView flashMobView2 = recordFlashMobStickerScene4.LLLFF().getFlashMobView();
                if (flashMobView2 != null && (titleEt2 = flashMobView2.getTitleEt()) != null) {
                    text = titleEt2.getText();
                } else {
                    text = null;
                }
                String strValueOf = String.valueOf(text);
                if (!TextUtils.isEmpty(strValueOf)) {
                    recordFlashMobStickerScene4.LLLILZ().Yk1(strValueOf, null, new InterfaceC2325308x6() { // from class: X.0Syt
                        @Override // X.InterfaceC2325308x6
                        public final void LIZ(Throwable e) {
                            HashMap<String, String> params;
                            Intrinsics.checkNotNullParameter(e, "e");
                            RecordFlashMobStickerScene recordFlashMobStickerScene5 = recordFlashMobStickerScene4;
                            recordFlashMobStickerScene5.L0 = 0;
                            InteractStickerStruct flashMobStruct = recordFlashMobStickerScene5.getShortVideoContext().getEditReportModel().getFlashMobStruct();
                            if (flashMobStruct != null && (params = flashMobStruct.getParams()) != null) {
                                params.put("flash_report_delay", String.valueOf(recordFlashMobStickerScene4.L0));
                            }
                            C418520GMl c418520GMl = C418520GMl.LIZIZ;
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("FlashMobStickerEditScene.kt: gatherSameTitle请求失败: ");
                            sb2.append(e.getMessage());
                            C1G59.LJI(c418520GMl, StringBuilderCache.release(sb2));
                            InterfaceC2325308x6 interfaceC2325308x62 = interfaceC2325308x6;
                            if (interfaceC2325308x62 != null) {
                                interfaceC2325308x62.LIZ(e);
                            }
                        }

                        @Override // X.InterfaceC2325308x6
                        public final void LIZIZ(InteractStickerStruct interactStickerStruct) throws NumberFormatException {
                            HashMap<String, String> map;
                            HashMap<String, String> params;
                            FlashMobInfoStruct flashMobInfoStruct3;
                            AppCompatEditText titleEt3;
                            HashMap<String, String> params2;
                            FlashMobInfoStruct flashMobInfoStruct4;
                            FlashMobInfoStruct flashMobInfoStruct5;
                            FlashMobInfoStruct flashMobInfoStruct6;
                            FlashMobInfoStruct flashMobInfoStruct7;
                            FlashMobInteractCommonStickerView flashMobView3;
                            InteractStickerStruct interactStickerStructLJIIIZ3 = recordFlashMobStickerScene4.getShortVideoContext().LJIIIZ();
                            if (interactStickerStructLJIIIZ3 == null || (map = interactStickerStructLJIIIZ3.getParams()) == null) {
                                map = new HashMap<>();
                            }
                            Editable text3 = null;
                            if (interactStickerStruct == null) {
                                recordFlashMobStickerScene4.getShortVideoContext().LJJLIIIJJIZ(null);
                                recordFlashMobStickerScene4.LLLLLJLJLL();
                                InteractStickerStruct interactStickerStructLJIIIZ4 = recordFlashMobStickerScene4.getShortVideoContext().LJIIIZ();
                                if (interactStickerStructLJIIIZ4 != null && (flashMobInfoStruct7 = interactStickerStructLJIIIZ4.flashMobInfo) != null && (flashMobView3 = recordFlashMobStickerScene4.LLLFF().getFlashMobView()) != null) {
                                    flashMobView3.D1(flashMobInfoStruct7);
                                }
                                InteractStickerStruct interactStickerStructLJIIIZ5 = recordFlashMobStickerScene4.getShortVideoContext().LJIIIZ();
                                if (interactStickerStructLJIIIZ5 != null && (flashMobInfoStruct6 = interactStickerStructLJIIIZ5.flashMobInfo) != null) {
                                    flashMobInfoStruct6.isJoinMode = false;
                                }
                                InteractStickerStruct interactStickerStructLJIIIZ6 = recordFlashMobStickerScene4.getShortVideoContext().LJIIIZ();
                                if (interactStickerStructLJIIIZ6 != null) {
                                    interactStickerStructLJIIIZ6.setParams(map);
                                }
                                recordFlashMobStickerScene4.LLLLIL(false);
                            }
                            if (interactStickerStruct != null && (flashMobInfoStruct3 = interactStickerStruct.flashMobInfo) != null) {
                                RecordFlashMobStickerScene recordFlashMobStickerScene5 = recordFlashMobStickerScene4;
                                String str2 = flashMobInfoStruct3.text;
                                if (str2 == null) {
                                    str2 = "";
                                }
                                flashMobInfoStruct3.text = recordFlashMobStickerScene5.LLLLLIL(str2);
                                FlashMobInteractCommonStickerView flashMobView4 = recordFlashMobStickerScene5.LLLFF().getFlashMobView();
                                if (flashMobView4 != null) {
                                    flashMobView4.E1(C2268221DjV.LIZ().getAccountService().getCurUser(), flashMobInfoStruct3);
                                    recordFlashMobStickerScene5.getShortVideoContext().LJJLIIIJJIZ(interactStickerStruct);
                                    InteractStickerStruct interactStickerStructLJIIIZ7 = recordFlashMobStickerScene5.getShortVideoContext().LJIIIZ();
                                    if (interactStickerStructLJIIIZ7 != null && (flashMobInfoStruct5 = interactStickerStructLJIIIZ7.flashMobInfo) != null) {
                                        flashMobInfoStruct5.isJoinMode = true;
                                    }
                                }
                                recordFlashMobStickerScene5.LLLLLJLJLL();
                                InteractStickerStruct interactStickerStructLJIIIZ8 = recordFlashMobStickerScene5.getShortVideoContext().LJIIIZ();
                                if (interactStickerStructLJIIIZ8 != null && (flashMobInfoStruct4 = interactStickerStructLJIIIZ8.flashMobInfo) != null) {
                                    flashMobInfoStruct4.id = flashMobInfoStruct3.id;
                                }
                                InteractStickerStruct interactStickerStructLJIIIZ9 = recordFlashMobStickerScene5.getShortVideoContext().LJIIIZ();
                                if (interactStickerStructLJIIIZ9 != null) {
                                    interactStickerStructLJIIIZ9.setParams(map);
                                }
                                InteractStickerStruct flashMobStruct = recordFlashMobStickerScene5.getShortVideoContext().getEditReportModel().getFlashMobStruct();
                                if (flashMobStruct != null && (params2 = flashMobStruct.getParams()) != null) {
                                    params2.put("flash_mob_title_from", recordFlashMobStickerScene5.LLL());
                                }
                                String str3 = flashMobInfoStruct3.text;
                                FlashMobInteractCommonStickerView flashMobView5 = recordFlashMobStickerScene5.LLLFF().getFlashMobView();
                                if (flashMobView5 != null && (titleEt3 = flashMobView5.getTitleEt()) != null) {
                                    text3 = titleEt3.getText();
                                }
                                TextUtils.equals(str3, text3);
                                recordFlashMobStickerScene5.LLLLIL(true);
                            }
                            RecordFlashMobStickerScene recordFlashMobStickerScene6 = recordFlashMobStickerScene4;
                            recordFlashMobStickerScene6.L0 = 0;
                            InteractStickerStruct flashMobStruct2 = recordFlashMobStickerScene6.getShortVideoContext().getEditReportModel().getFlashMobStruct();
                            if (flashMobStruct2 != null && (params = flashMobStruct2.getParams()) != null) {
                                params.put("flash_report_delay", String.valueOf(recordFlashMobStickerScene4.L0));
                            }
                            recordFlashMobStickerScene4.LLLLLZ(true);
                            InterfaceC2325308x6 interfaceC2325308x62 = interfaceC2325308x6;
                            if (interfaceC2325308x62 != null) {
                                interfaceC2325308x62.LIZIZ(interactStickerStruct);
                            }
                        }
                    });
                }
                RecordFlashMobStickerScene recordFlashMobStickerScene5 = this.LIZ;
                AnimatorListenerAdapter animatorListenerAdapter = new AnimatorListenerAdapter() { // from class: X.0Szm
                    public DelegateAnimatorListener _d_p;
                };
                recordFlashMobStickerScene5.LLJZIJLIL().setKeyboardCallbackEnabled(false);
                recordFlashMobStickerScene5.f10959X = false;
                FlashMobInteractCommonStickerView flashMobView3 = recordFlashMobStickerScene5.LLLFF().getFlashMobView();
                if ((flashMobView3 != null && (titleEt = flashMobView3.getTitleEt()) != null && (text2 = titleEt.getText()) != null && StringsKt__StringsKt.isBlank(text2)) || (!(z2 = recordFlashMobStickerScene5.f10960Y) ? z2 : !recordFlashMobStickerScene5.V)) {
                    recordFlashMobStickerScene5.LLLJL();
                    recordFlashMobStickerScene5.LLLLLILLIL(false);
                    ((View) recordFlashMobStickerScene5.s.getValue()).setVisibility(8);
                    recordFlashMobStickerScene5.LLJLLL().setVisibility(8);
                    recordFlashMobStickerScene5.LLJLLIL().setVisibility(8);
                    recordFlashMobStickerScene5.LLLLLLZZ();
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(recordFlashMobStickerScene5.LLJZIJLIL(), null);
                    recordFlashMobStickerScene5.LLJZIJLIL().setEnabled(false);
                    recordFlashMobStickerScene5.LLJZIJLIL().setClickable(false);
                    recordFlashMobStickerScene5.f10960Y = false;
                } else {
                    FlashMobInteractCommonStickerView flashMobView4 = recordFlashMobStickerScene5.LLLFF().getFlashMobView();
                    if (flashMobView4 != null) {
                        flashMobView4.requestLayout();
                    }
                    ThreadExtensionKt.postOnUIThread(0L, new ALambdaS291S0300000_17(recordFlashMobStickerScene5, flashMobView3, animatorListenerAdapter, 0));
                }
                C23661098u c23661098u = this.LIZ.D;
                if (c23661098u == null) {
                    return;
                }
                c23661098u.LLLLL();
            }
        };
        this.N = new C743580SzR(0.0f, 0.0f, 63);
        this.f10958O = new C743580SzR(1.0f, 1.0f, 60);
        this.T = LazyKt__LazyJVMKt.lazy(AFLambdaS315S0000000_17.get$arr$(57));
        this.Z = "";
        this.P0 = "";
        if (LoaderUtil.INSTANCE.isNotNullOrEmpty(getShortVideoContext().F)) {
            strLIZ = getShortVideoContext().F;
        } else {
            strLIZ = C500380Jd3.LIZ();
        }
        this.u1 = strLIZ;
        this.v1 = "flash_mob_join_challenge";
        this.x1 = new JsEventSubscriber() { // from class: X.0SzO
            @Override // com.bytedance.ies.xbridge.event.JsEventSubscriber
            public void onReceiveJsEvent(Js2NativeEvent jsEvent) {
                String string;
                Editable text;
                HashMap<String, String> params;
                AppCompatEditText titleEt;
                Intrinsics.checkNotNullParameter(jsEvent, "jsEvent");
                XReadableMap params2 = jsEvent.getParams();
                if (params2 != null && (string = params2.getString(MiPushMessage.KEY_TITLE)) != null) {
                    final RecordFlashMobStickerScene recordFlashMobStickerScene = this.a;
                    C559490LqC.LIZIZ(10L);
                    recordFlashMobStickerScene.LLLLLZL(string);
                    RecordFlashMobStickerViewModel recordFlashMobStickerViewModelLLLILZ = recordFlashMobStickerScene.LLLILZ();
                    FlashMobInteractCommonStickerView flashMobView = recordFlashMobStickerScene.LLLFF().getFlashMobView();
                    if (flashMobView != null && (titleEt = flashMobView.getTitleEt()) != null) {
                        text = titleEt.getText();
                    } else {
                        text = null;
                    }
                    recordFlashMobStickerViewModelLLLILZ.Yk1(String.valueOf(text), null, new InterfaceC2325308x6() { // from class: X.0SzP
                        @Override // X.InterfaceC2325308x6
                        public final void LIZ(Throwable e) {
                            Intrinsics.checkNotNullParameter(e, "e");
                            C418520GMl c418520GMl = C418520GMl.LIZIZ;
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("FlashMobStickerEditScene.kt: gatherSameTitle请求失败: ");
                            sb.append(e.getMessage());
                            C1G59.LJI(c418520GMl, StringBuilderCache.release(sb));
                        }

                        @Override // X.InterfaceC2325308x6
                        public final void LIZIZ(InteractStickerStruct interactStickerStruct) {
                            HashMap<String, String> params3;
                            recordFlashMobStickerScene.LLLLLZIL(interactStickerStruct);
                            RecordFlashMobStickerScene recordFlashMobStickerScene2 = recordFlashMobStickerScene;
                            recordFlashMobStickerScene2.H0 = "topboard_select";
                            InteractStickerStruct flashMobStruct = recordFlashMobStickerScene2.getShortVideoContext().getEditReportModel().getFlashMobStruct();
                            if (flashMobStruct != null && (params3 = flashMobStruct.getParams()) != null) {
                                params3.put("flash_mob_title_from", "topboard_select");
                            }
                        }
                    });
                    recordFlashMobStickerScene.H0 = "topboard_select";
                    InteractStickerStruct flashMobStruct = recordFlashMobStickerScene.getShortVideoContext().getEditReportModel().getFlashMobStruct();
                    if (flashMobStruct != null && (params = flashMobStruct.getParams()) != null) {
                        params.put("flash_mob_title_from", "topboard_select");
                    }
                }
            }
        };
        this.y1 = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(635));
    }

    public final void LLLLJ(String str, InterfaceC688630Qt0 interfaceC688630Qt0) {
        FlashMobExtraData flashMobExtraData;
        InteractStickerStruct interactStickerStructLIZ;
        List<C1882970yzU> listLJJLIIIJLJLI;
        C1882970yzU c1882970yzU;
        String str2;
        String str3;
        FlashMobInfoStruct flashMobInfoStruct;
        FlashMobInfoStruct flashMobInfoStruct2;
        C1339120kqJ c1339120kqJ = C1339120kqJ.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("latestWantToUseSticker:applyFlashMob:curEffectId:");
        sb.append(str);
        C1G59.LJIILIIL(c1339120kqJ, StringBuilderCache.release(sb));
        if (getShortVideoContext().getEditReportModel().getFlashMobExtraData() == null) {
            EditReportModel editReportModel = getShortVideoContext().getEditReportModel();
            if (editReportModel != null) {
                InteractStickerStruct value = LLLILZ().u.getValue();
                if (value != null && (flashMobInfoStruct2 = value.flashMobInfo) != null) {
                    str2 = flashMobInfoStruct2.id;
                } else {
                    str2 = null;
                }
                InteractStickerStruct value2 = LLLILZ().u.getValue();
                if (value2 != null && (flashMobInfoStruct = value2.flashMobInfo) != null) {
                    str3 = flashMobInfoStruct.text;
                } else {
                    str3 = null;
                }
                editReportModel.setFlashMobExtraData(new FlashMobExtraData(null, str2, str3, null, Boolean.TRUE, null, null, null, null));
            }
        } else {
            EditReportModel editReportModel2 = getShortVideoContext().getEditReportModel();
            if (editReportModel2 != null && (flashMobExtraData = editReportModel2.getFlashMobExtraData()) != null) {
                flashMobExtraData.setFollowShoot(Boolean.TRUE);
            }
        }
        C743570SzQ c743570SzQ = new C743570SzQ(str, new ALambdaS900S0100000_16(interfaceC688630Qt0, 274), AFLambdaS373S0000000_17.get$arr$(8));
        RecordFlashMobStickerViewModel recordFlashMobStickerViewModelLLLILZ = LLLILZ();
        recordFlashMobStickerViewModelLLLILZ.getClass();
        Boolean value3 = recordFlashMobStickerViewModelLLLILZ.p.getValue();
        Boolean bool = Boolean.TRUE;
        if (!Intrinsics.areEqual(value3, bool)) {
            if (Intrinsics.areEqual(recordFlashMobStickerViewModelLLLILZ.n.getValue(), bool) && !Intrinsics.areEqual(recordFlashMobStickerViewModelLLLILZ.o.getValue(), bool) && !C701330RWe.LJFF(recordFlashMobStickerViewModelLLLILZ.a)) {
                return;
            }
            FlashMobEffectBindResponse flashMobEffectBindResponse = recordFlashMobStickerViewModelLLLILZ.f10964t.get(c743570SzQ.LIZ);
            if (flashMobEffectBindResponse != null && (listLJJLIIIJLJLI = flashMobEffectBindResponse.LJJLIIIJLJLI()) != null && (c1882970yzU = (C1882970yzU) CollectionsKt___CollectionsKt.getOrNull(listLJJLIIIJLJLI, 0)) != null) {
                interactStickerStructLIZ = c1882970yzU.LIZ();
            } else {
                interactStickerStructLIZ = null;
            }
            if (interactStickerStructLIZ != null) {
                if (c743570SzQ.LIZIZ.invoke(c743570SzQ.LIZ).booleanValue()) {
                    recordFlashMobStickerViewModelLLLILZ.u.setValue(C2325508x8.LIZ(C2325508x8.LIZJ(interactStickerStructLIZ), InteractStickerStruct.class));
                } else {
                    recordFlashMobStickerViewModelLLLILZ.al1();
                }
                Iterator it = ((LinkedHashMap) recordFlashMobStickerViewModelLLLILZ.r).values().iterator();
                while (it.hasNext()) {
                    Job.DefaultImpls.cancel$default((Job) it.next(), (CancellationException) null, 1, (Object) null);
                }
                ((LinkedHashMap) recordFlashMobStickerViewModelLLLILZ.r).clear();
                return;
            }
            if (recordFlashMobStickerViewModelLLLILZ.r.containsKey(c743570SzQ.LIZ)) {
                return;
            }
            Iterator it2 = ((LinkedHashMap) recordFlashMobStickerViewModelLLLILZ.r).values().iterator();
            while (it2.hasNext()) {
                Job.DefaultImpls.cancel$default((Job) it2.next(), (CancellationException) null, 1, (Object) null);
            }
            ((LinkedHashMap) recordFlashMobStickerViewModelLLLILZ.r).clear();
            recordFlashMobStickerViewModelLLLILZ.setState(AFLambdaS373S0000000_17.get$arr$(9));
            recordFlashMobStickerViewModelLLLILZ.r.put(c743570SzQ.LIZ, BuildersKt__Builders_commonKt.launch$default(LifecycleKt.getCoroutineScope(recordFlashMobStickerViewModelLLLILZ.c), null, null, new RecordFlashMobStickerViewModel$bindEffectFlashMobSticker$4(recordFlashMobStickerViewModelLLLILZ, c743570SzQ, null), 3, null));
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
        this.x = container;
        int iLIZLLL = AVScreenAdaptPresenter.LIZ.LIZLLL();
        ViewGroup viewGroup = this.x;
        ViewGroup viewGroup2 = null;
        if (viewGroup == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mContainer");
            viewGroup = null;
        }
        int iLJIIIZ = C706770RhA.LJIIIZ(viewGroup.getContext());
        ViewGroup viewGroup3 = this.x;
        if (viewGroup3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mContainer");
        } else {
            viewGroup2 = viewGroup3;
        }
        Pair pair = new Pair(Integer.valueOf(iLJIIIZ), Integer.valueOf(C706770RhA.LJI(viewGroup2.getContext()) - iLIZLLL));
        int iIntValue = ((Number) pair.getFirst()).intValue();
        int iIntValue2 = ((Number) pair.getSecond()).intValue();
        int i = C743860Szt.C;
        Context context = container.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        InterfaceC726820SWf interfaceC726820SWf = C0T31.LIZJ;
        if (interfaceC726820SWf != null) {
            iIntValue2 = interfaceC726820SWf.LIZ();
        }
        this.w = C743500SzJ.LIZ(context, iIntValue, iIntValue2, this.Q, 1, 0.0f, Float.valueOf(201.0f));
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d0fdb, container, false);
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
