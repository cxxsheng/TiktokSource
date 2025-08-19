package com.ss.android.ugc.aweme.interaction.awemepaas_adapt.douyin;

import com.im.infra.utils.NullableExtensionsKt;
import com.ss.android.ugc.aweme.comment.api.bravo.config.BravoCommentConfig;
import com.ss.android.ugc.aweme.comment.api.bravo.config.BravoInputConfig;
import com.ss.android.ugc.aweme.comment.api.bravo.config.CompatConfig;
import com.ss.android.ugc.aweme.comment.api.bravo.config.ImagesPreviewConfig;
import com.ss.android.ugc.aweme.comment.api.bravo.config.InputAreaConfig;
import com.ss.android.ugc.aweme.comment.api.bravo.config.TopAreaConfig;
import com.ss.android.ugc.aweme.comment.api.bravo.config.WordCountConfig;
import com.ss.android.ugc.aweme.comment.param.CommentListScene;
import com.ss.android.ugc.aweme.comment.param.CommentPublishScene;
import com.ss.android.ugc.aweme.comment.param.ImagePageConfig;
import com.ss.android.ugc.aweme.experiment.CommentMultiImageCountSetting;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeStatistics;
import com.ss.android.ugc.aweme.interaction.awemepaas_adapt.service.IStory2FeedInteractionFlavorService;
import com.ss.android.ugc.aweme.interaction.waterfall.comment.Story2FeedCommentCountModule;
import com.ss.android.ugc.aweme.interaction.waterfall.comment.Story2FeedCommentListModule;
import com.ss.android.ugc.aweme.interaction.waterfall.comment.Story2FeedCommentListPresenter;
import com.ss.android.ugc.aweme.interaction.waterfall.digg.Story2FeedDiggListModule;
import com.ss.android.ugc.aweme.interaction.waterfall.vm.Story2CommentPostViewModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class Story2FeedInteractionFlavorServiceImpl implements IStory2FeedInteractionFlavorService {
    public static volatile Story2FeedInteractionFlavorServiceImpl LIZ;

    public static Story2FeedInteractionFlavorServiceImpl LIZLLL() {
        if (LIZ == null) {
            synchronized (Story2FeedInteractionFlavorServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new Story2FeedInteractionFlavorServiceImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.interaction.awemepaas_adapt.service.IStory2FeedInteractionFlavorService
    public final QIPresenter LIZIZ() {
        return new Story2FeedCommentListPresenter();
    }

    @Override // com.ss.android.ugc.aweme.interaction.awemepaas_adapt.service.IStory2FeedInteractionFlavorService
    public final void LIZJ(ArrayList<QUIModule> modules) {
        Intrinsics.checkNotNullParameter(modules, "modules");
        modules.add(new Story2FeedDiggListModule());
        modules.add(new Story2FeedCommentListModule());
        modules.add(new Story2FeedCommentCountModule());
    }

    @Override // com.ss.android.ugc.aweme.interaction.awemepaas_adapt.service.IStory2FeedInteractionFlavorService
    public final BravoCommentConfig LIZ(Aweme aweme, Story2CommentPostViewModel story2CommentPostViewModel) {
        Long lValueOf;
        AwemeStatistics statistics;
        if (aweme != null && (statistics = aweme.getStatistics()) != null) {
            lValueOf = Long.valueOf(statistics.getCommentCount());
        } else {
            lValueOf = null;
        }
        return new BravoCommentConfig(CommentListScene.STORY_FLOW, NullableExtensionsKt.LIZIZ(lValueOf), new TopAreaConfig(3), null, new BravoInputConfig(CommentPublishScene.UNKNOWN, null, new InputAreaConfig(true, null, -1, null), null, null, null, new WordCountConfig(true, 0, false), new ImagesPreviewConfig(CommentMultiImageCountSetting.LIZ()), null, null, null, null, false, null, new CompatConfig(null, true, null, null, 32)), new ImagePageConfig(false, false, false, false, new ArrayList(), null), null, null, null, null, 1992);
    }
}
