package com.bytedance.sdk.account.bdplatform.model;

import X.C2360041HJv;
import X.C2360081HJz;
import java.util.ArrayList;
import java.util.Map;
import org.json.JSONObject;

/* loaded from: classes48.dex */
public class AuthInfoResponse extends C2360041HJv {
    public C2360081HJz alertScope;
    public String clientIcon;
    public String clientName;
    public Map<String, Map<String, Integer[][]>> customizedScopes;
    public ArrayList<String> scopes = new ArrayList<>();
    public JSONObject scope_dict = new JSONObject();
}
