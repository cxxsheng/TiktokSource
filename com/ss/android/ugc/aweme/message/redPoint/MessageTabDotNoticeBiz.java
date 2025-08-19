package com.ss.android.ugc.aweme.message.redPoint;

import X.C03OC;
import X.InterfaceC769202sh;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.IMInternalProxy;
import com.ss.android.ugc.aweme.notice.api.count.biz.IMessageTabDotBizFactory;
import com.ss.android.ugc.aweme.notification.rips.GeneralNoticeSessionInteract;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class MessageTabDotNoticeBiz implements IMessageTabDotBizFactory {
    public static volatile MessageTabDotNoticeBiz LIZIZ;

    public static MessageTabDotNoticeBiz LIZ() {
        if (LIZIZ == null) {
            synchronized (MessageTabDotNoticeBiz.class) {
                if (LIZIZ == null) {
                    LIZIZ = new MessageTabDotNoticeBiz();
                }
            }
        }
        return LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.notice.api.count.biz.IMessageTabDotBizFactory
    public final InterfaceC769202sh provide() {
        return new C03OC() { // from class: X.0ya5
            @Override // X.InterfaceC769202sh
            public final void LIZ(List<Integer> groupList) {
                Intrinsics.checkNotNullParameter(groupList, "groupList");
                Iterator<T> it = groupList.iterator();
                while (it.hasNext()) {
                    int iIntValue = ((Number) it.next()).intValue();
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("general_notice_");
                    sb.append(iIntValue);
                    AbstractC1861480yQp abstractC1861480yQpLJ = IMInternalProxy.get().getNoticeService().LJ(StringBuilderCache.release(sb));
                    if (abstractC1861480yQpLJ != null && (abstractC1861480yQpLJ instanceof GeneralNoticeSessionInteract)) {
                        IMInternalProxy.get().getNoticeService().LJI(abstractC1861480yQpLJ);
                    }
                }
            }
        };
    }
}
