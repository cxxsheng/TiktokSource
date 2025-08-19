package com.bytedance.frameworks.baselib.network.http.ok3.impl.urldispatcher;

import X.AbstractC1878890ysu;
import X.C02PR;
import android.net.Uri;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.Logger;
import com.bytedance.frameworks.baselib.network.http.ok3.impl.urldispatcher.BaseDispatchAction;
import com.bytedance.frameworks.baselib.network.http.ok3.impl.urldispatcher.DispatchStrategy;
import com.bytedance.frameworks.baselib.network.http.util.UrlUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.client.Header;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Random;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes32.dex */
public abstract class BaseDispatchAction {
    public long LJII;
    public long LJIIIIZZ;
    public int LJIIIZ;
    public long LJIIJ;
    public String LJIIJJI;
    public int LJIIL;
    public final List<String> LIZ = new ArrayList();
    public final List<String> LIZIZ = new ArrayList();
    public final List<String> LIZJ = new ArrayList();
    public final List<String> LIZLLL = new ArrayList();
    public final List<String> LJ = new ArrayList();
    public final List<String> LJFF = new ArrayList();
    public final List<String> LJI = new ArrayList();
    public List<String> LJIILIIL = new ArrayList();

    public enum DispatchResultEnum {
        DISPATCH_NONE,
        DISPATCH_HIT,
        DISPATCH_DROP,
        DISPATCH_DELAY
    }

    public abstract boolean LIZIZ(long j, String str, JSONObject jSONObject);

    public final boolean LIZJ() {
        long j = this.LJII;
        if (j == 0 && this.LJIIIIZZ == 0) {
            return true;
        }
        if (j != -1 && this.LJIIIIZZ != -1) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (jCurrentTimeMillis > this.LJII && jCurrentTimeMillis < this.LJIIIIZZ) {
                return true;
            }
            Logger.debug();
        }
        return false;
    }

    public final void LJ(JSONObject jSONObject) {
        LJFF(jSONObject, "host_group", this.LIZ, false);
        LJFF(jSONObject, "equal_group", this.LIZIZ, false);
        LJFF(jSONObject, "prefixes_group", this.LIZJ, false);
        LJFF(jSONObject, "contain_group", this.LIZLLL, false);
        LJFF(jSONObject, "pattern_group", this.LJ, true);
        LJFF(jSONObject, "url_group", this.LJFF, true);
        LJFF(jSONObject, "path_contain", this.LJI, false);
    }

    public final boolean LIZLLL(Uri uri) {
        if (!((ArrayList) this.LIZ).isEmpty()) {
            Iterator it = ((ArrayList) this.LIZ).iterator();
            while (it.hasNext()) {
                if (UrlUtils.matchPattern(uri.getHost(), (String) it.next())) {
                }
            }
            Logger.debug();
            return false;
        }
        String path = uri.getPath();
        if (TextUtils.isEmpty(path)) {
            return false;
        }
        if (!((ArrayList) this.LIZIZ).isEmpty()) {
            Iterator it2 = ((ArrayList) this.LIZIZ).iterator();
            while (it2.hasNext()) {
                if (path.equals(it2.next())) {
                    Logger.debug();
                    return true;
                }
            }
        }
        if (!((ArrayList) this.LIZJ).isEmpty()) {
            Iterator it3 = ((ArrayList) this.LIZJ).iterator();
            while (it3.hasNext()) {
                if (path.startsWith((String) it3.next())) {
                    Logger.debug();
                    return true;
                }
            }
        }
        if (!((ArrayList) this.LIZLLL).isEmpty()) {
            Iterator it4 = ((ArrayList) this.LIZLLL).iterator();
            while (it4.hasNext()) {
                if (path.contains((String) it4.next())) {
                    Logger.debug();
                    return true;
                }
            }
        }
        if (!((ArrayList) this.LJ).isEmpty()) {
            Iterator it5 = ((ArrayList) this.LJ).iterator();
            while (it5.hasNext()) {
                if (path.matches((String) it5.next())) {
                    Logger.debug();
                    return true;
                }
            }
        }
        if (!((ArrayList) this.LJFF).isEmpty()) {
            if (!((ArrayList) this.LJI).isEmpty()) {
                Iterator it6 = ((ArrayList) this.LJI).iterator();
                while (it6.hasNext()) {
                    if (path.contains((String) it6.next())) {
                    }
                }
                return false;
            }
            Iterator it7 = ((ArrayList) this.LJFF).iterator();
            while (it7.hasNext()) {
                if (uri.toString().matches((String) it7.next())) {
                    Logger.debug();
                    return true;
                }
            }
        }
        return false;
    }

    public static void LJFF(JSONObject jSONObject, String str, List list, boolean z) {
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray(str);
        if (jSONArrayOptJSONArray != null) {
            for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                String strOptString = jSONArrayOptJSONArray.optString(i);
                if (!TextUtils.isEmpty(strOptString)) {
                    if (z) {
                        if (!TextUtils.isEmpty(strOptString)) {
                            try {
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile(strOptString);
                                ((ArrayList) list).add(strOptString);
                            } catch (Throwable th) {
                                CatcherTrace.reportThrowable(th, "c.b.fr.bas.n.ht.ok3.im.urldispatcher.BaseDispatchAction", "isPatternStringValid", "java/lang/Throwable", ProfileManager.VERSION);
                            }
                        }
                    } else {
                        ((ArrayList) list).add(strOptString);
                    }
                }
            }
        }
    }

    public static BaseDispatchAction LIZ(String str, JSONObject jSONObject, int i, long j, long j2, long j3, String str2, long j4, List<String> list, int i2) {
        BaseDispatchAction c02pr;
        if (str.equals("tc")) {
            c02pr = new AbstractC1878890ysu() { // from class: X.0yw1
                public String LJIILL;
                public String LJIILLIIL;
                public String LJIIZILJ;
                public String LJIJ;
                public String LJIJI;
                public boolean LJIJJ;
                public int LJIJJLI = -555;
                public int LJIL = 100;
                public boolean LJJ;

                @Override // X.AbstractC1878890ysu
                public final int LJII() {
                    return -1;
                }

                @Override // X.AbstractC1878890ysu
                public final int LJIIIIZZ() {
                    return this.LJIJJLI;
                }

                @Override // X.AbstractC1878890ysu
                public final boolean LJIIIZ(JSONObject jSONObject2, List list2) {
                    boolean z;
                    LJ(jSONObject2);
                    this.LJIIJJI = jSONObject2.optString("service_name");
                    this.LJIILL = jSONObject2.optString("scheme_replace");
                    this.LJIILLIIL = jSONObject2.optString("host_replace");
                    this.LJIIZILJ = jSONObject2.optString("path_replace");
                    String strOptString = jSONObject2.optString("replace");
                    this.LJIJI = strOptString;
                    if (!TextUtils.isEmpty(strOptString)) {
                        String strOptString2 = jSONObject2.optString("regex");
                        if (!TextUtils.isEmpty(strOptString2)) {
                            try {
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile(strOptString2);
                                this.LJIJ = strOptString2;
                            } catch (Throwable th) {
                                CatcherTrace.reportThrowable(th, "c.b.fr.bas.n.ht.ok3.im.urldispatcher.BaseDispatchAction", "isPatternStringValid", "java/lang/Throwable", ProfileManager.VERSION);
                            }
                        }
                        this.LJJ = true;
                        return true;
                    }
                    if (jSONObject2.optInt("drop") == 1) {
                        z = true;
                    } else {
                        z = false;
                    }
                    this.LJIJJ = z;
                    int iOptInt = jSONObject2.optInt("drop_code", -1);
                    if (iOptInt == -555 || (iOptInt >= -5559 && iOptInt <= -5551)) {
                        this.LJIJJLI = iOptInt;
                    }
                    int iOptInt2 = jSONObject2.optInt("possibility", 100);
                    if (iOptInt2 >= 0 && iOptInt2 <= 100) {
                        this.LJIL = iOptInt2;
                    }
                    if ((((ArrayList) this.LIZIZ).isEmpty() && ((ArrayList) this.LIZJ).isEmpty() && ((ArrayList) this.LIZLLL).isEmpty() && ((ArrayList) this.LJ).isEmpty() && ((ArrayList) this.LJFF).isEmpty()) || (!this.LJIJJ && this.LJIILL.isEmpty() && this.LJIILLIIL.isEmpty() && this.LJIIZILJ.isEmpty() && this.LJIJI.isEmpty())) {
                        this.LJJ = true;
                    }
                    ((ArrayList) list2).set(0, Boolean.FALSE);
                    return true;
                }

                @Override // X.AbstractC1878890ysu
                public final BaseDispatchAction.DispatchResultEnum LJI(C1894720zIR c1894720zIR, String str3, List<String> list2) {
                    Logger.debug();
                    Uri uri = Uri.parse(str3);
                    if (!this.LJJ && LIZLLL(uri)) {
                        ArrayList arrayList = (ArrayList) list2;
                        arrayList.set(0, str3);
                        if (this.LJIJJ) {
                            Logger.debug();
                            int i3 = this.LJIL;
                            if (i3 < 100) {
                                if (i3 > 0) {
                                    if (new Random().nextInt(100) >= this.LJIL) {
                                        Logger.debug();
                                    }
                                }
                                return BaseDispatchAction.DispatchResultEnum.DISPATCH_NONE;
                            }
                            arrayList.set(0, "");
                            return BaseDispatchAction.DispatchResultEnum.DISPATCH_DROP;
                        }
                        if (this.LJIILLIIL.isEmpty() && this.LJIILL.isEmpty() && this.LJIIZILJ.isEmpty()) {
                            if (!TextUtils.isEmpty(this.LJIJI) && !TextUtils.isEmpty(this.LJIJ)) {
                                arrayList.set(0, str3.replaceAll(this.LJIJ, this.LJIJI));
                                return BaseDispatchAction.DispatchResultEnum.DISPATCH_HIT;
                            }
                            return BaseDispatchAction.DispatchResultEnum.DISPATCH_NONE;
                        }
                        if (uri.getScheme() != null) {
                            String scheme = uri.getScheme();
                            String str4 = this.LJIILL;
                            if (!TextUtils.isEmpty(str4) && (scheme.equals(str4) || (((scheme.equals("http") || scheme.equals("https")) && (str4.equals("http") || str4.equals("https"))) || ((scheme.equals("ws") || scheme.equals("wss")) && (str4.equals("ws") || str4.equals("wss")))))) {
                                str3 = str3.replaceFirst(uri.getScheme(), this.LJIILL);
                            }
                        }
                        if (uri.getHost() != null && !TextUtils.isEmpty(this.LJIILLIIL)) {
                            str3 = str3.replaceFirst(uri.getHost(), this.LJIILLIIL);
                        }
                        if (uri.getPath() != null && !TextUtils.isEmpty(this.LJIIZILJ)) {
                            str3 = str3.replaceFirst(uri.getPath(), this.LJIIZILJ);
                        }
                        arrayList.set(0, str3);
                        return BaseDispatchAction.DispatchResultEnum.DISPATCH_HIT;
                    }
                    ((ArrayList) list2).set(0, str3);
                    return BaseDispatchAction.DispatchResultEnum.DISPATCH_NONE;
                }
            };
        } else {
            c02pr = null;
        }
        if (str.equals("dispatch")) {
            c02pr = new AbstractC1878890ysu() { // from class: X.0yst
                public DispatchStrategy LJIILL;

                @Override // X.AbstractC1878890ysu
                public final int LJII() {
                    return this.LJIILL.LIZ.ordinal();
                }

                @Override // X.AbstractC1878890ysu
                public final boolean LJIIIZ(JSONObject jSONObject2, List list2) {
                    DispatchStrategy dispatchStrategy;
                    LJ(jSONObject2);
                    String strOptString = jSONObject2.optString("service_name");
                    if (!TextUtils.isEmpty(strOptString)) {
                        this.LJIIJJI = strOptString;
                    }
                    int iOptInt = jSONObject2.optInt("dispatch_strategy", 0);
                    JSONObject jSONObjectOptJSONObject = jSONObject2.optJSONObject("strategy_info");
                    if (iOptInt >= 0 && iOptInt <= 6) {
                        int i3 = C1878860ysr.LIZ[DispatchStrategy.DispatchStrategyType.values()[iOptInt].ordinal()];
                        if (i3 != 1) {
                            if (i3 != 2) {
                                Logger.debug();
                                dispatchStrategy = new DispatchStrategy() { // from class: X.0ysq
                                    @Override // com.bytedance.frameworks.baselib.network.http.ok3.impl.urldispatcher.DispatchStrategy
                                    public final void LIZ(C1894720zIR c1894720zIR) {
                                    }

                                    @Override // com.bytedance.frameworks.baselib.network.http.ok3.impl.urldispatcher.DispatchStrategy
                                    public final void LIZJ() {
                                    }

                                    {
                                        DispatchStrategy.DispatchStrategyType dispatchStrategyType = DispatchStrategy.DispatchStrategyType.UNKNOWN_DISPATCH_STRATEGY;
                                    }

                                    @Override // com.bytedance.frameworks.baselib.network.http.ok3.impl.urldispatcher.DispatchStrategy
                                    public final String LIZIZ(Uri uri) {
                                        return uri.toString();
                                    }
                                };
                            } else {
                                dispatchStrategy = new DispatchStrategy(jSONObjectOptJSONObject) { // from class: X.0ysp
                                    public final Map<String, String> LIZJ;

                                    @Override // com.bytedance.frameworks.baselib.network.http.ok3.impl.urldispatcher.DispatchStrategy
                                    public final void LIZJ() {
                                    }

                                    @Override // com.bytedance.frameworks.baselib.network.http.ok3.impl.urldispatcher.DispatchStrategy
                                    public final String LIZIZ(Uri uri) {
                                        return uri.toString();
                                    }

                                    {
                                        super(DispatchStrategy.DispatchStrategyType.REQUEST_HEADER_DISPATCH_STRATEGY);
                                        this.LIZJ = new HashMap();
                                        if (jSONObjectOptJSONObject == null) {
                                            return;
                                        }
                                        Iterator<String> itKeys = jSONObjectOptJSONObject.keys();
                                        while (itKeys.hasNext()) {
                                            String next = itKeys.next();
                                            String strOptString2 = jSONObjectOptJSONObject.optString(next);
                                            if (!TextUtils.isEmpty(next) && !TextUtils.isEmpty(strOptString2)) {
                                                this.LIZJ.put(next, strOptString2);
                                            }
                                        }
                                    }

                                    @Override // com.bytedance.frameworks.baselib.network.http.ok3.impl.urldispatcher.DispatchStrategy
                                    public final void LIZ(C1894720zIR c1894720zIR) {
                                        if (c1894720zIR.LIZLLL != null) {
                                            for (Map.Entry entry : ((HashMap) this.LIZJ).entrySet()) {
                                                c1894720zIR.LIZLLL.add(new Header((String) entry.getKey(), (String) entry.getValue()));
                                            }
                                        }
                                    }
                                };
                            }
                        } else {
                            dispatchStrategy = new DispatchStrategy(jSONObjectOptJSONObject) { // from class: X.0yss
                                public final Map<String, String> LIZJ;

                                @Override // com.bytedance.frameworks.baselib.network.http.ok3.impl.urldispatcher.DispatchStrategy
                                public final void LIZ(C1894720zIR c1894720zIR) {
                                }

                                @Override // com.bytedance.frameworks.baselib.network.http.ok3.impl.urldispatcher.DispatchStrategy
                                public final void LIZJ() {
                                }

                                @Override // com.bytedance.frameworks.baselib.network.http.ok3.impl.urldispatcher.DispatchStrategy
                                public final String LIZIZ(Uri uri) {
                                    String host = uri.getHost();
                                    String string = uri.toString();
                                    String str3 = (String) ((HashMap) this.LIZJ).get(host);
                                    if (!TextUtils.isEmpty(str3)) {
                                        Logger.debug();
                                        return string.replaceFirst(host, str3);
                                    }
                                    return string;
                                }

                                {
                                    super(DispatchStrategy.DispatchStrategyType.STATIC_DISPATCH_STRATEGY);
                                    this.LIZJ = new HashMap();
                                    if (jSONObjectOptJSONObject == null) {
                                        return;
                                    }
                                    Iterator<String> itKeys = jSONObjectOptJSONObject.keys();
                                    while (itKeys.hasNext()) {
                                        String next = itKeys.next();
                                        String strOptString2 = jSONObjectOptJSONObject.optString(next);
                                        if (!TextUtils.isEmpty(next) && !TextUtils.isEmpty(strOptString2)) {
                                            this.LIZJ.put(next, strOptString2);
                                        }
                                    }
                                }
                            };
                        }
                        this.LJIILL = dispatchStrategy;
                        dispatchStrategy.LIZJ();
                        ((ArrayList) list2).set(0, Boolean.FALSE);
                        return true;
                    }
                    this.LJIILL = null;
                    return false;
                }

                @Override // X.AbstractC1878890ysu
                public final BaseDispatchAction.DispatchResultEnum LJI(C1894720zIR c1894720zIR, String str3, List<String> list2) {
                    DispatchStrategy dispatchStrategy;
                    Logger.debug();
                    BaseDispatchAction.DispatchResultEnum dispatchResultEnum = BaseDispatchAction.DispatchResultEnum.DISPATCH_NONE;
                    Uri uri = Uri.parse(str3);
                    if (uri.getHost() != null && LIZLLL(uri) && (dispatchStrategy = this.LJIILL) != null) {
                        dispatchResultEnum = BaseDispatchAction.DispatchResultEnum.DISPATCH_HIT;
                        if (dispatchStrategy.LIZ == DispatchStrategy.DispatchStrategyType.REQUEST_HEADER_DISPATCH_STRATEGY) {
                            dispatchStrategy.LIZ(c1894720zIR);
                            ((ArrayList) list2).set(0, str3);
                            return dispatchResultEnum;
                        }
                        String strLIZIZ = dispatchStrategy.LIZIZ(uri);
                        if (!str3.equals(strLIZIZ)) {
                            ((ArrayList) list2).set(0, strLIZIZ);
                        } else {
                            ((ArrayList) list2).set(0, str3);
                            return dispatchResultEnum;
                        }
                    }
                    return dispatchResultEnum;
                }
            };
        }
        if (str.equals("delay")) {
            c02pr = new C02PR();
        } else if (c02pr == null) {
            return null;
        }
        c02pr.LJIIIZ = i;
        c02pr.LJII = j;
        c02pr.LJIIIIZZ = j2;
        c02pr.LJIIJ = j3;
        c02pr.LJIILIIL = list;
        if (i2 < 0) {
            c02pr.LJIIL = UserPublishActiveness.INVALID_VALUE;
        } else {
            c02pr.LJIIL = i2;
        }
        if (!c02pr.LIZIZ(j4, str2, jSONObject)) {
            return null;
        }
        return c02pr;
    }
}
