package com.ss.android.ugc.aweme.detail.utils;

import X.C1BGC;
import android.content.Context;
import android.view.View;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.DetailFeedService;
import com.ss.android.ugc.aweme.DetailFeedServiceImpl;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.detail.arch.DetailFeedRouter;
import com.ss.android.ugc.aweme.detail.extensions.data.AwemeIdDataExtension;
import com.ss.android.ugc.aweme.detail.model.BatchDetailList;
import com.ss.android.ugc.aweme.detail.param.DetailFeedParam;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes54.dex */
public final class EnterDetailForDoubaoHelper {
    public static final EnterDetailForDoubaoHelper INSTANCE = new EnterDetailForDoubaoHelper();

    public final List<Aweme> loadAweme(String ids) {
        BatchDetailList batchDetailListQueryBatchAweme;
        List<Aweme> items;
        Intrinsics.checkNotNullParameter(ids, "ids");
        try {
            if (!StringsKt__StringsKt.contains$default((CharSequence) ids, '[', false, 2, (Object) null)) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append('[');
                sb.append(ids);
                sb.append(']');
                ids = StringBuilderCache.release(sb);
            }
            DetailFeedService detailFeedServiceLIZ = DetailFeedServiceImpl.LIZ();
            if (detailFeedServiceLIZ != null && (batchDetailListQueryBatchAweme = detailFeedServiceLIZ.queryBatchAweme(ids, "", "", "")) != null && (items = batchDetailListQueryBatchAweme.getItems()) != null) {
                return items;
            }
            return CollectionsKt__CollectionsKt.emptyList();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.de.ut.ent89", "loaw", "java/lang/Throwable", ProfileManager.VERSION);
            return CollectionsKt__CollectionsKt.emptyList();
        }
    }

    public final void enterDetail(Context context, String aid, String ids, String enterFrom, View view, UrlModel urlModel, Float f, Float f2) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(aid, "aid");
        Intrinsics.checkNotNullParameter(ids, "ids");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        DetailFeedParam detailFeedParam = new DetailFeedParam();
        detailFeedParam.setAid(aid);
        detailFeedParam.setIds(ids);
        detailFeedParam.setEnterFrom(enterFrom);
        DetailFeedRouter detailFeedRouterBuildRoute = DetailFeedRouter.Companion.buildRoute(context);
        detailFeedRouterBuildRoute.feedParam(detailFeedParam);
        detailFeedRouterBuildRoute.dataExtension(AwemeIdDataExtension.class, null);
        if (view != null && urlModel != null && f != null && f2 != null) {
            detailFeedRouterBuildRoute.animConfig(new C1BGC(view, urlModel, f.floatValue(), f2.floatValue(), aid));
        }
        detailFeedRouterBuildRoute.open();
    }
}
