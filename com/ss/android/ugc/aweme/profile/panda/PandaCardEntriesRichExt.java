package com.ss.android.ugc.aweme.profile.panda;

import X.C03GY;
import X.C10TV;
import X.C10TZ;
import X.C11EO;
import X.C11ER;
import X.C11ET;
import X.C1218250hhM;
import X.C1258404pP;
import X.C19287210Qx;
import X.C19295510Uc;
import X.C2227308hI;
import X.C368260EPd;
import X.C851710XMo;
import Y.AConsumerS125S0100000_38;
import Y.AUListenerS22S0101000_4;
import android.animation.Animator;
import android.animation.ValueAnimator;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.ConstraintSet;
import androidx.core.graphics.drawable.DrawableCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProvider;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.indicator.IndicatorExternalsKt;
import com.bytedance.dux.tools.DuxUnitExtensionKt;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.ies.ugc.aweme.category.utils.CommonUtilsKt;
import com.bytedance.keva.Keva;
import com.bytedance.lighten.core.CircleOptions;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.experiment.ProfileLargeFontRefineExp;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.desclayermaskv2.utils.UtilsKt;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.profile.panda.PandaCardEntriesRichExt;
import com.ss.android.ugc.aweme.profile.panda.core.PandaEventViewModel;
import com.ss.android.ugc.aweme.profile.panda.root.PandaMyRoot;
import com.ss.android.ugc.aweme.profile.panda.utils.PandaViewUtils;
import com.ss.android.ugc.aweme.profile.ui.ProfileTipManager;
import com.ss.android.ugc.aweme.profile.ui.core.BasePandaFragment;
import com.ss.android.ugc.aweme.profile.ui.view.ProfileBubbleLayout;
import com.ss.android.ugc.aweme.profile.util.ProfileLargeFontModeUtil;
import com.ss.android.ugc.aweme.profile.widgets.MyProfileGuideWidget;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import com.ss.android.ugc.aweme.ui.UIExtKt;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import com.ss.android.ugc.aweme.utils.ViewExtensionFunctionsKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS336S0000000_38;
import kotlin.jvm.internal.ALambdaS511S0200000_38;
import kotlin.jvm.internal.ALambdaS922S0100000_38;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.math.MathKt__MathJVMKt;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes33.dex */
public final class PandaCardEntriesRichExt extends C10TV {

    /* renamed from: t, reason: collision with root package name */
    public static final /* synthetic */ int f11803t = 0;
    public View d;
    public View e;
    public View f;
    public C11ET h;
    public ValueAnimator i;
    public Function2<? super Integer, ? super C11ET, Unit> j;
    public float k;
    public boolean n;
    public boolean o;
    public long r;
    public boolean g = true;
    public boolean l = true;

    /* renamed from: m, reason: collision with root package name */
    public boolean f11804m = true;
    public final Lazy p = LazyKt__LazyJVMKt.lazy(AFLambdaS336S0000000_38.get$arr$(563));
    public boolean q = true;
    public boolean s = true;

    @Override // X.C10TV
    public final String LJJIJIL() {
        return "PandaCardEntriesRichExt";
    }

    @Override // X.C10TV
    public final void LJJJZ(User user) {
        Intrinsics.checkNotNullParameter(user, "user");
    }

    @Override // X.C10TV
    public final void LJJLI(User user) {
        Intrinsics.checkNotNullParameter(user, "user");
    }

    @Override // X.C10TV
    public final View LJJJJZ() {
        return this.e;
    }

    @Override // X.C10TV
    public final void LJJIIZI() {
        View view = this.d;
        if (view != null) {
            view.setVisibility(8);
        }
    }

    public final boolean LJJLJ() {
        return ((Boolean) this.p.getValue()).booleanValue();
    }

    public final void LJJZZIII(final View view, final boolean z) {
        ValueAnimator valueAnimatorOfFloat;
        if (view == null) {
            return;
        }
        ValueAnimator valueAnimator = this.i;
        if (valueAnimator != null && valueAnimator.isRunning()) {
            return;
        }
        if (z) {
            ViewExtensionsKt.LJIIIIZZ(view);
        }
        UIExtKt.LJ(view);
        if (!this.f11804m && z) {
            return;
        }
        int measuredHeight = view.getMeasuredHeight();
        float[] fArr = {1.0f, 0.0f};
        if (z) {
            // fill-array-data instruction
            fArr[0] = 0.0f;
            fArr[1] = 1.0f;
            valueAnimatorOfFloat = ValueAnimator.ofFloat(fArr);
        } else {
            valueAnimatorOfFloat = ValueAnimator.ofFloat(fArr);
        }
        if (valueAnimatorOfFloat != null) {
            valueAnimatorOfFloat.setDuration(300L);
            valueAnimatorOfFloat.addUpdateListener(new AUListenerS22S0101000_4(measuredHeight, view, 8));
            TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfFloat, new Animator.AnimatorListener() { // from class: X.0859
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationCancel(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationRepeat(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationStart(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    if (!z) {
                        ViewExtensionsKt.makeGone(view);
                    }
                }
            });
            valueAnimatorOfFloat.start();
        } else {
            valueAnimatorOfFloat = null;
        }
        this.i = valueAnimatorOfFloat;
    }

    @Override // X.C10TV
    public final View LJJJJZI(ViewGroup viewGroup, FragmentActivity activity) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        ProfileBubbleLayout profileBubbleLayout;
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.d = viewGroup;
        if (viewGroup != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.crf);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
        }
        this.e = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewLJII = PandaViewUtils.LJII(activity, R.layout.__res_0x7f0d2b33, true);
        if (viewLJII != null) {
            int i = ProfileBubbleLayout.o;
            int i2 = ProfileBubbleLayout.o;
            float f = 7;
            ViewExtensionFunctionsKt.setMargin(viewLJII, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), i2, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), i2);
        } else {
            viewLJII = null;
        }
        this.f = viewLJII;
        View view = this.e;
        if ((view instanceof ProfileBubbleLayout) && (profileBubbleLayout = (ProfileBubbleLayout) view) != null) {
            profileBubbleLayout.setBubbleOrientation(0);
            profileBubbleLayout.setBgColor(0);
            profileBubbleLayout.setBorderWidth((int) DuxUnitExtensionKt.dp2px(0.5f));
            float f2 = 9;
            ViewExtensionFunctionsKt.setMargin(profileBubbleLayout, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), 0, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), 0);
            profileBubbleLayout.addView(this.f);
        }
        return this.e;
    }

    public final void LJJZ(Function2 function2, boolean z) {
        MyProfileGuideWidget myProfileGuideWidget;
        String strLJFF;
        JSONObject jSONObjectLJJIIJZLJL;
        C11ET c11et;
        String strLJFF2;
        JSONObject jSONObjectLJJIIJZLJL2;
        ConstraintLayout constraintLayout;
        SmartImageView smartImageView;
        AppCompatTextView appCompatTextView;
        DmtTextView dmtTextView;
        AppCompatTextView appCompatTextView2;
        ImageView imageView;
        UrlModel urlModelLJIIJ;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        ViewGroup.MarginLayoutParams marginLayoutParams2;
        int i;
        int iLIZIZ;
        ProfileBubbleLayout profileBubbleLayout;
        ProfileBubbleLayout profileBubbleLayout2;
        if (function2 != null) {
            this.j = function2;
        }
        this.f11804m = z;
        if (this.j == null) {
            return;
        }
        C11ET c11etLIZ = C11ER.LIZ(LJJIZ().LJIIL());
        this.h = c11etLIZ;
        if (c11etLIZ == null || !this.n) {
            return;
        }
        C19287210Qx c19287210Qx = (C19287210Qx) LJJIJ(C19287210Qx.class);
        if (c19287210Qx != null) {
            View view = c19287210Qx.g;
            if (view != null && view.getVisibility() == 0) {
                return;
            }
            View view2 = c19287210Qx.h;
            if (view2 != null && view2.getVisibility() == 0) {
                return;
            }
            LinearLayout linearLayout = c19287210Qx.i;
            if (linearLayout != null && linearLayout.getVisibility() == 0) {
                return;
            }
        }
        View view3 = this.e;
        if ((view3 instanceof ProfileBubbleLayout) && (profileBubbleLayout2 = (ProfileBubbleLayout) view3) != null) {
            profileBubbleLayout2.setNeedArrow(this.l);
        }
        if (this.l) {
            float f = this.k;
            if (f > 0.0f) {
                View view4 = this.e;
                if ((view4 instanceof ProfileBubbleLayout) && (profileBubbleLayout = (ProfileBubbleLayout) view4) != null) {
                    profileBubbleLayout.setArrowOffset(f);
                }
            }
        }
        C11ET c11et2 = this.h;
        if (c11et2 != null) {
            View view5 = this.f;
            if (view5 instanceof ConstraintLayout) {
                constraintLayout = (ConstraintLayout) view5;
            } else {
                constraintLayout = null;
            }
            if (constraintLayout != null) {
                ConstraintSet constraintSet = new ConstraintSet();
                constraintSet.clone(constraintLayout);
                constraintSet.clear(R.id.iv_close, 4);
                constraintSet.connect(R.id._2te_res_0x7f0abb1b, 7, 0, 7, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 30, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                constraintSet.constrainWidth(R.id.tv_title, 0);
                constraintSet.constrainWidth(R.id.tv_content, 0);
                constraintSet.connect(R.id.tv_title, 7, R.id._2te_res_0x7f0abb1b, 6);
                constraintSet.connect(R.id.tv_content, 7, R.id._2te_res_0x7f0abb1b, 6);
                float f2 = 24;
                constraintSet.setMargin(R.id.tv_title, 7, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                constraintSet.setMargin(R.id.tv_content, 7, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                constraintSet.applyTo(constraintLayout);
            }
            View view6 = this.f;
            if (view6 != null) {
                smartImageView = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view6, R.id.iv_icon);
            } else {
                smartImageView = null;
            }
            View view7 = this.f;
            if (view7 != null) {
                appCompatTextView = (AppCompatTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view7, R.id.tv_title);
            } else {
                appCompatTextView = null;
            }
            View view8 = this.f;
            if (view8 != null) {
                dmtTextView = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view8, R.id.tv_content);
            } else {
                dmtTextView = null;
            }
            View view9 = this.f;
            if (view9 != null) {
                appCompatTextView2 = (AppCompatTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view9, R.id._2te_res_0x7f0abb1b);
            } else {
                appCompatTextView2 = null;
            }
            View view10 = this.f;
            if (view10 != null) {
                imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view10, R.id.iv_close);
            } else {
                imageView = null;
            }
            C1258404pP.LIZJ(this.f, new ALambdaS511S0200000_38(this, c11et2, 111));
            if (appCompatTextView != null) {
                appCompatTextView.setText(c11et2.LJIIZILJ());
            }
            if (dmtTextView != null) {
                if (StringUtilsKt.isNonNullOrEmpty(c11et2.LJIILL()) && StringUtilsKt.isNonNullOrEmpty(c11et2.LJIILJJIL())) {
                    if (TiktokSkinHelper.isNightMode()) {
                        C1218250hhM.LIZIZ(dmtTextView, c11et2.LJIILJJIL());
                    } else {
                        C1218250hhM.LIZIZ(dmtTextView, c11et2.LJIILL());
                    }
                } else {
                    String strLJIILIIL = c11et2.LJIILIIL();
                    if (strLJIILIIL != null && strLJIILIIL.length() != 0) {
                        dmtTextView.setText(c11et2.LJIILIIL());
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("副标题");
                        sb.append(c11et2.LJIILIIL());
                        dmtTextView.setContentDescription(StringBuilderCache.release(sb));
                        dmtTextView.setVisibility(0);
                    } else {
                        dmtTextView.setVisibility(8);
                    }
                }
            }
            float f3 = 6;
            UIUtils.updateLayoutMargin(smartImageView, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f3, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f3, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), 0, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f3, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
            if (TiktokSkinHelper.isNightMode() && c11et2.LJ() != null) {
                urlModelLJIIJ = c11et2.LJ();
            } else {
                urlModelLJIIJ = c11et2.LJIIJ();
            }
            LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(C2227308hI.LIZ(urlModelLJIIJ));
            lightenImageRequestBuilderLoad.into(smartImageView);
            CircleOptions.Builder builder = new CircleOptions.Builder();
            builder.cornersRadius(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
            lightenImageRequestBuilderLoad.circle(builder.build());
            lightenImageRequestBuilderLoad.display();
            if (appCompatTextView2 != null) {
                ViewGroup.LayoutParams layoutParams = appCompatTextView2.getLayoutParams();
                if (layoutParams instanceof ConstraintLayout.LayoutParams) {
                    marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams;
                } else {
                    marginLayoutParams2 = null;
                }
                if (marginLayoutParams2 != null) {
                    marginLayoutParams2.width = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 80, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                    if (ProfileLargeFontRefineExp.LIZ()) {
                        iLIZIZ = ProfileLargeFontModeUtil.LIZ.LIZIZ(28, 3, 4);
                    } else {
                        iLIZIZ = -2;
                    }
                    marginLayoutParams2.height = iLIZIZ;
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(appCompatTextView2, marginLayoutParams2);
                }
                if (ProfileLargeFontRefineExp.LIZ()) {
                    appCompatTextView2.setPadding(0, 0, 0, 0);
                } else {
                    float f4 = 5;
                    appCompatTextView2.setPadding(0, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f4, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), 0, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f4, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                }
                appCompatTextView2.setMinHeight(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 28, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                appCompatTextView2.setText(c11et2.LIZJ());
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("按钮");
                sb2.append(c11et2.LIZJ());
                appCompatTextView2.setContentDescription(StringBuilderCache.release(sb2));
                if (TiktokSkinHelper.isNightMode()) {
                    i = 872295509;
                } else {
                    i = 268315733;
                }
                appCompatTextView2.setBackground(PandaViewUtils.LJIIJJI(4.0f, i));
                C1258404pP.LIZJ(appCompatTextView2, new ALambdaS511S0200000_38(this, c11et2, 110));
            }
            if (imageView != null) {
                imageView.setContentDescription("关闭");
                ViewGroup.LayoutParams layoutParams2 = imageView.getLayoutParams();
                if ((layoutParams2 instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams2) != null) {
                    float f5 = 5;
                    marginLayoutParams.setMarginEnd(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f5, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                    marginLayoutParams.topMargin = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f5, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(imageView, marginLayoutParams);
                }
                FragmentActivity fragmentActivityLJFF = LJJIZ().LJFF();
                if (fragmentActivityLJFF != null) {
                    DrawableCompat.setTint(imageView.getDrawable(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(fragmentActivityLJFF, R.color.__res_0x7f060187));
                }
                float f6 = 12;
                UtilsKt.LJII(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f6, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f6, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), imageView);
                C1258404pP.LIZJ(imageView, new ALambdaS922S0100000_38(this, 693));
            }
            if (ProfileLargeFontRefineExp.LIZ()) {
                if (appCompatTextView != null) {
                    appCompatTextView.setTextSize(0, ProfileLargeFontModeUtil.LIZ.LIZIZ(14, 1, 3));
                }
                if (dmtTextView != null) {
                    ProfileLargeFontModeUtil.LIZ.getClass();
                    dmtTextView.setTextSize(0, ProfileLargeFontModeUtil.LJIIZILJ(12));
                }
                if (appCompatTextView2 != null) {
                    appCompatTextView2.setTextSize(0, ProfileLargeFontModeUtil.LIZ.LIZIZ(13, 2, 3));
                }
                if (smartImageView != null) {
                    IndicatorExternalsKt.LIZ(smartImageView, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 40, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                    PandaViewUtils.LJIILIIL(smartImageView, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 40, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                }
                if (imageView != null) {
                    ProfileLargeFontModeUtil.LIZ.getClass();
                    IndicatorExternalsKt.LIZ(imageView, ProfileLargeFontModeUtil.LJIIZILJ(12));
                    ProfileLargeFontModeUtil.LIZ.getClass();
                    PandaViewUtils.LJIILIIL(imageView, ProfileLargeFontModeUtil.LJIIZILJ(12));
                }
            } else {
                if (appCompatTextView != null) {
                    ProfileLargeFontModeUtil.LIZ.getClass();
                    appCompatTextView.setTextSize(0, ProfileLargeFontModeUtil.LJIIZILJ(14));
                }
                if (dmtTextView != null) {
                    ProfileLargeFontModeUtil.LIZ.getClass();
                    dmtTextView.setTextSize(0, ProfileLargeFontModeUtil.LJIIZILJ(12));
                }
                if (appCompatTextView2 != null) {
                    ProfileLargeFontModeUtil.LIZ.getClass();
                    appCompatTextView2.setTextSize(0, ProfileLargeFontModeUtil.LJIIZILJ(13));
                }
                if (smartImageView != null) {
                    ProfileLargeFontModeUtil.LIZ.getClass();
                    IndicatorExternalsKt.LIZ(smartImageView, ProfileLargeFontModeUtil.LJIIZILJ(40));
                    ProfileLargeFontModeUtil.LIZ.getClass();
                    PandaViewUtils.LJIILIIL(smartImageView, ProfileLargeFontModeUtil.LJIIZILJ(40));
                }
                if (imageView != null) {
                    ProfileLargeFontModeUtil.LIZ.getClass();
                    IndicatorExternalsKt.LIZ(imageView, ProfileLargeFontModeUtil.LJIIZILJ(12));
                    ProfileLargeFontModeUtil.LIZ.getClass();
                    PandaViewUtils.LJIILIIL(imageView, ProfileLargeFontModeUtil.LJIIZILJ(12));
                }
            }
        }
        C10TZ c10tzLJJIZ = LJJIZ();
        c10tzLJJIZ.getClass();
        PandaMyRoot pandaMyRoot = (PandaMyRoot) c10tzLJJIZ.LIZLLL(PandaMyRoot.class);
        if (pandaMyRoot != null) {
            myProfileGuideWidget = pandaMyRoot.x;
        } else {
            myProfileGuideWidget = null;
        }
        long jLongValue = 0;
        if (this.g) {
            Long lLIZIZ = C11ER.LIZIZ(LJJIZ().LJIIL());
            if (lLIZIZ != null) {
                jLongValue = lLIZIZ.longValue();
            }
            this.r = jLongValue;
            C11ET c11et3 = this.h;
            if (c11et3 != null && Intrinsics.areEqual(c11et3.LJIIIZ(), Boolean.TRUE) && (c11et = this.h) != null && (strLJFF2 = c11et.LJFF()) != null && (jSONObjectLJJIIJZLJL2 = CommonUtilsKt.LJJIIJZLJL(strLJFF2)) != null) {
                String strOptString = jSONObjectLJJIIJZLJL2.optString("homepage_publish_guide_id");
                String strOptString2 = jSONObjectLJJIIJZLJL2.optString("homepage_publish_guide_type");
                Lazy<Keva> lazy = ProfileTipManager.LIZLLL;
                Intrinsics.checkNotNull(strOptString);
                Intrinsics.checkNotNull(strOptString2);
                C11EO.LIZ(myProfileGuideWidget, strOptString, strOptString2);
                AppMonitor.INSTANCE.getAppEnterBackgroundOb().subscribe(new AConsumerS125S0100000_38((Function1) new ALambdaS922S0100000_38(this, 694), 118));
                BasePandaFragment basePandaFragmentLJIIL = LJJIZ().LJIIL();
                ((PandaEventViewModel) C851710XMo.LIZIZ(ViewModelProvider.Companion, basePandaFragmentLJIIL).get(Reflection.getOrCreateKotlinClass(PandaEventViewModel.class))).a.observe(basePandaFragmentLJIIL.getViewLifecycleOwner(), new C03GY(new ALambdaS511S0200000_38(this, myProfileGuideWidget, 112)));
            }
            Function2<? super Integer, ? super C11ET, Unit> function22 = this.j;
            if (function22 != null) {
                function22.invoke(1, this.h);
            }
        } else {
            long j = this.r;
            Long lLIZIZ2 = C11ER.LIZIZ(LJJIZ().LJIIL());
            if (lLIZIZ2 == null || j != lLIZIZ2.longValue()) {
                Long lLIZIZ3 = C11ER.LIZIZ(LJJIZ().LJIIL());
                if (lLIZIZ3 != null) {
                    jLongValue = lLIZIZ3.longValue();
                }
                this.r = jLongValue;
                C11ET c11et4 = this.h;
                if (c11et4 != null && Intrinsics.areEqual(c11et4.LJIIIZ(), Boolean.TRUE)) {
                    Function2<? super Integer, ? super C11ET, Unit> function23 = this.j;
                    C11ET c11et5 = this.h;
                    if (c11et5 != null && (strLJFF = c11et5.LJFF()) != null && (jSONObjectLJJIIJZLJL = CommonUtilsKt.LJJIIJZLJL(strLJFF)) != null) {
                        String strOptString3 = jSONObjectLJJIIJZLJL.optString("homepage_publish_guide_id");
                        String strOptString4 = jSONObjectLJJIIJZLJL.optString("homepage_publish_guide_type");
                        Lazy<Keva> lazy2 = ProfileTipManager.LIZLLL;
                        Intrinsics.checkNotNull(strOptString3);
                        Intrinsics.checkNotNull(strOptString4);
                        C11EO.LIZ(myProfileGuideWidget, strOptString3, strOptString4);
                    }
                    if (function23 != null) {
                        function23.invoke(1, this.h);
                    }
                }
            }
        }
        if (this.g) {
            View view11 = this.e;
            if (view11 != null) {
                TimonTransmit.android_view_View_post(view11, new Runnable() { // from class: X.11Eo
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        PandaCardEntriesRichExt pandaCardEntriesRichExt = this.a;
                        pandaCardEntriesRichExt.LJJZZIII(pandaCardEntriesRichExt.e, true);
                    }
                });
            }
            this.g = false;
            return;
        }
        if (!this.o) {
            return;
        }
        View view12 = this.e;
        if (view12 != null) {
            view12.invalidate();
        }
        this.o = false;
    }

    public final void LJJLJLI(View view, int i, C11ET c11et) {
        String strLIZ;
        if (i != 2) {
            if (i != 7) {
                strLIZ = "";
            } else {
                strLIZ = C19295510Uc.LIZ(CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{c11et.LJIIL(), c11et.LJIIJJI()}));
            }
        } else {
            strLIZ = C19295510Uc.LIZ(CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{c11et.LJIIJJI(), c11et.LJIIL()}));
        }
        SmartRouter.buildRoute(view.getContext(), strLIZ).open();
        C368260EPd c368260EPdLIZLLL = c11et.LIZLLL();
        if (c368260EPdLIZLLL == null || !c368260EPdLIZLLL.LIZIZ()) {
            LJJZZIII(this.e, false);
        }
        Function2<? super Integer, ? super C11ET, Unit> function2 = this.j;
        if (function2 != null) {
            function2.invoke(Integer.valueOf(i), c11et);
        }
    }
}
