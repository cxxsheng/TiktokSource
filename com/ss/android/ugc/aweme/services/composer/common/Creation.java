package com.ss.android.ugc.aweme.services.composer.common;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.services.binding.MaterialBindingResponse;
import com.ss.android.ugc.aweme.services.composer.CreationTmpResource;
import com.ss.android.ugc.aweme.services.composer.draft.AlbumComposerDraftModel;
import com.ss.android.ugc.aweme.services.composer.draft.BizDataComposerDraftModel;
import com.ss.android.ugc.aweme.services.composer.draft.CameraComposerDraftModel;
import com.ss.android.ugc.aweme.services.composer.draft.DataConfigComposerDraftModel;
import com.ss.android.ugc.aweme.services.composer.draft.FeatureConfigDraftModel;
import com.ss.android.ugc.aweme.services.composer.draft.FlowConfigDraftModel;
import com.ss.android.ugc.aweme.services.composer.draft.InfiniEditorComposerDraftModel;
import com.ss.android.ugc.aweme.services.composer.draft.PublishComposerDraftModel;
import com.ss.android.ugc.aweme.services.composer.edit.EditComposerCompat;
import com.ss.android.ugc.aweme.services.composer.feature.FeatureConfig;
import com.ss.android.ugc.aweme.services.composer.flow.FlowConfig;
import com.ss.android.ugc.aweme.services.social.composer.VideoComposer;
import com.ss.ugc.aweme.EditorComposer;
import com.ss.ugc.aweme.creation.BizData;
import com.ss.ugc.aweme.creation.ComposerFeature;
import com.ss.ugc.aweme.creation.DataConfig;
import com.ss.ugc.aweme.creation.album.AlbumComposer;
import com.ss.ugc.aweme.creation.camera.CameraComposer;
import com.ss.ugc.aweme.creation.publish.PublishComposer;
import java.io.Serializable;
import java.lang.reflect.AccessibleObject;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.ReplaceWith;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public class Creation implements Serializable {
    public static final Companion Companion = new Companion();
    public static final Lazy<List<Field>> FIELDS$delegate = LazyKt__LazyJVMKt.lazy((Creation$Companion$FIELDS$2) new Function0<List<? extends Field>>() { // from class: com.ss.android.ugc.aweme.services.composer.common.Creation$Companion$FIELDS$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ List<? extends Field> invoke() throws SecurityException {
            ArrayList arrayList = new ArrayList();
            invoke$getAllFields(arrayList, Creation.class);
            List<? extends Field> listDistinct = CollectionsKt___CollectionsKt.distinct(arrayList);
            Iterator<T> it = listDistinct.iterator();
            while (it.hasNext()) {
                ((AccessibleObject) it.next()).setAccessible(true);
            }
            return listDistinct;
        }

        public static final void invoke$getAllFields(List<Field> list, Class<?> cls) {
            Field[] declaredFields = cls.getDeclaredFields();
            Intrinsics.checkNotNullExpressionValue(declaredFields, "getDeclaredFields(...)");
            CollectionsKt__MutableCollectionsKt.addAll(list, declaredFields);
        }
    });
    public AlbumComposer album;
    public AlbumComposerDraftModel albumComposerDraftModel;
    public BizData bizData;
    public BizDataComposerDraftModel bizDataComposerDraftModel;
    public Callback callback;
    public CameraComposer camera;
    public CameraComposerDraftModel cameraComposerDraftModel;
    public ComposerFeature composerFeature;
    public String creationJsonBeforeMerge;
    public DataConfig dataConfig;
    public DataConfigComposerDraftModel dataConfigComposerDraftModel;
    public EditComposerCompat editor;
    public FeatureConfig featureConfig;
    public FeatureConfigDraftModel featureConfigDraftModel;
    public FlowConfig flowConfig;
    public FlowConfigDraftModel flowConfigDraftModel;
    public EditorComposer infiniEditor;
    public InfiniEditorComposerDraftModel infiniEditorComposerDraftModel;
    public MaterialBindingResponse materialBinding;
    public VideoComposer oldEditor;
    public PublishComposer publish;
    public PublishComposerDraftModel publishComposerDraftModel;
    public StartPage startPage;
    public transient CreationTmpResource tmpResource;

    @Deprecated(message = "跨Activity使用不要用它，可能会Crash", replaceWith = @ReplaceWith(expression = "IComposerService::callbackService", imports = {}))
    public static /* synthetic */ void getCallback$annotations() {
    }

    @Deprecated(message = "兼容用，不应该主动调用/赋值", replaceWith = @ReplaceWith(expression = "infiniEditor", imports = {}))
    public static /* synthetic */ void getEditor$annotations() {
    }

    @Deprecated(message = "兼容用，不应该主动调用/赋值", replaceWith = @ReplaceWith(expression = "infiniEditor", imports = {}))
    public static /* synthetic */ void getOldEditor$annotations() {
    }

    public final AlbumComposer getAlbum() {
        return this.album;
    }

    public final AlbumComposerDraftModel getAlbumComposerDraftModel() {
        return this.albumComposerDraftModel;
    }

    public final BizData getBizData() {
        return this.bizData;
    }

    public final BizDataComposerDraftModel getBizDataComposerDraftModel() {
        return this.bizDataComposerDraftModel;
    }

    public final Callback getCallback() {
        return this.callback;
    }

    public final CameraComposer getCamera() {
        return this.camera;
    }

    public final CameraComposerDraftModel getCameraComposerDraftModel() {
        return this.cameraComposerDraftModel;
    }

    public final ComposerFeature getComposerFeature() {
        return this.composerFeature;
    }

    public final String getCreationJsonBeforeMerge() {
        return this.creationJsonBeforeMerge;
    }

    public final DataConfig getDataConfig() {
        return this.dataConfig;
    }

    public final DataConfigComposerDraftModel getDataConfigComposerDraftModel() {
        return this.dataConfigComposerDraftModel;
    }

    public final EditComposerCompat getEditor() {
        return this.editor;
    }

    public final FeatureConfig getFeatureConfig() {
        return this.featureConfig;
    }

    public final FeatureConfigDraftModel getFeatureConfigDraftModel() {
        return this.featureConfigDraftModel;
    }

    public final FlowConfig getFlowConfig() {
        return this.flowConfig;
    }

    public final FlowConfigDraftModel getFlowConfigDraftModel() {
        return this.flowConfigDraftModel;
    }

    public final EditorComposer getInfiniEditor() {
        return this.infiniEditor;
    }

    public final InfiniEditorComposerDraftModel getInfiniEditorComposerDraftModel() {
        return this.infiniEditorComposerDraftModel;
    }

    public final MaterialBindingResponse getMaterialBinding() {
        return this.materialBinding;
    }

    public final VideoComposer getOldEditor() {
        return this.oldEditor;
    }

    public final PublishComposer getPublish() {
        return this.publish;
    }

    public final PublishComposerDraftModel getPublishComposerDraftModel() {
        return this.publishComposerDraftModel;
    }

    public final StartPage getStartPage() {
        return this.startPage;
    }

    public final CreationTmpResource getTmpResource() {
        return this.tmpResource;
    }

    public static final class Companion {
        public final List<Field> getFIELDS() {
            return Creation.FIELDS$delegate.getValue();
        }
    }

    public Creation() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, null, null, new CreationTmpResource(null), null, null, null, null, null, null, null, null, null);
    }

    public final void setAlbum(AlbumComposer albumComposer) {
        this.album = albumComposer;
    }

    public final void setAlbumComposerDraftModel(AlbumComposerDraftModel albumComposerDraftModel) {
        this.albumComposerDraftModel = albumComposerDraftModel;
    }

    public final void setBizData(BizData bizData) {
        this.bizData = bizData;
    }

    public final void setBizDataComposerDraftModel(BizDataComposerDraftModel bizDataComposerDraftModel) {
        this.bizDataComposerDraftModel = bizDataComposerDraftModel;
    }

    public final void setCallback(Callback callback) {
        this.callback = callback;
    }

    public final void setCamera(CameraComposer cameraComposer) {
        this.camera = cameraComposer;
    }

    public final void setCameraComposerDraftModel(CameraComposerDraftModel cameraComposerDraftModel) {
        this.cameraComposerDraftModel = cameraComposerDraftModel;
    }

    public final void setComposerFeature(ComposerFeature composerFeature) {
        this.composerFeature = composerFeature;
    }

    public final void setCreationJsonBeforeMerge(String str) {
        this.creationJsonBeforeMerge = str;
    }

    public final void setDataConfig(DataConfig dataConfig) {
        this.dataConfig = dataConfig;
    }

    public final void setDataConfigComposerDraftModel(DataConfigComposerDraftModel dataConfigComposerDraftModel) {
        this.dataConfigComposerDraftModel = dataConfigComposerDraftModel;
    }

    public final void setEditor(EditComposerCompat editComposerCompat) {
        this.editor = editComposerCompat;
    }

    public final void setFeatureConfig(FeatureConfig featureConfig) {
        this.featureConfig = featureConfig;
    }

    public final void setFeatureConfigDraftModel(FeatureConfigDraftModel featureConfigDraftModel) {
        this.featureConfigDraftModel = featureConfigDraftModel;
    }

    public final void setFlowConfig(FlowConfig flowConfig) {
        this.flowConfig = flowConfig;
    }

    public final void setFlowConfigDraftModel(FlowConfigDraftModel flowConfigDraftModel) {
        this.flowConfigDraftModel = flowConfigDraftModel;
    }

    public final void setInfiniEditor(EditorComposer editorComposer) {
        this.infiniEditor = editorComposer;
    }

    public final void setInfiniEditorComposerDraftModel(InfiniEditorComposerDraftModel infiniEditorComposerDraftModel) {
        this.infiniEditorComposerDraftModel = infiniEditorComposerDraftModel;
    }

    public final void setMaterialBinding(MaterialBindingResponse materialBindingResponse) {
        this.materialBinding = materialBindingResponse;
    }

    public final void setOldEditor(VideoComposer videoComposer) {
        this.oldEditor = videoComposer;
    }

    public final void setPublish(PublishComposer publishComposer) {
        this.publish = publishComposer;
    }

    public final void setPublishComposerDraftModel(PublishComposerDraftModel publishComposerDraftModel) {
        this.publishComposerDraftModel = publishComposerDraftModel;
    }

    public final void setStartPage(StartPage startPage) {
        this.startPage = startPage;
    }

    public final void setTmpResource(CreationTmpResource creationTmpResource) {
        Intrinsics.checkNotNullParameter(creationTmpResource, "<set-?>");
        this.tmpResource = creationTmpResource;
    }

    public final void copyFrom(Creation creation) throws IllegalAccessException, IllegalArgumentException {
        if (creation == null) {
            return;
        }
        for (Field field : Companion.getFIELDS()) {
            try {
                field.set(this, field.get(creation));
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ser.com13.com.Creation", "copyFrom", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
    }

    public Creation(VideoComposer videoComposer, EditComposerCompat editComposerCompat, Callback callback, StartPage startPage, CameraComposer cameraComposer, EditorComposer editorComposer, PublishComposer publishComposer, AlbumComposer albumComposer, BizData bizData, DataConfig dataConfig, ComposerFeature composerFeature, FeatureConfig featureConfig, FlowConfig flowConfig, MaterialBindingResponse materialBindingResponse, CreationTmpResource tmpResource, String str, AlbumComposerDraftModel albumComposerDraftModel, BizDataComposerDraftModel bizDataComposerDraftModel, CameraComposerDraftModel cameraComposerDraftModel, DataConfigComposerDraftModel dataConfigComposerDraftModel, InfiniEditorComposerDraftModel infiniEditorComposerDraftModel, PublishComposerDraftModel publishComposerDraftModel, FeatureConfigDraftModel featureConfigDraftModel, FlowConfigDraftModel flowConfigDraftModel) {
        Intrinsics.checkNotNullParameter(tmpResource, "tmpResource");
        this.oldEditor = videoComposer;
        this.editor = editComposerCompat;
        this.callback = callback;
        this.startPage = startPage;
        this.camera = cameraComposer;
        this.infiniEditor = editorComposer;
        this.publish = publishComposer;
        this.album = albumComposer;
        this.bizData = bizData;
        this.dataConfig = dataConfig;
        this.composerFeature = composerFeature;
        this.featureConfig = featureConfig;
        this.flowConfig = flowConfig;
        this.materialBinding = materialBindingResponse;
        this.tmpResource = tmpResource;
        this.creationJsonBeforeMerge = str;
        this.albumComposerDraftModel = albumComposerDraftModel;
        this.bizDataComposerDraftModel = bizDataComposerDraftModel;
        this.cameraComposerDraftModel = cameraComposerDraftModel;
        this.dataConfigComposerDraftModel = dataConfigComposerDraftModel;
        this.infiniEditorComposerDraftModel = infiniEditorComposerDraftModel;
        this.publishComposerDraftModel = publishComposerDraftModel;
        this.featureConfigDraftModel = featureConfigDraftModel;
        this.flowConfigDraftModel = flowConfigDraftModel;
    }
}
