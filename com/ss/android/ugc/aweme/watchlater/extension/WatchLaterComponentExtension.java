package com.ss.android.ugc.aweme.watchlater.extension;

import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.bytedance.dux.panel.DuxBasicPanel;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.detail.extensions.IDetailFeedContext;
import com.ss.android.ugc.aweme.detail.extensions.component.AbsDetailFeedComponent;
import com.ss.android.ugc.aweme.detail.extensions.component.DetailFeedComponentExtension;
import com.ss.android.ugc.aweme.detail.extensions.component.DetailFeedComponentGroup;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.feed.plato.core.FeedComponentGroup;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.GeckoUtils;
import com.ss.android.ugc.aweme.watchlater.component.WatchLaterFeedComponent;
import com.ss.android.ugc.aweme.watchlater.vm.dataflow.WatchLaterRecommendVM;
import java.io.File;
import kotlin.jvm.internal.ALambdaS83S0400000_2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes6.dex */
public final class WatchLaterComponentExtension extends DetailFeedComponentExtension<FeedParam> {
    @Override // com.ss.android.ugc.aweme.detail.extensions.component.DetailFeedComponentExtension
    public DetailFeedComponentGroup<FeedParam> createDetailFeedComponent() {
        DetailFeedComponentGroup<FeedParam> detailFeedComponentGroup = new DetailFeedComponentGroup<>(getDetailFeedContext());
        final IDetailFeedContext<PARAM> detailFeedContext = detailFeedComponentGroup.getDetailFeedContext();
        detailFeedComponentGroup.addComponent(new AbsDetailFeedComponent<FeedParam>(detailFeedContext) { // from class: X.0Lzh
            @Override // com.ss.android.ugc.aweme.detail.extensions.component.AbsDetailFeedComponent, com.ss.android.ugc.aweme.detail.extensions.component.IDetailFeedComponent
            public final void onActivityDestroy() {
                Aweme aweme;
                IFeedViewHolder currentViewHolderP;
                super.onActivityDestroy();
                InterfaceC1659530tB6 feedContextNullable = getDetailFeedContext().getFeedContextNullable();
                String aid = null;
                if (feedContextNullable != null && (currentViewHolderP = feedContextNullable.getCurrentViewHolderP()) != null) {
                    aweme = currentViewHolderP.getAweme();
                } else {
                    aweme = null;
                }
                if (aweme != null) {
                    aid = aweme.getAid();
                }
                EventBusWrapper.post(new C565170LzM(aid, false, false, true, false, false, 0, 118));
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(detailFeedContext);
                Intrinsics.checkNotNullParameter(detailFeedContext, "detailFeedContext");
            }

            @Override // com.ss.android.ugc.aweme.detail.extensions.component.AbsDetailFeedComponent, com.ss.android.ugc.aweme.detail.extensions.component.IDetailFeedComponent
            public final void afterOnViewCreated(View view, Bundle bundle) {
                InterfaceC1659530tB6 feedContextNullable;
                Context contextP;
                Activity activityP;
                FragmentActivity fragmentActivity;
                FragmentManager supportFragmentManager;
                Uri uriFromFile;
                Intrinsics.checkNotNullParameter(view, "view");
                if (Intrinsics.areEqual(getDetailFeedContext().LJJIL().getEventType(), "watch_later_recommend")) {
                    boolean z = C1987907jm.LIZ;
                    if (C1987907jm.LIZ) {
                        Keva keva = WatchLaterRecommendVM.f;
                        long j = WatchLaterRecommendVM.f.getLong("watch_later_rec_inner_guide_timestamp", 0L);
                        if ((j <= 0 || System.currentTimeMillis() - j > 86400000) && (feedContextNullable = getDetailFeedContext().getFeedContextNullable()) != null && (contextP = feedContextNullable.getContextP()) != null) {
                            InterfaceC1659530tB6 feedContextNullable2 = getDetailFeedContext().getFeedContextNullable();
                            Uri uri = null;
                            if (feedContextNullable2 != null) {
                                activityP = feedContextNullable2.getActivityP();
                            } else {
                                activityP = null;
                            }
                            if ((activityP instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) activityP) != null && (supportFragmentManager = fragmentActivity.getSupportFragmentManager()) != null) {
                                ALambdaS83S0400000_2 aLambdaS83S0400000_2 = new ALambdaS83S0400000_2(new Ref.ObjectRef(), (Ref.ObjectRef<DuxBasicPanel>) contextP, (Context) supportFragmentManager, (FragmentManager) this, (C565380Lzh) 10);
                                String channelPath = GeckoUtils.getChannelPath(C1532150pre.LJ.LIZ(), "ml_video_online_resource");
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append(channelPath);
                                sb.append(File.separator);
                                sb.append("/watch_later/watch_later_add_guide.webp");
                                String strRelease = StringBuilderCache.release(sb);
                                if (GeckoUtils.checkIsExists("ml_video_online_resource") && new File(strRelease).exists() && strRelease != null && (uriFromFile = Uri.fromFile(new File(strRelease))) != null) {
                                    uri = uriFromFile;
                                }
                                aLambdaS83S0400000_2.invoke(uri);
                            }
                        }
                    }
                }
            }
        });
        return detailFeedComponentGroup;
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.component.DetailFeedComponentExtension
    public FeedComponentGroup createFeedComponent() {
        FeedComponentGroup feedComponentGroup = new FeedComponentGroup(getFeedContext());
        feedComponentGroup.LJJZ(new WatchLaterFeedComponent(getFeedContext(), getDetailFeedContext()));
        return feedComponentGroup;
    }
}
