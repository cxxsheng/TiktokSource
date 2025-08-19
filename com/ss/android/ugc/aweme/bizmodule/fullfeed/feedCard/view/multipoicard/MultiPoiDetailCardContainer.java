package com.ss.android.ugc.aweme.bizmodule.fullfeed.feedCard.view.multipoicard;

import X.C08Q5;
import X.C09E0;
import X.C0G4G;
import X.C0XNL;
import X.C1002310c54;
import X.C1004020c7p;
import X.C1004030c7q;
import X.C1010130cHg;
import X.C547560LSt;
import X.InterfaceC1010170cHk;
import Y.ACListenerS42S0100000_4;
import android.animation.Animator;
import android.animation.AnimatorSet;
import android.content.Context;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.commerce.base.view.ViewKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.bizmodule.fullfeed.feedCard.module.NearbyMultiPoiCardBgStyleHelper;
import com.ss.android.ugc.aweme.bizmodule.fullfeed.feedCard.module.NearbyMultiPoiDetailCardModulePresenter;
import com.ss.android.ugc.aweme.bizmodule.fullfeed.feedCard.statistic.MultiCardRecorder;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyLifeCardStruct;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyLifeCardType;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyMultiPoiDetailCard;
import com.ss.android.ugc.aweme.feed.model.poi.NearbyPoiCardRecommendText;
import com.ss.android.ugc.aweme.feed.model.poi.ServiceIconStruct;
import com.ss.android.ugc.aweme.feed.model.poi.SimplePoiInfoStruct;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.location.SimpleLocationHelper;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import defpackage.v2;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.ALambdaS835S0100000_4;
import kotlin.jvm.internal.ALambdaS854S0100000_23;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class MultiPoiDetailCardContainer extends FrameLayout implements InterfaceC1010170cHk, C08Q5 {
    public MultiPoiDetailList a;
    public ViewGroup b;
    public MultiPoiDetailBtn c;
    public NearbyMultiPoiDetailCard d;
    public C08Q5 e;
    public List<? extends SimplePoiInfoStruct> f;
    public Aweme g;
    public final Lazy h;
    public final Lazy i;

    private final Animator getMShowAnimator() {
        return (Animator) this.h.getValue();
    }

    private final Animator getMShowSeeMoreBtnAnimator() {
        return (Animator) this.i.getValue();
    }

    public final void LIZJ() {
        if (!getMShowAnimator().isStarted()) {
            getMShowAnimator().start();
        }
    }

    public final void LIZLLL() {
        MultiPoiDetailList multiPoiDetailList = this.a;
        if (multiPoiDetailList != null) {
            Iterator it = ((ArrayList) multiPoiDetailList.d).iterator();
            while (it.hasNext()) {
                AnimatorSet animatorSet = (AnimatorSet) it.next();
                if (!animatorSet.isStarted()) {
                    animatorSet.start();
                }
            }
        }
        Animator mShowSeeMoreBtnAnimator = getMShowSeeMoreBtnAnimator();
        if (mShowSeeMoreBtnAnimator != null && !mShowSeeMoreBtnAnimator.isStarted()) {
            MultiPoiDetailBtn multiPoiDetailBtn = this.c;
            if (multiPoiDetailBtn != null) {
                multiPoiDetailBtn.setVisibility(4);
            }
            Animator mShowSeeMoreBtnAnimator2 = getMShowSeeMoreBtnAnimator();
            if (mShowSeeMoreBtnAnimator2 != null) {
                mShowSeeMoreBtnAnimator2.start();
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        Animator mShowSeeMoreBtnAnimator;
        super.onDetachedFromWindow();
        if (getMShowAnimator().isStarted()) {
            getMShowAnimator().cancel();
        }
        Animator mShowSeeMoreBtnAnimator2 = getMShowSeeMoreBtnAnimator();
        if (mShowSeeMoreBtnAnimator2 != null && mShowSeeMoreBtnAnimator2.isStarted() && (mShowSeeMoreBtnAnimator = getMShowSeeMoreBtnAnimator()) != null) {
            mShowSeeMoreBtnAnimator.cancel();
        }
    }

    @Override // android.view.View
    public final void onFinishInflate() {
        super.onFinishInflate();
        this.a = (MultiPoiDetailList) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.wmi);
        this.b = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.ax__res_0x7f0a0a61);
        MultiPoiDetailBtn multiPoiDetailBtn = (MultiPoiDetailBtn) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.cns);
        this.c = multiPoiDetailBtn;
        if (multiPoiDetailBtn != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(multiPoiDetailBtn, new ACListenerS42S0100000_4(this, 152));
        }
        MultiPoiDetailBtn multiPoiDetailBtn2 = this.c;
        if (multiPoiDetailBtn2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnLongClickListener(multiPoiDetailBtn2, new View.OnLongClickListener() { // from class: X.08Q4
                @Override // android.view.View.OnLongClickListener
                public final boolean onLongClick(View view) {
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        return LIZ(this, view);
                    }
                    OperateMonitor.onLongClick(view, C08Q4.class.getName());
                    return LIZ(this, view);
                }

                public static boolean LIZ(C08Q4 c08q4, View view) {
                    String simpleName;
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ = v2.LIZ();
                            StringBuilder sb = new StringBuilder();
                            sb.append(System.currentTimeMillis());
                            sb.append(",3,");
                            sb.append(c08q4.toString());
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
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bi.fu.fee3.v.mul60.MultiPoiDetailCardContainer$setClickListener$2", "com_ss_android_ugc_aweme_bizmodule_fullfeed_feedCard_view_multipoicard_MultiPoiDetailCardContainer$setClickListener$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onLongClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                    C08Q5 c08q5 = c08q4.a.e;
                    if (c08q5 != null) {
                        c08q5.LLLLLJIL(1, 0, null);
                    }
                    if (Boolean.TRUE != null) {
                        return true;
                    }
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
                }
            });
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnLongClickListener(this, new View.OnLongClickListener() { // from class: X.08Q6
            @Override // android.view.View.OnLongClickListener
            public final boolean onLongClick(View view) {
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    return LIZ(this, view);
                }
                OperateMonitor.onLongClick(view, C08Q6.class.getName());
                return LIZ(this, view);
            }

            public static boolean LIZ(C08Q6 c08q6, View view) {
                String simpleName;
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",3,");
                        sb.append(c08q6.toString());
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
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bi.fu.fee3.v.mul60.MultiPoiDetailCardContainer$setClickListener$3", "com_ss_android_ugc_aweme_bizmodule_fullfeed_feedCard_view_multipoicard_MultiPoiDetailCardContainer$setClickListener$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onLongClick", "java/lang/Exception", ProfileManager.VERSION);
                }
                C08Q5 c08q5 = c08q6.a.e;
                if (c08q5 != null) {
                    c08q5.LLLLLJIL(1, -1, null);
                }
                if (Boolean.TRUE != null) {
                    return true;
                }
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
            }
        });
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bi.fu.fee3.v.mul60.mul61", "com_ss_android_ugc_aweme_bizmodule_fullfeed_feedCard_view_multipoicard_MultiPoiDetailCardContainer_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MultiPoiDetailCardContainer(Context context, AttributeSet attributeSet) throws Throwable {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.f = CollectionsKt__CollectionsKt.emptyList();
        this.h = LazyKt__LazyJVMKt.lazy(new ALambdaS835S0100000_4(this, 145));
        this.i = LazyKt__LazyJVMKt.lazy(new ALambdaS854S0100000_23(this, 287));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d26d5, this, true);
    }

    @Override // X.InterfaceC1010170cHk
    public final void LIZ(int i, int i2) {
        int iDip2Px;
        float fDip2Px;
        int i3;
        ViewGroup viewGroup;
        List<View> children;
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            if (i != 0) {
                if (i != 1) {
                    if (i == 2) {
                        Lazy lazy = NearbyMultiPoiCardBgStyleHelper.LIZ;
                        if (NearbyMultiPoiCardBgStyleHelper.LJIIIIZZ(Integer.valueOf(i2))) {
                            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                            marginLayoutParams.setMarginEnd((int) UIUtils.dip2Px(getContext(), 0.0f));
                            marginLayoutParams.topMargin = (int) UIUtils.dip2Px(getContext(), 0.0f);
                        } else if (NearbyMultiPoiCardBgStyleHelper.LJIIIZ(Integer.valueOf(i2))) {
                            ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams;
                            marginLayoutParams2.setMarginEnd((int) UIUtils.dip2Px(getContext(), 0.0f));
                            marginLayoutParams2.topMargin = (int) UIUtils.dip2Px(getContext(), 0.0f);
                        } else {
                            ViewGroup.MarginLayoutParams marginLayoutParams3 = (ViewGroup.MarginLayoutParams) layoutParams;
                            marginLayoutParams3.setMarginEnd((int) UIUtils.dip2Px(getContext(), 16.0f));
                            marginLayoutParams3.topMargin = (int) UIUtils.dip2Px(getContext(), 12.0f);
                        }
                    }
                } else {
                    Lazy lazy2 = NearbyMultiPoiCardBgStyleHelper.LIZ;
                    if (NearbyMultiPoiCardBgStyleHelper.LJIIIIZZ(Integer.valueOf(i2))) {
                        ViewGroup.MarginLayoutParams marginLayoutParams4 = (ViewGroup.MarginLayoutParams) layoutParams;
                        marginLayoutParams4.setMarginEnd((int) UIUtils.dip2Px(getContext(), 0.0f));
                        marginLayoutParams4.topMargin = (int) UIUtils.dip2Px(getContext(), 0.0f);
                    } else if (NearbyMultiPoiCardBgStyleHelper.LJIIIZ(Integer.valueOf(i2))) {
                        ViewGroup.MarginLayoutParams marginLayoutParams5 = (ViewGroup.MarginLayoutParams) layoutParams;
                        marginLayoutParams5.setMarginEnd((int) UIUtils.dip2Px(getContext(), 0.0f));
                        marginLayoutParams5.topMargin = (int) UIUtils.dip2Px(getContext(), 0.0f);
                    } else {
                        ViewGroup.MarginLayoutParams marginLayoutParams6 = (ViewGroup.MarginLayoutParams) layoutParams;
                        marginLayoutParams6.setMarginEnd((int) UIUtils.dip2Px(getContext(), 20.0f));
                        marginLayoutParams6.topMargin = (int) UIUtils.dip2Px(getContext(), 12.0f);
                    }
                }
            } else {
                Lazy lazy3 = NearbyMultiPoiCardBgStyleHelper.LIZ;
                if (NearbyMultiPoiCardBgStyleHelper.LJIIIIZZ(Integer.valueOf(i2))) {
                    ViewGroup.MarginLayoutParams marginLayoutParams7 = (ViewGroup.MarginLayoutParams) layoutParams;
                    marginLayoutParams7.setMarginEnd((int) UIUtils.dip2Px(getContext(), 0.0f));
                    marginLayoutParams7.topMargin = (int) UIUtils.dip2Px(getContext(), 0.0f);
                } else if (NearbyMultiPoiCardBgStyleHelper.LJIIIZ(Integer.valueOf(i2))) {
                    ViewGroup.MarginLayoutParams marginLayoutParams8 = (ViewGroup.MarginLayoutParams) layoutParams;
                    marginLayoutParams8.setMarginEnd((int) UIUtils.dip2Px(getContext(), 0.0f));
                    marginLayoutParams8.topMargin = (int) UIUtils.dip2Px(getContext(), 0.0f);
                } else {
                    ViewGroup.MarginLayoutParams marginLayoutParams9 = (ViewGroup.MarginLayoutParams) layoutParams;
                    marginLayoutParams9.setMarginEnd((int) UIUtils.dip2Px(getContext(), 20.0f));
                    marginLayoutParams9.topMargin = (int) UIUtils.dip2Px(getContext(), 20.0f);
                }
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this, layoutParams);
        }
        if (i != 0 && i != 1) {
            if (i != 2) {
                i3 = 0;
                iDip2Px = 0;
                setPadding(iDip2Px, 0, i3, 0);
                viewGroup = this.b;
                if (viewGroup == null && (children = ViewKt.getChildren(viewGroup)) != null) {
                    for (KeyEvent.Callback callback : children) {
                        if (callback instanceof InterfaceC1010170cHk) {
                            ((InterfaceC1010170cHk) callback).LIZ(i, i2);
                        }
                    }
                    return;
                }
            }
            Lazy lazy4 = NearbyMultiPoiCardBgStyleHelper.LIZ;
            if (NearbyMultiPoiCardBgStyleHelper.LJIIIIZZ(Integer.valueOf(i2))) {
                iDip2Px = (int) UIUtils.dip2Px(getContext(), 24.0f);
                fDip2Px = UIUtils.dip2Px(getContext(), 24.0f);
            } else if (NearbyMultiPoiCardBgStyleHelper.LJIIIZ(Integer.valueOf(i2))) {
                iDip2Px = (int) UIUtils.dip2Px(getContext(), 28.0f);
                fDip2Px = UIUtils.dip2Px(getContext(), 28.0f);
            } else {
                iDip2Px = (int) UIUtils.dip2Px(getContext(), 16.0f);
                fDip2Px = UIUtils.dip2Px(getContext(), 12.0f);
            }
        } else {
            Lazy lazy5 = NearbyMultiPoiCardBgStyleHelper.LIZ;
            if (NearbyMultiPoiCardBgStyleHelper.LJIIIIZZ(Integer.valueOf(i2))) {
                iDip2Px = (int) UIUtils.dip2Px(getContext(), 28.0f);
                fDip2Px = UIUtils.dip2Px(getContext(), 28.0f);
            } else if (NearbyMultiPoiCardBgStyleHelper.LJIIIZ(Integer.valueOf(i2))) {
                iDip2Px = (int) UIUtils.dip2Px(getContext(), 32.0f);
                fDip2Px = UIUtils.dip2Px(getContext(), 32.0f);
            } else {
                iDip2Px = (int) UIUtils.dip2Px(getContext(), 24.0f);
                fDip2Px = UIUtils.dip2Px(getContext(), 16.0f);
            }
        }
        i3 = (int) fDip2Px;
        setPadding(iDip2Px, 0, i3, 0);
        viewGroup = this.b;
        if (viewGroup == null) {
        }
    }

    public final void LIZIZ(int i, SimplePoiInfoStruct simplePoiInfoStruct, boolean z) {
        String poiCardId;
        String str;
        String distance;
        boolean z2;
        String str2;
        NearbyLifeCardStruct nearbyLifeCardStruct;
        if (this.d != null && simplePoiInfoStruct != null) {
            HashMap map = new HashMap();
            NearbyMultiPoiDetailCard nearbyMultiPoiDetailCard = this.d;
            Integer numValueOf = null;
            if (nearbyMultiPoiDetailCard != null) {
                poiCardId = nearbyMultiPoiDetailCard.getPoiCardId();
            } else {
                poiCardId = null;
            }
            map.put("poi_card_id", poiCardId);
            if (z) {
                str = "show";
            } else {
                str = "click";
            }
            map.put("operation_type", str);
            map.put("card_index", String.valueOf(i));
            map.put("poi_id", simplePoiInfoStruct.getPoiId());
            map.put("poi_backend_type", simplePoiInfoStruct.getPoiBackendType());
            map.put("poi_device_samecity", C547560LSt.LIZ(Boolean.valueOf(C1010130cHg.LIZ(simplePoiInfoStruct.getCityCode()))));
            if (!SimpleLocationHelper.Companion.isLocationEnabled()) {
                distance = GeckoXAdapter.INVALID_BUCKET_ID;
            } else {
                String distance2 = simplePoiInfoStruct.getDistance();
                if (distance2 != null && distance2.length() != 0) {
                    distance = simplePoiInfoStruct.getDistance();
                } else {
                    distance = "-2";
                }
            }
            map.put("poi_device_distance_m", distance);
            ServiceIconStruct serviceIcon = simplePoiInfoStruct.getServiceIcon();
            if (serviceIcon != null && ServiceIconTypeEnum.Groupon.getCode() == serviceIcon.getServiceIconType()) {
                z2 = true;
            } else {
                z2 = false;
            }
            String str3 = "";
            if (z2) {
                str2 = "groupbuy";
            } else {
                ServiceIconStruct serviceIcon2 = simplePoiInfoStruct.getServiceIcon();
                if (serviceIcon2 == null || ServiceIconTypeEnum.Book.getCode() != serviceIcon2.getServiceIconType()) {
                    str2 = "";
                } else {
                    str2 = "yuding";
                }
            }
            map.put("service_type", str2);
            map.put("poi_city", simplePoiInfoStruct.getCityCode());
            NearbyPoiCardRecommendText recommendText = simplePoiInfoStruct.getRecommendText();
            if (recommendText != null) {
                numValueOf = Integer.valueOf(recommendText.getTextType());
            }
            map.put("rec_type", String.valueOf(numValueOf));
            map.put("brand_id", C547560LSt.LJFF(simplePoiInfoStruct.getBrandId()));
            Aweme aweme = this.g;
            if (aweme != null && (nearbyLifeCardStruct = aweme.getNearbyLifeCardStruct()) != null) {
                String reqId = nearbyLifeCardStruct.getReqId();
                if (reqId != null) {
                    str3 = reqId;
                }
                map.put("life_card_channel_req_id", str3);
            }
            C1002310c54.LIZJ("feed_poi_card_info_operation", map);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.C08Q5
    public final void LLLLLJIL(int i, int i2, SimplePoiInfoStruct simplePoiInfoStruct) {
        NearbyLifeCardStruct nearbyLifeCardStruct;
        Object obj;
        String str;
        String cardJson;
        Object objCreateFailure;
        C08Q5 c08q5 = this.e;
        if (c08q5 != null) {
            c08q5.LLLLLJIL(i, i2, simplePoiInfoStruct);
        }
        if (i != 1) {
            if (i != 4) {
                LIZIZ(i2, simplePoiInfoStruct, false);
            }
            Aweme aweme = this.g;
            if (aweme != null && (nearbyLifeCardStruct = aweme.getNearbyLifeCardStruct()) != null) {
                NearbyLifeCardType[] nearbyLifeCardTypeArrValues = NearbyLifeCardType.values();
                int length = nearbyLifeCardTypeArrValues.length;
                int i3 = 0;
                while (true) {
                    obj = null;
                    if (i3 >= length) {
                        break;
                    }
                    NearbyLifeCardType nearbyLifeCardType = nearbyLifeCardTypeArrValues[i3];
                    if (nearbyLifeCardType.getType() == nearbyLifeCardStruct.getCardType()) {
                        if (nearbyLifeCardType != NearbyLifeCardType.NOTHING && (cardJson = nearbyLifeCardStruct.getCardJson()) != null && cardJson.length() != 0) {
                            Object obj2 = (Serializable) nearbyLifeCardStruct.getCardDataMap().get(nearbyLifeCardType);
                            if (obj2 != null) {
                                if (obj2 instanceof NearbyMultiPoiDetailCard) {
                                    obj = obj2;
                                }
                                obj = (NearbyMultiPoiDetailCard) obj;
                            } else {
                                try {
                                    objCreateFailure = (Serializable) C09E0.LIZ().fromJson(nearbyLifeCardStruct.getCardJson(), NearbyMultiPoiDetailCard.class);
                                    if (objCreateFailure != null) {
                                        nearbyLifeCardStruct.getCardDataMap().put(nearbyLifeCardType, objCreateFailure);
                                    } else {
                                        objCreateFailure = null;
                                    }
                                    Result.m1866constructorimpl(objCreateFailure);
                                } catch (Throwable th) {
                                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.bi.fu.fee3.v.mul60.mul61", "mcl", "java/lang/Throwable", ProfileManager.VERSION);
                                    objCreateFailure = ResultKt.createFailure(th);
                                    Result.m1866constructorimpl(objCreateFailure);
                                }
                                Result.m1869exceptionOrNullimpl(objCreateFailure);
                                if (!Result.m1872isFailureimpl(objCreateFailure)) {
                                    obj = objCreateFailure;
                                }
                                obj = (Serializable) obj;
                            }
                        }
                    } else {
                        i3++;
                    }
                }
                NearbyMultiPoiDetailCard nearbyMultiPoiDetailCard = (NearbyMultiPoiDetailCard) obj;
                if (nearbyMultiPoiDetailCard != null) {
                    HashMap map = new HashMap();
                    map.put("enter_from", "homepage_fresh");
                    StringBuilder sb = StringBuilderCache.get();
                    String firstTitle = nearbyMultiPoiDetailCard.getFirstTitle();
                    String str2 = "";
                    if (firstTitle == null) {
                        firstTitle = "";
                    }
                    sb.append(firstTitle);
                    String secondTitle = nearbyMultiPoiDetailCard.getSecondTitle();
                    if (secondTitle == null) {
                        secondTitle = "";
                    }
                    sb.append(secondTitle);
                    map.put("card_main_title", StringBuilderCache.release(sb));
                    String subtitle = nearbyMultiPoiDetailCard.getSubtitle();
                    if (subtitle == null) {
                        subtitle = "";
                    }
                    map.put("card_sub_title", subtitle);
                    String poiCardId = nearbyMultiPoiDetailCard.getPoiCardId();
                    if (poiCardId == null) {
                        poiCardId = "";
                    }
                    map.put("poi_card_id", poiCardId);
                    if (i != 2) {
                        if (i != 3) {
                            if (i != 4) {
                                str = "";
                            } else {
                                str = "more_list";
                            }
                        } else {
                            str = "card_info";
                        }
                    } else {
                        str = "card_pic";
                    }
                    map.put("click_area", str);
                    map.put("click_position", String.valueOf(i2));
                    String reqId = nearbyLifeCardStruct.getReqId();
                    if (reqId != null) {
                        str2 = reqId;
                    }
                    map.put("life_card_channel_req_id", str2);
                    map.put("card_type", String.valueOf(NearbyLifeCardType.LIFE_CARD_MULTI_POI_DETAIL.getType()));
                    CopyOnWriteArrayList<C1004030c7q> copyOnWriteArrayList = C1004020c7p.LIZ;
                    map.put("first_show_time_gap", String.valueOf(C1004020c7p.LIZ(nearbyMultiPoiDetailCard.getPoiCardId())));
                    map.put("real_show_time_gap", String.valueOf(C1004020c7p.LIZIZ(nearbyMultiPoiDetailCard.getPoiCardId())));
                    map.put("item_gap", String.valueOf(C1004020c7p.LIZJ(nearbyMultiPoiDetailCard.getPoiCardId())));
                    map.put("is_first", String.valueOf(C1004020c7p.LIZLLL(nearbyMultiPoiDetailCard.getPoiCardId())));
                    Map<String, Boolean> map2 = NearbyMultiPoiDetailCardModulePresenter.P0;
                    C0G4G.LIZ(nearbyLifeCardStruct.getReports(), map);
                    C1002310c54.LIZJ("feed_poi_card_click", map);
                    if (Intrinsics.areEqual("more_list", map.get("click_area"))) {
                        MultiCardRecorder multiCardRecorder = MultiCardRecorder.LIZJ;
                        multiCardRecorder.getClass();
                        MultiCardRecorder.ConsumeRecord consumeRecordLJII = multiCardRecorder.LJII(nearbyLifeCardStruct);
                        if (consumeRecordLJII != null) {
                            consumeRecordLJII.setClickedMore(1);
                            multiCardRecorder.LJIILIIL();
                            return;
                        }
                        return;
                    }
                    MultiCardRecorder.LIZJ.LJ(nearbyLifeCardStruct);
                }
            }
        }
    }
}
