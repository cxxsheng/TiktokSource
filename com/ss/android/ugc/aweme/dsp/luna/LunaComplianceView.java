package com.ss.android.ugc.aweme.dsp.luna;

import X.C0XNL;
import X.C1098904Bk;
import X.C12P2;
import X.C12PT;
import X.C12X8;
import X.C12XE;
import X.C12YJ;
import X.C19813812Xl;
import X.C19883912kE;
import X.InterfaceC2193541AmL;
import Y.ACListenerS16S0200000_2;
import Y.AConsumerS126S0100000_39;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.text.TextPaint;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.ugc.aweme.dito.utils.DitoUIUtils;
import com.bytedance.ies.ugc.aweme.network.ext.RxExtKt;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.abtest.bean.DownloadComplianceKeysChangeAB;
import com.ss.android.ugc.aweme.apibean.LunaComplianceInfo;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import com.ss.android.ugc.aweme.dsp.download.ILunaDownloadButton;
import com.ss.android.ugc.aweme.dsp.download.LunaDownloadUtils;
import com.ss.android.ugc.aweme.dsp.luna.LunaComplianceView;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import defpackage.v2;
import io.reactivex.disposables.Disposable;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS120S1200000_39;
import kotlin.jvm.internal.ALambdaS512S0200000_39;
import kotlin.jvm.internal.ALambdaS615S0200000_39;
import kotlin.jvm.internal.ALambdaS923S0100000_39;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes35.dex */
public final class LunaComplianceView extends LinearLayout implements C12YJ {
    public final DmtTextView a;
    public final DmtTextView b;
    public final DmtTextView c;
    public final DmtTextView d;
    public final DmtTextView e;
    public final DuxTextView f;
    public final DuxTextView g;
    public final DuxTextView h;
    public final LinearLayout i;
    public LifecycleOwner j;
    public LunaApkInfo k;
    public LunaApkInfo l;

    /* renamed from: m, reason: collision with root package name */
    public Function2<? super LunaApkInfo, ? super LunaApkInfo, Unit> f9591m;
    public Disposable n;
    public final int o;
    public InterfaceC2193541AmL p;

    @Override // X.C12YJ
    public final LunaComplianceView LIZ() {
        return this;
    }

    public LifecycleOwner getLifecycleOwner() {
        return this.j;
    }

    public final void setIPlayPage(InterfaceC2193541AmL page) {
        Intrinsics.checkNotNullParameter(page, "page");
        this.p = page;
    }

    @Override // X.C12YJ
    public void setLifecycleOwner(LifecycleOwner lifecycleOwner) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        this.j = lifecycleOwner;
    }

    public final void setComplianceInfoListener(Function2<? super LunaApkInfo, ? super LunaApkInfo, Unit> function2) {
        this.f9591m = function2;
        LunaApkInfo lunaApkInfo = this.k;
        if (lunaApkInfo != null && function2 != null) {
            function2.invoke(lunaApkInfo, this.l);
        }
    }

    private final void setAllTextColor(ViewGroup viewGroup) {
        for (View view : DitoUIUtils.INSTANCE.getChildren(viewGroup)) {
            if (view instanceof ViewGroup) {
                setAllTextColor((ViewGroup) view);
            } else if (view instanceof TextView) {
                ((TextView) view).setTextColor(this.o);
            }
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ds.lun.LunaComplianceView", "com_ss_android_ugc_aweme_dsp_luna_LunaComplianceView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LJ(LunaApkInfo lunaApkInfo) {
        LunaComplianceInfo lunaComplianceInfo;
        CharSequence text;
        CharSequence text2;
        CharSequence text3;
        CharSequence text4;
        CharSequence text5;
        CharSequence text6;
        this.k = lunaApkInfo;
        CharSequence text7 = null;
        if (lunaApkInfo != null && (lunaComplianceInfo = lunaApkInfo.a) != null && C19813812Xl.LIZ(lunaApkInfo)) {
            setVisibility(0);
            DmtTextView dmtTextView = this.a;
            if (dmtTextView != null) {
                String strLIZJ = lunaComplianceInfo.LIZJ();
                if (strLIZJ == null) {
                    strLIZJ = "汽水音乐";
                }
                dmtTextView.setText(strLIZJ);
            }
            DmtTextView dmtTextView2 = this.b;
            if (dmtTextView2 != null) {
                Resources resources = getResources();
                Object[] objArr = new Object[1];
                String strLJIILIIL = lunaComplianceInfo.LJIILIIL();
                if (strLJIILIIL == null) {
                    strLJIILIIL = "";
                }
                objArr[0] = strLJIILIIL;
                dmtTextView2.setText(resources.getString(R.string.__res_0x7f1125fb, objArr));
            }
            DmtTextView dmtTextView3 = this.d;
            if (dmtTextView3 != null) {
                String strLJI = lunaComplianceInfo.LJI();
                if (strLJI == null) {
                    strLJI = "隐私政策";
                }
                dmtTextView3.setText(strLJI);
            }
            DmtTextView dmtTextView4 = this.e;
            if (dmtTextView4 != null) {
                String strLJIIIIZZ = lunaComplianceInfo.LJIIIIZZ();
                if (strLJIIIIZZ == null) {
                    strLJIIIIZZ = "应用权限";
                }
                dmtTextView4.setText(strLJIIIIZZ);
            }
            DuxTextView duxTextView = this.f;
            if (duxTextView != null) {
                String strLIZLLL = lunaComplianceInfo.LIZLLL();
                if (strLIZLLL == null) {
                    strLIZLLL = "产品功能";
                }
                duxTextView.setText(strLIZLLL);
            }
            DuxTextView duxTextView2 = this.g;
            String str = "北京字节跳动科技有限公司";
            if (duxTextView2 != null) {
                String strLIZIZ = lunaComplianceInfo.LIZIZ();
                if (strLIZIZ == null) {
                    strLIZIZ = "北京字节跳动科技有限公司";
                }
                duxTextView2.setText(strLIZIZ);
            }
            DuxTextView duxTextView3 = this.h;
            if (duxTextView3 != null) {
                Resources resources2 = getResources();
                Object[] objArr2 = new Object[1];
                String strLJIIJ = lunaComplianceInfo.LJIIJ();
                if (strLJIIJ == null) {
                    strLJIIJ = "备案信息";
                }
                objArr2[0] = strLJIIJ;
                duxTextView3.setText(resources2.getString(R.string.__res_0x7f1125fb, objArr2));
            }
            DmtTextView dmtTextView5 = this.c;
            if (dmtTextView5 != null) {
                Resources resources3 = getResources();
                Object[] objArr3 = new Object[1];
                String strLIZIZ2 = lunaComplianceInfo.LIZIZ();
                if (strLIZIZ2 != null) {
                    str = strLIZIZ2;
                }
                objArr3[0] = str;
                dmtTextView5.setText(resources3.getString(R.string.__res_0x7f1125fb, objArr3));
            }
            if (DownloadComplianceKeysChangeAB.LIZ()) {
                DuxTextView duxTextView4 = this.h;
                if (duxTextView4 != null) {
                    duxTextView4.setVisibility(0);
                }
            } else {
                DuxTextView duxTextView5 = this.h;
                if (duxTextView5 != null) {
                    duxTextView5.setVisibility(8);
                }
            }
            DmtTextView dmtTextView6 = this.a;
            if (dmtTextView6 != null) {
                text = dmtTextView6.getText();
            } else {
                text = null;
            }
            float fLIZLLL = LIZLLL(dmtTextView6, text);
            DmtTextView dmtTextView7 = this.c;
            if (dmtTextView7 != null) {
                text2 = dmtTextView7.getText();
            } else {
                text2 = null;
            }
            float fLIZLLL2 = fLIZLLL + LIZLLL(dmtTextView7, text2);
            DmtTextView dmtTextView8 = this.b;
            if (dmtTextView8 != null) {
                text3 = dmtTextView8.getText();
            } else {
                text3 = null;
            }
            float fLIZLLL3 = fLIZLLL2 + LIZLLL(dmtTextView8, text3);
            DmtTextView dmtTextView9 = this.e;
            if (dmtTextView9 != null) {
                text4 = dmtTextView9.getText();
            } else {
                text4 = null;
            }
            float fLIZLLL4 = fLIZLLL3 + LIZLLL(dmtTextView9, text4);
            DmtTextView dmtTextView10 = this.d;
            if (dmtTextView10 != null) {
                text5 = dmtTextView10.getText();
            } else {
                text5 = null;
            }
            float fLIZLLL5 = fLIZLLL4 + LIZLLL(dmtTextView10, text5);
            DuxTextView duxTextView6 = this.f;
            if (duxTextView6 != null) {
                text6 = duxTextView6.getText();
            } else {
                text6 = null;
            }
            float fLIZLLL6 = fLIZLLL5 + LIZLLL(duxTextView6, text6);
            DmtTextView dmtTextView11 = this.a;
            if (dmtTextView11 != null) {
                text7 = dmtTextView11.getText();
            }
            if (fLIZLLL6 + LIZLLL(dmtTextView11, text7) <= ScreenUtils.getScreenWidth(getContext()) - C1098904Bk.LIZIZ(24)) {
                DmtTextView dmtTextView12 = this.c;
                if (dmtTextView12 != null) {
                    dmtTextView12.setVisibility(0);
                }
                DuxTextView duxTextView7 = this.g;
                if (duxTextView7 != null) {
                    duxTextView7.setVisibility(8);
                }
                InterfaceC2193541AmL interfaceC2193541AmL = this.p;
                if (interfaceC2193541AmL != null) {
                    interfaceC2193541AmL.Ge(false);
                }
            } else {
                DmtTextView dmtTextView13 = this.c;
                if (dmtTextView13 != null) {
                    dmtTextView13.setVisibility(8);
                }
                DuxTextView duxTextView8 = this.g;
                if (duxTextView8 != null) {
                    duxTextView8.setVisibility(0);
                }
                InterfaceC2193541AmL interfaceC2193541AmL2 = this.p;
                if (interfaceC2193541AmL2 != null) {
                    interfaceC2193541AmL2.Ge(true);
                }
            }
            DmtTextView dmtTextView14 = this.d;
            if (dmtTextView14 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(dmtTextView14, new ACListenerS16S0200000_2(lunaComplianceInfo, this, 455));
            }
            DmtTextView dmtTextView15 = this.e;
            if (dmtTextView15 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(dmtTextView15, new ACListenerS16S0200000_2(lunaComplianceInfo, this, 456));
            }
            DuxTextView duxTextView9 = this.f;
            if (duxTextView9 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxTextView9, new ACListenerS16S0200000_2(lunaComplianceInfo, this, 457));
            }
            DuxTextView duxTextView10 = this.h;
            if (duxTextView10 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxTextView10, new ACListenerS16S0200000_2(lunaComplianceInfo, this, 458));
            }
            setAllTextColor(this);
            return;
        }
        setVisibility(4);
    }

    public static float LIZLLL(AppCompatTextView appCompatTextView, CharSequence charSequence) {
        TextPaint paint;
        if (appCompatTextView != null && (paint = appCompatTextView.getPaint()) != null) {
            if (charSequence == null) {
                charSequence = "";
            }
            return paint.measureText(charSequence.toString());
        }
        return 0.0f;
    }

    @Override // android.view.View
    public final void onVisibilityChanged(View changedView, int i) {
        Intrinsics.checkNotNullParameter(changedView, "changedView");
        if (getVisibility() == 0) {
            LunaApkInfo lunaApkInfo = this.k;
            if (lunaApkInfo != null && C19813812Xl.LIZ(lunaApkInfo)) {
                return;
            }
            setVisibility(4);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LunaComplianceView(Context context, AttributeSet attributeSet) throws Throwable {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.o = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(context.getResources(), R.color.__res_0x7f060192);
        setOrientation(1);
        setGravity(17);
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, new int[]{R.attr.__res_0x7f04011e, R.attr.__res_0x7f04041d, R.attr.__res_0x7f04041e, R.attr.__res_0x7f040972, R.attr.__res_0x7f040974});
            Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
            int resourceId = typedArrayObtainStyledAttributes.getResourceId(1, R.layout.__res_0x7f0d2402);
            this.o = typedArrayObtainStyledAttributes.getColor(2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(context.getResources(), R.color.__res_0x7f060192));
            if (resourceId == R.layout.__res_0x7f0d2402) {
                final float dimension = typedArrayObtainStyledAttributes.getDimension(4, 0.0f);
                final float dimension2 = typedArrayObtainStyledAttributes.getDimension(3, 0.0f);
                final boolean z = typedArrayObtainStyledAttributes.getBoolean(0, false);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(getViewTreeObserver(), new ViewTreeObserver.OnGlobalLayoutListener() { // from class: X.0O42
                    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
                    public final void onGlobalLayout() {
                        ConstraintLayout.LayoutParams layoutParams;
                        ViewGroup.LayoutParams layoutParams2 = this.a.getLayoutParams();
                        if ((layoutParams2 instanceof ConstraintLayout.LayoutParams) && (layoutParams = (ConstraintLayout.LayoutParams) layoutParams2) != null) {
                            LunaComplianceView lunaComplianceView = this.a;
                            boolean z2 = z;
                            float f = dimension;
                            float f2 = dimension2;
                            ConstraintLayout.LayoutParams layoutParams3 = new ConstraintLayout.LayoutParams(layoutParams);
                            if (z2) {
                                lunaComplianceView.setPadding(lunaComplianceView.getPaddingLeft(), (int) f, lunaComplianceView.getPaddingRight(), (int) f2);
                            }
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(lunaComplianceView, layoutParams3);
                        }
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnGlobalLayoutListener(this.a.getViewTreeObserver(), this);
                    }
                });
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), resourceId, this, true);
            typedArrayObtainStyledAttributes.recycle();
        }
        DmtTextView dmtTextView = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._16r_res_0x7f0ab6e6);
        this.a = dmtTextView;
        if (dmtTextView != null) {
            dmtTextView.setTextColor(this.o);
        }
        DmtTextView dmtTextView2 = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._16y_res_0x7f0ab6ed);
        this.b = dmtTextView2;
        if (dmtTextView2 != null) {
            dmtTextView2.setTextColor(this.o);
        }
        DmtTextView dmtTextView3 = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._16s_res_0x7f0ab6e7);
        this.c = dmtTextView3;
        if (dmtTextView3 != null) {
            dmtTextView3.setTextColor(this.o);
        }
        DmtTextView dmtTextView4 = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._16v_res_0x7f0ab6ea);
        this.d = dmtTextView4;
        if (dmtTextView4 != null) {
            dmtTextView4.setTextColor(this.o);
        }
        DmtTextView dmtTextView5 = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._16u_res_0x7f0ab6e9);
        this.e = dmtTextView5;
        if (dmtTextView5 != null) {
            dmtTextView5.setTextColor(this.o);
        }
        DuxTextView duxTextView = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._16t_res_0x7f0ab6e8);
        this.f = duxTextView;
        if (duxTextView != null) {
            duxTextView.setTextColor(this.o);
        }
        DuxTextView duxTextView2 = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._16x_res_0x7f0ab6ec);
        this.g = duxTextView2;
        if (duxTextView2 != null) {
            duxTextView2.setTextColor(this.o);
        }
        DuxTextView duxTextView3 = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._16w_res_0x7f0ab6eb);
        this.h = duxTextView3;
        if (duxTextView3 != null) {
            duxTextView3.setTextColor(this.o);
        }
        this.i = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.pg_);
    }

    @Override // X.C12YJ
    public final void LIZIZ(ILunaDownloadButton button, GuideUseLunaScene scene, Function1<? super Boolean, Unit> onComplianceArrived) {
        Intrinsics.checkNotNullParameter(button, "button");
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(onComplianceArrived, "onComplianceArrived");
        LIZJ(button, C12XE.LIZLLL(scene), scene.getChannelName(), onComplianceArrived);
    }

    public final void LJFF(C12X8 zLinkParams, String str, Function1<? super LunaApkInfo, Unit> callback) {
        Intrinsics.checkNotNullParameter(zLinkParams, "zLinkParams");
        Intrinsics.checkNotNullParameter(callback, "callback");
        String zlinkId = zLinkParams.LIZ;
        Intrinsics.checkNotNullParameter(zlinkId, "zlinkId");
        this.n = RxExtKt.io2main(C19883912kE.LIZ.getLunaDownloadInfo(zlinkId, str, ProfileManager.VERSION)).subscribe(new AConsumerS126S0100000_39((Function1) new ALambdaS120S1200000_39(this, (LunaComplianceView) zlinkId, (String) callback, (Function1<? super LunaApkInfo, Unit>) 16), NitaOptAB.OPEN_ALL), new AConsumerS126S0100000_39((Function1) new ALambdaS512S0200000_39(this, (LunaComplianceView) callback, (Function1<? super LunaApkInfo, Unit>) 174), NitaOptAB.OPEN_ALL));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LIZJ(ILunaDownloadButton button, C12X8 zlinkParams, String str, Function1<? super Boolean, Unit> onComplianceArrived) {
        Lifecycle lifecycle;
        Lifecycle lifecycle2;
        Intrinsics.checkNotNullParameter(button, "button");
        Intrinsics.checkNotNullParameter(zlinkParams, "zlinkParams");
        Intrinsics.checkNotNullParameter(onComplianceArrived, "onComplianceArrived");
        LifecycleOwner lifecycleOwner = getLifecycleOwner();
        if (lifecycleOwner != null && (lifecycle2 = lifecycleOwner.getLifecycle()) != null) {
            lifecycle2.addObserver(new C12PT());
        }
        setComplianceInfoListener(new ALambdaS615S0200000_39(button, (ILunaDownloadButton) onComplianceArrived, (Function1<? super Boolean, Unit>) 15));
        String str2 = C12P2.LIZ;
        if (C12P2.LIZLLL() != null) {
            LunaDownloadUtils lunaDownloadUtils = LunaDownloadUtils.LIZ;
            LunaApkInfo lunaApkInfo = LunaDownloadUtils.LJIIIZ;
            if (lunaApkInfo == null) {
                lunaApkInfo = new LunaApkInfo(null, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 0 == true ? 1 : 0, NitaOptAB.OPEN_ALL);
            }
            LJ(lunaApkInfo);
            Function2<? super LunaApkInfo, ? super LunaApkInfo, Unit> function2 = this.f9591m;
            if (function2 != null) {
                function2.invoke(lunaApkInfo, this.l);
                return;
            }
            return;
        }
        LifecycleOwner lifecycleOwner2 = this.j;
        if (lifecycleOwner2 == null || (lifecycle = lifecycleOwner2.getLifecycle()) == null) {
            return;
        }
        lifecycle.addObserver(new ByteXGenericLifecycleObserver() { // from class: X.12Xm
            @Override // androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner3, Lifecycle.Event event) {
                if (event == Lifecycle.Event.ON_DESTROY) {
                    onDestroy();
                }
            }

            @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
            public final void onDestroy() {
                Disposable disposable = this.a.n;
                if (disposable != null) {
                    disposable.dispose();
                }
            }
        });
        LJFF(zlinkParams, str, new ALambdaS923S0100000_39(this, 463));
    }
}
