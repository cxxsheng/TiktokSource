package com.ss.android.ugc.aweme.memories.cloudalbum.albumdetail.preview.ui;

import X.AbstractC2274651Dts;
import X.C0R1K;
import X.C0S0W;
import X.C0S0Y;
import X.C0XNL;
import X.C1390030mAQ;
import X.C1390050mAS;
import X.C1473905j4;
import X.C527570Kfo;
import X.C528780Khl;
import X.C528790Khm;
import X.C528860Kht;
import X.C680150QfK;
import X.C680170QfM;
import X.C693630R2o;
import X.C715830Rvm;
import X.C716270RwU;
import X.C853520XTn;
import X.InterfaceC383480Etz;
import X.InterfaceC524410Kai;
import X.InterfaceC527700Kg1;
import X.InterfaceC527800KgB;
import X.InterfaceC528870Khu;
import X.InterfaceC539350Kyo;
import X.InterfaceC680210QfQ;
import X.ViewOnTouchListenerC1302204wT;
import Y.ACListenerS41S0100000_3;
import Y.AObjectS289S0100000_29;
import android.content.res.Resources;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.graphics.drawable.DrawableCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.viewpager.widget.ViewPager;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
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
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.ktx.SceneExtensionsKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.NetworkStateManager;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.memories.cloudalbum.albumdetail.preview.EcAssetPreviewViewModel;
import com.ss.android.ugc.aweme.memories.cloudalbum.albumdetail.preview.MediaPreviewState;
import com.ss.android.ugc.aweme.memories.cloudalbum.albumdetail.preview.ui.EcAssetPreviewScene;
import com.ss.android.ugc.aweme.memories.cloudalbum.albumdetail.preview.ui.viewpager.VerticalViewPager;
import com.ss.android.ugc.aweme.memories.cloudalbum.utils.EcMob;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.services.social.memories.cloudalbum.AlbumFlag;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import com.ss.android.ugc.aweme.utils.DebounceOnClickListener;
import com.ss.android.ugc.aweme.view.DuxMultiStylePrompt;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.ss.android.ugc.tools.utils.UIUtils;
import defpackage.v2;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.functions.Function6;
import kotlin.jvm.internal.ALambdaS303S0300000_29;
import kotlin.jvm.internal.ALambdaS485S0200000_12;
import kotlin.jvm.internal.ALambdaS860S0100000_29;
import kotlin.jvm.internal.ALambdaS966S0100000_29;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import kotlin.reflect.KProperty;
import kotlin.reflect.KProperty1;

/* loaded from: classes24.dex */
public final class EcAssetPreviewScene extends AbstractC2274651Dts implements BaseJediView, InterfaceC680210QfQ {
    public static final /* synthetic */ KProperty<Object>[] B;
    public final Lazy A;
    public final ObjectContainer a;
    public int b;
    public boolean c;
    public boolean d;
    public int e;
    public C528780Khl f;
    public final List<C528780Khl> g;
    public final Lazy h;
    public final Lazy i;
    public final C680150QfK j;
    public final C680150QfK k;
    public final C680150QfK l;

    /* renamed from: m, reason: collision with root package name */
    public final C680150QfK f11208m;
    public final C680150QfK n;
    public final C680150QfK o;
    public final C680150QfK p;
    public final C680150QfK q;
    public final Lazy r;
    public final Lazy s;

    /* renamed from: t, reason: collision with root package name */
    public final Lazy f11209t;
    public final Lazy u;
    public final Lazy v;
    public final Lazy w;
    public final Lazy x;
    public ViewGroup y;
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

    public final InterfaceC539350Kyo LLJJIJIIJIL() {
        return (InterfaceC539350Kyo) this.k.getValue(this, B[1]);
    }

    public final C528790Khm LLJJIJIL() {
        return (C528790Khm) this.j.getValue(this, B[0]);
    }

    public final InterfaceC383480Etz LLJJJ() {
        return (InterfaceC383480Etz) this.l.getValue(this, B[2]);
    }

    public final VerticalViewPager LLJJJIL() {
        return (VerticalViewPager) this.w.getValue();
    }

    public final C1390030mAQ LLJJL() {
        return (C1390030mAQ) this.i.getValue();
    }

    @Override // com.bytedance.scene.Scene
    public final FragmentActivity getActivity() {
        return (FragmentActivity) this.q.getValue(this, B[7]);
    }

    @Override // com.bytedance.jedi.arch.ReceiverHolder
    public final IReceiver getReceiver() {
        JediView.DefaultImpls.getReceiver(this);
        return this;
    }

    @Override // com.bytedance.scene.Scene
    public final void onStart() {
        super.onStart();
        NetworkStateManager.getInstance().registerChangeListener((NetworkStateManager.NetworkStateChangeListener) this.A.getValue());
    }

    @Override // com.bytedance.scene.Scene
    public final void onStop() {
        super.onStop();
        NetworkStateManager.getInstance().unRegisterChangeListener((NetworkStateManager.NetworkStateChangeListener) this.A.getValue());
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(EcAssetPreviewScene.class, "albumDetailModel", "getAlbumDetailModel()Lcom/ss/android/ugc/aweme/memories/cloudalbum/albumdetail/common/model/EcAlbumDetailModel;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(EcAssetPreviewScene.class, "albumDataFetcherApi", "getAlbumDataFetcherApi()Lcom/ss/android/ugc/aweme/memories/cloudalbum/albumdetail/common/api/EcAssetsFetchApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(EcAssetPreviewScene.class, "videoInfoFetcherApi", "getVideoInfoFetcherApi()Lcom/ss/android/ugc/aweme/memories/cloudalbum/albumdetail/preview/api/EcVideoInfoFetchApi;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(EcAssetPreviewScene.class, "assetAlbumApi", "getAssetAlbumApi()Lcom/ss/android/ugc/aweme/memories/cloudalbum/albumdetail/common/api/EcAlbumApi;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(EcAssetPreviewScene.class, "albumPublishApi", "getAlbumPublishApi()Lcom/ss/android/ugc/aweme/memories/cloudalbum/albumdetail/common/api/EcPublishApi;", 0);
        Reflection.property1(propertyReference1Impl5);
        PropertyReference1Impl propertyReference1Impl6 = new PropertyReference1Impl(EcAssetPreviewScene.class, "assetDownloadApi", "getAssetDownloadApi()Lcom/ss/android/ugc/aweme/memories/cloudalbum/albumdetail/api/EcAssetDownloadApi;", 0);
        Reflection.property1(propertyReference1Impl6);
        PropertyReference1Impl propertyReference1Impl7 = new PropertyReference1Impl(EcAssetPreviewScene.class, "assetUploadApi", "getAssetUploadApi()Lcom/ss/android/ugc/aweme/memories/cloudalbum/albumdetail/common/api/EcAssetUploadApi;", 0);
        Reflection.property1(propertyReference1Impl7);
        PropertyReference1Impl propertyReference1Impl8 = new PropertyReference1Impl(EcAssetPreviewScene.class, "activity", "getActivity()Landroidx/fragment/app/FragmentActivity;", 0);
        Reflection.property1(propertyReference1Impl8);
        B = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5, propertyReference1Impl6, propertyReference1Impl7, propertyReference1Impl8};
    }

    public final void LLJLIL(List<C528780Khl> list) {
        if (list == null) {
            list = new ArrayList<>();
        }
        if (list.isEmpty()) {
            LLJJJIL().setAdapter(null);
            ((EcAssetPreviewViewModel) this.h.getValue()).Yk1();
            return;
        }
        ((ArrayList) this.g).clear();
        ((ArrayList) this.g).addAll(list);
        C1390050mAS c1390050mAS = (C1390050mAS) this.z.getValue();
        Collection arrayList = this.g;
        if (arrayList == null) {
            c1390050mAS.getClass();
            arrayList = new ArrayList();
        }
        ((ArrayList) c1390050mAS.f).clear();
        ((ArrayList) c1390050mAS.f).addAll(arrayList);
        c1390050mAS.notifyDataSetChanged();
        int currentItem = LLJJJIL().getCurrentItem();
        this.e = currentItem;
        this.f = (C528780Khl) ((ArrayList) this.g).get(currentItem);
        C1390030mAQ c1390030mAQLLJJL = LLJJL();
        c1390030mAQLLJJL.a.setValue(this.f);
    }

    public EcAssetPreviewScene(ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.b = -1;
        this.g = new ArrayList();
        KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(EcAssetPreviewViewModel.class);
        this.h = LazyKt__LazyJVMKt.lazy(new ALambdaS303S0300000_29(this, orCreateKotlinClass, orCreateKotlinClass, 11));
        this.i = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 498));
        this.j = C680170QfM.LIZ(diContainer, C528790Khm.class);
        this.k = C680170QfM.LIZ(diContainer, InterfaceC539350Kyo.class);
        this.l = C680170QfM.LIZ(diContainer, InterfaceC383480Etz.class);
        this.f11208m = C680170QfM.LIZ(diContainer, InterfaceC528870Khu.class);
        this.n = C680170QfM.LIZ(diContainer, InterfaceC524410Kai.class);
        this.o = C680170QfM.LIZ(diContainer, InterfaceC527700Kg1.class);
        this.p = C680170QfM.LIZ(diContainer, InterfaceC527800KgB.class);
        this.q = C680170QfM.LIZ(diContainer, FragmentActivity.class);
        this.r = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 492));
        this.s = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 490));
        this.f11209t = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 495));
        this.u = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 496));
        this.v = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 491));
        this.w = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 497));
        this.x = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 494));
        this.z = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 489));
        this.A = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 493));
    }

    @Override // com.bytedance.scene.Scene
    public final void onActivityCreated(Bundle bundle) throws Resources.NotFoundException {
        super.onActivityCreated(bundle);
        Rect rect = new Rect();
        Rect rect2 = new Rect();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_IpcLancet_getWindowVisibleDisplayFrame(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getActivity().getWindow()), rect);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getActivity().getWindow()).getDrawingRect(rect2);
        ViewGroup viewGroup = this.y;
        if (viewGroup != null) {
            viewGroup.setPadding(0, 0, 0, rect2.bottom - rect.bottom);
        }
        C853520XTn.LIZ((View) this.x.getValue());
        C853520XTn.LIZ(LLJJJIL());
        ((TextView) this.s.getValue()).setText(LLJJIJIL().LIZJ);
        ((View) this.s.getValue()).setContentDescription(LLJJIJIL().LIZJ);
        View view = (View) this.f11209t.getValue();
        float fDip2Px = UIUtils.dip2Px(4.0f);
        int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(requireSceneContext(), R.color.__res_0x7f06009d);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(0);
        gradientDrawable.setCornerRadius(fDip2Px);
        gradientDrawable.setColor(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2);
        gradientDrawable.setStroke(0, 0);
        view.setBackground(gradientDrawable);
        C1473905j4.LIZIZ((View) this.u.getValue());
        ImageView imageView = (ImageView) this.r.getValue();
        Drawable drawable = getResources().getDrawable(R.drawable.__res_0x7f08316d);
        DrawableCompat.setTint(drawable, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), R.color.ConstTextInverse));
        imageView.setImageDrawable(drawable);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener((View) this.s.getValue(), new View.OnClickListener() { // from class: X.04h2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                ViewEventTracker.onViewClick(view2);
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    LIZ(this, view2);
                } else {
                    OperateMonitor.onClick(view2, ViewOnClickListenerC1206504h2.class.getName());
                    LIZ(this, view2);
                }
            }

            public static void LIZ(ViewOnClickListenerC1206504h2 viewOnClickListenerC1206504h2, View view2) {
                String simpleName;
                viewOnClickListenerC1206504h2.getClass();
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",2,");
                        sb.append(viewOnClickListenerC1206504h2.toString());
                        sb.append(',');
                        if (view2 == null) {
                            simpleName = null;
                        } else {
                            simpleName = view2.getClass().getSimpleName();
                        }
                        sb.append(simpleName);
                        sb.append(',');
                        sb.append(strLIZ);
                        C0XNL.LIZJ.LIZ(sb.toString());
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.mem1.clo2.alb.pre2.ui.EcAssetPreviewScene$initObservers$1", "com_ss_android_ugc_aweme_memories_cloudalbum_albumdetail_preview_ui_EcAssetPreviewScene$initObservers$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener((View) this.v.getValue(), new ViewOnTouchListenerC1302204wT(100L));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener((View) this.v.getValue(), new ACListenerS41S0100000_3(this, 364));
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener((View) this.r.getValue(), new ViewOnTouchListenerC1302204wT(100L));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener((View) this.r.getValue(), new View.OnClickListener() { // from class: com.ss.android.ugc.aweme.memories.cloudalbum.albumdetail.preview.ui.EcAssetPreviewScene$initObservers$3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                ViewEventTracker.onViewClick(view2);
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    LIZ(this, view2);
                } else {
                    OperateMonitor.onClick(view2, EcAssetPreviewScene$initObservers$3.class.getName());
                    LIZ(this, view2);
                }
            }

            /* JADX WARN: Type inference failed for: r0v11, types: [T, com.ss.android.ugc.aweme.view.DuxMultiStylePrompt] */
            public static void LIZ(EcAssetPreviewScene$initObservers$3 ecAssetPreviewScene$initObservers$3, View view2) {
                ecAssetPreviewScene$initObservers$3.getClass();
                Ref.ObjectRef objectRef = new Ref.ObjectRef();
                C715830Rvm c715830Rvm = new C715830Rvm();
                String string = ecAssetPreviewScene$initObservers$3.a.getString(R.string.__res_0x7f111535);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                String simpleName = null;
                c715830Rvm.LIZ(string, null, new ALambdaS485S0200000_12(ecAssetPreviewScene$initObservers$3.a, (EcAssetPreviewScene) objectRef, (Ref.ObjectRef<DuxMultiStylePrompt>) 171));
                long j = ecAssetPreviewScene$initObservers$3.a.LLJJIJIL().LIZIZ;
                C528860Kht.LIZ(AlbumFlag.FROM_CAMERA);
                if (j != 70005) {
                    String string2 = ecAssetPreviewScene$initObservers$3.a.getString(R.string.__res_0x7f111557);
                    Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                    c715830Rvm.LIZ(string2, null, new ALambdaS485S0200000_12(objectRef, (Ref.ObjectRef<DuxMultiStylePrompt>) ecAssetPreviewScene$initObservers$3.a, (EcAssetPreviewScene) 169));
                }
                String string3 = ecAssetPreviewScene$initObservers$3.a.getString(R.string.__res_0x7f111558);
                Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
                ALambdaS485S0200000_12 aLambdaS485S0200000_12 = new ALambdaS485S0200000_12(ecAssetPreviewScene$initObservers$3.a, (EcAssetPreviewScene) objectRef, (Ref.ObjectRef<DuxMultiStylePrompt>) 170);
                ((ArrayList) c715830Rvm.LIZIZ).add(new C0S0Y(string3, null, true, null, aLambdaS485S0200000_12));
                ?? LIZJ = C716270RwU.LIZJ(SceneExtensionsKt.LJ(ecAssetPreviewScene$initObservers$3.a), DuxMultiStylePrompt.Style.ACTION_SHEET, new C0S0W(c715830Rvm.LIZIZ, c715830Rvm.LIZ), null, null);
                LIZJ.LJFF(0, 0);
                objectRef.element = LIZJ;
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",2,");
                        sb.append(ecAssetPreviewScene$initObservers$3.toString());
                        sb.append(',');
                        if (view2 != null) {
                            simpleName = view2.getClass().getSimpleName();
                        }
                        sb.append(simpleName);
                        sb.append(',');
                        sb.append(strLIZ);
                        C0XNL.LIZJ.LIZ(sb.toString());
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.mem1.clo2.alb.pre2.ui.EcAssetPreviewScene$initObservers$3", "com_ss_android_ugc_aweme_memories_cloudalbum_albumdetail_preview_ui_EcAssetPreviewScene$initObservers$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener((View) this.f11209t.getValue(), new ViewOnTouchListenerC1302204wT(100L));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener((View) this.f11209t.getValue(), new DebounceOnClickListener() { // from class: X.0Khv
            {
                super(1000L);
            }

            @Override // com.ss.android.ugc.aweme.utils.DebounceOnClickListener
            public final void doClick(View view2) {
                EcMob.LJJIFFI(true);
                EcAssetPreviewScene ecAssetPreviewScene = this.a;
                InterfaceC524410Kai interfaceC524410Kai = (InterfaceC524410Kai) ecAssetPreviewScene.n.getValue(ecAssetPreviewScene, EcAssetPreviewScene.B[4]);
                EcAssetPreviewScene ecAssetPreviewScene2 = this.a;
                interfaceC524410Kai.tV0("inside_photo", CollectionsKt__CollectionsJVMKt.listOf(new C528800Khn((C528780Khl) ((ArrayList) ecAssetPreviewScene2.g).get(ecAssetPreviewScene2.e), 0, 2)), null);
            }
        });
        VerticalViewPager verticalViewPagerLLJJJIL = LLJJJIL();
        ((ArrayList) verticalViewPagerLLJJJIL.S).add(new ViewPager.OnPageChangeListener() { // from class: X.0mAO
            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public final void onPageScrolled(int i, float f, int i2) {
            }

            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public final void onPageScrollStateChanged(int i) {
                int i2;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("EcAssetPreviewScene [onPageScrollStateChanged] ");
                sb.append(i);
                C501180JeL.LIZ(StringBuilderCache.release(sb));
                if (i != 0) {
                    if (i == 1) {
                        EcAssetPreviewScene ecAssetPreviewScene = this.a;
                        ecAssetPreviewScene.b = ecAssetPreviewScene.e;
                        return;
                    }
                    return;
                }
                EcAssetPreviewScene ecAssetPreviewScene2 = this.a;
                int i3 = ecAssetPreviewScene2.b;
                if (i3 <= 0 || (i2 = ecAssetPreviewScene2.e) <= 0 || i3 != i2 || i2 != ((ArrayList) ecAssetPreviewScene2.g).size() - 1) {
                    return;
                }
                CreativeStyleToastFactory.LIZIZ(R.string.__res_0x7f113425, this.a.getActivity());
            }

            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public final void onPageSelected(int i) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("EcAssetPreviewScene [onPageSelected] ");
                sb.append(i);
                C501180JeL.LIZ(StringBuilderCache.release(sb));
                EcAssetPreviewScene ecAssetPreviewScene = this.a;
                if (ecAssetPreviewScene.f != null) {
                    C1390030mAQ c1390030mAQLLJJL = ecAssetPreviewScene.LLJJL();
                    c1390030mAQLLJJL.b.setValue(this.a.f);
                }
                EcAssetPreviewScene ecAssetPreviewScene2 = this.a;
                ecAssetPreviewScene2.e = i;
                ecAssetPreviewScene2.f = (C528780Khl) ((ArrayList) ecAssetPreviewScene2.g).get(i);
                C1390030mAQ c1390030mAQLLJJL2 = this.a.LLJJL();
                c1390030mAQLLJJL2.a.setValue(this.a.f);
            }
        });
        selectNonNullSubscribe((JediViewModel) this.h.getValue(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.memories.cloudalbum.albumdetail.preview.ui.EcAssetPreviewScene$initObservers$6
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((MediaPreviewState) obj).getPreviewStartEvent();
            }
        }, new SubscriptionConfig(), new ALambdaS966S0100000_29(this, 19));
        selectNonNullSubscribe((JediViewModel) this.h.getValue(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.memories.cloudalbum.albumdetail.preview.ui.EcAssetPreviewScene$initObservers$8
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((MediaPreviewState) obj).getPreviewStopEvent();
            }
        }, new SubscriptionConfig(), new ALambdaS966S0100000_29(this, 20));
        LLJJIJIIJIL().Id().observe(SceneExtensionsKt.LJ(this), new AObjectS289S0100000_29(this, 7));
        LLJJIJIIJIL().D6().observe(SceneExtensionsKt.LJ(this), new AObjectS289S0100000_29(this, 8));
        ((InterfaceC528870Khu) this.f11208m.getValue(this, B[3])).Q81().observe(SceneExtensionsKt.LJ(this), new AObjectS289S0100000_29(this, 9));
        new C527570Kfo(LLJJIJIL().LIZIZ, "preview");
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <VM1 extends JediViewModel<S1>, S1 extends State, R> R withState(VM1 vm1, Function1<? super S1, ? extends R> function1) {
        return (R) BaseJediView.DefaultImpls.LJIJ(this, vm1, function1);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <M1 extends Middleware<S1, PROP1>, PROP1 extends State, S1 extends State, R> R withSubstate(Middleware<S1, PROP1> middleware, Function1<? super PROP1, ? extends R> function1) {
        return (R) BaseJediView.DefaultImpls.LJJ(this, middleware, function1);
    }

    @Override // X.AbstractC2274651Dts, com.bytedance.scene.Scene
    public final /* bridge */ /* synthetic */ View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        return onCreateView(layoutInflater, viewGroup, bundle);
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

    @Override // X.AbstractC2274651Dts, com.bytedance.scene.Scene
    public final ViewGroup onCreateView(LayoutInflater inflater, ViewGroup container, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Intrinsics.checkNotNullParameter(container, "container");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d2d8b, container, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "null cannot be cast to non-null type android.view.ViewGroup");
        ViewGroup viewGroup = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        this.y = viewGroup;
        if (viewGroup != null) {
            viewGroup.setBackgroundResource(R.color.ConstBGInverse);
        }
        ViewGroup viewGroup2 = this.y;
        Intrinsics.checkNotNull(viewGroup2);
        return viewGroup2;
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
