package com.ss.android.ugc.aweme.im.sdk.chatprofile.model;

import X.C1832910xgk;
import X.C1832960xgp;
import X.C397450FbQ;
import X.InterfaceC398820Fdd;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.google.gson.JsonObject;
import com.google.gson.annotations.SerializedName;
import com.google.gson.reflect.TypeToken;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class GroupSettingsMenuResponse extends BaseResponse implements InterfaceC398820Fdd {

    @SerializedName("data")
    public String a;
    public List<C1832960xgp> b;

    public final List<C1832960xgp> getMenuList() {
        if (this.b == null) {
            try {
                this.b = (List) new Gson().fromJson(this.a, new TypeToken<List<? extends C1832960xgp>>() { // from class: X.0llh
                }.getType());
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.sd.cha4.mo.gro44", "getMenuList", "java/lang/Throwable", ProfileManager.VERSION);
                IMLog.e(th);
            }
        }
        return this.b;
    }

    public final String LJJLIIJ() {
        List<C1832960xgp> menuList = getMenuList();
        JsonObject jsonObject = new JsonObject();
        if (menuList != null) {
            for (C1832960xgp c1832960xgp : menuList) {
                LJJLIIIJLJLI(c1832960xgp, jsonObject);
                List<C1832960xgp> listLIZJ = c1832960xgp.LIZJ();
                if (listLIZJ != null) {
                    Iterator<T> it = listLIZJ.iterator();
                    while (it.hasNext()) {
                        LJJLIIIJLJLI((C1832960xgp) it.next(), jsonObject);
                    }
                }
            }
        }
        String string = jsonObject.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    public final void setData(String str) {
        this.a = str;
    }

    /* JADX WARN: Removed duplicated region for block: B:62:0x00e3  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0102  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String LJJLIIIJLLLLLLLZ(android.content.Context r13) {
        /*
            Method dump skipped, instructions count: 303
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.sdk.chatprofile.model.GroupSettingsMenuResponse.LJJLIIIJLLLLLLLZ(android.content.Context):java.lang.String");
    }

    public static void LJJLIIIJLJLI(C1832960xgp c1832960xgp, JsonObject jsonObject) {
        String strLIZJ;
        String strLIZJ2 = null;
        if (Intrinsics.areEqual(c1832960xgp.LJII(), "multi_select")) {
            List<Pair<C1832960xgp, C397450FbQ>> listLIZIZ = C1832910xgk.LIZIZ(c1832960xgp);
            if (listLIZIZ != null) {
                Iterator it = ((ArrayList) listLIZIZ).iterator();
                while (it.hasNext()) {
                    Pair pair = (Pair) it.next();
                    C1832960xgp c1832960xgp2 = (C1832960xgp) pair.getFirst();
                    C397450FbQ c397450FbQ = (C397450FbQ) pair.getSecond();
                    String strLJ = c1832960xgp2.LJ();
                    if (c397450FbQ != null) {
                        strLIZJ = c397450FbQ.LIZJ();
                    } else {
                        strLIZJ = null;
                    }
                    jsonObject.addProperty(strLJ, strLIZJ);
                }
                return;
            }
            return;
        }
        String strLJ2 = c1832960xgp.LJ();
        C397450FbQ c397450FbQLIZ = C1832910xgk.LIZ(c1832960xgp);
        if (c397450FbQLIZ != null) {
            strLIZJ2 = c397450FbQLIZ.LIZJ();
        }
        jsonObject.addProperty(strLJ2, strLIZJ2);
    }
}
