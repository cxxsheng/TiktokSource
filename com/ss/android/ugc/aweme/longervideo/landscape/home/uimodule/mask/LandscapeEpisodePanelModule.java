package com.ss.android.ugc.aweme.longervideo.landscape.home.uimodule.mask;

import X.RunnableC2304408tj;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QGroupPresenter2;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.aweme.longervideo.landscape.home.newui.opresenter.OEpisodePanelPresenter;
import com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.fragment.EpisodePanelPayPresenter;
import com.ss.android.ugc.aweme.longervideo.landscape.model.LandscapeFeedItem;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class LandscapeEpisodePanelModule extends QUIModule {
    public OEpisodePanelPresenter a;

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "LandscapeEpisodePanelModule";
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final int visibility(QModel qModel) {
        return 8;
    }

    public LandscapeEpisodePanelModule() {
        super(-1, null);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        QGroupPresenter2 qGroupPresenter2 = new QGroupPresenter2();
        Fragment fragment = getUiManager().getFragment();
        if (fragment != null) {
            OEpisodePanelPresenter oEpisodePanelPresenter = new OEpisodePanelPresenter(fragment);
            this.a = oEpisodePanelPresenter;
            qGroupPresenter2.add(oEpisodePanelPresenter);
            qGroupPresenter2.add(new EpisodePanelPayPresenter(fragment));
        }
        return qGroupPresenter2;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final boolean handleVisibility(int i) {
        OEpisodePanelPresenter oEpisodePanelPresenter;
        if (i != 0) {
            if (i == 8 && (oEpisodePanelPresenter = this.a) != null) {
                ThreadUtils.LIZIZ(new RunnableC2304408tj(oEpisodePanelPresenter));
                return true;
            }
            return true;
        }
        final OEpisodePanelPresenter oEpisodePanelPresenter2 = this.a;
        if (oEpisodePanelPresenter2 == null) {
            return true;
        }
        ThreadUtils.runOnUiThread(new Runnable() { // from class: X.08tl
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                Aweme aweme;
                oEpisodePanelPresenter2.LLJZIJLIL().z.postValue(Boolean.TRUE);
                FrameLayout frameLayout = oEpisodePanelPresenter2.u;
                String str = null;
                if (frameLayout == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("rootView");
                    frameLayout = null;
                }
                ViewExtensionsKt.LJIIIIZZ(frameLayout);
                FrameLayout frameLayout2 = oEpisodePanelPresenter2.u;
                if (frameLayout2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("rootView");
                    frameLayout2 = null;
                }
                frameLayout2.setTranslationX(Float.MAX_VALUE);
                final OEpisodePanelPresenter oEpisodePanelPresenter3 = oEpisodePanelPresenter2;
                ThreadUtils.runOnUiThread(new Runnable() { // from class: X.08tm
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        FrameLayout frameLayout3 = oEpisodePanelPresenter3.u;
                        FrameLayout frameLayout4 = null;
                        if (frameLayout3 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("rootView");
                            frameLayout3 = null;
                        }
                        int width = frameLayout3.getWidth();
                        FrameLayout frameLayout5 = oEpisodePanelPresenter3.u;
                        if (frameLayout5 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("rootView");
                            frameLayout5 = null;
                        }
                        frameLayout5.setTranslationX(width);
                        FrameLayout frameLayout6 = oEpisodePanelPresenter3.u;
                        if (frameLayout6 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("rootView");
                        } else {
                            frameLayout4 = frameLayout6;
                        }
                        frameLayout4.animate().translationX(0.0f);
                    }
                });
                LandscapeFeedItem landscapeFeedItem = oEpisodePanelPresenter2.A;
                if (landscapeFeedItem != null && (aweme = landscapeFeedItem.getAweme()) != null) {
                    OEpisodePanelPresenter oEpisodePanelPresenter4 = oEpisodePanelPresenter2;
                    String str2 = oEpisodePanelPresenter4.LLJZ().g1;
                    HashMap<String, String> map = oEpisodePanelPresenter4.LLJZ().G2;
                    if (map != null) {
                        str = map.get("search_params");
                    }
                    EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                    eventMapBuilderNewBuilder.appendParam("author_id", aweme.getAuthorUid());
                    eventMapBuilderNewBuilder.appendParam("enter_from", str2);
                    eventMapBuilderNewBuilder.appendParam("is_landscape_status", 1);
                    eventMapBuilderNewBuilder.appendParam("group_id", C1695730u7U.LJJI(aweme));
                    eventMapBuilderNewBuilder.appendParam("group_source", C1695730u7U.LJJIFFI(aweme));
                    eventMapBuilderNewBuilder.appendParam("episode_type", C1695730u7U.LJJ(aweme));
                    eventMapBuilderNewBuilder.appendParam("album_id", C1695730u7U.LJIIZILJ(aweme));
                    eventMapBuilderNewBuilder.appendParam("episode_id", C1695730u7U.LJIJJLI(aweme));
                    eventMapBuilderNewBuilder.appendParam("info_type", "episode");
                    eventMapBuilderNewBuilder.appendParamIfNotNull("search_params", str);
                    TrackerAttributionWrapper.mobClickHelperOnEventV3("enter_more_lv_info", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.longervideo.landscape.mob.MobHelper", "com.ss.android.ugc.aweme.longervideo.landscape.mob.MobHelper", "logEnterMoreEpisode", "(Lcom/ss/android/ugc/aweme/feed/model/Aweme;Ljava/lang/String;Ljava/lang/String;)V", "0");
                }
            }
        });
        return true;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) throws Throwable {
        Intrinsics.checkNotNullParameter(context, "context");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d230b, viewGroup, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
