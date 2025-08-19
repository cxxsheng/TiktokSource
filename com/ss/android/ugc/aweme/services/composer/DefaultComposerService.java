package com.ss.android.ugc.aweme.services.composer;

import android.app.Activity;
import android.content.Intent;
import androidx.fragment.app.Fragment;
import com.ss.android.ugc.aweme.services.StubServiceDelegate;
import com.ss.android.ugc.aweme.services.composer.common.Callback;
import com.ss.android.ugc.aweme.services.composer.common.Creation;
import com.ss.android.ugc.aweme.services.composer.draft.AlbumComposerDraftModel;
import com.ss.android.ugc.aweme.services.composer.draft.BizDataComposerDraftModel;
import com.ss.android.ugc.aweme.services.composer.draft.CameraComposerDraftModel;
import com.ss.android.ugc.aweme.services.composer.draft.DataConfigComposerDraftModel;
import com.ss.android.ugc.aweme.services.composer.draft.FeatureConfigDraftModel;
import com.ss.android.ugc.aweme.services.composer.draft.FlowConfigDraftModel;
import com.ss.android.ugc.aweme.services.composer.draft.IComposerDaftModel;
import com.ss.android.ugc.aweme.services.composer.draft.InfiniEditorComposerDraftModel;
import com.ss.android.ugc.aweme.services.composer.draft.PublishComposerDraftModel;
import com.ss.android.ugc.aweme.services.composer.edit.EditComposerCompat;
import com.ss.android.ugc.aweme.services.composer.feature.FeatureConfig;
import com.ss.android.ugc.aweme.services.composer.flow.FlowConfig;
import com.ss.android.ugc.aweme.services.composer.publish.ISilentPublishJob;
import com.ss.android.ugc.aweme.services.composer.track.TrackParamsCondition;
import com.ss.android.ugc.aweme.services.social.composer.VideoComposer;
import com.ss.ugc.aweme.EditorComposer;
import com.ss.ugc.aweme.creation.BizData;
import com.ss.ugc.aweme.creation.CommonData;
import com.ss.ugc.aweme.creation.ComposerFeature;
import com.ss.ugc.aweme.creation.DataConfig;
import com.ss.ugc.aweme.creation.album.AlbumComposer;
import com.ss.ugc.aweme.creation.camera.CameraComposer;
import com.ss.ugc.aweme.creation.publish.PublishComposer;
import java.io.Serializable;
import java.util.List;
import kotlin.Deprecated;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public final class DefaultComposerService implements IComposerService {
    public final /* synthetic */ IComposerService $$delegate_0 = (IComposerService) StubServiceDelegate.Companion.create(IComposerService.class);

    @Override // com.ss.android.ugc.aweme.services.composer.IComposerService
    public void associateCondition(Class<? extends TrackParamsCondition> conditionType, List<String> eventNames) {
        Intrinsics.checkNotNullParameter(conditionType, "conditionType");
        Intrinsics.checkNotNullParameter(eventNames, "eventNames");
        this.$$delegate_0.associateCondition(conditionType, eventNames);
    }

    @Override // com.ss.android.ugc.aweme.services.composer.IComposerService
    public ICallbackService callbackService() {
        return this.$$delegate_0.callbackService();
    }

    @Override // com.ss.android.ugc.aweme.services.composer.IComposerService
    @Deprecated(message = "请使用 infiniEditor { } 代替 editor { }")
    public void composeIntent(Activity activity, EditComposerCompat editor, PublishComposer publishComposer, BizData bizData, Callback callback) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(editor, "editor");
        this.$$delegate_0.composeIntent(activity, editor, publishComposer, bizData, callback);
    }

    @Override // com.ss.android.ugc.aweme.services.composer.IComposerService
    public void composerInfiniEditIntent(Activity activity, Creation creation, String callbackId, Callback callback) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(creation, "creation");
        Intrinsics.checkNotNullParameter(callbackId, "callbackId");
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.$$delegate_0.composerInfiniEditIntent(activity, creation, callbackId, callback);
    }

    @Override // com.ss.android.ugc.aweme.services.composer.IComposerService
    public <D extends IComposerDaftModel, C extends Serializable> Function1<D, C> findConfigBuilder(ComposerType<D, C> type, String str) {
        Intrinsics.checkNotNullParameter(type, "type");
        return this.$$delegate_0.findConfigBuilder(type, str);
    }

    @Override // com.ss.android.ugc.aweme.services.composer.IComposerService
    public IComposerSafeCheckService getComposerSafeCheckService() {
        return this.$$delegate_0.getComposerSafeCheckService();
    }

    @Override // com.ss.android.ugc.aweme.services.composer.IComposerService
    public IOldSchemaCheckService getOldSchemaCheckService() {
        return this.$$delegate_0.getOldSchemaCheckService();
    }

    @Override // com.ss.android.ugc.aweme.services.composer.IComposerService
    public List<TrackParamsCondition> getTrackConditions(String eventName) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        return this.$$delegate_0.getTrackConditions(eventName);
    }

    @Override // com.ss.android.ugc.aweme.services.composer.IComposerService
    public <D extends IComposerDaftModel, C extends Serializable> void registerConfigBuilder(ComposerType<D, C> type, String tag, Function1<? super D, ? extends C> builder) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(builder, "builder");
        this.$$delegate_0.registerConfigBuilder(type, tag, builder);
    }

    @Override // com.ss.android.ugc.aweme.services.composer.IComposerService
    public void registerFlowControlCallback(IFlowResultCallback callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.$$delegate_0.registerFlowControlCallback(callback);
    }

    @Override // com.ss.android.ugc.aweme.services.composer.IComposerService
    public void registerFlowControlService(IFlowControlService service) {
        Intrinsics.checkNotNullParameter(service, "service");
        this.$$delegate_0.registerFlowControlService(service);
    }

    @Override // com.ss.android.ugc.aweme.services.composer.IComposerService
    public void registerTrackCondition(TrackParamsCondition condition, List<String> eventNames) {
        Intrinsics.checkNotNullParameter(condition, "condition");
        Intrinsics.checkNotNullParameter(eventNames, "eventNames");
        this.$$delegate_0.registerTrackCondition(condition, eventNames);
    }

    @Override // com.ss.android.ugc.aweme.services.composer.IComposerService
    @Deprecated(message = "请使用 infiniEditor { } 代替 editor { }")
    public Object silentPublish(Activity activity, EditComposerCompat editComposerCompat, PublishComposer publishComposer, BizData bizData, Callback callback, Continuation<? super ISilentPublishJob> continuation) {
        return this.$$delegate_0.silentPublish(activity, editComposerCompat, publishComposer, bizData, callback, continuation);
    }

    @Override // com.ss.android.ugc.aweme.services.composer.IComposerService
    public Object silentPublish(Activity activity, EditorComposer editorComposer, PublishComposer publishComposer, BizData bizData, Callback callback, Continuation<? super ISilentPublishJob> continuation) {
        return this.$$delegate_0.silentPublish(activity, editorComposer, publishComposer, bizData, callback, continuation);
    }

    @Override // com.ss.android.ugc.aweme.services.composer.IComposerService
    public Object silentPublish(Activity activity, String str, String str2, Callback callback, Continuation<? super ISilentPublishJob> continuation) {
        return this.$$delegate_0.silentPublish(activity, str, str2, callback, continuation);
    }

    @Override // com.ss.android.ugc.aweme.services.composer.IComposerService
    public void silentPublish(Activity activity, Intent editorIntent, PublishComposer publish, BizData bizData, Callback callback) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(editorIntent, "editorIntent");
        Intrinsics.checkNotNullParameter(publish, "publish");
        this.$$delegate_0.silentPublish(activity, editorIntent, publish, bizData, callback);
    }

    @Override // com.ss.android.ugc.aweme.services.composer.IComposerService
    public void start(Activity activity, Creation creation) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(creation, "creation");
        this.$$delegate_0.start(activity, creation);
    }

    @Override // com.ss.android.ugc.aweme.services.composer.IComposerService
    public void startAIGCAlbum(Activity activity, CameraComposer cameraComposer, AlbumComposer album, EditorComposer editorComposer, PublishComposer publishComposer, BizData bizData, FeatureConfigDraftModel featureConfigDraftModel, FlowConfigDraftModel flowConfigDraftModel, Callback callback) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(album, "album");
        this.$$delegate_0.startAIGCAlbum(activity, cameraComposer, album, editorComposer, publishComposer, bizData, featureConfigDraftModel, flowConfigDraftModel, callback);
    }

    @Override // com.ss.android.ugc.aweme.services.composer.IComposerService
    public void startAIGCAlbum(Activity activity, CameraComposer cameraComposer, AlbumComposer album, EditorComposer editorComposer, PublishComposer publishComposer, BizData bizData, FeatureConfig featureConfig, FlowConfig flowConfig, Callback callback) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(album, "album");
        this.$$delegate_0.startAIGCAlbum(activity, cameraComposer, album, editorComposer, publishComposer, bizData, featureConfig, flowConfig, callback);
    }

    @Override // com.ss.android.ugc.aweme.services.composer.IComposerService
    @Deprecated(message = "请使用 infiniEditor { } 代替 editor { }")
    public void startAlbum(Activity activity, AlbumComposer album, EditComposerCompat editComposerCompat, PublishComposer publishComposer, BizData bizData, FeatureConfig featureConfig, FlowConfig flowConfig, Callback callback) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(album, "album");
        this.$$delegate_0.startAlbum(activity, album, editComposerCompat, publishComposer, bizData, featureConfig, flowConfig, callback);
    }

    @Override // com.ss.android.ugc.aweme.services.composer.IComposerService
    public void startAlbum(Activity activity, AlbumComposer album, EditorComposer editorComposer, PublishComposer publishComposer, BizData bizData, DataConfig dataConfig, FeatureConfig featureConfig, FlowConfig flowConfig, Callback callback) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(album, "album");
        this.$$delegate_0.startAlbum(activity, album, editorComposer, publishComposer, bizData, dataConfig, featureConfig, flowConfig, callback);
    }

    @Override // com.ss.android.ugc.aweme.services.composer.IComposerService
    @Deprecated(message = "请使用 infiniEditor { } 代替 editor { }")
    public void startAlbum(Fragment fragment, AlbumComposer album, EditComposerCompat editComposerCompat, PublishComposer publishComposer, BizData bizData, FeatureConfig featureConfig, FlowConfig flowConfig, Callback callback) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(album, "album");
        this.$$delegate_0.startAlbum(fragment, album, editComposerCompat, publishComposer, bizData, featureConfig, flowConfig, callback);
    }

    @Override // com.ss.android.ugc.aweme.services.composer.IComposerService
    public void startAlbum(Fragment fragment, AlbumComposer album, EditorComposer editorComposer, PublishComposer publishComposer, BizData bizData, DataConfig dataConfig, FeatureConfigDraftModel featureConfigDraftModel, FlowConfigDraftModel flowConfigDraftModel, Callback callback) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(album, "album");
        this.$$delegate_0.startAlbum(fragment, album, editorComposer, publishComposer, bizData, dataConfig, featureConfigDraftModel, flowConfigDraftModel, callback);
    }

    @Override // com.ss.android.ugc.aweme.services.composer.IComposerService
    public void startAlbum(Fragment fragment, AlbumComposer album, EditorComposer editorComposer, PublishComposer publishComposer, BizData bizData, DataConfig dataConfig, FeatureConfig featureConfig, FlowConfig flowConfig, Callback callback) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(album, "album");
        this.$$delegate_0.startAlbum(fragment, album, editorComposer, publishComposer, bizData, dataConfig, featureConfig, flowConfig, callback);
    }

    @Override // com.ss.android.ugc.aweme.services.composer.IComposerService
    public void startAlbumWithDraftModel(Activity activity, AlbumComposer album, EditorComposer editorComposer, PublishComposer publishComposer, BizData bizData, DataConfig dataConfig, FeatureConfig featureConfig, FlowConfig flowConfig, FeatureConfigDraftModel featureConfigDraftModel, FlowConfigDraftModel flowConfigDraftModel, Callback callback) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(album, "album");
        this.$$delegate_0.startAlbumWithDraftModel(activity, album, editorComposer, publishComposer, bizData, dataConfig, featureConfig, flowConfig, featureConfigDraftModel, flowConfigDraftModel, callback);
    }

    @Override // com.ss.android.ugc.aweme.services.composer.IComposerService
    public void startCamera(Activity activity, CameraComposer cameraComposer, CameraComposerDraftModel cameraComposerDraftModel, InfiniEditorComposerDraftModel infiniEditorComposerDraftModel, PublishComposerDraftModel publishComposerDraftModel, BizDataComposerDraftModel bizDataComposerDraftModel, DataConfigComposerDraftModel dataConfigComposerDraftModel, FeatureConfigDraftModel featureConfigDraftModel, FlowConfigDraftModel flowConfigDraftModel, AlbumComposerDraftModel albumComposerDraftModel, Callback callback) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.$$delegate_0.startCamera(activity, cameraComposer, cameraComposerDraftModel, infiniEditorComposerDraftModel, publishComposerDraftModel, bizDataComposerDraftModel, dataConfigComposerDraftModel, featureConfigDraftModel, flowConfigDraftModel, albumComposerDraftModel, callback);
    }

    @Override // com.ss.android.ugc.aweme.services.composer.IComposerService
    @Deprecated(message = "请使用 infiniEditor { } 代替 editor { }")
    public void startCamera(Activity activity, CameraComposer camera, EditComposerCompat editor, PublishComposer publishComposer, BizData bizData, FeatureConfig featureConfig, FlowConfig flowConfig, AlbumComposer albumComposer, Callback callback) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(camera, "camera");
        Intrinsics.checkNotNullParameter(editor, "editor");
        this.$$delegate_0.startCamera(activity, camera, editor, publishComposer, bizData, featureConfig, flowConfig, albumComposer, callback);
    }

    @Override // com.ss.android.ugc.aweme.services.composer.IComposerService
    @Deprecated(message = "请使用 infiniEditor { } 代替 videoComposer { }")
    public void startCamera(Activity activity, CameraComposer camera, VideoComposer videoComposer, PublishComposer publishComposer, BizData bizData, Callback callback, AlbumComposer albumComposer, FlowConfig flowConfig) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(camera, "camera");
        this.$$delegate_0.startCamera(activity, camera, videoComposer, publishComposer, bizData, callback, albumComposer, flowConfig);
    }

    @Override // com.ss.android.ugc.aweme.services.composer.IComposerService
    public void startCamera(Activity activity, CameraComposer camera, EditorComposer editorComposer, PublishComposer publishComposer, BizData bizData, DataConfig dataConfig, FeatureConfigDraftModel featureConfigDraftModel, FlowConfigDraftModel flowConfigDraftModel, AlbumComposer albumComposer, Callback callback) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(camera, "camera");
        this.$$delegate_0.startCamera(activity, camera, editorComposer, publishComposer, bizData, dataConfig, featureConfigDraftModel, flowConfigDraftModel, albumComposer, callback);
    }

    @Override // com.ss.android.ugc.aweme.services.composer.IComposerService
    public void startCamera(Activity activity, CameraComposer camera, EditorComposer editorComposer, PublishComposer publishComposer, BizData bizData, DataConfig dataConfig, FeatureConfig featureConfig, FlowConfig flowConfig, AlbumComposer albumComposer, Callback callback) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(camera, "camera");
        this.$$delegate_0.startCamera(activity, camera, editorComposer, publishComposer, bizData, dataConfig, featureConfig, flowConfig, albumComposer, callback);
    }

    @Override // com.ss.android.ugc.aweme.services.composer.IComposerService
    public void startDuet(Activity activity, CameraComposer cameraComposer, EditComposerCompat editComposerCompat, EditorComposer editorComposer, PublishComposer publishComposer, AlbumComposer albumComposer, BizData bizData, CommonData commonData, FeatureConfig featureConfig, Callback callback) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(cameraComposer, "cameraComposer");
        Intrinsics.checkNotNullParameter(editComposerCompat, "editComposerCompat");
        Intrinsics.checkNotNullParameter(publishComposer, "publishComposer");
        Intrinsics.checkNotNullParameter(albumComposer, "albumComposer");
        Intrinsics.checkNotNullParameter(bizData, "bizData");
        Intrinsics.checkNotNullParameter(commonData, "commonData");
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.$$delegate_0.startDuet(activity, cameraComposer, editComposerCompat, editorComposer, publishComposer, albumComposer, bizData, commonData, featureConfig, callback);
    }

    @Override // com.ss.android.ugc.aweme.services.composer.IComposerService
    public void startEditor(Activity activity, InfiniEditorComposerDraftModel infiniEditorComposerDraftModel, PublishComposerDraftModel publishComposerDraftModel, BizDataComposerDraftModel bizDataComposerDraftModel, DataConfigComposerDraftModel dataConfigComposerDraftModel, FeatureConfigDraftModel featureConfigDraftModel, FlowConfigDraftModel flowConfigDraftModel, EditorComposer editorComposer, PublishComposer publishComposer, BizData bizData, DataConfig dataConfig, FeatureConfig featureConfig, FlowConfig flowConfig, Callback callback, ComposerFeature composerFeature) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.$$delegate_0.startEditor(activity, infiniEditorComposerDraftModel, publishComposerDraftModel, bizDataComposerDraftModel, dataConfigComposerDraftModel, featureConfigDraftModel, flowConfigDraftModel, editorComposer, publishComposer, bizData, dataConfig, featureConfig, flowConfig, callback, composerFeature);
    }

    @Override // com.ss.android.ugc.aweme.services.composer.IComposerService
    @Deprecated(message = "请使用 infiniEditor { } 代替 editor { }")
    public void startEditor(Activity activity, EditComposerCompat editor, PublishComposer publishComposer, BizData bizData, FeatureConfig featureConfig, FlowConfig flowConfig, Callback callback) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(editor, "editor");
        this.$$delegate_0.startEditor(activity, editor, publishComposer, bizData, featureConfig, flowConfig, callback);
    }

    @Override // com.ss.android.ugc.aweme.services.composer.IComposerService
    @Deprecated(message = "请使用 infiniEditor { } 代替 editor { }")
    public void startEditor(Activity activity, VideoComposer editor, PublishComposer publishComposer, BizData bizData, Callback callback) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(editor, "editor");
        this.$$delegate_0.startEditor(activity, editor, publishComposer, bizData, callback);
    }

    @Override // com.ss.android.ugc.aweme.services.composer.IComposerService
    public void startEditor(Activity activity, EditorComposer infiniEditor, PublishComposer publishComposer, BizData bizData, DataConfig dataConfig, FeatureConfigDraftModel featureConfigDraftModel, FlowConfigDraftModel flowConfigDraftModel, Callback callback, ComposerFeature composerFeature) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(infiniEditor, "infiniEditor");
        this.$$delegate_0.startEditor(activity, infiniEditor, publishComposer, bizData, dataConfig, featureConfigDraftModel, flowConfigDraftModel, callback, composerFeature);
    }

    @Override // com.ss.android.ugc.aweme.services.composer.IComposerService
    public void startEditor(Activity activity, EditorComposer infiniEditor, PublishComposer publishComposer, BizData bizData, DataConfig dataConfig, FeatureConfig featureConfig, FlowConfig flowConfig, Callback callback, ComposerFeature composerFeature) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(infiniEditor, "infiniEditor");
        this.$$delegate_0.startEditor(activity, infiniEditor, publishComposer, bizData, dataConfig, featureConfig, flowConfig, callback, composerFeature);
    }

    @Override // com.ss.android.ugc.aweme.services.composer.IComposerService
    public void startPublish(Activity activity, EditorComposer editor, PublishComposer publish, BizData bizData, DataConfig dataConfig, Callback callback) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(editor, "editor");
        Intrinsics.checkNotNullParameter(publish, "publish");
        this.$$delegate_0.startPublish(activity, editor, publish, bizData, dataConfig, callback);
    }

    @Override // com.ss.android.ugc.aweme.services.composer.IComposerService
    public IComposerToolsService toolsService() {
        return this.$$delegate_0.toolsService();
    }

    @Override // com.ss.android.ugc.aweme.services.composer.IComposerService
    public void unRegisterFlowControlCallback(String callbackTag) {
        Intrinsics.checkNotNullParameter(callbackTag, "callbackTag");
        this.$$delegate_0.unRegisterFlowControlCallback(callbackTag);
    }
}
