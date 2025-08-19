package com.ss.android.ugc.aweme.collect.component;

import X.AnonymousClass1630;
import X.C029F;
import X.C029G;
import X.C0XNL;
import X.C1002310c54;
import X.C1008170cEW;
import X.C14SX;
import X.C163C;
import X.C167H;
import X.C207521162i;
import X.C207522162j;
import X.C207526162n;
import X.C207528162p;
import X.C2227308hI;
import X.C943803fl;
import X.CountDownTimerC207529162q;
import X.InterfaceC1917860ztl;
import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Paint;
import android.graphics.Typeface;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Build;
import android.os.CountDownTimer;
import android.text.TextPaint;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.ugc.aweme.dito.baseview.RoundFrameLayout;
import com.bytedance.ies.ugc.aweme.dito.core.BaseDitoView;
import com.bytedance.ies.ugc.aweme.dito.core.viewmodel.DitoViewModel;
import com.bytedance.ies.ugc.aweme.dito.data.DitoNode;
import com.bytedance.ies.ugc.aweme.dito.model.BaseDitoModel;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.ScaleType;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.collect.component.DitoPoiCollectGroupBuyCardV2;
import com.ss.android.ugc.aweme.collect.mob.VisibilityMonitor;
import com.ss.android.ugc.aweme.feed.model.poi.SimplePoiInfoStruct;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalLow;
import com.ss.android.ugc.aweme.poi.model.PoiSpuEntryStruct;
import com.ss.android.ugc.aweme.poi.model.PoiSpuStruct;
import com.ss.android.ugc.aweme.poi.model.SpuStatInfoStruct;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import com.ss.android.ugc.aweme.widget.flowlayout.TagFlowLayout;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import defpackage.v2;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS162S1100000_37;
import kotlin.jvm.internal.ALambdaS921S0100000_37;
import kotlin.jvm.internal.ALambdaS926S0100000_42;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes38.dex */
public final class DitoPoiCollectGroupBuyCardV2 extends BaseDitoView<C943803fl> {
    public static final /* synthetic */ int g2 = 0;
    public String A;
    public String B;
    public boolean C;
    public FrameLayout C1;
    public final AnonymousClass1630 D;
    public final ColorDrawable E;
    public int F;
    public AnimatorSet G;
    public AnimatorSet H;
    public DmtTextView H0;
    public ConstraintLayout H1;
    public WeakReference<View> I;

    /* renamed from: J, reason: collision with root package name */
    public final Map<String, Boolean> f8945J;
    public SmartImageView K;
    public DmtTextView L;
    public DmtTextView L0;
    public LinearLayout L1;
    public LinearLayout M;
    public PoiCollectStoreViewV2 N;

    /* renamed from: O, reason: collision with root package name */
    public DmtTextView f8946O;
    public DmtTextView P;
    public DmtTextView P0;
    public SmartImageView P1;
    public TextView Q;
    public TagFlowLayout R;
    public DmtTextView S;
    public DmtTextView T;
    public DmtTextView T1;
    public DmtTextView U;
    public DmtTextView V;
    public LinearLayout V0;
    public DmtTextView V1;
    public DmtTextView W;
    public SmartImageView b1;
    public CountDownTimerC207529162q b2;
    public DmtTextView g1;
    public DmtTextView p1;
    public DmtTextView u1;
    public String v;
    public FrameLayout v1;
    public C207526162n w;
    public boolean x;
    public FrameLayout x1;
    public String y;
    public DmtTextView y1;
    public String z;

    @Override // com.bytedance.ies.ugc.aweme.dito.core.BaseDitoView
    public final void LJJIL() {
        super.LJJIL();
    }

    @Override // com.bytedance.ies.ugc.aweme.dito.core.BaseDitoView
    public final void onDestroy() {
        super.onDestroy();
    }

    /* JADX WARN: Removed duplicated region for block: B:302:0x0618  */
    /* JADX WARN: Removed duplicated region for block: B:322:0x066d  */
    /* JADX WARN: Removed duplicated region for block: B:413:0x08f4  */
    @Override // com.bytedance.ies.ugc.aweme.dito.core.BaseDitoView
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJJJI() {
        /*
            Method dump skipped, instructions count: 2587
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.collect.component.DitoPoiCollectGroupBuyCardV2.LJJJJI():void");
    }

    @Override // com.bytedance.ies.ugc.aweme.dito.core.BaseDitoView
    public final void onCreate() {
        super.onCreate();
        this.v = C167H.LIZLLL(new HashMap());
    }

    @Override // com.bytedance.ies.ugc.aweme.dito.core.BaseDitoView
    public final void onPause() {
        super.onPause();
        CountDownTimerC207529162q countDownTimerC207529162q = this.b2;
        if (countDownTimerC207529162q != null) {
            countDownTimerC207529162q.cancel();
        }
        this.b2 = null;
    }

    @Override // com.bytedance.ies.ugc.aweme.dito.core.BaseDitoView
    public final void LJJJJJL() {
        super.LJJJJJL();
        String str = this.v;
        if (str != null) {
            C167H.LJFF(str);
        }
        LJJJJZI();
        CountDownTimerC207529162q countDownTimerC207529162q = this.b2;
        if (countDownTimerC207529162q != null) {
            countDownTimerC207529162q.cancel();
        }
        this.b2 = null;
    }

    public final void LJJJJZI() {
        View view;
        AnimatorSet animatorSet = this.G;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        AnimatorSet animatorSet2 = this.H;
        if (animatorSet2 != null) {
            animatorSet2.cancel();
        }
        WeakReference<View> weakReference = this.I;
        if (weakReference != null && (view = weakReference.get()) != null) {
            ViewExtensionsKt.LJIIIZ(view);
        }
    }

    @Override // com.bytedance.ies.ugc.aweme.dito.core.BaseDitoView
    public final void onResume() {
        C207526162n c207526162nLIZJ;
        super.onResume();
        C943803fl model = getModel();
        if (model != null && (c207526162nLIZJ = model.LIZJ()) != null) {
            setupSeckillInfo(c207526162nLIZJ);
        }
    }

    public final void LJJJZ() {
        String spuId;
        C207526162n c207526162nLIZJ;
        PoiSpuStruct poiSpuStructLJFF;
        C207526162n c207526162nLIZJ2;
        PoiSpuStruct poiSpuStructLJFF2;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("mobCardShow...spuId = ");
        C943803fl model = getModel();
        String spuName = null;
        if (model != null && (c207526162nLIZJ2 = model.LIZJ()) != null && (poiSpuStructLJFF2 = c207526162nLIZJ2.LJFF()) != null) {
            spuId = poiSpuStructLJFF2.getSpuId();
        } else {
            spuId = null;
        }
        sb.append(spuId);
        sb.append(", spuName = ");
        C943803fl model2 = getModel();
        if (model2 != null && (c207526162nLIZJ = model2.LIZJ()) != null && (poiSpuStructLJFF = c207526162nLIZJ.LJFF()) != null) {
            spuName = poiSpuStructLJFF.getSpuName();
        }
        sb.append(spuName);
        StringBuilderCache.release(sb);
        LJJJLZIJ("collection_goods_show", new ALambdaS921S0100000_37(this, 325));
    }

    @Override // com.bytedance.ies.ugc.aweme.dito.core.BaseDitoView, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        C207526162n c207526162nLIZJ;
        C207526162n c207526162nLIZJ2;
        ConcurrentHashMap<String, Object> concurrentHashMap;
        super.onAttachedToWindow();
        DitoViewModel ditoViewModel = getDitoViewModel();
        Object obj = null;
        if (ditoViewModel != null && (concurrentHashMap = ditoViewModel.z) != null) {
            obj = concurrentHashMap.get("visibility_monitor");
        }
        if (!(obj instanceof VisibilityMonitor) || obj == null) {
            C943803fl model = getModel();
            if (model != null && (c207526162nLIZJ = model.LIZJ()) != null && !c207526162nLIZJ.LJFF) {
                C943803fl model2 = getModel();
                if (model2 != null && (c207526162nLIZJ2 = model2.LIZJ()) != null) {
                    c207526162nLIZJ2.LJFF = true;
                }
                LJJJZ();
            }
            LJJLIIIIJ();
        }
    }

    public final void LJJLIIIIJ() {
        C207526162n c207526162n;
        String strLJJIZ;
        boolean zBooleanValue;
        int i;
        BaseDitoModel model = getModel();
        if (model != null && (c207526162n = (C207526162n) model.LIZJ()) != null) {
            if (!c207526162n.LJII()) {
                LJJJJZI();
                return;
            }
            PoiSpuStruct poiSpuStructLJFF = c207526162n.LJFF();
            if (poiSpuStructLJFF == null || (strLJJIZ = poiSpuStructLJFF.getSpuId()) == null) {
                strLJJIZ = LJJIZ();
            }
            Boolean bool = (Boolean) ((LinkedHashMap) this.f8945J).get(strLJJIZ);
            if (bool != null) {
                zBooleanValue = bool.booleanValue();
            } else {
                zBooleanValue = false;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("showHighlight tag ");
            sb.append(strLJJIZ);
            sb.append(" hasShow ");
            sb.append(((LinkedHashMap) this.f8945J).get(strLJJIZ));
            CrashlyticsWrapper.log(StringBuilderCache.release(sb));
            if (zBooleanValue) {
                return;
            }
            this.f8945J.put(strLJJIZ, Boolean.TRUE);
            if (this.x) {
                Context context = getContext();
                if (TiktokSkinHelper.isNightMode()) {
                    i = R.color.__res_0x7f060080;
                } else {
                    i = R.color.__res_0x7f0615b8;
                }
                Drawable colorDrawable = new ColorDrawable(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, i));
                final Drawable background = getBackground();
                setBackground(colorDrawable);
                final AnimatorSet animatorSet = new AnimatorSet();
                animatorSet.play(ObjectAnimator.ofInt(colorDrawable, "alpha", 255, 0));
                animatorSet.setDuration(500L);
                TimonTransmit.android_animation_Animator_addListener(animatorSet, new Animator.AnimatorListener() { // from class: X.03gB
                    public DelegateAnimatorListener _d_p;

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationCancel(Animator animator) {
                        Intrinsics.checkNotNullParameter(animator, "animator");
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationRepeat(Animator animator) {
                        Intrinsics.checkNotNullParameter(animator, "animator");
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationStart(Animator animator) {
                        Intrinsics.checkNotNullParameter(animator, "animator");
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationEnd(Animator animator) {
                        Intrinsics.checkNotNullParameter(animator, "animator");
                        this.a.setBackground(background);
                    }
                });
                AnimatorSet animatorSet2 = new AnimatorSet();
                animatorSet2.play(ObjectAnimator.ofInt(colorDrawable, "alpha", 0, 255));
                animatorSet2.setDuration(500L);
                TimonTransmit.android_animation_Animator_addListener(animatorSet2, new Animator.AnimatorListener() { // from class: X.0lGl
                    public DelegateAnimatorListener _d_p;

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationCancel(Animator animator) {
                        Intrinsics.checkNotNullParameter(animator, "animator");
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationRepeat(Animator animator) {
                        Intrinsics.checkNotNullParameter(animator, "animator");
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationStart(Animator animator) {
                        Intrinsics.checkNotNullParameter(animator, "animator");
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationEnd(Animator animator) {
                        Intrinsics.checkNotNullParameter(animator, "animator");
                        DitoPoiCollectGroupBuyCardV2 ditoPoiCollectGroupBuyCardV2 = this.a;
                        final AnimatorSet animatorSet3 = animatorSet;
                        TimonTransmit.android_view_View_postDelayed(ditoPoiCollectGroupBuyCardV2, new Runnable() { // from class: X.0lAz
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                animatorSet3.start();
                            }
                        }, 2000L);
                    }
                });
                animatorSet2.start();
                return;
            }
            if (c207526162n.LJII()) {
                int iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FE2C55");
                Context context2 = getContext();
                Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                final RoundFrameLayout roundFrameLayout = new RoundFrameLayout(context2, null, 6, 0);
                roundFrameLayout.setBackgroundColor(0);
                roundFrameLayout.LJIJJ(Integer.valueOf(iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor), Float.valueOf(1.0f));
                roundFrameLayout.setRadius(this.F);
                this.I = new WeakReference<>(roundFrameLayout);
                addView(roundFrameLayout);
                if (TiktokSkinHelper.isNightMode()) {
                    roundFrameLayout.setAlpha(0.3f);
                }
                AnimatorSet animatorSet3 = new AnimatorSet();
                animatorSet3.play(ObjectAnimator.ofFloat(roundFrameLayout, "alpha", 1.0f, 0.0f));
                animatorSet3.setDuration(500L);
                TimonTransmit.android_animation_Animator_addListener(animatorSet3, new Animator.AnimatorListener() { // from class: X.0lHi
                    public DelegateAnimatorListener _d_p;

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationCancel(Animator animator) {
                        Intrinsics.checkNotNullParameter(animator, "animator");
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationRepeat(Animator animator) {
                        Intrinsics.checkNotNullParameter(animator, "animator");
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationStart(Animator animator) {
                        Intrinsics.checkNotNullParameter(animator, "animator");
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationEnd(Animator animator) {
                        Intrinsics.checkNotNullParameter(animator, "animator");
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(this.a, roundFrameLayout);
                    }
                });
                this.H = animatorSet3;
                AnimatorSet animatorSet4 = new AnimatorSet();
                animatorSet4.play(ObjectAnimator.ofFloat(roundFrameLayout, "alpha", 0.0f, 1.0f));
                animatorSet4.setDuration(500L);
                TimonTransmit.android_animation_Animator_addListener(animatorSet4, new Animator.AnimatorListener() { // from class: X.0lHj
                    public DelegateAnimatorListener _d_p;

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationCancel(Animator animator) {
                        Intrinsics.checkNotNullParameter(animator, "animator");
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationRepeat(Animator animator) {
                        Intrinsics.checkNotNullParameter(animator, "animator");
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationStart(Animator animator) {
                        Intrinsics.checkNotNullParameter(animator, "animator");
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationEnd(Animator animator) {
                        Intrinsics.checkNotNullParameter(animator, "animator");
                        final DitoPoiCollectGroupBuyCardV2 ditoPoiCollectGroupBuyCardV2 = this.a;
                        TimonTransmit.android_view_View_postDelayed(ditoPoiCollectGroupBuyCardV2, new Runnable() { // from class: X.0lHk
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                AnimatorSet animatorSet5 = ditoPoiCollectGroupBuyCardV2.H;
                                if (animatorSet5 != null) {
                                    animatorSet5.start();
                                }
                            }
                        }, 2000L);
                    }
                });
                this.G = animatorSet4;
                animatorSet4.start();
            }
        }
    }

    @Override // com.bytedance.ies.ugc.aweme.dito.baseview.RoundFrameLayout
    public void setRadius(int i) {
        super.setRadius(i);
        this.F = i;
    }

    public final void LJJJLL(C207526162n c207526162n) {
        SpuStatInfoStruct spuStat;
        Long saleCount;
        String saleCountShow;
        SpuStatInfoStruct spuStat2;
        DmtTextView dmtTextView = this.P0;
        if (dmtTextView != null) {
            PoiSpuStruct poiSpuStructLJFF = c207526162n.LJFF();
            if (poiSpuStructLJFF != null && (spuStat = poiSpuStructLJFF.getSpuStat()) != null && (saleCount = spuStat.getSaleCount()) != null && saleCount.longValue() > 0) {
                dmtTextView.setVisibility(0);
                PoiSpuStruct poiSpuStructLJFF2 = c207526162n.LJFF();
                if (poiSpuStructLJFF2 != null && (spuStat2 = poiSpuStructLJFF2.getSpuStat()) != null) {
                    saleCountShow = spuStat2.getSaleCountShow();
                } else {
                    saleCountShow = null;
                }
                dmtTextView.setText(saleCountShow);
                return;
            }
            dmtTextView.setVisibility(8);
        }
    }

    @Override // com.bytedance.ies.ugc.aweme.dito.core.BaseDitoView, com.bytedance.ies.ugc.aweme.dito.baseview.RoundFrameLayout, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.col.com3.DitoPoiCollectGroupBuyCardV2", "com_ss_android_ugc_aweme_collect_component_DitoPoiCollectGroupBuyCardV2_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LJJJLIIL(C207526162n c207526162n) {
        Object next;
        List<String> listLJ;
        String strLIZJ;
        TextPaint paint;
        List<C14SX> listLJI = c207526162n.LJI();
        TextPaint paint2 = null;
        if (listLJI != null) {
            Iterator<T> it = listLJI.iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    if (((C14SX) next).LJFF() == 1) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            C14SX c14sx = (C14SX) next;
            if (c14sx != null && (listLJ = c14sx.LJ()) != null && listLJ.size() >= 2) {
                LinearLayout linearLayout = this.V0;
                if (linearLayout != null) {
                    linearLayout.setVisibility(0);
                }
                if (TiktokSkinHelper.isNightMode()) {
                    strLIZJ = c14sx.LIZIZ();
                } else {
                    strLIZJ = c14sx.LIZJ();
                }
                if (strLIZJ == null) {
                    strLIZJ = c14sx.LIZ();
                }
                UrlModel urlModel = new UrlModel();
                urlModel.setUrlList(CollectionsKt__CollectionsJVMKt.listOf(strLIZJ));
                LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(C2227308hI.LIZ(urlModel));
                ColorDrawable colorDrawable = this.E;
                lightenImageRequestBuilderLoad.LJIIZILJ = colorDrawable;
                lightenImageRequestBuilderLoad.LJIJJ = colorDrawable;
                lightenImageRequestBuilderLoad.callerId("collection_groupbuy");
                lightenImageRequestBuilderLoad.actualImageScaleType(ScaleType.FIT_CENTER);
                lightenImageRequestBuilderLoad.into(this.b1);
                lightenImageRequestBuilderLoad.display();
                List<String> listLJ2 = c14sx.LJ();
                if (listLJ2 != null) {
                    DmtTextView dmtTextView = this.g1;
                    if (dmtTextView != null) {
                        dmtTextView.setText(listLJ2.get(0));
                    }
                    DmtTextView dmtTextView2 = this.p1;
                    if (dmtTextView2 != null) {
                        dmtTextView2.setText(listLJ2.get(1));
                    }
                }
                DmtTextView dmtTextView3 = this.g1;
                if (dmtTextView3 != null) {
                    paint = dmtTextView3.getPaint();
                } else {
                    paint = null;
                }
                LJJLI(400, paint);
                DmtTextView dmtTextView4 = this.p1;
                if (dmtTextView4 != null) {
                    paint2 = dmtTextView4.getPaint();
                }
                LJJLI(600, paint2);
                return;
            }
        }
        CrashlyticsWrapper.log("no enough discount tags");
        LinearLayout linearLayout2 = this.V0;
        if (linearLayout2 != null) {
            linearLayout2.setVisibility(8);
        }
    }

    public final void LJJL(String str) {
        C207526162n c207526162nLIZJ;
        PoiSpuEntryStruct entryStruct;
        String url;
        PoiSpuEntryStruct entryStruct2;
        Integer schemaType;
        DitoNode ditoNode;
        Map<String, Object> btmParams;
        String str2;
        SimplePoiInfoStruct poiInfo;
        String strLJFF;
        Map<String, String> mapLIZLLL;
        Map<String, String> mapLIZLLL2;
        C207526162n c207526162nLIZJ2;
        C207526162n c207526162nLIZJ3;
        PoiSpuStruct poiSpuStructLJFF;
        C943803fl model = getModel();
        if (model != null && (c207526162nLIZJ = model.LIZJ()) != null) {
            String str3 = this.v;
            Object obj = null;
            if (str3 != null) {
                String str4 = this.z;
                String str5 = this.B;
                Object obj2 = getDitoViewModel().z.get("enter_from");
                if (obj2 instanceof String) {
                    str2 = (String) obj2;
                } else {
                    str2 = null;
                }
                int position = getPosition();
                C207526162n c207526162n = this.w;
                if (c207526162n != null && (poiSpuStructLJFF = c207526162n.LJFF()) != null) {
                    poiInfo = poiSpuStructLJFF.getPoiInfo();
                } else {
                    poiInfo = null;
                }
                EventMapBuilder eventMapBuilderLIZLLL = C207521162i.LIZLLL(str4, str5, str2, position, poiInfo, this.y);
                eventMapBuilderLIZLLL.appendParam("detail_enter_page", C163C.LIZJ(getDitoViewModel()));
                eventMapBuilderLIZLLL.appendParam("detail_enter_method", "click_groupbuy_list");
                eventMapBuilderLIZLLL.appendParam("previous_enter_from", C163C.LJ(getDitoViewModel()));
                if (this.x) {
                    strLJFF = "click_poi_tab_tip";
                } else {
                    strLJFF = C163C.LJFF(getDitoViewModel());
                }
                eventMapBuilderLIZLLL.appendParam("previous_enter_method", strLJFF);
                eventMapBuilderLIZLLL.appendParam("tab_name", this.z);
                eventMapBuilderLIZLLL.appendParam("sub_tab_name", this.A);
                eventMapBuilderLIZLLL.appendParam("click_area", str);
                Map<String, String> mapBuilder = eventMapBuilderLIZLLL.builder();
                JSONObject jSONObject = new JSONObject();
                HashMap map = new HashMap(mapBuilder);
                C943803fl model2 = getModel();
                if (model2 != null && (c207526162nLIZJ3 = model2.LIZJ()) != null) {
                    mapLIZLLL = c207526162nLIZJ3.LIZLLL();
                } else {
                    mapLIZLLL = null;
                }
                C207528162p.LIZ(map, mapLIZLLL);
                C207528162p.LIZJ(map, getDitoViewModel(), jSONObject);
                C943803fl model3 = getModel();
                if (model3 != null && (c207526162nLIZJ2 = model3.LIZJ()) != null) {
                    mapLIZLLL2 = c207526162nLIZJ2.LIZLLL();
                } else {
                    mapLIZLLL2 = null;
                }
                C207528162p.LIZIZ(mapLIZLLL2, jSONObject);
                String str6 = getDitoViewModel().y.get("life_track_params");
                if (str6 != null) {
                    C163C.LJIILIIL(str6, map);
                }
                if (jSONObject.length() > 0) {
                    map.put("life_extra_info", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
                }
                C167H.LJII(str3, map);
            }
            PoiSpuStruct poiSpuStructLJFF2 = c207526162nLIZJ.LJFF();
            if (poiSpuStructLJFF2 != null && (entryStruct = poiSpuStructLJFF2.getEntryStruct()) != null && (url = entryStruct.getUrl()) != null) {
                C943803fl model4 = getModel();
                if (model4 != null && (ditoNode = model4.LIZIZ.LIZ) != null && (btmParams = ditoNode.getBtmParams()) != null) {
                    obj = btmParams.get("btm");
                }
                String strLIZ = C1008170cEW.LIZ(this, url, String.valueOf(obj));
                if (strLIZ != null) {
                    Uri.Builder builderBuildUpon = Uri.parse(strLIZ).buildUpon();
                    String str7 = this.v;
                    String str8 = "";
                    if (str7 == null) {
                        str7 = "";
                    }
                    builderBuildUpon.appendQueryParameter("trace_session_id", str7);
                    String str9 = getDitoViewModel().y.get("life_track_params");
                    if (str9 != null) {
                        builderBuildUpon.appendQueryParameter("common_extra", str9);
                    }
                    String string = builderBuildUpon.build().toString();
                    Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                    C029F c029fLIZ = C029G.LIZ(string);
                    String str10 = this.v;
                    if (str10 != null) {
                        str8 = str10;
                    }
                    c029fLIZ.LIZ("trace_session_id", str8);
                    String string2 = c029fLIZ.LIZIZ().toString();
                    Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
                    Context context = getContext();
                    Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                    PoiSpuStruct poiSpuStructLJFF3 = c207526162nLIZJ.LJFF();
                    if (poiSpuStructLJFF3 != null && (entryStruct2 = poiSpuStructLJFF3.getEntryStruct()) != null && (schemaType = entryStruct2.getSchemaType()) != null) {
                        C207522162j.LIZIZ(schemaType.intValue(), context, string2);
                    }
                }
            }
            LJJJLZIJ("collection_goods_click", new ALambdaS162S1100000_37(str, c207526162nLIZJ, 19));
        }
    }

    /* JADX WARN: Type inference failed for: r10v0, types: [X.162q, android.os.CountDownTimer, java.lang.Object] */
    public final void setupSeckillInfo(final C207526162n c207526162n) {
        final C14SX c14sx;
        List<String> listLJ;
        String strLIZJ;
        TextPaint paint;
        DmtTextView dmtTextView;
        Object next;
        if (this.L1 == null) {
            return;
        }
        List<C14SX> listLJI = c207526162n.LJI();
        TextPaint paint2 = null;
        if (listLJI != null) {
            Iterator<T> it = listLJI.iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    if (((C14SX) next).LJFF() == 3) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            c14sx = (C14SX) next;
        } else {
            c14sx = null;
        }
        if (c14sx != null && (listLJ = c14sx.LJ()) != null && listLJ.size() >= 1) {
            if ((c14sx.LIZLLL() * 1000) - System.currentTimeMillis() <= 0) {
                CrashlyticsWrapper.log("seckill end");
                LinearLayout linearLayout = this.L1;
                if (linearLayout != null) {
                    linearLayout.setVisibility(8);
                }
                LJJJLL(c207526162n);
                return;
            }
            LinearLayout linearLayout2 = this.L1;
            if (linearLayout2 != null) {
                linearLayout2.setVisibility(0);
            }
            DmtTextView dmtTextView2 = this.P0;
            if (dmtTextView2 != null) {
                dmtTextView2.setVisibility(8);
            }
            if (TiktokSkinHelper.isNightMode()) {
                strLIZJ = c14sx.LIZIZ();
            } else {
                strLIZJ = c14sx.LIZJ();
            }
            if (strLIZJ == null) {
                strLIZJ = c14sx.LIZ();
            }
            UrlModel urlModel = new UrlModel();
            urlModel.setUrlList(CollectionsKt__CollectionsJVMKt.listOf(strLIZJ));
            LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(C2227308hI.LIZ(urlModel));
            ColorDrawable colorDrawable = this.E;
            lightenImageRequestBuilderLoad.LJIIZILJ = colorDrawable;
            lightenImageRequestBuilderLoad.LJIJJ = colorDrawable;
            lightenImageRequestBuilderLoad.callerId("collection_groupbuy");
            lightenImageRequestBuilderLoad.actualImageScaleType(ScaleType.FIT_CENTER);
            lightenImageRequestBuilderLoad.into(this.P1);
            lightenImageRequestBuilderLoad.display();
            List<String> listLJ2 = c14sx.LJ();
            if (listLJ2 != null && (dmtTextView = this.T1) != null) {
                dmtTextView.setText(listLJ2.get(0));
            }
            DmtTextView dmtTextView3 = this.T1;
            if (dmtTextView3 != null) {
                paint = dmtTextView3.getPaint();
            } else {
                paint = null;
            }
            LJJLI(400, paint);
            DmtTextView dmtTextView4 = this.V1;
            if (dmtTextView4 != null) {
                paint2 = dmtTextView4.getPaint();
            }
            LJJLI(600, paint2);
            CountDownTimerC207529162q countDownTimerC207529162q = this.b2;
            if (countDownTimerC207529162q != null) {
                countDownTimerC207529162q.cancel();
            }
            final long jLIZLLL = (c14sx.LIZLLL() * 1000) - System.currentTimeMillis();
            ?? r10 = new CountDownTimer(jLIZLLL) { // from class: X.162q
                public AsyncContext _async_context;

                @Override // android.os.CountDownTimer
                public final void onFinish() {
                    boolean zReplay = CallbackContextCarrier.replay(this._async_context);
                    try {
                        if ((c14sx.LIZLLL() * 1000) - System.currentTimeMillis() <= 0) {
                            DitoPoiCollectGroupBuyCardV2 ditoPoiCollectGroupBuyCardV2 = this;
                            ditoPoiCollectGroupBuyCardV2.b2 = null;
                            LinearLayout linearLayout3 = ditoPoiCollectGroupBuyCardV2.L1;
                            if (linearLayout3 != null) {
                                linearLayout3.setVisibility(8);
                            }
                            this.LJJJLL(c207526162n);
                        } else {
                            this.setupSeckillInfo(c207526162n);
                        }
                    } finally {
                        CallbackContextCarrier.restore(zReplay);
                    }
                }

                @Override // android.os.CountDownTimer
                public final void onTick(long j) {
                    long jLIZLLL2 = (c14sx.LIZLLL() * 1000) - System.currentTimeMillis();
                    if (jLIZLLL2 <= 0) {
                        CountDownTimerC207529162q countDownTimerC207529162q2 = this.b2;
                        if (countDownTimerC207529162q2 != null) {
                            countDownTimerC207529162q2.cancel();
                        }
                        LinearLayout linearLayout3 = this.L1;
                        if (linearLayout3 != null) {
                            linearLayout3.setVisibility(8);
                        }
                        this.LJJJLL(c207526162n);
                        return;
                    }
                    long j2 = jLIZLLL2 / 1000;
                    long j3 = 60;
                    String str = String.format("%02d:%02d:%02d", Arrays.copyOf(new Object[]{Long.valueOf(j2 / 3600), Long.valueOf((j2 / j3) % j3), Long.valueOf(j2 % j3)}, 3));
                    Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                    DmtTextView dmtTextView5 = this.V1;
                    if (dmtTextView5 == null) {
                        return;
                    }
                    dmtTextView5.setText(str);
                }
            };
            this.b2 = r10;
            CallbackContextCarrier.captureAndSet(r10);
            r10.start();
            return;
        }
        CrashlyticsWrapper.log("no enough seckill tags");
        LinearLayout linearLayout3 = this.L1;
        if (linearLayout3 != null) {
            linearLayout3.setVisibility(8);
        }
        LJJJLL(c207526162n);
    }

    public final void LJJLI(int i, Paint paint) {
        boolean z;
        if (Build.VERSION.SDK_INT >= 28 && paint != null) {
            Typeface typeface = paint.getTypeface();
            Typeface typeface2 = paint.getTypeface();
            if (typeface2 != null && typeface2.getStyle() == 2) {
                z = true;
            } else {
                z = false;
            }
            paint.setTypeface(Typeface.create(typeface, i, z));
        }
    }

    public final void LJJJLZIJ(String str, Function1<? super EventMapBuilder, Unit> function1) {
        String str2;
        SimplePoiInfoStruct poiInfo;
        C207526162n c207526162nLIZJ;
        PoiSpuStruct poiSpuStructLJFF;
        int position = getPosition();
        Object obj = getDitoViewModel().z.get("enter_from");
        Map<String, String> mapLIZLLL = null;
        if (obj instanceof String) {
            str2 = (String) obj;
        } else {
            str2 = null;
        }
        C207526162n c207526162n = this.w;
        if (c207526162n != null && (poiSpuStructLJFF = c207526162n.LJFF()) != null) {
            poiInfo = poiSpuStructLJFF.getPoiInfo();
        } else {
            poiInfo = null;
        }
        EventMapBuilder eventMapBuilderLIZJ = C207521162i.LIZJ(position, str2, poiInfo, this.w, this.z, this.y, new ALambdaS926S0100000_42(this, BalanceExecutionNormalLow.ID), function1);
        C207521162i.LIZIZ(eventMapBuilderLIZJ, getDitoViewModel());
        C207521162i.LIZ(eventMapBuilderLIZJ, getDitoViewModel());
        Map<String, String> mapBuilder = eventMapBuilderLIZJ.builder();
        Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
        C943803fl model = getModel();
        if (model != null && (c207526162nLIZJ = model.LIZJ()) != null) {
            mapLIZLLL = c207526162nLIZJ.LIZLLL();
        }
        C207528162p.LIZ(mapBuilder, mapLIZLLL);
        C1002310c54.LIZJ(str, mapBuilder);
    }

    @Override // com.bytedance.ies.ugc.aweme.dito.core.BaseDitoView, android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int measuredWidth;
        int measuredWidth2;
        int measuredWidth3;
        super.onMeasure(i, i2);
        ConstraintLayout constraintLayout = this.H1;
        if (constraintLayout != null) {
            measuredWidth = constraintLayout.getMeasuredWidth();
        } else {
            measuredWidth = 0;
        }
        List<View> listListOf = CollectionsKt__CollectionsKt.listOf((Object[]) new View[]{this.S, this.T, this.U, this.W, this.H0, this.L0, this.P0, this.V0});
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listListOf, 10));
        for (View view : listListOf) {
            if (view != null) {
                ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                measuredWidth3 = view.getMeasuredWidth() + marginLayoutParams.getMarginStart() + marginLayoutParams.getMarginEnd();
            } else {
                measuredWidth3 = 0;
            }
            arrayList.add(Integer.valueOf(measuredWidth3));
        }
        int iSumOfInt = CollectionsKt___CollectionsKt.sumOfInt(arrayList);
        List listMutableListOf = CollectionsKt__CollectionsKt.mutableListOf(this.P0, this.L0, this.H0);
        while (measuredWidth < iSumOfInt && (!listMutableListOf.isEmpty())) {
            View view2 = (View) CollectionsKt__MutableCollectionsKt.removeFirst(listMutableListOf);
            if (view2 != null) {
                ViewGroup.LayoutParams layoutParams2 = view2.getLayoutParams();
                Intrinsics.checkNotNull(layoutParams2, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams2;
                measuredWidth2 = view2.getMeasuredWidth() + marginLayoutParams2.getMarginStart() + marginLayoutParams2.getMarginEnd();
            } else {
                measuredWidth2 = 0;
            }
            iSumOfInt -= measuredWidth2;
            if (view2 != null) {
                view2.setVisibility(8);
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v4, types: [X.1630] */
    public DitoPoiCollectGroupBuyCardV2(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.y = "collection_groupbuy";
        this.z = "groupon";
        this.A = "groupon";
        this.B = "click_collection_groupbuy";
        this.D = new InterfaceC1917860ztl() { // from class: X.1630
            @Override // X.InterfaceC1917860ztl
            public final void LIZ(View view, String viewId) {
                Intrinsics.checkNotNullParameter(view, "view");
                Intrinsics.checkNotNullParameter(viewId, "viewId");
                this.LIZ.LJJLIIIIJ();
                this.LIZ.LJJJZ();
            }
        };
        this.E = new ColorDrawable(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(context.getResources(), R.color.__res_0x7f060040));
        this.f8945J = new LinkedHashMap();
    }

    @Override // com.bytedance.ies.ugc.aweme.dito.baseview.RoundFrameLayout, X.InterfaceC1910530zhw
    public final void setRadius(int i, int i2, int i3, int i4) {
        super.setRadius(i, i2, i3, i4);
        this.F = i;
    }
}
