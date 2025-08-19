package com.bytedance.bdp.app.miniapp.core;

import android.app.Application;
import com.bytedance.bdp.appbase.context.BdpAppContext;

/* loaded from: classes4.dex */
public interface IAppContextCreator<T extends BdpAppContext> {
    T createContext(Application application);
}
