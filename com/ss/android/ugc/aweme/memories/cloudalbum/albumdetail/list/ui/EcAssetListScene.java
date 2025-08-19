package com.ss.android.ugc.aweme.memories.cloudalbum.albumdetail.list.ui;

import X.C0GR4;
import X.C0R1K;
import X.C0XNL;
import X.C1388370m7k;
import X.C1DRD;
import X.C426190Ggg;
import X.C501180JeL;
import X.C527750Kg6;
import X.C528790Khm;
import X.C528800Khn;
import X.C528860Kht;
import X.C674560QRf;
import X.C680150QfK;
import X.C680170QfM;
import X.C693630R2o;
import X.C853520XTn;
import X.InterfaceC1367050lZM;
import X.InterfaceC428000Gjb;
import X.InterfaceC524410Kai;
import X.InterfaceC527700Kg1;
import X.InterfaceC527800KgB;
import X.InterfaceC528840Khr;
import X.InterfaceC528870Khu;
import X.InterfaceC539350Kyo;
import X.InterfaceC680210QfQ;
import X.RunnableC540150L0g;
import Y.ACListenerS40S0100000_2;
import Y.ACListenerS49S0100000_12;
import Y.ACListenerS531S0100000_2;
import Y.ACListenerS54S0100000_17;
import Y.AObjectS283S0100000_12;
import Y.ASListenerS5S0100000_12;
import android.animation.ValueAnimator;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.SimpleItemAnimator;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.NetworkUtils;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.jedi.arch.Async;
import com.bytedance.jedi.arch.BaseJediView;
import com.bytedance.jedi.arch.IReceiver;
import com.bytedance.jedi.arch.ISubscriber;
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
import com.ss.android.socialbase.downloader.common.AppStatusManager;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.NetworkStateManager;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.memories.cloudalbum.albumdetail.api.EcTaskStatus;
import com.ss.android.ugc.aweme.memories.cloudalbum.albumdetail.list.adapter.SelectStatus;
import com.ss.android.ugc.aweme.memories.cloudalbum.albumdetail.list.api.EcAssetListApi$LoadStatus;
import com.ss.android.ugc.aweme.memories.cloudalbum.albumdetail.list.api.EcAssetListApi$PageStatus;
import com.ss.android.ugc.aweme.memories.cloudalbum.albumdetail.list.logic.EcAssetListViewModel;
import com.ss.android.ugc.aweme.memories.cloudalbum.albumdetail.list.logic.MediaListState;
import com.ss.android.ugc.aweme.memories.cloudalbum.albumdetail.list.ui.EcAssetListScene;
import com.ss.android.ugc.aweme.memories.cloudalbum.albumdetail.list.ui.adapter.EcAssetListSceneAdapter;
import com.ss.android.ugc.aweme.memories.cloudalbum.utils.EcMob;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.services.social.memories.cloudalbum.AlbumFlag;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleDialogFactory;
import com.ss.android.ugc.aweme.widgetcompat.WrapGridLayoutManager;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import io.reactivex.disposables.Disposable;
import java.util.Collection;
import java.util.concurrent.CancellationException;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.functions.Function6;
import kotlin.jvm.internal.AFLambdaS309S0000000_12;
import kotlin.jvm.internal.ALambdaS303S0300000_29;
import kotlin.jvm.internal.ALambdaS843S0100000_12;
import kotlin.jvm.internal.ALambdaS860S0100000_29;
import kotlin.jvm.internal.ALambdaS949S0100000_12;
import kotlin.jvm.internal.ALambdaS954S0100000_17;
import kotlin.jvm.internal.ALambdaS966S0100000_29;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import kotlin.reflect.KProperty;
import kotlin.reflect.KProperty1;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CompletableJob;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;

/* loaded from: classes24.dex */
public final class EcAssetListScene extends Scene implements CoroutineScope, BaseJediView, InterfaceC680210QfQ, C0GR4, InterfaceC1367050lZM {
    public static final /* synthetic */ KProperty<Object>[] u1;
    public final Lazy A;
    public final Lazy B;
    public final Lazy C;
    public final Lazy D;
    public final Lazy E;
    public final Lazy F;
    public final Lazy G;
    public final Lazy H;
    public boolean H0;
    public final Lazy I;

    /* renamed from: J, reason: collision with root package name */
    public final Lazy f11201J;
    public final Lazy K;
    public final Lazy L;
    public EcAssetListApi$PageStatus L0;
    public final Lazy M;
    public final Lazy N;

    /* renamed from: O, reason: collision with root package name */
    public boolean f11202O;
    public EcAssetListScene$initNetworkListener$3 P;
    public int P0;
    public InterfaceC428000Gjb Q;
    public boolean R;
    public boolean S;
    public boolean T;
    public boolean U;
    public long V;
    public ValueAnimator V0;
    public int W;

    /* renamed from: X, reason: collision with root package name */
    public int f11203X;

    /* renamed from: Y, reason: collision with root package name */
    public long f11204Y;
    public boolean Z;
    public final ObjectContainer a;
    public final CompletableJob b;
    public boolean b1;
    public final Lazy c;
    public final C680150QfK d;
    public final Lazy e;
    public final C680150QfK f;
    public final C680150QfK g;
    public final RunnableC540150L0g g1;
    public final C680150QfK h;
    public final C680150QfK i;
    public final C680150QfK j;
    public final C680150QfK k;
    public final int l;

    /* renamed from: m, reason: collision with root package name */
    public final int f11205m;
    public ConstraintLayout n;
    public final Lazy o;
    public final Lazy p;
    public final ASListenerS5S0100000_12 p1;
    public final Lazy q;
    public final Lazy r;
    public final Lazy s;

    /* renamed from: t, reason: collision with root package name */
    public final Lazy f11206t;
    public final Lazy u;
    public final Lazy v;
    public final Lazy w;
    public final Lazy x;
    public final Lazy y;
    public final Lazy z;

    @Override // X.C0GR4
    public final boolean onActivityResult(int i, int i2, Intent intent) {
        return false;
    }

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

    @Override // X.InterfaceC1367050lZM
    public final void loadMore() {
        LLJZIJLIL().loadMore();
    }

    public final EcAssetListSceneAdapter LLJJJ() {
        return (EcAssetListSceneAdapter) this.N.getValue();
    }

    public final C528790Khm LLJJJIL() {
        return (C528790Khm) this.e.getValue();
    }

    public final InterfaceC528870Khu LLJJL() {
        return (InterfaceC528870Khu) this.g.getValue(this, u1[2]);
    }

    public final InterfaceC527700Kg1 LLJLIL() {
        return (InterfaceC527700Kg1) this.i.getValue(this, u1[4]);
    }

    public final InterfaceC527800KgB LLJLLIL() {
        return (InterfaceC527800KgB) this.h.getValue(this, u1[3]);
    }

    public final DmtTextView LLJLLL() {
        return (DmtTextView) this.I.getValue();
    }

    public final InterfaceC539350Kyo LLJZIJLIL() {
        return (InterfaceC539350Kyo) this.f.getValue(this, u1[1]);
    }

    public final ConstraintLayout LLL() {
        return (ConstraintLayout) this.s.getValue();
    }

    public final RelativeLayout LLLFF() {
        return (RelativeLayout) this.r.getValue();
    }

    public final ConstraintLayout LLLII() {
        return (ConstraintLayout) this.o.getValue();
    }

    public final RecyclerView LLLIIIIL() {
        return (RecyclerView) this.D.getValue();
    }

    public final DmtTextView LLLIIL() {
        Object value = this.x.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (DmtTextView) value;
    }

    public final ConstraintLayout LLLIILIL() {
        return (ConstraintLayout) this.q.getValue();
    }

    public final ConstraintLayout LLLILZ() {
        return (ConstraintLayout) this.p.getValue();
    }

    public final LineProgressBarView LLLILZJ() {
        return (LineProgressBarView) this.A.getValue();
    }

    public final EcAssetListViewModel LLLILZLLLI() {
        return (EcAssetListViewModel) this.c.getValue();
    }

    @Override // com.bytedance.scene.Scene
    public final FragmentActivity getActivity() {
        return (FragmentActivity) this.d.getValue(this, u1[0]);
    }

    @Override // kotlinx.coroutines.CoroutineScope
    public final CoroutineContext getCoroutineContext() {
        return Dispatchers.getMain().plus(this.b);
    }

    @Override // com.bytedance.jedi.arch.ReceiverHolder
    public final IReceiver getReceiver() {
        JediView.DefaultImpls.getReceiver(this);
        return this;
    }

    @Override // com.bytedance.scene.Scene
    public final void onStart() {
        super.onStart();
        this.V = System.currentTimeMillis();
    }

    public final void LLJJIJIIJIL() {
        Object value = this.w.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        ((TextView) value).setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getActivity(), R.color.TextPrimary));
    }

    public final void LLJJIJIL() {
        if (LLJLLIL().currentStatus() == EcTaskStatus.IDLE) {
            LLLLIILL();
        } else {
            LLLLIILLL();
        }
    }

    public final void LLLLIILL() {
        this.L0 = EcAssetListApi$PageStatus.EXIT_ALL;
        LLLILZ().setVisibility(8);
        LLLIZZ();
    }

    public final void LLLJL() {
        if (this.R && this.L0 == EcAssetListApi$PageStatus.ENTER_MANAGE_STATUS) {
            if (this.S) {
                this.f11202O = true;
                LLJLLL().setVisibility(0);
                LLJLLL().setText(getString(R.string.__res_0x7f11150e));
            } else {
                this.f11202O = false;
                LLJLLL().setVisibility(0);
                LLJLLL().setText(getString(R.string.__res_0x7f11150f));
            }
        }
    }

    public final void LLLLIILLL() {
        this.L0 = EcAssetListApi$PageStatus.ENTER_UPLOAD_STATUS;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("uploadStatusEvent showUploadLayout ecAssetUploadApi.currentStatus() = ");
        sb.append(LLJLLIL().currentStatus());
        C501180JeL.LIZ(StringBuilderCache.release(sb));
        if (LLJLLIL().currentStatus() != EcTaskStatus.IDLE) {
            LLLILZ().setVisibility(0);
        }
        LLLIZZ();
    }

    public final boolean LLLLIL() {
        if (LLJLLIL().currentStatus() != EcTaskStatus.IDLE) {
            if (LLJLLIL().currentStatus() == EcTaskStatus.FAILED) {
                long j = LLJJJIL().LIZIZ;
                C528860Kht.LIZ(AlbumFlag.FROM_CAMERA);
                if (j != 70005) {
                    return false;
                }
            } else {
                return false;
            }
        }
        return true;
    }

    @Override // com.bytedance.scene.Scene
    public final void onDestroyView() {
        RecyclerView.RecycledViewPool recycledViewPool;
        super.onDestroyView();
        RecyclerView recyclerViewLLLIIIIL = LLLIIIIL();
        if (recyclerViewLLLIIIIL != null && (recycledViewPool = recyclerViewLLLIIIIL.getRecycledViewPool()) != null) {
            recycledViewPool.clear();
        }
        NetworkStateManager networkStateManager = NetworkStateManager.getInstance();
        EcAssetListScene$initNetworkListener$3 ecAssetListScene$initNetworkListener$3 = this.P;
        if (ecAssetListScene$initNetworkListener$3 == null) {
            return;
        }
        networkStateManager.unRegisterChangeListener(ecAssetListScene$initNetworkListener$3);
        Job.DefaultImpls.cancel$default((Job) this.b, (CancellationException) null, 1, (Object) null);
        ValueAnimator valueAnimator = this.V0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
    }

    @Override // com.bytedance.scene.Scene
    public final void onStop() {
        super.onStop();
        if (this.V > -1) {
            EcMob.LJIILIIL(System.currentTimeMillis() - this.V, String.valueOf(LLJJJIL().LIZIZ));
            this.V = -1L;
        }
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(EcAssetListScene.class, "activity", "getActivity()Landroidx/fragment/app/FragmentActivity;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(EcAssetListScene.class, "dataFetcherApi", "getDataFetcherApi()Lcom/ss/android/ugc/aweme/memories/cloudalbum/albumdetail/common/api/EcAssetsFetchApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(EcAssetListScene.class, "assetAlbumApi", "getAssetAlbumApi()Lcom/ss/android/ugc/aweme/memories/cloudalbum/albumdetail/common/api/EcAlbumApi;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(EcAssetListScene.class, "assetUploadApi", "getAssetUploadApi()Lcom/ss/android/ugc/aweme/memories/cloudalbum/albumdetail/common/api/EcAssetUploadApi;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(EcAssetListScene.class, "assetDownloadApi", "getAssetDownloadApi()Lcom/ss/android/ugc/aweme/memories/cloudalbum/albumdetail/api/EcAssetDownloadApi;", 0);
        Reflection.property1(propertyReference1Impl5);
        PropertyReference1Impl propertyReference1Impl6 = new PropertyReference1Impl(EcAssetListScene.class, "previewApi", "getPreviewApi()Lcom/ss/android/ugc/aweme/memories/cloudalbum/albumdetail/preview/api/EcAssetPreviewApi;", 0);
        Reflection.property1(propertyReference1Impl6);
        PropertyReference1Impl propertyReference1Impl7 = new PropertyReference1Impl(EcAssetListScene.class, "publishApi", "getPublishApi()Lcom/ss/android/ugc/aweme/memories/cloudalbum/albumdetail/common/api/EcPublishApi;", 0);
        Reflection.property1(propertyReference1Impl7);
        u1 = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5, propertyReference1Impl6, propertyReference1Impl7};
    }

    public final void LLLIZZ() {
        LLLII().setVisibility(8);
        this.f11202O = false;
        LLJLLL().setVisibility(8);
        LLJLLL().setText(getString(R.string.__res_0x7f11150f));
        if (LLJJJ().u) {
            EcAssetListSceneAdapter ecAssetListSceneAdapterLLJJJ = LLJJJ();
            Collection<C528800Khn> collection = ecAssetListSceneAdapterLLJJJ.f3277m;
            if (collection != null) {
                for (C528800Khn c528800Khn : collection) {
                    SelectStatus value = SelectStatus.NORMAL;
                    c528800Khn.getClass();
                    Intrinsics.checkNotNullParameter(value, "value");
                    c528800Khn.LJII = value;
                    c528800Khn.LIZJ = false;
                }
            }
            ecAssetListSceneAdapterLLJJJ.u = false;
            ecAssetListSceneAdapterLLJJJ.notifyDataSetChanged();
        }
        LLLILZLLLI().dl1(0);
        ((View) this.F.getValue()).setVisibility(0);
        ((View) this.H.getValue()).setVisibility(8);
    }

    public final void LLLL() {
        this.L0 = EcAssetListApi$PageStatus.ENTER_MANAGE_STATUS;
        EcMob.LJII();
        ((View) this.F.getValue()).setVisibility(8);
        ((View) this.H.getValue()).setVisibility(0);
        LLLII().setVisibility(0);
        LLLILZ().setVisibility(8);
        this.S = false;
        if (this.R) {
            LLLJL();
        } else {
            this.f11202O = false;
            LLJLLL().setVisibility(8);
            LLJLLL().setText(getString(R.string.__res_0x7f11150f));
        }
        EcAssetListSceneAdapter ecAssetListSceneAdapterLLJJJ = LLJJJ();
        Collection<C528800Khn> collection = ecAssetListSceneAdapterLLJJJ.f3277m;
        if (collection != null) {
            for (C528800Khn c528800Khn : collection) {
                SelectStatus value = SelectStatus.SELECT;
                c528800Khn.getClass();
                Intrinsics.checkNotNullParameter(value, "value");
                c528800Khn.LJII = value;
                if (value == SelectStatus.NORMAL) {
                    c528800Khn.LIZJ = false;
                }
            }
        }
        ecAssetListSceneAdapterLLJJJ.u = true;
        ecAssetListSceneAdapterLLJJJ.notifyDataSetChanged();
        Object value2 = this.w.getValue();
        Intrinsics.checkNotNullExpressionValue(value2, "getValue(...)");
        ((TextView) value2).setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getActivity(), R.color.__res_0x7f060187));
        Object value3 = this.v.getValue();
        Intrinsics.checkNotNullExpressionValue(value3, "getValue(...)");
        ((TextView) value3).setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getActivity(), R.color.__res_0x7f060187));
        LLLIIL().setAlpha(0.5f);
    }

    public final void LLLJIL(EcAssetListApi$LoadStatus ecAssetListApi$LoadStatus) {
        EcAssetListApi$LoadStatus ecAssetListApi$LoadStatus2 = EcAssetListApi$LoadStatus.LOADING;
        if (ecAssetListApi$LoadStatus != ecAssetListApi$LoadStatus2 && ecAssetListApi$LoadStatus != EcAssetListApi$LoadStatus.EMPTY && ecAssetListApi$LoadStatus != EcAssetListApi$LoadStatus.FAILED) {
            ((View) this.G.getValue()).setVisibility(0);
        } else {
            ((View) this.G.getValue()).setVisibility(8);
        }
        if (ecAssetListApi$LoadStatus != EcAssetListApi$LoadStatus.FAILED && ecAssetListApi$LoadStatus != ecAssetListApi$LoadStatus2) {
            ((View) this.K.getValue()).setVisibility(0);
        } else {
            ((View) this.K.getValue()).setVisibility(8);
        }
    }

    /* JADX WARN: Type inference failed for: r0v85, types: [X.0L0g] */
    public EcAssetListScene(ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.b = SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null);
        KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(EcAssetListViewModel.class);
        this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS303S0300000_29(this, orCreateKotlinClass, orCreateKotlinClass, 10));
        this.d = C680170QfM.LIZ(diContainer, FragmentActivity.class);
        this.e = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 465));
        this.f = C680170QfM.LIZ(diContainer, InterfaceC539350Kyo.class);
        this.g = C680170QfM.LIZ(diContainer, InterfaceC528870Khu.class);
        this.h = C680170QfM.LIZ(diContainer, InterfaceC527800KgB.class);
        this.i = C680170QfM.LIZ(diContainer, InterfaceC527700Kg1.class);
        this.j = C680170QfM.LIZ(diContainer, InterfaceC528840Khr.class);
        C680150QfK c680150QfKLIZ = C680170QfM.LIZ(diContainer, InterfaceC524410Kai.class);
        this.k = c680150QfKLIZ;
        KProperty<?>[] kPropertyArr = u1;
        this.l = ((InterfaceC524410Kai) c680150QfKLIZ.getValue(this, kPropertyArr[6])).If0().getMaxItemCount();
        this.f11205m = ((InterfaceC524410Kai) c680150QfKLIZ.getValue(this, kPropertyArr[6])).If0().getMinItemCount();
        this.o = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 475));
        this.p = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 486));
        this.q = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 485));
        this.r = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 473));
        this.s = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 470));
        this.f11206t = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 469));
        this.u = LazyKt__LazyJVMKt.lazy(new ALambdaS843S0100000_12(this, 203));
        this.v = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 477));
        this.w = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 480));
        this.x = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 479));
        this.y = LazyKt__LazyJVMKt.lazy(new ALambdaS843S0100000_12(this, 209));
        this.z = LazyKt__LazyJVMKt.lazy(new ALambdaS843S0100000_12(this, 212));
        this.A = LazyKt__LazyJVMKt.lazy(new ALambdaS843S0100000_12(this, 211));
        this.B = LazyKt__LazyJVMKt.lazy(new ALambdaS843S0100000_12(this, 210));
        this.C = LazyKt__LazyJVMKt.lazy(new ALambdaS843S0100000_12(this, 202));
        this.D = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 478));
        this.E = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 483));
        this.F = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 484));
        this.G = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 474));
        this.H = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 467));
        this.I = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 468));
        this.f11201J = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 466));
        this.K = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 476));
        this.L = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 481));
        this.M = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 482));
        this.N = LazyKt__LazyJVMKt.lazy(new ALambdaS843S0100000_12(this, 201));
        this.T = true;
        this.U = true;
        this.V = -1L;
        this.H0 = true;
        this.L0 = EcAssetListApi$PageStatus.EXIT_ALL;
        this.g1 = new Runnable() { // from class: X.0L0g
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                long j;
                if (this.a.LLJLLIL().currentStatus() == EcTaskStatus.RUNNING) {
                    ValueAnimator valueAnimator = this.a.V0;
                    if ((valueAnimator != null && valueAnimator.isRunning()) || SceneExtensionsKt.LIZIZ(this.a)) {
                        return;
                    }
                    this.a.LLLILZJ().setProgress(Math.min(99, Math.min((int) (((r2.W + 1) / r2.f11203X) * 100), this.a.LLLILZJ().getProgress() + 1)));
                    EcAssetListScene ecAssetListScene = this.a;
                    long j2 = ecAssetListScene.f11204Y;
                    if (j2 > 0) {
                        j = 1000 - (100 / (j2 + 0));
                    } else {
                        j = 100;
                    }
                    SceneExtensionsKt.LIZLLL(ecAssetListScene, this, j);
                }
            }
        };
        this.p1 = new ASListenerS5S0100000_12(this, 2);
    }

    /* JADX WARN: Type inference failed for: r0v75, types: [com.ss.android.ugc.aweme.memories.cloudalbum.albumdetail.list.ui.EcAssetListScene$initNetworkListener$3] */
    @Override // com.bytedance.scene.Scene
    public final void onActivityCreated(Bundle bundle) {
        SimpleItemAnimator simpleItemAnimator;
        super.onActivityCreated(bundle);
        LLLLIILL();
        ((TextView) this.E.getValue()).setText(LLJJJIL().LIZJ);
        this.Z = true;
        ConstraintLayout constraintLayout = this.n;
        if (constraintLayout != null) {
            C853520XTn.LJIILIIL(constraintLayout);
        }
        LLLIIIIL().addItemDecoration(new C674560QRf(3, (int) UIUtils.dip2Px(getActivity(), 1.0f), false));
        WrapGridLayoutManager wrapGridLayoutManager = new WrapGridLayoutManager(getActivity(), 3);
        wrapGridLayoutManager.setRecycleChildrenOnDetach(true);
        LLLIIIIL().setLayoutManager(wrapGridLayoutManager);
        LLLIIIIL().setAdapter(LLJJJ());
        RecyclerView.ItemAnimator itemAnimator = LLLIIIIL().getItemAnimator();
        if (itemAnimator != null) {
            itemAnimator.setChangeDuration(0L);
        }
        RecyclerView.ItemAnimator itemAnimator2 = LLLIIIIL().getItemAnimator();
        if ((itemAnimator2 instanceof SimpleItemAnimator) && (simpleItemAnimator = (SimpleItemAnimator) itemAnimator2) != null) {
            simpleItemAnimator.setSupportsChangeAnimations(false);
        }
        LLLIIIIL().setHasFixedSize(true);
        LLLIIIIL().setItemViewCacheSize(3);
        LLLIIIIL().setRecycledViewPool(C426190Ggg.LIZ(getActivity()));
        LLJJJ().k = this;
        LLLIIIIL().addOnScrollListener(this.p1);
        LLL().setVisibility(8);
        LLLFF().setVisibility(8);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(LLLILZ(), new View.OnClickListener() { // from class: X.04h0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ViewEventTracker.onViewClick(view);
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    LIZ(this, view);
                } else {
                    OperateMonitor.onClick(view, ViewOnClickListenerC1206304h0.class.getName());
                    LIZ(this, view);
                }
            }

            public static void LIZ(ViewOnClickListenerC1206304h0 viewOnClickListenerC1206304h0, View view) {
                String simpleName;
                viewOnClickListenerC1206304h0.getClass();
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",2,");
                        sb.append(viewOnClickListenerC1206304h0.toString());
                        sb.append(',');
                        if (view == null) {
                            simpleName = null;
                        } else {
                            simpleName = view.getClass().getSimpleName();
                        }
                        sb.append(simpleName);
                        sb.append(',');
                        sb.append(strLIZ);
                        C0XNL.LIZJ.LIZ(sb.toString());
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.mem1.clo2.alb.lis.ui.EcAssetListScene$initClick$1", "com_ss_android_ugc_aweme_memories_cloudalbum_albumdetail_list_ui_EcAssetListScene$initClick$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(LLLII(), new View.OnClickListener() { // from class: X.04h1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ViewEventTracker.onViewClick(view);
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    LIZ(this, view);
                } else {
                    OperateMonitor.onClick(view, ViewOnClickListenerC1206404h1.class.getName());
                    LIZ(this, view);
                }
            }

            public static void LIZ(ViewOnClickListenerC1206404h1 viewOnClickListenerC1206404h1, View view) {
                String simpleName;
                viewOnClickListenerC1206404h1.getClass();
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",2,");
                        sb.append(viewOnClickListenerC1206404h1.toString());
                        sb.append(',');
                        if (view == null) {
                            simpleName = null;
                        } else {
                            simpleName = view.getClass().getSimpleName();
                        }
                        sb.append(simpleName);
                        sb.append(',');
                        sb.append(strLIZ);
                        C0XNL.LIZJ.LIZ(sb.toString());
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.mem1.clo2.alb.lis.ui.EcAssetListScene$initClick$2", "com_ss_android_ugc_aweme_memories_cloudalbum_albumdetail_list_ui_EcAssetListScene$initClick$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
        Object value = this.w.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener((View) value, new ACListenerS49S0100000_12(this, 37));
        Object value2 = this.v.getValue();
        Intrinsics.checkNotNullExpressionValue(value2, "getValue(...)");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener((View) value2, new ACListenerS49S0100000_12(this, 38));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(LLLIIL(), new ACListenerS49S0100000_12(this, 39));
        Object value3 = this.u.getValue();
        Intrinsics.checkNotNullExpressionValue(value3, "getValue(...)");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener((View) value3, new ACListenerS40S0100000_2(this, 3120));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener((View) this.C.getValue(), new View.OnClickListener() { // from class: com.ss.android.ugc.aweme.memories.cloudalbum.albumdetail.list.ui.EcAssetListScene$initClick$7
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ViewEventTracker.onViewClick(view);
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    LIZ(this, view);
                } else {
                    OperateMonitor.onClick(view, EcAssetListScene$initClick$7.class.getName());
                    LIZ(this, view);
                }
            }

            public static void LIZ(EcAssetListScene$initClick$7 ecAssetListScene$initClick$7, View view) {
                String simpleName;
                FragmentActivity activity = ecAssetListScene$initClick$7.a.getActivity();
                ALambdaS843S0100000_12 aLambdaS843S0100000_12 = new ALambdaS843S0100000_12(ecAssetListScene$initClick$7.a, 204);
                Intrinsics.checkNotNullParameter(activity, "<this>");
                C1DRD c1drd = new C1DRD();
                c1drd.LIZ.LJIILL = false;
                c1drd.LIZ.LIZIZ = activity.getString(R.string.__res_0x7f1114f1);
                c1drd.LIZ.LIZ = activity.getString(R.string.__res_0x7f1114f0);
                c1drd.LIZIZ(activity.getString(R.string.__res_0x7f1114ef), new ACListenerS531S0100000_2(aLambdaS843S0100000_12, 27));
                c1drd.LIZ(activity.getString(R.string.__res_0x7f1114db), new DialogInterface.OnClickListener() { // from class: X.05EY
                    @Override // android.content.DialogInterface.OnClickListener
                    public final void onClick(DialogInterface dialogInterface, int i) {
                    }
                });
                CreativeStyleDialogFactory.LIZ(activity, 1008, c1drd).show();
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",2,");
                        sb.append(ecAssetListScene$initClick$7.toString());
                        sb.append(',');
                        if (view == null) {
                            simpleName = null;
                        } else {
                            simpleName = view.getClass().getSimpleName();
                        }
                        sb.append(simpleName);
                        sb.append(',');
                        sb.append(strLIZ);
                        C0XNL.LIZJ.LIZ(sb.toString());
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.mem1.clo2.alb.lis.ui.EcAssetListScene$initClick$7", "com_ss_android_ugc_aweme_memories_cloudalbum_albumdetail_list_ui_EcAssetListScene$initClick$7_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(LLJLLL(), new ACListenerS49S0100000_12(this, 40));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener((View) this.y.getValue(), new ACListenerS49S0100000_12(this, 36));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener((View) this.G.getValue(), new ACListenerS40S0100000_2(this, 3117));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener((View) this.H.getValue(), new ACListenerS40S0100000_2(this, 3118));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener((View) this.f11201J.getValue(), new ACListenerS40S0100000_2(this, 3119));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener((View) this.K.getValue(), new ACListenerS54S0100000_17(this, 31));
        subscribeEvent(LLLILZLLLI(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.memories.cloudalbum.albumdetail.list.ui.EcAssetListScene$initObserver$1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((MediaListState) obj).getExitManageMode();
            }
        }, new SubscriptionConfig(), new ALambdaS949S0100000_12(this, 33));
        ISubscriber.DefaultImpls.selectSubscribe$default(this, LLLILZLLLI(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.memories.cloudalbum.albumdetail.list.ui.EcAssetListScene$initObserver$3
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((MediaListState) obj).getTitle();
            }
        }, null, new ALambdaS954S0100000_17(this, 25), 2, null);
        subscribeEvent(LLLILZLLLI(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.memories.cloudalbum.albumdetail.list.ui.EcAssetListScene$initObserver$5
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((MediaListState) obj).getPreviewOn();
            }
        }, new SubscriptionConfig(), new ALambdaS966S0100000_29(this, 18));
        subscribeEvent(LLLILZLLLI(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.memories.cloudalbum.albumdetail.list.ui.EcAssetListScene$initObserver$7
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((MediaListState) obj).getStateEvent();
            }
        }, new SubscriptionConfig(), new ALambdaS949S0100000_12(this, 34));
        subscribeEvent(LLLILZLLLI(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.memories.cloudalbum.albumdetail.list.ui.EcAssetListScene$initObserver$9
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((MediaListState) obj).getNavigationEvent();
            }
        }, new SubscriptionConfig(), new ALambdaS949S0100000_12(this, 30));
        subscribeEvent(LLLILZLLLI(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.memories.cloudalbum.albumdetail.list.ui.EcAssetListScene$initObserver$11
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((MediaListState) obj).getSelectCountEvent();
            }
        }, new SubscriptionConfig(), new ALambdaS949S0100000_12(this, 31));
        subscribeEvent(LLLILZLLLI(), new MutablePropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.memories.cloudalbum.albumdetail.list.ui.EcAssetListScene$initObserver$13
            @Override // kotlin.jvm.internal.MutablePropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((MediaListState) obj).getAlbumDeleted();
            }

            @Override // kotlin.jvm.internal.MutablePropertyReference1Impl, kotlin.reflect.KMutableProperty1
            public void set(Object obj, Object obj2) {
                ((MediaListState) obj).setAlbumDeleted((JediBooleanEvent) obj2);
            }
        }, new SubscriptionConfig(), new ALambdaS949S0100000_12(this, 32));
        LLJLLIL().A70().observe(this, new AObjectS283S0100000_12(this, 5));
        LLJZIJLIL().Id().observe(getActivity(), new AObjectS283S0100000_12(this, 6));
        LLJZIJLIL().D6().observe(getActivity(), new AObjectS283S0100000_12(this, 7));
        LLJZIJLIL().Ij1().observe(getActivity(), new AObjectS283S0100000_12(this, 8));
        LLJJL().Q81().observe(this, new AObjectS283S0100000_12(this, 9));
        LLJLLIL().jZ().observe(this, new AObjectS283S0100000_12(this, 10));
        LLJLLIL().gn0().observe(getActivity(), new AObjectS283S0100000_12(this, 11));
        LLJLLIL().EY().observe(getActivity(), new AObjectS283S0100000_12(this, 12));
        new C1388370m7k(true).LIZ(new ALambdaS860S0100000_29(this, 471), new ALambdaS860S0100000_29(this, 472));
        this.P = new NetworkStateManager.NetworkStateChangeListener() { // from class: com.ss.android.ugc.aweme.memories.cloudalbum.albumdetail.list.ui.EcAssetListScene$initNetworkListener$3
            @Override // com.ss.android.ugc.aweme.base.utils.NetworkStateManager.NetworkStateChangeListener
            public final void onChange(NetworkUtils.NetworkType networkType) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(this.a.P);
                sb.append("   net changes  ");
                sb.append(networkType.getValue());
                sb.append("   isForeground = ");
                sb.append(AppStatusManager.getInstance().isAppForeground());
                C501180JeL.LIZ(StringBuilderCache.release(sb));
                if (!com.ss.android.ugc.aweme.utils.NetworkUtils.isNetworkAvailable(this.a.getActivity())) {
                    return;
                }
                BuildersKt__Builders_commonKt.launch$default(this.a, Dispatchers.getMain(), null, new AnonymousClass1(this.a, null), 2, null);
            }

            @DebugMetadata(c = "com.ss.android.ugc.aweme.memories.cloudalbum.albumdetail.list.ui.EcAssetListScene$initNetworkListener$3$1", f = "EcAssetListScene.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
            /* renamed from: com.ss.android.ugc.aweme.memories.cloudalbum.albumdetail.list.ui.EcAssetListScene$initNetworkListener$3$1, reason: invalid class name */
            /* loaded from: classes5.dex */
            public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
                public int label;
                public final /* synthetic */ EcAssetListScene this$0;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public AnonymousClass1(EcAssetListScene ecAssetListScene, Continuation<? super AnonymousClass1> continuation) {
                    super(2, continuation);
                    this.this$0 = ecAssetListScene;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new AnonymousClass1(this.this$0, continuation);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                    return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    InterfaceC428000Gjb interfaceC428000Gjb;
                    IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    if (this.label == 0) {
                        ResultKt.throwOnFailure(obj);
                        if (com.ss.android.ugc.aweme.utils.NetworkUtils.LIZLLL(this.this$0.getActivity()) && ((interfaceC428000Gjb = this.this$0.Q) == null || !interfaceC428000Gjb.isShowing())) {
                            EcTaskStatus ecTaskStatusCurrentStatus = this.this$0.LLJLLIL().currentStatus();
                            EcTaskStatus ecTaskStatus = EcTaskStatus.RUNNING;
                            if (ecTaskStatusCurrentStatus == ecTaskStatus && !this.this$0.LLJLLIL().P6()) {
                                this.this$0.LLJLLIL().pauseAll();
                                EcAssetListScene ecAssetListScene = this.this$0;
                                if (ecAssetListScene.H0) {
                                    ecAssetListScene.Q = C527750Kg6.LIZIZ(ecAssetListScene.getActivity(), new ALambdaS843S0100000_12(this.this$0, 205), AFLambdaS309S0000000_12.get$arr$(298));
                                }
                            } else if (this.this$0.LLJLIL().currentStatus() == ecTaskStatus && !this.this$0.LLJLIL().P6() && !this.this$0.LLJLIL().WN()) {
                                this.this$0.LLJLIL().pause();
                                EcAssetListScene ecAssetListScene2 = this.this$0;
                                ecAssetListScene2.Q = C527750Kg6.LIZ(ecAssetListScene2.getActivity(), new ALambdaS843S0100000_12(this.this$0, 206), new ALambdaS843S0100000_12(this.this$0, 207));
                            }
                        }
                        return Unit.INSTANCE;
                    }
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            }
        };
        NetworkStateManager.getInstance().registerChangeListener(this.P);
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
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup container, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(layoutInflater, "layoutInflater");
        Intrinsics.checkNotNullParameter(container, "container");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(layoutInflater, R.layout.__res_0x7f0d2d7b, container, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout");
        ConstraintLayout constraintLayout = (ConstraintLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        this.n = constraintLayout;
        if (constraintLayout != null) {
            constraintLayout.setImportantForAccessibility(1);
        }
        ConstraintLayout constraintLayout2 = this.n;
        Intrinsics.checkNotNull(constraintLayout2);
        return constraintLayout2;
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
