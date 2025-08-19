package com.ss.android.ugc.aweme.im.bullet.api;

import X.C1745880vQN;
import android.content.Context;
import android.net.Uri;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.ies.bullet.core.IBulletLifeCycle;
import com.bytedance.im.core.proto.ImDynamicPatch;
import com.ss.android.ugc.aweme.im.bullet.bean.ClientData;
import org.json.JSONObject;

/* loaded from: classes29.dex */
public interface IContainerView {
    void LIZIZ(C1745880vQN c1745880vQN, LifecycleOwner lifecycleOwner, Context context);

    void LJIJJLI(String str, JSONObject jSONObject);

    String getBundle();

    String getCacheFrom();

    Uri getCurUri();

    IBulletLifeCycle getMBulletLifeCycle();

    BusinessLoadLifecycle getMBusinessLoadLifecycle();

    ClientData getMClientData();

    ImDynamicPatch getMImDynamicPatch();

    void releaseView();

    void setCacheFrom(String str);

    void setContainerSizeFlag(int i, int i2);

    void setMBulletLifeCycle(IBulletLifeCycle iBulletLifeCycle);

    void setMBusinessLoadLifecycle(BusinessLoadLifecycle businessLoadLifecycle);

    void setTimestampStartBiz(long j);

    void setZoom(boolean z);
}
