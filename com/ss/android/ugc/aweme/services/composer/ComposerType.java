package com.ss.android.ugc.aweme.services.composer;

import com.ss.android.ugc.aweme.services.composer.draft.AlbumComposerDraftModel;
import com.ss.android.ugc.aweme.services.composer.draft.BizDataComposerDraftModel;
import com.ss.android.ugc.aweme.services.composer.draft.CameraComposerDraftModel;
import com.ss.android.ugc.aweme.services.composer.draft.DataConfigComposerDraftModel;
import com.ss.android.ugc.aweme.services.composer.draft.FeatureConfigDraftModel;
import com.ss.android.ugc.aweme.services.composer.draft.FlowConfigDraftModel;
import com.ss.android.ugc.aweme.services.composer.draft.IComposerDaftModel;
import com.ss.android.ugc.aweme.services.composer.draft.InfiniEditorComposerDraftModel;
import com.ss.android.ugc.aweme.services.composer.draft.PublishComposerDraftModel;
import com.ss.android.ugc.aweme.services.composer.feature.FeatureConfig;
import com.ss.android.ugc.aweme.services.composer.flow.FlowConfig;
import com.ss.ugc.aweme.EditorComposer;
import com.ss.ugc.aweme.creation.BizData;
import com.ss.ugc.aweme.creation.DataConfig;
import com.ss.ugc.aweme.creation.album.AlbumComposer;
import com.ss.ugc.aweme.creation.camera.CameraComposer;
import com.ss.ugc.aweme.creation.publish.PublishComposer;
import java.io.Serializable;

/* loaded from: classes5.dex */
public abstract class ComposerType<D extends IComposerDaftModel, C extends Serializable> {
    public final Class<C> composerClass;
    public final Class<D> draftClass;

    public final Class<C> getComposerClass() {
        return this.composerClass;
    }

    public final Class<D> getDraftClass() {
        return this.draftClass;
    }

    public static final class AlbumType extends ComposerType<AlbumComposerDraftModel, AlbumComposer> {
        public static final AlbumType INSTANCE = new AlbumType();

        public AlbumType() {
            super(AlbumComposerDraftModel.class, AlbumComposer.class);
        }
    }

    public static final class BizDataType extends ComposerType<BizDataComposerDraftModel, BizData> {
        public static final BizDataType INSTANCE = new BizDataType();

        public BizDataType() {
            super(BizDataComposerDraftModel.class, BizData.class);
        }
    }

    public static final class CameraType extends ComposerType<CameraComposerDraftModel, CameraComposer> {
        public static final CameraType INSTANCE = new CameraType();

        public CameraType() {
            super(CameraComposerDraftModel.class, CameraComposer.class);
        }
    }

    public static final class DataConfigType extends ComposerType<DataConfigComposerDraftModel, DataConfig> {
        public static final DataConfigType INSTANCE = new DataConfigType();

        public DataConfigType() {
            super(DataConfigComposerDraftModel.class, DataConfig.class);
        }
    }

    public static final class EditorType extends ComposerType<InfiniEditorComposerDraftModel, EditorComposer> {
        public static final EditorType INSTANCE = new EditorType();

        public EditorType() {
            super(InfiniEditorComposerDraftModel.class, EditorComposer.class);
        }
    }

    public static final class FeatureConfigType extends ComposerType<FeatureConfigDraftModel, FeatureConfig> {
        public static final FeatureConfigType INSTANCE = new FeatureConfigType();

        public FeatureConfigType() {
            super(FeatureConfigDraftModel.class, FeatureConfig.class);
        }
    }

    public static final class FlowConfigType extends ComposerType<FlowConfigDraftModel, FlowConfig> {
        public static final FlowConfigType INSTANCE = new FlowConfigType();

        public FlowConfigType() {
            super(FlowConfigDraftModel.class, FlowConfig.class);
        }
    }

    public static final class PublishType extends ComposerType<PublishComposerDraftModel, PublishComposer> {
        public static final PublishType INSTANCE = new PublishType();

        public PublishType() {
            super(PublishComposerDraftModel.class, PublishComposer.class);
        }
    }

    public ComposerType(Class<D> cls, Class<C> cls2) {
        this.draftClass = cls;
        this.composerClass = cls2;
    }
}
