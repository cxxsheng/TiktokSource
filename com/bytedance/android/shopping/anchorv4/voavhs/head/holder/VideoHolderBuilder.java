package com.bytedance.android.shopping.anchorv4.voavhs.head.holder;

import X.AbstractC321350Cby;
import X.C05DT;
import X.C0CSY;
import X.C0CT0;
import X.C0CWR;
import X.C318170CSm;
import X.C320380CaP;
import X.C320660Car;
import X.C320790Cb4;
import X.C321490CcC;
import X.C321570CcK;
import X.C321580CcL;
import X.C322460Cdl;
import X.C329450Cp2;
import X.C329630CpK;
import X.C332540Cu1;
import X.C357840Dtj;
import X.InterfaceC321080CbX;
import X.InterfaceC321340Cbx;
import X.InterfaceC331340Cs5;
import Y.ACListenerS42S0100000_4;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.model.ECUrlModel;
import com.bytedance.android.ec.sdk.helper.ECAppInfoService;
import com.bytedance.android.shopping.anchorv3.detail.widget.playerblock.PlayerBlock;
import com.bytedance.android.shopping.anchorv4.voavhs.head.base.GaussianBlurConfig;
import com.bytedance.android.shopping.anchorv4.voavhs.head.base.HeadViewType;
import com.bytedance.android.shopping.anchorv4.voavhs.head.holder.VideoHolderBuilder;
import com.bytedance.android.shopping.anchorv4.voavhs.head.view.AnchorV4VideoView;
import com.bytedance.android.shopping.anchorv4.voavhs.head.vo.CommentVideoInfo;
import com.bytedance.android.ui.ec.widget.ecdraweeview.ECDraweeView;
import com.bytedance.commerce.base.view.ViewKt;
import com.facebook.drawee.drawable.ScalingUtils;
import com.ss.android.ugc.aweme.R;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS112S0101000_7;
import kotlin.jvm.internal.ALambdaS838S0100000_7;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class VideoHolderBuilder extends AbstractC321350Cby<C321570CcK> {
    public final InterfaceC321340Cbx i;
    public final C329450Cp2 j;
    public final boolean k;
    public Function2<? super Integer, ? super Float, Unit> l;

    /* renamed from: m, reason: collision with root package name */
    public final List<InterfaceC321080CbX> f7064m;

    @Override // X.AbstractC321350Cby, X.C0CUR
    public void LJFF(float f) {
    }

    public final class OptVideoLoadManager implements C0CT0 {
        public final C321570CcK a;
        public final Integer b;
        public final int c;
        public final ViewGroup d;
        public final View e;
        public AnchorV4VideoView f;

        @Override // X.C0CTM
        public final void onPause() {
        }

        @Override // X.C0CTM
        public final void onResume() {
        }

        @Override // X.C0CT0
        public void LIZIZ() {
            AnchorV4VideoView anchorV4VideoView = this.f;
            if (anchorV4VideoView != null) {
                anchorV4VideoView.LIZIZ();
            }
        }

        @Override // X.C0CT0
        public final void LIZJ() {
            AnchorV4VideoView anchorV4VideoView = this.f;
            if (anchorV4VideoView != null) {
                anchorV4VideoView.LIZJ();
            }
        }

        @Override // X.C0CT0
        public void LJII() {
            AnchorV4VideoView anchorV4VideoView = this.f;
            if (anchorV4VideoView != null) {
                anchorV4VideoView.LJII();
            }
        }

        @Override // X.C0CTM
        public final void onDestroy() {
            AnchorV4VideoView anchorV4VideoView = this.f;
            if (anchorV4VideoView != null) {
                anchorV4VideoView.onDestroy();
            }
        }

        public final AnchorV4VideoView LJ() {
            if (this.f == null) {
                AnchorV4VideoView anchorV4VideoViewLIZLLL = LIZLLL(new ALambdaS838S0100000_7(this, 450));
                this.d.addView(anchorV4VideoViewLIZLLL);
                this.f = anchorV4VideoViewLIZLLL;
            }
            return this.f;
        }

        @Override // X.C0CT0
        public void LIZ(boolean z) {
            AnchorV4VideoView anchorV4VideoView = this.f;
            if (anchorV4VideoView != null) {
                anchorV4VideoView.LIZ(z);
            }
        }

        @Override // X.C0CT0
        public void LJFF(float f) {
            AnchorV4VideoView anchorV4VideoView = this.f;
            if (anchorV4VideoView != null) {
                anchorV4VideoView.LJFF(f);
            }
        }

        @Override // X.C0CT0
        public final void LJIIL(boolean z) {
            AnchorV4VideoView anchorV4VideoView = this.f;
            if (anchorV4VideoView != null) {
                anchorV4VideoView.LJIIL(z);
            }
        }

        public final AnchorV4VideoView LIZLLL(Function0<Unit> function0) {
            GaussianBlurConfig gaussianBlurConfig;
            final AnchorV4VideoView anchorV4VideoView = new AnchorV4VideoView(VideoHolderBuilder.this.b);
            VideoHolderBuilder videoHolderBuilder = VideoHolderBuilder.this;
            anchorV4VideoView.setIsSmallComponent(videoHolderBuilder.k);
            this.f = anchorV4VideoView;
            C321570CcK c321570CcK = this.a;
            anchorV4VideoView.LIZLLL(c321570CcK, videoHolderBuilder.c, new C321490CcC(this.b, videoHolderBuilder, c321570CcK, videoHolderBuilder.i), function0);
            C321570CcK c321570CcK2 = this.a;
            ((ArrayList) anchorV4VideoView.j).add(new ALambdaS112S0101000_7(videoHolderBuilder, this.c, 2));
            ((ArrayList) videoHolderBuilder.f7064m).add(new InterfaceC321080CbX() { // from class: X.0Com
                @Override // X.InterfaceC321080CbX
                public final void pauseVideo() {
                    PlayerBlock playerBlock = anchorV4VideoView.e;
                    if (playerBlock != null) {
                        playerBlock.LJJII(true);
                    }
                }

                @Override // X.InterfaceC321080CbX
                public final void LIZ(float f) {
                    C329430Cp0 c329430Cp0;
                    InterfaceC329490Cp6 interfaceC329490Cp6;
                    PlayerBlock playerBlock = anchorV4VideoView.e;
                    if (playerBlock != null) {
                        Function1<? super Boolean, Unit> function1 = playerBlock.z;
                        if (function1 != null) {
                            function1.invoke(Boolean.valueOf(playerBlock.isPlaying()));
                        }
                        if (playerBlock.isPlaying()) {
                            if (playerBlock.q) {
                                playerBlock.LJIJI();
                                playerBlock.LJJIFFI();
                            } else {
                                Function0<Unit> function02 = playerBlock.p;
                                if (function02 != null) {
                                    function02.invoke();
                                }
                            }
                        } else {
                            if (playerBlock.f7026t && (c329430Cp0 = playerBlock.K) != null && (interfaceC329490Cp6 = c329430Cp0.LIZIZ) != null && interfaceC329490Cp6.LIZJ(c329430Cp0)) {
                                playerBlock.LJIIJ(null, false);
                            }
                            playerBlock.LJI();
                            PlayerBlock.LJIJJ(playerBlock, false, false, null, 7);
                        }
                        playerBlock.LJJIIZ(f);
                    }
                }
            });
            if (c321570CcK2 != null) {
                gaussianBlurConfig = c321570CcK2.LJII;
            } else {
                gaussianBlurConfig = null;
            }
            anchorV4VideoView.l = gaussianBlurConfig;
            if (gaussianBlurConfig != null) {
                anchorV4VideoView.LJ();
                PlayerBlock playerBlock = anchorV4VideoView.e;
                if (playerBlock != null) {
                    playerBlock.LIZLLL(new Function1<Boolean, Unit>() { // from class: com.bytedance.android.shopping.anchorv4.voavhs.head.view.AnchorV4VideoView$configBlurSetting$1
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
                            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
                            int i;
                            PlayerBlock playerBlock2;
                            int i2;
                            boolean zBooleanValue = bool.booleanValue();
                            AnchorV4VideoView anchorV4VideoView2 = anchorV4VideoView;
                            anchorV4VideoView2.o = zBooleanValue;
                            View view = anchorV4VideoView2.f7065m;
                            int i3 = 8;
                            if (view != null) {
                                if (zBooleanValue) {
                                    i2 = 8;
                                } else {
                                    i2 = 0;
                                }
                                view.setVisibility(i2);
                            }
                            AnchorV4VideoView anchorV4VideoView3 = anchorV4VideoView;
                            ECDraweeView eCDraweeView = anchorV4VideoView3.n;
                            if (eCDraweeView != null) {
                                if (zBooleanValue || ((playerBlock2 = anchorV4VideoView3.e) != null && !playerBlock2.getCompleteMode())) {
                                    i = 8;
                                } else {
                                    i = 0;
                                }
                                eCDraweeView.setVisibility(i);
                            }
                            PlayerBlock playerBlock3 = anchorV4VideoView.e;
                            if (playerBlock3 != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(playerBlock3, R.id.blx)) != null) {
                                if (zBooleanValue) {
                                    i3 = 0;
                                }
                                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(i3);
                            }
                            ECDraweeView eCDraweeView2 = anchorV4VideoView.n;
                            if (eCDraweeView2 != null && eCDraweeView2.getVisibility() == 0) {
                                anchorV4VideoView.LJ();
                            }
                            anchorV4VideoView.LJIILIIL(false);
                            return Unit.INSTANCE;
                        }
                    });
                }
            }
            return anchorV4VideoView;
        }

        public OptVideoLoadManager(C321570CcK c321570CcK, Integer num, int i) {
            InterfaceC321340Cbx interfaceC321340Cbx;
            int i2;
            C329630CpK c329630CpK;
            this.a = c321570CcK;
            this.b = num;
            this.c = i;
            if (num == null || num.intValue() != 0 || ((c321570CcK != null && (c329630CpK = c321570CcK.LIZ) != null && c329630CpK.LJIIJ()) || (interfaceC321340Cbx = VideoHolderBuilder.this.c) == null || !interfaceC321340Cbx.LJIIJJI() || (((i2 = C332540Cu1.LIZ) != 2 && i2 != 4) || VideoHolderBuilder.this.c.LJIIIIZZ() >= 2))) {
                this.d = LIZLLL(null);
                VideoHolderBuilder.this.getClass();
                ((ArrayList) VideoHolderBuilder.this.d).add(this);
                return;
            }
            C05DT c05dt = new C05DT(VideoHolderBuilder.this.b, this);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c05dt, new ViewGroup.LayoutParams(-1, -1));
            FrameLayout frameLayout = new FrameLayout(c05dt.getContext());
            this.e = frameLayout;
            Context context = frameLayout.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            ECDraweeView eCDraweeView = new ECDraweeView(context, null, 0);
            eCDraweeView.setAdjustMode(1);
            frameLayout.addView(eCDraweeView, -2, -1);
            ImageView imageView = new ImageView(frameLayout.getContext());
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(C357840Dtj.LIZ(79), C357840Dtj.LIZ(79));
            layoutParams.gravity = 17;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(imageView, layoutParams);
            imageView.setAlpha(0.5f);
            imageView.setImageResource(R.drawable.__res_0x7f081ada);
            frameLayout.addView(imageView);
            if (ECAppInfoService.INSTANCE.isLocalTest()) {
                View view = new View(frameLayout.getContext());
                FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(C357840Dtj.LIZ(40), C357840Dtj.LIZ(40));
                layoutParams2.gravity = 19;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, layoutParams2);
                view.setAlpha(0.5f);
                view.setBackgroundColor(-65536);
                frameLayout.addView(view);
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(frameLayout, new ACListenerS42S0100000_4(this, 39));
            c05dt.addView(frameLayout, -1, -1);
            this.d = c05dt;
            InterfaceC321340Cbx interfaceC321340Cbx2 = VideoHolderBuilder.this.c;
            if (interfaceC321340Cbx2 != null) {
                interfaceC321340Cbx2.LJJI(new ALambdaS838S0100000_7(this, 449));
            }
            ((ArrayList) VideoHolderBuilder.this.d).add(this);
        }
    }

    public static boolean LJJIII(C321570CcK c321570CcK) {
        if (c321570CcK != null && c321570CcK.LJIIIIZZ && c321570CcK.LJIIJJI) {
            return true;
        }
        return false;
    }

    public static AnchorV4VideoView LJJII(View view) {
        View view2;
        List<View> children;
        if (!(view instanceof ViewGroup) || view == null || (children = ViewKt.getChildren(view)) == null || (view2 = (View) CollectionsKt___CollectionsKt.getOrNull(children, CollectionsKt__CollectionsKt.getLastIndex(children))) == null) {
            view2 = null;
        }
        if (view2 instanceof AnchorV4VideoView) {
            return (AnchorV4VideoView) view2;
        }
        if (!(view2 instanceof C05DT)) {
            return null;
        }
        OptVideoLoadManager optVideoLoadManager = ((C05DT) view2).a;
        optVideoLoadManager.LJ();
        return optVideoLoadManager.f;
    }

    /* JADX WARN: Type inference failed for: r12v0, types: [com.bytedance.android.shopping.anchorv4.voavhs.head.holder.VideoHolderBuilder$trans2CustomHolderVO$1] */
    @Override // X.InterfaceC321470CcA
    public final C0CWR LJIIJJI(final C320660Car nodeVO) {
        String strLJIIIIZZ;
        CommentVideoInfo commentVideoInfo;
        Intrinsics.checkNotNullParameter(nodeVO, "nodeVO");
        C329630CpK c329630CpK = nodeVO.LJIIIIZZ;
        GaussianBlurConfig gaussianBlurConfig = null;
        if (c329630CpK != null) {
            boolean z = C329630CpK.LJ;
            strLJIIIIZZ = c329630CpK.LJIIIIZZ(null);
        } else {
            strLJIIIIZZ = null;
        }
        if (Intrinsics.areEqual(strLJIIIIZZ, "3_4") || Intrinsics.areEqual(strLJIIIIZZ, "9_16")) {
            gaussianBlurConfig = new GaussianBlurConfig(Integer.valueOf(C357840Dtj.LIZIZ(30)), 24, "#80666666");
        }
        C329630CpK c329630CpK2 = nodeVO.LJIIIIZZ;
        String str = nodeVO.LJIIIZ;
        ECUrlModel eCUrlModel = nodeVO.LJII;
        C329450Cp2 c329450Cp2 = this.j;
        C320660Car.LJJIJIL.getClass();
        String str2 = C320660Car.LJJIJL.get(Integer.valueOf(C320790Cb4.LIZ(nodeVO.LJIIL)));
        String str3 = nodeVO.LJIJJ;
        GaussianBlurConfig gaussianBlurConfig2 = nodeVO.LJIL;
        if (gaussianBlurConfig2 != null) {
            gaussianBlurConfig = gaussianBlurConfig2;
        }
        boolean zAreEqual = Intrinsics.areEqual(nodeVO.LIZ, HeadViewType.GOOD_COMMENT.getType());
        C318170CSm c318170CSm = nodeVO.LJJIII;
        if (c318170CSm != null && (commentVideoInfo = c318170CSm.LIZ) != null) {
            commentVideoInfo.getMoreText();
        }
        return new C321570CcK(c329630CpK2, str, eCUrlModel, c329450Cp2, str2, str3, gaussianBlurConfig, zAreEqual, c318170CSm, new Function0<Bundle>() { // from class: com.bytedance.android.shopping.anchorv4.voavhs.head.holder.VideoHolderBuilder$trans2CustomHolderVO$1
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Bundle invoke() {
                C320380CaP c320380CaP = nodeVO.LJJIIJ;
                if (c320380CaP != null) {
                    return c320380CaP.LIZ;
                }
                return null;
            }
        }, nodeVO.LJJIIJZLJL);
    }

    @Override // X.AbstractC321350Cby
    public final C0CSY LJIJI(C0CWR c0cwr, Integer num) {
        return new C321490CcC(num, this, (C321570CcK) c0cwr, this.i);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.AbstractC321350Cby
    public final List LJIJJ(C0CWR c0cwr, final Function0 rootView) {
        C321580CcL c321580CcL;
        String str;
        String strLIZLLL;
        AnchorV4VideoView anchorV4VideoViewLJJII;
        C329630CpK c329630CpK;
        final C321570CcK c321570CcK = (C321570CcK) c0cwr;
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        if (c321570CcK != null && c321570CcK.LJIIIIZZ && c321570CcK.LJIIIZ != null && !c321570CcK.LJIIJJI) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        Float videoProgress = null;
        if (LJJIII(c321570CcK)) {
            c321580CcL = 0;
        } else {
            c321580CcL = new InterfaceC331340Cs5() { // from class: X.0CcL
                @Override // X.InterfaceC331340Cs5
                public final AbstractC329930Cpo LIZ() {
                    return null;
                }

                @Override // X.InterfaceC331340Cs5
                public final Integer LIZIZ() {
                    return null;
                }

                @Override // X.InterfaceC333440CvT
                public final void onTransitionBegin(int i) {
                }

                @Override // X.InterfaceC333440CvT
                public final void onTransitionChanged(int i, float f) {
                }

                @Override // X.InterfaceC331340Cs5
                public final C329630CpK getPlayInfo() {
                    C321570CcK c321570CcK2 = c321570CcK;
                    if (c321570CcK2 != null) {
                        return c321570CcK2.LIZ;
                    }
                    return null;
                }

                @Override // X.InterfaceC333440CvT
                public final PlayerBlock getPlayer() {
                    VideoHolderBuilder videoHolderBuilder = this.a;
                    View viewInvoke = rootView.invoke();
                    videoHolderBuilder.getClass();
                    AnchorV4VideoView anchorV4VideoViewLJJII2 = VideoHolderBuilder.LJJII(viewInvoke);
                    if (anchorV4VideoViewLJJII2 != null) {
                        return anchorV4VideoViewLJJII2.getPlayerBlock();
                    }
                    return null;
                }
            };
        }
        if (c321570CcK != null) {
            str = c321570CcK.LJI;
        } else {
            str = null;
        }
        boolean zLJJIII = LJJIII(c321570CcK);
        if (c321570CcK != null && c321570CcK.LJIIIIZZ && c321570CcK.LJIIJJI && (c329630CpK = c321570CcK.LIZ) != null) {
            boolean z = C329630CpK.LJ;
            strLIZLLL = c329630CpK.LIZLLL(false);
        } else {
            strLIZLLL = null;
        }
        if (LJJIII(c321570CcK) && (anchorV4VideoViewLJJII = LJJII((View) rootView.invoke())) != null) {
            videoProgress = anchorV4VideoViewLJJII.getVideoProgress();
        }
        return CollectionsKt__CollectionsJVMKt.listOf(new C322460Cdl(null, null, null, c321580CcL, null, str, zLJJIII, videoProgress, strLIZLLL, 1079));
    }

    @Override // X.AbstractC321350Cby
    public final View LJIL(C0CWR c0cwr, Integer num, int i) {
        return new OptVideoLoadManager((C321570CcK) c0cwr, num, i).d;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VideoHolderBuilder(Context context, InterfaceC321340Cbx interfaceC321340Cbx, C329450Cp2 c329450Cp2, boolean z) {
        super(context, interfaceC321340Cbx);
        Intrinsics.checkNotNullParameter(context, "context");
        this.i = interfaceC321340Cbx;
        this.j = c329450Cp2;
        this.k = z;
        this.f7064m = new ArrayList();
    }

    @Override // X.AbstractC321350Cby
    public final void LJJI(Context context, View rootView, C0CWR headNodeVO, int i) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        Intrinsics.checkNotNullParameter(headNodeVO, "headNodeVO");
        ECDraweeView eCDraweeView = (ECDraweeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.ata);
        eCDraweeView.setAdjustMode(0);
        Intrinsics.checkNotNull(eCDraweeView);
        ViewGroup.LayoutParams layoutParams = eCDraweeView.getLayoutParams();
        layoutParams.width = -1;
        layoutParams.height = -1;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(eCDraweeView, layoutParams);
        eCDraweeView.getHierarchy().setActualImageScaleType(ScalingUtils.ScaleType.CENTER_CROP);
    }
}
