package com.ss.android.ugc.aweme.memories.data.pastmemory;

import X.C0LCR;
import X.C1387290m60;
import X.C1387530m6O;
import X.C1387540m6P;
import X.C1387550m6Q;
import X.C1387560m6R;
import X.C1387590m6U;
import X.C1387660m6b;
import X.C1387700m6f;
import X.C1387980m77;
import X.C1776050wD2;
import X.C1DRD;
import X.C2268221DjV;
import X.C535250KsC;
import X.C676990QaE;
import X.C677000QaF;
import X.C677010QaG;
import X.C677030QaI;
import X.C700900RUn;
import X.C765500Tth;
import X.InterfaceC497690JWy;
import X.InterfaceC765020Tsv;
import Y.ACListenerS552S0100000_28;
import Y.ACListenerS553S0100000_29;
import Y.AConsumerS116S0100000_29;
import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.popupNotice.DuxPopupNotice;
import com.bytedance.ilasdk.internal.ILASDKImpl;
import com.bytedance.ilasdk.jni.Asset;
import com.bytedance.ilasdk.jni.AssetMediaType;
import com.bytedance.ilasdk.jni.StringAssetMap;
import com.bytedance.ilasdk.jni.StringVector;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.album.ilasdk.ILASDKInitializer;
import com.ss.android.ugc.aweme.album.settings.ILAReverseExp;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.aweme.memories.data.pastmemory.aggregate.ILAAlbumAggregateRepo;
import com.ss.android.ugc.aweme.memories.data.pastmemory.aggregate.ILAPreAggregateHelper;
import com.ss.android.ugc.aweme.memories.settings.HideTopOnLinePastMemorySettings;
import com.ss.android.ugc.aweme.memories.settings.PastMemoryPreDownloadModel;
import com.ss.android.ugc.aweme.memories.settings.PastMemoryThemeVideo;
import com.ss.android.ugc.aweme.memories.settings.PastMemoryThemeVideoConfig;
import com.ss.android.ugc.aweme.memories.settings.PastMemoryVideoMinSlotCount;
import com.ss.android.ugc.aweme.memories.settings.SkyLightAggregateEnable;
import com.ss.android.ugc.aweme.memories.ui.guide.PastMemoryGuideFragment;
import com.ss.android.ugc.aweme.memories.utils.MemoUtils;
import com.ss.android.ugc.aweme.memories.utils.MemoriesPlayerMob;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.social.memories.sharememories.ILocalMemoryHelper;
import com.ss.android.ugc.aweme.services.social.memories.sharememories.IMemoriesService;
import com.ss.android.ugc.aweme.services.social.memories.sharememories.IMemoriesThemeVideoService;
import com.ss.android.ugc.aweme.services.social.memories.sharememories.LocalData;
import com.ss.android.ugc.aweme.services.social.memories.sharememories.LocalMemoryInfo;
import com.ss.android.ugc.aweme.services.social.memories.sharememories.Result;
import com.ss.android.ugc.aweme.services.social.memories.sharememories.model.LaunchConfig;
import com.ss.android.ugc.aweme.services.social.memories.sharememories.model.MemoriesThemeVideoServerInfo;
import com.ss.android.ugc.aweme.services.social.memories.sharememories.model.Mob;
import com.ss.android.ugc.aweme.shortvideo.permission.CreativePermissionManager;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleDialogFactory;
import com.ss.android.ugc.aweme.snackbar_control.NoticeBiz;
import com.ss.android.ugc.aweme.target.adapt.TargetSdkAdaptKt;
import com.ss.android.ugc.aweme.utils.PermissionUtils;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import io.reactivex.Single;
import io.reactivex.SingleEmitter;
import io.reactivex.SingleOnSubscribe;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.KotlinNothingValueException;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Triple;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS304S0000000_8;
import kotlin.jvm.internal.AFLambdaS309S0000000_12;
import kotlin.jvm.internal.AFLambdaS327S0000000_29;
import kotlin.jvm.internal.AFLambdaS365S0000000_12;
import kotlin.jvm.internal.ALambdaS111S1200000_29;
import kotlin.jvm.internal.ALambdaS20S0010000_9;
import kotlin.jvm.internal.ALambdaS252S0300000_29;
import kotlin.jvm.internal.ALambdaS345S0300000_29;
import kotlin.jvm.internal.ALambdaS475S0200000_2;
import kotlin.jvm.internal.ALambdaS554S0200000_29;
import kotlin.jvm.internal.ALambdaS6S0400100_29;
import kotlin.jvm.internal.ALambdaS832S0100000_1;
import kotlin.jvm.internal.ALambdaS885S0100000_1;
import kotlin.jvm.internal.ALambdaS897S0100000_13;
import kotlin.jvm.internal.ALambdaS9S1010000_29;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.GlobalScope;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.MutableSharedFlow;
import kotlinx.coroutines.flow.SharedFlow;

/* loaded from: classes24.dex */
public final class LocalMemoryHelperImpl implements ILocalMemoryHelper {
    public static final Lazy<Keva> LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS327S0000000_29.get$arr$(393));
    public static final Lazy<LocalMemoryHelperImpl> LJ = LazyKt__LazyJVMKt.lazy(AFLambdaS327S0000000_29.get$arr$(392));
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS309S0000000_12.get$arr$(309));
    public final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS304S0000000_8.get$arr$(305));
    public final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS327S0000000_29.get$arr$(394));

    @Override // com.ss.android.ugc.aweme.services.social.memories.sharememories.ILocalMemoryHelper
    public final SharedFlow getMemoriesEntranceStatusChangeEvent() {
        return (SharedFlow) this.LIZIZ.getValue();
    }

    public static String LIZJ() {
        InterfaceC497690JWy accountService;
        User curUser;
        InterfaceC765020Tsv interfaceC765020TsvLIZ = C2268221DjV.LIZ();
        if (interfaceC765020TsvLIZ != null && (accountService = interfaceC765020TsvLIZ.getAccountService()) != null && (curUser = accountService.getCurUser()) != null) {
            return curUser.getSecUid();
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.services.social.memories.sharememories.ILocalMemoryHelper
    public final boolean getUserMemoriesEntranceStatus() {
        if (((C1387530m6O) this.LIZJ.getValue()).LIZ() == 0) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00a2  */
    @Override // com.ss.android.ugc.aweme.services.social.memories.sharememories.ILocalMemoryHelper
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Boolean getLocalMemoryAuthority() {
        /*
            r7 = this;
            java.lang.String r3 = LIZJ()
            if (r3 != 0) goto Le
            java.lang.String r0 = "LocalMemoryHelperImpl userKey is null -> isLocalMemoryCanShow: false"
            X.C1387700m6f.LIZ(r0)
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            return r0
        Le:
            com.bytedance.keva.Keva r1 = X.C1387290m60.LIZIZ()
            java.lang.String r6 = "local_memory_request_granted_"
            r2 = 1
            r5 = 0
            if (r1 == 0) goto La2
            java.lang.StringBuilder r0 = com.bytedance.memoryx.StringBuilderCache.get()
            r0.append(r6)
            r0.append(r3)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r0)
            boolean r0 = r1.contains(r0)
            if (r0 != r2) goto La2
            r0 = 1
        L2d:
            java.lang.String r4 = "local_memory_request_granted_new"
            if (r0 != 0) goto L4b
            com.bytedance.keva.Keva r1 = X.C1387290m60.LIZIZ()
            if (r1 == 0) goto La4
            java.lang.StringBuilder r0 = com.bytedance.memoryx.StringBuilderCache.get()
            r0.append(r4)
            r0.append(r3)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r0)
            boolean r0 = r1.contains(r0)
            if (r0 != r2) goto La4
        L4b:
            com.bytedance.keva.Keva r1 = X.C1387290m60.LIZIZ()
            if (r1 == 0) goto L85
            java.lang.StringBuilder r0 = com.bytedance.memoryx.StringBuilderCache.get()
            r0.append(r6)
            r0.append(r3)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r0)
            boolean r0 = r1.getBoolean(r0, r5)
            if (r0 != r2) goto L85
        L65:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "LocalMemoryHelperImpl read from keva: isLocalMemoryCanShow: "
            r1.append(r0)
            r1.append(r2)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            X.C1387700m6f.LIZ(r0)
            if (r2 == 0) goto L7d
            LJI(r3)
        L7d:
            r7.reportPermissionIfNeeded(r2)
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r2)
            return r0
        L85:
            com.bytedance.keva.Keva r1 = X.C1387290m60.LIZIZ()
            if (r1 == 0) goto La0
            java.lang.StringBuilder r0 = com.bytedance.memoryx.StringBuilderCache.get()
            r0.append(r4)
            r0.append(r3)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r0)
            boolean r0 = r1.getBoolean(r0, r5)
            if (r0 != r2) goto La0
            goto L65
        La0:
            r2 = 0
            goto L65
        La2:
            r0 = 0
            goto L2d
        La4:
            r0 = 0
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.memories.data.pastmemory.LocalMemoryHelperImpl.getLocalMemoryAuthority():java.lang.Boolean");
    }

    @Override // com.ss.android.ugc.aweme.services.social.memories.sharememories.ILocalMemoryHelper
    public final Map<String, Integer> getLocalMemoryAuthorityStatus() {
        Keva kevaLIZIZ;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        String strLIZJ = LIZJ();
        if (strLIZJ == null || (kevaLIZIZ = C1387290m60.LIZIZ()) == null) {
            return linkedHashMap;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("local_memory_request_granted_");
        sb.append(strLIZJ);
        if (kevaLIZIZ.contains(StringBuilderCache.release(sb))) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("local_memory_request_granted_");
            sb2.append(strLIZJ);
            linkedHashMap.put("old_agreement_status", Integer.valueOf(kevaLIZIZ.getBoolean(StringBuilderCache.release(sb2), false) ? 1 : 0));
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("local_memory_request_granted_new");
        sb3.append(strLIZJ);
        if (kevaLIZIZ.contains(StringBuilderCache.release(sb3))) {
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("local_memory_request_granted_new");
            sb4.append(strLIZJ);
            linkedHashMap.put("new_agreement_status", Integer.valueOf(kevaLIZIZ.getBoolean(StringBuilderCache.release(sb4), false) ? 1 : 0));
        }
        linkedHashMap.put("flashback_entrance_status_code", Integer.valueOf(new C1387590m6U(new C1387560m6R(new C1387550m6Q((C1387530m6O) this.LIZJ.getValue()))).LIZ()));
        return linkedHashMap;
    }

    @Override // com.ss.android.ugc.aweme.services.social.memories.sharememories.ILocalMemoryHelper
    public final boolean isMemoriesEntranceOpen() {
        boolean z;
        if (LIZJ() == null) {
            return true;
        }
        Pair pair = TuplesKt.to(Integer.valueOf(new C1387590m6U(new C1387560m6R(new C1387550m6Q((C1387530m6O) this.LIZJ.getValue()))).LIZ()), Long.valueOf(System.currentTimeMillis() - System.currentTimeMillis()));
        int iIntValue = ((Number) pair.getFirst()).intValue();
        long jLongValue = ((Number) pair.getSecond()).longValue();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("isMemoriesEntranceOpen: ");
        if (iIntValue == 0) {
            z = true;
        } else {
            z = false;
        }
        sb.append(z);
        sb.append(" code:");
        sb.append(Integer.toBinaryString(iIntValue));
        sb.append("b cost:");
        sb.append(jLongValue);
        sb.append("ms. ");
        C1387700m6f.LJII("LocalMemoryHelperImpl", StringBuilderCache.release(sb));
        if (iIntValue == 0) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.services.social.memories.sharememories.ILocalMemoryHelper
    public final void initialize(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookDefault(), null, new C2432321(context, null), 2, null);
    }

    @Override // com.ss.android.ugc.aweme.services.social.memories.sharememories.ILocalMemoryHelper
    public final void observeMemoriesEntranceStatusChangeEvent(Function1<? super Boolean, Unit> observer) {
        Intrinsics.checkNotNullParameter(observer, "observer");
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, null, null, new C2432331(observer, null), 3, null);
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.memories.data.pastmemory.LocalMemoryHelperImpl$getLocalMemoryCover$1", f = "LocalMemoryHelperImpl.kt", i = {}, l = {586}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.memories.data.pastmemory.LocalMemoryHelperImpl$getLocalMemoryCover$1, reason: invalid class name */
    /* loaded from: classes2.dex */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ Ref.BooleanRef $hasInvoke;
        public final /* synthetic */ Function1<Result.Known, Unit> $onKnown;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public AnonymousClass1(Ref.BooleanRef booleanRef, Function1<? super Result.Known, Unit> function1, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$hasInvoke = booleanRef;
            this.$onKnown = function1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$hasInvoke, this.$onKnown, continuation);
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
                this.label = 1;
                if (DelayKt.delay(PageSessionHandleDelay.DEFAULT, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            if (!this.$hasInvoke.element) {
                C1387700m6f.LJI("[LocalMemoryHelperImpl:getLocalMemoryCover] invoke over time!");
                Function1<Result.Known, Unit> function1 = this.$onKnown;
                if (function1 != null) {
                    function1.invoke(new Result.Known(null));
                }
            }
            return Unit.INSTANCE;
        }
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.memories.data.pastmemory.LocalMemoryHelperImpl$getLocalMemoryCover$2", f = "LocalMemoryHelperImpl.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.memories.data.pastmemory.LocalMemoryHelperImpl$getLocalMemoryCover$2, reason: invalid class name */
    /* loaded from: classes5.dex */
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ C676990QaE $aggregationInfo;
        public final /* synthetic */ Context $context;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(Context context, C676990QaE c676990QaE, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$context = context;
            this.$aggregationInfo = c676990QaE;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(this.$context, this.$aggregationInfo, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                C0LCR.LIZ.getClass();
                C1387660m6b.LIZ().LIZIZ(this.$context);
                C1387660m6b.LIZ().LIZ(this.$context, this.$aggregationInfo);
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.memories.data.pastmemory.LocalMemoryHelperImpl$getThemeVideoCover$1", f = "LocalMemoryHelperImpl.kt", i = {}, l = {668}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.memories.data.pastmemory.LocalMemoryHelperImpl$getThemeVideoCover$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes5.dex */
    public static final class C2432311 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ MemoriesThemeVideoServerInfo $info;
        public Object L$0;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C2432311(MemoriesThemeVideoServerInfo memoriesThemeVideoServerInfo, Continuation<? super C2432311> continuation) {
            super(2, continuation);
            this.$info = memoriesThemeVideoServerInfo;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C2432311(this.$info, continuation);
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
                IMemoriesThemeVideoService iMemoriesThemeVideoServiceThemeVideoService = IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).memoriesService().themeVideoService();
                MemoriesThemeVideoServerInfo memoriesThemeVideoServerInfo = this.$info;
                this.L$0 = iMemoriesThemeVideoServiceThemeVideoService;
                this.label = 1;
                if (iMemoriesThemeVideoServiceThemeVideoService.prepare(memoriesThemeVideoServerInfo, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return Unit.INSTANCE;
        }
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.memories.data.pastmemory.LocalMemoryHelperImpl$initialize$1", f = "LocalMemoryHelperImpl.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.memories.data.pastmemory.LocalMemoryHelperImpl$initialize$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes5.dex */
    public static final class C2432321 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ Context $context;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C2432321(Context context, Continuation<? super C2432321> continuation) {
            super(2, continuation);
            this.$context = context;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C2432321(this.$context, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                if (((Boolean) PastMemoryPreDownloadModel.LIZ.getValue()).booleanValue()) {
                    C0LCR.LIZ.getClass();
                    C1387660m6b.LIZ().LIZIZ(this.$context);
                }
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.memories.data.pastmemory.LocalMemoryHelperImpl$observeMemoriesEntranceStatusChangeEvent$1", f = "LocalMemoryHelperImpl.kt", i = {}, l = {156}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.memories.data.pastmemory.LocalMemoryHelperImpl$observeMemoriesEntranceStatusChangeEvent$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes45.dex */
    public static final class C2432331 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ Function1<Boolean, Unit> $observer;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public C2432331(Function1<? super Boolean, Unit> function1, Continuation<? super C2432331> continuation) {
            super(2, continuation);
            this.$observer = function1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return LocalMemoryHelperImpl.this.new C2432331(this.$observer, continuation);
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
                SharedFlow sharedFlow = (SharedFlow) LocalMemoryHelperImpl.this.LIZIZ.getValue();
                final Function1<Boolean, Unit> function1 = this.$observer;
                FlowCollector flowCollector = new FlowCollector() { // from class: X.08wL
                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public final Object emit(Object obj2, Continuation continuation) {
                        function1.invoke(Boxing.boxBoolean(((Boolean) obj2).booleanValue()));
                        return Unit.INSTANCE;
                    }
                };
                this.label = 1;
                if (sharedFlow.collect(flowCollector, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            throw new KotlinNothingValueException();
        }
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.memories.data.pastmemory.LocalMemoryHelperImpl$setMemoriesEntranceStatus$1", f = "LocalMemoryHelperImpl.kt", i = {}, l = {142}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.memories.data.pastmemory.LocalMemoryHelperImpl$setMemoriesEntranceStatus$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes45.dex */
    public static final class C2432341 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ boolean $open;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C2432341(boolean z, Continuation<? super C2432341> continuation) {
            super(2, continuation);
            this.$open = z;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return LocalMemoryHelperImpl.this.new C2432341(this.$open, continuation);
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
                MutableSharedFlow mutableSharedFlow = (MutableSharedFlow) LocalMemoryHelperImpl.this.LIZIZ.getValue();
                Boolean boolBoxBoolean = Boxing.boxBoolean(this.$open);
                this.label = 1;
                if (mutableSharedFlow.emit(boolBoxBoolean, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return Unit.INSTANCE;
        }
    }

    public static boolean LJ(Context context) {
        if (TargetSdkAdaptKt.needAdaptToTarget34()) {
            if (!CreativePermissionManager.LJIILL(38, context)) {
                if (CreativePermissionManager.LJIIJ(38, context) && CreativePermissionManager.LJIIL(38, context)) {
                    return true;
                }
                return false;
            }
            return true;
        }
        if (TargetSdkAdaptKt.needAdaptToTarget33()) {
            if (CreativePermissionManager.LJIIJ(38, context) && CreativePermissionManager.LJIIL(38, context)) {
                return true;
            }
            return false;
        }
        return CreativePermissionManager.LJIIIZ(38, context);
    }

    public final void LJFF(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (ILAReverseExp.LIZ() || !checkLocalMemoryPermission(context) || !isMemoriesEntranceOpen()) {
            return;
        }
        ILAPreAggregateHelper iLAPreAggregateHelper = ILAPreAggregateHelper.LIZ;
        ILAPreAggregateHelper.LIZIZ(context);
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, MemoUtils.LIZ(), null, new LocalMemoryHelperImpl$runExtraTaskIfNeed$1$1(null), 2, null);
    }

    @Override // com.ss.android.ugc.aweme.services.social.memories.sharememories.ILocalMemoryHelper
    public final boolean checkLocalMemoryPermission(Context context) {
        if (context == null) {
            context = C765500Tth.LIZIZ();
        }
        if (!LJ(context)) {
            C1387700m6f.LIZ("LocalMemoryHelperImpl externalReadPermission not granted -> reclaim localMemoryAuthority -> local memory permission status reset to false.");
            reportPermissionIfNeeded(false);
            return false;
        }
        Boolean localMemoryAuthority = getLocalMemoryAuthority();
        if (localMemoryAuthority == null) {
            return false;
        }
        return localMemoryAuthority.booleanValue();
    }

    @Override // com.ss.android.ugc.aweme.services.social.memories.sharememories.ILocalMemoryHelper
    public final void showFlashbackCloseNotice(Activity context) {
        Intrinsics.checkNotNullParameter(context, "context");
        DuxPopupNotice.Companion companion = DuxPopupNotice.Companion;
        DuxPopupNotice.Builder builder = new DuxPopupNotice.Builder(context, new NoticeBiz() { // from class: X.18Og
        });
        builder.setLeftTextAttrs(new ALambdaS897S0100000_13(context, 559));
        builder.setLeftIconAttrs(new ALambdaS885S0100000_1(context, 213));
        builder.setRightIconAttrs(new ALambdaS475S0200000_2(context, builder, 39));
        builder.setEnableAutoDismiss(true);
        builder.setOutsideTouchable(true);
        builder.setDuration(PageSessionHandleDelay.DEFAULT);
        builder.build().show();
    }

    public static boolean LIZIZ(int i) {
        String str;
        String string;
        String strLIZJ = LIZJ();
        if (strLIZJ == null) {
            C1387700m6f.LIZ("LocalMemoryHelperImpl firstTimeLocalAuthorityHeld: false due to null userKey");
            return false;
        }
        if (i != 1) {
            if (i != 2) {
                str = "local_memory_past_today_first_token_";
            } else {
                str = "local_memory_past_month_first_token_";
            }
        } else {
            str = "local_memory_past_week_first_token_";
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append(strLIZJ);
        String strRelease = StringBuilderCache.release(sb);
        Keva kevaLIZIZ = C1387290m60.LIZIZ();
        if (kevaLIZIZ != null && (string = kevaLIZIZ.getString(strRelease, "")) != null && string.length() != 0) {
            boolean zAreEqual = Intrinsics.areEqual(C677030QaI.LIZIZ(i, C677030QaI.LIZJ()), string);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("LocalMemoryHelperImpl firstTimeLocalAuthorityHeld ");
            sb2.append(zAreEqual);
            sb2.append(" firstTimeLocalAuthority: ");
            sb2.append(string);
            C1387700m6f.LIZ(StringBuilderCache.release(sb2));
            return zAreEqual;
        }
        C1387700m6f.LIZ("LocalMemoryHelperImpl firstTimeLocalAuthorityHeld false because the user has never granted authority");
        return false;
    }

    public static void LJI(String str) {
        String string;
        Keva kevaLIZIZ;
        if (str == null) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("local_memory_past_today_first_token_");
        sb.append(str);
        String strRelease = StringBuilderCache.release(sb);
        Keva kevaLIZIZ2 = C1387290m60.LIZIZ();
        if (kevaLIZIZ2 != null) {
            string = kevaLIZIZ2.getString(strRelease, "");
        } else {
            string = null;
        }
        if ((string == null || string.length() == 0) && (kevaLIZIZ = C1387290m60.LIZIZ()) != null) {
            String strLIZIZ = C677030QaI.LIZIZ(0, C677030QaI.LIZJ());
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("LocalMemoryHelperImpl storeFirstAuthorityToken key: ");
            sb2.append(strRelease);
            sb2.append(" token: ");
            sb2.append(strLIZIZ);
            C1387700m6f.LIZ(StringBuilderCache.release(sb2));
            kevaLIZIZ.storeString(strRelease, strLIZIZ);
        }
    }

    @Override // com.ss.android.ugc.aweme.services.social.memories.sharememories.ILocalMemoryHelper
    public final Boolean getTargetSceneUserLocalMemoryAuthority(String scene) {
        Keva kevaLIZIZ;
        Intrinsics.checkNotNullParameter(scene, "scene");
        String strLIZJ = LIZJ();
        if (strLIZJ == null) {
            return Boolean.FALSE;
        }
        Keva kevaLIZIZ2 = C1387290m60.LIZIZ();
        if (kevaLIZIZ2 != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("local_memory_authority_granted_scene_");
            sb.append(scene);
            sb.append('_');
            sb.append(strLIZJ);
            if (kevaLIZIZ2.contains(StringBuilderCache.release(sb)) && (kevaLIZIZ = C1387290m60.LIZIZ()) != null) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("local_memory_authority_granted_scene_");
                sb2.append(scene);
                sb2.append('_');
                sb2.append(strLIZJ);
                return Boolean.valueOf(kevaLIZIZ.getBoolean(StringBuilderCache.release(sb2), false));
            }
            return null;
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.services.social.memories.sharememories.ILocalMemoryHelper
    public final void reportPermissionIfNeeded(boolean z) {
        Keva kevaLIZIZ;
        String strLIZJ = LIZJ();
        if (strLIZJ == null) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("last_time_permission_status_");
        sb.append(strLIZJ);
        String strRelease = StringBuilderCache.release(sb);
        Keva kevaLIZIZ2 = C1387290m60.LIZIZ();
        if (kevaLIZIZ2 != null && kevaLIZIZ2.contains(strRelease) && (kevaLIZIZ = C1387290m60.LIZIZ()) != null && kevaLIZIZ.getBoolean(strRelease, false) == z) {
            return;
        }
        ((PastMemoriesRequest) this.LIZ.getValue()).reportLocalPermission(!z ? 1 : 0).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS116S0100000_29((Function1) new ALambdaS9S1010000_29(z, strLIZJ, 0), 96), new AConsumerS116S0100000_29((Function1) new ALambdaS20S0010000_9(z, 2), 96));
    }

    @Override // com.ss.android.ugc.aweme.services.social.memories.sharememories.ILocalMemoryHelper
    public final void setLocalMemoryAuthority(boolean z) {
        Keva kevaLIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LocalMemoryHelperImpl setLocalMemoryAuthority ");
        sb.append(z);
        C1387700m6f.LIZ(StringBuilderCache.release(sb));
        String strLIZJ = LIZJ();
        if (strLIZJ == null) {
            return;
        }
        Keva kevaLIZIZ2 = C1387290m60.LIZIZ();
        if (kevaLIZIZ2 != null) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("local_memory_request_granted_");
            sb2.append(strLIZJ);
            String strRelease = StringBuilderCache.release(sb2);
            if (kevaLIZIZ2.contains(strRelease) && (kevaLIZIZ = C1387290m60.LIZIZ()) != null) {
                kevaLIZIZ.storeBoolean(strRelease, z);
            }
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("local_memory_request_granted_new");
            sb3.append(strLIZJ);
            String strRelease2 = StringBuilderCache.release(sb3);
            Keva kevaLIZIZ3 = C1387290m60.LIZIZ();
            if (kevaLIZIZ3 != null) {
                kevaLIZIZ3.storeBoolean(strRelease2, z);
            }
        }
        if (!z) {
            reportPermissionIfNeeded(false);
        }
    }

    @Override // com.ss.android.ugc.aweme.services.social.memories.sharememories.ILocalMemoryHelper
    public final void setMemoriesEntranceStatus(boolean z) {
        String strLIZJ = LIZJ();
        if (strLIZJ == null) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("local_flashback_switch_");
        sb.append(strLIZJ);
        C1387290m60.LIZIZ().storeBoolean(StringBuilderCache.release(sb), z);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("setMemoriesEntranceStatus: ");
        sb2.append(z);
        sb2.append(". ");
        C1387700m6f.LJII("LocalMemoryHelperImpl", StringBuilderCache.release(sb2));
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, null, null, new C2432341(z, null), 3, null);
    }

    @Override // com.ss.android.ugc.aweme.services.social.memories.sharememories.ILocalMemoryHelper
    public final boolean checkAlbumReadyWithoutCheckAuthority(Integer num) throws NumberFormatException {
        int iIntValue;
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = 0;
        }
        String memoryVersion = IExternalService.Companion.ensureReady().memoriesService().getMemoryVersion(Integer.valueOf(iIntValue));
        String finalVersion = getFinalVersion(memoryVersion);
        if (finalVersion != null) {
            memoryVersion = finalVersion;
        }
        Intrinsics.checkNotNullParameter(memoryVersion, "<this>");
        int iLJ = C677030QaI.LJ(memoryVersion);
        String strSubstring = memoryVersion.substring(0, 4);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        int i = Integer.parseInt(strSubstring);
        String strSubstring2 = memoryVersion.substring(4, 6);
        Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
        int i2 = Integer.parseInt(strSubstring2);
        String strSubstring3 = memoryVersion.substring(6, 8);
        Intrinsics.checkNotNullExpressionValue(strSubstring3, "substring(...)");
        String str = (String) new Pair(C677030QaI.LIZ(new Triple(Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(Integer.parseInt(strSubstring3))), iLJ, 0), Integer.valueOf(iLJ)).getFirst();
        C0LCR.LIZ.getClass();
        return C1387660m6b.LIZ().LJII(str);
    }

    @Override // com.ss.android.ugc.aweme.services.social.memories.sharememories.ILocalMemoryHelper
    public final String getFinalVersion(String version) {
        String string;
        String strRelease;
        Integer numValueOf;
        Intrinsics.checkNotNullParameter(version, "version");
        int iLJ = C677030QaI.LJ(version);
        String strLIZJ = LIZJ();
        String memoryVersion = null;
        if (strLIZJ == null) {
            return null;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("local_memory_final_version_");
        sb.append(strLIZJ);
        sb.append('_');
        sb.append(version);
        String strRelease2 = StringBuilderCache.release(sb);
        Keva kevaLIZIZ = C1387290m60.LIZIZ();
        if (kevaLIZIZ != null) {
            string = kevaLIZIZ.getString(strRelease2, "");
        } else {
            string = null;
        }
        if (string != null && string.length() != 0) {
            return string;
        }
        if (LIZIZ(iLJ)) {
            String strLIZJ2 = LIZJ();
            if (strLIZJ2 == null) {
                C1387700m6f.LIZ("LocalMemoryHelperImpl finalPastType unknown due to null userkey.");
                return null;
            }
            if (iLJ != 1) {
                if (iLJ != 2) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("local_memory_first_past_today_final_type_");
                    sb2.append(strLIZJ2);
                    strRelease = StringBuilderCache.release(sb2);
                } else {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("local_memory_first_past_month_final_type_");
                    sb3.append(strLIZJ2);
                    strRelease = StringBuilderCache.release(sb3);
                }
            } else {
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("local_memory_first_past_week_final_type_");
                sb4.append(strLIZJ2);
                strRelease = StringBuilderCache.release(sb4);
            }
            Keva kevaLIZIZ2 = C1387290m60.LIZIZ();
            if (kevaLIZIZ2 != null && (numValueOf = Integer.valueOf(kevaLIZIZ2.getInt(strRelease, -1))) != null && numValueOf.intValue() != -1) {
                StringBuilder sb5 = StringBuilderCache.get();
                sb5.append("LocalMemoryHelperImpl user: ");
                sb5.append(strLIZJ2);
                sb5.append(" hit pastType: ");
                sb5.append(iLJ);
                sb5.append(" final pastType: ");
                sb5.append(numValueOf);
                sb5.append(" for first authority");
                C1387700m6f.LIZ(StringBuilderCache.release(sb5));
                int iIntValue = numValueOf.intValue();
                if (iIntValue != -1) {
                    memoryVersion = IExternalService.Companion.ensureReady().memoriesService().getMemoryVersion(Integer.valueOf(iIntValue));
                    Keva kevaLIZIZ3 = C1387290m60.LIZIZ();
                    if (kevaLIZIZ3 != null) {
                        kevaLIZIZ3.storeString(strRelease2, memoryVersion);
                        return memoryVersion;
                    }
                }
            } else {
                C1387700m6f.LIZ("LocalMemoryHelperImpl finalPastType not stored in keva.");
                return null;
            }
        }
        return memoryVersion;
    }

    /* JADX WARN: Type inference failed for: r0v21, types: [T, X.0QaE] */
    /* JADX WARN: Type inference failed for: r0v6, types: [T, X.0QaE] */
    @Override // com.ss.android.ugc.aweme.services.social.memories.sharememories.ILocalMemoryHelper
    public final LocalMemoryInfo getLocalMemoryInfo(final Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        boolean zLJIIJJI = CreativePermissionManager.LJIIJJI(38, context);
        Boolean localMemoryAuthority = getLocalMemoryAuthority();
        LocalMemoryInfo localMemoryInfo = null;
        if (!Intrinsics.areEqual(localMemoryAuthority, Boolean.FALSE) && zLJIIJJI) {
            if (localMemoryAuthority == null) {
                C1387700m6f.LIZ("LocalMemoryHelperImpl getLocalMemoryInfo: null due to localMemoryAuthority is null and not hit test");
                return null;
            }
            final Ref.ObjectRef objectRef = new Ref.ObjectRef();
            ?? LIZIZ = C677010QaG.LIZIZ(0, C677030QaI.LIZJ());
            objectRef.element = LIZIZ;
            Integer numLIZ = C535250KsC.LIZ(LIZIZ.LJI);
            if (numLIZ != null) {
                objectRef.element = C677010QaG.LIZIZ(numLIZ.intValue(), C677030QaI.LIZJ());
            }
            final String memoryVersion = IExternalService.Companion.ensureReady().memoriesService().getMemoryVersion(0);
            try {
                localMemoryInfo = (LocalMemoryInfo) Single.create(new SingleOnSubscribe() { // from class: com.ss.android.ugc.aweme.memories.data.pastmemory.LocalMemoryHelperImpl$getLocalMemoryInfo$info$1
                    @Override // io.reactivex.SingleOnSubscribe
                    public final void subscribe(SingleEmitter<LocalMemoryInfo> emitter) {
                        Intrinsics.checkNotNullParameter(emitter, "emitter");
                        ALambdaS111S1200000_29 aLambdaS111S1200000_29 = new ALambdaS111S1200000_29(this, (LocalMemoryHelperImpl) memoryVersion, (String) emitter, (SingleEmitter<LocalMemoryInfo>) 2);
                        C0LCR.LIZ.getClass();
                        Pair<Boolean, LocalData> pairLJI = C1387660m6b.LIZ().LJI(context, objectRef.element, aLambdaS111S1200000_29);
                        if (pairLJI.getFirst().booleanValue()) {
                            aLambdaS111S1200000_29.invoke(pairLJI.getSecond());
                        }
                    }
                }).blockingGet();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.mem1.dat.pas.loc56", "glocmem2i", "java/lang/Throwable", ProfileManager.VERSION);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("LocalMemoryHelperImpl getLocalMemoryInfo: error! ");
                sb.append(th.getMessage());
                C1387700m6f.LJ(StringBuilderCache.release(sb));
            }
            LJFF(context);
            return localMemoryInfo;
        }
        C1387700m6f.LIZ("LocalMemoryHelperImpl getLocalMemoryInfo: null due to not authorized");
        return null;
    }

    @Override // com.ss.android.ugc.aweme.services.social.memories.sharememories.ILocalMemoryHelper
    public final LocalMemoryInfo getThemeVideoCover(List<MemoriesThemeVideoServerInfo> list) {
        Object next;
        Intrinsics.checkNotNullParameter(list, "list");
        if (!PastMemoryThemeVideo.LIZ() || ILAReverseExp.LIZ() || list.isEmpty()) {
            return null;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        boolean zLJIIJJI = CreativePermissionManager.LJIIJJI(38, C2268221DjV.LIZIZ());
        if (Intrinsics.areEqual(getLocalMemoryAuthority(), Boolean.TRUE) && zLJIIJJI) {
            ILASDKInitializer.LIZ.LIZIZ();
            C1387700m6f.LJII("LocalMemoryHelperImpl", "[getThemeVideoCover] start.");
            for (MemoriesThemeVideoServerInfo memoriesThemeVideoServerInfo : list) {
                List<String> assetIDs = memoriesThemeVideoServerInfo.getAssetIDs();
                if (assetIDs == null) {
                    assetIDs = CollectionsKt__CollectionsKt.emptyList();
                }
                if (!assetIDs.isEmpty()) {
                    ILASDKImpl iLASDKImpl = C1776050wD2.LIZ;
                    iLASDKImpl.getClass();
                    StringVector stringVector = new StringVector();
                    stringVector.addAll(assetIDs);
                    StringVector stringVectorLJFF = iLASDKImpl.LJFF(stringVector, PastMemoryThemeVideoConfig.LIZ().LJIIIIZZ());
                    StringAssetMap stringAssetMapLJIIIIZZ = iLASDKImpl.LJIIIIZZ(stringVectorLJFF);
                    ArrayList arrayList = new ArrayList();
                    Iterator<T> it = assetIDs.iterator();
                    while (it.hasNext()) {
                        Object obj = stringAssetMapLJIIIIZZ.get(it.next());
                        if (obj != null) {
                            arrayList.add(obj);
                        }
                    }
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("[getThemeVideoCover] source size:");
                    sb.append(assetIDs.size());
                    sb.append(" filter similarity size:");
                    sb.append(stringVectorLJFF.size());
                    sb.append(" final size:");
                    sb.append(arrayList.size());
                    sb.append(' ');
                    C1387700m6f.LJII("LocalMemoryHelperImpl", StringBuilderCache.release(sb));
                    if (arrayList.size() >= ((Number) PastMemoryVideoMinSlotCount.LIZ.getValue()).intValue()) {
                        Iterator it2 = arrayList.iterator();
                        while (true) {
                            if (it2.hasNext()) {
                                next = it2.next();
                                Asset asset = (Asset) next;
                                if (asset.getMedia_type_() != AssetMediaType.kAssetTypeVideo || (asset.getDuration_ms_() >= PastMemoryThemeVideoConfig.LIZ().LJIJ() && asset.getDuration_ms_() <= PastMemoryThemeVideoConfig.LIZ().LJIIZILJ())) {
                                    ILAAlbumAggregateRepo.LIZ.getClass();
                                    if (ILAAlbumAggregateRepo.LIZ(asset)) {
                                        break;
                                    }
                                }
                            } else {
                                next = null;
                                break;
                            }
                        }
                        Asset asset2 = (Asset) next;
                        if (asset2 != null) {
                            C1387700m6f.LJI("[LocalMemoryHelperImpl] found theme video cover, cost:" + (System.currentTimeMillis() - jCurrentTimeMillis));
                            BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new C2432311(memoriesThemeVideoServerInfo, null), 2, null);
                            MemoriesPlayerMob.LJIJJ(System.currentTimeMillis() - jCurrentTimeMillis, arrayList, memoriesThemeVideoServerInfo);
                            LocalMemoryInfo localMemoryInfoLJII = LJII(C677000QaF.LJ(asset2, 0.0d), IMemoriesService.DefaultImpls.getMemoryVersion$default(IExternalService.Companion.ensureReady().memoriesService(), null, 1, null));
                            return localMemoryInfoLJII.copy(localMemoryInfoLJII.cover, localMemoryInfoLJII.coverWH, localMemoryInfoLJII.click, localMemoryInfoLJII.showDay, localMemoryInfoLJII.version, "往日回忆", localMemoryInfoLJII.closeItemIcon, localMemoryInfoLJII.closeItemIconDark, C2268221DjV.LIZIZ().getResources().getString(R.string.__res_0x7f1157a4) + "往日回忆", localMemoryInfoLJII.taken);
                        }
                    } else {
                        continue;
                    }
                }
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("[getThemeVideoCover] not found theme video cover, return null! cost:");
            sb2.append(System.currentTimeMillis() - jCurrentTimeMillis);
            C1387700m6f.LJII("LocalMemoryHelperImpl", StringBuilderCache.release(sb2));
            MemoriesPlayerMob.LJIJJ(System.currentTimeMillis() - jCurrentTimeMillis, CollectionsKt__CollectionsKt.emptyList(), null);
            return null;
        }
        C1387700m6f.LJII("LocalMemoryHelperImpl", "[getThemeVideoCover] null due to not authorized.");
        return null;
    }

    @Override // com.ss.android.ugc.aweme.services.social.memories.sharememories.ILocalMemoryHelper
    public final boolean checkAlbumReady(Context context, Integer num) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (!checkLocalMemoryPermission(context)) {
            C1387700m6f.LIZ("LocalMemoryHelperImpl checkAlbumReady: null due to not authorized");
            return false;
        }
        return checkAlbumReadyWithoutCheckAuthority(num);
    }

    public final void LIZLLL(Context context, C676990QaE aggregationInfo) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(aggregationInfo, "aggregationInfo");
        if (!checkLocalMemoryPermission(context)) {
            C1387700m6f.LIZ("LocalMemoryHelperImpl can't prepareLocalMemories due to not authorized yet");
        } else {
            C0LCR.LIZ.getClass();
            C1387660m6b.LIZ().LIZ(context, aggregationInfo);
        }
    }

    @Override // com.ss.android.ugc.aweme.services.social.memories.sharememories.ILocalMemoryHelper
    public final void setFinalVersion(String expectedVersion, String finalVersion) {
        Intrinsics.checkNotNullParameter(expectedVersion, "expectedVersion");
        Intrinsics.checkNotNullParameter(finalVersion, "finalVersion");
        String strLIZJ = LIZJ();
        if (strLIZJ == null) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("local_memory_final_version_");
        sb.append(strLIZJ);
        sb.append('_');
        sb.append(expectedVersion);
        String strRelease = StringBuilderCache.release(sb);
        Keva kevaLIZIZ = C1387290m60.LIZIZ();
        if (kevaLIZIZ != null) {
            kevaLIZIZ.storeString(strRelease, finalVersion);
        }
    }

    public static LocalMemoryInfo LJII(LocalData localData, String str) {
        C1387540m6P c1387540m6P = (C1387540m6P) HideTopOnLinePastMemorySettings.LIZIZ.getValue();
        if (c1387540m6P == null) {
            c1387540m6P = new C1387540m6P(null, null, null);
        }
        return new LocalMemoryInfo(localData.getUri(), new Pair(Integer.valueOf(localData.getWidth()), Integer.valueOf(localData.getHeight())), 0, 0, C700900RUn.LIZ(str), "往年今日", c1387540m6P.LIZ(), c1387540m6P.LIZIZ(), c1387540m6P.LIZJ(), Long.valueOf(localData.getTaken()));
    }

    public final void LIZ(FragmentActivity activity, final Function1<? super Boolean, Unit> onResult) {
        String[] strArr;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(onResult, "onResult");
        if (!LJ(activity)) {
            if (TargetSdkAdaptKt.needAdaptToTarget34()) {
                strArr = new String[]{"android.permission.READ_MEDIA_IMAGES", "android.permission.READ_MEDIA_VIDEO", "android.permission.READ_MEDIA_VISUAL_USER_SELECTED"};
            } else if (TargetSdkAdaptKt.needAdaptToTarget33()) {
                strArr = new String[]{"android.permission.READ_MEDIA_IMAGES", "android.permission.READ_MEDIA_VIDEO"};
            } else {
                strArr = new String[]{"android.permission.READ_EXTERNAL_STORAGE"};
            }
            PermissionUtils.LIZLLL(activity, strArr, 38, new ALambdaS832S0100000_1(onResult, (Function1<? super Boolean, Unit>) 341), new Function1<Bundle, Unit>() { // from class: com.ss.android.ugc.aweme.memories.data.pastmemory.LocalMemoryHelperImpl$checkStoragePermission$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Bundle bundle) {
                    onResult.invoke(Boolean.FALSE);
                    return Unit.INSTANCE;
                }
            }, new ALambdaS345S0300000_29(this, (LocalMemoryHelperImpl) activity, (FragmentActivity) onResult, (Function1<? super Boolean, Unit>) 0));
            return;
        }
        onResult.invoke(Boolean.TRUE);
    }

    @Override // com.ss.android.ugc.aweme.services.social.memories.sharememories.ILocalMemoryHelper
    public final void setUserLocalMemoryAuthority(boolean z, String str) {
        Keva kevaLIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LocalMemoryHelperImpl setUserLocalMemoryAuthority ");
        sb.append(z);
        C1387700m6f.LJI(StringBuilderCache.release(sb));
        String strLIZJ = LIZJ();
        if (strLIZJ == null) {
            return;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("local_memory_authority_granted_");
        sb2.append(strLIZJ);
        String strRelease = StringBuilderCache.release(sb2);
        Keva kevaLIZIZ2 = C1387290m60.LIZIZ();
        if (kevaLIZIZ2 != null) {
            kevaLIZIZ2.storeBoolean(strRelease, z);
        }
        if (StringExtKt.isNotNullOrEmpty(str) && (kevaLIZIZ = C1387290m60.LIZIZ()) != null) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("local_memory_authority_granted_scene_");
            sb3.append(str);
            sb3.append('_');
            sb3.append(strLIZJ);
            kevaLIZIZ.storeBoolean(StringBuilderCache.release(sb3), z);
        }
    }

    @Override // com.ss.android.ugc.aweme.services.social.memories.sharememories.ILocalMemoryHelper
    public final void showPermissionForbidDialog(Context context, Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(context, "context");
        C1DRD c1drd = new C1DRD();
        c1drd.LIZ.LJIILL = false;
        c1drd.LIZ.LIZ = context.getString(R.string.__res_0x7f1157ac);
        c1drd.LIZIZ(context.getString(R.string.__res_0x7f11745c), new ACListenerS553S0100000_29(context, 3));
        c1drd.LIZ(context.getString(R.string.__res_0x7f11745a), new ACListenerS552S0100000_28(function0, 11));
        CreativeStyleDialogFactory.LIZ(context, 1814, c1drd).show();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v22, types: [T, X.0QaE] */
    /* JADX WARN: Type inference failed for: r0v7, types: [T, X.0QaE] */
    @Override // com.ss.android.ugc.aweme.services.social.memories.sharememories.ILocalMemoryHelper
    public final Result getLocalMemoryInfo(final Context context, final Function1<? super Result.Known, Unit> function1) {
        Intrinsics.checkNotNullParameter(context, "context");
        boolean zLJIIJJI = CreativePermissionManager.LJIIJJI(38, context);
        Boolean localMemoryAuthority = getLocalMemoryAuthority();
        LocalMemoryInfo localMemoryInfoLJII = null;
        if (!Intrinsics.areEqual(localMemoryAuthority, Boolean.FALSE) && zLJIIJJI) {
            if (localMemoryAuthority == null) {
                C1387700m6f.LIZ("LocalMemoryHelperImpl getLocalMemoryInfo: null due to localMemoryAuthority is null and not hit test");
                return new Result.Known(null);
            }
            final Ref.ObjectRef objectRef = new Ref.ObjectRef();
            ?? LIZIZ = C677010QaG.LIZIZ(0, C677030QaI.LIZJ());
            objectRef.element = LIZIZ;
            Integer numLIZ = C535250KsC.LIZ(LIZIZ.LJI);
            if (numLIZ != null) {
                objectRef.element = C677010QaG.LIZIZ(numLIZ.intValue(), C677030QaI.LIZJ());
            }
            final String memoryVersion = IExternalService.Companion.ensureReady().memoriesService().getMemoryVersion(0);
            C0LCR.LIZ.getClass();
            Pair<Boolean, LocalData> pairLJI = C1387660m6b.LIZ().LJI(context, (C676990QaE) objectRef.element, new Function1<LocalData, Unit>() { // from class: com.ss.android.ugc.aweme.memories.data.pastmemory.LocalMemoryHelperImpl$getLocalMemoryInfo$queryResult$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(LocalData localData) {
                    LocalMemoryInfo localMemoryInfoLJII2;
                    LocalData localData2 = localData;
                    if (localData2 != null) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("will refreshTopOnLine after ");
                        sb.append(objectRef.element.LJI);
                        sb.append(" get!");
                        C1387700m6f.LJ(StringBuilderCache.release(sb));
                    }
                    Function1<Result.Known, Unit> function12 = function1;
                    if (function12 != null) {
                        if (localData2 != null) {
                            LocalMemoryHelperImpl localMemoryHelperImpl = this;
                            String str = memoryVersion;
                            localMemoryHelperImpl.getClass();
                            localMemoryInfoLJII2 = LocalMemoryHelperImpl.LJII(localData2, str);
                        } else {
                            localMemoryInfoLJII2 = null;
                        }
                        function12.invoke(new Result.Known(localMemoryInfoLJII2));
                    }
                    this.LJFF(context);
                    return Unit.INSTANCE;
                }
            });
            if (pairLJI.getFirst().booleanValue()) {
                LocalData second = pairLJI.getSecond();
                if (second != null) {
                    localMemoryInfoLJII = LJII(second, memoryVersion);
                }
                return new Result.Known(localMemoryInfoLJII);
            }
            return Result.UnKnown.INSTANCE;
        }
        C1387700m6f.LIZ("LocalMemoryHelperImpl getLocalMemoryInfo: null due to not authorized");
        return new Result.Known(null);
    }

    @Override // com.ss.android.ugc.aweme.services.social.memories.sharememories.ILocalMemoryHelper
    public final Result getLocalMemoryCover(Context context, LaunchConfig launchConfig, Function1<? super Result.Known, Unit> function1) {
        String uri;
        long j;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(launchConfig, "launchConfig");
        boolean zLJIIJJI = CreativePermissionManager.LJIIJJI(38, context);
        if (Intrinsics.areEqual(getLocalMemoryAuthority(), Boolean.TRUE) && zLJIIJJI) {
            C676990QaE c676990QaELIZLLL = C677010QaG.LIZLLL(launchConfig);
            long jCurrentTimeMillis = System.currentTimeMillis();
            C0LCR.LIZ.getClass();
            LocalMemoryInfo localMemoryInfoLJII = null;
            if (C1387660m6b.LIZ().LIZJ(c676990QaELIZLLL.LJI)) {
                boolean zLJII = C1387660m6b.LIZ().LJII(c676990QaELIZLLL.LJI);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("[LocalMemoryHelperImpl:getLocalMemoryCover] album:");
                sb.append(c676990QaELIZLLL.LJI);
                sb.append(" isValid:");
                sb.append(zLJII);
                C1387700m6f.LIZ(StringBuilderCache.release(sb));
                if (!zLJII) {
                    if (function1 != null) {
                        function1.invoke(new Result.Known(null));
                    }
                    return new Result.Known(null);
                }
                Ref.BooleanRef booleanRef = new Ref.BooleanRef();
                Pair<Boolean, LocalData> pairLJI = C1387660m6b.LIZ().LJI(context, c676990QaELIZLLL, new ALambdaS6S0400100_29(booleanRef, (Ref.BooleanRef) function1, (Function1<? super Result.Known, Unit>) this, (LocalMemoryHelperImpl) jCurrentTimeMillis, (long) c676990QaELIZLLL, (C676990QaE) 1));
                if (pairLJI.getFirst().booleanValue()) {
                    long jCurrentTimeMillis2 = System.currentTimeMillis();
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("[LocalMemoryHelperImpl:getLocalMemoryCover] cover:");
                    LocalData second = pairLJI.getSecond();
                    if (second != null) {
                        uri = second.getUri();
                    } else {
                        uri = null;
                    }
                    sb2.append(uri);
                    sb2.append(" cost:");
                    long j2 = jCurrentTimeMillis2 - jCurrentTimeMillis;
                    sb2.append(j2);
                    C1387700m6f.LJI(StringBuilderCache.release(sb2));
                    if (pairLJI.getSecond() != null) {
                        j = 1;
                    } else {
                        j = 0;
                    }
                    MemoriesPlayerMob.LIZIZ(j2, j, "query_cover", c676990QaELIZLLL.LJI, AFLambdaS365S0000000_12.get$arr$(507));
                    if (pairLJI.getSecond() == null) {
                        BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookDefault(), null, new AnonymousClass1(booleanRef, function1, null), 2, null);
                    }
                    LocalData second2 = pairLJI.getSecond();
                    if (second2 != null) {
                        localMemoryInfoLJII = LJII(second2, "2024");
                    }
                    return new Result.Known(localMemoryInfoLJII);
                }
                return new Result.Known(null);
            }
            if (((Boolean) SkyLightAggregateEnable.LIZ.getValue()).booleanValue()) {
                BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookDefault(), null, new AnonymousClass2(context, c676990QaELIZLLL, null), 2, null);
            }
            return Result.UnKnown.INSTANCE;
        }
        C1387700m6f.LIZ("LocalMemoryHelperImpl getLocalMemoryInfo: null due to not authorized");
        return Result.UnKnown.INSTANCE;
    }

    @Override // com.ss.android.ugc.aweme.services.social.memories.sharememories.ILocalMemoryHelper
    public final void ensureLocalMemoryCanShow(FragmentActivity activity, String showFrom, LaunchConfig launchConfig, Function2<? super Boolean, ? super Boolean, Unit> permissionCallback) {
        Mob mob;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(showFrom, "showFrom");
        Intrinsics.checkNotNullParameter(permissionCallback, "permissionCallback");
        if (checkLocalMemoryPermission(activity) || (launchConfig != null && Intrinsics.areEqual(launchConfig.getScene(), "pub_anniversary_recall"))) {
            permissionCallback.invoke(Boolean.TRUE, Boolean.FALSE);
            return;
        }
        C0LCR.LIZ.getClass();
        C1387660m6b.LIZ().LIZIZ(activity);
        C1387980m77 c1387980m77 = PastMemoryGuideFragment.Companion;
        ALambdaS252S0300000_29 aLambdaS252S0300000_29 = new ALambdaS252S0300000_29(this, (LocalMemoryHelperImpl) activity, (FragmentActivity) permissionCallback, (Function2<? super Boolean, ? super Boolean, Unit>) 14);
        ALambdaS554S0200000_29 aLambdaS554S0200000_29 = new ALambdaS554S0200000_29(this, (LocalMemoryHelperImpl) permissionCallback, (Function2<? super Boolean, ? super Boolean, Unit>) 42);
        ALambdaS554S0200000_29 aLambdaS554S0200000_292 = new ALambdaS554S0200000_29(this, (LocalMemoryHelperImpl) permissionCallback, (Function2<? super Boolean, ? super Boolean, Unit>) 43);
        c1387980m77.getClass();
        C1387980m77.LIZ(activity, aLambdaS252S0300000_29, aLambdaS554S0200000_29, aLambdaS554S0200000_292, launchConfig);
        if (launchConfig != null && ((mob = launchConfig.getMob()) == null || mob.getMobTitle() == null)) {
            launchConfig.getScene();
        }
        MemoriesPlayerMob.LJII(showFrom, launchConfig);
    }
}
