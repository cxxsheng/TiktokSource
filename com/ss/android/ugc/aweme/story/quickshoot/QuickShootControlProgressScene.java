package com.ss.android.ugc.aweme.story.quickshoot;

import X.AbstractViewOnClickListenerC693200R0x;
import X.C04AB;
import X.C0R00;
import X.C0R04;
import X.C0R1F;
import X.C0R1I;
import X.C0R5P;
import X.C0RBX;
import X.C0RE4;
import X.C680160QfL;
import X.C680170QfM;
import X.C680670QgA;
import X.C680740QgH;
import X.C682390Qiw;
import X.C687690QrU;
import X.C689040Qtf;
import X.C690170QvU;
import X.C692300Qyv;
import X.C694510R5y;
import X.InterfaceC419010GOi;
import X.InterfaceC682730QjU;
import X.InterfaceC682880Qjj;
import X.InterfaceC685240QnX;
import X.InterfaceC687510QrC;
import X.InterfaceC688630Qt0;
import X.InterfaceC689590QuY;
import X.InterfaceC690730QwO;
import X.InterfaceC692890Qzs;
import Y.AObjectS286S0100000_16;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.app.Activity;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.als.DistinctMutableLiveState;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.property.RecordCameraFlowRefactor;
import com.ss.android.ugc.aweme.property.RecordDurationNewTextStyle;
import com.ss.android.ugc.aweme.property.StudioCreateCameraSpecificationsRecord;
import com.ss.android.ugc.aweme.property.ToolsPreloadConfig;
import com.ss.android.ugc.aweme.services.composer.common.Creation;
import com.ss.android.ugc.aweme.services.composer.feature.FeatureConfig;
import com.ss.android.ugc.aweme.services.composer.feature.camera.PageCamera;
import com.ss.android.ugc.aweme.services.composer.feature.camera.basic.BasicCamera;
import com.ss.android.ugc.aweme.shortvideo.RecordLayoutPresenter;
import com.ss.android.ugc.aweme.shortvideo.RecordListenerImpl;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoSegments;
import com.ss.android.ugc.aweme.shortvideo.widget.ProgressSegmentView;
import com.ss.android.ugc.aweme.story.quickshoot.QuickShootControlProgressScene;
import com.ss.android.ugc.aweme.utils.ViewExtentionKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.ss.android.ugc.gamora.recorder.progress.StoryBaseRecordControlProgressScene;
import com.ss.android.ugc.tools.view.style.StyleTextView;
import java.util.Arrays;
import java.util.Locale;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS489S0200000_16;
import kotlin.jvm.internal.ALambdaS847S0100000_16;
import kotlin.jvm.internal.ALambdaS900S0100000_16;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.reflect.KProperty;

/* loaded from: classes9.dex */
public final class QuickShootControlProgressScene extends StoryBaseRecordControlProgressScene {
    public static final /* synthetic */ KProperty<Object>[] C1;
    public View H0;
    public ViewGroup L0;
    public ViewGroup P0;
    public final C680160QfL Q;
    public final C680160QfL R;
    public final C682390Qiw S;
    public final C680670QgA T;
    public final C680740QgH U;
    public StyleTextView V;
    public View V0;
    public StyleTextView W;

    /* renamed from: X, reason: collision with root package name */
    public StyleTextView f12875X;

    /* renamed from: Y, reason: collision with root package name */
    public boolean f12876Y;
    public ImageView Z;
    public ObjectAnimator b1;
    public ObjectAnimator g1;
    public boolean p1;
    public final Lazy u1;
    public final Lazy v1;
    public String x1;
    public float y1;

    @Override // com.ss.android.ugc.gamora.recorder.progress.StoryBaseRecordControlProgressScene
    public final int LLJJL() {
        return R.id.e7m;
    }

    @Override // com.ss.android.ugc.gamora.recorder.progress.StoryBaseRecordControlProgressScene
    public final int LLJLIL() {
        return R.id.e7n;
    }

    @Override // com.ss.android.ugc.gamora.recorder.progress.StoryBaseRecordControlProgressScene
    public final int LLLII() {
        return R.id.dma;
    }

    @Override // com.ss.android.ugc.gamora.recorder.progress.StoryBaseRecordControlProgressScene
    public final int LLLIILIL() {
        return R.id.y4o;
    }

    @Override // com.ss.android.ugc.gamora.recorder.progress.StoryBaseRecordControlProgressScene
    public final int LLLIIL() {
        if (RecordCameraFlowRefactor.LIZIZ()) {
            return R.id.ajv;
        }
        return R.id.r8w;
    }

    public final void LLLLJ() {
        C690170QvU.LJ(this, InterfaceC692890Qzs.class, new ALambdaS900S0100000_16(this, 904));
    }

    public final void LLLLIL() {
        StyleTextView styleTextView = this.f12875X;
        StyleTextView styleTextView2 = null;
        if (styleTextView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvProgress");
            styleTextView = null;
        }
        styleTextView.setVisibility(8);
        StyleTextView styleTextView3 = this.f12875X;
        if (styleTextView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvProgress");
        } else {
            styleTextView2 = styleTextView3;
        }
        styleTextView2.setText("");
    }

    @Override // com.ss.android.ugc.gamora.recorder.progress.StoryBaseRecordControlProgressScene, com.bytedance.scene.Scene
    public final void onResume() {
        super.onResume();
        if (getShortVideoContext().LJJIJIIJIL()) {
            LLLLIL();
        }
    }

    public final boolean LLLLIILLL() {
        ShortVideoSegments shortVideoSegmentsLJI = getShortVideoContext().LJI();
        if ((shortVideoSegmentsLJI == null || shortVideoSegmentsLJI.isEmpty()) && getShortVideoContext().LJII() == 0 && !getShortVideoContext().b.k) {
            return false;
        }
        return true;
    }

    public final boolean LLLLLIL() {
        if (!getShortVideoContext().b.k) {
            if (getShortVideoContext().LJJIJLIJ() || ((Boolean) RecordDurationNewTextStyle.LIZ.getValue()).booleanValue()) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override // com.ss.android.ugc.gamora.recorder.progress.StoryBaseRecordControlProgressScene
    public final void i3() {
        super.i3();
        if (Ie().LJII() && !Ie().LJIJJ()) {
            LLLIIIIL().f91(new C0R5P("quick_shoot_take_photo"));
        }
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(QuickShootControlProgressScene.class, "bottomTabRootApi", "getBottomTabRootApi()Lcom/ss/android/ugc/gamora/recorder/bottom/root/RecordBottomRootApiComponent;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(QuickShootControlProgressScene.class, "shootModeManageApi", "getShootModeManageApi()Lcom/ss/android/ugc/aweme/shortvideo/shootmode/ShootModeManageApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(QuickShootControlProgressScene.class, "quickUploadApi", "getQuickUploadApi()Lcom/ss/android/ugc/aweme/familiar/quickupload/QuickUploadApi;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(QuickShootControlProgressScene.class, "stickerRootApi", "getStickerRootApi()Lcom/ss/android/ugc/aweme/sticker/root/StickerRootApiComponent;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(QuickShootControlProgressScene.class, "recordPermissionApi", "getRecordPermissionApi()Lcom/ss/android/ugc/aweme/shortvideo/ui/component/RecordPermissionApi;", 0);
        Reflection.property1(propertyReference1Impl5);
        C1 = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5};
    }

    public final void LLLIZZ() {
        ViewGroup.LayoutParams layoutParams;
        FrameLayout.LayoutParams layoutParams2;
        float fLIZ;
        ProgressSegmentView progressSegmentViewLLLFF = LLLFF();
        if (progressSegmentViewLLLFF != null) {
            layoutParams = progressSegmentViewLLLFF.getLayoutParams();
        } else {
            layoutParams = null;
        }
        if ((layoutParams instanceof FrameLayout.LayoutParams) && (layoutParams2 = (FrameLayout.LayoutParams) layoutParams) != null) {
            int iLLLL = LLLL(null);
            if (StudioCreateCameraSpecificationsRecord.LIZ()) {
                fLIZ = C04AB.LIZ(getApplicationContext(), 76.0f);
            } else {
                fLIZ = C04AB.LIZ(getApplicationContext(), 100.0f);
            }
            int i = (int) fLIZ;
            if (iLLLL != layoutParams2.bottomMargin || layoutParams2.leftMargin != 0 || layoutParams2.width != i || layoutParams2.height != i) {
                layoutParams2.bottomMargin = iLLLL;
                layoutParams2.leftMargin = 0;
                layoutParams2.width = i;
                layoutParams2.height = i;
                ProgressSegmentView progressSegmentViewLLLFF2 = LLLFF();
                if (progressSegmentViewLLLFF2 != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(progressSegmentViewLLLFF2, layoutParams2);
                }
            }
        }
    }

    public final void ui() {
        ShortVideoSegments shortVideoSegmentsLJI = getShortVideoContext().LJI();
        boolean z = true;
        if ((shortVideoSegmentsLJI == null || shortVideoSegmentsLJI.isEmpty()) && getShortVideoContext().LJII() == 0 && !getShortVideoContext().b.k) {
            z = false;
        }
        if (getShortVideoContext().x2 != 15 && z) {
            LLLLJ();
            LLLFF().setVisibility(0);
            Ie().LJ();
        }
    }

    @Override // com.ss.android.ugc.gamora.recorder.progress.StoryBaseRecordControlProgressScene
    public final void LLLILZJ() {
        C692300Qyv c692300QyvD11;
        C694510R5y c694510R5yR0;
        super.LLLILZJ();
        C690170QvU.LJ(this, InterfaceC692890Qzs.class, new ALambdaS900S0100000_16(this, 891));
        C690170QvU.LJ(this, InterfaceC682880Qjj.class, new ALambdaS900S0100000_16(this, 892));
        C690170QvU.LJ(this, InterfaceC685240QnX.class, new ALambdaS900S0100000_16(this, 893));
        C690170QvU.LJ(this, InterfaceC682730QjU.class, new ALambdaS900S0100000_16(this, 894));
        C690170QvU.LJ(this, InterfaceC690730QwO.class, new ALambdaS900S0100000_16(this, 896));
        C680160QfL c680160QfL = this.Q;
        KProperty<?>[] kPropertyArr = C1;
        InterfaceC689590QuY interfaceC689590QuY = (InterfaceC689590QuY) c680160QfL.getValue(this, kPropertyArr[0]);
        if (interfaceC689590QuY != null && (c694510R5yR0 = interfaceC689590QuY.R0()) != null) {
            c694510R5yR0.observe(this, new AObjectS286S0100000_16(this, 465));
        }
        InterfaceC687510QrC interfaceC687510QrC = (InterfaceC687510QrC) this.R.getValue(this, kPropertyArr[1]);
        if (interfaceC687510QrC != null && (c692300QyvD11 = interfaceC687510QrC.D11()) != null) {
            c692300QyvD11.observe(this, new AObjectS286S0100000_16(this, 466));
        }
        C689040Qtf<Pair<Boolean, Boolean>> c689040Qtf = this.j;
        if (c689040Qtf != null) {
            c689040Qtf.observe(this, new AObjectS286S0100000_16(this, 467));
        }
    }

    @Override // com.ss.android.ugc.gamora.recorder.progress.StoryBaseRecordControlProgressScene
    public final void Bh(boolean z) {
        LLL().setSelected(z);
    }

    @Override // com.ss.android.ugc.gamora.recorder.progress.StoryBaseRecordControlProgressScene
    public final void LLLILZLLLI(int i) {
        LLJLLIL().setVisibility(i);
    }

    @Override // com.ss.android.ugc.gamora.recorder.progress.StoryBaseRecordControlProgressScene
    public final void j6(int i) {
        LLL().setVisibility(i);
    }

    public final void LLLJL(boolean z) {
        C692300Qyv<Boolean> c692300QyvTb;
        StyleTextView styleTextView = null;
        Object objLJII = this.a.LJII(null, InterfaceC419010GOi.class);
        Intrinsics.checkNotNullExpressionValue(objLJII, "this.get(ALSInternalLazy…ApiComponent::class.java)");
        C0R1F c0r1f = (C0R1F) ((InterfaceC419010GOi) objLJII).B41(C0R1F.class);
        if (c0r1f != null && (c692300QyvTb = c0r1f.Tb()) != null) {
            c692300QyvTb.LJFF(Boolean.valueOf(z));
        }
        StyleTextView styleTextView2 = this.V;
        if (styleTextView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvQuickShootHint");
        } else {
            styleTextView = styleTextView2;
        }
        ViewExtentionKt.LIZIZ(styleTextView, z);
    }

    public final int LLLL(Pair<Boolean, Boolean> pair) {
        int i;
        if (pair == null) {
            C689040Qtf<Pair<Boolean, Boolean>> c689040Qtf = this.j;
            if (c689040Qtf != null) {
                pair = c689040Qtf.getValue();
            } else {
                pair = null;
            }
        }
        int i2 = this.w;
        int i3 = 0;
        if (pair != null && pair.getFirst().booleanValue()) {
            i = this.v;
        } else {
            i = 0;
        }
        int i4 = i2 + i;
        if (pair != null && pair.getSecond().booleanValue()) {
            i3 = this.x;
        }
        return i4 + i3;
    }

    public final String LLLLIILL(float f) {
        Pair pair = (Pair) this.v1.getValue();
        Locale locale = (Locale) pair.getFirst();
        Object second = pair.getSecond();
        Intrinsics.checkNotNullExpressionValue(second, "component2(...)");
        float f2 = 60;
        String str = String.format(locale, (String) second, Arrays.copyOf(new Object[]{Integer.valueOf((int) (f / f2)), Integer.valueOf((int) (f % f2))}, 2));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    public final String LLLJIL(int i) {
        StringBuilder sb = StringBuilderCache.get();
        String str = String.format("%01d", Arrays.copyOf(new Object[]{Integer.valueOf(i / 60)}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        sb.append(str);
        sb.append(':');
        String str2 = String.format("%02d", Arrays.copyOf(new Object[]{Integer.valueOf(i % 60)}, 1));
        Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
        sb.append(str2);
        return StringBuilderCache.release(sb);
    }

    public final int LLLLLILLIL(int i) {
        int iLIZ;
        int iLIZ2;
        if (StudioCreateCameraSpecificationsRecord.LIZ()) {
            iLIZ = i + ((int) C04AB.LIZ(getActivity(), 76.0f)) + ((int) C04AB.LIZ(getActivity(), 16.0f));
            iLIZ2 = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 24, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        } else {
            iLIZ = i + ((int) C04AB.LIZ(getActivity(), 100.0f));
            iLIZ2 = (int) C04AB.LIZ(getActivity(), 16.0f);
        }
        return iLIZ + iLIZ2;
    }

    @Override // com.ss.android.ugc.gamora.recorder.progress.StoryBaseRecordControlProgressScene, com.bytedance.scene.Scene
    public final void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        View viewRequireViewById = requireViewById(R.id.yul);
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById, "requireViewById(...)");
        ViewGroup viewGroup = (ViewGroup) viewRequireViewById;
        Intrinsics.checkNotNullParameter(viewGroup, "<set-?>");
        this.L0 = viewGroup;
        View viewRequireViewById2 = requireViewById(R.id.yt5);
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById2, "requireViewById(...)");
        ViewGroup viewGroup2 = (ViewGroup) viewRequireViewById2;
        Intrinsics.checkNotNullParameter(viewGroup2, "<set-?>");
        this.P0 = viewGroup2;
        View viewRequireViewById3 = requireViewById(R.id.ytx);
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById3, "requireViewById(...)");
        ImageView imageView = (ImageView) viewRequireViewById3;
        Intrinsics.checkNotNullParameter(imageView, "<set-?>");
        this.Z = imageView;
        View viewRequireViewById4 = requireViewById(R.id.yuk);
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById4, "requireViewById(...)");
        this.H0 = viewRequireViewById4;
        View viewRequireViewById5 = requireViewById(R.id.ytv);
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById5, "requireViewById(...)");
        this.V0 = viewRequireViewById5;
        View viewRequireViewById6 = requireViewById(R.id._22v_res_0x7f0abc97);
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById6, "requireViewById(...)");
        this.V = (StyleTextView) viewRequireViewById6;
        View viewRequireViewById7 = requireViewById(R.id.xwy);
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById7, "requireViewById(...)");
        this.f12875X = (StyleTextView) viewRequireViewById7;
        View viewRequireViewById8 = requireViewById(R.id._2ey_res_0x7f0ab8cf);
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById8, "requireViewById(...)");
        this.W = (StyleTextView) viewRequireViewById8;
        Intrinsics.checkNotNullExpressionValue(requireViewById(R.id._21c_res_0x7f0abc5c), "requireViewById(...)");
        View[] viewArr = new View[3];
        int i = 0;
        viewArr[0] = LLJLLIL();
        View view = this.u;
        ImageView imageView2 = null;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("flowDeleteLast");
            view = null;
        }
        viewArr[1] = view;
        View view2 = this.V0;
        if (view2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("splitDeleteLast");
            view2 = null;
        }
        viewArr[2] = view2;
        AbstractViewOnClickListenerC693200R0x abstractViewOnClickListenerC693200R0x = new AbstractViewOnClickListenerC693200R0x() { // from class: X.0Qzn
            @Override // X.AbstractViewOnClickListenerC693200R0x
            public final void LIZ(View v) {
                Intrinsics.checkNotNullParameter(v, "v");
                this.d.LLJJIJIIJIL(v);
            }
        };
        int i2 = 0;
        do {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewArr[i2], abstractViewOnClickListenerC693200R0x);
            i2++;
        } while (i2 < 3);
        View[] viewArr2 = new View[4];
        viewArr2[0] = LLL();
        viewArr2[1] = LLJLLL();
        ImageView imageView3 = this.Z;
        if (imageView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("splitGoNextButton");
            imageView3 = null;
        }
        viewArr2[2] = imageView3;
        View view3 = this.H0;
        if (view3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("splitGoNextText");
            view3 = null;
        }
        viewArr2[3] = view3;
        AbstractViewOnClickListenerC693200R0x abstractViewOnClickListenerC693200R0x2 = new AbstractViewOnClickListenerC693200R0x() { // from class: X.0Qzo
            @Override // X.AbstractViewOnClickListenerC693200R0x
            public final void LIZ(View v) {
                Intrinsics.checkNotNullParameter(v, "v");
                this.d.LLLILZ();
            }
        };
        do {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewArr2[i], abstractViewOnClickListenerC693200R0x2);
            i++;
        } while (i < 4);
        LLJZIJLIL().setVisibility(8);
        ViewGroup viewGroup3 = this.L0;
        if (viewGroup3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("splitViewContainer");
            viewGroup3 = null;
        }
        viewGroup3.setVisibility(8);
        ui();
        C0R00 c0r00Ie = Ie();
        c0r00Ie.setOnRecordingListener(new ALambdaS847S0100000_16(this, 919));
        c0r00Ie.setOnRadiusChangeListener(new ALambdaS489S0200000_16(this, c0r00Ie, 307));
        c0r00Ie.setOnStartIdleListener(new ALambdaS847S0100000_16(this, 920));
        c0r00Ie.setOnIdleListener(new ALambdaS847S0100000_16(this, 921));
        c0r00Ie.setOnStopRecordListener(new ALambdaS847S0100000_16(this, 922));
        c0r00Ie.setLivePhotoMode(new ALambdaS847S0100000_16(this, 923));
        C690170QvU.LJ(this, InterfaceC692890Qzs.class, new ALambdaS900S0100000_16(this, 902));
        RecordLayoutPresenter recordLayoutPresenter = this.o;
        if (recordLayoutPresenter != null) {
            ALambdaS847S0100000_16 aLambdaS847S0100000_16 = new ALambdaS847S0100000_16(this, 924);
            RecordListenerImpl recordListenerImpl = recordLayoutPresenter.LJIIJ;
            if (recordListenerImpl != null) {
                recordListenerImpl.j = aLambdaS847S0100000_16;
            }
        }
        this.f.observe(this, new AObjectS286S0100000_16(this, 468));
        AObjectS286S0100000_16 aObjectS286S0100000_16 = new AObjectS286S0100000_16(this, 469);
        this.c.observe(this, aObjectS286S0100000_16);
        this.g.observe(this, aObjectS286S0100000_16);
        C690170QvU.LJ(this, C0RBX.class, new ALambdaS900S0100000_16(this, 903));
        C690170QvU.LJ(this, C0R04.class, new ALambdaS900S0100000_16(this, 899));
        C690170QvU.LJ(this, InterfaceC688630Qt0.class, new ALambdaS900S0100000_16(this, 900));
        C690170QvU.LJ(this, InterfaceC688630Qt0.class, new ALambdaS900S0100000_16(this, 901));
        ImageView imageView4 = this.Z;
        if (imageView4 != null) {
            imageView2 = imageView4;
        } else {
            Intrinsics.throwUninitializedPropertyAccessException("splitGoNextButton");
        }
        imageView2.setBackgroundResource(R.drawable.__res_0x7f084aaa);
        LLJLLL().setBackgroundResource(R.drawable.__res_0x7f084aaa);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.gamora.recorder.progress.StoryBaseRecordControlProgressScene
    public final void R7(int i, boolean z) {
        Creation creation;
        FeatureConfig featureConfig;
        PageCamera pageCamera;
        BasicCamera basic;
        InterfaceC682730QjU interfaceC682730QjU;
        DistinctMutableLiveState distinctMutableLiveStateBx0;
        C692300Qyv c692300QyvRu0;
        Integer num;
        super.R7(i, z);
        Ie().setColorSchemeIcon(LLJJJ());
        ViewGroup.LayoutParams layoutParams = LLJJJ().getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
        Activity activity = getActivity();
        if (activity != null) {
            if (!Ie().LJII() && !Ie().LJI()) {
                layoutParams.width = (int) C04AB.LIZ(activity, 24.0f);
                layoutParams.height = (int) C04AB.LIZ(activity, 24.0f);
            } else {
                layoutParams.width = (int) C04AB.LIZ(activity, 40.0f);
                layoutParams.height = (int) C04AB.LIZ(activity, 40.0f);
            }
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(LLJJJ(), layoutParams);
        if (Ie().LJII() && (creation = getShortVideoContext().U6) != null && (featureConfig = creation.getFeatureConfig()) != null && (pageCamera = featureConfig.getPageCamera()) != null && (basic = pageCamera.getBasic()) != null) {
            Boolean clickPhotoLongVideo = basic.getClickPhotoLongVideo();
            Boolean bool = Boolean.TRUE;
            if (Intrinsics.areEqual(clickPhotoLongVideo, bool) && Intrinsics.areEqual(basic.getShowClickPhotoLongVideoHint(), bool)) {
                if (Ie().LJII() && !this.f12876Y) {
                    if (C0RE4.LJIJI(getShortVideoContext(), false)) {
                        ObjectAnimator objectAnimator = this.b1;
                        if (objectAnimator != null) {
                            objectAnimator.cancel();
                            objectAnimator.removeAllListeners();
                            objectAnimator.removeAllUpdateListeners();
                        }
                        C682390Qiw c682390Qiw = this.S;
                        KProperty<Object>[] kPropertyArr = C1;
                        InterfaceC682880Qjj interfaceC682880Qjj = (InterfaceC682880Qjj) c682390Qiw.getValue(this, kPropertyArr[2]);
                        if (interfaceC682880Qjj != null) {
                            interfaceC682880Qjj.jM0();
                        }
                        StyleTextView styleTextView = null;
                        Object objLJII = this.a.LJII(null, InterfaceC419010GOi.class);
                        Intrinsics.checkNotNullExpressionValue(objLJII, "this.get(ALSInternalLazy…ApiComponent::class.java)");
                        InterfaceC685240QnX interfaceC685240QnX = (InterfaceC685240QnX) ((InterfaceC419010GOi) objLJII).B41(InterfaceC685240QnX.class);
                        if ((interfaceC685240QnX != null && (c692300QyvRu0 = interfaceC685240QnX.ru0()) != null && (num = (Integer) c692300QyvRu0.getValue()) != null && num.intValue() == 0) || ((interfaceC682730QjU = (InterfaceC682730QjU) this.U.getValue(this, kPropertyArr[4])) != null && (distinctMutableLiveStateBx0 = interfaceC682730QjU.Bx0()) != null && Intrinsics.areEqual(distinctMutableLiveStateBx0.getValue(), Boolean.TRUE))) {
                            this.p1 = true;
                            return;
                        }
                        this.f12876Y = true;
                        LLLJL(true);
                        StyleTextView styleTextView2 = this.V;
                        if (styleTextView2 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("tvQuickShootHint");
                        } else {
                            styleTextView = styleTextView2;
                        }
                        this.g1 = C0R1I.LIZJ(styleTextView, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#00000000"), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#23000000"), new AnimatorListenerAdapter() { // from class: X.0Qzl
                            public DelegateAnimatorListener _d_p;

                            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                            public final void onAnimationEnd(Animator animation) {
                                long jLongValue;
                                FeatureConfig featureConfig2;
                                PageCamera pageCamera2;
                                BasicCamera basic2;
                                Long clickPhotoLongVideoHintShowDuration;
                                Intrinsics.checkNotNullParameter(animation, "animation");
                                super.onAnimationEnd(animation);
                                StyleTextView styleTextView3 = this.a.V;
                                StyleTextView styleTextView4 = null;
                                if (styleTextView3 == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("tvQuickShootHint");
                                    styleTextView3 = null;
                                }
                                if (styleTextView3.getVisibility() == 0) {
                                    QuickShootControlProgressScene quickShootControlProgressScene = this.a;
                                    StyleTextView styleTextView5 = quickShootControlProgressScene.V;
                                    if (styleTextView5 == null) {
                                        Intrinsics.throwUninitializedPropertyAccessException("tvQuickShootHint");
                                    } else {
                                        styleTextView4 = styleTextView5;
                                    }
                                    int iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#00000000");
                                    int iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#23000000");
                                    Creation creation2 = this.a.getShortVideoContext().U6;
                                    if (creation2 != null && (featureConfig2 = creation2.getFeatureConfig()) != null && (pageCamera2 = featureConfig2.getPageCamera()) != null && (basic2 = pageCamera2.getBasic()) != null && Intrinsics.areEqual(basic2.getClickPhotoLongVideo(), Boolean.TRUE) && (clickPhotoLongVideoHintShowDuration = basic2.getClickPhotoLongVideoHintShowDuration()) != null) {
                                        jLongValue = clickPhotoLongVideoHintShowDuration.longValue();
                                    } else {
                                        jLongValue = 5000;
                                    }
                                    final QuickShootControlProgressScene quickShootControlProgressScene2 = this.a;
                                    quickShootControlProgressScene.b1 = C0R1I.LIZ(styleTextView4, false, iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor, iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor2, jLongValue, new AnimatorListenerAdapter() { // from class: X.0Qzm
                                        public DelegateAnimatorListener _d_p;

                                        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                                        public final void onAnimationEnd(Animator animation2) {
                                            Intrinsics.checkNotNullParameter(animation2, "animation");
                                            super.onAnimationEnd(animation2);
                                            quickShootControlProgressScene2.LLLJL(false);
                                        }
                                    });
                                }
                            }
                        });
                        return;
                    }
                    ObjectAnimator objectAnimator2 = this.b1;
                    if (objectAnimator2 != null) {
                        objectAnimator2.cancel();
                        objectAnimator2.removeAllListeners();
                        objectAnimator2.removeAllUpdateListeners();
                    }
                    LLLJL(false);
                    return;
                }
                return;
            }
        }
        ObjectAnimator objectAnimator3 = this.b1;
        if (objectAnimator3 != null) {
            objectAnimator3.cancel();
            objectAnimator3.removeAllListeners();
            objectAnimator3.removeAllUpdateListeners();
        }
        LLLJL(false);
    }

    @Override // com.ss.android.ugc.gamora.recorder.progress.StoryBaseRecordControlProgressScene, com.bytedance.scene.Scene
    public final View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle bundle) throws Throwable {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        FrameLayout.LayoutParams layoutParams;
        FrameLayout.LayoutParams layoutParams2;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Intrinsics.checkNotNullParameter(container, "container");
        if (ToolsPreloadConfig.LIZIZ(false, false) && C687690QrU.LIZJ()) {
            Activity activityRequireActivity = requireActivity();
            Intrinsics.checkNotNullExpressionValue(activityRequireActivity, "requireActivity(...)");
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = C687690QrU.LIZIZ(R.layout.__res_0x7f0d2e82, activityRequireActivity);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d2e82, container, false);
        }
        ViewGroup viewGroup = null;
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate instanceof ViewGroup) {
            viewGroup = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        }
        if (viewGroup != null) {
            viewGroup.setClipChildren(true);
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.e7n);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setMinimumWidth((int) C04AB.LIZ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getContext(), 120.0f));
            ViewGroup.LayoutParams layoutParams3 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getLayoutParams();
            if ((layoutParams3 instanceof FrameLayout.LayoutParams) && (layoutParams2 = (FrameLayout.LayoutParams) layoutParams3) != null) {
                layoutParams2.width = -2;
                layoutParams2.height = -2;
                layoutParams2.gravity = 81;
            }
        }
        ViewGroup viewGroup2 = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.e7m);
        if (viewGroup2 != null) {
            ViewGroup.LayoutParams layoutParams4 = viewGroup2.getLayoutParams();
            if ((layoutParams4 instanceof FrameLayout.LayoutParams) && (layoutParams = (FrameLayout.LayoutParams) layoutParams4) != null) {
                layoutParams.width = -1;
                layoutParams.height = -2;
                layoutParams.gravity = 81;
            }
            viewGroup2.setClipToPadding(true);
            viewGroup2.setClipChildren(true);
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, LLLIIL());
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
            ViewGroup.LayoutParams layoutParams5 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.getLayoutParams();
            if ((layoutParams5 instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams5) != null) {
                float f = 60.0f / 2;
                marginLayoutParams.topMargin = (int) C04AB.LIZ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.getContext(), f);
                marginLayoutParams.leftMargin = (int) C04AB.LIZ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.getContext(), f);
                marginLayoutParams.rightMargin = (int) C04AB.LIZ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.getContext(), f);
            }
        }
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.xwy);
        if (textView != null) {
            textView.getLayoutParams().width = ((int) C04AB.LIZ(textView.getContext(), 60.0f)) * 2;
            textView.setGravity(17);
        }
        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate.requestLayout();
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public QuickShootControlProgressScene(ObjectContainer diContainer, C692300Qyv progressMaxDuration, C692300Qyv progressClipAnchors, C692300Qyv progressClipWithStitch, C692300Qyv retakeState, C692300Qyv retakeVideoContext, C692300Qyv retakeProgressClipAnchors, C692300Qyv retakeProgressClipWithStitch, C692300Qyv progressSegmentVisible, C689040Qtf c689040Qtf, C692300Qyv recordLayoutShowBubble, Function0 function0) {
        super(diContainer, progressMaxDuration, progressClipAnchors, progressClipWithStitch, retakeState, retakeVideoContext, retakeProgressClipAnchors, retakeProgressClipWithStitch, progressSegmentVisible, c689040Qtf, function0, 8192);
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(progressMaxDuration, "progressMaxDuration");
        Intrinsics.checkNotNullParameter(progressClipAnchors, "progressClipAnchors");
        Intrinsics.checkNotNullParameter(progressClipWithStitch, "progressClipWithStitch");
        Intrinsics.checkNotNullParameter(retakeState, "retakeState");
        Intrinsics.checkNotNullParameter(retakeVideoContext, "retakeVideoContext");
        Intrinsics.checkNotNullParameter(retakeProgressClipAnchors, "retakeProgressClipAnchors");
        Intrinsics.checkNotNullParameter(retakeProgressClipWithStitch, "retakeProgressClipWithStitch");
        Intrinsics.checkNotNullParameter(progressSegmentVisible, "progressSegmentVisible");
        Intrinsics.checkNotNullParameter(recordLayoutShowBubble, "recordLayoutShowBubble");
        this.Q = C680170QfM.LIZIZ(this.a, InterfaceC689590QuY.class);
        this.R = C680170QfM.LIZIZ(this.a, InterfaceC687510QrC.class);
        ObjectContainer objectContainer = this.a;
        this.S = new C682390Qiw(objectContainer);
        this.T = new C680670QgA(objectContainer);
        this.U = new C680740QgH(objectContainer);
        this.u1 = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 917));
        this.v1 = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 918));
        this.x1 = "";
        this.y1 = -1.0f;
    }
}
