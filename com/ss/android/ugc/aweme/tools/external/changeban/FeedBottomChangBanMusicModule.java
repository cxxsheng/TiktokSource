package com.ss.android.ugc.aweme.tools.external.changeban;

import X.C1347650l44;
import X.C1347660l45;
import X.C21577819Px;
import X.C21629519e6;
import X.C427410Gie;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.constants.BottomBarName;
import com.ss.android.ugc.aweme.event.MusicEditStatus;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.quick.presenter.FeedBottomBasePresenter;
import com.ss.android.ugc.aweme.feed.quick.uimodule.DisplayStatus;
import com.ss.android.ugc.aweme.feed.quick.uimodule.FeedBottomBaseModule;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.services.IMainService;
import com.ss.android.ugc.aweme.services.MainServiceImpl;
import com.ss.android.ugc.aweme.tools.external.changeban.FeedBottomChangBanMusicModule;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;

/* loaded from: classes22.dex */
public final class FeedBottomChangBanMusicModule extends FeedBottomBaseModule {
    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "FeedBottomChangBanMusicModule";
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.uimodule.FeedBottomBaseModule, com.ss.android.ugc.aweme.feed.quick.uimodule.entry.FeedEntryModule
    public final DisplayStatus LJIL() {
        return DisplayStatus.MASTER_STATE;
    }

    public FeedBottomChangBanMusicModule() {
        super((Object) null);
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.uimodule.FeedBottomBaseModule, com.ss.android.ugc.aweme.feed.quick.uimodule.entry.FeedEntryModule
    public final String LJJII() {
        return BottomBarName.REVIEW_STATUS_PROHIBITED.getNameValue();
    }

    @Override // X.InterfaceC792730UwW
    public final int priority() {
        C21577819Px.LIZ.getClass();
        return C21577819Px.LJJIIZI;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        if (C427410Gie.LIZ()) {
            return new FeedBottomBasePresenter() { // from class: X.0l3v
                @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedBottomBasePresenter
                public final int LJJJJZ() {
                    return R.color.__res_0x7f060095;
                }

                @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedBottomBasePresenter
                public final void LJJJLL() {
                }

                @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedBottomBasePresenter, com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter
                public final void LJJJJ() {
                    super.LJJJJ();
                    EventBusWrapper.unregister(this);
                }

                @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedBottomBasePresenter
                public final void LJJL() {
                    String str;
                    String aid;
                    Aweme awemeLJJIJLIJ = LJJIJLIJ();
                    if (awemeLJJIJLIJ != null && awemeLJJIJLIJ.getMusicEditStatus() == 2) {
                        str = "replacing";
                    } else {
                        str = "not_replaced";
                    }
                    EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                    eventMapBuilderNewBuilder.appendParam("enter_from", this.h);
                    eventMapBuilderNewBuilder.appendParam("replace_music_status", str);
                    Aweme awemeLJJIJLIJ2 = LJJIJLIJ();
                    if (awemeLJJIJLIJ2 != null) {
                        aid = awemeLJJIJLIJ2.getAid();
                    } else {
                        aid = null;
                    }
                    eventMapBuilderNewBuilder.appendParam("group_id", aid);
                    eventMapBuilderNewBuilder.appendParam("enter_from", this.h);
                    TrackerAttributionWrapper.mobClickHelperOnEventV3("replace_bar_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.tools.external.changeban.FeedBottomChangeBanMusicPresenter", "com.ss.android.ugc.aweme.tools.external.changeban.FeedBottomChangeBanMusicPresenter", "mobShowRealImpl", "()V", "0");
                }

                @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedBottomBasePresenter
                public final void LJJLIIIIJ(View view) {
                    Aweme awemeLJJIJLIJ = LJJIJLIJ();
                    if (awemeLJJIJLIJ != null && awemeLJJIJLIJ.getMusicEditStatus() == 2) {
                        return;
                    }
                    Aweme awemeLJJIJLIJ2 = LJJIJLIJ();
                    if (awemeLJJIJLIJ2 == null || !awemeLJJIJLIJ2.isNoRightAndShouldTell()) {
                        C1347650l44 c1347650l44 = C1347650l44.LIZ;
                        Aweme awemeLJJIJLIJ3 = LJJIJLIJ();
                        c1347650l44.getClass();
                        if (!C1347650l44.LIZJ(awemeLJJIJLIJ3)) {
                            return;
                        }
                    }
                    IMainService iMainServiceCreateIMainServicebyMonsterPlugin = MainServiceImpl.createIMainServicebyMonsterPlugin(false);
                    Aweme awemeLJJIJLIJ4 = LJJIJLIJ();
                    FragmentActivity fragmentActivityActivity = getQContext().activity();
                    Intrinsics.checkNotNull(fragmentActivityActivity, "null cannot be cast to non-null type android.app.Activity");
                    iMainServiceCreateIMainServicebyMonsterPlugin.changeBanMusic(awemeLJJIJLIJ4, fragmentActivityActivity, true ^ Intrinsics.areEqual(LJJIZ().LJJ().getEnterFrom(), "replace_music"), "click_bar");
                }

                @Subscribe
                public final void onMusicEditStatusChangeEvent(C0LTH event) {
                    String aid;
                    Aweme awemeLJJIJLIJ;
                    Intrinsics.checkNotNullParameter(event, "event");
                    String str = event.LIZ;
                    Aweme awemeLJJIJLIJ2 = LJJIJLIJ();
                    if (awemeLJJIJLIJ2 != null) {
                        aid = awemeLJJIJLIJ2.getAid();
                    } else {
                        aid = null;
                    }
                    if (Intrinsics.areEqual(str, aid)) {
                        if (event.LIZIZ == MusicEditStatus.EDITING.getValue()) {
                            getQuery().LJIIJ(R.id.kk0).LJJII(R.string.__res_0x7f110bfd);
                            getQuery().LJIIJ(R.id.z0k).LJJIJLIJ(8);
                            getQuery().LJIIJ(R.id._0lt_res_0x7f0aad41).LJJIJLIJ(8);
                        } else {
                            if (event.LIZIZ != MusicEditStatus.REFRESH.getValue() || (awemeLJJIJLIJ = LJJIJLIJ()) == null || awemeLJJIJLIJ.isNoRightAndShouldTell()) {
                                return;
                            }
                            C1347650l44 c1347650l44 = C1347650l44.LIZ;
                            Aweme awemeLJJIJLIJ3 = LJJIJLIJ();
                            c1347650l44.getClass();
                            if (C1347650l44.LIZJ(awemeLJJIJLIJ3)) {
                                return;
                            }
                            getQContext().getUiManager().setVisibility(FeedBottomChangBanMusicModule.class, 8);
                        }
                    }
                }

                @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedBottomBasePresenter, com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter
                public final void LJJJIL(View view, QModel qModel) {
                    Intrinsics.checkNotNullParameter(view, "view");
                    Aweme awemeLJJIJLIJ = LJJIJLIJ();
                    if (awemeLJJIJLIJ == null) {
                        return;
                    }
                    super.LJJJIL(view, qModel);
                    getQuery().LJIIJ(R.id.kj8).LJJIJLIJ(8);
                    getQuery().LJIIJ(R.id.z0k).LJIILIIL(R.drawable.__res_0x7f0813e6);
                    getQuery().LJIIJ(R.id._0lt_res_0x7f0aad41).LJFF(new View.OnClickListener() { // from class: X.04oM
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view2) {
                            ViewEventTracker.onViewClick(view2);
                            if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                                LIZ(this, view2);
                            } else {
                                OperateMonitor.onClick(view2, ViewOnClickListenerC1251904oM.class.getName());
                                LIZ(this, view2);
                            }
                        }

                        public static void LIZ(ViewOnClickListenerC1251904oM viewOnClickListenerC1251904oM, View view2) {
                            String simpleName;
                            viewOnClickListenerC1251904oM.getClass();
                            DuxToast.showText(AppContextManager.INSTANCE.getApplicationContext(), R.string.__res_0x7f1119d8);
                            try {
                                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                    String strLIZ = v2.LIZ();
                                    StringBuilder sb = new StringBuilder();
                                    sb.append(System.currentTimeMillis());
                                    sb.append(",2,");
                                    sb.append(viewOnClickListenerC1251904oM.toString());
                                    sb.append(',');
                                    if (view2 == null) {
                                        simpleName = null;
                                    } else {
                                        simpleName = view2.getClass().getSimpleName();
                                    }
                                    sb.append(simpleName);
                                    sb.append(',');
                                    sb.append(strLIZ);
                                    C0XNL.LIZJ.LIZ(sb.toString());
                                }
                            } catch (Exception e) {
                                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.ext.changeban.FeedBottomChangeBanMusicPresenter$onAsyncBind$1", "com_ss_android_ugc_aweme_tools_external_changeban_FeedBottomChangeBanMusicPresenter$onAsyncBind$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                            }
                        }
                    });
                    if (awemeLJJIJLIJ.getMusicEditStatus() == 2) {
                        getQuery().LJIIJ(R.id.kk0).LJJII(R.string.__res_0x7f110bfd);
                        getQuery().LJIIJ(R.id.z0k).LJJIJLIJ(8);
                        getQuery().LJIIJ(R.id._0lt_res_0x7f0aad41).LJJIJLIJ(8);
                    } else if (awemeLJJIJLIJ.isNoRightAndShouldTell()) {
                        getQuery().LJIIJ(R.id.kk0).LJJII(R.string.__res_0x7f110ad4);
                        getQuery().LJIIJ(R.id._0lt_res_0x7f0aad41).LJJIJLIJ(0);
                    } else {
                        C1347650l44.LIZ.getClass();
                        if (C1347650l44.LIZJ(awemeLJJIJLIJ)) {
                            getQuery().LJIIJ(R.id.kk0).LJJII(R.string.__res_0x7f110ad5);
                            getQuery().LJIIJ(R.id._0lt_res_0x7f0aad41).LJJIJLIJ(0);
                        }
                    }
                    EventBusWrapper.register(this);
                }
            };
        }
        return new C1347660l45();
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.uimodule.FeedBottomBaseModule
    public final int LJJIJIIJIL(Aweme aweme, VideoItemParams params, String eventType) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        Intrinsics.checkNotNullParameter(params, "params");
        if (C21629519e6.LJJJLL(aweme)) {
            return 8;
        }
        if (C427410Gie.LIZ()) {
            if (!Intrinsics.areEqual(eventType, "personal_homepage") && !ABManager.getInstance().getBooleanValue(true, "feed_disable_audio_offline_prohibited_bottom", 31744, false)) {
                C1347650l44.LIZ.getClass();
                if (C1347650l44.LIZ(aweme) && (aweme.isNoRightAndShouldTell() || C1347650l44.LIZJ(aweme) || aweme.getMusicEditStatus() == 2)) {
                    return 0;
                }
            }
            return 8;
        }
        C1347650l44.LIZ.getClass();
        if (!C1347650l44.LIZLLL(aweme, eventType) || aweme.isNoRightAndShouldTell()) {
            return 8;
        }
        return 0;
    }
}
