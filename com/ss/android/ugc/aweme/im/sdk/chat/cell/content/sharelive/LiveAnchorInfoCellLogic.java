package com.ss.android.ugc.aweme.im.sdk.chat.cell.content.sharelive;

import X.C0MXR;
import X.C1704980uMP;
import X.C1746200vQt;
import X.C577040MdP;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellLogic;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ShareLiveContent;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.ALambdaS50S0010000_48;
import kotlin.jvm.internal.ALambdaS520S0200000_48;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes44.dex */
public final class LiveAnchorInfoCellLogic extends AbsCellLogic<LiveAnchorInfoState, LiveAnchorInfoUI> {
    public final ShareLiveContent content;
    public final C1704980uMP<C0MXR<? extends BaseContent>> param;

    public final C1704980uMP<C0MXR<? extends BaseContent>> getParam() {
        return this.param;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellLogic
    public C0MXR<? extends BaseContent> getSplitData() {
        return this.param.LIZIZ;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellLogic, X.InterfaceC1710700uVd
    public void asyncUpdateState() {
        C577040MdP c577040MdP;
        List<C1746200vQt> listLJIIJJI;
        C0MXR<? extends BaseContent> splitData = getSplitData();
        C1746200vQt c1746200vQt = null;
        if ((splitData instanceof C577040MdP) && (c577040MdP = (C577040MdP) splitData) != null && (listLJIIJJI = c577040MdP.LJIIJJI()) != null) {
            Iterator<T> it = listLJIIJJI.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                if (Intrinsics.areEqual(((C1746200vQt) next).LJII, "tag_avatar")) {
                    c1746200vQt = next;
                    break;
                }
            }
            c1746200vQt = c1746200vQt;
        }
        setState(new ALambdaS520S0200000_48(this, c1746200vQt, 50));
    }

    public final void setAnchorInfoCanShow(boolean z) {
        setState(new ALambdaS50S0010000_48(z, 0));
    }

    public final void setShowLivePendantInfo(boolean z) {
        setState(new ALambdaS50S0010000_48(z, 1));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public LiveAnchorInfoCellLogic(C1704980uMP<? extends C0MXR<? extends BaseContent>> param) {
        super(param.LIZ, param.LIZJ);
        Intrinsics.checkNotNullParameter(param, "param");
        this.param = param;
        T t2 = getSplitData().LIZIZ;
        Intrinsics.checkNotNull(t2, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.sdk.chat.model.ShareLiveContent");
        this.content = (ShareLiveContent) t2;
    }
}
