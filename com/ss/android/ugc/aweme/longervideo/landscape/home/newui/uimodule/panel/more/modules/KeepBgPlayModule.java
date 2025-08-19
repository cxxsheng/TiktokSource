package com.ss.android.ugc.aweme.longervideo.landscape.home.newui.uimodule.panel.more.modules;

import X.AbstractC2228708hW;
import X.C1621630sBy;
import X.C1671290tU4;
import X.C23672099f;
import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.ug.Log;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.back_ground_play.api.IKeepBgPlayService;
import com.ss.android.ugc.aweme.back_ground_play.impl.KeepBgPlayServiceImpl;
import com.ss.android.ugc.aweme.back_ground_play.settings.BgAudioPlayOptConfig;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.aweme.longervideo.landscape.model.LandscapeFeedItem;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class KeepBgPlayModule extends QUIModule {
    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final boolean handleVisibility(int i) {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "KeepBgPlayModule";
    }

    public KeepBgPlayModule() {
        super(R.id.i_n);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        Fragment fragment = getUiManager().getFragment();
        if (fragment != null) {
            return new C23672099f(fragment);
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final int visibility(QModel qModel) {
        LandscapeFeedItem landscapeFeedItem;
        IKeepBgPlayService iKeepBgPlayServiceLJFF;
        Log.i("fxy_more", "KeepBgPlayModule visibility");
        if (qModel instanceof LandscapeFeedItem) {
            landscapeFeedItem = (LandscapeFeedItem) qModel;
        } else {
            landscapeFeedItem = null;
        }
        if (landscapeFeedItem == null || (iKeepBgPlayServiceLJFF = KeepBgPlayServiceImpl.LJFF()) == null || !iKeepBgPlayServiceLJFF.LIZIZ() || !C1671290tU4.LJIIZILJ(landscapeFeedItem.getAweme())) {
            return 8;
        }
        return 0;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(final Context context, ViewGroup viewGroup) {
        String strLJJIII;
        Intrinsics.checkNotNullParameter(context, "context");
        Log.i("fxy_more", "KeepBgPlayModule onCreateView");
        AbstractC2228708hW abstractC2228708hW = new AbstractC2228708hW(context) { // from class: X.08ep
            @Override // X.InterfaceC2330408xv
            public final int priority() {
                return 78;
            }

            @Override // X.AbstractC2228708hW, android.view.View
            public final boolean onTouchEvent(MotionEvent motionEvent) {
                Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
                if (boolValueOf != null) {
                    boolean zBooleanValue = boolValueOf.booleanValue();
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            v2.LIZJ(zBooleanValue, motionEvent, this);
                            return zBooleanValue;
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.lon.lan.hom.new5.uim.pa.mor.mod1.KeepBgPlayModule$onCreateView$1", "com_ss_android_ugc_aweme_longervideo_landscape_home_newui_uimodule_panel_more_modules_KeepBgPlayModule$onCreateView$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
                    }
                    return zBooleanValue;
                }
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
            }
        };
        if (BgAudioPlayOptConfig.LIZIZ()) {
            strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f115517);
            if (strLJJIII == null) {
                strLJJIII = "后台播放\n音频";
            }
        } else {
            strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f115518);
            if (strLJJIII == null) {
                strLJJIII = "后台播放";
            }
        }
        AbstractC2228708hW.LIZIZ(abstractC2228708hW, R.drawable.__res_0x7f0814b1, strLJJIII);
        return abstractC2228708hW;
    }
}
