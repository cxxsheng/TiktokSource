package com.ss.android.ugc.aweme.profile.cardentry.component;

import X.C1036120cxb;
import X.C19409410pt;
import X.C19818112Zc;
import X.C864703Ji;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LiveData;
import com.ss.android.ugc.aweme.commercialize.log.AdLogService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.profile.cardentry.Event;
import java.util.Map;
import kotlin.Pair;
import kotlin.jvm.internal.ALambdaS922S0100000_38;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class CardEntryAdMobAbility extends C1036120cxb {
    @Override // X.C1036120cxb
    public final void LIZIZ(C19409410pt context) {
        LiveData<Pair<Event, Map<String, Object>>> liveData;
        Intrinsics.checkNotNullParameter(context, "context");
        super.LIZIZ(context);
        FragmentActivity fragmentActivity = context.LIZIZ;
        if (fragmentActivity != null && (liveData = context.LJIIJ) != null) {
            liveData.observe(fragmentActivity, new C864703Ji(new ALambdaS922S0100000_38(this, 658)));
        }
    }

    public final void LIZLLL(String str, String str2, Map map) {
        Aweme aweme;
        AwemeRawAd awemeRawAdLIZIZ;
        Object obj = map.get("PARAM_AWEME");
        if ((obj instanceof Aweme) && (aweme = (Aweme) obj) != null && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) != null && awemeRawAdLIZIZ.isSoftAdAddClickEvent()) {
            C19818112Zc c19818112ZcOnAdEventWithRefer = AdLogService.LJI().onAdEventWithRefer("homepage_ad", "click", AwemeRawAdExtensions.LIZIZ(aweme), str);
            c19818112ZcOnAdEventWithRefer.LIZJ(str2, "link_type");
            c19818112ZcOnAdEventWithRefer.LIZJ(map.get("PARAM_ENTER_FROM"), "enter_from");
            c19818112ZcOnAdEventWithRefer.LJIIIZ();
        }
    }
}
