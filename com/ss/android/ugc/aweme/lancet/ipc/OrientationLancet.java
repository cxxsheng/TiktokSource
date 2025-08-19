package com.ss.android.ugc.aweme.lancet.ipc;

import android.os.Build;
import com.ss.android.ugc.aweme.ipc.IPCLiveOptAB;
import com.ss.android.ugc.aweme.ipc.IPCOpt;
import me.ele.lancet.base.Origin;
import me.ele.lancet.base.This;

/* loaded from: classes14.dex */
public class OrientationLancet {
    public static int lastActivityCode = -1;
    public static int mOrientation = -1;

    public int getRequestedOrientation() {
        if (Build.VERSION.SDK_INT == 26) {
            return ((Integer) Origin.call()).intValue();
        }
        if (IPCLiveOptAB.INSTANCE.optGetRequestedOrientation()) {
            Object obj = This.get();
            if (!obj.getClass().getSimpleName().equals("LivePlayActivity") && !obj.getClass().getSimpleName().equals("LivePlayActivityV2")) {
                return ((Integer) Origin.call()).intValue();
            }
            if (mOrientation != -1 && obj.hashCode() == lastActivityCode) {
                if (IPCOpt.needCheck()) {
                    IPCOpt.compareOpt("orientation", String.valueOf(((Integer) Origin.call()).intValue()), String.valueOf(mOrientation));
                }
                return mOrientation;
            }
            mOrientation = ((Integer) Origin.call()).intValue();
            lastActivityCode = obj.hashCode();
        }
        return ((Integer) Origin.call()).intValue();
    }

    public void setRequestedOrientation(int i) {
        if (Build.VERSION.SDK_INT == 26) {
            Origin.callVoid();
            return;
        }
        if (IPCLiveOptAB.INSTANCE.optGetRequestedOrientation()) {
            Object obj = This.get();
            if (obj.getClass().getSimpleName().equals("LivePlayActivity") || obj.getClass().getSimpleName().equals("LivePlayActivityV2")) {
                mOrientation = i;
            }
        }
        Origin.callVoid();
    }
}
