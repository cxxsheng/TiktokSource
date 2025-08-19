package com.ss.android.ugc.aweme.specact.pendant;

import android.view.View;
import android.widget.FrameLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.global.config.settings.pojo.UgAwemeActivitySetting;
import com.ss.android.ugc.aweme.specact.pendant.manager.UniversalPendantManager;
import org.json.JSONObject;

/* loaded from: classes19.dex */
public interface IGlobalAcViewModel {
    boolean LIZ();

    void LIZIZ(JSONObject jSONObject);

    void LIZJ(FragmentActivity fragmentActivity);

    void LIZLLL(LifecycleOwner lifecycleOwner, FragmentActivity fragmentActivity, FrameLayout frameLayout);

    void LJ(int i, Aweme aweme);

    void LJFF(int i, Aweme aweme);

    void LJI(int i);

    void LJII();

    void LJIIIIZZ(int i, Aweme aweme);

    UniversalPendantManager LJIIIZ(View view, FragmentActivity fragmentActivity, UgAwemeActivitySetting ugAwemeActivitySetting);

    void LJIIJ(PendantConditionChangeCaller pendantConditionChangeCaller);

    void LJIILL();

    String getActivityId();
}
