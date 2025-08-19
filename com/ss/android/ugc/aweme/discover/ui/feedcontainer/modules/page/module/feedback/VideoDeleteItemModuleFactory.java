package com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.feedback;

import android.view.View;
import androidx.fragment.app.Fragment;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.commercialize.utils.AdEventUtil;
import com.ss.android.ugc.aweme.discover.mixfeed.DynamicPatch;
import com.ss.android.ugc.aweme.discover.mixfeed.SearchMixFeed;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.flowfeed.utils.a0;
import com.ss.android.ugc.aweme.newfollow.model.BaseFlowFeed;
import com.ss.android.ugc.aweme.search.dynamic.base.model.DynamicCardData;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.android.cachalot.core.model.BusinessDataItem;
import com.ss.ugc.android.cachalot.core.model.FeedStructModel;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes12.dex */
public final class VideoDeleteItemModuleFactory implements IModule.IFactory {
    public static volatile VideoDeleteItemModuleFactory LIZ;

    public static VideoDeleteItemModuleFactory LIZ() {
        if (LIZ == null) {
            synchronized (VideoDeleteItemModuleFactory.class) {
                if (LIZ == null) {
                    LIZ = new VideoDeleteItemModuleFactory();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule.IFactory
    public final String getId() {
        return UGCMonitor.TYPE_VIDEO;
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule.IFactory
    public final String getType() {
        return "VideoDeleteItemModule";
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule.IFactory
    public final IModule create(Object obj) {
        return new BaseDeleteItemModule() { // from class: X.0YOz
            public final String g = "VideoTabDeleteItem";

            @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.feedback.BaseDeleteItemModule
            public final String K0() {
                return this.g;
            }

            @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.feedback.BaseDeleteItemModule
            public final void I0() {
                Fragment fragment;
                View view;
                C0ZHL c0zhlB0 = B0();
                if (c0zhlB0 != null && (fragment = c0zhlB0.LIZIZ) != null && (view = fragment.getView()) != null) {
                    TimonTransmit.android_view_View_postDelayed(view, new Runnable() { // from class: X.0YP0
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            C874120YAt c874120YAt;
                            Object obj2;
                            Object next;
                            a0 scrollStateManager;
                            C0ZHL c0zhlB02 = B0();
                            if (c0zhlB02 != null && (c874120YAt = c0zhlB02.LIZLLL) != null) {
                                Iterator<T> it = c874120YAt.LIZIZ().iterator();
                                while (true) {
                                    obj2 = null;
                                    if (it.hasNext()) {
                                        next = it.next();
                                        if (next instanceof InterfaceC887430Yks) {
                                            break;
                                        }
                                    } else {
                                        next = null;
                                        break;
                                    }
                                }
                                if (next instanceof InterfaceC887430Yks) {
                                    obj2 = next;
                                }
                                InterfaceC887430Yks interfaceC887430Yks = (InterfaceC887430Yks) obj2;
                                if (interfaceC887430Yks != null && (scrollStateManager = interfaceC887430Yks.getScrollStateManager()) != null) {
                                    scrollStateManager.LJFF();
                                }
                            }
                        }
                    }, 600L);
                }
            }

            @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.feedback.BaseDeleteItemModule
            public final String J0(FeedStructModel feedString) {
                String aid;
                Object data;
                BaseFlowFeed baseFlowFeed;
                Aweme aweme;
                Object data2;
                DynamicPatch dynamicPatch;
                List<Aweme> awemeList;
                JsonObject log;
                JsonElement jsonElement;
                Intrinsics.checkNotNullParameter(feedString, "feedString");
                BusinessDataItem businessDataItem = feedString.getBusinessDataItem();
                String creativeIdStr = null;
                if (businessDataItem != null && (log = businessDataItem.getLog()) != null && (jsonElement = log.get("search_result_id")) != null) {
                    aid = jsonElement.getAsString();
                } else {
                    aid = null;
                }
                if (aid == null || aid.length() == 0) {
                    BusinessDataItem businessDataItem2 = feedString.getBusinessDataItem();
                    if (businessDataItem2 != null) {
                        data = businessDataItem2.getData();
                    } else {
                        data = null;
                    }
                    if ((data instanceof SearchMixFeed) && (baseFlowFeed = (BaseFlowFeed) data) != null && (aweme = baseFlowFeed.getAweme()) != null) {
                        aid = aweme.getAid();
                    } else {
                        aid = null;
                    }
                }
                BusinessDataItem businessDataItem3 = feedString.getBusinessDataItem();
                if (businessDataItem3 != null) {
                    data2 = businessDataItem3.getData();
                } else {
                    data2 = null;
                }
                if ((data2 instanceof DynamicCardData) && (dynamicPatch = (DynamicPatch) data2) != null && ((awemeList = dynamicPatch.getAwemeList()) == null || awemeList.isEmpty() || dynamicPatch.getAwemeList().size() <= 1)) {
                    AdEventUtil.INSTANCE.getClass();
                    AwemeRawAd awemeRawAdLIZIZ = AdEventUtil.LIZIZ(dynamicPatch);
                    if (awemeRawAdLIZIZ != null) {
                        creativeIdStr = awemeRawAdLIZIZ.getCreativeIdStr();
                    }
                    if (StringExtKt.isNotNullOrEmpty(creativeIdStr)) {
                        return creativeIdStr;
                    }
                }
                return aid;
            }
        };
    }
}
