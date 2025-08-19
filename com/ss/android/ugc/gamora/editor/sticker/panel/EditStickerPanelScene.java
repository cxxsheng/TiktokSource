package com.ss.android.ugc.gamora.editor.sticker.panel;

import X.AbstractC2260801DUd;
import X.C0GR3;
import X.C0GX3;
import X.C0M4T;
import X.C0R1K;
import X.C0S5C;
import X.C1365670lX8;
import X.C1374550llS;
import X.C1378670ls6;
import X.C1378730lsC;
import X.C1378960lsZ;
import X.C1378980lsb;
import X.C1378990lsc;
import X.C1379050lsi;
import X.C1380820lvZ;
import X.C2268221DjV;
import X.C23659098s;
import X.C420420GTt;
import X.C430240GnD;
import X.C432300GqX;
import X.C470550IQo;
import X.C563750Lx4;
import X.C620802Nn;
import X.C680150QfK;
import X.C680170QfM;
import X.C693630R2o;
import X.C738790Sri;
import X.InterfaceC1354200lEd;
import X.InterfaceC1375510ln0;
import X.InterfaceC1379550ltW;
import X.InterfaceC1379660lth;
import X.InterfaceC1379800ltv;
import X.InterfaceC1380590lvC;
import X.InterfaceC1380640lvH;
import X.InterfaceC497690JWy;
import X.InterfaceC680210QfQ;
import X.InterfaceC716300RwX;
import X.InterfaceC730710Seg;
import X.InterfaceC733950Sju;
import X.InterfaceC737140Sp3;
import X.InterfaceC739180SsL;
import X.InterfaceC765020Tsv;
import X.InterpolatorC699070RNm;
import Y.ACListenerS40S0100000_2;
import Y.ACListenerS53S0100000_16;
import Y.AConsumerS116S0100000_29;
import Y.AObjectS166S0100000_29;
import Y.ASListenerS9S0100000_16;
import Y.AUListenerS28S0101000_29;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Rect;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager.widget.PagerAdapter;
import androidx.viewpager.widget.ViewPager;
import com.GlobalProxyLancet;
import com.bytedance.GamoraAlsExtKt;
import com.bytedance.common.profilesdk.ProfileManager;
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
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.bytedance.scene.ktx.SceneExtensionsKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.NetworkStateManager;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import com.ss.android.ugc.aweme.editSticker.model.StickerMobParams;
import com.ss.android.ugc.aweme.effectplatform.EffectPlatformExtension;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import com.ss.android.ugc.aweme.shortvideo.edit.AiMusicUriFrameViewModel;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.android.ugc.aweme.sticker.CustomSticker;
import com.ss.android.ugc.aweme.sticker.flash_mob.FlashMobMobHelper;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.aweme.utils.CreativeLoginDSLKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.effectmanager.effect.model.ProviderEffect;
import com.ss.android.ugc.gamora.editor.sticker.panel.EditStickerPanelScene;
import com.ss.android.ugc.gamora.editor.sticker.panel.data.InfoStickerItem;
import com.ss.android.ugc.gamora.editor.sticker.panel.ui.MyStickerRecyclerViewContainer;
import com.ss.android.ugc.gamora.editor.sticker.panel.ui.SearchStickerRecyclerViewAdapter;
import com.ss.android.ugc.gamora.editor.sticker.panel.utils.EditStickerPanelMobHelperKt;
import com.ss.android.ugc.gamora.editor.sticker.panel.utils.EditStickerPanelMobHelperKt$mobPageShow$$inlined$mobOpti$1;
import com.ss.android.ugc.gamora.editor.v2.sticker.core.EditStickerAdaptApi;
import com.ss.android.ugc.tools.utils.UIUtils;
import com.ss.android.ugc.tools.view.widget.DoubleColorBallAnimationView;
import com.ss.android.ugc.tools.view.widget.ViewPagerBottomSheetBehavior;
import com.ss.ugc.effectplatform.listener.IEffectPlatformBaseListener;
import com.ss.ugc.effectplatform.model.ExceptionResult;
import com.ss.ugc.effectplatform.model.net.InfoStickerEffect;
import com.ss.ugc.effectplatform.model.net.InfoStickerListModel;
import com.ss.ugc.effectplatform.model.net.InfoStickerListResponse;
import io.reactivex.BackpressureStrategy;
import io.reactivex.Flowable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import io.reactivex.subjects.BehaviorSubject;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.functions.Function6;
import kotlin.jvm.internal.ALambdaS303S0300000_29;
import kotlin.jvm.internal.ALambdaS847S0100000_16;
import kotlin.jvm.internal.ALambdaS860S0100000_29;
import kotlin.jvm.internal.ALambdaS900S0100000_16;
import kotlin.jvm.internal.ALambdaS913S0100000_29;
import kotlin.jvm.internal.ALambdaS953S0100000_16;
import kotlin.jvm.internal.ALambdaS966S0100000_29;
import kotlin.jvm.internal.ALambdaS96S1300000_29;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import kotlin.reflect.KProperty;
import kotlin.reflect.KProperty1;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.GlobalScope;
import t.TimonTransmit;

/* loaded from: classes24.dex */
public final class EditStickerPanelScene extends Scene implements BaseJediView, InterfaceC680210QfQ {
    public static final /* synthetic */ KProperty<Object>[] H0;
    public static final C1378990lsc Z;
    public final Lazy A;
    public final Lazy B;
    public final Lazy C;
    public final Lazy D;
    public final Lazy E;
    public int F;
    public boolean G;
    public boolean H;
    public long I;

    /* renamed from: J, reason: collision with root package name */
    public final MutableLiveData<Integer> f13863J;
    public final C1378730lsC K;
    public final Lazy L;
    public final C680150QfK M;
    public final C680150QfK N;

    /* renamed from: O, reason: collision with root package name */
    public final Lazy f13864O;
    public final Lazy P;
    public final Lazy Q;
    public final Lazy R;
    public final EditStickerPanelScene$stickerClickListener$1 S;
    public final Lazy T;
    public final Lazy U;
    public final String V;
    public final String W;

    /* renamed from: X, reason: collision with root package name */
    public final Lazy f13865X;

    /* renamed from: Y, reason: collision with root package name */
    public final Lazy f13866Y;
    public final ObjectContainer a;
    public final boolean b;
    public final InterfaceC1354200lEd c;
    public final String d;
    public final Map<Integer, C470550IQo> e;
    public InterfaceC1375510ln0 f;
    public final CompositeDisposable g;
    public final Lazy h;
    public final Lazy i;
    public final Lazy j;
    public final Lazy k;
    public final Lazy l;

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f13867m;
    public final Lazy n;
    public final Lazy o;
    public final Lazy p;
    public final Lazy q;
    public final Lazy r;
    public final Lazy s;

    /* renamed from: t, reason: collision with root package name */
    public final Lazy f13868t;
    public final Lazy u;
    public SearchStickerRecyclerViewAdapter v;
    public final Lazy w;
    public final BehaviorSubject<String> x;
    public final Flowable<String> y;
    public final Lazy z;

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

    public final View LLJJIJIL() {
        return (View) this.s.getValue();
    }

    public final LinearLayout LLJJJ() {
        return (LinearLayout) this.i.getValue();
    }

    public final InterfaceC716300RwX LLJJJIL() {
        return (InterfaceC716300RwX) this.M.getValue(this, H0[0]);
    }

    public final EditStickerPanelViewModel LLJJL() {
        return (EditStickerPanelViewModel) this.L.getValue();
    }

    public final VideoPublishEditModel LLJLLIL() {
        return (VideoPublishEditModel) this.N.getValue(this, H0[1]);
    }

    public final EditText LLJLLL() {
        return (EditText) this.r.getValue();
    }

    public final RecyclerView LLJZIJLIL() {
        return (RecyclerView) this.u.getValue();
    }

    public final InterfaceC1379550ltW getDataProvider() {
        return (InterfaceC1379550ltW) this.U.getValue();
    }

    @Override // com.bytedance.jedi.arch.ReceiverHolder
    public final IReceiver getReceiver() {
        JediView.DefaultImpls.getReceiver(this);
        return this;
    }

    public final ViewPager getViewPager() {
        return (ViewPager) this.j.getValue();
    }

    public final void hideKeyboard() {
        C1365670lX8.LIZ(C2268221DjV.LIZIZ(), LLJLLL());
    }

    public final void LLLJIL() {
        PagerAdapter adapter;
        MyStickerRecyclerViewContainer myStickerRecyclerViewContainerLJJ;
        ViewPager viewPager = getViewPager();
        if (viewPager != null) {
            adapter = viewPager.getAdapter();
        } else {
            adapter = null;
        }
        if ((adapter instanceof C1378980lsb) && (myStickerRecyclerViewContainerLJJ = ((C1378980lsb) adapter).LJJ()) != null) {
            myStickerRecyclerViewContainerLJJ.LIZJ(C1374550llS.LIZ());
        }
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(EditStickerPanelScene.class, "editPreviewApi", "getEditPreviewApi()Lcom/ss/android/ugc/gamora/editor/preview/AwemeEditPreviewApi;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(EditStickerPanelScene.class, "publishEditModel", "getPublishEditModel()Lcom/ss/android/ugc/aweme/shortvideo/edit/VideoPublishEditModel;", 0);
        Reflection.property1(propertyReference1Impl2);
        H0 = new KProperty[]{propertyReference1Impl, propertyReference1Impl2};
        Z = new C1378990lsc();
    }

    public final SmartImageView LLJJIJIIJIL() {
        SmartImageView smartImageView = new SmartImageView(SceneExtensionsKt.LJ(this));
        ViewGroup.MarginLayoutParams marginLayoutParams = new ViewGroup.MarginLayoutParams((int) UIUtils.dip2Px(26.0f), (int) UIUtils.dip2Px(26.0f));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(smartImageView, marginLayoutParams);
        int iDip2Px = (int) UIUtils.dip2Px(8.0f);
        marginLayoutParams.setMargins(0, iDip2Px, 0, iDip2Px);
        return smartImageView;
    }

    public final void LLL() {
        View view = (View) this.o.getValue();
        if (view != null) {
            view.setVisibility(0);
        }
        DoubleColorBallAnimationView doubleColorBallAnimationView = (DoubleColorBallAnimationView) this.E.getValue();
        if (doubleColorBallAnimationView != null) {
            doubleColorBallAnimationView.e = false;
        }
        View view2 = (View) this.D.getValue();
        if (view2 != null) {
            view2.setVisibility(8);
        }
    }

    public final void LLLIIL() {
        this.H = true;
        this.G = true;
        LLLILZ();
        final long jCurrentTimeMillis = System.currentTimeMillis();
        final C1378960lsZ c1378960lsZ = new C1378960lsZ();
        String creationId = LLJLLIL().getEditContextModel().getCreationId();
        if (creationId == null) {
            creationId = "";
        }
        c1378960lsZ.LJI = creationId;
        c1378960lsZ.LIZIZ = "search";
        c1378960lsZ.LIZ = "recommend";
        LLJJL().Yk1().LJIILJJIL(0, new IEffectPlatformBaseListener<InfoStickerListResponse>() { // from class: X.0lsX
            @Override // com.ss.ugc.effectplatform.listener.IEffectPlatformBaseListener
            public final void onSuccess(InfoStickerListResponse infoStickerListResponse) {
                boolean zBooleanValue;
                List<InfoStickerEffect> sticker_list;
                SearchStickerRecyclerViewAdapter searchStickerRecyclerViewAdapter;
                SearchStickerRecyclerViewAdapter searchStickerRecyclerViewAdapter2;
                Boolean has_more;
                InfoStickerListResponse response = infoStickerListResponse;
                Intrinsics.checkNotNullParameter(response, "response");
                this.LIZ.LLL();
                EditStickerPanelScene editStickerPanelScene = this.LIZ;
                InfoStickerListModel data = response.getData();
                if (data != null && (has_more = data.getHas_more()) != null) {
                    zBooleanValue = has_more.booleanValue();
                } else {
                    zBooleanValue = true;
                }
                editStickerPanelScene.G = zBooleanValue;
                EditStickerPanelScene editStickerPanelScene2 = this.LIZ;
                if (!editStickerPanelScene2.G && (searchStickerRecyclerViewAdapter2 = editStickerPanelScene2.v) != null) {
                    searchStickerRecyclerViewAdapter2.LLLLJI(true);
                }
                InfoStickerListModel data2 = response.getData();
                if (data2 != null && (sticker_list = data2.getSticker_list()) != null && (searchStickerRecyclerViewAdapter = this.LIZ.v) != null) {
                    searchStickerRecyclerViewAdapter.LLLLLIL(sticker_list);
                }
                C1378960lsZ c1378960lsZ2 = c1378960lsZ;
                long j = jCurrentTimeMillis;
                c1378960lsZ2.LIZLLL = true;
                c1378960lsZ2.LIZJ = System.currentTimeMillis() - j;
                C1379300lt7.LIZJ(c1378960lsZ2);
            }

            @Override // com.ss.ugc.effectplatform.listener.IEffectPlatformBaseListener
            public final void onFail(InfoStickerListResponse infoStickerListResponse, ExceptionResult exception) {
                String message;
                InfoStickerListResponse infoStickerListResponse2 = infoStickerListResponse;
                Intrinsics.checkNotNullParameter(exception, "exception");
                this.LIZ.LLLILZLLLI();
                C1378960lsZ c1378960lsZ2 = c1378960lsZ;
                long j = jCurrentTimeMillis;
                int status_code = 0;
                c1378960lsZ2.LIZLLL = false;
                if (infoStickerListResponse2 != null) {
                    status_code = infoStickerListResponse2.getStatus_code();
                }
                c1378960lsZ2.LJ = status_code;
                if (infoStickerListResponse2 == null || (message = infoStickerListResponse2.getMessage()) == null) {
                    message = "";
                }
                c1378960lsZ2.LJFF = message;
                c1378960lsZ2.LIZJ = System.currentTimeMillis() - j;
                C1379300lt7.LIZJ(c1378960lsZ2);
            }
        });
    }

    public final void LLLILZ() {
        View view = (View) this.o.getValue();
        if (view != null) {
            view.setVisibility(8);
        }
        View view2 = (View) this.z.getValue();
        if (view2 != null) {
            view2.setVisibility(8);
        }
        DoubleColorBallAnimationView doubleColorBallAnimationView = (DoubleColorBallAnimationView) this.E.getValue();
        if (doubleColorBallAnimationView != null) {
            doubleColorBallAnimationView.LIZIZ();
        }
        View view3 = (View) this.D.getValue();
        if (view3 != null) {
            view3.setVisibility(0);
        }
    }

    public final void LLLILZLLLI() {
        LLL();
        hideKeyboard();
        View view = (View) this.z.getValue();
        if (view != null) {
            view.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(C2268221DjV.LIZIZ().getResources(), R.color.__res_0x7f060024));
        }
        View view2 = (View) this.z.getValue();
        if (view2 != null) {
            view2.setVisibility(0);
        }
        View view3 = (View) this.o.getValue();
        if (view3 != null) {
            view3.setVisibility(8);
        }
    }

    @Override // com.bytedance.scene.Scene
    public final void onDestroyView() {
        C1378980lsb c1378980lsb;
        C0GX3 c0gx3;
        super.onDestroyView();
        if (!this.g.isDisposed()) {
            this.g.dispose();
        }
        ComponentCallbacks2 activity = getActivity();
        PagerAdapter adapter = null;
        if ((activity instanceof C0GX3) && (c0gx3 = (C0GX3) activity) != null) {
            c0gx3.LJJIJIIJIL(this.K);
        }
        ViewPager viewPager = getViewPager();
        if (viewPager != null) {
            adapter = viewPager.getAdapter();
        }
        if ((adapter instanceof C1378980lsb) && (c1378980lsb = (C1378980lsb) adapter) != null) {
            c1378980lsb.h.clear();
        }
    }

    public final void LLLILZJ() {
        int currentItem;
        View view;
        Editable text;
        ViewPager viewPager = getViewPager();
        if (viewPager != null) {
            currentItem = viewPager.getCurrentItem();
        } else {
            currentItem = 0;
        }
        LLLIIIIL(currentItem, LLJJL().Yk1().LIZIZ);
        ViewPager viewPager2 = getViewPager();
        if (viewPager2 != null) {
            viewPager2.addOnPageChangeListener((ViewPager.OnPageChangeListener) this.p.getValue());
        }
        this.F = 1;
        View view2 = (View) this.z.getValue();
        if (view2 != null) {
            view2.setVisibility(8);
        }
        View view3 = (View) this.o.getValue();
        if (view3 != null) {
            view3.setVisibility(0);
        }
        View view4 = (View) this.f13867m.getValue();
        if (view4 != null) {
            view4.setVisibility(0);
        }
        View view5 = (View) this.n.getValue();
        if (view5 != null) {
            view5.setVisibility(8);
        }
        View view6 = (View) this.f13868t.getValue();
        if (view6 != null) {
            view6.setVisibility(8);
        }
        EditText editTextLLJLLL = LLJLLL();
        if (editTextLLJLLL != null && (text = editTextLLJLLL.getText()) != null) {
            text.clear();
        }
        EditText editTextLLJLLL2 = LLJLLL();
        if (editTextLLJLLL2 != null) {
            editTextLLJLLL2.clearFocus();
        }
        hideKeyboard();
        if (LLJLLIL().isImageEditMode() && (view = (View) this.q.getValue()) != null) {
            view.setVisibility(8);
        }
    }

    public final void LLLIZZ() {
        RecyclerView.LayoutManager layoutManager;
        this.F = 2;
        View view = (View) this.z.getValue();
        if (view != null) {
            view.setVisibility(8);
        }
        View view2 = (View) this.o.getValue();
        if (view2 != null) {
            view2.setVisibility(0);
        }
        View view3 = (View) this.f13867m.getValue();
        if (view3 != null) {
            view3.setVisibility(8);
        }
        View view4 = (View) this.n.getValue();
        if (view4 != null) {
            view4.setVisibility(0);
        }
        View view5 = (View) this.f13868t.getValue();
        if (view5 != null) {
            view5.setVisibility(0);
        }
        this.G = true;
        RecyclerView recyclerViewLLJZIJLIL = LLJZIJLIL();
        if (recyclerViewLLJZIJLIL != null && (layoutManager = recyclerViewLLJZIJLIL.getLayoutManager()) != null) {
            layoutManager.scrollToPosition(0);
        }
        SearchStickerRecyclerViewAdapter searchStickerRecyclerViewAdapter = this.v;
        if (searchStickerRecyclerViewAdapter != null) {
            searchStickerRecyclerViewAdapter.LLLLJI(false);
        }
        SearchStickerRecyclerViewAdapter searchStickerRecyclerViewAdapter2 = this.v;
        if (searchStickerRecyclerViewAdapter2 != null) {
            searchStickerRecyclerViewAdapter2.LLLLL(false);
        }
        View view6 = (View) this.q.getValue();
        if (view6 != null) {
            view6.setVisibility(0);
        }
        EditText editTextLLJLLL = LLJLLL();
        if (editTextLLJLLL != null) {
            editTextLLJLLL.requestFocus();
        }
        C1365670lX8.LIZIZ(C2268221DjV.LIZIZ(), LLJLLL());
    }

    public static String LLJLIL(EditStickerPanelScene editStickerPanelScene) {
        int currentItem;
        ViewPager viewPager = editStickerPanelScene.getViewPager();
        if (viewPager != null) {
            currentItem = viewPager.getCurrentItem();
        } else {
            currentItem = 0;
        }
        List<C1379050lsi> list = editStickerPanelScene.LLJJL().Yk1().LIZIZ;
        editStickerPanelScene.getClass();
        Z.getClass();
        return C1378990lsc.LIZ(currentItem, list);
    }

    public final void LLLII(final boolean z) {
        LLLILZ();
        Object objLIZ = C23659098s.LIZ(Boolean.valueOf(getDataProvider().LIZJ()), "dy_edit_sticker");
        if (objLIZ == null) {
            objLIZ = "dy_edit_video_sticker";
        }
        String panel = (String) objLIZ;
        InterfaceC1380640lvH interfaceC1380640lvH = new InterfaceC1380640lvH() { // from class: X.0ls7
            @Override // X.InterfaceC1380640lvH
            public final void onFail() {
                try {
                    this.LIZ.LLLILZLLLI();
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.ga.ed.st.pa.EditStickerPanelScene$loadPanelInfo$listener$1", "ofa", "java/lang/Exception", ProfileManager.VERSION);
                    C1G59.LJI(C418520GMl.LIZIZ, "loadPanelInfo failed");
                }
            }

            @Override // X.InterfaceC1380640lvH
            public final void onSuccess(List<C1379050lsi> categorys) {
                Intrinsics.checkNotNullParameter(categorys, "categorys");
                try {
                    this.LIZ.LLL();
                    if (categorys.isEmpty()) {
                        this.LIZ.LLLILZLLLI();
                        return;
                    }
                    if (z) {
                        this.LIZ.LLLILZJ();
                    }
                    this.LIZ.LLLJL(categorys);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.ga.ed.st.pa.EditStickerPanelScene$loadPanelInfo$listener$1", "osu", "java/lang/Exception", ProfileManager.VERSION);
                    ToolsLogUtil.e(C418520GMl.LIZIZ, "loadPanelInfo succeed");
                }
            }
        };
        EditStickerPanelViewModel editStickerPanelViewModelLLJJL = LLJJL();
        editStickerPanelViewModelLLJJL.getClass();
        Intrinsics.checkNotNullParameter(panel, "panel");
        editStickerPanelViewModelLLJJL.Yk1().LJIILLIIL(panel, interfaceC1380640lvH);
    }

    public final void LLLIILIL(String str) {
        if (str.length() == 0) {
            return;
        }
        this.H = false;
        SearchStickerRecyclerViewAdapter searchStickerRecyclerViewAdapter = this.v;
        if (searchStickerRecyclerViewAdapter != null) {
            searchStickerRecyclerViewAdapter.LLLLJI(false);
        }
        SearchStickerRecyclerViewAdapter searchStickerRecyclerViewAdapter2 = this.v;
        if (searchStickerRecyclerViewAdapter2 != null) {
            searchStickerRecyclerViewAdapter2.LLLLL(false);
        }
        final long jCurrentTimeMillis = System.currentTimeMillis();
        final C1378960lsZ c1378960lsZ = new C1378960lsZ();
        String creationId = LLJLLIL().getEditContextModel().getCreationId();
        if (creationId == null) {
            creationId = "";
        }
        c1378960lsZ.LJI = creationId;
        c1378960lsZ.LJII = str;
        c1378960lsZ.LIZ = "search";
        LLJJL().Yk1().LJIJ(str, 0, new IEffectPlatformBaseListener<InfoStickerListResponse>() { // from class: X.0lsV
            @Override // com.ss.ugc.effectplatform.listener.IEffectPlatformBaseListener
            public final void onSuccess(InfoStickerListResponse infoStickerListResponse) {
                List<InfoStickerEffect> sticker_list;
                InfoStickerListModel data;
                boolean zBooleanValue;
                List<InfoStickerEffect> sticker_list2;
                SearchStickerRecyclerViewAdapter searchStickerRecyclerViewAdapter3;
                SearchStickerRecyclerViewAdapter searchStickerRecyclerViewAdapter4;
                Boolean has_more;
                List<InfoStickerEffect> sticker_list3;
                InfoStickerListResponse response = infoStickerListResponse;
                Intrinsics.checkNotNullParameter(response, "response");
                InfoStickerListModel data2 = response.getData();
                if (data2 != null) {
                    sticker_list = data2.getSticker_list();
                } else {
                    sticker_list = null;
                }
                if (sticker_list == null || ((data = response.getData()) != null && (sticker_list3 = data.getSticker_list()) != null && sticker_list3.isEmpty())) {
                    SearchStickerRecyclerViewAdapter searchStickerRecyclerViewAdapter5 = this.LIZ.v;
                    if (searchStickerRecyclerViewAdapter5 != null) {
                        searchStickerRecyclerViewAdapter5.LLLLL(true);
                    }
                    this.LIZ.LLLIIL();
                    return;
                }
                this.LIZ.LLL();
                EditStickerPanelScene editStickerPanelScene = this.LIZ;
                InfoStickerListModel data3 = response.getData();
                if (data3 != null && (has_more = data3.getHas_more()) != null) {
                    zBooleanValue = has_more.booleanValue();
                } else {
                    zBooleanValue = true;
                }
                editStickerPanelScene.G = zBooleanValue;
                EditStickerPanelScene editStickerPanelScene2 = this.LIZ;
                if (!editStickerPanelScene2.G && (searchStickerRecyclerViewAdapter4 = editStickerPanelScene2.v) != null) {
                    searchStickerRecyclerViewAdapter4.LLLLJI(true);
                }
                InfoStickerListModel data4 = response.getData();
                if (data4 != null && (sticker_list2 = data4.getSticker_list()) != null && (searchStickerRecyclerViewAdapter3 = this.LIZ.v) != null) {
                    searchStickerRecyclerViewAdapter3.LLLLLIL(sticker_list2);
                }
                C1378960lsZ c1378960lsZ2 = c1378960lsZ;
                long j = jCurrentTimeMillis;
                c1378960lsZ2.LIZLLL = true;
                c1378960lsZ2.LIZJ = System.currentTimeMillis() - j;
                CreativeMonitorExperiment.LJII("tool_performance_infosticker_search", new ALambdaS913S0100000_29(c1378960lsZ2, 1167));
            }

            @Override // com.ss.ugc.effectplatform.listener.IEffectPlatformBaseListener
            public final void onFail(InfoStickerListResponse infoStickerListResponse, ExceptionResult exception) {
                String message;
                InfoStickerListResponse infoStickerListResponse2 = infoStickerListResponse;
                Intrinsics.checkNotNullParameter(exception, "exception");
                this.LIZ.LLLILZLLLI();
                C1378960lsZ c1378960lsZ2 = c1378960lsZ;
                long j = jCurrentTimeMillis;
                int status_code = 0;
                c1378960lsZ2.LIZLLL = false;
                if (infoStickerListResponse2 != null) {
                    status_code = infoStickerListResponse2.getStatus_code();
                }
                c1378960lsZ2.LJ = status_code;
                if (infoStickerListResponse2 == null || (message = infoStickerListResponse2.getMessage()) == null) {
                    message = "";
                }
                c1378960lsZ2.LJFF = message;
                c1378960lsZ2.LIZJ = System.currentTimeMillis() - j;
                CreativeMonitorExperiment.LJII("tool_performance_infosticker_search", new ALambdaS913S0100000_29(c1378960lsZ2, 1167));
            }
        });
    }

    public final void onStickerViewVisibleEvent(Pair<Boolean, String> pair) {
        int currentItem;
        Float fValueOf;
        LinearLayout linearLayoutLLJJJ;
        if (pair.getFirst().booleanValue()) {
            ViewPager viewPager = getViewPager();
            int measuredHeight = 0;
            if (viewPager != null) {
                currentItem = viewPager.getCurrentItem();
            } else {
                currentItem = 0;
            }
            this.e.put(Integer.valueOf(currentItem), new C470550IQo(System.currentTimeMillis(), currentItem));
            CoordinatorLayout coordinatorLayout = (CoordinatorLayout) this.h.getValue();
            if (coordinatorLayout != null) {
                coordinatorLayout.setVisibility(0);
            }
            LinearLayout linearLayoutLLJJJ2 = LLJJJ();
            if (linearLayoutLLJJJ2 != null) {
                linearLayoutLLJJJ2.setVisibility(0);
            }
            this.F = 1;
            if (NetworkStateManager.getInstance().LIZ()) {
                if (((ArrayList) LLJJL().Yk1().LIZIZ).isEmpty()) {
                    LLLII(true);
                } else {
                    LLLILZJ();
                }
            } else {
                LLLILZLLLI();
            }
            ViewPagerBottomSheetBehavior.from(findViewById(R.id.lu4)).setState(3);
            ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(300L);
            LinearLayout linearLayoutLLJJJ3 = LLJJJ();
            if (linearLayoutLLJJJ3 != null) {
                measuredHeight = linearLayoutLLJJJ3.getMeasuredHeight();
            }
            LinearLayout linearLayoutLLJJJ4 = LLJJJ();
            if (linearLayoutLLJJJ4 != null) {
                fValueOf = Float.valueOf(linearLayoutLLJJJ4.getTranslationY());
            } else {
                fValueOf = null;
            }
            if (Intrinsics.areEqual(fValueOf, 0.0f) && (linearLayoutLLJJJ = LLJJJ()) != null) {
                linearLayoutLLJJJ.setTranslationY(measuredHeight);
            }
            duration.addUpdateListener(new AUListenerS28S0101000_29(measuredHeight, this, 7));
            duration.start();
            EffectPlatformExtension.LJ("sticker_panel");
        } else {
            LLLFF(this, true);
        }
        String second = pair.getSecond();
        if (second != null) {
            EditStickerPanelMobHelperKt.LJIIL(getDataProvider(), second);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x00a9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LLLJL(java.util.List<X.C1379050lsi> r14) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 332
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.gamora.editor.sticker.panel.EditStickerPanelScene.LLLJL(java.util.List):void");
    }

    @Override // com.bytedance.scene.Scene
    public final void onActivityCreated(Bundle bundle) {
        C0GX3 c0gx3;
        CoordinatorLayout.LayoutParams layoutParams;
        super.onActivityCreated(bundle);
        ComponentCallbacks2 activity = getActivity();
        ViewGroup.LayoutParams layoutParams2 = null;
        if (activity instanceof C0GX3) {
            c0gx3 = (C0GX3) activity;
        } else {
            c0gx3 = null;
        }
        if (c0gx3 != null) {
            c0gx3.LJJLIL(this.K);
        }
        CoordinatorLayout coordinatorLayout = (CoordinatorLayout) this.h.getValue();
        if (coordinatorLayout != null) {
            coordinatorLayout.setVisibility(8);
        }
        LinearLayout linearLayoutLLJJJ = LLJJJ();
        if (linearLayoutLLJJJ != null) {
            linearLayoutLLJJJ.setVisibility(8);
        }
        ViewPagerBottomSheetBehavior viewPagerBottomSheetBehaviorFrom = ViewPagerBottomSheetBehavior.from(findViewById(R.id.lu4));
        viewPagerBottomSheetBehaviorFrom.setPeekHeight(0);
        viewPagerBottomSheetBehaviorFrom.setHideable(false);
        LinearLayout linearLayoutLLJJJ2 = LLJJJ();
        if (linearLayoutLLJJJ2 != null) {
            layoutParams2 = linearLayoutLLJJJ2.getLayoutParams();
        }
        if ((layoutParams2 instanceof CoordinatorLayout.LayoutParams) && (layoutParams = (CoordinatorLayout.LayoutParams) layoutParams2) != null) {
            layoutParams.setBehavior(viewPagerBottomSheetBehaviorFrom);
        }
        viewPagerBottomSheetBehaviorFrom.setupViewPager(getViewPager());
        viewPagerBottomSheetBehaviorFrom.setState(3);
        viewPagerBottomSheetBehaviorFrom.setBottomSheetCallback(new AbstractC2260801DUd() { // from class: X.0QSE
            @Override // X.AbstractC2260801DUd
            public final void LIZIZ(View bottomSheet, float f) {
                Intrinsics.checkNotNullParameter(bottomSheet, "bottomSheet");
            }

            @Override // X.AbstractC2260801DUd
            public final void LIZJ(View bottomSheet, int i) {
                int currentItem;
                int currentItem2;
                Intrinsics.checkNotNullParameter(bottomSheet, "bottomSheet");
                if (i != 1) {
                    if (i != 4) {
                        if (i == 5) {
                            String shootWay = this.LIZ.LLJLLIL().getEditReportModel().getShootWay();
                            String strLLJLIL = EditStickerPanelScene.LLJLIL(this.LIZ);
                            ViewPager viewPager = this.LIZ.getViewPager();
                            if (viewPager != null) {
                                currentItem2 = viewPager.getCurrentItem();
                            } else {
                                currentItem2 = 0;
                            }
                            EditStickerPanelMobHelperKt.LJFF(currentItem2 + 1, shootWay, strLLJLIL, "slide");
                            this.LIZ.LLJJJIL().tc(true, false, true);
                            return;
                        }
                        return;
                    }
                    String shootWay2 = this.LIZ.LLJLLIL().getEditReportModel().getShootWay();
                    String strLLJLIL2 = EditStickerPanelScene.LLJLIL(this.LIZ);
                    ViewPager viewPager2 = this.LIZ.getViewPager();
                    if (viewPager2 != null) {
                        currentItem = viewPager2.getCurrentItem();
                    } else {
                        currentItem = 0;
                    }
                    EditStickerPanelMobHelperKt.LJFF(currentItem + 1, shootWay2, strLLJLIL2, "slide");
                    this.LIZ.LLJJJIL().tc(true, false, true);
                    return;
                }
                this.LIZ.hideKeyboard();
            }
        });
        View view = (View) this.l.getValue();
        if (view != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS53S0100000_16(this, 141));
        }
        EditText editTextLLJLLL = LLJLLL();
        if (editTextLLJLLL != null) {
            editTextLLJLLL.addTextChangedListener(new TextWatcher() { // from class: X.0ls9
                @Override // android.text.TextWatcher
                public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
                }

                @Override // android.text.TextWatcher
                public final void afterTextChanged(Editable editable) {
                    String string;
                    Editable text;
                    EditStickerPanelScene editStickerPanelScene = this.a;
                    BehaviorSubject<String> behaviorSubject = editStickerPanelScene.x;
                    EditText editTextLLJLLL2 = editStickerPanelScene.LLJLLL();
                    if (editTextLLJLLL2 == null || (text = editTextLLJLLL2.getText()) == null || (string = text.toString()) == null) {
                        string = "";
                    }
                    behaviorSubject.onNext(string);
                }

                @Override // android.text.TextWatcher
                public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
                    if (charSequence != null) {
                        EditStickerPanelScene editStickerPanelScene = this.a;
                        if (charSequence.length() > 0) {
                            View viewLLJJIJIL = editStickerPanelScene.LLJJIJIL();
                            if (viewLLJJIJIL != null) {
                                viewLLJJIJIL.setVisibility(0);
                                return;
                            }
                            return;
                        }
                        View viewLLJJIJIL2 = editStickerPanelScene.LLJJIJIL();
                        if (viewLLJJIJIL2 == null) {
                            return;
                        }
                        viewLLJJIJIL2.setVisibility(4);
                    }
                }
            });
        }
        EditText editTextLLJLLL2 = LLJLLL();
        if (editTextLLJLLL2 != null) {
            editTextLLJLLL2.setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: X.0lsE
                @Override // android.widget.TextView.OnEditorActionListener
                public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
                    return i == 3;
                }
            });
        }
        View viewLLJJIJIL = LLJJIJIL();
        if (viewLLJJIJIL != null) {
            C563750Lx4.LIZ(viewLLJJIJIL);
        }
        View viewLLJJIJIL2 = LLJJIJIL();
        if (viewLLJJIJIL2 != null) {
            viewLLJJIJIL2.setContentDescription(getString(R.string.__res_0x7f110130));
        }
        View view2 = (View) this.f13868t.getValue();
        if (view2 != null) {
            C563750Lx4.LIZ(view2);
        }
        C0M4T.LIZ(LLJJIJIL());
        C0M4T.LIZ((View) this.f13868t.getValue());
        View viewLLJJIJIL3 = LLJJIJIL();
        if (viewLLJJIJIL3 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewLLJJIJIL3, new ACListenerS40S0100000_2(this, 4427));
        }
        View view3 = (View) this.f13868t.getValue();
        if (view3 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view3, new ACListenerS40S0100000_2(this, 4428));
        }
        Resources resources = getResources();
        Intrinsics.checkNotNullExpressionValue(resources, "getResources(...)");
        this.v = new SearchStickerRecyclerViewAdapter(resources, (InterfaceC1379660lth) this.T.getValue(), getDataProvider(), this.S, (C1378670ls6) this.w.getValue());
        RecyclerView recyclerViewLLJZIJLIL = LLJZIJLIL();
        if (recyclerViewLLJZIJLIL != null) {
            recyclerViewLLJZIJLIL.setAdapter(this.v);
        }
        RecyclerView recyclerViewLLJZIJLIL2 = LLJZIJLIL();
        if (recyclerViewLLJZIJLIL2 != null) {
            new C1380820lvZ(recyclerViewLLJZIJLIL2, new InterfaceC1380590lvC() { // from class: X.0lsA
                @Override // X.InterfaceC1380590lvC
                public final void LIZ(int i) {
                    String id;
                    ArrayList<InfoStickerEffect> arrayList;
                    InfoStickerEffect infoStickerEffect;
                    SearchStickerRecyclerViewAdapter searchStickerRecyclerViewAdapter = this.LIZ.v;
                    if (searchStickerRecyclerViewAdapter != null && (arrayList = searchStickerRecyclerViewAdapter.e) != null && (infoStickerEffect = (InfoStickerEffect) CollectionsKt___CollectionsKt.getOrNull(arrayList, i)) != null) {
                        id = infoStickerEffect.getId();
                    } else {
                        id = null;
                    }
                    EditStickerPanelMobHelperKt.LJIIJ(this.LIZ.getDataProvider(), "search", LiveAudienceAvatarConfig.DEFAULT, "search", id, true, i + 1, null, null, null);
                }
            });
        }
        RecyclerView recyclerViewLLJZIJLIL3 = LLJZIJLIL();
        if (recyclerViewLLJZIJLIL3 != null) {
            recyclerViewLLJZIJLIL3.addItemDecoration(new RecyclerView.ItemDecoration() { // from class: X.0QeX
                public final int a = Math.max(0, (int) (((ScreenUtils.getScreenWidth(ActivityStack.getMainActivity()) - UIUtils.dip2Px(24.0f)) - (UIUtils.dip2Px(75.5f) * 4)) / 3));

                @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
                public final void getItemOffsets(Rect outRect, View view4, RecyclerView parent, RecyclerView.State state) {
                    Intrinsics.checkNotNullParameter(outRect, "outRect");
                    Intrinsics.checkNotNullParameter(view4, "view");
                    Intrinsics.checkNotNullParameter(parent, "parent");
                    Intrinsics.checkNotNullParameter(state, "state");
                    super.getItemOffsets(outRect, view4, parent, state);
                    int childAdapterPosition = parent.getChildAdapterPosition(view4);
                    SearchStickerRecyclerViewAdapter searchStickerRecyclerViewAdapter = this.b.v;
                    if (searchStickerRecyclerViewAdapter != null && searchStickerRecyclerViewAdapter.g) {
                        childAdapterPosition--;
                    }
                    int i = childAdapterPosition % 4;
                    int i2 = this.a;
                    outRect.left = (i * i2) / 4;
                    outRect.right = i2 - (((i + 1) * i2) / 4);
                }
            });
        }
        GridLayoutManager gridLayoutManager = new GridLayoutManager(SceneExtensionsKt.LJ(this), 4);
        gridLayoutManager.setSpanSizeLookup(new GridLayoutManager.SpanSizeLookup() { // from class: X.0lsB
            @Override // androidx.recyclerview.widget.GridLayoutManager.SpanSizeLookup
            public final int getSpanSize(int i) {
                SearchStickerRecyclerViewAdapter searchStickerRecyclerViewAdapter = this.LIZ.v;
                if (searchStickerRecyclerViewAdapter != null && searchStickerRecyclerViewAdapter.getItemViewType(i) == 2) {
                    return 4;
                }
                SearchStickerRecyclerViewAdapter searchStickerRecyclerViewAdapter2 = this.LIZ.v;
                if (searchStickerRecyclerViewAdapter2 == null || searchStickerRecyclerViewAdapter2.getItemViewType(i) != 3) {
                    return 1;
                }
                return 4;
            }
        });
        RecyclerView recyclerViewLLJZIJLIL4 = LLJZIJLIL();
        if (recyclerViewLLJZIJLIL4 != null) {
            recyclerViewLLJZIJLIL4.setLayoutManager(gridLayoutManager);
        }
        RecyclerView recyclerViewLLJZIJLIL5 = LLJZIJLIL();
        if (recyclerViewLLJZIJLIL5 != null) {
            recyclerViewLLJZIJLIL5.addOnScrollListener(new ASListenerS9S0100000_16(this, 8));
        }
        EditText editTextLLJLLL3 = LLJLLL();
        if (editTextLLJLLL3 != null) {
            editTextLLJLLL3.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: X.0liw
                @Override // android.view.View.OnFocusChangeListener
                public final void onFocusChange(View view4, boolean z) {
                    if (z) {
                        this.a.LLLIZZ();
                        this.a.LLLIIL();
                        VideoPublishEditModel videoPublishEditModelLLJLLIL = this.a.LLJLLIL();
                        EditStickerPanelScene editStickerPanelScene = this.a;
                        EditStickerPanelMobHelperKt.LIZIZ(videoPublishEditModelLLJLLIL, editStickerPanelScene.V, editStickerPanelScene.W);
                    }
                }
            });
        }
        this.g.add(this.y.LJII(500L, TimeUnit.MILLISECONDS).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).LJJIJ(new AConsumerS116S0100000_29((Function1) new ALambdaS900S0100000_16(this, 1193), 149)));
        TextView textView = (TextView) this.A.getValue();
        if (textView != null) {
            textView.setText(R.string.__res_0x7f11b48d);
        }
        TextView textView2 = (TextView) this.B.getValue();
        if (textView2 != null) {
            textView2.setText(R.string.__res_0x7f11b489);
        }
        TextView textView3 = (TextView) this.C.getValue();
        if (textView3 != null) {
            textView3.setText(R.string.__res_0x7f11b495);
        }
        View view4 = (View) this.C.getValue();
        if (view4 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view4, new ACListenerS53S0100000_16(this, 140));
        }
        LLLII(false);
        subscribeEvent(LLJJL(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.gamora.editor.sticker.panel.EditStickerPanelScene$bindView$1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((EditStickerPanelState) obj).getStickerViewVisibleEvent();
            }
        }, new SubscriptionConfig(), new ALambdaS953S0100000_16(this, 100));
        subscribeEvent(LLJJL(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.gamora.editor.sticker.panel.EditStickerPanelScene$bindView$3
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((EditStickerPanelState) obj).getSelectEffectEvent();
            }
        }, new SubscriptionConfig(), new ALambdaS966S0100000_29(this, 78));
        subscribeEvent(LLJJL(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.gamora.editor.sticker.panel.EditStickerPanelScene$bindView$5
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((EditStickerPanelState) obj).getLaunchChooseImageActivityEvent();
            }
        }, new SubscriptionConfig(), new ALambdaS953S0100000_16(this, 101));
        subscribeEvent(LLJJL(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.gamora.editor.sticker.panel.EditStickerPanelScene$bindView$7
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((EditStickerPanelState) obj).getLaunchSearchPanel();
            }
        }, new SubscriptionConfig(), new ALambdaS966S0100000_29(this, 79));
        subscribeEvent(LLJJL(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.gamora.editor.sticker.panel.EditStickerPanelScene$bindView$9
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((EditStickerPanelState) obj).getLocationErrorEvent();
            }
        }, new SubscriptionConfig(), new ALambdaS953S0100000_16(this, 97));
        subscribeEvent(LLJJL(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.gamora.editor.sticker.panel.EditStickerPanelScene$bindView$11
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((EditStickerPanelState) obj).getTemperatureErrorEvent();
            }
        }, new SubscriptionConfig(), new ALambdaS953S0100000_16(this, 98));
        subscribeEvent(LLJJL(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.gamora.editor.sticker.panel.EditStickerPanelScene$bindView$13
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((EditStickerPanelState) obj).getHidePanelEvent();
            }
        }, new SubscriptionConfig(), new ALambdaS953S0100000_16(this, 99));
        subscribeEvent(LLJJL(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.gamora.editor.sticker.panel.EditStickerPanelScene$bindView$15
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((EditStickerPanelState) obj).getRefreshCustomStickerEvent();
            }
        }, new SubscriptionConfig(), new ALambdaS966S0100000_29(this, 77));
        ((AiMusicUriFrameViewModel) this.R.getValue()).a.observe(this, new AObjectS166S0100000_29(this, 247));
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <VM1 extends JediViewModel<S1>, S1 extends State, R> R withState(VM1 vm1, Function1<? super S1, ? extends R> function1) {
        return (R) BaseJediView.DefaultImpls.LJIJ(this, vm1, function1);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <M1 extends Middleware<S1, PROP1>, PROP1 extends State, S1 extends State, R> R withSubstate(Middleware<S1, PROP1> middleware, Function1<? super PROP1, ? extends R> function1) {
        return (R) BaseJediView.DefaultImpls.LJJ(this, middleware, function1);
    }

    public static void LLLFF(final EditStickerPanelScene editStickerPanelScene, boolean z) {
        int measuredHeight;
        editStickerPanelScene.getClass();
        ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(300L);
        duration.setInterpolator(new InterpolatorC699070RNm(0.25d, 0.1d, 0.25d));
        LinearLayout linearLayoutLLJJJ = editStickerPanelScene.LLJJJ();
        if (linearLayoutLLJJJ != null) {
            measuredHeight = linearLayoutLLJJJ.getMeasuredHeight();
        } else {
            measuredHeight = 0;
        }
        duration.addUpdateListener(new AUListenerS28S0101000_29(measuredHeight, editStickerPanelScene, 6));
        TimonTransmit.android_animation_Animator_addListener(duration, new AnimatorListenerAdapter() { // from class: X.0ln4
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                LinearLayout linearLayoutLLJJJ2 = this.a.LLJJJ();
                if (linearLayoutLLJJJ2 != null) {
                    linearLayoutLLJJJ2.setVisibility(8);
                    ViewPagerBottomSheetBehavior.from(linearLayoutLLJJJ2).setState(3);
                }
            }
        });
        duration.start();
        TimonTransmit.android_view_View_postDelayed(editStickerPanelScene.getView(), new Runnable() { // from class: X.0lsD
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.getClass();
            }
        }, 1000L);
        editStickerPanelScene.F = 0;
        if (z) {
            editStickerPanelScene.hideKeyboard();
            editStickerPanelScene.LLJJJIL().tc(true, false, true);
        }
        ViewPager viewPager = editStickerPanelScene.getViewPager();
        if (viewPager != null) {
            viewPager.removeOnPageChangeListener((ViewPager.OnPageChangeListener) editStickerPanelScene.p.getValue());
        }
    }

    public final void LLLIIIIL(int i, List<C1379050lsi> list) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - this.I < 300) {
            return;
        }
        this.I = jCurrentTimeMillis;
        this.f13863J.setValue(Integer.valueOf(i));
        Z.getClass();
        String tabName = C1378990lsc.LIZ(i, list);
        Intrinsics.checkNotNullParameter(tabName, "tabName");
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookDefault(), null, new EditStickerPanelMobHelperKt$mobPageShow$$inlined$mobOpti$1(null, LLJLLIL().getEditReportModel().getShootWay(), tabName, i + 1), 2, null);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <S extends State> Disposable subscribe(JediViewModel<S> jediViewModel, SubscriptionConfig<S> subscriptionConfig, Function2<? super IdentitySubscriber, ? super S, Unit> function2) {
        return BaseJediView.DefaultImpls.LJIIIZ(this, jediViewModel, subscriptionConfig, function2);
    }

    @Override // com.bytedance.scene.Scene
    public final View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Intrinsics.checkNotNullParameter(container, "container");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d2dc5, container, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <VM1 extends JediViewModel<S1>, S1 extends State, VM2 extends JediViewModel<S2>, S2 extends State, R> R withState(VM1 vm1, VM2 vm2, Function2<? super S1, ? super S2, ? extends R> function2) {
        return (R) BaseJediView.DefaultImpls.LJIIZILJ(this, vm1, vm2, function2);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <M1 extends Middleware<S1, PROP1>, PROP1 extends State, S1 extends State, M2 extends Middleware<S2, PROP2>, PROP2 extends State, S2 extends State, R> R withSubstate(Middleware<S1, PROP1> middleware, Middleware<S2, PROP2> middleware2, Function2<? super PROP1, ? super PROP2, ? extends R> function2) {
        return (R) BaseJediView.DefaultImpls.LJIL(this, middleware, middleware2, function2);
    }

    /* JADX WARN: Type inference failed for: r0v56, types: [X.0lsC] */
    /* JADX WARN: Type inference failed for: r0v72, types: [com.ss.android.ugc.gamora.editor.sticker.panel.EditStickerPanelScene$stickerClickListener$1] */
    public EditStickerPanelScene(ObjectContainer diContainer, boolean z, InterfaceC1354200lEd stickerRepository) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(stickerRepository, "stickerRepository");
        this.a = diContainer;
        this.b = z;
        this.c = stickerRepository;
        this.d = "";
        this.e = new LinkedHashMap();
        new LinkedHashSet();
        new LinkedHashMap();
        new LinkedHashMap();
        new ArrayList();
        new ArrayList();
        this.g = new CompositeDisposable();
        this.h = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 1211));
        this.i = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 1204));
        this.j = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 1219));
        this.k = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 1217));
        this.l = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 1218));
        this.f13867m = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 1207));
        this.n = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 1154));
        this.o = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 1153));
        this.p = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 1220));
        this.q = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 1212));
        this.r = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 1213));
        this.s = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 1203));
        this.f13868t = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 1150));
        this.u = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 1214));
        this.w = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 1215));
        BehaviorSubject<String> behaviorSubjectCreate = BehaviorSubject.create();
        Intrinsics.checkNotNullExpressionValue(behaviorSubjectCreate, "create(...)");
        this.x = behaviorSubjectCreate;
        this.y = behaviorSubjectCreate.toFlowable(BackpressureStrategy.LATEST);
        this.z = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 1208));
        this.A = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 1155));
        this.B = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 1151));
        this.C = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 1149));
        this.D = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 1152));
        this.E = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 1210));
        this.G = true;
        this.H = true;
        this.f13863J = new MutableLiveData<>();
        this.K = new C0GR3() { // from class: X.0lsC
            @Override // X.C0GR3
            public final boolean onKeyDown(int i, KeyEvent keyEvent) {
                boolean z2 = false;
                if (i == 4) {
                    EditStickerPanelScene editStickerPanelScene = this.a;
                    int i2 = editStickerPanelScene.F;
                    if (i2 == 0) {
                        return false;
                    }
                    z2 = true;
                    if (i2 == 1) {
                        EditStickerPanelScene.LLLFF(editStickerPanelScene, true);
                    } else if (i2 == 2) {
                        editStickerPanelScene.LLLILZJ();
                        return true;
                    }
                }
                return z2;
            }
        };
        KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(EditStickerPanelViewModel.class);
        this.L = LazyKt__LazyJVMKt.lazy(new ALambdaS303S0300000_29(this, orCreateKotlinClass, orCreateKotlinClass, 40));
        this.M = C680170QfM.LIZ(diContainer, InterfaceC716300RwX.class);
        this.N = C680170QfM.LIZ(diContainer, VideoPublishEditModel.class);
        this.f13864O = GamoraAlsExtKt.LIZIZ(this, InterfaceC730710Seg.class);
        this.P = GamoraAlsExtKt.LIZIZ(this, EditStickerAdaptApi.class);
        this.Q = GamoraAlsExtKt.LIZIZ(this, C0S5C.class);
        this.R = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 1147));
        this.S = new InterfaceC1379800ltv() { // from class: com.ss.android.ugc.gamora.editor.sticker.panel.EditStickerPanelScene$stickerClickListener$1
            @Override // X.InterfaceC1379800ltv
            public final void LIZ() {
                this.LIZ.LLLIZZ();
            }

            @Override // X.InterfaceC1379800ltv
            public final void LIZIZ(InfoStickerItem item) {
                LiveData<Function0<InterfaceC733950Sju>> liveDataCe;
                Function0<InterfaceC733950Sju> value;
                InterfaceC733950Sju interfaceC733950SjuInvoke;
                Intrinsics.checkNotNullParameter(item, "item");
                InterfaceC730710Seg interfaceC730710Seg = (InterfaceC730710Seg) this.LIZ.f13864O.getValue();
                if (interfaceC730710Seg != null && (liveDataCe = interfaceC730710Seg.ce()) != null && (value = liveDataCe.getValue()) != null && (interfaceC733950SjuInvoke = value.invoke()) != null && interfaceC733950SjuInvoke.LJIILL()) {
                    C1374550llS.LIZIZ(item);
                    this.LIZ.LLLJIL();
                } else {
                    if (this.LIZ.f13864O.getValue() != null) {
                        return;
                    }
                    C1374550llS.LIZIZ(item);
                    this.LIZ.LLLJIL();
                }
            }

            @Override // X.InterfaceC1379800ltv
            public final void LIZLLL(InfoStickerEffect effect, StickerMobParams stickerMobParams) {
                String extra;
                Effect effectApply;
                Intrinsics.checkNotNullParameter(effect, "effect");
                Intrinsics.checkNotNullParameter(stickerMobParams, "stickerMobParams");
                Integer source = effect.getSource();
                if (source != null && source.intValue() == 1) {
                    extra = effect.getLoki_effect().getExtra();
                } else {
                    extra = effect.getSticker().getExtra();
                }
                Integer source2 = effect.getSource();
                if (source2 != null && source2.intValue() == 1) {
                    effectApply = new Effect(effect.getLoki_effect());
                } else {
                    effectApply = new C432300GqX().apply(new ProviderEffect(effect.getSticker()));
                }
                InterfaceC1375510ln0 interfaceC1375510ln0 = this.LIZ.f;
                if (interfaceC1375510ln0 != null) {
                    interfaceC1375510ln0.b2(effectApply, extra, stickerMobParams);
                }
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // X.InterfaceC1379800ltv
            public final void LJ(String propId, Triple<String, String, Long> pageInfo) {
                boolean zIsLogin;
                T t2;
                InterfaceC737140Sp3 interfaceC737140Sp3Hf0;
                InterfaceC739180SsL flashMobStickerEditApi;
                InterfaceC497690JWy accountService;
                Intrinsics.checkNotNullParameter(propId, "propId");
                Intrinsics.checkNotNullParameter(pageInfo, "pageInfo");
                EditStickerPanelScene.LLLFF(this.LIZ, true);
                EditStickerPanelScene editStickerPanelScene = this.LIZ;
                InterfaceC765020Tsv interfaceC765020TsvLIZ = C2268221DjV.LIZ();
                if (interfaceC765020TsvLIZ != null && (accountService = interfaceC765020TsvLIZ.getAccountService()) != null) {
                    zIsLogin = accountService.isLogin();
                } else {
                    zIsLogin = false;
                }
                C420420GTt c420420GTt = new C420420GTt(zIsLogin);
                T t3 = 0;
                if (!zIsLogin) {
                    Context activity = editStickerPanelScene.getActivity();
                    if (activity == null) {
                        activity = C2268221DjV.LIZIZ();
                    }
                    CreativeLoginDSLKt.LJ(c420420GTt, new C430240GnD(activity, "video_edit_page", (String) null, 12));
                    t2 = Unit.INSTANCE;
                } else {
                    t2 = 0;
                }
                c420420GTt.LIZJ = t2;
                if (zIsLogin) {
                    InterfaceC730710Seg interfaceC730710Seg = (InterfaceC730710Seg) editStickerPanelScene.f13864O.getValue();
                    if (interfaceC730710Seg != null && (interfaceC737140Sp3Hf0 = interfaceC730710Seg.hf0()) != null && (flashMobStickerEditApi = interfaceC737140Sp3Hf0.getFlashMobStickerEditApi()) != null) {
                        flashMobStickerEditApi.yr0(null, new C738790Sri("add_sticker", SystemClock.elapsedRealtime()));
                    }
                    FlashMobMobHelper.LIZ.LJ(editStickerPanelScene.LLJLLIL(), "add_sticker");
                    t3 = Unit.INSTANCE;
                }
                c420420GTt.LIZIZ = t3;
            }

            @Override // X.InterfaceC1379800ltv
            public final void LIZJ(CustomSticker sticker, String path, StickerMobParams stickerMobParams) {
                Intrinsics.checkNotNullParameter(sticker, "sticker");
                Intrinsics.checkNotNullParameter(path, "path");
                Intrinsics.checkNotNullParameter(stickerMobParams, "stickerMobParams");
                C620802Nn.LIZ(new ALambdaS96S1300000_29(this.LIZ, sticker, path, stickerMobParams, 1));
            }
        };
        this.T = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 1202));
        this.U = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 1206));
        this.V = "sticker";
        this.W = "";
        this.f13865X = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 1216));
        this.f13866Y = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 1209));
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
