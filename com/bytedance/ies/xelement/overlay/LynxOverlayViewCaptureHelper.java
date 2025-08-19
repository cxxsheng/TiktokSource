package com.bytedance.ies.xelement.overlay;

import X.C0WS0;
import X.C827640WRz;
import android.app.Dialog;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes14.dex */
public final class LynxOverlayViewCaptureHelper {
    public final ArrayList<Dialog> getGlobalOVerlayView() {
        ArrayList<Dialog> arrayList = new ArrayList<>();
        Iterator it = ((ArrayList) C0WS0.LIZ).iterator();
        while (it.hasNext()) {
            arrayList.add(((C827640WRz) it.next()).LIZIZ);
        }
        return arrayList;
    }
}
