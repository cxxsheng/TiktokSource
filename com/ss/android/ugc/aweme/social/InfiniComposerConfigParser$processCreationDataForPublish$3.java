package com.ss.android.ugc.aweme.social;

import X.C0T4E;
import X.C0T4G;
import X.C0T52;
import X.C0T53;
import X.C0T54;
import X.C0T5L;
import X.C0TEN;
import X.C722060SDx;
import android.content.Context;
import android.view.View;
import android.widget.LinearLayout;
import androidx.core.app.ComponentActivity;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.ViewModelProviders;
import com.ss.android.ugc.aweme.services.composer.feature.FeatureConfig;
import com.ss.android.ugc.aweme.services.composer.feature.publish.PagePublish;
import com.ss.android.ugc.aweme.services.composer.feature.publish.features.FeaturePublish;
import com.ss.android.ugc.aweme.services.composer.feature.publish.features.FeaturePublishSettings;
import com.ss.android.ugc.aweme.services.composer.feature.publish.features.PublishExtensionConfig;
import com.ss.android.ugc.aweme.services.publish.AVPublishContentType;
import com.ss.android.ugc.aweme.services.publish.ExtensionDataRepo;
import com.ss.android.ugc.aweme.services.publish.IAVPublishExtension;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.publish.pageparams.PublishPageParams;
import com.ss.android.ugc.aweme.shortvideo.publish.pageparams.StartPublishPageFrom;
import com.ss.android.ugc.aweme.shortvideo.publish.pageparams.intentdata.OldIntentData;
import com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.PublishData;
import com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.impl.CreationDataPublishData;
import com.ss.android.ugc.aweme.shortvideo.ui.common.utils.LazyExtensionManager;
import com.ss.android.ugc.aweme.shortvideo.ui.common.utils.PublishExtensionComponent;
import com.ss.ugc.aweme.creation.publish.PublishComposer;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.social.InfiniComposerConfigParser$processCreationDataForPublish$3", f = "InfiniComposerConfigParser.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes11.dex */
public final class InfiniComposerConfigParser$processCreationDataForPublish$3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ CreationData $creationData;
    public int label;
    public final /* synthetic */ InfiniComposerConfigParser this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InfiniComposerConfigParser$processCreationDataForPublish$3(InfiniComposerConfigParser infiniComposerConfigParser, CreationData creationData, Continuation<? super InfiniComposerConfigParser$processCreationDataForPublish$3> continuation) {
        super(2, continuation);
        this.this$0 = infiniComposerConfigParser;
        this.$creationData = creationData;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new InfiniComposerConfigParser$processCreationDataForPublish$3(this.this$0, this.$creationData, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        PagePublish pagePublish;
        AVPublishContentType aVPublishContentType;
        PublishExtensionConfig extensionConfig;
        FeaturePublish feature;
        FeaturePublishSettings settings;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            InfiniComposerConfigParser infiniComposerConfigParser = this.this$0;
            CreationData creationData = this.$creationData;
            PublishComposer publish = infiniComposerConfigParser.LIZIZ.getPublish();
            if (publish != null && publish.getAnchor() != null) {
                CreationDataPublishData creationDataPublishDataLIZIZ = C722060SDx.LIZIZ(creationData, creationData, null, 2);
                OldIntentData oldIntentDataLIZ = C0T5L.LIZ();
                String editorPrePage = creationData.getEditorData().getEditorPrePage();
                if (editorPrePage.length() == 0) {
                    editorPrePage = "album";
                }
                PublishPageParams publishPageParams = new PublishPageParams(creationDataPublishDataLIZIZ, OldIntentData.LIZ(oldIntentDataLIZ, editorPrePage), StartPublishPageFrom.OUTER, false);
                FeatureConfig featureConfig = publishPageParams.a.getFeatureConfig();
                if (featureConfig != null) {
                    pagePublish = featureConfig.getPagePublish();
                } else {
                    pagePublish = null;
                }
                PublishData publishData = publishPageParams.a;
                C0T4E businessType = publishData.getBusinessType();
                if (businessType instanceof C0T52) {
                    publishData.getBusinessType().getClass();
                    aVPublishContentType = AVPublishContentType.Image;
                } else if (businessType instanceof C0T4G) {
                    publishData.getBusinessType().getClass();
                    aVPublishContentType = AVPublishContentType.Video;
                } else if (businessType instanceof C0T53) {
                    publishData.getBusinessType().getClass();
                    aVPublishContentType = AVPublishContentType.SLIDES;
                } else {
                    throw new NoWhenBranchMatchedException();
                }
                if (pagePublish != null && (feature = pagePublish.getFeature()) != null && (settings = feature.getSettings()) != null) {
                    extensionConfig = settings.getExtensionConfig();
                } else {
                    extensionConfig = null;
                }
                LazyExtensionManager lazyExtensionManager = new LazyExtensionManager(aVPublishContentType, extensionConfig);
                Context context = infiniComposerConfigParser.LIZ;
                Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
                ExtensionDataRepo extensionDataRepo = (ExtensionDataRepo) ViewModelProviders.of((FragmentActivity) context).get(ExtensionDataRepo.class);
                if (C0T54.LJ(publishData)) {
                    extensionDataRepo.getZipUrl().setValue(C0TEN.LJIIIZ(publishData).getUploadPath());
                }
                Context context2 = infiniComposerConfigParser.LIZ;
                Lifecycle lifecycle = ((ComponentActivity) context2).getLifecycle();
                Intrinsics.checkNotNullExpressionValue(lifecycle, "<get-lifecycle>(...)");
                PublishExtensionComponent publishExtensionComponent = new PublishExtensionComponent(context2, lifecycle, publishData, null, null, extensionDataRepo, null);
                lazyExtensionManager.LIZIZ(publishExtensionComponent, new LinearLayout(infiniComposerConfigParser.LIZ), null, C0TEN.LJIJJLI(publishData), C0TEN.LJIJJ(publishData, publishExtensionComponent, extensionDataRepo, null, null), new IAVPublishExtension.Callback() { // from class: X.0TEh
                    @Override // com.ss.android.ugc.aweme.services.publish.IAVPublishExtension.Callback
                    public final void onContentModified() {
                    }

                    @Override // com.ss.android.ugc.aweme.services.publish.IAVPublishExtension.Callback
                    public final void onLiveRecordChannelChange(int i) {
                    }

                    @Override // com.ss.android.ugc.aweme.services.publish.IAVPublishExtension.Callback
                    public final void showLayer(View targetView) {
                        Intrinsics.checkNotNullParameter(targetView, "targetView");
                    }

                    @Override // com.ss.android.ugc.aweme.services.publish.IAVPublishExtension.Callback
                    public final void hideLayer() {
                        IAVPublishExtension.Callback.DefaultImpls.hideLayer(this);
                    }

                    @Override // com.ss.android.ugc.aweme.services.publish.IAVPublishExtension.Callback
                    public final void onPrepared() {
                        IAVPublishExtension.Callback.DefaultImpls.onPrepared(this);
                    }
                });
                lazyExtensionManager.LIZJ();
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
