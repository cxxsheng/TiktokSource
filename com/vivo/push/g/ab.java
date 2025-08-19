package com.vivo.push.g;

import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONException;

/* loaded from: classes43.dex */
public final class ab extends aa {
    public CallbackRunnable _d_p;

    public ab(com.vivo.push.v vVar) {
        super(vVar);
    }

    @Override // com.vivo.push.s
    public final void a(com.vivo.push.v vVar) throws JSONException {
        com.vivo.push.b.t tVar = (com.vivo.push.b.t) vVar;
        ArrayList<String> arrayListD = tVar.d();
        List<String> listE = tVar.e();
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = new ArrayList();
        int i = tVar.i();
        com.vivo.push.util.t.c("OnSetTagsTask", "doTask,删除成功的标签 = " + arrayListD + " 删除失败的= " + listE + " 错误码= " + i);
        String strH = tVar.h();
        if (arrayListD != null) {
            Iterator<String> it = arrayListD.iterator();
            while (it.hasNext()) {
                String next = it.next();
                if (next.startsWith("ali/")) {
                    arrayList2.add(next.replace("ali/", ""));
                } else if (next.startsWith("tag/")) {
                    arrayList.add(next.replace("tag/", ""));
                }
            }
        }
        if (listE != null) {
            for (String str : listE) {
                if (str.startsWith("ali/")) {
                    arrayList4.add(str.replace("ali/", ""));
                } else if (str.startsWith("tag/")) {
                    arrayList3.add(str.replace("tag/", ""));
                }
            }
        }
        if (arrayList.size() > 0 || arrayList3.size() > 0) {
            com.vivo.push.util.t.c("OnSetTagsTask", "doTask1,订阅成功的标签 = " + arrayList + " 订阅失败的标签= " + arrayList3 + " 错误码= " + i);
            if (arrayList.size() > 0) {
                com.vivo.push.m.a();
                com.vivo.push.m.a(arrayList);
            }
            com.vivo.push.m.a().a(tVar.h(), i);
            com.vivo.push.t.b(new ac(this, i, arrayList, arrayList3, strH));
        }
        if (arrayList2.size() > 0 || arrayList4.size() > 0) {
            com.vivo.push.util.t.c("OnSetTagsTask", "doTask1,订阅成功的别名 = " + arrayList + " 订阅失败的别名= " + arrayList3 + " 错误码= " + i);
            if (arrayList2.size() > 0) {
                com.vivo.push.m.a().a((String) arrayList2.get(0));
            }
            com.vivo.push.m.a().a(tVar.h(), i);
            com.vivo.push.t.b(new ad(this, i, arrayList2, arrayList4, strH));
        }
    }
}
