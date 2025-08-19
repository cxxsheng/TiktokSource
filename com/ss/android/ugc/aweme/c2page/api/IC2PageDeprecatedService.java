package com.ss.android.ugc.aweme.c2page.api;

import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.Deprecated;

@Deprecated(message = "兼容老业务用")
/* loaded from: classes36.dex */
public interface IC2PageDeprecatedService {
    boolean LIZ(Fragment fragment, String str);

    void c2EnterVideoDetail(FragmentActivity fragmentActivity, Aweme aweme, View view, Long l);
}
