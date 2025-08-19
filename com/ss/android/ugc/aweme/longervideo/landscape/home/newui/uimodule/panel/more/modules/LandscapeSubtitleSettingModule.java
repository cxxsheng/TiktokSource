package com.ss.android.ugc.aweme.longervideo.landscape.home.newui.uimodule.panel.more.modules;

import X.AbstractC2228708hW;
import X.C23643098c;
import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.subtitle.SubtitleAndTranslationExp;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.aweme.longervideo.landscape.model.LandscapeFeedItem;
import com.ss.ugc.aweme.ClaInfo;
import com.ss.ugc.aweme.SubtitleItem;
import defpackage.v2;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class LandscapeSubtitleSettingModule extends QUIModule {
    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "LandscapeSubtitleSettingModule";
    }

    public LandscapeSubtitleSettingModule() {
        super(R.id.i_n);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        Fragment fragment = getUiManager().getFragment();
        Intrinsics.checkNotNull(fragment);
        return new C23643098c(fragment);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final int visibility(QModel qModel) {
        LandscapeFeedItem landscapeFeedItem;
        Aweme aweme;
        ClaInfo claInfo;
        List<SubtitleItem> list;
        if (!SubtitleAndTranslationExp.LIZ("landscape_mode") || !AccountProxyService.userService().isLogin() || !(qModel instanceof LandscapeFeedItem) || (landscapeFeedItem = (LandscapeFeedItem) qModel) == null || (aweme = landscapeFeedItem.getAweme()) == null || (claInfo = aweme.claInfo) == null || (list = claInfo.list) == null || !(!list.isEmpty())) {
            return 8;
        }
        return 0;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(final Context context, ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(context, "context");
        AbstractC2228708hW abstractC2228708hW = new AbstractC2228708hW(context) { // from class: X.08ev
            @Override // X.InterfaceC2330408xv
            public final int priority() {
                return 73;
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
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.lon.lan.hom.new5.uim.pa.mor.mod1.LandscapeSubtitleSettingModule$onCreateView$1", "com_ss_android_ugc_aweme_longervideo_landscape_home_newui_uimodule_panel_more_modules_LandscapeSubtitleSettingModule$onCreateView$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
                    }
                    return zBooleanValue;
                }
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
            }
        };
        AbstractC2228708hW.LIZIZ(abstractC2228708hW, R.drawable.__res_0x7f082f2f, "视频字幕");
        return abstractC2228708hW;
    }
}
