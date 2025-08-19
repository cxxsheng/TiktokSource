package com.bytedance.qrcode;

import X.C1775320wBr;
import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import com.GlobalProxyLancet;
import com.google.zxing.ResultPoint;
import com.journeyapps.barcodescanner.BarcodeCallback;
import com.journeyapps.barcodescanner.CaptureActivity;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* loaded from: classes30.dex */
public final class QrcodeManager {
    public static volatile QrcodeManager LIZIZ = null;
    public List<BarcodeCallback> LIZ = new ArrayList();

    public void destroy() {
        List<BarcodeCallback> list = this.LIZ;
        if (list != null) {
            list.clear();
        }
        this.LIZ = null;
        LIZIZ = null;
    }

    public static QrcodeManager getInstance() {
        if (LIZIZ == null) {
            synchronized (QrcodeManager.class) {
                if (LIZIZ == null) {
                    LIZIZ = new QrcodeManager();
                }
            }
        }
        return LIZIZ;
    }

    public boolean unReisterQrcodeCallback(BarcodeCallback barcodeCallback) {
        if (this.LIZ.contains(barcodeCallback)) {
            return this.LIZ.remove(barcodeCallback);
        }
        return false;
    }

    public final void LIZ(List<ResultPoint> list) {
        List<BarcodeCallback> list2 = this.LIZ;
        if (list2 != null && ((ArrayList) list2).size() > 0) {
            Iterator it = ((ArrayList) this.LIZ).iterator();
            while (it.hasNext()) {
                ((BarcodeCallback) it.next()).possibleResultPoints(list);
            }
        }
    }

    public void startScan(Activity activity, BarcodeCallback barcodeCallback) {
        ((ArrayList) this.LIZ).add(barcodeCallback);
        C1775320wBr c1775320wBr = new C1775320wBr(activity);
        Activity activity2 = c1775320wBr.LIZ;
        if (c1775320wBr.LIZJ == null) {
            c1775320wBr.LIZJ = CaptureActivity.class;
        }
        Intent intent = new Intent(activity2, c1775320wBr.LIZJ);
        intent.setAction("com.google.zxing.client.android.SCAN");
        intent.addFlags(67108864);
        intent.addFlags(524288);
        for (Map.Entry entry : ((HashMap) c1775320wBr.LIZIZ).entrySet()) {
            String str = (String) entry.getKey();
            Object value = entry.getValue();
            if (value instanceof Integer) {
                intent.putExtra(str, (Integer) value);
            } else if (value instanceof Long) {
                intent.putExtra(str, (Long) value);
            } else if (value instanceof Boolean) {
                intent.putExtra(str, (Boolean) value);
            } else if (value instanceof Double) {
                intent.putExtra(str, (Double) value);
            } else if (value instanceof Float) {
                intent.putExtra(str, (Float) value);
            } else if (value instanceof Bundle) {
                intent.putExtra(str, (Bundle) value);
            } else {
                intent.putExtra(str, value.toString());
            }
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivityForResult(c1775320wBr.LIZ, intent, 49374);
    }
}
