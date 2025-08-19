package com.ss.android.ugc.aweme.longervideo.landscape.home.newui.uimodule.panel.more.modules;

import X.AbstractC2228708hW;
import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.cache.offlinemode.download_center.DownLoadUtils;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.aweme.longervideo.landscape.model.LandscapeFeedItem;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class LandscapeCacheVideoModule extends QUIModule {
    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "LandscapeCacheVideoModule";
    }

    public LandscapeCacheVideoModule() {
        super(R.id.i_n);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        return new LandscapeCacheVideoPresenter();
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final int visibility(QModel qModel) {
        LandscapeFeedItem landscapeFeedItem;
        Aweme aweme;
        if ((qModel instanceof LandscapeFeedItem) && (landscapeFeedItem = (LandscapeFeedItem) qModel) != null && (aweme = landscapeFeedItem.getAweme()) != null) {
            DownLoadUtils.LIZ.getClass();
            if (DownLoadUtils.LIZ(aweme)) {
                return 0;
            }
            return 8;
        }
        return 8;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(final Context context, ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(context, "context");
        AbstractC2228708hW abstractC2228708hW = new AbstractC2228708hW(context) { // from class: X.08er
            @Override // X.InterfaceC2330408xv
            public final int priority() {
                return 30;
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
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.lon.lan.hom.new5.uim.pa.mor.mod1.LandscapeCacheVideoModule$onCreateView$1", "com_ss_android_ugc_aweme_longervideo_landscape_home_newui_uimodule_panel_more_modules_LandscapeCacheVideoModule$onCreateView$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
                    }
                    return zBooleanValue;
                }
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
            }
        };
        AbstractC2228708hW.LIZIZ(abstractC2228708hW, R.drawable.__res_0x7f082bb8, "缓存视频");
        return abstractC2228708hW;
    }
}
