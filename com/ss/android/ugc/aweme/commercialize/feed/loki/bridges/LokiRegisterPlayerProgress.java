package com.ss.android.ugc.aweme.commercialize.feed.loki.bridges;

import X.AbstractC1569050qpA;
import X.C1567810qnA;
import X.C1568270qnu;
import X.C1673830tYA;
import X.C501040Je7;
import X.C951690alQ;
import X.InterfaceC1565110qio;
import X.InterfaceC21510018zv;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.ad.base.lifecycle.player.AdFeedPlayerVM;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import java.util.ArrayList;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.ALambdaS968S0100000_31;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes26.dex */
public final class LokiRegisterPlayerProgress extends AbstractC1569050qpA {
    @Override // X.InterfaceC1519340pWz
    public final String getName() {
        return "feed_video_playback_time_add_observer";
    }

    @Override // X.InterfaceC1519340pWz
    public final void LIZIZ(InterfaceC21510018zv component, JSONObject params, InterfaceC1565110qio iReturn) {
        String aid;
        Fragment fragmentLIZLLL;
        ViewModelProvider viewModelProviderLIZ;
        AdFeedPlayerVM adFeedPlayerVM;
        Fragment fragmentLIZLLL2;
        ViewModelProvider viewModelProviderLIZ2;
        C1568270qnu c1568270qnu;
        C1673830tYA<List<C501040Je7>> c1673830tYA;
        String aid2;
        Intrinsics.checkNotNullParameter(component, "component");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(iReturn, "iReturn");
        try {
            JSONArray jSONArrayOptJSONArray = params.optJSONArray("times");
            int iOptInt = params.optInt("count", -1);
            int i = 0;
            boolean zOptBoolean = params.optBoolean("overclock", false);
            if (iOptInt <= 0) {
                if (iOptInt < 0) {
                    iOptInt = UserPublishActiveness.INVALID_VALUE;
                } else {
                    iOptInt = 1;
                }
            }
            if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() > 0) {
                long j = 0;
                if (zOptBoolean) {
                    ArrayList arrayList = new ArrayList();
                    int length = jSONArrayOptJSONArray.length();
                    while (i < length) {
                        long jOptLong = jSONArrayOptJSONArray.optLong(i);
                        if (jOptLong > j) {
                            Aweme awemeLIZJ = LIZJ();
                            if (awemeLIZJ != null) {
                                aid2 = awemeLIZJ.getAid();
                            } else {
                                aid2 = null;
                            }
                            arrayList.add(new C501040Je7(aid2, jOptLong, iOptInt, new ALambdaS968S0100000_31(this, 9), null, 16));
                        }
                        i++;
                        j = 0;
                    }
                    C1567810qnA c1567810qnA = this.LIZ;
                    if (c1567810qnA != null && (fragmentLIZLLL2 = c1567810qnA.LIZLLL()) != null && (viewModelProviderLIZ2 = C951690alQ.LIZ(fragmentLIZLLL2, null, true)) != null && (c1568270qnu = (C1568270qnu) viewModelProviderLIZ2.get(C1568270qnu.class)) != null && (c1673830tYA = c1568270qnu.e) != null) {
                        c1673830tYA.postValue(arrayList);
                    }
                } else {
                    int length2 = jSONArrayOptJSONArray.length();
                    for (int i2 = 0; i2 < length2; i2++) {
                        long jOptLong2 = jSONArrayOptJSONArray.optLong(i2);
                        if (jOptLong2 > 0) {
                            Aweme awemeLIZJ2 = LIZJ();
                            if (awemeLIZJ2 != null) {
                                aid = awemeLIZJ2.getAid();
                            } else {
                                aid = null;
                            }
                            iOptInt = iOptInt;
                            C501040Je7 c501040Je7 = new C501040Je7(aid, jOptLong2, iOptInt, new ALambdaS968S0100000_31(this, 10), null, 16);
                            C1567810qnA c1567810qnA2 = this.LIZ;
                            if (c1567810qnA2 != null && (fragmentLIZLLL = c1567810qnA2.LIZLLL()) != null && (viewModelProviderLIZ = C951690alQ.LIZ(fragmentLIZLLL, null, true)) != null && (adFeedPlayerVM = (AdFeedPlayerVM) viewModelProviderLIZ.get(AdFeedPlayerVM.class)) != null) {
                                adFeedPlayerVM.Yk1(c501040Je7, false);
                            }
                        }
                    }
                }
                iReturn.onSuccess(null);
                return;
            }
            iReturn.onFailed(0, "data is null");
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com1.f.lok.bri.lok19", "h", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }
}
