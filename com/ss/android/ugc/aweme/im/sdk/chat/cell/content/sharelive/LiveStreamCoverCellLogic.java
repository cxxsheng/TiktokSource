package com.ss.android.ugc.aweme.im.sdk.chat.cell.content.sharelive;

import X.C0MXR;
import X.C1704980uMP;
import X.C1746200vQt;
import X.C577040MdP;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellLogic;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ShareLiveContent;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.ALambdaS257S0300000_34;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class LiveStreamCoverCellLogic extends AbsCellLogic<LiveStreamCoverState, LiveStreamCoverCellViewUI> {
    public final ShareLiveContent currentContent;
    public final C1704980uMP<C0MXR<? extends BaseContent>> param;

    public final C1704980uMP<C0MXR<? extends BaseContent>> getParam() {
        return this.param;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellLogic
    public C0MXR<? extends BaseContent> getSplitData() {
        return this.param.LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellLogic, X.InterfaceC1710700uVd
    public void asyncUpdateState() {
        C1746200vQt c1746200vQt;
        C577040MdP c577040MdP;
        List<C1746200vQt> listLJIIJJI;
        Object next;
        C0MXR<? extends BaseContent> splitData = getSplitData();
        if ((splitData instanceof C577040MdP) && (c577040MdP = (C577040MdP) splitData) != null && (listLJIIJJI = c577040MdP.LJIIJJI()) != null) {
            Iterator<T> it = listLJIIJJI.iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    if (Intrinsics.areEqual(((C1746200vQt) next).LJII, "tag_cover")) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            c1746200vQt = (C1746200vQt) next;
        } else {
            c1746200vQt = null;
        }
        setState(new ALambdaS257S0300000_34(this, c1746200vQt, LiveOuterService.LLLLLLIL().LJZI(null), 26));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public LiveStreamCoverCellLogic(C1704980uMP<? extends C0MXR<? extends BaseContent>> param) {
        super(param.LIZ, param.LIZJ);
        Intrinsics.checkNotNullParameter(param, "param");
        this.param = param;
        T t2 = getSplitData().LIZIZ;
        Intrinsics.checkNotNull(t2, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.sdk.chat.model.ShareLiveContent");
        this.currentContent = (ShareLiveContent) t2;
    }
}
