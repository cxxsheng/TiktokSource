package com.ss.android.ugc.aweme.notification.general.view;

import X.C0X2C;
import X.C0X2D;
import X.C0X2F;
import X.C0XNL;
import X.C1291504uk;
import X.C158S;
import X.ViewOnTouchListenerC1362880lSd;
import Y.AConsumerS107S0100000_20;
import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.LinearInterpolator;
import android.view.animation.RotateAnimation;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.Space;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.lighten.core.ISmartImageView;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.converter.BaseImageUrlModel;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.experiment.GeneralNoticeModuleOptExperiment;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS102S1200000_20;
import kotlin.jvm.internal.ALambdaS68S1300000_41;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class GeneralNotificationButtonView extends FrameLayout {
    public static final /* synthetic */ int b = 0;
    public Map<Integer, View> a;

    @Override // android.view.View
    public final void onFinishInflate() {
        super.onFinishInflate();
    }

    public final View LIZ(int i) {
        if (this.a == null) {
            this.a = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this.a.get(Integer.valueOf(i));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, i);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                this.a.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.no.gen.v.GeneralNotificationButtonView", "com_ss_android_ugc_aweme_notification_general_view_GeneralNotificationButtonView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GeneralNotificationButtonView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = new LinkedHashMap();
        LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d04ff, this);
    }

    public static BaseImageUrlModel LIZIZ(UrlModel urlModel, UrlModel urlModel2) {
        List<String> urlList = null;
        if (TiktokSkinHelper.isNightMode()) {
            if (urlModel != null) {
                urlList = urlModel.getUrlList();
            }
            return new BaseImageUrlModel(urlList);
        }
        if (urlModel2 != null) {
            urlList = urlModel2.getUrlList();
        }
        return new BaseImageUrlModel(urlList);
    }

    public final void LIZJ(int i, final C0X2F c0x2f, final String nid, C0X2C c0x2c) {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        String strLIZJ;
        UrlModel urlModelLIZ;
        int iLIZ;
        Intrinsics.checkNotNullParameter(nid, "nid");
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        UrlModel urlModelLIZIZ = null;
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        } else {
            marginLayoutParams = null;
        }
        int i2 = 20;
        if (marginLayoutParams != null) {
            if (GeneralNoticeModuleOptExperiment.LIZ() && c0x2f == null) {
                iLIZ = 0;
            } else {
                iLIZ = C1291504uk.LIZ(20);
            }
            marginLayoutParams.bottomMargin = iLIZ;
            marginLayoutParams.leftMargin = C1291504uk.LIZ(16);
            marginLayoutParams.rightMargin = C1291504uk.LIZ(16);
        }
        if (c0x2f != null) {
            c0x2f.LJ(i);
        }
        int i3 = R.id.cvj;
        LIZ(R.id.cvj).setVisibility(8);
        LIZ(R.id.hqd).setVisibility(8);
        LIZ(R.id.l7m).setVisibility(8);
        StringBuilder sb = StringBuilderCache.get();
        sb.append(i);
        sb.append(",setData cause struct is ");
        sb.append(c0x2f);
        sb.append(",actionRsp:");
        sb.append(c0x2c);
        IMLog.i("GeneralNotificationButtonView", StringBuilderCache.release(sb));
        if (c0x2f == null) {
            return;
        }
        if (i != -1) {
            if (i != 0) {
                if (i != 1) {
                    if (i == 2) {
                        LIZ(R.id.hqd).setVisibility(0);
                        ((ImageView) LIZ(R.id.nli)).setVisibility(4);
                        LIZ(R.id.xh6).setVisibility(0);
                        ((TextView) LIZ(R.id.xh6)).setText("操作失败");
                        LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(R.drawable.__res_0x7f080941);
                        lightenImageRequestBuilderLoad.into((ISmartImageView) LIZ(R.id.nli));
                        lightenImageRequestBuilderLoad.display();
                        return;
                    }
                    return;
                }
                LIZ(R.id.hqd).setVisibility(0);
                ((ImageView) LIZ(R.id.nli)).setVisibility(0);
                LIZ(R.id.xh6).setVisibility(0);
                TextView textView = (TextView) LIZ(R.id.xh6);
                if (c0x2c == null || (strLIZJ = c0x2c.LIZJ()) == null) {
                    strLIZJ = "操作成功";
                }
                textView.setText(strLIZJ);
                if (c0x2c != null) {
                    urlModelLIZ = c0x2c.LIZ();
                    urlModelLIZIZ = c0x2c.LIZIZ();
                } else {
                    urlModelLIZ = null;
                }
                LightenImageRequestBuilder lightenImageRequestBuilderLoad2 = Lighten.load(LIZIZ(urlModelLIZ, urlModelLIZIZ));
                lightenImageRequestBuilderLoad2.into((ISmartImageView) LIZ(R.id.nli));
                lightenImageRequestBuilderLoad2.display();
                return;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews((ViewGroup) LIZ(R.id.cvj));
            List<C0X2D> listLIZ = c0x2f.LIZ();
            if (listLIZ == null) {
                return;
            }
            LIZ(R.id.cvj).setVisibility(0);
            int i4 = 0;
            for (Object obj : listLIZ) {
                int i5 = i4 + 1;
                if (i4 < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                final C0X2D c0x2d = (C0X2D) obj;
                if (i4 != 0) {
                    ((ViewGroup) LIZ(i3)).addView(new Space(getContext()), new LinearLayout.LayoutParams(C1291504uk.LIZ(12), -1));
                }
                ViewGroup viewGroup = (ViewGroup) LIZ(i3);
                final LinearLayout linearLayout = new LinearLayout(getContext());
                linearLayout.setOrientation(0);
                linearLayout.setGravity(17);
                GradientDrawable gradientDrawable = new GradientDrawable();
                gradientDrawable.setShape(0);
                gradientDrawable.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(linearLayout.getContext(), R.color.transparent));
                gradientDrawable.setStroke(C1291504uk.LIZ(Double.valueOf(0.5d)), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(linearLayout.getContext(), R.color.__res_0x7f060187));
                gradientDrawable.setCornerRadius(C1291504uk.LIZ(2));
                linearLayout.setBackground(gradientDrawable);
                SmartImageView smartImageView = new SmartImageView(linearLayout.getContext());
                LightenImageRequestBuilder lightenImageRequestBuilderLoad3 = Lighten.load(LIZIZ(c0x2d.LIZ(), c0x2d.LIZIZ()));
                lightenImageRequestBuilderLoad3.into(smartImageView);
                lightenImageRequestBuilderLoad3.display();
                Integer numValueOf = Integer.valueOf(i2);
                linearLayout.addView(smartImageView, new LinearLayout.LayoutParams(C1291504uk.LIZ(numValueOf), C1291504uk.LIZ(numValueOf)));
                linearLayout.addView(new Space(linearLayout.getContext()), new LinearLayout.LayoutParams(C1291504uk.LIZ(4), 0));
                TextView textView2 = new TextView(linearLayout.getContext());
                textView2.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(textView2.getContext(), R.color.__res_0x7f060198));
                textView2.setTextSize(1, 13.0f);
                textView2.setText(c0x2d.LIZJ());
                linearLayout.addView(textView2, new LinearLayout.LayoutParams(-2, -2));
                new ViewOnTouchListenerC1362880lSd().LIZ(linearLayout);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(linearLayout, new View.OnClickListener() { // from class: com.ss.android.ugc.aweme.notification.general.view.GeneralNotificationButtonView$createOneButton$1$3
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        ViewEventTracker.onViewClick(view);
                        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                            LIZ(this, view);
                        } else {
                            OperateMonitor.onClick(view, GeneralNotificationButtonView$createOneButton$1$3.class.getName());
                            LIZ(this, view);
                        }
                    }

                    public static void LIZ(GeneralNotificationButtonView$createOneButton$1$3 generalNotificationButtonView$createOneButton$1$3, View view) {
                        String simpleName = null;
                        generalNotificationButtonView$createOneButton$1$3.a.LIZJ(-1, c0x2f, nid, null);
                        C158S.b.dispatchAction(nid, c0x2f.LIZLLL(), c0x2f.LIZIZ(), c0x2d.LIZLLL()).delay(0L, TimeUnit.SECONDS).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS107S0100000_20((Function1) new ALambdaS68S1300000_41(generalNotificationButtonView$createOneButton$1$3.a, c0x2f, nid, linearLayout, 2), 43), new AConsumerS107S0100000_20((Function1) new ALambdaS102S1200000_20(generalNotificationButtonView$createOneButton$1$3.a, c0x2f, nid, 6), 43));
                        try {
                            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                String strLIZ = v2.LIZ();
                                StringBuilder sb2 = new StringBuilder();
                                sb2.append(System.currentTimeMillis());
                                sb2.append(",2,");
                                sb2.append(generalNotificationButtonView$createOneButton$1$3.toString());
                                sb2.append(',');
                                if (view != null) {
                                    simpleName = view.getClass().getSimpleName();
                                }
                                sb2.append(simpleName);
                                sb2.append(',');
                                sb2.append(strLIZ);
                                C0XNL.LIZJ.LIZ(sb2.toString());
                            }
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.no.gen.v.GeneralNotificationButtonView$createOneButton$1$3", "com_ss_android_ugc_aweme_notification_general_view_GeneralNotificationButtonView$createOneButton$1$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                        }
                    }
                });
                LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(0, C1291504uk.LIZ(36));
                layoutParams2.weight = 1.0f;
                viewGroup.addView(linearLayout, layoutParams2);
                i4 = i5;
                i2 = 20;
                i3 = R.id.cvj;
            }
            return;
        }
        LIZ(R.id.l7m).setVisibility(0);
        ((ImageView) LIZ(R.id.y04)).setVisibility(0);
        View viewLIZ = LIZ(R.id.y04);
        Animation animation = viewLIZ.getAnimation();
        if (animation != null) {
            animation.cancel();
        }
        viewLIZ.clearAnimation();
        View viewLIZ2 = LIZ(R.id.y04);
        RotateAnimation rotateAnimation = new RotateAnimation(0.0f, 360.0f, 1, 0.5f, 1, 0.5f);
        rotateAnimation.setDuration(800);
        rotateAnimation.setFillAfter(true);
        rotateAnimation.setInterpolator(new LinearInterpolator());
        rotateAnimation.setRepeatMode(1);
        rotateAnimation.setRepeatCount(-1);
        rotateAnimation.setAnimationListener(null);
        viewLIZ2.startAnimation(rotateAnimation);
    }
}
