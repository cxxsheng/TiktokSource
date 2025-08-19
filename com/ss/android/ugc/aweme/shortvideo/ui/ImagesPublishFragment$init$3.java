package com.ss.android.ugc.aweme.shortvideo.ui;

import com.ss.android.ugc.aweme.draft.model.DraftSaveFrom;
import com.ss.android.ugc.aweme.shortvideo.util.PublishPerfMobHelper;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes11.dex */
public /* synthetic */ class ImagesPublishFragment$init$3 extends FunctionReferenceImpl implements Function0<Unit> {
    public ImagesPublishFragment$init$3(Object obj) {
        super(0, obj, ImagesPublishFragment.class, "saveDraftAction", "saveDraftAction()V", 0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        ImagesPublishFragment imagesPublishFragment = (ImagesPublishFragment) this.receiver;
        imagesPublishFragment.BV().getPublishSafeModel().setClickSaveDraftBtnTime(Long.valueOf(System.currentTimeMillis()));
        imagesPublishFragment.YV(DraftSaveFrom.IMAGE_CLICK_SAVE);
        PublishPerfMobHelper publishPerfMobHelper = imagesPublishFragment.v1;
        if (publishPerfMobHelper != null) {
            publishPerfMobHelper.LIZ("save_draft");
        }
    }
}
