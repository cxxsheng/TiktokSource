package com.ss.android.ugc.playerkit.session;

import X.C1387310m62;
import X.C13NO;
import X.C13OH;
import X.C13QW;
import X.C13ZN;
import X.C20044113Oa;
import X.C20044213Ob;
import X.C20044313Oc;
import X.C20101313eC;
import android.text.TextUtils;
import android.util.LruCache;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.player.sdk.model.ManualResolution;
import com.ss.android.ugc.playerkit.exp.PlayerSettingCenter;
import com.ss.android.ugc.playerkit.simapicommon.model.SelectBitrateRecord;
import com.ss.android.ugc.playerkit.simapicommon.model.SimAudioBitrate;
import com.ss.android.ugc.playerkit.simapicommon.model.SimBitRate;
import com.ss.android.ugc.playerkit.simapicommon.model.SimVideoExtra;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import org.json.JSONArray;

/* loaded from: classes36.dex */
public final class SessionManager {
    public static final SessionManager LJJIIZ = new SessionManager();
    public volatile Session LIZ;
    public final Queue<Session> LIZIZ = new LinkedList();
    public final LruCache<String, String> LIZJ = new LruCache<>(100);
    public final LruCache<String, C13NO> LIZLLL = new LruCache<>(100);
    public final LruCache<String, SimBitRate> LJ = new LruCache<>(100);
    public final LruCache<String, SimAudioBitrate> LJFF = new LruCache<>(100);
    public final LruCache<String, C13NO> LJI = new LruCache<>(100);
    public final LruCache<String, SimBitRate> LJII = new LruCache<>(100);
    public final LruCache<String, SimVideoExtra> LJIIIIZZ = new LruCache<>(20);
    public final LruCache<String, String> LJIIIZ = new LruCache<>(100);
    public final LruCache<String, Float> LJIIJ = new LruCache<>(20);
    public final LruCache<String, String> LJIIJJI = new LruCache<>(20);
    public final LruCache<String, List<C1387310m62>> LJIIL = new LruCache<>(100);
    public final LruCache<String, List<SimBitRate>> LJIILIIL = new LruCache<>(100);
    public final LruCache<String, String> LJIILJJIL = new LruCache<>(20);
    public final LruCache<String, String> LJIILL = new LruCache<>(20);
    public final LruCache<String, C13OH> LJIILLIIL = new LruCache<>(50);
    public final LruCache<String, Integer> LJIIZILJ = new LruCache<>(20);
    public final LruCache<String, List<SelectBitrateRecord>> LJIJ = new LruCache<>(100);
    public final LruCache<String, SimBitRate> LJIJI = new LruCache<>(100);
    public final LruCache<String, SimBitRate> LJIJJ = new LruCache<>(30);
    public final LruCache<String, String> LJIJJLI = new LruCache<>(100);
    public final LruCache<String, C20044213Ob> LJIL = new LruCache<>(100);
    public final LruCache<String, Float> LJJ = new LruCache<>(20);
    public final LruCache<String, Boolean> LJJI = new LruCache<>(100);
    public final LruCache<String, Boolean> LJJIFFI = new LruCache<>(100);
    public final LinkedHashMap<String, Integer> LJJII = new LinkedHashMap(10) { // from class: com.ss.android.ugc.playerkit.session.SessionManager.1
        @Override // java.util.LinkedHashMap
        public boolean removeEldestEntry(Map.Entry entry) {
            if (size() > 20) {
                return true;
            }
            return false;
        }
    };
    public final LruCache<String, C13ZN> LJJIII = new LruCache<>(10);
    public final List<C20044113Oa> LJJIIJ = new ArrayList();
    public ManualResolution LJJIIJZLJL = ManualResolution.Manual_Auto;

    public static SessionManager LJIIIIZZ() {
        return LJJIIZ;
    }

    public final synchronized Session LJI() {
        Session session;
        if (this.LIZ != null) {
            session = this.LIZ;
        } else {
            session = Session.DEFAULT;
        }
        return session;
    }

    public final synchronized void LJJIZ(ManualResolution manualResolution) {
        if (manualResolution == null) {
            this.LJJIIJZLJL = ManualResolution.Manual_Auto;
        } else {
            this.LJJIIJZLJL = manualResolution;
        }
    }

    public final synchronized List<SimBitRate> LIZLLL(String str) {
        if (!TextUtils.isEmpty(str)) {
            return this.LJIILIIL.get(str);
        }
        return null;
    }

    public final synchronized String LJII(String str) {
        String str2;
        if (!TextUtils.isEmpty(str)) {
            str2 = this.LJIJJLI.get(str);
        } else {
            str2 = "";
        }
        return str2;
    }

    public final C13ZN LJIIIZ(String str) {
        synchronized (this.LJJIII) {
            if (TextUtils.isEmpty(str)) {
                return null;
            }
            return this.LJJIII.get(str);
        }
    }

    public final synchronized String LJIIJ(String str) {
        if (!TextUtils.isEmpty(str)) {
            return this.LJIIIZ.get(str);
        }
        return null;
    }

    public final String LJIIJJI(String str) {
        C20044213Ob c20044213Ob;
        String str2;
        if (str == null || (c20044213Ob = this.LJIL.get(str)) == null || (str2 = c20044213Ob.LIZ) == null) {
            return "";
        }
        return str2;
    }

    public final synchronized SimBitRate LJIIL(String str) {
        if (!TextUtils.isEmpty(str)) {
            return this.LJII.get(str);
        }
        return null;
    }

    public final synchronized String LJIILIIL(String str) {
        if (!TextUtils.isEmpty(str)) {
            return this.LJIILL.get(str);
        }
        return null;
    }

    public final synchronized int LJIILL(String str) {
        int iIntValue = -1;
        if (TextUtils.isEmpty(str)) {
            return -1;
        }
        Integer num = this.LJIIZILJ.get(str);
        if (num != null) {
            iIntValue = num.intValue();
        }
        return iIntValue;
    }

    public final synchronized C13NO LJIILLIIL(String str) {
        if (!TextUtils.isEmpty(str)) {
            return this.LIZLLL.get(str);
        }
        return null;
    }

    public final synchronized SimAudioBitrate LJIIZILJ(String str) {
        if (!TextUtils.isEmpty(str)) {
            return this.LJFF.get(str);
        }
        return null;
    }

    public final synchronized String LJIJ(String str) {
        if (!TextUtils.isEmpty(str)) {
            return this.LJIIJJI.get(str);
        }
        return "cache-null";
    }

    public final synchronized void LJJIJIIJIL(String str) {
        if (!TextUtils.isEmpty(str)) {
            this.LJIILIIL.remove(str);
        }
    }

    public final synchronized void LJJIJIL(String str) {
        if (!TextUtils.isEmpty(str)) {
            this.LJIIIZ.remove(str);
        }
    }

    public final synchronized void LJJIJL(String str) {
        if (!TextUtils.isEmpty(str)) {
            this.LJIJ.remove(str);
        }
    }

    public final synchronized void LJJIJLIJ(String str) {
        this.LIZ = LIZJ(str);
        if (this.LIZ == null) {
            this.LIZ = LIZ(str);
        }
    }

    public final synchronized Session LIZ(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        Session sessionInstance = Session.instance();
        sessionInstance.key = str;
        sessionInstance.uri = str;
        if (((LinkedList) this.LIZIZ).size() + 1 > 30) {
            ((LinkedList) this.LIZIZ).poll();
        }
        ((LinkedList) this.LIZIZ).offer(sessionInstance);
        return sessionInstance;
    }

    public final synchronized Session LIZJ(String str) {
        if (!TextUtils.isEmpty(str)) {
            Session[] sessionArr = (Session[]) ((LinkedList) this.LIZIZ).toArray(new Session[0]);
            for (int length = sessionArr.length - 1; length >= 0; length--) {
                if (str.equals(sessionArr[length].key)) {
                    return sessionArr[length];
                }
            }
        }
        return null;
    }

    public final synchronized JSONArray LJ(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        List<C1387310m62> list = this.LJIIL.get(str);
        if (C13QW.LIZ(list)) {
            return null;
        }
        JSONArray jSONArray = new JSONArray();
        Iterator<C1387310m62> it = list.iterator();
        while (it.hasNext()) {
            jSONArray.put(it.next().LIZ());
        }
        return jSONArray;
    }

    public final synchronized Session LJFF(String str) {
        if (!TextUtils.isEmpty(str)) {
            Session[] sessionArr = (Session[]) ((LinkedList) this.LIZIZ).toArray(new Session[0]);
            int length = sessionArr.length;
            do {
                length--;
                if (length >= 0) {
                }
            } while (!str.equals(sessionArr[length].sourceId));
            return sessionArr[length];
        }
        return null;
    }

    public final synchronized int LJIILJJIL(String str) {
        if (!TextUtils.isEmpty(str) && this.LJJII.containsKey(str)) {
            return this.LJJII.get(str).intValue();
        }
        return -1;
    }

    public final synchronized void LJIJJ(String str, String str2) {
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
            this.LJIILJJIL.put(str, str2);
        }
    }

    public final void LJJI(String str, String str2) {
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
            this.LIZJ.put(str, str2);
        }
    }

    public final synchronized void LJJIFFI(String str, String str2) {
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
            this.LJIJJLI.put(str, str2);
        }
    }

    public final synchronized void LJJII(String str, SimBitRate simBitRate) {
        if (!TextUtils.isEmpty(str) && simBitRate != null) {
            this.LJIJI.put(str, simBitRate);
        }
    }

    public final synchronized void LJJIII(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        if (TextUtils.isEmpty(str2)) {
            this.LJIIIZ.remove(str);
        } else {
            this.LJIIIZ.put(str, str2);
        }
    }

    public final synchronized void LJJIIJ(String str, SimBitRate simBitRate) {
        if (!TextUtils.isEmpty(str) && simBitRate != null) {
            this.LJII.put(str, simBitRate);
        }
    }

    public final synchronized void LJJIIJZLJL(String str, String str2) {
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
            this.LJIILL.put(str, str2);
        }
    }

    public final synchronized void LJJIIZ(Integer num, String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.LJIIZILJ.put(str, num);
    }

    public final synchronized void LJJIIZI(String str, C13NO c13no) {
        if (!TextUtils.isEmpty(str) && c13no != null) {
            this.LIZLLL.put(str, c13no);
        }
    }

    public final synchronized void LJJIJ(String str, SimBitRate simBitRate) {
        if (!TextUtils.isEmpty(str) && simBitRate != null) {
            this.LJ.put(str, simBitRate);
        }
    }

    public final synchronized void LJJJ(Integer num, String str) {
        if (!TextUtils.isEmpty(str) && this.LJJII.containsKey(str)) {
            this.LJJII.put(str, num);
        }
    }

    public final synchronized void LJIJI(String str, List<SimBitRate> list) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        if (list.size() > 0) {
            arrayList.addAll(list);
        }
        this.LJIILIIL.put(str, arrayList);
    }

    public final synchronized void LJIJJLI(float f, String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        if (f <= 0.0f) {
            this.LJIIJ.remove(str);
        } else {
            this.LJIIJ.put(str, Float.valueOf(f));
        }
    }

    public final synchronized void LJJIJIIJI(String str, C13OH c13oh) {
        if (!TextUtils.isEmpty(str) && c13oh != null) {
            this.LJIILLIIL.put(str, c13oh);
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VisionSelectRecord sourceId = ");
        sb.append(str);
        sb.append(" record = ");
        sb.append(c13oh);
        C20101313eC.LIZ("VisionBitrateSelector", StringBuilderCache.release(sb));
    }

    public final synchronized void LJJIL(String str, C13NO c13no) {
        if (!TextUtils.isEmpty(str) && c13no != null) {
            List<SelectBitrateRecord> list = this.LJIJ.get(str);
            if (list != null && !list.isEmpty()) {
                SelectBitrateRecord selectBitrateRecord = list.get(list.size() - 1);
                if (c13no.getBitRate() > 0) {
                    selectBitrateRecord.setSelected_bitrate(c13no.getBitRate());
                }
            }
        }
    }

    public final void LIZIZ(String str, boolean z) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        Boolean bool = this.LJJIFFI.get(str);
        this.LJJIFFI.put(str, Boolean.valueOf(z));
        if (!z) {
            C20044213Ob c20044213Ob = this.LJIL.get(str);
            if (PlayerSettingCenter.INSTANCE.getReCreateSessionIfLastNotFromPreRender()) {
                if (c20044213Ob != null && bool != null && bool.booleanValue()) {
                    return;
                }
            } else if (c20044213Ob != null && c20044213Ob.LIZIZ) {
                return;
            }
        }
        this.LJIL.put(str, new C20044213Ob(String.valueOf(System.currentTimeMillis()), z));
    }

    public final synchronized void LJJ(long j, String str) {
        C20044113Oa c20044113Oa;
        if (TextUtils.isEmpty(str)) {
            return;
        }
        if (((ArrayList) this.LJJIIJ).size() <= 0 || (c20044113Oa = (C20044113Oa) ((ArrayList) this.LJJIIJ).get(0)) == null || !TextUtils.equals(c20044113Oa.LIZ, str)) {
            c20044113Oa = new C20044113Oa(str);
            ((ArrayList) this.LJJIIJ).add(0, c20044113Oa);
            int size = ((ArrayList) this.LJJIIJ).size();
            if (size > 20) {
                ((ArrayList) this.LJJIIJ).remove(size - 1);
            }
        }
        ((ArrayList) c20044113Oa.LIZIZ).add(0, new C20044313Oc(j));
    }

    public final synchronized void LJIL(String str, String str2, List list, List list2) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        List<C1387310m62> arrayList = this.LJIIL.get(str);
        if (arrayList == null) {
            arrayList = new ArrayList<>();
            this.LJIIL.put(str, arrayList);
        }
        arrayList.add(new C1387310m62(list, list2, str2));
    }
}
