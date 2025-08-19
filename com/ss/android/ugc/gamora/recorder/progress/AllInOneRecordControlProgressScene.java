package com.ss.android.ugc.gamora.recorder.progress;

import X.AbstractViewOnClickListenerC693200R0x;
import X.C04AB;
import X.C0R00;
import X.C0R03;
import X.C0R04;
import X.C0R50;
import X.C0RBX;
import X.C1DRD;
import X.C2276541Dwv;
import X.C680150QfK;
import X.C680160QfL;
import X.C680170QfM;
import X.C680310Qfa;
import X.C680680QgB;
import X.C680760QgJ;
import X.C682430Qj0;
import X.C682680QjP;
import X.C683270QkM;
import X.C683800QlD;
import X.C686960QqJ;
import X.C687690QrU;
import X.C689040Qtf;
import X.C689980QvB;
import X.C690170QvU;
import X.C692300Qyv;
import X.C692700QzZ;
import X.C694510R5y;
import X.C739390Ssg;
import X.InterfaceC419010GOi;
import X.InterfaceC428000Gjb;
import X.InterfaceC680210QfQ;
import X.InterfaceC682730QjU;
import X.InterfaceC682880Qjj;
import X.InterfaceC685240QnX;
import X.InterfaceC686860Qq9;
import X.InterfaceC687510QrC;
import X.InterfaceC687550QrG;
import X.InterfaceC688490Qsm;
import X.InterfaceC688550Qss;
import X.InterfaceC688630Qt0;
import X.InterfaceC689590QuY;
import X.InterfaceC690700QwL;
import X.InterfaceC690730QwO;
import X.InterfaceC692690QzY;
import X.InterfaceC692800Qzj;
import X.InterfaceC692890Qzs;
import Y.ACListenerS40S0100000_2;
import Y.ACListenerS543S0100000_16;
import Y.AObjectS286S0100000_16;
import android.animation.ObjectAnimator;
import android.app.Activity;
import android.content.DialogInterface;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.als.DistinctMutableLiveState;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.scene.Scene;
import com.bytedance.scene.ktx.SceneExtensionsKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.beauty.BeautyInfoBuriedPoint;
import com.ss.android.ugc.aweme.property.RecordCameraFlowRefactor;
import com.ss.android.ugc.aweme.property.RecordDurationNewTextStyle;
import com.ss.android.ugc.aweme.property.StudioCreateCameraSpecificationsRecord;
import com.ss.android.ugc.aweme.shortvideo.RecordLayoutPresenter;
import com.ss.android.ugc.aweme.shortvideo.RecordListenerImpl;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoSegments;
import com.ss.android.ugc.aweme.shortvideo.edit.multiedit.helper.MultiEditMobEventHelper;
import com.ss.android.ugc.aweme.shortvideo.flowcontrol.shootsource.CameraShootSource;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.shortvideo.performance.AVPerformance;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleDialogFactory;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import com.ss.android.ugc.aweme.shortvideo.widget.ProgressSegmentView;
import com.ss.android.ugc.aweme.utils.CameraVBoost;
import com.ss.android.ugc.aweme.utils.ViewExtentionKt;
import com.ss.android.ugc.aweme.widgetcompat.RemoteImageView;
import com.ss.android.ugc.gamora.recorder.progress.AllInOneRecordControlProgressScene;
import com.ss.android.ugc.tools.view.style.StyleTextView;
import com.ss.ttm.player.MediaPlayer;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.ALambdaS489S0200000_16;
import kotlin.jvm.internal.ALambdaS847S0100000_16;
import kotlin.jvm.internal.ALambdaS900S0100000_16;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.reflect.KProperty;

/* loaded from: classes9.dex */
public final class AllInOneRecordControlProgressScene extends Scene implements InterfaceC680210QfQ {
    public static final /* synthetic */ KProperty<Object>[] Z;
    public C692700QzZ A;
    public final int B;
    public final int C;
    public final int D;
    public final int E;
    public int F;
    public boolean G;
    public ObjectAnimator H;
    public ObjectAnimator I;

    /* renamed from: J, reason: collision with root package name */
    public boolean f14019J;
    public String K;
    public float L;
    public final Lazy M;
    public final C683800QlD N;

    /* renamed from: O, reason: collision with root package name */
    public final C680150QfK f14020O;
    public final C680150QfK P;
    public final C680150QfK Q;
    public final C680310Qfa R;
    public final C680680QgB S;
    public final C680760QgJ T;
    public final C682430Qj0 U;
    public final C680160QfL V;
    public final C680160QfL W;

    /* renamed from: X, reason: collision with root package name */
    public final C680160QfL f14021X;

    /* renamed from: Y, reason: collision with root package name */
    public final C680160QfL f14022Y;
    public final ObjectContainer a;
    public final C683270QkM b;
    public C0R00 c;
    public ProgressSegmentView d;
    public View e;
    public View f;
    public ImageView g;
    public ImageView h;
    public ViewGroup i;
    public View j;
    public ImageView k;
    public View l;

    /* renamed from: m, reason: collision with root package name */
    public ViewGroup f14023m;
    public ViewGroup n;
    public View o;
    public StyleTextView p;
    public StyleTextView q;
    public StyleTextView r;
    public FrameLayout s;

    /* renamed from: t, reason: collision with root package name */
    public FrameLayout f14024t;
    public ImageView u;
    public FrameLayout v;
    public FrameLayout w;
    public RemoteImageView x;
    public InterfaceC428000Gjb y;
    public RecordLayoutPresenter z;

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    public final C0R00 Ie() {
        C0R00 c0r00 = this.c;
        if (c0r00 != null) {
            return c0r00;
        }
        Intrinsics.throwUninitializedPropertyAccessException("recordLayout");
        return null;
    }

    public final InterfaceC692890Qzs LLJLLL() {
        return (InterfaceC692890Qzs) this.Q.getValue(this, Z[3]);
    }

    public final void LLLII() {
        C690170QvU.LJ(this, InterfaceC692890Qzs.class, new ALambdaS900S0100000_16(this, MediaPlayer.MEDIA_PLAYER_OPTION_CODECPOOL_RESPONSE));
    }

    public final ShortVideoContext getShortVideoContext() {
        return (ShortVideoContext) this.f14020O.getValue(this, Z[1]);
    }

    public final void LLLFF() {
        StyleTextView styleTextView = this.r;
        if (styleTextView != null) {
            styleTextView.setVisibility(8);
        }
        StyleTextView styleTextView2 = this.r;
        if (styleTextView2 != null) {
            styleTextView2.setText("");
        }
    }

    @Override // com.bytedance.scene.Scene
    public final void onResume() {
        super.onResume();
        Ie().LJIILJJIL();
        if (getShortVideoContext().LJJIJIIJIL()) {
            LLLFF();
        }
    }

    @Override // com.bytedance.scene.Scene
    public final void onStop() {
        super.onStop();
        InterfaceC428000Gjb interfaceC428000Gjb = this.y;
        if (interfaceC428000Gjb != null) {
            Intrinsics.checkNotNull(interfaceC428000Gjb);
            if (interfaceC428000Gjb.isShowing()) {
                InterfaceC428000Gjb interfaceC428000Gjb2 = this.y;
                Intrinsics.checkNotNull(interfaceC428000Gjb2);
                interfaceC428000Gjb2.dismiss();
            }
        }
    }

    public final boolean LLL() {
        ShortVideoSegments shortVideoSegmentsLJI = getShortVideoContext().LJI();
        if ((shortVideoSegmentsLJI == null || shortVideoSegmentsLJI.isEmpty()) && getShortVideoContext().LJII() == 0 && !getShortVideoContext().b.k) {
            return false;
        }
        return true;
    }

    public final boolean LLLIIIIL() {
        if (!getShortVideoContext().b.k) {
            if (getShortVideoContext().LJJIJLIJ() || ((Boolean) RecordDurationNewTextStyle.LIZ.getValue()).booleanValue()) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void LLJJIJIIJIL() {
        ViewGroup.LayoutParams layoutParams;
        FrameLayout.LayoutParams layoutParams2;
        float fLIZ;
        ProgressSegmentView progressSegmentView = this.d;
        if (progressSegmentView != null) {
            layoutParams = progressSegmentView.getLayoutParams();
        } else {
            layoutParams = null;
        }
        if ((layoutParams instanceof FrameLayout.LayoutParams) && (layoutParams2 = (FrameLayout.LayoutParams) layoutParams) != null) {
            int iLLJLIL = LLJLIL(null);
            if (StudioCreateCameraSpecificationsRecord.LIZ()) {
                fLIZ = C04AB.LIZ(getApplicationContext(), 76.0f);
            } else {
                fLIZ = C04AB.LIZ(getApplicationContext(), 100.0f);
            }
            int i = (int) fLIZ;
            if (iLLJLIL != layoutParams2.bottomMargin || layoutParams2.leftMargin != 0 || layoutParams2.width != i || layoutParams2.height != i) {
                layoutParams2.bottomMargin = iLLJLIL;
                layoutParams2.leftMargin = 0;
                layoutParams2.width = i;
                layoutParams2.height = i;
                ProgressSegmentView progressSegmentView2 = this.d;
                if (progressSegmentView2 != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(progressSegmentView2, layoutParams2);
                }
            }
        }
    }

    @Override // com.bytedance.scene.Scene
    public final void onDestroyView() {
        C692700QzZ c692700QzZ;
        super.onDestroyView();
        Object objLJII = this.a.LJII(null, InterfaceC419010GOi.class);
        Intrinsics.checkNotNullExpressionValue(objLJII, "this.get(ALSInternalLazy…ApiComponent::class.java)");
        InterfaceC692800Qzj interfaceC692800Qzj = (InterfaceC692800Qzj) ((InterfaceC419010GOi) objLJII).B41(InterfaceC690700QwL.class);
        if ((interfaceC692800Qzj instanceof InterfaceC692800Qzj) && (c692700QzZ = this.A) != null) {
            Intrinsics.checkNotNull(c692700QzZ);
            interfaceC692800Qzj.LLJJJ(c692700QzZ);
        }
        RecordLayoutPresenter recordLayoutPresenter = this.z;
        if (recordLayoutPresenter != null) {
            recordLayoutPresenter.LJIIIZ.dispose();
            recordLayoutPresenter.LJIIIZ.clear();
        }
        ProgressSegmentView progressSegmentView = this.d;
        if (progressSegmentView != null) {
            progressSegmentView.A.removeAllUpdateListeners();
            progressSegmentView.B.removeAllUpdateListeners();
        }
    }

    public final void ui() {
        ShortVideoSegments shortVideoSegmentsLJI = getShortVideoContext().LJI();
        boolean z = true;
        if ((shortVideoSegmentsLJI == null || shortVideoSegmentsLJI.isEmpty()) && getShortVideoContext().LJII() == 0 && !getShortVideoContext().b.k) {
            z = false;
        }
        if (getShortVideoContext().x2 != 15 && z) {
            LLLII();
            ProgressSegmentView progressSegmentView = this.d;
            if (progressSegmentView != null) {
                progressSegmentView.setVisibility(0);
            }
            Ie().LJ();
        }
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(AllInOneRecordControlProgressScene.class, "musicRootApi", "getMusicRootApi()Lcom/ss/android/ugc/gamora/recorder/choosemusic/groupedfeatureapi/RecordMusicRootApiComponent;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(AllInOneRecordControlProgressScene.class, "shortVideoContext", "getShortVideoContext()Lcom/ss/android/ugc/aweme/shortvideo/ShortVideoContext;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(AllInOneRecordControlProgressScene.class, "cameraApiComponent", "getCameraApiComponent()Lcom/bytedance/creativex/recorder/camera/api/CameraApiComponent;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(AllInOneRecordControlProgressScene.class, "recordControlApi", "getRecordControlApi()Lcom/bytedance/creativex/recorder/camera/api/RecordControlApi;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(AllInOneRecordControlProgressScene.class, "recordLogic", "getRecordLogic()Lcom/ss/android/ugc/aweme/shortvideo/record/RecordLogicCallbackApi;", 0);
        Reflection.property1(propertyReference1Impl5);
        PropertyReference1Impl propertyReference1Impl6 = new PropertyReference1Impl(AllInOneRecordControlProgressScene.class, "stickerRootApi", "getStickerRootApi()Lcom/ss/android/ugc/aweme/sticker/root/StickerRootApiComponent;", 0);
        Reflection.property1(propertyReference1Impl6);
        PropertyReference1Impl propertyReference1Impl7 = new PropertyReference1Impl(AllInOneRecordControlProgressScene.class, "recordPermissionApi", "getRecordPermissionApi()Lcom/ss/android/ugc/aweme/shortvideo/ui/component/RecordPermissionApi;", 0);
        Reflection.property1(propertyReference1Impl7);
        PropertyReference1Impl propertyReference1Impl8 = new PropertyReference1Impl(AllInOneRecordControlProgressScene.class, "quickUploadApi", "getQuickUploadApi()Lcom/ss/android/ugc/aweme/familiar/quickupload/QuickUploadApi;", 0);
        Reflection.property1(propertyReference1Impl8);
        PropertyReference1Impl propertyReference1Impl9 = new PropertyReference1Impl(AllInOneRecordControlProgressScene.class, "bottomTabRootApi", "getBottomTabRootApi()Lcom/ss/android/ugc/gamora/recorder/bottom/root/RecordBottomRootApiComponent;", 0);
        Reflection.property1(propertyReference1Impl9);
        PropertyReference1Impl propertyReference1Impl10 = new PropertyReference1Impl(AllInOneRecordControlProgressScene.class, "shootModeManageApi", "getShootModeManageApi()Lcom/ss/android/ugc/aweme/shortvideo/shootmode/ShootModeManageApi;", 0);
        Reflection.property1(propertyReference1Impl10);
        PropertyReference1Impl propertyReference1Impl11 = new PropertyReference1Impl(AllInOneRecordControlProgressScene.class, "aigcEffectApi", "getAigcEffectApi()Lcom/ss/android/ugc/gamora/recorder/aigc/AIGCEffectApi;", 0);
        Reflection.property1(propertyReference1Impl11);
        PropertyReference1Impl propertyReference1Impl12 = new PropertyReference1Impl(AllInOneRecordControlProgressScene.class, "countDownApi", "getCountDownApi()Lcom/ss/android/ugc/aweme/shortvideo/countdown/CountDownApi;", 0);
        Reflection.property1(propertyReference1Impl12);
        Z = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5, propertyReference1Impl6, propertyReference1Impl7, propertyReference1Impl8, propertyReference1Impl9, propertyReference1Impl10, propertyReference1Impl11, propertyReference1Impl12};
    }

    public final void LLJZIJLIL() {
        CameraShootSource cameraShootSource;
        if (getShortVideoContext().b.k && getShortVideoContext().LJII() < getShortVideoContext().LJIILIIL()) {
            CreativeStyleToastFactory.LIZJ(getActivity(), C739390Ssg.LIZJ(R.string.__res_0x7f112a01));
            return;
        }
        if (getShortVideoContext().S5 != null && getShortVideoContext().S5.getClips().size() > getShortVideoContext().LIZLLL().size()) {
            CreativeStyleToastFactory.LIZJ(getActivity(), C739390Ssg.LIZJ(R.string.__res_0x7f118bb4));
            return;
        }
        if (getShortVideoContext().b.k) {
            MultiEditMobEventHelper.LIZJ(getShortVideoContext().LJI().size());
        }
        AVPerformance.a.start("av_video_edit_first_frame", "splitRecordToEditStart");
        LLJLLL().NT0().LIZIZ();
        CameraVBoost.LIZ();
        RecordLayoutPresenter recordLayoutPresenter = this.z;
        if (recordLayoutPresenter == null || (cameraShootSource = recordLayoutPresenter.LJII) == null || !cameraShootSource.LIZLLL()) {
            LLJLLL().C80(null);
        }
        if (C689980QvB.LIZIZ != null) {
            C689980QvB.LIZIZ = null;
        }
    }

    public final void h9(boolean z) {
        int i;
        if (this.c == null) {
            return;
        }
        C0R00 c0r00Ie = Ie();
        if (z) {
            i = 1;
        } else {
            i = 4;
        }
        c0r00Ie.setImportantForAccessibility(i);
        if (!z) {
            Ie().performAccessibilityAction(128, null);
        }
    }

    public final void LLJJJ(boolean z) {
        DistinctMutableLiveState distinctMutableLiveState;
        Object objLJII = this.a.LJII(null, InterfaceC419010GOi.class);
        Intrinsics.checkNotNullExpressionValue(objLJII, "this.get(ALSInternalLazy…ApiComponent::class.java)");
        AllInOneRecordControlProgressComponent allInOneRecordControlProgressComponent = (AllInOneRecordControlProgressComponent) ((InterfaceC419010GOi) objLJII).B41(AllInOneRecordControlProgressComponent.class);
        if (allInOneRecordControlProgressComponent != null && (distinctMutableLiveState = allInOneRecordControlProgressComponent.u) != null) {
            distinctMutableLiveState.LJFF(Boolean.valueOf(z));
        }
        StyleTextView styleTextView = this.p;
        if (styleTextView != null) {
            ViewExtentionKt.LIZIZ(styleTextView, z);
        }
    }

    public final int LLJJL(Pair<Boolean, Boolean> pair) {
        int i;
        if (pair == null) {
            C689040Qtf<Pair<Boolean, Boolean>> c689040Qtf = this.b.LJIIJ;
            if (c689040Qtf != null) {
                pair = c689040Qtf.getValue();
            } else {
                pair = null;
            }
        }
        int i2 = this.C;
        int i3 = 0;
        if (pair != null && pair.getFirst().booleanValue()) {
            i = this.B;
        } else {
            i = 0;
        }
        int i4 = i2 + i;
        if (pair != null && pair.getSecond().booleanValue()) {
            i3 = this.D;
        }
        return i4 + i3;
    }

    public final int LLJLIL(Pair<Boolean, Boolean> pair) {
        int i;
        if (pair == null) {
            C689040Qtf<Pair<Boolean, Boolean>> c689040Qtf = this.b.LJIIJ;
            if (c689040Qtf != null) {
                pair = c689040Qtf.getValue();
            } else {
                pair = null;
            }
        }
        int i2 = this.C;
        int i3 = 0;
        if (pair != null && pair.getFirst().booleanValue()) {
            i = this.B;
        } else {
            i = 0;
        }
        int i4 = i2 + i;
        if (pair != null && pair.getSecond().booleanValue()) {
            i3 = this.D;
        }
        return i4 + i3;
    }

    public final String LLJLLIL(float f) {
        Pair pair = (Pair) this.M.getValue();
        Locale locale = (Locale) pair.getFirst();
        Object second = pair.getSecond();
        Intrinsics.checkNotNullExpressionValue(second, "component2(...)");
        float f2 = 60;
        String str = String.format(locale, (String) second, Arrays.copyOf(new Object[]{Integer.valueOf((int) (f / f2)), Integer.valueOf((int) (f % f2))}, 2));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    public final String LLJJIJIL(int i) {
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

    public final void LLJJJIL(View v) {
        Intrinsics.checkNotNullParameter(v, "v");
        InterfaceC428000Gjb interfaceC428000Gjb = this.y;
        if (interfaceC428000Gjb != null) {
            Intrinsics.checkNotNull(interfaceC428000Gjb);
            if (interfaceC428000Gjb.isShowing() && !LLJLLL().CY()) {
                return;
            }
        }
        C1DRD c1drd = new C1DRD();
        c1drd.LIZ.LIZ = getResources().getString(R.string.__res_0x7f11232e);
        c1drd.LIZIZ(getResources().getString(R.string.__res_0x7f11230c), new DialogInterface.OnClickListener() { // from class: com.ss.android.ugc.gamora.recorder.progress.AllInOneRecordControlProgressScene$clickDeleteLast$dialogBuilder$1
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                if (this.a.getLifecycle().getCurrentState() == Lifecycle.State.DESTROYED) {
                    return;
                }
                CreativeMonitorExperiment.LJII("delete_clip", new ALambdaS900S0100000_16(this.a, 1312));
                this.a.LLJLLL().on0(new C0R50("delete last fragment"));
                List<String> _segmentsBeautyInfoList = BeautyInfoBuriedPoint.LIZIZ;
                Intrinsics.checkNotNullExpressionValue(_segmentsBeautyInfoList, "_segmentsBeautyInfoList");
                CollectionsKt__MutableCollectionsKt.removeLastOrNull(_segmentsBeautyInfoList);
                CollectionsKt__MutableCollectionsKt.removeLastOrNull(BeautyInfoBuriedPoint.LIZJ);
            }
        });
        c1drd.LIZ(getResources().getString(R.string.__res_0x7f110cca), new ACListenerS543S0100000_16(this, 26));
        Activity activity = getActivity();
        if (activity != null) {
            InterfaceC428000Gjb interfaceC428000GjbLIZ = CreativeStyleDialogFactory.LIZ(activity, 1407, c1drd);
            interfaceC428000GjbLIZ.show();
            this.y = interfaceC428000GjbLIZ;
        }
    }

    public final int LLLIIL(int i) {
        int iDip2Px;
        int iDip2Px2;
        if (StudioCreateCameraSpecificationsRecord.LIZ()) {
            iDip2Px = i + ((int) UIUtils.dip2Px(getActivity(), 76.0f)) + ((int) UIUtils.dip2Px(getActivity(), 16.0f));
            iDip2Px2 = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 24, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        } else {
            iDip2Px = i + ((int) UIUtils.dip2Px(getActivity(), 100.0f));
            iDip2Px2 = (int) UIUtils.dip2Px(getActivity(), 16.0f);
        }
        return iDip2Px + iDip2Px2;
    }

    /* JADX WARN: Type inference failed for: r0v172, types: [X.0QzZ] */
    @Override // com.bytedance.scene.Scene
    public final void onActivityCreated(Bundle bundle) {
        int i;
        View view;
        C692300Qyv c692300QyvD11;
        C694510R5y c694510R5yR0;
        super.onActivityCreated(bundle);
        ProgressSegmentView progressSegmentView = (ProgressSegmentView) requireViewById(R.id.dma);
        this.d = progressSegmentView;
        if (progressSegmentView != null) {
            progressSegmentView.setVisibility(0);
        }
        this.v = (FrameLayout) requireViewById(R.id.e7m);
        this.w = (FrameLayout) requireViewById(R.id.e7n);
        this.x = (RemoteImageView) requireViewById(R.id.y4o);
        boolean zLIZIZ = RecordCameraFlowRefactor.LIZIZ();
        int i2 = R.id.ajv;
        if (zLIZIZ) {
            i = R.id.ajv;
        } else {
            i = R.id.r8w;
        }
        View viewRequireViewById = requireViewById(i);
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById, "requireViewById(...)");
        C0R00 c0r00 = (C0R00) viewRequireViewById;
        Intrinsics.checkNotNullParameter(c0r00, "<set-?>");
        this.c = c0r00;
        Ie().setShortVideoContext(getShortVideoContext());
        Ie().setVisibility(0);
        if (C686960QqJ.LIZ(null)) {
            this.A = new InterfaceC688490Qsm() { // from class: X.0QzZ
                @Override // X.InterfaceC688490Qsm
                public final void LIZ() {
                    this.LIZ.getShortVideoContext().k6 = true;
                    this.LIZ.Ie().LJIJJLI(3);
                }

                @Override // X.InterfaceC688490Qsm
                public final void LIZIZ() {
                    this.LIZ.getShortVideoContext().k6 = false;
                    this.LIZ.getShortVideoContext().l6 = false;
                    this.LIZ.Ie().LJIJJLI(6);
                }

                @Override // X.InterfaceC688490Qsm
                public final void LIZLLL() {
                    this.LIZ.getShortVideoContext().k6 = true;
                    this.LIZ.getShortVideoContext().l6 = true;
                    this.LIZ.Ie().LJIJJLI(5);
                }

                @Override // X.InterfaceC688490Qsm
                public final boolean LIZJ() {
                    InterfaceC688810QtI interfaceC688810QtIIH0;
                    C692300Qyv<Boolean> c692300QyvEa;
                    if (!this.LIZ.Ie().LJIIIIZZ()) {
                        return false;
                    }
                    AllInOneRecordControlProgressScene allInOneRecordControlProgressScene = this.LIZ;
                    C683800QlD c683800QlD = allInOneRecordControlProgressScene.N;
                    KProperty<Object>[] kPropertyArr = AllInOneRecordControlProgressScene.Z;
                    InterfaceC685810QoS interfaceC685810QoS = (InterfaceC685810QoS) c683800QlD.getValue(allInOneRecordControlProgressScene, kPropertyArr[0]);
                    if (interfaceC685810QoS == null || (interfaceC688810QtIIH0 = interfaceC685810QoS.IH0()) == null || (c692300QyvEa = interfaceC688810QtIIH0.ea()) == null || !Intrinsics.areEqual(c692300QyvEa.getValue(), Boolean.FALSE)) {
                        AllInOneRecordControlProgressScene allInOneRecordControlProgressScene2 = this.LIZ;
                        if (allInOneRecordControlProgressScene2.N.getValue(allInOneRecordControlProgressScene2, kPropertyArr[0]) != null) {
                            return false;
                        }
                    }
                    return true;
                }
            };
        }
        this.b.LIZJ.observe(this, new AObjectS286S0100000_16(this, 831));
        this.b.LIZLLL.observe(this, new AObjectS286S0100000_16(this, 832));
        this.b.LIZIZ.observe(this, new AObjectS286S0100000_16(this, 833));
        this.b.LJFF.observe(this, new AObjectS286S0100000_16(this, 834));
        this.b.LJI.observe(this, new AObjectS286S0100000_16(this, 835));
        this.b.LJII.observe(this, new AObjectS286S0100000_16(this, 836));
        this.b.LJ.observe(this, new AObjectS286S0100000_16(this, 837));
        this.b.LJIIIIZZ.observe(this, new AObjectS286S0100000_16(this, 838));
        C690170QvU.LJ(this, InterfaceC692890Qzs.class, new ALambdaS900S0100000_16(this, 1327));
        if (C686960QqJ.LIZ(null)) {
            C690170QvU.LJ(this, InterfaceC686860Qq9.class, new ALambdaS900S0100000_16(this, 1326));
        }
        if (this.b.LIZ()) {
            C690170QvU.LJ(this, InterfaceC692890Qzs.class, new ALambdaS900S0100000_16(this, 1320));
            C690170QvU.LJ(this, InterfaceC682880Qjj.class, new ALambdaS900S0100000_16(this, 1321));
            C690170QvU.LJ(this, InterfaceC685240QnX.class, new ALambdaS900S0100000_16(this, 1322));
            C690170QvU.LJ(this, InterfaceC682730QjU.class, new ALambdaS900S0100000_16(this, 1323));
            C690170QvU.LJ(this, InterfaceC690730QwO.class, new ALambdaS900S0100000_16(this, 1325));
            C680160QfL c680160QfL = this.V;
            KProperty<?>[] kPropertyArr = Z;
            InterfaceC689590QuY interfaceC689590QuY = (InterfaceC689590QuY) c680160QfL.getValue(this, kPropertyArr[8]);
            if (interfaceC689590QuY != null && (c694510R5yR0 = interfaceC689590QuY.R0()) != null) {
                c694510R5yR0.observe(this, new AObjectS286S0100000_16(this, 828));
            }
            InterfaceC687510QrC interfaceC687510QrC = (InterfaceC687510QrC) this.W.getValue(this, kPropertyArr[9]);
            if (interfaceC687510QrC != null && (c692300QyvD11 = interfaceC687510QrC.D11()) != null) {
                c692300QyvD11.observe(this, new AObjectS286S0100000_16(this, 829));
            }
            C689040Qtf<Pair<Boolean, Boolean>> c689040Qtf = this.b.LJIIJ;
            if (c689040Qtf != null) {
                c689040Qtf.observe(this, new AObjectS286S0100000_16(this, 830));
            }
        }
        this.s = (FrameLayout) requireViewById(R.id.d8f);
        requireViewById(R.id.d8g);
        this.f14024t = (FrameLayout) requireViewById(R.id.d8d);
        this.u = (ImageView) requireViewById(R.id.d8e);
        this.i = (ViewGroup) requireViewById(R.id.i_6_res_0x7f0a3fd2);
        this.j = requireViewById(R.id.y22);
        this.h = (ImageView) requireViewById(R.id.clb);
        C0R00 c0r00Ie = Ie();
        FrameLayout frameLayout = this.f14024t;
        Intrinsics.checkNotNull(frameLayout);
        c0r00Ie.setColorSchemeBackground(frameLayout);
        if (getShortVideoContext().W4) {
            Ie().LJIIZILJ();
        }
        FrameLayout frameLayout2 = this.s;
        if (frameLayout2 != null) {
            frameLayout2.bringToFront();
        }
        this.e = requireViewById(R.id.r_q_res_0x7f0a7869);
        Activity activity = getActivity();
        if (activity != null) {
            Ie().setActivity(activity);
        }
        C0R00 c0r00Ie2 = Ie();
        C680310Qfa c680310Qfa = this.R;
        KProperty<?>[] kPropertyArr2 = Z;
        c0r00Ie2.setRecordLogicCallbackApi((InterfaceC688550Qss) c680310Qfa.getValue(this, kPropertyArr2[4]));
        RecordLayoutPresenter recordLayoutPresenter = new RecordLayoutPresenter(this.a, SceneExtensionsKt.LIZ(this), (InterfaceC687550QrG) this.P.getValue(this, kPropertyArr2[2]), new ALambdaS847S0100000_16(this, 1263), getShortVideoContext(), Ie(), new ALambdaS900S0100000_16(this, 1328), new CameraShootSource(this.a, new ALambdaS847S0100000_16(this, 1262)));
        recordLayoutPresenter.LIZ();
        this.z = recordLayoutPresenter;
        if (StudioCreateCameraSpecificationsRecord.LIZ() && (view = this.e) != null) {
            view.setVisibility(8);
        }
        C689040Qtf<Pair<Boolean, Boolean>> c689040Qtf2 = this.b.LJIIJ;
        if (c689040Qtf2 != null) {
            c689040Qtf2.observe(this, new AObjectS286S0100000_16(this, 769));
        }
        C690170QvU.LJ(this, C0R03.class, new ALambdaS900S0100000_16(this, 1329));
        C690170QvU.LJ(this, InterfaceC686860Qq9.class, new ALambdaS900S0100000_16(this, 1330));
        this.f = requireViewById(R.id.muq);
        this.g = (ImageView) requireViewById(R.id.cla);
        View view2 = this.f;
        if (view2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view2, new ACListenerS40S0100000_2(this, 4444));
        }
        ImageView imageView = this.g;
        if (imageView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView, new AbstractViewOnClickListenerC693200R0x() { // from class: X.0Qzd
                @Override // X.AbstractViewOnClickListenerC693200R0x
                public final void LIZ(View v) {
                    Intrinsics.checkNotNullParameter(v, "v");
                    this.d.LLJZIJLIL();
                }
            });
        }
        View view3 = this.j;
        if (view3 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view3, new ACListenerS40S0100000_2(this, 4445));
        }
        ImageView imageView2 = this.h;
        if (imageView2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView2, new AbstractViewOnClickListenerC693200R0x() { // from class: X.0Qze
                @Override // X.AbstractViewOnClickListenerC693200R0x
                public final void LIZ(View v) {
                    Intrinsics.checkNotNullParameter(v, "v");
                    this.d.LLJZIJLIL();
                }
            });
        }
        ViewGroup viewGroup = this.i;
        if (viewGroup != null) {
            viewGroup.setVisibility(8);
        }
        ImageView imageView3 = this.g;
        if (imageView3 != null) {
            imageView3.setBackgroundResource(R.drawable.__res_0x7f084aaa);
        }
        ImageView imageView4 = this.h;
        if (imageView4 != null) {
            imageView4.setBackgroundResource(R.drawable.__res_0x7f084aaa);
        }
        if (this.b.LIZ()) {
            this.f14023m = (ViewGroup) requireViewById(R.id.yul);
            this.n = (ViewGroup) requireViewById(R.id.yt5);
            this.k = (ImageView) requireViewById(R.id.ytx);
            this.l = requireViewById(R.id.yuk);
            this.o = requireViewById(R.id.ytv);
            this.p = (StyleTextView) requireViewById(R.id._22v_res_0x7f0abc97);
            this.r = (StyleTextView) requireViewById(R.id.xwy);
            this.q = (StyleTextView) requireViewById(R.id._2ey_res_0x7f0ab8cf);
            requireViewById(R.id._21c_res_0x7f0abc5c);
            View[] viewArr = {this.f, this.j, this.o};
            AbstractViewOnClickListenerC693200R0x abstractViewOnClickListenerC693200R0x = new AbstractViewOnClickListenerC693200R0x() { // from class: X.0Qzf
                @Override // X.AbstractViewOnClickListenerC693200R0x
                public final void LIZ(View v) {
                    Intrinsics.checkNotNullParameter(v, "v");
                    this.d.LLJJJIL(v);
                }
            };
            int i3 = 0;
            do {
                View view4 = viewArr[i3];
                if (view4 != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view4, abstractViewOnClickListenerC693200R0x);
                }
                i3++;
            } while (i3 < 3);
            View[] viewArr2 = {this.g, this.h, this.k, this.l};
            AbstractViewOnClickListenerC693200R0x abstractViewOnClickListenerC693200R0x2 = new AbstractViewOnClickListenerC693200R0x() { // from class: X.0Qzg
                @Override // X.AbstractViewOnClickListenerC693200R0x
                public final void LIZ(View v) {
                    Intrinsics.checkNotNullParameter(v, "v");
                    this.d.LLJZIJLIL();
                }
            };
            int i4 = 0;
            do {
                View view5 = viewArr2[i4];
                if (view5 != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view5, abstractViewOnClickListenerC693200R0x2);
                }
                i4++;
            } while (i4 < 4);
            ViewGroup viewGroup2 = this.i;
            if (viewGroup2 != null) {
                viewGroup2.setVisibility(8);
            }
            ViewGroup viewGroup3 = this.f14023m;
            if (viewGroup3 != null) {
                viewGroup3.setVisibility(8);
            }
            ui();
            C0R00 c0r00Ie3 = Ie();
            c0r00Ie3.setOnRecordingListener(new ALambdaS847S0100000_16(this, 1256));
            c0r00Ie3.setOnRadiusChangeListener(new ALambdaS489S0200000_16(this, c0r00Ie3, 420));
            c0r00Ie3.setOnStartIdleListener(new ALambdaS847S0100000_16(this, 1257));
            c0r00Ie3.setOnIdleListener(new ALambdaS847S0100000_16(this, 1258));
            c0r00Ie3.setOnStopRecordListener(new ALambdaS847S0100000_16(this, 1259));
            c0r00Ie3.setLivePhotoMode(new ALambdaS847S0100000_16(this, 1260));
            C690170QvU.LJ(this, InterfaceC692890Qzs.class, new ALambdaS900S0100000_16(this, 1314));
            RecordLayoutPresenter recordLayoutPresenter2 = this.z;
            if (recordLayoutPresenter2 != null) {
                ALambdaS847S0100000_16 aLambdaS847S0100000_16 = new ALambdaS847S0100000_16(this, 1261);
                RecordListenerImpl recordListenerImpl = recordLayoutPresenter2.LJIIJ;
                if (recordListenerImpl != null) {
                    recordListenerImpl.j = aLambdaS847S0100000_16;
                }
            }
            this.b.LJFF.observe(this, new AObjectS286S0100000_16(this, 826));
            AObjectS286S0100000_16 aObjectS286S0100000_16 = new AObjectS286S0100000_16(this, 827);
            this.b.LIZJ.observe(this, aObjectS286S0100000_16);
            this.b.LJI.observe(this, aObjectS286S0100000_16);
            C690170QvU.LJ(this, C0RBX.class, new ALambdaS900S0100000_16(this, 1315));
            C690170QvU.LJ(this, C0R04.class, new ALambdaS900S0100000_16(this, 1318));
            C690170QvU.LJ(this, InterfaceC688630Qt0.class, new ALambdaS900S0100000_16(this, 1319));
            C690170QvU.LJ(this, InterfaceC688630Qt0.class, new ALambdaS900S0100000_16(this, 1313));
            ImageView imageView5 = this.k;
            if (imageView5 != null) {
                imageView5.setBackgroundResource(R.drawable.__res_0x7f084aaa);
            }
        }
        Integer num = this.b.LIZ;
        if (num != null && num.intValue() == 2) {
            Function4<? super InterfaceC680210QfQ, ? super LifecycleOwner, ? super Scene, ? super Integer, Unit> function4 = this.b.LJIILL;
            if (!RecordCameraFlowRefactor.LIZIZ()) {
                i2 = R.id.r8w;
            }
            function4.invoke(this, this, this, Integer.valueOf(i2));
        }
    }

    public final void sJ0(boolean z, boolean z2) {
        if (z) {
            if (z2) {
                FrameLayout frameLayout = this.w;
                if (frameLayout != null) {
                    C682680QjP.LIZ(frameLayout);
                    return;
                }
                return;
            }
            FrameLayout frameLayout2 = this.w;
            if (frameLayout2 == null) {
                return;
            }
            frameLayout2.setVisibility(0);
            return;
        }
        if (z2) {
            FrameLayout frameLayout3 = this.w;
            if (frameLayout3 == null) {
                return;
            }
            C682680QjP.LIZIZ(frameLayout3);
            return;
        }
        FrameLayout frameLayout4 = this.w;
        if (frameLayout4 == null) {
            return;
        }
        frameLayout4.setVisibility(4);
    }

    public AllInOneRecordControlProgressScene(ObjectContainer diContainer, C683270QkM config) {
        int iRoundToInt;
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(config, "config");
        this.a = diContainer;
        this.b = config;
        this.B = C2276541Dwv.LIZIZ();
        this.C = C2276541Dwv.LIZJ();
        this.D = C2276541Dwv.LIZ();
        if (StudioCreateCameraSpecificationsRecord.LIZ()) {
            iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 12, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        } else {
            iRoundToInt = 0;
        }
        this.E = iRoundToInt;
        this.K = "";
        this.L = -1.0f;
        this.M = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 1255));
        this.N = new C683800QlD(diContainer);
        this.f14020O = C680170QfM.LIZ(diContainer, ShortVideoContext.class);
        this.P = C680170QfM.LIZ(diContainer, InterfaceC687550QrG.class);
        this.Q = C680170QfM.LIZ(diContainer, InterfaceC692890Qzs.class);
        this.R = new C680310Qfa(diContainer);
        this.S = new C680680QgB(diContainer);
        this.T = new C680760QgJ(diContainer);
        this.U = new C682430Qj0(diContainer);
        this.V = C680170QfM.LIZIZ(diContainer, InterfaceC689590QuY.class);
        this.W = C680170QfM.LIZIZ(diContainer, InterfaceC687510QrC.class);
        this.f14021X = C680170QfM.LIZIZ(diContainer, C0RBX.class);
        this.f14022Y = C680170QfM.LIZIZ(diContainer, InterfaceC692690QzY.class);
    }

    @Override // com.bytedance.scene.Scene
    public final View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle bundle) throws Throwable {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        int i;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        FrameLayout.LayoutParams layoutParams;
        FrameLayout.LayoutParams layoutParams2;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Intrinsics.checkNotNullParameter(container, "container");
        C683270QkM c683270QkM = this.b;
        if (c683270QkM.LJIILJJIL) {
            int i2 = c683270QkM.LJIILIIL;
            Activity activityRequireActivity = requireActivity();
            Intrinsics.checkNotNullExpressionValue(activityRequireActivity, "requireActivity(...)");
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = C687690QrU.LIZIZ(i2, activityRequireActivity);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, c683270QkM.LJIILIIL, container, false);
        }
        if (!this.b.LIZ()) {
            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
            return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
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
        if (RecordCameraFlowRefactor.LIZIZ()) {
            i = R.id.ajv;
        } else {
            i = R.id.r8w;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, i);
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
}
