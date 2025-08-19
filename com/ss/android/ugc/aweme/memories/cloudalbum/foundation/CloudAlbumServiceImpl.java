package com.ss.android.ugc.aweme.memories.cloudalbum.foundation;

import X.C0HQ8;
import X.C0LAZ;
import X.C2268221DjV;
import X.C501180JeL;
import X.C528850Khs;
import X.C528860Kht;
import X.C540160L0h;
import X.C541790L6o;
import X.InterfaceC497690JWy;
import X.InterfaceC541800L6p;
import X.InterfaceC765020Tsv;
import Y.AActionS576S0100000_12;
import Y.AConsumerS99S0100000_12;
import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import cn.ever.cloud.sdk.EverCloudSdk;
import cn.ever.cloud.sdk.entity.EcTask;
import cn.ever.cloud.sdk.exception.EcException;
import com.GlobalProxyLancet;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.memories.cloudalbum.foundation.CloudAlbumServiceImpl$getAlbumStatus$1$1$1;
import com.ss.android.ugc.aweme.memories.cloudalbum.foundation.model.EcTokenBean;
import com.ss.android.ugc.aweme.memories.cloudalbum.foundation.model.EcTokenRequest;
import com.ss.android.ugc.aweme.memories.cloudalbum.foundation.ui.CloudAlbumPermissionDialogV2;
import com.ss.android.ugc.aweme.memories.cloudalbum.foundation.ui.CloudAlbumSettingsDialog;
import com.ss.android.ugc.aweme.memories.cloudalbum.foundation.ui.EverphotoAuthRequestDialog;
import com.ss.android.ugc.aweme.memories.cloudalbum.mediachoose.EcMediaChooseActivity;
import com.ss.android.ugc.aweme.memories.cloudalbum.utils.EcMob;
import com.ss.android.ugc.aweme.memories.cloudalbum.utils.flowerloader.FlowerLoader;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.services.social.memories.cloudalbum.AlbumFlag;
import com.ss.android.ugc.aweme.services.social.memories.cloudalbum.CloudAlbumUploadStatus;
import com.ss.android.ugc.aweme.services.social.memories.cloudalbum.Flower;
import com.ss.android.ugc.aweme.services.social.memories.cloudalbum.ICloudAlbumPermissionCallback;
import com.ss.android.ugc.aweme.services.social.memories.cloudalbum.ICloudAlbumService;
import com.ss.android.ugc.aweme.services.social.memories.cloudalbum.ICloudAlbumSettingsCallback;
import com.ss.android.ugc.aweme.services.social.memories.cloudalbum.ICloudAlbumUploadCallback;
import com.ss.android.ugc.aweme.services.social.memories.cloudalbum.UploadErr;
import com.ss.android.ugc.aweme.services.social.memories.cloudalbum.model.EcAlbumDetailConfig;
import com.ss.android.ugc.aweme.services.social.memories.cloudalbum.model.EcMediaModel;
import com.ss.android.ugc.aweme.services.social.memories.cloudalbum.model.EcState;
import com.ss.android.ugc.aweme.services.social.memories.cloudalbum.model.EnterFrom;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import io.reactivex.Completable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS309S0000000_12;
import kotlin.jvm.internal.AFLambdaS365S0000000_12;
import kotlin.jvm.internal.ALambdaS141S1200000_12;
import kotlin.jvm.internal.ALambdaS188S1100000_12;
import kotlin.jvm.internal.ALambdaS235S0300000_12;
import kotlin.jvm.internal.ALambdaS843S0100000_12;
import kotlin.jvm.internal.ALambdaS888S0100000_4;
import kotlin.jvm.internal.ALambdaS896S0100000_12;
import kotlin.jvm.internal.ALambdaS94S1200000_12;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.GlobalScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.sync.Mutex;
import kotlinx.coroutines.sync.MutexKt;

/* loaded from: classes5.dex */
public final class CloudAlbumServiceImpl implements ICloudAlbumService {
    public static EverCloudSdk LJI;
    public volatile long LJ;
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS309S0000000_12.get$arr$(303));
    public final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS309S0000000_12.get$arr$(301));
    public final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS309S0000000_12.get$arr$(302));
    public final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS309S0000000_12.get$arr$(304));
    public final Mutex LJFF = MutexKt.Mutex$default(false, 1, null);

    @DebugMetadata(c = "com.ss.android.ugc.aweme.memories.cloudalbum.foundation.CloudAlbumServiceImpl", f = "CloudAlbumServiceImpl.kt", i = {}, l = {294}, m = "getAlbums", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.memories.cloudalbum.foundation.CloudAlbumServiceImpl$getAlbums$1, reason: invalid class name and case insensitive filesystem */
    public static final class C2432271 extends ContinuationImpl {
        public int label;
        public /* synthetic */ Object result;

        public C2432271(Continuation<? super C2432271> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return CloudAlbumServiceImpl.this.getAlbums(null, 0, this);
        }
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.memories.cloudalbum.foundation.CloudAlbumServiceImpl", f = "CloudAlbumServiceImpl.kt", i = {0, 0, 1, 1, 2, 2}, l = {888, 352, 442}, m = "initAlbumSdk", n = {"this", "$this$withLock_u24default$iv", "this", "$this$withLock_u24default$iv", "this", "$this$withLock_u24default$iv"}, s = {"L$0", "L$1", "L$0", "L$1", "L$0", "L$1"})
    /* renamed from: com.ss.android.ugc.aweme.memories.cloudalbum.foundation.CloudAlbumServiceImpl$initAlbumSdk$1, reason: invalid class name and case insensitive filesystem */
    public static final class C2432281 extends ContinuationImpl {
        public Object L$0;
        public Object L$1;
        public int label;
        public /* synthetic */ Object result;

        public C2432281(Continuation<? super C2432281> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return CloudAlbumServiceImpl.this.initAlbumSdk(this);
        }
    }

    public final Keva LIZLLL() {
        return (Keva) this.LIZ.getValue();
    }

    @Override // com.ss.android.ugc.aweme.services.social.memories.cloudalbum.ICloudAlbumService
    public final int getEverphotoAuthVersion() {
        String strLIZIZ = LIZIZ();
        if (strLIZIZ == null) {
            return 0;
        }
        return LIZJ(strLIZIZ);
    }

    public final String LIZIZ() {
        InterfaceC497690JWy accountService;
        User curUser;
        InterfaceC765020Tsv interfaceC765020TsvLIZ = C2268221DjV.LIZ();
        if (interfaceC765020TsvLIZ != null && (accountService = interfaceC765020TsvLIZ.getAccountService()) != null && (curUser = accountService.getCurUser()) != null) {
            return curUser.getSecUid();
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.services.social.memories.cloudalbum.ICloudAlbumService
    public final synchronized void clear() {
        C501180JeL.LIZ("[clear:] destroy everCloud and set it to null");
        EverCloudSdk everCloudSdk = LJI;
        if (everCloudSdk != null) {
            everCloudSdk.destroy();
        }
        LJI = null;
        CloudAlbumInnerService.LJII.LJJIFFI(null);
    }

    @Override // com.ss.android.ugc.aweme.services.social.memories.cloudalbum.ICloudAlbumService
    public final boolean isExperimentOn() {
        C501180JeL.LIZ("CloudAlbumServiceImpl [isExperimentOn]");
        return ABManager.getInstance().getBooleanValue(true, "creation_cloud_album_enabled", 31744, false);
    }

    @Override // com.ss.android.ugc.aweme.services.social.memories.cloudalbum.ICloudAlbumService
    public final int checkUploadStatus() {
        Keva kevaLIZLLL = LIZLLL();
        if (kevaLIZLLL != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("cloud_album_upload_succeed_");
            String strLIZIZ = LIZIZ();
            if (strLIZIZ == null) {
                strLIZIZ = "";
            }
            sb.append(strLIZIZ);
            return kevaLIZLLL.getInt(StringBuilderCache.release(sb), 0);
        }
        return CloudAlbumUploadStatus.Never.INSTANCE.getValue();
    }

    @Override // com.ss.android.ugc.aweme.services.social.memories.cloudalbum.ICloudAlbumService
    public final void clearCloudAlbumSetting() {
        String strLIZIZ = LIZIZ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CloudAlbumServiceImpl [clearCloudAlbumSetting] for ");
        sb.append(strLIZIZ);
        C501180JeL.LIZ(StringBuilderCache.release(sb));
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("cloud_album_setting_of_");
        if (strLIZIZ == null) {
            strLIZIZ = "";
        }
        sb2.append(strLIZIZ);
        String strRelease = StringBuilderCache.release(sb2);
        Keva kevaLIZLLL = LIZLLL();
        if (kevaLIZLLL != null) {
            kevaLIZLLL.erase(strRelease);
        }
    }

    @Override // com.ss.android.ugc.aweme.services.social.memories.cloudalbum.ICloudAlbumService
    public final void cleanData() {
        String str;
        storeUploadSucceed(CloudAlbumUploadStatus.Never.INSTANCE.getValue());
        C0HQ8.LJII((String) this.LIZIZ.getValue());
        C0HQ8.LJII((String) this.LIZJ.getValue());
        String strLIZIZ = LIZIZ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("cloud_album_token_of");
        if (strLIZIZ == null) {
            str = "";
        } else {
            str = strLIZIZ;
        }
        sb.append(str);
        String strRelease = StringBuilderCache.release(sb);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("cloud_album_epuid_of");
        if (strLIZIZ == null) {
            strLIZIZ = "";
        }
        sb2.append(strLIZIZ);
        String strRelease2 = StringBuilderCache.release(sb2);
        Keva kevaLIZLLL = LIZLLL();
        if (kevaLIZLLL != null) {
            kevaLIZLLL.erase(strRelease);
        }
        Keva kevaLIZLLL2 = LIZLLL();
        if (kevaLIZLLL2 != null) {
            kevaLIZLLL2.erase(strRelease2);
        }
    }

    @Override // com.ss.android.ugc.aweme.services.social.memories.cloudalbum.ICloudAlbumService
    public final Boolean getCloudAlbumSetting() {
        String strLIZIZ = LIZIZ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CloudAlbumServiceImpl [getCloudAlbumSetting] for ");
        sb.append(strLIZIZ);
        C501180JeL.LIZ(StringBuilderCache.release(sb));
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("cloud_album_setting_of_");
        if (strLIZIZ == null) {
            strLIZIZ = "";
        }
        sb2.append(strLIZIZ);
        String strRelease = StringBuilderCache.release(sb2);
        Keva kevaLIZLLL = LIZLLL();
        boolean z = true;
        if (kevaLIZLLL != null && !kevaLIZLLL.contains(strRelease)) {
            return null;
        }
        Keva kevaLIZLLL2 = LIZLLL();
        if (kevaLIZLLL2 == null || !kevaLIZLLL2.getBoolean(strRelease, false)) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    @Override // com.ss.android.ugc.aweme.services.social.memories.cloudalbum.ICloudAlbumService
    public final boolean isUploadPermissionGranted() throws Throwable {
        String strLIZIZ = LIZIZ();
        if (strLIZIZ == null) {
            return false;
        }
        int iLIZJ = LIZJ(strLIZIZ);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CloudAlbumServiceImpl isUploadPermissionGranted userKey: ");
        sb.append(strLIZIZ);
        sb.append(" everphoto auth version: ");
        sb.append(iLIZJ);
        C501180JeL.LIZ(StringBuilderCache.release(sb));
        if (iLIZJ == 0) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("cloud_album_upload_permission_of_");
            sb2.append(strLIZIZ);
            String strRelease = StringBuilderCache.release(sb2);
            Keva kevaLIZLLL = LIZLLL();
            if (kevaLIZLLL == null || !kevaLIZLLL.getBoolean(strRelease, false)) {
                return false;
            }
            LJFF(1, strLIZIZ, false);
            Completable.fromAction(new AActionS576S0100000_12(this, 4)).subscribeOn(Schedulers.io()).subscribe(new C541790L6o(new InterfaceC541800L6p() { // from class: X.0L6m
                @Override // X.InterfaceC541800L6p
                public final void LIZIZ() {
                    C501180JeL.LIZ("CloudAlbumServiceImpl use local value sync everphotoauthversion start");
                }

                @Override // X.InterfaceC541800L6p
                public final void onSyncSuccess() {
                    C501180JeL.LIZ("CloudAlbumServiceImpl use local value sync everphotoauthversion success");
                }

                @Override // X.InterfaceC541800L6p
                public final void LIZ(Throwable th) {
                    C541760L6l.LIZ(th);
                }
            }));
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.services.social.memories.cloudalbum.ICloudAlbumService
    public final void storeJustUploadSucceedIfNeeded() {
        Keva kevaLIZLLL;
        Keva kevaLIZLLL2 = LIZLLL();
        String str = "";
        if (kevaLIZLLL2 != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("cloud_album_upload_succeed_");
            String strLIZIZ = LIZIZ();
            if (strLIZIZ == null) {
                strLIZIZ = "";
            }
            sb.append(strLIZIZ);
            if (kevaLIZLLL2.getInt(StringBuilderCache.release(sb), 0) == CloudAlbumUploadStatus.Never.INSTANCE.getValue() && (kevaLIZLLL = LIZLLL()) != null) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("cloud_album_upload_succeed_");
                String strLIZIZ2 = LIZIZ();
                if (strLIZIZ2 != null) {
                    str = strLIZIZ2;
                }
                sb2.append(str);
                kevaLIZLLL.storeInt(StringBuilderCache.release(sb2), CloudAlbumUploadStatus.Just.INSTANCE.getValue());
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.services.social.memories.cloudalbum.ICloudAlbumService
    public final void cancelCreateUploadTask(int i) {
        CloudAlbumInnerService cloudAlbumInnerService = CloudAlbumInnerService.LJII;
        CloudAlbumInnerService.LJII.LJ.add(Integer.valueOf(i));
    }

    @Override // com.ss.android.ugc.aweme.services.social.memories.cloudalbum.ICloudAlbumService
    public final void setEverphotoAuthVersion(int i) {
        String strLIZIZ = LIZIZ();
        if (strLIZIZ == null) {
            return;
        }
        LJFF(i, strLIZIZ, true);
    }

    public static int LIZJ(String userKey) {
        int iIntValue;
        CloudAlbumInnerService cloudAlbumInnerService = CloudAlbumInnerService.LJII;
        cloudAlbumInnerService.getClass();
        Intrinsics.checkNotNullParameter(userKey, "userKey");
        Integer num = cloudAlbumInnerService.LIZLLL.get(userKey);
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = 0;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(CloudAlbumInnerService.LJIIIIZZ);
        sb.append(" getEverPhotoAuthVersion for user ");
        sb.append(userKey);
        sb.append(", version is ");
        sb.append(iIntValue);
        C501180JeL.LIZ(StringBuilderCache.release(sb));
        return iIntValue;
    }

    @Override // com.ss.android.ugc.aweme.services.social.memories.cloudalbum.ICloudAlbumService
    public final void storeUploadSucceed(int i) {
        Keva kevaLIZLLL = LIZLLL();
        if (kevaLIZLLL != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("cloud_album_upload_succeed_");
            String strLIZIZ = LIZIZ();
            if (strLIZIZ == null) {
                strLIZIZ = "";
            }
            sb.append(strLIZIZ);
            kevaLIZLLL.storeInt(StringBuilderCache.release(sb), i);
        }
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.memories.cloudalbum.foundation.CloudAlbumServiceImpl$getAlbumStatus$1", f = "CloudAlbumServiceImpl.kt", i = {}, l = {324}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.memories.cloudalbum.foundation.CloudAlbumServiceImpl$getAlbumStatus$1, reason: invalid class name */
    /* loaded from: classes45.dex */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ long $albumId;
        public final /* synthetic */ Function2<String, EcState, Unit> $onChanged;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public AnonymousClass1(long j, Function2<? super String, ? super EcState, Unit> function2, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$albumId = j;
            this.$onChanged = function2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$albumId, this.$onChanged, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Flow flowFlowOn;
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
                Flow<EcTask> flowLJFF = CloudAlbumInnerService.LJII.LJFF(this.$albumId);
                if (flowLJFF != null) {
                    flowFlowOn = FlowKt.flowOn(flowLJFF, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO());
                } else {
                    flowFlowOn = null;
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("CloudAlbumViewHolder [addTaskStateObserver] UploadApi()?.getTaskState(taskId)? return for albumId: ");
                sb.append(this.$albumId);
                sb.append(" start collect");
                C501180JeL.LIZ(StringBuilderCache.release(sb));
                if (flowFlowOn != null) {
                    final Function2<String, EcState, Unit> function2 = this.$onChanged;
                    FlowCollector flowCollector = new FlowCollector() { // from class: X.08zU
                        @Override // kotlinx.coroutines.flow.FlowCollector
                        public final Object emit(Object obj2, Continuation continuation) {
                            EcTask ecTask = (EcTask) obj2;
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("CloudAlbumViewHolder TaskStateObserved: state: ");
                            sb2.append(ecTask.getState());
                            sb2.append(" albumId: ");
                            sb2.append(ecTask.getTaskKey());
                            C501180JeL.LIZ(StringBuilderCache.release(sb2));
                            Object objWithContext = BuildersKt.withContext(C0MDO.LIZ, new CloudAlbumServiceImpl$getAlbumStatus$1$1$1(function2, ecTask, null), continuation);
                            if (objWithContext != IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                                return Unit.INSTANCE;
                            }
                            return objWithContext;
                        }
                    };
                    this.label = 1;
                    if (flowFlowOn.collect(flowCollector, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
            }
            return Unit.INSTANCE;
        }
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.memories.cloudalbum.foundation.CloudAlbumServiceImpl$startAlbumDetail$1", f = "CloudAlbumServiceImpl.kt", i = {}, l = {273}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.memories.cloudalbum.foundation.CloudAlbumServiceImpl$startAlbumDetail$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes45.dex */
    public static final class C2432291 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ Activity $activity;
        public final /* synthetic */ EcAlbumDetailConfig $config;
        public int label;
        public final /* synthetic */ CloudAlbumServiceImpl this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C2432291(EcAlbumDetailConfig ecAlbumDetailConfig, Activity activity, CloudAlbumServiceImpl cloudAlbumServiceImpl, Continuation<? super C2432291> continuation) {
            super(2, continuation);
            this.$config = ecAlbumDetailConfig;
            this.$activity = activity;
            this.this$0 = cloudAlbumServiceImpl;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C2432291(this.$config, this.$activity, this.this$0, continuation);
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
                CloudAlbumInnerService cloudAlbumInnerService = CloudAlbumInnerService.LJII;
                CloudAlbumInnerService cloudAlbumInnerService2 = CloudAlbumInnerService.LJII;
                long albumId = this.$config.getAlbumId();
                ALambdaS235S0300000_12 aLambdaS235S0300000_12 = new ALambdaS235S0300000_12(this.$activity, this.this$0, this.$config, 38);
                ALambdaS888S0100000_4 aLambdaS888S0100000_4 = new ALambdaS888S0100000_4(this.$activity, 579);
                this.label = 1;
                if (cloudAlbumInnerService2.LJIJJ(albumId, aLambdaS235S0300000_12, aLambdaS888S0100000_4, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return Unit.INSTANCE;
        }
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.memories.cloudalbum.foundation.CloudAlbumServiceImpl$uploadMediasForAlbum$1", f = "CloudAlbumServiceImpl.kt", i = {}, l = {572}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.memories.cloudalbum.foundation.CloudAlbumServiceImpl$uploadMediasForAlbum$1, reason: invalid class name and case insensitive filesystem */
    public static final class C2432301 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ int $addAssetsTaskId;
        public final /* synthetic */ AlbumFlag $albumFlag;
        public final /* synthetic */ ICloudAlbumUploadCallback $callback;
        public final /* synthetic */ String $enterFrom;
        public final /* synthetic */ List<EcMediaModel> $medias;
        public int label;
        public final /* synthetic */ CloudAlbumServiceImpl this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public C2432301(AlbumFlag albumFlag, int i, CloudAlbumServiceImpl cloudAlbumServiceImpl, List<? extends EcMediaModel> list, ICloudAlbumUploadCallback iCloudAlbumUploadCallback, String str, Continuation<? super C2432301> continuation) {
            super(2, continuation);
            this.$albumFlag = albumFlag;
            this.$addAssetsTaskId = i;
            this.this$0 = cloudAlbumServiceImpl;
            this.$medias = list;
            this.$callback = iCloudAlbumUploadCallback;
            this.$enterFrom = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C2432301(this.$albumFlag, this.$addAssetsTaskId, this.this$0, this.$medias, this.$callback, this.$enterFrom, continuation);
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
                CloudAlbumInnerService cloudAlbumInnerService = CloudAlbumInnerService.LJII;
                CloudAlbumInnerService cloudAlbumInnerService2 = CloudAlbumInnerService.LJII;
                AlbumFlag albumFlag = this.$albumFlag;
                C03051 c03051 = new C03051(this.$addAssetsTaskId, this.this$0, this.$medias, this.$callback, this.$enterFrom, null);
                AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.$albumFlag, this.$addAssetsTaskId, this.$callback, this.$medias, this.$enterFrom, null);
                this.label = 1;
                if (cloudAlbumInnerService2.LJIILIIL(albumFlag, c03051, anonymousClass2, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return Unit.INSTANCE;
        }

        @DebugMetadata(c = "com.ss.android.ugc.aweme.memories.cloudalbum.foundation.CloudAlbumServiceImpl$uploadMediasForAlbum$1$1", f = "CloudAlbumServiceImpl.kt", i = {0, 0}, l = {576}, m = "invokeSuspend", n = {"ecMedias", "albumId"}, s = {"L$0", "J$0"})
        /* renamed from: com.ss.android.ugc.aweme.memories.cloudalbum.foundation.CloudAlbumServiceImpl$uploadMediasForAlbum$1$1, reason: invalid class name and collision with other inner class name */
        public static final class C03051 extends SuspendLambda implements Function2<Long, Continuation<? super Unit>, Object> {
            public final /* synthetic */ int $addAssetsTaskId;
            public final /* synthetic */ ICloudAlbumUploadCallback $callback;
            public final /* synthetic */ String $enterFrom;
            public final /* synthetic */ List<EcMediaModel> $medias;
            public /* synthetic */ long J$0;
            public Object L$0;
            public int label;
            public final /* synthetic */ CloudAlbumServiceImpl this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public C03051(int i, CloudAlbumServiceImpl cloudAlbumServiceImpl, List<? extends EcMediaModel> list, ICloudAlbumUploadCallback iCloudAlbumUploadCallback, String str, Continuation<? super C03051> continuation) {
                super(2, continuation);
                this.$addAssetsTaskId = i;
                this.this$0 = cloudAlbumServiceImpl;
                this.$medias = list;
                this.$callback = iCloudAlbumUploadCallback;
                this.$enterFrom = str;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                C03051 c03051 = new C03051(this.$addAssetsTaskId, this.this$0, this.$medias, this.$callback, this.$enterFrom, continuation);
                c03051.J$0 = ((Number) obj).longValue();
                return c03051;
            }

            public final Object invoke(long j, Continuation<? super Unit> continuation) {
                return ((BaseContinuationImpl) create(Long.valueOf(j), continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Object invoke(Long l, Continuation<? super Unit> continuation) {
                return invoke(l.longValue(), continuation);
            }

            @DebugMetadata(c = "com.ss.android.ugc.aweme.memories.cloudalbum.foundation.CloudAlbumServiceImpl$uploadMediasForAlbum$1$1$1", f = "CloudAlbumServiceImpl.kt", i = {}, l = {611}, m = "invokeSuspend", n = {}, s = {})
            /* renamed from: com.ss.android.ugc.aweme.memories.cloudalbum.foundation.CloudAlbumServiceImpl$uploadMediasForAlbum$1$1$1, reason: invalid class name and collision with other inner class name */
            public static final class C03061 extends SuspendLambda implements Function2<List<? extends String>, Continuation<? super Unit>, Object> {
                public final /* synthetic */ int $addAssetsTaskId;
                public final /* synthetic */ long $albumId;
                public final /* synthetic */ ICloudAlbumUploadCallback $callback;
                public final /* synthetic */ String $enterFrom;
                public /* synthetic */ Object L$0;
                public int label;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C03061(long j, int i, ICloudAlbumUploadCallback iCloudAlbumUploadCallback, String str, Continuation<? super C03061> continuation) {
                    super(2, continuation);
                    this.$albumId = j;
                    this.$addAssetsTaskId = i;
                    this.$callback = iCloudAlbumUploadCallback;
                    this.$enterFrom = str;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    C03061 c03061 = new C03061(this.$albumId, this.$addAssetsTaskId, this.$callback, this.$enterFrom, continuation);
                    c03061.L$0 = obj;
                    return c03061;
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(List<? extends String> list, Continuation<? super Unit> continuation) {
                    return invoke2((List<String>) list, continuation);
                }

                /* renamed from: invoke, reason: avoid collision after fix types in other method */
                public final Object invoke2(List<String> list, Continuation<? super Unit> continuation) {
                    return ((BaseContinuationImpl) create(list, continuation)).invokeSuspend(Unit.INSTANCE);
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
                        List<String> list = (List) this.L$0;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("UploadToCloudEntrance uploadMediasForSpecialAlbum: ");
                        sb.append(this.$albumId);
                        sb.append(" addAssetsTaskId = ");
                        sb.append(this.$addAssetsTaskId);
                        sb.append(" --> addAssets Success, assetIds is ");
                        sb.append(list);
                        C501180JeL.LIZ(StringBuilderCache.release(sb));
                        CloudAlbumInnerService cloudAlbumInnerService = CloudAlbumInnerService.LJII;
                        if (cloudAlbumInnerService.LJJI(this.$addAssetsTaskId)) {
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("UploadToCloudEntrance uploadMediasForSpecialAlbum: ");
                            sb2.append(this.$albumId);
                            sb2.append(" addAssetsTaskId = ");
                            sb2.append(this.$addAssetsTaskId);
                            sb2.append(" --> cancelled by user, cancel and remove for ");
                            sb2.append(this.$albumId);
                            C501180JeL.LIZ(StringBuilderCache.release(sb2));
                            this.$callback.onCanceled();
                            Long lBoxLong = Boxing.boxLong(this.$albumId);
                            AFLambdaS309S0000000_12 aFLambdaS309S0000000_12 = AFLambdaS309S0000000_12.get$arr$(305);
                            AFLambdaS365S0000000_12 aFLambdaS365S0000000_12 = AFLambdaS365S0000000_12.get$arr$(490);
                            this.label = 1;
                            if (cloudAlbumInnerService.LJIILLIIL(lBoxLong, list, aFLambdaS309S0000000_12, aFLambdaS365S0000000_12, this) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                        } else {
                            EcMob.LJIILJJIL(true, list.size(), this.$enterFrom, String.valueOf(this.$albumId), null, null);
                            EcMob.LJJIIZ(String.valueOf(this.$albumId), list);
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append("UploadToCloudEntrance uploadMediasForSpecialAlbum: ");
                            sb3.append(this.$albumId);
                            sb3.append(" addAssetsTaskId = ");
                            sb3.append(this.$addAssetsTaskId);
                            sb3.append(" --> finished. congrat!");
                            C501180JeL.LIZ(StringBuilderCache.release(sb3));
                            this.$callback.onSuccess(String.valueOf(this.$albumId));
                        }
                    }
                    return Unit.INSTANCE;
                }
            }

            /* JADX WARN: Removed duplicated region for block: B:17:0x006a  */
            /* JADX WARN: Removed duplicated region for block: B:23:0x00ca  */
            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object invokeSuspend(java.lang.Object r24) {
                /*
                    Method dump skipped, instructions count: 371
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.memories.cloudalbum.foundation.CloudAlbumServiceImpl.C2432301.C03051.invokeSuspend(java.lang.Object):java.lang.Object");
            }
        }

        @DebugMetadata(c = "com.ss.android.ugc.aweme.memories.cloudalbum.foundation.CloudAlbumServiceImpl$uploadMediasForAlbum$1$2", f = "CloudAlbumServiceImpl.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        /* renamed from: com.ss.android.ugc.aweme.memories.cloudalbum.foundation.CloudAlbumServiceImpl$uploadMediasForAlbum$1$2, reason: invalid class name */
        public static final class AnonymousClass2 extends SuspendLambda implements Function2<Pair<? extends InnerUploadErr, ? extends Throwable>, Continuation<? super Unit>, Object> {
            public final /* synthetic */ int $addAssetsTaskId;
            public final /* synthetic */ AlbumFlag $albumFlag;
            public final /* synthetic */ ICloudAlbumUploadCallback $callback;
            public final /* synthetic */ String $enterFrom;
            public final /* synthetic */ List<EcMediaModel> $medias;
            public /* synthetic */ Object L$0;
            public int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public AnonymousClass2(AlbumFlag albumFlag, int i, ICloudAlbumUploadCallback iCloudAlbumUploadCallback, List<? extends EcMediaModel> list, String str, Continuation<? super AnonymousClass2> continuation) {
                super(2, continuation);
                this.$albumFlag = albumFlag;
                this.$addAssetsTaskId = i;
                this.$callback = iCloudAlbumUploadCallback;
                this.$medias = list;
                this.$enterFrom = str;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.$albumFlag, this.$addAssetsTaskId, this.$callback, this.$medias, this.$enterFrom, continuation);
                anonymousClass2.L$0 = obj;
                return anonymousClass2;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Pair<? extends InnerUploadErr, ? extends Throwable> pair, Continuation<? super Unit> continuation) {
                return ((BaseContinuationImpl) create(pair, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                EcException ecException;
                IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label == 0) {
                    ResultKt.throwOnFailure(obj);
                    Pair pair = (Pair) this.L$0;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("UploadToCloudEntrance uploadMediasForSpecialAlbum: ");
                    C528860Kht.LIZ(this.$albumFlag);
                    sb.append(70005L);
                    sb.append(" addAssetsTaskId = ");
                    sb.append(this.$addAssetsTaskId);
                    sb.append(" --> create album fail, errMsg: ");
                    sb.append(((Throwable) pair.getSecond()).getMessage());
                    C501180JeL.LIZ(StringBuilderCache.release(sb));
                    if (CloudAlbumInnerService.LJII.LJJI(this.$addAssetsTaskId)) {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("UploadToCloudEntrance uploadMediasForSpecialAlbum: ");
                        C528860Kht.LIZ(this.$albumFlag);
                        sb2.append(70005L);
                        sb2.append(" addAssetsTaskId = ");
                        sb2.append(this.$addAssetsTaskId);
                        sb2.append(" --> cancelled by user");
                        C501180JeL.LIZ(StringBuilderCache.release(sb2));
                        this.$callback.onCanceled();
                    } else {
                        int size = this.$medias.size();
                        String str = this.$enterFrom;
                        C528860Kht.LIZ(this.$albumFlag);
                        String strValueOf = String.valueOf(70005L);
                        Object second = pair.getSecond();
                        Integer numBoxInt = null;
                        if ((second instanceof EcException) && (ecException = (EcException) second) != null) {
                            numBoxInt = Boxing.boxInt(ecException.getCode());
                        }
                        EcMob.LJIILJJIL(false, size, str, strValueOf, numBoxInt, ((Throwable) pair.getSecond()).getMessage());
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("UploadToCloudEntrance uploadMediasForSpecialAlbum: ");
                        C528860Kht.LIZ(this.$albumFlag);
                        sb3.append(70005L);
                        sb3.append(" addAssetsTaskId = ");
                        sb3.append(this.$addAssetsTaskId);
                        sb3.append(" --> interrupted by create album err");
                        C501180JeL.LIZ(StringBuilderCache.release(sb3));
                        this.$callback.onFailure(C528860Kht.LIZIZ((InnerUploadErr) pair.getFirst()));
                    }
                    return Unit.INSTANCE;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.services.social.memories.cloudalbum.ICloudAlbumService
    public final void putCloudAlbumSetting(boolean z) {
        String strLIZIZ = LIZIZ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CloudAlbumServiceImpl [putCloudAlbumSetting] ");
        sb.append(z);
        sb.append(" for ");
        sb.append(strLIZIZ);
        C501180JeL.LIZ(StringBuilderCache.release(sb));
        if (strLIZIZ == null) {
            return;
        }
        Keva kevaLIZLLL = LIZLLL();
        if (kevaLIZLLL != null) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("cloud_album_setting_of_");
            sb2.append(strLIZIZ);
            kevaLIZLLL.storeBoolean(StringBuilderCache.release(sb2), z);
        }
        if (!z) {
            LJFF(0, strLIZIZ, false);
            Keva kevaLIZLLL2 = LIZLLL();
            if (kevaLIZLLL2 != null) {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("cloud_album_upload_permission_of_");
                sb3.append(strLIZIZ);
                kevaLIZLLL2.storeBoolean(StringBuilderCache.release(sb3), false);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.services.social.memories.cloudalbum.ICloudAlbumService
    public final Boolean getCloudAlbumSetting(String secUid) {
        Intrinsics.checkNotNullParameter(secUid, "secUid");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CloudAlbumServiceImpl [getCloudAlbumSetting] for ");
        sb.append(secUid);
        C501180JeL.LIZ(StringBuilderCache.release(sb));
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("cloud_album_setting_of_");
        sb2.append(secUid);
        String strRelease = StringBuilderCache.release(sb2);
        Keva kevaLIZLLL = LIZLLL();
        boolean z = true;
        if (kevaLIZLLL != null && !kevaLIZLLL.contains(strRelease)) {
            return null;
        }
        Keva kevaLIZLLL2 = LIZLLL();
        if (kevaLIZLLL2 == null || !kevaLIZLLL2.getBoolean(strRelease, false)) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    /* JADX WARN: Code restructure failed: missing block: B:49:0x0123, code lost:
    
        if (r0 == 0) goto L50;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0039  */
    /* JADX WARN: Type inference failed for: r2v11, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v0, types: [int] */
    /* JADX WARN: Type inference failed for: r3v1, types: [kotlinx.coroutines.sync.Mutex] */
    /* JADX WARN: Type inference failed for: r3v14, types: [kotlinx.coroutines.sync.Mutex] */
    /* JADX WARN: Type inference failed for: r3v17 */
    /* JADX WARN: Type inference failed for: r3v18 */
    /* JADX WARN: Type inference failed for: r3v8 */
    @Override // com.ss.android.ugc.aweme.services.social.memories.cloudalbum.ICloudAlbumService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object initAlbumSdk(kotlin.coroutines.Continuation<? super kotlin.Unit> r17) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 736
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.memories.cloudalbum.foundation.CloudAlbumServiceImpl.initAlbumSdk(kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // com.ss.android.ugc.aweme.services.social.memories.cloudalbum.ICloudAlbumService
    public final void getAlbumStatus(long j, Function2<? super String, ? super EcState, Unit> onChanged) {
        Intrinsics.checkNotNullParameter(onChanged, "onChanged");
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, null, null, new AnonymousClass1(j, onChanged, null), 3, null);
    }

    @Override // com.ss.android.ugc.aweme.services.social.memories.cloudalbum.ICloudAlbumService
    public final void showSettingsDialog(Context context, ICloudAlbumSettingsCallback callback) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(callback, "callback");
        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(new CloudAlbumSettingsDialog(context, callback));
    }

    @Override // com.ss.android.ugc.aweme.services.social.memories.cloudalbum.ICloudAlbumService
    public final void startAlbumDetail(Activity activity, EcAlbumDetailConfig config) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(config, "config");
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new C2432291(config, activity, this, null), 2, null);
    }

    @Override // com.ss.android.ugc.aweme.services.social.memories.cloudalbum.ICloudAlbumService
    public final void loadImg(Flower flower, String assetId) {
        Intrinsics.checkNotNullParameter(flower, "flower");
        Intrinsics.checkNotNullParameter(assetId, "assetId");
        flower.setDescriptor(C540160L0h.LIZIZ(flower.getContext(), assetId, flower.getUrl()));
        FlowerLoader.LIZ.getClass();
        FlowerLoader.LIZ(flower);
    }

    public final Object LJ(String str, ContinuationImpl continuationImpl) {
        CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt__IntrinsicsJvmKt.intercepted(continuationImpl), 1);
        cancellableContinuationImpl.initCancellability();
        C501180JeL.LIZ("[getToken]");
        ((EcTokenRequest) this.LIZLLL.getValue()).getToken().subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS99S0100000_12((Function1) new ALambdaS94S1200000_12((CancellableContinuation) cancellableContinuationImpl, (CancellableContinuation<? super EcTokenBean>) this, (CloudAlbumServiceImpl) str, (String) 25), 64), new AConsumerS99S0100000_12((Function1) new ALambdaS896S0100000_12((CancellableContinuation) cancellableContinuationImpl, (CancellableContinuation<Object>) 533), 64));
        Object result = cancellableContinuationImpl.getResult();
        if (result == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuationImpl);
        }
        return result;
    }

    @Override // com.ss.android.ugc.aweme.services.social.memories.cloudalbum.ICloudAlbumService
    public final void ensureAuthorizedToUpload(final Context context, String enterFrom, final Function1<? super Boolean, Unit> onResult) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(onResult, "onResult");
        Boolean cloudAlbumSetting = getCloudAlbumSetting();
        Boolean bool = Boolean.TRUE;
        if (!Intrinsics.areEqual(cloudAlbumSetting, bool)) {
            showPermissionDialog(context, enterFrom, new ICloudAlbumPermissionCallback() { // from class: X.0JeO
                @Override // com.ss.android.ugc.aweme.services.social.memories.cloudalbum.ICloudAlbumPermissionCallback
                public final void onDenied() {
                    onResult.invoke(Boolean.FALSE);
                }

                @Override // com.ss.android.ugc.aweme.services.social.memories.cloudalbum.ICloudAlbumPermissionCallback
                public final void onSyncSuccess() {
                    onResult.invoke(Boolean.TRUE);
                }

                @Override // com.ss.android.ugc.aweme.services.social.memories.cloudalbum.ICloudAlbumPermissionCallback
                public final void onSyncFailed() {
                    CreativeStyleToastFactory.LIZJ(context, C739390Ssg.LIZJ(R.string.__res_0x7f112c1b));
                }
            });
        } else if (!isUploadPermissionGranted()) {
            requestUploadPermission(context, enterFrom, onResult);
        } else {
            onResult.invoke(bool);
        }
    }

    @Override // com.ss.android.ugc.aweme.services.social.memories.cloudalbum.ICloudAlbumService
    public final void requestUploadPermission(Context context, String enterFrom, Function1<? super Boolean, Unit> onResult) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(onResult, "onResult");
        CreativeMonitorExperiment.LJ("ec_sec_agreement_show");
        C0LAZ.LIZJ(new EverphotoAuthRequestDialog(context, new ALambdaS141S1200000_12(enterFrom, (String) this, (CloudAlbumServiceImpl) onResult, (Function1<? super Boolean, Unit>) 9), new ALambdaS188S1100000_12(enterFrom, (String) onResult, (Function1<? super Boolean, Unit>) 6), true));
    }

    @Override // com.ss.android.ugc.aweme.services.social.memories.cloudalbum.ICloudAlbumService
    public final void showPermissionDialog(Context context, String enterFrom, ICloudAlbumPermissionCallback callback) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(callback, "callback");
        CreativeMonitorExperiment.LJ("ec_agreement_show");
        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(new CloudAlbumPermissionDialogV2(context, new ALambdaS188S1100000_12(enterFrom, callback, 7), new ALambdaS141S1200000_12(enterFrom, this, callback, 10), new ALambdaS843S0100000_12(callback, 215)));
    }

    public final void LJFF(int i, String userKey, boolean z) {
        Keva kevaLIZLLL;
        CloudAlbumInnerService cloudAlbumInnerService = CloudAlbumInnerService.LJII;
        cloudAlbumInnerService.getClass();
        Intrinsics.checkNotNullParameter(userKey, "userKey");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(CloudAlbumInnerService.LJIIIIZZ);
        sb.append(" setEverPhotoAuthVersion for user ");
        sb.append(userKey);
        sb.append(" version: ");
        sb.append(i);
        C501180JeL.LIZ(StringBuilderCache.release(sb));
        cloudAlbumInnerService.LIZLLL.put(userKey, Integer.valueOf(i));
        if (z && i != 0 && (kevaLIZLLL = LIZLLL()) != null) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("cloud_album_upload_permission_of_");
            sb2.append(userKey);
            kevaLIZLLL.storeBoolean(StringBuilderCache.release(sb2), true);
        }
    }

    @Override // com.ss.android.ugc.aweme.services.social.memories.cloudalbum.ICloudAlbumService
    public final void chooseMediaForCloudAlbum(Activity activity, EnterFrom enterFrom, Pair<Long, String> pair) {
        String str;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        int i = C528850Khs.LIZ[enterFrom.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i == 3) {
                    str = "local_album";
                } else {
                    throw new NoWhenBranchMatchedException();
                }
            } else {
                str = "little_cloud";
            }
        } else {
            str = "inside_album";
        }
        Bundle bundle = new Bundle();
        bundle.putString("enter_mediachoose_from", str);
        if (pair != null) {
            bundle.putLong("cloud_album_id", pair.getFirst().longValue());
            bundle.putString("cloud_album_name", pair.getSecond());
        }
        EcMediaChooseActivity.Companion.LIZ(activity, bundle);
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x00ce  */
    @Override // com.ss.android.ugc.aweme.services.social.memories.cloudalbum.ICloudAlbumService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object getAlbums(java.lang.String r16, int r17, kotlin.coroutines.Continuation<? super com.ss.android.ugc.aweme.services.social.memories.cloudalbum.model.EcAlbumData> r18) {
        /*
            Method dump skipped, instructions count: 316
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.memories.cloudalbum.foundation.CloudAlbumServiceImpl.getAlbums(java.lang.String, int, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // com.ss.android.ugc.aweme.services.social.memories.cloudalbum.ICloudAlbumService
    public final void uploadMediasForAlbum(List<? extends EcMediaModel> medias, AlbumFlag albumFlag, String enterFrom, ICloudAlbumUploadCallback callback) {
        Intrinsics.checkNotNullParameter(medias, "medias");
        Intrinsics.checkNotNullParameter(albumFlag, "albumFlag");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(callback, "callback");
        EcMob.LJIIIIZZ(enterFrom);
        if (!Intrinsics.areEqual(getCloudAlbumSetting(), Boolean.TRUE)) {
            callback.onFailure(new UploadErr(6, null));
        }
        if (!isUploadPermissionGranted()) {
            callback.onFailure(new UploadErr(7, null));
        }
        int iAddAndGet = CloudAlbumInnerService.LJII.LJFF.LIZ.addAndGet(1);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("UploadToCloudEntrance uploadMediasForSpecialAlbum: ");
        sb.append(70005L);
        sb.append(" addAssetsTaskId = ");
        sb.append(iAddAndGet);
        sb.append(" start");
        C501180JeL.LIZ(StringBuilderCache.release(sb));
        callback.onStart(iAddAndGet);
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new C2432301(albumFlag, iAddAndGet, this, medias, callback, enterFrom, null), 2, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x036c A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:15:0x004e  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x035d  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:78:0x029b -> B:12:0x0045). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LIZ(int r31, int r32, java.util.List r33, java.util.List r34, kotlin.coroutines.Continuation r35) throws java.lang.Exception {
        /*
            Method dump skipped, instructions count: 892
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.memories.cloudalbum.foundation.CloudAlbumServiceImpl.LIZ(int, int, java.util.List, java.util.List, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
