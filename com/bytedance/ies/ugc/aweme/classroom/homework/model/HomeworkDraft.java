package com.bytedance.ies.ugc.aweme.classroom.homework.model;

import X.C1831660xej;
import java.util.Iterator;
import java.util.List;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes31.dex */
public final class HomeworkDraft {
    public static final /* synthetic */ int LJI = 0;
    public From LIZ;
    public long LIZIZ;
    public String LIZJ;
    public List<C1831660xej> LIZLLL;
    public List<C1831660xej> LJ;
    public List<C1831660xej> LJFF;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class From {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ From[] $VALUES;
        public static final From READ;
        public static final From SAVE;

        public static EnumEntries<From> getEntries() {
            return $ENTRIES;
        }

        public static From[] values() {
            return (From[]) $VALUES.clone();
        }

        static {
            From from = new From("READ", 0);
            READ = from;
            From from2 = new From("SAVE", 1);
            SAVE = from2;
            From[] fromArr = {from, from2};
            $VALUES = fromArr;
            $ENTRIES = EnumEntriesKt.enumEntries(fromArr);
        }

        public static From valueOf(String str) {
            return (From) Enum.valueOf(From.class, str);
        }

        public From(String str, int i) {
        }
    }

    public final JSONObject LIZIZ() {
        JSONArray jSONArrayLIZ;
        JSONArray jSONArrayLIZ2;
        JSONObject jSONObjectPut = new JSONObject().put("item_id", this.LIZIZ).put("text", this.LIZJ);
        List<C1831660xej> list = this.LIZLLL;
        JSONArray jSONArrayLIZ3 = null;
        if (list != null) {
            jSONArrayLIZ = LIZ(list);
        } else {
            jSONArrayLIZ = null;
        }
        JSONObject jSONObjectPut2 = jSONObjectPut.put("video_answer_list", jSONArrayLIZ);
        List<C1831660xej> list2 = this.LJ;
        if (list2 != null) {
            jSONArrayLIZ2 = LIZ(list2);
        } else {
            jSONArrayLIZ2 = null;
        }
        JSONObject jSONObjectPut3 = jSONObjectPut2.put("image_answer_list", jSONArrayLIZ2);
        List<C1831660xej> list3 = this.LJFF;
        if (list3 != null) {
            jSONArrayLIZ3 = LIZ(list3);
        }
        JSONObject jSONObjectPut4 = jSONObjectPut3.put("audio_answer_list", jSONArrayLIZ3);
        Intrinsics.checkNotNullExpressionValue(jSONObjectPut4, "put(...)");
        return jSONObjectPut4;
    }

    public static JSONArray LIZ(List list) throws JSONException {
        JSONArray jSONArray = new JSONArray();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            C1831660xej c1831660xej = (C1831660xej) it.next();
            c1831660xej.getClass();
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("id", c1831660xej.LIZ.getId());
            jSONObject.put("type", c1831660xej.LIZ.LJ());
            jSONObject.put("file_name", c1831660xej.LIZ.getName());
            jSONObject.put("local_uri", c1831660xej.LIZ.LIZ());
            jSONObject.put("local_url", c1831660xej.LIZ.LIZIZ());
            jSONObject.put("duration", c1831660xej.LIZ.getDuration());
            int iLJ = c1831660xej.LIZ.LJ();
            if (iLJ != 1) {
                if (iLJ != 2) {
                    if (iLJ == 3) {
                        jSONObject.put("vid", c1831660xej.LIZIZ);
                    }
                } else {
                    jSONObject.put("uri", c1831660xej.LIZIZ);
                }
            } else {
                jSONObject.put("vid", c1831660xej.LIZIZ);
            }
            jSONArray.put(jSONObject);
        }
        return jSONArray;
    }
}
