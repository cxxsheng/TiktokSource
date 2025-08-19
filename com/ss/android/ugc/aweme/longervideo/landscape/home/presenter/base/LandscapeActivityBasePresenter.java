package com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.base;

import X.C09C4;
import X.C2315108vS;
import X.C2330508xw;
import Y.AObjectS144S0100000_4;
import android.os.Handler;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QPresenter;
import com.ss.android.ugc.aweme.longervideo.landscape.model.LandscapeFeedItem;
import com.ss.android.ugc.aweme.longervideo.landscape.viewmodel.LandscapeActivityVM;
import com.ss.android.ugc.aweme.longervideo.landscape.viewmodel.LandscapeMixActivityVM;
import com.ss.android.ugc.aweme.ml.video.channel.extensions.MLVideoCommonMobExtentionsKt;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import java.util.HashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS835S0100000_4;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public abstract class LandscapeActivityBasePresenter extends QPresenter {
    public boolean a;
    public final Lazy b = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, new Function0<Handler>() { // from class: com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.base.LandscapeActivityBasePresenter$mainHandler$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Handler invoke() {
            TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
            QmiHandler.setName2(transmitHandler, "LandscapeActivityBasePresenter$mainHandler$2_invoke");
            return transmitHandler;
        }
    });
    public final Lazy c = LazyKt__LazyJVMKt.lazy(new ALambdaS835S0100000_4(this, 404));
    public final Lazy d = LazyKt__LazyJVMKt.lazy(new ALambdaS835S0100000_4(this, 403));
    public final Lazy e = LazyKt__LazyJVMKt.lazy(new ALambdaS835S0100000_4(this, 406));
    public final Lazy f = LazyKt__LazyJVMKt.lazy(new ALambdaS835S0100000_4(this, 405));

    public abstract void Z();

    public void a0() {
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public void onUnBind() {
        super.onUnBind();
        this.a = false;
    }

    public final C2330508xw U() {
        return (C2330508xw) this.d.getValue();
    }

    public final LandscapeActivityVM V() {
        return (LandscapeActivityVM) this.c.getValue();
    }

    public final LandscapeMixActivityVM W() {
        return (LandscapeMixActivityVM) this.f.getValue();
    }

    public final Handler X() {
        return (Handler) this.b.getValue();
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onBind(QModel qModel) {
        a0();
        U().o.observe(getQContext().lifecycleOwner(), new AObjectS144S0100000_4(this, 155));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public HashMap<String, String> T(LandscapeFeedItem landscapeFeedItem) {
        String str;
        HashMap<String, String> map = new HashMap<>();
        C09C4 value = U().H.getValue();
        if (value != null && value.LIZ) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        map.put("is_fitscreen", str);
        HashMap<String, String> map2 = V().G2;
        if (map2 != null) {
            for (Map.Entry<String, String> entry : map2.entrySet()) {
                map.put(entry.getKey(), entry.getValue());
            }
        }
        map.put("is_auto_slide_on", String.valueOf(C2315108vS.LIZJ(Boolean.valueOf(V().al1(landscapeFeedItem)))));
        if (landscapeFeedItem != null) {
            if (landscapeFeedItem.isFromMediumChannelPage()) {
                map.putAll(MLVideoCommonMobExtentionsKt.LJFF(landscapeFeedItem.getAweme(), "homepage_mediumvideo_detail"));
            }
            if (landscapeFeedItem.getPreRelatedItem() != null) {
                map.put("landscape_enter_from", "related_video_page");
            }
        }
        for (Map.Entry entry2 : ((Map) V().H2.getValue()).entrySet()) {
            map.put(entry2.getKey(), String.valueOf(entry2.getValue()));
        }
        return map;
    }

    public final void Y(MutableLiveData mutableLiveData, Observer observer) {
        Intrinsics.checkNotNullParameter(mutableLiveData, "<this>");
        Intrinsics.checkNotNullParameter(observer, "observer");
        mutableLiveData.observe(getQContext().lifecycleOwner(), observer);
    }
}
