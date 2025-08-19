package com.ss.android.ugc.aweme.profile.clonex;

import O.O;
import X.AbstractC19403210ot;
import X.C779870Ubm;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aha.util.Json;
import com.bytedance.keva.Keva;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.profile.center.EntryIds;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.ugc.aweme.Entry;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes33.dex */
public final class CloneXEntry extends AbstractC19403210ot {
    public static volatile CloneXEntry LJ;
    public C779870Ubm LIZJ;
    public String LIZLLL;

    public static CloneXEntry LJFF() {
        if (LJ == null) {
            synchronized (CloneXEntry.class) {
                if (LJ == null) {
                    LJ = new CloneXEntry();
                }
            }
        }
        return LJ;
    }

    @Override // com.ss.android.ugc.aweme.profile.center.IEntryItem
    public final int getId() {
        return EntryIds.CLONE_X.getValue();
    }

    @Override // com.ss.android.ugc.aweme.profile.center.AbsBaseEntryItem, com.ss.android.ugc.aweme.profile.center.IEntryItem
    public final void LIZIZ(Entry entryInfo, int i, User user) throws JSONException {
        String extraParam;
        Object obj;
        String str;
        JSONObject jSONObjectString2JSONObject;
        Intrinsics.checkNotNullParameter(entryInfo, "entryInfo");
        super.LIZIZ(entryInfo, i, user);
        try {
            Entry entryLIZLLL = LIZLLL();
            if (entryLIZLLL != null) {
                extraParam = entryLIZLLL.getExtraParam();
            } else {
                extraParam = null;
            }
            if (extraParam == null || (jSONObjectString2JSONObject = Json.INSTANCE.string2JSONObject(extraParam)) == null || !jSONObjectString2JSONObject.has("card_data")) {
                obj = null;
            } else {
                obj = jSONObjectString2JSONObject.get("card_data");
            }
            if ((obj instanceof String) && (str = (String) obj) != null) {
                this.LIZJ = (C779870Ubm) new Gson().fromJson(str, C779870Ubm.class);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pr.clo4.clo42", "biv", "java/lang/Exception", ProfileManager.VERSION);
            CrashlyticsWrapper.logException(e);
        }
        C779870Ubm c779870Ubm = this.LIZJ;
        if (c779870Ubm == null) {
            this.LIZLLL = null;
            return;
        }
        String strLIZ = c779870Ubm.LIZ();
        if (strLIZ == null || strLIZ.length() == 0) {
            return;
        }
        Keva repo = Keva.getRepo(O.C("clonex_profile_act_", AccountProxyService.userService().getCurUserId()));
        String string = repo.getString("clonex_profile_act_id", "");
        this.LIZLLL = string;
        if (!Intrinsics.areEqual(string, c779870Ubm.LIZ())) {
            String strLIZ2 = c779870Ubm.LIZ();
            this.LIZLLL = strLIZ2;
            repo.storeString("clonex_profile_act_id", strLIZ2);
        }
        if (repo.getInt(this.LIZLLL, 0) != 0) {
            return;
        }
        repo.storeInt(this.LIZLLL, 1);
    }
}
