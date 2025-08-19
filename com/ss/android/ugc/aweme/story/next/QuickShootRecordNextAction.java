package com.ss.android.ugc.aweme.story.next;

import X.AbstractC21647719h2;
import X.C0R1F;
import X.C0R1K;
import X.C0R23;
import X.C0R50;
import X.C0R5G;
import X.C0R5P;
import X.C0R63;
import X.C0R66;
import X.C0R84;
import X.C0R8D;
import X.C0R91;
import X.C0RE4;
import X.C0RJS;
import X.C0RK1;
import X.C1015860cQv;
import X.C1280490jJk;
import X.C1339120kqJ;
import X.C1764500vuP;
import X.C1G59;
import X.C2268221DjV;
import X.C2317371Fga;
import X.C565630M0g;
import X.C680150QfK;
import X.C680160QfL;
import X.C680170QfM;
import X.C693630R2o;
import X.C694390R5m;
import X.C695120R8h;
import X.C695260R8v;
import X.C698150RJy;
import X.C701330RWe;
import X.C703930Rca;
import X.InterfaceC428000Gjb;
import X.InterfaceC680210QfQ;
import X.InterfaceC685810QoS;
import X.InterfaceC686860Qq9;
import X.InterfaceC688630Qt0;
import X.InterfaceC690560Qw7;
import X.InterfaceC690940Qwj;
import X.InterfaceC694670R6o;
import X.InterfaceC694960R7r;
import X.InterfaceC699710RPy;
import X.InterfaceC704490RdU;
import Y.AConsumerS103S0100000_16;
import Y.AFunctionS449S0100000_16;
import Y.AOSubscribeS365S0200000_16;
import Y.AOSubscribeS52S1200000_16;
import Y.AOSubscribeS767S0100000_16;
import Y.AObjectS73S0200000_16;
import android.content.Intent;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.bytedance.android.xrtc.proxy.XrtcProxyServiceImpl;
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
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.adaptation.singlecreation.ab.SCreationConfig;
import com.ss.android.ugc.aweme.initializer.AVServiceProxyImpl;
import com.ss.android.ugc.aweme.photo.jump.PhotoJumper;
import com.ss.android.ugc.aweme.services.IAVServiceProxy;
import com.ss.android.ugc.aweme.setting.EnablePreReleaseGPUResource;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.WorkSpace.Workspace;
import com.ss.android.ugc.aweme.shortvideo.duet.RecordDuetComponent;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.shortvideo.mvtemplate.choosemedia.music.AlbumPreMusicComponent;
import com.ss.android.ugc.aweme.shortvideo.record.ASRecorderWorkspaceProvider;
import com.ss.android.ugc.aweme.shortvideo.record.RecordRatioApiComponent;
import com.ss.android.ugc.aweme.shortvideo.recordcontrol.AwemeRecordControlComponent;
import com.ss.android.ugc.aweme.shortvideo.ui.creationflow.RecordStage;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import com.ss.android.ugc.aweme.story.next.QuickShootRecordNextAction;
import com.ss.android.ugc.aweme.utils.EditorMobHelper;
import com.ss.android.vesdk.runtime.VEMem;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Function3;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.functions.Function6;
import kotlin.jvm.internal.AFLambdaS371S0000000_16;
import kotlin.jvm.internal.ALambdaS30S0200100_16;
import kotlin.jvm.internal.ALambdaS847S0100000_16;
import kotlin.jvm.internal.ALambdaS900S0100000_16;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import kotlin.reflect.KProperty1;

/* loaded from: classes9.dex */
public class QuickShootRecordNextAction implements C0R5G, BaseJediView, InterfaceC680210QfQ, ByteXGenericLifecycleObserver {
    public static final /* synthetic */ KProperty<Object>[] C;
    public final Lazy A;
    public C1764500vuP B;
    public final ObjectContainer a;
    public final FragmentActivity b;
    public final InterfaceC690560Qw7 c;
    public final AwemeRecordControlComponent d;
    public final C0R1F e;
    public final ShortVideoContext f;
    public final RecordStage g;
    public final InterfaceC704490RdU h;
    public final C694390R5m i;
    public C695120R8h j;
    public C0RK1<?> k;
    public long l;

    /* renamed from: m, reason: collision with root package name */
    public C0R84 f12873m;
    public InterfaceC428000Gjb n;
    public final List<InterfaceC694960R7r> o;
    public final C680160QfL p;
    public final C680160QfL q;
    public final C680160QfL r;
    public final C680160QfL s;

    /* renamed from: t, reason: collision with root package name */
    public final C680160QfL f12874t;
    public final C680160QfL u;
    public final C680160QfL v;
    public final C680160QfL w;
    public final C680150QfK x;
    public final C680150QfK y;
    public PhotoJumper z;

    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_RESUME) {
            processActionOnResume();
        } else if (event == Lifecycle.Event.ON_DESTROY) {
            removeObserver();
        }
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

    public final InterfaceC690940Qwj LJ() {
        return (InterfaceC690940Qwj) this.q.getValue(this, C[1]);
    }

    public final LifecycleOwner LJFF() {
        return (LifecycleOwner) this.y.getValue(this, C[9]);
    }

    public final RecordRatioApiComponent LJI() {
        return (RecordRatioApiComponent) this.v.getValue(this, C[6]);
    }

    public final InterfaceC688630Qt0 LJII() {
        return (InterfaceC688630Qt0) this.s.getValue(this, C[3]);
    }

    @Override // androidx.lifecycle.LifecycleOwner
    public final Lifecycle getLifecycle() {
        return LJFF().getLifecycle();
    }

    @Override // com.bytedance.jedi.arch.IdentitySubscriber, com.bytedance.jedi.arch.ReceiverHolder
    public final IdentitySubscriber getReceiver() {
        JediView.DefaultImpls.getReceiver(this);
        return this;
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
    private final void processActionOnResume() {
        C695120R8h c695120R8h = this.j;
        if (c695120R8h != null) {
            this.g.LIZ(c695120R8h, null);
        }
        C0RK1<?> c0rk1 = this.k;
        if (c0rk1 != null) {
            C698150RJy.LIZ.getClass();
            C698150RJy.LIZ(c0rk1);
        }
        removeObserver();
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    private final void removeObserver() {
        this.j = null;
        this.k = null;
        LJFF().getLifecycle().removeObserver(this);
    }

    public final C0R84 LJIIIIZZ() {
        C0R84 c0r84 = new C0R84(this.b, (LifecycleOwner) this.a.LJII(null, LifecycleOwner.class), this.f.F, this.c.l0().getMediaController(), this.c.l0().getCameraController(), new C0R8D() { // from class: com.ss.android.ugc.aweme.story.next.QuickShootRecordNextAction$initPhotoModule$1
            /* JADX WARN: Removed duplicated region for block: B:28:0x007a  */
            @Override // X.C0R8D
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void LIZ(X.C0R8G r30, java.lang.String r31) {
                /*
                    Method dump skipped, instructions count: 435
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.story.next.QuickShootRecordNextAction$initPhotoModule$1.LIZ(X.0R8G, java.lang.String):void");
            }
        });
        c0r84.j = this.f;
        return c0r84;
    }

    public final PhotoJumper LIZLLL() {
        if (this.z == null) {
            FragmentActivity fragmentActivity = this.b;
            this.z = new PhotoJumper(fragmentActivity, C0R66.LJ(this.a, fragmentActivity, false), C0R63.LIZJ(this.a, this.b), this.f, (C0RJS) this.A.getValue(), new ALambdaS847S0100000_16(this, 901), new ALambdaS847S0100000_16(this, 902), new ALambdaS847S0100000_16(this, 903), new ALambdaS847S0100000_16(this, 904), new ALambdaS847S0100000_16(this, 905), new ALambdaS847S0100000_16(this, 906), new ALambdaS847S0100000_16(this, 907), new ALambdaS847S0100000_16(this, 908));
        }
        PhotoJumper photoJumper = this.z;
        Intrinsics.checkNotNull(photoJumper);
        return photoJumper;
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(QuickShootRecordNextAction.class, "recordToolBarRootApi", "getRecordToolBarRootApi()Lcom/ss/android/ugc/gamora/recorder/toolbar/root/RecordToolbarRootApiComponent;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(QuickShootRecordNextAction.class, "beautyApi", "getBeautyApi()Lcom/bytedance/creativex/recorder/beauty/api/BeautyApiComponent;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(QuickShootRecordNextAction.class, "filterApi", "getFilterApi()Lcom/bytedance/creativex/recorder/filter/api/FilterApiComponent;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(QuickShootRecordNextAction.class, "stickerRootApi", "getStickerRootApi()Lcom/ss/android/ugc/aweme/sticker/root/StickerRootApiComponent;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(QuickShootRecordNextAction.class, "preDownloadMusicComponent", "getPreDownloadMusicComponent()Lcom/ss/android/ugc/aweme/shortvideo/mvtemplate/choosemedia/music/AlbumPreMusicComponent;", 0);
        Reflection.property1(propertyReference1Impl5);
        PropertyReference1Impl propertyReference1Impl6 = new PropertyReference1Impl(QuickShootRecordNextAction.class, "musicApi", "getMusicApi()Lcom/ss/android/ugc/gamora/recorder/choosemusic/groupedfeatureapi/RecordMusicRootApiComponent;", 0);
        Reflection.property1(propertyReference1Impl6);
        PropertyReference1Impl propertyReference1Impl7 = new PropertyReference1Impl(QuickShootRecordNextAction.class, "recordRatioApiComponent", "getRecordRatioApiComponent()Lcom/ss/android/ugc/aweme/shortvideo/record/RecordRatioApiComponent;", 0);
        Reflection.property1(propertyReference1Impl7);
        PropertyReference1Impl propertyReference1Impl8 = new PropertyReference1Impl(QuickShootRecordNextAction.class, "creationXBizRecordApi", "getCreationXBizRecordApi()Lcom/ss/android/ugc/aweme/shortvideo/xbiz/ICreationXBizRecordApi;", 0);
        Reflection.property1(propertyReference1Impl8);
        PropertyReference1Impl propertyReference1Impl9 = new PropertyReference1Impl(QuickShootRecordNextAction.class, "intent", "getIntent()Landroid/content/Intent;", 0);
        Reflection.property1(propertyReference1Impl9);
        PropertyReference1Impl propertyReference1Impl10 = new PropertyReference1Impl(QuickShootRecordNextAction.class, "lifecycleOwn", "getLifecycleOwn()Landroidx/lifecycle/LifecycleOwner;", 0);
        Reflection.property1(propertyReference1Impl10);
        C = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5, propertyReference1Impl6, propertyReference1Impl7, propertyReference1Impl8, propertyReference1Impl9, propertyReference1Impl10};
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0091  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIIZ() {
        /*
            Method dump skipped, instructions count: 405
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.story.next.QuickShootRecordNextAction.LJIIIZ():void");
    }

    @Override // X.C0R5G
    public final void LIZ(RecordDuetComponent.AnonymousClass8 interceptor) {
        Intrinsics.checkNotNullParameter(interceptor, "interceptor");
        ((ArrayList) this.o).add(interceptor);
    }

    @Override // X.C0R5G
    public void LIZIZ(C0R5P event) {
        boolean z;
        boolean z2;
        String string;
        Intrinsics.checkNotNullParameter(event, "event");
        System.currentTimeMillis();
        ShortVideoContext shortVideoContext = this.f;
        String str = shortVideoContext.F;
        String str2 = "";
        if (str == null) {
            str = "";
        }
        String shootWay = shortVideoContext.getEditReportModel().getShootWay();
        if (shootWay == null) {
            shootWay = "";
        }
        String contentType = this.f.getEditReportModel().getContentType();
        if (contentType != null) {
            str2 = contentType;
        }
        EditorMobHelper.LIZJ(str, shootWay, str2, "quick_shoot");
        if (this.i.Yk1()) {
            this.d.getClass();
            C1G59.LJIILJJIL(C1339120kqJ.LIZIZ, "QuickShootRecordNextAction", "doGoNext has already go next");
            return;
        }
        IAVServiceProxy iAVServiceProxyCreateIAVServiceProxybyMonsterPlugin = AVServiceProxyImpl.createIAVServiceProxybyMonsterPlugin(false);
        if (iAVServiceProxyCreateIAVServiceProxybyMonsterPlugin != null && iAVServiceProxyCreateIAVServiceProxybyMonsterPlugin.xRtcSDKAbilityService() != null && XrtcProxyServiceImpl.LJJIJ().LJIIIIZZ()) {
            this.d.getClass();
            C0R1F c0r1f = this.e;
            if (c0r1f != null) {
                c0r1f.Da(false);
            }
            C1G59.LJIILJJIL(C1339120kqJ.LIZIZ, "QuickShootRecordNextAction", "doGoNext voipCallHasAccept");
            return;
        }
        this.i.Zk1("QuickShootRecordNextAction", true);
        if (C701330RWe.LJJIJIIJI(this.f)) {
            C1015860cQv.LIZ(((C703930Rca) this.h).getCkCameraViewLikeFunction().getView(), "entrance_ecommerce_gift", "a1128.b27683.c9191.d77811", "0");
        }
        long j = this.i.a.b.i;
        long jLJFF = C0RE4.LJFF(this.f.U6);
        if ((C701330RWe.LJJIJIIJI(this.f) && j < 1000) || (jLJFF > 0 && j < jLJFF)) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            FragmentActivity fragmentActivity = this.b;
            if (jLJFF > 0) {
                String string2 = C2317371Fga.LIZ.getString(R.string.__res_0x7f1121f4);
                Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                string = String.format(string2, Arrays.copyOf(new Object[]{Long.valueOf(jLJFF / 1000)}, 1));
                Intrinsics.checkNotNullExpressionValue(string, "format(...)");
            } else {
                string = C2317371Fga.LIZ.getString(R.string.__res_0x7f1121f3);
                Intrinsics.checkNotNull(string);
            }
            CreativeStyleToastFactory.LIZJ(fragmentActivity, string);
            C0R50 c0r50 = new C0R50("do go next");
            c0r50.LIZ = 3;
            AwemeRecordControlComponent awemeRecordControlComponent = this.d;
            Intrinsics.checkNotNull(c0r50);
            awemeRecordControlComponent.iE0(c0r50);
            this.d.uO(true, false);
            this.i.Zk1("QuickShootRecordNextAction#isIMEcommerceStoryType", false);
            this.d.getClass();
            C1339120kqJ c1339120kqJ = C1339120kqJ.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("doGoNext recordLength:");
            sb.append(j);
            sb.append(" too short, reshoot");
            C1G59.LJIILJJIL(c1339120kqJ, "QuickShootRecordNextAction", StringBuilderCache.release(sb));
            return;
        }
        if (!Intrinsics.areEqual(event.LIZ, "quick_shoot_take_photo") && !Intrinsics.areEqual(event.LIZ, "quick_shoot_take_photo_overlap")) {
            z2 = false;
        } else {
            z2 = true;
        }
        boolean zLJJIIJ = C0RE4.LJJIIJ(this.f);
        if (z2 && zLJJIIJ) {
            LJIIIZ();
            this.c.D40();
            this.d.getClass();
            C1339120kqJ c1339120kqJ2 = C1339120kqJ.LIZIZ;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("doGoNext recordLength:");
            sb2.append(j);
            sb2.append(" too short, take photo");
            C1G59.LJIILJJIL(c1339120kqJ2, "QuickShootRecordNextAction", StringBuilderCache.release(sb2));
            return;
        }
        if (j < 1000 && LJII() != null) {
            if (zLJJIIJ) {
                InterfaceC699710RPy interfaceC699710RPyLJLIIIL = C2268221DjV.LIZ().LJLIIIL();
                ShortVideoContext shortVideoContext2 = this.f;
                InterfaceC688630Qt0 interfaceC688630Qt0LJII = LJII();
                Intrinsics.checkNotNull(interfaceC688630Qt0LJII);
                if (interfaceC699710RPyLJLIIIL.LJII(shortVideoContext2, interfaceC688630Qt0LJII.getCurrentEffect())) {
                    LJIIIZ();
                    this.c.D40();
                    this.d.getClass();
                    C1339120kqJ c1339120kqJ3 = C1339120kqJ.LIZIZ;
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("doGoNext recordLength:");
                    sb3.append(j);
                    sb3.append(" too short, not support photo");
                    C1G59.LJIILJJIL(c1339120kqJ3, "QuickShootRecordNextAction", StringBuilderCache.release(sb3));
                    return;
                }
            }
            CreativeStyleToastFactory.LIZJ(this.b, C2317371Fga.LIZ.getString(R.string.__res_0x7f1121f3));
            C0R50 c0r502 = new C0R50("do go next");
            c0r502.LIZ = 3;
            AwemeRecordControlComponent awemeRecordControlComponent2 = this.d;
            Intrinsics.checkNotNull(c0r502);
            awemeRecordControlComponent2.iE0(c0r502);
            this.d.uO(true, false);
            this.i.Zk1("QuickShootRecordNextAction#tooShort", false);
            this.d.getClass();
            C1339120kqJ c1339120kqJ4 = C1339120kqJ.LIZIZ;
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("doGoNext recordLength:");
            sb4.append(j);
            sb4.append(" too short");
            C1G59.LJIILJJIL(c1339120kqJ4, "QuickShootRecordNextAction", StringBuilderCache.release(sb4));
            return;
        }
        Iterator it = ((ArrayList) this.o).iterator();
        while (it.hasNext()) {
            InterfaceC694960R7r interfaceC694960R7r = (InterfaceC694960R7r) it.next();
            if (interfaceC694960R7r.LIZ(event)) {
                this.i.Zk1("QuickShootRecordNextAction#intercept", false);
                C1339120kqJ c1339120kqJ5 = C1339120kqJ.LIZIZ;
                StringBuilder sb5 = StringBuilderCache.get();
                sb5.append("doGoNext intercepted by ");
                sb5.append(interfaceC694960R7r.getClass().getName());
                C1G59.LJIILJJIL(c1339120kqJ5, "QuickShootRecordNextAction", StringBuilderCache.release(sb5));
                return;
            }
        }
        CreativeMonitorExperiment.LJII("tool_performance_record_next", new ALambdaS900S0100000_16(this, 885));
        this.l = System.currentTimeMillis();
        System.currentTimeMillis();
        C695260R8v c695260R8vLJJ = this.c.aE().LJJ();
        c695260R8vLJJ.LIZ = this.f.b.j.sv().getPath();
        c695260R8vLJJ.LIZIZ = this.f.b.j.M4().getPath();
        c695260R8vLJJ.LJ = this.c.l0().getMediaController();
        c695260R8vLJJ.LIZLLL = false;
        c695260R8vLJJ.LJI = true;
        c695260R8vLJJ.LJII = VEMem.getInstance().inLowMemMode();
        c695260R8vLJJ.LJFF = EnablePreReleaseGPUResource.enable();
        c695260R8vLJJ.LIZJ = C1280490jJk.LIZ(this.f.b.j.sv().getPath(), Integer.valueOf((int) this.f.b.i), Integer.valueOf(this.f.b.d), Integer.valueOf(this.f.b.e), null);
        C0R91 c0r91 = new C0R91() { // from class: X.0R8R
            @Override // X.C0R91
            public final void LIZ(int i, String str3, String str4, String str5) {
                C1339120kqJ c1339120kqJ6 = C1339120kqJ.LIZIZ;
                StringBuilder sb6 = StringBuilderCache.get();
                sb6.append("MultiEditLog: concat statusCode");
                sb6.append(i);
                C1G59.LJIILIIL(c1339120kqJ6, StringBuilderCache.release(sb6));
                C695040R7z c695040R7z = new C695040R7z(str3, str4, str5, i);
                QuickShootRecordNextAction quickShootRecordNextAction = this.LIZ;
                quickShootRecordNextAction.getClass();
                long jCurrentTimeMillis = System.currentTimeMillis();
                quickShootRecordNextAction.d.U.LIZ();
                Observable observableCreate = Observable.create(new AOSubscribeS767S0100000_16(quickShootRecordNextAction.f, 3));
                Intrinsics.checkNotNullExpressionValue(observableCreate, "create(...)");
                ShortVideoContext shortVideoContext3 = quickShootRecordNextAction.f;
                Intrinsics.checkNotNullExpressionValue(str5, "getMetadata(...)");
                Observable observableObserveOn = Observable.create(new AOSubscribeS52S1200000_16(shortVideoContext3, quickShootRecordNextAction, str5, 4)).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread());
                Intrinsics.checkNotNullExpressionValue(observableObserveOn, "observeOn(...)");
                Observable observableObserveOn2 = Observable.create(new AOSubscribeS365S0200000_16(c695040R7z, quickShootRecordNextAction, 6)).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread());
                Intrinsics.checkNotNullExpressionValue(observableObserveOn2, "observeOn(...)");
                Observable.zip(observableObserveOn2, observableCreate, observableObserveOn, new Function3() { // from class: X.1Des
                    @Override // io.reactivex.functions.Function3
                    public final Object apply(Object t1, Object t2, Object t3) {
                        Intrinsics.checkNotNullParameter(t1, "t1");
                        Intrinsics.checkNotNullParameter(t2, "t2");
                        Intrinsics.checkNotNullParameter(t3, "t3");
                        return new Triple(t1, t2, t3);
                    }
                }).map(new AFunctionS449S0100000_16((Function1) AFLambdaS371S0000000_16.get$arr$(396), 11)).subscribe(new AConsumerS103S0100000_16((Function1) new ALambdaS30S0200100_16(jCurrentTimeMillis, quickShootRecordNextAction, c695040R7z, 1), 64));
            }
        };
        Workspace workspace = this.f.b.j;
        Intrinsics.checkNotNullExpressionValue(workspace, "getWorkspace(...)");
        C1764500vuP c1764500vuP = this.B;
        if (c1764500vuP == null) {
            c1764500vuP = new C1764500vuP(new ASRecorderWorkspaceProvider(workspace));
            this.B = c1764500vuP;
        }
        c695260R8vLJJ.LIZ(c0r91, c1764500vuP, C701330RWe.LJJJJL(this.f));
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
    public final <VM1 extends JediViewModel<S1>, S1 extends State, VM2 extends JediViewModel<S2>, S2 extends State, VM3 extends JediViewModel<S3>, S3 extends State, R> R withState(VM1 vm1, VM2 vm2, VM3 vm3, kotlin.jvm.functions.Function3<? super S1, ? super S2, ? super S3, ? extends R> function3) {
        return (R) BaseJediView.DefaultImpls.LJIILLIIL(this, vm1, vm2, vm3, function3);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <M1 extends Middleware<S1, PROP1>, PROP1 extends State, S1 extends State, M2 extends Middleware<S2, PROP2>, PROP2 extends State, S2 extends State, M3 extends Middleware<S3, PROP3>, PROP3 extends State, S3 extends State, R> R withSubstate(Middleware<S1, PROP1> middleware, Middleware<S2, PROP2> middleware2, Middleware<S3, PROP3> middleware3, kotlin.jvm.functions.Function3<? super PROP1, ? super PROP2, ? super PROP3, ? extends R> function3) {
        return (R) BaseJediView.DefaultImpls.LJIJJLI(this, middleware, middleware2, middleware3, function3);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <S extends State, A> Disposable selectSubscribe(JediViewModel<S> jediViewModel, KProperty1<S, ? extends A> kProperty1, SubscriptionConfig<Tuple1<A>> subscriptionConfig, Function2<? super IdentitySubscriber, ? super A, Unit> function2) {
        return BaseJediView.DefaultImpls.LJ(this, jediViewModel, kProperty1, subscriptionConfig, function2);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <S extends State, A, B> Disposable selectSubscribe(JediViewModel<S> jediViewModel, KProperty1<S, ? extends A> kProperty1, KProperty1<S, ? extends B> kProperty12, SubscriptionConfig<Tuple2<A, B>> subscriptionConfig, kotlin.jvm.functions.Function3<? super IdentitySubscriber, ? super A, ? super B, Unit> function3) {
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
    public final <VM1 extends JediViewModel<S1>, S1 extends State, VM2 extends JediViewModel<S2>, S2 extends State, VM3 extends JediViewModel<S3>, S3 extends State, VM4 extends JediViewModel<S4>, S4 extends State, VM5 extends JediViewModel<S5>, S5 extends State, R> R withState(VM1 vm1, VM2 vm2, VM3 vm3, VM4 vm4, VM5 vm5, Function5<? super S1, ? super S2, ? super S3, ? super S4, ? super S5, ? extends R> function5) {
        return (R) BaseJediView.DefaultImpls.LJIILJJIL(this, vm1, vm2, vm3, vm4, vm5, function5);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <M1 extends Middleware<S1, PROP1>, PROP1 extends State, S1 extends State, M2 extends Middleware<S2, PROP2>, PROP2 extends State, S2 extends State, M3 extends Middleware<S3, PROP3>, PROP3 extends State, S3 extends State, M4 extends Middleware<S4, PROP4>, PROP4 extends State, S4 extends State, M5 extends Middleware<S5, PROP5>, PROP5 extends State, S5 extends State, R> R withSubstate(Middleware<S1, PROP1> middleware, Middleware<S2, PROP2> middleware2, Middleware<S3, PROP3> middleware3, Middleware<S4, PROP4> middleware4, Middleware<S5, PROP5> middleware5, Function5<? super PROP1, ? super PROP2, ? super PROP3, ? super PROP4, ? super PROP5, ? extends R> function5) {
        return (R) BaseJediView.DefaultImpls.LJIJI(this, middleware, middleware2, middleware3, middleware4, middleware5, function5);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <S extends State, A, B, C> Disposable selectSubscribe(JediViewModel<S> jediViewModel, KProperty1<S, ? extends A> kProperty1, KProperty1<S, ? extends B> kProperty12, KProperty1<S, ? extends C> kProperty13, SubscriptionConfig<Tuple3<A, B, C>> subscriptionConfig, Function4<? super IdentitySubscriber, ? super A, ? super B, ? super C, Unit> function4) {
        return BaseJediView.DefaultImpls.LJI(this, jediViewModel, kProperty1, kProperty12, kProperty13, subscriptionConfig, function4);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <S extends State, A, B, C, D> Disposable selectSubscribe(JediViewModel<S> jediViewModel, KProperty1<S, ? extends A> kProperty1, KProperty1<S, ? extends B> kProperty12, KProperty1<S, ? extends C> kProperty13, KProperty1<S, ? extends D> kProperty14, SubscriptionConfig<Tuple4<A, B, C, D>> subscriptionConfig, Function5<? super IdentitySubscriber, ? super A, ? super B, ? super C, ? super D, Unit> function5) {
        return BaseJediView.DefaultImpls.LJII(this, jediViewModel, kProperty1, kProperty12, kProperty13, kProperty14, subscriptionConfig, function5);
    }

    public QuickShootRecordNextAction(ObjectContainer diContainer, FragmentActivity activity, InterfaceC690560Qw7 cameraApiComponent, AwemeRecordControlComponent recordControlCoreComponent, C0R1F c0r1f, ShortVideoContext shortVideoContext, RecordStage stage) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(cameraApiComponent, "cameraApiComponent");
        Intrinsics.checkNotNullParameter(recordControlCoreComponent, "recordControlCoreComponent");
        Intrinsics.checkNotNullParameter(shortVideoContext, "shortVideoContext");
        Intrinsics.checkNotNullParameter(stage, "stage");
        this.a = diContainer;
        this.b = activity;
        this.c = cameraApiComponent;
        this.d = recordControlCoreComponent;
        this.e = c0r1f;
        this.f = shortVideoContext;
        this.g = stage;
        this.o = new ArrayList();
        this.p = C680170QfM.LIZIZ(diContainer, InterfaceC686860Qq9.class);
        this.q = C680170QfM.LIZIZ(diContainer, InterfaceC690940Qwj.class);
        this.r = C680170QfM.LIZIZ(diContainer, C0R23.class);
        this.s = C680170QfM.LIZIZ(diContainer, InterfaceC688630Qt0.class);
        this.f12874t = C680170QfM.LIZIZ(diContainer, AlbumPreMusicComponent.class);
        this.u = C680170QfM.LIZIZ(diContainer, InterfaceC685810QoS.class);
        this.v = C680170QfM.LIZIZ(diContainer, RecordRatioApiComponent.class);
        this.w = C680170QfM.LIZIZ(diContainer, InterfaceC694670R6o.class);
        this.x = C680170QfM.LIZ(diContainer, Intent.class);
        this.y = C680170QfM.LIZ(diContainer, LifecycleOwner.class);
        this.h = cameraApiComponent.Of1();
        this.i = (C694390R5m) C0R63.LIZJ(diContainer, activity).get(C694390R5m.class);
        this.f12873m = LJIIIIZZ();
        Lazy lazy = SCreationConfig.LIZ;
        if (!SCreationConfig.LIZ()) {
            AbstractC21647719h2.w.getClass();
            AbstractC21647719h2 abstractC21647719h2LIZ = C565630M0g.LIZ(activity);
            abstractC21647719h2LIZ.ul1(activity, new AObjectS73S0200000_16(this, abstractC21647719h2LIZ, 2));
        }
        this.A = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 916));
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <S extends State, A, B, C, D, E> Disposable selectSubscribe(JediViewModel<S> jediViewModel, KProperty1<S, ? extends A> kProperty1, KProperty1<S, ? extends B> kProperty12, KProperty1<S, ? extends C> kProperty13, KProperty1<S, ? extends D> kProperty14, KProperty1<S, ? extends E> kProperty15, SubscriptionConfig<Tuple5<A, B, C, D, E>> subscriptionConfig, Function6<? super IdentitySubscriber, ? super A, ? super B, ? super C, ? super D, ? super E, Unit> function6) {
        return BaseJediView.DefaultImpls.LJIIIIZZ(this, jediViewModel, kProperty1, kProperty12, kProperty13, kProperty14, kProperty15, subscriptionConfig, function6);
    }
}
