package com.bytedance.ies.ugc.aweme.photos.feed.uimodule;

import android.view.View;
import com.bytedance.ies.ugc.aweme.photos.ab.ImageDescTouchEventOpt;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.quick.common.FeedRootModuleConfig;
import com.ss.android.ugc.aweme.feed.quick.uimodule.extend.IExtendFeedRootUIModuleExtension;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import java.util.List;
import kotlin.Lazy;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class FeedPhotosModuleProvider implements IExtendFeedRootUIModuleExtension {
    public static volatile FeedPhotosModuleProvider LIZ;

    public static FeedPhotosModuleProvider LIZJ() {
        if (LIZ == null) {
            synchronized (FeedPhotosModuleProvider.class) {
                if (LIZ == null) {
                    LIZ = new FeedPhotosModuleProvider();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.uimodule.extend.IExtendFeedRootUIModuleExtension
    public final List<QIPresenter> LIZ(FeedRootModuleConfig feedRootModuleConfig, VideoItemParams videoItemParams, View rootView, View quickRootView, IExtendFeedRootUIModuleExtension.FeedType type) {
        Intrinsics.checkNotNullParameter(feedRootModuleConfig, "feedRootModuleConfig");
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        Intrinsics.checkNotNullParameter(quickRootView, "quickRootView");
        Intrinsics.checkNotNullParameter(type, "type");
        List<QIPresenter> listMutableListOf = CollectionsKt__CollectionsKt.mutableListOf(new PhotosScaleTransPresenter());
        Lazy lazy = ImageDescTouchEventOpt.LIZ;
        if (((Boolean) ImageDescTouchEventOpt.LIZ.getValue()).booleanValue()) {
            listMutableListOf.add(new PhotosDescDispatchPresenter());
        }
        return listMutableListOf;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0063  */
    @Override // com.ss.android.ugc.aweme.feed.quick.uimodule.extend.IExtendFeedRootUIModuleExtension
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.List<com.ss.android.ugc.aweme.kiwi.ui.QUIModule> LIZIZ(com.ss.android.ugc.aweme.feed.quick.common.FeedRootModuleConfig r4, android.view.View r5, android.view.View r6, java.lang.String r7, com.ss.android.ugc.aweme.feed.quick.uimodule.extend.IExtendFeedRootUIModuleExtension.FeedType r8, int r9, com.ss.android.ugc.aweme.feed.model.BaseFeedPageParams r10) {
        /*
            r3 = this;
            java.lang.String r0 = "feedRootModuleConfig"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            java.lang.String r0 = "rootView"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            java.lang.String r0 = "quickRootView"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            java.lang.String r0 = "eventType"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            java.lang.String r0 = "type"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            java.lang.String r0 = "baseFeedPageParams"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r0)
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            com.ss.android.ugc.aweme.feed.quick.uimodule.extend.IExtendFeedRootUIModuleExtension$FeedType r0 = com.ss.android.ugc.aweme.feed.quick.uimodule.extend.IExtendFeedRootUIModuleExtension.FeedType.TYPE_ALL
            if (r8 == r0) goto L2b
            com.ss.android.ugc.aweme.feed.quick.uimodule.extend.IExtendFeedRootUIModuleExtension$FeedType r0 = com.ss.android.ugc.aweme.feed.quick.uimodule.extend.IExtendFeedRootUIModuleExtension.FeedType.TYPE_BASIC
            if (r8 != r0) goto L85
        L2b:
            com.bytedance.ies.ugc.aweme.photos.ab.PhotoFirstLaunchOptAB2$Config r0 = com.bytedance.ies.ugc.aweme.photos.ab.PhotoFirstLaunchOptAB2.LIZ()
            boolean r0 = r0.getSync()
            if (r0 != 0) goto L6b
            com.bytedance.ies.ugc.aweme.photos.ab.PhotoColdLaunchAB$ColdLaunchConfig r0 = com.bytedance.ies.ugc.aweme.photos.ab.PhotoColdLaunchAB.LIZ()
            java.util.List r0 = r0.getCoverOptScene()
            boolean r0 = r0.contains(r7)
            if (r0 != 0) goto L63
            com.bytedance.ies.ugc.aweme.photos.ab.PhotoVideoDetailFirstPerfAB$FirstPerfConfig r0 = com.bytedance.ies.ugc.aweme.photos.ab.PhotoVideoDetailFirstPerfAB.LIZ
            kotlin.Lazy r1 = com.bytedance.ies.ugc.aweme.photos.ab.PhotoVideoDetailFirstPerfAB.LIZIZ
            java.lang.Object r0 = r1.getValue()
            com.bytedance.ies.ugc.aweme.photos.ab.PhotoVideoDetailFirstPerfAB$FirstPerfConfig r0 = (com.bytedance.ies.ugc.aweme.photos.ab.PhotoVideoDetailFirstPerfAB.FirstPerfConfig) r0
            java.util.List r0 = r0.getScene()
            boolean r0 = r0.contains(r7)
            if (r0 == 0) goto L6b
            java.lang.Object r0 = r1.getValue()
            com.bytedance.ies.ugc.aweme.photos.ab.PhotoVideoDetailFirstPerfAB$FirstPerfConfig r0 = (com.bytedance.ies.ugc.aweme.photos.ab.PhotoVideoDetailFirstPerfAB.FirstPerfConfig) r0
            boolean r0 = r0.getCoverOpt()
            if (r0 == 0) goto L6b
        L63:
            com.bytedance.ies.ugc.aweme.photos.feed.uimodule.FeedPhotosCoverModule r0 = new com.bytedance.ies.ugc.aweme.photos.feed.uimodule.FeedPhotosCoverModule
            r0.<init>()
            r2.add(r0)
        L6b:
            boolean r0 = r4.LJJII
            if (r0 == 0) goto L7d
            boolean r0 = r4.LIZIZ()
            if (r0 != 0) goto L7d
            com.bytedance.ies.ugc.aweme.photos.feed.uimodule.PhotoLeftGenericRootModule r0 = new com.bytedance.ies.ugc.aweme.photos.feed.uimodule.PhotoLeftGenericRootModule
            r0.<init>()
            r2.add(r0)
        L7d:
            com.bytedance.ies.ugc.aweme.photos.feed.uimodule.PhotosOtherBizModule r0 = new com.bytedance.ies.ugc.aweme.photos.feed.uimodule.PhotosOtherBizModule
            r0.<init>()
            r2.add(r0)
        L85:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ies.ugc.aweme.photos.feed.uimodule.FeedPhotosModuleProvider.LIZIZ(com.ss.android.ugc.aweme.feed.quick.common.FeedRootModuleConfig, android.view.View, android.view.View, java.lang.String, com.ss.android.ugc.aweme.feed.quick.uimodule.extend.IExtendFeedRootUIModuleExtension$FeedType, int, com.ss.android.ugc.aweme.feed.model.BaseFeedPageParams):java.util.List");
    }
}
