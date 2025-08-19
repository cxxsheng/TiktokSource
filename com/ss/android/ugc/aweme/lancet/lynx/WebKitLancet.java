package com.ss.android.ugc.aweme.lancet.lynx;

import com.bytedance.ies.bullet.core.IBulletLifeCycle;
import com.bytedance.ies.bullet.kit.web.WebKitView;
import com.ss.android.ugc.aweme.lancet.live.KitHolder;
import me.ele.lancet.base.Origin;
import me.ele.lancet.base.This;

/* loaded from: classes26.dex */
public class WebKitLancet {
    public void loadUri(String str, IBulletLifeCycle iBulletLifeCycle, String str2) {
        Object obj = This.get();
        if (obj instanceof WebKitView) {
            KitHolder.INSTANCE.add(str, str2, (WebKitView) obj);
        }
        Origin.callVoid();
    }
}
