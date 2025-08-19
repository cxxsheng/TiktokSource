package com.ss.android.ugc.aweme.feed.resolution;

import X.C0ZVG;
import X.C923680a2F;
import Y.AObjectS109S1100000_22;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.android.live.GsonHelper;
import com.bytedance.android.live.feature.api.FeatureType;
import com.bytedance.android.live.feature.api.IFeatureService;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient;
import com.bytedance.android.livesdkapi.roomplayer.IRoomEventHub;
import com.bytedance.android.livesdkapi.service.ILiveService;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.ss.android.ugc.aweme.feed.resolution.PreviewAutoResolution;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Map;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.feed.resolution.PreviewAutoResolution$onFirstFrame$1$1", f = "PreviewAutoResolution.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes16.dex */
public final class PreviewAutoResolution$onFirstFrame$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Ref.ObjectRef<Map<String, String>> $map;
    public final /* synthetic */ C0ZVG $playerContext;
    public final /* synthetic */ ILiveService $service;
    public int label;
    public final /* synthetic */ PreviewAutoResolution this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PreviewAutoResolution$onFirstFrame$1$1(Ref.ObjectRef<Map<String, String>> objectRef, C0ZVG c0zvg, PreviewAutoResolution previewAutoResolution, ILiveService iLiveService, Continuation<? super PreviewAutoResolution$onFirstFrame$1$1> continuation) {
        super(2, continuation);
        this.$map = objectRef;
        this.$playerContext = c0zvg;
        this.this$0 = previewAutoResolution;
        this.$service = iLiveService;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PreviewAutoResolution$onFirstFrame$1$1(this.$map, this.$playerContext, this.this$0, this.$service, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        final String strLIZLLL;
        String currentResolution;
        ILivePlayerClient iLivePlayerClient;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            final C923680a2F c923680a2F = (C923680a2F) GsonProtectorUtils.fromJson(GsonHelper.get(), this.$map.element.toString(), C923680a2F.class);
            if (c923680a2F != null) {
                final C0ZVG c0zvg = this.$playerContext;
                final PreviewAutoResolution previewAutoResolution = this.this$0;
                final ILiveService iLiveService = this.$service;
                if (c923680a2F.LIZ() > 0 && (strLIZLLL = c923680a2F.LIZLLL()) != null && strLIZLLL.length() > 0) {
                    if (c0zvg != null && (iLivePlayerClient = c0zvg.c) != null) {
                        currentResolution = iLivePlayerClient.getCurrentResolution();
                    } else {
                        currentResolution = null;
                    }
                    if (!Intrinsics.areEqual(strLIZLLL, currentResolution) && previewAutoResolution.LIZLLL == null) {
                        Runnable runnable = new Runnable() { // from class: X.0ZNn
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                ILivePlayerClient iLivePlayerClient2;
                                LifecycleOwner lifecycleOwner;
                                ILivePlayerClient iLivePlayerClient3;
                                IRoomEventHub eventHub;
                                MutableLiveData<Integer> smoothSwitchResolutionError;
                                ILivePlayerClient iLivePlayerClient4;
                                C0ZVG c0zvg2 = c0zvg;
                                if (c0zvg2 != null && (iLivePlayerClient4 = c0zvg2.c) != null) {
                                    iLivePlayerClient4.smoothSwitchResolution(strLIZLLL, c923680a2F.LIZJ(), false);
                                }
                                C0ZVG c0zvg3 = c0zvg;
                                if (c0zvg3 != null && (iLivePlayerClient2 = c0zvg3.c) != null && (lifecycleOwner = iLivePlayerClient2.getLifecycleOwner()) != null) {
                                    C0ZVG c0zvg4 = c0zvg;
                                    String str = strLIZLLL;
                                    PreviewAutoResolution previewAutoResolution2 = previewAutoResolution;
                                    AObjectS109S1100000_22 aObjectS109S1100000_22 = new AObjectS109S1100000_22(c0zvg4, str, 1);
                                    previewAutoResolution2.LIZJ = aObjectS109S1100000_22;
                                    if (c0zvg4 != null && (iLivePlayerClient3 = c0zvg4.c) != null && (eventHub = iLivePlayerClient3.getEventHub()) != null && (smoothSwitchResolutionError = eventHub.getSmoothSwitchResolutionError()) != null) {
                                        smoothSwitchResolutionError.observe(lifecycleOwner, aObjectS109S1100000_22);
                                    }
                                }
                            }
                        };
                        previewAutoResolution.LIZLLL = runnable;
                        Boxing.boxBoolean(previewAutoResolution.LIZIZ.postDelayed(runnable, c923680a2F.LIZ()));
                        if (previewAutoResolution.LJ == null) {
                            Runnable runnable2 = new Runnable() { // from class: X.0ZNj
                                public CallbackRunnable _d_p;

                                @Override // java.lang.Runnable
                                public final void run() {
                                    String currentResolution2;
                                    ILiveService iLiveService2;
                                    InterfaceC902890ZNk featureOuterService;
                                    IFeatureService iFeatureServiceLIZ;
                                    InterfaceC912590ZkM featureManager;
                                    InterfaceC902890ZNk featureOuterService2;
                                    IFeatureService iFeatureServiceLIZ2;
                                    InterfaceC912590ZkM featureManager2;
                                    ILivePlayerClient iLivePlayerClient2;
                                    C0ZVG c0zvg2 = c0zvg;
                                    if (c0zvg2 != null && (iLivePlayerClient2 = c0zvg2.c) != null) {
                                        currentResolution2 = iLivePlayerClient2.getCurrentResolution();
                                    } else {
                                        currentResolution2 = null;
                                    }
                                    if (!Intrinsics.areEqual(currentResolution2, strLIZLLL) && (iLiveService2 = iLiveService) != null && (featureOuterService = iLiveService2.getFeatureOuterService()) != null && (iFeatureServiceLIZ = ((C902900ZNl) featureOuterService).LIZ()) != null && (featureManager = iFeatureServiceLIZ.getFeatureManager()) != null) {
                                        ILiveService iLiveService3 = iLiveService;
                                        int iIntValue = 0;
                                        if (iLiveService3 != null && (featureOuterService2 = iLiveService3.getFeatureOuterService()) != null && (iFeatureServiceLIZ2 = ((C902900ZNl) featureOuterService2).LIZ()) != null && (featureManager2 = iFeatureServiceLIZ2.getFeatureManager()) != null) {
                                            iIntValue = ((Number) featureManager2.getFeature("preview_switch_result_fail", 0)).intValue();
                                        }
                                        featureManager.LJIILL("preview_switch_result_fail", Integer.valueOf(iIntValue + 1), FeatureType.MONITOR);
                                    }
                                }
                            };
                            previewAutoResolution.LJ = runnable2;
                            previewAutoResolution.LIZIZ.postDelayed(runnable2, c923680a2F.LIZ() + c923680a2F.LIZIZ());
                        }
                    }
                }
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
