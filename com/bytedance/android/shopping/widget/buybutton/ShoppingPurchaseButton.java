package com.bytedance.android.shopping.widget.buybutton;

import X.C01YL;
import X.C0BPW;
import X.C0D6V;
import X.C0DPJ;
import X.C0DPK;
import X.C0DPO;
import X.C0XNL;
import X.C332270Cta;
import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.model.BtmModel;
import com.bytedance.android.ec.base.router.ECRouterManager;
import com.bytedance.android.ec.common.api.IECCommonService;
import com.bytedance.android.ec.core.hybrid.utils.ECLiveHybridUtil;
import com.bytedance.android.ec.core.utils.ECUrlUtil;
import com.bytedance.android.ec.core.utils.ResourceHelper;
import com.bytedance.android.ec.core.utils.SecKillCountDownTimer;
import com.bytedance.android.ec.core.utils.StringUtilsKt;
import com.bytedance.android.ec.core.utils.UICountDown;
import com.bytedance.android.ec.model.ButtonTime;
import com.bytedance.android.ec.model.ButtonTypeKt;
import com.bytedance.android.ec.model.ClickButtonParam;
import com.bytedance.android.ec.model.SingleClickParam;
import com.bytedance.android.ec.model.promotion.ECResultDialogContentVO;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductLink;
import com.bytedance.android.ec.model.sku.SkuActionType;
import com.bytedance.android.ec.model.sku.SkuExtraData;
import com.bytedance.android.ec.model.sku.SkuParams;
import com.bytedance.android.ec.sdk.ECSdk;
import com.bytedance.android.ec.sdk.helper.ECHostUIService;
import com.bytedance.android.ec.sdk.helper.ECMiniAppService;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.commerce.base.dimens.DimensUtilKt;
import com.bytedance.commerce.base.view.ViewKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import t.TimonTransmit;

/* loaded from: classes53.dex */
public final class ShoppingPurchaseButton extends LinearLayout implements C0DPJ, ByteXGenericLifecycleObserver {
    public final View a;
    public final TextView b;
    public final View c;
    public final ViewGroup d;
    public final View e;
    public final C0DPK f;

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_RESUME) {
            resumeCountDown();
        } else if (event == Lifecycle.Event.ON_PAUSE) {
            pauseCountDown();
        } else if (event == Lifecycle.Event.ON_DESTROY) {
            stopCountDown();
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_PAUSE)
    public final void pauseCountDown() {
        SecKillCountDownTimer secKillCountDownTimer = this.f.d;
        if (secKillCountDownTimer != null) {
            secKillCountDownTimer.pause();
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
    public final void resumeCountDown() {
        SecKillCountDownTimer secKillCountDownTimer = this.f.d;
        if (secKillCountDownTimer != null) {
            secKillCountDownTimer.resume();
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public final void stopCountDown() {
        C0DPK c0dpk = this.f;
        SecKillCountDownTimer secKillCountDownTimer = c0dpk.d;
        if (secKillCountDownTimer != null) {
            secKillCountDownTimer.cancel();
        }
        c0dpk.d = null;
        TimonTransmit.android_view_View_post(this, new Runnable() { // from class: X.0B0p
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                if (this.a.getContext() instanceof LifecycleOwner) {
                    Object context = this.a.getContext();
                    Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.lifecycle.LifecycleOwner");
                    ((LifecycleOwner) context).getLifecycle().removeObserver(this.a);
                }
            }
        });
    }

    public final void LJIIJ() {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        View view = this.e;
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        } else {
            marginLayoutParams = null;
        }
        if (marginLayoutParams != null) {
            marginLayoutParams.leftMargin = 0;
            marginLayoutParams.rightMargin = 0;
            marginLayoutParams.topMargin = 0;
            marginLayoutParams.bottomMargin = 0;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, marginLayoutParams);
        }
        this.e.setPadding(0, 0, 0, 0);
    }

    @Override // X.C0DPJ
    public final boolean LJI(String str) {
        return ECMiniAppService.INSTANCE.openMiniApp(getContext(), str);
    }

    @Override // X.C0DPJ
    public void setProductTitleClickListener(View.OnClickListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.a, listener);
    }

    @Override // X.C0DPJ
    public final void LJ(String str) {
        if (str == null) {
            return;
        }
        C332270Cta c332270Cta = C332270Cta.LIZ;
        Context context = getContext();
        c332270Cta.getClass();
        Activity activityLIZ = C332270Cta.LIZ(context);
        if (activityLIZ == null) {
            return;
        }
        C0D6V.LIZ(activityLIZ, str, "");
    }

    @Override // X.C0DPJ
    public final void LJII(String str) throws JSONException {
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        if (str == null) {
            str = "";
        }
        ECLiveHybridUtil.LIZLLL(context, str, null, false, false);
    }

    @Override // X.C0DPJ
    public void setProductAreaVisible(boolean z) {
        if (z) {
            this.a.setVisibility(0);
        } else {
            this.a.setVisibility(8);
        }
    }

    @Override // X.C0DPJ
    public final void LIZLLL(ECResultDialogContentVO appointContent) {
        Intrinsics.checkNotNullParameter(appointContent, "appointContent");
        IECCommonService iECCommonService = (IECCommonService) ECSdk.INSTANCE.getService(IECCommonService.class);
        if (iECCommonService != null) {
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            IECCommonService.DefaultImpls.showResultDialog$default(iECCommonService, context, appointContent, 0, null, null, null, null, 96, null);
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
                CatcherTrace.reportThrowable(e, "c.b.a.sh.w.buy2.sho126", "com_bytedance_android_shopping_widget_buybutton_ShoppingPurchaseButton_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // X.C0DPJ
    public void setBuyButtonClickListener(List<? extends View.OnClickListener> listeners) {
        Intrinsics.checkNotNullParameter(listeners, "listeners");
        Iterator<T> it = ViewKt.getChildren(this.d).iterator();
        int i = 0;
        while (it.hasNext()) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener((View) it.next(), (View.OnClickListener) CollectionsKt___CollectionsKt.getOrNull(listeners, i));
            i++;
        }
    }

    @Override // X.C0DPJ
    public final void LIZJ(C01YL buttonVO) {
        boolean z;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        Object objCreateFailure;
        int i;
        int dp;
        float f;
        Long serverTime;
        Intrinsics.checkNotNullParameter(buttonVO, "buttonVO");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(this.d);
        C0DPK c0dpk = this.f;
        SecKillCountDownTimer secKillCountDownTimer = c0dpk.d;
        if (secKillCountDownTimer != null) {
            secKillCountDownTimer.removeCountDownListener(c0dpk);
        }
        Long endTime = null;
        c0dpk.d = null;
        c0dpk.e = -1;
        String str = buttonVO.LIZ;
        if (str != null && str.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            this.a.setVisibility(8);
        } else {
            this.a.setVisibility(0);
            this.b.setText(buttonVO.LIZ);
        }
        int i2 = 0;
        for (C0DPO c0dpo : buttonVO.LIZIZ) {
            int i3 = i2 + 1;
            boolean zIsMatchPurchase = ButtonTypeKt.isMatchPurchase(c0dpo.LJFF);
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            C0BPW c0bpw = new C0BPW(context, zIsMatchPurchase);
            c0bpw.getBuyText().setText(c0dpo.LIZ);
            String str2 = c0dpo.LIZIZ;
            if (str2 != null && str2.length() != 0) {
                c0bpw.getSubBuyText().setVisibility(0);
                View subBuyTextContainer = c0bpw.getSubBuyTextContainer();
                if (subBuyTextContainer != null) {
                    subBuyTextContainer.setVisibility(0);
                }
                View triangleView = c0bpw.getTriangleView();
                if (triangleView != null) {
                    triangleView.setVisibility(0);
                }
                c0bpw.getSubBuyText().setText(c0dpo.LIZIZ);
            } else {
                c0bpw.getSubBuyText().setVisibility(8);
                View subBuyTextContainer2 = c0bpw.getSubBuyTextContainer();
                if (subBuyTextContainer2 != null) {
                    subBuyTextContainer2.setVisibility(8);
                }
                View triangleView2 = c0bpw.getTriangleView();
                if (triangleView2 != null) {
                    triangleView2.setVisibility(8);
                }
                View buyTextContainer = c0bpw.getBuyTextContainer();
                if (buyTextContainer != null) {
                    ViewGroup.LayoutParams layoutParams = buyTextContainer.getLayoutParams();
                    if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
                        marginLayoutParams.topMargin = 0;
                        marginLayoutParams.rightMargin = 0;
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(buyTextContainer, marginLayoutParams);
                    }
                }
            }
            try {
                objCreateFailure = Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(c0dpo.LIZJ));
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.sh.w.buy2.sho126", "pacol", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            if (Result.m1872isFailureimpl(objCreateFailure)) {
                objCreateFailure = endTime;
            }
            Integer num = (Integer) objCreateFailure;
            if (num != null) {
                int iIntValue = num.intValue();
                c0bpw.getBuyText().setTextColor(iIntValue);
                if (!zIsMatchPurchase) {
                    c0bpw.getSubBuyText().setTextColor(iIntValue);
                }
            }
            Integer num2 = c0dpo.LJI;
            if (num2 != null) {
                c0bpw.getProductButtonContainer().setBackgroundResource(num2.intValue());
            }
            if (ButtonTypeKt.isDepositPresalePromotion(c0dpo.LJFF)) {
                C0DPK c0dpk2 = this.f;
                ButtonTime buttonTime = c0dpo.LJ;
                if (buttonTime != null) {
                    serverTime = buttonTime.getServerTime();
                } else {
                    serverTime = endTime;
                }
                ButtonTime buttonTime2 = c0dpo.LJ;
                if (buttonTime2 != null) {
                    endTime = buttonTime2.getEndTime();
                }
                c0dpk2.getClass();
                if (serverTime != null) {
                    serverTime.longValue();
                    if (endTime != null) {
                        endTime.longValue();
                        if (c0dpk2.d == null) {
                            TimeUnit timeUnit = TimeUnit.SECONDS;
                            SecKillCountDownTimer secKillCountDownTimer2 = new SecKillCountDownTimer(timeUnit.toMillis(endTime.longValue() - serverTime.longValue()), timeUnit.toMillis(1L), c0dpk2);
                            c0dpk2.d = secKillCountDownTimer2;
                            secKillCountDownTimer2.start();
                            c0dpk2.e = i2;
                        }
                    }
                }
            }
            Boolean bool = c0dpo.LIZLLL;
            if (bool != null) {
                if (bool.booleanValue()) {
                    f = 0.5f;
                } else {
                    f = 1.0f;
                }
                c0bpw.setAlpha(f);
            }
            ViewGroup viewGroup = this.d;
            if (zIsMatchPurchase) {
                i = 50;
            } else {
                i = 44;
            }
            LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(0, DimensUtilKt.getDp(Integer.valueOf(i)), 1.0f);
            if (i2 > 0) {
                dp = DimensUtilKt.getDp(9);
            } else {
                dp = 0;
            }
            layoutParams2.setMarginStart(dp);
            viewGroup.addView(c0bpw, layoutParams2);
            i2 = i3;
            endTime = null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:105:0x02a2  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x02ac  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x02d2  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x02da  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x02f0  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x02f8  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x0300  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0308  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x0330  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x0338  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x0346 A[PHI: r20
      0x0346: PHI (r20v3 long) = (r20v2 long), (r20v9 long) binds: [B:142:0x0342, B:101:0x0296] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:147:0x034c A[PHI: r18 r20
      0x034c: PHI (r18v3 long) = (r18v2 long), (r18v8 long) binds: [B:145:0x0348, B:104:0x02a0] A[DONT_GENERATE, DONT_INLINE]
      0x034c: PHI (r20v4 long) = (r20v3 long), (r20v8 long) binds: [B:145:0x0348, B:104:0x02a0] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:150:0x0352 A[PHI: r16 r18 r20
      0x0352: PHI (r16v4 long) = (r16v3 long), (r16v7 long) binds: [B:148:0x034e, B:107:0x02aa] A[DONT_GENERATE, DONT_INLINE]
      0x0352: PHI (r18v4 long) = (r18v3 long), (r18v7 long) binds: [B:148:0x034e, B:107:0x02aa] A[DONT_GENERATE, DONT_INLINE]
      0x0352: PHI (r20v5 long) = (r20v4 long), (r20v7 long) binds: [B:148:0x034e, B:107:0x02aa] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x006b A[PHI: r18
      0x006b: PHI (r18v14 java.lang.String) = (r18v0 java.lang.String), (r18v15 java.lang.String) binds: [B:27:0x0069, B:25:0x0065] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0071 A[PHI: r18
      0x0071: PHI (r18v13 java.lang.String) = (r18v0 java.lang.String), (r18v14 java.lang.String) binds: [B:27:0x0069, B:29:0x006f] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIIZ(X.C0DPI r60) {
        /*
            Method dump skipped, instructions count: 950
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.shopping.widget.buybutton.ShoppingPurchaseButton.LJIIIZ(X.0DPI):void");
    }

    @Override // X.C0DPJ
    public final void LJIIIIZZ(Integer num, String str) {
        if (StringUtilsKt.isNonNullOrEmpty(str)) {
            ECHostUIService eCHostUIService = ECHostUIService.INSTANCE;
            Context context = getContext();
            if (str == null) {
                str = "";
            }
            eCHostUIService.showToast(context, str, false, false);
            return;
        }
        if (num == null) {
            return;
        }
        ECHostUIService eCHostUIService2 = ECHostUIService.INSTANCE;
        Context context2 = getContext();
        ResourceHelper.Companion companion = ResourceHelper.Companion;
        Context context3 = getContext();
        Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
        eCHostUIService2.showToast(context2, companion.getString(context3, num.intValue(), new Object[0]), false, false);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ShoppingPurchaseButton(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.f = new C0DPK(this);
        LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d340c, this);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.uu2);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.a = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.qm__res_0x7f0a6e6c);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.b = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.uub);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.c = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.tx_);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        this.d = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.a7o);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
        this.e = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
    }

    @Override // X.C0DPJ
    public final void LJFF(int i, long j) {
        C0BPW c0bpw;
        if (i < 0) {
            return;
        }
        View childAt = this.d.getChildAt(i);
        if ((childAt instanceof C0BPW) && (c0bpw = (C0BPW) childAt) != null) {
            UICountDown.Companion companion = UICountDown.Companion;
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            UICountDown countDown = companion.getCountDown(context, j, false);
            if (c0bpw.getSubBuyText().getVisibility() != 0) {
                c0bpw.getSubBuyText().setVisibility(0);
            }
            if (countDown.getDay() > 0) {
                TextView subBuyText = c0bpw.getSubBuyText();
                ResourceHelper.Companion companion2 = ResourceHelper.Companion;
                Context context2 = getContext();
                Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                subBuyText.setText(companion2.getString(context2, R.string.__res_0x7f1182e3, Integer.valueOf(countDown.getDay()), countDown.getHourString(), countDown.getMinuteString(), countDown.getSecondString()));
                return;
            }
            TextView subBuyText2 = c0bpw.getSubBuyText();
            ResourceHelper.Companion companion3 = ResourceHelper.Companion;
            Context context3 = getContext();
            Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
            subBuyText2.setText(companion3.getString(context3, R.string.__res_0x7f1182e2, countDown.getHourString(), countDown.getMinuteString(), countDown.getSecondString()));
        }
    }

    @Override // X.C0DPJ
    public final void LIZIZ(String str, Map<String, String> params, Map<String, String> mergeParams) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(mergeParams, "mergeParams");
        if (str == null) {
            return;
        }
        Uri uriReplaceOrAppendParameter = Uri.parse(str);
        for (Map.Entry<String, String> entry : params.entrySet()) {
            String key = entry.getKey();
            String value = entry.getValue();
            if (!mergeParams.containsKey(key)) {
                ECUrlUtil eCUrlUtil = ECUrlUtil.INSTANCE;
                Intrinsics.checkNotNull(uriReplaceOrAppendParameter);
                uriReplaceOrAppendParameter = eCUrlUtil.replaceOrAppendParameter(uriReplaceOrAppendParameter, key, value);
            }
        }
        String string = uriReplaceOrAppendParameter.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        for (Map.Entry<String, String> entry2 : mergeParams.entrySet()) {
            string = ECUrlUtil.INSTANCE.replaceOrAppendUriParameter(string, entry2.getKey(), entry2.getValue());
        }
        ECRouterManager eCRouterManager = ECRouterManager.INSTANCE;
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        eCRouterManager.open(context, Uri.parse(string), false, false);
    }

    @Override // X.C0DPJ
    public final void LIZ(SingleClickParam singleClickParam, ClickButtonParam param, BtmModel btmModel) {
        FragmentActivity fragmentActivity;
        FragmentManager supportFragmentManager;
        IECCommonService iECCommonService;
        Intrinsics.checkNotNullParameter(singleClickParam, "singleClickParam");
        Intrinsics.checkNotNullParameter(param, "param");
        Intrinsics.checkNotNullParameter(btmModel, "btmModel");
        C332270Cta.LIZ.getClass();
        Activity activityLIZIZ = C332270Cta.LIZIZ(this);
        String h5Url = null;
        if ((activityLIZIZ instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) activityLIZIZ) != null && (supportFragmentManager = fragmentActivity.getSupportFragmentManager()) != null && (iECCommonService = (IECCommonService) ECSdk.INSTANCE.getService(IECCommonService.class)) != null) {
            PromotionProductLink links = singleClickParam.getLinks();
            if (links != null) {
                h5Url = links.getH5Url();
            }
            boolean applyCoupon = singleClickParam.getApplyCoupon();
            String schema = param.getSchema();
            String promotionId = param.getPromotionId();
            String str = "";
            if (promotionId == null) {
                promotionId = "";
            }
            String productId = param.getProductId();
            int actionType = SkuActionType.INSTANCE.getActionType(5L, false, null);
            String authorId = param.getAuthorId();
            if (authorId == null) {
                authorId = "";
            }
            String secAuthorId = param.getSecAuthorId();
            if (secAuthorId == null) {
                secAuthorId = "";
            }
            String groupId = param.getGroupId();
            String shopId = param.getShopId();
            String roomId = param.getRoomId();
            boolean zIsGroupBuy = ButtonTypeKt.isGroupBuy(singleClickParam.getButtonType());
            SkuExtraData skuExtraData = new SkuExtraData(null, null, false, null, null, null, null, null, null, null, param.getMarketingChannel(), null, null);
            String entranceInfo = param.getEntranceInfo();
            Pair[] pairArr = new Pair[1];
            String enterFrom = param.getEnterFrom();
            if (enterFrom != null) {
                str = enterFrom;
            }
            pairArr[0] = TuplesKt.to("source_3d", str);
            HashMap mapHashMapOf = MapsKt__MapsKt.hashMapOf(pairArr);
            IECCommonService.DefaultImpls.showSkuPanel$default(iECCommonService, supportFragmentManager, new SkuParams(null, skuExtraData, null, Boolean.FALSE, null, -1, null, null, null, false, false, "", 0, false, productId, promotionId, param.getPromotionSource(), true, shopId, null, authorId, secAuthorId, "", groupId, roomId, zIsGroupBuy, actionType, 601, null, h5Url, applyCoupon ? 1 : 0, schema, null, null, null, null, 0, null, null, null, null, 0, null, null, null, null, false, 0, null, null, 0, null, 0, null, 0.5f, null, null, null, null, null, null, entranceInfo, null, mapHashMapOf, null, "", null, 0L, "ShoppingPurchaseButton-openSkuPanel", null, null, null, null, null, false, null, null, null, null, null, null, MapsKt__MapsKt.emptyMap(), 0, 0, false, null, "", "", false, null, null, null, null, null, null, null, null), null, btmModel, null, null, null, null, null, null, null, 0, null, null, 14336, null);
        }
    }
}
