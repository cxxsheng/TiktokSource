package com.ss.android.ugc.aweme.flowfeed.vh;

import com.ss.android.ugc.aweme.discover.mixfeed.DynamicPatch;
import com.ss.android.ugc.aweme.newfollow.model.BaseFlowFeed;
import java.util.Map;
import java.util.Set;

/* loaded from: classes15.dex */
public interface IPatchSupportedViewHolder {
    void LLILL(int i, BaseFlowFeed baseFlowFeed, Map<Object, Set<String>> map);

    void LLLLLLLZIL(BaseFlowFeed baseFlowFeed);

    Boolean hasLynxLoaded();

    void onPatchDataMerged(int i, DynamicPatch dynamicPatch, Map<Object, Set<String>> map);

    void onPositionChanged(int i, DynamicPatch dynamicPatch);

    void onSSRPatchUpdate(Map<String, Object> map);

    void resumePlayAfterPatch();

    /* renamed from: com.ss.android.ugc.aweme.flowfeed.vh.IPatchSupportedViewHolder$-CC, reason: invalid class name */
    public final /* synthetic */ class CC {
        public static void $default$onPatchDataMerged(IPatchSupportedViewHolder iPatchSupportedViewHolder, int i, DynamicPatch dynamicPatch, Map map) {
        }

        public static void $default$onPositionChanged(IPatchSupportedViewHolder iPatchSupportedViewHolder, int i, DynamicPatch dynamicPatch) {
        }

        public static void $default$onSSRPatchUpdate(IPatchSupportedViewHolder iPatchSupportedViewHolder, Map map) {
        }

        public static void $default$resumePlayAfterPatch(IPatchSupportedViewHolder iPatchSupportedViewHolder) {
        }
    }
}
