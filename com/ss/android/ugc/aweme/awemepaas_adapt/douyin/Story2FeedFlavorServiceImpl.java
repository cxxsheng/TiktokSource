package com.ss.android.ugc.aweme.awemepaas_adapt.douyin;

import com.ss.android.ugc.aweme.awemepaas_adapt.service.IStory2FeedFlavorService;
import com.ss.android.ugc.aweme.familiar.friends_story.card.forward.Story2LynxBgModule;
import com.ss.android.ugc.aweme.familiar.friends_story.card.quick.Story2FeedLongPressModule;
import com.ss.android.ugc.aweme.familiar.friends_story.card.quick.Story2FeedPostTagModule;
import com.ss.android.ugc.aweme.familiar.friends_story.card.quick.slides.Story2SlidesTagModule;
import com.ss.android.ugc.aweme.familiar.friends_story.card.quick.video.widget.Story2VideoWidgetModule;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class Story2FeedFlavorServiceImpl implements IStory2FeedFlavorService {
    public static volatile Story2FeedFlavorServiceImpl LIZ;

    public static Story2FeedFlavorServiceImpl LIZ() {
        if (LIZ == null) {
            synchronized (Story2FeedFlavorServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new Story2FeedFlavorServiceImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.awemepaas_adapt.service.IStory2FeedFlavorService
    public final void addModulesForSlidesPhoto(List<QUIModule> modules) {
        Intrinsics.checkNotNullParameter(modules, "modules");
        ArrayList arrayList = (ArrayList) modules;
        arrayList.add(new Story2FeedLongPressModule());
        arrayList.add(new Story2FeedPostTagModule());
        arrayList.add(new Story2SlidesTagModule());
    }

    @Override // com.ss.android.ugc.aweme.awemepaas_adapt.service.IStory2FeedFlavorService
    public final void addModulesForVideo(List<QUIModule> modules) {
        Intrinsics.checkNotNullParameter(modules, "modules");
        ArrayList arrayList = (ArrayList) modules;
        arrayList.add(new Story2LynxBgModule());
        arrayList.add(new Story2FeedLongPressModule());
        arrayList.add(new Story2FeedPostTagModule());
        arrayList.add(new Story2VideoWidgetModule());
    }
}
