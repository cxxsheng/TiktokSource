package com.ss.android.ugc.aweme.profile.cardentry;

import X.AbstractC19403210ot;
import X.C11AB;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aha.util.Json;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.profile.center.EntryIds;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.profile.panda.LiveDynamicViewModel;
import com.ss.ugc.aweme.Entry;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes33.dex */
public final class LiveDynamicEntry extends AbstractC19403210ot {
    public static volatile LiveDynamicEntry LIZLLL;
    public LiveDynamicViewModel LIZJ;

    public static LiveDynamicEntry LJFF() {
        if (LIZLLL == null) {
            synchronized (LiveDynamicEntry.class) {
                if (LIZLLL == null) {
                    LIZLLL = new LiveDynamicEntry();
                }
            }
        }
        return LIZLLL;
    }

    @Override // com.ss.android.ugc.aweme.profile.center.IEntryItem
    public final int getId() {
        return EntryIds.LIVE_DYNAMIC.getValue();
    }

    @Override // com.ss.android.ugc.aweme.profile.center.AbsBaseEntryItem, com.ss.android.ugc.aweme.profile.center.IEntryItem
    public final void LIZIZ(Entry entryInfo, int i, User user) {
        boolean z;
        int i2;
        Integer numLJI;
        int iIntValue;
        Integer numLJII;
        int iIntValue2;
        Integer numLJIIIIZZ;
        boolean z2;
        Integer numLJI2;
        Intrinsics.checkNotNullParameter(entryInfo, "entryInfo");
        super.LIZIZ(entryInfo, i, user);
        LiveDynamicViewModel liveDynamicViewModel = new LiveDynamicViewModel();
        liveDynamicViewModel.LJIILIIL = true;
        liveDynamicViewModel.LJIIIIZZ = "personal_homepage";
        liveDynamicViewModel.LJIIIZ = "personal_center";
        liveDynamicViewModel.LJIIJ = "click";
        liveDynamicViewModel.LJIIJJI = user;
        this.LIZJ = liveDynamicViewModel;
        try {
            JSONObject jSONObjectString2JSONObject = Json.INSTANCE.string2JSONObject(entryInfo.getExtraParam());
            if (jSONObjectString2JSONObject == null || !jSONObjectString2JSONObject.has("card_data")) {
                z = false;
            } else {
                z = true;
            }
            Unit unit = null;
            if (z) {
                try {
                    String string = JSONObjectProtectorUtils.getString(jSONObjectString2JSONObject, "card_data");
                    if (string != null) {
                        C11AB c11ab = (C11AB) new Gson().fromJson(string, C11AB.class);
                        LiveDynamicViewModel liveDynamicViewModel2 = this.LIZJ;
                        if (liveDynamicViewModel2 != null) {
                            liveDynamicViewModel2.LJ = c11ab;
                            if (c11ab != null && (numLJI2 = c11ab.LJI()) != null && numLJI2.equals(1)) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            liveDynamicViewModel2.LIZIZ = z2;
                        }
                        LiveDynamicViewModel liveDynamicViewModel3 = this.LIZJ;
                        if (liveDynamicViewModel3 != null) {
                            if (c11ab != null && (numLJIIIIZZ = c11ab.LJIIIIZZ()) != null) {
                                iIntValue2 = numLJIIIIZZ.intValue();
                            } else {
                                iIntValue2 = 0;
                            }
                            liveDynamicViewModel3.LIZJ = iIntValue2;
                        }
                        LiveDynamicViewModel liveDynamicViewModel4 = this.LIZJ;
                        if (liveDynamicViewModel4 != null) {
                            if (c11ab != null && (numLJII = c11ab.LJII()) != null) {
                                iIntValue = numLJII.intValue();
                            } else {
                                iIntValue = 0;
                            }
                            liveDynamicViewModel4.LIZLLL = iIntValue;
                        }
                        LiveDynamicViewModel liveDynamicViewModel5 = this.LIZJ;
                        if (liveDynamicViewModel5 != null) {
                            if (c11ab != null && (numLJI = c11ab.LJI()) != null && numLJI.equals(1)) {
                                i2 = 1;
                            } else {
                                i2 = 0;
                            }
                            liveDynamicViewModel5.LJIIL = i2 ^ 1;
                        }
                        unit = Unit.INSTANCE;
                    }
                } catch (JSONException e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pr.car1.liv296", "gcardstr", "org/json/JSONException", ProfileManager.VERSION);
                    CrashlyticsWrapper.log("LiveDynamicEntry", "getString from card_data error");
                }
            }
            Result.m1866constructorimpl(unit);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.pr.car1.liv296", "invmod", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
        LiveDynamicViewModel liveDynamicViewModel6 = this.LIZJ;
        if (liveDynamicViewModel6 != null) {
            liveDynamicViewModel6.LJIIL = 0;
        }
    }
}
