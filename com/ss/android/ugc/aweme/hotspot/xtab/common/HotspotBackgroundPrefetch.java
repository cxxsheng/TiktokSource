package com.ss.android.ugc.aweme.hotspot.xtab.common;

import X.InterfaceC547840LTv;
import android.graphics.drawable.Drawable;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.hotspot.utils.HotSpotChannelBackgroundUtil;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.GlobalScope;

/* loaded from: classes6.dex */
public final class HotspotBackgroundPrefetch {
    public static volatile Drawable LIZIZ;
    public static final HotspotBackgroundPrefetch LIZ = new HotspotBackgroundPrefetch();
    public static final float LIZJ = ((Number) HotSpotChannelBackgroundUtil.LIZLLL.getValue()).floatValue();

    public static Drawable LIZ(InterfaceC547840LTv interfaceC547840LTv) {
        if (LIZIZ != null) {
            return LIZIZ;
        }
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new HotspotBackgroundPrefetch$getBackgroundDrawable$1(interfaceC547840LTv, null), 2, null);
        return AppContextManager.INSTANCE.getApplicationContext().getResources().getDrawable(R.drawable.__res_0x7f0824da);
    }
}
