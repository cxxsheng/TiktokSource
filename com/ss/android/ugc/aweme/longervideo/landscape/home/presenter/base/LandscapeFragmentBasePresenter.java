package com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.base;

import X.C09C4;
import X.C2302608tR;
import X.C2312108uy;
import X.C2330508xw;
import X.C872460Y4j;
import X.InterfaceC1684230tow;
import Y.AObjectS144S0100000_4;
import Y.AObjectS66S0200000_4;
import android.os.Handler;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.viewpager.QLifecycleFragmentPresenter;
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
public abstract class LandscapeFragmentBasePresenter extends QLifecycleFragmentPresenter {
    public LandscapeFeedItem f;
    public final Lazy g;
    public InterfaceC1684230tow h;
    public boolean i;
    public boolean j;
    public boolean k;
    public LandscapeFeedItem l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f11105m;
    public boolean n;
    public final AObjectS144S0100000_4 o;
    public final Lazy p;
    public final Lazy q;
    public final Lazy r;
    public final Lazy s;

    /* renamed from: t, reason: collision with root package name */
    public final Lazy f11106t;

    public void LLLFZ(View view, QModel qModel) {
        Intrinsics.checkNotNullParameter(view, "view");
    }

    public void LLLI() {
        this.k = false;
    }

    public void LLLII() {
        this.k = true;
    }

    public void LLLIIII(boolean z) {
    }

    public void LLLIIIIL() {
        this.j = true;
    }

    public void LLLIIIL() {
        this.j = false;
    }

    public void LLLIIL(LandscapeFeedItem model) {
        Intrinsics.checkNotNullParameter(model, "model");
    }

    @Override // com.ss.android.ugc.aweme.kiwi.viewpager.QLifecycleFragmentPresenter, X.InterfaceC1689750txq
    public void onPause() {
        LLLI();
    }

    @Override // com.ss.android.ugc.aweme.kiwi.viewpager.QLifecycleFragmentPresenter, X.InterfaceC1689750txq
    public void onResume() {
        LLLII();
    }

    @Override // com.ss.android.ugc.aweme.kiwi.viewpager.QLifecycleFragmentPresenter
    public final void onStart() {
        LLLIIIIL();
    }

    @Override // com.ss.android.ugc.aweme.kiwi.viewpager.QLifecycleFragmentPresenter
    public final void onStop() {
        LLLIIIL();
    }

    public LandscapeFeedItem LLFZ() {
        LandscapeFeedItem landscapeFeedItem = this.f;
        if (!(landscapeFeedItem instanceof LandscapeFeedItem)) {
            return null;
        }
        return landscapeFeedItem;
    }

    public final C2330508xw LLJLLL() {
        return (C2330508xw) this.r.getValue();
    }

    public final LandscapeActivityVM LLJZ() {
        return (LandscapeActivityVM) this.q.getValue();
    }

    public final C2312108uy LLJZIJLIL() {
        return (C2312108uy) this.p.getValue();
    }

    public final LandscapeMixActivityVM LLL() {
        return (LandscapeMixActivityVM) this.s.getValue();
    }

    public final Handler LLLFF() {
        return (Handler) this.g.getValue();
    }

    public final C2302608tR LLLFFI() {
        return (C2302608tR) this.f11106t.getValue();
    }

    @Override // com.ss.android.ugc.aweme.kiwi.viewpager.QLifecycleFragmentPresenter
    public void LLJJL() {
        if (Intrinsics.areEqual(LLJLLL().i.getValue(), Boolean.TRUE)) {
            LLLIIII(true);
        }
    }

    @Override // com.ss.android.ugc.aweme.kiwi.viewpager.QLifecycleFragmentPresenter
    public void LLJL() {
        if (Intrinsics.areEqual(LLJLLL().i.getValue(), Boolean.TRUE)) {
            LLLIIII(false);
        }
    }

    @Override // com.ss.android.ugc.aweme.kiwi.viewpager.QLifecycleFragmentPresenter, com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter
    public void onUnBind() {
        super.onUnBind();
        this.f11105m = false;
        LLJLLL().f.removeObserver(this.o);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final HashMap<String, String> LLJLILLLLZIIL() {
        String str;
        HashMap<String, String> map = new HashMap<>();
        C09C4 value = LLJLLL().H.getValue();
        if (value != null && value.LIZ) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        map.put("is_fitscreen", str);
        HashMap<String, String> map2 = LLJZ().G2;
        if (map2 != null) {
            for (Map.Entry<String, String> entry : map2.entrySet()) {
                map.put(entry.getKey(), entry.getValue());
            }
        }
        LandscapeFeedItem landscapeFeedItem = this.l;
        if (landscapeFeedItem != null) {
            if (landscapeFeedItem.isFromMediumChannelPage()) {
                map.putAll(MLVideoCommonMobExtentionsKt.LJFF(landscapeFeedItem.getAweme(), "homepage_mediumvideo_detail"));
            }
            if (landscapeFeedItem.getPreRelatedItem() != null) {
                map.put("landscape_enter_from", "related_video_page");
            }
        }
        for (Map.Entry entry2 : ((Map) LLJZ().H2.getValue()).entrySet()) {
            map.put(entry2.getKey(), String.valueOf(entry2.getValue()));
        }
        return map;
    }

    public final void LLJLIL(LandscapeFeedItem model) {
        Intrinsics.checkNotNullParameter(model, "model");
        if (this.f11105m) {
            return;
        }
        this.f11105m = true;
        super.onBind(model);
        LLLFZ(getView(), model);
        LLJLLL().f.observeForever(this.o);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.viewpager.QLifecycleFragmentPresenter, com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter
    public final void onBind(QModel qModel) {
        Intrinsics.checkNotNull(qModel, "null cannot be cast to non-null type com.ss.android.ugc.aweme.longervideo.landscape.model.LandscapeFeedItem");
        LandscapeFeedItem landscapeFeedItem = (LandscapeFeedItem) qModel;
        this.f = landscapeFeedItem;
        this.l = landscapeFeedItem;
        this.h = C872460Y4j.LIZ(getQContext());
        LLLIIL(landscapeFeedItem);
        LLJLLL().o.observe(getQContext().lifecycleOwner(), new AObjectS66S0200000_4(this, qModel, 15));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LandscapeFragmentBasePresenter(Fragment fragment) {
        super(fragment);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.g = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, new Function0<Handler>() { // from class: com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.base.LandscapeFragmentBasePresenter$mainHandler$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Handler invoke() {
                TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                QmiHandler.setName2(transmitHandler, "LandscapeFragmentBasePresenter$mainHandler$2_invoke");
                return transmitHandler;
            }
        });
        this.o = new AObjectS144S0100000_4(this, 156);
        this.p = LazyKt__LazyJVMKt.lazy(new ALambdaS835S0100000_4(this, 409));
        this.q = LazyKt__LazyJVMKt.lazy(new ALambdaS835S0100000_4(this, 408));
        this.r = LazyKt__LazyJVMKt.lazy(new ALambdaS835S0100000_4(this, 407));
        this.s = LazyKt__LazyJVMKt.lazy(new ALambdaS835S0100000_4(this, 410));
        this.f11106t = LazyKt__LazyJVMKt.lazy(new ALambdaS835S0100000_4(this, 411));
    }
}
