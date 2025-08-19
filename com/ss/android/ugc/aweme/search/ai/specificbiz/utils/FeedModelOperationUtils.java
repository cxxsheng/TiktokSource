package com.ss.android.ugc.aweme.search.ai.specificbiz.utils;

import X.C897600Z3b;
import X.C898510Z6o;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.data.AiCardClientDataHolder;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.data.source.SearchAiDataUtil;
import com.ss.ugc.android.cachalot.core.model.FeedModel;
import com.ss.ugc.android.cachalot.core.model.FeedStructModel;
import com.ss.ugc.android.cachalot.core.model.FlatFeedModelToListHelper;
import com.ss.ugc.android.cachalot.core.model.FlatFeedModelToListHelper$makeNodeEditTransaction$1;
import com.ss.ugc.android.cachalot.core.model.FlatFeedModelToListHelperKt;
import com.ss.ugc.android.cachalot.core.model.NodeEditTransaction;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.jvm.internal.ALambdaS244S0300000_21;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public final class FeedModelOperationUtils {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZ(FlatFeedModelToListHelper flatFeedModelToListHelper, String parentId, FeedStructModel toAddChildren) {
        Intrinsics.checkNotNullParameter(parentId, "parentId");
        Intrinsics.checkNotNullParameter(toAddChildren, "toAddChildren");
        return LIZIZ(flatFeedModelToListHelper, parentId, toAddChildren.getChildren());
    }

    public static boolean LIZIZ(FlatFeedModelToListHelper flatFeedModelToListHelper, String parentId, List list) {
        Intrinsics.checkNotNullParameter(parentId, "parentId");
        if (flatFeedModelToListHelper == null) {
            return false;
        }
        NodeEditTransaction nodeEditTransactionLJ = flatFeedModelToListHelper.LJ(parentId);
        nodeEditTransactionLJ.LIZ();
        FeedStructModel anchor = nodeEditTransactionLJ.getAnchor();
        if (anchor == null) {
            return false;
        }
        if (anchor.getChildren() == null) {
            anchor.setChildren(new CopyOnWriteArrayList<>());
        }
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                nodeEditTransactionLJ.LJ((FeedStructModel) it.next());
            }
        }
        flatFeedModelToListHelper.LJI();
        return nodeEditTransactionLJ.commit();
    }

    public static void LIZJ(List list, AiCardClientDataHolder dataHolder, FeedStructModel feedStructModel, C898510Z6o c898510Z6o, C897600Z3b c897600Z3b, boolean z) {
        FlatFeedModelToListHelper$makeNodeEditTransaction$1 flatFeedModelToListHelper$makeNodeEditTransaction$1LIZ;
        FeedModel feedModel;
        FlatFeedModelToListHelper flatFeedModelToListHelperLJIIIIZZ;
        Intrinsics.checkNotNullParameter(dataHolder, "dataHolder");
        dataHolder.u = true;
        if (feedStructModel != null && (feedModel = feedStructModel.getFeedModel()) != null && (flatFeedModelToListHelperLJIIIIZZ = FlatFeedModelToListHelperKt.LJIIIIZZ(feedModel)) != null) {
            flatFeedModelToListHelper$makeNodeEditTransaction$1LIZ = flatFeedModelToListHelperLJIIIIZZ.LIZ(feedStructModel);
            flatFeedModelToListHelper$makeNodeEditTransaction$1LIZ.LIZIZ = false;
        } else {
            flatFeedModelToListHelper$makeNodeEditTransaction$1LIZ = null;
        }
        FeedStructModel feedStructModel2 = dataHolder.i;
        if (feedStructModel2 != null) {
            feedStructModel2.traverseNew(new ALambdaS244S0300000_21(list, (List<String>) c898510Z6o, (C898510Z6o) flatFeedModelToListHelper$makeNodeEditTransaction$1LIZ, (NodeEditTransaction) 16));
        }
        FeedStructModel feedStructModelLJ = AnswerUtilsKt.LJ(feedStructModel);
        if (flatFeedModelToListHelper$makeNodeEditTransaction$1LIZ != null) {
            if (z) {
                flatFeedModelToListHelper$makeNodeEditTransaction$1LIZ.remove();
            }
            flatFeedModelToListHelper$makeNodeEditTransaction$1LIZ.commit();
        }
        if (feedStructModelLJ != null) {
            SearchAiDataUtil.LIZJ(feedStructModelLJ, c897600Z3b);
        }
    }
}
