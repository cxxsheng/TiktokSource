package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.storyvideo;

import X.C0MXR;
import X.C1704980uMP;
import X.C580980Mjl;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellLogic;
import com.ss.android.ugc.aweme.im.compatible.CommonExtKt;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.StoryVideoContent;
import kotlin.jvm.internal.AFLambdaS367S0000000_13;
import kotlin.jvm.internal.ALambdaS23S0010000_13;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class LivePhotoLabelCellLogic extends AbsCellLogic<LivePhotoLabelState, LivePhotoLabelCellUI> {
    public final StoryVideoContent content;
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
        boolean z;
        if (this.content == null) {
            setState(AFLambdaS367S0000000_13.get$arr$(107));
        }
        boolean z2 = true;
        boolean z3 = !C580980Mjl.LIZ(getCurrentMessage(), this.content);
        if (!CommonExtKt.LJJJLL(getSplitData().LIZ) && !z3) {
            z = false;
        } else {
            z = true;
        }
        StoryVideoContent storyVideoContent = this.content;
        if (storyVideoContent == null || !CommonExtKt.LJJJJJ(storyVideoContent) || z) {
            z2 = false;
        }
        setState(new ALambdaS23S0010000_13(z2, 18));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public LivePhotoLabelCellLogic(C1704980uMP<? extends C0MXR<? extends BaseContent>> param) {
        StoryVideoContent storyVideoContent;
        super(param.LIZ, param.LIZJ);
        Intrinsics.checkNotNullParameter(param, "param");
        this.param = param;
        T t2 = getSplitData().LIZIZ;
        if (t2 instanceof StoryVideoContent) {
            storyVideoContent = (StoryVideoContent) t2;
        } else {
            storyVideoContent = null;
        }
        this.content = storyVideoContent;
    }
}
