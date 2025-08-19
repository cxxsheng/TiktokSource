package com.ss.android.ugc.aweme.feed.screenshot_panel.item.biz;

import X.InterfaceC1081140e8D;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.os.Parcelable;
import com.bytedance.android.ug.debugtools.DebugToastUtils;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.feed.screenshot_panel.framework.ScreenshotPanelContext;
import com.ss.android.ugc.aweme.feed.screenshot_panel.item.base.ScreenshotPanelCenterItem;
import com.ss.android.ugc.aweme.share.IScreenshotAction;
import com.ss.android.ugc.aweme.share.IScreenshotCommonModel;
import com.ss.android.ugc.aweme.share.IUgScreenshotShareService;
import com.ss.android.ugc.aweme.share.sreenshot.UgScreenshotShareServiceImpl;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS873S0100000_42;
import kotlin.jvm.internal.ALambdaS926S0100000_42;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public abstract class SSPOutsideShareItem extends ScreenshotPanelCenterItem {
    public final Lazy LJI;
    public final Lazy LJII;

    public abstract InterfaceC1081140e8D getChannelKey();

    @Override // com.ss.android.ugc.aweme.feed.screenshot_panel.item.base.ScreenshotPanelCenterItem
    public boolean clickable() {
        IScreenshotAction model = getModel();
        if (model != null) {
            return model.enable();
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.feed.screenshot_panel.item.base.ScreenshotPanelCenterItem
    public boolean enable() {
        IScreenshotAction model = getModel();
        if (model != null) {
            return model.canShow();
        }
        return false;
    }

    public final IScreenshotAction getModel() {
        return (IScreenshotAction) this.LJI.getValue();
    }

    public final IScreenshotAction getChannelModel() {
        IUgScreenshotShareService iUgScreenshotShareServiceLIZJ;
        IScreenshotCommonModel outsideQrCodeModel = getSContext().getOutsideQrCodeModel();
        if (outsideQrCodeModel == null) {
            return null;
        }
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IUgScreenshotShareService.class, false);
        if (serviceFromMap != null) {
            iUgScreenshotShareServiceLIZJ = (IUgScreenshotShareService) serviceFromMap;
        } else {
            iUgScreenshotShareServiceLIZJ = UgScreenshotShareServiceImpl.LIZJ();
        }
        return iUgScreenshotShareServiceLIZJ.LIZIZ(outsideQrCodeModel, getChannelKey(), new ALambdaS926S0100000_42(this, 229));
    }

    @Override // com.ss.android.ugc.aweme.feed.screenshot_panel.item.base.ScreenshotPanelCenterItem
    public void onClick() {
        if (!((Boolean) this.LJII.getValue()).booleanValue()) {
            Lazy lazy = DebugToastUtils.LIZ;
            DebugToastUtils.LIZ("当前按钮不可点击，因Bitmap为空", "screenshot_share_tips");
        } else {
            IScreenshotAction model = getModel();
            if (model != null) {
                model.execute();
            }
        }
    }

    public final boolean checkParamsValid() {
        Parcelable parcelable;
        Parcelable parcelable2;
        SharePackage sharePackage;
        Bundle extras;
        SharePackage sharePackage2;
        Bundle extras2;
        IScreenshotCommonModel outsideQrCodeModel = getSContext().getOutsideQrCodeModel();
        Parcelable parcelable3 = null;
        if (outsideQrCodeModel != null && (sharePackage2 = outsideQrCodeModel.getSharePackage()) != null && (extras2 = sharePackage2.getExtras()) != null) {
            parcelable = extras2.getParcelable("origin_pic");
        } else {
            parcelable = null;
        }
        if (!(parcelable instanceof Bitmap)) {
            parcelable = null;
        }
        if (outsideQrCodeModel != null && (sharePackage = outsideQrCodeModel.getSharePackage()) != null && (extras = sharePackage.getExtras()) != null) {
            parcelable2 = extras.getParcelable("dest_pic");
        } else {
            parcelable2 = null;
        }
        if (parcelable2 instanceof Bitmap) {
            parcelable3 = parcelable2;
        }
        if (parcelable != null && parcelable3 != null) {
            return true;
        }
        return false;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SSPOutsideShareItem(ScreenshotPanelContext sContext) {
        super(sContext);
        Intrinsics.checkNotNullParameter(sContext, "sContext");
        this.LJI = LazyKt__LazyJVMKt.lazy(new ALambdaS873S0100000_42(this, 210));
        this.LJII = LazyKt__LazyJVMKt.lazy(new ALambdaS873S0100000_42(this, 209));
    }
}
