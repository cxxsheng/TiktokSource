package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.storyvideo;

import X.C0MXR;
import X.C0MZA;
import X.C1704980uMP;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellLogic;
import com.ss.android.ugc.aweme.im.sdk.chat.lightcamera.LightCameraInteractiveHelper;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.StoryVideoContent;
import com.ss.android.ugc.aweme.im.sdk.utils.TimeUtils;
import kotlin.jvm.internal.AFLambdaS367S0000000_13;
import kotlin.jvm.internal.ALambdaS138S1100000_13;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class MessageTipsCellLogic extends AbsCellLogic<MessageTipsState, MessageTipsCellUI> {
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
        long createTimeStampLong;
        String string;
        StoryVideoContent storyVideoContent = this.content;
        if (storyVideoContent != null) {
            createTimeStampLong = storyVideoContent.getCreateTimeStampLong();
        } else {
            createTimeStampLong = -1;
        }
        if (LightCameraInteractiveHelper.LJII(getCurrentMessage())) {
            if (isSelfMessage()) {
                string = getActivity().getString(R.string.__res_0x7f11439b);
            } else {
                string = getActivity().getString(R.string.__res_0x7f11439a);
            }
            Intrinsics.checkNotNull(string);
            setState(new ALambdaS138S1100000_13(this, string, 14));
            return;
        }
        if (C0MZA.LIZ() && createTimeStampLong > 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(getActivity().getString(R.string.__res_0x7f11443b));
            sb.append(getActivity().getString(R.string.__res_0x7f114d31, TimeUtils.getOnlyYear(createTimeStampLong * 1000)));
            setState(new ALambdaS138S1100000_13(this, StringBuilderCache.release(sb), 15));
            return;
        }
        setState(AFLambdaS367S0000000_13.get$arr$(108));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public MessageTipsCellLogic(C1704980uMP<? extends C0MXR<? extends BaseContent>> param) {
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
