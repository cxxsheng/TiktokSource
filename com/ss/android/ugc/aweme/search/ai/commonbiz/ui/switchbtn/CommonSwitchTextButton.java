package com.ss.android.ugc.aweme.search.ai.commonbiz.ui.switchbtn;

import X.C0XNL;
import X.C851810XMy;
import X.C851820XMz;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.DecelerateInterpolator;
import android.widget.FrameLayout;
import android.widget.RadioGroup;
import androidx.core.content.ContextCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.radio.DuxRadio;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.timon.scenecontext.util.SceneContextHookUtil;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.search.ai.commonbiz.ui.switchbtn.CommonSwitchTextButton;
import defpackage.v2;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes14.dex */
public final class CommonSwitchTextButton extends FrameLayout {
    public final FrameLayout a;
    public final View b;
    public final RadioGroup c;
    public Function2<? super Integer, ? super Boolean, Boolean> d;
    public C851820XMz e;
    public Integer f;
    public boolean g;

    public final void setOnSwitchListener(Function2<? super Integer, ? super Boolean, Boolean> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.d = listener;
    }

    public final void LIZ(float f) {
        View view = this.b;
        if (view != null) {
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, "translationX", view.getTranslationX(), f);
            objectAnimatorOfFloat.setInterpolator(new DecelerateInterpolator());
            objectAnimatorOfFloat.setDuration(100L);
            objectAnimatorOfFloat.start();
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.ai.commonbiz.ui.switchbtn.CommonSwitchTextButton", "com_ss_android_ugc_aweme_search_ai_commonbiz_ui_switchbtn_CommonSwitchTextButton_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void setConfig(C851820XMz config) {
        Integer numValueOf;
        List<C851810XMy> list;
        float f;
        Integer num;
        int iIntValue;
        float fFloatValue;
        RadioGroup radioGroup;
        Intrinsics.checkNotNullParameter(config, "config");
        this.e = config;
        for (C851810XMy c851810XMy : config.LIZ) {
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            DuxRadio duxRadio = new DuxRadio(0, 62, context, null, false);
            RadioGroup.LayoutParams layoutParams = new RadioGroup.LayoutParams(config.LIZIZ, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 24, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(duxRadio, layoutParams);
            duxRadio.setId(c851810XMy.LIZ);
            SceneContextHookUtil.setViewInvokePoint(duxRadio, "com.ss.android.ugc.aweme.search.ai.commonbiz.ui.switchbtn.CommonSwitchTextButton.setConfig()");
            duxRadio.setText(c851810XMy.LIZIZ);
            duxRadio.setGravity(17);
            duxRadio.setTextAlignment(4);
            duxRadio.setButtonDrawable(ContextCompat.getDrawable(getContext(), R.color.transparent));
            Context context2 = getContext();
            Integer num2 = c851810XMy.LIZLLL;
            if (num2 != null) {
                iIntValue = num2.intValue();
            } else {
                iIntValue = R.color.__res_0x7f061af3;
            }
            duxRadio.setTextColor(ContextCompat.getColorStateList(context2, iIntValue));
            Float f2 = c851810XMy.LJ;
            if (f2 != null) {
                fFloatValue = f2.floatValue();
            } else {
                fFloatValue = 13.0f;
            }
            duxRadio.setTextSize(fFloatValue);
            duxRadio.setChecked(c851810XMy.LIZJ);
            duxRadio.setClickable(true);
            if (c851810XMy.LIZJ && (radioGroup = this.c) != null) {
                radioGroup.check(c851810XMy.LIZ);
            }
            RadioGroup radioGroup2 = this.c;
            if (radioGroup2 != null) {
                radioGroup2.addView(duxRadio, layoutParams);
            }
        }
        C851820XMz c851820XMz = this.e;
        if (c851820XMz != null) {
            FrameLayout frameLayout = this.a;
            if (frameLayout != null) {
                if (c851820XMz.LIZLLL != null) {
                    frameLayout.setBackground(ContextCompat.getDrawable(frameLayout.getContext(), c851820XMz.LIZLLL.intValue()));
                }
                Integer num3 = c851820XMz.LJII;
                if (num3 != null && (num = c851820XMz.LJIIIIZZ) != null) {
                    frameLayout.setPaddingRelative(num3.intValue(), num.intValue(), num3.intValue(), num.intValue());
                }
            }
            View view = this.b;
            if (view != null) {
                ViewGroup.LayoutParams layoutParams2 = view.getLayoutParams();
                Integer num4 = c851820XMz.LJFF;
                if (num4 != null) {
                    layoutParams2.width = num4.intValue();
                }
                Integer num5 = c851820XMz.LJI;
                if (num5 != null) {
                    layoutParams2.height = num5.intValue();
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, layoutParams2);
                if (c851820XMz.LJ != null) {
                    view.setBackground(ContextCompat.getDrawable(view.getContext(), c851820XMz.LJ.intValue()));
                }
            }
        }
        RadioGroup radioGroup3 = this.c;
        if (radioGroup3 != null) {
            numValueOf = Integer.valueOf(radioGroup3.getCheckedRadioButtonId());
        } else {
            numValueOf = null;
        }
        this.f = numValueOf;
        C851820XMz c851820XMz2 = this.e;
        if (c851820XMz2 != null && (list = c851820XMz2.LIZ) != null) {
            Iterator<C851810XMy> it = list.iterator();
            int i = 0;
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                int i2 = it.next().LIZ;
                Integer num6 = this.f;
                if (num6 != null && i2 == num6.intValue()) {
                    if (i >= 0) {
                        float f3 = i;
                        C851820XMz c851820XMz3 = this.e;
                        if (c851820XMz3 != null) {
                            f = c851820XMz3.LIZIZ;
                        } else {
                            f = 0.0f;
                        }
                        LIZ(f3 * f);
                    }
                } else {
                    i++;
                }
            }
        }
        RadioGroup radioGroup4 = this.c;
        if (radioGroup4 != null) {
            radioGroup4.setOnCheckedChangeListener(new RadioGroup.OnCheckedChangeListener() { // from class: X.0XMx
                @Override // android.widget.RadioGroup.OnCheckedChangeListener
                public final void onCheckedChanged(RadioGroup radioGroup5, int i3) {
                    boolean zBooleanValue;
                    List<C851810XMy> list2;
                    float f4;
                    Integer num7 = this.LIZ.f;
                    if (num7 != null && i3 == num7.intValue()) {
                        return;
                    }
                    Function2<? super Integer, ? super Boolean, Boolean> function2 = this.LIZ.d;
                    if (function2 != null) {
                        zBooleanValue = function2.invoke(Integer.valueOf(i3), Boolean.valueOf(this.LIZ.g)).booleanValue();
                    } else {
                        zBooleanValue = false;
                    }
                    CommonSwitchTextButton commonSwitchTextButton = this.LIZ;
                    commonSwitchTextButton.g = true;
                    Integer num8 = commonSwitchTextButton.f;
                    if (zBooleanValue && num8 != null) {
                        RadioGroup radioGroup6 = commonSwitchTextButton.c;
                        if (radioGroup6 != null) {
                            radioGroup6.check(num8.intValue());
                        }
                    } else {
                        commonSwitchTextButton.f = Integer.valueOf(i3);
                    }
                    CommonSwitchTextButton commonSwitchTextButton2 = this.LIZ;
                    C851820XMz c851820XMz4 = commonSwitchTextButton2.e;
                    if (c851820XMz4 != null && (list2 = c851820XMz4.LIZ) != null) {
                        Iterator<C851810XMy> it2 = list2.iterator();
                        int i4 = 0;
                        while (true) {
                            if (it2.hasNext()) {
                                int i5 = it2.next().LIZ;
                                Integer num9 = commonSwitchTextButton2.f;
                                if (num9 != null && i5 == num9.intValue()) {
                                    break;
                                } else {
                                    i4++;
                                }
                            } else {
                                i4 = -1;
                                break;
                            }
                        }
                        CommonSwitchTextButton commonSwitchTextButton3 = this.LIZ;
                        if (i4 >= 0) {
                            float f5 = i4;
                            C851820XMz c851820XMz5 = commonSwitchTextButton3.e;
                            if (c851820XMz5 != null) {
                                f4 = c851820XMz5.LIZIZ;
                            } else {
                                f4 = 0.0f;
                            }
                            commonSwitchTextButton3.LIZ(f5 * f4);
                        }
                    }
                }
            });
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CommonSwitchTextButton(Context context, AttributeSet attributeSet) throws Throwable {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.g = true;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d09fd, this, true);
        this.a = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.zq0);
        this.b = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.zq1);
        this.c = (RadioGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.zqz);
    }
}
