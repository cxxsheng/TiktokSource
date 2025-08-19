package com.ss.android.ugc.aweme.poi;

import X.C01KH;
import X.C16IY;
import X.C16IZ;
import android.net.Uri;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.poi.service.IPoiLiveMobService;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes38.dex */
public final class PoiLiveLocalLifeServiceImpl implements IPoiLiveMobService {
    public static volatile PoiLiveLocalLifeServiceImpl LIZ;

    public static PoiLiveLocalLifeServiceImpl LIZIZ() {
        if (LIZ == null) {
            synchronized (PoiLiveLocalLifeServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new PoiLiveLocalLifeServiceImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.poi.service.IPoiLiveMobService
    public final Map<String, String> LIZ(String str, String str2) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        String strOptString;
        boolean z7;
        if (C01KH.LIZ()) {
            C16IZ.LIZ().LJIILIIL();
            return C16IY.LIZ.LJIJ(str, str2);
        }
        HashMap map = new HashMap();
        boolean z8 = false;
        if (str2 != null) {
            Uri uri = Uri.parse(str2);
            if (!uri.isOpaque()) {
                String queryParameter = uri.getQueryParameter("extra_params");
                if (queryParameter != null && queryParameter.length() != 0) {
                    z = false;
                } else {
                    z = true;
                }
                if (!z) {
                    try {
                        JSONObject jSONObject = new JSONObject(queryParameter);
                        String strOptString2 = jSONObject.optString("life_extra_info");
                        if (strOptString2 != null && strOptString2.length() != 0) {
                            z2 = false;
                        } else {
                            z2 = true;
                        }
                        String str3 = null;
                        if (!(!z2)) {
                            strOptString2 = null;
                        }
                        if (strOptString2 != null && (strOptString = new JSONObject(strOptString2).optString("life_share_ext")) != null) {
                            if (strOptString.length() > 0) {
                                z7 = true;
                            } else {
                                z7 = false;
                            }
                            if (!z7) {
                                strOptString = null;
                            }
                            if (strOptString != null) {
                                map.put("life_share_ext", strOptString);
                            }
                        }
                        String strOptString3 = jSONObject.optString("life_reflux_info");
                        if (strOptString3 != null && strOptString3.length() != 0) {
                            z3 = false;
                        } else {
                            z3 = true;
                        }
                        if (!(!z3)) {
                            strOptString3 = null;
                        }
                        if (strOptString3 != null) {
                            JSONObject jSONObject2 = new JSONObject(strOptString3);
                            String strOptString4 = jSONObject2.optString("play_id");
                            if (strOptString4 != null && strOptString4.length() != 0) {
                                z4 = false;
                            } else {
                                z4 = true;
                            }
                            if (!(!z4)) {
                                strOptString4 = null;
                            }
                            if (strOptString4 != null) {
                                map.put("play_id", strOptString4);
                            }
                            String strOptString5 = jSONObject2.optString("play_share_id");
                            if (strOptString5 != null && strOptString5.length() != 0) {
                                z5 = false;
                            } else {
                                z5 = true;
                            }
                            if (!(!z5)) {
                                strOptString5 = null;
                            }
                            if (strOptString5 != null) {
                                map.put("play_share_id", strOptString5);
                            }
                            String strOptString6 = jSONObject2.optString("anchor_id");
                            if (strOptString6 != null && strOptString6.length() != 0) {
                                z6 = false;
                            } else {
                                z6 = true;
                            }
                            if (!z6) {
                                str3 = strOptString6;
                            }
                            if (str3 != null) {
                                map.put("author_id", str3);
                            }
                        }
                    } catch (JSONException e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.p.poi103", "glivloclifshp", "org/json/JSONException", ProfileManager.VERSION);
                    }
                }
            }
        }
        if (str != null) {
            try {
                Uri uri2 = Uri.parse(str);
                if (!uri2.isOpaque()) {
                    String queryParameter2 = uri2.getQueryParameter("room_id");
                    if (queryParameter2 == null || queryParameter2.length() == 0) {
                        z8 = true;
                    }
                    if (!z8) {
                        map.put("room_id", queryParameter2);
                        return map;
                    }
                }
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.p.poi103", "glivloclifshp", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        return map;
    }
}
