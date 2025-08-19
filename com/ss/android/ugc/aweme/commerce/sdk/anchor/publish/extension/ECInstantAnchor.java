package com.ss.android.ugc.aweme.commerce.sdk.anchor.publish.extension;

import X.C08X5;
import X.C1027220cjF;
import X.C1027860ckH;
import X.C1029030cmA;
import android.app.Activity;
import android.content.res.Resources;
import android.net.Uri;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.transition.AutoTransition;
import androidx.transition.Transition;
import androidx.transition.TransitionManager;
import com.GlobalProxyLancet;
import com.bytedance.android.bcm.api.model.BcmParams;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRouter;
import com.bytedance.services.apm.api.EnsureManager;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.google.gson.Gson;
import com.google.gson.JsonSyntaxException;
import com.google.gson.reflect.TypeToken;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.ui.anchor.BaseFeedsAnchor;
import com.ss.android.ugc.aweme.commerce.sdk.anchor.instant.InstantAnchorInfoCache;
import com.ss.android.ugc.aweme.commerce.service.ICommerceService;
import com.ss.android.ugc.aweme.commercialize.anchor.AnchorBusinessType;
import com.ss.android.ugc.aweme.feed.OnShowHeightChangeListener;
import com.ss.android.ugc.aweme.feed.model.AnchorInfo;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.feed.quick.uimodule.QUIModuleBusinessScene;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.mipush.sdk.Constants;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS80S0100100_24;
import kotlin.jvm.internal.ALambdaS855S0100000_24;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import org.json.JSONException;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes18.dex */
public final class ECInstantAnchor extends BaseFeedsAnchor {
    public C1029030cmA A;
    public AnchorInfo B;
    public final DmtTextView C;
    public final DmtTextView D;
    public final ImageView E;
    public boolean F;
    public final Activity x;
    public final String y;
    public final OnShowHeightChangeListener z;

    @Override // com.ss.android.ugc.aweme.base.ui.anchor.BaseFeedsAnchor, X.InterfaceC21598119Xs
    public final void LJ() {
        String aid;
        super.LJ();
        Aweme aweme = this.l;
        if (aweme != null && (aid = aweme.getAid()) != null) {
            InstantAnchorInfoCache.LIZ.remove(aid);
        }
        LJJIII();
    }

    public final Map<String, Object> LJJIFFI() {
        BtmSDK btmSDK = BtmSDK.INSTANCE;
        PageFinder pageFinderVia = PageFinder.via((View) this.a);
        Intrinsics.checkNotNullExpressionValue(pageFinderVia, "via(...)");
        return btmSDK.createReportParams("c70244.d157198", pageFinderVia);
    }

    public final void LJJII() {
        List<String> listLJIIIZ;
        String str;
        List<String> listLJIIIZ2;
        DmtTextView dmtTextView = this.C;
        String str2 = null;
        if (dmtTextView != null) {
            C1029030cmA c1029030cmA = this.A;
            if (c1029030cmA != null && (listLJIIIZ2 = c1029030cmA.LJIIIZ()) != null) {
                str = (String) CollectionsKt___CollectionsKt.firstOrNull((List) listLJIIIZ2);
            } else {
                str = null;
            }
            dmtTextView.setText(str);
        }
        DmtTextView dmtTextView2 = this.D;
        if (dmtTextView2 != null) {
            C1029030cmA c1029030cmA2 = this.A;
            if (c1029030cmA2 != null && (listLJIIIZ = c1029030cmA2.LJIIIZ()) != null) {
                str2 = (String) CollectionsKt___CollectionsKt.getOrNull(listLJIIIZ, 1);
            }
            dmtTextView2.setText(str2);
        }
    }

    @Override // com.ss.android.ugc.aweme.base.ui.anchor.BaseFeedsAnchor, X.InterfaceC21598119Xs
    public final void LIZLLL() throws JSONException {
        Integer numLIZ;
        String aid;
        Video video;
        int iIntValue;
        Integer numLIZJ;
        super.LIZLLL();
        Aweme aweme = this.l;
        if (aweme != null && (video = aweme.getVideo()) != null) {
            int duration = video.getDuration();
            C1029030cmA c1029030cmA = this.A;
            if (c1029030cmA != null && (numLIZJ = c1029030cmA.LIZJ()) != null) {
                iIntValue = numLIZJ.intValue();
            } else {
                iIntValue = 0;
            }
            int iMin = Math.min(iIntValue * 1000, duration);
            if (iMin > 0) {
                registerTask(duration, new Runnable() { // from class: X.0cl1
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        this.a.LJJI();
                    }
                }, Integer.valueOf(iMin), Boolean.FALSE);
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("registerPendingAnimation, firstDelayTime: ");
            sb.append(iMin);
            ALog.i("EC_INSTANT_ANCHOR", StringBuilderCache.release(sb));
        }
        C1029030cmA c1029030cmA2 = this.A;
        if (c1029030cmA2 != null && (numLIZ = c1029030cmA2.LIZ()) != null && numLIZ.intValue() == 1) {
            Aweme aweme2 = this.l;
            if (aweme2 != null) {
                aid = aweme2.getAid();
            } else {
                aid = null;
            }
            if (InstantAnchorInfoCache.LIZJ(aid) == null) {
                InstantAnchorInfoCache.LJ(this.l, this.a, new ALambdaS855S0100000_24(this, 415), new ALambdaS855S0100000_24(this, 416));
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.base.ui.anchor.BaseFeedsAnchor
    public final void LJJ() {
        String aid;
        String authorUid;
        Integer numValueOf;
        String strLJ;
        String strLJIIIIZZ;
        String requestId;
        String strLJFF;
        Long lLJI;
        String aid2;
        String authorUid2;
        Integer numValueOf2;
        String strLJ2;
        String strLJIIIIZZ2;
        String requestId2;
        String strLJFF2;
        ALog.d("EC_INSTANT_ANCHOR", "ec instant anchor show");
        ICommerceService iCommerceServiceLIZIZ = C1027220cjF.LIZIZ();
        C1027860ckH c1027860ckH = new C1027860ckH();
        c1027860ckH.LJ = this.y;
        Aweme aweme = this.l;
        Long lLJI2 = null;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        c1027860ckH.LJFF = aid;
        Aweme aweme2 = this.l;
        if (aweme2 != null) {
            authorUid = aweme2.getAuthorUid();
        } else {
            authorUid = null;
        }
        c1027860ckH.LJI = authorUid;
        Aweme aweme3 = this.l;
        if (aweme3 != null) {
            numValueOf = Integer.valueOf(aweme3.getFollowStatus());
        } else {
            numValueOf = null;
        }
        c1027860ckH.LJIILLIIL = numValueOf;
        c1027860ckH.LJLILLLLZI = LJJIFFI();
        C1029030cmA c1029030cmA = this.A;
        if (c1029030cmA != null) {
            strLJ = c1029030cmA.LJ();
        } else {
            strLJ = null;
        }
        c1027860ckH.LJJII = strLJ;
        C1029030cmA c1029030cmA2 = this.A;
        if (c1029030cmA2 != null) {
            strLJIIIIZZ = c1029030cmA2.LJIIIIZZ();
        } else {
            strLJIIIIZZ = null;
        }
        c1027860ckH.LJLIL = strLJIIIIZZ;
        AnchorBusinessType anchorBusinessType = AnchorBusinessType.EC_INSTANT_ANCHOR;
        c1027860ckH.LJJJJIZL = Integer.valueOf(anchorBusinessType.getTYPE());
        Aweme aweme4 = this.l;
        if (aweme4 != null) {
            requestId = aweme4.getRequestId();
        } else {
            requestId = null;
        }
        c1027860ckH.LJJLIIIJ = requestId;
        c1027860ckH.LJJIIJ = "video_cart_tag";
        C1029030cmA c1029030cmA3 = this.A;
        if (c1029030cmA3 != null) {
            strLJFF = c1029030cmA3.LJFF();
        } else {
            strLJFF = null;
        }
        c1027860ckH.LJIIJJI = strLJFF;
        C1029030cmA c1029030cmA4 = this.A;
        if (c1029030cmA4 != null) {
            lLJI = c1029030cmA4.LJI();
        } else {
            lLJI = null;
        }
        c1027860ckH.LJIIL = lLJI;
        iCommerceServiceLIZIZ.logCommerceEvents("product_entrance_show", c1027860ckH);
        ICommerceService iCommerceServiceLIZIZ2 = C1027220cjF.LIZIZ();
        C1027860ckH c1027860ckH2 = new C1027860ckH();
        c1027860ckH2.LJ = this.y;
        Aweme aweme5 = this.l;
        if (aweme5 != null) {
            aid2 = aweme5.getAid();
        } else {
            aid2 = null;
        }
        c1027860ckH2.LJFF = aid2;
        Aweme aweme6 = this.l;
        if (aweme6 != null) {
            authorUid2 = aweme6.getAuthorUid();
        } else {
            authorUid2 = null;
        }
        c1027860ckH2.LJI = authorUid2;
        Aweme aweme7 = this.l;
        if (aweme7 != null) {
            numValueOf2 = Integer.valueOf(aweme7.getFollowStatus());
        } else {
            numValueOf2 = null;
        }
        c1027860ckH2.LJIILLIIL = numValueOf2;
        c1027860ckH2.LJLILLLLZI = LJJIFFI();
        C1029030cmA c1029030cmA5 = this.A;
        if (c1029030cmA5 != null) {
            strLJ2 = c1029030cmA5.LJ();
        } else {
            strLJ2 = null;
        }
        c1027860ckH2.LJJII = strLJ2;
        C1029030cmA c1029030cmA6 = this.A;
        if (c1029030cmA6 != null) {
            strLJIIIIZZ2 = c1029030cmA6.LJIIIIZZ();
        } else {
            strLJIIIIZZ2 = null;
        }
        c1027860ckH2.LJLIL = strLJIIIIZZ2;
        c1027860ckH2.LJJJJIZL = Integer.valueOf(anchorBusinessType.getTYPE());
        Aweme aweme8 = this.l;
        if (aweme8 != null) {
            requestId2 = aweme8.getRequestId();
        } else {
            requestId2 = null;
        }
        c1027860ckH2.LJJLIIIJ = requestId2;
        c1027860ckH2.LJJIIJ = "video_cart_tag";
        C1029030cmA c1029030cmA7 = this.A;
        if (c1029030cmA7 != null) {
            strLJFF2 = c1029030cmA7.LJFF();
        } else {
            strLJFF2 = null;
        }
        c1027860ckH2.LJIIJJI = strLJFF2;
        C1029030cmA c1029030cmA8 = this.A;
        if (c1029030cmA8 != null) {
            lLJI2 = c1029030cmA8.LJI();
        }
        c1027860ckH2.LJIIL = lLJI2;
        iCommerceServiceLIZIZ2.logCommerceEvents("rd_check_product_entrance_show", c1027860ckH2);
    }

    public final void LJJI() {
        boolean z;
        String aid;
        String authorUid;
        Integer numValueOf;
        String strLJ;
        String strLJIIIIZZ;
        String strLJFF;
        Long lLJI;
        String strJoinToString$default;
        String requestId;
        List<String> listLJIIIZ;
        CharSequence text;
        CharSequence text2;
        ALog.i("EC_INSTANT_ANCHOR", "doFirstDelayAnimation");
        if (this.v == QUIModuleBusinessScene.COMMENT) {
            return;
        }
        final ViewGroup viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a, R.id.t5__res_0x7f0a8427);
        DmtTextView dmtTextView = this.C;
        if (dmtTextView != null && (text2 = dmtTextView.getText()) != null && text2.length() > 0) {
            z = true;
        } else {
            z = false;
        }
        CharSequence text3 = null;
        String logExtra = null;
        if (z && viewGroup != null) {
            ALog.i("EC_INSTANT_ANCHOR", "doFirstDelayAnimation, tags visible");
            QUIModuleBusinessScene qUIModuleBusinessScene = this.v;
            if (qUIModuleBusinessScene != QUIModuleBusinessScene.FEED_LAYER_MASK && qUIModuleBusinessScene != QUIModuleBusinessScene.FEED_PLAYER_CTRL) {
                AutoTransition autoTransition = new AutoTransition();
                autoTransition.excludeTarget((View) this.j, true);
                autoTransition.addListener(new Transition.TransitionListener() { // from class: X.0clw
                    @Override // androidx.transition.Transition.TransitionListener
                    public final void onTransitionEnd(Transition transition) {
                        Intrinsics.checkNotNullParameter(transition, "transition");
                        ALog.i("EC_INSTANT_ANCHOR", "transition end");
                    }

                    @Override // androidx.transition.Transition.TransitionListener
                    public final void onTransitionPause(Transition transition) {
                        Intrinsics.checkNotNullParameter(transition, "transition");
                        ALog.i("EC_INSTANT_ANCHOR", "transition pause");
                    }

                    @Override // androidx.transition.Transition.TransitionListener
                    public final void onTransitionResume(Transition transition) {
                        Intrinsics.checkNotNullParameter(transition, "transition");
                        ALog.i("EC_INSTANT_ANCHOR", "transition resume");
                    }

                    @Override // androidx.transition.Transition.TransitionListener
                    public final void onTransitionStart(Transition transition) {
                        Intrinsics.checkNotNullParameter(transition, "transition");
                        ALog.i("EC_INSTANT_ANCHOR", "transition start");
                    }

                    @Override // androidx.transition.Transition.TransitionListener
                    public final void onTransitionCancel(Transition transition) {
                        Intrinsics.checkNotNullParameter(transition, "transition");
                        ALog.i("EC_INSTANT_ANCHOR", "transition cancel");
                        final ViewGroup viewGroup2 = viewGroup;
                        TimonTransmit.android_view_View_postDelayed(viewGroup2, new Runnable() { // from class: X.0cm0
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                viewGroup2.postInvalidate();
                            }
                        }, 100L);
                    }
                });
                autoTransition.setDuration(300L);
                TransitionManager.beginDelayedTransition(viewGroup, autoTransition);
                ViewGroup viewGroup2 = this.j;
                viewGroup2.setVisibility(0);
                DmtTextView dmtTextView2 = this.D;
                if (dmtTextView2 != null && (text = dmtTextView2.getText()) != null && text.length() > 0) {
                    DmtTextView dmtTextView3 = this.D;
                    if (dmtTextView3 != null) {
                        dmtTextView3.setVisibility(0);
                    }
                    ImageView imageView = this.E;
                    if (imageView != null) {
                        imageView.setVisibility(0);
                    }
                }
                DmtTextView dmtTextView4 = this.C;
                if (dmtTextView4 != null) {
                    dmtTextView4.setVisibility(0);
                }
                viewGroup2.setAlpha(0.0f);
                viewGroup2.animate().alpha(1.0f).setDuration(300L);
            }
            ICommerceService iCommerceServiceLIZIZ = C1027220cjF.LIZIZ();
            C1027860ckH c1027860ckH = new C1027860ckH();
            c1027860ckH.LJ = this.y;
            Aweme aweme = this.l;
            if (aweme != null) {
                aid = aweme.getAid();
            } else {
                aid = null;
            }
            c1027860ckH.LJFF = aid;
            Aweme aweme2 = this.l;
            if (aweme2 != null) {
                authorUid = aweme2.getAuthorUid();
            } else {
                authorUid = null;
            }
            c1027860ckH.LJI = authorUid;
            Aweme aweme3 = this.l;
            if (aweme3 != null) {
                numValueOf = Integer.valueOf(aweme3.getFollowStatus());
            } else {
                numValueOf = null;
            }
            c1027860ckH.LJIILLIIL = numValueOf;
            c1027860ckH.LJLILLLLZI = LJJIFFI();
            C1029030cmA c1029030cmA = this.A;
            if (c1029030cmA != null) {
                strLJ = c1029030cmA.LJ();
            } else {
                strLJ = null;
            }
            c1027860ckH.LJJII = strLJ;
            C1029030cmA c1029030cmA2 = this.A;
            if (c1029030cmA2 != null) {
                strLJIIIIZZ = c1029030cmA2.LJIIIIZZ();
            } else {
                strLJIIIIZZ = null;
            }
            c1027860ckH.LJLIL = strLJIIIIZZ;
            c1027860ckH.LJJJJIZL = Integer.valueOf(AnchorBusinessType.EC_INSTANT_ANCHOR.getTYPE());
            C1029030cmA c1029030cmA3 = this.A;
            if (c1029030cmA3 != null) {
                strLJFF = c1029030cmA3.LJFF();
            } else {
                strLJFF = null;
            }
            c1027860ckH.LJIIJJI = strLJFF;
            c1027860ckH.LJJIIJ = "video_cart_tag";
            C1029030cmA c1029030cmA4 = this.A;
            if (c1029030cmA4 != null) {
                lLJI = c1029030cmA4.LJI();
            } else {
                lLJI = null;
            }
            c1027860ckH.LJIIL = lLJI;
            StringBuilder sb = StringBuilderCache.get();
            sb.append('[');
            C1029030cmA c1029030cmA5 = this.A;
            if (c1029030cmA5 != null && (listLJIIIZ = c1029030cmA5.LJIIIZ()) != null) {
                strJoinToString$default = CollectionsKt___CollectionsKt.joinToString$default(listLJIIIZ, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null);
            } else {
                strJoinToString$default = null;
            }
            sb.append(strJoinToString$default);
            sb.append(']');
            c1027860ckH.LJJIJIIJIL = StringBuilderCache.release(sb);
            Aweme aweme4 = this.l;
            if (aweme4 != null) {
                requestId = aweme4.getRequestId();
            } else {
                requestId = null;
            }
            c1027860ckH.LJJLIIIJ = requestId;
            AnchorInfo anchorInfo = this.B;
            if (anchorInfo != null) {
                logExtra = anchorInfo.getLogExtra();
            }
            c1027860ckH.LJLJJL = logExtra;
            iCommerceServiceLIZIZ.logCommerceEvents("product_entrance_show_withdetail", c1027860ckH);
            return;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("doFirstDelayAnimation failed, tag1 text ");
        DmtTextView dmtTextView5 = this.C;
        if (dmtTextView5 != null) {
            text3 = dmtTextView5.getText();
        }
        sb2.append((Object) text3);
        ALog.i("EC_INSTANT_ANCHOR", StringBuilderCache.release(sb2));
        this.F = true;
    }

    public final void LJJIII() {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        ViewGroup.MarginLayoutParams marginLayoutParams2;
        ViewGroup.MarginLayoutParams marginLayoutParams3;
        String titleTag;
        this.j.setVisibility(8);
        LJJII();
        DmtTextView dmtTextView = this.d;
        if (dmtTextView != null) {
            AnchorInfo anchorInfo = this.B;
            if (anchorInfo == null || (titleTag = anchorInfo.getTitleTag()) == null) {
                titleTag = "小时达";
            }
            dmtTextView.setText(titleTag);
        }
        if (C08X5.LIZIZ()) {
            float fLIZ = C08X5.LIZ();
            int iRoundToInt = MathKt__MathJVMKt.roundToInt(20 * fLIZ);
            int i = (iRoundToInt - 20) + 32;
            float f = 14 * fLIZ;
            int iRoundToInt2 = MathKt__MathJVMKt.roundToInt(f);
            int iRoundToInt3 = MathKt__MathJVMKt.roundToInt(f);
            int iRoundToInt4 = MathKt__MathJVMKt.roundToInt(11 * fLIZ);
            float f2 = 6;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a, R.id.t5__res_0x7f0a8427).setPadding(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), 0, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), 0);
            ViewGroup.LayoutParams layoutParams = this.b.getLayoutParams();
            if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams3 = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
                marginLayoutParams3.height = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, i, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                marginLayoutParams3.topMargin = 0;
                marginLayoutParams3.bottomMargin = 0;
                this.b.requestLayout();
            }
            ViewGroup.LayoutParams layoutParams2 = this.c.getLayoutParams();
            if ((layoutParams2 instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams2) != null) {
                float f3 = iRoundToInt;
                marginLayoutParams2.width = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f3, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                marginLayoutParams2.height = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f3, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                marginLayoutParams2.topMargin = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                this.c.requestLayout();
            }
            this.d.setTextSize(1, iRoundToInt2);
            this.f.setTextSize(1, iRoundToInt3);
            ViewGroup.LayoutParams layoutParams3 = this.j.getLayoutParams();
            if ((layoutParams3 instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams3) != null) {
                marginLayoutParams.topMargin = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, -8, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                marginLayoutParams.bottomMargin = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, (float) 4.5d, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                this.j.requestLayout();
            }
            DmtTextView dmtTextView2 = this.C;
            if (dmtTextView2 != null) {
                dmtTextView2.setTextSize(1, iRoundToInt4);
            }
            DmtTextView dmtTextView3 = this.C;
            if (dmtTextView3 != null) {
                dmtTextView3.setIncludeFontPadding(false);
            }
            DmtTextView dmtTextView4 = this.D;
            if (dmtTextView4 != null) {
                dmtTextView4.setTextSize(1, iRoundToInt4);
            }
            DmtTextView dmtTextView5 = this.D;
            if (dmtTextView5 != null) {
                dmtTextView5.setIncludeFontPadding(false);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.base.ui.anchor.BaseFeedsAnchor
    public final void mobAnchorClickRealImpl(Integer num) {
        String aid;
        String authorUid;
        Integer numValueOf;
        String strLJ;
        String strLJIIIIZZ;
        String requestId;
        String strLJFF;
        Long lLJI;
        ICommerceService iCommerceServiceLIZIZ = C1027220cjF.LIZIZ();
        C1027860ckH c1027860ckH = new C1027860ckH();
        c1027860ckH.LJ = this.y;
        Aweme aweme = this.l;
        String logExtra = null;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        c1027860ckH.LJFF = aid;
        Aweme aweme2 = this.l;
        if (aweme2 != null) {
            authorUid = aweme2.getAuthorUid();
        } else {
            authorUid = null;
        }
        c1027860ckH.LJI = authorUid;
        Aweme aweme3 = this.l;
        if (aweme3 != null) {
            numValueOf = Integer.valueOf(aweme3.getFollowStatus());
        } else {
            numValueOf = null;
        }
        c1027860ckH.LJIILLIIL = numValueOf;
        c1027860ckH.LJLILLLLZI = LJJIFFI();
        C1029030cmA c1029030cmA = this.A;
        if (c1029030cmA != null) {
            strLJ = c1029030cmA.LJ();
        } else {
            strLJ = null;
        }
        c1027860ckH.LJJII = strLJ;
        C1029030cmA c1029030cmA2 = this.A;
        if (c1029030cmA2 != null) {
            strLJIIIIZZ = c1029030cmA2.LJIIIIZZ();
        } else {
            strLJIIIIZZ = null;
        }
        c1027860ckH.LJLIL = strLJIIIIZZ;
        c1027860ckH.LJJJJIZL = Integer.valueOf(AnchorBusinessType.EC_INSTANT_ANCHOR.getTYPE());
        Aweme aweme4 = this.l;
        if (aweme4 != null) {
            requestId = aweme4.getRequestId();
        } else {
            requestId = null;
        }
        c1027860ckH.LJJLIIIJ = requestId;
        c1027860ckH.LJJIIJ = "video_cart_tag";
        C1029030cmA c1029030cmA3 = this.A;
        if (c1029030cmA3 != null) {
            strLJFF = c1029030cmA3.LJFF();
        } else {
            strLJFF = null;
        }
        c1027860ckH.LJIIJJI = strLJFF;
        C1029030cmA c1029030cmA4 = this.A;
        if (c1029030cmA4 != null) {
            lLJI = c1029030cmA4.LJI();
        } else {
            lLJI = null;
        }
        c1027860ckH.LJIIL = lLJI;
        AnchorInfo anchorInfo = this.B;
        if (anchorInfo != null) {
            logExtra = anchorInfo.getLogExtra();
        }
        c1027860ckH.LJLJJL = logExtra;
        iCommerceServiceLIZIZ.logCommerceEvents("product_entrance_click", c1027860ckH);
    }

    @Override // com.ss.android.ugc.aweme.base.ui.anchor.BaseFeedsAnchor, X.InterfaceC21598119Xs
    public final void onClick(View view) throws JSONException {
        String openUrl;
        String aid;
        String requestId;
        String authorUid;
        int adType;
        String strLJ;
        String strLJIIIIZZ;
        String aid2;
        String requestId2;
        String authorUid2;
        int adType2;
        String strLJ2;
        String strLJIIIIZZ2;
        AwemeRawAd awemeRawAdLIZIZ;
        AwemeRawAd awemeRawAdLIZIZ2;
        Long creativeId;
        AwemeRawAd awemeRawAdLIZIZ3;
        AwemeRawAd awemeRawAdLIZIZ4;
        Long creativeId2;
        super.onClick(view);
        AnchorInfo anchorInfo = this.B;
        if (anchorInfo != null && (openUrl = anchorInfo.getOpenUrl()) != null) {
            Uri.Builder builderBuildUpon = Uri.parse(openUrl).buildUpon();
            BtmSDK btmSDK = BtmSDK.INSTANCE;
            PageFinder pageFinderVia = PageFinder.via((View) this.a);
            Intrinsics.checkNotNullExpressionValue(pageFinderVia, "via(...)");
            BcmParams bcmParams = new BcmParams();
            Aweme aweme = this.l;
            if (aweme != null) {
                aid = aweme.getAid();
            } else {
                aid = null;
            }
            bcmParams.put("group_id", aid);
            Aweme aweme2 = this.l;
            if (aweme2 != null) {
                requestId = aweme2.getRequestId();
            } else {
                requestId = null;
            }
            bcmParams.put("request_id", requestId);
            Aweme aweme3 = this.l;
            if (aweme3 != null) {
                authorUid = aweme3.getAuthorUid();
            } else {
                authorUid = null;
            }
            bcmParams.put("author_id", authorUid);
            Aweme aweme4 = this.l;
            if (aweme4 != null && (awemeRawAdLIZIZ4 = AwemeRawAdExtensions.LIZIZ(aweme4)) != null && (creativeId2 = awemeRawAdLIZIZ4.getCreativeId()) != null) {
                new ALambdaS80S0100100_24(bcmParams, creativeId2.longValue(), 4);
            }
            Aweme aweme5 = this.l;
            if (aweme5 != null && (awemeRawAdLIZIZ3 = AwemeRawAdExtensions.LIZIZ(aweme5)) != null) {
                adType = awemeRawAdLIZIZ3.getAdType();
            } else {
                adType = 0;
            }
            bcmParams.put("ad_type", String.valueOf(adType));
            C1029030cmA c1029030cmA = this.A;
            if (c1029030cmA != null) {
                strLJ = c1029030cmA.LJ();
            } else {
                strLJ = null;
            }
            bcmParams.put("product_id", strLJ);
            C1029030cmA c1029030cmA2 = this.A;
            if (c1029030cmA2 != null) {
                strLJIIIIZZ = c1029030cmA2.LJIIIIZZ();
            } else {
                strLJIIIIZZ = null;
            }
            bcmParams.put("sub_product_id", strLJIIIIZZ);
            bcmParams.put("chnid", this.y);
            String strCreateJumpSourceBtmToken = btmSDK.createJumpSourceBtmToken("c70244.d157198", pageFinderVia, bcmParams);
            if (strCreateJumpSourceBtmToken != null) {
                builderBuildUpon.appendQueryParameter("source_btm_token", strCreateJumpSourceBtmToken);
            }
            JSONObject jSONObject = new JSONObject();
            try {
                Aweme aweme6 = this.l;
                if (aweme6 != null) {
                    aid2 = aweme6.getAid();
                } else {
                    aid2 = null;
                }
                jSONObject.put("group_id", aid2);
                Aweme aweme7 = this.l;
                if (aweme7 != null) {
                    requestId2 = aweme7.getRequestId();
                } else {
                    requestId2 = null;
                }
                jSONObject.put("request_id", requestId2);
                Aweme aweme8 = this.l;
                if (aweme8 != null) {
                    authorUid2 = aweme8.getAuthorUid();
                } else {
                    authorUid2 = null;
                }
                jSONObject.put("author_id", authorUid2);
                Aweme aweme9 = this.l;
                if (aweme9 != null && (awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(aweme9)) != null && (creativeId = awemeRawAdLIZIZ2.getCreativeId()) != null) {
                    new ALambdaS80S0100100_24(jSONObject, creativeId.longValue(), 5);
                }
                Aweme aweme10 = this.l;
                if (aweme10 != null && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme10)) != null) {
                    adType2 = awemeRawAdLIZIZ.getAdType();
                } else {
                    adType2 = 0;
                }
                jSONObject.put("ad_type", String.valueOf(adType2));
                C1029030cmA c1029030cmA3 = this.A;
                if (c1029030cmA3 != null) {
                    strLJ2 = c1029030cmA3.LJ();
                } else {
                    strLJ2 = null;
                }
                jSONObject.put("product_id", strLJ2);
                C1029030cmA c1029030cmA4 = this.A;
                if (c1029030cmA4 != null) {
                    strLJIIIIZZ2 = c1029030cmA4.LJIIIIZZ();
                } else {
                    strLJIIIIZZ2 = null;
                }
                jSONObject.put("sub_product_id", strLJIIIIZZ2);
                jSONObject.put("chnid", this.y);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.an.pu.ext1.eci", "ocl", "java/lang/Exception", ProfileManager.VERSION);
                EnsureManager.ensureNotReachHere(e);
            }
            JSONObject jSONObject2 = new JSONObject();
            try {
                jSONObject2.put("video_guide_instant", jSONObject);
                jSONObject2.put("enter_from_merge", this.y);
                jSONObject2.put("enter_method", "video_cart_tag");
                jSONObject2.put("content_type", UGCMonitor.TYPE_VIDEO);
                jSONObject2.put("action_type", "click");
                jSONObject2.put("entrance_location", "video_anchor_store");
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.com2.sd.an.pu.ext1.eci", "ocl", "java/lang/Exception", ProfileManager.VERSION);
                EnsureManager.ensureNotReachHere(e2);
            }
            builderBuildUpon.appendQueryParameter("cart_pass_through", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2));
            SmartRouter.buildRoute(this.x, builderBuildUpon.build().toString()).open();
        }
    }

    @Override // com.ss.android.ugc.aweme.base.ui.anchor.BaseFeedsAnchor, X.InterfaceC21598119Xs
    public final void LJIILLIIL(JSONObject jSONObject, Aweme aweme) throws Resources.NotFoundException {
        String aid;
        String extra;
        AnchorInfo anchorInfo;
        super.LJIILLIIL(jSONObject, aweme);
        C1029030cmA c1029030cmA = null;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        AnchorInfo anchorInfoLIZJ = InstantAnchorInfoCache.LIZJ(aid);
        this.B = anchorInfoLIZJ;
        if (anchorInfoLIZJ == null) {
            if (aweme != null) {
                anchorInfo = aweme.getAnchorInfo();
            } else {
                anchorInfo = null;
            }
            this.B = anchorInfo;
        }
        AnchorInfo anchorInfo2 = this.B;
        if (anchorInfo2 != null && (extra = anchorInfo2.getExtra()) != null) {
            try {
                c1029030cmA = (C1029030cmA) GsonProtectorUtils.fromJson(new Gson(), extra, new TypeToken<C1029030cmA>() { // from class: X.0cly
                }.getType());
            } catch (JsonSyntaxException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.an.pu.ext1.eci", "bi", "com/google/gson/JsonSyntaxException", ProfileManager.VERSION);
                EnsureManager.ensureNotReachHere(e);
            }
        }
        this.A = c1029030cmA;
        LJJIII();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ECInstantAnchor(ViewGroup parent, Activity activity, String str, OnShowHeightChangeListener onShowHeightChangeListener) {
        super(parent);
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.x = activity;
        this.y = str;
        this.z = onShowHeightChangeListener;
        this.C = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parent, R.id.zhq);
        this.D = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parent, R.id.zhr);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parent, R.id.f_4_res_0x7f0a2cdb);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.E = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }
}
