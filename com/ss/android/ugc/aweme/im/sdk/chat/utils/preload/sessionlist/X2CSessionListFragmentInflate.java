package com.ss.android.ugc.aweme.im.sdk.chat.utils.preload.sessionlist;

import X.C1754270vdu;
import X.C2234501CQz;
import android.app.Activity;
import android.content.Context;
import android.util.SparseArray;
import android.view.View;
import android.widget.FrameLayout;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.sdk.DefaultFlavorService;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.legoImp.inflate.X2CBaseInflate;
import com.ss.android.ugc.aweme.main.MainPageServiceImpl;
import com.ss.android.ugc.aweme.setting.ResetAppThemeSetting;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes36.dex */
public final class X2CSessionListFragmentInflate extends X2CBaseInflate {
    @Override // com.ss.android.ugc.aweme.legoImp.inflate.X2CBaseInflate
    public final int[] layoutResId() {
        return new int[]{R.layout.__res_0x7f0d1832};
    }

    @Override // com.ss.android.ugc.aweme.legoImp.inflate.X2CBaseInflate, com.ss.android.ugc.aweme.lego.LegoInflate
    public final Class<? extends Activity> activity() {
        Class<? extends Activity> mainActivityClass = MainPageServiceImpl.LIZJ().getMainActivityClass();
        Intrinsics.checkNotNullExpressionValue(mainActivityClass, "getMainActivityClass(...)");
        return mainActivityClass;
    }

    @Override // com.ss.android.ugc.aweme.legoImp.inflate.X2CBaseInflate, com.ss.android.ugc.aweme.lego.LegoInflate
    public final void inflate(Context context, Activity activity) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (activity != null && isX2CAsyncInflateOpen()) {
            int iCacheCount = cacheCount();
            for (int i = 0; i < iCacheCount; i++) {
                addViewCache(new SparseArray<>());
            }
            if (DefaultFlavorService.LIZIZ().LJJJJI(activity) && ResetAppThemeSetting.INSTANCE.isEnable() && C1754270vdu.LIZ().getProxy().getMainTheme() > 0) {
                IMLog.i("SessionListFragment x2c setTheme");
                activity.setTheme(C1754270vdu.LIZ().getProxy().getMainTheme());
            }
            for (SparseArray<View> sparseArray : this.viewCaches) {
                int i2 = layoutResId()[0];
                sparseArray.put(i2, C2234501CQz.LIZIZ(activity, i2, new FrameLayout(activity), false, -1));
            }
        }
    }
}
