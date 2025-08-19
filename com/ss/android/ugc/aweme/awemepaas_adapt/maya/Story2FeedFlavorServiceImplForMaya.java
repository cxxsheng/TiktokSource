package com.ss.android.ugc.aweme.awemepaas_adapt.maya;

import com.ss.android.ugc.aweme.awemepaas_adapt.service.IStory2FeedFlavorService;
import com.ss.android.ugc.aweme.familiar.friends_story.card.forward.Story2LynxBgModule;
import com.ss.android.ugc.aweme.familiar.friends_story.card.quick.Story2FeedLongPressModule;
import com.ss.android.ugc.aweme.familiar.friends_story.card.quick.slides.Story2SlidesTagModule;
import com.ss.android.ugc.aweme.familiar.friends_story.card.quick.video.widget.Story2VideoWidgetModule;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class Story2FeedFlavorServiceImplForMaya implements IStory2FeedFlavorService {
    @Override // com.ss.android.ugc.aweme.awemepaas_adapt.service.IStory2FeedFlavorService
    public void addModulesForSlidesPhoto(List<QUIModule> modules) {
        Intrinsics.checkNotNullParameter(modules, "modules");
        modules.add(new Story2FeedLongPressModule());
        modules.add(new Story2SlidesTagModule());
    }

    @Override // com.ss.android.ugc.aweme.awemepaas_adapt.service.IStory2FeedFlavorService
    public void addModulesForVideo(List<QUIModule> modules) {
        Intrinsics.checkNotNullParameter(modules, "modules");
        modules.add(new Story2LynxBgModule());
        modules.add(new Story2FeedLongPressModule());
        modules.add(new Story2VideoWidgetModule());
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0094 A[EDGE_INSN: B:48:0x0094->B:45:0x0094 BREAK  A[LOOP:0: B:27:0x005a->B:38:0x007e], SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Boolean commentItemListSame(com.ss.android.ugc.aweme.feed.bean.FamiliarFeed r8, com.ss.android.ugc.aweme.feed.bean.FamiliarFeed r9) {
        /*
            r7 = this;
            java.lang.String r0 = "oldItem"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            java.lang.String r0 = "newItem"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
            X.03e9 r0 = r8.LJJLIIIJLLLLLLLZ()
            r6 = 0
            if (r0 == 0) goto L92
            java.util.List r4 = r0.LIZ()
        L15:
            X.03e9 r0 = r9.LJJLIIIJLLLLLLLZ()
            if (r0 == 0) goto L90
            java.util.List r5 = r0.LIZ()
        L1f:
            r2 = 0
            if (r4 == 0) goto L28
            boolean r0 = r4.isEmpty()
            if (r0 == 0) goto L87
        L28:
            if (r5 == 0) goto L97
            boolean r0 = r5.isEmpty()
            if (r0 != 0) goto L97
            if (r4 != 0) goto L87
            r1 = r6
        L33:
            if (r5 == 0) goto L85
            int r0 = r5.size()
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
        L3d:
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L94
            if (r4 == 0) goto L4b
            kotlin.ranges.IntRange r0 = kotlin.collections.CollectionsKt.getIndices(r4)
            if (r0 != 0) goto L50
        L4b:
            kotlin.ranges.IntRange r0 = new kotlin.ranges.IntRange
            r0.<init>(r2, r2)
        L50:
            int r3 = r0.getFirst()
            int r2 = r0.getLast()
            if (r3 > r2) goto L97
        L5a:
            if (r4 == 0) goto L83
            java.lang.Object r0 = r4.get(r3)
            com.ss.android.ugc.aweme.comment.model.Comment r0 = (com.ss.android.ugc.aweme.comment.model.Comment) r0
            if (r0 == 0) goto L83
            java.lang.String r1 = r0.getCid()
        L68:
            if (r5 == 0) goto L81
            java.lang.Object r0 = r5.get(r3)
            com.ss.android.ugc.aweme.comment.model.Comment r0 = (com.ss.android.ugc.aweme.comment.model.Comment) r0
            if (r0 == 0) goto L81
            java.lang.String r0 = r0.getCid()
        L76:
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L94
            if (r3 == r2) goto L97
            int r3 = r3 + 1
            goto L5a
        L81:
            r0 = r6
            goto L76
        L83:
            r1 = r6
            goto L68
        L85:
            r0 = r6
            goto L3d
        L87:
            int r0 = r4.size()
            java.lang.Integer r1 = java.lang.Integer.valueOf(r0)
            goto L33
        L90:
            r5 = r6
            goto L1f
        L92:
            r4 = r6
            goto L15
        L94:
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            return r0
        L97:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.awemepaas_adapt.maya.Story2FeedFlavorServiceImplForMaya.commentItemListSame(com.ss.android.ugc.aweme.feed.bean.FamiliarFeed, com.ss.android.ugc.aweme.feed.bean.FamiliarFeed):java.lang.Boolean");
    }
}
