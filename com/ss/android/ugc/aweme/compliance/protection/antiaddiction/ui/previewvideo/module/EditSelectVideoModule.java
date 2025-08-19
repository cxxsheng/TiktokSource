package com.ss.android.ugc.aweme.compliance.protection.antiaddiction.ui.previewvideo.module;

import X.AbstractC1314280kCF;
import X.AbstractC1314320kCJ;
import X.AbstractC1314360kCN;
import X.C1299490joO;
import X.C1302080jsZ;
import X.C1314290kCG;
import X.C1314310kCI;
import X.C1314350kCM;
import X.C1314370kCO;
import X.C1422905aq;
import X.InterfaceC1314340kCL;
import X.InterfaceC1314430kCU;
import X.ViewOnClickListenerC1228504ka;
import X.ViewTreeObserverOnGlobalLayoutListenerC1314410kCS;
import Y.ACListenerS40S0100000_2;
import Y.ACListenerS65S0100000_28;
import Y.AUListenerS192S0100000_4;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Context;
import android.text.Editable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.DecelerateInterpolator;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.button.DuxButton;
import com.bytedance.ies.dmt.ui.widget.DmtEditText;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.KeyboardUtils;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.compliance.protection.antiaddiction.ui.previewvideo.model.AbsTitleConfig;
import com.ss.android.ugc.aweme.compliance.protection.antiaddiction.ui.previewvideo.model.PreviewVideoConfig;
import com.ss.android.ugc.aweme.compliance.protection.antiaddiction.ui.previewvideo.model.RemindType;
import com.ss.android.ugc.aweme.compliance.protection.antiaddiction.ui.previewvideo.model.VideoType;
import com.ss.android.ugc.aweme.compliance.protection.antiaddiction.ui.previewvideo.viewmodel.VideoSelectVM;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.ALambdaS833S0100000_2;
import kotlin.jvm.internal.ALambdaS859S0100000_28;
import kotlin.jvm.internal.ALambdaS912S0100000_28;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import t.TimonTransmit;

/* loaded from: classes22.dex */
public class EditSelectVideoModule extends AbstractC1314280kCF implements InterfaceC1314340kCL, CoroutineScope {
    public final /* synthetic */ CoroutineScope b;
    public final PreviewVideoConfig c;
    public final String d;
    public final AbstractC1314320kCJ e;
    public final Fragment f;
    public TextView g;
    public TextView h;
    public View i;
    public LinearLayout j;
    public DmtEditText k;
    public DmtTextView l;

    /* renamed from: m, reason: collision with root package name */
    public DuxButton f9249m;
    public View n;
    public ViewGroup o;
    public final C1314290kCG p;
    public Animator q;
    public C1314310kCI r;
    public VideoSelectVM s;

    /* renamed from: t, reason: collision with root package name */
    public AbsTitleConfig f9250t;
    public final C1314370kCO u;
    public final C1314350kCM v;
    public final int w;
    public boolean x;
    public final Lazy y;
    public final Lazy z;

    public int LJI() {
        return R.id.uh7;
    }

    public int LJII() {
        return R.id.uj4;
    }

    public int LJIIIIZZ() {
        return R.id.uj2;
    }

    public int LJIIL() {
        return R.id.ukt;
    }

    public int LJIILIIL() {
        return R.id.ukr;
    }

    @Override // kotlinx.coroutines.CoroutineScope
    public final CoroutineContext getCoroutineContext() {
        return this.b.getCoroutineContext();
    }

    @Override // X.AbstractC1314280kCF
    public final void LIZJ() {
        C1314290kCG c1314290kCG = this.p;
        DmtEditText dmtEditText = this.k;
        c1314290kCG.getClass();
        KeyboardUtils.dismissKeyboard(dmtEditText);
        if (dmtEditText != null) {
            dmtEditText.clearFocus();
        }
        ViewTreeObserverOnGlobalLayoutListenerC1314410kCS viewTreeObserverOnGlobalLayoutListenerC1314410kCS = c1314290kCG.LIZIZ;
        if (viewTreeObserverOnGlobalLayoutListenerC1314410kCS != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnGlobalLayoutListener(viewTreeObserverOnGlobalLayoutListenerC1314410kCS.getContentView().getViewTreeObserver(), viewTreeObserverOnGlobalLayoutListenerC1314410kCS);
            Context context = viewTreeObserverOnGlobalLayoutListenerC1314410kCS.a;
            if ((context instanceof Activity) && !((Activity) context).isFinishing()) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_dismiss(viewTreeObserverOnGlobalLayoutListenerC1314410kCS);
            }
            QmiHandler.removeMessages2(viewTreeObserverOnGlobalLayoutListenerC1314410kCS.f, 1000);
        }
        c1314290kCG.LIZIZ = null;
        CoroutineScopeKt.cancel$default(this, null, 1, null);
    }

    @Override // X.InterfaceC1314340kCL
    public final void onKeyboardClosed() {
        int i;
        ViewGroup.LayoutParams layoutParams;
        Animator animator = this.q;
        if (animator != null) {
            animator.cancel();
        }
        int[] iArr = new int[2];
        View view = this.n;
        if (view != null && (layoutParams = view.getLayoutParams()) != null) {
            i = layoutParams.height;
        } else {
            i = C1314290kCG.LJ;
        }
        iArr[0] = i;
        iArr[1] = 0;
        ValueAnimator valueAnimatorOfInt = ObjectAnimator.ofInt(iArr);
        valueAnimatorOfInt.setDuration(200L);
        valueAnimatorOfInt.setInterpolator(new DecelerateInterpolator());
        valueAnimatorOfInt.addUpdateListener(new AUListenerS192S0100000_4(this, 73));
        TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfInt, new AnimatorListenerAdapter() { // from class: X.08Fw
            public DelegateAnimatorListener _d_p;
            public boolean a;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                this.a = true;
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                if (!this.a) {
                    LinearLayout linearLayout = this.b.j;
                    if (linearLayout != null) {
                        linearLayout.setVisibility(8);
                    }
                    View view2 = this.b.i;
                    if (view2 != null) {
                        view2.setVisibility(8);
                    }
                }
            }
        });
        valueAnimatorOfInt.start();
        this.q = valueAnimatorOfInt;
    }

    public final void LJIIIZ() {
        String strLIZJ;
        String str;
        PreviewVideoConfig previewVideoConfig = this.c;
        RemindType remindType = previewVideoConfig.b;
        VideoType videoType = previewVideoConfig.c;
        String enterFrom = previewVideoConfig.e;
        AbsTitleConfig absTitleConfig = this.f9250t;
        String str2 = "";
        if (absTitleConfig == null || (strLIZJ = absTitleConfig.LIZJ()) == null) {
            strLIZJ = "";
        }
        PreviewVideoConfig previewVideoConfig2 = this.c;
        String str3 = previewVideoConfig2.f;
        String str4 = previewVideoConfig2.g;
        Intrinsics.checkNotNullParameter(remindType, "remindType");
        Intrinsics.checkNotNullParameter(videoType, "videoType");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        int i = C1299490joO.LIZ[remindType.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    throw new NoWhenBranchMatchedException();
                }
                return;
            }
            str = "rest_alert_video_setting_click";
        } else {
            str = "sleep_alert_video_setting_click";
        }
        Pair[] pairArr = new Pair[5];
        pairArr[0] = TuplesKt.to("enter_from", enterFrom);
        pairArr[1] = TuplesKt.to("video_type", C1302080jsZ.LIZ(videoType));
        pairArr[2] = TuplesKt.to("title_type", strLIZJ);
        if (str3 == null) {
            str3 = "";
        }
        pairArr[3] = TuplesKt.to("pre_page", str3);
        if (str4 != null) {
            str2 = str4;
        }
        pairArr[4] = TuplesKt.to("video_tag", str2);
        TrackerAttributionWrapper.mobClickHelperOnEventV3(str, (Map<String, String>) MapsKt__MapsKt.mapOf(pairArr), "com.ss.android.ugc.aweme.compliance.protection.antiaddiction.ui.previewvideo.util.MobUtils", "com.ss.android.ugc.aweme.compliance.protection.antiaddiction.ui.previewvideo.util.MobUtils", "mobEditIconClick", "(Lcom/ss/android/ugc/aweme/compliance/protection/antiaddiction/ui/previewvideo/model/RemindType;Lcom/ss/android/ugc/aweme/compliance/protection/antiaddiction/ui/previewvideo/model/VideoType;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "0");
    }

    public final void LJIIJ() {
        Editable text;
        String strLIZJ;
        String str;
        DmtEditText dmtEditText = this.k;
        if (dmtEditText != null && (text = dmtEditText.getText()) != null && !StringsKt__StringsKt.isBlank(text)) {
            AbsTitleConfig absTitleConfig = this.f9250t;
            if (absTitleConfig instanceof C1314370kCO) {
                TextView textView = this.g;
                if (textView != null) {
                    textView.setText(StringsKt__StringsKt.trim(text));
                }
            } else if (absTitleConfig instanceof C1314350kCM) {
                TextView textView2 = this.h;
                if (textView2 != null) {
                    textView2.setText(StringsKt__StringsKt.trim(text));
                }
            } else {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("错误的时机设置标题内容 ");
                sb.append(this.f9250t);
                ALog.e("TAGEditSelectVideo", StringBuilderCache.release(sb));
            }
            PreviewVideoConfig previewVideoConfig = this.c;
            RemindType remindType = previewVideoConfig.b;
            VideoType videoType = previewVideoConfig.c;
            String enterFrom = previewVideoConfig.e;
            AbsTitleConfig absTitleConfig2 = this.f9250t;
            String str2 = "";
            if (absTitleConfig2 == null || (strLIZJ = absTitleConfig2.LIZJ()) == null) {
                strLIZJ = "";
            }
            PreviewVideoConfig previewVideoConfig2 = this.c;
            String str3 = previewVideoConfig2.f;
            String str4 = previewVideoConfig2.g;
            Intrinsics.checkNotNullParameter(remindType, "remindType");
            Intrinsics.checkNotNullParameter(videoType, "videoType");
            Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
            int i = C1299490joO.LIZ[remindType.ordinal()];
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        throw new NoWhenBranchMatchedException();
                    }
                    return;
                }
                str = "rest_alert_video_setting_save";
            } else {
                str = "sleep_alert_video_setting_save";
            }
            Pair[] pairArr = new Pair[5];
            pairArr[0] = TuplesKt.to("enter_from", enterFrom);
            pairArr[1] = TuplesKt.to("video_type", C1302080jsZ.LIZ(videoType));
            pairArr[2] = TuplesKt.to("title_type", strLIZJ);
            if (str3 == null) {
                str3 = "";
            }
            pairArr[3] = TuplesKt.to("pre_page", str3);
            if (str4 != null) {
                str2 = str4;
            }
            pairArr[4] = TuplesKt.to("video_tag", str2);
            TrackerAttributionWrapper.mobClickHelperOnEventV3(str, (Map<String, String>) MapsKt__MapsKt.mapOf(pairArr), "com.ss.android.ugc.aweme.compliance.protection.antiaddiction.ui.previewvideo.util.MobUtils", "com.ss.android.ugc.aweme.compliance.protection.antiaddiction.ui.previewvideo.util.MobUtils", "mobEditSaveClick", "(Lcom/ss/android/ugc/aweme/compliance/protection/antiaddiction/ui/previewvideo/model/RemindType;Lcom/ss/android/ugc/aweme/compliance/protection/antiaddiction/ui/previewvideo/model/VideoType;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "0");
        }
    }

    @Override // X.InterfaceC1314340kCL
    public final void LIZ(int i) {
        int i2;
        ViewGroup.LayoutParams layoutParams;
        Animator animator = this.q;
        if (animator != null) {
            animator.cancel();
        }
        int[] iArr = new int[2];
        View view = this.n;
        if (view != null && (layoutParams = view.getLayoutParams()) != null) {
            i2 = layoutParams.height;
        } else {
            i2 = 0;
        }
        iArr[0] = i2;
        iArr[1] = i;
        ValueAnimator valueAnimatorOfInt = ObjectAnimator.ofInt(iArr);
        valueAnimatorOfInt.setDuration(200L);
        valueAnimatorOfInt.setInterpolator(new DecelerateInterpolator());
        valueAnimatorOfInt.addUpdateListener(new AUListenerS192S0100000_4(this, 74));
        Intrinsics.checkNotNull(valueAnimatorOfInt);
        TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfInt, new Animator.AnimatorListener() { // from class: X.08Fx
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animator2) {
                Intrinsics.checkNotNullParameter(animator2, "animator");
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator2) {
                Intrinsics.checkNotNullParameter(animator2, "animator");
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationRepeat(Animator animator2) {
                Intrinsics.checkNotNullParameter(animator2, "animator");
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animator2) {
                Intrinsics.checkNotNullParameter(animator2, "animator");
                LinearLayout linearLayout = this.a.j;
                if (linearLayout != null) {
                    linearLayout.setVisibility(0);
                }
                View view2 = this.a.i;
                if (view2 != null) {
                    view2.setVisibility(0);
                }
            }
        });
        valueAnimatorOfInt.start();
        this.q = valueAnimatorOfInt;
    }

    public final void LJIIJJI(CharSequence charSequence) {
        int length;
        Editable text;
        DmtEditText dmtEditText = this.k;
        if (dmtEditText != null) {
            dmtEditText.setText(charSequence);
        }
        DmtEditText dmtEditText2 = this.k;
        if (dmtEditText2 != null && (text = dmtEditText2.getText()) != null) {
            length = text.length();
        } else {
            length = 0;
        }
        try {
            DmtEditText dmtEditText3 = this.k;
            if (dmtEditText3 != null) {
                dmtEditText3.setSelection(length);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com6.pro1.ant.ui.pre33.mod.edi30", "set3edthe2opkey", "java/lang/Exception", ProfileManager.VERSION);
            CrashlyticsWrapper.catchException(e);
        }
        DmtTextView dmtTextView = this.l;
        if (dmtTextView != null) {
            AbsTitleConfig absTitleConfig = this.f9250t;
            CharSequence charSequenceLIZIZ = null;
            if (absTitleConfig != null) {
                DmtEditText dmtEditText4 = this.k;
                if (dmtEditText4 != null) {
                    charSequenceLIZIZ = dmtEditText4.getText();
                }
                charSequenceLIZIZ = absTitleConfig.LIZIZ(charSequenceLIZIZ);
            }
            dmtTextView.setText(charSequenceLIZIZ);
        }
        C1314290kCG c1314290kCG = this.p;
        DmtEditText dmtEditText5 = this.k;
        c1314290kCG.getClass();
        if (dmtEditText5 != null) {
            dmtEditText5.setFocusable(true);
            dmtEditText5.setFocusableInTouchMode(true);
            if (!dmtEditText5.requestFocus()) {
                ALog.e("TAGKeyboardHelper", "TAGKeyboardHelper 获取焦点失败");
            }
            KeyboardUtils.openKeyboardImplicit(dmtEditText5);
        }
    }

    @Override // X.AbstractC1314280kCF
    public final void LJFF(View view) {
        Context context;
        Intrinsics.checkNotNullParameter(view, "view");
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, LJIIIIZZ());
        if (textView != null) {
            textView.setText(this.e.LIZ());
        } else {
            textView = null;
        }
        this.g = textView;
        TextView textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, LJIILIIL());
        if (textView2 != null) {
            textView2.setText(this.e.LIZJ());
        } else {
            textView2 = null;
        }
        this.h = textView2;
        ImageView imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, LJII());
        if (imageView != null) {
            imageView.setVisibility(0);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView, new ViewOnClickListenerC1228504ka(500L, new ACListenerS65S0100000_28(this, 18)));
        }
        ImageView imageView2 = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, LJIIL());
        if (imageView2 != null) {
            imageView2.setVisibility(0);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView2, new ViewOnClickListenerC1228504ka(500L, new ACListenerS65S0100000_28(this, 19)));
        }
        TextView textView3 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, LJI());
        if (textView3 != null) {
            textView3.setText(this.e.LJ());
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView3, new ViewOnClickListenerC1228504ka(1000L, new ACListenerS65S0100000_28(this, 20)));
        }
        ViewGroup viewGroup = this.o;
        if (viewGroup != null && (context = this.f.getContext()) != null) {
            final C1314290kCG c1314290kCG = this.p;
            c1314290kCG.getClass();
            c1314290kCG.LIZ = context;
            c1314290kCG.LIZJ = viewGroup;
            Context context2 = c1314290kCG.LIZ;
            if (context2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("context");
                context2 = null;
            }
            ViewTreeObserverOnGlobalLayoutListenerC1314410kCS viewTreeObserverOnGlobalLayoutListenerC1314410kCS = new ViewTreeObserverOnGlobalLayoutListenerC1314410kCS(context2, viewGroup);
            viewTreeObserverOnGlobalLayoutListenerC1314410kCS.g = new InterfaceC1314430kCU() { // from class: X.0kCK
                @Override // X.InterfaceC1314430kCU
                public final void onClosed() {
                    InterfaceC1314340kCL interfaceC1314340kCL = c1314290kCG.LIZLLL;
                    if (interfaceC1314340kCL != null) {
                        interfaceC1314340kCL.onKeyboardClosed();
                    }
                }

                @Override // X.InterfaceC1314430kCU
                public final void onOpened(int i) {
                    C1314290kCG.LJ = i;
                    InterfaceC1314340kCL interfaceC1314340kCL = c1314290kCG.LIZLLL;
                    if (interfaceC1314340kCL != null) {
                        interfaceC1314340kCL.LIZ(i);
                    }
                }
            };
            c1314290kCG.LIZIZ = viewTreeObserverOnGlobalLayoutListenerC1314410kCS;
            c1314290kCG.LIZLLL = this;
        }
        this.r = (C1314310kCI) ViewModelProviders.of(this.f).get(C1314310kCI.class);
        VideoSelectVM videoSelectVM = (VideoSelectVM) ViewModelProviders.of(this.f).get(VideoSelectVM.class);
        videoSelectVM.b.observe(this.f, new C1422905aq(new ALambdaS912S0100000_28(this, 78)));
        this.s = videoSelectVM;
        BuildersKt__Builders_commonKt.launch$default(this, null, null, new EditSelectVideoModule$initObservers$2(this, null), 3, null);
    }

    @Override // X.AbstractC1314280kCF
    public final void LIZIZ(Context context, LayoutInflater inflater, ViewGroup parent) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Intrinsics.checkNotNullParameter(parent, "parent");
        this.o = parent;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d0a3f, parent, true);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate != null) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.uiq);
            DuxButton duxButton = null;
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ViewOnClickListenerC1228504ka(500L, new ACListenerS40S0100000_2(this, 1735)));
            } else {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
            }
            this.i = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
            LinearLayout linearLayout = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.uir);
            if (linearLayout != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(linearLayout, new View.OnClickListener() { // from class: X.04gU
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        ViewEventTracker.onViewClick(view);
                        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                            LIZ(this, view);
                        } else {
                            OperateMonitor.onClick(view, ViewOnClickListenerC1203104gU.class.getName());
                            LIZ(this, view);
                        }
                    }

                    public static void LIZ(ViewOnClickListenerC1203104gU viewOnClickListenerC1203104gU, View view) {
                        String simpleName;
                        viewOnClickListenerC1203104gU.getClass();
                        try {
                            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                String strLIZ = v2.LIZ();
                                StringBuilder sb = new StringBuilder();
                                sb.append(System.currentTimeMillis());
                                sb.append(",2,");
                                sb.append(viewOnClickListenerC1203104gU.toString());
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
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com6.pro1.ant.ui.pre33.mod.EditSelectVideoModule$initInputWidgets$2$1", "com_ss_android_ugc_aweme_compliance_protection_antiaddiction_ui_previewvideo_module_EditSelectVideoModule$initInputWidgets$2$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                        }
                    }
                });
            } else {
                linearLayout = null;
            }
            this.j = linearLayout;
            DmtEditText dmtEditText = (DmtEditText) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.uh3);
            if (dmtEditText != null) {
                dmtEditText.addTextChangedListener((AbstractC1314360kCN) this.y.getValue());
                dmtEditText.setOnEditorActionListener((TextView.OnEditorActionListener) this.z.getValue());
            } else {
                dmtEditText = null;
            }
            this.k = dmtEditText;
            this.l = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.uh4);
            DuxButton duxButton2 = (DuxButton) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.uit);
            if (duxButton2 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxButton2, new ViewOnClickListenerC1228504ka(300L, new ACListenerS40S0100000_2(this, 1736)));
                duxButton = duxButton2;
            }
            this.f9249m = duxButton;
            this.n = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.uis);
        }
        PreviewVideoConfig previewVideoConfig = this.c;
        C1302080jsZ.LIZLLL(previewVideoConfig.b, previewVideoConfig.c, previewVideoConfig.e, previewVideoConfig.f, previewVideoConfig.g);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v5, types: [X.0kCO] */
    /* JADX WARN: Type inference failed for: r0v6, types: [X.0kCM] */
    public EditSelectVideoModule(int i, PreviewVideoConfig videoConfig, String str, AbstractC1314320kCJ widgetsConfig, Fragment fragment) {
        super(i);
        Intrinsics.checkNotNullParameter(videoConfig, "videoConfig");
        Intrinsics.checkNotNullParameter(widgetsConfig, "widgetsConfig");
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.b = CoroutineScopeKt.MainScope();
        this.c = videoConfig;
        this.d = str;
        this.e = widgetsConfig;
        this.f = fragment;
        this.p = new C1314290kCG();
        this.u = new AbsTitleConfig() { // from class: X.0kCO
            public final int LIZIZ = 10;
            public final String LIZJ = "main_title";

            @Override // com.ss.android.ugc.aweme.compliance.protection.antiaddiction.ui.previewvideo.model.AbsTitleConfig
            public final int LIZ() {
                return this.LIZIZ;
            }

            @Override // com.ss.android.ugc.aweme.compliance.protection.antiaddiction.ui.previewvideo.model.AbsTitleConfig
            public final String LIZJ() {
                return this.LIZJ;
            }
        };
        this.v = new AbsTitleConfig() { // from class: X.0kCM
            public final int LIZIZ = 12;
            public final String LIZJ = "sub_title";

            @Override // com.ss.android.ugc.aweme.compliance.protection.antiaddiction.ui.previewvideo.model.AbsTitleConfig
            public final int LIZ() {
                return this.LIZIZ;
            }

            @Override // com.ss.android.ugc.aweme.compliance.protection.antiaddiction.ui.previewvideo.model.AbsTitleConfig
            public final String LIZJ() {
                return this.LIZJ;
            }
        };
        this.w = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#80000000");
        this.y = LazyKt__LazyJVMKt.lazy(new ALambdaS859S0100000_28(this, 150));
        this.z = LazyKt__LazyJVMKt.lazy(new ALambdaS833S0100000_2(this, 202));
    }
}
