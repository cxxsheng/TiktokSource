package com.ss.android.ugc.aweme.commerce.service.videodetail;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.video.IPlayerManager;
import java.util.List;
import java.util.Map;

/* loaded from: classes7.dex */
public interface IECVideoDetailService {
    void LIZ(Context context, String str, List<? extends Aweme> list, String str2, String str3, Bundle bundle, View view, Boolean bool, IPlayerManager iPlayerManager, boolean z, Map<String, Object> map);

    void LIZIZ(Context context, String str, Map<String, Object> map);

    public static final class DefaultImpls {
        public static /* synthetic */ void enterDetailWithSchema$default(IECVideoDetailService iECVideoDetailService, Context context, String str, List list, String str2, String str3, Bundle bundle, View view, Boolean bool, IPlayerManager iPlayerManager, boolean z, Map map, int i, Object obj) {
            boolean z2 = z;
            IPlayerManager iPlayerManager2 = iPlayerManager;
            View view2 = view;
            Bundle bundle2 = bundle;
            Boolean bool2 = bool;
            List list2 = list;
            if (obj == null) {
                Map map2 = null;
                if ((i & 4) != 0) {
                    list2 = null;
                }
                if ((i & 32) != 0) {
                    bundle2 = null;
                }
                if ((i & 64) != 0) {
                    view2 = null;
                }
                if ((i & 128) != 0) {
                    bool2 = null;
                }
                if ((i & 256) != 0) {
                    iPlayerManager2 = null;
                }
                if ((i & 512) != 0) {
                    z2 = false;
                }
                if ((i & 1024) == 0) {
                    map2 = map;
                }
                iECVideoDetailService.LIZ(context, str, list2, str2, str3, bundle2, view2, bool2, iPlayerManager2, z2, map2);
                return;
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: enterDetailWithSchema");
        }
    }
}
