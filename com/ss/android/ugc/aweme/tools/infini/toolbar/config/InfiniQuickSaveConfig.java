package com.ss.android.ugc.aweme.tools.infini.toolbar.config;

import X.C04DD;
import X.C0RDW;
import X.C0UCM;
import X.C680150QfK;
import X.C680160QfL;
import X.C680170QfM;
import X.C694510R5y;
import X.C756070TeU;
import X.C759160TjT;
import X.InterfaceC729650Scy;
import X.InterfaceC731710SgI;
import X.InterfaceC740260Su5;
import X.InterfaceC762920TpX;
import Y.AObjectS155S0100000_17;
import Y.AObjectS156S0100000_18;
import Y.AObjectS288S0100000_18;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.widget.ImageView;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.airbnb.lottie.LottieAnimationView;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.shortvideo.helper.SaveLocalExtendedKt;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import com.ss.android.ugc.aweme.sticker.template.TaskStatus;
import com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration;
import com.ss.android.ugc.aweme.tools.infini.toolbar.config.InfiniQuickSaveConfig;
import com.ss.android.ugc.aweme.utils.ThreadExtensionKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.ss.android.ugc.gamora.editor.toolbar.optimize.OptimizeEditToolbarLocalPosition;
import kotlin.jvm.internal.ALambdaS844S0100000_13;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes11.dex */
public final class InfiniQuickSaveConfig extends AbsToolbarItemConfiguration {
    public static final /* synthetic */ KProperty<Object>[] C;
    public final AObjectS156S0100000_18 A;
    public final C04DD B;

    /* renamed from: m, reason: collision with root package name */
    public final ObjectContainer f13564m;
    public final LifecycleOwner n;
    public final C680160QfL o;
    public final C680150QfK p;
    public boolean q;
    public final C680160QfL r;
    public final C680160QfL s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f13565t;
    public final InterfaceC729650Scy u;
    public final int v;
    public final AObjectS288S0100000_18 w;
    public final AObjectS156S0100000_18 x;
    public final AObjectS155S0100000_17 y;
    public final AObjectS156S0100000_18 z;

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final Float LJJIIJZLJL() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final String LJJIJL() {
        return "lottie/save_local_success_lottie_animation.json";
    }

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final int LJJIIZI() {
        return this.v;
    }

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final C0RDW LJJIJIL() {
        return OptimizeEditToolbarLocalPosition.SAVE_LOCAL;
    }

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final int LJJJ() {
        return this.v;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.f13564m;
    }

    public final CreationData LJJJJ() {
        return (CreationData) this.p.getValue(this, C[1]);
    }

    public final InterfaceC762920TpX LJJJJI() {
        return (InterfaceC762920TpX) this.o.getValue(this, C[0]);
    }

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final boolean LJ() {
        InterfaceC762920TpX interfaceC762920TpXLJJJJI = LJJJJI();
        if (interfaceC762920TpXLJJJJI != null) {
            return Intrinsics.areEqual(interfaceC762920TpXLJJJJI.Be().getValue(), Boolean.TRUE);
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final boolean LJFF() {
        InterfaceC762920TpX interfaceC762920TpXLJJJJI = LJJJJI();
        if (interfaceC762920TpXLJJJJI != null) {
            return Intrinsics.areEqual(interfaceC762920TpXLJJJJI.r4().getValue(), Boolean.TRUE);
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final boolean LJJIJLIJ() {
        InterfaceC762920TpX interfaceC762920TpXLJJJJI;
        if (C756070TeU.LIZ() || (interfaceC762920TpXLJJJJI = LJJJJI()) == null) {
            return false;
        }
        return Intrinsics.areEqual(interfaceC762920TpXLJJJJI.Xf().getValue(), Boolean.TRUE);
    }

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final int LJJIJIIJI() {
        InterfaceC762920TpX interfaceC762920TpXLJJJJI = LJJJJI();
        if (interfaceC762920TpXLJJJJI != null) {
            T value = interfaceC762920TpXLJJJJI.Xf().getValue();
            Boolean bool = Boolean.TRUE;
            if (Intrinsics.areEqual(value, bool)) {
                if (C756070TeU.LIZ()) {
                    return -1;
                }
                return R.drawable.__res_0x7f08303d;
            }
            if (Intrinsics.areEqual(interfaceC762920TpXLJJJJI.r4().getValue(), bool)) {
                return R.drawable.__res_0x7f083323;
            }
            return R.drawable.__res_0x7f083320;
        }
        return R.drawable.__res_0x7f083320;
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(InfiniQuickSaveConfig.class, "quickSaveApi", "getQuickSaveApi()Lcom/ss/android/ugc/aweme/tools/infini/quicksave/InfiniQuickSaveApi;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(InfiniQuickSaveConfig.class, "creationData", "getCreationData()Lcom/ss/android/ugc/aweme/shortvideo/infini/CreationData;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(InfiniQuickSaveConfig.class, "imageTemplateApi", "getImageTemplateApi()Lcom/ss/android/ugc/aweme/tools/infini/imagetemplate/InfiniImageTemplateApi;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(InfiniQuickSaveConfig.class, "templateLoadingApi", "getTemplateLoadingApi()Lcom/ss/android/ugc/aweme/tools/infini/imagetemplate/ui/TemplateLoadingApi;", 0);
        Reflection.property1(propertyReference1Impl4);
        C = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4};
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0034  */
    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LJJJI() {
        /*
            r3 = this;
            boolean r0 = r3.q
            r2 = 0
            if (r0 == 0) goto L56
            boolean r0 = X.C751820TUj.LIZ()
            r0 = r0 ^ 1
            if (r0 == 0) goto L56
            boolean r0 = com.ss.android.ugc.aweme.property.EditToolBarDisableQuickSaveInNonImScene.LIZ()
            if (r0 == 0) goto L34
            com.ss.android.ugc.aweme.shortvideo.infini.CreationData r0 = r3.LJJJJ()
            boolean r0 = com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt.LLLIZZ(r0)
            if (r0 != 0) goto L34
            com.ss.android.ugc.aweme.shortvideo.infini.CreationData r1 = r3.LJJJJ()
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r0)
            com.ss.android.ugc.aweme.shortvideo.editmodel.EditReportModel r0 = r1.getEditReportModel()
            java.lang.String r0 = r0.getShootWay()
            boolean r0 = X.C701330RWe.LJJIJIL(r0)
            if (r0 == 0) goto L56
        L34:
            X.0Scy r0 = r3.u
            boolean r0 = r0.ed()
            if (r0 == 0) goto L57
            boolean r0 = com.ss.android.ugc.aweme.property.EditToolbarSupportShareMsg.LIZ()
            if (r0 == 0) goto L57
            com.ss.android.ugc.aweme.shortvideo.infini.CreationData r0 = r3.LJJJJ()
            boolean r0 = X.C0TQY.LJI(r0)
            if (r0 != 0) goto L57
            com.ss.android.ugc.aweme.shortvideo.infini.CreationData r0 = r3.LJJJJ()
            boolean r0 = com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt.LLLIZZ(r0)
            if (r0 != 0) goto L57
        L56:
            return r2
        L57:
            r2 = 1
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.infini.toolbar.config.InfiniQuickSaveConfig.LJJJI():boolean");
    }

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final void LJIIL() {
        InterfaceC731710SgI interfaceC731710SgI;
        C694510R5y<TaskStatus> c694510R5yFZ0;
        MutableLiveData mutableLiveDataBe;
        MutableLiveData mutableLiveDataR4;
        InterfaceC762920TpX interfaceC762920TpXLJJJJI;
        MutableLiveData mutableLiveDataUG0;
        MutableLiveData mutableLiveDataXf;
        C0UCM c0ucmLJIIJ = LJIIJ();
        OptimizeEditToolbarLocalPosition optimizeEditToolbarLocalPosition = OptimizeEditToolbarLocalPosition.SAVE_LOCAL;
        MutableLiveData mutableLiveDataBd1 = c0ucmLJIIJ.bd1(optimizeEditToolbarLocalPosition);
        if (mutableLiveDataBd1 != null) {
            mutableLiveDataBd1.observe(this.n, this.x);
        }
        MutableLiveData mutableLiveDataBf1 = LJIIJ().Bf1(optimizeEditToolbarLocalPosition);
        if (mutableLiveDataBf1 != null) {
            mutableLiveDataBf1.observe(this.n, this.z);
        }
        InterfaceC762920TpX interfaceC762920TpXLJJJJI2 = LJJJJI();
        if (interfaceC762920TpXLJJJJI2 != null && (mutableLiveDataXf = interfaceC762920TpXLJJJJI2.Xf()) != null) {
            mutableLiveDataXf.observe(this.n, this.y);
        }
        if (C756070TeU.LIZ() && (interfaceC762920TpXLJJJJI = LJJJJI()) != null && (mutableLiveDataUG0 = interfaceC762920TpXLJJJJI.UG0()) != null) {
            mutableLiveDataUG0.observe(this.n, this.A);
        }
        InterfaceC762920TpX interfaceC762920TpXLJJJJI3 = LJJJJI();
        if (interfaceC762920TpXLJJJJI3 != null && (mutableLiveDataR4 = interfaceC762920TpXLJJJJI3.r4()) != null) {
            mutableLiveDataR4.observe(this.n, this.y);
        }
        InterfaceC762920TpX interfaceC762920TpXLJJJJI4 = LJJJJI();
        if (interfaceC762920TpXLJJJJI4 != null && (mutableLiveDataBe = interfaceC762920TpXLJJJJI4.Be()) != null) {
            mutableLiveDataBe.observe(this.n, this.y);
        }
        if (CreationReviewerExtKt.LJIILIIL(LJJJJ()) && (interfaceC731710SgI = (InterfaceC731710SgI) this.r.getValue(this, C[2])) != null && (c694510R5yFZ0 = interfaceC731710SgI.FZ0()) != null) {
            c694510R5yFZ0.observe(this.n, this.w);
        }
    }

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final void LIZLLL(View view) {
        if (!C756070TeU.LIZ()) {
            ThreadExtensionKt.LIZLLL(0L, new ALambdaS844S0100000_13(view, 711));
        }
    }

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final void LJIJJLI(View view) {
        if (!C756070TeU.LIZ() && view != null) {
            view.clearAnimation();
            view.startAnimation(SaveLocalExtendedKt.LIZ());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final void onClick(View view) {
        Boolean boolValueOf;
        InterfaceC762920TpX interfaceC762920TpXLJJJJI;
        C694510R5y<TaskStatus> c694510R5yEO;
        TaskStatus taskStatusLIZLLL;
        super.onClick(view);
        if (!this.f13565t) {
            InterfaceC740260Su5 interfaceC740260Su5 = (InterfaceC740260Su5) this.s.getValue(this, C[3]);
            if (interfaceC740260Su5 != null && (c694510R5yEO = interfaceC740260Su5.eO()) != null && (taskStatusLIZLLL = c694510R5yEO.LIZLLL()) != null) {
                boolValueOf = Boolean.valueOf(taskStatusLIZLLL.isGenericPreprocessing());
            } else {
                boolValueOf = null;
            }
            if (!C759160TjT.LIZLLL(boolValueOf)) {
                Integer num = (Integer) this.b.getValue();
                if ((num == null || num.intValue() != 0) && (interfaceC762920TpXLJJJJI = LJJJJI()) != null) {
                    T value = interfaceC762920TpXLJJJJI.Xf().getValue();
                    Boolean bool = Boolean.TRUE;
                    if (!Intrinsics.areEqual(value, bool) && !Intrinsics.areEqual(interfaceC762920TpXLJJJJI.r4().getValue(), bool)) {
                        interfaceC762920TpXLJJJJI.t80(1, null);
                        return;
                    }
                    return;
                }
                return;
            }
        }
        CreativeStyleToastFactory.LIZJ(LJI(), "模板应用中，此功能不可使用");
    }

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final void LJIL(final LottieAnimationView lottieAnimationView, final SmartImageView smartImageView) {
        if (lottieAnimationView != null) {
            lottieAnimationView.setAnimation("lottie/save_local_success_lottie_animation.json");
        }
        InterfaceC762920TpX interfaceC762920TpXLJJJJI = LJJJJI();
        if (interfaceC762920TpXLJJJJI != null && Intrinsics.areEqual(interfaceC762920TpXLJJJJI.r4().getValue(), Boolean.TRUE)) {
            if (lottieAnimationView != null) {
                lottieAnimationView.setVisibility(0);
            }
            if (smartImageView != null) {
                smartImageView.setVisibility(8);
            }
            if (lottieAnimationView != null) {
                lottieAnimationView.playAnimation();
                lottieAnimationView.addAnimatorListener(new AnimatorListenerAdapter() { // from class: X.0Tyt
                    public DelegateAnimatorListener _d_p;

                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public final void onAnimationEnd(Animator animation) {
                        MutableLiveData mutableLiveDataBe;
                        InterfaceC762920TpX interfaceC762920TpXLJJJJI2;
                        Intrinsics.checkNotNullParameter(animation, "animation");
                        InfiniQuickSaveConfig infiniQuickSaveConfig = this.a;
                        LottieAnimationView lottieAnimationView2 = lottieAnimationView;
                        View view = smartImageView;
                        InterfaceC762920TpX interfaceC762920TpXLJJJJI3 = infiniQuickSaveConfig.LJJJJI();
                        if (interfaceC762920TpXLJJJJI3 != null && (mutableLiveDataBe = interfaceC762920TpXLJJJJI3.Be()) != null && Intrinsics.areEqual(mutableLiveDataBe.getValue(), Boolean.TRUE) && (interfaceC762920TpXLJJJJI2 = infiniQuickSaveConfig.LJJJJI()) != null) {
                            interfaceC762920TpXLJJJJI2.Tt(false);
                        }
                        if (lottieAnimationView2 != null) {
                            lottieAnimationView2.setVisibility(8);
                        }
                        if (view != null) {
                            view.setVisibility(0);
                        }
                        LottieAnimationView lottieAnimationView3 = lottieAnimationView;
                        if (lottieAnimationView3 != null) {
                            lottieAnimationView3.removeAnimatorListener(this);
                        }
                    }
                });
            }
        }
    }

    public InfiniQuickSaveConfig(LifecycleOwner lifecycleOwner, ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        this.f13564m = diContainer;
        this.n = lifecycleOwner;
        this.o = C680170QfM.LIZIZ(diContainer, InterfaceC762920TpX.class);
        this.p = C680170QfM.LIZ(diContainer, CreationData.class);
        this.q = true;
        this.r = C680170QfM.LIZIZ(diContainer, InterfaceC731710SgI.class);
        this.s = C680170QfM.LIZIZ(diContainer, InterfaceC740260Su5.class);
        Object objLJII = diContainer.LJII(null, InterfaceC729650Scy.class);
        Intrinsics.checkNotNullExpressionValue(objLJII, "get(...)");
        this.u = (InterfaceC729650Scy) objLJII;
        this.v = R.string.__res_0x7f112a37;
        this.w = new AObjectS288S0100000_18(this, 155);
        this.x = new AObjectS156S0100000_18(this, 24);
        this.y = new AObjectS155S0100000_17(this, 69);
        this.z = new AObjectS156S0100000_18(this, 29);
        this.A = new AObjectS156S0100000_18(this, 27);
        this.B = new C04DD();
    }

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final void LJJJIL(SmartImageView smartImageView, View view, View view2, View view3) {
        boolean zAreEqual;
        MutableLiveData mutableLiveDataXf;
        if (C756070TeU.LIZ()) {
            InterfaceC762920TpX interfaceC762920TpXLJJJJI = LJJJJI();
            if (interfaceC762920TpXLJJJJI != null && (mutableLiveDataXf = interfaceC762920TpXLJJJJI.Xf()) != null) {
                zAreEqual = Intrinsics.areEqual(mutableLiveDataXf.getValue(), Boolean.TRUE);
            } else {
                zAreEqual = false;
            }
            if (zAreEqual) {
                if ((smartImageView instanceof ImageView) && smartImageView != null) {
                    smartImageView.setImageDrawable(this.B);
                    return;
                }
                return;
            }
            if (!(smartImageView instanceof ImageView) || smartImageView == null) {
                return;
            }
            smartImageView.setImageResource(LJJIJIIJI());
        }
    }
}
