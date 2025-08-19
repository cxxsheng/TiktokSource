package com.ss.android.ugc.aweme.social.camera.config;

import X.C535300KsH;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.services.composer.common.Creation;
import com.ss.android.ugc.aweme.services.composer.draft.AlbumComposerDraftModel;
import com.ss.android.ugc.aweme.services.composer.draft.BizDataComposerDraftModel;
import com.ss.android.ugc.aweme.services.composer.draft.CameraComposerDraftModel;
import com.ss.android.ugc.aweme.services.composer.draft.DataConfigComposerDraftModel;
import com.ss.android.ugc.aweme.services.composer.draft.InfiniEditorComposerDraftModel;
import com.ss.android.ugc.aweme.services.composer.draft.PublishComposerDraftModel;
import com.ss.ugc.aweme.EditorComposer;
import com.ss.ugc.aweme.creation.BizData;
import com.ss.ugc.aweme.creation.DataConfig;
import com.ss.ugc.aweme.creation.album.AlbumComposer;
import com.ss.ugc.aweme.creation.camera.CameraComposer;
import com.ss.ugc.aweme.creation.publish.PublishComposer;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS485S0200000_12;
import kotlin.jvm.internal.ALambdaS896S0100000_12;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public interface ISocialCameraCreation {
    String LIZ();

    String LIZIZ();

    void LIZJ(BizDataComposerDraftModel bizDataComposerDraftModel, BizData bizData);

    String LIZLLL();

    String LJ();

    void LJFF(Function2<? super String, ? super Function1<? super CameraComposerDraftModel, ? extends CameraComposer>, Unit> function2, Function2<? super String, ? super Function1<? super InfiniEditorComposerDraftModel, ? extends EditorComposer>, Unit> function22, Function2<? super String, ? super Function1<? super PublishComposerDraftModel, ? extends PublishComposer>, Unit> function23, Function2<? super String, ? super Function1<? super AlbumComposerDraftModel, ? extends AlbumComposer>, Unit> function24, Function2<? super String, ? super Function1<? super BizDataComposerDraftModel, ? extends BizData>, Unit> function25, Function2<? super String, ? super Function1<? super DataConfigComposerDraftModel, ? extends DataConfig>, Unit> function26);

    String LJI();

    Creation LJII(Creation creation);

    void LJIIIIZZ(InfiniEditorComposerDraftModel infiniEditorComposerDraftModel, EditorComposer editorComposer);

    Creation LJIIIZ(C535300KsH c535300KsH);

    String LJIIJ();

    String LJIIJJI();

    public static final class DefaultImpls {
        public static String LIZ(ISocialCameraCreation iSocialCameraCreation) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(iSocialCameraCreation.LIZLLL());
            sb.append("_album_config_name");
            return StringBuilderCache.release(sb);
        }

        public static String LIZIZ(ISocialCameraCreation iSocialCameraCreation) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(iSocialCameraCreation.LIZLLL());
            sb.append("_biz_data_config_name");
            return StringBuilderCache.release(sb);
        }

        public static String LIZJ(ISocialCameraCreation iSocialCameraCreation) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(iSocialCameraCreation.LIZLLL());
            sb.append("_camera_config_name");
            return StringBuilderCache.release(sb);
        }

        public static String LIZLLL(ISocialCameraCreation iSocialCameraCreation) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(iSocialCameraCreation.LIZLLL());
            sb.append("_data_config_name");
            return StringBuilderCache.release(sb);
        }

        public static String LJ(ISocialCameraCreation iSocialCameraCreation) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(iSocialCameraCreation.LIZLLL());
            sb.append("_edit_config_name");
            return StringBuilderCache.release(sb);
        }

        public static String LJFF(ISocialCameraCreation iSocialCameraCreation) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(iSocialCameraCreation.LIZLLL());
            sb.append("_publish_config_name");
            return StringBuilderCache.release(sb);
        }

        public static void LJI(ISocialCameraCreation iSocialCameraCreation, Function2<? super String, ? super Function1<? super CameraComposerDraftModel, ? extends CameraComposer>, Unit> cameraConfigRegister, Function2<? super String, ? super Function1<? super InfiniEditorComposerDraftModel, ? extends EditorComposer>, Unit> editConfigRegister, Function2<? super String, ? super Function1<? super PublishComposerDraftModel, ? extends PublishComposer>, Unit> publishConfigRegister, Function2<? super String, ? super Function1<? super AlbumComposerDraftModel, ? extends AlbumComposer>, Unit> albumConfigRegister, Function2<? super String, ? super Function1<? super BizDataComposerDraftModel, ? extends BizData>, Unit> bizDataRegister, Function2<? super String, ? super Function1<? super DataConfigComposerDraftModel, ? extends DataConfig>, Unit> dataConfigRegister) {
            Intrinsics.checkNotNullParameter(cameraConfigRegister, "cameraConfigRegister");
            Intrinsics.checkNotNullParameter(editConfigRegister, "editConfigRegister");
            Intrinsics.checkNotNullParameter(publishConfigRegister, "publishConfigRegister");
            Intrinsics.checkNotNullParameter(albumConfigRegister, "albumConfigRegister");
            Intrinsics.checkNotNullParameter(bizDataRegister, "bizDataRegister");
            Intrinsics.checkNotNullParameter(dataConfigRegister, "dataConfigRegister");
            Creation creationLJIIIZ = iSocialCameraCreation.LJIIIZ(new C535300KsH("social_default_enterFrom", "social_default_shootWay", null));
            String strLJIIJ = iSocialCameraCreation.LJIIJ();
            if (strLJIIJ.length() > 0) {
                cameraConfigRegister.invoke(strLJIIJ, new ALambdaS896S0100000_12(creationLJIIIZ, 848));
            }
            String strLJ = iSocialCameraCreation.LJ();
            if (strLJ.length() > 0) {
                editConfigRegister.invoke(strLJ, new ALambdaS485S0200000_12(creationLJIIIZ, iSocialCameraCreation, 293));
            }
            String strLIZ = iSocialCameraCreation.LIZ();
            if (strLIZ.length() > 0) {
                publishConfigRegister.invoke(strLIZ, new ALambdaS896S0100000_12(creationLJIIIZ, 849));
            }
            String strLJI = iSocialCameraCreation.LJI();
            if (strLJI.length() > 0) {
                albumConfigRegister.invoke(strLJI, new ALambdaS896S0100000_12(creationLJIIIZ, 850));
            }
            String strLJIIJJI = iSocialCameraCreation.LJIIJJI();
            if (strLJIIJJI.length() > 0) {
                bizDataRegister.invoke(strLJIIJJI, new ALambdaS485S0200000_12(creationLJIIIZ, iSocialCameraCreation, 292));
            }
            String strLIZIZ = iSocialCameraCreation.LIZIZ();
            if (strLIZIZ.length() > 0) {
                dataConfigRegister.invoke(strLIZIZ, new ALambdaS896S0100000_12(creationLJIIIZ, 847));
            }
        }
    }
}
