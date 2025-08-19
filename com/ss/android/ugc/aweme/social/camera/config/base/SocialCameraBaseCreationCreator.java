package com.ss.android.ugc.aweme.social.camera.config.base;

import X.C0LD1;
import X.C535300KsH;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.services.composer.common.Creation;
import com.ss.android.ugc.aweme.services.composer.common.CreationDslKt;
import com.ss.android.ugc.aweme.services.composer.draft.AlbumComposerDraftModel;
import com.ss.android.ugc.aweme.services.composer.draft.BizDataComposerDraftModel;
import com.ss.android.ugc.aweme.services.composer.draft.CameraComposerDraftModel;
import com.ss.android.ugc.aweme.services.composer.draft.DataConfigComposerDraftModel;
import com.ss.android.ugc.aweme.services.composer.draft.InfiniEditorComposerDraftModel;
import com.ss.android.ugc.aweme.services.composer.draft.PublishComposerDraftModel;
import com.ss.android.ugc.aweme.social.camera.config.ISocialCameraCreation;
import com.ss.android.ugc.aweme.social.camera.config.base.SocialCameraBaseCreationCreator;
import com.ss.android.ugc.aweme.utils.GsonProvider;
import com.ss.android.ugc.aweme.utils.SocialLog;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.aweme.EditorComposer;
import com.ss.ugc.aweme.creation.BizData;
import com.ss.ugc.aweme.creation.DataConfig;
import com.ss.ugc.aweme.creation.album.AlbumComposer;
import com.ss.ugc.aweme.creation.camera.CameraComposer;
import com.ss.ugc.aweme.creation.publish.PublishComposer;
import io.reactivex.schedulers.Schedulers;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS485S0200000_12;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public final class SocialCameraBaseCreationCreator implements ISocialCameraCreation {
    public final C0LD1 LIZ;
    public final String LIZIZ;

    @Override // com.ss.android.ugc.aweme.social.camera.config.ISocialCameraCreation
    public final String LIZLLL() {
        return "base";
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
    public final String LJ() {
        return ISocialCameraCreation.DefaultImpls.LJ(this);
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
    public final String LJIIJJI() {
        return ISocialCameraCreation.DefaultImpls.LIZIZ(this);
    }

    @Override // com.ss.android.ugc.aweme.social.camera.config.ISocialCameraCreation
    public final Creation LJII(Creation creation) {
        Intrinsics.checkNotNullParameter(creation, "creation");
        LJIIL(new ALambdaS485S0200000_12(creation, this, 295));
        return creation;
    }

    public final void LJIIL(Function1<? super C0LD1, Unit> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        block.invoke(this.LIZ);
    }

    @Override // com.ss.android.ugc.aweme.social.camera.config.ISocialCameraCreation
    public final Creation LJIIIZ(C535300KsH params) {
        Intrinsics.checkNotNullParameter(params, "params");
        final Creation creation = CreationDslKt.creation(new ALambdaS485S0200000_12(this, params, 294));
        Schedulers.io().scheduleDirect(new Runnable() { // from class: X.0LCu
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                Object objCreateFailure;
                try {
                    SocialLog.LIZ.LIZLLL(this.LIZIZ, GsonProvider.CC.get().getGson().toJson(creation));
                    objCreateFailure = Unit.INSTANCE;
                    Result.m1866constructorimpl(objCreateFailure);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.so.cam1.con1.ba.SocialCameraBaseCreationCreator$asyncLog$1", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                    objCreateFailure = ResultKt.createFailure(th);
                    Result.m1866constructorimpl(objCreateFailure);
                }
                SocialCameraBaseCreationCreator socialCameraBaseCreationCreator = this;
                Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
                if (thM1869exceptionOrNullimpl != null) {
                    SocialLog socialLog = SocialLog.LIZ;
                    String tag = socialCameraBaseCreationCreator.LIZIZ;
                    Intrinsics.checkNotNullParameter(tag, "tag");
                    SocialLog.LJ(6, tag, "asyncLog error", thM1869exceptionOrNullimpl);
                }
            }
        });
        return creation;
    }

    @Override // com.ss.android.ugc.aweme.social.camera.config.ISocialCameraCreation
    public final void LIZJ(BizDataComposerDraftModel bizDataComposerDraftModel, BizData bizData) {
        Intrinsics.checkNotNullParameter(bizData, "bizData");
    }

    @Override // com.ss.android.ugc.aweme.social.camera.config.ISocialCameraCreation
    public final void LJIIIIZZ(InfiniEditorComposerDraftModel infiniEditorComposerDraftModel, EditorComposer editorComposer) {
        Intrinsics.checkNotNullParameter(editorComposer, "editorComposer");
    }

    public SocialCameraBaseCreationCreator(BaseMerger merger, String tag) {
        Intrinsics.checkNotNullParameter(merger, "merger");
        Intrinsics.checkNotNullParameter(tag, "tag");
        this.LIZ = merger;
        this.LIZIZ = tag;
    }

    @Override // com.ss.android.ugc.aweme.social.camera.config.ISocialCameraCreation
    public final void LJFF(Function2<? super String, ? super Function1<? super CameraComposerDraftModel, ? extends CameraComposer>, Unit> function2, Function2<? super String, ? super Function1<? super InfiniEditorComposerDraftModel, ? extends EditorComposer>, Unit> function22, Function2<? super String, ? super Function1<? super PublishComposerDraftModel, ? extends PublishComposer>, Unit> function23, Function2<? super String, ? super Function1<? super AlbumComposerDraftModel, ? extends AlbumComposer>, Unit> function24, Function2<? super String, ? super Function1<? super BizDataComposerDraftModel, ? extends BizData>, Unit> function25, Function2<? super String, ? super Function1<? super DataConfigComposerDraftModel, ? extends DataConfig>, Unit> function26) {
        ISocialCameraCreation.DefaultImpls.LJI(this, function2, function22, function23, function24, function25, function26);
    }
}
