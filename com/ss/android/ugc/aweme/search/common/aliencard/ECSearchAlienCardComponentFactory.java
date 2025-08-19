package com.ss.android.ugc.aweme.search.common.aliencard;

import X.C178900fg;
import X.InterfaceC1659530tB6;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.IBaseListFragmentComponentFactory;
import com.ss.android.ugc.aweme.feed.plato.core.ComponentCreateType;
import com.ss.android.ugc.aweme.feed.plato.core.IFeedComponent;
import com.ss.android.ugc.aweme.im.service.utils.IMExtensionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes12.dex */
public final class ECSearchAlienCardComponentFactory implements IBaseListFragmentComponentFactory {
    public static ECSearchAlienCardComponentFactory LJJIIJ() {
        return new ECSearchAlienCardComponentFactory();
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.extension.IFeedExt
    public final String getId() {
        return "com.ss.android.ugc.aweme.search.common.aliencard.ECSearchAlienCardComponentFactory";
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.IBaseListFragmentComponentFactory
    public final ComponentCreateType createType() {
        return IBaseListFragmentComponentFactory.DefaultImpls.createType(this);
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.IBaseListFragmentComponentFactory
    public final IFeedComponent LIZIZ(InterfaceC1659530tB6 context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new ECSearchAlienCardComponent(context);
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.IBaseListFragmentComponentFactory
    public final boolean LIZ(FeedParam feedParam) {
        Intrinsics.checkNotNullParameter(feedParam, "feedParam");
        boolean z = C178900fg.LIZ;
        if (!C178900fg.LIZ || !Intrinsics.areEqual(feedParam.getEventType(), "general_search")) {
            return false;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            if (IMExtensionsKt.isNonNullOrEmpty(feedParam.getSearchParams())) {
                jSONObject = new JSONObject(feedParam.getSearchParams());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.com.ali9.ecs78", "ismeecon18", "java/lang/Exception", ProfileManager.VERSION);
        }
        String searchId = feedParam.getSearchId();
        String strOptString = jSONObject.optString("search_id");
        if (!IMExtensionsKt.isNonNullOrEmpty(searchId) && !IMExtensionsKt.isNonNullOrEmpty(strOptString)) {
            return false;
        }
        return true;
    }
}
