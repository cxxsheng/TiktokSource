package com.hihonor.push.sdk;

import android.content.ContentValues;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import com.GlobalProxyLancet;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Callable;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class p0 implements Callable<List<HonorPushDataMsg>> {
    public final Context a;

    @Override // java.util.concurrent.Callable
    public List<HonorPushDataMsg> call() throws JSONException {
        ArrayList parcelableArrayList;
        Bundle bundle = new Bundle();
        bundle.putString("pkg_name", this.a.getPackageName());
        Bundle bundleCom_bytedance_alliance_lancet_AllianceProcessIsolateLancet_call = GlobalProxyLancet.com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_call(this.a.getContentResolver(), Uri.parse("content://com.hihonor.android.pushagent.provider.MessageBoxProvider/"), "query_unread_msg", "", bundle);
        ArrayList arrayList = new ArrayList();
        if (bundleCom_bytedance_alliance_lancet_AllianceProcessIsolateLancet_call != null && (parcelableArrayList = bundleCom_bytedance_alliance_lancet_AllianceProcessIsolateLancet_call.getParcelableArrayList("messages")) != null) {
            Iterator it = parcelableArrayList.iterator();
            while (it.hasNext()) {
                ContentValues contentValues = (ContentValues) it.next();
                JSONObject jSONObject = new JSONObject();
                for (String str : contentValues.keySet()) {
                    jSONObject.put(str, contentValues.get(str));
                }
                HonorPushDataMsg honorPushDataMsg = new HonorPushDataMsg();
                honorPushDataMsg.setData(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
                honorPushDataMsg.setType(1);
                arrayList.add(honorPushDataMsg);
            }
        }
        return arrayList;
    }

    public p0(Context context) {
        this.a = context;
    }
}
