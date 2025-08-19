package com.ss.android.ugc.aweme.feed.bottombtn.framework.utils;

import X.C032S;
import X.C03B7;
import X.C1025120cfr;
import X.C18EI;
import X.C2131008Gj;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.bottombtn.framework.model.FeedBottomBtnManagerStateVM;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.ugc.aweme.CommonBtnBasicInfoStruct;
import com.ss.ugc.aweme.CommonBtnInfoStruct;
import com.ss.ugc.aweme.CommonBtnStruct;
import com.xiaomi.mipush.sdk.Constants;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes36.dex */
public final class FeedBottomBtnTrackExt extends C032S {
    public static volatile FeedBottomBtnTrackExt LIZ;

    public static FeedBottomBtnTrackExt LJ() {
        if (LIZ == null) {
            synchronized (FeedBottomBtnTrackExt.class) {
                if (LIZ == null) {
                    LIZ = new FeedBottomBtnTrackExt();
                }
            }
        }
        return LIZ;
    }

    @Override // com.bytedance.ies.ugc.aweme.track.extend.IExtendTrackExtension
    public final boolean LIZIZ(String eventName) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        return Intrinsics.areEqual(eventName, "video_play");
    }

    @Override // X.C032S
    public final void LIZLLL(String eventName, C03B7 params, Aweme aweme, String str, IFeedViewHolder feedViewHolder) {
        C18EI c18ei;
        List<CommonBtnInfoStruct> list;
        String str2;
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(feedViewHolder, "feedViewHolder");
        C1025120cfr c1025120cfr = feedViewHolder.getVideoItemParams().feedItemFragment;
        C2131008Gj c2131008Gj = FeedBottomBtnManagerStateVM.d;
        Intrinsics.checkNotNull(c1025120cfr);
        c2131008Gj.getClass();
        FeedBottomBtnManagerStateVM feedBottomBtnManagerStateVMLIZ = C2131008Gj.LIZ(c1025120cfr);
        String str3 = null;
        if (feedBottomBtnManagerStateVMLIZ != null) {
            c18ei = feedBottomBtnManagerStateVMLIZ.b;
        } else {
            c18ei = null;
        }
        StringBuilder sb = new StringBuilder();
        CommonBtnStruct commonBtnStruct = aweme.commonButton;
        if (commonBtnStruct != null && (list = commonBtnStruct.buttonList) != null) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                CommonBtnBasicInfoStruct commonBtnBasicInfoStruct = ((CommonBtnInfoStruct) it.next()).basicInfo;
                if (commonBtnBasicInfoStruct != null && (str2 = commonBtnBasicInfoStruct.btnName) != null) {
                    sb.append(str2);
                    sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                }
            }
        }
        if (sb.length() > 0) {
            sb.deleteCharAt(sb.length() - 1);
        }
        params.LIZJ(sb.toString(), "btn_distribute_list", false, "default");
        if (c18ei != null) {
            str3 = c18ei.LIZIZ;
        }
        params.LIZJ(str3, "btn_must_show", false, "default");
    }
}
