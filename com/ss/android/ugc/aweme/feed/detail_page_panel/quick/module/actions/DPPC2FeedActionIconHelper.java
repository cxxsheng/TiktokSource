package com.ss.android.ugc.aweme.feed.detail_page_panel.quick.module.actions;

import X.C1074730dxs;
import X.C1074740dxt;
import X.C1341630kuM;
import X.C1345930l1I;
import X.C14KU;
import X.C14KW;
import X.C20288914Ke;
import X.C20289014Kf;
import X.C20289114Kg;
import X.C21620319cc;
import X.C2369521HiV;
import X.InterfaceC1074710dxq;
import android.content.res.ColorStateList;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.GlobalProxyLancet;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.dux.text.DuxTextView;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ad.log.AdDPPLogService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.comment.param.VideoCommentPageParam;
import com.ss.android.ugc.aweme.commercialize.log.IAdDPPLogService;
import com.ss.android.ugc.aweme.feed.detail_page_panel.config.DetailPagePanelC2FeedInteractPositionExp;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.quick.component.digg.DiggModule;
import com.ss.android.ugc.aweme.feed.quick.component.digg.icondigg.IconDiggOrientation;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.o.collect.core.BaseCollectPresenter;
import com.ss.android.ugc.aweme.o.collect.core.CollectAction;
import com.ss.android.ugc.aweme.o.collect.core.CollectUIModule;
import com.ss.android.ugc.aweme.o.collect.iconstyle.IconCollectOrientation;
import com.ss.android.ugc.aweme.o.comment.core.presenter.BaseCommentPresenter;
import com.ss.android.ugc.aweme.o.comment.core.uimodule.CommentUIModule;
import com.ss.android.ugc.aweme.o.comment.iconstyle.IconCommentOrientation;
import com.ss.android.ugc.aweme.pad_api.common.IPadCommonServiceDelegate;
import com.ss.android.ugc.aweme.pad_api.fold.IFoldCommonServiceDelegate;
import com.ss.android.ugc.aweme.utils.ViewExKt;
import com.ss.ugc.aweme.large_font_mode_api.enums.FeedFontMode;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;
import kotlin.jvm.internal.AFLambdaS398S0000000_40;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes36.dex */
public final class DPPC2FeedActionIconHelper {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(355));

    public static int LIZLLL() {
        return ((Number) LIZ.getValue()).intValue();
    }

    public static CommentUIModule LIZIZ(final boolean z) {
        IconCommentOrientation orientation;
        C14KW c14kwLIZ = C20289114Kg.LIZ(R.id.oa1, "detail_page_panel");
        if (DetailPagePanelC2FeedInteractPositionExp.LIZ() == 0) {
            orientation = IconCommentOrientation.HORIZONTAL;
        } else {
            orientation = IconCommentOrientation.VERTICAL;
        }
        Intrinsics.checkNotNullParameter(orientation, "orientation");
        c14kwLIZ.LIZJ = orientation;
        c14kwLIZ.LJFF = AFLambdaS398S0000000_40.get$arr$(50);
        c14kwLIZ.LJI = new Function4<QModel, ConstraintLayout, DuxImageView, DuxTextView, Unit>() { // from class: com.ss.android.ugc.aweme.feed.detail_page_panel.quick.module.actions.DPPC2FeedActionIconHelper$buildCommentModule$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(4);
            }

            /* JADX WARN: Removed duplicated region for block: B:16:0x0061  */
            /* JADX WARN: Removed duplicated region for block: B:21:0x006f  */
            /* JADX WARN: Removed duplicated region for block: B:28:0x0081  */
            /* JADX WARN: Removed duplicated region for block: B:44:0x00cd  */
            @Override // kotlin.jvm.functions.Function4
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public /* bridge */ /* synthetic */ kotlin.Unit invoke(com.ss.android.ugc.aweme.kiwi.model.QModel r6, androidx.constraintlayout.widget.ConstraintLayout r7, com.bytedance.dux.image.DuxImageView r8, com.bytedance.dux.text.DuxTextView r9) {
                /*
                    r5 = this;
                    com.ss.android.ugc.aweme.kiwi.model.QModel r6 = (com.ss.android.ugc.aweme.kiwi.model.QModel) r6
                    androidx.constraintlayout.widget.ConstraintLayout r7 = (androidx.constraintlayout.widget.ConstraintLayout) r7
                    com.bytedance.dux.image.DuxImageView r8 = (com.bytedance.dux.image.DuxImageView) r8
                    com.bytedance.dux.text.DuxTextView r9 = (com.bytedance.dux.text.DuxTextView) r9
                    java.lang.String r0 = "<unused var>"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
                    if (r8 == 0) goto L23
                    kotlin.Lazy r0 = com.ss.android.ugc.aweme.feed.detail_page_panel.config.DetailPagePanelC2FeedInteractPositionExp.LIZ
                    X.0dxq r0 = X.C2369521HiV.LIZ
                    int r0 = r0.LIZ()
                    android.content.res.ColorStateList r1 = android.content.res.ColorStateList.valueOf(r0)
                    java.lang.String r0 = "valueOf(...)"
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
                    r8.setImageTintList(r1)
                L23:
                    if (r9 == 0) goto L30
                    kotlin.Lazy r0 = com.ss.android.ugc.aweme.feed.detail_page_panel.config.DetailPagePanelC2FeedInteractPositionExp.LIZ
                    X.0dxq r0 = X.C2369521HiV.LIZ
                    int r0 = r0.getTextColor()
                    r9.setTextColor(r0)
                L30:
                    boolean r0 = r2
                    if (r0 != 0) goto L93
                    X.19cc r0 = X.C21620319cc.LIZIZ
                    com.ss.ugc.aweme.large_font_mode_api.enums.FeedFontMode r1 = r0.LIZIZ()
                    com.ss.ugc.aweme.large_font_mode_api.enums.FeedFontMode r0 = com.ss.ugc.aweme.large_font_mode_api.enums.FeedFontMode.SCALE_100
                    r2 = 1
                    if (r1 != r0) goto Lb5
                    if (r9 == 0) goto L5c
                    r0 = 5
                    float r1 = (float) r0
                    android.content.res.Resources r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem()
                    android.util.DisplayMetrics r0 = r0.getDisplayMetrics()
                    float r0 = android.util.TypedValue.applyDimension(r2, r1, r0)
                    int r0 = kotlin.math.MathKt__MathJVMKt.roundToInt(r0)
                    com.ss.android.ugc.aweme.utils.ViewExKt.LIZIZ(r0, r9)
                L56:
                    r1 = -100
                    r0 = 0
                    com.ss.android.ugc.aweme.utils.ViewExKt.LIZLLL(r9, r1, r1, r0, r1)
                L5c:
                    java.lang.String r1 = "null cannot be cast to non-null type android.view.ViewGroup.LayoutParams"
                    r4 = -2
                    if (r7 == 0) goto L6c
                    android.view.ViewGroup$LayoutParams r0 = r7.getLayoutParams()
                    if (r0 == 0) goto Ld3
                    r0.width = r4
                    com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(r7, r0)
                L6c:
                    r3 = 0
                    if (r7 == 0) goto L73
                    android.view.ViewParent r3 = r7.getParent()
                L73:
                    boolean r0 = r3 instanceof android.view.View
                    if (r0 == 0) goto L93
                    android.view.View r3 = (android.view.View) r3
                    if (r3 == 0) goto L93
                    android.view.ViewGroup$LayoutParams r2 = r3.getLayoutParams()
                    if (r2 == 0) goto Lcd
                    boolean r0 = r2 instanceof android.widget.FrameLayout.LayoutParams
                    if (r0 == 0) goto L90
                    r1 = r2
                    android.widget.FrameLayout$LayoutParams r1 = (android.widget.FrameLayout.LayoutParams) r1
                    if (r1 == 0) goto L90
                    r1.width = r4
                    r0 = 17
                    r1.gravity = r0
                L90:
                    com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(r3, r2)
                L93:
                    X.19cc r2 = X.C21620319cc.LIZIZ
                    com.ss.ugc.aweme.large_font_mode_api.enums.FeedFontMode r1 = r2.LIZIZ()
                    com.ss.ugc.aweme.large_font_mode_api.enums.FeedFontMode r0 = com.ss.ugc.aweme.large_font_mode_api.enums.FeedFontMode.SCALE_115
                    if (r1 == r0) goto La5
                    com.ss.ugc.aweme.large_font_mode_api.enums.FeedFontMode r1 = r2.LIZIZ()
                    com.ss.ugc.aweme.large_font_mode_api.enums.FeedFontMode r0 = com.ss.ugc.aweme.large_font_mode_api.enums.FeedFontMode.SCALE_130
                    if (r1 != r0) goto Lb2
                La5:
                    if (r8 == 0) goto Lb2
                    int r1 = com.ss.android.ugc.aweme.feed.detail_page_panel.quick.module.actions.DPPC2FeedActionIconHelper.LIZLLL()
                    int r0 = com.ss.android.ugc.aweme.feed.detail_page_panel.quick.module.actions.DPPC2FeedActionIconHelper.LIZLLL()
                    com.ss.android.ugc.aweme.utils.ViewExKt.updateLayout(r8, r1, r0)
                Lb2:
                    kotlin.Unit r0 = kotlin.Unit.INSTANCE
                    return r0
                Lb5:
                    if (r9 == 0) goto L5c
                    r0 = 2
                    float r1 = (float) r0
                    android.content.res.Resources r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem()
                    android.util.DisplayMetrics r0 = r0.getDisplayMetrics()
                    float r0 = android.util.TypedValue.applyDimension(r2, r1, r0)
                    int r0 = kotlin.math.MathKt__MathJVMKt.roundToInt(r0)
                    com.ss.android.ugc.aweme.utils.ViewExKt.LIZIZ(r0, r9)
                    goto L56
                Lcd:
                    java.lang.NullPointerException r0 = new java.lang.NullPointerException
                    r0.<init>(r1)
                    throw r0
                Ld3:
                    java.lang.NullPointerException r0 = new java.lang.NullPointerException
                    r0.<init>(r1)
                    throw r0
                */
                throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.detail_page_panel.quick.module.actions.DPPC2FeedActionIconHelper$buildCommentModule$2.invoke(java.lang.Object, java.lang.Object, java.lang.Object, java.lang.Object):java.lang.Object");
            }
        };
        c14kwLIZ.LIZ(new BaseCommentPresenter() { // from class: X.14CJ
            public final C14CI j = new InterfaceC20290214Kr() { // from class: X.14CI
                @Override // X.InterfaceC20290214Kr
                public final boolean LIZJ(QModel qModel, C14C6 commentParam) {
                    Intrinsics.checkNotNullParameter(commentParam, "commentParam");
                    return false;
                }

                @Override // X.InterfaceC20290214Kr
                public final void LIZLLL(QModel qModel, C14C6 commentParam) {
                    Intrinsics.checkNotNullParameter(commentParam, "commentParam");
                }

                @Override // X.InterfaceC20290214Kr
                public final void LIZ(QModel qModel, C14C6 commentParam, InterfaceC1056080dTn interfaceC1056080dTn) {
                    Intrinsics.checkNotNullParameter(commentParam, "commentParam");
                }

                @Override // X.InterfaceC20290214Kr
                public final void LIZIZ(QModel qModel, C14C6 commentParam, VideoCommentPageParam commentDialogParam) {
                    Intrinsics.checkNotNullParameter(commentParam, "commentParam");
                    Intrinsics.checkNotNullParameter(commentDialogParam, "commentDialogParam");
                    commentDialogParam.setEnterMethod("title_toast");
                    if (!IPadCommonServiceDelegate.INSTANCE.isPad()) {
                        IFoldCommonServiceDelegate iFoldCommonServiceDelegate = IFoldCommonServiceDelegate.INSTANCE;
                        if (!iFoldCommonServiceDelegate.isFoldDevice() || iFoldCommonServiceDelegate.getFoldStatus() != 3) {
                            return;
                        }
                    }
                    commentDialogParam.setForceOpenBottomComment(true);
                }
            };

            @Override // com.ss.android.ugc.aweme.o.comment.core.presenter.BaseCommentPresenter
            public final InterfaceC20290214Kr LJJIJ() {
                return this.j;
            }
        });
        return c14kwLIZ.LIZIZ();
    }

    public static CollectUIModule LIZ(final boolean z) {
        IconCollectOrientation orientation;
        C1345930l1I c1345930l1I = new C1345930l1I("detail_page_panel", R.id.oa0, "title_toast");
        if (DetailPagePanelC2FeedInteractPositionExp.LIZ() == 0) {
            orientation = IconCollectOrientation.HORIZONTAL;
        } else {
            orientation = IconCollectOrientation.VERTICAL;
        }
        Intrinsics.checkNotNullParameter(orientation, "orientation");
        c1345930l1I.LIZLLL = orientation;
        c1345930l1I.LJ = AFLambdaS398S0000000_40.get$arr$(49);
        c1345930l1I.LJI = new Function2<QModel, C1074740dxt, Unit>() { // from class: com.ss.android.ugc.aweme.feed.detail_page_panel.quick.module.actions.DPPC2FeedActionIconHelper$buildCollectModule$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(QModel qModel, C1074740dxt c1074740dxt) {
                FrameLayout frameLayout;
                View view;
                FrameLayout.LayoutParams layoutParams;
                C1074740dxt iconCollectUiWidgets = c1074740dxt;
                Intrinsics.checkNotNullParameter(qModel, "<unused var>");
                Intrinsics.checkNotNullParameter(iconCollectUiWidgets, "iconCollectUiWidgets");
                ImageView imageView = iconCollectUiWidgets.LIZJ;
                if (imageView != null) {
                    Lazy lazy = DetailPagePanelC2FeedInteractPositionExp.LIZ;
                    ColorStateList colorStateListValueOf = ColorStateList.valueOf(C2369521HiV.LIZ.LIZ());
                    Intrinsics.checkNotNullExpressionValue(colorStateListValueOf, "valueOf(...)");
                    imageView.setImageTintList(colorStateListValueOf);
                }
                C21620319cc c21620319cc = C21620319cc.LIZIZ;
                if ((c21620319cc.LIZIZ() == FeedFontMode.SCALE_115 || c21620319cc.LIZIZ() == FeedFontMode.SCALE_130) && (frameLayout = iconCollectUiWidgets.LIZIZ) != null) {
                    ViewExKt.updateLayout(frameLayout, DPPC2FeedActionIconHelper.LIZLLL(), DPPC2FeedActionIconHelper.LIZLLL());
                }
                DuxTextView duxTextView = iconCollectUiWidgets.LIZLLL;
                if (duxTextView != null) {
                    Lazy lazy2 = DetailPagePanelC2FeedInteractPositionExp.LIZ;
                    duxTextView.setTextColor(C2369521HiV.LIZ.getTextColor());
                }
                if (!z) {
                    if (c21620319cc.LIZIZ() == FeedFontMode.SCALE_100) {
                        DuxTextView duxTextView2 = iconCollectUiWidgets.LIZLLL;
                        if (duxTextView2 != null) {
                            ViewExKt.LIZIZ(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 5, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), duxTextView2);
                        }
                    } else {
                        DuxTextView duxTextView3 = iconCollectUiWidgets.LIZLLL;
                        if (duxTextView3 != null) {
                            ViewExKt.LIZIZ(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), duxTextView3);
                        }
                    }
                    DuxTextView duxTextView4 = iconCollectUiWidgets.LIZLLL;
                    if (duxTextView4 != null) {
                        ViewExKt.LIZLLL(duxTextView4, -100, -100, 0, -100);
                    }
                    ConstraintLayout constraintLayout = iconCollectUiWidgets.LIZ;
                    if (constraintLayout != null) {
                        ViewGroup.LayoutParams layoutParams2 = constraintLayout.getLayoutParams();
                        if (layoutParams2 != null) {
                            layoutParams2.width = -2;
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(constraintLayout, layoutParams2);
                        } else {
                            throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
                        }
                    }
                    ConstraintLayout constraintLayout2 = iconCollectUiWidgets.LIZ;
                    Object parent = null;
                    if (constraintLayout2 != null) {
                        parent = constraintLayout2.getParent();
                    }
                    if ((parent instanceof View) && (view = (View) parent) != null) {
                        ViewGroup.LayoutParams layoutParams3 = view.getLayoutParams();
                        if (layoutParams3 != null) {
                            if ((layoutParams3 instanceof FrameLayout.LayoutParams) && (layoutParams = (FrameLayout.LayoutParams) layoutParams3) != null) {
                                layoutParams.width = -2;
                                layoutParams.gravity = 17;
                            }
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, layoutParams3);
                        } else {
                            throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
                        }
                    }
                }
                return Unit.INSTANCE;
            }
        };
        c1345930l1I.LJIIIZ = true;
        c1345930l1I.LJIIJ = false;
        c1345930l1I.LIZ(new C1341630kuM());
        c1345930l1I.LIZ(new BaseCollectPresenter() { // from class: X.0kuN
            public final C1341620kuL j = new InterfaceC1341570kuG() { // from class: X.0kuL
                @Override // X.InterfaceC1341570kuG
                public final void LIZ(CollectAction action) {
                    Intrinsics.checkNotNullParameter(action, "action");
                }

                @Override // X.InterfaceC1341570kuG
                public final void LIZJ(CollectAction action) {
                    Intrinsics.checkNotNullParameter(action, "action");
                }

                @Override // X.InterfaceC1341570kuG
                public final void LIZLLL(CollectAction action) {
                    Intrinsics.checkNotNullParameter(action, "action");
                }

                @Override // X.InterfaceC1341570kuG
                public final void LJ(Map<String, String> mobExtra) {
                    Intrinsics.checkNotNullParameter(mobExtra, "mobExtra");
                }

                @Override // X.InterfaceC1341570kuG
                public final void LJFF(CollectAction action) {
                    Intrinsics.checkNotNullParameter(action, "action");
                }

                @Override // X.InterfaceC1341570kuG
                public final void LIZIZ(Aweme aweme, CollectAction collectAction) {
                    C1341590kuI.LIZ(aweme, collectAction);
                }

                @Override // X.InterfaceC1341570kuG
                public final void LJI(CollectAction action, Aweme aweme, InterfaceC1319840kLD params, EventMapBuilder builder) {
                    Intrinsics.checkNotNullParameter(action, "action");
                    Intrinsics.checkNotNullParameter(aweme, "aweme");
                    Intrinsics.checkNotNullParameter(params, "params");
                    Intrinsics.checkNotNullParameter(builder, "builder");
                    builder.appendParam("enter_method", "title_toast");
                }
            };

            @Override // com.ss.android.ugc.aweme.o.collect.core.BaseCollectPresenter
            public final InterfaceC1341570kuG LJJIJ() {
                return this.j;
            }
        });
        c1345930l1I.LIZ(new BaseCollectPresenter() { // from class: X.0kuJ
            public final C1341580kuH j = new InterfaceC1341570kuG() { // from class: X.0kuH
                @Override // X.InterfaceC1341570kuG
                public final void LIZ(CollectAction action) {
                    Intrinsics.checkNotNullParameter(action, "action");
                }

                @Override // X.InterfaceC1341570kuG
                public final void LIZJ(CollectAction action) {
                    Intrinsics.checkNotNullParameter(action, "action");
                }

                @Override // X.InterfaceC1341570kuG
                public final void LIZLLL(CollectAction action) {
                    Intrinsics.checkNotNullParameter(action, "action");
                }

                @Override // X.InterfaceC1341570kuG
                public final void LJ(Map<String, String> mobExtra) {
                    Intrinsics.checkNotNullParameter(mobExtra, "mobExtra");
                }

                @Override // X.InterfaceC1341570kuG
                public final void LJFF(CollectAction action) {
                    Intrinsics.checkNotNullParameter(action, "action");
                }

                @Override // X.InterfaceC1341570kuG
                public final void LIZIZ(Aweme aweme, CollectAction collectAction) {
                    C1341590kuI.LIZ(aweme, collectAction);
                }

                @Override // X.InterfaceC1341570kuG
                public final void LJI(CollectAction action, Aweme aweme, InterfaceC1319840kLD params, EventMapBuilder builder) {
                    IAdDPPLogService iAdDPPLogServiceLJ;
                    Intrinsics.checkNotNullParameter(action, "action");
                    Intrinsics.checkNotNullParameter(aweme, "aweme");
                    Intrinsics.checkNotNullParameter(params, "params");
                    Intrinsics.checkNotNullParameter(builder, "builder");
                    if (aweme.isAd()) {
                        boolean z2 = false;
                        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IAdDPPLogService.class, false);
                        if (serviceFromMap != null) {
                            iAdDPPLogServiceLJ = (IAdDPPLogService) serviceFromMap;
                        } else {
                            iAdDPPLogServiceLJ = AdDPPLogService.LJ();
                        }
                        if (iAdDPPLogServiceLJ != null) {
                            if (action == CollectAction.COLLECT) {
                                z2 = true;
                            }
                            iAdDPPLogServiceLJ.LIZIZ(aweme, params.getEnterFrom(), z2);
                        }
                    }
                }
            };

            @Override // com.ss.android.ugc.aweme.o.collect.core.BaseCollectPresenter
            public final InterfaceC1341570kuG LJJIJ() {
                return this.j;
            }
        });
        return c1345930l1I.LIZIZ();
    }

    public static DiggModule LIZJ(final boolean z) {
        IconDiggOrientation orientation;
        C14KU c14kuLIZ = new C20288914Ke("detail_page_panel", R.id.oa2).LIZ();
        c14kuLIZ.LJIIJJI = new Function4<QModel, ConstraintLayout, ImageView, DuxTextView, Unit>() { // from class: com.ss.android.ugc.aweme.feed.detail_page_panel.quick.module.actions.DPPC2FeedActionIconHelper$buildDiggModule$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(4);
            }

            @Override // kotlin.jvm.functions.Function4
            public /* bridge */ /* synthetic */ Unit invoke(QModel qModel, ConstraintLayout constraintLayout, ImageView imageView, DuxTextView duxTextView) {
                View view;
                FrameLayout.LayoutParams layoutParams;
                ConstraintLayout layout = constraintLayout;
                ImageView imageView2 = imageView;
                DuxTextView textView = duxTextView;
                Intrinsics.checkNotNullParameter(qModel, "<unused var>");
                Intrinsics.checkNotNullParameter(layout, "layout");
                Intrinsics.checkNotNullParameter(imageView2, "imageView");
                Intrinsics.checkNotNullParameter(textView, "textView");
                Lazy lazy = DetailPagePanelC2FeedInteractPositionExp.LIZ;
                InterfaceC1074710dxq interfaceC1074710dxq = C2369521HiV.LIZ;
                int iLIZ = interfaceC1074710dxq.LIZ();
                interfaceC1074710dxq.LIZIZ();
                imageView2.setImageTintList(C1074730dxs.LIZ(iLIZ, -119723));
                textView.setTextColor(interfaceC1074710dxq.getTextColor());
                C21620319cc c21620319cc = C21620319cc.LIZIZ;
                if (c21620319cc.LIZIZ() == FeedFontMode.SCALE_115 || c21620319cc.LIZIZ() == FeedFontMode.SCALE_130) {
                    ViewExKt.updateLayout(imageView2, DPPC2FeedActionIconHelper.LIZLLL(), DPPC2FeedActionIconHelper.LIZLLL());
                }
                if (!z) {
                    if (c21620319cc.LIZIZ() == FeedFontMode.SCALE_100) {
                        ViewExKt.LIZIZ(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 5, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), textView);
                    } else {
                        ViewExKt.LIZIZ(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), textView);
                    }
                    ViewExKt.LIZLLL(textView, -100, -100, 0, -100);
                    ViewGroup.LayoutParams layoutParams2 = layout.getLayoutParams();
                    if (layoutParams2 != null) {
                        layoutParams2.width = -2;
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(layout, layoutParams2);
                        Object parent = layout.getParent();
                        if ((parent instanceof View) && (view = (View) parent) != null) {
                            ViewGroup.LayoutParams layoutParams3 = view.getLayoutParams();
                            if (layoutParams3 != null) {
                                if ((layoutParams3 instanceof FrameLayout.LayoutParams) && (layoutParams = (FrameLayout.LayoutParams) layoutParams3) != null) {
                                    layoutParams.width = -2;
                                    layoutParams.gravity = 17;
                                }
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, layoutParams3);
                            } else {
                                throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
                            }
                        }
                    } else {
                        throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
                    }
                }
                return Unit.INSTANCE;
            }
        };
        if (DetailPagePanelC2FeedInteractPositionExp.LIZ() == 0) {
            orientation = IconDiggOrientation.HORIZONTAL;
        } else {
            orientation = IconDiggOrientation.VERTICAL;
        }
        Intrinsics.checkNotNullParameter(orientation, "orientation");
        c14kuLIZ.LJIIJ = orientation;
        c14kuLIZ.LIZJ = "title_toast";
        c14kuLIZ.LJII = AFLambdaS398S0000000_40.get$arr$(51);
        c14kuLIZ.LIZ(new C20289014Kf());
        return c14kuLIZ.LIZIZ();
    }
}
