package com.ss.android.ugc.aweme.im.streak.core.ui;

import X.C01G3;
import X.C0FXG;
import X.C1097004Ar;
import X.C15NB;
import X.C15NF;
import X.C15NV;
import X.C15NY;
import X.C15NZ;
import X.C1740710vI2;
import X.C1748600vUl;
import X.C1749990vX0;
import X.C1750640vY3;
import X.C20551215Nb;
import X.C20552115Nk;
import X.C555440Ljf;
import X.C559630LqQ;
import X.C961740b1d;
import X.InterpolatorC827910WTa;
import X.ViewOnLayoutChangeListenerC20552015Nj;
import Y.AObjectS179S0100000_42;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.ImageView;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.airbnb.lottie.LottieAnimationView;
import com.airbnb.lottie.LottieComposition;
import com.bytedance.memoryx.StringBuilderCache;
import com.common.utils.UExKt;
import com.facebook.drawee.controller.BaseControllerListener;
import com.facebook.drawee.view.DraweeView;
import com.facebook.drawee.view.SimpleDraweeView;
import com.facebook.imagepipeline.image.ImageInfo;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.im.compatible.CommonExtKt;
import com.ss.android.ugc.aweme.im.extension.ViewExtensionKt;
import com.ss.android.ugc.aweme.im.sdk.common.FrescoLoadParams;
import com.ss.android.ugc.aweme.im.sdk.common.ImFrescoHelper;
import com.ss.android.ugc.aweme.im.sdk.view.growth.IMGrowthLabelView;
import com.ss.android.ugc.aweme.im.sdk.view.growth.NumberSlipTextView;
import com.ss.android.ugc.aweme.im.sdk.view.growth.abtest.IMStreakLabelViewAb;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.im.streak.constant.StreakState;
import com.ss.android.ugc.aweme.im.streak.core.model.repo.StreakDataRepository;
import com.ss.android.ugc.aweme.im.streak.core.ui.StreakLabelUI;
import com.ss.android.ugc.aweme.im.streak.core.vm.StreakLabelVM;
import com.ss.android.ugc.aweme.im.streak.model.StreakUIConfigParams;
import com.ss.android.ugc.aweme.im.streak.settings.ABImStreakLabelBgExpConfig;
import com.ss.android.ugc.aweme.im.streak.settings.StreakIconSetting;
import com.ss.android.ugc.aweme.utils.ConcurrentHashSet;
import com.ss.android.ugc.aweme.utils.ViewExtensionFunctionsKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS515S0200000_42;
import kotlin.jvm.internal.ALambdaS926S0100000_42;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import t.TimonTransmit;

/* loaded from: classes38.dex */
public final class StreakLabelUI extends SRootUI<StreakLabelVM, C15NZ> {
    public ImageView LJII;
    public NumberSlipTextView LJIIIIZZ;
    public boolean LJIIIZ;
    public StreakLabelIconNativeAnimationHelper LJIIL;
    public C20551215Nb LJIILIIL;
    public C20552115Nk LJIILJJIL;
    public int LJIILL;
    public int LJIILLIIL;
    public C1097004Ar LJIIZILJ;
    public ViewOnLayoutChangeListenerC20552015Nj LJIJ;
    public AObjectS179S0100000_42 LJIJI;
    public final InterpolatorC827910WTa LJIIJ = new InterpolatorC827910WTa(0.32d, 0.94d, 0.6d);
    public final long LJIIJJI = 250;
    public final C15NV LJIJJ = new C15NF() { // from class: X.15NV
        @Override // X.C15NF
        public final void LIZ(String conversationId, C15NB data) {
            String str;
            StreakLabelUI streakLabelUI;
            C15NY c15ny;
            Intrinsics.checkNotNullParameter(conversationId, "conversationId");
            Intrinsics.checkNotNullParameter(data, "data");
            C15NY c15ny2 = this.LIZ.LIZLLL;
            if (c15ny2 != null) {
                str = c15ny2.LIZIZ;
            } else {
                str = null;
            }
            if (Intrinsics.areEqual(str, conversationId) && (c15ny = (streakLabelUI = this.LIZ).LIZLLL) != null) {
                streakLabelUI.LJIIIZ(c15ny);
            }
        }
    };

    @Override // com.ss.android.ugc.aweme.im.streak.core.ui.SRootUI
    public final void LJ() {
        Integer numValueOf;
        IMGrowthLabelView iMGrowthLabelView;
        LifecycleOwner lifecycleOwner;
        Lifecycle lifecycle;
        WeakReference<LifecycleOwner> weakReference = this.LIZIZ;
        if (weakReference != null && (lifecycleOwner = weakReference.get()) != null && (lifecycle = lifecycleOwner.getLifecycle()) != null) {
            lifecycle.removeObserver(this.LJI);
        }
        StreakLabelVM streakLabelVM = this.LIZJ;
        if (streakLabelVM != null) {
            StreakDataRepository.LJIIJJI(streakLabelVM.LIZ.LIZIZ, streakLabelVM.LIZJ);
        }
        ImageView imageView = this.LJII;
        if (imageView != null) {
            numValueOf = Integer.valueOf(imageView.getWidth());
        } else {
            numValueOf = null;
        }
        if (C1749990vX0.LIZIZ(numValueOf) > UExKt.dp(30)) {
            C559630LqQ.LJFF(CommonExtKt.LJIIJJI(R.string.__res_0x7f114b60), false, false, false, 14);
        }
        StreakLabelVM streakLabelVM2 = this.LIZJ;
        if (streakLabelVM2 != null) {
            C15NV noStreakChangecCallback = this.LJIJJ;
            Intrinsics.checkNotNullParameter(noStreakChangecCallback, "noStreakChangecCallback");
            ConcurrentHashMap<String, ConcurrentHashSet<C15NF>> concurrentHashMap = StreakDataRepository.LIZ;
            StreakDataRepository.LJIIJJI(streakLabelVM2.LIZ.LIZIZ, noStreakChangecCallback);
        }
        C20551215Nb c20551215Nb = this.LJIILIIL;
        if (c20551215Nb != null) {
            c20551215Nb.onDestroy();
        }
        if (IMStreakLabelViewAb.LIZ()) {
            View view = this.LIZ;
            if ((view instanceof IMGrowthLabelView) && (iMGrowthLabelView = (IMGrowthLabelView) view) != null) {
                iMGrowthLabelView.LIZ();
            }
        } else {
            ImageView imageView2 = this.LJII;
            if (imageView2 != null) {
                imageView2.removeOnLayoutChangeListener(this.LJIJ);
            }
            this.LJIJ = null;
        }
        if (C01G3.LIZ(3)) {
            AObjectS179S0100000_42 aObjectS179S0100000_42 = this.LJIJI;
            if (aObjectS179S0100000_42 != null) {
                this.LJ.removeObserver(aObjectS179S0100000_42);
            }
            StreakLabelIconNativeAnimationHelper streakLabelIconNativeAnimationHelper = this.LJIIL;
            if (streakLabelIconNativeAnimationHelper != null) {
                streakLabelIconNativeAnimationHelper.onDestroy();
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC1861020yQ5
    public final void setViewVisibility(int i) {
        View view = this.LIZ;
        if (view != null) {
            view.setVisibility(i);
        }
        this.LJFF = i;
        StreakLabelVM streakLabelVM = this.LIZJ;
        if (streakLabelVM != null) {
            streakLabelVM.LJII(i);
        }
        C15NZ c15nz = (C15NZ) this.LJ.getValue();
        if (c15nz != null) {
            LJIIJ(c15nz);
        }
    }

    @Override // X.InterfaceC1861020yQ5
    public final void LIZIZ(C15NY context) {
        StreakLabelVM streakLabelVM;
        Intrinsics.checkNotNullParameter(context, "context");
        this.LJIILJJIL = new C20552115Nk(context);
        LIZLLL(context, false);
        C15NY c15ny = this.LIZLLL;
        if (c15ny != null) {
            streakLabelVM = new StreakLabelVM(c15ny);
        } else {
            streakLabelVM = null;
        }
        this.LIZJ = streakLabelVM;
        LJIIIZ(context);
    }

    public final void LJIIIZ(C15NY c15ny) {
        NumberSlipTextView numberSlipTextView = this.LJIIIIZZ;
        if (numberSlipTextView != null) {
            numberSlipTextView.setText("");
        }
        ImageView imageView = this.LJII;
        if (imageView != null) {
            imageView.setVisibility(8);
        }
        NumberSlipTextView numberSlipTextView2 = this.LJIIIIZZ;
        if (numberSlipTextView2 != null) {
            numberSlipTextView2.setVisibility(8);
        }
        ConcurrentHashMap<String, ConcurrentHashSet<C15NF>> concurrentHashMap = StreakDataRepository.LIZ;
        StreakDataRepository.LJ(c15ny.LIZIZ, new ALambdaS515S0200000_42(c15ny, this, 58));
    }

    @Override // X.InterfaceC1861020yQ5
    public final void LIZ(C15NY context) {
        String str;
        StreakLabelVM streakLabelVM;
        LifecycleOwner lifecycleOwner;
        Lifecycle lifecycle;
        LifecycleOwner lifecycleOwnerLIZJ;
        Intrinsics.checkNotNullParameter(context, "context");
        this.LJIILJJIL = new C20552115Nk(context);
        C1748600vUl.LJFF(C1748600vUl.LIZ, "SRootUI: bind", context.LIZIZ, 4);
        StreakLabelVM streakLabelVM2 = null;
        if (context.LJIIIZ) {
            Context contextLIZ = context.LIZ();
            if (contextLIZ != null) {
                lifecycleOwnerLIZJ = C0FXG.LIZJ(contextLIZ);
            } else {
                lifecycleOwnerLIZJ = null;
            }
            this.LIZIZ = new WeakReference<>(lifecycleOwnerLIZJ);
        }
        LIZLLL(context, true);
        WeakReference<LifecycleOwner> weakReference = this.LIZIZ;
        if (weakReference != null && (lifecycleOwner = weakReference.get()) != null && (lifecycle = lifecycleOwner.getLifecycle()) != null) {
            lifecycle.addObserver(this.LJI);
        }
        C15NY c15ny = this.LIZLLL;
        if (c15ny != null) {
            streakLabelVM2 = new StreakLabelVM(c15ny);
        }
        this.LIZJ = streakLabelVM2;
        if (streakLabelVM2 != null) {
            streakLabelVM2.LJII(this.LJFF);
            streakLabelVM2.LIZIZ.setValue(streakLabelVM2.LJ());
            this.LJ = streakLabelVM2.LIZIZ;
            StreakDataRepository.LJIIIIZZ(streakLabelVM2.LIZ.LIZIZ, streakLabelVM2.LIZJ, true);
        }
        WeakReference<LifecycleOwner> weakReference2 = this.LIZIZ;
        if (weakReference2 == null) {
            C15NY c15ny2 = this.LIZLLL;
            if (c15ny2 != null && (str = c15ny2.LIZIZ) != null && (streakLabelVM = this.LIZJ) != null) {
                streakLabelVM.LIZLLL(str, new ALambdaS926S0100000_42(this, 293));
                return;
            }
            return;
        }
        LifecycleOwner lifecycleOwner2 = weakReference2.get();
        if (lifecycleOwner2 == null) {
            return;
        }
        MutableLiveData mutableLiveData = this.LJ;
        AObjectS179S0100000_42 aObjectS179S0100000_42 = new AObjectS179S0100000_42(this, 96);
        if (C01G3.LIZ(3)) {
            this.LJIJI = aObjectS179S0100000_42;
        }
        mutableLiveData.observe(lifecycleOwner2, aObjectS179S0100000_42);
    }

    public final void LJI(C15NZ c15nz) {
        LottieAnimationView lottieAnimationView;
        DraweeView draweeView;
        Drawable drawable = c15nz.LJII;
        LottieComposition composition = null;
        if (drawable != null) {
            ImageView imageView = this.LJII;
            if (imageView != null) {
                imageView.setImageDrawable(drawable);
            }
            ImageView imageView2 = this.LJII;
            if ((imageView2 instanceof SimpleDraweeView) && (draweeView = (DraweeView) imageView2) != null) {
                draweeView.setAspectRatio(c15nz.LJII.getIntrinsicWidth() / RangesKt___RangesKt.coerceAtLeast(c15nz.LJII.getIntrinsicHeight(), 1));
                return;
            }
            return;
        }
        if (c15nz.LJI.length() <= 0) {
            return;
        }
        if (this.LJII instanceof LottieAnimationView) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("loadIconImage: ");
            sb.append(c15nz.LJIIIIZZ);
            sb.append(' ');
            sb.append(this.LJIIIZ);
            sb.append("  ");
            ImageView imageView3 = this.LJII;
            if ((imageView3 instanceof LottieAnimationView) && (lottieAnimationView = (LottieAnimationView) imageView3) != null) {
                composition = lottieAnimationView.getComposition();
            }
            sb.append(composition);
            sb.append(' ');
            sb.append(this);
            StringBuilderCache.release(sb);
            if (c15nz.LJIIIIZZ || this.LJIIIZ) {
                return;
            }
            C555440Ljf c555440Ljf = new C555440Ljf(this.LJII);
            c555440Ljf.LIZ.LIZLLL = c15nz.LJI;
            c555440Ljf.LIZIZ(new BaseControllerListener<ImageInfo>() { // from class: X.15Nu
                @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
                public final void onFinalImageSet(String str, Object obj, Animatable animatable) {
                    Integer numValueOf;
                    Integer numValueOf2;
                    Integer numValueOf3;
                    Integer numValueOf4;
                    ImageInfo imageInfo = (ImageInfo) obj;
                    if (imageInfo != null) {
                        numValueOf = Integer.valueOf(imageInfo.getWidth());
                    } else {
                        numValueOf = null;
                    }
                    float fLIZIZ = C1749990vX0.LIZIZ(numValueOf);
                    if (imageInfo != null) {
                        numValueOf2 = Integer.valueOf(imageInfo.getHeight());
                    } else {
                        numValueOf2 = null;
                    }
                    final float fCoerceAtLeast = fLIZIZ / RangesKt___RangesKt.coerceAtLeast(C1749990vX0.LIZIZ(numValueOf2), 1);
                    final StreakLabelUI streakLabelUI = this.LIZ;
                    ImageView imageView4 = streakLabelUI.LJII;
                    if (imageView4 instanceof SimpleDraweeView) {
                        DraweeView draweeView2 = (DraweeView) imageView4;
                        if (draweeView2 != null) {
                            draweeView2.setAspectRatio(fCoerceAtLeast);
                        }
                    } else if (imageView4 != null) {
                        final Function1<Integer, Unit> function1 = new Function1<Integer, Unit>() { // from class: com.ss.android.ugc.aweme.im.streak.core.ui.StreakLabelUI$setIconWidthExpandAction$1$controllerListener$1$onFinalImageSet$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
                                int iIntValue = num.intValue();
                                ImageView imageView5 = streakLabelUI.LJII;
                                if (imageView5 != null) {
                                    ViewExtensionKt.LJIIIIZZ(imageView5, (int) (iIntValue * fCoerceAtLeast));
                                }
                                return Unit.INSTANCE;
                            }
                        };
                        if (imageView4.getHeight() == 0) {
                            imageView4.addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: X.07hs
                                @Override // android.view.View.OnLayoutChangeListener
                                public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
                                    view.removeOnLayoutChangeListener(this);
                                    function1.invoke(Integer.valueOf(view.getHeight()));
                                }
                            });
                        } else {
                            function1.invoke(Integer.valueOf(imageView4.getHeight()));
                        }
                    }
                    IMModuleTag iMModuleTag = IMModuleTag.STREAK;
                    StringBuilder sb2 = new StringBuilder("@@sxm onFinalImageSet: ");
                    if (imageInfo != null) {
                        numValueOf3 = Integer.valueOf(imageInfo.getWidth());
                    } else {
                        numValueOf3 = null;
                    }
                    sb2.append(numValueOf3);
                    sb2.append('-');
                    if (imageInfo != null) {
                        numValueOf4 = Integer.valueOf(imageInfo.getHeight());
                    } else {
                        numValueOf4 = null;
                    }
                    sb2.append(numValueOf4);
                    IMLog2.LIZ(iMModuleTag, sb2.toString(), null);
                }
            });
            Map<String, Integer> map = StreakIconSetting.LIZ;
            Drawable drawableLIZIZ = StreakIconSetting.LIZIZ(c15nz.LIZIZ, C1750640vY3.LIZIZ(c15nz.LIZ));
            FrescoLoadParams frescoLoadParams = c555440Ljf.LIZ;
            frescoLoadParams.LJJIIZ = drawableLIZIZ;
            ImFrescoHelper.LJJIJIIJI(frescoLoadParams);
            return;
        }
        IMModuleTag iMModuleTag = IMModuleTag.STREAK;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("@@sxm loadIconImage: ");
        sb2.append(c15nz);
        IMLog2.LIZ(iMModuleTag, StringBuilderCache.release(sb2), null);
        C555440Ljf c555440Ljf2 = new C555440Ljf(this.LJII);
        c555440Ljf2.LIZ.LIZLLL = c15nz.LJI;
        c555440Ljf2.LIZIZ(new BaseControllerListener<ImageInfo>() { // from class: X.15Nu
            @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
            public final void onFinalImageSet(String str, Object obj, Animatable animatable) {
                Integer numValueOf;
                Integer numValueOf2;
                Integer numValueOf3;
                Integer numValueOf4;
                ImageInfo imageInfo = (ImageInfo) obj;
                if (imageInfo != null) {
                    numValueOf = Integer.valueOf(imageInfo.getWidth());
                } else {
                    numValueOf = null;
                }
                float fLIZIZ = C1749990vX0.LIZIZ(numValueOf);
                if (imageInfo != null) {
                    numValueOf2 = Integer.valueOf(imageInfo.getHeight());
                } else {
                    numValueOf2 = null;
                }
                final float fCoerceAtLeast = fLIZIZ / RangesKt___RangesKt.coerceAtLeast(C1749990vX0.LIZIZ(numValueOf2), 1);
                final StreakLabelUI streakLabelUI = this.LIZ;
                ImageView imageView4 = streakLabelUI.LJII;
                if (imageView4 instanceof SimpleDraweeView) {
                    DraweeView draweeView2 = (DraweeView) imageView4;
                    if (draweeView2 != null) {
                        draweeView2.setAspectRatio(fCoerceAtLeast);
                    }
                } else if (imageView4 != null) {
                    final Function1 function1 = new Function1<Integer, Unit>() { // from class: com.ss.android.ugc.aweme.im.streak.core.ui.StreakLabelUI$setIconWidthExpandAction$1$controllerListener$1$onFinalImageSet$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
                            int iIntValue = num.intValue();
                            ImageView imageView5 = streakLabelUI.LJII;
                            if (imageView5 != null) {
                                ViewExtensionKt.LJIIIIZZ(imageView5, (int) (iIntValue * fCoerceAtLeast));
                            }
                            return Unit.INSTANCE;
                        }
                    };
                    if (imageView4.getHeight() == 0) {
                        imageView4.addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: X.07hs
                            @Override // android.view.View.OnLayoutChangeListener
                            public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
                                view.removeOnLayoutChangeListener(this);
                                function1.invoke(Integer.valueOf(view.getHeight()));
                            }
                        });
                    } else {
                        function1.invoke(Integer.valueOf(imageView4.getHeight()));
                    }
                }
                IMModuleTag iMModuleTag2 = IMModuleTag.STREAK;
                StringBuilder sb22 = new StringBuilder("@@sxm onFinalImageSet: ");
                if (imageInfo != null) {
                    numValueOf3 = Integer.valueOf(imageInfo.getWidth());
                } else {
                    numValueOf3 = null;
                }
                sb22.append(numValueOf3);
                sb22.append('-');
                if (imageInfo != null) {
                    numValueOf4 = Integer.valueOf(imageInfo.getHeight());
                } else {
                    numValueOf4 = null;
                }
                sb22.append(numValueOf4);
                IMLog2.LIZ(iMModuleTag2, sb22.toString(), null);
            }
        });
        Map<String, Integer> map2 = StreakIconSetting.LIZ;
        Drawable drawableLIZIZ2 = StreakIconSetting.LIZIZ(c15nz.LIZIZ, C1750640vY3.LIZIZ(c15nz.LIZ));
        FrescoLoadParams frescoLoadParams2 = c555440Ljf2.LIZ;
        frescoLoadParams2.LJJIIZ = drawableLIZIZ2;
        ImFrescoHelper.loadFresco(frescoLoadParams2);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
     */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0075  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIJ(X.C15NZ r12) {
        /*
            r11 = this;
            int r0 = r11.LJFF
            if (r0 != 0) goto L4c
            X.15Nk r1 = r11.LJIILJJIL
            if (r1 == 0) goto L4c
            java.lang.String r0 = "state"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r12, r0)
            java.lang.String r2 = r12.LIZIZ
            java.lang.String r0 = r1.LIZIZ
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r0)
            if (r0 != 0) goto L4c
            int r0 = r12.LIZLLL
            if (r0 <= 0) goto L4c
            java.util.Map<java.lang.String, java.util.Map<java.lang.String, java.lang.Long>> r0 = X.C20551015Mz.LIZ
            X.15NY r0 = r1.LIZ
            java.lang.String r3 = r0.LIZJ
            if (r3 == 0) goto L78
            int r0 = r3.hashCode()
            switch(r0) {
                case -858847230: goto L4f;
                case -149749780: goto L6d;
                case 211167019: goto L58;
                case 1487840885: goto L64;
                default: goto L2a;
            }
        L2a:
            java.lang.String r4 = r12.LIZIZ
            X.15NY r0 = r1.LIZ
            boolean r5 = r0.LJI
            int r2 = r12.LIZ
            com.ss.android.ugc.aweme.im.streak.constant.StreakState r0 = com.ss.android.ugc.aweme.im.streak.constant.StreakState.RECOVER
            int r0 = r0.getState()
            if (r2 != r0) goto L4d
            r6 = 1
        L3b:
            X.15NY r0 = r1.LIZ
            java.lang.String r7 = r0.LIZIZ
            java.lang.String r8 = r12.LJ
            int r9 = r12.LIZLLL
            java.util.Map<java.lang.String, java.lang.String> r10 = r12.LJIIJJI
            X.C20551015Mz.LIZIZ(r3, r4, r5, r6, r7, r8, r9, r10)
            java.lang.String r0 = r12.LIZIZ
            r1.LIZIZ = r0
        L4c:
            return
        L4d:
            r6 = 0
            goto L3b
        L4f:
            java.lang.String r0 = "single_session_cell"
            boolean r0 = r3.equals(r0)
            if (r0 != 0) goto L61
            goto L2a
        L58:
            java.lang.String r0 = "group_session_cell"
            boolean r0 = r3.equals(r0)
            if (r0 != 0) goto L61
            goto L2a
        L61:
            java.lang.String r3 = "message"
            goto L2a
        L64:
            java.lang.String r0 = "single_title_bar"
            boolean r0 = r3.equals(r0)
            if (r0 != 0) goto L75
            goto L2a
        L6d:
            java.lang.String r0 = "group_title_bar"
            boolean r0 = r3.equals(r0)
            if (r0 == 0) goto L2a
        L75:
            java.lang.String r3 = "chat"
            goto L2a
        L78:
            java.lang.String r3 = ""
            goto L2a
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.streak.core.ui.StreakLabelUI.LJIIJ(X.15NZ):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:177:0x0430  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJFF(X.C15NZ r39) {
        /*
            Method dump skipped, instructions count: 1752
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.streak.core.ui.StreakLabelUI.LJFF(X.15NZ):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v6, types: [X.15Nj, android.view.View$OnLayoutChangeListener] */
    public final void LJIIIIZZ(final C15NZ c15nz, boolean z, boolean z2) {
        IMGrowthLabelView iMGrowthLabelView;
        StreakUIConfigParams streakUIConfigParams;
        IMGrowthLabelView iMGrowthLabelView2;
        StreakState streakState;
        NumberSlipTextView numberSlipTextView;
        C15NB c15nb;
        NumberSlipTextView numberSlipTextView2;
        if (z && (numberSlipTextView2 = this.LJIIIIZZ) != null) {
            numberSlipTextView2.setTextColor(c15nz.LJFF);
        }
        if (z2) {
            if (c15nz.LJIIIZ) {
                StreakLabelVM streakLabelVM = this.LIZJ;
                if (streakLabelVM != null && (c15nb = streakLabelVM.LIZLLL) != null) {
                    streakState = c15nb.a;
                } else {
                    streakState = null;
                }
                if (streakState == StreakState.LIGHT_DOWN && (numberSlipTextView = this.LJIIIIZZ) != null) {
                    numberSlipTextView.setText("  ");
                }
                NumberSlipTextView numberSlipTextView3 = this.LJIIIIZZ;
                if (numberSlipTextView3 != null) {
                    TimonTransmit.android_view_View_post(numberSlipTextView3, new Runnable() { // from class: X.15Nc
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            NumberSlipTextView numberSlipTextView4;
                            StreakLabelUI streakLabelUI = this.a;
                            NumberSlipTextView numberSlipTextView5 = streakLabelUI.LJIIIIZZ;
                            if (numberSlipTextView5 != null && !numberSlipTextView5.LJJI(c15nz.LIZLLL, streakLabelUI.LJIIJJI) && (numberSlipTextView4 = this.a.LJIIIIZZ) != null) {
                                numberSlipTextView4.setText(c15nz.LJ);
                            }
                        }
                    });
                }
            } else {
                NumberSlipTextView numberSlipTextView4 = this.LJIIIIZZ;
                if (numberSlipTextView4 != null) {
                    numberSlipTextView4.setText(c15nz.LJ);
                }
            }
        }
        NumberSlipTextView numberSlipTextView5 = this.LJIIIIZZ;
        if (numberSlipTextView5 != null) {
            numberSlipTextView5.setBackground(null);
        }
        View view = this.LIZ;
        if (view != null) {
            view.setBackground(null);
        }
        NumberSlipTextView numberSlipTextView6 = this.LJIIIIZZ;
        if (numberSlipTextView6 != null) {
            numberSlipTextView6.setPadding(0, 0, 0, 0);
        }
        NumberSlipTextView numberSlipTextView7 = this.LJIIIIZZ;
        if (numberSlipTextView7 != null) {
            ViewExtensionFunctionsKt.setMargin(numberSlipTextView7, 0, 0, 0, 0);
        }
        ImageView imageView = this.LJII;
        if (imageView != null) {
            ViewExtensionFunctionsKt.setMargin(imageView, 0, 0, 0, 0);
        }
        if (IMStreakLabelViewAb.LIZ()) {
            View view2 = this.LIZ;
            if ((view2 instanceof IMGrowthLabelView) && (iMGrowthLabelView2 = (IMGrowthLabelView) view2) != null) {
                iMGrowthLabelView2.LIZ();
            }
        } else {
            ImageView imageView2 = this.LJII;
            if (imageView2 != null) {
                imageView2.removeOnLayoutChangeListener(this.LJIJ);
            }
        }
        List<String> list = c15nz.LJIIJ;
        if (list != null && !list.isEmpty()) {
            Iterator<T> it = c15nz.LJIIJ.iterator();
            while (it.hasNext()) {
                if (Intrinsics.areEqual(it.next(), "label")) {
                    if (IMStreakLabelViewAb.LIZ()) {
                        View view3 = this.LIZ;
                        if ((view3 instanceof IMGrowthLabelView) && (iMGrowthLabelView = (IMGrowthLabelView) view3) != null) {
                            iMGrowthLabelView.LIZIZ();
                        }
                    } else {
                        C15NY c15ny = this.LIZLLL;
                        if (c15ny != null && (streakUIConfigParams = c15ny.LJ) != null) {
                            streakUIConfigParams.isOnlyWhiteBg();
                        }
                        NumberSlipTextView numberSlipTextView8 = this.LJIIIIZZ;
                        if (numberSlipTextView8 != null) {
                            numberSlipTextView8.setTextSize(2, 11.0f);
                        }
                        ImageView imageView3 = this.LJII;
                        if (imageView3 != null) {
                            imageView3.removeOnLayoutChangeListener(this.LJIJ);
                        }
                        ?? r1 = new View.OnLayoutChangeListener() { // from class: X.15Nj
                            @Override // android.view.View.OnLayoutChangeListener
                            public final void onLayoutChange(View view4, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
                                int height;
                                int width;
                                StreakLabelUI streakLabelUI = this.a;
                                C15NY c15ny2 = streakLabelUI.LIZLLL;
                                ImageView imageView4 = streakLabelUI.LJII;
                                if (imageView4 != null) {
                                    height = imageView4.getHeight();
                                } else {
                                    height = 0;
                                }
                                ImageView imageView5 = this.a.LJII;
                                if (imageView5 != null) {
                                    width = imageView5.getWidth();
                                } else {
                                    width = 0;
                                }
                                streakLabelUI.LJII(c15ny2, height, width, false);
                            }
                        };
                        this.LJIJ = r1;
                        ImageView imageView4 = this.LJII;
                        if (imageView4 != 0) {
                            imageView4.addOnLayoutChangeListener(r1);
                        }
                        View view4 = this.LIZ;
                        if (view4 != null) {
                            TimonTransmit.android_view_View_post(view4, new Runnable() { // from class: X.15Ng
                                public CallbackRunnable _d_p;

                                @Override // java.lang.Runnable
                                public final void run() {
                                    int height;
                                    StreakLabelUI streakLabelUI = this.a;
                                    C15NY c15ny2 = streakLabelUI.LIZLLL;
                                    ImageView imageView5 = streakLabelUI.LJII;
                                    int width = 0;
                                    if (imageView5 != null) {
                                        height = imageView5.getHeight();
                                    } else {
                                        height = 0;
                                    }
                                    ImageView imageView6 = this.a.LJII;
                                    if (imageView6 != null) {
                                        width = imageView6.getWidth();
                                    }
                                    streakLabelUI.LJII(c15ny2, height, width, true);
                                }
                            });
                        }
                    }
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v0, types: [X.04Ar, android.graphics.drawable.Drawable] */
    public final void LJII(C15NY c15ny, int i, int i2, boolean z) {
        int i3;
        Context contextLIZJ;
        StreakUIConfigParams streakUIConfigParams;
        C1097004Ar c1097004Ar;
        View view;
        if (i != 0 && i2 != 0) {
            if (i == this.LJIILLIIL && i2 == this.LJIILL) {
                if (z && (c1097004Ar = this.LJIIZILJ) != null && (view = this.LIZ) != null) {
                    view.setBackground(c1097004Ar);
                    return;
                }
                return;
            }
            if (c15ny != null && (streakUIConfigParams = c15ny.LJ) != null && streakUIConfigParams.isOnlyWhiteBg()) {
                i3 = R.color.__res_0x7f061adf;
            } else {
                i3 = R.color.__res_0x7f061add;
            }
            if (c15ny == null || (contextLIZJ = c15ny.LIZ()) == null) {
                contextLIZJ = C1740710vI2.LIZJ();
            }
            final int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(contextLIZJ, i3);
            C961740b1d c961740b1d = (C961740b1d) ABImStreakLabelBgExpConfig.LIZIZ.getValue();
            StreakUIConfigParams.Companion.getClass();
            final int i4 = i2 / 2;
            final int iDp2px = UnitUtils.dp2px(c961740b1d.LIZIZ());
            final int iDp2px2 = UnitUtils.dp2px(c961740b1d.LIZ()) + ((int) ((i - UnitUtils.dp2px(StreakUIConfigParams.DEFAULT_PARAMS.getIconHeight())) * 0.9d));
            final float fDp2px = UnitUtils.dp2px(4.0d);
            ?? r6 = new Drawable(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2, i4, iDp2px, iDp2px2, fDp2px) { // from class: X.04Ar
                public final int LIZ;
                public final int LIZIZ;
                public final int LIZJ;
                public final int LIZLLL;
                public final float LJ;
                public final Path LJFF = new Path();
                public final Paint LJI = new Paint(1);
                public final Rect LJII = new Rect();

                @Override // android.graphics.drawable.Drawable
                public final int getOpacity() {
                    return -3;
                }

                @Override // android.graphics.drawable.Drawable
                public final void setAlpha(int i5) {
                }

                @Override // android.graphics.drawable.Drawable
                public final void setColorFilter(ColorFilter colorFilter) {
                }

                @Override // android.graphics.drawable.Drawable
                public final void draw(Canvas canvas) {
                    Intrinsics.checkNotNullParameter(canvas, "canvas");
                    this.LJI.setColor(this.LIZ);
                    Rect bounds = getBounds();
                    Intrinsics.checkNotNullExpressionValue(bounds, "getBounds(...)");
                    this.LJII.set(bounds.left + this.LIZIZ, this.LIZJ, bounds.right, this.LIZLLL);
                    this.LJFF.reset();
                    Path path = this.LJFF;
                    Rect rect = this.LJII;
                    path.moveTo(rect.left, rect.top);
                    Path path2 = this.LJFF;
                    Rect rect2 = this.LJII;
                    path2.lineTo(rect2.right - this.LJ, rect2.top);
                    Path path3 = this.LJFF;
                    Rect rect3 = this.LJII;
                    int i5 = rect3.right;
                    float f = 2;
                    float f2 = this.LJ;
                    int i6 = rect3.top;
                    path3.arcTo(new RectF(i5 - (f * f2), i6, i5, i6 + (f2 * f)), -90.0f, 90.0f);
                    Path path4 = this.LJFF;
                    Rect rect4 = this.LJII;
                    path4.lineTo(rect4.right, rect4.bottom - this.LJ);
                    Path path5 = this.LJFF;
                    Rect rect5 = this.LJII;
                    int i7 = rect5.right;
                    float f3 = this.LJ;
                    int i8 = rect5.bottom;
                    path5.arcTo(new RectF(i7 - (f * f3), i8 - (f * f3), i7, i8), 0.0f, 90.0f);
                    Path path6 = this.LJFF;
                    Rect rect6 = this.LJII;
                    path6.lineTo(rect6.left, rect6.bottom);
                    Path path7 = this.LJFF;
                    Rect rect7 = this.LJII;
                    path7.lineTo(rect7.left, rect7.top);
                    canvas.drawPath(this.LJFF, this.LJI);
                }

                {
                    this.LIZ = iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2;
                    this.LIZIZ = i4;
                    this.LIZJ = iDp2px;
                    this.LIZLLL = iDp2px2;
                    this.LJ = fDp2px;
                }
            };
            this.LJIIZILJ = r6;
            View view2 = this.LIZ;
            if (view2 != 0) {
                view2.setBackground(r6);
            }
            NumberSlipTextView numberSlipTextView = this.LJIIIIZZ;
            if (numberSlipTextView != null) {
                numberSlipTextView.setPadding(0, 0, 3, 0);
            }
            this.LJIILLIIL = i;
            this.LJIILL = i2;
        }
    }
}
