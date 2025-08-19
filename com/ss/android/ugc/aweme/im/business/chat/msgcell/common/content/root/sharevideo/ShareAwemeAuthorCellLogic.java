package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.sharevideo;

import X.C0MXR;
import X.C1704980uMP;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellLogic;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ShareAwemeContent;
import kotlin.jvm.internal.ALambdaS918S0100000_34;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class ShareAwemeAuthorCellLogic extends AbsCellLogic<AuthorInfoState, AuthorInfoUI> {
    public final ShareAwemeContent contentData;
    public final C1704980uMP<C0MXR<? extends BaseContent>> param;
    public final C0MXR<? extends BaseContent> splitData;

    public final C1704980uMP<C0MXR<? extends BaseContent>> getParam() {
        return this.param;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellLogic
    public C0MXR<? extends BaseContent> getSplitData() {
        return this.splitData;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellLogic, X.InterfaceC1710700uVd
    public void asyncUpdateState() {
        setState(new ALambdaS918S0100000_34(this, 608));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ShareAwemeAuthorCellLogic(C1704980uMP<? extends C0MXR<? extends BaseContent>> param) {
        ShareAwemeContent shareAwemeContent;
        super(param.LIZ, param.LIZJ);
        Intrinsics.checkNotNullParameter(param, "param");
        this.param = param;
        this.splitData = param.LIZIZ;
        T t2 = getSplitData().LIZIZ;
        if (t2 instanceof ShareAwemeContent) {
            shareAwemeContent = (ShareAwemeContent) t2;
        } else {
            shareAwemeContent = null;
        }
        this.contentData = shareAwemeContent;
    }
}
