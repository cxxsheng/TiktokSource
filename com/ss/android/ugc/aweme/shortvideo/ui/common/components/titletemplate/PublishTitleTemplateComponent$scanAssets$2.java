package com.ss.android.ugc.aweme.shortvideo.ui.common.components.titletemplate;

import X.AbstractC1867680yap;
import X.AbstractC1867800yb1;
import X.C1776050wD2;
import X.C1867690yaq;
import com.bytedance.ilasdk.internal.ILASDKImpl;
import com.bytedance.ilasdk.jni.Asset;
import com.bytedance.ilasdk.jni.AssetVector;
import com.bytedance.ilasdk.jni.ModelType;
import com.bytedance.ilasdk.jni.ScanResult;
import com.bytedance.ilasdk.jni.ScanScene;
import com.bytedance.ilasdk.jni.StringIntMap;
import com.bytedance.ilasdk.jni.StringVector;
import com.bytedance.ilasdk.jni.Tag;
import com.bytedance.ilasdk.jni.TagVector;
import java.util.Iterator;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS371S0000000_16;
import kotlin.jvm.internal.ALambdaS110S1000000_12;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt___SequencesKt;
import kotlinx.coroutines.channels.ChannelsKt;
import kotlinx.coroutines.channels.ProduceKt;
import kotlinx.coroutines.channels.ProducerScope;
import kotlinx.coroutines.channels.SendChannel;

@DebugMetadata(c = "com.ss.android.ugc.aweme.shortvideo.ui.common.components.titletemplate.PublishTitleTemplateComponent$scanAssets$2", f = "PublishTitleTemplateComponent.kt", i = {}, l = {163}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes32.dex */
public final class PublishTitleTemplateComponent$scanAssets$2 extends SuspendLambda implements Function2<ProducerScope<? super Tag>, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Sequence<String> $framePath;
    public /* synthetic */ Object L$0;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PublishTitleTemplateComponent$scanAssets$2(Sequence<String> sequence, Continuation<? super PublishTitleTemplateComponent$scanAssets$2> continuation) {
        super(2, continuation);
        this.$framePath = sequence;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        PublishTitleTemplateComponent$scanAssets$2 publishTitleTemplateComponent$scanAssets$2 = new PublishTitleTemplateComponent$scanAssets$2(this.$framePath, continuation);
        publishTitleTemplateComponent$scanAssets$2.L$0 = obj;
        return publishTitleTemplateComponent$scanAssets$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ProducerScope<? super Tag> producerScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(producerScope, continuation)).invokeSuspend(Unit.INSTANCE);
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
            final ProducerScope producerScope = (ProducerScope) this.L$0;
            ILASDKImpl iLASDKImpl = C1776050wD2.LIZ;
            iLASDKImpl.getClass();
            AssetVector assetVector = new AssetVector((Iterable<Asset>) SequencesKt___SequencesKt.asIterable(SequencesKt___SequencesKt.map(this.$framePath, AFLambdaS371S0000000_16.get$arr$(307))));
            C1867690yaq c1867690yaq = new C1867690yaq(ScanScene.ScanScenePicTextTemplate);
            c1867690yaq.LIZ(ModelType.kNodeHubC3_300);
            c1867690yaq.LIZIZ(false);
            c1867690yaq.setSync_asset_(false);
            ALambdaS110S1000000_12 aLambdaS110S1000000_12 = new ALambdaS110S1000000_12(iLASDKImpl.LIZJ(assetVector, c1867690yaq, new AbstractC1867680yap() { // from class: X.0yay
                @Override // X.AbstractC1867680yap
                public final void LIZ(int i2, int i3, int i4, Asset asset, ScanResult scanResult, boolean z, boolean z2) {
                    TagVector tags_;
                    if (scanResult != null && (tags_ = scanResult.getTags_()) != null) {
                        ProducerScope<Tag> producerScope2 = producerScope;
                        Iterator<Tag> it = tags_.iterator();
                        while (it.hasNext()) {
                            ChannelsKt.trySendBlocking(producerScope2.getChannel(), it.next());
                        }
                    }
                }
            }, new AbstractC1867800yb1() { // from class: X.0yb0
                @Override // X.AbstractC1867800yb1
                public final void LIZ(int i2, StringVector result, StringIntMap failed) {
                    Intrinsics.checkNotNullParameter(result, "result");
                    Intrinsics.checkNotNullParameter(failed, "failed");
                    SendChannel.DefaultImpls.close$default(producerScope.getChannel(), null, 1, null);
                }
            }), 6);
            this.label = 1;
            if (ProduceKt.awaitClose(producerScope, aLambdaS110S1000000_12, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }
}
