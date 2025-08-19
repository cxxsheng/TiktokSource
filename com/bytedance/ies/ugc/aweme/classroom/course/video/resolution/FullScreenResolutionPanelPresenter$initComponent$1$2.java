package com.bytedance.ies.ugc.aweme.classroom.course.video.resolution;

import X.C842180Wu5;
import X.C842800Wv5;
import X.InterfaceC842820Wv7;
import X.InterfaceC843780Wwf;
import com.bytedance.classroom.hostapi.dependency.video.IEPVideoResolution;
import java.util.ArrayList;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

@DebugMetadata(c = "com.bytedance.ies.ugc.aweme.classroom.course.video.resolution.FullScreenResolutionPanelPresenter$initComponent$1$2", f = "FullScreenResolutionPanelPresenter.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes14.dex */
public final class FullScreenResolutionPanelPresenter$initComponent$1$2 extends SuspendLambda implements Function2<Boolean, Continuation<? super Unit>, Object> {
    public /* synthetic */ boolean Z$0;
    public int label;
    public final /* synthetic */ FullScreenResolutionPanelPresenter this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FullScreenResolutionPanelPresenter$initComponent$1$2(FullScreenResolutionPanelPresenter fullScreenResolutionPanelPresenter, Continuation<? super FullScreenResolutionPanelPresenter$initComponent$1$2> continuation) {
        super(2, continuation);
        this.this$0 = fullScreenResolutionPanelPresenter;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        FullScreenResolutionPanelPresenter$initComponent$1$2 fullScreenResolutionPanelPresenter$initComponent$1$2 = new FullScreenResolutionPanelPresenter$initComponent$1$2(this.this$0, continuation);
        fullScreenResolutionPanelPresenter$initComponent$1$2.Z$0 = ((Boolean) obj).booleanValue();
        return fullScreenResolutionPanelPresenter$initComponent$1$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Boolean bool, Continuation<? super Unit> continuation) {
        return invoke(bool.booleanValue(), continuation);
    }

    public final Object invoke(boolean z, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(Boolean.valueOf(z), continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        InterfaceC842820Wv7 videoStateInquirer;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            boolean z = this.Z$0;
            FullScreenResolutionPanelPresenter fullScreenResolutionPanelPresenter = this.this$0;
            if (fullScreenResolutionPanelPresenter.f7605m) {
                if (z) {
                    InterfaceC843780Wwf interfaceC843780WwfLIZIZ = C842180Wu5.LIZIZ(fullScreenResolutionPanelPresenter);
                    if (interfaceC843780WwfLIZIZ != null && (videoStateInquirer = interfaceC843780WwfLIZIZ.getVideoStateInquirer()) != null) {
                        List<IEPVideoResolution> newSource = videoStateInquirer.LIZLLL();
                        if (newSource == null) {
                            newSource = CollectionsKt__CollectionsJVMKt.listOf(IEPVideoResolution.SuperHigh);
                        }
                        IEPVideoResolution targetResolution = videoStateInquirer.getCurrentResolution();
                        if (targetResolution == null) {
                            targetResolution = IEPVideoResolution.SuperHigh;
                        }
                        C842800Wv5 c842800Wv5 = (C842800Wv5) fullScreenResolutionPanelPresenter.r.getValue();
                        c842800Wv5.getClass();
                        Intrinsics.checkNotNullParameter(newSource, "newSource");
                        Intrinsics.checkNotNullParameter(targetResolution, "targetResolution");
                        if (!Intrinsics.areEqual(newSource, c842800Wv5.a) || targetResolution != c842800Wv5.b) {
                            ((ArrayList) c842800Wv5.a).clear();
                            ((ArrayList) c842800Wv5.a).addAll(newSource);
                            c842800Wv5.b = targetResolution;
                            c842800Wv5.notifyDataSetChanged();
                        }
                    }
                    this.this$0.showWithAnimation();
                } else {
                    fullScreenResolutionPanelPresenter.w0();
                }
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
