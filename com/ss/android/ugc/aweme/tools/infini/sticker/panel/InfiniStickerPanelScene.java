package com.ss.android.ugc.aweme.tools.infini.sticker.panel;

import X.AbstractC2260801DUd;
import X.C05U6;
import X.C0R1K;
import X.C0SAC;
import X.C0SHF;
import X.C0TSE;
import X.C1365670lX8;
import X.C1372940lir;
import X.C1373050lj2;
import X.C1378770lsG;
import X.C1378810lsK;
import X.C1378980lsb;
import X.C1378990lsc;
import X.C1379050lsi;
import X.C1379210lsy;
import X.C1380820lvZ;
import X.C1395270mIs;
import X.C1473905j4;
import X.C2268221DjV;
import X.C23659098s;
import X.C418520GMl;
import X.C470550IQo;
import X.C680150QfK;
import X.C680160QfL;
import X.C680170QfM;
import X.C693630R2o;
import X.InterfaceC1375510ln0;
import X.InterfaceC1379550ltW;
import X.InterfaceC1379660lth;
import X.InterfaceC1380590lvC;
import X.InterfaceC1380640lvH;
import X.InterfaceC429780GmT;
import X.InterfaceC680210QfQ;
import X.InterfaceC729650Scy;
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
import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Rect;
import android.os.Bundle;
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
import androidx.core.app.ComponentActivity;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager.widget.PagerAdapter;
import androidx.viewpager.widget.ViewPager;
import com.GlobalProxyLancet;
import com.bytedance.als.ui.UIScene;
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
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.ktx.SceneExtensionsKt;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.NetworkStateManager;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import com.ss.android.ugc.aweme.effectplatform.EffectPlatformExtension;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import com.ss.android.ugc.aweme.publish.PerfFixTextStickerEditorShowSwitch;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.android.ugc.aweme.tools.infini.sticker.panel.InfiniStickerPanelScene;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.ss.android.ugc.gamora.editor.sticker.panel.EditStickerPanelScene;
import com.ss.android.ugc.gamora.editor.sticker.panel.ui.InfoStickerRecyclerViewAdapter;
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
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.functions.Function6;
import kotlin.jvm.internal.ALambdaS847S0100000_16;
import kotlin.jvm.internal.ALambdaS860S0100000_29;
import kotlin.jvm.internal.ALambdaS900S0100000_16;
import kotlin.jvm.internal.ALambdaS913S0100000_29;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import kotlin.reflect.KProperty1;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.GlobalScope;
import t.TimonTransmit;

/* loaded from: classes24.dex */
public final class InfiniStickerPanelScene extends UIScene<C0SAC, C1372940lir> implements BaseJediView, InterfaceC680210QfQ {
    public static final /* synthetic */ KProperty<Object>[] T;
    public final Lazy A;
    public final BehaviorSubject<String> B;
    public final Flowable<String> C;
    public final Lazy D;
    public final Lazy E;
    public final Lazy F;
    public final Lazy G;
    public final Lazy H;
    public final Lazy I;

    /* renamed from: J, reason: collision with root package name */
    public int f13477J;
    public boolean K;
    public boolean L;
    public long M;
    public final MutableLiveData<Integer> N;

    /* renamed from: O, reason: collision with root package name */
    public String f13478O;
    public final Lazy P;
    public final Lazy Q;
    public final Lazy R;
    public final Lazy S;
    public final ObjectContainer a;
    public final C680150QfK b;
    public final C680160QfL c;
    public final C680160QfL d;
    public final C680160QfL e;
    public final C680160QfL f;
    public final C680150QfK g;
    public InterfaceC1375510ln0 h;
    public final CompositeDisposable i;
    public final Lazy j;
    public final Map<Integer, C470550IQo> k;
    public final Lazy l;

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f13479m;
    public final Lazy n;
    public final Lazy o;
    public final Lazy p;
    public final Lazy q;
    public final Lazy r;
    public final Lazy s;

    /* renamed from: t, reason: collision with root package name */
    public final Lazy f13480t;
    public final Lazy u;
    public final Lazy v;
    public final Lazy w;
    public final Lazy x;
    public final Lazy y;
    public SearchStickerRecyclerViewAdapter z;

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

    public final View LLJJIJIL() {
        return (View) this.w.getValue();
    }

    public final LinearLayout LLJJJ() {
        return (LinearLayout) this.f13479m.getValue();
    }

    public final InfiniStickerPanelMobHelper LLJJJIL() {
        return (InfiniStickerPanelMobHelper) this.j.getValue();
    }

    public final EditText LLJLIL() {
        return (EditText) this.v.getValue();
    }

    public final RecyclerView LLJLLIL() {
        return (RecyclerView) this.y.getValue();
    }

    public final CreationData getCreationData() {
        return (CreationData) this.g.getValue(this, T[5]);
    }

    public final InterfaceC1379550ltW getDataProvider() {
        return (InterfaceC1379550ltW) this.S.getValue();
    }

    @Override // com.bytedance.jedi.arch.IdentitySubscriber, com.bytedance.jedi.arch.ReceiverHolder
    public final IdentitySubscriber getReceiver() {
        JediView.DefaultImpls.getReceiver(this);
        return this;
    }

    public final ViewPager getViewPager() {
        return (ViewPager) this.n.getValue();
    }

    public final void hideKeyboard() {
        EditText editTextLLJLIL = LLJLIL();
        Activity activity = getActivity();
        if (activity == null) {
            activity = ActivityStack.getTopActivity();
        }
        C1365670lX8.LIZ(activity, editTextLLJLIL);
    }

    public final SmartImageView LLJJIJIIJIL() {
        Activity activity = getActivity();
        if (activity == null) {
            activity = ActivityStack.getTopActivity();
        }
        SmartImageView smartImageView = new SmartImageView(activity);
        ViewGroup.MarginLayoutParams marginLayoutParams = new ViewGroup.MarginLayoutParams((int) UIUtils.dip2Px(26.0f), (int) UIUtils.dip2Px(26.0f));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(smartImageView, marginLayoutParams);
        int iDip2Px = (int) UIUtils.dip2Px(8.0f);
        marginLayoutParams.setMargins(0, iDip2Px, 0, iDip2Px);
        return smartImageView;
    }

    public final void LLJLLL() {
        View view = (View) this.s.getValue();
        if (view != null) {
            view.setVisibility(0);
        }
        DoubleColorBallAnimationView doubleColorBallAnimationView = (DoubleColorBallAnimationView) this.I.getValue();
        if (doubleColorBallAnimationView != null) {
            doubleColorBallAnimationView.e = false;
        }
        View view2 = (View) this.H.getValue();
        if (view2 != null) {
            view2.setVisibility(8);
        }
    }

    public final void LLLII() {
        this.L = true;
        this.K = true;
        LLLIIL();
        final String strLIZ = InfiniStickerPanelMobHelper.LIZ(LLJJJIL(), "search", "recommend", null, 4);
        getUiActions().LJ.invoke().LJIILJJIL(0, new IEffectPlatformBaseListener<InfoStickerListResponse>() { // from class: X.0lsS
            @Override // com.ss.ugc.effectplatform.listener.IEffectPlatformBaseListener
            public final void onSuccess(InfoStickerListResponse infoStickerListResponse) {
                boolean zBooleanValue;
                List<InfoStickerEffect> sticker_list;
                SearchStickerRecyclerViewAdapter searchStickerRecyclerViewAdapter;
                SearchStickerRecyclerViewAdapter searchStickerRecyclerViewAdapter2;
                Boolean has_more;
                InfoStickerListResponse response = infoStickerListResponse;
                Intrinsics.checkNotNullParameter(response, "response");
                this.LIZ.LLJLLL();
                InfiniStickerPanelScene infiniStickerPanelScene = this.LIZ;
                InfoStickerListModel data = response.getData();
                if (data != null && (has_more = data.getHas_more()) != null) {
                    zBooleanValue = has_more.booleanValue();
                } else {
                    zBooleanValue = true;
                }
                infiniStickerPanelScene.K = zBooleanValue;
                InfiniStickerPanelScene infiniStickerPanelScene2 = this.LIZ;
                if (!infiniStickerPanelScene2.K && (searchStickerRecyclerViewAdapter2 = infiniStickerPanelScene2.z) != null) {
                    searchStickerRecyclerViewAdapter2.LLLLJI(true);
                }
                InfoStickerListModel data2 = response.getData();
                if (data2 != null && (sticker_list = data2.getSticker_list()) != null && (searchStickerRecyclerViewAdapter = this.LIZ.z) != null) {
                    searchStickerRecyclerViewAdapter.LLLLLIL(sticker_list);
                }
                this.LIZ.LLJJJIL().LIZJ(strLIZ);
            }

            @Override // com.ss.ugc.effectplatform.listener.IEffectPlatformBaseListener
            public final void onFail(InfoStickerListResponse infoStickerListResponse, ExceptionResult exception) {
                Intrinsics.checkNotNullParameter(exception, "exception");
                this.LIZ.LLLILZ();
                this.LIZ.LLJJJIL().LIZIZ(strLIZ, infoStickerListResponse, exception);
            }
        });
    }

    public final void LLLIIL() {
        View view = (View) this.s.getValue();
        if (view != null) {
            view.setVisibility(8);
        }
        View view2 = (View) this.D.getValue();
        if (view2 != null) {
            view2.setVisibility(8);
        }
        DoubleColorBallAnimationView doubleColorBallAnimationView = (DoubleColorBallAnimationView) this.I.getValue();
        if (doubleColorBallAnimationView != null) {
            doubleColorBallAnimationView.LIZIZ();
        }
        View view3 = (View) this.H.getValue();
        if (view3 != null) {
            view3.setVisibility(0);
        }
    }

    public final void LLLILZ() {
        LLJLLL();
        hideKeyboard();
        View view = (View) this.D.getValue();
        if (view != null) {
            view.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(C2268221DjV.LIZIZ().getResources(), R.color.__res_0x7f060024));
        }
        View view2 = (View) this.D.getValue();
        if (view2 != null) {
            view2.setVisibility(0);
        }
        View view3 = (View) this.s.getValue();
        if (view3 != null) {
            view3.setVisibility(8);
        }
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(InfiniStickerPanelScene.class, "activityEventApi", "getActivityEventApi()Lcom/ss/android/ugc/aweme/tools/infini/core/eventdispatch/ActivityEventApi;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(InfiniStickerPanelScene.class, "editStickerApiV2", "getEditStickerApiV2()Lcom/ss/android/ugc/gamora/editor/v2/sticker/core/EditStickerAdaptApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(InfiniStickerPanelScene.class, "recommendFrameApi", "getRecommendFrameApi()Lcom/ss/android/ugc/aweme/tools/infini/recommend/InfiniRecommendFrameApi;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(InfiniStickerPanelScene.class, "configApi", "getConfigApi()Lcom/ss/android/ugc/aweme/tools/infini/core/config/InfiniOpenConfigApi;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(InfiniStickerPanelScene.class, "bottomBarApi", "getBottomBarApi()Lcom/ss/android/ugc/aweme/tools/infini/bottombar/InfiniBottomBarApi;", 0);
        Reflection.property1(propertyReference1Impl5);
        PropertyReference1Impl propertyReference1Impl6 = new PropertyReference1Impl(InfiniStickerPanelScene.class, "creationData", "getCreationData()Lcom/ss/android/ugc/aweme/shortvideo/infini/CreationData;", 0);
        Reflection.property1(propertyReference1Impl6);
        T = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5, propertyReference1Impl6};
    }

    public final void LLL() {
        LLLIIL();
        Object objLIZ = C23659098s.LIZ(Boolean.valueOf(getDataProvider().LIZJ()), "dy_edit_sticker");
        if (objLIZ == null) {
            objLIZ = "dy_edit_video_sticker";
        }
        String str = (String) objLIZ;
        C418520GMl c418520GMl = C418520GMl.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("InfiniStickerPanelScene.kt, loadPanelInfo, sticker load, panel=");
        sb.append(str);
        ToolsLogUtil.d(c418520GMl, StringBuilderCache.release(sb));
        getUiActions().LJ.invoke().LJIILLIIL(str, new InterfaceC1380640lvH() { // from class: X.0lsH
            @Override // X.InterfaceC1380640lvH
            public final void onFail() {
                try {
                    this.LIZ.LLLILZ();
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.inf.st.pa.InfiniStickerPanelScene$loadPanelInfo$listener$1", "ofa", "java/lang/Exception", ProfileManager.VERSION);
                    C1G59.LJI(C418520GMl.LIZIZ, "loadPanelInfo failed");
                }
            }

            @Override // X.InterfaceC1380640lvH
            public final void onSuccess(List<C1379050lsi> categorys) {
                Intrinsics.checkNotNullParameter(categorys, "categorys");
                try {
                    this.LIZ.LLJLLL();
                    if (categorys.isEmpty()) {
                        this.LIZ.LLLILZ();
                    } else {
                        this.LIZ.LLLIILIL();
                        this.LIZ.LLLILZLLLI(categorys);
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.inf.st.pa.InfiniStickerPanelScene$loadPanelInfo$listener$1", "osu", "java/lang/Exception", ProfileManager.VERSION);
                    ToolsLogUtil.e(C418520GMl.LIZIZ, "loadPanelInfo succeed");
                }
            }
        });
    }

    @Override // X.AbstractC2201941Azt, com.bytedance.scene.Scene
    public final void onDestroyView() {
        C1378980lsb c1378980lsb;
        super.onDestroyView();
        if (!this.i.isDisposed()) {
            this.i.dispose();
        }
        ((InterfaceC429780GmT) this.b.getValue(this, T[0])).zo0().LIZJ((C1378810lsK) this.P.getValue());
        ViewPager viewPager = getViewPager();
        PagerAdapter adapter = null;
        if (viewPager != null) {
            adapter = viewPager.getAdapter();
        }
        if ((adapter instanceof C1378980lsb) && (c1378980lsb = (C1378980lsb) adapter) != null) {
            c1378980lsb.h.clear();
        }
    }

    public final void LLLIILIL() {
        int currentItem;
        Editable text;
        ViewPager viewPager = getViewPager();
        if (viewPager != null) {
            currentItem = viewPager.getCurrentItem();
        } else {
            currentItem = 0;
        }
        LLLFF(currentItem, getUiActions().LIZLLL.invoke());
        ViewPager viewPager2 = getViewPager();
        if (viewPager2 != null) {
            viewPager2.addOnPageChangeListener((C1373050lj2) this.f13480t.getValue());
        }
        this.f13477J = 1;
        View view = (View) this.D.getValue();
        if (view != null) {
            view.setVisibility(8);
        }
        View view2 = (View) this.s.getValue();
        if (view2 != null) {
            view2.setVisibility(0);
        }
        View view3 = (View) this.q.getValue();
        if (view3 != null) {
            view3.setVisibility(0);
        }
        View view4 = (View) this.r.getValue();
        if (view4 != null) {
            view4.setVisibility(8);
        }
        View view5 = (View) this.x.getValue();
        if (view5 != null) {
            view5.setVisibility(8);
        }
        EditText editTextLLJLIL = LLJLIL();
        if (editTextLLJLIL != null && (text = editTextLLJLIL.getText()) != null) {
            text.clear();
        }
        EditText editTextLLJLIL2 = LLJLIL();
        if (editTextLLJLIL2 != null) {
            editTextLLJLIL2.clearFocus();
        }
        if (!((Boolean) PerfFixTextStickerEditorShowSwitch.LIZ.getValue()).booleanValue() || isShowing(this)) {
            hideKeyboard();
        }
        View view6 = (View) this.u.getValue();
        if (view6 != null) {
            view6.setVisibility(8);
        }
    }

    public final void LLLILZJ() {
        RecyclerView.LayoutManager layoutManager;
        this.f13477J = 2;
        View view = (View) this.D.getValue();
        if (view != null) {
            view.setVisibility(8);
        }
        View view2 = (View) this.s.getValue();
        if (view2 != null) {
            view2.setVisibility(0);
        }
        View view3 = (View) this.q.getValue();
        if (view3 != null) {
            view3.setVisibility(8);
        }
        View view4 = (View) this.r.getValue();
        if (view4 != null) {
            view4.setVisibility(0);
        }
        View view5 = (View) this.x.getValue();
        if (view5 != null) {
            view5.setVisibility(0);
        }
        this.K = true;
        RecyclerView recyclerViewLLJLLIL = LLJLLIL();
        if (recyclerViewLLJLLIL != null && (layoutManager = recyclerViewLLJLLIL.getLayoutManager()) != null) {
            layoutManager.scrollToPosition(0);
        }
        SearchStickerRecyclerViewAdapter searchStickerRecyclerViewAdapter = this.z;
        if (searchStickerRecyclerViewAdapter != null) {
            searchStickerRecyclerViewAdapter.LLLLJI(false);
        }
        SearchStickerRecyclerViewAdapter searchStickerRecyclerViewAdapter2 = this.z;
        if (searchStickerRecyclerViewAdapter2 != null) {
            searchStickerRecyclerViewAdapter2.LLLLL(false);
        }
        View view6 = (View) this.u.getValue();
        if (view6 != null) {
            view6.setVisibility(0);
        }
        EditText editTextLLJLIL = LLJLIL();
        if (editTextLLJLIL != null) {
            editTextLLJLIL.requestFocus();
        }
        EditText editTextLLJLIL2 = LLJLIL();
        Activity activity = getActivity();
        if (activity == null) {
            activity = ActivityStack.getTopActivity();
        }
        C1365670lX8.LIZIZ(activity, editTextLLJLIL2);
    }

    public static String LLJJL(InfiniStickerPanelScene infiniStickerPanelScene) {
        int currentItem;
        ViewPager viewPager = infiniStickerPanelScene.getViewPager();
        if (viewPager != null) {
            currentItem = viewPager.getCurrentItem();
        } else {
            currentItem = 0;
        }
        List<C1379050lsi> listInvoke = infiniStickerPanelScene.getUiActions().LIZLLL.invoke();
        infiniStickerPanelScene.getClass();
        EditStickerPanelScene.Z.getClass();
        return C1378990lsc.LIZ(currentItem, listInvoke);
    }

    public final void LLLIIIIL(String str) {
        if (str.length() == 0) {
            return;
        }
        this.L = false;
        SearchStickerRecyclerViewAdapter searchStickerRecyclerViewAdapter = this.z;
        if (searchStickerRecyclerViewAdapter != null) {
            searchStickerRecyclerViewAdapter.LLLLJI(false);
        }
        SearchStickerRecyclerViewAdapter searchStickerRecyclerViewAdapter2 = this.z;
        if (searchStickerRecyclerViewAdapter2 != null) {
            searchStickerRecyclerViewAdapter2.LLLLL(false);
        }
        final String strLIZ = InfiniStickerPanelMobHelper.LIZ(LLJJJIL(), null, "search", str, 1);
        getUiActions().LJ.invoke().LJIJ(str, 0, new IEffectPlatformBaseListener<InfoStickerListResponse>() { // from class: X.0lsR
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
                    SearchStickerRecyclerViewAdapter searchStickerRecyclerViewAdapter5 = this.LIZ.z;
                    if (searchStickerRecyclerViewAdapter5 != null) {
                        searchStickerRecyclerViewAdapter5.LLLLL(true);
                    }
                    this.LIZ.LLLII();
                    return;
                }
                this.LIZ.LLJLLL();
                InfiniStickerPanelScene infiniStickerPanelScene = this.LIZ;
                InfoStickerListModel data3 = response.getData();
                if (data3 != null && (has_more = data3.getHas_more()) != null) {
                    zBooleanValue = has_more.booleanValue();
                } else {
                    zBooleanValue = true;
                }
                infiniStickerPanelScene.K = zBooleanValue;
                InfiniStickerPanelScene infiniStickerPanelScene2 = this.LIZ;
                if (!infiniStickerPanelScene2.K && (searchStickerRecyclerViewAdapter4 = infiniStickerPanelScene2.z) != null) {
                    searchStickerRecyclerViewAdapter4.LLLLJI(true);
                }
                InfoStickerListModel data4 = response.getData();
                if (data4 != null && (sticker_list2 = data4.getSticker_list()) != null && (searchStickerRecyclerViewAdapter3 = this.LIZ.z) != null) {
                    searchStickerRecyclerViewAdapter3.LLLLLIL(sticker_list2);
                }
                this.LIZ.LLJJJIL().LIZJ(strLIZ);
            }

            @Override // com.ss.ugc.effectplatform.listener.IEffectPlatformBaseListener
            public final void onFail(InfoStickerListResponse infoStickerListResponse, ExceptionResult exception) {
                Intrinsics.checkNotNullParameter(exception, "exception");
                this.LIZ.LLLILZ();
                this.LIZ.LLJJJIL().LIZIZ(strLIZ, infoStickerListResponse, exception);
            }
        });
    }

    public InfiniStickerPanelScene(ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.b = C680170QfM.LIZ(diContainer, InterfaceC429780GmT.class);
        this.c = C680170QfM.LIZIZ(diContainer, EditStickerAdaptApi.class);
        this.d = C680170QfM.LIZIZ(diContainer, C0SHF.class);
        this.e = C680170QfM.LIZIZ(diContainer, InterfaceC729650Scy.class);
        this.f = C680170QfM.LIZIZ(diContainer, C0TSE.class);
        this.g = C680170QfM.LIZ(diContainer, CreationData.class);
        this.i = new CompositeDisposable();
        this.j = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 1049));
        this.k = new LinkedHashMap();
        this.l = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 1051));
        this.f13479m = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 1039));
        this.n = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 1061));
        this.o = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 1059));
        this.p = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 1063));
        this.q = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 1042));
        this.r = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 1056));
        this.s = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 1050));
        this.f13480t = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 1062));
        this.u = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 1052));
        this.v = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 1053));
        this.w = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 1038));
        this.x = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 1037));
        this.y = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 1054));
        this.A = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 1055));
        BehaviorSubject<String> behaviorSubjectCreate = BehaviorSubject.create();
        Intrinsics.checkNotNullExpressionValue(behaviorSubjectCreate, "create(...)");
        this.B = behaviorSubjectCreate;
        this.C = behaviorSubjectCreate.toFlowable(BackpressureStrategy.LATEST);
        this.D = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 1044));
        this.E = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 1060));
        this.F = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 1043));
        this.G = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 1036));
        this.H = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 1048));
        this.I = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 1047));
        this.K = true;
        this.L = true;
        this.N = new MutableLiveData<>();
        this.P = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 1035));
        this.Q = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new ALambdaS860S0100000_29(this, 1058));
        this.R = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 1034));
        this.S = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 1041));
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x00ab  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LLLILZLLLI(java.util.List<X.C1379050lsi> r16) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 323
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.infini.sticker.panel.InfiniStickerPanelScene.LLLILZLLLI(java.util.List):void");
    }

    public final void onStickerViewVisibleEvent(Pair<Boolean, String> event) {
        int currentItem;
        Float fValueOf;
        PagerAdapter adapter;
        C1378980lsb c1378980lsb;
        LinearLayout linearLayoutLLJJJ;
        Intrinsics.checkNotNullParameter(event, "event");
        if (event.getFirst().booleanValue()) {
            int measuredHeight = 0;
            if (!((C1378810lsK) this.P.getValue()).a) {
                ((InterfaceC429780GmT) this.b.getValue(this, T[0])).zo0().LIZIZ((C1378810lsK) this.P.getValue());
                ((C1378810lsK) this.P.getValue()).a = true;
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            ViewPager viewPager = getViewPager();
            if (viewPager != null) {
                currentItem = viewPager.getCurrentItem();
            } else {
                currentItem = 0;
            }
            this.k.put(Integer.valueOf(currentItem), new C470550IQo(jCurrentTimeMillis, currentItem));
            CoordinatorLayout coordinatorLayout = (CoordinatorLayout) this.l.getValue();
            if (coordinatorLayout != null) {
                coordinatorLayout.setVisibility(0);
            }
            LinearLayout linearLayoutLLJJJ2 = LLJJJ();
            if (linearLayoutLLJJJ2 != null) {
                linearLayoutLLJJJ2.setVisibility(0);
            }
            this.f13477J = 1;
            if (NetworkStateManager.getInstance().LIZ()) {
                List<C1379050lsi> listW1 = getUiActions().LJ.invoke().w1();
                if (listW1 != null && !listW1.isEmpty()) {
                    LLLIILIL();
                } else {
                    LLL();
                }
            } else {
                LLLILZ();
            }
            ViewPagerBottomSheetBehavior.from(findViewById(R.id.lu4)).setState(3);
            ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(300L);
            LinearLayout linearLayoutLLJJJ3 = LLJJJ();
            if (linearLayoutLLJJJ3 != null) {
                measuredHeight = linearLayoutLLJJJ3.getMeasuredHeight();
            }
            LinearLayout linearLayoutLLJJJ4 = LLJJJ();
            InfoStickerRecyclerViewAdapter infoStickerRecyclerViewAdapter = null;
            if (linearLayoutLLJJJ4 != null) {
                fValueOf = Float.valueOf(linearLayoutLLJJJ4.getTranslationY());
            } else {
                fValueOf = null;
            }
            if (Intrinsics.areEqual(fValueOf, 0.0f) && (linearLayoutLLJJJ = LLJJJ()) != null) {
                linearLayoutLLJJJ.setTranslationY(measuredHeight);
            }
            duration.addUpdateListener(new AUListenerS28S0101000_29(measuredHeight, this, 2));
            duration.start();
            EffectPlatformExtension.LJ("sticker_panel");
            ViewPager viewPager2 = getViewPager();
            if (viewPager2 != null) {
                adapter = viewPager2.getAdapter();
            } else {
                adapter = null;
            }
            if ((adapter instanceof C1378980lsb) && (c1378980lsb = (C1378980lsb) adapter) != null) {
                Iterator<Map.Entry<Integer, View>> it = c1378980lsb.h.entrySet().iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    Map.Entry<Integer, View> next = it.next();
                    if (next.getValue() instanceof C1379210lsy) {
                        View value = next.getValue();
                        Intrinsics.checkNotNull(value, "null cannot be cast to non-null type com.ss.android.ugc.gamora.editor.sticker.panel.ui.InfoStickerRecyclerViewContainer");
                        C1379210lsy c1379210lsy = (C1379210lsy) value;
                        if (c1379210lsy != null && !c1379210lsy.y.isEmpty()) {
                            RecyclerView.Adapter adapter2 = c1379210lsy.getRv().getAdapter();
                            if (adapter2 instanceof InfoStickerRecyclerViewAdapter) {
                                infoStickerRecyclerViewAdapter = (InfoStickerRecyclerViewAdapter) adapter2;
                            }
                            List<InfoStickerEffect> list = c1379210lsy.y;
                            ArrayList arrayList = new ArrayList();
                            for (Object obj : list) {
                                if (c1379210lsy.d.l4((InfoStickerEffect) obj)) {
                                    arrayList.add(obj);
                                }
                            }
                            if (infoStickerRecyclerViewAdapter != null) {
                                ((ArrayList) infoStickerRecyclerViewAdapter.k).clear();
                                ((ArrayList) infoStickerRecyclerViewAdapter.k).addAll(arrayList);
                                infoStickerRecyclerViewAdapter.notifyDataSetChanged();
                            }
                        }
                    }
                }
            }
            String second = event.getSecond();
            if (second != null) {
                EditStickerPanelMobHelperKt.LJIIL(getDataProvider(), second);
                return;
            }
            return;
        }
        LLJZIJLIL(this, true);
    }

    @Override // X.AbstractC2201941Azt, com.bytedance.scene.Scene
    public final void onActivityCreated(Bundle bundle) {
        LiveData<String> liveDataB3;
        CoordinatorLayout.LayoutParams layoutParams;
        super.onActivityCreated(bundle);
        CoordinatorLayout coordinatorLayout = (CoordinatorLayout) this.l.getValue();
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
        ViewGroup.LayoutParams layoutParams2 = null;
        if (linearLayoutLLJJJ2 != null) {
            layoutParams2 = linearLayoutLLJJJ2.getLayoutParams();
        }
        if ((layoutParams2 instanceof CoordinatorLayout.LayoutParams) && (layoutParams = (CoordinatorLayout.LayoutParams) layoutParams2) != null) {
            layoutParams.setBehavior(viewPagerBottomSheetBehaviorFrom);
        }
        viewPagerBottomSheetBehaviorFrom.setupViewPager(getViewPager());
        viewPagerBottomSheetBehaviorFrom.setState(3);
        viewPagerBottomSheetBehaviorFrom.setBottomSheetCallback(new AbstractC2260801DUd() { // from class: X.0QPH
            @Override // X.AbstractC2260801DUd
            public final void LIZIZ(View bottomSheet, float f) {
                Intrinsics.checkNotNullParameter(bottomSheet, "bottomSheet");
            }

            @Override // X.AbstractC2260801DUd
            public final void LIZJ(View bottomSheet, int i) {
                Intrinsics.checkNotNullParameter(bottomSheet, "bottomSheet");
                if (i != 1) {
                    int currentItem = 0;
                    if (i != 4) {
                        if (i == 5) {
                            this.LIZ.getUiActions().LJI.invoke();
                            String shootWay = this.LIZ.getCreationData().getEditReportModel().getShootWay();
                            String strLLJJL = InfiniStickerPanelScene.LLJJL(this.LIZ);
                            ViewPager viewPager = this.LIZ.getViewPager();
                            if (viewPager != null) {
                                currentItem = viewPager.getCurrentItem();
                            }
                            EditStickerPanelMobHelperKt.LJFF(currentItem + 1, shootWay, strLLJJL, "slide");
                            return;
                        }
                        return;
                    }
                    this.LIZ.getUiActions().LJI.invoke();
                    String shootWay2 = this.LIZ.getCreationData().getEditReportModel().getShootWay();
                    String strLLJJL2 = InfiniStickerPanelScene.LLJJL(this.LIZ);
                    ViewPager viewPager2 = this.LIZ.getViewPager();
                    if (viewPager2 != null) {
                        currentItem = viewPager2.getCurrentItem();
                    }
                    EditStickerPanelMobHelperKt.LJFF(currentItem + 1, shootWay2, strLLJJL2, "slide");
                    return;
                }
                this.LIZ.hideKeyboard();
            }
        });
        View view = (View) this.p.getValue();
        if (view != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS53S0100000_16(this, 128));
        }
        EditText editTextLLJLIL = LLJLIL();
        if (editTextLLJLIL != null) {
            editTextLLJLIL.addTextChangedListener(new TextWatcher() { // from class: X.0lsJ
                @Override // android.text.TextWatcher
                public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
                }

                @Override // android.text.TextWatcher
                public final void afterTextChanged(Editable editable) {
                    String string;
                    Editable text;
                    InfiniStickerPanelScene infiniStickerPanelScene = this.a;
                    BehaviorSubject<String> behaviorSubject = infiniStickerPanelScene.B;
                    EditText editTextLLJLIL2 = infiniStickerPanelScene.LLJLIL();
                    if (editTextLLJLIL2 == null || (text = editTextLLJLIL2.getText()) == null || (string = text.toString()) == null) {
                        string = "";
                    }
                    behaviorSubject.onNext(string);
                }

                @Override // android.text.TextWatcher
                public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
                    if (charSequence != null) {
                        InfiniStickerPanelScene infiniStickerPanelScene = this.a;
                        if (charSequence.length() > 0) {
                            View viewLLJJIJIL = infiniStickerPanelScene.LLJJIJIL();
                            if (viewLLJJIJIL != null) {
                                viewLLJJIJIL.setVisibility(0);
                                return;
                            }
                            return;
                        }
                        View viewLLJJIJIL2 = infiniStickerPanelScene.LLJJIJIL();
                        if (viewLLJJIJIL2 == null) {
                            return;
                        }
                        viewLLJJIJIL2.setVisibility(4);
                    }
                }
            });
        }
        EditText editTextLLJLIL2 = LLJLIL();
        if (editTextLLJLIL2 != null) {
            editTextLLJLIL2.setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: X.0lsO
                @Override // android.widget.TextView.OnEditorActionListener
                public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
                    return i == 3;
                }
            });
        }
        View viewLLJJIJIL = LLJJIJIL();
        if (viewLLJJIJIL != null) {
            C1473905j4.LIZIZ(viewLLJJIJIL);
        }
        View viewLLJJIJIL2 = LLJJIJIL();
        if (viewLLJJIJIL2 != null) {
            viewLLJJIJIL2.setContentDescription(getString(R.string.__res_0x7f110130));
        }
        View view2 = (View) this.x.getValue();
        if (view2 != null) {
            C1473905j4.LIZIZ(view2);
        }
        C05U6.LIZ(LLJJIJIL());
        C05U6.LIZ((View) this.x.getValue());
        View viewLLJJIJIL3 = LLJJIJIL();
        if (viewLLJJIJIL3 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewLLJJIJIL3, new ACListenerS40S0100000_2(this, 4288));
        }
        View view3 = (View) this.x.getValue();
        if (view3 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view3, new ACListenerS40S0100000_2(this, 4289));
        }
        Resources resources = getResources();
        Intrinsics.checkNotNullExpressionValue(resources, "getResources(...)");
        this.z = new SearchStickerRecyclerViewAdapter(resources, (InterfaceC1379660lth) this.R.getValue(), getDataProvider(), (InfiniStickerPanelScene$stickerClickListener$2$1) this.Q.getValue(), (C1378770lsG) this.A.getValue());
        RecyclerView recyclerViewLLJLLIL = LLJLLIL();
        if (recyclerViewLLJLLIL != null) {
            recyclerViewLLJLLIL.setAdapter(this.z);
            new C1380820lvZ(recyclerViewLLJLLIL, new InterfaceC1380590lvC() { // from class: X.0lsI
                @Override // X.InterfaceC1380590lvC
                public final void LIZ(int i) {
                    String id;
                    ArrayList<InfoStickerEffect> arrayList;
                    InfoStickerEffect infoStickerEffect;
                    SearchStickerRecyclerViewAdapter searchStickerRecyclerViewAdapter = this.LIZ.z;
                    if (searchStickerRecyclerViewAdapter != null && (arrayList = searchStickerRecyclerViewAdapter.e) != null && (infoStickerEffect = (InfoStickerEffect) CollectionsKt___CollectionsKt.getOrNull(arrayList, i)) != null) {
                        id = infoStickerEffect.getId();
                    } else {
                        id = null;
                    }
                    EditStickerPanelMobHelperKt.LJIIJ(this.LIZ.getDataProvider(), "search", LiveAudienceAvatarConfig.DEFAULT, "search", id, false, i, null, null, null);
                }
            });
        }
        RecyclerView recyclerViewLLJLLIL2 = LLJLLIL();
        if (recyclerViewLLJLLIL2 != null) {
            recyclerViewLLJLLIL2.addItemDecoration(new RecyclerView.ItemDecoration() { // from class: X.0QeW
                public final int a;

                {
                    this.a = Math.max(0, (int) (((ScreenUtils.getScreenWidth(this.b.getActivity() == null ? C2268221DjV.LIZIZ() : r0) - UIUtils.dip2Px(24.0f)) - (UIUtils.dip2Px(75.5f) * 4)) / 3));
                }

                @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
                public final void getItemOffsets(Rect outRect, View view4, RecyclerView parent, RecyclerView.State state) {
                    Intrinsics.checkNotNullParameter(outRect, "outRect");
                    Intrinsics.checkNotNullParameter(view4, "view");
                    Intrinsics.checkNotNullParameter(parent, "parent");
                    Intrinsics.checkNotNullParameter(state, "state");
                    super.getItemOffsets(outRect, view4, parent, state);
                    int childAdapterPosition = parent.getChildAdapterPosition(view4);
                    SearchStickerRecyclerViewAdapter searchStickerRecyclerViewAdapter = this.b.z;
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
        Activity activity = getActivity();
        if (activity == null) {
            activity = ActivityStack.getTopActivity();
        }
        GridLayoutManager gridLayoutManager = new GridLayoutManager(activity, 4);
        gridLayoutManager.setSpanSizeLookup(new GridLayoutManager.SpanSizeLookup() { // from class: X.0lsM
            @Override // androidx.recyclerview.widget.GridLayoutManager.SpanSizeLookup
            public final int getSpanSize(int i) {
                SearchStickerRecyclerViewAdapter searchStickerRecyclerViewAdapter = this.LIZ.z;
                if (searchStickerRecyclerViewAdapter != null && searchStickerRecyclerViewAdapter.getItemViewType(i) == 2) {
                    return 4;
                }
                SearchStickerRecyclerViewAdapter searchStickerRecyclerViewAdapter2 = this.LIZ.z;
                if (searchStickerRecyclerViewAdapter2 == null || searchStickerRecyclerViewAdapter2.getItemViewType(i) != 3) {
                    return 1;
                }
                return 4;
            }
        });
        RecyclerView recyclerViewLLJLLIL3 = LLJLLIL();
        if (recyclerViewLLJLLIL3 != null) {
            recyclerViewLLJLLIL3.setLayoutManager(gridLayoutManager);
        }
        RecyclerView recyclerViewLLJLLIL4 = LLJLLIL();
        if (recyclerViewLLJLLIL4 != null) {
            recyclerViewLLJLLIL4.addOnScrollListener(new ASListenerS9S0100000_16(this, 7));
        }
        EditText editTextLLJLIL3 = LLJLIL();
        if (editTextLLJLIL3 != null) {
            editTextLLJLIL3.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: X.0lsL
                @Override // android.view.View.OnFocusChangeListener
                public final void onFocusChange(View view4, boolean z) {
                    if (z) {
                        this.a.LLLILZJ();
                        this.a.LLLII();
                        EditStickerPanelMobHelperKt.LIZJ(this.a.getDataProvider());
                    }
                }
            });
        }
        this.i.add(this.C.LJII(500L, TimeUnit.MILLISECONDS).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).LJJIJ(new AConsumerS116S0100000_29((Function1) new ALambdaS900S0100000_16(this, 1129), 139)));
        TextView textView = (TextView) this.E.getValue();
        if (textView != null) {
            textView.setText(R.string.__res_0x7f11b48d);
        }
        TextView textView2 = (TextView) this.F.getValue();
        if (textView2 != null) {
            textView2.setText(R.string.__res_0x7f11b489);
        }
        TextView textView3 = (TextView) this.G.getValue();
        if (textView3 != null) {
            textView3.setText(R.string.__res_0x7f11b495);
        }
        View view4 = (View) this.G.getValue();
        if (view4 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view4, new ACListenerS53S0100000_16(this, NitaOptAB.OPEN_ALL));
        }
        LLL();
        UIScene.observe$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.sticker.panel.InfiniStickerPanelScene$bindView$1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C0SAC) obj).LIZ;
            }
        }, null, new ALambdaS913S0100000_29(this, 1009), 2, null);
        C0SHF c0shf = (C0SHF) this.d.getValue(this, T[2]);
        if (c0shf != null && (liveDataB3 = c0shf.B3()) != null) {
            liveDataB3.observe(this, new AObjectS166S0100000_29(this, 233));
        }
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <VM1 extends JediViewModel<S1>, S1 extends State, R> R withState(VM1 vm1, Function1<? super S1, ? extends R> function1) {
        return (R) BaseJediView.DefaultImpls.LJIJ(this, vm1, function1);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <M1 extends Middleware<S1, PROP1>, PROP1 extends State, S1 extends State, R> R withSubstate(Middleware<S1, PROP1> middleware, Function1<? super PROP1, ? extends R> function1) {
        return (R) BaseJediView.DefaultImpls.LJJ(this, middleware, function1);
    }

    public final void LLLFF(int i, List<C1379050lsi> list) {
        View view;
        if (!CreationReviewerExtKt.z(getCreationData()) && (view = (View) this.l.getValue()) != null && view.getVisibility() == 0) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (jCurrentTimeMillis - this.M < 300) {
                return;
            }
            this.M = jCurrentTimeMillis;
            this.N.setValue(Integer.valueOf(i));
            EditStickerPanelScene.Z.getClass();
            String tabName = C1378990lsc.LIZ(i, list);
            Intrinsics.checkNotNullParameter(tabName, "tabName");
            BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookDefault(), null, new EditStickerPanelMobHelperKt$mobPageShow$$inlined$mobOpti$1(null, getCreationData().getEditReportModel().getShootWay(), tabName, i + 1), 2, null);
        }
    }

    public static void LLJZIJLIL(final InfiniStickerPanelScene infiniStickerPanelScene, boolean z) {
        int measuredHeight;
        infiniStickerPanelScene.getClass();
        ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(300L);
        duration.setInterpolator(new InterpolatorC699070RNm(0.25d, 0.1d, 0.25d));
        LinearLayout linearLayoutLLJJJ = infiniStickerPanelScene.LLJJJ();
        if (linearLayoutLLJJJ != null) {
            measuredHeight = linearLayoutLLJJJ.getMeasuredHeight();
        } else {
            measuredHeight = 0;
        }
        duration.addUpdateListener(new AUListenerS28S0101000_29(measuredHeight, infiniStickerPanelScene, 5));
        TimonTransmit.android_animation_Animator_addListener(duration, new AnimatorListenerAdapter() { // from class: X.0lnG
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
        if (!SceneExtensionsKt.LIZIZ(infiniStickerPanelScene)) {
            SceneExtensionsKt.LIZLLL(infiniStickerPanelScene, new Runnable() { // from class: X.0lsN
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.getClass();
                }
            }, 1000L);
        } else {
            C1395270mIs.LIZJ(1000L, new ALambdaS860S0100000_29(infiniStickerPanelScene, 1045));
        }
        infiniStickerPanelScene.f13477J = 0;
        if (z) {
            infiniStickerPanelScene.hideKeyboard();
            infiniStickerPanelScene.getUiActions().LJI.invoke();
        }
        ViewPager viewPager = infiniStickerPanelScene.getViewPager();
        if (viewPager != null) {
            viewPager.removeOnPageChangeListener((C1373050lj2) infiniStickerPanelScene.f13480t.getValue());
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

    @Override // X.AbstractC2201941Azt, X.AbstractC2274651Dts, com.bytedance.scene.Scene
    public final ViewGroup onCreateView(LayoutInflater inflater, ViewGroup container, Bundle bundle) throws Exception {
        ComponentActivity componentActivity;
        Lifecycle.State currentState;
        Lifecycle lifecycle;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Intrinsics.checkNotNullParameter(container, "container");
        try {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d2dc5, container, false);
            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "null cannot be cast to non-null type android.view.ViewGroup");
            return (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.inf.st.pa.InfiniStickerPanelScene", "ocv", "java/lang/Exception", ProfileManager.VERSION);
            Context context = inflater.getContext();
            Resources.Theme theme = null;
            if (context instanceof FragmentActivity) {
                componentActivity = (ComponentActivity) context;
            } else {
                componentActivity = null;
            }
            StringBuilder sb = new StringBuilder("context=");
            sb.append(inflater.getContext());
            sb.append(", lifecycle=");
            if (componentActivity != null && (lifecycle = componentActivity.getLifecycle()) != null) {
                currentState = lifecycle.getCurrentState();
            } else {
                currentState = null;
            }
            sb.append(currentState);
            sb.append(", theme=");
            if (componentActivity != null) {
                theme = componentActivity.getTheme();
            }
            sb.append(theme);
            String string = sb.toString();
            CreativeMonitorExperiment creativeMonitorExperiment = CreativeMonitorExperiment.LIZ;
            EnsureManager.ensureNotReachHere(e, string);
            throw e;
        }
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
