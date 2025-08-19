package kotlin.jvm.internal;

import X.C1311950k8U;
import X.C1320990kN4;
import X.InterfaceC2264641Ddj;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.content.res.AppCompatResources;
import com.GlobalProxyLancet;
import com.airbnb.lottie.LottieAnimationView;
import com.bytedance.ies.dmt.ui.widget.tablayout.DmtTabLayout;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.challenge.ui.header.widget.commerce.CommerceCoverManager;
import com.ss.android.ugc.aweme.common.widget.scrollablelayout.ScrollableLayout;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.compliance.api.interfaces.TeenModeStatusListener;
import com.ss.android.ugc.aweme.compliance.protection.teenintropage.detailfeed.TeenAlbumDetailFeedDataExtension;
import com.ss.android.ugc.aweme.compliance.protection.teenintropage.detailfeed.TeenAlbumDetailFeedParam;
import com.ss.android.ugc.aweme.compliance.protection.teenmode.TeenageModeManager;
import com.ss.android.ugc.aweme.compliance.protection.teenmode.TeenageModeManagerNew;
import com.ss.android.ugc.aweme.compliance.protection.timelock.TimeLockRuler;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.platform.collect.base.defaults.BaseIconCollectView;
import com.ss.android.ugc.aweme.platform.collect.base.defaults.BaseLottieCollectView;
import com.ss.android.ugc.aweme.platform.collect.base.defaults.ICollectIconAnimator;
import com.ss.android.ugc.aweme.teen.base.ui.shape.ShapeButton;
import com.ss.android.ugc.aweme.teen.base.utils.UiExtKt;
import com.ss.android.ugc.aweme.teen.common.base.TeenAmeBaseFragment;
import com.ss.android.ugc.aweme.teen.homepage.api.viewmodel.HomePageTabActivityVM;
import com.ss.android.ugc.aweme.teen.homepage.api.viewmodel.HomePageTabActivityVMKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.functions.Function0;

/* loaded from: classes22.dex */
public class ALambdaS140S0110000_28 extends Lambda implements Function0 {
    public final int $t;
    public Object l0;
    public boolean z1;

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            case 2:
                return invoke$2(this);
            case 3:
                return invoke$3(this);
            case 4:
                return invoke$4(this);
            case 5:
                return invoke$5(this);
            case 6:
                return invoke$6(this);
            case 7:
                return invoke$7(this);
            case 8:
                return invoke$8(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS140S0110000_28 aLambdaS140S0110000_28) {
        TeenageModeManagerNew teenageModeManagerNew = TeenageModeManagerNew.LIZ;
        TeenageModeManagerNew.LIZ((TeenModeStatusListener) aLambdaS140S0110000_28.l0, aLambdaS140S0110000_28.z1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS140S0110000_28 aLambdaS140S0110000_28) {
        ScrollableLayout scrollableLayout;
        if (aLambdaS140S0110000_28.z1 && (scrollableLayout = ((CommerceCoverManager) aLambdaS140S0110000_28.l0).c) != null) {
            scrollableLayout.a.forceFinished(true);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS140S0110000_28 aLambdaS140S0110000_28) {
        TeenageModeManager teenageModeManager = TeenageModeManager.LIZ;
        TeenModeStatusListener statusListener = (TeenModeStatusListener) aLambdaS140S0110000_28.l0;
        boolean z = aLambdaS140S0110000_28.z1;
        teenageModeManager.getClass();
        Intrinsics.checkNotNullParameter(statusListener, "statusListener");
        CopyOnWriteArrayList<TeenModeStatusListener> copyOnWriteArrayList = TeenageModeManager.LJIILLIIL;
        if (!copyOnWriteArrayList.contains(statusListener)) {
            copyOnWriteArrayList.add(statusListener);
            if (z) {
                statusListener.onTeenModeStatusChange(TimeLockRuler.isTeenModeON());
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS140S0110000_28 aLambdaS140S0110000_28) {
        Boolean bool = ((BaseIconCollectView) aLambdaS140S0110000_28.l0).LIZJ;
        Boolean bool2 = Boolean.TRUE;
        if (!Intrinsics.areEqual(bool, bool2)) {
            BaseIconCollectView baseIconCollectView = (BaseIconCollectView) aLambdaS140S0110000_28.l0;
            baseIconCollectView.LIZJ = bool2;
            if (aLambdaS140S0110000_28.z1) {
                ((ICollectIconAnimator) baseIconCollectView.LIZLLL.getValue()).LJLJJL();
            } else {
                ((ICollectIconAnimator) baseIconCollectView.LIZLLL.getValue()).LJLJJI();
                ((BaseIconCollectView) aLambdaS140S0110000_28.l0).LIZ().setImageResource(((BaseIconCollectView) aLambdaS140S0110000_28.l0).LIZ);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS140S0110000_28 aLambdaS140S0110000_28) {
        Boolean bool = ((BaseIconCollectView) aLambdaS140S0110000_28.l0).LIZJ;
        Boolean bool2 = Boolean.FALSE;
        if (!Intrinsics.areEqual(bool, bool2)) {
            BaseIconCollectView baseIconCollectView = (BaseIconCollectView) aLambdaS140S0110000_28.l0;
            baseIconCollectView.LIZJ = bool2;
            if (aLambdaS140S0110000_28.z1) {
                ((ICollectIconAnimator) baseIconCollectView.LIZLLL.getValue()).LJLJJL();
            } else {
                ((ICollectIconAnimator) baseIconCollectView.LIZLLL.getValue()).LJLJJI();
                ((BaseIconCollectView) aLambdaS140S0110000_28.l0).LIZ().setImageResource(((BaseIconCollectView) aLambdaS140S0110000_28.l0).LIZIZ);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS140S0110000_28 aLambdaS140S0110000_28) {
        LottieAnimationView lottieAnimationViewCollectAnimView = ((BaseLottieCollectView) aLambdaS140S0110000_28.l0).collectAnimView();
        if (lottieAnimationViewCollectAnimView != null) {
            boolean z = aLambdaS140S0110000_28.z1;
            BaseLottieCollectView baseLottieCollectView = (BaseLottieCollectView) aLambdaS140S0110000_28.l0;
            if (lottieAnimationViewCollectAnimView.isAnimating()) {
                lottieAnimationViewCollectAnimView.cancelAnimation();
            }
            if (lottieAnimationViewCollectAnimView.isShown() && z) {
                lottieAnimationViewCollectAnimView.setMinAndMaxFrame(baseLottieCollectView.getCollectFrameRange().getFirst(), baseLottieCollectView.getCollectFrameRange().getLast());
                lottieAnimationViewCollectAnimView.playAnimation();
            } else {
                lottieAnimationViewCollectAnimView.setMinAndMaxFrame(baseLottieCollectView.getCollectFrameRange().getLast(), baseLottieCollectView.getCollectFrameRange().getLast());
                lottieAnimationViewCollectAnimView.setFrame(baseLottieCollectView.getCollectFrameRange().getLast());
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS140S0110000_28 aLambdaS140S0110000_28) {
        LottieAnimationView lottieAnimationViewCollectAnimView = ((BaseLottieCollectView) aLambdaS140S0110000_28.l0).collectAnimView();
        if (lottieAnimationViewCollectAnimView != null) {
            boolean z = aLambdaS140S0110000_28.z1;
            BaseLottieCollectView baseLottieCollectView = (BaseLottieCollectView) aLambdaS140S0110000_28.l0;
            if (lottieAnimationViewCollectAnimView.isAnimating()) {
                lottieAnimationViewCollectAnimView.cancelAnimation();
            }
            if (lottieAnimationViewCollectAnimView.isShown() && z) {
                lottieAnimationViewCollectAnimView.setMinAndMaxFrame(baseLottieCollectView.getUnCollectFrameRange().getFirst(), baseLottieCollectView.getUnCollectFrameRange().getLast());
                lottieAnimationViewCollectAnimView.playAnimation();
            } else {
                lottieAnimationViewCollectAnimView.setMinAndMaxFrame(baseLottieCollectView.getUnCollectFrameRange().getLast(), baseLottieCollectView.getUnCollectFrameRange().getLast());
                lottieAnimationViewCollectAnimView.setFrame(baseLottieCollectView.getUnCollectFrameRange().getLast());
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS140S0110000_28 aLambdaS140S0110000_28) {
        List<Aweme> listEmptyList;
        InterfaceC2264641Ddj detailPageView = ((TeenAlbumDetailFeedDataExtension) aLambdaS140S0110000_28.l0).getDetailPageView();
        C1320990kN4 c1320990kN4 = ((TeenAlbumDetailFeedDataExtension) aLambdaS140S0110000_28.l0).viewModel;
        if (c1320990kN4 == null || (listEmptyList = c1320990kN4.Yk1()) == null) {
            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        detailPageView.onRefreshResult(listEmptyList, aLambdaS140S0110000_28.z1);
        C1320990kN4 c1320990kN42 = ((TeenAlbumDetailFeedDataExtension) aLambdaS140S0110000_28.l0).viewModel;
        final Aweme aweme = null;
        if (c1320990kN42 != null) {
            List<Aweme> listYk1 = c1320990kN42.Yk1();
            int iIntValue = 0;
            if (listYk1 != null) {
                TeenAlbumDetailFeedDataExtension teenAlbumDetailFeedDataExtension = (TeenAlbumDetailFeedDataExtension) aLambdaS140S0110000_28.l0;
                Iterator<Aweme> it = listYk1.iterator();
                int i = 0;
                while (true) {
                    if (it.hasNext()) {
                        if (Intrinsics.areEqual(it.next().getAid(), ((TeenAlbumDetailFeedParam) teenAlbumDetailFeedDataExtension.getFeedParam()).getTeenAlbumAnchorId())) {
                            break;
                        }
                        i++;
                    } else {
                        i = -1;
                        if (listYk1 != null) {
                            break;
                        }
                    }
                }
                aweme = (Aweme) CollectionsKt___CollectionsKt.getOrNull(listYk1, i);
                if (i > -1 && aweme != null) {
                    ((TeenAlbumDetailFeedDataExtension) aLambdaS140S0110000_28.l0).getFeedContext().feedViewPagerContext().LJIILJJIL(i);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("first load success, move to anchor ");
                    sb.append(i);
                    ALog.i("TeenAlbumDetailFeedDataExtension", StringBuilderCache.release(sb));
                    Integer num = aweme.duration;
                    if (num != null) {
                        iIntValue = num.intValue();
                    }
                    if (((TeenAlbumDetailFeedParam) ((TeenAlbumDetailFeedDataExtension) aLambdaS140S0110000_28.l0).getFeedParam()).getTeenAlbumAnchorProgress() > 0 && iIntValue > 0) {
                        final float teenAlbumAnchorProgress = ((TeenAlbumDetailFeedParam) ((TeenAlbumDetailFeedDataExtension) aLambdaS140S0110000_28.l0).getFeedParam()).getTeenAlbumAnchorProgress() / (iIntValue / 1000.0f);
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("first load success, resume progress ");
                        sb2.append(teenAlbumAnchorProgress);
                        sb2.append(", anchorProgress=");
                        sb2.append(((TeenAlbumDetailFeedParam) ((TeenAlbumDetailFeedDataExtension) aLambdaS140S0110000_28.l0).getFeedParam()).getTeenAlbumAnchorProgress());
                        sb2.append(", awemeDuration=");
                        sb2.append(iIntValue);
                        ALog.i("TeenAlbumDetailFeedDataExtension", StringBuilderCache.release(sb2));
                        final TeenAlbumDetailFeedDataExtension teenAlbumDetailFeedDataExtension2 = (TeenAlbumDetailFeedDataExtension) aLambdaS140S0110000_28.l0;
                        teenAlbumDetailFeedDataExtension2.resumePlayProgressTask = new Runnable() { // from class: X.0kFe
                            public CallbackRunnable _d_p;

                            /* JADX WARN: Multi-variable type inference failed */
                            @Override // java.lang.Runnable
                            public final void run() {
                                StringBuilder sb3 = StringBuilderCache.get();
                                sb3.append("resume progress ");
                                sb3.append(teenAlbumAnchorProgress * 100);
                                sb3.append(", anchorProgress=");
                                sb3.append(((TeenAlbumDetailFeedParam) teenAlbumDetailFeedDataExtension2.getFeedParam()).getTeenAlbumAnchorProgress());
                                ALog.i("TeenAlbumDetailFeedDataExtension", StringBuilderCache.release(sb3));
                                teenAlbumDetailFeedDataExtension2.getFeedContext().feedPlayerContext().seek(aweme, teenAlbumAnchorProgress * 100.0f);
                            }
                        };
                    }
                }
            }
        }
        final TeenAlbumDetailFeedDataExtension teenAlbumDetailFeedDataExtension3 = (TeenAlbumDetailFeedDataExtension) aLambdaS140S0110000_28.l0;
        ThreadUtils.runOnUiThread(new Runnable() { // from class: X.0kFr
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                teenAlbumDetailFeedDataExtension3.startObserverDataUpdate();
            }
        });
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS140S0110000_28 aLambdaS140S0110000_28) {
        int i;
        int i2;
        int i3;
        int i4;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        int i5;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        int i6;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View view;
        View view2;
        int i7;
        View view3;
        int iLJII;
        View view4;
        int i8;
        C1311950k8U c1311950k8U = (C1311950k8U) aLambdaS140S0110000_28.l0;
        boolean z = aLambdaS140S0110000_28.z1;
        c1311950k8U.getClass();
        int i9 = 0;
        if (!SetsKt__SetsKt.setOf((Object[]) new Integer[]{1, 2, 4}).contains(Integer.valueOf(ComplianceServiceProvider.teenModeService().getMinorModeType()))) {
            if (z) {
                i8 = R.drawable.__res_0x7f085e08;
            } else {
                i8 = R.drawable.__res_0x7f085e09;
            }
            ImageView imageView = (ImageView) c1311950k8U.LJI.getValue();
            if (imageView != null) {
                imageView.setImageResource(i8);
            }
        } else {
            if (z) {
                i = R.drawable.__res_0x7f085e13;
            } else {
                i = R.drawable.__res_0x7f085e14;
            }
            ImageView imageView2 = (ImageView) c1311950k8U.LIZJ.getValue();
            if (imageView2 != null) {
                imageView2.setImageResource(i);
            }
            ImageView imageView3 = (ImageView) c1311950k8U.LIZLLL.getValue();
            if (imageView3 != null) {
                imageView3.setImageResource(i);
            }
            if (z) {
                View view5 = (View) c1311950k8U.LIZLLL.getValue();
                if (view5 != null) {
                    view5.setAlpha(0.75f);
                }
                i2 = R.color.__res_0x7f061b17;
            } else {
                View view6 = (View) c1311950k8U.LIZLLL.getValue();
                if (view6 != null) {
                    view6.setAlpha(1.0f);
                }
                if (HomePageTabActivityVMKt.getRecommendTabIsSelected((HomePageTabActivityVM) c1311950k8U.LIZIZ.getValue()) && HomePageTabActivityVMKt.getRecommendC2IsSelected((HomePageTabActivityVM) c1311950k8U.LIZIZ.getValue())) {
                    i2 = R.color.__res_0x7f060091;
                } else {
                    i2 = R.color.__res_0x7f060078;
                }
            }
            ShapeButton shapeButton = (ShapeButton) c1311950k8U.LJ.getValue();
            if (shapeButton != null) {
                int iLJII2 = UiExtKt.LJII(i2);
                if (iLJII2 != 0) {
                    shapeButton.c = iLJII2;
                }
                shapeButton.requestLayout();
            }
            if (z) {
                i3 = R.color.__res_0x7f060750;
            } else {
                i3 = R.color.__res_0x7f0606ba;
            }
            TextView textView = (TextView) c1311950k8U.LJFF.getValue();
            if (textView != null) {
                textView.setTextColor(UiExtKt.LJII(i3));
            }
            if (z) {
                i4 = R.color.Transparent;
            } else {
                i4 = R.color.__res_0x7f06010e;
            }
            TextView textView2 = (TextView) c1311950k8U.LJFF.getValue();
            if (textView2 != null) {
                textView2.setShadowLayer(2.0f, 0.0f, UnitUtils.dp2px(2), UiExtKt.LJII(i4));
            }
        }
        C1311950k8U c1311950k8U2 = (C1311950k8U) aLambdaS140S0110000_28.l0;
        boolean z2 = aLambdaS140S0110000_28.z1;
        TeenAmeBaseFragment teenAmeBaseFragment = c1311950k8U2.LIZ;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = null;
        if (teenAmeBaseFragment != null && (view4 = teenAmeBaseFragment.getView()) != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view4, R.id.z3s);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
        }
        ImageView imageView4 = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        int i10 = R.color.TextReverse;
        if (imageView4 != null) {
            if (z2) {
                iLJII = UiExtKt.LJII(R.color.TextReverse);
            } else {
                iLJII = -1;
            }
            imageView4.setColorFilter(iLJII);
        }
        if (z2) {
            i5 = R.color.__res_0x7f061b2f;
        } else {
            i5 = R.color.__res_0x7f061b2e;
            i10 = R.color.BGReverse;
        }
        TeenAmeBaseFragment teenAmeBaseFragment2 = c1311950k8U2.LIZ;
        if (teenAmeBaseFragment2 != null && (view3 = teenAmeBaseFragment2.getView()) != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view3, R.id.z3r);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = null;
        }
        DmtTabLayout dmtTabLayout = (DmtTabLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        if (dmtTabLayout != null) {
            dmtTabLayout.setSelectedTabIndicatorColor(UiExtKt.LJII(i10));
            int tabCount = dmtTabLayout.getTabCount();
            if (tabCount >= 0) {
                while (true) {
                    View viewLJIIL = dmtTabLayout.LJIIL(i9);
                    if (viewLJIIL != null) {
                        TextView textView3 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLJIIL, android.R.id.text1);
                        if (textView3 != null) {
                            textView3.setTextColor(AppCompatResources.getColorStateList(UiExtKt.LJI(), i5));
                            if (z2) {
                                i7 = R.color.Transparent;
                            } else {
                                i7 = R.color.__res_0x7f06010e;
                            }
                            textView3.setShadowLayer(2.0f, 0.0f, UnitUtils.dp2px(2), UiExtKt.LJII(i7));
                        }
                        if (i9 == tabCount) {
                            break;
                        }
                        i9++;
                    } else {
                        break;
                    }
                }
            }
        }
        C1311950k8U c1311950k8U3 = (C1311950k8U) aLambdaS140S0110000_28.l0;
        boolean z3 = aLambdaS140S0110000_28.z1;
        c1311950k8U3.getClass();
        if (z3) {
            i6 = R.drawable.__res_0x7f085e10;
        } else {
            i6 = R.drawable.__res_0x7f085e0f;
        }
        TeenAmeBaseFragment teenAmeBaseFragment3 = c1311950k8U3.LIZ;
        if (teenAmeBaseFragment3 != null && (view2 = teenAmeBaseFragment3.getView()) != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.z3p);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = null;
        }
        LottieAnimationView lottieAnimationView = (LottieAnimationView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        if (lottieAnimationView != null) {
            lottieAnimationView.cancelAnimation();
        }
        TeenAmeBaseFragment teenAmeBaseFragment4 = c1311950k8U3.LIZ;
        if (teenAmeBaseFragment4 != null && (view = teenAmeBaseFragment4.getView()) != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.z3p);
        }
        LottieAnimationView lottieAnimationView2 = (LottieAnimationView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        if (lottieAnimationView2 != null) {
            lottieAnimationView2.setImageResource(i6);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS140S0110000_28(TeenAlbumDetailFeedDataExtension teenAlbumDetailFeedDataExtension, boolean z, int i) {
        super(0);
        this.$t = i;
        this.l0 = teenAlbumDetailFeedDataExtension;
        this.z1 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS140S0110000_28(TeenModeStatusListener teenModeStatusListener, boolean z, int i) {
        super(0);
        this.$t = i;
        this.l0 = teenModeStatusListener;
        this.z1 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS140S0110000_28(C1311950k8U c1311950k8U, boolean z, int i) {
        super(0);
        this.$t = i;
        this.l0 = c1311950k8U;
        this.z1 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS140S0110000_28(BaseLottieCollectView baseLottieCollectView, boolean z, int i) {
        super(0);
        this.$t = i;
        this.l0 = baseLottieCollectView;
        this.z1 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS140S0110000_28(BaseIconCollectView baseIconCollectView, boolean z, int i) {
        super(0);
        this.$t = i;
        this.l0 = baseIconCollectView;
        this.z1 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS140S0110000_28(boolean z, CommerceCoverManager commerceCoverManager, int i) {
        super(0);
        this.$t = i;
        this.z1 = z;
        this.l0 = commerceCoverManager;
    }
}
