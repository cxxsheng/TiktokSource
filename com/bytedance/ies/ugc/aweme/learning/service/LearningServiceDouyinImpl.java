package com.bytedance.ies.ugc.aweme.learning.service;

import X.C1031520cqB;
import X.C19258510Fw;
import X.C19258610Fx;
import X.C1AHP;
import X.C1AIX;
import X.C2181131AHs;
import X.C2181141AHt;
import X.C2181151AHu;
import X.C2250271Cve;
import X.C232300oI;
import X.C403320Fkt;
import Y.AConsumerS133S0100000_46;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.fragment.app.Fragment;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.aweme.category.utils.CommonUtilsKt;
import com.bytedance.ies.ugc.aweme.learning.api.ILearningService;
import com.bytedance.ies.ugc.aweme.learning.feed.cache.LearningCacheTask;
import com.bytedance.ies.ugc.aweme.learning.fragment.LearningFragmentDouyinV2;
import com.bytedance.ies.ugc.aweme.learning.model.ActivityTopic;
import com.bytedance.ies.web.jsbridge.IESJsBridge;
import com.bytedance.nita.api.AbsGlobalNitaView;
import com.ss.android.common.util.NetworkUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.lego.Lego;
import com.ss.android.ugc.aweme.lego.LegoTask;
import io.reactivex.android.schedulers.AndroidSchedulers;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS393S0000000_35;
import kotlin.jvm.internal.AFLambdaS405S0000000_46;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class LearningServiceDouyinImpl implements ILearningService {
    public static volatile LearningServiceDouyinImpl LIZIZ;
    public final C19258610Fx LIZ = new C19258610Fx();

    public static LearningServiceDouyinImpl LIZ() {
        if (LIZIZ == null) {
            synchronized (LearningServiceDouyinImpl.class) {
                if (LIZIZ == null) {
                    LIZIZ = new LearningServiceDouyinImpl();
                }
            }
        }
        return LIZIZ;
    }

    @Override // com.bytedance.ies.ugc.aweme.learning.api.ILearningService
    public final C19258610Fx getRouteParams() {
        return this.LIZ;
    }

    @Override // com.bytedance.ies.ugc.aweme.learning.api.ILearningService
    public final AbsGlobalNitaView getFeedLearningFragmentNitaView() {
        if (C232300oI.LIZ()) {
            return null;
        }
        return C2250271Cve.LIZIZ.LJJIIJ(R.layout.__res_0x7f0d0877, "homepage_learning");
    }

    @Override // com.bytedance.ies.ugc.aweme.learning.api.ILearningService
    public final Fragment getFeedLearningFragment() {
        C2181151AHu.LIZ = true;
        if (C232300oI.LIZ()) {
            return new LearningFragmentDouyinV2();
        }
        C19258510Fw c19258510Fw = new C19258510Fw();
        c19258510Fw.setArguments(new Bundle());
        Bundle arguments = c19258510Fw.getArguments();
        Intrinsics.checkNotNull(arguments);
        arguments.putString("FullFeedExtensionsFactoryKey", "homepage_learn");
        return c19258510Fw;
    }

    @Override // com.bytedance.ies.ugc.aweme.learning.api.ILearningService
    public final void addLearningCacheTask(Lego.Transaction transaction) {
        transaction.add((LegoTask) new LearningCacheTask());
    }

    @Override // com.bytedance.ies.ugc.aweme.learning.api.ILearningService
    public final Map<String, Object> getLearningCrossPlatformMethod(IESJsBridge iESJsBridge) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("isLearningTabEnable", new C1031520cqB(iESJsBridge));
        return linkedHashMap;
    }

    @Override // com.bytedance.ies.ugc.aweme.learning.api.ILearningService
    public final void setLoading(C1AIX vhContext) {
        Intrinsics.checkNotNullParameter(vhContext, "vhContext");
        ((C1AHP) CommonUtilsKt.LJJIJIIJI(C1AHP.class, vhContext.getFragment())).n.set(true);
    }

    @Override // com.bytedance.ies.ugc.aweme.learning.api.ILearningService
    public final void playVideoAndTriggerActivity(String str, long j) {
        C403320Fkt c403320Fkt;
        String strLIZ;
        if (str != null && str.length() != 0 && j >= 0 && (c403320Fkt = (C403320Fkt) SettingsManager.getInstance().getValueSafely("young_learning_activity_configs", C403320Fkt.class, null)) != null && c403320Fkt.LIZIZ()) {
            C403320Fkt c403320Fkt2 = (C403320Fkt) SettingsManager.getInstance().getValueSafely("young_learning_activity_configs", C403320Fkt.class, null);
            if (c403320Fkt2 == null || (strLIZ = c403320Fkt2.LIZ()) == null) {
                strLIZ = "";
            }
            if (TextUtils.isEmpty(strLIZ) || !NetworkUtils.isNetworkAvailable(AppContextManager.INSTANCE.getApplicationContext())) {
                return;
            }
            C2181131AHs.LIZJ(new C2181141AHt(strLIZ, ActivityTopic.TOPIC_LEARN_TAB_ITEM, j, str)).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS133S0100000_46((Function1) AFLambdaS405S0000000_46.get$arr$(41), 19), new AConsumerS133S0100000_46((Function1) AFLambdaS393S0000000_35.get$arr$(28), 19));
        }
    }
}
