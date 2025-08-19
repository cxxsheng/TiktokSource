package com.ss.android.common.applog;

import android.content.Context;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;

/* loaded from: classes15.dex */
public class GlobalContext {
    public static volatile Context mContext;

    public static Context getContext() {
        if (mContext == null) {
            synchronized (GlobalContext.class) {
                if (mContext == null) {
                    mContext = ApplicationHolder.getApplication();
                }
            }
        }
        return mContext;
    }

    public static void setContext(Context context) {
        mContext = context;
    }
}
