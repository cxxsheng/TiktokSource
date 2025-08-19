package com.ss.android.ugc.aweme.album.ilasdk;

import X.C098A;
import X.C0QZ6;
import X.C1776050wD2;
import X.C1776240wDL;
import X.C1867690yaq;
import X.C676460QYn;
import X.C676560QYx;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ilasdk.internal.ILASDKImpl;
import com.bytedance.ilasdk.jni.Asset;
import com.bytedance.ilasdk.jni.AssetVector;
import com.bytedance.ilasdk.jni.Scan;
import com.bytedance.ilasdk.jni.ScanResult;
import com.bytedance.ilasdk.jni.ScanScene;
import com.bytedance.ilasdk.jni.Search;
import com.bytedance.ilasdk.jni.StringIntMap;
import com.bytedance.ilasdk.jni.StringVector;
import com.bytedance.jedi.arch.JediUnitEvent;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.album.als.search.authority.AlbumAuthorityDataCenter;
import com.ss.android.ugc.aweme.album.ilasdk.callback.ILAScanObserver;
import com.ss.android.ugc.aweme.album.model.MyMediaModel;
import com.ss.android.ugc.aweme.album.settings.AlbumSearchOptimizeExp;
import com.ss.android.ugc.aweme.property.AlbumSearchConfig;
import java.util.List;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.KotlinNothingValueException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.SharedFlow;

@DebugMetadata(c = "com.ss.android.ugc.aweme.album.ilasdk.ILASDKExt$startScan$1", f = "ILASDKExt.kt", i = {}, l = {157}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes45.dex */
public final class ILASDKExt$startScan$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ List<MyMediaModel> $allMedia;
    public final /* synthetic */ Function1<Long, Asset> $assetProvider;
    public final /* synthetic */ C676460QYn $innerCallback;
    public final /* synthetic */ boolean $isAllMediaLoaded;
    public final /* synthetic */ Ref.ObjectRef<Job> $scanJob;
    public final /* synthetic */ ILAScanObserver $scanObserver;
    public final /* synthetic */ String $sessionID;
    public final /* synthetic */ Ref.ObjectRef<String> $taskIDRef;
    public final /* synthetic */ SharedFlow<JediUnitEvent> $triggerEvent;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ILASDKExt$startScan$1(String str, SharedFlow<JediUnitEvent> sharedFlow, C676460QYn c676460QYn, List<MyMediaModel> list, Function1<? super Long, ? extends Asset> function1, Ref.ObjectRef<String> objectRef, ILAScanObserver iLAScanObserver, Ref.ObjectRef<Job> objectRef2, boolean z, Continuation<? super ILASDKExt$startScan$1> continuation) {
        super(2, continuation);
        this.$sessionID = str;
        this.$triggerEvent = sharedFlow;
        this.$innerCallback = c676460QYn;
        this.$allMedia = list;
        this.$assetProvider = function1;
        this.$taskIDRef = objectRef;
        this.$scanObserver = iLAScanObserver;
        this.$scanJob = objectRef2;
        this.$isAllMediaLoaded = z;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ILASDKExt$startScan$1(this.$sessionID, this.$triggerEvent, this.$innerCallback, this.$allMedia, this.$assetProvider, this.$taskIDRef, this.$scanObserver, this.$scanJob, this.$isAllMediaLoaded, continuation);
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
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        } else {
            ResultKt.throwOnFailure(obj);
            final C676460QYn c676460QYn = this.$innerCallback;
            final List<MyMediaModel> list = this.$allMedia;
            final Function1<Long, Asset> function1 = this.$assetProvider;
            final Ref.ObjectRef<String> objectRef = this.$taskIDRef;
            final ILAScanObserver iLAScanObserver = this.$scanObserver;
            final Ref.ObjectRef<Job> objectRef2 = this.$scanJob;
            final boolean z = this.$isAllMediaLoaded;
            Function1<JediUnitEvent, Unit> function12 = new Function1<JediUnitEvent, Unit>() { // from class: com.ss.android.ugc.aweme.album.ilasdk.ILASDKExt$startScan$1$collector$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    super(1);
                }

                /* JADX WARN: Type inference failed for: r0v17, types: [T, java.lang.String] */
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(JediUnitEvent jediUnitEvent) {
                    Intrinsics.checkNotNullParameter(jediUnitEvent, "<unused var>");
                    C1776240wDL c1776240wDL = C1776240wDL.LIZJ;
                    c1776240wDL.LJIIJ("[ILASDKExt:startScan] collect event.");
                    final C676460QYn c676460QYn2 = c676460QYn;
                    C676560QYx c676560QYx = new C676560QYx() { // from class: X.0QYw
                        @Override // X.C676560QYx, X.AbstractC1867680yap
                        public final void LIZ(int i2, int i3, int i4, Asset asset, ScanResult scanResult, boolean z2, boolean z3) {
                            super.LIZ(i2, i3, i4, asset, scanResult, z2, z3);
                            LJ(i2, i3, i4, asset, scanResult, z2, z3);
                        }
                    };
                    final C676460QYn c676460QYn3 = c676460QYn;
                    C0QZ6 c0qz6 = new C0QZ6() { // from class: X.0QYv
                        @Override // X.C0QZ6, X.AbstractC1867800yb1
                        public final void LIZ(int i2, StringVector result, StringIntMap failed) {
                            Intrinsics.checkNotNullParameter(result, "result");
                            Intrinsics.checkNotNullParameter(failed, "failed");
                            super.LIZ(i2, result, failed);
                            LIZIZ(i2, result, failed);
                        }
                    };
                    c1776240wDL.LJIIJ("[ILASDKExt:startScan] collector do start scan.");
                    LIZLLL();
                    ILASDKImpl iLASDKImpl = C1776050wD2.LIZ;
                    iLASDKImpl.getClass();
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    AssetVector assetVectorLIZIZ = ILASDKExt.LIZIZ(list, function1);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("[ILASDKExt:startScan] trans mediaModel to asset cost:");
                    sb.append(System.currentTimeMillis() - jCurrentTimeMillis);
                    sb.append(" ms. assets size:");
                    sb.append(assetVectorLIZIZ.size());
                    sb.append(". ");
                    StringBuilderCache.release(sb);
                    c1776240wDL.LIZJ();
                    Integer numLIZ = ILAScanRepo.LIZ();
                    if (numLIZ != null) {
                        int iIntValue = numLIZ.intValue();
                        Scan scan = ILASDKImpl.LJIIIIZZ;
                        if (scan != null) {
                            scan.UpdateScanAssetTotal(iIntValue);
                        } else {
                            "Required value was null.".toString();
                            throw new IllegalStateException("Required value was null.");
                        }
                    }
                    Ref.ObjectRef<String> objectRef3 = objectRef;
                    C1867690yaq c1867690yaq = new C1867690yaq(ScanScene.ScanSceneAlbum);
                    boolean z2 = true;
                    if (ABManager.getInstance().getIntValue(true, "ila_album_scan_skip_optimize", 31744, 0) == 1) {
                        c1867690yaq.setSkip_scan_asset_(true);
                    }
                    objectRef3.element = iLASDKImpl.LIZJ(assetVectorLIZIZ, c1867690yaq, c676560QYx, c0qz6);
                    iLAScanObserver.LIZJ();
                    Job job = objectRef2.element;
                    if (job != null) {
                        Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
                    }
                    if (AlbumAuthorityDataCenter.LIZ() && AlbumSearchConfig.LIZ().LIZJ()) {
                        if ((((Number) AlbumSearchOptimizeExp.LIZ.getValue()).intValue() & 1) == 0) {
                            z2 = false;
                        }
                        if (z2) {
                            if (z) {
                                Search search = ILASDKImpl.LJIIIZ;
                                if (search != null) {
                                    search.PrepareSearchEnvironment(assetVectorLIZIZ);
                                } else {
                                    "Required value was null.".toString();
                                    throw new IllegalStateException("Required value was null.");
                                }
                            }
                        } else {
                            Search search2 = ILASDKImpl.LJIIIZ;
                            if (search2 != null) {
                                search2.PrepareSearchEnvironment(assetVectorLIZIZ);
                            } else {
                                "Required value was null.".toString();
                                throw new IllegalStateException("Required value was null.");
                            }
                        }
                    }
                    return Unit.INSTANCE;
                }
            };
            ((ConcurrentHashMap) ILASDKExt.LIZIZ.getValue()).put(this.$sessionID, function12);
            SharedFlow<JediUnitEvent> sharedFlow = this.$triggerEvent;
            C098A c098a = new C098A(function12);
            this.label = 1;
            if (sharedFlow.collect(c098a, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        throw new KotlinNothingValueException();
    }

    public static final /* synthetic */ Object invokeSuspend$suspendConversion0(Function1 function1, JediUnitEvent jediUnitEvent, Continuation continuation) {
        function1.invoke(jediUnitEvent);
        return Unit.INSTANCE;
    }
}
