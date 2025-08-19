package com.ss.android.ugc.aweme.im.sdk.share.panel;

import X.C1074880dy7;
import X.C1739350vFq;
import X.C1750190vXK;
import X.C1849180y6z;
import X.C1849200y71;
import X.C1849320y7D;
import X.C1866710yZG;
import X.InterfaceC1066480dkZ;
import X.InterfaceC1739370vFs;
import X.InterfaceC1866720yZH;
import X.InterfaceC2269361DlL;
import X.ViewTreeObserverOnGlobalLayoutListenerC2283031EHq;
import Y.AUListenerS192S0100000_4;
import android.animation.ValueAnimator;
import android.content.Context;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.view.ViewStub;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.core.widget.NestedScrollView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.im.sugar.input.IMViewExtKt;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.im.infra.utils.DuxUnitExtensionKt;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.base.utils.KeyboardUtils;
import com.ss.android.ugc.aweme.emoji.emojichoose.BgColorParams;
import com.ss.android.ugc.aweme.emoji.emojichoose.EmojiChooseParams;
import com.ss.android.ugc.aweme.emoji.emojichoose.EmojiChooseParamsBuild;
import com.ss.android.ugc.aweme.emoji.emojichoose.EmojiExtParams;
import com.ss.android.ugc.aweme.emoji.interfaces.IEmojiChoosePanel;
import com.ss.android.ugc.aweme.emoji.model.Emoji;
import com.ss.android.ugc.aweme.emoji.service.EmojiServiceProxy;
import com.ss.android.ugc.aweme.emoji.utils.EmojiViewHelper;
import com.ss.android.ugc.aweme.im.abtest.IMSharePanelPostScriptUISetting;
import com.ss.android.ugc.aweme.im.sdk.share.panel.ShareEmojiPanelComponent;
import com.ss.android.ugc.aweme.im.sdk.utils.IMKevaConfig;
import com.ss.android.ugc.aweme.im.service.experiment.ABIMLongPressEmojiBugfix;
import com.ss.android.ugc.aweme.im.share.abtest.IMSharePanelMemoryLeakExp;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.utils.ViewExtensionFunctionsKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.AFLambdaS297S0000000_1;
import kotlin.jvm.internal.AFLambdaS305S0000000_9;
import kotlin.jvm.internal.AFLambdaS394S0000000_36;
import kotlin.jvm.internal.ALambdaS865S0100000_34;
import kotlin.jvm.internal.ALambdaS867S0100000_36;
import kotlin.jvm.internal.ALambdaS918S0100000_34;
import kotlin.jvm.internal.ALambdaS920S0100000_36;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import t.TimonTransmit;

/* loaded from: classes31.dex */
public final class ShareEmojiPanelComponent implements InterfaceC1066480dkZ {
    public final C1849180y6z LIZ;
    public LinearLayout LIZIZ;
    public FrameLayout LIZJ;
    public ImageView LIZLLL;
    public LinearLayout LJ;
    public View LJFF;
    public View LJI;
    public final EditText LJII;
    public View LJIIIIZZ;
    public View LJIIIZ;
    public View LJIIJ;
    public View LJIIJJI;
    public RemoteImageView LJIIL;
    public final Lazy LJIILIIL;
    public int LJIILJJIL;
    public IEmojiChoosePanel LJIILL;
    public C1074880dy7 LJIILLIIL;
    public boolean LJIIZILJ;
    public boolean LJIJ;
    public boolean LJIJI;
    public int LJIJJ;
    public ViewTreeObserverOnGlobalLayoutListenerC2283031EHq LJIJJLI;
    public Emoji LJIL;
    public EmojiChooseParams LJJ;
    public final Lazy LJJI;
    public boolean LJJIFFI;
    public final Lazy LJJII;
    public final Lazy LJJIII;
    public final Lazy LJJIIJ;
    public int LJJIIJZLJL;
    public final Lazy LJJIIZ;
    public final Lazy LJJIIZI;
    public boolean LJJIJ;

    @Override // X.InterfaceC1066480dkZ
    public final Emoji LIZLLL() {
        return this.LJIL;
    }

    @Override // X.InterfaceC1066480dkZ
    public final boolean LIZ() {
        if (!LJIILIIL()) {
            return false;
        }
        LIZJ(false);
        return true;
    }

    public final int LJIIIZ() {
        return ((Number) this.LJIILIIL.getValue()).intValue();
    }

    public final boolean LJIIJ() {
        return ((Boolean) this.LJJIII.getValue()).booleanValue();
    }

    public final boolean LJIIJJI() {
        return ((Boolean) this.LJJIIJ.getValue()).booleanValue();
    }

    public final boolean LJIILIIL() {
        if (!this.LJIIZILJ && !this.LJIJ) {
            return false;
        }
        return true;
    }

    public final int LJIIIIZZ() {
        if (LJIIJ() && !LJIIJJI() && this.LJIL != null) {
            return LJIIIZ();
        }
        return 0;
    }

    @Override // X.InterfaceC1066480dkZ
    public final int LJ() {
        int iDp2px;
        if (LJIIJ()) {
            if (((Number) ABIMLongPressEmojiBugfix.LIZ.getValue()).intValue() == 1) {
                int i = this.LJIJJ;
                if (i <= 0) {
                    return LJIIL() - this.LIZ.LJI;
                }
                return i;
            }
            return this.LJIJJ;
        }
        LinearLayout linearLayout = this.LJ;
        if (linearLayout != null) {
            iDp2px = linearLayout.getMeasuredHeight();
        } else {
            iDp2px = DuxUnitExtensionKt.dp2px(43);
        }
        return iDp2px + this.LJIJJ;
    }

    public final int LJIIL() {
        int keyBoardHeightInPx = this.LJJIIJZLJL;
        if (keyBoardHeightInPx <= 0) {
            if (((Number) this.LJJIIZ.getValue()).intValue() > 0) {
                keyBoardHeightInPx = ((Number) this.LJJIIZ.getValue()).intValue();
            } else {
                keyBoardHeightInPx = KeyboardUtils.getKeyBoardHeightInPx();
            }
        }
        return Math.max(keyBoardHeightInPx, ((Number) this.LJJIIZI.getValue()).intValue());
    }

    @Override // X.InterfaceC1066480dkZ
    public final void onDestroy() {
        if (((Boolean) IMSharePanelMemoryLeakExp.LIZ.getValue()).booleanValue()) {
            IEmojiChoosePanel iEmojiChoosePanel = this.LJIILL;
            if (iEmojiChoosePanel != null) {
                iEmojiChoosePanel.onDestroy();
            }
            this.LJIILL = null;
            ViewTreeObserverOnGlobalLayoutListenerC2283031EHq viewTreeObserverOnGlobalLayoutListenerC2283031EHq = this.LJIJJLI;
            if (viewTreeObserverOnGlobalLayoutListenerC2283031EHq != null) {
                viewTreeObserverOnGlobalLayoutListenerC2283031EHq.LIZIZ();
            }
            this.LJIJJLI = null;
        }
        if (LJIIJ()) {
            IMKevaConfig.Companion.getClass();
            C1750190vXK.LIZ().setKeyBoardHeight(this.LJJIIJZLJL);
        }
    }

    public final void LJFF() {
        KeyboardUtils.dismissKeyboard(this.LJII);
        this.LJIJ = false;
        this.LJIIZILJ = false;
        LJIILLIIL(false);
        FrameLayout frameLayout = this.LIZJ;
        if (frameLayout != null) {
            ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(frameLayout.getHeight(), 0);
            valueAnimatorOfInt.addUpdateListener(new AUListenerS192S0100000_4(this, 109));
            valueAnimatorOfInt.setDuration(100L);
            valueAnimatorOfInt.start();
        }
        this.LJIJI = false;
        InterfaceC1739370vFs interfaceC1739370vFs = this.LIZ.LJFF;
        if (interfaceC1739370vFs != null) {
            interfaceC1739370vFs.LIZIZ(LJIIIIZZ(), false);
        }
        this.LJIILJJIL = LJIIIIZZ();
        LinearLayout linearLayout = this.LJ;
        if (linearLayout != null) {
            linearLayout.setVisibility(8);
        }
        if (LJIIJ()) {
            LJIILJJIL(false);
        }
    }

    public final void LJIILLIIL(boolean z) {
        if (z) {
            FrameLayout frameLayout = this.LIZJ;
            if (frameLayout != null) {
                TimonTransmit.android_view_View_postDelayed(frameLayout, new Runnable() { // from class: X.07p2
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        ViewPropertyAnimator viewPropertyAnimatorAnimate;
                        ViewPropertyAnimator viewPropertyAnimatorTranslationY;
                        ViewPropertyAnimator viewPropertyAnimatorAlpha;
                        ViewPropertyAnimator duration;
                        FrameLayout frameLayout2 = this.a.LIZJ;
                        if (frameLayout2 != null) {
                            frameLayout2.setVisibility(0);
                        }
                        FrameLayout frameLayout3 = this.a.LIZJ;
                        if (frameLayout3 != null) {
                            frameLayout3.setTranslationY(frameLayout3.getHeight());
                        }
                        FrameLayout frameLayout4 = this.a.LIZJ;
                        if (frameLayout4 != null) {
                            frameLayout4.setAlpha(0.0f);
                        }
                        FrameLayout frameLayout5 = this.a.LIZJ;
                        if (frameLayout5 != null && (viewPropertyAnimatorAnimate = frameLayout5.animate()) != null && (viewPropertyAnimatorTranslationY = viewPropertyAnimatorAnimate.translationY(0.0f)) != null && (viewPropertyAnimatorAlpha = viewPropertyAnimatorTranslationY.alpha(1.0f)) != null && (duration = viewPropertyAnimatorAlpha.setDuration(300L)) != null) {
                            duration.start();
                        }
                    }
                }, 50L);
                return;
            }
            return;
        }
        FrameLayout frameLayout2 = this.LIZJ;
        if (frameLayout2 == null) {
            return;
        }
        TimonTransmit.android_view_View_postDelayed(frameLayout2, new Runnable() { // from class: X.07p3
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                ViewPropertyAnimator viewPropertyAnimatorAnimate;
                float height;
                ViewPropertyAnimator viewPropertyAnimatorAlpha;
                ViewPropertyAnimator duration;
                FrameLayout frameLayout3 = this.a.LIZJ;
                if (frameLayout3 != null) {
                    frameLayout3.setTranslationY(0.0f);
                }
                FrameLayout frameLayout4 = this.a.LIZJ;
                if (frameLayout4 != null) {
                    frameLayout4.setAlpha(1.0f);
                }
                FrameLayout frameLayout5 = this.a.LIZJ;
                if (frameLayout5 != null && (viewPropertyAnimatorAnimate = frameLayout5.animate()) != null) {
                    FrameLayout frameLayout6 = this.a.LIZJ;
                    if (frameLayout6 != null) {
                        height = frameLayout6.getHeight();
                    } else {
                        height = 0.0f;
                    }
                    ViewPropertyAnimator viewPropertyAnimatorTranslationY = viewPropertyAnimatorAnimate.translationY(height);
                    if (viewPropertyAnimatorTranslationY != null && (viewPropertyAnimatorAlpha = viewPropertyAnimatorTranslationY.alpha(0.0f)) != null && (duration = viewPropertyAnimatorAlpha.setDuration(300L)) != null) {
                        duration.start();
                    }
                }
            }
        }, 50L);
    }

    @Override // X.InterfaceC1066480dkZ
    public final void LIZIZ(int i) {
        boolean z;
        if (i > 0) {
            z = true;
        } else {
            z = false;
        }
        if (this.LJJIJ != z) {
            this.LJJIJ = z;
            if (z) {
                C1866710yZG.LJFF("im_share_panel_component_show", MapsKt__MapsKt.mutableMapOf(TuplesKt.to("button_name", "emoji")));
                return;
            }
        } else if (z) {
            return;
        }
        LIZJ(true);
    }

    @Override // X.InterfaceC1066480dkZ
    public final void LIZJ(boolean z) {
        InterfaceC1739370vFs interfaceC1739370vFs;
        if (z && this.LJIL != null) {
            View view = this.LJIIJ;
            if (view != null) {
                view.setVisibility(8);
            }
            this.LJIL = null;
            if (!LJIIJJI() && (interfaceC1739370vFs = this.LIZ.LJFF) != null) {
                interfaceC1739370vFs.LIZ(LJIIIZ(), false);
            }
        }
        if (LJIILIIL()) {
            LJFF();
        }
    }

    public final void LJIILJJIL(boolean z) {
        boolean z2;
        int i;
        ImageView imageView = this.LIZLLL;
        if (imageView != null) {
            C1849200y71 c1849200y71 = this.LIZ.LJII;
            if (c1849200y71 != null) {
                z2 = c1849200y71.LIZ;
            } else {
                z2 = true;
            }
            if (z) {
                if (z2) {
                    i = R.drawable.im_ic_panel_keyboard;
                } else {
                    i = R.drawable.im_ic_emoji_area_keyboard;
                }
            } else if (z2) {
                i = R.drawable.im_ic_panel_sticker;
            } else {
                i = R.drawable.im_ic_emoji_area_sticker;
            }
            imageView.setImageResource(i);
        }
    }

    public ShareEmojiPanelComponent(C1849180y6z params) throws Throwable {
        ImageView imageView;
        C1074880dy7 c1074880dy7;
        View view;
        View viewInflate;
        RemoteImageView remoteImageView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewInflate2;
        RemoteImageView remoteImageView2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
        View view2;
        Intrinsics.checkNotNullParameter(params, "params");
        this.LIZ = params;
        EditText editText = params.LIZIZ;
        this.LJII = editText;
        ViewStub viewStub = params.LIZJ;
        ViewStub viewStub2 = params.LIZLLL;
        this.LJIILIIL = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(613));
        this.LJJI = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(this, 938));
        this.LJJII = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(this, 937));
        C1739350vFq c1739350vFq = new C1739350vFq(this);
        this.LJJIII = LazyKt__LazyJVMKt.lazy(new ALambdaS867S0100000_36(this, 750));
        this.LJJIIJ = LazyKt__LazyJVMKt.lazy(new ALambdaS867S0100000_36(this, 751));
        this.LJJIIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS305S0000000_9.get$arr$(284));
        this.LJJIIZI = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(614));
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(params.LIZ.getContext()), R.layout.__res_0x7f0d1b54, params.LIZ, true);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        LinearLayout linearLayout = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.b7j);
        this.LIZIZ = linearLayout;
        if (linearLayout != null) {
            linearLayout.setVisibility(0);
        }
        this.LIZJ = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.hl9);
        if (LJIIJ()) {
            if (viewStub != null) {
                viewStub.setLayoutResource(R.layout.__res_0x7f0d1c48);
                viewInflate = viewStub.inflate();
            } else {
                viewInflate = null;
            }
            this.LJIIIIZZ = viewInflate;
            if (viewInflate != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewInflate, new View.OnClickListener() { // from class: X.04gs
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view3) {
                        ViewEventTracker.onViewClick(view3);
                        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                            LIZ(this, view3);
                        } else {
                            OperateMonitor.onClick(view3, ViewOnClickListenerC1205504gs.class.getName());
                            LIZ(this, view3);
                        }
                    }

                    public static void LIZ(ViewOnClickListenerC1205504gs viewOnClickListenerC1205504gs, View view3) {
                        String simpleName;
                        viewOnClickListenerC1205504gs.getClass();
                        try {
                            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                String strLIZ = v2.LIZ();
                                StringBuilder sb = new StringBuilder();
                                sb.append(System.currentTimeMillis());
                                sb.append(",2,");
                                sb.append(viewOnClickListenerC1205504gs.toString());
                                sb.append(',');
                                if (view3 == null) {
                                    simpleName = null;
                                } else {
                                    simpleName = view3.getClass().getSimpleName();
                                }
                                sb.append(simpleName);
                                sb.append(',');
                                sb.append(strLIZ);
                                C0XNL.LIZJ.LIZ(sb.toString());
                            }
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.sha.pa.ShareEmojiPanelComponent$initView$1", "com_ss_android_ugc_aweme_im_sdk_share_panel_ShareEmojiPanelComponent$initView$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                        }
                    }
                });
            }
            if (!params.LJIIJ && (view2 = this.LJIIIIZZ) != null) {
                view2.setPadding(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 16, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), 0, 0, 0);
            }
            if (LJIIJJI()) {
                if (viewStub2 != null) {
                    viewStub2.setLayoutResource(R.layout.__res_0x7f0d1c48);
                    viewInflate2 = viewStub2.inflate();
                } else {
                    viewInflate2 = null;
                }
                this.LJIIIZ = viewInflate2;
                if (viewInflate2 != null) {
                    viewInflate2.setPadding(0, 0, 0, 0);
                }
                View view3 = this.LJIIIZ;
                if (view3 != null) {
                    remoteImageView2 = (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view3, R.id.bzh);
                } else {
                    remoteImageView2 = null;
                }
                this.LJIIL = remoteImageView2;
                if (remoteImageView2 != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(remoteImageView2, new View.OnClickListener() { // from class: X.04gt
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view4) {
                            ViewEventTracker.onViewClick(view4);
                            if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                                LIZ(this, view4);
                            } else {
                                OperateMonitor.onClick(view4, ViewOnClickListenerC1205604gt.class.getName());
                                LIZ(this, view4);
                            }
                        }

                        public static void LIZ(ViewOnClickListenerC1205604gt viewOnClickListenerC1205604gt, View view4) {
                            String simpleName;
                            viewOnClickListenerC1205604gt.getClass();
                            try {
                                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                    String strLIZ = v2.LIZ();
                                    StringBuilder sb = new StringBuilder();
                                    sb.append(System.currentTimeMillis());
                                    sb.append(",2,");
                                    sb.append(viewOnClickListenerC1205604gt.toString());
                                    sb.append(',');
                                    if (view4 == null) {
                                        simpleName = null;
                                    } else {
                                        simpleName = view4.getClass().getSimpleName();
                                    }
                                    sb.append(simpleName);
                                    sb.append(',');
                                    sb.append(strLIZ);
                                    C0XNL.LIZJ.LIZ(sb.toString());
                                }
                            } catch (Exception e) {
                                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.sha.pa.ShareEmojiPanelComponent$initView$2", "com_ss_android_ugc_aweme_im_sdk_share_panel_ShareEmojiPanelComponent$initView$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                            }
                        }
                    });
                }
                View view4 = this.LJIIIZ;
                if (view4 != null) {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view4, R.id.du0);
                } else {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = null;
                }
                this.LJIIJJI = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
                View view5 = this.LJIIIZ;
                if (view5 != null) {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view5, R.id.bzd);
                } else {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = null;
                }
                this.LJIIJ = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 != null) {
                    IMViewExtKt.setTopMargin(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, 0);
                }
                View view6 = this.LJIIIZ;
                if (view6 != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view6, R.id.mn1)) != null) {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5.setVisibility(8);
                }
            } else {
                View view7 = this.LJIIIIZZ;
                if (view7 != null) {
                    remoteImageView = (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view7, R.id.bzh);
                } else {
                    remoteImageView = null;
                }
                this.LJIIL = remoteImageView;
                View view8 = this.LJIIIIZZ;
                if (view8 != null) {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view8, R.id.du0);
                } else {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
                }
                this.LJIIJJI = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
                View view9 = this.LJIIIIZZ;
                if (view9 != null) {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view9, R.id.bzd);
                } else {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = null;
                }
                this.LJIIJ = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
            }
            View view10 = this.LJIIJJI;
            if (view10 != null) {
                ViewExtensionFunctionsKt.onDebounceClick(500L, view10, new ALambdaS918S0100000_34(this, 860));
            }
        }
        if (LJIIJ()) {
            View view11 = this.LJIIIIZZ;
            if (view11 != null) {
                imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view11, R.id.mn1);
            } else {
                imageView = null;
            }
        } else {
            imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.mn1);
        }
        this.LIZLLL = imageView;
        LinearLayout linearLayout2 = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.b8v);
        this.LJ = linearLayout2;
        if (linearLayout2 != null) {
            linearLayout2.setVisibility(8);
        }
        this.LJIILLIIL = new C1074880dy7(editText, c1739350vFq);
        this.LJI = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        if (LJIIJ()) {
            ImageView imageView2 = this.LIZLLL;
            if (imageView2 != null) {
                ViewExtensionFunctionsKt.onDebounceClick(500L, imageView2, new ALambdaS920S0100000_36(this, 423));
            }
            LJIILJJIL(false);
        } else {
            ImageView imageView3 = this.LIZLLL;
            if (imageView3 != null) {
                ViewExtensionFunctionsKt.onDebounceClick(500L, imageView3, new ALambdaS920S0100000_36(this, 424));
            }
            LJIILJJIL(false);
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.otb);
        C1849200y71 c1849200y71 = params.LJII;
        if (c1849200y71 != null && !c1849200y71.LIZ && viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6.setBackgroundResource(R.color.__res_0x7f0610c7);
        }
        LinearLayout linearLayout3 = this.LJ;
        if (linearLayout3 != null) {
            ViewExtensionFunctionsKt.onDebounceClick(500L, linearLayout3, AFLambdaS394S0000000_36.get$arr$(139));
        }
        Context context = params.LJ;
        View view12 = this.LJI;
        if (view12 != null) {
            ViewTreeObserverOnGlobalLayoutListenerC2283031EHq viewTreeObserverOnGlobalLayoutListenerC2283031EHq = new ViewTreeObserverOnGlobalLayoutListenerC2283031EHq(context, view12);
            viewTreeObserverOnGlobalLayoutListenerC2283031EHq.j = new InterfaceC2269361DlL() { // from class: X.0y6y
                @Override // X.InterfaceC2269361DlL
                public final void onClosed() {
                    ShareEmojiPanelComponent shareEmojiPanelComponent = this.LIZ;
                    if (shareEmojiPanelComponent.LJJIFFI) {
                        return;
                    }
                    if (!shareEmojiPanelComponent.LJIIJ()) {
                        this.LIZ.LJIILJJIL(true);
                    }
                    ShareEmojiPanelComponent shareEmojiPanelComponent2 = this.LIZ;
                    shareEmojiPanelComponent2.LJIJ = false;
                    shareEmojiPanelComponent2.LJIJJ = 0;
                    if (!shareEmojiPanelComponent2.LJIILIIL()) {
                        this.LIZ.LJFF();
                    }
                }

                @Override // X.InterfaceC2269361DlL
                public final void onOpened(int i) {
                    ViewGroup.LayoutParams layoutParams;
                    LinearLayout linearLayout4;
                    ShareEmojiPanelComponent shareEmojiPanelComponent = this.LIZ;
                    if (shareEmojiPanelComponent.LJJIFFI) {
                        return;
                    }
                    shareEmojiPanelComponent.LJJIIJZLJL = i;
                    if (i > 0) {
                        int i2 = i - shareEmojiPanelComponent.LIZ.LJI;
                        shareEmojiPanelComponent.LJIJJ = i2;
                        shareEmojiPanelComponent.LJIJ = true;
                        int iDp2px = 0;
                        shareEmojiPanelComponent.LJIIZILJ = false;
                        if (!shareEmojiPanelComponent.LJIIJ() && (linearLayout4 = shareEmojiPanelComponent.LJ) != null) {
                            linearLayout4.setVisibility(0);
                        }
                        shareEmojiPanelComponent.LJIILJJIL(false);
                        if (!shareEmojiPanelComponent.LJIJI) {
                            shareEmojiPanelComponent.LJIJI = true;
                            LinearLayout linearLayout5 = shareEmojiPanelComponent.LIZIZ;
                            if (linearLayout5 != null) {
                                linearLayout5.setVisibility(0);
                            }
                            if (!shareEmojiPanelComponent.LJIIJ()) {
                                iDp2px = DuxUnitExtensionKt.dp2px(43);
                            }
                            int i3 = iDp2px + i2;
                            InterfaceC1739370vFs interfaceC1739370vFs = shareEmojiPanelComponent.LIZ.LJFF;
                            if (interfaceC1739370vFs != null) {
                                interfaceC1739370vFs.LIZIZ(shareEmojiPanelComponent.LJIIIIZZ() + i3, true);
                            }
                            shareEmojiPanelComponent.LJIILJJIL = i3 + shareEmojiPanelComponent.LJIIIIZZ();
                            FrameLayout frameLayout = shareEmojiPanelComponent.LIZJ;
                            LinearLayout.LayoutParams layoutParams2 = null;
                            if (frameLayout != null) {
                                layoutParams = frameLayout.getLayoutParams();
                            } else {
                                layoutParams = null;
                            }
                            if ((layoutParams instanceof LinearLayout.LayoutParams) && (layoutParams2 = (LinearLayout.LayoutParams) layoutParams) != null) {
                                layoutParams2.height = i2;
                            }
                            FrameLayout frameLayout2 = shareEmojiPanelComponent.LIZJ;
                            if (frameLayout2 != null) {
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout2, layoutParams2);
                            }
                        }
                    }
                }
            };
            this.LJIJJLI = viewTreeObserverOnGlobalLayoutListenerC2283031EHq;
            viewTreeObserverOnGlobalLayoutListenerC2283031EHq.LIZJ();
        }
        FrameLayout frameLayout = this.LIZJ;
        if (frameLayout != null && (c1074880dy7 = this.LJIILLIIL) != null) {
            EmojiChooseParamsBuild emojiChooseParamsBuild = new EmojiChooseParamsBuild(4);
            emojiChooseParamsBuild.buildSmallEmojis();
            emojiChooseParamsBuild.setLightDarkMode(true);
            emojiChooseParamsBuild.setLandscape(false);
            EmojiChooseParams emojiChooseParams = emojiChooseParamsBuild.LIZ;
            emojiChooseParams.enableSmallEmojiSendBtn = false;
            emojiChooseParams.isEnableEmojiTabLayout = false;
            if (LJIIJ()) {
                EmojiChooseParams emojiChooseParams2 = emojiChooseParamsBuild.LIZ;
                emojiChooseParams2.isEnableEmojiTabLayout = true;
                emojiChooseParams2.enableShowSearchTab = true;
                emojiChooseParams2.isBuildSelfEmojis = true;
                emojiChooseParams2.enableShopEmoji = true;
                emojiChooseParams2.isNotShowShopIcon = true;
            }
            C1849200y71 c1849200y712 = params.LJII;
            if (c1849200y712 != null) {
                BgColorParams bgColorParams = new BgColorParams(c1849200y712.LIZIZ, c1849200y712.LIZJ, LJIIJ(), c1849200y712.LIZLLL, c1849200y712.LJ);
                emojiChooseParamsBuild.LIZ.canModifyDarkColor = true;
                emojiChooseParamsBuild.setLightDarkMode(c1849200y712.LIZ);
                emojiChooseParamsBuild.LIZ.customBgColor = bgColorParams;
            }
            EmojiChooseParams emojiChooseParamsBuild2 = emojiChooseParamsBuild.build();
            emojiChooseParamsBuild2.showLastEmoji = true;
            IEmojiChoosePanel emojiChoosePanel = EmojiServiceProxy.get().getEmojiChoosePanel(8, c1074880dy7, frameLayout, emojiChooseParamsBuild2);
            this.LJIILL = emojiChoosePanel;
            if (emojiChoosePanel != null) {
                view = emojiChoosePanel.getView();
            } else {
                view = null;
            }
            this.LJFF = view;
            if (view != null) {
                view.setVisibility(8);
            }
            FrameLayout frameLayout2 = this.LIZJ;
            if (frameLayout2 != null) {
                IEmojiChoosePanel iEmojiChoosePanel = this.LJIILL;
                frameLayout2.addView(iEmojiChoosePanel != null ? iEmojiChoosePanel.getView() : null);
            }
            this.LJJ = emojiChooseParamsBuild2;
        }
        editText.addTextChangedListener(new TextWatcher() { // from class: X.0y70
            @Override // android.text.TextWatcher
            public final void afterTextChanged(Editable editable) {
            }

            @Override // android.text.TextWatcher
            public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            }

            @Override // android.text.TextWatcher
            public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
                EmojiViewHelper.LJII(this.a.LJII, "ShareEmojiPanelComponent.onTextChanged", "share_panel_edit");
                IEmojiChoosePanel iEmojiChoosePanel2 = this.a.LJIILL;
                if (iEmojiChoosePanel2 != null) {
                    iEmojiChoosePanel2.onInputTextChanged(!TextUtils.isEmpty(String.valueOf(charSequence)));
                }
            }
        });
    }

    public final void LJI(View rootView, boolean z) {
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        LJII(rootView, z);
    }

    public static void LJII(View view, boolean z) {
        if (view.getId() == R.id.hl9) {
            return;
        }
        if (IMSharePanelPostScriptUISetting.LIZ()) {
            if ((view instanceof RecyclerView) || (view instanceof NestedScrollView)) {
                view.setNestedScrollingEnabled(z);
            }
            if (view instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) view;
                int childCount = viewGroup.getChildCount();
                for (int i = 0; i < childCount; i++) {
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(viewGroup, i);
                    Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt, "getChildAt(...)");
                    LJII(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt, z);
                }
                return;
            }
            return;
        }
        if (view instanceof RecyclerView) {
            ((RecyclerView) view).setNestedScrollingEnabled(false);
            return;
        }
        if (!(view instanceof ViewGroup)) {
            return;
        }
        ViewGroup viewGroup2 = (ViewGroup) view;
        int childCount2 = viewGroup2.getChildCount();
        for (int i2 = 0; i2 < childCount2; i2++) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(viewGroup2, i2);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt2, "getChildAt(...)");
            LJII(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt2, false);
        }
    }

    public final void LJIILL(EditText editText, View view, boolean z) {
        if (editText == null || view == null) {
            return;
        }
        if (LJIIJ()) {
            LJIILJJIL(z);
        }
        editText.requestFocus();
        IEmojiChoosePanel iEmojiChoosePanel = this.LJIILL;
        if (iEmojiChoosePanel != null) {
            iEmojiChoosePanel.LIZIZ(this.LJIJJ);
        }
        IEmojiChoosePanel iEmojiChoosePanel2 = this.LJIILL;
        if (iEmojiChoosePanel2 != null) {
            iEmojiChoosePanel2.panelChangeStart(z, (EmojiExtParams) this.LJJI.getValue());
        }
        boolean z2 = !z;
        this.LJIJ = z2;
        this.LJIIZILJ = !z2;
        View view2 = this.LJFF;
        if (view2 != null) {
            view2.setVisibility(0);
        }
        if (z) {
            KeyboardUtils.dismissKeyboard(editText);
        } else {
            KeyboardUtils.openKeyboardImplicit(editText);
        }
        LJIILLIIL(z);
        if (z) {
            PlatformAbility platformAbility = PlatformAbility.LIZIZ;
            InterfaceC1866720yZH mobEvent = platformAbility.getMobEvent();
            C1849320y7D c1849320y7DLJI = platformAbility.getMobEvent().LJI();
            c1849320y7DLJI.LJJIFFI("show_method", "share_to_chat");
            mobEvent.onEventV3("show_emoji_panel", c1849320y7DLJI.builder());
        }
    }
}
