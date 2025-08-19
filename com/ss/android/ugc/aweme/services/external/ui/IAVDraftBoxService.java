package com.ss.android.ugc.aweme.services.external.ui;

import android.content.Context;
import android.os.Bundle;
import com.ss.android.ugc.aweme.draft.model.AwemeDraft;
import com.ss.android.ugc.aweme.services.social.composer.VideoComposer;
import kotlin.Deprecated;

/* loaded from: classes2.dex */
public interface IAVDraftBoxService {

    public static final class DefaultImpls {
    }

    void enterDraftBoxPage(Context context, Bundle bundle);

    void enterEditDraftPage(Context context, AwemeDraft awemeDraft);

    void enterEditDraftPage(Context context, AwemeDraft awemeDraft, Integer num);

    @Deprecated(message = "请直接在draft内设置creation字段以完成自定义：draft.setCreation(creation)")
    void enterEditDraftPage(Context context, AwemeDraft awemeDraft, Integer num, VideoComposer videoComposer);
}
