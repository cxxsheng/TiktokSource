package com.ss.android.ugc.aweme.im.group.impl.business.create.publc;

import X.AbstractC1832320xfn;
import X.C0FQE;
import X.C1832670xgM;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.dux.indicator.IndicatorExternalsKt;
import com.bytedance.im.sugar.input.IMViewExtKt;
import com.im.infra.utils.DuxUnitExtensionKt;
import com.im.infra.utils.IMExtKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.im.sdk.common.ImFrescoHelper;
import com.ss.android.ugc.aweme.im.service.utils.IMExtensionsKt;
import com.ss.android.ugc.exview.ImAvatarImageView;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS867S0100000_36;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class PublicGroupCreateContentDesBlock extends AbstractC1832320xfn<PublicGroupCreateContentDesBlock> {
    public final C1832670xgM s;

    /* renamed from: t, reason: collision with root package name */
    public final Boolean f10608t;
    public final Lazy u;
    public final Lazy v;
    public final Lazy w;
    public final int x;
    public final int y;

    @Override // X.AbstractC1832320xfn, com.ss.android.ugc.aweme.im.sdk.chatprofile.block.core.Block, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    public final ImAvatarImageView LJJIIJZLJL() {
        Object value = this.v.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (ImAvatarImageView) value;
    }

    @Override // X.AbstractC1832320xfn, com.ss.android.ugc.aweme.im.sdk.chatprofile.block.core.Block
    public final void onCreate() {
        float f;
        super.onCreate();
        View viewLJIILJJIL = LJIILJJIL();
        if (Intrinsics.areEqual(this.f10608t, Boolean.TRUE)) {
            f = 0.8f;
        } else {
            f = 1.0f;
        }
        Object value = this.u.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        IMExtKt.setHeight((View) value, (int) (this.y * f));
        Object value2 = this.u.getValue();
        Intrinsics.checkNotNullExpressionValue(value2, "getValue(...)");
        IndicatorExternalsKt.LIZ((View) value2, (int) (this.x * f));
        IMViewExtKt.setTopMargin(LJJIIJZLJL(), (int) (DuxUnitExtensionKt.dp2px(43) * f));
        IMViewExtKt.LIZJ(LJJIIJZLJL(), (int) (DuxUnitExtensionKt.dp2px(69) * f));
        IndicatorExternalsKt.LIZ(LJJIIJZLJL(), (int) (DuxUnitExtensionKt.dp2px(50) * f));
        IMExtKt.setHeight(LJJIIJZLJL(), (int) (DuxUnitExtensionKt.dp2px(50) * f));
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLJIILJJIL, R.id._0bb_res_0x7f0aab99);
        C1832670xgM c1832670xgM = this.s;
        if (IMExtensionsKt.isNonNullOrEmpty(c1832670xgM.LIZIZ())) {
            textView.setText(c1832670xgM.LIZIZ());
        } else {
            textView.setVisibility(8);
        }
        if (IMExtensionsKt.isNonNullOrEmpty(c1832670xgM.LIZJ())) {
            Object value3 = this.w.getValue();
            Intrinsics.checkNotNullExpressionValue(value3, "getValue(...)");
            ((TextView) value3).setText(c1832670xgM.LIZJ());
        } else {
            Object value4 = this.w.getValue();
            Intrinsics.checkNotNullExpressionValue(value4, "getValue(...)");
            ((View) value4).setVisibility(8);
        }
        UrlModel avatarThumb = C0FQE.LIZIZ().getAvatarThumb();
        ImAvatarImageView imAvatarImageViewLJJIIJZLJL = LJJIIJZLJL();
        if (!(imAvatarImageViewLJJIIJZLJL instanceof ImAvatarImageView)) {
            imAvatarImageViewLJJIIJZLJL = null;
        }
        ImFrescoHelper.LIZ(imAvatarImageViewLJJIIJZLJL, avatarThumb, "PublicGroupCreateContentDesBlock");
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chatprofile.block.core.Block
    public final View LJIIZILJ(Context context, ViewGroup.MarginLayoutParams layoutConfig) throws Throwable {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(layoutConfig, "layoutConfig");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d16a0, null, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    public PublicGroupCreateContentDesBlock(C1832670xgM remindInfo, Boolean bool) {
        Intrinsics.checkNotNullParameter(remindInfo, "remindInfo");
        this.s = remindInfo;
        this.f10608t = bool;
        this.u = LazyKt__LazyJVMKt.lazy(new ALambdaS867S0100000_36(this, 307));
        this.v = LazyKt__LazyJVMKt.lazy(new ALambdaS867S0100000_36(this, 306));
        this.w = LazyKt__LazyJVMKt.lazy(new ALambdaS867S0100000_36(this, 308));
        this.x = DuxUnitExtensionKt.dp2px(312);
        this.y = DuxUnitExtensionKt.dp2px(197);
    }
}
