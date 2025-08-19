package com.bytedance.ies.ugc.aweme.photos.detail.flow.page.pinch;

import X.AbstractC1071370dsS;
import X.C1071620dsr;
import X.C1071640dst;
import X.C1071660dsv;
import X.C1072130dtg;
import X.C1072310dty;
import X.C1663080tGp;
import X.C506780JnN;
import X.InterfaceC1068150dnG;
import X.InterfaceC1362390lRq;
import X.InterfaceC1657760t8F;
import X.InterfaceC1658860tA1;
import X.InterfaceC1665920tLP;
import X.RunnableC1665940tLR;
import Y.ACListenerS70S0100000_33;
import Y.AObjectS170S0100000_33;
import android.app.Activity;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.Window;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.qcomponent.lifecycle.ChainLifecycleOwner;
import com.bytedance.ies.qcomponent.lifecycle.OwnerViewModelLazy;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.ugc.aweme.category.utils.CommonUtilsKt;
import com.bytedance.ies.ugc.aweme.category.utils.NavigationBarHelper;
import com.bytedance.ies.ugc.aweme.photos.detail.flow.event.PinchStableViewEvent;
import com.bytedance.ies.ugc.aweme.photos.detail.flow.page.pinch.PinchBasicPresenter;
import com.bytedance.ies.ugc.aweme.photos.model.SlidesDetailParams;
import com.bytedance.ies.ugc.aweme.photos.service.PhotosService;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.familiar.feed.api.IPinchViewModel;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import com.ss.android.ugc.aweme.utils.StatusBarUtil;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.ss.ugc.aweme.ImageUrlStruct;
import defpackage.v2;
import java.util.List;
import kotlin.Lazy;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.ALambdaS209S1100000_33;
import kotlin.jvm.internal.ALambdaS857S0100000_26;
import kotlin.jvm.internal.ALambdaS864S0100000_33;
import kotlin.jvm.internal.ALambdaS910S0100000_26;
import kotlin.jvm.internal.ALambdaS917S0100000_33;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import t.TimonTransmit;

/* loaded from: classes28.dex */
public class PinchBasicPresenter extends AbstractC1071370dsS implements InterfaceC1362390lRq {
    public boolean A;
    public boolean B;
    public PinchStableView h;
    public ViewGroup i;
    public ViewGroup j;
    public InterfaceC1665920tLP k;
    public ViewGroup l;

    /* renamed from: m, reason: collision with root package name */
    public View f7779m;
    public ViewGroup n;
    public View o;
    public ViewGroup p;
    public C1072310dty z;
    public final Lazy q = CommonUtilsKt.LJJIIZ(new ALambdaS864S0100000_33(this, 97));
    public final Lazy r = CommonUtilsKt.LJJIIZ(new ALambdaS857S0100000_26(this, 9));
    public final OwnerViewModelLazy s = new OwnerViewModelLazy(Reflection.getOrCreateKotlinClass(C1071660dsv.class), new ALambdaS864S0100000_33(this, 98), null);

    /* renamed from: t, reason: collision with root package name */
    public final Lazy f7780t = CommonUtilsKt.LJJIIZ(new ALambdaS857S0100000_26(this, 7));
    public final OwnerViewModelLazy u = new OwnerViewModelLazy(Reflection.getOrCreateKotlinClass(C1663080tGp.class), new ALambdaS864S0100000_33((InterfaceC1068150dnG) this, 99), null);
    public final OwnerViewModelLazy v = new OwnerViewModelLazy(Reflection.getOrCreateKotlinClass(C1071640dst.class), new ALambdaS864S0100000_33((InterfaceC1068150dnG) this, 100), null);
    public final boolean w = TiktokSkinHelper.isNightMode();
    public final Lazy x = CommonUtilsKt.LJJIIZ(new ALambdaS857S0100000_26(this, 6));
    public final Lazy y = CommonUtilsKt.LJJIIZ(new ALambdaS857S0100000_26(this, 8));
    public final RunnableC1665940tLR C = new Runnable() { // from class: X.0tLR
        public CallbackRunnable _d_p;

        @Override // java.lang.Runnable
        public final void run() {
            PinchBasicPresenter pinchBasicPresenter = this.a;
            if (pinchBasicPresenter.B) {
                pinchBasicPresenter.LJJJJL().h.setValue(Unit.INSTANCE);
            } else {
                pinchBasicPresenter.LJJJI();
            }
        }
    };
    public final ACListenerS70S0100000_33 D = new ACListenerS70S0100000_33(this, 0);

    public void LJJJI() {
        LJJJIL("click", true);
        LJJJJLL("click", "constant");
    }

    public final IPinchViewModel LJJJJIZL() {
        return (IPinchViewModel) this.f7780t.getValue();
    }

    public final C1071640dst LJJJJJL() {
        return (C1071640dst) this.v.getValue();
    }

    public final C1663080tGp LJJJJL() {
        return (C1663080tGp) this.u.getValue();
    }

    public final PinchStableView LJJJJLI() {
        PinchStableView pinchStableView = this.h;
        if (pinchStableView != null) {
            return pinchStableView;
        }
        Intrinsics.throwUninitializedPropertyAccessException("stableView");
        return null;
    }

    public void LJJJJZI() {
        ViewGroup viewGroup = this.l;
        if (viewGroup != null) {
            TimonTransmit.android_view_View_removeCallbacks(viewGroup, this.C);
        }
        if (this.B) {
            LJJJJI(false);
        }
        InterfaceC1665920tLP interfaceC1665920tLP = this.k;
        if (interfaceC1665920tLP != null) {
            interfaceC1665920tLP.setClickListener(null);
            interfaceC1665920tLP.LIZ();
            this.k = null;
        }
        this.l = null;
        this.f7779m = null;
        this.n = null;
        this.o = null;
    }

    @Override // X.AbstractC1077990e38
    public final void LJJIIZ() {
        PinchStableView pinchStableView = (PinchStableView) LJJII(R.id.tes);
        pinchStableView.setGestureListener(this);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(pinchStableView, new View.OnClickListener() { // from class: X.04fO
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ViewEventTracker.onViewClick(view);
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    LIZ(this, view);
                } else {
                    OperateMonitor.onClick(view, ViewOnClickListenerC1196304fO.class.getName());
                    LIZ(this, view);
                }
            }

            public static void LIZ(ViewOnClickListenerC1196304fO viewOnClickListenerC1196304fO, View view) {
                String simpleName;
                viewOnClickListenerC1196304fO.getClass();
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",2,");
                        sb.append(viewOnClickListenerC1196304fO.toString());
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
                    CatcherTrace.reportThrowable(e, "c.b.ie.u.aw.ph.de.flo.pag.pin.PinchBasicPresenter$onInit$1$1", "com_bytedance_ies_ugc_aweme_photos_detail_flow_page_pinch_PinchBasicPresenter$onInit$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
        this.h = pinchStableView;
        this.i = (ViewGroup) LJJII(R.id.i37);
        this.j = (ViewGroup) LJJII(R.id.i36);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LJJIJIIJI().rootView(), R.id.n8k);
        ViewGroup viewGroup = null;
        if ((viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById instanceof View) && viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, R.id.tbf);
        }
        this.p = viewGroup;
    }

    public final void LJJJJZ() {
        String str;
        ViewGroup viewGroup;
        ViewGroup viewGroup2;
        ViewGroup viewGroup3;
        C1072310dty c1072310dty = this.z;
        if (c1072310dty != null && (str = c1072310dty.LIZJ) != null) {
            LJJJLIIL(false);
            LJJJJL().onStableViewEvent(new PinchStableViewEvent(str, "exit_done"));
            View view = this.f7779m;
            Unit unit = null;
            if (view != null) {
                try {
                    ViewParent parent = view.getParent();
                    if ((parent instanceof ViewGroup) && (viewGroup2 = (ViewGroup) parent) != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup2, view);
                        unit = Unit.INSTANCE;
                    }
                    Result.m1866constructorimpl(unit);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.ie.u.aw.ph.de.flo.pag.pin.pin16", "res7pho1v", "java/lang/Throwable", ProfileManager.VERSION);
                    Result.m1866constructorimpl(ResultKt.createFailure(th));
                }
                if (view.getParent() == null && (viewGroup = this.l) != null) {
                    viewGroup.addView(view, 0);
                }
            }
            View view2 = this.o;
            if (view2 != null) {
                ViewParent parent2 = view2.getParent();
                if ((parent2 instanceof ViewGroup) && (viewGroup3 = (ViewGroup) parent2) != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup3, view2);
                }
                ViewGroup viewGroup4 = this.n;
                if (viewGroup4 != null) {
                    viewGroup4.addView(view2);
                }
            }
            LJJJ(false);
        }
    }

    @Override // X.AbstractC1077990e38
    public void LJJIIJZLJL() {
        LJJJJJL().d.LIZLLL(getOwner(), new C506780JnN(new ALambdaS917S0100000_33(this, 87)));
        LJJJJJL().b.LIZLLL(getOwner(), new C506780JnN(new ALambdaS917S0100000_33(this, 88)));
        C1072130dtg<String> c1072130dtg = LJJJJJL().e;
        ChainLifecycleOwner owner = getOwner();
        ALambdaS917S0100000_33 aLambdaS917S0100000_33 = new ALambdaS917S0100000_33(this, 89);
        C506780JnN c506780JnN = new C506780JnN(new ALambdaS917S0100000_33(this, 90));
        c1072130dtg.getClass();
        Intrinsics.checkNotNullParameter(owner, "owner");
        c1072130dtg.LIZ(owner, c506780JnN, true, aLambdaS917S0100000_33);
        LJJJJIZL().TI0(getOwner(), new AObjectS170S0100000_33(this, 23));
        LJJJJIZL().Bg0(getOwner(), new AObjectS170S0100000_33(this, 24));
        LJJJJL().g.LIZLLL(getOwner(), new C506780JnN(new ALambdaS910S0100000_26(this, 5)));
        LJJJJL().i.LIZLLL(getOwner(), new C506780JnN(new ALambdaS917S0100000_33(this, 91)));
        ((C1071660dsv) this.s.getValue()).i.LIZLLL(getOwner(), new C506780JnN(new ALambdaS910S0100000_26(this, 6)));
        LJJJJL().k.LIZLLL(getOwner(), new C506780JnN(new ALambdaS917S0100000_33(this, 86)));
    }

    public void LJJJJI(boolean z) {
        LJJJJ(false, z);
    }

    @Override // X.InterfaceC1362390lRq
    public final boolean LJIJJ(String gesture) {
        Intrinsics.checkNotNullParameter(gesture, "gesture");
        if (this.B && !this.A && !LJJJJIZL().s30()) {
            LJJJJI(true);
            return true;
        }
        return false;
    }

    public final void LJJJ(boolean z) {
        Activity activity = (Activity) this.q.getValue();
        Window window = activity.getWindow();
        if (window == null) {
            return;
        }
        if (z) {
            StatusBarUtil.LJ(activity, false);
            window.setStatusBarColor(((Number) this.y.getValue()).intValue());
        } else {
            StatusBarUtil.LJ(activity, !this.w);
            window.setStatusBarColor(((Number) this.x.getValue()).intValue());
        }
    }

    public final void LJJJLIIL(boolean z) {
        this.B = z;
        ((C1071660dsv) this.s.getValue()).C.LJIIIIZZ(Boolean.valueOf(!this.B));
        LJJJJL().e.setValue(Boolean.valueOf(z));
        ((C1071660dsv) this.s.getValue()).D.LJIIIIZZ(Boolean.valueOf(z));
        ((C1071660dsv) this.s.getValue()).j = z;
    }

    public void LJJJLL(C1072310dty cardData) {
        Intrinsics.checkNotNullParameter(cardData, "cardData");
        LJJJJIZL().qX0(cardData.LIZ);
        View viewAl1 = LJJJJJL().al1();
        if (viewAl1 == null) {
            return;
        }
        InterfaceC1665920tLP interfaceC1665920tLPLIZ = C1071620dsr.LIZ(viewAl1);
        this.k = interfaceC1665920tLPLIZ;
        if (interfaceC1665920tLPLIZ == null) {
            return;
        }
        interfaceC1665920tLPLIZ.setClickListener(this.D);
        this.l = interfaceC1665920tLPLIZ.getParentContainer();
        this.o = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewAl1, R.id.gby);
    }

    public final void LJJIZ(boolean z) {
        if (z) {
            ((NavigationBarHelper) this.r.getValue()).Zk1(new NavigationBarHelper.ColorInfo(((Number) this.y.getValue()).intValue(), Boolean.FALSE));
        } else {
            ((NavigationBarHelper) this.r.getValue()).Zk1(new NavigationBarHelper.ColorInfo(((Number) this.x.getValue()).intValue(), Boolean.valueOf(!this.w)));
        }
    }

    public final void LJJJIL(String method, boolean z) {
        Intrinsics.checkNotNullParameter(method, "method");
        C1663080tGp c1663080tGpLJJJJL = LJJJJL();
        c1663080tGpLJJJJL.getClass();
        c1663080tGpLJJJJL.d = method;
        LJJJJ(true, z);
    }

    public final void LJJJJ(boolean z, boolean z2) {
        InterfaceC1665920tLP interfaceC1665920tLP;
        String str;
        ViewGroup viewGroup;
        ViewGroup viewGroup2;
        View childAt;
        InterfaceC1658860tA1 interfaceC1658860tA1;
        if (z == this.B || (interfaceC1665920tLP = this.k) == null) {
            return;
        }
        InterfaceC1657760t8F pinchController = interfaceC1665920tLP.getPinchController();
        ViewGroup viewGroup3 = null;
        if ((pinchController instanceof InterfaceC1658860tA1) && (interfaceC1658860tA1 = (InterfaceC1658860tA1) pinchController) != null) {
            interfaceC1658860tA1.LJIILL(z);
        }
        C1072310dty c1072310dty = this.z;
        if (c1072310dty != null && (str = c1072310dty.LIZJ) != null) {
            PhotosService photosService = PhotosService.LIZIZ;
            if (!photosService.LJJIIZI()) {
                viewGroup = this.l;
                if (viewGroup == null) {
                    return;
                }
            } else {
                viewGroup = this.p;
                if (viewGroup == null) {
                    return;
                }
            }
            int[] iArr = new int[2];
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(viewGroup, iArr);
            if (z) {
                LJJJLIIL(true);
                LJJJJL().onStableViewEvent(new PinchStableViewEvent(str, "enter_start"));
                LJJJ(true);
                LJJIZ(true);
                ViewGroup viewGroup4 = this.l;
                if (viewGroup4 != null && (childAt = viewGroup4.getChildAt(0)) != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup4, childAt);
                    ViewGroup viewGroup5 = this.i;
                    if (viewGroup5 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("stablePhotosViewRoot");
                        viewGroup5 = null;
                    }
                    viewGroup5.addView(childAt);
                    this.f7779m = childAt;
                }
                View view = this.o;
                if (view != null) {
                    ViewParent parent = view.getParent();
                    if ((parent instanceof ViewGroup) && (viewGroup2 = (ViewGroup) parent) != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup2, view);
                        ViewGroup viewGroup6 = this.j;
                        if (viewGroup6 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("stableDoubleDiggRoot");
                        } else {
                            viewGroup3 = viewGroup6;
                        }
                        viewGroup3.addView(view);
                        this.n = viewGroup2;
                    }
                }
                LJJJJLI().LIZIZ(viewGroup.getHeight(), iArr[1], z2, new ALambdaS209S1100000_33(this, str, 1));
                return;
            }
            InterfaceC1665920tLP interfaceC1665920tLP2 = this.k;
            if (interfaceC1665920tLP2 != null) {
                interfaceC1665920tLP2.changeToFullPreview(false);
            }
            LJJJJL().onStableViewEvent(new PinchStableViewEvent(str, "exit_start"));
            LJJIZ(false);
            if (!photosService.LJJIIZI()) {
                LJJJJLI().LIZJ(viewGroup.getHeight(), iArr[1], z2, new PinchBasicPresenter$execEnterOrExit$3(this));
            } else {
                LJJJJLI().LIZLLL(viewGroup, iArr, z2, new PinchBasicPresenter$execEnterOrExit$4(this));
            }
        }
    }

    public final void LJJJJLL(String enterMethod, String zoomType) {
        String uid;
        int followStatus;
        int iIntValue;
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        Intrinsics.checkNotNullParameter(zoomType, "zoomType");
        C1072310dty c1072310dty = this.z;
        if (c1072310dty == null) {
            return;
        }
        SlidesDetailParams slidesDetailParamsLJJIJL = LJJIJL();
        Aweme aweme = c1072310dty.LIZ;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", slidesDetailParamsLJJIJL.getEventType());
        eventMapBuilderNewBuilder.appendParam("group_id", aweme.getAid());
        User author = aweme.getAuthor();
        Integer numValueOf = null;
        if (author != null) {
            uid = author.getUid();
        } else {
            uid = null;
        }
        eventMapBuilderNewBuilder.appendParam("author_id", uid);
        User author2 = aweme.getAuthor();
        if (author2 != null) {
            followStatus = author2.getFollowStatus();
        } else {
            followStatus = -2;
        }
        eventMapBuilderNewBuilder.appendParam("relation_tag", followStatus);
        int iIntValue2 = 0;
        eventMapBuilderNewBuilder.appendParam("duration", 0);
        Integer num = aweme.isMultiContent;
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = 0;
        }
        eventMapBuilderNewBuilder.appendParam("is_multi_content", iIntValue);
        Integer num2 = aweme.categoryDa;
        if (num2 != null) {
            iIntValue2 = num2.intValue();
        }
        eventMapBuilderNewBuilder.appendParam("category_da", iIntValue2);
        eventMapBuilderNewBuilder.appendParam("aweme_type", aweme.getAwemeType());
        List<ImageUrlStruct> list = aweme.images;
        if (list != null) {
            numValueOf = Integer.valueOf(list.size());
        }
        eventMapBuilderNewBuilder.appendParam("pic_cnt", numValueOf);
        eventMapBuilderNewBuilder.appendParam("content_type", "caption");
        eventMapBuilderNewBuilder.appendParam("is_full_page", "0");
        eventMapBuilderNewBuilder.appendParam("previous_page", "graphic_minidetail");
        eventMapBuilderNewBuilder.appendParam("zoom_type", zoomType);
        eventMapBuilderNewBuilder.appendParam("enter_method", enterMethod);
        eventMapBuilderNewBuilder.appendParam("media_type", aweme.mediaType);
        eventMapBuilderNewBuilder.appendParam("pic_location", c1072310dty.LIZLLL + 1);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("pinch_zoom", eventMapBuilderNewBuilder.builder(), "com.bytedance.ies.ugc.aweme.photos.detail.flow.page.pinch.PinchBasicPresenter", "com.bytedance.ies.ugc.aweme.photos.detail.flow.page.pinch.PinchBasicPresenter", "mobOnPinchZoom", "(Ljava/lang/String;Ljava/lang/String;)V", "0");
    }
}
