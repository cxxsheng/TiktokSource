package com.ss.android.ugc.aweme.pad_impl.channel.common.section.genre.multi_row;

import X.C0XNL;
import X.C109M;
import X.C109X;
import X.C10A1;
import X.C10AE;
import X.C10AF;
import X.C10CH;
import X.C10CJ;
import X.C10CQ;
import X.C1214150hak;
import X.C192407109a;
import X.C192411109e;
import X.C19244910Aq;
import X.C815570VsG;
import Y.ACListenerS57S0100000_20;
import Y.AContinuationS683S0100000_38;
import android.content.Context;
import android.content.res.ColorStateList;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.button.DuxButton;
import com.bytedance.dux.drawable.RotatingDrawable;
import com.bytedance.dux.window.DuxWindowAdaptManager;
import com.bytedance.dux.window.bean.BreakPointClass;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.aweme.pad_impl.channel.common.config.PadChannelSectionHeaderType;
import com.ss.android.ugc.aweme.pad_impl.channel.common.section.PadChannelSectionType;
import com.ss.android.ugc.aweme.pad_impl.channel.common.section.base.BasePadChannelSection;
import com.ss.android.ugc.aweme.pad_impl.channel.widget.PadBaseGridLayoutManager;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS869S0100000_38;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes33.dex */
public class PadChannelMultiRowGridSection extends BasePadChannelSection {
    public final PadChannelSectionType B;
    public C10A1 C;
    public String D;
    public RecyclerView E;
    public C10CQ F;
    public final Lazy G;
    public final Lazy H;
    public final Lazy I;

    @Override // com.ss.android.ugc.aweme.pad_impl.channel.common.section.base.BasePadChannelSection
    public int getResId() {
        return R.layout.__res_0x7f0d204f;
    }

    public final RecyclerView getMCardContainer() {
        return this.E;
    }

    public final C10A1 getMGridAdaptItemDecoration() {
        return this.C;
    }

    @Override // com.ss.android.ugc.aweme.pad_impl.channel.common.section.base.BasePadChannelSection
    public PadChannelSectionType getSectionType() {
        return this.B;
    }

    private final ConstraintLayout getHeaderContainer() {
        return (ConstraintLayout) this.H.getValue();
    }

    private final DuxButton getLoadingAnimation() {
        return (DuxButton) this.I.getValue();
    }

    private final DmtTextView getTitle() {
        return (DmtTextView) this.G.getValue();
    }

    public final void LJIILJJIL() {
        int i;
        int i2;
        Map<PadChannelSectionHeaderType, Integer> map = C10AF.LIZ;
        C10CJ pageKey = getMPageKey();
        C10CJ mFromPage = getMFromPage();
        Intrinsics.checkNotNullParameter(pageKey, "pageKey");
        if (C10CH.LIZIZ(pageKey, mFromPage)) {
            i = R.id.sui;
        } else {
            i = R.id.suh;
        }
        ImageView imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, i);
        C10CJ pageKey2 = getMPageKey();
        C10CJ mFromPage2 = getMFromPage();
        Intrinsics.checkNotNullParameter(pageKey2, "pageKey");
        if (C10CH.LIZIZ(pageKey2, mFromPage2)) {
            i2 = R.id.suk;
        } else {
            i2 = R.id.suj;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, i2);
        imageView.setVisibility(0);
        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(0);
        DuxButton loadingAnimation = getLoadingAnimation();
        RotatingDrawable rotatingDrawable = new RotatingDrawable(ContextCompat.getDrawable(loadingAnimation.getContext(), R.drawable.__res_0x7f0816c3));
        rotatingDrawable.stop();
        loadingAnimation.setIcon(rotatingDrawable);
        loadingAnimation.setVisibility(8);
    }

    public final void LJIILL() {
        int i;
        int i2;
        Map<PadChannelSectionHeaderType, Integer> map = C10AF.LIZ;
        C10CJ pageKey = getMPageKey();
        C10CJ mFromPage = getMFromPage();
        Intrinsics.checkNotNullParameter(pageKey, "pageKey");
        if (C10CH.LIZIZ(pageKey, mFromPage)) {
            i = R.id.sui;
        } else {
            i = R.id.suh;
        }
        ImageView imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, i);
        C10CJ pageKey2 = getMPageKey();
        C10CJ mFromPage2 = getMFromPage();
        Intrinsics.checkNotNullParameter(pageKey2, "pageKey");
        if (C10CH.LIZIZ(pageKey2, mFromPage2)) {
            i2 = R.id.suk;
        } else {
            i2 = R.id.suj;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, i2);
        imageView.setVisibility(8);
        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(8);
        DuxButton loadingAnimation = getLoadingAnimation();
        loadingAnimation.setVisibility(0);
        RotatingDrawable rotatingDrawable = new RotatingDrawable(ContextCompat.getDrawable(loadingAnimation.getContext(), R.drawable.__res_0x7f0816c3));
        rotatingDrawable.start();
        loadingAnimation.setIcon(rotatingDrawable);
        Task.delay(PageSessionHandleDelay.DEFAULT).continueWith(new AContinuationS683S0100000_38(this, 3));
    }

    @Override // com.ss.android.ugc.aweme.pad_impl.channel.common.section.base.BasePadChannelSection
    public final void LIZJ() {
        int iRoundToInt;
        float f;
        int iRoundToInt2;
        C10A1 c10a1;
        if (this.E != null && (c10a1 = this.C) != null) {
            LJIILLIIL(c10a1);
        }
        RecyclerView recyclerView = this.E;
        if (recyclerView != null) {
            C1214150hak.LJIIIIZZ(recyclerView, 0);
            List<C10CJ> list = C10CH.LIZ;
            if (C10CH.LIZJ(getMPageKey())) {
                iRoundToInt2 = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 12, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            } else {
                iRoundToInt2 = 0;
            }
            C1214150hak.LJFF(recyclerView, iRoundToInt2);
            C1214150hak.LJI(recyclerView, 0);
            C1214150hak.LJII(recyclerView, 0);
        }
        DuxWindowAdaptManager.INSTANCE.getClass();
        BreakPointClass breakPointClassLJIIIZ = DuxWindowAdaptManager.LJIIIZ();
        C109M c109mLJIILIIL = LJIILIIL(breakPointClassLJIIIZ);
        if (c109mLJIILIIL != null) {
            int iMax = Math.max(breakPointClassLJIIIZ.LIZIZ.LIZ / c109mLJIILIIL.LIZIZ(), 1);
            if (recyclerView != null) {
                String str = getMPageKey().LIZ;
                Context context = recyclerView.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                recyclerView.setLayoutManager(new PadBaseGridLayoutManager(context, iMax, false, str));
                C10A1 c10a12 = this.C;
                if (c10a12 != null) {
                    LJIILLIIL(c10a12);
                }
                C815570VsG c815570VsG = breakPointClassLJIIIZ.LIZIZ;
                C10A1 c10a13 = new C10A1(iMax, c815570VsG.LIZJ, c815570VsG.LIZIZ);
                RecyclerView recyclerView2 = this.E;
                if (recyclerView2 != null) {
                    if (!recyclerView2.isComputingLayout() && recyclerView2.getScrollState() == 0) {
                        recyclerView2.addItemDecoration(c10a13);
                    } else {
                        C109X.LIZIZ("PadChannelMultiRowSection", "recyclerView is computing layout or scrolling do not addItemDecor");
                    }
                }
                this.C = c10a13;
            }
            DmtTextView title = getTitle();
            if (title != null) {
                List<C10CJ> list2 = C10CH.LIZ;
                if (C10CH.LIZJ(getMPageKey())) {
                    f = C192407109a.LIZLLL(breakPointClassLJIIIZ).LIZ;
                } else {
                    f = C192411109e.LIZ(breakPointClassLJIIIZ).LIZ;
                }
                title.setTextSize(f);
            }
            ConstraintLayout headerContainer = getHeaderContainer();
            if (headerContainer != null) {
                int i = breakPointClassLJIIIZ.LIZIZ.LIZJ;
                float f2 = 16;
                int iRoundToInt3 = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                List<C10CJ> list3 = C10CH.LIZ;
                if (C10CH.LIZJ(getMPageKey())) {
                    iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 12, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                } else {
                    iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                }
                headerContainer.setPadding(i, iRoundToInt3, i, iRoundToInt);
            }
        }
    }

    public final void setMCardContainer(RecyclerView recyclerView) {
        this.E = recyclerView;
    }

    public final void setMGridAdaptItemDecoration(C10A1 c10a1) {
        this.C = c10a1;
    }

    public void setMoreHeaderFunc(View container) {
        Intrinsics.checkNotNullParameter(container, "container");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this, new View.OnClickListener() { // from class: X.10A5
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) throws UnsupportedEncodingException {
                ViewEventTracker.onViewClick(view);
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    LIZ(this, view);
                } else {
                    OperateMonitor.onClick(view, C10A5.class.getName());
                    LIZ(this, view);
                }
            }

            /* JADX WARN: Removed duplicated region for block: B:30:0x008d  */
            /* JADX WARN: Removed duplicated region for block: B:45:0x00d9  */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public static void LIZ(X.C10A5 r13, android.view.View r14) throws java.io.UnsupportedEncodingException {
                /*
                    Method dump skipped, instructions count: 463
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C10A5.LIZ(X.10A5, android.view.View):void");
            }
        });
    }

    public C109M LJIILIIL(BreakPointClass windowSizeClass) {
        Intrinsics.checkNotNullParameter(windowSizeClass, "windowSizeClass");
        List<C10CJ> list = C10CH.LIZ;
        if (C10CH.LIZJ(getMPageKey())) {
            return C192407109a.LIZ(windowSizeClass);
        }
        return null;
    }

    public final void LJIILLIIL(C10A1 c10a1) {
        RecyclerView recyclerView = this.E;
        if (recyclerView != null) {
            if (!recyclerView.isComputingLayout() && recyclerView.getScrollState() == 0) {
                recyclerView.removeItemDecoration(c10a1);
            } else {
                C109X.LIZIZ("PadChannelMultiRowSection", "recyclerView is computing layout or scrolling do not removeItemDecor");
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.pad_impl.channel.common.section.base.BasePadChannelSection
    public void setTopPadding(int i) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.st__res_0x7f0a7c25);
        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setPadding(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getPaddingLeft(), i, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getPaddingRight(), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getPaddingBottom());
    }

    private final void setRefreshHeaderFunc(View view) {
        List<C10CJ> list = C10CH.LIZ;
        if (C10CH.LIZJ(getMPageKey())) {
            getLoadingAnimation().setIconTint(ColorStateList.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), getColorConfig().LIZ)));
        }
        getLoadingAnimation().setVisibility(8);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this, new ACListenerS57S0100000_20(this, 136));
    }

    @Override // com.ss.android.ugc.aweme.pad_impl.channel.common.section.base.BasePadChannelSection
    public final void LJIIIIZZ(BreakPointClass windowSizeClass) {
        RecyclerView.Adapter adapter;
        Intrinsics.checkNotNullParameter(windowSizeClass, "windowSizeClass");
        LIZJ();
        RecyclerView recyclerView = this.E;
        if (recyclerView != null && (adapter = recyclerView.getAdapter()) != null) {
            if (adapter instanceof C10AE) {
                ((C10AE) adapter).f3878m = LJIILIIL(windowSizeClass);
            }
            adapter.notifyDataSetChanged();
        }
    }

    @Override // com.ss.android.ugc.aweme.pad_impl.channel.common.section.base.BasePadChannelSection, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pad.cha1.com.sec4.gen6.mul77.pad34", "com_ss_android_ugc_aweme_pad_impl_channel_common_section_genre_multi_row_PadChannelMultiRowGridSection_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0085  */
    @Override // com.ss.android.ugc.aweme.pad_impl.channel.common.section.base.BasePadChannelSection
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LIZLLL(kotlin.coroutines.Continuation<? super kotlin.Unit> r10) {
        /*
            Method dump skipped, instructions count: 744
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.pad_impl.channel.common.section.genre.multi_row.PadChannelMultiRowGridSection.LIZLLL(kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // com.ss.android.ugc.aweme.pad_impl.channel.common.section.base.BasePadChannelSection
    public final void LJIIIZ(int i, ArrayList arrayList) {
        this.f11497t = i;
        setMCardList(arrayList);
        LJIILJJIL();
        RecyclerView recyclerView = this.E;
        if (recyclerView != null) {
            RecyclerView.ItemAnimator itemAnimator = recyclerView.getItemAnimator();
            if (itemAnimator != null) {
                itemAnimator.setChangeDuration(0L);
            }
            RecyclerView.Adapter adapter = recyclerView.getAdapter();
            Intrinsics.checkNotNull(adapter, "null cannot be cast to non-null type com.ss.android.ugc.aweme.pad_impl.channel.common.card.adapter.PadChannelCardItemAdapter");
            ((C10AE) adapter).LLLLJI(arrayList);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PadChannelMultiRowGridSection(Context context, AttributeSet attributeSet, PadChannelSectionType sectionType) {
        super(context, attributeSet, sectionType);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(sectionType, "sectionType");
        this.B = sectionType;
        this.G = LazyKt__LazyJVMKt.lazy(new ALambdaS869S0100000_38(this, 494));
        this.H = LazyKt__LazyJVMKt.lazy(new ALambdaS869S0100000_38(this, 491));
        this.I = LazyKt__LazyJVMKt.lazy(new ALambdaS869S0100000_38(this, 493));
    }

    @Override // com.ss.android.ugc.aweme.pad_impl.channel.common.section.base.BasePadChannelSection
    public final void LJIIL(C19244910Aq section, C10CJ pageKey, String str) throws NumberFormatException {
        Intrinsics.checkNotNullParameter(section, "section");
        Intrinsics.checkNotNullParameter(pageKey, "pageKey");
        this.D = "";
        setMSectionId(section.LJIIIZ());
        try {
            String str2 = (String) ((HashMap) GsonUtil.fromJson(section.LJ(), (Class) new HashMap().getClass())).get("max_items");
            if (str2 != null) {
                Integer.parseInt(str2);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pad.cha1.com.sec4.gen6.mul77.pad34", "seupsec3", "java/lang/Exception", ProfileManager.VERSION);
            C109X.LIZIZ("PadChannelMultiRowSection", "get maxItems fail");
        }
        super.LJIIL(section, pageKey, str);
    }
}
