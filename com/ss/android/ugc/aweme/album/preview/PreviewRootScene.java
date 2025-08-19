package com.ss.android.ugc.aweme.album.preview;

import X.AbstractC2274651Dts;
import X.C0QOO;
import X.C0QOS;
import X.C0QOT;
import X.C0QQO;
import X.C0RE4;
import X.C2268221DjV;
import X.C2275051DuW;
import X.C298490BgC;
import X.C673770QOe;
import X.C673800QOh;
import X.C682030QiM;
import X.C692300Qyv;
import X.InterfaceC676270QXu;
import android.app.Activity;
import android.content.Context;
import android.graphics.Color;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.LinearLayout;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager.widget.PagerAdapter;
import com.GlobalProxyLancet;
import com.bytedance.als.dsl.AlsDSLKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.bytedance.scene.ktx.SceneExtensionsKt;
import com.bytedance.scene.navigation.NavigationScene;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.album.PreviewSmartVideoBanCondition;
import com.ss.android.ugc.aweme.album.model.AlbumComposerFlow;
import com.ss.android.ugc.aweme.album.model.AvAlbumModel;
import com.ss.android.ugc.aweme.album.model.ChooseMediaViewModel;
import com.ss.android.ugc.aweme.album.model.MyMediaModel;
import com.ss.android.ugc.aweme.album.preview.PreviewRootScene;
import com.ss.android.ugc.aweme.album.ui.mixed.api.VideoImageMixedBaseAdapter;
import com.ss.android.ugc.aweme.album.utils.AlbumExtensionKt;
import com.ss.android.ugc.aweme.album.utils.AvAlbumMobUtilsKt;
import com.ss.android.ugc.aweme.album.widget.SmartVideoBtn;
import com.ss.android.ugc.aweme.property.AlbumPreviewCleanScreenPlan;
import com.ss.android.ugc.aweme.property.AlbumPreviewPlayControl;
import com.ss.android.ugc.aweme.services.composer.common.Creation;
import com.ss.android.ugc.aweme.services.composer.flow.FlowAlbum;
import com.ss.android.ugc.aweme.services.composer.flow.FlowConfig;
import com.ss.android.ugc.aweme.services.composer.flow.FlowControl;
import com.ss.android.ugc.aweme.services.composer.flow.service.IFlowControlUIAlbum;
import com.ss.android.ugc.aweme.setting.SmartVideoEntrance;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import com.ss.android.ugc.aweme.template.ExtensionKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.tools.utils.MobUtilsKt;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import java.util.List;
import kotlin.KotlinNothingValueException;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS314S0000000_16;
import kotlin.jvm.internal.ALambdaS80S0110000_9;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes9.dex */
public final class PreviewRootScene extends AbstractC2274651Dts implements InterfaceC676270QXu {
    public static C0QOO W;
    public ViewGroup A;
    public ChooseMediaViewModel B;
    public VideoImageMixedBaseAdapter C;
    public ShortVideoContext D;
    public FlowControl E;
    public IFlowControlUIAlbum F;
    public boolean G;
    public Scene H;
    public boolean I;

    /* renamed from: J, reason: collision with root package name */
    public final C692300Qyv<Boolean> f8579J;
    public final C692300Qyv<Boolean> K;
    public final long L;
    public final Lazy M;
    public ViewGroup N;

    /* renamed from: O, reason: collision with root package name */
    public DmtTextView f8580O;
    public DmtTextView P;
    public boolean Q;
    public boolean R;
    public boolean S;
    public boolean T;
    public float U;
    public boolean V;
    public boolean a = true;
    public int b = -1;
    public PreviewGestureViewPager c;
    public View d;
    public View e;
    public View f;
    public View g;
    public ViewStub h;
    public ViewGroup i;
    public DmtTextView j;
    public DmtTextView k;
    public DmtTextView l;

    /* renamed from: m, reason: collision with root package name */
    public ViewGroup f8581m;
    public View n;
    public View o;
    public DmtTextView p;
    public LinearLayout q;
    public DmtTextView r;
    public LinearLayout s;

    /* renamed from: t, reason: collision with root package name */
    public RecyclerView f8582t;
    public SmartVideoBtn u;
    public DmtTextView v;
    public LinearLayout w;
    public DmtTextView x;
    public View y;
    public View z;

    @Override // X.InterfaceC676270QXu
    public final boolean Z1() {
        return this.a;
    }

    @Override // X.InterfaceC676270QXu
    public final C692300Qyv g2() {
        return this.f8579J;
    }

    @Override // X.InterfaceC676270QXu
    public final ShortVideoContext getShortVideoContext() {
        return this.D;
    }

    @Override // X.InterfaceC676270QXu
    public final C692300Qyv k2() {
        return this.K;
    }

    /* JADX WARN: Removed duplicated region for block: B:347:0x07db  */
    /* JADX WARN: Removed duplicated region for block: B:414:0x091f  */
    /* JADX WARN: Removed duplicated region for block: B:417:0x092a  */
    /* JADX WARN: Removed duplicated region for block: B:419:0x0938  */
    /* JADX WARN: Removed duplicated region for block: B:421:0x093c  */
    /* JADX WARN: Removed duplicated region for block: B:424:0x094e  */
    /* JADX WARN: Removed duplicated region for block: B:425:0x0952  */
    /* JADX WARN: Removed duplicated region for block: B:429:0x0960  */
    /* JADX WARN: Removed duplicated region for block: B:447:0x09b3  */
    /* JADX WARN: Removed duplicated region for block: B:470:0x0a06  */
    @Override // com.bytedance.scene.Scene
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onActivityCreated(android.os.Bundle r19) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 2729
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.album.preview.PreviewRootScene.onActivityCreated(android.os.Bundle):void");
    }

    @Override // com.bytedance.scene.Scene
    public final void onPause() {
        super.onPause();
        this.G = true;
    }

    @Override // com.bytedance.scene.Scene
    public final void onResume() {
        super.onResume();
        this.G = false;
    }

    public final View LLL() {
        View view = this.d;
        if (view != null) {
            return view;
        }
        Intrinsics.throwUninitializedPropertyAccessException("topLayout");
        return null;
    }

    public final PreviewGestureViewPager LLLFF() {
        PreviewGestureViewPager previewGestureViewPager = this.c;
        if (previewGestureViewPager != null) {
            return previewGestureViewPager;
        }
        Intrinsics.throwUninitializedPropertyAccessException("viewPager");
        return null;
    }

    @Override // X.InterfaceC676270QXu
    public final View X1() {
        C0QOO c0qoo = W;
        if (c0qoo != null) {
            return c0qoo.X1();
        }
        return null;
    }

    @Override // X.InterfaceC676270QXu
    public final AvAlbumModel getAvAlbumModel() {
        C0QOO c0qoo = W;
        if (c0qoo != null) {
            return c0qoo.getAvAlbumModel();
        }
        return null;
    }

    public final DmtTextView LLJJL() {
        DmtTextView dmtTextView;
        if (this.F != null && (dmtTextView = this.r) != null) {
            Intrinsics.checkNotNull(dmtTextView);
        } else {
            dmtTextView = this.p;
            if (dmtTextView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("nextBtn");
                return null;
            }
        }
        return dmtTextView;
    }

    public final void LLLIIIIL() {
        View view = this.g;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bottomLayout");
            view = null;
        }
        view.setVisibility(4);
        LLL().setVisibility(4);
        LLJJJ(8);
    }

    public PreviewRootScene() {
        Boolean bool = Boolean.FALSE;
        this.f8579J = new C692300Qyv<>(bool);
        this.K = new C692300Qyv<>(bool);
        this.L = SystemClock.uptimeMillis();
        this.M = LazyKt__LazyJVMKt.lazy(AFLambdaS314S0000000_16.get$arr$(99));
        this.U = 1.0f;
        this.V = true;
    }

    @Override // X.InterfaceC676270QXu
    public final void LIZIZ() {
        if (c2()) {
            if (LLLL()) {
                Boolean value = this.f8579J.getValue();
                Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
                this.I = value.booleanValue();
            }
            this.f8579J.LJFF(Boolean.TRUE);
        }
        LLLIIIIL();
    }

    public final View LLJJJIL() {
        View view;
        DmtTextView dmtTextView;
        if (this.F != null && (dmtTextView = this.r) != null) {
            Intrinsics.checkNotNull(dmtTextView);
            return dmtTextView;
        }
        C0QOO c0qoo = W;
        boolean z = false;
        if (c0qoo != null && c0qoo.getPreviewType() == 4) {
            z = true;
        }
        if (z) {
            view = this.p;
            if (view == null) {
                Intrinsics.throwUninitializedPropertyAccessException("nextBtn");
                return null;
            }
        } else {
            view = this.q;
            if (view == null) {
                Intrinsics.throwUninitializedPropertyAccessException("sureBtnContainer");
                return null;
            }
        }
        return view;
    }

    public final DmtTextView LLJLIL() {
        DmtTextView dmtTextViewOJ;
        C0QOT c0qot;
        if (!this.R && getParentScene() != null) {
            this.R = true;
            ObjectContainer objectContainerLJFF = AlsDSLKt.LIZLLL(this).LJFF();
            if (objectContainerLJFF != null && (c0qot = (C0QOT) objectContainerLJFF.LJIILIIL(null, C0QOT.class)) != null) {
                dmtTextViewOJ = c0qot.OJ();
            } else {
                dmtTextViewOJ = null;
            }
            this.f8580O = dmtTextViewOJ;
        }
        DmtTextView dmtTextView = this.f8580O;
        if (dmtTextView == null && (dmtTextView = this.j) == null) {
            Intrinsics.throwUninitializedPropertyAccessException("selectIndexTxt");
            return null;
        }
        return dmtTextView;
    }

    public final DmtTextView LLJLLL() {
        DmtTextView dmtTextViewUR0;
        C0QOT c0qot;
        if (!this.S && getParentScene() != null) {
            this.S = true;
            ObjectContainer objectContainerLJFF = AlsDSLKt.LIZLLL(this).LJFF();
            if (objectContainerLJFF != null && (c0qot = (C0QOT) objectContainerLJFF.LJIILIIL(null, C0QOT.class)) != null) {
                dmtTextViewUR0 = c0qot.UR0();
            } else {
                dmtTextViewUR0 = null;
            }
            this.P = dmtTextViewUR0;
        }
        DmtTextView dmtTextView = this.P;
        if (dmtTextView == null && (dmtTextView = this.k) == null) {
            Intrinsics.throwUninitializedPropertyAccessException("selectTipTxt");
            return null;
        }
        return dmtTextView;
    }

    public final View LLJZIJLIL() {
        View view;
        ChooseMediaViewModel chooseMediaViewModel = this.B;
        if (chooseMediaViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("chooseMediaViewModel");
            chooseMediaViewModel = null;
        }
        if (!C0QQO.LJIIJJI(chooseMediaViewModel.jl1())) {
            view = this.v;
            if (view == null) {
                Intrinsics.throwUninitializedPropertyAccessException("smartVideoTextView");
                return null;
            }
        } else {
            view = this.w;
            if (view == null) {
                Intrinsics.throwUninitializedPropertyAccessException("smartVideoContainer");
                return null;
            }
        }
        return view;
    }

    public final boolean LLLIIL() {
        AvAlbumModel avAlbumModel;
        C0QOO c0qoo = W;
        if (c0qoo != null && (avAlbumModel = c0qoo.getAvAlbumModel()) != null && !avAlbumModel.C2) {
            return false;
        }
        ChooseMediaViewModel chooseMediaViewModel = this.B;
        if (chooseMediaViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("chooseMediaViewModel");
            chooseMediaViewModel = null;
        }
        if (!C0QQO.LIZLLL(Integer.valueOf(chooseMediaViewModel.jl1()))) {
            return true;
        }
        return false;
    }

    public final void LLLIILIL() {
        C673770QOe c673770QOe;
        List<MyMediaModel> list;
        MyMediaModel myMediaModel;
        PagerAdapter adapter = LLLFF().getAdapter();
        ChooseMediaViewModel chooseMediaViewModel = null;
        if ((adapter instanceof C673770QOe) && (c673770QOe = (C673770QOe) adapter) != null && (list = c673770QOe.d) != null && (myMediaModel = (MyMediaModel) CollectionsKt___CollectionsKt.getOrNull(list, LLLFF().getCurrentItem())) != null) {
            ChooseMediaViewModel chooseMediaViewModel2 = this.B;
            if (chooseMediaViewModel2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("chooseMediaViewModel");
            } else {
                chooseMediaViewModel = chooseMediaViewModel2;
            }
            chooseMediaViewModel.gl1(myMediaModel);
        }
    }

    public final boolean LLLL() {
        if (c2() && ((Boolean) AlbumPreviewCleanScreenPlan.LIZIZ.getValue()).booleanValue()) {
            ChooseMediaViewModel chooseMediaViewModel = this.B;
            if (chooseMediaViewModel == null) {
                Intrinsics.throwUninitializedPropertyAccessException("chooseMediaViewModel");
                chooseMediaViewModel = null;
            }
            if (chooseMediaViewModel.jl1() == 0) {
                if (Intrinsics.areEqual(C0QQO.LIZIZ, "direct_shoot") || Intrinsics.areEqual(C0QQO.LIZIZ, "direct_shoot_long_press")) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return false;
    }

    @Override // X.InterfaceC676270QXu
    public final View Y1() {
        View view;
        C0QOO c0qoo = W;
        boolean z = false;
        if (c0qoo != null && c0qoo.getPreviewType() == 4) {
            z = true;
        }
        if (z) {
            view = this.y;
            if (view == null) {
                Intrinsics.throwUninitializedPropertyAccessException("bigSureTextLayout");
                return null;
            }
        } else {
            view = this.z;
            if (view == null) {
                Intrinsics.throwUninitializedPropertyAccessException("defaultBottomContainer");
                return null;
            }
        }
        return view;
    }

    @Override // X.InterfaceC676270QXu
    public final void onExit() {
        Intrinsics.checkNotNullParameter(this, "<this>");
        NavigationScene navigationSceneLIZ = C682030QiM.LIZ(this);
        if (navigationSceneLIZ != null && Intrinsics.areEqual(navigationSceneLIZ.LLJZIJLIL(), this)) {
            C0QOO c0qoo = W;
            if (c0qoo != null) {
                c0qoo.LIZIZ();
            }
            C0QOS c0qos = new C0QOS();
            C2275051DuW c2275051DuW = new C2275051DuW();
            c0qos.LIZ = c2275051DuW;
            navigationSceneLIZ.LLLIILIL(new C673800QOh(c2275051DuW, c0qos.LIZIZ));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0043  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x004b  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0056  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LLLILZJ() {
        /*
            r4 = this;
            com.ss.android.ugc.aweme.album.ui.mixed.api.VideoImageMixedBaseAdapter r0 = r4.C
            r3 = 0
            if (r0 == 0) goto L58
            java.util.List r2 = r0.LLLLLLLLL()
            if (r2 == 0) goto L11
            boolean r0 = r2.isEmpty()
            if (r0 == 0) goto L3d
        L11:
            com.ss.android.ugc.aweme.album.preview.PreviewGestureViewPager r0 = r4.LLLFF()
            androidx.viewpager.widget.PagerAdapter r1 = r0.getAdapter()
            boolean r0 = r1 instanceof X.C673770QOe
            if (r0 == 0) goto L37
            X.0QOe r1 = (X.C673770QOe) r1
            if (r1 == 0) goto L37
            java.util.List<com.ss.android.ugc.aweme.album.model.MyMediaModel> r1 = r1.d
            if (r1 == 0) goto L37
            com.ss.android.ugc.aweme.album.preview.PreviewGestureViewPager r0 = r4.LLLFF()
            int r0 = r0.getCurrentItem()
            java.lang.Object r0 = kotlin.collections.CollectionsKt.getOrNull(r1, r0)
            if (r0 == 0) goto L37
            java.util.List r2 = kotlin.collections.CollectionsKt.listOf(r0)
        L37:
            if (r2 != 0) goto L3d
            java.util.List r2 = kotlin.collections.CollectionsKt.emptyList()
        L3d:
            com.ss.android.ugc.aweme.album.model.AvAlbumModel r0 = r4.getAvAlbumModel()
            if (r0 == 0) goto L56
            com.ss.android.ugc.aweme.shortvideo.ShortVideoContext r1 = r0.b
        L45:
            com.ss.android.ugc.aweme.album.model.AvAlbumModel r0 = r4.getAvAlbumModel()
            if (r0 == 0) goto L51
            int r0 = r0.a
            java.lang.Integer r3 = java.lang.Integer.valueOf(r0)
        L51:
            boolean r0 = X.C0QNG.LIZ(r2, r1, r3)
            return r0
        L56:
            r1 = r3
            goto L45
        L58:
            r2 = r3
            goto L11
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.album.preview.PreviewRootScene.LLLILZJ():boolean");
    }

    public final void LLLIZZ() {
        int itemCount;
        LLL().setVisibility(0);
        View view = this.g;
        LinearLayout linearLayout = null;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bottomLayout");
            view = null;
        }
        view.setVisibility(0);
        LLJJJ(0);
        VideoImageMixedBaseAdapter videoImageMixedBaseAdapter = this.C;
        if (videoImageMixedBaseAdapter != null) {
            itemCount = videoImageMixedBaseAdapter.getItemCount();
        } else {
            itemCount = 0;
        }
        if (itemCount > 0 && LLLIIL()) {
            View view2 = this.e;
            if (view2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("topMaskWithDocker");
                view2 = null;
            }
            view2.setVisibility(0);
            LinearLayout linearLayout2 = this.s;
            if (linearLayout2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("previewDockerView");
                linearLayout2 = null;
            }
            linearLayout2.setVisibility(0);
        }
        if (c2()) {
            View view3 = this.e;
            if (view3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("topMaskWithDocker");
                view3 = null;
            }
            view3.setAlpha(1.0f);
            LinearLayout linearLayout3 = this.s;
            if (linearLayout3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("previewDockerView");
            } else {
                linearLayout = linearLayout3;
            }
            linearLayout.setAlpha(1.0f);
        }
    }

    @Override // X.InterfaceC676270QXu
    public final boolean c2() {
        if (!((Boolean) AlbumPreviewPlayControl.LIZ.getValue()).booleanValue()) {
            return false;
        }
        ShortVideoContext shortVideoContext = this.D;
        if (shortVideoContext != null && C0RE4.LIZIZ(shortVideoContext)) {
            ChooseMediaViewModel chooseMediaViewModel = this.B;
            if (chooseMediaViewModel == null) {
                Intrinsics.throwUninitializedPropertyAccessException("chooseMediaViewModel");
                chooseMediaViewModel = null;
            }
            Integer numValueOf = Integer.valueOf(chooseMediaViewModel.jl1());
            CallScope callScope = new CallScope();
            AwemePaasTargetUtilsKt.getCurrentAppTarget();
            if (!callScope.getHasMatched()) {
                callScope.getCallResult();
                if (numValueOf == null || numValueOf.intValue() != 0) {
                    return false;
                }
                if (!Intrinsics.areEqual(C0QQO.LIZIZ, "new_story") && !Intrinsics.areEqual(C0QQO.LIZIZ, "homepage_story_button")) {
                    return false;
                }
            } else {
                callScope.getCallResult();
                throw new KotlinNothingValueException();
            }
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x007b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LLLII() {
        /*
            Method dump skipped, instructions count: 249
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.album.preview.PreviewRootScene.LLLII():void");
    }

    @Override // X.InterfaceC676270QXu
    public final void LLLIIII() {
        AvAlbumModel avAlbumModel;
        C0QOO c0qoo = W;
        if (c0qoo != null && (avAlbumModel = c0qoo.getAvAlbumModel()) != null && !avAlbumModel.C2) {
            return;
        }
        ChooseMediaViewModel chooseMediaViewModel = this.B;
        View view = null;
        if (chooseMediaViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("chooseMediaViewModel");
            chooseMediaViewModel = null;
        }
        if (C0QQO.LIZLLL(Integer.valueOf(chooseMediaViewModel.jl1()))) {
            return;
        }
        if (c2()) {
            C692300Qyv<Boolean> c692300Qyv = this.f8579J;
            c692300Qyv.LJFF(Boolean.valueOf(true ^ c692300Qyv.getValue().booleanValue()));
            if (LLLL()) {
                if (this.f8579J.getValue().booleanValue()) {
                    LLLIIIIL();
                    return;
                } else {
                    LLLIZZ();
                    return;
                }
            }
        }
        ChooseMediaViewModel chooseMediaViewModel2 = this.B;
        if (chooseMediaViewModel2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("chooseMediaViewModel");
            chooseMediaViewModel2 = null;
        }
        if (C0QQO.LJIIJJI(chooseMediaViewModel2.jl1())) {
            View view2 = this.n;
            if (view2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("previewTopMask");
                view2 = null;
            }
            view2.setVisibility(8);
            View view3 = this.o;
            if (view3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("previewBottomMask");
                view3 = null;
            }
            view3.setVisibility(8);
        }
        LinearLayout linearLayout = this.s;
        if (linearLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("previewDockerView");
            linearLayout = null;
        }
        TimonTransmit.android_view_View_post(linearLayout, new Runnable() { // from class: X.0QOI
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                LinearLayout linearLayout2 = this.a.s;
                LinearLayout linearLayout3 = null;
                if (linearLayout2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("previewDockerView");
                    linearLayout2 = null;
                }
                PreviewRootScene previewRootScene = this.a;
                LinearLayout linearLayout4 = previewRootScene.s;
                if (linearLayout4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("previewDockerView");
                } else {
                    linearLayout3 = linearLayout4;
                }
                C298490BgC.LIZIZ(linearLayout2, previewRootScene.LLLILZLLLI(linearLayout3));
            }
        });
        View view4 = this.e;
        if (view4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("topMaskWithDocker");
        } else {
            view = view4;
        }
        TimonTransmit.android_view_View_post(view, new Runnable() { // from class: X.0QOJ
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                View view5 = this.a.e;
                View view6 = null;
                if (view5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("topMaskWithDocker");
                    view5 = null;
                }
                PreviewRootScene previewRootScene = this.a;
                View view7 = previewRootScene.e;
                if (view7 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("topMaskWithDocker");
                } else {
                    view6 = view7;
                }
                C298490BgC.LIZIZ(view5, previewRootScene.LLLILZLLLI(view6));
            }
        });
    }

    @Override // X.InterfaceC676270QXu
    public final void setFirstEnter(boolean z) {
        this.a = false;
    }

    public final void LLLILZ(boolean z) {
        DmtTextView dmtTextView = this.v;
        if (dmtTextView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("smartVideoTextView");
            dmtTextView = null;
        }
        dmtTextView.setEnabled(z);
    }

    @Override // X.InterfaceC676270QXu
    public final void i2(int i) {
        if (this.V) {
            this.V = false;
            Context activity = getActivity();
            if (activity == null) {
                activity = C2268221DjV.LIZIZ();
            }
            CreativeStyleToastFactory.LIZIZ(i, activity);
            SceneExtensionsKt.LIZLLL(this, new Runnable() { // from class: X.0QOX
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.V = true;
                }
            }, 2000L);
        }
    }

    public final void LLJJIJIIJIL(int i) {
        View view;
        if (i < 0) {
            return;
        }
        RecyclerView recyclerView = this.f8582t;
        RecyclerView recyclerView2 = null;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mediaRecyclerView");
            recyclerView = null;
        }
        RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition = recyclerView.findViewHolderForAdapterPosition(i);
        if (viewHolderFindViewHolderForAdapterPosition != null) {
            view = viewHolderFindViewHolderForAdapterPosition.itemView;
        } else {
            view = null;
        }
        int i2 = 0;
        if (view == null) {
            RecyclerView recyclerView3 = this.f8582t;
            if (recyclerView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mediaRecyclerView");
            } else {
                recyclerView2 = recyclerView3;
            }
            int i3 = i - 1;
            if (i3 > 0) {
                i2 = i3;
            }
            recyclerView2.scrollToPosition(i2);
            return;
        }
        RecyclerView recyclerView4 = this.f8582t;
        if (recyclerView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mediaRecyclerView");
        } else {
            recyclerView2 = recyclerView4;
        }
        int i4 = i - 1;
        if (i4 > 0) {
            i2 = i4;
        }
        recyclerView2.smoothScrollToPosition(i2);
    }

    public final String LLJLLIL(int i) {
        String string;
        String string2;
        ChooseMediaViewModel chooseMediaViewModel = this.B;
        if (chooseMediaViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("chooseMediaViewModel");
            chooseMediaViewModel = null;
        }
        if (C0QQO.LIZLLL(Integer.valueOf(chooseMediaViewModel.jl1()))) {
            Activity activity = getActivity();
            if (activity == null || (string2 = activity.getString(R.string.__res_0x7f116ba6)) == null) {
                return "";
            }
            return string2;
        }
        Activity activity2 = getActivity();
        if (activity2 == null || (string = activity2.getString(i)) == null) {
            return "";
        }
        return string;
    }

    public final void LLLJIL(boolean z) {
        DmtTextView dmtTextView = null;
        if (z) {
            ChooseMediaViewModel chooseMediaViewModel = this.B;
            if (chooseMediaViewModel == null) {
                Intrinsics.throwUninitializedPropertyAccessException("chooseMediaViewModel");
                chooseMediaViewModel = null;
            }
            AvAlbumMobUtilsKt.LJII(chooseMediaViewModel.x, true);
        }
        DmtTextView dmtTextView2 = this.x;
        if (dmtTextView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("noteTextView");
        } else {
            dmtTextView = dmtTextView2;
        }
        C298490BgC.LIZJ(dmtTextView, z, false);
    }

    public final void LLLJL(boolean z) {
        if (this.F != null && this.r != null) {
            return;
        }
        DmtTextView dmtTextView = this.v;
        ChooseMediaViewModel chooseMediaViewModel = null;
        if (dmtTextView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("smartVideoTextView");
            dmtTextView = null;
        }
        dmtTextView.setTextColor(ContextCompat.getColorStateList(requireActivity(), R.color.__res_0x7f06055f));
        ChooseMediaViewModel chooseMediaViewModel2 = this.B;
        if (chooseMediaViewModel2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("chooseMediaViewModel");
        } else {
            chooseMediaViewModel = chooseMediaViewModel2;
        }
        if (C0QQO.LJIIJJI(chooseMediaViewModel.jl1())) {
            if (!SmartVideoEntrance.supportSmartVideo()) {
                LLJZIJLIL().setVisibility(4);
                return;
            } else {
                C298490BgC.LIZJ(LLJZIJLIL(), z, false);
                return;
            }
        }
        C298490BgC.LIZJ(LLJZIJLIL(), z, true);
    }

    @Override // X.InterfaceC676270QXu
    public final void LLZLL(float f) {
        if (f == this.U) {
            return;
        }
        this.U = f;
        LLLFF().setBackgroundColor(Color.argb(Math.max(0, (int) (255 * f)), 0, 0, 0));
        if (f == 1.0f) {
            LLLIZZ();
            if (c2()) {
                this.f8579J.LJFF(Boolean.FALSE);
                return;
            }
            return;
        }
        LLLIIIIL();
        if (!c2()) {
            return;
        }
        this.f8579J.LJFF(Boolean.TRUE);
    }

    public final void LLJJJ(int i) {
        if (i != 0) {
            if (i != 4 && i != 8) {
                return;
            }
            LLJJJIL().setVisibility(i);
            return;
        }
        C0QOO c0qoo = W;
        if (c0qoo == null || AlbumExtensionKt.LJIILL(c0qoo.getAvAlbumModel()) || AlbumExtensionKt.LJIILLIIL(c0qoo.getAvAlbumModel())) {
            return;
        }
        ChooseMediaViewModel chooseMediaViewModel = this.B;
        if (chooseMediaViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("chooseMediaViewModel");
            chooseMediaViewModel = null;
        }
        if (C0QQO.LIZLLL(Integer.valueOf(chooseMediaViewModel.jl1()))) {
            return;
        }
        ChooseMediaViewModel chooseMediaViewModel2 = this.B;
        if (chooseMediaViewModel2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("chooseMediaViewModel");
            chooseMediaViewModel2 = null;
        }
        if (ExtensionKt.LJIIIIZZ(chooseMediaViewModel2.jl1())) {
            return;
        }
        ChooseMediaViewModel chooseMediaViewModel3 = this.B;
        if (chooseMediaViewModel3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("chooseMediaViewModel");
            chooseMediaViewModel3 = null;
        }
        if (ExtensionKt.LJII(chooseMediaViewModel3.jl1())) {
            return;
        }
        ChooseMediaViewModel chooseMediaViewModel4 = this.B;
        if (chooseMediaViewModel4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("chooseMediaViewModel");
            chooseMediaViewModel4 = null;
        }
        if (ExtensionKt.LIZLLL(chooseMediaViewModel4.jl1())) {
            return;
        }
        LLJJJIL().setVisibility(0);
    }

    /* JADX WARN: Code restructure failed: missing block: B:40:0x0086, code lost:
    
        if (com.ss.android.ugc.aweme.template.ExtensionKt.LJII(r5.jl1()) != false) goto L17;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LLLILZLLLI(android.view.View r7) {
        /*
            r6 = this;
            com.ss.android.ugc.aweme.album.model.ChooseMediaViewModel r0 = r6.B
            r5 = 0
            java.lang.String r4 = "chooseMediaViewModel"
            if (r0 != 0) goto Lb
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r4)
            r0 = r5
        Lb:
            int r0 = r0.jl1()
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            boolean r0 = X.C0QQO.LIZLLL(r0)
            r3 = 0
            if (r0 == 0) goto L1b
            return r3
        L1b:
            com.ss.android.ugc.aweme.album.model.ChooseMediaViewModel r0 = r6.B
            if (r0 != 0) goto L23
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r4)
            r0 = r5
        L23:
            int r0 = r0.jl1()
            boolean r0 = X.C0QQO.LJIIJJI(r0)
            r2 = 0
            r1 = 1
            if (r0 != 0) goto L3b
            com.ss.android.ugc.aweme.album.model.AvAlbumModel r0 = r6.getAvAlbumModel()
            if (r0 == 0) goto L4d
            boolean r0 = com.ss.android.ugc.aweme.album.utils.AlbumExtensionKt.LIZJ(r0)
            if (r0 != r1) goto L4d
        L3b:
            int r0 = r7.getVisibility()
            if (r0 != 0) goto L4a
            float r0 = r7.getAlpha()
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 == 0) goto L4a
            r3 = 1
        L4a:
            r0 = r3 ^ 1
            return r0
        L4d:
            boolean r0 = com.ss.android.ugc.aweme.album.settings.MaterialFollowupAlbumAbilityUnified.LIZ()
            if (r0 == 0) goto L8b
            com.ss.android.ugc.aweme.album.model.ChooseMediaViewModel r0 = r6.B
            if (r0 != 0) goto L5b
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r4)
            r0 = r5
        L5b:
            int r0 = r0.jl1()
            boolean r0 = com.ss.android.ugc.aweme.template.ExtensionKt.LJIIIIZZ(r0)
            if (r0 != 0) goto L3b
            com.ss.android.ugc.aweme.album.model.ChooseMediaViewModel r0 = r6.B
            if (r0 != 0) goto L6d
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r4)
            r0 = r5
        L6d:
            int r0 = r0.jl1()
            boolean r0 = com.ss.android.ugc.aweme.template.ExtensionKt.LIZLLL(r0)
            if (r0 != 0) goto L3b
            com.ss.android.ugc.aweme.album.model.ChooseMediaViewModel r0 = r6.B
            if (r0 != 0) goto L89
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r4)
        L7e:
            int r0 = r5.jl1()
            boolean r0 = com.ss.android.ugc.aweme.template.ExtensionKt.LJII(r0)
            if (r0 == 0) goto L8b
            goto L3b
        L89:
            r5 = r0
            goto L7e
        L8b:
            int r0 = r7.getVisibility()
            if (r0 != 0) goto L99
            float r0 = r7.getAlpha()
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 != 0) goto La4
        L99:
            com.ss.android.ugc.aweme.album.ui.mixed.api.VideoImageMixedBaseAdapter r0 = r6.C
            if (r0 == 0) goto La4
            int r0 = r0.getItemCount()
            if (r0 <= 0) goto La4
            r3 = 1
        La4:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.album.preview.PreviewRootScene.LLLILZLLLI(android.view.View):boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:131:0x0209  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x022f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LLJJIJIL(java.util.List<com.ss.android.ugc.aweme.album.model.MyMediaModel> r15) {
        /*
            Method dump skipped, instructions count: 596
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.album.preview.PreviewRootScene.LLJJIJIL(java.util.List):void");
    }

    @Override // X.InterfaceC676270QXu
    public final void W1(float f, boolean z) {
        if (c2()) {
            if (!LLLL() || !this.I) {
                LLLIZZ();
                this.f8579J.LJFF(Boolean.FALSE);
            }
        } else {
            LLLIZZ();
        }
        if (f > 1.0f) {
            CreativeMonitorExperiment.LJII(MobUtilsKt.LJJJLL(this.D, "album_zoom_in"), new ALambdaS80S0110000_9(this, z, 2));
        } else {
            if (f >= 1.0f) {
                return;
            }
            CreativeMonitorExperiment.LJII(MobUtilsKt.LJJJLL(this.D, "album_zoom_out"), new ALambdaS80S0110000_9(this, z, 2));
        }
    }

    @Override // com.bytedance.scene.Scene
    public final void onViewCreated(View view, Bundle bundle) {
        FlowControl nextFlowControl;
        AlbumComposerFlow albumComposerFlow;
        Creation creation;
        FlowConfig flowConfig;
        FlowAlbum flowAlbum;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        Bundle arguments = getArguments();
        if (arguments != null) {
            ShortVideoContext shortVideoContext = (ShortVideoContext) arguments.getParcelable("key_short_video_context");
            this.D = shortVideoContext;
            IFlowControlUIAlbum flowControlUIAlbum = null;
            String uiTag = null;
            flowControlUIAlbum = null;
            if (shortVideoContext != null && (creation = shortVideoContext.U6) != null && (flowConfig = creation.getFlowConfig()) != null && (flowAlbum = flowConfig.getFlowAlbum()) != null) {
                nextFlowControl = flowAlbum.getNextFlowControl();
            } else {
                nextFlowControl = null;
            }
            this.E = nextFlowControl;
            AvAlbumModel avAlbumModel = getAvAlbumModel();
            if (avAlbumModel != null && (albumComposerFlow = avAlbumModel.d5) != null) {
                FlowControl flowControl = this.E;
                if (flowControl != null) {
                    uiTag = flowControl.getUiTag();
                }
                flowControlUIAlbum = albumComposerFlow.getFlowControlUIAlbum(uiTag);
            }
            this.F = flowControlUIAlbum;
            String string = arguments.getString("key_ban_preview_smart_video_condition");
            if (!TextUtils.isEmpty(string)) {
                try {
                    Intrinsics.checkNotNull(string);
                    PreviewSmartVideoBanCondition.valueOf(string);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.al.ut.ban7", "papre4smaviban1con18", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        }
    }

    @Override // X.AbstractC2274651Dts, com.bytedance.scene.Scene
    public final /* bridge */ /* synthetic */ View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        return onCreateView(layoutInflater, viewGroup, bundle);
    }

    @Override // X.AbstractC2274651Dts, com.bytedance.scene.Scene
    public final ViewGroup onCreateView(LayoutInflater inflater, ViewGroup container, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Intrinsics.checkNotNullParameter(container, "container");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(requireActivity().getLayoutInflater(), R.layout.__res_0x7f0d2e67, container, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "null cannot be cast to non-null type android.view.ViewGroup");
        return (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
