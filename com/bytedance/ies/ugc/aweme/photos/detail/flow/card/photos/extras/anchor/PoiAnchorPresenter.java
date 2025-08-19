package com.bytedance.ies.ugc.aweme.photos.detail.flow.card.photos.extras.anchor;

import X.AbstractC1071590dso;
import X.AbstractC21596919Xg;
import X.C1013860cNh;
import X.C19WK;
import X.C21596819Xf;
import X.InterfaceC1071440dsZ;
import X.ViewOnLayoutChangeListenerC1071230dsE;
import android.content.Context;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.GlobalProxyLancet;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.ies.ugc.aweme.photos.ab.PhotosFlowPageOpenOpt3AB;
import com.bytedance.ies.ugc.aweme.photos.detail.flow.card.photos.extras.anchor.PoiAnchorPresenter;
import com.bytedance.ies.ugc.aweme.photos.model.SlidesDetailParams;
import com.bytedance.ies.ugc.aweme.photos.widget.utils.LargeFontStyleHelper;
import com.bytedance.ies.ugc.aweme.slides.ab.PhotosFlowAnchorStyleConfigAB;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.comment.services.CommentDependService;
import com.ss.android.ugc.aweme.comment.settings.PoiCommentAsNoteExperiment;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.poi.model.PoiAwemeTagRateStruct;
import com.ss.android.ugc.aweme.poi.model.PoiBizStruct;
import com.ss.android.ugc.aweme.services.CommentDependServiceImpl;
import com.ss.android.ugc.aweme.utils.ViewExKt;
import com.ss.android.ugc.aweme.utils.ViewExtentionKt;
import com.ss.ugc.aweme.SpecialImageStruct;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS855S0100000_24;
import kotlin.jvm.internal.ALambdaS888S0100000_4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import org.json.JSONObject;

/* loaded from: classes18.dex */
public final class PoiAnchorPresenter extends AbstractC1071590dso {
    public final Function1<View, Unit> i;
    public InterfaceC1071440dsZ j;
    public int k;
    public TextView l;

    /* renamed from: m, reason: collision with root package name */
    public final int f7744m;
    public boolean n;

    @Override // X.AbstractC1077990e38
    public final void LJJIIJZLJL() {
        PhotosFlowPageOpenOpt3AB.Config config = PhotosFlowPageOpenOpt3AB.LIZ;
        if (PhotosFlowPageOpenOpt3AB.LIZ.getDelayPoiAnchor()) {
            C1013860cNh.LIZ(LJJIFFI(), new ALambdaS855S0100000_24(this, 50));
        } else {
            LJJJJI();
        }
    }

    public final void LJJJJI() {
        boolean z;
        ConstraintLayout rootView;
        String string;
        SpecialImageStruct specialImageStruct;
        PoiBizStruct poiBizStruct;
        PoiAwemeTagRateStruct poiAwemeTagRateStruct;
        String str;
        Aweme awemeLJJJI = LJJJI();
        SlidesDetailParams slidesDetailParamsLJJIJL = LJJIJL();
        AbstractC21596919Xg abstractC21596919XgLIZ = C21596819Xf.LIZ(getContext(), awemeLJJJI, slidesDetailParamsLJJIJL.getEventType(), slidesDetailParamsLJJIJL.getPageType());
        InterfaceC1071440dsZ interfaceC1071440dsZ = null;
        TextView textView = null;
        boolean z2 = true;
        if (PoiCommentAsNoteExperiment.ClickType.LIZ() && (specialImageStruct = awemeLJJJI.specialImageInfo) != null && specialImageStruct.imageType == 4 && (poiBizStruct = awemeLJJJI.getPoiBizStruct()) != null && (poiAwemeTagRateStruct = poiBizStruct.getPoiAwemeTagRateStruct()) != null && (str = poiAwemeTagRateStruct.rateId) != null && str.length() != 0) {
            z = true;
        } else {
            z = false;
        }
        if (Intrinsics.areEqual(abstractC21596919XgLIZ, C19WK.c) && !z) {
            if (!this.n) {
                this.n = true;
                CommentDependService.Companion.getClass();
                CommentDependService commentDependServiceCreateCommentDependServicebyMonsterPlugin = CommentDependServiceImpl.createCommentDependServicebyMonsterPlugin(false);
                View viewLJJIFFI = LJJIFFI();
                Intrinsics.checkNotNull(viewLJJIFFI, "null cannot be cast to non-null type android.view.ViewGroup");
                InterfaceC1071440dsZ interfaceC1071440dsZCreateCommentVideoTagView = commentDependServiceCreateCommentDependServicebyMonsterPlugin.createCommentVideoTagView((ViewGroup) viewLJJIFFI);
                if (interfaceC1071440dsZCreateCommentVideoTagView != null) {
                    interfaceC1071440dsZCreateCommentVideoTagView.LIZLLL();
                    interfaceC1071440dsZCreateCommentVideoTagView.LIZ((JSONObject) PhotosFlowAnchorStyleConfigAB.LIZ.getValue());
                    Bundle extraBundle = LJJIJL().getExtraBundle();
                    if (extraBundle != null) {
                        string = extraBundle.getString("nearby_track_params");
                    } else {
                        string = null;
                    }
                    interfaceC1071440dsZCreateCommentVideoTagView.LIZIZ(string);
                    final ConstraintLayout rootView2 = interfaceC1071440dsZCreateCommentVideoTagView.getRootView();
                    if (rootView2 != null) {
                        ViewGroup.LayoutParams layoutParams = rootView2.getLayoutParams();
                        if (layoutParams != null) {
                            ConstraintLayout.LayoutParams layoutParams2 = (ConstraintLayout.LayoutParams) layoutParams;
                            ((ViewGroup.MarginLayoutParams) layoutParams2).height = -2;
                            Context context = rootView2.getContext();
                            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                            int iLIZLLL = LargeFontStyleHelper.Attr.LIZLLL(context);
                            Context context2 = rootView2.getContext();
                            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                            int iLIZJ = LargeFontStyleHelper.Attr.LIZJ(context2) + MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 6, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                            Context context3 = rootView2.getContext();
                            Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
                            layoutParams2.setMargins(iLIZLLL, LargeFontStyleHelper.Attr.LJJIIZ(context3), iLIZJ, 0);
                            layoutParams2.topToBottom = this.f7744m;
                            layoutParams2.bottomToBottom = 0;
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(rootView2, layoutParams2);
                            this.k = rootView2.getId();
                            rootView2.addOnLayoutChangeListener(new ViewOnLayoutChangeListenerC1071230dsE(new ALambdaS888S0100000_4((View) rootView2, 98)));
                            TextView textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LJJIFFI(), this.f7744m);
                            if (textView2 != null) {
                                ViewGroup.LayoutParams layoutParams3 = textView2.getLayoutParams();
                                if (layoutParams3 != null) {
                                    ConstraintLayout.LayoutParams layoutParams4 = (ConstraintLayout.LayoutParams) layoutParams3;
                                    layoutParams4.verticalChainStyle = 2;
                                    layoutParams4.topToTop = 0;
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(textView2, layoutParams4);
                                    textView = textView2;
                                } else {
                                    throw new NullPointerException("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
                                }
                            }
                            this.l = textView;
                            LJJIFFI().addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: X.0dsH
                                @Override // android.view.View.OnLayoutChangeListener
                                public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
                                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView2, R.id.t3t);
                                    if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                                        C1071240dsF.LIZIZ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
                                    }
                                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView2, R.id.t_4_res_0x7f0a84e7);
                                    if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
                                        C1071240dsF.LIZIZ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2);
                                    }
                                }
                            });
                            final ViewGroup viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView2, R.id._4cd_res_0x7f0ac509);
                            if (viewGroup != null) {
                                viewGroup.setOnHierarchyChangeListener(new ViewGroup.OnHierarchyChangeListener() { // from class: X.0dsa
                                    @Override // android.view.ViewGroup.OnHierarchyChangeListener
                                    public final void onChildViewRemoved(View view, View view2) {
                                    }

                                    @Override // android.view.ViewGroup.OnHierarchyChangeListener
                                    public final void onChildViewAdded(View view, View view2) {
                                        if (view2 != null) {
                                            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.t5__res_0x7f0a8427);
                                            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                                                ViewGroup viewGroup2 = viewGroup;
                                                PoiAnchorPresenter poiAnchorPresenter = this;
                                                viewGroup2.setOnHierarchyChangeListener(null);
                                                poiAnchorPresenter.i.invoke(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
                                            }
                                            ViewExKt.updateLayout(view2, -1, -1);
                                        }
                                    }
                                });
                            }
                        } else {
                            throw new NullPointerException("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
                        }
                    }
                    interfaceC1071440dsZ = interfaceC1071440dsZCreateCommentVideoTagView;
                }
                this.j = interfaceC1071440dsZ;
            }
            InterfaceC1071440dsZ interfaceC1071440dsZ2 = this.j;
            if (interfaceC1071440dsZ2 == null) {
                return;
            }
            interfaceC1071440dsZ2.LIZJ(slidesDetailParamsLJJIJL.getPageType(), awemeLJJJI, slidesDetailParamsLJJIJL.getEventType(), "click_label", false);
            View viewLJJIFFI2 = LJJIFFI();
            if (awemeLJJJI.getAuthor() == null) {
                z2 = false;
            }
            ViewExtentionKt.LIZIZ(viewLJJIFFI2, z2);
            ConstraintLayout rootView3 = interfaceC1071440dsZ2.getRootView();
            if (rootView3 == null) {
                return;
            }
            LJJJJ(rootView3);
            return;
        }
        InterfaceC1071440dsZ interfaceC1071440dsZ3 = this.j;
        if (interfaceC1071440dsZ3 != null && (rootView = interfaceC1071440dsZ3.getRootView()) != null) {
            ViewExtensionsKt.makeGone(rootView);
            LJJJJ(rootView);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public PoiAnchorPresenter(Function1<? super View, Unit> onPoiContainerAdd) {
        Intrinsics.checkNotNullParameter(onPoiContainerAdd, "onPoiContainerAdd");
        this.i = onPoiContainerAdd;
        this.k = -1;
        this.f7744m = R.id.w0m;
    }

    public final void LJJJJ(View view) {
        TextView textView = this.l;
        if (textView != null) {
            ViewGroup.LayoutParams layoutParams = textView.getLayoutParams();
            if (layoutParams != null) {
                ConstraintLayout.LayoutParams layoutParams2 = (ConstraintLayout.LayoutParams) layoutParams;
                if (ViewExtensionsKt.isVisibile(view)) {
                    layoutParams2.bottomToTop = this.k;
                    layoutParams2.bottomToBottom = -1;
                } else {
                    layoutParams2.bottomToTop = -1;
                    layoutParams2.bottomToBottom = 0;
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(textView, layoutParams2);
                return;
            }
            throw new NullPointerException("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
        }
    }
}
