package com.ss.android.ugc.aweme.comment.ui.longpress;

import X.AbstractC1066610dkm;
import X.AbstractC1069140dor;
import X.C08KP;
import X.C1057310dVm;
import X.C1069070dok;
import X.C508490Jq8;
import X.C564520LyJ;
import X.InterfaceC1064730dhk;
import X.InterfaceC1064770dho;
import Y.ACListenerS18S0200000_4;
import Y.ACListenerS25S0300000_24;
import android.content.Context;
import android.graphics.drawable.Animatable;
import android.net.Uri;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.bytedance.dux.badge.DuxBadgeView;
import com.bytedance.dux.duxswitch.DuxSwitch;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.lighten.core.ImageInfo;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.listener.DummyImageDisplayListener;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.long_press_panel.utils.LongPressPanelUtils;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.sharer.panelv2.base.DefaultChannelKey;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.jvm.internal.ALambdaS908S0100000_24;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes18.dex */
public final class CommentLongPressItemPresenter extends AbstractC1066610dkm {
    public CommentLongPressItemPresenter() {
        DefaultChannelKey defaultChannelKey = DefaultChannelKey.f67default;
    }

    @Override // X.AbstractC1066610dkm
    public final void b0() {
        AbstractC1069140dor abstractC1069140dorZ = Z();
        Intrinsics.checkNotNull(abstractC1069140dorZ, "null cannot be cast to non-null type com.ss.android.ugc.aweme.comment.ui.longpress.CommentLongPressItemModel");
        ((CommentLongPressItemModel) abstractC1069140dorZ).onShow(Z().LJIIJJI());
    }

    @Override // X.AbstractC1066610dkm, com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onBind(QModel qModel) throws Throwable {
        int iRoundToInt;
        InterfaceC1064770dho interfaceC1064770dho;
        float f;
        InterfaceC1064770dho interfaceC1064770dho2;
        if (!(qModel instanceof C1069070dok)) {
            return;
        }
        C1069070dok c1069070dok = (C1069070dok) qModel;
        QModel qModel2 = (QModel) ((LinkedHashMap) c1069070dok.j).get(this);
        if (!(qModel2 instanceof CommentLongPressItemModel)) {
            return;
        }
        this.b = c1069070dok;
        CommentLongPressItemModel commentLongPressItemModel = (CommentLongPressItemModel) qModel2;
        commentLongPressItemModel.b = commentLongPressItemModel.j.LIZLLL;
        c0((AbstractC1069140dor) qModel2);
        View view = getView();
        Intrinsics.checkNotNull(view, "null cannot be cast to non-null type android.view.ViewGroup");
        ViewGroup viewGroup = (ViewGroup) view;
        Context context = getView().getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        C08KP c08kp = new C08KP(context, null, 0);
        c08kp.setModel(commentLongPressItemModel);
        if (c08kp.getModel().LJIJJ()) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(c08kp.getContext()), R.layout.__res_0x7f0d0490, c08kp, true);
            SmartImageView smartImageView = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c08kp, R.id.icon);
            TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c08kp, R.id.title);
            DuxBadgeView duxBadgeView = (DuxBadgeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c08kp, R.id.alg);
            List<View> list = c08kp.b;
            Intrinsics.checkNotNull(smartImageView);
            ((ArrayList) list).add(smartImageView);
            List<View> list2 = c08kp.b;
            Intrinsics.checkNotNull(textView);
            ((ArrayList) list2).add(textView);
            List<View> list3 = c08kp.b;
            Intrinsics.checkNotNull(duxBadgeView);
            ((ArrayList) list3).add(duxBadgeView);
            if (c08kp.getModel().LJIILLIIL() != null) {
                LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load((Object) c08kp.getModel().LJIILLIIL());
                lightenImageRequestBuilderLoad.into(smartImageView);
                lightenImageRequestBuilderLoad.display();
            } else {
                smartImageView.setImageDrawable(c08kp.getModel().LJIIZILJ());
            }
            ViewGroup.LayoutParams layoutParams = smartImageView.getLayoutParams();
            layoutParams.width = c08kp.getModel().LJIJ()[0];
            layoutParams.height = c08kp.getModel().LJIJ()[1];
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(smartImageView, layoutParams);
            InterfaceC1064730dhk model = c08kp.getModel();
            if ((model instanceof InterfaceC1064770dho) && (interfaceC1064770dho2 = (InterfaceC1064770dho) model) != null) {
                LightenImageRequestBuilder lightenImageRequestBuilderLoad2 = Lighten.load(interfaceC1064770dho2.LIZIZ());
                lightenImageRequestBuilderLoad2.intoImageView(smartImageView);
                lightenImageRequestBuilderLoad2.display();
            }
            textView.setText(c08kp.getModel().getTitle());
            c08kp.getModel().getClass();
            duxBadgeView.hide();
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c08kp, new ACListenerS18S0200000_4(c08kp, duxBadgeView, 107));
        } else if (c08kp.getModel().LJIJJLI()) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(c08kp.getContext()), R.layout.__res_0x7f0d0495, c08kp, true);
            SmartImageView smartImageView2 = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c08kp, R.id.icon);
            DuxTextView duxTextView = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c08kp, R.id.title);
            DuxBadgeView duxBadgeView2 = (DuxBadgeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c08kp, R.id.alg);
            ImageView imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c08kp, R.id.arrow);
            DuxSwitch duxSwitch = (DuxSwitch) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c08kp, R.id.zmk);
            FrameLayout frameLayout = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c08kp, R.id.fj9);
            List<View> list4 = c08kp.b;
            Intrinsics.checkNotNull(smartImageView2);
            ((ArrayList) list4).add(smartImageView2);
            List<View> list5 = c08kp.b;
            Intrinsics.checkNotNull(duxTextView);
            ((ArrayList) list5).add(duxTextView);
            List<View> list6 = c08kp.b;
            Intrinsics.checkNotNull(duxBadgeView2);
            ((ArrayList) list6).add(duxBadgeView2);
            List<View> list7 = c08kp.b;
            Intrinsics.checkNotNull(imageView);
            ((ArrayList) list7).add(imageView);
            List<View> list8 = c08kp.b;
            Intrinsics.checkNotNull(duxSwitch);
            ((ArrayList) list8).add(duxSwitch);
            List<View> list9 = c08kp.b;
            Intrinsics.checkNotNull(frameLayout);
            ((ArrayList) list9).add(frameLayout);
            if (c08kp.getModel().LJIILLIIL() != null) {
                LightenImageRequestBuilder lightenImageRequestBuilderLoad3 = Lighten.load((Object) c08kp.getModel().LJIILLIIL());
                lightenImageRequestBuilderLoad3.into(smartImageView2);
                lightenImageRequestBuilderLoad3.display();
            } else {
                smartImageView2.setImageDrawable(c08kp.getModel().LJIIZILJ());
            }
            ViewGroup.LayoutParams layoutParams2 = smartImageView2.getLayoutParams();
            layoutParams2.width = c08kp.getModel().LJIJ()[0];
            layoutParams2.height = c08kp.getModel().LJIJ()[1];
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(smartImageView2, layoutParams2);
            if (c08kp.getModel().LJIILL() != -1) {
                smartImageView2.setColorFilter(c08kp.getModel().LJIILL());
            }
            InterfaceC1064730dhk model2 = c08kp.getModel();
            if ((model2 instanceof InterfaceC1064770dho) && (interfaceC1064770dho = (InterfaceC1064770dho) model2) != null) {
                LightenImageRequestBuilder lightenImageRequestBuilderLIZIZ = interfaceC1064770dho.LIZIZ();
                lightenImageRequestBuilderLIZIZ.into(smartImageView2);
                lightenImageRequestBuilderLIZIZ.display(new DummyImageDisplayListener() { // from class: X.05PV
                    @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
                    public final void onComplete(Uri uri, View view2, ImageInfo imageInfo, Animatable animatable) {
                    }

                    @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
                    public final void onFailed(Uri uri, View view2, Throwable th) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("load comment avatar onFailed: ");
                        sb.append(th);
                        CrashlyticsWrapper.log(6, "CommentLongPressItemView", StringBuilderCache.release(sb));
                    }
                });
            }
            duxTextView.setText(c08kp.getModel().getTitle());
            c08kp.getModel().LJIL(duxTextView);
            if (c08kp.getModel().LJIILL() != -1) {
                duxTextView.setTextColor(c08kp.getModel().LJIILL());
            }
            c08kp.getModel().getClass();
            duxBadgeView2.hide();
            if (c08kp.getModel().LJJIFFI()) {
                ViewExtensionsKt.LJIIIIZZ(imageView);
            } else {
                ViewExtensionsKt.makeGone(imageView);
            }
            c08kp.getModel().getClass();
            ViewExtensionsKt.makeGone(duxSwitch);
            if (c08kp.getModel().LJJII(frameLayout)) {
                imageView.setVisibility(8);
                duxSwitch.setVisibility(8);
                ViewExtensionsKt.LJIIIIZZ(frameLayout);
            } else {
                ViewExtensionsKt.makeGone(frameLayout);
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c08kp, new ACListenerS25S0300000_24(c08kp, duxBadgeView2, duxSwitch, 9));
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c08kp, R.id.eaw);
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c08kp, R.id.icon);
            TextView textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c08kp, R.id.title);
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c08kp, R.id.arrow);
            LongPressPanelUtils longPressPanelUtils = LongPressPanelUtils.LIZ;
            int iRoundToInt2 = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 51, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            longPressPanelUtils.getClass();
            LongPressPanelUtils.LJIJ(longPressPanelUtils, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, null, null, Integer.valueOf(LongPressPanelUtils.LJIIJ(iRoundToInt2)), 6);
            if (c08kp.getModel().LJIJ()[0] <= 0) {
                iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 20, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            } else {
                iRoundToInt = c08kp.getModel().LJIJ()[0];
            }
            LongPressPanelUtils.LJIJ(longPressPanelUtils, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, Integer.valueOf(LongPressPanelUtils.LJIIJ(iRoundToInt)), null, null, 12);
            LongPressPanelUtils.LJIJ(longPressPanelUtils, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, Integer.valueOf(LongPressPanelUtils.LJIIJ(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 12, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())))), null, null, 12);
            LongPressPanelUtils.LJIILLIIL(textView2, null);
        }
        if (c08kp.getModel().LJIJI()) {
            f = 0.5f;
        } else {
            f = 1.0f;
        }
        Iterator it = ((ArrayList) c08kp.b).iterator();
        while (it.hasNext()) {
            ((View) it.next()).setAlpha(f);
        }
        C564520LyJ.LIZ(c08kp);
        viewGroup.addView(c08kp);
        Fragment fragment = Z().b;
        if (fragment != null) {
            C1057310dVm c1057310dVm = (C1057310dVm) ViewModelProviders.of(fragment).get(C1057310dVm.class);
            if (!commentLongPressItemModel.LJIJJ() && commentLongPressItemModel.LJIJJLI()) {
                c1057310dVm.b.observe(fragment, new C508490Jq8(new ALambdaS908S0100000_24(this, 272)));
            }
        }
    }
}
