package com.ss.android.ugc.aweme.pad_impl.channel.common.section.genre.normal;

import O.O;
import X.C0CYJ;
import X.C0XNL;
import X.C109X;
import X.C10AE;
import X.C10AF;
import X.C10AG;
import X.C10AL;
import X.C10AM;
import X.C10AU;
import X.C10AW;
import X.C10CH;
import X.C10CJ;
import X.C10CQ;
import X.C1765910vwg;
import X.C1765920vwh;
import X.C192418109l;
import X.C19244510Am;
import X.C19244810Ap;
import X.C19244910Aq;
import X.C19245410Av;
import X.C674630QRm;
import X.InterfaceC192417109k;
import X.InterfaceC19245210At;
import X.InterfaceC19248110Bw;
import Y.ACListenerS21S0300000_20;
import Y.ACListenerS33S0200000_20;
import Y.ACListenerS57S0100000_20;
import Y.AContinuationS683S0100000_38;
import android.content.Context;
import android.graphics.Bitmap;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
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
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.ScaleType;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.homepage.tab.util.ViewExtKt;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.aweme.pad_impl.channel.common.config.PadChannelCardDataType;
import com.ss.android.ugc.aweme.pad_impl.channel.common.config.PadChannelSectionHeaderType;
import com.ss.android.ugc.aweme.pad_impl.channel.common.section.PadChannelSectionType;
import com.ss.android.ugc.aweme.pad_impl.channel.common.section.base.BasePadChannelSection;
import com.ss.android.ugc.aweme.pad_impl.channel.common.section.base.SectionInteractType;
import com.ss.android.ugc.aweme.pad_impl.channel.widget.OverScrollRecyclerView;
import com.ss.android.ugc.aweme.pad_impl.channel.widget.PadBaseLinearLayoutManager;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.jvm.internal.ALambdaS312S0300000_38;
import kotlin.jvm.internal.ALambdaS869S0100000_38;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public class PadChannelNormalSection extends BasePadChannelSection {
    public final PadChannelSectionType B;
    public RecyclerView C;
    public C674630QRm D;
    public C10CQ E;
    public int F;
    public final Lazy G;
    public C674630QRm H;
    public final TransmitHandler I;

    /* renamed from: J, reason: collision with root package name */
    public final C10AL f11500J;
    public final C10AM K;
    public final DmtTextView L;
    public final ConstraintLayout M;

    @Override // com.ss.android.ugc.aweme.pad_impl.channel.common.section.base.BasePadChannelSection
    public int getResId() {
        return R.layout.__res_0x7f0d2051;
    }

    public final RecyclerView getMCardContainer() {
        return this.C;
    }

    public final int getMItemNum() {
        return this.F;
    }

    public final C674630QRm getMNormalDecoration() {
        return this.D;
    }

    public final int getSectionShowNum() {
        return this.F;
    }

    @Override // com.ss.android.ugc.aweme.pad_impl.channel.common.section.base.BasePadChannelSection
    public PadChannelSectionType getSectionType() {
        return this.B;
    }

    private final DuxButton getLoadingAnimation() {
        return (DuxButton) this.G.getValue();
    }

    @Override // com.ss.android.ugc.aweme.pad_impl.channel.common.section.base.BasePadChannelSection, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        QmiHandler.removeCallbacks2(this.I, this.K);
        QmiHandler.removeCallbacks2(this.I, this.f11500J);
    }

    public final void LJIILJJIL() {
        ImageView imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.suh);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.suj);
        DuxButton loadingAnimation = getLoadingAnimation();
        RotatingDrawable rotatingDrawable = new RotatingDrawable(ContextCompat.getDrawable(loadingAnimation.getContext(), R.drawable.__res_0x7f0816c3));
        rotatingDrawable.stop();
        loadingAnimation.setIcon(rotatingDrawable);
        loadingAnimation.setVisibility(8);
        imageView.setVisibility(0);
        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(0);
    }

    public final void LJIILIIL() {
        RecyclerView recyclerView;
        RecyclerView recyclerView2;
        try {
            RecyclerView recyclerView3 = this.C;
            if ((recyclerView3 != null && recyclerView3.isComputingLayout()) || (recyclerView = this.C) == null || recyclerView.getScrollState() != 0) {
                C109X.LJ("PadChannelNormalSection", "recyclerView is computing layout or scrolling,post delay");
                this.I.postDelayed(this.f11500J, 50L);
                return;
            }
            C674630QRm c674630QRm = this.D;
            if (c674630QRm != null && (recyclerView2 = this.C) != null) {
                recyclerView2.removeItemDecoration(c674630QRm);
            }
            C674630QRm c674630QRm2 = this.H;
            if (c674630QRm2 != null) {
                RecyclerView recyclerView4 = this.C;
                if (recyclerView4 != null) {
                    recyclerView4.addItemDecoration(c674630QRm2);
                }
            } else {
                c674630QRm2 = null;
            }
            this.D = c674630QRm2;
        } catch (IllegalStateException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pad.cha1.com.sec4.gen6.nor.pad13", "aitdec4saf1", "java/lang/IllegalStateException", ProfileManager.VERSION);
            C109X.LIZIZ("PadChannelNormalSection", O.C("cannot notify dataset change:", e.getMessage()));
        }
    }

    public final void LJIILLIIL() {
        ImageView imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.suh);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.suj);
        imageView.setVisibility(8);
        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(8);
        DuxButton loadingAnimation = getLoadingAnimation();
        loadingAnimation.setVisibility(0);
        RotatingDrawable rotatingDrawable = new RotatingDrawable(ContextCompat.getDrawable(loadingAnimation.getContext(), R.drawable.__res_0x7f0816c3));
        rotatingDrawable.start();
        loadingAnimation.setIcon(rotatingDrawable);
        Task.delay(PageSessionHandleDelay.DEFAULT).continueWith(new AContinuationS683S0100000_38(this, 4));
    }

    public final void LJIIZILJ() {
        RecyclerView recyclerView;
        RecyclerView recyclerView2;
        try {
            RecyclerView recyclerView3 = this.C;
            if ((recyclerView3 != null && recyclerView3.isComputingLayout()) || (recyclerView = this.C) == null || recyclerView.getScrollState() != 0) {
                C109X.LJ("PadChannelNormalSection", "recyclerView is computing layout or scrolling,post delay");
                this.I.postDelayed(this.K, 50L);
                return;
            }
            C674630QRm c674630QRm = this.D;
            if (c674630QRm != null && (recyclerView2 = this.C) != null) {
                recyclerView2.removeItemDecoration(c674630QRm);
            }
        } catch (IllegalStateException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pad.cha1.com.sec4.gen6.nor.pad13", "remitdec4saf1", "java/lang/IllegalStateException", ProfileManager.VERSION);
            C109X.LIZIZ("PadChannelNormalSection", O.C("cannot notify dataset change:", e.getMessage()));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:56:0x0141  */
    @Override // com.ss.android.ugc.aweme.pad_impl.channel.common.section.base.BasePadChannelSection
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZJ() {
        /*
            Method dump skipped, instructions count: 324
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.pad_impl.channel.common.section.genre.normal.PadChannelNormalSection.LIZJ():void");
    }

    public final void setMCardContainer(RecyclerView recyclerView) {
        this.C = recyclerView;
    }

    public final void setMItemNum(int i) {
        this.F = i;
    }

    public final void setMNormalDecoration(C674630QRm c674630QRm) {
        this.D = c674630QRm;
    }

    @Override // com.ss.android.ugc.aweme.pad_impl.channel.common.section.base.BasePadChannelSection
    public final void LJIIIIZZ(BreakPointClass windowSizeClass) {
        Intrinsics.checkNotNullParameter(windowSizeClass, "windowSizeClass");
        LIZJ();
        BasePadChannelSection.LJIIJ(this.C);
    }

    @Override // com.ss.android.ugc.aweme.pad_impl.channel.common.section.base.BasePadChannelSection
    public void setTopPadding(int i) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.sub);
        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setPadding(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getPaddingLeft(), i, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getPaddingRight(), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getPaddingBottom());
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pad.cha1.com.sec4.gen6.nor.pad13", "com_ss_android_ugc_aweme_pad_impl_channel_common_section_genre_normal_PadChannelNormalSection_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LJIILL(View view) {
        List<C10CJ> list = C10CH.LIZ;
        if (!Intrinsics.areEqual(getMPageKey(), C10CJ.LIZIZ)) {
            return;
        }
        DuxWindowAdaptManager.INSTANCE.getClass();
        BreakPointClass breakPointClassLJIIIZ = DuxWindowAdaptManager.LJIIIZ();
        InterfaceC192417109k.LIZ.getClass();
        if (!Intrinsics.areEqual(breakPointClassLJIIIZ, C192418109l.LIZIZ) && !Intrinsics.areEqual(breakPointClassLJIIIZ, BreakPointClass.LIZJ) && !Intrinsics.areEqual(breakPointClassLJIIIZ, BreakPointClass.LIZLLL) && !Intrinsics.areEqual(breakPointClassLJIIIZ, BreakPointClass.LJ)) {
            view.setVisibility(0);
        } else {
            view.setVisibility(8);
            ViewExtKt.setMarginStart(view, 0);
        }
        requestLayout();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.pad_impl.channel.common.section.base.BasePadChannelSection
    public final Object LIZLLL(Continuation<? super Unit> continuation) {
        Integer numLIZIZ;
        boolean z;
        double dLJFF;
        double dLIZJ;
        int size;
        int size2;
        C19244810Ap c19244810Ap;
        InterfaceC19245210At interfaceC19245210AtLIZ;
        C10AW c10aw;
        ArrayList<C0CYJ> arrayListLIZIZ;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        DmtTextView dmtTextView;
        DmtTextView dmtTextView2 = this.L;
        if (dmtTextView2 != null) {
            dmtTextView2.setText(getMSectionName());
        }
        List<C10CJ> list = C10CH.LIZ;
        if (C10CH.LIZJ(getMPageKey()) && (dmtTextView = this.L) != null) {
            dmtTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), getColorConfig().LIZ));
        }
        QmiHandler.removeCallbacks2(this.I, this.K);
        QmiHandler.removeCallbacks2(this.I, this.f11500J);
        View mContainerView = getMContainerView();
        if (mContainerView != null) {
            C19244510Am mHeaderInfo = getMHeaderInfo();
            if (mHeaderInfo != null) {
                numLIZIZ = mHeaderInfo.LIZIZ();
            } else {
                numLIZIZ = null;
            }
            PadChannelSectionHeaderType padChannelSectionHeaderType = PadChannelSectionHeaderType.MIX;
            int value = padChannelSectionHeaderType.getValue();
            if (numLIZIZ != null && numLIZIZ.intValue() == value) {
                ViewGroup viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(mContainerView, R.id.sup);
                if (viewGroup != null) {
                    Map<PadChannelSectionHeaderType, Integer> map = C10AF.LIZ;
                    C10AF.LIZIZ(getMContainerView(), padChannelSectionHeaderType, getMPageKey(), getMFromPage());
                    if (viewGroup.getChildCount() == 0) {
                        C19244510Am mHeaderInfo2 = getMHeaderInfo();
                        if (mHeaderInfo2 != null) {
                            interfaceC19245210AtLIZ = mHeaderInfo2.LIZ();
                        } else {
                            interfaceC19245210AtLIZ = null;
                        }
                        if ((interfaceC19245210AtLIZ instanceof C10AW) && (c10aw = (C10AW) interfaceC19245210AtLIZ) != null && (arrayListLIZIZ = c10aw.LIZIZ()) != null) {
                            arrayListLIZIZ.size();
                            Iterator<C0CYJ> it = arrayListLIZIZ.iterator();
                            while (it.hasNext()) {
                                C0CYJ next = it.next();
                                View viewInflate = LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.__res_0x7f0d204e, new FrameLayout(viewGroup.getContext()));
                                if (getEnableLight() && !TiktokSkinHelper.isNightMode() && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.kly)) != null) {
                                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setBackground(ContextCompat.getDrawable(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getContext(), R.drawable.__res_0x7f084b31));
                                }
                                ImageView imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.st__res_0x7f0a7c26);
                                if (imageView != null) {
                                    LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load((Object) next.LIZ());
                                    lightenImageRequestBuilderLoad.bitmapConfig(Bitmap.Config.ARGB_8888);
                                    lightenImageRequestBuilderLoad.actualImageScaleType(ScaleType.FIT_CENTER);
                                    lightenImageRequestBuilderLoad.intoImageView(imageView);
                                    lightenImageRequestBuilderLoad.display();
                                    imageView.setColorFilter(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(imageView.getContext(), getColorConfig().LIZ));
                                }
                                TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.sua);
                                if (textView != null) {
                                    String strLIZJ = next.LIZJ();
                                    textView.setTextSize(12.0f);
                                    textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(textView.getContext(), getColorConfig().LIZ));
                                    LJIILL(textView);
                                    if (strLIZJ != null && strLIZJ.length() != 0) {
                                        textView.setText(strLIZJ);
                                    } else {
                                        textView.setVisibility(8);
                                        ViewExtKt.setMarginStart(textView, 0);
                                    }
                                }
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewInflate, new ACListenerS21S0300000_20(viewInflate, next, this, 26));
                                viewGroup.addView(viewInflate);
                            }
                        }
                    }
                }
            } else {
                PadChannelSectionHeaderType padChannelSectionHeaderType2 = PadChannelSectionHeaderType.REFRESH;
                int value2 = padChannelSectionHeaderType2.getValue();
                if (numLIZIZ != null && numLIZIZ.intValue() == value2) {
                    Map<PadChannelSectionHeaderType, Integer> map2 = C10AF.LIZ;
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(mContainerView, C10AF.LIZ(getMPageKey(), getMFromPage()));
                    if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
                        C10AF.LIZIZ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, padChannelSectionHeaderType2, getMPageKey(), getMFromPage());
                        getLoadingAnimation().setVisibility(8);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, new ACListenerS57S0100000_20(this, 137));
                    }
                } else {
                    int value3 = PadChannelSectionHeaderType.BUTTON.getValue();
                    if (numLIZIZ != null && numLIZIZ.intValue() == value3) {
                        ConstraintLayout constraintLayout = (ConstraintLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(mContainerView, R.id.sum);
                        if (constraintLayout != null) {
                            constraintLayout.setVisibility(0);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(constraintLayout, new ACListenerS33S0200000_20(constraintLayout, this, 71));
                        }
                        TextView textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(mContainerView, R.id.sun);
                        if (textView2 != null) {
                            textView2.setText(textView2.getResources().getText(R.string.__res_0x7f118393));
                        }
                    }
                }
            }
            ArrayList<C19244810Ap> mCardList = getMCardList();
            if (mCardList != null && !mCardList.isEmpty()) {
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(mContainerView, R.id.suc);
                OverScrollRecyclerView overScrollRecyclerView = (OverScrollRecyclerView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
                if (getMInteractType() == SectionInteractType.PAD_CHANNEL_HEAD_SLIDE_HORIZONTAL) {
                    z = true;
                } else {
                    z = false;
                }
                overScrollRecyclerView.g = z;
                C10CQ c10cq = new C10CQ(overScrollRecyclerView, new InterfaceC19248110Bw() { // from class: X.109q
                    @Override // X.InterfaceC19248110Bw
                    public final void LIZIZ(AbstractC192398108r abstractC192398108r) {
                    }

                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // X.InterfaceC19248110Bw
                    public final void LIZ(AbstractC192398108r abstractC192398108r) {
                        if (abstractC192398108r instanceof AbstractC19245310Au) {
                            AbstractC19245310Au abstractC19245310Au = (AbstractC19245310Au) abstractC192398108r;
                            C192424109r c192424109r = abstractC19245310Au.g;
                            C10CF.LIZLLL(c192424109r.LJ, c192424109r.LJFF, c192424109r.LJI, (C19244810Ap) abstractC19245310Au.a);
                        }
                    }
                }, getMPageKey().LIZ, false);
                C1765910vwg c1765910vwgLIZ = C1765920vwh.LIZ(getMPageKey().LIZ);
                if (c1765910vwgLIZ != null) {
                    c1765910vwgLIZ.LIZ(c10cq);
                }
                this.E = c10cq;
                LJIIZILJ();
                this.D = null;
                int sectionShowNum = getSectionShowNum();
                if (overScrollRecyclerView.getAdapter() == null) {
                    SectionInteractType mInteractType = getMInteractType();
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("current normal section`s interactType = ");
                    sb.append(mInteractType);
                    C109X.LIZ("PadChannelNormalSection", StringBuilderCache.release(sb));
                    overScrollRecyclerView.setAdapter(new C10AE(null));
                }
                RecyclerView.Adapter adapter = overScrollRecyclerView.getAdapter();
                if (adapter != 0 && (adapter instanceof C10AG)) {
                    ((C10AU) adapter).LLIIIL(new ALambdaS869S0100000_38(this, 495));
                    C10AG c10ag = (C10AG) adapter;
                    c10ag.LLF(getMPageKey());
                    c10ag.LLLII(getMSectionName());
                    c10ag.LLL(getMFromPage());
                    c10ag.LJLLJ(getMSectionType());
                    c10ag.LLIIII(getMInteractType());
                    c10ag.LLIFFJFJJ(getMCardSizeFormula());
                    c10ag.LJJII(this.w);
                    ArrayList<C19244810Ap> mCardList2 = getMCardList();
                    if (mCardList2 != null) {
                        size2 = mCardList2.size();
                    } else {
                        size2 = 0;
                    }
                    int iMin = Math.min(size2, sectionShowNum);
                    int i = 0;
                    while (true) {
                        if (i < iMin) {
                            ArrayList<C19244810Ap> mCardList3 = getMCardList();
                            if (mCardList3 != null && (c19244810Ap = mCardList3.get(i)) != null && c19244810Ap.LJII() == PadChannelCardDataType.AWEME.getValue()) {
                                c10ag.LLJZIJLIL(new ALambdaS312S0300000_38(adapter, this, this, 5));
                                C109X.LIZLLL("PadChannelNormalSection", "add enterDetailPageCallback success!");
                                break;
                            }
                            i++;
                        } else {
                            break;
                        }
                    }
                    c10ag.clearData();
                    c10ag.LLLJ(sectionShowNum, getMCardList());
                }
                String str = getMPageKey().LIZ;
                Context context = overScrollRecyclerView.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                overScrollRecyclerView.setLayoutManager(new PadBaseLinearLayoutManager(context, false, str));
                C19245410Av mCardSizeFormula = getMCardSizeFormula();
                if (mCardSizeFormula != null) {
                    dLJFF = mCardSizeFormula.LJFF();
                } else {
                    dLJFF = 16.0d;
                }
                int iDp2px = UnitUtils.dp2px(dLJFF);
                C19245410Av mCardSizeFormula2 = getMCardSizeFormula();
                if (mCardSizeFormula2 != null) {
                    dLIZJ = mCardSizeFormula2.LIZJ();
                } else {
                    dLIZJ = 8.0d;
                }
                int iDp2px2 = UnitUtils.dp2px(dLIZJ);
                ArrayList<C19244810Ap> mCardList4 = getMCardList();
                if (mCardList4 != null) {
                    size = mCardList4.size();
                } else {
                    size = this.F;
                }
                if (this.D == null) {
                    this.H = new C674630QRm(Math.min(sectionShowNum, Math.min(size, this.F)), iDp2px, iDp2px2);
                    LJIILIIL();
                }
                this.C = (RecyclerView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
            } else {
                return Unit.INSTANCE;
            }
        }
        Object objLIZLLL = super.LIZLLL(continuation);
        if (objLIZLLL != IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            return Unit.INSTANCE;
        }
        return objLIZLLL;
    }

    @Override // com.ss.android.ugc.aweme.pad_impl.channel.common.section.base.BasePadChannelSection
    public final void LJIIIZ(int i, ArrayList arrayList) {
        this.f11497t = i;
        setMCardList(arrayList);
        LJIILJJIL();
        RecyclerView recyclerView = this.C;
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
    /* JADX WARN: Type inference failed for: r0v7, types: [X.10AL] */
    /* JADX WARN: Type inference failed for: r0v8, types: [X.10AM] */
    public PadChannelNormalSection(Context context, AttributeSet attributeSet, PadChannelSectionType sectionType) {
        DmtTextView dmtTextView;
        super(context, attributeSet, sectionType);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(sectionType, "sectionType");
        this.B = sectionType;
        this.F = 10;
        this.G = LazyKt__LazyJVMKt.lazy(new ALambdaS869S0100000_38(this, 496));
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "PadChannelNormalSection_<init>_mHandler");
        this.I = transmitHandler;
        this.f11500J = new Runnable() { // from class: X.10AL
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.LJIILIIL();
            }
        };
        this.K = new Runnable() { // from class: X.10AM
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.LJIIZILJ();
            }
        };
        View mContainerView = getMContainerView();
        if (mContainerView != null) {
            dmtTextView = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(mContainerView, R.id.sut);
        } else {
            dmtTextView = null;
        }
        this.L = dmtTextView;
        View mContainerView2 = getMContainerView();
        this.M = mContainerView2 != null ? (ConstraintLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(mContainerView2, R.id.syc) : null;
    }

    @Override // com.ss.android.ugc.aweme.pad_impl.channel.common.section.base.BasePadChannelSection
    public final void LJIIL(C19244910Aq section, C10CJ pageKey, String str) throws NumberFormatException {
        int i;
        String str2;
        Intrinsics.checkNotNullParameter(section, "section");
        Intrinsics.checkNotNullParameter(pageKey, "pageKey");
        setMSectionId(section.LJIIIZ());
        try {
            str2 = (String) ((HashMap) GsonUtil.fromJson(section.LJ(), (Class) new HashMap().getClass())).get("max_items");
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pad.cha1.com.sec4.gen6.nor.pad13", "seupsec3", "java/lang/Exception", ProfileManager.VERSION);
            C109X.LIZIZ("PadChannelNormalSection", "get maxItems fail");
        }
        if (str2 != null) {
            i = Integer.parseInt(str2);
        } else {
            i = 10;
        }
        this.F = i;
        super.LJIIL(section, pageKey, str);
    }
}
