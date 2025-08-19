package com.ss.android.ugc.aweme.feed.trackextension;

import X.C03AH;
import X.C03B7;
import X.C928210a9Y;
import com.bytedance.ies.ugc.aweme.track.extend.IExtendTrackExtension;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.play.EventTrackingUtils;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import com.ss.ugc.aweme.DcmInfo;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class SearchDcmTrackExtension implements IExtendTrackExtension {
    public static volatile SearchDcmTrackExtension LIZIZ;
    public final Set<String> LIZ = SetsKt__SetsKt.setOf((Object[]) new String[]{"enter_personal_detail", "follow", "like", "like_cancel", "favourite_video", "cancel_favourite_video", "click_comment_button", "click_more_button", "livesdk_live_show"});

    public static SearchDcmTrackExtension LIZJ() {
        if (LIZIZ == null) {
            synchronized (SearchDcmTrackExtension.class) {
                if (LIZIZ == null) {
                    LIZIZ = new SearchDcmTrackExtension();
                }
            }
        }
        return LIZIZ;
    }

    @Override // com.bytedance.ies.ugc.aweme.track.extend.IExtendTrackExtension
    public final boolean LIZIZ(String eventName) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        return this.LIZ.contains(eventName);
    }

    @Override // com.bytedance.ies.ugc.aweme.track.extend.IExtendTrackExtension
    public final void LIZ(String eventName, C03B7 params, C03AH contextGetter) {
        IFeedViewHolder iFeedViewHolder;
        Aweme aweme;
        String dcm;
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(contextGetter, "contextGetter");
        C928210a9Y c928210a9Y = (C928210a9Y) contextGetter.get(C928210a9Y.class);
        if (c928210a9Y != null && (iFeedViewHolder = c928210a9Y.LIZ) != null && (aweme = iFeedViewHolder.getAweme()) != null) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("eventName: ");
            sb.append(eventName);
            sb.append(" merge dcm: ");
            DcmInfo dcmInfo = aweme.getDcmInfo();
            DcmInfo dcmInfo2 = null;
            if (dcmInfo != null) {
                dcm = dcmInfo.getDcm();
            } else {
                dcm = null;
            }
            sb.append(dcm);
            StringBuilderCache.release(sb);
            DcmInfo dcmInfo3 = aweme.getDcmInfo();
            if (dcmInfo3 != null) {
                Map<String, Object> dcmExtra = dcmInfo3.getDcmExtra();
                if (dcmExtra != null) {
                    FormatExtensionKtKt.LIZ(dcmExtra);
                }
                dcmInfo2 = dcmInfo3;
            }
            EventTrackingUtils.mergeSearchParamsFromDcm(linkedHashMap, dcmInfo2, Boolean.FALSE);
            FormatExtensionKtKt.LIZIZ(linkedHashMap);
            C03B7.LJ(params, linkedHashMap);
        }
    }
}
