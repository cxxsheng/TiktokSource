package com.bytedance.bdp.app.miniapp.business.security;

import X.C0JOT;
import com.bytedance.bdp.appbase.strategy.sensitive.SensitiveTextFrom;
import com.bytedance.unisus.uniservice.security.UnisusSecuritySearchResult;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class DetectionResultRecord {
    public final ArrayList<C0JOT> LIZ = new ArrayList<>();
    public boolean LIZIZ;

    public final boolean isEmpty() {
        return this.LIZ.isEmpty();
    }

    public final void clear() {
        synchronized (this) {
            this.LIZ.clear();
            this.LIZIZ = false;
        }
    }

    public final HashSet<String> getTableIds() {
        HashSet<String> hashSet;
        synchronized (this.LIZ) {
            hashSet = new HashSet<>();
            Iterator<C0JOT> it = this.LIZ.iterator();
            while (it.hasNext()) {
                Iterator<UnisusSecuritySearchResult> it2 = it.next().LIZJ.iterator();
                while (it2.hasNext()) {
                    hashSet.add(String.valueOf(it2.next().getTableId()));
                }
            }
        }
        return hashSet;
    }

    public final DetectionResultRecord clone() {
        DetectionResultRecord detectionResultRecord;
        synchronized (this.LIZ) {
            detectionResultRecord = new DetectionResultRecord();
            Iterator<C0JOT> it = this.LIZ.iterator();
            while (it.hasNext()) {
                C0JOT next = it.next();
                ArrayList<UnisusSecuritySearchResult> arrayList = new ArrayList<>();
                Iterator<UnisusSecuritySearchResult> it2 = next.LIZJ.iterator();
                while (it2.hasNext()) {
                    UnisusSecuritySearchResult next2 = it2.next();
                    arrayList.add(new UnisusSecuritySearchResult(next2.getKeyword(), next2.getTableId()));
                }
                detectionResultRecord.LIZ(next.LIZIZ, next.LIZ, arrayList);
            }
        }
        return detectionResultRecord;
    }

    public final String getHitWords() {
        String string;
        synchronized (this.LIZ) {
            if (!this.LIZ.isEmpty()) {
                JSONArray jSONArray = new JSONArray();
                Iterator<C0JOT> it = this.LIZ.iterator();
                while (it.hasNext()) {
                    Iterator<UnisusSecuritySearchResult> it2 = it.next().LIZJ.iterator();
                    while (it2.hasNext()) {
                        jSONArray.put(it2.next().getKeyword());
                    }
                }
                string = jSONArray.toString();
            } else {
                string = null;
            }
        }
        return string;
    }

    public final JSONArray getJSONArray() {
        JSONArray jSONArray;
        synchronized (this.LIZ) {
            jSONArray = new JSONArray();
            Iterator<C0JOT> it = this.LIZ.iterator();
            while (it.hasNext()) {
                C0JOT next = it.next();
                JSONArray jSONArray2 = new JSONArray();
                Iterator<UnisusSecuritySearchResult> it2 = next.LIZJ.iterator();
                while (it2.hasNext()) {
                    jSONArray2.put(it2.next().getKeyword());
                }
                jSONArray.put(new JSONObject().put("d", next.LIZ).put("hw", jSONArray2).put("tf", next.LIZIZ.getTextFrom()));
            }
        }
        return jSONArray;
    }

    public final void LIZ(SensitiveTextFrom textFrom, String text, ArrayList<UnisusSecuritySearchResult> detectionResults) {
        Intrinsics.checkNotNullParameter(textFrom, "textFrom");
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(detectionResults, "detectionResults");
        if (!detectionResults.isEmpty()) {
            synchronized (this.LIZ) {
                this.LIZ.add(new C0JOT(textFrom, text, detectionResults));
                if (textFrom == SensitiveTextFrom.MODAL) {
                    this.LIZIZ = true;
                }
            }
        }
    }
}
