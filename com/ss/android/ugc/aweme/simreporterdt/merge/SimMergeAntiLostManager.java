package com.ss.android.ugc.aweme.simreporterdt.merge;

import android.text.TextUtils;
import com.ss.android.ugc.aweme.player.sdk.util.LimitSizeLinkedHashMap;
import com.ss.android.ugc.aweme.simreporterdt.service.ISimAntiLostService;
import com.ss.android.ugc.playerkit.exp.PlayerSettingCenter;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.concurrent.ConcurrentLinkedDeque;
import java.util.concurrent.CopyOnWriteArraySet;
import org.json.JSONObject;

/* loaded from: classes36.dex */
public final class SimMergeAntiLostManager {
    public final int LIZ;
    public final LimitSizeLinkedHashMap<String, JSONObject> LIZIZ = new LimitSizeLinkedHashMap<>(20);
    public final LimitSizeLinkedHashMap<String, JSONObject> LIZJ = new LimitSizeLinkedHashMap<>(20);
    public final CopyOnWriteArraySet<String> LIZLLL = new CopyOnWriteArraySet<>();
    public final LinkedList<String> LJ = new LinkedList<>();
    public final ConcurrentLinkedDeque<String> LJFF = new ConcurrentLinkedDeque<>();
    public final LinkedList<ISimAntiLostService> LJI = new LinkedList<>();
    public final LimitSizeLinkedHashMap<String, Integer> LJII = new LimitSizeLinkedHashMap<>(20);

    public enum EventName {
        PlaySessionEvents,
        OnePlay
    }

    public final void LJ() {
        int size = this.LIZLLL.size() - this.LIZ;
        if (size > 0) {
            Iterator<String> it = this.LIZLLL.iterator();
            while (it.hasNext()) {
                String next = it.next();
                if (!this.LJFF.contains(next)) {
                    this.LJFF.addLast(next);
                    this.LIZLLL.remove(next);
                    size--;
                    if (size <= 0) {
                        return;
                    }
                }
            }
        }
    }

    public SimMergeAntiLostManager() {
        this.LIZ = 6;
        int minReportPlaySession = PlayerSettingCenter.INSTANCE.getMinReportPlaySession();
        if (minReportPlaySession > 0) {
            this.LIZ = minReportPlaySession;
        }
    }

    public final JSONObject LIZ(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        this.LIZLLL.remove(str);
        return this.LIZJ.remove(str);
    }

    public final JSONObject LIZIZ(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        this.LIZLLL.remove(str);
        return this.LIZIZ.remove(str);
    }

    public final void LIZLLL(String str) {
        if (!TextUtils.isEmpty(str) && this.LJFF.contains(str)) {
            this.LJFF.remove(str);
            ISimAntiLostService iSimAntiLostServiceLIZJ = LIZJ(str);
            if (iSimAntiLostServiceLIZJ != null) {
                iSimAntiLostServiceLIZJ.free();
            }
        }
    }

    public final ISimAntiLostService LIZJ(String str) {
        Integer num;
        int iIntValue;
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str) || !this.LJII.containsKey(str) || (num = this.LJII.get(str)) == null || (iIntValue = num.intValue()) < 0 || iIntValue >= this.LJI.size()) {
            return null;
        }
        return this.LJI.get(iIntValue);
    }

    public final void LJFF(EventName eventName, String str, JSONObject jSONObject) {
        if (!TextUtils.isEmpty(str)) {
            if (!this.LJFF.contains(str)) {
                this.LJFF.addLast(str);
            }
            ISimAntiLostService iSimAntiLostServiceLIZJ = LIZJ(str);
            if (iSimAntiLostServiceLIZJ == null) {
                for (int i = 0; i < this.LJI.size(); i++) {
                    ISimAntiLostService iSimAntiLostService = this.LJI.get(i);
                    if (iSimAntiLostService != null && iSimAntiLostService.LIZIZ(ISimAntiLostService.Status.VALID_STATUS) && !iSimAntiLostService.LIZIZ(ISimAntiLostService.Status.USING_STATUS)) {
                        if (i >= 0 && i < this.LJI.size() && (iSimAntiLostServiceLIZJ = this.LJI.get(i)) != null) {
                            if (!TextUtils.isEmpty(str) && i >= 0) {
                                this.LJII.put(str, Integer.valueOf(i));
                            }
                        } else {
                            return;
                        }
                    }
                }
                return;
            }
            iSimAntiLostServiceLIZJ.LIZ(str, eventName.name(), jSONObject);
        }
    }
}
