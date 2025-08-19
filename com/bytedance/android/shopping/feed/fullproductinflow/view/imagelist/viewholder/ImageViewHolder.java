package com.bytedance.android.shopping.feed.fullproductinflow.view.imagelist.viewholder;

import X.C0DD2;
import X.C0DE8;
import X.C0DGI;
import X.C0DGL;
import X.C0OL7;
import X.C1886380z4z;
import X.C321390Cc2;
import X.C338910DAg;
import X.C339620DCz;
import X.C357840Dtj;
import Y.AObjectS147S0100000_7;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.model.BtmModel;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.android.ec.core.imagex.ImageHelper;
import com.bytedance.android.ec.core.utils.ScreenUtils;
import com.bytedance.android.ec.model.ECUrlModel;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.shopping.api.host.IEShoppingHostService;
import com.bytedance.android.shopping.feed.fullproductinflow.view.imagelist.viewholder.ImageViewHolder;
import com.bytedance.android.shopping.feed.fullproductinflow.viewmodel.ProductCardViewModel;
import com.bytedance.android.shopping.feed.model.feedbackboard.FeedbackBoardDataUtils;
import com.bytedance.android.shopping.feed.repository.api.ReqFeedbackPanelDataViewType;
import com.bytedance.android.shopping.feedbackpanel.FeedbackPanelDialog;
import com.bytedance.android.ui.ec.widget.ecdraweeview.ECDraweeView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import defpackage.v2;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.jvm.internal.AFLambdaS303S0000000_7;
import kotlin.jvm.internal.ALambdaS480S0200000_7;
import kotlin.jvm.internal.ALambdaS838S0100000_7;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes53.dex */
public final class ImageViewHolder extends RecyclerView.ViewHolder {
    public final Context a;
    public final ECDraweeView b;
    public final FrameLayout c;
    public final ECDraweeView d;
    public final FrameLayout e;
    public final ECDraweeView f;
    public final FrameLayout g;
    public final ECDraweeView h;
    public C0DD2 i;
    public final Lazy j;
    public final Lazy k;

    public final int l2() {
        return ((Number) this.j.getValue()).intValue();
    }

    public final BtmModel i2() {
        C0DE8 c0de8LIZIZ;
        Integer numValueOf;
        ProductCardViewModel productCardViewModel;
        C339620DCz c339620DCz;
        C0DD2 c0dd2 = this.i;
        Fragment fragment = null;
        if (c0dd2 != null && (c339620DCz = c0dd2.LIZIZ) != null) {
            c0de8LIZIZ = c339620DCz.LIZIZ();
        } else {
            c0de8LIZIZ = null;
        }
        BtmModel btmModel = new BtmModel();
        if (c0de8LIZIZ != null) {
            numValueOf = Integer.valueOf(c0de8LIZIZ.LJIL);
        } else {
            numValueOf = null;
        }
        btmModel.setBtm(C338910DAg.LIZ(numValueOf, "c998135.d52782"));
        if (c0de8LIZIZ != null && (productCardViewModel = c0de8LIZIZ.LJIJI) != null) {
            fragment = productCardViewModel.LJIIJ;
        }
        PageFinder pageFinderVia = PageFinder.via(fragment);
        Intrinsics.checkNotNullExpressionValue(pageFinderVia, "via(...)");
        btmModel.setPageFinder(pageFinderVia);
        return btmModel;
    }

    public final float j2() {
        int width;
        ECUrlModel eCUrlModel;
        ECUrlModel eCUrlModel2;
        C0DD2 c0dd2 = this.i;
        int height = 0;
        if (c0dd2 != null && (eCUrlModel2 = c0dd2.LIZ) != null) {
            width = eCUrlModel2.getWidth();
        } else {
            width = 0;
        }
        C0DD2 c0dd22 = this.i;
        if (c0dd22 != null && (eCUrlModel = c0dd22.LIZ) != null) {
            height = eCUrlModel.getHeight();
        }
        if (width <= 0 || height <= 0) {
            return 1.0f;
        }
        return (height * 1.0f) / width;
    }

    public final int o2(C0DGI c0dgi) {
        Pair<Integer, Integer> pairK2 = k2(c0dgi);
        int iIntValue = pairK2.getSecond().intValue();
        ECDraweeView eCDraweeView = this.d;
        if (eCDraweeView != null) {
            int iIntValue2 = pairK2.getFirst().intValue();
            ViewGroup.LayoutParams layoutParams = eCDraweeView.getLayoutParams();
            if (layoutParams != null) {
                layoutParams.width = iIntValue2;
                layoutParams.height = iIntValue;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(eCDraweeView, layoutParams);
            }
        }
        FrameLayout frameLayout = this.e;
        if (frameLayout != null) {
            p2(iIntValue, frameLayout);
        }
        ECDraweeView eCDraweeView2 = this.f;
        if (eCDraweeView2 != null) {
            p2(iIntValue, eCDraweeView2);
        }
        return iIntValue;
    }

    public final Pair<Integer, Integer> k2(C0DGI c0dgi) {
        if (c0dgi == null) {
            return new Pair<>(Integer.valueOf(l2()), Integer.valueOf(l2()));
        }
        if (c0dgi.LIZ) {
            int iL2 = l2();
            return new Pair<>(Integer.valueOf((int) (iL2 / j2())), Integer.valueOf(iL2));
        }
        int iL22 = l2();
        return new Pair<>(Integer.valueOf(iL22), Integer.valueOf((int) (iL22 * j2())));
    }

    public final void m2(int i) {
        int i2;
        C339620DCz c339620DCz;
        ProductCardViewModel productCardViewModel;
        LiveData liveData;
        C339620DCz c339620DCz2;
        ProductCardViewModel productCardViewModel2;
        C0DD2 c0dd2 = this.i;
        if (c0dd2 != null && (c339620DCz2 = c0dd2.LIZIZ) != null && (productCardViewModel2 = c339620DCz2.LJIJI) != null) {
            i2 = productCardViewModel2.LJIIIIZZ;
        } else {
            i2 = 0;
        }
        int i3 = i2 + i;
        FrameLayout frameLayout = this.g;
        if (frameLayout != null) {
            p2(i3, frameLayout);
        }
        C0DD2 c0dd22 = this.i;
        if (c0dd22 != null && (c339620DCz = c0dd22.LIZIZ) != null && (productCardViewModel = c339620DCz.LJIJI) != null && (liveData = (LiveData) productCardViewModel.LJI.getValue()) != null) {
            liveData.setValue(Integer.valueOf(i3 + C357840Dtj.LIZIZ(12)));
        }
    }

    public final void h2(C0DD2 imageItemData) {
        int width;
        ECUrlModel eCUrlModel;
        ECUrlModel eCUrlModel2;
        ECUrlModel eCUrlModel3;
        ECUrlModel eCUrlModel4;
        LifecycleOwner lifecycleOwner;
        C339620DCz c339620DCz;
        ProductCardViewModel productCardViewModel;
        LiveData liveData;
        C0DGI c0dgi;
        C339620DCz c339620DCz2;
        ProductCardViewModel productCardViewModel2;
        LiveData liveData2;
        ECUrlModel eCUrlModel5;
        Intrinsics.checkNotNullParameter(imageItemData, "imageItemData");
        this.i = imageItemData;
        ECUrlModel eCUrlModel6 = imageItemData.LIZ;
        int height = 0;
        if (eCUrlModel6 != null) {
            width = eCUrlModel6.getWidth();
        } else {
            width = 0;
        }
        C0DD2 c0dd2 = this.i;
        if (c0dd2 != null && (eCUrlModel5 = c0dd2.LIZ) != null) {
            height = eCUrlModel5.getHeight();
        }
        if (width > 0 && height > 0) {
            C0DD2 c0dd22 = this.i;
            if (c0dd22 != null && (c339620DCz2 = c0dd22.LIZIZ) != null && (productCardViewModel2 = c339620DCz2.LJIJI) != null && (liveData2 = (LiveData) productCardViewModel2.LJ.getValue()) != null) {
                c0dgi = (C0DGI) liveData2.getValue();
            } else {
                c0dgi = null;
            }
            int iO2 = o2(c0dgi);
            ECDraweeView eCDraweeView = this.b;
            if (eCDraweeView != null) {
                p2(iO2, eCDraweeView);
            }
            ECDraweeView eCDraweeView2 = this.h;
            if (eCDraweeView2 != null) {
                p2(iO2, eCDraweeView2);
            }
        }
        C0DD2 c0dd23 = this.i;
        if (c0dd23 != null) {
            eCUrlModel = c0dd23.LIZ;
        } else {
            eCUrlModel = null;
        }
        C0OL7 c0ol7 = new C0OL7(eCUrlModel, C0DGL.LIZ());
        c0ol7.LIZIZ(48, 2);
        ECDraweeView inflowFullTopImage = this.b;
        Intrinsics.checkNotNullExpressionValue(inflowFullTopImage, "inflowFullTopImage");
        c0ol7.LIZ(inflowFullTopImage);
        C0DD2 c0dd24 = this.i;
        if (c0dd24 != null) {
            eCUrlModel2 = c0dd24.LIZ;
        } else {
            eCUrlModel2 = null;
        }
        C0OL7 c0ol72 = new C0OL7(eCUrlModel2, C0DGL.LIZ());
        c0ol72.LIZIZ(48, 2);
        ECDraweeView inflowFullImageContainerBackground = this.f;
        Intrinsics.checkNotNullExpressionValue(inflowFullImageContainerBackground, "inflowFullImageContainerBackground");
        c0ol72.LIZ(inflowFullImageContainerBackground);
        ECDraweeView inflowFullImage = this.d;
        Intrinsics.checkNotNullExpressionValue(inflowFullImage, "inflowFullImage");
        C0DD2 c0dd25 = this.i;
        if (c0dd25 != null) {
            eCUrlModel3 = c0dd25.LIZ;
        } else {
            eCUrlModel3 = null;
        }
        ImageHelper.LIZIZ(inflowFullImage, eCUrlModel3, new C1886380z4z("ec_goods_feed", "ec_goods_feed_banner"), null, null, null, null);
        C0DD2 c0dd26 = this.i;
        if (c0dd26 != null) {
            eCUrlModel4 = c0dd26.LIZ;
        } else {
            eCUrlModel4 = null;
        }
        C0OL7 c0ol73 = new C0OL7(eCUrlModel4, C0DGL.LIZ());
        c0ol73.LIZIZ(48, 2);
        ECDraweeView inflowFullBottomImage = this.h;
        Intrinsics.checkNotNullExpressionValue(inflowFullBottomImage, "inflowFullBottomImage");
        c0ol73.LIZ(inflowFullBottomImage);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnLongClickListener(this.itemView, new View.OnLongClickListener() { // from class: X.0DDW
            @Override // android.view.View.OnLongClickListener
            public final boolean onLongClick(View view) {
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    return LIZ(this, view);
                }
                OperateMonitor.onLongClick(view, C0DDW.class.getName());
                return LIZ(this, view);
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r0v15, types: [X.0DDb] */
            /* JADX WARN: Type inference failed for: r1v7, types: [T, com.bytedance.android.shopping.feedbackpanel.FeedbackPanelDialog] */
            public static boolean LIZ(C0DDW c0ddw, View view) {
                String strLIZ;
                C339620DCz c339620DCz3;
                String strLIZJ;
                C339620DCz c339620DCz4;
                ProductCardViewModel productCardViewModel3;
                Fragment fragment;
                FragmentManager childFragmentManager;
                C339620DCz c339620DCz5;
                C0DD1 c0dd1LJIIJJI;
                String simpleName;
                ECUrlModel eCUrlModel7 = null;
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ2 = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",3,");
                        sb.append(c0ddw.toString());
                        sb.append(',');
                        if (view == null) {
                            simpleName = null;
                        } else {
                            simpleName = view.getClass().getSimpleName();
                        }
                        sb.append(simpleName);
                        sb.append(',');
                        sb.append(strLIZ2);
                        C0XNL.LIZJ.LIZ(sb.toString());
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.sh.f.ful.v.imagelist.vie.ImageViewHolder$initView$1", "com_bytedance_android_shopping_feed_fullproductinflow_view_imagelist_viewholder_ImageViewHolder$initView$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onLongClick", "java/lang/Exception", ProfileManager.VERSION);
                }
                final ImageViewHolder imageViewHolder = c0ddw.a;
                C0DD2 c0dd27 = imageViewHolder.i;
                if (c0dd27 != null && (c339620DCz5 = c0dd27.LIZIZ) != null && (c0dd1LJIIJJI = c339620DCz5.LJIIJJI()) != null) {
                    strLIZ = c0dd1LJIIJJI.LIZ();
                } else {
                    strLIZ = null;
                }
                boolean z = true;
                boolean z2 = false;
                if (strLIZ != null && strLIZ.length() != 0) {
                    C0DDY c0ddy = FeedbackBoardDataUtils.LIZ;
                    FeedbackBoardDataUtils.LJFF(ReqFeedbackPanelDataViewType.VIDEO_INNER_FLOW.getType());
                    final C0DDY c0ddyLIZ = FeedbackBoardDataUtils.LIZ();
                    if (c0ddyLIZ != null) {
                        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
                        final Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
                        final boolean zIsPlaying = C340300DFp.LIZIZ.isPlaying();
                        Context context = imageViewHolder.itemView.getContext();
                        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                        final C0DDF c0ddf = new C0DDF(context);
                        C0DD2 c0dd28 = imageViewHolder.i;
                        if (c0dd28 != null) {
                            c339620DCz3 = c0dd28.LIZIZ;
                            eCUrlModel7 = c0dd28.LIZ;
                        } else {
                            c339620DCz3 = null;
                        }
                        View itemView = imageViewHolder.itemView;
                        Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
                        c0ddf.LIZ(c339620DCz3, eCUrlModel7, itemView, new C0DDG() { // from class: X.0DDb
                            @Override // X.C0DDG
                            public final void onClick() {
                                InterfaceC339660DDd interfaceC339660DDd = objectRef2.element;
                                if (interfaceC339660DDd != null) {
                                    interfaceC339660DDd.panelDismiss();
                                }
                            }
                        });
                        C0DDZ c0ddzLIZ = c0ddyLIZ.LIZ();
                        if (c0ddzLIZ == null || (strLIZJ = c0ddzLIZ.LIZJ()) == null) {
                            strLIZJ = "";
                        }
                        C0DDX c0ddx = new C0DDX(strLIZJ, (int) (ScreenUtils.getScreenHeight(imageViewHolder.itemView.getContext()) * 0.51d), FeedbackBoardDataUtils.LIZIZ(c0ddyLIZ));
                        C0DUL c0dul = new C0DUL() { // from class: X.0DDe
                            @Override // X.C0DUL
                            public final void onResume() {
                                C340300DFp.LIZIZ.pauseVideoPlaying(imageViewHolder.itemView);
                            }

                            /* JADX WARN: Removed duplicated region for block: B:9:0x001d  */
                            @Override // X.C0DUL
                            /*
                                Code decompiled incorrectly, please refer to instructions dump.
                                To view partially-correct add '--show-bad-code' argument
                            */
                            public final void onPanelShow() {
                                /*
                                    r10 = this;
                                    com.bytedance.android.shopping.feed.fullproductinflow.event.InflowFullProductTracker r1 = com.bytedance.android.shopping.feed.fullproductinflow.event.InflowFullProductTracker.LIZ
                                    com.bytedance.android.shopping.feed.fullproductinflow.view.imagelist.viewholder.ImageViewHolder r0 = r2
                                    android.content.Context r2 = r0.a
                                    X.0DD2 r0 = r0.i
                                    r7 = 0
                                    if (r0 == 0) goto L35
                                    X.0DCz r3 = r0.LIZIZ
                                    com.bytedance.android.ec.model.ECUrlModel r0 = r0.LIZ
                                    if (r0 == 0) goto L36
                                    java.lang.String r5 = r0.getFirstUrl()
                                L15:
                                    X.0DDY r0 = r4
                                    X.0DDZ r0 = r0.LIZ()
                                    if (r0 == 0) goto L21
                                    java.util.Map r7 = r0.LIZ()
                                L21:
                                    java.lang.String r4 = "inflow_price_feedback_panel_show"
                                    java.lang.String r6 = "c398849.d0"
                                    r8 = 0
                                    r9 = 262(0x106, float:3.67E-43)
                                    com.bytedance.android.shopping.feed.fullproductinflow.event.InflowFullProductTracker.LJIIJJI(r1, r2, r3, r4, r5, r6, r7, r8, r9)
                                    X.0DFp r1 = X.C340300DFp.LIZIZ
                                    com.bytedance.android.shopping.feed.fullproductinflow.view.imagelist.viewholder.ImageViewHolder r0 = r2
                                    android.view.View r0 = r0.itemView
                                    r1.pauseVideoPlaying(r0)
                                    return
                                L35:
                                    r3 = r7
                                L36:
                                    r5 = r7
                                    goto L15
                                */
                                throw new UnsupportedOperationException("Method not decompiled: X.C339670DDe.onPanelShow():void");
                            }

                            @Override // X.C0DUL
                            public final void LIZJ(FrameLayout frameLayout) {
                                frameLayout.addView(c0ddf);
                            }

                            /* JADX WARN: Multi-variable type inference failed */
                            @Override // X.C0DUL
                            public final void LIZIZ(ConstraintLayout constraintLayout) {
                                if (constraintLayout != 0) {
                                    constraintLayout.setBackgroundResource(R.color.__res_0x7f060183);
                                    constraintLayout.setAlpha(0.0f);
                                }
                                objectRef.element = constraintLayout;
                            }

                            @Override // X.C0DUL
                            public final void LJ(float f) {
                                c0ddf.setAlpha(f);
                                ConstraintLayout constraintLayout = objectRef.element;
                                if (constraintLayout != null) {
                                    constraintLayout.setAlpha(f);
                                }
                            }

                            @Override // X.C0DUL
                            public final void LIZLLL(boolean z3) {
                                Fragment fragment2;
                                C339620DCz c339620DCz6;
                                ProductCardViewModel productCardViewModel4;
                                if (zIsPlaying) {
                                    if (C0DCR.LIZ()) {
                                        if (!z3) {
                                            ImageViewHolder imageViewHolder2 = imageViewHolder;
                                            IEShoppingHostService iEShoppingHostService = (IEShoppingHostService) imageViewHolder2.k.getValue();
                                            if (iEShoppingHostService != null) {
                                                C0DD2 c0dd29 = imageViewHolder2.i;
                                                if (c0dd29 != null && (c339620DCz6 = c0dd29.LIZIZ) != null && (productCardViewModel4 = c339620DCz6.LJIJI) != null) {
                                                    fragment2 = productCardViewModel4.LJIIJ;
                                                } else {
                                                    fragment2 = null;
                                                }
                                                if (iEShoppingHostService.getFullProductFlowFragmentIsResume(fragment2)) {
                                                    C340300DFp c340300DFp = C340300DFp.LIZIZ;
                                                    c340300DFp.recoverAudio();
                                                    c340300DFp.recoverVideo();
                                                }
                                            }
                                        }
                                    } else if (z3) {
                                        C340300DFp c340300DFp2 = C340300DFp.LIZIZ;
                                        c340300DFp2.recoverAudio();
                                        c340300DFp2.recoverVideo();
                                    }
                                }
                                objectRef.element = null;
                                objectRef2.element = null;
                            }

                            /* JADX WARN: Removed duplicated region for block: B:22:0x004d  */
                            /* JADX WARN: Removed duplicated region for block: B:24:0x0050 A[PHI: r9
                              0x0050: PHI (r9v2 java.lang.String) = (r9v0 java.lang.String), (r9v3 java.lang.String) binds: [B:23:0x004e, B:21:0x004b] A[DONT_GENERATE, DONT_INLINE]] */
                            /* JADX WARN: Removed duplicated region for block: B:47:0x00a9  */
                            /* JADX WARN: Removed duplicated region for block: B:53:? A[RETURN, SYNTHETIC] */
                            @Override // X.C0DUL
                            /*
                                Code decompiled incorrectly, please refer to instructions dump.
                                To view partially-correct add '--show-bad-code' argument
                            */
                            public final void LIZ(java.lang.String r14) {
                                /*
                                    r13 = this;
                                    java.lang.String r0 = "uniqueKey"
                                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r14, r0)
                                    X.0DDY r0 = com.bytedance.android.shopping.feed.model.feedbackboard.FeedbackBoardDataUtils.LIZ
                                    X.0DDY r0 = r1
                                    X.0DDg r3 = com.bytedance.android.shopping.feed.model.feedbackboard.FeedbackBoardDataUtils.LIZJ(r14, r0)
                                    r11 = 0
                                    if (r3 == 0) goto Lb3
                                    java.util.Map r1 = r3.LIZLLL()
                                L14:
                                    X.0DDY r0 = r1
                                    X.0DDZ r0 = r0.LIZ()
                                    if (r0 == 0) goto Lb0
                                    java.util.Map r0 = r0.LIZ()
                                L20:
                                    java.util.LinkedHashMap r10 = new java.util.LinkedHashMap
                                    r10.<init>()
                                    if (r1 == 0) goto L2a
                                    r10.putAll(r1)
                                L2a:
                                    if (r0 == 0) goto L2f
                                    r10.putAll(r0)
                                L2f:
                                    com.bytedance.android.shopping.feed.fullproductinflow.event.InflowFullProductTracker r4 = com.bytedance.android.shopping.feed.fullproductinflow.event.InflowFullProductTracker.LIZ
                                    com.bytedance.android.shopping.feed.fullproductinflow.view.imagelist.viewholder.ImageViewHolder r0 = r2
                                    android.content.Context r5 = r0.a
                                    X.0DD2 r0 = r0.i
                                    if (r0 == 0) goto Lad
                                    X.0DCz r6 = r0.LIZIZ
                                    com.bytedance.android.ec.model.ECUrlModel r0 = r0.LIZ
                                    if (r0 == 0) goto Lae
                                    java.lang.String r8 = r0.getFirstUrl()
                                L43:
                                    java.lang.String r2 = ""
                                    if (r3 == 0) goto L4d
                                    java.lang.String r9 = r3.LIZ()
                                    if (r9 != 0) goto L50
                                L4d:
                                    r9 = r2
                                    if (r3 == 0) goto L54
                                L50:
                                    java.lang.String r11 = r3.LIZIZ()
                                L54:
                                    java.lang.String r7 = "inflow_price_feedback_panel_click"
                                    r12 = 6
                                    com.bytedance.android.shopping.feed.fullproductinflow.event.InflowFullProductTracker.LJIIJJI(r4, r5, r6, r7, r8, r9, r10, r11, r12)
                                    X.0DDY r0 = r1
                                    java.lang.String r5 = com.bytedance.android.shopping.feed.model.feedbackboard.FeedbackBoardDataUtils.LIZLLL(r14, r0)
                                    r4 = 0
                                    if (r5 == 0) goto L79
                                    int r0 = r5.length()
                                    if (r0 == 0) goto L79
                                    com.bytedance.android.shopping.feed.fullproductinflow.view.imagelist.viewholder.ImageViewHolder r0 = r2
                                    android.view.View r0 = r0.itemView
                                    android.content.Context r1 = r0.getContext()
                                    java.lang.String r0 = "getContext(...)"
                                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
                                    X.C1742606lJ.LIZ(r1, r5, r4)
                                L79:
                                    if (r3 == 0) goto La1
                                    java.lang.String r0 = r3.LJFF()
                                    if (r0 == 0) goto La1
                                    int r0 = r0.length()
                                    if (r0 == 0) goto La1
                                    com.bytedance.android.shopping.feed.fullproductinflow.view.imagelist.viewholder.ImageViewHolder r0 = r2
                                    X.0DD2 r0 = r0.i
                                    if (r0 == 0) goto L9e
                                    X.0DCz r0 = r0.LIZIZ
                                    if (r0 == 0) goto L9e
                                    X.0DD0 r0 = r0.LIZJ()
                                    if (r0 == 0) goto L9e
                                    java.lang.String r0 = r0.LIZIZ()
                                    if (r0 == 0) goto L9e
                                    r2 = r0
                                L9e:
                                    com.bytedance.android.shopping.feed.model.feedbackboard.FeedbackBoardDataUtils.LJ(r3, r2)
                                La1:
                                    kotlin.jvm.internal.Ref$ObjectRef<X.0DDd> r0 = r3
                                    T r0 = r0.element
                                    X.0DDd r0 = (X.InterfaceC339660DDd) r0
                                    if (r0 == 0) goto Lac
                                    r0.panelDismiss()
                                Lac:
                                    return
                                Lad:
                                    r6 = r11
                                Lae:
                                    r8 = r11
                                    goto L43
                                Lb0:
                                    r0 = r11
                                    goto L20
                                Lb3:
                                    r1 = r11
                                    goto L14
                                */
                                throw new UnsupportedOperationException("Method not decompiled: X.C339670DDe.LIZ(java.lang.String):void");
                            }
                        };
                        ?? feedbackPanelDialog = new FeedbackPanelDialog();
                        feedbackPanelDialog.bind(c0ddx, c0dul);
                        C0DD2 c0dd29 = imageViewHolder.i;
                        if (c0dd29 != null && (c339620DCz4 = c0dd29.LIZIZ) != null && (productCardViewModel3 = c339620DCz4.LJIJI) != null && (fragment = productCardViewModel3.LJIIIZ) != null && (childFragmentManager = fragment.getChildFragmentManager()) != null) {
                            feedbackPanelDialog.panelShow(childFragmentManager);
                        }
                        objectRef2.element = feedbackPanelDialog;
                    }
                    if (strLIZ.length() <= 0 || c0ddyLIZ == null) {
                        z = false;
                    }
                    z2 = z;
                }
                Boolean boolValueOf = Boolean.valueOf(z2);
                if (boolValueOf != null) {
                    return boolValueOf.booleanValue();
                }
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
            }
        });
        Object context = this.itemView.getContext();
        if ((context instanceof LifecycleOwner) && (lifecycleOwner = (LifecycleOwner) context) != null && (c339620DCz = imageItemData.LIZIZ) != null && (productCardViewModel = c339620DCz.LJIJI) != null && (liveData = (LiveData) productCardViewModel.LJ.getValue()) != null) {
            liveData.observe(lifecycleOwner, new AObjectS147S0100000_7(this, 104));
        }
        View itemView = this.itemView;
        Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
        C321390Cc2.LIZIZ(itemView, null, null, new ALambdaS480S0200000_7(imageItemData, this, 96));
    }

    public static void p2(int i, View view) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams != null) {
            layoutParams.width = -1;
            layoutParams.height = i;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, layoutParams);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ImageViewHolder(Context context, View itemView) {
        super(itemView);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.a = context;
        this.b = (ECDraweeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.g0i);
        this.c = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.g0g);
        this.d = (ECDraweeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.g0c);
        this.e = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.g0e);
        this.f = (ECDraweeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.g0d);
        this.g = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.gz__res_0x7f0a311e);
        this.h = (ECDraweeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.g0a);
        this.j = LazyKt__LazyJVMKt.lazy(new ALambdaS838S0100000_7(itemView, 567));
        this.k = LazyKt__LazyJVMKt.lazy(AFLambdaS303S0000000_7.get$arr$(377));
    }
}
