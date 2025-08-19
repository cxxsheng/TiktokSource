package com.ss.android.ugc.aweme.im.sdk.chat.utils.preload.sessionlist;

import X.C2234501CQz;
import android.app.Activity;
import android.content.Context;
import android.util.SparseArray;
import android.view.View;
import android.widget.FrameLayout;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.legoImp.inflate.X2CBaseInflate;
import com.ss.android.ugc.aweme.main.MainPageServiceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes36.dex */
public final class X2CSessionListViewHolderInflate extends X2CBaseInflate {
    @Override // com.ss.android.ugc.aweme.legoImp.inflate.X2CBaseInflate
    public final int cacheCount() {
        return 7;
    }

    @Override // com.ss.android.ugc.aweme.legoImp.inflate.X2CBaseInflate
    public final int[] layoutResId() {
        return new int[]{R.layout.__res_0x7f0d1a44};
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
            int i = 0;
            do {
                addViewCache(new SparseArray<>());
                i++;
            } while (i < 7);
            for (SparseArray<View> sparseArray : this.viewCaches) {
                int i2 = layoutResId()[0];
                sparseArray.put(i2, C2234501CQz.LIZIZ(activity, i2, new FrameLayout(activity), false, -1));
            }
        }
    }
}
