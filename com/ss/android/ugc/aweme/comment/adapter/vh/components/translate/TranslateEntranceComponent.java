package com.ss.android.ugc.aweme.comment.adapter.vh.components.translate;

import X.AbstractC1040350d4Q;
import X.C0WV9;
import X.C1037980d0b;
import X.C1038390d1G;
import X.C1038500d1R;
import X.C1038510d1S;
import X.C1039470d30;
import X.C1040130d44;
import X.C1040170d48;
import X.C1041090d5c;
import X.C1041120d5f;
import X.C1041130d5g;
import X.C1042140d7J;
import X.C1042440d7n;
import X.C1044620dBJ;
import X.C1044690dBQ;
import X.C1044770dBY;
import X.C1065250dia;
import X.InterfaceC1036180cxh;
import X.InterfaceC1039280d2h;
import X.InterfaceC1040200d4B;
import X.InterfaceC1044810dBc;
import X.InterfaceC1044830dBe;
import X.InterfaceC1044930dBo;
import X.InterfaceC961310b0w;
import Y.ACListenerS61S0100000_24;
import Y.ARunnableS3S0202000_24;
import android.app.Activity;
import android.content.Context;
import android.graphics.Rect;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import androidx.lifecycle.ViewModelProviders;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.popover.DuxPopover;
import com.bytedance.keva.Keva;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.comment.adapter.vh.components.VHSharedDataComponent;
import com.ss.android.ugc.aweme.comment.commentlist.listcontainer.commentlist.CommentRVModule;
import com.ss.android.ugc.aweme.comment.commentlist.listcontainer.commentlist.data.CommentListVMData;
import com.ss.android.ugc.aweme.comment.constants.CommentColorMode;
import com.ss.android.ugc.aweme.comment.experiment.CommentTranslatePopShownCountSettings;
import com.ss.android.ugc.aweme.comment.experiment.CommentTranslatePopupFixSettings;
import com.ss.android.ugc.aweme.comment.experiment.CommentTranslateVhExp;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.comment.model.CommentItemViewState;
import com.ss.android.ugc.aweme.comment.model.CommentTranslateParam;
import com.ss.android.ugc.aweme.comment.model.TranslateConfig;
import com.ss.android.ugc.aweme.comment.model.TranslateStatus;
import com.ss.android.ugc.aweme.comment.ui.CommentBottomAreaLayout;
import com.ss.android.ugc.aweme.comment.ui.CommentViewDelegate;
import com.ss.android.ugc.aweme.comment.util.CommentColorUtil;
import com.ss.android.ugc.aweme.feed.api.GlobalApiKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.AFLambdaS382S0000000_24;
import kotlin.jvm.internal.AFLambdaS437S0000000_24;
import kotlin.jvm.internal.ALambdaS38S0001000_24;
import kotlin.jvm.internal.ALambdaS855S0100000_24;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import t.TimonTransmit;

/* loaded from: classes18.dex */
public final class TranslateEntranceComponent extends AbstractC1040350d4Q<C1040170d48> implements InterfaceC1040200d4B {
    public TextView LJI;
    public Comment LJII;
    public CommentBottomAreaLayout LJIIIIZZ;
    public boolean LJIIIZ;
    public DuxPopover LJIIJ;
    public Runnable LJIIJJI;
    public boolean LJIIL = true;
    public CommentViewDelegate LJIILIIL;
    public InterfaceC1044810dBc LJIILJJIL;
    public InterfaceC1044930dBo LJIILL;
    public InterfaceC1044830dBe LJIILLIIL;
    public C1040130d44 LJIIZILJ;
    public boolean LJIJ;

    @Override // X.InterfaceC1040200d4B
    public final void LIZIZ() {
        LJIJ(AFLambdaS382S0000000_24.get$arr$(25));
    }

    public final void LJJ() {
        ViewParent parent;
        TextView textView = this.LJI;
        if (textView == null || textView.getVisibility() != 0 || this.LJIIIZ) {
            return;
        }
        this.LJIIIZ = true;
        int iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 44, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        int iRoundToInt2 = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 34, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        TextView textView2 = this.LJI;
        CommentBottomAreaLayout commentBottomAreaLayout = this.LJIIIIZZ;
        ViewGroup viewGroup = null;
        if (commentBottomAreaLayout != null) {
            parent = commentBottomAreaLayout.getParent();
        } else {
            parent = null;
        }
        if (parent instanceof ViewGroup) {
            viewGroup = (ViewGroup) parent;
        }
        int i = C1065250dia.LIZ;
        if (textView2 != null && viewGroup != null) {
            TimonTransmit.android_view_View_post(viewGroup, new ARunnableS3S0202000_24(iRoundToInt2, iRoundToInt, textView2, viewGroup, 1));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final C1040130d44 LJJII() {
        InterfaceC1039280d2h interfaceC1039280d2h;
        Fragment fragment;
        C1040130d44 c1040130d44;
        C1040130d44 c1040130d442 = this.LJIIZILJ;
        if (c1040130d442 != null) {
            return c1040130d442;
        }
        VHSharedDataComponent vHSharedDataComponentLIZIZ = C1038390d1G.LIZIZ(this);
        C1040130d44 c1040130d443 = null;
        if (vHSharedDataComponentLIZIZ != null && (interfaceC1039280d2h = vHSharedDataComponentLIZIZ.LJII) != null && (fragment = interfaceC1039280d2h.getFragment()) != null) {
            try {
                C1040130d44 c1040130d444 = (C1040130d44) ViewModelProviders.of(fragment).get(C1040130d44.class);
                Result.m1866constructorimpl(c1040130d444);
                c1040130d44 = c1040130d444;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com4.ada.vh.com7.translate.CommentTranslateExposureHelper$Companion", "g", "java/lang/Throwable", ProfileManager.VERSION);
                Object objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
                c1040130d44 = objCreateFailure;
            }
            if (!Result.m1872isFailureimpl(c1040130d44)) {
                c1040130d443 = c1040130d44;
            }
            c1040130d443 = c1040130d443;
        }
        this.LJIIZILJ = c1040130d443;
        return c1040130d443;
    }

    public final void LJJIII() {
        int childAdapterPosition;
        int[] iArrLIZIZ;
        CommentRVModule commentRVModule;
        ImageView imageView;
        String strLJJJJZ;
        TranslateConfig translateConfig;
        String strLJJJJZ2;
        TranslateConfig translateConfig2;
        final Activity activityLIZ = C0WV9.LIZ(LJIIIZ());
        if (activityLIZ == null) {
            return;
        }
        Keva keva = C1044690dBQ.LJII;
        if (keva.getInt("COMMENT_TRANSLATE_POP_SHOWN_COUNT", 0) < ((Number) CommentTranslatePopShownCountSettings.LIZ.getValue()).intValue() && C1042440d7n.LIZ() != keva.getLong("COMMENT_TRANSLATE_POP_LAST_SHOWN_TIME", 0L)) {
            boolean z = C1044770dBY.LIZ;
            RecyclerView recyclerViewLJFF = C1044770dBY.LJFF(this.LJIILJJIL, this.LJIILIIL);
            if (recyclerViewLJFF != null) {
                childAdapterPosition = recyclerViewLJFF.getChildAdapterPosition(LJIIL());
            } else {
                childAdapterPosition = -1;
            }
            InterfaceC1044830dBe interfaceC1044830dBe = this.LJIILLIIL;
            CommentViewDelegate commentViewDelegate = this.LJIILIIL;
            if (interfaceC1044830dBe == null || (iArrLIZIZ = interfaceC1044830dBe.hH()) == null) {
                if (commentViewDelegate != null && (commentRVModule = commentViewDelegate.l) != null) {
                    iArrLIZIZ = commentRVModule.LIZIZ();
                } else {
                    iArrLIZIZ = null;
                }
            }
            if (childAdapterPosition != -1 && iArrLIZIZ != null) {
                int i = iArrLIZIZ[0];
                if (childAdapterPosition > iArrLIZIZ[1] || i > childAdapterPosition) {
                    return;
                }
            }
            TextView textView = this.LJI;
            if ((textView != null && textView.getVisibility() == 0) || !((Boolean) CommentTranslatePopupFixSettings.LIZ.getValue()).booleanValue()) {
                keva.storeInt("COMMENT_TRANSLATE_POP_SHOWN_COUNT", keva.getInt("COMMENT_TRANSLATE_POP_SHOWN_COUNT", 0) + 1);
                keva.storeLong("COMMENT_TRANSLATE_POP_LAST_SHOWN_TIME", C1042440d7n.LIZ());
                View viewInflate = LayoutInflater.from(activityLIZ).inflate(R.layout.__res_0x7f0d04c0, (ViewGroup) null);
                if (viewInflate != null) {
                    TextView textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.title);
                    if (textView2 != null) {
                        textView2.setTextColor(LJJIFFI(C1038390d1G.LIZ(this), R.color.ConstTextInverse));
                        CommentListVMData commentListVMDataLIZJ = C1044770dBY.LIZJ(this.LJIILL, this.LJIILIIL);
                        if (commentListVMDataLIZJ == null || (translateConfig2 = commentListVMDataLIZJ.LJIILJJIL) == null || (strLJJJJZ2 = translateConfig2.getSettingGuide()) == null) {
                            strLJJJJZ2 = C1044620dBJ.LJJJJZ(R.string.__res_0x7f110a9f);
                        }
                        textView2.setText(strLJJJJZ2);
                    }
                    if (viewInflate != null) {
                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.divider);
                        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                            CommentColorMode commentColorModeLIZ = C1038390d1G.LIZ(this);
                            if (commentColorModeLIZ == null) {
                                commentColorModeLIZ = CommentColorMode.MODE_LIGHT;
                            }
                            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setBackgroundColor(CommentColorUtil.LIZ(activityLIZ, R.color.__res_0x7f06008e, commentColorModeLIZ));
                        }
                        if (viewInflate != null) {
                            TextView textView3 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.j3h);
                            if (textView3 != null) {
                                textView3.setTextColor(LJJIFFI(C1038390d1G.LIZ(this), R.color.__res_0x7f060174));
                                CommentListVMData commentListVMDataLIZJ2 = C1044770dBY.LIZJ(this.LJIILL, this.LJIILIIL);
                                if (commentListVMDataLIZJ2 == null || (translateConfig = commentListVMDataLIZJ2.LJIILJJIL) == null || (strLJJJJZ = translateConfig.getGoSetting()) == null) {
                                    strLJJJJZ = C1044620dBJ.LJJJJZ(R.string.__res_0x7f110aa0);
                                }
                                textView3.setText(strLJJJJZ);
                            }
                            if (viewInflate != null && (imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.arrow)) != null) {
                                CommentColorMode commentColorModeLIZ2 = C1038390d1G.LIZ(this);
                                if (commentColorModeLIZ2 == null) {
                                    commentColorModeLIZ2 = CommentColorMode.MODE_LIGHT;
                                }
                                imageView.setImageDrawable(CommentColorUtil.tintDrawable(activityLIZ, R.drawable.__res_0x7f082ad9, R.color.__res_0x7f060174, commentColorModeLIZ2));
                            }
                        }
                    }
                }
                DuxPopover.Builder builder = new DuxPopover.Builder(activityLIZ);
                builder.setNeedArrow(true);
                builder.setOutSideTouchable(true);
                builder.setUseDefaultView(false);
                builder.setAutoDismissDelayMillis(5000L);
                Intrinsics.checkNotNull(viewInflate);
                builder.setView(viewInflate);
                builder.setOnClickListener(new DuxPopover.OnBubbleClickListener() { // from class: X.0d49
                    @Override // com.bytedance.dux.popover.DuxPopover.OnBubbleClickListener
                    public final void clickBubble() {
                        C1048920dIF.LJIIJ("click", C1570550qra.LIZ());
                        SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(activityLIZ, "aweme://setting/common");
                        smartRouteBuildRoute.withParam("enter_method", "click_bubble");
                        smartRouteBuildRoute.open();
                    }
                });
                builder.setBgColor(LJJIFFI(C1038390d1G.LIZ(this), R.color.__res_0x7f0601d2));
                InterfaceC1036180cxh interfaceC1036180cxh = new InterfaceC1036180cxh() { // from class: X.0d4A
                    @Override // X.InterfaceC1036180cxh
                    public final void bubbleShow() {
                        C1048920dIF.LJIIJ("show", C1570550qra.LIZ());
                    }
                };
                builder.getClass();
                builder.LJIJJLI = interfaceC1036180cxh;
                DuxPopover duxPopoverBuild = builder.build();
                this.LJIIJ = duxPopoverBuild;
                GlobalApiKt.ifNotNull(duxPopoverBuild, this.LJI, AFLambdaS437S0000000_24.get$arr$(0));
            }
        }
    }

    public final void LJJIIJ(int i) {
        CommentItemViewState commentItemViewState;
        C1040170d48 c1040170d48 = (C1040170d48) this.LIZLLL;
        if (c1040170d48 != null) {
            commentItemViewState = c1040170d48.LIZJ;
        } else {
            commentItemViewState = null;
        }
        if (C1042140d7J.LJIL(commentItemViewState, TranslateStatus.NONE) && ((Boolean) CommentTranslatePopupFixSettings.LIZ.getValue()).booleanValue()) {
            return;
        }
        LJIJ(new ALambdaS38S0001000_24(i, 3));
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00a9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.Map<java.lang.String, java.lang.String> LJJI(java.lang.String r5) {
        /*
            r4 = this;
            com.ss.android.ugc.aweme.app.event.EventMapBuilder r2 = com.ss.android.ugc.aweme.app.event.EventMapBuilder.newBuilder()
            java.lang.String r0 = "action_type"
            r2.appendParam(r0, r5)
            com.ss.android.ugc.aweme.comment.adapter.vh.components.VHSharedDataComponent r0 = X.C1038390d1G.LIZIZ(r4)
            r3 = 0
            if (r0 == 0) goto Lb2
            com.ss.android.ugc.aweme.comment.param.VideoCommentPageParam r0 = r0.LJJIIZI()
            if (r0 == 0) goto Lb2
            java.lang.String r1 = r0.getEnterFrom()
        L1a:
            java.lang.String r0 = "enter_from"
            r2.appendParam(r0, r1)
            com.ss.android.ugc.aweme.comment.adapter.vh.components.VHSharedDataComponent r0 = X.C1038390d1G.LIZIZ(r4)
            if (r0 == 0) goto Laf
            com.ss.android.ugc.aweme.comment.root.CommentRoot r0 = r0.LJJIII()
            if (r0 == 0) goto Laf
            java.lang.String r1 = r0.LIZ
        L2d:
            java.lang.String r0 = "group_id"
            r2.appendParam(r0, r1)
            java.lang.String r1 = X.C1570550qra.LIZ()
            java.lang.String r0 = "language"
            r2.appendParam(r0, r1)
            com.ss.android.ugc.aweme.comment.model.Comment r0 = r4.LJII
            if (r0 == 0) goto Lad
            java.lang.String r1 = r0.getCid()
        L43:
            java.lang.String r0 = "comment_id"
            r2.appendParam(r0, r1)
            com.ss.android.ugc.aweme.comment.adapter.vh.components.VHSharedDataComponent r0 = X.C1038390d1G.LIZIZ(r4)
            if (r0 == 0) goto Lab
            com.ss.android.ugc.aweme.comment.root.CommentRoot r0 = r0.LJJIII()
        L52:
            java.lang.String r1 = X.C1052020dNF.LIZ(r0)
            java.lang.String r0 = "author_id"
            r2.appendParam(r0, r1)
            com.ss.android.ugc.aweme.comment.adapter.vh.components.VHSharedDataComponent r0 = X.C1038390d1G.LIZIZ(r4)
            if (r0 == 0) goto La9
            com.ss.android.ugc.aweme.comment.root.CommentRoot r0 = r0.LJJIII()
            if (r0 == 0) goto La9
            boolean r0 = r0.LJ()
            r1 = 1
            if (r0 != r1) goto La9
        L6e:
            java.lang.String r0 = "is_author"
            r2.appendParam(r0, r1)
            S extends X.0b0w r0 = r4.LIZLLL
            X.0d48 r0 = (X.C1040170d48) r0
            if (r0 == 0) goto La7
            com.ss.android.ugc.aweme.comment.model.CommentItemViewState r1 = r0.LIZJ
        L7b:
            com.ss.android.ugc.aweme.comment.model.TranslateStatus r0 = com.ss.android.ugc.aweme.comment.model.TranslateStatus.NOT_TRANSLATE
            boolean r0 = X.C1042140d7J.LJIL(r1, r0)
            if (r0 != 0) goto La4
            S extends X.0b0w r0 = r4.LIZLLL
            X.0d48 r0 = (X.C1040170d48) r0
            if (r0 == 0) goto L8b
            com.ss.android.ugc.aweme.comment.model.CommentItemViewState r3 = r0.LIZJ
        L8b:
            com.ss.android.ugc.aweme.comment.model.TranslateStatus r0 = com.ss.android.ugc.aweme.comment.model.TranslateStatus.TRANSLATED_HIDE
            boolean r0 = X.C1042140d7J.LJIL(r3, r0)
            if (r0 != 0) goto La4
            java.lang.String r1 = "after"
        L95:
            java.lang.String r0 = "status"
            r2.appendParam(r0, r1)
            java.util.Map r1 = r2.builder()
            java.lang.String r0 = "builder(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            return r1
        La4:
            java.lang.String r1 = "before"
            goto L95
        La7:
            r1 = r3
            goto L7b
        La9:
            r1 = 0
            goto L6e
        Lab:
            r0 = r3
            goto L52
        Lad:
            r1 = r3
            goto L43
        Laf:
            r1 = r3
            goto L2d
        Lb2:
            r1 = r3
            goto L1a
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.comment.adapter.vh.components.translate.TranslateEntranceComponent.LJJI(java.lang.String):java.util.Map");
    }

    @Override // X.AbstractC1040350d4Q
    public final void LJIILL(InterfaceC961310b0w interfaceC961310b0w) {
        boolean z;
        String strLJJJJZ;
        TranslateConfig translateConfig;
        String strLJJJJZ2;
        TranslateConfig translateConfig2;
        CommentViewDelegate commentViewDelegate;
        InterfaceC1039280d2h interfaceC1039280d2h;
        Fragment fragment;
        InterfaceC1039280d2h interfaceC1039280d2h2;
        Fragment fragment2;
        Comment comment;
        CommentTranslateParam commentTranslateParamLIZIZ;
        C1040170d48 state = (C1040170d48) interfaceC961310b0w;
        Intrinsics.checkNotNullParameter(state, "state");
        C1040170d48 c1040170d48 = (C1040170d48) this.LIZLLL;
        if (c1040170d48 == null || c1040170d48.LIZ != state.LIZ) {
            TextView textView = this.LJI;
            if (textView != null) {
                textView.setVisibility(state.LIZ);
            }
            TextView textView2 = this.LJI;
            if (textView2 != null && textView2.getVisibility() == 0) {
                LJJ();
            }
        }
        TextView textView3 = this.LJI;
        if (textView3 != null && textView3.getVisibility() == 0) {
            z = true;
        } else {
            z = false;
        }
        TranslateStatus translateStatus = null;
        if (z) {
            List<Integer> list = VHSharedDataComponent.LJIILJJIL;
            if (C1039470d30.LJFF(LJIIJJI()) && (comment = this.LJII) != null) {
                CommentItemViewState commentItemViewState = state.LIZJ;
                if (commentItemViewState != null) {
                    commentTranslateParamLIZIZ = commentItemViewState.LIZIZ();
                } else {
                    commentTranslateParamLIZIZ = null;
                }
                comment.setCommentTranslateParam(commentTranslateParamLIZIZ);
            }
        }
        TextView textView4 = this.LJI;
        if (textView4 != null && textView4.getVisibility() == 0 && this.LJIIL) {
            if (C1044770dBY.LIZ) {
                VHSharedDataComponent vHSharedDataComponentLIZIZ = C1038390d1G.LIZIZ(this);
                if (vHSharedDataComponentLIZIZ != null && (interfaceC1039280d2h2 = vHSharedDataComponentLIZIZ.LJII) != null && (fragment2 = interfaceC1039280d2h2.getFragment()) != null) {
                    InterfaceC1044810dBc.J2.getClass();
                    this.LJIILJJIL = C1041120d5f.LIZ(fragment2);
                    InterfaceC1044930dBo.I2.getClass();
                    this.LJIILL = C1041090d5c.LIZ(fragment2);
                    InterfaceC1044830dBe.K2.getClass();
                    this.LJIILLIIL = C1041130d5g.LIZ(fragment2);
                }
            } else {
                VHSharedDataComponent vHSharedDataComponentLIZIZ2 = C1038390d1G.LIZIZ(this);
                if (vHSharedDataComponentLIZIZ2 != null && (interfaceC1039280d2h = vHSharedDataComponentLIZIZ2.LJII) != null && (fragment = interfaceC1039280d2h.getFragment()) != null) {
                    commentViewDelegate = C1037980d0b.LIZ(fragment).F;
                } else {
                    commentViewDelegate = null;
                }
                this.LJIILIIL = commentViewDelegate;
            }
            RecyclerView recyclerViewLJFF = C1044770dBY.LJFF(this.LJIILJJIL, this.LJIILIIL);
            if (recyclerViewLJFF != null) {
                recyclerViewLJFF.addOnScrollListener(new RecyclerView.OnScrollListener() { // from class: com.ss.android.ugc.aweme.comment.adapter.vh.components.translate.TranslateEntranceComponent$setScrollListener$1
                    @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
                    public final void onScrollStateChanged(RecyclerView recyclerView, int i) {
                        TextView textView5;
                        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
                        if (i == 0 && (textView5 = this.a.LJI) != null && textView5.getVisibility() == 0) {
                            if (((Boolean) CommentTranslatePopupFixSettings.LIZ.getValue()).booleanValue()) {
                                final TranslateEntranceComponent translateEntranceComponent = this.a;
                                Runnable runnable = new Runnable() { // from class: X.0d47
                                    public CallbackRunnable _d_p;

                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        translateEntranceComponent.LJJIII();
                                    }
                                };
                                ThreadUtils.LIZJ(50L, runnable);
                                translateEntranceComponent.LJIIJJI = runnable;
                                return;
                            }
                            this.a.LJJIII();
                        }
                    }

                    @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
                    public final void onScrolled(RecyclerView recyclerView, int i, int i2) {
                        TextView textView5;
                        C1040130d44 c1040130d44LJJII;
                        String cid;
                        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
                        TextView textView6 = this.a.LJI;
                        if (textView6 != null && textView6.getVisibility() == 0 && (textView5 = this.a.LJI) != null && textView5.getGlobalVisibleRect(new Rect()) && (c1040130d44LJJII = this.a.LJJII()) != null) {
                            Comment comment2 = this.a.LJII;
                            if (comment2 != null) {
                                cid = comment2.getCid();
                            } else {
                                cid = null;
                            }
                            ALambdaS855S0100000_24 aLambdaS855S0100000_24 = new ALambdaS855S0100000_24(this.a, 245);
                            if (cid != null && !c1040130d44LJJII.a.contains(cid)) {
                                c1040130d44LJJII.a.add(cid);
                                aLambdaS855S0100000_24.invoke();
                            }
                        }
                    }
                });
            }
            this.LJIIL = false;
        }
        TextView textView5 = this.LJI;
        if (textView5 != null && textView5.getVisibility() == 0) {
            boolean z2 = C1044770dBY.LIZ;
            RecyclerView recyclerViewLJFF2 = C1044770dBY.LJFF(this.LJIILJJIL, this.LJIILIIL);
            if (recyclerViewLJFF2 != null && recyclerViewLJFF2.getScrollState() == 0) {
                Runnable runnable = new Runnable() { // from class: com.ss.android.ugc.aweme.comment.adapter.vh.components.translate.TranslateEntranceComponent$render$1
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        C1040130d44 c1040130d44LJJII;
                        String cid;
                        TextView textView6 = this.a.LJI;
                        if (textView6 != null && textView6.getGlobalVisibleRect(new Rect()) && (c1040130d44LJJII = this.a.LJJII()) != null) {
                            Comment comment2 = this.a.LJII;
                            if (comment2 != null) {
                                cid = comment2.getCid();
                            } else {
                                cid = null;
                            }
                            ALambdaS855S0100000_24 aLambdaS855S0100000_24 = new ALambdaS855S0100000_24(this.a, 244);
                            if (cid != null && !c1040130d44LJJII.a.contains(cid)) {
                                c1040130d44LJJII.a.add(cid);
                                aLambdaS855S0100000_24.invoke();
                            }
                        }
                        this.a.LJJIII();
                    }
                };
                ThreadUtils.LIZJ(50L, runnable);
                this.LJIIJJI = runnable;
            }
        }
        TextView textView6 = this.LJI;
        if (textView6 != null && textView6.getVisibility() == 0) {
            C1040170d48 c1040170d482 = (C1040170d48) this.LIZLLL;
            if (c1040170d482 != null) {
                translateStatus = c1040170d482.LIZIZ;
            }
            TranslateStatus translateStatus2 = state.LIZIZ;
            if (translateStatus != translateStatus2) {
                if (translateStatus2 != TranslateStatus.NOT_TRANSLATE && translateStatus2 != TranslateStatus.TRANSLATED_HIDE) {
                    TextView textView7 = this.LJI;
                    if (textView7 != null) {
                        boolean z3 = C1044770dBY.LIZ;
                        CommentListVMData commentListVMDataLIZJ = C1044770dBY.LIZJ(this.LJIILL, this.LJIILIIL);
                        if (commentListVMDataLIZJ == null || (translateConfig2 = commentListVMDataLIZJ.LJIILJJIL) == null || (strLJJJJZ2 = translateConfig2.getCloseLabel()) == null) {
                            strLJJJJZ2 = C1044620dBJ.LJJJJZ(R.string.__res_0x7f110a9d);
                        }
                        textView7.setText(strLJJJJZ2);
                        return;
                    }
                    return;
                }
                TextView textView8 = this.LJI;
                if (textView8 == null) {
                    return;
                }
                boolean z4 = C1044770dBY.LIZ;
                CommentListVMData commentListVMDataLIZJ2 = C1044770dBY.LIZJ(this.LJIILL, this.LJIILIIL);
                if (commentListVMDataLIZJ2 == null || (translateConfig = commentListVMDataLIZJ2.LJIILJJIL) == null || (strLJJJJZ = translateConfig.getOpenLabel()) == null) {
                    strLJJJJZ = C1044620dBJ.LJJJJZ(R.string.__res_0x7f1116b7);
                }
                textView8.setText(strLJJJJZ);
            }
        }
    }

    public final int LJJIFFI(CommentColorMode commentColorMode, int i) {
        Context contextLJIIIZ = LJIIIZ();
        if (commentColorMode == null) {
            commentColorMode = CommentColorMode.MODE_LIGHT;
        }
        return CommentColorUtil.LIZ(contextLJIIIZ, i, commentColorMode);
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x001d  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0028  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x002c  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0034  */
    @Override // X.AbstractC1040350d4Q
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final X.InterfaceC961310b0w LJIJJ(java.lang.Object r6, java.lang.Object r7) {
        /*
            r5 = this;
            boolean r0 = r6 instanceof com.ss.android.ugc.aweme.comment.model.CommentItemViewState
            r4 = 0
            if (r0 == 0) goto L52
            com.ss.android.ugc.aweme.comment.model.CommentItemViewState r6 = (com.ss.android.ugc.aweme.comment.model.CommentItemViewState) r6
            if (r6 == 0) goto L53
            com.ss.android.ugc.aweme.comment.model.Comment r0 = r6.getComment()
        Ld:
            r5.LJII = r0
            r3 = 0
            if (r0 == 0) goto L42
            boolean r1 = r0.getCanTranslate()
            r0 = 1
            if (r1 != r0) goto L42
        L19:
            boolean r0 = r5.LJIJ
            if (r0 == 0) goto L34
            com.ss.android.ugc.aweme.comment.model.TranslateStatus r0 = com.ss.android.ugc.aweme.comment.model.TranslateStatus.NONE
            X.C1042140d7J.LJJI(r6, r0)
        L22:
            X.0d48 r2 = new X.0d48
            boolean r0 = r5.LJIJ
            if (r0 == 0) goto L2a
            r3 = 8
        L2a:
            if (r6 == 0) goto L30
            com.ss.android.ugc.aweme.comment.model.TranslateStatus r4 = X.C1042140d7J.LJIILLIIL(r6)
        L30:
            r2.<init>(r3, r4, r6)
            return r2
        L34:
            com.ss.android.ugc.aweme.comment.model.TranslateStatus r0 = com.ss.android.ugc.aweme.comment.model.TranslateStatus.NONE
            boolean r0 = X.C1042140d7J.LJIL(r6, r0)
            if (r0 == 0) goto L22
            com.ss.android.ugc.aweme.comment.model.TranslateStatus r0 = com.ss.android.ugc.aweme.comment.model.TranslateStatus.NOT_TRANSLATE
            X.C1042140d7J.LJJI(r6, r0)
            goto L22
        L42:
            r0 = 0
            r1 = 8
            if (r0 != 0) goto L19
            com.ss.android.ugc.aweme.comment.model.TranslateStatus r0 = com.ss.android.ugc.aweme.comment.model.TranslateStatus.NONE
            X.C1042140d7J.LJJI(r6, r0)
            X.0d48 r2 = new X.0d48
            r2.<init>(r1, r0, r6)
            return r2
        L52:
            r6 = r4
        L53:
            r0 = r4
            goto Ld
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.comment.adapter.vh.components.translate.TranslateEntranceComponent.LJIJJ(java.lang.Object, java.lang.Object):X.0b0w");
    }

    @Override // X.AbstractC1040350d4Q
    public final void LJIILJJIL(View itemView, RecyclerView.ViewHolder holder) {
        TextView textView;
        VHSharedDataComponent vHSharedDataComponentLIZIZ;
        InterfaceC1039280d2h interfaceC1039280d2h;
        final Fragment fragment;
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.LJIILJJIL(itemView, holder);
        this.LJIIIIZZ = (CommentBottomAreaLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.d_t_res_0x7f0a1fe7);
        this.LJI = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._05w_res_0x7f0ab07c);
        ALambdaS855S0100000_24 aLambdaS855S0100000_24 = new ALambdaS855S0100000_24(this, 243);
        CommentBottomAreaLayout commentBottomAreaLayout = this.LJIIIIZZ;
        if (commentBottomAreaLayout != null) {
            commentBottomAreaLayout.LIZ("translate", this.LJI, null, aLambdaS855S0100000_24, null);
        }
        LJJ();
        TextView textView2 = this.LJI;
        if (textView2 != null) {
            textView2.setTextColor(LJJIFFI(C1038390d1G.LIZ(this), R.color.__res_0x7f060198));
        }
        if (C1038510d1S.LIZJ()) {
            TextView textView3 = this.LJI;
            if (textView3 != null) {
                textView3.setTextSize(1, C1038510d1S.LIZIZ(13.0f, 1.15f));
            }
        } else if (C1038500d1R.LIZ() && (textView = this.LJI) != null) {
            textView.setTextSize(1, C1038500d1R.LIZIZ(13.0f));
        }
        TextView textView4 = this.LJI;
        if (textView4 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView4, new ACListenerS61S0100000_24(this, 35));
        }
        if (((Number) CommentTranslateVhExp.LIZ.getValue()).intValue() != 1 && (vHSharedDataComponentLIZIZ = C1038390d1G.LIZIZ(this)) != null && (interfaceC1039280d2h = vHSharedDataComponentLIZIZ.LJII) != null && (fragment = interfaceC1039280d2h.getFragment()) != null) {
            fragment.getLifecycle().addObserver(new ByteXGenericLifecycleObserver() { // from class: X.0d46
                @Override // androidx.lifecycle.LifecycleEventObserver
                public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                    if (event == Lifecycle.Event.ON_DESTROY) {
                        onDestroy();
                    }
                }

                @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
                public final void onDestroy() {
                    fragment.getLifecycle().removeObserver(this);
                    DuxPopover duxPopover = this.LJIIJ;
                    if (duxPopover != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_dismiss(duxPopover);
                    }
                    Runnable runnable = this.LJIIJJI;
                    if (runnable != null) {
                        ThreadUtils.LIZ(runnable);
                    }
                    C1040130d44 c1040130d44LJJII = this.LJJII();
                    if (c1040130d44LJJII != null) {
                        c1040130d44LJJII.a.clear();
                    }
                }
            });
        }
    }
}
