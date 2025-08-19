package com.ss.android.ugc.aweme.commercialize.feed.loki.xbridgeadapter.xbridges;

import X.AbstractC1506330pC0;
import X.C1568270qnu;
import X.C1569040qp9;
import X.C1673830tYA;
import X.C501040Je7;
import X.C951690alQ;
import X.InterfaceC537170KvI;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewModelProvider;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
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
public final class RegisterPlayerProgress extends AbstractC1506330pC0 {
    public final String a;

    @Override // X.AbstractC1506330pC0, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.ies.bullet.service.base.bridge.IGenericBridgeMethod
    public final String getName() {
        return this.a;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RegisterPlayerProgress(ContextProviderFactory contextProviderFactory) {
        super(contextProviderFactory);
        Intrinsics.checkNotNullParameter(contextProviderFactory, "contextProviderFactory");
        this.a = "feed_video_playback_time_add_observer";
    }

    @Override // X.AbstractC1506330pC0
    public final void handle(JSONObject params, InterfaceC537170KvI iReturn) {
        String aid;
        Fragment fragmentLIZLLL;
        ViewModelProvider viewModelProviderLIZ;
        AdFeedPlayerVM adFeedPlayerVM;
        Aweme awemeLIZIZ;
        Fragment fragmentLIZLLL2;
        ViewModelProvider viewModelProviderLIZ2;
        C1568270qnu c1568270qnu;
        C1673830tYA<List<C501040Je7>> c1673830tYA;
        String aid2;
        Aweme awemeLIZIZ2;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(iReturn, "iReturn");
        C1569040qp9 c1569040qp9 = (C1569040qp9) getContextProviderFactory().provideInstance(C1569040qp9.class);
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
                            if (c1569040qp9 != null && (awemeLIZIZ2 = c1569040qp9.LIZIZ()) != null) {
                                aid2 = awemeLIZIZ2.getAid();
                            } else {
                                aid2 = null;
                            }
                            arrayList.add(new C501040Je7(aid2, jOptLong, iOptInt, new ALambdaS968S0100000_31(c1569040qp9, 13), null, 16));
                        }
                        i++;
                        j = 0;
                    }
                    if (c1569040qp9 != null && (fragmentLIZLLL2 = c1569040qp9.LIZLLL()) != null && (viewModelProviderLIZ2 = C951690alQ.LIZ(fragmentLIZLLL2, null, true)) != null && (c1568270qnu = (C1568270qnu) viewModelProviderLIZ2.get(C1568270qnu.class)) != null && (c1673830tYA = c1568270qnu.e) != null) {
                        c1673830tYA.postValue(arrayList);
                    }
                } else {
                    int length2 = jSONArrayOptJSONArray.length();
                    for (int i2 = 0; i2 < length2; i2++) {
                        long jOptLong2 = jSONArrayOptJSONArray.optLong(i2);
                        if (jOptLong2 > 0) {
                            if (c1569040qp9 != null && (awemeLIZIZ = c1569040qp9.LIZIZ()) != null) {
                                aid = awemeLIZIZ.getAid();
                            } else {
                                aid = null;
                            }
                            C501040Je7 c501040Je7 = new C501040Je7(aid, jOptLong2, iOptInt, new ALambdaS968S0100000_31(c1569040qp9, 14), null, 16);
                            if (c1569040qp9 != null && (fragmentLIZLLL = c1569040qp9.LIZLLL()) != null && (viewModelProviderLIZ = C951690alQ.LIZ(fragmentLIZLLL, null, true)) != null && (adFeedPlayerVM = (AdFeedPlayerVM) viewModelProviderLIZ.get(AdFeedPlayerVM.class)) != null) {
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
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com1.f.lok.xbr2.xbr3.reg13", "h", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }
}
