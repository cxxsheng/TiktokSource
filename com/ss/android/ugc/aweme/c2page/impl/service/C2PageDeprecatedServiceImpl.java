package com.ss.android.ugc.aweme.c2page.impl.service;

import X.C098S;
import X.C1231890i3M;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.c2page.api.IC2PageDeprecatedService;
import com.ss.android.ugc.aweme.c2page.common.model.FeedDislikeParam;
import com.ss.android.ugc.aweme.c2page.impl.helper.RouterUtils;
import com.ss.android.ugc.aweme.c2page.impl.viewmodel.DislikeVM;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class C2PageDeprecatedServiceImpl implements IC2PageDeprecatedService {
    public static volatile C2PageDeprecatedServiceImpl LIZ;

    public static C2PageDeprecatedServiceImpl LIZIZ() {
        if (LIZ == null) {
            synchronized (C2PageDeprecatedServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new C2PageDeprecatedServiceImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.c2page.api.IC2PageDeprecatedService
    public final boolean LIZ(Fragment fragment, String str) {
        Boolean boolValueOf;
        HashMap<String, FeedDislikeParam> map;
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        if (!fragment.isAdded() || str == null || str.length() == 0) {
            return false;
        }
        DislikeVM dislikeVM = (DislikeVM) C1231890i3M.LIZIZ(DislikeVM.class, fragment);
        if (dislikeVM != null && (map = dislikeVM.c) != null) {
            boolValueOf = Boolean.valueOf(map.containsKey(str));
        } else {
            boolValueOf = null;
        }
        return C098S.LIZIZ(boolValueOf);
    }

    @Override // com.ss.android.ugc.aweme.c2page.api.IC2PageDeprecatedService
    public final void c2EnterVideoDetail(FragmentActivity activity, Aweme aweme, View view, Long l) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        RouterUtils.LIZLLL(activity, aweme, view, l);
    }
}
