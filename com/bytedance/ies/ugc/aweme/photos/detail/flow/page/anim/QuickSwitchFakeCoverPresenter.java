package com.bytedance.ies.ugc.aweme.photos.detail.flow.page.anim;

import X.AbstractC1071370dsS;
import X.C1013860cNh;
import X.C1675120taF;
import X.C1688480tvn;
import X.C2227308hI;
import android.content.Context;
import android.graphics.drawable.Animatable;
import android.net.Uri;
import android.os.Handler;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.ies.qcomponent.lifecycle.OwnerViewModelLazy;
import com.bytedance.ies.ugc.aweme.category.utils.ViewUtilsKt;
import com.bytedance.ies.ugc.aweme.photos.ab.PhotosFlowPageOpenOpt3AB;
import com.bytedance.ies.ugc.aweme.photos.detail.flow.page.FlowPageActivity;
import com.bytedance.ies.ugc.aweme.photos.detail.flow.page.vm.LargeScreenPageVM;
import com.bytedance.ies.ugc.aweme.photos.widget.utils.LargeFontStyleHelper;
import com.bytedance.ies.ugc.aweme.slides.minidetail.widget.ContainerSizeCalculator;
import com.bytedance.lighten.core.ImageInfo;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.listener.DummyImageDisplayListener;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.FrescoHelper;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.serviceimpl.CommonFeedServiceImpl;
import com.ss.android.ugc.aweme.utils.ViewExtensionFunctionsKt;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS322S0000000_24;
import kotlin.jvm.internal.ALambdaS855S0100000_24;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import t.TimonTransmit;

/* loaded from: classes18.dex */
public final class QuickSwitchFakeCoverPresenter extends AbstractC1071370dsS {
    public final FragmentActivity h;
    public View i;
    public SmartImageView j;
    public ConstraintLayout k;
    public TextView l;

    /* renamed from: m, reason: collision with root package name */
    public SmartImageView f7764m;
    public final Lazy n;
    public final OwnerViewModelLazy o;
    public final Lazy p;

    @Override // X.AbstractC1077990e38
    public final void LJJIIJZLJL() throws Throwable {
        UrlModel urlModel;
        String nickname;
        ViewGroup viewGroup = (ViewGroup) LJJII(R.id.h6w);
        if (PhotosFlowPageOpenOpt3AB.LIZ.getNitaPreloadInflateOpt()) {
            this.i = C1688480tvn.LIZ(this.h, R.layout.__res_0x7f0d27e0, "flow_page_normal_nita_view_v3");
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = this.i;
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate == null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(getContext()), R.layout.__res_0x7f0d27e0, viewGroup, false);
        }
        this.i = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate != null) {
            viewGroup.addView(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
            this.j = (SmartImageView) LJJII(R.id.h6v);
            this.k = (ConstraintLayout) LJJII(R.id.qi);
            this.l = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.w0m);
            this.f7764m = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.iv_avatar);
        }
        if (this.h instanceof FlowPageActivity) {
            C1013860cNh.LIZ(LJJIFFI(), new ALambdaS855S0100000_24(this, 93));
        }
        ConstraintLayout constraintLayout = this.k;
        if (constraintLayout != null) {
            ViewExtensionFunctionsKt.setMargin(constraintLayout, -1, UIUtils.getStatusBarHeight(constraintLayout.getContext()), -1, -1);
        }
        TextView textView = this.l;
        if (textView != null) {
            User author = LJJIJLIJ().getAuthor();
            if (author == null || (nickname = author.getNickname()) == null) {
                nickname = "";
            }
            textView.setText(nickname);
        }
        SmartImageView smartImageView = this.f7764m;
        UrlModel avatarThumb = null;
        if (smartImageView != null) {
            User author2 = LJJIJLIJ().getAuthor();
            if (author2 != null) {
                avatarThumb = author2.getAvatarThumb();
            }
            FrescoHelper.LIZJ(smartImageView, avatarThumb);
        }
        final View view = this.i;
        if (view != null) {
            ViewExtensionsKt.LJIIIIZZ(view);
            TimonTransmit.android_view_View_postDelayed(view, new Runnable() { // from class: X.0dsU
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    ViewExtensionsKt.makeGone(view);
                }
            }, 2000L);
        }
        SmartImageView smartImageView2 = this.j;
        if (smartImageView2 != null) {
            LargeScreenPageVM.Orientation value = ((LargeScreenPageVM) this.o.getValue()).e.getValue();
            if (value == null || !value.isHorizontal()) {
                ViewUtilsKt.LJIIJ((int) (((ContainerSizeCalculator) this.p.getValue()).LIZ(getContext(), LJJIJLIJ()).getHeight() * ((LargeScreenPageVM) this.o.getValue()).Yk1()), smartImageView2);
            }
            List<UrlModel> listLIZIZ = CommonFeedServiceImpl.LJJJ().LIZIZ(LJJIJLIJ());
            if (listLIZIZ != null && (urlModel = (UrlModel) CollectionsKt___CollectionsKt.firstOrNull((List) listLIZIZ)) != null) {
                LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(C2227308hI.LIZ(urlModel));
                lightenImageRequestBuilderLoad.into(smartImageView2);
                lightenImageRequestBuilderLoad.callerId("QuickSwitchFakeCover");
                lightenImageRequestBuilderLoad.LJIIZILJ = new C1675120taF(LJJIJL().getCoverBitmap());
                lightenImageRequestBuilderLoad.display(new DummyImageDisplayListener() { // from class: X.08bk
                    @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
                    public final void onComplete(Uri uri, View view2, ImageInfo imageInfo, Animatable animatable) {
                        Intrinsics.checkNotNullParameter(uri, "uri");
                    }

                    @Override // com.bytedance.lighten.core.listener.DummyImageDisplayListener, com.bytedance.lighten.core.listener.ImageDisplayListener
                    public final void onStart(Uri uri, View view2) {
                        Intrinsics.checkNotNullParameter(uri, "uri");
                    }

                    @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
                    public final void onFailed(Uri uri, View view2, Throwable th) {
                        Intrinsics.checkNotNullParameter(uri, "uri");
                        if (view2 != null) {
                            ViewExtensionsKt.makeGone(view2);
                        }
                    }
                });
            }
            Context context = smartImageView2.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            ViewExtensionFunctionsKt.setMargin(smartImageView2, -1, LargeFontStyleHelper.Attr.LJJIJ(context) + UIUtils.getStatusBarHeight(smartImageView2.getContext()), -1, -1);
        }
    }

    public QuickSwitchFakeCoverPresenter(FragmentActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.h = activity;
        this.n = LazyKt__LazyJVMKt.lazy((QuickSwitchFakeCoverPresenter$mainHandler$2) new Function0<Handler>() { // from class: com.bytedance.ies.ugc.aweme.photos.detail.flow.page.anim.QuickSwitchFakeCoverPresenter$mainHandler$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Handler invoke() {
                TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                QmiHandler.setName2(transmitHandler, "QuickSwitchFakeCoverPresenter$mainHandler$2_invoke");
                return transmitHandler;
            }
        });
        this.o = new OwnerViewModelLazy(Reflection.getOrCreateKotlinClass(LargeScreenPageVM.class), new ALambdaS855S0100000_24(this, 94), null);
        this.p = LazyKt__LazyJVMKt.lazy(AFLambdaS322S0000000_24.get$arr$(24));
    }
}
