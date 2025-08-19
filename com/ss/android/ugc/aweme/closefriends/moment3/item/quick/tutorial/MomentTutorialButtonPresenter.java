package com.ss.android.ugc.aweme.closefriends.moment3.item.quick.tutorial;

import X.C03EG;
import X.C1400670mRa;
import X.C1400730mRg;
import X.C1401140mSL;
import X.C1401650mTA;
import X.C1D5L;
import X.C964770b6W;
import X.InterfaceC1400690mRc;
import Y.ACListenerS37S1100000_29;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.GlobalProxyLancet;
import com.bytedance.dux.text.DuxTextView;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.closefriends.moment3.base.MomentSyncPresenter;
import com.ss.android.ugc.aweme.closefriends.widget.guide.exitstrategy.NewMomentTutorialCardBeat;
import com.ss.android.ugc.aweme.familiar.service.BrandService;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QArchLiveData;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.ALambdaS913S0100000_29;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public final class MomentTutorialButtonPresenter extends MomentSyncPresenter implements ByteXGenericLifecycleObserver {
    public View n;
    public DuxTextView o;
    public final Map<String, Boolean> p;

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_DESTROY) {
            onDestroy();
        }
    }

    public MomentTutorialButtonPresenter() {
        super(0);
        this.p = new LinkedHashMap();
    }

    public final C964770b6W Z() {
        String str;
        InterfaceC1400690mRc interfaceC1400690mRc = this.a.LJI;
        if (!(interfaceC1400690mRc instanceof C1400670mRa)) {
            return null;
        }
        C1400670mRa c1400670mRa = (C1400670mRa) interfaceC1400690mRc;
        if (c1400670mRa != null) {
            str = c1400670mRa.LIZLLL;
        } else {
            str = null;
        }
        C1400730mRg c1400730mRgLIZ = C1401140mSL.LIZ(str);
        if (c1400730mRgLIZ == null) {
            return null;
        }
        return c1400730mRgLIZ.LIZIZ();
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    private final void onDestroy() {
        NewMomentTutorialCardBeat newMomentTutorialCardBeatLIZJ;
        for (Map.Entry entry : ((LinkedHashMap) this.p).entrySet()) {
            String str = (String) entry.getKey();
            if (!((Boolean) entry.getValue()).booleanValue() && (newMomentTutorialCardBeatLIZJ = C1401140mSL.LIZJ(str)) != null) {
                ((C1D5L) newMomentTutorialCardBeatLIZJ.LJI.getValue()).trigger();
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.closefriends.moment3.base.MomentSyncPresenter
    public final void initView(View rootView) {
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        this.n = rootView;
        this.o = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id._3hk_res_0x7f0abf88);
    }

    @Override // com.ss.android.ugc.aweme.closefriends.moment3.base.MomentSyncPresenter
    public final void observeVM(Fragment fragment) {
        QArchLiveData<Boolean> qArchLiveData;
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        super.observeVM(fragment);
        C1401650mTA c1401650mTA = this.a.LIZIZ;
        if (c1401650mTA != null && (qArchLiveData = c1401650mTA.a) != null) {
            qArchLiveData.observe(fragment, new C03EG(new ALambdaS913S0100000_29(this, 216)));
        }
        fragment.getLifecycle().addObserver(this);
    }

    @Override // com.ss.android.ugc.aweme.closefriends.moment3.base.MomentSyncPresenter
    public final void bind(VideoItemParams videoItemParams) {
        String strLIZIZ;
        String strLIZ;
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        super.bind(videoItemParams);
        C964770b6W c964770b6WZ = Z();
        if (c964770b6WZ == null || (strLIZIZ = c964770b6WZ.LIZIZ()) == null) {
            strLIZIZ = C1400730mRg.LJIIIZ;
        }
        DuxTextView duxTextView = this.o;
        if (duxTextView != null) {
            duxTextView.setVisibility(0);
        }
        DuxTextView duxTextView2 = this.o;
        if (duxTextView2 != null) {
            BrandService brandService = BrandService.INSTANCE;
            brandService.getClass();
            duxTextView2.setText(brandService.getString(strLIZIZ, BrandService.LIZIZ));
        }
        C964770b6W c964770b6WZ2 = Z();
        if (c964770b6WZ2 == null || (strLIZ = c964770b6WZ2.LIZ()) == null) {
            strLIZ = C1400730mRg.LJIIJ;
        }
        DuxTextView duxTextView3 = this.o;
        if (duxTextView3 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxTextView3, new ACListenerS37S1100000_29(this, strLIZ, 0));
        }
    }
}
