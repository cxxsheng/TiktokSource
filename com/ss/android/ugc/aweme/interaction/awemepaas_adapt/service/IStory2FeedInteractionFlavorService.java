package com.ss.android.ugc.aweme.interaction.awemepaas_adapt.service;

import com.ss.android.ugc.aweme.comment.api.bravo.config.BravoCommentConfig;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.interaction.waterfall.vm.Story2CommentPostViewModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import java.util.ArrayList;

/* loaded from: classes12.dex */
public interface IStory2FeedInteractionFlavorService {
    BravoCommentConfig LIZ(Aweme aweme, Story2CommentPostViewModel story2CommentPostViewModel);

    QIPresenter LIZIZ();

    void LIZJ(ArrayList<QUIModule> arrayList);
}
