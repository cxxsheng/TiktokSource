package com.bytedance.locallife.service;

import X.C1511800pKp;
import X.C1511810pKq;
import X.C16M7;
import X.C16MC;
import X.C16RG;
import android.content.Context;
import android.net.Uri;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.bytedance.locallife.pdp.PdpService;
import com.bytedance.locallife.pdp.container.GoodsDetailBizContainerFragment;
import com.bytedance.locallife.pdp.view.GoodsDetailDialogFragment;
import com.ss.android.ugc.aweme.pad_api.multi_screen.multi_screen.IPadMultiScreenDelegate;
import kotlin.jvm.internal.ALambdaS873S0100000_42;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class LocalLifePdpService extends PdpService {
    public static final LocalLifePdpService LIZ = new LocalLifePdpService();

    public final boolean LJIIIZ(Context context, Uri uri, String str) {
        if (context == null || !(context instanceof FragmentActivity)) {
            return false;
        }
        GoodsDetailBizContainerFragment goodsDetailBizContainerFragmentLIZ = C1511800pKp.LIZ(new C1511810pKq(0L, true, false, uri, null, null, null, str, Boolean.TRUE, 96));
        FragmentActivity fragmentActivity = (FragmentActivity) context;
        FragmentManager supportFragmentManager = fragmentActivity.getSupportFragmentManager();
        Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
        if (supportFragmentManager.isDestroyed()) {
            return false;
        }
        IPadMultiScreenDelegate.INSTANCE.LJJIJ(fragmentActivity, "local_life_goods_detail", 0, new ALambdaS873S0100000_42((C16RG) goodsDetailBizContainerFragmentLIZ, 120));
        return true;
    }

    public final boolean LJIIIIZZ(Context context, Uri uri, Long l, Object obj, String str, Object obj2, Object obj3) {
        String queryParameter;
        if (context == null || uri == null || (queryParameter = uri.getQueryParameter("popup")) == null || queryParameter.length() == 0 || Intrinsics.areEqual(queryParameter, "0") || !(context instanceof FragmentActivity)) {
            return false;
        }
        FragmentActivity fragmentActivity = (FragmentActivity) context;
        GoodsDetailDialogFragment goodsDetailDialogFragmentLIZ = LIZ.LIZ(uri, l, obj, str, obj2, null);
        Intrinsics.checkNotNull(goodsDetailDialogFragmentLIZ, "null cannot be cast to non-null type com.bytedance.locallife.pdp.view.GoodsDetailDialogFragment");
        if (obj3 instanceof C16MC) {
            goodsDetailDialogFragmentLIZ.x = (C16MC) obj3;
        }
        FragmentManager supportFragmentManager = fragmentActivity.getSupportFragmentManager();
        Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
        if (supportFragmentManager.isDestroyed()) {
            return false;
        }
        goodsDetailDialogFragmentLIZ.show(supportFragmentManager, C16M7.class.getSimpleName());
        uri.toString();
        new ALambdaS873S0100000_42(goodsDetailDialogFragmentLIZ, 119);
        return true;
    }
}
