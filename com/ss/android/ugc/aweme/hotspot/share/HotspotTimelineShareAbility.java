package com.ss.android.ugc.aweme.hotspot.share;

import X.C20678615p7;
import X.C20701515so;
import X.InterfaceC1094210eTI;
import X.InterfaceC20701415sn;
import android.app.Activity;
import android.graphics.Bitmap;
import android.util.Base64;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.commerce.base.view.ViewKt;
import com.ss.android.ugc.aweme.base.share.ShareInfo;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.qrcode.model.QRCodeInfo;
import com.ss.android.ugc.aweme.refactor.douyin.share.improve.business.BusinessQRShareDialog;
import com.ss.android.ugc.aweme.refactor.douyin.share.improve.business.timeline.TimeLineQRShareDialog;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS340S0000000_42;
import kotlin.jvm.internal.ALambdaS869S0100000_38;
import kotlin.jvm.internal.ALambdaS873S0100000_42;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* loaded from: classes38.dex */
public final class HotspotTimelineShareAbility implements InterfaceC20701415sn {
    public final View LIZ;
    public final Activity LIZIZ;
    public final ShareInfo LIZJ;
    public final HashMap<String, Object> LIZLLL;
    public Bitmap LJ;
    public final Lazy LJFF;
    public final Lazy LJI;
    public final Lazy LJII;
    public final Lazy LJIIIIZZ;

    @Override // X.InterfaceC20701415sn
    public final CountDownLatch LIZ() {
        return null;
    }

    public final int LIZLLL() {
        List<View> children;
        int size;
        int height;
        View view;
        int height2;
        int iDp2px = UnitUtils.dp2px(16.0d);
        View view2 = (View) this.LJFF.getValue();
        if (view2 != null) {
            children = ViewKt.getChildren(view2);
        } else {
            children = null;
        }
        int bottom = 0;
        if (children != null) {
            size = children.size();
        } else {
            size = 0;
        }
        if (((Number) this.LJI.getValue()).intValue() >= size) {
            Bitmap bitmap = (Bitmap) this.LJII.getValue();
            if (bitmap != null) {
                height2 = bitmap.getHeight();
            } else {
                height2 = 0;
            }
            View view3 = (View) this.LJFF.getValue();
            if (view3 != null) {
                bottom = view3.getHeight();
            }
            return height2 + bottom + iDp2px;
        }
        if (((Number) this.LJI.getValue()).intValue() <= 0) {
            Bitmap bitmap2 = (Bitmap) this.LJII.getValue();
            if (bitmap2 != null) {
                bottom = bitmap2.getHeight();
            }
            return bottom + iDp2px;
        }
        Bitmap bitmap3 = (Bitmap) this.LJII.getValue();
        if (bitmap3 != null) {
            height = bitmap3.getHeight();
        } else {
            height = 0;
        }
        if (children != null && (view = children.get(((Number) this.LJI.getValue()).intValue() - 1)) != null) {
            bottom = view.getBottom();
        }
        return height + bottom + iDp2px;
    }

    @Override // X.InterfaceC20701415sn
    public final void LIZIZ(C20701515so qrCodePresenter) {
        byte[] bArrEncodeToByteArray;
        Intrinsics.checkNotNullParameter(qrCodePresenter, "qrCodePresenter");
        String shareUrl = this.LIZJ.getShareUrl();
        if (shareUrl == null || (bArrEncodeToByteArray = StringsKt__StringsJVMKt.encodeToByteArray(shareUrl)) == null) {
            bArrEncodeToByteArray = StringsKt__StringsJVMKt.encodeToByteArray("");
        }
        ((C20678615p7) qrCodePresenter.a).LIZIZ(11, 0, Base64.encodeToString(bArrEncodeToByteArray, 2), null);
    }

    @Override // X.InterfaceC20701415sn
    public final BusinessQRShareDialog LIZJ(QRCodeInfo qRCodeInfo, InterfaceC1094210eTI channel) {
        Intrinsics.checkNotNullParameter(channel, "channel");
        int[] screenSize = ScreenUtils.getScreenSize();
        Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(screenSize[0], screenSize[1], Bitmap.Config.RGB_565);
        Intrinsics.checkNotNullExpressionValue(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, "createBitmap(...)");
        Activity activity = this.LIZIZ;
        Bitmap bitmap = this.LJ;
        if (bitmap != null) {
            bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = bitmap;
        }
        return new TimeLineQRShareDialog(activity, bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, qRCodeInfo, 0, channel.key());
    }

    public HotspotTimelineShareAbility(View rootView, Activity activity, ShareInfo shareInfo, HashMap<String, Object> extraMap) {
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(shareInfo, "shareInfo");
        Intrinsics.checkNotNullParameter(extraMap, "extraMap");
        this.LIZ = rootView;
        this.LIZIZ = activity;
        this.LIZJ = shareInfo;
        this.LIZLLL = extraMap;
        this.LJFF = LazyKt__LazyJVMKt.lazy(new ALambdaS873S0100000_42(this, 286));
        this.LJI = LazyKt__LazyJVMKt.lazy(new ALambdaS869S0100000_38(this, 390));
        this.LJII = LazyKt__LazyJVMKt.lazy(new ALambdaS873S0100000_42(this, 285));
        this.LJIIIIZZ = LazyKt__LazyJVMKt.lazy(AFLambdaS340S0000000_42.get$arr$(119));
    }
}
