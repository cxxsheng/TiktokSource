package com.ss.android.mannor.component.nativebutton;

import X.C04BY;
import X.C10789043s;
import X.C21503518ys;
import X.C21505818zF;
import X.InterfaceC21504618z3;
import X.InterfaceC21506818zP;
import X.InterfaceC877700YOn;
import X.InterfaceC891803Tt;
import Y.ACListenerS56S0200000_44;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.view.animation.ScaleAnimation;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.ss.android.mannor_data.model.ComponentData;
import com.ss.android.mannor_data.model.styletemplatemodel.TemplateData;
import com.ss.android.ugc.aweme.R;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.ALambdaS875S0100000_44;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes40.dex */
public final class MannorNativeButtonView implements InterfaceC877700YOn {
    public final C21505818zF LIZ;
    public final ComponentData LIZIZ;
    public final String LIZJ;
    public View LIZLLL;
    public final Context LJ;
    public final Lazy LJFF;
    public final Lazy LJI;
    public final Lazy LJII;
    public final Lazy LJIIIIZZ;
    public final Lazy LJIIIZ;
    public final Lazy LJIIJ;
    public final Lazy LJIIJJI;
    public final Lazy LJIIL;
    public final Lazy LJIILIIL;
    public ObjectAnimator LJIILJJIL;
    public ObjectAnimator LJIILL;

    public final ImageView LIZ() {
        return (ImageView) this.LJIIJ.getValue();
    }

    public final TextView LIZJ() {
        return (TextView) this.LJIIIZ.getValue();
    }

    public final TextView LIZLLL() {
        return (TextView) this.LJIIIIZZ.getValue();
    }

    public final TextView LJ() {
        return (TextView) this.LJIILIIL.getValue();
    }

    public final View LJFF() {
        return (View) this.LJI.getValue();
    }

    public final View LJI() {
        return (View) this.LJII.getValue();
    }

    public final int LIZIZ() {
        int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2;
        Drawable background;
        Context context = this.LJ;
        if (context == null) {
            iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = 0;
        } else {
            iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f060207);
        }
        View view = this.LIZLLL;
        if (view == null) {
            background = null;
        } else {
            background = view.getBackground();
        }
        if (background instanceof ColorDrawable) {
            return ((ColorDrawable) background).getColor();
        }
        return iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2;
    }

    @Override // X.InterfaceC877700YOn
    public final View realView() throws Throwable {
        Object objCreateFailure;
        Object obj;
        ViewGroup.LayoutParams layoutParams;
        InterfaceC21504618z3 interfaceC21504618z3LJ;
        View view = this.LIZLLL;
        if (view != null) {
            return view;
        }
        Integer numValueOf = null;
        if (this.LJ == null) {
            return null;
        }
        InterfaceC21506818zP interfaceC21506818zPLIZJ = this.LIZ.LIZJ(this.LIZJ);
        if (interfaceC21506818zPLIZJ != null && (interfaceC21504618z3LJ = this.LIZ.LJ(this.LIZJ)) != null) {
            interfaceC21504618z3LJ.LJIIIIZZ(interfaceC21506818zPLIZJ);
        }
        FrameLayout frameLayout = new FrameLayout(this.LJ);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout, new ViewGroup.LayoutParams(-1, -1));
        boolean z = false;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(this.LJ), R.layout.__res_0x7f0d23aa, frameLayout, false);
        this.LIZLLL = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, new ACListenerS56S0200000_44(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, this, 0));
        }
        ComponentData componentData = this.LIZIZ;
        if (componentData.getDataModel() != null) {
            Object dataModel = componentData.getDataModel();
            if (!(dataModel instanceof TemplateData)) {
                dataModel = null;
            }
            obj = (TemplateData) dataModel;
        } else {
            try {
                objCreateFailure = (InterfaceC891803Tt) new Gson().fromJson(componentData.getData(), new TypeToken<TemplateData>() { // from class: X.190K
                }.getType());
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.man1.com3.nativebutton.MannorNativeButtonView", "needLargeFontMode", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            if (Result.m1872isFailureimpl(objCreateFailure)) {
                objCreateFailure = null;
            }
            obj = (InterfaceC891803Tt) objCreateFailure;
            componentData.setDataModel(obj);
        }
        TemplateData templateData = (TemplateData) obj;
        if (templateData != null) {
            numValueOf = Integer.valueOf(templateData.getFontScaleType());
        }
        float fLIZLLL = this.LIZ.LIZLLL();
        if (numValueOf != null && numValueOf.intValue() == 1 && fLIZLLL > 1.0f) {
            z = true;
        }
        if (z) {
            TextView textViewLIZJ = LIZJ();
            if (textViewLIZJ != null) {
                C21503518ys.LIZ.getClass();
                C21503518ys.LJ(textViewLIZJ);
            }
            ImageView imageViewLIZ = LIZ();
            if (imageViewLIZ != null) {
                C21503518ys.LIZ.getClass();
                ViewGroup.LayoutParams layoutParams2 = imageViewLIZ.getLayoutParams();
                layoutParams2.height = (int) (layoutParams2.height * 1.15f);
                layoutParams2.width = (int) (layoutParams2.width * 1.15f);
            }
            View view2 = (View) this.LJFF.getValue();
            if (view2 != null && (layoutParams = view2.getLayoutParams()) != null) {
                layoutParams.height = (int) (layoutParams.height * 1.15f);
            }
        }
        C10789043s.LIZ(this.LIZLLL);
        return this.LIZLLL;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // X.InterfaceC877700YOn
    public final void sendEvent(String eventName, Object obj) throws Resources.NotFoundException {
        JSONObject jSONObject;
        int iOptInt;
        ViewPropertyAnimator viewPropertyAnimatorAnimate;
        ViewPropertyAnimator viewPropertyAnimatorAlpha;
        ViewPropertyAnimator duration;
        ViewPropertyAnimator viewPropertyAnimatorAnimate2;
        ViewPropertyAnimator viewPropertyAnimatorAlpha2;
        ViewPropertyAnimator duration2;
        String strOptString;
        Resources resources;
        CharSequence text;
        View view;
        String strOptString2;
        String strOptString3;
        TextView textViewLJ;
        TextView textViewLJ2;
        TextView textViewLJ3;
        TextView textViewLJ4;
        ViewGroup.LayoutParams layoutParams;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        ViewGroup.LayoutParams layoutParams2;
        ViewGroup.MarginLayoutParams marginLayoutParams2;
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        if (obj instanceof JSONObject) {
            jSONObject = (JSONObject) obj;
        } else {
            jSONObject = null;
        }
        View view2 = this.LIZLLL;
        int iOptInt2 = 0;
        switch (eventName.hashCode()) {
            case -1101805141:
                eventName.equals("mannor.onViewInitialize");
                break;
            case -233687035:
                float fOptDouble = 0.0f;
                if (eventName.equals("mannor.onButtonLabelStyle")) {
                    if (jSONObject == null) {
                        iOptInt = 0;
                    } else {
                        iOptInt = jSONObject.optInt("backgroundColor");
                        fOptDouble = (float) jSONObject.optDouble("alpha");
                        iOptInt2 = jSONObject.optInt("milliseconds");
                    }
                    GradientDrawable gradientDrawable = new GradientDrawable();
                    gradientDrawable.setCornerRadius(C04BY.LIZ(this.LJ, 4.0f));
                    if (iOptInt2 == 0) {
                        gradientDrawable.setColor(iOptInt);
                        View view3 = this.LIZLLL;
                        if (view3 != null) {
                            view3.setBackground(gradientDrawable);
                        }
                        TextView textViewLIZJ = LIZJ();
                        if (textViewLIZJ != null) {
                            textViewLIZJ.setAlpha(fOptDouble);
                        }
                        ImageView imageViewLIZ = LIZ();
                        if (imageViewLIZ != null) {
                            imageViewLIZ.setAlpha(fOptDouble);
                            break;
                        }
                    } else {
                        gradientDrawable.setColor(LIZIZ());
                        long j = iOptInt2;
                        C10789043s.LJFF(this.LIZLLL, gradientDrawable, LIZIZ(), iOptInt, j);
                        TextView textViewLIZJ2 = LIZJ();
                        if (textViewLIZJ2 != null && (viewPropertyAnimatorAnimate2 = textViewLIZJ2.animate()) != null && (viewPropertyAnimatorAlpha2 = viewPropertyAnimatorAnimate2.alpha(fOptDouble)) != null && (duration2 = viewPropertyAnimatorAlpha2.setDuration(j)) != null) {
                            duration2.start();
                        }
                        ImageView imageViewLIZ2 = LIZ();
                        if (imageViewLIZ2 != null && (viewPropertyAnimatorAnimate = imageViewLIZ2.animate()) != null && (viewPropertyAnimatorAlpha = viewPropertyAnimatorAnimate.alpha(fOptDouble)) != null && (duration = viewPropertyAnimatorAlpha.setDuration(j)) != null) {
                            duration.start();
                            break;
                        }
                    }
                }
                break;
            case -7255720:
                if (eventName.equals("mannor.onViewShow")) {
                    C21503518ys c21503518ys = C21503518ys.LIZ;
                    C21505818zF c21505818zF = this.LIZ;
                    String str = this.LIZJ;
                    JSONObject jSONObject2 = new JSONObject();
                    c21503518ys.getClass();
                    C21503518ys.LIZJ(c21505818zF, view2, str, "default", "show", jSONObject2);
                    break;
                }
                break;
            case 178204720:
                if (eventName.equals("mannor.onDownloadStatus") && jSONObject != null && (strOptString = jSONObject.optString("download_status")) != null) {
                    switch (strOptString.hashCode()) {
                        case -1013269933:
                            String strOptString4 = null;
                            if (strOptString.equals("onIdle")) {
                                if (jSONObject != null) {
                                    strOptString4 = jSONObject.optString("text");
                                }
                                View viewLJFF = LJFF();
                                if (viewLJFF != null) {
                                    viewLJFF.setVisibility(8);
                                }
                                View viewLJI = LJI();
                                if (viewLJI != null) {
                                    viewLJI.setVisibility(8);
                                }
                                TextView textViewLIZJ3 = LIZJ();
                                if (textViewLIZJ3 != null) {
                                    textViewLIZJ3.setText(strOptString4);
                                }
                                TextView textViewLIZJ4 = LIZJ();
                                if (textViewLIZJ4 != null) {
                                    textViewLIZJ4.setContentDescription(strOptString4);
                                }
                                TextView textViewLIZLLL = LIZLLL();
                                if (textViewLIZLLL != null) {
                                    textViewLIZLLL.setVisibility(8);
                                }
                                ImageView imageViewLIZ3 = LIZ();
                                if (imageViewLIZ3 != null) {
                                    imageViewLIZ3.setVisibility(0);
                                    break;
                                }
                            }
                            break;
                        case -1001118020:
                            CharSequence text2 = null;
                            if (strOptString.equals("onInstall")) {
                                View viewLJFF2 = LJFF();
                                if (viewLJFF2 != null) {
                                    viewLJFF2.setVisibility(8);
                                }
                                View viewLJI2 = LJI();
                                if (viewLJI2 != null) {
                                    viewLJI2.setVisibility(8);
                                }
                                TextView textViewLIZJ5 = LIZJ();
                                if (textViewLIZJ5 != null) {
                                    textViewLIZJ5.setVisibility(0);
                                }
                                TextView textViewLIZJ6 = LIZJ();
                                if (textViewLIZJ6 != null) {
                                    textViewLIZJ6.setText(R.string.__res_0x7f115686);
                                }
                                TextView textViewLIZJ7 = LIZJ();
                                if (textViewLIZJ7 != null) {
                                    TextView textViewLIZJ8 = LIZJ();
                                    if (textViewLIZJ8 != null) {
                                        text2 = textViewLIZJ8.getText();
                                    }
                                    textViewLIZJ7.setContentDescription(text2);
                                }
                                TextView textViewLIZLLL2 = LIZLLL();
                                if (textViewLIZLLL2 != null) {
                                    textViewLIZLLL2.setVisibility(8);
                                }
                                ImageView imageViewLIZ4 = LIZ();
                                if (imageViewLIZ4 != null) {
                                    imageViewLIZ4.setVisibility(8);
                                    break;
                                }
                            }
                            break;
                        case -732026117:
                            String string = null;
                            if (strOptString.equals("onDownloading")) {
                                String strOptString5 = jSONObject.optString("percent");
                                String strOptString6 = jSONObject.optString("size");
                                View viewLJFF3 = LJFF();
                                if (viewLJFF3 != null) {
                                    viewLJFF3.setVisibility(0);
                                }
                                View viewLJI3 = LJI();
                                if (viewLJI3 != null) {
                                    viewLJI3.setVisibility(0);
                                }
                                TextView textViewLIZJ9 = LIZJ();
                                if (textViewLIZJ9 != null) {
                                    textViewLIZJ9.setVisibility(0);
                                }
                                TextView textViewLIZJ10 = LIZJ();
                                if (textViewLIZJ10 != null) {
                                    textViewLIZJ10.setText(strOptString5);
                                }
                                TextView textViewLIZJ11 = LIZJ();
                                if (textViewLIZJ11 != null) {
                                    Context context = this.LJ;
                                    if (context != null && (resources = context.getResources()) != null) {
                                        string = resources.getString(R.string.__res_0x7f115688, strOptString5);
                                    }
                                    textViewLIZJ11.setContentDescription(string);
                                }
                                TextView textViewLIZLLL3 = LIZLLL();
                                if (textViewLIZLLL3 != null) {
                                    textViewLIZLLL3.setVisibility(0);
                                }
                                TextView textViewLIZLLL4 = LIZLLL();
                                if (textViewLIZLLL4 != null) {
                                    textViewLIZLLL4.setText(strOptString6);
                                }
                                ImageView imageViewLIZ5 = LIZ();
                                if (imageViewLIZ5 != null) {
                                    imageViewLIZ5.setVisibility(8);
                                    break;
                                }
                            }
                            break;
                        case -435455578:
                            if (strOptString.equals("clearDownloadAnim")) {
                                ObjectAnimator objectAnimator = this.LJIILJJIL;
                                if (objectAnimator != null) {
                                    objectAnimator.cancel();
                                }
                                View viewLJFF4 = LJFF();
                                if (viewLJFF4 != null) {
                                    viewLJFF4.clearAnimation();
                                }
                                ObjectAnimator objectAnimator2 = this.LJIILL;
                                if (objectAnimator2 != null) {
                                    objectAnimator2.cancel();
                                }
                                View viewLJI4 = LJI();
                                if (viewLJI4 != null) {
                                    viewLJI4.clearAnimation();
                                }
                                View viewLJFF5 = LJFF();
                                if (viewLJFF5 != null) {
                                    viewLJFF5.setBackgroundDrawable(null);
                                }
                                View viewLJI5 = LJI();
                                if (viewLJI5 != null) {
                                    viewLJI5.setBackgroundDrawable(null);
                                    break;
                                }
                            }
                            break;
                        case 874079919:
                            if (strOptString.equals("onDownloadPause")) {
                                String strOptString7 = jSONObject.optString("percent");
                                View viewLJFF6 = LJFF();
                                if (viewLJFF6 != null) {
                                    viewLJFF6.setVisibility(8);
                                }
                                View viewLJI6 = LJI();
                                if (viewLJI6 != null) {
                                    viewLJI6.setVisibility(8);
                                }
                                TextView textViewLIZJ12 = LIZJ();
                                if (textViewLIZJ12 != null) {
                                    textViewLIZJ12.setVisibility(0);
                                }
                                TextView textViewLIZJ13 = LIZJ();
                                if (textViewLIZJ13 != null) {
                                    textViewLIZJ13.setText(strOptString7);
                                }
                                TextView textViewLIZJ14 = LIZJ();
                                if (textViewLIZJ14 != null) {
                                    textViewLIZJ14.setContentDescription(strOptString7);
                                }
                                TextView textViewLIZLLL5 = LIZLLL();
                                if (textViewLIZLLL5 != null) {
                                    textViewLIZLLL5.setVisibility(8);
                                }
                                ImageView imageViewLIZ6 = LIZ();
                                if (imageViewLIZ6 != null) {
                                    imageViewLIZ6.setVisibility(8);
                                    break;
                                }
                            }
                            break;
                        case 1040018084:
                            if (strOptString.equals("onDownloadFailed")) {
                                String strOptString8 = jSONObject.optString("percent");
                                String strOptString9 = jSONObject.optString("size");
                                View viewLJFF7 = LJFF();
                                if (viewLJFF7 != null) {
                                    viewLJFF7.setVisibility(0);
                                }
                                View viewLJI7 = LJI();
                                if (viewLJI7 != null) {
                                    viewLJI7.setVisibility(0);
                                }
                                TextView textViewLIZJ15 = LIZJ();
                                if (textViewLIZJ15 != null) {
                                    textViewLIZJ15.setVisibility(0);
                                }
                                TextView textViewLIZJ16 = LIZJ();
                                if (textViewLIZJ16 != null) {
                                    textViewLIZJ16.setText(strOptString8);
                                }
                                TextView textViewLIZJ17 = LIZJ();
                                if (textViewLIZJ17 != null) {
                                    textViewLIZJ17.setContentDescription(strOptString8);
                                }
                                TextView textViewLIZLLL6 = LIZLLL();
                                if (textViewLIZLLL6 != null) {
                                    textViewLIZLLL6.setVisibility(0);
                                }
                                TextView textViewLIZLLL7 = LIZLLL();
                                if (textViewLIZLLL7 != null) {
                                    textViewLIZLLL7.setText(strOptString9);
                                }
                                ImageView imageViewLIZ7 = LIZ();
                                if (imageViewLIZ7 != null) {
                                    imageViewLIZ7.setVisibility(8);
                                }
                                View view4 = this.LIZLLL;
                                if (view4 != null) {
                                    view4.clearAnimation();
                                    break;
                                }
                            }
                            break;
                        case 1047552762:
                            if (strOptString.equals("onDownloadFinish")) {
                                View viewLJFF8 = LJFF();
                                if (viewLJFF8 != null) {
                                    viewLJFF8.setVisibility(8);
                                }
                                View viewLJI8 = LJI();
                                if (viewLJI8 != null) {
                                    viewLJI8.setVisibility(8);
                                }
                                TextView textViewLIZJ18 = LIZJ();
                                if (textViewLIZJ18 != null) {
                                    textViewLIZJ18.setVisibility(0);
                                }
                                TextView textViewLIZJ19 = LIZJ();
                                if (textViewLIZJ19 != null) {
                                    textViewLIZJ19.setText(R.string.__res_0x7f115683);
                                }
                                TextView textViewLIZJ20 = LIZJ();
                                if (textViewLIZJ20 != null) {
                                    TextView textViewLIZJ21 = LIZJ();
                                    if (textViewLIZJ21 == null) {
                                        text = null;
                                    } else {
                                        text = textViewLIZJ21.getText();
                                    }
                                    textViewLIZJ20.setContentDescription(text);
                                }
                                TextView textViewLIZLLL8 = LIZLLL();
                                if (textViewLIZLLL8 != null) {
                                    textViewLIZLLL8.setVisibility(8);
                                }
                                ImageView imageViewLIZ8 = LIZ();
                                if (imageViewLIZ8 != null) {
                                    imageViewLIZ8.setVisibility(8);
                                    break;
                                }
                            }
                            break;
                        case 1921716283:
                            if (strOptString.equals("startDownloadAnim")) {
                                ObjectAnimator objectAnimator3 = this.LJIILJJIL;
                                if (objectAnimator3 == null || !objectAnimator3.isRunning()) {
                                    View viewLJFF9 = LJFF();
                                    if (viewLJFF9 != null) {
                                        viewLJFF9.setBackgroundResource(R.drawable.__res_0x7f0844de);
                                    }
                                    View viewLJI9 = LJI();
                                    if (viewLJI9 != null) {
                                        viewLJI9.setBackgroundResource(R.drawable.__res_0x7f0844de);
                                    }
                                    float fLIZIZ = C04BY.LIZIZ(this.LJ);
                                    float f = -fLIZIZ;
                                    ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(LJFF(), "translationX", f, fLIZIZ);
                                    this.LJIILJJIL = objectAnimatorOfFloat;
                                    if (objectAnimatorOfFloat != null) {
                                        objectAnimatorOfFloat.setDuration(4000L);
                                    }
                                    ObjectAnimator objectAnimator4 = this.LJIILJJIL;
                                    if (objectAnimator4 != null) {
                                        objectAnimator4.setRepeatCount(-1);
                                    }
                                    ObjectAnimator objectAnimator5 = this.LJIILJJIL;
                                    if (objectAnimator5 != null) {
                                        objectAnimator5.start();
                                    }
                                    ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(LJI(), "translationX", f, fLIZIZ);
                                    this.LJIILL = objectAnimatorOfFloat2;
                                    if (objectAnimatorOfFloat2 != null) {
                                        objectAnimatorOfFloat2.setDuration(4000L);
                                    }
                                    ObjectAnimator objectAnimator6 = this.LJIILL;
                                    if (objectAnimator6 != null) {
                                        objectAnimator6.setStartDelay(1000L);
                                    }
                                    ObjectAnimator objectAnimator7 = this.LJIILL;
                                    if (objectAnimator7 != null) {
                                        objectAnimator7.setRepeatCount(-1);
                                    }
                                    ObjectAnimator objectAnimator8 = this.LJIILL;
                                    if (objectAnimator8 != null) {
                                        objectAnimator8.start();
                                        break;
                                    }
                                }
                            }
                            break;
                    }
                }
                break;
            case 549863577:
                if (eventName.equals("mannor.onButtonFollow") && (view = this.LIZLLL) != null) {
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.jbl);
                    ObjectAnimator duration3 = ObjectAnimator.ofFloat(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "alpha", 0.0f, 0.3f, 0.3f, 0.3f, 0.0f).setDuration(500L);
                    Intrinsics.checkNotNullExpressionValue(duration3, "ofFloat(mask, \"alpha\", 0…        .setDuration(500)");
                    duration3.setInterpolator(new CubicBezierInterpolator(0.4f, 0.0f, 0.2f, 1.0f));
                    ScaleAnimation scaleAnimation = new ScaleAnimation(0.0f, 1.0f, 0.0f, 1.0f, 1, 0.5f, 1, 0.5f);
                    scaleAnimation.setDuration(500L);
                    scaleAnimation.setFillAfter(true);
                    scaleAnimation.setInterpolator(new CubicBezierInterpolator(0.4f, 0.0f, 0.2f, 1.0f));
                    ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(view, "scaleX", 1.0f, 0.9f, 1.05f, 1.0f);
                    objectAnimatorOfFloat3.setDuration(600L);
                    objectAnimatorOfFloat3.setStartDelay(300L);
                    objectAnimatorOfFloat3.setInterpolator(new CubicBezierInterpolator(0.4f, 0.0f, 0.2f, 1.0f));
                    ObjectAnimator objectAnimatorOfFloat4 = ObjectAnimator.ofFloat(view, "scaleY", 1.0f, 0.9f, 1.05f, 1.0f);
                    objectAnimatorOfFloat4.setDuration(600L);
                    objectAnimatorOfFloat4.setStartDelay(300L);
                    objectAnimatorOfFloat4.setInterpolator(new CubicBezierInterpolator(0.4f, 0.0f, 0.2f, 1.0f));
                    AnimatorSet animatorSet = new AnimatorSet();
                    animatorSet.play(duration3).with(objectAnimatorOfFloat3).with(objectAnimatorOfFloat4);
                    animatorSet.start();
                    if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.startAnimation(scaleAnimation);
                        break;
                    }
                }
                break;
            case 716155126:
                if (eventName.equals("mannor.onButtonLinkUI")) {
                    if (jSONObject == null) {
                        strOptString2 = null;
                    } else {
                        strOptString2 = jSONObject.optString("text");
                    }
                    View viewLJFF10 = LJFF();
                    if (viewLJFF10 != null) {
                        viewLJFF10.setVisibility(8);
                    }
                    View viewLJI10 = LJI();
                    if (viewLJI10 != null) {
                        viewLJI10.setVisibility(8);
                    }
                    TextView textViewLIZJ22 = LIZJ();
                    if (textViewLIZJ22 != null) {
                        textViewLIZJ22.setVisibility(0);
                    }
                    TextView textViewLIZJ23 = LIZJ();
                    if (textViewLIZJ23 != null) {
                        textViewLIZJ23.setText(strOptString2);
                    }
                    TextView textViewLIZJ24 = LIZJ();
                    if (textViewLIZJ24 != null) {
                        textViewLIZJ24.setContentDescription(strOptString2);
                    }
                    TextView textViewLIZJ25 = LIZJ();
                    if (textViewLIZJ25 != null) {
                        textViewLIZJ25.setAlpha(1.0f);
                    }
                    TextView textViewLIZLLL9 = LIZLLL();
                    if (textViewLIZLLL9 != null) {
                        textViewLIZLLL9.setVisibility(8);
                        break;
                    }
                }
                break;
            case 1086034707:
                if (eventName.equals("mannor.onDownloadMore") && jSONObject != null && (strOptString3 = jSONObject.optString("download_status")) != null) {
                    switch (strOptString3.hashCode()) {
                        case -1929402765:
                            if (strOptString3.equals("OnIdle") && (textViewLJ = LJ()) != null) {
                                textViewLJ.setText("开始下载");
                                break;
                            }
                            break;
                        case -586005370:
                            if (strOptString3.equals("onBindData")) {
                                View view5 = (View) this.LJIIJJI.getValue();
                                if (view5 != null) {
                                    view5.setVisibility(8);
                                }
                                View view6 = (View) this.LJIIL.getValue();
                                if (view6 != null) {
                                    view6.setVisibility(0);
                                }
                                TextView textViewLJ5 = LJ();
                                if (textViewLJ5 != null) {
                                    textViewLJ5.setText("开始下载");
                                    break;
                                }
                            }
                            break;
                        case -1739685:
                            if (strOptString3.equals("onInstalled") && (textViewLJ2 = LJ()) != null) {
                                textViewLJ2.setText("立即打开");
                                break;
                            }
                            break;
                        case 899044717:
                            if (strOptString3.equals("onDownloadActive")) {
                                int iOptInt3 = jSONObject.optInt("activeCount");
                                TextView textViewLJ6 = LJ();
                                if (textViewLJ6 != null) {
                                    StringBuilder sb = StringBuilderCache.get();
                                    sb.append(iOptInt3);
                                    sb.append(" + 个任务正在进行");
                                    textViewLJ6.setText(StringBuilderCache.release(sb));
                                    break;
                                }
                            }
                            break;
                        case 1030686009:
                            if (strOptString3.equals("onCancel")) {
                                int iOptInt4 = jSONObject.optInt("activeCount");
                                int iOptInt5 = jSONObject.optInt("finishedCount");
                                int iOptInt6 = jSONObject.optInt("installedCount");
                                if (iOptInt4 != 0) {
                                    TextView textViewLJ7 = LJ();
                                    if (textViewLJ7 != null) {
                                        StringBuilder sb2 = StringBuilderCache.get();
                                        sb2.append(iOptInt4);
                                        sb2.append(" + 个任务正在进行");
                                        textViewLJ7.setText(StringBuilderCache.release(sb2));
                                        break;
                                    }
                                } else if (iOptInt5 != 0) {
                                    TextView textViewLJ8 = LJ();
                                    if (textViewLJ8 != null) {
                                        textViewLJ8.setText("立即安装");
                                        break;
                                    }
                                } else {
                                    if (iOptInt6 != 0 && (textViewLJ3 = LJ()) != null) {
                                        textViewLJ3.setText("立即打开");
                                    }
                                    TextView textViewLJ9 = LJ();
                                    if (textViewLJ9 != null) {
                                        textViewLJ9.setText("开始下载");
                                        break;
                                    }
                                }
                            }
                            break;
                        case 1040018084:
                            if (strOptString3.equals("onDownloadFailed")) {
                                int iOptInt7 = jSONObject.optInt("activeCount");
                                if (iOptInt7 == 0) {
                                    TextView textViewLJ10 = LJ();
                                    if (textViewLJ10 != null) {
                                        textViewLJ10.setText("开始下载");
                                        break;
                                    }
                                } else {
                                    TextView textViewLJ11 = LJ();
                                    if (textViewLJ11 != null) {
                                        StringBuilder sb3 = StringBuilderCache.get();
                                        sb3.append(iOptInt7);
                                        sb3.append(" + 个任务正在进行");
                                        textViewLJ11.setText(StringBuilderCache.release(sb3));
                                        break;
                                    }
                                }
                            }
                            break;
                        case 1326673813:
                            if (strOptString3.equals("onDownloadPaused")) {
                                int iOptInt8 = jSONObject.optInt("activeCount");
                                TextView textViewLJ12 = LJ();
                                if (textViewLJ12 != null) {
                                    StringBuilder sb4 = StringBuilderCache.get();
                                    sb4.append(iOptInt8);
                                    sb4.append(" + 个任务正在进行");
                                    textViewLJ12.setText(StringBuilderCache.release(sb4));
                                    break;
                                }
                            }
                            break;
                        case 1675860249:
                            if (strOptString3.equals("onDownloadFinished") && (textViewLJ4 = LJ()) != null) {
                                textViewLJ4.setText("立即安装");
                                break;
                            }
                            break;
                    }
                }
                break;
            case 1524907297:
                if (eventName.equals("mannor.onViewParams") && jSONObject != null) {
                    if (jSONObject.has("bottom_margin")) {
                        View view7 = this.LIZLLL;
                        if (view7 == null) {
                            layoutParams2 = null;
                        } else {
                            layoutParams2 = view7.getLayoutParams();
                        }
                        if (layoutParams2 instanceof ViewGroup.MarginLayoutParams) {
                            marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams2;
                            if (marginLayoutParams2 != null) {
                                marginLayoutParams2.bottomMargin = jSONObject.optInt("bottom_margin");
                            }
                        } else {
                            marginLayoutParams2 = null;
                        }
                        View view8 = this.LIZLLL;
                        if (view8 != null) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view8, marginLayoutParams2);
                        }
                    }
                    if (jSONObject.has("width")) {
                        View view9 = this.LIZLLL;
                        if (view9 == null) {
                            layoutParams = null;
                        } else {
                            layoutParams = view9.getLayoutParams();
                        }
                        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                            marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                            if (marginLayoutParams != null) {
                                marginLayoutParams.width = jSONObject.optInt("width");
                            }
                        } else {
                            marginLayoutParams = null;
                        }
                        View view10 = this.LIZLLL;
                        if (view10 != null) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view10, marginLayoutParams);
                            break;
                        }
                    }
                }
                break;
            case 1890309292:
                if (eventName.equals("mannor.onStartBling")) {
                    View viewLJFF11 = LJFF();
                    if (viewLJFF11 != null) {
                        viewLJFF11.setVisibility(0);
                    }
                    View viewLJFF12 = LJFF();
                    if (viewLJFF12 != null) {
                        viewLJFF12.setBackgroundResource(R.drawable.__res_0x7f0844de);
                    }
                    float fLIZIZ2 = C04BY.LIZIZ(this.LJ);
                    ObjectAnimator objectAnimatorOfFloat5 = ObjectAnimator.ofFloat(LJFF(), "translationX", -fLIZIZ2, fLIZIZ2);
                    this.LJIILJJIL = objectAnimatorOfFloat5;
                    if (objectAnimatorOfFloat5 != null) {
                        objectAnimatorOfFloat5.setDuration(1500L);
                    }
                    ObjectAnimator objectAnimator9 = this.LJIILJJIL;
                    if (objectAnimator9 != null) {
                        objectAnimator9.setRepeatCount(0);
                    }
                    ObjectAnimator objectAnimator10 = this.LJIILJJIL;
                    if (objectAnimator10 != null) {
                        objectAnimator10.start();
                        break;
                    }
                }
                break;
        }
    }

    public MannorNativeButtonView(C21505818zF mannorContextHolder, ComponentData componentData, String type) {
        Intrinsics.checkNotNullParameter(mannorContextHolder, "mannorContextHolder");
        Intrinsics.checkNotNullParameter(componentData, "componentData");
        Intrinsics.checkNotNullParameter(type, "type");
        this.LIZ = mannorContextHolder;
        this.LIZIZ = componentData;
        this.LIZJ = type;
        this.LJ = mannorContextHolder.LIZ;
        this.LJFF = LazyKt__LazyJVMKt.lazy(new ALambdaS875S0100000_44(this, 78));
        this.LJI = LazyKt__LazyJVMKt.lazy(new ALambdaS875S0100000_44(this, 84));
        this.LJII = LazyKt__LazyJVMKt.lazy(new ALambdaS875S0100000_44(this, 85));
        this.LJIIIIZZ = LazyKt__LazyJVMKt.lazy(new ALambdaS875S0100000_44(this, 81));
        this.LJIIIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS875S0100000_44(this, 80));
        this.LJIIJ = LazyKt__LazyJVMKt.lazy(new ALambdaS875S0100000_44(this, 77));
        this.LJIIJJI = LazyKt__LazyJVMKt.lazy(new ALambdaS875S0100000_44(this, 82));
        this.LJIIL = LazyKt__LazyJVMKt.lazy(new ALambdaS875S0100000_44(this, 79));
        this.LJIILIIL = LazyKt__LazyJVMKt.lazy(new ALambdaS875S0100000_44(this, 83));
    }
}
