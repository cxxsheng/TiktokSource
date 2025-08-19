package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.sharevideo;

import X.C0MXR;
import X.C1704980uMP;
import X.C568660MBx;
import com.bytedance.memoryx.StringBuilderCache;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellLogic;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ShareAwemeContent;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import java.util.Arrays;
import kotlin.jvm.internal.ALambdaS159S1100000_34;
import kotlin.jvm.internal.ALambdaS918S0100000_34;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class CoverTopTipsCellLogic extends AbsCellLogic<CoverTopTipsState, CoverTopTipsCellUI> {
    public final ShareAwemeContent content;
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
        if (this.content == null) {
            setState(new ALambdaS918S0100000_34(this, 600));
            return;
        }
        if (PlatformAbility.LIZIZ.getShare().isMarkTimeShareReceiverEnable() && this.content.getShareWithTime() > 0) {
            IMModuleTag iMModuleTag = IMModuleTag.MARK_TIME_SHARE;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("share_video_mark_time: share video message show mark share time tips, messageId: ");
            sb.append(getCurrentMessage().getMsgId());
            sb.append(", contentName=");
            sb.append(this.content.getContentName());
            sb.append('}');
            IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
            String string = getContext().getString(R.string.__res_0x7f1149f4);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            String str = String.format(string, Arrays.copyOf(new Object[]{C568660MBx.LIZIZ(this.content.getShareWithTime())}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            setState(new ALambdaS159S1100000_34(this, str, 4));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public CoverTopTipsCellLogic(C1704980uMP<? extends C0MXR<? extends BaseContent>> param) {
        ShareAwemeContent shareAwemeContent;
        super(param.LIZ, param.LIZJ);
        Intrinsics.checkNotNullParameter(param, "param");
        this.param = param;
        T t2 = getSplitData().LIZIZ;
        if (t2 instanceof ShareAwemeContent) {
            shareAwemeContent = (ShareAwemeContent) t2;
        } else {
            shareAwemeContent = null;
        }
        this.content = shareAwemeContent;
    }
}
