package com.lynx.tasm.behavior;

import android.app.Activity;
import android.content.Context;
import android.content.MutableContextWrapper;
import com.lynx.tasm.utils.ContextUtils;

/* loaded from: classes46.dex */
public class LynxBaseContext extends MutableContextWrapper {
    public boolean mHasAttached;
    public MutableContextWrapper mWrapper;

    public Activity getActivity() {
        return ContextUtils.getActivity(this);
    }

    public Context getContext() {
        if (this.mHasAttached) {
            return getBaseContext();
        }
        return this.mWrapper;
    }

    public void setHasLynxViewAttached(boolean z) {
        this.mHasAttached = z;
    }

    public LynxBaseContext(Context context) {
        super(context);
        MutableContextWrapper mutableContextWrapper = new MutableContextWrapper(null);
        this.mWrapper = mutableContextWrapper;
        mutableContextWrapper.setBaseContext(context);
    }

    @Override // android.content.MutableContextWrapper
    public void setBaseContext(Context context) {
        super.setBaseContext(context);
        this.mWrapper.setBaseContext(context);
    }
}
