package com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.feedback;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.commercialize.utils.AdEventUtil;
import com.ss.android.ugc.aweme.discover.mixfeed.DynamicPatch;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.search.dynamic.base.model.DynamicCardData;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.ugc.android.cachalot.core.model.BusinessDataItem;
import com.ss.ugc.android.cachalot.core.model.FeedStructModel;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class ExperienceDeleteItemModuleFactory implements IModule.IFactory {
    public static volatile ExperienceDeleteItemModuleFactory LIZ;

    public static ExperienceDeleteItemModuleFactory LIZ() {
        if (LIZ == null) {
            synchronized (ExperienceDeleteItemModuleFactory.class) {
                if (LIZ == null) {
                    LIZ = new ExperienceDeleteItemModuleFactory();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule.IFactory
    public final String getId() {
        return "experience";
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule.IFactory
    public final String getType() {
        return "ExperienceDeleteItemModule";
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule.IFactory
    public final IModule create(Object obj) {
        return new BaseDeleteItemModule() { // from class: X.0YOy
            public final String g = "ExperienceDeleteItem";

            @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.feedback.BaseDeleteItemModule
            public final String K0() {
                return this.g;
            }

            @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.feedback.BaseDeleteItemModule
            public final String J0(FeedStructModel feedString) {
                String aid;
                Object data;
                C869740XxR c869740XxR;
                Aweme awemeLIZ;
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
                    if ((data instanceof C0Y0L) && (c869740XxR = (C869740XxR) data) != null && (awemeLIZ = c869740XxR.LIZ()) != null) {
                        aid = awemeLIZ.getAid();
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
