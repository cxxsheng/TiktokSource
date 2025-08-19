package com.bytedance.gamecp.cloudgame_impl.model;

import X.C1921450zzY;
import X.C1921680zzv;
import X.C197347123a;
import X.InterfaceC197361123o;
import com.bytedance.android.gamecp.base.core.service.depend.GameOrientation;
import com.bytedance.gamecp.cloudgame_impl.api.LoginType;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS870S0100000_39;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public final class CloudGameStartParam implements InterfaceC197361123o {
    public static final /* synthetic */ int LJJLIIIIJ = 0;
    public String LIZ;
    public String LJ;
    public String LJFF;
    public String LJI;
    public Map<String, Object> LJII;
    public Map<String, Object> LJIIIIZZ;
    public Map<String, String> LJIIIZ;
    public String LJIIJ;
    public boolean LJIIJJI;
    public String LJIILIIL;
    public String LJIILJJIL;
    public String LJIILL;
    public int LJIJI;
    public String LJIJJLI;
    public JSONObject LJIL;
    public String LJJI;
    public String LJJIFFI;
    public String LJJII;
    public Integer LJJIII;
    public String LJJIIJ;
    public String LJJIIJZLJL;
    public String LJJIIZ;
    public String LJJIIZI;
    public String LJJIJ;
    public String LJJIJIIJI;
    public JSONObject LJJIJIIJIL;
    public Integer LJJIJIL;
    public LoginType LJJIJL;
    public String LJJIL;
    public String LJJJIL;
    public String LJJJJ;
    public String LJJJJI;
    public String LJJJJIZL;
    public Integer LJJJJJ;
    public Integer LJJJJJL;
    public Integer LJJJJL;
    public Integer LJJJJLI;
    public String LJJJJLL;
    public String LJJJJZ;
    public String LJJJJZI;
    public String LJJJLIIL;
    public XPlaySyncState LJJJLZIJ;
    public String LJJJZ;
    public JSONObject LJJLI;
    public String LIZIZ = "";
    public String LIZJ = "";
    public String LIZLLL = "";
    public GameOrientation LJIIL = GameOrientation.LANDSCAPE;
    public String LJIILLIIL = "";
    public int LJIIZILJ = 2;
    public int LJIJ = 4;
    public String LJIJJ = "";
    public String LJJ = "";
    public Integer LJJIJLIJ = 1;
    public Boolean LJJIZ = Boolean.FALSE;
    public Integer LJJJ = 0;
    public Integer LJJJI = -1;
    public Integer LJJJLL = 0;
    public boolean LJJL = true;

    public final String LIZ() {
        String strOptString;
        JSONObject jSONObject = this.LJIL;
        if (jSONObject == null || (strOptString = jSONObject.optString("map_id")) == null) {
            return "";
        }
        return strOptString;
    }

    public final boolean LIZJ() {
        Integer num = this.LJJIJIL;
        if (num != null && num.intValue() == 1) {
            return true;
        }
        return false;
    }

    public final boolean LIZIZ() {
        boolean z;
        boolean z2;
        if (LIZJ() && C1921680zzv.LIZ.getValue().booleanValue()) {
            z = true;
        } else {
            z = false;
        }
        if (this.LJJJLZIJ != null) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z || z2) {
            return true;
        }
        return false;
    }

    public final boolean LIZLLL() {
        ALambdaS870S0100000_39 aLambdaS870S0100000_39 = new ALambdaS870S0100000_39(this, 258);
        if (LIZJ() && C1921450zzY.LIZ.getValue().booleanValue() && ((Boolean) aLambdaS870S0100000_39.invoke()).booleanValue()) {
            return true;
        }
        return false;
    }

    public final void LJFF(boolean z) {
        if (z) {
            if (this.LJIIIZ == null) {
                this.LJIIIZ = new LinkedHashMap();
            }
            Map<String, String> map = this.LJIIIZ;
            if (map != null) {
                map.put("need_merge_user", "true");
                return;
            }
            return;
        }
        Map<String, String> map2 = this.LJIIIZ;
        if (map2 == null) {
            return;
        }
        map2.remove("need_merge_user");
    }

    public final void LJ(Object vay, String key) {
        Object value;
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(vay, "vay");
        Map<String, Object> map = this.LJIIIIZZ;
        if (map != null && map.containsKey(key)) {
            Map<String, Object> map2 = this.LJIIIIZZ;
            if (map2 != null) {
                value = MapsKt__MapsKt.getValue(map2, key);
            } else {
                value = null;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("extra2Game[");
            sb.append(key);
            sb.append("] will be replaced, old value: ");
            sb.append(value);
            sb.append(", new value ");
            sb.append(vay);
            C197347123a.LJ("CloudGameStartParam", StringBuilderCache.release(sb));
        }
        if (this.LJIIIIZZ == null) {
            this.LJIIIIZZ = new LinkedHashMap();
        }
        Map<String, Object> map3 = this.LJIIIIZZ;
        if (map3 != null) {
            map3.put(key, vay);
        }
    }
}
