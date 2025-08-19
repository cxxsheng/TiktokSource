package com.bytedance.android.shopping.anchorv4.containers.page;

import X.AbstractC331090Crg;
import X.C0B0T;
import X.C0B0X;
import X.C0CXE;
import X.C0D0X;
import X.C0D3Q;
import X.C2272521DqR;
import X.C320820Cb7;
import X.C323820Cfx;
import X.C325330CiO;
import X.C325890CjI;
import X.C325920CjL;
import X.C326810Ckm;
import X.C327570Cm0;
import X.C328180Cmz;
import X.C328290CnA;
import X.C328640Cnj;
import X.C328700Cnp;
import X.C329650CpM;
import X.C329670CpO;
import X.C331300Cs1;
import X.C331730Csi;
import X.C331740Csj;
import X.C331850Csu;
import X.C333660Cvp;
import X.C333680Cvr;
import X.C333800Cw3;
import X.C333820Cw5;
import X.C333850Cw8;
import X.C333980CwL;
import X.C334010CwO;
import X.C334280Cwp;
import X.C334330Cwu;
import X.C334710CxW;
import X.C334970Cxw;
import X.C336090Czk;
import X.C337140D3l;
import X.C337620D5h;
import X.C338020D6v;
import X.C338520D8t;
import X.C350570Di0;
import X.C357840Dtj;
import X.C415730GBs;
import X.InterfaceC322340CdZ;
import X.InterfaceC322940CeX;
import X.InterfaceC325790Cj8;
import X.InterfaceC325800Cj9;
import X.InterfaceC327280ClX;
import X.InterfaceC327380Clh;
import X.InterfaceC327580Cm1;
import X.InterfaceC327630Cm6;
import X.InterfaceC328280Cn9;
import X.InterfaceC328330CnE;
import X.InterfaceC328590Cne;
import X.InterfaceC329780CpZ;
import X.InterfaceC331830Css;
import X.InterfaceC333710Cvu;
import X.InterfaceC333760Cvz;
import X.InterfaceC333860Cw9;
import X.InterfaceC333960CwJ;
import Y.AConsumerS95S0100000_7;
import Y.ASListenerS3S0100000_7;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.OnLifecycleEvent;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStore;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.android.ec.base.service.ECServiceManager;
import com.bytedance.android.ec.core.abtest.ECExperiments;
import com.bytedance.android.ec.core.abtest.ECSettingKeys;
import com.bytedance.android.ec.core.async.DisposableScope;
import com.bytedance.android.ec.core.async.DisposableScopeKt;
import com.bytedance.android.ec.core.async.IDisposableScope;
import com.bytedance.android.ec.core.monitor.ECProcessMonitor;
import com.bytedance.android.ec.core.monitor.param.ECParamTracker;
import com.bytedance.android.ec.core.monitor.param.ECParamTrackerCenter;
import com.bytedance.android.ec.core.utils.EventBusWrapper;
import com.bytedance.android.ec.host.api.service.IECHostService;
import com.bytedance.android.ecom.arch.slice.action.ActionContext;
import com.bytedance.android.shopping.anchorv3.AnchorV3Starter;
import com.bytedance.android.shopping.anchorv3.comment.model.StatTagItem;
import com.bytedance.android.shopping.anchorv3.compat.UserInteractFrameLayout;
import com.bytedance.android.shopping.anchorv3.dualstream.AnchorV3DualStreamActivity;
import com.bytedance.android.shopping.anchorv3.dualstream.model.DualStreamParams;
import com.bytedance.android.shopping.anchorv3.utils.ShoppingOpenAppBackLogWatcher;
import com.bytedance.android.shopping.anchorv4.bottom.BottomButtonComponent;
import com.bytedance.android.shopping.anchorv4.containers.page.BaseProductDetailPage;
import com.bytedance.android.shopping.anchorv4.data.AnchorV4DataManager;
import com.bytedance.android.shopping.anchorv4.dto.meta.CommonMeta;
import com.bytedance.android.shopping.anchorv4.helper.GlobalActionHandler;
import com.bytedance.android.shopping.anchorv4.log.AdLogUtils;
import com.bytedance.android.shopping.anchorv4.log.GULShowManager;
import com.bytedance.android.shopping.anchorv4.nav.controls.TopRightControlsVO;
import com.bytedance.android.shopping.anchorv4.params.AnchorV4Param;
import com.bytedance.android.shopping.anchorv4.params.V4NativeParams;
import com.bytedance.android.shopping.anchorv4.perf.PdpPerfOptManager;
import com.bytedance.android.shopping.anchorv4.topnav.TopNavVO;
import com.bytedance.android.shopping.anchorv4.tracker.AnchorV4TrackerImpl;
import com.bytedance.android.shopping.anchorv4.vm.AnchorV4State;
import com.bytedance.android.shopping.anchorv4.vm.AnchorV4VM;
import com.bytedance.android.shopping.anchorv4.vm.AnchorV4VM$headViewAbility$1;
import com.bytedance.android.shopping.anchorv4.voavhs.AnchorV4Adapter;
import com.bytedance.android.shopping.api.preconnect.IPreConnectAbility;
import com.bytedance.android.shopping.api.preconnect.PreConnectAbilityExt;
import com.bytedance.android.shopping.slice.PdpSliceRegister;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.jedi.arch.Async;
import com.bytedance.jedi.arch.IReceiver;
import com.bytedance.jedi.arch.ISubscriber;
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
import com.bytedance.jedi.arch.lifecycleAwareLazy;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.google.gson.internal.LinkedTreeMap;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Predicate;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.functions.Function6;
import kotlin.jvm.internal.AFLambdaS359S0000000_7;
import kotlin.jvm.internal.AFLambdaS420S0000000_7;
import kotlin.jvm.internal.ALambdaS47S0500000_7;
import kotlin.jvm.internal.ALambdaS838S0100000_7;
import kotlin.jvm.internal.ALambdaS891S0100000_7;
import kotlin.jvm.internal.ALambdaS944S0100000_7;
import kotlin.jvm.internal.ALambdaS995S0100000_7;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty1;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes53.dex */
public abstract class BaseProductDetailPage implements InterfaceC333960CwJ, JediView, IDisposableScope, InterfaceC327280ClX, C0CXE, InterfaceC328590Cne, InterfaceC322340CdZ, InterfaceC322940CeX, C0B0X, ByteXGenericLifecycleObserver {
    public final /* synthetic */ DisposableScope a;
    public final FragmentActivity b;
    public final C0B0T c;
    public final ViewModelStore d;
    public final String e;
    public final AnchorV4Param f;
    public final Bundle g;
    public final InterfaceC333710Cvu h;
    public final lifecycleAwareLazy i;
    public final Lazy j;
    public C331740Csj k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public BottomButtonComponent f7044m;
    public C325920CjL n;
    public C328700Cnp o;
    public final C334010CwO p;
    public final PdContext q;
    public final C331730Csi r;

    public abstract void LJIIL();

    @Override // com.bytedance.android.ec.core.async.IDisposableScope, X.InterfaceC325100Ci1
    public final Disposable add(Disposable disposable) {
        Intrinsics.checkNotNullParameter(disposable, "disposable");
        this.a.add(disposable);
        return disposable;
    }

    @Override // com.bytedance.android.ec.core.async.IDisposableScope
    public final void clearDisposable() {
        this.a.clearDisposable();
    }

    @Override // com.bytedance.android.ec.core.async.IDisposableScope
    public final CompositeDisposable compositeDisposable() {
        return this.a.compositeDisposable();
    }

    @Override // androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) throws JSONException, NoSuchFieldException, NoSuchMethodException, Resources.NotFoundException, SecurityException {
        if (event == Lifecycle.Event.ON_CREATE) {
            onCreate();
            return;
        }
        if (event == Lifecycle.Event.ON_START) {
            onStart();
            return;
        }
        if (event == Lifecycle.Event.ON_RESUME) {
            onResume();
            return;
        }
        if (event == Lifecycle.Event.ON_PAUSE) {
            onPause();
        } else if (event == Lifecycle.Event.ON_STOP) {
            onStop();
        } else if (event == Lifecycle.Event.ON_DESTROY) {
            onDestroy();
        }
    }

    @Override // com.bytedance.android.ec.core.async.IDisposableScope
    public final void remove(Disposable disposable) {
        Intrinsics.checkNotNullParameter(disposable, "disposable");
        this.a.remove(disposable);
    }

    @Override // X.InterfaceC333960CwJ
    public final String LJFF() {
        return this.e;
    }

    @Override // X.InterfaceC333960CwJ, com.bytedance.jedi.arch.IdentitySubscriber, com.bytedance.jedi.arch.LifecycleOwnerHolder
    public final C0B0T getLifecycleOwner() {
        return this.c;
    }

    @Override // X.InterfaceC333960CwJ
    public final ViewModelStore getViewModelStore() {
        return this.d;
    }

    @Override // X.InterfaceC322940CeX
    public final LifecycleOwner obtainLifecycleOwner() {
        return this.c;
    }

    @Override // X.C0B0X
    public final Lifecycle bW() {
        return this.c.bW();
    }

    @Override // androidx.lifecycle.LifecycleOwner
    public final Lifecycle getLifecycle() {
        return bW();
    }

    @Override // com.bytedance.jedi.arch.IdentitySubscriber, com.bytedance.jedi.arch.LifecycleOwnerHolder
    public final /* bridge */ /* synthetic */ LifecycleOwner getLifecycleOwner() {
        return this.c;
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

    @Override // X.InterfaceC333960CwJ
    public final String getSessionId() {
        return LJIIIIZZ().c;
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final boolean getUniqueOnlyGlobal() {
        return JediView.DefaultImpls.getUniqueOnlyGlobal(this);
    }

    @Override // X.InterfaceC322940CeX
    public final FragmentManager provideFragmentManager() {
        return this.h.LJIIIIZZ(true);
    }

    @Override // X.InterfaceC333960CwJ
    public final void LJI() {
        InterfaceC333760Cvz interfaceC333760CvzLIZ = this.r.LIZ();
        if (interfaceC333760CvzLIZ != null) {
            interfaceC333760CvzLIZ.closeComment();
        }
    }

    public final AnchorV4VM LJIIIIZZ() {
        return (AnchorV4VM) this.i.getValue();
    }

    @Override // com.bytedance.jedi.arch.IdentitySubscriber, com.bytedance.jedi.arch.ReceiverHolder
    public final IdentitySubscriber getReceiver() {
        JediView.DefaultImpls.getReceiver(this);
        return this;
    }

    @Override // X.InterfaceC327280ClX
    public final RecyclerView getRecyclerView() {
        C331740Csj c331740Csj = this.k;
        if (c331740Csj != null) {
            return c331740Csj.LJII;
        }
        return null;
    }

    @Override // X.InterfaceC328590Cne
    public final void onRemotePackFetched() {
        C334970Cxw c334970CxwLIZ = C328290CnA.LIZ(LJIIIIZZ());
        if (c334970CxwLIZ != null) {
            c334970CxwLIZ.LIZLLL(null);
        }
    }

    @Override // X.InterfaceC333960CwJ
    public final View provideTopRightViews() {
        InterfaceC327630Cm6 interfaceC327630Cm6LJFF = this.r.LJFF();
        if (interfaceC327630Cm6LJFF != null) {
            return interfaceC327630Cm6LJFF.provideTopRightViews();
        }
        return null;
    }

    @Override // X.InterfaceC333960CwJ
    public final String LIZLLL() {
        AnchorV4VM anchorV4VMLJIIIIZZ = LJIIIIZZ();
        anchorV4VMLJIIIIZZ.getClass();
        InterfaceC328280Cn9 interfaceC328280Cn9 = (InterfaceC328280Cn9) new AnchorV4VM$headViewAbility$1(anchorV4VMLJIIIIZZ).invoke();
        if (interfaceC328280Cn9 != null) {
            return interfaceC328280Cn9.LIZLLL();
        }
        return null;
    }

    public final boolean LJIIJ() {
        V4NativeParams nativeParams;
        AnchorV4Param anchorV4Param = this.f;
        if (anchorV4Param == null || (nativeParams = anchorV4Param.getNativeParams()) == null || !nativeParams.getFullMode()) {
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC322340CdZ
    public final void openShow() {
        String productId;
        CommonMeta commonMetaBl1 = LJIIIIZZ().bl1();
        if (commonMetaBl1 != null && (productId = commonMetaBl1.getProductId()) != null) {
            C334330Cwu c334330Cwu = AnchorV3DualStreamActivity.o;
            FragmentActivity fragmentActivity = this.b;
            DualStreamParams dualStreamParams = new DualStreamParams(productId);
            c334330Cwu.getClass();
            C334330Cwu.LIZ(fragmentActivity, dualStreamParams);
        }
    }

    @Override // X.InterfaceC327280ClX
    public final void renderFinishFirstImageFrame() {
        if (!C337140D3l.LJI()) {
            InterfaceC331830Css interfaceC331830CssLJI = this.r.LJI();
            if (interfaceC331830CssLJI != null) {
                interfaceC331830CssLJI.LJJIIZI();
            }
            LJIIIIZZ().pl1().LJIIJJI = false;
        }
    }

    @Override // X.InterfaceC333960CwJ
    public final boolean onBackPressed() {
        boolean zAreEqual;
        MutableLiveData mutableLiveDataLJJJJZI;
        InterfaceC333760Cvz interfaceC333760CvzLIZ = this.r.LIZ();
        if (interfaceC333760CvzLIZ != null && (mutableLiveDataLJJJJZI = interfaceC333760CvzLIZ.LJJJJZI()) != null) {
            zAreEqual = Intrinsics.areEqual(mutableLiveDataLJJJJZI.getValue(), Boolean.TRUE);
        } else {
            zAreEqual = false;
        }
        if (zAreEqual) {
            InterfaceC333760Cvz interfaceC333760CvzLIZ2 = this.r.LIZ();
            if (interfaceC333760CvzLIZ2 != null) {
                interfaceC333760CvzLIZ2.closeComment();
            }
            return true;
        }
        closeAnchorV4(true, true);
        return true;
    }

    @Override // X.InterfaceC328590Cne
    public final void onFirstScreenResponseSuccessReturn() {
        if (!C336090Czk.LIZ()) {
            AnchorV3Starter.Companion companion = AnchorV3Starter.LJJJIL;
            FragmentActivity fragmentActivity = this.b;
            CommonMeta commonMetaBl1 = LJIIIIZZ().bl1();
            ALambdaS891S0100000_7 aLambdaS891S0100000_7 = new ALambdaS891S0100000_7(this, 126);
            companion.getClass();
            AnchorV3Starter.Companion.LIZ(fragmentActivity, commonMetaBl1, aLambdaS891S0100000_7);
            return;
        }
        LJIIJJI("enter_product_detail");
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_START)
    public void onStart() {
        InterfaceC333860Cw9 interfaceC333860Cw9;
        C333660Cvp c333660Cvp = this.q.LJI;
        synchronized (c333660Cvp) {
            Collection<C333800Cw3> collectionValues = c333660Cvp.b.values();
            Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
            for (C333800Cw3 c333800Cw3 : collectionValues) {
                if (c333800Cw3.LIZJ && c333800Cw3.LIZLLL) {
                    Object obj = c333800Cw3.LJ;
                    if ((obj instanceof InterfaceC333860Cw9) && (interfaceC333860Cw9 = (InterfaceC333860Cw9) obj) != null) {
                        interfaceC333860Cw9.onStart();
                    }
                }
            }
        }
    }

    @Override // X.InterfaceC333960CwJ
    public final C331850Csu LJ() throws Throwable {
        int i;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        boolean zLJIIJ = LJIIJ();
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(this.b);
        if (zLJIIJ) {
            i = R.layout.__res_0x7f0d0d5e;
        } else {
            i = R.layout.__res_0x7f0d0d60;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2 = null;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(layoutInflaterFrom, i, null, false);
        if (zLJIIJ) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate3, R.id.ojb);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(layoutInflaterFrom, R.layout.__res_0x7f0d0d62, null, false);
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(layoutInflaterFrom, R.layout.__res_0x7f0d0d5f, null, false);
        }
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate3);
        C331850Csu c331850Csu = new C331850Csu(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate3, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2);
        C331740Csj c331740Csj = new C331740Csj(c331850Csu);
        this.k = c331740Csj;
        this.q.LJFF = c331740Csj;
        return c331850Csu;
    }

    public final void LJIILIIL() {
        String strLIZIZ;
        String strOptString;
        String entranceInfo;
        JSONObject jSONObjectLJIJI;
        C326810Ckm c326810Ckm = C326810Ckm.LIZ;
        AnchorV4VM anchorV4VMLJIIIIZZ = LJIIIIZZ();
        c326810Ckm.getClass();
        AnchorV4TrackerImpl anchorV4TrackerImplLIZIZ = C326810Ckm.LIZIZ(anchorV4VMLJIIIIZZ);
        if (anchorV4TrackerImplLIZIZ != null) {
            anchorV4TrackerImplLIZIZ.LIZLLL = MapsKt__MapsJVMKt.mapOf(TuplesKt.to("close_method", "click"));
            anchorV4TrackerImplLIZIZ.LIZ("close_product_detail", true, "", false, null);
        }
        boolean z = true;
        LJIIIIZZ().pl1().LJII = true;
        CommonMeta commonMetaBl1 = LJIIIIZZ().bl1();
        if (commonMetaBl1 != null && (strLIZIZ = C328180Cmz.LIZIZ(commonMetaBl1)) != null) {
            AdLogUtils adLogUtils = AdLogUtils.LIZ;
            CommonMeta commonMetaBl12 = LJIIIIZZ().bl1();
            Map<String, Object> mapLIZ = null;
            if (commonMetaBl12 != null && (entranceInfo = commonMetaBl12.getEntranceInfo()) != null && (jSONObjectLJIJI = C337620D5h.LJIJI(entranceInfo)) != null) {
                strOptString = jSONObjectLJIJI.optString("log_extra");
            } else {
                strOptString = null;
            }
            CommonMeta commonMetaBl13 = LJIIIIZZ().bl1();
            if (commonMetaBl13 != null) {
                mapLIZ = C328180Cmz.LIZ(commonMetaBl13);
            }
            adLogUtils.getClass();
            AdLogUtils.LIZJ(strLIZIZ, strOptString, mapLIZ, true);
        }
        Map<String, ECParamTracker> map = ECParamTrackerCenter.LIZ;
        ECParamTrackerCenter.LIZ(LJIIIIZZ().c);
        InterfaceC333710Cvu interfaceC333710Cvu = this.h;
        CommonMeta commonMetaBl14 = LJIIIIZZ().bl1();
        if (commonMetaBl14 == null || !commonMetaBl14.getFromVideo()) {
            z = false;
        }
        interfaceC333710Cvu.LJII(z);
    }

    public void LJIILJJIL() {
        ISubscriber.DefaultImpls.selectSubscribe$default(this, LJIIIIZZ(), new PropertyReference1Impl() { // from class: com.bytedance.android.shopping.anchorv4.containers.page.BaseProductDetailPage$subscribeViewModelAsync$1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((AnchorV4State) obj).getBottomTipsVisible();
            }
        }, null, new ALambdaS944S0100000_7(this, 85), 2, null);
        ISubscriber.DefaultImpls.selectSubscribe$default(this, LJIIIIZZ(), new PropertyReference1Impl() { // from class: com.bytedance.android.shopping.anchorv4.containers.page.BaseProductDetailPage$subscribeViewModelAsync$3
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((AnchorV4State) obj).getIFindSameGoods();
            }
        }, null, new ALambdaS944S0100000_7(this, 86), 2, null);
        ISubscriber.DefaultImpls.selectSubscribe$default(this, LJIIIIZZ(), new PropertyReference1Impl() { // from class: com.bytedance.android.shopping.anchorv4.containers.page.BaseProductDetailPage$subscribeViewModelAsync$5
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((AnchorV4State) obj).getPendantsVOS();
            }
        }, null, new ALambdaS944S0100000_7(this, 87), 2, null);
        ISubscriber.DefaultImpls.selectSubscribe$default(this, LJIIIIZZ(), new PropertyReference1Impl() { // from class: com.bytedance.android.shopping.anchorv4.containers.page.BaseProductDetailPage$subscribeViewModelAsync$7
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((AnchorV4State) obj).getShopFloatEntry();
            }
        }, null, new ALambdaS944S0100000_7(this, 88), 2, null);
        ISubscriber.DefaultImpls.selectSubscribe$default(this, LJIIIIZZ(), new PropertyReference1Impl() { // from class: com.bytedance.android.shopping.anchorv4.containers.page.BaseProductDetailPage$subscribeViewModelAsync$9
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((AnchorV4State) obj).getAddCartGuide();
            }
        }, null, new ALambdaS944S0100000_7(this, 78), 2, null);
        ISubscriber.DefaultImpls.selectSubscribe$default(this, LJIIIIZZ(), new PropertyReference1Impl() { // from class: com.bytedance.android.shopping.anchorv4.containers.page.BaseProductDetailPage$subscribeViewModelAsync$11
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((AnchorV4State) obj).getGalleryVO();
            }
        }, null, new ALambdaS944S0100000_7(this, 79), 2, null);
        ISubscriber.DefaultImpls.selectSubscribe$default(this, LJIIIIZZ(), new PropertyReference1Impl() { // from class: com.bytedance.android.shopping.anchorv4.containers.page.BaseProductDetailPage$subscribeViewModelAsync$13
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((AnchorV4State) obj).getPlayBackEntryVO();
            }
        }, null, new ALambdaS944S0100000_7(this, 80), 2, null);
        ISubscriber.DefaultImpls.selectSubscribe$default(this, LJIIIIZZ(), new PropertyReference1Impl() { // from class: com.bytedance.android.shopping.anchorv4.containers.page.BaseProductDetailPage$subscribeViewModelAsync$15
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((AnchorV4State) obj).getCommentPreloadData();
            }
        }, null, new ALambdaS944S0100000_7(this, 81), 2, null);
        ISubscriber.DefaultImpls.selectSubscribe$default(this, LJIIIIZZ(), new PropertyReference1Impl() { // from class: com.bytedance.android.shopping.anchorv4.containers.page.BaseProductDetailPage$subscribeViewModelAsync$17
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((AnchorV4State) obj).getQuestionnaireEntrance();
            }
        }, null, new ALambdaS944S0100000_7(this, 82), 2, null);
        ISubscriber.DefaultImpls.selectSubscribe$default(this, LJIIIIZZ(), new PropertyReference1Impl() { // from class: com.bytedance.android.shopping.anchorv4.containers.page.BaseProductDetailPage$subscribeViewModelAsync$19
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((AnchorV4State) obj).getPendantContainerVO();
            }
        }, null, new ALambdaS944S0100000_7(this, 83), 2, null);
        ISubscriber.DefaultImpls.selectSubscribe$default(this, LJIIIIZZ(), new PropertyReference1Impl() { // from class: com.bytedance.android.shopping.anchorv4.containers.page.BaseProductDetailPage$subscribeViewModelAsync$21
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((AnchorV4State) obj).getMoreVideo();
            }
        }, null, new ALambdaS944S0100000_7(this, 84), 2, null);
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_PAUSE)
    public void onPause() {
        InterfaceC333860Cw9 interfaceC333860Cw9;
        C333660Cvp c333660Cvp = this.q.LJI;
        synchronized (c333660Cvp) {
            Collection<C333800Cw3> collectionValues = c333660Cvp.b.values();
            Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
            for (C333800Cw3 c333800Cw3 : collectionValues) {
                if (c333800Cw3.LIZJ && c333800Cw3.LIZLLL) {
                    Object obj = c333800Cw3.LJ;
                    if ((obj instanceof InterfaceC333860Cw9) && (interfaceC333860Cw9 = (InterfaceC333860Cw9) obj) != null) {
                        interfaceC333860Cw9.onPause();
                    }
                }
            }
        }
        BottomButtonComponent bottomButtonComponent = this.f7044m;
        if (bottomButtonComponent != null) {
            bottomButtonComponent.j = true;
            C325330CiO c325330CiO = bottomButtonComponent.c;
            if (c325330CiO != null) {
                c325330CiO.LJFF(false);
            }
        }
        C326810Ckm c326810Ckm = C326810Ckm.LIZ;
        AnchorV4VM anchorV4VMLJIIIIZZ = LJIIIIZZ();
        c326810Ckm.getClass();
        AnchorV4TrackerImpl anchorV4TrackerImplLIZIZ = C326810Ckm.LIZIZ(anchorV4VMLJIIIIZZ);
        if (anchorV4TrackerImplLIZIZ != null) {
            anchorV4TrackerImplLIZIZ.LIZLLL = MapsKt__MapsKt.mapOf(TuplesKt.to("duration", Long.valueOf(LJIIIIZZ().kl1())), TuplesKt.to("btm", "a1.b8094.c0.d0"));
            anchorV4TrackerImplLIZIZ.LIZLLL(null, "a1.b8094.c0.d0", this.q.LJIIIIZZ);
            anchorV4TrackerImplLIZIZ.LIZ("commodity_duration", true, "", true, PageFinder.via(this));
        }
        LJIIIIZZ().Zk1();
        LJIIIIZZ().onPause();
        LJIIIIZZ().Il1(LJIIIIZZ().pl1().LJFF);
        LJIIIIZZ().tm1().LIZIZ();
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_STOP)
    public void onStop() {
        InterfaceC333860Cw9 interfaceC333860Cw9;
        C333660Cvp c333660Cvp = this.q.LJI;
        synchronized (c333660Cvp) {
            Collection<C333800Cw3> collectionValues = c333660Cvp.b.values();
            Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
            for (C333800Cw3 c333800Cw3 : collectionValues) {
                if (c333800Cw3.LIZJ && c333800Cw3.LIZLLL) {
                    Object obj = c333800Cw3.LJ;
                    if ((obj instanceof InterfaceC333860Cw9) && (interfaceC333860Cw9 = (InterfaceC333860Cw9) obj) != null) {
                        interfaceC333860Cw9.onStop();
                    }
                }
            }
        }
        ShoppingOpenAppBackLogWatcher.LIZ.getClass();
        if (ShoppingOpenAppBackLogWatcher.LIZLLL) {
            LJIIIIZZ().K = System.currentTimeMillis();
        }
        Observable observableDelay = Observable.just(0).delay(1L, TimeUnit.SECONDS);
        final AFLambdaS359S0000000_7 aFLambdaS359S0000000_7 = AFLambdaS359S0000000_7.get$arr$(87);
        Disposable disposableSubscribe = observableDelay.takeWhile(new Predicate(aFLambdaS359S0000000_7) { // from class: X.0CwS
            public final /* synthetic */ Function1 a;

            {
                Intrinsics.checkNotNullParameter(aFLambdaS359S0000000_7, "function");
                this.a = aFLambdaS359S0000000_7;
            }

            @Override // io.reactivex.functions.Predicate
            public final /* synthetic */ boolean test(Object obj2) {
                return ((Boolean) this.a.invoke(obj2)).booleanValue();
            }
        }).subscribe(new AConsumerS95S0100000_7((Function1) new ALambdaS891S0100000_7(this, 129), 25));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
        DisposableScopeKt.addTo(disposableSubscribe, this);
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public void onDestroy() throws JSONException {
        String sessionId;
        String str;
        InterfaceC333860Cw9 interfaceC333860Cw9;
        C333660Cvp c333660Cvp = this.q.LJI;
        synchronized (c333660Cvp) {
            Collection<C333800Cw3> collectionValues = c333660Cvp.b.values();
            Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
            Iterator<T> it = collectionValues.iterator();
            while (true) {
                sessionId = null;
                if (!it.hasNext()) {
                    break;
                }
                C333800Cw3 c333800Cw3 = (C333800Cw3) it.next();
                if (c333800Cw3.LIZJ && c333800Cw3.LIZLLL) {
                    Object obj = c333800Cw3.LJ;
                    if ((obj instanceof InterfaceC333860Cw9) && (interfaceC333860Cw9 = (InterfaceC333860Cw9) obj) != null) {
                        interfaceC333860Cw9.onDestroy();
                    }
                }
            }
        }
        LJIIIIZZ().Jl1();
        ECProcessMonitor eCProcessMonitor = ECProcessMonitor.LIZ;
        long j = LJIIIIZZ().pl1().LJJII;
        String str2 = LJIIIIZZ().c;
        eCProcessMonitor.getClass();
        ECProcessMonitor.LJIIZILJ(j, str2);
        BottomButtonComponent bottomButtonComponent = this.f7044m;
        if (bottomButtonComponent != null) {
            EventBusWrapper.unregister(bottomButtonComponent);
            C325330CiO c325330CiO = bottomButtonComponent.c;
            if (c325330CiO != null) {
                c325330CiO.LIZJ();
            }
        }
        bW().removeObserver(LJIIIIZZ());
        LJIIIIZZ().onDestroy();
        GULShowManager gULShowManagerLl1 = LJIIIIZZ().ll1();
        gULShowManagerLl1.LIZ.clear();
        CompositeDisposable compositeDisposable = gULShowManagerLl1.LIZIZ;
        if (compositeDisposable != null) {
            compositeDisposable.dispose();
        }
        ((C320820Cb7) this.j.getValue()).LIZ();
        if (LJIIIIZZ().pl1().LJIIJJI) {
            C326810Ckm c326810Ckm = C326810Ckm.LIZ;
            AnchorV4VM anchorV4VMLJIIIIZZ = LJIIIIZZ();
            c326810Ckm.getClass();
            AnchorV4TrackerImpl anchorV4TrackerImplLIZIZ = C326810Ckm.LIZIZ(anchorV4VMLJIIIIZZ);
            if (anchorV4TrackerImplLIZIZ != null) {
                if (LJIIJ()) {
                    str = "full_screen";
                } else {
                    str = "half_screen";
                }
                anchorV4TrackerImplLIZIZ.LIZLLL = MapsKt__MapsJVMKt.mapOf(TuplesKt.to("page_type", str));
                anchorV4TrackerImplLIZIZ.LIZ("close_product_detail_preload", true, "", false, null);
            }
        }
        AnchorV4Param anchorV4Param = this.f;
        if (anchorV4Param != null) {
            sessionId = anchorV4Param.getSessionId();
        }
        C333680Cvr.LIZIZ(sessionId);
        C334010CwO c334010CwO = this.p;
        Object container = this.h.getFragment();
        if (container == null) {
            container = this.b;
        }
        c334010CwO.getClass();
        Intrinsics.checkNotNullParameter(container, "container");
        C2272521DqR c2272521DqR = c334010CwO.LIZIZ;
        if (c2272521DqR != null) {
            if (container instanceof FragmentActivity) {
                ((FragmentActivity) container).getSupportFragmentManager().unregisterFragmentLifecycleCallbacks(c2272521DqR);
            } else if (container instanceof Fragment) {
                Fragment fragment = (Fragment) container;
                if (fragment.isAdded()) {
                    FragmentManager fragmentManager = fragment.getFragmentManager();
                    if (fragmentManager != null) {
                        fragmentManager.unregisterFragmentLifecycleCallbacks(c2272521DqR);
                    }
                    fragment.getChildFragmentManager().unregisterFragmentLifecycleCallbacks(c2272521DqR);
                }
            }
        }
        if (!C333980CwL.LIZ) {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("page_name", "pdp");
            C0D0X.LIZIZ("return_before_page_show", jSONObject, false);
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
    public void onResume() {
        String normalSkuId;
        AnchorV4Adapter anchorV4AdapterLJIIL;
        InterfaceC333860Cw9 interfaceC333860Cw9;
        C333660Cvp c333660Cvp = this.q.LJI;
        synchronized (c333660Cvp) {
            Collection<C333800Cw3> collectionValues = c333660Cvp.b.values();
            Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
            for (C333800Cw3 c333800Cw3 : collectionValues) {
                if (c333800Cw3.LIZJ && c333800Cw3.LIZLLL) {
                    Object obj = c333800Cw3.LJ;
                    if ((obj instanceof InterfaceC333860Cw9) && (interfaceC333860Cw9 = (InterfaceC333860Cw9) obj) != null) {
                        interfaceC333860Cw9.onResume();
                    }
                }
            }
        }
        BottomButtonComponent bottomButtonComponent = this.f7044m;
        if (bottomButtonComponent != null) {
            bottomButtonComponent.j = false;
            C325330CiO c325330CiO = bottomButtonComponent.c;
            if (c325330CiO != null) {
                c325330CiO.LJFF(true);
            }
        }
        AnchorV4DataManager anchorV4DataManager = AnchorV4DataManager.LIZ;
        String str = LJIIIIZZ().c;
        anchorV4DataManager.getClass();
        AnchorV4DataManager.LJ = str;
        if (!this.l && (!ECExperiments.LJJIIJ() || LJIIIIZZ().b1)) {
            LJIIIIZZ().jm1();
            LJIIIIZZ().b1 = false;
        }
        this.l = false;
        AnchorV4VM anchorV4VMLJIIIIZZ = LJIIIIZZ();
        if (anchorV4VMLJIIIIZZ.K > 0) {
            long jCurrentTimeMillis = System.currentTimeMillis() - LJIIIIZZ().K;
            InterfaceC325800Cj9 interfaceC325800Cj9LIZIZ = this.r.LIZIZ();
            if (interfaceC325800Cj9LIZIZ != null && (anchorV4AdapterLJIIL = interfaceC325800Cj9LIZIZ.LJIIL()) != null) {
                anchorV4AdapterLJIIL.LLLLLLLLL(MapsKt__MapsJVMKt.mapOf(TuplesKt.to("background_time", Integer.valueOf((int) (jCurrentTimeMillis / 1000)))), false);
            }
            GlobalActionHandler globalActionHandler = anchorV4VMLJIIIIZZ.H2;
            if (globalActionHandler != null) {
                globalActionHandler.LJ();
            }
            anchorV4VMLJIIIIZZ.K = 0L;
            AnchorV4TrackerImpl anchorV4TrackerImpl = LJIIIIZZ().H0;
            if (anchorV4TrackerImpl != null) {
                Pair[] pairArr = new Pair[2];
                pairArr[0] = TuplesKt.to("background_time", Integer.valueOf((int) (jCurrentTimeMillis / 1000)));
                CommonMeta commonMetaBl1 = LJIIIIZZ().bl1();
                if (commonMetaBl1 == null || (normalSkuId = commonMetaBl1.getNormalSkuId()) == null) {
                    normalSkuId = "";
                }
                pairArr[1] = TuplesKt.to("pdp_selected_sku_id", normalSkuId);
                anchorV4TrackerImpl.LIZLLL = MapsKt__MapsKt.mapOf(pairArr);
                anchorV4TrackerImpl.LIZ("leave_pdp_duration", true, "", false, null);
            }
        }
        LJIIIIZZ().em1();
        LJIIIIZZ().onResume();
        LJIIIIZZ().tm1().LIZJ();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v63, types: [X.1DqR, androidx.fragment.app.FragmentManager$FragmentLifecycleCallbacks] */
    @OnLifecycleEvent(Lifecycle.Event.ON_CREATE)
    public void onCreate() throws JSONException, NoSuchFieldException, NoSuchMethodException, Resources.NotFoundException, SecurityException {
        String sessionId;
        AbstractC331090Crg abstractC331090Crg;
        AbstractC331090Crg abstractC331090Crg2;
        UserInteractFrameLayout userInteractFrameLayout;
        LiveData<Boolean> liveDataLJJJLIIL;
        InterfaceC333860Cw9 interfaceC333860Cw9;
        String sessionId2;
        UserInteractFrameLayout userInteractFrameLayout2;
        UserInteractFrameLayout userInteractFrameLayout3;
        LJIIIIZZ().C2 = this;
        LJIIIIZZ().pl1().LJJII = System.currentTimeMillis();
        PdpSliceRegister pdpSliceRegister = PdpSliceRegister.LIZ;
        FragmentActivity fragmentActivity = this.b;
        pdpSliceRegister.getClass();
        PdpSliceRegister.LIZ(fragmentActivity);
        AnchorV4Param anchorV4Param = this.f;
        FrameLayout frameLayout = null;
        if (anchorV4Param != null) {
            sessionId = anchorV4Param.getSessionId();
        } else {
            sessionId = null;
        }
        C334280Cwp c334280Cwp = C333680Cvr.LIZ.get(sessionId);
        final boolean z = true;
        if (c334280Cwp != null) {
            c334280Cwp.LIZ = true;
        }
        LJIIIIZZ().cl1(this.f, this, this, LJIIJ(), true);
        AnchorV4VM anchorV4VMLJIIIIZZ = LJIIIIZZ();
        anchorV4VMLJIIIIZZ.getClass();
        anchorV4VMLJIIIIZZ.o = this;
        anchorV4VMLJIIIIZZ.p = this;
        LJIIIIZZ().Ol1(this.b, this.g);
        C334970Cxw c334970CxwLIZ = C328290CnA.LIZ(LJIIIIZZ());
        if (c334970CxwLIZ != null) {
            C331740Csj c331740Csj = this.k;
            if (c331740Csj != null) {
                userInteractFrameLayout3 = c331740Csj.LJI;
            } else {
                userInteractFrameLayout3 = null;
            }
            c334970CxwLIZ.LJI(userInteractFrameLayout3);
        }
        AnchorV4Param anchorV4Param2 = this.f;
        if (anchorV4Param2 != null && (sessionId2 = anchorV4Param2.getSessionId()) != null) {
            AnchorV4DataManager anchorV4DataManager = AnchorV4DataManager.LIZ;
            C331740Csj c331740Csj2 = this.k;
            if (c331740Csj2 != null) {
                userInteractFrameLayout2 = c331740Csj2.LJI;
            } else {
                userInteractFrameLayout2 = null;
            }
            anchorV4DataManager.getClass();
            AnchorV4DataManager.LJIIJ(userInteractFrameLayout2, sessionId2);
        }
        LJIIIIZZ().d = BtmSDK.INSTANCE.getPageId(this.q.LJIIIIZZ);
        bW().addObserver(LJIIIIZZ());
        ((C320820Cb7) this.j.getValue()).LIZIZ(this.h.LJI());
        IPreConnectAbility iPreConnectAbilityLIZ = C350570Di0.LIZ();
        if (iPreConnectAbilityLIZ != null) {
            PreConnectAbilityExt.INSTANCE.preConnectHost(iPreConnectAbilityLIZ, this, C415730GBs.LIZ, null);
        }
        ActionContext actionContext = new ActionContext(this.b, this.h.LJIIIIZZ(true), new C331300Cs1(this.b, LJIIIIZZ()));
        Fragment fragment = this.h.getFragment();
        if (fragment != null) {
            ActionContext.Companion.setActionContext(fragment, actionContext);
        } else {
            ActionContext.Companion.setActionContext(this.b, actionContext);
        }
        C331730Csi c331730Csi = this.r;
        C333660Cvp c333660Cvp = c331730Csi.LIZ.LJI;
        ALambdaS838S0100000_7 aLambdaS838S0100000_7 = new ALambdaS838S0100000_7(c331730Csi, 338);
        c333660Cvp.getClass();
        c333660Cvp.c = true;
        aLambdaS838S0100000_7.invoke();
        c333660Cvp.c = false;
        C333660Cvp c333660Cvp2 = this.q.LJI;
        synchronized (c333660Cvp2) {
            Collection<C333800Cw3> collectionValues = c333660Cvp2.b.values();
            Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
            for (C333800Cw3 c333800Cw3 : collectionValues) {
                if (c333800Cw3.LIZJ && c333800Cw3.LIZLLL) {
                    Object obj = c333800Cw3.LJ;
                    if ((obj instanceof InterfaceC333860Cw9) && (interfaceC333860Cw9 = (InterfaceC333860Cw9) obj) != null) {
                        interfaceC333860Cw9.onCreate();
                    }
                }
            }
        }
        InterfaceC325800Cj9 interfaceC325800Cj9LIZIZ = this.r.LIZIZ();
        if (interfaceC325800Cj9LIZIZ != null) {
            interfaceC325800Cj9LIZIZ.LJJIJLIJ();
            this.q.LJII = interfaceC325800Cj9LIZIZ.LJIIL().I;
        }
        LJIIIIZZ().g2.LIZLLL = new InterfaceC327580Cm1() { // from class: X.0Csk
            @Override // X.InterfaceC327580Cm1
            public final ViewGroup LIZ() {
                C331740Csj c331740Csj3 = this.LIZ.k;
                if (c331740Csj3 != null) {
                    return c331740Csj3.LIZJ;
                }
                return null;
            }

            @Override // X.InterfaceC327580Cm1
            public final ViewGroup LIZIZ() {
                C331740Csj c331740Csj3 = this.LIZ.k;
                if (c331740Csj3 != null) {
                    return c331740Csj3.LIZIZ;
                }
                return null;
            }

            @Override // X.InterfaceC327580Cm1
            public final View getRootView() {
                C331740Csj c331740Csj3 = this.LIZ.k;
                if (c331740Csj3 != null) {
                    return c331740Csj3.LJI;
                }
                return null;
            }

            @Override // X.InterfaceC327580Cm1
            public final void LIZLLL(boolean z2) {
                this.LIZ.LJIIIZ(z2);
            }

            @Override // X.InterfaceC327580Cm1
            public final void LIZJ(boolean z2) {
                C323210Cey c323210Cey;
                C327300ClZ c327300ClZ;
                InterfaceC327630Cm6 interfaceC327630Cm6LJFF = this.LIZ.r.LJFF();
                if (interfaceC327630Cm6LJFF != null) {
                    C331740Csj c331740Csj3 = this.LIZ.k;
                    C325960CjP c325960CjPLIZIZ = null;
                    if (c331740Csj3 != null) {
                        View view = c331740Csj3.LIZJ;
                        if (view == null) {
                            view = c331740Csj3.LIZ.LIZ;
                        }
                        c323210Cey = (C323210Cey) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.avm);
                    } else {
                        c323210Cey = null;
                    }
                    C331740Csj c331740Csj4 = this.LIZ.k;
                    if (c331740Csj4 != null) {
                        View view2 = c331740Csj4.LIZJ;
                        if (view2 == null) {
                            view2 = c331740Csj4.LIZ.LIZ;
                        }
                        c327300ClZ = (C327300ClZ) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.avr);
                    } else {
                        c327300ClZ = null;
                    }
                    C331740Csj c331740Csj5 = this.LIZ.k;
                    if (c331740Csj5 != null) {
                        c325960CjPLIZIZ = c331740Csj5.LIZIZ();
                    }
                    interfaceC327630Cm6LJFF.LJJIJIIJI(z2, c323210Cey, c327300ClZ, c325960CjPLIZIZ);
                }
                InterfaceC327630Cm6 interfaceC327630Cm6LJFF2 = this.LIZ.r.LJFF();
                if (interfaceC327630Cm6LJFF2 != null) {
                    interfaceC327630Cm6LJFF2.LIZIZ(1.0f);
                }
            }
        };
        C327570Cm0 c327570Cm0 = LJIIIIZZ().g2;
        c327570Cm0.LIZIZ();
        c327570Cm0.LIZ();
        LJIIIZ(LJIIIIZZ().g2.LIZJ());
        C329670CpO c329670CpO = LJIIIIZZ().y2;
        C331740Csj c331740Csj3 = this.k;
        if (c331740Csj3 != null) {
            abstractC331090Crg = c331740Csj3.LJII;
        } else {
            abstractC331090Crg = null;
        }
        c329670CpO.LLJJJJLIIL(abstractC331090Crg, (InterfaceC327380Clh) this.r.LIZ.LJI.LIZ(InterfaceC327380Clh.class), (InterfaceC325790Cj8) this.r.LIZ.LJI.LIZ(InterfaceC325790Cj8.class), (InterfaceC329780CpZ) this.r.LIZ.LJI.LIZ(InterfaceC329780CpZ.class));
        C329650CpM c329650CpM = LJIIIIZZ().x2;
        C331740Csj c331740Csj4 = this.k;
        if (c331740Csj4 != null) {
            frameLayout = c331740Csj4.LJIILJJIL;
        }
        ALambdaS838S0100000_7 aLambdaS838S0100000_72 = new ALambdaS838S0100000_7(this, 333);
        c329650CpM.getClass();
        c329650CpM.LIZLLL = frameLayout;
        c329650CpM.LJ.LIZJ = aLambdaS838S0100000_72;
        InterfaceC327630Cm6 interfaceC327630Cm6LJFF = this.r.LJFF();
        if (interfaceC327630Cm6LJFF != null) {
            interfaceC327630Cm6LJFF.LJIJJLI();
        }
        InterfaceC331830Css interfaceC331830CssLJI = this.r.LJI();
        if (interfaceC331830CssLJI != null && (liveDataLJJJLIIL = interfaceC331830CssLJI.LJJJLIIL()) != null) {
            liveDataLJJJLIIL.observe(this.c, new C338020D6v(new ALambdaS891S0100000_7(this, 133)));
        }
        JediView.DefaultImpls.subscribe(this, LJIIIIZZ(), C333850Cw8.LIZ(), new ALambdaS944S0100000_7(this, 71));
        JediView.DefaultImpls.selectSubscribe(this, LJIIIIZZ(), new PropertyReference1Impl() { // from class: com.bytedance.android.shopping.anchorv4.containers.page.BaseProductDetailPage$subscribeViewModel$2
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj2) {
                return ((AnchorV4State) obj2).getSupermarketCartBarData();
            }
        }, C333850Cw8.LIZ(), new ALambdaS944S0100000_7(this, 76));
        JediView.DefaultImpls.selectSubscribe(this, LJIIIIZZ(), new PropertyReference1Impl() { // from class: com.bytedance.android.shopping.anchorv4.containers.page.BaseProductDetailPage$subscribeViewModel$4
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj2) {
                return ((AnchorV4State) obj2).getTemplates();
            }
        }, C333850Cw8.LIZ(), new ALambdaS944S0100000_7(this, 77));
        JediView.DefaultImpls.selectSubscribe(this, LJIIIIZZ(), new PropertyReference1Impl() { // from class: com.bytedance.android.shopping.anchorv4.containers.page.BaseProductDetailPage$subscribeViewModel$6
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj2) {
                return ((AnchorV4State) obj2).getShowMoreEntrance();
            }
        }, new PropertyReference1Impl() { // from class: com.bytedance.android.shopping.anchorv4.containers.page.BaseProductDetailPage$subscribeViewModel$7
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj2) {
                return ((AnchorV4State) obj2).getTopRightControlsVO();
            }
        }, new PropertyReference1Impl() { // from class: com.bytedance.android.shopping.anchorv4.containers.page.BaseProductDetailPage$subscribeViewModel$8
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj2) {
                return ((AnchorV4State) obj2).getTopNavVO();
            }
        }, C333850Cw8.LIZ(), new Function4<IdentitySubscriber, List<? extends String>, TopRightControlsVO, TopNavVO, Unit>() { // from class: com.bytedance.android.shopping.anchorv4.containers.page.BaseProductDetailPage$subscribeViewModel$9
            {
                super(4);
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // kotlin.jvm.functions.Function4
            public /* bridge */ /* synthetic */ Unit invoke(IdentitySubscriber identitySubscriber, List<? extends String> list, TopRightControlsVO topRightControlsVO, TopNavVO topNavVO) {
                IdentitySubscriber selectSubscribe = identitySubscriber;
                List<? extends String> list2 = list;
                TopRightControlsVO topRightControlsVO2 = topRightControlsVO;
                TopNavVO topNavVO2 = topNavVO;
                Intrinsics.checkNotNullParameter(selectSubscribe, "$this$selectSubscribe");
                if (list2 != null && !list2.isEmpty()) {
                    if (topRightControlsVO2 != 0) {
                        topRightControlsVO2.setShowExtraElement(list2);
                    }
                    InterfaceC327630Cm6 interfaceC327630Cm6LJFF2 = this.this$0.r.LJFF();
                    if (interfaceC327630Cm6LJFF2 != null) {
                        interfaceC327630Cm6LJFF2.LJJ(topRightControlsVO2, topNavVO2);
                    }
                }
                return Unit.INSTANCE;
            }
        });
        JediView.DefaultImpls.selectSubscribe(this, LJIIIIZZ(), new PropertyReference1Impl() { // from class: com.bytedance.android.shopping.anchorv4.containers.page.BaseProductDetailPage$subscribeViewModel$10
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj2) {
                return ((AnchorV4State) obj2).getDetailImageList();
            }
        }, C333850Cw8.LIZ(), new ALambdaS944S0100000_7(this, 68));
        JediView.DefaultImpls.selectSubscribe(this, LJIIIIZZ(), new PropertyReference1Impl() { // from class: com.bytedance.android.shopping.anchorv4.containers.page.BaseProductDetailPage$subscribeViewModel$12
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj2) {
                return ((AnchorV4State) obj2).getCollapseInfo();
            }
        }, C333850Cw8.LIZ(), new ALambdaS944S0100000_7(this, 69));
        JediView.DefaultImpls.selectSubscribe(this, LJIIIIZZ(), new PropertyReference1Impl() { // from class: com.bytedance.android.shopping.anchorv4.containers.page.BaseProductDetailPage$subscribeViewModel$14
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj2) {
                return ((AnchorV4State) obj2).getTopRightControlsVO();
            }
        }, new PropertyReference1Impl() { // from class: com.bytedance.android.shopping.anchorv4.containers.page.BaseProductDetailPage$subscribeViewModel$15
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj2) {
                return ((AnchorV4State) obj2).getTopNavVO();
            }
        }, C333850Cw8.LIZ(), new ALambdaS995S0100000_7(this, 8));
        JediView.DefaultImpls.selectSubscribe(this, LJIIIIZZ(), new PropertyReference1Impl() { // from class: com.bytedance.android.shopping.anchorv4.containers.page.BaseProductDetailPage$subscribeViewModel$17
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj2) {
                return ((AnchorV4State) obj2).getBottomButtonVO();
            }
        }, C333850Cw8.LIZ(), new ALambdaS944S0100000_7(this, 70));
        JediView.DefaultImpls.selectSubscribe(this, LJIIIIZZ(), new PropertyReference1Impl() { // from class: com.bytedance.android.shopping.anchorv4.containers.page.BaseProductDetailPage$subscribeViewModel$19
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj2) {
                return ((AnchorV4State) obj2).getBottomNavVO();
            }
        }, C333850Cw8.LIZ(), new ALambdaS944S0100000_7(this, 72));
        JediView.DefaultImpls.selectSubscribe(this, LJIIIIZZ(), new PropertyReference1Impl() { // from class: com.bytedance.android.shopping.anchorv4.containers.page.BaseProductDetailPage$subscribeViewModel$21
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj2) {
                return ((AnchorV4State) obj2).getScrollNodes();
            }
        }, C333850Cw8.LIZ(), new ALambdaS944S0100000_7(this, 73));
        JediView.DefaultImpls.selectSubscribe(this, LJIIIIZZ(), new PropertyReference1Impl() { // from class: com.bytedance.android.shopping.anchorv4.containers.page.BaseProductDetailPage$subscribeViewModel$23
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj2) {
                return ((AnchorV4State) obj2).getSmallVideoWindowVO();
            }
        }, C333850Cw8.LIZ(), new ALambdaS944S0100000_7(this, 74));
        JediView.DefaultImpls.selectSubscribe(this, LJIIIIZZ(), new PropertyReference1Impl() { // from class: com.bytedance.android.shopping.anchorv4.containers.page.BaseProductDetailPage$subscribeViewModel$25
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj2) {
                return ((AnchorV4State) obj2).getHeadV2();
            }
        }, C333850Cw8.LIZ(), new ALambdaS944S0100000_7(this, 75));
        LJIIIIZZ().P2.LJIIIIZZ(new C0D3Q() { // from class: X.0Cw0
            @Override // X.C0D3Q
            public final void LIZLLL() {
                this.LJ.LJIILJJIL();
            }

            @Override // X.C0D3Q
            public final boolean LIZJ() {
                if (this.LJ.c.b.getCurrentState() == Lifecycle.State.DESTROYED) {
                    return true;
                }
                return false;
            }

            {
                super(-1);
            }
        });
        LJIIIIZZ().Nl1(this);
        C331740Csj c331740Csj5 = this.k;
        if (c331740Csj5 != null && (userInteractFrameLayout = c331740Csj5.LJI) != null) {
            LJIIIIZZ().Dl1(userInteractFrameLayout);
            C323820Cfx.LIZIZ(userInteractFrameLayout, this);
        }
        C331740Csj c331740Csj6 = this.k;
        if (c331740Csj6 != null && (abstractC331090Crg2 = c331740Csj6.LJII) != null) {
            abstractC331090Crg2.addOnScrollListener(new ASListenerS3S0100000_7(this, 10));
            final PdpPerfOptManager pdpPerfOptManager = LJIIIIZZ().T2;
            pdpPerfOptManager.getClass();
            C333820Cw5 c333820Cw5 = C337140D3l.LIZIZ;
            final int iLIZJ = c333820Cw5.LIZJ();
            if (iLIZJ > 0) {
                if (c333820Cw5.LIZLLL() != 0) {
                    z = false;
                }
                final boolean zLIZIZ = c333820Cw5.LIZIZ();
                abstractC331090Crg2.addOnScrollListener(new RecyclerView.OnScrollListener() { // from class: X.0CoJ
                    public int a;

                    @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
                    public final void onScrollStateChanged(RecyclerView recyclerView, int i) {
                        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
                        super.onScrollStateChanged(recyclerView, i);
                        if (i == 0 && !z) {
                            pdpPerfOptManager.LIZ(recyclerView, this.a, iLIZJ, zLIZIZ);
                        }
                    }

                    @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
                    public final void onScrolled(RecyclerView recyclerView, int i, int i2) {
                        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
                        this.a = i2;
                        if (z) {
                            pdpPerfOptManager.LIZ(recyclerView, i2, iLIZJ, zLIZIZ);
                        }
                    }
                });
            }
        }
        LJIIIIZZ().P2.LJI(new C0D3Q() { // from class: X.0CwD
            @Override // X.C0D3Q
            public final void LIZLLL() {
                BaseProductDetailPage baseProductDetailPage = this.LJ;
                baseProductDetailPage.h.LJ(baseProductDetailPage);
            }

            {
                super(3);
            }
        });
        C334010CwO c334010CwO = this.p;
        FragmentManager.FragmentLifecycleCallbacks fragmentLifecycleCallbacks = new FragmentManager.FragmentLifecycleCallbacks() { // from class: X.0CnS
            @Override // androidx.fragment.app.FragmentManager.FragmentLifecycleCallbacks
            public final void onFragmentDestroyed(FragmentManager fm, Fragment f) {
                C325920CjL c325920CjL;
                Intrinsics.checkNotNullParameter(fm, "fm");
                Intrinsics.checkNotNullParameter(f, "f");
                if (f instanceof InterfaceC328530CnY) {
                    C329320Cop c329320CopTl1 = this.a.LJIIIIZZ().tl1();
                    List<? extends InterfaceC329310Coo> list = c329320CopTl1.LJIIL;
                    if (list != null) {
                        Iterator<? extends InterfaceC329310Coo> it = list.iterator();
                        while (it.hasNext()) {
                            it.next().LJ();
                        }
                    }
                    c329320CopTl1.LJIIL = null;
                    if (ECSettingKeys.INSTANCE.getEC_CART_HALF_PANEL_ADAPT_PDP() && (c325920CjL = this.a.n) != null) {
                        c325920CjL.onPageResume();
                    }
                }
            }

            @Override // androidx.fragment.app.FragmentManager.FragmentLifecycleCallbacks
            public final void onFragmentCreated(FragmentManager fm, Fragment f, Bundle bundle) {
                C325920CjL c325920CjL;
                Intrinsics.checkNotNullParameter(fm, "fm");
                Intrinsics.checkNotNullParameter(f, "f");
                if (f instanceof InterfaceC328530CnY) {
                    C329320Cop c329320CopTl1 = this.a.LJIIIIZZ().tl1();
                    c329320CopTl1.getClass();
                    ArrayList arrayList = new ArrayList();
                    Iterator it = ((ArrayList) c329320CopTl1.LJIIIIZZ).iterator();
                    while (it.hasNext()) {
                        InterfaceC329310Coo interfaceC329310Coo = (InterfaceC329310Coo) it.next();
                        if (interfaceC329310Coo.isPlaying() && !C328910CoA.LIZ(interfaceC329310Coo)) {
                            interfaceC329310Coo.LJIIIZ();
                            arrayList.add(interfaceC329310Coo);
                        }
                    }
                    c329320CopTl1.LJIIL = arrayList;
                    if (ECSettingKeys.INSTANCE.getEC_CART_HALF_PANEL_ADAPT_PDP() && (c325920CjL = this.a.n) != null) {
                        c325920CjL.onPagePause();
                    }
                }
            }
        };
        c334010CwO.getClass();
        ((ArrayList) c334010CwO.LIZ).add(fragmentLifecycleCallbacks);
        final C334010CwO c334010CwO2 = this.p;
        Object container = this.h.getFragment();
        if (container == null) {
            container = this.b;
        }
        c334010CwO2.getClass();
        Intrinsics.checkNotNullParameter(container, "container");
        ?? r2 = new FragmentManager.FragmentLifecycleCallbacks() { // from class: X.1DqR
            @Override // androidx.fragment.app.FragmentManager.FragmentLifecycleCallbacks
            public final void onFragmentDestroyed(FragmentManager fm, Fragment f) {
                Intrinsics.checkNotNullParameter(fm, "fm");
                Intrinsics.checkNotNullParameter(f, "f");
                Iterator<FragmentManager.FragmentLifecycleCallbacks> it = c334010CwO2.LIZ.iterator();
                while (it.hasNext()) {
                    it.next().onFragmentDestroyed(fm, f);
                }
            }

            @Override // androidx.fragment.app.FragmentManager.FragmentLifecycleCallbacks
            public final void onFragmentDetached(FragmentManager fm, Fragment f) {
                Intrinsics.checkNotNullParameter(fm, "fm");
                Intrinsics.checkNotNullParameter(f, "f");
                Iterator<FragmentManager.FragmentLifecycleCallbacks> it = c334010CwO2.LIZ.iterator();
                while (it.hasNext()) {
                    it.next().onFragmentDetached(fm, f);
                }
            }

            @Override // androidx.fragment.app.FragmentManager.FragmentLifecycleCallbacks
            public final void onFragmentPaused(FragmentManager fm, Fragment f) {
                Intrinsics.checkNotNullParameter(fm, "fm");
                Intrinsics.checkNotNullParameter(f, "f");
                Iterator<FragmentManager.FragmentLifecycleCallbacks> it = c334010CwO2.LIZ.iterator();
                while (it.hasNext()) {
                    it.next().onFragmentPaused(fm, f);
                }
            }

            @Override // androidx.fragment.app.FragmentManager.FragmentLifecycleCallbacks
            public final void onFragmentResumed(FragmentManager fm, Fragment f) {
                Intrinsics.checkNotNullParameter(fm, "fm");
                Intrinsics.checkNotNullParameter(f, "f");
                Iterator<FragmentManager.FragmentLifecycleCallbacks> it = c334010CwO2.LIZ.iterator();
                while (it.hasNext()) {
                    it.next().onFragmentResumed(fm, f);
                }
            }

            @Override // androidx.fragment.app.FragmentManager.FragmentLifecycleCallbacks
            public final void onFragmentStarted(FragmentManager fm, Fragment f) {
                Intrinsics.checkNotNullParameter(fm, "fm");
                Intrinsics.checkNotNullParameter(f, "f");
                Iterator<FragmentManager.FragmentLifecycleCallbacks> it = c334010CwO2.LIZ.iterator();
                while (it.hasNext()) {
                    it.next().onFragmentStarted(fm, f);
                }
            }

            @Override // androidx.fragment.app.FragmentManager.FragmentLifecycleCallbacks
            public final void onFragmentStopped(FragmentManager fm, Fragment f) {
                Intrinsics.checkNotNullParameter(fm, "fm");
                Intrinsics.checkNotNullParameter(f, "f");
                Iterator<FragmentManager.FragmentLifecycleCallbacks> it = c334010CwO2.LIZ.iterator();
                while (it.hasNext()) {
                    it.next().onFragmentStopped(fm, f);
                }
            }

            @Override // androidx.fragment.app.FragmentManager.FragmentLifecycleCallbacks
            public final void onFragmentViewDestroyed(FragmentManager fm, Fragment f) {
                Intrinsics.checkNotNullParameter(fm, "fm");
                Intrinsics.checkNotNullParameter(f, "f");
                Iterator<FragmentManager.FragmentLifecycleCallbacks> it = c334010CwO2.LIZ.iterator();
                while (it.hasNext()) {
                    it.next().onFragmentViewDestroyed(fm, f);
                }
            }

            @Override // androidx.fragment.app.FragmentManager.FragmentLifecycleCallbacks
            public final void onFragmentActivityCreated(FragmentManager fm, Fragment f, Bundle bundle) {
                Intrinsics.checkNotNullParameter(fm, "fm");
                Intrinsics.checkNotNullParameter(f, "f");
                Iterator<FragmentManager.FragmentLifecycleCallbacks> it = c334010CwO2.LIZ.iterator();
                while (it.hasNext()) {
                    it.next().onFragmentActivityCreated(fm, f, bundle);
                }
            }

            @Override // androidx.fragment.app.FragmentManager.FragmentLifecycleCallbacks
            public final void onFragmentAttached(FragmentManager fm, Fragment f, Context context) {
                Intrinsics.checkNotNullParameter(fm, "fm");
                Intrinsics.checkNotNullParameter(f, "f");
                Intrinsics.checkNotNullParameter(context, "context");
                Iterator<FragmentManager.FragmentLifecycleCallbacks> it = c334010CwO2.LIZ.iterator();
                while (it.hasNext()) {
                    it.next().onFragmentAttached(fm, f, context);
                }
            }

            @Override // androidx.fragment.app.FragmentManager.FragmentLifecycleCallbacks
            public final void onFragmentCreated(FragmentManager fm, Fragment f, Bundle bundle) {
                Intrinsics.checkNotNullParameter(fm, "fm");
                Intrinsics.checkNotNullParameter(f, "f");
                Iterator<FragmentManager.FragmentLifecycleCallbacks> it = c334010CwO2.LIZ.iterator();
                while (it.hasNext()) {
                    it.next().onFragmentCreated(fm, f, bundle);
                }
            }

            @Override // androidx.fragment.app.FragmentManager.FragmentLifecycleCallbacks
            public final void onFragmentPreAttached(FragmentManager fm, Fragment f, Context context) {
                Intrinsics.checkNotNullParameter(fm, "fm");
                Intrinsics.checkNotNullParameter(f, "f");
                Intrinsics.checkNotNullParameter(context, "context");
                Iterator<FragmentManager.FragmentLifecycleCallbacks> it = c334010CwO2.LIZ.iterator();
                while (it.hasNext()) {
                    it.next().onFragmentPreAttached(fm, f, context);
                }
            }

            @Override // androidx.fragment.app.FragmentManager.FragmentLifecycleCallbacks
            public final void onFragmentPreCreated(FragmentManager fm, Fragment f, Bundle bundle) {
                Intrinsics.checkNotNullParameter(fm, "fm");
                Intrinsics.checkNotNullParameter(f, "f");
                Iterator<FragmentManager.FragmentLifecycleCallbacks> it = c334010CwO2.LIZ.iterator();
                while (it.hasNext()) {
                    it.next().onFragmentPreCreated(fm, f, bundle);
                }
            }

            @Override // androidx.fragment.app.FragmentManager.FragmentLifecycleCallbacks
            public final void onFragmentSaveInstanceState(FragmentManager fm, Fragment f, Bundle outState) {
                Intrinsics.checkNotNullParameter(fm, "fm");
                Intrinsics.checkNotNullParameter(f, "f");
                Intrinsics.checkNotNullParameter(outState, "outState");
                Iterator<FragmentManager.FragmentLifecycleCallbacks> it = c334010CwO2.LIZ.iterator();
                while (it.hasNext()) {
                    it.next().onFragmentSaveInstanceState(fm, f, outState);
                }
            }

            @Override // androidx.fragment.app.FragmentManager.FragmentLifecycleCallbacks
            public final void onFragmentViewCreated(FragmentManager fm, Fragment f, View v, Bundle bundle) {
                Intrinsics.checkNotNullParameter(fm, "fm");
                Intrinsics.checkNotNullParameter(f, "f");
                Intrinsics.checkNotNullParameter(v, "v");
                Iterator<FragmentManager.FragmentLifecycleCallbacks> it = c334010CwO2.LIZ.iterator();
                while (it.hasNext()) {
                    it.next().onFragmentViewCreated(fm, f, v, bundle);
                }
            }
        };
        if (container instanceof FragmentActivity) {
            ((FragmentActivity) container).getSupportFragmentManager().registerFragmentLifecycleCallbacks(r2, false);
        } else if (container instanceof Fragment) {
            Fragment fragment2 = (Fragment) container;
            if (fragment2.isAdded()) {
                FragmentManager fragmentManager = fragment2.getFragmentManager();
                if (fragmentManager != 0) {
                    fragmentManager.registerFragmentLifecycleCallbacks(r2, false);
                }
                fragment2.getChildFragmentManager().registerFragmentLifecycleCallbacks(r2, false);
            }
        }
        c334010CwO2.LIZIZ = r2;
        C0D0X.LIZJ("request", "start", null, false, null);
    }

    @Override // X.InterfaceC327280ClX
    public final void toggleStatusFont(boolean z) {
        this.h.toggleStatusFont(z);
    }

    @Override // X.InterfaceC333960CwJ
    public final void onSaveInstanceState(Bundle outState) {
        Intrinsics.checkNotNullParameter(outState, "outState");
        LJIIIIZZ().Ql1(outState);
    }

    @Override // X.InterfaceC333960CwJ
    public final void onConfigurationChanged(Configuration newConfig) {
        Intrinsics.checkNotNullParameter(newConfig, "newConfig");
        InterfaceC328330CnE interfaceC328330CnELJ = this.r.LJ();
        if (interfaceC328330CnELJ != null) {
            interfaceC328330CnELJ.LJIJJ(C357840Dtj.LIZIZ(Integer.valueOf(newConfig.screenWidthDp)), C357840Dtj.LIZIZ(Integer.valueOf(newConfig.screenHeightDp)));
        }
    }

    public final void LJIIIZ(boolean z) {
        C325330CiO c325330CiO;
        if (z) {
            if (this.n != null) {
                return;
            }
        } else if (this.f7044m != null) {
            return;
        }
        AbstractC331090Crg abstractC331090Crg = null;
        C325890CjI c325890CjI = null;
        if (z) {
            BottomButtonComponent bottomButtonComponent = this.f7044m;
            if (bottomButtonComponent != null) {
                bottomButtonComponent.a.b2 = null;
                EventBusWrapper.unregister(bottomButtonComponent);
                C325330CiO c325330CiO2 = bottomButtonComponent.c;
                if (c325330CiO2 != null) {
                    c325330CiO2.LIZJ();
                }
            }
            this.f7044m = null;
            AnchorV4VM anchorV4VMLJIIIIZZ = LJIIIIZZ();
            C331740Csj c331740Csj = this.k;
            if (c331740Csj != null) {
                View view = c331740Csj.LIZIZ;
                if (view == null) {
                    view = c331740Csj.LIZ.LIZ;
                }
                c325890CjI = (C325890CjI) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.arv);
            }
            this.n = new C325920CjL(anchorV4VMLJIIIIZZ, c325890CjI, this.q.LJII);
            return;
        }
        C325920CjL c325920CjL = this.n;
        if (c325920CjL != null) {
            c325920CjL.LJII();
        }
        this.n = null;
        AnchorV4VM anchorV4VMLJIIIIZZ2 = LJIIIIZZ();
        FragmentManager fragmentManagerLJIIIIZZ = this.h.LJIIIIZZ(false);
        C331740Csj c331740Csj2 = this.k;
        if (c331740Csj2 != null) {
            View view2 = c331740Csj2.LIZIZ;
            if (view2 == null) {
                view2 = c331740Csj2.LIZ.LIZ;
            }
            c325330CiO = (C325330CiO) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.aro);
        } else {
            c325330CiO = null;
        }
        C331740Csj c331740Csj3 = this.k;
        if (c331740Csj3 != null) {
            abstractC331090Crg = c331740Csj3.LJII;
        }
        this.f7044m = new BottomButtonComponent(anchorV4VMLJIIIIZZ2, fragmentManagerLJIIIIZZ, c325330CiO, abstractC331090Crg, this.q.LJII);
    }

    public final void LJIIJJI(String str) {
        String skuId;
        Long productMinPrice;
        Long discountMinPrice;
        Long regularPrice;
        Long subsidyPrice;
        Long subsidyMarketPrice;
        String productBuyStatus;
        String str2;
        String str3;
        String frameCovImage;
        String sourcePage;
        String str4;
        V4NativeParams nativeParams;
        V4NativeParams nativeParams2;
        V4NativeParams nativeParams3;
        Pair[] pairArr = new Pair[12];
        pairArr[0] = TuplesKt.to("log_id", LJIIIIZZ().vl1().LIZIZ);
        CommonMeta commonMetaBl1 = LJIIIIZZ().bl1();
        String topLabelText = null;
        if (commonMetaBl1 != null) {
            skuId = commonMetaBl1.getSkuId();
        } else {
            skuId = null;
        }
        pairArr[1] = TuplesKt.to("sku_id", skuId);
        CommonMeta commonMetaBl12 = LJIIIIZZ().bl1();
        if (commonMetaBl12 != null) {
            productMinPrice = commonMetaBl12.getProductMinPrice();
        } else {
            productMinPrice = null;
        }
        pairArr[2] = TuplesKt.to("effective_min_price", productMinPrice);
        CommonMeta commonMetaBl13 = LJIIIIZZ().bl1();
        if (commonMetaBl13 != null) {
            discountMinPrice = commonMetaBl13.getDiscountMinPrice();
        } else {
            discountMinPrice = null;
        }
        pairArr[3] = TuplesKt.to("discount_min_price", discountMinPrice);
        CommonMeta commonMetaBl14 = LJIIIIZZ().bl1();
        if (commonMetaBl14 != null) {
            regularPrice = commonMetaBl14.getRegularPrice();
        } else {
            regularPrice = null;
        }
        pairArr[4] = TuplesKt.to("regular_price", regularPrice);
        CommonMeta commonMetaBl15 = LJIIIIZZ().bl1();
        if (commonMetaBl15 != null) {
            subsidyPrice = commonMetaBl15.getSubsidyPrice();
        } else {
            subsidyPrice = null;
        }
        pairArr[5] = TuplesKt.to("subsidy_price", subsidyPrice);
        CommonMeta commonMetaBl16 = LJIIIIZZ().bl1();
        if (commonMetaBl16 != null) {
            subsidyMarketPrice = commonMetaBl16.getSubsidyMarketPrice();
        } else {
            subsidyMarketPrice = null;
        }
        pairArr[6] = TuplesKt.to("subsidy_market_price", subsidyMarketPrice);
        CommonMeta commonMetaBl17 = LJIIIIZZ().bl1();
        if (commonMetaBl17 != null) {
            productBuyStatus = commonMetaBl17.getProductBuyStatus();
        } else {
            productBuyStatus = null;
        }
        pairArr[7] = TuplesKt.to("product_buy_status", productBuyStatus);
        if (LJIIIIZZ().pl1().LJIILLIIL) {
            str2 = "3_4";
        } else {
            str2 = "1_1";
        }
        pairArr[8] = TuplesKt.to("main_pic_size", str2);
        if (!((IECHostService) ECServiceManager.INSTANCE.getService(IECHostService.class)).getIECHostUserService().isLogin()) {
            str3 = "0";
        } else {
            str3 = ProfileManager.VERSION;
        }
        pairArr[9] = TuplesKt.to("is_auth", str3);
        AnchorV4Param anchorV4Param = this.f;
        if (anchorV4Param != null && (nativeParams3 = anchorV4Param.getNativeParams()) != null) {
            frameCovImage = nativeParams3.getFrameCovImage();
        } else {
            frameCovImage = null;
        }
        pairArr[10] = TuplesKt.to("has_frame_image", Boolean.valueOf(C337620D5h.LIZJ(frameCovImage)));
        CommonMeta commonMetaBl18 = LJIIIIZZ().bl1();
        if (commonMetaBl18 != null) {
            sourcePage = commonMetaBl18.getSourcePage();
        } else {
            sourcePage = null;
        }
        pairArr[11] = TuplesKt.to("frame_image_identifier", sourcePage);
        Map<? extends String, ? extends Object> mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(pairArr);
        C326810Ckm c326810Ckm = C326810Ckm.LIZ;
        AnchorV4VM anchorV4VMLJIIIIZZ = LJIIIIZZ();
        c326810Ckm.getClass();
        AnchorV4TrackerImpl anchorV4TrackerImplLIZIZ = C326810Ckm.LIZIZ(anchorV4VMLJIIIIZZ);
        if (anchorV4TrackerImplLIZIZ != null) {
            Pair[] pairArr2 = new Pair[3];
            pairArr2[0] = TuplesKt.to("schema", LJIIIIZZ().ol1());
            pairArr2[1] = TuplesKt.to("btm", "a1.b8094.c0.d0");
            AnchorV4Param anchorV4Param2 = LJIIIIZZ().e;
            if (anchorV4Param2 != null && (nativeParams2 = anchorV4Param2.getNativeParams()) != null) {
                topLabelText = nativeParams2.getTopLabelText();
            }
            pairArr2[2] = TuplesKt.to("friends_ecom_tag", topLabelText);
            Map<String, ? extends Object> mapMutableMapOf2 = MapsKt__MapsKt.mutableMapOf(pairArr2);
            mapMutableMapOf2.putAll(mapMutableMapOf);
            anchorV4TrackerImplLIZIZ.LIZLLL = mapMutableMapOf2;
            anchorV4TrackerImplLIZIZ.LIZ("enter_product_detail", true, "", false, this.h.LIZJ());
        }
        C338520D8t c338520D8t = C338520D8t.LIZ;
        Pair[] pairArr3 = new Pair[2];
        CommonMeta commonMetaBl19 = LJIIIIZZ().bl1();
        if (commonMetaBl19 != null && commonMetaBl19.getFromLive()) {
            str4 = "live";
        } else {
            AnchorV4Param anchorV4Param3 = LJIIIIZZ().e;
            if (anchorV4Param3 != null && (nativeParams = anchorV4Param3.getNativeParams()) != null && nativeParams.getFullMode()) {
                str4 = "full";
            } else {
                str4 = UGCMonitor.TYPE_VIDEO;
            }
        }
        pairArr3[0] = TuplesKt.to("pdp_type", str4);
        pairArr3[1] = TuplesKt.to("status", "0");
        Map mapMutableMapOf3 = MapsKt__MapsKt.mutableMapOf(pairArr3);
        mapMutableMapOf3.putAll(mapMutableMapOf);
        LinkedTreeMap<String, Object> linkedTreeMapIm1 = LJIIIIZZ().im1();
        if (linkedTreeMapIm1 != null) {
            mapMutableMapOf3.putAll(linkedTreeMapIm1);
        }
        c338520D8t.getClass();
        C338520D8t.LIZJ(mapMutableMapOf3);
        C333980CwL.LIZ = true;
        C0D0X.LIZJ("render", "success", null, false, null);
    }

    @Override // X.InterfaceC327280ClX
    public final void closeAnchorV4(boolean z, boolean z2) {
        if (z) {
            LJIIIIZZ().el1();
        }
        if (LJIIJ() && ((IECHostService) ECServiceManager.INSTANCE.getService(IECHostService.class)).getHandleBackToOtherAppIfNeed(this.b)) {
            return;
        }
        if (z2 && LJIIIIZZ().El1(new ALambdaS891S0100000_7(this, NitaOptAB.OPEN_ALL), new ALambdaS891S0100000_7(this, 128))) {
            return;
        }
        LJIILIIL();
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <VM1 extends JediViewModel<S1>, S1 extends State, R> R withState(VM1 vm1, Function1<? super S1, ? extends R> function1) {
        return (R) JediView.DefaultImpls.withState(this, vm1, function1);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <M1 extends Middleware<S1, PROP1>, PROP1 extends State, S1 extends State, R> R withSubstate(Middleware<S1, PROP1> middleware, Function1<? super PROP1, ? extends R> function1) {
        return (R) JediView.DefaultImpls.withSubstate(this, middleware, function1);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <S extends State> Disposable subscribe(JediViewModel<S> jediViewModel, SubscriptionConfig<S> subscriptionConfig, Function2<? super IdentitySubscriber, ? super S, Unit> function2) {
        return JediView.DefaultImpls.subscribe(this, jediViewModel, subscriptionConfig, function2);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <VM1 extends JediViewModel<S1>, S1 extends State, VM2 extends JediViewModel<S2>, S2 extends State, R> R withState(VM1 vm1, VM2 vm2, Function2<? super S1, ? super S2, ? extends R> function2) {
        return (R) JediView.DefaultImpls.withState(this, vm1, vm2, function2);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <M1 extends Middleware<S1, PROP1>, PROP1 extends State, S1 extends State, M2 extends Middleware<S2, PROP2>, PROP2 extends State, S2 extends State, R> R withSubstate(Middleware<S1, PROP1> middleware, Middleware<S2, PROP2> middleware2, Function2<? super PROP1, ? super PROP2, ? extends R> function2) {
        return (R) JediView.DefaultImpls.withSubstate(this, middleware, middleware2, function2);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <S extends State, A> Disposable selectSubscribe(JediViewModel<S> jediViewModel, KProperty1<S, ? extends A> kProperty1, SubscriptionConfig<Tuple1<A>> subscriptionConfig, Function2<? super IdentitySubscriber, ? super A, Unit> function2) {
        return JediView.DefaultImpls.selectSubscribe(this, jediViewModel, kProperty1, subscriptionConfig, function2);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <VM1 extends JediViewModel<S1>, S1 extends State, VM2 extends JediViewModel<S2>, S2 extends State, VM3 extends JediViewModel<S3>, S3 extends State, R> R withState(VM1 vm1, VM2 vm2, VM3 vm3, Function3<? super S1, ? super S2, ? super S3, ? extends R> function3) {
        return (R) JediView.DefaultImpls.withState(this, vm1, vm2, vm3, function3);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <M1 extends Middleware<S1, PROP1>, PROP1 extends State, S1 extends State, M2 extends Middleware<S2, PROP2>, PROP2 extends State, S2 extends State, M3 extends Middleware<S3, PROP3>, PROP3 extends State, S3 extends State, R> R withSubstate(Middleware<S1, PROP1> middleware, Middleware<S2, PROP2> middleware2, Middleware<S3, PROP3> middleware3, Function3<? super PROP1, ? super PROP2, ? super PROP3, ? extends R> function3) {
        return (R) JediView.DefaultImpls.withSubstate(this, middleware, middleware2, middleware3, function3);
    }

    @Override // X.C0CXE
    public final void openComment(StatTagItem tagItem, int i, Integer num, Map<String, ? extends Object> map) {
        Intrinsics.checkNotNullParameter(tagItem, "tagItem");
        InterfaceC333760Cvz interfaceC333760CvzLIZ = this.r.LIZ();
        if (interfaceC333760CvzLIZ != null) {
            interfaceC333760CvzLIZ.openComment(tagItem, i, num, map);
        }
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <S extends State, A, B> Disposable selectSubscribe(JediViewModel<S> jediViewModel, KProperty1<S, ? extends A> kProperty1, KProperty1<S, ? extends B> kProperty12, SubscriptionConfig<Tuple2<A, B>> subscriptionConfig, Function3<? super IdentitySubscriber, ? super A, ? super B, Unit> function3) {
        return JediView.DefaultImpls.selectSubscribe(this, jediViewModel, kProperty1, kProperty12, subscriptionConfig, function3);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <VM1 extends JediViewModel<S1>, S1 extends State, VM2 extends JediViewModel<S2>, S2 extends State, VM3 extends JediViewModel<S3>, S3 extends State, VM4 extends JediViewModel<S4>, S4 extends State, R> R withState(VM1 vm1, VM2 vm2, VM3 vm3, VM4 vm4, Function4<? super S1, ? super S2, ? super S3, ? super S4, ? extends R> function4) {
        return (R) JediView.DefaultImpls.withState(this, vm1, vm2, vm3, vm4, function4);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <M1 extends Middleware<S1, PROP1>, PROP1 extends State, S1 extends State, M2 extends Middleware<S2, PROP2>, PROP2 extends State, S2 extends State, M3 extends Middleware<S3, PROP3>, PROP3 extends State, S3 extends State, M4 extends Middleware<S4, PROP4>, PROP4 extends State, S4 extends State, R> R withSubstate(Middleware<S1, PROP1> middleware, Middleware<S2, PROP2> middleware2, Middleware<S3, PROP3> middleware3, Middleware<S4, PROP4> middleware4, Function4<? super PROP1, ? super PROP2, ? super PROP3, ? super PROP4, ? extends R> function4) {
        return (R) JediView.DefaultImpls.withSubstate(this, middleware, middleware2, middleware3, middleware4, function4);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <S extends State, T> Disposable asyncSubscribe(JediViewModel<S> jediViewModel, KProperty1<S, ? extends Async<? extends T>> kProperty1, SubscriptionConfig<Tuple1<Async<T>>> subscriptionConfig, Function2<? super IdentitySubscriber, ? super Throwable, Unit> function2, Function1<? super IdentitySubscriber, Unit> function1, Function2<? super IdentitySubscriber, ? super T, Unit> function22) {
        return JediView.DefaultImpls.asyncSubscribe(this, jediViewModel, kProperty1, subscriptionConfig, function2, function1, function22);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <S extends State, A, B, C> Disposable selectSubscribe(JediViewModel<S> jediViewModel, KProperty1<S, ? extends A> kProperty1, KProperty1<S, ? extends B> kProperty12, KProperty1<S, ? extends C> kProperty13, SubscriptionConfig<Tuple3<A, B, C>> subscriptionConfig, Function4<? super IdentitySubscriber, ? super A, ? super B, ? super C, Unit> function4) {
        return JediView.DefaultImpls.selectSubscribe(this, jediViewModel, kProperty1, kProperty12, kProperty13, subscriptionConfig, function4);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <VM1 extends JediViewModel<S1>, S1 extends State, VM2 extends JediViewModel<S2>, S2 extends State, VM3 extends JediViewModel<S3>, S3 extends State, VM4 extends JediViewModel<S4>, S4 extends State, VM5 extends JediViewModel<S5>, S5 extends State, R> R withState(VM1 vm1, VM2 vm2, VM3 vm3, VM4 vm4, VM5 vm5, Function5<? super S1, ? super S2, ? super S3, ? super S4, ? super S5, ? extends R> function5) {
        return (R) JediView.DefaultImpls.withState(this, vm1, vm2, vm3, vm4, vm5, function5);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <M1 extends Middleware<S1, PROP1>, PROP1 extends State, S1 extends State, M2 extends Middleware<S2, PROP2>, PROP2 extends State, S2 extends State, M3 extends Middleware<S3, PROP3>, PROP3 extends State, S3 extends State, M4 extends Middleware<S4, PROP4>, PROP4 extends State, S4 extends State, M5 extends Middleware<S5, PROP5>, PROP5 extends State, S5 extends State, R> R withSubstate(Middleware<S1, PROP1> middleware, Middleware<S2, PROP2> middleware2, Middleware<S3, PROP3> middleware3, Middleware<S4, PROP4> middleware4, Middleware<S5, PROP5> middleware5, Function5<? super PROP1, ? super PROP2, ? super PROP3, ? super PROP4, ? super PROP5, ? extends R> function5) {
        return (R) JediView.DefaultImpls.withSubstate(this, middleware, middleware2, middleware3, middleware4, middleware5, function5);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <S extends State, A, B, C, D> Disposable selectSubscribe(JediViewModel<S> jediViewModel, KProperty1<S, ? extends A> kProperty1, KProperty1<S, ? extends B> kProperty12, KProperty1<S, ? extends C> kProperty13, KProperty1<S, ? extends D> kProperty14, SubscriptionConfig<Tuple4<A, B, C, D>> subscriptionConfig, Function5<? super IdentitySubscriber, ? super A, ? super B, ? super C, ? super D, Unit> function5) {
        return JediView.DefaultImpls.selectSubscribe(this, jediViewModel, kProperty1, kProperty12, kProperty13, kProperty14, subscriptionConfig, function5);
    }

    public BaseProductDetailPage(FragmentActivity context, C0B0T lifecycleOwner, ViewModelStore viewModelStore, String viewModelKey, AnchorV4Param anchorV4Param, Bundle bundle, InterfaceC333710Cvu containerAbility) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(viewModelStore, "viewModelStore");
        Intrinsics.checkNotNullParameter(viewModelKey, "viewModelKey");
        Intrinsics.checkNotNullParameter(containerAbility, "containerAbility");
        this.a = new DisposableScope();
        this.b = context;
        this.c = lifecycleOwner;
        this.d = viewModelStore;
        this.e = viewModelKey;
        this.f = anchorV4Param;
        this.g = bundle;
        this.h = containerAbility;
        this.i = new lifecycleAwareLazy(this, new ALambdaS47S0500000_7(viewModelStore, (ViewModelProvider.Factory) null, Reflection.getOrCreateKotlinClass(AnchorV4VM.class), AFLambdaS420S0000000_7.get$arr$(6), this, 1));
        this.j = LazyKt__LazyJVMKt.lazy(new ALambdaS838S0100000_7(this, 332));
        this.l = true;
        C334010CwO c334010CwO = new C334010CwO();
        this.p = c334010CwO;
        PdContext pdContext = new PdContext(context, lifecycleOwner, LJIIIIZZ(), anchorV4Param, containerAbility.LJIIIIZZ(true), new C333660Cvp(lifecycleOwner), containerAbility.LIZJ(), new C328640Cnj(this, containerAbility), new C334710CxW(c334010CwO));
        this.q = pdContext;
        this.r = new C331730Csi(pdContext);
        lifecycleOwner.b.addObserver(this);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <S extends State, A, B, C, D, E> Disposable selectSubscribe(JediViewModel<S> jediViewModel, KProperty1<S, ? extends A> kProperty1, KProperty1<S, ? extends B> kProperty12, KProperty1<S, ? extends C> kProperty13, KProperty1<S, ? extends D> kProperty14, KProperty1<S, ? extends E> kProperty15, SubscriptionConfig<Tuple5<A, B, C, D, E>> subscriptionConfig, Function6<? super IdentitySubscriber, ? super A, ? super B, ? super C, ? super D, ? super E, Unit> function6) {
        return JediView.DefaultImpls.selectSubscribe(this, jediViewModel, kProperty1, kProperty12, kProperty13, kProperty14, kProperty15, subscriptionConfig, function6);
    }
}
