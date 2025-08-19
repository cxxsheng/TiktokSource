package com.ss.android.ugc.aweme.feed.component;

import X.C791402wH;
import X.InterfaceC1659530tB6;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.comment.settings.LocalLifeBcmPageParams;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.IBaseListFragmentComponentFactory;
import com.ss.android.ugc.aweme.feed.plato.core.ComponentCreateType;
import com.ss.android.ugc.aweme.feed.plato.core.IFeedComponent;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class LocalLifeBcmComponentFactory implements IBaseListFragmentComponentFactory {
    public static LocalLifeBcmComponentFactory LJJIIJ() {
        return new LocalLifeBcmComponentFactory();
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.extension.IFeedExt
    public final String getId() {
        return "com.ss.android.ugc.aweme.feed.component.LocalLifeBcmComponentFactory";
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.IBaseListFragmentComponentFactory
    public final ComponentCreateType createType() {
        return IBaseListFragmentComponentFactory.DefaultImpls.createType(this);
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.IBaseListFragmentComponentFactory
    public final IFeedComponent LIZIZ(InterfaceC1659530tB6 context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new LocalLifeBcmComponent(context);
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.IBaseListFragmentComponentFactory
    public final boolean LIZ(FeedParam feedParam) {
        List<String> listLIZ;
        Intrinsics.checkNotNullParameter(feedParam, "feedParam");
        try {
            String eventType = feedParam.getEventType();
            if (eventType == null) {
                return false;
            }
            List<String> list = LocalLifeBcmPageParams.LIZ;
            C791402wH c791402wH = (C791402wH) LocalLifeBcmPageParams.LIZJ.getValue();
            if (c791402wH == null || (listLIZ = c791402wH.LIZ()) == null) {
                listLIZ = LocalLifeBcmPageParams.LIZ;
            }
            if (!listLIZ.contains(eventType)) {
                return false;
            }
            return true;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.com3.LocalLifeBcmComponentFactory", "ismeecon18", "java/lang/Exception", ProfileManager.VERSION);
            return false;
        }
    }
}
