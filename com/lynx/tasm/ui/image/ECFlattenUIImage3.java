package com.lynx.tasm.ui.image;

import X.C1886380z4z;
import android.content.Context;
import com.bytedance.android.ec.core.imagex.ImageExtensionsKt;
import com.facebook.drawee.backends.pipeline.Fresco;
import com.lynx.react.bridge.ReadableMap;
import com.lynx.tasm.behavior.LynxContext;
import com.lynx.tasm.behavior.LynxProp;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public final class ECFlattenUIImage3 extends FlattenUIImage {
    public ECLynxImageManager3 ecLynxImageManager;

    @LynxProp(name = "fade-duration")
    public final void setFadeDuration(int i) {
        ECLynxImageManager3 eCLynxImageManager3 = this.ecLynxImageManager;
        if (eCLynxImageManager3 != null) {
            eCLynxImageManager3.setFadeDuration(i);
        }
    }

    @LynxProp(name = "pierced-src")
    public final void setPiercedSrc(String str) {
        ECLynxImageManager3 eCLynxImageManager3 = this.ecLynxImageManager;
        if (eCLynxImageManager3 != null) {
            eCLynxImageManager3.setPiercedSrc(str);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ECFlattenUIImage3(LynxContext context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // com.lynx.tasm.ui.image.FlattenUIImage, com.lynx.tasm.behavior.ui.LynxBaseUI
    public void onBorderRadiusUpdated(int i) {
        super.onBorderRadiusUpdated(i);
        ECLynxImageManager3 eCLynxImageManager3 = this.ecLynxImageManager;
        if (eCLynxImageManager3 != null) {
            eCLynxImageManager3.recordUseRadiusBitmap(getHasRadius());
        }
    }

    @Override // com.lynx.tasm.ui.image.FlattenUIImage
    public LynxImageManager createImageManager(Context context) {
        ECLynxImageManager3 eCLynxImageManager3 = new ECLynxImageManager3(context, Fresco.newDraweeControllerBuilder(), null, ImageExtensionsKt.LIZIZ(null), this, false);
        this.ecLynxImageManager = eCLynxImageManager3;
        return eCLynxImageManager3;
    }

    @LynxProp(name = "monitor-info")
    public final void setMonitorInfo(ReadableMap readableMap) {
        String string;
        String[] strArr = new String[2];
        String string2 = null;
        if (readableMap != null) {
            string = readableMap.getString("bizTag");
        } else {
            string = null;
        }
        strArr[0] = string;
        if (readableMap != null) {
            string2 = readableMap.getString("sceneTag");
        }
        strArr[1] = string2;
        setMonitorTag(strArr);
    }

    public final void setMonitorParams(Map<String, ? extends Object> params) {
        C1886380z4z c1886380z4z;
        Intrinsics.checkNotNullParameter(params, "params");
        ECLynxImageManager3 eCLynxImageManager3 = this.ecLynxImageManager;
        Object ecCallerContext = null;
        if (eCLynxImageManager3 != null) {
            ecCallerContext = eCLynxImageManager3.getEcCallerContext();
        }
        if ((ecCallerContext instanceof C1886380z4z) && (c1886380z4z = (C1886380z4z) ecCallerContext) != null) {
            for (Map.Entry<String, ? extends Object> entry : params.entrySet()) {
                c1886380z4z.recordBizCategory(entry.getKey(), entry.getValue());
            }
        }
    }

    public final void setMonitorTag(String[] monitor) {
        C1886380z4z c1886380z4z;
        Intrinsics.checkNotNullParameter(monitor, "monitor");
        ECLynxImageManager3 eCLynxImageManager3 = this.ecLynxImageManager;
        Object ecCallerContext = null;
        if (eCLynxImageManager3 != null) {
            ecCallerContext = eCLynxImageManager3.getEcCallerContext();
        }
        if (!(ecCallerContext instanceof C1886380z4z) || (c1886380z4z = (C1886380z4z) ecCallerContext) == null || monitor.length != 2) {
            return;
        }
        c1886380z4z.LJII(monitor[0], monitor[1]);
    }
}
