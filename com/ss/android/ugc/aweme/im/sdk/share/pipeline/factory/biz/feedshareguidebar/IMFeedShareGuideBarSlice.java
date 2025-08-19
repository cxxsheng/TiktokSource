package com.ss.android.ugc.aweme.im.sdk.share.pipeline.factory.biz.feedshareguidebar;

import X.C1847130y3g;
import X.C579520MhP;
import X.InterfaceC2397151Ily;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.sdk.abtest.IMFeedShareGuideBarExperiment;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.share.pipeline.factory.interfaces.AfterSendSliceFactory;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.model.IMConversation;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import io.reactivex.Observable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class IMFeedShareGuideBarSlice implements AfterSendSliceFactory<BaseContent> {
    public static volatile IMFeedShareGuideBarSlice LIZ;

    public static IMFeedShareGuideBarSlice LJ() {
        if (LIZ == null) {
            synchronized (IMFeedShareGuideBarSlice.class) {
                if (LIZ == null) {
                    LIZ = new IMFeedShareGuideBarSlice();
                }
            }
        }
        return LIZ;
    }

    @Override // X.InterfaceC1853810yES
    public final InterfaceC2397151Ily<C579520MhP<BaseContent>, C579520MhP<BaseContent>> LIZLLL() {
        return new InterfaceC2397151Ily<C579520MhP<BaseContent>, C579520MhP<BaseContent>>() { // from class: X.0y37
            @Override // X.InterfaceC2397151Ily
            public final Observable<C579520MhP<BaseContent>> LIZ(C579520MhP<BaseContent> input, C1847130y3g shareContext) {
                Intrinsics.checkNotNullParameter(input, "input");
                Intrinsics.checkNotNullParameter(shareContext, "shareContext");
                List<IMContact> list = shareContext.LJ;
                if (list.size() > 0) {
                    IMContact iMContact = list.get(0);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("[share_pipeline] saveLastShareTarget, imContact=");
                    sb.append(iMContact);
                    IMLog.LIZ(StringBuilderCache.release(sb));
                    if (IMFeedShareGuideBarExperiment.LIZ()) {
                        if (iMContact instanceof IMUser) {
                            C1845010y0G.LJI(new C1082790eAs(1, iMContact.getSecUid(), null, "", 0));
                        } else if (iMContact instanceof IMConversation) {
                            C1845010y0G.LJI(new C1082790eAs(2, null, ((IMConversation) iMContact).getConversationId(), "", 0));
                        }
                    }
                }
                Observable<C579520MhP<BaseContent>> observableJust = Observable.just(input);
                Intrinsics.checkNotNullExpressionValue(observableJust, "just(...)");
                return observableJust;
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.share.pipeline.factory.interfaces.AfterSendSliceFactory
    public final boolean LIZ(C579520MhP<BaseContent> input, C1847130y3g shareContext) {
        Intrinsics.checkNotNullParameter(input, "input");
        Intrinsics.checkNotNullParameter(shareContext, "shareContext");
        return IMFeedShareGuideBarExperiment.LIZ();
    }
}
