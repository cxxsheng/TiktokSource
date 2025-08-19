package com.ss.android.ugc.aweme.memories.cloudalbum.albumdetail.common.logic;

import X.C1883160yzn;
import X.C1DRD;
import X.C501180JeL;
import X.C527570Kfo;
import X.C527610Kfs;
import X.C527750Kg6;
import X.C528780Khl;
import X.C528790Khm;
import X.C528800Khn;
import X.C680150QfK;
import X.C680170QfM;
import X.C739390Ssg;
import X.InterfaceC383470Ety;
import X.InterfaceC428000Gjb;
import X.InterfaceC527650Kfw;
import X.InterfaceC527700Kg1;
import X.InterfaceC679930Qey;
import X.InterfaceC680210QfQ;
import Y.ACListenerS49S0100000_12;
import Y.ACListenerS540S0100000_12;
import android.app.Activity;
import android.content.DialogInterface;
import android.os.Build;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.FragmentActivity;
import bytedance.io.BdFileSystem;
import com.GlobalProxyLancet;
import com.bytedance.als.LogicComponent;
import com.bytedance.ies.ezpermission.core.PermissionResultListener;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.memories.cloudalbum.albumdetail.api.EcTaskStatus;
import com.ss.android.ugc.aweme.memories.cloudalbum.albumdetail.list.logic.EcAssetListViewModel;
import com.ss.android.ugc.aweme.memories.cloudalbum.foundation.CloudAlbumInnerService;
import com.ss.android.ugc.aweme.shortvideo.permission.CreativePermissionManager;
import com.ss.android.ugc.aweme.shortvideo.uikit.CreativeStyleProgressBuilder;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleDialogFactory;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleProgressFactory;
import com.ss.android.ugc.aweme.target.adapt.TargetSdkAdaptKt;
import com.ss.android.ugc.aweme.utils.NetworkUtils;
import com.ss.android.ugc.effectmanager.common.ConcurrentHashSet;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS309S0000000_12;
import kotlin.jvm.internal.ALambdaS132S0400000_12;
import kotlin.jvm.internal.ALambdaS843S0100000_12;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CompletableJob;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;
import kotlinx.coroutines.sync.Mutex;
import kotlinx.coroutines.sync.MutexKt;

/* loaded from: classes5.dex */
public final class EcAssetDownloadComponent extends LogicComponent<InterfaceC527700Kg1> implements InterfaceC527700Kg1, InterfaceC680210QfQ, CoroutineScope {

    /* renamed from: t, reason: collision with root package name */
    public static final /* synthetic */ KProperty<Object>[] f11196t;
    public final ObjectContainer a;
    public final CompletableJob b;
    public final EcAssetDownloadComponent c;
    public final Activity d;
    public final C680150QfK e;
    public final C680150QfK f;
    public final Lazy g;
    public EcTaskStatus h;
    public volatile boolean i;
    public final ConcurrentHashSet<String> j;
    public final List<C528800Khn> k;
    public final Mutex l;

    /* renamed from: m, reason: collision with root package name */
    public Job f11197m;
    public InterfaceC679930Qey n;
    public InterfaceC428000Gjb o;
    public InterfaceC428000Gjb p;
    public C527610Kfs q;
    public C527570Kfo r;
    public List<C528800Khn> s;

    @Override // X.InterfaceC527700Kg1
    public final EcTaskStatus currentStatus() {
        return this.h;
    }

    @Override // com.bytedance.als.LogicComponent
    public final InterfaceC383470Ety getApiComponent() {
        return this.c;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    @Override // X.InterfaceC527700Kg1
    public final boolean WN() {
        InterfaceC428000Gjb interfaceC428000Gjb = this.p;
        if (interfaceC428000Gjb == null || !interfaceC428000Gjb.isShowing()) {
            return false;
        }
        return true;
    }

    @Override // kotlinx.coroutines.CoroutineScope
    public final CoroutineContext getCoroutineContext() {
        return Dispatchers.getMain().plus(this.b);
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onDestroy() {
        super.onDestroy();
        Job.DefaultImpls.cancel$default((Job) this.b, (CancellationException) null, 1, (Object) null);
        C527750Kg6.LIZ = false;
    }

    @Override // X.InterfaceC527700Kg1
    public final void retry() {
        List<C528800Khn> list = this.s;
        if (list != null) {
            s70(list, new C527610Kfs(125), null);
        }
    }

    @Override // X.InterfaceC527700Kg1
    public final boolean P6() {
        if (!this.i) {
            C527610Kfs c527610Kfs = this.q;
            if (c527610Kfs != null) {
                Intrinsics.checkNotNull(c527610Kfs);
                if (!c527610Kfs.LIZIZ) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC527700Kg1
    public final void cancel() {
        u0();
        BuildersKt__Builders_commonKt.launch$default(this, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookDefault(), null, new AnonymousClass1(null), 2, null);
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onCreate() {
        super.onCreate();
        this.r = new C527570Kfo(((C528790Khm) this.e.getValue(this, f11196t[0])).LIZIZ, "pure-download");
        this.h = EcTaskStatus.IDLE;
    }

    @Override // X.InterfaceC527700Kg1
    public final void pause() {
        this.h = EcTaskStatus.IDLE;
        InterfaceC428000Gjb interfaceC428000Gjb = this.o;
        if (interfaceC428000Gjb != null) {
            interfaceC428000Gjb.dismiss();
        }
        BuildersKt__Builders_commonKt.launch$default(this, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookDefault(), null, new C2432241(null), 2, null);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(EcAssetDownloadComponent.class, "alumDetailParams", "getAlumDetailParams()Lcom/ss/android/ugc/aweme/memories/cloudalbum/albumdetail/common/model/EcAlbumDetailModel;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(EcAssetDownloadComponent.class, "albumDetailViewModel", "getAlbumDetailViewModel()Lcom/ss/android/ugc/aweme/memories/cloudalbum/albumdetail/list/logic/EcAssetListViewModel;", 0);
        Reflection.property1(propertyReference1Impl2);
        f11196t = new KProperty[]{propertyReference1Impl, propertyReference1Impl2};
    }

    public final void u0() {
        Job job;
        this.s = null;
        this.h = EcTaskStatus.IDLE;
        InterfaceC679930Qey interfaceC679930Qey = this.n;
        if (interfaceC679930Qey != null) {
            interfaceC679930Qey.dismiss();
        }
        InterfaceC428000Gjb interfaceC428000Gjb = this.o;
        if (interfaceC428000Gjb != null) {
            interfaceC428000Gjb.dismiss();
        }
        C527610Kfs c527610Kfs = this.q;
        if (c527610Kfs != null && c527610Kfs.LJFF) {
            ((EcAssetListViewModel) this.f.getValue(this, f11196t[1])).al1();
        }
        this.n = null;
        this.o = null;
        Job job2 = this.f11197m;
        if (job2 != null && job2.isActive() && (job = this.f11197m) != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.memories.cloudalbum.albumdetail.common.logic.EcAssetDownloadComponent$cancel$1", f = "EcAssetDownloadComponent.kt", i = {}, l = {167}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.memories.cloudalbum.albumdetail.common.logic.EcAssetDownloadComponent$cancel$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public int label;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return EcAssetDownloadComponent.this.new AnonymousClass1(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i == 1) {
                    ResultKt.throwOnFailure(obj);
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } else {
                ResultKt.throwOnFailure(obj);
                CloudAlbumInnerService cloudAlbumInnerService = (CloudAlbumInnerService) EcAssetDownloadComponent.this.g.getValue();
                EcAssetDownloadComponent ecAssetDownloadComponent = EcAssetDownloadComponent.this;
                long j = ((C528790Khm) ecAssetDownloadComponent.e.getValue(ecAssetDownloadComponent, EcAssetDownloadComponent.f11196t[0])).LIZIZ;
                this.label = 1;
                if (cloudAlbumInnerService.LJIIJJI(j, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return Unit.INSTANCE;
        }
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.memories.cloudalbum.albumdetail.common.logic.EcAssetDownloadComponent$pause$1", f = "EcAssetDownloadComponent.kt", i = {}, l = {153}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.memories.cloudalbum.albumdetail.common.logic.EcAssetDownloadComponent$pause$1, reason: invalid class name and case insensitive filesystem */
    public static final class C2432241 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public int label;

        public C2432241(Continuation<? super C2432241> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return EcAssetDownloadComponent.this.new C2432241(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i == 1) {
                    ResultKt.throwOnFailure(obj);
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } else {
                ResultKt.throwOnFailure(obj);
                CloudAlbumInnerService cloudAlbumInnerService = (CloudAlbumInnerService) EcAssetDownloadComponent.this.g.getValue();
                this.label = 1;
                if (cloudAlbumInnerService.LJJIIZI(this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return Unit.INSTANCE;
        }
    }

    public EcAssetDownloadComponent(ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.b = SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null);
        this.c = this;
        this.d = (Activity) diContainer.LJII(null, Activity.class);
        this.e = C680170QfM.LIZ(diContainer, C528790Khm.class);
        this.f = C680170QfM.LIZ(diContainer, EcAssetListViewModel.class);
        this.g = LazyKt__LazyJVMKt.lazy(AFLambdaS309S0000000_12.get$arr$(292));
        this.h = EcTaskStatus.IDLE;
        this.j = new ConcurrentHashSet<>();
        this.k = new ArrayList();
        this.l = MutexKt.Mutex$default(false, 1, null);
    }

    @Override // X.InterfaceC527700Kg1
    public final void Qt(Function0<Unit> onGranted) {
        String[] strArr;
        Intrinsics.checkNotNullParameter(onGranted, "onGranted");
        if (Build.VERSION.SDK_INT >= 30) {
            onGranted.invoke();
            return;
        }
        Object value = this.g.getValue();
        final Activity activity = this.d;
        final ALambdaS843S0100000_12 aLambdaS843S0100000_12 = new ALambdaS843S0100000_12(onGranted, (Function0<Unit>) 181);
        value.getClass();
        Intrinsics.checkNotNullParameter(activity, "activity");
        if (CreativePermissionManager.LJIIJJI(19, activity)) {
            aLambdaS843S0100000_12.invoke();
            return;
        }
        if (TargetSdkAdaptKt.needAdaptToTarget34()) {
            strArr = new String[]{"android.permission.READ_MEDIA_IMAGES", "android.permission.READ_MEDIA_VIDEO", "android.permission.READ_MEDIA_VISUAL_USER_SELECTED"};
        } else if (TargetSdkAdaptKt.needAdaptToTarget33()) {
            strArr = new String[]{"android.permission.READ_MEDIA_IMAGES", "android.permission.READ_MEDIA_VIDEO"};
        } else {
            strArr = new String[]{"android.permission.READ_EXTERNAL_STORAGE"};
        }
        CreativePermissionManager.LJJI((FragmentActivity) activity, strArr, 19, new PermissionResultListener() { // from class: X.0Kfu
            @Override // com.bytedance.ies.ezpermission.core.PermissionResultListener
            public final void onResult(boolean z, List<String> grantedList, List<String> deniedList) {
                String str;
                Intrinsics.checkNotNullParameter(grantedList, "grantedList");
                Intrinsics.checkNotNullParameter(deniedList, "deniedList");
                if (grantedList.isEmpty() && deniedList.isEmpty()) {
                    return;
                }
                if (!TargetSdkAdaptKt.needAdaptToTarget34() ? z : ContextCompat.checkSelfPermission(activity, "android.permission.READ_MEDIA_VISUAL_USER_SELECTED") == 0) {
                    aLambdaS843S0100000_12.invoke();
                    return;
                }
                if (TargetSdkAdaptKt.needAdaptToTarget33()) {
                    str = "android.permission.READ_MEDIA_VIDEO";
                } else {
                    str = "android.permission.READ_EXTERNAL_STORAGE";
                }
                if (CreativePermissionManager.LJJIII(activity, str)) {
                    return;
                }
                Activity activity2 = activity;
                C1DRD c1drd = new C1DRD();
                Activity activity3 = activity;
                c1drd.LIZ.LIZ = activity3.getString(R.string.__res_0x7f1114f5);
                c1drd.LIZIZ(activity3.getString(R.string.__res_0x7f1114f3), new ACListenerS540S0100000_12(activity3, 25));
                c1drd.LIZ(activity3.getString(R.string.__res_0x7f1114f2), new DialogInterface.OnClickListener() { // from class: X.0Kfz
                    @Override // android.content.DialogInterface.OnClickListener
                    public final void onClick(DialogInterface dialogInterface, int i) {
                    }
                });
                CreativeStyleDialogFactory.LIZ(activity2, 1010, c1drd).show();
            }
        });
    }

    public final void t0(List<C528800Khn> list, C527610Kfs c527610Kfs, InterfaceC527650Kfw interfaceC527650Kfw) {
        this.h = EcTaskStatus.RUNNING;
        if (c527610Kfs.LIZJ) {
            InterfaceC679930Qey interfaceC679930Qey = this.n;
            if (interfaceC679930Qey != null) {
                interfaceC679930Qey.dismiss();
            }
            Activity activity = this.d;
            CreativeStyleProgressBuilder creativeStyleProgressBuilder = new CreativeStyleProgressBuilder();
            creativeStyleProgressBuilder.LIZ.LIZJ = C739390Ssg.LIZJ(R.string.__res_0x7f1114f9);
            creativeStyleProgressBuilder.LIZ(CreativeStyleProgressBuilder.CancelType.VISIBLE);
            C1883160yzn c1883160yzn = creativeStyleProgressBuilder.LIZ;
            c1883160yzn.LIZIZ = true;
            c1883160yzn.LJII = new ACListenerS49S0100000_12(this, 35);
            InterfaceC679930Qey interfaceC679930QeyLIZ = CreativeStyleProgressFactory.LIZ(activity, 1514, creativeStyleProgressBuilder);
            interfaceC679930QeyLIZ.show();
            this.n = interfaceC679930QeyLIZ;
        }
        this.f11197m = BuildersKt__Builders_commonKt.launch$default(this, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookDefault(), null, new EcAssetDownloadComponent$downloadBiz$1(this, list, c527610Kfs, interfaceC527650Kfw, null), 2, null);
    }

    @Override // X.InterfaceC527700Kg1
    public final void s70(List<C528800Khn> downloadList, C527610Kfs config, InterfaceC527650Kfw interfaceC527650Kfw) {
        long jLongValue;
        Job job;
        C527570Kfo c527570Kfo;
        Intrinsics.checkNotNullParameter(downloadList, "downloadList");
        Intrinsics.checkNotNullParameter(config, "config");
        this.s = downloadList;
        C527570Kfo c527570Kfo2 = this.r;
        if (c527570Kfo2 != null) {
            c527570Kfo2.LIZJ.clear();
            c527570Kfo2.LIZLLL.clear();
        }
        this.q = config;
        String str = config.LIZ;
        if (str != null && str.length() != 0 && (c527570Kfo = this.r) != null) {
            c527570Kfo.LIZIZ = config.LIZ;
        }
        Job job2 = this.f11197m;
        if (job2 != null && job2.isActive() && (job = this.f11197m) != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        this.j.clear();
        ((ArrayList) this.k).clear();
        ((ArrayList) this.k).addAll(downloadList);
        long j = 0;
        for (C528800Khn c528800Khn : downloadList) {
            C528780Khl c528780Khl = c528800Khn.LIZ;
            if (c528780Khl != null && c528780Khl.LJFF()) {
                Long size = c528800Khn.LIZ.LIZ.getSize();
                if (size != null) {
                    jLongValue = size.longValue();
                } else {
                    jLongValue = 0;
                }
                j += jLongValue;
            }
        }
        long jLJII = BdFileSystem.LJII(this.d);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[download] totalSize = ");
        sb.append(j);
        sb.append(", availableSpace = ");
        sb.append(jLJII);
        C501180JeL.LIZ(StringBuilderCache.release(sb));
        if (jLJII < j) {
            if (config.LIZJ) {
                Activity activity = this.d;
                Intrinsics.checkNotNullParameter(activity, "<this>");
                C1DRD c1drd = new C1DRD();
                c1drd.LIZ.LIZIZ = activity.getString(R.string.__res_0x7f1114fc);
                c1drd.LIZ.LIZ = activity.getString(R.string.__res_0x7f1114fb);
                c1drd.LIZIZ(activity.getString(R.string.__res_0x7f111546), new DialogInterface.OnClickListener() { // from class: X.0Kfx
                    @Override // android.content.DialogInterface.OnClickListener
                    public final void onClick(DialogInterface dialogInterface, int i) {
                    }
                });
                CreativeStyleDialogFactory.LIZ(activity, 1004, c1drd).show();
            }
            if (interfaceC527650Kfw != null) {
                String string = this.d.getString(R.string.__res_0x7f111554);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                interfaceC527650Kfw.LIZ(20113, string, CollectionsKt__CollectionsKt.emptyList());
                return;
            }
            return;
        }
        if (NetworkUtils.LIZLLL(this.d) && !this.i && config.LIZJ) {
            C527750Kg6.LIZ(this.d, new ALambdaS132S0400000_12(this, (EcAssetDownloadComponent) downloadList, (List<C528800Khn>) config, (C527610Kfs) interfaceC527650Kfw, (InterfaceC527650Kfw) 12), AFLambdaS309S0000000_12.get$arr$(293));
        } else {
            t0(downloadList, config, interfaceC527650Kfw);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0033 A[PHI: r1
      0x0033: PHI (r1v2 int) = (r1v0 int), (r1v3 int) binds: [B:17:0x003a, B:12:0x0031] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void s0(X.C527610Kfs r9, java.util.List<X.C528800Khn> r10, X.InterfaceC527650Kfw r11, cn.ever.cloud.sdk.entity.EcTaskItem r12, java.util.List<java.lang.String> r13) {
        /*
            r8 = this;
            boolean r0 = r9.LIZLLL
            if (r0 == 0) goto L1f
            java.lang.String r1 = r9.LIZ
            boolean r2 = r9.LIZIZ
            boolean r3 = r9.LIZJ
            r4 = 0
            boolean r5 = r9.LJ
            boolean r6 = r9.LJFF
            java.io.File r7 = r9.LJI
            java.lang.String r0 = "saveDir"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            X.0Kfs r0 = new X.0Kfs
            r0.<init>(r1, r2, r3, r4, r5, r6, r7)
            r8.s70(r10, r0, r11)
        L1e:
            return
        L1f:
            if (r11 == 0) goto L1e
            if (r12 == 0) goto L39
            java.lang.Integer r0 = r12.getErrCode()
            if (r0 == 0) goto L39
            int r1 = r0.intValue()
        L2d:
            java.lang.String r0 = r12.getErrMsg()
            if (r0 != 0) goto L35
        L33:
            java.lang.String r0 = ""
        L35:
            r11.LIZ(r1, r0, r13)
            return
        L39:
            r1 = 0
            if (r12 == 0) goto L33
            goto L2d
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.memories.cloudalbum.albumdetail.common.logic.EcAssetDownloadComponent.s0(X.0Kfs, java.util.List, X.0Kfw, cn.ever.cloud.sdk.entity.EcTaskItem, java.util.List):void");
    }
}
