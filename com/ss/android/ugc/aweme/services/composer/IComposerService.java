package com.ss.android.ugc.aweme.services.composer;

import android.app.Activity;
import android.content.Intent;
import androidx.fragment.app.Fragment;
import com.ss.android.ugc.aweme.services.composer.common.Callback;
import com.ss.android.ugc.aweme.services.composer.common.Creation;
import com.ss.android.ugc.aweme.services.composer.common.CreationDslKt;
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
import com.ss.android.ugc.aweme.services.composer.edit.InfiniComposerDSL;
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
import com.ss.ugc.aweme.creation.InitialScene;
import com.ss.ugc.aweme.creation.album.AlbumComposer;
import com.ss.ugc.aweme.creation.camera.CameraComposer;
import com.ss.ugc.aweme.creation.publish.PublishComposer;
import java.io.Serializable;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Deprecated;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS365S0000000_12;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* loaded from: classes5.dex */
public interface IComposerService {
    void associateCondition(Class<? extends TrackParamsCondition> cls, List<String> list);

    ICallbackService callbackService();

    @Deprecated(message = "请使用 infiniEditor { } 代替 editor { }")
    void composeIntent(Activity activity, EditComposerCompat editComposerCompat, PublishComposer publishComposer, BizData bizData, Callback callback);

    void composerInfiniEditIntent(Activity activity, Creation creation, String str, Callback callback);

    <D extends IComposerDaftModel, C extends Serializable> Function1<D, C> findConfigBuilder(ComposerType<D, C> composerType, String str);

    IComposerSafeCheckService getComposerSafeCheckService();

    IOldSchemaCheckService getOldSchemaCheckService();

    List<TrackParamsCondition> getTrackConditions(String str);

    <D extends IComposerDaftModel, C extends Serializable> void registerConfigBuilder(ComposerType<D, C> composerType, String str, Function1<? super D, ? extends C> function1);

    void registerFlowControlCallback(IFlowResultCallback iFlowResultCallback);

    void registerFlowControlService(IFlowControlService iFlowControlService);

    void registerTrackCondition(TrackParamsCondition trackParamsCondition, List<String> list);

    @Deprecated(message = "请使用 infiniEditor { } 代替 editor { }")
    Object silentPublish(Activity activity, EditComposerCompat editComposerCompat, PublishComposer publishComposer, BizData bizData, Callback callback, Continuation<? super ISilentPublishJob> continuation);

    Object silentPublish(Activity activity, EditorComposer editorComposer, PublishComposer publishComposer, BizData bizData, Callback callback, Continuation<? super ISilentPublishJob> continuation);

    Object silentPublish(Activity activity, String str, String str2, Callback callback, Continuation<? super ISilentPublishJob> continuation);

    void silentPublish(Activity activity, Intent intent, PublishComposer publishComposer, BizData bizData, Callback callback);

    void start(Activity activity, Creation creation);

    void startAIGCAlbum(Activity activity, CameraComposer cameraComposer, AlbumComposer albumComposer, EditorComposer editorComposer, PublishComposer publishComposer, BizData bizData, FeatureConfigDraftModel featureConfigDraftModel, FlowConfigDraftModel flowConfigDraftModel, Callback callback);

    void startAIGCAlbum(Activity activity, CameraComposer cameraComposer, AlbumComposer albumComposer, EditorComposer editorComposer, PublishComposer publishComposer, BizData bizData, FeatureConfig featureConfig, FlowConfig flowConfig, Callback callback);

    @Deprecated(message = "请使用 infiniEditor { } 代替 editor { }")
    void startAlbum(Activity activity, AlbumComposer albumComposer, EditComposerCompat editComposerCompat, PublishComposer publishComposer, BizData bizData, FeatureConfig featureConfig, FlowConfig flowConfig, Callback callback);

    void startAlbum(Activity activity, AlbumComposer albumComposer, EditorComposer editorComposer, PublishComposer publishComposer, BizData bizData, DataConfig dataConfig, FeatureConfig featureConfig, FlowConfig flowConfig, Callback callback);

    @Deprecated(message = "请使用 infiniEditor { } 代替 editor { }")
    void startAlbum(Fragment fragment, AlbumComposer albumComposer, EditComposerCompat editComposerCompat, PublishComposer publishComposer, BizData bizData, FeatureConfig featureConfig, FlowConfig flowConfig, Callback callback);

    void startAlbum(Fragment fragment, AlbumComposer albumComposer, EditorComposer editorComposer, PublishComposer publishComposer, BizData bizData, DataConfig dataConfig, FeatureConfigDraftModel featureConfigDraftModel, FlowConfigDraftModel flowConfigDraftModel, Callback callback);

    void startAlbum(Fragment fragment, AlbumComposer albumComposer, EditorComposer editorComposer, PublishComposer publishComposer, BizData bizData, DataConfig dataConfig, FeatureConfig featureConfig, FlowConfig flowConfig, Callback callback);

    void startAlbumWithDraftModel(Activity activity, AlbumComposer albumComposer, EditorComposer editorComposer, PublishComposer publishComposer, BizData bizData, DataConfig dataConfig, FeatureConfig featureConfig, FlowConfig flowConfig, FeatureConfigDraftModel featureConfigDraftModel, FlowConfigDraftModel flowConfigDraftModel, Callback callback);

    void startCamera(Activity activity, CameraComposer cameraComposer, CameraComposerDraftModel cameraComposerDraftModel, InfiniEditorComposerDraftModel infiniEditorComposerDraftModel, PublishComposerDraftModel publishComposerDraftModel, BizDataComposerDraftModel bizDataComposerDraftModel, DataConfigComposerDraftModel dataConfigComposerDraftModel, FeatureConfigDraftModel featureConfigDraftModel, FlowConfigDraftModel flowConfigDraftModel, AlbumComposerDraftModel albumComposerDraftModel, Callback callback);

    @Deprecated(message = "请使用 infiniEditor { } 代替 editor { }")
    void startCamera(Activity activity, CameraComposer cameraComposer, EditComposerCompat editComposerCompat, PublishComposer publishComposer, BizData bizData, FeatureConfig featureConfig, FlowConfig flowConfig, AlbumComposer albumComposer, Callback callback);

    @Deprecated(message = "请使用 infiniEditor { } 代替 videoComposer { }")
    void startCamera(Activity activity, CameraComposer cameraComposer, VideoComposer videoComposer, PublishComposer publishComposer, BizData bizData, Callback callback, AlbumComposer albumComposer, FlowConfig flowConfig);

    void startCamera(Activity activity, CameraComposer cameraComposer, EditorComposer editorComposer, PublishComposer publishComposer, BizData bizData, DataConfig dataConfig, FeatureConfigDraftModel featureConfigDraftModel, FlowConfigDraftModel flowConfigDraftModel, AlbumComposer albumComposer, Callback callback);

    void startCamera(Activity activity, CameraComposer cameraComposer, EditorComposer editorComposer, PublishComposer publishComposer, BizData bizData, DataConfig dataConfig, FeatureConfig featureConfig, FlowConfig flowConfig, AlbumComposer albumComposer, Callback callback);

    void startDuet(Activity activity, CameraComposer cameraComposer, EditComposerCompat editComposerCompat, EditorComposer editorComposer, PublishComposer publishComposer, AlbumComposer albumComposer, BizData bizData, CommonData commonData, FeatureConfig featureConfig, Callback callback);

    void startEditor(Activity activity, InfiniEditorComposerDraftModel infiniEditorComposerDraftModel, PublishComposerDraftModel publishComposerDraftModel, BizDataComposerDraftModel bizDataComposerDraftModel, DataConfigComposerDraftModel dataConfigComposerDraftModel, FeatureConfigDraftModel featureConfigDraftModel, FlowConfigDraftModel flowConfigDraftModel, EditorComposer editorComposer, PublishComposer publishComposer, BizData bizData, DataConfig dataConfig, FeatureConfig featureConfig, FlowConfig flowConfig, Callback callback, ComposerFeature composerFeature);

    @Deprecated(message = "请使用 infiniEditor { } 代替 editor { }")
    void startEditor(Activity activity, EditComposerCompat editComposerCompat, PublishComposer publishComposer, BizData bizData, FeatureConfig featureConfig, FlowConfig flowConfig, Callback callback);

    @Deprecated(message = "请使用 infiniEditor { } 代替 editor { }")
    void startEditor(Activity activity, VideoComposer videoComposer, PublishComposer publishComposer, BizData bizData, Callback callback);

    void startEditor(Activity activity, EditorComposer editorComposer, PublishComposer publishComposer, BizData bizData, DataConfig dataConfig, FeatureConfigDraftModel featureConfigDraftModel, FlowConfigDraftModel flowConfigDraftModel, Callback callback, ComposerFeature composerFeature);

    void startEditor(Activity activity, EditorComposer editorComposer, PublishComposer publishComposer, BizData bizData, DataConfig dataConfig, FeatureConfig featureConfig, FlowConfig flowConfig, Callback callback, ComposerFeature composerFeature);

    void startPublish(Activity activity, EditorComposer editorComposer, PublishComposer publishComposer, BizData bizData, DataConfig dataConfig, Callback callback);

    IComposerToolsService toolsService();

    void unRegisterFlowControlCallback(String str);

    /* renamed from: com.ss.android.ugc.aweme.services.composer.IComposerService$startCamera$3, reason: invalid class name */
    /* loaded from: classes2.dex */
    public static final class AnonymousClass3 extends Lambda implements Function1<InfiniComposerDSL, Unit> {
        public static final AnonymousClass3 INSTANCE = new AnonymousClass3();

        public AnonymousClass3() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InfiniComposerDSL infiniComposerDSL) {
            InfiniComposerDSL infiniEditor = infiniComposerDSL;
            Intrinsics.checkNotNullParameter(infiniEditor, "$this$infiniEditor");
            return Unit.INSTANCE;
        }
    }

    public static final class DefaultImpls {
        public static /* synthetic */ void composeIntent$default(IComposerService iComposerService, Activity activity, EditComposerCompat editComposerCompat, PublishComposer publishComposer, BizData bizData, Callback callback, int i, Object obj) {
            BizData bizData2 = bizData;
            PublishComposer publishComposer2 = publishComposer;
            if (obj == null) {
                Callback callback2 = null;
                if ((i & 4) != 0) {
                    publishComposer2 = null;
                }
                if ((i & 8) != 0) {
                    bizData2 = null;
                }
                if ((i & 16) == 0) {
                    callback2 = callback;
                }
                iComposerService.composeIntent(activity, editComposerCompat, publishComposer2, bizData2, callback2);
                return;
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: composeIntent");
        }

        public static /* synthetic */ void startEditor$default(IComposerService iComposerService, Activity activity, VideoComposer videoComposer, PublishComposer publishComposer, BizData bizData, Callback callback, int i, Object obj) {
            BizData bizData2 = bizData;
            PublishComposer publishComposer2 = publishComposer;
            if (obj == null) {
                Callback callback2 = null;
                if ((i & 4) != 0) {
                    publishComposer2 = null;
                }
                if ((i & 8) != 0) {
                    bizData2 = null;
                }
                if ((i & 16) == 0) {
                    callback2 = callback;
                }
                iComposerService.startEditor(activity, videoComposer, publishComposer2, bizData2, callback2);
                return;
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: startEditor");
        }

        public static /* synthetic */ void startEditor$default(IComposerService iComposerService, Activity activity, EditComposerCompat editComposerCompat, PublishComposer publishComposer, BizData bizData, FeatureConfig featureConfig, FlowConfig flowConfig, Callback callback, int i, Object obj) {
            FlowConfig flowConfig2 = flowConfig;
            FeatureConfig featureConfig2 = featureConfig;
            BizData bizData2 = bizData;
            PublishComposer publishComposer2 = publishComposer;
            if (obj == null) {
                Callback callback2 = null;
                if ((i & 4) != 0) {
                    publishComposer2 = null;
                }
                if ((i & 8) != 0) {
                    bizData2 = null;
                }
                if ((i & 16) != 0) {
                    featureConfig2 = null;
                }
                if ((i & 32) != 0) {
                    flowConfig2 = null;
                }
                if ((i & 64) == 0) {
                    callback2 = callback;
                }
                iComposerService.startEditor(activity, editComposerCompat, publishComposer2, bizData2, featureConfig2, flowConfig2, callback2);
                return;
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: startEditor");
        }

        public static /* synthetic */ void startAlbum$default(IComposerService iComposerService, Activity activity, AlbumComposer albumComposer, EditComposerCompat editComposerCompat, PublishComposer publishComposer, BizData bizData, FeatureConfig featureConfig, FlowConfig flowConfig, Callback callback, int i, Object obj) {
            FlowConfig flowConfig2 = flowConfig;
            FeatureConfig featureConfig2 = featureConfig;
            BizData bizData2 = bizData;
            PublishComposer publishComposer2 = publishComposer;
            EditComposerCompat editComposerCompat2 = editComposerCompat;
            if (obj == null) {
                Callback callback2 = null;
                if ((i & 4) != 0) {
                    editComposerCompat2 = null;
                }
                if ((i & 8) != 0) {
                    publishComposer2 = null;
                }
                if ((i & 16) != 0) {
                    bizData2 = null;
                }
                if ((i & 32) != 0) {
                    featureConfig2 = null;
                }
                if ((i & 64) != 0) {
                    flowConfig2 = null;
                }
                if ((i & 128) == 0) {
                    callback2 = callback;
                }
                iComposerService.startAlbum(activity, albumComposer, editComposerCompat2, publishComposer2, bizData2, featureConfig2, flowConfig2, callback2);
                return;
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: startAlbum");
        }

        public static /* synthetic */ void startCamera$default(IComposerService iComposerService, Activity activity, CameraComposer cameraComposer, VideoComposer videoComposer, PublishComposer publishComposer, BizData bizData, Callback callback, AlbumComposer albumComposer, FlowConfig flowConfig, int i, Object obj) {
            AlbumComposer albumComposer2 = albumComposer;
            Callback callback2 = callback;
            BizData bizData2 = bizData;
            PublishComposer publishComposer2 = publishComposer;
            VideoComposer videoComposer2 = videoComposer;
            if (obj == null) {
                FlowConfig flowConfig2 = null;
                if ((i & 4) != 0) {
                    videoComposer2 = null;
                }
                if ((i & 8) != 0) {
                    publishComposer2 = null;
                }
                if ((i & 16) != 0) {
                    bizData2 = null;
                }
                if ((i & 32) != 0) {
                    callback2 = null;
                }
                if ((i & 64) != 0) {
                    albumComposer2 = null;
                }
                if ((i & 128) == 0) {
                    flowConfig2 = flowConfig;
                }
                iComposerService.startCamera(activity, cameraComposer, videoComposer2, publishComposer2, bizData2, callback2, albumComposer2, flowConfig2);
                return;
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: startCamera");
        }

        public static /* synthetic */ void startAIGCAlbum$default(IComposerService iComposerService, Activity activity, CameraComposer cameraComposer, AlbumComposer albumComposer, EditorComposer editorComposer, PublishComposer publishComposer, BizData bizData, FeatureConfig featureConfig, FlowConfig flowConfig, Callback callback, int i, Object obj) {
            FlowConfig flowConfig2 = flowConfig;
            BizData bizData2 = bizData;
            PublishComposer publishComposer2 = publishComposer;
            EditorComposer editorComposer2 = editorComposer;
            FeatureConfig featureConfig2 = featureConfig;
            CameraComposer cameraComposer2 = cameraComposer;
            if (obj == null) {
                Callback callback2 = null;
                if ((i & 2) != 0) {
                    cameraComposer2 = null;
                }
                if ((i & 8) != 0) {
                    editorComposer2 = null;
                }
                if ((i & 16) != 0) {
                    publishComposer2 = null;
                }
                if ((i & 32) != 0) {
                    bizData2 = null;
                }
                if ((i & 64) != 0) {
                    featureConfig2 = null;
                }
                if ((i & 128) != 0) {
                    flowConfig2 = null;
                }
                if ((i & 256) == 0) {
                    callback2 = callback;
                }
                iComposerService.startAIGCAlbum(activity, cameraComposer2, albumComposer, editorComposer2, publishComposer2, bizData2, featureConfig2, flowConfig2, callback2);
                return;
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: startAIGCAlbum");
        }

        public static /* synthetic */ void startAlbum$default(IComposerService iComposerService, Activity activity, AlbumComposer albumComposer, EditorComposer editorComposer, PublishComposer publishComposer, BizData bizData, DataConfig dataConfig, FeatureConfig featureConfig, FlowConfig flowConfig, Callback callback, int i, Object obj) {
            FlowConfig flowConfig2 = flowConfig;
            FeatureConfig featureConfig2 = featureConfig;
            DataConfig dataConfig2 = dataConfig;
            BizData bizData2 = bizData;
            PublishComposer publishComposer2 = publishComposer;
            EditorComposer editorComposer2 = editorComposer;
            if (obj == null) {
                Callback callback2 = null;
                if ((i & 4) != 0) {
                    editorComposer2 = null;
                }
                if ((i & 8) != 0) {
                    publishComposer2 = null;
                }
                if ((i & 16) != 0) {
                    bizData2 = null;
                }
                if ((i & 32) != 0) {
                    dataConfig2 = null;
                }
                if ((i & 64) != 0) {
                    featureConfig2 = null;
                }
                if ((i & 128) != 0) {
                    flowConfig2 = null;
                }
                if ((i & 256) == 0) {
                    callback2 = callback;
                }
                iComposerService.startAlbum(activity, albumComposer, editorComposer2, publishComposer2, bizData2, dataConfig2, featureConfig2, flowConfig2, callback2);
                return;
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: startAlbum");
        }

        public static /* synthetic */ void startCamera$default(IComposerService iComposerService, Activity activity, CameraComposer cameraComposer, EditComposerCompat editComposerCompat, PublishComposer publishComposer, BizData bizData, FeatureConfig featureConfig, FlowConfig flowConfig, AlbumComposer albumComposer, Callback callback, int i, Object obj) {
            AlbumComposer albumComposer2 = albumComposer;
            FlowConfig flowConfig2 = flowConfig;
            EditComposerCompat editComposerCompatEditor = editComposerCompat;
            BizData bizData2 = bizData;
            PublishComposer publishComposer2 = publishComposer;
            FeatureConfig featureConfig2 = featureConfig;
            if (obj == null) {
                if ((i & 4) != 0) {
                    editComposerCompatEditor = CreationDslKt.editor(AFLambdaS365S0000000_12.get$arr$(675));
                }
                Callback callback2 = null;
                if ((i & 8) != 0) {
                    publishComposer2 = null;
                }
                if ((i & 16) != 0) {
                    bizData2 = null;
                }
                if ((i & 32) != 0) {
                    featureConfig2 = null;
                }
                if ((i & 64) != 0) {
                    flowConfig2 = null;
                }
                if ((i & 128) != 0) {
                    albumComposer2 = null;
                }
                if ((i & 256) == 0) {
                    callback2 = callback;
                }
                iComposerService.startCamera(activity, cameraComposer, editComposerCompatEditor, publishComposer2, bizData2, featureConfig2, flowConfig2, albumComposer2, callback2);
                return;
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: startCamera");
        }

        public static /* synthetic */ void startEditor$default(IComposerService iComposerService, Activity activity, EditorComposer editorComposer, PublishComposer publishComposer, BizData bizData, DataConfig dataConfig, FeatureConfig featureConfig, FlowConfig flowConfig, Callback callback, ComposerFeature composerFeature, int i, Object obj) {
            Callback callback2 = callback;
            FlowConfig flowConfig2 = flowConfig;
            FeatureConfig featureConfig2 = featureConfig;
            DataConfig dataConfig2 = dataConfig;
            BizData bizData2 = bizData;
            PublishComposer publishComposer2 = publishComposer;
            if (obj == null) {
                ComposerFeature composerFeature2 = null;
                if ((i & 4) != 0) {
                    publishComposer2 = null;
                }
                if ((i & 8) != 0) {
                    bizData2 = null;
                }
                if ((i & 16) != 0) {
                    dataConfig2 = null;
                }
                if ((i & 32) != 0) {
                    featureConfig2 = null;
                }
                if ((i & 64) != 0) {
                    flowConfig2 = null;
                }
                if ((i & 128) != 0) {
                    callback2 = null;
                }
                if ((i & 256) == 0) {
                    composerFeature2 = composerFeature;
                }
                iComposerService.startEditor(activity, editorComposer, publishComposer2, bizData2, dataConfig2, featureConfig2, flowConfig2, callback2, composerFeature2);
                return;
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: startEditor");
        }

        public static /* synthetic */ void startCamera$default(IComposerService iComposerService, Activity activity, CameraComposer cameraComposer, EditorComposer editorComposer, PublishComposer publishComposer, BizData bizData, DataConfig dataConfig, FeatureConfig featureConfig, FlowConfig flowConfig, AlbumComposer albumComposer, Callback callback, int i, Object obj) {
            AlbumComposer albumComposer2 = albumComposer;
            FlowConfig flowConfig2 = flowConfig;
            EditorComposer editorComposerInfiniEditor = editorComposer;
            DataConfig dataConfig2 = dataConfig;
            BizData bizData2 = bizData;
            PublishComposer publishComposer2 = publishComposer;
            FeatureConfig featureConfig2 = featureConfig;
            if (obj == null) {
                if ((i & 4) != 0) {
                    editorComposerInfiniEditor = CreationDslKt.infiniEditor(AFLambdaS365S0000000_12.get$arr$(676));
                }
                Callback callback2 = null;
                if ((i & 8) != 0) {
                    publishComposer2 = null;
                }
                if ((i & 16) != 0) {
                    bizData2 = null;
                }
                if ((i & 32) != 0) {
                    dataConfig2 = null;
                }
                if ((i & 64) != 0) {
                    featureConfig2 = null;
                }
                if ((i & 128) != 0) {
                    flowConfig2 = null;
                }
                if ((i & 256) != 0) {
                    albumComposer2 = null;
                }
                if ((i & 512) == 0) {
                    callback2 = callback;
                }
                iComposerService.startCamera(activity, cameraComposer, editorComposerInfiniEditor, publishComposer2, bizData2, dataConfig2, featureConfig2, flowConfig2, albumComposer2, callback2);
                return;
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: startCamera");
        }

        public static /* synthetic */ void startDuet$default(IComposerService iComposerService, Activity activity, CameraComposer cameraComposer, EditComposerCompat editComposerCompat, EditorComposer editorComposer, PublishComposer publishComposer, AlbumComposer albumComposer, BizData bizData, CommonData commonData, FeatureConfig featureConfig, Callback callback, int i, Object obj) {
            CommonData commonData2 = commonData;
            AlbumComposer albumComposer2 = albumComposer;
            PublishComposer publishComposer2 = publishComposer;
            if (obj == null) {
                if ((i & 4) != 0) {
                    editComposerCompat = new EditComposerCompat();
                }
                FeatureConfig featureConfig2 = null;
                if ((i & 8) != 0) {
                    editorComposer = null;
                }
                if ((i & 16) != 0) {
                    publishComposer2 = new PublishComposer(null, null, null, null, null, null, null, null, new LinkedHashMap(), null, null, null, null);
                }
                if ((i & 32) != 0) {
                    albumComposer2 = new AlbumComposer(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null);
                }
                if ((i & 128) != 0) {
                    commonData2 = new CommonData(InitialScene.INITIALSCENE_INVALID, 0);
                }
                if ((i & 256) == 0) {
                    featureConfig2 = featureConfig;
                }
                if ((i & 512) != 0) {
                    callback = new Callback();
                }
                iComposerService.startDuet(activity, cameraComposer, editComposerCompat, editorComposer, publishComposer2, albumComposer2, bizData, commonData2, featureConfig2, callback);
                return;
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: startDuet");
        }

        public static /* synthetic */ void startEditor$default(IComposerService iComposerService, Activity activity, InfiniEditorComposerDraftModel infiniEditorComposerDraftModel, PublishComposerDraftModel publishComposerDraftModel, BizDataComposerDraftModel bizDataComposerDraftModel, DataConfigComposerDraftModel dataConfigComposerDraftModel, FeatureConfigDraftModel featureConfigDraftModel, FlowConfigDraftModel flowConfigDraftModel, EditorComposer editorComposer, PublishComposer publishComposer, BizData bizData, DataConfig dataConfig, FeatureConfig featureConfig, FlowConfig flowConfig, Callback callback, ComposerFeature composerFeature, int i, Object obj) {
            Callback callback2 = callback;
            FlowConfig flowConfig2 = flowConfig;
            FeatureConfig featureConfig2 = featureConfig;
            DataConfig dataConfig2 = dataConfig;
            BizData bizData2 = bizData;
            PublishComposer publishComposer2 = publishComposer;
            EditorComposer editorComposer2 = editorComposer;
            FlowConfigDraftModel flowConfigDraftModel2 = flowConfigDraftModel;
            FeatureConfigDraftModel featureConfigDraftModel2 = featureConfigDraftModel;
            DataConfigComposerDraftModel dataConfigComposerDraftModel2 = dataConfigComposerDraftModel;
            BizDataComposerDraftModel bizDataComposerDraftModel2 = bizDataComposerDraftModel;
            PublishComposerDraftModel publishComposerDraftModel2 = publishComposerDraftModel;
            InfiniEditorComposerDraftModel infiniEditorComposerDraftModel2 = infiniEditorComposerDraftModel;
            if (obj == null) {
                ComposerFeature composerFeature2 = null;
                if ((i & 2) != 0) {
                    infiniEditorComposerDraftModel2 = null;
                }
                if ((i & 4) != 0) {
                    publishComposerDraftModel2 = null;
                }
                if ((i & 8) != 0) {
                    bizDataComposerDraftModel2 = null;
                }
                if ((i & 16) != 0) {
                    dataConfigComposerDraftModel2 = null;
                }
                if ((i & 32) != 0) {
                    featureConfigDraftModel2 = null;
                }
                if ((i & 64) != 0) {
                    flowConfigDraftModel2 = null;
                }
                if ((i & 128) != 0) {
                    editorComposer2 = null;
                }
                if ((i & 256) != 0) {
                    publishComposer2 = null;
                }
                if ((i & 512) != 0) {
                    bizData2 = null;
                }
                if ((i & 1024) != 0) {
                    dataConfig2 = null;
                }
                if ((i & 2048) != 0) {
                    featureConfig2 = null;
                }
                if ((i & 4096) != 0) {
                    flowConfig2 = null;
                }
                if ((i & 8192) != 0) {
                    callback2 = null;
                }
                if ((i & 16384) == 0) {
                    composerFeature2 = composerFeature;
                }
                iComposerService.startEditor(activity, infiniEditorComposerDraftModel2, publishComposerDraftModel2, bizDataComposerDraftModel2, dataConfigComposerDraftModel2, featureConfigDraftModel2, flowConfigDraftModel2, editorComposer2, publishComposer2, bizData2, dataConfig2, featureConfig2, flowConfig2, callback2, composerFeature2);
                return;
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: startEditor");
        }
    }
}
