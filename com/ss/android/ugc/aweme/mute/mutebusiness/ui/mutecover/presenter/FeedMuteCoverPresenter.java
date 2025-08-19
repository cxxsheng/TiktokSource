package com.ss.android.ugc.aweme.mute.mutebusiness.ui.mutecover.presenter;

import X.C02JK;
import X.C0HU0;
import X.C0QX3;
import X.C1025120cfr;
import X.C1862190yRy;
import X.C2002107m4;
import X.C2249951Cv8;
import X.C501090JeC;
import X.C792950Uws;
import X.InterfaceC2250201CvX;
import Y.ACListenerS42S0100000_4;
import Y.AObjectS181S0100000_44;
import android.app.Activity;
import android.view.View;
import android.view.ViewParent;
import android.widget.FrameLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.popviewmanager.PopViewManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.experiment.FeedSelectLiveDataOptAB;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.quick.uimodule.music.FeedMusicHideMute;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.mute.api.IMuteModeChangeListener;
import com.ss.android.ugc.aweme.mute.api.MuteModeService;
import com.ss.android.ugc.aweme.mute.mutebusiness.experiment.MuteShowRemindOpt;
import com.ss.android.ugc.aweme.mute.mutebusiness.manager.MuteFunctionSwitchManager;
import com.ss.android.ugc.aweme.mute.mutebusiness.manager.MuteRemindManager;
import com.ss.android.ugc.aweme.mute.mutebusiness.ui.mutecover.presenter.FeedMuteCoverPresenter;
import com.ss.android.ugc.aweme.mute.mutebusiness.utils.MuteStoreUtils;
import com.ss.android.ugc.aweme.mute.mutecommon.MuteModeUtils;
import com.ss.android.ugc.aweme.pad_api.common.IPadCommonServiceDelegate;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import kotlin.jvm.internal.ALambdaS879S0100000_48;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* loaded from: classes44.dex */
public final class FeedMuteCoverPresenter extends FeedMuteCoverBasePresenter {
    public final InterfaceC2250201CvX D;
    public IMuteModeChangeListener E;

    @Override // com.ss.android.ugc.aweme.mute.mutebusiness.ui.mutecover.presenter.FeedMuteCoverBasePresenter
    public final boolean LJJJJI() {
        InterfaceC2250201CvX interfaceC2250201CvX = this.D;
        if (interfaceC2250201CvX != null) {
            interfaceC2250201CvX.LIZ();
        } else {
            MuteModeUtils muteModeUtils = MuteModeUtils.LIZ;
            if (MuteModeUtils.LJFF()) {
                if (this.v != 0) {
                    MuteRemindManager.a.getClass();
                    if (MuteRemindManager.b) {
                        return true;
                    }
                } else {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.mute.mutebusiness.ui.mutecover.presenter.FeedMuteCoverBasePresenter, X.C1348700l5l
    public final void LJJIZ() {
        super.LJJIZ();
        MuteModeService muteModeService = MuteModeService.LIZIZ;
        if (muteModeService.LIZLLL()) {
            getQuery().LJJ(new ALambdaS879S0100000_48(this, 365));
        }
        IMuteModeChangeListener iMuteModeChangeListener = this.E;
        if (iMuteModeChangeListener != null) {
            muteModeService.removeMuteStatusChangeListener(iMuteModeChangeListener);
        }
    }

    public static void LJJJLIIL() {
        boolean z;
        Object obj;
        if (C0HU0.LIZ && MuteFunctionSwitchManager.LIZ() && ABManager.getInstance().getBooleanValue(true, "mute_aweme_feed_button_show_toast_by_click", 31744, false)) {
            z = true;
        } else {
            z = false;
        }
        if (z && ((int) MuteStoreUtils.LIZ.getLong("key_mute_cancel_toast_show_times", 0L)) < 1) {
            PopViewManager.LIZ.getClass();
            DmtToast.makeNeutralToast(PopViewManager.LIZJ(), PopViewManager.LIZJ().getString(R.string.__res_0x7f11bbe2)).show();
            Keva keva = MuteStoreUtils.LIZ;
            keva.storeLong("key_mute_cancel_toast_show_times", keva.getLong("key_mute_cancel_toast_show_times", 0L) + 1);
            boolean zLIZ = C0QX3.LIZ(AppContextManager.INSTANCE.getApplicationContext());
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            if (zLIZ) {
                obj = ProfileManager.VERSION;
            } else {
                obj = 0;
            }
            eventMapBuilderNewBuilder.appendParam("is_accessibility_mode", obj);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("silence_toast_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.mute.mutebusiness.ui.mutecover.presenter.FeedMuteCoverPresenter", "com.ss.android.ugc.aweme.mute.mutebusiness.ui.mutecover.presenter.FeedMuteCoverPresenter", "silenceToastShowEvent", "()V", "0");
        }
    }

    @Override // com.ss.android.ugc.aweme.mute.mutebusiness.ui.mutecover.presenter.FeedMuteCoverBasePresenter
    public final void LJJJJIZL() {
        String aid;
        String aid2;
        MuteModeService muteModeService = MuteModeService.LIZIZ;
        boolean zLJIL = muteModeService.LJIL();
        MuteRemindManager.a.getClass();
        boolean z = C2249951Cv8.d;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("mute cover visible is ");
        sb.append(getQuery().LJIIJ(R.id.rvo).LJIIZILJ());
        sb.append(" for aweme: ");
        Aweme aweme = this.h;
        String aid3 = null;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        sb.append(aid);
        sb.append(", have mute experience: ");
        sb.append(muteModeService.LIZLLL());
        sb.append(", remind style: ");
        sb.append(this.v);
        sb.append(", is cold start: ");
        sb.append(zLJIL);
        sb.append(", is first aweme after hot launch: ");
        sb.append(z);
        sb.append(", presenter is ");
        sb.append(hashCode());
        sb.append(", ");
        C02JK.LIZIZ(StringBuilderCache.release(sb), new String[]{"a_log"});
        InterfaceC2250201CvX interfaceC2250201CvX = this.D;
        if (interfaceC2250201CvX != null) {
            interfaceC2250201CvX.LIZ();
            zLJIL = false;
            z = false;
        }
        getQuery().LJIIJ(R.id.rvr).LJFF(new ACListenerS42S0100000_4(this, 439));
        if (muteModeService.LIZLLL() && !zLJIL && !z) {
            if (this.v == 0) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("mute cover visible when init view for aweme: ");
                Aweme aweme2 = this.h;
                if (aweme2 != null) {
                    aid2 = aweme2.getAid();
                } else {
                    aid2 = null;
                }
                sb2.append(aid2);
                C02JK.LIZIZ(StringBuilderCache.release(sb2), new String[]{"a_log"});
                getQuery().LJIIJ(R.id.rvr).LJJIJLIJ(0);
                getQuery().LJIIJ(R.id.rvo).LJJIJLIJ(0);
                getQuery().LJIIJ(R.id.rvp).LJJIJLIJ(0);
                LJJJJ(true);
                getQuery().LJIIJ(R.id.rvo).LIZJ(1.0f);
                getQuery().LJIIJ(R.id.rvp).LIZJ(1.0f);
                this.v = 1;
            }
            if (this.v == 2) {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("mute cover visible when init view for aweme: ");
                Aweme aweme3 = this.h;
                if (aweme3 != null) {
                    aid3 = aweme3.getAid();
                }
                sb3.append(aid3);
                sb3.append(" and execute tighten up");
                C02JK.LIZIZ(StringBuilderCache.release(sb3), new String[]{"a_log"});
                LJJJJLL();
            }
        } else if (!muteModeService.LIZLLL()) {
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("mute cover invisible when init view for aweme: ");
            Aweme aweme4 = this.h;
            if (aweme4 != null) {
                aid3 = aweme4.getAid();
            }
            sb4.append(aid3);
            C02JK.LIZIZ(StringBuilderCache.release(sb4), new String[]{"a_log"});
            getQuery().LJIIJ(R.id.rvr).LJJIJLIJ(4);
            LJJJJ(false);
            getQuery().LJIIJ(R.id.rvo).LJJIJLIJ(4);
            getQuery().LJIIJ(R.id.rvp).LJJIJLIJ(4);
        }
        String eventType = this.g.getEventType();
        if (eventType != null && eventType.equals("homepage_hot") && ((Boolean) FeedMusicHideMute.LIZ.getValue()).booleanValue()) {
            final C1025120cfr c1025120cfr = this.g.feedItemFragment;
            IMuteModeChangeListener iMuteModeChangeListener = this.E;
            if (iMuteModeChangeListener == null) {
                iMuteModeChangeListener = new IMuteModeChangeListener() { // from class: X.1CvO
                    @Override // com.ss.android.ugc.aweme.mute.api.IMuteModeChangeListener
                    public final void onMuteModeStatusChanged(int i) {
                    }

                    @Override // com.ss.android.ugc.aweme.mute.api.IMuteModeChangeListener
                    public final void onMuteModeHearVoiceStatusChanged(boolean z2) {
                        FeedItemFragmentVM feedItemFragmentVM;
                        QLiveData<Boolean> qLiveData;
                        Boolean value;
                        IMuteModeChangeListener.DefaultImpls.onMuteModeHearVoiceStatusChanged(this, z2);
                        boolean z3 = false;
                        if ((c1025120cfr == null || (feedItemFragmentVM = this.a.w) == null || (qLiveData = feedItemFragmentVM.b) == null || (value = qLiveData.getValue()) == null || !value.booleanValue()) && z2) {
                            FeedMuteCoverPresenter feedMuteCoverPresenter = this.a;
                            if (C1350020l7t.LIZ(feedMuteCoverPresenter.h, feedMuteCoverPresenter.g)) {
                                z3 = true;
                            }
                        }
                        this.a.LJJJJZ(z3);
                    }
                };
                this.E = iMuteModeChangeListener;
            }
            muteModeService.addMuteStatusChangeListener(iMuteModeChangeListener);
        } else {
            String eventType2 = this.g.getEventType();
            IPadCommonServiceDelegate iPadCommonServiceDelegate = IPadCommonServiceDelegate.INSTANCE;
            if (iPadCommonServiceDelegate.LJII() && Intrinsics.areEqual(eventType2, "homepage_pad_kids") && iPadCommonServiceDelegate.LJII()) {
                IMuteModeChangeListener iMuteModeChangeListener2 = this.E;
                if (iMuteModeChangeListener2 == null) {
                    iMuteModeChangeListener2 = new IMuteModeChangeListener() { // from class: X.1CvV
                        @Override // com.ss.android.ugc.aweme.mute.api.IMuteModeChangeListener
                        public final void onMuteModeStatusChanged(int i) {
                        }

                        @Override // com.ss.android.ugc.aweme.mute.api.IMuteModeChangeListener
                        public final void onMuteModeHearVoiceStatusChanged(boolean z2) {
                            IMuteModeChangeListener.DefaultImpls.onMuteModeHearVoiceStatusChanged(this, z2);
                            this.a.LJJJJZ(z2);
                        }
                    };
                    this.E = iMuteModeChangeListener2;
                }
                muteModeService.addMuteStatusChangeListener(iMuteModeChangeListener2);
            }
        }
        InterfaceC2250201CvX interfaceC2250201CvX2 = this.D;
        if (interfaceC2250201CvX2 != null) {
            interfaceC2250201CvX2.LIZIZ(new C501090JeC(getQuery().LJIIJ(R.id.rvy).LJJIJIL(), (FrameLayout) getQuery().LJIIJ(R.id.rvx).LJJIJIL(), (FrameLayout) getQuery().LJIIJ(R.id.rvr).LJJIJIL()));
        }
    }

    @Override // com.ss.android.ugc.aweme.mute.mutebusiness.ui.mutecover.presenter.FeedMuteCoverBasePresenter
    public final void LJJJJLI(boolean z) {
        super.LJJJJLI(z);
        getQuery().LJIIJ(R.id.rvx).LJFF(new ACListenerS42S0100000_4(this, 440));
    }

    @Override // com.ss.android.ugc.aweme.mute.mutebusiness.ui.mutecover.presenter.FeedMuteCoverBasePresenter, X.C1348700l5l
    public final void LJJIJLIJ(Fragment fragment) {
        QLiveData<Boolean> qLiveData;
        QLiveData<Boolean> qLiveData2;
        super.LJJIJLIJ(fragment);
        if (fragment != null) {
            AObjectS181S0100000_44 aObjectS181S0100000_44 = new AObjectS181S0100000_44(this, 214);
            if (FeedSelectLiveDataOptAB.LIZ()) {
                FeedItemFragmentVM feedItemFragmentVM = this.w;
                if (feedItemFragmentVM != null && (qLiveData2 = feedItemFragmentVM.b) != null) {
                    qLiveData2.delayObserve(fragment, aObjectS181S0100000_44);
                    return;
                }
                return;
            }
            FeedItemFragmentVM feedItemFragmentVM2 = this.w;
            if (feedItemFragmentVM2 == null || (qLiveData = feedItemFragmentVM2.b) == null) {
                return;
            }
            C792950Uws.LIZIZ(qLiveData, fragment, this.f, aObjectS181S0100000_44);
        }
    }

    public final void LJJJJZ(boolean z) {
        View view;
        ViewParent parent;
        View view2;
        ViewParent parent2;
        View viewLJJIJL = getQuery().LJIIJ(R.id.rvr).LJJIJL();
        Object parent3 = null;
        if (z) {
            if (viewLJJIJL != null && (parent2 = viewLJJIJL.getParent()) != null) {
                parent3 = parent2.getParent();
            }
            if ((parent3 instanceof View) && (view2 = (View) parent3) != null) {
                view2.setVisibility(8);
                return;
            }
            return;
        }
        if (viewLJJIJL != null && (parent = viewLJJIJL.getParent()) != null) {
            parent3 = parent.getParent();
        }
        if (!(parent3 instanceof View) || (view = (View) parent3) == null) {
            return;
        }
        view.setVisibility(0);
    }

    @Subscribe(sticky = true, threadMode = ThreadMode.MAIN)
    public final void onMuteRemindEvent(C1862190yRy event) {
        QLiveData<String> qLiveData;
        FeedItemFragmentVM feedItemFragmentVM;
        QLiveData<String> qLiveData2;
        QLiveData<String> qLiveData3;
        QLiveData<String> qLiveData4;
        QLiveData<String> qLiveData5;
        C1025120cfr c1025120cfr;
        FragmentActivity activity;
        String aid;
        String simpleName;
        Intrinsics.checkNotNullParameter(event, "event");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("receive remind event showRemind: ");
        sb.append(event.LIZ);
        sb.append(", showAnimation: ");
        sb.append(event.LIZIZ);
        C02JK.LIZIZ(StringBuilderCache.release(sb), new String[]{"a_log"});
        boolean z = false;
        if (event.LIZ) {
            Activity topActivity = ActivityStack.getTopActivity();
            VideoItemParams videoItemParams = this.g;
            if (videoItemParams != null && (c1025120cfr = videoItemParams.feedItemFragment) != null && (activity = c1025120cfr.getActivity()) != null) {
                Aweme awemeAl1 = C2002107m4.al1(activity);
                if (awemeAl1 == null || (aid = awemeAl1.getAid()) == null) {
                    aid = "";
                }
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("currentActivity is ");
                String aid2 = null;
                if (topActivity != null) {
                    simpleName = topActivity.getClass().getSimpleName();
                } else {
                    simpleName = null;
                }
                sb2.append(simpleName);
                sb2.append(" and showing aweme id is ");
                sb2.append(aid);
                C02JK.LIZIZ(StringBuilderCache.release(sb2), new String[]{"a_log"});
                Aweme aweme = this.h;
                if (aweme != null) {
                    aid2 = aweme.getAid();
                }
                if (Intrinsics.areEqual(aid, aid2) && (topActivity == null || Intrinsics.areEqual(topActivity, activity))) {
                    z = true;
                }
            }
            if (event.LIZIZ) {
                if (z) {
                    FeedItemFragmentVM feedItemFragmentVM2 = this.w;
                    if (feedItemFragmentVM2 != null && (qLiveData5 = feedItemFragmentVM2.T4) != null) {
                        qLiveData5.postValue("fade_in");
                        return;
                    }
                    return;
                }
                FeedItemFragmentVM feedItemFragmentVM3 = this.w;
                if (feedItemFragmentVM3 == null || (qLiveData4 = feedItemFragmentVM3.T4) == null) {
                    return;
                }
                qLiveData4.postValue("show_mute_cover");
                return;
            }
            FeedItemFragmentVM feedItemFragmentVM4 = this.w;
            if (feedItemFragmentVM4 == null || (qLiveData3 = feedItemFragmentVM4.T4) == null) {
                return;
            }
            qLiveData3.postValue("show_mute_cover");
            return;
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("mute cancel for presenter: ");
        sb3.append(hashCode());
        sb3.append(" and remind style is ");
        sb3.append(this.v);
        ALog.i("mute_open_douyin", StringBuilderCache.release(sb3));
        int i = this.v;
        if (i != 0) {
            if (i != 1) {
                if (i != 2 || (feedItemFragmentVM = this.w) == null || (qLiveData2 = feedItemFragmentVM.T4) == null) {
                    return;
                }
                qLiveData2.postValue("fade_out_icon_and_text");
                return;
            }
            FeedItemFragmentVM feedItemFragmentVM5 = this.w;
            if (feedItemFragmentVM5 == null || (qLiveData = feedItemFragmentVM5.T4) == null) {
                return;
            }
            qLiveData.postValue("fade_out_single_icon");
            return;
        }
        getQuery().LJIIJ(R.id.rvr).LJJIJLIJ(4);
        if (((Boolean) MuteShowRemindOpt.LIZ.getValue()).booleanValue()) {
            getQuery().LJIIJ(R.id.rvx).LJJIJLIJ(4);
        }
        LJJJJ(false);
    }

    public FeedMuteCoverPresenter(boolean z, InterfaceC2250201CvX interfaceC2250201CvX) {
        super(z);
        this.D = interfaceC2250201CvX;
    }
}
