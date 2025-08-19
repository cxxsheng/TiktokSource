package com.ss.android.ugc.aweme.social.camera.config.text;

import X.C535300KsH;
import X.C543240LCd;
import X.C543250LCe;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.services.composer.common.BizDataCompat;
import com.ss.android.ugc.aweme.services.composer.common.Creation;
import com.ss.android.ugc.aweme.services.composer.common.CreationDslKt;
import com.ss.android.ugc.aweme.services.composer.draft.AlbumComposerDraftModel;
import com.ss.android.ugc.aweme.services.composer.draft.BizDataComposerDraftModel;
import com.ss.android.ugc.aweme.services.composer.draft.CameraComposerDraftModel;
import com.ss.android.ugc.aweme.services.composer.draft.DataConfigComposerDraftModel;
import com.ss.android.ugc.aweme.services.composer.draft.InfiniEditorComposerDraftModel;
import com.ss.android.ugc.aweme.services.composer.draft.PublishComposerDraftModel;
import com.ss.android.ugc.aweme.social.camera.config.ISocialCameraCreation;
import com.ss.android.ugc.aweme.utils.GsonProvider;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.android.ugc.aweme.utils.SocialLog;
import com.ss.ugc.aweme.EditorCanvasConfig;
import com.ss.ugc.aweme.EditorComposer;
import com.ss.ugc.aweme.EditorInstance;
import com.ss.ugc.aweme.EditorResource;
import com.ss.ugc.aweme.creation.BizData;
import com.ss.ugc.aweme.creation.DataConfig;
import com.ss.ugc.aweme.creation.album.AlbumComposer;
import com.ss.ugc.aweme.creation.camera.CameraComposer;
import com.ss.ugc.aweme.creation.publish.PublishComposer;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS896S0100000_12;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes5.dex */
public final class SocialTextCreationCreator implements ISocialCameraCreation {
    public static final SocialTextCreationCreator LIZ = new SocialTextCreationCreator();

    @Override // com.ss.android.ugc.aweme.social.camera.config.ISocialCameraCreation
    public final String LIZLLL() {
        return "TEXT";
    }

    @Override // com.ss.android.ugc.aweme.social.camera.config.ISocialCameraCreation
    public final String LJ() {
        return "social_camera_text_edit_name";
    }

    @Override // com.ss.android.ugc.aweme.social.camera.config.ISocialCameraCreation
    public final String LJIIJJI() {
        return "social_camera_text_biz_data_name";
    }

    @Override // com.ss.android.ugc.aweme.social.camera.config.ISocialCameraCreation
    public final String LIZ() {
        return ISocialCameraCreation.DefaultImpls.LJFF(this);
    }

    @Override // com.ss.android.ugc.aweme.social.camera.config.ISocialCameraCreation
    public final String LIZIZ() {
        return ISocialCameraCreation.DefaultImpls.LIZLLL(this);
    }

    @Override // com.ss.android.ugc.aweme.social.camera.config.ISocialCameraCreation
    public final String LJI() {
        return ISocialCameraCreation.DefaultImpls.LIZ(this);
    }

    @Override // com.ss.android.ugc.aweme.social.camera.config.ISocialCameraCreation
    public final String LJIIJ() {
        return ISocialCameraCreation.DefaultImpls.LIZJ(this);
    }

    @Override // com.ss.android.ugc.aweme.social.camera.config.ISocialCameraCreation
    public final Creation LJII(Creation creation) {
        Intrinsics.checkNotNullParameter(creation, "creation");
        return CreationDslKt.creation(new ALambdaS896S0100000_12(creation, 861));
    }

    @Override // com.ss.android.ugc.aweme.social.camera.config.ISocialCameraCreation
    public final Creation LJIIIZ(C535300KsH params) {
        Intrinsics.checkNotNullParameter(params, "params");
        return CreationDslKt.creation(new ALambdaS896S0100000_12(params, 860));
    }

    @Override // com.ss.android.ugc.aweme.social.camera.config.ISocialCameraCreation
    public final void LIZJ(BizDataComposerDraftModel bizDataComposerDraftModel, BizData bizData) {
        String content;
        Object objCreateFailure;
        BizDataCompat bizDataCompat;
        Intrinsics.checkNotNullParameter(bizData, "bizData");
        if (bizDataComposerDraftModel != null && (content = bizDataComposerDraftModel.getContent()) != null && (!StringsKt__StringsKt.isBlank(content))) {
            try {
                objCreateFailure = (C543240LCd) GsonUtil.fromJson(content, C543240LCd.class);
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.so.cam1.con1.tex.SocialTextCreationCreator", "recoverBizDataFromDraftModel", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            if (Result.m1872isFailureimpl(objCreateFailure)) {
                objCreateFailure = null;
            }
            C543240LCd c543240LCd = (C543240LCd) objCreateFailure;
            if (c543240LCd != null) {
                bizData.setEnterFrom(c543240LCd.LIZJ());
                bizData.setShootWay(c543240LCd.LIZLLL());
                bizData.setCreationId(c543240LCd.LIZIZ());
                if ((bizData instanceof BizDataCompat) && (bizDataCompat = (BizDataCompat) bizData) != null) {
                    bizDataCompat.setCallbackBusinessId(c543240LCd.LIZ());
                }
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.social.camera.config.ISocialCameraCreation
    public final void LJIIIIZZ(InfiniEditorComposerDraftModel infiniEditorComposerDraftModel, EditorComposer editorComposer) {
        String content;
        Object objCreateFailure;
        String url;
        EditorInstance editorInstance;
        EditorCanvasConfig canvasConfig;
        EditorInstance editorInstance2;
        EditorResource resource;
        EditorCanvasConfig canvasConfig2;
        EditorResource resource2;
        Intrinsics.checkNotNullParameter(editorComposer, "editorComposer");
        if (infiniEditorComposerDraftModel != null && (content = infiniEditorComposerDraftModel.getContent()) != null) {
            String topColor = null;
            if (!StringsKt__StringsKt.isBlank(content)) {
                try {
                    objCreateFailure = (C543250LCe) GsonProvider.CC.get().getGson().fromJson(content, C543250LCe.class);
                    Result.m1866constructorimpl(objCreateFailure);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.so.cam1.con1.tex.SocialTextCreationCreator", "recoverEditorFromDraftModel", "java/lang/Throwable", ProfileManager.VERSION);
                    objCreateFailure = ResultKt.createFailure(th);
                    Result.m1866constructorimpl(objCreateFailure);
                }
                if (Result.m1872isFailureimpl(objCreateFailure)) {
                    objCreateFailure = null;
                }
                C543250LCe c543250LCe = (C543250LCe) objCreateFailure;
                if (c543250LCe != null) {
                    SocialLog socialLog = SocialLog.LIZ;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("use SocialTextEditorDraftModel configPath = ");
                    sb.append(c543250LCe.LIZIZ());
                    sb.append(", configColor = ");
                    sb.append(c543250LCe.LIZ());
                    sb.append(", instances#url = ");
                    EditorInstance editorInstance3 = (EditorInstance) CollectionsKt___CollectionsKt.firstOrNull((List) editorComposer.getInstances());
                    if (editorInstance3 != null && (resource2 = editorInstance3.getResource()) != null) {
                        url = resource2.getUrl();
                    } else {
                        url = null;
                    }
                    sb.append(url);
                    sb.append(", instance#backgroudColor = ");
                    EditorInstance editorInstance4 = (EditorInstance) CollectionsKt___CollectionsKt.firstOrNull((List) editorComposer.getInstances());
                    if (editorInstance4 != null && (canvasConfig2 = editorInstance4.getCanvasConfig()) != null) {
                        topColor = canvasConfig2.getTopColor();
                    }
                    sb.append(topColor);
                    socialLog.LIZLLL("SocialTextCreationCreator", StringBuilderCache.release(sb));
                    String strLIZIZ = c543250LCe.LIZIZ();
                    if (strLIZIZ != null && (editorInstance2 = (EditorInstance) CollectionsKt___CollectionsKt.firstOrNull((List) editorComposer.getInstances())) != null && (resource = editorInstance2.getResource()) != null) {
                        resource.setUrl(strLIZIZ);
                    }
                    String strLIZ = c543250LCe.LIZ();
                    if (strLIZ != null && (editorInstance = (EditorInstance) CollectionsKt___CollectionsKt.firstOrNull((List) editorComposer.getInstances())) != null && (canvasConfig = editorInstance.getCanvasConfig()) != null) {
                        canvasConfig.setTopColor(strLIZ);
                    }
                }
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.social.camera.config.ISocialCameraCreation
    public final void LJFF(Function2<? super String, ? super Function1<? super CameraComposerDraftModel, ? extends CameraComposer>, Unit> function2, Function2<? super String, ? super Function1<? super InfiniEditorComposerDraftModel, ? extends EditorComposer>, Unit> function22, Function2<? super String, ? super Function1<? super PublishComposerDraftModel, ? extends PublishComposer>, Unit> function23, Function2<? super String, ? super Function1<? super AlbumComposerDraftModel, ? extends AlbumComposer>, Unit> function24, Function2<? super String, ? super Function1<? super BizDataComposerDraftModel, ? extends BizData>, Unit> function25, Function2<? super String, ? super Function1<? super DataConfigComposerDraftModel, ? extends DataConfig>, Unit> function26) {
        ISocialCameraCreation.DefaultImpls.LJI(this, function2, function22, function23, function24, function25, function26);
    }
}
