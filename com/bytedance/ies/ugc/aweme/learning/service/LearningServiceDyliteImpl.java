package com.bytedance.ies.ugc.aweme.learning.service;

import X.C1031520cqB;
import X.C1360010lO0;
import X.C19258510Fw;
import X.C19258610Fx;
import X.C1AIX;
import X.C2181011AHg;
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
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.aweme.learning.api.ILearningService;
import com.bytedance.ies.ugc.aweme.learning.model.ActivityTopic;
import com.bytedance.ies.web.jsbridge.IESJsBridge;
import com.bytedance.nita.api.AbsGlobalNitaView;
import com.ss.android.common.util.NetworkUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.lego.Lego;
import io.reactivex.android.schedulers.AndroidSchedulers;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS393S0000000_35;
import kotlin.jvm.internal.AFLambdaS405S0000000_46;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes42.dex */
public final class LearningServiceDyliteImpl implements ILearningService {
    public final C19258610Fx routeParams = new C19258610Fx();

    @Override // com.bytedance.ies.ugc.aweme.learning.api.ILearningService
    public void addLearningCacheTask(Lego.Transaction transaction) {
    }

    @Override // com.bytedance.ies.ugc.aweme.learning.api.ILearningService
    public void setLoading(C1AIX vhContext) {
        Intrinsics.checkNotNullParameter(vhContext, "vhContext");
    }

    @Override // com.bytedance.ies.ugc.aweme.learning.api.ILearningService
    public C19258610Fx getRouteParams() {
        return this.routeParams;
    }

    public boolean shouldShowInterestSelectionDialog() {
        if (C1360010lO0.LIZ() != 0) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.ies.ugc.aweme.learning.api.ILearningService
    public AbsGlobalNitaView getFeedLearningFragmentNitaView() {
        if (C232300oI.LIZ()) {
            return null;
        }
        return C2250271Cve.LIZIZ.LJJIIJ(R.layout.__res_0x7f0d0877, "homepage_learning");
    }

    @Override // com.bytedance.ies.ugc.aweme.learning.api.ILearningService
    public Fragment getFeedLearningFragment() {
        C2181151AHu.LIZ = true;
        if (C232300oI.LIZ()) {
            return new C2181011AHg();
        }
        C19258510Fw c19258510Fw = new C19258510Fw();
        c19258510Fw.setArguments(new Bundle());
        Bundle arguments = c19258510Fw.getArguments();
        Intrinsics.checkNotNull(arguments);
        arguments.putString("FullFeedExtensionsFactoryKey", "homepage_learn");
        return c19258510Fw;
    }

    public String getFeedLearningTitle() {
        String stringValue = ABManager.getInstance().getStringValue(true, "learning_feed_title", 31744, "学习");
        if (stringValue == null || StringsKt__StringsKt.isBlank(stringValue)) {
            return AppContextManager.INSTANCE.getApplicationContext().getString(R.string.__res_0x7f11506d);
        }
        return stringValue;
    }

    @Override // com.bytedance.ies.ugc.aweme.learning.api.ILearningService
    public Map<String, Object> getLearningCrossPlatformMethod(IESJsBridge iESJsBridge) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("isLearningTabEnable", new C1031520cqB(iESJsBridge));
        return linkedHashMap;
    }

    @Override // com.bytedance.ies.ugc.aweme.learning.api.ILearningService
    public void playVideoAndTriggerActivity(String str, long j) {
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
            C2181131AHs.LIZJ(new C2181141AHt(strLIZ, ActivityTopic.TOPIC_LEARN_TAB_ITEM, j, str)).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS133S0100000_46((Function1) AFLambdaS405S0000000_46.get$arr$(42), 20), new AConsumerS133S0100000_46((Function1) AFLambdaS393S0000000_35.get$arr$(29), 20));
        }
    }
}
