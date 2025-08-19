package com.ss.android.ugc.aweme.flowfeed.impl;

import X.AbstractC1665450tKe;
import X.C0G0V;
import X.C0YIY;
import X.C1081320e8V;
import X.C2255381D9h;
import X.InterfaceC876020YIb;
import android.app.Activity;
import android.content.Context;
import android.widget.TextView;
import com.ss.android.ugc.aweme.emoji.utils.EmojiViewHelper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.flowfeed.service.FlowFeedCommonService;
import com.ss.android.ugc.aweme.share.ShareDependService;
import com.ss.android.ugc.aweme.shortvideo.CurPlayVideoRecord;
import com.ss.android.ugc.aweme.sticker.InteractStickerServiceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes44.dex */
public final class FlowFeedCommonServiceImpl implements FlowFeedCommonService {
    public static volatile FlowFeedCommonServiceImpl LIZ;

    public static FlowFeedCommonServiceImpl LIZ() {
        if (LIZ == null) {
            synchronized (FlowFeedCommonServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new FlowFeedCommonServiceImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.flowfeed.service.FlowFeedCommonService
    public final AbstractC1665450tKe newInstanceInteractStickerWidget() {
        return InteractStickerServiceImpl.LJII().LIZLLL();
    }

    @Override // com.ss.android.ugc.aweme.flowfeed.service.FlowFeedCommonService
    public final void setVideoId(String str) {
        CurPlayVideoRecord.INSTANCE.setVideoId(str);
    }

    @Override // com.ss.android.ugc.aweme.flowfeed.service.FlowFeedCommonService
    public final void checkEmoji(TextView textView) {
        Intrinsics.checkNotNullParameter(textView, "textView");
        EmojiViewHelper.checkEmoji(textView);
    }

    @Override // com.ss.android.ugc.aweme.flowfeed.service.FlowFeedCommonService
    public final void setFeedStatus(Context context, Aweme aweme) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        C2255381D9h c2255381D9h = new C2255381D9h(context);
        c2255381D9h.bindModel(new C0G0V());
        c2255381D9h.LJJJJL(2, aweme);
        c2255381D9h.sendRequest(aweme.getAid(), 3);
    }

    @Override // com.ss.android.ugc.aweme.flowfeed.service.FlowFeedCommonService
    public final void showReportDialog(Aweme aweme, Activity activity, String eventType) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        ShareDependService.LIZ.getClass();
        C1081320e8V.LIZ().LJJL(activity, aweme, 0, eventType, "");
    }

    @Override // com.ss.android.ugc.aweme.flowfeed.service.FlowFeedCommonService
    public final void initStarBillBoardRank(TextView textView, int i, int i2, String str, InterfaceC876020YIb interfaceC876020YIb) {
        C0YIY.LIZ(textView, i, i2, str, interfaceC876020YIb, null);
    }
}
