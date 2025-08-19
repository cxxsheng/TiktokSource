package com.ss.ugc.android.cachalot.core.model;

import X.C886840Yjv;
import X.InterfaceC898080Z4x;
import com.alibaba.android.vlayout.LayoutHelper;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.JsonObject;
import com.ss.ugc.android.cachalot.core.util.CachalotALog;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS494S0200000_21;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public final class FlatFeedModelToListHelperKt {
    public static final LayoutHelper LJIIIZ(FeedStructModel feedStructModel) {
        Intrinsics.checkNotNullParameter(feedStructModel, "<this>");
        return (LayoutHelper) feedStructModel.getLayoutHelper();
    }

    public static final FlatFeedModelToListHelper LJIIIIZZ(FeedModel feedModel) {
        Intrinsics.checkNotNullParameter(feedModel, "<this>");
        InterfaceC898080Z4x flatListHelper = feedModel.getFlatListHelper();
        Intrinsics.checkNotNull(flatListHelper, "null cannot be cast to non-null type com.ss.ugc.android.cachalot.core.model.FlatFeedModelToListHelper");
        return (FlatFeedModelToListHelper) flatListHelper;
    }

    public static final FeedStructModel LIZJ(FeedStructModel feedStructModel) {
        CopyOnWriteArrayList<FeedStructModel> children;
        int iIndexOf;
        Intrinsics.checkNotNullParameter(feedStructModel, "<this>");
        FeedStructModel feedStructModelM1036getParent = feedStructModel.m1036getParent();
        if (feedStructModelM1036getParent == null || (children = feedStructModelM1036getParent.getChildren()) == null || (iIndexOf = children.indexOf(feedStructModel) + 1) >= children.size()) {
            return null;
        }
        return children.get(iIndexOf);
    }

    public static final FeedStructModel LJ(FeedStructModel feedStructModel) {
        Intrinsics.checkNotNullParameter(feedStructModel, "<this>");
        if (feedStructModel.isLeafNode()) {
            return feedStructModel;
        }
        while (true) {
            if (feedStructModel == null) {
                break;
            }
            if (!feedStructModel.isLeafNode()) {
                CopyOnWriteArrayList<FeedStructModel> children = feedStructModel.getChildren();
                if (children != null) {
                    feedStructModel = (FeedStructModel) CollectionsKt___CollectionsKt.firstOrNull((List) children);
                } else {
                    feedStructModel = null;
                }
            } else if (feedStructModel.isLeafNode()) {
                return feedStructModel;
            }
        }
        return null;
    }

    public static final FeedStructModel LJFF(FeedStructModel feedStructModel) {
        Intrinsics.checkNotNullParameter(feedStructModel, "<this>");
        if (feedStructModel.isLeafNodeNew()) {
            return feedStructModel;
        }
        while (true) {
            if (feedStructModel == null) {
                break;
            }
            if (!feedStructModel.isLeafNodeNew()) {
                CopyOnWriteArrayList<FeedStructModel> children = feedStructModel.getChildren();
                if (children != null) {
                    feedStructModel = (FeedStructModel) CollectionsKt___CollectionsKt.firstOrNull((List) children);
                } else {
                    feedStructModel = null;
                }
            } else if (feedStructModel.isLeafNodeNew()) {
                return feedStructModel;
            }
        }
        return null;
    }

    public static final FeedStructModel LJI(FeedStructModel feedStructModel) {
        Intrinsics.checkNotNullParameter(feedStructModel, "<this>");
        if (feedStructModel.isLeafNode()) {
            return feedStructModel;
        }
        while (true) {
            if (feedStructModel == null) {
                break;
            }
            if (!feedStructModel.isLeafNode()) {
                CopyOnWriteArrayList<FeedStructModel> children = feedStructModel.getChildren();
                if (children != null) {
                    feedStructModel = (FeedStructModel) CollectionsKt___CollectionsKt.lastOrNull((List) children);
                } else {
                    feedStructModel = null;
                }
            } else if (feedStructModel.isLeafNode()) {
                return feedStructModel;
            }
        }
        return null;
    }

    public static final FeedStructModel LJII(FeedStructModel feedStructModel) {
        Intrinsics.checkNotNullParameter(feedStructModel, "<this>");
        if (feedStructModel.isLeafNodeNew()) {
            return feedStructModel;
        }
        while (true) {
            if (feedStructModel == null) {
                break;
            }
            if (!feedStructModel.isLeafNodeNew()) {
                CopyOnWriteArrayList<FeedStructModel> children = feedStructModel.getChildren();
                if (children != null) {
                    feedStructModel = (FeedStructModel) CollectionsKt___CollectionsKt.lastOrNull((List) children);
                } else {
                    feedStructModel = null;
                }
            } else if (feedStructModel.isLeafNodeNew()) {
                return feedStructModel;
            }
        }
        return null;
    }

    public static final FeedStructModel LIZLLL(FeedStructModel feedStructModel, Function1<? super FeedStructModel, Boolean> receiver) {
        Intrinsics.checkNotNullParameter(feedStructModel, "<this>");
        Intrinsics.checkNotNullParameter(receiver, "receiver");
        FeedStructModel feedStructModelLIZJ = LIZJ(feedStructModel);
        if (feedStructModelLIZJ != null && receiver.invoke(feedStructModelLIZJ).booleanValue()) {
            return feedStructModelLIZJ;
        }
        return null;
    }

    public static final FeedStructModel LIZIZ(C886840Yjv config, String buildId) {
        String str;
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(buildId, "buildId");
        BusinessDataItem businessDataItem = new BusinessDataItem();
        businessDataItem.setDataId(buildId);
        businessDataItem.setType(Integer.valueOf(config.LIZ));
        businessDataItem.setData(config.LIZIZ);
        businessDataItem.setLog(null);
        RenderInfoItem renderInfoItem = new RenderInfoItem();
        renderInfoItem.LJFF(buildId);
        if (config.LIZJ) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        renderInfoItem.LJI(str);
        JsonObject jsonObject = new JsonObject();
        if (config.LIZJ) {
            jsonObject.addProperty("type", (Number) 999);
            jsonObject.addProperty("height", (Number) 0);
            jsonObject.addProperty("schema", "");
            jsonObject.addProperty("card_type_name", "");
        } else {
            jsonObject.addProperty("type", config.LIZLLL);
        }
        renderInfoItem.LJ(jsonObject);
        renderInfoItem.LJII(null);
        FeedStructModel feedStructModel = new FeedStructModel();
        feedStructModel.setId(buildId);
        feedStructModel.setRenderId(renderInfoItem.LIZIZ());
        feedStructModel.setRenderInfoItem(renderInfoItem);
        feedStructModel.setLayoutType(Integer.valueOf(config.LJ));
        feedStructModel.setDataId(businessDataItem.getDataId());
        feedStructModel.setBusinessDataItem(businessDataItem);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("buildNodeViewModelWithConfig, feedStructModel: ");
        sb.append(System.identityHashCode(feedStructModel));
        CachalotALog.LJ("FlatFeedModelToListHelper", StringBuilderCache.release(sb));
        return feedStructModel;
    }

    public static final void LIZ(FeedStructModel feedStructModel, ArrayList<BusinessDataItem> arrayList, ArrayList<RenderInfoItem> arrayList2) {
        Intrinsics.checkNotNullParameter(feedStructModel, "<this>");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("bindDataAndRenderInfo, this(FeedStructModel): ");
        sb.append(System.identityHashCode(feedStructModel));
        CachalotALog.LJ("FlatFeedModelToListHelper", StringBuilderCache.release(sb));
        feedStructModel.traverse(new ALambdaS494S0200000_21((ArrayList) arrayList, (ArrayList<BusinessDataItem>) arrayList2, (ArrayList<RenderInfoItem>) 73));
    }
}
