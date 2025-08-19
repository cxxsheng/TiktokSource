package com.ss.android.ugc.aweme.search.common.view;

import X.AbstractC2128308Fi;
import X.C03Y4;
import X.C04YT;
import X.C08PC;
import X.C0XNL;
import X.C1174420gYf;
import X.C1174620gYz;
import X.C1174670gZ4;
import X.C1181190gja;
import X.C902903Ya;
import X.InterfaceC1095650eVc;
import Y.ACListenerS42S0100000_4;
import Y.AUListenerS189S0100000_1;
import Y.AUListenerS26S0101000_26;
import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.content.Context;
import android.text.Editable;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.dmt.ui.widget.DmtEditText;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.imagepipeline.image.ImageInfo;
import com.im.infra.utils.IMExtKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.aspect.utils.NoDoubleClickUtils;
import com.ss.android.ugc.aweme.homepage.tab.util.ViewExtKt;
import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;
import com.ss.android.ugc.aweme.search.common.utils.ECSearchContentType;
import com.ss.android.ugc.aweme.search.common.view.ECAISearchEditView;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import com.ss.android.ugc.aweme.settings.newdesgin.SearchNewDesignEraAB;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.android.ugc.aweme.utils.ViewExtensionFunctionsKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.vivo.push.BuildConfig;
import defpackage.v2;
import kotlin.Unit;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS356S0000000_4;
import kotlin.jvm.internal.ALambdaS127S1100000_1;
import kotlin.jvm.internal.ALambdaS857S0100000_26;
import kotlin.jvm.internal.ALambdaS885S0100000_1;
import kotlin.jvm.internal.ALambdaS910S0100000_26;
import kotlin.jvm.internal.ALambdaS96S0110000_26;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import t.TimonTransmit;

/* loaded from: classes20.dex */
public final class ECAISearchEditView extends C1174620gYz {
    public ImageView A;
    public ConstraintLayout B;
    public ImageView C;
    public TextView D;
    public ViewGroup E;
    public ImageView F;
    public TextView G;
    public SmartImageView H;
    public View I;

    /* renamed from: J, reason: collision with root package name */
    public View f12078J;
    public SmartImageView K;
    public ImageView L;
    public ImageView M;
    public boolean N;

    /* renamed from: O, reason: collision with root package name */
    public View f12079O;
    public SmartImageView P;
    public View Q;
    public int R;
    public ImageInfo S;
    public C08PC u;
    public ImageView v;
    public TextView w;
    public ImageView x;
    public DmtEditText y;
    public View z;

    @Override // X.C1174620gYz
    public final void LIZ() {
    }

    @Override // X.C1174620gYz
    public final void LJIIIIZZ(String color) {
        Intrinsics.checkNotNullParameter(color, "color");
    }

    @Override // X.C1174620gYz
    public final void LJIIIZ(C1174670gZ4 actionExtra, ECSearchContentType eCSearchContentType) {
        Intrinsics.checkNotNullParameter(actionExtra, "actionExtra");
    }

    @Override // X.C1174620gYz
    public final void LJIIJJI(C1174420gYf c1174420gYf) {
    }

    @Override // X.C1174620gYz
    public ImageView getBackIconViewV2() {
        return null;
    }

    @Override // X.C1174620gYz
    public View getEditBgView() {
        return null;
    }

    @Override // X.C1174620gYz
    public int[] getExtraLocation() {
        return new int[2];
    }

    @Override // X.C1174620gYz
    public int getLayoutId() {
        return R.layout.__res_0x7f0d2fc0;
    }

    @Override // X.C1174620gYz
    public ImageView getScanIconView() {
        return null;
    }

    @Override // X.C1174620gYz
    public ImageView getSearchIconView() {
        return null;
    }

    public final void setAISwitchBackgroundRealWidth(int i) {
    }

    @Override // X.C1174620gYz
    public void setSearchEditFactory(InterfaceC1095650eVc interfaceC1095650eVc) {
    }

    public final SmartImageView getAISugTextBackGroundView() {
        return this.H;
    }

    public final TextView getAISugTextView() {
        return this.G;
    }

    public final SmartImageView getAISwitchBackgroundFirstView() {
        return this.P;
    }

    public final SmartImageView getAISwitchBackgroundView() {
        return this.K;
    }

    public final ImageView getAISwitchPointView() {
        return this.L;
    }

    @Override // X.C1174620gYz
    public ImageView getBackIconView() {
        return this.v;
    }

    public final ImageView getCloseView() {
        return this.F;
    }

    @Override // X.C1174620gYz
    public DmtEditText getEditView() {
        return this.y;
    }

    public final C08PC getOnSearchEditViewListener() {
        return this.u;
    }

    public final ImageView getScanIconViewV2() {
        return this.A;
    }

    @Override // X.C1174620gYz
    public TextView getSearchTextView() {
        return this.w;
    }

    @Override // X.C1174620gYz
    public final void LJI() {
        DmtEditText dmtEditText = this.y;
        if (dmtEditText != null) {
            dmtEditText.requestFocus();
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class ViewVersion {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ ViewVersion[] $VALUES;
        public static final ViewVersion M_AI_VERSION;
        public static final ViewVersion OLD_VERSION;
        public static final ViewVersion SRP_AI_VERSION;

        public static EnumEntries<ViewVersion> getEntries() {
            return $ENTRIES;
        }

        public static ViewVersion[] values() {
            return (ViewVersion[]) $VALUES.clone();
        }

        static {
            ViewVersion viewVersion = new ViewVersion("OLD_VERSION", 0);
            OLD_VERSION = viewVersion;
            ViewVersion viewVersion2 = new ViewVersion("M_AI_VERSION", 1);
            M_AI_VERSION = viewVersion2;
            ViewVersion viewVersion3 = new ViewVersion("SRP_AI_VERSION", 2);
            SRP_AI_VERSION = viewVersion3;
            ViewVersion[] viewVersionArr = {viewVersion, viewVersion2, viewVersion3};
            $VALUES = viewVersionArr;
            $ENTRIES = EnumEntriesKt.enumEntries(viewVersionArr);
        }

        public static ViewVersion valueOf(String str) {
            return (ViewVersion) Enum.valueOf(ViewVersion.class, str);
        }

        public ViewVersion(String str, int i) {
        }
    }

    @Override // X.C1174620gYz
    public String getText() {
        Editable text;
        DmtEditText dmtEditText = this.y;
        if (dmtEditText != null) {
            text = dmtEditText.getText();
        } else {
            text = null;
        }
        return String.valueOf(text);
    }

    @Override // X.C1174620gYz
    public final void LIZJ() {
        DmtEditText dmtEditText = this.y;
        if (dmtEditText != null) {
            dmtEditText.setCursorVisible(false);
        }
        DmtEditText dmtEditText2 = this.y;
        if (dmtEditText2 != null) {
            dmtEditText2.setVisibility(0);
        }
        View view = this.z;
        if (view != null) {
            view.setVisibility(0);
        }
        C08PC c08pc = this.u;
        if (c08pc != null) {
            c08pc.onPageUpdate("result_style");
        }
    }

    @Override // X.C1174620gYz
    public final void LIZIZ() {
        DmtEditText dmtEditText = this.y;
        if (dmtEditText != null) {
            dmtEditText.setCursorVisible(true);
        }
        DmtEditText dmtEditText2 = this.y;
        if (dmtEditText2 != null) {
            dmtEditText2.setVisibility(0);
        }
        View view = this.z;
        if (view != null) {
            view.setVisibility(8);
        }
        C08PC c08pc = this.u;
        if (c08pc != null) {
            c08pc.onPageUpdate("middle_style");
        }
    }

    @Override // X.C1174620gYz
    public final void LIZLLL() {
        DmtEditText dmtEditText = this.y;
        if (dmtEditText != null) {
            dmtEditText.setCursorVisible(true);
        }
        DmtEditText dmtEditText2 = this.y;
        if (dmtEditText2 != null) {
            dmtEditText2.setVisibility(0);
        }
        View view = this.z;
        if (view != null) {
            view.setVisibility(8);
        }
        C08PC c08pc = this.u;
        if (c08pc != null) {
            c08pc.onPageUpdate("sug_style");
        }
    }

    public final void LJIILIIL() {
        try {
            if (this.G != null && this.H != null) {
                ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                SmartImageView smartImageView = this.H;
                if (smartImageView != null) {
                    valueAnimatorOfFloat.addUpdateListener(new AUListenerS26S0101000_26(smartImageView.getWidth(), this, 0));
                    valueAnimatorOfFloat.setDuration(300L);
                    ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(1.0f, 0.0f);
                    valueAnimatorOfFloat2.addUpdateListener(new AUListenerS189S0100000_1((Object) this, 242));
                    valueAnimatorOfFloat2.setDuration(100L);
                    AnimatorSet animatorSet = new AnimatorSet();
                    animatorSet.playTogether(valueAnimatorOfFloat, valueAnimatorOfFloat2);
                    C902903Ya.LIZ(animatorSet, new ALambdaS885S0100000_1(this, 266));
                    animatorSet.start();
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.com.v.ECAISearchEditView", "shrinkAISugText", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    @Override // X.C1174620gYz
    public final void LJFF() {
        float f;
        this.B = (ConstraintLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.w79);
        this.v = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.w74);
        this.w = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.w7__res_0x7f0a9787);
        ImageView imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.w7m);
        this.x = imageView;
        Context context = getContext();
        if (SearchNewDesignEraAB.INSTANCE.enable()) {
            f = 10.0f;
        } else {
            f = 8.0f;
        }
        ViewExtKt.setMarginStart(imageView, (int) UIUtils.dip2Px(context, f));
        this.y = (DmtEditText) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.w7n);
        this.z = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.jav);
        this.Q = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.w76);
        this.A = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.w72);
        this.C = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.w75);
        this.D = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.w7__res_0x7f0a9788);
        this.E = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.w7_);
        this.F = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.w6__res_0x7f0a975e);
        this.G = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.ab__res_0x7f0a06ee);
        SmartImageView smartImageView = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.ab9);
        this.H = smartImageView;
        if (smartImageView != null) {
            smartImageView.setScaleType(ImageView.ScaleType.MATRIX);
        }
        this.I = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.abz);
        this.f12078J = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.ab3);
        this.K = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.ab4);
        this.f12079O = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.ab6);
        this.P = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.ab5);
        this.L = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.ab7);
        this.M = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.w8d);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.w7__res_0x7f0a9785);
        View view = this.f12078J;
        if (view != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS42S0100000_4(this, 498));
        }
        View view2 = this.f12079O;
        if (view2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view2, new ACListenerS42S0100000_4(this, 499));
        }
        TextView textView = this.G;
        if (textView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView, new ACListenerS42S0100000_4(this, LivePhotoEditExperiments.DEFAULT));
        }
        SmartImageView smartImageView2 = this.H;
        if (smartImageView2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(smartImageView2, new ACListenerS42S0100000_4(this, 501));
        }
        ImageView imageView2 = this.M;
        if (imageView2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView2, new ACListenerS42S0100000_4(this, 502));
        }
        ImageView imageView3 = this.v;
        if (imageView3 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView3, new ACListenerS42S0100000_4(this, 503));
        }
        ImageView imageView4 = this.C;
        if (imageView4 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView4, new ACListenerS42S0100000_4(this, BuildConfig.VERSION_CODE));
        }
        ImageView imageView5 = this.F;
        if (imageView5 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView5, new ACListenerS42S0100000_4(this, 505));
        }
        DmtEditText dmtEditText = this.y;
        if (dmtEditText != null) {
            dmtEditText.addTextChangedListener(new TextWatcher() { // from class: X.0gZ8
                @Override // android.text.TextWatcher
                public final void afterTextChanged(Editable editable) {
                }

                @Override // android.text.TextWatcher
                public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
                }

                @Override // android.text.TextWatcher
                public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
                    String string;
                    if (!this.a.getFlagText()) {
                        C08PC c08pc = this.a.u;
                        if (c08pc != null) {
                            if (charSequence != null) {
                                string = charSequence.toString();
                            } else {
                                string = null;
                            }
                            c08pc.onQueryWordChanged(string);
                            return;
                        }
                        return;
                    }
                    this.a.setFlagText(false);
                }
            });
        }
        DmtEditText dmtEditText2 = this.y;
        if (dmtEditText2 != null) {
            dmtEditText2.setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: X.0gZ6
                @Override // android.widget.TextView.OnEditorActionListener
                public final boolean onEditorAction(TextView textView2, int i, KeyEvent keyEvent) {
                    Editable text;
                    if (!NoDoubleClickUtils.isDoubleClick(textView2) && i == 3) {
                        ECAISearchEditView eCAISearchEditView = this.a;
                        DmtEditText dmtEditText3 = eCAISearchEditView.y;
                        CharSequence hint = null;
                        if (dmtEditText3 != null) {
                            text = dmtEditText3.getText();
                        } else {
                            text = null;
                        }
                        String strLJ = eCAISearchEditView.LJ(String.valueOf(text));
                        ECAISearchEditView eCAISearchEditView2 = this.a;
                        C08PC c08pc = eCAISearchEditView2.u;
                        if (c08pc != null) {
                            DmtEditText dmtEditText4 = eCAISearchEditView2.y;
                            if (dmtEditText4 != null) {
                                hint = dmtEditText4.getHint();
                            }
                            c08pc.onSearchBtnSearch(String.valueOf(hint), strLJ, 1);
                        }
                    }
                    return true;
                }
            });
        }
        AbstractC2128308Fi abstractC2128308Fi = new AbstractC2128308Fi() { // from class: X.0gZ2
            public String b;

            @Override // X.AbstractViewOnTouchListenerC2128208Fh
            public final void LIZIZ(MotionEvent event, View view3) {
                Intrinsics.checkNotNullParameter(view3, "view");
                Intrinsics.checkNotNullParameter(event, "event");
                if (this.b != null) {
                    this.b = null;
                }
            }

            @Override // X.AbstractViewOnTouchListenerC2128208Fh
            public final void LIZJ(MotionEvent event, View view3) {
                Editable text;
                Intrinsics.checkNotNullParameter(view3, "view");
                Intrinsics.checkNotNullParameter(event, "event");
                System.currentTimeMillis();
                this.b = C21579419Qn.LIZJ();
                ECAISearchEditView eCAISearchEditView = this.c;
                DmtEditText dmtEditText3 = eCAISearchEditView.y;
                CharSequence hint = null;
                if (dmtEditText3 != null) {
                    text = dmtEditText3.getText();
                } else {
                    text = null;
                }
                String strLJ = eCAISearchEditView.LJ(String.valueOf(text));
                ECAISearchEditView eCAISearchEditView2 = this.c;
                C08PC c08pc = eCAISearchEditView2.u;
                if (c08pc != null) {
                    DmtEditText dmtEditText4 = eCAISearchEditView2.y;
                    if (dmtEditText4 != null) {
                        hint = dmtEditText4.getHint();
                    }
                    c08pc.onSearchBtnPredictSearch(String.valueOf(hint), strLJ);
                }
            }

            @Override // X.AbstractViewOnTouchListenerC2128208Fh
            public final void LIZ(boolean z, View view3, MotionEvent event) {
                Editable text;
                ECAISearchEditView eCAISearchEditView;
                C08PC c08pc;
                Intrinsics.checkNotNullParameter(view3, "view");
                Intrinsics.checkNotNullParameter(event, "event");
                ECAISearchEditView eCAISearchEditView2 = this.c;
                DmtEditText dmtEditText3 = eCAISearchEditView2.y;
                CharSequence hint = null;
                if (dmtEditText3 != null) {
                    text = dmtEditText3.getText();
                } else {
                    text = null;
                }
                String strLJ = eCAISearchEditView2.LJ(String.valueOf(text));
                if (!z) {
                    if (this.b != null) {
                        this.b = null;
                        return;
                    }
                    return;
                }
                System.currentTimeMillis();
                if (NoDoubleClickUtils.isDoubleClick(view3) || (c08pc = (eCAISearchEditView = this.c).u) == null) {
                    return;
                }
                DmtEditText dmtEditText4 = eCAISearchEditView.y;
                if (dmtEditText4 != null) {
                    hint = dmtEditText4.getHint();
                }
                c08pc.onSearchBtnSearch(String.valueOf(hint), strLJ, 2);
            }
        };
        TextView textView2 = this.w;
        if (textView2 != null) {
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(textView2, abstractC2128308Fi);
        }
        TextView textView3 = this.D;
        if (textView3 != null) {
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(textView3, abstractC2128308Fi);
        }
        ImageView imageView6 = this.A;
        if (imageView6 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView6, new ACListenerS42S0100000_4(this, 497));
        }
    }

    @Override // X.C1174620gYz
    public void setOnSearchEditViewListener(C08PC c08pc) {
        this.u = c08pc;
    }

    public final void setSrpAIEntranceViewVisible(boolean z) {
        this.N = z;
    }

    public final void setSrpScanRightMargin(int i) {
        this.R = i;
    }

    @Override // X.C1174620gYz
    public final boolean LJII(String str) {
        StringExtKt.isNotNullOrEmpty(str);
        return false;
    }

    public final void setAISwitchBackgroundImageInfo(ImageInfo imageInfo) {
        Intrinsics.checkNotNullParameter(imageInfo, "imageInfo");
        this.S = imageInfo;
    }

    @Override // X.C1174620gYz
    public void setSelection(int i) {
        DmtEditText dmtEditText = this.y;
        if (dmtEditText != null) {
            dmtEditText.setSelection(i);
        }
    }

    @Override // X.C1174620gYz
    public void setText(String str) {
        C08PC c08pc;
        if (str != null) {
            setFlagText(true);
            DmtEditText dmtEditText = this.y;
            if (dmtEditText != null) {
                dmtEditText.setText(str);
            }
            if (str.length() == 0 && (c08pc = this.u) != null) {
                c08pc.onQueryWordChanged("");
            }
        }
    }

    @Override // X.C1174620gYz
    public final String LJ(String originText) {
        Intrinsics.checkNotNullParameter(originText, "originText");
        if (TextUtils.isEmpty(originText) || !StringsKt__StringsKt.contains$default((CharSequence) originText, (CharSequence) "\u200b", false, 2, (Object) null)) {
            return originText;
        }
        return StringsKt__StringsKt.trim((CharSequence) StringsKt__StringsJVMKt.replace$default(originText, "\u200b", "", false, 4, (Object) null)).toString();
    }

    @Override // X.C1174620gYz, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.com.v.ECAISearchEditView", "com_ss_android_ugc_aweme_search_common_view_ECAISearchEditView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LJIIL(String aiSug) {
        int width;
        TextPaint paint;
        Intrinsics.checkNotNullParameter(aiSug, "aiSug");
        SmartImageView smartImageView = this.H;
        if (smartImageView != null) {
            width = smartImageView.getWidth();
        } else {
            width = 0;
        }
        TextView textView = this.G;
        if (textView != null && (paint = textView.getPaint()) != null) {
            int iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 79, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())) + MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 12, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())) + ((int) paint.measureText(aiSug));
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            valueAnimatorOfFloat.addUpdateListener(new AUListenerS189S0100000_1((Object) this, 239));
            ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(width, iRoundToInt);
            valueAnimatorOfInt.addUpdateListener(new AUListenerS189S0100000_1((Object) this, ReportExperiment.MASK_REPORT));
            AnimatorSet animatorSet = new AnimatorSet();
            animatorSet.playTogether(valueAnimatorOfFloat, valueAnimatorOfInt);
            animatorSet.setDuration(100L);
            C902903Ya.LIZ(animatorSet, new ALambdaS127S1100000_1(this, aiSug, 3));
            ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
            valueAnimatorOfFloat2.addUpdateListener(new AUListenerS189S0100000_1((Object) this, 241));
            valueAnimatorOfFloat2.setDuration(100L);
            AnimatorSet animatorSet2 = new AnimatorSet();
            animatorSet2.playSequentially(animatorSet, valueAnimatorOfFloat2);
            animatorSet2.start();
            return;
        }
        "Required value was null.".toString();
        throw new IllegalArgumentException("Required value was null.");
    }

    public final void LJIILLIIL(Function0<Unit> aiSwitchBtnAnimation) {
        Intrinsics.checkNotNullParameter(aiSwitchBtnAnimation, "aiSwitchBtnAnimation");
        AnimatorSet animatorSet = new AnimatorSet();
        ValueAnimator valueAnimatorLIZ = C03Y4.LIZ(1.0f, 0.0f, 50L, new ALambdaS910S0100000_26(this, 426));
        TimonTransmit.android_animation_Animator_addListener(valueAnimatorLIZ, new C04YT(new ALambdaS857S0100000_26(this, 833)));
        AnimatorSet animatorSet2 = new AnimatorSet();
        animatorSet2.playSequentially(C03Y4.LIZ(1.0f, 0.0f, 200L, new ALambdaS910S0100000_26(this, 428)), C03Y4.LIZ(0.0f, 1.0f, 100L, new ALambdaS910S0100000_26(this, 429)));
        AnimatorSet animatorSet3 = new AnimatorSet();
        animatorSet3.playSequentially(C03Y4.LIZ(1.0f, 0.0f, 100L, AFLambdaS356S0000000_4.get$arr$(552)), C03Y4.LIZ(0.0f, 1.0f, 260L, new ALambdaS910S0100000_26(this, 430)), C03Y4.LIZ(0.0f, 1.0f, 300L, new ALambdaS910S0100000_26(this, 431)));
        animatorSet.playTogether(valueAnimatorLIZ, C03Y4.LIZ(0.0f, 1.0f, 340L, new ALambdaS910S0100000_26(this, 427)), animatorSet2, animatorSet3);
        TimonTransmit.android_animation_Animator_addListener(animatorSet, new Animator.AnimatorListener() { // from class: X.0gjj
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
            public final void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                TextView textView = this.a.w;
                if (textView != null) {
                    textView.setVisibility(8);
                }
                ImageView imageView = this.a.x;
                if (imageView != null) {
                    imageView.setVisibility(8);
                }
                ImageView imageView2 = this.a.v;
                if (imageView2 != null) {
                    imageView2.setVisibility(8);
                }
                TextView textView2 = this.a.w;
                if (textView2 != null) {
                    textView2.setAlpha(1.0f);
                }
                ImageView imageView3 = this.a.x;
                if (imageView3 != null) {
                    imageView3.setAlpha(1.0f);
                }
                ImageView imageView4 = this.a.v;
                if (imageView4 != null) {
                    imageView4.setAlpha(1.0f);
                }
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                ViewGroup viewGroup = this.a.E;
                if (viewGroup != null) {
                    viewGroup.setAlpha(0.0f);
                }
                View view = this.a.I;
                if (view != null) {
                    view.setAlpha(0.0f);
                }
                ImageView imageView = this.a.C;
                if (imageView != null) {
                    imageView.setAlpha(0.0f);
                }
                ViewGroup viewGroup2 = this.a.E;
                if (viewGroup2 != null) {
                    viewGroup2.setVisibility(0);
                }
                View view2 = this.a.I;
                if (view2 != null) {
                    view2.setVisibility(0);
                }
                ImageView imageView2 = this.a.C;
                if (imageView2 != null) {
                    imageView2.setVisibility(0);
                }
            }
        });
        TimonTransmit.android_animation_Animator_addListener(animatorSet, new C04YT(new ALambdaS857S0100000_26(aiSwitchBtnAnimation, 834)));
        animatorSet.start();
    }

    public final void LJIILJJIL(ViewVersion viewVersion) {
        float f;
        DisplayMetrics displayMetrics;
        if (viewVersion != null) {
            int i = C1181190gja.LIZ[viewVersion.ordinal()];
            if (i != 1) {
                if (i == 2 || i == 3) {
                    ImageView imageView = this.v;
                    if (imageView != null) {
                        imageView.setVisibility(0);
                    }
                    TextView textView = this.w;
                    if (textView != null) {
                        textView.setVisibility(0);
                    }
                    ImageView imageView2 = this.x;
                    if (imageView2 != null) {
                        imageView2.setVisibility(0);
                    }
                    ViewGroup viewGroup = this.E;
                    if (viewGroup != null) {
                        viewGroup.setVisibility(8);
                    }
                    View view = this.I;
                    if (view != null) {
                        view.setVisibility(8);
                    }
                    ImageView imageView3 = this.C;
                    if (imageView3 != null) {
                        imageView3.setVisibility(8);
                    }
                    View view2 = this.Q;
                    if (view2 != null) {
                        IMExtKt.setHeight(view2, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 36, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                    }
                    ConstraintLayout constraintLayout = this.B;
                    if (constraintLayout != null) {
                        IMExtKt.setHeight(constraintLayout, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 44, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                    }
                    View view3 = this.Q;
                    if (view3 != null) {
                        float f2 = 4;
                        ViewExtensionFunctionsKt.setMargin(view3, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 48, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 58, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                    }
                    if (viewVersion == ViewVersion.OLD_VERSION) {
                        f = 12;
                        displayMetrics = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics();
                    } else {
                        f = this.R;
                        displayMetrics = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics();
                    }
                    int iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, displayMetrics));
                    ImageView imageView4 = this.A;
                    if (imageView4 != null) {
                        ViewExtensionFunctionsKt.setMargin(imageView4, -1, -1, iRoundToInt, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 8, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                    }
                    DmtEditText dmtEditText = this.y;
                    if (dmtEditText != null) {
                        ViewExtensionFunctionsKt.setMargin(dmtEditText, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 27, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 8, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 71, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), -1);
                    }
                    if (this.N) {
                        ImageView imageView5 = this.M;
                        if (imageView5 != null) {
                            imageView5.setAlpha(1.0f);
                        }
                        ImageView imageView6 = this.M;
                        if (imageView6 != null) {
                            imageView6.setVisibility(0);
                        }
                    }
                }
            } else {
                ImageView imageView7 = this.v;
                if (imageView7 != null) {
                    imageView7.setVisibility(8);
                }
                TextView textView2 = this.w;
                if (textView2 != null) {
                    textView2.setVisibility(8);
                }
                ImageView imageView8 = this.x;
                if (imageView8 != null) {
                    imageView8.setVisibility(8);
                }
                ViewGroup viewGroup2 = this.E;
                if (viewGroup2 != null) {
                    viewGroup2.setVisibility(0);
                }
                View view4 = this.I;
                if (view4 != null) {
                    view4.setVisibility(0);
                }
                ImageView imageView9 = this.C;
                if (imageView9 != null) {
                    imageView9.setVisibility(0);
                }
                ConstraintLayout constraintLayout2 = this.B;
                if (constraintLayout2 != null) {
                    IMExtKt.setHeight(constraintLayout2, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 78, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                }
                View view5 = this.Q;
                if (view5 != null) {
                    IMExtKt.setHeight(view5, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 76, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                }
                View view6 = this.Q;
                if (view6 != null) {
                    float f3 = 8;
                    float f4 = 0;
                    ViewExtensionFunctionsKt.setMargin(view6, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f3, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f4, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f3, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f4, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                }
                ImageView imageView10 = this.A;
                if (imageView10 != null) {
                    ViewExtensionFunctionsKt.setMargin(imageView10, -1, -1, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 70, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 12, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                }
                DmtEditText dmtEditText2 = this.y;
                if (dmtEditText2 != null) {
                    ViewExtensionFunctionsKt.setMargin(dmtEditText2, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 30, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 9, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 29, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), -1);
                }
            }
        }
        requestLayout();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ECAISearchEditView(ViewVersion originViewVersion, Context context) {
        super(context, null);
        Intrinsics.checkNotNullParameter(originViewVersion, "originViewVersion");
        Intrinsics.checkNotNullParameter(context, "context");
        this.R = 12;
        LJIILJJIL(originViewVersion);
    }

    public final void LJIILL(ViewVersion oldViewVersion, ViewVersion newViewVersion, boolean z) {
        Intrinsics.checkNotNullParameter(oldViewVersion, "oldViewVersion");
        Intrinsics.checkNotNullParameter(newViewVersion, "newViewVersion");
        ViewVersion viewVersion = ViewVersion.M_AI_VERSION;
        if (oldViewVersion == viewVersion && newViewVersion == ViewVersion.SRP_AI_VERSION) {
            AnimatorSet animatorSet = new AnimatorSet();
            Animator[] animatorArr = new Animator[4];
            Animator animatorLIZ = C03Y4.LIZ(1.0f, 0.0f, 40L, new ALambdaS910S0100000_26(this, 413));
            TimonTransmit.android_animation_Animator_addListener(animatorLIZ, new C04YT(new ALambdaS857S0100000_26(this, 831)));
            animatorArr[0] = animatorLIZ;
            AnimatorSet animatorSet2 = new AnimatorSet();
            AnimatorSet animatorSet3 = new AnimatorSet();
            animatorSet3.playTogether(C03Y4.LIZ(0.0f, 1.0f, 240L, new ALambdaS910S0100000_26(this, 415)), C03Y4.LIZ(0.0f, 1.0f, 200L, new ALambdaS910S0100000_26(this, 416)));
            animatorSet2.playSequentially(C03Y4.LIZ(1.0f, 0.0f, 100L, new ALambdaS910S0100000_26(this, 414)), animatorSet3);
            animatorArr[1] = animatorSet2;
            animatorArr[2] = C03Y4.LIZ(0.0f, 1.0f, 340L, new ALambdaS910S0100000_26(this, 417));
            AnimatorSet animatorSet4 = new AnimatorSet();
            if (this.N) {
                AnimatorSet animatorSet5 = new AnimatorSet();
                AnimatorSet animatorSet6 = new AnimatorSet();
                animatorSet6.playSequentially(C03Y4.LIZ(0.0f, 1.0f, 200L, new ALambdaS910S0100000_26(this, 418)), C03Y4.LIZ(0.0f, 1.0f, 100L, new ALambdaS910S0100000_26(this, 419)));
                animatorSet5.playTogether(animatorSet6, C03Y4.LIZ(0.0f, 1.0f, 200L, new ALambdaS910S0100000_26(this, 420)));
                animatorSet4.playSequentially(C03Y4.LIZ(1.0f, 0.0f, 400L, AFLambdaS356S0000000_4.get$arr$(550)), animatorSet5);
            }
            animatorArr[3] = animatorSet4;
            animatorSet.playTogether(animatorArr);
            TimonTransmit.android_animation_Animator_addListener(animatorSet, new Animator.AnimatorListener() { // from class: X.0gjh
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
                public final void onAnimationEnd(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    ViewGroup viewGroup = this.a.E;
                    if (viewGroup != null) {
                        viewGroup.setVisibility(8);
                    }
                    View view = this.a.I;
                    if (view != null) {
                        view.setVisibility(8);
                    }
                    ImageView imageView = this.a.C;
                    if (imageView != null) {
                        imageView.setVisibility(8);
                    }
                    ViewGroup viewGroup2 = this.a.E;
                    if (viewGroup2 != null) {
                        viewGroup2.setAlpha(1.0f);
                    }
                    View view2 = this.a.I;
                    if (view2 != null) {
                        view2.setAlpha(1.0f);
                    }
                    ImageView imageView2 = this.a.C;
                    if (imageView2 != null) {
                        imageView2.setAlpha(1.0f);
                    }
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationStart(Animator animation) {
                    ImageView imageView;
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    ImageView imageView2 = this.a.v;
                    if (imageView2 != null) {
                        imageView2.setAlpha(0.0f);
                    }
                    TextView textView = this.a.w;
                    if (textView != null) {
                        textView.setAlpha(0.0f);
                    }
                    ImageView imageView3 = this.a.x;
                    if (imageView3 != null) {
                        imageView3.setAlpha(0.0f);
                    }
                    ImageView imageView4 = this.a.M;
                    if (imageView4 != null) {
                        imageView4.setAlpha(0.0f);
                    }
                    ImageView imageView5 = this.a.v;
                    if (imageView5 != null) {
                        imageView5.setVisibility(0);
                    }
                    TextView textView2 = this.a.w;
                    if (textView2 != null) {
                        textView2.setVisibility(0);
                    }
                    ImageView imageView6 = this.a.x;
                    if (imageView6 != null) {
                        imageView6.setVisibility(0);
                    }
                    ECAISearchEditView eCAISearchEditView = this.a;
                    if (eCAISearchEditView.N && (imageView = eCAISearchEditView.M) != null) {
                        imageView.setVisibility(0);
                    }
                }
            });
            animatorSet.start();
        }
        if (oldViewVersion == ViewVersion.SRP_AI_VERSION && newViewVersion == viewVersion) {
            AnimatorSet animatorSet7 = new AnimatorSet();
            ValueAnimator valueAnimatorLIZ = C03Y4.LIZ(1.0f, 0.0f, 50L, new ALambdaS910S0100000_26(this, 421));
            TimonTransmit.android_animation_Animator_addListener(valueAnimatorLIZ, new C04YT(new ALambdaS857S0100000_26(this, 832)));
            AnimatorSet animatorSet8 = new AnimatorSet();
            animatorSet8.playSequentially(C03Y4.LIZ(1.0f, 0.0f, 200L, new ALambdaS910S0100000_26(this, 423)), C03Y4.LIZ(0.0f, 1.0f, 100L, new ALambdaS910S0100000_26(this, 424)));
            AnimatorSet animatorSet9 = new AnimatorSet();
            animatorSet9.playSequentially(C03Y4.LIZ(1.0f, 0.0f, 100L, AFLambdaS356S0000000_4.get$arr$(551)), C03Y4.LIZ(0.0f, 1.0f, 260L, new ALambdaS96S0110000_26(z, this, 3)), C03Y4.LIZ(0.0f, 1.0f, 300L, new ALambdaS910S0100000_26(this, 425)));
            animatorSet7.playTogether(valueAnimatorLIZ, C03Y4.LIZ(0.0f, 1.0f, 340L, new ALambdaS910S0100000_26(this, 422)), animatorSet8, animatorSet9);
            TimonTransmit.android_animation_Animator_addListener(animatorSet7, new Animator.AnimatorListener() { // from class: X.0gji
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
                    ViewGroup viewGroup = this.a.E;
                    if (viewGroup != null) {
                        viewGroup.setAlpha(0.0f);
                    }
                    View view = this.a.I;
                    if (view != null) {
                        view.setAlpha(0.0f);
                    }
                    ImageView imageView = this.a.C;
                    if (imageView != null) {
                        imageView.setAlpha(0.0f);
                    }
                    ViewGroup viewGroup2 = this.a.E;
                    if (viewGroup2 != null) {
                        viewGroup2.setVisibility(0);
                    }
                    View view2 = this.a.I;
                    if (view2 != null) {
                        view2.setVisibility(0);
                    }
                    ImageView imageView2 = this.a.C;
                    if (imageView2 != null) {
                        imageView2.setVisibility(0);
                    }
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    TextView textView = this.a.w;
                    if (textView != null) {
                        textView.setVisibility(8);
                    }
                    ImageView imageView = this.a.x;
                    if (imageView != null) {
                        imageView.setVisibility(8);
                    }
                    ImageView imageView2 = this.a.v;
                    if (imageView2 != null) {
                        imageView2.setVisibility(8);
                    }
                    ImageView imageView3 = this.a.M;
                    if (imageView3 != null) {
                        imageView3.setVisibility(8);
                    }
                    TextView textView2 = this.a.w;
                    if (textView2 != null) {
                        textView2.setAlpha(1.0f);
                    }
                    ImageView imageView4 = this.a.x;
                    if (imageView4 != null) {
                        imageView4.setAlpha(1.0f);
                    }
                    ImageView imageView5 = this.a.v;
                    if (imageView5 != null) {
                        imageView5.setAlpha(1.0f);
                    }
                    ImageView imageView6 = this.a.M;
                    if (imageView6 != null) {
                        imageView6.setAlpha(1.0f);
                    }
                }
            });
            animatorSet7.start();
        }
    }
}
