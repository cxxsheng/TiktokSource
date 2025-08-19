package com.ss.android.ugc.aweme.ad.adxexplain;

import X.C1048803wh;
import X.C1352190lBO;
import X.C146D;
import X.C1572530qum;
import X.C951700alR;
import X.InterfaceC944310aZW;
import Y.AObjectS168S0100000_31;
import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.keva.Keva;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ad.adxexplain.AdxExplainBannerComponent;
import com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent;
import com.ss.android.ugc.aweme.commercialize.depend.BottomSheetWebPageDependImpl;
import com.ss.android.ugc.aweme.commercialize.depend.IBottomSheetWebPageDepend;
import com.ss.android.ugc.aweme.commercialize.feed.AdFeedComponentEnum;
import com.ss.android.ugc.aweme.commercialize.model.AdDislikeModel;
import com.ss.android.ugc.aweme.commercialize.model.DislikeFreqControl;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QArchLiveData;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.HashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS853S0100000_22;
import kotlin.jvm.internal.ALambdaS862S0100000_31;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes26.dex */
public final class AdxExplainBannerComponent extends BaseAdFeedComponent {
    public C1048803wh A;
    public final Lazy B;
    public final Lazy C;
    public final AObjectS168S0100000_31 D;

    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent
    public final InterfaceC944310aZW LJJL() {
        return AdFeedComponentEnum.ADX_EXPLAIN_BANNER;
    }

    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent, com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher
    public final void LJJJJL() {
        QArchLiveData<Object> qArchLiveData;
        super.LJJJJL();
        C951700alR c951700alR = (C951700alR) this.C.getValue();
        if (c951700alR != null && (qArchLiveData = c951700alR.c) != null) {
            qArchLiveData.removeObserver(this.D);
        }
        C1048803wh c1048803wh = this.A;
        if (c1048803wh != null) {
            c1048803wh.setVisibility(8);
        }
    }

    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent, com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher
    public final void LJJJJLI() {
        QArchLiveData<Boolean> qArchLiveData;
        super.LJJJJLI();
        C1572530qum c1572530qum = (C1572530qum) this.B.getValue();
        if (c1572530qum != null && (qArchLiveData = c1572530qum.a) != null) {
            qArchLiveData.setValue(Boolean.FALSE);
        }
    }

    public final void LJJLIIIJJIZ() {
        HashMap map = new HashMap();
        map.put("enter_method", "banner");
        map.put("enter_from", "");
        TrackerAttributionWrapper.LIZJ("ads_explain_click", "com.ss.android.ugc.aweme.ad.adxexplain.AdxExplainBannerComponent", "com.ss.android.ugc.aweme.ad.adxexplain.AdxExplainBannerComponent", "logClick", "()V", "0", map);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v4, types: [X.03wh, android.view.View] */
    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent, com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher
    public final void LJJIJLIJ() {
        C951700alR c951700alR;
        QArchLiveData<Object> qArchLiveData;
        AwemeRawAd awemeRawAdLIZIZ;
        AdDislikeModel adDislikeModel;
        C1048803wh c1048803wh;
        super.LJJIJLIJ();
        C1048803wh c1048803wh2 = this.A;
        if (c1048803wh2 != null) {
            c1048803wh2.setVisibility(8);
        }
        if (this.A == null) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a.getRootView(), R.id.b3i);
            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "null cannot be cast to non-null type android.widget.FrameLayout");
            final Context context = this.a.getContext();
            ?? r1 = new FrameLayout(context) { // from class: X.03wh
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(context, null, 0);
                    Intrinsics.checkNotNullParameter(context, "context");
                    View.inflate(context, R.layout.__res_0x7f0d1d99, this);
                }

                @Override // android.view.View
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
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ad.adx4.AdxExplainBanner", "com_ss_android_ugc_aweme_ad_adxexplain_AdxExplainBanner_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
                        }
                        return zBooleanValue;
                    }
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
                }
            };
            this.A = r1;
            ((ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById).addView(r1);
        }
        Aweme aweme = this.a.getAweme();
        if (aweme != null && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) != null && (adDislikeModel = awemeRawAdLIZIZ.getAdDislikeModel()) != null) {
            final int styleType = adDislikeModel.getStyleType();
            final String bannerUrl = adDislikeModel.getBannerUrl();
            if (bannerUrl != null && (c1048803wh = this.A) != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c1048803wh, new View.OnClickListener() { // from class: X.0qRX
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        ViewEventTracker.onViewClick(view);
                        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                            LIZ(this, view);
                        } else {
                            OperateMonitor.onClick(view, ViewOnClickListenerC1554400qRX.class.getName());
                            LIZ(this, view);
                        }
                    }

                    public static void LIZ(ViewOnClickListenerC1554400qRX viewOnClickListenerC1554400qRX, View view) {
                        FragmentActivity activity;
                        Aweme aweme2;
                        String simpleName;
                        int i = styleType;
                        try {
                            if (i != 1) {
                                if (i == 2) {
                                    AdxExplainBannerComponent adxExplainBannerComponent = this;
                                    String str = bannerUrl;
                                    adxExplainBannerComponent.getClass();
                                    IBottomSheetWebPageDepend iBottomSheetWebPageDependLIZ = BottomSheetWebPageDependImpl.LIZ();
                                    if (iBottomSheetWebPageDependLIZ != null) {
                                        iBottomSheetWebPageDependLIZ.LIZIZ(adxExplainBannerComponent.a.getContext(), str);
                                    }
                                    this.LJJLIIIJJIZ();
                                }
                            } else {
                                Fragment fragment = this.a.getFragment();
                                if (fragment != null && (activity = fragment.getActivity()) != null && (aweme2 = this.a.getAweme()) != null) {
                                    IBottomSheetWebPageDepend iBottomSheetWebPageDependLIZ2 = BottomSheetWebPageDependImpl.LIZ();
                                    if (iBottomSheetWebPageDependLIZ2 != null) {
                                        iBottomSheetWebPageDependLIZ2.LIZLLL(activity, aweme2, bannerUrl);
                                    }
                                    this.LJJLIIIJJIZ();
                                }
                                if (!ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                    String strLIZ = v2.LIZ();
                                    StringBuilder sb = new StringBuilder();
                                    sb.append(System.currentTimeMillis());
                                    sb.append(",2,");
                                    sb.append(viewOnClickListenerC1554400qRX.toString());
                                    sb.append(',');
                                    if (view == null) {
                                        simpleName = null;
                                    } else {
                                        simpleName = view.getClass().getSimpleName();
                                    }
                                    sb.append(simpleName);
                                    sb.append(',');
                                    sb.append(strLIZ);
                                    C0XNL.LIZJ.LIZ(sb.toString());
                                    return;
                                }
                                return;
                            }
                            if (!ReplayContext.LJFF.LIZIZ) {
                                return;
                            } else {
                                return;
                            }
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ad.adx4.AdxExplainBannerComponent$initListener$1", "com_ss_android_ugc_aweme_ad_adxexplain_AdxExplainBannerComponent$initListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                            return;
                        }
                        if (C1352190lBO.LIZJ == -1) {
                            C1352190lBO.LIZJ = C1352190lBO.LIZ.getInt("adx_explain_banner_click", 0);
                        }
                        int i2 = C1352190lBO.LIZJ + 1;
                        C1352190lBO.LIZJ = i2;
                        C1352190lBO.LIZ.storeInt("adx_explain_banner_click", i2);
                    }
                });
            }
        }
        Fragment fragment = this.a.getFragment();
        if (fragment != null && (c951700alR = (C951700alR) this.C.getValue()) != null && (qArchLiveData = c951700alR.c) != null) {
            qArchLiveData.observe(fragment, this.D);
        }
    }

    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent, com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher
    public final void LJJJJJL() throws JSONException {
        AwemeRawAd awemeRawAdLIZIZ;
        AdDislikeModel adDislikeModel;
        AwemeRawAd awemeRawAdLIZIZ2;
        AdDislikeModel adDislikeModel2;
        String advName;
        JSONObject jSONObjectLIZ;
        QArchLiveData<Boolean> qArchLiveData;
        JSONObject jSONObjectLIZ2;
        super.LJJJJJL();
        C1048803wh c1048803wh = this.A;
        if (c1048803wh != null) {
            c1048803wh.setVisibility(8);
        }
        Aweme aweme = this.a.getAweme();
        if (aweme != null && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) != null && (adDislikeModel = awemeRawAdLIZIZ.getAdDislikeModel()) != null) {
            DislikeFreqControl freqControl = adDislikeModel.getFreqControl();
            if (freqControl != null) {
                Keva keva = C1352190lBO.LIZ;
                long jCurrentTimeMillis = System.currentTimeMillis();
                if (C1352190lBO.LJ == -1) {
                    C1352190lBO.LJ = C1352190lBO.LIZ.getLong("adx_explain_cycle_start_time", 0L);
                }
                if ((jCurrentTimeMillis - C1352190lBO.LJ) / 86400000 >= freqControl.getDuration()) {
                    C1352190lBO.LJ = jCurrentTimeMillis;
                    Keva keva2 = C1352190lBO.LIZ;
                    keva2.storeLong("adx_explain_cycle_start_time", jCurrentTimeMillis);
                    C1352190lBO.LIZIZ = 0;
                    keva2.storeInt("adx_explain_banner_show", 0);
                    C1352190lBO.LIZJ = 0;
                    keva2.storeInt("adx_explain_banner_click", 0);
                    C1352190lBO.LIZLLL = new JSONObject();
                }
                if (C1352190lBO.LIZIZ == -1) {
                    C1352190lBO.LIZIZ = C1352190lBO.LIZ.getInt("adx_explain_banner_show", 0);
                }
                if (C1352190lBO.LIZIZ < freqControl.getTimeFreq()) {
                    if (C1352190lBO.LIZJ == -1) {
                        C1352190lBO.LIZJ = C1352190lBO.LIZ.getInt("adx_explain_banner_click", 0);
                    }
                    if (C1352190lBO.LIZJ < freqControl.getUserFreq()) {
                        if (freqControl.getAdvName() != null && (jSONObjectLIZ2 = C1352190lBO.LIZ()) != null && jSONObjectLIZ2.optInt(freqControl.getAdvName(), 0) >= freqControl.getCustomerFreq()) {
                            return;
                        }
                    } else {
                        return;
                    }
                } else {
                    return;
                }
            }
            C1048803wh c1048803wh2 = this.A;
            if (c1048803wh2 != null) {
                c1048803wh2.setVisibility(0);
            }
            C1572530qum c1572530qum = (C1572530qum) this.B.getValue();
            if (c1572530qum != null && (qArchLiveData = c1572530qum.a) != null) {
                qArchLiveData.setValue(Boolean.TRUE);
            }
            Aweme aweme2 = this.a.getAweme();
            if (aweme2 == null || (awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(aweme2)) == null || (adDislikeModel2 = awemeRawAdLIZIZ2.getAdDislikeModel()) == null) {
                return;
            }
            DislikeFreqControl freqControl2 = adDislikeModel2.getFreqControl();
            if (C1352190lBO.LIZIZ == -1) {
                C1352190lBO.LIZIZ = C1352190lBO.LIZ.getInt("adx_explain_banner_show", 0);
            }
            int i = C1352190lBO.LIZIZ + 1;
            C1352190lBO.LIZIZ = i;
            Keva keva3 = C1352190lBO.LIZ;
            keva3.storeInt("adx_explain_banner_show", i);
            if (freqControl2 != null && (advName = freqControl2.getAdvName()) != null && (jSONObjectLIZ = C1352190lBO.LIZ()) != null) {
                int iOptInt = jSONObjectLIZ.optInt(advName, 0);
                JSONObject jSONObjectLIZ3 = C1352190lBO.LIZ();
                if (jSONObjectLIZ3 != null) {
                    jSONObjectLIZ3.put(advName, iOptInt + 1);
                }
                keva3.storeString("adx_explain_banner_dsp_show", String.valueOf(C1352190lBO.LIZ()));
            }
            HashMap map = new HashMap();
            map.put("enter_from", "");
            TrackerAttributionWrapper.LIZJ("adx_banner_show", "com.ss.android.ugc.aweme.ad.adxexplain.AdxExplainBannerComponent", "com.ss.android.ugc.aweme.ad.adxexplain.AdxExplainBannerComponent", "logShow", "()V", "0", map);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AdxExplainBannerComponent(C146D provider) {
        super(provider);
        Intrinsics.checkNotNullParameter(provider, "provider");
        this.B = LazyKt__LazyJVMKt.lazy(new ALambdaS862S0100000_31(provider, 259));
        this.C = LazyKt__LazyJVMKt.lazy(new ALambdaS853S0100000_22(provider, 614));
        this.D = new AObjectS168S0100000_31(this, 4);
    }
}
