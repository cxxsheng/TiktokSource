package com.ss.android.ugc.aweme.livenoticesticker.widget.stickerpanel;

import X.C04AB;
import X.C0XNL;
import X.C1CU7;
import X.C1DRD;
import X.C20841816aL;
import X.C2235271CTy;
import X.C2260271DSc;
import X.C743580SzR;
import X.C946530ad6;
import X.InterfaceC1357905Da;
import X.InterfaceC20844216aj;
import X.InterfaceC428000Gjb;
import X.InterfaceC679930Qey;
import Y.ACListenerS568S0100000_50;
import Y.AConsumerS128S0100000_41;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.PointF;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aha.util.component.ActivityUtil;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.xbridge.event.EventCenter;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import com.ss.android.ugc.aweme.livenoticesticker.widget.datepicker.LiveCDDatePickerDialog;
import com.ss.android.ugc.aweme.livenoticesticker.widget.stickerpanel.LiveNoticeStickerLayout;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.livenotice.RealLiveNoticeStickerView;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleDialogFactory;
import com.ss.android.ugc.aweme.sticker.live.service.LiveNoticeEconomyRequest;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.ss.android.ugc.tools.utils.UIUtils;
import defpackage.v2;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.TimeUnit;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS362S0000000_9;
import kotlin.jvm.internal.ALambdaS522S0200000_50;
import kotlin.jvm.internal.ALambdaS934S0100000_50;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes47.dex */
public final class LiveNoticeStickerLayout extends FrameLayout implements View.OnClickListener {
    public Float A;
    public Map<Integer, View> a;
    public ShortVideoContext b;
    public boolean c;
    public Disposable d;
    public Disposable e;
    public long f;
    public boolean g;
    public boolean h;
    public int i;
    public FrameLayout j;
    public C743580SzR k;
    public Animator l;

    /* renamed from: m, reason: collision with root package name */
    public final float f11082m;
    public final C743580SzR n;
    public RealLiveNoticeStickerView o;
    public FrameLayout p;
    public final PointF q;
    public final float r;
    public Function2<? super RealLiveNoticeStickerView, ? super Boolean, Unit> s;

    /* renamed from: t, reason: collision with root package name */
    public Function1<? super RealLiveNoticeStickerView, Unit> f11083t;
    public LiveCDDatePickerDialog u;
    public C2235271CTy v;
    public String w;
    public InterfaceC679930Qey x;
    public C946530ad6 y;
    public Float z;

    public final Function1<RealLiveNoticeStickerView, Unit> getBeforeChangeListener() {
        return this.f11083t;
    }

    public final C946530ad6 getDraftDialogData() {
        return this.y;
    }

    public final Function2<RealLiveNoticeStickerView, Boolean, Unit> getOnCompleteListener() {
        return this.s;
    }

    public final LiveCDDatePickerDialog getTimePickDialog() {
        return this.u;
    }

    public final View LIZ() {
        if (this.a == null) {
            this.a = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = (View) ((LinkedHashMap) this.a).get(Integer.valueOf(R.id.e95));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.e95);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                this.a.put(Integer.valueOf(R.id.e95), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    public final void LJFF() {
        Disposable anchorForecastAuthDisposable;
        Animator animator = this.l;
        if (animator != null) {
            animator.cancel();
        }
        Disposable disposable = this.d;
        if (disposable != null) {
            disposable.dispose();
        }
        Disposable disposable2 = this.e;
        if (disposable2 != null) {
            disposable2.dispose();
        }
        LiveCDDatePickerDialog liveCDDatePickerDialog = this.u;
        if (liveCDDatePickerDialog != null) {
            liveCDDatePickerDialog.destroyDisposable();
        }
        C2235271CTy c2235271CTy = this.v;
        if (c2235271CTy != null) {
            EventCenter.unregisterJsEventSubscriber(c2235271CTy.a, c2235271CTy);
        }
        RealLiveNoticeStickerView realLiveNoticeStickerView = this.o;
        if (realLiveNoticeStickerView != null && (anchorForecastAuthDisposable = realLiveNoticeStickerView.getAnchorForecastAuthDisposable()) != null) {
            anchorForecastAuthDisposable.dispose();
        }
    }

    public final void LJIIIIZZ() {
        float f = this.r;
        if (this.o != null) {
            float f2 = 2;
            this.n.LIZLLL = (getWidth() - r4.getMeasuredWidth()) / f2;
            this.n.LJ = ((getHeight() - f) - r4.getMeasuredHeight()) / f2;
        }
    }

    public final void LJII() {
        C946530ad6 confirmDatePickerDialogData;
        LJI(false);
        RealLiveNoticeStickerView realLiveNoticeStickerView = this.o;
        if (realLiveNoticeStickerView != null) {
            realLiveNoticeStickerView.o = realLiveNoticeStickerView.p;
            realLiveNoticeStickerView.s = realLiveNoticeStickerView.f12488t;
            LiveCDDatePickerDialog liveCDDatePickerDialog = this.u;
            if (liveCDDatePickerDialog != null && (confirmDatePickerDialogData = liveCDDatePickerDialog.getConfirmDatePickerDialogData()) != null) {
                String xBridgeEventName = this.w;
                Intrinsics.checkNotNullParameter(xBridgeEventName, "xBridgeEventName");
                realLiveNoticeStickerView.A = xBridgeEventName;
                realLiveNoticeStickerView.w = confirmDatePickerDialogData.LIZJ;
                ((ArrayList) realLiveNoticeStickerView.x).clear();
                ((ArrayList) realLiveNoticeStickerView.x).addAll(confirmDatePickerDialogData.LJ);
                realLiveNoticeStickerView.z = confirmDatePickerDialogData.LIZIZ;
                ((ArrayList) realLiveNoticeStickerView.y).clear();
                ((ArrayList) realLiveNoticeStickerView.y).addAll(confirmDatePickerDialogData.LIZLLL);
            }
        }
        CreativeMonitorExperiment.LJII("livesdk_live_announce_open", new ALambdaS934S0100000_50(this, 165));
    }

    public final void LIZIZ() {
        float f;
        this.i = 0;
        this.g = false;
        if (!this.h) {
            RealLiveNoticeStickerView realLiveNoticeStickerView = this.o;
            if (realLiveNoticeStickerView != null) {
                realLiveNoticeStickerView.setVisibility(0);
                ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(realLiveNoticeStickerView, "scaleX", this.k.LIZ, this.n.LIZ);
                ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(realLiveNoticeStickerView, "scaleY", this.k.LIZIZ, this.n.LIZIZ);
                float[] fArr = new float[2];
                float f2 = this.k.LIZJ;
                fArr[0] = f2;
                if (f2 > 180.0f) {
                    f = 360.0f;
                } else {
                    f = this.n.LIZJ;
                }
                fArr[1] = f;
                ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(realLiveNoticeStickerView, "rotation", fArr);
                ObjectAnimator objectAnimatorOfFloat4 = ObjectAnimator.ofFloat(realLiveNoticeStickerView, "x", this.k.LIZLLL, this.n.LIZLLL);
                ObjectAnimator objectAnimatorOfFloat5 = ObjectAnimator.ofFloat(realLiveNoticeStickerView, "y", this.k.LJ, this.n.LJ);
                AnimatorSet animatorSet = new AnimatorSet();
                animatorSet.setDuration(200L);
                animatorSet.play(objectAnimatorOfFloat).with(objectAnimatorOfFloat2).with(objectAnimatorOfFloat3).with(objectAnimatorOfFloat4).with(objectAnimatorOfFloat5);
                TimonTransmit.android_animation_Animator_addListener(animatorSet, new AnimatorListenerAdapter() { // from class: X.1FI4
                    public DelegateAnimatorListener _d_p;

                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public final void onAnimationEnd(Animator animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                        LiveNoticeStickerLayout liveNoticeStickerLayout = this.a;
                        liveNoticeStickerLayout.LIZLLL(liveNoticeStickerLayout.o);
                    }
                });
                animatorSet.start();
            }
            this.h = true;
        }
    }

    public final void LIZJ() {
        float width;
        float measuredHeight;
        this.i = 0;
        this.g = false;
        if (!this.h) {
            RealLiveNoticeStickerView realLiveNoticeStickerView = this.o;
            if (realLiveNoticeStickerView != null) {
                C743580SzR c743580SzR = this.k;
                Float f = this.z;
                if (f != null) {
                    width = f.floatValue();
                } else {
                    width = (getWidth() - realLiveNoticeStickerView.getMeasuredWidth()) / 2;
                }
                c743580SzR.LIZLLL = width;
                C743580SzR c743580SzR2 = this.k;
                Float f2 = this.A;
                if (f2 != null) {
                    measuredHeight = f2.floatValue();
                } else {
                    measuredHeight = ((this.q.x - realLiveNoticeStickerView.getMeasuredHeight()) / 2) + this.q.y;
                }
                c743580SzR2.LJ = measuredHeight;
                realLiveNoticeStickerView.setX(this.n.LIZLLL);
                realLiveNoticeStickerView.setY(this.n.LJ);
                realLiveNoticeStickerView.setVisibility(0);
                requestLayout();
                final RealLiveNoticeStickerView realLiveNoticeStickerView2 = this.o;
                if (realLiveNoticeStickerView2 != null) {
                    ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(realLiveNoticeStickerView2, "scaleX", 0.0f, this.f11082m);
                    ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(realLiveNoticeStickerView2, "scaleY", 0.0f, this.f11082m);
                    AnimatorSet animatorSet = new AnimatorSet();
                    animatorSet.setDuration(200L);
                    animatorSet.play(objectAnimatorOfFloat).with(objectAnimatorOfFloat2);
                    TimonTransmit.android_animation_Animator_addListener(animatorSet, new AnimatorListenerAdapter() { // from class: X.1FI5
                        public DelegateAnimatorListener _d_p;

                        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                        public final void onAnimationEnd(Animator animation) {
                            Intrinsics.checkNotNullParameter(animation, "animation");
                            this.a.LIZLLL(realLiveNoticeStickerView2);
                        }
                    });
                    animatorSet.start();
                }
            }
            this.h = true;
        }
    }

    public final void LJIIIZ() {
        C946530ad6 confirmDatePickerDialogData;
        LiveCDDatePickerDialog liveCDDatePickerDialog = this.u;
        if (liveCDDatePickerDialog != null && (confirmDatePickerDialogData = liveCDDatePickerDialog.getConfirmDatePickerDialogData()) != null) {
            int size = confirmDatePickerDialogData.LJ.size();
            long j = confirmDatePickerDialogData.LIZJ;
            if (size > 2 && j == 0) {
                Context context = getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                C1DRD c1drd = new C1DRD();
                C2260271DSc c2260271DSc = c1drd.LIZ;
                c2260271DSc.LIZ = "已有同时间直播预告，本次选择商品会覆盖历史选择的商品列表";
                c2260271DSc.LJIILL = false;
                c1drd.LIZIZ("确定", new ACListenerS568S0100000_50(this, 1));
                c1drd.LIZ("取消", new DialogInterface.OnClickListener() { // from class: X.1FI8
                    @Override // android.content.DialogInterface.OnClickListener
                    public final void onClick(DialogInterface dialogInterface, int i) {
                        dialogInterface.dismiss();
                    }
                });
                InterfaceC428000Gjb interfaceC428000GjbLIZ = CreativeStyleDialogFactory.LIZ(context, 1207, c1drd);
                Disposable disposable = this.e;
                if (disposable != null) {
                    disposable.dispose();
                }
                this.e = ((LiveNoticeEconomyRequest.Api) new LiveNoticeEconomyRequest().LIZ.getValue()).getAppointmentCreateCheck(this.f / 1000).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).timeout(10L, TimeUnit.SECONDS).subscribe(new AConsumerS128S0100000_41((Function1) new ALambdaS522S0200000_50(interfaceC428000GjbLIZ, this, 34), 40), new AConsumerS128S0100000_41((Function1) AFLambdaS362S0000000_9.get$arr$(149), 40));
                return;
            }
        }
        LJII();
    }

    public final void setBeforeChangeListener(Function1<? super RealLiveNoticeStickerView, Unit> function1) {
        this.f11083t = function1;
    }

    public final void setDraftDialogData(C946530ad6 c946530ad6) {
        this.y = c946530ad6;
    }

    public final void setOnCompleteListener(Function2<? super RealLiveNoticeStickerView, ? super Boolean, Unit> function2) {
        this.s = function2;
    }

    public final void setTimePickDialog(LiveCDDatePickerDialog liveCDDatePickerDialog) {
        this.u = liveCDDatePickerDialog;
    }

    public final void setShortVideoContext(ShortVideoContext ctx) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        this.b = ctx;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LJ(this, view);
        } else {
            OperateMonitor.onClick(view, LiveNoticeStickerLayout.class.getName());
            LJ(this, view);
        }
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.livenoticesticker.w.stickerpanel.LiveNoticeStickerLayout", "com_ss_android_ugc_aweme_livenoticesticker_widget_stickerpanel_LiveNoticeStickerLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LIZLLL(RealLiveNoticeStickerView realLiveNoticeStickerView) {
        RealLiveNoticeStickerView realLiveNoticeStickerView2;
        float f;
        if (realLiveNoticeStickerView == null) {
            return;
        }
        ViewGroup.LayoutParams layoutParams = LIZ().getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationInWindow(realLiveNoticeStickerView, new int[2]);
        RealLiveNoticeStickerView realLiveNoticeStickerView3 = this.o;
        if ((realLiveNoticeStickerView3 != null && realLiveNoticeStickerView3.getCurrentCDEconomyVisibility()) || ((realLiveNoticeStickerView2 = this.o) != null && realLiveNoticeStickerView2.getStickerCountViewVisibility())) {
            f = 24.0f;
        } else {
            f = 12.0f;
        }
        if (this.o != null) {
            float measuredHeight = r6[1] + r4.getMeasuredHeight();
            FrameLayout frameLayout = this.j;
            if (frameLayout == null) {
                Intrinsics.throwUninitializedPropertyAccessException("container");
                frameLayout = null;
            }
            marginLayoutParams.topMargin = (int) (measuredHeight + C04AB.LIZ(frameLayout.getContext(), f));
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(LIZ(), marginLayoutParams);
        LIZ().setVisibility(0);
    }

    public final void LJI(final boolean z) {
        float f;
        this.h = false;
        if (!this.g) {
            RealLiveNoticeStickerView realLiveNoticeStickerView = this.o;
            if (realLiveNoticeStickerView != null) {
                AnimatorListenerAdapter animatorListenerAdapter = new AnimatorListenerAdapter() { // from class: X.1FI1
                    public DelegateAnimatorListener _d_p;

                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public final void onAnimationEnd(Animator animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                        super.onAnimationEnd(animation);
                        LiveNoticeStickerLayout liveNoticeStickerLayout = this.a;
                        liveNoticeStickerLayout.l = null;
                        boolean z2 = z;
                        RealLiveNoticeStickerView realLiveNoticeStickerView2 = liveNoticeStickerLayout.o;
                        if (realLiveNoticeStickerView2 != null) {
                            FrameLayout frameLayout = liveNoticeStickerLayout.j;
                            if (frameLayout == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("container");
                                frameLayout = null;
                            }
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(frameLayout, realLiveNoticeStickerView2);
                            RealLiveNoticeStickerView realLiveNoticeStickerView3 = liveNoticeStickerLayout.o;
                            if (realLiveNoticeStickerView3 != null) {
                                realLiveNoticeStickerView3.setScaleX(1.0f);
                                realLiveNoticeStickerView3.setScaleY(1.0f);
                                realLiveNoticeStickerView3.setRotation(0.0f);
                                realLiveNoticeStickerView3.setTranslationX(0.0f);
                                realLiveNoticeStickerView3.setTranslationY(0.0f);
                                liveNoticeStickerLayout.k = new C743580SzR(0.0f, 0.0f, 63);
                            }
                            Function2<? super RealLiveNoticeStickerView, ? super Boolean, Unit> function2 = liveNoticeStickerLayout.s;
                            if (function2 != null) {
                                function2.invoke(liveNoticeStickerLayout.o, Boolean.valueOf(z2));
                            }
                            liveNoticeStickerLayout.o = null;
                        }
                        this.a.setVisibility(4);
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationStart(Animator animation, boolean z2) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                        super.onAnimationStart(animation, z2);
                        this.a.LIZ().setVisibility(8);
                    }
                };
                ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(realLiveNoticeStickerView, "scaleX", this.n.LIZ, this.k.LIZ);
                ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(realLiveNoticeStickerView, "scaleY", this.n.LIZIZ, this.k.LIZIZ);
                float[] fArr = new float[2];
                float f2 = this.k.LIZJ;
                if (f2 > 180.0f) {
                    f = 360.0f;
                } else {
                    f = this.n.LIZJ;
                }
                fArr[0] = f;
                fArr[1] = f2;
                ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(realLiveNoticeStickerView, "rotation", fArr);
                ObjectAnimator objectAnimatorOfFloat4 = ObjectAnimator.ofFloat(realLiveNoticeStickerView, "x", this.n.LIZLLL, this.k.LIZLLL);
                ObjectAnimator objectAnimatorOfFloat5 = ObjectAnimator.ofFloat(realLiveNoticeStickerView, "y", this.n.LJ, this.k.LJ);
                AnimatorSet animatorSet = new AnimatorSet();
                animatorSet.setDuration(200L);
                TimonTransmit.android_animation_Animator_addListener(animatorSet, animatorListenerAdapter);
                animatorSet.play(objectAnimatorOfFloat).with(objectAnimatorOfFloat2).with(objectAnimatorOfFloat3).with(objectAnimatorOfFloat4).with(objectAnimatorOfFloat5);
                animatorSet.start();
                this.l = animatorSet;
                LiveCDDatePickerDialog liveCDDatePickerDialog = this.u;
                if (liveCDDatePickerDialog != null) {
                    liveCDDatePickerDialog.dismiss();
                }
            }
            this.g = true;
        }
    }

    public final void LJIIJJI(boolean z) {
        long jCurrentTimeMillis;
        if (!this.c) {
            LJIIIIZZ();
            int i = this.i;
            if (i != 1) {
                if (i == 2) {
                    LIZIZ();
                }
            } else {
                LIZJ();
            }
            if (!z) {
                RealLiveNoticeStickerView realLiveNoticeStickerView = this.o;
                if (realLiveNoticeStickerView != null) {
                    jCurrentTimeMillis = realLiveNoticeStickerView.getCurrentSelectTime();
                } else {
                    jCurrentTimeMillis = System.currentTimeMillis();
                }
                C20841816aL c20841816aLLLD = LiveOuterService.LLLLLLIL().LLD();
                Activity activityLIZJ = ActivityUtil.INSTANCE.LIZJ();
                Intrinsics.checkNotNull(activityLIZJ, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
                c20841816aLLLD.LIZLLL((FragmentActivity) activityLIZJ, null, new InterfaceC20844216aj() { // from class: X.1FI3
                    @Override // X.InterfaceC20844216aj
                    public final void LIZJ(Long l) {
                    }

                    @Override // X.InterfaceC20844216aj
                    public final void LIZ() {
                        this.LIZ.LJI(false);
                    }

                    @Override // X.InterfaceC20844216aj
                    public final void LIZIZ() {
                        this.LIZ.LJI(true);
                        this.LIZ.LJFF();
                        Function2<RealLiveNoticeStickerView, Boolean, Unit> onCompleteListener = this.LIZ.getOnCompleteListener();
                        if (onCompleteListener != null) {
                            onCompleteListener.invoke(this.LIZ.o, Boolean.TRUE);
                        }
                    }

                    @Override // X.InterfaceC20844216aj
                    public final void LIZLLL(Map<String, String> map) throws NumberFormatException {
                        long j;
                        Intrinsics.checkNotNullParameter(map, "map");
                        map.get("announcement_id");
                        String str = map.get("announce_time_in_ms");
                        if (str != null) {
                            j = Long.parseLong(str);
                        } else {
                            j = 0;
                        }
                        LiveNoticeStickerLayout liveNoticeStickerLayout = this.LIZ;
                        liveNoticeStickerLayout.f = j;
                        RealLiveNoticeStickerView realLiveNoticeStickerView2 = liveNoticeStickerLayout.o;
                        if (realLiveNoticeStickerView2 != null) {
                            realLiveNoticeStickerView2.setInitLiveNoticeTime(j);
                        }
                        RealLiveNoticeStickerView realLiveNoticeStickerView3 = this.LIZ.o;
                        if (realLiveNoticeStickerView3 != null) {
                            realLiveNoticeStickerView3.setTime(j);
                        }
                        this.LIZ.LJI(false);
                    }
                }, null, 9, Long.valueOf(jCurrentTimeMillis), null);
                return;
            }
            LJI(false);
            return;
        }
        LiveCDDatePickerDialog liveCDDatePickerDialog = this.u;
        if (liveCDDatePickerDialog != null) {
            liveCDDatePickerDialog.setCancelable(false);
        }
        LiveCDDatePickerDialog liveCDDatePickerDialog2 = this.u;
        if (liveCDDatePickerDialog2 != null) {
            liveCDDatePickerDialog2.setCallback(new InterfaceC1357905Da() { // from class: X.1FI2
                @Override // X.InterfaceC1357905Da
                public final void confirm() {
                    this.LIZ.LJIIIZ();
                }

                @Override // X.InterfaceC1357905Da
                public final void cancel() {
                    long jCurrentTimeMillis2;
                    RealLiveNoticeStickerView realLiveNoticeStickerView2 = this.LIZ.o;
                    if (realLiveNoticeStickerView2 != null && realLiveNoticeStickerView2.getFirstInEdit()) {
                        RealLiveNoticeStickerView realLiveNoticeStickerView3 = this.LIZ.o;
                        if (realLiveNoticeStickerView3 != null) {
                            realLiveNoticeStickerView3.setFirstInEdit(false);
                        }
                        LiveNoticeStickerLayout liveNoticeStickerLayout = this.LIZ;
                        liveNoticeStickerLayout.getClass();
                        CreativeMonitorExperiment.LJII("livesdk_live_announce_open", new ALambdaS934S0100000_50(liveNoticeStickerLayout, 165));
                    }
                    RealLiveNoticeStickerView realLiveNoticeStickerView4 = this.LIZ.o;
                    if (realLiveNoticeStickerView4 != null) {
                        realLiveNoticeStickerView4.setTime(realLiveNoticeStickerView4.getInitLiveNoticeTime());
                    }
                    RealLiveNoticeStickerView realLiveNoticeStickerView5 = this.LIZ.o;
                    if (realLiveNoticeStickerView5 != null) {
                        realLiveNoticeStickerView5.setCDEconomyLiveNotice(realLiveNoticeStickerView5.getInitCDEconomyVisibility());
                    }
                    LiveNoticeStickerLayout liveNoticeStickerLayout2 = this.LIZ;
                    RealLiveNoticeStickerView realLiveNoticeStickerView6 = liveNoticeStickerLayout2.o;
                    if (realLiveNoticeStickerView6 != null) {
                        realLiveNoticeStickerView6.o = realLiveNoticeStickerView6.p;
                        realLiveNoticeStickerView6.s = realLiveNoticeStickerView6.f12488t;
                    }
                    LiveCDDatePickerDialog timePickDialog = liveNoticeStickerLayout2.getTimePickDialog();
                    if (timePickDialog != null) {
                        RealLiveNoticeStickerView realLiveNoticeStickerView7 = this.LIZ.o;
                        if (realLiveNoticeStickerView7 != null) {
                            jCurrentTimeMillis2 = realLiveNoticeStickerView7.getInitLiveNoticeTime();
                        } else {
                            jCurrentTimeMillis2 = System.currentTimeMillis();
                        }
                        timePickDialog.setTime(jCurrentTimeMillis2);
                    }
                    this.LIZ.LJI(false);
                }

                @Override // X.InterfaceC1357905Da
                public final void setTime(long j) {
                    RealLiveNoticeStickerView realLiveNoticeStickerView2 = this.LIZ.o;
                    if (realLiveNoticeStickerView2 != null) {
                        realLiveNoticeStickerView2.setTime(j);
                    }
                }

                @Override // X.InterfaceC1357905Da
                public final void LIZ(MotionEvent ev) {
                    Intrinsics.checkNotNullParameter(ev, "ev");
                    LiveCDDatePickerDialog timePickDialog = this.LIZ.getTimePickDialog();
                    if (timePickDialog != null) {
                        timePickDialog.datePickerDialogConfirm();
                    }
                    this.LIZ.LJIIIZ();
                }
            });
        }
        LiveCDDatePickerDialog liveCDDatePickerDialog3 = this.u;
        if (liveCDDatePickerDialog3 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(liveCDDatePickerDialog3);
        }
        LJIIIIZZ();
        int i2 = this.i;
        if (i2 != 1) {
            if (i2 == 2) {
                LIZIZ();
            }
        } else {
            LIZJ();
        }
        LiveCDDatePickerDialog liveCDDatePickerDialog4 = this.u;
        if (liveCDDatePickerDialog4 == null) {
            return;
        }
        liveCDDatePickerDialog4.setDateChangedListener(new C1CU7() { // from class: X.1FI7
            @Override // X.C1CU7
            public final void LIZ(long j, String days, String hours, String minutes) {
                Intrinsics.checkNotNullParameter(days, "days");
                Intrinsics.checkNotNullParameter(hours, "hours");
                Intrinsics.checkNotNullParameter(minutes, "minutes");
                LiveNoticeStickerLayout liveNoticeStickerLayout = this.LIZ;
                liveNoticeStickerLayout.f = j;
                RealLiveNoticeStickerView realLiveNoticeStickerView2 = liveNoticeStickerLayout.o;
                if (realLiveNoticeStickerView2 != null) {
                    realLiveNoticeStickerView2.setTime(j);
                }
            }
        });
    }

    public static void LJ(LiveNoticeStickerLayout liveNoticeStickerLayout, View view) {
        String simpleName;
        liveNoticeStickerLayout.getClass();
        if (Intrinsics.areEqual(view, liveNoticeStickerLayout)) {
            liveNoticeStickerLayout.LJI(false);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(liveNoticeStickerLayout.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.livenoticesticker.w.stickerpanel.LiveNoticeStickerLayout", "com_ss_android_ugc_aweme_livenoticesticker_widget_stickerpanel_LiveNoticeStickerLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LiveNoticeStickerLayout(Context context, AttributeSet attr) throws Throwable {
        super(context, attr);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(attr, "attr");
        this.a = new LinkedHashMap();
        this.k = new C743580SzR(0.0f, 0.0f, 63);
        this.f11082m = 1.0769231f;
        this.n = new C743580SzR(1.0769231f, 1.0769231f, 60);
        this.q = new PointF(0.0f, 0.0f);
        Context context2 = getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        UIUtils.dip2Px(context2, 302.0f);
        Context context3 = getContext();
        Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
        UIUtils.dip2Px(context3, 400.0f);
        Context context4 = getContext();
        Intrinsics.checkNotNullExpressionValue(context4, "getContext(...)");
        this.r = UIUtils.dip2Px(context4, 592.0f);
        String string = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        this.w = string;
        setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), R.color.__res_0x7f060944));
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(getContext()), R.layout.__res_0x7f0d20a9, this, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "null cannot be cast to non-null type android.widget.FrameLayout");
        FrameLayout frameLayout = (FrameLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        this.j = frameLayout;
        if (frameLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("container");
            frameLayout = null;
        }
        addView(frameLayout);
        setVisibility(4);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this, this);
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x012c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIJ(com.ss.android.ugc.aweme.shortvideo.livenotice.RealLiveNoticeStickerView r11, X.C743580SzR r12) {
        /*
            Method dump skipped, instructions count: 324
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.livenoticesticker.widget.stickerpanel.LiveNoticeStickerLayout.LJIIJ(com.ss.android.ugc.aweme.shortvideo.livenotice.RealLiveNoticeStickerView, X.0SzR):void");
    }
}
