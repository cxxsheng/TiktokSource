package com.bytedance.locallife.aweme.groupon.bizmodule.toptools.view.entrance;

import X.C21620319cc;
import X.C547560LSt;
import X.C868503Ku;
import X.C976360bPD;
import X.C977820bRZ;
import X.C978180bS9;
import X.C978290bSK;
import X.C978470bSc;
import X.C978920bTL;
import X.C979050bTY;
import X.C979100bTd;
import X.C983970bbU;
import X.C984000bbX;
import X.C984050bbc;
import X.C987100bgX;
import X.C987200bgh;
import X.C988970bjY;
import X.C989620bkb;
import X.C996820bwD;
import X.InterfaceC973680bKt;
import X.InterfaceC987450bh6;
import X.InterfaceC988490bim;
import X.InterpolatorC300840Bjz;
import Y.ACListenerS40S0100000_2;
import Y.AUListenerS192S0100000_4;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.app.Application;
import android.content.Context;
import android.graphics.drawable.Animatable;
import android.net.Uri;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.dux.tools.DuxUnitExtensionKt;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.ugc.aweme.dito.utils.DimensUtilKt;
import com.bytedance.lighten.core.CircleOptions;
import com.bytedance.lighten.core.ImageInfo;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.ScaleType;
import com.bytedance.lighten.core.listener.DummyImageDisplayListener;
import com.bytedance.lighten.loader.SmartCircleImageView;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.locallife.aweme.groupon.basicmodule.task.trigger.TriggerType;
import com.bytedance.locallife.aweme.groupon.bizmodule.common.bubble.model.ElementGuideBubbleStruct;
import com.bytedance.locallife.aweme.groupon.bizmodule.common.bubble.model.GrouponRedDotStruct;
import com.bytedance.locallife.aweme.groupon.bizmodule.common.bubble.model.RedDotAnimationStruct;
import com.bytedance.locallife.aweme.groupon.bizmodule.diamond.DiamondPositionComponent;
import com.bytedance.locallife.aweme.groupon.bizmodule.search.searchbar.DefaultPoiSearchBarFlavorServiceImpl;
import com.bytedance.locallife.aweme.groupon.bizmodule.toptools.model.EntranceConfig;
import com.bytedance.locallife.aweme.groupon.bizmodule.toptools.model.EntranceStruct;
import com.bytedance.locallife.aweme.groupon.bizmodule.toptools.view.entrance.AbstractEntranceItem;
import com.bytedance.locallife.aweme.groupon.struct.FrequencyInfo;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.basic.experiment.GrouponCollectListLargeModeExp;
import com.ss.android.ugc.aweme.basic.monitor.NearbyBaseMonitorType;
import com.ss.android.ugc.aweme.basic.monitor.NearbyMonitorParameterType;
import com.ss.android.ugc.aweme.bizmodule.fullfeed.preload.NearbyFeedPreloadManager;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import com.ss.android.ugc.aweme.nearby.ImpressionData;
import com.ss.android.ugc.aweme.utils.ViewExtensionFunctionsKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import com.ss.ugc.aweme.large_font_mode_api.enums.FeedFontMode;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS854S0100000_23;
import kotlin.jvm.internal.ALambdaS888S0100000_4;
import kotlin.jvm.internal.ALambdaS903S0100000_19;
import kotlin.jvm.internal.ALambdaS907S0100000_23;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes17.dex */
public abstract class AbstractEntranceItem {
    public static final int LJIIZILJ = DimensUtilKt.LIZIZ(6);
    public final ViewGroup LIZ;
    public final Context LIZIZ;
    public final InterfaceC973680bKt LIZJ;
    public final ViewGroup LIZLLL;
    public final ViewGroup LJ;
    public final ViewGroup LJFF;
    public final ViewGroup LJI;
    public final DuxImageView LJII;
    public final TextView LJIIIIZZ;
    public final DuxImageView LJIIIZ;
    public final View LJIIJ;
    public final View LJIIJJI;
    public Animator LJIIL;
    public EntranceStruct LJIILIIL;
    public Boolean LJIILJJIL;
    public boolean LJIILL;
    public final Lazy LJIILLIIL;

    public abstract void LIZIZ(String str, boolean z);

    public abstract void LIZLLL(EntranceStruct entranceStruct);

    public abstract boolean LJFF(String str);

    public void LJI(boolean z) {
    }

    public abstract int LJII();

    public abstract View LJIIIIZZ(String str);

    public void LJIILLIIL(ElementGuideBubbleStruct bubble, boolean z) {
        Intrinsics.checkNotNullParameter(bubble, "bubble");
    }

    public abstract void LJIIZILJ(boolean z);

    public void LJIJJ(Integer num) {
    }

    public void LJIJI() {
        Animator animator = this.LJIIL;
        if (animator != null) {
            animator.cancel();
        }
    }

    public final C984000bbX LJIIIZ() {
        return (C984000bbX) this.LJIILLIIL.getValue();
    }

    public void LJIJ() {
        if (!LJIIIZ().Yk1()) {
            LJIILL();
        }
    }

    public void LIZ() {
        TextView textView;
        if (GrouponCollectListLargeModeExp.LIZ() && C21620319cc.LIZIZ.LJFF().getValue() > FeedFontMode.SCALE_100.getValue() && (textView = this.LJIIIIZZ) != null) {
            textView.setTextSize(1, 10.0f);
        }
    }

    public final void LJIIL() {
        GrouponRedDotStruct redDot;
        FrequencyInfo frequencyData;
        if (this.LJIILL) {
            EntranceStruct entranceStruct = this.LJIILIIL;
            if (entranceStruct != null) {
                redDot = entranceStruct.getRedDot();
                if (redDot != null) {
                    redDot.setDotHasClick(true);
                }
            } else {
                redDot = null;
            }
            DuxImageView duxImageView = this.LJII;
            if (duxImageView != null) {
                C996820bwD.LJFF(duxImageView);
            }
            TextView textView = this.LJIIIIZZ;
            if (textView != null) {
                C996820bwD.LJFF(textView);
            }
            DuxImageView duxImageView2 = this.LJIIIZ;
            if (duxImageView2 != null) {
                C996820bwD.LJFF(duxImageView2);
            }
            this.LJIILL = false;
            if (redDot != null && (frequencyData = redDot.getFrequencyData()) != null) {
                C984050bbc.LIZ(frequencyData, ImpressionData.Type.CLICK);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x005d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIILL() {
        /*
            r9 = this;
            com.bytedance.locallife.aweme.groupon.bizmodule.toptools.model.EntranceStruct r3 = r9.LJIILIIL
            if (r3 != 0) goto L5
            return
        L5:
            X.0bjY r1 = X.C988970bjY.LIZIZ
            X.0bKt r0 = r9.LIZJ
            X.0bb4 r2 = r1.LIZJ(r0)
            r1 = 0
            if (r2 == 0) goto L5d
            r0 = 68
            kotlin.jvm.internal.AFLambdaS381S0000000_23 r0 = kotlin.jvm.internal.AFLambdaS381S0000000_23.get$arr$(r0)
            kotlin.jvm.internal.AFLambdaS381S0000000_23 r0 = (kotlin.jvm.internal.AFLambdaS381S0000000_23) r0
            java.util.List r0 = r2.Se1(r0)
            if (r0 == 0) goto L5d
            java.lang.Object r2 = kotlin.collections.CollectionsKt.firstOrNull(r0)
            if (r2 == 0) goto L5d
            boolean r0 = r2 instanceof com.bytedance.locallife.aweme.groupon.bizmodule.feed.model.NearbyC2CardData
            if (r0 != 0) goto L29
            r2 = r1
        L29:
            com.bytedance.locallife.aweme.groupon.bizmodule.feed.model.NearbyC2CardData r2 = (com.bytedance.locallife.aweme.groupon.bizmodule.feed.model.NearbyC2CardData) r2
            if (r2 == 0) goto L5d
            com.bytedance.locallife.aweme.groupon.bizmodule.diamond.model.DiamondGuideTipVO r0 = r2.getDiamondGuideTipVO()
            if (r0 == 0) goto L5d
            com.bytedance.locallife.aweme.groupon.bizmodule.common.bubble.model.ElementGuideBubbleStruct r7 = r0.asElementGuideBubbleStruct()
        L37:
            X.0bKt r0 = r9.LIZJ
            com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType r4 = r0.getPageType()
            boolean r5 = r9.LJIILL
            X.0bbX r0 = r9.LJIIIZ()
            androidx.lifecycle.MutableLiveData<kotlin.Pair<com.bytedance.locallife.aweme.groupon.bizmodule.common.bubble.model.ElementGuideBubbleStruct, java.lang.Boolean>> r0 = r0.e
            java.lang.Object r0 = r0.getValue()
            kotlin.Pair r0 = (kotlin.Pair) r0
            if (r0 == 0) goto L53
            java.lang.Object r1 = r0.getSecond()
            java.lang.Boolean r1 = (java.lang.Boolean) r1
        L53:
            r0 = 0
            boolean r6 = X.C547560LSt.LIZLLL(r1, r0)
            r8 = 0
            X.C987120bgZ.LIZJ(r3, r4, r5, r6, r7, r8)
            return
        L5d:
            r7 = r1
            goto L37
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.locallife.aweme.groupon.bizmodule.toptools.view.entrance.AbstractEntranceItem.LJIILL():void");
    }

    public Pair LJIIJJI(C989620bkb refreshStruct) {
        Intrinsics.checkNotNullParameter(refreshStruct, "refreshStruct");
        return new Pair(Boolean.FALSE, refreshStruct);
    }

    public final void LJIILJJIL(String btmCD) {
        Boolean second;
        Intrinsics.checkNotNullParameter(btmCD, "btmCD");
        Pair<ElementGuideBubbleStruct, Boolean> value = LJIIIZ().e.getValue();
        ElementGuideBubbleStruct first = null;
        if (value != null) {
            second = value.getSecond();
        } else {
            second = null;
        }
        if (C547560LSt.LIZLLL(second, false) && value != null) {
            first = value.getFirst();
        }
        LJIILIIL(first, btmCD, "tool");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v12, types: [T, java.lang.Float] */
    public static void LJIJJLI(TextView textView) {
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = Float.valueOf(10.0f);
        }
        float fFloatValue = ((Number) callScope.getCallResult().value).floatValue();
        if (GrouponCollectListLargeModeExp.LIZ() && C21620319cc.LIZIZ.LJFF().getValue() > FeedFontMode.SCALE_100.getValue()) {
            fFloatValue = 12.0f;
        }
        if (textView != null) {
            textView.setTextSize(1, fFloatValue);
        }
    }

    public final void LJIL(C987200bgh c987200bgh) {
        Integer numValueOf;
        try {
            ViewGroup[] viewGroupArr = {this.LJFF, this.LJI};
            int i = 0;
            do {
                ViewGroup viewGroup = viewGroupArr[i];
                if (viewGroup != null) {
                    numValueOf = Integer.valueOf(viewGroup.getChildCount());
                } else {
                    numValueOf = null;
                }
                if (C547560LSt.LIZIZ(0, numValueOf) > 1 && viewGroup != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeViewAt(viewGroup, 1);
                }
                i++;
            } while (i < 2);
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.lo.aw.groupon.bi.top3.v.ent.abs110", "ucon4v", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
        for (View view : CollectionsKt__CollectionsKt.listOf((Object[]) new View[]{c987200bgh.LIZ, c987200bgh.LIZIZ})) {
            if (view != null) {
                view.setVisibility(0);
                view.setRotation(0.0f);
                if (view != null) {
                    view.setAlpha(1.0f);
                    view.setScaleX(1.0f);
                    view.setScaleY(1.0f);
                }
            }
        }
    }

    public void LJ(EntranceStruct data) {
        double d;
        int iLIZIZ;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        Intrinsics.checkNotNullParameter(data, "data");
        boolean z = false;
        if (data.getRedDot() != null && !C547560LSt.LIZLLL(Boolean.valueOf(data.getRedDot().getDotHasClick()), false)) {
            this.LJIILL = true;
            TextView textView = this.LJIIIIZZ;
            if (textView != null) {
                C996820bwD.LJI(textView);
            }
            String dotText = data.getRedDot().getDotText();
            if (dotText == null || dotText.length() == 0) {
                z = true;
            }
            if (z) {
                DuxImageView duxImageView = this.LJII;
                if (duxImageView != null) {
                    C996820bwD.LJI(duxImageView);
                }
                TextView textView2 = this.LJIIIIZZ;
                if (textView2 != null) {
                    C996820bwD.LJFF(textView2);
                }
                DuxImageView duxImageView2 = this.LJIIIZ;
                if (duxImageView2 != null) {
                    C996820bwD.LJFF(duxImageView2);
                }
                if (GrouponCollectListLargeModeExp.LIZ() && C21620319cc.LIZIZ.LJFF().getValue() > FeedFontMode.SCALE_100.getValue()) {
                    ViewExtensionFunctionsKt.setMargin(this.LJII, DimensUtilKt.LIZIZ(14), -1, -1, DimensUtilKt.LIZIZ(14));
                }
            } else {
                DuxImageView duxImageView3 = this.LJII;
                if (duxImageView3 != null) {
                    C996820bwD.LJFF(duxImageView3);
                }
                TextView textView3 = this.LJIIIIZZ;
                if (textView3 != null) {
                    C996820bwD.LJI(textView3);
                }
                DuxImageView duxImageView4 = this.LJIIIZ;
                if (duxImageView4 != null) {
                    C996820bwD.LJI(duxImageView4);
                }
                TextView textView4 = this.LJIIIIZZ;
                if (textView4 != null) {
                    textView4.setText(data.getRedDot().getDotText());
                }
                if (data.getRedDot().getDotText().length() < 3) {
                    d = 13.5d;
                } else {
                    d = 8.5d;
                }
                ViewExtensionFunctionsKt.setMargin(this.LJIIIIZZ, DimensUtilKt.LIZIZ(Double.valueOf(d)), -1, -1, -1);
                if (GrouponCollectListLargeModeExp.LIZ() && C21620319cc.LIZIZ.LJFF().getValue() > FeedFontMode.SCALE_100.getValue()) {
                    ViewExtensionFunctionsKt.setMargin(this.LJIIIIZZ, -1, -1, -1, DimensUtilKt.LIZIZ(Double.valueOf(7.5d)));
                }
            }
            FrequencyInfo frequencyData = data.getRedDot().getFrequencyData();
            if (frequencyData != null) {
                C984050bbc.LIZ(frequencyData, ImpressionData.Type.EXPOSE);
            }
            if (C547560LSt.LJFF(data.getRedDot().getDotText()).length() == 1) {
                iLIZIZ = DimensUtilKt.LIZIZ(4);
            } else {
                iLIZIZ = DimensUtilKt.LIZIZ(3);
            }
            View view = this.LJIIJ;
            ViewGroup.MarginLayoutParams marginLayoutParams2 = null;
            if (view != null) {
                ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                    marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                    if (marginLayoutParams != null) {
                        marginLayoutParams.setMarginStart(iLIZIZ);
                        marginLayoutParams.setMarginEnd(iLIZIZ);
                    }
                } else {
                    marginLayoutParams = null;
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, marginLayoutParams);
            }
            View view2 = this.LJIIJJI;
            if (view2 != null) {
                ViewGroup.LayoutParams layoutParams2 = view2.getLayoutParams();
                if ((layoutParams2 instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams2) != null) {
                    marginLayoutParams2.setMarginStart(iLIZIZ);
                    marginLayoutParams2.setMarginEnd(iLIZIZ);
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view2, marginLayoutParams2);
                return;
            }
            return;
        }
        DuxImageView duxImageView5 = this.LJII;
        if (duxImageView5 != null) {
            C996820bwD.LJFF(duxImageView5);
        }
        TextView textView5 = this.LJIIIIZZ;
        if (textView5 != null) {
            C996820bwD.LJFF(textView5);
        }
        DuxImageView duxImageView6 = this.LJIIIZ;
        if (duxImageView6 != null) {
            C996820bwD.LJFF(duxImageView6);
        }
        this.LJIILL = false;
    }

    public final void LIZJ(int i, EntranceStruct data) {
        boolean z;
        int i2;
        final DiamondPositionComponent diamondPositionComponentLj0;
        ViewGroup viewGroup;
        C977820bRZ c977820bRZYk1;
        C979100bTd c979100bTd;
        int paddingEnd;
        int paddingBottom;
        ViewGroup.LayoutParams layoutParams;
        int iLJFF;
        Intrinsics.checkNotNullParameter(data, "data");
        this.LJIILIIL = data;
        if (i == 0) {
            z = true;
        } else {
            z = false;
        }
        ViewGroup viewGroup2 = this.LIZLLL;
        if (viewGroup2 != null && (layoutParams = viewGroup2.getLayoutParams()) != null) {
            if (z) {
                iLJFF = DefaultPoiSearchBarFlavorServiceImpl.LJI().LIZ(this.LIZJ.getPageType());
            } else {
                iLJFF = DefaultPoiSearchBarFlavorServiceImpl.LJI().LJFF(this.LIZJ.getPageType());
            }
            layoutParams.width = iLJFF;
            ViewGroup viewGroup3 = this.LIZLLL;
            if (viewGroup3 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewGroup3, layoutParams);
            }
        }
        if (z) {
            i2 = LJIIZILJ;
        } else {
            i2 = 0;
        }
        ViewGroup viewGroup4 = this.LIZLLL;
        if (viewGroup4 != null) {
            int paddingTop = viewGroup4.getPaddingTop();
            ViewGroup viewGroup5 = this.LIZLLL;
            if (viewGroup5 != null) {
                paddingEnd = viewGroup5.getPaddingEnd();
            } else {
                paddingEnd = 0;
            }
            ViewGroup viewGroup6 = this.LIZLLL;
            if (viewGroup6 != null) {
                paddingBottom = viewGroup6.getPaddingBottom();
            } else {
                paddingBottom = 0;
            }
            viewGroup4.setPaddingRelative(i2, paddingTop, paddingEnd, paddingBottom);
        }
        LIZLLL(data);
        LJ(data);
        ElementGuideBubbleStruct bubble = data.getBubble();
        if (bubble != null) {
            bubble.setGuideElement("top_tools");
            C978180bS9 c978180bS9 = new C978180bS9();
            c978180bS9.LJIIJJI = bubble;
            TriggerType triggerType = TriggerType.Immediately;
            if (triggerType != null) {
                c978180bS9.LIZJ = triggerType;
            }
            C978290bSK c978290bSK = new C978290bSK(c978180bS9);
            NearbyPageType pageType = this.LIZJ.getPageType();
            Intrinsics.checkNotNullParameter(pageType, "pageType");
            C978470bSc c978470bSc = new C978470bSc("groupon_top_tool_bubble", NearbyBaseMonitorType.REPORT_TEA);
            Map mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("action", "trigger"));
            NearbyMonitorParameterType nearbyMonitorParameterType = NearbyMonitorParameterType.CATEGORY;
            c978470bSc.LIZLLL(mapMutableMapOf, nearbyMonitorParameterType);
            c978470bSc.LIZLLL(C983970bbU.LIZ(pageType, bubble), nearbyMonitorParameterType);
            c978470bSc.report();
            if (C978920bTL.LIZJ(this.LIZJ.getFragment())) {
                C979050bTY c979050bTYLIZ = C976360bPD.LIZ(this.LIZJ.getFragment());
                if (c979050bTYLIZ != null && (c979100bTd = (c977820bRZYk1 = c979050bTYLIZ.Yk1(c978290bSK)).LIZ) != null) {
                    c979100bTd.LIZ(c977820bRZYk1.LIZIZ);
                }
            } else {
                C983970bbU.LJFF(this.LIZJ.getPageType(), bubble, "fragment_invalid");
            }
        }
        InterfaceC988490bim interfaceC988490bimLIZ = C988970bjY.LIZIZ.LIZ(this.LIZJ);
        if (interfaceC988490bimLIZ != null && (diamondPositionComponentLj0 = interfaceC988490bimLIZ.lj0()) != null && (viewGroup = this.LIZLLL) != null) {
            TimonTransmit.android_view_View_postDelayed(viewGroup, new Runnable() { // from class: X.0bgf
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    String showName;
                    DiamondPositionComponent diamondPositionComponent = diamondPositionComponentLj0;
                    EntranceStruct entranceStruct = this.LJIILIIL;
                    if (entranceStruct != null) {
                        showName = entranceStruct.getShowName();
                    } else {
                        showName = null;
                    }
                    if (showName == null) {
                        showName = "";
                    }
                    diamondPositionComponent.getClass();
                    Iterator<InterfaceC987220bgj> it = diamondPositionComponent.LIZJ.iterator();
                    while (it.hasNext()) {
                        it.next().LIZ(showName);
                    }
                }
            }, 100L);
        }
        if (!LJIIIZ().Yk1()) {
            LJIILL();
        }
    }

    public final void LJIILIIL(final ElementGuideBubbleStruct elementGuideBubbleStruct, final String btmCD, final String action) {
        Intrinsics.checkNotNullParameter(btmCD, "btmCD");
        Intrinsics.checkNotNullParameter(action, "action");
        final EntranceStruct entranceStruct = this.LJIILIIL;
        if (entranceStruct == null) {
            return;
        }
        final NearbyPageType pageType = this.LIZJ.getPageType();
        final boolean z = this.LJIILL;
        Intrinsics.checkNotNullParameter(pageType, "pageType");
        Schedulers.io().scheduleDirect(new Runnable() { // from class: X.0bge
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C1B2O fragment;
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                EntranceStruct entranceStruct2 = entranceStruct;
                NearbyPageType nearbyPageType = pageType;
                boolean z2 = z;
                ElementGuideBubbleStruct elementGuideBubbleStruct2 = elementGuideBubbleStruct;
                String str = action;
                C987120bgZ.LIZ(eventMapBuilderNewBuilder, entranceStruct2, nearbyPageType, z2, elementGuideBubbleStruct2);
                eventMapBuilderNewBuilder.appendParam("tool_action_type", str);
                Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
                InterfaceC983780bbB interfaceC983780bbBLIZ = C981170bWy.LIZ(pageType);
                if (interfaceC983780bbBLIZ != null && (fragment = interfaceC983780bbBLIZ.getFragment()) != null) {
                    Intrinsics.checkNotNull(mapBuilder);
                    C1008860cFd.LJIILLIIL(fragment, "fresh_transformer_click", btmCD, mapBuilder);
                }
            }
        });
    }

    public AbstractEntranceItem(Context context, ViewGroup container, InterfaceC973680bKt pageContext) throws Throwable {
        ViewGroup viewGroup;
        ViewGroup viewGroup2;
        ViewGroup viewGroup3;
        ViewGroup viewGroup4;
        DuxImageView duxImageView;
        TextView textView;
        DuxImageView duxImageView2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        MutableLiveData<Pair<Boolean, Integer>> mutableLiveDataLJIIIIZZ;
        MutableLiveData<String> mutableLiveDataLJII;
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(pageContext, "pageContext");
        this.LIZ = container;
        this.LIZIZ = context;
        this.LIZJ = pageContext;
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(context);
        DefaultPoiSearchBarFlavorServiceImpl.LJI().LJ(pageContext.getPageType());
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(layoutInflaterFrom, R.layout.__res_0x7f0d26ea, null, false);
        if ((viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate instanceof ViewGroup) && (viewGroup = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate) != null) {
            ViewGroup.LayoutParams layoutParams = viewGroup.getLayoutParams();
            layoutParams = layoutParams == null ? new ViewGroup.LayoutParams(DefaultPoiSearchBarFlavorServiceImpl.LJI().LJFF(pageContext.getPageType()), DefaultPoiSearchBarFlavorServiceImpl.LJI().LIZLLL(pageContext.getPageType())) : layoutParams;
            layoutParams.width = DefaultPoiSearchBarFlavorServiceImpl.LJI().LJFF(pageContext.getPageType());
            layoutParams.height = DefaultPoiSearchBarFlavorServiceImpl.LJI().LIZLLL(pageContext.getPageType());
            container.addView(viewGroup, layoutParams);
        } else {
            viewGroup = null;
        }
        this.LIZLLL = viewGroup;
        if (viewGroup != null) {
            viewGroup2 = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.dn6);
        } else {
            viewGroup2 = null;
        }
        this.LJ = viewGroup2;
        if (viewGroup != null) {
            viewGroup3 = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.k1y);
        } else {
            viewGroup3 = null;
        }
        this.LJFF = viewGroup3;
        if (viewGroup != null) {
            viewGroup4 = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.i8h);
        } else {
            viewGroup4 = null;
        }
        this.LJI = viewGroup4;
        if (viewGroup != null) {
            duxImageView = (DuxImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.nff);
        } else {
            duxImageView = null;
        }
        this.LJII = duxImageView;
        if (viewGroup != null) {
            textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id._24r_res_0x7f0abce3);
        } else {
            textView = null;
        }
        this.LJIIIIZZ = textView;
        if (viewGroup != null) {
            duxImageView2 = (DuxImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.nfg);
        } else {
            duxImageView2 = null;
        }
        this.LJIIIZ = duxImageView2;
        if (viewGroup != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.yqg);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
        }
        this.LJIIJ = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        this.LJIIJJI = viewGroup != null ? GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.yp__res_0x7f0aa15b) : null;
        this.LJIILLIIL = LazyKt__LazyJVMKt.lazy(new ALambdaS854S0100000_23(this, 88));
        if (viewGroup != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewGroup, new ACListenerS40S0100000_2(this, 1143));
        }
        try {
            InterfaceC987450bh6 interfaceC987450bh6LJ = pageContext.LJ();
            if (interfaceC987450bh6LJ != null && (mutableLiveDataLJII = interfaceC987450bh6LJ.LJII()) != null) {
                mutableLiveDataLJII.observe(pageContext.getLifecycleOwner(), new C868503Ku(new ALambdaS907S0100000_23(this, 97)));
            }
            LJIIIZ().d.observe(pageContext.getFragment(), new C868503Ku(new ALambdaS888S0100000_4(this, 101)));
            LJIIIZ().e.observe(pageContext.getLifecycleOwner(), new C868503Ku(new ALambdaS907S0100000_23(this, 98)));
            LJIIIZ().f.observe(pageContext.getLifecycleOwner(), new C868503Ku(new ALambdaS907S0100000_23(this, 99)));
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.lo.aw.groupon.bi.top3.v.ent.abs110", "<i", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
        InterfaceC987450bh6 interfaceC987450bh6LJ2 = this.LIZJ.LJ();
        if (interfaceC987450bh6LJ2 != null && (mutableLiveDataLJIIIIZZ = interfaceC987450bh6LJ2.LJIIIIZZ()) != null) {
            mutableLiveDataLJIIIIZZ.observe(this.LIZJ.getFragment(), new C868503Ku(new ALambdaS903S0100000_19(this, 62)));
        }
    }

    public final void LJIIJ(List<EntranceConfig> list, final RedDotAnimationStruct config, final C987200bgh from) {
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(from, "from");
        View view = from.LIZ;
        View view2 = from.LIZIZ;
        if (view != null && view2 != null) {
            List<View> list2 = from.LIZJ;
            SmartCircleImageView smartCircleImageView = new SmartCircleImageView(ApplicationHolder.getApplication());
            smartCircleImageView.setPlaceholderImage(R.drawable.__res_0x7f0849dc);
            smartCircleImageView.setActualImageScaleType(ScaleType.FIT_XY);
            smartCircleImageView.setAlpha(0.0f);
            smartCircleImageView.setVisibility(4);
            Pair pair = new Pair(smartCircleImageView, new ViewGroup.LayoutParams(-1, -1));
            Application application = ApplicationHolder.getApplication();
            Intrinsics.checkNotNullExpressionValue(application, "getApplication(...)");
            DuxTextView duxTextView = new DuxTextView(application, null, 0);
            LJIJJLI(duxTextView);
            duxTextView.setMaxLines(1);
            duxTextView.setEllipsize(TextUtils.TruncateAt.END);
            duxTextView.setAlpha(0.0f);
            duxTextView.setVisibility(4);
            Pair pair2 = new Pair(duxTextView, new ViewGroup.LayoutParams(-2, -2));
            SmartImageView smartImageView = (SmartImageView) pair.getFirst();
            final TextView textView = (TextView) pair2.getFirst();
            final EntranceConfig entranceConfigLIZ = C987100bgX.LIZ(list, this.LIZJ.LJ());
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view2, "alpha", 1.0f, 0.0f);
            ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(view, "alpha", 1.0f, 0.0f);
            ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(view, "scaleX", 1.0f, 0.0f);
            ObjectAnimator objectAnimatorOfFloat4 = ObjectAnimator.ofFloat(view, "scaleY", 1.0f, 0.0f);
            AnimatorSet animatorSet = new AnimatorSet();
            animatorSet.playTogether(objectAnimatorOfFloat3, objectAnimatorOfFloat4);
            ArrayList arrayList = new ArrayList();
            if (list2 != null) {
                for (View view3 : list2) {
                    if (view3 != null) {
                        view3.setPivotX(0.0f);
                        view3.setPivotY(view3.getHeight());
                        ObjectAnimator objectAnimatorOfFloat5 = ObjectAnimator.ofFloat(view3, "alpha", 1.0f, 0.0f);
                        ObjectAnimator objectAnimatorOfFloat6 = ObjectAnimator.ofFloat(view3, "scaleX", 1.0f, 0.0f);
                        ObjectAnimator objectAnimatorOfFloat7 = ObjectAnimator.ofFloat(view3, "scaleY", 1.0f, 0.0f);
                        Intrinsics.checkNotNull(objectAnimatorOfFloat5);
                        arrayList.add(objectAnimatorOfFloat5);
                        Intrinsics.checkNotNull(objectAnimatorOfFloat6);
                        arrayList.add(objectAnimatorOfFloat6);
                        Intrinsics.checkNotNull(objectAnimatorOfFloat7);
                        arrayList.add(objectAnimatorOfFloat7);
                    }
                }
            }
            ObjectAnimator objectAnimatorOfFloat8 = ObjectAnimator.ofFloat(smartImageView, "alpha", 0.0f, 1.0f);
            ObjectAnimator objectAnimatorOfFloat9 = ObjectAnimator.ofFloat(textView, "alpha", 0.0f, 1.0f);
            ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(DuxUnitExtensionKt.dp2px(16), DuxUnitExtensionKt.dp2px(22));
            valueAnimatorOfInt.addUpdateListener(new AUListenerS192S0100000_4(this, 27));
            ObjectAnimator objectAnimatorOfFloat10 = ObjectAnimator.ofFloat(textView, "scaleX", 0.8f, 1.1f);
            ObjectAnimator objectAnimatorOfFloat11 = ObjectAnimator.ofFloat(textView, "scaleY", 0.8f, 1.1f);
            AnimatorSet animatorSet2 = new AnimatorSet();
            animatorSet2.playTogether(valueAnimatorOfInt, objectAnimatorOfFloat10, objectAnimatorOfFloat11);
            ValueAnimator valueAnimatorOfInt2 = ValueAnimator.ofInt(DuxUnitExtensionKt.dp2px(22), DuxUnitExtensionKt.dp2px(20));
            valueAnimatorOfInt2.addUpdateListener(new AUListenerS192S0100000_4(this, 28));
            ObjectAnimator objectAnimatorOfFloat12 = ObjectAnimator.ofFloat(textView, "scaleX", 1.1f, 1.0f);
            ObjectAnimator objectAnimatorOfFloat13 = ObjectAnimator.ofFloat(textView, "scaleY", 1.1f, 1.0f);
            AnimatorSet animatorSet3 = new AnimatorSet();
            animatorSet3.playTogether(valueAnimatorOfInt2, objectAnimatorOfFloat12, objectAnimatorOfFloat13);
            animatorSet3.setDuration(200L);
            animatorSet3.setStartDelay(400L);
            animatorSet3.setInterpolator(new InterpolatorC300840Bjz(0.33f, 0.0f, 0.67f, 0.98f));
            List listMutableListOf = CollectionsKt__CollectionsKt.mutableListOf(objectAnimatorOfFloat2, objectAnimatorOfFloat);
            listMutableListOf.add(animatorSet);
            if (!arrayList.isEmpty()) {
                listMutableListOf.addAll(arrayList);
            }
            AnimatorSet animatorSet4 = new AnimatorSet();
            if (!(listMutableListOf instanceof Collection)) {
                listMutableListOf = null;
            }
            animatorSet4.playTogether(listMutableListOf);
            animatorSet4.setDuration(200L);
            animatorSet4.setInterpolator(new InterpolatorC300840Bjz(0.33f, 0.0f, 0.83f, 0.83f));
            List listMutableListOf2 = CollectionsKt__CollectionsKt.mutableListOf(objectAnimatorOfFloat8, objectAnimatorOfFloat9);
            listMutableListOf2.add(animatorSet2);
            AnimatorSet animatorSet5 = new AnimatorSet();
            if (!(listMutableListOf2 instanceof Collection)) {
                listMutableListOf2 = null;
            }
            animatorSet5.playTogether(listMutableListOf2);
            animatorSet5.setDuration(200L);
            animatorSet5.setStartDelay(200L);
            animatorSet5.setInterpolator(new InterpolatorC300840Bjz(0.17f, 0.17f, 0.67f, 1.0f));
            AnimatorSet animatorSet6 = new AnimatorSet();
            animatorSet6.playSequentially(animatorSet4, animatorSet5, animatorSet3);
            ObjectAnimator objectAnimatorOfFloat14 = ObjectAnimator.ofFloat(smartImageView, "alpha", 1.0f, 0.0f);
            ObjectAnimator objectAnimatorOfFloat15 = ObjectAnimator.ofFloat(textView, "alpha", 1.0f, 0.0f);
            ObjectAnimator objectAnimatorOfFloat16 = ObjectAnimator.ofFloat(smartImageView, "scaleX", 1.0f, 0.8f);
            ObjectAnimator objectAnimatorOfFloat17 = ObjectAnimator.ofFloat(smartImageView, "scaleY", 1.0f, 0.8f);
            AnimatorSet animatorSet7 = new AnimatorSet();
            animatorSet7.playTogether(objectAnimatorOfFloat16, objectAnimatorOfFloat17);
            List listMutableListOf3 = CollectionsKt__CollectionsKt.mutableListOf(objectAnimatorOfFloat14, objectAnimatorOfFloat15);
            listMutableListOf3.add(animatorSet7);
            AnimatorSet animatorSet8 = new AnimatorSet();
            if (!(listMutableListOf3 instanceof Collection)) {
                listMutableListOf3 = null;
            }
            animatorSet8.playTogether(listMutableListOf3);
            animatorSet8.setDuration(200L);
            animatorSet8.setInterpolator(new InterpolatorC300840Bjz(0.33f, 0.0f, 0.83f, 0.83f));
            ObjectAnimator objectAnimatorOfFloat18 = ObjectAnimator.ofFloat(view2, "alpha", 0.0f, 1.0f);
            ObjectAnimator objectAnimatorOfFloat19 = ObjectAnimator.ofFloat(view, "alpha", 0.0f, 1.0f);
            ObjectAnimator objectAnimatorOfFloat20 = ObjectAnimator.ofFloat(view, "scaleX", 0.8f, 1.0f);
            ObjectAnimator objectAnimatorOfFloat21 = ObjectAnimator.ofFloat(view, "scaleY", 0.8f, 1.0f);
            AnimatorSet animatorSet9 = new AnimatorSet();
            animatorSet9.playTogether(objectAnimatorOfFloat20, objectAnimatorOfFloat21);
            ArrayList arrayList2 = new ArrayList();
            if (list2 != null) {
                for (View view4 : list2) {
                    if (view4 != null) {
                        view4.setPivotX(0.0f);
                        view4.setPivotY(view4.getHeight());
                        ObjectAnimator objectAnimatorOfFloat22 = ObjectAnimator.ofFloat(view4, "alpha", 0.0f, 1.0f);
                        ObjectAnimator objectAnimatorOfFloat23 = ObjectAnimator.ofFloat(view4, "scaleX", 0.8f, 1.0f);
                        ObjectAnimator objectAnimatorOfFloat24 = ObjectAnimator.ofFloat(view4, "scaleY", 0.8f, 1.0f);
                        Intrinsics.checkNotNull(objectAnimatorOfFloat22);
                        arrayList2.add(objectAnimatorOfFloat22);
                        Intrinsics.checkNotNull(objectAnimatorOfFloat23);
                        arrayList2.add(objectAnimatorOfFloat23);
                        Intrinsics.checkNotNull(objectAnimatorOfFloat24);
                        arrayList2.add(objectAnimatorOfFloat24);
                    }
                }
            }
            List listMutableListOf4 = CollectionsKt__CollectionsKt.mutableListOf(objectAnimatorOfFloat19, objectAnimatorOfFloat18);
            listMutableListOf4.add(animatorSet9);
            if (!arrayList2.isEmpty()) {
                listMutableListOf4.addAll(arrayList2);
            }
            AnimatorSet animatorSet10 = new AnimatorSet();
            if (!(listMutableListOf4 instanceof Collection)) {
                listMutableListOf4 = null;
            }
            animatorSet10.playTogether(listMutableListOf4);
            animatorSet10.setDuration(200L);
            animatorSet10.setStartDelay(200L);
            animatorSet10.setInterpolator(new InterpolatorC300840Bjz(0.17f, 0.17f, 0.67f, 1.0f));
            AnimatorSet animatorSet11 = new AnimatorSet();
            animatorSet11.playSequentially(animatorSet8, animatorSet10);
            animatorSet11.setStartDelay(config.getLiveSeconds() * 1000);
            final AnimatorSet animatorSet12 = new AnimatorSet();
            animatorSet12.playSequentially(animatorSet6, animatorSet11);
            TimonTransmit.android_animation_Animator_addListener(animatorSet12, new AnimatorListenerAdapter() { // from class: X.0bgg
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationStart(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationCancel(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    onAnimationEnd(animation, false);
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animation, boolean z) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    this.a.LJIL(from);
                }
            });
            UrlModel image = config.getImage();
            if (image != null) {
                LJIL(from);
                ViewGroup viewGroup = this.LJFF;
                if (viewGroup != null) {
                    viewGroup.addView(smartImageView, (ViewGroup.LayoutParams) pair.getSecond());
                }
                ViewGroup viewGroup2 = this.LJI;
                if (viewGroup2 != null) {
                    viewGroup2.addView(textView, (ViewGroup.LayoutParams) pair2.getSecond());
                }
                C996820bwD.LJI(smartImageView);
                C996820bwD.LJI(textView);
                NearbyFeedPreloadManager nearbyFeedPreloadManager = NearbyFeedPreloadManager.a;
                LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(NearbyFeedPreloadManager.LJIIIIZZ(image));
                lightenImageRequestBuilderLoad.with(this.LIZIZ);
                lightenImageRequestBuilderLoad.actualImageScaleType(ScaleType.FIT_XY);
                CircleOptions.Builder builderNewBuilder = CircleOptions.newBuilder();
                builderNewBuilder.cornersRadius(DuxUnitExtensionKt.dp2px(4.0f));
                lightenImageRequestBuilderLoad.circle(builderNewBuilder.build());
                lightenImageRequestBuilderLoad.into(smartImageView);
                lightenImageRequestBuilderLoad.display(new DummyImageDisplayListener() { // from class: X.0bgb
                    @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
                    public final void onFailed(Uri uri, View view5, Throwable th) {
                    }

                    @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
                    public final void onComplete(Uri uri, View view5, ImageInfo imageInfo, Animatable animatable) {
                        Boolean boolValueOf;
                        String textColor;
                        Integer numLIZLLL;
                        int iIntValue;
                        Integer titleWeight;
                        Animator animator;
                        Animator animator2 = this.LIZIZ.LJIIL;
                        if (animator2 != null) {
                            boolValueOf = Boolean.valueOf(animator2.isStarted());
                        } else {
                            boolValueOf = null;
                        }
                        if (C547560LSt.LIZLLL(boolValueOf, false) && (animator = this.LIZIZ.LJIIL) != null) {
                            animator.cancel();
                        }
                        this.LIZIZ.LJIIL = animatorSet12;
                        EntranceConfig entranceConfig = entranceConfigLIZ;
                        if (entranceConfig != null && (textColor = entranceConfig.getTextColor()) != null && (numLIZLLL = C1002920c63.LIZLLL(textColor, "#161823BF")) != null) {
                            TextView textView2 = textView;
                            RedDotAnimationStruct redDotAnimationStruct = config;
                            AbstractEntranceItem abstractEntranceItem = this.LIZIZ;
                            textView2.setTextColor(numLIZLLL.intValue());
                            textView2.setText(redDotAnimationStruct.getTitle());
                            EntranceStruct entranceStruct = abstractEntranceItem.LJIILIIL;
                            if (entranceStruct != null && (titleWeight = entranceStruct.getTitleWeight()) != null) {
                                iIntValue = titleWeight.intValue();
                            } else {
                                iIntValue = 400;
                            }
                            C044V.LIZ(iIntValue, textView2);
                        }
                        ViewGroup viewGroup3 = this.LIZIZ.LJ;
                        if (viewGroup3 != null) {
                            final AnimatorSet animatorSet13 = animatorSet12;
                            TimonTransmit.android_view_View_postDelayed(viewGroup3, new Runnable() { // from class: X.0bgi
                                public CallbackRunnable _d_p;

                                @Override // java.lang.Runnable
                                public final void run() {
                                    animatorSet13.start();
                                }
                            }, 1000L);
                        }
                    }
                });
            }
        }
    }
}
